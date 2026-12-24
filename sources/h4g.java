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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class h4g implements dl6 {
    public static final boolean d;
    public static final Logger e;
    public static final xyf f;
    public static final Object h;
    public volatile Object a;
    public volatile b4g b;
    public volatile f4g c;

    static {
        boolean z;
        xyf d4gVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(h4g.class.getName());
        try {
            d4gVar = new e4g();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                d4gVar = new c4g(AtomicReferenceFieldUpdater.newUpdater(f4g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f4g.class, f4g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h4g.class, f4g.class, "c"), AtomicReferenceFieldUpdater.newUpdater(h4g.class, b4g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h4g.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                d4gVar = new d4g();
                th = e3;
                th2 = e2;
            }
        }
        f = d4gVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(h4g h4gVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = h4gVar.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static void g(h4g h4gVar) {
        for (f4g b = f.b(h4gVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        h4gVar.d();
        b4g a = f.a(h4gVar);
        b4g b4gVar = null;
        while (a != null) {
            b4g b4gVar2 = a.c;
            a.c = b4gVar;
            b4gVar = a;
            a = b4gVar2;
        }
        while (b4gVar != null) {
            Runnable runnable = b4gVar.a;
            b4g b4gVar3 = b4gVar.c;
            runnable.getClass();
            Executor executor = b4gVar.b;
            executor.getClass();
            h(runnable, executor);
            b4gVar = b4gVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", yz6.n("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (obj instanceof z3g) {
            RuntimeException runtimeException = ((z3g) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof a4g) {
            throw new ExecutionException(((a4g) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return j19.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // dl6
    public final void b(Runnable runnable, Executor executor) {
        b4g b4gVar;
        b4g b4gVar2 = b4g.d;
        if (executor == null) {
            uod.j("Executor was null.");
            return;
        }
        if (!isDone() && (b4gVar = this.b) != b4gVar2) {
            b4g b4gVar3 = new b4g(runnable, executor);
            do {
                b4gVar3.c = b4gVar;
                if (f.e(this, b4gVar, b4gVar3)) {
                    return;
                } else {
                    b4gVar = this.b;
                }
            } while (b4gVar != b4gVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        z3g z3gVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            z3gVar = new z3g(z, new CancellationException("Future.cancel() was called."));
        } else {
            z3gVar = z ? z3g.c : z3g.d;
            z3gVar.getClass();
        }
        if (!f.f(this, obj, z3gVar)) {
            return false;
        }
        g(this);
        return true;
    }

    public final void f(StringBuilder sb) {
        try {
            Object e2 = e(this);
            sb.append("SUCCESS, result=[");
            if (e2 == null) {
                sb.append("null");
            } else if (e2 == this) {
                sb.append("this future");
            } else {
                sb.append(e2.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(e2)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e4) {
            sb.append("FAILURE, cause=[");
            sb.append(e4.getCause());
            sb.append("]");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x009c -> B:27:0x006b). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) {
        long j2;
        long nanoTime;
        f4g f4gVar = f4g.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return j(obj);
        }
        long j3 = 0;
        long nanoTime2 = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            f4g f4gVar2 = this.c;
            if (f4gVar2 != f4gVar) {
                f4g f4gVar3 = new f4g();
                while (true) {
                    xyf xyfVar = f;
                    xyfVar.c(f4gVar3, f4gVar2);
                    boolean g = xyfVar.g(this, f4gVar2, f4gVar3);
                    j2 = j3;
                    if (!g) {
                        f4gVar2 = this.c;
                        if (f4gVar2 == f4gVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(f4gVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(f4gVar3);
                                break;
                            }
                            nanos = nanoTime;
                        }
                    }
                }
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        j2 = 0;
        if (nanos <= j2) {
            String h4gVar = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < j2) {
                String concat = str.concat(" (plus ");
                long j4 = -nanos;
                long convert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
                long nanos2 = j4 - timeUnit.toNanos(convert);
                boolean z = true;
                if (convert != j2 && nanos2 <= 1000) {
                    z = false;
                }
                if (convert > j2) {
                    String str2 = concat + convert + " " + lowerCase;
                    if (z) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z) {
                    concat = j19.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(yz6.m(str, " for ", h4gVar));
        }
        Object obj5 = this.a;
        if (obj5 != null) {
            return j(obj5);
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        nanoTime = nanoTime2 - System.nanoTime();
        nanos = nanoTime;
        if (nanos <= j2) {
        }
    }

    public final void i(f4g f4gVar) {
        f4gVar.a = null;
        while (true) {
            f4g f4gVar2 = this.c;
            if (f4gVar2 != f4g.c) {
                f4g f4gVar3 = null;
                while (f4gVar2 != null) {
                    f4g f4gVar4 = f4gVar2.b;
                    if (f4gVar2.a != null) {
                        f4gVar3 = f4gVar2;
                    } else if (f4gVar3 != null) {
                        f4gVar3.b = f4gVar4;
                        if (f4gVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, f4gVar2, f4gVar4)) {
                    }
                    f4gVar2 = f4gVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof z3g;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.a != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        if (r3.isEmpty() != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.a instanceof z3g) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = yqe.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                j19.A(", info=[", concat, "]", sb);
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                f(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void d() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        f4g f4gVar = f4g.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            f4g f4gVar2 = this.c;
            if (f4gVar2 != f4gVar) {
                f4g f4gVar3 = new f4g();
                do {
                    xyf xyfVar = f;
                    xyfVar.c(f4gVar3, f4gVar2);
                    if (xyfVar.g(this, f4gVar2, f4gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(f4gVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    f4gVar2 = this.c;
                } while (f4gVar2 != f4gVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
