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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qr8 extends Drawable implements zt3, r8a {
    public final boolean H;
    public String I;
    public String J;
    public boolean K;
    public dc7 L;
    public double M;
    public int N;
    public final s8a O;
    public float P;
    public float Q;
    public tqb R;
    public dl2 S;
    public Drawable T;
    public th4 U;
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
    public mie n;
    public mie r;
    public mie s;
    public mie w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int d0 = 0;
    public int g0 = ex7.d4;

    public qr8(int i, ViewGroup viewGroup, ule uleVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.o0(nm.M(6.0f));
        this.c = i;
        this.H = z;
        this.y = new RadialProgress2(viewGroup, uleVar);
        this.d = viewGroup;
        s8a s8aVar = new s8a(viewGroup);
        this.O = s8aVar;
        s8aVar.h = this;
        this.a = new fo0(180L, viewGroup, hp.a);
        this.h0 = bu3.q(i).k();
    }

    @Override // zt3
    public final void H(boolean z) {
        c();
    }

    @Override // zt3
    public final void T(String str) {
        c();
    }

    public final void a() {
        this.b.H();
        this.y.d();
    }

    public final void b(boolean z) {
        mie mieVar = this.n;
        if (mieVar != null) {
            mieVar.m(yle.v0(null, z ? yle.qc : yle.oe, false));
        }
        this.x.setColor(1711276032);
        mie mieVar2 = this.w;
        if (mieVar2 != null) {
            mieVar2.m(-1);
        }
        tqb tqbVar = this.R;
        if (tqbVar != null) {
            tqbVar.l = z ? yle.Ac : yle.bf;
        }
        boolean z2 = this.b0;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.a0) {
            radialProgress2.f(yle.We, yle.Xe, yle.Ye, yle.Ze);
            return;
        }
        s8a s8aVar = this.O;
        if (z) {
            int v0 = yle.v0(null, yle.hc, false);
            int v02 = yle.v0(null, yle.ic, false);
            int i = yle.kc;
            s8aVar.f(v0, v02, yle.v0(null, i, false), yle.v0(null, i, false), yle.v0(null, yle.jc, false));
            radialProgress2.f(yle.yc, yle.zc, yle.Ab, yle.Bb);
            return;
        }
        radialProgress2.f(yle.Te, yle.Ue, yle.fd, yle.gd);
        int v03 = yle.v0(null, yle.fe, false);
        int v04 = yle.v0(null, yle.ge, false);
        int i2 = yle.ie;
        s8aVar.f(v03, v04, yle.v0(null, i2, false), yle.v0(null, i2, false), yle.v0(null, yle.he, false));
    }

    public final void c() {
        th4 th4Var = this.U;
        if (th4Var != null) {
            th4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - nm.M(this.H ? 64.0f : 72.0f);
        if (this.d0 != width || z) {
            this.d0 = width;
            String str = this.e;
            if (str != null) {
                mie mieVar = this.n;
                if (mieVar == null) {
                    mieVar = new mie(str, 15.0f, nm.o());
                    this.n = mieVar;
                }
                mieVar.p(TextUtils.ellipsize(this.e, mieVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                mie mieVar2 = this.r;
                if (mieVar2 == null) {
                    mieVar2 = new mie(str2, 14.0f, null);
                    this.r = mieVar2;
                }
                mieVar2.p(TextUtils.ellipsize(this.f, mieVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                mie mieVar3 = this.s;
                if (mieVar3 == null) {
                    mieVar3 = new mie(str3, 12.0f, null);
                    this.s = mieVar3;
                }
                mieVar3.p(TextUtils.ellipsize(this.h, mieVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.K && this.w == null) {
                this.w = new mie(nm.h0(this.N, true, false), 12.0f, null);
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
            int M = i2 + (z2 ? 0 : nm.M(8.0f));
            int M2 = bounds.top + (z2 ? 0 : nm.M(3.0f));
            int M3 = this.b0 ? 0 : nm.M(3.0f);
            mie mieVar = this.n;
            if (mieVar != null) {
                mieVar.e(canvas, nm.M(56.0f) + M, nm.M(15.0f) + M2 + M3);
            }
            if (this.b0) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = M2 + M3;
                    canvas.scale(f2, f2, nm.M(56.0f) + M, nm.M(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, nm.M(56.0f) + M, nm.M(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    s8a s8aVar = this.O;
                    s8aVar.t = f;
                    s8aVar.h(nu8.C(56.0f, M, bounds.right), nm.M(30.0f));
                    canvas.save();
                    float M4 = nm.M(45.0f) + M;
                    this.P = M4;
                    float M5 = nm.M(21.0f) + M2 + M3;
                    this.Q = M5;
                    canvas.translate(M4, M5);
                    s8aVar.b(canvas);
                    canvas.restore();
                }
            }
            mie mieVar2 = this.s;
            if (mieVar2 != null) {
                mieVar2.e(canvas, nm.M(56.0f) + M, nm.M((this.b0 ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = nm.M(2.0f) + M;
            this.e0 = M6;
            int M7 = nm.M(5.0f) + M2;
            this.f0 = M7;
            radialProgress2.o(M6, M7, nm.M(44.0f) + nm.M(2.0f) + M, nm.M(44.0f) + nm.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.g0 / 255.0f);
            imageReceiver.h0(bounds);
            imageReceiver.g(canvas);
            if (this.c0 && (drawable = this.T) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.T.getIntrinsicHeight() * 0.8f);
                int x = (int) oq1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - i63.k.getInterpolation(imageReceiver.l1)) * nm.M(16.0f)));
                this.T.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                this.T.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                this.T.draw(canvas);
            }
            radialProgress2.o(bounds.centerX() - nm.M(22.0f), bounds.centerY() - nm.M(22.0f), nm.M(22.0f) + bounds.centerX(), nm.M(22.0f) + bounds.centerY());
            if (this.K && this.w != null) {
                canvas.drawRoundRect(nm.M(6.0f) + bounds.left, nm.M(6.0f) + bounds.top, bounds.left + this.w.c + nm.M(18.0f), nm.M(23.0f) + bounds.top, nm.M(8.5f), nm.M(8.5f), this.x);
                this.w.e(canvas, nm.M(12.0f) + bounds.left, nm.M(15.0f) + bounds.top);
            }
        }
        if (this.c0) {
            return;
        }
        dc7 dc7Var = this.L;
        if (dc7Var == null || !dc7Var.B4()) {
            th4 th4Var = this.U;
            if (th4Var == null || !th4Var.g) {
                if (this.b0) {
                    if (th4Var != null && th4Var.f) {
                        i = 4;
                    }
                    m(i, true);
                } else {
                    l(e());
                }
            } else if (this.b0) {
                m(3, true);
            } else {
                l(3);
            }
        } else if (zt5.z().t(this.J) == null) {
            radialProgress2.n(true, 1.0f);
            if (this.b0) {
                m(6, true);
            } else {
                l(6);
            }
        }
        if (this.b0) {
            l(e());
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
        th4 th4Var = this.U;
        return (th4Var == null || !th4Var.f) ? 2 : 5;
    }

    public final int f(int i) {
        if (this.b0) {
            return nm.M(63.0f);
        }
        if (this.a0) {
            return nm.M(56.0f);
        }
        int i2 = this.Y;
        if (i2 == 0) {
            return nm.M(100.0f);
        }
        return Math.min(Math.round((i / i2) * this.Z), this.H ? (i << 2) / 5 : (i * 5) / 4);
    }

    @Override // r8a
    public final void g(float f) {
        if (h()) {
            MediaController.x().f0(MediaController.x().y0, f);
            p(true);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.g0;
    }

    @Override // zt3
    public final int getObserverTag() {
        return this.h0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final boolean h() {
        return this.b0 && MediaController.x().H(this.L) && MediaController.x().y0 != null && MediaController.x().y0.m0 == this.H;
    }

    @Override // r8a
    public final void i(float f) {
        if (h()) {
            dc7 dc7Var = MediaController.x().y0;
            dc7Var.b0 = f;
            dc7Var.i0 = (int) (dc7Var.P0() * f);
            p(true);
        }
    }

    @Override // zt3
    public final void j(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        th4 th4Var = this.U;
        if (th4Var != null) {
            th4Var.a();
        }
        if (this.b0) {
            m(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.b0 || this.j0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = nm.M(36.0f);
            int M2 = nm.M(27.0f);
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
                th4 th4Var = this.U;
                if (th4Var != null) {
                    TLRPC.Document document = th4Var.b;
                    int i2 = th4Var.a;
                    if (th4Var.g) {
                        pg4.I(i2).g(document);
                        th4Var.a();
                    } else if (!th4Var.f) {
                        pg4.I(i2).a0(document, th4Var.d, 2, 0);
                        th4Var.a();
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

    @Override // zt3
    public final void n(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        th4 th4Var = this.U;
        if (th4Var != null) {
            th4Var.a();
        }
        if (this.b0) {
            m(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(dc7 dc7Var, TLRPC.MessageMedia messageMedia, dc7 dc7Var2, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.I;
        this.Y = 0;
        this.Z = 0;
        this.L = dc7Var;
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
                TLRPC.PhotoSize y = pg4.y(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize y2 = pg4.y(photo.sizes, nm.b1(false), true, y, true);
                if (y2 != null) {
                    int i4 = y2.w;
                    this.Y = i4;
                    int i5 = y2.h;
                    this.Z = i5;
                    Locale locale = Locale.US;
                    float f = nm.p;
                    String o = sh4.o((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = o.concat("_b");
                    this.I = !TextUtils.isEmpty(str) ? str : dc7.Y0(messageMedia);
                    z3 = true;
                    imageReceiver.X(au5.f(y2, photo), o, au5.f(y, photo), concat, null, y2.size, null, dc7Var2, 1);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                z3 = true;
                if (messageMedia.geo != null) {
                    if (this.R == null) {
                        tqb c = bt3.c((yle.I.o() ? 3 : 6) * 0.12f, yle.Ac);
                        this.R = c;
                        c.s = true;
                        this.S = new dl2(c);
                    }
                    if (this.T == null) {
                        this.T = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.c0 = true;
                    this.Y = i;
                    int i6 = (i * 9) / 16;
                    this.Z = i6;
                    k3c k3cVar = messageMedia.geo;
                    float f2 = nm.p;
                    imageReceiver.Y(au5.p(wyf.b(k3cVar, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.S, dc7Var2, 0);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia).document) != null) {
                this.U = new th4(i3, dc7Var, document, str);
                this.I = !TextUtils.isEmpty(str) ? str : dc7.Y0(messageMedia);
                if (dc7.X3(document)) {
                    this.b0 = true;
                    this.e = dc7.C1(document);
                    this.f = dc7.A1(document);
                    int i7 = 0;
                    while (true) {
                        if (i7 >= document.attributes.size()) {
                            d = 0.0d;
                            break;
                        }
                        u0c u0cVar = document.attributes.get(i7);
                        if (u0cVar instanceof TLRPC.TL_documentAttributeAudio) {
                            d = u0cVar.duration;
                            break;
                        }
                        i7++;
                    }
                    if (dc7.k3(document)) {
                        TLRPC.PhotoSize y3 = pg4.y(document.thumbs, nm.M(22.0f), true, null, false);
                        radialProgress2.i(pg4.y(document.thumbs, nm.M(44.0f), true, y3, true), y3, document, this.L);
                    } else {
                        String u0 = dc7.u0(document, true);
                        if (TextUtils.isEmpty(u0)) {
                            radialProgress2.h(null, null, null);
                        } else {
                            radialProgress2.g(u0);
                        }
                    }
                    this.M = d;
                    this.h = nm.l0(h() ? MediaController.x().y0.i0 : 0, (int) this.M);
                    z3 = true;
                } else if (dc7.Y4(document)) {
                    this.N = (int) Math.max(1L, Math.round(dc7.K0(document)));
                    this.K = true;
                    TLRPC.PhotoSize y4 = pg4.y(document.thumbs, nm.b1(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize y5 = pg4.y(document.thumbs, (int) (f3 / nm.p), false, y4, false);
                    au5 c2 = au5.c(y4, document);
                    au5 c3 = au5.c(y5, document);
                    int i8 = (int) (f3 / nm.p);
                    if (y4 != null) {
                        int i9 = y4.w;
                        this.Y = i9;
                        int i10 = y4.h;
                        this.Z = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String o2 = sh4.o(i8, i2, "_");
                            z3 = true;
                            imageReceiver.W(null, o2, c2, o2, c3, o2, null, 0L, null, dc7Var2, 0);
                        }
                        i2 = i8;
                        String o22 = sh4.o(i8, i2, "_");
                        z3 = true;
                        imageReceiver.W(null, o22, c2, o22, c3, o22, null, 0L, null, dc7Var2, 0);
                    } else {
                        if (y5 != null) {
                            int i11 = y5.w;
                            this.Y = i11;
                            int i12 = y5.h;
                            this.Z = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String o222 = sh4.o(i8, i2, "_");
                                z3 = true;
                                imageReceiver.W(null, o222, c2, o222, c3, o222, null, 0L, null, dc7Var2, 0);
                            }
                        }
                        i2 = i8;
                        String o2222 = sh4.o(i8, i2, "_");
                        z3 = true;
                        imageReceiver.W(null, o2222, c2, o2222, c3, o2222, null, 0L, null, dc7Var2, 0);
                    }
                } else {
                    z3 = true;
                    this.a0 = true;
                    this.e = pg4.D(document);
                    String str3 = nm.j0(document.size, false, false) + " " + pg4.C(document);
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
                    bu3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.I)) {
                    bu3.q(i3).a(this.I, null, this);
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
        dc7 dc7Var = MediaController.x().y0;
        boolean h = h();
        this.a.a(h, z);
        if (dc7Var == null || !h) {
            i = 0;
        } else {
            i = dc7Var.i0;
            s8a s8aVar = this.O;
            if (!s8aVar.e) {
                s8aVar.g(dc7Var.b0);
                s8aVar.q = dc7Var.g0;
            }
            s8aVar.i(dc7Var);
        }
        if (this.k0 != i) {
            this.k0 = i;
            this.h = nm.l0(i, (int) this.M);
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
