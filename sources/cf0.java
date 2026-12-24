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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cf0 {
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
    public vpb y;
    public final Random z;
    public final bf0[] b = new bf0[3];
    public final bf0[] c = new bf0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = cn.M(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public cf0(View view, boolean z) {
        m93 m93Var = m93.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            bf0[] bf0VarArr = this.b;
            bf0 bf0Var = new bf0();
            bf0VarArr[i] = bf0Var;
            bf0Var.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.N0 = true;
            imageReceiver.p0(cn.M(12.0f));
            this.b[i].a = new le0((h8c) null);
            this.b[i].a.s(cn.M(12.0f));
            bf0[] bf0VarArr2 = this.c;
            bf0 bf0Var2 = new bf0();
            bf0VarArr2[i] = bf0Var2;
            bf0Var2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.N0 = true;
            imageReceiver2.p0(cn.M(12.0f));
            this.c[i].a = new le0((h8c) null);
            this.c[i].a.s(cn.M(12.0f));
        }
        this.m = z;
        this.i.setColor(0);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        bf0[] bf0VarArr;
        bf0[] bf0VarArr2;
        if (!this.d || !z) {
            this.e = 1.0f;
            k();
            return;
        }
        bf0[] bf0VarArr3 = new bf0[3];
        int i = 0;
        boolean z3 = false;
        while (true) {
            bf0VarArr = this.b;
            bf0VarArr2 = this.c;
            if (i >= 3) {
                break;
            }
            bf0VarArr3[i] = bf0VarArr[i];
            bf0 bf0Var = bf0VarArr[i];
            long j = bf0Var.g;
            bf0 bf0Var2 = bf0VarArr2[i];
            if (j != bf0Var2.g) {
                z3 = true;
            } else {
                bf0Var.d = bf0Var2.d;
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
                    bf0VarArr2[i2].i = 0;
                    break;
                }
                if (bf0VarArr[i3].g == bf0VarArr2[i2].g) {
                    bf0VarArr3[i3] = null;
                    if (i2 == i3) {
                        bf0 bf0Var3 = bf0VarArr2[i2];
                        bf0Var3.i = -1;
                        lo5 lo5Var = bf0Var3.b;
                        bf0 bf0Var4 = bf0VarArr[i2];
                        bf0Var3.b = bf0Var4.b;
                        bf0Var4.b = lo5Var;
                    } else {
                        bf0 bf0Var5 = bf0VarArr2[i2];
                        bf0Var5.i = 2;
                        bf0Var5.j = i3;
                    }
                } else {
                    i3++;
                }
            }
        }
        for (int i4 = 0; i4 < 3; i4++) {
            bf0 bf0Var6 = bf0VarArr3[i4];
            if (bf0Var6 != null) {
                bf0Var6.i = 1;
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
            ofFloat.addUpdateListener(new f0(this, (byte) 14));
            this.f.addListener(new g0(this, (byte) 22));
            this.f.setDuration(this.v);
            this.f.setInterpolator(m93.f);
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
        return cn.M((i2 == 4 || i2 == 10) ? 32.0f : 24.0f);
    }

    public final float c() {
        int M;
        int i = this.k;
        boolean z = i == 4 || i == 10;
        if (i == 11) {
            M = cn.M(12.0f);
        } else {
            int i2 = this.s;
            M = i2 != 0 ? (int) (i2 * this.t) : cn.M(z ? 24.0f : 20.0f);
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
                l8c.E0().a(0.0f);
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
        bf0[] bf0VarArr;
        bf0[] bf0VarArr2;
        Canvas canvas2;
        int i;
        bf0[] bf0VarArr3;
        float f;
        float f2;
        bf0[] bf0VarArr4;
        int i2;
        boolean z;
        float f3;
        float f4;
        int i3;
        Paint paint;
        boolean z2;
        float f5;
        bf0 bf0Var;
        bf0 bf0Var2;
        TLRPC.GroupCallParticipant groupCallParticipant;
        float b;
        int i4;
        float f6;
        int i5;
        bf0[] bf0VarArr5;
        int i6;
        float f7;
        boolean z3;
        float f8;
        vpb vpbVar;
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
            M = cn.M(12.0f);
        } else {
            int i11 = this.s;
            M = i11 != 0 ? (int) (i11 * this.t) : cn.M(z6 ? 24.0f : 20.0f);
        }
        int i12 = M;
        int i13 = 0;
        while (true) {
            bf0VarArr = this.b;
            if (i13 >= 3) {
                break;
            }
            long j = bf0VarArr[i13].g;
            i13++;
        }
        int i14 = this.k;
        int M2 = (i14 == 0 || i14 == 10 || i14 == 11) ? 0 : cn.M(10.0f);
        int c = this.l ? (this.p - ((int) c())) / 2 : M2;
        boolean z7 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        int i15 = this.k;
        Paint paint2 = this.h;
        if (i15 == 4) {
            paint2.setColor(l8c.v0(null, l8c.p7, false));
        } else if (i15 != 3) {
            paint2.setColor(l8c.v0(null, z7 ? l8c.t7 : l8c.s7, false));
        }
        int i16 = 0;
        int i17 = 0;
        while (true) {
            bf0VarArr2 = this.c;
            if (i16 >= 3) {
                break;
            }
            bf0[] bf0VarArr6 = bf0VarArr;
            if (bf0VarArr2[i16].g != 0) {
                i17++;
            }
            i16++;
            bf0VarArr = bf0VarArr6;
        }
        bf0[] bf0VarArr7 = bf0VarArr;
        int i18 = this.k;
        boolean z8 = i18 == 0 || i18 == 1 || i18 == 3 || i18 == 4 || i18 == 5 || i18 == 10 || i18 == 11;
        if (z8) {
            float M3 = i18 == 10 ? cn.M(16.0f) : 0.0f;
            if (this.x) {
                M3 += cn.M(20.0f);
            }
            float f10 = -M3;
            float f11 = this.p + M3;
            float f12 = this.o + M3;
            bf0VarArr3 = bf0VarArr2;
            i = 2;
            f = 0.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(f10, f10, f11, f12, j38.d4, 31);
        } else {
            canvas2 = canvas;
            i = 2;
            bf0VarArr3 = bf0VarArr2;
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
                            bf0VarArr5 = bf0VarArr3;
                        }
                        i6 = i19;
                        i20++;
                        i19 = i6;
                        f13 = 1.0f;
                        z5 = true;
                        i10 = 10;
                        i = 2;
                    } else {
                        bf0VarArr5 = bf0VarArr7;
                    }
                    if (i20 != z5 || this.e == f13 || bf0VarArr5[i19].i == z5) {
                        ImageReceiver imageReceiver = bf0VarArr5[i19].e;
                        if (imageReceiver.C()) {
                            if (i20 == 0) {
                                if (this.l) {
                                    f7 = f13;
                                    i8 = j19.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), i);
                                } else {
                                    f7 = f13;
                                    i8 = M2;
                                }
                                imageReceiver.O0 = (i12 * i19) + i8;
                            } else {
                                f7 = f13;
                                imageReceiver.O0 = (i12 * i19) + c;
                            }
                            int i21 = this.k;
                            if (i21 == 0 || i21 == i10 || i21 == 11) {
                                imageReceiver.P0 = (this.o - b2) / 2.0f;
                            } else {
                                imageReceiver.P0 = cn.M(i21 == 4 ? 8.0f : 6.0f);
                            }
                            if (this.e != f7) {
                                int i22 = bf0VarArr5[i19].i;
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
                                        i7 = j19.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), i);
                                    } else {
                                        i7 = M2;
                                    }
                                    int i23 = (i12 * i19) + i7;
                                    int i24 = (bf0VarArr5[i19].j * i12) + c;
                                    float f16 = this.e;
                                    imageReceiver.O0 = (int) rl4.z(f7, f16, i24, i23 * f16);
                                } else if (i22 == -1 && this.l) {
                                    int E = j19.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), i) + (i12 * i19);
                                    float f17 = this.e;
                                    imageReceiver.O0 = (int) rl4.z(1.0f, f17, c + r5, E * f17);
                                }
                                f8 = f9;
                                z3 = z5;
                                float f18 = f8 * this.u;
                                float b3 = (b() / 2.0f) + cn.M(4.0f);
                                vpbVar = this.y;
                                if (vpbVar != null) {
                                    vpbVar = new vpb();
                                    int i25 = l8c.Ch;
                                    vpbVar.n = i25;
                                    i6 = i19;
                                    int i26 = l8c.Eh;
                                    vpbVar.o = i26;
                                    vpbVar.a = z5;
                                    z4 = z3;
                                    vpbVar.d(l8c.v0(null, i25, false), l8c.v0(null, i26, false), 0, 0);
                                    this.y = vpbVar;
                                } else {
                                    i6 = i19;
                                    z4 = z3;
                                }
                                vpbVar.b(0.0f, 0.0f, view.getMeasuredHeight(), cn.M(40.0f));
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
                            float b32 = (b() / 2.0f) + cn.M(4.0f);
                            vpbVar = this.y;
                            if (vpbVar != null) {
                            }
                            vpbVar.b(0.0f, 0.0f, view.getMeasuredHeight(), cn.M(40.0f));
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
                        bf0VarArr4 = bf0VarArr3;
                    }
                    i2 = i28;
                    i28 = i2 + 1;
                } else {
                    f2 = 1.0f;
                    bf0VarArr4 = bf0VarArr7;
                }
                if (i28 != 1 || this.e == f2 || bf0VarArr4[i27].i == 1) {
                    ImageReceiver imageReceiver2 = bf0VarArr4[i27].e;
                    if (imageReceiver2.C()) {
                        if (i28 == 0) {
                            if (this.l) {
                                i5 = j19.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), 2);
                            } else {
                                i5 = M2;
                            }
                            imageReceiver2.O0 = (i12 * i27) + i5;
                        } else {
                            imageReceiver2.O0 = (i12 * i27) + c;
                        }
                        int i29 = this.k;
                        if (i29 == 0 || i29 == 10 || i29 == 11) {
                            imageReceiver2.P0 = (this.o - b2) / 2.0f;
                        } else {
                            imageReceiver2.P0 = cn.M(i29 == 4 ? 8.0f : 6.0f);
                        }
                        if (this.e != 1.0f) {
                            int i30 = bf0VarArr4[i27].i;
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
                                    i4 = j19.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), 2);
                                } else {
                                    i4 = M2;
                                }
                                int i31 = (i12 * i27) + i4;
                                int i32 = (bf0VarArr4[i27].j * i12) + c;
                                float f21 = this.e;
                                imageReceiver2.O0 = (int) rl4.z(1.0f, f21, i32, i31 * f21);
                            } else if (i30 == -1 && this.l) {
                                int E2 = j19.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), 2) + (i12 * i27);
                                float f22 = this.e;
                                imageReceiver2.O0 = (int) rl4.z(1.0f, f22, c + r10, E2 * f22);
                            }
                            f3 = f6;
                            z = true;
                            f4 = f3 * this.u;
                            if (i27 == bf0VarArr4.length - 1 || this.x) {
                                i3 = this.k;
                                paint = this.i;
                                if (i3 != 1 || i3 == 3 || i3 == 5) {
                                    i2 = i28;
                                    z2 = z;
                                    f5 = f4;
                                    canvas2.drawCircle(imageReceiver2.q(), imageReceiver2.r(), cn.M(13.0f), paint);
                                    bf0Var = bf0VarArr4[i27];
                                    if (bf0Var.b == null) {
                                        if (this.k == 5) {
                                            bf0Var.b = new lo5(cn.M(14.0f), cn.M(16.0f));
                                        } else {
                                            bf0Var.b = new lo5(cn.M(17.0f), cn.M(21.0f));
                                        }
                                    }
                                    if (this.k == 5) {
                                        bf0VarArr4[i27].b.d(or2.p(l8c.v0(null, l8c.Zg, false), (int) (f5 * 76.5f)));
                                    }
                                    bf0Var2 = bf0VarArr4[i27];
                                    groupCallParticipant = bf0Var2.f;
                                    if (groupCallParticipant != null || groupCallParticipant.amplitude <= 0.0f) {
                                        bf0Var2.b.e(view, false);
                                    } else {
                                        bf0Var2.b.e(view, true);
                                        bf0VarArr4[i27].b.c(r4.f.amplitude * 15.0f);
                                    }
                                    if (this.k == 5 && SystemClock.uptimeMillis() - bf0VarArr4[i27].f.lastSpeakTime > 500) {
                                        this.j.run();
                                    }
                                    bf0VarArr4[i27].b.f();
                                    if (this.k == 5) {
                                        bf0VarArr4[i27].b.a(canvas2, imageReceiver2.q(), imageReceiver2.r(), view);
                                        d();
                                    }
                                    b = bf0VarArr4[i27].b.b();
                                } else if (i3 == 4 || i3 == 10) {
                                    i2 = i28;
                                    canvas2.drawCircle(imageReceiver2.q(), imageReceiver2.r(), cn.M(17.0f), paint);
                                    bf0 bf0Var3 = bf0VarArr4[i27];
                                    if (bf0Var3.b == null) {
                                        bf0Var3.b = new lo5(cn.M(17.0f), cn.M(21.0f));
                                    }
                                    if (this.k == 10) {
                                        bf0VarArr4[i27].b.d(or2.p(l8c.v0(null, l8c.Zg, false), (int) (f4 * 76.5f)));
                                    } else {
                                        bf0VarArr4[i27].b.d(or2.p(l8c.v0(null, l8c.Yg, false), (int) (f4 * 76.5f)));
                                    }
                                    long currentTimeMillis = System.currentTimeMillis();
                                    bf0 bf0Var4 = bf0VarArr4[i27];
                                    z2 = z;
                                    if (currentTimeMillis - bf0Var4.c > 100) {
                                        bf0Var4.c = currentTimeMillis;
                                        if (this.k == 10) {
                                            TLRPC.GroupCallParticipant groupCallParticipant2 = bf0Var4.f;
                                            if (groupCallParticipant2 == null || groupCallParticipant2.amplitude <= 0.0f) {
                                                bf0Var4.b.e(view, false);
                                            } else {
                                                bf0Var4.b.e(view, true);
                                                bf0VarArr4[i27].b.c(r4.f.amplitude * 15.0f);
                                            }
                                        } else {
                                            long currentTime = ConnectionsManager.getInstance(hwc.w0).getCurrentTime();
                                            bf0 bf0Var5 = bf0VarArr4[i27];
                                            f5 = f4;
                                            long j2 = currentTime - bf0Var5.d;
                                            lo5 lo5Var = bf0Var5.b;
                                            if (j2 <= 5) {
                                                lo5Var.e(view, true);
                                                bf0VarArr4[i27].b.c(this.z.nextInt() % 100);
                                            } else {
                                                lo5Var.e(view, false);
                                                bf0VarArr4[i27].b.c(0.0d);
                                            }
                                            bf0VarArr4[i27].b.f();
                                            bf0VarArr4[i27].b.a(canvas2, imageReceiver2.q(), imageReceiver2.r(), view);
                                            b = bf0VarArr4[i27].b.b();
                                        }
                                    }
                                    f5 = f4;
                                    bf0VarArr4[i27].b.f();
                                    bf0VarArr4[i27].b.a(canvas2, imageReceiver2.q(), imageReceiver2.r(), view);
                                    b = bf0VarArr4[i27].b.b();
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
                                this.A = Math.max(this.A, ((imageReceiver2.Q0 / 2.0f) * b) + imageReceiver2.q());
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
                            this.A = Math.max(this.A, ((imageReceiver2.Q0 / 2.0f) * b) + imageReceiver2.q());
                            if (z2) {
                            }
                            i28 = i2 + 1;
                        }
                        z = false;
                        f3 = 1.0f;
                        f4 = f3 * this.u;
                        if (i27 == bf0VarArr4.length - 1) {
                        }
                        i3 = this.k;
                        paint = this.i;
                        if (i3 != 1) {
                        }
                        i2 = i28;
                        z2 = z;
                        f5 = f4;
                        canvas2.drawCircle(imageReceiver2.q(), imageReceiver2.r(), cn.M(13.0f), paint);
                        bf0Var = bf0VarArr4[i27];
                        if (bf0Var.b == null) {
                        }
                        if (this.k == 5) {
                        }
                        bf0Var2 = bf0VarArr4[i27];
                        groupCallParticipant = bf0Var2.f;
                        if (groupCallParticipant != null) {
                        }
                        bf0Var2.b.e(view, false);
                        if (this.k == 5) {
                            this.j.run();
                        }
                        bf0VarArr4[i27].b.f();
                        if (this.k == 5) {
                        }
                        b = bf0VarArr4[i27].b.b();
                        imageReceiver2.setAlpha(f5);
                        if (b != 1.0f) {
                        }
                        this.A = Math.max(this.A, ((imageReceiver2.Q0 / 2.0f) * b) + imageReceiver2.q());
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
        le0 le0Var;
        le0 le0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            bf0 bf0Var = this.b[i2];
            if (bf0Var != null && (le0Var2 = bf0Var.a) != null) {
                le0Var2.s(i);
            }
            bf0 bf0Var2 = this.c[i2];
            if (bf0Var2 != null && (le0Var = bf0Var2.a) != null) {
                le0Var.s(i);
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
        bf0[] bf0VarArr = this.c;
        bf0 bf0Var = bf0VarArr[i];
        bf0Var.g = 0L;
        bf0Var.f = null;
        if (tLObject == null) {
            bf0Var.e.f0(null);
            d();
            return;
        }
        bf0Var.d = -1L;
        bf0Var.h = tLObject;
        if (tLObject instanceof TLRPC.GroupCallParticipant) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) tLObject;
            bf0Var.f = groupCallParticipant;
            long F1 = fi7.F1(groupCallParticipant.peer);
            if (km3.D(F1)) {
                user = pq7.v1(i2).a2(Long.valueOf(F1));
                bf0VarArr[i].a.q(user);
                chat = null;
            } else {
                TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-F1));
                bf0VarArr[i].a.p(N0);
                chat = N0;
                user = null;
            }
            if (this.k != 4) {
                bf0VarArr[i].d = groupCallParticipant.active_date;
            } else if (F1 == hwc.h(k5.a(i2).a).e()) {
                bf0VarArr[i].d = 0L;
            } else if (this.m) {
                bf0VarArr[i].d = groupCallParticipant.lastActiveDate;
            } else {
                bf0VarArr[i].d = groupCallParticipant.active_date;
            }
            bf0VarArr[i].g = F1;
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user2 = (TLRPC.User) tLObject;
            if (user2.self && this.a) {
                bf0Var.a.f(1);
                bf0VarArr[i].a.p = 0.6f;
            } else {
                bf0Var.a.f(0);
                le0 le0Var = bf0VarArr[i].a;
                le0Var.p = 1.0f;
                le0Var.q(user2);
            }
            bf0VarArr[i].g = user2.id;
            user = user2;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            bf0Var.a.f(0);
            le0 le0Var2 = bf0VarArr[i].a;
            le0Var2.p = 1.0f;
            le0Var2.p(chat);
            bf0VarArr[i].g = -chat.id;
            user = null;
        } else {
            user = null;
            chat = null;
        }
        int b = b();
        if (tLObject instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject;
            bf0VarArr[i].g = storyItem.id;
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                TLRPC.PhotoSize y = ok4.y(document.thumbs, 50, true, null, false);
                bf0VarArr[i].e.Y(xz5.c(ok4.y(storyItem.media.document.thumbs, 50, true, y, true), storyItem.media.document), rl4.o(b, b, "_"), xz5.c(y, storyItem.media.document), rl4.o(b, b, "_"), null, 0L, null, storyItem, 0);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y2 = ok4.y(photo.sizes, 50, true, null, false);
                    bf0VarArr[i].e.Y(xz5.i(ok4.y(storyItem.media.photo.sizes, 50, true, y2, true), storyItem.media.photo), rl4.o(b, b, "_"), xz5.i(y2, storyItem.media.photo), rl4.o(b, b, "_"), null, 0L, null, storyItem, 0);
                }
            }
        } else if (user == null) {
            bf0 bf0Var2 = bf0VarArr[i];
            bf0Var2.e.T(chat, bf0Var2.a, null);
        } else if (user.self && this.a) {
            bf0 bf0Var3 = bf0VarArr[i];
            bf0Var3.e.f0(bf0Var3.a);
        } else {
            bf0 bf0Var4 = bf0VarArr[i];
            bf0Var4.e.T(user, bf0Var4.a, null);
        }
        bf0VarArr[i].e.p0(b / 2);
        ImageReceiver imageReceiver = bf0VarArr[i].e;
        float f = b;
        imageReceiver.h0(0.0f, 0.0f, f, f);
        d();
    }

    public final void k() {
        for (int i = 0; i < 3; i++) {
            bf0[] bf0VarArr = this.b;
            bf0 bf0Var = bf0VarArr[i];
            bf0[] bf0VarArr2 = this.c;
            bf0VarArr[i] = bf0VarArr2[i];
            bf0VarArr2[i] = bf0Var;
        }
    }
}
