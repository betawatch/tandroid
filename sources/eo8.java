// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class eo8 extends Drawable implements qs3 {
    public final in0 E;
    public final RadialProgress2 F;
    public k97 G;
    public final cq H;
    public String I;
    public final int J;
    public boolean K;
    public int L;
    public int M;
    public final zn a;
    public final od0 b;
    public final ImageReceiver c;
    public final View d;
    public final int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public Drawable s;
    public boolean w;
    public final Paint x;
    public final Paint y;

    public eo8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.H = new cq((byte) 11, false);
        this.e = i;
        this.d = view;
        this.E = new in0(380L, view, n63.h);
        zn znVar = new zn(false, false, false);
        this.a = znVar;
        znVar.b = 21;
        znVar.w(ul.M(11.0f));
        znVar.setCallback(view);
        this.b = new od0(i, view, ul.M(18.0f), ul.M(8.33f), ul.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.q0(ul.M(5.0f));
        paint.setColor(TLObject.FLAG_30);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.F = radialProgress2;
        radialProgress2.setCircleRadius(ul.M(18.0f));
        radialProgress2.d = -1;
        this.J = ss3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, k97 k97Var) {
        TLRPC.PhotoSize x = df4.x(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize x2 = df4.x(photo.sizes, ul.M(36.0f), false, x, true);
        this.c.Z(sr5.f(x2, photo), "36_36", sr5.f(x, photo), "36_36_b", null, x2 != null ? x2.size : 0L, null, k97Var, 1);
    }

    public final void b(boolean z) {
        if (this.G.o4() || this.G.Z2()) {
            return;
        }
        if (TextUtils.isEmpty(this.I) || !df4.H(this.e).U(this.I)) {
            f(this.w ? 0 : 4, z);
        } else {
            f(3, z);
        }
    }

    public final void c(Canvas canvas) {
        int x0;
        Rect bounds = getBounds();
        int M = ul.M(this.f ? 56.33f : 19.0f);
        if (this.E.e > 0.0f) {
            ob6 ob6Var = this.b.c.d;
            float f = ob6Var.c.a;
            int i = (int) ob6Var.f.a;
            int W1 = (bounds.right - M) - ul.W1(f, ul.M(2.0f), ul.M(4.0f) + i);
            if (f > 0.0f) {
                od0 od0Var = this.b;
                od0Var.i = (int) (this.E.e * 255.0f);
                od0Var.setBounds((bounds.right - M) - i, bounds.bottom - ul.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - ul.M(21.33f);
            zn znVar = this.a;
            znVar.C = (int) (this.E.e * 255.0f);
            znVar.setBounds(bounds.left, ul.M(15.0f) + M2, W1, M2 - ul.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = ul.M(36.0f);
            Rect rect = ul.Q;
            rect.set(ez6.x(9.0f, bounds.right, M3), ez6.x(4.0f, bounds.bottom, M3), bounds.right - ul.M(9.0f), bounds.bottom - ul.M(4.0f));
            RectF rectF = ul.P;
            rectF.set(rect);
            this.F.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.j0(rect);
            if (!this.n || this.r) {
                this.c.h(canvas, null);
            }
            if (this.w || this.n) {
                if (!this.n || this.r) {
                    canvas.drawRoundRect(rectF, ul.M(5.0f), ul.M(5.0f), this.x);
                } else {
                    this.y.setColor(qo2.o(svb.x0(null, this.G.P3() ? svb.Wc : svb.Vc, false), 16));
                    canvas.drawRoundRect(rectF, ul.M(5.0f), ul.M(5.0f), this.y);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = f10.e(a.b, R.drawable.media_link_24);
                    this.s = drawable;
                }
                cq cqVar = this.H;
                if (this.r) {
                    x0 = -1;
                } else {
                    x0 = svb.x0(null, this.G.P3() ? svb.jc : svb.ee, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                cqVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) cqVar.c;
                if (porterDuffColorFilter == null || cqVar.b != x0 || ((PorterDuff.Mode) cqVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(x0, mode);
                    cqVar.c = porterDuffColorFilter;
                    cqVar.b = x0;
                    cqVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                it3.e(this.s, rectF.centerX(), rectF.centerY(), ul.M(24.0f), ul.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.K) {
                this.F.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        od0 od0Var = this.b;
        float c = this.a.c() + od0Var.c.d.f.a;
        float M = od0Var.c.d.c.a * ul.M(4.0f);
        float f2 = this.E.e;
        return (f * f2) + (M * f2) + c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        return this.a.d + (this.L > 0 ? ul.M((r2 * 9.34f) + 8.66f) : 0);
    }

    public final void f(int i, boolean z) {
        if (this.M != i) {
            this.M = i;
            this.F.setIcon(i, true, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(k97 k97Var, TLRPC.MessageMedia messageMedia, k97 k97Var2, String str, boolean z) {
        ImageReceiver imageReceiver;
        boolean z2;
        boolean z3;
        TLRPC.GeoPoint geoPoint;
        this.G = k97Var;
        String str2 = this.I;
        this.K = false;
        this.I = null;
        ImageReceiver imageReceiver2 = this.c;
        if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
            this.r = false;
            this.n = false;
            this.w = false;
            z2 = true;
            if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                TLRPC.WebPage webPage = ((TLRPC.TL_messageMediaWebPage) messageMedia).webpage;
                this.n = true;
                TLRPC.Photo photo = webPage.photo;
                if (photo != null) {
                    this.r = true;
                    a(photo, k97Var2);
                } else {
                    imageReceiver2.f();
                }
            } else {
                if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
                        TLRPC.Document document = tL_messageMediaDocument.document;
                        if (document != null) {
                            this.I = !TextUtils.isEmpty(str) ? str : k97.V0(messageMedia);
                            if (k97.K4(tL_messageMediaDocument.document)) {
                                TLRPC.PhotoSize x = df4.x(document.thumbs, 40, false, null, false);
                                TLRPC.PhotoSize x2 = df4.x(document.thumbs, ul.M(36.0f), false, x, true);
                                this.w = true;
                                this.K = true;
                                sr5 f = sr5.f(x2, document);
                                sr5 f2 = sr5.f(x, document);
                                imageReceiver = imageReceiver2;
                                imageReceiver.Z(f, "36_36", f2, "36_36_b", null, x2 != null ? x2.size : 0L, null, k97Var2, 1);
                            } else {
                                imageReceiver = imageReceiver2;
                                boolean z4 = k97.u4(document) || k97.N4(document);
                                boolean L2 = k97.L2(document, true);
                                if (z4 || L2) {
                                    imageReceiver.c0(sr5.b(document), "36_36", sr3.f(document, svb.cd, 1.0f, null), document.size, z4 ? "webp" : null, k97Var2, 1);
                                }
                                z2 = false;
                            }
                        }
                    } else if (((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) && (geoPoint = messageMedia.geo) != null) {
                        int min = Math.min(2, (int) Math.ceil(ul.p));
                        int i = x5d.i;
                        sr5 p = sr5.p(x5d.a(geoPoint.lat, geoPoint._long, geoPoint.access_hash, 36, 36, 13, min));
                        imageReceiver = imageReceiver2;
                        imageReceiver.a0(p, null, null, null, null, k97Var2, 0);
                    } else {
                        imageReceiver = imageReceiver2;
                        z2 = false;
                    }
                    this.h = z2;
                    if (!z2) {
                        imageReceiver.f();
                    }
                    z3 = this.w;
                    RadialProgress2 radialProgress2 = this.F;
                    if (z3) {
                        radialProgress2.setColors(0, 0, svb.x0(null, svb.ef, false), svb.x0(null, svb.ff, false));
                    } else {
                        int i2 = svb.cf;
                        int x0 = svb.x0(null, i2, false);
                        int i3 = svb.df;
                        int x02 = svb.x0(null, i3, false);
                        int i4 = svb.ef;
                        int x03 = svb.x0(null, i4, false);
                        int i5 = svb.ff;
                        radialProgress2.setColors(x0, x02, x03, svb.x0(null, i5, false));
                        radialProgress2.g(i2, i3, i4, i5);
                    }
                    if (!TextUtils.equals(str2, this.I)) {
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        int i6 = this.e;
                        if (!isEmpty) {
                            ss3.q(i6).v(this);
                        }
                        if (!TextUtils.isEmpty(this.I)) {
                            ss3.q(i6).a(this.I, null, this);
                        }
                    }
                    b(z);
                }
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
                this.K = true;
                this.I = !TextUtils.isEmpty(str) ? str : k97.V0(messageMedia);
                a(tL_messageMediaPhoto.photo, k97Var2);
            }
            imageReceiver = imageReceiver2;
            this.h = z2;
            if (!z2) {
            }
            z3 = this.w;
            RadialProgress2 radialProgress22 = this.F;
            if (z3) {
            }
            if (!TextUtils.equals(str2, this.I)) {
            }
            b(z);
        }
        imageReceiver = imageReceiver2;
        z2 = false;
        this.h = z2;
        if (!z2) {
        }
        z3 = this.w;
        RadialProgress2 radialProgress222 = this.F;
        if (z3) {
        }
        if (!TextUtils.equals(str2, this.I)) {
        }
        b(z);
    }

    @Override // qs3
    public final int getObserverTag() {
        return this.J;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // qs3
    public final void h(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.F.o(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    public final void i(ArrayList arrayList, boolean z) {
        this.L = arrayList != null ? arrayList.size() : 0;
        this.b.d(arrayList, z);
    }

    public final void j(int i, boolean z) {
        this.a.t(i > 0 ? fg6.S(null, i) : null, z, true);
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override // qs3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.F.o(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    @Override // qs3
    public final void C(boolean z) {
    }

    @Override // qs3
    public final void O(String str) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
