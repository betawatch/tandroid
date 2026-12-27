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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class dfh implements hxf {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(dfh.class.getName());
    public static final hch f;
    public static final Object h;
    public volatile Object a;
    public volatile lmg b;
    public volatile cah c;

    static {
        hch o6hVar;
        try {
            o6hVar = new wwg(AtomicReferenceFieldUpdater.newUpdater(cah.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(cah.class, cah.class, "b"), AtomicReferenceFieldUpdater.newUpdater(dfh.class, cah.class, "c"), AtomicReferenceFieldUpdater.newUpdater(dfh.class, lmg.class, "b"), AtomicReferenceFieldUpdater.newUpdater(dfh.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            o6hVar = new o6h();
        }
        Throwable th2 = th;
        f = o6hVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(dfh dfhVar) {
        cah cahVar;
        hch hchVar;
        lmg lmgVar;
        lmg lmgVar2;
        lmg lmgVar3;
        do {
            cahVar = dfhVar.c;
            hchVar = f;
        } while (!hchVar.e(dfhVar, cahVar, cah.c));
        while (true) {
            lmgVar = null;
            if (cahVar == null) {
                break;
            }
            Thread thread = cahVar.a;
            if (thread != null) {
                cahVar.a = null;
                LockSupport.unpark(thread);
            }
            cahVar = cahVar.b;
        }
        do {
            lmgVar2 = dfhVar.b;
        } while (!hchVar.c(dfhVar, lmgVar2, lmg.d));
        while (true) {
            lmgVar3 = lmgVar;
            lmgVar = lmgVar2;
            if (lmgVar == null) {
                break;
            }
            lmgVar2 = lmgVar.c;
            lmgVar.c = lmgVar3;
        }
        while (lmgVar3 != null) {
            Runnable runnable = lmgVar3.a;
            lmg lmgVar4 = lmgVar3.c;
            f(runnable, lmgVar3.b);
            lmgVar3 = lmgVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", cz6.o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof p3g) {
            CancellationException cancellationException = ((p3g) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof ggg) {
            throw new ExecutionException(((ggg) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return g09.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // hxf
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        lmg lmgVar = this.b;
        lmg lmgVar2 = lmg.d;
        if (lmgVar != lmgVar2) {
            lmg lmgVar3 = new lmg(runnable, executor);
            do {
                lmgVar3.c = lmgVar;
                if (f.c(this, lmgVar, lmgVar3)) {
                    return;
                } else {
                    lmgVar = this.b;
                }
            } while (lmgVar != lmgVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new p3g(new CancellationException("Future.cancel() was called.")) : z ? p3g.b : p3g.c)) {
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

    public final void g(cah cahVar) {
        cahVar.a = null;
        while (true) {
            cah cahVar2 = this.c;
            if (cahVar2 != cah.c) {
                cah cahVar3 = null;
                while (cahVar2 != null) {
                    cah cahVar4 = cahVar2.b;
                    if (cahVar2.a != null) {
                        cahVar3 = cahVar2;
                    } else if (cahVar3 != null) {
                        cahVar3.b = cahVar4;
                        if (cahVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, cahVar2, cahVar4)) {
                    }
                    cahVar2 = cahVar4;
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
            cah cahVar = this.c;
            cah cahVar2 = cah.c;
            if (cahVar != cahVar2) {
                cah cahVar3 = new cah();
                do {
                    hch hchVar = f;
                    hchVar.a(cahVar3, cahVar);
                    if (hchVar.e(this, cahVar, cahVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(cahVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(cahVar3);
                    } else {
                        cahVar = this.c;
                    }
                } while (cahVar != cahVar2);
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
        String dfhVar = toString();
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
                concat = g09.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(cz6.n(str, " for ", dfhVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof p3g;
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
        if (this.a instanceof p3g) {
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
                g09.A("PENDING, info=[", concat, "]", sb);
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
            cah cahVar = this.c;
            cah cahVar2 = cah.c;
            if (cahVar != cahVar2) {
                cah cahVar3 = new cah();
                do {
                    hch hchVar = f;
                    hchVar.a(cahVar3, cahVar);
                    if (hchVar.e(this, cahVar, cahVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(cahVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    cahVar = this.c;
                } while (cahVar != cahVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
