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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class ggf implements hyd {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(ggf.class.getName());
    public static final rcf f;
    public static final Object h;
    public volatile Object a;
    public volatile nne b;
    public volatile gbf c;

    static {
        rcf q7fVar;
        try {
            q7fVar = new yxe(AtomicReferenceFieldUpdater.newUpdater(gbf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(gbf.class, gbf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ggf.class, gbf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ggf.class, nne.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ggf.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            q7fVar = new q7f();
        }
        Throwable th2 = th;
        f = q7fVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(ggf ggfVar) {
        gbf gbfVar;
        rcf rcfVar;
        nne nneVar;
        nne nneVar2;
        nne nneVar3;
        do {
            gbfVar = ggfVar.c;
            rcfVar = f;
        } while (!rcfVar.e(ggfVar, gbfVar, gbf.c));
        while (true) {
            nneVar = null;
            if (gbfVar == null) {
                break;
            }
            Thread thread = gbfVar.a;
            if (thread != null) {
                gbfVar.a = null;
                LockSupport.unpark(thread);
            }
            gbfVar = gbfVar.b;
        }
        do {
            nneVar2 = ggfVar.b;
        } while (!rcfVar.c(ggfVar, nneVar2, nne.d));
        while (true) {
            nneVar3 = nneVar;
            nneVar = nneVar2;
            if (nneVar == null) {
                break;
            }
            nneVar2 = nneVar.c;
            nneVar.c = nneVar3;
        }
        while (nneVar3 != null) {
            Runnable runnable = nneVar3.a;
            nne nneVar4 = nneVar3.c;
            f(runnable, nneVar3.b);
            nneVar3 = nneVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", ig4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof p4e) {
            CancellationException cancellationException = ((p4e) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof hhe) {
            throw new ExecutionException(((hhe) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return np8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // hyd
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        nne nneVar = this.b;
        nne nneVar2 = nne.d;
        if (nneVar != nneVar2) {
            nne nneVar3 = new nne(runnable, executor);
            do {
                nneVar3.c = nneVar;
                if (f.c(this, nneVar, nneVar3)) {
                    return;
                } else {
                    nneVar = this.b;
                }
            } while (nneVar != nneVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new p4e(new CancellationException("Future.cancel() was called.")) : z ? p4e.b : p4e.c)) {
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

    public final void g(gbf gbfVar) {
        gbfVar.a = null;
        while (true) {
            gbf gbfVar2 = this.c;
            if (gbfVar2 != gbf.c) {
                gbf gbfVar3 = null;
                while (gbfVar2 != null) {
                    gbf gbfVar4 = gbfVar2.b;
                    if (gbfVar2.a != null) {
                        gbfVar3 = gbfVar2;
                    } else if (gbfVar3 != null) {
                        gbfVar3.b = gbfVar4;
                        if (gbfVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, gbfVar2, gbfVar4)) {
                    }
                    gbfVar2 = gbfVar4;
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
            gbf gbfVar = this.c;
            gbf gbfVar2 = gbf.c;
            if (gbfVar != gbfVar2) {
                gbf gbfVar3 = new gbf();
                do {
                    rcf rcfVar = f;
                    rcfVar.a(gbfVar3, gbfVar);
                    if (rcfVar.e(this, gbfVar, gbfVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(gbfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(gbfVar3);
                    } else {
                        gbfVar = this.c;
                    }
                } while (gbfVar != gbfVar2);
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
        String ggfVar = toString();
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
                concat = np8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(ig4.y(str, " for ", ggfVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof p4e;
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
        if (this.a instanceof p4e) {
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
                np8.z("PENDING, info=[", concat, "]", sb);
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
            gbf gbfVar = this.c;
            gbf gbfVar2 = gbf.c;
            if (gbfVar != gbfVar2) {
                gbf gbfVar3 = new gbf();
                do {
                    rcf rcfVar = f;
                    rcfVar.a(gbfVar3, gbfVar);
                    if (rcfVar.e(this, gbfVar, gbfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(gbfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    gbfVar = this.c;
                } while (gbfVar != gbfVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
