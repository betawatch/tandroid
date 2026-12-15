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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class okf implements q2e {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(okf.class.getName());
    public static final ehf f;
    public static final Object h;
    public volatile Object a;
    public volatile wre b;
    public volatile off c;

    static {
        ehf zbfVar;
        try {
            zbfVar = new h2f(AtomicReferenceFieldUpdater.newUpdater(off.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(off.class, off.class, "b"), AtomicReferenceFieldUpdater.newUpdater(okf.class, off.class, "c"), AtomicReferenceFieldUpdater.newUpdater(okf.class, wre.class, "b"), AtomicReferenceFieldUpdater.newUpdater(okf.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            zbfVar = new zbf();
        }
        Throwable th2 = th;
        f = zbfVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(okf okfVar) {
        off offVar;
        ehf ehfVar;
        wre wreVar;
        wre wreVar2;
        wre wreVar3;
        do {
            offVar = okfVar.c;
            ehfVar = f;
        } while (!ehfVar.e(okfVar, offVar, off.c));
        while (true) {
            wreVar = null;
            if (offVar == null) {
                break;
            }
            Thread thread = offVar.a;
            if (thread != null) {
                offVar.a = null;
                LockSupport.unpark(thread);
            }
            offVar = offVar.b;
        }
        do {
            wreVar2 = okfVar.b;
        } while (!ehfVar.c(okfVar, wreVar2, wre.d));
        while (true) {
            wreVar3 = wreVar;
            wreVar = wreVar2;
            if (wreVar == null) {
                break;
            }
            wreVar2 = wreVar.c;
            wreVar.c = wreVar3;
        }
        while (wreVar3 != null) {
            Runnable runnable = wreVar3.a;
            wre wreVar4 = wreVar3.c;
            f(runnable, wreVar3.b);
            wreVar3 = wreVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", io4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof y8e) {
            CancellationException cancellationException = ((y8e) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof qle) {
            throw new ExecutionException(((qle) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return ct8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // q2e
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        wre wreVar = this.b;
        wre wreVar2 = wre.d;
        if (wreVar != wreVar2) {
            wre wreVar3 = new wre(runnable, executor);
            do {
                wreVar3.c = wreVar;
                if (f.c(this, wreVar, wreVar3)) {
                    return;
                } else {
                    wreVar = this.b;
                }
            } while (wreVar != wreVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new y8e(new CancellationException("Future.cancel() was called.")) : z ? y8e.b : y8e.c)) {
            return false;
        }
        d(this);
        return true;
    }

    public final void e(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e3) {
                sb.append("FAILURE, cause=[");
                sb.append(e3.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    public final void g(off offVar) {
        offVar.a = null;
        while (true) {
            off offVar2 = this.c;
            if (offVar2 != off.c) {
                off offVar3 = null;
                while (offVar2 != null) {
                    off offVar4 = offVar2.b;
                    if (offVar2.a != null) {
                        offVar3 = offVar2;
                    } else if (offVar3 != null) {
                        offVar3.b = offVar4;
                        if (offVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, offVar2, offVar4)) {
                    }
                    offVar2 = offVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return h(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            off offVar = this.c;
            off offVar2 = off.c;
            if (offVar != offVar2) {
                off offVar3 = new off();
                do {
                    ehf ehfVar = f;
                    ehfVar.a(offVar3, offVar);
                    if (ehfVar.e(this, offVar, offVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(offVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(offVar3);
                    } else {
                        offVar = this.c;
                    }
                } while (offVar != offVar2);
            }
            return h(this.a);
        }
        while (nanos > 0) {
            Object obj3 = this.a;
            if (obj3 != null) {
                return h(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String okfVar = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String concat = str.concat(" (plus ");
            long j2 = -nanos;
            long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(convert);
            boolean z = true;
            if (convert != 0 && nanos2 <= 1000) {
                z = false;
            }
            if (convert > 0) {
                String str2 = concat + convert + " " + lowerCase;
                if (z) {
                    str2 = str2.concat(",");
                }
                concat = str2.concat(" ");
            }
            if (z) {
                concat = ct8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(io4.x(str, " for ", okfVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof y8e;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof y8e) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            try {
                concat = a();
            } catch (RuntimeException e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null && !concat.isEmpty()) {
                ct8.A("PENDING, info=[", concat, "]", sb);
            } else if (isDone()) {
                e(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return h(obj2);
            }
            off offVar = this.c;
            off offVar2 = off.c;
            if (offVar != offVar2) {
                off offVar3 = new off();
                do {
                    ehf ehfVar = f;
                    ehfVar.a(offVar3, offVar);
                    if (ehfVar.e(this, offVar, offVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(offVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    offVar = this.c;
                } while (offVar != offVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
