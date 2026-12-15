// default package

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class prf implements qe6 {
    public static final boolean d;
    public static final Logger e;
    public static final nkf f;
    public static final Object h;
    public volatile Object a;
    public volatile jrf b;
    public volatile nrf c;

    static {
        boolean z;
        nkf lrfVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(prf.class.getName());
        try {
            lrfVar = new mrf();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                lrfVar = new krf(AtomicReferenceFieldUpdater.newUpdater(nrf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(nrf.class, nrf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(prf.class, nrf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(prf.class, jrf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(prf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                lrfVar = new lrf();
                th = e3;
                th2 = e2;
            }
        }
        f = lrfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(prf prfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = prfVar.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static void g(prf prfVar) {
        for (nrf b = f.b(prfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        prfVar.d();
        jrf a = f.a(prfVar);
        jrf jrfVar = null;
        while (a != null) {
            jrf jrfVar2 = a.c;
            a.c = jrfVar;
            jrfVar = a;
            a = jrfVar2;
        }
        while (jrfVar != null) {
            Runnable runnable = jrfVar.a;
            jrf jrfVar3 = jrfVar.c;
            runnable.getClass();
            Executor executor = jrfVar.b;
            executor.getClass();
            h(runnable, executor);
            jrfVar = jrfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", jo4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (obj instanceof hrf) {
            RuntimeException runtimeException = ((hrf) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof irf) {
            throw new ExecutionException(((irf) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return ft8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // qe6
    public final void b(Runnable runnable, Executor executor) {
        jrf jrfVar;
        jrf jrfVar2 = jrf.d;
        if (!isDone() && (jrfVar = this.b) != jrfVar2) {
            jrf jrfVar3 = new jrf(runnable, executor);
            do {
                jrfVar3.c = jrfVar;
                if (f.e(this, jrfVar, jrfVar3)) {
                    return;
                } else {
                    jrfVar = this.b;
                }
            } while (jrfVar != jrfVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        hrf hrfVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            hrfVar = new hrf(z, new CancellationException("Future.cancel() was called."));
        } else {
            hrfVar = z ? hrf.c : hrf.d;
            hrfVar.getClass();
        }
        if (!f.f(this, obj, hrfVar)) {
            return false;
        }
        g(this);
        return true;
    }

    public final void f(StringBuilder sb) {
        try {
            Object e2 = e(this);
            sb.append("SUCCESS, result=[");
            if (e2 == null) {
                sb.append("null");
            } else if (e2 == this) {
                sb.append("this future");
            } else {
                sb.append(e2.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(e2)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e4) {
            sb.append("FAILURE, cause=[");
            sb.append(e4.getCause());
            sb.append("]");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x009c -> B:27:0x006b). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) {
        long j2;
        long nanoTime;
        nrf nrfVar = nrf.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return j(obj);
        }
        long j3 = 0;
        long nanoTime2 = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            nrf nrfVar2 = this.c;
            if (nrfVar2 != nrfVar) {
                nrf nrfVar3 = new nrf();
                while (true) {
                    nkf nkfVar = f;
                    nkfVar.c(nrfVar3, nrfVar2);
                    boolean g = nkfVar.g(this, nrfVar2, nrfVar3);
                    j2 = j3;
                    if (!g) {
                        nrfVar2 = this.c;
                        if (nrfVar2 == nrfVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(nrfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(nrfVar3);
                                break;
                            }
                            nanos = nanoTime;
                        }
                    }
                }
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        j2 = 0;
        if (nanos <= j2) {
            String prfVar = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < j2) {
                String concat = str.concat(" (plus ");
                long j4 = -nanos;
                long convert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
                long nanos2 = j4 - timeUnit.toNanos(convert);
                boolean z = true;
                if (convert != j2 && nanos2 <= 1000) {
                    z = false;
                }
                if (convert > j2) {
                    String str2 = concat + convert + " " + lowerCase;
                    if (z) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z) {
                    concat = ft8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(jo4.x(str, " for ", prfVar));
        }
        Object obj5 = this.a;
        if (obj5 != null) {
            return j(obj5);
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        nanoTime = nanoTime2 - System.nanoTime();
        nanos = nanoTime;
        if (nanos <= j2) {
        }
    }

    public final void i(nrf nrfVar) {
        nrfVar.a = null;
        while (true) {
            nrf nrfVar2 = this.c;
            if (nrfVar2 != nrf.c) {
                nrf nrfVar3 = null;
                while (nrfVar2 != null) {
                    nrf nrfVar4 = nrfVar2.b;
                    if (nrfVar2.a != null) {
                        nrfVar3 = nrfVar2;
                    } else if (nrfVar3 != null) {
                        nrfVar3.b = nrfVar4;
                        if (nrfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, nrfVar2, nrfVar4)) {
                    }
                    nrfVar2 = nrfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof hrf;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        if (r3.isEmpty() != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.a instanceof hrf) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = dee.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                ft8.A(", info=[", concat, "]", sb);
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                f(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void d() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        nrf nrfVar = nrf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            nrf nrfVar2 = this.c;
            if (nrfVar2 != nrfVar) {
                nrf nrfVar3 = new nrf();
                do {
                    nkf nkfVar = f;
                    nkfVar.c(nrfVar3, nrfVar2);
                    if (nkfVar.g(this, nrfVar2, nrfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(nrfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    nrfVar2 = this.c;
                } while (nrfVar2 != nrfVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
