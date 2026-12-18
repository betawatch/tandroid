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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ce0 {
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
    public wnb y;
    public final Random z;
    public final be0[] b = new be0[3];
    public final be0[] c = new be0[3];
    public float e = 1.0f;
    public final Paint h = new Paint(1);
    public final Paint i = new Paint(1);
    public int q = cm.M(1.67f);
    public float t = 0.8f;
    public float u = 1.0f;
    public short v = 220;

    public ce0(View view, boolean z) {
        i83 i83Var = i83.f;
        this.z = new Random();
        this.r = view;
        for (int i = 0; i < 3; i++) {
            be0[] be0VarArr = this.b;
            be0 be0Var = new be0();
            be0VarArr[i] = be0Var;
            be0Var.e = new ImageReceiver(view);
            ImageReceiver imageReceiver = this.b[i].e;
            imageReceiver.N0 = true;
            imageReceiver.p0(cm.M(12.0f));
            this.b[i].a = new ld0((f6c) null);
            this.b[i].a.s(cm.M(12.0f));
            be0[] be0VarArr2 = this.c;
            be0 be0Var2 = new be0();
            be0VarArr2[i] = be0Var2;
            be0Var2.e = new ImageReceiver(view);
            ImageReceiver imageReceiver2 = this.c[i].e;
            imageReceiver2.N0 = true;
            imageReceiver2.p0(cm.M(12.0f));
            this.c[i].a = new ld0((f6c) null);
            this.c[i].a.s(cm.M(12.0f));
        }
        this.m = z;
        this.i.setColor(0);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final void a(boolean z, boolean z2) {
        be0[] be0VarArr;
        be0[] be0VarArr2;
        if (!this.d || !z) {
            this.e = 1.0f;
            k();
            return;
        }
        be0[] be0VarArr3 = new be0[3];
        int i = 0;
        boolean z3 = false;
        while (true) {
            be0VarArr = this.b;
            be0VarArr2 = this.c;
            if (i >= 3) {
                break;
            }
            be0VarArr3[i] = be0VarArr[i];
            be0 be0Var = be0VarArr[i];
            long j = be0Var.g;
            be0 be0Var2 = be0VarArr2[i];
            if (j != be0Var2.g) {
                z3 = true;
            } else {
                be0Var.d = be0Var2.d;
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
                    be0VarArr2[i2].i = 0;
                    break;
                }
                if (be0VarArr[i3].g == be0VarArr2[i2].g) {
                    be0VarArr3[i3] = null;
                    if (i2 == i3) {
                        be0 be0Var3 = be0VarArr2[i2];
                        be0Var3.i = -1;
                        en5 en5Var = be0Var3.b;
                        be0 be0Var4 = be0VarArr[i2];
                        be0Var3.b = be0Var4.b;
                        be0Var4.b = en5Var;
                    } else {
                        be0 be0Var5 = be0VarArr2[i2];
                        be0Var5.i = 2;
                        be0Var5.j = i3;
                    }
                } else {
                    i3++;
                }
            }
        }
        for (int i4 = 0; i4 < 3; i4++) {
            be0 be0Var6 = be0VarArr3[i4];
            if (be0Var6 != null) {
                be0Var6.i = 1;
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
            ofFloat.addUpdateListener(new f0(this, (byte) 13));
            this.f.addListener(new g0(this, (byte) 20));
            this.f.setDuration(this.v);
            this.f.setInterpolator(i83.f);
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
        return cm.M((i2 == 4 || i2 == 10) ? 32.0f : 24.0f);
    }

    public final float c() {
        int M;
        int i = this.k;
        boolean z = i == 4 || i == 10;
        if (i == 11) {
            M = cm.M(12.0f);
        } else {
            int i2 = this.s;
            M = i2 != 0 ? (int) (i2 * this.t) : cm.M(z ? 24.0f : 20.0f);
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
                j6c.D0().a(0.0f);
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
        be0[] be0VarArr;
        be0[] be0VarArr2;
        Canvas canvas2;
        int i;
        be0[] be0VarArr3;
        float f;
        float f2;
        be0[] be0VarArr4;
        int i2;
        boolean z;
        float f3;
        float f4;
        int i3;
        Paint paint;
        boolean z2;
        float f5;
        be0 be0Var;
        be0 be0Var2;
        TLRPC.GroupCallParticipant groupCallParticipant;
        float b;
        int i4;
        float f6;
        int i5;
        be0[] be0VarArr5;
        int i6;
        float f7;
        boolean z3;
        float f8;
        wnb wnbVar;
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
            M = cm.M(12.0f);
        } else {
            int i11 = this.s;
            M = i11 != 0 ? (int) (i11 * this.t) : cm.M(z6 ? 24.0f : 20.0f);
        }
        int i12 = M;
        int i13 = 0;
        while (true) {
            be0VarArr = this.b;
            if (i13 >= 3) {
                break;
            }
            long j = be0VarArr[i13].g;
            i13++;
        }
        int i14 = this.k;
        int M2 = (i14 == 0 || i14 == 10 || i14 == 11) ? 0 : cm.M(10.0f);
        int c = this.l ? (this.p - ((int) c())) / 2 : M2;
        boolean z7 = VoIPService.getSharedInstance() != null && VoIPService.getSharedInstance().isMicMute();
        int i15 = this.k;
        Paint paint2 = this.h;
        if (i15 == 4) {
            paint2.setColor(j6c.v0(null, j6c.p7, false));
        } else if (i15 != 3) {
            paint2.setColor(j6c.v0(null, z7 ? j6c.t7 : j6c.s7, false));
        }
        int i16 = 0;
        int i17 = 0;
        while (true) {
            be0VarArr2 = this.c;
            if (i16 >= 3) {
                break;
            }
            be0[] be0VarArr6 = be0VarArr;
            if (be0VarArr2[i16].g != 0) {
                i17++;
            }
            i16++;
            be0VarArr = be0VarArr6;
        }
        be0[] be0VarArr7 = be0VarArr;
        int i18 = this.k;
        boolean z8 = i18 == 0 || i18 == 1 || i18 == 3 || i18 == 4 || i18 == 5 || i18 == 10 || i18 == 11;
        if (z8) {
            float M3 = i18 == 10 ? cm.M(16.0f) : 0.0f;
            if (this.x) {
                M3 += cm.M(20.0f);
            }
            float f10 = -M3;
            float f11 = this.p + M3;
            float f12 = this.o + M3;
            be0VarArr3 = be0VarArr2;
            i = 2;
            f = 0.0f;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(f10, f10, f11, f12, v18.d4, 31);
        } else {
            canvas2 = canvas;
            i = 2;
            be0VarArr3 = be0VarArr2;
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
                            be0VarArr5 = be0VarArr3;
                        }
                        i6 = i19;
                        i20++;
                        i19 = i6;
                        f13 = 1.0f;
                        z5 = true;
                        i10 = 10;
                        i = 2;
                    } else {
                        be0VarArr5 = be0VarArr7;
                    }
                    if (i20 != z5 || this.e == f13 || be0VarArr5[i19].i == z5) {
                        ImageReceiver imageReceiver = be0VarArr5[i19].e;
                        if (imageReceiver.C()) {
                            if (i20 == 0) {
                                if (this.l) {
                                    f7 = f13;
                                    i8 = wz8.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), i);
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
                                imageReceiver.P0 = cm.M(i21 == 4 ? 8.0f : 6.0f);
                            }
                            if (this.e != f7) {
                                int i22 = be0VarArr5[i19].i;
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
                                        i7 = wz8.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), i);
                                    } else {
                                        i7 = M2;
                                    }
                                    int i23 = (i12 * i19) + i7;
                                    int i24 = (be0VarArr5[i19].j * i12) + c;
                                    float f16 = this.e;
                                    imageReceiver.O0 = (int) nk4.z(f7, f16, i24, i23 * f16);
                                } else if (i22 == -1 && this.l) {
                                    int E = wz8.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), i) + (i12 * i19);
                                    float f17 = this.e;
                                    imageReceiver.O0 = (int) nk4.z(1.0f, f17, c + r5, E * f17);
                                }
                                f8 = f9;
                                z3 = z5;
                                float f18 = f8 * this.u;
                                float b3 = (b() / 2.0f) + cm.M(4.0f);
                                wnbVar = this.y;
                                if (wnbVar != null) {
                                    wnbVar = new wnb();
                                    int i25 = j6c.Ch;
                                    wnbVar.n = i25;
                                    i6 = i19;
                                    int i26 = j6c.Eh;
                                    wnbVar.o = i26;
                                    wnbVar.a = z5;
                                    z4 = z3;
                                    wnbVar.d(j6c.v0(null, i25, false), j6c.v0(null, i26, false), 0, 0);
                                    this.y = wnbVar;
                                } else {
                                    i6 = i19;
                                    z4 = z3;
                                }
                                wnbVar.b(0.0f, 0.0f, view.getMeasuredHeight(), cm.M(40.0f));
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
                            float b32 = (b() / 2.0f) + cm.M(4.0f);
                            wnbVar = this.y;
                            if (wnbVar != null) {
                            }
                            wnbVar.b(0.0f, 0.0f, view.getMeasuredHeight(), cm.M(40.0f));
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
                        be0VarArr4 = be0VarArr3;
                    }
                    i2 = i28;
                    i28 = i2 + 1;
                } else {
                    f2 = 1.0f;
                    be0VarArr4 = be0VarArr7;
                }
                if (i28 != 1 || this.e == f2 || be0VarArr4[i27].i == 1) {
                    ImageReceiver imageReceiver2 = be0VarArr4[i27].e;
                    if (imageReceiver2.C()) {
                        if (i28 == 0) {
                            if (this.l) {
                                i5 = wz8.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), 2);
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
                            imageReceiver2.P0 = cm.M(i29 == 4 ? 8.0f : 6.0f);
                        }
                        if (this.e != 1.0f) {
                            int i30 = be0VarArr4[i27].i;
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
                                    i4 = wz8.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), 2);
                                } else {
                                    i4 = M2;
                                }
                                int i31 = (i12 * i27) + i4;
                                int i32 = (be0VarArr4[i27].j * i12) + c;
                                float f21 = this.e;
                                imageReceiver2.O0 = (int) nk4.z(1.0f, f21, i32, i31 * f21);
                            } else if (i30 == -1 && this.l) {
                                int E2 = wz8.E(z6 ? 8.0f : 4.0f, this.p - (i17 * i12), 2) + (i12 * i27);
                                float f22 = this.e;
                                imageReceiver2.O0 = (int) nk4.z(1.0f, f22, c + r10, E2 * f22);
                            }
                            f3 = f6;
                            z = true;
                            f4 = f3 * this.u;
                            if (i27 == be0VarArr4.length - 1 || this.x) {
                                i3 = this.k;
                                paint = this.i;
                                if (i3 != 1 || i3 == 3 || i3 == 5) {
                                    i2 = i28;
                                    z2 = z;
                                    f5 = f4;
                                    canvas2.drawCircle(imageReceiver2.q(), imageReceiver2.r(), cm.M(13.0f), paint);
                                    be0Var = be0VarArr4[i27];
                                    if (be0Var.b == null) {
                                        if (this.k == 5) {
                                            be0Var.b = new en5(cm.M(14.0f), cm.M(16.0f));
                                        } else {
                                            be0Var.b = new en5(cm.M(17.0f), cm.M(21.0f));
                                        }
                                    }
                                    if (this.k == 5) {
                                        be0VarArr4[i27].b.d(lq2.o(j6c.v0(null, j6c.Zg, false), (int) (f5 * 76.5f)));
                                    }
                                    be0Var2 = be0VarArr4[i27];
                                    groupCallParticipant = be0Var2.f;
                                    if (groupCallParticipant != null || groupCallParticipant.amplitude <= 0.0f) {
                                        be0Var2.b.e(view, false);
                                    } else {
                                        be0Var2.b.e(view, true);
                                        be0VarArr4[i27].b.c(r4.f.amplitude * 15.0f);
                                    }
                                    if (this.k == 5 && SystemClock.uptimeMillis() - be0VarArr4[i27].f.lastSpeakTime > 500) {
                                        this.j.run();
                                    }
                                    be0VarArr4[i27].b.f();
                                    if (this.k == 5) {
                                        be0VarArr4[i27].b.a(canvas2, imageReceiver2.q(), imageReceiver2.r(), view);
                                        d();
                                    }
                                    b = be0VarArr4[i27].b.b();
                                } else if (i3 == 4 || i3 == 10) {
                                    i2 = i28;
                                    canvas2.drawCircle(imageReceiver2.q(), imageReceiver2.r(), cm.M(17.0f), paint);
                                    be0 be0Var3 = be0VarArr4[i27];
                                    if (be0Var3.b == null) {
                                        be0Var3.b = new en5(cm.M(17.0f), cm.M(21.0f));
                                    }
                                    if (this.k == 10) {
                                        be0VarArr4[i27].b.d(lq2.o(j6c.v0(null, j6c.Zg, false), (int) (f4 * 76.5f)));
                                    } else {
                                        be0VarArr4[i27].b.d(lq2.o(j6c.v0(null, j6c.Yg, false), (int) (f4 * 76.5f)));
                                    }
                                    long currentTimeMillis = System.currentTimeMillis();
                                    be0 be0Var4 = be0VarArr4[i27];
                                    z2 = z;
                                    if (currentTimeMillis - be0Var4.c > 100) {
                                        be0Var4.c = currentTimeMillis;
                                        if (this.k == 10) {
                                            TLRPC.GroupCallParticipant groupCallParticipant2 = be0Var4.f;
                                            if (groupCallParticipant2 == null || groupCallParticipant2.amplitude <= 0.0f) {
                                                be0Var4.b.e(view, false);
                                            } else {
                                                be0Var4.b.e(view, true);
                                                be0VarArr4[i27].b.c(r4.f.amplitude * 15.0f);
                                            }
                                        } else {
                                            long currentTime = ConnectionsManager.getInstance(ztc.w0).getCurrentTime();
                                            be0 be0Var5 = be0VarArr4[i27];
                                            f5 = f4;
                                            long j2 = currentTime - be0Var5.d;
                                            en5 en5Var = be0Var5.b;
                                            if (j2 <= 5) {
                                                en5Var.e(view, true);
                                                be0VarArr4[i27].b.c(this.z.nextInt() % 100);
                                            } else {
                                                en5Var.e(view, false);
                                                be0VarArr4[i27].b.c(0.0d);
                                            }
                                            be0VarArr4[i27].b.f();
                                            be0VarArr4[i27].b.a(canvas2, imageReceiver2.q(), imageReceiver2.r(), view);
                                            b = be0VarArr4[i27].b.b();
                                        }
                                    }
                                    f5 = f4;
                                    be0VarArr4[i27].b.f();
                                    be0VarArr4[i27].b.a(canvas2, imageReceiver2.q(), imageReceiver2.r(), view);
                                    b = be0VarArr4[i27].b.b();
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
                        if (i27 == be0VarArr4.length - 1) {
                        }
                        i3 = this.k;
                        paint = this.i;
                        if (i3 != 1) {
                        }
                        i2 = i28;
                        z2 = z;
                        f5 = f4;
                        canvas2.drawCircle(imageReceiver2.q(), imageReceiver2.r(), cm.M(13.0f), paint);
                        be0Var = be0VarArr4[i27];
                        if (be0Var.b == null) {
                        }
                        if (this.k == 5) {
                        }
                        be0Var2 = be0VarArr4[i27];
                        groupCallParticipant = be0Var2.f;
                        if (groupCallParticipant != null) {
                        }
                        be0Var2.b.e(view, false);
                        if (this.k == 5) {
                            this.j.run();
                        }
                        be0VarArr4[i27].b.f();
                        if (this.k == 5) {
                        }
                        b = be0VarArr4[i27].b.b();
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
        ld0 ld0Var;
        ld0 ld0Var2;
        for (int i2 = 0; i2 < 3; i2++) {
            be0 be0Var = this.b[i2];
            if (be0Var != null && (ld0Var2 = be0Var.a) != null) {
                ld0Var2.s(i);
            }
            be0 be0Var2 = this.c[i2];
            if (be0Var2 != null && (ld0Var = be0Var2.a) != null) {
                ld0Var.s(i);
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
        be0[] be0VarArr = this.c;
        be0 be0Var = be0VarArr[i];
        be0Var.g = 0L;
        be0Var.f = null;
        if (tLObject == null) {
            be0Var.e.f0(null);
            d();
            return;
        }
        be0Var.d = -1L;
        be0Var.h = tLObject;
        if (tLObject instanceof TLRPC.GroupCallParticipant) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) tLObject;
            be0Var.f = groupCallParticipant;
            long C1 = ug7.C1(groupCallParticipant.peer);
            if (gl3.D(C1)) {
                user = ep7.s1(i2).X1(Long.valueOf(C1));
                be0VarArr[i].a.q(user);
                chat = null;
            } else {
                TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-C1));
                be0VarArr[i].a.p(M0);
                chat = M0;
                user = null;
            }
            if (this.k != 4) {
                be0VarArr[i].d = groupCallParticipant.active_date;
            } else if (C1 == ztc.h(k5.a(i2).a).e()) {
                be0VarArr[i].d = 0L;
            } else if (this.m) {
                be0VarArr[i].d = groupCallParticipant.lastActiveDate;
            } else {
                be0VarArr[i].d = groupCallParticipant.active_date;
            }
            be0VarArr[i].g = C1;
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user2 = (TLRPC.User) tLObject;
            if (user2.self && this.a) {
                be0Var.a.f(1);
                be0VarArr[i].a.p = 0.6f;
            } else {
                be0Var.a.f(0);
                ld0 ld0Var = be0VarArr[i].a;
                ld0Var.p = 1.0f;
                ld0Var.q(user2);
            }
            be0VarArr[i].g = user2.id;
            user = user2;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            be0Var.a.f(0);
            ld0 ld0Var2 = be0VarArr[i].a;
            ld0Var2.p = 1.0f;
            ld0Var2.p(chat);
            be0VarArr[i].g = -chat.id;
            user = null;
        } else {
            user = null;
            chat = null;
        }
        int b = b();
        if (tLObject instanceof TL_stories.StoryItem) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject;
            be0VarArr[i].g = storyItem.id;
            TLRPC.MessageMedia messageMedia = storyItem.media;
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                TLRPC.PhotoSize x = kj4.x(document.thumbs, 50, true, null, false);
                be0VarArr[i].e.Y(qy5.c(kj4.x(storyItem.media.document.thumbs, 50, true, x, true), storyItem.media.document), nk4.o(b, b, "_"), qy5.c(x, storyItem.media.document), nk4.o(b, b, "_"), null, 0L, null, storyItem, 0);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x2 = kj4.x(photo.sizes, 50, true, null, false);
                    be0VarArr[i].e.Y(qy5.i(kj4.x(storyItem.media.photo.sizes, 50, true, x2, true), storyItem.media.photo), nk4.o(b, b, "_"), qy5.i(x2, storyItem.media.photo), nk4.o(b, b, "_"), null, 0L, null, storyItem, 0);
                }
            }
        } else if (user == null) {
            be0 be0Var2 = be0VarArr[i];
            be0Var2.e.T(chat, be0Var2.a, null);
        } else if (user.self && this.a) {
            be0 be0Var3 = be0VarArr[i];
            be0Var3.e.f0(be0Var3.a);
        } else {
            be0 be0Var4 = be0VarArr[i];
            be0Var4.e.T(user, be0Var4.a, null);
        }
        be0VarArr[i].e.p0(b / 2);
        ImageReceiver imageReceiver = be0VarArr[i].e;
        float f = b;
        imageReceiver.h0(0.0f, 0.0f, f, f);
        d();
    }

    public final void k() {
        for (int i = 0; i < 3; i++) {
            be0[] be0VarArr = this.b;
            be0 be0Var = be0VarArr[i];
            be0[] be0VarArr2 = this.c;
            be0VarArr[i] = be0VarArr2[i];
            be0VarArr2[i] = be0Var;
        }
    }
}
