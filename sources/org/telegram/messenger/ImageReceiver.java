package org.telegram.messenger;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class ImageReceiver implements zu7, ym {
    public static final PorterDuffColorFilter H1;
    public static final PorterDuffColorFilter I1;
    public static final float[] J1;
    public boolean A0;
    public boolean B0;
    public boolean B1;
    public boolean C0;
    public Drawable D0;
    public int D1;
    public int E;
    public String E0;
    public t7d E1;
    public dt5 F;
    public BitmapShader F0;
    public s39 F1;
    public Object G;
    public boolean G0;
    public boolean G1;
    public Bitmap H;
    public boolean H0;
    public BitmapShader I;
    public TLRPC.Document I0;
    public ComposeShader J;
    public boolean J0;
    public Bitmap K;
    public boolean K0;
    public BitmapShader L;
    public float L0;
    public Canvas M;
    public float M0;
    public Paint N;
    public float N0;
    public ws5 O;
    public float O0;
    public ws5 P;
    public float P0;
    public String Q;
    public String R;
    public int S;
    public boolean S0;
    public Drawable T;
    public boolean T0;
    public BitmapShader U;
    public boolean U0;
    public int V;
    public boolean V0;
    public int W;
    public ws5 X;
    public String Y;
    public String Z;
    public Integer Z0;
    public List a;
    public int a0;
    public boolean b;
    public Drawable b0;
    public ArrayList c;
    public BitmapShader c0;
    public BitmapShader d0;
    public View e;
    public int e0;
    public int f;
    public int f0;
    public int f1;
    public ws5 g0;
    public boolean g1;
    public Object h;
    public String h0;
    public bt5 h1;
    public String i0;
    public float i1;
    public int j0;
    public Drawable k0;
    public long k1;
    public BitmapShader l0;
    public boolean m1;
    public boolean n;
    public Drawable n0;
    public boolean n1;
    public String o0;
    public boolean p0;
    public ColorFilter p1;
    public int q0;
    public boolean q1;
    public boolean r;
    public long r0;
    public long r1;
    public long s;
    public int s0;
    public long s1;
    public float u1;
    public int v1;
    public boolean w0;
    public String w1;
    public int x;
    public boolean x0;
    public boolean y;
    public boolean y1;
    public boolean z1;
    public byte w = 1;
    public boolean m0 = true;
    public boolean t0 = true;
    public boolean u0 = true;
    public boolean v0 = true;
    public byte y0 = 1;
    public int z0 = -1;
    public final RectF Q0 = new RectF();
    public boolean R0 = true;
    public boolean W0 = true;
    public final int[] X0 = new int[4];
    public boolean Y0 = true;
    public final RectF b1 = new RectF();
    public final Matrix c1 = new Matrix();
    private final Path d1 = new Path();
    public float e1 = 1.0f;
    public float j1 = 1.0f;
    public byte l1 = 1;
    public float o1 = 0.05f;
    public short t1 = 150;
    public final ArrayList x1 = new ArrayList();
    public boolean A1 = false;
    public boolean C1 = true;
    public final Paint a1 = new Paint(3);
    public int d = njc.t0;

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        H1 = new PorterDuffColorFilter(-2236963, mode);
        I1 = new PorterDuffColorFilter(-4473925, mode);
        J1 = new float[8];
    }

    public ImageReceiver(View view) {
        this.e = view;
    }

    public final int A(int i) {
        return i == 1 ? this.a0 : i == 3 ? this.j0 : this.S;
    }

    public final boolean B() {
        return (this.T == null && this.b0 == null && this.n0 == null && this.k0 == null) ? false : true;
    }

    public final boolean C() {
        return (this.T == null && this.k0 == null) ? false : true;
    }

    public final boolean D() {
        return (this.T == null && this.k0 == null && this.b0 == null && this.n0 == null && this.R == null && this.i0 == null) ? false : true;
    }

    public final boolean E() {
        return (this.T == null && this.k0 == null && !(this.n0 instanceof zlc)) ? false : true;
    }

    public final boolean F() {
        fn m = m();
        return m != null && m.c0;
    }

    public final boolean G() {
        return (!this.B0 || this.D0 == null || this.C0) ? false : true;
    }

    public final boolean H(float f, float f2) {
        float f3 = this.L0;
        if (f < f3 || f > f3 + this.N0) {
            return false;
        }
        float f4 = this.M0;
        return f2 >= f4 && f2 <= f4 + this.O0;
    }

    public final boolean I() {
        if (!this.y1) {
            this.y1 = true;
            this.E = dv7.e().p & (~this.x);
            boolean z = this.y;
            int i = dv7.l1;
            if (!z) {
                t7d t7dVar = this.E1;
                if (t7dVar != null) {
                    t7dVar.a();
                    this.E1 = null;
                }
                t7d t7dVar2 = (t7d) new xv0(dv7.e(), this).b;
                t7dVar2.b(dv7.r4);
                t7dVar2.b(i);
                t7dVar2.b(dv7.m1);
                this.E1 = t7dVar2;
            }
            if (O()) {
                return true;
            }
            ia9 y = y();
            if (y != null) {
                y.J0.add(this);
                y.F = this.t0;
                if (this.v0 && (!y.v() || this.E == 0)) {
                    y.start();
                }
            }
            fn m = m();
            if (m != null) {
                m.e(this);
                if (this.u0 && this.E == 0) {
                    m.j();
                    invalidate();
                }
            }
            qm l = l();
            if (l != null) {
                l.a(this);
            }
            if (dv7.e().g()) {
                didReceivedNotification(i, this.d, 512);
            }
            Object obj = this.n0;
            if (obj instanceof kz) {
                ((kz) obj).c(this);
            }
            if (this.c != null) {
                for (int i2 = 0; i2 < this.c.size(); i2++) {
                    ((at5) this.c.get(i2)).a(this);
                }
            }
        }
        return false;
    }

    public final void J(Drawable drawable) {
        if (drawable == this.k0 && this.i0 != null) {
            vs5.z().N(this.i0);
            this.i0 = null;
        } else if (drawable == this.T && this.R != null) {
            vs5.z().N(this.R);
            this.R = null;
        } else if (drawable == this.b0 && this.Z != null) {
            vs5.z().N(this.Z);
            this.Z = null;
        }
        Y(this.g0, this.h0, this.P, this.Q, this.X, this.Y, this.b0, this.r0, this.o0, this.h, this.s0);
    }

    public final void K() {
        t7d t7dVar;
        if (this.y1) {
            this.y1 = false;
            ws5 ws5Var = this.P;
            if (ws5Var != null || this.g0 != null || this.X != null || this.n0 != null) {
                dt5 dt5Var = this.F;
                if (dt5Var == null) {
                    dt5Var = new dt5();
                    this.F = dt5Var;
                }
                dt5Var.e = this.g0;
                dt5Var.f = this.h0;
                dt5Var.a = ws5Var;
                dt5Var.b = this.Q;
                dt5Var.c = this.X;
                dt5Var.d = this.Y;
                dt5Var.g = this.n0;
                dt5Var.h = this.r0;
                dt5Var.k = this.o0;
                dt5Var.i = this.s0;
                dt5Var.j = this.h;
            }
            if (!this.y && (t7dVar = this.E1) != null) {
                t7dVar.a();
                this.E1 = null;
            }
            Object obj = this.n0;
            if (obj instanceof kz) {
                ((kz) obj).b(this);
            }
            if (this.n0 != null) {
                u0(null);
                this.d0 = null;
            }
            f();
            this.a1.setShader(null);
            if (this.f1 == 0) {
                this.u1 = 0.0f;
            }
            qm l = l();
            if (l != null) {
                l.n(this);
            }
            fn m = m();
            if (m != null) {
                m.v(this);
            }
            ia9 y = y();
            if (y != null) {
                y.B(this);
            }
            if (this.c != null) {
                for (int i = 0; i < this.c.size(); i++) {
                    ArrayList arrayList = ((elb) ((at5) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((alb) arrayList.get(i2)).b(false);
                        }
                    }
                }
            }
        }
    }

    public final void L(int i, String str) {
        String str2;
        Drawable drawable;
        String str3;
        if (i == 3) {
            str2 = this.i0;
            drawable = this.k0;
        } else if (i == 2) {
            str2 = this.E0;
            drawable = this.D0;
        } else if (i == 1) {
            str2 = this.Z;
            drawable = this.b0;
        } else {
            str2 = this.R;
            drawable = this.T;
        }
        if (str2 != null && ((str2.startsWith("-") || str2.startsWith("strippedmessage-")) && (str3 = (String) vs5.z().t.get(str2)) != null)) {
            str2 = str3;
        }
        if (drawable instanceof ia9) {
            ((ia9) drawable).B(this);
        }
        if (drawable instanceof fn) {
            ((fn) drawable).v(this);
        }
        if (drawable instanceof qm) {
            ((qm) drawable).n(this);
        }
        if (str2 != null && ((str == null || !str.equals(str2)) && drawable != null)) {
            if (drawable instanceof ia9) {
                ia9 ia9Var = (ia9) drawable;
                boolean l = vs5.z().l(str2);
                if (!vs5.z().F(str2, true) && l) {
                    ia9Var.y(false);
                }
            } else if (drawable instanceof fn) {
                fn fnVar = (fn) drawable;
                if (fnVar.o0) {
                    boolean l2 = vs5.z().l(str2);
                    if (vs5.z().F(str2, true)) {
                        if (l2) {
                            fnVar.stop();
                        }
                    } else if (l2) {
                        fnVar.u();
                    }
                } else if (fnVar.u0.isEmpty()) {
                    fnVar.u();
                }
            } else if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                boolean l3 = vs5.z().l(str2);
                if (!vs5.z().F(str2, false) && l3) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bitmap);
                    bm.A2(arrayList);
                }
            }
        }
        if (i == 3) {
            this.i0 = null;
            this.k0 = null;
            this.l0 = null;
        } else if (i == 2) {
            this.E0 = null;
            this.D0 = null;
            this.F0 = null;
        } else if (i == 1) {
            this.b0 = null;
            this.Z = null;
            this.c0 = null;
        } else {
            this.T = null;
            this.R = null;
            this.U = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(int i) {
        this.y0 = i;
        ia9 y = y();
        if (y != null) {
            y.G(i);
        }
    }

    public final void N(int i) {
        this.z0 = i;
        if (y() != null) {
            y().M = i;
            return;
        }
        this.D1 = i;
        if (m() != null) {
            m().z0 = 0;
        }
    }

    public final boolean O() {
        dt5 dt5Var = this.F;
        if (dt5Var == null) {
            return false;
        }
        if (dt5Var.a == null && dt5Var.c == null && dt5Var.e == null && dt5Var.g == null) {
            return false;
        }
        this.F = null;
        Drawable drawable = dt5Var.g;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (!(bitmapDrawable instanceof ia9) && !(bitmapDrawable instanceof fn) && bitmapDrawable.getBitmap() != null && bitmapDrawable.getBitmap().isRecycled()) {
                dt5Var.g = null;
            }
        }
        Y(dt5Var.e, dt5Var.f, dt5Var.a, dt5Var.b, dt5Var.c, dt5Var.d, dt5Var.g, dt5Var.h, dt5Var.k, dt5Var.j, dt5Var.i);
        dt5Var.a = null;
        dt5Var.c = null;
        dt5Var.e = null;
        dt5Var.g = null;
        this.F = dt5Var;
        ia9 y = y();
        if (y == null) {
            return true;
        }
        y.F = this.t0;
        if (!this.v0) {
            return true;
        }
        if (y.v() && this.E != 0) {
            return true;
        }
        y.start();
        return true;
    }

    public final void P(Object obj) {
        this.G = obj;
        invalidate();
    }

    public final ys5 Q(ys5 ys5Var, int i) {
        ia9 ia9Var;
        if (ys5Var == null) {
            ys5Var = new ys5();
            ys5Var.h = new int[4];
            ys5Var.y = new RectF();
        }
        ys5Var.d = i;
        ys5Var.f = m();
        ys5Var.g = y();
        boolean z = false;
        for (int i2 = 0; i2 < 4; i2++) {
            ys5Var.h[i2] = this.X0[i2];
        }
        ys5Var.j = this.k0;
        ys5Var.i = this.l0;
        ys5Var.l = this.T;
        ys5Var.k = this.U;
        ys5Var.m = this.b0;
        ys5Var.n = this.c0;
        ys5Var.e = this.d0;
        ys5Var.o = this.n0;
        ys5Var.x = this.D0;
        ys5Var.z = this.p1;
        ys5Var.w = this.C0;
        ys5Var.p = this.i1;
        ys5Var.q = this.j1;
        ys5Var.r = this.F0;
        fn fnVar = ys5Var.f;
        if ((fnVar != null && !fnVar.s()) || ((ia9Var = ys5Var.g) != null && !ia9Var.q())) {
            z = true;
        }
        ys5Var.a = z;
        ys5Var.u = this.L0;
        ys5Var.v = this.M0;
        ys5Var.t = this.N0;
        ys5Var.s = this.O0;
        ys5Var.b = this.e1;
        return ys5Var;
    }

    public final void R(Drawable drawable, BitmapShader bitmapShader) {
        if (drawable == this.b0) {
            this.c0 = bitmapShader;
            return;
        }
        if (drawable == this.n0) {
            this.d0 = bitmapShader;
            return;
        }
        if (drawable == this.k0) {
            this.l0 = bitmapShader;
            return;
        }
        if (drawable == this.T) {
            this.U = bitmapShader;
            if (this.I == null || !(drawable instanceof BitmapDrawable)) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                this.J = new ComposeShader(this.I, this.U, PorterDuff.Mode.DST_IN);
                return;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            int width = bitmapDrawable.getBitmap().getWidth();
            int height = bitmapDrawable.getBitmap().getHeight();
            Bitmap bitmap = this.K;
            if (bitmap != null && bitmap.getWidth() == width && this.K.getHeight() == height) {
                return;
            }
            Bitmap bitmap2 = this.K;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.K = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            this.M = new Canvas(this.K);
            Bitmap bitmap3 = this.K;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.L = new BitmapShader(bitmap3, tileMode, tileMode);
            if (this.N == null) {
                Paint paint = new Paint();
                this.N = paint;
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
        }
    }

    public final void S(boolean z) {
        if (this.G1 != z) {
            this.G1 = z;
            this.v0 = !z;
            ia9 y = y();
            if (y != null) {
                if (z) {
                    y.stop();
                } else {
                    if (y.l0) {
                        return;
                    }
                    y.start();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(int i) {
        if (this.w != i) {
            this.w = i;
            if (this.y1 && D()) {
                vs5 z = vs5.z();
                z.s.b(new cf4((Object) z, (Object) this, (int) this.w, (byte) 3));
            }
        }
    }

    public final void U(TLObject tLObject, Drawable drawable, Object obj) {
        V(tLObject, drawable, obj, false, 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V(TLObject tLObject, Drawable drawable, Object obj, boolean z, int i, boolean z2) {
        ws5 ws5Var;
        BitmapDrawable bitmapDrawable;
        boolean z3;
        boolean z4;
        TLRPC.ChatPhoto chatPhoto;
        ws5 m;
        String str;
        BitmapDrawable bitmapDrawable2;
        TLRPC.VideoSize videoSize;
        TLRPC.UserFull Y1;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.UserFull Y12;
        Object obj2 = obj == null ? tLObject : obj;
        this.m0 = true;
        TLRPC.VideoSize videoSize2 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        ws5 ws5Var2 = null;
        videoSize2 = null;
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            z3 = user.premium;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            if (userProfilePhoto != null) {
                bitmapDrawable2 = userProfilePhoto.strippedBitmap;
                z4 = userProfilePhoto.stripped_thumb != null;
                if (i == 3 && (Y12 = xi7.s1(this.d).Y1(user.id)) != null) {
                    TLRPC.Photo photo = user.photo.personal ? Y12.personal_photo : Y12.profile_photo;
                    if (photo != null) {
                        videoSize = hf4.T(photo);
                        if (videoSize == null && z) {
                            xi7.s1(this.d);
                            if (xi7.F2(user) && user.photo.has_video && be6.e(1024)) {
                                Y1 = xi7.s1(this.d).Y1(user.id);
                                if (Y1 != null) {
                                    xi7.s1(this.d).f3(user, this.q0, false, null);
                                } else {
                                    TLRPC.Photo photo2 = user.photo.personal ? Y1.personal_photo : Y1.profile_photo;
                                    if (photo2 != null && (videoSize = hf4.T(photo2)) == null && (arrayList = photo2.video_sizes) != null && !arrayList.isEmpty()) {
                                        TLRPC.VideoSize y = hf4.y(100, arrayList);
                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                            TLRPC.VideoSize videoSize3 = arrayList.get(i2);
                                            if ("p".equals(videoSize3.type)) {
                                                y = videoSize3;
                                            }
                                            if ((videoSize3 instanceof TLRPC.TL_videoSizeEmojiMarkup) || (videoSize3 instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                                                videoSize = videoSize3;
                                            }
                                        }
                                        ws5Var2 = ws5.j(y, photo2);
                                    }
                                }
                            }
                        }
                    }
                }
                videoSize = null;
                if (videoSize == null) {
                    xi7.s1(this.d);
                    if (xi7.F2(user)) {
                        Y1 = xi7.s1(this.d).Y1(user.id);
                        if (Y1 != null) {
                        }
                    }
                }
            } else {
                bitmapDrawable2 = null;
                videoSize = null;
                z4 = false;
            }
            ws5Var = ws5Var2;
            bitmapDrawable = bitmapDrawable2;
            videoSize2 = videoSize;
        } else if (!(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null) {
            ws5Var = null;
            bitmapDrawable = null;
            z3 = false;
            z4 = false;
        } else {
            bitmapDrawable = chatPhoto.strippedBitmap;
            z4 = chatPhoto.stripped_thumb != null;
            ws5Var = null;
            z3 = false;
        }
        if (videoSize2 != null && i != 0) {
            g0(new zlc(videoSize2, z3, i));
            return;
        }
        int i3 = this.d;
        if (z2) {
            m = ws5.m(i3, 0, tLObject);
            str = "100_100";
        } else {
            m = ws5.m(i3, 1, tLObject);
            str = "50_50";
        }
        String str2 = str;
        ws5 ws5Var3 = m;
        if (ws5Var != null) {
            Y(ws5Var, "avatar", ws5Var3, str2, null, null, bitmapDrawable, 0L, null, obj2, 0);
            this.D1 = 3;
            return;
        }
        Object obj3 = obj2;
        BitmapDrawable bitmapDrawable3 = bitmapDrawable;
        if (bitmapDrawable3 != null) {
            d0(ws5Var3, str2, bitmapDrawable3, null, obj3, 0);
        } else if (z4) {
            a0(ws5Var3, str2, ws5.m(this.d, 2, tLObject), "50_50_b", drawable, obj3, 0);
        } else {
            d0(ws5Var3, str2, drawable, null, obj3, 0);
        }
    }

    public final void W(Bitmap bitmap) {
        if (bitmap != null) {
            if (this.I == null || this.H != bitmap) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.I = new BitmapShader(bitmap, tileMode, tileMode);
                y0(this.T);
            }
            this.Y0 = true;
        } else {
            this.I = null;
            this.J = null;
            this.L = null;
            this.M = null;
            Bitmap bitmap2 = this.K;
            if (bitmap2 != null) {
                bitmap2.recycle();
                this.K = null;
            }
        }
        this.H = bitmap;
    }

    public final void X(int i, long j, ws5 ws5Var, ws5 ws5Var2, Object obj, String str, String str2, String str3) {
        Z(ws5Var, str, ws5Var2, str2, null, j, str3, obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0210 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y(ws5 ws5Var, String str, ws5 ws5Var2, String str2, ws5 ws5Var3, String str3, Drawable drawable, long j, String str4, Object obj, int i) {
        Paint paint;
        String str5;
        Paint paint2;
        String q;
        String str6;
        ws5 ws5Var4;
        String q2;
        boolean z;
        Bitmap bitmap;
        bt5 bt5Var;
        boolean z2;
        bt5 bt5Var2;
        String str7;
        dt5 dt5Var;
        ws5 ws5Var5;
        ws5 ws5Var6;
        ws5 ws5Var7;
        ws5 ws5Var8 = ws5Var;
        ws5 ws5Var9 = ws5Var2;
        if (this.A1 && !this.y1) {
            dt5 dt5Var2 = this.F;
            if (dt5Var2 == null) {
                dt5Var2 = new dt5();
                this.F = dt5Var2;
            }
            dt5Var2.e = ws5Var8;
            dt5Var2.f = str;
            dt5Var2.a = ws5Var9;
            dt5Var2.b = str2;
            dt5Var2.c = ws5Var3;
            dt5Var2.d = str3;
            dt5Var2.g = drawable;
            dt5Var2.h = j;
            dt5Var2.k = str4;
            dt5Var2.i = i;
            dt5Var2.j = obj;
            return;
        }
        if (this.p0) {
            return;
        }
        if (this.B0 && (dt5Var = this.F) != null && (((ws5Var5 = dt5Var.a) != null && (ws5Var5.v != null || ws5Var5.g != null)) || (((ws5Var6 = dt5Var.c) != null && (ws5Var6.v != null || ws5Var6.g != null)) || ((ws5Var7 = dt5Var.e) != null && (ws5Var7.v != null || ws5Var7.g != null))))) {
            O();
        }
        dt5 dt5Var3 = this.F;
        if (dt5Var3 != null) {
            dt5Var3.a = null;
            dt5Var3.c = null;
            dt5Var3.e = null;
            dt5Var3.g = null;
        }
        Paint paint3 = this.a1;
        if (ws5Var9 == null && ws5Var3 == null && ws5Var8 == null) {
            for (int i2 = 0; i2 < 4; i2++) {
                L(i2, null);
            }
            this.P = null;
            this.Q = null;
            this.R = null;
            this.g0 = null;
            this.h0 = null;
            this.i0 = null;
            this.X = null;
            this.Y = null;
            this.Z = null;
            this.k0 = null;
            this.l0 = null;
            this.T = null;
            this.U = null;
            this.J = null;
            this.c0 = null;
            this.F0 = null;
            this.L = null;
            this.M = null;
            Bitmap bitmap2 = this.K;
            if (bitmap2 != null) {
                bitmap2.recycle();
                this.K = null;
            }
            this.o0 = str4;
            this.h = null;
            this.s0 = 0;
            paint3.setShader(null);
            u0(drawable);
            this.i1 = 1.0f;
            this.j1 = 1.0f;
            this.r0 = 0L;
            y0(this.n0);
            vs5.z().d(this, true);
            invalidate();
            bt5 bt5Var3 = this.h1;
            if (bt5Var3 != null) {
                Drawable drawable2 = this.T;
                bt5Var3.a0(this, (drawable2 == null && this.b0 == null && this.n0 == null && this.k0 == null) ? false : true, drawable2 == null && this.k0 == null, false);
                return;
            }
            return;
        }
        String q3 = ws5Var9 != null ? ws5Var9.q(obj, null, false) : null;
        if (q3 == null && ws5Var9 != null) {
            ws5Var9 = null;
        }
        this.D1 = Math.max(this.z0, 0);
        this.J0 = false;
        if (q3 == null && this.G0 && ((obj instanceof pa7) || this.I0 != null)) {
            TLRPC.Document document = this.I0;
            if (document == null) {
                document = ((pa7) obj).F0();
            }
            if (document != null && document.dc_id != 0) {
                paint = paint3;
                if (document.id != 0) {
                    q3 = "q_" + document.dc_id + "_" + document.id;
                    this.J0 = true;
                }
                str5 = q3;
                if (str5 != null && str2 != null) {
                    str5 = bh4.y(str5, "@", str2);
                }
                if (this.w1 == null) {
                    paint2 = paint;
                    str5 = k10.k(new StringBuilder(), this.w1, str5);
                } else {
                    paint2 = paint;
                }
                q = ws5Var8 == null ? ws5Var8.q(obj, null, false) : null;
                if (q == null && ws5Var8 != null) {
                    ws5Var8 = null;
                }
                if (q != null && str != null) {
                    q = bh4.y(q, "@", str);
                }
                if (this.w1 != null) {
                    q = k10.k(new StringBuilder(), this.w1, q);
                }
                if ((q == null && (str7 = this.R) != null && str7.equals(str5)) || ((str6 = this.i0) != null && str6.equals(q))) {
                    bt5Var2 = this.h1;
                    if (bt5Var2 != null) {
                        Drawable drawable3 = this.T;
                        bt5Var2.a0(this, (drawable3 == null && this.b0 == null && this.n0 == null && this.k0 == null) ? false : true, drawable3 == null && this.k0 == null, false);
                    }
                    if (!this.n) {
                        return;
                    }
                }
                ws5Var4 = this.O;
                if (ws5Var4 == null) {
                    ws5Var4 = ws5Var8 != null ? ws5Var8 : ws5Var9;
                }
                if (ws5Var4 == null) {
                    ws5Var4 = ws5Var3;
                }
                q2 = ws5Var3 != null ? ws5Var3.q(obj, ws5Var4, false) : null;
                if (q2 != null && str3 != null) {
                    q2 = bh4.y(q2, "@", str3);
                }
                if (this.B0) {
                    Object obj2 = this.h;
                    if (obj2 instanceof pa7) {
                        pa7 pa7Var = (pa7) obj2;
                        if (pa7Var.e2 != null && (pa7.n1(pa7Var) instanceof TLRPC.TL_messageMediaGeoLive)) {
                            pa7 pa7Var2 = (pa7) this.h;
                            pa7Var2.f2 = pa7Var2.e2;
                        }
                    }
                    Drawable drawable4 = this.k0;
                    if (drawable4 != null) {
                        if (drawable4 instanceof fn) {
                            ((fn) drawable4).stop();
                            ((fn) this.k0).v(this);
                        }
                        L(1, q2);
                        L(2, null);
                        L(0, q);
                        this.D0 = this.k0;
                        this.F0 = this.l0;
                        this.E0 = this.R;
                        this.C0 = false;
                        this.k0 = null;
                        this.i0 = null;
                    } else if (this.T != null) {
                        L(1, q2);
                        L(2, null);
                        L(3, q);
                        this.F0 = this.U;
                        this.D0 = this.T;
                        this.E0 = this.R;
                        this.C0 = false;
                        this.T = null;
                        this.R = null;
                    } else if (this.b0 != null) {
                        L(0, str5);
                        L(2, null);
                        L(3, q);
                        this.F0 = this.c0;
                        this.D0 = this.b0;
                        this.E0 = this.Z;
                        this.C0 = false;
                        this.b0 = null;
                        this.Z = null;
                    } else if (this.n0 != null) {
                        L(0, str5);
                        L(1, q2);
                        L(2, null);
                        L(3, q);
                        this.F0 = this.d0;
                        this.D0 = this.n0;
                        this.C0 = false;
                        this.E0 = null;
                        this.b0 = null;
                        this.Z = null;
                    } else {
                        L(0, str5);
                        z = true;
                        L(1, q2);
                        L(2, null);
                        L(3, q);
                        this.F0 = null;
                    }
                    z = true;
                } else {
                    z = true;
                    L(0, str5);
                    L(1, q2);
                    L(2, null);
                    L(3, q);
                    this.F0 = null;
                }
                this.P = ws5Var9;
                this.Q = str2;
                this.R = str5;
                this.g0 = ws5Var8;
                this.h0 = str;
                this.i0 = q;
                this.X = ws5Var3;
                this.Y = str3;
                this.Z = q2;
                this.h = obj;
                this.o0 = str4;
                this.r0 = j;
                this.s0 = i;
                u0(drawable);
                this.U = null;
                this.J = null;
                this.c0 = null;
                this.d0 = null;
                this.l0 = null;
                this.L = null;
                this.M = null;
                paint2.setShader(null);
                bitmap = this.K;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.K = null;
                }
                this.i1 = 1.0f;
                this.j1 = 1.0f;
                y0(this.n0);
                bt5Var = this.h1;
                if (bt5Var != null) {
                    Drawable drawable5 = this.T;
                    z2 = false;
                    bt5Var.a0(this, (drawable5 == null && this.b0 == null && this.n0 == null && this.k0 == null) ? false : z, (drawable5 == null && this.k0 == null) ? z : false, false);
                } else {
                    z2 = false;
                }
                vs5.z().J(this, this.a);
                invalidate();
                this.q1 = ((obj instanceof pa7) || !((pa7) obj).h4()) ? z2 : z;
            }
        }
        paint = paint3;
        str5 = q3;
        if (str5 != null) {
            str5 = bh4.y(str5, "@", str2);
        }
        if (this.w1 == null) {
        }
        if (ws5Var8 == null) {
        }
        if (q == null) {
            ws5Var8 = null;
        }
        if (q != null) {
            q = bh4.y(q, "@", str);
        }
        if (this.w1 != null) {
        }
        if (q == null) {
            bt5Var2 = this.h1;
            if (bt5Var2 != null) {
            }
            if (!this.n) {
            }
            ws5Var4 = this.O;
            if (ws5Var4 == null) {
            }
            if (ws5Var4 == null) {
            }
            if (ws5Var3 != null) {
            }
            if (q2 != null) {
                q2 = bh4.y(q2, "@", str3);
            }
            if (this.B0) {
            }
            this.P = ws5Var9;
            this.Q = str2;
            this.R = str5;
            this.g0 = ws5Var8;
            this.h0 = str;
            this.i0 = q;
            this.X = ws5Var3;
            this.Y = str3;
            this.Z = q2;
            this.h = obj;
            this.o0 = str4;
            this.r0 = j;
            this.s0 = i;
            u0(drawable);
            this.U = null;
            this.J = null;
            this.c0 = null;
            this.d0 = null;
            this.l0 = null;
            this.L = null;
            this.M = null;
            paint2.setShader(null);
            bitmap = this.K;
            if (bitmap != null) {
            }
            this.i1 = 1.0f;
            this.j1 = 1.0f;
            y0(this.n0);
            bt5Var = this.h1;
            if (bt5Var != null) {
            }
            vs5.z().J(this, this.a);
            invalidate();
            this.q1 = ((obj instanceof pa7) || !((pa7) obj).h4()) ? z2 : z;
        }
        bt5Var2 = this.h1;
        if (bt5Var2 != null) {
        }
        if (!this.n) {
        }
        ws5Var4 = this.O;
        if (ws5Var4 == null) {
        }
        if (ws5Var4 == null) {
        }
        if (ws5Var3 != null) {
        }
        if (q2 != null) {
        }
        if (this.B0) {
        }
        this.P = ws5Var9;
        this.Q = str2;
        this.R = str5;
        this.g0 = ws5Var8;
        this.h0 = str;
        this.i0 = q;
        this.X = ws5Var3;
        this.Y = str3;
        this.Z = q2;
        this.h = obj;
        this.o0 = str4;
        this.r0 = j;
        this.s0 = i;
        u0(drawable);
        this.U = null;
        this.J = null;
        this.c0 = null;
        this.d0 = null;
        this.l0 = null;
        this.L = null;
        this.M = null;
        paint2.setShader(null);
        bitmap = this.K;
        if (bitmap != null) {
        }
        this.i1 = 1.0f;
        this.j1 = 1.0f;
        y0(this.n0);
        bt5Var = this.h1;
        if (bt5Var != null) {
        }
        vs5.z().J(this, this.a);
        invalidate();
        this.q1 = ((obj instanceof pa7) || !((pa7) obj).h4()) ? z2 : z;
    }

    public final void Z(ws5 ws5Var, String str, ws5 ws5Var2, String str2, Drawable drawable, long j, String str3, Object obj, int i) {
        Y(null, null, ws5Var, str, ws5Var2, str2, drawable, j, str3, obj, i);
    }

    public final void a(elb elbVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c = arrayList;
        }
        arrayList.add(elbVar);
        if (this.y1) {
            elbVar.a(this);
        }
    }

    public final void a0(ws5 ws5Var, String str, ws5 ws5Var2, String str2, Drawable drawable, Object obj, int i) {
        Y(null, null, ws5Var, str, ws5Var2, str2, drawable, 0L, null, obj, i);
    }

    public final void b() {
        vs5 z = vs5.z();
        z.s.b(new cf4((Object) z, (Object) this, (int) this.w, (byte) 3));
    }

    public final void b0(ws5 ws5Var, String str, ws5 ws5Var2, String str2, String str3, Object obj, int i) {
        Z(ws5Var, str, ws5Var2, str2, null, 0L, str3, obj, i);
    }

    public final void c() {
        this.r = false;
        vs5.z().d(this, true);
        this.n = true;
    }

    public final void c0(ws5 ws5Var, String str, Drawable drawable, long j, String str2, Object obj, int i) {
        Z(ws5Var, str, null, null, drawable, j, str2, obj, i);
    }

    public final void d(boolean z, ys5 ys5Var) {
        float f;
        if (this.m1) {
            return;
        }
        float f2 = this.i1;
        if (f2 != 1.0f) {
            if (!z) {
                if (ys5Var != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = this.k1;
                    long j2 = currentTimeMillis - j;
                    if (j == 0) {
                        j2 = 16;
                    }
                    if (j2 > 30 && bm.r > 60.0f) {
                        j2 = 30;
                    }
                    f = (j2 / this.t1) + this.i1;
                    this.i1 = f;
                } else {
                    f = f2 + (16.0f / this.t1);
                    this.i1 = f;
                }
                if (f > 1.0f) {
                    this.i1 = 1.0f;
                    this.j1 = 1.0f;
                    if (this.D0 != null) {
                        L(2, null);
                        this.F0 = null;
                    }
                }
            }
            if (ys5Var != null) {
                bm.f3(new k75(this, (byte) 20));
            } else {
                invalidate();
            }
        }
    }

    public final void d0(ws5 ws5Var, String str, Drawable drawable, String str2, Object obj, int i) {
        Z(ws5Var, str, null, null, drawable, 0L, str2, obj, i);
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == dv7.r4) {
            String str = (String) objArr[0];
            String str2 = this.i0;
            if (str2 != null && str2.equals(str)) {
                this.i0 = (String) objArr[1];
                ws5 ws5Var = (ws5) objArr[2];
                this.g0 = ws5Var;
                dt5 dt5Var = this.F;
                if (dt5Var != null) {
                    dt5Var.e = ws5Var;
                }
            }
            String str3 = this.R;
            if (str3 != null && str3.equals(str)) {
                this.R = (String) objArr[1];
                ws5 ws5Var2 = (ws5) objArr[2];
                this.P = ws5Var2;
                dt5 dt5Var2 = this.F;
                if (dt5Var2 != null) {
                    dt5Var2.a = ws5Var2;
                }
            }
            String str4 = this.Z;
            if (str4 == null || !str4.equals(str)) {
                return;
            }
            this.Z = (String) objArr[1];
            ws5 ws5Var3 = (ws5) objArr[2];
            this.X = ws5Var3;
            dt5 dt5Var3 = this.F;
            if (dt5Var3 != null) {
                dt5Var3.c = ws5Var3;
                return;
            }
            return;
        }
        if (i == dv7.l1) {
            Integer num = (Integer) objArr[0];
            if (this.x < num.intValue()) {
                int intValue = this.E | num.intValue();
                this.E = intValue;
                if (intValue != 0) {
                    ia9 y = y();
                    if (y != null && y.v()) {
                        y.stop();
                    }
                    fn m = m();
                    if (m != null) {
                        m.stop();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == dv7.m1) {
            Integer num2 = (Integer) objArr[0];
            if (this.x >= num2.intValue() || (i3 = this.E) == 0) {
                return;
            }
            int i4 = i3 & (~num2.intValue());
            this.E = i4;
            if (i4 == 0) {
                ia9 y2 = y();
                if (y2 != null) {
                    y2.F = this.t0;
                }
                if (this.v0 && y2 != null && y2.v()) {
                    y2.start();
                }
                fn m2 = m();
                if (!this.u0 || m2 == null) {
                    return;
                }
                m2.j();
                invalidate();
            }
        }
    }

    public final void e() {
        if (this.c != null) {
            if (this.y1) {
                for (int i = 0; i < this.c.size(); i++) {
                    ArrayList arrayList = ((elb) ((at5) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((alb) arrayList.get(i2)).b(false);
                        }
                    }
                }
            }
            this.c.clear();
        }
    }

    public final void e0(String str, String str2, Drawable drawable, String str3, long j) {
        Z(ws5.g(str), str2, null, null, drawable, j, str3, null, 1);
    }

    public final void f() {
        for (int i = 0; i < 4; i++) {
            L(i, null);
        }
        vs5.z().d(this, true);
    }

    public final void f0(Bitmap bitmap) {
        g0(bitmap != null ? new BitmapDrawable((Resources) null, bitmap) : null);
    }

    public final boolean g(Canvas canvas) {
        return h(canvas, null);
    }

    public final void g0(Drawable drawable) {
        boolean z = true;
        vs5.z().d(this, true);
        if (!this.B0) {
            for (int i = 0; i < 4; i++) {
                L(i, null);
            }
        } else if (this.T != null) {
            L(1, null);
            L(2, null);
            L(3, null);
            this.F0 = this.U;
            this.D0 = this.T;
            this.E0 = this.R;
            this.C0 = true;
        } else if (this.b0 != null) {
            L(0, null);
            L(2, null);
            L(3, null);
            this.F0 = this.c0;
            this.D0 = this.b0;
            this.E0 = this.Z;
            this.C0 = true;
        } else if (this.n0 != null) {
            L(0, null);
            L(1, null);
            L(2, null);
            L(3, null);
            this.F0 = this.d0;
            this.D0 = this.n0;
            this.C0 = true;
            this.E0 = null;
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                L(i2, null);
            }
            this.F0 = null;
        }
        Drawable drawable2 = this.n0;
        if (drawable2 instanceof ge9) {
            a28 a28Var = (a28) ((ge9) drawable2);
            ws3.q(a28Var.r.K1).v(a28Var);
            a28Var.n = null;
            a28Var.r = null;
        }
        if (drawable instanceof qm) {
            qm qmVar = (qm) drawable;
            if (this.y1) {
                qmVar.a(this);
            }
        } else if (drawable instanceof fn) {
            fn fnVar = (fn) drawable;
            View view = this.e;
            if (fnVar.s0 == null) {
                fnVar.s0 = new WeakReference(view);
            }
            if (this.y1) {
                fnVar.e(this);
            }
            boolean z2 = this.w0 || fnVar.o0;
            if (!fnVar.o0) {
                fnVar.w0 = z2;
            }
            if (this.u0 && this.E == 0) {
                fnVar.j();
            }
            boolean z3 = this.x0;
            fnVar.E = z3;
            if (z3) {
                fnVar.x(false);
            }
        } else if (drawable instanceof ia9) {
            ia9 ia9Var = (ia9) drawable;
            if (this.y1) {
                ia9Var.J0.add(this);
            }
            ia9Var.F = this.t0;
            if (this.v0 && (!ia9Var.v() || this.E == 0)) {
                ia9Var.start();
            }
            ia9Var.F(true);
        }
        this.d0 = null;
        this.c0 = null;
        this.a1.setShader(null);
        u0(drawable);
        y0(drawable);
        this.g0 = null;
        this.h0 = null;
        Drawable drawable3 = this.k0;
        if (drawable3 instanceof fn) {
            ((fn) drawable3).v(this);
        }
        this.k0 = null;
        this.i0 = null;
        this.l0 = null;
        this.P = null;
        this.Q = null;
        this.T = null;
        this.R = null;
        this.U = null;
        this.J = null;
        this.L = null;
        this.M = null;
        Bitmap bitmap = this.K;
        if (bitmap != null) {
            bitmap.recycle();
            this.K = null;
        }
        this.X = null;
        this.Y = null;
        this.Z = null;
        this.J0 = false;
        this.o0 = null;
        this.r0 = 0L;
        this.s0 = 0;
        this.i1 = 1.0f;
        this.j1 = 1.0f;
        dt5 dt5Var = this.F;
        if (dt5Var != null) {
            dt5Var.a = null;
            dt5Var.c = null;
            dt5Var.e = null;
            dt5Var.g = null;
        }
        bt5 bt5Var = this.h1;
        if (bt5Var != null) {
            bt5Var.a0(this, (this.b0 == null && this.n0 == null) ? false : true, true, false);
        }
        invalidate();
        if (this.V0 && this.B0 && this.D0 != null) {
            this.i1 = 0.0f;
            this.k1 = System.currentTimeMillis();
            if (this.b0 == null && this.n0 == null) {
                z = false;
            }
            this.n1 = z;
        }
    }

    public float getAlpha() {
        return this.e1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x00c5, code lost:
    
        if (r5 != null) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0214 A[Catch: Exception -> 0x0337, TryCatch #1 {Exception -> 0x0337, blocks: (B:13:0x00b5, B:17:0x00c1, B:19:0x00c9, B:22:0x00cf, B:24:0x00d6, B:25:0x00d9, B:27:0x00dd, B:31:0x00e5, B:32:0x0161, B:34:0x016d, B:37:0x017a, B:44:0x018a, B:47:0x0190, B:48:0x0195, B:55:0x01c2, B:57:0x02ef, B:60:0x02f6, B:111:0x0214, B:113:0x0218, B:117:0x022d, B:149:0x01e4, B:152:0x01ea, B:159:0x01fe, B:162:0x0204, B:171:0x02e9, B:174:0x0304, B:176:0x0308, B:177:0x030d, B:187:0x00fe, B:190:0x0112, B:193:0x0124, B:194:0x0134, B:196:0x0138, B:199:0x013e, B:200:0x0147), top: B:12:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x032c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x035c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(Canvas canvas, ys5 ys5Var) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        fn m;
        ia9 y;
        int[] iArr;
        Drawable drawable;
        BitmapShader bitmapShader;
        Drawable drawable2;
        BitmapShader bitmapShader2;
        Drawable drawable3;
        BitmapShader bitmapShader3;
        BitmapShader bitmapShader4;
        boolean z4;
        Drawable drawable4;
        Drawable drawable5;
        float f;
        float f2;
        BitmapShader bitmapShader5;
        float f3;
        boolean z5;
        boolean z6;
        float f4;
        Drawable drawable6;
        Drawable drawable7;
        float f5;
        Drawable drawable8;
        Drawable drawable9;
        Drawable drawable10;
        BitmapShader bitmapShader6;
        BitmapShader bitmapShader7;
        boolean z7;
        Drawable drawable11;
        BitmapShader bitmapShader8;
        int i2;
        int i3;
        BitmapShader bitmapShader9;
        int[] iArr2;
        float min;
        Drawable drawable12;
        boolean z8;
        boolean z9;
        ys5 ys5Var2;
        int[] iArr3;
        float f6;
        Drawable drawable13;
        Canvas canvas2;
        int i4;
        Drawable drawable14;
        int i5;
        boolean z10;
        float[] fArr;
        BitmapShader bitmapShader10;
        BitmapShader bitmapShader11;
        ImageReceiver imageReceiver = this;
        Canvas canvas3 = canvas;
        if (imageReceiver.H != null && imageReceiver.R != null) {
            canvas3.save();
            float f7 = imageReceiver.L0;
            float f8 = imageReceiver.M0;
            canvas3.clipRect(f7, f8, imageReceiver.N0 + f7, imageReceiver.O0 + f8);
            canvas3.drawColor(-16777216);
        }
        boolean z11 = ys5Var != null;
        try {
            if (z11) {
                m = ys5Var.f;
                y = ys5Var.g;
                iArr = ys5Var.h;
                drawable = ys5Var.j;
                bitmapShader = ys5Var.i;
                drawable2 = ys5Var.l;
                bitmapShader2 = ys5Var.k;
                bitmapShader3 = ys5Var.n;
                bitmapShader4 = ys5Var.e;
                drawable4 = ys5Var.x;
                z4 = ys5Var.w;
                drawable3 = ys5Var.m;
                z3 = z11;
                drawable5 = ys5Var.o;
                f = ys5Var.p;
                f2 = ys5Var.q;
                bitmapShader5 = ys5Var.r;
                z5 = ys5Var.a;
                f3 = ys5Var.b;
            } else {
                z3 = z11;
                m = imageReceiver.m();
                y = imageReceiver.y();
                iArr = imageReceiver.X0;
                drawable = imageReceiver.k0;
                bitmapShader = imageReceiver.l0;
                drawable2 = imageReceiver.T;
                bitmapShader2 = imageReceiver.U;
                drawable3 = imageReceiver.b0;
                bitmapShader3 = imageReceiver.c0;
                bitmapShader4 = imageReceiver.d0;
                z4 = imageReceiver.C0;
                drawable4 = imageReceiver.D0;
                drawable5 = imageReceiver.n0;
                f = imageReceiver.i1;
                f2 = imageReceiver.j1;
                bitmapShader5 = imageReceiver.F0;
                f3 = imageReceiver.e1;
                z5 = ((m == null || m.s()) && (y == null || y.q())) ? false : true;
            }
            z6 = z4;
            f4 = f3;
            drawable6 = drawable4;
            BitmapShader bitmapShader12 = bitmapShader2;
            drawable7 = drawable3;
            f5 = f;
            BitmapShader bitmapShader13 = bitmapShader4;
            drawable8 = drawable2;
            drawable9 = drawable;
            int[] iArr4 = iArr;
            ia9 ia9Var = y;
            fn fnVar = m;
            drawable10 = drawable5;
            bitmapShader6 = bitmapShader3;
            try {
                int[] iArr5 = !imageReceiver.W0 ? null : iArr4;
                if (fnVar != null) {
                    fnVar.B(iArr5);
                }
                if (!z5 && !imageReceiver.A0 && !z3) {
                    imageReceiver.A0 = true;
                    bt5 bt5Var = imageReceiver.h1;
                    if (bt5Var != null) {
                        bt5Var.K(imageReceiver);
                    }
                }
                boolean z12 = imageReceiver.T0;
                if (!z12 && !imageReceiver.U0 && drawable9 != null && !z5) {
                    i2 = imageReceiver.V;
                    bitmapShader7 = bitmapShader13;
                    z7 = z5;
                    iArr2 = iArr5;
                    bitmapShader8 = bitmapShader;
                    i3 = imageReceiver.W;
                    drawable11 = drawable9;
                } else if (z12 || drawable8 == null || (z5 && drawable9 == null)) {
                    if (drawable6 != null && !z6) {
                        i2 = imageReceiver.V;
                        i3 = imageReceiver.W;
                        bitmapShader7 = bitmapShader13;
                        bitmapShader8 = bitmapShader5;
                        z7 = z5;
                        drawable11 = drawable6;
                    } else if (drawable7 != null) {
                        i2 = imageReceiver.e0;
                        i3 = imageReceiver.f0;
                        drawable11 = drawable7;
                        bitmapShader7 = bitmapShader13;
                        z7 = z5;
                        iArr2 = iArr5;
                        bitmapShader8 = bitmapShader6;
                    } else if (drawable10 instanceof BitmapDrawable) {
                        if (imageReceiver.m0 && bitmapShader13 == null) {
                            imageReceiver.y0(drawable10);
                            bitmapShader9 = imageReceiver.d0;
                        } else {
                            bitmapShader9 = bitmapShader13;
                        }
                        i2 = imageReceiver.e0;
                        bitmapShader7 = bitmapShader9;
                        bitmapShader8 = bitmapShader7;
                        z7 = z5;
                        iArr2 = iArr5;
                        i3 = imageReceiver.f0;
                        drawable11 = drawable10;
                    } else {
                        bitmapShader7 = bitmapShader13;
                        z7 = z5;
                        drawable11 = null;
                        bitmapShader8 = null;
                        i2 = 0;
                        i3 = 0;
                    }
                    iArr2 = iArr5;
                } else {
                    iArr2 = iArr5;
                    i2 = imageReceiver.V;
                    i3 = imageReceiver.W;
                    drawable11 = drawable8;
                    bitmapShader7 = bitmapShader13;
                    bitmapShader8 = bitmapShader12;
                    z7 = false;
                }
                float f9 = imageReceiver.o1;
                min = f9 > 0.0f ? Math.min((f9 * f5) + f5, 1.0f) : f5;
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (drawable11 != null) {
            if (imageReceiver.l1 != 0) {
                if (f2 == 1.0f || (!(drawable11 == drawable8 || drawable11 == drawable9) || drawable10 == null)) {
                    z9 = z7;
                    iArr3 = iArr2;
                    f6 = min;
                    drawable13 = drawable11;
                } else {
                    if (imageReceiver.m0 && bitmapShader7 == null) {
                        imageReceiver.y0(drawable10);
                        bitmapShader7 = imageReceiver.d0;
                    }
                    Drawable drawable15 = drawable11;
                    BitmapShader bitmapShader14 = bitmapShader7;
                    iArr3 = iArr2;
                    drawable13 = drawable15;
                    z9 = z7;
                    f6 = min;
                    imageReceiver.k(canvas, drawable10, (int) (f4 * 255.0f), bitmapShader14, i2, i3, ys5Var);
                    bitmapShader7 = bitmapShader14;
                }
                try {
                } catch (Exception e3) {
                    e = e3;
                    imageReceiver = this;
                    canvas3 = canvas;
                    z = true;
                    z2 = false;
                    mf4.g(e, z);
                    if (imageReceiver.H != null) {
                    }
                    if (z2) {
                    }
                    return z2;
                }
                if (!imageReceiver.n1) {
                    canvas2 = canvas;
                    i4 = i3;
                    drawable14 = drawable13;
                    i5 = i2;
                } else if (z9) {
                    Drawable drawable16 = drawable13;
                    imageReceiver.k(canvas, drawable16, (int) (f4 * 255.0f), bitmapShader8, i2, i3, ys5Var);
                    ys5Var2 = ys5Var;
                    drawable12 = drawable16;
                } else {
                    i4 = i3;
                    Drawable drawable17 = drawable13;
                    i5 = i2;
                    if (f6 != 1.0f) {
                        if (drawable17 == drawable8 || drawable17 == drawable9) {
                            if (drawable6 == null) {
                                if (drawable7 != null) {
                                    drawable10 = drawable7;
                                    bitmapShader11 = bitmapShader6;
                                    if (drawable10 != null) {
                                        int z13 = ((drawable10 instanceof tob) || (drawable10 instanceof zx3)) ? (int) bh4.z(1.0f, f6, f4, 255.0f) : (int) (f2 * f4 * 255.0f);
                                        drawable14 = drawable17;
                                        canvas2 = canvas;
                                        imageReceiver.k(canvas2, drawable10, z13, bitmapShader11, imageReceiver.e0, imageReceiver.f0, ys5Var);
                                        if (z13 != 255 && (drawable10 instanceof zx3)) {
                                            drawable10.setAlpha(dv7.d4);
                                        }
                                    }
                                } else {
                                    if (drawable10 != null) {
                                        if (imageReceiver.m0 && bitmapShader7 == null) {
                                            imageReceiver.y0(drawable10);
                                            bitmapShader10 = imageReceiver.d0;
                                            bitmapShader5 = bitmapShader10;
                                            bitmapShader11 = bitmapShader5;
                                            if (drawable10 != null) {
                                            }
                                        }
                                        bitmapShader5 = bitmapShader7;
                                        bitmapShader11 = bitmapShader5;
                                        if (drawable10 != null) {
                                        }
                                    }
                                    drawable10 = null;
                                    bitmapShader11 = null;
                                    if (drawable10 != null) {
                                    }
                                }
                            }
                            drawable10 = drawable6;
                            bitmapShader11 = bitmapShader5;
                            if (drawable10 != null) {
                            }
                        } else {
                            if (drawable17 == drawable7 || drawable17 == drawable6) {
                                if (drawable10 != null) {
                                    if (imageReceiver.m0 && bitmapShader7 == null) {
                                        imageReceiver.y0(drawable10);
                                        bitmapShader10 = imageReceiver.d0;
                                        bitmapShader5 = bitmapShader10;
                                        bitmapShader11 = bitmapShader5;
                                        if (drawable10 != null) {
                                        }
                                    }
                                    bitmapShader5 = bitmapShader7;
                                    bitmapShader11 = bitmapShader5;
                                    if (drawable10 != null) {
                                    }
                                }
                            } else if (drawable17 == drawable10 && drawable6 != null) {
                                drawable10 = drawable6;
                                bitmapShader11 = bitmapShader5;
                                if (drawable10 != null) {
                                }
                            }
                            drawable10 = null;
                            bitmapShader11 = null;
                            if (drawable10 != null) {
                            }
                        }
                        if (drawable12 == null && z8 && !z3) {
                            try {
                                imageReceiver.invalidate();
                            } catch (Exception e4) {
                                e = e4;
                                z = true;
                                mf4.g(e, z);
                                if (imageReceiver.H != null) {
                                }
                                if (z2) {
                                }
                                return z2;
                            }
                        }
                        if (imageReceiver.H != null && imageReceiver.R != null) {
                            canvas3.restore();
                        }
                        if (z2 && imageReceiver.R0 && imageReceiver.c != null) {
                            for (i = 0; i < imageReceiver.c.size(); i++) {
                                elb elbVar = (elb) ((at5) imageReceiver.c.get(i));
                                ArrayList arrayList = elbVar.a;
                                if (arrayList != null) {
                                    float alpha = imageReceiver.getAlpha();
                                    float r = imageReceiver.r();
                                    float s = imageReceiver.s();
                                    float f10 = imageReceiver.N0;
                                    elbVar.d = f10;
                                    float f11 = (16.0f * f10) / 9.0f;
                                    elbVar.e = f11;
                                    elbVar.b = r - (f10 / 2.0f);
                                    elbVar.c = s - (f11 / 2.0f);
                                    canvas3.save();
                                    canvas3.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x());
                                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                        ((alb) arrayList.get(i6)).a(canvas3, alpha);
                                    }
                                    canvas3.restore();
                                }
                            }
                        }
                        return z2;
                    }
                    drawable14 = drawable17;
                    canvas2 = canvas;
                }
                if (imageReceiver.o1 <= 0.0f || f6 >= 1.0f || !z6) {
                    z10 = false;
                } else {
                    canvas2.save();
                    imageReceiver.d1.rewind();
                    RectF rectF = bm.P;
                    float f12 = imageReceiver.L0;
                    float f13 = imageReceiver.M0;
                    rectF.set(f12, f13, imageReceiver.N0 + f12, imageReceiver.O0 + f13);
                    int i7 = 0;
                    while (true) {
                        int length = iArr3.length;
                        fArr = J1;
                        if (i7 >= length) {
                            break;
                        }
                        int i8 = i7 << 1;
                        float f14 = iArr3[i7];
                        fArr[i8] = f14;
                        fArr[i8 + 1] = f14;
                        i7++;
                    }
                    imageReceiver.d1.addRoundRect(bm.P, fArr, Path.Direction.CW);
                    canvas2.clipPath(imageReceiver.d1);
                    float interpolation = ((1.0f - t63.i.getInterpolation(f5)) * imageReceiver.o1) + 1.0f;
                    canvas2.scale(interpolation, interpolation, imageReceiver.r(), imageReceiver.s());
                    z10 = true;
                }
                Drawable drawable18 = drawable14;
                imageReceiver.k(canvas2, drawable18, (int) (f4 * f6 * 255.0f), bitmapShader8, i5, i4, ys5Var);
                if (z10) {
                    canvas.restore();
                }
                imageReceiver = this;
                ys5Var2 = ys5Var;
                drawable12 = drawable18;
            } else {
                Drawable drawable19 = drawable11;
                z9 = z7;
                imageReceiver = this;
                ys5Var2 = ys5Var;
                imageReceiver.k(canvas, drawable19, (int) (f4 * 255.0f), bitmapShader8, i2, i3, ys5Var2);
                drawable12 = drawable19;
            }
            imageReceiver.d(z9 && imageReceiver.n1, ys5Var2);
            canvas3 = canvas;
            z8 = z9;
        } else {
            drawable12 = drawable11;
            boolean z14 = z7;
            if (drawable10 == null) {
                canvas3 = canvas;
                z8 = z14;
                imageReceiver.d(z8, ys5Var);
                z2 = false;
                if (drawable12 == null) {
                    imageReceiver.invalidate();
                }
                if (imageReceiver.H != null) {
                    canvas3.restore();
                }
                if (z2) {
                    while (i < imageReceiver.c.size()) {
                    }
                }
                return z2;
            }
            if (drawable10 instanceof zlc) {
                ((zlc) drawable10).e = imageReceiver;
            }
            canvas3 = canvas;
            imageReceiver.k(canvas3, drawable10, (int) (f4 * 255.0f), null, imageReceiver.e0, imageReceiver.f0, ys5Var);
            z8 = z14;
            imageReceiver.d(z8, ys5Var);
        }
        z2 = true;
        if (drawable12 == null) {
        }
        if (imageReceiver.H != null) {
        }
        if (z2) {
        }
        return z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00b3, code lost:
    
        if ((r9 instanceof zx3) == false) goto L176;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean h0(Drawable drawable, String str, int i, boolean z, int i2) {
        fn m;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        boolean z2;
        bt5 bt5Var;
        boolean z3;
        if (drawable != null && str != null && this.q0 == i2) {
            if (i == 0) {
                if (str.equals(this.R)) {
                    bt5 bt5Var2 = this.h1;
                    if (bt5Var2 != null) {
                        bt5Var2.z0(i, drawable);
                    }
                    if (drawable instanceof fn) {
                        fn fnVar = (fn) drawable;
                        fnVar.C(this.r1, this.s1);
                        if (fnVar.o0) {
                            vs5.z().D(this.R);
                        }
                        if (this.z1) {
                            z3 = !fnVar.s();
                            this.T = drawable;
                            if (drawable instanceof y94) {
                            }
                            y0(drawable);
                            if (z3) {
                            }
                            this.i1 = 1.0f;
                            this.j1 = 1.0f;
                            bt5Var = this.h1;
                            if (bt5Var != null) {
                            }
                            if (!(drawable instanceof qm)) {
                            }
                            invalidate();
                            return true;
                        }
                        z3 = true;
                        this.T = drawable;
                        if (drawable instanceof y94) {
                        }
                        y0(drawable);
                        if (z3) {
                        }
                        this.i1 = 1.0f;
                        this.j1 = 1.0f;
                        bt5Var = this.h1;
                        if (bt5Var != null) {
                        }
                        if (!(drawable instanceof qm)) {
                        }
                        invalidate();
                        return true;
                    }
                    vs5.z().D(this.R);
                    if (this.z1 && (drawable == this.T || this.i1 < 1.0f)) {
                        z3 = false;
                        this.T = drawable;
                        if (drawable instanceof y94) {
                            y94 y94Var = (y94) drawable;
                            this.V = y94Var.b;
                            this.W = y94Var.a;
                        }
                        y0(drawable);
                        if (z3 || !this.R0 || (((z || this.T0) && !this.V0) || this.t1 == 0)) {
                            this.i1 = 1.0f;
                            this.j1 = 1.0f;
                        } else {
                            Drawable drawable5 = this.k0;
                            if (!(drawable5 instanceof ia9) || !((ia9) drawable5).q()) {
                                Drawable drawable6 = this.k0;
                                if (!(drawable6 instanceof fn) || !((fn) drawable6).s()) {
                                    if (this.T instanceof ia9) {
                                        Drawable drawable7 = this.n0;
                                        if (!(drawable7 instanceof ug6)) {
                                            if (!(drawable7 instanceof tob)) {
                                            }
                                        }
                                    }
                                    Drawable drawable8 = this.b0;
                                    if (drawable8 != null || this.n0 != null || this.V0) {
                                        if (drawable8 == null || this.n0 == null) {
                                            this.j1 = 1.0f;
                                        } else {
                                            this.j1 = this.i1;
                                        }
                                        this.i1 = 0.0f;
                                        this.k1 = System.currentTimeMillis();
                                        this.n1 = (this.D0 == null && this.b0 == null && this.n0 == null) ? false : true;
                                    }
                                }
                            }
                        }
                        bt5Var = this.h1;
                        if (bt5Var != null) {
                            Drawable drawable9 = this.T;
                            bt5Var.a0(this, (drawable9 == null && this.b0 == null && this.n0 == null && this.k0 == null) ? false : true, drawable9 == null && this.k0 == null, z);
                        }
                        if (!(drawable instanceof qm)) {
                            qm qmVar = (qm) drawable;
                            if (this.y1) {
                                qmVar.a(this);
                            }
                        } else if (drawable instanceof fn) {
                            fn fnVar2 = (fn) drawable;
                            boolean z4 = this.w0;
                            if (!fnVar2.o0) {
                                fnVar2.w0 = z4;
                            }
                            if (this.y1) {
                                fnVar2.e(this);
                            }
                            if (this.u0 && this.E == 0) {
                                fnVar2.j();
                            }
                            boolean z5 = this.x0;
                            fnVar2.E = z5;
                            if (z5) {
                                fnVar2.x(false);
                            }
                            this.A0 = false;
                            View view = this.e;
                            if (view != null) {
                                view.invalidate();
                            }
                        } else if (drawable instanceof ia9) {
                            ia9 ia9Var = (ia9) drawable;
                            if (this.y1) {
                                ia9Var.J0.add(this);
                            }
                            if (this.v0 && (!ia9Var.v() || this.E == 0)) {
                                ia9Var.start();
                            }
                            ia9Var.F(true);
                            ia9Var.G(this.y0);
                            ia9Var.M = this.z0;
                            ia9Var.F0 = this.b;
                            this.A0 = false;
                        }
                        invalidate();
                        return true;
                    }
                    z3 = true;
                    this.T = drawable;
                    if (drawable instanceof y94) {
                    }
                    y0(drawable);
                    if (z3) {
                    }
                    this.i1 = 1.0f;
                    this.j1 = 1.0f;
                    bt5Var = this.h1;
                    if (bt5Var != null) {
                    }
                    if (!(drawable instanceof qm)) {
                    }
                    invalidate();
                    return true;
                }
            } else {
                if (i != 3) {
                    if (i == 1) {
                        if (this.b0 == null && ((this.T0 || (((m = m()) == null || !m.s()) && (((drawable2 = this.T) == null || (drawable2 instanceof fn)) && ((drawable3 = this.k0) == null || (drawable3 instanceof fn))))) && str.equals(this.Z))) {
                            bt5 bt5Var3 = this.h1;
                            if (bt5Var3 != null) {
                                bt5Var3.z0(i, drawable);
                            }
                            vs5.z().D(this.Z);
                            this.b0 = drawable;
                            if (drawable instanceof y94) {
                                y94 y94Var2 = (y94) drawable;
                                this.e0 = y94Var2.b;
                                this.f0 = y94Var2.a;
                            }
                            y0(drawable);
                            if (z || this.l1 == 2) {
                                this.i1 = 1.0f;
                                this.j1 = 1.0f;
                            } else {
                                Object obj = this.h;
                                if ((obj instanceof pa7) && ((pa7) obj).h4() && ((pa7) this.h).o4()) {
                                    this.i1 = 1.0f;
                                    this.j1 = 1.0f;
                                } else {
                                    this.i1 = 0.0f;
                                    this.j1 = 1.0f;
                                    this.k1 = System.currentTimeMillis();
                                    this.n1 = this.n0 != null;
                                }
                            }
                        }
                    }
                    bt5Var = this.h1;
                    if (bt5Var != null) {
                    }
                    if (!(drawable instanceof qm)) {
                    }
                    invalidate();
                    return true;
                }
                if (str.equals(this.i0)) {
                    bt5 bt5Var4 = this.h1;
                    if (bt5Var4 != null) {
                        bt5Var4.z0(i, drawable);
                    }
                    if (drawable instanceof fn) {
                        fn fnVar3 = (fn) drawable;
                        fnVar3.C(this.r1, this.s1);
                        if (fnVar3.o0) {
                            vs5.z().D(this.i0);
                        }
                        if (this.z1 && (((z2 = (drawable4 = this.b0) instanceof fn)) || (this.T instanceof fn))) {
                            fnVar3.y(z2 ? ((fn) drawable4).c : 0L, true, true);
                        }
                    } else {
                        vs5.z().D(this.i0);
                    }
                    this.k0 = drawable;
                    y0(drawable);
                    if (this.T == null) {
                        if ((z || this.T0) && !this.V0) {
                            this.i1 = 1.0f;
                            this.j1 = 1.0f;
                        } else {
                            Drawable drawable10 = this.b0;
                            if ((drawable10 == null && this.n0 == null) || this.i1 == 1.0f || this.V0) {
                                if (drawable10 == null || this.n0 == null) {
                                    this.j1 = 1.0f;
                                } else {
                                    this.j1 = this.i1;
                                }
                                this.i1 = 0.0f;
                                this.k1 = System.currentTimeMillis();
                                this.n1 = (this.D0 == null && this.b0 == null && this.n0 == null) ? false : true;
                            }
                        }
                    }
                    bt5Var = this.h1;
                    if (bt5Var != null) {
                    }
                    if (!(drawable instanceof qm)) {
                    }
                    invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    public final void i(Canvas canvas, BitmapDrawable bitmapDrawable, ys5 ys5Var, int i) {
        if (ys5Var == null) {
            bitmapDrawable.setAlpha(i);
            if (bitmapDrawable instanceof ia9) {
                ((ia9) bitmapDrawable).m(canvas, null, false, this.s, 0);
                return;
            } else if (bitmapDrawable instanceof fn) {
                ((fn) bitmapDrawable).l(canvas, false, this.s, 0);
                return;
            } else {
                bitmapDrawable.draw(canvas);
                return;
            }
        }
        if (bitmapDrawable instanceof ia9) {
            ia9 ia9Var = (ia9) bitmapDrawable;
            float f = ys5Var.u;
            float f2 = ys5Var.v;
            float f3 = ys5Var.t;
            float f4 = ys5Var.s;
            ColorFilter colorFilter = ys5Var.z;
            int i2 = ys5Var.d;
            Paint[] paintArr = ia9Var.k0;
            RectF[] rectFArr = ia9Var.j0;
            if (rectFArr[i2] == null) {
                rectFArr[i2] = new RectF();
                Paint paint = new Paint(1);
                paintArr[i2] = paint;
                paint.setFilterBitmap(true);
            }
            paintArr[i2].setAlpha(i);
            paintArr[i2].setColorFilter(colorFilter);
            rectFArr[i2].set(f, f2, f + f3, f4 + f2);
            ia9Var.m(canvas, null, true, 0L, i2);
            return;
        }
        if (!(bitmapDrawable instanceof fn)) {
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (bitmap != null) {
                Paint paint2 = ys5Var.A;
                if (paint2 == null) {
                    paint2 = new Paint(1);
                    ys5Var.A = paint2;
                }
                paint2.setAlpha(i);
                ys5Var.A.setColorFilter(ys5Var.z);
                canvas.save();
                canvas.translate(ys5Var.u, ys5Var.v);
                canvas.scale(ys5Var.t / bitmap.getWidth(), ys5Var.s / bitmap.getHeight());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, ys5Var.A);
                canvas.restore();
                return;
            }
            return;
        }
        fn fnVar = (fn) bitmapDrawable;
        float f5 = ys5Var.u;
        float f6 = ys5Var.v;
        float f7 = ys5Var.t;
        float f8 = ys5Var.s;
        ColorFilter colorFilter2 = ys5Var.z;
        int i3 = ys5Var.d;
        Paint[] paintArr2 = fnVar.r0;
        RectF[] rectFArr2 = fnVar.q0;
        if (rectFArr2[i3] == null) {
            rectFArr2[i3] = new RectF();
            Paint paint3 = new Paint();
            paintArr2[i3] = paint3;
            paint3.setFilterBitmap(true);
        }
        paintArr2[i3].setAlpha(i);
        paintArr2[i3].setColorFilter(colorFilter2);
        rectFArr2[i3].set(f5, f6, f7 + f5, f8 + f6);
        fnVar.l(canvas, true, 0L, i3);
    }

    public final void i0(float f, float f2, float f3, float f4) {
        this.L0 = f;
        this.M0 = f2;
        this.N0 = f3;
        this.O0 = f4;
    }

    public void invalidate() {
        View view = this.e;
        if (view == null) {
            return;
        }
        if (this.K0) {
            view.invalidate();
            return;
        }
        float f = this.L0;
        float f2 = this.M0;
        view.invalidate((int) f, (int) f2, (int) (f + this.N0), (int) (f2 + this.O0));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:384|(1:386)(8:407|(2:409|(1:411))|412|(1:390)|391|392|(1:(3:395|(1:397)|398)(1:403))(1:404)|(2:400|401)(1:402))|387|(1:390)|391|392|(0)(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x088d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x088e, code lost:
    
        mf4.g(r0, true);
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x085f  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0894  */
    /* JADX WARN: Removed duplicated region for block: B:402:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0888 A[Catch: Exception -> 0x088d, TRY_LEAVE, TryCatch #1 {Exception -> 0x088d, blocks: (B:392:0x085a, B:395:0x0861, B:397:0x0869, B:398:0x086d, B:403:0x0883, B:404:0x0888), top: B:391:0x085a }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(Canvas canvas, Drawable drawable, int i, BitmapShader bitmapShader, int i2, int i3, int i4, ys5 ys5Var) {
        float f;
        float f2;
        float f3;
        float f4;
        ColorFilter colorFilter;
        RectF rectF;
        int[] iArr;
        tob tobVar;
        tob tobVar2;
        ColorFilter colorFilter2;
        boolean z;
        boolean z2;
        int i5;
        int intrinsicHeight;
        int intrinsicWidth;
        boolean z3;
        boolean z4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        ys5 ys5Var2;
        Path path;
        Path path2;
        float f10;
        float f11;
        if (ys5Var != null) {
            f = ys5Var.u;
            f2 = ys5Var.v;
            f3 = ys5Var.s;
            f4 = ys5Var.t;
            rectF = ys5Var.y;
            colorFilter = ys5Var.z;
            iArr = ys5Var.h;
        } else {
            f = this.L0;
            f2 = this.M0;
            f3 = this.O0;
            f4 = this.N0;
            colorFilter = this.p1;
            rectF = this.Q0;
            iArr = this.X0;
        }
        int[] iArr2 = !this.W0 ? null : iArr;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            boolean z5 = drawable instanceof ia9;
            if (z5) {
                ((ia9) drawable).a = this.B1;
            } else if (drawable instanceof fn) {
                ((fn) drawable).a = this.B1;
            }
            Paint paint = this.a1;
            Paint paint2 = bitmapShader != null ? paint : bitmapDrawable.getPaint();
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 29) {
                Object obj = this.G;
                if (obj == null || this.I != null) {
                    colorFilter2 = null;
                    paint2.setBlendMode(null);
                    if (paint2 != null || paint2.getColorFilter() == null) {
                        if (i4 != 0) {
                            if (i4 == 1) {
                                ColorFilter colorFilter3 = H1;
                                if (bitmapShader != null) {
                                    paint.setColorFilter(colorFilter3);
                                } else {
                                    bitmapDrawable.setColorFilter(colorFilter3);
                                }
                            } else {
                                ColorFilter colorFilter4 = I1;
                                if (bitmapShader != null) {
                                    paint.setColorFilter(colorFilter4);
                                } else {
                                    bitmapDrawable.setColorFilter(colorFilter4);
                                }
                            }
                        }
                    } else if (i4 == 0) {
                        if (bitmapShader != null) {
                            paint.setColorFilter(colorFilter2);
                        } else if (this.n0 != drawable) {
                            bitmapDrawable.setColorFilter(colorFilter2);
                        }
                    }
                    if (colorFilter != null && this.I == null) {
                        if (bitmapShader == null) {
                            paint.setColorFilter(colorFilter);
                        } else {
                            bitmapDrawable.setColorFilter(colorFilter);
                        }
                    }
                    z = bitmapDrawable instanceof fn;
                    if (!z || (bitmapDrawable instanceof ia9)) {
                        z2 = z;
                        i5 = i2 % 360;
                        if (i5 != 90 || i5 == 270) {
                            intrinsicHeight = bitmapDrawable.getIntrinsicHeight();
                            intrinsicWidth = bitmapDrawable.getIntrinsicWidth();
                        } else {
                            intrinsicHeight = bitmapDrawable.getIntrinsicWidth();
                            intrinsicWidth = bitmapDrawable.getIntrinsicHeight();
                        }
                        z3 = false;
                    } else {
                        Bitmap bitmap = bitmapDrawable.getBitmap();
                        if (bitmap != null && bitmap.isRecycled()) {
                            return;
                        }
                        z2 = z;
                        int i7 = i2 % 360;
                        if (i7 == 90 || i7 == 270) {
                            intrinsicHeight = bitmap.getHeight();
                            intrinsicWidth = bitmap.getWidth();
                        } else {
                            intrinsicHeight = bitmap.getWidth();
                            intrinsicWidth = bitmap.getHeight();
                        }
                        z3 = bitmapDrawable instanceof ct5;
                    }
                    float f12 = this.P0 * 2.0f;
                    z4 = z3;
                    float f13 = f4 - f12;
                    float f14 = f3 - f12;
                    float f15 = f4 != 0.0f ? 1.0f : intrinsicHeight / f13;
                    float f16 = f3 != 0.0f ? 1.0f : intrinsicWidth / f14;
                    if (z4) {
                        f15 /= 1.2f;
                        f16 /= 1.2f;
                    }
                    float f17 = f15;
                    float f18 = f16;
                    if (bitmapShader == null && ys5Var == null) {
                        boolean z6 = this.S0;
                        float[] fArr = J1;
                        RectF rectF2 = this.b1;
                        Matrix matrix = this.c1;
                        if (z6) {
                            float max = Math.max(f17, f18);
                            float f19 = (int) (intrinsicHeight / max);
                            float f20 = (int) (intrinsicWidth / max);
                            rectF.set(nq1.y(f4, f19, 2.0f, f), nq1.y(f3, f20, 2.0f, f2), bh4.e(f4, f19, 2.0f, f), bh4.e(f3, f20, 2.0f, f2));
                            if (this.R0) {
                                matrix.reset();
                                matrix.setTranslate((int) rectF.left, (int) rectF.top);
                                if (i3 != 0) {
                                    matrix.preScale(i3 == 1 ? -1.0f : 1.0f, i3 == 2 ? -1.0f : 1.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
                                }
                                if (i2 == 90) {
                                    matrix.preRotate(90.0f);
                                    matrix.preTranslate(0.0f, -rectF.width());
                                } else if (i2 == 180) {
                                    matrix.preRotate(180.0f);
                                    matrix.preTranslate(-rectF.width(), -rectF.height());
                                } else if (i2 == 270) {
                                    matrix.preRotate(270.0f);
                                    matrix.preTranslate(-rectF.height(), 0.0f);
                                }
                                float f21 = 1.0f / max;
                                matrix.preScale(f21, f21);
                                bitmapShader.setLocalMatrix(matrix);
                                paint.setShader(bitmapShader);
                                paint.setAlpha(i);
                                rectF2.set(rectF);
                                if (!this.Y0 || !this.W0) {
                                    int[] iArr3 = iArr2;
                                    for (int i8 = 0; i8 < iArr3.length; i8++) {
                                        int i9 = i8 << 1;
                                        float f22 = iArr3[i8];
                                        fArr[i9] = f22;
                                        fArr[i9 + 1] = f22;
                                    }
                                    this.d1.reset();
                                    this.d1.addRoundRect(rectF2, fArr, Path.Direction.CW);
                                    this.d1.close();
                                    if (canvas != null) {
                                        canvas.drawPath(this.d1, paint);
                                    }
                                } else if (canvas != null) {
                                    try {
                                        int i10 = iArr2[0];
                                        if (i10 == 0) {
                                            canvas.drawRect(rectF2, paint);
                                        } else {
                                            float f23 = i10;
                                            canvas.drawRoundRect(rectF2, f23, f23, paint);
                                        }
                                    } catch (Exception e) {
                                        J(bitmapDrawable);
                                        mf4.g(e, true);
                                    }
                                }
                            }
                        } else {
                            int[] iArr4 = iArr2;
                            float f24 = f3;
                            float f25 = f4;
                            if (this.M != null) {
                                rectF2.set(0.0f, 0.0f, this.K.getWidth(), this.K.getHeight());
                                this.M.drawBitmap(this.H, (Rect) null, rectF2, (Paint) null);
                                this.M.drawBitmap(bitmapDrawable.getBitmap(), (Rect) null, rectF2, this.N);
                            }
                            if (bitmapShader != this.U || this.I == null) {
                                paint.setShader(bitmapShader);
                            } else {
                                Shader shader = this.J;
                                if (shader != null) {
                                    paint.setShader(shader);
                                } else {
                                    paint.setShader(this.L);
                                }
                            }
                            float min = 1.0f / Math.min(f17, f18);
                            float f26 = this.P0;
                            rectF2.set(f + f26, f2 + f26, (f + f25) - f26, (f2 + f24) - f26);
                            if (Math.abs(f17 - f18) > 5.0E-4f) {
                                float f27 = intrinsicHeight / f18;
                                if (f27 > f13) {
                                    float f28 = (int) f27;
                                    f11 = f13;
                                    rectF.set(bh4.x(f28, f11, 2.0f, f), f2, bh4.e(f28, f11, 2.0f, f), f2 + f14);
                                    f10 = f14;
                                } else {
                                    f11 = f13;
                                    float f29 = (int) (intrinsicWidth / f17);
                                    f10 = f14;
                                    rectF.set(f, bh4.x(f29, f10, 2.0f, f2), f + f11, bh4.e(f29, f10, 2.0f, f2));
                                }
                            } else {
                                f10 = f14;
                                f11 = f13;
                                rectF.set(f, f2, f + f11, f2 + f10);
                            }
                            if (this.R0) {
                                matrix.reset();
                                if (z4) {
                                    matrix.setTranslate((rectF.left + this.P0) - (((rectF.width() * 1.2f) - rectF.width()) / 2.0f), (rectF.top + this.P0) - (((rectF.height() * 1.2f) - rectF.height()) / 2.0f));
                                } else {
                                    float f30 = rectF.left;
                                    float f31 = this.P0;
                                    matrix.setTranslate(f30 + f31, rectF.top + f31);
                                }
                                if (i3 != 0) {
                                    matrix.preScale(i3 == 1 ? -1.0f : 1.0f, i3 == 2 ? -1.0f : 1.0f, rectF.width() / 2.0f, rectF.height() / 2.0f);
                                }
                                if (i2 == 90) {
                                    matrix.preRotate(90.0f);
                                    matrix.preTranslate(0.0f, -rectF.width());
                                } else if (i2 == 180) {
                                    matrix.preRotate(180.0f);
                                    matrix.preTranslate(-rectF.width(), -rectF.height());
                                } else if (i2 == 270) {
                                    matrix.preRotate(270.0f);
                                    matrix.preTranslate(-rectF.height(), 0.0f);
                                }
                                matrix.preScale(min, min);
                                if (this.q1) {
                                    float f32 = ((bm.x << 1) + f11) / f11;
                                    matrix.postScale(f32, f32, rectF.centerX(), rectF.centerY());
                                }
                                BitmapShader bitmapShader2 = this.L;
                                if (bitmapShader2 != null) {
                                    bitmapShader2.setLocalMatrix(matrix);
                                }
                                bitmapShader.setLocalMatrix(matrix);
                                if (this.J != null) {
                                    int width = this.H.getWidth();
                                    int height = this.H.getHeight();
                                    float f33 = f4 == 0.0f ? 1.0f : width / f11;
                                    float f34 = f3 == 0.0f ? 1.0f : height / f10;
                                    if (Math.abs(f33 - f34) > 5.0E-4f) {
                                        float f35 = width / f34;
                                        if (f35 > f11) {
                                            width = (int) f35;
                                            float f36 = width;
                                            rectF.set(bh4.x(f36, f11, 2.0f, f), f2, bh4.e(f36, f11, 2.0f, f), f2 + f10);
                                        } else {
                                            height = (int) (height / f33);
                                            float f37 = height;
                                            rectF.set(f, bh4.x(f37, f10, 2.0f, f2), f + f11, bh4.e(f37, f10, 2.0f, f2));
                                        }
                                    } else {
                                        rectF.set(f, f2, f + f11, f2 + f10);
                                    }
                                    float min2 = 1.0f / Math.min(f4 == 0.0f ? 1.0f : width / f11, f3 == 0.0f ? 1.0f : height / f10);
                                    matrix.reset();
                                    float f38 = rectF.left;
                                    float f39 = this.P0;
                                    matrix.setTranslate(f38 + f39, rectF.top + f39);
                                    matrix.preScale(min2, min2);
                                    this.I.setLocalMatrix(matrix);
                                }
                                paint.setAlpha(i);
                                if (!this.Y0 || !this.W0) {
                                    for (int i11 = 0; i11 < iArr4.length; i11++) {
                                        int i12 = i11 << 1;
                                        float f40 = iArr4[i11];
                                        fArr[i12] = f40;
                                        fArr[i12 + 1] = f40;
                                    }
                                    this.d1.reset();
                                    this.d1.addRoundRect(rectF2, fArr, Path.Direction.CW);
                                    this.d1.close();
                                    if (canvas != null) {
                                        canvas.drawPath(this.d1, paint);
                                    }
                                } else if (canvas != null) {
                                    try {
                                        int i13 = iArr4[0];
                                        if (i13 != 0) {
                                            float f41 = i13;
                                            canvas.drawRoundRect(rectF2, f41, f41, paint);
                                        } else if (z4) {
                                            RectF rectF3 = bm.P;
                                            rectF3.set(rectF2);
                                            rectF3.inset((-((rectF.width() * 1.2f) - rectF.width())) / 2.0f, (-((rectF.height() * 1.2f) - rectF.height())) / 2.0f);
                                            canvas.drawRect(rectF3, paint);
                                        } else {
                                            canvas.drawRect(rectF2, paint);
                                        }
                                    } catch (Exception e2) {
                                        if (ys5Var == null) {
                                            J(bitmapDrawable);
                                        }
                                        mf4.g(e2, true);
                                    }
                                }
                            }
                        }
                    } else {
                        float f42 = f4;
                        int[] iArr5 = iArr2;
                        float f43 = f3;
                        if (!this.S0) {
                            float max2 = Math.max(f17, f18);
                            canvas.save();
                            int i14 = (int) (intrinsicHeight / max2);
                            int i15 = (int) (intrinsicWidth / max2);
                            if (ys5Var == null) {
                                float f44 = i14;
                                f9 = f42;
                                float f45 = i15;
                                f8 = f43;
                                rectF.set(nq1.y(f9, f44, 2.0f, f), nq1.y(f8, f45, 2.0f, f2), bh4.e(f9, f44, 2.0f, f), bh4.e(f8, f45, 2.0f, f2));
                                bitmapDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                                if (z2) {
                                    ((fn) bitmapDrawable).z(rectF.left, rectF.top, rectF.width(), rectF.height());
                                }
                            } else {
                                f8 = f43;
                                f9 = f42;
                            }
                            if (ys5Var == null || iArr5 == null || iArr5[0] <= 0) {
                                ys5Var2 = ys5Var;
                            } else {
                                canvas.save();
                                path = ys5Var.B;
                                if (path == null) {
                                    path2 = new Path();
                                    ys5Var2 = ys5Var;
                                    ys5Var2.B = path2;
                                } else {
                                    ys5Var2 = ys5Var;
                                    path2 = ys5Var2.B;
                                }
                                path2.rewind();
                                RectF rectF4 = bm.P;
                                rectF4.set(f, f2, f + f9, f8 + f2);
                                path2.addRoundRect(rectF4, iArr5[0], iArr5[2], Path.Direction.CW);
                                canvas.clipPath(path2);
                            }
                            if (this.R0) {
                                try {
                                    bitmapDrawable.setAlpha(i);
                                    i(canvas, bitmapDrawable, ys5Var2, i);
                                } catch (Exception e3) {
                                    if (ys5Var2 == null) {
                                        J(bitmapDrawable);
                                    }
                                    mf4.g(e3, true);
                                }
                            }
                            canvas.restore();
                            if (ys5Var2 != null && iArr5 != null && iArr5[0] > 0) {
                                canvas.restore();
                            }
                        } else if (canvas != null) {
                            if (Math.abs(f17 - f18) > 1.0E-5f) {
                                canvas.save();
                                if (this.C1) {
                                    f6 = f18;
                                    canvas.clipRect(f, f2, f + f42, f2 + f43);
                                } else {
                                    f6 = f18;
                                }
                                if (i3 == 1) {
                                    f7 = 2.0f;
                                    canvas.scale(-1.0f, 1.0f, f42 / 2.0f, f43 / 2.0f);
                                } else {
                                    f7 = 2.0f;
                                    if (i3 == 2) {
                                        canvas.scale(1.0f, -1.0f, f42 / 2.0f, f43 / 2.0f);
                                    }
                                }
                                int i16 = i2 % 360;
                                if (i16 != 0) {
                                    if (this.g1) {
                                        canvas.rotate(i2, f42 / f7, f43 / f7);
                                    } else {
                                        canvas.rotate(i2, 0.0f, 0.0f);
                                    }
                                }
                                float f46 = intrinsicHeight / f6;
                                if (f46 > f42) {
                                    float f47 = (int) f46;
                                    rectF.set(bh4.x(f47, f42, 2.0f, f), f2, bh4.e(f47, f42, 2.0f, f), f2 + f43);
                                } else {
                                    float f48 = (int) (intrinsicWidth / f17);
                                    rectF.set(f, bh4.x(f48, f43, 2.0f, f2), f + f42, bh4.e(f48, f43, 2.0f, f2));
                                }
                                if (z2) {
                                    ((fn) bitmapDrawable).z(f, f2, f42, f43);
                                }
                                if (ys5Var == null) {
                                    if (i16 == 90 || i16 == 270) {
                                        float width2 = rectF.width() / 2.0f;
                                        float height2 = rectF.height() / 2.0f;
                                        float centerX = rectF.centerX();
                                        float centerY = rectF.centerY();
                                        bitmapDrawable.setBounds((int) (centerX - height2), (int) (centerY - width2), (int) (centerX + height2), (int) (centerY + width2));
                                    } else {
                                        bitmapDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                                    }
                                }
                                if (this.R0) {
                                    if (i6 >= 29) {
                                        try {
                                            if (this.G != null) {
                                                bitmapDrawable.getPaint().setBlendMode(pb5.e(this.G));
                                            } else {
                                                bitmapDrawable.getPaint().setBlendMode(null);
                                            }
                                        } catch (Exception e4) {
                                            if (ys5Var == null) {
                                                J(bitmapDrawable);
                                            }
                                            mf4.g(e4, true);
                                        }
                                    }
                                    i(canvas, bitmapDrawable, ys5Var, i);
                                }
                                canvas.restore();
                            } else {
                                canvas.save();
                                if (i3 == 1) {
                                    f5 = 2.0f;
                                    canvas.scale(-1.0f, 1.0f, f42 / 2.0f, f43 / 2.0f);
                                } else {
                                    f5 = 2.0f;
                                    if (i3 == 2) {
                                        canvas.scale(1.0f, -1.0f, f42 / 2.0f, f43 / 2.0f);
                                    }
                                }
                                int i17 = i2 % 360;
                                if (i17 != 0) {
                                    if (this.g1) {
                                        canvas.rotate(i2, f42 / f5, f43 / f5);
                                    } else {
                                        canvas.rotate(i2, 0.0f, 0.0f);
                                    }
                                }
                                rectF.set(f, f2, f + f42, f2 + f43);
                                if (this.q1) {
                                    float f49 = -bm.x;
                                    rectF.inset(f49, f49);
                                }
                                if (z2) {
                                    ((fn) bitmapDrawable).z(f, f2, f42, f43);
                                }
                                if (ys5Var == null) {
                                    if (i17 == 90 || i17 == 270) {
                                        float width3 = rectF.width() / 2.0f;
                                        float height3 = rectF.height() / 2.0f;
                                        float centerX2 = rectF.centerX();
                                        float centerY2 = rectF.centerY();
                                        bitmapDrawable.setBounds((int) (centerX2 - height3), (int) (centerY2 - width3), (int) (centerX2 + height3), (int) (centerY2 + width3));
                                    } else {
                                        bitmapDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                                    }
                                }
                                if (this.R0) {
                                    if (i6 >= 29) {
                                        try {
                                            if (this.G != null) {
                                                bitmapDrawable.getPaint().setBlendMode(pb5.e(this.G));
                                            } else {
                                                bitmapDrawable.getPaint().setBlendMode(null);
                                            }
                                        } catch (Exception e5) {
                                            J(bitmapDrawable);
                                            mf4.g(e5, true);
                                        }
                                    }
                                    i(canvas, bitmapDrawable, ys5Var, i);
                                }
                                canvas.restore();
                            }
                        }
                    }
                    if (!z5) {
                        ((ia9) drawable).a = false;
                        return;
                    } else {
                        if (drawable instanceof fn) {
                            ((fn) drawable).a = false;
                            return;
                        }
                        return;
                    }
                }
                paint2.setBlendMode(pb5.e(obj));
            }
            colorFilter2 = null;
            if (paint2 != null) {
            }
            if (i4 != 0) {
            }
            if (colorFilter != null) {
                if (bitmapShader == null) {
                }
            }
            z = bitmapDrawable instanceof fn;
            if (z) {
            }
            z2 = z;
            i5 = i2 % 360;
            if (i5 != 90) {
            }
            intrinsicHeight = bitmapDrawable.getIntrinsicHeight();
            intrinsicWidth = bitmapDrawable.getIntrinsicWidth();
            z3 = false;
            float f122 = this.P0 * 2.0f;
            z4 = z3;
            float f132 = f4 - f122;
            float f142 = f3 - f122;
            float f152 = f4 != 0.0f ? 1.0f : intrinsicHeight / f132;
            if (f3 != 0.0f) {
            }
            if (z4) {
            }
            float f172 = f152;
            float f182 = f16;
            if (bitmapShader == null) {
            }
            float f422 = f4;
            int[] iArr52 = iArr2;
            float f432 = f3;
            if (!this.S0) {
            }
            if (!z5) {
            }
        } else {
            float f50 = f4;
            if (ys5Var == null) {
                if (this.S0) {
                    int intrinsicWidth2 = drawable.getIntrinsicWidth();
                    int intrinsicHeight2 = drawable.getIntrinsicHeight();
                    float f51 = this.P0 * 2.0f;
                    float f52 = f50 - f51;
                    float f53 = f3 - f51;
                    float max3 = Math.max(f50 != 0.0f ? intrinsicWidth2 / f52 : 1.0f, f3 == 0.0f ? 1.0f : intrinsicHeight2 / f53);
                    float f54 = (int) (intrinsicWidth2 / max3);
                    float f55 = (int) (intrinsicHeight2 / max3);
                    rectF.set(nq1.y(f50, f54, 2.0f, f), nq1.y(f3, f55, 2.0f, f2), bh4.e(f50, f54, 2.0f, f), bh4.e(f3, f55, 2.0f, f2));
                } else {
                    rectF.set(f, f2, f + f50, f3 + f2);
                }
                drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            }
            if (!this.R0 || canvas == null) {
                return;
            }
            if (!(drawable instanceof tob)) {
                if (drawable instanceof hl2) {
                    Drawable drawable2 = ((hl2) drawable).a;
                    if (drawable2 instanceof tob) {
                        tobVar2 = (tob) drawable2;
                        tobVar2.k = this;
                    }
                }
                tobVar = null;
                if (colorFilter != null && drawable != null) {
                    drawable.setColorFilter(colorFilter);
                }
                drawable.setAlpha(i);
                if (ys5Var != null) {
                    drawable.draw(canvas);
                } else if (tobVar != null) {
                    long j = ys5Var.c;
                    if (j == 0) {
                        j = System.currentTimeMillis();
                    }
                    ((tob) drawable).c(canvas, true, ys5Var.d, j, ys5Var.u, ys5Var.v, ys5Var.t, ys5Var.s);
                } else {
                    drawable.draw(canvas);
                }
                if (tobVar == null) {
                    tobVar.k = null;
                    return;
                }
                return;
            }
            tobVar2 = (tob) drawable;
            tobVar2.k = this;
            tobVar = tobVar2;
            if (colorFilter != null) {
                drawable.setColorFilter(colorFilter);
            }
            drawable.setAlpha(i);
            if (ys5Var != null) {
            }
            if (tobVar == null) {
            }
        }
    }

    public final void j0(Rect rect) {
        if (rect != null) {
            this.L0 = rect.left;
            this.M0 = rect.top;
            this.N0 = rect.width();
            this.O0 = rect.height();
        }
    }

    public final void k(Canvas canvas, Drawable drawable, int i, BitmapShader bitmapShader, int i2, int i3, ys5 ys5Var) {
        if (this.f1 == 0) {
            float f = this.u1;
            if (f != 0.0f) {
                float f2 = f - 0.10666667f;
                this.u1 = f2;
                if (f2 < 0.0f) {
                    this.u1 = 0.0f;
                }
                invalidate();
            }
        }
        int i4 = this.f1;
        if (i4 != 0) {
            this.u1 = 1.0f;
            this.v1 = i4;
        }
        float f3 = this.u1;
        if (f3 == 0.0f || f3 == 1.0f) {
            j(canvas, drawable, i, bitmapShader, i2, i3, i4, ys5Var);
        } else {
            j(canvas, drawable, i, bitmapShader, i2, i3, i4, ys5Var);
            j(canvas, drawable, (int) (i * this.u1), bitmapShader, i2, i3, this.v1, ys5Var);
        }
    }

    public final void k0(RectF rectF) {
        if (rectF != null) {
            this.L0 = rectF.left;
            this.M0 = rectF.top;
            this.N0 = rectF.width();
            this.O0 = rectF.height();
        }
    }

    public final qm l() {
        Drawable drawable = this.k0;
        if (drawable instanceof qm) {
            return (qm) drawable;
        }
        Drawable drawable2 = this.T;
        if (drawable2 instanceof qm) {
            return (qm) drawable2;
        }
        Drawable drawable3 = this.b0;
        if (drawable3 instanceof qm) {
            return (qm) drawable3;
        }
        Drawable drawable4 = this.n0;
        if (drawable4 instanceof qm) {
            return (qm) drawable4;
        }
        return null;
    }

    public final void l0(int i) {
        this.N0 = i;
    }

    public final fn m() {
        Drawable drawable = this.k0;
        if (drawable instanceof fn) {
            return (fn) drawable;
        }
        Drawable drawable2 = this.T;
        if (drawable2 instanceof fn) {
            return (fn) drawable2;
        }
        Drawable drawable3 = this.b0;
        if (drawable3 instanceof fn) {
            return (fn) drawable3;
        }
        Drawable drawable4 = this.n0;
        if (drawable4 instanceof fn) {
            return (fn) drawable4;
        }
        return null;
    }

    public final void m0(int i) {
        this.x = i;
        if (this.y1) {
            this.E = dv7.e().p & (~this.x);
        }
    }

    public final Bitmap n() {
        ia9 y = y();
        if (y != null && y.q()) {
            if (y.R != null) {
                return y.R;
            }
            if (y.S != null) {
                return y.S;
            }
            return null;
        }
        fn m = m();
        if (m != null && m.s()) {
            return m.m();
        }
        Drawable drawable = this.k0;
        if ((drawable instanceof BitmapDrawable) && !(drawable instanceof fn) && !(drawable instanceof ia9)) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Drawable drawable2 = this.T;
        if ((drawable2 instanceof BitmapDrawable) && !(drawable2 instanceof fn) && !(drawable instanceof ia9)) {
            return ((BitmapDrawable) drawable2).getBitmap();
        }
        Drawable drawable3 = this.b0;
        if ((drawable3 instanceof BitmapDrawable) && !(drawable3 instanceof fn) && !(drawable instanceof ia9)) {
            return ((BitmapDrawable) drawable3).getBitmap();
        }
        Drawable drawable4 = this.n0;
        if (drawable4 instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable4).getBitmap();
        }
        return null;
    }

    public final void n0(long j, long j2) {
        this.r1 = j;
        this.s1 = j2;
        Drawable drawable = this.k0;
        if (drawable instanceof fn) {
            ((fn) drawable).C(j, j2);
        }
    }

    public final int o() {
        fn m = m();
        if (m != null) {
            int i = this.V;
            return (i % 360 == 0 || i % 360 == 180) ? m.getIntrinsicHeight() : m.getIntrinsicWidth();
        }
        ia9 y = y();
        if (y != null) {
            return y.c;
        }
        Bitmap n = n();
        if (n != null) {
            int i2 = this.V;
            return (i2 % 360 == 0 || i2 % 360 == 180) ? n.getHeight() : n.getWidth();
        }
        Drawable drawable = this.n0;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return 1;
    }

    public final void o0(int i, int i2, boolean z) {
        while (i < 0) {
            i += 360;
        }
        while (i > 360) {
            i -= 360;
        }
        this.e0 = i;
        this.V = i;
        this.f0 = i2;
        this.W = i2;
        this.g1 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zs5 p() {
        Bitmap bitmap;
        String str;
        Bitmap bitmap2;
        String str2;
        fn m = m();
        ia9 y = y();
        int i = 0;
        if (y != null && y.q()) {
            bitmap = y.R != null ? y.R : y.S != null ? y.S : null;
        } else if (m == null || !m.s()) {
            Drawable drawable = this.k0;
            if (!(drawable instanceof BitmapDrawable) || (drawable instanceof fn) || (drawable instanceof ia9)) {
                Drawable drawable2 = this.T;
                if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof fn) || (drawable instanceof ia9)) {
                    Drawable drawable3 = this.b0;
                    if (!(drawable3 instanceof BitmapDrawable) || (drawable3 instanceof fn) || (drawable instanceof ia9)) {
                        Drawable drawable4 = this.n0;
                        if (!(drawable4 instanceof BitmapDrawable)) {
                            bitmap = null;
                            str = null;
                            if (bitmap != null) {
                                return new zs5(bitmap, str, i);
                            }
                            return null;
                        }
                        bitmap = ((BitmapDrawable) drawable4).getBitmap();
                    } else {
                        bitmap2 = ((BitmapDrawable) drawable3).getBitmap();
                        str2 = this.Z;
                    }
                } else {
                    bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
                    str2 = this.R;
                }
            } else {
                bitmap2 = ((BitmapDrawable) drawable).getBitmap();
                str2 = this.i0;
            }
            Bitmap bitmap3 = bitmap2;
            str = str2;
            bitmap = bitmap3;
            if (bitmap != null) {
            }
        } else {
            bitmap = m.m();
            i = m.d[2];
            if (i != 0) {
                return new zs5(Bitmap.createBitmap(bitmap), null, i);
            }
        }
        str = null;
        if (bitmap != null) {
        }
    }

    public final void p0(View view) {
        this.e = view;
        fn m = m();
        if (m == null || !this.y1) {
            return;
        }
        View view2 = this.e;
        if (m.s0 == null) {
            m.s0 = new WeakReference(view2);
        }
    }

    public final int q() {
        fn m = m();
        if (m != null) {
            int i = this.V;
            return (i % 360 == 0 || i % 360 == 180) ? m.getIntrinsicWidth() : m.getIntrinsicHeight();
        }
        ia9 y = y();
        if (y != null) {
            return y.b;
        }
        Bitmap n = n();
        if (n != null) {
            int i2 = this.V;
            return (i2 % 360 == 0 || i2 % 360 == 180) ? n.getWidth() : n.getHeight();
        }
        Drawable drawable = this.n0;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return 1;
    }

    public final void q0(int i) {
        s0(new int[]{i, i, i, i});
    }

    public final float r() {
        return (this.N0 / 2.0f) + this.L0;
    }

    public final void r0(int i, int i2, int i3, int i4) {
        s0(new int[]{i, i2, i3, i4});
    }

    public final float s() {
        return (this.O0 / 2.0f) + this.M0;
    }

    public void s0(int[] iArr) {
        int i = iArr[0];
        this.Y0 = true;
        int i2 = 0;
        boolean z = false;
        while (true) {
            int[] iArr2 = this.X0;
            if (i2 >= iArr2.length) {
                break;
            }
            int i3 = iArr2[i2];
            int i4 = iArr[i2];
            if (i3 != i4) {
                z = true;
            }
            if (i != i4) {
                this.Y0 = false;
            }
            iArr2[i2] = i4;
            i2++;
        }
        if (z) {
            Drawable drawable = this.T;
            if (drawable != null && this.U == null) {
                y0(drawable);
            }
            Drawable drawable2 = this.k0;
            if (drawable2 != null && this.l0 == null) {
                y0(drawable2);
            }
            Drawable drawable3 = this.b0;
            if (drawable3 != null) {
                y0(drawable3);
            }
            Drawable drawable4 = this.n0;
            if (drawable4 != null) {
                y0(drawable4);
            }
        }
    }

    public void setAlpha(float f) {
        this.e1 = f;
    }

    public final Drawable t() {
        Drawable drawable = this.k0;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = this.T;
        if (drawable2 != null) {
            return drawable2;
        }
        Drawable drawable3 = this.b0;
        if (drawable3 != null) {
            return drawable3;
        }
        Drawable drawable4 = this.n0;
        if (drawable4 != null) {
            return drawable4;
        }
        return null;
    }

    public final void t0() {
        if (!this.W0) {
            this.W0 = true;
            Drawable drawable = this.T;
            if (drawable != null && this.U == null) {
                y0(drawable);
            }
            Drawable drawable2 = this.k0;
            if (drawable2 != null && this.l0 == null) {
                y0(drawable2);
            }
            Drawable drawable3 = this.b0;
            if (drawable3 != null) {
                y0(drawable3);
            }
            Drawable drawable4 = this.n0;
            if (drawable4 != null) {
                y0(drawable4);
            }
        }
    }

    public final zs5 u() {
        String str;
        Drawable drawable = this.k0;
        if (!(drawable instanceof BitmapDrawable) || (drawable instanceof fn) || (drawable instanceof ia9)) {
            Drawable drawable2 = this.T;
            if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof fn) || (drawable instanceof ia9)) {
                drawable2 = this.b0;
                if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof fn) || (drawable instanceof ia9)) {
                    drawable = this.n0;
                    if (drawable instanceof BitmapDrawable) {
                        str = null;
                    } else {
                        str = null;
                        drawable = null;
                    }
                } else {
                    str = this.Z;
                }
            } else {
                str = this.R;
            }
            drawable = drawable2;
        } else {
            str = this.i0;
        }
        if (drawable == null) {
            return null;
        }
        zs5 zs5Var = new zs5();
        zs5Var.d = drawable;
        zs5Var.a = str;
        zs5Var.e = 0;
        if (str != null) {
            vs5.z().D(zs5Var.a);
        }
        return zs5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u0(Drawable drawable) {
        kz kzVar;
        Drawable drawable2 = this.n0;
        if (drawable != drawable2) {
            if (!(drawable2 instanceof kz)) {
                kzVar = null;
            } else if (drawable2.equals(drawable)) {
                return;
            } else {
                kzVar = (kz) this.n0;
            }
            this.n0 = drawable;
            if (this.y1 && (drawable instanceof kz)) {
                ((kz) drawable).c(this);
            }
            if (!this.y1 || kzVar == null) {
                return;
            }
            kzVar.b(this);
        }
    }

    public final float v() {
        float width;
        float height;
        int i = this.V % dv7.J2;
        RectF rectF = this.Q0;
        if (i != 0) {
            width = rectF.height();
            height = rectF.width();
        } else {
            width = rectF.width();
            height = rectF.height();
        }
        return width / height;
    }

    public final void v0(boolean z, boolean z2) {
        if (this.R0 != z) {
            this.R0 = z;
            if (z2) {
                invalidate();
                s39 s39Var = this.F1;
                if (s39Var != null) {
                    s39Var.run();
                }
            }
        }
    }

    public final float w() {
        return this.L0 + this.N0;
    }

    public final void w0(boolean z) {
        fn m = m();
        if (m != null) {
            boolean z2 = this.w0;
            if (!m.o0) {
                m.w0 = z2;
            }
            m.start();
            return;
        }
        ia9 y = y();
        if (y == null || y.l0) {
            return;
        }
        y.D(z);
    }

    public final float x() {
        return this.M0 + this.O0;
    }

    public final void x0() {
        fn m = m();
        if (m != null) {
            m.stop();
            return;
        }
        ia9 y = y();
        if (y != null) {
            y.stop();
        }
    }

    public final ia9 y() {
        Drawable drawable = this.k0;
        if (drawable instanceof ia9) {
            return (ia9) drawable;
        }
        Drawable drawable2 = this.T;
        if (drawable2 instanceof ia9) {
            return (ia9) drawable2;
        }
        Drawable drawable3 = this.b0;
        if (drawable3 instanceof ia9) {
            return (ia9) drawable3;
        }
        Drawable drawable4 = this.n0;
        if (drawable4 instanceof ia9) {
            return (ia9) drawable4;
        }
        return null;
    }

    public final void y0(Drawable drawable) {
        if (drawable != null) {
            int[] z = z();
            if (!(drawable instanceof hl2)) {
                if (!(drawable instanceof BitmapDrawable) && !(drawable instanceof zc0)) {
                    R(drawable, null);
                    return;
                }
                if (drawable instanceof zc0) {
                    ((zc0) drawable).r = z[0];
                    return;
                }
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable instanceof ia9) {
                    return;
                }
                if (bitmapDrawable instanceof fn) {
                    ((fn) drawable).B(z);
                    return;
                } else {
                    if (bitmapDrawable.getBitmap() == null || bitmapDrawable.getBitmap().isRecycled()) {
                        return;
                    }
                    Bitmap bitmap = bitmapDrawable.getBitmap();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    R(drawable, new BitmapShader(bitmap, tileMode, tileMode));
                    return;
                }
            }
            hl2 hl2Var = (hl2) drawable;
            float f = z[0];
            float f2 = z[1];
            float f3 = z[2];
            float f4 = z[3];
            float[] fArr = hl2Var.f;
            float max = Math.max(0.0f, f);
            fArr[1] = max;
            fArr[0] = max;
            float max2 = Math.max(0.0f, f2);
            fArr[3] = max2;
            fArr[2] = max2;
            float max3 = Math.max(0.0f, f3);
            fArr[5] = max3;
            fArr[4] = max3;
            float max4 = Math.max(0.0f, f4);
            fArr[7] = max4;
            fArr[6] = max4;
            hl2Var.e = f > 0.0f || f2 > 0.0f || f3 > 0.0f || f4 > 0.0f;
            hl2Var.a();
        }
    }

    public final int[] z() {
        if (this.W0) {
            return this.X0;
        }
        return null;
    }
}
