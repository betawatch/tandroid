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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bq8 extends Drawable implements gt3 {
    public final on0 E;
    public final RadialProgress2 F;
    public xa7 G;
    public final kq H;
    public String I;
    public final int J;
    public boolean K;
    public int L;
    public int M;
    public final io a;
    public final ud0 b;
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

    public bq8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.H = new kq((byte) 11, false);
        this.e = i;
        this.d = view;
        this.E = new on0(380L, view, f73.h);
        io ioVar = new io(false, false, false);
        this.a = ioVar;
        ioVar.b = 21;
        ioVar.w(bm.M(11.0f));
        ioVar.setCallback(view);
        this.b = new ud0(i, view, bm.M(18.0f), bm.M(8.33f), bm.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.q0(bm.M(5.0f));
        paint.setColor(TLObject.FLAG_30);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.F = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(18.0f));
        radialProgress2.d = -1;
        this.J = it3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, xa7 xa7Var) {
        TLRPC.PhotoSize x = uf4.x(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize x2 = uf4.x(photo.sizes, bm.M(36.0f), false, x, true);
        this.c.Z(qt5.f(x2, photo), "36_36", qt5.f(x, photo), "36_36_b", null, x2 != null ? x2.size : 0L, null, xa7Var, 1);
    }

    public final void b(boolean z) {
        if (this.G.p4() || this.G.a3()) {
            return;
        }
        if (TextUtils.isEmpty(this.I) || !uf4.H(this.e).U(this.I)) {
            f(this.w ? 0 : 4, z);
        } else {
            f(3, z);
        }
    }

    public final void c(Canvas canvas) {
        int v0;
        Rect bounds = getBounds();
        int M = bm.M(this.f ? 56.33f : 19.0f);
        if (this.E.e > 0.0f) {
            od6 od6Var = this.b.c.d;
            float f = od6Var.c.a;
            int i = (int) od6Var.f.a;
            int X1 = (bounds.right - M) - bm.X1(f, bm.M(2.0f), bm.M(4.0f) + i);
            if (f > 0.0f) {
                ud0 ud0Var = this.b;
                ud0Var.i = (int) (this.E.e * 255.0f);
                ud0Var.setBounds((bounds.right - M) - i, bounds.bottom - bm.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - bm.M(21.33f);
            io ioVar = this.a;
            ioVar.C = (int) (this.E.e * 255.0f);
            ioVar.setBounds(bounds.left, bm.M(15.0f) + M2, X1, M2 - bm.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = bm.M(36.0f);
            Rect rect = bm.Q;
            rect.set(a37.x(9.0f, bounds.right, M3), a37.x(4.0f, bounds.bottom, M3), bounds.right - bm.M(9.0f), bounds.bottom - bm.M(4.0f));
            RectF rectF = bm.P;
            rectF.set(rect);
            this.F.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.j0(rect);
            if (!this.n || this.r) {
                this.c.h(canvas, null);
            }
            if (this.w || this.n) {
                if (!this.n || this.r) {
                    canvas.drawRoundRect(rectF, bm.M(5.0f), bm.M(5.0f), this.x);
                } else {
                    this.y.setColor(hp2.o(vxb.v0(null, this.G.Q3() ? vxb.Qc : vxb.Pc, false), 16));
                    canvas.drawRoundRect(rectF, bm.M(5.0f), bm.M(5.0f), this.y);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = o40.e(a.b, R.drawable.media_link_24);
                    this.s = drawable;
                }
                kq kqVar = this.H;
                if (this.r) {
                    v0 = -1;
                } else {
                    v0 = vxb.v0(null, this.G.Q3() ? vxb.dc : vxb.Yd, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                kqVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) kqVar.c;
                if (porterDuffColorFilter == null || kqVar.b != v0 || ((PorterDuff.Mode) kqVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, mode);
                    kqVar.c = porterDuffColorFilter;
                    kqVar.b = v0;
                    kqVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                yt3.e(this.s, rectF.centerX(), rectF.centerY(), bm.M(24.0f), bm.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.K) {
                this.F.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        ud0 ud0Var = this.b;
        float c = this.a.c() + ud0Var.c.d.f.a;
        float M = ud0Var.c.d.c.a * bm.M(4.0f);
        float f2 = this.E.e;
        return (f * f2) + (M * f2) + c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        return this.a.d + (this.L > 0 ? bm.M((r2 * 9.34f) + 8.66f) : 0);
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
    public final void g(xa7 xa7Var, TLRPC.MessageMedia messageMedia, xa7 xa7Var2, String str, boolean z) {
        ImageReceiver imageReceiver;
        boolean z2;
        boolean z3;
        TLRPC.GeoPoint geoPoint;
        this.G = xa7Var;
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
                    a(photo, xa7Var2);
                } else {
                    imageReceiver2.f();
                }
            } else {
                if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
                        TLRPC.Document document = tL_messageMediaDocument.document;
                        if (document != null) {
                            this.I = !TextUtils.isEmpty(str) ? str : xa7.V0(messageMedia);
                            if (xa7.M4(tL_messageMediaDocument.document)) {
                                TLRPC.PhotoSize x = uf4.x(document.thumbs, 40, false, null, false);
                                TLRPC.PhotoSize x2 = uf4.x(document.thumbs, bm.M(36.0f), false, x, true);
                                this.w = true;
                                this.K = true;
                                qt5 f = qt5.f(x2, document);
                                qt5 f2 = qt5.f(x, document);
                                imageReceiver = imageReceiver2;
                                imageReceiver.Z(f, "36_36", f2, "36_36_b", null, x2 != null ? x2.size : 0L, null, xa7Var2, 1);
                            } else {
                                imageReceiver = imageReceiver2;
                                boolean z4 = xa7.v4(document) || xa7.P4(document);
                                boolean M2 = xa7.M2(document, true);
                                if (z4 || M2) {
                                    imageReceiver.c0(qt5.b(document), "36_36", is3.f(document, vxb.Wc, 1.0f, null), document.size, z4 ? "webp" : null, xa7Var2, 1);
                                }
                                z2 = false;
                            }
                        }
                    } else if (((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) && (geoPoint = messageMedia.geo) != null) {
                        int min = Math.min(2, (int) Math.ceil(bm.p));
                        int i = b8d.i;
                        qt5 p = qt5.p(b8d.a(geoPoint.lat, geoPoint._long, geoPoint.access_hash, 36, 36, 13, min));
                        imageReceiver = imageReceiver2;
                        imageReceiver.a0(p, null, null, null, null, xa7Var2, 0);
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
                        radialProgress2.setColors(0, 0, vxb.v0(null, vxb.Ye, false), vxb.v0(null, vxb.Ze, false));
                    } else {
                        int i2 = vxb.We;
                        int v0 = vxb.v0(null, i2, false);
                        int i3 = vxb.Xe;
                        int v02 = vxb.v0(null, i3, false);
                        int i4 = vxb.Ye;
                        int v03 = vxb.v0(null, i4, false);
                        int i5 = vxb.Ze;
                        radialProgress2.setColors(v0, v02, v03, vxb.v0(null, i5, false));
                        radialProgress2.f(i2, i3, i4, i5);
                    }
                    if (!TextUtils.equals(str2, this.I)) {
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        int i6 = this.e;
                        if (!isEmpty) {
                            it3.q(i6).v(this);
                        }
                        if (!TextUtils.isEmpty(this.I)) {
                            it3.q(i6).a(this.I, null, this);
                        }
                    }
                    b(z);
                }
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
                this.K = true;
                this.I = !TextUtils.isEmpty(str) ? str : xa7.V0(messageMedia);
                a(tL_messageMediaPhoto.photo, xa7Var2);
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

    @Override // gt3
    public final int getObserverTag() {
        return this.J;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final void h(ArrayList arrayList, boolean z) {
        this.L = arrayList != null ? arrayList.size() : 0;
        this.b.d(arrayList, z);
    }

    @Override // gt3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.F.n(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    public final void j(int i, boolean z) {
        this.a.t(i > 0 ? fi6.S(null, i) : null, z, true);
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override // gt3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.F.n(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    @Override // gt3
    public final void C(boolean z) {
    }

    @Override // gt3
    public final void O(String str) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
