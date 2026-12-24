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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class ImageReceiver implements tw7, ym {
    public static final PorterDuffColorFilter G1;
    public static final PorterDuffColorFilter H1;
    public static final float[] I1;
    public boolean A0;
    public boolean A1;
    public boolean B0;
    public boolean C0;
    public int C1;
    public Drawable D0;
    public xcd D1;
    public int E;
    public String E0;
    public i69 E1;
    public mu5 F;
    public BitmapShader F0;
    public boolean F1;
    public Object G;
    public boolean G0;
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
    public gu5 O;
    public float O0;
    public gu5 P;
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
    public gu5 X;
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
    public gu5 g0;
    public boolean g1;
    public Object h;
    public String h0;
    public ku5 h1;
    public String i0;
    public float i1;
    public int j0;
    public Drawable k0;
    public BitmapShader l0;
    public boolean l1;
    public boolean m1;
    public boolean n;
    public Drawable n0;
    public String o0;
    public ColorFilter o1;
    public boolean p0;
    public boolean p1;
    public int q0;
    public long q1;
    public boolean r;
    public long r0;
    public long r1;
    public long s;
    public int s0;
    public float t1;
    public int u1;
    public String v1;
    public boolean w0;
    public int x;
    public boolean x0;
    public boolean x1;
    public boolean y;
    public boolean y1;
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
    public byte k1 = 1;
    public float n1 = 0.05f;
    public short s1 = 150;
    public final ArrayList w1 = new ArrayList();
    public boolean z1 = false;
    public boolean B1 = true;
    public final Paint a1 = new Paint(3);
    public int d = znc.t0;

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        G1 = new PorterDuffColorFilter(-2236963, mode);
        H1 = new PorterDuffColorFilter(-4473925, mode);
        I1 = new float[8];
    }

    public ImageReceiver(View view) {
        this.e = view;
    }

    public final boolean A() {
        return (this.T == null && this.b0 == null && this.n0 == null && this.k0 == null) ? false : true;
    }

    public final boolean B() {
        return (this.T == null && this.k0 == null) ? false : true;
    }

    public final boolean C() {
        return (this.T == null && this.k0 == null && this.b0 == null && this.n0 == null && this.R == null && this.i0 == null) ? false : true;
    }

    public final boolean D() {
        return (this.T == null && this.k0 == null && !(this.n0 instanceof vqc)) ? false : true;
    }

    public final boolean E() {
        fn l = l();
        return l != null && l.c0;
    }

    public final boolean F() {
        return (!this.B0 || this.D0 == null || this.C0) ? false : true;
    }

    public final boolean G(float f, float f2) {
        float f3 = this.L0;
        if (f < f3 || f > f3 + this.N0) {
            return false;
        }
        float f4 = this.M0;
        return f2 >= f4 && f2 <= f4 + this.O0;
    }

    public final boolean H() {
        if (!this.x1) {
            this.x1 = true;
            this.E = xw7.e().p & (~this.x);
            boolean z = this.y;
            int i = xw7.l1;
            if (!z) {
                xcd xcdVar = this.D1;
                if (xcdVar != null) {
                    xcdVar.a();
                    this.D1 = null;
                }
                xcd xcdVar2 = (xcd) new tv0(xw7.e(), this).b;
                xcdVar2.b(xw7.u4);
                xcdVar2.b(i);
                xcdVar2.b(xw7.m1);
                this.D1 = xcdVar2;
            }
            if (N()) {
                return true;
            }
            cd9 x = x();
            if (x != null) {
                x.H0.add(this);
                x.F = this.t0;
                if (this.v0 && (!x.v() || this.E == 0)) {
                    x.start();
                }
            }
            fn l = l();
            if (l != null) {
                l.e(this);
                if (this.u0 && this.E == 0) {
                    l.j();
                    invalidate();
                }
            }
            qm k = k();
            if (k != null) {
                k.a(this);
            }
            if (xw7.e().g()) {
                didReceivedNotification(i, this.d, 512);
            }
            Object obj = this.n0;
            if (obj instanceof jz) {
                ((jz) obj).c(this);
            }
            if (this.c != null) {
                for (int i2 = 0; i2 < this.c.size(); i2++) {
                    ((ju5) this.c.get(i2)).a(this);
                }
            }
        }
        return false;
    }

    public final void I(Drawable drawable) {
        if (drawable == this.k0 && this.i0 != null) {
            fu5.z().N(this.i0);
            this.i0 = null;
        } else if (drawable == this.T && this.R != null) {
            fu5.z().N(this.R);
            this.R = null;
        } else if (drawable == this.b0 && this.Z != null) {
            fu5.z().N(this.Z);
            this.Z = null;
        }
        W(this.g0, this.h0, this.P, this.Q, this.X, this.Y, this.b0, this.r0, this.o0, this.h, this.s0);
    }

    public final void J() {
        xcd xcdVar;
        if (this.x1) {
            this.x1 = false;
            gu5 gu5Var = this.P;
            if (gu5Var != null || this.g0 != null || this.X != null || this.n0 != null) {
                mu5 mu5Var = this.F;
                if (mu5Var == null) {
                    mu5Var = new mu5();
                    this.F = mu5Var;
                }
                mu5Var.e = this.g0;
                mu5Var.f = this.h0;
                mu5Var.a = gu5Var;
                mu5Var.b = this.Q;
                mu5Var.c = this.X;
                mu5Var.d = this.Y;
                mu5Var.g = this.n0;
                mu5Var.h = this.r0;
                mu5Var.k = this.o0;
                mu5Var.i = this.s0;
                mu5Var.j = this.h;
            }
            if (!this.y && (xcdVar = this.D1) != null) {
                xcdVar.a();
                this.D1 = null;
            }
            Object obj = this.n0;
            if (obj instanceof jz) {
                ((jz) obj).b(this);
            }
            if (this.n0 != null) {
                s0(null);
                this.d0 = null;
            }
            f();
            this.a1.setShader(null);
            if (this.f1 == 0) {
                this.t1 = 0.0f;
            }
            qm k = k();
            if (k != null) {
                k.n(this);
            }
            fn l = l();
            if (l != null) {
                l.v(this);
            }
            cd9 x = x();
            if (x != null) {
                x.B(this);
            }
            if (this.c != null) {
                for (int i = 0; i < this.c.size(); i++) {
                    ArrayList arrayList = ((vob) ((ju5) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((rob) arrayList.get(i2)).b(false);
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
        if (str2 != null && ((str2.startsWith("-") || str2.startsWith("strippedmessage-")) && (str3 = (String) fu5.z().t.get(str2)) != null)) {
            str2 = str3;
        }
        if (drawable instanceof cd9) {
            ((cd9) drawable).B(this);
        }
        if (drawable instanceof fn) {
            ((fn) drawable).v(this);
        }
        if (drawable instanceof qm) {
            ((qm) drawable).n(this);
        }
        if (str2 != null && ((str == null || !str.equals(str2)) && drawable != null)) {
            if (drawable instanceof cd9) {
                cd9 cd9Var = (cd9) drawable;
                boolean l = fu5.z().l(str2);
                if (!fu5.z().F(str2, true) && l) {
                    cd9Var.y(false);
                }
            } else if (drawable instanceof fn) {
                fn fnVar = (fn) drawable;
                if (fnVar.o0) {
                    boolean l2 = fu5.z().l(str2);
                    if (fu5.z().F(str2, true)) {
                        if (l2) {
                            fnVar.stop();
                        }
                    } else if (l2) {
                        fnVar.u();
                    }
                } else if (fnVar.s0.isEmpty()) {
                    fnVar.u();
                }
            } else if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                boolean l3 = fu5.z().l(str2);
                if (!fu5.z().F(str2, false) && l3) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bitmap);
                    bm.B2(arrayList);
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
    public final void L(int i) {
        this.y0 = i;
        cd9 x = x();
        if (x != null) {
            x.G(i);
        }
    }

    public final void M(int i) {
        this.z0 = i;
        if (x() != null) {
            x().M = i;
            return;
        }
        this.C1 = i;
        if (l() != null) {
            l().x0 = 0;
        }
    }

    public final boolean N() {
        mu5 mu5Var = this.F;
        if (mu5Var == null) {
            return false;
        }
        if (mu5Var.a == null && mu5Var.c == null && mu5Var.e == null && mu5Var.g == null) {
            return false;
        }
        this.F = null;
        Drawable drawable = mu5Var.g;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (!(bitmapDrawable instanceof cd9) && !(bitmapDrawable instanceof fn) && bitmapDrawable.getBitmap() != null && bitmapDrawable.getBitmap().isRecycled()) {
                mu5Var.g = null;
            }
        }
        W(mu5Var.e, mu5Var.f, mu5Var.a, mu5Var.b, mu5Var.c, mu5Var.d, mu5Var.g, mu5Var.h, mu5Var.k, mu5Var.j, mu5Var.i);
        mu5Var.a = null;
        mu5Var.c = null;
        mu5Var.e = null;
        mu5Var.g = null;
        this.F = mu5Var;
        cd9 x = x();
        if (x == null) {
            return true;
        }
        x.F = this.t0;
        if (!this.v0) {
            return true;
        }
        if (x.v() && this.E != 0) {
            return true;
        }
        x.start();
        return true;
    }

    public final void O(Object obj) {
        this.G = obj;
        invalidate();
    }

    public final void P(Drawable drawable, BitmapShader bitmapShader) {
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

    public final void Q(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            this.v0 = !z;
            cd9 x = x();
            if (x != null) {
                if (z) {
                    x.stop();
                } else {
                    if (x.j0) {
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
            if (this.x1 && C()) {
                fu5 z = fu5.z();
                z.s.b(new pf4((Object) z, (Object) this, (int) this.w, (byte) 3));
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
        gu5 gu5Var;
        BitmapDrawable bitmapDrawable;
        boolean z3;
        boolean z4;
        TLRPC.ChatPhoto chatPhoto;
        gu5 m;
        String str;
        BitmapDrawable bitmapDrawable2;
        TLRPC.VideoSize videoSize;
        TLRPC.UserFull a2;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.UserFull a22;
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
        gu5 gu5Var2 = null;
        videoSize2 = null;
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            z3 = user.premium;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            if (userProfilePhoto != null) {
                bitmapDrawable2 = userProfilePhoto.strippedBitmap;
                z4 = userProfilePhoto.stripped_thumb != null;
                if (i == 3 && (a22 = pk7.u1(this.d).a2(user.id)) != null) {
                    TLRPC.Photo photo = user.photo.personal ? a22.personal_photo : a22.profile_photo;
                    if (photo != null) {
                        videoSize = uf4.U(photo);
                        if (videoSize == null && z) {
                            pk7.u1(this.d);
                            if (pk7.G2(user) && user.photo.has_video && nf6.e(1024)) {
                                a2 = pk7.u1(this.d).a2(user.id);
                                if (a2 != null) {
                                    pk7.u1(this.d).h3(user, this.q0, false, null);
                                } else {
                                    TLRPC.Photo photo2 = user.photo.personal ? a2.personal_photo : a2.profile_photo;
                                    if (photo2 != null && (videoSize = uf4.U(photo2)) == null && (arrayList = photo2.video_sizes) != null && !arrayList.isEmpty()) {
                                        TLRPC.VideoSize z5 = uf4.z(100, arrayList);
                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                            TLRPC.VideoSize videoSize3 = arrayList.get(i2);
                                            if ("p".equals(videoSize3.type)) {
                                                z5 = videoSize3;
                                            }
                                            if ((videoSize3 instanceof TLRPC.TL_videoSizeEmojiMarkup) || (videoSize3 instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                                                videoSize = videoSize3;
                                            }
                                        }
                                        gu5Var2 = gu5.j(z5, photo2);
                                    }
                                }
                            }
                        }
                    }
                }
                videoSize = null;
                if (videoSize == null) {
                    pk7.u1(this.d);
                    if (pk7.G2(user)) {
                        a2 = pk7.u1(this.d).a2(user.id);
                        if (a2 != null) {
                        }
                    }
                }
            } else {
                bitmapDrawable2 = null;
                videoSize = null;
                z4 = false;
            }
            gu5Var = gu5Var2;
            bitmapDrawable = bitmapDrawable2;
            videoSize2 = videoSize;
        } else if (!(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null) {
            gu5Var = null;
            bitmapDrawable = null;
            z3 = false;
            z4 = false;
        } else {
            bitmapDrawable = chatPhoto.strippedBitmap;
            z4 = chatPhoto.stripped_thumb != null;
            gu5Var = null;
            z3 = false;
        }
        if (videoSize2 != null && i != 0) {
            e0(new vqc(videoSize2, z3, i));
            return;
        }
        int i3 = this.d;
        if (z2) {
            m = gu5.m(i3, 0, tLObject);
            str = "100_100";
        } else {
            m = gu5.m(i3, 1, tLObject);
            str = "50_50";
        }
        String str2 = str;
        gu5 gu5Var3 = m;
        if (gu5Var != null) {
            W(gu5Var, "avatar", gu5Var3, str2, null, null, bitmapDrawable, 0L, null, obj2, 0);
            this.C1 = 3;
            return;
        }
        Object obj3 = obj2;
        BitmapDrawable bitmapDrawable3 = bitmapDrawable;
        if (bitmapDrawable3 != null) {
            b0(gu5Var3, str2, bitmapDrawable3, null, obj3, 0);
        } else if (z4) {
            Y(gu5Var3, str2, gu5.m(this.d, 2, tLObject), "50_50_b", drawable, obj3, 0);
        } else {
            b0(gu5Var3, str2, drawable, null, obj3, 0);
        }
    }

    public final void U(Bitmap bitmap) {
        if (bitmap != null) {
            if (this.I == null || this.H != bitmap) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.I = new BitmapShader(bitmap, tileMode, tileMode);
                w0(this.T);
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

    public final void V(int i, long j, gu5 gu5Var, gu5 gu5Var2, Object obj, String str, String str2, String str3) {
        X(gu5Var, str, gu5Var2, str2, null, j, str3, obj, i);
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
    public final void W(gu5 gu5Var, String str, gu5 gu5Var2, String str2, gu5 gu5Var3, String str3, Drawable drawable, long j, String str4, Object obj, int i) {
        Paint paint;
        String str5;
        Paint paint2;
        String q;
        String str6;
        gu5 gu5Var4;
        String q2;
        boolean z;
        Bitmap bitmap;
        ku5 ku5Var;
        boolean z2;
        ku5 ku5Var2;
        String str7;
        mu5 mu5Var;
        gu5 gu5Var5;
        gu5 gu5Var6;
        gu5 gu5Var7;
        gu5 gu5Var8 = gu5Var;
        gu5 gu5Var9 = gu5Var2;
        if (this.z1 && !this.x1) {
            mu5 mu5Var2 = this.F;
            if (mu5Var2 == null) {
                mu5Var2 = new mu5();
                this.F = mu5Var2;
            }
            mu5Var2.e = gu5Var8;
            mu5Var2.f = str;
            mu5Var2.a = gu5Var9;
            mu5Var2.b = str2;
            mu5Var2.c = gu5Var3;
            mu5Var2.d = str3;
            mu5Var2.g = drawable;
            mu5Var2.h = j;
            mu5Var2.k = str4;
            mu5Var2.i = i;
            mu5Var2.j = obj;
            return;
        }
        if (this.p0) {
            return;
        }
        if (this.B0 && (mu5Var = this.F) != null && (((gu5Var5 = mu5Var.a) != null && (gu5Var5.v != null || gu5Var5.g != null)) || (((gu5Var6 = mu5Var.c) != null && (gu5Var6.v != null || gu5Var6.g != null)) || ((gu5Var7 = mu5Var.e) != null && (gu5Var7.v != null || gu5Var7.g != null))))) {
            N();
        }
        mu5 mu5Var3 = this.F;
        if (mu5Var3 != null) {
            mu5Var3.a = null;
            mu5Var3.c = null;
            mu5Var3.e = null;
            mu5Var3.g = null;
        }
        Paint paint3 = this.a1;
        if (gu5Var9 == null && gu5Var3 == null && gu5Var8 == null) {
            for (int i2 = 0; i2 < 4; i2++) {
                K(i2, null);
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
            s0(drawable);
            this.i1 = 1.0f;
            this.j1 = 1.0f;
            this.r0 = 0L;
            w0(this.n0);
            fu5.z().d(this, true);
            invalidate();
            ku5 ku5Var3 = this.h1;
            if (ku5Var3 != null) {
                Drawable drawable2 = this.T;
                ku5Var3.w(this, (drawable2 == null && this.b0 == null && this.n0 == null && this.k0 == null) ? false : true, drawable2 == null && this.k0 == null, false);
                return;
            }
            return;
        }
        String q3 = gu5Var9 != null ? gu5Var9.q(obj, null, false) : null;
        if (q3 == null && gu5Var9 != null) {
            gu5Var9 = null;
        }
        this.C1 = Math.max(this.z0, 0);
        this.J0 = false;
        if (q3 == null && this.G0 && ((obj instanceof fc7) || this.I0 != null)) {
            TLRPC.Document document = this.I0;
            if (document == null) {
                document = ((fc7) obj).I0();
            }
            if (document != null && document.dc_id != 0) {
                paint = paint3;
                if (document.id != 0) {
                    q3 = "q_" + document.dc_id + "_" + document.id;
                    this.J0 = true;
                }
                str5 = q3;
                if (str5 != null && str2 != null) {
                    str5 = ho4.x(str5, "@", str2);
                }
                if (this.v1 == null) {
                    paint2 = paint;
                    str5 = o40.l(new StringBuilder(), this.v1, str5);
                } else {
                    paint2 = paint;
                }
                q = gu5Var8 == null ? gu5Var8.q(obj, null, false) : null;
                if (q == null && gu5Var8 != null) {
                    gu5Var8 = null;
                }
                if (q != null && str != null) {
                    q = ho4.x(q, "@", str);
                }
                if (this.v1 != null) {
                    q = o40.l(new StringBuilder(), this.v1, q);
                }
                if ((q == null && (str7 = this.R) != null && str7.equals(str5)) || ((str6 = this.i0) != null && str6.equals(q))) {
                    ku5Var2 = this.h1;
                    if (ku5Var2 != null) {
                        Drawable drawable3 = this.T;
                        ku5Var2.w(this, (drawable3 == null && this.b0 == null && this.n0 == null && this.k0 == null) ? false : true, drawable3 == null && this.k0 == null, false);
                    }
                    if (!this.n) {
                        return;
                    }
                }
                gu5Var4 = this.O;
                if (gu5Var4 == null) {
                    gu5Var4 = gu5Var8 != null ? gu5Var8 : gu5Var9;
                }
                if (gu5Var4 == null) {
                    gu5Var4 = gu5Var3;
                }
                q2 = gu5Var3 != null ? gu5Var3.q(obj, gu5Var4, false) : null;
                if (q2 != null && str3 != null) {
                    q2 = ho4.x(q2, "@", str3);
                }
                if (this.B0) {
                    Object obj2 = this.h;
                    if (obj2 instanceof fc7) {
                        fc7 fc7Var = (fc7) obj2;
                        if (fc7Var.f2 != null && (fc7.q1(fc7Var) instanceof TLRPC.TL_messageMediaGeoLive)) {
                            fc7 fc7Var2 = (fc7) this.h;
                            fc7Var2.g2 = fc7Var2.f2;
                        }
                    }
                    Drawable drawable4 = this.k0;
                    if (drawable4 != null) {
                        if (drawable4 instanceof fn) {
                            ((fn) drawable4).stop();
                            ((fn) this.k0).v(this);
                        }
                        K(1, q2);
                        K(2, null);
                        K(0, q);
                        this.D0 = this.k0;
                        this.F0 = this.l0;
                        this.E0 = this.R;
                        this.C0 = false;
                        this.k0 = null;
                        this.i0 = null;
                    } else if (this.T != null) {
                        K(1, q2);
                        K(2, null);
                        K(3, q);
                        this.F0 = this.U;
                        this.D0 = this.T;
                        this.E0 = this.R;
                        this.C0 = false;
                        this.T = null;
                        this.R = null;
                    } else if (this.b0 != null) {
                        K(0, str5);
                        K(2, null);
                        K(3, q);
                        this.F0 = this.c0;
                        this.D0 = this.b0;
                        this.E0 = this.Z;
                        this.C0 = false;
                        this.b0 = null;
                        this.Z = null;
                    } else if (this.n0 != null) {
                        K(0, str5);
                        K(1, q2);
                        K(2, null);
                        K(3, q);
                        this.F0 = this.d0;
                        this.D0 = this.n0;
                        this.C0 = false;
                        this.E0 = null;
                        this.b0 = null;
                        this.Z = null;
                    } else {
                        K(0, str5);
                        z = true;
                        K(1, q2);
                        K(2, null);
                        K(3, q);
                        this.F0 = null;
                    }
                    z = true;
                } else {
                    z = true;
                    K(0, str5);
                    K(1, q2);
                    K(2, null);
                    K(3, q);
                    this.F0 = null;
                }
                this.P = gu5Var9;
                this.Q = str2;
                this.R = str5;
                this.g0 = gu5Var8;
                this.h0 = str;
                this.i0 = q;
                this.X = gu5Var3;
                this.Y = str3;
                this.Z = q2;
                this.h = obj;
                this.o0 = str4;
                this.r0 = j;
                this.s0 = i;
                s0(drawable);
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
                w0(this.n0);
                ku5Var = this.h1;
                if (ku5Var != null) {
                    Drawable drawable5 = this.T;
                    z2 = false;
                    ku5Var.w(this, (drawable5 == null && this.b0 == null && this.n0 == null && this.k0 == null) ? false : z, (drawable5 == null && this.k0 == null) ? z : false, false);
                } else {
                    z2 = false;
                }
                fu5.z().J(this, this.a);
                invalidate();
                this.p1 = ((obj instanceof fc7) || !((fc7) obj).q4()) ? z2 : z;
            }
        }
        paint = paint3;
        str5 = q3;
        if (str5 != null) {
            str5 = ho4.x(str5, "@", str2);
        }
        if (this.v1 == null) {
        }
        if (gu5Var8 == null) {
        }
        if (q == null) {
            gu5Var8 = null;
        }
        if (q != null) {
            q = ho4.x(q, "@", str);
        }
        if (this.v1 != null) {
        }
        if (q == null) {
            ku5Var2 = this.h1;
            if (ku5Var2 != null) {
            }
            if (!this.n) {
            }
            gu5Var4 = this.O;
            if (gu5Var4 == null) {
            }
            if (gu5Var4 == null) {
            }
            if (gu5Var3 != null) {
            }
            if (q2 != null) {
                q2 = ho4.x(q2, "@", str3);
            }
            if (this.B0) {
            }
            this.P = gu5Var9;
            this.Q = str2;
            this.R = str5;
            this.g0 = gu5Var8;
            this.h0 = str;
            this.i0 = q;
            this.X = gu5Var3;
            this.Y = str3;
            this.Z = q2;
            this.h = obj;
            this.o0 = str4;
            this.r0 = j;
            this.s0 = i;
            s0(drawable);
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
            w0(this.n0);
            ku5Var = this.h1;
            if (ku5Var != null) {
            }
            fu5.z().J(this, this.a);
            invalidate();
            this.p1 = ((obj instanceof fc7) || !((fc7) obj).q4()) ? z2 : z;
        }
        ku5Var2 = this.h1;
        if (ku5Var2 != null) {
        }
        if (!this.n) {
        }
        gu5Var4 = this.O;
        if (gu5Var4 == null) {
        }
        if (gu5Var4 == null) {
        }
        if (gu5Var3 != null) {
        }
        if (q2 != null) {
        }
        if (this.B0) {
        }
        this.P = gu5Var9;
        this.Q = str2;
        this.R = str5;
        this.g0 = gu5Var8;
        this.h0 = str;
        this.i0 = q;
        this.X = gu5Var3;
        this.Y = str3;
        this.Z = q2;
        this.h = obj;
        this.o0 = str4;
        this.r0 = j;
        this.s0 = i;
        s0(drawable);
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
        w0(this.n0);
        ku5Var = this.h1;
        if (ku5Var != null) {
        }
        fu5.z().J(this, this.a);
        invalidate();
        this.p1 = ((obj instanceof fc7) || !((fc7) obj).q4()) ? z2 : z;
    }

    public final void X(gu5 gu5Var, String str, gu5 gu5Var2, String str2, Drawable drawable, long j, String str3, Object obj, int i) {
        W(null, null, gu5Var, str, gu5Var2, str2, drawable, j, str3, obj, i);
    }

    public final void Y(gu5 gu5Var, String str, gu5 gu5Var2, String str2, Drawable drawable, Object obj, int i) {
        W(null, null, gu5Var, str, gu5Var2, str2, drawable, 0L, null, obj, i);
    }

    public final void Z(gu5 gu5Var, String str, gu5 gu5Var2, String str2, String str3, Object obj, int i) {
        X(gu5Var, str, gu5Var2, str2, null, 0L, str3, obj, i);
    }

    public final void a(vob vobVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c = arrayList;
        }
        arrayList.add(vobVar);
        if (this.x1) {
            vobVar.a(this);
        }
    }

    public final void a0(gu5 gu5Var, String str, Drawable drawable, long j, String str2, Object obj, int i) {
        X(gu5Var, str, null, null, drawable, j, str2, obj, i);
    }

    public final void b() {
        fu5 z = fu5.z();
        z.s.b(new pf4((Object) z, (Object) this, (int) this.w, (byte) 3));
    }

    public final void b0(gu5 gu5Var, String str, Drawable drawable, String str2, Object obj, int i) {
        X(gu5Var, str, null, null, drawable, 0L, str2, obj, i);
    }

    public final void c() {
        this.r = false;
        fu5.z().d(this, true);
        this.n = true;
    }

    public final void c0(String str, String str2, Drawable drawable, String str3, long j) {
        X(gu5.g(str), str2, null, null, drawable, j, str3, null, 1);
    }

    public final void d(boolean z) {
        if (this.l1) {
            return;
        }
        float f = this.i1;
        if (f != 1.0f) {
            if (!z) {
                float f2 = (16.0f / this.s1) + f;
                this.i1 = f2;
                if (f2 > 1.0f) {
                    this.i1 = 1.0f;
                    this.j1 = 1.0f;
                    if (this.D0 != null) {
                        K(2, null);
                        this.F0 = null;
                    }
                }
            }
            invalidate();
        }
    }

    public final void d0(Bitmap bitmap) {
        e0(bitmap != null ? new BitmapDrawable((Resources) null, bitmap) : null);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == xw7.u4) {
            String str = (String) objArr[0];
            String str2 = this.i0;
            if (str2 != null && str2.equals(str)) {
                this.i0 = (String) objArr[1];
                gu5 gu5Var = (gu5) objArr[2];
                this.g0 = gu5Var;
                mu5 mu5Var = this.F;
                if (mu5Var != null) {
                    mu5Var.e = gu5Var;
                }
            }
            String str3 = this.R;
            if (str3 != null && str3.equals(str)) {
                this.R = (String) objArr[1];
                gu5 gu5Var2 = (gu5) objArr[2];
                this.P = gu5Var2;
                mu5 mu5Var2 = this.F;
                if (mu5Var2 != null) {
                    mu5Var2.a = gu5Var2;
                }
            }
            String str4 = this.Z;
            if (str4 == null || !str4.equals(str)) {
                return;
            }
            this.Z = (String) objArr[1];
            gu5 gu5Var3 = (gu5) objArr[2];
            this.X = gu5Var3;
            mu5 mu5Var3 = this.F;
            if (mu5Var3 != null) {
                mu5Var3.c = gu5Var3;
                return;
            }
            return;
        }
        if (i == xw7.l1) {
            Integer num = (Integer) objArr[0];
            if (this.x < num.intValue()) {
                int intValue = this.E | num.intValue();
                this.E = intValue;
                if (intValue != 0) {
                    cd9 x = x();
                    if (x != null && x.v()) {
                        x.stop();
                    }
                    fn l = l();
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
        if (i == xw7.m1) {
            Integer num2 = (Integer) objArr[0];
            if (this.x >= num2.intValue() || (i3 = this.E) == 0) {
                return;
            }
            int i4 = i3 & (~num2.intValue());
            this.E = i4;
            if (i4 == 0) {
                cd9 x2 = x();
                if (x2 != null) {
                    x2.F = this.t0;
                }
                if (this.v0 && x2 != null && x2.v()) {
                    x2.start();
                }
                fn l2 = l();
                if (!this.u0 || l2 == null) {
                    return;
                }
                l2.j();
                invalidate();
            }
        }
    }

    public final void e() {
        if (this.c != null) {
            if (this.x1) {
                for (int i = 0; i < this.c.size(); i++) {
                    ArrayList arrayList = ((vob) ((ju5) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((rob) arrayList.get(i2)).b(false);
                        }
                    }
                }
            }
            this.c.clear();
        }
    }

    public final void e0(Drawable drawable) {
        boolean z = true;
        fu5.z().d(this, true);
        if (!this.B0) {
            for (int i = 0; i < 4; i++) {
                K(i, null);
            }
        } else if (this.T != null) {
            K(1, null);
            K(2, null);
            K(3, null);
            this.F0 = this.U;
            this.D0 = this.T;
            this.E0 = this.R;
            this.C0 = true;
        } else if (this.b0 != null) {
            K(0, null);
            K(2, null);
            K(3, null);
            this.F0 = this.c0;
            this.D0 = this.b0;
            this.E0 = this.Z;
            this.C0 = true;
        } else if (this.n0 != null) {
            K(0, null);
            K(1, null);
            K(2, null);
            K(3, null);
            this.F0 = this.d0;
            this.D0 = this.n0;
            this.C0 = true;
            this.E0 = null;
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                K(i2, null);
            }
            this.F0 = null;
        }
        Drawable drawable2 = this.n0;
        if (drawable2 instanceof ah9) {
            l48 l48Var = (l48) ((ah9) drawable2);
            ot3.q(l48Var.r.K1).v(l48Var);
            l48Var.n = null;
            l48Var.r = null;
        }
        if (drawable instanceof qm) {
            qm qmVar = (qm) drawable;
            if (this.x1) {
                qmVar.a(this);
            }
        } else if (drawable instanceof fn) {
            fn fnVar = (fn) drawable;
            View view = this.e;
            if (fnVar.q0 == null) {
                fnVar.q0 = new WeakReference(view);
            }
            if (this.x1) {
                fnVar.e(this);
            }
            boolean z2 = this.w0 || fnVar.o0;
            if (!fnVar.o0) {
                fnVar.u0 = z2;
            }
            if (this.u0 && this.E == 0) {
                fnVar.j();
            }
            boolean z3 = this.x0;
            fnVar.E = z3;
            if (z3) {
                fnVar.x(false);
            }
        } else if (drawable instanceof cd9) {
            cd9 cd9Var = (cd9) drawable;
            if (this.x1) {
                cd9Var.H0.add(this);
            }
            cd9Var.F = this.t0;
            if (this.v0 && (!cd9Var.v() || this.E == 0)) {
                cd9Var.start();
            }
            cd9Var.F(true);
        }
        this.d0 = null;
        this.c0 = null;
        this.a1.setShader(null);
        s0(drawable);
        w0(drawable);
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
        mu5 mu5Var = this.F;
        if (mu5Var != null) {
            mu5Var.a = null;
            mu5Var.c = null;
            mu5Var.e = null;
            mu5Var.g = null;
        }
        ku5 ku5Var = this.h1;
        if (ku5Var != null) {
            ku5Var.w(this, (this.b0 == null && this.n0 == null) ? false : true, true, false);
        }
        invalidate();
        if (this.V0 && this.B0 && this.D0 != null) {
            this.i1 = 0.0f;
            System.currentTimeMillis();
            if (this.b0 == null && this.n0 == null) {
                z = false;
            }
            this.m1 = z;
        }
    }

    public final void f() {
        for (int i = 0; i < 4; i++) {
            K(i, null);
        }
        fu5.z().d(this, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00b3, code lost:
    
        if ((r9 instanceof oy3) == false) goto L176;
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
        fn l;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        boolean z2;
        ku5 ku5Var;
        boolean z3;
        if (drawable != null && str != null && this.q0 == i2) {
            if (i == 0) {
                if (str.equals(this.R)) {
                    ku5 ku5Var2 = this.h1;
                    if (ku5Var2 != null) {
                        ku5Var2.G(i, drawable);
                    }
                    if (drawable instanceof fn) {
                        fn fnVar = (fn) drawable;
                        fnVar.C(this.q1, this.r1);
                        if (fnVar.o0) {
                            fu5.z().D(this.R);
                        }
                        if (this.y1) {
                            z3 = !fnVar.s();
                            this.T = drawable;
                            if (drawable instanceof la4) {
                            }
                            w0(drawable);
                            if (z3) {
                            }
                            this.i1 = 1.0f;
                            this.j1 = 1.0f;
                            ku5Var = this.h1;
                            if (ku5Var != null) {
                            }
                            if (!(drawable instanceof qm)) {
                            }
                            invalidate();
                            return true;
                        }
                        z3 = true;
                        this.T = drawable;
                        if (drawable instanceof la4) {
                        }
                        w0(drawable);
                        if (z3) {
                        }
                        this.i1 = 1.0f;
                        this.j1 = 1.0f;
                        ku5Var = this.h1;
                        if (ku5Var != null) {
                        }
                        if (!(drawable instanceof qm)) {
                        }
                        invalidate();
                        return true;
                    }
                    fu5.z().D(this.R);
                    if (this.y1 && (drawable == this.T || this.i1 < 1.0f)) {
                        z3 = false;
                        this.T = drawable;
                        if (drawable instanceof la4) {
                            la4 la4Var = (la4) drawable;
                            this.V = la4Var.b;
                            this.W = la4Var.a;
                        }
                        w0(drawable);
                        if (z3 || !this.R0 || (((z || this.T0) && !this.V0) || this.s1 == 0)) {
                            this.i1 = 1.0f;
                            this.j1 = 1.0f;
                        } else {
                            Drawable drawable5 = this.k0;
                            if (!(drawable5 instanceof cd9) || !((cd9) drawable5).q()) {
                                Drawable drawable6 = this.k0;
                                if (!(drawable6 instanceof fn) || !((fn) drawable6).s()) {
                                    if (this.T instanceof cd9) {
                                        Drawable drawable7 = this.n0;
                                        if (!(drawable7 instanceof gi6)) {
                                            if (!(drawable7 instanceof tsb)) {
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
                                        System.currentTimeMillis();
                                        this.m1 = (this.D0 == null && this.b0 == null && this.n0 == null) ? false : true;
                                    }
                                }
                            }
                        }
                        ku5Var = this.h1;
                        if (ku5Var != null) {
                            Drawable drawable9 = this.T;
                            ku5Var.w(this, (drawable9 == null && this.b0 == null && this.n0 == null && this.k0 == null) ? false : true, drawable9 == null && this.k0 == null, z);
                        }
                        if (!(drawable instanceof qm)) {
                            qm qmVar = (qm) drawable;
                            if (this.x1) {
                                qmVar.a(this);
                            }
                        } else if (drawable instanceof fn) {
                            fn fnVar2 = (fn) drawable;
                            boolean z4 = this.w0;
                            if (!fnVar2.o0) {
                                fnVar2.u0 = z4;
                            }
                            if (this.x1) {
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
                        } else if (drawable instanceof cd9) {
                            cd9 cd9Var = (cd9) drawable;
                            if (this.x1) {
                                cd9Var.H0.add(this);
                            }
                            if (this.v0 && (!cd9Var.v() || this.E == 0)) {
                                cd9Var.start();
                            }
                            cd9Var.F(true);
                            cd9Var.G(this.y0);
                            cd9Var.M = this.z0;
                            cd9Var.D0 = this.b;
                            this.A0 = false;
                        }
                        invalidate();
                        return true;
                    }
                    z3 = true;
                    this.T = drawable;
                    if (drawable instanceof la4) {
                    }
                    w0(drawable);
                    if (z3) {
                    }
                    this.i1 = 1.0f;
                    this.j1 = 1.0f;
                    ku5Var = this.h1;
                    if (ku5Var != null) {
                    }
                    if (!(drawable instanceof qm)) {
                    }
                    invalidate();
                    return true;
                }
            } else {
                if (i != 3) {
                    if (i == 1) {
                        if (this.b0 == null && ((this.T0 || (((l = l()) == null || !l.s()) && (((drawable2 = this.T) == null || (drawable2 instanceof fn)) && ((drawable3 = this.k0) == null || (drawable3 instanceof fn))))) && str.equals(this.Z))) {
                            ku5 ku5Var3 = this.h1;
                            if (ku5Var3 != null) {
                                ku5Var3.G(i, drawable);
                            }
                            fu5.z().D(this.Z);
                            this.b0 = drawable;
                            if (drawable instanceof la4) {
                                la4 la4Var2 = (la4) drawable;
                                this.e0 = la4Var2.b;
                                this.f0 = la4Var2.a;
                            }
                            w0(drawable);
                            if (z || this.k1 == 2) {
                                this.i1 = 1.0f;
                                this.j1 = 1.0f;
                            } else {
                                Object obj = this.h;
                                if ((obj instanceof fc7) && ((fc7) obj).q4() && ((fc7) this.h).x4()) {
                                    this.i1 = 1.0f;
                                    this.j1 = 1.0f;
                                } else {
                                    this.i1 = 0.0f;
                                    this.j1 = 1.0f;
                                    System.currentTimeMillis();
                                    this.m1 = this.n0 != null;
                                }
                            }
                        }
                    }
                    ku5Var = this.h1;
                    if (ku5Var != null) {
                    }
                    if (!(drawable instanceof qm)) {
                    }
                    invalidate();
                    return true;
                }
                if (str.equals(this.i0)) {
                    ku5 ku5Var4 = this.h1;
                    if (ku5Var4 != null) {
                        ku5Var4.G(i, drawable);
                    }
                    if (drawable instanceof fn) {
                        fn fnVar3 = (fn) drawable;
                        fnVar3.C(this.q1, this.r1);
                        if (fnVar3.o0) {
                            fu5.z().D(this.i0);
                        }
                        if (this.y1 && (((z2 = (drawable4 = this.b0) instanceof fn)) || (this.T instanceof fn))) {
                            fnVar3.y(z2 ? ((fn) drawable4).c : 0L, true, true);
                        }
                    } else {
                        fu5.z().D(this.i0);
                    }
                    this.k0 = drawable;
                    w0(drawable);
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
                                System.currentTimeMillis();
                                this.m1 = (this.D0 == null && this.b0 == null && this.n0 == null) ? false : true;
                            }
                        }
                    }
                    ku5Var = this.h1;
                    if (ku5Var != null) {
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
        if (imageReceiver.H != null && imageReceiver.R != null) {
            canvas3.save();
            float f6 = imageReceiver.L0;
            float f7 = imageReceiver.M0;
            canvas3.clipRect(f6, f7, imageReceiver.N0 + f6, imageReceiver.O0 + f7);
            canvas3.drawColor(-16777216);
        }
        try {
            fn l = imageReceiver.l();
            cd9 x = imageReceiver.x();
            int[] iArr3 = imageReceiver.X0;
            drawable = imageReceiver.k0;
            BitmapShader bitmapShader8 = imageReceiver.l0;
            drawable2 = imageReceiver.T;
            BitmapShader bitmapShader9 = imageReceiver.U;
            drawable3 = imageReceiver.b0;
            bitmapShader = imageReceiver.c0;
            BitmapShader bitmapShader10 = imageReceiver.d0;
            z3 = imageReceiver.C0;
            drawable4 = imageReceiver.D0;
            drawable5 = imageReceiver.n0;
            f = imageReceiver.i1;
            f2 = imageReceiver.j1;
            bitmapShader2 = imageReceiver.F0;
            f3 = imageReceiver.e1;
            z4 = ((l == null || l.s()) && (x == null || x.q())) ? false : true;
            try {
                int[] iArr4 = !imageReceiver.W0 ? null : iArr3;
                if (l != null) {
                    l.B(iArr4);
                }
                if (!z4 && !imageReceiver.A0) {
                    imageReceiver.A0 = true;
                    ku5 ku5Var = imageReceiver.h1;
                    if (ku5Var != null) {
                        ku5Var.o(imageReceiver);
                    }
                }
                boolean z8 = imageReceiver.T0;
                if (!z8 && !imageReceiver.U0 && drawable != null && !z4) {
                    i2 = imageReceiver.V;
                    bitmapShader4 = bitmapShader8;
                    bitmapShader3 = bitmapShader10;
                    i3 = imageReceiver.W;
                    drawable6 = drawable;
                } else if (!z8 && drawable2 != null && (!z4 || drawable != null)) {
                    bitmapShader4 = bitmapShader9;
                    bitmapShader3 = bitmapShader10;
                    z4 = false;
                    i2 = imageReceiver.V;
                    i3 = imageReceiver.W;
                    drawable6 = drawable2;
                } else if (drawable4 != null && !z3) {
                    i2 = imageReceiver.V;
                    bitmapShader3 = bitmapShader10;
                    bitmapShader4 = bitmapShader2;
                    i3 = imageReceiver.W;
                    drawable6 = drawable4;
                } else if (drawable3 != null) {
                    i2 = imageReceiver.e0;
                    bitmapShader3 = bitmapShader10;
                    bitmapShader4 = bitmapShader;
                    i3 = imageReceiver.f0;
                    drawable6 = drawable3;
                } else if (drawable5 instanceof BitmapDrawable) {
                    if (imageReceiver.m0 && bitmapShader10 == null) {
                        imageReceiver.w0(drawable5);
                        bitmapShader3 = imageReceiver.d0;
                    } else {
                        bitmapShader3 = bitmapShader10;
                    }
                    i2 = imageReceiver.e0;
                    i3 = imageReceiver.f0;
                    bitmapShader4 = bitmapShader3;
                    drawable6 = drawable5;
                } else {
                    bitmapShader3 = bitmapShader10;
                    drawable6 = null;
                    bitmapShader4 = null;
                    i2 = 0;
                    i3 = 0;
                }
                float f8 = imageReceiver.n1;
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
            if (imageReceiver.k1 != 0) {
                if (f2 == 1.0f || (!(drawable6 == drawable2 || drawable6 == drawable) || drawable5 == null)) {
                    z6 = z3;
                    iArr2 = iArr;
                    f5 = f4;
                    bitmapShader5 = bitmapShader;
                    z5 = z4;
                    drawable8 = drawable6;
                } else {
                    if (imageReceiver.m0 && bitmapShader3 == null) {
                        imageReceiver.w0(drawable5);
                        bitmapShader3 = imageReceiver.d0;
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
                    zf4.g(e, z);
                    if (imageReceiver.H != null) {
                    }
                    if (z2) {
                    }
                    return z2;
                }
                if (!imageReceiver.m1) {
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
                                        int f9 = ((drawable5 instanceof tsb) || (drawable5 instanceof oy3)) ? (int) ho4.f(1.0f, f5, f3, 255.0f) : (int) (f3 * f2 * 255.0f);
                                        drawable9 = drawable11;
                                        canvas2 = canvas;
                                        imageReceiver.i(canvas2, drawable5, f9, bitmapShader7, imageReceiver.e0, imageReceiver.f0);
                                        if (f9 != 255 && (drawable5 instanceof oy3)) {
                                            drawable5.setAlpha(xw7.d4);
                                        }
                                    }
                                } else {
                                    if (drawable5 != null) {
                                        if (imageReceiver.m0 && bitmapShader3 == null) {
                                            imageReceiver.w0(drawable5);
                                            bitmapShader6 = imageReceiver.d0;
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
                                    if (imageReceiver.m0 && bitmapShader3 == null) {
                                        imageReceiver.w0(drawable5);
                                        bitmapShader6 = imageReceiver.d0;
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
                                zf4.g(e, z);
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
                                vob vobVar = (vob) ((ju5) imageReceiver.c.get(i));
                                ArrayList arrayList = vobVar.a;
                                if (arrayList != null) {
                                    float alpha = imageReceiver.getAlpha();
                                    float q = imageReceiver.q();
                                    float r = imageReceiver.r();
                                    float f10 = imageReceiver.N0;
                                    vobVar.d = f10;
                                    float f11 = (16.0f * f10) / 9.0f;
                                    vobVar.e = f11;
                                    vobVar.b = q - (f10 / 2.0f);
                                    vobVar.c = r - (f11 / 2.0f);
                                    canvas3.save();
                                    canvas3.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.v(), imageReceiver.w());
                                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                        ((rob) arrayList.get(i6)).a(canvas3, alpha);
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
                if (imageReceiver.n1 <= 0.0f || f5 >= 1.0f || !z6) {
                    z7 = false;
                } else {
                    canvas2.save();
                    imageReceiver.d1.rewind();
                    RectF rectF = bm.P;
                    float f12 = imageReceiver.L0;
                    float f13 = imageReceiver.M0;
                    rectF.set(f12, f13, imageReceiver.N0 + f12, imageReceiver.O0 + f13);
                    int i7 = 0;
                    while (true) {
                        int length = iArr2.length;
                        fArr = I1;
                        if (i7 >= length) {
                            break;
                        }
                        int i8 = i7 << 1;
                        float f14 = iArr2[i7];
                        fArr[i8] = f14;
                        fArr[i8 + 1] = f14;
                        i7++;
                    }
                    imageReceiver.d1.addRoundRect(bm.P, fArr, Path.Direction.CW);
                    canvas2.clipPath(imageReceiver.d1);
                    float interpolation = ((1.0f - a73.i.getInterpolation(f)) * imageReceiver.n1) + 1.0f;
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
            imageReceiver.d(z5 && imageReceiver.m1);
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
                if (imageReceiver.H != null) {
                    canvas3.restore();
                }
                if (z2) {
                    while (i < imageReceiver.c.size()) {
                    }
                }
                return z2;
            }
            if (drawable5 instanceof vqc) {
                ((vqc) drawable5).e = imageReceiver;
            }
            canvas3 = canvas;
            imageReceiver.i(canvas3, drawable5, (int) (f3 * 255.0f), null, imageReceiver.e0, imageReceiver.f0);
            imageReceiver.d(z5);
        }
        z2 = true;
        if (drawable7 == null) {
        }
        if (imageReceiver.H != null) {
        }
        if (z2) {
        }
        return z2;
    }

    public final void g0(float f, float f2, float f3, float f4) {
        this.L0 = f;
        this.M0 = f2;
        this.N0 = f3;
        this.O0 = f4;
    }

    public float getAlpha() {
        return this.e1;
    }

    public final void h(Canvas canvas, BitmapDrawable bitmapDrawable, int i) {
        bitmapDrawable.setAlpha(i);
        if (bitmapDrawable instanceof cd9) {
            ((cd9) bitmapDrawable).m(canvas, null, this.s);
        } else if (bitmapDrawable instanceof fn) {
            ((fn) bitmapDrawable).l(canvas, this.s);
        } else {
            bitmapDrawable.draw(canvas);
        }
    }

    public final void h0(Rect rect) {
        if (rect != null) {
            this.L0 = rect.left;
            this.M0 = rect.top;
            this.N0 = rect.width();
            this.O0 = rect.height();
        }
    }

    public final void i(Canvas canvas, Drawable drawable, int i, BitmapShader bitmapShader, int i2, int i3) {
        if (this.f1 == 0) {
            float f = this.t1;
            if (f != 0.0f) {
                float f2 = f - 0.10666667f;
                this.t1 = f2;
                if (f2 < 0.0f) {
                    this.t1 = 0.0f;
                }
                invalidate();
            }
        }
        int i4 = this.f1;
        if (i4 != 0) {
            this.t1 = 1.0f;
            this.u1 = i4;
        }
        float f3 = this.t1;
        if (f3 == 0.0f || f3 == 1.0f) {
            j(canvas, drawable, i, bitmapShader, i2, i3, i4);
        } else {
            j(canvas, drawable, i, bitmapShader, i2, i3, i4);
            j(canvas, drawable, (int) (i * this.t1), bitmapShader, i2, i3, this.u1);
        }
    }

    public final void i0(RectF rectF) {
        if (rectF != null) {
            this.L0 = rectF.left;
            this.M0 = rectF.top;
            this.N0 = rectF.width();
            this.O0 = rectF.height();
        }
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

    /* JADX WARN: Removed duplicated region for block: B:108:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(Canvas canvas, Drawable drawable, int i, BitmapShader bitmapShader, int i2, int i3, int i4) {
        tsb tsbVar;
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
        float f7 = this.L0;
        float f8 = this.M0;
        float f9 = this.O0;
        float f10 = this.N0;
        ColorFilter colorFilter2 = this.o1;
        int[] iArr = !this.W0 ? null : this.X0;
        boolean z5 = drawable instanceof BitmapDrawable;
        RectF rectF = this.Q0;
        if (!z5) {
            if (this.S0) {
                int intrinsicWidth2 = drawable.getIntrinsicWidth();
                int intrinsicHeight2 = drawable.getIntrinsicHeight();
                float f11 = this.P0 * 2.0f;
                float max = Math.max(f10 == 0.0f ? 1.0f : intrinsicWidth2 / (f10 - f11), f9 == 0.0f ? 1.0f : intrinsicHeight2 / (f9 - f11));
                float f12 = (int) (intrinsicWidth2 / max);
                float f13 = (int) (intrinsicHeight2 / max);
                rectF.set(xr1.y(f10, f12, 2.0f, f7), xr1.y(f9, f13, 2.0f, f8), ho4.w(f10, f12, 2.0f, f7), ho4.w(f9, f13, 2.0f, f8));
            } else {
                rectF.set(f7, f8, f7 + f10, f8 + f9);
            }
            drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            if (!this.R0 || canvas == null) {
                return;
            }
            if (drawable instanceof tsb) {
                tsbVar = (tsb) drawable;
                tsbVar.j = this;
            } else {
                if (drawable instanceof tl2) {
                    Drawable drawable2 = ((tl2) drawable).a;
                    if (drawable2 instanceof tsb) {
                        tsbVar = (tsb) drawable2;
                        tsbVar.j = this;
                    }
                }
                tsbVar = null;
            }
            if (colorFilter2 != null) {
                drawable.setColorFilter(colorFilter2);
            }
            try {
                drawable.setAlpha(i);
                drawable.draw(canvas);
            } catch (Exception e) {
                zf4.g(e, true);
            }
            if (tsbVar != null) {
                tsbVar.j = null;
                return;
            }
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        int[] iArr2 = iArr;
        boolean z6 = drawable instanceof cd9;
        if (z6) {
            ((cd9) drawable).a = this.A1;
        } else if (drawable instanceof fn) {
            ((fn) drawable).a = this.A1;
        }
        Paint paint = this.a1;
        Paint paint2 = bitmapShader != null ? paint : bitmapDrawable.getPaint();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            Object obj = this.G;
            if (obj == null || this.I != null) {
                colorFilter = null;
                paint2.setBlendMode(null);
                if (paint2 != null || paint2.getColorFilter() == null) {
                    if (i4 != 0) {
                        if (i4 == 1) {
                            ColorFilter colorFilter3 = G1;
                            if (bitmapShader != null) {
                                paint.setColorFilter(colorFilter3);
                            } else {
                                bitmapDrawable.setColorFilter(colorFilter3);
                            }
                        } else {
                            ColorFilter colorFilter4 = H1;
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
                    } else if (this.n0 != drawable) {
                        bitmapDrawable.setColorFilter(colorFilter);
                    }
                }
                if (colorFilter2 != null && this.I == null) {
                    if (bitmapShader == null) {
                        paint.setColorFilter(colorFilter2);
                    } else {
                        bitmapDrawable.setColorFilter(colorFilter2);
                    }
                }
                z = bitmapDrawable instanceof fn;
                if (!z || (bitmapDrawable instanceof cd9)) {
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
                    z3 = bitmapDrawable instanceof lu5;
                }
                float f14 = this.P0 * 2.0f;
                z4 = z3;
                float f15 = f10 - f14;
                float f16 = f9 - f14;
                float f17 = f10 != 0.0f ? 1.0f : intrinsicHeight / f15;
                float f18 = f9 != 0.0f ? 1.0f : intrinsicWidth / f16;
                if (z4) {
                    f17 /= 1.2f;
                    f18 /= 1.2f;
                }
                float f19 = f17;
                float f20 = f18;
                boolean z7 = this.S0;
                if (bitmapShader == null) {
                    float[] fArr = I1;
                    RectF rectF2 = this.b1;
                    Matrix matrix = this.c1;
                    if (z7) {
                        float max2 = Math.max(f19, f20);
                        float f21 = (int) (intrinsicHeight / max2);
                        float f22 = (int) (intrinsicWidth / max2);
                        rectF.set(xr1.y(f10, f21, 2.0f, f7), xr1.y(f9, f22, 2.0f, f8), ho4.w(f10, f21, 2.0f, f7), ho4.w(f9, f22, 2.0f, f8));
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
                            float f23 = 1.0f / max2;
                            matrix.preScale(f23, f23);
                            bitmapShader.setLocalMatrix(matrix);
                            paint.setShader(bitmapShader);
                            paint.setAlpha(i);
                            rectF2.set(rectF);
                            if (!this.Y0 || !this.W0) {
                                for (int i8 = 0; i8 < iArr2.length; i8++) {
                                    int i9 = i8 << 1;
                                    float f24 = iArr2[i8];
                                    fArr[i9] = f24;
                                    fArr[i9 + 1] = f24;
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
                                        float f25 = i10;
                                        canvas.drawRoundRect(rectF2, f25, f25, paint);
                                    }
                                } catch (Exception e2) {
                                    I(bitmapDrawable);
                                    zf4.g(e2, true);
                                }
                            }
                        }
                    } else {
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
                        float min = 1.0f / Math.min(f19, f20);
                        float f26 = this.P0;
                        rectF2.set(f7 + f26, f8 + f26, (f7 + f10) - f26, (f8 + f9) - f26);
                        if (Math.abs(f19 - f20) > 5.0E-4f) {
                            float f27 = intrinsicHeight / f20;
                            if (f27 > f15) {
                                float f28 = (int) f27;
                                f6 = f15;
                                rectF.set(ho4.y(f28, f6, 2.0f, f7), f8, ho4.w(f28, f6, 2.0f, f7), f8 + f16);
                                f5 = f16;
                            } else {
                                f6 = f15;
                                float f29 = (int) (intrinsicWidth / f19);
                                f5 = f16;
                                rectF.set(f7, ho4.y(f29, f5, 2.0f, f8), f7 + f6, ho4.w(f29, f5, 2.0f, f8));
                            }
                        } else {
                            f5 = f16;
                            f6 = f15;
                            rectF.set(f7, f8, f7 + f6, f8 + f5);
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
                            if (this.p1) {
                                float f32 = ((bm.x << 1) + f6) / f6;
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
                                float f33 = f10 == 0.0f ? 1.0f : width / f6;
                                float f34 = f9 == 0.0f ? 1.0f : height / f5;
                                if (Math.abs(f33 - f34) > 5.0E-4f) {
                                    float f35 = width / f34;
                                    if (f35 > f6) {
                                        width = (int) f35;
                                        float f36 = width;
                                        rectF.set(ho4.y(f36, f6, 2.0f, f7), f8, ho4.w(f36, f6, 2.0f, f7), f8 + f5);
                                    } else {
                                        height = (int) (height / f33);
                                        float f37 = height;
                                        rectF.set(f7, ho4.y(f37, f5, 2.0f, f8), f7 + f6, ho4.w(f37, f5, 2.0f, f8));
                                    }
                                } else {
                                    rectF.set(f7, f8, f7 + f6, f8 + f5);
                                }
                                float min2 = 1.0f / Math.min(f10 == 0.0f ? 1.0f : width / f6, f9 == 0.0f ? 1.0f : height / f5);
                                matrix.reset();
                                float f38 = rectF.left;
                                float f39 = this.P0;
                                matrix.setTranslate(f38 + f39, rectF.top + f39);
                                matrix.preScale(min2, min2);
                                this.I.setLocalMatrix(matrix);
                            }
                            paint.setAlpha(i);
                            if (!this.Y0 || !this.W0) {
                                for (int i11 = 0; i11 < iArr2.length; i11++) {
                                    int i12 = i11 << 1;
                                    float f40 = iArr2[i11];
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
                                    int i13 = iArr2[0];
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
                                } catch (Exception e3) {
                                    I(bitmapDrawable);
                                    zf4.g(e3, true);
                                }
                            }
                        }
                    }
                } else if (z7) {
                    float max3 = Math.max(f19, f20);
                    canvas.save();
                    float f42 = (int) (intrinsicHeight / max3);
                    float f43 = (int) (intrinsicWidth / max3);
                    rectF.set(xr1.y(f10, f42, 2.0f, f7), xr1.y(f9, f43, 2.0f, f8), ho4.w(f10, f42, 2.0f, f7), ho4.w(f9, f43, 2.0f, f8));
                    bitmapDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    if (z2) {
                        ((fn) bitmapDrawable).z(rectF.left, rectF.top, rectF.width(), rectF.height());
                    }
                    if (this.R0) {
                        try {
                            bitmapDrawable.setAlpha(i);
                            h(canvas, bitmapDrawable, i);
                        } catch (Exception e4) {
                            I(bitmapDrawable);
                            zf4.g(e4, true);
                        }
                    }
                    canvas.restore();
                } else if (canvas != null) {
                    if (Math.abs(f19 - f20) > 1.0E-5f) {
                        canvas.save();
                        if (this.B1) {
                            f2 = f19;
                            canvas.clipRect(f7, f8, f7 + f10, f8 + f9);
                        } else {
                            f2 = f19;
                        }
                        if (i3 == 1) {
                            f4 = 2.0f;
                            f3 = f20;
                            canvas.scale(-1.0f, 1.0f, f10 / 2.0f, f9 / 2.0f);
                        } else {
                            f3 = f20;
                            f4 = 2.0f;
                            if (i3 == 2) {
                                canvas.scale(1.0f, -1.0f, f10 / 2.0f, f9 / 2.0f);
                            }
                        }
                        int i14 = i2 % 360;
                        if (i14 != 0) {
                            if (this.g1) {
                                canvas.rotate(i2, f10 / f4, f9 / f4);
                            } else {
                                canvas.rotate(i2, 0.0f, 0.0f);
                            }
                        }
                        float f44 = intrinsicHeight / f3;
                        if (f44 > f10) {
                            float f45 = (int) f44;
                            rectF.set(ho4.y(f45, f10, 2.0f, f7), f8, ho4.w(f45, f10, 2.0f, f7), f8 + f9);
                        } else {
                            float f46 = (int) (intrinsicWidth / f2);
                            rectF.set(f7, ho4.y(f46, f9, 2.0f, f8), f7 + f10, ho4.w(f46, f9, 2.0f, f8));
                        }
                        if (z2) {
                            ((fn) bitmapDrawable).z(f7, f8, f10, f9);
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
                        if (this.R0) {
                            if (i6 >= 29) {
                                try {
                                    if (this.G != null) {
                                        bitmapDrawable.getPaint().setBlendMode(ad5.e(this.G));
                                    } else {
                                        bitmapDrawable.getPaint().setBlendMode(null);
                                    }
                                } catch (Exception e5) {
                                    I(bitmapDrawable);
                                    zf4.g(e5, true);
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
                            if (this.g1) {
                                canvas.rotate(i2, f10 / f, f9 / f);
                            } else {
                                canvas.rotate(i2, 0.0f, 0.0f);
                            }
                        }
                        rectF.set(f7, f8, f7 + f10, f8 + f9);
                        if (this.p1) {
                            float f47 = -bm.x;
                            rectF.inset(f47, f47);
                        }
                        if (z2) {
                            ((fn) bitmapDrawable).z(f7, f8, f10, f9);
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
                        if (this.R0) {
                            if (i6 >= 29) {
                                try {
                                    if (this.G != null) {
                                        bitmapDrawable.getPaint().setBlendMode(ad5.e(this.G));
                                    } else {
                                        bitmapDrawable.getPaint().setBlendMode(null);
                                    }
                                } catch (Exception e6) {
                                    I(bitmapDrawable);
                                    zf4.g(e6, true);
                                }
                            }
                            h(canvas, bitmapDrawable, i);
                        }
                        canvas.restore();
                    }
                }
                if (!z6) {
                    ((cd9) drawable).a = false;
                    return;
                } else {
                    if (drawable instanceof fn) {
                        ((fn) drawable).a = false;
                        return;
                    }
                    return;
                }
            }
            paint2.setBlendMode(ad5.e(obj));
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
        float f142 = this.P0 * 2.0f;
        z4 = z3;
        float f152 = f10 - f142;
        float f162 = f9 - f142;
        float f172 = f10 != 0.0f ? 1.0f : intrinsicHeight / f152;
        if (f9 != 0.0f) {
        }
        if (z4) {
        }
        float f192 = f172;
        float f202 = f18;
        boolean z72 = this.S0;
        if (bitmapShader == null) {
        }
        if (!z6) {
        }
    }

    public final void j0(int i) {
        this.N0 = i;
    }

    public final qm k() {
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

    public final void k0(int i) {
        this.x = i;
        if (this.x1) {
            this.E = xw7.e().p & (~this.x);
        }
    }

    public final fn l() {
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

    public final void l0(long j, long j2) {
        this.q1 = j;
        this.r1 = j2;
        Drawable drawable = this.k0;
        if (drawable instanceof fn) {
            ((fn) drawable).C(j, j2);
        }
    }

    public final Bitmap m() {
        cd9 x = x();
        if (x != null && x.q()) {
            if (x.R != null) {
                return x.R;
            }
            if (x.S != null) {
                return x.S;
            }
            return null;
        }
        fn l = l();
        if (l != null && l.s()) {
            return l.m();
        }
        Drawable drawable = this.k0;
        if ((drawable instanceof BitmapDrawable) && !(drawable instanceof fn) && !(drawable instanceof cd9)) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Drawable drawable2 = this.T;
        if ((drawable2 instanceof BitmapDrawable) && !(drawable2 instanceof fn) && !(drawable instanceof cd9)) {
            return ((BitmapDrawable) drawable2).getBitmap();
        }
        Drawable drawable3 = this.b0;
        if ((drawable3 instanceof BitmapDrawable) && !(drawable3 instanceof fn) && !(drawable instanceof cd9)) {
            return ((BitmapDrawable) drawable3).getBitmap();
        }
        Drawable drawable4 = this.n0;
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
        this.e0 = i;
        this.V = i;
        this.f0 = i2;
        this.W = i2;
        this.g1 = z;
    }

    public final int n() {
        fn l = l();
        if (l != null) {
            int i = this.V;
            return (i % 360 == 0 || i % 360 == 180) ? l.getIntrinsicHeight() : l.getIntrinsicWidth();
        }
        cd9 x = x();
        if (x != null) {
            return x.c;
        }
        Bitmap m = m();
        if (m != null) {
            int i2 = this.V;
            return (i2 % 360 == 0 || i2 % 360 == 180) ? m.getHeight() : m.getWidth();
        }
        Drawable drawable = this.n0;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return 1;
    }

    public final void n0(View view) {
        this.e = view;
        fn l = l();
        if (l == null || !this.x1) {
            return;
        }
        View view2 = this.e;
        if (l.q0 == null) {
            l.q0 = new WeakReference(view2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final iu5 o() {
        Bitmap bitmap;
        String str;
        Bitmap bitmap2;
        String str2;
        fn l = l();
        cd9 x = x();
        int i = 0;
        if (x != null && x.q()) {
            bitmap = x.R != null ? x.R : x.S != null ? x.S : null;
        } else if (l == null || !l.s()) {
            Drawable drawable = this.k0;
            if (!(drawable instanceof BitmapDrawable) || (drawable instanceof fn) || (drawable instanceof cd9)) {
                Drawable drawable2 = this.T;
                if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof fn) || (drawable instanceof cd9)) {
                    Drawable drawable3 = this.b0;
                    if (!(drawable3 instanceof BitmapDrawable) || (drawable3 instanceof fn) || (drawable instanceof cd9)) {
                        Drawable drawable4 = this.n0;
                        if (!(drawable4 instanceof BitmapDrawable)) {
                            bitmap = null;
                            str = null;
                            if (bitmap != null) {
                                return new iu5(bitmap, str, i);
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
            bitmap = l.m();
            i = l.d[2];
            if (i != 0) {
                return new iu5(Bitmap.createBitmap(bitmap), null, i);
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
        fn l = l();
        if (l != null) {
            int i = this.V;
            return (i % 360 == 0 || i % 360 == 180) ? l.getIntrinsicWidth() : l.getIntrinsicHeight();
        }
        cd9 x = x();
        if (x != null) {
            return x.b;
        }
        Bitmap m = m();
        if (m != null) {
            int i2 = this.V;
            return (i2 % 360 == 0 || i2 % 360 == 180) ? m.getWidth() : m.getHeight();
        }
        Drawable drawable = this.n0;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return 1;
    }

    public final void p0(int i, int i2, int i3, int i4) {
        q0(new int[]{i, i2, i3, i4});
    }

    public final float q() {
        return (this.N0 / 2.0f) + this.L0;
    }

    public void q0(int[] iArr) {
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
                w0(drawable);
            }
            Drawable drawable2 = this.k0;
            if (drawable2 != null && this.l0 == null) {
                w0(drawable2);
            }
            Drawable drawable3 = this.b0;
            if (drawable3 != null) {
                w0(drawable3);
            }
            Drawable drawable4 = this.n0;
            if (drawable4 != null) {
                w0(drawable4);
            }
        }
    }

    public final float r() {
        return (this.O0 / 2.0f) + this.M0;
    }

    public final void r0() {
        if (!this.W0) {
            this.W0 = true;
            Drawable drawable = this.T;
            if (drawable != null && this.U == null) {
                w0(drawable);
            }
            Drawable drawable2 = this.k0;
            if (drawable2 != null && this.l0 == null) {
                w0(drawable2);
            }
            Drawable drawable3 = this.b0;
            if (drawable3 != null) {
                w0(drawable3);
            }
            Drawable drawable4 = this.n0;
            if (drawable4 != null) {
                w0(drawable4);
            }
        }
    }

    public final Drawable s() {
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(Drawable drawable) {
        jz jzVar;
        Drawable drawable2 = this.n0;
        if (drawable != drawable2) {
            if (!(drawable2 instanceof jz)) {
                jzVar = null;
            } else if (drawable2.equals(drawable)) {
                return;
            } else {
                jzVar = (jz) this.n0;
            }
            this.n0 = drawable;
            if (this.x1 && (drawable instanceof jz)) {
                ((jz) drawable).c(this);
            }
            if (!this.x1 || jzVar == null) {
                return;
            }
            jzVar.b(this);
        }
    }

    public void setAlpha(float f) {
        this.e1 = f;
    }

    public final iu5 t() {
        String str;
        Drawable drawable = this.k0;
        if (!(drawable instanceof BitmapDrawable) || (drawable instanceof fn) || (drawable instanceof cd9)) {
            Drawable drawable2 = this.T;
            if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof fn) || (drawable instanceof cd9)) {
                drawable2 = this.b0;
                if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof fn) || (drawable instanceof cd9)) {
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
        iu5 iu5Var = new iu5();
        iu5Var.d = drawable;
        iu5Var.a = str;
        iu5Var.e = 0;
        if (str != null) {
            fu5.z().D(iu5Var.a);
        }
        return iu5Var;
    }

    public final void t0(boolean z, boolean z2) {
        if (this.R0 != z) {
            this.R0 = z;
            if (z2) {
                invalidate();
                i69 i69Var = this.E1;
                if (i69Var != null) {
                    i69Var.run();
                }
            }
        }
    }

    public final float u() {
        float width;
        float height;
        int i = this.V % xw7.J2;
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

    public final void u0(boolean z) {
        fn l = l();
        if (l != null) {
            boolean z2 = this.w0;
            if (!l.o0) {
                l.u0 = z2;
            }
            l.start();
            return;
        }
        cd9 x = x();
        if (x == null || x.j0) {
            return;
        }
        x.D(z);
    }

    public final float v() {
        return this.L0 + this.N0;
    }

    public final void v0() {
        fn l = l();
        if (l != null) {
            l.stop();
            return;
        }
        cd9 x = x();
        if (x != null) {
            x.stop();
        }
    }

    public final float w() {
        return this.M0 + this.O0;
    }

    public final void w0(Drawable drawable) {
        if (drawable != null) {
            int[] y = y();
            if (!(drawable instanceof tl2)) {
                if (!(drawable instanceof BitmapDrawable) && !(drawable instanceof ad0)) {
                    P(drawable, null);
                    return;
                }
                if (drawable instanceof ad0) {
                    ((ad0) drawable).r = y[0];
                    return;
                }
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable instanceof cd9) {
                    return;
                }
                if (bitmapDrawable instanceof fn) {
                    ((fn) drawable).B(y);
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
            tl2 tl2Var = (tl2) drawable;
            float f = y[0];
            float f2 = y[1];
            float f3 = y[2];
            float f4 = y[3];
            float[] fArr = tl2Var.f;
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
            tl2Var.e = f > 0.0f || f2 > 0.0f || f3 > 0.0f || f4 > 0.0f;
            tl2Var.a();
        }
    }

    public final cd9 x() {
        Drawable drawable = this.k0;
        if (drawable instanceof cd9) {
            return (cd9) drawable;
        }
        Drawable drawable2 = this.T;
        if (drawable2 instanceof cd9) {
            return (cd9) drawable2;
        }
        Drawable drawable3 = this.b0;
        if (drawable3 instanceof cd9) {
            return (cd9) drawable3;
        }
        Drawable drawable4 = this.n0;
        if (drawable4 instanceof cd9) {
            return (cd9) drawable4;
        }
        return null;
    }

    public final int[] y() {
        if (this.W0) {
            return this.X0;
        }
        return null;
    }

    public final int z(int i) {
        return i == 1 ? this.a0 : i == 3 ? this.j0 : this.S;
    }
}
