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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gye extends View {
    public static final /* synthetic */ int M1 = 0;
    public float A0;
    public ls5 A1;
    public float B0;
    public ls5 B1;
    public float C0;
    public final pe C1;
    public float D0;
    public final gc D1;
    public float E0;
    public final vxe E1;
    public float F0;
    public final vxe F1;
    public float G0;
    public long G1;
    public final Paint H;
    public float H0;
    public boolean H1;
    public final RectF I;
    public float I0;
    public final aye I1;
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
    public final zxe P;
    public boolean P0;
    public final yxe Q;
    public long Q0;
    public final dye R;
    public long R0;
    public final dye S;
    public VelocityTracker S0;
    public final dye T;
    public String T0;
    public final dye U;
    public String U0;
    public final dye V;
    public long V0;
    public final ArrayList W;
    public fye W0;
    public fye X0;
    public float Y0;
    public float Z0;
    public final e a;
    private final Path a0;
    public float a1;
    public final boolean b;
    public final Paint b0;
    public boolean b1;
    public final nwe c;
    public final LinearGradient c0;
    public float c1;
    public final m7b d;
    public final Matrix d0;
    public float d1;
    public final SharedPreferences e;
    public float e0;
    public boolean e1;
    public final LinkedHashMap f;
    public float f0;
    public TL_wallet.card f1;
    public final dye g0;
    public String g1;
    public final ArrayList h;
    public final Paint h0;
    public boolean h1;
    public final qi9 i0;
    public boolean i1;
    public boolean j0;
    public int j1;
    public fye k0;
    public final vxe k1;
    public fye l0;
    public boolean l1;
    public boolean m0;
    public boolean m1;
    public final ArrayList n;
    public final Paint n0;
    public boolean n1;
    public final Paint o0;
    public fye o1;
    public final Paint p0;
    public txe p1;
    public boolean q0;
    public float[] q1;
    public final Matrix r;
    public boolean r0;
    public float r1;
    public final Matrix s;
    public boolean s0;
    public final float[] s1;
    public boolean t0;
    public final dye t1;
    public boolean u0;
    public final dye u1;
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

    public gye(e eVar, nwe nweVar, m7b m7bVar, TL_wallet.card cardVar) {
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
        Paint paint = new Paint(1);
        this.J = paint;
        Paint paint2 = new Paint(1);
        this.K = paint2;
        this.L = new RectF();
        this.M = new Path();
        this.N = new float[450];
        this.O = new int[q28.B3];
        this.R = new dye(0.0f, 260.0f, 0.78f);
        this.S = new dye(0.0f, 420.0f, 0.72f);
        this.T = new dye(1.0f, 420.0f, 0.38f);
        this.U = new dye(0.0f, 170.0f, 0.42f);
        this.V = new dye(0.0f, 170.0f, 0.42f);
        this.W = new ArrayList();
        this.a0 = new Path();
        Paint paint3 = new Paint(1);
        this.b0 = paint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, 16777215, 352321535, 16777215, 16777215}, new float[]{0.0f, 0.36f, 0.5f, 0.64f, 1.0f}, Shader.TileMode.CLAMP);
        this.c0 = linearGradient;
        this.d0 = new Matrix();
        this.g0 = new dye(0.0f, 120.0f, 1.0f);
        this.h0 = new Paint(1);
        this.n0 = new Paint(1);
        this.o0 = new Paint(1);
        this.p0 = new Paint(1);
        this.Y0 = 1.0f;
        this.Z0 = 0.5f;
        this.a1 = 0.5f;
        this.k1 = new vxe(this, (byte) 1);
        this.s1 = new float[3];
        this.t1 = new dye(0.0f, 260.0f, 1.0f);
        this.u1 = new dye(0.0f, 220.0f, 1.0f);
        Paint paint4 = new Paint(1);
        this.v1 = paint4;
        Paint paint5 = new Paint(1);
        this.w1 = paint5;
        this.x1 = new Matrix();
        this.y1 = new Path();
        this.z1 = new RectF();
        this.C1 = new pe(this, b);
        byte b2 = 14;
        this.D1 = new gc(this, b2);
        this.E1 = new vxe(this, (byte) 2);
        this.F1 = new vxe(this, b);
        this.I1 = new aye(this);
        this.J1 = new RectF();
        Paint paint6 = new Paint(1);
        this.K1 = paint6;
        paint6.setColor(-16777216);
        paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.L1 = new Rect();
        this.a = eVar;
        boolean z = cardVar != null;
        this.b = z;
        qi9 qi9Var = new qi9(R.raw.wallet_gift_trash, an.M(42.0f), an.M(42.0f), true, null);
        this.i0 = qi9Var;
        qi9Var.N(this);
        this.c = nweVar;
        this.d = m7bVar;
        paint3.setShader(linearGradient);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        if (z) {
            sharedPreferences = null;
        } else {
            sharedPreferences = getContext().getSharedPreferences("wallet_card_stickers_" + eVar.getCurrentAccount() + "_" + c.F(eVar.getCurrentAccount()).A(), 0);
        }
        this.e = sharedPreferences;
        this.T0 = z ? null : sharedPreferences.getString("style", null);
        this.l1 = (z || wp7.g1().getBoolean("walletcardstickerhint", false)) ? false : true;
        Paint.Style style = Paint.Style.STROKE;
        paint4.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint4.setStrokeCap(cap);
        paint4.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(-1);
        setImportantForAccessibility(2);
        setTranslationZ(an.M(24.0f));
        paint.setStyle(style);
        paint.setStrokeCap(cap);
        paint2.setTypeface(an.o());
        yxe yxeVar = new yxe(this, getContext());
        this.Q = yxeVar;
        zxe zxeVar = new zxe(this, getContext());
        this.P = zxeVar;
        yxeVar.setTag(hwe.r0);
        nweVar.getFrontFace().addView(yxeVar, 0, hyg.c(-1.0f, -1));
        nweVar.getFrontFace().addView(zxeVar, nweVar.getStickerLayerIndex(), hyg.c(-1.0f, -1));
        if (z) {
            zxeVar.addOnLayoutChangeListener(new on1(this, b2));
            d(cardVar);
            return;
        }
        int currentAccount = eVar.getCurrentAccount();
        wp7 w1 = wp7.w1(currentAccount);
        long e = aee.h(currentAccount).e();
        TLRPC.UserFull c2 = w1.c2(e);
        if (c2 == null) {
            w1.k3(w1.b2(Long.valueOf(e)), 0, true, new sse(this, (byte) 1));
            return;
        }
        this.G1 = SystemClock.elapsedRealtime();
        TL_wallet.card cardVar2 = c2.wallet_card;
        d(cardVar2 == null ? new TL_wallet.card() : cardVar2);
    }

    public static boolean G(int i, String str) {
        if (!TextUtils.isEmpty(str)) {
            int lastIndexOf = str.lastIndexOf(45);
            Set set = wp7.w1(i).r4.F0.f;
            if (set != null) {
                if (lastIndexOf > 0) {
                    str = str.substring(0, lastIndexOf);
                }
                if (set.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Path I(fye fyeVar) {
        Bitmap bitmap;
        int i;
        int i2;
        boolean z;
        int i3;
        if (fyeVar == null || fyeVar.F != null || (bitmap = fyeVar.u) == null) {
            if (fyeVar == null) {
                return null;
            }
            return fyeVar.F;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, 128, 128, true);
        int[] iArr = new int[TLObject.FLAG_14];
        createScaledBitmap.getPixels(iArr, 0, 128, 0, 0, 128, 128);
        if (createScaledBitmap != fyeVar.u) {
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
        fyeVar.F = path;
        return path;
    }

    public static void K(ls5 ls5Var, float f, float f2) {
        o(ls5Var, 3);
        ls5Var.q(0.0f, f - ls5Var.getPaddingLeft());
        ls5Var.setTranslationY(f2 - ls5Var.getLayoutParams().height);
        ls5Var.invalidate();
    }

    public static double O(float f) {
        return Math.round(f * 100.0f) / 100.0d;
    }

    public static String U(TL_wallet.card cardVar) {
        StringBuilder sb = new StringBuilder();
        ArrayList<ipc> arrayList = cardVar.stickers;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                ipc ipcVar = arrayList.get(i);
                i++;
                ipc ipcVar2 = ipcVar;
                TL_wallet.nftItem nftitem = ipcVar2.nft;
                if (nftitem != null) {
                    sb.append(nftitem.address);
                    sb.append(':');
                    sb.append(z(ipcVar2.coordinates));
                    sb.append(';');
                }
            }
        }
        sb.append("bg:");
        TL_wallet.nftItem nftitem2 = cardVar.bg_nft_item;
        sb.append(nftitem2 == null ? null : nftitem2.address);
        return sb.toString();
    }

    public static boolean b(fye fyeVar) {
        TL_wallet.nftItem nftitem;
        return (fyeVar == null || (nftitem = fyeVar.b) == null || nftitem.gift == null) ? false : true;
    }

    public static float c(float f) {
        float f2 = f % 360.0f;
        if (f2 > 180.0f) {
            f2 -= 360.0f;
        }
        return f2 < -180.0f ? f2 + 360.0f : f2;
    }

    public static void g0(int i, TL_wallet.card cardVar) {
        TLRPC.UserFull c2 = wp7.w1(i).c2(aee.h(i).e());
        if (c2 == null) {
            return;
        }
        c2.wallet_card = cardVar;
        ms7.b0(i).q2(c2, false);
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
    public static void o(ls5 ls5Var, int i) {
        if ((ls5Var.getTag() instanceof Integer) && ((Integer) ls5Var.getTag()).intValue() == i) {
            return;
        }
        ls5Var.setTag(Integer.valueOf(i));
        ls5Var.a = i;
        ls5Var.q(1.0f, 0.0f);
    }

    public static float v(float f, float f2, float f3) {
        float l = Utilities.l((f - f2) / (f3 - f2));
        return uwb.B(l, 2.0f, 3.0f, l * l);
    }

    public static String z(TL_stories.MediaAreaCoordinates mediaAreaCoordinates) {
        return mediaAreaCoordinates == null ? "" : String.format(Locale.US, "%.2f,%.2f,%.2f,%.2f", Double.valueOf(mediaAreaCoordinates.x), Double.valueOf(mediaAreaCoordinates.y), Double.valueOf(mediaAreaCoordinates.w), Double.valueOf(mediaAreaCoordinates.rotation % 360.0d));
    }

    public final boolean A(txe txeVar) {
        if (!txeVar.isShown()) {
            return false;
        }
        Rect rect = this.L1;
        return txeVar.getGlobalVisibleRect(rect) && rect.width() >= txeVar.getWidth() - 1 && rect.height() >= txeVar.getHeight() - 1;
    }

    public final boolean B() {
        nwe nweVar = this.c;
        this.c1 = nweVar.getFrontFace().getWidth();
        float height = nweVar.getFrontFace().getHeight();
        this.d1 = height;
        if (this.c1 <= 0.0f || height <= 0.0f) {
            return false;
        }
        Matrix matrix = this.r;
        return nweVar.g(this, matrix) && matrix.invert(this.s);
    }

    public final ls5 C(int i, boolean z) {
        ls5 ls5Var = new ls5(getContext(), 3);
        ls5Var.r(true);
        ls5Var.o(11.0f, 6.0f, z ? 15.0f : 11.0f, 7.0f);
        ls5Var.j(z);
        ls5Var.O = Layout.Alignment.ALIGN_NORMAL;
        ls5Var.s(12.0f);
        ls5Var.d = -1L;
        String M0 = oo6.M0(i, null);
        ls5Var.h = ls5.a(M0, ls5Var.getTextPaint());
        ls5Var.v(M0);
        ls5Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        ls5Var.setTranslationZ(getTranslationZ() + 1.0f);
        ((ViewGroup) getParent()).addView(ls5Var, hyg.e(-1, q28.f2, 48));
        return ls5Var;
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

    public final void F(fye fyeVar) {
        float f;
        fyeVar.J = 0L;
        dye dyeVar = fyeVar.h;
        dye dyeVar2 = fyeVar.f;
        dye dyeVar3 = fyeVar.e;
        if (fyeVar.a.equals(this.T0)) {
            l();
        }
        if (fyeVar.b()) {
            float[] M = M(dyeVar3.a, dyeVar2.a);
            dyeVar3.a(M[0]);
            dyeVar2.a(M[1]);
        }
        fyeVar.H = (byte) 4;
        fyeVar.W = 0.0f;
        fyeVar.X = dyeVar3.a;
        fyeVar.Y = dyeVar2.a;
        fyeVar.Z = fyeVar.g.a * dyeVar.a;
        fyeVar.a0 = fyeVar.i.a;
        fyeVar.b0 = this.A0 > ((float) an.M(650.0f)) ? 0.32f : 0.44f;
        this.A0 = 0.0f;
        txe j = j(fyeVar);
        if (j != null) {
            j.animate().cancel();
            j.o();
            f = j.getScaleX();
        } else {
            f = 1.0f;
        }
        fyeVar.c0 = f;
        RectF b0 = b0(fyeVar);
        if (b0 != null) {
            float centerX = b0.centerX() - fyeVar.X;
            float centerY = b0.centerY() - fyeVar.Y;
            float hypot = (float) Math.hypot(centerX, centerY);
            fyeVar.U = hypot > ((float) an.M(6.0f)) ? centerX / hypot : 0.0f;
            fyeVar.V = hypot > ((float) an.M(6.0f)) ? centerY / hypot : 1.0f;
        }
        fyeVar.l.a(0.0f);
        dyeVar.a(1.0f);
        long j2 = this.R0 + 1;
        this.R0 = j2;
        fyeVar.I = j2;
        P();
        h0();
    }

    public final ArrayList H() {
        ArrayList arrayList = new ArrayList(this.f.values());
        List.-EL.sort(arrayList, Comparator$-CC.comparingLong(new zi((byte) 5)));
        return arrayList;
    }

    public final void J(fye fyeVar, float[] fArr, float[] fArr2, boolean z) {
        float f;
        float f2;
        long j = fyeVar.J;
        dye dyeVar = fyeVar.o;
        dye dyeVar2 = fyeVar.n;
        if (j == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            fyeVar.J = j2;
            ArrayList arrayList = new ArrayList();
            for (fye fyeVar2 : this.f.values()) {
                if (fyeVar2 != fyeVar && fyeVar2.b()) {
                    arrayList.add(fyeVar2);
                }
            }
            if (arrayList.size() >= 10) {
                List.-EL.sort(arrayList, Comparator$-CC.comparingLong(new zi((byte) 6)));
                for (int i = 0; i <= arrayList.size() - 10; i++) {
                    fye fyeVar3 = (fye) arrayList.get(i);
                    if (this.d.v()) {
                        F(fyeVar3);
                    } else {
                        W(fyeVar3);
                    }
                }
                k();
            }
        }
        fyeVar.H = (byte) 1;
        fyeVar.Q = false;
        fyeVar.M = false;
        fyeVar.L = false;
        fyeVar.P = z;
        fyeVar.O = z;
        long j3 = this.R0 + 1;
        this.R0 = j3;
        fyeVar.I = j3;
        dyeVar2.a(0.0f);
        dyeVar.a(0.0f);
        dye dyeVar3 = fyeVar.e;
        float f3 = 500.0f;
        float f4 = 0.82f;
        if (z) {
            f2 = 0.82f;
            f = 150.0f;
        } else {
            f = 500.0f;
            f2 = 1.0f;
        }
        dyeVar3.d = f;
        dyeVar3.e = f2;
        dyeVar3.a(fArr[0]);
        dyeVar3.b = fArr2[0];
        dye dyeVar4 = fyeVar.f;
        if (z) {
            f3 = 150.0f;
        } else {
            f4 = 1.0f;
        }
        dyeVar4.d = f3;
        dyeVar4.e = f4;
        dyeVar4.a(fArr[1]);
        float f5 = fArr2[1];
        dyeVar4.b = f5;
        fyeVar.h.b = fArr2[2];
        dye dyeVar5 = fyeVar.g;
        dyeVar5.d = 300.0f;
        dyeVar5.e = 0.5f;
        dyeVar5.b = 1.0f;
        dye dyeVar6 = fyeVar.j;
        dyeVar6.d = z ? 110.0f : 150.0f;
        dyeVar6.e = 0.9f;
        dyeVar6.b = 0.0f;
        fyeVar.m.b = 1.0f;
        fyeVar.l.b = 0.0f;
        float f6 = fArr2[0] - fArr[0];
        float f7 = f5 - fArr[1];
        float max = Math.max(1.0f, (float) Math.hypot(f6, f7));
        fyeVar.U = max > ((float) an.M(6.0f)) ? f6 / max : 0.0f;
        fyeVar.V = max > ((float) an.M(6.0f)) ? f7 / max : 1.0f;
        dye dyeVar7 = fyeVar.k;
        dyeVar7.a(0.9f);
        dyeVar7.b = 0.0f;
        if (z) {
            float min = Math.min(an.M(110.0f), 0.32f * max);
            float f8 = f6 >= 0.0f ? -1.0f : 1.0f;
            dyeVar2.a(0.0f);
            dyeVar2.c = ((-f7) / max) * min * f8 * 20.0f;
            dyeVar.a(0.0f);
            dyeVar.c = uwb.B(min, 0.5f, (f6 / max) * min * f8, 20.0f);
        }
        P();
        h0();
    }

    public final void L(fye fyeVar, TL_stories.MediaAreaCoordinates mediaAreaCoordinates, boolean z) {
        fyeVar.h.a((float) (mediaAreaCoordinates.w / 23.100000381469727d));
        fyeVar.i.a(c((float) mediaAreaCoordinates.rotation));
        fyeVar.N = z;
        fyeVar.e.a((((float) mediaAreaCoordinates.x) / 100.0f) * this.c1);
        fyeVar.f.a((((float) mediaAreaCoordinates.y) / 100.0f) * this.d1);
        fyeVar.g.a(1.0f);
        fyeVar.j.a(0.0f);
        fyeVar.k.a(0.0f);
        fyeVar.n.a(0.0f);
        fyeVar.o.a(0.0f);
        fyeVar.l.a(0.0f);
        fyeVar.H = (byte) 2;
        long j = this.R0 + 1;
        this.R0 = j;
        fyeVar.I = j;
        fyeVar.m.a(1.0f);
        if (fyeVar.J == 0) {
            long j2 = this.V0 + 1;
            this.V0 = j2;
            fyeVar.J = j2;
        }
        if (fyeVar.a.equals(this.T0)) {
            this.X0 = fyeVar;
            this.W0 = fyeVar;
            this.Y0 = 1.0f;
            e();
        }
    }

    public final float[] M(float f, float f2) {
        float[] fArr = {f, f2};
        this.r.mapPoints(fArr);
        return fArr;
    }

    public final void N(fye fyeVar, float f, float f2) {
        dye dyeVar = fyeVar.e;
        dye dyeVar2 = fyeVar.h;
        float[] M = M(dyeVar.a, fyeVar.f.a);
        float t = Utilities.t(f, f2, M[0], M[1]);
        if (Float.isNaN(this.I0)) {
            this.I0 = t;
            this.J0 = dyeVar2.b;
        }
        if (Math.abs(t - this.I0) > an.M(5.0f)) {
            dye dyeVar3 = fyeVar.q;
            dyeVar3.d = 700.0f;
            dyeVar3.e = 1.0f;
            dyeVar3.b = 1.0f;
        }
        float M2 = an.M(32.0f) / V();
        boolean z = this.m0;
        float f3 = this.J0;
        float f4 = this.I0;
        float max = z ? (f3 * t) / Math.max(1.0f, f4) : jl4.z(1.21f, M2, (t - f4) / an.M(110.0f), f3);
        dyeVar2.d = 900.0f;
        dyeVar2.e = 1.0f;
        dyeVar2.b = Math.max(M2, Math.min(1.21f, max));
        if (t < an.M(14.0f)) {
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
        dye dyeVar4 = fyeVar.i;
        dyeVar4.d = 900.0f;
        dyeVar4.e = 0.95f;
        if (z2) {
            f5 = round;
        }
        dyeVar4.b = f5;
    }

    public final void P() {
        if (this.b || this.c1 <= 0.0f || this.d1 <= 0.0f) {
            return;
        }
        SharedPreferences.Editor edit = this.e.edit();
        for (fye fyeVar : this.f.values()) {
            boolean b = fyeVar.b();
            String str = fyeVar.a;
            if (b) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("x", fyeVar.e.b / this.c1);
                    jSONObject.put("y", fyeVar.f.b / this.d1);
                    jSONObject.put("r", fyeVar.i.b);
                    jSONObject.put("s", fyeVar.h.b);
                    jSONObject.put("q", fyeVar.N);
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

    public final float Q(fye fyeVar) {
        return (((1.0f - (fyeVar.q.a * 0.9f)) * fyeVar.l.a * 0.04f) + 1.0f) * V() * fyeVar.g.a * fyeVar.h.a;
    }

    public final void R() {
        if (this.h1 && this.j1 == 0) {
            if (!this.e1 && (this.t0 || !B())) {
                an.i3(this.k1, 1000L);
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
                fye fyeVar = (fye) obj;
                boolean b2 = fyeVar.b();
                String str2 = fyeVar.a;
                if (b2) {
                    sb.append(str2);
                    sb.append(':');
                    sb.append(z(c0(fyeVar)));
                    sb.append(';');
                    if (str2.equals(this.T0) && m(fyeVar)) {
                        str = str2;
                    }
                }
            }
            if (w50.k(sb, "bg:", str).equals(this.g1)) {
                this.h1 = false;
                return;
            }
            cjd cjdVar = new cjd();
            cjdVar.stickers = new ArrayList<>();
            ArrayList H2 = H();
            int size2 = H2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = H2.get(i2);
                i2++;
                fye fyeVar2 = (fye) obj2;
                boolean b3 = fyeVar2.b();
                String str3 = fyeVar2.a;
                if (b3) {
                    e4c e4cVar = new e4c();
                    e4cVar.nft_address = str3;
                    e4cVar.coordinates = c0(fyeVar2);
                    cjdVar.stickers.add(e4cVar);
                    if (str3.equals(this.T0) && m(fyeVar2)) {
                        cjdVar.bg_nft_address = str3;
                    }
                }
            }
            this.h1 = false;
            int currentAccount = this.a.getCurrentAccount();
            TL_wallet.card cardVar = this.f1;
            TL_wallet.card cardVar2 = new TL_wallet.card();
            TL_wallet.card cardVar3 = this.f1;
            if (cardVar3 != null) {
                cardVar2.address = cardVar3.address;
                cardVar2.balance = cardVar3.balance;
                cardVar2.setStakedBalance(cardVar3.hasStakedBalance(), this.f1.staked_balance);
                cardVar2.setMonthlyProfit(this.f1.hasMonthlyProfit(), this.f1.monthly_profit);
            }
            ArrayList<e4c> arrayList = cjdVar.stickers;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                e4c e4cVar2 = arrayList.get(i3);
                i3++;
                e4c e4cVar3 = e4cVar2;
                fye fyeVar3 = (fye) this.f.get(e4cVar3.nft_address);
                if (fyeVar3 != null && fyeVar3.b != null) {
                    ipc ipcVar = new ipc();
                    ipcVar.nft = fyeVar3.b;
                    ipcVar.coordinates = e4cVar3.coordinates;
                    cardVar2.stickers.add(ipcVar);
                    if (e4cVar3.nft_address.equals(cjdVar.bg_nft_address)) {
                        cardVar2.bg_nft_item = fyeVar3.b;
                    }
                }
            }
            g0(currentAccount, cardVar2);
            this.j1 = ConnectionsManager.getInstance(currentAccount).sendRequestTyped(cjdVar, new oc(b), new gq1((Object) this, currentAccount, (Object) cardVar, (byte) 5));
        }
    }

    public final ipc S(String str) {
        ArrayList<ipc> arrayList;
        TL_wallet.card cardVar = this.f1;
        if (cardVar != null && (arrayList = cardVar.stickers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                ipc ipcVar = arrayList.get(i);
                i++;
                ipc ipcVar2 = ipcVar;
                TL_wallet.nftItem nftitem = ipcVar2.nft;
                if (nftitem != null && str.equals(nftitem.address)) {
                    return ipcVar2;
                }
            }
        }
        return null;
    }

    public final void T(txe txeVar) {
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
        txeVar.animate().cancel();
        txeVar.n(txeVar.getScaleX() * txeVar.D0);
        txeVar.setScaleX(1.0f);
        txeVar.setScaleY(1.0f);
        txeVar.m(1.0f, 150L, null);
        final fye w = w(txeVar.B0);
        String str = w.a;
        if (!b(w) && !w.b()) {
            this.w0 = false;
            return;
        }
        w66 K = w66.K(this.a, txeVar);
        if (m(w) || str.equals(this.T0)) {
            K.b(R.drawable.msg_colors, oo6.M0(str.equals(this.T0) ? 2131742545 : 2131742551, null), new Runnable(this) { // from class: xxe
                public final /* synthetic */ gye b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    fye fyeVar = w;
                    gye gyeVar = this.b;
                    switch (b3) {
                        case 0:
                            gyeVar.e0(fyeVar);
                            break;
                        default:
                            gyeVar.d0(fyeVar.b);
                            break;
                    }
                }
            }, false);
        }
        K.b(R.drawable.msg_sticker, oo6.M0(w.b() ? 2131742544 : 2131742552, null), new Runnable(this) { // from class: xxe
            public final /* synthetic */ gye b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                fye fyeVar = w;
                gye gyeVar = this.b;
                switch (b3) {
                    case 0:
                        gyeVar.e0(fyeVar);
                        break;
                    default:
                        gyeVar.d0(fyeVar.b);
                        break;
                }
            }
        }, false);
        K.p = new vxe(this, b2);
        ((bwe) this.d.c).g1(K, txeVar);
        performHapticFeedback(0);
    }

    public final float V() {
        return this.c1 * 0.231f;
    }

    public final void W(fye fyeVar) {
        if (fyeVar.a.equals(this.T0)) {
            l();
        }
        fyeVar.N = false;
        g(fyeVar);
        txe j = j(fyeVar);
        if (j != null) {
            j.setScaleX(0.93f);
            j.setScaleY(0.93f);
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
        }
        performHapticFeedback(3);
        P();
        h0();
    }

    public final void X(fye fyeVar, float f, float f2) {
        float[] fArr;
        this.l0 = null;
        this.q0 = true;
        boolean z = this.O0 == 2;
        this.s0 = z;
        if (this.l1) {
            this.m1 = fyeVar == this.o1 && !z;
            this.n1 = false;
            this.l1 = false;
            wp7.g1().edit().putBoolean("walletcardstickerhint", true).apply();
        }
        boolean z2 = fyeVar.N;
        dye dyeVar = fyeVar.m;
        dye dyeVar2 = fyeVar.f;
        dye dyeVar3 = fyeVar.e;
        if (z2) {
            fyeVar.N = false;
            dye dyeVar4 = fyeVar.h;
            dyeVar4.d = 420.0f;
            dyeVar4.e = 0.8f;
            dyeVar4.b = 1.0f;
        }
        txe j = j(fyeVar);
        if (j != null) {
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
        }
        this.x0 = false;
        if (this.s0) {
            fArr = M(dyeVar3.a, dyeVar2.a);
        } else {
            RectF b0 = b0(fyeVar);
            if (b0 == null) {
                return;
            }
            float[] fArr2 = {b0.centerX(), b0.centerY()};
            dye dyeVar5 = fyeVar.g;
            dyeVar5.d = 500.0f;
            dyeVar5.e = 0.75f;
            dyeVar5.a((f(fyeVar) * b0.width()) / V());
            dyeVar.a(0.0f);
            ((bwe) this.d.c).f1(0L);
            fArr = fArr2;
        }
        dyeVar3.d = 1100.0f;
        dyeVar3.e = 0.9f;
        dyeVar3.a(fArr[0]);
        dyeVar2.d = 1100.0f;
        dyeVar2.e = 0.9f;
        dyeVar2.a(fArr[1]);
        fyeVar.H = (byte) 3;
        long j2 = this.R0 + 1;
        this.R0 = j2;
        fyeVar.I = j2;
        dyeVar.b = 1.0f;
        dye dyeVar6 = fyeVar.j;
        dyeVar6.d = 320.0f;
        dyeVar6.e = 0.75f;
        dyeVar6.b = 1.0f;
        fyeVar.l.a(0.0f);
        this.D0 = fArr[0] - f;
        this.E0 = fArr[1] - f2;
        this.R.b = this.s0 ? 1.0f : 0.0f;
        performHapticFeedback(3);
    }

    public final void Y(fye fyeVar, boolean z) {
        this.W0 = this.X0;
        this.X0 = fyeVar;
        this.Y0 = 0.0f;
        this.b1 = z;
        if (fyeVar != null) {
            this.Z0 = fyeVar.e.b / this.c1;
            this.a1 = fyeVar.f.b / this.d1;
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
        txe txeVar;
        txe txeVar2;
        m7b m7bVar;
        boolean z;
        vg0 vg0Var;
        fye fyeVar;
        RectF b0;
        txe j;
        boolean z2 = this.b;
        if (z2) {
            return false;
        }
        if (this.l1) {
            fye fyeVar2 = this.o1;
            if (fyeVar2 != null && fyeVar2.H == 0 && (j = j(fyeVar2)) != null && A(j) && b(this.o1)) {
                fyeVar = this.o1;
            } else {
                ArrayList arrayList = this.h;
                int size = arrayList.size();
                int i = 0;
                float f3 = 0.0f;
                float f4 = 0.0f;
                fye fyeVar3 = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    txe txeVar3 = (txe) obj;
                    fye fyeVar4 = (fye) this.f.get(txeVar3.B0.address);
                    if (fyeVar4 != null && fyeVar4.H == 0 && b(fyeVar4) && txeVar3.isAttachedToWindow() && A(txeVar3) && (b0 = b0(fyeVar4)) != null) {
                        if (fyeVar3 != null) {
                            float f5 = b0.top;
                            if (f5 >= f3 - 1.0f) {
                                if (Math.abs(f5 - f3) <= 1.0f && b0.left < f4) {
                                }
                            }
                        }
                        float f6 = b0.top;
                        f4 = b0.left;
                        f3 = f6;
                        fyeVar3 = fyeVar4;
                    }
                }
                fyeVar = fyeVar3;
            }
            if (fyeVar != null && fyeVar != this.o1) {
                this.o1 = fyeVar;
                this.q1 = null;
                this.r1 = 0.0f;
            }
        }
        fye fyeVar5 = this.o1;
        txe j2 = fyeVar5 == null ? null : j(fyeVar5);
        boolean z3 = this.l1 && fyeVar5 != null && fyeVar5.H == 0 && b(fyeVar5) && j2 != null && A(j2) && !this.w0 && !this.t0;
        if (fyeVar5 != null && (z3 || this.m1)) {
            fyeVar5.a();
            if (this.q1 == null && fyeVar5.u != null) {
                this.q1 = y(fyeVar5, this.c1 * 0.6f, this.d1 * 0.68f, true);
                fyeVar5.N = false;
            }
        }
        float f7 = z3 ? 1.0f : 0.0f;
        dye dyeVar = this.t1;
        dyeVar.b = f7;
        float f8 = ((!z3 && !this.m1) || this.q1 == null || I(fyeVar5) == null) ? 0.0f : 1.0f;
        dye dyeVar2 = this.u1;
        dyeVar2.b = f8;
        boolean b = dyeVar.b(f) | dyeVar2.b(f);
        float f9 = dyeVar.a;
        boolean z4 = f9 > 0.002f || dyeVar2.a > 0.002f;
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
        if (fyeVar5 != null && fyeVar5.H == 0 && fyeVar5.v != null && f9 > 0.002f) {
            float[] E = E(f2 % 2.0f);
            if (Utilities.l(dyeVar.a) * Math.max(E[0], Math.max(E[1], E[2])) >= 0.003f) {
                txeVar = j2;
                txeVar2 = this.p1;
                if (txeVar2 != null && txeVar2 != txeVar) {
                    vg0Var = txeVar2.H;
                    if (vg0Var.getAlpha() != 1.0f) {
                        vg0Var.setAlpha(1.0f);
                    }
                    txeVar2.invalidate();
                }
                this.p1 = txeVar;
                if (txeVar != null) {
                    vg0 vg0Var2 = txeVar.H;
                    if (vg0Var2.getAlpha() != 0.0f) {
                        vg0Var2.setAlpha(0.0f);
                    }
                    txeVar.invalidate();
                }
                if (z3 || dyeVar.a <= 0.5f) {
                    j2 = null;
                }
                if (getParent() instanceof ViewGroup) {
                    RectF b02 = j2 != null ? b0(this.o1) : null;
                    if (b02 != null) {
                        ls5 ls5Var = this.A1;
                        if (ls5Var == null) {
                            ls5Var = C(2131742547, true);
                            this.A1 = ls5Var;
                        } else if (this.n1 && !(z = ls5Var.c0)) {
                            this.n1 = false;
                            this.m1 = false;
                            this.l1 = false;
                            if (z) {
                                ls5Var.f(true);
                            }
                            if (!z2) {
                                wp7.g1().edit().putBoolean("walletcardstickerhint", true).apply();
                            }
                            h0();
                        }
                        K(ls5Var, b02.centerX(), b02.top + an.M(4.0f));
                        ls5 ls5Var2 = this.A1;
                        if (!ls5Var2.c0) {
                            ls5Var2.y();
                        }
                        this.n1 = true;
                    } else {
                        this.n1 = false;
                        ls5 ls5Var3 = this.A1;
                        if (ls5Var3 != null && ls5Var3.c0) {
                            ls5Var3.f(true);
                        }
                    }
                    if (this.m1 && dyeVar2.a > 0.5f && (m7bVar = this.d) != null && m7bVar.v() && D()) {
                        if (this.B1 == null) {
                            this.B1 = C(2131742548, false);
                        }
                        Path path = this.y1;
                        RectF rectF = this.z1;
                        path.computeBounds(rectF, true);
                        float[] M = M(rectF.centerX(), rectF.top);
                        if ((M[1] - an.M(2.0f)) - an.M(56.0f) < a.getCurrentActionBarHeight() + an.m) {
                            float[] M2 = M(rectF.centerX(), rectF.bottom);
                            ls5 ls5Var4 = this.B1;
                            float f10 = M2[0];
                            float M3 = M2[1] + an.M(2.0f);
                            o(ls5Var4, 1);
                            ls5Var4.q(0.0f, f10 - ls5Var4.getPaddingLeft());
                            ls5Var4.setTranslationY(M3);
                            ls5Var4.invalidate();
                        } else {
                            K(this.B1, M[0], M[1] - an.M(2.0f));
                        }
                        ls5 ls5Var5 = this.B1;
                        if (!ls5Var5.c0) {
                            ls5Var5.y();
                        }
                    } else {
                        ls5 ls5Var6 = this.B1;
                        if (ls5Var6 != null && ls5Var6.c0) {
                            ls5Var6.f(true);
                        }
                    }
                }
                return !b || z4;
            }
        }
        txeVar = null;
        txeVar2 = this.p1;
        if (txeVar2 != null) {
            vg0Var = txeVar2.H;
            if (vg0Var.getAlpha() != 1.0f) {
            }
            txeVar2.invalidate();
        }
        this.p1 = txeVar;
        if (txeVar != null) {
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
    public final void a0(le5 le5Var) {
        boolean z;
        Iterator it;
        boolean z2;
        ArrayList arrayList = le5Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
            if (nftitem.gift != null) {
                w(nftitem);
            }
        }
        boolean z3 = this.b;
        if (!z3 && this.H1) {
            long j = this.G1;
            if (le5Var.h && le5Var.g && !le5Var.i && le5Var.m == null && le5Var.l >= j) {
                z = true;
                if (z) {
                    this.H1 = false;
                }
                HashSet hashSet = new HashSet();
                if (z) {
                    ArrayList arrayList2 = le5Var.a;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        hashSet.add(((TL_wallet.nftItem) obj2).address);
                    }
                }
                it = this.f.values().iterator();
                z2 = false;
                while (it.hasNext()) {
                    fye fyeVar = (fye) it.next();
                    boolean z4 = (!z || hashSet.contains(fyeVar.a) || le5Var.c(fyeVar.a)) ? false : true;
                    byte b = fyeVar.H;
                    String str = fyeVar.a;
                    if (b != 3 && (z4 || le5Var.e(str))) {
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

    public final RectF b0(fye fyeVar) {
        txe j = j(fyeVar);
        if (j != null && j.isShown()) {
            Matrix matrix = this.w;
            nwe.l(j, matrix);
            Matrix matrix2 = this.x;
            nwe.l(this, matrix2);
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

    public final TL_stories.TL_mediaAreaCoordinates c0(fye fyeVar) {
        TL_stories.TL_mediaAreaCoordinates tL_mediaAreaCoordinates = new TL_stories.TL_mediaAreaCoordinates();
        float V = V() * fyeVar.h.b;
        tL_mediaAreaCoordinates.x = O((fyeVar.e.b / this.c1) * 100.0f);
        tL_mediaAreaCoordinates.y = O((fyeVar.f.b / this.d1) * 100.0f);
        tL_mediaAreaCoordinates.w = O((V / this.c1) * 100.0f);
        tL_mediaAreaCoordinates.h = O((V / this.d1) * 100.0f);
        float f = fyeVar.i.b % 360.0f;
        if (f < 0.0f) {
            f += 360.0f;
        }
        tL_mediaAreaCoordinates.rotation = O(f);
        return tL_mediaAreaCoordinates;
    }

    public final void d(TL_wallet.card cardVar) {
        byte b;
        this.f1 = cardVar;
        this.g1 = U(cardVar);
        if (this.h1 || this.j1 != 0 || this.t0) {
            return;
        }
        TL_wallet.nftItem nftitem = cardVar.bg_nft_item;
        fye fyeVar = null;
        String str = nftitem == null ? null : nftitem.address;
        boolean equals = TextUtils.equals(str, this.T0);
        if (!equals) {
            this.T0 = str;
            this.U0 = null;
        }
        ArrayList<ipc> arrayList = cardVar.stickers;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                ipc ipcVar = arrayList.get(i);
                i++;
                TL_wallet.nftItem nftitem2 = ipcVar.nft;
                if (nftitem2 != null && nftitem2.gift != null) {
                    w(nftitem2);
                }
            }
        }
        if (this.b) {
            TL_wallet.nftItem nftitem3 = cardVar.bg_nft_item;
            if (nftitem3 != null && nftitem3.gift != null) {
                fyeVar = w(nftitem3);
            }
            this.W0 = fyeVar;
            this.X0 = fyeVar;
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
            fye fyeVar2 = (fye) obj;
            if (fyeVar2.K && (b = fyeVar2.H) != 3 && b != 4 && b != 5) {
                ipc S = S(fyeVar2.a);
                if (S != null) {
                    if (!fyeVar2.b() || !z(c0(fyeVar2)).equals(z(S.coordinates))) {
                        L(fyeVar2, S.coordinates, fyeVar2.N);
                    }
                } else if (fyeVar2.b()) {
                    F(fyeVar2);
                }
            }
        }
        ArrayList<ipc> arrayList2 = cardVar.stickers;
        LinkedHashMap linkedHashMap = this.f;
        if (arrayList2 != null) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                ipc ipcVar2 = arrayList2.get(i3);
                i3++;
                TL_wallet.nftItem nftitem4 = ipcVar2.nft;
                fye fyeVar3 = nftitem4 == null ? null : (fye) linkedHashMap.get(nftitem4.address);
                if (fyeVar3 != null && fyeVar3.H == 2) {
                    long j = this.R0 + 1;
                    this.R0 = j;
                    fyeVar3.I = j;
                }
            }
        }
        if (!equals) {
            String str2 = this.T0;
            fye fyeVar4 = str2 == null ? null : (fye) linkedHashMap.get(str2);
            if (fyeVar4 == null || !fyeVar4.b()) {
                Y(null, true);
            } else {
                Y(fyeVar4, false);
            }
        }
        this.i1 = false;
        P();
        h0();
    }

    public final void d0(TL_wallet.nftItem nftitem) {
        if (B()) {
            fye w = w(nftitem);
            if (w.b()) {
                if (this.d.v()) {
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
        fye fyeVar = this.W0;
        float[] j = uxe.j(fyeVar == null ? null : fyeVar.t);
        fye fyeVar2 = this.X0;
        float[] j2 = uxe.j(fyeVar2 == null ? null : fyeVar2.t);
        boolean z = this.b1;
        float f = this.Y0;
        float B = z ? uwb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
        float[] fArr = new float[18];
        System.arraycopy(new float[]{j[0], j[1], j[2], j2[0], j2[1], j2[2], this.Z0, this.a1, B, this.b1 ? 1.0f : 0.0f}, 0, fArr, 0, 10);
        fye fyeVar3 = this.W0;
        uxe.n(fArr, 0, fyeVar3 == null ? null : fyeVar3.t);
        fye fyeVar4 = this.X0;
        uxe.n(fArr, 1, fyeVar4 == null ? null : fyeVar4.t);
        this.c.setStickerStyle(fArr);
    }

    public final void e0(fye fyeVar) {
        String str = fyeVar.a;
        if (str.equals(this.T0)) {
            l();
            return;
        }
        if (m(fyeVar)) {
            this.T0 = str;
            if (fyeVar.b()) {
                Y(fyeVar, false);
                k();
            } else {
                this.U0 = str;
                f0(fyeVar);
                if (fyeVar.H == 0) {
                    this.U0 = null;
                    this.T0 = null;
                } else {
                    k();
                }
            }
            P();
        }
    }

    public final float f(fye fyeVar) {
        txe j = j(fyeVar);
        if (j == null) {
            return 0.77f;
        }
        vg0 vg0Var = j.H;
        if (j.getWidth() <= 0 || vg0Var.getWidth() <= 0) {
            return 0.77f;
        }
        return ((vg0Var.getWidth() / j.getWidth()) * 288.0f) / 268.0f;
    }

    public final void f0(fye fyeVar) {
        ((bwe) this.d.c).f1(2600L);
        if (B()) {
            float[] y = y(fyeVar, Float.NaN, Float.NaN, true);
            RectF b0 = b0(fyeVar);
            byte b = 0;
            if (y == null || b0 == null) {
                txe j = j(fyeVar);
                if (j != null) {
                    j.animate().rotation(3.0f).setDuration(90L).withEndAction(new wxe(j, b)).start();
                    return;
                }
                return;
            }
            fyeVar.g.a((f(fyeVar) * b0.width()) / V());
            fyeVar.m.a(0.0f);
            fyeVar.j.a(1.0f);
            float[] fArr = {b0.centerX(), b0.centerY()};
            this.s.mapPoints(fArr);
            J(fyeVar, fArr, y, true);
            performHapticFeedback(3);
        }
    }

    public final void g(fye fyeVar) {
        fyeVar.H = (byte) 0;
        fyeVar.J = 0L;
        fyeVar.g.a(1.0f);
        fyeVar.h.a(1.0f);
        fyeVar.i.a(0.0f);
        fyeVar.m.a(0.0f);
        fyeVar.j.a(0.0f);
        fyeVar.k.a(0.0f);
        txe j = j(fyeVar);
        if (j != null) {
            j.animate().cancel();
            j.setScaleX(1.0f);
            j.setScaleY(1.0f);
        }
    }

    public final float h() {
        return (getHeight() - an.M(64.0f)) - an.n;
    }

    public final void h0() {
        if (this.e1 || !isAttachedToWindow()) {
            return;
        }
        aye ayeVar = this.I1;
        removeCallbacks(ayeVar);
        postOnAnimation(ayeVar);
    }

    public final void i(txe txeVar) {
        ArrayList arrayList = this.h;
        if (!arrayList.contains(txeVar)) {
            arrayList.add(txeVar);
        }
        fye w = w(txeVar.B0);
        txeVar.k(w.R, false, w.H == 0 ? 0.0f : 1.0f);
        h0();
    }

    public final txe j(fye fyeVar) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            txe txeVar = (txe) obj;
            if (txeVar.isAttachedToWindow() && txeVar.B0.address.equals(fyeVar.a)) {
                return txeVar;
            }
        }
        return null;
    }

    public final void k() {
        if (this.b || this.i1) {
            return;
        }
        this.h1 = true;
        vxe vxeVar = this.k1;
        an.r(vxeVar);
        an.i3(vxeVar, 1500L);
    }

    public final void l() {
        this.U0 = null;
        this.T0 = null;
        Y(null, true);
        P();
        k();
    }

    public final boolean m(fye fyeVar) {
        return b(fyeVar) && G(this.a.getCurrentAccount(), fyeVar.b.gift.slug);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.C1);
        getViewTreeObserver().addOnPreDrawListener(this.D1);
        for (fye fyeVar : this.f.values()) {
            fyeVar.c.H();
            fyeVar.d.H();
        }
        h0();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnScrollChangedListener(this.C1);
        getViewTreeObserver().removeOnPreDrawListener(this.D1);
        removeCallbacks(this.I1);
        removeCallbacks(this.E1);
        for (fye fyeVar : this.f.values()) {
            fyeVar.c.J();
            fyeVar.d.J();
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
        throw new UnsupportedOperationException("Method not decompiled: gye.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        h0();
    }

    public final void p() {
        an.F2(this.A1);
        an.F2(this.B1);
        this.B1 = null;
        this.A1 = null;
        P();
        an.r(this.k1);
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
        for (fye fyeVar : this.f.values()) {
            fyeVar.c.J();
            fyeVar.d.J();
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
    public final void q(fye fyeVar, float f, float f2) {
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
                if (this.s0 && !z && Utilities.t(f, f2, getWidth() / 2.0f, h()) < an.M(78.0f)) {
                    z2 = true;
                }
                if (z2 != this.x0) {
                    performHapticFeedback(4);
                }
                this.x0 = z2;
                this.R.b = (this.s0 || z) ? 0.0f : 1.0f;
                this.S.b = !z2 ? 1.0f : 0.0f;
                dye dyeVar = fyeVar.e;
                if (z2) {
                    f3 = this.D0;
                } else {
                    float M = an.M(15.0f);
                    Paint paint = this.K;
                    paint.setTextSize(M);
                    f = (getWidth() / 2.0f) - ((paint.measureText(oo6.M0(2131745885, null)) + an.M(72.0f)) / 2.0f);
                    f3 = an.M(30.0f);
                }
                dyeVar.b = f + f3;
                fyeVar.f.b = !z2 ? h() - an.M(46.0f) : f2 + this.E0;
                RectF b0 = b0(fyeVar);
                float V2 = b0 != null ? V() : b0.width();
                dye dyeVar2 = fyeVar.g;
                if (z2) {
                    V = 1.24f * (z ? 1.0f : (V2 * 0.77f) / V());
                } else {
                    V = an.M(38.0f) / V();
                }
                dyeVar2.b = V;
                if (this.s0) {
                    return;
                }
                dye dyeVar3 = fyeVar.i;
                dyeVar3.d = 260.0f;
                dyeVar3.e = 0.9f;
                float f8 = dyeVar3.a;
                dyeVar3.b = c((z ? this.N0 : 0.0f) - f8) + f8;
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
        dye dyeVar4 = fyeVar.e;
        if (z2) {
        }
        dyeVar4.b = f + f3;
        fyeVar.f.b = !z2 ? h() - an.M(46.0f) : f2 + this.E0;
        RectF b02 = b0(fyeVar);
        if (b02 != null) {
        }
        dye dyeVar22 = fyeVar.g;
        if (z2) {
        }
        dyeVar22.b = V;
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
                fArr[i5 + 1] = wr1.g(f22, f7, f21 * f8, f26, f2) - (f24 * 0.15f);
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
        nwe nweVar;
        Paint paint;
        RectF rectF6;
        gye gyeVar;
        Canvas canvas2;
        int i2;
        int i3;
        float f6;
        gye gyeVar2 = this;
        Canvas canvas3 = canvas;
        if (gyeVar2.c1 > 0.0f) {
            Paint paint2 = gyeVar2.y;
            paint2.setShader(null);
            paint2.setColorFilter(null);
            ArrayList arrayList = gyeVar2.W;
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
                cye cyeVar = (cye) obj;
                float f7 = cyeVar.h / cyeVar.f;
                if (f7 < 0.1f) {
                    f6 = f7 / 0.1f;
                } else {
                    float f8 = 1.0f - ((f7 - 0.1f) / 0.9f);
                    f6 = f8 * f8;
                }
                float A = uwb.A(f6, 0.4f, 0.6f, cyeVar.e);
                paint2.setColor(-1);
                paint2.setAlpha((int) (Utilities.l(f6) * 130.0f));
                canvas3.save();
                canvas3.translate(cyeVar.a, cyeVar.b);
                canvas3.rotate(cyeVar.g);
                gyeVar2.a0.rewind();
                float f9 = -A;
                float f10 = f9 * 2.0f;
                gyeVar2.a0.moveTo(0.0f, f10);
                float f11 = A * 0.35f;
                float f12 = f9 * 0.35f;
                gyeVar2.a0.lineTo(f11, f12);
                float f13 = A * 2.0f;
                gyeVar2.a0.lineTo(f13, 0.0f);
                gyeVar2.a0.lineTo(f11, f11);
                gyeVar2.a0.lineTo(0.0f, f13);
                gyeVar2.a0.lineTo(f12, f11);
                gyeVar2.a0.lineTo(f10, 0.0f);
                gyeVar2.a0.lineTo(f12, f12);
                gyeVar2.a0.close();
                canvas3.drawPath(gyeVar2.a0, paint2);
                canvas3.restore();
            }
            paint2.setAlpha(q28.d4);
            ArrayList arrayList2 = gyeVar2.n;
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                bye byeVar = (bye) obj2;
                float l = f2 - Utilities.l(byeVar.c / 0.42f);
                float f14 = wr1.f(l, l, l, f2);
                Paint paint3 = gyeVar2.J;
                paint3.setColor(i);
                paint3.setAlpha((int) (l * 90.0f));
                paint3.setStrokeWidth(an.M(2.4f) * l);
                canvas3.drawCircle(byeVar.a, byeVar.b, uwb.A(f14, 0.43f, 0.42f, gyeVar2.V()), paint3);
                f = f;
                i = -1;
                f2 = 1.0f;
            }
            float f15 = f;
            float l2 = Utilities.l(gyeVar2.u1.a);
            if (l2 >= 0.01f && gyeVar2.D()) {
                Paint paint4 = gyeVar2.w1;
                paint4.setAlpha((int) (22.0f * l2));
                canvas3.drawPath(gyeVar2.y1, paint4);
                float M = an.M(6.0f);
                float M2 = an.M(4.5f);
                float f16 = M + M2;
                DashPathEffect dashPathEffect = new DashPathEffect(new float[]{M, M2}, f16 - ((gyeVar2.r1 * an.M(18.0f)) % f16));
                Paint paint5 = gyeVar2.v1;
                paint5.setPathEffect(dashPathEffect);
                paint5.setStrokeWidth(an.M(3.2f));
                paint5.setColor(Color.argb((int) (40.0f * l2), 0, 18, 48));
                canvas3.drawPath(gyeVar2.y1, paint5);
                paint5.setStrokeWidth(an.M(1.8f));
                paint5.setColor(Color.argb((int) (l2 * 180.0f), q28.d4, q28.d4, q28.d4));
                canvas3.drawPath(gyeVar2.y1, paint5);
            }
            float A2 = w50.A(gyeVar2.e0, 0.6f, gyeVar2.f0, 10.0f);
            float f17 = gyeVar2.c1 * 1.5f;
            Matrix matrix = gyeVar2.d0;
            matrix.setScale(f17, 1.0f);
            matrix.postRotate(-24.0f);
            float f18 = gyeVar2.c1;
            matrix.postTranslate(w50.y(A2, f18, 0.45f, (-f18) * 0.25f), 0.0f);
            gyeVar2.c0.setLocalMatrix(matrix);
            nwe nweVar2 = gyeVar2.c;
            ArrayList<RectF> stickerObstacles = nweVar2.getStickerObstacles();
            RectF rectF7 = stickerObstacles.get(0);
            RectF rectF8 = stickerObstacles.get(1);
            RectF rectF9 = stickerObstacles.get(2);
            RectF rectF10 = stickerObstacles.get(3);
            RectF rectF11 = stickerObstacles.get(4);
            RectF rectF12 = stickerObstacles.get(5);
            ArrayList H = gyeVar2.H();
            int size3 = H.size();
            int i6 = 0;
            float f19 = 0.0f;
            float f20 = 0.0f;
            float f21 = 0.0f;
            float f22 = 0.0f;
            while (i6 < size3) {
                int i7 = i6 + 1;
                fye fyeVar = (fye) H.get(i6);
                byte b = fyeVar.H;
                dye dyeVar = fyeVar.f;
                ArrayList arrayList3 = H;
                dye dyeVar2 = fyeVar.e;
                nwe nweVar3 = nweVar2;
                dye dyeVar3 = fyeVar.j;
                int i8 = size3;
                dye dyeVar4 = fyeVar.i;
                Paint paint6 = paint2;
                dye dyeVar5 = fyeVar.k;
                dye dyeVar6 = fyeVar.p;
                if (b == 2 || (b == 1 && (!fyeVar.O || dyeVar3.a <= 0.3f))) {
                    Bitmap a = fyeVar.a();
                    float f23 = fyeVar.l.a;
                    float l3 = Utilities.l(fyeVar.r.a);
                    rectF = rectF9;
                    rectF2 = rectF12;
                    float A3 = uwb.A(l3, 0.2f, 0.8f, (((1.0f - (fyeVar.q.a * 0.9f)) * 0.04f * f23) + 1.0f) * gyeVar2.V() * fyeVar.g.a * fyeVar.h.a);
                    if (a == null || A3 < 1.0f) {
                        rectF3 = rectF8;
                        rectF4 = rectF10;
                        rectF5 = rectF11;
                        nweVar = nweVar3;
                        paint = paint6;
                        rectF6 = rectF7;
                        canvas3 = canvas;
                        f22 = f22;
                        gyeVar2 = gyeVar2;
                        f20 = f20;
                        nweVar2 = nweVar;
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
                        float max = Math.max(dyeVar3.a, 0.7f * f23);
                        float M3 = (an.M(9.0f) * max) + an.M(1.5f);
                        RectF rectF13 = rectF8;
                        float sin = ((float) Math.sin(Math.toRadians(gyeVar2.f0))) * M3 * 2.2f;
                        float sin2 = ((float) Math.sin(Math.toRadians(gyeVar2.e0))) * M3 * 2.2f;
                        float f24 = dyeVar2.a + fyeVar.n.a + sin;
                        float M4 = ((dyeVar.a + fyeVar.o.a) + sin2) - (an.M(4.0f) * max);
                        float f25 = dyeVar2.a - (sin * 0.3f);
                        float f26 = (M3 * 0.22f) + (dyeVar.a - (sin2 * 0.3f));
                        float l4 = Utilities.l((f23 * 1.5f) + (3.0f * max) + dyeVar6.a + dyeVar5.a);
                        float min = Math.min(f24, f25) - A3;
                        float min2 = Math.min(M4, f26) - A3;
                        float max2 = Math.max(f24, f25) + A3;
                        float max3 = Math.max(M4, f26) + A3;
                        RectF rectF14 = gyeVar2.J1;
                        rectF14.set(min, min2, max2, max3);
                        boolean intersects = RectF.intersects(rectF14, rectF10);
                        float f27 = A3 * f15;
                        rectF4 = rectF10;
                        RectF rectF15 = gyeVar2.L;
                        rectF15.set(f24 - f27, M4 - f27, f24 + f27, M4 + f27);
                        f19 = Math.max(f19, Math.max(n(rectF15, rectF7), n(rectF15, rectF11)) * l3);
                        f20 = Math.max(f20, n(rectF15, rectF13) * l3);
                        f21 = Math.max(f21, n(rectF15, rectF2) * l3);
                        f22 = Math.max(f22, n(rectF15, rectF) * l3);
                        int saveLayer = intersects ? canvas.saveLayer(rectF14, null) : -1;
                        canvas.save();
                        canvas.rotate(dyeVar4.a, f25, f26);
                        rectF3 = rectF13;
                        float f28 = dyeVar6.a;
                        rectF2 = rectF2;
                        rectF5 = rectF11;
                        int i9 = saveLayer;
                        u(canvas, fyeVar, f25, f26, uwb.A(f28, 0.07f, (0.08f * max) + 0.97f, A3), Math.max(max, dyeVar5.a * 0.5f), dyeVar6.a, l4 * l3);
                        canvas.restore();
                        float f29 = f24 - A3;
                        float f30 = M4 - A3;
                        float f31 = f24 + A3;
                        float f32 = M4 + A3;
                        int saveLayer2 = canvas.saveLayer(f29, f30, f31, f32, null);
                        paint6.setAlpha((int) (l3 * 255.0f));
                        float f33 = dyeVar5.a;
                        if (f33 > 0.004f) {
                            paint = paint6;
                            nweVar = nweVar3;
                            rectF6 = rectF7;
                            r(canvas, a, f24, M4, A3, f33, 1.0f, dyeVar4.a, fyeVar.U, fyeVar.V);
                            gyeVar = this;
                            canvas2 = canvas;
                            i2 = saveLayer2;
                            i3 = i9;
                        } else {
                            gyeVar = this;
                            canvas2 = canvas;
                            paint = paint6;
                            i2 = saveLayer2;
                            i3 = i9;
                            nweVar = nweVar3;
                            rectF6 = rectF7;
                            canvas2.save();
                            canvas2.rotate(dyeVar4.a, f24, M4);
                            float f34 = A3 / 2.0f;
                            rectF15.set(f24 - f34, M4 - f34, f24 + f34, f34 + M4);
                            canvas2.drawBitmap(a, (Rect) null, rectF15, paint);
                            canvas2.restore();
                        }
                        paint.setAlpha(q28.d4);
                        canvas2.drawRect(f29, f30, f31, f32, gyeVar.b0);
                        canvas2.restoreToCount(i2);
                        if (intersects) {
                            if (intersects) {
                                nweVar.h(gyeVar.c1, gyeVar.d1, gyeVar.M);
                                canvas2.drawPath(gyeVar.M, gyeVar.K1);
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
                    nweVar = nweVar3;
                    paint = paint6;
                    gyeVar = gyeVar2;
                    canvas2 = canvas;
                }
                canvas3 = canvas2;
                gyeVar2 = gyeVar;
                nweVar2 = nweVar;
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
            gye gyeVar3 = gyeVar2;
            Canvas canvas4 = canvas3;
            nwe nweVar4 = nweVar2;
            float f35 = f20;
            float f36 = f22;
            fye fyeVar2 = gyeVar3.l0;
            if (fyeVar2 == null || fyeVar2.H != 2) {
                f3 = f36;
                f4 = f35;
                f5 = f21;
            } else {
                float f37 = fyeVar2.e.a + fyeVar2.n.a;
                float f38 = fyeVar2.f.a + fyeVar2.o.a;
                float Q = (gyeVar3.Q(fyeVar2) * 0.5f) + an.M(9.0f);
                Paint paint7 = gyeVar3.n0;
                paint7.setColor(-1);
                Paint.Style style = Paint.Style.STROKE;
                paint7.setStyle(style);
                paint7.setStrokeCap(Paint.Cap.ROUND);
                paint7.setStrokeWidth(an.M(2.0f));
                if (paint7.getPathEffect() == null) {
                    paint7.setPathEffect(new DashPathEffect(new float[]{an.M(10.0f), an.M(10.0f)}, 0.5f));
                }
                paint7.setShadowLayer(an.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint8 = gyeVar3.p0;
                f3 = f36;
                paint8.setColor(-1);
                paint8.setStyle(style);
                paint8.setStrokeWidth(an.M(2.66f));
                paint8.setShadowLayer(an.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint9 = gyeVar3.o0;
                paint9.setColor(-15033089);
                canvas4.save();
                canvas4.rotate(fyeVar2.i.a, f37, f38);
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
                    canvas.drawCircle(f43, f38, an.M(5.66f), paint8);
                    canvas.drawCircle(f43, f38, an.M(4.66f), paint9);
                }
                canvas.restore();
            }
            kwe kweVar = nweVar4.R;
            float round = Math.round(f3 * 20.0f) / 20.0f;
            if (round != nweVar4.N) {
                nweVar4.N = round;
                nweVar4.L.invalidate();
            }
            float f44 = Math.max(f5, f19) > 0.0f ? 1.0f : 0.0f;
            if (f44 != nweVar4.h) {
                nweVar4.h = f44;
                kweVar.invalidate();
            }
            float round2 = Math.round(f19 * 20.0f) / 20.0f;
            float round3 = Math.round(f4 * 20.0f) / 20.0f;
            if (round2 != nweVar4.i0) {
                nweVar4.i0 = round2;
                kweVar.invalidate();
                nweVar4.S.invalidate();
            }
            if (round3 != nweVar4.j0) {
                nweVar4.j0 = round3;
                nweVar4.K.invalidate();
            }
        }
    }

    public final void t(Canvas canvas, fye fyeVar, float f, float f2, boolean z) {
        float f3;
        ImageReceiver imageReceiver = fyeVar.d;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = fyeVar.t;
        Bitmap m = imageReceiver.m();
        if (m == null || stargiftattributebackdrop == null) {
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
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(stargiftattributebackdrop.pattern_color | (-16777216), PorterDuff.Mode.SRC_IN);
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
                float B = f * f11 * uwb.B(l, 2.0f, 3.0f, l * l);
                if (i6 >= 0) {
                    float l2 = Utilities.l((f2 - Utilities.t(f9, f10, this.Z0 * this.c1, this.a1 * this.d1)) / an.M(120.0f));
                    if (z) {
                        f12 = uwb.B(l2, 0.8f, 1.0f, f12);
                        B *= 1.0f - Utilities.l(l2 * 1.6f);
                    } else {
                        f3 = f9;
                        f12 *= (((((float) Math.sin(l2 * 3.141592653589793d)) * 0.28f) + l2) * 0.8f) + 0.2f;
                        B *= Utilities.l(l2 * 1.6f);
                        paint.setAlpha((int) (B * 255.0f));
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
                paint.setAlpha((int) (B * 255.0f));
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
        paint.setAlpha(q28.d4);
        canvas.restore();
    }

    public final void u(Canvas canvas, fye fyeVar, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f6 <= 0.01f || fyeVar.w == null) {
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
        paint.setAlpha((int) (Utilities.l(fyeVar.m.a) * Utilities.l((f5 * 0.12f) + (f4 * (-0.049999997f)) + 0.16f) * 255.0f * f6));
        canvas.drawBitmap(fyeVar.w, (Rect) null, rectF, paint);
        paint.setColor(-1);
        paint.setAlpha(alpha);
    }

    public final fye w(TL_wallet.nftItem nftitem) {
        String str = nftitem.address;
        LinkedHashMap linkedHashMap = this.f;
        fye fyeVar = (fye) linkedHashMap.get(str);
        if (fyeVar == null) {
            fyeVar = new fye(this, nftitem);
            linkedHashMap.put(nftitem.address, fyeVar);
        }
        fyeVar.b = nftitem;
        return fyeVar;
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
            bwe bweVar = (bwe) this.d.c;
            float f3 = bweVar.U0;
            jue jueVar = bweVar.W0;
            if (f3 > 0.0f) {
                an.r(jueVar);
                an.i3(jueVar, 1650L);
            }
        }
        fye fyeVar = this.k0;
        if (fyeVar != null) {
            dye dyeVar = fyeVar.g;
            dye dyeVar2 = fyeVar.i;
            dye dyeVar3 = fyeVar.f;
            dye dyeVar4 = fyeVar.e;
            txe j = j(fyeVar);
            if (j != null) {
                j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
            }
            if (this.q0) {
                Matrix matrix = this.s;
                if (z) {
                    if (this.O0 == 2) {
                        float[] fArr = {dyeVar4.a, dyeVar3.a};
                        matrix.mapPoints(fArr);
                        dye dyeVar5 = fyeVar.h;
                        float f4 = this.M0;
                        dyeVar5.b = f4;
                        dyeVar2.b = this.N0;
                        J(fyeVar, fArr, new float[]{this.K0, this.L0, f4}, false);
                    } else {
                        F(fyeVar);
                    }
                } else if (this.x0) {
                    fyeVar.H = (byte) 5;
                    long j2 = this.R0 + 1;
                    this.R0 = j2;
                    fyeVar.I = j2;
                    fyeVar.J = 0L;
                    this.j0 = true;
                    dye dyeVar6 = this.g0;
                    dyeVar6.a(Math.max(30.0f, dyeVar6.a));
                    dyeVar4.d = 500.0f;
                    dyeVar4.e = 0.9f;
                    float M = an.M(15.0f);
                    Paint paint = this.K;
                    paint.setTextSize(M);
                    dyeVar4.b = ((getWidth() / 2.0f) - ((paint.measureText(oo6.M0(2131745885, null)) + an.M(72.0f)) / 2.0f)) + an.M(30.0f);
                    dyeVar3.d = 500.0f;
                    dyeVar3.e = 0.9f;
                    dyeVar3.b = h();
                    dyeVar.d = 240.0f;
                    dyeVar.e = 0.95f;
                    dyeVar.b = 0.0f;
                    fyeVar.j.b = 0.0f;
                    dyeVar2.b = 0.0f;
                    if (fyeVar.a.equals(this.T0)) {
                        l();
                    }
                    performHapticFeedback(16);
                } else {
                    float[] fArr2 = {dyeVar4.a, dyeVar3.a};
                    matrix.mapPoints(fArr2);
                    float f5 = fArr2[0];
                    if (f5 >= 0.0f && f5 <= this.c1) {
                        float f6 = fArr2[1];
                        if (f6 >= 0.0f && f6 <= this.d1) {
                            z2 = true;
                            if (this.s0) {
                                z3 = z2;
                                if (((float) Math.hypot(f, f2)) > an.M(700.0f) && (z3 || f2 < (-an.M(600.0f)))) {
                                    z4 = true;
                                    y = z3 ? y(fyeVar, fArr2[0], fArr2[1], false) : null;
                                    if (z4) {
                                        y = y(fyeVar, Math.max(0.0f, Math.min(this.c1, (f * 0.08f) + fArr2[0])), Math.max(0.0f, Math.min(this.d1, (f2 * 0.08f) + fArr2[1])), true);
                                    }
                                    if (y != null) {
                                        J(fyeVar, fArr2, y, false);
                                        fyeVar.P = z4;
                                        if (z4) {
                                            dyeVar4.d = 260.0f;
                                            dyeVar4.e = 0.8f;
                                            dyeVar3.d = 260.0f;
                                            dyeVar3.e = 0.8f;
                                        }
                                    } else {
                                        F(fyeVar);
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
                dye dyeVar7 = fyeVar.l;
                dyeVar7.d = 380.0f;
                dyeVar7.e = 0.62f;
                dyeVar7.b = 0.0f;
                dyeVar2.a = c(dyeVar2.a);
                dyeVar2.b = c(dyeVar2.b);
            } else if (!z) {
                if (this.y0) {
                    this.l0 = fyeVar;
                    dyeVar.c += 3.0f;
                    long j3 = this.R0 + 1;
                    this.R0 = j3;
                    fyeVar.I = j3;
                    fyeVar.S = true;
                    fyeVar.T = false;
                    gn gnVar = fyeVar.c;
                    gnVar.y0 = true;
                    gnVar.v0(false);
                    performHapticFeedback(3);
                } else {
                    ((bwe) this.a).W0(fyeVar.b);
                }
            }
        }
        VelocityTracker velocityTracker = this.S0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.S0 = null;
        }
        if (fyeVar != null && (this.q0 || this.r0 || this.m0)) {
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

    public final float[] y(fye fyeVar, float f, float f2, boolean z) {
        float f3;
        float f4;
        float f5;
        ArrayList arrayList;
        float nextFloat;
        if (!z) {
            fyeVar.N = false;
            return new float[]{f, f2, fyeVar.h.b};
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
        float M = an.M(32.0f) / V();
        float f8 = fyeVar.h.b;
        fyeVar.N = false;
        ArrayList arrayList2 = new ArrayList();
        for (fye fyeVar2 : this.f.values()) {
            if (fyeVar2 != fyeVar && fyeVar2.b()) {
                arrayList2.add(fyeVar2);
            }
        }
        boolean z2 = (Float.isNaN(f) || Float.isNaN(f2)) ? false : true;
        if (!z2 && fyeVar == this.o1 && this.q1 != null && arrayList2.isEmpty()) {
            return (float[]) this.q1.clone();
        }
        if (z2) {
            f3 = f;
            f4 = f2;
        } else {
            f3 = this.c1 * 0.6f;
            f4 = this.d1 * 0.68f;
        }
        Random random = new Random((System.nanoTime() / 400000000) + (arrayList2.size() * 31) + (fyeVar.a.hashCode() * 7919));
        float f9 = g09.f(random, 0.04f, 0.05f);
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
                        f19 = Math.min(f19, Utilities.t(f14, f12, Math.max(rectF2.left, Math.min(rectF2.right, f14)), Math.max(rectF2.top, Math.min(rectF2.bottom, f12))));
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
                        fye fyeVar3 = (fye) obj;
                        min3 = Math.min(min3, (Utilities.t(f14, f12, fyeVar3.e.b, fyeVar3.f.b) / (V() * 0.29f)) - fyeVar3.h.b);
                    }
                    float l = ((Utilities.l((min - ((V() * f13) * min3)) / an.M(14.0f)) * 0.1f) + 0.9f) * min3;
                    if (l < f17) {
                        arrayList = arrayList2;
                    } else {
                        if (arrayList2.isEmpty()) {
                            float f20 = this.c1 * 0.6f;
                            float z4 = jl4.z(f3, f20, 0.2f, f20);
                            float f21 = this.d1 * 0.68f;
                            nextFloat = (random.nextFloat() * an.M(5.0f)) + (V() * 1.1f * l) + (Utilities.t(f14, f12, z4, jl4.z(f4, f21, 0.2f, f21)) * (-0.45f));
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
                                fye fyeVar4 = (fye) obj2;
                                float f27 = l;
                                dye dyeVar = fyeVar4.e;
                                int i6 = size4;
                                dye dyeVar2 = fyeVar4.h;
                                ArrayList arrayList5 = arrayList2;
                                dye dyeVar3 = fyeVar4.f;
                                f25 = Math.min(f25, Utilities.t(f14, f12, dyeVar.b, dyeVar3.b) - ((dyeVar2.b + f27) * (V() * 0.4f)));
                                float f28 = dyeVar2.b;
                                float f29 = f28 * f28;
                                float f30 = fyeVar4.e.b;
                                f24 = (f30 * f29) + f24;
                                f22 = (dyeVar3.b * f29) + f22;
                                f23 += f29;
                                f26 = Math.max(0.0f, 1.0f - (Math.abs(dyeVar3.b - f12) / (V() * 0.12f))) + Math.max(0.0f, 1.0f - (Math.abs(f30 - f14) / (V() * 0.12f))) + f26;
                                l = f27;
                                i4 = i5;
                                size4 = i6;
                                arrayList2 = arrayList5;
                            }
                            f5 = l;
                            arrayList = arrayList2;
                            nextFloat = ((random.nextFloat() * an.M(10.0f)) + (((((Math.min(Math.min(min, f19), V()) * 0.2f) + ((V() * (f5 * 0.9f)) + ((f25 < 0.0f ? f25 * 2.5f : Math.min(f25, V() * 0.3f)) * 1.2f))) - (Utilities.t(f24 / f23, f22 / f23, nextFloat2, nextFloat3) * 0.35f)) - ((V() * f26) * 0.08f)) - (Utilities.t(f14, f12, this.c1 * f13, this.d1 * 0.55f) * 0.04f))) - (z3 ? Utilities.t(f14, f12, f3, f4) * 0.04f : 0.0f);
                        }
                        if (nextFloat > f11) {
                            f11 = nextFloat;
                            fArr = new float[]{f14, f12, f5};
                        }
                    }
                    f14 += an.M(5.0f);
                    f9 = f16;
                    M = f17;
                    f8 = f18;
                    stickerObstacles = arrayList4;
                    z2 = z3;
                    arrayList2 = arrayList;
                }
            }
            f12 += an.M(5.0f);
            f10 = f13;
            f9 = f9;
        }
        return fArr;
    }
}
