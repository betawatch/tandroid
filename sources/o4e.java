// default package

import j$.util.Objects;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class o4e extends wzd implements u2e {
    public u2e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof ezd) {
            RuntimeException runtimeException = ((ezd) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof hzd)) {
            if (obj == wzd.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((hzd) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        wzd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(hzd.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof fzd);
    }

    public static Object h(u2e u2eVar) {
        Object obj;
        Throwable d;
        if (u2eVar instanceof o4e) {
            Object obj2 = ((o4e) u2eVar).a;
            if (obj2 instanceof ezd) {
                ezd ezdVar = (ezd) obj2;
                if (ezdVar.a) {
                    RuntimeException runtimeException = ezdVar.b;
                    obj2 = runtimeException != null ? new ezd(false, runtimeException) : ezd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((u2eVar instanceof wzd) && (d = ((wzd) u2eVar).d()) != null) {
            return new hzd(d);
        }
        boolean isCancelled = u2eVar.isCancelled();
        boolean z = true;
        if ((!wzd.f) && isCancelled) {
            ezd ezdVar2 = ezd.d;
            Objects.requireNonNull(ezdVar2);
            return ezdVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = u2eVar.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error e) {
                e = e;
                return new hzd(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new hzd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(u2eVar)), e2)) : new ezd(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new ezd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(u2eVar)), e3)) : new hzd(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new hzd(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new ezd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(u2eVar)))) : obj == null ? wzd.d : obj;
    }

    public static void j(o4e o4eVar) {
        izd izdVar;
        izd izdVar2 = null;
        while (true) {
            o4eVar.getClass();
            for (qzd b = wzd.h.b(o4eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            u2e u2eVar = o4eVar.n;
            if ((u2eVar != null) & (o4eVar.a instanceof ezd)) {
                Object obj = o4eVar.a;
                u2eVar.cancel((obj instanceof ezd) && ((ezd) obj).a);
            }
            ScheduledFuture scheduledFuture = o4eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            o4eVar.n = null;
            o4eVar.r = null;
            izd izdVar3 = izdVar2;
            izd a = wzd.h.a(o4eVar);
            izd izdVar4 = izdVar3;
            while (a != null) {
                izd izdVar5 = a.c;
                a.c = izdVar4;
                izdVar4 = a;
                a = izdVar5;
            }
            while (izdVar4 != null) {
                Runnable runnable = izdVar4.a;
                izdVar = izdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof fzd) {
                    fzd fzdVar = (fzd) runnable;
                    o4eVar = fzdVar.a;
                    if (o4eVar.a == fzdVar) {
                        if (wzd.h.f(o4eVar, fzdVar, h(fzdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = izdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                izdVar4 = izdVar;
            }
            return;
            izdVar2 = izdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            wzd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", jo4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // u2e
    public final void c(Runnable runnable, Executor executor) {
        izd izdVar;
        izd izdVar2 = izd.d;
        if (executor == null) {
            bbd.f("Executor was null.");
            return;
        }
        if (!isDone() && (izdVar = this.b) != izdVar2) {
            izd izdVar3 = new izd(runnable, executor);
            do {
                izdVar3.c = izdVar;
                if (wzd.h.e(this, izdVar, izdVar3)) {
                    return;
                } else {
                    izdVar = this.b;
                }
            } while (izdVar != izdVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ezd ezdVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof fzd)) {
            return false;
        }
        if (wzd.f) {
            ezdVar = new ezd(z, new CancellationException("Future.cancel() was called."));
        } else {
            ezdVar = z ? ezd.c : ezd.d;
            Objects.requireNonNull(ezdVar);
        }
        boolean z2 = false;
        while (true) {
            if (wzd.h.f(this, obj, ezdVar)) {
                j(this);
                if (!(obj instanceof fzd)) {
                    break;
                }
                u2e u2eVar = ((fzd) obj).b;
                if (!(u2eVar instanceof o4e)) {
                    u2eVar.cancel(z);
                    break;
                }
                this = (o4e) u2eVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof fzd)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.a;
                if (g(obj)) {
                    return z2;
                }
            }
        }
        return true;
    }

    @Override // wzd
    public final Throwable d() {
        if (!(this instanceof o4e)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof hzd) {
            return ((hzd) obj).a;
        }
        return null;
    }

    public final String f() {
        u2e u2eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (u2eVar == null) {
            return null;
        }
        String x = jo4.x("inputFuture=[", u2eVar.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return x + ", remaining delay=[" + delay + " ms]";
            }
        }
        return x;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ca  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00bd -> B:33:0x0080). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) {
        long j2;
        long nanoTime;
        qzd qzdVar = qzd.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if ((obj != null) && g(obj)) {
            return e(obj);
        }
        long j3 = 0;
        long nanoTime2 = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            qzd qzdVar2 = this.c;
            if (qzdVar2 != qzdVar) {
                qzd qzdVar3 = new qzd();
                while (true) {
                    chf chfVar = wzd.h;
                    chfVar.c(qzdVar3, qzdVar2);
                    j2 = j3;
                    if (!chfVar.g(this, qzdVar2, qzdVar3)) {
                        qzdVar2 = this.c;
                        if (qzdVar2 == qzdVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(qzdVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(qzdVar3);
                                break;
                            }
                            nanos = nanoTime;
                        }
                    }
                }
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        j2 = 0;
        if (nanos <= j2) {
            String o4eVar = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < j2) {
                String concat = str.concat(" (plus ");
                long j4 = -nanos;
                long convert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
                long nanos2 = j4 - timeUnit.toNanos(convert);
                boolean z = convert == j2 || nanos2 > 1000;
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
            throw new TimeoutException(jo4.x(str, " for ", o4eVar));
        }
        Object obj5 = this.a;
        if ((obj5 != null) && g(obj5)) {
            return e(obj5);
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        nanoTime = nanoTime2 - System.nanoTime();
        nanos = nanoTime;
        if (nanos <= j2) {
        }
    }

    public final void i(StringBuilder sb) {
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
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof ezd;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.a;
        return (obj != null) & g(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a6, code lost:
    
        if (r3.isEmpty() != false) goto L32;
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
        if (this.a instanceof ezd) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof fzd) {
                sb.append(", setFuture=[");
                u2e u2eVar = ((fzd) obj).b;
                try {
                    if (u2eVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(u2eVar);
                    }
                } catch (Throwable th) {
                    if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                        throw th;
                    }
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    concat = f();
                    if (concat != null) {
                    }
                    concat = null;
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    concat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (concat != null) {
                    ft8.A(", info=[", concat, "]", sb);
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                i(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        qzd qzdVar = qzd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            qzd qzdVar2 = this.c;
            if (qzdVar2 != qzdVar) {
                qzd qzdVar3 = new qzd();
                do {
                    chf chfVar = wzd.h;
                    chfVar.c(qzdVar3, qzdVar2);
                    if (chfVar.g(this, qzdVar2, qzdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(qzdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    qzdVar2 = this.c;
                } while (qzdVar2 != qzdVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
