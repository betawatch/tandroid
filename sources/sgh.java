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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class sgh implements wyf {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(sgh.class.getName());
    public static final vdh f;
    public static final Object h;
    public volatile Object a;
    public volatile aog b;
    public volatile rbh c;

    static {
        vdh d8hVar;
        try {
            d8hVar = new lyg(AtomicReferenceFieldUpdater.newUpdater(rbh.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(rbh.class, rbh.class, "b"), AtomicReferenceFieldUpdater.newUpdater(sgh.class, rbh.class, "c"), AtomicReferenceFieldUpdater.newUpdater(sgh.class, aog.class, "b"), AtomicReferenceFieldUpdater.newUpdater(sgh.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            d8hVar = new d8h();
        }
        Throwable th2 = th;
        f = d8hVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(sgh sghVar) {
        rbh rbhVar;
        vdh vdhVar;
        aog aogVar;
        aog aogVar2;
        aog aogVar3;
        do {
            rbhVar = sghVar.c;
            vdhVar = f;
        } while (!vdhVar.e(sghVar, rbhVar, rbh.c));
        while (true) {
            aogVar = null;
            if (rbhVar == null) {
                break;
            }
            Thread thread = rbhVar.a;
            if (thread != null) {
                rbhVar.a = null;
                LockSupport.unpark(thread);
            }
            rbhVar = rbhVar.b;
        }
        do {
            aogVar2 = sghVar.b;
        } while (!vdhVar.c(sghVar, aogVar2, aog.d));
        while (true) {
            aogVar3 = aogVar;
            aogVar = aogVar2;
            if (aogVar == null) {
                break;
            }
            aogVar2 = aogVar.c;
            aogVar.c = aogVar3;
        }
        while (aogVar3 != null) {
            Runnable runnable = aogVar3.a;
            aog aogVar4 = aogVar3.c;
            f(runnable, aogVar3.b);
            aogVar3 = aogVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", qz6.o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof e5g) {
            CancellationException cancellationException = ((e5g) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof vhg) {
            throw new ExecutionException(((vhg) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return g19.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // wyf
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        aog aogVar = this.b;
        aog aogVar2 = aog.d;
        if (aogVar != aogVar2) {
            aog aogVar3 = new aog(runnable, executor);
            do {
                aogVar3.c = aogVar;
                if (f.c(this, aogVar, aogVar3)) {
                    return;
                } else {
                    aogVar = this.b;
                }
            } while (aogVar != aogVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new e5g(new CancellationException("Future.cancel() was called.")) : z ? e5g.b : e5g.c)) {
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

    public final void g(rbh rbhVar) {
        rbhVar.a = null;
        while (true) {
            rbh rbhVar2 = this.c;
            if (rbhVar2 != rbh.c) {
                rbh rbhVar3 = null;
                while (rbhVar2 != null) {
                    rbh rbhVar4 = rbhVar2.b;
                    if (rbhVar2.a != null) {
                        rbhVar3 = rbhVar2;
                    } else if (rbhVar3 != null) {
                        rbhVar3.b = rbhVar4;
                        if (rbhVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, rbhVar2, rbhVar4)) {
                    }
                    rbhVar2 = rbhVar4;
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
            rbh rbhVar = this.c;
            rbh rbhVar2 = rbh.c;
            if (rbhVar != rbhVar2) {
                rbh rbhVar3 = new rbh();
                do {
                    vdh vdhVar = f;
                    vdhVar.a(rbhVar3, rbhVar);
                    if (vdhVar.e(this, rbhVar, rbhVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(rbhVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(rbhVar3);
                    } else {
                        rbhVar = this.c;
                    }
                } while (rbhVar != rbhVar2);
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
        String sghVar = toString();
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
                concat = g19.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(qz6.n(str, " for ", sghVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof e5g;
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
        if (this.a instanceof e5g) {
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
                g19.A("PENDING, info=[", concat, "]", sb);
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
            rbh rbhVar = this.c;
            rbh rbhVar2 = rbh.c;
            if (rbhVar != rbhVar2) {
                rbh rbhVar3 = new rbh();
                do {
                    vdh vdhVar = f;
                    vdhVar.a(rbhVar3, rbhVar);
                    if (vdhVar.e(this, rbhVar, rbhVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(rbhVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    rbhVar = this.c;
                } while (rbhVar != rbhVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
