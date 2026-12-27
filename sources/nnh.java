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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class nnh implements xk6 {
    public static final boolean d;
    public static final Logger e;
    public static final jih f;
    public static final Object h;
    public volatile Object a;
    public volatile hnh b;
    public volatile lnh c;

    static {
        boolean z;
        jih jnhVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(nnh.class.getName());
        try {
            jnhVar = new knh();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                jnhVar = new inh(AtomicReferenceFieldUpdater.newUpdater(lnh.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(lnh.class, lnh.class, "b"), AtomicReferenceFieldUpdater.newUpdater(nnh.class, lnh.class, "c"), AtomicReferenceFieldUpdater.newUpdater(nnh.class, hnh.class, "b"), AtomicReferenceFieldUpdater.newUpdater(nnh.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                jnhVar = new jnh();
                th = e3;
                th2 = e2;
            }
        }
        f = jnhVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(nnh nnhVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = nnhVar.get();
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

    public static void g(nnh nnhVar) {
        for (lnh b = f.b(nnhVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        nnhVar.d();
        hnh a = f.a(nnhVar);
        hnh hnhVar = null;
        while (a != null) {
            hnh hnhVar2 = a.c;
            a.c = hnhVar;
            hnhVar = a;
            a = hnhVar2;
        }
        while (hnhVar != null) {
            Runnable runnable = hnhVar.a;
            hnh hnhVar3 = hnhVar.c;
            runnable.getClass();
            Executor executor = hnhVar.b;
            executor.getClass();
            h(runnable, executor);
            hnhVar = hnhVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", qz6.o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (obj instanceof fnh) {
            RuntimeException runtimeException = ((fnh) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof gnh) {
            throw new ExecutionException(((gnh) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return g19.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // xk6
    public final void b(Runnable runnable, Executor executor) {
        hnh hnhVar;
        hnh hnhVar2 = hnh.d;
        if (executor == null) {
            yaf.i("Executor was null.");
            return;
        }
        if (!isDone() && (hnhVar = this.b) != hnhVar2) {
            hnh hnhVar3 = new hnh(runnable, executor);
            do {
                hnhVar3.c = hnhVar;
                if (f.e(this, hnhVar, hnhVar3)) {
                    return;
                } else {
                    hnhVar = this.b;
                }
            } while (hnhVar != hnhVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        fnh fnhVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            fnhVar = new fnh(z, new CancellationException("Future.cancel() was called."));
        } else {
            fnhVar = z ? fnh.c : fnh.d;
            fnhVar.getClass();
        }
        if (!f.f(this, obj, fnhVar)) {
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
        lnh lnhVar = lnh.c;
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
            lnh lnhVar2 = this.c;
            if (lnhVar2 != lnhVar) {
                lnh lnhVar3 = new lnh();
                while (true) {
                    jih jihVar = f;
                    jihVar.c(lnhVar3, lnhVar2);
                    boolean g = jihVar.g(this, lnhVar2, lnhVar3);
                    j2 = j3;
                    if (!g) {
                        lnhVar2 = this.c;
                        if (lnhVar2 == lnhVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(lnhVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(lnhVar3);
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
            String nnhVar = toString();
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
                    concat = g19.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(qz6.n(str, " for ", nnhVar));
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

    public final void i(lnh lnhVar) {
        lnhVar.a = null;
        while (true) {
            lnh lnhVar2 = this.c;
            if (lnhVar2 != lnh.c) {
                lnh lnhVar3 = null;
                while (lnhVar2 != null) {
                    lnh lnhVar4 = lnhVar2.b;
                    if (lnhVar2.a != null) {
                        lnhVar3 = lnhVar2;
                    } else if (lnhVar3 != null) {
                        lnhVar3.b = lnhVar4;
                        if (lnhVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, lnhVar2, lnhVar4)) {
                    }
                    lnhVar2 = lnhVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof fnh;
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
        if (this.a instanceof fnh) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = eag.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                g19.A(", info=[", concat, "]", sb);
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
        lnh lnhVar = lnh.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            lnh lnhVar2 = this.c;
            if (lnhVar2 != lnhVar) {
                lnh lnhVar3 = new lnh();
                do {
                    jih jihVar = f;
                    jihVar.c(lnhVar3, lnhVar2);
                    if (jihVar.g(this, lnhVar2, lnhVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(lnhVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    lnhVar2 = this.c;
                } while (lnhVar2 != lnhVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
