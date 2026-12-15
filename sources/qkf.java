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
public class qkf implements s2e {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(qkf.class.getName());
    public static final ghf f;
    public static final Object h;
    public volatile Object a;
    public volatile yre b;
    public volatile qff c;

    static {
        ghf bcfVar;
        try {
            bcfVar = new j2f(AtomicReferenceFieldUpdater.newUpdater(qff.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(qff.class, qff.class, "b"), AtomicReferenceFieldUpdater.newUpdater(qkf.class, qff.class, "c"), AtomicReferenceFieldUpdater.newUpdater(qkf.class, yre.class, "b"), AtomicReferenceFieldUpdater.newUpdater(qkf.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            bcfVar = new bcf();
        }
        Throwable th2 = th;
        f = bcfVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(qkf qkfVar) {
        qff qffVar;
        ghf ghfVar;
        yre yreVar;
        yre yreVar2;
        yre yreVar3;
        do {
            qffVar = qkfVar.c;
            ghfVar = f;
        } while (!ghfVar.e(qkfVar, qffVar, qff.c));
        while (true) {
            yreVar = null;
            if (qffVar == null) {
                break;
            }
            Thread thread = qffVar.a;
            if (thread != null) {
                qffVar.a = null;
                LockSupport.unpark(thread);
            }
            qffVar = qffVar.b;
        }
        do {
            yreVar2 = qkfVar.b;
        } while (!ghfVar.c(qkfVar, yreVar2, yre.d));
        while (true) {
            yreVar3 = yreVar;
            yreVar = yreVar2;
            if (yreVar == null) {
                break;
            }
            yreVar2 = yreVar.c;
            yreVar.c = yreVar3;
        }
        while (yreVar3 != null) {
            Runnable runnable = yreVar3.a;
            yre yreVar4 = yreVar3.c;
            f(runnable, yreVar3.b);
            yreVar3 = yreVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", jo4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof a9e) {
            CancellationException cancellationException = ((a9e) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof sle) {
            throw new ExecutionException(((sle) obj).a);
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

    @Override // s2e
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        yre yreVar = this.b;
        yre yreVar2 = yre.d;
        if (yreVar != yreVar2) {
            yre yreVar3 = new yre(runnable, executor);
            do {
                yreVar3.c = yreVar;
                if (f.c(this, yreVar, yreVar3)) {
                    return;
                } else {
                    yreVar = this.b;
                }
            } while (yreVar != yreVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new a9e(new CancellationException("Future.cancel() was called.")) : z ? a9e.b : a9e.c)) {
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

    public final void g(qff qffVar) {
        qffVar.a = null;
        while (true) {
            qff qffVar2 = this.c;
            if (qffVar2 != qff.c) {
                qff qffVar3 = null;
                while (qffVar2 != null) {
                    qff qffVar4 = qffVar2.b;
                    if (qffVar2.a != null) {
                        qffVar3 = qffVar2;
                    } else if (qffVar3 != null) {
                        qffVar3.b = qffVar4;
                        if (qffVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, qffVar2, qffVar4)) {
                    }
                    qffVar2 = qffVar4;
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
            qff qffVar = this.c;
            qff qffVar2 = qff.c;
            if (qffVar != qffVar2) {
                qff qffVar3 = new qff();
                do {
                    ghf ghfVar = f;
                    ghfVar.a(qffVar3, qffVar);
                    if (ghfVar.e(this, qffVar, qffVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(qffVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(qffVar3);
                    } else {
                        qffVar = this.c;
                    }
                } while (qffVar != qffVar2);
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
        String qkfVar = toString();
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
                concat = dt8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(jo4.x(str, " for ", qkfVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof a9e;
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
        if (this.a instanceof a9e) {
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
                dt8.A("PENDING, info=[", concat, "]", sb);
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
            qff qffVar = this.c;
            qff qffVar2 = qff.c;
            if (qffVar != qffVar2) {
                qff qffVar3 = new qff();
                do {
                    ghf ghfVar = f;
                    ghfVar.a(qffVar3, qffVar);
                    if (ghfVar.e(this, qffVar, qffVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(qffVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    qffVar = this.c;
                } while (qffVar != qffVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
