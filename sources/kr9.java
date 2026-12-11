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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kr9 implements ss3 {
    public static ColorMatrixColorFilter V;
    public final boolean E;
    public final float F;
    public int G;
    public int H;
    public int I;
    public int J;
    public boolean K;
    public int L;
    public int M;
    public int N;
    public final int O;
    public final int P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public View T;
    public final qs9 U;
    public final us9 a;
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

    public kr9(us9 us9Var, TL_iv.pageBlockVideo pageblockvideo) {
        float f;
        int i;
        this.c = new ImageReceiver(null);
        this.d = new ImageReceiver(null);
        this.L = -1;
        this.O = am.M(48.0f);
        this.U = new qs9();
        this.a = us9Var;
        this.b = pageblockvideo;
        this.h = null;
        this.n = null;
        this.r = null;
        TLRPC.Document s = us9Var.s(pageblockvideo.video_id);
        this.s = s;
        boolean K4 = ca7.K4(s);
        this.E = K4;
        this.y = K4 || ca7.t3(s, false);
        if (s != null) {
            this.w = gf4.x(s.thumbs, ru7.q5, false, null, true);
            this.x = gf4.S(s.thumbs);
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
        this.F = f;
        this.P = us3.q(us9Var.a).k();
        ImageReceiver imageReceiver = this.c;
        imageReceiver.A1 = true;
        this.d.A1 = true;
        imageReceiver.h1 = new jr9(this);
    }

    @Override // ss3
    public final void C(boolean z) {
        n(this.T, false);
    }

    @Override // ss3
    public final void O(String str) {
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null) {
            radialProgress2.o(true, 1.0f);
        }
        if (this.y && (a() || this.S)) {
            b(true);
        }
        n(this.T, true);
    }

    public final boolean a() {
        if (this.E) {
            boolean z = uma.a;
            return ae6.e(1024);
        }
        boolean z2 = uma.a;
        return ae6.e(2048);
    }

    public final void b(boolean z) {
        TLRPC.PhotoSize photoSize;
        ImageReceiver imageReceiver = this.c;
        us9 us9Var = this.a;
        TLRPC.Photo photo = this.h;
        if (photo != null && (photoSize = this.n) != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.r;
            vs5 i = tL_photoStrippedSize != null ? vs5.i(tL_photoStrippedSize, photo) : null;
            imageReceiver.O = vs5.i(photoSize, photo);
            if (z) {
                imageReceiver.Y(null, null, vs5.i(photoSize, photo), null, i, "b1", null, photoSize.size, null, us9Var.b, 1);
                return;
            } else {
                imageReceiver.Y(null, null, null, null, i, "b1", null, photoSize.size, null, us9Var.b, 1);
                return;
            }
        }
        TLRPC.Document document = this.s;
        if (document != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize2 = this.x;
            vs5 c = tL_photoStrippedSize2 != null ? vs5.c(tL_photoStrippedSize2, document) : null;
            TLRPC.PhotoSize photoSize2 = this.w;
            vs5 c2 = photoSize2 != null ? vs5.c(photoSize2, document) : null;
            imageReceiver.O = vs5.b(document);
            if (!z || !this.y || (!a() && !this.S)) {
                imageReceiver.Y(null, null, c2, null, c, "b1", null, document.size, "mp4", us9Var.b, 1);
                return;
            }
            imageReceiver.u0 = true;
            imageReceiver.M(1);
            imageReceiver.Y(vs5.b(document), "g", c2, null, c, "b1", null, document.size, "mp4", us9Var.b, 1);
        }
    }

    public final void c(Canvas canvas) {
        Bitmap n;
        ImageReceiver imageReceiver = this.c;
        pxa pxaVar = null;
        imageReceiver.h(canvas, null);
        if (i()) {
            qs9 qs9Var = this.U;
            if (!qs9Var.b()) {
                ImageReceiver imageReceiver2 = this.d;
                if ((imageReceiver2.n() == null || imageReceiver.m() == null) && (n = imageReceiver.n()) != null && !n.isRecycled() && (n != this.e || imageReceiver2.n() == null)) {
                    this.e = n;
                    imageReceiver2.f0(Utilities.D(n, false));
                    ColorMatrixColorFilter colorMatrixColorFilter = V;
                    if (colorMatrixColorFilter == null) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        am.o2(colorMatrix, 0.9f);
                        am.i(colorMatrix, 0.6f);
                        ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                        V = colorMatrixColorFilter2;
                        colorMatrixColorFilter = colorMatrixColorFilter2;
                    }
                    imageReceiver2.p1 = colorMatrixColorFilter;
                }
                float f = imageReceiver.L0;
                float f2 = imageReceiver.M0;
                float f3 = imageReceiver.N0;
                float f4 = imageReceiver.O0;
                if (f3 <= 0.0f || f4 <= 0.0f) {
                    return;
                }
                canvas.save();
                canvas.clipRect(f, f2, f + f3, f2 + f4);
                qs9Var.a(canvas);
                if (imageReceiver2.n() != null) {
                    imageReceiver2.i0(f, f2, f3, f4);
                    imageReceiver2.setAlpha(imageReceiver.i1);
                    imageReceiver2.h(canvas, null);
                }
                us9 us9Var = this.a;
                View view = us9Var.Q;
                if (view != null) {
                    pxa pxaVar2 = us9Var.R;
                    if (pxaVar2 == null || !pxaVar2.i) {
                        pxaVar = pxaVar2;
                    } else {
                        us9Var.R = null;
                    }
                    if (pxaVar == null) {
                        pxaVar = pxa.e(view);
                        us9Var.R = pxaVar;
                    }
                }
                if (pxaVar != null) {
                    canvas.translate(f, f2);
                    pxaVar.c(canvas, this.T, Math.round(f3), Math.round(f4), imageReceiver.i1, false);
                }
                canvas.restore();
                View view2 = this.T;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            }
        }
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 == null || this.L == -1) {
            return;
        }
        radialProgress2.draw(canvas);
    }

    public final void d(View view) {
        RadialProgress2 radialProgress2 = this.f;
        int i = this.O;
        if (radialProgress2 != null || view == null) {
            if (radialProgress2 == null || view == null) {
                return;
            }
            radialProgress2.m(view);
            RadialProgress2 radialProgress22 = this.f;
            int i2 = this.M;
            int i3 = this.N;
            radialProgress22.p(i2, i3, i2 + i, i + i3);
            return;
        }
        RadialProgress2 radialProgress23 = new RadialProgress2(view, null);
        this.f = radialProgress23;
        radialProgress23.d = -1;
        radialProgress23.setColors(1711276032, 2130706432, -1, -2500135);
        RadialProgress2 radialProgress24 = this.f;
        int i4 = this.M;
        int i5 = this.N;
        radialProgress24.p(i4, i5, i4 + i, i + i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e() {
        int i = this.a.a;
        TLRPC.PhotoSize photoSize = this.n;
        if (photoSize != null) {
            gf4.H(i);
            File L = gf4.L(photoSize, null, true, true);
            gf4.H(i);
            File L2 = gf4.L(photoSize, null, false, true);
            return L.exists() || (L2 != null && L2.exists());
        }
        TLRPC.Document document = this.s;
        if (document != null) {
            gf4.H(i);
            File K = gf4.K(document);
            gf4.H(i);
            File L3 = gf4.L(document, null, true, true);
            if ((K == null || !K.exists()) && (L3 == null || !L3.exists())) {
            }
        }
    }

    public final CharSequence f() {
        String M0 = jh6.M0(this.y ? 2131753918 : 2131753933, null);
        return (!i() || this.U.b()) ? M0 : TextUtils.concat(M0, ", ", jh6.M0(2131744838, null));
    }

    public final boolean g(float f, float f2) {
        if (f < this.G || f > r0 + this.I) {
            return false;
        }
        int i = this.H;
        return f2 >= ((float) i) && f2 <= ((float) (i + this.J));
    }

    @Override // ss3
    public final int getObserverTag() {
        return this.P;
    }

    @Override // ss3
    public final void h(long j, long j2) {
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null) {
            radialProgress2.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        }
        if (this.L != 1) {
            n(this.T, true);
        }
    }

    public final boolean i() {
        TL_iv.PageBlock pageBlock = this.b;
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            return ((TL_iv.pageBlockPhoto) pageBlock).spoiler;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            return ((TL_iv.pageBlockVideo) pageBlock).spoiler;
        }
        return false;
    }

    public final boolean j(View view) {
        if (i()) {
            qs9 qs9Var = this.U;
            if (!qs9Var.b && qs9Var.f == null) {
                ImageReceiver imageReceiver = this.c;
                float f = imageReceiver.N0;
                float f2 = imageReceiver.O0;
                qs9Var.c(view, (f / 2.0f) + imageReceiver.L0, (f2 / 2.0f) + imageReceiver.M0, f, f2);
                return true;
            }
        }
        us9 us9Var = this.a;
        nd2 nd2Var = us9Var.F;
        if (nd2Var == null) {
            return false;
        }
        nd2Var.S0(us9Var.E, this.b);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(View view, MotionEvent motionEvent) {
        boolean z;
        nd2 nd2Var;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean g = g(x, y);
        int i = this.L;
        if (i != -1) {
            if (x >= this.M) {
                int i2 = this.O;
                if (x <= r10 + i2) {
                    if (y >= this.N && y <= r3 + i2) {
                        z = true;
                        if (actionMasked != 0) {
                            if (g) {
                                if (!z && i != 0 && i != 2) {
                                    this.R = true;
                                    return true;
                                }
                                this.Q = true;
                                if (view != null) {
                                    view.invalidate();
                                    return true;
                                }
                            }
                        }
                        if (actionMasked != 1) {
                            if (actionMasked != 3) {
                                return this.R || this.Q;
                            }
                            this.R = false;
                            this.Q = false;
                            return false;
                        }
                        boolean z2 = this.Q;
                        TL_iv.PageBlock pageBlock = this.b;
                        us9 us9Var = this.a;
                        ImageReceiver imageReceiver = this.c;
                        if (!z2) {
                            if (this.R) {
                                this.R = false;
                                if (g) {
                                    if (view != null) {
                                        view.playSoundEffect(0);
                                    }
                                    if (i()) {
                                        qs9 qs9Var = this.U;
                                        if (!qs9Var.b && qs9Var.f == null) {
                                            float f = imageReceiver.N0;
                                            float f2 = imageReceiver.O0;
                                            qs9Var.c(view, imageReceiver.L0 + (f / 2.0f), (f2 / 2.0f) + imageReceiver.M0, f, f2);
                                            return true;
                                        }
                                    }
                                    nd2 nd2Var2 = us9Var.F;
                                    if (nd2Var2 != null) {
                                        nd2Var2.S0(us9Var.E, pageBlock);
                                        return true;
                                    }
                                }
                            }
                        }
                        this.Q = false;
                        if (view != null) {
                            view.playSoundEffect(0);
                            view.invalidate();
                        }
                        int i3 = this.L;
                        if (i3 == 0) {
                            this.S = true;
                            RadialProgress2 radialProgress2 = this.f;
                            if (radialProgress2 != null) {
                                radialProgress2.o(true, 0.0f);
                            }
                            b(true);
                            this.L = 1;
                            RadialProgress2 radialProgress22 = this.f;
                            if (radialProgress22 != null) {
                                radialProgress22.setIcon(3, true, true);
                            }
                            if (view != null) {
                                view.invalidate();
                                return true;
                            }
                        } else if (i3 == 1) {
                            this.S = false;
                            imageReceiver.c();
                            this.L = 0;
                            RadialProgress2 radialProgress23 = this.f;
                            if (radialProgress23 != null) {
                                radialProgress23.setIcon(2, false, true);
                            }
                            if (view != null) {
                                view.invalidate();
                                return true;
                            }
                        } else if (i3 == 2) {
                            this.S = true;
                            imageReceiver.u0 = true;
                            b(true);
                            imageReceiver.w0(false);
                            this.L = -1;
                            RadialProgress2 radialProgress24 = this.f;
                            if (radialProgress24 != null) {
                                radialProgress24.setIcon(4, false, true);
                            }
                            if (view != null) {
                                view.invalidate();
                                return true;
                            }
                        } else if (i3 == 3 && (nd2Var = us9Var.F) != null) {
                            nd2Var.S0(us9Var.E, pageBlock);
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
        this.G = i;
        this.H = i2;
        this.I = i3;
        this.J = i4;
        this.c.i0(i, i2, i3, i4);
        int i5 = this.O;
        int g = zr8.g(i3, i5, 2, i);
        this.M = g;
        int g2 = zr8.g(i4, i5, 2, i2);
        this.N = g2;
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null) {
            radialProgress2.p(g, g2, g + i5, i5 + g2);
        }
        int i6 = this.a.a;
        boolean z = true;
        TLRPC.Document document = this.s;
        boolean z2 = document == null ? (us3.q(i6).m() & 1) != 0 : !(this.y && !(a() && us3.q(i6).c(4, document.size)));
        this.K = z2;
        if (!z2 && !e()) {
            z = false;
        }
        b(z);
    }

    public final void n(View view, boolean z) {
        String s;
        int i = this.a.a;
        if (view == null) {
            view = this.T;
        }
        d(view);
        TLRPC.PhotoSize photoSize = this.n;
        if (photoSize != null) {
            s = gf4.s(null, photoSize);
        } else {
            TLRPC.Document document = this.s;
            s = document != null ? gf4.s(null, document) : null;
        }
        if (TextUtils.isEmpty(s)) {
            this.L = -1;
            RadialProgress2 radialProgress2 = this.f;
            if (radialProgress2 != null) {
                radialProgress2.setIcon(4, false, false);
                return;
            }
            return;
        }
        ImageReceiver imageReceiver = this.c;
        en m = imageReceiver.m();
        boolean z2 = m != null && (m.s() || imageReceiver.F());
        boolean e = e();
        boolean z3 = this.E;
        boolean z4 = this.y;
        if (e || (z4 && z2)) {
            us3.q(i).v(this);
            if (z3 && !z2) {
                this.L = 3;
                RadialProgress2 radialProgress22 = this.f;
                if (radialProgress22 != null) {
                    radialProgress22.setIcon(0, false, z);
                }
            } else if (!z4 || z2 || a() || this.S) {
                this.L = -1;
                RadialProgress2 radialProgress23 = this.f;
                if (radialProgress23 != null) {
                    radialProgress23.setIcon(4, false, z);
                }
            } else {
                this.L = 2;
                RadialProgress2 radialProgress24 = this.f;
                if (radialProgress24 != null) {
                    radialProgress24.setIcon(8, false, z);
                }
            }
        } else {
            us3.q(i).a(s, null, this);
            if (this.K || this.S || gf4.H(i).U(s)) {
                this.L = 1;
                Float s2 = us5.z().s(s);
                r3 = s2 != null ? s2.floatValue() : 0.0f;
                RadialProgress2 radialProgress25 = this.f;
                if (radialProgress25 != null) {
                    radialProgress25.setIcon(3, true, z);
                }
            } else if (z3) {
                this.L = 3;
                RadialProgress2 radialProgress26 = this.f;
                if (radialProgress26 != null) {
                    radialProgress26.setIcon(0, true, z);
                }
            } else {
                this.L = 0;
                RadialProgress2 radialProgress27 = this.f;
                if (radialProgress27 != null) {
                    radialProgress27.setIcon(2, true, z);
                }
            }
            RadialProgress2 radialProgress28 = this.f;
            if (radialProgress28 != null) {
                radialProgress28.o(false, r3);
            }
        }
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // ss3
    public final void m(long j, long j2) {
    }

    public kr9(us9 us9Var, TL_iv.pageBlockPhoto pageblockphoto) {
        TLRPC.PhotoSize photoSize;
        int i;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.L = -1;
        this.O = am.M(48.0f);
        this.U = new qs9();
        this.a = us9Var;
        this.b = pageblockphoto;
        TLRPC.Photo u = us9Var.u(pageblockphoto.photo_id);
        this.h = u;
        if (u != null) {
            photoSize = gf4.x(u.sizes, am.a1(false), false, null, false);
            this.n = photoSize;
            this.r = gf4.S(u.sizes);
        } else {
            this.n = null;
            this.r = null;
            photoSize = null;
        }
        this.s = null;
        this.w = null;
        this.x = null;
        this.y = false;
        this.E = false;
        this.F = (photoSize == null || (i = photoSize.h) <= 0) ? 1.0f : photoSize.w / i;
        this.P = us3.q(us9Var.a).k();
        imageReceiver.A1 = true;
        imageReceiver2.A1 = true;
    }
}
