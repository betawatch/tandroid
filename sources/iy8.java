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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iy8 extends Drawable implements ax3, rga {
    public final boolean H;
    public String I;
    public String J;
    public boolean K;
    public vh7 L;
    public double M;
    public int N;
    public final sga O;
    public float P;
    public float Q;
    public j0c R;
    public rn2 S;
    public Drawable T;
    public ll4 U;
    public boolean V;
    public boolean W;
    public TLRPC.MessageMedia X;
    public int Y;
    public int Z;
    public final bp0 a;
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
    public eod n;
    public eod r;
    public eod s;
    public eod w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int d0 = 0;
    public int g0 = e38.d4;

    public iy8(int i, ViewGroup viewGroup, krd krdVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.p0(an.M(6.0f));
        this.c = i;
        this.H = z;
        this.y = new RadialProgress2(viewGroup, krdVar);
        this.d = viewGroup;
        sga sgaVar = new sga(viewGroup);
        this.O = sgaVar;
        sgaVar.h = this;
        this.a = new bp0(180L, viewGroup, up.a);
        this.h0 = cx3.q(i).k();
    }

    @Override // ax3
    public final void F(boolean z) {
        c();
    }

    @Override // rga
    public final void H0(float f) {
        if (g()) {
            vh7 vh7Var = MediaController.x().y0;
            vh7Var.b0 = f;
            vh7Var.i0 = (int) (vh7Var.P0() * f);
            m(true);
        }
    }

    @Override // ax3
    public final void S(String str) {
        c();
    }

    @Override // rga
    public final void Y(float f) {
        if (g()) {
            MediaController.x().f0(MediaController.x().y0, f);
            m(true);
        }
    }

    public final void a() {
        this.b.H();
        this.y.d();
    }

    public final void b(boolean z) {
        eod eodVar = this.n;
        if (eodVar != null) {
            eodVar.m(ord.v0(null, z ? ord.qc : ord.oe, false));
        }
        this.x.setColor(1711276032);
        eod eodVar2 = this.w;
        if (eodVar2 != null) {
            eodVar2.m(-1);
        }
        j0c j0cVar = this.R;
        if (j0cVar != null) {
            j0cVar.l = z ? ord.Ac : ord.bf;
        }
        boolean z2 = this.b0;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.a0) {
            radialProgress2.f(ord.We, ord.Xe, ord.Ye, ord.Ze);
            return;
        }
        sga sgaVar = this.O;
        if (z) {
            int v0 = ord.v0(null, ord.hc, false);
            int v02 = ord.v0(null, ord.ic, false);
            int i = ord.kc;
            sgaVar.f(v0, v02, ord.v0(null, i, false), ord.v0(null, i, false), ord.v0(null, ord.jc, false));
            radialProgress2.f(ord.yc, ord.zc, ord.Ab, ord.Bb);
            return;
        }
        radialProgress2.f(ord.Te, ord.Ue, ord.fd, ord.gd);
        int v03 = ord.v0(null, ord.fe, false);
        int v04 = ord.v0(null, ord.ge, false);
        int i2 = ord.ie;
        sgaVar.f(v03, v04, ord.v0(null, i2, false), ord.v0(null, i2, false), ord.v0(null, ord.he, false));
    }

    public final void c() {
        ll4 ll4Var = this.U;
        if (ll4Var != null) {
            ll4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - an.M(this.H ? 64.0f : 72.0f);
        if (this.d0 != width || z) {
            this.d0 = width;
            String str = this.e;
            if (str != null) {
                eod eodVar = this.n;
                if (eodVar == null) {
                    eodVar = new eod(str, 15.0f, an.o());
                    this.n = eodVar;
                }
                eodVar.p(TextUtils.ellipsize(this.e, eodVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                eod eodVar2 = this.r;
                if (eodVar2 == null) {
                    eodVar2 = new eod(str2, 14.0f, null);
                    this.r = eodVar2;
                }
                eodVar2.p(TextUtils.ellipsize(this.f, eodVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                eod eodVar3 = this.s;
                if (eodVar3 == null) {
                    eodVar3 = new eod(str3, 12.0f, null);
                    this.s = eodVar3;
                }
                eodVar3.p(TextUtils.ellipsize(this.h, eodVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.K && this.w == null) {
                this.w = new eod(an.h0(this.N, true, false), 12.0f, null);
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
            int M = i2 + (z2 ? 0 : an.M(8.0f));
            int M2 = bounds.top + (z2 ? 0 : an.M(3.0f));
            int M3 = this.b0 ? 0 : an.M(3.0f);
            eod eodVar = this.n;
            if (eodVar != null) {
                eodVar.e(canvas, an.M(56.0f) + M, an.M(15.0f) + M2 + M3);
            }
            if (this.b0) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = M2 + M3;
                    canvas.scale(f2, f2, an.M(56.0f) + M, an.M(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, an.M(56.0f) + M, an.M(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    sga sgaVar = this.O;
                    sgaVar.t = f;
                    sgaVar.h(g19.C(56.0f, M, bounds.right), an.M(30.0f));
                    canvas.save();
                    float M4 = an.M(45.0f) + M;
                    this.P = M4;
                    float M5 = an.M(21.0f) + M2 + M3;
                    this.Q = M5;
                    canvas.translate(M4, M5);
                    sgaVar.b(canvas);
                    canvas.restore();
                }
            }
            eod eodVar2 = this.s;
            if (eodVar2 != null) {
                eodVar2.e(canvas, an.M(56.0f) + M, an.M((this.b0 ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = an.M(2.0f) + M;
            this.e0 = M6;
            int M7 = an.M(5.0f) + M2;
            this.f0 = M7;
            radialProgress2.o(M6, M7, an.M(44.0f) + an.M(2.0f) + M, an.M(44.0f) + an.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.g0 / 255.0f);
            imageReceiver.i0(bounds);
            imageReceiver.g(canvas);
            if (this.c0 && (drawable = this.T) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.T.getIntrinsicHeight() * 0.8f);
                int x = (int) xr1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - d93.k.getInterpolation(imageReceiver.l1)) * an.M(16.0f)));
                this.T.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                this.T.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                this.T.draw(canvas);
            }
            radialProgress2.o(bounds.centerX() - an.M(22.0f), bounds.centerY() - an.M(22.0f), an.M(22.0f) + bounds.centerX(), an.M(22.0f) + bounds.centerY());
            if (this.K && this.w != null) {
                canvas.drawRoundRect(an.M(6.0f) + bounds.left, an.M(6.0f) + bounds.top, bounds.left + this.w.c + an.M(18.0f), an.M(23.0f) + bounds.top, an.M(8.5f), an.M(8.5f), this.x);
                this.w.e(canvas, an.M(12.0f) + bounds.left, an.M(15.0f) + bounds.top);
            }
        }
        if (this.c0) {
            return;
        }
        vh7 vh7Var = this.L;
        if (vh7Var == null || !vh7Var.z4()) {
            ll4 ll4Var = this.U;
            if (ll4Var == null || !ll4Var.g) {
                if (this.b0) {
                    if (ll4Var != null && ll4Var.f) {
                        i = 4;
                    }
                    k(i, true);
                } else {
                    j(e());
                }
            } else if (this.b0) {
                k(3, true);
            } else {
                j(3);
            }
        } else if (nz5.z().t(this.J) == null) {
            radialProgress2.n(true, 1.0f);
            if (this.b0) {
                k(6, true);
            } else {
                j(6);
            }
        }
        if (this.b0) {
            j(e());
        }
        radialProgress2.draw(canvas);
    }

    public final int e() {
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
        ll4 ll4Var = this.U;
        return (ll4Var == null || !ll4Var.f) ? 2 : 5;
    }

    public final int f(int i) {
        if (this.b0) {
            return an.M(63.0f);
        }
        if (this.a0) {
            return an.M(56.0f);
        }
        int i2 = this.Y;
        if (i2 == 0) {
            return an.M(100.0f);
        }
        return Math.min(Math.round((i / i2) * this.Z), this.H ? (i << 2) / 5 : (i * 5) / 4);
    }

    public final boolean g() {
        return this.b0 && MediaController.x().H(this.L) && MediaController.x().y0 != null && MediaController.x().y0.m0 == this.H;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.g0;
    }

    @Override // ax3
    public final int getObserverTag() {
        return this.h0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final boolean h(float f, float f2, int i) {
        if (!this.b0 || this.j0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = an.M(36.0f);
            int M2 = an.M(27.0f);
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
                ll4 ll4Var = this.U;
                if (ll4Var != null) {
                    TLRPC.Document document = ll4Var.b;
                    int i2 = ll4Var.a;
                    if (ll4Var.g) {
                        hk4.I(i2).g(document);
                        ll4Var.a();
                    } else if (!ll4Var.f) {
                        hk4.I(i2).a0(document, ll4Var.d, 2, 0);
                        ll4Var.a();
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

    @Override // ax3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        ll4 ll4Var = this.U;
        if (ll4Var != null) {
            ll4Var.a();
        }
        if (this.b0) {
            k(min >= 1.0f ? 4 : 3, true);
        } else {
            j(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    public final void j(int i) {
        if (this.i0 != i) {
            this.i0 = i;
            this.y.setIcon(i, true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(int i, boolean z) {
        if (this.j0 != i) {
            this.j0 = i;
            this.y.j(i, true, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(vh7 vh7Var, TLRPC.MessageMedia messageMedia, Object obj, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.I;
        this.Y = 0;
        this.Z = 0;
        this.L = vh7Var;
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
                TLRPC.PhotoSize y = hk4.y(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize y2 = hk4.y(photo.sizes, an.b1(false), true, y, true);
                if (y2 != null) {
                    int i4 = y2.w;
                    this.Y = i4;
                    int i5 = y2.h;
                    this.Z = i5;
                    Locale locale = Locale.US;
                    float f = an.p;
                    String o = kl4.o((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = o.concat("_b");
                    this.I = !TextUtils.isEmpty(str) ? str : vh7.Y0(messageMedia);
                    z3 = true;
                    imageReceiver.Y(oz5.f(y2, photo), o, oz5.f(y, photo), concat, null, y2.size, null, obj, 1);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                z3 = true;
                if (messageMedia.geo != null) {
                    if (this.R == null) {
                        j0c c = bw3.c((ord.I.o() ? 3 : 6) * 0.12f, ord.Ac);
                        this.R = c;
                        c.s = true;
                        this.S = new rn2(c);
                    }
                    if (this.T == null) {
                        this.T = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.c0 = true;
                    this.Y = i;
                    int i6 = (i * 9) / 16;
                    this.Z = i6;
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    float f2 = an.p;
                    imageReceiver.Z(oz5.p(r4f.b(geoPoint, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.S, obj, 0);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia).document) != null) {
                this.U = new ll4(i3, vh7Var, document, str);
                this.I = !TextUtils.isEmpty(str) ? str : vh7.Y0(messageMedia);
                if (vh7.V3(document)) {
                    this.b0 = true;
                    this.e = vh7.B1(document);
                    this.f = vh7.z1(document);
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
                    if (vh7.i3(document)) {
                        TLRPC.PhotoSize y3 = hk4.y(document.thumbs, an.M(22.0f), true, null, false);
                        radialProgress2.i(hk4.y(document.thumbs, an.M(44.0f), true, y3, true), y3, document, this.L);
                    } else {
                        String u0 = vh7.u0(document, true);
                        if (TextUtils.isEmpty(u0)) {
                            radialProgress2.h(null, null, null);
                        } else {
                            radialProgress2.g(u0);
                        }
                    }
                    this.M = d;
                    this.h = an.l0(g() ? MediaController.x().y0.i0 : 0, (int) this.M);
                    z3 = true;
                } else if (vh7.W4(document)) {
                    this.N = (int) Math.max(1L, Math.round(vh7.K0(document)));
                    this.K = true;
                    TLRPC.PhotoSize y4 = hk4.y(document.thumbs, an.b1(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize y5 = hk4.y(document.thumbs, (int) (f3 / an.p), false, y4, false);
                    oz5 c2 = oz5.c(y4, document);
                    oz5 c3 = oz5.c(y5, document);
                    int i8 = (int) (f3 / an.p);
                    if (y4 != null) {
                        int i9 = y4.w;
                        this.Y = i9;
                        int i10 = y4.h;
                        this.Z = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String o2 = kl4.o(i8, i2, "_");
                            z3 = true;
                            imageReceiver.X(null, o2, c2, o2, c3, o2, null, 0L, null, obj, 0);
                        }
                        i2 = i8;
                        String o22 = kl4.o(i8, i2, "_");
                        z3 = true;
                        imageReceiver.X(null, o22, c2, o22, c3, o22, null, 0L, null, obj, 0);
                    } else {
                        if (y5 != null) {
                            int i11 = y5.w;
                            this.Y = i11;
                            int i12 = y5.h;
                            this.Z = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String o222 = kl4.o(i8, i2, "_");
                                z3 = true;
                                imageReceiver.X(null, o222, c2, o222, c3, o222, null, 0L, null, obj, 0);
                            }
                        }
                        i2 = i8;
                        String o2222 = kl4.o(i8, i2, "_");
                        z3 = true;
                        imageReceiver.X(null, o2222, c2, o2222, c3, o2222, null, 0L, null, obj, 0);
                    }
                } else {
                    z3 = true;
                    this.a0 = true;
                    this.e = hk4.D(document);
                    String str3 = an.j0(document.size, false, false) + " " + hk4.C(document);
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
                    cx3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.I)) {
                    cx3.q(i3).a(this.I, null, this);
                }
            }
            if (!this.b0) {
                radialProgress2.h(null, null, null);
                k(4, false);
            }
            m(z);
        }
        z2 = false;
        this.W = z2;
        if (!z2) {
        }
        if (!TextUtils.equals(str2, this.I)) {
        }
        if (!this.b0) {
        }
        m(z);
    }

    public final void m(boolean z) {
        int i;
        if (!this.b0 || this.L == null) {
            return;
        }
        vh7 vh7Var = MediaController.x().y0;
        boolean g = g();
        this.a.a(g, z);
        if (vh7Var == null || !g) {
            i = 0;
        } else {
            i = vh7Var.i0;
            sga sgaVar = this.O;
            if (!sgaVar.e) {
                sgaVar.g(vh7Var.b0);
                sgaVar.q = vh7Var.g0;
            }
            sgaVar.i(vh7Var);
        }
        if (this.k0 != i) {
            this.k0 = i;
            this.h = an.l0(i, (int) this.M);
            d(true);
            this.d.invalidate();
        }
    }

    @Override // ax3
    public final void n(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        ll4 ll4Var = this.U;
        if (ll4Var != null) {
            ll4Var.a();
        }
        if (this.b0) {
            k(min >= 1.0f ? 4 : 3, true);
        } else {
            j(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.g0 = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
