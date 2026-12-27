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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class azf extends kuf implements hxf {
    public hxf n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof stf) {
            RuntimeException runtimeException = ((stf) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof vtf)) {
            if (obj == kuf.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((vtf) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        kuf.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(vtf.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof ttf);
    }

    public static Object h(hxf hxfVar) {
        Object obj;
        Throwable d;
        if (hxfVar instanceof azf) {
            Object obj2 = ((azf) hxfVar).a;
            if (obj2 instanceof stf) {
                stf stfVar = (stf) obj2;
                if (stfVar.a) {
                    RuntimeException runtimeException = stfVar.b;
                    obj2 = runtimeException != null ? new stf(false, runtimeException) : stf.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((hxfVar instanceof kuf) && (d = ((kuf) hxfVar).d()) != null) {
            return new vtf(d);
        }
        boolean isCancelled = hxfVar.isCancelled();
        boolean z = true;
        if ((!kuf.f) && isCancelled) {
            stf stfVar2 = stf.d;
            Objects.requireNonNull(stfVar2);
            return stfVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = hxfVar.get();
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
                return new vtf(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new vtf(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(hxfVar)), e2)) : new stf(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new stf(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(hxfVar)), e3)) : new vtf(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new vtf(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new stf(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(hxfVar)))) : obj == null ? kuf.d : obj;
    }

    public static void j(azf azfVar) {
        wtf wtfVar;
        wtf wtfVar2 = null;
        while (true) {
            azfVar.getClass();
            for (euf b = kuf.h.b(azfVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            hxf hxfVar = azfVar.n;
            if ((hxfVar != null) & (azfVar.a instanceof stf)) {
                Object obj = azfVar.a;
                hxfVar.cancel((obj instanceof stf) && ((stf) obj).a);
            }
            ScheduledFuture scheduledFuture = azfVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            azfVar.n = null;
            azfVar.r = null;
            wtf wtfVar3 = wtfVar2;
            wtf a = kuf.h.a(azfVar);
            wtf wtfVar4 = wtfVar3;
            while (a != null) {
                wtf wtfVar5 = a.c;
                a.c = wtfVar4;
                wtfVar4 = a;
                a = wtfVar5;
            }
            while (wtfVar4 != null) {
                Runnable runnable = wtfVar4.a;
                wtfVar = wtfVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof ttf) {
                    ttf ttfVar = (ttf) runnable;
                    azfVar = ttfVar.a;
                    if (azfVar.a == ttfVar) {
                        if (kuf.h.f(azfVar, ttfVar, h(ttfVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = wtfVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                wtfVar4 = wtfVar;
            }
            return;
            wtfVar2 = wtfVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            kuf.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", cz6.o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // hxf
    public final void c(Runnable runnable, Executor executor) {
        wtf wtfVar;
        wtf wtfVar2 = wtf.d;
        if (executor == null) {
            j9f.i("Executor was null.");
            return;
        }
        if (!isDone() && (wtfVar = this.b) != wtfVar2) {
            wtf wtfVar3 = new wtf(runnable, executor);
            do {
                wtfVar3.c = wtfVar;
                if (kuf.h.e(this, wtfVar, wtfVar3)) {
                    return;
                } else {
                    wtfVar = this.b;
                }
            } while (wtfVar != wtfVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        stf stfVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof ttf)) {
            return false;
        }
        if (kuf.f) {
            stfVar = new stf(z, new CancellationException("Future.cancel() was called."));
        } else {
            stfVar = z ? stf.c : stf.d;
            Objects.requireNonNull(stfVar);
        }
        boolean z2 = false;
        while (true) {
            if (kuf.h.f(this, obj, stfVar)) {
                j(this);
                if (!(obj instanceof ttf)) {
                    break;
                }
                hxf hxfVar = ((ttf) obj).b;
                if (!(hxfVar instanceof azf)) {
                    hxfVar.cancel(z);
                    break;
                }
                this = (azf) hxfVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof ttf)) {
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

    @Override // kuf
    public final Throwable d() {
        if (!(this instanceof azf)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof vtf) {
            return ((vtf) obj).a;
        }
        return null;
    }

    public final String f() {
        hxf hxfVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (hxfVar == null) {
            return null;
        }
        String n = cz6.n("inputFuture=[", hxfVar.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return n + ", remaining delay=[" + delay + " ms]";
            }
        }
        return n;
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
        euf eufVar = euf.c;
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
            euf eufVar2 = this.c;
            if (eufVar2 != eufVar) {
                euf eufVar3 = new euf();
                while (true) {
                    cch cchVar = kuf.h;
                    cchVar.c(eufVar3, eufVar2);
                    j2 = j3;
                    if (!cchVar.g(this, eufVar2, eufVar3)) {
                        eufVar2 = this.c;
                        if (eufVar2 == eufVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(eufVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(eufVar3);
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
            String azfVar = toString();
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
                    concat = g09.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(cz6.n(str, " for ", azfVar));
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
        return this.a instanceof stf;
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
        if (this.a instanceof stf) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof ttf) {
                sb.append(", setFuture=[");
                hxf hxfVar = ((ttf) obj).b;
                try {
                    if (hxfVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(hxfVar);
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
                    g09.A(", info=[", concat, "]", sb);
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
        euf eufVar = euf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            euf eufVar2 = this.c;
            if (eufVar2 != eufVar) {
                euf eufVar3 = new euf();
                do {
                    cch cchVar = kuf.h;
                    cchVar.c(eufVar3, eufVar2);
                    if (cchVar.g(this, eufVar2, eufVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(eufVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    eufVar2 = this.c;
                } while (eufVar2 != eufVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
