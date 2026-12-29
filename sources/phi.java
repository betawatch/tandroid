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
public abstract class phi implements we6 {
    public static final boolean d;
    public static final Logger e;
    public static final wci f;
    public static final Object h;
    public volatile Object a;
    public volatile jhi b;
    public volatile nhi c;

    static {
        boolean z;
        wci lhiVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(phi.class.getName());
        try {
            lhiVar = new mhi();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                lhiVar = new khi(AtomicReferenceFieldUpdater.newUpdater(nhi.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(nhi.class, nhi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(phi.class, nhi.class, "c"), AtomicReferenceFieldUpdater.newUpdater(phi.class, jhi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(phi.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                lhiVar = new lhi();
                th = e3;
                th2 = e2;
            }
        }
        f = lhiVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(phi phiVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = phiVar.get();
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

    public static void g(phi phiVar) {
        for (nhi b = f.b(phiVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        phiVar.d();
        jhi a = f.a(phiVar);
        jhi jhiVar = null;
        while (a != null) {
            jhi jhiVar2 = a.c;
            a.c = jhiVar;
            jhiVar = a;
            a = jhiVar2;
        }
        while (jhiVar != null) {
            Runnable runnable = jhiVar.a;
            jhi jhiVar3 = jhiVar.c;
            runnable.getClass();
            Executor executor = jhiVar.b;
            executor.getClass();
            h(runnable, executor);
            jhiVar = jhiVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", zt6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (obj instanceof hhi) {
            RuntimeException runtimeException = ((hhi) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof ihi) {
            throw new ExecutionException(((ihi) obj).a);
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

    @Override // we6
    public final void b(Runnable runnable, Executor executor) {
        jhi jhiVar;
        jhi jhiVar2 = jhi.d;
        if (executor == null) {
            i3g.j("Executor was null.");
            return;
        }
        if (!isDone() && (jhiVar = this.b) != jhiVar2) {
            jhi jhiVar3 = new jhi(runnable, executor);
            do {
                jhiVar3.c = jhiVar;
                if (f.e(this, jhiVar, jhiVar3)) {
                    return;
                } else {
                    jhiVar = this.b;
                }
            } while (jhiVar != jhiVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        hhi hhiVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            hhiVar = new hhi(z, new CancellationException("Future.cancel() was called."));
        } else {
            hhiVar = z ? hhi.c : hhi.d;
            hhiVar.getClass();
        }
        if (!f.f(this, obj, hhiVar)) {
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
        nhi nhiVar = nhi.c;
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
            nhi nhiVar2 = this.c;
            if (nhiVar2 != nhiVar) {
                nhi nhiVar3 = new nhi();
                while (true) {
                    wci wciVar = f;
                    wciVar.c(nhiVar3, nhiVar2);
                    boolean g = wciVar.g(this, nhiVar2, nhiVar3);
                    j2 = j3;
                    if (!g) {
                        nhiVar2 = this.c;
                        if (nhiVar2 == nhiVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(nhiVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(nhiVar3);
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
            String phiVar = toString();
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
                    concat = nu8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(zt6.o(str, " for ", phiVar));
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

    public final void i(nhi nhiVar) {
        nhiVar.a = null;
        while (true) {
            nhi nhiVar2 = this.c;
            if (nhiVar2 != nhi.c) {
                nhi nhiVar3 = null;
                while (nhiVar2 != null) {
                    nhi nhiVar4 = nhiVar2.b;
                    if (nhiVar2.a != null) {
                        nhiVar3 = nhiVar2;
                    } else if (nhiVar3 != null) {
                        nhiVar3.b = nhiVar4;
                        if (nhiVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, nhiVar2, nhiVar4)) {
                    }
                    nhiVar2 = nhiVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof hhi;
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
        if (this.a instanceof hhi) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = g4h.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                nu8.A(", info=[", concat, "]", sb);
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
        nhi nhiVar = nhi.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            nhi nhiVar2 = this.c;
            if (nhiVar2 != nhiVar) {
                nhi nhiVar3 = new nhi();
                do {
                    wci wciVar = f;
                    wciVar.c(nhiVar3, nhiVar2);
                    if (wciVar.g(this, nhiVar2, nhiVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(nhiVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    nhiVar2 = this.c;
                } while (nhiVar2 != nhiVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
