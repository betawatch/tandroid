// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ax8 extends Drawable implements zv3, ifa {
    public final boolean H;
    public String I;
    public String J;
    public boolean K;
    public ug7 L;
    public double M;
    public int N;
    public final jfa O;
    public float P;
    public float Q;
    public oyb R;
    public wm2 S;
    public Drawable T;
    public ok4 U;
    public boolean V;
    public boolean W;
    public TLRPC.MessageMedia X;
    public int Y;
    public int Z;
    public final fo0 a;
    public boolean a0;
    public final ImageReceiver b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public final ViewGroup d;
    public String e;
    public int e0;
    public String f;
    public int f0;
    public String h;
    public final int h0;
    public int i0;
    public byte j0;
    public int k0;
    public y2c n;
    public y2c r;
    public y2c s;
    public y2c w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int d0 = 0;
    public int g0 = v18.d4;

    public ax8(int i, ViewGroup viewGroup, f6c f6cVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.p0(cm.M(6.0f));
        this.c = i;
        this.H = z;
        this.y = new RadialProgress2(viewGroup, f6cVar);
        this.d = viewGroup;
        jfa jfaVar = new jfa(viewGroup);
        this.O = jfaVar;
        jfaVar.h = this;
        this.a = new fo0(180L, viewGroup, wo.a);
        this.h0 = bw3.q(i).k();
    }

    @Override // zv3
    public final void F(boolean z) {
        c();
    }

    @Override // zv3
    public final void S(String str) {
        c();
    }

    public final void a() {
        this.b.H();
        this.y.d();
    }

    public final void b(boolean z) {
        y2c y2cVar = this.n;
        if (y2cVar != null) {
            y2cVar.m(j6c.v0(null, z ? j6c.qc : j6c.oe, false));
        }
        this.x.setColor(1711276032);
        y2c y2cVar2 = this.w;
        if (y2cVar2 != null) {
            y2cVar2.m(-1);
        }
        oyb oybVar = this.R;
        if (oybVar != null) {
            oybVar.l = z ? j6c.Ac : j6c.bf;
        }
        boolean z2 = this.b0;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.a0) {
            radialProgress2.f(j6c.We, j6c.Xe, j6c.Ye, j6c.Ze);
            return;
        }
        jfa jfaVar = this.O;
        if (z) {
            int v0 = j6c.v0(null, j6c.hc, false);
            int v02 = j6c.v0(null, j6c.ic, false);
            int i = j6c.kc;
            jfaVar.f(v0, v02, j6c.v0(null, i, false), j6c.v0(null, i, false), j6c.v0(null, j6c.jc, false));
            radialProgress2.f(j6c.yc, j6c.zc, j6c.Ab, j6c.Bb);
            return;
        }
        radialProgress2.f(j6c.Te, j6c.Ue, j6c.fd, j6c.gd);
        int v03 = j6c.v0(null, j6c.fe, false);
        int v04 = j6c.v0(null, j6c.ge, false);
        int i2 = j6c.ie;
        jfaVar.f(v03, v04, j6c.v0(null, i2, false), j6c.v0(null, i2, false), j6c.v0(null, j6c.he, false));
    }

    public final void c() {
        ok4 ok4Var = this.U;
        if (ok4Var != null) {
            ok4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - cm.M(this.H ? 64.0f : 72.0f);
        if (this.d0 != width || z) {
            this.d0 = width;
            String str = this.e;
            if (str != null) {
                y2c y2cVar = this.n;
                if (y2cVar == null) {
                    y2cVar = new y2c(str, 15.0f, cm.o());
                    this.n = y2cVar;
                }
                y2cVar.p(TextUtils.ellipsize(this.e, y2cVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                y2c y2cVar2 = this.r;
                if (y2cVar2 == null) {
                    y2cVar2 = new y2c(str2, 14.0f, null);
                    this.r = y2cVar2;
                }
                y2cVar2.p(TextUtils.ellipsize(this.f, y2cVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                y2c y2cVar3 = this.s;
                if (y2cVar3 == null) {
                    y2cVar3 = new y2c(str3, 12.0f, null);
                    this.s = y2cVar3;
                }
                y2cVar3.p(TextUtils.ellipsize(this.h, y2cVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.K && this.w == null) {
                this.w = new y2c(cm.h0(this.N, true, false), 12.0f, null);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable;
        Rect bounds = getBounds();
        if (this.g0 == 0 || bounds.isEmpty()) {
            return;
        }
        d(false);
        boolean z = this.a0;
        int i = 2;
        RadialProgress2 radialProgress2 = this.y;
        if (z || this.b0) {
            int i2 = bounds.left;
            boolean z2 = this.H;
            int M = i2 + (z2 ? 0 : cm.M(8.0f));
            int M2 = bounds.top + (z2 ? 0 : cm.M(3.0f));
            int M3 = this.b0 ? 0 : cm.M(3.0f);
            y2c y2cVar = this.n;
            if (y2cVar != null) {
                y2cVar.e(canvas, cm.M(56.0f) + M, cm.M(15.0f) + M2 + M3);
            }
            if (this.b0) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = M2 + M3;
                    canvas.scale(f2, f2, cm.M(56.0f) + M, cm.M(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, cm.M(56.0f) + M, cm.M(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    jfa jfaVar = this.O;
                    jfaVar.t = f;
                    jfaVar.h(wz8.C(56.0f, M, bounds.right), cm.M(30.0f));
                    canvas.save();
                    float M4 = cm.M(45.0f) + M;
                    this.P = M4;
                    float M5 = cm.M(21.0f) + M2 + M3;
                    this.Q = M5;
                    canvas.translate(M4, M5);
                    jfaVar.b(canvas);
                    canvas.restore();
                }
            }
            y2c y2cVar2 = this.s;
            if (y2cVar2 != null) {
                y2cVar2.e(canvas, cm.M(56.0f) + M, cm.M((this.b0 ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = cm.M(2.0f) + M;
            this.e0 = M6;
            int M7 = cm.M(5.0f) + M2;
            this.f0 = M7;
            radialProgress2.o(M6, M7, cm.M(44.0f) + cm.M(2.0f) + M, cm.M(44.0f) + cm.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.g0 / 255.0f);
            imageReceiver.i0(bounds);
            imageReceiver.g(canvas);
            if (this.c0 && (drawable = this.T) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.T.getIntrinsicHeight() * 0.8f);
                int x = (int) fr1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - i83.k.getInterpolation(imageReceiver.l1)) * cm.M(16.0f)));
                this.T.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                this.T.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                this.T.draw(canvas);
            }
            radialProgress2.o(bounds.centerX() - cm.M(22.0f), bounds.centerY() - cm.M(22.0f), cm.M(22.0f) + bounds.centerX(), cm.M(22.0f) + bounds.centerY());
            if (this.K && this.w != null) {
                canvas.drawRoundRect(cm.M(6.0f) + bounds.left, cm.M(6.0f) + bounds.top, bounds.left + this.w.c + cm.M(18.0f), cm.M(23.0f) + bounds.top, cm.M(8.5f), cm.M(8.5f), this.x);
                this.w.e(canvas, cm.M(12.0f) + bounds.left, cm.M(15.0f) + bounds.top);
            }
        }
        if (this.c0) {
            return;
        }
        ug7 ug7Var = this.L;
        if (ug7Var == null || !ug7Var.s4()) {
            ok4 ok4Var = this.U;
            if (ok4Var == null || !ok4Var.g) {
                if (this.b0) {
                    if (ok4Var != null && ok4Var.f) {
                        i = 4;
                    }
                    m(i, true);
                } else {
                    l(f());
                }
            } else if (this.b0) {
                m(3, true);
            } else {
                l(3);
            }
        } else if (py5.z().t(this.J) == null) {
            radialProgress2.n(true, 1.0f);
            if (this.b0) {
                m(6, true);
            } else {
                l(6);
            }
        }
        if (this.b0) {
            l(f());
        }
        radialProgress2.draw(canvas);
    }

    @Override // ifa
    public final void e(float f) {
        if (j()) {
            MediaController.x().f0(MediaController.x().y0, f);
            p(true);
        }
    }

    public final int f() {
        boolean z = this.b0;
        if (z && this.a.f) {
            return !MediaController.x().G() ? 1 : 0;
        }
        if (this.K || z) {
            return 0;
        }
        if (!this.a0) {
            return 4;
        }
        ok4 ok4Var = this.U;
        return (ok4Var == null || !ok4Var.f) ? 2 : 5;
    }

    @Override // ifa
    public final void g(float f) {
        if (j()) {
            ug7 ug7Var = MediaController.x().y0;
            ug7Var.b0 = f;
            ug7Var.i0 = (int) (ug7Var.M0() * f);
            p(true);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.g0;
    }

    @Override // zv3
    public final int getObserverTag() {
        return this.h0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final int h(int i) {
        if (this.b0) {
            return cm.M(63.0f);
        }
        if (this.a0) {
            return cm.M(56.0f);
        }
        int i2 = this.Y;
        if (i2 == 0) {
            return cm.M(100.0f);
        }
        return Math.min(Math.round((i / i2) * this.Z), this.H ? (i << 2) / 5 : (i * 5) / 4);
    }

    @Override // zv3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        ok4 ok4Var = this.U;
        if (ok4Var != null) {
            ok4Var.a();
        }
        if (this.b0) {
            m(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? f() : 3);
        }
        this.d.invalidate();
    }

    public final boolean j() {
        return this.b0 && MediaController.x().H(this.L) && MediaController.x().y0 != null && MediaController.x().y0.m0 == this.H;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.b0 || this.j0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = cm.M(36.0f);
            int M2 = cm.M(27.0f);
            if (f >= this.e0 + M2 && f <= r4 + M) {
                if (f2 >= this.f0 + M2 && f2 <= r7 + M) {
                    this.V = true;
                    return true;
                }
            }
        }
        boolean z = this.V;
        if (z) {
            if (i == 1) {
                ok4 ok4Var = this.U;
                if (ok4Var != null) {
                    TLRPC.Document document = ok4Var.b;
                    int i2 = ok4Var.a;
                    if (ok4Var.g) {
                        kj4.H(i2).g(document);
                        ok4Var.a();
                    } else if (!ok4Var.f) {
                        kj4.H(i2).Z(document, ok4Var.d, 2, 0);
                        ok4Var.a();
                    }
                    c();
                }
                this.V = false;
                return true;
            }
            if (i == 3) {
                this.V = false;
                return true;
            }
        }
        return z;
    }

    public final void l(int i) {
        if (this.i0 != i) {
            this.i0 = i;
            this.y.setIcon(i, true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(int i, boolean z) {
        if (this.j0 != i) {
            this.j0 = i;
            this.y.j(i, true, z);
        }
    }

    @Override // zv3
    public final void n(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        ok4 ok4Var = this.U;
        if (ok4Var != null) {
            ok4Var.a();
        }
        if (this.b0) {
            m(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? f() : 3);
        }
        this.d.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(ug7 ug7Var, TLRPC.MessageMedia messageMedia, ug7 ug7Var2, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.I;
        this.Y = 0;
        this.Z = 0;
        this.L = ug7Var;
        this.X = messageMedia;
        this.a0 = false;
        this.b0 = false;
        this.K = false;
        this.c0 = false;
        this.M = 0.0d;
        this.N = 0;
        this.J = str;
        this.I = null;
        this.U = null;
        int i3 = this.c;
        RadialProgress2 radialProgress2 = this.y;
        ImageReceiver imageReceiver = this.b;
        if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia).photo;
                TLRPC.PhotoSize x = kj4.x(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize x2 = kj4.x(photo.sizes, cm.a1(false), true, x, true);
                if (x2 != null) {
                    int i4 = x2.w;
                    this.Y = i4;
                    int i5 = x2.h;
                    this.Z = i5;
                    Locale locale = Locale.US;
                    float f = cm.p;
                    String o = nk4.o((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = o.concat("_b");
                    this.I = !TextUtils.isEmpty(str) ? str : ug7.V0(messageMedia);
                    z3 = true;
                    imageReceiver.Y(qy5.f(x2, photo), o, qy5.f(x, photo), concat, null, x2.size, null, ug7Var2, 1);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                z3 = true;
                if (messageMedia.geo != null) {
                    if (this.R == null) {
                        oyb c = av3.c((j6c.I.o() ? 3 : 6) * 0.12f, j6c.Ac);
                        this.R = c;
                        c.s = true;
                        this.S = new wm2(c);
                    }
                    if (this.T == null) {
                        this.T = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.c0 = true;
                    this.Y = i;
                    int i6 = (i * 9) / 16;
                    this.Z = i6;
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    float f2 = cm.p;
                    imageReceiver.Z(qy5.p(vid.b(geoPoint, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.S, ug7Var2, 0);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia).document) != null) {
                this.U = new ok4(i3, ug7Var, document, str);
                this.I = !TextUtils.isEmpty(str) ? str : ug7.V0(messageMedia);
                if (ug7.O3(document)) {
                    this.b0 = true;
                    this.e = ug7.y1(document);
                    this.f = ug7.w1(document);
                    int i7 = 0;
                    while (true) {
                        if (i7 >= document.attributes.size()) {
                            d = 0.0d;
                            break;
                        }
                        TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i7);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                            d = documentAttribute.duration;
                            break;
                        }
                        i7++;
                    }
                    if (ug7.b3(document)) {
                        TLRPC.PhotoSize x3 = kj4.x(document.thumbs, cm.M(22.0f), true, null, false);
                        radialProgress2.i(kj4.x(document.thumbs, cm.M(44.0f), true, x3, true), x3, document, this.L);
                    } else {
                        String t0 = ug7.t0(document, true);
                        if (TextUtils.isEmpty(t0)) {
                            radialProgress2.h(null, null, null);
                        } else {
                            radialProgress2.g(t0);
                        }
                    }
                    this.M = d;
                    this.h = cm.l0(j() ? MediaController.x().y0.i0 : 0, (int) this.M);
                    z3 = true;
                } else if (ug7.P4(document)) {
                    this.N = (int) Math.max(1L, Math.round(ug7.H0(document)));
                    this.K = true;
                    TLRPC.PhotoSize x4 = kj4.x(document.thumbs, cm.a1(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize x5 = kj4.x(document.thumbs, (int) (f3 / cm.p), false, x4, false);
                    qy5 c2 = qy5.c(x4, document);
                    qy5 c3 = qy5.c(x5, document);
                    int i8 = (int) (f3 / cm.p);
                    if (x4 != null) {
                        int i9 = x4.w;
                        this.Y = i9;
                        int i10 = x4.h;
                        this.Z = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String o2 = nk4.o(i8, i2, "_");
                            z3 = true;
                            imageReceiver.X(null, o2, c2, o2, c3, o2, null, 0L, null, ug7Var2, 0);
                        }
                        i2 = i8;
                        String o22 = nk4.o(i8, i2, "_");
                        z3 = true;
                        imageReceiver.X(null, o22, c2, o22, c3, o22, null, 0L, null, ug7Var2, 0);
                    } else {
                        if (x5 != null) {
                            int i11 = x5.w;
                            this.Y = i11;
                            int i12 = x5.h;
                            this.Z = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String o222 = nk4.o(i8, i2, "_");
                                z3 = true;
                                imageReceiver.X(null, o222, c2, o222, c3, o222, null, 0L, null, ug7Var2, 0);
                            }
                        }
                        i2 = i8;
                        String o2222 = nk4.o(i8, i2, "_");
                        z3 = true;
                        imageReceiver.X(null, o2222, c2, o2222, c3, o2222, null, 0L, null, ug7Var2, 0);
                    }
                } else {
                    z3 = true;
                    this.a0 = true;
                    this.e = kj4.C(document);
                    String str3 = cm.j0(document.size, false, false) + " " + kj4.B(document);
                    this.h = str3;
                    this.f = str3;
                }
                d(z3);
                z2 = z3;
            }
            this.W = z2;
            if (!z2) {
                imageReceiver.f();
            }
            if (!TextUtils.equals(str2, this.I)) {
                if (!TextUtils.isEmpty(str2)) {
                    bw3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.I)) {
                    bw3.q(i3).a(this.I, null, this);
                }
            }
            if (!this.b0) {
                radialProgress2.h(null, null, null);
                m(4, false);
            }
            p(z);
        }
        z2 = false;
        this.W = z2;
        if (!z2) {
        }
        if (!TextUtils.equals(str2, this.I)) {
        }
        if (!this.b0) {
        }
        p(z);
    }

    public final void p(boolean z) {
        int i;
        if (!this.b0 || this.L == null) {
            return;
        }
        ug7 ug7Var = MediaController.x().y0;
        boolean j = j();
        this.a.a(j, z);
        if (ug7Var == null || !j) {
            i = 0;
        } else {
            i = ug7Var.i0;
            jfa jfaVar = this.O;
            if (!jfaVar.e) {
                jfaVar.g(ug7Var.b0);
                jfaVar.q = ug7Var.g0;
            }
            jfaVar.i(ug7Var);
        }
        if (this.k0 != i) {
            this.k0 = i;
            this.h = cm.l0(i, (int) this.M);
            d(true);
            this.d.invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.g0 = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
