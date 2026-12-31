// default package

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class d4 implements ib6 {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(d4.class.getName());
    public static final lzg f;
    public static final Object h;
    public volatile Object a;
    public volatile y3 b;
    public volatile c4 c;

    static {
        lzg b4Var;
        try {
            b4Var = new z3(AtomicReferenceFieldUpdater.newUpdater(c4.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(c4.class, c4.class, "b"), AtomicReferenceFieldUpdater.newUpdater(d4.class, c4.class, "c"), AtomicReferenceFieldUpdater.newUpdater(d4.class, y3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(d4.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            b4Var = new b4();
        }
        f = b4Var;
        if (th != null) {
            e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static void e(d4 d4Var) {
        y3 y3Var;
        y3 y3Var2;
        y3 y3Var3 = null;
        while (true) {
            c4 c4Var = d4Var.c;
            if (f.c(d4Var, c4Var, c4.c)) {
                while (c4Var != null) {
                    Thread thread = c4Var.a;
                    if (thread != null) {
                        c4Var.a = null;
                        LockSupport.unpark(thread);
                    }
                    c4Var = c4Var.b;
                }
                d4Var.d();
                do {
                    y3Var = d4Var.b;
                } while (!f.a(d4Var, y3Var, y3.d));
                while (true) {
                    y3Var2 = y3Var3;
                    y3Var3 = y3Var;
                    if (y3Var3 == null) {
                        break;
                    }
                    y3Var = y3Var3.c;
                    y3Var3.c = y3Var2;
                }
                while (y3Var2 != null) {
                    y3Var3 = y3Var2.c;
                    Runnable runnable = y3Var2.a;
                    if (runnable instanceof a4) {
                        a4 a4Var = (a4) runnable;
                        d4Var = a4Var.a;
                        if (d4Var.a == a4Var) {
                            if (f.b(d4Var, a4Var, h(a4Var.b))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        f(runnable, y3Var2.b);
                    }
                    y3Var2 = y3Var3;
                }
                return;
            }
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object g(Object obj) {
        if (obj instanceof v3) {
            CancellationException cancellationException = ((v3) obj).b;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof x3) {
            throw new ExecutionException(((x3) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    public static Object h(ib6 ib6Var) {
        Object obj;
        if (ib6Var instanceof d4) {
            Object obj2 = ((d4) ib6Var).a;
            if (!(obj2 instanceof v3)) {
                return obj2;
            }
            v3 v3Var = (v3) obj2;
            return v3Var.a ? v3Var.b != null ? new v3(false, v3Var.b) : v3.d : obj2;
        }
        boolean isCancelled = ib6Var.isCancelled();
        boolean z = true;
        if ((!d) && isCancelled) {
            return v3.d;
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
            } catch (CancellationException e2) {
                if (isCancelled) {
                    return new v3(false, e2);
                }
                return new x3(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + ib6Var, e2));
            } catch (ExecutionException e3) {
                return new x3(e3.getCause());
            } catch (Throwable th2) {
                return new x3(th2);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj == null ? h : obj;
    }

    public final void a(StringBuilder sb) {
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
            } catch (RuntimeException e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e3) {
                sb.append("FAILURE, cause=[");
                sb.append(e3.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    @Override // ib6
    public final void b(Runnable runnable, Executor executor) {
        executor.getClass();
        y3 y3Var = this.b;
        y3 y3Var2 = y3.d;
        if (y3Var != y3Var2) {
            y3 y3Var3 = new y3(runnable, executor);
            do {
                y3Var3.c = y3Var;
                if (f.a(this, y3Var, y3Var3)) {
                    return;
                } else {
                    y3Var = this.b;
                }
            } while (y3Var != y3Var2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (!(obj == null) && !(obj instanceof a4)) {
            return false;
        }
        v3 v3Var = d ? new v3(z, new CancellationException("Future.cancel() was called.")) : z ? v3.c : v3.d;
        boolean z2 = false;
        while (true) {
            if (f.b(this, obj, v3Var)) {
                e(this);
                if (!(obj instanceof a4)) {
                    break;
                }
                ib6 ib6Var = ((a4) obj).b;
                if (!(ib6Var instanceof d4)) {
                    ib6Var.cancel(z);
                    break;
                }
                this = (d4) ib6Var;
                obj = this.a;
                if (!(obj == null) && !(obj instanceof a4)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.a;
                if (!(obj instanceof a4)) {
                    return z2;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00b0 -> B:33:0x0078). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) {
        boolean z;
        long nanoTime;
        c4 c4Var = c4.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if ((obj != null) && (!(obj instanceof a4))) {
            return g(obj);
        }
        long nanoTime2 = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            c4 c4Var2 = this.c;
            if (c4Var2 != c4Var) {
                c4 c4Var3 = new c4();
                z = true;
                do {
                    lzg lzgVar = f;
                    lzgVar.d(c4Var3, c4Var2);
                    if (lzgVar.c(this, c4Var2, c4Var3)) {
                        while (true) {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                j(c4Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if ((obj2 != null) && (!(obj2 instanceof a4))) {
                                return g(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                j(c4Var3);
                                break;
                            }
                            nanos = nanoTime;
                        }
                    } else {
                        c4Var2 = this.c;
                    }
                } while (c4Var2 != c4Var);
            }
            return g(this.a);
        }
        z = true;
        if (nanos <= 0) {
            String d4Var = toString();
            String obj3 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj3.toLowerCase(locale);
            StringBuilder o = qp8.o(j, "Waited ", " ");
            o.append(timeUnit.toString().toLowerCase(locale));
            String sb = o.toString();
            if (nanos + 1000 < 0) {
                String concat = sb.concat(" (plus ");
                long j2 = -nanos;
                long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
                long nanos2 = j2 - timeUnit.toNanos(convert);
                boolean z2 = (convert == 0 || nanos2 > 1000) ? z : false;
                if (convert > 0) {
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
            throw new TimeoutException(zo6.o(sb, " for ", d4Var));
        }
        Object obj4 = this.a;
        if ((obj4 != null ? z : false) && (!(obj4 instanceof a4))) {
            return g(obj4);
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        nanoTime = nanoTime2 - System.nanoTime();
        nanos = nanoTime;
        if (nanos <= 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        Object obj = this.a;
        if (obj instanceof a4) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            ib6 ib6Var = ((a4) obj).b;
            return c50.k(sb, ib6Var == this ? "this future" : String.valueOf(ib6Var), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof v3;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (this.a != null) & (!(r2 instanceof a4));
    }

    public final void j(c4 c4Var) {
        c4Var.a = null;
        while (true) {
            c4 c4Var2 = this.c;
            if (c4Var2 != c4.c) {
                c4 c4Var3 = null;
                while (c4Var2 != null) {
                    c4 c4Var4 = c4Var2.b;
                    if (c4Var2.a != null) {
                        c4Var3 = c4Var2;
                    } else if (c4Var3 != null) {
                        c4Var3.b = c4Var4;
                        if (c4Var3.a == null) {
                            break;
                        }
                    } else if (f.c(this, c4Var2, c4Var4)) {
                    }
                    c4Var2 = c4Var4;
                }
                return;
            }
            return;
        }
    }

    public final boolean k(Object obj) {
        if (obj == null) {
            obj = h;
        }
        if (!f.b(this, null, obj)) {
            return false;
        }
        e(this);
        return true;
    }

    public final boolean l(Throwable th) {
        if (!f.b(this, null, new x3(th))) {
            return false;
        }
        e(this);
        return true;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof v3) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                str = i();
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                qp8.A("PENDING, info=[", str, "]", sb);
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void d() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        c4 c4Var = c4.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) & (!(obj2 instanceof a4))) {
                return g(obj2);
            }
            c4 c4Var2 = this.c;
            if (c4Var2 != c4Var) {
                c4 c4Var3 = new c4();
                do {
                    lzg lzgVar = f;
                    lzgVar.d(c4Var3, c4Var2);
                    if (lzgVar.c(this, c4Var2, c4Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                j(c4Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof a4))));
                        return g(obj);
                    }
                    c4Var2 = this.c;
                } while (c4Var2 != c4Var);
            }
            return g(this.a);
        }
        throw new InterruptedException();
    }
}
