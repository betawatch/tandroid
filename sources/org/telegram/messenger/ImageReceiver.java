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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class ImageReceiver implements f38, zn {
    public static final PorterDuffColorFilter N1;
    public static final PorterDuffColorFilter O1;
    public static final float[] P1;
    public boolean A0;
    public boolean A1;
    public boolean B1;
    public boolean D0;
    public boolean D1;
    public boolean E0;
    public boolean F0;
    public int F1;
    public Drawable G0;
    public qra G1;
    public int H;
    public String H0;
    public pf2 H1;
    public d06 I;
    public BitmapShader I0;
    public float I1;
    public Object J;
    public boolean J0;
    public int J1;
    public Bitmap K;
    public boolean K0;
    public BitmapShader L;
    public TLRPC.Document L0;
    public yc9 L1;
    public ComposeShader M;
    public boolean M0;
    public boolean M1;
    public Bitmap N;
    public boolean N0;
    public BitmapShader O;
    public float O0;
    public Canvas P;
    public float P0;
    public Paint Q;
    public float Q0;
    public xz5 R;
    public float R0;
    public xz5 S;
    public float S0;
    public String T;
    public String U;
    public int V;
    public boolean V0;
    public Drawable W;
    public boolean W0;
    public BitmapShader X;
    public boolean X0;
    public int Y;
    public boolean Y0;
    public int Z;
    public List a;
    public xz5 a0;
    public boolean b;
    public String b0;
    public ArrayList c;
    public String c0;
    public Integer c1;
    public int d0;
    public View e;
    public Drawable e0;
    public int f;
    public BitmapShader f0;
    public BitmapShader g0;
    public Object h;
    public int h0;
    public int i0;
    public int i1;
    public xz5 j0;
    public boolean j1;
    public String k0;
    public b06 k1;
    public String l0;
    public float l1;
    public int m0;
    public boolean n;
    public Drawable n0;
    public BitmapShader o0;
    public boolean o1;
    public boolean p1;
    public Drawable q0;
    public boolean r;
    public String r0;
    public ColorFilter r1;
    public long s;
    public boolean s0;
    public boolean s1;
    public int t0;
    public long t1;
    public long u0;
    public long u1;
    public int v0;
    public float w1;
    public int x;
    public int x1;
    public boolean y;
    public String y1;
    public boolean z0;
    public byte w = 1;
    public boolean p0 = true;
    public boolean w0 = true;
    public boolean x0 = true;
    public boolean y0 = true;
    public byte B0 = 1;
    public int C0 = -1;
    public final RectF T0 = new RectF();
    public boolean U0 = true;
    public boolean Z0 = true;
    public final int[] a1 = new int[4];
    public boolean b1 = true;
    public final RectF e1 = new RectF();
    public final Matrix f1 = new Matrix();
    private final Path g1 = new Path();
    public float h1 = 1.0f;
    public float m1 = 1.0f;
    public byte n1 = 1;
    public float q1 = 0.05f;
    public short v1 = 150;
    public final ArrayList z1 = new ArrayList();
    public boolean C1 = false;
    public boolean E1 = true;
    public final g75 K1 = new g75((Object) this, (byte) 15);
    public final Paint d1 = new Paint(3);
    public int d = hwc.w0;

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        N1 = new PorterDuffColorFilter(-2236963, mode);
        O1 = new PorterDuffColorFilter(-4473925, mode);
        P1 = new float[8];
    }

    public ImageReceiver(View view) {
        this.e = view;
    }

    public final boolean A() {
        return (this.W == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : true;
    }

    public final boolean B() {
        return (this.W == null && this.n0 == null) ? false : true;
    }

    public final boolean C() {
        return (this.W == null && this.n0 == null && this.e0 == null && this.q0 == null && this.U == null && this.l0 == null) ? false : true;
    }

    public final boolean D() {
        return (this.W == null && this.n0 == null && !(this.q0 instanceof dzc)) ? false : true;
    }

    public final boolean E() {
        ho l = l();
        return l != null && l.f0;
    }

    public final boolean F() {
        return (!this.E0 || this.G0 == null || this.F0) ? false : true;
    }

    public final boolean G(float f, float f2) {
        float f3 = this.O0;
        if (f < f3 || f > f3 + this.Q0) {
            return false;
        }
        float f4 = this.P0;
        return f2 >= f4 && f2 <= f4 + this.R0;
    }

    public final boolean H() {
        if (!this.A1) {
            this.A1 = true;
            this.H = j38.e().p & (~this.x);
            boolean z = this.y;
            int i = j38.l1;
            if (!z) {
                qra qraVar = this.G1;
                if (qraVar != null) {
                    qraVar.a();
                    this.G1 = null;
                }
                qra qraVar2 = (qra) new kx0(j38.e(), this).b;
                qraVar2.b(j38.v4);
                qraVar2.b(i);
                qraVar2.b(j38.m1);
                this.G1 = qraVar2;
            }
            if (N()) {
                return true;
            }
            vj9 x = x();
            if (x != null) {
                x.K0.add(this);
                x.I = this.w0;
                if (this.y0 && (!x.v() || this.H == 0)) {
                    x.start();
                }
            }
            ho l = l();
            if (l != null) {
                l.e(this);
                if (this.x0 && this.H == 0) {
                    l.j();
                    invalidate();
                }
            }
            rn k = k();
            if (k != null) {
                k.a(this);
            }
            if (j38.e().g()) {
                didReceivedNotification(i, this.d, 512);
            }
            Object obj = this.q0;
            if (obj instanceof q00) {
                ((q00) obj).c(this);
            }
            if (this.c != null) {
                for (int i2 = 0; i2 < this.c.size(); i2++) {
                    ((a06) this.c.get(i2)).a(this);
                }
            }
        }
        return false;
    }

    public final void I(Drawable drawable) {
        if (drawable == this.n0 && this.l0 != null) {
            wz5.z().N(this.l0);
            this.l0 = null;
        } else if (drawable == this.W && this.U != null) {
            wz5.z().N(this.U);
            this.U = null;
        } else if (drawable == this.e0 && this.c0 != null) {
            wz5.z().N(this.c0);
            this.c0 = null;
        }
        X(this.j0, this.k0, this.S, this.T, this.a0, this.b0, this.e0, this.u0, this.r0, this.h, this.v0);
    }

    public final void J() {
        qra qraVar;
        if (this.A1) {
            this.A1 = false;
            xz5 xz5Var = this.S;
            if (xz5Var != null || this.j0 != null || this.a0 != null || this.q0 != null) {
                d06 d06Var = this.I;
                if (d06Var == null) {
                    d06Var = new d06();
                    this.I = d06Var;
                }
                d06Var.e = this.j0;
                d06Var.f = this.k0;
                d06Var.a = xz5Var;
                d06Var.b = this.T;
                d06Var.c = this.a0;
                d06Var.d = this.b0;
                d06Var.g = this.q0;
                d06Var.h = this.u0;
                d06Var.k = this.r0;
                d06Var.i = this.v0;
                d06Var.j = this.h;
            }
            if (!this.y && (qraVar = this.G1) != null) {
                qraVar.a();
                this.G1 = null;
            }
            Object obj = this.q0;
            if (obj instanceof q00) {
                ((q00) obj).b(this);
            }
            if (this.q0 != null) {
                t0(null);
                this.g0 = null;
            }
            f();
            this.d1.setShader(null);
            if (this.i1 == 0) {
                this.w1 = 0.0f;
            }
            rn k = k();
            if (k != null) {
                k.n(this);
            }
            ho l = l();
            if (l != null) {
                l.v(this);
            }
            vj9 x = x();
            if (x != null) {
                x.B(this);
            }
            if (this.c != null) {
                for (int i = 0; i < this.c.size(); i++) {
                    ArrayList arrayList = ((qwb) ((a06) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((mwb) arrayList.get(i2)).b(false);
                        }
                    }
                }
            }
        }
    }

    public final void K(int i, String str) {
        String str2;
        Drawable drawable;
        String str3;
        if (i == 3) {
            str2 = this.l0;
            drawable = this.n0;
        } else if (i == 2) {
            str2 = this.H0;
            drawable = this.G0;
        } else if (i == 1) {
            str2 = this.c0;
            drawable = this.e0;
        } else {
            str2 = this.U;
            drawable = this.W;
        }
        if (str2 != null && ((str2.startsWith("-") || str2.startsWith("strippedmessage-")) && (str3 = (String) wz5.z().t.get(str2)) != null)) {
            str2 = str3;
        }
        if (drawable instanceof vj9) {
            ((vj9) drawable).B(this);
        }
        if (drawable instanceof ho) {
            ((ho) drawable).v(this);
        }
        if (drawable instanceof rn) {
            ((rn) drawable).n(this);
        }
        if (str2 != null && ((str == null || !str.equals(str2)) && drawable != null)) {
            if (drawable instanceof vj9) {
                vj9 vj9Var = (vj9) drawable;
                boolean l = wz5.z().l(str2);
                if (!wz5.z().F(str2, true) && l) {
                    vj9Var.y(false);
                }
            } else if (drawable instanceof ho) {
                ho hoVar = (ho) drawable;
                if (hoVar.r0) {
                    boolean l2 = wz5.z().l(str2);
                    if (wz5.z().F(str2, true)) {
                        if (l2) {
                            hoVar.stop();
                        }
                    } else if (l2) {
                        hoVar.u();
                    }
                } else if (hoVar.v0.isEmpty()) {
                    hoVar.u();
                }
            } else if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                boolean l3 = wz5.z().l(str2);
                if (!wz5.z().F(str2, false) && l3) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bitmap);
                    cn.B2(arrayList);
                }
            }
        }
        if (i == 3) {
            this.l0 = null;
            this.n0 = null;
            this.o0 = null;
        } else if (i == 2) {
            this.H0 = null;
            this.G0 = null;
            this.I0 = null;
        } else if (i == 1) {
            this.e0 = null;
            this.c0 = null;
            this.f0 = null;
        } else {
            this.W = null;
            this.U = null;
            this.X = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L(int i) {
        this.B0 = i;
        vj9 x = x();
        if (x != null) {
            x.G(i);
        }
    }

    public final void M(int i) {
        this.C0 = i;
        if (x() != null) {
            x().P = i;
            return;
        }
        this.F1 = i;
        if (l() != null) {
            l().A0 = 0;
        }
    }

    public final boolean N() {
        d06 d06Var = this.I;
        if (d06Var == null) {
            return false;
        }
        if (d06Var.a == null && d06Var.c == null && d06Var.e == null && d06Var.g == null) {
            return false;
        }
        this.I = null;
        Drawable drawable = d06Var.g;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (!(bitmapDrawable instanceof vj9) && !(bitmapDrawable instanceof ho) && bitmapDrawable.getBitmap() != null && bitmapDrawable.getBitmap().isRecycled()) {
                d06Var.g = null;
            }
        }
        X(d06Var.e, d06Var.f, d06Var.a, d06Var.b, d06Var.c, d06Var.d, d06Var.g, d06Var.h, d06Var.k, d06Var.j, d06Var.i);
        d06Var.a = null;
        d06Var.c = null;
        d06Var.e = null;
        d06Var.g = null;
        this.I = d06Var;
        vj9 x = x();
        if (x == null) {
            return true;
        }
        x.I = this.w0;
        if (!this.y0) {
            return true;
        }
        if (x.v() && this.H != 0) {
            return true;
        }
        x.start();
        return true;
    }

    public final void O(Object obj) {
        this.J = obj;
        invalidate();
    }

    public final void P(Drawable drawable, BitmapShader bitmapShader) {
        if (drawable == this.e0) {
            this.f0 = bitmapShader;
            return;
        }
        if (drawable == this.q0) {
            this.g0 = bitmapShader;
            return;
        }
        if (drawable == this.n0) {
            this.o0 = bitmapShader;
            return;
        }
        if (drawable == this.W) {
            this.X = bitmapShader;
            if (this.L == null || !(drawable instanceof BitmapDrawable)) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                this.M = new ComposeShader(this.L, this.X, PorterDuff.Mode.DST_IN);
                return;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            int width = bitmapDrawable.getBitmap().getWidth();
            int height = bitmapDrawable.getBitmap().getHeight();
            Bitmap bitmap = this.N;
            if (bitmap != null && bitmap.getWidth() == width && this.N.getHeight() == height) {
                return;
            }
            Bitmap bitmap2 = this.N;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.N = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            this.P = new Canvas(this.N);
            Bitmap bitmap3 = this.N;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.O = new BitmapShader(bitmap3, tileMode, tileMode);
            if (this.Q == null) {
                Paint paint = new Paint();
                this.Q = paint;
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
        }
    }

    public final void Q(boolean z) {
        if (this.M1 != z) {
            this.M1 = z;
            this.y0 = !z;
            vj9 x = x();
            if (x != null) {
                if (z) {
                    x.stop();
                } else {
                    if (x.m0) {
                        return;
                    }
                    x.start();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(int i) {
        if (this.w != i) {
            this.w = i;
            if (this.A1 && C()) {
                wz5 z = wz5.z();
                z.s.b(new jk4((Object) z, (Object) this, (int) this.w, (byte) 3));
            }
        }
    }

    public final void S(TLObject tLObject, le0 le0Var) {
        T(tLObject, le0Var, null);
    }

    public final void T(TLObject tLObject, Drawable drawable, Object obj) {
        U(tLObject, drawable, obj, false, 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U(TLObject tLObject, Drawable drawable, Object obj, boolean z, int i, boolean z2) {
        xz5 xz5Var;
        BitmapDrawable bitmapDrawable;
        boolean z3;
        boolean z4;
        TLRPC.ChatPhoto chatPhoto;
        xz5 m;
        String str;
        BitmapDrawable bitmapDrawable2;
        TLRPC.VideoSize videoSize;
        TLRPC.UserFull b2;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.UserFull b22;
        Object obj2 = obj == null ? tLObject : obj;
        this.p0 = true;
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
        xz5 xz5Var2 = null;
        videoSize2 = null;
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            z3 = user.premium;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            if (userProfilePhoto != null) {
                bitmapDrawable2 = userProfilePhoto.strippedBitmap;
                z4 = userProfilePhoto.stripped_thumb != null;
                if (i == 3 && (b22 = pq7.v1(this.d).b2(user.id)) != null) {
                    TLRPC.Photo photo = user.photo.personal ? b22.personal_photo : b22.profile_photo;
                    if (photo != null) {
                        videoSize = ok4.U(photo);
                        if (videoSize == null && z) {
                            pq7.v1(this.d);
                            if (pq7.I2(user) && user.photo.has_video && ol6.e(1024)) {
                                b2 = pq7.v1(this.d).b2(user.id);
                                if (b2 != null) {
                                    pq7.v1(this.d).j3(user, this.t0, false, null);
                                } else {
                                    TLRPC.Photo photo2 = user.photo.personal ? b2.personal_photo : b2.profile_photo;
                                    if (photo2 != null && (videoSize = ok4.U(photo2)) == null && (arrayList = photo2.video_sizes) != null && !arrayList.isEmpty()) {
                                        TLRPC.VideoSize z5 = ok4.z(100, arrayList);
                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                            TLRPC.VideoSize videoSize3 = arrayList.get(i2);
                                            if ("p".equals(videoSize3.type)) {
                                                z5 = videoSize3;
                                            }
                                            if ((videoSize3 instanceof TLRPC.TL_videoSizeEmojiMarkup) || (videoSize3 instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                                                videoSize = videoSize3;
                                            }
                                        }
                                        xz5Var2 = xz5.j(z5, photo2);
                                    }
                                }
                            }
                        }
                    }
                }
                videoSize = null;
                if (videoSize == null) {
                    pq7.v1(this.d);
                    if (pq7.I2(user)) {
                        b2 = pq7.v1(this.d).b2(user.id);
                        if (b2 != null) {
                        }
                    }
                }
            } else {
                bitmapDrawable2 = null;
                videoSize = null;
                z4 = false;
            }
            xz5Var = xz5Var2;
            bitmapDrawable = bitmapDrawable2;
            videoSize2 = videoSize;
        } else if (!(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null) {
            xz5Var = null;
            bitmapDrawable = null;
            z3 = false;
            z4 = false;
        } else {
            bitmapDrawable = chatPhoto.strippedBitmap;
            z4 = chatPhoto.stripped_thumb != null;
            xz5Var = null;
            z3 = false;
        }
        if (videoSize2 != null && i != 0) {
            f0(new dzc(videoSize2, z3, i));
            return;
        }
        int i3 = this.d;
        if (z2) {
            m = xz5.m(i3, 0, tLObject);
            str = "100_100";
        } else {
            m = xz5.m(i3, 1, tLObject);
            str = "50_50";
        }
        String str2 = str;
        xz5 xz5Var3 = m;
        if (xz5Var != null) {
            X(xz5Var, "avatar", xz5Var3, str2, null, null, bitmapDrawable, 0L, null, obj2, 0);
            this.F1 = 3;
            return;
        }
        Object obj3 = obj2;
        BitmapDrawable bitmapDrawable3 = bitmapDrawable;
        if (bitmapDrawable3 != null) {
            c0(xz5Var3, str2, bitmapDrawable3, null, obj3, 0);
        } else if (z4) {
            Z(xz5Var3, str2, xz5.m(this.d, 2, tLObject), "50_50_b", drawable, obj3, 0);
        } else {
            c0(xz5Var3, str2, drawable, null, obj3, 0);
        }
    }

    public final void V(Bitmap bitmap) {
        if (bitmap != null) {
            if (this.L == null || this.K != bitmap) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.L = new BitmapShader(bitmap, tileMode, tileMode);
                x0(this.W);
            }
            this.b1 = true;
        } else {
            this.L = null;
            this.M = null;
            this.O = null;
            this.P = null;
            Bitmap bitmap2 = this.N;
            if (bitmap2 != null) {
                bitmap2.recycle();
                this.N = null;
            }
        }
        this.K = bitmap;
    }

    public final void W(int i, long j, xz5 xz5Var, xz5 xz5Var2, Object obj, String str, String str2, String str3) {
        Y(xz5Var, str, xz5Var2, str2, null, j, str3, obj, i);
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
    public final void X(xz5 xz5Var, String str, xz5 xz5Var2, String str2, xz5 xz5Var3, String str3, Drawable drawable, long j, String str4, Object obj, int i) {
        Paint paint;
        String str5;
        Paint paint2;
        String q;
        String str6;
        xz5 xz5Var4;
        String q2;
        boolean z;
        Bitmap bitmap;
        b06 b06Var;
        boolean z2;
        b06 b06Var2;
        String str7;
        d06 d06Var;
        xz5 xz5Var5;
        xz5 xz5Var6;
        xz5 xz5Var7;
        xz5 xz5Var8 = xz5Var;
        xz5 xz5Var9 = xz5Var2;
        if (this.C1 && !this.A1) {
            d06 d06Var2 = this.I;
            if (d06Var2 == null) {
                d06Var2 = new d06();
                this.I = d06Var2;
            }
            d06Var2.e = xz5Var8;
            d06Var2.f = str;
            d06Var2.a = xz5Var9;
            d06Var2.b = str2;
            d06Var2.c = xz5Var3;
            d06Var2.d = str3;
            d06Var2.g = drawable;
            d06Var2.h = j;
            d06Var2.k = str4;
            d06Var2.i = i;
            d06Var2.j = obj;
            return;
        }
        if (this.s0) {
            return;
        }
        if (this.E0 && (d06Var = this.I) != null && (((xz5Var5 = d06Var.a) != null && (xz5Var5.v != null || xz5Var5.g != null)) || (((xz5Var6 = d06Var.c) != null && (xz5Var6.v != null || xz5Var6.g != null)) || ((xz5Var7 = d06Var.e) != null && (xz5Var7.v != null || xz5Var7.g != null))))) {
            N();
        }
        d06 d06Var3 = this.I;
        if (d06Var3 != null) {
            d06Var3.a = null;
            d06Var3.c = null;
            d06Var3.e = null;
            d06Var3.g = null;
        }
        Paint paint3 = this.d1;
        if (xz5Var9 == null && xz5Var3 == null && xz5Var8 == null) {
            for (int i2 = 0; i2 < 4; i2++) {
                K(i2, null);
            }
            this.S = null;
            this.T = null;
            this.U = null;
            this.j0 = null;
            this.k0 = null;
            this.l0 = null;
            this.a0 = null;
            this.b0 = null;
            this.c0 = null;
            this.n0 = null;
            this.o0 = null;
            this.W = null;
            this.X = null;
            this.M = null;
            this.f0 = null;
            this.I0 = null;
            this.O = null;
            this.P = null;
            Bitmap bitmap2 = this.N;
            if (bitmap2 != null) {
                bitmap2.recycle();
                this.N = null;
            }
            this.r0 = str4;
            this.h = null;
            this.v0 = 0;
            paint3.setShader(null);
            t0(drawable);
            this.l1 = 1.0f;
            this.m1 = 1.0f;
            this.u0 = 0L;
            x0(this.q0);
            wz5.z().d(this, true);
            invalidate();
            b06 b06Var3 = this.k1;
            if (b06Var3 != null) {
                Drawable drawable2 = this.W;
                b06Var3.s(this, (drawable2 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : true, drawable2 == null && this.n0 == null, false);
                return;
            }
            return;
        }
        String q3 = xz5Var9 != null ? xz5Var9.q(obj, null, false) : null;
        if (q3 == null && xz5Var9 != null) {
            xz5Var9 = null;
        }
        this.F1 = Math.max(this.C0, 0);
        this.M0 = false;
        if (q3 == null && this.J0 && ((obj instanceof fi7) || this.L0 != null)) {
            TLRPC.Document document = this.L0;
            if (document == null) {
                document = ((fi7) obj).I0();
            }
            if (document != null && document.dc_id != 0) {
                paint = paint3;
                if (document.id != 0) {
                    q3 = "q_" + document.dc_id + "_" + document.id;
                    this.M0 = true;
                }
                str5 = q3;
                if (str5 != null && str2 != null) {
                    str5 = yz6.m(str5, "@", str2);
                }
                if (this.y1 == null) {
                    paint2 = paint;
                    str5 = y50.k(new StringBuilder(), this.y1, str5);
                } else {
                    paint2 = paint;
                }
                q = xz5Var8 == null ? xz5Var8.q(obj, null, false) : null;
                if (q == null && xz5Var8 != null) {
                    xz5Var8 = null;
                }
                if (q != null && str != null) {
                    q = yz6.m(q, "@", str);
                }
                if (this.y1 != null) {
                    q = y50.k(new StringBuilder(), this.y1, q);
                }
                if ((q == null && (str7 = this.U) != null && str7.equals(str5)) || ((str6 = this.l0) != null && str6.equals(q))) {
                    b06Var2 = this.k1;
                    if (b06Var2 != null) {
                        Drawable drawable3 = this.W;
                        b06Var2.s(this, (drawable3 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : true, drawable3 == null && this.n0 == null, false);
                    }
                    if (!this.n) {
                        return;
                    }
                }
                xz5Var4 = this.R;
                if (xz5Var4 == null) {
                    xz5Var4 = xz5Var8 != null ? xz5Var8 : xz5Var9;
                }
                if (xz5Var4 == null) {
                    xz5Var4 = xz5Var3;
                }
                q2 = xz5Var3 != null ? xz5Var3.q(obj, xz5Var4, false) : null;
                if (q2 != null && str3 != null) {
                    q2 = yz6.m(q2, "@", str3);
                }
                if (this.E0) {
                    Object obj2 = this.h;
                    if (obj2 instanceof fi7) {
                        fi7 fi7Var = (fi7) obj2;
                        if (fi7Var.f2 != null && (fi7.q1(fi7Var) instanceof TLRPC.TL_messageMediaGeoLive)) {
                            fi7 fi7Var2 = (fi7) this.h;
                            fi7Var2.g2 = fi7Var2.f2;
                        }
                    }
                    Drawable drawable4 = this.n0;
                    if (drawable4 != null) {
                        if (drawable4 instanceof ho) {
                            ((ho) drawable4).stop();
                            ((ho) this.n0).v(this);
                        }
                        K(1, q2);
                        K(2, null);
                        K(0, q);
                        this.G0 = this.n0;
                        this.I0 = this.o0;
                        this.H0 = this.U;
                        this.F0 = false;
                        this.n0 = null;
                        this.l0 = null;
                    } else if (this.W != null) {
                        K(1, q2);
                        K(2, null);
                        K(3, q);
                        this.I0 = this.X;
                        this.G0 = this.W;
                        this.H0 = this.U;
                        this.F0 = false;
                        this.W = null;
                        this.U = null;
                    } else if (this.e0 != null) {
                        K(0, str5);
                        K(2, null);
                        K(3, q);
                        this.I0 = this.f0;
                        this.G0 = this.e0;
                        this.H0 = this.c0;
                        this.F0 = false;
                        this.e0 = null;
                        this.c0 = null;
                    } else if (this.q0 != null) {
                        K(0, str5);
                        K(1, q2);
                        K(2, null);
                        K(3, q);
                        this.I0 = this.g0;
                        this.G0 = this.q0;
                        this.F0 = false;
                        this.H0 = null;
                        this.e0 = null;
                        this.c0 = null;
                    } else {
                        K(0, str5);
                        z = true;
                        K(1, q2);
                        K(2, null);
                        K(3, q);
                        this.I0 = null;
                    }
                    z = true;
                } else {
                    z = true;
                    K(0, str5);
                    K(1, q2);
                    K(2, null);
                    K(3, q);
                    this.I0 = null;
                }
                this.S = xz5Var9;
                this.T = str2;
                this.U = str5;
                this.j0 = xz5Var8;
                this.k0 = str;
                this.l0 = q;
                this.a0 = xz5Var3;
                this.b0 = str3;
                this.c0 = q2;
                this.h = obj;
                this.r0 = str4;
                this.u0 = j;
                this.v0 = i;
                t0(drawable);
                this.X = null;
                this.M = null;
                this.f0 = null;
                this.g0 = null;
                this.o0 = null;
                this.O = null;
                this.P = null;
                paint2.setShader(null);
                bitmap = this.N;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.N = null;
                }
                this.l1 = 1.0f;
                this.m1 = 1.0f;
                x0(this.q0);
                b06Var = this.k1;
                if (b06Var != null) {
                    Drawable drawable5 = this.W;
                    z2 = false;
                    b06Var.s(this, (drawable5 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : z, (drawable5 == null && this.n0 == null) ? z : false, false);
                } else {
                    z2 = false;
                }
                wz5.z().J(this, this.a);
                invalidate();
                this.s1 = ((obj instanceof fi7) || !((fi7) obj).s4()) ? z2 : z;
            }
        }
        paint = paint3;
        str5 = q3;
        if (str5 != null) {
            str5 = yz6.m(str5, "@", str2);
        }
        if (this.y1 == null) {
        }
        if (xz5Var8 == null) {
        }
        if (q == null) {
            xz5Var8 = null;
        }
        if (q != null) {
            q = yz6.m(q, "@", str);
        }
        if (this.y1 != null) {
        }
        if (q == null) {
            b06Var2 = this.k1;
            if (b06Var2 != null) {
            }
            if (!this.n) {
            }
            xz5Var4 = this.R;
            if (xz5Var4 == null) {
            }
            if (xz5Var4 == null) {
            }
            if (xz5Var3 != null) {
            }
            if (q2 != null) {
                q2 = yz6.m(q2, "@", str3);
            }
            if (this.E0) {
            }
            this.S = xz5Var9;
            this.T = str2;
            this.U = str5;
            this.j0 = xz5Var8;
            this.k0 = str;
            this.l0 = q;
            this.a0 = xz5Var3;
            this.b0 = str3;
            this.c0 = q2;
            this.h = obj;
            this.r0 = str4;
            this.u0 = j;
            this.v0 = i;
            t0(drawable);
            this.X = null;
            this.M = null;
            this.f0 = null;
            this.g0 = null;
            this.o0 = null;
            this.O = null;
            this.P = null;
            paint2.setShader(null);
            bitmap = this.N;
            if (bitmap != null) {
            }
            this.l1 = 1.0f;
            this.m1 = 1.0f;
            x0(this.q0);
            b06Var = this.k1;
            if (b06Var != null) {
            }
            wz5.z().J(this, this.a);
            invalidate();
            this.s1 = ((obj instanceof fi7) || !((fi7) obj).s4()) ? z2 : z;
        }
        b06Var2 = this.k1;
        if (b06Var2 != null) {
        }
        if (!this.n) {
        }
        xz5Var4 = this.R;
        if (xz5Var4 == null) {
        }
        if (xz5Var4 == null) {
        }
        if (xz5Var3 != null) {
        }
        if (q2 != null) {
        }
        if (this.E0) {
        }
        this.S = xz5Var9;
        this.T = str2;
        this.U = str5;
        this.j0 = xz5Var8;
        this.k0 = str;
        this.l0 = q;
        this.a0 = xz5Var3;
        this.b0 = str3;
        this.c0 = q2;
        this.h = obj;
        this.r0 = str4;
        this.u0 = j;
        this.v0 = i;
        t0(drawable);
        this.X = null;
        this.M = null;
        this.f0 = null;
        this.g0 = null;
        this.o0 = null;
        this.O = null;
        this.P = null;
        paint2.setShader(null);
        bitmap = this.N;
        if (bitmap != null) {
        }
        this.l1 = 1.0f;
        this.m1 = 1.0f;
        x0(this.q0);
        b06Var = this.k1;
        if (b06Var != null) {
        }
        wz5.z().J(this, this.a);
        invalidate();
        this.s1 = ((obj instanceof fi7) || !((fi7) obj).s4()) ? z2 : z;
    }

    public final void Y(xz5 xz5Var, String str, xz5 xz5Var2, String str2, Drawable drawable, long j, String str3, Object obj, int i) {
        X(null, null, xz5Var, str, xz5Var2, str2, drawable, j, str3, obj, i);
    }

    public final void Z(xz5 xz5Var, String str, xz5 xz5Var2, String str2, Drawable drawable, Object obj, int i) {
        X(null, null, xz5Var, str, xz5Var2, str2, drawable, 0L, null, obj, i);
    }

    public final void a(qwb qwbVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c = arrayList;
        }
        arrayList.add(qwbVar);
        if (this.A1) {
            qwbVar.a(this);
        }
    }

    public final void a0(xz5 xz5Var, String str, xz5 xz5Var2, String str2, String str3, Object obj, int i) {
        Y(xz5Var, str, xz5Var2, str2, null, 0L, str3, obj, i);
    }

    public final void b() {
        wz5 z = wz5.z();
        z.s.b(new jk4((Object) z, (Object) this, (int) this.w, (byte) 3));
    }

    public final void b0(xz5 xz5Var, String str, Drawable drawable, long j, String str2, Object obj, int i) {
        Y(xz5Var, str, null, null, drawable, j, str2, obj, i);
    }

    public final void c() {
        this.r = false;
        wz5.z().d(this, true);
        this.n = true;
    }

    public final void c0(xz5 xz5Var, String str, Drawable drawable, String str2, Object obj, int i) {
        Y(xz5Var, str, null, null, drawable, 0L, str2, obj, i);
    }

    public final void d(boolean z) {
        if (this.o1) {
            return;
        }
        float f = this.l1;
        if (f != 1.0f) {
            if (!z) {
                float f2 = (16.0f / this.v1) + f;
                this.l1 = f2;
                if (f2 > 1.0f) {
                    this.l1 = 1.0f;
                    this.m1 = 1.0f;
                    if (this.G0 != null) {
                        K(2, null);
                        this.I0 = null;
                    }
                }
            }
            invalidate();
        }
    }

    public final void d0(String str, String str2, Drawable drawable, String str3, long j) {
        Y(xz5.g(str), str2, null, null, drawable, j, str3, null, 1);
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == j38.v4) {
            String str = (String) objArr[0];
            String str2 = this.l0;
            if (str2 != null && str2.equals(str)) {
                this.l0 = (String) objArr[1];
                xz5 xz5Var = (xz5) objArr[2];
                this.j0 = xz5Var;
                d06 d06Var = this.I;
                if (d06Var != null) {
                    d06Var.e = xz5Var;
                }
            }
            String str3 = this.U;
            if (str3 != null && str3.equals(str)) {
                this.U = (String) objArr[1];
                xz5 xz5Var2 = (xz5) objArr[2];
                this.S = xz5Var2;
                d06 d06Var2 = this.I;
                if (d06Var2 != null) {
                    d06Var2.a = xz5Var2;
                }
            }
            String str4 = this.c0;
            if (str4 == null || !str4.equals(str)) {
                return;
            }
            this.c0 = (String) objArr[1];
            xz5 xz5Var3 = (xz5) objArr[2];
            this.a0 = xz5Var3;
            d06 d06Var3 = this.I;
            if (d06Var3 != null) {
                d06Var3.c = xz5Var3;
                return;
            }
            return;
        }
        if (i == j38.l1) {
            Integer num = (Integer) objArr[0];
            if (this.x < num.intValue()) {
                int intValue = this.H | num.intValue();
                this.H = intValue;
                if (intValue != 0) {
                    vj9 x = x();
                    if (x != null && x.v()) {
                        x.stop();
                    }
                    ho l = l();
                    if (l != null) {
                        l.stop();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == j38.m1) {
            Integer num2 = (Integer) objArr[0];
            if (this.x >= num2.intValue() || (i3 = this.H) == 0) {
                return;
            }
            int i4 = i3 & (~num2.intValue());
            this.H = i4;
            if (i4 == 0) {
                vj9 x2 = x();
                if (x2 != null) {
                    x2.I = this.w0;
                }
                if (this.y0 && x2 != null && x2.v()) {
                    x2.start();
                }
                ho l2 = l();
                if (!this.x0 || l2 == null) {
                    return;
                }
                l2.j();
                invalidate();
            }
        }
    }

    public final void e() {
        if (this.c != null) {
            if (this.A1) {
                for (int i = 0; i < this.c.size(); i++) {
                    ArrayList arrayList = ((qwb) ((a06) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((mwb) arrayList.get(i2)).b(false);
                        }
                    }
                }
            }
            this.c.clear();
        }
    }

    public final void e0(Bitmap bitmap) {
        f0(bitmap != null ? new BitmapDrawable((Resources) null, bitmap) : null);
    }

    public final void f() {
        for (int i = 0; i < 4; i++) {
            K(i, null);
        }
        wz5.z().d(this, true);
    }

    public final void f0(Drawable drawable) {
        boolean z = true;
        wz5.z().d(this, true);
        if (!this.E0) {
            for (int i = 0; i < 4; i++) {
                K(i, null);
            }
        } else if (this.W != null) {
            K(1, null);
            K(2, null);
            K(3, null);
            this.I0 = this.X;
            this.G0 = this.W;
            this.H0 = this.U;
            this.F0 = true;
        } else if (this.e0 != null) {
            K(0, null);
            K(2, null);
            K(3, null);
            this.I0 = this.f0;
            this.G0 = this.e0;
            this.H0 = this.c0;
            this.F0 = true;
        } else if (this.q0 != null) {
            K(0, null);
            K(1, null);
            K(2, null);
            K(3, null);
            this.I0 = this.g0;
            this.G0 = this.q0;
            this.F0 = true;
            this.H0 = null;
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                K(i2, null);
            }
            this.I0 = null;
        }
        Drawable drawable2 = this.q0;
        if (drawable2 instanceof un9) {
            ya8 ya8Var = (ya8) ((un9) drawable2);
            ix3.q(ya8Var.r.K1).v(ya8Var);
            ya8Var.n = null;
            ya8Var.r = null;
        }
        if (drawable instanceof rn) {
            rn rnVar = (rn) drawable;
            if (this.A1) {
                rnVar.a(this);
            }
        } else if (drawable instanceof ho) {
            ho hoVar = (ho) drawable;
            View view = this.e;
            if (hoVar.t0 == null) {
                hoVar.t0 = new WeakReference(view);
            }
            if (this.A1) {
                hoVar.e(this);
            }
            boolean z2 = this.z0 || hoVar.r0;
            if (!hoVar.r0) {
                hoVar.x0 = z2;
            }
            if (this.x0 && this.H == 0) {
                hoVar.j();
            }
            boolean z3 = this.A0;
            hoVar.H = z3;
            if (z3) {
                hoVar.x(false);
            }
        } else if (drawable instanceof vj9) {
            vj9 vj9Var = (vj9) drawable;
            if (this.A1) {
                vj9Var.K0.add(this);
            }
            vj9Var.I = this.w0;
            if (this.y0 && (!vj9Var.v() || this.H == 0)) {
                vj9Var.start();
            }
            vj9Var.F(true);
        }
        this.g0 = null;
        this.f0 = null;
        this.d1.setShader(null);
        t0(drawable);
        x0(drawable);
        this.j0 = null;
        this.k0 = null;
        Drawable drawable3 = this.n0;
        if (drawable3 instanceof ho) {
            ((ho) drawable3).v(this);
        }
        this.n0 = null;
        this.l0 = null;
        this.o0 = null;
        this.S = null;
        this.T = null;
        this.W = null;
        this.U = null;
        this.X = null;
        this.M = null;
        this.O = null;
        this.P = null;
        Bitmap bitmap = this.N;
        if (bitmap != null) {
            bitmap.recycle();
            this.N = null;
        }
        this.a0 = null;
        this.b0 = null;
        this.c0 = null;
        this.M0 = false;
        this.r0 = null;
        this.u0 = 0L;
        this.v0 = 0;
        this.l1 = 1.0f;
        this.m1 = 1.0f;
        d06 d06Var = this.I;
        if (d06Var != null) {
            d06Var.a = null;
            d06Var.c = null;
            d06Var.e = null;
            d06Var.g = null;
        }
        b06 b06Var = this.k1;
        if (b06Var != null) {
            b06Var.s(this, (this.e0 == null && this.q0 == null) ? false : true, true, false);
        }
        invalidate();
        if (this.Y0 && this.E0 && this.G0 != null) {
            this.l1 = 0.0f;
            System.currentTimeMillis();
            if (this.e0 == null && this.q0 == null) {
                z = false;
            }
            this.p1 = z;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:197:0x0072, code lost:
    
        if (r3 != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a9 A[Catch: Exception -> 0x02b9, TryCatch #2 {Exception -> 0x02b9, blocks: (B:13:0x0062, B:17:0x006e, B:19:0x0076, B:21:0x007a, B:23:0x0081, B:24:0x0084, B:26:0x0088, B:30:0x0090, B:31:0x00f0, B:33:0x00fc, B:36:0x010f, B:43:0x011f, B:46:0x0125, B:47:0x012a, B:53:0x015b, B:55:0x0279, B:58:0x0280, B:107:0x01a9, B:109:0x01ad, B:112:0x01c0, B:144:0x017b, B:147:0x0181, B:154:0x0195, B:157:0x019b, B:166:0x0273, B:169:0x028c, B:171:0x0290, B:172:0x0295, B:182:0x00a4, B:185:0x00b5, B:187:0x00c2, B:188:0x00cd, B:190:0x00d1, B:193:0x00d7, B:194:0x00df), top: B:12:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(Canvas canvas) {
        boolean z;
        boolean z2;
        int i;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        BitmapShader bitmapShader;
        boolean z3;
        Drawable drawable4;
        Drawable drawable5;
        float f;
        float f2;
        BitmapShader bitmapShader2;
        float f3;
        boolean z4;
        BitmapShader bitmapShader3;
        Drawable drawable6;
        BitmapShader bitmapShader4;
        int i2;
        int i3;
        int[] iArr;
        float f4;
        Drawable drawable7;
        boolean z5;
        boolean z6;
        int[] iArr2;
        float f5;
        BitmapShader bitmapShader5;
        Drawable drawable8;
        Canvas canvas2;
        int i4;
        Drawable drawable9;
        int i5;
        boolean z7;
        float[] fArr;
        BitmapShader bitmapShader6;
        BitmapShader bitmapShader7;
        ImageReceiver imageReceiver = this;
        Canvas canvas3 = canvas;
        if (imageReceiver.K != null && imageReceiver.U != null) {
            canvas3.save();
            float f6 = imageReceiver.O0;
            float f7 = imageReceiver.P0;
            canvas3.clipRect(f6, f7, imageReceiver.Q0 + f6, imageReceiver.R0 + f7);
            canvas3.drawColor(-16777216);
        }
        try {
            ho l = imageReceiver.l();
            vj9 x = imageReceiver.x();
            int[] iArr3 = imageReceiver.a1;
            drawable = imageReceiver.n0;
            BitmapShader bitmapShader8 = imageReceiver.o0;
            drawable2 = imageReceiver.W;
            BitmapShader bitmapShader9 = imageReceiver.X;
            drawable3 = imageReceiver.e0;
            bitmapShader = imageReceiver.f0;
            BitmapShader bitmapShader10 = imageReceiver.g0;
            z3 = imageReceiver.F0;
            drawable4 = imageReceiver.G0;
            drawable5 = imageReceiver.q0;
            f = imageReceiver.l1;
            f2 = imageReceiver.m1;
            bitmapShader2 = imageReceiver.I0;
            f3 = imageReceiver.h1;
            z4 = ((l == null || l.s()) && (x == null || x.q())) ? false : true;
            try {
                int[] iArr4 = !imageReceiver.Z0 ? null : iArr3;
                if (l != null) {
                    l.B(iArr4);
                }
                if (!z4 && !imageReceiver.D0) {
                    imageReceiver.D0 = true;
                    b06 b06Var = imageReceiver.k1;
                    if (b06Var != null) {
                        b06Var.r(imageReceiver);
                    }
                }
                boolean z8 = imageReceiver.W0;
                if (!z8 && !imageReceiver.X0 && drawable != null && !z4) {
                    i2 = imageReceiver.Y;
                    bitmapShader4 = bitmapShader8;
                    bitmapShader3 = bitmapShader10;
                    i3 = imageReceiver.Z;
                    drawable6 = drawable;
                } else if (!z8 && drawable2 != null && (!z4 || drawable != null)) {
                    bitmapShader4 = bitmapShader9;
                    bitmapShader3 = bitmapShader10;
                    z4 = false;
                    i2 = imageReceiver.Y;
                    i3 = imageReceiver.Z;
                    drawable6 = drawable2;
                } else if (drawable4 != null && !z3) {
                    i2 = imageReceiver.Y;
                    bitmapShader3 = bitmapShader10;
                    bitmapShader4 = bitmapShader2;
                    i3 = imageReceiver.Z;
                    drawable6 = drawable4;
                } else if (drawable3 != null) {
                    i2 = imageReceiver.h0;
                    bitmapShader3 = bitmapShader10;
                    bitmapShader4 = bitmapShader;
                    i3 = imageReceiver.i0;
                    drawable6 = drawable3;
                } else if (drawable5 instanceof BitmapDrawable) {
                    if (imageReceiver.p0 && bitmapShader10 == null) {
                        imageReceiver.x0(drawable5);
                        bitmapShader3 = imageReceiver.g0;
                    } else {
                        bitmapShader3 = bitmapShader10;
                    }
                    i2 = imageReceiver.h0;
                    i3 = imageReceiver.i0;
                    bitmapShader4 = bitmapShader3;
                    drawable6 = drawable5;
                } else {
                    bitmapShader3 = bitmapShader10;
                    drawable6 = null;
                    bitmapShader4 = null;
                    i2 = 0;
                    i3 = 0;
                }
                float f8 = imageReceiver.q1;
                if (f8 > 0.0f) {
                    iArr = iArr4;
                    f4 = Math.min((f8 * f) + f, 1.0f);
                } else {
                    iArr = iArr4;
                    f4 = f;
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (drawable6 != null) {
            if (imageReceiver.n1 != 0) {
                if (f2 == 1.0f || (!(drawable6 == drawable2 || drawable6 == drawable) || drawable5 == null)) {
                    z6 = z3;
                    iArr2 = iArr;
                    f5 = f4;
                    bitmapShader5 = bitmapShader;
                    z5 = z4;
                    drawable8 = drawable6;
                } else {
                    if (imageReceiver.p0 && bitmapShader3 == null) {
                        imageReceiver.x0(drawable5);
                        bitmapShader3 = imageReceiver.g0;
                    }
                    iArr2 = iArr;
                    bitmapShader5 = bitmapShader;
                    z5 = z4;
                    drawable8 = drawable6;
                    z6 = z3;
                    f5 = f4;
                    imageReceiver.i(canvas, drawable5, (int) (f3 * 255.0f), bitmapShader3, i2, i3);
                }
                try {
                } catch (Exception e3) {
                    e = e3;
                    imageReceiver = this;
                    canvas3 = canvas;
                    z = true;
                    z2 = false;
                    tk4.g(e, z);
                    if (imageReceiver.K != null) {
                    }
                    if (z2) {
                    }
                    return z2;
                }
                if (!imageReceiver.p1) {
                    canvas2 = canvas;
                    i4 = i3;
                    drawable9 = drawable8;
                    i5 = i2;
                } else if (z5) {
                    Drawable drawable10 = drawable8;
                    imageReceiver.i(canvas, drawable10, (int) (f3 * 255.0f), bitmapShader4, i2, i3);
                    drawable7 = drawable10;
                } else {
                    i4 = i3;
                    Drawable drawable11 = drawable8;
                    i5 = i2;
                    if (f5 != 1.0f) {
                        if (drawable11 == drawable2 || drawable11 == drawable) {
                            if (drawable4 == null) {
                                if (drawable3 != null) {
                                    drawable5 = drawable3;
                                    bitmapShader7 = bitmapShader5;
                                    if (drawable5 != null) {
                                        int h = ((drawable5 instanceof q0c) || (drawable5 instanceof q24)) ? (int) rl4.h(1.0f, f5, f3, 255.0f) : (int) (f3 * f2 * 255.0f);
                                        drawable9 = drawable11;
                                        canvas2 = canvas;
                                        imageReceiver.i(canvas2, drawable5, h, bitmapShader7, imageReceiver.h0, imageReceiver.i0);
                                        if (h != 255 && (drawable5 instanceof q24)) {
                                            drawable5.setAlpha(j38.d4);
                                        }
                                    }
                                } else {
                                    if (drawable5 != null) {
                                        if (imageReceiver.p0 && bitmapShader3 == null) {
                                            imageReceiver.x0(drawable5);
                                            bitmapShader6 = imageReceiver.g0;
                                            bitmapShader7 = bitmapShader6;
                                            if (drawable5 != null) {
                                            }
                                        }
                                        bitmapShader6 = bitmapShader3;
                                        bitmapShader7 = bitmapShader6;
                                        if (drawable5 != null) {
                                        }
                                    }
                                    drawable5 = null;
                                    bitmapShader7 = null;
                                    if (drawable5 != null) {
                                    }
                                }
                            }
                            drawable5 = drawable4;
                            bitmapShader7 = bitmapShader2;
                            if (drawable5 != null) {
                            }
                        } else {
                            if (drawable11 == drawable3 || drawable11 == drawable4) {
                                if (drawable5 != null) {
                                    if (imageReceiver.p0 && bitmapShader3 == null) {
                                        imageReceiver.x0(drawable5);
                                        bitmapShader6 = imageReceiver.g0;
                                        bitmapShader7 = bitmapShader6;
                                        if (drawable5 != null) {
                                        }
                                    }
                                    bitmapShader6 = bitmapShader3;
                                    bitmapShader7 = bitmapShader6;
                                    if (drawable5 != null) {
                                    }
                                }
                            } else if (drawable11 == drawable5 && drawable4 != null) {
                                drawable5 = drawable4;
                                bitmapShader7 = bitmapShader2;
                                if (drawable5 != null) {
                                }
                            }
                            drawable5 = null;
                            bitmapShader7 = null;
                            if (drawable5 != null) {
                            }
                        }
                        if (drawable7 == null && z5) {
                            try {
                                imageReceiver.invalidate();
                            } catch (Exception e4) {
                                e = e4;
                                z = true;
                                tk4.g(e, z);
                                if (imageReceiver.K != null) {
                                }
                                if (z2) {
                                }
                                return z2;
                            }
                        }
                        if (imageReceiver.K != null && imageReceiver.U != null) {
                            canvas3.restore();
                        }
                        if (z2 && imageReceiver.U0 && imageReceiver.c != null) {
                            for (i = 0; i < imageReceiver.c.size(); i++) {
                                qwb qwbVar = (qwb) ((a06) imageReceiver.c.get(i));
                                ArrayList arrayList = qwbVar.a;
                                if (arrayList != null) {
                                    float alpha = imageReceiver.getAlpha();
                                    float q = imageReceiver.q();
                                    float r = imageReceiver.r();
                                    float f9 = imageReceiver.Q0;
                                    qwbVar.d = f9;
                                    float f10 = (16.0f * f9) / 9.0f;
                                    qwbVar.e = f10;
                                    qwbVar.b = q - (f9 / 2.0f);
                                    qwbVar.c = r - (f10 / 2.0f);
                                    canvas3.save();
                                    canvas3.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
                                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                        ((mwb) arrayList.get(i6)).a(canvas3, alpha);
                                    }
                                    canvas3.restore();
                                }
                            }
                        }
                        return z2;
                    }
                    drawable9 = drawable11;
                    canvas2 = canvas;
                }
                if (imageReceiver.q1 <= 0.0f || f5 >= 1.0f || !z6) {
                    z7 = false;
                } else {
                    canvas2.save();
                    imageReceiver.g1.rewind();
                    RectF rectF = cn.P;
                    float f11 = imageReceiver.O0;
                    float f12 = imageReceiver.P0;
                    rectF.set(f11, f12, imageReceiver.Q0 + f11, imageReceiver.R0 + f12);
                    int i7 = 0;
                    while (true) {
                        int length = iArr2.length;
                        fArr = P1;
                        if (i7 >= length) {
                            break;
                        }
                        int i8 = i7 << 1;
                        float f13 = iArr2[i7];
                        fArr[i8] = f13;
                        fArr[i8 + 1] = f13;
                        i7++;
                    }
                    imageReceiver.g1.addRoundRect(cn.P, fArr, Path.Direction.CW);
                    canvas2.clipPath(imageReceiver.g1);
                    float interpolation = ((1.0f - m93.i.getInterpolation(f)) * imageReceiver.q1) + 1.0f;
                    canvas2.scale(interpolation, interpolation, imageReceiver.q(), imageReceiver.r());
                    z7 = true;
                }
                Drawable drawable12 = drawable9;
                imageReceiver.i(canvas2, drawable12, (int) (f3 * f5 * 255.0f), bitmapShader4, i5, i4);
                if (z7) {
                    canvas.restore();
                }
                imageReceiver = this;
                drawable7 = drawable12;
            } else {
                Drawable drawable13 = drawable6;
                z5 = z4;
                imageReceiver = this;
                imageReceiver.i(canvas, drawable13, (int) (f3 * 255.0f), bitmapShader4, i2, i3);
                drawable7 = drawable13;
            }
            imageReceiver.d(z5 && imageReceiver.p1);
            canvas3 = canvas;
        } else {
            drawable7 = drawable6;
            z5 = z4;
            if (drawable5 == null) {
                canvas3 = canvas;
                imageReceiver.d(z5);
                z2 = false;
                if (drawable7 == null) {
                    imageReceiver.invalidate();
                }
                if (imageReceiver.K != null) {
                    canvas3.restore();
                }
                if (z2) {
                    while (i < imageReceiver.c.size()) {
                    }
                }
                return z2;
            }
            if (drawable5 instanceof dzc) {
                ((dzc) drawable5).e = imageReceiver;
            }
            canvas3 = canvas;
            imageReceiver.i(canvas3, drawable5, (int) (f3 * 255.0f), null, imageReceiver.h0, imageReceiver.i0);
            imageReceiver.d(z5);
        }
        z2 = true;
        if (drawable7 == null) {
        }
        if (imageReceiver.K != null) {
        }
        if (z2) {
        }
        return z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00b3, code lost:
    
        if ((r9 instanceof q24) == false) goto L176;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x024c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        ho l;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        boolean z2;
        b06 b06Var;
        boolean z3;
        if (drawable != null && str != null && this.t0 == i2) {
            if (i == 0) {
                if (str.equals(this.U)) {
                    b06 b06Var2 = this.k1;
                    if (b06Var2 != null) {
                        b06Var2.A(i, drawable);
                    }
                    if (drawable instanceof ho) {
                        ho hoVar = (ho) drawable;
                        hoVar.C(this.t1, this.u1);
                        if (hoVar.r0) {
                            wz5.z().D(this.U);
                        }
                        if (this.B1) {
                            z3 = !hoVar.s();
                            this.W = drawable;
                            if (drawable instanceof cf4) {
                            }
                            x0(drawable);
                            if (z3) {
                            }
                            this.l1 = 1.0f;
                            this.m1 = 1.0f;
                            b06Var = this.k1;
                            if (b06Var != null) {
                            }
                            if (!(drawable instanceof rn)) {
                            }
                            invalidate();
                            return true;
                        }
                        z3 = true;
                        this.W = drawable;
                        if (drawable instanceof cf4) {
                        }
                        x0(drawable);
                        if (z3) {
                        }
                        this.l1 = 1.0f;
                        this.m1 = 1.0f;
                        b06Var = this.k1;
                        if (b06Var != null) {
                        }
                        if (!(drawable instanceof rn)) {
                        }
                        invalidate();
                        return true;
                    }
                    wz5.z().D(this.U);
                    if (this.B1 && (drawable == this.W || this.l1 < 1.0f)) {
                        z3 = false;
                        this.W = drawable;
                        if (drawable instanceof cf4) {
                            cf4 cf4Var = (cf4) drawable;
                            this.Y = cf4Var.b;
                            this.Z = cf4Var.a;
                        }
                        x0(drawable);
                        if (z3 || !this.U0 || (((z || this.W0) && !this.Y0) || this.v1 == 0)) {
                            this.l1 = 1.0f;
                            this.m1 = 1.0f;
                        } else {
                            Drawable drawable5 = this.n0;
                            if (!(drawable5 instanceof vj9) || !((vj9) drawable5).q()) {
                                Drawable drawable6 = this.n0;
                                if (!(drawable6 instanceof ho) || !((ho) drawable6).s()) {
                                    if (this.W instanceof vj9) {
                                        Drawable drawable7 = this.q0;
                                        if (!(drawable7 instanceof ho6)) {
                                            if (!(drawable7 instanceof q0c)) {
                                            }
                                        }
                                    }
                                    Drawable drawable8 = this.e0;
                                    if (drawable8 != null || this.q0 != null || this.Y0) {
                                        if (drawable8 == null || this.q0 == null) {
                                            this.m1 = 1.0f;
                                        } else {
                                            this.m1 = this.l1;
                                        }
                                        this.l1 = 0.0f;
                                        System.currentTimeMillis();
                                        this.p1 = (this.G0 == null && this.e0 == null && this.q0 == null) ? false : true;
                                    }
                                }
                            }
                        }
                        b06Var = this.k1;
                        if (b06Var != null) {
                            Drawable drawable9 = this.W;
                            b06Var.s(this, (drawable9 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : true, drawable9 == null && this.n0 == null, z);
                        }
                        if (!(drawable instanceof rn)) {
                            rn rnVar = (rn) drawable;
                            if (this.A1) {
                                rnVar.a(this);
                            }
                        } else if (drawable instanceof ho) {
                            ho hoVar2 = (ho) drawable;
                            boolean z4 = this.z0;
                            if (!hoVar2.r0) {
                                hoVar2.x0 = z4;
                            }
                            if (this.A1) {
                                hoVar2.e(this);
                            }
                            if (this.x0 && this.H == 0) {
                                hoVar2.j();
                            }
                            boolean z5 = this.A0;
                            hoVar2.H = z5;
                            if (z5) {
                                hoVar2.x(false);
                            }
                            this.D0 = false;
                            View view = this.e;
                            if (view != null) {
                                view.invalidate();
                            }
                        } else if (drawable instanceof vj9) {
                            vj9 vj9Var = (vj9) drawable;
                            if (this.A1) {
                                vj9Var.K0.add(this);
                            }
                            if (this.y0 && (!vj9Var.v() || this.H == 0)) {
                                vj9Var.start();
                            }
                            vj9Var.F(true);
                            vj9Var.G(this.B0);
                            vj9Var.P = this.C0;
                            vj9Var.G0 = this.b;
                            this.D0 = false;
                        }
                        invalidate();
                        return true;
                    }
                    z3 = true;
                    this.W = drawable;
                    if (drawable instanceof cf4) {
                    }
                    x0(drawable);
                    if (z3) {
                    }
                    this.l1 = 1.0f;
                    this.m1 = 1.0f;
                    b06Var = this.k1;
                    if (b06Var != null) {
                    }
                    if (!(drawable instanceof rn)) {
                    }
                    invalidate();
                    return true;
                }
            } else {
                if (i != 3) {
                    if (i == 1) {
                        if (this.e0 == null && ((this.W0 || (((l = l()) == null || !l.s()) && (((drawable2 = this.W) == null || (drawable2 instanceof ho)) && ((drawable3 = this.n0) == null || (drawable3 instanceof ho))))) && str.equals(this.c0))) {
                            b06 b06Var3 = this.k1;
                            if (b06Var3 != null) {
                                b06Var3.A(i, drawable);
                            }
                            wz5.z().D(this.c0);
                            this.e0 = drawable;
                            if (drawable instanceof cf4) {
                                cf4 cf4Var2 = (cf4) drawable;
                                this.h0 = cf4Var2.b;
                                this.i0 = cf4Var2.a;
                            }
                            x0(drawable);
                            if (z || this.n1 == 2) {
                                this.l1 = 1.0f;
                                this.m1 = 1.0f;
                            } else {
                                Object obj = this.h;
                                if ((obj instanceof fi7) && ((fi7) obj).s4() && ((fi7) this.h).z4()) {
                                    this.l1 = 1.0f;
                                    this.m1 = 1.0f;
                                } else {
                                    this.l1 = 0.0f;
                                    this.m1 = 1.0f;
                                    System.currentTimeMillis();
                                    this.p1 = this.q0 != null;
                                }
                            }
                        }
                    }
                    b06Var = this.k1;
                    if (b06Var != null) {
                    }
                    if (!(drawable instanceof rn)) {
                    }
                    invalidate();
                    return true;
                }
                if (str.equals(this.l0)) {
                    b06 b06Var4 = this.k1;
                    if (b06Var4 != null) {
                        b06Var4.A(i, drawable);
                    }
                    if (drawable instanceof ho) {
                        ho hoVar3 = (ho) drawable;
                        hoVar3.C(this.t1, this.u1);
                        if (hoVar3.r0) {
                            wz5.z().D(this.l0);
                        }
                        if (this.B1 && (((z2 = (drawable4 = this.e0) instanceof ho)) || (this.W instanceof ho))) {
                            hoVar3.y(z2 ? ((ho) drawable4).c : 0L, true, true);
                        }
                    } else {
                        wz5.z().D(this.l0);
                    }
                    this.n0 = drawable;
                    x0(drawable);
                    if (this.W == null) {
                        if ((z || this.W0) && !this.Y0) {
                            this.l1 = 1.0f;
                            this.m1 = 1.0f;
                        } else {
                            Drawable drawable10 = this.e0;
                            if ((drawable10 == null && this.q0 == null) || this.l1 == 1.0f || this.Y0) {
                                if (drawable10 == null || this.q0 == null) {
                                    this.m1 = 1.0f;
                                } else {
                                    this.m1 = this.l1;
                                }
                                this.l1 = 0.0f;
                                System.currentTimeMillis();
                                this.p1 = (this.G0 == null && this.e0 == null && this.q0 == null) ? false : true;
                            }
                        }
                    }
                    b06Var = this.k1;
                    if (b06Var != null) {
                    }
                    if (!(drawable instanceof rn)) {
                    }
                    invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    public float getAlpha() {
        return this.h1;
    }

    public final void h(Canvas canvas, BitmapDrawable bitmapDrawable, int i) {
        bitmapDrawable.setAlpha(i);
        if (bitmapDrawable instanceof vj9) {
            ((vj9) bitmapDrawable).m(canvas, null, this.s);
        } else if (bitmapDrawable instanceof ho) {
            ((ho) bitmapDrawable).l(canvas, this.s);
        } else {
            bitmapDrawable.draw(canvas);
        }
    }

    public final void h0(float f, float f2, float f3, float f4) {
        this.O0 = f;
        this.P0 = f2;
        this.Q0 = f3;
        this.R0 = f4;
    }

    public final void i(Canvas canvas, Drawable drawable, int i, BitmapShader bitmapShader, int i2, int i3) {
        if (this.i1 == 0) {
            float f = this.w1;
            if (f != 0.0f) {
                float f2 = f - 0.10666667f;
                this.w1 = f2;
                if (f2 < 0.0f) {
                    this.w1 = 0.0f;
                }
                invalidate();
            }
        }
        int i4 = this.i1;
        if (i4 != 0) {
            this.w1 = 1.0f;
            this.x1 = i4;
        }
        float f3 = this.w1;
        if (f3 == 0.0f || f3 == 1.0f) {
            j(canvas, drawable, i, bitmapShader, i2, i3, i4);
        } else {
            j(canvas, drawable, i, bitmapShader, i2, i3, i4);
            j(canvas, drawable, (int) (i * this.w1), bitmapShader, i2, i3, this.x1);
        }
    }

    public final void i0(Rect rect) {
        if (rect != null) {
            this.O0 = rect.left;
            this.P0 = rect.top;
            this.Q0 = rect.width();
            this.R0 = rect.height();
        }
    }

    public void invalidate() {
        View view = this.e;
        if (view == null) {
            return;
        }
        if (this.N0) {
            view.invalidate();
            return;
        }
        float f = this.O0;
        float f2 = this.P0;
        view.invalidate((int) f, (int) f2, (int) (f + this.Q0), (int) (f2 + this.R0));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(Canvas canvas, Drawable drawable, int i, BitmapShader bitmapShader, int i2, int i3, int i4) {
        q0c q0cVar;
        ColorFilter colorFilter;
        boolean z;
        boolean z2;
        int i5;
        int intrinsicHeight;
        int intrinsicWidth;
        boolean z3;
        boolean z4;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7 = this.O0;
        float f8 = this.P0;
        float f9 = this.R0;
        float f10 = this.Q0;
        ColorFilter colorFilter2 = this.r1;
        int[] iArr = !this.Z0 ? null : this.a1;
        if (this.H1 != null && (drawable instanceof BitmapDrawable) && !(drawable instanceof vj9)) {
            if (!(drawable instanceof ho)) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (bitmap == null || bitmap.isRecycled()) {
                    return;
                }
                this.H1.a.d3(canvas, bitmap, null, -1, i / 255.0f, i2, i3);
                return;
            }
            ho hoVar = (ho) drawable;
            hoVar.a = this.D1;
            this.I1 = i / 255.0f;
            this.J1 = hoVar.d[2];
            hoVar.N0 = this.K1;
            hoVar.draw(canvas);
            hoVar.N0 = null;
            return;
        }
        boolean z5 = drawable instanceof BitmapDrawable;
        RectF rectF = this.T0;
        if (!z5) {
            if (this.V0) {
                int intrinsicWidth2 = drawable.getIntrinsicWidth();
                int intrinsicHeight2 = drawable.getIntrinsicHeight();
                float f11 = this.S0 * 2.0f;
                float f12 = f10 - f11;
                float f13 = f9 - f11;
                float max = Math.max(f10 == 0.0f ? 1.0f : intrinsicWidth2 / f12, f9 != 0.0f ? intrinsicHeight2 / f13 : 1.0f);
                float f14 = (int) (intrinsicWidth2 / max);
                float f15 = (int) (intrinsicHeight2 / max);
                rectF.set(ds1.x(f10, f14, 2.0f, f7), ds1.x(f9, f15, 2.0f, f8), rl4.x(f10, f14, 2.0f, f7), rl4.x(f9, f15, 2.0f, f8));
            } else {
                rectF.set(f7, f8, f10 + f7, f8 + f9);
            }
            drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            if (!this.U0 || canvas == null) {
                return;
            }
            if (drawable instanceof q0c) {
                q0cVar = (q0c) drawable;
                q0cVar.j = this;
            } else {
                if (drawable instanceof zn2) {
                    Drawable drawable2 = ((zn2) drawable).a;
                    if (drawable2 instanceof q0c) {
                        q0cVar = (q0c) drawable2;
                        q0cVar.j = this;
                    }
                }
                q0cVar = null;
            }
            if (colorFilter2 != null) {
                drawable.setColorFilter(colorFilter2);
            }
            try {
                drawable.setAlpha(i);
                drawable.draw(canvas);
            } catch (Exception e) {
                tk4.g(e, true);
            }
            if (q0cVar != null) {
                q0cVar.j = null;
                return;
            }
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        int[] iArr2 = iArr;
        boolean z6 = drawable instanceof vj9;
        if (z6) {
            ((vj9) drawable).a = this.D1;
        } else if (drawable instanceof ho) {
            ((ho) drawable).a = this.D1;
        }
        Paint paint = this.d1;
        Paint paint2 = bitmapShader != null ? paint : bitmapDrawable.getPaint();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            Object obj = this.J;
            if (obj == null || this.L != null) {
                colorFilter = null;
                paint2.setBlendMode(null);
                if (paint2 != null || paint2.getColorFilter() == null) {
                    if (i4 != 0) {
                        if (i4 == 1) {
                            ColorFilter colorFilter3 = N1;
                            if (bitmapShader != null) {
                                paint.setColorFilter(colorFilter3);
                            } else {
                                bitmapDrawable.setColorFilter(colorFilter3);
                            }
                        } else {
                            ColorFilter colorFilter4 = O1;
                            if (bitmapShader != null) {
                                paint.setColorFilter(colorFilter4);
                            } else {
                                bitmapDrawable.setColorFilter(colorFilter4);
                            }
                        }
                    }
                } else if (i4 == 0) {
                    if (bitmapShader != null) {
                        paint.setColorFilter(colorFilter);
                    } else if (this.q0 != drawable) {
                        bitmapDrawable.setColorFilter(colorFilter);
                    }
                }
                if (colorFilter2 != null && this.L == null) {
                    if (bitmapShader == null) {
                        paint.setColorFilter(colorFilter2);
                    } else {
                        bitmapDrawable.setColorFilter(colorFilter2);
                    }
                }
                z = bitmapDrawable instanceof ho;
                if (!z || (bitmapDrawable instanceof vj9)) {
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
                    Bitmap bitmap2 = bitmapDrawable.getBitmap();
                    if (bitmap2 != null && bitmap2.isRecycled()) {
                        return;
                    }
                    z2 = z;
                    int i7 = i2 % 360;
                    if (i7 == 90 || i7 == 270) {
                        intrinsicHeight = bitmap2.getHeight();
                        intrinsicWidth = bitmap2.getWidth();
                    } else {
                        intrinsicHeight = bitmap2.getWidth();
                        intrinsicWidth = bitmap2.getHeight();
                    }
                    z3 = bitmapDrawable instanceof c06;
                }
                float f16 = this.S0 * 2.0f;
                z4 = z3;
                float f17 = f10 - f16;
                float f18 = f9 - f16;
                float f19 = f10 != 0.0f ? 1.0f : intrinsicHeight / f17;
                float f20 = f9 != 0.0f ? 1.0f : intrinsicWidth / f18;
                if (z4) {
                    f19 /= 1.2f;
                    f20 /= 1.2f;
                }
                float f21 = f19;
                float f22 = f20;
                boolean z7 = this.V0;
                if (bitmapShader == null) {
                    float[] fArr = P1;
                    RectF rectF2 = this.e1;
                    Matrix matrix = this.f1;
                    if (z7) {
                        float max2 = Math.max(f21, f22);
                        float f23 = (int) (intrinsicHeight / max2);
                        float f24 = (int) (intrinsicWidth / max2);
                        rectF.set(ds1.x(f10, f23, 2.0f, f7), ds1.x(f9, f24, 2.0f, f8), rl4.x(f10, f23, 2.0f, f7), rl4.x(f9, f24, 2.0f, f8));
                        if (this.U0) {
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
                            float f25 = 1.0f / max2;
                            matrix.preScale(f25, f25);
                            bitmapShader.setLocalMatrix(matrix);
                            paint.setShader(bitmapShader);
                            paint.setAlpha(i);
                            rectF2.set(rectF);
                            if (!this.b1 || !this.Z0) {
                                for (int i8 = 0; i8 < iArr2.length; i8++) {
                                    int i9 = i8 << 1;
                                    float f26 = iArr2[i8];
                                    fArr[i9] = f26;
                                    fArr[i9 + 1] = f26;
                                }
                                this.g1.reset();
                                this.g1.addRoundRect(rectF2, fArr, Path.Direction.CW);
                                this.g1.close();
                                if (canvas != null) {
                                    canvas.drawPath(this.g1, paint);
                                }
                            } else if (canvas != null) {
                                try {
                                    int i10 = iArr2[0];
                                    if (i10 == 0) {
                                        canvas.drawRect(rectF2, paint);
                                    } else {
                                        float f27 = i10;
                                        canvas.drawRoundRect(rectF2, f27, f27, paint);
                                    }
                                } catch (Exception e2) {
                                    I(bitmapDrawable);
                                    tk4.g(e2, true);
                                }
                            }
                        }
                    } else {
                        if (this.P != null) {
                            rectF2.set(0.0f, 0.0f, this.N.getWidth(), this.N.getHeight());
                            this.P.drawBitmap(this.K, (Rect) null, rectF2, (Paint) null);
                            this.P.drawBitmap(bitmapDrawable.getBitmap(), (Rect) null, rectF2, this.Q);
                        }
                        if (bitmapShader != this.X || this.L == null) {
                            paint.setShader(bitmapShader);
                        } else {
                            Shader shader = this.M;
                            if (shader != null) {
                                paint.setShader(shader);
                            } else {
                                paint.setShader(this.O);
                            }
                        }
                        float min = 1.0f / Math.min(f21, f22);
                        float f28 = this.S0;
                        rectF2.set(f7 + f28, f8 + f28, (f7 + f10) - f28, (f8 + f9) - f28);
                        if (Math.abs(f21 - f22) > 5.0E-4f) {
                            float f29 = intrinsicHeight / f22;
                            if (f29 > f17) {
                                float f30 = (int) f29;
                                f6 = f17;
                                rectF.set(rl4.y(f30, f6, 2.0f, f7), f8, rl4.x(f30, f6, 2.0f, f7), f8 + f18);
                                f5 = f18;
                            } else {
                                f6 = f17;
                                float f31 = (int) (intrinsicWidth / f21);
                                f5 = f18;
                                rectF.set(f7, rl4.y(f31, f5, 2.0f, f8), f7 + f6, rl4.x(f31, f5, 2.0f, f8));
                            }
                        } else {
                            f5 = f18;
                            f6 = f17;
                            rectF.set(f7, f8, f7 + f6, f8 + f5);
                        }
                        if (this.U0) {
                            matrix.reset();
                            if (z4) {
                                matrix.setTranslate((rectF.left + this.S0) - (((rectF.width() * 1.2f) - rectF.width()) / 2.0f), (rectF.top + this.S0) - (((rectF.height() * 1.2f) - rectF.height()) / 2.0f));
                            } else {
                                float f32 = rectF.left;
                                float f33 = this.S0;
                                matrix.setTranslate(f32 + f33, rectF.top + f33);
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
                            if (this.s1) {
                                float f34 = ((cn.x << 1) + f6) / f6;
                                matrix.postScale(f34, f34, rectF.centerX(), rectF.centerY());
                            }
                            BitmapShader bitmapShader2 = this.O;
                            if (bitmapShader2 != null) {
                                bitmapShader2.setLocalMatrix(matrix);
                            }
                            bitmapShader.setLocalMatrix(matrix);
                            if (this.M != null) {
                                int width = this.K.getWidth();
                                int height = this.K.getHeight();
                                float f35 = f10 == 0.0f ? 1.0f : width / f6;
                                float f36 = f9 == 0.0f ? 1.0f : height / f5;
                                if (Math.abs(f35 - f36) > 5.0E-4f) {
                                    float f37 = width / f36;
                                    if (f37 > f6) {
                                        width = (int) f37;
                                        float f38 = width;
                                        rectF.set(rl4.y(f38, f6, 2.0f, f7), f8, rl4.x(f38, f6, 2.0f, f7), f8 + f5);
                                    } else {
                                        height = (int) (height / f35);
                                        float f39 = height;
                                        rectF.set(f7, rl4.y(f39, f5, 2.0f, f8), f7 + f6, rl4.x(f39, f5, 2.0f, f8));
                                    }
                                } else {
                                    rectF.set(f7, f8, f7 + f6, f8 + f5);
                                }
                                float min2 = 1.0f / Math.min(f10 == 0.0f ? 1.0f : width / f6, f9 == 0.0f ? 1.0f : height / f5);
                                matrix.reset();
                                float f40 = rectF.left;
                                float f41 = this.S0;
                                matrix.setTranslate(f40 + f41, rectF.top + f41);
                                matrix.preScale(min2, min2);
                                this.L.setLocalMatrix(matrix);
                            }
                            paint.setAlpha(i);
                            if (!this.b1 || !this.Z0) {
                                for (int i11 = 0; i11 < iArr2.length; i11++) {
                                    int i12 = i11 << 1;
                                    float f42 = iArr2[i11];
                                    fArr[i12] = f42;
                                    fArr[i12 + 1] = f42;
                                }
                                this.g1.reset();
                                this.g1.addRoundRect(rectF2, fArr, Path.Direction.CW);
                                this.g1.close();
                                if (canvas != null) {
                                    canvas.drawPath(this.g1, paint);
                                }
                            } else if (canvas != null) {
                                try {
                                    int i13 = iArr2[0];
                                    if (i13 != 0) {
                                        float f43 = i13;
                                        canvas.drawRoundRect(rectF2, f43, f43, paint);
                                    } else if (z4) {
                                        RectF rectF3 = cn.P;
                                        rectF3.set(rectF2);
                                        rectF3.inset((-((rectF.width() * 1.2f) - rectF.width())) / 2.0f, (-((rectF.height() * 1.2f) - rectF.height())) / 2.0f);
                                        canvas.drawRect(rectF3, paint);
                                    } else {
                                        canvas.drawRect(rectF2, paint);
                                    }
                                } catch (Exception e3) {
                                    I(bitmapDrawable);
                                    tk4.g(e3, true);
                                }
                            }
                        }
                    }
                } else if (z7) {
                    float max3 = Math.max(f21, f22);
                    canvas.save();
                    float f44 = (int) (intrinsicHeight / max3);
                    float f45 = (int) (intrinsicWidth / max3);
                    rectF.set(ds1.x(f10, f44, 2.0f, f7), ds1.x(f9, f45, 2.0f, f8), rl4.x(f10, f44, 2.0f, f7), rl4.x(f9, f45, 2.0f, f8));
                    bitmapDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    if (z2) {
                        ((ho) bitmapDrawable).z(rectF.left, rectF.top, rectF.width(), rectF.height());
                    }
                    if (this.U0) {
                        try {
                            bitmapDrawable.setAlpha(i);
                            h(canvas, bitmapDrawable, i);
                        } catch (Exception e4) {
                            I(bitmapDrawable);
                            tk4.g(e4, true);
                        }
                    }
                    canvas.restore();
                } else if (canvas != null) {
                    if (Math.abs(f21 - f22) > 1.0E-5f) {
                        canvas.save();
                        if (this.E1) {
                            f2 = f21;
                            canvas.clipRect(f7, f8, f7 + f10, f8 + f9);
                        } else {
                            f2 = f21;
                        }
                        if (i3 == 1) {
                            f4 = 2.0f;
                            f3 = f22;
                            canvas.scale(-1.0f, 1.0f, f10 / 2.0f, f9 / 2.0f);
                        } else {
                            f3 = f22;
                            f4 = 2.0f;
                            if (i3 == 2) {
                                canvas.scale(1.0f, -1.0f, f10 / 2.0f, f9 / 2.0f);
                            }
                        }
                        int i14 = i2 % 360;
                        if (i14 != 0) {
                            if (this.j1) {
                                canvas.rotate(i2, f10 / f4, f9 / f4);
                            } else {
                                canvas.rotate(i2, 0.0f, 0.0f);
                            }
                        }
                        float f46 = intrinsicHeight / f3;
                        if (f46 > f10) {
                            float f47 = (int) f46;
                            rectF.set(rl4.y(f47, f10, 2.0f, f7), f8, rl4.x(f47, f10, 2.0f, f7), f8 + f9);
                        } else {
                            float f48 = (int) (intrinsicWidth / f2);
                            rectF.set(f7, rl4.y(f48, f9, 2.0f, f8), f7 + f10, rl4.x(f48, f9, 2.0f, f8));
                        }
                        if (z2) {
                            ((ho) bitmapDrawable).z(f7, f8, f10, f9);
                        }
                        if (i14 == 90 || i14 == 270) {
                            float width2 = rectF.width() / 2.0f;
                            float height2 = rectF.height() / 2.0f;
                            float centerX = rectF.centerX();
                            float centerY = rectF.centerY();
                            bitmapDrawable.setBounds((int) (centerX - height2), (int) (centerY - width2), (int) (centerX + height2), (int) (centerY + width2));
                        } else {
                            bitmapDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                        }
                        if (this.U0) {
                            if (i6 >= 29) {
                                try {
                                    if (this.J != null) {
                                        bitmapDrawable.getPaint().setBlendMode(ff5.f(this.J));
                                    } else {
                                        bitmapDrawable.getPaint().setBlendMode(null);
                                    }
                                } catch (Exception e5) {
                                    I(bitmapDrawable);
                                    tk4.g(e5, true);
                                }
                            }
                            h(canvas, bitmapDrawable, i);
                        }
                        canvas.restore();
                    } else {
                        canvas.save();
                        if (i3 == 1) {
                            f = 2.0f;
                            canvas.scale(-1.0f, 1.0f, f10 / 2.0f, f9 / 2.0f);
                        } else {
                            f = 2.0f;
                            if (i3 == 2) {
                                canvas.scale(1.0f, -1.0f, f10 / 2.0f, f9 / 2.0f);
                            }
                        }
                        int i15 = i2 % 360;
                        if (i15 != 0) {
                            if (this.j1) {
                                canvas.rotate(i2, f10 / f, f9 / f);
                            } else {
                                canvas.rotate(i2, 0.0f, 0.0f);
                            }
                        }
                        rectF.set(f7, f8, f7 + f10, f8 + f9);
                        if (this.s1) {
                            float f49 = -cn.x;
                            rectF.inset(f49, f49);
                        }
                        if (z2) {
                            ((ho) bitmapDrawable).z(f7, f8, f10, f9);
                        }
                        if (i15 == 90 || i15 == 270) {
                            float width3 = rectF.width() / 2.0f;
                            float height3 = rectF.height() / 2.0f;
                            float centerX2 = rectF.centerX();
                            float centerY2 = rectF.centerY();
                            bitmapDrawable.setBounds((int) (centerX2 - height3), (int) (centerY2 - width3), (int) (centerX2 + height3), (int) (centerY2 + width3));
                        } else {
                            bitmapDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                        }
                        if (this.U0) {
                            if (i6 >= 29) {
                                try {
                                    if (this.J != null) {
                                        bitmapDrawable.getPaint().setBlendMode(ff5.f(this.J));
                                    } else {
                                        bitmapDrawable.getPaint().setBlendMode(null);
                                    }
                                } catch (Exception e6) {
                                    I(bitmapDrawable);
                                    tk4.g(e6, true);
                                }
                            }
                            h(canvas, bitmapDrawable, i);
                        }
                        canvas.restore();
                    }
                }
                if (!z6) {
                    ((vj9) drawable).a = false;
                    return;
                } else {
                    if (drawable instanceof ho) {
                        ((ho) drawable).a = false;
                        return;
                    }
                    return;
                }
            }
            paint2.setBlendMode(ff5.f(obj));
        }
        colorFilter = null;
        if (paint2 != null) {
        }
        if (i4 != 0) {
        }
        if (colorFilter2 != null) {
            if (bitmapShader == null) {
            }
        }
        z = bitmapDrawable instanceof ho;
        if (z) {
        }
        z2 = z;
        i5 = i2 % 360;
        if (i5 != 90) {
        }
        intrinsicHeight = bitmapDrawable.getIntrinsicHeight();
        intrinsicWidth = bitmapDrawable.getIntrinsicWidth();
        z3 = false;
        float f162 = this.S0 * 2.0f;
        z4 = z3;
        float f172 = f10 - f162;
        float f182 = f9 - f162;
        float f192 = f10 != 0.0f ? 1.0f : intrinsicHeight / f172;
        if (f9 != 0.0f) {
        }
        if (z4) {
        }
        float f212 = f192;
        float f222 = f20;
        boolean z72 = this.V0;
        if (bitmapShader == null) {
        }
        if (!z6) {
        }
    }

    public final void j0(RectF rectF) {
        if (rectF != null) {
            this.O0 = rectF.left;
            this.P0 = rectF.top;
            this.Q0 = rectF.width();
            this.R0 = rectF.height();
        }
    }

    public final rn k() {
        Drawable drawable = this.n0;
        if (drawable instanceof rn) {
            return (rn) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof rn) {
            return (rn) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof rn) {
            return (rn) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof rn) {
            return (rn) drawable4;
        }
        return null;
    }

    public final void k0(int i) {
        this.Q0 = i;
    }

    public final ho l() {
        Drawable drawable = this.n0;
        if (drawable instanceof ho) {
            return (ho) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof ho) {
            return (ho) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof ho) {
            return (ho) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof ho) {
            return (ho) drawable4;
        }
        return null;
    }

    public final void l0(int i) {
        this.x = i;
        if (this.A1) {
            this.H = j38.e().p & (~this.x);
        }
    }

    public final Bitmap m() {
        vj9 x = x();
        if (x != null && x.q()) {
            if (x.U != null) {
                return x.U;
            }
            if (x.V != null) {
                return x.V;
            }
            return null;
        }
        ho l = l();
        if (l != null && l.s()) {
            return l.m();
        }
        Drawable drawable = this.n0;
        if ((drawable instanceof BitmapDrawable) && !(drawable instanceof ho) && !(drawable instanceof vj9)) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Drawable drawable2 = this.W;
        if ((drawable2 instanceof BitmapDrawable) && !(drawable2 instanceof ho) && !(drawable instanceof vj9)) {
            return ((BitmapDrawable) drawable2).getBitmap();
        }
        Drawable drawable3 = this.e0;
        if ((drawable3 instanceof BitmapDrawable) && !(drawable3 instanceof ho) && !(drawable instanceof vj9)) {
            return ((BitmapDrawable) drawable3).getBitmap();
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable4).getBitmap();
        }
        return null;
    }

    public final void m0(long j, long j2) {
        this.t1 = j;
        this.u1 = j2;
        Drawable drawable = this.n0;
        if (drawable instanceof ho) {
            ((ho) drawable).C(j, j2);
        }
    }

    public final int n() {
        ho l = l();
        if (l != null) {
            int i = this.Y;
            return (i % 360 == 0 || i % 360 == 180) ? l.getIntrinsicHeight() : l.getIntrinsicWidth();
        }
        vj9 x = x();
        if (x != null) {
            return x.c;
        }
        Bitmap m = m();
        if (m != null) {
            int i2 = this.Y;
            return (i2 % 360 == 0 || i2 % 360 == 180) ? m.getHeight() : m.getWidth();
        }
        Drawable drawable = this.q0;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return 1;
    }

    public final void n0(int i, int i2, boolean z) {
        while (i < 0) {
            i += 360;
        }
        while (i > 360) {
            i -= 360;
        }
        this.h0 = i;
        this.Y = i;
        this.i0 = i2;
        this.Z = i2;
        this.j1 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zz5 o() {
        Bitmap bitmap;
        String str;
        Bitmap bitmap2;
        String str2;
        ho l = l();
        vj9 x = x();
        int i = 0;
        if (x != null && x.q()) {
            bitmap = x.U != null ? x.U : x.V != null ? x.V : null;
        } else if (l == null || !l.s()) {
            Drawable drawable = this.n0;
            if (!(drawable instanceof BitmapDrawable) || (drawable instanceof ho) || (drawable instanceof vj9)) {
                Drawable drawable2 = this.W;
                if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof ho) || (drawable instanceof vj9)) {
                    Drawable drawable3 = this.e0;
                    if (!(drawable3 instanceof BitmapDrawable) || (drawable3 instanceof ho) || (drawable instanceof vj9)) {
                        Drawable drawable4 = this.q0;
                        if (!(drawable4 instanceof BitmapDrawable)) {
                            bitmap = null;
                            str = null;
                            if (bitmap != null) {
                                return new zz5(bitmap, str, i);
                            }
                            return null;
                        }
                        bitmap = ((BitmapDrawable) drawable4).getBitmap();
                    } else {
                        bitmap2 = ((BitmapDrawable) drawable3).getBitmap();
                        str2 = this.c0;
                    }
                } else {
                    bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
                    str2 = this.U;
                }
            } else {
                bitmap2 = ((BitmapDrawable) drawable).getBitmap();
                str2 = this.l0;
            }
            Bitmap bitmap3 = bitmap2;
            str = str2;
            bitmap = bitmap3;
            if (bitmap != null) {
            }
        } else {
            bitmap = l.m();
            i = l.d[2];
            if (i != 0) {
                return new zz5(Bitmap.createBitmap(bitmap), null, i);
            }
        }
        str = null;
        if (bitmap != null) {
        }
    }

    public final void o0(View view) {
        this.e = view;
        ho l = l();
        if (l == null || !this.A1) {
            return;
        }
        View view2 = this.e;
        if (l.t0 == null) {
            l.t0 = new WeakReference(view2);
        }
    }

    public final int p() {
        ho l = l();
        if (l != null) {
            int i = this.Y;
            return (i % 360 == 0 || i % 360 == 180) ? l.getIntrinsicWidth() : l.getIntrinsicHeight();
        }
        vj9 x = x();
        if (x != null) {
            return x.b;
        }
        Bitmap m = m();
        if (m != null) {
            int i2 = this.Y;
            return (i2 % 360 == 0 || i2 % 360 == 180) ? m.getWidth() : m.getHeight();
        }
        Drawable drawable = this.q0;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return 1;
    }

    public final void p0(int i) {
        r0(new int[]{i, i, i, i});
    }

    public final float q() {
        return (this.Q0 / 2.0f) + this.O0;
    }

    public final void q0(int i, int i2, int i3, int i4) {
        r0(new int[]{i, i2, i3, i4});
    }

    public final float r() {
        return (this.R0 / 2.0f) + this.P0;
    }

    public void r0(int[] iArr) {
        int i = iArr[0];
        this.b1 = true;
        int i2 = 0;
        boolean z = false;
        while (true) {
            int[] iArr2 = this.a1;
            if (i2 >= iArr2.length) {
                break;
            }
            int i3 = iArr2[i2];
            int i4 = iArr[i2];
            if (i3 != i4) {
                z = true;
            }
            if (i != i4) {
                this.b1 = false;
            }
            iArr2[i2] = i4;
            i2++;
        }
        if (z) {
            Drawable drawable = this.W;
            if (drawable != null && this.X == null) {
                x0(drawable);
            }
            Drawable drawable2 = this.n0;
            if (drawable2 != null && this.o0 == null) {
                x0(drawable2);
            }
            Drawable drawable3 = this.e0;
            if (drawable3 != null) {
                x0(drawable3);
            }
            Drawable drawable4 = this.q0;
            if (drawable4 != null) {
                x0(drawable4);
            }
        }
    }

    public final Drawable s() {
        Drawable drawable = this.n0;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 != null) {
            return drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 != null) {
            return drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 != null) {
            return drawable4;
        }
        return null;
    }

    public final void s0() {
        if (!this.Z0) {
            this.Z0 = true;
            Drawable drawable = this.W;
            if (drawable != null && this.X == null) {
                x0(drawable);
            }
            Drawable drawable2 = this.n0;
            if (drawable2 != null && this.o0 == null) {
                x0(drawable2);
            }
            Drawable drawable3 = this.e0;
            if (drawable3 != null) {
                x0(drawable3);
            }
            Drawable drawable4 = this.q0;
            if (drawable4 != null) {
                x0(drawable4);
            }
        }
    }

    public void setAlpha(float f) {
        this.h1 = f;
    }

    public final zz5 t() {
        String str;
        Drawable drawable = this.n0;
        if (!(drawable instanceof BitmapDrawable) || (drawable instanceof ho) || (drawable instanceof vj9)) {
            Drawable drawable2 = this.W;
            if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof ho) || (drawable instanceof vj9)) {
                drawable2 = this.e0;
                if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof ho) || (drawable instanceof vj9)) {
                    drawable = this.q0;
                    if (drawable instanceof BitmapDrawable) {
                        str = null;
                    } else {
                        str = null;
                        drawable = null;
                    }
                } else {
                    str = this.c0;
                }
            } else {
                str = this.U;
            }
            drawable = drawable2;
        } else {
            str = this.l0;
        }
        if (drawable == null) {
            return null;
        }
        zz5 zz5Var = new zz5();
        zz5Var.d = drawable;
        zz5Var.a = str;
        zz5Var.e = 0;
        if (str != null) {
            wz5.z().D(zz5Var.a);
        }
        return zz5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0(Drawable drawable) {
        q00 q00Var;
        Drawable drawable2 = this.q0;
        if (drawable != drawable2) {
            if (!(drawable2 instanceof q00)) {
                q00Var = null;
            } else if (drawable2.equals(drawable)) {
                return;
            } else {
                q00Var = (q00) this.q0;
            }
            this.q0 = drawable;
            if (this.A1 && (drawable instanceof q00)) {
                ((q00) drawable).c(this);
            }
            if (!this.A1 || q00Var == null) {
                return;
            }
            q00Var.b(this);
        }
    }

    public final float u() {
        float width;
        float height;
        int i = this.Y % j38.J2;
        RectF rectF = this.T0;
        if (i != 0) {
            width = rectF.height();
            height = rectF.width();
        } else {
            width = rectF.width();
            height = rectF.height();
        }
        return width / height;
    }

    public final void u0(boolean z, boolean z2) {
        if (this.U0 != z) {
            this.U0 = z;
            if (z2) {
                invalidate();
                yc9 yc9Var = this.L1;
                if (yc9Var != null) {
                    yc9Var.run();
                }
            }
        }
    }

    public final float v() {
        return this.O0 + this.Q0;
    }

    public final void v0(boolean z) {
        ho l = l();
        if (l != null) {
            boolean z2 = this.z0;
            if (!l.r0) {
                l.x0 = z2;
            }
            l.start();
            return;
        }
        vj9 x = x();
        if (x == null || x.m0) {
            return;
        }
        x.D(z);
    }

    public final float w() {
        return this.P0 + this.R0;
    }

    public final void w0() {
        ho l = l();
        if (l != null) {
            l.stop();
            return;
        }
        vj9 x = x();
        if (x != null) {
            x.stop();
        }
    }

    public final vj9 x() {
        Drawable drawable = this.n0;
        if (drawable instanceof vj9) {
            return (vj9) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof vj9) {
            return (vj9) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof vj9) {
            return (vj9) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof vj9) {
            return (vj9) drawable4;
        }
        return null;
    }

    public final void x0(Drawable drawable) {
        if (drawable != null) {
            int[] y = y();
            if (!(drawable instanceof zn2)) {
                if (!(drawable instanceof BitmapDrawable) && !(drawable instanceof le0)) {
                    P(drawable, null);
                    return;
                }
                if (drawable instanceof le0) {
                    ((le0) drawable).r = y[0];
                    return;
                }
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable instanceof vj9) {
                    return;
                }
                if (bitmapDrawable instanceof ho) {
                    ((ho) drawable).B(y);
                    return;
                } else {
                    if (bitmapDrawable.getBitmap() == null || bitmapDrawable.getBitmap().isRecycled()) {
                        return;
                    }
                    Bitmap bitmap = bitmapDrawable.getBitmap();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    P(drawable, new BitmapShader(bitmap, tileMode, tileMode));
                    return;
                }
            }
            zn2 zn2Var = (zn2) drawable;
            float f = y[0];
            float f2 = y[1];
            float f3 = y[2];
            float f4 = y[3];
            float[] fArr = zn2Var.f;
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
            zn2Var.e = f > 0.0f || f2 > 0.0f || f3 > 0.0f || f4 > 0.0f;
            zn2Var.a();
        }
    }

    public final int[] y() {
        if (this.Z0) {
            return this.a1;
        }
        return null;
    }

    public final int z(int i) {
        return i == 1 ? this.d0 : i == 3 ? this.m0 : this.V;
    }
}
