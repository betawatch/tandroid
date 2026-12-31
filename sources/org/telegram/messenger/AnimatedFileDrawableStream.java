package org.telegram.messenger;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class AnimatedFileDrawableStream implements xd4 {
    public final boolean H;
    public int I;
    public boolean J;
    public wd4 a;
    public CountDownLatch b;
    public final TLRPC.Document c;
    public final tq5 d;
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
    public AnimatedFileDrawableStream(TLRPC.Document document, tq5 tq5Var, Object obj, int i, boolean z, int i2, int i3) {
        this.c = document;
        this.d = tq5Var;
        this.e = obj;
        this.f = i;
        this.w = z;
        this.H = i2;
        le4 I = le4.I(i);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        wd4[] wd4VarArr = new wd4[1];
        le4.N.b(new yd4(I, wd4VarArr, document, tq5Var, obj, i2, this, 0L, z, i3, countDownLatch));
        le4.a(countDownLatch, true);
        this.a = wd4VarArr[0];
    }

    @Override // xd4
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
                    le4.I(this.f).c0(this.c, false, true);
                }
            }
            Object obj = this.e;
            if (obj instanceof z77) {
                z77 z77Var = (z77) obj;
                ls3 q = ls3.q(z77Var.K1);
                int j1 = z77Var.j1();
                ArrayList arrayList = q.K;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        z2 = false;
                        break;
                    } else {
                        if (((z77) arrayList.get(i)).k.id == j1) {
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
        le4.I(i).g(this.c);
        tq5 tq5Var = this.d;
        if (tq5Var != null) {
            le4.I(i).e(null, null, null, tq5Var.f, "mp4", null);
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
                    qe4.g(new RuntimeException("infinity stream reading!!!"), true);
                }
                return 0;
            }
            if (i4 == 0) {
                return 0;
            }
            long j3 = 0;
            while (j3 == 0) {
                try {
                    wd4 wd4Var = this.a;
                    j = i;
                    wd4Var.getClass();
                    CountDownLatch countDownLatch = new CountDownLatch(r2);
                    long[] jArr = new long[2];
                    Utilities.d.b(new ky4(wd4Var, jArr, j, i4, countDownLatch));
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
                            le4 I = le4.I(this.f);
                            TLRPC.Document document = this.c;
                            tq5 tq5Var = this.d;
                            Object obj = this.e;
                            boolean z3 = this.w;
                            boolean z4 = this.H;
                            int i7 = document == null ? r2 : i5;
                            CountDownLatch countDownLatch2 = new CountDownLatch(r2);
                            int i8 = r2;
                            wd4[] wd4VarArr = new wd4[i8];
                            boolean z5 = i8;
                            i3 = i5;
                            le4.N.b(new yd4(I, wd4VarArr, document, tq5Var, obj, z4 ? 1 : 0, this, j, z3, i7, countDownLatch2));
                            le4.a(countDownLatch2, z5);
                            wd4 wd4Var2 = wd4VarArr[i3];
                            wd4 wd4Var3 = this.a;
                            if (wd4Var3 != wd4Var2) {
                                try {
                                    wd4Var3.getClass();
                                    Utilities.d.b(new nd4(wd4Var3, this, z5 ? (byte) 1 : (byte) 0));
                                    this.a = wd4Var2;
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
                            le4.I(this.f).e0(this.c, i3, z2);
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
                        qe4.g(e, z);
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
