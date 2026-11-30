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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gwd extends ord implements mud {
    public mud n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof wqd) {
            RuntimeException runtimeException = ((wqd) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof zqd)) {
            if (obj == ord.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((zqd) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        ord.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(zqd.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof xqd);
    }

    public static Object h(mud mudVar) {
        Object obj;
        Throwable d;
        if (mudVar instanceof gwd) {
            Object obj2 = ((gwd) mudVar).a;
            if (obj2 instanceof wqd) {
                wqd wqdVar = (wqd) obj2;
                if (wqdVar.a) {
                    RuntimeException runtimeException = wqdVar.b;
                    obj2 = runtimeException != null ? new wqd(false, runtimeException) : wqd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((mudVar instanceof ord) && (d = ((ord) mudVar).d()) != null) {
            return new zqd(d);
        }
        boolean isCancelled = mudVar.isCancelled();
        boolean z = true;
        if ((!ord.f) && isCancelled) {
            wqd wqdVar2 = wqd.d;
            Objects.requireNonNull(wqdVar2);
            return wqdVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = mudVar.get();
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
                return new zqd(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new zqd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(mudVar)), e2)) : new wqd(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new wqd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(mudVar)), e3)) : new zqd(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new zqd(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new wqd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(mudVar)))) : obj == null ? ord.d : obj;
    }

    public static void j(gwd gwdVar) {
        ard ardVar;
        ard ardVar2 = null;
        while (true) {
            gwdVar.getClass();
            for (ird b = ord.h.b(gwdVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            mud mudVar = gwdVar.n;
            if ((mudVar != null) & (gwdVar.a instanceof wqd)) {
                Object obj = gwdVar.a;
                mudVar.cancel((obj instanceof wqd) && ((wqd) obj).a);
            }
            ScheduledFuture scheduledFuture = gwdVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            gwdVar.n = null;
            gwdVar.r = null;
            ard ardVar3 = ardVar2;
            ard a = ord.h.a(gwdVar);
            ard ardVar4 = ardVar3;
            while (a != null) {
                ard ardVar5 = a.c;
                a.c = ardVar4;
                ardVar4 = a;
                a = ardVar5;
            }
            while (ardVar4 != null) {
                Runnable runnable = ardVar4.a;
                ardVar = ardVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof xqd) {
                    xqd xqdVar = (xqd) runnable;
                    gwdVar = xqdVar.a;
                    if (gwdVar.a == xqdVar) {
                        if (ord.h.f(gwdVar, xqdVar, h(xqdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = ardVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                ardVar4 = ardVar;
            }
            return;
            ardVar2 = ardVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            ord.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", me4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // mud
    public final void c(Runnable runnable, Executor executor) {
        ard ardVar;
        ard ardVar2 = ard.d;
        if (executor == null) {
            m6d.h("Executor was null.");
            return;
        }
        if (!isDone() && (ardVar = this.b) != ardVar2) {
            ard ardVar3 = new ard(runnable, executor);
            do {
                ardVar3.c = ardVar;
                if (ord.h.e(this, ardVar, ardVar3)) {
                    return;
                } else {
                    ardVar = this.b;
                }
            } while (ardVar != ardVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        wqd wqdVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof xqd)) {
            return false;
        }
        if (ord.f) {
            wqdVar = new wqd(z, new CancellationException("Future.cancel() was called."));
        } else {
            wqdVar = z ? wqd.c : wqd.d;
            Objects.requireNonNull(wqdVar);
        }
        boolean z2 = false;
        while (true) {
            if (ord.h.f(this, obj, wqdVar)) {
                j(this);
                if (!(obj instanceof xqd)) {
                    break;
                }
                mud mudVar = ((xqd) obj).b;
                if (!(mudVar instanceof gwd)) {
                    mudVar.cancel(z);
                    break;
                }
                this = (gwd) mudVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof xqd)) {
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

    @Override // ord
    public final Throwable d() {
        if (!(this instanceof gwd)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof zqd) {
            return ((zqd) obj).a;
        }
        return null;
    }

    public final String f() {
        mud mudVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (mudVar == null) {
            return null;
        }
        String y = me4.y("inputFuture=[", mudVar.toString(), "]");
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
        ird irdVar = ird.c;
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
            ird irdVar2 = this.c;
            if (irdVar2 != irdVar) {
                ird irdVar3 = new ird();
                while (true) {
                    m8f m8fVar = ord.h;
                    m8fVar.c(irdVar3, irdVar2);
                    j2 = j3;
                    if (!m8fVar.g(this, irdVar2, irdVar3)) {
                        irdVar2 = this.c;
                        if (irdVar2 == irdVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(irdVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(irdVar3);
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
            String gwdVar = toString();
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
                    concat = km8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(me4.y(str, " for ", gwdVar));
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
        return this.a instanceof wqd;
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
        if (this.a instanceof wqd) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof xqd) {
                sb.append(", setFuture=[");
                mud mudVar = ((xqd) obj).b;
                try {
                    if (mudVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(mudVar);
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
                    km8.z(", info=[", concat, "]", sb);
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
        ird irdVar = ird.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            ird irdVar2 = this.c;
            if (irdVar2 != irdVar) {
                ird irdVar3 = new ird();
                do {
                    m8f m8fVar = ord.h;
                    m8fVar.c(irdVar3, irdVar2);
                    if (m8fVar.g(this, irdVar2, irdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(irdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    irdVar2 = this.c;
                } while (irdVar2 != irdVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
