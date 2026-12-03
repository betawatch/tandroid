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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qm8 extends Drawable implements ks3 {
    public final cn0 E;
    public final RadialProgress2 F;
    public t87 G;
    public final wp H;
    public String I;
    public final int J;
    public boolean K;
    public int L;
    public int M;
    public final tn a;
    public final id0 b;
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

    public qm8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.H = new wp((byte) 11, false);
        this.e = i;
        this.d = view;
        this.E = new cn0(380L, view, j63.h);
        tn tnVar = new tn(false, false, false);
        this.a = tnVar;
        tnVar.b = 21;
        tnVar.w(ol.M(11.0f));
        tnVar.setCallback(view);
        this.b = new id0(i, view, ol.M(18.0f), ol.M(8.33f), ol.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.q0(ol.M(5.0f));
        paint.setColor(TLObject.FLAG_30);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.F = radialProgress2;
        radialProgress2.setCircleRadius(ol.M(18.0f));
        radialProgress2.d = -1;
        this.J = ms3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, t87 t87Var) {
        TLRPC.PhotoSize x = qe4.x(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize x2 = qe4.x(photo.sizes, ol.M(36.0f), false, x, true);
        this.c.Z(dr5.f(x2, photo), "36_36", dr5.f(x, photo), "36_36_b", null, x2 != null ? x2.size : 0L, null, t87Var, 1);
    }

    public final void b(boolean z) {
        if (this.G.n4() || this.G.Y2()) {
            return;
        }
        if (TextUtils.isEmpty(this.I) || !qe4.H(this.e).U(this.I)) {
            f(this.w ? 0 : 4, z);
        } else {
            f(3, z);
        }
    }

    public final void c(Canvas canvas) {
        int w0;
        Rect bounds = getBounds();
        int M = ol.M(this.f ? 56.33f : 19.0f);
        if (this.E.e > 0.0f) {
            ya6 ya6Var = this.b.c.d;
            float f = ya6Var.c.a;
            int i = (int) ya6Var.f.a;
            int V1 = (bounds.right - M) - ol.V1(f, ol.M(2.0f), ol.M(4.0f) + i);
            if (f > 0.0f) {
                id0 id0Var = this.b;
                id0Var.i = (int) (this.E.e * 255.0f);
                id0Var.setBounds((bounds.right - M) - i, bounds.bottom - ol.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - ol.M(21.33f);
            tn tnVar = this.a;
            tnVar.C = (int) (this.E.e * 255.0f);
            tnVar.setBounds(bounds.left, ol.M(15.0f) + M2, V1, M2 - ol.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = ol.M(36.0f);
            Rect rect = ol.Q;
            rect.set(ny6.x(9.0f, bounds.right, M3), ny6.x(4.0f, bounds.bottom, M3), bounds.right - ol.M(9.0f), bounds.bottom - ol.M(4.0f));
            RectF rectF = ol.P;
            rectF.set(rect);
            this.F.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.j0(rect);
            if (!this.n || this.r) {
                this.c.h(canvas, null);
            }
            if (this.w || this.n) {
                if (!this.n || this.r) {
                    canvas.drawRoundRect(rectF, ol.M(5.0f), ol.M(5.0f), this.x);
                } else {
                    this.y.setColor(lo2.o(xtb.w0(null, this.G.O3() ? xtb.Wc : xtb.Vc, false), 16));
                    canvas.drawRoundRect(rectF, ol.M(5.0f), ol.M(5.0f), this.y);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = z00.e(a.b, R.drawable.media_link_24);
                    this.s = drawable;
                }
                wp wpVar = this.H;
                if (this.r) {
                    w0 = -1;
                } else {
                    w0 = xtb.w0(null, this.G.O3() ? xtb.jc : xtb.ee, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                wpVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) wpVar.c;
                if (porterDuffColorFilter == null || wpVar.b != w0 || ((PorterDuff.Mode) wpVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(w0, mode);
                    wpVar.c = porterDuffColorFilter;
                    wpVar.b = w0;
                    wpVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                ct3.e(this.s, rectF.centerX(), rectF.centerY(), ol.M(24.0f), ol.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.K) {
                this.F.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        id0 id0Var = this.b;
        float c = this.a.c() + id0Var.c.d.f.a;
        float M = id0Var.c.d.c.a * ol.M(4.0f);
        float f2 = this.E.e;
        return (f * f2) + (M * f2) + c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        return this.a.d + (this.L > 0 ? ol.M((r2 * 9.34f) + 8.66f) : 0);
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
    public final void g(t87 t87Var, TLRPC.MessageMedia messageMedia, t87 t87Var2, String str, boolean z) {
        ImageReceiver imageReceiver;
        boolean z2;
        boolean z3;
        TLRPC.GeoPoint geoPoint;
        this.G = t87Var;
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
                    a(photo, t87Var2);
                } else {
                    imageReceiver2.f();
                }
            } else {
                if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
                        TLRPC.Document document = tL_messageMediaDocument.document;
                        if (document != null) {
                            this.I = !TextUtils.isEmpty(str) ? str : t87.U0(messageMedia);
                            if (t87.J4(tL_messageMediaDocument.document)) {
                                TLRPC.PhotoSize x = qe4.x(document.thumbs, 40, false, null, false);
                                TLRPC.PhotoSize x2 = qe4.x(document.thumbs, ol.M(36.0f), false, x, true);
                                this.w = true;
                                this.K = true;
                                dr5 f = dr5.f(x2, document);
                                dr5 f2 = dr5.f(x, document);
                                imageReceiver = imageReceiver2;
                                imageReceiver.Z(f, "36_36", f2, "36_36_b", null, x2 != null ? x2.size : 0L, null, t87Var2, 1);
                            } else {
                                imageReceiver = imageReceiver2;
                                boolean z4 = t87.t4(document) || t87.M4(document);
                                boolean K2 = t87.K2(document, true);
                                if (z4 || K2) {
                                    imageReceiver.c0(dr5.b(document), "36_36", mr3.f(document, xtb.cd, 1.0f, null), document.size, z4 ? "webp" : null, t87Var2, 1);
                                }
                                z2 = false;
                            }
                        }
                    } else if (((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) && (geoPoint = messageMedia.geo) != null) {
                        int min = Math.min(2, (int) Math.ceil(ol.p));
                        int i = b4d.i;
                        dr5 p = dr5.p(b4d.a(geoPoint.lat, geoPoint._long, geoPoint.access_hash, 36, 36, 13, min));
                        imageReceiver = imageReceiver2;
                        imageReceiver.a0(p, null, null, null, null, t87Var2, 0);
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
                        radialProgress2.setColors(0, 0, xtb.w0(null, xtb.ef, false), xtb.w0(null, xtb.ff, false));
                    } else {
                        int i2 = xtb.cf;
                        int w0 = xtb.w0(null, i2, false);
                        int i3 = xtb.df;
                        int w02 = xtb.w0(null, i3, false);
                        int i4 = xtb.ef;
                        int w03 = xtb.w0(null, i4, false);
                        int i5 = xtb.ff;
                        radialProgress2.setColors(w0, w02, w03, xtb.w0(null, i5, false));
                        radialProgress2.g(i2, i3, i4, i5);
                    }
                    if (!TextUtils.equals(str2, this.I)) {
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        int i6 = this.e;
                        if (!isEmpty) {
                            ms3.q(i6).v(this);
                        }
                        if (!TextUtils.isEmpty(this.I)) {
                            ms3.q(i6).a(this.I, null, this);
                        }
                    }
                    b(z);
                }
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
                this.K = true;
                this.I = !TextUtils.isEmpty(str) ? str : t87.U0(messageMedia);
                a(tL_messageMediaPhoto.photo, t87Var2);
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

    @Override // ks3
    public final int getObserverTag() {
        return this.J;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // ks3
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
        this.a.t(i > 0 ? pf6.S(null, i) : null, z, true);
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override // ks3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.F.o(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    @Override // ks3
    public final void B(boolean z) {
    }

    @Override // ks3
    public final void O(String str) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
