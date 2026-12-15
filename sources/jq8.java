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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jq8 extends Drawable implements jt3, r7a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public db7 I;
    public double J;
    public int K;
    public final s7a L;
    public float M;
    public float N;
    public nqb O;
    public tl2 P;
    public Drawable Q;
    public zg4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final on0 a;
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
    public xub n;
    public xub r;
    public xub s;
    public xub w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = uv7.d4;

    public jq8(int i, ViewGroup viewGroup, cyb cybVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(bm.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, cybVar);
        this.d = viewGroup;
        s7a s7aVar = new s7a(viewGroup);
        this.L = s7aVar;
        s7aVar.h = this;
        this.a = new on0(180L, viewGroup, vo.a);
        this.e0 = lt3.q(i).k();
    }

    @Override // jt3
    public final void C(boolean z) {
        c();
    }

    @Override // jt3
    public final void O(String str) {
        c();
    }

    public final void a() {
        this.b.I();
        this.y.d();
    }

    public final void b(boolean z) {
        xub xubVar = this.n;
        if (xubVar != null) {
            xubVar.m(gyb.v0(null, z ? gyb.qc : gyb.oe, false));
        }
        this.x.setColor(1711276032);
        xub xubVar2 = this.w;
        if (xubVar2 != null) {
            xubVar2.m(-1);
        }
        nqb nqbVar = this.O;
        if (nqbVar != null) {
            nqbVar.m = z ? gyb.Ac : gyb.bf;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.f(gyb.We, gyb.Xe, gyb.Ye, gyb.Ze);
            return;
        }
        s7a s7aVar = this.L;
        if (z) {
            int v0 = gyb.v0(null, gyb.hc, false);
            int v02 = gyb.v0(null, gyb.ic, false);
            int i = gyb.kc;
            s7aVar.f(v0, v02, gyb.v0(null, i, false), gyb.v0(null, i, false), gyb.v0(null, gyb.jc, false));
            radialProgress2.f(gyb.yc, gyb.zc, gyb.Ab, gyb.Bb);
            return;
        }
        radialProgress2.f(gyb.Te, gyb.Ue, gyb.fd, gyb.gd);
        int v03 = gyb.v0(null, gyb.fe, false);
        int v04 = gyb.v0(null, gyb.ge, false);
        int i2 = gyb.ie;
        s7aVar.f(v03, v04, gyb.v0(null, i2, false), gyb.v0(null, i2, false), gyb.v0(null, gyb.he, false));
    }

    public final void c() {
        zg4 zg4Var = this.R;
        if (zg4Var != null) {
            zg4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - bm.M(this.E ? 64.0f : 72.0f);
        if (this.a0 != width || z) {
            this.a0 = width;
            String str = this.e;
            if (str != null) {
                xub xubVar = this.n;
                if (xubVar == null) {
                    xubVar = new xub(str, 15.0f, bm.o());
                    this.n = xubVar;
                }
                xubVar.p(TextUtils.ellipsize(this.e, xubVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                xub xubVar2 = this.r;
                if (xubVar2 == null) {
                    xubVar2 = new xub(str2, 14.0f, null);
                    this.r = xubVar2;
                }
                xubVar2.p(TextUtils.ellipsize(this.f, xubVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                xub xubVar3 = this.s;
                if (xubVar3 == null) {
                    xubVar3 = new xub(str3, 12.0f, null);
                    this.s = xubVar3;
                }
                xubVar3.p(TextUtils.ellipsize(this.h, xubVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new xub(bm.h0(this.K, true, false), 12.0f, null);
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
            int M = i2 + (z2 ? 0 : bm.M(8.0f));
            int M2 = bounds.top + (z2 ? 0 : bm.M(3.0f));
            int M3 = this.Y ? 0 : bm.M(3.0f);
            xub xubVar = this.n;
            if (xubVar != null) {
                xubVar.e(canvas, bm.M(56.0f) + M, bm.M(15.0f) + M2 + M3);
            }
            if (this.Y) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = M2 + M3;
                    canvas.scale(f2, f2, bm.M(56.0f) + M, bm.M(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, bm.M(56.0f) + M, bm.M(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    s7a s7aVar = this.L;
                    s7aVar.t = f;
                    s7aVar.h(ft8.C(56.0f, M, bounds.right), bm.M(30.0f));
                    canvas.save();
                    float M4 = bm.M(45.0f) + M;
                    this.M = M4;
                    float M5 = bm.M(21.0f) + M2 + M3;
                    this.N = M5;
                    canvas.translate(M4, M5);
                    s7aVar.b(canvas);
                    canvas.restore();
                }
            }
            xub xubVar2 = this.s;
            if (xubVar2 != null) {
                xubVar2.e(canvas, bm.M(56.0f) + M, bm.M((this.Y ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = bm.M(2.0f) + M;
            this.b0 = M6;
            int M7 = bm.M(5.0f) + M2;
            this.c0 = M7;
            radialProgress2.o(M6, M7, bm.M(44.0f) + bm.M(2.0f) + M, bm.M(44.0f) + bm.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.d0 / 255.0f);
            imageReceiver.j0(bounds);
            imageReceiver.h(canvas, null);
            if (this.Z && (drawable = this.Q) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.Q.getIntrinsicHeight() * 0.8f);
                int y = (int) ds1.y(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - f73.k.getInterpolation(imageReceiver.i1)) * bm.M(16.0f)));
                this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                this.Q.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
                this.Q.draw(canvas);
            }
            radialProgress2.o(bounds.centerX() - bm.M(22.0f), bounds.centerY() - bm.M(22.0f), bm.M(22.0f) + bounds.centerX(), bm.M(22.0f) + bounds.centerY());
            if (this.H && this.w != null) {
                canvas.drawRoundRect(bm.M(6.0f) + bounds.left, bm.M(6.0f) + bounds.top, bounds.left + this.w.c + bm.M(18.0f), bm.M(23.0f) + bounds.top, bm.M(8.5f), bm.M(8.5f), this.x);
                this.w.e(canvas, bm.M(12.0f) + bounds.left, bm.M(15.0f) + bounds.top);
            }
        }
        if (this.Z) {
            return;
        }
        db7 db7Var = this.I;
        if (db7Var == null || !db7Var.p4()) {
            zg4 zg4Var = this.R;
            if (zg4Var == null || !zg4Var.g) {
                if (this.Y) {
                    if (zg4Var != null && zg4Var.f) {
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
        } else if (ut5.z().t(this.G) == null) {
            radialProgress2.n(true, 1.0f);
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
            return !MediaController.y().G() ? 1 : 0;
        }
        if (this.H || z) {
            return 0;
        }
        if (!this.X) {
            return 4;
        }
        zg4 zg4Var = this.R;
        return (zg4Var == null || !zg4Var.f) ? 2 : 5;
    }

    @Override // r7a
    public final void f(float f) {
        if (j()) {
            MediaController.y().f0(MediaController.y().v0, f);
            p(true);
        }
    }

    public final int g(int i) {
        if (this.Y) {
            return bm.M(63.0f);
        }
        if (this.X) {
            return bm.M(56.0f);
        }
        int i2 = this.V;
        if (i2 == 0) {
            return bm.M(100.0f);
        }
        return Math.min(Math.round((i / i2) * this.W), this.E ? (i << 2) / 5 : (i * 5) / 4);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.d0;
    }

    @Override // jt3
    public final int getObserverTag() {
        return this.e0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // r7a
    public final void h(float f) {
        if (j()) {
            db7 db7Var = MediaController.y().v0;
            db7Var.b0 = f;
            db7Var.i0 = (int) (db7Var.M0() * f);
            p(true);
        }
    }

    @Override // jt3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        zg4 zg4Var = this.R;
        if (zg4Var != null) {
            zg4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    public final boolean j() {
        return this.Y && MediaController.y().H(this.I) && MediaController.y().v0 != null && MediaController.y().v0.m0 == this.E;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.Y || this.g0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = bm.M(36.0f);
            int M2 = bm.M(27.0f);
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
                zg4 zg4Var = this.R;
                if (zg4Var != null) {
                    TLRPC.Document document = zg4Var.b;
                    int i2 = zg4Var.a;
                    if (zg4Var.g) {
                        xf4.H(i2).g(document);
                        zg4Var.a();
                    } else if (!zg4Var.f) {
                        xf4.H(i2).Z(document, zg4Var.d, 2, 0);
                        zg4Var.a();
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

    @Override // jt3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        zg4 zg4Var = this.R;
        if (zg4Var != null) {
            zg4Var.a();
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
            this.y.j(i, true, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(db7 db7Var, TLRPC.MessageMedia messageMedia, db7 db7Var2, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.F;
        this.V = 0;
        this.W = 0;
        this.I = db7Var;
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
                TLRPC.PhotoSize x = xf4.x(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize x2 = xf4.x(photo.sizes, bm.a1(false), true, x, true);
                if (x2 != null) {
                    int i4 = x2.w;
                    this.V = i4;
                    int i5 = x2.h;
                    this.W = i5;
                    Locale locale = Locale.US;
                    float f = bm.p;
                    String m = jo4.m((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = m.concat("_b");
                    this.F = !TextUtils.isEmpty(str) ? str : db7.V0(messageMedia);
                    z3 = true;
                    imageReceiver.Z(vt5.f(x2, photo), m, vt5.f(x, photo), concat, null, x2.size, null, db7Var2, 1);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                z3 = true;
                if (messageMedia.geo != null) {
                    if (this.O == null) {
                        nqb c = ls3.c((gyb.I.o() ? 3 : 6) * 0.12f, gyb.Ac);
                        this.O = c;
                        c.t = true;
                        this.P = new tl2(c);
                    }
                    if (this.Q == null) {
                        this.Q = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.Z = true;
                    this.V = i;
                    int i6 = (i * 9) / 16;
                    this.W = i6;
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    float f2 = bm.p;
                    imageReceiver.a0(vt5.p(p8d.b(geoPoint, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.P, db7Var2, 0);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia).document) != null) {
                this.R = new zg4(i3, db7Var, document, str);
                this.F = !TextUtils.isEmpty(str) ? str : db7.V0(messageMedia);
                if (db7.L3(document)) {
                    this.Y = true;
                    this.e = db7.y1(document);
                    this.f = db7.w1(document);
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
                    if (db7.Y2(document)) {
                        TLRPC.PhotoSize x3 = xf4.x(document.thumbs, bm.M(22.0f), true, null, false);
                        radialProgress2.i(xf4.x(document.thumbs, bm.M(44.0f), true, x3, true), x3, document, this.I);
                    } else {
                        String t0 = db7.t0(document, true);
                        if (TextUtils.isEmpty(t0)) {
                            radialProgress2.h(null, null, null);
                        } else {
                            radialProgress2.g(t0);
                        }
                    }
                    this.J = d;
                    this.h = bm.l0(j() ? MediaController.y().v0.i0 : 0, (int) this.J);
                    z3 = true;
                } else if (db7.M4(document)) {
                    this.K = (int) Math.max(1L, Math.round(db7.H0(document)));
                    this.H = true;
                    TLRPC.PhotoSize x4 = xf4.x(document.thumbs, bm.a1(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize x5 = xf4.x(document.thumbs, (int) (f3 / bm.p), false, x4, false);
                    vt5 c2 = vt5.c(x4, document);
                    vt5 c3 = vt5.c(x5, document);
                    int i8 = (int) (f3 / bm.p);
                    if (x4 != null) {
                        int i9 = x4.w;
                        this.V = i9;
                        int i10 = x4.h;
                        this.W = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String m2 = jo4.m(i8, i2, "_");
                            z3 = true;
                            imageReceiver.Y(null, m2, c2, m2, c3, m2, null, 0L, null, db7Var2, 0);
                        }
                        i2 = i8;
                        String m22 = jo4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, m22, c2, m22, c3, m22, null, 0L, null, db7Var2, 0);
                    } else {
                        if (x5 != null) {
                            int i11 = x5.w;
                            this.V = i11;
                            int i12 = x5.h;
                            this.W = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String m222 = jo4.m(i8, i2, "_");
                                z3 = true;
                                imageReceiver.Y(null, m222, c2, m222, c3, m222, null, 0L, null, db7Var2, 0);
                            }
                        }
                        i2 = i8;
                        String m2222 = jo4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, m2222, c2, m2222, c3, m2222, null, 0L, null, db7Var2, 0);
                    }
                } else {
                    z3 = true;
                    this.X = true;
                    this.e = xf4.C(document);
                    String str3 = bm.j0(document.size, false, false) + " " + xf4.B(document);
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
                    lt3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.F)) {
                    lt3.q(i3).a(this.F, null, this);
                }
            }
            if (!this.Y) {
                radialProgress2.h(null, null, null);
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
        db7 db7Var = MediaController.y().v0;
        boolean j = j();
        this.a.a(j, z);
        if (db7Var == null || !j) {
            i = 0;
        } else {
            i = db7Var.i0;
            s7a s7aVar = this.L;
            if (!s7aVar.e) {
                s7aVar.g(db7Var.b0);
                s7aVar.q = db7Var.g0;
            }
            s7aVar.i(db7Var);
        }
        if (this.h0 != i) {
            this.h0 = i;
            this.h = bm.l0(i, (int) this.J);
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
