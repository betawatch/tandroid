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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class mxf implements qfe {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(mxf.class.getName());
    public static final luf f;
    public static final Object h;
    public volatile Object a;
    public volatile u4f b;
    public volatile lsf c;

    static {
        luf wofVar;
        try {
            wofVar = new fff(AtomicReferenceFieldUpdater.newUpdater(lsf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(lsf.class, lsf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(mxf.class, lsf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(mxf.class, u4f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(mxf.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            wofVar = new wof();
        }
        Throwable th2 = th;
        f = wofVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(mxf mxfVar) {
        lsf lsfVar;
        luf lufVar;
        u4f u4fVar;
        u4f u4fVar2;
        u4f u4fVar3;
        do {
            lsfVar = mxfVar.c;
            lufVar = f;
        } while (!lufVar.e(mxfVar, lsfVar, lsf.c));
        while (true) {
            u4fVar = null;
            if (lsfVar == null) {
                break;
            }
            Thread thread = lsfVar.a;
            if (thread != null) {
                lsfVar.a = null;
                LockSupport.unpark(thread);
            }
            lsfVar = lsfVar.b;
        }
        do {
            u4fVar2 = mxfVar.b;
        } while (!lufVar.c(mxfVar, u4fVar2, u4f.d));
        while (true) {
            u4fVar3 = u4fVar;
            u4fVar = u4fVar2;
            if (u4fVar == null) {
                break;
            }
            u4fVar2 = u4fVar.c;
            u4fVar.c = u4fVar3;
        }
        while (u4fVar3 != null) {
            Runnable runnable = u4fVar3.a;
            u4f u4fVar4 = u4fVar3.c;
            f(runnable, u4fVar3.b);
            u4fVar3 = u4fVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", yz6.n("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof yle) {
            CancellationException cancellationException = ((yle) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof pye) {
            throw new ExecutionException(((pye) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return j19.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // qfe
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        u4f u4fVar = this.b;
        u4f u4fVar2 = u4f.d;
        if (u4fVar != u4fVar2) {
            u4f u4fVar3 = new u4f(runnable, executor);
            do {
                u4fVar3.c = u4fVar;
                if (f.c(this, u4fVar, u4fVar3)) {
                    return;
                } else {
                    u4fVar = this.b;
                }
            } while (u4fVar != u4fVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new yle(new CancellationException("Future.cancel() was called.")) : z ? yle.b : yle.c)) {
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

    public final void g(lsf lsfVar) {
        lsfVar.a = null;
        while (true) {
            lsf lsfVar2 = this.c;
            if (lsfVar2 != lsf.c) {
                lsf lsfVar3 = null;
                while (lsfVar2 != null) {
                    lsf lsfVar4 = lsfVar2.b;
                    if (lsfVar2.a != null) {
                        lsfVar3 = lsfVar2;
                    } else if (lsfVar3 != null) {
                        lsfVar3.b = lsfVar4;
                        if (lsfVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, lsfVar2, lsfVar4)) {
                    }
                    lsfVar2 = lsfVar4;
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
            lsf lsfVar = this.c;
            lsf lsfVar2 = lsf.c;
            if (lsfVar != lsfVar2) {
                lsf lsfVar3 = new lsf();
                do {
                    luf lufVar = f;
                    lufVar.a(lsfVar3, lsfVar);
                    if (lufVar.e(this, lsfVar, lsfVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(lsfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(lsfVar3);
                    } else {
                        lsfVar = this.c;
                    }
                } while (lsfVar != lsfVar2);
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
        String mxfVar = toString();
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
                concat = j19.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(yz6.m(str, " for ", mxfVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof yle;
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
        if (this.a instanceof yle) {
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
                j19.A("PENDING, info=[", concat, "]", sb);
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
            lsf lsfVar = this.c;
            lsf lsfVar2 = lsf.c;
            if (lsfVar != lsfVar2) {
                lsf lsfVar3 = new lsf();
                do {
                    luf lufVar = f;
                    lufVar.a(lsfVar3, lsfVar);
                    if (lufVar.e(this, lsfVar, lsfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(lsfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    lsfVar = this.c;
                } while (lsfVar != lsfVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
