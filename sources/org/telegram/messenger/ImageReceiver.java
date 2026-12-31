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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ImageReceiver implements ss7, mn {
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
    public r7g G1;
    public int H;
    public String H0;
    public wq5 H1;
    public zq5 I;
    public BitmapShader I0;
    public float I1;
    public Object J;
    public boolean J0;
    public int J1;
    public Bitmap K;
    public boolean K0;
    public BitmapShader L;
    public TLRPC.Document L0;
    public k09 L1;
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
    public tq5 R;
    public float R0;
    public tq5 S;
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
    public tq5 a0;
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
    public tq5 j0;
    public boolean j1;
    public String k0;
    public xq5 k1;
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
    public final dz4 K1 = new dz4((Object) this, (byte) 16);
    public final Paint d1 = new Paint(3);
    public int d = zhf.w0;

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
        return (this.W == null && this.n0 == null && !(this.q0 instanceof qkf)) ? false : true;
    }

    public final boolean E() {
        tn l = l();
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
            this.H = ws7.e().p & (~this.x);
            boolean z = this.y;
            int i = ws7.l1;
            if (!z) {
                r7g r7gVar = this.G1;
                if (r7gVar != null) {
                    r7gVar.a();
                    this.G1 = null;
                }
                r7g r7gVar2 = (r7g) new uv0(ws7.e(), this).b;
                r7gVar2.b(ws7.v4);
                r7gVar2.b(i);
                r7gVar2.b(ws7.m1);
                this.G1 = r7gVar2;
            }
            if (N()) {
                return true;
            }
            a79 x = x();
            if (x != null) {
                x.K0.add(this);
                x.I = this.w0;
                if (this.y0 && (!x.v() || this.H == 0)) {
                    x.start();
                }
            }
            tn l = l();
            if (l != null) {
                l.e(this);
                if (this.x0 && this.H == 0) {
                    l.j();
                    invalidate();
                }
            }
            en k = k();
            if (k != null) {
                k.a(this);
            }
            if (ws7.e().g()) {
                didReceivedNotification(i, this.d, 512);
            }
            Object obj = this.q0;
            if (obj instanceof vz) {
                ((vz) obj).c(this);
            }
            if (this.c != null) {
                for (int i2 = 0; i2 < this.c.size(); i2++) {
                    ((hfb) this.c.get(i2)).a(this);
                }
            }
        }
        return false;
    }

    public final void I(Drawable drawable) {
        if (drawable == this.n0 && this.l0 != null) {
            sq5.z().N(this.l0);
            this.l0 = null;
        } else if (drawable == this.W && this.U != null) {
            sq5.z().N(this.U);
            this.U = null;
        } else if (drawable == this.e0 && this.c0 != null) {
            sq5.z().N(this.c0);
            this.c0 = null;
        }
        W(this.j0, this.k0, this.S, this.T, this.a0, this.b0, this.e0, this.u0, this.r0, this.h, this.v0);
    }

    public final void J() {
        r7g r7gVar;
        if (this.A1) {
            this.A1 = false;
            tq5 tq5Var = this.S;
            if (tq5Var != null || this.j0 != null || this.a0 != null || this.q0 != null) {
                zq5 zq5Var = this.I;
                if (zq5Var == null) {
                    zq5Var = new zq5();
                    this.I = zq5Var;
                }
                zq5Var.e = this.j0;
                zq5Var.f = this.k0;
                zq5Var.a = tq5Var;
                zq5Var.b = this.T;
                zq5Var.c = this.a0;
                zq5Var.d = this.b0;
                zq5Var.g = this.q0;
                zq5Var.h = this.u0;
                zq5Var.k = this.r0;
                zq5Var.i = this.v0;
                zq5Var.j = this.h;
            }
            if (!this.y && (r7gVar = this.G1) != null) {
                r7gVar.a();
                this.G1 = null;
            }
            Object obj = this.q0;
            if (obj instanceof vz) {
                ((vz) obj).b(this);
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
            en k = k();
            if (k != null) {
                k.n(this);
            }
            tn l = l();
            if (l != null) {
                l.v(this);
            }
            a79 x = x();
            if (x != null) {
                x.B(this);
            }
            if (this.c != null) {
                for (int i = 0; i < this.c.size(); i++) {
                    ArrayList arrayList = ((hfb) this.c.get(i)).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((ffb) arrayList.get(i2)).a(false);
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
        if (str2 != null && ((str2.startsWith("-") || str2.startsWith("strippedmessage-")) && (str3 = (String) sq5.z().t.get(str2)) != null)) {
            str2 = str3;
        }
        if (drawable instanceof a79) {
            ((a79) drawable).B(this);
        }
        if (drawable instanceof tn) {
            ((tn) drawable).v(this);
        }
        if (drawable instanceof en) {
            ((en) drawable).n(this);
        }
        if (str2 != null && ((str == null || !str.equals(str2)) && drawable != null)) {
            if (drawable instanceof a79) {
                a79 a79Var = (a79) drawable;
                boolean l = sq5.z().l(str2);
                if (!sq5.z().F(str2, true) && l) {
                    a79Var.y(false);
                }
            } else if (drawable instanceof tn) {
                tn tnVar = (tn) drawable;
                if (tnVar.r0) {
                    boolean l2 = sq5.z().l(str2);
                    if (sq5.z().F(str2, true)) {
                        if (l2) {
                            tnVar.stop();
                        }
                    } else if (l2) {
                        tnVar.u();
                    }
                } else if (tnVar.v0.isEmpty()) {
                    tnVar.u();
                }
            } else if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                boolean l3 = sq5.z().l(str2);
                if (!sq5.z().F(str2, false) && l3) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bitmap);
                    pm.B2(arrayList);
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
        a79 x = x();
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
        zq5 zq5Var = this.I;
        if (zq5Var == null) {
            return false;
        }
        if (zq5Var.a == null && zq5Var.c == null && zq5Var.e == null && zq5Var.g == null) {
            return false;
        }
        this.I = null;
        Drawable drawable = zq5Var.g;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (!(bitmapDrawable instanceof a79) && !(bitmapDrawable instanceof tn) && bitmapDrawable.getBitmap() != null && bitmapDrawable.getBitmap().isRecycled()) {
                zq5Var.g = null;
            }
        }
        W(zq5Var.e, zq5Var.f, zq5Var.a, zq5Var.b, zq5Var.c, zq5Var.d, zq5Var.g, zq5Var.h, zq5Var.k, zq5Var.j, zq5Var.i);
        zq5Var.a = null;
        zq5Var.c = null;
        zq5Var.e = null;
        zq5Var.g = null;
        this.I = zq5Var;
        a79 x = x();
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
            a79 x = x();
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
                sq5 z = sq5.z();
                z.s.b(new he4((Object) z, (Object) this, (int) this.w, (byte) 3));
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
        tq5 tq5Var;
        BitmapDrawable bitmapDrawable;
        boolean z3;
        boolean z4;
        wsb wsbVar;
        tq5 m;
        String str;
        BitmapDrawable bitmapDrawable2;
        dbd dbdVar;
        t8d c2;
        ArrayList<dbd> arrayList;
        t8d c22;
        Object obj2 = obj == null ? tLObject : obj;
        this.p0 = true;
        dbd dbdVar2 = null;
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
        tq5 tq5Var2 = null;
        dbdVar2 = null;
        if (tLObject instanceof s8d) {
            s8d s8dVar = (s8d) tLObject;
            z3 = s8dVar.premium;
            q9d q9dVar = s8dVar.photo;
            if (q9dVar != null) {
                bitmapDrawable2 = q9dVar.strippedBitmap;
                z4 = q9dVar.stripped_thumb != null;
                if (i == 3 && (c22 = gg7.w1(this.d).c2(s8dVar.id)) != null) {
                    TLRPC.Photo photo = s8dVar.photo.personal ? c22.personal_photo : c22.profile_photo;
                    if (photo != null) {
                        dbdVar = le4.U(photo);
                        if (dbdVar == null && z) {
                            gg7.w1(this.d);
                            if (gg7.J2(s8dVar) && s8dVar.photo.has_video && a3i.e(1024)) {
                                c2 = gg7.w1(this.d).c2(s8dVar.id);
                                if (c2 != null) {
                                    gg7.w1(this.d).i3(s8dVar, this.t0, false, null);
                                } else {
                                    TLRPC.Photo photo2 = s8dVar.photo.personal ? c2.personal_photo : c2.profile_photo;
                                    if (photo2 != null && (dbdVar = le4.U(photo2)) == null && (arrayList = photo2.video_sizes) != null && !arrayList.isEmpty()) {
                                        dbd z5 = le4.z(100, arrayList);
                                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                            dbd dbdVar3 = arrayList.get(i2);
                                            if ("p".equals(dbdVar3.type)) {
                                                z5 = dbdVar3;
                                            }
                                            if ((dbdVar3 instanceof fbd) || (dbdVar3 instanceof gbd)) {
                                                dbdVar = dbdVar3;
                                            }
                                        }
                                        tq5Var2 = tq5.h(z5, photo2);
                                    }
                                }
                            }
                        }
                    }
                }
                dbdVar = null;
                if (dbdVar == null) {
                    gg7.w1(this.d);
                    if (gg7.J2(s8dVar)) {
                        c2 = gg7.w1(this.d).c2(s8dVar.id);
                        if (c2 != null) {
                        }
                    }
                }
            } else {
                bitmapDrawable2 = null;
                dbdVar = null;
                z4 = false;
            }
            tq5Var = tq5Var2;
            bitmapDrawable = bitmapDrawable2;
            dbdVar2 = dbdVar;
        } else if (!(tLObject instanceof iqb) || (wsbVar = ((iqb) tLObject).photo) == null) {
            tq5Var = null;
            bitmapDrawable = null;
            z3 = false;
            z4 = false;
        } else {
            bitmapDrawable = wsbVar.strippedBitmap;
            z4 = wsbVar.stripped_thumb != null;
            tq5Var = null;
            z3 = false;
        }
        if (dbdVar2 != null && i != 0) {
            e0(new qkf(dbdVar2, z3, i));
            return;
        }
        int i3 = this.d;
        if (z2) {
            m = tq5.m(i3, 0, tLObject);
            str = "100_100";
        } else {
            m = tq5.m(i3, 1, tLObject);
            str = "50_50";
        }
        String str2 = str;
        tq5 tq5Var3 = m;
        if (tq5Var != null) {
            W(tq5Var, "avatar", tq5Var3, str2, null, null, bitmapDrawable, 0L, null, obj2, 0);
            this.F1 = 3;
            return;
        }
        Object obj3 = obj2;
        BitmapDrawable bitmapDrawable3 = bitmapDrawable;
        if (bitmapDrawable3 != null) {
            b0(tq5Var3, str2, bitmapDrawable3, null, obj3, 0);
        } else if (z4) {
            Y(tq5Var3, str2, tq5.m(this.d, 2, tLObject), "50_50_b", drawable, obj3, 0);
        } else {
            b0(tq5Var3, str2, drawable, null, obj3, 0);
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

    public final void V(int i, long j, tq5 tq5Var, tq5 tq5Var2, Object obj, String str, String str2, String str3) {
        X(tq5Var, str, tq5Var2, str2, null, j, str3, obj, i);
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
    public final void W(tq5 tq5Var, String str, tq5 tq5Var2, String str2, tq5 tq5Var3, String str3, Drawable drawable, long j, String str4, Object obj, int i) {
        Paint paint;
        String str5;
        Paint paint2;
        String q;
        String str6;
        tq5 tq5Var4;
        String q2;
        boolean z;
        Bitmap bitmap;
        xq5 xq5Var;
        boolean z2;
        xq5 xq5Var2;
        String str7;
        zq5 zq5Var;
        tq5 tq5Var5;
        tq5 tq5Var6;
        tq5 tq5Var7;
        tq5 tq5Var8 = tq5Var;
        tq5 tq5Var9 = tq5Var2;
        if (this.C1 && !this.A1) {
            zq5 zq5Var2 = this.I;
            if (zq5Var2 == null) {
                zq5Var2 = new zq5();
                this.I = zq5Var2;
            }
            zq5Var2.e = tq5Var8;
            zq5Var2.f = str;
            zq5Var2.a = tq5Var9;
            zq5Var2.b = str2;
            zq5Var2.c = tq5Var3;
            zq5Var2.d = str3;
            zq5Var2.g = drawable;
            zq5Var2.h = j;
            zq5Var2.k = str4;
            zq5Var2.i = i;
            zq5Var2.j = obj;
            return;
        }
        if (this.s0) {
            return;
        }
        if (this.E0 && (zq5Var = this.I) != null && (((tq5Var5 = zq5Var.a) != null && (tq5Var5.v != null || tq5Var5.g != null)) || (((tq5Var6 = zq5Var.c) != null && (tq5Var6.v != null || tq5Var6.g != null)) || ((tq5Var7 = zq5Var.e) != null && (tq5Var7.v != null || tq5Var7.g != null))))) {
            N();
        }
        zq5 zq5Var3 = this.I;
        if (zq5Var3 != null) {
            zq5Var3.a = null;
            zq5Var3.c = null;
            zq5Var3.e = null;
            zq5Var3.g = null;
        }
        Paint paint3 = this.d1;
        if (tq5Var9 == null && tq5Var3 == null && tq5Var8 == null) {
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
            sq5.z().d(this, true);
            invalidate();
            xq5 xq5Var3 = this.k1;
            if (xq5Var3 != null) {
                Drawable drawable2 = this.W;
                xq5Var3.T(this, (drawable2 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : true, drawable2 == null && this.n0 == null, false);
                return;
            }
            return;
        }
        String q3 = tq5Var9 != null ? tq5Var9.q(obj, null, false) : null;
        if (q3 == null && tq5Var9 != null) {
            tq5Var9 = null;
        }
        this.F1 = Math.max(this.C0, 0);
        this.M0 = false;
        if (q3 == null && this.J0 && ((obj instanceof z77) || this.L0 != null)) {
            TLRPC.Document document = this.L0;
            if (document == null) {
                document = ((z77) obj).I0();
            }
            if (document != null && document.dc_id != 0) {
                paint = paint3;
                if (document.id != 0) {
                    q3 = "q_" + document.dc_id + "_" + document.id;
                    this.M0 = true;
                }
                str5 = q3;
                if (str5 != null && str2 != null) {
                    str5 = zo6.o(str5, "@", str2);
                }
                if (this.y1 == null) {
                    paint2 = paint;
                    str5 = c50.k(new StringBuilder(), this.y1, str5);
                } else {
                    paint2 = paint;
                }
                q = tq5Var8 == null ? tq5Var8.q(obj, null, false) : null;
                if (q == null && tq5Var8 != null) {
                    tq5Var8 = null;
                }
                if (q != null && str != null) {
                    q = zo6.o(q, "@", str);
                }
                if (this.y1 != null) {
                    q = c50.k(new StringBuilder(), this.y1, q);
                }
                if ((q == null && (str7 = this.U) != null && str7.equals(str5)) || ((str6 = this.l0) != null && str6.equals(q))) {
                    xq5Var2 = this.k1;
                    if (xq5Var2 != null) {
                        Drawable drawable3 = this.W;
                        xq5Var2.T(this, (drawable3 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : true, drawable3 == null && this.n0 == null, false);
                    }
                    if (!this.n) {
                        return;
                    }
                }
                tq5Var4 = this.R;
                if (tq5Var4 == null) {
                    tq5Var4 = tq5Var8 != null ? tq5Var8 : tq5Var9;
                }
                if (tq5Var4 == null) {
                    tq5Var4 = tq5Var3;
                }
                q2 = tq5Var3 != null ? tq5Var3.q(obj, tq5Var4, false) : null;
                if (q2 != null && str3 != null) {
                    q2 = zo6.o(q2, "@", str3);
                }
                if (this.E0) {
                    Object obj2 = this.h;
                    if (obj2 instanceof z77) {
                        z77 z77Var = (z77) obj2;
                        if (z77Var.f2 != null && (z77.r1(z77Var) instanceof yfc)) {
                            z77 z77Var2 = (z77) this.h;
                            z77Var2.g2 = z77Var2.f2;
                        }
                    }
                    Drawable drawable4 = this.n0;
                    if (drawable4 != null) {
                        if (drawable4 instanceof tn) {
                            ((tn) drawable4).stop();
                            ((tn) this.n0).v(this);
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
                this.S = tq5Var9;
                this.T = str2;
                this.U = str5;
                this.j0 = tq5Var8;
                this.k0 = str;
                this.l0 = q;
                this.a0 = tq5Var3;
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
                xq5Var = this.k1;
                if (xq5Var != null) {
                    Drawable drawable5 = this.W;
                    z2 = false;
                    xq5Var.T(this, (drawable5 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : z, (drawable5 == null && this.n0 == null) ? z : false, false);
                } else {
                    z2 = false;
                }
                sq5.z().J(this, this.a);
                invalidate();
                this.s1 = ((obj instanceof z77) || !((z77) obj).u4()) ? z2 : z;
            }
        }
        paint = paint3;
        str5 = q3;
        if (str5 != null) {
            str5 = zo6.o(str5, "@", str2);
        }
        if (this.y1 == null) {
        }
        if (tq5Var8 == null) {
        }
        if (q == null) {
            tq5Var8 = null;
        }
        if (q != null) {
            q = zo6.o(q, "@", str);
        }
        if (this.y1 != null) {
        }
        if (q == null) {
            xq5Var2 = this.k1;
            if (xq5Var2 != null) {
            }
            if (!this.n) {
            }
            tq5Var4 = this.R;
            if (tq5Var4 == null) {
            }
            if (tq5Var4 == null) {
            }
            if (tq5Var3 != null) {
            }
            if (q2 != null) {
                q2 = zo6.o(q2, "@", str3);
            }
            if (this.E0) {
            }
            this.S = tq5Var9;
            this.T = str2;
            this.U = str5;
            this.j0 = tq5Var8;
            this.k0 = str;
            this.l0 = q;
            this.a0 = tq5Var3;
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
            xq5Var = this.k1;
            if (xq5Var != null) {
            }
            sq5.z().J(this, this.a);
            invalidate();
            this.s1 = ((obj instanceof z77) || !((z77) obj).u4()) ? z2 : z;
        }
        xq5Var2 = this.k1;
        if (xq5Var2 != null) {
        }
        if (!this.n) {
        }
        tq5Var4 = this.R;
        if (tq5Var4 == null) {
        }
        if (tq5Var4 == null) {
        }
        if (tq5Var3 != null) {
        }
        if (q2 != null) {
        }
        if (this.E0) {
        }
        this.S = tq5Var9;
        this.T = str2;
        this.U = str5;
        this.j0 = tq5Var8;
        this.k0 = str;
        this.l0 = q;
        this.a0 = tq5Var3;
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
        xq5Var = this.k1;
        if (xq5Var != null) {
        }
        sq5.z().J(this, this.a);
        invalidate();
        this.s1 = ((obj instanceof z77) || !((z77) obj).u4()) ? z2 : z;
    }

    public final void X(tq5 tq5Var, String str, tq5 tq5Var2, String str2, Drawable drawable, long j, String str3, Object obj, int i) {
        W(null, null, tq5Var, str, tq5Var2, str2, drawable, j, str3, obj, i);
    }

    public final void Y(tq5 tq5Var, String str, tq5 tq5Var2, String str2, Drawable drawable, Object obj, int i) {
        W(null, null, tq5Var, str, tq5Var2, str2, drawable, 0L, null, obj, i);
    }

    public final void Z(tq5 tq5Var, String str, tq5 tq5Var2, String str2, String str3, Object obj, int i) {
        X(tq5Var, str, tq5Var2, str2, null, 0L, str3, obj, i);
    }

    public final void a(hfb hfbVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.c = arrayList;
        }
        arrayList.add(hfbVar);
        if (this.A1) {
            hfbVar.a(this);
        }
    }

    public final void a0(tq5 tq5Var, String str, Drawable drawable, long j, String str2, Object obj, int i) {
        X(tq5Var, str, null, null, drawable, j, str2, obj, i);
    }

    public final void b() {
        sq5 z = sq5.z();
        z.s.b(new he4((Object) z, (Object) this, (int) this.w, (byte) 3));
    }

    public final void b0(tq5 tq5Var, String str, Drawable drawable, String str2, Object obj, int i) {
        X(tq5Var, str, null, null, drawable, 0L, str2, obj, i);
    }

    public final void c() {
        this.r = false;
        sq5.z().d(this, true);
        this.n = true;
    }

    public final void c0(String str, String str2, Drawable drawable, String str3, long j) {
        X(tq5.g(str), str2, null, null, drawable, j, str3, null, 1);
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

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == ws7.v4) {
            String str = (String) objArr[0];
            String str2 = this.l0;
            if (str2 != null && str2.equals(str)) {
                this.l0 = (String) objArr[1];
                tq5 tq5Var = (tq5) objArr[2];
                this.j0 = tq5Var;
                zq5 zq5Var = this.I;
                if (zq5Var != null) {
                    zq5Var.e = tq5Var;
                }
            }
            String str3 = this.U;
            if (str3 != null && str3.equals(str)) {
                this.U = (String) objArr[1];
                tq5 tq5Var2 = (tq5) objArr[2];
                this.S = tq5Var2;
                zq5 zq5Var2 = this.I;
                if (zq5Var2 != null) {
                    zq5Var2.a = tq5Var2;
                }
            }
            String str4 = this.c0;
            if (str4 == null || !str4.equals(str)) {
                return;
            }
            this.c0 = (String) objArr[1];
            tq5 tq5Var3 = (tq5) objArr[2];
            this.a0 = tq5Var3;
            zq5 zq5Var3 = this.I;
            if (zq5Var3 != null) {
                zq5Var3.c = tq5Var3;
                return;
            }
            return;
        }
        if (i == ws7.l1) {
            Integer num = (Integer) objArr[0];
            if (this.x < num.intValue()) {
                int intValue = this.H | num.intValue();
                this.H = intValue;
                if (intValue != 0) {
                    a79 x = x();
                    if (x != null && x.v()) {
                        x.stop();
                    }
                    tn l = l();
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
        if (i == ws7.m1) {
            Integer num2 = (Integer) objArr[0];
            if (this.x >= num2.intValue() || (i3 = this.H) == 0) {
                return;
            }
            int i4 = i3 & (~num2.intValue());
            this.H = i4;
            if (i4 == 0) {
                a79 x2 = x();
                if (x2 != null) {
                    x2.I = this.w0;
                }
                if (this.y0 && x2 != null && x2.v()) {
                    x2.start();
                }
                tn l2 = l();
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
                    ArrayList arrayList = ((hfb) this.c.get(i)).a;
                    if (arrayList != null) {
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((ffb) arrayList.get(i2)).a(false);
                        }
                    }
                }
            }
            this.c.clear();
        }
    }

    public final void e0(Drawable drawable) {
        boolean z = true;
        sq5.z().d(this, true);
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
        if (drawable2 instanceof ra9) {
            k08 k08Var = (k08) ((ra9) drawable2);
            ls3.q(k08Var.r.K1).v(k08Var);
            k08Var.n = null;
            k08Var.r = null;
        }
        if (drawable instanceof en) {
            en enVar = (en) drawable;
            if (this.A1) {
                enVar.a(this);
            }
        } else if (drawable instanceof tn) {
            tn tnVar = (tn) drawable;
            View view = this.e;
            if (tnVar.t0 == null) {
                tnVar.t0 = new WeakReference(view);
            }
            if (this.A1) {
                tnVar.e(this);
            }
            boolean z2 = this.z0 || tnVar.r0;
            if (!tnVar.r0) {
                tnVar.x0 = z2;
            }
            if (this.x0 && this.H == 0) {
                tnVar.j();
            }
            boolean z3 = this.A0;
            tnVar.H = z3;
            if (z3) {
                tnVar.x(false);
            }
        } else if (drawable instanceof a79) {
            a79 a79Var = (a79) drawable;
            if (this.A1) {
                a79Var.K0.add(this);
            }
            a79Var.I = this.w0;
            if (this.y0 && (!a79Var.v() || this.H == 0)) {
                a79Var.start();
            }
            a79Var.F(true);
        }
        this.g0 = null;
        this.f0 = null;
        this.d1.setShader(null);
        s0(drawable);
        w0(drawable);
        this.j0 = null;
        this.k0 = null;
        Drawable drawable3 = this.n0;
        if (drawable3 instanceof tn) {
            ((tn) drawable3).v(this);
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
        zq5 zq5Var = this.I;
        if (zq5Var != null) {
            zq5Var.a = null;
            zq5Var.c = null;
            zq5Var.e = null;
            zq5Var.g = null;
        }
        xq5 xq5Var = this.k1;
        if (xq5Var != null) {
            xq5Var.T(this, (this.e0 == null && this.q0 == null) ? false : true, true, false);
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
        sq5.z().d(this, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00b3, code lost:
    
        if ((r9 instanceof sx3) == false) goto L176;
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
        tn l;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        boolean z2;
        xq5 xq5Var;
        boolean z3;
        if (drawable != null && str != null && this.t0 == i2) {
            if (i == 0) {
                if (str.equals(this.U)) {
                    xq5 xq5Var2 = this.k1;
                    if (xq5Var2 != null) {
                        xq5Var2.t0(i, drawable);
                    }
                    if (drawable instanceof tn) {
                        tn tnVar = (tn) drawable;
                        tnVar.C(this.t1, this.u1);
                        if (tnVar.r0) {
                            sq5.z().D(this.U);
                        }
                        if (this.B1) {
                            z3 = !tnVar.s();
                            this.W = drawable;
                            if (drawable instanceof g94) {
                            }
                            w0(drawable);
                            if (z3) {
                            }
                            this.l1 = 1.0f;
                            this.m1 = 1.0f;
                            xq5Var = this.k1;
                            if (xq5Var != null) {
                            }
                            if (!(drawable instanceof en)) {
                            }
                            invalidate();
                            return true;
                        }
                        z3 = true;
                        this.W = drawable;
                        if (drawable instanceof g94) {
                        }
                        w0(drawable);
                        if (z3) {
                        }
                        this.l1 = 1.0f;
                        this.m1 = 1.0f;
                        xq5Var = this.k1;
                        if (xq5Var != null) {
                        }
                        if (!(drawable instanceof en)) {
                        }
                        invalidate();
                        return true;
                    }
                    sq5.z().D(this.U);
                    if (this.B1 && (drawable == this.W || this.l1 < 1.0f)) {
                        z3 = false;
                        this.W = drawable;
                        if (drawable instanceof g94) {
                            g94 g94Var = (g94) drawable;
                            this.Y = g94Var.b;
                            this.Z = g94Var.a;
                        }
                        w0(drawable);
                        if (z3 || !this.U0 || (((z || this.W0) && !this.Y0) || this.v1 == 0)) {
                            this.l1 = 1.0f;
                            this.m1 = 1.0f;
                        } else {
                            Drawable drawable5 = this.n0;
                            if (!(drawable5 instanceof a79) || !((a79) drawable5).q()) {
                                Drawable drawable6 = this.n0;
                                if (!(drawable6 instanceof tn) || !((tn) drawable6).s()) {
                                    if (this.W instanceof a79) {
                                        Drawable drawable7 = this.q0;
                                        if (!(drawable7 instanceof ke6)) {
                                            if (!(drawable7 instanceof ijb)) {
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
                        xq5Var = this.k1;
                        if (xq5Var != null) {
                            Drawable drawable9 = this.W;
                            xq5Var.T(this, (drawable9 == null && this.e0 == null && this.q0 == null && this.n0 == null) ? false : true, drawable9 == null && this.n0 == null, z);
                        }
                        if (!(drawable instanceof en)) {
                            en enVar = (en) drawable;
                            if (this.A1) {
                                enVar.a(this);
                            }
                        } else if (drawable instanceof tn) {
                            tn tnVar2 = (tn) drawable;
                            boolean z4 = this.z0;
                            if (!tnVar2.r0) {
                                tnVar2.x0 = z4;
                            }
                            if (this.A1) {
                                tnVar2.e(this);
                            }
                            if (this.x0 && this.H == 0) {
                                tnVar2.j();
                            }
                            boolean z5 = this.A0;
                            tnVar2.H = z5;
                            if (z5) {
                                tnVar2.x(false);
                            }
                            this.D0 = false;
                            View view = this.e;
                            if (view != null) {
                                view.invalidate();
                            }
                        } else if (drawable instanceof a79) {
                            a79 a79Var = (a79) drawable;
                            if (this.A1) {
                                a79Var.K0.add(this);
                            }
                            if (this.y0 && (!a79Var.v() || this.H == 0)) {
                                a79Var.start();
                            }
                            a79Var.F(true);
                            a79Var.G(this.B0);
                            a79Var.P = this.C0;
                            a79Var.G0 = this.b;
                            this.D0 = false;
                        }
                        invalidate();
                        return true;
                    }
                    z3 = true;
                    this.W = drawable;
                    if (drawable instanceof g94) {
                    }
                    w0(drawable);
                    if (z3) {
                    }
                    this.l1 = 1.0f;
                    this.m1 = 1.0f;
                    xq5Var = this.k1;
                    if (xq5Var != null) {
                    }
                    if (!(drawable instanceof en)) {
                    }
                    invalidate();
                    return true;
                }
            } else {
                if (i != 3) {
                    if (i == 1) {
                        if (this.e0 == null && ((this.W0 || (((l = l()) == null || !l.s()) && (((drawable2 = this.W) == null || (drawable2 instanceof tn)) && ((drawable3 = this.n0) == null || (drawable3 instanceof tn))))) && str.equals(this.c0))) {
                            xq5 xq5Var3 = this.k1;
                            if (xq5Var3 != null) {
                                xq5Var3.t0(i, drawable);
                            }
                            sq5.z().D(this.c0);
                            this.e0 = drawable;
                            if (drawable instanceof g94) {
                                g94 g94Var2 = (g94) drawable;
                                this.h0 = g94Var2.b;
                                this.i0 = g94Var2.a;
                            }
                            w0(drawable);
                            if (z || this.n1 == 2) {
                                this.l1 = 1.0f;
                                this.m1 = 1.0f;
                            } else {
                                Object obj = this.h;
                                if ((obj instanceof z77) && ((z77) obj).u4() && ((z77) this.h).B4()) {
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
                    xq5Var = this.k1;
                    if (xq5Var != null) {
                    }
                    if (!(drawable instanceof en)) {
                    }
                    invalidate();
                    return true;
                }
                if (str.equals(this.l0)) {
                    xq5 xq5Var4 = this.k1;
                    if (xq5Var4 != null) {
                        xq5Var4.t0(i, drawable);
                    }
                    if (drawable instanceof tn) {
                        tn tnVar3 = (tn) drawable;
                        tnVar3.C(this.t1, this.u1);
                        if (tnVar3.r0) {
                            sq5.z().D(this.l0);
                        }
                        if (this.B1 && (((z2 = (drawable4 = this.e0) instanceof tn)) || (this.W instanceof tn))) {
                            tnVar3.y(z2 ? ((tn) drawable4).c : 0L, true, true);
                        }
                    } else {
                        sq5.z().D(this.l0);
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
                    xq5Var = this.k1;
                    if (xq5Var != null) {
                    }
                    if (!(drawable instanceof en)) {
                    }
                    invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:230:0x0074, code lost:
    
        if (r3 != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01af A[Catch: Exception -> 0x02bf, TryCatch #0 {Exception -> 0x02bf, blocks: (B:13:0x0064, B:17:0x0070, B:19:0x0078, B:21:0x007c, B:23:0x0083, B:24:0x0086, B:26:0x008a, B:30:0x0092, B:31:0x00eb, B:33:0x00f3, B:35:0x0105, B:42:0x0115, B:45:0x011b, B:46:0x0122, B:53:0x015d, B:55:0x0280, B:58:0x0287, B:139:0x01af, B:141:0x01b3, B:144:0x01c6, B:176:0x017f, B:179:0x0185, B:187:0x0199, B:190:0x019f, B:199:0x027a, B:202:0x0293, B:204:0x0297, B:205:0x029c, B:215:0x00a4, B:218:0x00b3, B:220:0x00be, B:221:0x00c7, B:223:0x00cb, B:226:0x00d1, B:227:0x00da), top: B:12:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(Canvas canvas) {
        boolean z;
        int i;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        float f;
        a79 x;
        ArrayList arrayList;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        BitmapShader bitmapShader;
        boolean z4;
        Drawable drawable4;
        Drawable drawable5;
        float f2;
        float f3;
        BitmapShader bitmapShader2;
        BitmapShader bitmapShader3;
        float f4;
        boolean z5;
        Drawable drawable6;
        BitmapShader bitmapShader4;
        int i5;
        int i6;
        BitmapShader bitmapShader5;
        int[] iArr;
        float f5;
        float f6;
        Drawable drawable7;
        boolean z6;
        float f7;
        int[] iArr2;
        Drawable drawable8;
        boolean z7;
        BitmapShader bitmapShader6;
        int i7;
        Canvas canvas2;
        int i8;
        Drawable drawable9;
        int i9;
        boolean z8;
        float[] fArr;
        BitmapShader bitmapShader7;
        BitmapShader bitmapShader8;
        BitmapShader bitmapShader9;
        ImageReceiver imageReceiver = this;
        Canvas canvas3 = canvas;
        if (imageReceiver.K != null && imageReceiver.U != null) {
            canvas3.save();
            float f8 = imageReceiver.O0;
            float f9 = imageReceiver.P0;
            canvas3.clipRect(f8, f9, imageReceiver.Q0 + f8, imageReceiver.R0 + f9);
            canvas3.drawColor(-16777216);
        }
        try {
            tn l = imageReceiver.l();
            a79 x2 = imageReceiver.x();
            int[] iArr3 = imageReceiver.a1;
            drawable = imageReceiver.n0;
            BitmapShader bitmapShader10 = imageReceiver.o0;
            drawable2 = imageReceiver.W;
            BitmapShader bitmapShader11 = imageReceiver.X;
            drawable3 = imageReceiver.e0;
            bitmapShader = imageReceiver.f0;
            BitmapShader bitmapShader12 = imageReceiver.g0;
            z4 = imageReceiver.F0;
            drawable4 = imageReceiver.G0;
            drawable5 = imageReceiver.q0;
            f2 = imageReceiver.l1;
            f3 = imageReceiver.m1;
            bitmapShader2 = bitmapShader12;
            bitmapShader3 = imageReceiver.I0;
            f4 = imageReceiver.h1;
            z5 = ((l == null || l.s()) && (x2 == null || x2.q())) ? false : true;
            try {
                int[] iArr4 = !imageReceiver.Z0 ? null : iArr3;
                if (l != null) {
                    l.B(iArr4);
                }
                if (!z5 && !imageReceiver.D0) {
                    imageReceiver.D0 = true;
                    xq5 xq5Var = imageReceiver.k1;
                    if (xq5Var != null) {
                        xq5Var.I(imageReceiver);
                    }
                }
                boolean z9 = imageReceiver.W0;
                if (!z9 && !imageReceiver.X0 && drawable != null && !z5) {
                    int i10 = imageReceiver.Y;
                    i5 = imageReceiver.Z;
                    i6 = i10;
                    bitmapShader4 = bitmapShader10;
                    drawable6 = drawable;
                } else if (!z9 && drawable2 != null && (!z5 || drawable != null)) {
                    int i11 = imageReceiver.Y;
                    i5 = imageReceiver.Z;
                    bitmapShader4 = bitmapShader11;
                    drawable6 = drawable2;
                    z5 = false;
                    i6 = i11;
                } else if (drawable4 != null && !z4) {
                    int i12 = imageReceiver.Y;
                    i5 = imageReceiver.Z;
                    i6 = i12;
                    drawable6 = drawable4;
                    bitmapShader4 = bitmapShader3;
                } else if (drawable3 != null) {
                    int i13 = imageReceiver.h0;
                    i5 = imageReceiver.i0;
                    i6 = i13;
                    bitmapShader4 = bitmapShader;
                    drawable6 = drawable3;
                } else if (drawable5 instanceof BitmapDrawable) {
                    if (imageReceiver.p0 && bitmapShader2 == null) {
                        imageReceiver.w0(drawable5);
                        bitmapShader5 = imageReceiver.g0;
                    } else {
                        bitmapShader5 = bitmapShader2;
                    }
                    int i14 = imageReceiver.h0;
                    i5 = imageReceiver.i0;
                    i6 = i14;
                    bitmapShader4 = bitmapShader5;
                    bitmapShader2 = bitmapShader4;
                    drawable6 = drawable5;
                } else {
                    drawable6 = null;
                    bitmapShader4 = null;
                    i5 = 0;
                    i6 = 0;
                }
                float f10 = imageReceiver.q1;
                if (f10 > 0.0f) {
                    iArr = iArr4;
                    f5 = 1.0f;
                    f6 = Math.min((f10 * f2) + f2, 1.0f);
                } else {
                    iArr = iArr4;
                    f5 = 1.0f;
                    f6 = f2;
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (drawable6 != null) {
            float f11 = f5;
            if (imageReceiver.n1 != 0) {
                if (f3 == f11 || (!(drawable6 == drawable2 || drawable6 == drawable) || drawable5 == null)) {
                    int[] iArr5 = iArr;
                    f7 = f3;
                    iArr2 = iArr5;
                    drawable8 = drawable6;
                    z7 = z4;
                    z6 = z5;
                    bitmapShader6 = bitmapShader;
                    i7 = i5;
                } else {
                    if (imageReceiver.p0 && bitmapShader2 == null) {
                        imageReceiver.w0(drawable5);
                        bitmapShader2 = imageReceiver.g0;
                    }
                    int[] iArr6 = iArr;
                    f7 = f3;
                    iArr2 = iArr6;
                    drawable8 = drawable6;
                    z7 = z4;
                    BitmapShader bitmapShader13 = bitmapShader2;
                    z6 = z5;
                    bitmapShader6 = bitmapShader;
                    i7 = i5;
                    imageReceiver.i(canvas, drawable5, (int) (f4 * 255.0f), bitmapShader13, i6, i7);
                    bitmapShader2 = bitmapShader13;
                }
                try {
                } catch (Exception e3) {
                    e = e3;
                    imageReceiver = this;
                    canvas3 = canvas;
                    z = false;
                    qe4.g(e, true);
                    if (imageReceiver.K != null) {
                    }
                    if (z) {
                    }
                    return z;
                }
                if (!imageReceiver.p1) {
                    canvas2 = canvas;
                    i8 = i7;
                    drawable9 = drawable8;
                    i9 = i6;
                } else if (z6) {
                    Drawable drawable10 = drawable8;
                    imageReceiver.i(canvas, drawable10, (int) (f4 * 255.0f), bitmapShader4, i6, i7);
                    drawable7 = drawable10;
                } else {
                    i8 = i7;
                    Drawable drawable11 = drawable8;
                    i9 = i6;
                    if (f6 != 1.0f) {
                        if (drawable11 == drawable2 || drawable11 == drawable) {
                            if (drawable4 == null) {
                                if (drawable3 != null) {
                                    drawable5 = drawable3;
                                    bitmapShader8 = bitmapShader6;
                                    if (drawable5 != null) {
                                        int g = ((drawable5 instanceof ijb) || (drawable5 instanceof sx3)) ? (int) of4.g(1.0f, f6, f4, 255.0f) : (int) (f4 * f7 * 255.0f);
                                        drawable9 = drawable11;
                                        canvas2 = canvas;
                                        imageReceiver.i(canvas2, drawable5, g, bitmapShader8, imageReceiver.h0, imageReceiver.i0);
                                        if (g != 255 && (drawable5 instanceof sx3)) {
                                            drawable5.setAlpha(ws7.d4);
                                        }
                                    }
                                } else {
                                    if (drawable5 != null) {
                                        if (imageReceiver.p0 && bitmapShader2 == null) {
                                            imageReceiver.w0(drawable5);
                                            bitmapShader7 = imageReceiver.g0;
                                            bitmapShader9 = bitmapShader7;
                                            bitmapShader8 = bitmapShader9;
                                            if (drawable5 != null) {
                                            }
                                        }
                                        bitmapShader9 = bitmapShader2;
                                        bitmapShader8 = bitmapShader9;
                                        if (drawable5 != null) {
                                        }
                                    }
                                    drawable5 = null;
                                    bitmapShader8 = null;
                                    if (drawable5 != null) {
                                    }
                                }
                            }
                            drawable5 = drawable4;
                            bitmapShader8 = bitmapShader3;
                            if (drawable5 != null) {
                            }
                        } else {
                            if (drawable11 == drawable3 || drawable11 == drawable4) {
                                if (drawable5 != null) {
                                    if (imageReceiver.p0 && bitmapShader2 == null) {
                                        imageReceiver.w0(drawable5);
                                        bitmapShader7 = imageReceiver.g0;
                                        bitmapShader9 = bitmapShader7;
                                        bitmapShader8 = bitmapShader9;
                                        if (drawable5 != null) {
                                        }
                                    }
                                    bitmapShader9 = bitmapShader2;
                                    bitmapShader8 = bitmapShader9;
                                    if (drawable5 != null) {
                                    }
                                }
                            } else if (drawable11 == drawable5 && drawable4 != null) {
                                drawable5 = drawable4;
                                bitmapShader8 = bitmapShader3;
                                if (drawable5 != null) {
                                }
                            }
                            drawable5 = null;
                            bitmapShader8 = null;
                            if (drawable5 != null) {
                            }
                        }
                        if (drawable7 == null && z6) {
                            try {
                                imageReceiver.invalidate();
                            } catch (Exception e4) {
                                e = e4;
                                qe4.g(e, true);
                                if (imageReceiver.K != null) {
                                }
                                if (z) {
                                }
                                return z;
                            }
                        }
                        if (imageReceiver.K != null && imageReceiver.U != null) {
                            canvas3.restore();
                        }
                        if (z && imageReceiver.U0 && imageReceiver.c != null) {
                            i = 0;
                            while (i < imageReceiver.c.size()) {
                                hfb hfbVar = (hfb) imageReceiver.c.get(i);
                                ArrayList arrayList2 = hfbVar.a;
                                if (arrayList2 == null) {
                                    i2 = i;
                                    z2 = z;
                                } else {
                                    float alpha = imageReceiver.getAlpha();
                                    float q = imageReceiver.q();
                                    float r = imageReceiver.r();
                                    float f12 = imageReceiver.Q0;
                                    hfbVar.d = f12;
                                    float f13 = (16.0f * f12) / 9.0f;
                                    hfbVar.e = f13;
                                    float f14 = 2.0f;
                                    hfbVar.b = q - (f12 / 2.0f);
                                    hfbVar.c = r - (f13 / 2.0f);
                                    canvas3.save();
                                    canvas3.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w());
                                    int i15 = 0;
                                    while (i15 < arrayList2.size()) {
                                        ffb ffbVar = (ffb) arrayList2.get(i15);
                                        switch (ffbVar.a) {
                                            case 0:
                                                i3 = i;
                                                z3 = z;
                                                i4 = i15;
                                                f = f14;
                                                bac bacVar = (bac) ffbVar.d;
                                                vcb vcbVar = (vcb) ffbVar.c;
                                                l89 l89Var = (l89) ffbVar.e;
                                                en enVar = l89Var.b;
                                                ImageReceiver imageReceiver2 = enVar != null ? enVar.k : l89Var.a;
                                                if (imageReceiver2 != null && imageReceiver2.C() && imageReceiver2.B() && ((x = imageReceiver2.x()) == null || !x.u())) {
                                                    hfb hfbVar2 = ffbVar.b;
                                                    double d = hfbVar2.b;
                                                    double d2 = hfbVar2.d;
                                                    s9c s9cVar = bacVar.coordinates;
                                                    float f15 = (float) (((s9cVar.x * d2) / 100.0d) + d);
                                                    double d3 = hfbVar2.c;
                                                    arrayList = arrayList2;
                                                    double d4 = hfbVar2.e;
                                                    float f16 = (float) (((s9cVar.y * d4) / 100.0d) + d3);
                                                    float f17 = ((float) ((d2 * s9cVar.w) / 100.0d)) / f;
                                                    float f18 = ((float) ((s9cVar.h * d4) / 100.0d)) / f;
                                                    vcbVar.setBounds((int) (f15 - f17), (int) (f16 - f18), (int) (f17 + f15), (int) (f18 + f16));
                                                    vcbVar.e = (int) (alpha * 255.0f);
                                                    canvas3.save();
                                                    double d5 = bacVar.coordinates.rotation;
                                                    if (d5 != 0.0d) {
                                                        canvas3.rotate((float) d5, f15, f16);
                                                    }
                                                    Rect rect = pm.Q;
                                                    float height = (vcbVar.getBounds().height() * 0.61f) / f;
                                                    rect.set((int) (vcbVar.getBounds().centerX() - height), (int) (vcbVar.getBounds().centerY() - height), (int) (vcbVar.getBounds().centerX() + height), (int) (vcbVar.getBounds().centerY() + height));
                                                    vcbVar.c(1.0f);
                                                    vcbVar.draw(canvas3);
                                                    l89Var.c(rect);
                                                    l89Var.h = alpha;
                                                    l89Var.d(vcbVar.a == 1 ? -1 : -16777216);
                                                    l89Var.a(canvas3);
                                                    canvas3.restore();
                                                    break;
                                                }
                                                arrayList = arrayList2;
                                                break;
                                            default:
                                                hfb hfbVar3 = ffbVar.b;
                                                double d6 = hfbVar3.b;
                                                double d7 = hfbVar3.d;
                                                f = f14;
                                                eac eacVar = (eac) ffbVar.d;
                                                s9c s9cVar2 = eacVar.coordinates;
                                                i3 = i;
                                                float f19 = (float) (((s9cVar2.x * d7) / 100.0d) + d6);
                                                double d8 = hfbVar3.c;
                                                float f20 = hfbVar3.e;
                                                z3 = z;
                                                i4 = i15;
                                                double d9 = f20;
                                                float f21 = (float) (((s9cVar2.y * d9) / 100.0d) + d8);
                                                float f22 = (float) ((d7 * s9cVar2.w) / 100.0d);
                                                float f23 = (float) ((s9cVar2.h * d9) / 100.0d);
                                                canvas3.save();
                                                canvas3.translate(f19, f21);
                                                gfb gfbVar = (gfb) ffbVar.c;
                                                float min = Math.min(f22 / ((gfbVar.getWidthInternal() - gfbVar.getPaddingLeft()) - gfbVar.getPaddingRight()), f23 / ((gfbVar.getHeightInternal() - gfbVar.getPaddingTop()) - gfbVar.getPaddingBottom()));
                                                canvas3.scale(min, min);
                                                double d10 = eacVar.coordinates.rotation;
                                                if (d10 != 0.0d) {
                                                    canvas3.rotate((float) d10);
                                                }
                                                canvas3.translate(((-r1) / f) - gfbVar.getPaddingLeft(), ((-r7) / f) - gfbVar.getPaddingTop());
                                                gfbVar.a(canvas3);
                                                canvas3.restore();
                                                arrayList = arrayList2;
                                                break;
                                        }
                                        i15 = i4 + 1;
                                        z = z3;
                                        arrayList2 = arrayList;
                                        i = i3;
                                        f14 = f;
                                    }
                                    i2 = i;
                                    z2 = z;
                                    canvas3.restore();
                                }
                                i = i2 + 1;
                                imageReceiver = this;
                                z = z2;
                            }
                        }
                        return z;
                    }
                    drawable9 = drawable11;
                    canvas2 = canvas;
                }
                if (imageReceiver.q1 <= 0.0f || f6 >= 1.0f || !z7) {
                    z8 = false;
                } else {
                    canvas2.save();
                    imageReceiver.g1.rewind();
                    RectF rectF = pm.P;
                    float f24 = imageReceiver.O0;
                    float f25 = imageReceiver.P0;
                    rectF.set(f24, f25, imageReceiver.Q0 + f24, imageReceiver.R0 + f25);
                    int i16 = 0;
                    while (true) {
                        int length = iArr2.length;
                        fArr = P1;
                        if (i16 >= length) {
                            break;
                        }
                        int i17 = i16 << 1;
                        float f26 = iArr2[i16];
                        fArr[i17] = f26;
                        fArr[i17 + 1] = f26;
                        i16++;
                    }
                    imageReceiver.g1.addRoundRect(pm.P, fArr, Path.Direction.CW);
                    canvas2.clipPath(imageReceiver.g1);
                    float interpolation = ((1.0f - t43.i.getInterpolation(f2)) * imageReceiver.q1) + 1.0f;
                    canvas2.scale(interpolation, interpolation, imageReceiver.q(), imageReceiver.r());
                    z8 = true;
                }
                Drawable drawable12 = drawable9;
                imageReceiver.i(canvas2, drawable12, (int) (f4 * f6 * 255.0f), bitmapShader4, i9, i8);
                if (z8) {
                    canvas.restore();
                }
                imageReceiver = this;
                drawable7 = drawable12;
            } else {
                Drawable drawable13 = drawable6;
                z6 = z5;
                imageReceiver = this;
                imageReceiver.i(canvas, drawable13, (int) (f4 * 255.0f), bitmapShader4, i6, i5);
                drawable7 = drawable13;
            }
            imageReceiver.d(z6 && imageReceiver.p1);
            canvas3 = canvas;
        } else {
            drawable7 = drawable6;
            z6 = z5;
            if (drawable5 == null) {
                canvas3 = canvas;
                imageReceiver.d(z6);
                z = false;
                if (drawable7 == null) {
                    imageReceiver.invalidate();
                }
                if (imageReceiver.K != null) {
                    canvas3.restore();
                }
                if (z) {
                    i = 0;
                    while (i < imageReceiver.c.size()) {
                    }
                }
                return z;
            }
            if (drawable5 instanceof qkf) {
                ((qkf) drawable5).e = imageReceiver;
            }
            canvas3 = canvas;
            imageReceiver.i(canvas3, drawable5, (int) (f4 * 255.0f), null, imageReceiver.h0, imageReceiver.i0);
            imageReceiver.d(z6);
        }
        z = true;
        if (drawable7 == null) {
        }
        if (imageReceiver.K != null) {
        }
        if (z) {
        }
        return z;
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
        if (bitmapDrawable instanceof a79) {
            ((a79) bitmapDrawable).m(canvas, null, this.s);
        } else if (bitmapDrawable instanceof tn) {
            ((tn) bitmapDrawable).l(canvas, this.s);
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

    @Override // mn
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
        ijb ijbVar;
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
        if (this.H1 != null && (drawable instanceof BitmapDrawable) && !(drawable instanceof a79)) {
            if (!(drawable instanceof tn)) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (bitmap == null || bitmap.isRecycled()) {
                    return;
                }
                this.H1.g(canvas, bitmap, null, -1, i / 255.0f, i2, i3);
                return;
            }
            tn tnVar = (tn) drawable;
            tnVar.a = this.D1;
            this.I1 = i / 255.0f;
            this.J1 = tnVar.d[2];
            tnVar.N0 = this.K1;
            tnVar.draw(canvas);
            tnVar.N0 = null;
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
                rectF.set(vp1.x(f10, f14, 2.0f, f7), vp1.x(f9, f15, 2.0f, f8), of4.y(f10, f14, 2.0f, f7), of4.y(f9, f15, 2.0f, f8));
            } else {
                rectF.set(f7, f8, f10 + f7, f8 + f9);
            }
            drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            if (!this.U0 || canvas == null) {
                return;
            }
            if (drawable instanceof ijb) {
                ijbVar = (ijb) drawable;
                ijbVar.j = this;
            } else {
                if (drawable instanceof qj2) {
                    Drawable drawable2 = ((qj2) drawable).a;
                    if (drawable2 instanceof ijb) {
                        ijbVar = (ijb) drawable2;
                        ijbVar.j = this;
                    }
                }
                ijbVar = null;
            }
            if (colorFilter2 != null) {
                drawable.setColorFilter(colorFilter2);
            }
            try {
                drawable.setAlpha(i);
                drawable.draw(canvas);
            } catch (Exception e) {
                qe4.g(e, true);
            }
            if (ijbVar != null) {
                ijbVar.j = null;
                return;
            }
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        int[] iArr2 = iArr;
        boolean z6 = drawable instanceof a79;
        if (z6) {
            ((a79) drawable).a = this.D1;
        } else if (drawable instanceof tn) {
            ((tn) drawable).a = this.D1;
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
                z = bitmapDrawable instanceof tn;
                if (!z || (bitmapDrawable instanceof a79)) {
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
                    z3 = bitmapDrawable instanceof yq5;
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
                        rectF.set(vp1.x(f10, f23, 2.0f, f7), vp1.x(f9, f24, 2.0f, f8), of4.y(f10, f23, 2.0f, f7), of4.y(f9, f24, 2.0f, f8));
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
                                    qe4.g(e2, true);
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
                                rectF.set(of4.z(f30, f6, 2.0f, f7), f8, of4.y(f30, f6, 2.0f, f7), f8 + f18);
                                f5 = f18;
                            } else {
                                f6 = f17;
                                float f31 = (int) (intrinsicWidth / f21);
                                f5 = f18;
                                rectF.set(f7, of4.z(f31, f5, 2.0f, f8), f7 + f6, of4.y(f31, f5, 2.0f, f8));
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
                                float f34 = ((pm.x << 1) + f6) / f6;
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
                                        rectF.set(of4.z(f38, f6, 2.0f, f7), f8, of4.y(f38, f6, 2.0f, f7), f8 + f5);
                                    } else {
                                        height = (int) (height / f35);
                                        float f39 = height;
                                        rectF.set(f7, of4.z(f39, f5, 2.0f, f8), f7 + f6, of4.y(f39, f5, 2.0f, f8));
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
                                        RectF rectF3 = pm.P;
                                        rectF3.set(rectF2);
                                        rectF3.inset((-((rectF.width() * 1.2f) - rectF.width())) / 2.0f, (-((rectF.height() * 1.2f) - rectF.height())) / 2.0f);
                                        canvas.drawRect(rectF3, paint);
                                    } else {
                                        canvas.drawRect(rectF2, paint);
                                    }
                                } catch (Exception e3) {
                                    I(bitmapDrawable);
                                    qe4.g(e3, true);
                                }
                            }
                        }
                    }
                } else if (z7) {
                    float max3 = Math.max(f21, f22);
                    canvas.save();
                    float f44 = (int) (intrinsicHeight / max3);
                    float f45 = (int) (intrinsicWidth / max3);
                    rectF.set(vp1.x(f10, f44, 2.0f, f7), vp1.x(f9, f45, 2.0f, f8), of4.y(f10, f44, 2.0f, f7), of4.y(f9, f45, 2.0f, f8));
                    bitmapDrawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    if (z2) {
                        ((tn) bitmapDrawable).z(rectF.left, rectF.top, rectF.width(), rectF.height());
                    }
                    if (this.U0) {
                        try {
                            bitmapDrawable.setAlpha(i);
                            h(canvas, bitmapDrawable, i);
                        } catch (Exception e4) {
                            I(bitmapDrawable);
                            qe4.g(e4, true);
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
                            rectF.set(of4.z(f47, f10, 2.0f, f7), f8, of4.y(f47, f10, 2.0f, f7), f8 + f9);
                        } else {
                            float f48 = (int) (intrinsicWidth / f2);
                            rectF.set(f7, of4.z(f48, f9, 2.0f, f8), f7 + f10, of4.y(f48, f9, 2.0f, f8));
                        }
                        if (z2) {
                            ((tn) bitmapDrawable).z(f7, f8, f10, f9);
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
                                        bitmapDrawable.getPaint().setBlendMode(c85.f(this.J));
                                    } else {
                                        bitmapDrawable.getPaint().setBlendMode(null);
                                    }
                                } catch (Exception e5) {
                                    I(bitmapDrawable);
                                    qe4.g(e5, true);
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
                            float f49 = -pm.x;
                            rectF.inset(f49, f49);
                        }
                        if (z2) {
                            ((tn) bitmapDrawable).z(f7, f8, f10, f9);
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
                                        bitmapDrawable.getPaint().setBlendMode(c85.f(this.J));
                                    } else {
                                        bitmapDrawable.getPaint().setBlendMode(null);
                                    }
                                } catch (Exception e6) {
                                    I(bitmapDrawable);
                                    qe4.g(e6, true);
                                }
                            }
                            h(canvas, bitmapDrawable, i);
                        }
                        canvas.restore();
                    }
                }
                if (!z6) {
                    ((a79) drawable).a = false;
                    return;
                } else {
                    if (drawable instanceof tn) {
                        ((tn) drawable).a = false;
                        return;
                    }
                    return;
                }
            }
            paint2.setBlendMode(c85.f(obj));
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
        z = bitmapDrawable instanceof tn;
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

    public final en k() {
        Drawable drawable = this.n0;
        if (drawable instanceof en) {
            return (en) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof en) {
            return (en) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof en) {
            return (en) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof en) {
            return (en) drawable4;
        }
        return null;
    }

    public final void k0(int i) {
        this.x = i;
        if (this.A1) {
            this.H = ws7.e().p & (~this.x);
        }
    }

    public final tn l() {
        Drawable drawable = this.n0;
        if (drawable instanceof tn) {
            return (tn) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof tn) {
            return (tn) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof tn) {
            return (tn) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof tn) {
            return (tn) drawable4;
        }
        return null;
    }

    public final void l0(long j, long j2) {
        this.t1 = j;
        this.u1 = j2;
        Drawable drawable = this.n0;
        if (drawable instanceof tn) {
            ((tn) drawable).C(j, j2);
        }
    }

    public final Bitmap m() {
        a79 x = x();
        if (x != null && x.q()) {
            if (x.U != null) {
                return x.U;
            }
            if (x.V != null) {
                return x.V;
            }
            return null;
        }
        tn l = l();
        if (l != null && l.s()) {
            return l.m();
        }
        Drawable drawable = this.n0;
        if ((drawable instanceof BitmapDrawable) && !(drawable instanceof tn) && !(drawable instanceof a79)) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Drawable drawable2 = this.W;
        if ((drawable2 instanceof BitmapDrawable) && !(drawable2 instanceof tn) && !(drawable instanceof a79)) {
            return ((BitmapDrawable) drawable2).getBitmap();
        }
        Drawable drawable3 = this.e0;
        if ((drawable3 instanceof BitmapDrawable) && !(drawable3 instanceof tn) && !(drawable instanceof a79)) {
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
        tn l = l();
        if (l != null) {
            int i = this.Y;
            return (i % 360 == 0 || i % 360 == 180) ? l.getIntrinsicHeight() : l.getIntrinsicWidth();
        }
        a79 x = x();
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
        tn l = l();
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
    public final vq5 o() {
        Bitmap bitmap;
        String str;
        Bitmap bitmap2;
        String str2;
        tn l = l();
        a79 x = x();
        int i = 0;
        if (x != null && x.q()) {
            bitmap = x.U != null ? x.U : x.V != null ? x.V : null;
        } else if (l == null || !l.s()) {
            Drawable drawable = this.n0;
            if (!(drawable instanceof BitmapDrawable) || (drawable instanceof tn) || (drawable instanceof a79)) {
                Drawable drawable2 = this.W;
                if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof tn) || (drawable instanceof a79)) {
                    Drawable drawable3 = this.e0;
                    if (!(drawable3 instanceof BitmapDrawable) || (drawable3 instanceof tn) || (drawable instanceof a79)) {
                        Drawable drawable4 = this.q0;
                        if (!(drawable4 instanceof BitmapDrawable)) {
                            bitmap = null;
                            str = null;
                            if (bitmap != null) {
                                return new vq5(bitmap, str, i);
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
                return new vq5(Bitmap.createBitmap(bitmap), null, i);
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
        tn l = l();
        if (l != null) {
            int i = this.Y;
            return (i % 360 == 0 || i % 360 == 180) ? l.getIntrinsicWidth() : l.getIntrinsicHeight();
        }
        a79 x = x();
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
        vz vzVar;
        Drawable drawable2 = this.q0;
        if (drawable != drawable2) {
            if (!(drawable2 instanceof vz)) {
                vzVar = null;
            } else if (drawable2.equals(drawable)) {
                return;
            } else {
                vzVar = (vz) this.q0;
            }
            this.q0 = drawable;
            if (this.A1 && (drawable instanceof vz)) {
                ((vz) drawable).c(this);
            }
            if (!this.A1 || vzVar == null) {
                return;
            }
            vzVar.b(this);
        }
    }

    public void setAlpha(float f) {
        this.h1 = f;
    }

    public final vq5 t() {
        String str;
        Drawable drawable = this.n0;
        if (!(drawable instanceof BitmapDrawable) || (drawable instanceof tn) || (drawable instanceof a79)) {
            Drawable drawable2 = this.W;
            if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof tn) || (drawable instanceof a79)) {
                drawable2 = this.e0;
                if (!(drawable2 instanceof BitmapDrawable) || (drawable2 instanceof tn) || (drawable instanceof a79)) {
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
        vq5 vq5Var = new vq5();
        vq5Var.d = drawable;
        vq5Var.a = str;
        vq5Var.e = 0;
        if (str != null) {
            sq5.z().D(vq5Var.a);
        }
        return vq5Var;
    }

    public final void t0(boolean z, boolean z2) {
        if (this.U0 != z) {
            this.U0 = z;
            if (z2) {
                invalidate();
                k09 k09Var = this.L1;
                if (k09Var != null) {
                    k09Var.run();
                }
            }
        }
    }

    public final float u() {
        float width;
        float height;
        int i = this.Y % ws7.J2;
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
        tn l = l();
        if (l != null) {
            boolean z2 = this.z0;
            if (!l.r0) {
                l.x0 = z2;
            }
            l.start();
            return;
        }
        a79 x = x();
        if (x == null || x.m0) {
            return;
        }
        x.D(z);
    }

    public final float v() {
        return this.O0 + this.Q0;
    }

    public final void v0() {
        tn l = l();
        if (l != null) {
            l.stop();
            return;
        }
        a79 x = x();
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
            if (!(drawable instanceof qj2)) {
                if (!(drawable instanceof BitmapDrawable) && !(drawable instanceof nd0)) {
                    P(drawable, null);
                    return;
                }
                if (drawable instanceof nd0) {
                    ((nd0) drawable).r = y[0];
                    return;
                }
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable instanceof a79) {
                    return;
                }
                if (bitmapDrawable instanceof tn) {
                    ((tn) drawable).B(y);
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
            qj2 qj2Var = (qj2) drawable;
            float f = y[0];
            float f2 = y[1];
            float f3 = y[2];
            float f4 = y[3];
            float[] fArr = qj2Var.f;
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
            qj2Var.e = f > 0.0f || f2 > 0.0f || f3 > 0.0f || f4 > 0.0f;
            qj2Var.a();
        }
    }

    public final a79 x() {
        Drawable drawable = this.n0;
        if (drawable instanceof a79) {
            return (a79) drawable;
        }
        Drawable drawable2 = this.W;
        if (drawable2 instanceof a79) {
            return (a79) drawable2;
        }
        Drawable drawable3 = this.e0;
        if (drawable3 instanceof a79) {
            return (a79) drawable3;
        }
        Drawable drawable4 = this.q0;
        if (drawable4 instanceof a79) {
            return (a79) drawable4;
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
