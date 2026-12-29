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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class or8 extends Drawable implements zt3 {
    public final fo0 H;
    public final RadialProgress2 I;
    public dc7 J;
    public final wq K;
    public String L;
    public final int M;
    public boolean N;
    public int O;
    public int P;
    public final uo a;
    public final ke0 b;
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

    public or8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.K = new wq((byte) 12, false);
        this.e = i;
        this.d = view;
        this.H = new fo0(380L, view, i63.h);
        uo uoVar = new uo(false, false, false);
        this.a = uoVar;
        uoVar.b = 21;
        uoVar.w(nm.M(11.0f));
        uoVar.setCallback(view);
        this.b = new ke0(i, view, nm.M(18.0f), nm.M(8.33f), nm.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.o0(nm.M(5.0f));
        paint.setColor(TLObject.FLAG_30);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.I = radialProgress2;
        radialProgress2.setCircleRadius(nm.M(18.0f));
        radialProgress2.d = -1;
        this.M = bu3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, dc7 dc7Var) {
        TLRPC.PhotoSize y = pg4.y(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize y2 = pg4.y(photo.sizes, nm.M(36.0f), false, y, true);
        this.c.X(au5.f(y2, photo), "36_36", au5.f(y, photo), "36_36_b", null, y2 != null ? y2.size : 0L, null, dc7Var, 1);
    }

    public final void b(boolean z) {
        if (this.J.B4() || this.J.m3()) {
            return;
        }
        if (TextUtils.isEmpty(this.L) || !pg4.I(this.e).V(this.L)) {
            f(this.w ? 0 : 4, z);
        } else {
            f(3, z);
        }
    }

    public final void c(Canvas canvas) {
        int v0;
        Rect bounds = getBounds();
        int M = nm.M(this.f ? 56.33f : 19.0f);
        if (this.H.e > 0.0f) {
            zd6 zd6Var = this.b.c.d;
            float f = zd6Var.c.a;
            int i = (int) zd6Var.f.a;
            int Y1 = (bounds.right - M) - nm.Y1(f, nm.M(2.0f), nm.M(4.0f) + i);
            if (f > 0.0f) {
                ke0 ke0Var = this.b;
                ke0Var.i = (int) (this.H.e * 255.0f);
                ke0Var.setBounds((bounds.right - M) - i, bounds.bottom - nm.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - nm.M(21.33f);
            uo uoVar = this.a;
            uoVar.C = (int) (this.H.e * 255.0f);
            uoVar.setBounds(bounds.left, nm.M(15.0f) + M2, Y1, M2 - nm.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = nm.M(36.0f);
            Rect rect = nm.Q;
            rect.set(zt6.A(9.0f, bounds.right, M3), zt6.A(4.0f, bounds.bottom, M3), bounds.right - nm.M(9.0f), bounds.bottom - nm.M(4.0f));
            RectF rectF = nm.P;
            rectF.set(rect);
            this.I.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.h0(rect);
            if (!this.n || this.r) {
                this.c.g(canvas);
            }
            if (this.w || this.n) {
                if (!this.n || this.r) {
                    canvas.drawRoundRect(rectF, nm.M(5.0f), nm.M(5.0f), this.x);
                } else {
                    this.y.setColor(so2.p(yle.v0(null, this.J.c4() ? yle.Qc : yle.Pc, false), 16));
                    canvas.drawRoundRect(rectF, nm.M(5.0f), nm.M(5.0f), this.y);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = h50.e(a.b, R.drawable.media_link_24);
                    this.s = drawable;
                }
                wq wqVar = this.K;
                if (this.r) {
                    v0 = -1;
                } else {
                    v0 = yle.v0(null, this.J.c4() ? yle.dc : yle.Yd, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                wqVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) wqVar.c;
                if (porterDuffColorFilter == null || wqVar.b != v0 || ((PorterDuff.Mode) wqVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, mode);
                    wqVar.c = porterDuffColorFilter;
                    wqVar.b = v0;
                    wqVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                su3.e(this.s, rectF.centerX(), rectF.centerY(), nm.M(24.0f), nm.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.N) {
                this.I.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        ke0 ke0Var = this.b;
        float c = this.a.c() + ke0Var.c.d.f.a;
        float M = ke0Var.c.d.c.a * nm.M(4.0f);
        float f2 = this.H.e;
        return (f * f2) + (M * f2) + c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        return this.a.d + (this.O > 0 ? nm.M((r2 * 9.34f) + 8.66f) : 0);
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
    public final void g(dc7 dc7Var, TLRPC.MessageMedia messageMedia, dc7 dc7Var2, String str, boolean z) {
        ImageReceiver imageReceiver;
        boolean z2;
        boolean z3;
        k3c k3cVar;
        this.J = dc7Var;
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
                d5d d5dVar = ((TLRPC.TL_messageMediaWebPage) messageMedia).webpage;
                this.n = true;
                TLRPC.Photo photo = d5dVar.photo;
                if (photo != null) {
                    this.r = true;
                    a(photo, dc7Var2);
                } else {
                    imageReceiver2.f();
                }
            } else {
                if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
                        TLRPC.Document document = tL_messageMediaDocument.document;
                        if (document != null) {
                            this.L = !TextUtils.isEmpty(str) ? str : dc7.Y0(messageMedia);
                            if (dc7.Y4(tL_messageMediaDocument.document)) {
                                TLRPC.PhotoSize y = pg4.y(document.thumbs, 40, false, null, false);
                                TLRPC.PhotoSize y2 = pg4.y(document.thumbs, nm.M(36.0f), false, y, true);
                                this.w = true;
                                this.N = true;
                                au5 f = au5.f(y2, document);
                                au5 f2 = au5.f(y, document);
                                imageReceiver = imageReceiver2;
                                imageReceiver.X(f, "36_36", f2, "36_36_b", null, y2 != null ? y2.size : 0L, null, dc7Var2, 1);
                            } else {
                                imageReceiver = imageReceiver2;
                                boolean z4 = dc7.H4(document) || dc7.b5(document);
                                boolean W2 = dc7.W2(document, true);
                                if (z4 || W2) {
                                    imageReceiver.a0(au5.b(document), "36_36", bt3.f(document, yle.Wc, 1.0f, null), document.size, z4 ? "webp" : null, dc7Var2, 1);
                                }
                                z2 = false;
                            }
                        }
                    } else if (((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) && (k3cVar = messageMedia.geo) != null) {
                        int min = Math.min(2, (int) Math.ceil(nm.p));
                        int i = wyf.i;
                        au5 p = au5.p(wyf.a(k3cVar.lat, k3cVar._long, k3cVar.access_hash, 36, 36, 13, min));
                        imageReceiver = imageReceiver2;
                        imageReceiver.Y(p, null, null, null, null, dc7Var2, 0);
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
                        radialProgress2.setColors(0, 0, yle.v0(null, yle.Ye, false), yle.v0(null, yle.Ze, false));
                    } else {
                        int i2 = yle.We;
                        int v0 = yle.v0(null, i2, false);
                        int i3 = yle.Xe;
                        int v02 = yle.v0(null, i3, false);
                        int i4 = yle.Ye;
                        int v03 = yle.v0(null, i4, false);
                        int i5 = yle.Ze;
                        radialProgress2.setColors(v0, v02, v03, yle.v0(null, i5, false));
                        radialProgress2.f(i2, i3, i4, i5);
                    }
                    if (!TextUtils.equals(str2, this.L)) {
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        int i6 = this.e;
                        if (!isEmpty) {
                            bu3.q(i6).v(this);
                        }
                        if (!TextUtils.isEmpty(this.L)) {
                            bu3.q(i6).a(this.L, null, this);
                        }
                    }
                    b(z);
                }
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
                this.N = true;
                this.L = !TextUtils.isEmpty(str) ? str : dc7.Y0(messageMedia);
                a(tL_messageMediaPhoto.photo, dc7Var2);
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

    @Override // zt3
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

    public final void i(int i, boolean z) {
        this.a.t(i > 0 ? fj6.S(null, i) : null, z, true);
    }

    @Override // zt3
    public final void j(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.I.n(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override // zt3
    public final void n(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.I.n(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    @Override // zt3
    public final void H(boolean z) {
    }

    @Override // zt3
    public final void T(String str) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
