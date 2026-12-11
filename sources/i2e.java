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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class i2e extends qxd implements n0e {
    public n0e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof ywd) {
            RuntimeException runtimeException = ((ywd) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof bxd)) {
            if (obj == qxd.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((bxd) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        qxd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(bxd.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof zwd);
    }

    public static Object h(n0e n0eVar) {
        Object obj;
        Throwable d;
        if (n0eVar instanceof i2e) {
            Object obj2 = ((i2e) n0eVar).a;
            if (obj2 instanceof ywd) {
                ywd ywdVar = (ywd) obj2;
                if (ywdVar.a) {
                    RuntimeException runtimeException = ywdVar.b;
                    obj2 = runtimeException != null ? new ywd(false, runtimeException) : ywd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((n0eVar instanceof qxd) && (d = ((qxd) n0eVar).d()) != null) {
            return new bxd(d);
        }
        boolean isCancelled = n0eVar.isCancelled();
        boolean z = true;
        if ((!qxd.f) && isCancelled) {
            ywd ywdVar2 = ywd.d;
            Objects.requireNonNull(ywdVar2);
            return ywdVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = n0eVar.get();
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
                return new bxd(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new bxd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(n0eVar)), e2)) : new ywd(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new ywd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(n0eVar)), e3)) : new bxd(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new bxd(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new ywd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(n0eVar)))) : obj == null ? qxd.d : obj;
    }

    public static void j(i2e i2eVar) {
        cxd cxdVar;
        cxd cxdVar2 = null;
        while (true) {
            i2eVar.getClass();
            for (kxd b = qxd.h.b(i2eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            n0e n0eVar = i2eVar.n;
            if ((n0eVar != null) & (i2eVar.a instanceof ywd)) {
                Object obj = i2eVar.a;
                n0eVar.cancel((obj instanceof ywd) && ((ywd) obj).a);
            }
            ScheduledFuture scheduledFuture = i2eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            i2eVar.n = null;
            i2eVar.r = null;
            cxd cxdVar3 = cxdVar2;
            cxd a = qxd.h.a(i2eVar);
            cxd cxdVar4 = cxdVar3;
            while (a != null) {
                cxd cxdVar5 = a.c;
                a.c = cxdVar4;
                cxdVar4 = a;
                a = cxdVar5;
            }
            while (cxdVar4 != null) {
                Runnable runnable = cxdVar4.a;
                cxdVar = cxdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof zwd) {
                    zwd zwdVar = (zwd) runnable;
                    i2eVar = zwdVar.a;
                    if (i2eVar.a == zwdVar) {
                        if (qxd.h.f(i2eVar, zwdVar, h(zwdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = cxdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                cxdVar4 = cxdVar;
            }
            return;
            cxdVar2 = cxdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            qxd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ah4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // n0e
    public final void c(Runnable runnable, Executor executor) {
        cxd cxdVar;
        cxd cxdVar2 = cxd.d;
        if (executor == null) {
            t8d.i("Executor was null.");
            return;
        }
        if (!isDone() && (cxdVar = this.b) != cxdVar2) {
            cxd cxdVar3 = new cxd(runnable, executor);
            do {
                cxdVar3.c = cxdVar;
                if (qxd.h.e(this, cxdVar, cxdVar3)) {
                    return;
                } else {
                    cxdVar = this.b;
                }
            } while (cxdVar != cxdVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ywd ywdVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof zwd)) {
            return false;
        }
        if (qxd.f) {
            ywdVar = new ywd(z, new CancellationException("Future.cancel() was called."));
        } else {
            ywdVar = z ? ywd.c : ywd.d;
            Objects.requireNonNull(ywdVar);
        }
        boolean z2 = false;
        while (true) {
            if (qxd.h.f(this, obj, ywdVar)) {
                j(this);
                if (!(obj instanceof zwd)) {
                    break;
                }
                n0e n0eVar = ((zwd) obj).b;
                if (!(n0eVar instanceof i2e)) {
                    n0eVar.cancel(z);
                    break;
                }
                this = (i2e) n0eVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof zwd)) {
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

    @Override // qxd
    public final Throwable d() {
        if (!(this instanceof i2e)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof bxd) {
            return ((bxd) obj).a;
        }
        return null;
    }

    public final String f() {
        n0e n0eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (n0eVar == null) {
            return null;
        }
        String y = ah4.y("inputFuture=[", n0eVar.toString(), "]");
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
        kxd kxdVar = kxd.c;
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
            kxd kxdVar2 = this.c;
            if (kxdVar2 != kxdVar) {
                kxd kxdVar3 = new kxd();
                while (true) {
                    vef vefVar = qxd.h;
                    vefVar.c(kxdVar3, kxdVar2);
                    j2 = j3;
                    if (!vefVar.g(this, kxdVar2, kxdVar3)) {
                        kxdVar2 = this.c;
                        if (kxdVar2 == kxdVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(kxdVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(kxdVar3);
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
            String i2eVar = toString();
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
                    concat = zr8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(ah4.y(str, " for ", i2eVar));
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
        return this.a instanceof ywd;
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
        if (this.a instanceof ywd) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof zwd) {
                sb.append(", setFuture=[");
                n0e n0eVar = ((zwd) obj).b;
                try {
                    if (n0eVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(n0eVar);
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
                    zr8.z(", info=[", concat, "]", sb);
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
        kxd kxdVar = kxd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            kxd kxdVar2 = this.c;
            if (kxdVar2 != kxdVar) {
                kxd kxdVar3 = new kxd();
                do {
                    vef vefVar = qxd.h;
                    vefVar.c(kxdVar3, kxdVar2);
                    if (vefVar.g(this, kxdVar2, kxdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(kxdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    kxdVar2 = this.c;
                } while (kxdVar2 != kxdVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
