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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class o2 extends u2 {
    public static void h(o2 o2Var, boolean z) {
        l2 l2Var = null;
        while (true) {
            for (t2 e = u2.h.e(o2Var); e != null; e = e.b) {
                Thread thread = e.a;
                if (thread != null) {
                    e.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                z = false;
            }
            o2Var.f();
            l2 l2Var2 = l2Var;
            l2 d = u2.h.d(o2Var);
            l2 l2Var3 = l2Var2;
            while (d != null) {
                l2 l2Var4 = d.c;
                d.c = l2Var3;
                l2Var3 = d;
                d = l2Var4;
            }
            while (l2Var3 != null) {
                l2Var = l2Var3.c;
                Runnable runnable = l2Var3.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof i2) {
                    i2 i2Var = (i2) runnable;
                    o2Var = i2Var.a;
                    if (o2Var.a == i2Var) {
                        if (u2.h.b(o2Var, i2Var, k(i2Var.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = l2Var3.b;
                    Objects.requireNonNull(executor);
                    i(runnable, executor);
                }
                l2Var3 = l2Var;
            }
            return;
        }
    }

    public static void i(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            u2.e.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object j(Object obj) {
        if (obj instanceof h2) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((h2) obj).b);
            throw cancellationException;
        }
        if (obj instanceof k2) {
            throw new ExecutionException(((k2) obj).a);
        }
        if (obj == u2.d) {
            return null;
        }
        return obj;
    }

    public static Object k(ib6 ib6Var) {
        Object obj;
        Throwable d;
        if (ib6Var instanceof m2) {
            Object obj2 = ((o2) ib6Var).a;
            if (obj2 instanceof h2) {
                h2 h2Var = (h2) obj2;
                if (h2Var.a) {
                    obj2 = h2Var.b != null ? new h2(false, h2Var.b) : h2.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((ib6Var instanceof u2) && (d = ((u2) ib6Var).d()) != null) {
            return new k2(d);
        }
        boolean isCancelled = ib6Var.isCancelled();
        boolean z = true;
        if ((!u2.f) && isCancelled) {
            h2 h2Var2 = h2.d;
            Objects.requireNonNull(h2Var2);
            return h2Var2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = ib6Var.get();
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
                return new k2(e);
            } catch (CancellationException e2) {
                if (isCancelled) {
                    return new h2(false, e2);
                }
                return new k2(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + ib6Var, e2));
            } catch (ExecutionException e3) {
                if (!isCancelled) {
                    return new k2(e3.getCause());
                }
                return new h2(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + ib6Var, e3));
            } catch (Exception e4) {
                e = e4;
                return new k2(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!isCancelled) {
            return obj == null ? u2.d : obj;
        }
        return new h2(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + ib6Var));
    }

    @Override // ib6
    public final void b(Runnable runnable, Executor executor) {
        l2 l2Var;
        l2 l2Var2 = l2.d;
        a7i.l(executor, "Executor was null.");
        if (!isDone() && (l2Var = this.b) != l2Var2) {
            l2 l2Var3 = new l2(runnable, executor);
            do {
                l2Var3.c = l2Var;
                if (u2.h.a(this, l2Var, l2Var3)) {
                    return;
                } else {
                    l2Var = this.b;
                }
            } while (l2Var != l2Var2);
        }
        i(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        h2 h2Var;
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof i2)) {
            return false;
        }
        if (u2.f) {
            h2Var = new h2(z, new CancellationException("Future.cancel() was called."));
        } else {
            h2Var = z ? h2.c : h2.d;
            Objects.requireNonNull(h2Var);
        }
        boolean z2 = false;
        while (true) {
            if (u2.h.b(this, obj, h2Var)) {
                h(this, z);
                if (!(obj instanceof i2)) {
                    break;
                }
                ib6 ib6Var = ((i2) obj).b;
                if (!(ib6Var instanceof m2)) {
                    ib6Var.cancel(z);
                    break;
                }
                this = (o2) ib6Var;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof i2)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.a;
                if (!(obj instanceof i2)) {
                    return z2;
                }
            }
        }
        return true;
    }

    @Override // u2
    public final Throwable d() {
        if (!(this instanceof m2)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof k2) {
            return ((k2) obj).a;
        }
        return null;
    }

    public final void e(StringBuilder sb) {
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
        g(sb, obj);
        sb.append("]");
    }

    public final void g(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00c3 -> B:33:0x0083). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) {
        boolean z;
        long j2;
        long nanoTime;
        t2 t2Var = t2.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if ((obj != null) && (!(obj instanceof i2))) {
            return j(obj);
        }
        long j3 = 0;
        long nanoTime2 = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            t2 t2Var2 = this.c;
            if (t2Var2 != t2Var) {
                t2 t2Var3 = new t2();
                z = true;
                while (true) {
                    bzg bzgVar = u2.h;
                    bzgVar.f(t2Var3, t2Var2);
                    j2 = j3;
                    if (!bzgVar.c(this, t2Var2, t2Var3)) {
                        t2Var2 = this.c;
                        if (t2Var2 == t2Var) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                a(t2Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && (!(obj2 instanceof i2))) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                a(t2Var3);
                                break;
                            }
                            nanos = nanoTime;
                        }
                    }
                }
                nanos = nanoTime;
                if (nanos <= j2) {
                    String o2Var = toString();
                    String obj3 = timeUnit.toString();
                    Locale locale = Locale.ROOT;
                    String lowerCase = obj3.toLowerCase(locale);
                    StringBuilder o = qp8.o(j, "Waited ", " ");
                    o.append(timeUnit.toString().toLowerCase(locale));
                    String sb = o.toString();
                    if (nanos + 1000 < j2) {
                        String concat = sb.concat(" (plus ");
                        long j4 = -nanos;
                        long convert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
                        long nanos2 = j4 - timeUnit.toNanos(convert);
                        boolean z2 = (convert == j2 || nanos2 > 1000) ? z : false;
                        if (convert > j2) {
                            String str = concat + convert + " " + lowerCase;
                            if (z2) {
                                str = str.concat(",");
                            }
                            concat = str.concat(" ");
                        }
                        if (z2) {
                            concat = qp8.n(nanos2, concat, " nanoseconds ");
                        }
                        sb = concat.concat("delay)");
                    }
                    if (isDone()) {
                        throw new TimeoutException(sb.concat(" but future completed as timeout expired"));
                    }
                    throw new TimeoutException(zo6.o(sb, " for ", o2Var));
                }
                Object obj4 = this.a;
                if ((obj4 != null ? z : false) && (!(obj4 instanceof i2))) {
                    return j(obj4);
                }
                if (Thread.interrupted()) {
                    throw new InterruptedException();
                }
                nanoTime = nanoTime2 - System.nanoTime();
                nanos = nanoTime;
                if (nanos <= j2) {
                }
            }
            Object obj5 = this.a;
            Objects.requireNonNull(obj5);
            return j(obj5);
        }
        z = true;
        j2 = 0;
        if (nanos <= j2) {
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.a instanceof h2;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (this.a != null) & (!(r2 instanceof i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String l() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final boolean m(Object obj) {
        if (obj == null) {
            obj = u2.d;
        }
        if (!u2.h.b(this, null, obj)) {
            return false;
        }
        h(this, false);
        return true;
    }

    public final boolean n(Throwable th) {
        if (!u2.h.b(this, null, new k2(th))) {
            return false;
        }
        h(this, false);
        return true;
    }

    public final boolean o(ib6 ib6Var) {
        k2 k2Var;
        ib6Var.getClass();
        Object obj = this.a;
        if (obj == null) {
            if (ib6Var.isDone()) {
                if (u2.h.b(this, null, k(ib6Var))) {
                    h(this, false);
                    return true;
                }
                return false;
            }
            i2 i2Var = new i2(this, ib6Var);
            if (u2.h.b(this, null, i2Var)) {
                try {
                    ib6Var.b(i2Var, mq3.a);
                    return true;
                } catch (Throwable th) {
                    try {
                        k2Var = new k2(th);
                    } catch (Error | Exception unused) {
                        k2Var = k2.b;
                    }
                    u2.h.b(this, i2Var, k2Var);
                    return true;
                }
            }
            obj = this.a;
        }
        if (obj instanceof h2) {
            ib6Var.cancel(((h2) obj).a);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a5, code lost:
    
        if (r3.isEmpty() != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.a;
            if (obj instanceof i2) {
                sb.append(", setFuture=[");
                ib6 ib6Var = ((i2) obj).b;
                try {
                    if (ib6Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(ib6Var);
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
                    str = l();
                    if (str != null) {
                    }
                    str = null;
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    str = "Exception thrown from implementation: " + th2.getClass();
                }
                if (str != null) {
                    qp8.A(", info=[", str, "]", sb);
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                e(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void f() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        t2 t2Var = t2.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & (!(obj2 instanceof i2))) {
                return j(obj2);
            }
            t2 t2Var2 = this.c;
            if (t2Var2 != t2Var) {
                t2 t2Var3 = new t2();
                do {
                    bzg bzgVar = u2.h;
                    bzgVar.f(t2Var3, t2Var2);
                    if (bzgVar.c(this, t2Var2, t2Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(t2Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof i2))));
                        return j(obj);
                    }
                    t2Var2 = this.c;
                } while (t2Var2 != t2Var);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
