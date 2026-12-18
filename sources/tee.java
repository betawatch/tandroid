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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tee extends cae implements zce {
    public zce n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof k9e) {
            RuntimeException runtimeException = ((k9e) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof n9e)) {
            if (obj == cae.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((n9e) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        cae.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(n9e.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof l9e);
    }

    public static Object h(zce zceVar) {
        Object obj;
        Throwable d;
        if (zceVar instanceof tee) {
            Object obj2 = ((tee) zceVar).a;
            if (obj2 instanceof k9e) {
                k9e k9eVar = (k9e) obj2;
                if (k9eVar.a) {
                    RuntimeException runtimeException = k9eVar.b;
                    obj2 = runtimeException != null ? new k9e(false, runtimeException) : k9e.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((zceVar instanceof cae) && (d = ((cae) zceVar).d()) != null) {
            return new n9e(d);
        }
        boolean isCancelled = zceVar.isCancelled();
        boolean z = true;
        if ((!cae.f) && isCancelled) {
            k9e k9eVar2 = k9e.d;
            Objects.requireNonNull(k9eVar2);
            return k9eVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = zceVar.get();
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
                return new n9e(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new n9e(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(zceVar)), e2)) : new k9e(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new k9e(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(zceVar)), e3)) : new n9e(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new n9e(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new k9e(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(zceVar)))) : obj == null ? cae.d : obj;
    }

    public static void j(tee teeVar) {
        o9e o9eVar;
        o9e o9eVar2 = null;
        while (true) {
            teeVar.getClass();
            for (w9e b = cae.h.b(teeVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            zce zceVar = teeVar.n;
            if ((zceVar != null) & (teeVar.a instanceof k9e)) {
                Object obj = teeVar.a;
                zceVar.cancel((obj instanceof k9e) && ((k9e) obj).a);
            }
            ScheduledFuture scheduledFuture = teeVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            teeVar.n = null;
            teeVar.r = null;
            o9e o9eVar3 = o9eVar2;
            o9e a = cae.h.a(teeVar);
            o9e o9eVar4 = o9eVar3;
            while (a != null) {
                o9e o9eVar5 = a.c;
                a.c = o9eVar4;
                o9eVar4 = a;
                a = o9eVar5;
            }
            while (o9eVar4 != null) {
                Runnable runnable = o9eVar4.a;
                o9eVar = o9eVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof l9e) {
                    l9e l9eVar = (l9e) runnable;
                    teeVar = l9eVar.a;
                    if (teeVar.a == l9eVar) {
                        if (cae.h.f(teeVar, l9eVar, h(l9eVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = o9eVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                o9eVar4 = o9eVar;
            }
            return;
            o9eVar2 = o9eVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            cae.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ny6.n("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // zce
    public final void c(Runnable runnable, Executor executor) {
        o9e o9eVar;
        o9e o9eVar2 = o9e.d;
        if (executor == null) {
            ild.c("Executor was null.");
            return;
        }
        if (!isDone() && (o9eVar = this.b) != o9eVar2) {
            o9e o9eVar3 = new o9e(runnable, executor);
            do {
                o9eVar3.c = o9eVar;
                if (cae.h.e(this, o9eVar, o9eVar3)) {
                    return;
                } else {
                    o9eVar = this.b;
                }
            } while (o9eVar != o9eVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        k9e k9eVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof l9e)) {
            return false;
        }
        if (cae.f) {
            k9eVar = new k9e(z, new CancellationException("Future.cancel() was called."));
        } else {
            k9eVar = z ? k9e.c : k9e.d;
            Objects.requireNonNull(k9eVar);
        }
        boolean z2 = false;
        while (true) {
            if (cae.h.f(this, obj, k9eVar)) {
                j(this);
                if (!(obj instanceof l9e)) {
                    break;
                }
                zce zceVar = ((l9e) obj).b;
                if (!(zceVar instanceof tee)) {
                    zceVar.cancel(z);
                    break;
                }
                this = (tee) zceVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof l9e)) {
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

    @Override // cae
    public final Throwable d() {
        if (!(this instanceof tee)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof n9e) {
            return ((n9e) obj).a;
        }
        return null;
    }

    public final String f() {
        zce zceVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (zceVar == null) {
            return null;
        }
        String m = ny6.m("inputFuture=[", zceVar.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return m + ", remaining delay=[" + delay + " ms]";
            }
        }
        return m;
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
        w9e w9eVar = w9e.c;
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
            w9e w9eVar2 = this.c;
            if (w9eVar2 != w9eVar) {
                w9e w9eVar3 = new w9e();
                while (true) {
                    srf srfVar = cae.h;
                    srfVar.c(w9eVar3, w9eVar2);
                    j2 = j3;
                    if (!srfVar.g(this, w9eVar2, w9eVar3)) {
                        w9eVar2 = this.c;
                        if (w9eVar2 == w9eVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(w9eVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(w9eVar3);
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
            String teeVar = toString();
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
                    concat = wz8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(ny6.m(str, " for ", teeVar));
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
        return this.a instanceof k9e;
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
        if (this.a instanceof k9e) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof l9e) {
                sb.append(", setFuture=[");
                zce zceVar = ((l9e) obj).b;
                try {
                    if (zceVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(zceVar);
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
                    wz8.A(", info=[", concat, "]", sb);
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
        w9e w9eVar = w9e.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            w9e w9eVar2 = this.c;
            if (w9eVar2 != w9eVar) {
                w9e w9eVar3 = new w9e();
                do {
                    srf srfVar = cae.h;
                    srfVar.c(w9eVar3, w9eVar2);
                    if (srfVar.g(this, w9eVar2, w9eVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(w9eVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    w9eVar2 = this.c;
                } while (w9eVar2 != w9eVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
