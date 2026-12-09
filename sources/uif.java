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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class uif implements u0e {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(uif.class.getName());
    public static final jff f;
    public static final Object h;
    public volatile Object a;
    public volatile bqe b;
    public volatile udf c;

    static {
        jff fafVar;
        try {
            fafVar = new n0f(AtomicReferenceFieldUpdater.newUpdater(udf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(udf.class, udf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(uif.class, udf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(uif.class, bqe.class, "b"), AtomicReferenceFieldUpdater.newUpdater(uif.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            fafVar = new faf();
        }
        Throwable th2 = th;
        f = fafVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(uif uifVar) {
        udf udfVar;
        jff jffVar;
        bqe bqeVar;
        bqe bqeVar2;
        bqe bqeVar3;
        do {
            udfVar = uifVar.c;
            jffVar = f;
        } while (!jffVar.e(uifVar, udfVar, udf.c));
        while (true) {
            bqeVar = null;
            if (udfVar == null) {
                break;
            }
            Thread thread = udfVar.a;
            if (thread != null) {
                udfVar.a = null;
                LockSupport.unpark(thread);
            }
            udfVar = udfVar.b;
        }
        do {
            bqeVar2 = uifVar.b;
        } while (!jffVar.c(uifVar, bqeVar2, bqe.d));
        while (true) {
            bqeVar3 = bqeVar;
            bqeVar = bqeVar2;
            if (bqeVar == null) {
                break;
            }
            bqeVar2 = bqeVar.c;
            bqeVar.c = bqeVar3;
        }
        while (bqeVar3 != null) {
            Runnable runnable = bqeVar3.a;
            bqe bqeVar4 = bqeVar3.c;
            f(runnable, bqeVar3.b);
            bqeVar3 = bqeVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", bh4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (obj instanceof d7e) {
            CancellationException cancellationException = ((d7e) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof vje) {
            throw new ExecutionException(((vje) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return js8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // u0e
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        bqe bqeVar = this.b;
        bqe bqeVar2 = bqe.d;
        if (bqeVar != bqeVar2) {
            bqe bqeVar3 = new bqe(runnable, executor);
            do {
                bqeVar3.c = bqeVar;
                if (f.c(this, bqeVar, bqeVar3)) {
                    return;
                } else {
                    bqeVar = this.b;
                }
            } while (bqeVar != bqeVar2);
        }
        f(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (!f.d(this, obj, d ? new d7e(new CancellationException("Future.cancel() was called.")) : z ? d7e.b : d7e.c)) {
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

    public final void g(udf udfVar) {
        udfVar.a = null;
        while (true) {
            udf udfVar2 = this.c;
            if (udfVar2 != udf.c) {
                udf udfVar3 = null;
                while (udfVar2 != null) {
                    udf udfVar4 = udfVar2.b;
                    if (udfVar2.a != null) {
                        udfVar3 = udfVar2;
                    } else if (udfVar3 != null) {
                        udfVar3.b = udfVar4;
                        if (udfVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, udfVar2, udfVar4)) {
                    }
                    udfVar2 = udfVar4;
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
            udf udfVar = this.c;
            udf udfVar2 = udf.c;
            if (udfVar != udfVar2) {
                udf udfVar3 = new udf();
                do {
                    jff jffVar = f;
                    jffVar.a(udfVar3, udfVar);
                    if (jffVar.e(this, udfVar, udfVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(udfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(udfVar3);
                    } else {
                        udfVar = this.c;
                    }
                } while (udfVar != udfVar2);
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
        String uifVar = toString();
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
                concat = js8.n(nanos2, concat, " nanoseconds ");
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(bh4.y(str, " for ", uifVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof d7e;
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
        if (this.a instanceof d7e) {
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
                js8.z("PENDING, info=[", concat, "]", sb);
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
            udf udfVar = this.c;
            udf udfVar2 = udf.c;
            if (udfVar != udfVar2) {
                udf udfVar3 = new udf();
                do {
                    jff jffVar = f;
                    jffVar.a(udfVar3, udfVar);
                    if (jffVar.e(this, udfVar, udfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(udfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    udfVar = this.c;
                } while (udfVar != udfVar2);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
