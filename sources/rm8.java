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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rm8 extends Drawable implements ks3, a4a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public s87 I;
    public double J;
    public int K;
    public final b4a L;
    public float M;
    public float N;
    public bmb O;
    public yk2 P;
    public Drawable Q;
    public qf4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final cn0 a;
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
    public mqb n;
    public mqb r;
    public mqb s;
    public mqb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = ds7.d4;

    public rm8(int i, ViewGroup viewGroup, rtb rtbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(ol.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, rtbVar);
        this.d = viewGroup;
        b4a b4aVar = new b4a(viewGroup);
        this.L = b4aVar;
        b4aVar.h = this;
        this.a = new cn0(180L, viewGroup, ho.a);
        this.e0 = ms3.q(i).k();
    }

    @Override // ks3
    public final void B(boolean z) {
        c();
    }

    @Override // ks3
    public final void O(String str) {
        c();
    }

    public final void a() {
        this.b.I();
        this.y.e();
    }

    public final void b(boolean z) {
        mqb mqbVar = this.n;
        if (mqbVar != null) {
            mqbVar.m(wtb.w0(null, z ? wtb.wc : wtb.ue, false));
        }
        this.x.setColor(1711276032);
        mqb mqbVar2 = this.w;
        if (mqbVar2 != null) {
            mqbVar2.m(-1);
        }
        bmb bmbVar = this.O;
        if (bmbVar != null) {
            bmbVar.m = z ? wtb.Gc : wtb.hf;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(wtb.cf, wtb.df, wtb.ef, wtb.ff);
            return;
        }
        b4a b4aVar = this.L;
        if (z) {
            int w0 = wtb.w0(null, wtb.nc, false);
            int w02 = wtb.w0(null, wtb.oc, false);
            int i = wtb.qc;
            b4aVar.f(w0, w02, wtb.w0(null, i, false), wtb.w0(null, i, false), wtb.w0(null, wtb.pc, false));
            radialProgress2.g(wtb.Ec, wtb.Fc, wtb.Gb, wtb.Hb);
            return;
        }
        radialProgress2.g(wtb.Ze, wtb.af, wtb.ld, wtb.md);
        int w03 = wtb.w0(null, wtb.le, false);
        int w04 = wtb.w0(null, wtb.me, false);
        int i2 = wtb.oe;
        b4aVar.f(w03, w04, wtb.w0(null, i2, false), wtb.w0(null, i2, false), wtb.w0(null, wtb.ne, false));
    }

    public final void c() {
        qf4 qf4Var = this.R;
        if (qf4Var != null) {
            qf4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - ol.M(this.E ? 64.0f : 72.0f);
        if (this.a0 != width || z) {
            this.a0 = width;
            String str = this.e;
            if (str != null) {
                mqb mqbVar = this.n;
                if (mqbVar == null) {
                    mqbVar = new mqb(str, 15.0f, ol.o());
                    this.n = mqbVar;
                }
                mqbVar.p(TextUtils.ellipsize(this.e, mqbVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                mqb mqbVar2 = this.r;
                if (mqbVar2 == null) {
                    mqbVar2 = new mqb(str2, 14.0f, null);
                    this.r = mqbVar2;
                }
                mqbVar2.p(TextUtils.ellipsize(this.f, mqbVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                mqb mqbVar3 = this.s;
                if (mqbVar3 == null) {
                    mqbVar3 = new mqb(str3, 12.0f, null);
                    this.s = mqbVar3;
                }
                mqbVar3.p(TextUtils.ellipsize(this.h, mqbVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new mqb(ol.h0(this.K, true, false), 12.0f, null);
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
            int M = i2 + (z2 ? 0 : ol.M(8.0f));
            int M2 = bounds.top + (z2 ? 0 : ol.M(3.0f));
            int M3 = this.Y ? 0 : ol.M(3.0f);
            mqb mqbVar = this.n;
            if (mqbVar != null) {
                mqbVar.e(canvas, ol.M(56.0f) + M, ol.M(15.0f) + M2 + M3);
            }
            if (this.Y) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = M2 + M3;
                    canvas.scale(f2, f2, ol.M(56.0f) + M, ol.M(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, ol.M(56.0f) + M, ol.M(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    b4a b4aVar = this.L;
                    b4aVar.t = f;
                    b4aVar.h(np8.B(56.0f, M, bounds.right), ol.M(30.0f));
                    canvas.save();
                    float M4 = ol.M(45.0f) + M;
                    this.M = M4;
                    float M5 = ol.M(21.0f) + M2 + M3;
                    this.N = M5;
                    canvas.translate(M4, M5);
                    b4aVar.b(canvas);
                    canvas.restore();
                }
            }
            mqb mqbVar2 = this.s;
            if (mqbVar2 != null) {
                mqbVar2.e(canvas, ol.M(56.0f) + M, ol.M((this.Y ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = ol.M(2.0f) + M;
            this.b0 = M6;
            int M7 = ol.M(5.0f) + M2;
            this.c0 = M7;
            radialProgress2.p(M6, M7, ol.M(44.0f) + ol.M(2.0f) + M, ol.M(44.0f) + ol.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.d0 / 255.0f);
            imageReceiver.j0(bounds);
            imageReceiver.h(canvas, null);
            if (this.Z && (drawable = this.Q) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.Q.getIntrinsicHeight() * 0.8f);
                int z3 = (int) cq1.z(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - j63.k.getInterpolation(imageReceiver.i1)) * ol.M(16.0f)));
                this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                this.Q.setBounds(z3, interpolation, intrinsicWidth + z3, intrinsicHeight + interpolation);
                this.Q.draw(canvas);
            }
            radialProgress2.p(bounds.centerX() - ol.M(22.0f), bounds.centerY() - ol.M(22.0f), ol.M(22.0f) + bounds.centerX(), ol.M(22.0f) + bounds.centerY());
            if (this.H && this.w != null) {
                canvas.drawRoundRect(ol.M(6.0f) + bounds.left, ol.M(6.0f) + bounds.top, bounds.left + this.w.c + ol.M(18.0f), ol.M(23.0f) + bounds.top, ol.M(8.5f), ol.M(8.5f), this.x);
                this.w.e(canvas, ol.M(12.0f) + bounds.left, ol.M(15.0f) + bounds.top);
            }
        }
        if (this.Z) {
            return;
        }
        s87 s87Var = this.I;
        if (s87Var == null || !s87Var.n4()) {
            qf4 qf4Var = this.R;
            if (qf4Var == null || !qf4Var.g) {
                if (this.Y) {
                    if (qf4Var != null && qf4Var.f) {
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
        } else if (br5.z().t(this.G) == null) {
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
            return !MediaController.y().F() ? 1 : 0;
        }
        if (this.H || z) {
            return 0;
        }
        if (!this.X) {
            return 4;
        }
        qf4 qf4Var = this.R;
        return (qf4Var == null || !qf4Var.f) ? 2 : 5;
    }

    public final int f(int i) {
        if (this.Y) {
            return ol.M(63.0f);
        }
        if (this.X) {
            return ol.M(56.0f);
        }
        int i2 = this.V;
        if (i2 == 0) {
            return ol.M(100.0f);
        }
        return Math.min(Math.round((i / i2) * this.W), this.E ? (i << 2) / 5 : (i * 5) / 4);
    }

    @Override // a4a
    public final void g(float f) {
        if (j()) {
            MediaController.y().j0(MediaController.y().v0, f);
            p(true);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.d0;
    }

    @Override // ks3
    public final int getObserverTag() {
        return this.e0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // ks3
    public final void h(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        qf4 qf4Var = this.R;
        if (qf4Var != null) {
            qf4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    @Override // a4a
    public final void i(float f) {
        if (j()) {
            s87 s87Var = MediaController.y().v0;
            s87Var.b0 = f;
            s87Var.i0 = (int) (s87Var.L0() * f);
            p(true);
        }
    }

    public final boolean j() {
        return this.Y && MediaController.y().G(this.I) && MediaController.y().v0 != null && MediaController.y().v0.m0 == this.E;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.Y || this.g0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = ol.M(36.0f);
            int M2 = ol.M(27.0f);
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
                qf4 qf4Var = this.R;
                if (qf4Var != null) {
                    TLRPC.Document document = qf4Var.b;
                    int i2 = qf4Var.a;
                    if (qf4Var.g) {
                        pe4.H(i2).g(document);
                        qf4Var.a();
                    } else if (!qf4Var.f) {
                        pe4.H(i2).Z(document, qf4Var.d, 2, 0);
                        qf4Var.a();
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

    @Override // ks3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        qf4 qf4Var = this.R;
        if (qf4Var != null) {
            qf4Var.a();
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
    public final void o(s87 s87Var, TLRPC.MessageMedia messageMedia, s87 s87Var2, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.F;
        this.V = 0;
        this.W = 0;
        this.I = s87Var;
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
                TLRPC.PhotoSize x = pe4.x(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize x2 = pe4.x(photo.sizes, ol.Z0(false), true, x, true);
                if (x2 != null) {
                    int i4 = x2.w;
                    this.V = i4;
                    int i5 = x2.h;
                    this.W = i5;
                    Locale locale = Locale.US;
                    float f = ol.p;
                    String m = ig4.m((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = m.concat("_b");
                    this.F = !TextUtils.isEmpty(str) ? str : s87.U0(messageMedia);
                    z3 = true;
                    imageReceiver.Z(cr5.f(x2, photo), m, cr5.f(x, photo), concat, null, x2.size, null, s87Var2, 1);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                z3 = true;
                if (messageMedia.geo != null) {
                    if (this.O == null) {
                        bmb c = mr3.c((wtb.I.o() ? 3 : 6) * 0.12f, wtb.Gc);
                        this.O = c;
                        c.t = true;
                        this.P = new yk2(c);
                    }
                    if (this.Q == null) {
                        this.Q = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.Z = true;
                    this.V = i;
                    int i6 = (i * 9) / 16;
                    this.W = i6;
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    float f2 = ol.p;
                    imageReceiver.a0(cr5.p(a4d.b(geoPoint, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.P, s87Var2, 0);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia).document) != null) {
                this.R = new qf4(i3, s87Var, document, str);
                this.F = !TextUtils.isEmpty(str) ? str : s87.U0(messageMedia);
                if (s87.J3(document)) {
                    this.Y = true;
                    this.e = s87.x1(document);
                    this.f = s87.v1(document);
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
                    if (s87.W2(document)) {
                        TLRPC.PhotoSize x3 = pe4.x(document.thumbs, ol.M(22.0f), true, null, false);
                        radialProgress2.j(pe4.x(document.thumbs, ol.M(44.0f), true, x3, true), x3, document, this.I);
                    } else {
                        String t0 = s87.t0(document, true);
                        if (TextUtils.isEmpty(t0)) {
                            radialProgress2.i(null, null, null);
                        } else {
                            radialProgress2.h(t0);
                        }
                    }
                    this.J = d;
                    this.h = ol.l0(j() ? MediaController.y().v0.i0 : 0, (int) this.J);
                    z3 = true;
                } else if (s87.J4(document)) {
                    this.K = (int) Math.max(1L, Math.round(s87.H0(document)));
                    this.H = true;
                    TLRPC.PhotoSize x4 = pe4.x(document.thumbs, ol.Z0(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize x5 = pe4.x(document.thumbs, (int) (f3 / ol.p), false, x4, false);
                    cr5 c2 = cr5.c(x4, document);
                    cr5 c3 = cr5.c(x5, document);
                    int i8 = (int) (f3 / ol.p);
                    if (x4 != null) {
                        int i9 = x4.w;
                        this.V = i9;
                        int i10 = x4.h;
                        this.W = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String m2 = ig4.m(i8, i2, "_");
                            z3 = true;
                            imageReceiver.Y(null, m2, c2, m2, c3, m2, null, 0L, null, s87Var2, 0);
                        }
                        i2 = i8;
                        String m22 = ig4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, m22, c2, m22, c3, m22, null, 0L, null, s87Var2, 0);
                    } else {
                        if (x5 != null) {
                            int i11 = x5.w;
                            this.V = i11;
                            int i12 = x5.h;
                            this.W = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String m222 = ig4.m(i8, i2, "_");
                                z3 = true;
                                imageReceiver.Y(null, m222, c2, m222, c3, m222, null, 0L, null, s87Var2, 0);
                            }
                        }
                        i2 = i8;
                        String m2222 = ig4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, m2222, c2, m2222, c3, m2222, null, 0L, null, s87Var2, 0);
                    }
                } else {
                    z3 = true;
                    this.X = true;
                    this.e = pe4.C(document);
                    String str3 = ol.j0(document.size, false, false) + " " + pe4.B(document);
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
                    ms3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.F)) {
                    ms3.q(i3).a(this.F, null, this);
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
        s87 s87Var = MediaController.y().v0;
        boolean j = j();
        this.a.a(j, z);
        if (s87Var == null || !j) {
            i = 0;
        } else {
            i = s87Var.i0;
            b4a b4aVar = this.L;
            if (!b4aVar.e) {
                b4aVar.g(s87Var.b0);
                b4aVar.q = s87Var.g0;
            }
            b4aVar.i(s87Var);
        }
        if (this.h0 != i) {
            this.h0 = i;
            this.h = ol.l0(i, (int) this.J);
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
