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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class tai implements xsg {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(tai.class.getName());
    public static final h8i f;
    public static final Object h;
    public volatile Object a;
    public volatile bih b;
    public volatile s5i c;

    static {
        h8i d2iVar;
        try {
            d2iVar = new msh(AtomicReferenceFieldUpdater.newUpdater(s5i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(s5i.class, s5i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(tai.class, s5i.class, "c"), AtomicReferenceFieldUpdater.newUpdater(tai.class, bih.class, "b"), AtomicReferenceFieldUpdater.newUpdater(tai.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            d2iVar = new d2i();
        }
        Throwable th2 = th;
        f = d2iVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(tai taiVar) {
        s5i s5iVar;
        h8i h8iVar;
        bih bihVar;
        bih bihVar2;
        bih bihVar3;
        do {
            s5iVar = taiVar.c;
            h8iVar = f;
        } while (!h8iVar.e(taiVar, s5iVar, s5i.c));
        while (true) {
            bihVar = null;
            if (s5iVar == null) {
                break;
            }
            Thread thread = s5iVar.a;
            if (thread != null) {
                s5iVar.a = null;
                LockSupport.unpark(thread);
            }
            s5iVar = s5iVar.b;
        }
        do {
            bihVar2 = taiVar.b;
        } while (!h8iVar.c(taiVar, bihVar2, bih.d));
        while (true) {
            bihVar3 = bihVar;
            bihVar = bihVar2;
            if (bihVar == null) {
                break;
            }
            bihVar2 = bihVar.c;
            bihVar.c = bihVar3;
        }
        while (bihVar3 != null) {
            Runnable runnable = bihVar3.a;
            bih bihVar4 = bihVar3.c;
            f(runnable, bihVar3.b);
            bihVar3 = bihVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", zt6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof gzg) {
            CancellationException cancellationException = ((gzg) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof xbh) {
            throw new ExecutionException(((xbh) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return nu8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // xsg
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        bih bihVar = this.b;
        bih bihVar2 = bih.d;
        if (bihVar != bihVar2) {
            bih bihVar3 = new bih(runnable, executor);
            do {
                bihVar3.c = bihVar;
                if (f.c(this, bihVar, bihVar3)) {
                    return;
                } else {
                    bihVar = this.b;
                }
            } while (bihVar != bihVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new gzg(new CancellationException("Future.cancel() was called.")) : z ? gzg.b : gzg.c)) {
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

    public final void g(s5i s5iVar) {
        s5iVar.a = null;
        while (true) {
            s5i s5iVar2 = this.c;
            if (s5iVar2 != s5i.c) {
                s5i s5iVar3 = null;
                while (s5iVar2 != null) {
                    s5i s5iVar4 = s5iVar2.b;
                    if (s5iVar2.a != null) {
                        s5iVar3 = s5iVar2;
                    } else if (s5iVar3 != null) {
                        s5iVar3.b = s5iVar4;
                        if (s5iVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, s5iVar2, s5iVar4)) {
                    }
                    s5iVar2 = s5iVar4;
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
            s5i s5iVar = this.c;
            s5i s5iVar2 = s5i.c;
            if (s5iVar != s5iVar2) {
                s5i s5iVar3 = new s5i();
                do {
                    h8i h8iVar = f;
                    h8iVar.a(s5iVar3, s5iVar);
                    if (h8iVar.e(this, s5iVar, s5iVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(s5iVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(s5iVar3);
                    } else {
                        s5iVar = this.c;
                    }
                } while (s5iVar != s5iVar2);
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
        String taiVar = toString();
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
                concat = nu8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(zt6.o(str, " for ", taiVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof gzg;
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
        if (this.a instanceof gzg) {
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
                nu8.A("PENDING, info=[", concat, "]", sb);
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
            s5i s5iVar = this.c;
            s5i s5iVar2 = s5i.c;
            if (s5iVar != s5iVar2) {
                s5i s5iVar3 = new s5i();
                do {
                    h8i h8iVar = f;
                    h8iVar.a(s5iVar3, s5iVar);
                    if (h8iVar.e(this, s5iVar, s5iVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(s5iVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    s5iVar = this.c;
                } while (s5iVar != s5iVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
