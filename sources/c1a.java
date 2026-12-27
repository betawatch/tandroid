// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class c1a implements ax3 {
    public static ColorMatrixColorFilter Y;
    public final boolean H;
    public final float I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public int Q;
    public final int R;
    public final int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public View W;
    public final i2a X;
    public final m2a a;
    public final TL_iv.PageBlock b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public Bitmap e;
    public RadialProgress2 f;
    public final TLRPC.Photo h;
    public final TLRPC.PhotoSize n;
    public final TLRPC.TL_photoStrippedSize r;
    public final TLRPC.Document s;
    public final TLRPC.PhotoSize w;
    public final TLRPC.TL_photoStrippedSize x;
    public final boolean y;

    public c1a(m2a m2aVar, TL_iv.pageBlockVideo pageblockvideo) {
        float f;
        int i;
        this.c = new ImageReceiver(null);
        this.d = new ImageReceiver(null);
        this.O = -1;
        this.R = an.M(48.0f);
        this.X = new i2a();
        this.a = m2aVar;
        this.b = pageblockvideo;
        this.h = null;
        this.n = null;
        this.r = null;
        TLRPC.Document s = m2aVar.s(pageblockvideo.video_id);
        this.s = s;
        boolean W4 = vh7.W4(s);
        this.H = W4;
        this.y = W4 || vh7.E3(s, false);
        if (s != null) {
            this.w = hk4.y(s.thumbs, e38.q5, false, null, true);
            this.x = hk4.T(s.thumbs);
        } else {
            this.w = null;
            this.x = null;
        }
        if (s != null) {
            for (int i2 = 0; i2 < this.s.attributes.size(); i2++) {
                TLRPC.DocumentAttribute documentAttribute = this.s.attributes.get(i2);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && (i = documentAttribute.h) > 0) {
                    f = documentAttribute.w / i;
                    break;
                }
            }
        }
        f = 1.0f;
        this.I = f;
        this.S = cx3.q(m2aVar.a).k();
        ImageReceiver imageReceiver = this.c;
        imageReceiver.C1 = true;
        this.d.C1 = true;
        imageReceiver.k1 = new b1a(this);
    }

    @Override // ax3
    public final void F(boolean z) {
        m(this.W, false);
    }

    @Override // ax3
    public final void S(String str) {
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null) {
            radialProgress2.n(true, 1.0f);
        }
        if (this.y && (a() || this.V)) {
            b(true);
        }
        m(this.W, true);
    }

    public final boolean a() {
        if (this.H) {
            boolean z = pxa.a;
            return il6.e(1024);
        }
        boolean z2 = pxa.a;
        return il6.e(2048);
    }

    public final void b(boolean z) {
        TLRPC.PhotoSize photoSize;
        ImageReceiver imageReceiver = this.c;
        m2a m2aVar = this.a;
        TLRPC.Photo photo = this.h;
        if (photo != null && (photoSize = this.n) != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.r;
            oz5 i = tL_photoStrippedSize != null ? oz5.i(tL_photoStrippedSize, photo) : null;
            imageReceiver.R = oz5.i(photoSize, photo);
            if (z) {
                imageReceiver.X(null, null, oz5.i(photoSize, photo), null, i, "b1", null, photoSize.size, null, m2aVar.b, 1);
                return;
            } else {
                imageReceiver.X(null, null, null, null, i, "b1", null, photoSize.size, null, m2aVar.b, 1);
                return;
            }
        }
        TLRPC.Document document = this.s;
        if (document != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize2 = this.x;
            oz5 c = tL_photoStrippedSize2 != null ? oz5.c(tL_photoStrippedSize2, document) : null;
            TLRPC.PhotoSize photoSize2 = this.w;
            oz5 c2 = photoSize2 != null ? oz5.c(photoSize2, document) : null;
            imageReceiver.R = oz5.b(document);
            if (!z || !this.y || (!a() && !this.V)) {
                imageReceiver.X(null, null, c2, null, c, "b1", null, document.size, "mp4", m2aVar.b, 1);
                return;
            }
            imageReceiver.x0 = true;
            imageReceiver.L(1);
            imageReceiver.X(oz5.b(document), "g", c2, null, c, "b1", null, document.size, "mp4", m2aVar.b, 1);
        }
    }

    public final void c(Canvas canvas) {
        Bitmap m;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g(canvas);
        if (h()) {
            i2a i2aVar = this.X;
            if (!i2aVar.b()) {
                ImageReceiver imageReceiver2 = this.d;
                if ((imageReceiver2.m() == null || imageReceiver.l() == null) && (m = imageReceiver.m()) != null && !m.isRecycled() && (m != this.e || imageReceiver2.m() == null)) {
                    this.e = m;
                    imageReceiver2.e0(Utilities.D(m, false));
                    ColorMatrixColorFilter colorMatrixColorFilter = Y;
                    if (colorMatrixColorFilter == null) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        an.p2(colorMatrix, 0.9f);
                        an.i(colorMatrix, 0.6f);
                        ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                        Y = colorMatrixColorFilter2;
                        colorMatrixColorFilter = colorMatrixColorFilter2;
                    }
                    imageReceiver2.r1 = colorMatrixColorFilter;
                }
                float f = imageReceiver.O0;
                float f2 = imageReceiver.P0;
                float f3 = imageReceiver.Q0;
                float f4 = imageReceiver.R0;
                if (f3 <= 0.0f || f4 <= 0.0f) {
                    return;
                }
                canvas.save();
                canvas.clipRect(f, f2, f + f3, f2 + f4);
                i2aVar.a(canvas);
                if (imageReceiver2.m() != null) {
                    imageReceiver2.h0(f, f2, f3, f4);
                    imageReceiver2.setAlpha(imageReceiver.l1);
                    imageReceiver2.g(canvas);
                }
                m2a m2aVar = this.a;
                View view = m2aVar.Q;
                q8b q8bVar = null;
                if (view != null) {
                    q8b q8bVar2 = m2aVar.R;
                    if (q8bVar2 == null || !q8bVar2.i) {
                        q8bVar = q8bVar2;
                    } else {
                        m2aVar.R = null;
                    }
                    if (q8bVar == null) {
                        q8bVar = q8b.e(view);
                        m2aVar.R = q8bVar;
                    }
                }
                if (q8bVar != null) {
                    canvas.translate(f, f2);
                    q8bVar.c(canvas, this.W, Math.round(f3), Math.round(f4), imageReceiver.l1, false);
                }
                canvas.restore();
                View view2 = this.W;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            }
        }
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 == null || this.O == -1) {
            return;
        }
        radialProgress2.draw(canvas);
    }

    public final void d(View view) {
        RadialProgress2 radialProgress2 = this.f;
        int i = this.R;
        if (radialProgress2 != null || view == null) {
            if (radialProgress2 == null || view == null) {
                return;
            }
            radialProgress2.l(view);
            RadialProgress2 radialProgress22 = this.f;
            int i2 = this.P;
            int i3 = this.Q;
            radialProgress22.o(i2, i3, i2 + i, i + i3);
            return;
        }
        RadialProgress2 radialProgress23 = new RadialProgress2(view, null);
        this.f = radialProgress23;
        radialProgress23.d = -1;
        radialProgress23.setColors(1711276032, 2130706432, -1, -2500135);
        RadialProgress2 radialProgress24 = this.f;
        int i4 = this.P;
        int i5 = this.Q;
        radialProgress24.o(i4, i5, i4 + i, i + i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e() {
        int i = this.a.a;
        TLRPC.PhotoSize photoSize = this.n;
        if (photoSize != null) {
            hk4.I(i);
            File M = hk4.M(photoSize, null, true, true);
            hk4.I(i);
            File M2 = hk4.M(photoSize, null, false, true);
            return M.exists() || (M2 != null && M2.exists());
        }
        TLRPC.Document document = this.s;
        if (document != null) {
            hk4.I(i);
            File L = hk4.L(document);
            hk4.I(i);
            File M3 = hk4.M(document, null, true, true);
            if ((L == null || !L.exists()) && (M3 == null || !M3.exists())) {
            }
        }
    }

    public final CharSequence f() {
        String M0 = qo6.M0(this.y ? 2131753886 : 2131753901, null);
        return (!h() || this.X.b()) ? M0 : TextUtils.concat(M0, ", ", qo6.M0(2131744715, null));
    }

    public final boolean g(float f, float f2) {
        if (f < this.J || f > r0 + this.L) {
            return false;
        }
        int i = this.K;
        return f2 >= ((float) i) && f2 <= ((float) (i + this.M));
    }

    @Override // ax3
    public final int getObserverTag() {
        return this.S;
    }

    public final boolean h() {
        TL_iv.PageBlock pageBlock = this.b;
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            return ((TL_iv.pageBlockPhoto) pageBlock).spoiler;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            return ((TL_iv.pageBlockVideo) pageBlock).spoiler;
        }
        return false;
    }

    @Override // ax3
    public final void i(long j, long j2) {
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null) {
            radialProgress2.n(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        }
        if (this.O != 1) {
            m(this.W, true);
        }
    }

    public final boolean j(View view) {
        if (h()) {
            i2a i2aVar = this.X;
            if (!i2aVar.b && i2aVar.f == null) {
                ImageReceiver imageReceiver = this.c;
                float f = imageReceiver.Q0;
                float f2 = imageReceiver.R0;
                i2aVar.c(view, (f / 2.0f) + imageReceiver.O0, (f2 / 2.0f) + imageReceiver.P0, f, f2);
                return true;
            }
        }
        m2a m2aVar = this.a;
        pf2 pf2Var = m2aVar.F;
        if (pf2Var == null) {
            return false;
        }
        pf2Var.R0(m2aVar.E, this.b);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(View view, MotionEvent motionEvent) {
        boolean z;
        pf2 pf2Var;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean g = g(x, y);
        int i = this.O;
        if (i != -1) {
            if (x >= this.P) {
                int i2 = this.R;
                if (x <= r10 + i2) {
                    if (y >= this.Q && y <= r3 + i2) {
                        z = true;
                        if (actionMasked != 0) {
                            if (g) {
                                if (!z && i != 0 && i != 2) {
                                    this.U = true;
                                    return true;
                                }
                                this.T = true;
                                if (view != null) {
                                    view.invalidate();
                                    return true;
                                }
                            }
                        }
                        if (actionMasked != 1) {
                            if (actionMasked != 3) {
                                return this.U || this.T;
                            }
                            this.U = false;
                            this.T = false;
                            return false;
                        }
                        boolean z2 = this.T;
                        TL_iv.PageBlock pageBlock = this.b;
                        m2a m2aVar = this.a;
                        ImageReceiver imageReceiver = this.c;
                        if (!z2) {
                            if (this.U) {
                                this.U = false;
                                if (g) {
                                    if (view != null) {
                                        view.playSoundEffect(0);
                                    }
                                    if (h()) {
                                        i2a i2aVar = this.X;
                                        if (!i2aVar.b && i2aVar.f == null) {
                                            float f = imageReceiver.Q0;
                                            float f2 = imageReceiver.R0;
                                            i2aVar.c(view, imageReceiver.O0 + (f / 2.0f), (f2 / 2.0f) + imageReceiver.P0, f, f2);
                                            return true;
                                        }
                                    }
                                    pf2 pf2Var2 = m2aVar.F;
                                    if (pf2Var2 != null) {
                                        pf2Var2.R0(m2aVar.E, pageBlock);
                                        return true;
                                    }
                                }
                            }
                        }
                        this.T = false;
                        if (view != null) {
                            view.playSoundEffect(0);
                            view.invalidate();
                        }
                        int i3 = this.O;
                        if (i3 == 0) {
                            this.V = true;
                            RadialProgress2 radialProgress2 = this.f;
                            if (radialProgress2 != null) {
                                radialProgress2.n(true, 0.0f);
                            }
                            b(true);
                            this.O = 1;
                            RadialProgress2 radialProgress22 = this.f;
                            if (radialProgress22 != null) {
                                radialProgress22.setIcon(3, true, true);
                            }
                            if (view != null) {
                                view.invalidate();
                                return true;
                            }
                        } else if (i3 == 1) {
                            this.V = false;
                            imageReceiver.c();
                            this.O = 0;
                            RadialProgress2 radialProgress23 = this.f;
                            if (radialProgress23 != null) {
                                radialProgress23.setIcon(2, false, true);
                            }
                            if (view != null) {
                                view.invalidate();
                                return true;
                            }
                        } else if (i3 == 2) {
                            this.V = true;
                            imageReceiver.x0 = true;
                            b(true);
                            imageReceiver.v0(false);
                            this.O = -1;
                            RadialProgress2 radialProgress24 = this.f;
                            if (radialProgress24 != null) {
                                radialProgress24.setIcon(4, false, true);
                            }
                            if (view != null) {
                                view.invalidate();
                                return true;
                            }
                        } else if (i3 == 3 && (pf2Var = m2aVar.F) != null) {
                            pf2Var.R0(m2aVar.E, pageBlock);
                            return true;
                        }
                    }
                }
            }
        }
        z = false;
        if (actionMasked != 0) {
        }
    }

    public final void l(int i, int i2, int i3, int i4) {
        this.J = i;
        this.K = i2;
        this.L = i3;
        this.M = i4;
        this.c.h0(i, i2, i3, i4);
        int i5 = this.R;
        int h = g19.h(i3, i5, 2, i);
        this.P = h;
        int h2 = g19.h(i4, i5, 2, i2);
        this.Q = h2;
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null) {
            radialProgress2.o(h, h2, h + i5, i5 + h2);
        }
        int i6 = this.a.a;
        boolean z = true;
        TLRPC.Document document = this.s;
        boolean z2 = document == null ? (cx3.q(i6).m() & 1) != 0 : !(this.y && !(a() && cx3.q(i6).c(4, document.size)));
        this.N = z2;
        if (!z2 && !e()) {
            z = false;
        }
        b(z);
    }

    public final void m(View view, boolean z) {
        String t;
        int i = this.a.a;
        if (view == null) {
            view = this.W;
        }
        d(view);
        TLRPC.PhotoSize photoSize = this.n;
        if (photoSize != null) {
            t = hk4.t(null, photoSize);
        } else {
            TLRPC.Document document = this.s;
            t = document != null ? hk4.t(null, document) : null;
        }
        if (TextUtils.isEmpty(t)) {
            this.O = -1;
            RadialProgress2 radialProgress2 = this.f;
            if (radialProgress2 != null) {
                radialProgress2.setIcon(4, false, false);
                return;
            }
            return;
        }
        ImageReceiver imageReceiver = this.c;
        fo l = imageReceiver.l();
        boolean z2 = l != null && (l.s() || imageReceiver.E());
        boolean e = e();
        boolean z3 = this.H;
        boolean z4 = this.y;
        if (e || (z4 && z2)) {
            cx3.q(i).v(this);
            if (z3 && !z2) {
                this.O = 3;
                RadialProgress2 radialProgress22 = this.f;
                if (radialProgress22 != null) {
                    radialProgress22.setIcon(0, false, z);
                }
            } else if (!z4 || z2 || a() || this.V) {
                this.O = -1;
                RadialProgress2 radialProgress23 = this.f;
                if (radialProgress23 != null) {
                    radialProgress23.setIcon(4, false, z);
                }
            } else {
                this.O = 2;
                RadialProgress2 radialProgress24 = this.f;
                if (radialProgress24 != null) {
                    radialProgress24.setIcon(8, false, z);
                }
            }
        } else {
            cx3.q(i).a(t, null, this);
            if (this.N || this.V || hk4.I(i).V(t)) {
                this.O = 1;
                Float s = nz5.z().s(t);
                r3 = s != null ? s.floatValue() : 0.0f;
                RadialProgress2 radialProgress25 = this.f;
                if (radialProgress25 != null) {
                    radialProgress25.setIcon(3, true, z);
                }
            } else if (z3) {
                this.O = 3;
                RadialProgress2 radialProgress26 = this.f;
                if (radialProgress26 != null) {
                    radialProgress26.setIcon(0, true, z);
                }
            } else {
                this.O = 0;
                RadialProgress2 radialProgress27 = this.f;
                if (radialProgress27 != null) {
                    radialProgress27.setIcon(2, true, z);
                }
            }
            RadialProgress2 radialProgress28 = this.f;
            if (radialProgress28 != null) {
                radialProgress28.n(false, r3);
            }
        }
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // ax3
    public final void n(long j, long j2) {
    }

    public c1a(m2a m2aVar, TL_iv.pageBlockPhoto pageblockphoto) {
        TLRPC.PhotoSize photoSize;
        int i;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.O = -1;
        this.R = an.M(48.0f);
        this.X = new i2a();
        this.a = m2aVar;
        this.b = pageblockphoto;
        TLRPC.Photo u = m2aVar.u(pageblockphoto.photo_id);
        this.h = u;
        if (u != null) {
            photoSize = hk4.y(u.sizes, an.b1(false), false, null, false);
            this.n = photoSize;
            this.r = hk4.T(u.sizes);
        } else {
            this.n = null;
            this.r = null;
            photoSize = null;
        }
        this.s = null;
        this.w = null;
        this.x = null;
        this.y = false;
        this.H = false;
        this.I = (photoSize == null || (i = photoSize.h) <= 0) ? 1.0f : photoSize.w / i;
        this.S = cx3.q(m2aVar.a).k();
        imageReceiver.C1 = true;
        imageReceiver2.C1 = true;
    }
}
