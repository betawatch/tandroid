package org.telegram.messenger;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class AnimatedFileDrawableStream implements bg4 {
    public final boolean H;
    public int I;
    public boolean J;
    public ag4 a;
    public CountDownLatch b;
    public final TLRPC.Document c;
    public final au5 d;
    public final Object e;
    public final int f;
    public volatile boolean h;
    public final Object n = new Object();
    public long r;
    public boolean s;
    public final boolean w;
    public boolean x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public AnimatedFileDrawableStream(TLRPC.Document document, au5 au5Var, Object obj, int i, boolean z, int i2, int i3) {
        this.c = document;
        this.d = au5Var;
        this.e = obj;
        this.f = i;
        this.w = z;
        this.H = i2;
        pg4 I = pg4.I(i);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ag4[] ag4VarArr = new ag4[1];
        pg4.N.b(new cg4(I, ag4VarArr, document, au5Var, obj, i2, this, 0L, z, i3, countDownLatch));
        pg4.a(countDownLatch, true);
        this.a = ag4VarArr[0];
    }

    @Override // bg4
    public final void a() {
        CountDownLatch countDownLatch = this.b;
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.b = null;
        }
    }

    public final void b(boolean z) {
        boolean z2;
        if (this.h) {
            return;
        }
        synchronized (this.n) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
                this.b = null;
                if (z && !this.h && !this.w) {
                    pg4.I(this.f).c0(this.c, false, true);
                }
            }
            Object obj = this.e;
            if (obj instanceof dc7) {
                dc7 dc7Var = (dc7) obj;
                bu3 q = bu3.q(dc7Var.K1);
                int j1 = dc7Var.j1();
                ArrayList arrayList = q.K;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        z2 = false;
                        break;
                    } else {
                        if (((dc7) arrayList.get(i)).k.id == j1) {
                            z2 = true;
                            break;
                        }
                        i++;
                    }
                }
                if (z2) {
                    z = false;
                }
            }
            if (z) {
                c();
            }
            this.h = true;
        }
    }

    public final void c() {
        int i = this.f;
        pg4.I(i).g(this.c);
        au5 au5Var = this.d;
        if (au5Var != null) {
            pg4.I(i).e(null, null, null, au5Var.f, "mp4", null);
        }
    }

    public void cancel() {
        b(true);
    }

    public final void d() {
        synchronized (this.n) {
            this.h = false;
        }
    }

    public String getFinishedFilePath() {
        return this.y;
    }

    public boolean isCanceled() {
        return this.h;
    }

    public boolean isFinishedLoadingFile() {
        return this.x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public int read(int i, int i2) {
        boolean z;
        long j;
        long j2;
        boolean z2;
        int i3;
        int i4 = i2;
        synchronized (this.n) {
            int i5 = 0;
            ?? r2 = 1;
            if (this.h) {
                int i6 = this.I + 1;
                this.I = i6;
                if (!this.J && i6 > 200) {
                    this.J = true;
                    ug4.g(new RuntimeException("infinity stream reading!!!"), true);
                }
                return 0;
            }
            if (i4 == 0) {
                return 0;
            }
            long j3 = 0;
            while (j3 == 0) {
                try {
                    ag4 ag4Var = this.a;
                    j = i;
                    ag4Var.getClass();
                    CountDownLatch countDownLatch = new CountDownLatch(r2);
                    long[] jArr = new long[2];
                    Utilities.d.b(new a15(ag4Var, jArr, j, i4, countDownLatch));
                    try {
                        countDownLatch.await();
                    } catch (Exception unused) {
                    }
                    j2 = jArr[i5];
                    try {
                        if (!this.x) {
                            try {
                                if (jArr[r2] != 0) {
                                    this.x = r2;
                                    this.y = this.a.I0.getAbsolutePath();
                                }
                            } catch (Exception e) {
                                e = e;
                                z = i5;
                                j3 = j2;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        j3 = j2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
                if (j2 == 0) {
                    synchronized (this.n) {
                        if (this.h) {
                            c();
                            return i5;
                        }
                        this.b = new CountDownLatch(r2);
                        if (this.a.Y || this.r != j || this.w) {
                            pg4 I = pg4.I(this.f);
                            TLRPC.Document document = this.c;
                            au5 au5Var = this.d;
                            Object obj = this.e;
                            boolean z3 = this.w;
                            boolean z4 = this.H;
                            int i7 = document == null ? r2 : i5;
                            CountDownLatch countDownLatch2 = new CountDownLatch(r2);
                            int i8 = r2;
                            ag4[] ag4VarArr = new ag4[i8];
                            boolean z5 = i8;
                            i3 = i5;
                            pg4.N.b(new cg4(I, ag4VarArr, document, au5Var, obj, z4 ? 1 : 0, this, j, z3, i7, countDownLatch2));
                            pg4.a(countDownLatch2, z5);
                            ag4 ag4Var2 = ag4VarArr[i3];
                            ag4 ag4Var3 = this.a;
                            if (ag4Var3 != ag4Var2) {
                                try {
                                    ag4Var3.getClass();
                                    Utilities.d.b(new rf4(ag4Var3, this, z5 ? (byte) 1 : (byte) 0));
                                    this.a = ag4Var2;
                                } catch (Exception e4) {
                                    e = e4;
                                    j3 = j2;
                                    z = i3;
                                }
                            }
                            this.r = j + j2;
                            z2 = z5;
                        } else {
                            z2 = r2;
                            i3 = i5;
                        }
                        synchronized (this.n) {
                            if (this.h) {
                                this.b = null;
                                c();
                                return i3;
                            }
                        }
                        if (!this.w) {
                            pg4.I(this.f).e0(this.c, i3, z2);
                        }
                        CountDownLatch countDownLatch3 = this.b;
                        if (countDownLatch3 != null) {
                            this.s = z2;
                            countDownLatch3.await();
                            this.s = false;
                        }
                        e = e2;
                        j3 = j2;
                        z = 0;
                        ug4.g(e, z);
                        return (int) j3;
                    }
                }
                z2 = r2;
                r2 = z2;
                j3 = j2;
                i5 = 0;
                i4 = i2;
            }
            this.r = i + j3;
            return (int) j3;
        }
    }
}
