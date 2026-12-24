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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class bof implements d6e {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(bof.class.getName());
    public static final pkf f;
    public static final Object h;
    public volatile Object a;
    public volatile ive b;
    public volatile bjf c;

    static {
        pkf mffVar;
        try {
            mffVar = new u5f(AtomicReferenceFieldUpdater.newUpdater(bjf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(bjf.class, bjf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(bof.class, bjf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(bof.class, ive.class, "b"), AtomicReferenceFieldUpdater.newUpdater(bof.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            mffVar = new mff();
        }
        Throwable th2 = th;
        f = mffVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(bof bofVar) {
        bjf bjfVar;
        pkf pkfVar;
        ive iveVar;
        ive iveVar2;
        ive iveVar3;
        do {
            bjfVar = bofVar.c;
            pkfVar = f;
        } while (!pkfVar.e(bofVar, bjfVar, bjf.c));
        while (true) {
            iveVar = null;
            if (bjfVar == null) {
                break;
            }
            Thread thread = bjfVar.a;
            if (thread != null) {
                bjfVar.a = null;
                LockSupport.unpark(thread);
            }
            bjfVar = bjfVar.b;
        }
        do {
            iveVar2 = bofVar.b;
        } while (!pkfVar.c(bofVar, iveVar2, ive.d));
        while (true) {
            iveVar3 = iveVar;
            iveVar = iveVar2;
            if (iveVar == null) {
                break;
            }
            iveVar2 = iveVar.c;
            iveVar.c = iveVar3;
        }
        while (iveVar3 != null) {
            Runnable runnable = iveVar3.a;
            ive iveVar4 = iveVar3.c;
            f(runnable, iveVar3.b);
            iveVar3 = iveVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", ho4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof kce) {
            CancellationException cancellationException = ((kce) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof dpe) {
            throw new ExecutionException(((dpe) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return vu8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // d6e
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        ive iveVar = this.b;
        ive iveVar2 = ive.d;
        if (iveVar != iveVar2) {
            ive iveVar3 = new ive(runnable, executor);
            do {
                iveVar3.c = iveVar;
                if (f.c(this, iveVar, iveVar3)) {
                    return;
                } else {
                    iveVar = this.b;
                }
            } while (iveVar != iveVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new kce(new CancellationException("Future.cancel() was called.")) : z ? kce.b : kce.c)) {
            return false;
        }
        d(this);
        return true;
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

    public final void g(bjf bjfVar) {
        bjfVar.a = null;
        while (true) {
            bjf bjfVar2 = this.c;
            if (bjfVar2 != bjf.c) {
                bjf bjfVar3 = null;
                while (bjfVar2 != null) {
                    bjf bjfVar4 = bjfVar2.b;
                    if (bjfVar2.a != null) {
                        bjfVar3 = bjfVar2;
                    } else if (bjfVar3 != null) {
                        bjfVar3.b = bjfVar4;
                        if (bjfVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, bjfVar2, bjfVar4)) {
                    }
                    bjfVar2 = bjfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return h(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            bjf bjfVar = this.c;
            bjf bjfVar2 = bjf.c;
            if (bjfVar != bjfVar2) {
                bjf bjfVar3 = new bjf();
                do {
                    pkf pkfVar = f;
                    pkfVar.a(bjfVar3, bjfVar);
                    if (pkfVar.e(this, bjfVar, bjfVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(bjfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(bjfVar3);
                    } else {
                        bjfVar = this.c;
                    }
                } while (bjfVar != bjfVar2);
            }
            return h(this.a);
        }
        while (nanos > 0) {
            Object obj3 = this.a;
            if (obj3 != null) {
                return h(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String bofVar = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String concat = str.concat(" (plus ");
            long j2 = -nanos;
            long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(convert);
            boolean z = true;
            if (convert != 0 && nanos2 <= 1000) {
                z = false;
            }
            if (convert > 0) {
                String str2 = concat + convert + " " + lowerCase;
                if (z) {
                    str2 = str2.concat(",");
                }
                concat = str2.concat(" ");
            }
            if (z) {
                concat = vu8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(ho4.x(str, " for ", bofVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof kce;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof kce) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            try {
                concat = a();
            } catch (RuntimeException e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null && !concat.isEmpty()) {
                vu8.A("PENDING, info=[", concat, "]", sb);
            } else if (isDone()) {
                e(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return h(obj2);
            }
            bjf bjfVar = this.c;
            bjf bjfVar2 = bjf.c;
            if (bjfVar != bjfVar2) {
                bjf bjfVar3 = new bjf();
                do {
                    pkf pkfVar = f;
                    pkfVar.a(bjfVar3, bjfVar);
                    if (pkfVar.e(this, bjfVar, bjfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(bjfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    bjfVar = this.c;
                } while (bjfVar != bjfVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
