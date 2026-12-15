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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class a4e extends izd implements g2e {
    public g2e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof qyd) {
            RuntimeException runtimeException = ((qyd) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof tyd)) {
            if (obj == izd.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((tyd) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        izd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(tyd.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof ryd);
    }

    public static Object h(g2e g2eVar) {
        Object obj;
        Throwable d;
        if (g2eVar instanceof a4e) {
            Object obj2 = ((a4e) g2eVar).a;
            if (obj2 instanceof qyd) {
                qyd qydVar = (qyd) obj2;
                if (qydVar.a) {
                    RuntimeException runtimeException = qydVar.b;
                    obj2 = runtimeException != null ? new qyd(false, runtimeException) : qyd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((g2eVar instanceof izd) && (d = ((izd) g2eVar).d()) != null) {
            return new tyd(d);
        }
        boolean isCancelled = g2eVar.isCancelled();
        boolean z = true;
        if ((!izd.f) && isCancelled) {
            qyd qydVar2 = qyd.d;
            Objects.requireNonNull(qydVar2);
            return qydVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = g2eVar.get();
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
                return new tyd(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new tyd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(g2eVar)), e2)) : new qyd(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new qyd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(g2eVar)), e3)) : new tyd(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new tyd(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new qyd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(g2eVar)))) : obj == null ? izd.d : obj;
    }

    public static void j(a4e a4eVar) {
        uyd uydVar;
        uyd uydVar2 = null;
        while (true) {
            a4eVar.getClass();
            for (czd b = izd.h.b(a4eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            g2e g2eVar = a4eVar.n;
            if ((g2eVar != null) & (a4eVar.a instanceof qyd)) {
                Object obj = a4eVar.a;
                g2eVar.cancel((obj instanceof qyd) && ((qyd) obj).a);
            }
            ScheduledFuture scheduledFuture = a4eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            a4eVar.n = null;
            a4eVar.r = null;
            uyd uydVar3 = uydVar2;
            uyd a = izd.h.a(a4eVar);
            uyd uydVar4 = uydVar3;
            while (a != null) {
                uyd uydVar5 = a.c;
                a.c = uydVar4;
                uydVar4 = a;
                a = uydVar5;
            }
            while (uydVar4 != null) {
                Runnable runnable = uydVar4.a;
                uydVar = uydVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof ryd) {
                    ryd rydVar = (ryd) runnable;
                    a4eVar = rydVar.a;
                    if (a4eVar.a == rydVar) {
                        if (izd.h.f(a4eVar, rydVar, h(rydVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = uydVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                uydVar4 = uydVar;
            }
            return;
            uydVar2 = uydVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            izd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", go4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // g2e
    public final void c(Runnable runnable, Executor executor) {
        uyd uydVar;
        uyd uydVar2 = uyd.d;
        if (executor == null) {
            oad.f("Executor was null.");
            return;
        }
        if (!isDone() && (uydVar = this.b) != uydVar2) {
            uyd uydVar3 = new uyd(runnable, executor);
            do {
                uydVar3.c = uydVar;
                if (izd.h.e(this, uydVar, uydVar3)) {
                    return;
                } else {
                    uydVar = this.b;
                }
            } while (uydVar != uydVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        qyd qydVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof ryd)) {
            return false;
        }
        if (izd.f) {
            qydVar = new qyd(z, new CancellationException("Future.cancel() was called."));
        } else {
            qydVar = z ? qyd.c : qyd.d;
            Objects.requireNonNull(qydVar);
        }
        boolean z2 = false;
        while (true) {
            if (izd.h.f(this, obj, qydVar)) {
                j(this);
                if (!(obj instanceof ryd)) {
                    break;
                }
                g2e g2eVar = ((ryd) obj).b;
                if (!(g2eVar instanceof a4e)) {
                    g2eVar.cancel(z);
                    break;
                }
                this = (a4e) g2eVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof ryd)) {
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

    @Override // izd
    public final Throwable d() {
        if (!(this instanceof a4e)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof tyd) {
            return ((tyd) obj).a;
        }
        return null;
    }

    public final String f() {
        g2e g2eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (g2eVar == null) {
            return null;
        }
        String x = go4.x("inputFuture=[", g2eVar.toString(), "]");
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
        czd czdVar = czd.c;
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
            czd czdVar2 = this.c;
            if (czdVar2 != czdVar) {
                czd czdVar3 = new czd();
                while (true) {
                    ogf ogfVar = izd.h;
                    ogfVar.c(czdVar3, czdVar2);
                    j2 = j3;
                    if (!ogfVar.g(this, czdVar2, czdVar3)) {
                        czdVar2 = this.c;
                        if (czdVar2 == czdVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(czdVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(czdVar3);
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
            String a4eVar = toString();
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
                    concat = zs8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(go4.x(str, " for ", a4eVar));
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
        return this.a instanceof qyd;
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
        if (this.a instanceof qyd) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof ryd) {
                sb.append(", setFuture=[");
                g2e g2eVar = ((ryd) obj).b;
                try {
                    if (g2eVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(g2eVar);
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
                    zs8.A(", info=[", concat, "]", sb);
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
        czd czdVar = czd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            czd czdVar2 = this.c;
            if (czdVar2 != czdVar) {
                czd czdVar3 = new czd();
                do {
                    ogf ogfVar = izd.h;
                    ogfVar.c(czdVar3, czdVar2);
                    if (ogfVar.g(this, czdVar2, czdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(czdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    czdVar2 = this.c;
                } while (czdVar2 != czdVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
