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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p0g extends zvf implements wyf {
    public wyf n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof hvf) {
            RuntimeException runtimeException = ((hvf) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof kvf)) {
            if (obj == zvf.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((kvf) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        zvf.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(kvf.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof ivf);
    }

    public static Object h(wyf wyfVar) {
        Object obj;
        Throwable d;
        if (wyfVar instanceof p0g) {
            Object obj2 = ((p0g) wyfVar).a;
            if (obj2 instanceof hvf) {
                hvf hvfVar = (hvf) obj2;
                if (hvfVar.a) {
                    RuntimeException runtimeException = hvfVar.b;
                    obj2 = runtimeException != null ? new hvf(false, runtimeException) : hvf.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((wyfVar instanceof zvf) && (d = ((zvf) wyfVar).d()) != null) {
            return new kvf(d);
        }
        boolean isCancelled = wyfVar.isCancelled();
        boolean z = true;
        if ((!zvf.f) && isCancelled) {
            hvf hvfVar2 = hvf.d;
            Objects.requireNonNull(hvfVar2);
            return hvfVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = wyfVar.get();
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
                return new kvf(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new kvf(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(wyfVar)), e2)) : new hvf(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new hvf(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(wyfVar)), e3)) : new kvf(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new kvf(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new hvf(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(wyfVar)))) : obj == null ? zvf.d : obj;
    }

    public static void j(p0g p0gVar) {
        lvf lvfVar;
        lvf lvfVar2 = null;
        while (true) {
            p0gVar.getClass();
            for (tvf b = zvf.h.b(p0gVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            wyf wyfVar = p0gVar.n;
            if ((wyfVar != null) & (p0gVar.a instanceof hvf)) {
                Object obj = p0gVar.a;
                wyfVar.cancel((obj instanceof hvf) && ((hvf) obj).a);
            }
            ScheduledFuture scheduledFuture = p0gVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            p0gVar.n = null;
            p0gVar.r = null;
            lvf lvfVar3 = lvfVar2;
            lvf a = zvf.h.a(p0gVar);
            lvf lvfVar4 = lvfVar3;
            while (a != null) {
                lvf lvfVar5 = a.c;
                a.c = lvfVar4;
                lvfVar4 = a;
                a = lvfVar5;
            }
            while (lvfVar4 != null) {
                Runnable runnable = lvfVar4.a;
                lvfVar = lvfVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof ivf) {
                    ivf ivfVar = (ivf) runnable;
                    p0gVar = ivfVar.a;
                    if (p0gVar.a == ivfVar) {
                        if (zvf.h.f(p0gVar, ivfVar, h(ivfVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = lvfVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                lvfVar4 = lvfVar;
            }
            return;
            lvfVar2 = lvfVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            zvf.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", qz6.o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // wyf
    public final void c(Runnable runnable, Executor executor) {
        lvf lvfVar;
        lvf lvfVar2 = lvf.d;
        if (executor == null) {
            yaf.i("Executor was null.");
            return;
        }
        if (!isDone() && (lvfVar = this.b) != lvfVar2) {
            lvf lvfVar3 = new lvf(runnable, executor);
            do {
                lvfVar3.c = lvfVar;
                if (zvf.h.e(this, lvfVar, lvfVar3)) {
                    return;
                } else {
                    lvfVar = this.b;
                }
            } while (lvfVar != lvfVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        hvf hvfVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof ivf)) {
            return false;
        }
        if (zvf.f) {
            hvfVar = new hvf(z, new CancellationException("Future.cancel() was called."));
        } else {
            hvfVar = z ? hvf.c : hvf.d;
            Objects.requireNonNull(hvfVar);
        }
        boolean z2 = false;
        while (true) {
            if (zvf.h.f(this, obj, hvfVar)) {
                j(this);
                if (!(obj instanceof ivf)) {
                    break;
                }
                wyf wyfVar = ((ivf) obj).b;
                if (!(wyfVar instanceof p0g)) {
                    wyfVar.cancel(z);
                    break;
                }
                this = (p0g) wyfVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof ivf)) {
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

    @Override // zvf
    public final Throwable d() {
        if (!(this instanceof p0g)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof kvf) {
            return ((kvf) obj).a;
        }
        return null;
    }

    public final String f() {
        wyf wyfVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (wyfVar == null) {
            return null;
        }
        String n = qz6.n("inputFuture=[", wyfVar.toString(), "]");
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
        tvf tvfVar = tvf.c;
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
            tvf tvfVar2 = this.c;
            if (tvfVar2 != tvfVar) {
                tvf tvfVar3 = new tvf();
                while (true) {
                    qdh qdhVar = zvf.h;
                    qdhVar.c(tvfVar3, tvfVar2);
                    j2 = j3;
                    if (!qdhVar.g(this, tvfVar2, tvfVar3)) {
                        tvfVar2 = this.c;
                        if (tvfVar2 == tvfVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(tvfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(tvfVar3);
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
            String p0gVar = toString();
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
                    concat = g19.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(qz6.n(str, " for ", p0gVar));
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
        return this.a instanceof hvf;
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
        if (this.a instanceof hvf) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof ivf) {
                sb.append(", setFuture=[");
                wyf wyfVar = ((ivf) obj).b;
                try {
                    if (wyfVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(wyfVar);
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
                    g19.A(", info=[", concat, "]", sb);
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
        tvf tvfVar = tvf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            tvf tvfVar2 = this.c;
            if (tvfVar2 != tvfVar) {
                tvf tvfVar3 = new tvf();
                do {
                    qdh qdhVar = zvf.h;
                    qdhVar.c(tvfVar3, tvfVar2);
                    if (qdhVar.g(this, tvfVar2, tvfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(tvfVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    tvfVar2 = this.c;
                } while (tvfVar2 != tvfVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
