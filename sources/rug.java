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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rug extends aqg implements xsg {
    public xsg n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof ipg) {
            RuntimeException runtimeException = ((ipg) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof lpg)) {
            if (obj == aqg.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((lpg) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        aqg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(lpg.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof jpg);
    }

    public static Object h(xsg xsgVar) {
        Object obj;
        Throwable d;
        if (xsgVar instanceof rug) {
            Object obj2 = ((rug) xsgVar).a;
            if (obj2 instanceof ipg) {
                ipg ipgVar = (ipg) obj2;
                if (ipgVar.a) {
                    RuntimeException runtimeException = ipgVar.b;
                    obj2 = runtimeException != null ? new ipg(false, runtimeException) : ipg.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((xsgVar instanceof aqg) && (d = ((aqg) xsgVar).d()) != null) {
            return new lpg(d);
        }
        boolean isCancelled = xsgVar.isCancelled();
        boolean z = true;
        if ((!aqg.f) && isCancelled) {
            ipg ipgVar2 = ipg.d;
            Objects.requireNonNull(ipgVar2);
            return ipgVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = xsgVar.get();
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
                return new lpg(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new lpg(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(xsgVar)), e2)) : new ipg(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new ipg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(xsgVar)), e3)) : new lpg(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new lpg(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new ipg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(xsgVar)))) : obj == null ? aqg.d : obj;
    }

    public static void j(rug rugVar) {
        mpg mpgVar;
        mpg mpgVar2 = null;
        while (true) {
            rugVar.getClass();
            for (upg b = aqg.h.b(rugVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            xsg xsgVar = rugVar.n;
            if ((xsgVar != null) & (rugVar.a instanceof ipg)) {
                Object obj = rugVar.a;
                xsgVar.cancel((obj instanceof ipg) && ((ipg) obj).a);
            }
            ScheduledFuture scheduledFuture = rugVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            rugVar.n = null;
            rugVar.r = null;
            mpg mpgVar3 = mpgVar2;
            mpg a = aqg.h.a(rugVar);
            mpg mpgVar4 = mpgVar3;
            while (a != null) {
                mpg mpgVar5 = a.c;
                a.c = mpgVar4;
                mpgVar4 = a;
                a = mpgVar5;
            }
            while (mpgVar4 != null) {
                Runnable runnable = mpgVar4.a;
                mpgVar = mpgVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof jpg) {
                    jpg jpgVar = (jpg) runnable;
                    rugVar = jpgVar.a;
                    if (rugVar.a == jpgVar) {
                        if (aqg.h.f(rugVar, jpgVar, h(jpgVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = mpgVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                mpgVar4 = mpgVar;
            }
            return;
            mpgVar2 = mpgVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            aqg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", zt6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // xsg
    public final void c(Runnable runnable, Executor executor) {
        mpg mpgVar;
        mpg mpgVar2 = mpg.d;
        if (executor == null) {
            i3g.j("Executor was null.");
            return;
        }
        if (!isDone() && (mpgVar = this.b) != mpgVar2) {
            mpg mpgVar3 = new mpg(runnable, executor);
            do {
                mpgVar3.c = mpgVar;
                if (aqg.h.e(this, mpgVar, mpgVar3)) {
                    return;
                } else {
                    mpgVar = this.b;
                }
            } while (mpgVar != mpgVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ipg ipgVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof jpg)) {
            return false;
        }
        if (aqg.f) {
            ipgVar = new ipg(z, new CancellationException("Future.cancel() was called."));
        } else {
            ipgVar = z ? ipg.c : ipg.d;
            Objects.requireNonNull(ipgVar);
        }
        boolean z2 = false;
        while (true) {
            if (aqg.h.f(this, obj, ipgVar)) {
                j(this);
                if (!(obj instanceof jpg)) {
                    break;
                }
                xsg xsgVar = ((jpg) obj).b;
                if (!(xsgVar instanceof rug)) {
                    xsgVar.cancel(z);
                    break;
                }
                this = (rug) xsgVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof jpg)) {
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

    @Override // aqg
    public final Throwable d() {
        if (!(this instanceof rug)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof lpg) {
            return ((lpg) obj).a;
        }
        return null;
    }

    public final String f() {
        xsg xsgVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (xsgVar == null) {
            return null;
        }
        String o = zt6.o("inputFuture=[", xsgVar.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return o + ", remaining delay=[" + delay + " ms]";
            }
        }
        return o;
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
        upg upgVar = upg.c;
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
            upg upgVar2 = this.c;
            if (upgVar2 != upgVar) {
                upg upgVar3 = new upg();
                while (true) {
                    a8i a8iVar = aqg.h;
                    a8iVar.c(upgVar3, upgVar2);
                    j2 = j3;
                    if (!a8iVar.g(this, upgVar2, upgVar3)) {
                        upgVar2 = this.c;
                        if (upgVar2 == upgVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(upgVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(upgVar3);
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
            String rugVar = toString();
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
                    concat = nu8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(zt6.o(str, " for ", rugVar));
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
        return this.a instanceof ipg;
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
        if (this.a instanceof ipg) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof jpg) {
                sb.append(", setFuture=[");
                xsg xsgVar = ((jpg) obj).b;
                try {
                    if (xsgVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(xsgVar);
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
                    nu8.A(", info=[", concat, "]", sb);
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
        upg upgVar = upg.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            upg upgVar2 = this.c;
            if (upgVar2 != upgVar) {
                upg upgVar3 = new upg();
                do {
                    a8i a8iVar = aqg.h;
                    a8iVar.c(upgVar3, upgVar2);
                    if (a8iVar.g(this, upgVar2, upgVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(upgVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    upgVar2 = this.c;
                } while (upgVar2 != upgVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
