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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class bif implements b0e {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(bif.class.getName());
    public static final pef f;
    public static final Object h;
    public volatile Object a;
    public volatile ipe b;
    public volatile bdf c;

    static {
        pef l9fVar;
        try {
            l9fVar = new tze(AtomicReferenceFieldUpdater.newUpdater(bdf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(bdf.class, bdf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(bif.class, bdf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(bif.class, ipe.class, "b"), AtomicReferenceFieldUpdater.newUpdater(bif.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            l9fVar = new l9f();
        }
        Throwable th2 = th;
        f = l9fVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(bif bifVar) {
        bdf bdfVar;
        pef pefVar;
        ipe ipeVar;
        ipe ipeVar2;
        ipe ipeVar3;
        do {
            bdfVar = bifVar.c;
            pefVar = f;
        } while (!pefVar.e(bifVar, bdfVar, bdf.c));
        while (true) {
            ipeVar = null;
            if (bdfVar == null) {
                break;
            }
            Thread thread = bdfVar.a;
            if (thread != null) {
                bdfVar.a = null;
                LockSupport.unpark(thread);
            }
            bdfVar = bdfVar.b;
        }
        do {
            ipeVar2 = bifVar.b;
        } while (!pefVar.c(bifVar, ipeVar2, ipe.d));
        while (true) {
            ipeVar3 = ipeVar;
            ipeVar = ipeVar2;
            if (ipeVar == null) {
                break;
            }
            ipeVar2 = ipeVar.c;
            ipeVar.c = ipeVar3;
        }
        while (ipeVar3 != null) {
            Runnable runnable = ipeVar3.a;
            ipe ipeVar4 = ipeVar3.c;
            f(runnable, ipeVar3.b);
            ipeVar3 = ipeVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", xg4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof k6e) {
            CancellationException cancellationException = ((k6e) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof cje) {
            throw new ExecutionException(((cje) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return er8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // b0e
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        ipe ipeVar = this.b;
        ipe ipeVar2 = ipe.d;
        if (ipeVar != ipeVar2) {
            ipe ipeVar3 = new ipe(runnable, executor);
            do {
                ipeVar3.c = ipeVar;
                if (f.c(this, ipeVar, ipeVar3)) {
                    return;
                } else {
                    ipeVar = this.b;
                }
            } while (ipeVar != ipeVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new k6e(new CancellationException("Future.cancel() was called.")) : z ? k6e.b : k6e.c)) {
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

    public final void g(bdf bdfVar) {
        bdfVar.a = null;
        while (true) {
            bdf bdfVar2 = this.c;
            if (bdfVar2 != bdf.c) {
                bdf bdfVar3 = null;
                while (bdfVar2 != null) {
                    bdf bdfVar4 = bdfVar2.b;
                    if (bdfVar2.a != null) {
                        bdfVar3 = bdfVar2;
                    } else if (bdfVar3 != null) {
                        bdfVar3.b = bdfVar4;
                        if (bdfVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, bdfVar2, bdfVar4)) {
                    }
                    bdfVar2 = bdfVar4;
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
            bdf bdfVar = this.c;
            bdf bdfVar2 = bdf.c;
            if (bdfVar != bdfVar2) {
                bdf bdfVar3 = new bdf();
                do {
                    pef pefVar = f;
                    pefVar.a(bdfVar3, bdfVar);
                    if (pefVar.e(this, bdfVar, bdfVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(bdfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(bdfVar3);
                    } else {
                        bdfVar = this.c;
                    }
                } while (bdfVar != bdfVar2);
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
        String bifVar = toString();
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
                concat = er8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(xg4.y(str, " for ", bifVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof k6e;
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
        if (this.a instanceof k6e) {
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
                er8.z("PENDING, info=[", concat, "]", sb);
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
            bdf bdfVar = this.c;
            bdf bdfVar2 = bdf.c;
            if (bdfVar != bdfVar2) {
                bdf bdfVar3 = new bdf();
                do {
                    pef pefVar = f;
                    pefVar.a(bdfVar3, bdfVar);
                    if (pefVar.e(this, bdfVar, bdfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(bdfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    bdfVar = this.c;
                } while (bdfVar != bdfVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
