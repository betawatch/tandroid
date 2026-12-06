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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class go8 extends Drawable implements qs3, t5a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public k97 I;
    public double J;
    public int K;
    public final u5a L;
    public float M;
    public float N;
    public xnb O;
    public dl2 P;
    public Drawable Q;
    public fg4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final in0 a;
    public final ImageReceiver b;
    public int b0;
    public final int c;
    public int c0;
    public final ViewGroup d;
    public String e;
    public final int e0;
    public String f;
    public int f0;
    public byte g0;
    public String h;
    public int h0;
    public hsb n;
    public hsb r;
    public hsb s;
    public hsb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = yt7.d4;

    public go8(int i, ViewGroup viewGroup, nvb nvbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(ul.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, nvbVar);
        this.d = viewGroup;
        u5a u5aVar = new u5a(viewGroup);
        this.L = u5aVar;
        u5aVar.h = this;
        this.a = new in0(180L, viewGroup, no.a);
        this.e0 = ss3.q(i).k();
    }

    @Override // qs3
    public final void C(boolean z) {
        c();
    }

    @Override // qs3
    public final void O(String str) {
        c();
    }

    public final void a() {
        this.b.I();
        this.y.e();
    }

    public final void b(boolean z) {
        hsb hsbVar = this.n;
        if (hsbVar != null) {
            hsbVar.m(svb.x0(null, z ? svb.wc : svb.ue, false));
        }
        this.x.setColor(1711276032);
        hsb hsbVar2 = this.w;
        if (hsbVar2 != null) {
            hsbVar2.m(-1);
        }
        xnb xnbVar = this.O;
        if (xnbVar != null) {
            xnbVar.m = z ? svb.Gc : svb.hf;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(svb.cf, svb.df, svb.ef, svb.ff);
            return;
        }
        u5a u5aVar = this.L;
        if (z) {
            int x0 = svb.x0(null, svb.nc, false);
            int x02 = svb.x0(null, svb.oc, false);
            int i = svb.qc;
            u5aVar.f(x0, x02, svb.x0(null, i, false), svb.x0(null, i, false), svb.x0(null, svb.pc, false));
            radialProgress2.g(svb.Ec, svb.Fc, svb.Gb, svb.Hb);
            return;
        }
        radialProgress2.g(svb.Ze, svb.af, svb.ld, svb.md);
        int x03 = svb.x0(null, svb.le, false);
        int x04 = svb.x0(null, svb.me, false);
        int i2 = svb.oe;
        u5aVar.f(x03, x04, svb.x0(null, i2, false), svb.x0(null, i2, false), svb.x0(null, svb.ne, false));
    }

    public final void c() {
        fg4 fg4Var = this.R;
        if (fg4Var != null) {
            fg4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - ul.M(this.E ? 64.0f : 72.0f);
        if (this.a0 != width || z) {
            this.a0 = width;
            String str = this.e;
            if (str != null) {
                hsb hsbVar = this.n;
                if (hsbVar == null) {
                    hsbVar = new hsb(str, 15.0f, ul.o());
                    this.n = hsbVar;
                }
                hsbVar.p(TextUtils.ellipsize(this.e, hsbVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                hsb hsbVar2 = this.r;
                if (hsbVar2 == null) {
                    hsbVar2 = new hsb(str2, 14.0f, null);
                    this.r = hsbVar2;
                }
                hsbVar2.p(TextUtils.ellipsize(this.f, hsbVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                hsb hsbVar3 = this.s;
                if (hsbVar3 == null) {
                    hsbVar3 = new hsb(str3, 12.0f, null);
                    this.s = hsbVar3;
                }
                hsbVar3.p(TextUtils.ellipsize(this.h, hsbVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new hsb(ul.h0(this.K, true, false), 12.0f, null);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable;
        Rect bounds = getBounds();
        if (this.d0 == 0 || bounds.isEmpty()) {
            return;
        }
        d(false);
        boolean z = this.X;
        int i = 2;
        RadialProgress2 radialProgress2 = this.y;
        if (z || this.Y) {
            int i2 = bounds.left;
            boolean z2 = this.E;
            int M = i2 + (z2 ? 0 : ul.M(8.0f));
            int M2 = bounds.top + (z2 ? 0 : ul.M(3.0f));
            int M3 = this.Y ? 0 : ul.M(3.0f);
            hsb hsbVar = this.n;
            if (hsbVar != null) {
                hsbVar.e(canvas, ul.M(56.0f) + M, ul.M(15.0f) + M2 + M3);
            }
            if (this.Y) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = M2 + M3;
                    canvas.scale(f2, f2, ul.M(56.0f) + M, ul.M(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, ul.M(56.0f) + M, ul.M(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    u5a u5aVar = this.L;
                    u5aVar.t = f;
                    u5aVar.h(er8.D(56.0f, M, bounds.right), ul.M(30.0f));
                    canvas.save();
                    float M4 = ul.M(45.0f) + M;
                    this.M = M4;
                    float M5 = ul.M(21.0f) + M2 + M3;
                    this.N = M5;
                    canvas.translate(M4, M5);
                    u5aVar.b(canvas);
                    canvas.restore();
                }
            }
            hsb hsbVar2 = this.s;
            if (hsbVar2 != null) {
                hsbVar2.e(canvas, ul.M(56.0f) + M, ul.M((this.Y ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = ul.M(2.0f) + M;
            this.b0 = M6;
            int M7 = ul.M(5.0f) + M2;
            this.c0 = M7;
            radialProgress2.p(M6, M7, ul.M(44.0f) + ul.M(2.0f) + M, ul.M(44.0f) + ul.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.d0 / 255.0f);
            imageReceiver.j0(bounds);
            imageReceiver.h(canvas, null);
            if (this.Z && (drawable = this.Q) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.Q.getIntrinsicHeight() * 0.8f);
                int y = (int) iq1.y(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - n63.k.getInterpolation(imageReceiver.i1)) * ul.M(16.0f)));
                this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                this.Q.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
                this.Q.draw(canvas);
            }
            radialProgress2.p(bounds.centerX() - ul.M(22.0f), bounds.centerY() - ul.M(22.0f), ul.M(22.0f) + bounds.centerX(), ul.M(22.0f) + bounds.centerY());
            if (this.H && this.w != null) {
                canvas.drawRoundRect(ul.M(6.0f) + bounds.left, ul.M(6.0f) + bounds.top, bounds.left + this.w.c + ul.M(18.0f), ul.M(23.0f) + bounds.top, ul.M(8.5f), ul.M(8.5f), this.x);
                this.w.e(canvas, ul.M(12.0f) + bounds.left, ul.M(15.0f) + bounds.top);
            }
        }
        if (this.Z) {
            return;
        }
        k97 k97Var = this.I;
        if (k97Var == null || !k97Var.o4()) {
            fg4 fg4Var = this.R;
            if (fg4Var == null || !fg4Var.g) {
                if (this.Y) {
                    if (fg4Var != null && fg4Var.f) {
                        i = 4;
                    }
                    n(i, true);
                } else {
                    l(e());
                }
            } else if (this.Y) {
                n(3, true);
            } else {
                l(3);
            }
        } else if (rr5.z().t(this.G) == null) {
            radialProgress2.o(true, 1.0f);
            if (this.Y) {
                n(6, true);
            } else {
                l(6);
            }
        }
        if (this.Y) {
            l(e());
        }
        radialProgress2.draw(canvas);
    }

    public final int e() {
        boolean z = this.Y;
        if (z && this.a.f) {
            return !MediaController.z().G() ? 1 : 0;
        }
        if (this.H || z) {
            return 0;
        }
        if (!this.X) {
            return 4;
        }
        fg4 fg4Var = this.R;
        return (fg4Var == null || !fg4Var.f) ? 2 : 5;
    }

    @Override // t5a
    public final void f(float f) {
        if (j()) {
            MediaController.z().k0(MediaController.z().v0, f);
            p(true);
        }
    }

    @Override // t5a
    public final void g(float f) {
        if (j()) {
            k97 k97Var = MediaController.z().v0;
            k97Var.b0 = f;
            k97Var.i0 = (int) (k97Var.M0() * f);
            p(true);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.d0;
    }

    @Override // qs3
    public final int getObserverTag() {
        return this.e0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // qs3
    public final void h(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        fg4 fg4Var = this.R;
        if (fg4Var != null) {
            fg4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    public final int i(int i) {
        if (this.Y) {
            return ul.M(63.0f);
        }
        if (this.X) {
            return ul.M(56.0f);
        }
        int i2 = this.V;
        if (i2 == 0) {
            return ul.M(100.0f);
        }
        return Math.min(Math.round((i / i2) * this.W), this.E ? (i << 2) / 5 : (i * 5) / 4);
    }

    public final boolean j() {
        return this.Y && MediaController.z().H(this.I) && MediaController.z().v0 != null && MediaController.z().v0.m0 == this.E;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.Y || this.g0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = ul.M(36.0f);
            int M2 = ul.M(27.0f);
            if (f >= this.b0 + M2 && f <= r4 + M) {
                if (f2 >= this.c0 + M2 && f2 <= r7 + M) {
                    this.S = true;
                    return true;
                }
            }
        }
        boolean z = this.S;
        if (z) {
            if (i == 1) {
                fg4 fg4Var = this.R;
                if (fg4Var != null) {
                    TLRPC.Document document = fg4Var.b;
                    int i2 = fg4Var.a;
                    if (fg4Var.g) {
                        df4.H(i2).g(document);
                        fg4Var.a();
                    } else if (!fg4Var.f) {
                        df4.H(i2).Z(document, fg4Var.d, 2, 0);
                        fg4Var.a();
                    }
                    c();
                }
                this.S = false;
                return true;
            }
            if (i == 3) {
                this.S = false;
                return true;
            }
        }
        return z;
    }

    public final void l(int i) {
        if (this.f0 != i) {
            this.f0 = i;
            this.y.setIcon(i, true, true);
        }
    }

    @Override // qs3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        fg4 fg4Var = this.R;
        if (fg4Var != null) {
            fg4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(int i, boolean z) {
        if (this.g0 != i) {
            this.g0 = i;
            this.y.k(i, true, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(k97 k97Var, TLRPC.MessageMedia messageMedia, k97 k97Var2, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.F;
        this.V = 0;
        this.W = 0;
        this.I = k97Var;
        this.U = messageMedia;
        this.X = false;
        this.Y = false;
        this.H = false;
        this.Z = false;
        this.J = 0.0d;
        this.K = 0;
        this.G = str;
        this.F = null;
        this.R = null;
        int i3 = this.c;
        RadialProgress2 radialProgress2 = this.y;
        ImageReceiver imageReceiver = this.b;
        if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia).photo;
                TLRPC.PhotoSize x = df4.x(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize x2 = df4.x(photo.sizes, ul.Z0(false), true, x, true);
                if (x2 != null) {
                    int i4 = x2.w;
                    this.V = i4;
                    int i5 = x2.h;
                    this.W = i5;
                    Locale locale = Locale.US;
                    float f = ul.p;
                    String m = xg4.m((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = m.concat("_b");
                    this.F = !TextUtils.isEmpty(str) ? str : k97.V0(messageMedia);
                    z3 = true;
                    imageReceiver.Z(sr5.f(x2, photo), m, sr5.f(x, photo), concat, null, x2.size, null, k97Var2, 1);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                z3 = true;
                if (messageMedia.geo != null) {
                    if (this.O == null) {
                        xnb c = sr3.c((svb.I.o() ? 3 : 6) * 0.12f, svb.Gc);
                        this.O = c;
                        c.t = true;
                        this.P = new dl2(c);
                    }
                    if (this.Q == null) {
                        this.Q = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.Z = true;
                    this.V = i;
                    int i6 = (i * 9) / 16;
                    this.W = i6;
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    float f2 = ul.p;
                    imageReceiver.a0(sr5.p(x5d.b(geoPoint, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.P, k97Var2, 0);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia).document) != null) {
                this.R = new fg4(i3, k97Var, document, str);
                this.F = !TextUtils.isEmpty(str) ? str : k97.V0(messageMedia);
                if (k97.K3(document)) {
                    this.Y = true;
                    this.e = k97.y1(document);
                    this.f = k97.w1(document);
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
                    if (k97.X2(document)) {
                        TLRPC.PhotoSize x3 = df4.x(document.thumbs, ul.M(22.0f), true, null, false);
                        radialProgress2.j(df4.x(document.thumbs, ul.M(44.0f), true, x3, true), x3, document, this.I);
                    } else {
                        String t0 = k97.t0(document, true);
                        if (TextUtils.isEmpty(t0)) {
                            radialProgress2.i(null, null, null);
                        } else {
                            radialProgress2.h(t0);
                        }
                    }
                    this.J = d;
                    this.h = ul.l0(j() ? MediaController.z().v0.i0 : 0, (int) this.J);
                    z3 = true;
                } else if (k97.K4(document)) {
                    this.K = (int) Math.max(1L, Math.round(k97.H0(document)));
                    this.H = true;
                    TLRPC.PhotoSize x4 = df4.x(document.thumbs, ul.Z0(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize x5 = df4.x(document.thumbs, (int) (f3 / ul.p), false, x4, false);
                    sr5 c2 = sr5.c(x4, document);
                    sr5 c3 = sr5.c(x5, document);
                    int i8 = (int) (f3 / ul.p);
                    if (x4 != null) {
                        int i9 = x4.w;
                        this.V = i9;
                        int i10 = x4.h;
                        this.W = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String m2 = xg4.m(i8, i2, "_");
                            z3 = true;
                            imageReceiver.Y(null, m2, c2, m2, c3, m2, null, 0L, null, k97Var2, 0);
                        }
                        i2 = i8;
                        String m22 = xg4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, m22, c2, m22, c3, m22, null, 0L, null, k97Var2, 0);
                    } else {
                        if (x5 != null) {
                            int i11 = x5.w;
                            this.V = i11;
                            int i12 = x5.h;
                            this.W = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String m222 = xg4.m(i8, i2, "_");
                                z3 = true;
                                imageReceiver.Y(null, m222, c2, m222, c3, m222, null, 0L, null, k97Var2, 0);
                            }
                        }
                        i2 = i8;
                        String m2222 = xg4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, m2222, c2, m2222, c3, m2222, null, 0L, null, k97Var2, 0);
                    }
                } else {
                    z3 = true;
                    this.X = true;
                    this.e = df4.C(document);
                    String str3 = ul.j0(document.size, false, false) + " " + df4.B(document);
                    this.h = str3;
                    this.f = str3;
                }
                d(z3);
                z2 = z3;
            }
            this.T = z2;
            if (!z2) {
                imageReceiver.f();
            }
            if (!TextUtils.equals(str2, this.F)) {
                if (!TextUtils.isEmpty(str2)) {
                    ss3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.F)) {
                    ss3.q(i3).a(this.F, null, this);
                }
            }
            if (!this.Y) {
                radialProgress2.i(null, null, null);
                n(4, false);
            }
            p(z);
        }
        z2 = false;
        this.T = z2;
        if (!z2) {
        }
        if (!TextUtils.equals(str2, this.F)) {
        }
        if (!this.Y) {
        }
        p(z);
    }

    public final void p(boolean z) {
        int i;
        if (!this.Y || this.I == null) {
            return;
        }
        k97 k97Var = MediaController.z().v0;
        boolean j = j();
        this.a.a(j, z);
        if (k97Var == null || !j) {
            i = 0;
        } else {
            i = k97Var.i0;
            u5a u5aVar = this.L;
            if (!u5aVar.e) {
                u5aVar.g(k97Var.b0);
                u5aVar.q = k97Var.g0;
            }
            u5aVar.i(k97Var);
        }
        if (this.h0 != i) {
            this.h0 = i;
            this.h = ul.l0(i, (int) this.J);
            d(true);
            this.d.invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d0 = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
