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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class k4e extends szd implements q2e {
    public q2e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof azd) {
            RuntimeException runtimeException = ((azd) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof dzd)) {
            if (obj == szd.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((dzd) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        szd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(dzd.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof bzd);
    }

    public static Object h(q2e q2eVar) {
        Object obj;
        Throwable d;
        if (q2eVar instanceof k4e) {
            Object obj2 = ((k4e) q2eVar).a;
            if (obj2 instanceof azd) {
                azd azdVar = (azd) obj2;
                if (azdVar.a) {
                    RuntimeException runtimeException = azdVar.b;
                    obj2 = runtimeException != null ? new azd(false, runtimeException) : azd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((q2eVar instanceof szd) && (d = ((szd) q2eVar).d()) != null) {
            return new dzd(d);
        }
        boolean isCancelled = q2eVar.isCancelled();
        boolean z = true;
        if ((!szd.f) && isCancelled) {
            azd azdVar2 = azd.d;
            Objects.requireNonNull(azdVar2);
            return azdVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = q2eVar.get();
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
                return new dzd(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new dzd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(q2eVar)), e2)) : new azd(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new azd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(q2eVar)), e3)) : new dzd(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new dzd(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new azd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(q2eVar)))) : obj == null ? szd.d : obj;
    }

    public static void j(k4e k4eVar) {
        ezd ezdVar;
        ezd ezdVar2 = null;
        while (true) {
            k4eVar.getClass();
            for (mzd b = szd.h.b(k4eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            q2e q2eVar = k4eVar.n;
            if ((q2eVar != null) & (k4eVar.a instanceof azd)) {
                Object obj = k4eVar.a;
                q2eVar.cancel((obj instanceof azd) && ((azd) obj).a);
            }
            ScheduledFuture scheduledFuture = k4eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            k4eVar.n = null;
            k4eVar.r = null;
            ezd ezdVar3 = ezdVar2;
            ezd a = szd.h.a(k4eVar);
            ezd ezdVar4 = ezdVar3;
            while (a != null) {
                ezd ezdVar5 = a.c;
                a.c = ezdVar4;
                ezdVar4 = a;
                a = ezdVar5;
            }
            while (ezdVar4 != null) {
                Runnable runnable = ezdVar4.a;
                ezdVar = ezdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof bzd) {
                    bzd bzdVar = (bzd) runnable;
                    k4eVar = bzdVar.a;
                    if (k4eVar.a == bzdVar) {
                        if (szd.h.f(k4eVar, bzdVar, h(bzdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = ezdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                ezdVar4 = ezdVar;
            }
            return;
            ezdVar2 = ezdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            szd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", io4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // q2e
    public final void c(Runnable runnable, Executor executor) {
        ezd ezdVar;
        ezd ezdVar2 = ezd.d;
        if (executor == null) {
            xad.f("Executor was null.");
            return;
        }
        if (!isDone() && (ezdVar = this.b) != ezdVar2) {
            ezd ezdVar3 = new ezd(runnable, executor);
            do {
                ezdVar3.c = ezdVar;
                if (szd.h.e(this, ezdVar, ezdVar3)) {
                    return;
                } else {
                    ezdVar = this.b;
                }
            } while (ezdVar != ezdVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        azd azdVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof bzd)) {
            return false;
        }
        if (szd.f) {
            azdVar = new azd(z, new CancellationException("Future.cancel() was called."));
        } else {
            azdVar = z ? azd.c : azd.d;
            Objects.requireNonNull(azdVar);
        }
        boolean z2 = false;
        while (true) {
            if (szd.h.f(this, obj, azdVar)) {
                j(this);
                if (!(obj instanceof bzd)) {
                    break;
                }
                q2e q2eVar = ((bzd) obj).b;
                if (!(q2eVar instanceof k4e)) {
                    q2eVar.cancel(z);
                    break;
                }
                this = (k4e) q2eVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof bzd)) {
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

    @Override // szd
    public final Throwable d() {
        if (!(this instanceof k4e)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof dzd) {
            return ((dzd) obj).a;
        }
        return null;
    }

    public final String f() {
        q2e q2eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (q2eVar == null) {
            return null;
        }
        String x = io4.x("inputFuture=[", q2eVar.toString(), "]");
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
        mzd mzdVar = mzd.c;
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
            mzd mzdVar2 = this.c;
            if (mzdVar2 != mzdVar) {
                mzd mzdVar3 = new mzd();
                while (true) {
                    ygf ygfVar = szd.h;
                    ygfVar.c(mzdVar3, mzdVar2);
                    j2 = j3;
                    if (!ygfVar.g(this, mzdVar2, mzdVar3)) {
                        mzdVar2 = this.c;
                        if (mzdVar2 == mzdVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(mzdVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(mzdVar3);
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
            String k4eVar = toString();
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
                    concat = ct8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(io4.x(str, " for ", k4eVar));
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
        return this.a instanceof azd;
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
        if (this.a instanceof azd) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof bzd) {
                sb.append(", setFuture=[");
                q2e q2eVar = ((bzd) obj).b;
                try {
                    if (q2eVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(q2eVar);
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
                    ct8.A(", info=[", concat, "]", sb);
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
        mzd mzdVar = mzd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            mzd mzdVar2 = this.c;
            if (mzdVar2 != mzdVar) {
                mzd mzdVar3 = new mzd();
                do {
                    ygf ygfVar = szd.h;
                    ygfVar.c(mzdVar3, mzdVar2);
                    if (ygfVar.g(this, mzdVar2, mzdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(mzdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    mzdVar2 = this.c;
                } while (mzdVar2 != mzdVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
