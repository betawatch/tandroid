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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class nrf implements oe6 {
    public static final boolean d;
    public static final Logger e;
    public static final lkf f;
    public static final Object h;
    public volatile Object a;
    public volatile hrf b;
    public volatile lrf c;

    static {
        boolean z;
        lkf jrfVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(nrf.class.getName());
        try {
            jrfVar = new krf();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                jrfVar = new irf(AtomicReferenceFieldUpdater.newUpdater(lrf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(lrf.class, lrf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(nrf.class, lrf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(nrf.class, hrf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(nrf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                jrfVar = new jrf();
                th = e3;
                th2 = e2;
            }
        }
        f = jrfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(nrf nrfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = nrfVar.get();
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

    public static void g(nrf nrfVar) {
        for (lrf b = f.b(nrfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        nrfVar.d();
        hrf a = f.a(nrfVar);
        hrf hrfVar = null;
        while (a != null) {
            hrf hrfVar2 = a.c;
            a.c = hrfVar;
            hrfVar = a;
            a = hrfVar2;
        }
        while (hrfVar != null) {
            Runnable runnable = hrfVar.a;
            hrf hrfVar3 = hrfVar.c;
            runnable.getClass();
            Executor executor = hrfVar.b;
            executor.getClass();
            h(runnable, executor);
            hrfVar = hrfVar3;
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
        if (obj instanceof frf) {
            RuntimeException runtimeException = ((frf) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof grf) {
            throw new ExecutionException(((grf) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return dt8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // oe6
    public final void b(Runnable runnable, Executor executor) {
        hrf hrfVar;
        hrf hrfVar2 = hrf.d;
        if (!isDone() && (hrfVar = this.b) != hrfVar2) {
            hrf hrfVar3 = new hrf(runnable, executor);
            do {
                hrfVar3.c = hrfVar;
                if (f.e(this, hrfVar, hrfVar3)) {
                    return;
                } else {
                    hrfVar = this.b;
                }
            } while (hrfVar != hrfVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        frf frfVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            frfVar = new frf(z, new CancellationException("Future.cancel() was called."));
        } else {
            frfVar = z ? frf.c : frf.d;
            frfVar.getClass();
        }
        if (!f.f(this, obj, frfVar)) {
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
        lrf lrfVar = lrf.c;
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
            lrf lrfVar2 = this.c;
            if (lrfVar2 != lrfVar) {
                lrf lrfVar3 = new lrf();
                while (true) {
                    lkf lkfVar = f;
                    lkfVar.c(lrfVar3, lrfVar2);
                    boolean g = lkfVar.g(this, lrfVar2, lrfVar3);
                    j2 = j3;
                    if (!g) {
                        lrfVar2 = this.c;
                        if (lrfVar2 == lrfVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(lrfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(lrfVar3);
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
            String nrfVar = toString();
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
                    concat = dt8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(jo4.x(str, " for ", nrfVar));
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

    public final void i(lrf lrfVar) {
        lrfVar.a = null;
        while (true) {
            lrf lrfVar2 = this.c;
            if (lrfVar2 != lrf.c) {
                lrf lrfVar3 = null;
                while (lrfVar2 != null) {
                    lrf lrfVar4 = lrfVar2.b;
                    if (lrfVar2.a != null) {
                        lrfVar3 = lrfVar2;
                    } else if (lrfVar3 != null) {
                        lrfVar3.b = lrfVar4;
                        if (lrfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, lrfVar2, lrfVar4)) {
                    }
                    lrfVar2 = lrfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof frf;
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
        if (this.a instanceof frf) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = bee.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                dt8.A(", info=[", concat, "]", sb);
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
        lrf lrfVar = lrf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            lrf lrfVar2 = this.c;
            if (lrfVar2 != lrfVar) {
                lrf lrfVar3 = new lrf();
                do {
                    lkf lkfVar = f;
                    lkfVar.c(lrfVar3, lrfVar2);
                    if (lkfVar.g(this, lrfVar2, lrfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(lrfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    lrfVar2 = this.c;
                } while (lrfVar2 != lrfVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
