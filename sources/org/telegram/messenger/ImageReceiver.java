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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class ImageReceiver implements uv7, kn {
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
    public fha G1;
    public int H;
    public String H0;
    public bu5 H1;
    public fu5 I;
    public BitmapShader I0;
    public float I1;
    public Object J;
    public boolean J0;
    public int J1;
    public Bitmap K;
    public boolean K0;
    public BitmapShader L;
    public TLRPC.Document L0;
    public y39 L1;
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
    public yt5 R;
    public float R0;
    public yt5 S;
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
    public yt5 a0;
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
    public yt5 j0;
    public boolean j1;
    public String k0;
    public du5 k1;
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
    public final s15 K1 = new s15((Object) this, (byte) 16);
    public final Paint d1 = new Paint(3);
    public int d = b6f.w0;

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
        return (this.W == null && this.n0 == null && !(this.q0 instanceof w8f)) ? false : true;
    }

    public final boolean E() {
        rn l = l();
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
            this.H = yv7.e().p & (~this.x);
            boolean z = this.y;
            int i = yv7.l1;
            if (!z) {
                fha fhaVar = this.G1;
                if (fhaVar != null) {
                    fhaVar.a();
                    this.G1 = null;
                }
                fha fhaVar2 = (fha) new fw0(yv7.e(), this).b;
                fhaVar2.b(yv7.v4);
                fhaVar2.b(i);
                fhaVar2.b(yv7.m1);
                this.G1 = fhaVar2;
            }
            if (N()) {
                return true;
            }
            pa9 x = x();
            if (x != null) {
                x.K0.add(this);
                x.I = this.w0;
                if (this.y0 && (!x.v() || this.H == 0)) {
                    x.start();
                }
            }
            rn l = l();
            if (l != null) {
                l.e(this);
                if (this.x0 && this.H == 0) {
                    l.j();
                    invalidate();
                }
            }
            cn k = k();
            if (k != null) {
                k.a(this);
            }
            if (yv7.e().g()) {
                didReceivedNotification(i, this.d, 512);
            }
            Object obj = this.q0;
            if (obj instanceof zz) {
                ((zz) obj).c(this);
            }
            if (this.c != null) {
                for (int i2 = 0; i2 < this.c.size(); i2++) {
                    ((cu5) this.c.get(i2)).a(this);
                }
            }
        }
        return false;
    }

    public final void I(Drawable drawable) {
        if (drawable == this.n0 && this.l0 != null) {
            xt5.z().N(this.l0);
            this.l0 = null;
        } else if (drawable == this.W && this.U != null) {
            xt5.z().N(this.U);
            this.U = null;
        } else if (drawable == this.e0 && this.c0 != null) {
            xt5.z().N(this.c0);
            this.c0 = null;
        }
        W(this.j0, this.k0, this.S, this.T, this.a0, this.b0, this.e0, this.u0, this.r0, this.h, this.v0);
    }

    public final void J() {
        fha fhaVar;
        if (this.A1) {
            this.A1 = false;
            yt5 yt5Var = this.S;
            if (yt5Var != null || this.j0 != null || this.a0 != null || this.q0 != null) {
                fu5 fu5Var = this.I;
                if (fu5Var == null) {
                    fu5Var = new fu5();
                    this.I = fu5Var;
                }
                fu5Var.e = this.j0;
                fu5Var.f = this.k0;
                fu5Var.a = yt5Var;
                fu5Var.b = this.T;
                fu5Var.c = this.a0;
                fu5Var.d = this.b0;
                fu5Var.g = this.q0;
                fu5Var.h = this.u0;
                fu5Var.k = this.r0;
                fu5Var.i = this.v0;
                fu5Var.j = this.h;
            }
            if (!this.y && (fhaVar = this.G1) != null) {
                fhaVar.a();
                this.G1 = null;
            }
            Object obj = this.q0;
            if (obj instanceof zz) {
                ((zz) obj).b(this);
            }
            if (this.q0 != null) {
                s0(null);
                this.g0 = null;
            }
            f();
            this.d1.setShader(null);
            if (this.i1 == 0) {
                this.w1 = 0.0f;
            }
            cn k = k();
            if (k != null) {
                k.n(this);
            }
            rn l = l();
            if (l != null) {
                l.v(this);
            }
            pa9 x = x();
            if (x != null) {
                x.B(this);
            }
            if (this.c != null) {
                for (int i = 0; i < this.c.size(); i++) {
                    ArrayList arrayList = ((vkb) ((cu5) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((rkb) arrayList.get(i2)).b(false);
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
        if (str2 != null && ((str2.startsWith("-") || str2.startsWith("strippedmessage-")) && (str3 = (String) xt5.z().t.get(str2)) != null)) {
            str2 = str3;
        }
        if (drawable instanceof pa9) {
            ((pa9) drawable).B(this);
        }
        if (drawable instanceof rn) {
            ((rn) drawable).v(this);
        }
        if (drawable instanceof cn) {
            ((cn) drawable).n(this);
        }
        if (str2 != null && ((str == null || !str.equals(str2)) && drawable != null)) {
            if (drawable instanceof pa9) {
                pa9 pa9Var = (pa9) drawable;
                boolean l = xt5.z().l(str2);
                if (!xt5.z().F(str2, true) && l) {
                    pa9Var.y(false);
                }
            } else if (drawable instanceof rn) {
                rn rnVar = (rn) drawable;
                if (rnVar.r0) {
                    boolean l2 = xt5.z().l(str2);
                    if (xt5.z().F(str2, true)) {
                        if (l2) {
                            rnVar.stop();
                        }
                    } else if (l2) {
                        rnVar.u();
                    }
                } else if (rnVar.v0.isEmpty()) {
                    rnVar.u();
                }
            } else if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                boolean l3 = xt5.z().l(str2);
                if (!xt5.z().F(str2, false) && l3) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bitmap);
                    nm.B2(arrayList);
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
        pa9 x = x();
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
        fu5 fu5Var = this.I;
        if (fu5Var == null) {
            return false;
        }
        if (fu5Var.a == null && fu5Var.c == null && fu5Var.e == null && fu5Var.g == null) {
            return false;
        }
        this.I = null;
        Drawable drawable = fu5Var.g;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (!(bitmapDrawable instanceof pa9) && !(bitmapDrawable instanceof rn) && bitmapDrawable.getBitmap() != null && bitmapDrawable.getBitmap().isRecycled()) {
                fu5Var.g = null;
            }
        }
        W(fu5Var.e, fu5Var.f, fu5Var.a, fu5Var.b, fu5Var.c, fu5Var.d, fu5Var.g, fu5Var.h, fu5Var.k, fu5Var.j, fu5Var.i);
        fu5Var.a = null;
        fu5Var.c = null;
        fu5Var.e = null;
        fu5Var.g = null;
        this.I = fu5Var;
        pa9 x = x();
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
            pa9 x = x();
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
                xt5 z = xt5.z();
                z.s.b(new kg4((Object) z, (Object) this, (int) this.w, (byte) 3));
            }
        }
    }

    public final void S(TLObject tLObject, Drawable drawable, Object obj) {
        T(tLObject, drawable, obj, false, 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T(TLObject tLObject, Drawable drawable, Object obj, boolean z, int i, boolean z2) {
        yt5 yt5Var;
        BitmapDrawable bitmapDrawable;
        boolean z3;
        boolean z4;
        TLRPC.ChatPhoto chatPhoto;
        yt5 m;
        String str;
        BitmapDrawable bitmapDrawable2;
        TLRPC.VideoSize videoSize;
        rzc c2;
        ArrayList<TLRPC.VideoSize> arrayList;
        rzc c22;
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
        yt5 yt5Var2 = null;
        videoSize2 = null;
        if (tLObject instanceof qzc) {
            qzc qzcVar = (qzc) tLObject;
            z3 = qzcVar.premium;
            TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
            if (userProfilePhoto != null) {
                bitmapDrawable2 = userProfilePhoto.strippedBitmap;
                z4 = userProfilePhoto.stripped_thumb != null;
                if (i == 3 && (c22 = gj7.w1(this.d).c2(qzcVar.id)) != null) {
                    TLRPC.Photo photo = qzcVar.photo.personal ? c22.personal_photo : c22.profile_photo;
                    if (photo != null) {
                        videoSize = og4.U(photo);
                        if (videoSize == null && z) {
                            gj7.w1(this.d);
                            if (gj7.J2(qzcVar) && qzcVar.photo.has_video && crh.e(1024)) {
                                c2 = gj7.w1(this.d).c2(qzcVar.id);
                                if (c2 != null) {
                                    gj7.w1(this.d).k3(qzcVar, this.t0, false, null);
                                } else {
                                    TLRPC.Photo photo2 = qzcVar.photo.personal ? c2.personal_photo : c2.profile_photo;
                                    if (photo2 != null && (videoSize = og4.U(photo2)) == null && (arrayList = photo2.video_sizes) != null && !arrayList.isEmpty()) {
                                        TLRPC.VideoSize z5 = og4.z(100, arrayList);
                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                            TLRPC.VideoSize videoSize3 = arrayList.get(i2);
                                            if ("p".equals(videoSize3.type)) {
                                                z5 = videoSize3;
                                            }
                                            if ((videoSize3 instanceof TLRPC.TL_videoSizeEmojiMarkup) || (videoSize3 instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                                                videoSize = videoSize3;
                                            }
                                        }
                                        yt5Var2 = yt5.j(z5, photo2);
                                    }
                                }
                            }
                        }
                    }
                }
                videoSize = null;
                if (videoSize == null) {
                    gj7.w1(this.d);
                    if (gj7.J2(qzcVar)) {
                        c2 = gj7.w1(this.d).c2(qzcVar.id);
                        if (c2 != null) {
                        }
                    }
                }
            } else {
                bitmapDrawable2 = null;
                videoSize = null;
                z4 = false;
            }
            yt5Var = yt5Var2;
            bitmapDrawable = bitmapDrawable2;
            videoSize2 = videoSize;
        } else if (!(tLObject instanceof tub) || (chatPhoto = ((tub) tLObject).photo) == null) {
            yt5Var = null;
            bitmapDrawable = null;
            z3 = false;
            z4 = false;
        } else {
            bitmapDrawable = chatPhoto.strippedBitmap;
            z4 = chatPhoto.stripped_thumb != null;
            yt5Var = null;
            z3 = false;
        }
        if (videoSize2 != null && i != 0) {
            e0(new w8f(videoSize2, z3, i));
            return;
        }
        int i3 = this.d;
        if (z2) {
            m = yt5.m(i3, 0, tLObject);
            str = "100_100";
        } else {
            m = yt5.m(i3, 1, tLObject);
            str = "50_50";
        }
        String str2 = str;
        yt5 yt5Var3 = m;
        if (yt5Var != null) {
            W(yt5Var, "avatar", yt5Var3, str2, null, null, bitmapDrawable, 0L, null, obj2, 0);
            this.F1 = 3;
            return;
        }
        Object obj3 = obj2;
        BitmapDrawable bitmapDrawable3 = bitmapDrawable;
        if (bitmapDrawable3 != null) {
            b0(yt5Var3, str2, bitmapDrawable3, null, obj3, 0);
        } else if (z4) {
            Y(yt5Var3, str2, yt5.m(this.d, 2, tLObject), "50_50_b", drawable, obj3, 0);
        } else {
            b0(yt5Var3, str2, drawable, null, obj3, 0);
        }
    }

    public final void U(Bitmap bitmap) {
        if (bitmap != null) {
            if (this.L == null || this.K != bitmap) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.L = new BitmapShader(bitmap, tileMode, tileMode);
                w0(this.W);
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

    public final void V(int i, long j, yt5 yt5Var, yt5 yt5Var2, Object obj, String str, String str2, String str3) {
        X(yt5Var, str, yt5Var2, str2, null, j, str3, obj, i);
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
    public final void W(yt5 yt5Var, String str, yt5 yt5Var2, String str2, yt5 yt5Var3, String str3, Drawable drawable, long j, String str4, Object obj, int i) {
        Paint paint;
        String str5;
        Paint paint2;
        String q;
        String str6;
        yt5 yt5Var4;
        String q2;
        boolean z;
        Bitmap bitmap;
        du5 du5Var;
        boolean z2;
        du5 du5Var2;
        String str7;
        fu5 fu5Var;
        yt5 yt5Var5;
        yt5 yt5Var6;
        yt5 yt5Var7;
        yt5 yt5Var8 = yt5Var;
        yt5 yt5Var9 = yt5Var2;
        if (this.C1 && !this.A1) {
            fu5 fu5Var2 = this.I;
            if (fu5Var2 == null) {
                fu5Var2 = new fu5();
                this.I = fu5Var2;
            }
            fu5Var2.e = yt5Var8;
            fu5Var2.f = str;
            fu5Var2.a = yt5Var9;
            fu5Var2.b = str2;
            fu5Var2.c = yt5Var3;
            fu5Var2.d = str3;
            fu5Var2.g = drawable;
            fu5Var2.h = j;
            fu5Var2.k = str4;
            fu5Var2.i = i;
            fu5Var2.j = obj;
            return;
        }
        if (this.s0) {
            return;
        }
        if (this.E0 && (fu5Var = this.I) != null && (((yt5Var5 = fu5Var.a) != null && (yt5Var5.v != null || yt5Var5.g != null)) || (((yt5Var6 = fu5Var.c) != null && (yt5Var6.v != null || yt5Var6.g != null)) || ((yt5Var7 = fu5Var.e) != null && (yt5Var7.v != null || yt5Var7.g != null))))) {
            N();
        }
        fu5 fu5Var3 = this.I;
        if (fu5Var3 != null) {
            fu5Var3.a = null;
            fu5Var3.c = null;
            fu5Var3.e = null;
            fu5Var3.g = null;
        }
        Paint paint3 = this.d1;
        if (yt5Var9 == null && yt5Var3 == null && yt5Var8 == null) {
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
            s0(drawable);
            this.l1 = 1.0f;
            this.m1 = 1.0f;
            this.u0 = 0L;
            w0(this.q0);
            xt5.z().d(this, true);
            invalidate();
            du5 du5Var3 = this.k1;
            if (du5Var3 != null) {
                Drawable drawable2 = this.W;
                du5Var3.A(this, (drawable2 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : true, drawable2 == null && this.n0 == null, false);
                return;
            }
            return;
        }
        String q3 = yt5Var9 != null ? yt5Var9.q(obj, null, false) : null;
        if (q3 == null && yt5Var9 != null) {
            yt5Var9 = null;
        }
        this.F1 = Math.max(this.C0, 0);
        this.M0 = false;
        if (q3 == null && this.J0 && ((obj instanceof xa7) || this.L0 != null)) {
            TLRPC.Document document = this.L0;
            if (document == null) {
                document = ((xa7) obj).I0();
            }
            if (document != null && document.dc_id != 0) {
                paint = paint3;
                if (document.id != 0) {
                    q3 = "q_" + document.dc_id + "_" + document.id;
                    this.M0 = true;
                }
                str5 = q3;
                if (str5 != null && str2 != null) {
                    str5 = ss6.o(str5, "@", str2);
                }
                if (this.y1 == null) {
                    paint2 = paint;
                    str5 = h50.k(new StringBuilder(), this.y1, str5);
                } else {
                    paint2 = paint;
                }
                q = yt5Var8 == null ? yt5Var8.q(obj, null, false) : null;
                if (q == null && yt5Var8 != null) {
                    yt5Var8 = null;
                }
                if (q != null && str != null) {
                    q = ss6.o(q, "@", str);
                }
                if (this.y1 != null) {
                    q = h50.k(new StringBuilder(), this.y1, q);
                }
                if ((q == null && (str7 = this.U) != null && str7.equals(str5)) || ((str6 = this.l0) != null && str6.equals(q))) {
                    du5Var2 = this.k1;
                    if (du5Var2 != null) {
                        Drawable drawable3 = this.W;
                        du5Var2.A(this, (drawable3 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : true, drawable3 == null && this.n0 == null, false);
                    }
                    if (!this.n) {
                        return;
                    }
                }
                yt5Var4 = this.R;
                if (yt5Var4 == null) {
                    yt5Var4 = yt5Var8 != null ? yt5Var8 : yt5Var9;
                }
                if (yt5Var4 == null) {
                    yt5Var4 = yt5Var3;
                }
                q2 = yt5Var3 != null ? yt5Var3.q(obj, yt5Var4, false) : null;
                if (q2 != null && str3 != null) {
                    q2 = ss6.o(q2, "@", str3);
                }
                if (this.E0) {
                    Object obj2 = this.h;
                    if (obj2 instanceof xa7) {
                        xa7 xa7Var = (xa7) obj2;
                        if (xa7Var.f2 != null && (xa7.r1(xa7Var) instanceof TLRPC.TL_messageMediaGeoLive)) {
                            xa7 xa7Var2 = (xa7) this.h;
                            xa7Var2.g2 = xa7Var2.f2;
                        }
                    }
                    Drawable drawable4 = this.n0;
                    if (drawable4 != null) {
                        if (drawable4 instanceof rn) {
                            ((rn) drawable4).stop();
                            ((rn) this.n0).v(this);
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
                this.S = yt5Var9;
                this.T = str2;
                this.U = str5;
                this.j0 = yt5Var8;
                this.k0 = str;
                this.l0 = q;
                this.a0 = yt5Var3;
                this.b0 = str3;
                this.c0 = q2;
                this.h = obj;
                this.r0 = str4;
                this.u0 = j;
                this.v0 = i;
                s0(drawable);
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
                w0(this.q0);
                du5Var = this.k1;
                if (du5Var != null) {
                    Drawable drawable5 = this.W;
                    z2 = false;
                    du5Var.A(this, (drawable5 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : z, (drawable5 == null && this.n0 == null) ? z : false, false);
                } else {
                    z2 = false;
                }
                xt5.z().J(this, this.a);
                invalidate();
                this.s1 = ((obj instanceof xa7) || !((xa7) obj).t4()) ? z2 : z;
            }
        }
        paint = paint3;
        str5 = q3;
        if (str5 != null) {
            str5 = ss6.o(str5, "@", str2);
        }
        if (this.y1 == null) {
        }
        if (yt5Var8 == null) {
        }
        if (q == null) {
            yt5Var8 = null;
        }
        if (q != null) {
            q = ss6.o(q, "@", str);
        }
        if (this.y1 != null) {
        }
        if (q == null) {
            du5Var2 = this.k1;
            if (du5Var2 != null) {
            }
            if (!this.n) {
            }
            yt5Var4 = this.R;
            if (yt5Var4 == null) {
            }
            if (yt5Var4 == null) {
            }
            if (yt5Var3 != null) {
            }
            if (q2 != null) {
                q2 = ss6.o(q2, "@", str3);
            }
            if (this.E0) {
            }
            this.S = yt5Var9;
            this.T = str2;
            this.U = str5;
            this.j0 = yt5Var8;
            this.k0 = str;
            this.l0 = q;
            this.a0 = yt5Var3;
            this.b0 = str3;
            this.c0 = q2;
            this.h = obj;
            this.r0 = str4;
            this.u0 = j;
            this.v0 = i;
            s0(drawable);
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
            w0(this.q0);
            du5Var = this.k1;
            if (du5Var != null) {
            }
            xt5.z().J(this, this.a);
            invalidate();
            this.s1 = ((obj instanceof xa7) || !((xa7) obj).t4()) ? z2 : z;
        }
        du5Var2 = this.k1;
        if (du5Var2 != null) {
        }
        if (!this.n) {
        }
        yt5Var4 = this.R;
        if (yt5Var4 == null) {
        }
        if (yt5Var4 == null) {
        }
        if (yt5Var3 != null) {
        }
        if (q2 != null) {
        }
        if (this.E0) {
        }
        this.S = yt5Var9;
        this.T = str2;
        this.U = str5;
        this.j0 = yt5Var8;
        this.k0 = str;
        this.l0 = q;
        this.a0 = yt5Var3;
        this.b0 = str3;
        this.c0 = q2;
        this.h = obj;
        this.r0 = str4;
        this.u0 = j;
        this.v0 = i;
        s0(drawable);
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
        w0(this.q0);
        du5Var = this.k1;
        if (du5Var != null) {
        }
        xt5.z().J(this, this.a);
        invalidate();
        this.s1 = ((obj instanceof xa7) || !((xa7) obj).t4()) ? z2 : z;
    }

    public final void X(yt5 yt5Var, String str, yt5 yt5Var2, String str2, Drawable drawable, long j, String str3, Object obj, int i) {
        W(null, null, yt5Var, str, yt5Var2, str2, drawable, j, str3, obj, i);
    }

    public final void Y(yt5 yt5Var, String str, yt5 yt5Var2, String str2, Drawable drawable, Object obj, int i) {
        W(null, null, yt5Var, str, yt5Var2, str2, drawable, 0L, null, obj, i);
    }

    public final void Z(yt5 yt5Var, String str, yt5 yt5Var2, String str2, String str3, Object obj, int i) {
        X(yt5Var, str, yt5Var2, str2, null, 0L, str3, obj, i);
    }

    public final void a(vkb vkbVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c = arrayList;
        }
        arrayList.add(vkbVar);
        if (this.A1) {
            vkbVar.a(this);
        }
    }

    public final void a0(yt5 yt5Var, String str, Drawable drawable, long j, String str2, Object obj, int i) {
        X(yt5Var, str, null, null, drawable, j, str2, obj, i);
    }

    public final void b() {
        xt5 z = xt5.z();
        z.s.b(new kg4((Object) z, (Object) this, (int) this.w, (byte) 3));
    }

    public final void b0(yt5 yt5Var, String str, Drawable drawable, String str2, Object obj, int i) {
        X(yt5Var, str, null, null, drawable, 0L, str2, obj, i);
    }

    public final void c() {
        this.r = false;
        xt5.z().d(this, true);
        this.n = true;
    }

    public final void c0(String str, String str2, Drawable drawable, String str3, long j) {
        X(yt5.g(str), str2, null, null, drawable, j, str3, null, 1);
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

    public final void d0(Bitmap bitmap) {
        e0(bitmap != null ? new BitmapDrawable((Resources) null, bitmap) : null);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == yv7.v4) {
            String str = (String) objArr[0];
            String str2 = this.l0;
            if (str2 != null && str2.equals(str)) {
                this.l0 = (String) objArr[1];
                yt5 yt5Var = (yt5) objArr[2];
                this.j0 = yt5Var;
                fu5 fu5Var = this.I;
                if (fu5Var != null) {
                    fu5Var.e = yt5Var;
                }
            }
            String str3 = this.U;
            if (str3 != null && str3.equals(str)) {
                this.U = (String) objArr[1];
                yt5 yt5Var2 = (yt5) objArr[2];
                this.S = yt5Var2;
                fu5 fu5Var2 = this.I;
                if (fu5Var2 != null) {
                    fu5Var2.a = yt5Var2;
                }
            }
            String str4 = this.c0;
            if (str4 == null || !str4.equals(str)) {
                return;
            }
            this.c0 = (String) objArr[1];
            yt5 yt5Var3 = (yt5) objArr[2];
            this.a0 = yt5Var3;
            fu5 fu5Var3 = this.I;
            if (fu5Var3 != null) {
                fu5Var3.c = yt5Var3;
                return;
            }
            return;
        }
        if (i == yv7.l1) {
            Integer num = (Integer) objArr[0];
            if (this.x < num.intValue()) {
                int intValue = this.H | num.intValue();
                this.H = intValue;
                if (intValue != 0) {
                    pa9 x = x();
                    if (x != null && x.v()) {
                        x.stop();
                    }
                    rn l = l();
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
        if (i == yv7.m1) {
            Integer num2 = (Integer) objArr[0];
            if (this.x >= num2.intValue() || (i3 = this.H) == 0) {
                return;
            }
            int i4 = i3 & (~num2.intValue());
            this.H = i4;
            if (i4 == 0) {
                pa9 x2 = x();
                if (x2 != null) {
                    x2.I = this.w0;
                }
                if (this.y0 && x2 != null && x2.v()) {
                    x2.start();
                }
                rn l2 = l();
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
                    ArrayList arrayList = ((vkb) ((cu5) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((rkb) arrayList.get(i2)).b(false);
                        }
                    }
                }
            }
            this.c.clear();
        }
    }

    public final void e0(Drawable drawable) {
        boolean z = true;
        xt5.z().d(this, true);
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
        if (drawable2 instanceof ke9) {
            d38 d38Var = (d38) ((ke9) drawable2);
            au3.q(d38Var.r.K1).v(d38Var);
            d38Var.n = null;
            d38Var.r = null;
        }
        if (drawable instanceof cn) {
            cn cnVar = (cn) drawable;
            if (this.A1) {
                cnVar.a(this);
            }
        } else if (drawable instanceof rn) {
            rn rnVar = (rn) drawable;
            View view = this.e;
            if (rnVar.t0 == null) {
                rnVar.t0 = new WeakReference(view);
            }
            if (this.A1) {
                rnVar.e(this);
            }
            boolean z2 = this.z0 || rnVar.r0;
            if (!rnVar.r0) {
                rnVar.x0 = z2;
            }
            if (this.x0 && this.H == 0) {
                rnVar.j();
            }
            boolean z3 = this.A0;
            rnVar.H = z3;
            if (z3) {
                rnVar.x(false);
            }
        } else if (drawable instanceof pa9) {
            pa9 pa9Var = (pa9) drawable;
            if (this.A1) {
                pa9Var.K0.add(this);
            }
            pa9Var.I = this.w0;
            if (this.y0 && (!pa9Var.v() || this.H == 0)) {
                pa9Var.start();
            }
            pa9Var.F(true);
        }
        this.g0 = null;
        this.f0 = null;
        this.d1.setShader(null);
        s0(drawable);
        w0(drawable);
        this.j0 = null;
        this.k0 = null;
        Drawable drawable3 = this.n0;
        if (drawable3 instanceof rn) {
            ((rn) drawable3).v(this);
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
        fu5 fu5Var = this.I;
        if (fu5Var != null) {
            fu5Var.a = null;
            fu5Var.c = null;
            fu5Var.e = null;
            fu5Var.g = null;
        }
        du5 du5Var = this.k1;
        if (du5Var != null) {
            du5Var.A(this, (this.e0 == null && this.q0 == null) ? false : true, true, false);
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

    public final void f() {
        for (int i = 0; i < 4; i++) {
            K(i, null);
        }
        xt5.z().d(this, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00b3, code lost:
    
        if ((r9 instanceof jz3) == false) goto L176;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x024c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean f0(Drawable drawable, String str, int i, boolean z, int i2) {
        rn l;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        boolean z2;
        du5 du5Var;
        boolean z3;
        if (drawable != null && str != null && this.t0 == i2) {
            if (i == 0) {
                if (str.equals(this.U)) {
                    du5 du5Var2 = this.k1;
                    if (du5Var2 != null) {
                        du5Var2.J(i, drawable);
                    }
                    if (drawable instanceof rn) {
                        rn rnVar = (rn) drawable;
                        rnVar.C(this.t1, this.u1);
                        if (rnVar.r0) {
                            xt5.z().D(this.U);
                        }
                        if (this.B1) {
                            z3 = !rnVar.s();
                            this.W = drawable;
                            if (drawable instanceof gb4) {
                            }
                            w0(drawable);
                            if (z3) {
                            }
                            this.l1 = 1.0f;
                            this.m1 = 1.0f;
                            du5Var = this.k1;
                            if (du5Var != null) {
                            }
                            if (!(drawable instanceof cn)) {
                            }
                            invalidate();
                            return true;
                        }
                        z3 = true;
                        this.W = drawable;
                        if (drawable instanceof gb4) {
                        }
                        w0(drawable);
                        if (z3) {
                        }
                        this.l1 = 1.0f;
                        this.m1 = 1.0f;
                        du5Var = this.k1;
                        if (du5Var != null) {
                        }
                        if (!(drawable instanceof cn)) {
                        }
                        invalidate();
                        return true;
                    }
                    xt5.z().D(this.U);
                    if (this.B1 && (drawable == this.W || this.l1 < 1.0f)) {
                        z3 = false;
                        this.W = drawable;
                        if (drawable instanceof gb4) {
                            gb4 gb4Var = (gb4) drawable;
                            this.Y = gb4Var.b;
                            this.Z = gb4Var.a;
                        }
                        w0(drawable);
                        if (z3 || !this.U0 || (((z || this.W0) && !this.Y0) || this.v1 == 0)) {
                            this.l1 = 1.0f;
                            this.m1 = 1.0f;
                        } else {
                            Drawable drawable5 = this.n0;
                            if (!(drawable5 instanceof pa9) || !((pa9) drawable5).q()) {
                                Drawable drawable6 = this.n0;
                                if (!(drawable6 instanceof rn) || !((rn) drawable6).s()) {
                                    if (this.W instanceof pa9) {
                                        Drawable drawable7 = this.q0;
                                        if (!(drawable7 instanceof uh6)) {
                                            if (!(drawable7 instanceof lob)) {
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
                        du5Var = this.k1;
                        if (du5Var != null) {
                            Drawable drawable9 = this.W;
                            du5Var.A(this, (drawable9 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : true, drawable9 == null && this.n0 == null, z);
                        }
                        if (!(drawable instanceof cn)) {
                            cn cnVar = (cn) drawable;
                            if (this.A1) {
                                cnVar.a(this);
                            }
                        } else if (drawable instanceof rn) {
                            rn rnVar2 = (rn) drawable;
                            boolean z4 = this.z0;
                            if (!rnVar2.r0) {
                                rnVar2.x0 = z4;
                            }
                            if (this.A1) {
                                rnVar2.e(this);
                            }
                            if (this.x0 && this.H == 0) {
                                rnVar2.j();
                            }
                            boolean z5 = this.A0;
                            rnVar2.H = z5;
                            if (z5) {
                                rnVar2.x(false);
                            }
                            this.D0 = false;
                            View view = this.e;
                            if (view != null) {
                                view.invalidate();
                            }
                        } else if (drawable instanceof pa9) {
                            pa9 pa9Var = (pa9) drawable;
                            if (this.A1) {
                                pa9Var.K0.add(this);
                            }
                            if (this.y0 && (!pa9Var.v() || this.H == 0)) {
                                pa9Var.start();
                            }
                            pa9Var.F(true);
                            pa9Var.G(this.B0);
                            pa9Var.P = this.C0;
                            pa9Var.G0 = this.b;
                            this.D0 = false;
                        }
                        invalidate();
                        return true;
                    }
                    z3 = true;
                    this.W = drawable;
                    if (drawable instanceof gb4) {
                    }
                    w0(drawable);
                    if (z3) {
                    }
                    this.l1 = 1.0f;
                    this.m1 = 1.0f;
                    du5Var = this.k1;
                    if (du5Var != null) {
                    }
                    if (!(drawable instanceof cn)) {
                    }
                    invalidate();
                    return true;
                }
            } else {
                if (i != 3) {
                    if (i == 1) {
                        if (this.e0 == null && ((this.W0 || (((l = l()) == null || !l.s()) && (((drawable2 = this.W) == null || (drawable2 instanceof rn)) && ((drawable3 = this.n0) == null || (drawable3 instanceof rn))))) && str.equals(this.c0))) {
                            du5 du5Var3 = this.k1;
                            if (du5Var3 != null) {
                                du5Var3.J(i, drawable);
                            }
                            xt5.z().D(this.c0);
                            this.e0 = drawable;
                            if (drawable instanceof gb4) {
                                gb4 gb4Var2 = (gb4) drawable;
                                this.h0 = gb4Var2.b;
                                this.i0 = gb4Var2.a;
                            }
                            w0(drawable);
                            if (z || this.n1 == 2) {
                                this.l1 = 1.0f;
                                this.m1 = 1.0f;
                            } else {
                                Object obj = this.h;
                                if ((obj instanceof xa7) && ((xa7) obj).t4() && ((xa7) this.h).A4()) {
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
                    du5Var = this.k1;
                    if (du5Var != null) {
                    }
                    if (!(drawable instanceof cn)) {
                    }
                    invalidate();
                    return true;
                }
                if (str.equals(this.l0)) {
                    du5 du5Var4 = this.k1;
                    if (du5Var4 != null) {
                        du5Var4.J(i, drawable);
                    }
                    if (drawable instanceof rn) {
                        rn rnVar3 = (rn) drawable;
                        rnVar3.C(this.t1, this.u1);
                        if (rnVar3.r0) {
                            xt5.z().D(this.l0);
                        }
                        if (this.B1 && (((z2 = (drawable4 = this.e0) instanceof rn)) || (this.W instanceof rn))) {
                            rnVar3.y(z2 ? ((rn) drawable4).c : 0L, true, true);
                        }
                    } else {
                        xt5.z().D(this.l0);
                    }
                    this.n0 = drawable;
                    w0(drawable);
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
                    du5Var = this.k1;
                    if (du5Var != null) {
                    }
                    if (!(drawable instanceof cn)) {
                    }
                    invalidate();
                    return true;
                }
            }
        }
        return false;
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
            rn l = imageReceiver.l();
            pa9 x = imageReceiver.x();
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
                    du5 du5Var = imageReceiver.k1;
                    if (du5Var != null) {
                        du5Var.p(imageReceiver);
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
                        imageReceiver.w0(drawable5);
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
                        imageReceiver.w0(drawable5);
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
                    tg4.g(e, z);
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
                                        int h = ((drawable5 instanceof lob) || (drawable5 instanceof jz3)) ? (int) rh4.h(1.0f, f5, f3, 255.0f) : (int) (f3 * f2 * 255.0f);
                                        drawable9 = drawable11;
                                        canvas2 = canvas;
                                        imageReceiver.i(canvas2, drawable5, h, bitmapShader7, imageReceiver.h0, imageReceiver.i0);
                                        if (h != 255 && (drawable5 instanceof jz3)) {
                                            drawable5.setAlpha(yv7.d4);
                                        }
                                    }
                                } else {
                                    if (drawable5 != null) {
                                        if (imageReceiver.p0 && bitmapShader3 == null) {
                                            imageReceiver.w0(drawable5);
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
                                        imageReceiver.w0(drawable5);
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
                                tg4.g(e, z);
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
                                vkb vkbVar = (vkb) ((cu5) imageReceiver.c.get(i));
                                ArrayList arrayList = vkbVar.a;
                                if (arrayList != null) {
                                    float alpha = imageReceiver.getAlpha();
                                    float q = imageReceiver.q();
                                    float r = imageReceiver.r();
                                    float f9 = imageReceiver.Q0;
                                    vkbVar.d = f9;
                                    float f10 = (16.0f * f9) / 9.0f;
                                    vkbVar.e = f10;
                                    vkbVar.b = q - (f9 / 2.0f);
                                    vkbVar.c = r - (f10 / 2.0f);
                                    canvas3.save();
                                    canvas3.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
                                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                        ((rkb) arrayList.get(i6)).a(canvas3, alpha);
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
                    RectF rectF = nm.P;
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
                    imageReceiver.g1.addRoundRect(nm.P, fArr, Path.Direction.CW);
                    canvas2.clipPath(imageReceiver.g1);
                    float interpolation = ((1.0f - h63.i.getInterpolation(f)) * imageReceiver.q1) + 1.0f;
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
            if (drawable5 instanceof w8f) {
                ((w8f) drawable5).e = imageReceiver;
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

    public final void g0(float f, float f2, float f3, float f4) {
        this.O0 = f;
        this.P0 = f2;
        this.Q0 = f3;
        this.R0 = f4;
    }

    public float getAlpha() {
        return this.h1;
    }

    public final void h(Canvas canvas, BitmapDrawable bitmapDrawable, int i) {
        bitmapDrawable.setAlpha(i);
        if (bitmapDrawable instanceof pa9) {
            ((pa9) bitmapDrawable).m(canvas, null, this.s);
        } else if (bitmapDrawable instanceof rn) {
            ((rn) bitmapDrawable).l(canvas, this.s);
        } else {
            bitmapDrawable.draw(canvas);
        }
    }

    public final void h0(Rect rect) {
        if (rect != null) {
            this.O0 = rect.left;
            this.P0 = rect.top;
            this.Q0 = rect.width();
            this.R0 = rect.height();
        }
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

    public final void i0(RectF rectF) {
        if (rectF != null) {
            this.O0 = rectF.left;
            this.P0 = rectF.top;
            this.Q0 = rectF.width();
            this.R0 = rectF.height();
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

    /* JADX WARN: Removed duplicated region for block: B:126:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(Canvas canvas, Drawable drawable, int i, BitmapShader bitmapShader, int i2, int i3, int i4) {
        lob lobVar;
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
        if (this.H1 != null && (drawable instanceof BitmapDrawable) && !(drawable instanceof pa9)) {
            if (!(drawable instanceof rn)) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (bitmap == null || bitmap.isRecycled()) {
                    return;
                }
                this.H1.g(canvas, bitmap, null, -1, i / 255.0f, i2, i3);
                return;
            }
            rn rnVar = (rn) drawable;
            rnVar.a = this.D1;
            this.I1 = i / 255.0f;
            this.J1 = rnVar.d[2];
            rnVar.N0 = this.K1;
            rnVar.draw(canvas);
            rnVar.N0 = null;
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
                rectF.set(mq1.x(f10, f14, 2.0f, f7), mq1.x(f9, f15, 2.0f, f8), rh4.x(f10, f14, 2.0f, f7), rh4.x(f9, f15, 2.0f, f8));
            } else {
                rectF.set(f7, f8, f10 + f7, f8 + f9);
            }
            drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            if (!this.U0 || canvas == null) {
                return;
            }
            if (drawable instanceof lob) {
                lobVar = (lob) drawable;
                lobVar.j = this;
            } else {
                if (drawable instanceof cl2) {
                    Drawable drawable2 = ((cl2) drawable).a;
                    if (drawable2 instanceof lob) {
                        lobVar = (lob) drawable2;
                        lobVar.j = this;
                    }
                }
                lobVar = null;
            }
            if (colorFilter2 != null) {
                drawable.setColorFilter(colorFilter2);
            }
            try {
                drawable.setAlpha(i);
                drawable.draw(canvas);
            } catch (Exception e) {
                tg4.g(e, true);
            }
            if (lobVar != null) {
                lobVar.j = null;
                return;
            }
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        int[] iArr2 = iArr;
        boolean z6 = drawable instanceof pa9;
        if (z6) {
            ((pa9) drawable).a = this.D1;
        } else if (drawable instanceof rn) {
            ((rn) drawable).a = this.D1;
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
                z = bitmapDrawable instanceof rn;
                if (!z || (bitmapDrawable instanceof pa9)) {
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
                    z3 = bitmapDrawable instanceof eu5;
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
                        rectF.set(mq1.x(f10, f23, 2.0f, f7), mq1.x(f9, f24, 2.0f, f8), rh4.x(f10, f23, 2.0f, f7), rh4.x(f9, f24, 2.0f, f8));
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
                                    tg4.g(e2, true);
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
                                rectF.set(rh4.y(f30, f6, 2.0f, f7), f8, rh4.x(f30, f6, 2.0f, f7), f8 + f18);
                                f5 = f18;
                            } else {
                                f6 = f17;
                                float f31 = (int) (intrinsicWidth / f21);
                                f5 = f18;
                                rectF.set(f7, rh4.y(f31, f5, 2.0f, f8), f7 + f6, rh4.x(f31, f5, 2.0f, f8));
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
                                float f34 = ((nm.x << 1) + f6) / f6;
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
                                        rectF.set(rh4.y(f38, f6, 2.0f, f7), f8, rh4.x(f38, f6, 2.0f, f7), f8 + f5);
                                    } else {
                                        height = (int) (height / f35);
                                        float f39 = height;
                                        rectF.set(f7, rh4.y(f39, f5, 2.0f, f8), f7 + f6, rh4.x(f39, f5, 2.0f, f8));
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
                                        RectF rectF3 = nm.P;
                                        rectF3.set(rectF2);
                                        rectF3.inset((-((rectF.width() * 1.2f) - rectF.width())) / 2.0f, (-((rectF.height() * 1.2f) - rectF.height())) / 2.0f);
                                        canvas.drawRect(rectF3, paint);
                                    } else {
                                        canvas.drawRect(rectF2, paint);
                                    }
                                } catch (Exception e3) {
                                    I(bitmapDrawable);
                                    tg4.g(e3, true);
                                }
                            }
                        }
                    }
                } else if (z7) {
                    float max3 = Math.max(f21, f22);
                    canvas.save();
                    float f44 = (int) (intrinsicHeight / max3);
                    float f45 = (int) (intrinsicWidth / max3);
                    rectF.set(mq1.x(f10, f44, 2.0f, f7), mq1.x(f9, f45, 2.0f, f8), rh4.x(f10, f44, 2.0f, f7), rh4.x(f9, f45, 2.0f, f8));
                    bitmapDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    if (z2) {
                        ((rn) bitmapDrawable).z(rectF.left, rectF.top, rectF.width(), rectF.height());
                    }
                    if (this.U0) {
                        try {
                            bitmapDrawable.setAlpha(i);
                            h(canvas, bitmapDrawable, i);
                        } catch (Exception e4) {
                            I(bitmapDrawable);
                            tg4.g(e4, true);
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
                            rectF.set(rh4.y(f47, f10, 2.0f, f7), f8, rh4.x(f47, f10, 2.0f, f7), f8 + f9);
                        } else {
                            float f48 = (int) (intrinsicWidth / f2);
                            rectF.set(f7, rh4.y(f48, f9, 2.0f, f8), f7 + f10, rh4.x(f48, f9, 2.0f, f8));
                        }
                        if (z2) {
                            ((rn) bitmapDrawable).z(f7, f8, f10, f9);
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
                                        bitmapDrawable.getPaint().setBlendMode(ua5.f(this.J));
                                    } else {
                                        bitmapDrawable.getPaint().setBlendMode(null);
                                    }
                                } catch (Exception e5) {
                                    I(bitmapDrawable);
                                    tg4.g(e5, true);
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
                            float f49 = -nm.x;
                            rectF.inset(f49, f49);
                        }
                        if (z2) {
                            ((rn) bitmapDrawable).z(f7, f8, f10, f9);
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
                                        bitmapDrawable.getPaint().setBlendMode(ua5.f(this.J));
                                    } else {
                                        bitmapDrawable.getPaint().setBlendMode(null);
                                    }
                                } catch (Exception e6) {
                                    I(bitmapDrawable);
                                    tg4.g(e6, true);
                                }
                            }
                            h(canvas, bitmapDrawable, i);
                        }
                        canvas.restore();
                    }
                }
                if (!z6) {
                    ((pa9) drawable).a = false;
                    return;
                } else {
                    if (drawable instanceof rn) {
                        ((rn) drawable).a = false;
                        return;
                    }
                    return;
                }
            }
            paint2.setBlendMode(ua5.f(obj));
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
        z = bitmapDrawable instanceof rn;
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

    public final void j0(int i) {
        this.Q0 = i;
    }

    public final cn k() {
        Drawable drawable = this.n0;
        if (drawable instanceof cn) {
            return (cn) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof cn) {
            return (cn) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof cn) {
            return (cn) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof cn) {
            return (cn) drawable4;
        }
        return null;
    }

    public final void k0(int i) {
        this.x = i;
        if (this.A1) {
            this.H = yv7.e().p & (~this.x);
        }
    }

    public final rn l() {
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

    public final void l0(long j, long j2) {
        this.t1 = j;
        this.u1 = j2;
        Drawable drawable = this.n0;
        if (drawable instanceof rn) {
            ((rn) drawable).C(j, j2);
        }
    }

    public final Bitmap m() {
        pa9 x = x();
        if (x != null && x.q()) {
            if (x.U != null) {
                return x.U;
            }
            if (x.V != null) {
                return x.V;
            }
            return null;
        }
        rn l = l();
        if (l != null && l.s()) {
            return l.m();
        }
        Drawable drawable = this.n0;
        if ((drawable instanceof BitmapDrawable) && !(drawable instanceof rn) && !(drawable instanceof pa9)) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Drawable drawable2 = this.W;
        if ((drawable2 instanceof BitmapDrawable) && !(drawable2 instanceof rn) && !(drawable instanceof pa9)) {
            return ((BitmapDrawable) drawable2).getBitmap();
        }
        Drawable drawable3 = this.e0;
        if ((drawable3 instanceof BitmapDrawable) && !(drawable3 instanceof rn) && !(drawable instanceof pa9)) {
            return ((BitmapDrawable) drawable3).getBitmap();
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable4).getBitmap();
        }
        return null;
    }

    public final void m0(int i, int i2, boolean z) {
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

    public final int n() {
        rn l = l();
        if (l != null) {
            int i = this.Y;
            return (i % 360 == 0 || i % 360 == 180) ? l.getIntrinsicHeight() : l.getIntrinsicWidth();
        }
        pa9 x = x();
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

    public final void n0(View view) {
        this.e = view;
        rn l = l();
        if (l == null || !this.A1) {
            return;
        }
        View view2 = this.e;
        if (l.t0 == null) {
            l.t0 = new WeakReference(view2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final au5 o() {
        Bitmap bitmap;
        String str;
        Bitmap bitmap2;
        String str2;
        rn l = l();
        pa9 x = x();
        int i = 0;
        if (x != null && x.q()) {
            bitmap = x.U != null ? x.U : x.V != null ? x.V : null;
        } else if (l == null || !l.s()) {
            Drawable drawable = this.n0;
            if (!(drawable instanceof BitmapDrawable) || (drawable instanceof rn) || (drawable instanceof pa9)) {
                Drawable drawable2 = this.W;
                if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof rn) || (drawable instanceof pa9)) {
                    Drawable drawable3 = this.e0;
                    if (!(drawable3 instanceof BitmapDrawable) || (drawable3 instanceof rn) || (drawable instanceof pa9)) {
                        Drawable drawable4 = this.q0;
                        if (!(drawable4 instanceof BitmapDrawable)) {
                            bitmap = null;
                            str = null;
                            if (bitmap != null) {
                                return new au5(bitmap, str, i);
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
                return new au5(Bitmap.createBitmap(bitmap), null, i);
            }
        }
        str = null;
        if (bitmap != null) {
        }
    }

    public final void o0(int i) {
        q0(new int[]{i, i, i, i});
    }

    public final int p() {
        rn l = l();
        if (l != null) {
            int i = this.Y;
            return (i % 360 == 0 || i % 360 == 180) ? l.getIntrinsicWidth() : l.getIntrinsicHeight();
        }
        pa9 x = x();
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

    public final void p0(int i, int i2, int i3, int i4) {
        q0(new int[]{i, i2, i3, i4});
    }

    public final float q() {
        return (this.Q0 / 2.0f) + this.O0;
    }

    public void q0(int[] iArr) {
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
                w0(drawable);
            }
            Drawable drawable2 = this.n0;
            if (drawable2 != null && this.o0 == null) {
                w0(drawable2);
            }
            Drawable drawable3 = this.e0;
            if (drawable3 != null) {
                w0(drawable3);
            }
            Drawable drawable4 = this.q0;
            if (drawable4 != null) {
                w0(drawable4);
            }
        }
    }

    public final float r() {
        return (this.R0 / 2.0f) + this.P0;
    }

    public final void r0() {
        if (!this.Z0) {
            this.Z0 = true;
            Drawable drawable = this.W;
            if (drawable != null && this.X == null) {
                w0(drawable);
            }
            Drawable drawable2 = this.n0;
            if (drawable2 != null && this.o0 == null) {
                w0(drawable2);
            }
            Drawable drawable3 = this.e0;
            if (drawable3 != null) {
                w0(drawable3);
            }
            Drawable drawable4 = this.q0;
            if (drawable4 != null) {
                w0(drawable4);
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(Drawable drawable) {
        zz zzVar;
        Drawable drawable2 = this.q0;
        if (drawable != drawable2) {
            if (!(drawable2 instanceof zz)) {
                zzVar = null;
            } else if (drawable2.equals(drawable)) {
                return;
            } else {
                zzVar = (zz) this.q0;
            }
            this.q0 = drawable;
            if (this.A1 && (drawable instanceof zz)) {
                ((zz) drawable).c(this);
            }
            if (!this.A1 || zzVar == null) {
                return;
            }
            zzVar.b(this);
        }
    }

    public void setAlpha(float f) {
        this.h1 = f;
    }

    public final au5 t() {
        String str;
        Drawable drawable = this.n0;
        if (!(drawable instanceof BitmapDrawable) || (drawable instanceof rn) || (drawable instanceof pa9)) {
            Drawable drawable2 = this.W;
            if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof rn) || (drawable instanceof pa9)) {
                drawable2 = this.e0;
                if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof rn) || (drawable instanceof pa9)) {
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
        au5 au5Var = new au5();
        au5Var.d = drawable;
        au5Var.a = str;
        au5Var.e = 0;
        if (str != null) {
            xt5.z().D(au5Var.a);
        }
        return au5Var;
    }

    public final void t0(boolean z, boolean z2) {
        if (this.U0 != z) {
            this.U0 = z;
            if (z2) {
                invalidate();
                y39 y39Var = this.L1;
                if (y39Var != null) {
                    y39Var.run();
                }
            }
        }
    }

    public final float u() {
        float width;
        float height;
        int i = this.Y % yv7.J2;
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

    public final void u0(boolean z) {
        rn l = l();
        if (l != null) {
            boolean z2 = this.z0;
            if (!l.r0) {
                l.x0 = z2;
            }
            l.start();
            return;
        }
        pa9 x = x();
        if (x == null || x.m0) {
            return;
        }
        x.D(z);
    }

    public final float v() {
        return this.O0 + this.Q0;
    }

    public final void v0() {
        rn l = l();
        if (l != null) {
            l.stop();
            return;
        }
        pa9 x = x();
        if (x != null) {
            x.stop();
        }
    }

    public final float w() {
        return this.P0 + this.R0;
    }

    public final void w0(Drawable drawable) {
        if (drawable != null) {
            int[] y = y();
            if (!(drawable instanceof cl2)) {
                if (!(drawable instanceof BitmapDrawable) && !(drawable instanceof sd0)) {
                    P(drawable, null);
                    return;
                }
                if (drawable instanceof sd0) {
                    ((sd0) drawable).r = y[0];
                    return;
                }
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable instanceof pa9) {
                    return;
                }
                if (bitmapDrawable instanceof rn) {
                    ((rn) drawable).B(y);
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
            cl2 cl2Var = (cl2) drawable;
            float f = y[0];
            float f2 = y[1];
            float f3 = y[2];
            float f4 = y[3];
            float[] fArr = cl2Var.f;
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
            cl2Var.e = f > 0.0f || f2 > 0.0f || f3 > 0.0f || f4 > 0.0f;
            cl2Var.a();
        }
    }

    public final pa9 x() {
        Drawable drawable = this.n0;
        if (drawable instanceof pa9) {
            return (pa9) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof pa9) {
            return (pa9) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof pa9) {
            return (pa9) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof pa9) {
            return (pa9) drawable4;
        }
        return null;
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
