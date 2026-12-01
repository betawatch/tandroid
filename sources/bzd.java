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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bzd extends kud implements hxd {
    public hxd n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof std) {
            RuntimeException runtimeException = ((std) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof vtd)) {
            if (obj == kud.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((vtd) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        kud.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(vtd.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof ttd);
    }

    public static Object h(hxd hxdVar) {
        Object obj;
        Throwable d;
        if (hxdVar instanceof bzd) {
            Object obj2 = ((bzd) hxdVar).a;
            if (obj2 instanceof std) {
                std stdVar = (std) obj2;
                if (stdVar.a) {
                    RuntimeException runtimeException = stdVar.b;
                    obj2 = runtimeException != null ? new std(false, runtimeException) : std.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((hxdVar instanceof kud) && (d = ((kud) hxdVar).d()) != null) {
            return new vtd(d);
        }
        boolean isCancelled = hxdVar.isCancelled();
        boolean z = true;
        if ((!kud.f) && isCancelled) {
            std stdVar2 = std.d;
            Objects.requireNonNull(stdVar2);
            return stdVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = hxdVar.get();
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
                return new vtd(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new vtd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(hxdVar)), e2)) : new std(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new std(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(hxdVar)), e3)) : new vtd(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new vtd(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new std(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(hxdVar)))) : obj == null ? kud.d : obj;
    }

    public static void j(bzd bzdVar) {
        wtd wtdVar;
        wtd wtdVar2 = null;
        while (true) {
            bzdVar.getClass();
            for (eud b = kud.h.b(bzdVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            hxd hxdVar = bzdVar.n;
            if ((hxdVar != null) & (bzdVar.a instanceof std)) {
                Object obj = bzdVar.a;
                hxdVar.cancel((obj instanceof std) && ((std) obj).a);
            }
            ScheduledFuture scheduledFuture = bzdVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            bzdVar.n = null;
            bzdVar.r = null;
            wtd wtdVar3 = wtdVar2;
            wtd a = kud.h.a(bzdVar);
            wtd wtdVar4 = wtdVar3;
            while (a != null) {
                wtd wtdVar5 = a.c;
                a.c = wtdVar4;
                wtdVar4 = a;
                a = wtdVar5;
            }
            while (wtdVar4 != null) {
                Runnable runnable = wtdVar4.a;
                wtdVar = wtdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof ttd) {
                    ttd ttdVar = (ttd) runnable;
                    bzdVar = ttdVar.a;
                    if (bzdVar.a == ttdVar) {
                        if (kud.h.f(bzdVar, ttdVar, h(ttdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = wtdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                wtdVar4 = wtdVar;
            }
            return;
            wtdVar2 = wtdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            kud.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", of4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // hxd
    public final void c(Runnable runnable, Executor executor) {
        wtd wtdVar;
        wtd wtdVar2 = wtd.d;
        if (executor == null) {
            s5d.j("Executor was null.");
            return;
        }
        if (!isDone() && (wtdVar = this.b) != wtdVar2) {
            wtd wtdVar3 = new wtd(runnable, executor);
            do {
                wtdVar3.c = wtdVar;
                if (kud.h.e(this, wtdVar, wtdVar3)) {
                    return;
                } else {
                    wtdVar = this.b;
                }
            } while (wtdVar != wtdVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        std stdVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof ttd)) {
            return false;
        }
        if (kud.f) {
            stdVar = new std(z, new CancellationException("Future.cancel() was called."));
        } else {
            stdVar = z ? std.c : std.d;
            Objects.requireNonNull(stdVar);
        }
        boolean z2 = false;
        while (true) {
            if (kud.h.f(this, obj, stdVar)) {
                j(this);
                if (!(obj instanceof ttd)) {
                    break;
                }
                hxd hxdVar = ((ttd) obj).b;
                if (!(hxdVar instanceof bzd)) {
                    hxdVar.cancel(z);
                    break;
                }
                this = (bzd) hxdVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof ttd)) {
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

    @Override // kud
    public final Throwable d() {
        if (!(this instanceof bzd)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof vtd) {
            return ((vtd) obj).a;
        }
        return null;
    }

    public final String f() {
        hxd hxdVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (hxdVar == null) {
            return null;
        }
        String o = sw6.o("inputFuture=[", hxdVar.toString(), "]");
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
        eud eudVar = eud.c;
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
            eud eudVar2 = this.c;
            if (eudVar2 != eudVar) {
                eud eudVar3 = new eud();
                while (true) {
                    kbf kbfVar = kud.h;
                    kbfVar.c(eudVar3, eudVar2);
                    j2 = j3;
                    if (!kbfVar.g(this, eudVar2, eudVar3)) {
                        eudVar2 = this.c;
                        if (eudVar2 == eudVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(eudVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(eudVar3);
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
            String bzdVar = toString();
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
                    concat = yo8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(sw6.o(str, " for ", bzdVar));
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
        return this.a instanceof std;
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
        if (this.a instanceof std) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof ttd) {
                sb.append(", setFuture=[");
                hxd hxdVar = ((ttd) obj).b;
                try {
                    if (hxdVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(hxdVar);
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
                    yo8.z(", info=[", concat, "]", sb);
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
        eud eudVar = eud.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            eud eudVar2 = this.c;
            if (eudVar2 != eudVar) {
                eud eudVar3 = new eud();
                do {
                    kbf kbfVar = kud.h;
                    kbfVar.c(eudVar3, eudVar2);
                    if (kbfVar.g(this, eudVar2, eudVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(eudVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    eudVar2 = this.c;
                } while (eudVar2 != eudVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
