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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class b0e extends jvd implements hyd {
    public hyd n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof rud) {
            RuntimeException runtimeException = ((rud) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof uud)) {
            if (obj == jvd.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((uud) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        jvd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(uud.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof sud);
    }

    public static Object h(hyd hydVar) {
        Object obj;
        Throwable d;
        if (hydVar instanceof b0e) {
            Object obj2 = ((b0e) hydVar).a;
            if (obj2 instanceof rud) {
                rud rudVar = (rud) obj2;
                if (rudVar.a) {
                    RuntimeException runtimeException = rudVar.b;
                    obj2 = runtimeException != null ? new rud(false, runtimeException) : rud.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((hydVar instanceof jvd) && (d = ((jvd) hydVar).d()) != null) {
            return new uud(d);
        }
        boolean isCancelled = hydVar.isCancelled();
        boolean z = true;
        if ((!jvd.f) && isCancelled) {
            rud rudVar2 = rud.d;
            Objects.requireNonNull(rudVar2);
            return rudVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = hydVar.get();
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
                return new uud(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new uud(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(hydVar)), e2)) : new rud(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new rud(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(hydVar)), e3)) : new uud(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new uud(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new rud(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(hydVar)))) : obj == null ? jvd.d : obj;
    }

    public static void j(b0e b0eVar) {
        vud vudVar;
        vud vudVar2 = null;
        while (true) {
            b0eVar.getClass();
            for (dvd b = jvd.h.b(b0eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            hyd hydVar = b0eVar.n;
            if ((hydVar != null) & (b0eVar.a instanceof rud)) {
                Object obj = b0eVar.a;
                hydVar.cancel((obj instanceof rud) && ((rud) obj).a);
            }
            ScheduledFuture scheduledFuture = b0eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            b0eVar.n = null;
            b0eVar.r = null;
            vud vudVar3 = vudVar2;
            vud a = jvd.h.a(b0eVar);
            vud vudVar4 = vudVar3;
            while (a != null) {
                vud vudVar5 = a.c;
                a.c = vudVar4;
                vudVar4 = a;
                a = vudVar5;
            }
            while (vudVar4 != null) {
                Runnable runnable = vudVar4.a;
                vudVar = vudVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof sud) {
                    sud sudVar = (sud) runnable;
                    b0eVar = sudVar.a;
                    if (b0eVar.a == sudVar) {
                        if (jvd.h.f(b0eVar, sudVar, h(sudVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = vudVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                vudVar4 = vudVar;
            }
            return;
            vudVar2 = vudVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            jvd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", en4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // hyd
    public final void c(Runnable runnable, Executor executor) {
        vud vudVar;
        vud vudVar2 = vud.d;
        if (executor == null) {
            h7d.j("Executor was null.");
            return;
        }
        if (!isDone() && (vudVar = this.b) != vudVar2) {
            vud vudVar3 = new vud(runnable, executor);
            do {
                vudVar3.c = vudVar;
                if (jvd.h.e(this, vudVar, vudVar3)) {
                    return;
                } else {
                    vudVar = this.b;
                }
            } while (vudVar != vudVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        rud rudVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof sud)) {
            return false;
        }
        if (jvd.f) {
            rudVar = new rud(z, new CancellationException("Future.cancel() was called."));
        } else {
            rudVar = z ? rud.c : rud.d;
            Objects.requireNonNull(rudVar);
        }
        boolean z2 = false;
        while (true) {
            if (jvd.h.f(this, obj, rudVar)) {
                j(this);
                if (!(obj instanceof sud)) {
                    break;
                }
                hyd hydVar = ((sud) obj).b;
                if (!(hydVar instanceof b0e)) {
                    hydVar.cancel(z);
                    break;
                }
                this = (b0e) hydVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof sud)) {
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

    @Override // jvd
    public final Throwable d() {
        if (!(this instanceof b0e)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof uud) {
            return ((uud) obj).a;
        }
        return null;
    }

    public final String f() {
        hyd hydVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (hydVar == null) {
            return null;
        }
        String x = en4.x("inputFuture=[", hydVar.toString(), "]");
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
        dvd dvdVar = dvd.c;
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
            dvd dvdVar2 = this.c;
            if (dvdVar2 != dvdVar) {
                dvd dvdVar3 = new dvd();
                while (true) {
                    kcf kcfVar = jvd.h;
                    kcfVar.c(dvdVar3, dvdVar2);
                    j2 = j3;
                    if (!kcfVar.g(this, dvdVar2, dvdVar3)) {
                        dvdVar2 = this.c;
                        if (dvdVar2 == dvdVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(dvdVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(dvdVar3);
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
            String b0eVar = toString();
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
            throw new TimeoutException(en4.x(str, " for ", b0eVar));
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
        return this.a instanceof rud;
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
        if (this.a instanceof rud) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof sud) {
                sb.append(", setFuture=[");
                hyd hydVar = ((sud) obj).b;
                try {
                    if (hydVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(hydVar);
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
        dvd dvdVar = dvd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            dvd dvdVar2 = this.c;
            if (dvdVar2 != dvdVar) {
                dvd dvdVar3 = new dvd();
                do {
                    kcf kcfVar = jvd.h;
                    kcfVar.c(dvdVar3, dvdVar2);
                    if (kcfVar.g(this, dvdVar2, dvdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(dvdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    dvdVar2 = this.c;
                } while (dvdVar2 != dvdVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
