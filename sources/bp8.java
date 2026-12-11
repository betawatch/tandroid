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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bp8 extends Drawable implements ss3 {
    public final on0 E;
    public final RadialProgress2 F;
    public ca7 G;
    public final jq H;
    public String I;
    public final int J;
    public boolean K;
    public int L;
    public int M;
    public final ho a;
    public final td0 b;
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

    public bp8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.H = new jq((byte) 11, false);
        this.e = i;
        this.d = view;
        this.E = new on0(380L, view, r63.h);
        ho hoVar = new ho(false, false, false);
        this.a = hoVar;
        hoVar.b = 21;
        hoVar.w(am.M(11.0f));
        hoVar.setCallback(view);
        this.b = new td0(i, view, am.M(18.0f), am.M(8.33f), am.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.q0(am.M(5.0f));
        paint.setColor(TLObject.FLAG_30);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.F = radialProgress2;
        radialProgress2.setCircleRadius(am.M(18.0f));
        radialProgress2.d = -1;
        this.J = us3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, ca7 ca7Var) {
        TLRPC.PhotoSize x = gf4.x(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize x2 = gf4.x(photo.sizes, am.M(36.0f), false, x, true);
        this.c.Z(vs5.f(x2, photo), "36_36", vs5.f(x, photo), "36_36_b", null, x2 != null ? x2.size : 0L, null, ca7Var, 1);
    }

    public final void b(boolean z) {
        if (this.G.o4() || this.G.Z2()) {
            return;
        }
        if (TextUtils.isEmpty(this.I) || !gf4.H(this.e).U(this.I)) {
            f(this.w ? 0 : 4, z);
        } else {
            f(3, z);
        }
    }

    public final void c(Canvas canvas) {
        int x0;
        Rect bounds = getBounds();
        int M = am.M(this.f ? 56.33f : 19.0f);
        if (this.E.e > 0.0f) {
            sc6 sc6Var = this.b.c.d;
            float f = sc6Var.c.a;
            int i = (int) sc6Var.f.a;
            int X1 = (bounds.right - M) - am.X1(f, am.M(2.0f), am.M(4.0f) + i);
            if (f > 0.0f) {
                td0 td0Var = this.b;
                td0Var.i = (int) (this.E.e * 255.0f);
                td0Var.setBounds((bounds.right - M) - i, bounds.bottom - am.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - am.M(21.33f);
            ho hoVar = this.a;
            hoVar.C = (int) (this.E.e * 255.0f);
            hoVar.setBounds(bounds.left, am.M(15.0f) + M2, X1, M2 - am.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = am.M(36.0f);
            Rect rect = am.Q;
            rect.set(xz6.x(9.0f, bounds.right, M3), xz6.x(4.0f, bounds.bottom, M3), bounds.right - am.M(9.0f), bounds.bottom - am.M(4.0f));
            RectF rectF = am.P;
            rectF.set(rect);
            this.F.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.j0(rect);
            if (!this.n || this.r) {
                this.c.h(canvas, null);
            }
            if (this.w || this.n) {
                if (!this.n || this.r) {
                    canvas.drawRoundRect(rectF, am.M(5.0f), am.M(5.0f), this.x);
                } else {
                    this.y.setColor(vo2.o(jwb.x0(null, this.G.P3() ? jwb.Wc : jwb.Vc, false), 16));
                    canvas.drawRoundRect(rectF, am.M(5.0f), am.M(5.0f), this.y);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = j10.e(a.b, R.drawable.media_link_24);
                    this.s = drawable;
                }
                jq jqVar = this.H;
                if (this.r) {
                    x0 = -1;
                } else {
                    x0 = jwb.x0(null, this.G.P3() ? jwb.jc : jwb.ee, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                jqVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) jqVar.c;
                if (porterDuffColorFilter == null || jqVar.b != x0 || ((PorterDuff.Mode) jqVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(x0, mode);
                    jqVar.c = porterDuffColorFilter;
                    jqVar.b = x0;
                    jqVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                kt3.e(this.s, rectF.centerX(), rectF.centerY(), am.M(24.0f), am.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.K) {
                this.F.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        td0 td0Var = this.b;
        float c = this.a.c() + td0Var.c.d.f.a;
        float M = td0Var.c.d.c.a * am.M(4.0f);
        float f2 = this.E.e;
        return (f * f2) + (M * f2) + c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        return this.a.d + (this.L > 0 ? am.M((r2 * 9.34f) + 8.66f) : 0);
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
    public final void g(ca7 ca7Var, TLRPC.MessageMedia messageMedia, ca7 ca7Var2, String str, boolean z) {
        ImageReceiver imageReceiver;
        boolean z2;
        boolean z3;
        TLRPC.GeoPoint geoPoint;
        this.G = ca7Var;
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
                    a(photo, ca7Var2);
                } else {
                    imageReceiver2.f();
                }
            } else {
                if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
                        TLRPC.Document document = tL_messageMediaDocument.document;
                        if (document != null) {
                            this.I = !TextUtils.isEmpty(str) ? str : ca7.V0(messageMedia);
                            if (ca7.K4(tL_messageMediaDocument.document)) {
                                TLRPC.PhotoSize x = gf4.x(document.thumbs, 40, false, null, false);
                                TLRPC.PhotoSize x2 = gf4.x(document.thumbs, am.M(36.0f), false, x, true);
                                this.w = true;
                                this.K = true;
                                vs5 f = vs5.f(x2, document);
                                vs5 f2 = vs5.f(x, document);
                                imageReceiver = imageReceiver2;
                                imageReceiver.Z(f, "36_36", f2, "36_36_b", null, x2 != null ? x2.size : 0L, null, ca7Var2, 1);
                            } else {
                                imageReceiver = imageReceiver2;
                                boolean z4 = ca7.u4(document) || ca7.N4(document);
                                boolean L2 = ca7.L2(document, true);
                                if (z4 || L2) {
                                    imageReceiver.c0(vs5.b(document), "36_36", ur3.f(document, jwb.cd, 1.0f, null), document.size, z4 ? "webp" : null, ca7Var2, 1);
                                }
                                z2 = false;
                            }
                        }
                    } else if (((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) && (geoPoint = messageMedia.geo) != null) {
                        int min = Math.min(2, (int) Math.ceil(am.p));
                        int i = g6d.i;
                        vs5 p = vs5.p(g6d.a(geoPoint.lat, geoPoint._long, geoPoint.access_hash, 36, 36, 13, min));
                        imageReceiver = imageReceiver2;
                        imageReceiver.a0(p, null, null, null, null, ca7Var2, 0);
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
                        radialProgress2.setColors(0, 0, jwb.x0(null, jwb.ef, false), jwb.x0(null, jwb.ff, false));
                    } else {
                        int i2 = jwb.cf;
                        int x0 = jwb.x0(null, i2, false);
                        int i3 = jwb.df;
                        int x02 = jwb.x0(null, i3, false);
                        int i4 = jwb.ef;
                        int x03 = jwb.x0(null, i4, false);
                        int i5 = jwb.ff;
                        radialProgress2.setColors(x0, x02, x03, jwb.x0(null, i5, false));
                        radialProgress2.g(i2, i3, i4, i5);
                    }
                    if (!TextUtils.equals(str2, this.I)) {
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        int i6 = this.e;
                        if (!isEmpty) {
                            us3.q(i6).v(this);
                        }
                        if (!TextUtils.isEmpty(this.I)) {
                            us3.q(i6).a(this.I, null, this);
                        }
                    }
                    b(z);
                }
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
                this.K = true;
                this.I = !TextUtils.isEmpty(str) ? str : ca7.V0(messageMedia);
                a(tL_messageMediaPhoto.photo, ca7Var2);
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

    @Override // ss3
    public final int getObserverTag() {
        return this.J;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // ss3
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
        this.a.t(i > 0 ? jh6.S(null, i) : null, z, true);
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override // ss3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.F.o(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    @Override // ss3
    public final void C(boolean z) {
    }

    @Override // ss3
    public final void O(String str) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
