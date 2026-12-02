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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class c0e extends kvd implements iyd {
    public iyd n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof sud) {
            RuntimeException runtimeException = ((sud) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof vud)) {
            if (obj == kvd.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((vud) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        kvd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(vud.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof tud);
    }

    public static Object h(iyd iydVar) {
        Object obj;
        Throwable d;
        if (iydVar instanceof c0e) {
            Object obj2 = ((c0e) iydVar).a;
            if (obj2 instanceof sud) {
                sud sudVar = (sud) obj2;
                if (sudVar.a) {
                    RuntimeException runtimeException = sudVar.b;
                    obj2 = runtimeException != null ? new sud(false, runtimeException) : sud.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((iydVar instanceof kvd) && (d = ((kvd) iydVar).d()) != null) {
            return new vud(d);
        }
        boolean isCancelled = iydVar.isCancelled();
        boolean z = true;
        if ((!kvd.f) && isCancelled) {
            sud sudVar2 = sud.d;
            Objects.requireNonNull(sudVar2);
            return sudVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = iydVar.get();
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
                return new vud(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new vud(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(iydVar)), e2)) : new sud(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new sud(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(iydVar)), e3)) : new vud(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new vud(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new sud(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(iydVar)))) : obj == null ? kvd.d : obj;
    }

    public static void j(c0e c0eVar) {
        wud wudVar;
        wud wudVar2 = null;
        while (true) {
            c0eVar.getClass();
            for (evd b = kvd.h.b(c0eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            iyd iydVar = c0eVar.n;
            if ((iydVar != null) & (c0eVar.a instanceof sud)) {
                Object obj = c0eVar.a;
                iydVar.cancel((obj instanceof sud) && ((sud) obj).a);
            }
            ScheduledFuture scheduledFuture = c0eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            c0eVar.n = null;
            c0eVar.r = null;
            wud wudVar3 = wudVar2;
            wud a = kvd.h.a(c0eVar);
            wud wudVar4 = wudVar3;
            while (a != null) {
                wud wudVar5 = a.c;
                a.c = wudVar4;
                wudVar4 = a;
                a = wudVar5;
            }
            while (wudVar4 != null) {
                Runnable runnable = wudVar4.a;
                wudVar = wudVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof tud) {
                    tud tudVar = (tud) runnable;
                    c0eVar = tudVar.a;
                    if (c0eVar.a == tudVar) {
                        if (kvd.h.f(c0eVar, tudVar, h(tudVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = wudVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                wudVar4 = wudVar;
            }
            return;
            wudVar2 = wudVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            kvd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", jg4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // iyd
    public final void c(Runnable runnable, Executor executor) {
        wud wudVar;
        wud wudVar2 = wud.d;
        if (executor == null) {
            h7d.j("Executor was null.");
            return;
        }
        if (!isDone() && (wudVar = this.b) != wudVar2) {
            wud wudVar3 = new wud(runnable, executor);
            do {
                wudVar3.c = wudVar;
                if (kvd.h.e(this, wudVar, wudVar3)) {
                    return;
                } else {
                    wudVar = this.b;
                }
            } while (wudVar != wudVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        sud sudVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof tud)) {
            return false;
        }
        if (kvd.f) {
            sudVar = new sud(z, new CancellationException("Future.cancel() was called."));
        } else {
            sudVar = z ? sud.c : sud.d;
            Objects.requireNonNull(sudVar);
        }
        boolean z2 = false;
        while (true) {
            if (kvd.h.f(this, obj, sudVar)) {
                j(this);
                if (!(obj instanceof tud)) {
                    break;
                }
                iyd iydVar = ((tud) obj).b;
                if (!(iydVar instanceof c0e)) {
                    iydVar.cancel(z);
                    break;
                }
                this = (c0e) iydVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof tud)) {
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

    @Override // kvd
    public final Throwable d() {
        if (!(this instanceof c0e)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof vud) {
            return ((vud) obj).a;
        }
        return null;
    }

    public final String f() {
        iyd iydVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (iydVar == null) {
            return null;
        }
        String y = jg4.y("inputFuture=[", iydVar.toString(), "]");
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
        evd evdVar = evd.c;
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
            evd evdVar2 = this.c;
            if (evdVar2 != evdVar) {
                evd evdVar3 = new evd();
                while (true) {
                    lcf lcfVar = kvd.h;
                    lcfVar.c(evdVar3, evdVar2);
                    j2 = j3;
                    if (!lcfVar.g(this, evdVar2, evdVar3)) {
                        evdVar2 = this.c;
                        if (evdVar2 == evdVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(evdVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(evdVar3);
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
            String c0eVar = toString();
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
                    concat = op8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(jg4.y(str, " for ", c0eVar));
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
        return this.a instanceof sud;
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
        if (this.a instanceof sud) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof tud) {
                sb.append(", setFuture=[");
                iyd iydVar = ((tud) obj).b;
                try {
                    if (iydVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(iydVar);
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
                    op8.z(", info=[", concat, "]", sb);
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
        evd evdVar = evd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            evd evdVar2 = this.c;
            if (evdVar2 != evdVar) {
                evd evdVar3 = new evd();
                do {
                    lcf lcfVar = kvd.h;
                    lcfVar.c(evdVar3, evdVar2);
                    if (lcfVar.g(this, evdVar2, evdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(evdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    evdVar2 = this.c;
                } while (evdVar2 != evdVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
