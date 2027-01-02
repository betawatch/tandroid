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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class aii implements e0h {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(aii.class.getName());
    public static final eki f;
    public static final Object h;
    public volatile Object a;
    public volatile iph b;
    public volatile adi c;

    static {
        eki m9iVar;
        try {
            m9iVar = new tzh(AtomicReferenceFieldUpdater.newUpdater(adi.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(adi.class, adi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(aii.class, adi.class, "c"), AtomicReferenceFieldUpdater.newUpdater(aii.class, iph.class, "b"), AtomicReferenceFieldUpdater.newUpdater(aii.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            m9iVar = new m9i();
        }
        Throwable th2 = th;
        f = m9iVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(aii aiiVar) {
        adi adiVar;
        eki ekiVar;
        iph iphVar;
        iph iphVar2;
        iph iphVar3;
        do {
            adiVar = aiiVar.c;
            ekiVar = f;
        } while (!ekiVar.e(aiiVar, adiVar, adi.c));
        while (true) {
            iphVar = null;
            if (adiVar == null) {
                break;
            }
            Thread thread = adiVar.a;
            if (thread != null) {
                adiVar.a = null;
                LockSupport.unpark(thread);
            }
            adiVar = adiVar.b;
        }
        do {
            iphVar2 = aiiVar.b;
        } while (!ekiVar.c(aiiVar, iphVar2, iph.d));
        while (true) {
            iphVar3 = iphVar;
            iphVar = iphVar2;
            if (iphVar == null) {
                break;
            }
            iphVar2 = iphVar.c;
            iphVar.c = iphVar3;
        }
        while (iphVar3 != null) {
            Runnable runnable = iphVar3.a;
            iph iphVar4 = iphVar3.c;
            f(runnable, iphVar3.b);
            iphVar3 = iphVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", tm6.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof n6h) {
            CancellationException cancellationException = ((n6h) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof ejh) {
            throw new ExecutionException(((ejh) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return qm8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // e0h
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        iph iphVar = this.b;
        iph iphVar2 = iph.d;
        if (iphVar != iphVar2) {
            iph iphVar3 = new iph(runnable, executor);
            do {
                iphVar3.c = iphVar;
                if (f.c(this, iphVar, iphVar3)) {
                    return;
                } else {
                    iphVar = this.b;
                }
            } while (iphVar != iphVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new n6h(new CancellationException("Future.cancel() was called.")) : z ? n6h.b : n6h.c)) {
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

    public final void g(adi adiVar) {
        adiVar.a = null;
        while (true) {
            adi adiVar2 = this.c;
            if (adiVar2 != adi.c) {
                adi adiVar3 = null;
                while (adiVar2 != null) {
                    adi adiVar4 = adiVar2.b;
                    if (adiVar2.a != null) {
                        adiVar3 = adiVar2;
                    } else if (adiVar3 != null) {
                        adiVar3.b = adiVar4;
                        if (adiVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, adiVar2, adiVar4)) {
                    }
                    adiVar2 = adiVar4;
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
            adi adiVar = this.c;
            adi adiVar2 = adi.c;
            if (adiVar != adiVar2) {
                adi adiVar3 = new adi();
                do {
                    eki ekiVar = f;
                    ekiVar.a(adiVar3, adiVar);
                    if (ekiVar.e(this, adiVar, adiVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(adiVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(adiVar3);
                    } else {
                        adiVar = this.c;
                    }
                } while (adiVar != adiVar2);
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
        String aiiVar = toString();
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
                concat = qm8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(tm6.p(str, " for ", aiiVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof n6h;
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
        if (this.a instanceof n6h) {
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
                qm8.A("PENDING, info=[", concat, "]", sb);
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
            adi adiVar = this.c;
            adi adiVar2 = adi.c;
            if (adiVar != adiVar2) {
                adi adiVar3 = new adi();
                do {
                    eki ekiVar = f;
                    ekiVar.a(adiVar3, adiVar);
                    if (ekiVar.e(this, adiVar, adiVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(adiVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    adiVar = this.c;
                } while (adiVar != adiVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
