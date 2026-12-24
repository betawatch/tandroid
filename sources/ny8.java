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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ny8 extends Drawable implements gx3, yga {
    public final boolean H;
    public String I;
    public String J;
    public boolean K;
    public fi7 L;
    public double M;
    public int N;
    public final zga O;
    public float P;
    public float Q;
    public q0c R;
    public zn2 S;
    public Drawable T;
    public sl4 U;
    public boolean V;
    public boolean W;
    public TLRPC.MessageMedia X;
    public int Y;
    public int Z;
    public final fp0 a;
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
    public z4c n;
    public z4c r;
    public z4c s;
    public z4c w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int d0 = 0;
    public int g0 = j38.d4;

    public ny8(int i, ViewGroup viewGroup, h8c h8cVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.p0(cn.M(6.0f));
        this.c = i;
        this.H = z;
        this.y = new RadialProgress2(viewGroup, h8cVar);
        this.d = viewGroup;
        zga zgaVar = new zga(viewGroup);
        this.O = zgaVar;
        zgaVar.h = this;
        this.a = new fp0(180L, viewGroup, wp.a);
        this.h0 = ix3.q(i).k();
    }

    @Override // gx3
    public final void G(boolean z) {
        c();
    }

    @Override // yga
    public final void H0(float f) {
        if (g()) {
            fi7 fi7Var = MediaController.x().y0;
            fi7Var.b0 = f;
            fi7Var.i0 = (int) (fi7Var.P0() * f);
            m(true);
        }
    }

    @Override // gx3
    public final void S(String str) {
        c();
    }

    @Override // yga
    public final void Z(float f) {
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
        z4c z4cVar = this.n;
        if (z4cVar != null) {
            z4cVar.m(l8c.v0(null, z ? l8c.qc : l8c.oe, false));
        }
        this.x.setColor(1711276032);
        z4c z4cVar2 = this.w;
        if (z4cVar2 != null) {
            z4cVar2.m(-1);
        }
        q0c q0cVar = this.R;
        if (q0cVar != null) {
            q0cVar.l = z ? l8c.Ac : l8c.bf;
        }
        boolean z2 = this.b0;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.a0) {
            radialProgress2.f(l8c.We, l8c.Xe, l8c.Ye, l8c.Ze);
            return;
        }
        zga zgaVar = this.O;
        if (z) {
            int v0 = l8c.v0(null, l8c.hc, false);
            int v02 = l8c.v0(null, l8c.ic, false);
            int i = l8c.kc;
            zgaVar.f(v0, v02, l8c.v0(null, i, false), l8c.v0(null, i, false), l8c.v0(null, l8c.jc, false));
            radialProgress2.f(l8c.yc, l8c.zc, l8c.Ab, l8c.Bb);
            return;
        }
        radialProgress2.f(l8c.Te, l8c.Ue, l8c.fd, l8c.gd);
        int v03 = l8c.v0(null, l8c.fe, false);
        int v04 = l8c.v0(null, l8c.ge, false);
        int i2 = l8c.ie;
        zgaVar.f(v03, v04, l8c.v0(null, i2, false), l8c.v0(null, i2, false), l8c.v0(null, l8c.he, false));
    }

    public final void c() {
        sl4 sl4Var = this.U;
        if (sl4Var != null) {
            sl4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - cn.M(this.H ? 64.0f : 72.0f);
        if (this.d0 != width || z) {
            this.d0 = width;
            String str = this.e;
            if (str != null) {
                z4c z4cVar = this.n;
                if (z4cVar == null) {
                    z4cVar = new z4c(str, 15.0f, cn.o());
                    this.n = z4cVar;
                }
                z4cVar.p(TextUtils.ellipsize(this.e, z4cVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                z4c z4cVar2 = this.r;
                if (z4cVar2 == null) {
                    z4cVar2 = new z4c(str2, 14.0f, null);
                    this.r = z4cVar2;
                }
                z4cVar2.p(TextUtils.ellipsize(this.f, z4cVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                z4c z4cVar3 = this.s;
                if (z4cVar3 == null) {
                    z4cVar3 = new z4c(str3, 12.0f, null);
                    this.s = z4cVar3;
                }
                z4cVar3.p(TextUtils.ellipsize(this.h, z4cVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.K && this.w == null) {
                this.w = new z4c(cn.h0(this.N, true, false), 12.0f, null);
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
            int M = i2 + (z2 ? 0 : cn.M(8.0f));
            int M2 = bounds.top + (z2 ? 0 : cn.M(3.0f));
            int M3 = this.b0 ? 0 : cn.M(3.0f);
            z4c z4cVar = this.n;
            if (z4cVar != null) {
                z4cVar.e(canvas, cn.M(56.0f) + M, cn.M(15.0f) + M2 + M3);
            }
            if (this.b0) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = M2 + M3;
                    canvas.scale(f2, f2, cn.M(56.0f) + M, cn.M(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, cn.M(56.0f) + M, cn.M(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    zga zgaVar = this.O;
                    zgaVar.t = f;
                    zgaVar.h(j19.C(56.0f, M, bounds.right), cn.M(30.0f));
                    canvas.save();
                    float M4 = cn.M(45.0f) + M;
                    this.P = M4;
                    float M5 = cn.M(21.0f) + M2 + M3;
                    this.Q = M5;
                    canvas.translate(M4, M5);
                    zgaVar.b(canvas);
                    canvas.restore();
                }
            }
            z4c z4cVar2 = this.s;
            if (z4cVar2 != null) {
                z4cVar2.e(canvas, cn.M(56.0f) + M, cn.M((this.b0 ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = cn.M(2.0f) + M;
            this.e0 = M6;
            int M7 = cn.M(5.0f) + M2;
            this.f0 = M7;
            radialProgress2.o(M6, M7, cn.M(44.0f) + cn.M(2.0f) + M, cn.M(44.0f) + cn.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.g0 / 255.0f);
            imageReceiver.i0(bounds);
            imageReceiver.g(canvas);
            if (this.c0 && (drawable = this.T) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.T.getIntrinsicHeight() * 0.8f);
                int x = (int) ds1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - m93.k.getInterpolation(imageReceiver.l1)) * cn.M(16.0f)));
                this.T.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                this.T.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                this.T.draw(canvas);
            }
            radialProgress2.o(bounds.centerX() - cn.M(22.0f), bounds.centerY() - cn.M(22.0f), cn.M(22.0f) + bounds.centerX(), cn.M(22.0f) + bounds.centerY());
            if (this.K && this.w != null) {
                canvas.drawRoundRect(cn.M(6.0f) + bounds.left, cn.M(6.0f) + bounds.top, bounds.left + this.w.c + cn.M(18.0f), cn.M(23.0f) + bounds.top, cn.M(8.5f), cn.M(8.5f), this.x);
                this.w.e(canvas, cn.M(12.0f) + bounds.left, cn.M(15.0f) + bounds.top);
            }
        }
        if (this.c0) {
            return;
        }
        fi7 fi7Var = this.L;
        if (fi7Var == null || !fi7Var.z4()) {
            sl4 sl4Var = this.U;
            if (sl4Var == null || !sl4Var.g) {
                if (this.b0) {
                    if (sl4Var != null && sl4Var.f) {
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
        } else if (wz5.z().t(this.J) == null) {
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
        sl4 sl4Var = this.U;
        return (sl4Var == null || !sl4Var.f) ? 2 : 5;
    }

    public final int f(int i) {
        if (this.b0) {
            return cn.M(63.0f);
        }
        if (this.a0) {
            return cn.M(56.0f);
        }
        int i2 = this.Y;
        if (i2 == 0) {
            return cn.M(100.0f);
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

    @Override // gx3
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
            int M = cn.M(36.0f);
            int M2 = cn.M(27.0f);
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
                sl4 sl4Var = this.U;
                if (sl4Var != null) {
                    TLRPC.Document document = sl4Var.b;
                    int i2 = sl4Var.a;
                    if (sl4Var.g) {
                        ok4.I(i2).g(document);
                        sl4Var.a();
                    } else if (!sl4Var.f) {
                        ok4.I(i2).a0(document, sl4Var.d, 2, 0);
                        sl4Var.a();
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

    @Override // gx3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        sl4 sl4Var = this.U;
        if (sl4Var != null) {
            sl4Var.a();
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
    public final void l(fi7 fi7Var, TLRPC.MessageMedia messageMedia, fi7 fi7Var2, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.I;
        this.Y = 0;
        this.Z = 0;
        this.L = fi7Var;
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
                TLRPC.PhotoSize y = ok4.y(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize y2 = ok4.y(photo.sizes, cn.b1(false), true, y, true);
                if (y2 != null) {
                    int i4 = y2.w;
                    this.Y = i4;
                    int i5 = y2.h;
                    this.Z = i5;
                    Locale locale = Locale.US;
                    float f = cn.p;
                    String o = rl4.o((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = o.concat("_b");
                    this.I = !TextUtils.isEmpty(str) ? str : fi7.Y0(messageMedia);
                    z3 = true;
                    imageReceiver.Y(xz5.f(y2, photo), o, xz5.f(y, photo), concat, null, y2.size, null, fi7Var2, 1);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                z3 = true;
                if (messageMedia.geo != null) {
                    if (this.R == null) {
                        q0c c = hw3.c((l8c.I.o() ? 3 : 6) * 0.12f, l8c.Ac);
                        this.R = c;
                        c.s = true;
                        this.S = new zn2(c);
                    }
                    if (this.T == null) {
                        this.T = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.c0 = true;
                    this.Y = i;
                    int i6 = (i * 9) / 16;
                    this.Z = i6;
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    float f2 = cn.p;
                    imageReceiver.Z(xz5.p(kld.b(geoPoint, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.S, fi7Var2, 0);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia).document) != null) {
                this.U = new sl4(i3, fi7Var, document, str);
                this.I = !TextUtils.isEmpty(str) ? str : fi7.Y0(messageMedia);
                if (fi7.V3(document)) {
                    this.b0 = true;
                    this.e = fi7.B1(document);
                    this.f = fi7.z1(document);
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
                    if (fi7.i3(document)) {
                        TLRPC.PhotoSize y3 = ok4.y(document.thumbs, cn.M(22.0f), true, null, false);
                        radialProgress2.i(ok4.y(document.thumbs, cn.M(44.0f), true, y3, true), y3, document, this.L);
                    } else {
                        String u0 = fi7.u0(document, true);
                        if (TextUtils.isEmpty(u0)) {
                            radialProgress2.h(null, null, null);
                        } else {
                            radialProgress2.g(u0);
                        }
                    }
                    this.M = d;
                    this.h = cn.l0(g() ? MediaController.x().y0.i0 : 0, (int) this.M);
                    z3 = true;
                } else if (fi7.W4(document)) {
                    this.N = (int) Math.max(1L, Math.round(fi7.K0(document)));
                    this.K = true;
                    TLRPC.PhotoSize y4 = ok4.y(document.thumbs, cn.b1(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize y5 = ok4.y(document.thumbs, (int) (f3 / cn.p), false, y4, false);
                    xz5 c2 = xz5.c(y4, document);
                    xz5 c3 = xz5.c(y5, document);
                    int i8 = (int) (f3 / cn.p);
                    if (y4 != null) {
                        int i9 = y4.w;
                        this.Y = i9;
                        int i10 = y4.h;
                        this.Z = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String o2 = rl4.o(i8, i2, "_");
                            z3 = true;
                            imageReceiver.X(null, o2, c2, o2, c3, o2, null, 0L, null, fi7Var2, 0);
                        }
                        i2 = i8;
                        String o22 = rl4.o(i8, i2, "_");
                        z3 = true;
                        imageReceiver.X(null, o22, c2, o22, c3, o22, null, 0L, null, fi7Var2, 0);
                    } else {
                        if (y5 != null) {
                            int i11 = y5.w;
                            this.Y = i11;
                            int i12 = y5.h;
                            this.Z = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String o222 = rl4.o(i8, i2, "_");
                                z3 = true;
                                imageReceiver.X(null, o222, c2, o222, c3, o222, null, 0L, null, fi7Var2, 0);
                            }
                        }
                        i2 = i8;
                        String o2222 = rl4.o(i8, i2, "_");
                        z3 = true;
                        imageReceiver.X(null, o2222, c2, o2222, c3, o2222, null, 0L, null, fi7Var2, 0);
                    }
                } else {
                    z3 = true;
                    this.a0 = true;
                    this.e = ok4.D(document);
                    String str3 = cn.j0(document.size, false, false) + " " + ok4.C(document);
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
                    ix3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.I)) {
                    ix3.q(i3).a(this.I, null, this);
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
        fi7 fi7Var = MediaController.x().y0;
        boolean g = g();
        this.a.a(g, z);
        if (fi7Var == null || !g) {
            i = 0;
        } else {
            i = fi7Var.i0;
            zga zgaVar = this.O;
            if (!zgaVar.e) {
                zgaVar.g(fi7Var.b0);
                zgaVar.q = fi7Var.g0;
            }
            zgaVar.i(fi7Var);
        }
        if (this.k0 != i) {
            this.k0 = i;
            this.h = cn.l0(i, (int) this.M);
            d(true);
            this.d.invalidate();
        }
    }

    @Override // gx3
    public final void n(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        sl4 sl4Var = this.U;
        if (sl4Var != null) {
            sl4Var.a();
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
