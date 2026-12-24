// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.SystemClock;
import android.view.View;
import java.util.Random;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class rd0 {
    public float A;
    public boolean B;
    public boolean a;
    public boolean d;
    public ValueAnimator f;
    public boolean g;
    public Runnable j;
    public int k;
    public boolean l;
    public final boolean m;
    public int n;
    public int o;
    public int p;
    public final View r;
    public int s;
    public boolean w;
    public boolean x;
    public zhb y;
    public final Random z;
    public final qd0[] b = new qd0[3];
    public final qd0[] c = new qd0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = bm.M(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public rd0(View view, boolean z) {
        a73 a73Var = a73.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            qd0[] qd0VarArr = this.b;
            qd0 qd0Var = new qd0();
            qd0VarArr[i] = qd0Var;
            qd0Var.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.K0 = true;
            imageReceiver.o0(bm.M(12.0f));
            this.b[i].a = new ad0((k0c) null);
            this.b[i].a.s(bm.M(12.0f));
            qd0[] qd0VarArr2 = this.c;
            qd0 qd0Var2 = new qd0();
            qd0VarArr2[i] = qd0Var2;
            qd0Var2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.K0 = true;
            imageReceiver2.o0(bm.M(12.0f));
            this.c[i].a = new ad0((k0c) null);
            this.c[i].a.s(bm.M(12.0f));
        }
        this.m = z;
        this.i.setColor(0);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        qd0[] qd0VarArr;
        qd0[] qd0VarArr2;
        if (!this.d || !z) {
            this.e = 1.0f;
            k();
            return;
        }
        qd0[] qd0VarArr3 = new qd0[3];
        int i = 0;
        boolean z3 = false;
        while (true) {
            qd0VarArr = this.b;
            qd0VarArr2 = this.c;
            if (i >= 3) {
                break;
            }
            qd0VarArr3[i] = qd0VarArr[i];
            qd0 qd0Var = qd0VarArr[i];
            long j = qd0Var.g;
            qd0 qd0Var2 = qd0VarArr2[i];
            if (j != qd0Var2.g) {
                z3 = true;
            } else {
                qd0Var.d = qd0Var2.d;
            }
            i++;
        }
        if (!z3) {
            this.e = 1.0f;
            return;
        }
        for (int i2 = 0; i2 < 3; i2++) {
            int i3 = 0;
            while (true) {
                if (i3 >= 3) {
                    qd0VarArr2[i2].i = 0;
                    break;
                }
                if (qd0VarArr[i3].g == qd0VarArr2[i2].g) {
                    qd0VarArr3[i3] = null;
                    if (i2 == i3) {
                        qd0 qd0Var3 = qd0VarArr2[i2];
                        qd0Var3.i = -1;
                        wi5 wi5Var = qd0Var3.b;
                        qd0 qd0Var4 = qd0VarArr[i2];
                        qd0Var3.b = qd0Var4.b;
                        qd0Var4.b = wi5Var;
                    } else {
                        qd0 qd0Var5 = qd0VarArr2[i2];
                        qd0Var5.i = 2;
                        qd0Var5.j = i3;
                    }
                } else {
                    i3++;
                }
            }
        }
        for (int i4 = 0; i4 < 3; i4++) {
            qd0 qd0Var6 = qd0VarArr3[i4];
            if (qd0Var6 != null) {
                qd0Var6.i = 1;
            }
        }
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f.cancel();
            if (this.w) {
                k();
                this.w = false;
            }
        }
        this.e = 0.0f;
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new g0(this, (byte) 13));
            this.f.addListener(new h0(this, (byte) 20));
            this.f.setDuration(this.v);
            this.f.setInterpolator(a73.f);
            this.f.start();
        } else {
            this.w = true;
        }
        d();
    }

    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i;
        }
        int i2 = this.k;
        return bm.M((i2 == 4 || i2 == 10) ? 32.0f : 24.0f);
    }

    public final float c() {
        int M;
        int i = this.k;
        boolean z = i == 4 || i == 10;
        if (i == 11) {
            M = bm.M(12.0f);
        } else {
            int i2 = this.s;
            M = i2 != 0 ? (int) (i2 * this.t) : bm.M(z ? 24.0f : 20.0f);
        }
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (this.b[i4].g != 0) {
                i3++;
            }
        }
        return (Math.max(0, i3 - 1) * M) + (i3 > 0 ? b() : 0);
    }

    public final void d() {
        View view = this.r;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void e() {
        if (this.B) {
            return;
        }
        this.B = true;
        for (int i = 0; i < 3; i++) {
            this.b[i].e.H();
            this.c[i].e.H();
        }
    }

    public final void f() {
        if (this.B) {
            this.B = false;
            this.d = false;
            for (int i = 0; i < 3; i++) {
                this.b[i].e.J();
                this.c[i].e.J();
            }
            if (this.k == 3) {
                p0c.E0().a(0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x064b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x05f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Canvas canvas) {
        int M;
        qd0[] qd0VarArr;
        qd0[] qd0VarArr2;
        Canvas canvas2;
        int i;
        qd0[] qd0VarArr3;
        float f;
        float f2;
        qd0[] qd0VarArr4;
        int i2;
        boolean z;
        float f3;
        float f4;
        int i3;
        Paint paint;
        boolean z2;
        float f5;
        qd0 qd0Var;
        qd0 qd0Var2;
        TLRPC.GroupCallParticipant groupCallParticipant;
        float b;
        int i4;
        float f6;
        int i5;
        qd0[] qd0VarArr5;
        int i6;
        float f7;
        boolean z3;
        float f8;
        zhb zhbVar;
        boolean z4;
        int i7;
        float f9;
        int i8;
        boolean z5 = true;
        this.d = true;
        int i9 = this.k;
        int i10 = 10;
        boolean z6 = i9 == 4 || i9 == 10;
        int b2 = b();
        if (this.k == 11) {
            M = bm.M(12.0f);
        } else {
            int i11 = this.s;
            M = i11 != 0 ? (int) (i11 * this.t) : bm.M(z6 ? 24.0f : 20.0f);
        }
        int i12 = M;
        int i13 = 0;
        while (true) {
            qd0VarArr = this.b;
            if (i13 >= 3) {
                break;
            }
            long j = qd0VarArr[i13].g;
            i13++;
        }
        int i14 = this.k;
        int M2 = (i14 == 0 || i14 == 10 || i14 == 11) ? 0 : bm.M(10.0f);
        int c = this.l ? (this.p - ((int) c())) / 2 : M2;
        boolean z7 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        int i15 = this.k;
        Paint paint2 = this.h;
        if (i15 == 4) {
            paint2.setColor(p0c.v0(null, p0c.p7, false));
        } else if (i15 != 3) {
            paint2.setColor(p0c.v0(null, z7 ? p0c.t7 : p0c.s7, false));
        }
        int i16 = 0;
        int i17 = 0;
        while (true) {
            qd0VarArr2 = this.c;
            if (i16 >= 3) {
                break;
            }
            qd0[] qd0VarArr6 = qd0VarArr;
            if (qd0VarArr2[i16].g != 0) {
                i17++;
            }
            i16++;
            qd0VarArr = qd0VarArr6;
        }
        qd0[] qd0VarArr7 = qd0VarArr;
        int i18 = this.k;
        boolean z8 = i18 == 0 || i18 == 1 || i18 == 3 || i18 == 4 || i18 == 5 || i18 == 10 || i18 == 11;
        if (z8) {
            float M3 = i18 == 10 ? bm.M(16.0f) : 0.0f;
            if (this.x) {
                M3 += bm.M(20.0f);
            }
            float f10 = -M3;
            float f11 = this.p + M3;
            float f12 = this.o + M3;
            qd0VarArr3 = qd0VarArr2;
            i = 2;
            f = 0.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(f10, f10, f11, f12, xw7.d4, 31);
        } else {
            canvas2 = canvas;
            i = 2;
            qd0VarArr3 = qd0VarArr2;
            f = 0.0f;
        }
        this.A = f;
        boolean z9 = this.x;
        View view = this.r;
        float f13 = 1.0f;
        if (z9) {
            int i19 = i;
            while (i19 >= 0) {
                int i20 = 0;
                while (i20 < i) {
                    if (i20 == 0) {
                        if (this.e != f13) {
                            qd0VarArr5 = qd0VarArr3;
                        }
                        i6 = i19;
                        i20++;
                        i19 = i6;
                        f13 = 1.0f;
                        z5 = true;
                        i10 = 10;
                        i = 2;
                    } else {
                        qd0VarArr5 = qd0VarArr7;
                    }
                    if (i20 != z5 || this.e == f13 || qd0VarArr5[i19].i == z5) {
                        ImageReceiver imageReceiver = qd0VarArr5[i19].e;
                        if (imageReceiver.C()) {
                            if (i20 == 0) {
                                if (this.l) {
                                    f7 = f13;
                                    i8 = vu8.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), i);
                                } else {
                                    f7 = f13;
                                    i8 = M2;
                                }
                                imageReceiver.L0 = (i12 * i19) + i8;
                            } else {
                                f7 = f13;
                                imageReceiver.L0 = (i12 * i19) + c;
                            }
                            int i21 = this.k;
                            if (i21 == 0 || i21 == i10 || i21 == 11) {
                                imageReceiver.M0 = (this.o - b2) / 2.0f;
                            } else {
                                imageReceiver.M0 = bm.M(i21 == 4 ? 8.0f : 6.0f);
                            }
                            if (this.e != f7) {
                                int i22 = qd0VarArr5[i19].i;
                                if (i22 == z5) {
                                    canvas2.save();
                                    float f14 = f7 - this.e;
                                    canvas2.scale(f14, f14, imageReceiver.q(), imageReceiver.r());
                                    f9 = f7 - this.e;
                                } else if (i22 == 0) {
                                    canvas2.save();
                                    float f15 = this.e;
                                    canvas2.scale(f15, f15, imageReceiver.q(), imageReceiver.r());
                                    f9 = this.e;
                                } else if (i22 == i) {
                                    if (this.l) {
                                        i7 = vu8.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), i);
                                    } else {
                                        i7 = M2;
                                    }
                                    int i23 = (i12 * i19) + i7;
                                    int i24 = (qd0VarArr5[i19].j * i12) + c;
                                    float f16 = this.e;
                                    imageReceiver.L0 = (int) ho4.z(f7, f16, i24, i23 * f16);
                                } else if (i22 == -1 && this.l) {
                                    int E = vu8.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), i) + (i12 * i19);
                                    float f17 = this.e;
                                    imageReceiver.L0 = (int) ho4.z(1.0f, f17, c + r5, E * f17);
                                }
                                f8 = f9;
                                z3 = z5;
                                float f18 = f8 * this.u;
                                float b3 = (b() / 2.0f) + bm.M(4.0f);
                                zhbVar = this.y;
                                if (zhbVar != null) {
                                    zhbVar = new zhb();
                                    int i25 = p0c.Ch;
                                    zhbVar.n = i25;
                                    i6 = i19;
                                    int i26 = p0c.Eh;
                                    zhbVar.o = i26;
                                    zhbVar.a = z5;
                                    z4 = z3;
                                    zhbVar.d(p0c.v0(null, i25, false), p0c.v0(null, i26, false), 0, 0);
                                    this.y = zhbVar;
                                } else {
                                    i6 = i19;
                                    z4 = z3;
                                }
                                zhbVar.b(0.0f, 0.0f, view.getMeasuredHeight(), bm.M(40.0f));
                                this.y.c.setAlpha((int) (f18 * 255.0f));
                                canvas2.drawCircle(imageReceiver.q(), imageReceiver.r(), b3, this.y.c);
                                if (!z4) {
                                    canvas2.restore();
                                }
                                i20++;
                                i19 = i6;
                                f13 = 1.0f;
                                z5 = true;
                                i10 = 10;
                                i = 2;
                            }
                            z3 = false;
                            f8 = 1.0f;
                            float f182 = f8 * this.u;
                            float b32 = (b() / 2.0f) + bm.M(4.0f);
                            zhbVar = this.y;
                            if (zhbVar != null) {
                            }
                            zhbVar.b(0.0f, 0.0f, view.getMeasuredHeight(), bm.M(40.0f));
                            this.y.c.setAlpha((int) (f182 * 255.0f));
                            canvas2.drawCircle(imageReceiver.q(), imageReceiver.r(), b32, this.y.c);
                            if (!z4) {
                            }
                            i20++;
                            i19 = i6;
                            f13 = 1.0f;
                            z5 = true;
                            i10 = 10;
                            i = 2;
                        }
                    }
                    i6 = i19;
                    i20++;
                    i19 = i6;
                    f13 = 1.0f;
                    z5 = true;
                    i10 = 10;
                    i = 2;
                }
                i19--;
                f13 = 1.0f;
                z5 = true;
                i10 = 10;
                i = 2;
            }
        }
        for (int i27 = 2; i27 >= 0; i27--) {
            int i28 = 0;
            while (i28 < 2) {
                if (i28 == 0) {
                    f2 = 1.0f;
                    if (this.e != 1.0f) {
                        qd0VarArr4 = qd0VarArr3;
                    }
                    i2 = i28;
                    i28 = i2 + 1;
                } else {
                    f2 = 1.0f;
                    qd0VarArr4 = qd0VarArr7;
                }
                if (i28 != 1 || this.e == f2 || qd0VarArr4[i27].i == 1) {
                    ImageReceiver imageReceiver2 = qd0VarArr4[i27].e;
                    if (imageReceiver2.C()) {
                        if (i28 == 0) {
                            if (this.l) {
                                i5 = vu8.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), 2);
                            } else {
                                i5 = M2;
                            }
                            imageReceiver2.L0 = (i12 * i27) + i5;
                        } else {
                            imageReceiver2.L0 = (i12 * i27) + c;
                        }
                        int i29 = this.k;
                        if (i29 == 0 || i29 == 10 || i29 == 11) {
                            imageReceiver2.M0 = (this.o - b2) / 2.0f;
                        } else {
                            imageReceiver2.M0 = bm.M(i29 == 4 ? 8.0f : 6.0f);
                        }
                        if (this.e != 1.0f) {
                            int i30 = qd0VarArr4[i27].i;
                            if (i30 == 1) {
                                canvas2.save();
                                float f19 = 1.0f - this.e;
                                canvas2.scale(f19, f19, imageReceiver2.q(), imageReceiver2.r());
                                f6 = 1.0f - this.e;
                            } else if (i30 == 0) {
                                canvas2.save();
                                float f20 = this.e;
                                canvas2.scale(f20, f20, imageReceiver2.q(), imageReceiver2.r());
                                f6 = this.e;
                            } else if (i30 == 2) {
                                if (this.l) {
                                    i4 = vu8.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), 2);
                                } else {
                                    i4 = M2;
                                }
                                int i31 = (i12 * i27) + i4;
                                int i32 = (qd0VarArr4[i27].j * i12) + c;
                                float f21 = this.e;
                                imageReceiver2.L0 = (int) ho4.z(1.0f, f21, i32, i31 * f21);
                            } else if (i30 == -1 && this.l) {
                                int E2 = vu8.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), 2) + (i12 * i27);
                                float f22 = this.e;
                                imageReceiver2.L0 = (int) ho4.z(1.0f, f22, c + r10, E2 * f22);
                            }
                            f3 = f6;
                            z = true;
                            f4 = f3 * this.u;
                            if (i27 == qd0VarArr4.length - 1 || this.x) {
                                i3 = this.k;
                                paint = this.i;
                                if (i3 != 1 || i3 == 3 || i3 == 5) {
                                    i2 = i28;
                                    z2 = z;
                                    f5 = f4;
                                    canvas2.drawCircle(imageReceiver2.q(), imageReceiver2.r(), bm.M(13.0f), paint);
                                    qd0Var = qd0VarArr4[i27];
                                    if (qd0Var.b == null) {
                                        if (this.k == 5) {
                                            qd0Var.b = new wi5(bm.M(14.0f), bm.M(16.0f));
                                        } else {
                                            qd0Var.b = new wi5(bm.M(17.0f), bm.M(21.0f));
                                        }
                                    }
                                    if (this.k == 5) {
                                        qd0VarArr4[i27].b.d(fp2.p(p0c.v0(null, p0c.Zg, false), (int) (f5 * 76.5f)));
                                    }
                                    qd0Var2 = qd0VarArr4[i27];
                                    groupCallParticipant = qd0Var2.f;
                                    if (groupCallParticipant != null || groupCallParticipant.amplitude <= 0.0f) {
                                        qd0Var2.b.e(view, false);
                                    } else {
                                        qd0Var2.b.e(view, true);
                                        qd0VarArr4[i27].b.c(r4.f.amplitude * 15.0f);
                                    }
                                    if (this.k == 5 && SystemClock.uptimeMillis() - qd0VarArr4[i27].f.lastSpeakTime > 500) {
                                        this.j.run();
                                    }
                                    qd0VarArr4[i27].b.f();
                                    if (this.k == 5) {
                                        qd0VarArr4[i27].b.a(canvas2, imageReceiver2.q(), imageReceiver2.r(), view);
                                        d();
                                    }
                                    b = qd0VarArr4[i27].b.b();
                                } else if (i3 == 4 || i3 == 10) {
                                    i2 = i28;
                                    canvas2.drawCircle(imageReceiver2.q(), imageReceiver2.r(), bm.M(17.0f), paint);
                                    qd0 qd0Var3 = qd0VarArr4[i27];
                                    if (qd0Var3.b == null) {
                                        qd0Var3.b = new wi5(bm.M(17.0f), bm.M(21.0f));
                                    }
                                    if (this.k == 10) {
                                        qd0VarArr4[i27].b.d(fp2.p(p0c.v0(null, p0c.Zg, false), (int) (f4 * 76.5f)));
                                    } else {
                                        qd0VarArr4[i27].b.d(fp2.p(p0c.v0(null, p0c.Yg, false), (int) (f4 * 76.5f)));
                                    }
                                    long currentTimeMillis = System.currentTimeMillis();
                                    qd0 qd0Var4 = qd0VarArr4[i27];
                                    z2 = z;
                                    if (currentTimeMillis - qd0Var4.c > 100) {
                                        qd0Var4.c = currentTimeMillis;
                                        if (this.k == 10) {
                                            TLRPC.GroupCallParticipant groupCallParticipant2 = qd0Var4.f;
                                            if (groupCallParticipant2 == null || groupCallParticipant2.amplitude <= 0.0f) {
                                                qd0Var4.b.e(view, false);
                                            } else {
                                                qd0Var4.b.e(view, true);
                                                qd0VarArr4[i27].b.c(r4.f.amplitude * 15.0f);
                                            }
                                        } else {
                                            long currentTime = ConnectionsManager.getInstance(znc.t0).getCurrentTime();
                                            qd0 qd0Var5 = qd0VarArr4[i27];
                                            f5 = f4;
                                            long j2 = currentTime - qd0Var5.d;
                                            wi5 wi5Var = qd0Var5.b;
                                            if (j2 <= 5) {
                                                wi5Var.e(view, true);
                                                qd0VarArr4[i27].b.c(this.z.nextInt() % 100);
                                            } else {
                                                wi5Var.e(view, false);
                                                qd0VarArr4[i27].b.c(0.0d);
                                            }
                                            qd0VarArr4[i27].b.f();
                                            qd0VarArr4[i27].b.a(canvas2, imageReceiver2.q(), imageReceiver2.r(), view);
                                            b = qd0VarArr4[i27].b.b();
                                        }
                                    }
                                    f5 = f4;
                                    qd0VarArr4[i27].b.f();
                                    qd0VarArr4[i27].b.a(canvas2, imageReceiver2.q(), imageReceiver2.r(), view);
                                    b = qd0VarArr4[i27].b.b();
                                } else {
                                    float b4 = (b() / 2.0f) + this.q;
                                    if (z8) {
                                        canvas2.drawCircle(imageReceiver2.q(), imageReceiver2.r(), b4, paint);
                                    } else {
                                        int alpha = paint2.getAlpha();
                                        if (f4 != 1.0f) {
                                            paint2.setAlpha((int) (alpha * f4));
                                        }
                                        i2 = i28;
                                        canvas2.drawCircle(imageReceiver2.q(), imageReceiver2.r(), b4, paint2);
                                        if (f4 != 1.0f) {
                                            paint2.setAlpha(alpha);
                                        }
                                        z2 = z;
                                        f5 = f4;
                                        b = 1.0f;
                                    }
                                }
                                imageReceiver2.setAlpha(f5);
                                if (b != 1.0f) {
                                    canvas2.save();
                                    canvas2.scale(b, b, imageReceiver2.q(), imageReceiver2.r());
                                    imageReceiver2.g(canvas2);
                                    canvas2.restore();
                                } else {
                                    imageReceiver2.g(canvas2);
                                }
                                this.A = Math.max(this.A, ((imageReceiver2.N0 / 2.0f) * b) + imageReceiver2.q());
                                if (z2) {
                                    canvas2.restore();
                                }
                                i28 = i2 + 1;
                            }
                            i2 = i28;
                            z2 = z;
                            f5 = f4;
                            b = 1.0f;
                            imageReceiver2.setAlpha(f5);
                            if (b != 1.0f) {
                            }
                            this.A = Math.max(this.A, ((imageReceiver2.N0 / 2.0f) * b) + imageReceiver2.q());
                            if (z2) {
                            }
                            i28 = i2 + 1;
                        }
                        z = false;
                        f3 = 1.0f;
                        f4 = f3 * this.u;
                        if (i27 == qd0VarArr4.length - 1) {
                        }
                        i3 = this.k;
                        paint = this.i;
                        if (i3 != 1) {
                        }
                        i2 = i28;
                        z2 = z;
                        f5 = f4;
                        canvas2.drawCircle(imageReceiver2.q(), imageReceiver2.r(), bm.M(13.0f), paint);
                        qd0Var = qd0VarArr4[i27];
                        if (qd0Var.b == null) {
                        }
                        if (this.k == 5) {
                        }
                        qd0Var2 = qd0VarArr4[i27];
                        groupCallParticipant = qd0Var2.f;
                        if (groupCallParticipant != null) {
                        }
                        qd0Var2.b.e(view, false);
                        if (this.k == 5) {
                            this.j.run();
                        }
                        qd0VarArr4[i27].b.f();
                        if (this.k == 5) {
                        }
                        b = qd0VarArr4[i27].b.b();
                        imageReceiver2.setAlpha(f5);
                        if (b != 1.0f) {
                        }
                        this.A = Math.max(this.A, ((imageReceiver2.N0 / 2.0f) * b) + imageReceiver2.q());
                        if (z2) {
                        }
                        i28 = i2 + 1;
                    }
                }
                i2 = i28;
                i28 = i2 + 1;
            }
        }
        if (z8) {
            canvas2.restore();
        }
    }

    public final void h(int i) {
        ad0 ad0Var;
        ad0 ad0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            qd0 qd0Var = this.b[i2];
            if (qd0Var != null && (ad0Var2 = qd0Var.a) != null) {
                ad0Var2.s(i);
            }
            qd0 qd0Var2 = this.c[i2];
            if (qd0Var2 != null && (ad0Var = qd0Var2.a) != null) {
                ad0Var.s(i);
            }
        }
    }

    public final void i(int i) {
        this.n = i;
        View view = this.r;
        if (view != null) {
            view.requestLayout();
        }
    }

    public final void j(int i, int i2, TLObject tLObject) {
        TLRPC.User user;
        TLRPC.Chat chat;
        qd0[] qd0VarArr = this.c;
        qd0 qd0Var = qd0VarArr[i];
        qd0Var.g = 0L;
        qd0Var.f = null;
        if (tLObject == null) {
            qd0Var.e.e0(null);
            d();
            return;
        }
        qd0Var.d = -1L;
        qd0Var.h = tLObject;
        if (tLObject instanceof TLRPC.GroupCallParticipant) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) tLObject;
            qd0Var.f = groupCallParticipant;
            long F1 = fc7.F1(groupCallParticipant.peer);
            if (qi3.D(F1)) {
                user = pk7.u1(i2).Z1(Long.valueOf(F1));
                qd0VarArr[i].a.q(user);
                chat = null;
            } else {
                TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-F1));
                qd0VarArr[i].a.p(M0);
                chat = M0;
                user = null;
            }
            if (this.k != 4) {
                qd0VarArr[i].d = groupCallParticipant.active_date;
            } else if (F1 == znc.h(k5.a(i2).a).e()) {
                qd0VarArr[i].d = 0L;
            } else if (this.m) {
                qd0VarArr[i].d = groupCallParticipant.lastActiveDate;
            } else {
                qd0VarArr[i].d = groupCallParticipant.active_date;
            }
            qd0VarArr[i].g = F1;
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user2 = (TLRPC.User) tLObject;
            if (user2.self && this.a) {
                qd0Var.a.f(1);
                qd0VarArr[i].a.p = 0.6f;
            } else {
                qd0Var.a.f(0);
                ad0 ad0Var = qd0VarArr[i].a;
                ad0Var.p = 1.0f;
                ad0Var.q(user2);
            }
            qd0VarArr[i].g = user2.id;
            user = user2;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            qd0Var.a.f(0);
            ad0 ad0Var2 = qd0VarArr[i].a;
            ad0Var2.p = 1.0f;
            ad0Var2.p(chat);
            qd0VarArr[i].g = -chat.id;
            user = null;
        } else {
            user = null;
            chat = null;
        }
        int b = b();
        if (tLObject instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject;
            qd0VarArr[i].g = storyItem.id;
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                TLRPC.PhotoSize y = uf4.y(document.thumbs, 50, true, null, false);
                qd0VarArr[i].e.X(gu5.c(uf4.y(storyItem.media.document.thumbs, 50, true, y, true), storyItem.media.document), ho4.m(b, b, "_"), gu5.c(y, storyItem.media.document), ho4.m(b, b, "_"), null, 0L, null, storyItem, 0);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = uf4.y(photo.sizes, 50, true, null, false);
                    qd0VarArr[i].e.X(gu5.i(uf4.y(storyItem.media.photo.sizes, 50, true, y2, true), storyItem.media.photo), ho4.m(b, b, "_"), gu5.i(y2, storyItem.media.photo), ho4.m(b, b, "_"), null, 0L, null, storyItem, 0);
                }
            }
        } else if (user == null) {
            qd0 qd0Var2 = qd0VarArr[i];
            qd0Var2.e.S(chat, qd0Var2.a, null);
        } else if (user.self && this.a) {
            qd0 qd0Var3 = qd0VarArr[i];
            qd0Var3.e.e0(qd0Var3.a);
        } else {
            qd0 qd0Var4 = qd0VarArr[i];
            qd0Var4.e.S(user, qd0Var4.a, null);
        }
        qd0VarArr[i].e.o0(b / 2);
        ImageReceiver imageReceiver = qd0VarArr[i].e;
        float f = b;
        imageReceiver.g0(0.0f, 0.0f, f, f);
        d();
    }

    public final void k() {
        for (int i = 0; i < 3; i++) {
            qd0[] qd0VarArr = this.b;
            qd0 qd0Var = qd0VarArr[i];
            qd0[] qd0VarArr2 = this.c;
            qd0VarArr[i] = qd0VarArr2[i];
            qd0VarArr2[i] = qd0Var;
        }
    }
}
