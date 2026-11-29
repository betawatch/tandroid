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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class twd extends asd implements yud {
    public yud n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof ird) {
            RuntimeException runtimeException = ((ird) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof lrd)) {
            if (obj == asd.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((lrd) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        asd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(lrd.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof jrd);
    }

    public static Object h(yud yudVar) {
        Object obj;
        Throwable d;
        if (yudVar instanceof twd) {
            Object obj2 = ((twd) yudVar).a;
            if (obj2 instanceof ird) {
                ird irdVar = (ird) obj2;
                if (irdVar.a) {
                    RuntimeException runtimeException = irdVar.b;
                    obj2 = runtimeException != null ? new ird(false, runtimeException) : ird.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((yudVar instanceof asd) && (d = ((asd) yudVar).d()) != null) {
            return new lrd(d);
        }
        boolean isCancelled = yudVar.isCancelled();
        boolean z = true;
        if ((!asd.f) && isCancelled) {
            ird irdVar2 = ird.d;
            Objects.requireNonNull(irdVar2);
            return irdVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = yudVar.get();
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
                return new lrd(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new lrd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(yudVar)), e2)) : new ird(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new ird(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(yudVar)), e3)) : new lrd(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new lrd(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new ird(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(yudVar)))) : obj == null ? asd.d : obj;
    }

    public static void j(twd twdVar) {
        mrd mrdVar;
        mrd mrdVar2 = null;
        while (true) {
            twdVar.getClass();
            for (urd b = asd.h.b(twdVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            yud yudVar = twdVar.n;
            if ((yudVar != null) & (twdVar.a instanceof ird)) {
                Object obj = twdVar.a;
                yudVar.cancel((obj instanceof ird) && ((ird) obj).a);
            }
            ScheduledFuture scheduledFuture = twdVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            twdVar.n = null;
            twdVar.r = null;
            mrd mrdVar3 = mrdVar2;
            mrd a = asd.h.a(twdVar);
            mrd mrdVar4 = mrdVar3;
            while (a != null) {
                mrd mrdVar5 = a.c;
                a.c = mrdVar4;
                mrdVar4 = a;
                a = mrdVar5;
            }
            while (mrdVar4 != null) {
                Runnable runnable = mrdVar4.a;
                mrdVar = mrdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof jrd) {
                    jrd jrdVar = (jrd) runnable;
                    twdVar = jrdVar.a;
                    if (twdVar.a == jrdVar) {
                        if (asd.h.f(twdVar, jrdVar, h(jrdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = mrdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                mrdVar4 = mrdVar;
            }
            return;
            mrdVar2 = mrdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            asd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", te4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // yud
    public final void c(Runnable runnable, Executor executor) {
        mrd mrdVar;
        mrd mrdVar2 = mrd.d;
        if (executor == null) {
            w3d.j("Executor was null.");
            return;
        }
        if (!isDone() && (mrdVar = this.b) != mrdVar2) {
            mrd mrdVar3 = new mrd(runnable, executor);
            do {
                mrdVar3.c = mrdVar;
                if (asd.h.e(this, mrdVar, mrdVar3)) {
                    return;
                } else {
                    mrdVar = this.b;
                }
            } while (mrdVar != mrdVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ird irdVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof jrd)) {
            return false;
        }
        if (asd.f) {
            irdVar = new ird(z, new CancellationException("Future.cancel() was called."));
        } else {
            irdVar = z ? ird.c : ird.d;
            Objects.requireNonNull(irdVar);
        }
        boolean z2 = false;
        while (true) {
            if (asd.h.f(this, obj, irdVar)) {
                j(this);
                if (!(obj instanceof jrd)) {
                    break;
                }
                yud yudVar = ((jrd) obj).b;
                if (!(yudVar instanceof twd)) {
                    yudVar.cancel(z);
                    break;
                }
                this = (twd) yudVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof jrd)) {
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

    @Override // asd
    public final Throwable d() {
        if (!(this instanceof twd)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof lrd) {
            return ((lrd) obj).a;
        }
        return null;
    }

    public final String f() {
        yud yudVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (yudVar == null) {
            return null;
        }
        String y = te4.y("inputFuture=[", yudVar.toString(), "]");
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
        urd urdVar = urd.c;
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
            urd urdVar2 = this.c;
            if (urdVar2 != urdVar) {
                urd urdVar3 = new urd();
                while (true) {
                    y8f y8fVar = asd.h;
                    y8fVar.c(urdVar3, urdVar2);
                    j2 = j3;
                    if (!y8fVar.g(this, urdVar2, urdVar3)) {
                        urdVar2 = this.c;
                        if (urdVar2 == urdVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(urdVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(urdVar3);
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
            String twdVar = toString();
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
                    concat = um8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(te4.y(str, " for ", twdVar));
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
        return this.a instanceof ird;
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
        if (this.a instanceof ird) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof jrd) {
                sb.append(", setFuture=[");
                yud yudVar = ((jrd) obj).b;
                try {
                    if (yudVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(yudVar);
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
                    um8.z(", info=[", concat, "]", sb);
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
        urd urdVar = urd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            urd urdVar2 = this.c;
            if (urdVar2 != urdVar) {
                urd urdVar3 = new urd();
                do {
                    y8f y8fVar = asd.h;
                    y8fVar.c(urdVar3, urdVar2);
                    if (y8fVar.g(this, urdVar2, urdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(urdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    urdVar2 = this.c;
                } while (urdVar2 != urdVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
