package org.telegram.messenger;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class AnimatedFileDrawableStream implements gd4 {
    public final boolean E;
    public int F;
    public boolean G;
    public fd4 a;
    public CountDownLatch b;
    public final TLRPC.Document c;
    public final jq5 d;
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
    public AnimatedFileDrawableStream(TLRPC.Document document, jq5 jq5Var, Object obj, int i, boolean z, int i2, int i3) {
        this.c = document;
        this.d = jq5Var;
        this.e = obj;
        this.f = i;
        this.w = z;
        this.E = i2;
        vd4 H = vd4.H(i);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        fd4[] fd4VarArr = new fd4[1];
        vd4.K.c(new hd4(H, fd4VarArr, document, jq5Var, obj, i2, this, 0L, z, i3, countDownLatch));
        vd4.a(countDownLatch, true);
        this.a = fd4VarArr[0];
    }

    @Override // gd4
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
                    vd4.H(this.f).b0(this.c, false, true);
                }
            }
            Object obj = this.e;
            if (obj instanceof a87) {
                a87 a87Var = (a87) obj;
                tr3 q = tr3.q(a87Var.K1);
                int e1 = a87Var.e1();
                ArrayList arrayList = q.H;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        z2 = false;
                        break;
                    } else {
                        if (((a87) arrayList.get(i)).k.id == e1) {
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
        vd4.H(i).g(this.c);
        jq5 jq5Var = this.d;
        if (jq5Var != null) {
            vd4.H(i).e(null, null, null, jq5Var.f, "mp4", null);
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
    /* JADX WARN: Type inference failed for: r10v1, types: [java.io.Serializable, long[]] */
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
                int i6 = this.F + 1;
                this.F = i6;
                if (!this.G && i6 > 200) {
                    this.G = true;
                    ae4.g(new RuntimeException("infinity stream reading!!!"), true);
                }
                return 0;
            }
            if (i4 == 0) {
                return 0;
            }
            long j3 = 0;
            while (j3 == 0) {
                try {
                    fd4 fd4Var = this.a;
                    j = i;
                    fd4Var.getClass();
                    CountDownLatch countDownLatch = new CountDownLatch(r2);
                    ?? r10 = new long[2];
                    Utilities.d.c(new wx4((Object) fd4Var, (Serializable) r10, j, i4, (Object) countDownLatch, (byte) 4));
                    try {
                        countDownLatch.await();
                    } catch (Exception unused) {
                    }
                    j2 = r10[i5];
                    try {
                        if (!this.x) {
                            try {
                                if (r10[r2] != 0) {
                                    this.x = r2;
                                    this.y = this.a.L0.getAbsolutePath();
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
                        if (this.a.Z || this.r != j || this.w) {
                            vd4 H = vd4.H(this.f);
                            TLRPC.Document document = this.c;
                            jq5 jq5Var = this.d;
                            Object obj = this.e;
                            boolean z3 = this.w;
                            boolean z4 = this.E;
                            int i7 = document == null ? r2 : i5;
                            CountDownLatch countDownLatch2 = new CountDownLatch(r2);
                            int i8 = r2;
                            fd4[] fd4VarArr = new fd4[i8];
                            boolean z5 = i8;
                            i3 = i5;
                            vd4.K.c(new hd4(H, fd4VarArr, document, jq5Var, obj, z4 ? 1 : 0, this, j, z3, i7, countDownLatch2));
                            vd4.a(countDownLatch2, z5);
                            fd4 fd4Var2 = fd4VarArr[i3];
                            fd4 fd4Var3 = this.a;
                            if (fd4Var3 != fd4Var2) {
                                try {
                                    fd4Var3.getClass();
                                    Utilities.d.c(new wc4(fd4Var3, this, z5 ? (byte) 1 : (byte) 0));
                                    this.a = fd4Var2;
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
                            vd4.H(this.f).d0(this.c, i3, z2);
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
                        ae4.g(e, z);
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
