// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextUtils;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import j$.util.Comparator$-CC;
import j$.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class u1g extends View {
    public static final /* synthetic */ int M1 = 0;
    public float A0;
    public yh5 A1;
    public float B0;
    public yh5 B1;
    public float C0;
    public final ne C1;
    public float D0;
    public final gc D1;
    public float E0;
    public final m1g E1;
    public float F0;
    public final m1g F1;
    public float G0;
    public long G1;
    public final Paint H;
    public float H0;
    public boolean H1;
    public final RectF I;
    public float I0;
    public final wq9 I1;
    public final Paint J;
    public float J0;
    public final RectF J1;
    public final Paint K;
    public float K0;
    public final Paint K1;
    public final RectF L;
    public float L0;
    public final Rect L1;
    private final Path M;
    public float M0;
    public final float[] N;
    public float N0;
    public final int[] O;
    public byte O0;
    public final p1g P;
    public boolean P0;
    public final p1g Q;
    public long Q0;
    public final s1g R;
    public long R0;
    public final s1g S;
    public VelocityTracker S0;
    public final s1g T;
    public String T0;
    public final s1g U;
    public String U0;
    public final s1g V;
    public long V0;
    public final ArrayList W;
    public t1g W0;
    public t1g X0;
    public float Y0;
    public float Z0;
    public final e a;
    private final Path a0;
    public float a1;
    public final boolean b;
    public final Paint b0;
    public boolean b1;
    public final e0g c;
    public final LinearGradient c0;
    public float c1;
    public final lq8 d;
    public final Matrix d0;
    public float d1;
    public final SharedPreferences e;
    public float e0;
    public boolean e1;
    public final LinkedHashMap f;
    public float f0;
    public tud f1;
    public final s1g g0;
    public String g1;
    public final ArrayList h;
    public final Paint h0;
    public boolean h1;
    public final n39 i0;
    public boolean i1;
    public boolean j0;
    public int j1;
    public t1g k0;
    public final m1g k1;
    public t1g l0;
    public boolean l1;
    public boolean m0;
    public boolean m1;
    public final ArrayList n;
    public final Paint n0;
    public boolean n1;
    public final Paint o0;
    public t1g o1;
    public final Paint p0;
    public k1g p1;
    public boolean q0;
    public float[] q1;
    public final Matrix r;
    public boolean r0;
    public float r1;
    public final Matrix s;
    public boolean s0;
    public final float[] s1;
    public boolean t0;
    public final s1g t1;
    public boolean u0;
    public final s1g u1;
    public boolean v0;
    public final Paint v1;
    public final Matrix w;
    public boolean w0;
    public final Paint w1;
    public final Matrix x;
    public boolean x0;
    public final Matrix x1;
    public final Paint y;
    public boolean y0;
    private final Path y1;
    public int z0;
    public final RectF z1;

    public u1g(e eVar, e0g e0gVar, lq8 lq8Var, tud tudVar) {
        super(eVar.getContext());
        SharedPreferences sharedPreferences;
        this.f = new LinkedHashMap();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.r = new Matrix();
        this.s = new Matrix();
        this.w = new Matrix();
        this.x = new Matrix();
        byte b = 3;
        this.y = new Paint(3);
        this.H = new Paint(3);
        this.I = new RectF();
        byte b2 = 1;
        Paint paint = new Paint(1);
        this.J = paint;
        Paint paint2 = new Paint(1);
        this.K = paint2;
        this.L = new RectF();
        this.M = new Path();
        this.N = new float[450];
        this.O = new int[jq7.B3];
        this.R = new s1g(0.0f, 260.0f, 0.78f);
        this.S = new s1g(0.0f, 420.0f, 0.72f);
        this.T = new s1g(1.0f, 420.0f, 0.38f);
        this.U = new s1g(0.0f, 170.0f, 0.42f);
        this.V = new s1g(0.0f, 170.0f, 0.42f);
        this.W = new ArrayList();
        this.a0 = new Path();
        Paint paint3 = new Paint(1);
        this.b0 = paint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, 16777215, 352321535, 16777215, 16777215}, new float[]{0.0f, 0.36f, 0.5f, 0.64f, 1.0f}, Shader.TileMode.CLAMP);
        this.c0 = linearGradient;
        this.d0 = new Matrix();
        this.g0 = new s1g(0.0f, 120.0f, 1.0f);
        this.h0 = new Paint(1);
        this.n0 = new Paint(1);
        this.o0 = new Paint(1);
        this.p0 = new Paint(1);
        this.Y0 = 1.0f;
        this.Z0 = 0.5f;
        this.a1 = 0.5f;
        this.k1 = new m1g(this, b2);
        this.s1 = new float[3];
        this.t1 = new s1g(0.0f, 260.0f, 1.0f);
        this.u1 = new s1g(0.0f, 220.0f, 1.0f);
        Paint paint4 = new Paint(1);
        this.v1 = paint4;
        Paint paint5 = new Paint(1);
        this.w1 = paint5;
        this.x1 = new Matrix();
        this.y1 = new Path();
        this.z1 = new RectF();
        this.C1 = new ne(this, b);
        this.D1 = new gc(this, (byte) 15);
        this.E1 = new m1g(this, (byte) 2);
        this.F1 = new m1g(this, b);
        this.I1 = new wq9(this, (byte) 28);
        this.J1 = new RectF();
        Paint paint6 = new Paint(1);
        this.K1 = paint6;
        paint6.setColor(-16777216);
        paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.L1 = new Rect();
        this.a = eVar;
        byte b3 = 0;
        boolean z = tudVar != null;
        this.b = z;
        n39 n39Var = new n39(R.raw.wallet_gift_trash, pm.M(42.0f), pm.M(42.0f), true, null);
        this.i0 = n39Var;
        n39Var.N(this);
        this.c = e0gVar;
        this.d = lq8Var;
        paint3.setShader(linearGradient);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        if (z) {
            sharedPreferences = null;
        } else {
            sharedPreferences = getContext().getSharedPreferences("wallet_card_stickers_" + eVar.getCurrentAccount() + "_" + c.F(eVar.getCurrentAccount()).A(), 0);
        }
        this.e = sharedPreferences;
        this.T0 = z ? null : sharedPreferences.getString("style", null);
        this.l1 = (z || rd7.g1().getBoolean("walletcardstickerhint", false)) ? false : true;
        Paint.Style style = Paint.Style.STROKE;
        paint4.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint4.setStrokeCap(cap);
        paint4.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(-1);
        setImportantForAccessibility(2);
        setTranslationZ(pm.M(24.0f));
        paint.setStyle(style);
        paint.setStrokeCap(cap);
        paint2.setTypeface(pm.o());
        p1g p1gVar = new p1g(this, getContext(), b3);
        this.Q = p1gVar;
        p1g p1gVar2 = new p1g(this, getContext(), b2);
        this.P = p1gVar2;
        p1gVar.setTag(yzf.r0);
        e0gVar.getFrontFace().addView(p1gVar, 0, f2i.c(-1.0f, -1));
        e0gVar.getFrontFace().addView(p1gVar2, e0gVar.getStickerLayerIndex(), f2i.c(-1.0f, -1));
        if (z) {
            p1gVar2.addOnLayoutChangeListener(new fl1(this, (byte) 14));
            d(tudVar);
            return;
        }
        int currentAccount = eVar.getCurrentAccount();
        rd7 w1 = rd7.w1(currentAccount);
        long e = yhf.h(currentAccount).e();
        x8d c2 = w1.c2(e);
        if (c2 == null) {
            w1.i3(w1.b2(Long.valueOf(e)), 0, true, new owf(this, b2));
            return;
        }
        this.G1 = SystemClock.elapsedRealtime();
        tud tudVar2 = c2.wallet_card;
        d(tudVar2 == null ? new vud() : tudVar2);
    }

    public static boolean G(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int lastIndexOf = str.lastIndexOf(45);
        Set set = (Set) rd7.w1(i).r4.G0.g;
        if (set != null) {
            if (lastIndexOf > 0) {
                str = str.substring(0, lastIndexOf);
            }
            if (set.contains(str)) {
                return true;
            }
        }
        return false;
    }

    public static Path I(t1g t1gVar) {
        Bitmap bitmap;
        int i;
        int i2;
        boolean z;
        int i3;
        if (t1gVar == null || t1gVar.F != null || (bitmap = t1gVar.u) == null) {
            if (t1gVar == null) {
                return null;
            }
            return t1gVar.F;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, 128, 128, true);
        int[] iArr = new int[TLObject.FLAG_14];
        createScaledBitmap.getPixels(iArr, 0, 128, 0, 0, 128, 128);
        if (createScaledBitmap != t1gVar.u) {
            createScaledBitmap.recycle();
        }
        boolean[] zArr = new boolean[TLObject.FLAG_14];
        int i4 = -1;
        for (int i5 = 0; i5 < 16384; i5++) {
            boolean z2 = (iArr[i5] >>> 24) >= 110;
            zArr[i5] = z2;
            if (i4 < 0 && z2) {
                i4 = i5;
            }
        }
        if (i4 < 0) {
            return null;
        }
        int i6 = 8;
        int[] iArr2 = {-1, -1, 0, 1, 1, 1, 0, -1};
        int[] iArr3 = {0, -1, -1, -1, 0, 1, 1, 1};
        int i7 = i4 % 128;
        int i8 = i4 / 128;
        int i9 = i7 - 1;
        float[] fArr = new float[512];
        int i10 = i8;
        int i11 = i10;
        int i12 = i7;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (i13 >= 20000) {
                i = 0;
                break;
            }
            int i15 = i14 << 1;
            i = 0;
            if (i15 + 2 > fArr.length) {
                fArr = Arrays.copyOf(fArr, fArr.length << 1);
            }
            fArr[i15] = i12 + 0.5f;
            fArr[i15 + 1] = i10 + 0.5f;
            i14++;
            int i16 = 0;
            while (i16 < i6 && (iArr2[i16] != i9 - i12 || iArr3[i16] != i11 - i10)) {
                i16++;
            }
            int i17 = 1;
            while (true) {
                if (i17 > i6) {
                    i2 = i6;
                    z = false;
                    break;
                }
                int i18 = (i16 + i17) % i6;
                i2 = i6;
                int i19 = i12 + iArr2[i18];
                int i20 = i16;
                int i21 = i10 + iArr3[i18];
                if (i19 >= 0 && i21 >= 0) {
                    i3 = i17;
                    if (i19 < 128 && i21 < 128 && zArr[(i21 << 7) + i19]) {
                        int i22 = (i18 + 7) % 8;
                        int i23 = i12 + iArr2[i22];
                        i11 = i10 + iArr3[i22];
                        i10 = i21;
                        i9 = i23;
                        i12 = i19;
                        z = true;
                        break;
                    }
                } else {
                    i3 = i17;
                }
                i17 = i3 + 1;
                i6 = i2;
                i16 = i20;
            }
            if (!z || (i12 == i7 && i10 == i8)) {
                break;
            }
            i13++;
            i6 = i2;
        }
        int i24 = (i14 + 1) / 2;
        if (i24 < 3) {
            return null;
        }
        float[] fArr2 = new float[i24 << 1];
        for (int i25 = i; i25 < i14; i25 += 2) {
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i26 = -3; i26 <= 3; i26++) {
                int i27 = ((((i25 + i26) % i14) + i14) % i14) << 1;
                f += fArr[i27];
                f2 += fArr[i27 + 1];
            }
            fArr2[i25] = ((f / 7.0f) / 128.0f) - 0.5f;
            fArr2[i25 + 1] = ((f2 / 7.0f) / 128.0f) - 0.5f;
        }
        Path path = new Path();
        path.moveTo((fArr2[i] + fArr2[2]) / 2.0f, (fArr2[1] + fArr2[3]) / 2.0f);
        int i28 = 1;
        while (i28 <= i24) {
            int i29 = i28 % i24;
            i28++;
            int i30 = i29 << 1;
            float f3 = fArr2[i30];
            float f4 = fArr2[i30 + 1];
            int i31 = (i28 % i24) << 1;
            path.quadTo(f3, f4, (fArr2[i31] + f3) / 2.0f, (fArr2[i31 + 1] + f4) / 2.0f);
        }
        path.close();
        t1gVar.F = path;
        return path;
    }

    public static void K(yh5 yh5Var, float f, float f2) {
        o(yh5Var, 3);
        yh5Var.q(0.0f, f - yh5Var.getPaddingLeft());
        yh5Var.setTranslationY(f2 - yh5Var.getLayoutParams().height);
        yh5Var.invalidate();
    }

    public static double O(float f) {
        return Math.round(f * 100.0f) / 100.0d;
    }

    public static String U(tud tudVar) {
        StringBuilder sb = new StringBuilder();
        ArrayList<uud> arrayList = tudVar.stickers;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                uud uudVar = arrayList.get(i);
                i++;
                uud uudVar2 = uudVar;
                bvd bvdVar = uudVar2.nft;
                if (bvdVar != null) {
                    sb.append(bvdVar.address);
                    sb.append(':');
                    sb.append(z(uudVar2.coordinates));
                    sb.append(';');
                }
            }
        }
        sb.append("bg:");
        bvd bvdVar2 = tudVar.bg_nft_item;
        sb.append(bvdVar2 == null ? null : bvdVar2.address);
        return sb.toString();
    }

    public static boolean b(t1g t1gVar) {
        bvd bvdVar;
        return (t1gVar == null || (bvdVar = t1gVar.b) == null || bvdVar.gift == null) ? false : true;
    }

    public static float c(float f) {
        float f2 = f % 360.0f;
        if (f2 > 180.0f) {
            f2 -= 360.0f;
        }
        return f2 < -180.0f ? f2 + 360.0f : f2;
    }

    public static void g0(int i, tud tudVar) {
        x8d c2 = rd7.w1(i).c2(yhf.h(i).e());
        if (c2 == null) {
            return;
        }
        c2.wallet_card = tudVar;
        hg7.c0(i).r2(c2, false);
    }

    public static float n(RectF rectF, RectF rectF2) {
        float min = Math.min(rectF.right, rectF2.right) - Math.max(rectF.left, rectF2.left);
        float min2 = Math.min(rectF.bottom, rectF2.bottom) - Math.max(rectF.top, rectF2.top);
        if (min <= 0.0f || min2 <= 0.0f || rectF2.width() <= 0.0f || rectF2.height() <= 0.0f) {
            return 0.0f;
        }
        return Utilities.l(((min * min2) / (rectF2.height() * rectF2.width())) * 4.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void o(yh5 yh5Var, int i) {
        if ((yh5Var.getTag() instanceof Integer) && ((Integer) yh5Var.getTag()).intValue() == i) {
            return;
        }
        yh5Var.setTag(Integer.valueOf(i));
        yh5Var.a = i;
        yh5Var.q(1.0f, 0.0f);
    }

    public static float v(float f, float f2, float f3) {
        float l = Utilities.l((f - f2) / (f3 - f2));
        return dja.A(l, 2.0f, 3.0f, l * l);
    }

    public static String z(n8c n8cVar) {
        return n8cVar == null ? "" : String.format(Locale.US, "%.2f,%.2f,%.2f,%.2f", Double.valueOf(n8cVar.x), Double.valueOf(n8cVar.y), Double.valueOf(n8cVar.w), Double.valueOf(n8cVar.rotation % 360.0d));
    }

    public final boolean A(k1g k1gVar) {
        if (!k1gVar.isShown()) {
            return false;
        }
        Rect rect = this.L1;
        return k1gVar.getGlobalVisibleRect(rect) && rect.width() >= k1gVar.getWidth() - 1 && rect.height() >= k1gVar.getHeight() - 1;
    }

    public final boolean B() {
        e0g e0gVar = this.c;
        this.c1 = e0gVar.getFrontFace().getWidth();
        float height = e0gVar.getFrontFace().getHeight();
        this.d1 = height;
        if (this.c1 <= 0.0f || height <= 0.0f) {
            return false;
        }
        Matrix matrix = this.r;
        return e0gVar.g(this, matrix) && matrix.invert(this.s);
    }

    public final yh5 C(int i, boolean z) {
        yh5 yh5Var = new yh5(getContext(), 3);
        yh5Var.r(true);
        yh5Var.o(11.0f, 6.0f, z ? 15.0f : 11.0f, 7.0f);
        yh5Var.j(z);
        yh5Var.O = Layout.Alignment.ALIGN_NORMAL;
        yh5Var.s(12.0f);
        yh5Var.d = -1L;
        String M0 = md6.M0(i, null);
        yh5Var.h = yh5.a(M0, yh5Var.getTextPaint());
        yh5Var.v(M0);
        yh5Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        yh5Var.setTranslationZ(getTranslationZ() + 1.0f);
        ((ViewGroup) getParent()).addView(yh5Var, f2i.e(-1, jq7.f2, 48));
        return yh5Var;
    }

    public final boolean D() {
        Path I = this.q1 == null ? null : I(this.o1);
        if (I == null) {
            return false;
        }
        float V = V() * this.q1[2];
        Matrix matrix = this.x1;
        matrix.setScale(V, V);
        float[] fArr = this.q1;
        matrix.postTranslate(fArr[0], fArr[1]);
        I.transform(matrix, this.y1);
        return true;
    }

    public final float[] E(float f) {
        float v = (v(f, 0.45f, 0.82f) - v(f, 1.3f, 1.72f)) * 0.9f;
        float[] fArr = this.s1;
        fArr[0] = v;
        fArr[1] = (((float) Math.sin(Utilities.l((f - 0.92f) / 0.26f) * 3.141592653589793d)) * 0.035f) + (v(f, 0.6f, 0.92f) - v(f, 1.18f, 1.46f));
        fArr[2] = v(f, 1.58f, 1.7f) - v(f, 1.7f, 1.92f);
        return fArr;
    }

    public final void F(t1g t1gVar) {
        float f;
        t1gVar.J = 0L;
        s1g s1gVar = t1gVar.h;
        s1g s1gVar2 = t1gVar.f;
        s1g s1gVar3 = t1gVar.e;
        if (t1gVar.a.equals(this.T0)) {
            l();
        }
        if (t1gVar.b()) {
            float[] M = M(s1gVar3.a, s1gVar2.a);
            s1gVar3.a(M[0]);
            s1gVar2.a(M[1]);
        }
        t1gVar.H = (byte) 4;
        t1gVar.W = 0.0f;
        t1gVar.X = s1gVar3.a;
        t1gVar.Y = s1gVar2.a;
        t1gVar.Z = t1gVar.g.a * s1gVar.a;
        t1gVar.a0 = t1gVar.i.a;
        t1gVar.b0 = this.A0 > ((float) pm.M(650.0f)) ? 0.32f : 0.44f;
        this.A0 = 0.0f;
        k1g j = j(t1gVar);
        if (j != null) {
            j.animate().cancel();
            j.o();
            f = j.getScaleX();
        } else {
            f = 1.0f;
        }
        t1gVar.c0 = f;
        RectF b0 = b0(t1gVar);
        if (b0 != null) {
            float centerX = b0.centerX() - t1gVar.X;
            float centerY = b0.centerY() - t1gVar.Y;
            float hypot = (float) Math.hypot(centerX, centerY);
            t1gVar.U = hypot > ((float) pm.M(6.0f)) ? centerX / hypot : 0.0f;
            t1gVar.V = hypot > ((float) pm.M(6.0f)) ? centerY / hypot : 1.0f;
        }
        t1gVar.l.a(0.0f);
        s1gVar.a(1.0f);
        long j2 = this.R0 + 1;
        this.R0 = j2;
        t1gVar.I = j2;
        P();
        h0();
    }

    public final ArrayList H() {
        ArrayList arrayList = new ArrayList(this.f.values());
        List.-EL.sort(arrayList, Comparator$-CC.comparingLong(new pf((byte) 5)));
        return arrayList;
    }

    public final void J(t1g t1gVar, float[] fArr, float[] fArr2, boolean z) {
        float f;
        float f2;
        long j = t1gVar.J;
        s1g s1gVar = t1gVar.o;
        s1g s1gVar2 = t1gVar.n;
        if (j == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            t1gVar.J = j2;
            ArrayList arrayList = new ArrayList();
            for (t1g t1gVar2 : this.f.values()) {
                if (t1gVar2 != t1gVar && t1gVar2.b()) {
                    arrayList.add(t1gVar2);
                }
            }
            if (arrayList.size() >= 10) {
                List.-EL.sort(arrayList, Comparator$-CC.comparingLong(new pf((byte) 6)));
                for (int i = 0; i <= arrayList.size() - 10; i++) {
                    t1g t1gVar3 = (t1g) arrayList.get(i);
                    if (this.d.H()) {
                        F(t1gVar3);
                    } else {
                        W(t1gVar3);
                    }
                }
                k();
            }
        }
        t1gVar.H = (byte) 1;
        t1gVar.Q = false;
        t1gVar.M = false;
        t1gVar.L = false;
        t1gVar.P = z;
        t1gVar.O = z;
        long j3 = this.R0 + 1;
        this.R0 = j3;
        t1gVar.I = j3;
        s1gVar2.a(0.0f);
        s1gVar.a(0.0f);
        s1g s1gVar3 = t1gVar.e;
        float f3 = 500.0f;
        float f4 = 0.82f;
        if (z) {
            f2 = 0.82f;
            f = 150.0f;
        } else {
            f = 500.0f;
            f2 = 1.0f;
        }
        s1gVar3.d = f;
        s1gVar3.e = f2;
        s1gVar3.a(fArr[0]);
        s1gVar3.b = fArr2[0];
        s1g s1gVar4 = t1gVar.f;
        if (z) {
            f3 = 150.0f;
        } else {
            f4 = 1.0f;
        }
        s1gVar4.d = f3;
        s1gVar4.e = f4;
        s1gVar4.a(fArr[1]);
        float f5 = fArr2[1];
        s1gVar4.b = f5;
        t1gVar.h.b = fArr2[2];
        s1g s1gVar5 = t1gVar.g;
        s1gVar5.d = 300.0f;
        s1gVar5.e = 0.5f;
        s1gVar5.b = 1.0f;
        s1g s1gVar6 = t1gVar.j;
        s1gVar6.d = z ? 110.0f : 150.0f;
        s1gVar6.e = 0.9f;
        s1gVar6.b = 0.0f;
        t1gVar.m.b = 1.0f;
        t1gVar.l.b = 0.0f;
        float f6 = fArr2[0] - fArr[0];
        float f7 = f5 - fArr[1];
        float max = Math.max(1.0f, (float) Math.hypot(f6, f7));
        t1gVar.U = max > ((float) pm.M(6.0f)) ? f6 / max : 0.0f;
        t1gVar.V = max > ((float) pm.M(6.0f)) ? f7 / max : 1.0f;
        s1g s1gVar7 = t1gVar.k;
        s1gVar7.a(0.9f);
        s1gVar7.b = 0.0f;
        if (z) {
            float min = Math.min(pm.M(110.0f), 0.32f * max);
            float f8 = f6 >= 0.0f ? -1.0f : 1.0f;
            s1gVar2.a(0.0f);
            s1gVar2.c = ((-f7) / max) * min * f8 * 20.0f;
            s1gVar.a(0.0f);
            s1gVar.c = dja.A(min, 0.5f, (f6 / max) * min * f8, 20.0f);
        }
        P();
        h0();
    }

    public final void L(t1g t1gVar, n8c n8cVar, boolean z) {
        t1gVar.h.a((float) (n8cVar.w / 23.100000381469727d));
        t1gVar.i.a(c((float) n8cVar.rotation));
        t1gVar.N = z;
        t1gVar.e.a((((float) n8cVar.x) / 100.0f) * this.c1);
        t1gVar.f.a((((float) n8cVar.y) / 100.0f) * this.d1);
        t1gVar.g.a(1.0f);
        t1gVar.j.a(0.0f);
        t1gVar.k.a(0.0f);
        t1gVar.n.a(0.0f);
        t1gVar.o.a(0.0f);
        t1gVar.l.a(0.0f);
        t1gVar.H = (byte) 2;
        long j = this.R0 + 1;
        this.R0 = j;
        t1gVar.I = j;
        t1gVar.m.a(1.0f);
        if (t1gVar.J == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            t1gVar.J = j2;
        }
        if (t1gVar.a.equals(this.T0)) {
            this.X0 = t1gVar;
            this.W0 = t1gVar;
            this.Y0 = 1.0f;
            e();
        }
    }

    public final float[] M(float f, float f2) {
        float[] fArr = {f, f2};
        this.r.mapPoints(fArr);
        return fArr;
    }

    public final void N(t1g t1gVar, float f, float f2) {
        s1g s1gVar = t1gVar.e;
        s1g s1gVar2 = t1gVar.h;
        float[] M = M(s1gVar.a, t1gVar.f.a);
        float u = Utilities.u(f, f2, M[0], M[1]);
        if (Float.isNaN(this.I0)) {
            this.I0 = u;
            this.J0 = s1gVar2.b;
        }
        if (Math.abs(u - this.I0) > pm.M(5.0f)) {
            s1g s1gVar3 = t1gVar.q;
            s1gVar3.d = 700.0f;
            s1gVar3.e = 1.0f;
            s1gVar3.b = 1.0f;
        }
        float M2 = pm.M(32.0f) / V();
        boolean z = this.m0;
        float f3 = this.J0;
        float f4 = this.I0;
        float max = z ? (f3 * u) / Math.max(1.0f, f4) : vd4.A(1.21f, M2, (u - f4) / pm.M(110.0f), f3);
        s1gVar2.d = 900.0f;
        s1gVar2.e = 1.0f;
        s1gVar2.b = Math.max(M2, Math.min(1.21f, max));
        if (u < pm.M(14.0f)) {
            this.F0 = Float.NaN;
            return;
        }
        float degrees = (float) Math.toDegrees(Math.atan2(f2 - M[1], f - M[0]));
        if (!Float.isNaN(this.F0)) {
            this.G0 = c(degrees - this.F0) + this.G0;
        }
        this.F0 = degrees;
        float f5 = this.H0 + this.G0;
        float round = Math.round(f5 / 90.0f) * 90;
        boolean z2 = Math.abs(f5 - round) < 5.0f;
        if (z2 && !this.P0) {
            performHapticFeedback(4);
        }
        this.P0 = z2;
        s1g s1gVar4 = t1gVar.i;
        s1gVar4.d = 900.0f;
        s1gVar4.e = 0.95f;
        if (z2) {
            f5 = round;
        }
        s1gVar4.b = f5;
    }

    public final void P() {
        if (this.b || this.c1 <= 0.0f || this.d1 <= 0.0f) {
            return;
        }
        SharedPreferences.Editor edit = this.e.edit();
        for (t1g t1gVar : this.f.values()) {
            boolean b = t1gVar.b();
            String str = t1gVar.a;
            if (b) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("x", t1gVar.e.b / this.c1);
                    jSONObject.put("y", t1gVar.f.b / this.d1);
                    jSONObject.put("r", t1gVar.i.b);
                    jSONObject.put("s", t1gVar.h.b);
                    jSONObject.put("q", t1gVar.N);
                    edit.putString(str, jSONObject.toString());
                } catch (Exception unused) {
                }
            } else {
                edit.remove(str);
            }
        }
        String str2 = this.T0;
        if (str2 == null) {
            edit.remove("style");
        } else {
            edit.putString("style", str2);
        }
        edit.apply();
    }

    public final float Q(t1g t1gVar) {
        return (((1.0f - (t1gVar.q.a * 0.9f)) * t1gVar.l.a * 0.04f) + 1.0f) * V() * t1gVar.g.a * t1gVar.h.a;
    }

    public final void R() {
        if (this.h1 && this.j1 == 0) {
            if (!this.e1 && (this.t0 || !B())) {
                pm.i3(this.k1, 1000L);
                return;
            }
            StringBuilder sb = new StringBuilder();
            ArrayList H = H();
            int size = H.size();
            byte b = 0;
            String str = null;
            int i = 0;
            while (i < size) {
                Object obj = H.get(i);
                i++;
                t1g t1gVar = (t1g) obj;
                boolean b2 = t1gVar.b();
                String str2 = t1gVar.a;
                if (b2) {
                    sb.append(str2);
                    sb.append(':');
                    sb.append(z(c0(t1gVar)));
                    sb.append(';');
                    if (str2.equals(this.T0) && m(t1gVar)) {
                        str = str2;
                    }
                }
            }
            if (b50.k(sb, "bg:", str).equals(this.g1)) {
                this.h1 = false;
                return;
            }
            koe koeVar = new koe();
            koeVar.stickers = new ArrayList<>();
            ArrayList H2 = H();
            int size2 = H2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = H2.get(i2);
                i2++;
                t1g t1gVar2 = (t1g) obj2;
                boolean b3 = t1gVar2.b();
                String str3 = t1gVar2.a;
                if (b3) {
                    r6c r6cVar = new r6c();
                    r6cVar.nft_address = str3;
                    r6cVar.coordinates = c0(t1gVar2);
                    koeVar.stickers.add(r6cVar);
                    if (str3.equals(this.T0) && m(t1gVar2)) {
                        koeVar.bg_nft_address = str3;
                    }
                }
            }
            this.h1 = false;
            int currentAccount = this.a.getCurrentAccount();
            tud tudVar = this.f1;
            vud vudVar = new vud();
            tud tudVar2 = this.f1;
            if (tudVar2 != null) {
                vudVar.address = tudVar2.address;
                vudVar.balance = tudVar2.balance;
                boolean hasFlag = TLObject.hasFlag(tudVar2.flags, 4);
                long j = this.f1.staked_balance;
                vudVar.flags = TLObject.setFlag(vudVar.flags, 4, hasFlag);
                if (!hasFlag) {
                    j = 0;
                }
                vudVar.staked_balance = j;
                boolean hasFlag2 = TLObject.hasFlag(this.f1.flags, 8);
                long j2 = this.f1.monthly_profit;
                vudVar.flags = TLObject.setFlag(vudVar.flags, 8, hasFlag2);
                vudVar.monthly_profit = hasFlag2 ? j2 : 0L;
            }
            ArrayList<r6c> arrayList = koeVar.stickers;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                r6c r6cVar2 = arrayList.get(i3);
                i3++;
                r6c r6cVar3 = r6cVar2;
                t1g t1gVar3 = (t1g) this.f.get(r6cVar3.nft_address);
                if (t1gVar3 != null && t1gVar3.b != null) {
                    uud uudVar = new uud();
                    uudVar.nft = t1gVar3.b;
                    uudVar.coordinates = r6cVar3.coordinates;
                    vudVar.stickers.add(uudVar);
                    if (r6cVar3.nft_address.equals(koeVar.bg_nft_address)) {
                        vudVar.bg_nft_item = t1gVar3.b;
                    }
                }
            }
            g0(currentAccount, vudVar);
            this.j1 = ConnectionsManager.getInstance(currentAccount).sendRequestTyped(koeVar, new mc(b), new co1((Object) this, currentAccount, (Object) tudVar, (byte) 5));
        }
    }

    public final uud S(String str) {
        ArrayList<uud> arrayList;
        tud tudVar = this.f1;
        if (tudVar != null && (arrayList = tudVar.stickers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                uud uudVar = arrayList.get(i);
                i++;
                uud uudVar2 = uudVar;
                bvd bvdVar = uudVar2.nft;
                if (bvdVar != null && str.equals(bvdVar.address)) {
                    return uudVar2;
                }
            }
        }
        return null;
    }

    public final void T(k1g k1gVar) {
        removeCallbacks(this.E1);
        final byte b = 1;
        this.w0 = true;
        final byte b2 = 0;
        this.t0 = false;
        getParent().requestDisallowInterceptTouchEvent(false);
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.S0 = null;
        }
        k1gVar.animate().cancel();
        k1gVar.n(k1gVar.getScaleX() * k1gVar.D0);
        k1gVar.setScaleX(1.0f);
        k1gVar.setScaleY(1.0f);
        k1gVar.m(1.0f, 150L, null);
        final t1g w = w(k1gVar.B0);
        String str = w.a;
        if (!b(w) && !w.b()) {
            this.w0 = false;
            return;
        }
        uv5 K = uv5.K(this.a, k1gVar);
        if (m(w) || str.equals(this.T0)) {
            K.b(R.drawable.msg_colors, md6.M0(str.equals(this.T0) ? 2131742446 : 2131742452, null), new Runnable(this) { // from class: o1g
                public final /* synthetic */ u1g b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    t1g t1gVar = w;
                    u1g u1gVar = this.b;
                    switch (b3) {
                        case 0:
                            u1gVar.e0(t1gVar);
                            break;
                        default:
                            u1gVar.d0(t1gVar.b);
                            break;
                    }
                }
            }, false);
        }
        K.b(R.drawable.msg_sticker, md6.M0(w.b() ? 2131742445 : 2131742453, null), new Runnable(this) { // from class: o1g
            public final /* synthetic */ u1g b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                t1g t1gVar = w;
                u1g u1gVar = this.b;
                switch (b3) {
                    case 0:
                        u1gVar.e0(t1gVar);
                        break;
                    default:
                        u1gVar.d0(t1gVar.b);
                        break;
                }
            }
        }, false);
        K.p = new m1g(this, b2);
        ((szf) this.d.c).g1(K, k1gVar);
        performHapticFeedback(0);
    }

    public final float V() {
        return this.c1 * 0.231f;
    }

    public final void W(t1g t1gVar) {
        if (t1gVar.a.equals(this.T0)) {
            l();
        }
        t1gVar.N = false;
        g(t1gVar);
        k1g j = j(t1gVar);
        if (j != null) {
            j.setScaleX(0.93f);
            j.setScaleY(0.93f);
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
        }
        performHapticFeedback(3);
        P();
        h0();
    }

    public final void X(t1g t1gVar, float f, float f2) {
        float[] fArr;
        this.l0 = null;
        this.q0 = true;
        boolean z = this.O0 == 2;
        this.s0 = z;
        if (this.l1) {
            this.m1 = t1gVar == this.o1 && !z;
            this.n1 = false;
            this.l1 = false;
            rd7.g1().edit().putBoolean("walletcardstickerhint", true).apply();
        }
        boolean z2 = t1gVar.N;
        s1g s1gVar = t1gVar.m;
        s1g s1gVar2 = t1gVar.f;
        s1g s1gVar3 = t1gVar.e;
        if (z2) {
            t1gVar.N = false;
            s1g s1gVar4 = t1gVar.h;
            s1gVar4.d = 420.0f;
            s1gVar4.e = 0.8f;
            s1gVar4.b = 1.0f;
        }
        k1g j = j(t1gVar);
        if (j != null) {
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
        }
        this.x0 = false;
        if (this.s0) {
            fArr = M(s1gVar3.a, s1gVar2.a);
        } else {
            RectF b0 = b0(t1gVar);
            if (b0 == null) {
                return;
            }
            float[] fArr2 = {b0.centerX(), b0.centerY()};
            s1g s1gVar5 = t1gVar.g;
            s1gVar5.d = 500.0f;
            s1gVar5.e = 0.75f;
            s1gVar5.a((f(t1gVar) * b0.width()) / V());
            s1gVar.a(0.0f);
            ((szf) this.d.c).f1(0L);
            fArr = fArr2;
        }
        s1gVar3.d = 1100.0f;
        s1gVar3.e = 0.9f;
        s1gVar3.a(fArr[0]);
        s1gVar2.d = 1100.0f;
        s1gVar2.e = 0.9f;
        s1gVar2.a(fArr[1]);
        t1gVar.H = (byte) 3;
        long j2 = this.R0 + 1;
        this.R0 = j2;
        t1gVar.I = j2;
        s1gVar.b = 1.0f;
        s1g s1gVar6 = t1gVar.j;
        s1gVar6.d = 320.0f;
        s1gVar6.e = 0.75f;
        s1gVar6.b = 1.0f;
        t1gVar.l.a(0.0f);
        this.D0 = fArr[0] - f;
        this.E0 = fArr[1] - f2;
        this.R.b = this.s0 ? 1.0f : 0.0f;
        performHapticFeedback(3);
    }

    public final void Y(t1g t1gVar, boolean z) {
        this.W0 = this.X0;
        this.X0 = t1gVar;
        this.Y0 = 0.0f;
        this.b1 = z;
        if (t1gVar != null) {
            this.Z0 = t1gVar.e.b / this.c1;
            this.a1 = t1gVar.f.b / this.d1;
        }
        h0();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z(float f) {
        float f2;
        k1g k1gVar;
        k1g k1gVar2;
        lq8 lq8Var;
        boolean z;
        vf0 vf0Var;
        t1g t1gVar;
        RectF b0;
        k1g j;
        boolean z2 = this.b;
        if (z2) {
            return false;
        }
        if (this.l1) {
            t1g t1gVar2 = this.o1;
            if (t1gVar2 != null && t1gVar2.H == 0 && (j = j(t1gVar2)) != null && A(j) && b(this.o1)) {
                t1gVar = this.o1;
            } else {
                ArrayList arrayList = this.h;
                int size = arrayList.size();
                int i = 0;
                float f3 = 0.0f;
                float f4 = 0.0f;
                t1g t1gVar3 = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    k1g k1gVar3 = (k1g) obj;
                    t1g t1gVar4 = (t1g) this.f.get(k1gVar3.B0.address);
                    if (t1gVar4 != null && t1gVar4.H == 0 && b(t1gVar4) && k1gVar3.isAttachedToWindow() && A(k1gVar3) && (b0 = b0(t1gVar4)) != null) {
                        if (t1gVar3 != null) {
                            float f5 = b0.top;
                            if (f5 >= f3 - 1.0f) {
                                if (Math.abs(f5 - f3) <= 1.0f && b0.left < f4) {
                                }
                            }
                        }
                        float f6 = b0.top;
                        f4 = b0.left;
                        f3 = f6;
                        t1gVar3 = t1gVar4;
                    }
                }
                t1gVar = t1gVar3;
            }
            if (t1gVar != null && t1gVar != this.o1) {
                this.o1 = t1gVar;
                this.q1 = null;
                this.r1 = 0.0f;
            }
        }
        t1g t1gVar5 = this.o1;
        k1g j2 = t1gVar5 == null ? null : j(t1gVar5);
        boolean z3 = this.l1 && t1gVar5 != null && t1gVar5.H == 0 && b(t1gVar5) && j2 != null && A(j2) && !this.w0 && !this.t0;
        if (t1gVar5 != null && (z3 || this.m1)) {
            t1gVar5.a();
            if (this.q1 == null && t1gVar5.u != null) {
                this.q1 = y(t1gVar5, this.c1 * 0.6f, this.d1 * 0.68f, true);
                t1gVar5.N = false;
            }
        }
        float f7 = z3 ? 1.0f : 0.0f;
        s1g s1gVar = this.t1;
        s1gVar.b = f7;
        float f8 = ((!z3 && !this.m1) || this.q1 == null || I(t1gVar5) == null) ? 0.0f : 1.0f;
        s1g s1gVar2 = this.u1;
        s1gVar2.b = f8;
        boolean b = s1gVar.b(f) | s1gVar2.b(f);
        float f9 = s1gVar.a;
        boolean z4 = f9 > 0.002f || s1gVar2.a > 0.002f;
        if (z4) {
            f2 = this.r1 + f;
            this.r1 = f2;
        } else {
            this.r1 = 0.0f;
            if (!this.l1 && !this.m1) {
                this.q1 = null;
            }
            f2 = 0.0f;
        }
        if (t1gVar5 != null && t1gVar5.H == 0 && t1gVar5.v != null && f9 > 0.002f) {
            float[] E = E(f2 % 2.0f);
            if (Utilities.l(s1gVar.a) * Math.max(E[0], Math.max(E[1], E[2])) >= 0.003f) {
                k1gVar = j2;
                k1gVar2 = this.p1;
                if (k1gVar2 != null && k1gVar2 != k1gVar) {
                    vf0Var = k1gVar2.H;
                    if (vf0Var.getAlpha() != 1.0f) {
                        vf0Var.setAlpha(1.0f);
                    }
                    k1gVar2.invalidate();
                }
                this.p1 = k1gVar;
                if (k1gVar != null) {
                    vf0 vf0Var2 = k1gVar.H;
                    if (vf0Var2.getAlpha() != 0.0f) {
                        vf0Var2.setAlpha(0.0f);
                    }
                    k1gVar.invalidate();
                }
                if (z3 || s1gVar.a <= 0.5f) {
                    j2 = null;
                }
                if (getParent() instanceof ViewGroup) {
                    RectF b02 = j2 != null ? b0(this.o1) : null;
                    if (b02 != null) {
                        yh5 yh5Var = this.A1;
                        if (yh5Var == null) {
                            yh5Var = C(2131742448, true);
                            this.A1 = yh5Var;
                        } else if (this.n1 && !(z = yh5Var.c0)) {
                            this.n1 = false;
                            this.m1 = false;
                            this.l1 = false;
                            if (z) {
                                yh5Var.f(true);
                            }
                            if (!z2) {
                                rd7.g1().edit().putBoolean("walletcardstickerhint", true).apply();
                            }
                            h0();
                        }
                        K(yh5Var, b02.centerX(), b02.top + pm.M(4.0f));
                        yh5 yh5Var2 = this.A1;
                        if (!yh5Var2.c0) {
                            yh5Var2.y();
                        }
                        this.n1 = true;
                    } else {
                        this.n1 = false;
                        yh5 yh5Var3 = this.A1;
                        if (yh5Var3 != null && yh5Var3.c0) {
                            yh5Var3.f(true);
                        }
                    }
                    if (this.m1 && s1gVar2.a > 0.5f && (lq8Var = this.d) != null && lq8Var.H() && D()) {
                        if (this.B1 == null) {
                            this.B1 = C(2131742449, false);
                        }
                        Path path = this.y1;
                        RectF rectF = this.z1;
                        path.computeBounds(rectF, true);
                        float[] M = M(rectF.centerX(), rectF.top);
                        if ((M[1] - pm.M(2.0f)) - pm.M(56.0f) < a.getCurrentActionBarHeight() + pm.m) {
                            float[] M2 = M(rectF.centerX(), rectF.bottom);
                            yh5 yh5Var4 = this.B1;
                            float f10 = M2[0];
                            float M3 = M2[1] + pm.M(2.0f);
                            o(yh5Var4, 1);
                            yh5Var4.q(0.0f, f10 - yh5Var4.getPaddingLeft());
                            yh5Var4.setTranslationY(M3);
                            yh5Var4.invalidate();
                        } else {
                            K(this.B1, M[0], M[1] - pm.M(2.0f));
                        }
                        yh5 yh5Var5 = this.B1;
                        if (!yh5Var5.c0) {
                            yh5Var5.y();
                        }
                    } else {
                        yh5 yh5Var6 = this.B1;
                        if (yh5Var6 != null && yh5Var6.c0) {
                            yh5Var6.f(true);
                        }
                    }
                }
                return !b || z4;
            }
        }
        k1gVar = null;
        k1gVar2 = this.p1;
        if (k1gVar2 != null) {
            vf0Var = k1gVar2.H;
            if (vf0Var.getAlpha() != 1.0f) {
            }
            k1gVar2.invalidate();
        }
        this.p1 = k1gVar;
        if (k1gVar != null) {
        }
        if (z3) {
        }
        j2 = null;
        if (getParent() instanceof ViewGroup) {
        }
        if (b) {
        }
    }

    public final void a() {
        this.u0 = false;
        removeCallbacks(this.F1);
        removeCallbacks(this.E1);
        this.k0 = null;
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.S0 = null;
        }
        h0();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0(u55 u55Var) {
        boolean z;
        Iterator it;
        boolean z2;
        ArrayList arrayList = u55Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bvd bvdVar = (bvd) obj;
            if (bvdVar.gift != null) {
                w(bvdVar);
            }
        }
        boolean z3 = this.b;
        if (!z3 && this.H1) {
            long j = this.G1;
            if (u55Var.h && u55Var.g && !u55Var.i && u55Var.m == null && u55Var.l >= j) {
                z = true;
                if (z) {
                    this.H1 = false;
                }
                HashSet hashSet = new HashSet();
                if (z) {
                    ArrayList arrayList2 = u55Var.a;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        hashSet.add(((bvd) obj2).address);
                    }
                }
                it = this.f.values().iterator();
                z2 = false;
                while (it.hasNext()) {
                    t1g t1gVar = (t1g) it.next();
                    boolean z4 = (!z || hashSet.contains(t1gVar.a) || u55Var.c(t1gVar.a)) ? false : true;
                    byte b = t1gVar.H;
                    String str = t1gVar.a;
                    if (b != 3 && (z4 || u55Var.e(str))) {
                        if (str.equals(this.T0) || str.equals(this.U0)) {
                            this.U0 = null;
                            this.T0 = null;
                            Y(null, true);
                        }
                        it.remove();
                        SharedPreferences sharedPreferences = this.e;
                        if (sharedPreferences != null) {
                            sharedPreferences.edit().remove(str).apply();
                        }
                        z2 = true;
                    }
                }
                if (z2 && !z3) {
                    P();
                    k();
                }
                h0();
            }
        }
        z = false;
        if (z) {
        }
        HashSet hashSet2 = new HashSet();
        if (z) {
        }
        it = this.f.values().iterator();
        z2 = false;
        while (it.hasNext()) {
        }
        if (z2) {
            P();
            k();
        }
        h0();
    }

    public final RectF b0(t1g t1gVar) {
        k1g j = j(t1gVar);
        if (j != null && j.isShown()) {
            Matrix matrix = this.w;
            e0g.l(j, matrix);
            Matrix matrix2 = this.x;
            e0g.l(this, matrix2);
            if (!matrix2.invert(matrix2)) {
                return null;
            }
            matrix.postConcat(matrix2);
            RectF rectF = new RectF(0.0f, 0.0f, j.getWidth(), j.getHeight());
            matrix.mapRect(rectF);
            if (rectF.bottom > 0.0f && rectF.top < getHeight()) {
                return rectF;
            }
        }
        return null;
    }

    public final o8c c0(t1g t1gVar) {
        o8c o8cVar = new o8c();
        float V = V() * t1gVar.h.b;
        o8cVar.x = O((t1gVar.e.b / this.c1) * 100.0f);
        o8cVar.y = O((t1gVar.f.b / this.d1) * 100.0f);
        o8cVar.w = O((V / this.c1) * 100.0f);
        o8cVar.h = O((V / this.d1) * 100.0f);
        float f = t1gVar.i.b % 360.0f;
        if (f < 0.0f) {
            f += 360.0f;
        }
        o8cVar.rotation = O(f);
        return o8cVar;
    }

    public final void d(tud tudVar) {
        byte b;
        this.f1 = tudVar;
        this.g1 = U(tudVar);
        if (this.h1 || this.j1 != 0 || this.t0) {
            return;
        }
        bvd bvdVar = tudVar.bg_nft_item;
        t1g t1gVar = null;
        String str = bvdVar == null ? null : bvdVar.address;
        boolean equals = TextUtils.equals(str, this.T0);
        if (!equals) {
            this.T0 = str;
            this.U0 = null;
        }
        ArrayList<uud> arrayList = tudVar.stickers;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                uud uudVar = arrayList.get(i);
                i++;
                bvd bvdVar2 = uudVar.nft;
                if (bvdVar2 != null && bvdVar2.gift != null) {
                    w(bvdVar2);
                }
            }
        }
        if (this.b) {
            bvd bvdVar3 = tudVar.bg_nft_item;
            if (bvdVar3 != null && bvdVar3.gift != null) {
                t1gVar = w(bvdVar3);
            }
            this.W0 = t1gVar;
            this.X0 = t1gVar;
            this.Y0 = 1.0f;
            e();
            h0();
            return;
        }
        if (!B()) {
            h0();
            return;
        }
        this.i1 = true;
        ArrayList H = H();
        int size2 = H.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = H.get(i2);
            i2++;
            t1g t1gVar2 = (t1g) obj;
            if (t1gVar2.K && (b = t1gVar2.H) != 3 && b != 4 && b != 5) {
                uud S = S(t1gVar2.a);
                if (S != null) {
                    if (!t1gVar2.b() || !z(c0(t1gVar2)).equals(z(S.coordinates))) {
                        L(t1gVar2, S.coordinates, t1gVar2.N);
                    }
                } else if (t1gVar2.b()) {
                    F(t1gVar2);
                }
            }
        }
        ArrayList<uud> arrayList2 = tudVar.stickers;
        LinkedHashMap linkedHashMap = this.f;
        if (arrayList2 != null) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                uud uudVar2 = arrayList2.get(i3);
                i3++;
                bvd bvdVar4 = uudVar2.nft;
                t1g t1gVar3 = bvdVar4 == null ? null : (t1g) linkedHashMap.get(bvdVar4.address);
                if (t1gVar3 != null && t1gVar3.H == 2) {
                    long j = this.R0 + 1;
                    this.R0 = j;
                    t1gVar3.I = j;
                }
            }
        }
        if (!equals) {
            String str2 = this.T0;
            t1g t1gVar4 = str2 == null ? null : (t1g) linkedHashMap.get(str2);
            if (t1gVar4 == null || !t1gVar4.b()) {
                Y(null, true);
            } else {
                Y(t1gVar4, false);
            }
        }
        this.i1 = false;
        P();
        h0();
    }

    public final void d0(bvd bvdVar) {
        if (B()) {
            t1g w = w(bvdVar);
            if (w.b()) {
                if (this.d.H()) {
                    F(w);
                } else {
                    W(w);
                }
            } else if (w.H == 0 && b(w)) {
                f0(w);
            }
            k();
        }
    }

    public final void e() {
        t1g t1gVar = this.W0;
        float[] j = l1g.j(t1gVar == null ? null : t1gVar.t);
        t1g t1gVar2 = this.X0;
        float[] j2 = l1g.j(t1gVar2 == null ? null : t1gVar2.t);
        boolean z = this.b1;
        float f = this.Y0;
        float A = z ? dja.A(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
        float[] fArr = new float[18];
        System.arraycopy(new float[]{j[0], j[1], j[2], j2[0], j2[1], j2[2], this.Z0, this.a1, A, this.b1 ? 1.0f : 0.0f}, 0, fArr, 0, 10);
        t1g t1gVar3 = this.W0;
        l1g.n(fArr, 0, t1gVar3 == null ? null : t1gVar3.t);
        t1g t1gVar4 = this.X0;
        l1g.n(fArr, 1, t1gVar4 == null ? null : t1gVar4.t);
        this.c.setStickerStyle(fArr);
    }

    public final void e0(t1g t1gVar) {
        String str = t1gVar.a;
        if (str.equals(this.T0)) {
            l();
            return;
        }
        if (m(t1gVar)) {
            this.T0 = str;
            if (t1gVar.b()) {
                Y(t1gVar, false);
                k();
            } else {
                this.U0 = str;
                f0(t1gVar);
                if (t1gVar.H == 0) {
                    this.U0 = null;
                    this.T0 = null;
                } else {
                    k();
                }
            }
            P();
        }
    }

    public final float f(t1g t1gVar) {
        k1g j = j(t1gVar);
        if (j == null) {
            return 0.77f;
        }
        vf0 vf0Var = j.H;
        if (j.getWidth() <= 0 || vf0Var.getWidth() <= 0) {
            return 0.77f;
        }
        return ((vf0Var.getWidth() / j.getWidth()) * 288.0f) / 268.0f;
    }

    public final void f0(t1g t1gVar) {
        ((szf) this.d.c).f1(2600L);
        if (B()) {
            float[] y = y(t1gVar, Float.NaN, Float.NaN, true);
            RectF b0 = b0(t1gVar);
            byte b = 0;
            if (y == null || b0 == null) {
                k1g j = j(t1gVar);
                if (j != null) {
                    j.animate().rotation(3.0f).setDuration(90L).withEndAction(new n1g(j, b)).start();
                    return;
                }
                return;
            }
            t1gVar.g.a((f(t1gVar) * b0.width()) / V());
            t1gVar.m.a(0.0f);
            t1gVar.j.a(1.0f);
            float[] fArr = {b0.centerX(), b0.centerY()};
            this.s.mapPoints(fArr);
            J(t1gVar, fArr, y, true);
            performHapticFeedback(3);
        }
    }

    public final void g(t1g t1gVar) {
        t1gVar.H = (byte) 0;
        t1gVar.J = 0L;
        t1gVar.g.a(1.0f);
        t1gVar.h.a(1.0f);
        t1gVar.i.a(0.0f);
        t1gVar.m.a(0.0f);
        t1gVar.j.a(0.0f);
        t1gVar.k.a(0.0f);
        k1g j = j(t1gVar);
        if (j != null) {
            j.animate().cancel();
            j.setScaleX(1.0f);
            j.setScaleY(1.0f);
        }
    }

    public final float h() {
        return (getHeight() - pm.M(64.0f)) - pm.n;
    }

    public final void h0() {
        if (this.e1 || !isAttachedToWindow()) {
            return;
        }
        wq9 wq9Var = this.I1;
        removeCallbacks(wq9Var);
        postOnAnimation(wq9Var);
    }

    public final void i(k1g k1gVar) {
        ArrayList arrayList = this.h;
        if (!arrayList.contains(k1gVar)) {
            arrayList.add(k1gVar);
        }
        t1g w = w(k1gVar.B0);
        k1gVar.k(w.R, false, w.H == 0 ? 0.0f : 1.0f);
        h0();
    }

    public final k1g j(t1g t1gVar) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k1g k1gVar = (k1g) obj;
            if (k1gVar.isAttachedToWindow() && k1gVar.B0.address.equals(t1gVar.a)) {
                return k1gVar;
            }
        }
        return null;
    }

    public final void k() {
        if (this.b || this.i1) {
            return;
        }
        this.h1 = true;
        m1g m1gVar = this.k1;
        pm.r(m1gVar);
        pm.i3(m1gVar, 1500L);
    }

    public final void l() {
        this.U0 = null;
        this.T0 = null;
        Y(null, true);
        P();
        k();
    }

    public final boolean m(t1g t1gVar) {
        return b(t1gVar) && G(this.a.getCurrentAccount(), t1gVar.b.gift.slug);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.C1);
        getViewTreeObserver().addOnPreDrawListener(this.D1);
        for (t1g t1gVar : this.f.values()) {
            t1gVar.c.H();
            t1gVar.d.H();
        }
        h0();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnScrollChangedListener(this.C1);
        getViewTreeObserver().removeOnPreDrawListener(this.D1);
        removeCallbacks(this.I1);
        removeCallbacks(this.E1);
        for (t1g t1gVar : this.f.values()) {
            t1gVar.c.J();
            t1gVar.d.J();
        }
        this.Q0 = 0L;
        super.onDetachedFromWindow();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r31) {
        /*
            Method dump skipped, instructions count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u1g.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        h0();
    }

    public final void p() {
        pm.F2(this.A1);
        pm.F2(this.B1);
        this.B1 = null;
        this.A1 = null;
        P();
        pm.r(this.k1);
        this.l0 = null;
        this.e1 = true;
        if (this.h1) {
            R();
        }
        this.i0.y(false);
        removeCallbacks(this.I1);
        removeCallbacks(this.E1);
        removeCallbacks(this.F1);
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.S0 = null;
        }
        for (t1g t1gVar : this.f.values()) {
            t1gVar.c.J();
            t1gVar.d.J();
        }
        this.h.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(t1g t1gVar, float f, float f2) {
        boolean z;
        float f3;
        float V;
        float f4 = this.D0 * 0.9f;
        this.D0 = f4;
        float f5 = this.E0 * 0.9f;
        this.E0 = f5;
        boolean z2 = false;
        float[] fArr = {f4 + f, f5 + f2};
        this.s.mapPoints(fArr);
        float f6 = fArr[0];
        if (f6 >= 0.0f && f6 <= this.c1) {
            float f7 = fArr[1];
            if (f7 >= 0.0f && f7 <= this.d1) {
                z = true;
                if (this.s0 && !z && Utilities.u(f, f2, getWidth() / 2.0f, h()) < pm.M(78.0f)) {
                    z2 = true;
                }
                if (z2 != this.x0) {
                    performHapticFeedback(4);
                }
                this.x0 = z2;
                this.R.b = (this.s0 || z) ? 0.0f : 1.0f;
                this.S.b = !z2 ? 1.0f : 0.0f;
                s1g s1gVar = t1gVar.e;
                if (z2) {
                    f3 = this.D0;
                } else {
                    float M = pm.M(15.0f);
                    Paint paint = this.K;
                    paint.setTextSize(M);
                    f = (getWidth() / 2.0f) - ((paint.measureText(md6.M0(2131745852, null)) + pm.M(72.0f)) / 2.0f);
                    f3 = pm.M(30.0f);
                }
                s1gVar.b = f + f3;
                t1gVar.f.b = !z2 ? h() - pm.M(46.0f) : f2 + this.E0;
                RectF b0 = b0(t1gVar);
                float V2 = b0 != null ? V() : b0.width();
                s1g s1gVar2 = t1gVar.g;
                if (z2) {
                    V = 1.24f * (z ? 1.0f : (V2 * 0.77f) / V());
                } else {
                    V = pm.M(38.0f) / V();
                }
                s1gVar2.b = V;
                if (this.s0) {
                    return;
                }
                s1g s1gVar3 = t1gVar.i;
                s1gVar3.d = 260.0f;
                s1gVar3.e = 0.9f;
                float f8 = s1gVar3.a;
                s1gVar3.b = c((z ? this.N0 : 0.0f) - f8) + f8;
                return;
            }
        }
        z = false;
        if (this.s0) {
            z2 = true;
        }
        if (z2 != this.x0) {
        }
        this.x0 = z2;
        this.R.b = (this.s0 || z) ? 0.0f : 1.0f;
        this.S.b = !z2 ? 1.0f : 0.0f;
        s1g s1gVar4 = t1gVar.e;
        if (z2) {
        }
        s1gVar4.b = f + f3;
        t1gVar.f.b = !z2 ? h() - pm.M(46.0f) : f2 + this.E0;
        RectF b02 = b0(t1gVar);
        if (b02 != null) {
        }
        s1g s1gVar22 = t1gVar.g;
        if (z2) {
        }
        s1gVar22.b = V;
        if (this.s0) {
        }
    }

    public final void r(Canvas canvas, Bitmap bitmap, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9;
        float f10;
        float f11 = f3;
        float f12 = (f11 * f4) + ((-f11) / 2.0f);
        float f13 = 0.3f * f11;
        float f14 = 3.2f * f11;
        float f15 = 0.72f * f5;
        float f16 = f13 * f15;
        double d = f6;
        float cos = (float) Math.cos(Math.toRadians(d));
        float sin = (float) Math.sin(Math.toRadians(d));
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i > 14) {
                canvas.drawBitmapMesh(bitmap, 14, 14, this.N, 0, this.O, 0, this.y);
                return;
            }
            int i3 = 0;
            for (int i4 = 14; i3 <= i4; i4 = 14) {
                float f17 = ((i3 / 14.0f) - 0.5f) * f11;
                float f18 = ((i / 14.0f) - 0.5f) * f11;
                float f19 = (f17 * cos) - (f18 * sin);
                float f20 = (f18 * cos) + (f17 * sin);
                float f21 = (f20 * f8) + (f19 * f7);
                float f22 = (f20 * f7) + ((-f19) * f8);
                float f23 = f12 - f21;
                float f24 = 0.0f;
                float f25 = 1.0f;
                if (f23 > 0.0f) {
                    float min = Math.min(f15, f23 / f13);
                    float max = Math.max(0.0f, f23 - f16);
                    f9 = f13;
                    f10 = f12;
                    double d2 = min;
                    float sin2 = (f10 - (((float) Math.sin(d2)) * f9)) - (((float) Math.cos(d2)) * max);
                    float sin3 = (max * ((float) Math.sin(d2))) + ((1.0f - ((float) Math.cos(d2))) * f9);
                    f25 = (((float) Math.cos(d2)) * 0.38f) + 0.62f;
                    f21 = sin2;
                    f24 = sin3;
                } else {
                    f9 = f13;
                    f10 = f12;
                }
                float f26 = f14 / (f14 - f24);
                int i5 = i2 << 1;
                float[] fArr = this.N;
                fArr[i5] = (((f21 * f7) - (f22 * f8)) * f26) + f;
                fArr[i5 + 1] = op1.g(f22, f7, f21 * f8, f26, f2) - (f24 * 0.15f);
                int i6 = (int) (255.0f * f25);
                this.O[i2] = Color.rgb(i6, i6, i6);
                i3++;
                f11 = f3;
                i2++;
                f12 = f10;
                f13 = f9;
            }
            i++;
            f11 = f3;
            f12 = f12;
        }
    }

    public final void s(Canvas canvas) {
        float f;
        int i;
        float f2;
        float f3;
        float f4;
        float f5;
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        RectF rectF4;
        RectF rectF5;
        e0g e0gVar;
        Paint paint;
        RectF rectF6;
        u1g u1gVar;
        Canvas canvas2;
        int i2;
        int i3;
        float f6;
        u1g u1gVar2 = this;
        Canvas canvas3 = canvas;
        if (u1gVar2.c1 > 0.0f) {
            Paint paint2 = u1gVar2.y;
            paint2.setShader(null);
            paint2.setColorFilter(null);
            ArrayList arrayList = u1gVar2.W;
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                f = 0.4f;
                i = -1;
                f2 = 1.0f;
                if (i4 >= size) {
                    break;
                }
                Object obj = arrayList.get(i4);
                i4++;
                r1g r1gVar = (r1g) obj;
                float f7 = r1gVar.h / r1gVar.f;
                if (f7 < 0.1f) {
                    f6 = f7 / 0.1f;
                } else {
                    float f8 = 1.0f - ((f7 - 0.1f) / 0.9f);
                    f6 = f8 * f8;
                }
                float z = dja.z(f6, 0.4f, 0.6f, r1gVar.e);
                paint2.setColor(-1);
                paint2.setAlpha((int) (Utilities.l(f6) * 130.0f));
                canvas3.save();
                canvas3.translate(r1gVar.a, r1gVar.b);
                canvas3.rotate(r1gVar.g);
                u1gVar2.a0.rewind();
                float f9 = -z;
                float f10 = f9 * 2.0f;
                u1gVar2.a0.moveTo(0.0f, f10);
                float f11 = z * 0.35f;
                float f12 = f9 * 0.35f;
                u1gVar2.a0.lineTo(f11, f12);
                float f13 = z * 2.0f;
                u1gVar2.a0.lineTo(f13, 0.0f);
                u1gVar2.a0.lineTo(f11, f11);
                u1gVar2.a0.lineTo(0.0f, f13);
                u1gVar2.a0.lineTo(f12, f11);
                u1gVar2.a0.lineTo(f10, 0.0f);
                u1gVar2.a0.lineTo(f12, f12);
                u1gVar2.a0.close();
                canvas3.drawPath(u1gVar2.a0, paint2);
                canvas3.restore();
            }
            paint2.setAlpha(jq7.d4);
            ArrayList arrayList2 = u1gVar2.n;
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                q1g q1gVar = (q1g) obj2;
                float l = f2 - Utilities.l(q1gVar.c / 0.42f);
                float f14 = op1.f(l, l, l, f2);
                Paint paint3 = u1gVar2.J;
                paint3.setColor(i);
                paint3.setAlpha((int) (l * 90.0f));
                paint3.setStrokeWidth(pm.M(2.4f) * l);
                canvas3.drawCircle(q1gVar.a, q1gVar.b, dja.z(f14, 0.43f, 0.42f, u1gVar2.V()), paint3);
                f = f;
                i = -1;
                f2 = 1.0f;
            }
            float f15 = f;
            float l2 = Utilities.l(u1gVar2.u1.a);
            if (l2 >= 0.01f && u1gVar2.D()) {
                Paint paint4 = u1gVar2.w1;
                paint4.setAlpha((int) (22.0f * l2));
                canvas3.drawPath(u1gVar2.y1, paint4);
                float M = pm.M(6.0f);
                float M2 = pm.M(4.5f);
                float f16 = M + M2;
                DashPathEffect dashPathEffect = new DashPathEffect(new float[]{M, M2}, f16 - ((u1gVar2.r1 * pm.M(18.0f)) % f16));
                Paint paint5 = u1gVar2.v1;
                paint5.setPathEffect(dashPathEffect);
                paint5.setStrokeWidth(pm.M(3.2f));
                paint5.setColor(Color.argb((int) (40.0f * l2), 0, 18, 48));
                canvas3.drawPath(u1gVar2.y1, paint5);
                paint5.setStrokeWidth(pm.M(1.8f));
                paint5.setColor(Color.argb((int) (l2 * 180.0f), jq7.d4, jq7.d4, jq7.d4));
                canvas3.drawPath(u1gVar2.y1, paint5);
            }
            float A = b50.A(u1gVar2.e0, 0.6f, u1gVar2.f0, 10.0f);
            float f17 = u1gVar2.c1 * 1.5f;
            Matrix matrix = u1gVar2.d0;
            matrix.setScale(f17, 1.0f);
            matrix.postRotate(-24.0f);
            float f18 = u1gVar2.c1;
            matrix.postTranslate(b50.y(A, f18, 0.45f, (-f18) * 0.25f), 0.0f);
            u1gVar2.c0.setLocalMatrix(matrix);
            e0g e0gVar2 = u1gVar2.c;
            ArrayList<RectF> stickerObstacles = e0gVar2.getStickerObstacles();
            RectF rectF7 = stickerObstacles.get(0);
            RectF rectF8 = stickerObstacles.get(1);
            RectF rectF9 = stickerObstacles.get(2);
            RectF rectF10 = stickerObstacles.get(3);
            RectF rectF11 = stickerObstacles.get(4);
            RectF rectF12 = stickerObstacles.get(5);
            ArrayList H = u1gVar2.H();
            int size3 = H.size();
            int i6 = 0;
            float f19 = 0.0f;
            float f20 = 0.0f;
            float f21 = 0.0f;
            float f22 = 0.0f;
            while (i6 < size3) {
                int i7 = i6 + 1;
                t1g t1gVar = (t1g) H.get(i6);
                byte b = t1gVar.H;
                s1g s1gVar = t1gVar.f;
                ArrayList arrayList3 = H;
                s1g s1gVar2 = t1gVar.e;
                e0g e0gVar3 = e0gVar2;
                s1g s1gVar3 = t1gVar.j;
                int i8 = size3;
                s1g s1gVar4 = t1gVar.i;
                Paint paint6 = paint2;
                s1g s1gVar5 = t1gVar.k;
                s1g s1gVar6 = t1gVar.p;
                if (b == 2 || (b == 1 && (!t1gVar.O || s1gVar3.a <= 0.3f))) {
                    Bitmap a = t1gVar.a();
                    float f23 = t1gVar.l.a;
                    float l3 = Utilities.l(t1gVar.r.a);
                    rectF = rectF9;
                    rectF2 = rectF12;
                    float z2 = dja.z(l3, 0.2f, 0.8f, (((1.0f - (t1gVar.q.a * 0.9f)) * 0.04f * f23) + 1.0f) * u1gVar2.V() * t1gVar.g.a * t1gVar.h.a);
                    if (a == null || z2 < 1.0f) {
                        rectF3 = rectF8;
                        rectF4 = rectF10;
                        rectF5 = rectF11;
                        e0gVar = e0gVar3;
                        paint = paint6;
                        rectF6 = rectF7;
                        canvas3 = canvas;
                        f22 = f22;
                        u1gVar2 = u1gVar2;
                        f20 = f20;
                        e0gVar2 = e0gVar;
                        paint2 = paint;
                        rectF11 = rectF5;
                        rectF7 = rectF6;
                        i6 = i7;
                        H = arrayList3;
                        size3 = i8;
                        rectF9 = rectF;
                        rectF12 = rectF2;
                        rectF8 = rectF3;
                        rectF10 = rectF4;
                    } else {
                        float max = Math.max(s1gVar3.a, 0.7f * f23);
                        float M3 = (pm.M(9.0f) * max) + pm.M(1.5f);
                        RectF rectF13 = rectF8;
                        float sin = ((float) Math.sin(Math.toRadians(u1gVar2.f0))) * M3 * 2.2f;
                        float sin2 = ((float) Math.sin(Math.toRadians(u1gVar2.e0))) * M3 * 2.2f;
                        float f24 = s1gVar2.a + t1gVar.n.a + sin;
                        float M4 = ((s1gVar.a + t1gVar.o.a) + sin2) - (pm.M(4.0f) * max);
                        float f25 = s1gVar2.a - (sin * 0.3f);
                        float f26 = (M3 * 0.22f) + (s1gVar.a - (sin2 * 0.3f));
                        float l4 = Utilities.l((f23 * 1.5f) + (3.0f * max) + s1gVar6.a + s1gVar5.a);
                        float min = Math.min(f24, f25) - z2;
                        float min2 = Math.min(M4, f26) - z2;
                        float max2 = Math.max(f24, f25) + z2;
                        float max3 = Math.max(M4, f26) + z2;
                        RectF rectF14 = u1gVar2.J1;
                        rectF14.set(min, min2, max2, max3);
                        boolean intersects = RectF.intersects(rectF14, rectF10);
                        float f27 = z2 * f15;
                        rectF4 = rectF10;
                        RectF rectF15 = u1gVar2.L;
                        rectF15.set(f24 - f27, M4 - f27, f24 + f27, M4 + f27);
                        f19 = Math.max(f19, Math.max(n(rectF15, rectF7), n(rectF15, rectF11)) * l3);
                        f20 = Math.max(f20, n(rectF15, rectF13) * l3);
                        f21 = Math.max(f21, n(rectF15, rectF2) * l3);
                        f22 = Math.max(f22, n(rectF15, rectF) * l3);
                        int saveLayer = intersects ? canvas.saveLayer(rectF14, null) : -1;
                        canvas.save();
                        canvas.rotate(s1gVar4.a, f25, f26);
                        rectF3 = rectF13;
                        float f28 = s1gVar6.a;
                        rectF2 = rectF2;
                        rectF5 = rectF11;
                        int i9 = saveLayer;
                        u(canvas, t1gVar, f25, f26, dja.z(f28, 0.07f, (0.08f * max) + 0.97f, z2), Math.max(max, s1gVar5.a * 0.5f), s1gVar6.a, l4 * l3);
                        canvas.restore();
                        float f29 = f24 - z2;
                        float f30 = M4 - z2;
                        float f31 = f24 + z2;
                        float f32 = M4 + z2;
                        int saveLayer2 = canvas.saveLayer(f29, f30, f31, f32, null);
                        paint6.setAlpha((int) (l3 * 255.0f));
                        float f33 = s1gVar5.a;
                        if (f33 > 0.004f) {
                            paint = paint6;
                            e0gVar = e0gVar3;
                            rectF6 = rectF7;
                            r(canvas, a, f24, M4, z2, f33, 1.0f, s1gVar4.a, t1gVar.U, t1gVar.V);
                            u1gVar = this;
                            canvas2 = canvas;
                            i2 = saveLayer2;
                            i3 = i9;
                        } else {
                            u1gVar = this;
                            canvas2 = canvas;
                            paint = paint6;
                            i2 = saveLayer2;
                            i3 = i9;
                            e0gVar = e0gVar3;
                            rectF6 = rectF7;
                            canvas2.save();
                            canvas2.rotate(s1gVar4.a, f24, M4);
                            float f34 = z2 / 2.0f;
                            rectF15.set(f24 - f34, M4 - f34, f24 + f34, f34 + M4);
                            canvas2.drawBitmap(a, (Rect) null, rectF15, paint);
                            canvas2.restore();
                        }
                        paint.setAlpha(jq7.d4);
                        canvas2.drawRect(f29, f30, f31, f32, u1gVar.b0);
                        canvas2.restoreToCount(i2);
                        if (intersects) {
                            if (intersects) {
                                e0gVar.h(u1gVar.c1, u1gVar.d1, u1gVar.M);
                                canvas2.drawPath(u1gVar.M, u1gVar.K1);
                            }
                            canvas2.restoreToCount(i3);
                        }
                    }
                } else {
                    rectF2 = rectF12;
                    rectF3 = rectF8;
                    rectF = rectF9;
                    rectF4 = rectF10;
                    rectF5 = rectF11;
                    rectF6 = rectF7;
                    e0gVar = e0gVar3;
                    paint = paint6;
                    u1gVar = u1gVar2;
                    canvas2 = canvas;
                }
                canvas3 = canvas2;
                u1gVar2 = u1gVar;
                e0gVar2 = e0gVar;
                paint2 = paint;
                rectF11 = rectF5;
                rectF7 = rectF6;
                i6 = i7;
                H = arrayList3;
                size3 = i8;
                rectF9 = rectF;
                rectF12 = rectF2;
                rectF8 = rectF3;
                rectF10 = rectF4;
            }
            u1g u1gVar3 = u1gVar2;
            Canvas canvas4 = canvas3;
            e0g e0gVar4 = e0gVar2;
            float f35 = f20;
            float f36 = f22;
            t1g t1gVar2 = u1gVar3.l0;
            if (t1gVar2 == null || t1gVar2.H != 2) {
                f3 = f36;
                f4 = f35;
                f5 = f21;
            } else {
                float f37 = t1gVar2.e.a + t1gVar2.n.a;
                float f38 = t1gVar2.f.a + t1gVar2.o.a;
                float Q = (u1gVar3.Q(t1gVar2) * 0.5f) + pm.M(9.0f);
                Paint paint7 = u1gVar3.n0;
                paint7.setColor(-1);
                Paint.Style style = Paint.Style.STROKE;
                paint7.setStyle(style);
                paint7.setStrokeCap(Paint.Cap.ROUND);
                paint7.setStrokeWidth(pm.M(2.0f));
                if (paint7.getPathEffect() == null) {
                    paint7.setPathEffect(new DashPathEffect(new float[]{pm.M(10.0f), pm.M(10.0f)}, 0.5f));
                }
                paint7.setShadowLayer(pm.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint8 = u1gVar3.p0;
                f3 = f36;
                paint8.setColor(-1);
                paint8.setStyle(style);
                paint8.setStrokeWidth(pm.M(2.66f));
                paint8.setShadowLayer(pm.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint9 = u1gVar3.o0;
                paint9.setColor(-15033089);
                canvas4.save();
                canvas4.rotate(t1gVar2.i.a, f37, f38);
                float f39 = f37 - Q;
                float f40 = f38 - Q;
                float f41 = f37 + Q;
                float f42 = f38 + Q;
                f4 = f35;
                f5 = f21;
                canvas4.drawArc(f39, f40, f41, f42, 0.0f, 180.0f, false, paint7);
                canvas.drawArc(f39, f40, f41, f42, 180.0f, 180.0f, false, paint7);
                for (int i10 = -1; i10 <= 1; i10 += 2) {
                    float f43 = (i10 * Q) + f37;
                    canvas.drawCircle(f43, f38, pm.M(5.66f), paint8);
                    canvas.drawCircle(f43, f38, pm.M(4.66f), paint9);
                }
                canvas.restore();
            }
            b0g b0gVar = e0gVar4.R;
            float round = Math.round(f3 * 20.0f) / 20.0f;
            if (round != e0gVar4.N) {
                e0gVar4.N = round;
                e0gVar4.L.invalidate();
            }
            float f44 = Math.max(f5, f19) > 0.0f ? 1.0f : 0.0f;
            if (f44 != e0gVar4.h) {
                e0gVar4.h = f44;
                b0gVar.invalidate();
            }
            float round2 = Math.round(f19 * 20.0f) / 20.0f;
            float round3 = Math.round(f4 * 20.0f) / 20.0f;
            if (round2 != e0gVar4.i0) {
                e0gVar4.i0 = round2;
                b0gVar.invalidate();
                e0gVar4.S.invalidate();
            }
            if (round3 != e0gVar4.j0) {
                e0gVar4.j0 = round3;
                e0gVar4.K.invalidate();
            }
        }
    }

    public final void t(Canvas canvas, t1g t1gVar, float f, float f2, boolean z) {
        float f3;
        ImageReceiver imageReceiver = t1gVar.d;
        qwc qwcVar = t1gVar.t;
        Bitmap m = imageReceiver.m();
        if (m == null || qwcVar == null) {
            return;
        }
        canvas.save();
        Path path = this.M;
        float f4 = this.c1;
        float f5 = this.d1;
        path.rewind();
        float f6 = 0.15f;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(0.0f, 0.0f, f4, f5, (f4 * 0.15f) / 2.0f, (f5 * 0.15f) / 1.212122f, direction);
        canvas.clipPath(this.M);
        this.c.h(this.c1, this.d1, this.M);
        canvas.clipPath(this.M, Region.Op.DIFFERENCE);
        int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i >= 0 && !z) {
            this.M.rewind();
            this.M.addCircle(this.Z0 * this.c1, this.a1 * this.d1, f2, direction);
            canvas.clipPath(this.M);
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(qwcVar.pattern_color | (-16777216), PorterDuff.Mode.SRC_IN);
        Paint paint = this.y;
        paint.setColorFilter(porterDuffColorFilter);
        float f7 = this.c1 / 336.0f;
        float f8 = this.d1 / 205.0f;
        int i2 = 16;
        int i3 = 0;
        int i4 = 16;
        while (i4 < 336) {
            int i5 = ((i3 % 2) * 18) + i2;
            while (i5 < 205) {
                float f9 = i4 * f7;
                float f10 = i5 * f8;
                float f11 = f6;
                float f12 = f7 * 12.0f;
                float l = Utilities.l(Math.min(Math.min(i4, 336 - i4), Math.min(i5, 205 - i5)) / 48.0f);
                int i6 = i;
                float A = f * f11 * dja.A(l, 2.0f, 3.0f, l * l);
                if (i6 >= 0) {
                    float l2 = Utilities.l((f2 - Utilities.u(f9, f10, this.Z0 * this.c1, this.a1 * this.d1)) / pm.M(120.0f));
                    if (z) {
                        f12 = dja.A(l2, 0.8f, 1.0f, f12);
                        A *= 1.0f - Utilities.l(l2 * 1.6f);
                    } else {
                        f3 = f9;
                        f12 *= (((((float) Math.sin(l2 * 3.141592653589793d)) * 0.28f) + l2) * 0.8f) + 0.2f;
                        A *= Utilities.l(l2 * 1.6f);
                        paint.setAlpha((int) (A * 255.0f));
                        float f13 = f12 / 2.0f;
                        RectF rectF = this.L;
                        rectF.set(f3 - f13, f10 - f13, f3 + f13, f10 + f13);
                        canvas.drawBitmap(m, (Rect) null, rectF, paint);
                        i5 += 37;
                        f6 = f11;
                        i = i6;
                    }
                }
                f3 = f9;
                paint.setAlpha((int) (A * 255.0f));
                float f132 = f12 / 2.0f;
                RectF rectF2 = this.L;
                rectF2.set(f3 - f132, f10 - f132, f3 + f132, f10 + f132);
                canvas.drawBitmap(m, (Rect) null, rectF2, paint);
                i5 += 37;
                f6 = f11;
                i = i6;
            }
            i4 += 33;
            i3++;
            i2 = 16;
        }
        paint.setColorFilter(null);
        paint.setAlpha(jq7.d4);
        canvas.restore();
    }

    public final void u(Canvas canvas, t1g t1gVar, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f6 <= 0.01f || t1gVar.w == null) {
            return;
        }
        float f7 = (((0.05f * f4) + 1.0f) * ((f3 * 176.0f) / 128.0f)) / 2.0f;
        float f8 = f - f7;
        float f9 = f2 - f7;
        float f10 = f + f7;
        float f11 = f2 + f7;
        RectF rectF = this.L;
        rectF.set(f8, f9, f10, f11);
        Paint paint = this.y;
        int alpha = paint.getAlpha();
        paint.setColor(-16044452);
        paint.setAlpha((int) (Utilities.l(t1gVar.m.a) * Utilities.l((f5 * 0.12f) + (f4 * (-0.049999997f)) + 0.16f) * 255.0f * f6));
        canvas.drawBitmap(t1gVar.w, (Rect) null, rectF, paint);
        paint.setColor(-1);
        paint.setAlpha(alpha);
    }

    public final t1g w(bvd bvdVar) {
        String str = bvdVar.address;
        LinkedHashMap linkedHashMap = this.f;
        t1g t1gVar = (t1g) linkedHashMap.get(str);
        if (t1gVar == null) {
            t1gVar = new t1g(this, bvdVar);
            linkedHashMap.put(bvdVar.address, t1gVar);
        }
        t1gVar.b = bvdVar;
        return t1gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(float f, float f2, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        float[] y;
        getParent().requestDisallowInterceptTouchEvent(false);
        removeCallbacks(this.E1);
        removeCallbacks(this.F1);
        this.A0 = f2;
        if (this.q0) {
            szf szfVar = (szf) this.d.c;
            float f3 = szfVar.U0;
            eyf eyfVar = szfVar.W0;
            if (f3 > 0.0f) {
                pm.r(eyfVar);
                pm.i3(eyfVar, 1650L);
            }
        }
        t1g t1gVar = this.k0;
        if (t1gVar != null) {
            s1g s1gVar = t1gVar.g;
            s1g s1gVar2 = t1gVar.i;
            s1g s1gVar3 = t1gVar.f;
            s1g s1gVar4 = t1gVar.e;
            k1g j = j(t1gVar);
            if (j != null) {
                j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
            }
            if (this.q0) {
                Matrix matrix = this.s;
                if (z) {
                    if (this.O0 == 2) {
                        float[] fArr = {s1gVar4.a, s1gVar3.a};
                        matrix.mapPoints(fArr);
                        s1g s1gVar5 = t1gVar.h;
                        float f4 = this.M0;
                        s1gVar5.b = f4;
                        s1gVar2.b = this.N0;
                        J(t1gVar, fArr, new float[]{this.K0, this.L0, f4}, false);
                    } else {
                        F(t1gVar);
                    }
                } else if (this.x0) {
                    t1gVar.H = (byte) 5;
                    long j2 = this.R0 + 1;
                    this.R0 = j2;
                    t1gVar.I = j2;
                    t1gVar.J = 0L;
                    this.j0 = true;
                    s1g s1gVar6 = this.g0;
                    s1gVar6.a(Math.max(30.0f, s1gVar6.a));
                    s1gVar4.d = 500.0f;
                    s1gVar4.e = 0.9f;
                    float M = pm.M(15.0f);
                    Paint paint = this.K;
                    paint.setTextSize(M);
                    s1gVar4.b = ((getWidth() / 2.0f) - ((paint.measureText(md6.M0(2131745852, null)) + pm.M(72.0f)) / 2.0f)) + pm.M(30.0f);
                    s1gVar3.d = 500.0f;
                    s1gVar3.e = 0.9f;
                    s1gVar3.b = h();
                    s1gVar.d = 240.0f;
                    s1gVar.e = 0.95f;
                    s1gVar.b = 0.0f;
                    t1gVar.j.b = 0.0f;
                    s1gVar2.b = 0.0f;
                    if (t1gVar.a.equals(this.T0)) {
                        l();
                    }
                    performHapticFeedback(16);
                } else {
                    float[] fArr2 = {s1gVar4.a, s1gVar3.a};
                    matrix.mapPoints(fArr2);
                    float f5 = fArr2[0];
                    if (f5 >= 0.0f && f5 <= this.c1) {
                        float f6 = fArr2[1];
                        if (f6 >= 0.0f && f6 <= this.d1) {
                            z2 = true;
                            if (this.s0) {
                                z3 = z2;
                                if (((float) Math.hypot(f, f2)) > pm.M(700.0f) && (z3 || f2 < (-pm.M(600.0f)))) {
                                    z4 = true;
                                    y = z3 ? y(t1gVar, fArr2[0], fArr2[1], false) : null;
                                    if (z4) {
                                        y = y(t1gVar, Math.max(0.0f, Math.min(this.c1, (f * 0.08f) + fArr2[0])), Math.max(0.0f, Math.min(this.d1, (f2 * 0.08f) + fArr2[1])), true);
                                    }
                                    if (y != null) {
                                        J(t1gVar, fArr2, y, false);
                                        t1gVar.P = z4;
                                        if (z4) {
                                            s1gVar4.d = 260.0f;
                                            s1gVar4.e = 0.8f;
                                            s1gVar3.d = 260.0f;
                                            s1gVar3.e = 0.8f;
                                        }
                                    } else {
                                        F(t1gVar);
                                    }
                                }
                            } else {
                                z3 = z2;
                            }
                            z4 = false;
                            if (z3) {
                            }
                            if (z4) {
                            }
                            if (y != null) {
                            }
                        }
                    }
                    z2 = false;
                    if (this.s0) {
                    }
                    z4 = false;
                    if (z3) {
                    }
                    if (z4) {
                    }
                    if (y != null) {
                    }
                }
            } else if (this.r0 || this.m0) {
                s1g s1gVar7 = t1gVar.l;
                s1gVar7.d = 380.0f;
                s1gVar7.e = 0.62f;
                s1gVar7.b = 0.0f;
                s1gVar2.a = c(s1gVar2.a);
                s1gVar2.b = c(s1gVar2.b);
            } else if (!z) {
                if (this.y0) {
                    this.l0 = t1gVar;
                    s1gVar.c += 3.0f;
                    long j3 = this.R0 + 1;
                    this.R0 = j3;
                    t1gVar.I = j3;
                    t1gVar.S = true;
                    t1gVar.T = false;
                    vm vmVar = t1gVar.c;
                    vmVar.y0 = true;
                    vmVar.u0(false);
                    performHapticFeedback(3);
                } else {
                    ((szf) this.a).W0(t1gVar.b);
                }
            }
        }
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.S0 = null;
        }
        if (t1gVar != null && (this.q0 || this.r0 || this.m0)) {
            k();
        }
        this.m1 = false;
        this.s0 = false;
        this.x0 = false;
        this.m0 = false;
        this.r0 = false;
        this.q0 = false;
        this.u0 = false;
        this.t0 = false;
        this.k0 = null;
        this.R.b = 0.0f;
        this.S.b = 0.0f;
        P();
        h0();
    }

    public final float[] y(t1g t1gVar, float f, float f2, boolean z) {
        float f3;
        float f4;
        float f5;
        ArrayList arrayList;
        float nextFloat;
        if (!z) {
            t1gVar.N = false;
            return new float[]{f, f2, t1gVar.h.b};
        }
        ArrayList<RectF> stickerObstacles = this.c.getStickerObstacles();
        float f6 = this.c1 * 0.012f;
        int size = stickerObstacles.size();
        int i = 0;
        while (i < size) {
            RectF rectF = stickerObstacles.get(i);
            i++;
            float f7 = -f6;
            rectF.inset(f7, f7);
        }
        stickerObstacles.get(2).left -= this.c1 * 0.035f;
        float M = pm.M(32.0f) / V();
        float f8 = t1gVar.h.b;
        t1gVar.N = false;
        ArrayList arrayList2 = new ArrayList();
        for (t1g t1gVar2 : this.f.values()) {
            if (t1gVar2 != t1gVar && t1gVar2.b()) {
                arrayList2.add(t1gVar2);
            }
        }
        boolean z2 = (Float.isNaN(f) || Float.isNaN(f2)) ? false : true;
        if (!z2 && t1gVar == this.o1 && this.q1 != null && arrayList2.isEmpty()) {
            return (float[]) this.q1.clone();
        }
        if (z2) {
            f3 = f;
            f4 = f2;
        } else {
            f3 = this.c1 * 0.6f;
            f4 = this.d1 * 0.68f;
        }
        Random random = new Random((System.nanoTime() / 400000000) + (arrayList2.size() * 31) + (t1gVar.a.hashCode() * 7919));
        float f9 = qm8.f(random, 0.04f, 0.05f);
        float f10 = 0.5f;
        float nextFloat2 = (((random.nextFloat() - 0.5f) * 0.08f) + 0.5f) * this.c1;
        float nextFloat3 = this.d1 * (((random.nextFloat() - 0.5f) * 0.08f) + 0.55f);
        float V = V() * M * 0.5f;
        float f11 = -3.4028235E38f;
        float[] fArr = null;
        float f12 = V;
        while (f12 <= this.d1 - V) {
            float f13 = f10;
            float f14 = V;
            while (true) {
                float f15 = this.c1;
                if (f14 <= f15 - V) {
                    float min = Math.min(Math.min(f14, f15 - f14), Math.min(f12, this.d1 - f12));
                    float f16 = f9;
                    float min2 = Math.min(Math.max(0.74f, 1.0f - (arrayList2.size() * f9)) * f8, min / (V() * f13));
                    int size2 = stickerObstacles.size();
                    float f17 = M;
                    float f18 = f8;
                    int i2 = 0;
                    float f19 = Float.MAX_VALUE;
                    while (i2 < size2) {
                        ArrayList<RectF> arrayList3 = stickerObstacles;
                        RectF rectF2 = stickerObstacles.get(i2);
                        f19 = Math.min(f19, Utilities.u(f14, f12, Math.max(rectF2.left, Math.min(rectF2.right, f14)), Math.max(rectF2.top, Math.min(rectF2.bottom, f12))));
                        i2++;
                        stickerObstacles = arrayList3;
                        z2 = z2;
                    }
                    ArrayList<RectF> arrayList4 = stickerObstacles;
                    boolean z3 = z2;
                    float min3 = Math.min(min2, f19 / (V() * 0.44f));
                    int i3 = 0;
                    for (int size3 = arrayList2.size(); i3 < size3; size3 = size3) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        t1g t1gVar3 = (t1g) obj;
                        min3 = Math.min(min3, (Utilities.u(f14, f12, t1gVar3.e.b, t1gVar3.f.b) / (V() * 0.29f)) - t1gVar3.h.b);
                    }
                    float l = ((Utilities.l((min - ((V() * f13) * min3)) / pm.M(14.0f)) * 0.1f) + 0.9f) * min3;
                    if (l < f17) {
                        arrayList = arrayList2;
                    } else {
                        if (arrayList2.isEmpty()) {
                            float f20 = this.c1 * 0.6f;
                            float A = vd4.A(f3, f20, 0.2f, f20);
                            float f21 = this.d1 * 0.68f;
                            nextFloat = (random.nextFloat() * pm.M(5.0f)) + (V() * 1.1f * l) + (Utilities.u(f14, f12, A, vd4.A(f4, f21, 0.2f, f21)) * (-0.45f));
                            f5 = l;
                            arrayList = arrayList2;
                        } else {
                            float f22 = f12 * l * l;
                            float f23 = l * l;
                            int size4 = arrayList2.size();
                            float f24 = f14 * l * l;
                            int i4 = 0;
                            float f25 = Float.MAX_VALUE;
                            float f26 = 0.0f;
                            while (i4 < size4) {
                                Object obj2 = arrayList2.get(i4);
                                int i5 = i4 + 1;
                                t1g t1gVar4 = (t1g) obj2;
                                float f27 = l;
                                s1g s1gVar = t1gVar4.e;
                                int i6 = size4;
                                s1g s1gVar2 = t1gVar4.h;
                                ArrayList arrayList5 = arrayList2;
                                s1g s1gVar3 = t1gVar4.f;
                                f25 = Math.min(f25, Utilities.u(f14, f12, s1gVar.b, s1gVar3.b) - ((s1gVar2.b + f27) * (V() * 0.4f)));
                                float f28 = s1gVar2.b;
                                float f29 = f28 * f28;
                                float f30 = t1gVar4.e.b;
                                f24 = (f30 * f29) + f24;
                                f22 = (s1gVar3.b * f29) + f22;
                                f23 += f29;
                                f26 = Math.max(0.0f, 1.0f - (Math.abs(s1gVar3.b - f12) / (V() * 0.12f))) + Math.max(0.0f, 1.0f - (Math.abs(f30 - f14) / (V() * 0.12f))) + f26;
                                l = f27;
                                i4 = i5;
                                size4 = i6;
                                arrayList2 = arrayList5;
                            }
                            f5 = l;
                            arrayList = arrayList2;
                            nextFloat = ((random.nextFloat() * pm.M(10.0f)) + (((((Math.min(Math.min(min, f19), V()) * 0.2f) + ((V() * (f5 * 0.9f)) + ((f25 < 0.0f ? f25 * 2.5f : Math.min(f25, V() * 0.3f)) * 1.2f))) - (Utilities.u(f24 / f23, f22 / f23, nextFloat2, nextFloat3) * 0.35f)) - ((V() * f26) * 0.08f)) - (Utilities.u(f14, f12, this.c1 * f13, this.d1 * 0.55f) * 0.04f))) - (z3 ? Utilities.u(f14, f12, f3, f4) * 0.04f : 0.0f);
                        }
                        if (nextFloat > f11) {
                            f11 = nextFloat;
                            fArr = new float[]{f14, f12, f5};
                        }
                    }
                    f14 += pm.M(5.0f);
                    f9 = f16;
                    M = f17;
                    f8 = f18;
                    stickerObstacles = arrayList4;
                    z2 = z3;
                    arrayList2 = arrayList;
                }
            }
            f12 += pm.M(5.0f);
            f10 = f13;
            f9 = f9;
        }
        return fArr;
    }
}
