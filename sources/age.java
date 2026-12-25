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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class age extends jbe implements hee {
    public hee n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (obj instanceof rae) {
            RuntimeException runtimeException = ((rae) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (!(obj instanceof uae)) {
            if (obj == jbe.d) {
                return null;
            }
            return obj;
        }
        Throwable th = ((uae) obj).a;
        if (th != null) {
            throw new ExecutionException(th);
        }
        jbe.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
        throw new ExecutionException(uae.c.a);
    }

    public static boolean g(Object obj) {
        return !(obj instanceof sae);
    }

    public static Object h(hee heeVar) {
        Object obj;
        Throwable d;
        if (heeVar instanceof age) {
            Object obj2 = ((age) heeVar).a;
            if (obj2 instanceof rae) {
                rae raeVar = (rae) obj2;
                if (raeVar.a) {
                    RuntimeException runtimeException = raeVar.b;
                    obj2 = runtimeException != null ? new rae(false, runtimeException) : rae.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((heeVar instanceof jbe) && (d = ((jbe) heeVar).d()) != null) {
            return new uae(d);
        }
        boolean isCancelled = heeVar.isCancelled();
        boolean z = true;
        if ((!jbe.f) && isCancelled) {
            rae raeVar2 = rae.d;
            Objects.requireNonNull(raeVar2);
            return raeVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = heeVar.get();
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
                return new uae(e);
            } catch (CancellationException e2) {
                return !isCancelled ? new uae(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(heeVar)), e2)) : new rae(false, e2);
            } catch (ExecutionException e3) {
                return isCancelled ? new rae(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(heeVar)), e3)) : new uae(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new uae(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new rae(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(heeVar)))) : obj == null ? jbe.d : obj;
    }

    public static void j(age ageVar) {
        vae vaeVar;
        vae vaeVar2 = null;
        while (true) {
            ageVar.getClass();
            for (dbe b = jbe.h.b(ageVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            hee heeVar = ageVar.n;
            if ((heeVar != null) & (ageVar.a instanceof rae)) {
                Object obj = ageVar.a;
                heeVar.cancel((obj instanceof rae) && ((rae) obj).a);
            }
            ScheduledFuture scheduledFuture = ageVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ageVar.n = null;
            ageVar.r = null;
            vae vaeVar3 = vaeVar2;
            vae a = jbe.h.a(ageVar);
            vae vaeVar4 = vaeVar3;
            while (a != null) {
                vae vaeVar5 = a.c;
                a.c = vaeVar4;
                vaeVar4 = a;
                a = vaeVar5;
            }
            while (vaeVar4 != null) {
                Runnable runnable = vaeVar4.a;
                vaeVar = vaeVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof sae) {
                    sae saeVar = (sae) runnable;
                    ageVar = saeVar.a;
                    if (ageVar.a == saeVar) {
                        if (jbe.h.f(ageVar, saeVar, h(saeVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = vaeVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                vaeVar4 = vaeVar;
            }
            return;
            vaeVar2 = vaeVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            jbe.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", jz6.o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // hee
    public final void c(Runnable runnable, Executor executor) {
        vae vaeVar;
        vae vaeVar2 = vae.d;
        if (executor == null) {
            pod.j("Executor was null.");
            return;
        }
        if (!isDone() && (vaeVar = this.b) != vaeVar2) {
            vae vaeVar3 = new vae(runnable, executor);
            do {
                vaeVar3.c = vaeVar;
                if (jbe.h.e(this, vaeVar, vaeVar3)) {
                    return;
                } else {
                    vaeVar = this.b;
                }
            } while (vaeVar != vaeVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        rae raeVar;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof sae)) {
            return false;
        }
        if (jbe.f) {
            raeVar = new rae(z, new CancellationException("Future.cancel() was called."));
        } else {
            raeVar = z ? rae.c : rae.d;
            Objects.requireNonNull(raeVar);
        }
        boolean z2 = false;
        while (true) {
            if (jbe.h.f(this, obj, raeVar)) {
                j(this);
                if (!(obj instanceof sae)) {
                    break;
                }
                hee heeVar = ((sae) obj).b;
                if (!(heeVar instanceof age)) {
                    heeVar.cancel(z);
                    break;
                }
                this = (age) heeVar;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof sae)) {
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

    @Override // jbe
    public final Throwable d() {
        if (!(this instanceof age)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof uae) {
            return ((uae) obj).a;
        }
        return null;
    }

    public final String f() {
        hee heeVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (heeVar == null) {
            return null;
        }
        String n = jz6.n("inputFuture=[", heeVar.toString(), "]");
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
        dbe dbeVar = dbe.c;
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
            dbe dbeVar2 = this.c;
            if (dbeVar2 != dbeVar) {
                dbe dbeVar3 = new dbe();
                while (true) {
                    ysf ysfVar = jbe.h;
                    ysfVar.c(dbeVar3, dbeVar2);
                    j2 = j3;
                    if (!ysfVar.g(this, dbeVar2, dbeVar3)) {
                        dbeVar2 = this.c;
                        if (dbeVar2 == dbeVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(dbeVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(dbeVar3);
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
            String ageVar = toString();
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
                    concat = k09.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(jz6.n(str, " for ", ageVar));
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
        return this.a instanceof rae;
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
        if (this.a instanceof rae) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof sae) {
                sb.append(", setFuture=[");
                hee heeVar = ((sae) obj).b;
                try {
                    if (heeVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(heeVar);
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
                    k09.A(", info=[", concat, "]", sb);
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
        dbe dbeVar = dbe.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            dbe dbeVar2 = this.c;
            if (dbeVar2 != dbeVar) {
                dbe dbeVar3 = new dbe();
                do {
                    ysf ysfVar = jbe.h;
                    ysfVar.c(dbeVar3, dbeVar2);
                    if (ysfVar.g(this, dbeVar2, dbeVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(dbeVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    dbeVar2 = this.c;
                } while (dbeVar2 != dbeVar);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
