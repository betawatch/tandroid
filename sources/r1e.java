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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class r1e extends zwd implements xzd {
    public xzd n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof hwd) {
            RuntimeException runtimeException = ((hwd) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof kwd)) {
            if (obj == zwd.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((kwd) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        zwd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(kwd.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof iwd);
    }

    public static Object h(xzd xzdVar) {
        Object obj;
        Throwable d;
        if (xzdVar instanceof r1e) {
            Object obj2 = ((r1e) xzdVar).a;
            if (obj2 instanceof hwd) {
                hwd hwdVar = (hwd) obj2;
                if (hwdVar.a) {
                    RuntimeException runtimeException = hwdVar.b;
                    obj2 = runtimeException != null ? new hwd(false, runtimeException) : hwd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((xzdVar instanceof zwd) && (d = ((zwd) xzdVar).d()) != null) {
            return new kwd(d);
        }
        boolean isCancelled = xzdVar.isCancelled();
        boolean z = true;
        if ((!zwd.f) && isCancelled) {
            hwd hwdVar2 = hwd.d;
            Objects.requireNonNull(hwdVar2);
            return hwdVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = xzdVar.get();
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
                return new kwd(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new kwd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(xzdVar)), e2)) : new hwd(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new hwd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(xzdVar)), e3)) : new kwd(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new kwd(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new hwd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(xzdVar)))) : obj == null ? zwd.d : obj;
    }

    public static void j(r1e r1eVar) {
        lwd lwdVar;
        lwd lwdVar2 = null;
        while (true) {
            r1eVar.getClass();
            for (twd b = zwd.h.b(r1eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            xzd xzdVar = r1eVar.n;
            if ((xzdVar != null) & (r1eVar.a instanceof hwd)) {
                Object obj = r1eVar.a;
                xzdVar.cancel((obj instanceof hwd) && ((hwd) obj).a);
            }
            ScheduledFuture scheduledFuture = r1eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            r1eVar.n = null;
            r1eVar.r = null;
            lwd lwdVar3 = lwdVar2;
            lwd a = zwd.h.a(r1eVar);
            lwd lwdVar4 = lwdVar3;
            while (a != null) {
                lwd lwdVar5 = a.c;
                a.c = lwdVar4;
                lwdVar4 = a;
                a = lwdVar5;
            }
            while (lwdVar4 != null) {
                Runnable runnable = lwdVar4.a;
                lwdVar = lwdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof iwd) {
                    iwd iwdVar = (iwd) runnable;
                    r1eVar = iwdVar.a;
                    if (r1eVar.a == iwdVar) {
                        if (zwd.h.f(r1eVar, iwdVar, h(iwdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = lwdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                lwdVar4 = lwdVar;
            }
            return;
            lwdVar2 = lwdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            zwd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", tg4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // xzd
    public final void c(Runnable runnable, Executor executor) {
        lwd lwdVar;
        lwd lwdVar2 = lwd.d;
        if (executor == null) {
            b8d.i("Executor was null.");
            return;
        }
        if (!isDone() && (lwdVar = this.b) != lwdVar2) {
            lwd lwdVar3 = new lwd(runnable, executor);
            do {
                lwdVar3.c = lwdVar;
                if (zwd.h.e(this, lwdVar, lwdVar3)) {
                    return;
                } else {
                    lwdVar = this.b;
                }
            } while (lwdVar != lwdVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        hwd hwdVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof iwd)) {
            return false;
        }
        if (zwd.f) {
            hwdVar = new hwd(z, new CancellationException("Future.cancel() was called."));
        } else {
            hwdVar = z ? hwd.c : hwd.d;
            Objects.requireNonNull(hwdVar);
        }
        boolean z2 = false;
        while (true) {
            if (zwd.h.f(this, obj, hwdVar)) {
                j(this);
                if (!(obj instanceof iwd)) {
                    break;
                }
                xzd xzdVar = ((iwd) obj).b;
                if (!(xzdVar instanceof r1e)) {
                    xzdVar.cancel(z);
                    break;
                }
                this = (r1e) xzdVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof iwd)) {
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

    @Override // zwd
    public final Throwable d() {
        if (!(this instanceof r1e)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof kwd) {
            return ((kwd) obj).a;
        }
        return null;
    }

    public final String f() {
        xzd xzdVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (xzdVar == null) {
            return null;
        }
        String o = wx6.o("inputFuture=[", xzdVar.toString(), "]");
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
        twd twdVar = twd.c;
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
            twd twdVar2 = this.c;
            if (twdVar2 != twdVar) {
                twd twdVar3 = new twd();
                while (true) {
                    def defVar = zwd.h;
                    defVar.c(twdVar3, twdVar2);
                    j2 = j3;
                    if (!defVar.g(this, twdVar2, twdVar3)) {
                        twdVar2 = this.c;
                        if (twdVar2 == twdVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(twdVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(twdVar3);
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
            String r1eVar = toString();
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
                    concat = xq8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(wx6.o(str, " for ", r1eVar));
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
        return this.a instanceof hwd;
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
        if (this.a instanceof hwd) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof iwd) {
                sb.append(", setFuture=[");
                xzd xzdVar = ((iwd) obj).b;
                try {
                    if (xzdVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(xzdVar);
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
                    xq8.z(", info=[", concat, "]", sb);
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
        twd twdVar = twd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            twd twdVar2 = this.c;
            if (twdVar2 != twdVar) {
                twd twdVar3 = new twd();
                do {
                    def defVar = zwd.h;
                    defVar.c(twdVar3, twdVar2);
                    if (defVar.g(this, twdVar2, twdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(twdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    twdVar2 = this.c;
                } while (twdVar2 != twdVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
