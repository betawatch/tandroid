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
public abstract class dmf implements bb6 {
    public static final boolean d;
    public static final Logger e;
    public static final tef f;
    public static final Object h;
    public volatile Object a;
    public volatile xlf b;
    public volatile bmf c;

    static {
        boolean z;
        tef zlfVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(dmf.class.getName());
        try {
            zlfVar = new amf();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                zlfVar = new ylf(AtomicReferenceFieldUpdater.newUpdater(bmf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(bmf.class, bmf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(dmf.class, bmf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(dmf.class, xlf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(dmf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                zlfVar = new zlf();
                th = e3;
                th2 = e2;
            }
        }
        f = zlfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(dmf dmfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = dmfVar.get();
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

    public static void g(dmf dmfVar) {
        for (bmf b = f.b(dmfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        dmfVar.d();
        xlf a = f.a(dmfVar);
        xlf xlfVar = null;
        while (a != null) {
            xlf xlfVar2 = a.c;
            a.c = xlfVar;
            xlfVar = a;
            a = xlfVar2;
        }
        while (xlfVar != null) {
            Runnable runnable = xlfVar.a;
            xlf xlfVar3 = xlfVar.c;
            runnable.getClass();
            Executor executor = xlfVar.b;
            executor.getClass();
            h(runnable, executor);
            xlfVar = xlfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", nf4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (obj instanceof vlf) {
            RuntimeException runtimeException = ((vlf) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof wlf) {
            throw new ExecutionException(((wlf) obj).a);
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

    @Override // bb6
    public final void b(Runnable runnable, Executor executor) {
        xlf xlfVar;
        xlf xlfVar2 = xlf.d;
        if (!isDone() && (xlfVar = this.b) != xlfVar2) {
            xlf xlfVar3 = new xlf(runnable, executor);
            do {
                xlfVar3.c = xlfVar;
                if (f.e(this, xlfVar, xlfVar3)) {
                    return;
                } else {
                    xlfVar = this.b;
                }
            } while (xlfVar != xlfVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        vlf vlfVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            vlfVar = new vlf(z, new CancellationException("Future.cancel() was called."));
        } else {
            vlfVar = z ? vlf.c : vlf.d;
            vlfVar.getClass();
        }
        if (!f.f(this, obj, vlfVar)) {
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
        bmf bmfVar = bmf.c;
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
            bmf bmfVar2 = this.c;
            if (bmfVar2 != bmfVar) {
                bmf bmfVar3 = new bmf();
                while (true) {
                    tef tefVar = f;
                    tefVar.c(bmfVar3, bmfVar2);
                    boolean g = tefVar.g(this, bmfVar2, bmfVar3);
                    j2 = j3;
                    if (!g) {
                        bmfVar2 = this.c;
                        if (bmfVar2 == bmfVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(bmfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(bmfVar3);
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
            String dmfVar = toString();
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
                    concat = zo8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(rw6.o(str, " for ", dmfVar));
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

    public final void i(bmf bmfVar) {
        bmfVar.a = null;
        while (true) {
            bmf bmfVar2 = this.c;
            if (bmfVar2 != bmf.c) {
                bmf bmfVar3 = null;
                while (bmfVar2 != null) {
                    bmf bmfVar4 = bmfVar2.b;
                    if (bmfVar2.a != null) {
                        bmfVar3 = bmfVar2;
                    } else if (bmfVar3 != null) {
                        bmfVar3.b = bmfVar4;
                        if (bmfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, bmfVar2, bmfVar4)) {
                    }
                    bmfVar2 = bmfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof vlf;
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
        if (this.a instanceof vlf) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = s8e.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                zo8.z(", info=[", concat, "]", sb);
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
        bmf bmfVar = bmf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            bmf bmfVar2 = this.c;
            if (bmfVar2 != bmfVar) {
                bmf bmfVar3 = new bmf();
                do {
                    tef tefVar = f;
                    tefVar.c(bmfVar3, bmfVar2);
                    if (tefVar.g(this, bmfVar2, bmfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(bmfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    bmfVar2 = this.c;
                } while (bmfVar2 != bmfVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
