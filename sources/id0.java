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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class id0 {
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
    public a9b y;
    public final Random z;
    public final hd0[] b = new hd0[3];
    public final hd0[] c = new hd0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = hm.L(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public id0(View view, boolean z) {
        r53 r53Var = r53.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            hd0[] hd0VarArr = this.b;
            hd0 hd0Var = new hd0();
            hd0VarArr[i] = hd0Var;
            hd0Var.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.K0 = true;
            imageReceiver.q0(hm.L(12.0f));
            this.b[i].a = new rc0((wqb) null);
            this.b[i].a.s(hm.L(12.0f));
            hd0[] hd0VarArr2 = this.c;
            hd0 hd0Var2 = new hd0();
            hd0VarArr2[i] = hd0Var2;
            hd0Var2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.K0 = true;
            imageReceiver2.q0(hm.L(12.0f));
            this.c[i].a = new rc0((wqb) null);
            this.c[i].a.s(hm.L(12.0f));
        }
        this.m = z;
        this.i.setColor(0);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        hd0[] hd0VarArr;
        hd0[] hd0VarArr2;
        if (!this.d || !z) {
            this.e = 1.0f;
            k();
            return;
        }
        hd0[] hd0VarArr3 = new hd0[3];
        int i = 0;
        boolean z3 = false;
        while (true) {
            hd0VarArr = this.b;
            hd0VarArr2 = this.c;
            if (i >= 3) {
                break;
            }
            hd0VarArr3[i] = hd0VarArr[i];
            hd0 hd0Var = hd0VarArr[i];
            long j = hd0Var.g;
            hd0 hd0Var2 = hd0VarArr2[i];
            if (j != hd0Var2.g) {
                z3 = true;
            } else {
                hd0Var.d = hd0Var2.d;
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
                    hd0VarArr2[i2].i = 0;
                    break;
                }
                if (hd0VarArr[i3].g == hd0VarArr2[i2].g) {
                    hd0VarArr3[i3] = null;
                    if (i2 == i3) {
                        hd0 hd0Var3 = hd0VarArr2[i2];
                        hd0Var3.i = -1;
                        sd5 sd5Var = hd0Var3.b;
                        hd0 hd0Var4 = hd0VarArr[i2];
                        hd0Var3.b = hd0Var4.b;
                        hd0Var4.b = sd5Var;
                    } else {
                        hd0 hd0Var5 = hd0VarArr2[i2];
                        hd0Var5.i = 2;
                        hd0Var5.j = i3;
                    }
                } else {
                    i3++;
                }
            }
        }
        for (int i4 = 0; i4 < 3; i4++) {
            hd0 hd0Var6 = hd0VarArr3[i4];
            if (hd0Var6 != null) {
                hd0Var6.i = 1;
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
            this.f.setInterpolator(r53.f);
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
        return hm.L((i2 == 4 || i2 == 10) ? 32.0f : 24.0f);
    }

    public final float c() {
        int L;
        int i = this.k;
        boolean z = i == 4 || i == 10;
        if (i == 11) {
            L = hm.L(12.0f);
        } else {
            int i2 = this.s;
            L = i2 != 0 ? (int) (i2 * this.t) : hm.L(z ? 24.0f : 20.0f);
        }
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (this.b[i4].g != 0) {
                i3++;
            }
        }
        return (Math.max(0, i3 - 1) * L) + (i3 > 0 ? b() : 0);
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
                brb.E0().a(0.0f);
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
        int L;
        hd0[] hd0VarArr;
        hd0[] hd0VarArr2;
        Canvas canvas2;
        int i;
        hd0[] hd0VarArr3;
        Paint paint;
        float f;
        float f2;
        hd0[] hd0VarArr4;
        int i2;
        Paint paint2;
        int i3;
        boolean z;
        float f3;
        int i4;
        Paint paint3;
        ImageReceiver imageReceiver;
        hd0 hd0Var;
        hd0 hd0Var2;
        TLRPC.GroupCallParticipant groupCallParticipant;
        float b;
        int i5;
        float f4;
        int i6;
        hd0[] hd0VarArr5;
        int i7;
        float f5;
        boolean z2;
        float f6;
        a9b a9bVar;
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
            L = hm.L(12.0f);
        } else {
            int i13 = this.s;
            if (i13 != 0) {
                L = (int) (i13 * this.t);
            } else {
                L = hm.L(z4 ? 24.0f : 20.0f);
            }
        }
        int i14 = L;
        int i15 = 0;
        while (true) {
            hd0VarArr = this.b;
            if (i15 >= 3) {
                break;
            }
            long j = hd0VarArr[i15].g;
            i15++;
        }
        int i16 = this.k;
        int L2 = (i16 == 0 || i16 == 10 || i16 == 11) ? 0 : hm.L(10.0f);
        int c = this.l ? (this.p - ((int) c())) / 2 : L2;
        boolean z5 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        int i17 = this.k;
        Paint paint4 = this.h;
        if (i17 == 4) {
            paint4.setColor(brb.w0(null, brb.v7, false));
        } else if (i17 != 3) {
            paint4.setColor(brb.w0(null, z5 ? brb.z7 : brb.y7, false));
        }
        int i18 = 0;
        int i19 = 0;
        while (true) {
            hd0VarArr2 = this.c;
            if (i18 >= 3) {
                break;
            }
            hd0[] hd0VarArr6 = hd0VarArr;
            if (hd0VarArr2[i18].g != 0) {
                i19++;
            }
            i18++;
            hd0VarArr = hd0VarArr6;
        }
        hd0[] hd0VarArr7 = hd0VarArr;
        int i20 = this.k;
        boolean z6 = i20 == 0 || i20 == 1 || i20 == 3 || i20 == 4 || i20 == 5 || i20 == 10 || i20 == 11;
        if (z6) {
            float L3 = i20 == 10 ? hm.L(16.0f) : 0.0f;
            if (this.x) {
                L3 += hm.L(20.0f);
            }
            float f8 = -L3;
            float f9 = this.p + L3;
            float f10 = this.o + L3;
            paint = paint4;
            hd0VarArr3 = hd0VarArr2;
            i = 2;
            f = 0.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(f8, f8, f9, f10, op7.d4, 31);
        } else {
            canvas2 = canvas;
            i = 2;
            hd0VarArr3 = hd0VarArr2;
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
                            hd0VarArr5 = hd0VarArr3;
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
                        hd0VarArr5 = hd0VarArr7;
                    }
                    if (i22 != z3 || this.e == f11 || hd0VarArr5[i21].i == z3) {
                        ImageReceiver imageReceiver2 = hd0VarArr5[i21].e;
                        if (imageReceiver2.D()) {
                            if (i22 == 0) {
                                if (this.l) {
                                    f5 = f11;
                                    i9 = um8.D(z4 ? 8.0f : 4.0f, this.p - (i19 * i14), i);
                                } else {
                                    f5 = f11;
                                    i9 = L2;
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
                                imageReceiver2.M0 = hm.L(i23 == i12 ? 8.0f : 6.0f);
                            }
                            if (this.e != f5) {
                                int i24 = hd0VarArr5[i21].i;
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
                                        i8 = um8.D(z4 ? 8.0f : 4.0f, this.p - (i19 * i14), i);
                                    } else {
                                        i8 = L2;
                                    }
                                    int i25 = (i14 * i21) + i8;
                                    int i26 = (hd0VarArr5[i21].j * i14) + c;
                                    float f14 = this.e;
                                    imageReceiver2.L0 = (int) te4.A(f5, f14, i26, i25 * f14);
                                } else if (i24 == -1 && this.l) {
                                    int D = um8.D(z4 ? 8.0f : 4.0f, this.p - (i19 * i14), i) + (i14 * i21);
                                    float f15 = this.e;
                                    imageReceiver2.L0 = (int) te4.A(1.0f, f15, c + r5, D * f15);
                                }
                                f6 = f7;
                                z2 = z3;
                                float f16 = f6 * this.u;
                                float b3 = (b() / 2.0f) + hm.L(4.0f);
                                a9bVar = this.y;
                                if (a9bVar != null) {
                                    a9bVar = new a9b();
                                    int i27 = brb.Kh;
                                    a9bVar.n = i27;
                                    int i28 = brb.Mh;
                                    a9bVar.o = i28;
                                    a9bVar.a = z3;
                                    i7 = i21;
                                    a9bVar.d(brb.w0(null, i27, false), brb.w0(null, i28, false), 0, 0);
                                    this.y = a9bVar;
                                } else {
                                    i7 = i21;
                                }
                                a9bVar.b(0.0f, 0.0f, view.getMeasuredHeight(), hm.L(40.0f));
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
                            float b32 = (b() / 2.0f) + hm.L(4.0f);
                            a9bVar = this.y;
                            if (a9bVar != null) {
                            }
                            a9bVar.b(0.0f, 0.0f, view.getMeasuredHeight(), hm.L(40.0f));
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
                        hd0VarArr4 = hd0VarArr3;
                    }
                    i2 = i29;
                    paint2 = paint;
                    i3 = i30;
                    i30 = i3 + 1;
                    paint = paint2;
                    i29 = i2;
                } else {
                    f2 = 1.0f;
                    hd0VarArr4 = hd0VarArr7;
                }
                if (i30 != 1 || this.e == f2 || hd0VarArr4[i29].i == 1) {
                    ImageReceiver imageReceiver3 = hd0VarArr4[i29].e;
                    if (imageReceiver3.D()) {
                        if (i30 == 0) {
                            if (this.l) {
                                i6 = um8.D(z4 ? 8.0f : 4.0f, this.p - (i19 * i14), 2);
                            } else {
                                i6 = L2;
                            }
                            imageReceiver3.L0 = (i14 * i29) + i6;
                        } else {
                            imageReceiver3.L0 = (i14 * i29) + c;
                        }
                        int i31 = this.k;
                        if (i31 == 0 || i31 == 10 || i31 == 11) {
                            imageReceiver3.M0 = (this.o - b2) / 2.0f;
                        } else {
                            imageReceiver3.M0 = hm.L(i31 == 4 ? 8.0f : 6.0f);
                        }
                        if (this.e != 1.0f) {
                            int i32 = hd0VarArr4[i29].i;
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
                                    i5 = um8.D(z4 ? 8.0f : 4.0f, this.p - (i19 * i14), 2);
                                } else {
                                    i5 = L2;
                                }
                                int i33 = (i14 * i29) + i5;
                                int i34 = (hd0VarArr4[i29].j * i14) + c;
                                float f19 = this.e;
                                imageReceiver3.L0 = (int) te4.A(1.0f, f19, i34, i33 * f19);
                            } else if (i32 == -1 && this.l) {
                                int D2 = um8.D(z4 ? 8.0f : 4.0f, this.p - (i19 * i14), 2) + (i14 * i29);
                                float f20 = this.e;
                                imageReceiver3.L0 = (int) te4.A(1.0f, f20, c + r10, D2 * f20);
                            }
                            f3 = f4;
                            z = true;
                            float f21 = f3 * this.u;
                            if (i29 == hd0VarArr4.length - 1 || this.x) {
                                i4 = this.k;
                                paint3 = this.i;
                                if (i4 != 1 || i4 == 3 || i4 == 5) {
                                    hd0[] hd0VarArr8 = hd0VarArr4;
                                    i2 = i29;
                                    imageReceiver = imageReceiver3;
                                    paint2 = paint;
                                    i3 = i30;
                                    canvas2.drawCircle(imageReceiver.r(), imageReceiver.s(), hm.L(13.0f), paint3);
                                    hd0Var = hd0VarArr8[i2];
                                    if (hd0Var.b == null) {
                                        if (this.k == 5) {
                                            hd0Var.b = new sd5(hm.L(14.0f), hm.L(16.0f));
                                        } else {
                                            hd0Var.b = new sd5(hm.L(17.0f), hm.L(21.0f));
                                        }
                                    }
                                    if (this.k == 5) {
                                        hd0VarArr8[i2].b.d(co2.p(brb.w0(null, brb.hh, false), (int) (f21 * 76.5f)));
                                    }
                                    hd0Var2 = hd0VarArr8[i2];
                                    groupCallParticipant = hd0Var2.f;
                                    if (groupCallParticipant != null || groupCallParticipant.amplitude <= 0.0f) {
                                        hd0Var2.b.e(view, false);
                                    } else {
                                        hd0Var2.b.e(view, true);
                                        hd0VarArr8[i2].b.c(r2.f.amplitude * 15.0f);
                                    }
                                    if (this.k == 5 && SystemClock.uptimeMillis() - hd0VarArr8[i2].f.lastSpeakTime > 500) {
                                        this.j.run();
                                    }
                                    hd0VarArr8[i2].b.f();
                                    if (this.k == 5) {
                                        hd0VarArr8[i2].b.a(canvas2, imageReceiver.r(), imageReceiver.s(), view);
                                        d();
                                    }
                                    b = hd0VarArr8[i2].b.b();
                                } else if (i4 == 4 || i4 == 10) {
                                    paint2 = paint;
                                    i3 = i30;
                                    canvas2.drawCircle(imageReceiver3.r(), imageReceiver3.s(), hm.L(17.0f), paint3);
                                    hd0 hd0Var3 = hd0VarArr4[i29];
                                    if (hd0Var3.b == null) {
                                        hd0Var3.b = new sd5(hm.L(17.0f), hm.L(21.0f));
                                    }
                                    if (this.k == 10) {
                                        hd0VarArr4[i29].b.d(co2.p(brb.w0(null, brb.hh, false), (int) (f21 * 76.5f)));
                                    } else {
                                        hd0VarArr4[i29].b.d(co2.p(brb.w0(null, brb.gh, false), (int) (f21 * 76.5f)));
                                    }
                                    long currentTimeMillis = System.currentTimeMillis();
                                    hd0 hd0Var4 = hd0VarArr4[i29];
                                    hd0[] hd0VarArr9 = hd0VarArr4;
                                    i2 = i29;
                                    if (currentTimeMillis - hd0Var4.c > 100) {
                                        hd0Var4.c = currentTimeMillis;
                                        if (this.k == 10) {
                                            TLRPC.GroupCallParticipant groupCallParticipant2 = hd0Var4.f;
                                            if (groupCallParticipant2 == null || groupCallParticipant2.amplitude <= 0.0f) {
                                                hd0Var4.b.e(view, false);
                                            } else {
                                                hd0Var4.b.e(view, true);
                                                hd0VarArr9[i2].b.c(r2.f.amplitude * 15.0f);
                                            }
                                        } else {
                                            long currentTime = ConnectionsManager.getInstance(aec.t0).getCurrentTime();
                                            hd0 hd0Var5 = hd0VarArr9[i2];
                                            imageReceiver = imageReceiver3;
                                            long j2 = currentTime - hd0Var5.d;
                                            sd5 sd5Var = hd0Var5.b;
                                            if (j2 <= 5) {
                                                sd5Var.e(view, true);
                                                hd0VarArr9[i2].b.c(this.z.nextInt() % 100);
                                            } else {
                                                sd5Var.e(view, false);
                                                hd0VarArr9[i2].b.c(0.0d);
                                            }
                                            hd0VarArr9[i2].b.f();
                                            hd0VarArr9[i2].b.a(canvas2, imageReceiver.r(), imageReceiver.s(), view);
                                            b = hd0VarArr9[i2].b.b();
                                        }
                                    }
                                    imageReceiver = imageReceiver3;
                                    hd0VarArr9[i2].b.f();
                                    hd0VarArr9[i2].b.a(canvas2, imageReceiver.r(), imageReceiver.s(), view);
                                    b = hd0VarArr9[i2].b.b();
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
                        if (i29 == hd0VarArr4.length - 1) {
                        }
                        i4 = this.k;
                        paint3 = this.i;
                        if (i4 != 1) {
                        }
                        hd0[] hd0VarArr82 = hd0VarArr4;
                        i2 = i29;
                        imageReceiver = imageReceiver3;
                        paint2 = paint;
                        i3 = i30;
                        canvas2.drawCircle(imageReceiver.r(), imageReceiver.s(), hm.L(13.0f), paint3);
                        hd0Var = hd0VarArr82[i2];
                        if (hd0Var.b == null) {
                        }
                        if (this.k == 5) {
                        }
                        hd0Var2 = hd0VarArr82[i2];
                        groupCallParticipant = hd0Var2.f;
                        if (groupCallParticipant != null) {
                        }
                        hd0Var2.b.e(view, false);
                        if (this.k == 5) {
                            this.j.run();
                        }
                        hd0VarArr82[i2].b.f();
                        if (this.k == 5) {
                        }
                        b = hd0VarArr82[i2].b.b();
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
        rc0 rc0Var;
        rc0 rc0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            hd0 hd0Var = this.b[i2];
            if (hd0Var != null && (rc0Var2 = hd0Var.a) != null) {
                rc0Var2.s(i);
            }
            hd0 hd0Var2 = this.c[i2];
            if (hd0Var2 != null && (rc0Var = hd0Var2.a) != null) {
                rc0Var.s(i);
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
        hd0[] hd0VarArr = this.c;
        hd0 hd0Var = hd0VarArr[i];
        hd0Var.g = 0L;
        hd0Var.f = null;
        if (tLObject == null) {
            hd0Var.e.g0(null);
            d();
            return;
        }
        hd0Var.d = -1L;
        hd0Var.h = tLObject;
        if (tLObject instanceof TLRPC.GroupCallParticipant) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) tLObject;
            hd0Var.f = groupCallParticipant;
            long B1 = s67.B1(groupCallParticipant.peer);
            if (fh3.D(B1)) {
                user = ye7.t1(i2).Y1(Long.valueOf(B1));
                hd0VarArr[i].a.q(user);
                chat = null;
            } else {
                TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-B1));
                hd0VarArr[i].a.p(N0);
                chat = N0;
                user = null;
            }
            if (this.k != 4) {
                hd0VarArr[i].d = groupCallParticipant.active_date;
            } else if (B1 == aec.h(k5.a(i2).a).e()) {
                hd0VarArr[i].d = 0L;
            } else if (this.m) {
                hd0VarArr[i].d = groupCallParticipant.lastActiveDate;
            } else {
                hd0VarArr[i].d = groupCallParticipant.active_date;
            }
            hd0VarArr[i].g = B1;
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user2 = (TLRPC.User) tLObject;
            if (user2.self && this.a) {
                hd0Var.a.f(1);
                hd0VarArr[i].a.p = 0.6f;
            } else {
                hd0Var.a.f(0);
                rc0 rc0Var = hd0VarArr[i].a;
                rc0Var.p = 1.0f;
                rc0Var.q(user2);
            }
            hd0VarArr[i].g = user2.id;
            user = user2;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            hd0Var.a.f(0);
            rc0 rc0Var2 = hd0VarArr[i].a;
            rc0Var2.p = 1.0f;
            rc0Var2.p(chat);
            hd0VarArr[i].g = -chat.id;
            user = null;
        } else {
            user = null;
            chat = null;
        }
        int b = b();
        if (tLObject instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject;
            hd0VarArr[i].g = storyItem.id;
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                TLRPC.PhotoSize w = ad4.w(document.thumbs, 50, true, null, false);
                hd0VarArr[i].e.Z(ep5.c(ad4.w(storyItem.media.document.thumbs, 50, true, w, true), storyItem.media.document), te4.m(b, b, "_"), ep5.c(w, storyItem.media.document), te4.m(b, b, "_"), null, 0L, null, storyItem, 0);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize w2 = ad4.w(photo.sizes, 50, true, null, false);
                    hd0VarArr[i].e.Z(ep5.i(ad4.w(storyItem.media.photo.sizes, 50, true, w2, true), storyItem.media.photo), te4.m(b, b, "_"), ep5.i(w2, storyItem.media.photo), te4.m(b, b, "_"), null, 0L, null, storyItem, 0);
                }
            }
        } else if (user == null) {
            hd0 hd0Var2 = hd0VarArr[i];
            hd0Var2.e.U(chat, hd0Var2.a, null);
        } else if (user.self && this.a) {
            hd0 hd0Var3 = hd0VarArr[i];
            hd0Var3.e.g0(hd0Var3.a);
        } else {
            hd0 hd0Var4 = hd0VarArr[i];
            hd0Var4.e.U(user, hd0Var4.a, null);
        }
        hd0VarArr[i].e.q0(b / 2);
        ImageReceiver imageReceiver = hd0VarArr[i].e;
        float f = b;
        imageReceiver.i0(0.0f, 0.0f, f, f);
        d();
    }

    public final void k() {
        for (int i = 0; i < 3; i++) {
            hd0[] hd0VarArr = this.b;
            hd0 hd0Var = hd0VarArr[i];
            hd0[] hd0VarArr2 = this.c;
            hd0VarArr[i] = hd0VarArr2[i];
            hd0VarArr2[i] = hd0Var;
        }
    }
}
