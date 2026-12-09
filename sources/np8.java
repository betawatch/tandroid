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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class np8 extends Drawable implements us3, n6a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public pa7 I;
    public double J;
    public int K;
    public final o6a L;
    public float M;
    public float N;
    public tob O;
    public hl2 P;
    public Drawable Q;
    public jg4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final nn0 a;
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
    public dtb n;
    public dtb r;
    public dtb s;
    public dtb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = dv7.d4;

    public np8(int i, ViewGroup viewGroup, iwb iwbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(bm.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, iwbVar);
        this.d = viewGroup;
        o6a o6aVar = new o6a(viewGroup);
        this.L = o6aVar;
        o6aVar.h = this;
        this.a = new nn0(180L, viewGroup, uo.a);
        this.e0 = ws3.q(i).k();
    }

    @Override // us3
    public final void C(boolean z) {
        c();
    }

    @Override // us3
    public final void O(String str) {
        c();
    }

    public final void a() {
        this.b.I();
        this.y.e();
    }

    public final void b(boolean z) {
        dtb dtbVar = this.n;
        if (dtbVar != null) {
            dtbVar.m(nwb.x0(null, z ? nwb.wc : nwb.ue, false));
        }
        this.x.setColor(1711276032);
        dtb dtbVar2 = this.w;
        if (dtbVar2 != null) {
            dtbVar2.m(-1);
        }
        tob tobVar = this.O;
        if (tobVar != null) {
            tobVar.m = z ? nwb.Gc : nwb.hf;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(nwb.cf, nwb.df, nwb.ef, nwb.ff);
            return;
        }
        o6a o6aVar = this.L;
        if (z) {
            int x0 = nwb.x0(null, nwb.nc, false);
            int x02 = nwb.x0(null, nwb.oc, false);
            int i = nwb.qc;
            o6aVar.f(x0, x02, nwb.x0(null, i, false), nwb.x0(null, i, false), nwb.x0(null, nwb.pc, false));
            radialProgress2.g(nwb.Ec, nwb.Fc, nwb.Gb, nwb.Hb);
            return;
        }
        radialProgress2.g(nwb.Ze, nwb.af, nwb.ld, nwb.md);
        int x03 = nwb.x0(null, nwb.le, false);
        int x04 = nwb.x0(null, nwb.me, false);
        int i2 = nwb.oe;
        o6aVar.f(x03, x04, nwb.x0(null, i2, false), nwb.x0(null, i2, false), nwb.x0(null, nwb.ne, false));
    }

    public final void c() {
        jg4 jg4Var = this.R;
        if (jg4Var != null) {
            jg4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - bm.M(this.E ? 64.0f : 72.0f);
        if (this.a0 != width || z) {
            this.a0 = width;
            String str = this.e;
            if (str != null) {
                dtb dtbVar = this.n;
                if (dtbVar == null) {
                    dtbVar = new dtb(str, 15.0f, bm.o());
                    this.n = dtbVar;
                }
                dtbVar.p(TextUtils.ellipsize(this.e, dtbVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                dtb dtbVar2 = this.r;
                if (dtbVar2 == null) {
                    dtbVar2 = new dtb(str2, 14.0f, null);
                    this.r = dtbVar2;
                }
                dtbVar2.p(TextUtils.ellipsize(this.f, dtbVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                dtb dtbVar3 = this.s;
                if (dtbVar3 == null) {
                    dtbVar3 = new dtb(str3, 12.0f, null);
                    this.s = dtbVar3;
                }
                dtbVar3.p(TextUtils.ellipsize(this.h, dtbVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new dtb(bm.h0(this.K, true, false), 12.0f, null);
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
            dtb dtbVar = this.n;
            if (dtbVar != null) {
                dtbVar.e(canvas, bm.M(56.0f) + M, bm.M(15.0f) + M2 + M3);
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
                    o6a o6aVar = this.L;
                    o6aVar.t = f;
                    o6aVar.h(js8.D(56.0f, M, bounds.right), bm.M(30.0f));
                    canvas.save();
                    float M4 = bm.M(45.0f) + M;
                    this.M = M4;
                    float M5 = bm.M(21.0f) + M2 + M3;
                    this.N = M5;
                    canvas.translate(M4, M5);
                    o6aVar.b(canvas);
                    canvas.restore();
                }
            }
            dtb dtbVar2 = this.s;
            if (dtbVar2 != null) {
                dtbVar2.e(canvas, bm.M(56.0f) + M, bm.M((this.Y ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = bm.M(2.0f) + M;
            this.b0 = M6;
            int M7 = bm.M(5.0f) + M2;
            this.c0 = M7;
            radialProgress2.p(M6, M7, bm.M(44.0f) + bm.M(2.0f) + M, bm.M(44.0f) + bm.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.d0 / 255.0f);
            imageReceiver.j0(bounds);
            imageReceiver.h(canvas, null);
            if (this.Z && (drawable = this.Q) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.Q.getIntrinsicHeight() * 0.8f);
                int y = (int) nq1.y(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - t63.k.getInterpolation(imageReceiver.i1)) * bm.M(16.0f)));
                this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                this.Q.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
                this.Q.draw(canvas);
            }
            radialProgress2.p(bounds.centerX() - bm.M(22.0f), bounds.centerY() - bm.M(22.0f), bm.M(22.0f) + bounds.centerX(), bm.M(22.0f) + bounds.centerY());
            if (this.H && this.w != null) {
                canvas.drawRoundRect(bm.M(6.0f) + bounds.left, bm.M(6.0f) + bounds.top, bounds.left + this.w.c + bm.M(18.0f), bm.M(23.0f) + bounds.top, bm.M(8.5f), bm.M(8.5f), this.x);
                this.w.e(canvas, bm.M(12.0f) + bounds.left, bm.M(15.0f) + bounds.top);
            }
        }
        if (this.Z) {
            return;
        }
        pa7 pa7Var = this.I;
        if (pa7Var == null || !pa7Var.o4()) {
            jg4 jg4Var = this.R;
            if (jg4Var == null || !jg4Var.g) {
                if (this.Y) {
                    if (jg4Var != null && jg4Var.f) {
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
        } else if (vs5.z().t(this.G) == null) {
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
        jg4 jg4Var = this.R;
        return (jg4Var == null || !jg4Var.f) ? 2 : 5;
    }

    @Override // n6a
    public final void f(float f) {
        if (j()) {
            MediaController.z().k0(MediaController.z().v0, f);
            p(true);
        }
    }

    @Override // n6a
    public final void g(float f) {
        if (j()) {
            pa7 pa7Var = MediaController.z().v0;
            pa7Var.b0 = f;
            pa7Var.i0 = (int) (pa7Var.M0() * f);
            p(true);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.d0;
    }

    @Override // us3
    public final int getObserverTag() {
        return this.e0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // us3
    public final void h(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        jg4 jg4Var = this.R;
        if (jg4Var != null) {
            jg4Var.a();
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

    public final boolean j() {
        return this.Y && MediaController.z().H(this.I) && MediaController.z().v0 != null && MediaController.z().v0.m0 == this.E;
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
                jg4 jg4Var = this.R;
                if (jg4Var != null) {
                    TLRPC.Document document = jg4Var.b;
                    int i2 = jg4Var.a;
                    if (jg4Var.g) {
                        hf4.H(i2).g(document);
                        jg4Var.a();
                    } else if (!jg4Var.f) {
                        hf4.H(i2).Z(document, jg4Var.d, 2, 0);
                        jg4Var.a();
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

    @Override // us3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        jg4 jg4Var = this.R;
        if (jg4Var != null) {
            jg4Var.a();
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
    public final void o(pa7 pa7Var, TLRPC.MessageMedia messageMedia, pa7 pa7Var2, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.F;
        this.V = 0;
        this.W = 0;
        this.I = pa7Var;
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
                TLRPC.PhotoSize x = hf4.x(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize x2 = hf4.x(photo.sizes, bm.a1(false), true, x, true);
                if (x2 != null) {
                    int i4 = x2.w;
                    this.V = i4;
                    int i5 = x2.h;
                    this.W = i5;
                    Locale locale = Locale.US;
                    float f = bm.p;
                    String m = bh4.m((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = m.concat("_b");
                    this.F = !TextUtils.isEmpty(str) ? str : pa7.V0(messageMedia);
                    z3 = true;
                    imageReceiver.Z(ws5.f(x2, photo), m, ws5.f(x, photo), concat, null, x2.size, null, pa7Var2, 1);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                z3 = true;
                if (messageMedia.geo != null) {
                    if (this.O == null) {
                        tob c = vr3.c((nwb.I.o() ? 3 : 6) * 0.12f, nwb.Gc);
                        this.O = c;
                        c.t = true;
                        this.P = new hl2(c);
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
                    imageReceiver.a0(ws5.p(q6d.b(geoPoint, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.P, pa7Var2, 0);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia).document) != null) {
                this.R = new jg4(i3, pa7Var, document, str);
                this.F = !TextUtils.isEmpty(str) ? str : pa7.V0(messageMedia);
                if (pa7.K3(document)) {
                    this.Y = true;
                    this.e = pa7.y1(document);
                    this.f = pa7.w1(document);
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
                    if (pa7.X2(document)) {
                        TLRPC.PhotoSize x3 = hf4.x(document.thumbs, bm.M(22.0f), true, null, false);
                        radialProgress2.j(hf4.x(document.thumbs, bm.M(44.0f), true, x3, true), x3, document, this.I);
                    } else {
                        String t0 = pa7.t0(document, true);
                        if (TextUtils.isEmpty(t0)) {
                            radialProgress2.i(null, null, null);
                        } else {
                            radialProgress2.h(t0);
                        }
                    }
                    this.J = d;
                    this.h = bm.l0(j() ? MediaController.z().v0.i0 : 0, (int) this.J);
                    z3 = true;
                } else if (pa7.K4(document)) {
                    this.K = (int) Math.max(1L, Math.round(pa7.H0(document)));
                    this.H = true;
                    TLRPC.PhotoSize x4 = hf4.x(document.thumbs, bm.a1(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize x5 = hf4.x(document.thumbs, (int) (f3 / bm.p), false, x4, false);
                    ws5 c2 = ws5.c(x4, document);
                    ws5 c3 = ws5.c(x5, document);
                    int i8 = (int) (f3 / bm.p);
                    if (x4 != null) {
                        int i9 = x4.w;
                        this.V = i9;
                        int i10 = x4.h;
                        this.W = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String m2 = bh4.m(i8, i2, "_");
                            z3 = true;
                            imageReceiver.Y(null, m2, c2, m2, c3, m2, null, 0L, null, pa7Var2, 0);
                        }
                        i2 = i8;
                        String m22 = bh4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, m22, c2, m22, c3, m22, null, 0L, null, pa7Var2, 0);
                    } else {
                        if (x5 != null) {
                            int i11 = x5.w;
                            this.V = i11;
                            int i12 = x5.h;
                            this.W = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String m222 = bh4.m(i8, i2, "_");
                                z3 = true;
                                imageReceiver.Y(null, m222, c2, m222, c3, m222, null, 0L, null, pa7Var2, 0);
                            }
                        }
                        i2 = i8;
                        String m2222 = bh4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, m2222, c2, m2222, c3, m2222, null, 0L, null, pa7Var2, 0);
                    }
                } else {
                    z3 = true;
                    this.X = true;
                    this.e = hf4.C(document);
                    String str3 = bm.j0(document.size, false, false) + " " + hf4.B(document);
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
                    ws3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.F)) {
                    ws3.q(i3).a(this.F, null, this);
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
        pa7 pa7Var = MediaController.z().v0;
        boolean j = j();
        this.a.a(j, z);
        if (pa7Var == null || !j) {
            i = 0;
        } else {
            i = pa7Var.i0;
            o6a o6aVar = this.L;
            if (!o6aVar.e) {
                o6aVar.g(pa7Var.b0);
                o6aVar.q = pa7Var.g0;
            }
            o6aVar.i(pa7Var);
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
