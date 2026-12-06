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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ld0 {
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
    public wdb y;
    public final Random z;
    public final kd0[] b = new kd0[3];
    public final kd0[] c = new kd0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = ul.M(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public ld0(View view, boolean z) {
        n63 n63Var = n63.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            kd0[] kd0VarArr = this.b;
            kd0 kd0Var = new kd0();
            kd0VarArr[i] = kd0Var;
            kd0Var.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.K0 = true;
            imageReceiver.q0(ul.M(12.0f));
            this.b[i].a = new uc0((nvb) null);
            this.b[i].a.s(ul.M(12.0f));
            kd0[] kd0VarArr2 = this.c;
            kd0 kd0Var2 = new kd0();
            kd0VarArr2[i] = kd0Var2;
            kd0Var2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.K0 = true;
            imageReceiver2.q0(ul.M(12.0f));
            this.c[i].a = new uc0((nvb) null);
            this.c[i].a.s(ul.M(12.0f));
        }
        this.m = z;
        this.i.setColor(0);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        kd0[] kd0VarArr;
        kd0[] kd0VarArr2;
        if (!this.d || !z) {
            this.e = 1.0f;
            k();
            return;
        }
        kd0[] kd0VarArr3 = new kd0[3];
        int i = 0;
        boolean z3 = false;
        while (true) {
            kd0VarArr = this.b;
            kd0VarArr2 = this.c;
            if (i >= 3) {
                break;
            }
            kd0VarArr3[i] = kd0VarArr[i];
            kd0 kd0Var = kd0VarArr[i];
            long j = kd0Var.g;
            kd0 kd0Var2 = kd0VarArr2[i];
            if (j != kd0Var2.g) {
                z3 = true;
            } else {
                kd0Var.d = kd0Var2.d;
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
                    kd0VarArr2[i2].i = 0;
                    break;
                }
                if (kd0VarArr[i3].g == kd0VarArr2[i2].g) {
                    kd0VarArr3[i3] = null;
                    if (i2 == i3) {
                        kd0 kd0Var3 = kd0VarArr2[i2];
                        kd0Var3.i = -1;
                        hg5 hg5Var = kd0Var3.b;
                        kd0 kd0Var4 = kd0VarArr[i2];
                        kd0Var3.b = kd0Var4.b;
                        kd0Var4.b = hg5Var;
                    } else {
                        kd0 kd0Var5 = kd0VarArr2[i2];
                        kd0Var5.i = 2;
                        kd0Var5.j = i3;
                    }
                } else {
                    i3++;
                }
            }
        }
        for (int i4 = 0; i4 < 3; i4++) {
            kd0 kd0Var6 = kd0VarArr3[i4];
            if (kd0Var6 != null) {
                kd0Var6.i = 1;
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
            this.f.setInterpolator(n63.f);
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
        return ul.M((i2 == 4 || i2 == 10) ? 32.0f : 24.0f);
    }

    public final float c() {
        int M;
        int i = this.k;
        boolean z = i == 4 || i == 10;
        if (i == 11) {
            M = ul.M(12.0f);
        } else {
            int i2 = this.s;
            M = i2 != 0 ? (int) (i2 * this.t) : ul.M(z ? 24.0f : 20.0f);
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
            this.b[i].e.I();
            this.c[i].e.I();
        }
    }

    public final void f() {
        if (this.B) {
            this.B = false;
            this.d = false;
            for (int i = 0; i < 3; i++) {
                this.b[i].e.K();
                this.c[i].e.K();
            }
            if (this.k == 3) {
                svb.F0().a(0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0660 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0252  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Canvas canvas) {
        int M;
        kd0[] kd0VarArr;
        kd0[] kd0VarArr2;
        Canvas canvas2;
        int i;
        kd0[] kd0VarArr3;
        Paint paint;
        float f;
        float f2;
        kd0[] kd0VarArr4;
        int i2;
        Paint paint2;
        int i3;
        boolean z;
        float f3;
        int i4;
        Paint paint3;
        ImageReceiver imageReceiver;
        kd0 kd0Var;
        kd0 kd0Var2;
        TLRPC.GroupCallParticipant groupCallParticipant;
        float b;
        int i5;
        float f4;
        int i6;
        kd0[] kd0VarArr5;
        int i7;
        float f5;
        boolean z2;
        float f6;
        wdb wdbVar;
        int i8;
        float f7;
        int i9;
        boolean z3 = true;
        this.d = true;
        int i10 = this.k;
        int i11 = 10;
        int i12 = 4;
        boolean z4 = i10 == 4 || i10 == 10;
        int b2 = b();
        if (this.k == 11) {
            M = ul.M(12.0f);
        } else {
            int i13 = this.s;
            if (i13 != 0) {
                M = (int) (i13 * this.t);
            } else {
                M = ul.M(z4 ? 24.0f : 20.0f);
            }
        }
        int i14 = M;
        int i15 = 0;
        while (true) {
            kd0VarArr = this.b;
            if (i15 >= 3) {
                break;
            }
            long j = kd0VarArr[i15].g;
            i15++;
        }
        int i16 = this.k;
        int M2 = (i16 == 0 || i16 == 10 || i16 == 11) ? 0 : ul.M(10.0f);
        int c = this.l ? (this.p - ((int) c())) / 2 : M2;
        boolean z5 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        int i17 = this.k;
        Paint paint4 = this.h;
        if (i17 == 4) {
            paint4.setColor(svb.x0(null, svb.v7, false));
        } else if (i17 != 3) {
            paint4.setColor(svb.x0(null, z5 ? svb.z7 : svb.y7, false));
        }
        int i18 = 0;
        int i19 = 0;
        while (true) {
            kd0VarArr2 = this.c;
            if (i18 >= 3) {
                break;
            }
            kd0[] kd0VarArr6 = kd0VarArr;
            if (kd0VarArr2[i18].g != 0) {
                i19++;
            }
            i18++;
            kd0VarArr = kd0VarArr6;
        }
        kd0[] kd0VarArr7 = kd0VarArr;
        int i20 = this.k;
        boolean z6 = i20 == 0 || i20 == 1 || i20 == 3 || i20 == 4 || i20 == 5 || i20 == 10 || i20 == 11;
        if (z6) {
            float M3 = i20 == 10 ? ul.M(16.0f) : 0.0f;
            if (this.x) {
                M3 += ul.M(20.0f);
            }
            float f8 = -M3;
            float f9 = this.p + M3;
            float f10 = this.o + M3;
            paint = paint4;
            kd0VarArr3 = kd0VarArr2;
            i = 2;
            f = 0.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(f8, f8, f9, f10, yt7.d4, 31);
        } else {
            canvas2 = canvas;
            i = 2;
            kd0VarArr3 = kd0VarArr2;
            paint = paint4;
            f = 0.0f;
        }
        this.A = f;
        boolean z7 = this.x;
        View view = this.r;
        float f11 = 1.0f;
        if (z7) {
            int i21 = i;
            while (i21 >= 0) {
                int i22 = 0;
                while (i22 < i) {
                    if (i22 == 0) {
                        if (this.e != f11) {
                            kd0VarArr5 = kd0VarArr3;
                        }
                        i7 = i21;
                        i22++;
                        i21 = i7;
                        f11 = 1.0f;
                        z3 = true;
                        i11 = 10;
                        i = 2;
                        i12 = 4;
                    } else {
                        kd0VarArr5 = kd0VarArr7;
                    }
                    if (i22 != z3 || this.e == f11 || kd0VarArr5[i21].i == z3) {
                        ImageReceiver imageReceiver2 = kd0VarArr5[i21].e;
                        if (imageReceiver2.D()) {
                            if (i22 == 0) {
                                if (this.l) {
                                    f5 = f11;
                                    i9 = er8.E(z4 ? 8.0f : 4.0f, this.p - (i19 * i14), i);
                                } else {
                                    f5 = f11;
                                    i9 = M2;
                                }
                                imageReceiver2.L0 = (i14 * i21) + i9;
                            } else {
                                f5 = f11;
                                imageReceiver2.L0 = (i14 * i21) + c;
                            }
                            int i23 = this.k;
                            if (i23 == 0 || i23 == i11 || i23 == 11) {
                                imageReceiver2.M0 = (this.o - b2) / 2.0f;
                            } else {
                                imageReceiver2.M0 = ul.M(i23 == i12 ? 8.0f : 6.0f);
                            }
                            if (this.e != f5) {
                                int i24 = kd0VarArr5[i21].i;
                                if (i24 == z3) {
                                    canvas2.save();
                                    float f12 = f5 - this.e;
                                    canvas2.scale(f12, f12, imageReceiver2.r(), imageReceiver2.s());
                                    f7 = f5 - this.e;
                                } else if (i24 == 0) {
                                    canvas2.save();
                                    float f13 = this.e;
                                    canvas2.scale(f13, f13, imageReceiver2.r(), imageReceiver2.s());
                                    f7 = this.e;
                                } else if (i24 == i) {
                                    if (this.l) {
                                        i8 = er8.E(z4 ? 8.0f : 4.0f, this.p - (i19 * i14), i);
                                    } else {
                                        i8 = M2;
                                    }
                                    int i25 = (i14 * i21) + i8;
                                    int i26 = (kd0VarArr5[i21].j * i14) + c;
                                    float f14 = this.e;
                                    imageReceiver2.L0 = (int) xg4.A(f5, f14, i26, i25 * f14);
                                } else if (i24 == -1 && this.l) {
                                    int E = er8.E(z4 ? 8.0f : 4.0f, this.p - (i19 * i14), i) + (i14 * i21);
                                    float f15 = this.e;
                                    imageReceiver2.L0 = (int) xg4.A(1.0f, f15, c + r5, E * f15);
                                }
                                f6 = f7;
                                z2 = z3;
                                float f16 = f6 * this.u;
                                float b3 = (b() / 2.0f) + ul.M(4.0f);
                                wdbVar = this.y;
                                if (wdbVar != null) {
                                    wdbVar = new wdb();
                                    int i27 = svb.Ih;
                                    wdbVar.n = i27;
                                    int i28 = svb.Kh;
                                    wdbVar.o = i28;
                                    wdbVar.a = z3;
                                    i7 = i21;
                                    wdbVar.d(svb.x0(null, i27, false), svb.x0(null, i28, false), 0, 0);
                                    this.y = wdbVar;
                                } else {
                                    i7 = i21;
                                }
                                wdbVar.b(0.0f, 0.0f, view.getMeasuredHeight(), ul.M(40.0f));
                                this.y.c.setAlpha((int) (f16 * 255.0f));
                                canvas2.drawCircle(imageReceiver2.r(), imageReceiver2.s(), b3, this.y.c);
                                if (!z2) {
                                    canvas2.restore();
                                }
                                i22++;
                                i21 = i7;
                                f11 = 1.0f;
                                z3 = true;
                                i11 = 10;
                                i = 2;
                                i12 = 4;
                            }
                            z2 = false;
                            f6 = 1.0f;
                            float f162 = f6 * this.u;
                            float b32 = (b() / 2.0f) + ul.M(4.0f);
                            wdbVar = this.y;
                            if (wdbVar != null) {
                            }
                            wdbVar.b(0.0f, 0.0f, view.getMeasuredHeight(), ul.M(40.0f));
                            this.y.c.setAlpha((int) (f162 * 255.0f));
                            canvas2.drawCircle(imageReceiver2.r(), imageReceiver2.s(), b32, this.y.c);
                            if (!z2) {
                            }
                            i22++;
                            i21 = i7;
                            f11 = 1.0f;
                            z3 = true;
                            i11 = 10;
                            i = 2;
                            i12 = 4;
                        }
                    }
                    i7 = i21;
                    i22++;
                    i21 = i7;
                    f11 = 1.0f;
                    z3 = true;
                    i11 = 10;
                    i = 2;
                    i12 = 4;
                }
                i21--;
                f11 = 1.0f;
                z3 = true;
                i11 = 10;
                i = 2;
                i12 = 4;
            }
        }
        int i29 = 2;
        while (i29 >= 0) {
            int i30 = 0;
            while (i30 < 2) {
                if (i30 == 0) {
                    f2 = 1.0f;
                    if (this.e != 1.0f) {
                        kd0VarArr4 = kd0VarArr3;
                    }
                    i2 = i29;
                    paint2 = paint;
                    i3 = i30;
                    i30 = i3 + 1;
                    paint = paint2;
                    i29 = i2;
                } else {
                    f2 = 1.0f;
                    kd0VarArr4 = kd0VarArr7;
                }
                if (i30 != 1 || this.e == f2 || kd0VarArr4[i29].i == 1) {
                    ImageReceiver imageReceiver3 = kd0VarArr4[i29].e;
                    if (imageReceiver3.D()) {
                        if (i30 == 0) {
                            if (this.l) {
                                i6 = er8.E(z4 ? 8.0f : 4.0f, this.p - (i19 * i14), 2);
                            } else {
                                i6 = M2;
                            }
                            imageReceiver3.L0 = (i14 * i29) + i6;
                        } else {
                            imageReceiver3.L0 = (i14 * i29) + c;
                        }
                        int i31 = this.k;
                        if (i31 == 0 || i31 == 10 || i31 == 11) {
                            imageReceiver3.M0 = (this.o - b2) / 2.0f;
                        } else {
                            imageReceiver3.M0 = ul.M(i31 == 4 ? 8.0f : 6.0f);
                        }
                        if (this.e != 1.0f) {
                            int i32 = kd0VarArr4[i29].i;
                            if (i32 == 1) {
                                canvas2.save();
                                float f17 = 1.0f - this.e;
                                canvas2.scale(f17, f17, imageReceiver3.r(), imageReceiver3.s());
                                f4 = 1.0f - this.e;
                            } else if (i32 == 0) {
                                canvas2.save();
                                float f18 = this.e;
                                canvas2.scale(f18, f18, imageReceiver3.r(), imageReceiver3.s());
                                f4 = this.e;
                            } else if (i32 == 2) {
                                if (this.l) {
                                    i5 = er8.E(z4 ? 8.0f : 4.0f, this.p - (i19 * i14), 2);
                                } else {
                                    i5 = M2;
                                }
                                int i33 = (i14 * i29) + i5;
                                int i34 = (kd0VarArr4[i29].j * i14) + c;
                                float f19 = this.e;
                                imageReceiver3.L0 = (int) xg4.A(1.0f, f19, i34, i33 * f19);
                            } else if (i32 == -1 && this.l) {
                                int E2 = er8.E(z4 ? 8.0f : 4.0f, this.p - (i19 * i14), 2) + (i14 * i29);
                                float f20 = this.e;
                                imageReceiver3.L0 = (int) xg4.A(1.0f, f20, c + r10, E2 * f20);
                            }
                            f3 = f4;
                            z = true;
                            float f21 = f3 * this.u;
                            if (i29 == kd0VarArr4.length - 1 || this.x) {
                                i4 = this.k;
                                paint3 = this.i;
                                if (i4 != 1 || i4 == 3 || i4 == 5) {
                                    kd0[] kd0VarArr8 = kd0VarArr4;
                                    i2 = i29;
                                    imageReceiver = imageReceiver3;
                                    paint2 = paint;
                                    i3 = i30;
                                    canvas2.drawCircle(imageReceiver.r(), imageReceiver.s(), ul.M(13.0f), paint3);
                                    kd0Var = kd0VarArr8[i2];
                                    if (kd0Var.b == null) {
                                        if (this.k == 5) {
                                            kd0Var.b = new hg5(ul.M(14.0f), ul.M(16.0f));
                                        } else {
                                            kd0Var.b = new hg5(ul.M(17.0f), ul.M(21.0f));
                                        }
                                    }
                                    if (this.k == 5) {
                                        kd0VarArr8[i2].b.d(qo2.o(svb.x0(null, svb.fh, false), (int) (f21 * 76.5f)));
                                    }
                                    kd0Var2 = kd0VarArr8[i2];
                                    groupCallParticipant = kd0Var2.f;
                                    if (groupCallParticipant != null || groupCallParticipant.amplitude <= 0.0f) {
                                        kd0Var2.b.e(view, false);
                                    } else {
                                        kd0Var2.b.e(view, true);
                                        kd0VarArr8[i2].b.c(r2.f.amplitude * 15.0f);
                                    }
                                    if (this.k == 5 && SystemClock.uptimeMillis() - kd0VarArr8[i2].f.lastSpeakTime > 500) {
                                        this.j.run();
                                    }
                                    kd0VarArr8[i2].b.f();
                                    if (this.k == 5) {
                                        kd0VarArr8[i2].b.a(canvas2, imageReceiver.r(), imageReceiver.s(), view);
                                        d();
                                    }
                                    b = kd0VarArr8[i2].b.b();
                                } else if (i4 == 4 || i4 == 10) {
                                    paint2 = paint;
                                    i3 = i30;
                                    canvas2.drawCircle(imageReceiver3.r(), imageReceiver3.s(), ul.M(17.0f), paint3);
                                    kd0 kd0Var3 = kd0VarArr4[i29];
                                    if (kd0Var3.b == null) {
                                        kd0Var3.b = new hg5(ul.M(17.0f), ul.M(21.0f));
                                    }
                                    if (this.k == 10) {
                                        kd0VarArr4[i29].b.d(qo2.o(svb.x0(null, svb.fh, false), (int) (f21 * 76.5f)));
                                    } else {
                                        kd0VarArr4[i29].b.d(qo2.o(svb.x0(null, svb.eh, false), (int) (f21 * 76.5f)));
                                    }
                                    long currentTimeMillis = System.currentTimeMillis();
                                    kd0 kd0Var4 = kd0VarArr4[i29];
                                    kd0[] kd0VarArr9 = kd0VarArr4;
                                    i2 = i29;
                                    if (currentTimeMillis - kd0Var4.c > 100) {
                                        kd0Var4.c = currentTimeMillis;
                                        if (this.k == 10) {
                                            TLRPC.GroupCallParticipant groupCallParticipant2 = kd0Var4.f;
                                            if (groupCallParticipant2 == null || groupCallParticipant2.amplitude <= 0.0f) {
                                                kd0Var4.b.e(view, false);
                                            } else {
                                                kd0Var4.b.e(view, true);
                                                kd0VarArr9[i2].b.c(r2.f.amplitude * 15.0f);
                                            }
                                        } else {
                                            long currentTime = ConnectionsManager.getInstance(uic.t0).getCurrentTime();
                                            kd0 kd0Var5 = kd0VarArr9[i2];
                                            imageReceiver = imageReceiver3;
                                            long j2 = currentTime - kd0Var5.d;
                                            hg5 hg5Var = kd0Var5.b;
                                            if (j2 <= 5) {
                                                hg5Var.e(view, true);
                                                kd0VarArr9[i2].b.c(this.z.nextInt() % 100);
                                            } else {
                                                hg5Var.e(view, false);
                                                kd0VarArr9[i2].b.c(0.0d);
                                            }
                                            kd0VarArr9[i2].b.f();
                                            kd0VarArr9[i2].b.a(canvas2, imageReceiver.r(), imageReceiver.s(), view);
                                            b = kd0VarArr9[i2].b.b();
                                        }
                                    }
                                    imageReceiver = imageReceiver3;
                                    kd0VarArr9[i2].b.f();
                                    kd0VarArr9[i2].b.a(canvas2, imageReceiver.r(), imageReceiver.s(), view);
                                    b = kd0VarArr9[i2].b.b();
                                } else {
                                    float b4 = (b() / 2.0f) + this.q;
                                    if (z6) {
                                        canvas2.drawCircle(imageReceiver3.r(), imageReceiver3.s(), b4, paint3);
                                    } else {
                                        int alpha = paint.getAlpha();
                                        if (f21 != 1.0f) {
                                            paint2 = paint;
                                            paint2.setAlpha((int) (alpha * f21));
                                        } else {
                                            paint2 = paint;
                                        }
                                        i3 = i30;
                                        canvas2.drawCircle(imageReceiver3.r(), imageReceiver3.s(), b4, paint2);
                                        if (f21 != 1.0f) {
                                            paint2.setAlpha(alpha);
                                        }
                                        i2 = i29;
                                        imageReceiver = imageReceiver3;
                                        b = 1.0f;
                                    }
                                }
                                imageReceiver.setAlpha(f21);
                                if (b != 1.0f) {
                                    canvas2.save();
                                    canvas2.scale(b, b, imageReceiver.r(), imageReceiver.s());
                                    imageReceiver.h(canvas2, null);
                                    canvas2.restore();
                                } else {
                                    imageReceiver.h(canvas2, null);
                                }
                                this.A = Math.max(this.A, ((imageReceiver.N0 / 2.0f) * b) + imageReceiver.r());
                                if (z) {
                                    canvas2.restore();
                                }
                                i30 = i3 + 1;
                                paint = paint2;
                                i29 = i2;
                            }
                            paint2 = paint;
                            i3 = i30;
                            i2 = i29;
                            imageReceiver = imageReceiver3;
                            b = 1.0f;
                            imageReceiver.setAlpha(f21);
                            if (b != 1.0f) {
                            }
                            this.A = Math.max(this.A, ((imageReceiver.N0 / 2.0f) * b) + imageReceiver.r());
                            if (z) {
                            }
                            i30 = i3 + 1;
                            paint = paint2;
                            i29 = i2;
                        }
                        z = false;
                        f3 = 1.0f;
                        float f212 = f3 * this.u;
                        if (i29 == kd0VarArr4.length - 1) {
                        }
                        i4 = this.k;
                        paint3 = this.i;
                        if (i4 != 1) {
                        }
                        kd0[] kd0VarArr82 = kd0VarArr4;
                        i2 = i29;
                        imageReceiver = imageReceiver3;
                        paint2 = paint;
                        i3 = i30;
                        canvas2.drawCircle(imageReceiver.r(), imageReceiver.s(), ul.M(13.0f), paint3);
                        kd0Var = kd0VarArr82[i2];
                        if (kd0Var.b == null) {
                        }
                        if (this.k == 5) {
                        }
                        kd0Var2 = kd0VarArr82[i2];
                        groupCallParticipant = kd0Var2.f;
                        if (groupCallParticipant != null) {
                        }
                        kd0Var2.b.e(view, false);
                        if (this.k == 5) {
                            this.j.run();
                        }
                        kd0VarArr82[i2].b.f();
                        if (this.k == 5) {
                        }
                        b = kd0VarArr82[i2].b.b();
                        imageReceiver.setAlpha(f212);
                        if (b != 1.0f) {
                        }
                        this.A = Math.max(this.A, ((imageReceiver.N0 / 2.0f) * b) + imageReceiver.r());
                        if (z) {
                        }
                        i30 = i3 + 1;
                        paint = paint2;
                        i29 = i2;
                    }
                }
                i2 = i29;
                paint2 = paint;
                i3 = i30;
                i30 = i3 + 1;
                paint = paint2;
                i29 = i2;
            }
            i29--;
        }
        if (z6) {
            canvas2.restore();
        }
    }

    public final void h(int i) {
        uc0 uc0Var;
        uc0 uc0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            kd0 kd0Var = this.b[i2];
            if (kd0Var != null && (uc0Var2 = kd0Var.a) != null) {
                uc0Var2.s(i);
            }
            kd0 kd0Var2 = this.c[i2];
            if (kd0Var2 != null && (uc0Var = kd0Var2.a) != null) {
                uc0Var.s(i);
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
        kd0[] kd0VarArr = this.c;
        kd0 kd0Var = kd0VarArr[i];
        kd0Var.g = 0L;
        kd0Var.f = null;
        if (tLObject == null) {
            kd0Var.e.g0(null);
            d();
            return;
        }
        kd0Var.d = -1L;
        kd0Var.h = tLObject;
        if (tLObject instanceof TLRPC.GroupCallParticipant) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) tLObject;
            kd0Var.f = groupCallParticipant;
            long C1 = k97.C1(groupCallParticipant.peer);
            if (ai3.D(C1)) {
                user = qh7.s1(i2).X1(Long.valueOf(C1));
                kd0VarArr[i].a.q(user);
                chat = null;
            } else {
                TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-C1));
                kd0VarArr[i].a.p(M0);
                chat = M0;
                user = null;
            }
            if (this.k != 4) {
                kd0VarArr[i].d = groupCallParticipant.active_date;
            } else if (C1 == uic.h(k5.a(i2).a).e()) {
                kd0VarArr[i].d = 0L;
            } else if (this.m) {
                kd0VarArr[i].d = groupCallParticipant.lastActiveDate;
            } else {
                kd0VarArr[i].d = groupCallParticipant.active_date;
            }
            kd0VarArr[i].g = C1;
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user2 = (TLRPC.User) tLObject;
            if (user2.self && this.a) {
                kd0Var.a.f(1);
                kd0VarArr[i].a.p = 0.6f;
            } else {
                kd0Var.a.f(0);
                uc0 uc0Var = kd0VarArr[i].a;
                uc0Var.p = 1.0f;
                uc0Var.q(user2);
            }
            kd0VarArr[i].g = user2.id;
            user = user2;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            kd0Var.a.f(0);
            uc0 uc0Var2 = kd0VarArr[i].a;
            uc0Var2.p = 1.0f;
            uc0Var2.p(chat);
            kd0VarArr[i].g = -chat.id;
            user = null;
        } else {
            user = null;
            chat = null;
        }
        int b = b();
        if (tLObject instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject;
            kd0VarArr[i].g = storyItem.id;
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                TLRPC.PhotoSize x = df4.x(document.thumbs, 50, true, null, false);
                kd0VarArr[i].e.Z(sr5.c(df4.x(storyItem.media.document.thumbs, 50, true, x, true), storyItem.media.document), xg4.m(b, b, "_"), sr5.c(x, storyItem.media.document), xg4.m(b, b, "_"), null, 0L, null, storyItem, 0);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = df4.x(photo.sizes, 50, true, null, false);
                    kd0VarArr[i].e.Z(sr5.i(df4.x(storyItem.media.photo.sizes, 50, true, x2, true), storyItem.media.photo), xg4.m(b, b, "_"), sr5.i(x2, storyItem.media.photo), xg4.m(b, b, "_"), null, 0L, null, storyItem, 0);
                }
            }
        } else if (user == null) {
            kd0 kd0Var2 = kd0VarArr[i];
            kd0Var2.e.U(chat, kd0Var2.a, null);
        } else if (user.self && this.a) {
            kd0 kd0Var3 = kd0VarArr[i];
            kd0Var3.e.g0(kd0Var3.a);
        } else {
            kd0 kd0Var4 = kd0VarArr[i];
            kd0Var4.e.U(user, kd0Var4.a, null);
        }
        kd0VarArr[i].e.q0(b / 2);
        ImageReceiver imageReceiver = kd0VarArr[i].e;
        float f = b;
        imageReceiver.i0(0.0f, 0.0f, f, f);
        d();
    }

    public final void k() {
        for (int i = 0; i < 3; i++) {
            kd0[] kd0VarArr = this.b;
            kd0 kd0Var = kd0VarArr[i];
            kd0[] kd0VarArr2 = this.c;
            kd0VarArr[i] = kd0VarArr2[i];
            kd0VarArr2[i] = kd0Var;
        }
    }
}
