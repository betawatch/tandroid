// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.telegram.tgnet.ConnectionsManager;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tz2 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(tz2.class, "workerCtl$volatile");
    public static final /* synthetic */ long s = wx.a.objectFieldOffset(tz2.class.getDeclaredField("workerCtl$volatile"));
    public final sbd a;
    public final of9 b;
    public uz2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final /* synthetic */ vz2 n;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public tz2(vz2 vz2Var, int i) {
        this.n = vz2Var;
        setDaemon(true);
        setContextClassLoader(vz2.class.getClassLoader());
        this.a = new sbd();
        this.b = new of9();
        this.c = uz2.d;
        this.nextParkedWorker = vz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final mrb a(boolean z) {
        mrb e;
        mrb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        uz2 uz2Var = this.c;
        vz2 vz2Var = this.n;
        mrb mrbVar = null;
        sbd sbdVar = this.a;
        uz2 uz2Var2 = uz2.a;
        if (uz2Var != uz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = vz2.r;
            do {
                j = atomicLongFieldUpdater.get(vz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    sbdVar.getClass();
                    long j2 = sbd.f;
                    loop1: while (true) {
                        unsafe = wx.a;
                        mrb mrbVar2 = (mrb) unsafe.getObjectVolatile(sbdVar, j2);
                        if (mrbVar2 == null || !mrbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = wx.a;
                            if (unsafe2.compareAndSwapObject(sbdVar, sbd.f, mrbVar2, (Object) null)) {
                                mrbVar = mrbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(sbdVar, j2) == mrbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(sbdVar, sbd.e);
                    int intVolatile2 = unsafe.getIntVolatile(sbdVar, sbd.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || wx.a.getIntVolatile(sbdVar, sbd.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        mrb c = sbdVar.c(intVolatile2, true);
                        if (c != null) {
                            mrbVar = c;
                            break;
                        }
                    }
                    if (mrbVar != null) {
                        return mrbVar;
                    }
                    mrb mrbVar3 = (mrb) vz2Var.f.d();
                    return mrbVar3 == null ? i(1) : mrbVar3;
                }
            } while (!vz2.r.compareAndSet(vz2Var, j, j - 4398046511104L));
            this.c = uz2Var2;
        }
        if (z) {
            boolean z2 = d(vz2Var.a << 1) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            sbdVar.getClass();
            mrb mrbVar4 = (mrb) wx.a(sbd.f, sbdVar, null);
            if (mrbVar4 == null) {
                mrbVar4 = sbdVar.b();
            }
            if (mrbVar4 != null) {
                return mrbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            mrb e3 = e();
            if (e3 != null) {
                return e3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.f;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.f = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & ConnectionsManager.DEFAULT_DATACENTER_ID) % i;
    }

    public final mrb e() {
        int d = d(2);
        vz2 vz2Var = this.n;
        b45 b45Var = vz2Var.f;
        b45 b45Var2 = vz2Var.e;
        if (d == 0) {
            mrb mrbVar = (mrb) b45Var2.d();
            return mrbVar != null ? mrbVar : (mrb) b45Var.d();
        }
        mrb mrbVar2 = (mrb) b45Var.d();
        return mrbVar2 != null ? mrbVar2 : (mrb) b45Var2.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.n.d);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(uz2 uz2Var) {
        uz2 uz2Var2 = this.c;
        boolean z = uz2Var2 == uz2.a;
        if (z) {
            vz2.r.addAndGet(this.n, 4398046511104L);
        }
        if (uz2Var2 != uz2Var) {
            this.c = uz2Var;
        }
        return z;
    }

    public final mrb i(int i) {
        int i2;
        long j;
        mrb mrbVar;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = vz2.r;
        vz2 vz2Var = this.n;
        int i4 = (int) (atomicLongFieldUpdater.get(vz2Var) & 2097151);
        mrb mrbVar2 = null;
        if (i4 < 2) {
            return null;
        }
        int d = d(i4);
        int i5 = 0;
        long j4 = Long.MAX_VALUE;
        while (i5 < i4) {
            d++;
            if (d > i4) {
                d = 1;
            }
            tz2 tz2Var = (tz2) vz2Var.h.b(d);
            if (tz2Var == null || tz2Var == this) {
                i2 = i4;
            } else {
                sbd sbdVar = tz2Var.a;
                if (i3 == 3) {
                    mrbVar = sbdVar.b();
                    i2 = i4;
                    j = 0;
                } else {
                    sbdVar.getClass();
                    Unsafe unsafe2 = wx.a;
                    int intVolatile = unsafe2.getIntVolatile(sbdVar, sbd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(sbdVar, sbd.g);
                    boolean z = i3 == 1;
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (wx.a.getIntVolatile(sbdVar, sbd.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        mrb c = sbdVar.c(intVolatile, z);
                        if (c != null) {
                            mrbVar = c;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                    mrbVar = mrbVar2;
                }
                of9 of9Var = this.b;
                if (mrbVar != null) {
                    of9Var.a = mrbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = sbd.f;
                    while (true) {
                        mrb mrbVar3 = (mrb) wx.a.getObjectVolatile(sbdVar, j5);
                        if (mrbVar3 == null) {
                            break;
                        }
                        if (((mrbVar3.b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        qrb.f.getClass();
                        sbd sbdVar2 = sbdVar;
                        long nanoTime = System.nanoTime() - mrbVar3.a;
                        long j6 = qrb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = wx.a;
                            if (unsafe.compareAndSwapObject(sbdVar2, sbd.f, mrbVar3, (Object) null)) {
                                of9Var.a = mrbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(sbdVar2, j5) == mrbVar3);
                        sbdVar = sbdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    mrb mrbVar4 = (mrb) of9Var.a;
                    of9Var.a = null;
                    return mrbVar4;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            mrbVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        uz2 uz2Var;
        loop0: while (true) {
            boolean z = false;
            while (vz2.s.get(this.n) == 0) {
                uz2 uz2Var2 = this.c;
                uz2 uz2Var3 = uz2.e;
                if (uz2Var2 == uz2Var3) {
                    break loop0;
                }
                mrb a = a(this.h);
                if (a != null) {
                    this.e = 0L;
                    vz2 vz2Var = this.n;
                    this.d = 0L;
                    if (this.c == uz2.c) {
                        this.c = uz2.b;
                    }
                    if (a.b) {
                        if (h(uz2.b) && !vz2Var.e() && !vz2Var.d(vz2.r.get(vz2Var))) {
                            vz2Var.e();
                        }
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        vz2.r.addAndGet(vz2Var, -2097152L);
                        if (this.c != uz2Var3) {
                            this.c = uz2.d;
                        }
                    } else {
                        try {
                            a.run();
                        } catch (Throwable th2) {
                            Thread currentThread2 = Thread.currentThread();
                            currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th2);
                        }
                    }
                } else {
                    this.h = false;
                    if (this.e == 0) {
                        Object obj = this.nextParkedWorker;
                        xu5 xu5Var = vz2.w;
                        if (obj != xu5Var) {
                            int i = -1;
                            wx.a.putIntVolatile(this, s, -1);
                            while (this.nextParkedWorker != vz2.w) {
                                Unsafe unsafe = wx.a;
                                long j = s;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    vz2 vz2Var2 = this.n;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = vz2.s;
                                    if (atomicIntegerFieldUpdater.get(vz2Var2) == 0) {
                                        uz2 uz2Var4 = this.c;
                                        uz2 uz2Var5 = uz2.e;
                                        if (uz2Var4 != uz2Var5) {
                                            h(uz2.c);
                                            Thread.interrupted();
                                            if (this.d == 0) {
                                                uz2Var = uz2Var5;
                                                this.d = System.nanoTime() + this.n.c;
                                            } else {
                                                uz2Var = uz2Var5;
                                            }
                                            LockSupport.parkNanos(this.n.c);
                                            if (System.nanoTime() - this.d >= 0) {
                                                this.d = 0L;
                                                vz2 vz2Var3 = this.n;
                                                synchronized (vz2Var3.h) {
                                                    if (!(atomicIntegerFieldUpdater.get(vz2Var3) != 0)) {
                                                        AtomicLongFieldUpdater atomicLongFieldUpdater = vz2.r;
                                                        if (((int) (atomicLongFieldUpdater.get(vz2Var3) & 2097151)) > vz2Var3.a) {
                                                            if (unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                                int i2 = this.indexInArray;
                                                                f(0);
                                                                vz2Var3.c(this, i2, 0);
                                                                int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(vz2Var3) & 2097151);
                                                                if (andDecrement != i2) {
                                                                    Object b = vz2Var3.h.b(andDecrement);
                                                                    b.getClass();
                                                                    tz2 tz2Var = (tz2) b;
                                                                    vz2Var3.h.c(i2, tz2Var);
                                                                    tz2Var.f(i2);
                                                                    vz2Var3.c(tz2Var, andDecrement, i2);
                                                                }
                                                                vz2Var3.h.c(andDecrement, null);
                                                                this.c = uz2Var;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i = -1;
                                        }
                                    }
                                }
                            }
                        } else {
                            vz2 vz2Var4 = this.n;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = vz2.n;
                            if (this.nextParkedWorker == xu5Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(vz2Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = vz2Var4.h.b((int) (j2 & 2097151));
                                    vz2 vz2Var5 = vz2Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (!atomicLongFieldUpdater3.compareAndSet(vz2Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                        vz2Var4 = vz2Var5;
                                    }
                                }
                            }
                        }
                    } else if (z) {
                        h(uz2.c);
                        Thread.interrupted();
                        LockSupport.parkNanos(this.e);
                        this.e = 0L;
                    } else {
                        z = true;
                    }
                }
            }
            break loop0;
        }
        h(uz2.e);
    }
}
