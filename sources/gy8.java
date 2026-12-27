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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gy8 extends Drawable implements ax3 {
    public final bp0 H;
    public final RadialProgress2 I;
    public vh7 J;
    public final jr K;
    public String L;
    public final int M;
    public boolean N;
    public int O;
    public int P;
    public final hp a;
    public final df0 b;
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

    public gy8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.K = new jr((byte) 12, false);
        this.e = i;
        this.d = view;
        this.H = new bp0(380L, view, d93.h);
        hp hpVar = new hp(false, false, false);
        this.a = hpVar;
        hpVar.b = 21;
        hpVar.w(an.M(11.0f));
        hpVar.setCallback(view);
        this.b = new df0(i, view, an.M(18.0f), an.M(8.33f), an.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.p0(an.M(5.0f));
        paint.setColor(TLObject.FLAG_30);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.I = radialProgress2;
        radialProgress2.setCircleRadius(an.M(18.0f));
        radialProgress2.d = -1;
        this.M = cx3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        TLRPC.PhotoSize y = hk4.y(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize y2 = hk4.y(photo.sizes, an.M(36.0f), false, y, true);
        this.c.Y(oz5.f(y2, photo), "36_36", oz5.f(y, photo), "36_36_b", null, y2 != null ? y2.size : 0L, null, obj, 1);
    }

    public final void b(boolean z) {
        if (this.J.z4() || this.J.k3()) {
            return;
        }
        if (TextUtils.isEmpty(this.L) || !hk4.I(this.e).V(this.L)) {
            f(this.w ? 0 : 4, z);
        } else {
            f(3, z);
        }
    }

    public final void c(Canvas canvas) {
        int v0;
        Rect bounds = getBounds();
        int M = an.M(this.f ? 56.33f : 19.0f);
        if (this.H.e > 0.0f) {
            ak6 ak6Var = this.b.c.d;
            float f = ak6Var.c.a;
            int i = (int) ak6Var.f.a;
            int Y1 = (bounds.right - M) - an.Y1(f, an.M(2.0f), an.M(4.0f) + i);
            if (f > 0.0f) {
                df0 df0Var = this.b;
                df0Var.i = (int) (this.H.e * 255.0f);
                df0Var.setBounds((bounds.right - M) - i, bounds.bottom - an.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - an.M(21.33f);
            hp hpVar = this.a;
            hpVar.C = (int) (this.H.e * 255.0f);
            hpVar.setBounds(bounds.left, an.M(15.0f) + M2, Y1, M2 - an.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = an.M(36.0f);
            Rect rect = an.Q;
            rect.set(qz6.z(9.0f, bounds.right, M3), qz6.z(4.0f, bounds.bottom, M3), bounds.right - an.M(9.0f), bounds.bottom - an.M(4.0f));
            RectF rectF = an.P;
            rectF.set(rect);
            this.I.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.i0(rect);
            if (!this.n || this.r) {
                this.c.g(canvas);
            }
            if (this.w || this.n) {
                if (!this.n || this.r) {
                    canvas.drawRoundRect(rectF, an.M(5.0f), an.M(5.0f), this.x);
                } else {
                    this.y.setColor(gr2.p(ord.v0(null, this.J.a4() ? ord.Qc : ord.Pc, false), 16));
                    canvas.drawRoundRect(rectF, an.M(5.0f), an.M(5.0f), this.y);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = w50.e(a.b, R.drawable.media_link_24);
                    this.s = drawable;
                }
                jr jrVar = this.K;
                if (this.r) {
                    v0 = -1;
                } else {
                    v0 = ord.v0(null, this.J.a4() ? ord.dc : ord.Yd, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                jrVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) jrVar.c;
                if (porterDuffColorFilter == null || jrVar.b != v0 || ((PorterDuff.Mode) jrVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, mode);
                    jrVar.c = porterDuffColorFilter;
                    jrVar.b = v0;
                    jrVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                sx3.e(this.s, rectF.centerX(), rectF.centerY(), an.M(24.0f), an.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.N) {
                this.I.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        df0 df0Var = this.b;
        float c = this.a.c() + df0Var.c.d.f.a;
        float M = df0Var.c.d.c.a * an.M(4.0f);
        float f2 = this.H.e;
        return (f * f2) + (M * f2) + c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        return this.a.d + (this.O > 0 ? an.M((r2 * 9.34f) + 8.66f) : 0);
    }

    public final void f(int i, boolean z) {
        if (this.P != i) {
            this.P = i;
            this.I.setIcon(i, true, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(vh7 vh7Var, TLRPC.MessageMedia messageMedia, Object obj, String str, boolean z) {
        ImageReceiver imageReceiver;
        boolean z2;
        boolean z3;
        TLRPC.GeoPoint geoPoint;
        this.J = vh7Var;
        String str2 = this.L;
        this.N = false;
        this.L = null;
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
                    a(photo, obj);
                } else {
                    imageReceiver2.f();
                }
            } else {
                if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
                        TLRPC.Document document = tL_messageMediaDocument.document;
                        if (document != null) {
                            this.L = !TextUtils.isEmpty(str) ? str : vh7.Y0(messageMedia);
                            if (vh7.W4(tL_messageMediaDocument.document)) {
                                TLRPC.PhotoSize y = hk4.y(document.thumbs, 40, false, null, false);
                                TLRPC.PhotoSize y2 = hk4.y(document.thumbs, an.M(36.0f), false, y, true);
                                this.w = true;
                                this.N = true;
                                oz5 f = oz5.f(y2, document);
                                oz5 f2 = oz5.f(y, document);
                                imageReceiver = imageReceiver2;
                                imageReceiver.Y(f, "36_36", f2, "36_36_b", null, y2 != null ? y2.size : 0L, null, obj, 1);
                            } else {
                                imageReceiver = imageReceiver2;
                                boolean z4 = vh7.F4(document) || vh7.Z4(document);
                                boolean U2 = vh7.U2(document, true);
                                if (z4 || U2) {
                                    imageReceiver.b0(oz5.b(document), "36_36", bw3.f(document, ord.Wc, 1.0f, null), document.size, z4 ? "webp" : null, obj, 1);
                                }
                                z2 = false;
                            }
                        }
                    } else if (((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) && (geoPoint = messageMedia.geo) != null) {
                        int min = Math.min(2, (int) Math.ceil(an.p));
                        int i = r4f.i;
                        oz5 p = oz5.p(r4f.a(geoPoint.lat, geoPoint._long, geoPoint.access_hash, 36, 36, 13, min));
                        imageReceiver = imageReceiver2;
                        imageReceiver.Z(p, null, null, null, null, obj, 0);
                    } else {
                        imageReceiver = imageReceiver2;
                        z2 = false;
                    }
                    this.h = z2;
                    if (!z2) {
                        imageReceiver.f();
                    }
                    z3 = this.w;
                    RadialProgress2 radialProgress2 = this.I;
                    if (z3) {
                        radialProgress2.setColors(0, 0, ord.v0(null, ord.Ye, false), ord.v0(null, ord.Ze, false));
                    } else {
                        int i2 = ord.We;
                        int v0 = ord.v0(null, i2, false);
                        int i3 = ord.Xe;
                        int v02 = ord.v0(null, i3, false);
                        int i4 = ord.Ye;
                        int v03 = ord.v0(null, i4, false);
                        int i5 = ord.Ze;
                        radialProgress2.setColors(v0, v02, v03, ord.v0(null, i5, false));
                        radialProgress2.f(i2, i3, i4, i5);
                    }
                    if (!TextUtils.equals(str2, this.L)) {
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        int i6 = this.e;
                        if (!isEmpty) {
                            cx3.q(i6).v(this);
                        }
                        if (!TextUtils.isEmpty(this.L)) {
                            cx3.q(i6).a(this.L, null, this);
                        }
                    }
                    b(z);
                }
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
                this.N = true;
                this.L = !TextUtils.isEmpty(str) ? str : vh7.Y0(messageMedia);
                a(tL_messageMediaPhoto.photo, obj);
            }
            imageReceiver = imageReceiver2;
            this.h = z2;
            if (!z2) {
            }
            z3 = this.w;
            RadialProgress2 radialProgress22 = this.I;
            if (z3) {
            }
            if (!TextUtils.equals(str2, this.L)) {
            }
            b(z);
        }
        imageReceiver = imageReceiver2;
        z2 = false;
        this.h = z2;
        if (!z2) {
        }
        z3 = this.w;
        RadialProgress2 radialProgress222 = this.I;
        if (z3) {
        }
        if (!TextUtils.equals(str2, this.L)) {
        }
        b(z);
    }

    @Override // ax3
    public final int getObserverTag() {
        return this.M;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final void h(ArrayList arrayList, boolean z) {
        this.O = arrayList != null ? arrayList.size() : 0;
        this.b.d(arrayList, z);
    }

    @Override // ax3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.I.n(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    public final void j(int i, boolean z) {
        this.a.t(i > 0 ? qo6.S(null, i) : null, z, true);
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override // ax3
    public final void n(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.I.n(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    @Override // ax3
    public final void F(boolean z) {
    }

    @Override // ax3
    public final void S(String str) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
