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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bm8 extends Drawable implements rr3, k3a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public a87 I;
    public double J;
    public int K;
    public final l3a L;
    public float M;
    public float N;
    public ilb O;
    public lk2 P;
    public Drawable Q;
    public we4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final qm0 a;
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
    public spb n;
    public spb r;
    public spb s;
    public spb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = nr7.d4;

    public bm8(int i, ViewGroup viewGroup, ysb ysbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(gl.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, ysbVar);
        this.d = viewGroup;
        l3a l3aVar = new l3a(viewGroup);
        this.L = l3aVar;
        l3aVar.h = this;
        this.a = new qm0(180L, viewGroup, tn.a);
        this.e0 = tr3.q(i).k();
    }

    @Override // rr3
    public final void B(boolean z) {
        c();
    }

    @Override // rr3
    public final void N(String str) {
        c();
    }

    public final void a() {
        this.b.I();
        this.y.e();
    }

    public final void b(boolean z) {
        spb spbVar = this.n;
        if (spbVar != null) {
            spbVar.m(ctb.w0(null, z ? ctb.wc : ctb.ue, false));
        }
        this.x.setColor(1711276032);
        spb spbVar2 = this.w;
        if (spbVar2 != null) {
            spbVar2.m(-1);
        }
        ilb ilbVar = this.O;
        if (ilbVar != null) {
            ilbVar.m = z ? ctb.Gc : ctb.hf;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(ctb.cf, ctb.df, ctb.ef, ctb.ff);
            return;
        }
        l3a l3aVar = this.L;
        if (z) {
            int w0 = ctb.w0(null, ctb.nc, false);
            int w02 = ctb.w0(null, ctb.oc, false);
            int i = ctb.qc;
            l3aVar.f(w0, w02, ctb.w0(null, i, false), ctb.w0(null, i, false), ctb.w0(null, ctb.pc, false));
            radialProgress2.g(ctb.Ec, ctb.Fc, ctb.Gb, ctb.Hb);
            return;
        }
        radialProgress2.g(ctb.Ze, ctb.af, ctb.ld, ctb.md);
        int w03 = ctb.w0(null, ctb.le, false);
        int w04 = ctb.w0(null, ctb.me, false);
        int i2 = ctb.oe;
        l3aVar.f(w03, w04, ctb.w0(null, i2, false), ctb.w0(null, i2, false), ctb.w0(null, ctb.ne, false));
    }

    public final void c() {
        we4 we4Var = this.R;
        if (we4Var != null) {
            we4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - gl.M(this.E ? 64.0f : 72.0f);
        if (this.a0 != width || z) {
            this.a0 = width;
            String str = this.e;
            if (str != null) {
                spb spbVar = this.n;
                if (spbVar == null) {
                    spbVar = new spb(str, 15.0f, gl.o());
                    this.n = spbVar;
                }
                spbVar.p(TextUtils.ellipsize(this.e, spbVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                spb spbVar2 = this.r;
                if (spbVar2 == null) {
                    spbVar2 = new spb(str2, 14.0f, null);
                    this.r = spbVar2;
                }
                spbVar2.p(TextUtils.ellipsize(this.f, spbVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                spb spbVar3 = this.s;
                if (spbVar3 == null) {
                    spbVar3 = new spb(str3, 12.0f, null);
                    this.s = spbVar3;
                }
                spbVar3.p(TextUtils.ellipsize(this.h, spbVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new spb(gl.h0(this.K, true, false), 12.0f, null);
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
            int M = i2 + (z2 ? 0 : gl.M(8.0f));
            int M2 = bounds.top + (z2 ? 0 : gl.M(3.0f));
            int M3 = this.Y ? 0 : gl.M(3.0f);
            spb spbVar = this.n;
            if (spbVar != null) {
                spbVar.e(canvas, gl.M(56.0f) + M, gl.M(15.0f) + M2 + M3);
            }
            if (this.Y) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = M2 + M3;
                    canvas.scale(f2, f2, gl.M(56.0f) + M, gl.M(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, gl.M(56.0f) + M, gl.M(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    l3a l3aVar = this.L;
                    l3aVar.t = f;
                    l3aVar.h(yo8.B(56.0f, M, bounds.right), gl.M(30.0f));
                    canvas.save();
                    float M4 = gl.M(45.0f) + M;
                    this.M = M4;
                    float M5 = gl.M(21.0f) + M2 + M3;
                    this.N = M5;
                    canvas.translate(M4, M5);
                    l3aVar.b(canvas);
                    canvas.restore();
                }
            }
            spb spbVar2 = this.s;
            if (spbVar2 != null) {
                spbVar2.e(canvas, gl.M(56.0f) + M, gl.M((this.Y ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = gl.M(2.0f) + M;
            this.b0 = M6;
            int M7 = gl.M(5.0f) + M2;
            this.c0 = M7;
            radialProgress2.p(M6, M7, gl.M(44.0f) + gl.M(2.0f) + M, gl.M(44.0f) + gl.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.d0 / 255.0f);
            imageReceiver.j0(bounds);
            imageReceiver.h(canvas, null);
            if (this.Z && (drawable = this.Q) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.Q.getIntrinsicHeight() * 0.8f);
                int z3 = (int) pp1.z(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - q53.k.getInterpolation(imageReceiver.i1)) * gl.M(16.0f)));
                this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                this.Q.setBounds(z3, interpolation, intrinsicWidth + z3, intrinsicHeight + interpolation);
                this.Q.draw(canvas);
            }
            radialProgress2.p(bounds.centerX() - gl.M(22.0f), bounds.centerY() - gl.M(22.0f), gl.M(22.0f) + bounds.centerX(), gl.M(22.0f) + bounds.centerY());
            if (this.H && this.w != null) {
                canvas.drawRoundRect(gl.M(6.0f) + bounds.left, gl.M(6.0f) + bounds.top, bounds.left + this.w.c + gl.M(18.0f), gl.M(23.0f) + bounds.top, gl.M(8.5f), gl.M(8.5f), this.x);
                this.w.e(canvas, gl.M(12.0f) + bounds.left, gl.M(15.0f) + bounds.top);
            }
        }
        if (this.Z) {
            return;
        }
        a87 a87Var = this.I;
        if (a87Var == null || !a87Var.n4()) {
            we4 we4Var = this.R;
            if (we4Var == null || !we4Var.g) {
                if (this.Y) {
                    if (we4Var != null && we4Var.f) {
                        i = 4;
                    }
                    n(i, true);
                } else {
                    m(e());
                }
            } else if (this.Y) {
                n(3, true);
            } else {
                m(3);
            }
        } else if (iq5.z().t(this.G) == null) {
            radialProgress2.o(true, 1.0f);
            if (this.Y) {
                n(6, true);
            } else {
                m(6);
            }
        }
        if (this.Y) {
            m(e());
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
        we4 we4Var = this.R;
        return (we4Var == null || !we4Var.f) ? 2 : 5;
    }

    public final int f(int i) {
        if (this.Y) {
            return gl.M(63.0f);
        }
        if (this.X) {
            return gl.M(56.0f);
        }
        int i2 = this.V;
        if (i2 == 0) {
            return gl.M(100.0f);
        }
        return Math.min(Math.round((i / i2) * this.W), this.E ? (i << 2) / 5 : (i * 5) / 4);
    }

    @Override // k3a
    public final void g(float f) {
        if (j()) {
            MediaController.z().k0(MediaController.z().v0, f);
            p(true);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.d0;
    }

    @Override // rr3
    public final int getObserverTag() {
        return this.e0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // rr3
    public final void h(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        we4 we4Var = this.R;
        if (we4Var != null) {
            we4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            m(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    @Override // k3a
    public final void i(float f) {
        if (j()) {
            a87 a87Var = MediaController.z().v0;
            a87Var.b0 = f;
            a87Var.i0 = (int) (a87Var.L0() * f);
            p(true);
        }
    }

    public final boolean j() {
        return this.Y && MediaController.z().H(this.I) && MediaController.z().v0 != null && MediaController.z().v0.m0 == this.E;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.Y || this.g0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = gl.M(36.0f);
            int M2 = gl.M(27.0f);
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
                we4 we4Var = this.R;
                if (we4Var != null) {
                    TLRPC.Document document = we4Var.b;
                    int i2 = we4Var.a;
                    if (we4Var.g) {
                        vd4.H(i2).g(document);
                        we4Var.a();
                    } else if (!we4Var.f) {
                        vd4.H(i2).Z(document, we4Var.d, 2, 0);
                        we4Var.a();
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

    @Override // rr3
    public final void l(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        we4 we4Var = this.R;
        if (we4Var != null) {
            we4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            m(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    public final void m(int i) {
        if (this.f0 != i) {
            this.f0 = i;
            this.y.setIcon(i, true, true);
        }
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
    public final void o(a87 a87Var, TLRPC.MessageMedia messageMedia, Object obj, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.F;
        this.V = 0;
        this.W = 0;
        this.I = a87Var;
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
                TLRPC.PhotoSize x = vd4.x(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize x2 = vd4.x(photo.sizes, gl.Z0(false), true, x, true);
                if (x2 != null) {
                    int i4 = x2.w;
                    this.V = i4;
                    int i5 = x2.h;
                    this.W = i5;
                    Locale locale = Locale.US;
                    float f = gl.p;
                    String n = of4.n((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = n.concat("_b");
                    this.F = !TextUtils.isEmpty(str) ? str : a87.U0(messageMedia);
                    z3 = true;
                    imageReceiver.Z(jq5.f(x2, photo), n, jq5.f(x, photo), concat, null, x2.size, null, obj, 1);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                z3 = true;
                if (messageMedia.geo != null) {
                    if (this.O == null) {
                        ilb c = sq3.c((ctb.I.o() ? 3 : 6) * 0.12f, ctb.Gc);
                        this.O = c;
                        c.t = true;
                        this.P = new lk2(c);
                    }
                    if (this.Q == null) {
                        this.Q = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.Z = true;
                    this.V = i;
                    int i6 = (i * 9) / 16;
                    this.W = i6;
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    float f2 = gl.p;
                    imageReceiver.a0(jq5.p(b3d.b(geoPoint, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.P, obj, 0);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia).document) != null) {
                this.R = new we4(i3, a87Var, document, str);
                this.F = !TextUtils.isEmpty(str) ? str : a87.U0(messageMedia);
                if (a87.J3(document)) {
                    this.Y = true;
                    this.e = a87.x1(document);
                    this.f = a87.v1(document);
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
                    if (a87.W2(document)) {
                        TLRPC.PhotoSize x3 = vd4.x(document.thumbs, gl.M(22.0f), true, null, false);
                        radialProgress2.j(vd4.x(document.thumbs, gl.M(44.0f), true, x3, true), x3, document, this.I);
                    } else {
                        String t0 = a87.t0(document, true);
                        if (TextUtils.isEmpty(t0)) {
                            radialProgress2.i(null, null, null);
                        } else {
                            radialProgress2.h(t0);
                        }
                    }
                    this.J = d;
                    this.h = gl.l0(j() ? MediaController.z().v0.i0 : 0, (int) this.J);
                    z3 = true;
                } else if (a87.J4(document)) {
                    this.K = (int) Math.max(1L, Math.round(a87.H0(document)));
                    this.H = true;
                    TLRPC.PhotoSize x4 = vd4.x(document.thumbs, gl.Z0(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize x5 = vd4.x(document.thumbs, (int) (f3 / gl.p), false, x4, false);
                    jq5 c2 = jq5.c(x4, document);
                    jq5 c3 = jq5.c(x5, document);
                    int i8 = (int) (f3 / gl.p);
                    if (x4 != null) {
                        int i9 = x4.w;
                        this.V = i9;
                        int i10 = x4.h;
                        this.W = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String n2 = of4.n(i8, i2, "_");
                            z3 = true;
                            imageReceiver.Y(null, n2, c2, n2, c3, n2, null, 0L, null, obj, 0);
                        }
                        i2 = i8;
                        String n22 = of4.n(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, n22, c2, n22, c3, n22, null, 0L, null, obj, 0);
                    } else {
                        if (x5 != null) {
                            int i11 = x5.w;
                            this.V = i11;
                            int i12 = x5.h;
                            this.W = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String n222 = of4.n(i8, i2, "_");
                                z3 = true;
                                imageReceiver.Y(null, n222, c2, n222, c3, n222, null, 0L, null, obj, 0);
                            }
                        }
                        i2 = i8;
                        String n2222 = of4.n(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, n2222, c2, n2222, c3, n2222, null, 0L, null, obj, 0);
                    }
                } else {
                    z3 = true;
                    this.X = true;
                    this.e = vd4.C(document);
                    String str3 = gl.j0(document.size, false, false) + " " + vd4.B(document);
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
                    tr3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.F)) {
                    tr3.q(i3).a(this.F, null, this);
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
        a87 a87Var = MediaController.z().v0;
        boolean j = j();
        this.a.a(j, z);
        if (a87Var == null || !j) {
            i = 0;
        } else {
            i = a87Var.i0;
            l3a l3aVar = this.L;
            if (!l3aVar.e) {
                l3aVar.g(a87Var.b0);
                l3aVar.q = a87Var.g0;
            }
            l3aVar.i(a87Var);
        }
        if (this.h0 != i) {
            this.h0 = i;
            this.h = gl.l0(i, (int) this.J);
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
