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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class v1g implements uj6 {
    public static final boolean d;
    public static final Logger e;
    public static final kwf f;
    public static final Object h;
    public volatile Object a;
    public volatile p1g b;
    public volatile t1g c;

    static {
        boolean z;
        kwf r1gVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(v1g.class.getName());
        try {
            r1gVar = new s1g();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                r1gVar = new q1g(AtomicReferenceFieldUpdater.newUpdater(t1g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(t1g.class, t1g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(v1g.class, t1g.class, "c"), AtomicReferenceFieldUpdater.newUpdater(v1g.class, p1g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(v1g.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                r1gVar = new r1g();
                th = e3;
                th2 = e2;
            }
        }
        f = r1gVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(v1g v1gVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = v1gVar.get();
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

    public static void g(v1g v1gVar) {
        for (t1g b = f.b(v1gVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        v1gVar.d();
        p1g a = f.a(v1gVar);
        p1g p1gVar = null;
        while (a != null) {
            p1g p1gVar2 = a.c;
            a.c = p1gVar;
            p1gVar = a;
            a = p1gVar2;
        }
        while (p1gVar != null) {
            Runnable runnable = p1gVar.a;
            p1g p1gVar3 = p1gVar.c;
            runnable.getClass();
            Executor executor = p1gVar.b;
            executor.getClass();
            h(runnable, executor);
            p1gVar = p1gVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ny6.n("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (obj instanceof n1g) {
            RuntimeException runtimeException = ((n1g) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof o1g) {
            throw new ExecutionException(((o1g) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return wz8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // uj6
    public final void b(Runnable runnable, Executor executor) {
        p1g p1gVar;
        p1g p1gVar2 = p1g.d;
        if (executor == null) {
            ild.c("Executor was null.");
            return;
        }
        if (!isDone() && (p1gVar = this.b) != p1gVar2) {
            p1g p1gVar3 = new p1g(runnable, executor);
            do {
                p1gVar3.c = p1gVar;
                if (f.e(this, p1gVar, p1gVar3)) {
                    return;
                } else {
                    p1gVar = this.b;
                }
            } while (p1gVar != p1gVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        n1g n1gVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            n1gVar = new n1g(z, new CancellationException("Future.cancel() was called."));
        } else {
            n1gVar = z ? n1g.c : n1g.d;
            n1gVar.getClass();
        }
        if (!f.f(this, obj, n1gVar)) {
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
        t1g t1gVar = t1g.c;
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
            t1g t1gVar2 = this.c;
            if (t1gVar2 != t1gVar) {
                t1g t1gVar3 = new t1g();
                while (true) {
                    kwf kwfVar = f;
                    kwfVar.c(t1gVar3, t1gVar2);
                    boolean g = kwfVar.g(this, t1gVar2, t1gVar3);
                    j2 = j3;
                    if (!g) {
                        t1gVar2 = this.c;
                        if (t1gVar2 == t1gVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(t1gVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(t1gVar3);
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
            String v1gVar = toString();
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
                    concat = wz8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(ny6.m(str, " for ", v1gVar));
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

    public final void i(t1g t1gVar) {
        t1gVar.a = null;
        while (true) {
            t1g t1gVar2 = this.c;
            if (t1gVar2 != t1g.c) {
                t1g t1gVar3 = null;
                while (t1gVar2 != null) {
                    t1g t1gVar4 = t1gVar2.b;
                    if (t1gVar2.a != null) {
                        t1gVar3 = t1gVar2;
                    } else if (t1gVar3 != null) {
                        t1gVar3.b = t1gVar4;
                        if (t1gVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, t1gVar2, t1gVar4)) {
                    }
                    t1gVar2 = t1gVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof n1g;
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
        if (this.a instanceof n1g) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = joe.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                wz8.A(", info=[", concat, "]", sb);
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
        t1g t1gVar = t1g.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            t1g t1gVar2 = this.c;
            if (t1gVar2 != t1gVar) {
                t1g t1gVar3 = new t1g();
                do {
                    kwf kwfVar = f;
                    kwfVar.c(t1gVar3, t1gVar2);
                    if (kwfVar.g(this, t1gVar2, t1gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(t1gVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    t1gVar2 = this.c;
                } while (t1gVar2 != t1gVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
