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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class gff implements hxd {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(gff.class.getName());
    public static final rbf f;
    public static final Object h;
    public volatile Object a;
    public volatile ome b;
    public volatile gaf c;

    static {
        rbf r6fVar;
        try {
            r6fVar = new axe(AtomicReferenceFieldUpdater.newUpdater(gaf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(gaf.class, gaf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(gff.class, gaf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(gff.class, ome.class, "b"), AtomicReferenceFieldUpdater.newUpdater(gff.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            r6fVar = new r6f();
        }
        Throwable th2 = th;
        f = r6fVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(gff gffVar) {
        gaf gafVar;
        rbf rbfVar;
        ome omeVar;
        ome omeVar2;
        ome omeVar3;
        do {
            gafVar = gffVar.c;
            rbfVar = f;
        } while (!rbfVar.e(gffVar, gafVar, gaf.c));
        while (true) {
            omeVar = null;
            if (gafVar == null) {
                break;
            }
            Thread thread = gafVar.a;
            if (thread != null) {
                gafVar.a = null;
                LockSupport.unpark(thread);
            }
            gafVar = gafVar.b;
        }
        do {
            omeVar2 = gffVar.b;
        } while (!rbfVar.c(gffVar, omeVar2, ome.d));
        while (true) {
            omeVar3 = omeVar;
            omeVar = omeVar2;
            if (omeVar == null) {
                break;
            }
            omeVar2 = omeVar.c;
            omeVar.c = omeVar3;
        }
        while (omeVar3 != null) {
            Runnable runnable = omeVar3.a;
            ome omeVar4 = omeVar3.c;
            f(runnable, omeVar3.b);
            omeVar3 = omeVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", of4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof p3e) {
            CancellationException cancellationException = ((p3e) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof ige) {
            throw new ExecutionException(((ige) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return yo8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // hxd
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        ome omeVar = this.b;
        ome omeVar2 = ome.d;
        if (omeVar != omeVar2) {
            ome omeVar3 = new ome(runnable, executor);
            do {
                omeVar3.c = omeVar;
                if (f.c(this, omeVar, omeVar3)) {
                    return;
                } else {
                    omeVar = this.b;
                }
            } while (omeVar != omeVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new p3e(new CancellationException("Future.cancel() was called.")) : z ? p3e.b : p3e.c)) {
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

    public final void g(gaf gafVar) {
        gafVar.a = null;
        while (true) {
            gaf gafVar2 = this.c;
            if (gafVar2 != gaf.c) {
                gaf gafVar3 = null;
                while (gafVar2 != null) {
                    gaf gafVar4 = gafVar2.b;
                    if (gafVar2.a != null) {
                        gafVar3 = gafVar2;
                    } else if (gafVar3 != null) {
                        gafVar3.b = gafVar4;
                        if (gafVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, gafVar2, gafVar4)) {
                    }
                    gafVar2 = gafVar4;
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
            gaf gafVar = this.c;
            gaf gafVar2 = gaf.c;
            if (gafVar != gafVar2) {
                gaf gafVar3 = new gaf();
                do {
                    rbf rbfVar = f;
                    rbfVar.a(gafVar3, gafVar);
                    if (rbfVar.e(this, gafVar, gafVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(gafVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(gafVar3);
                    } else {
                        gafVar = this.c;
                    }
                } while (gafVar != gafVar2);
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
        String gffVar = toString();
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
                concat = yo8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(sw6.o(str, " for ", gffVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof p3e;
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
        if (this.a instanceof p3e) {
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
                yo8.z("PENDING, info=[", concat, "]", sb);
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
            gaf gafVar = this.c;
            gaf gafVar2 = gaf.c;
            if (gafVar != gafVar2) {
                gaf gafVar3 = new gaf();
                do {
                    rbf rbfVar = f;
                    rbfVar.a(gafVar3, gafVar);
                    if (rbfVar.e(this, gafVar, gafVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(gafVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    gafVar = this.c;
                } while (gafVar != gafVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
