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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class f2h extends oxg implements l0h {
    public l0h n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof xwg) {
            RuntimeException runtimeException = ((xwg) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof zwg)) {
            if (obj == oxg.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((zwg) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        oxg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(zwg.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof ywg);
    }

    public static Object h(l0h l0hVar) {
        Object obj;
        Throwable d;
        if (l0hVar instanceof f2h) {
            Object obj2 = ((f2h) l0hVar).a;
            if (obj2 instanceof xwg) {
                xwg xwgVar = (xwg) obj2;
                if (xwgVar.a) {
                    RuntimeException runtimeException = xwgVar.b;
                    obj2 = runtimeException != null ? new xwg(false, runtimeException) : xwg.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((l0hVar instanceof oxg) && (d = ((oxg) l0hVar).d()) != null) {
            return new zwg(d);
        }
        boolean isCancelled = l0hVar.isCancelled();
        boolean z = true;
        if ((!oxg.f) && isCancelled) {
            xwg xwgVar2 = xwg.d;
            Objects.requireNonNull(xwgVar2);
            return xwgVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = l0hVar.get();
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
                return new zwg(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new zwg(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(l0hVar)), e2)) : new xwg(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new xwg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(l0hVar)), e3)) : new zwg(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new zwg(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new xwg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(l0hVar)))) : obj == null ? oxg.d : obj;
    }

    public static void j(f2h f2hVar) {
        axg axgVar;
        axg axgVar2 = null;
        while (true) {
            f2hVar.getClass();
            for (ixg b = oxg.h.b(f2hVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            l0h l0hVar = f2hVar.n;
            if ((l0hVar != null) & (f2hVar.a instanceof xwg)) {
                Object obj = f2hVar.a;
                l0hVar.cancel((obj instanceof xwg) && ((xwg) obj).a);
            }
            ScheduledFuture scheduledFuture = f2hVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            f2hVar.n = null;
            f2hVar.r = null;
            axg axgVar3 = axgVar2;
            axg a = oxg.h.a(f2hVar);
            axg axgVar4 = axgVar3;
            while (a != null) {
                axg axgVar5 = a.c;
                a.c = axgVar4;
                axgVar4 = a;
                a = axgVar5;
            }
            while (axgVar4 != null) {
                Runnable runnable = axgVar4.a;
                axgVar = axgVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof ywg) {
                    ywg ywgVar = (ywg) runnable;
                    f2hVar = ywgVar.a;
                    if (f2hVar.a == ywgVar) {
                        if (oxg.h.f(f2hVar, ywgVar, h(ywgVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = axgVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                axgVar4 = axgVar;
            }
            return;
            axgVar2 = axgVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            oxg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", zo6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // l0h
    public final void c(Runnable runnable, Executor executor) {
        axg axgVar;
        axg axgVar2 = axg.d;
        if (executor == null) {
            scg.i("Executor was null.");
            return;
        }
        if (!isDone() && (axgVar = this.b) != axgVar2) {
            axg axgVar3 = new axg(runnable, executor);
            do {
                axgVar3.c = axgVar;
                if (oxg.h.e(this, axgVar, axgVar3)) {
                    return;
                } else {
                    axgVar = this.b;
                }
            } while (axgVar != axgVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        xwg xwgVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof ywg)) {
            return false;
        }
        if (oxg.f) {
            xwgVar = new xwg(z, new CancellationException("Future.cancel() was called."));
        } else {
            xwgVar = z ? xwg.c : xwg.d;
            Objects.requireNonNull(xwgVar);
        }
        boolean z2 = false;
        while (true) {
            if (oxg.h.f(this, obj, xwgVar)) {
                j(this);
                if (!(obj instanceof ywg)) {
                    break;
                }
                l0h l0hVar = ((ywg) obj).b;
                if (!(l0hVar instanceof f2h)) {
                    l0hVar.cancel(z);
                    break;
                }
                this = (f2h) l0hVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof ywg)) {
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

    @Override // oxg
    public final Throwable d() {
        if (!(this instanceof f2h)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof zwg) {
            return ((zwg) obj).a;
        }
        return null;
    }

    public final String f() {
        l0h l0hVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (l0hVar == null) {
            return null;
        }
        String o = zo6.o("inputFuture=[", l0hVar.toString(), "]");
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
        ixg ixgVar = ixg.c;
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
            ixg ixgVar2 = this.c;
            if (ixgVar2 != ixgVar) {
                ixg ixgVar3 = new ixg();
                while (true) {
                    uhi uhiVar = oxg.h;
                    uhiVar.c(ixgVar3, ixgVar2);
                    j2 = j3;
                    if (!uhiVar.g(this, ixgVar2, ixgVar3)) {
                        ixgVar2 = this.c;
                        if (ixgVar2 == ixgVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(ixgVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(ixgVar3);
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
            String f2hVar = toString();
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
                    concat = qp8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(zo6.o(str, " for ", f2hVar));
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
        return this.a instanceof xwg;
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
        if (this.a instanceof xwg) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof ywg) {
                sb.append(", setFuture=[");
                l0h l0hVar = ((ywg) obj).b;
                try {
                    if (l0hVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(l0hVar);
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
                    qp8.A(", info=[", concat, "]", sb);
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
        ixg ixgVar = ixg.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            ixg ixgVar2 = this.c;
            if (ixgVar2 != ixgVar) {
                ixg ixgVar3 = new ixg();
                do {
                    uhi uhiVar = oxg.h;
                    uhiVar.c(ixgVar3, ixgVar2);
                    if (uhiVar.g(this, ixgVar2, ixgVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(ixgVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    ixgVar2 = this.c;
                } while (ixgVar2 != ixgVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
