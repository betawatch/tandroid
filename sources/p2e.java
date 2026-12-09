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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class p2e extends xxd implements u0e {
    public u0e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof fxd) {
            RuntimeException runtimeException = ((fxd) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof ixd)) {
            if (obj == xxd.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((ixd) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        xxd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(ixd.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof gxd);
    }

    public static Object h(u0e u0eVar) {
        Object obj;
        Throwable d;
        if (u0eVar instanceof p2e) {
            Object obj2 = ((p2e) u0eVar).a;
            if (obj2 instanceof fxd) {
                fxd fxdVar = (fxd) obj2;
                if (fxdVar.a) {
                    RuntimeException runtimeException = fxdVar.b;
                    obj2 = runtimeException != null ? new fxd(false, runtimeException) : fxd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((u0eVar instanceof xxd) && (d = ((xxd) u0eVar).d()) != null) {
            return new ixd(d);
        }
        boolean isCancelled = u0eVar.isCancelled();
        boolean z = true;
        if ((!xxd.f) && isCancelled) {
            fxd fxdVar2 = fxd.d;
            Objects.requireNonNull(fxdVar2);
            return fxdVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = u0eVar.get();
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
                return new ixd(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new ixd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(u0eVar)), e2)) : new fxd(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new fxd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(u0eVar)), e3)) : new ixd(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new ixd(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new fxd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(u0eVar)))) : obj == null ? xxd.d : obj;
    }

    public static void j(p2e p2eVar) {
        jxd jxdVar;
        jxd jxdVar2 = null;
        while (true) {
            p2eVar.getClass();
            for (rxd b = xxd.h.b(p2eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            u0e u0eVar = p2eVar.n;
            if ((u0eVar != null) & (p2eVar.a instanceof fxd)) {
                Object obj = p2eVar.a;
                u0eVar.cancel((obj instanceof fxd) && ((fxd) obj).a);
            }
            ScheduledFuture scheduledFuture = p2eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            p2eVar.n = null;
            p2eVar.r = null;
            jxd jxdVar3 = jxdVar2;
            jxd a = xxd.h.a(p2eVar);
            jxd jxdVar4 = jxdVar3;
            while (a != null) {
                jxd jxdVar5 = a.c;
                a.c = jxdVar4;
                jxdVar4 = a;
                a = jxdVar5;
            }
            while (jxdVar4 != null) {
                Runnable runnable = jxdVar4.a;
                jxdVar = jxdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof gxd) {
                    gxd gxdVar = (gxd) runnable;
                    p2eVar = gxdVar.a;
                    if (p2eVar.a == gxdVar) {
                        if (xxd.h.f(p2eVar, gxdVar, h(gxdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = jxdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                jxdVar4 = jxdVar;
            }
            return;
            jxdVar2 = jxdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            xxd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", bh4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // u0e
    public final void c(Runnable runnable, Executor executor) {
        jxd jxdVar;
        jxd jxdVar2 = jxd.d;
        if (executor == null) {
            c9d.i("Executor was null.");
            return;
        }
        if (!isDone() && (jxdVar = this.b) != jxdVar2) {
            jxd jxdVar3 = new jxd(runnable, executor);
            do {
                jxdVar3.c = jxdVar;
                if (xxd.h.e(this, jxdVar, jxdVar3)) {
                    return;
                } else {
                    jxdVar = this.b;
                }
            } while (jxdVar != jxdVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        fxd fxdVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof gxd)) {
            return false;
        }
        if (xxd.f) {
            fxdVar = new fxd(z, new CancellationException("Future.cancel() was called."));
        } else {
            fxdVar = z ? fxd.c : fxd.d;
            Objects.requireNonNull(fxdVar);
        }
        boolean z2 = false;
        while (true) {
            if (xxd.h.f(this, obj, fxdVar)) {
                j(this);
                if (!(obj instanceof gxd)) {
                    break;
                }
                u0e u0eVar = ((gxd) obj).b;
                if (!(u0eVar instanceof p2e)) {
                    u0eVar.cancel(z);
                    break;
                }
                this = (p2e) u0eVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof gxd)) {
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

    @Override // xxd
    public final Throwable d() {
        if (!(this instanceof p2e)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof ixd) {
            return ((ixd) obj).a;
        }
        return null;
    }

    public final String f() {
        u0e u0eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (u0eVar == null) {
            return null;
        }
        String y = bh4.y("inputFuture=[", u0eVar.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return y + ", remaining delay=[" + delay + " ms]";
            }
        }
        return y;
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
        rxd rxdVar = rxd.c;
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
            rxd rxdVar2 = this.c;
            if (rxdVar2 != rxdVar) {
                rxd rxdVar3 = new rxd();
                while (true) {
                    dff dffVar = xxd.h;
                    dffVar.c(rxdVar3, rxdVar2);
                    j2 = j3;
                    if (!dffVar.g(this, rxdVar2, rxdVar3)) {
                        rxdVar2 = this.c;
                        if (rxdVar2 == rxdVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(rxdVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(rxdVar3);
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
            String p2eVar = toString();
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
                    concat = js8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(bh4.y(str, " for ", p2eVar));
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
        return this.a instanceof fxd;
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
        if (this.a instanceof fxd) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof gxd) {
                sb.append(", setFuture=[");
                u0e u0eVar = ((gxd) obj).b;
                try {
                    if (u0eVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(u0eVar);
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
                    js8.z(", info=[", concat, "]", sb);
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
        rxd rxdVar = rxd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            rxd rxdVar2 = this.c;
            if (rxdVar2 != rxdVar) {
                rxd rxdVar3 = new rxd();
                do {
                    dff dffVar = xxd.h;
                    dffVar.c(rxdVar3, rxdVar2);
                    if (dffVar.g(this, rxdVar2, rxdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(rxdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    rxdVar2 = this.c;
                } while (rxdVar2 != rxdVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
