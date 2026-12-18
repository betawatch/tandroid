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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sz9 implements zv3 {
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
    public final z0a X;
    public final d1a a;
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

    public sz9(d1a d1aVar, TL_iv.pageBlockVideo pageblockvideo) {
        float f;
        int i;
        this.c = new ImageReceiver(null);
        this.d = new ImageReceiver(null);
        this.O = -1;
        this.R = cm.M(48.0f);
        this.X = new z0a();
        this.a = d1aVar;
        this.b = pageblockvideo;
        this.h = null;
        this.n = null;
        this.r = null;
        TLRPC.Document s = d1aVar.s(pageblockvideo.video_id);
        this.s = s;
        boolean P4 = ug7.P4(s);
        this.H = P4;
        this.y = P4 || ug7.x3(s, false);
        if (s != null) {
            this.w = kj4.x(s.thumbs, v18.q5, false, null, true);
            this.x = kj4.S(s.thumbs);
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
        this.S = bw3.q(d1aVar.a).k();
        ImageReceiver imageReceiver = this.c;
        imageReceiver.C1 = true;
        this.d.C1 = true;
        imageReceiver.k1 = new rz9(this);
    }

    @Override // zv3
    public final void F(boolean z) {
        m(this.W, false);
    }

    @Override // zv3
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
            boolean z = hwa.a;
            return fk6.e(1024);
        }
        boolean z2 = hwa.a;
        return fk6.e(2048);
    }

    public final void b(boolean z) {
        TLRPC.PhotoSize photoSize;
        ImageReceiver imageReceiver = this.c;
        d1a d1aVar = this.a;
        TLRPC.Photo photo = this.h;
        if (photo != null && (photoSize = this.n) != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.r;
            qy5 i = tL_photoStrippedSize != null ? qy5.i(tL_photoStrippedSize, photo) : null;
            imageReceiver.R = qy5.i(photoSize, photo);
            if (z) {
                imageReceiver.X(null, null, qy5.i(photoSize, photo), null, i, "b1", null, photoSize.size, null, d1aVar.b, 1);
                return;
            } else {
                imageReceiver.X(null, null, null, null, i, "b1", null, photoSize.size, null, d1aVar.b, 1);
                return;
            }
        }
        TLRPC.Document document = this.s;
        if (document != null) {
            TLRPC.TL_photoStrippedSize tL_photoStrippedSize2 = this.x;
            qy5 c = tL_photoStrippedSize2 != null ? qy5.c(tL_photoStrippedSize2, document) : null;
            TLRPC.PhotoSize photoSize2 = this.w;
            qy5 c2 = photoSize2 != null ? qy5.c(photoSize2, document) : null;
            imageReceiver.R = qy5.b(document);
            if (!z || !this.y || (!a() && !this.V)) {
                imageReceiver.X(null, null, c2, null, c, "b1", null, document.size, "mp4", d1aVar.b, 1);
                return;
            }
            imageReceiver.x0 = true;
            imageReceiver.L(1);
            imageReceiver.X(qy5.b(document), "g", c2, null, c, "b1", null, document.size, "mp4", d1aVar.b, 1);
        }
    }

    public final void c(Canvas canvas) {
        Bitmap m;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g(canvas);
        if (h()) {
            z0a z0aVar = this.X;
            if (!z0aVar.b()) {
                ImageReceiver imageReceiver2 = this.d;
                if ((imageReceiver2.m() == null || imageReceiver.l() == null) && (m = imageReceiver.m()) != null && !m.isRecycled() && (m != this.e || imageReceiver2.m() == null)) {
                    this.e = m;
                    imageReceiver2.e0(Utilities.D(m, false));
                    ColorMatrixColorFilter colorMatrixColorFilter = Y;
                    if (colorMatrixColorFilter == null) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        cm.o2(colorMatrix, 0.9f);
                        cm.i(colorMatrix, 0.6f);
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
                z0aVar.a(canvas);
                if (imageReceiver2.m() != null) {
                    imageReceiver2.h0(f, f2, f3, f4);
                    imageReceiver2.setAlpha(imageReceiver.l1);
                    imageReceiver2.g(canvas);
                }
                d1a d1aVar = this.a;
                View view = d1aVar.Q;
                a7b a7bVar = null;
                if (view != null) {
                    a7b a7bVar2 = d1aVar.R;
                    if (a7bVar2 == null || !a7bVar2.i) {
                        a7bVar = a7bVar2;
                    } else {
                        d1aVar.R = null;
                    }
                    if (a7bVar == null) {
                        a7bVar = a7b.e(view);
                        d1aVar.R = a7bVar;
                    }
                }
                if (a7bVar != null) {
                    canvas.translate(f, f2);
                    a7bVar.c(canvas, this.W, Math.round(f3), Math.round(f4), imageReceiver.l1, false);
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
            kj4.H(i);
            File L = kj4.L(photoSize, null, true, true);
            kj4.H(i);
            File L2 = kj4.L(photoSize, null, false, true);
            return L.exists() || (L2 != null && L2.exists());
        }
        TLRPC.Document document = this.s;
        if (document != null) {
            kj4.H(i);
            File K = kj4.K(document);
            kj4.H(i);
            File L3 = kj4.L(document, null, true, true);
            if ((K == null || !K.exists()) && (L3 == null || !L3.exists())) {
            }
        }
    }

    public final CharSequence f() {
        String M0 = on6.M0(this.y ? 2131753918 : 2131753933, null);
        return (!h() || this.X.b()) ? M0 : TextUtils.concat(M0, ", ", on6.M0(2131744786, null));
    }

    public final boolean g(float f, float f2) {
        if (f < this.J || f > r0 + this.L) {
            return false;
        }
        int i = this.K;
        return f2 >= ((float) i) && f2 <= ((float) (i + this.M));
    }

    @Override // zv3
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

    @Override // zv3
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
            z0a z0aVar = this.X;
            if (!z0aVar.b && z0aVar.f == null) {
                ImageReceiver imageReceiver = this.c;
                float f = imageReceiver.Q0;
                float f2 = imageReceiver.R0;
                z0aVar.c(view, (f / 2.0f) + imageReceiver.O0, (f2 / 2.0f) + imageReceiver.P0, f, f2);
                return true;
            }
        }
        d1a d1aVar = this.a;
        ve2 ve2Var = d1aVar.F;
        if (ve2Var == null) {
            return false;
        }
        ve2Var.R0(d1aVar.E, this.b);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(View view, MotionEvent motionEvent) {
        boolean z;
        ve2 ve2Var;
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
                        d1a d1aVar = this.a;
                        ImageReceiver imageReceiver = this.c;
                        if (!z2) {
                            if (this.U) {
                                this.U = false;
                                if (g) {
                                    if (view != null) {
                                        view.playSoundEffect(0);
                                    }
                                    if (h()) {
                                        z0a z0aVar = this.X;
                                        if (!z0aVar.b && z0aVar.f == null) {
                                            float f = imageReceiver.Q0;
                                            float f2 = imageReceiver.R0;
                                            z0aVar.c(view, imageReceiver.O0 + (f / 2.0f), (f2 / 2.0f) + imageReceiver.P0, f, f2);
                                            return true;
                                        }
                                    }
                                    ve2 ve2Var2 = d1aVar.F;
                                    if (ve2Var2 != null) {
                                        ve2Var2.R0(d1aVar.E, pageBlock);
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
                        } else if (i3 == 3 && (ve2Var = d1aVar.F) != null) {
                            ve2Var.R0(d1aVar.E, pageBlock);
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
        int g = wz8.g(i3, i5, 2, i);
        this.P = g;
        int g2 = wz8.g(i4, i5, 2, i2);
        this.Q = g2;
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null) {
            radialProgress2.o(g, g2, g + i5, i5 + g2);
        }
        int i6 = this.a.a;
        boolean z = true;
        TLRPC.Document document = this.s;
        boolean z2 = document == null ? (bw3.q(i6).m() & 1) != 0 : !(this.y && !(a() && bw3.q(i6).c(4, document.size)));
        this.N = z2;
        if (!z2 && !e()) {
            z = false;
        }
        b(z);
    }

    public final void m(View view, boolean z) {
        String s;
        int i = this.a.a;
        if (view == null) {
            view = this.W;
        }
        d(view);
        TLRPC.PhotoSize photoSize = this.n;
        if (photoSize != null) {
            s = kj4.s(null, photoSize);
        } else {
            TLRPC.Document document = this.s;
            s = document != null ? kj4.s(null, document) : null;
        }
        if (TextUtils.isEmpty(s)) {
            this.O = -1;
            RadialProgress2 radialProgress2 = this.f;
            if (radialProgress2 != null) {
                radialProgress2.setIcon(4, false, false);
                return;
            }
            return;
        }
        ImageReceiver imageReceiver = this.c;
        gn l = imageReceiver.l();
        boolean z2 = l != null && (l.s() || imageReceiver.E());
        boolean e = e();
        boolean z3 = this.H;
        boolean z4 = this.y;
        if (e || (z4 && z2)) {
            bw3.q(i).v(this);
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
            bw3.q(i).a(s, null, this);
            if (this.N || this.V || kj4.H(i).U(s)) {
                this.O = 1;
                Float s2 = py5.z().s(s);
                r3 = s2 != null ? s2.floatValue() : 0.0f;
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

    @Override // zv3
    public final void n(long j, long j2) {
    }

    public sz9(d1a d1aVar, TL_iv.pageBlockPhoto pageblockphoto) {
        TLRPC.PhotoSize photoSize;
        int i;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.O = -1;
        this.R = cm.M(48.0f);
        this.X = new z0a();
        this.a = d1aVar;
        this.b = pageblockphoto;
        TLRPC.Photo u = d1aVar.u(pageblockphoto.photo_id);
        this.h = u;
        if (u != null) {
            photoSize = kj4.x(u.sizes, cm.a1(false), false, null, false);
            this.n = photoSize;
            this.r = kj4.S(u.sizes);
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
        this.S = bw3.q(d1aVar.a).k();
        imageReceiver.C1 = true;
        imageReceiver2.C1 = true;
    }
}
