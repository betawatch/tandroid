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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class hff implements ixd {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(hff.class.getName());
    public static final sbf f;
    public static final Object h;
    public volatile Object a;
    public volatile pme b;
    public volatile haf c;

    static {
        sbf s6fVar;
        try {
            s6fVar = new bxe(AtomicReferenceFieldUpdater.newUpdater(haf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(haf.class, haf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(hff.class, haf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(hff.class, pme.class, "b"), AtomicReferenceFieldUpdater.newUpdater(hff.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            s6fVar = new s6f();
        }
        Throwable th2 = th;
        f = s6fVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(hff hffVar) {
        haf hafVar;
        sbf sbfVar;
        pme pmeVar;
        pme pmeVar2;
        pme pmeVar3;
        do {
            hafVar = hffVar.c;
            sbfVar = f;
        } while (!sbfVar.e(hffVar, hafVar, haf.c));
        while (true) {
            pmeVar = null;
            if (hafVar == null) {
                break;
            }
            Thread thread = hafVar.a;
            if (thread != null) {
                hafVar.a = null;
                LockSupport.unpark(thread);
            }
            hafVar = hafVar.b;
        }
        do {
            pmeVar2 = hffVar.b;
        } while (!sbfVar.c(hffVar, pmeVar2, pme.d));
        while (true) {
            pmeVar3 = pmeVar;
            pmeVar = pmeVar2;
            if (pmeVar == null) {
                break;
            }
            pmeVar2 = pmeVar.c;
            pmeVar.c = pmeVar3;
        }
        while (pmeVar3 != null) {
            Runnable runnable = pmeVar3.a;
            pme pmeVar4 = pmeVar3.c;
            f(runnable, pmeVar3.b);
            pmeVar3 = pmeVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", nf4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof q3e) {
            CancellationException cancellationException = ((q3e) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof jge) {
            throw new ExecutionException(((jge) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return zo8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // ixd
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        pme pmeVar = this.b;
        pme pmeVar2 = pme.d;
        if (pmeVar != pmeVar2) {
            pme pmeVar3 = new pme(runnable, executor);
            do {
                pmeVar3.c = pmeVar;
                if (f.c(this, pmeVar, pmeVar3)) {
                    return;
                } else {
                    pmeVar = this.b;
                }
            } while (pmeVar != pmeVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new q3e(new CancellationException("Future.cancel() was called.")) : z ? q3e.b : q3e.c)) {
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

    public final void g(haf hafVar) {
        hafVar.a = null;
        while (true) {
            haf hafVar2 = this.c;
            if (hafVar2 != haf.c) {
                haf hafVar3 = null;
                while (hafVar2 != null) {
                    haf hafVar4 = hafVar2.b;
                    if (hafVar2.a != null) {
                        hafVar3 = hafVar2;
                    } else if (hafVar3 != null) {
                        hafVar3.b = hafVar4;
                        if (hafVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, hafVar2, hafVar4)) {
                    }
                    hafVar2 = hafVar4;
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
            haf hafVar = this.c;
            haf hafVar2 = haf.c;
            if (hafVar != hafVar2) {
                haf hafVar3 = new haf();
                do {
                    sbf sbfVar = f;
                    sbfVar.a(hafVar3, hafVar);
                    if (sbfVar.e(this, hafVar, hafVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(hafVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(hafVar3);
                    } else {
                        hafVar = this.c;
                    }
                } while (hafVar != hafVar2);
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
        String hffVar = toString();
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
                concat = zo8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(rw6.o(str, " for ", hffVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof q3e;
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
        if (this.a instanceof q3e) {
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
                zo8.z("PENDING, info=[", concat, "]", sb);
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
            haf hafVar = this.c;
            haf hafVar2 = haf.c;
            if (hafVar != hafVar2) {
                haf hafVar3 = new haf();
                do {
                    sbf sbfVar = f;
                    sbfVar.a(hafVar3, hafVar);
                    if (sbfVar.e(this, hafVar, hafVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(hafVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    hafVar = this.c;
                } while (hafVar != hafVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
