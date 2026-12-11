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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class ipf implements pd6 {
    public static final boolean d;
    public static final Logger e;
    public static final fif f;
    public static final Object h;
    public volatile Object a;
    public volatile cpf b;
    public volatile gpf c;

    static {
        boolean z;
        fif epfVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(ipf.class.getName());
        try {
            epfVar = new fpf();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                epfVar = new dpf(AtomicReferenceFieldUpdater.newUpdater(gpf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(gpf.class, gpf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ipf.class, gpf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ipf.class, cpf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ipf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                epfVar = new epf();
                th = e3;
                th2 = e2;
            }
        }
        f = epfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(ipf ipfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = ipfVar.get();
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

    public static void g(ipf ipfVar) {
        for (gpf b = f.b(ipfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        ipfVar.d();
        cpf a = f.a(ipfVar);
        cpf cpfVar = null;
        while (a != null) {
            cpf cpfVar2 = a.c;
            a.c = cpfVar;
            cpfVar = a;
            a = cpfVar2;
        }
        while (cpfVar != null) {
            Runnable runnable = cpfVar.a;
            cpf cpfVar3 = cpfVar.c;
            runnable.getClass();
            Executor executor = cpfVar.b;
            executor.getClass();
            h(runnable, executor);
            cpfVar = cpfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ah4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (obj instanceof apf) {
            RuntimeException runtimeException = ((apf) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof bpf) {
            throw new ExecutionException(((bpf) obj).a);
        }
        if (obj == h) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        if (this instanceof ScheduledFuture) {
            return zr8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // pd6
    public final void b(Runnable runnable, Executor executor) {
        cpf cpfVar;
        cpf cpfVar2 = cpf.d;
        if (!isDone() && (cpfVar = this.b) != cpfVar2) {
            cpf cpfVar3 = new cpf(runnable, executor);
            do {
                cpfVar3.c = cpfVar;
                if (f.e(this, cpfVar, cpfVar3)) {
                    return;
                } else {
                    cpfVar = this.b;
                }
            } while (cpfVar != cpfVar2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        apf apfVar;
        Object obj = this.a;
        if (obj != null) {
            return false;
        }
        if (d) {
            apfVar = new apf(z, new CancellationException("Future.cancel() was called."));
        } else {
            apfVar = z ? apf.c : apf.d;
            apfVar.getClass();
        }
        if (!f.f(this, obj, apfVar)) {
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
        gpf gpfVar = gpf.c;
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
            gpf gpfVar2 = this.c;
            if (gpfVar2 != gpfVar) {
                gpf gpfVar3 = new gpf();
                while (true) {
                    fif fifVar = f;
                    fifVar.c(gpfVar3, gpfVar2);
                    boolean g = fifVar.g(this, gpfVar2, gpfVar3);
                    j2 = j3;
                    if (!g) {
                        gpfVar2 = this.c;
                        if (gpfVar2 == gpfVar) {
                            break;
                        }
                        j3 = j2;
                    } else {
                        while (true) {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                i(gpfVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return j(obj2);
                            }
                            nanoTime = nanoTime2 - System.nanoTime();
                            if (nanoTime < 1000) {
                                i(gpfVar3);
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
            String ipfVar = toString();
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
                    concat = zr8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(ah4.y(str, " for ", ipfVar));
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

    public final void i(gpf gpfVar) {
        gpfVar.a = null;
        while (true) {
            gpf gpfVar2 = this.c;
            if (gpfVar2 != gpf.c) {
                gpf gpfVar3 = null;
                while (gpfVar2 != null) {
                    gpf gpfVar4 = gpfVar2.b;
                    if (gpfVar2.a != null) {
                        gpfVar3 = gpfVar2;
                    } else if (gpfVar3 != null) {
                        gpfVar3.b = gpfVar4;
                        if (gpfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, gpfVar2, gpfVar4)) {
                    }
                    gpfVar2 = gpfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof apf;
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
        if (this.a instanceof apf) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                concat = a();
                int i = xbe.a;
                if (concat != null) {
                }
                concat = null;
            } catch (RuntimeException | StackOverflowError e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null) {
                zr8.z(", info=[", concat, "]", sb);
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
        gpf gpfVar = gpf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            gpf gpfVar2 = this.c;
            if (gpfVar2 != gpfVar) {
                gpf gpfVar3 = new gpf();
                do {
                    fif fifVar = f;
                    fifVar.c(gpfVar3, gpfVar2);
                    if (fifVar.g(this, gpfVar2, gpfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(gpfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    gpfVar2 = this.c;
                } while (gpfVar2 != gpfVar);
            }
            Object obj3 = this.a;
            obj3.getClass();
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
