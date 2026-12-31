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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class api implements ib6 {
    public static final boolean d;
    public static final Logger e;
    public static final cmi f;
    public static final Object h;
    public volatile Object a;
    public volatile uoi b;
    public volatile yoi c;

    static {
        boolean z;
        cmi woiVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(api.class.getName());
        try {
            woiVar = new xoi();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                woiVar = new voi(AtomicReferenceFieldUpdater.newUpdater(yoi.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(yoi.class, yoi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(api.class, yoi.class, "c"), AtomicReferenceFieldUpdater.newUpdater(api.class, uoi.class, "b"), AtomicReferenceFieldUpdater.newUpdater(api.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                woiVar = new woi();
                th = e3;
                th2 = e2;
            }
        }
        f = woiVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(api apiVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = apiVar.get();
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

    public static void g(api apiVar) {
        for (yoi b = f.b(apiVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        apiVar.d();
        uoi a = f.a(apiVar);
        uoi uoiVar = null;
        while (a != null) {
            uoi uoiVar2 = a.c;
            a.c = uoiVar;
            uoiVar = a;
            a = uoiVar2;
        }
        while (uoiVar != null) {
            Runnable runnable = uoiVar.a;
            uoi uoiVar3 = uoiVar.c;
            runnable.getClass();
            Executor executor = uoiVar.b;
            executor.getClass();
            h(runnable, executor);
            uoiVar = uoiVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", zo6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (obj instanceof soi) {
            RuntimeException runtimeException = ((soi) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof toi) {
            throw new ExecutionException(((toi) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return qp8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // ib6
    public final void b(Runnable runnable, Executor executor) {
        uoi uoiVar;
        uoi uoiVar2 = uoi.d;
        if (executor == null) {
            scg.i("Executor was null.");
            return;
        }
        if (!isDone() && (uoiVar = this.b) != uoiVar2) {
            uoi uoiVar3 = new uoi(runnable, executor);
            do {
                uoiVar3.c = uoiVar;
                if (f.e(this, uoiVar, uoiVar3)) {
                    return;
                } else {
                    uoiVar = this.b;
                }
            } while (uoiVar != uoiVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        soi soiVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            soiVar = new soi(z, new CancellationException("Future.cancel() was called."));
        } else {
            soiVar = z ? soi.c : soi.d;
            soiVar.getClass();
        }
        if (!f.f(this, obj, soiVar)) {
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
        yoi yoiVar = yoi.c;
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
            yoi yoiVar2 = this.c;
            if (yoiVar2 != yoiVar) {
                yoi yoiVar3 = new yoi();
                while (true) {
                    cmi cmiVar = f;
                    cmiVar.c(yoiVar3, yoiVar2);
                    boolean g = cmiVar.g(this, yoiVar2, yoiVar3);
                    j2 = j3;
                    if (!g) {
                        yoiVar2 = this.c;
                        if (yoiVar2 == yoiVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(yoiVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(yoiVar3);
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
            String apiVar = toString();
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
                    concat = qp8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(zo6.o(str, " for ", apiVar));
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

    public final void i(yoi yoiVar) {
        yoiVar.a = null;
        while (true) {
            yoi yoiVar2 = this.c;
            if (yoiVar2 != yoi.c) {
                yoi yoiVar3 = null;
                while (yoiVar2 != null) {
                    yoi yoiVar4 = yoiVar2.b;
                    if (yoiVar2.a != null) {
                        yoiVar3 = yoiVar2;
                    } else if (yoiVar3 != null) {
                        yoiVar3.b = yoiVar4;
                        if (yoiVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, yoiVar2, yoiVar4)) {
                    }
                    yoiVar2 = yoiVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof soi;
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
        if (this.a instanceof soi) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = ubh.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                qp8.A(", info=[", concat, "]", sb);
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
        yoi yoiVar = yoi.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            yoi yoiVar2 = this.c;
            if (yoiVar2 != yoiVar) {
                yoi yoiVar3 = new yoi();
                do {
                    cmi cmiVar = f;
                    cmiVar.c(yoiVar3, yoiVar2);
                    if (cmiVar.g(this, yoiVar2, yoiVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(yoiVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    yoiVar2 = this.c;
                } while (yoiVar2 != yoiVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
