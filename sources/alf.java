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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class alf implements da6 {
    public static final boolean d;
    public static final Logger e;
    public static final odf f;
    public static final Object h;
    public volatile Object a;
    public volatile ukf b;
    public volatile ykf c;

    static {
        boolean z;
        odf wkfVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(alf.class.getName());
        try {
            wkfVar = new xkf();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                wkfVar = new vkf(AtomicReferenceFieldUpdater.newUpdater(ykf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(ykf.class, ykf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(alf.class, ykf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(alf.class, ukf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(alf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                wkfVar = new wkf();
                th = e3;
                th2 = e2;
            }
        }
        f = wkfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(alf alfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = alfVar.get();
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

    public static void g(alf alfVar) {
        for (ykf b = f.b(alfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        alfVar.d();
        ukf a = f.a(alfVar);
        ukf ukfVar = null;
        while (a != null) {
            ukf ukfVar2 = a.c;
            a.c = ukfVar;
            ukfVar = a;
            a = ukfVar2;
        }
        while (ukfVar != null) {
            Runnable runnable = ukfVar.a;
            ukf ukfVar3 = ukfVar.c;
            runnable.getClass();
            Executor executor = ukfVar.b;
            executor.getClass();
            h(runnable, executor);
            ukfVar = ukfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", se4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (obj instanceof skf) {
            RuntimeException runtimeException = ((skf) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof tkf) {
            throw new ExecutionException(((tkf) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return tn8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // da6
    public final void b(Runnable runnable, Executor executor) {
        ukf ukfVar;
        ukf ukfVar2 = ukf.d;
        if (!isDone() && (ukfVar = this.b) != ukfVar2) {
            ukf ukfVar3 = new ukf(runnable, executor);
            do {
                ukfVar3.c = ukfVar;
                if (f.e(this, ukfVar, ukfVar3)) {
                    return;
                } else {
                    ukfVar = this.b;
                }
            } while (ukfVar != ukfVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        skf skfVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            skfVar = new skf(z, new CancellationException("Future.cancel() was called."));
        } else {
            skfVar = z ? skf.c : skf.d;
            skfVar.getClass();
        }
        if (!f.f(this, obj, skfVar)) {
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
        ykf ykfVar = ykf.c;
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
            ykf ykfVar2 = this.c;
            if (ykfVar2 != ykfVar) {
                ykf ykfVar3 = new ykf();
                while (true) {
                    odf odfVar = f;
                    odfVar.c(ykfVar3, ykfVar2);
                    boolean g = odfVar.g(this, ykfVar2, ykfVar3);
                    j2 = j3;
                    if (!g) {
                        ykfVar2 = this.c;
                        if (ykfVar2 == ykfVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(ykfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(ykfVar3);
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
            String alfVar = toString();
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
                    concat = tn8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(uv6.o(str, " for ", alfVar));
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

    public final void i(ykf ykfVar) {
        ykfVar.a = null;
        while (true) {
            ykf ykfVar2 = this.c;
            if (ykfVar2 != ykf.c) {
                ykf ykfVar3 = null;
                while (ykfVar2 != null) {
                    ykf ykfVar4 = ykfVar2.b;
                    if (ykfVar2.a != null) {
                        ykfVar3 = ykfVar2;
                    } else if (ykfVar3 != null) {
                        ykfVar3.b = ykfVar4;
                        if (ykfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, ykfVar2, ykfVar4)) {
                    }
                    ykfVar2 = ykfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof skf;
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
        if (this.a instanceof skf) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = o7e.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                tn8.z(", info=[", concat, "]", sb);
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
        ykf ykfVar = ykf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            ykf ykfVar2 = this.c;
            if (ykfVar2 != ykfVar) {
                ykf ykfVar3 = new ykf();
                do {
                    odf odfVar = f;
                    odfVar.c(ykfVar3, ykfVar2);
                    if (odfVar.g(this, ykfVar2, ykfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(ykfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    ykfVar2 = this.c;
                } while (ykfVar2 != ykfVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
