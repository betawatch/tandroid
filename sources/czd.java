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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class czd extends lud implements ixd {
    public ixd n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof ttd) {
            RuntimeException runtimeException = ((ttd) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof wtd)) {
            if (obj == lud.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((wtd) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        lud.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(wtd.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof utd);
    }

    public static Object h(ixd ixdVar) {
        Object obj;
        Throwable d;
        if (ixdVar instanceof czd) {
            Object obj2 = ((czd) ixdVar).a;
            if (obj2 instanceof ttd) {
                ttd ttdVar = (ttd) obj2;
                if (ttdVar.a) {
                    RuntimeException runtimeException = ttdVar.b;
                    obj2 = runtimeException != null ? new ttd(false, runtimeException) : ttd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((ixdVar instanceof lud) && (d = ((lud) ixdVar).d()) != null) {
            return new wtd(d);
        }
        boolean isCancelled = ixdVar.isCancelled();
        boolean z = true;
        if ((!lud.f) && isCancelled) {
            ttd ttdVar2 = ttd.d;
            Objects.requireNonNull(ttdVar2);
            return ttdVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = ixdVar.get();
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
                return new wtd(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new wtd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(ixdVar)), e2)) : new ttd(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new ttd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(ixdVar)), e3)) : new wtd(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new wtd(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new ttd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(ixdVar)))) : obj == null ? lud.d : obj;
    }

    public static void j(czd czdVar) {
        xtd xtdVar;
        xtd xtdVar2 = null;
        while (true) {
            czdVar.getClass();
            for (fud b = lud.h.b(czdVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            ixd ixdVar = czdVar.n;
            if ((ixdVar != null) & (czdVar.a instanceof ttd)) {
                Object obj = czdVar.a;
                ixdVar.cancel((obj instanceof ttd) && ((ttd) obj).a);
            }
            ScheduledFuture scheduledFuture = czdVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            czdVar.n = null;
            czdVar.r = null;
            xtd xtdVar3 = xtdVar2;
            xtd a = lud.h.a(czdVar);
            xtd xtdVar4 = xtdVar3;
            while (a != null) {
                xtd xtdVar5 = a.c;
                a.c = xtdVar4;
                xtdVar4 = a;
                a = xtdVar5;
            }
            while (xtdVar4 != null) {
                Runnable runnable = xtdVar4.a;
                xtdVar = xtdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof utd) {
                    utd utdVar = (utd) runnable;
                    czdVar = utdVar.a;
                    if (czdVar.a == utdVar) {
                        if (lud.h.f(czdVar, utdVar, h(utdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = xtdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                xtdVar4 = xtdVar;
            }
            return;
            xtdVar2 = xtdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            lud.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", nf4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // ixd
    public final void c(Runnable runnable, Executor executor) {
        xtd xtdVar;
        xtd xtdVar2 = xtd.d;
        if (executor == null) {
            u5d.j("Executor was null.");
            return;
        }
        if (!isDone() && (xtdVar = this.b) != xtdVar2) {
            xtd xtdVar3 = new xtd(runnable, executor);
            do {
                xtdVar3.c = xtdVar;
                if (lud.h.e(this, xtdVar, xtdVar3)) {
                    return;
                } else {
                    xtdVar = this.b;
                }
            } while (xtdVar != xtdVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ttd ttdVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof utd)) {
            return false;
        }
        if (lud.f) {
            ttdVar = new ttd(z, new CancellationException("Future.cancel() was called."));
        } else {
            ttdVar = z ? ttd.c : ttd.d;
            Objects.requireNonNull(ttdVar);
        }
        boolean z2 = false;
        while (true) {
            if (lud.h.f(this, obj, ttdVar)) {
                j(this);
                if (!(obj instanceof utd)) {
                    break;
                }
                ixd ixdVar = ((utd) obj).b;
                if (!(ixdVar instanceof czd)) {
                    ixdVar.cancel(z);
                    break;
                }
                this = (czd) ixdVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof utd)) {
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

    @Override // lud
    public final Throwable d() {
        if (!(this instanceof czd)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof wtd) {
            return ((wtd) obj).a;
        }
        return null;
    }

    public final String f() {
        ixd ixdVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (ixdVar == null) {
            return null;
        }
        String o = rw6.o("inputFuture=[", ixdVar.toString(), "]");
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
        fud fudVar = fud.c;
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
            fud fudVar2 = this.c;
            if (fudVar2 != fudVar) {
                fud fudVar3 = new fud();
                while (true) {
                    lbf lbfVar = lud.h;
                    lbfVar.c(fudVar3, fudVar2);
                    j2 = j3;
                    if (!lbfVar.g(this, fudVar2, fudVar3)) {
                        fudVar2 = this.c;
                        if (fudVar2 == fudVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(fudVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(fudVar3);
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
            String czdVar = toString();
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
                    concat = zo8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(rw6.o(str, " for ", czdVar));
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
        return this.a instanceof ttd;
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
        if (this.a instanceof ttd) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof utd) {
                sb.append(", setFuture=[");
                ixd ixdVar = ((utd) obj).b;
                try {
                    if (ixdVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(ixdVar);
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
                    zo8.z(", info=[", concat, "]", sb);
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
        fud fudVar = fud.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            fud fudVar2 = this.c;
            if (fudVar2 != fudVar) {
                fud fudVar3 = new fud();
                do {
                    lbf lbfVar = lud.h;
                    lbfVar.c(fudVar3, fudVar2);
                    if (lbfVar.g(this, fudVar2, fudVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(fudVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    fudVar2 = this.c;
                } while (fudVar2 != fudVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
