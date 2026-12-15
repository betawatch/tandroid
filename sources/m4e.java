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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class m4e extends uzd implements s2e {
    public s2e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof czd) {
            RuntimeException runtimeException = ((czd) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof fzd)) {
            if (obj == uzd.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((fzd) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        uzd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(fzd.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof dzd);
    }

    public static Object h(s2e s2eVar) {
        Object obj;
        Throwable d;
        if (s2eVar instanceof m4e) {
            Object obj2 = ((m4e) s2eVar).a;
            if (obj2 instanceof czd) {
                czd czdVar = (czd) obj2;
                if (czdVar.a) {
                    RuntimeException runtimeException = czdVar.b;
                    obj2 = runtimeException != null ? new czd(false, runtimeException) : czd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((s2eVar instanceof uzd) && (d = ((uzd) s2eVar).d()) != null) {
            return new fzd(d);
        }
        boolean isCancelled = s2eVar.isCancelled();
        boolean z = true;
        if ((!uzd.f) && isCancelled) {
            czd czdVar2 = czd.d;
            Objects.requireNonNull(czdVar2);
            return czdVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = s2eVar.get();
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
                return new fzd(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new fzd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(s2eVar)), e2)) : new czd(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new czd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(s2eVar)), e3)) : new fzd(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new fzd(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new czd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(s2eVar)))) : obj == null ? uzd.d : obj;
    }

    public static void j(m4e m4eVar) {
        gzd gzdVar;
        gzd gzdVar2 = null;
        while (true) {
            m4eVar.getClass();
            for (ozd b = uzd.h.b(m4eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            s2e s2eVar = m4eVar.n;
            if ((s2eVar != null) & (m4eVar.a instanceof czd)) {
                Object obj = m4eVar.a;
                s2eVar.cancel((obj instanceof czd) && ((czd) obj).a);
            }
            ScheduledFuture scheduledFuture = m4eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            m4eVar.n = null;
            m4eVar.r = null;
            gzd gzdVar3 = gzdVar2;
            gzd a = uzd.h.a(m4eVar);
            gzd gzdVar4 = gzdVar3;
            while (a != null) {
                gzd gzdVar5 = a.c;
                a.c = gzdVar4;
                gzdVar4 = a;
                a = gzdVar5;
            }
            while (gzdVar4 != null) {
                Runnable runnable = gzdVar4.a;
                gzdVar = gzdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof dzd) {
                    dzd dzdVar = (dzd) runnable;
                    m4eVar = dzdVar.a;
                    if (m4eVar.a == dzdVar) {
                        if (uzd.h.f(m4eVar, dzdVar, h(dzdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = gzdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                gzdVar4 = gzdVar;
            }
            return;
            gzdVar2 = gzdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            uzd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", jo4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // s2e
    public final void c(Runnable runnable, Executor executor) {
        gzd gzdVar;
        gzd gzdVar2 = gzd.d;
        if (executor == null) {
            zad.f("Executor was null.");
            return;
        }
        if (!isDone() && (gzdVar = this.b) != gzdVar2) {
            gzd gzdVar3 = new gzd(runnable, executor);
            do {
                gzdVar3.c = gzdVar;
                if (uzd.h.e(this, gzdVar, gzdVar3)) {
                    return;
                } else {
                    gzdVar = this.b;
                }
            } while (gzdVar != gzdVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        czd czdVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof dzd)) {
            return false;
        }
        if (uzd.f) {
            czdVar = new czd(z, new CancellationException("Future.cancel() was called."));
        } else {
            czdVar = z ? czd.c : czd.d;
            Objects.requireNonNull(czdVar);
        }
        boolean z2 = false;
        while (true) {
            if (uzd.h.f(this, obj, czdVar)) {
                j(this);
                if (!(obj instanceof dzd)) {
                    break;
                }
                s2e s2eVar = ((dzd) obj).b;
                if (!(s2eVar instanceof m4e)) {
                    s2eVar.cancel(z);
                    break;
                }
                this = (m4e) s2eVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof dzd)) {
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

    @Override // uzd
    public final Throwable d() {
        if (!(this instanceof m4e)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof fzd) {
            return ((fzd) obj).a;
        }
        return null;
    }

    public final String f() {
        s2e s2eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (s2eVar == null) {
            return null;
        }
        String x = jo4.x("inputFuture=[", s2eVar.toString(), "]");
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
        ozd ozdVar = ozd.c;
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
            ozd ozdVar2 = this.c;
            if (ozdVar2 != ozdVar) {
                ozd ozdVar3 = new ozd();
                while (true) {
                    ahf ahfVar = uzd.h;
                    ahfVar.c(ozdVar3, ozdVar2);
                    j2 = j3;
                    if (!ahfVar.g(this, ozdVar2, ozdVar3)) {
                        ozdVar2 = this.c;
                        if (ozdVar2 == ozdVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(ozdVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(ozdVar3);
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
            String m4eVar = toString();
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
                    concat = dt8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(jo4.x(str, " for ", m4eVar));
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
        return this.a instanceof czd;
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
        if (this.a instanceof czd) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof dzd) {
                sb.append(", setFuture=[");
                s2e s2eVar = ((dzd) obj).b;
                try {
                    if (s2eVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(s2eVar);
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
                    dt8.A(", info=[", concat, "]", sb);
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
        ozd ozdVar = ozd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            ozd ozdVar2 = this.c;
            if (ozdVar2 != ozdVar) {
                ozd ozdVar3 = new ozd();
                do {
                    ahf ahfVar = uzd.h;
                    ahfVar.c(ozdVar3, ozdVar2);
                    if (ahfVar.g(this, ozdVar2, ozdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(ozdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    ozdVar2 = this.c;
                } while (ozdVar2 != ozdVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
