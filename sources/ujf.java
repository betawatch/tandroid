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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class ujf implements v96 {
    public static final boolean d;
    public static final Logger e;
    public static final gcf f;
    public static final Object h;
    public volatile Object a;
    public volatile ojf b;
    public volatile sjf c;

    static {
        boolean z;
        gcf qjfVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(ujf.class.getName());
        try {
            qjfVar = new rjf();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                qjfVar = new pjf(AtomicReferenceFieldUpdater.newUpdater(sjf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(sjf.class, sjf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ujf.class, sjf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ujf.class, ojf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ujf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                qjfVar = new qjf();
                th = e3;
                th2 = e2;
            }
        }
        f = qjfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(ujf ujfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = ujfVar.get();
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

    public static void g(ujf ujfVar) {
        for (sjf b = f.b(ujfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        ujfVar.d();
        ojf a = f.a(ujfVar);
        ojf ojfVar = null;
        while (a != null) {
            ojf ojfVar2 = a.c;
            a.c = ojfVar;
            ojfVar = a;
            a = ojfVar2;
        }
        while (ojfVar != null) {
            Runnable runnable = ojfVar.a;
            ojf ojfVar3 = ojfVar.c;
            runnable.getClass();
            Executor executor = ojfVar.b;
            executor.getClass();
            h(runnable, executor);
            ojfVar = ojfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", te4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (obj instanceof mjf) {
            RuntimeException runtimeException = ((mjf) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof njf) {
            throw new ExecutionException(((njf) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return um8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // v96
    public final void b(Runnable runnable, Executor executor) {
        ojf ojfVar;
        ojf ojfVar2 = ojf.d;
        if (!isDone() && (ojfVar = this.b) != ojfVar2) {
            ojf ojfVar3 = new ojf(runnable, executor);
            do {
                ojfVar3.c = ojfVar;
                if (f.e(this, ojfVar, ojfVar3)) {
                    return;
                } else {
                    ojfVar = this.b;
                }
            } while (ojfVar != ojfVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        mjf mjfVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            mjfVar = new mjf(z, new CancellationException("Future.cancel() was called."));
        } else {
            mjfVar = z ? mjf.c : mjf.d;
            mjfVar.getClass();
        }
        if (!f.f(this, obj, mjfVar)) {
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
        sjf sjfVar = sjf.c;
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
            sjf sjfVar2 = this.c;
            if (sjfVar2 != sjfVar) {
                sjf sjfVar3 = new sjf();
                while (true) {
                    gcf gcfVar = f;
                    gcfVar.c(sjfVar3, sjfVar2);
                    boolean g = gcfVar.g(this, sjfVar2, sjfVar3);
                    j2 = j3;
                    if (!g) {
                        sjfVar2 = this.c;
                        if (sjfVar2 == sjfVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(sjfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(sjfVar3);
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
            String ujfVar = toString();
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
                    concat = um8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(te4.y(str, " for ", ujfVar));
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

    public final void i(sjf sjfVar) {
        sjfVar.a = null;
        while (true) {
            sjf sjfVar2 = this.c;
            if (sjfVar2 != sjf.c) {
                sjf sjfVar3 = null;
                while (sjfVar2 != null) {
                    sjf sjfVar4 = sjfVar2.b;
                    if (sjfVar2.a != null) {
                        sjfVar3 = sjfVar2;
                    } else if (sjfVar3 != null) {
                        sjfVar3.b = sjfVar4;
                        if (sjfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, sjfVar2, sjfVar4)) {
                    }
                    sjfVar2 = sjfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof mjf;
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
        if (this.a instanceof mjf) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = i6e.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                um8.z(", info=[", concat, "]", sb);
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
        sjf sjfVar = sjf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            sjf sjfVar2 = this.c;
            if (sjfVar2 != sjfVar) {
                sjf sjfVar3 = new sjf();
                do {
                    gcf gcfVar = f;
                    gcfVar.c(sjfVar3, sjfVar2);
                    if (gcfVar.g(this, sjfVar2, sjfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(sjfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    sjfVar2 = this.c;
                } while (sjfVar2 != sjfVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
