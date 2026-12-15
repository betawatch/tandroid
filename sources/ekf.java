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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class ekf implements g2e {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(ekf.class.getName());
    public static final ugf f;
    public static final Object h;
    public volatile Object a;
    public volatile mre b;
    public volatile eff c;

    static {
        ugf pbfVar;
        try {
            pbfVar = new x1f(AtomicReferenceFieldUpdater.newUpdater(eff.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(eff.class, eff.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ekf.class, eff.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ekf.class, mre.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ekf.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            pbfVar = new pbf();
        }
        Throwable th2 = th;
        f = pbfVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(ekf ekfVar) {
        eff effVar;
        ugf ugfVar;
        mre mreVar;
        mre mreVar2;
        mre mreVar3;
        do {
            effVar = ekfVar.c;
            ugfVar = f;
        } while (!ugfVar.e(ekfVar, effVar, eff.c));
        while (true) {
            mreVar = null;
            if (effVar == null) {
                break;
            }
            Thread thread = effVar.a;
            if (thread != null) {
                effVar.a = null;
                LockSupport.unpark(thread);
            }
            effVar = effVar.b;
        }
        do {
            mreVar2 = ekfVar.b;
        } while (!ugfVar.c(ekfVar, mreVar2, mre.d));
        while (true) {
            mreVar3 = mreVar;
            mreVar = mreVar2;
            if (mreVar == null) {
                break;
            }
            mreVar2 = mreVar.c;
            mreVar.c = mreVar3;
        }
        while (mreVar3 != null) {
            Runnable runnable = mreVar3.a;
            mre mreVar4 = mreVar3.c;
            f(runnable, mreVar3.b);
            mreVar3 = mreVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", go4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof o8e) {
            CancellationException cancellationException = ((o8e) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof gle) {
            throw new ExecutionException(((gle) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return zs8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // g2e
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        mre mreVar = this.b;
        mre mreVar2 = mre.d;
        if (mreVar != mreVar2) {
            mre mreVar3 = new mre(runnable, executor);
            do {
                mreVar3.c = mreVar;
                if (f.c(this, mreVar, mreVar3)) {
                    return;
                } else {
                    mreVar = this.b;
                }
            } while (mreVar != mreVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new o8e(new CancellationException("Future.cancel() was called.")) : z ? o8e.b : o8e.c)) {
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

    public final void g(eff effVar) {
        effVar.a = null;
        while (true) {
            eff effVar2 = this.c;
            if (effVar2 != eff.c) {
                eff effVar3 = null;
                while (effVar2 != null) {
                    eff effVar4 = effVar2.b;
                    if (effVar2.a != null) {
                        effVar3 = effVar2;
                    } else if (effVar3 != null) {
                        effVar3.b = effVar4;
                        if (effVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, effVar2, effVar4)) {
                    }
                    effVar2 = effVar4;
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
            eff effVar = this.c;
            eff effVar2 = eff.c;
            if (effVar != effVar2) {
                eff effVar3 = new eff();
                do {
                    ugf ugfVar = f;
                    ugfVar.a(effVar3, effVar);
                    if (ugfVar.e(this, effVar, effVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(effVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(effVar3);
                    } else {
                        effVar = this.c;
                    }
                } while (effVar != effVar2);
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
        String ekfVar = toString();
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
                concat = zs8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(go4.x(str, " for ", ekfVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof o8e;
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
        if (this.a instanceof o8e) {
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
                zs8.A("PENDING, info=[", concat, "]", sb);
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
            eff effVar = this.c;
            eff effVar2 = eff.c;
            if (effVar != effVar2) {
                eff effVar3 = new eff();
                do {
                    ugf ugfVar = f;
                    ugfVar.a(effVar3, effVar);
                    if (ugfVar.e(this, effVar, effVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(effVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    effVar = this.c;
                } while (effVar != effVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
