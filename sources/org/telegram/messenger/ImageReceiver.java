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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ImageReceiver implements a38, xn {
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
    public t5f G1;
    public int H;
    public String H0;
    public rz5 H1;
    public vz5 I;
    public BitmapShader I0;
    public float I1;
    public Object J;
    public boolean J0;
    public int J1;
    public Bitmap K;
    public boolean K0;
    public BitmapShader L;
    public TLRPC.Document L0;
    public uc9 L1;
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
    public oz5 R;
    public float R0;
    public oz5 S;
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
    public oz5 a0;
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
    public oz5 j0;
    public boolean j1;
    public String k0;
    public tz5 k1;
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
    public final t55 K1 = new t55((Object) this, (byte) 16);
    public final Paint d1 = new Paint(3);
    public int d = mfe.w0;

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
        return (this.W == null && this.n0 == null && !(this.q0 instanceof jie)) ? false : true;
    }

    public final boolean E() {
        fo l = l();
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
            this.H = e38.e().p & (~this.x);
            boolean z = this.y;
            int i = e38.l1;
            if (!z) {
                t5f t5fVar = this.G1;
                if (t5fVar != null) {
                    t5fVar.a();
                    this.G1 = null;
                }
                t5f t5fVar2 = (t5f) new fx0(e38.e(), this).b;
                t5fVar2.b(e38.v4);
                t5fVar2.b(i);
                t5fVar2.b(e38.m1);
                this.G1 = t5fVar2;
            }
            if (N()) {
                return true;
            }
            qj9 x = x();
            if (x != null) {
                x.K0.add(this);
                x.I = this.w0;
                if (this.y0 && (!x.v() || this.H == 0)) {
                    x.start();
                }
            }
            fo l = l();
            if (l != null) {
                l.e(this);
                if (this.x0 && this.H == 0) {
                    l.j();
                    invalidate();
                }
            }
            pn k = k();
            if (k != null) {
                k.a(this);
            }
            if (e38.e().g()) {
                didReceivedNotification(i, this.d, 512);
            }
            Object obj = this.q0;
            if (obj instanceof o00) {
                ((o00) obj).c(this);
            }
            if (this.c != null) {
                for (int i2 = 0; i2 < this.c.size(); i2++) {
                    ((sz5) this.c.get(i2)).a(this);
                }
            }
        }
        return false;
    }

    public final void I(Drawable drawable) {
        if (drawable == this.n0 && this.l0 != null) {
            nz5.z().N(this.l0);
            this.l0 = null;
        } else if (drawable == this.W && this.U != null) {
            nz5.z().N(this.U);
            this.U = null;
        } else if (drawable == this.e0 && this.c0 != null) {
            nz5.z().N(this.c0);
            this.c0 = null;
        }
        X(this.j0, this.k0, this.S, this.T, this.a0, this.b0, this.e0, this.u0, this.r0, this.h, this.v0);
    }

    public final void J() {
        t5f t5fVar;
        if (this.A1) {
            this.A1 = false;
            oz5 oz5Var = this.S;
            if (oz5Var != null || this.j0 != null || this.a0 != null || this.q0 != null) {
                vz5 vz5Var = this.I;
                if (vz5Var == null) {
                    vz5Var = new vz5();
                    this.I = vz5Var;
                }
                vz5Var.e = this.j0;
                vz5Var.f = this.k0;
                vz5Var.a = oz5Var;
                vz5Var.b = this.T;
                vz5Var.c = this.a0;
                vz5Var.d = this.b0;
                vz5Var.g = this.q0;
                vz5Var.h = this.u0;
                vz5Var.k = this.r0;
                vz5Var.i = this.v0;
                vz5Var.j = this.h;
            }
            if (!this.y && (t5fVar = this.G1) != null) {
                t5fVar.a();
                this.G1 = null;
            }
            Object obj = this.q0;
            if (obj instanceof o00) {
                ((o00) obj).b(this);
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
            pn k = k();
            if (k != null) {
                k.n(this);
            }
            fo l = l();
            if (l != null) {
                l.v(this);
            }
            qj9 x = x();
            if (x != null) {
                x.B(this);
            }
            if (this.c != null) {
                for (int i = 0; i < this.c.size(); i++) {
                    ArrayList arrayList = ((jwb) ((sz5) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((fwb) arrayList.get(i2)).b(false);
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
        if (str2 != null && ((str2.startsWith("-") || str2.startsWith("strippedmessage-")) && (str3 = (String) nz5.z().t.get(str2)) != null)) {
            str2 = str3;
        }
        if (drawable instanceof qj9) {
            ((qj9) drawable).B(this);
        }
        if (drawable instanceof fo) {
            ((fo) drawable).v(this);
        }
        if (drawable instanceof pn) {
            ((pn) drawable).n(this);
        }
        if (str2 != null && ((str == null || !str.equals(str2)) && drawable != null)) {
            if (drawable instanceof qj9) {
                qj9 qj9Var = (qj9) drawable;
                boolean l = nz5.z().l(str2);
                if (!nz5.z().F(str2, true) && l) {
                    qj9Var.y(false);
                }
            } else if (drawable instanceof fo) {
                fo foVar = (fo) drawable;
                if (foVar.r0) {
                    boolean l2 = nz5.z().l(str2);
                    if (nz5.z().F(str2, true)) {
                        if (l2) {
                            foVar.stop();
                        }
                    } else if (l2) {
                        foVar.u();
                    }
                } else if (foVar.v0.isEmpty()) {
                    foVar.u();
                }
            } else if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                boolean l3 = nz5.z().l(str2);
                if (!nz5.z().F(str2, false) && l3) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bitmap);
                    an.B2(arrayList);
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
        qj9 x = x();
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
        vz5 vz5Var = this.I;
        if (vz5Var == null) {
            return false;
        }
        if (vz5Var.a == null && vz5Var.c == null && vz5Var.e == null && vz5Var.g == null) {
            return false;
        }
        this.I = null;
        Drawable drawable = vz5Var.g;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (!(bitmapDrawable instanceof qj9) && !(bitmapDrawable instanceof fo) && bitmapDrawable.getBitmap() != null && bitmapDrawable.getBitmap().isRecycled()) {
                vz5Var.g = null;
            }
        }
        X(vz5Var.e, vz5Var.f, vz5Var.a, vz5Var.b, vz5Var.c, vz5Var.d, vz5Var.g, vz5Var.h, vz5Var.k, vz5Var.j, vz5Var.i);
        vz5Var.a = null;
        vz5Var.c = null;
        vz5Var.e = null;
        vz5Var.g = null;
        this.I = vz5Var;
        qj9 x = x();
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
            qj9 x = x();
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
                nz5 z = nz5.z();
                z.s.b(new ck4((Object) z, (Object) this, (int) this.w, (byte) 3));
            }
        }
    }

    public final void S(TLObject tLObject, je0 je0Var) {
        T(tLObject, je0Var, null);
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
        oz5 oz5Var;
        BitmapDrawable bitmapDrawable;
        boolean z3;
        boolean z4;
        TLRPC.ChatPhoto chatPhoto;
        oz5 m;
        String str;
        BitmapDrawable bitmapDrawable2;
        TLRPC.VideoSize videoSize;
        TLRPC.UserFull c2;
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.UserFull c22;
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
        oz5 oz5Var2 = null;
        videoSize2 = null;
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            z3 = user.premium;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            if (userProfilePhoto != null) {
                bitmapDrawable2 = userProfilePhoto.strippedBitmap;
                z4 = userProfilePhoto.stripped_thumb != null;
                if (i == 3 && (c22 = kq7.w1(this.d).c2(user.id)) != null) {
                    TLRPC.Photo photo = user.photo.personal ? c22.personal_photo : c22.profile_photo;
                    if (photo != null) {
                        videoSize = hk4.U(photo);
                        if (videoSize == null && z) {
                            kq7.w1(this.d);
                            if (kq7.J2(user) && user.photo.has_video && il6.e(1024)) {
                                c2 = kq7.w1(this.d).c2(user.id);
                                if (c2 != null) {
                                    kq7.w1(this.d).k3(user, this.t0, false, null);
                                } else {
                                    TLRPC.Photo photo2 = user.photo.personal ? c2.personal_photo : c2.profile_photo;
                                    if (photo2 != null && (videoSize = hk4.U(photo2)) == null && (arrayList = photo2.video_sizes) != null && !arrayList.isEmpty()) {
                                        TLRPC.VideoSize z5 = hk4.z(100, arrayList);
                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                            TLRPC.VideoSize videoSize3 = arrayList.get(i2);
                                            if ("p".equals(videoSize3.type)) {
                                                z5 = videoSize3;
                                            }
                                            if ((videoSize3 instanceof TLRPC.TL_videoSizeEmojiMarkup) || (videoSize3 instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                                                videoSize = videoSize3;
                                            }
                                        }
                                        oz5Var2 = oz5.j(z5, photo2);
                                    }
                                }
                            }
                        }
                    }
                }
                videoSize = null;
                if (videoSize == null) {
                    kq7.w1(this.d);
                    if (kq7.J2(user)) {
                        c2 = kq7.w1(this.d).c2(user.id);
                        if (c2 != null) {
                        }
                    }
                }
            } else {
                bitmapDrawable2 = null;
                videoSize = null;
                z4 = false;
            }
            oz5Var = oz5Var2;
            bitmapDrawable = bitmapDrawable2;
            videoSize2 = videoSize;
        } else if (!(tLObject instanceof TLRPC.Chat) || (chatPhoto = ((TLRPC.Chat) tLObject).photo) == null) {
            oz5Var = null;
            bitmapDrawable = null;
            z3 = false;
            z4 = false;
        } else {
            bitmapDrawable = chatPhoto.strippedBitmap;
            z4 = chatPhoto.stripped_thumb != null;
            oz5Var = null;
            z3 = false;
        }
        if (videoSize2 != null && i != 0) {
            f0(new jie(videoSize2, z3, i));
            return;
        }
        int i3 = this.d;
        if (z2) {
            m = oz5.m(i3, 0, tLObject);
            str = "100_100";
        } else {
            m = oz5.m(i3, 1, tLObject);
            str = "50_50";
        }
        String str2 = str;
        oz5 oz5Var3 = m;
        if (oz5Var != null) {
            X(oz5Var, "avatar", oz5Var3, str2, null, null, bitmapDrawable, 0L, null, obj2, 0);
            this.F1 = 3;
            return;
        }
        Object obj3 = obj2;
        BitmapDrawable bitmapDrawable3 = bitmapDrawable;
        if (bitmapDrawable3 != null) {
            c0(oz5Var3, str2, bitmapDrawable3, null, obj3, 0);
        } else if (z4) {
            Z(oz5Var3, str2, oz5.m(this.d, 2, tLObject), "50_50_b", drawable, obj3, 0);
        } else {
            c0(oz5Var3, str2, drawable, null, obj3, 0);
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

    public final void W(int i, long j, oz5 oz5Var, oz5 oz5Var2, Object obj, String str, String str2, String str3) {
        Y(oz5Var, str, oz5Var2, str2, null, j, str3, obj, i);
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
    public final void X(oz5 oz5Var, String str, oz5 oz5Var2, String str2, oz5 oz5Var3, String str3, Drawable drawable, long j, String str4, Object obj, int i) {
        Paint paint;
        String str5;
        Paint paint2;
        String q;
        String str6;
        oz5 oz5Var4;
        String q2;
        boolean z;
        Bitmap bitmap;
        tz5 tz5Var;
        boolean z2;
        tz5 tz5Var2;
        String str7;
        vz5 vz5Var;
        oz5 oz5Var5;
        oz5 oz5Var6;
        oz5 oz5Var7;
        oz5 oz5Var8 = oz5Var;
        oz5 oz5Var9 = oz5Var2;
        if (this.C1 && !this.A1) {
            vz5 vz5Var2 = this.I;
            if (vz5Var2 == null) {
                vz5Var2 = new vz5();
                this.I = vz5Var2;
            }
            vz5Var2.e = oz5Var8;
            vz5Var2.f = str;
            vz5Var2.a = oz5Var9;
            vz5Var2.b = str2;
            vz5Var2.c = oz5Var3;
            vz5Var2.d = str3;
            vz5Var2.g = drawable;
            vz5Var2.h = j;
            vz5Var2.k = str4;
            vz5Var2.i = i;
            vz5Var2.j = obj;
            return;
        }
        if (this.s0) {
            return;
        }
        if (this.E0 && (vz5Var = this.I) != null && (((oz5Var5 = vz5Var.a) != null && (oz5Var5.v != null || oz5Var5.g != null)) || (((oz5Var6 = vz5Var.c) != null && (oz5Var6.v != null || oz5Var6.g != null)) || ((oz5Var7 = vz5Var.e) != null && (oz5Var7.v != null || oz5Var7.g != null))))) {
            N();
        }
        vz5 vz5Var3 = this.I;
        if (vz5Var3 != null) {
            vz5Var3.a = null;
            vz5Var3.c = null;
            vz5Var3.e = null;
            vz5Var3.g = null;
        }
        Paint paint3 = this.d1;
        if (oz5Var9 == null && oz5Var3 == null && oz5Var8 == null) {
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
            nz5.z().d(this, true);
            invalidate();
            tz5 tz5Var3 = this.k1;
            if (tz5Var3 != null) {
                Drawable drawable2 = this.W;
                tz5Var3.y(this, (drawable2 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : true, drawable2 == null && this.n0 == null, false);
                return;
            }
            return;
        }
        String q3 = oz5Var9 != null ? oz5Var9.q(obj, null, false) : null;
        if (q3 == null && oz5Var9 != null) {
            oz5Var9 = null;
        }
        this.F1 = Math.max(this.C0, 0);
        this.M0 = false;
        if (q3 == null && this.J0 && ((obj instanceof vh7) || this.L0 != null)) {
            TLRPC.Document document = this.L0;
            if (document == null) {
                document = ((vh7) obj).I0();
            }
            if (document != null && document.dc_id != 0) {
                paint = paint3;
                if (document.id != 0) {
                    q3 = "q_" + document.dc_id + "_" + document.id;
                    this.M0 = true;
                }
                str5 = q3;
                if (str5 != null && str2 != null) {
                    str5 = qz6.n(str5, "@", str2);
                }
                if (this.y1 == null) {
                    paint2 = paint;
                    str5 = w50.k(new StringBuilder(), this.y1, str5);
                } else {
                    paint2 = paint;
                }
                q = oz5Var8 == null ? oz5Var8.q(obj, null, false) : null;
                if (q == null && oz5Var8 != null) {
                    oz5Var8 = null;
                }
                if (q != null && str != null) {
                    q = qz6.n(q, "@", str);
                }
                if (this.y1 != null) {
                    q = w50.k(new StringBuilder(), this.y1, q);
                }
                if ((q == null && (str7 = this.U) != null && str7.equals(str5)) || ((str6 = this.l0) != null && str6.equals(q))) {
                    tz5Var2 = this.k1;
                    if (tz5Var2 != null) {
                        Drawable drawable3 = this.W;
                        tz5Var2.y(this, (drawable3 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : true, drawable3 == null && this.n0 == null, false);
                    }
                    if (!this.n) {
                        return;
                    }
                }
                oz5Var4 = this.R;
                if (oz5Var4 == null) {
                    oz5Var4 = oz5Var8 != null ? oz5Var8 : oz5Var9;
                }
                if (oz5Var4 == null) {
                    oz5Var4 = oz5Var3;
                }
                q2 = oz5Var3 != null ? oz5Var3.q(obj, oz5Var4, false) : null;
                if (q2 != null && str3 != null) {
                    q2 = qz6.n(q2, "@", str3);
                }
                if (this.E0) {
                    Object obj2 = this.h;
                    if (obj2 instanceof vh7) {
                        vh7 vh7Var = (vh7) obj2;
                        if (vh7Var.f2 != null && (vh7.q1(vh7Var) instanceof TLRPC.TL_messageMediaGeoLive)) {
                            vh7 vh7Var2 = (vh7) this.h;
                            vh7Var2.g2 = vh7Var2.f2;
                        }
                    }
                    Drawable drawable4 = this.n0;
                    if (drawable4 != null) {
                        if (drawable4 instanceof fo) {
                            ((fo) drawable4).stop();
                            ((fo) this.n0).v(this);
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
                this.S = oz5Var9;
                this.T = str2;
                this.U = str5;
                this.j0 = oz5Var8;
                this.k0 = str;
                this.l0 = q;
                this.a0 = oz5Var3;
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
                tz5Var = this.k1;
                if (tz5Var != null) {
                    Drawable drawable5 = this.W;
                    z2 = false;
                    tz5Var.y(this, (drawable5 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : z, (drawable5 == null && this.n0 == null) ? z : false, false);
                } else {
                    z2 = false;
                }
                nz5.z().J(this, this.a);
                invalidate();
                this.s1 = ((obj instanceof vh7) || !((vh7) obj).s4()) ? z2 : z;
            }
        }
        paint = paint3;
        str5 = q3;
        if (str5 != null) {
            str5 = qz6.n(str5, "@", str2);
        }
        if (this.y1 == null) {
        }
        if (oz5Var8 == null) {
        }
        if (q == null) {
            oz5Var8 = null;
        }
        if (q != null) {
            q = qz6.n(q, "@", str);
        }
        if (this.y1 != null) {
        }
        if (q == null) {
            tz5Var2 = this.k1;
            if (tz5Var2 != null) {
            }
            if (!this.n) {
            }
            oz5Var4 = this.R;
            if (oz5Var4 == null) {
            }
            if (oz5Var4 == null) {
            }
            if (oz5Var3 != null) {
            }
            if (q2 != null) {
                q2 = qz6.n(q2, "@", str3);
            }
            if (this.E0) {
            }
            this.S = oz5Var9;
            this.T = str2;
            this.U = str5;
            this.j0 = oz5Var8;
            this.k0 = str;
            this.l0 = q;
            this.a0 = oz5Var3;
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
            tz5Var = this.k1;
            if (tz5Var != null) {
            }
            nz5.z().J(this, this.a);
            invalidate();
            this.s1 = ((obj instanceof vh7) || !((vh7) obj).s4()) ? z2 : z;
        }
        tz5Var2 = this.k1;
        if (tz5Var2 != null) {
        }
        if (!this.n) {
        }
        oz5Var4 = this.R;
        if (oz5Var4 == null) {
        }
        if (oz5Var4 == null) {
        }
        if (oz5Var3 != null) {
        }
        if (q2 != null) {
        }
        if (this.E0) {
        }
        this.S = oz5Var9;
        this.T = str2;
        this.U = str5;
        this.j0 = oz5Var8;
        this.k0 = str;
        this.l0 = q;
        this.a0 = oz5Var3;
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
        tz5Var = this.k1;
        if (tz5Var != null) {
        }
        nz5.z().J(this, this.a);
        invalidate();
        this.s1 = ((obj instanceof vh7) || !((vh7) obj).s4()) ? z2 : z;
    }

    public final void Y(oz5 oz5Var, String str, oz5 oz5Var2, String str2, Drawable drawable, long j, String str3, Object obj, int i) {
        X(null, null, oz5Var, str, oz5Var2, str2, drawable, j, str3, obj, i);
    }

    public final void Z(oz5 oz5Var, String str, oz5 oz5Var2, String str2, Drawable drawable, Object obj, int i) {
        X(null, null, oz5Var, str, oz5Var2, str2, drawable, 0L, null, obj, i);
    }

    public final void a(jwb jwbVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c = arrayList;
        }
        arrayList.add(jwbVar);
        if (this.A1) {
            jwbVar.a(this);
        }
    }

    public final void a0(oz5 oz5Var, String str, oz5 oz5Var2, String str2, String str3, Object obj, int i) {
        Y(oz5Var, str, oz5Var2, str2, null, 0L, str3, obj, i);
    }

    public final void b() {
        nz5 z = nz5.z();
        z.s.b(new ck4((Object) z, (Object) this, (int) this.w, (byte) 3));
    }

    public final void b0(oz5 oz5Var, String str, Drawable drawable, long j, String str2, Object obj, int i) {
        Y(oz5Var, str, null, null, drawable, j, str2, obj, i);
    }

    public final void c() {
        this.r = false;
        nz5.z().d(this, true);
        this.n = true;
    }

    public final void c0(oz5 oz5Var, String str, Drawable drawable, String str2, Object obj, int i) {
        Y(oz5Var, str, null, null, drawable, 0L, str2, obj, i);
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
        Y(oz5.g(str), str2, null, null, drawable, j, str3, null, 1);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == e38.v4) {
            String str = (String) objArr[0];
            String str2 = this.l0;
            if (str2 != null && str2.equals(str)) {
                this.l0 = (String) objArr[1];
                oz5 oz5Var = (oz5) objArr[2];
                this.j0 = oz5Var;
                vz5 vz5Var = this.I;
                if (vz5Var != null) {
                    vz5Var.e = oz5Var;
                }
            }
            String str3 = this.U;
            if (str3 != null && str3.equals(str)) {
                this.U = (String) objArr[1];
                oz5 oz5Var2 = (oz5) objArr[2];
                this.S = oz5Var2;
                vz5 vz5Var2 = this.I;
                if (vz5Var2 != null) {
                    vz5Var2.a = oz5Var2;
                }
            }
            String str4 = this.c0;
            if (str4 == null || !str4.equals(str)) {
                return;
            }
            this.c0 = (String) objArr[1];
            oz5 oz5Var3 = (oz5) objArr[2];
            this.a0 = oz5Var3;
            vz5 vz5Var3 = this.I;
            if (vz5Var3 != null) {
                vz5Var3.c = oz5Var3;
                return;
            }
            return;
        }
        if (i == e38.l1) {
            Integer num = (Integer) objArr[0];
            if (this.x < num.intValue()) {
                int intValue = this.H | num.intValue();
                this.H = intValue;
                if (intValue != 0) {
                    qj9 x = x();
                    if (x != null && x.v()) {
                        x.stop();
                    }
                    fo l = l();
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
        if (i == e38.m1) {
            Integer num2 = (Integer) objArr[0];
            if (this.x >= num2.intValue() || (i3 = this.H) == 0) {
                return;
            }
            int i4 = i3 & (~num2.intValue());
            this.H = i4;
            if (i4 == 0) {
                qj9 x2 = x();
                if (x2 != null) {
                    x2.I = this.w0;
                }
                if (this.y0 && x2 != null && x2.v()) {
                    x2.start();
                }
                fo l2 = l();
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
                    ArrayList arrayList = ((jwb) ((sz5) this.c.get(i))).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((fwb) arrayList.get(i2)).b(false);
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
        nz5.z().d(this, true);
    }

    public final void f0(Drawable drawable) {
        boolean z = true;
        nz5.z().d(this, true);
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
        if (drawable2 instanceof on9) {
            ua8 ua8Var = (ua8) ((on9) drawable2);
            cx3.q(ua8Var.r.K1).v(ua8Var);
            ua8Var.n = null;
            ua8Var.r = null;
        }
        if (drawable instanceof pn) {
            pn pnVar = (pn) drawable;
            if (this.A1) {
                pnVar.a(this);
            }
        } else if (drawable instanceof fo) {
            fo foVar = (fo) drawable;
            View view = this.e;
            if (foVar.t0 == null) {
                foVar.t0 = new WeakReference(view);
            }
            if (this.A1) {
                foVar.e(this);
            }
            boolean z2 = this.z0 || foVar.r0;
            if (!foVar.r0) {
                foVar.x0 = z2;
            }
            if (this.x0 && this.H == 0) {
                foVar.j();
            }
            boolean z3 = this.A0;
            foVar.H = z3;
            if (z3) {
                foVar.x(false);
            }
        } else if (drawable instanceof qj9) {
            qj9 qj9Var = (qj9) drawable;
            if (this.A1) {
                qj9Var.K0.add(this);
            }
            qj9Var.I = this.w0;
            if (this.y0 && (!qj9Var.v() || this.H == 0)) {
                qj9Var.start();
            }
            qj9Var.F(true);
        }
        this.g0 = null;
        this.f0 = null;
        this.d1.setShader(null);
        t0(drawable);
        x0(drawable);
        this.j0 = null;
        this.k0 = null;
        Drawable drawable3 = this.n0;
        if (drawable3 instanceof fo) {
            ((fo) drawable3).v(this);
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
        vz5 vz5Var = this.I;
        if (vz5Var != null) {
            vz5Var.a = null;
            vz5Var.c = null;
            vz5Var.e = null;
            vz5Var.g = null;
        }
        tz5 tz5Var = this.k1;
        if (tz5Var != null) {
            tz5Var.y(this, (this.e0 == null && this.q0 == null) ? false : true, true, false);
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
            fo l = imageReceiver.l();
            qj9 x = imageReceiver.x();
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
                    tz5 tz5Var = imageReceiver.k1;
                    if (tz5Var != null) {
                        tz5Var.v(imageReceiver);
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
                    mk4.g(e, z);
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
                                        int h = ((drawable5 instanceof j0c) || (drawable5 instanceof l24)) ? (int) kl4.h(1.0f, f5, f3, 255.0f) : (int) (f3 * f2 * 255.0f);
                                        drawable9 = drawable11;
                                        canvas2 = canvas;
                                        imageReceiver.i(canvas2, drawable5, h, bitmapShader7, imageReceiver.h0, imageReceiver.i0);
                                        if (h != 255 && (drawable5 instanceof l24)) {
                                            drawable5.setAlpha(e38.d4);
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
                                mk4.g(e, z);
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
                                jwb jwbVar = (jwb) ((sz5) imageReceiver.c.get(i));
                                ArrayList arrayList = jwbVar.a;
                                if (arrayList != null) {
                                    float alpha = imageReceiver.getAlpha();
                                    float q = imageReceiver.q();
                                    float r = imageReceiver.r();
                                    float f9 = imageReceiver.Q0;
                                    jwbVar.d = f9;
                                    float f10 = (16.0f * f9) / 9.0f;
                                    jwbVar.e = f10;
                                    jwbVar.b = q - (f9 / 2.0f);
                                    jwbVar.c = r - (f10 / 2.0f);
                                    canvas3.save();
                                    canvas3.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
                                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                        ((fwb) arrayList.get(i6)).a(canvas3, alpha);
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
                    RectF rectF = an.P;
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
                    imageReceiver.g1.addRoundRect(an.P, fArr, Path.Direction.CW);
                    canvas2.clipPath(imageReceiver.g1);
                    float interpolation = ((1.0f - d93.i.getInterpolation(f)) * imageReceiver.q1) + 1.0f;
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
            if (drawable5 instanceof jie) {
                ((jie) drawable5).e = imageReceiver;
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
    
        if ((r9 instanceof l24) == false) goto L176;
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
        fo l;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        boolean z2;
        tz5 tz5Var;
        boolean z3;
        if (drawable != null && str != null && this.t0 == i2) {
            if (i == 0) {
                if (str.equals(this.U)) {
                    tz5 tz5Var2 = this.k1;
                    if (tz5Var2 != null) {
                        tz5Var2.N(i, drawable);
                    }
                    if (drawable instanceof fo) {
                        fo foVar = (fo) drawable;
                        foVar.C(this.t1, this.u1);
                        if (foVar.r0) {
                            nz5.z().D(this.U);
                        }
                        if (this.B1) {
                            z3 = !foVar.s();
                            this.W = drawable;
                            if (drawable instanceof ve4) {
                            }
                            x0(drawable);
                            if (z3) {
                            }
                            this.l1 = 1.0f;
                            this.m1 = 1.0f;
                            tz5Var = this.k1;
                            if (tz5Var != null) {
                            }
                            if (!(drawable instanceof pn)) {
                            }
                            invalidate();
                            return true;
                        }
                        z3 = true;
                        this.W = drawable;
                        if (drawable instanceof ve4) {
                        }
                        x0(drawable);
                        if (z3) {
                        }
                        this.l1 = 1.0f;
                        this.m1 = 1.0f;
                        tz5Var = this.k1;
                        if (tz5Var != null) {
                        }
                        if (!(drawable instanceof pn)) {
                        }
                        invalidate();
                        return true;
                    }
                    nz5.z().D(this.U);
                    if (this.B1 && (drawable == this.W || this.l1 < 1.0f)) {
                        z3 = false;
                        this.W = drawable;
                        if (drawable instanceof ve4) {
                            ve4 ve4Var = (ve4) drawable;
                            this.Y = ve4Var.b;
                            this.Z = ve4Var.a;
                        }
                        x0(drawable);
                        if (z3 || !this.U0 || (((z || this.W0) && !this.Y0) || this.v1 == 0)) {
                            this.l1 = 1.0f;
                            this.m1 = 1.0f;
                        } else {
                            Drawable drawable5 = this.n0;
                            if (!(drawable5 instanceof qj9) || !((qj9) drawable5).q()) {
                                Drawable drawable6 = this.n0;
                                if (!(drawable6 instanceof fo) || !((fo) drawable6).s()) {
                                    if (this.W instanceof qj9) {
                                        Drawable drawable7 = this.q0;
                                        if (!(drawable7 instanceof ao6)) {
                                            if (!(drawable7 instanceof j0c)) {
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
                        tz5Var = this.k1;
                        if (tz5Var != null) {
                            Drawable drawable9 = this.W;
                            tz5Var.y(this, (drawable9 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : true, drawable9 == null && this.n0 == null, z);
                        }
                        if (!(drawable instanceof pn)) {
                            pn pnVar = (pn) drawable;
                            if (this.A1) {
                                pnVar.a(this);
                            }
                        } else if (drawable instanceof fo) {
                            fo foVar2 = (fo) drawable;
                            boolean z4 = this.z0;
                            if (!foVar2.r0) {
                                foVar2.x0 = z4;
                            }
                            if (this.A1) {
                                foVar2.e(this);
                            }
                            if (this.x0 && this.H == 0) {
                                foVar2.j();
                            }
                            boolean z5 = this.A0;
                            foVar2.H = z5;
                            if (z5) {
                                foVar2.x(false);
                            }
                            this.D0 = false;
                            View view = this.e;
                            if (view != null) {
                                view.invalidate();
                            }
                        } else if (drawable instanceof qj9) {
                            qj9 qj9Var = (qj9) drawable;
                            if (this.A1) {
                                qj9Var.K0.add(this);
                            }
                            if (this.y0 && (!qj9Var.v() || this.H == 0)) {
                                qj9Var.start();
                            }
                            qj9Var.F(true);
                            qj9Var.G(this.B0);
                            qj9Var.P = this.C0;
                            qj9Var.G0 = this.b;
                            this.D0 = false;
                        }
                        invalidate();
                        return true;
                    }
                    z3 = true;
                    this.W = drawable;
                    if (drawable instanceof ve4) {
                    }
                    x0(drawable);
                    if (z3) {
                    }
                    this.l1 = 1.0f;
                    this.m1 = 1.0f;
                    tz5Var = this.k1;
                    if (tz5Var != null) {
                    }
                    if (!(drawable instanceof pn)) {
                    }
                    invalidate();
                    return true;
                }
            } else {
                if (i != 3) {
                    if (i == 1) {
                        if (this.e0 == null && ((this.W0 || (((l = l()) == null || !l.s()) && (((drawable2 = this.W) == null || (drawable2 instanceof fo)) && ((drawable3 = this.n0) == null || (drawable3 instanceof fo))))) && str.equals(this.c0))) {
                            tz5 tz5Var3 = this.k1;
                            if (tz5Var3 != null) {
                                tz5Var3.N(i, drawable);
                            }
                            nz5.z().D(this.c0);
                            this.e0 = drawable;
                            if (drawable instanceof ve4) {
                                ve4 ve4Var2 = (ve4) drawable;
                                this.h0 = ve4Var2.b;
                                this.i0 = ve4Var2.a;
                            }
                            x0(drawable);
                            if (z || this.n1 == 2) {
                                this.l1 = 1.0f;
                                this.m1 = 1.0f;
                            } else {
                                Object obj = this.h;
                                if ((obj instanceof vh7) && ((vh7) obj).s4() && ((vh7) this.h).z4()) {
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
                    tz5Var = this.k1;
                    if (tz5Var != null) {
                    }
                    if (!(drawable instanceof pn)) {
                    }
                    invalidate();
                    return true;
                }
                if (str.equals(this.l0)) {
                    tz5 tz5Var4 = this.k1;
                    if (tz5Var4 != null) {
                        tz5Var4.N(i, drawable);
                    }
                    if (drawable instanceof fo) {
                        fo foVar3 = (fo) drawable;
                        foVar3.C(this.t1, this.u1);
                        if (foVar3.r0) {
                            nz5.z().D(this.l0);
                        }
                        if (this.B1 && (((z2 = (drawable4 = this.e0) instanceof fo)) || (this.W instanceof fo))) {
                            foVar3.y(z2 ? ((fo) drawable4).c : 0L, true, true);
                        }
                    } else {
                        nz5.z().D(this.l0);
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
                    tz5Var = this.k1;
                    if (tz5Var != null) {
                    }
                    if (!(drawable instanceof pn)) {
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
        if (bitmapDrawable instanceof qj9) {
            ((qj9) bitmapDrawable).m(canvas, null, this.s);
        } else if (bitmapDrawable instanceof fo) {
            ((fo) bitmapDrawable).l(canvas, this.s);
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
        j0c j0cVar;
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
        if (this.H1 != null && (drawable instanceof BitmapDrawable) && !(drawable instanceof qj9)) {
            if (!(drawable instanceof fo)) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (bitmap == null || bitmap.isRecycled()) {
                    return;
                }
                this.H1.f(canvas, bitmap, null, -1, i / 255.0f, i2, i3);
                return;
            }
            fo foVar = (fo) drawable;
            foVar.a = this.D1;
            this.I1 = i / 255.0f;
            this.J1 = foVar.d[2];
            foVar.N0 = this.K1;
            foVar.draw(canvas);
            foVar.N0 = null;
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
                rectF.set(xr1.x(f10, f14, 2.0f, f7), xr1.x(f9, f15, 2.0f, f8), kl4.x(f10, f14, 2.0f, f7), kl4.x(f9, f15, 2.0f, f8));
            } else {
                rectF.set(f7, f8, f10 + f7, f8 + f9);
            }
            drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            if (!this.U0 || canvas == null) {
                return;
            }
            if (drawable instanceof j0c) {
                j0cVar = (j0c) drawable;
                j0cVar.j = this;
            } else {
                if (drawable instanceof rn2) {
                    Drawable drawable2 = ((rn2) drawable).a;
                    if (drawable2 instanceof j0c) {
                        j0cVar = (j0c) drawable2;
                        j0cVar.j = this;
                    }
                }
                j0cVar = null;
            }
            if (colorFilter2 != null) {
                drawable.setColorFilter(colorFilter2);
            }
            try {
                drawable.setAlpha(i);
                drawable.draw(canvas);
            } catch (Exception e) {
                mk4.g(e, true);
            }
            if (j0cVar != null) {
                j0cVar.j = null;
                return;
            }
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        int[] iArr2 = iArr;
        boolean z6 = drawable instanceof qj9;
        if (z6) {
            ((qj9) drawable).a = this.D1;
        } else if (drawable instanceof fo) {
            ((fo) drawable).a = this.D1;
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
                z = bitmapDrawable instanceof fo;
                if (!z || (bitmapDrawable instanceof qj9)) {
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
                    z3 = bitmapDrawable instanceof uz5;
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
                        rectF.set(xr1.x(f10, f23, 2.0f, f7), xr1.x(f9, f24, 2.0f, f8), kl4.x(f10, f23, 2.0f, f7), kl4.x(f9, f24, 2.0f, f8));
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
                                    mk4.g(e2, true);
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
                                rectF.set(kl4.y(f30, f6, 2.0f, f7), f8, kl4.x(f30, f6, 2.0f, f7), f8 + f18);
                                f5 = f18;
                            } else {
                                f6 = f17;
                                float f31 = (int) (intrinsicWidth / f21);
                                f5 = f18;
                                rectF.set(f7, kl4.y(f31, f5, 2.0f, f8), f7 + f6, kl4.x(f31, f5, 2.0f, f8));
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
                                float f34 = ((an.x << 1) + f6) / f6;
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
                                        rectF.set(kl4.y(f38, f6, 2.0f, f7), f8, kl4.x(f38, f6, 2.0f, f7), f8 + f5);
                                    } else {
                                        height = (int) (height / f35);
                                        float f39 = height;
                                        rectF.set(f7, kl4.y(f39, f5, 2.0f, f8), f7 + f6, kl4.x(f39, f5, 2.0f, f8));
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
                                        RectF rectF3 = an.P;
                                        rectF3.set(rectF2);
                                        rectF3.inset((-((rectF.width() * 1.2f) - rectF.width())) / 2.0f, (-((rectF.height() * 1.2f) - rectF.height())) / 2.0f);
                                        canvas.drawRect(rectF3, paint);
                                    } else {
                                        canvas.drawRect(rectF2, paint);
                                    }
                                } catch (Exception e3) {
                                    I(bitmapDrawable);
                                    mk4.g(e3, true);
                                }
                            }
                        }
                    }
                } else if (z7) {
                    float max3 = Math.max(f21, f22);
                    canvas.save();
                    float f44 = (int) (intrinsicHeight / max3);
                    float f45 = (int) (intrinsicWidth / max3);
                    rectF.set(xr1.x(f10, f44, 2.0f, f7), xr1.x(f9, f45, 2.0f, f8), kl4.x(f10, f44, 2.0f, f7), kl4.x(f9, f45, 2.0f, f8));
                    bitmapDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    if (z2) {
                        ((fo) bitmapDrawable).z(rectF.left, rectF.top, rectF.width(), rectF.height());
                    }
                    if (this.U0) {
                        try {
                            bitmapDrawable.setAlpha(i);
                            h(canvas, bitmapDrawable, i);
                        } catch (Exception e4) {
                            I(bitmapDrawable);
                            mk4.g(e4, true);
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
                            rectF.set(kl4.y(f47, f10, 2.0f, f7), f8, kl4.x(f47, f10, 2.0f, f7), f8 + f9);
                        } else {
                            float f48 = (int) (intrinsicWidth / f2);
                            rectF.set(f7, kl4.y(f48, f9, 2.0f, f8), f7 + f10, kl4.x(f48, f9, 2.0f, f8));
                        }
                        if (z2) {
                            ((fo) bitmapDrawable).z(f7, f8, f10, f9);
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
                                        bitmapDrawable.getPaint().setBlendMode(ye5.f(this.J));
                                    } else {
                                        bitmapDrawable.getPaint().setBlendMode(null);
                                    }
                                } catch (Exception e5) {
                                    I(bitmapDrawable);
                                    mk4.g(e5, true);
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
                            float f49 = -an.x;
                            rectF.inset(f49, f49);
                        }
                        if (z2) {
                            ((fo) bitmapDrawable).z(f7, f8, f10, f9);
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
                                        bitmapDrawable.getPaint().setBlendMode(ye5.f(this.J));
                                    } else {
                                        bitmapDrawable.getPaint().setBlendMode(null);
                                    }
                                } catch (Exception e6) {
                                    I(bitmapDrawable);
                                    mk4.g(e6, true);
                                }
                            }
                            h(canvas, bitmapDrawable, i);
                        }
                        canvas.restore();
                    }
                }
                if (!z6) {
                    ((qj9) drawable).a = false;
                    return;
                } else {
                    if (drawable instanceof fo) {
                        ((fo) drawable).a = false;
                        return;
                    }
                    return;
                }
            }
            paint2.setBlendMode(ye5.f(obj));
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
        z = bitmapDrawable instanceof fo;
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

    public final pn k() {
        Drawable drawable = this.n0;
        if (drawable instanceof pn) {
            return (pn) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof pn) {
            return (pn) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof pn) {
            return (pn) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof pn) {
            return (pn) drawable4;
        }
        return null;
    }

    public final void k0(int i) {
        this.Q0 = i;
    }

    public final fo l() {
        Drawable drawable = this.n0;
        if (drawable instanceof fo) {
            return (fo) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof fo) {
            return (fo) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof fo) {
            return (fo) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof fo) {
            return (fo) drawable4;
        }
        return null;
    }

    public final void l0(int i) {
        this.x = i;
        if (this.A1) {
            this.H = e38.e().p & (~this.x);
        }
    }

    public final Bitmap m() {
        qj9 x = x();
        if (x != null && x.q()) {
            if (x.U != null) {
                return x.U;
            }
            if (x.V != null) {
                return x.V;
            }
            return null;
        }
        fo l = l();
        if (l != null && l.s()) {
            return l.m();
        }
        Drawable drawable = this.n0;
        if ((drawable instanceof BitmapDrawable) && !(drawable instanceof fo) && !(drawable instanceof qj9)) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Drawable drawable2 = this.W;
        if ((drawable2 instanceof BitmapDrawable) && !(drawable2 instanceof fo) && !(drawable instanceof qj9)) {
            return ((BitmapDrawable) drawable2).getBitmap();
        }
        Drawable drawable3 = this.e0;
        if ((drawable3 instanceof BitmapDrawable) && !(drawable3 instanceof fo) && !(drawable instanceof qj9)) {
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
        if (drawable instanceof fo) {
            ((fo) drawable).C(j, j2);
        }
    }

    public final int n() {
        fo l = l();
        if (l != null) {
            int i = this.Y;
            return (i % 360 == 0 || i % 360 == 180) ? l.getIntrinsicHeight() : l.getIntrinsicWidth();
        }
        qj9 x = x();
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
    public final qz5 o() {
        Bitmap bitmap;
        String str;
        Bitmap bitmap2;
        String str2;
        fo l = l();
        qj9 x = x();
        int i = 0;
        if (x != null && x.q()) {
            bitmap = x.U != null ? x.U : x.V != null ? x.V : null;
        } else if (l == null || !l.s()) {
            Drawable drawable = this.n0;
            if (!(drawable instanceof BitmapDrawable) || (drawable instanceof fo) || (drawable instanceof qj9)) {
                Drawable drawable2 = this.W;
                if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof fo) || (drawable instanceof qj9)) {
                    Drawable drawable3 = this.e0;
                    if (!(drawable3 instanceof BitmapDrawable) || (drawable3 instanceof fo) || (drawable instanceof qj9)) {
                        Drawable drawable4 = this.q0;
                        if (!(drawable4 instanceof BitmapDrawable)) {
                            bitmap = null;
                            str = null;
                            if (bitmap != null) {
                                return new qz5(bitmap, str, i);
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
                return new qz5(Bitmap.createBitmap(bitmap), null, i);
            }
        }
        str = null;
        if (bitmap != null) {
        }
    }

    public final void o0(View view) {
        this.e = view;
        fo l = l();
        if (l == null || !this.A1) {
            return;
        }
        View view2 = this.e;
        if (l.t0 == null) {
            l.t0 = new WeakReference(view2);
        }
    }

    public final int p() {
        fo l = l();
        if (l != null) {
            int i = this.Y;
            return (i % 360 == 0 || i % 360 == 180) ? l.getIntrinsicWidth() : l.getIntrinsicHeight();
        }
        qj9 x = x();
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

    public final qz5 t() {
        String str;
        Drawable drawable = this.n0;
        if (!(drawable instanceof BitmapDrawable) || (drawable instanceof fo) || (drawable instanceof qj9)) {
            Drawable drawable2 = this.W;
            if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof fo) || (drawable instanceof qj9)) {
                drawable2 = this.e0;
                if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof fo) || (drawable instanceof qj9)) {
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
        qz5 qz5Var = new qz5();
        qz5Var.d = drawable;
        qz5Var.a = str;
        qz5Var.e = 0;
        if (str != null) {
            nz5.z().D(qz5Var.a);
        }
        return qz5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0(Drawable drawable) {
        o00 o00Var;
        Drawable drawable2 = this.q0;
        if (drawable != drawable2) {
            if (!(drawable2 instanceof o00)) {
                o00Var = null;
            } else if (drawable2.equals(drawable)) {
                return;
            } else {
                o00Var = (o00) this.q0;
            }
            this.q0 = drawable;
            if (this.A1 && (drawable instanceof o00)) {
                ((o00) drawable).c(this);
            }
            if (!this.A1 || o00Var == null) {
                return;
            }
            o00Var.b(this);
        }
    }

    public final float u() {
        float width;
        float height;
        int i = this.Y % e38.J2;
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
                uc9 uc9Var = this.L1;
                if (uc9Var != null) {
                    uc9Var.run();
                }
            }
        }
    }

    public final float v() {
        return this.O0 + this.Q0;
    }

    public final void v0(boolean z) {
        fo l = l();
        if (l != null) {
            boolean z2 = this.z0;
            if (!l.r0) {
                l.x0 = z2;
            }
            l.start();
            return;
        }
        qj9 x = x();
        if (x == null || x.m0) {
            return;
        }
        x.D(z);
    }

    public final float w() {
        return this.P0 + this.R0;
    }

    public final void w0() {
        fo l = l();
        if (l != null) {
            l.stop();
            return;
        }
        qj9 x = x();
        if (x != null) {
            x.stop();
        }
    }

    public final qj9 x() {
        Drawable drawable = this.n0;
        if (drawable instanceof qj9) {
            return (qj9) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof qj9) {
            return (qj9) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof qj9) {
            return (qj9) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof qj9) {
            return (qj9) drawable4;
        }
        return null;
    }

    public final void x0(Drawable drawable) {
        if (drawable != null) {
            int[] y = y();
            if (!(drawable instanceof rn2)) {
                if (!(drawable instanceof BitmapDrawable) && !(drawable instanceof je0)) {
                    P(drawable, null);
                    return;
                }
                if (drawable instanceof je0) {
                    ((je0) drawable).r = y[0];
                    return;
                }
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable instanceof qj9) {
                    return;
                }
                if (bitmapDrawable instanceof fo) {
                    ((fo) drawable).B(y);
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
            rn2 rn2Var = (rn2) drawable;
            float f = y[0];
            float f2 = y[1];
            float f3 = y[2];
            float f4 = y[3];
            float[] fArr = rn2Var.f;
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
            rn2Var.e = f > 0.0f || f2 > 0.0f || f3 > 0.0f || f4 > 0.0f;
            rn2Var.a();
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
