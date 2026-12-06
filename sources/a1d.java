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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class a1d extends View {
    public static final /* synthetic */ int J1 = 0;
    public float A0;
    public final od A1;
    public float B0;
    public final q0d B1;
    public float C0;
    public final q0d C1;
    public float D0;
    public long D1;
    public final Paint E;
    public float E0;
    public boolean E1;
    public final RectF F;
    public float F0;
    public final v0d F1;
    public final Paint G;
    public float G0;
    public final RectF G1;
    public final Paint H;
    public float H0;
    public final Paint H1;
    public final RectF I;
    public float I0;
    public final Rect I1;
    private final Path J;
    public float J0;
    public final float[] K;
    public float K0;
    public final int[] L;
    public byte L0;
    public final u0d M;
    public boolean M0;
    public final t0d N;
    public long N0;
    public final y0d O;
    public long O0;
    public final y0d P;
    public VelocityTracker P0;
    public final y0d Q;
    public String Q0;
    public final y0d R;
    public String R0;
    public final y0d S;
    public long S0;
    public final ArrayList T;
    public z0d T0;
    private final Path U;
    public z0d U0;
    public final Paint V;
    public float V0;
    public final LinearGradient W;
    public float W0;
    public float X0;
    public boolean Y0;
    public float Z0;
    public final e a;
    public final Matrix a0;
    public float a1;
    public final boolean b;
    public float b0;
    public boolean b1;
    public final jzc c;
    public float c0;
    public TL_wallet.card c1;
    public final bec d;
    public final y0d d0;
    public String d1;
    public final SharedPreferences e;
    public final Paint e0;
    public boolean e1;
    public final LinkedHashMap f;
    public final d99 f0;
    public boolean f1;
    public boolean g0;
    public int g1;
    public final ArrayList h;
    public z0d h0;
    public final q0d h1;
    public z0d i0;
    public boolean i1;
    public boolean j0;
    public boolean j1;
    public final Paint k0;
    public boolean k1;
    public final Paint l0;
    public z0d l1;
    public final Paint m0;
    public o0d m1;
    public final ArrayList n;
    public boolean n0;
    public float[] n1;
    public boolean o0;
    public float o1;
    public boolean p0;
    public final float[] p1;
    public boolean q0;
    public final y0d q1;
    public final Matrix r;
    public boolean r0;
    public final y0d r1;
    public final Matrix s;
    public boolean s0;
    public final Paint s1;
    public boolean t0;
    public final Paint t1;
    public boolean u0;
    public final Matrix u1;
    public boolean v0;
    private final Path v1;
    public final Matrix w;
    public int w0;
    public final RectF w1;
    public final Matrix x;
    public float x0;
    public uk5 x1;
    public final Paint y;
    public float y0;
    public uk5 y1;
    public float z0;
    public final pd z1;

    public a1d(e eVar, jzc jzcVar, bec becVar, TL_wallet.card cardVar) {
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
        this.E = new Paint(3);
        this.F = new RectF();
        Paint paint = new Paint(1);
        this.G = paint;
        Paint paint2 = new Paint(1);
        this.H = paint2;
        this.I = new RectF();
        this.J = new Path();
        this.K = new float[450];
        this.L = new int[yt7.B3];
        this.O = new y0d(0.0f, 260.0f, 0.78f);
        this.P = new y0d(0.0f, 420.0f, 0.72f);
        this.Q = new y0d(1.0f, 420.0f, 0.38f);
        this.R = new y0d(0.0f, 170.0f, 0.42f);
        this.S = new y0d(0.0f, 170.0f, 0.42f);
        this.T = new ArrayList();
        this.U = new Path();
        Paint paint3 = new Paint(1);
        this.V = paint3;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, 16777215, 352321535, 16777215, 16777215}, new float[]{0.0f, 0.36f, 0.5f, 0.64f, 1.0f}, Shader.TileMode.CLAMP);
        this.W = linearGradient;
        this.a0 = new Matrix();
        this.d0 = new y0d(0.0f, 120.0f, 1.0f);
        this.e0 = new Paint(1);
        this.k0 = new Paint(1);
        this.l0 = new Paint(1);
        this.m0 = new Paint(1);
        this.V0 = 1.0f;
        this.W0 = 0.5f;
        this.X0 = 0.5f;
        this.h1 = new q0d(this, (byte) 1);
        this.p1 = new float[3];
        this.q1 = new y0d(0.0f, 260.0f, 1.0f);
        this.r1 = new y0d(0.0f, 220.0f, 1.0f);
        Paint paint4 = new Paint(1);
        this.s1 = paint4;
        Paint paint5 = new Paint(1);
        this.t1 = paint5;
        this.u1 = new Matrix();
        this.v1 = new Path();
        this.w1 = new RectF();
        this.z1 = new pd(this, b);
        this.A1 = new od(this, (byte) 11);
        this.B1 = new q0d(this, (byte) 2);
        this.C1 = new q0d(this, b);
        this.F1 = new v0d(this);
        this.G1 = new RectF();
        Paint paint6 = new Paint(1);
        this.H1 = paint6;
        paint6.setColor(-16777216);
        paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.I1 = new Rect();
        this.a = eVar;
        boolean z = cardVar != null;
        this.b = z;
        d99 d99Var = new d99(R.raw.wallet_gift_trash, ul.M(42.0f), ul.M(42.0f), true, null);
        this.f0 = d99Var;
        d99Var.N(this);
        this.c = jzcVar;
        this.d = becVar;
        paint3.setShader(linearGradient);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        if (z) {
            sharedPreferences = null;
        } else {
            sharedPreferences = getContext().getSharedPreferences("wallet_card_stickers_" + eVar.getCurrentAccount() + "_" + c.D(eVar.getCurrentAccount()).y(), 0);
        }
        this.e = sharedPreferences;
        this.Q0 = z ? null : sharedPreferences.getString("style", null);
        this.i1 = (z || qh7.e1().getBoolean("walletcardstickerhint", false)) ? false : true;
        Paint.Style style = Paint.Style.STROKE;
        paint4.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint4.setStrokeCap(cap);
        paint4.setStrokeJoin(Paint.Join.ROUND);
        paint5.setColor(-1);
        setImportantForAccessibility(2);
        setTranslationZ(ul.M(24.0f));
        paint.setStyle(style);
        paint.setStrokeCap(cap);
        paint2.setTypeface(ul.o());
        t0d t0dVar = new t0d(this, getContext());
        this.N = t0dVar;
        u0d u0dVar = new u0d(this, getContext());
        this.M = u0dVar;
        t0dVar.setTag(dzc.o0);
        jzcVar.getFrontFace().addView(t0dVar, 0, n0f.c(-1.0f, -1));
        jzcVar.getFrontFace().addView(u0dVar, jzcVar.getStickerLayerIndex(), n0f.c(-1.0f, -1));
        if (z) {
            u0dVar.addOnLayoutChangeListener(new wl1(this, (byte) 12));
            d(cardVar);
            return;
        }
        int currentAccount = eVar.getCurrentAccount();
        qh7 s1 = qh7.s1(currentAccount);
        long e = uic.h(currentAccount).e();
        TLRPC.UserFull Y1 = s1.Y1(e);
        if (Y1 == null) {
            s1.f3(s1.X1(Long.valueOf(e)), 0, true, new ax9(this, (byte) 26));
            return;
        }
        this.D1 = SystemClock.elapsedRealtime();
        TL_wallet.card cardVar2 = Y1.wallet_card;
        d(cardVar2 == null ? new TL_wallet.card() : cardVar2);
    }

    public static boolean G(int i, String str) {
        if (!TextUtils.isEmpty(str)) {
            int lastIndexOf = str.lastIndexOf(45);
            Set set = qh7.s1(i).n4.A0.f;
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

    public static Path I(z0d z0dVar) {
        Bitmap bitmap;
        int i;
        int i2;
        boolean z;
        int i3;
        if (z0dVar == null || z0dVar.F != null || (bitmap = z0dVar.u) == null) {
            if (z0dVar == null) {
                return null;
            }
            return z0dVar.F;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, 128, 128, true);
        int[] iArr = new int[TLObject.FLAG_14];
        createScaledBitmap.getPixels(iArr, 0, 128, 0, 0, 128, 128);
        if (createScaledBitmap != z0dVar.u) {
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
        z0dVar.F = path;
        return path;
    }

    public static void K(uk5 uk5Var, float f, float f2) {
        o(uk5Var, 3);
        uk5Var.p(0.0f, f - uk5Var.getPaddingLeft());
        uk5Var.setTranslationY(f2 - uk5Var.getLayoutParams().height);
        uk5Var.invalidate();
    }

    public static double O(float f) {
        return Math.round(f * 100.0f) / 100.0d;
    }

    public static String U(TL_wallet.card cardVar) {
        StringBuilder sb = new StringBuilder();
        ArrayList<TL_wallet.cardSticker> arrayList = cardVar.stickers;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TL_wallet.cardSticker cardsticker = arrayList.get(i);
                i++;
                TL_wallet.cardSticker cardsticker2 = cardsticker;
                TL_wallet.nftItem nftitem = cardsticker2.nft;
                if (nftitem != null) {
                    sb.append(nftitem.address);
                    sb.append(':');
                    sb.append(z(cardsticker2.coordinates));
                    sb.append(';');
                }
            }
        }
        sb.append("bg:");
        TL_wallet.nftItem nftitem2 = cardVar.bg_nft_item;
        sb.append(nftitem2 == null ? null : nftitem2.address);
        return sb.toString();
    }

    public static boolean b(z0d z0dVar) {
        TL_wallet.nftItem nftitem;
        return (z0dVar == null || (nftitem = z0dVar.b) == null || nftitem.gift == null) ? false : true;
    }

    public static float c(float f) {
        float f2 = f % 360.0f;
        if (f2 > 180.0f) {
            f2 -= 360.0f;
        }
        return f2 < -180.0f ? f2 + 360.0f : f2;
    }

    public static void g0(int i, TL_wallet.card cardVar) {
        TLRPC.UserFull Y1 = qh7.s1(i).Y1(uic.h(i).e());
        if (Y1 == null) {
            return;
        }
        Y1.wallet_card = cardVar;
        gk7.a0(i).m2(Y1, false);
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
    public static void o(uk5 uk5Var, int i) {
        if ((uk5Var.getTag() instanceof Integer) && ((Integer) uk5Var.getTag()).intValue() == i) {
            return;
        }
        uk5Var.setTag(Integer.valueOf(i));
        uk5Var.a = i;
        uk5Var.p(1.0f, 0.0f);
    }

    public static float v(float f, float f2, float f3) {
        float l = Utilities.l((f - f2) / (f3 - f2));
        return pvb.B(l, 2.0f, 3.0f, l * l);
    }

    public static String z(TL_stories.MediaAreaCoordinates mediaAreaCoordinates) {
        return mediaAreaCoordinates == null ? "" : String.format(Locale.US, "%.2f,%.2f,%.2f,%.2f", Double.valueOf(mediaAreaCoordinates.x), Double.valueOf(mediaAreaCoordinates.y), Double.valueOf(mediaAreaCoordinates.w), Double.valueOf(mediaAreaCoordinates.rotation % 360.0d));
    }

    public final boolean A(o0d o0dVar) {
        if (!o0dVar.isShown()) {
            return false;
        }
        Rect rect = this.I1;
        return o0dVar.getGlobalVisibleRect(rect) && rect.width() >= o0dVar.getWidth() - 1 && rect.height() >= o0dVar.getHeight() - 1;
    }

    public final boolean B() {
        jzc jzcVar = this.c;
        this.Z0 = jzcVar.getFrontFace().getWidth();
        float height = jzcVar.getFrontFace().getHeight();
        this.a1 = height;
        if (this.Z0 <= 0.0f || height <= 0.0f) {
            return false;
        }
        Matrix matrix = this.r;
        return jzcVar.g(this, matrix) && matrix.invert(this.s);
    }

    public final uk5 C(int i, boolean z) {
        uk5 uk5Var = new uk5(getContext(), 3);
        uk5Var.q(true);
        uk5Var.n(11.0f, 6.0f, z ? 15.0f : 11.0f, 7.0f);
        uk5Var.j(z);
        uk5Var.L = Layout.Alignment.ALIGN_NORMAL;
        uk5Var.r(12.0f);
        uk5Var.d = -1L;
        String M0 = fg6.M0(i, null);
        uk5Var.h = uk5.a(M0, uk5Var.getTextPaint());
        uk5Var.u(M0);
        uk5Var.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        uk5Var.setTranslationZ(getTranslationZ() + 1.0f);
        ((ViewGroup) getParent()).addView(uk5Var, n0f.e(-1, yt7.f2, 48));
        return uk5Var;
    }

    public final boolean D() {
        Path I = this.n1 == null ? null : I(this.l1);
        if (I == null) {
            return false;
        }
        float V = V() * this.n1[2];
        Matrix matrix = this.u1;
        matrix.setScale(V, V);
        float[] fArr = this.n1;
        matrix.postTranslate(fArr[0], fArr[1]);
        I.transform(matrix, this.v1);
        return true;
    }

    public final float[] E(float f) {
        float v = (v(f, 0.45f, 0.82f) - v(f, 1.3f, 1.72f)) * 0.9f;
        float[] fArr = this.p1;
        fArr[0] = v;
        fArr[1] = (((float) Math.sin(Utilities.l((f - 0.92f) / 0.26f) * 3.141592653589793d)) * 0.035f) + (v(f, 0.6f, 0.92f) - v(f, 1.18f, 1.46f));
        fArr[2] = v(f, 1.58f, 1.7f) - v(f, 1.7f, 1.92f);
        return fArr;
    }

    public final void F(z0d z0dVar) {
        float f;
        z0dVar.J = 0L;
        y0d y0dVar = z0dVar.h;
        y0d y0dVar2 = z0dVar.f;
        y0d y0dVar3 = z0dVar.e;
        if (z0dVar.a.equals(this.Q0)) {
            l();
        }
        if (z0dVar.b()) {
            float[] M = M(y0dVar3.a, y0dVar2.a);
            y0dVar3.a(M[0]);
            y0dVar2.a(M[1]);
        }
        z0dVar.H = (byte) 4;
        z0dVar.W = 0.0f;
        z0dVar.X = y0dVar3.a;
        z0dVar.Y = y0dVar2.a;
        z0dVar.Z = z0dVar.g.a * y0dVar.a;
        z0dVar.a0 = z0dVar.i.a;
        z0dVar.b0 = this.x0 > ((float) ul.M(650.0f)) ? 0.32f : 0.44f;
        this.x0 = 0.0f;
        o0d j = j(z0dVar);
        if (j != null) {
            j.animate().cancel();
            j.o();
            f = j.getScaleX();
        } else {
            f = 1.0f;
        }
        z0dVar.c0 = f;
        RectF b0 = b0(z0dVar);
        if (b0 != null) {
            float centerX = b0.centerX() - z0dVar.X;
            float centerY = b0.centerY() - z0dVar.Y;
            float hypot = (float) Math.hypot(centerX, centerY);
            z0dVar.U = hypot > ((float) ul.M(6.0f)) ? centerX / hypot : 0.0f;
            z0dVar.V = hypot > ((float) ul.M(6.0f)) ? centerY / hypot : 1.0f;
        }
        z0dVar.l.a(0.0f);
        y0dVar.a(1.0f);
        long j2 = this.O0 + 1;
        this.O0 = j2;
        z0dVar.I = j2;
        P();
        h0();
    }

    public final ArrayList H() {
        ArrayList arrayList = new ArrayList(this.f.values());
        List.-EL.sort(arrayList, Comparator$-CC.comparingLong(new th((byte) 5)));
        return arrayList;
    }

    public final void J(z0d z0dVar, float[] fArr, float[] fArr2, boolean z) {
        float f;
        float f2;
        long j = z0dVar.J;
        y0d y0dVar = z0dVar.o;
        y0d y0dVar2 = z0dVar.n;
        if (j == 0) {
            long j2 = this.S0 + 1;
            this.S0 = j2;
            z0dVar.J = j2;
            ArrayList arrayList = new ArrayList();
            for (z0d z0dVar2 : this.f.values()) {
                if (z0dVar2 != z0dVar && z0dVar2.b()) {
                    arrayList.add(z0dVar2);
                }
            }
            if (arrayList.size() >= 10) {
                List.-EL.sort(arrayList, Comparator$-CC.comparingLong(new th((byte) 6)));
                for (int i = 0; i <= arrayList.size() - 10; i++) {
                    z0d z0dVar3 = (z0d) arrayList.get(i);
                    if (this.d.m()) {
                        F(z0dVar3);
                    } else {
                        W(z0dVar3);
                    }
                }
                k();
            }
        }
        z0dVar.H = (byte) 1;
        z0dVar.Q = false;
        z0dVar.M = false;
        z0dVar.L = false;
        z0dVar.P = z;
        z0dVar.O = z;
        long j3 = this.O0 + 1;
        this.O0 = j3;
        z0dVar.I = j3;
        y0dVar2.a(0.0f);
        y0dVar.a(0.0f);
        y0d y0dVar3 = z0dVar.e;
        float f3 = 500.0f;
        float f4 = 0.82f;
        if (z) {
            f2 = 0.82f;
            f = 150.0f;
        } else {
            f = 500.0f;
            f2 = 1.0f;
        }
        y0dVar3.d = f;
        y0dVar3.e = f2;
        y0dVar3.a(fArr[0]);
        y0dVar3.b = fArr2[0];
        y0d y0dVar4 = z0dVar.f;
        if (z) {
            f3 = 150.0f;
        } else {
            f4 = 1.0f;
        }
        y0dVar4.d = f3;
        y0dVar4.e = f4;
        y0dVar4.a(fArr[1]);
        float f5 = fArr2[1];
        y0dVar4.b = f5;
        z0dVar.h.b = fArr2[2];
        y0d y0dVar5 = z0dVar.g;
        y0dVar5.d = 300.0f;
        y0dVar5.e = 0.5f;
        y0dVar5.b = 1.0f;
        y0d y0dVar6 = z0dVar.j;
        y0dVar6.d = z ? 110.0f : 150.0f;
        y0dVar6.e = 0.9f;
        y0dVar6.b = 0.0f;
        z0dVar.m.b = 1.0f;
        z0dVar.l.b = 0.0f;
        float f6 = fArr2[0] - fArr[0];
        float f7 = f5 - fArr[1];
        float max = Math.max(1.0f, (float) Math.hypot(f6, f7));
        z0dVar.U = max > ((float) ul.M(6.0f)) ? f6 / max : 0.0f;
        z0dVar.V = max > ((float) ul.M(6.0f)) ? f7 / max : 1.0f;
        y0d y0dVar7 = z0dVar.k;
        y0dVar7.a(0.9f);
        y0dVar7.b = 0.0f;
        if (z) {
            float min = Math.min(ul.M(110.0f), 0.32f * max);
            float f8 = f6 >= 0.0f ? -1.0f : 1.0f;
            y0dVar2.a(0.0f);
            y0dVar2.c = ((-f7) / max) * min * f8 * 20.0f;
            y0dVar.a(0.0f);
            y0dVar.c = pvb.B(min, 0.5f, (f6 / max) * min * f8, 20.0f);
        }
        P();
        h0();
    }

    public final void L(z0d z0dVar, TL_stories.MediaAreaCoordinates mediaAreaCoordinates, boolean z) {
        z0dVar.h.a((float) (mediaAreaCoordinates.w / 23.100000381469727d));
        z0dVar.i.a(c((float) mediaAreaCoordinates.rotation));
        z0dVar.N = z;
        z0dVar.e.a((((float) mediaAreaCoordinates.x) / 100.0f) * this.Z0);
        z0dVar.f.a((((float) mediaAreaCoordinates.y) / 100.0f) * this.a1);
        z0dVar.g.a(1.0f);
        z0dVar.j.a(0.0f);
        z0dVar.k.a(0.0f);
        z0dVar.n.a(0.0f);
        z0dVar.o.a(0.0f);
        z0dVar.l.a(0.0f);
        z0dVar.H = (byte) 2;
        long j = this.O0 + 1;
        this.O0 = j;
        z0dVar.I = j;
        z0dVar.m.a(1.0f);
        if (z0dVar.J == 0) {
            long j2 = this.S0 + 1;
            this.S0 = j2;
            z0dVar.J = j2;
        }
        if (z0dVar.a.equals(this.Q0)) {
            this.U0 = z0dVar;
            this.T0 = z0dVar;
            this.V0 = 1.0f;
            e();
        }
    }

    public final float[] M(float f, float f2) {
        float[] fArr = {f, f2};
        this.r.mapPoints(fArr);
        return fArr;
    }

    public final void N(z0d z0dVar, float f, float f2) {
        y0d y0dVar = z0dVar.e;
        y0d y0dVar2 = z0dVar.h;
        float[] M = M(y0dVar.a, z0dVar.f.a);
        float t = Utilities.t(f, f2, M[0], M[1]);
        if (Float.isNaN(this.F0)) {
            this.F0 = t;
            this.G0 = y0dVar2.b;
        }
        if (Math.abs(t - this.F0) > ul.M(5.0f)) {
            y0d y0dVar3 = z0dVar.q;
            y0dVar3.d = 700.0f;
            y0dVar3.e = 1.0f;
            y0dVar3.b = 1.0f;
        }
        float M2 = ul.M(32.0f) / V();
        boolean z = this.j0;
        float f3 = this.G0;
        float f4 = this.F0;
        float max = z ? (f3 * t) / Math.max(1.0f, f4) : xg4.A(1.21f, M2, (t - f4) / ul.M(110.0f), f3);
        y0dVar2.d = 900.0f;
        y0dVar2.e = 1.0f;
        y0dVar2.b = Math.max(M2, Math.min(1.21f, max));
        if (t < ul.M(14.0f)) {
            this.C0 = Float.NaN;
            return;
        }
        float degrees = (float) Math.toDegrees(Math.atan2(f2 - M[1], f - M[0]));
        if (!Float.isNaN(this.C0)) {
            this.D0 = c(degrees - this.C0) + this.D0;
        }
        this.C0 = degrees;
        float f5 = this.E0 + this.D0;
        float round = Math.round(f5 / 90.0f) * 90;
        boolean z2 = Math.abs(f5 - round) < 5.0f;
        if (z2 && !this.M0) {
            performHapticFeedback(4);
        }
        this.M0 = z2;
        y0d y0dVar4 = z0dVar.i;
        y0dVar4.d = 900.0f;
        y0dVar4.e = 0.95f;
        if (z2) {
            f5 = round;
        }
        y0dVar4.b = f5;
    }

    public final void P() {
        if (this.b || this.Z0 <= 0.0f || this.a1 <= 0.0f) {
            return;
        }
        SharedPreferences.Editor edit = this.e.edit();
        for (z0d z0dVar : this.f.values()) {
            boolean b = z0dVar.b();
            String str = z0dVar.a;
            if (b) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("x", z0dVar.e.b / this.Z0);
                    jSONObject.put("y", z0dVar.f.b / this.a1);
                    jSONObject.put("r", z0dVar.i.b);
                    jSONObject.put("s", z0dVar.h.b);
                    jSONObject.put("q", z0dVar.N);
                    edit.putString(str, jSONObject.toString());
                } catch (Exception unused) {
                }
            } else {
                edit.remove(str);
            }
        }
        String str2 = this.Q0;
        if (str2 == null) {
            edit.remove("style");
        } else {
            edit.putString("style", str2);
        }
        edit.apply();
    }

    public final float Q(z0d z0dVar) {
        return (((1.0f - (z0dVar.q.a * 0.9f)) * z0dVar.l.a * 0.04f) + 1.0f) * V() * z0dVar.g.a * z0dVar.h.a;
    }

    public final void R() {
        if (this.e1 && this.g1 == 0) {
            if (!this.b1 && (this.q0 || !B())) {
                ul.f3(this.h1, 1000L);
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
                z0d z0dVar = (z0d) obj;
                boolean b2 = z0dVar.b();
                String str2 = z0dVar.a;
                if (b2) {
                    sb.append(str2);
                    sb.append(':');
                    sb.append(z(c0(z0dVar)));
                    sb.append(';');
                    if (str2.equals(this.Q0) && m(z0dVar)) {
                        str = str2;
                    }
                }
            }
            if (f10.k(sb, "bg:", str).equals(this.d1)) {
                this.e1 = false;
                return;
            }
            TL_wallet.setCardStickers setcardstickers = new TL_wallet.setCardStickers();
            ArrayList H2 = H();
            int size2 = H2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = H2.get(i2);
                i2++;
                z0d z0dVar2 = (z0d) obj2;
                boolean b3 = z0dVar2.b();
                String str3 = z0dVar2.a;
                if (b3) {
                    TL_wallet.inputWalletCardSticker inputwalletcardsticker = new TL_wallet.inputWalletCardSticker();
                    inputwalletcardsticker.nft_address = str3;
                    inputwalletcardsticker.coordinates = c0(z0dVar2);
                    setcardstickers.stickers.add(inputwalletcardsticker);
                    if (str3.equals(this.Q0) && m(z0dVar2)) {
                        setcardstickers.bg_nft_address = str3;
                    }
                }
            }
            this.e1 = false;
            int currentAccount = this.a.getCurrentAccount();
            TL_wallet.card cardVar = this.c1;
            TL_wallet.card cardVar2 = new TL_wallet.card();
            TL_wallet.card cardVar3 = this.c1;
            if (cardVar3 != null) {
                cardVar2.address = cardVar3.address;
                cardVar2.balance = cardVar3.balance;
            }
            ArrayList<TL_wallet.inputWalletCardSticker> arrayList = setcardstickers.stickers;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                TL_wallet.inputWalletCardSticker inputwalletcardsticker2 = arrayList.get(i3);
                i3++;
                TL_wallet.inputWalletCardSticker inputwalletcardsticker3 = inputwalletcardsticker2;
                z0d z0dVar3 = (z0d) this.f.get(inputwalletcardsticker3.nft_address);
                if (z0dVar3 != null && z0dVar3.b != null) {
                    TL_wallet.cardSticker cardsticker = new TL_wallet.cardSticker();
                    cardsticker.nft = z0dVar3.b;
                    cardsticker.coordinates = inputwalletcardsticker3.coordinates;
                    cardVar2.stickers.add(cardsticker);
                    if (inputwalletcardsticker3.nft_address.equals(setcardstickers.bg_nft_address)) {
                        cardVar2.bg_nft_item = z0dVar3.b;
                    }
                }
            }
            g0(currentAccount, cardVar2);
            this.g1 = ConnectionsManager.getInstance(currentAccount).sendRequestTyped(setcardstickers, new sc(b), new yo1((Object) this, currentAccount, (Object) cardVar, (byte) 5));
        }
    }

    public final TL_wallet.cardSticker S(String str) {
        ArrayList<TL_wallet.cardSticker> arrayList;
        TL_wallet.card cardVar = this.c1;
        if (cardVar != null && (arrayList = cardVar.stickers) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TL_wallet.cardSticker cardsticker = arrayList.get(i);
                i++;
                TL_wallet.cardSticker cardsticker2 = cardsticker;
                TL_wallet.nftItem nftitem = cardsticker2.nft;
                if (nftitem != null && str.equals(nftitem.address)) {
                    return cardsticker2;
                }
            }
        }
        return null;
    }

    public final void T(o0d o0dVar) {
        removeCallbacks(this.B1);
        final byte b = 1;
        this.t0 = true;
        final byte b2 = 0;
        this.q0 = false;
        getParent().requestDisallowInterceptTouchEvent(false);
        VelocityTracker velocityTracker = this.P0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.P0 = null;
        }
        o0dVar.animate().cancel();
        o0dVar.n(o0dVar.getScaleX() * o0dVar.A0);
        o0dVar.setScaleX(1.0f);
        o0dVar.setScaleY(1.0f);
        o0dVar.m(1.0f, 150L, null);
        final z0d w = w(o0dVar.y0);
        String str = w.a;
        if (!b(w) && !w.b()) {
            this.t0 = false;
            return;
        }
        sy5 L = sy5.L(this.a, o0dVar);
        L.s = (short) 51;
        if (m(w) || str.equals(this.Q0)) {
            L.b(R.drawable.msg_colors, fg6.M0(str.equals(this.Q0) ? 2131742695 : 2131742701, null), new Runnable(this) { // from class: s0d
                public final /* synthetic */ a1d b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    z0d z0dVar = w;
                    a1d a1dVar = this.b;
                    switch (b3) {
                        case 0:
                            a1dVar.e0(z0dVar);
                            break;
                        default:
                            a1dVar.d0(z0dVar.b);
                            break;
                    }
                }
            }, false);
        }
        L.b(R.drawable.msg_sticker, fg6.M0(w.b() ? 2131742694 : 2131742702, null), new Runnable(this) { // from class: s0d
            public final /* synthetic */ a1d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                z0d z0dVar = w;
                a1d a1dVar = this.b;
                switch (b3) {
                    case 0:
                        a1dVar.e0(z0dVar);
                        break;
                    default:
                        a1dVar.d0(z0dVar.b);
                        break;
                }
            }
        }, false);
        L.p = new q0d(this, b2);
        L.c0();
        performHapticFeedback(0);
    }

    public final float V() {
        return this.Z0 * 0.231f;
    }

    public final void W(z0d z0dVar) {
        if (z0dVar.a.equals(this.Q0)) {
            l();
        }
        z0dVar.N = false;
        g(z0dVar);
        o0d j = j(z0dVar);
        if (j != null) {
            j.setScaleX(0.93f);
            j.setScaleY(0.93f);
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.0f)).start();
        }
        performHapticFeedback(3);
        P();
        h0();
    }

    public final void X(z0d z0dVar, float f, float f2) {
        float[] fArr;
        this.i0 = null;
        this.n0 = true;
        boolean z = this.L0 == 2;
        this.p0 = z;
        if (this.i1) {
            this.j1 = z0dVar == this.l1 && !z;
            this.k1 = false;
            this.i1 = false;
            qh7.e1().edit().putBoolean("walletcardstickerhint", true).apply();
        }
        boolean z2 = z0dVar.N;
        y0d y0dVar = z0dVar.m;
        y0d y0dVar2 = z0dVar.f;
        y0d y0dVar3 = z0dVar.e;
        if (z2) {
            z0dVar.N = false;
            y0d y0dVar4 = z0dVar.h;
            y0dVar4.d = 420.0f;
            y0dVar4.e = 0.8f;
            y0dVar4.b = 1.0f;
        }
        o0d j = j(z0dVar);
        if (j != null) {
            j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
        }
        this.u0 = false;
        if (this.p0) {
            fArr = M(y0dVar3.a, y0dVar2.a);
        } else {
            RectF b0 = b0(z0dVar);
            if (b0 == null) {
                return;
            }
            float[] fArr2 = {b0.centerX(), b0.centerY()};
            y0d y0dVar5 = z0dVar.g;
            y0dVar5.d = 500.0f;
            y0dVar5.e = 0.75f;
            y0dVar5.a((f(z0dVar) * b0.width()) / V());
            y0dVar.a(0.0f);
            ((wyc) this.d.c).V0(0L);
            fArr = fArr2;
        }
        y0dVar3.d = 1100.0f;
        y0dVar3.e = 0.9f;
        y0dVar3.a(fArr[0]);
        y0dVar2.d = 1100.0f;
        y0dVar2.e = 0.9f;
        y0dVar2.a(fArr[1]);
        z0dVar.H = (byte) 3;
        long j2 = this.O0 + 1;
        this.O0 = j2;
        z0dVar.I = j2;
        y0dVar.b = 1.0f;
        y0d y0dVar6 = z0dVar.j;
        y0dVar6.d = 320.0f;
        y0dVar6.e = 0.75f;
        y0dVar6.b = 1.0f;
        z0dVar.l.a(0.0f);
        this.A0 = fArr[0] - f;
        this.B0 = fArr[1] - f2;
        this.O.b = this.p0 ? 1.0f : 0.0f;
        performHapticFeedback(3);
    }

    public final void Y(z0d z0dVar, boolean z) {
        this.T0 = this.U0;
        this.U0 = z0dVar;
        this.V0 = 0.0f;
        this.Y0 = z;
        if (z0dVar != null) {
            this.W0 = z0dVar.e.b / this.Z0;
            this.X0 = z0dVar.f.b / this.a1;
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
        o0d o0dVar;
        o0d o0dVar2;
        bec becVar;
        boolean z;
        gf0 gf0Var;
        z0d z0dVar;
        RectF b0;
        o0d j;
        boolean z2 = this.b;
        if (z2) {
            return false;
        }
        if (this.i1) {
            z0d z0dVar2 = this.l1;
            if (z0dVar2 != null && z0dVar2.H == 0 && (j = j(z0dVar2)) != null && A(j) && b(this.l1)) {
                z0dVar = this.l1;
            } else {
                ArrayList arrayList = this.h;
                int size = arrayList.size();
                int i = 0;
                float f3 = 0.0f;
                float f4 = 0.0f;
                z0d z0dVar3 = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    o0d o0dVar3 = (o0d) obj;
                    z0d z0dVar4 = (z0d) this.f.get(o0dVar3.y0.address);
                    if (z0dVar4 != null && z0dVar4.H == 0 && b(z0dVar4) && o0dVar3.isAttachedToWindow() && A(o0dVar3) && (b0 = b0(z0dVar4)) != null) {
                        if (z0dVar3 != null) {
                            float f5 = b0.top;
                            if (f5 >= f3 - 1.0f) {
                                if (Math.abs(f5 - f3) <= 1.0f && b0.left < f4) {
                                }
                            }
                        }
                        float f6 = b0.top;
                        f4 = b0.left;
                        f3 = f6;
                        z0dVar3 = z0dVar4;
                    }
                }
                z0dVar = z0dVar3;
            }
            if (z0dVar != null && z0dVar != this.l1) {
                this.l1 = z0dVar;
                this.n1 = null;
                this.o1 = 0.0f;
            }
        }
        z0d z0dVar5 = this.l1;
        o0d j2 = z0dVar5 == null ? null : j(z0dVar5);
        boolean z3 = this.i1 && z0dVar5 != null && z0dVar5.H == 0 && b(z0dVar5) && j2 != null && A(j2) && !this.t0 && !this.q0;
        if (z0dVar5 != null && (z3 || this.j1)) {
            z0dVar5.a();
            if (this.n1 == null && z0dVar5.u != null) {
                this.n1 = y(z0dVar5, this.Z0 * 0.6f, this.a1 * 0.68f, true);
                z0dVar5.N = false;
            }
        }
        float f7 = z3 ? 1.0f : 0.0f;
        y0d y0dVar = this.q1;
        y0dVar.b = f7;
        float f8 = ((!z3 && !this.j1) || this.n1 == null || I(z0dVar5) == null) ? 0.0f : 1.0f;
        y0d y0dVar2 = this.r1;
        y0dVar2.b = f8;
        boolean b = y0dVar.b(f) | y0dVar2.b(f);
        float f9 = y0dVar.a;
        boolean z4 = f9 > 0.002f || y0dVar2.a > 0.002f;
        if (z4) {
            f2 = this.o1 + f;
            this.o1 = f2;
        } else {
            this.o1 = 0.0f;
            if (!this.i1 && !this.j1) {
                this.n1 = null;
            }
            f2 = 0.0f;
        }
        if (z0dVar5 != null && z0dVar5.H == 0 && z0dVar5.v != null && f9 > 0.002f) {
            float[] E = E(f2 % 2.0f);
            if (Utilities.l(y0dVar.a) * Math.max(E[0], Math.max(E[1], E[2])) >= 0.003f) {
                o0dVar = j2;
                o0dVar2 = this.m1;
                if (o0dVar2 != null && o0dVar2 != o0dVar) {
                    gf0Var = o0dVar2.E;
                    if (gf0Var.getAlpha() != 1.0f) {
                        gf0Var.setAlpha(1.0f);
                    }
                    o0dVar2.invalidate();
                }
                this.m1 = o0dVar;
                if (o0dVar != null) {
                    gf0 gf0Var2 = o0dVar.E;
                    if (gf0Var2.getAlpha() != 0.0f) {
                        gf0Var2.setAlpha(0.0f);
                    }
                    o0dVar.invalidate();
                }
                if (z3 || y0dVar.a <= 0.5f) {
                    j2 = null;
                }
                if (getParent() instanceof ViewGroup) {
                    RectF b02 = j2 != null ? b0(this.l1) : null;
                    if (b02 != null) {
                        uk5 uk5Var = this.x1;
                        if (uk5Var == null) {
                            uk5Var = C(2131742697, true);
                            this.x1 = uk5Var;
                        } else if (this.k1 && !(z = uk5Var.W)) {
                            this.k1 = false;
                            this.j1 = false;
                            this.i1 = false;
                            if (z) {
                                uk5Var.f(true);
                            }
                            if (!z2) {
                                qh7.e1().edit().putBoolean("walletcardstickerhint", true).apply();
                            }
                            h0();
                        }
                        K(uk5Var, b02.centerX(), b02.top + ul.M(4.0f));
                        uk5 uk5Var2 = this.x1;
                        if (!uk5Var2.W) {
                            uk5Var2.w();
                        }
                        this.k1 = true;
                    } else {
                        this.k1 = false;
                        uk5 uk5Var3 = this.x1;
                        if (uk5Var3 != null && uk5Var3.W) {
                            uk5Var3.f(true);
                        }
                    }
                    if (this.j1 && y0dVar2.a > 0.5f && (becVar = this.d) != null && becVar.m() && D()) {
                        if (this.y1 == null) {
                            this.y1 = C(2131742698, false);
                        }
                        Path path = this.v1;
                        RectF rectF = this.w1;
                        path.computeBounds(rectF, true);
                        float[] M = M(rectF.centerX(), rectF.top);
                        if ((M[1] - ul.M(2.0f)) - ul.M(56.0f) < a.getCurrentActionBarHeight() + ul.m) {
                            float[] M2 = M(rectF.centerX(), rectF.bottom);
                            uk5 uk5Var4 = this.y1;
                            float f10 = M2[0];
                            float M3 = M2[1] + ul.M(2.0f);
                            o(uk5Var4, 1);
                            uk5Var4.p(0.0f, f10 - uk5Var4.getPaddingLeft());
                            uk5Var4.setTranslationY(M3);
                            uk5Var4.invalidate();
                        } else {
                            K(this.y1, M[0], M[1] - ul.M(2.0f));
                        }
                        uk5 uk5Var5 = this.y1;
                        if (!uk5Var5.W) {
                            uk5Var5.w();
                        }
                    } else {
                        uk5 uk5Var6 = this.y1;
                        if (uk5Var6 != null && uk5Var6.W) {
                            uk5Var6.f(true);
                        }
                    }
                }
                return !b || z4;
            }
        }
        o0dVar = null;
        o0dVar2 = this.m1;
        if (o0dVar2 != null) {
            gf0Var = o0dVar2.E;
            if (gf0Var.getAlpha() != 1.0f) {
            }
            o0dVar2.invalidate();
        }
        this.m1 = o0dVar;
        if (o0dVar != null) {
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
        this.r0 = false;
        removeCallbacks(this.C1);
        removeCallbacks(this.B1);
        this.h0 = null;
        VelocityTracker velocityTracker = this.P0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.P0 = null;
        }
        h0();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0(w65 w65Var) {
        boolean z;
        Iterator it;
        boolean z2;
        TL_wallet.nftItem nftitem;
        ArrayList arrayList = w65Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) obj;
            if (nftitem2.gift != null) {
                w(nftitem2);
            }
        }
        boolean z3 = this.b;
        if (!z3 && this.E1) {
            long j = this.D1;
            if (w65Var.h && w65Var.g && !w65Var.i && w65Var.m == null && w65Var.l >= j) {
                z = true;
                if (z) {
                    this.E1 = false;
                }
                HashSet hashSet = new HashSet();
                if (z) {
                    ArrayList arrayList2 = w65Var.a;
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
                    z0d z0dVar = (z0d) it.next();
                    boolean z4 = (!z || hashSet.contains(z0dVar.a) || w65Var.c(z0dVar.a)) ? false : true;
                    byte b = z0dVar.H;
                    String str = z0dVar.a;
                    if (b != 3) {
                        if (!z4) {
                            ArrayList arrayList3 = w65Var.c;
                            int size3 = arrayList3.size();
                            int i3 = 0;
                            while (i3 < size3) {
                                Object obj3 = arrayList3.get(i3);
                                i3++;
                                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj3;
                                if (wallettransaction.failed || (nftitem = wallettransaction.nft) == null || !c.b(nftitem.address, str)) {
                                }
                            }
                        }
                        if (str.equals(this.Q0) || str.equals(this.R0)) {
                            this.R0 = null;
                            this.Q0 = null;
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

    public final RectF b0(z0d z0dVar) {
        o0d j = j(z0dVar);
        if (j != null && j.isShown()) {
            Matrix matrix = this.w;
            jzc.k(j, matrix);
            Matrix matrix2 = this.x;
            jzc.k(this, matrix2);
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

    public final TL_stories.TL_mediaAreaCoordinates c0(z0d z0dVar) {
        TL_stories.TL_mediaAreaCoordinates tL_mediaAreaCoordinates = new TL_stories.TL_mediaAreaCoordinates();
        float V = V() * z0dVar.h.b;
        tL_mediaAreaCoordinates.x = O((z0dVar.e.b / this.Z0) * 100.0f);
        tL_mediaAreaCoordinates.y = O((z0dVar.f.b / this.a1) * 100.0f);
        tL_mediaAreaCoordinates.w = O((V / this.Z0) * 100.0f);
        tL_mediaAreaCoordinates.h = O((V / this.a1) * 100.0f);
        float f = z0dVar.i.b % 360.0f;
        if (f < 0.0f) {
            f += 360.0f;
        }
        tL_mediaAreaCoordinates.rotation = O(f);
        return tL_mediaAreaCoordinates;
    }

    public final void d(TL_wallet.card cardVar) {
        byte b;
        this.c1 = cardVar;
        this.d1 = U(cardVar);
        if (this.e1 || this.g1 != 0 || this.q0) {
            return;
        }
        TL_wallet.nftItem nftitem = cardVar.bg_nft_item;
        z0d z0dVar = null;
        String str = nftitem == null ? null : nftitem.address;
        boolean equals = TextUtils.equals(str, this.Q0);
        if (!equals) {
            this.Q0 = str;
            this.R0 = null;
        }
        ArrayList<TL_wallet.cardSticker> arrayList = cardVar.stickers;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TL_wallet.cardSticker cardsticker = arrayList.get(i);
                i++;
                TL_wallet.nftItem nftitem2 = cardsticker.nft;
                if (nftitem2 != null && nftitem2.gift != null) {
                    w(nftitem2);
                }
            }
        }
        if (this.b) {
            TL_wallet.nftItem nftitem3 = cardVar.bg_nft_item;
            if (nftitem3 != null && nftitem3.gift != null) {
                z0dVar = w(nftitem3);
            }
            this.T0 = z0dVar;
            this.U0 = z0dVar;
            this.V0 = 1.0f;
            e();
            h0();
            return;
        }
        if (!B()) {
            h0();
            return;
        }
        this.f1 = true;
        ArrayList H = H();
        int size2 = H.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = H.get(i2);
            i2++;
            z0d z0dVar2 = (z0d) obj;
            if (z0dVar2.K && (b = z0dVar2.H) != 3 && b != 4 && b != 5) {
                TL_wallet.cardSticker S = S(z0dVar2.a);
                if (S != null) {
                    if (!z0dVar2.b() || !z(c0(z0dVar2)).equals(z(S.coordinates))) {
                        L(z0dVar2, S.coordinates, z0dVar2.N);
                    }
                } else if (z0dVar2.b()) {
                    F(z0dVar2);
                }
            }
        }
        ArrayList<TL_wallet.cardSticker> arrayList2 = cardVar.stickers;
        LinkedHashMap linkedHashMap = this.f;
        if (arrayList2 != null) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                TL_wallet.cardSticker cardsticker2 = arrayList2.get(i3);
                i3++;
                TL_wallet.nftItem nftitem4 = cardsticker2.nft;
                z0d z0dVar3 = nftitem4 == null ? null : (z0d) linkedHashMap.get(nftitem4.address);
                if (z0dVar3 != null && z0dVar3.H == 2) {
                    long j = this.O0 + 1;
                    this.O0 = j;
                    z0dVar3.I = j;
                }
            }
        }
        if (!equals) {
            String str2 = this.Q0;
            z0d z0dVar4 = str2 == null ? null : (z0d) linkedHashMap.get(str2);
            if (z0dVar4 == null || !z0dVar4.b()) {
                Y(null, true);
            } else {
                Y(z0dVar4, false);
            }
        }
        this.f1 = false;
        P();
        h0();
    }

    public final void d0(TL_wallet.nftItem nftitem) {
        if (B()) {
            z0d w = w(nftitem);
            if (w.b()) {
                if (this.d.m()) {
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
        z0d z0dVar = this.T0;
        float[] i = p0d.i(z0dVar == null ? null : z0dVar.t);
        z0d z0dVar2 = this.U0;
        float[] i2 = p0d.i(z0dVar2 == null ? null : z0dVar2.t);
        boolean z = this.Y0;
        float f = this.V0;
        float B = z ? pvb.B(f, 2.0f, 3.0f, f * f) : 1.0f - ((float) Math.pow(1.0f - f, 4.0d));
        float[] fArr = new float[18];
        System.arraycopy(new float[]{i[0], i[1], i[2], i2[0], i2[1], i2[2], this.W0, this.X0, B, this.Y0 ? 1.0f : 0.0f}, 0, fArr, 0, 10);
        z0d z0dVar3 = this.T0;
        p0d.m(fArr, 0, z0dVar3 == null ? null : z0dVar3.t);
        z0d z0dVar4 = this.U0;
        p0d.m(fArr, 1, z0dVar4 == null ? null : z0dVar4.t);
        this.c.setStickerStyle(fArr);
    }

    public final void e0(z0d z0dVar) {
        String str = z0dVar.a;
        if (str.equals(this.Q0)) {
            l();
            return;
        }
        if (m(z0dVar)) {
            this.Q0 = str;
            if (z0dVar.b()) {
                Y(z0dVar, false);
                k();
            } else {
                this.R0 = str;
                f0(z0dVar);
                if (z0dVar.H == 0) {
                    this.R0 = null;
                    this.Q0 = null;
                } else {
                    k();
                }
            }
            P();
        }
    }

    public final float f(z0d z0dVar) {
        o0d j = j(z0dVar);
        if (j == null) {
            return 0.77f;
        }
        gf0 gf0Var = j.E;
        if (j.getWidth() <= 0 || gf0Var.getWidth() <= 0) {
            return 0.77f;
        }
        return ((gf0Var.getWidth() / j.getWidth()) * 288.0f) / 268.0f;
    }

    public final void f0(z0d z0dVar) {
        ((wyc) this.d.c).V0(2600L);
        if (B()) {
            float[] y = y(z0dVar, Float.NaN, Float.NaN, true);
            RectF b0 = b0(z0dVar);
            byte b = 0;
            if (y == null || b0 == null) {
                o0d j = j(z0dVar);
                if (j != null) {
                    j.animate().rotation(3.0f).setDuration(90L).withEndAction(new r0d(j, b)).start();
                    return;
                }
                return;
            }
            z0dVar.g.a((f(z0dVar) * b0.width()) / V());
            z0dVar.m.a(0.0f);
            z0dVar.j.a(1.0f);
            float[] fArr = {b0.centerX(), b0.centerY()};
            this.s.mapPoints(fArr);
            J(z0dVar, fArr, y, true);
            performHapticFeedback(3);
        }
    }

    public final void g(z0d z0dVar) {
        z0dVar.H = (byte) 0;
        z0dVar.J = 0L;
        z0dVar.g.a(1.0f);
        z0dVar.h.a(1.0f);
        z0dVar.i.a(0.0f);
        z0dVar.m.a(0.0f);
        z0dVar.j.a(0.0f);
        z0dVar.k.a(0.0f);
        o0d j = j(z0dVar);
        if (j != null) {
            j.animate().cancel();
            j.setScaleX(1.0f);
            j.setScaleY(1.0f);
        }
    }

    public final float h() {
        return (getHeight() - ul.M(64.0f)) - ul.n;
    }

    public final void h0() {
        if (this.b1 || !isAttachedToWindow()) {
            return;
        }
        v0d v0dVar = this.F1;
        removeCallbacks(v0dVar);
        postOnAnimation(v0dVar);
    }

    public final void i(o0d o0dVar) {
        ArrayList arrayList = this.h;
        if (!arrayList.contains(o0dVar)) {
            arrayList.add(o0dVar);
        }
        z0d w = w(o0dVar.y0);
        o0dVar.k(w.R, false, w.H == 0 ? 0.0f : 1.0f);
        h0();
    }

    public final o0d j(z0d z0dVar) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            o0d o0dVar = (o0d) obj;
            if (o0dVar.isAttachedToWindow() && o0dVar.y0.address.equals(z0dVar.a)) {
                return o0dVar;
            }
        }
        return null;
    }

    public final void k() {
        if (this.b || this.f1) {
            return;
        }
        this.e1 = true;
        q0d q0dVar = this.h1;
        ul.r(q0dVar);
        ul.f3(q0dVar, 1500L);
    }

    public final void l() {
        this.R0 = null;
        this.Q0 = null;
        Y(null, true);
        P();
        k();
    }

    public final boolean m(z0d z0dVar) {
        return b(z0dVar) && G(this.a.getCurrentAccount(), z0dVar.b.gift.slug);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.z1);
        getViewTreeObserver().addOnPreDrawListener(this.A1);
        for (z0d z0dVar : this.f.values()) {
            z0dVar.c.I();
            z0dVar.d.I();
        }
        h0();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnScrollChangedListener(this.z1);
        getViewTreeObserver().removeOnPreDrawListener(this.A1);
        removeCallbacks(this.F1);
        removeCallbacks(this.B1);
        for (z0d z0dVar : this.f.values()) {
            z0dVar.c.K();
            z0dVar.d.K();
        }
        this.N0 = 0L;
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
        throw new UnsupportedOperationException("Method not decompiled: a1d.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        h0();
    }

    public final void p() {
        ul.D2(this.x1);
        ul.D2(this.y1);
        this.y1 = null;
        this.x1 = null;
        P();
        ul.r(this.h1);
        this.i0 = null;
        this.b1 = true;
        if (this.e1) {
            R();
        }
        this.f0.y(false);
        removeCallbacks(this.F1);
        removeCallbacks(this.B1);
        removeCallbacks(this.C1);
        VelocityTracker velocityTracker = this.P0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.P0 = null;
        }
        for (z0d z0dVar : this.f.values()) {
            z0dVar.c.K();
            z0dVar.d.K();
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
    public final void q(z0d z0dVar, float f, float f2) {
        boolean z;
        float f3;
        float V;
        float f4 = this.A0 * 0.9f;
        this.A0 = f4;
        float f5 = this.B0 * 0.9f;
        this.B0 = f5;
        boolean z2 = false;
        float[] fArr = {f4 + f, f5 + f2};
        this.s.mapPoints(fArr);
        float f6 = fArr[0];
        if (f6 >= 0.0f && f6 <= this.Z0) {
            float f7 = fArr[1];
            if (f7 >= 0.0f && f7 <= this.a1) {
                z = true;
                if (this.p0 && !z && Utilities.t(f, f2, getWidth() / 2.0f, h()) < ul.M(78.0f)) {
                    z2 = true;
                }
                if (z2 != this.u0) {
                    performHapticFeedback(4);
                }
                this.u0 = z2;
                this.O.b = (this.p0 || z) ? 0.0f : 1.0f;
                this.P.b = !z2 ? 1.0f : 0.0f;
                y0d y0dVar = z0dVar.e;
                if (z2) {
                    f3 = this.A0;
                } else {
                    float M = ul.M(15.0f);
                    Paint paint = this.H;
                    paint.setTextSize(M);
                    f = (getWidth() / 2.0f) - ((paint.measureText(fg6.M0(2131745996, null)) + ul.M(72.0f)) / 2.0f);
                    f3 = ul.M(30.0f);
                }
                y0dVar.b = f + f3;
                z0dVar.f.b = !z2 ? h() - ul.M(46.0f) : f2 + this.B0;
                RectF b0 = b0(z0dVar);
                float V2 = b0 != null ? V() : b0.width();
                y0d y0dVar2 = z0dVar.g;
                if (z2) {
                    V = 1.24f * (z ? 1.0f : (V2 * 0.77f) / V());
                } else {
                    V = ul.M(38.0f) / V();
                }
                y0dVar2.b = V;
                if (this.p0) {
                    return;
                }
                y0d y0dVar3 = z0dVar.i;
                y0dVar3.d = 260.0f;
                y0dVar3.e = 0.9f;
                float f8 = y0dVar3.a;
                y0dVar3.b = c((z ? this.K0 : 0.0f) - f8) + f8;
                return;
            }
        }
        z = false;
        if (this.p0) {
            z2 = true;
        }
        if (z2 != this.u0) {
        }
        this.u0 = z2;
        this.O.b = (this.p0 || z) ? 0.0f : 1.0f;
        this.P.b = !z2 ? 1.0f : 0.0f;
        y0d y0dVar4 = z0dVar.e;
        if (z2) {
        }
        y0dVar4.b = f + f3;
        z0dVar.f.b = !z2 ? h() - ul.M(46.0f) : f2 + this.B0;
        RectF b02 = b0(z0dVar);
        if (b02 != null) {
        }
        y0d y0dVar22 = z0dVar.g;
        if (z2) {
        }
        y0dVar22.b = V;
        if (this.p0) {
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
                canvas.drawBitmapMesh(bitmap, 14, 14, this.K, 0, this.L, 0, this.y);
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
                float[] fArr = this.K;
                fArr[i5] = (((f21 * f7) - (f22 * f8)) * f26) + f;
                fArr[i5 + 1] = iq1.i(f22, f7, f21 * f8, f26, f2) - (f24 * 0.15f);
                int i6 = (int) (255.0f * f25);
                this.L[i2] = Color.rgb(i6, i6, i6);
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
        jzc jzcVar;
        Paint paint;
        RectF rectF6;
        a1d a1dVar;
        Canvas canvas2;
        int i2;
        int i3;
        float f6;
        a1d a1dVar2 = this;
        Canvas canvas3 = canvas;
        if (a1dVar2.Z0 > 0.0f) {
            Paint paint2 = a1dVar2.y;
            paint2.setShader(null);
            paint2.setColorFilter(null);
            ArrayList arrayList = a1dVar2.T;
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
                x0d x0dVar = (x0d) obj;
                float f7 = x0dVar.h / x0dVar.f;
                if (f7 < 0.1f) {
                    f6 = f7 / 0.1f;
                } else {
                    float f8 = 1.0f - ((f7 - 0.1f) / 0.9f);
                    f6 = f8 * f8;
                }
                float z = pvb.z(f6, 0.4f, 0.6f, x0dVar.e);
                paint2.setColor(-1);
                paint2.setAlpha((int) (Utilities.l(f6) * 130.0f));
                canvas3.save();
                canvas3.translate(x0dVar.a, x0dVar.b);
                canvas3.rotate(x0dVar.g);
                a1dVar2.U.rewind();
                float f9 = -z;
                float f10 = f9 * 2.0f;
                a1dVar2.U.moveTo(0.0f, f10);
                float f11 = z * 0.35f;
                float f12 = f9 * 0.35f;
                a1dVar2.U.lineTo(f11, f12);
                float f13 = z * 2.0f;
                a1dVar2.U.lineTo(f13, 0.0f);
                a1dVar2.U.lineTo(f11, f11);
                a1dVar2.U.lineTo(0.0f, f13);
                a1dVar2.U.lineTo(f12, f11);
                a1dVar2.U.lineTo(f10, 0.0f);
                a1dVar2.U.lineTo(f12, f12);
                a1dVar2.U.close();
                canvas3.drawPath(a1dVar2.U, paint2);
                canvas3.restore();
            }
            paint2.setAlpha(yt7.d4);
            ArrayList arrayList2 = a1dVar2.n;
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                w0d w0dVar = (w0d) obj2;
                float l = f2 - Utilities.l(w0dVar.c / 0.42f);
                float h = iq1.h(l, l, l, f2);
                Paint paint3 = a1dVar2.G;
                paint3.setColor(i);
                paint3.setAlpha((int) (l * 90.0f));
                paint3.setStrokeWidth(ul.M(2.4f) * l);
                canvas3.drawCircle(w0dVar.a, w0dVar.b, pvb.z(h, 0.43f, 0.42f, a1dVar2.V()), paint3);
                f = f;
                i = -1;
                f2 = 1.0f;
            }
            float f14 = f;
            float l2 = Utilities.l(a1dVar2.r1.a);
            if (l2 >= 0.01f && a1dVar2.D()) {
                Paint paint4 = a1dVar2.t1;
                paint4.setAlpha((int) (22.0f * l2));
                canvas3.drawPath(a1dVar2.v1, paint4);
                float M = ul.M(6.0f);
                float M2 = ul.M(4.5f);
                float f15 = M + M2;
                DashPathEffect dashPathEffect = new DashPathEffect(new float[]{M, M2}, f15 - ((a1dVar2.o1 * ul.M(18.0f)) % f15));
                Paint paint5 = a1dVar2.s1;
                paint5.setPathEffect(dashPathEffect);
                paint5.setStrokeWidth(ul.M(3.2f));
                paint5.setColor(Color.argb((int) (40.0f * l2), 0, 18, 48));
                canvas3.drawPath(a1dVar2.v1, paint5);
                paint5.setStrokeWidth(ul.M(1.8f));
                paint5.setColor(Color.argb((int) (l2 * 180.0f), yt7.d4, yt7.d4, yt7.d4));
                canvas3.drawPath(a1dVar2.v1, paint5);
            }
            float z2 = f10.z(a1dVar2.b0, 0.6f, a1dVar2.c0, 10.0f);
            float f16 = a1dVar2.Z0 * 1.5f;
            Matrix matrix = a1dVar2.a0;
            matrix.setScale(f16, 1.0f);
            matrix.postRotate(-24.0f);
            float f17 = a1dVar2.Z0;
            matrix.postTranslate(f10.x(z2, f17, 0.45f, (-f17) * 0.25f), 0.0f);
            a1dVar2.W.setLocalMatrix(matrix);
            jzc jzcVar2 = a1dVar2.c;
            ArrayList<RectF> stickerObstacles = jzcVar2.getStickerObstacles();
            RectF rectF7 = stickerObstacles.get(0);
            RectF rectF8 = stickerObstacles.get(1);
            RectF rectF9 = stickerObstacles.get(2);
            RectF rectF10 = stickerObstacles.get(3);
            RectF rectF11 = stickerObstacles.get(4);
            RectF rectF12 = stickerObstacles.get(5);
            ArrayList H = a1dVar2.H();
            int size3 = H.size();
            int i6 = 0;
            float f18 = 0.0f;
            float f19 = 0.0f;
            float f20 = 0.0f;
            float f21 = 0.0f;
            while (i6 < size3) {
                int i7 = i6 + 1;
                z0d z0dVar = (z0d) H.get(i6);
                byte b = z0dVar.H;
                y0d y0dVar = z0dVar.f;
                ArrayList arrayList3 = H;
                y0d y0dVar2 = z0dVar.e;
                jzc jzcVar3 = jzcVar2;
                y0d y0dVar3 = z0dVar.j;
                int i8 = size3;
                y0d y0dVar4 = z0dVar.i;
                Paint paint6 = paint2;
                y0d y0dVar5 = z0dVar.k;
                y0d y0dVar6 = z0dVar.p;
                if (b == 2 || (b == 1 && (!z0dVar.O || y0dVar3.a <= 0.3f))) {
                    Bitmap a = z0dVar.a();
                    float f22 = z0dVar.l.a;
                    float l3 = Utilities.l(z0dVar.r.a);
                    rectF = rectF9;
                    rectF2 = rectF12;
                    float z3 = pvb.z(l3, 0.2f, 0.8f, (((1.0f - (z0dVar.q.a * 0.9f)) * 0.04f * f22) + 1.0f) * a1dVar2.V() * z0dVar.g.a * z0dVar.h.a);
                    if (a == null || z3 < 1.0f) {
                        rectF3 = rectF8;
                        rectF4 = rectF10;
                        rectF5 = rectF11;
                        jzcVar = jzcVar3;
                        paint = paint6;
                        rectF6 = rectF7;
                        canvas3 = canvas;
                        f21 = f21;
                        a1dVar2 = a1dVar2;
                        f19 = f19;
                        jzcVar2 = jzcVar;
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
                        float max = Math.max(y0dVar3.a, 0.7f * f22);
                        float M3 = (ul.M(9.0f) * max) + ul.M(1.5f);
                        RectF rectF13 = rectF8;
                        float sin = ((float) Math.sin(Math.toRadians(a1dVar2.c0))) * M3 * 2.2f;
                        float sin2 = ((float) Math.sin(Math.toRadians(a1dVar2.b0))) * M3 * 2.2f;
                        float f23 = y0dVar2.a + z0dVar.n.a + sin;
                        float M4 = ((y0dVar.a + z0dVar.o.a) + sin2) - (ul.M(4.0f) * max);
                        float f24 = y0dVar2.a - (sin * 0.3f);
                        float f25 = (M3 * 0.22f) + (y0dVar.a - (sin2 * 0.3f));
                        float l4 = Utilities.l((f22 * 1.5f) + (3.0f * max) + y0dVar6.a + y0dVar5.a);
                        float min = Math.min(f23, f24) - z3;
                        float min2 = Math.min(M4, f25) - z3;
                        float max2 = Math.max(f23, f24) + z3;
                        float max3 = Math.max(M4, f25) + z3;
                        RectF rectF14 = a1dVar2.G1;
                        rectF14.set(min, min2, max2, max3);
                        boolean intersects = RectF.intersects(rectF14, rectF10);
                        float f26 = z3 * f14;
                        rectF4 = rectF10;
                        RectF rectF15 = a1dVar2.I;
                        rectF15.set(f23 - f26, M4 - f26, f23 + f26, M4 + f26);
                        f18 = Math.max(f18, Math.max(n(rectF15, rectF7), n(rectF15, rectF11)) * l3);
                        f19 = Math.max(f19, n(rectF15, rectF13) * l3);
                        f20 = Math.max(f20, n(rectF15, rectF2) * l3);
                        f21 = Math.max(f21, n(rectF15, rectF) * l3);
                        int saveLayer = intersects ? canvas.saveLayer(rectF14, null) : -1;
                        canvas.save();
                        canvas.rotate(y0dVar4.a, f24, f25);
                        rectF3 = rectF13;
                        float f27 = y0dVar6.a;
                        rectF2 = rectF2;
                        rectF5 = rectF11;
                        int i9 = saveLayer;
                        u(canvas, z0dVar, f24, f25, pvb.z(f27, 0.07f, (0.08f * max) + 0.97f, z3), Math.max(max, y0dVar5.a * 0.5f), y0dVar6.a, l4 * l3);
                        canvas.restore();
                        float f28 = f23 - z3;
                        float f29 = M4 - z3;
                        float f30 = f23 + z3;
                        float f31 = M4 + z3;
                        int saveLayer2 = canvas.saveLayer(f28, f29, f30, f31, null);
                        paint6.setAlpha((int) (l3 * 255.0f));
                        float f32 = y0dVar5.a;
                        if (f32 > 0.004f) {
                            paint = paint6;
                            jzcVar = jzcVar3;
                            rectF6 = rectF7;
                            r(canvas, a, f23, M4, z3, f32, 1.0f, y0dVar4.a, z0dVar.U, z0dVar.V);
                            a1dVar = this;
                            canvas2 = canvas;
                            i2 = saveLayer2;
                            i3 = i9;
                        } else {
                            a1dVar = this;
                            canvas2 = canvas;
                            paint = paint6;
                            i2 = saveLayer2;
                            i3 = i9;
                            jzcVar = jzcVar3;
                            rectF6 = rectF7;
                            canvas2.save();
                            canvas2.rotate(y0dVar4.a, f23, M4);
                            float f33 = z3 / 2.0f;
                            rectF15.set(f23 - f33, M4 - f33, f23 + f33, f33 + M4);
                            canvas2.drawBitmap(a, (Rect) null, rectF15, paint);
                            canvas2.restore();
                        }
                        paint.setAlpha(yt7.d4);
                        canvas2.drawRect(f28, f29, f30, f31, a1dVar.V);
                        canvas2.restoreToCount(i2);
                        if (intersects) {
                            if (intersects) {
                                jzcVar.h(a1dVar.Z0, a1dVar.a1, a1dVar.J);
                                canvas2.drawPath(a1dVar.J, a1dVar.H1);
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
                    jzcVar = jzcVar3;
                    paint = paint6;
                    a1dVar = a1dVar2;
                    canvas2 = canvas;
                }
                canvas3 = canvas2;
                a1dVar2 = a1dVar;
                jzcVar2 = jzcVar;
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
            a1d a1dVar3 = a1dVar2;
            Canvas canvas4 = canvas3;
            jzc jzcVar4 = jzcVar2;
            float f34 = f19;
            float f35 = f21;
            z0d z0dVar2 = a1dVar3.i0;
            if (z0dVar2 == null || z0dVar2.H != 2) {
                f3 = f35;
                f4 = f34;
                f5 = f20;
            } else {
                float f36 = z0dVar2.e.a + z0dVar2.n.a;
                float f37 = z0dVar2.f.a + z0dVar2.o.a;
                float Q = (a1dVar3.Q(z0dVar2) * 0.5f) + ul.M(9.0f);
                Paint paint7 = a1dVar3.k0;
                paint7.setColor(-1);
                Paint.Style style = Paint.Style.STROKE;
                paint7.setStyle(style);
                paint7.setStrokeCap(Paint.Cap.ROUND);
                paint7.setStrokeWidth(ul.M(2.0f));
                if (paint7.getPathEffect() == null) {
                    paint7.setPathEffect(new DashPathEffect(new float[]{ul.M(10.0f), ul.M(10.0f)}, 0.5f));
                }
                paint7.setShadowLayer(ul.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint8 = a1dVar3.m0;
                f3 = f35;
                paint8.setColor(-1);
                paint8.setStyle(style);
                paint8.setStrokeWidth(ul.M(2.66f));
                paint8.setShadowLayer(ul.M(0.75f), 0.0f, 0.0f, 1342177280);
                Paint paint9 = a1dVar3.l0;
                paint9.setColor(-15033089);
                canvas4.save();
                canvas4.rotate(z0dVar2.i.a, f36, f37);
                float f38 = f36 - Q;
                float f39 = f37 - Q;
                float f40 = f36 + Q;
                float f41 = f37 + Q;
                f4 = f34;
                f5 = f20;
                canvas4.drawArc(f38, f39, f40, f41, 0.0f, 180.0f, false, paint7);
                canvas.drawArc(f38, f39, f40, f41, 180.0f, 180.0f, false, paint7);
                for (int i10 = -1; i10 <= 1; i10 += 2) {
                    float f42 = (i10 * Q) + f36;
                    canvas.drawCircle(f42, f37, ul.M(5.66f), paint8);
                    canvas.drawCircle(f42, f37, ul.M(4.66f), paint9);
                }
                canvas.restore();
            }
            gzc gzcVar = jzcVar4.O;
            float round = Math.round(f3 * 20.0f) / 20.0f;
            if (round != jzcVar4.K) {
                jzcVar4.K = round;
                jzcVar4.I.invalidate();
            }
            float f43 = Math.max(f5, f18) > 0.0f ? 1.0f : 0.0f;
            if (f43 != jzcVar4.h) {
                jzcVar4.h = f43;
                gzcVar.invalidate();
            }
            float round2 = Math.round(f18 * 20.0f) / 20.0f;
            float round3 = Math.round(f4 * 20.0f) / 20.0f;
            if (round2 != jzcVar4.e0) {
                jzcVar4.e0 = round2;
                gzcVar.invalidate();
                jzcVar4.P.invalidate();
            }
            if (round3 != jzcVar4.f0) {
                jzcVar4.f0 = round3;
                jzcVar4.H.invalidate();
            }
        }
    }

    public final void t(Canvas canvas, z0d z0dVar, float f, float f2, boolean z) {
        float f3;
        ImageReceiver imageReceiver = z0dVar.d;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = z0dVar.t;
        Bitmap n = imageReceiver.n();
        if (n == null || stargiftattributebackdrop == null) {
            return;
        }
        canvas.save();
        Path path = this.J;
        float f4 = this.Z0;
        float f5 = this.a1;
        path.rewind();
        float f6 = 0.15f;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(0.0f, 0.0f, f4, f5, (f4 * 0.15f) / 2.0f, (f5 * 0.15f) / 1.212122f, direction);
        canvas.clipPath(this.J);
        this.c.h(this.Z0, this.a1, this.J);
        canvas.clipPath(this.J, Region.Op.DIFFERENCE);
        int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i >= 0 && !z) {
            this.J.rewind();
            this.J.addCircle(this.W0 * this.Z0, this.X0 * this.a1, f2, direction);
            canvas.clipPath(this.J);
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(stargiftattributebackdrop.pattern_color | (-16777216), PorterDuff.Mode.SRC_IN);
        Paint paint = this.y;
        paint.setColorFilter(porterDuffColorFilter);
        float f7 = this.Z0 / 336.0f;
        float f8 = this.a1 / 205.0f;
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
                float B = f * f11 * pvb.B(l, 2.0f, 3.0f, l * l);
                if (i6 >= 0) {
                    float l2 = Utilities.l((f2 - Utilities.t(f9, f10, this.W0 * this.Z0, this.X0 * this.a1)) / ul.M(120.0f));
                    if (z) {
                        f12 = pvb.B(l2, 0.8f, 1.0f, f12);
                        B *= 1.0f - Utilities.l(l2 * 1.6f);
                    } else {
                        f3 = f9;
                        f12 *= (((((float) Math.sin(l2 * 3.141592653589793d)) * 0.28f) + l2) * 0.8f) + 0.2f;
                        B *= Utilities.l(l2 * 1.6f);
                        paint.setAlpha((int) (B * 255.0f));
                        float f13 = f12 / 2.0f;
                        RectF rectF = this.I;
                        rectF.set(f3 - f13, f10 - f13, f3 + f13, f10 + f13);
                        canvas.drawBitmap(n, (Rect) null, rectF, paint);
                        i5 += 37;
                        f6 = f11;
                        i = i6;
                    }
                }
                f3 = f9;
                paint.setAlpha((int) (B * 255.0f));
                float f132 = f12 / 2.0f;
                RectF rectF2 = this.I;
                rectF2.set(f3 - f132, f10 - f132, f3 + f132, f10 + f132);
                canvas.drawBitmap(n, (Rect) null, rectF2, paint);
                i5 += 37;
                f6 = f11;
                i = i6;
            }
            i4 += 33;
            i3++;
            i2 = 16;
        }
        paint.setColorFilter(null);
        paint.setAlpha(yt7.d4);
        canvas.restore();
    }

    public final void u(Canvas canvas, z0d z0dVar, float f, float f2, float f3, float f4, float f5, float f6) {
        if (f6 <= 0.01f || z0dVar.w == null) {
            return;
        }
        float f7 = (((0.05f * f4) + 1.0f) * ((f3 * 176.0f) / 128.0f)) / 2.0f;
        float f8 = f - f7;
        float f9 = f2 - f7;
        float f10 = f + f7;
        float f11 = f2 + f7;
        RectF rectF = this.I;
        rectF.set(f8, f9, f10, f11);
        Paint paint = this.y;
        int alpha = paint.getAlpha();
        paint.setColor(-16044452);
        paint.setAlpha((int) (Utilities.l(z0dVar.m.a) * Utilities.l((f5 * 0.12f) + (f4 * (-0.049999997f)) + 0.16f) * 255.0f * f6));
        canvas.drawBitmap(z0dVar.w, (Rect) null, rectF, paint);
        paint.setColor(-1);
        paint.setAlpha(alpha);
    }

    public final z0d w(TL_wallet.nftItem nftitem) {
        String str = nftitem.address;
        LinkedHashMap linkedHashMap = this.f;
        z0d z0dVar = (z0d) linkedHashMap.get(str);
        if (z0dVar == null) {
            z0dVar = new z0d(this, nftitem);
            linkedHashMap.put(nftitem.address, z0dVar);
        }
        z0dVar.b = nftitem;
        return z0dVar;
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
        removeCallbacks(this.B1);
        removeCallbacks(this.C1);
        this.x0 = f2;
        if (this.n0) {
            wyc wycVar = (wyc) this.d.c;
            float f3 = wycVar.R0;
            dxc dxcVar = wycVar.T0;
            if (f3 > 0.0f) {
                ul.r(dxcVar);
                ul.f3(dxcVar, 1650L);
            }
        }
        z0d z0dVar = this.h0;
        if (z0dVar != null) {
            y0d y0dVar = z0dVar.g;
            y0d y0dVar2 = z0dVar.i;
            y0d y0dVar3 = z0dVar.f;
            y0d y0dVar4 = z0dVar.e;
            o0d j = j(z0dVar);
            if (j != null) {
                j.animate().scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
            }
            if (this.n0) {
                Matrix matrix = this.s;
                if (z) {
                    if (this.L0 == 2) {
                        float[] fArr = {y0dVar4.a, y0dVar3.a};
                        matrix.mapPoints(fArr);
                        y0d y0dVar5 = z0dVar.h;
                        float f4 = this.J0;
                        y0dVar5.b = f4;
                        y0dVar2.b = this.K0;
                        J(z0dVar, fArr, new float[]{this.H0, this.I0, f4}, false);
                    } else {
                        F(z0dVar);
                    }
                } else if (this.u0) {
                    z0dVar.H = (byte) 5;
                    long j2 = this.O0 + 1;
                    this.O0 = j2;
                    z0dVar.I = j2;
                    z0dVar.J = 0L;
                    this.g0 = true;
                    y0d y0dVar6 = this.d0;
                    y0dVar6.a(Math.max(30.0f, y0dVar6.a));
                    y0dVar4.d = 500.0f;
                    y0dVar4.e = 0.9f;
                    float M = ul.M(15.0f);
                    Paint paint = this.H;
                    paint.setTextSize(M);
                    y0dVar4.b = ((getWidth() / 2.0f) - ((paint.measureText(fg6.M0(2131745996, null)) + ul.M(72.0f)) / 2.0f)) + ul.M(30.0f);
                    y0dVar3.d = 500.0f;
                    y0dVar3.e = 0.9f;
                    y0dVar3.b = h();
                    y0dVar.d = 240.0f;
                    y0dVar.e = 0.95f;
                    y0dVar.b = 0.0f;
                    z0dVar.j.b = 0.0f;
                    y0dVar2.b = 0.0f;
                    if (z0dVar.a.equals(this.Q0)) {
                        l();
                    }
                    performHapticFeedback(16);
                } else {
                    float[] fArr2 = {y0dVar4.a, y0dVar3.a};
                    matrix.mapPoints(fArr2);
                    float f5 = fArr2[0];
                    if (f5 >= 0.0f && f5 <= this.Z0) {
                        float f6 = fArr2[1];
                        if (f6 >= 0.0f && f6 <= this.a1) {
                            z2 = true;
                            if (this.p0) {
                                z3 = z2;
                                if (((float) Math.hypot(f, f2)) > ul.M(700.0f) && (z3 || f2 < (-ul.M(600.0f)))) {
                                    z4 = true;
                                    y = z3 ? y(z0dVar, fArr2[0], fArr2[1], false) : null;
                                    if (z4) {
                                        y = y(z0dVar, Math.max(0.0f, Math.min(this.Z0, (f * 0.08f) + fArr2[0])), Math.max(0.0f, Math.min(this.a1, (f2 * 0.08f) + fArr2[1])), true);
                                    }
                                    if (y != null) {
                                        J(z0dVar, fArr2, y, false);
                                        z0dVar.P = z4;
                                        if (z4) {
                                            y0dVar4.d = 260.0f;
                                            y0dVar4.e = 0.8f;
                                            y0dVar3.d = 260.0f;
                                            y0dVar3.e = 0.8f;
                                        }
                                    } else {
                                        F(z0dVar);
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
                    if (this.p0) {
                    }
                    z4 = false;
                    if (z3) {
                    }
                    if (z4) {
                    }
                    if (y != null) {
                    }
                }
            } else if (this.o0 || this.j0) {
                y0d y0dVar7 = z0dVar.l;
                y0dVar7.d = 380.0f;
                y0dVar7.e = 0.62f;
                y0dVar7.b = 0.0f;
                y0dVar2.a = c(y0dVar2.a);
                y0dVar2.b = c(y0dVar2.b);
            } else if (!z) {
                if (this.v0) {
                    this.i0 = z0dVar;
                    y0dVar.c += 3.0f;
                    long j3 = this.O0 + 1;
                    this.O0 = j3;
                    z0dVar.I = j3;
                    z0dVar.S = true;
                    z0dVar.T = false;
                    am amVar = z0dVar.c;
                    amVar.v0 = true;
                    amVar.w0(false);
                    performHapticFeedback(3);
                } else {
                    ((wyc) this.a).M0(z0dVar.b);
                }
            }
        }
        VelocityTracker velocityTracker = this.P0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.P0 = null;
        }
        if (z0dVar != null && (this.n0 || this.o0 || this.j0)) {
            k();
        }
        this.j1 = false;
        this.p0 = false;
        this.u0 = false;
        this.j0 = false;
        this.o0 = false;
        this.n0 = false;
        this.r0 = false;
        this.q0 = false;
        this.h0 = null;
        this.O.b = 0.0f;
        this.P.b = 0.0f;
        P();
        h0();
    }

    public final float[] y(z0d z0dVar, float f, float f2, boolean z) {
        float f3;
        float f4;
        float f5;
        ArrayList arrayList;
        float nextFloat;
        if (!z) {
            z0dVar.N = false;
            return new float[]{f, f2, z0dVar.h.b};
        }
        ArrayList<RectF> stickerObstacles = this.c.getStickerObstacles();
        float f6 = this.Z0 * 0.012f;
        int size = stickerObstacles.size();
        int i = 0;
        while (i < size) {
            RectF rectF = stickerObstacles.get(i);
            i++;
            float f7 = -f6;
            rectF.inset(f7, f7);
        }
        stickerObstacles.get(2).left -= this.Z0 * 0.035f;
        float M = ul.M(32.0f) / V();
        float f8 = z0dVar.h.b;
        z0dVar.N = false;
        ArrayList arrayList2 = new ArrayList();
        for (z0d z0dVar2 : this.f.values()) {
            if (z0dVar2 != z0dVar && z0dVar2.b()) {
                arrayList2.add(z0dVar2);
            }
        }
        boolean z2 = (Float.isNaN(f) || Float.isNaN(f2)) ? false : true;
        if (!z2 && z0dVar == this.l1 && this.n1 != null && arrayList2.isEmpty()) {
            return (float[]) this.n1.clone();
        }
        if (z2) {
            f3 = f;
            f4 = f2;
        } else {
            f3 = this.Z0 * 0.6f;
            f4 = this.a1 * 0.68f;
        }
        Random random = new Random((System.nanoTime() / 400000000) + (arrayList2.size() * 31) + (z0dVar.a.hashCode() * 7919));
        float e = er8.e(random, 0.04f, 0.05f);
        float f9 = 0.5f;
        float nextFloat2 = (((random.nextFloat() - 0.5f) * 0.08f) + 0.5f) * this.Z0;
        float nextFloat3 = this.a1 * (((random.nextFloat() - 0.5f) * 0.08f) + 0.55f);
        float V = V() * M * 0.5f;
        float f10 = -3.4028235E38f;
        float[] fArr = null;
        float f11 = V;
        while (f11 <= this.a1 - V) {
            float f12 = f9;
            float f13 = V;
            while (true) {
                float f14 = this.Z0;
                if (f13 <= f14 - V) {
                    float min = Math.min(Math.min(f13, f14 - f13), Math.min(f11, this.a1 - f11));
                    float f15 = e;
                    float min2 = Math.min(Math.max(0.74f, 1.0f - (arrayList2.size() * e)) * f8, min / (V() * f12));
                    int size2 = stickerObstacles.size();
                    float f16 = M;
                    float f17 = f8;
                    int i2 = 0;
                    float f18 = Float.MAX_VALUE;
                    while (i2 < size2) {
                        ArrayList<RectF> arrayList3 = stickerObstacles;
                        RectF rectF2 = stickerObstacles.get(i2);
                        f18 = Math.min(f18, Utilities.t(f13, f11, Math.max(rectF2.left, Math.min(rectF2.right, f13)), Math.max(rectF2.top, Math.min(rectF2.bottom, f11))));
                        i2++;
                        stickerObstacles = arrayList3;
                        z2 = z2;
                    }
                    ArrayList<RectF> arrayList4 = stickerObstacles;
                    boolean z3 = z2;
                    float min3 = Math.min(min2, f18 / (V() * 0.44f));
                    int i3 = 0;
                    for (int size3 = arrayList2.size(); i3 < size3; size3 = size3) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        z0d z0dVar3 = (z0d) obj;
                        min3 = Math.min(min3, (Utilities.t(f13, f11, z0dVar3.e.b, z0dVar3.f.b) / (V() * 0.29f)) - z0dVar3.h.b);
                    }
                    float l = ((Utilities.l((min - ((V() * f12) * min3)) / ul.M(14.0f)) * 0.1f) + 0.9f) * min3;
                    if (l < f16) {
                        arrayList = arrayList2;
                    } else {
                        if (arrayList2.isEmpty()) {
                            float f19 = this.Z0 * 0.6f;
                            float A = xg4.A(f3, f19, 0.2f, f19);
                            float f20 = this.a1 * 0.68f;
                            nextFloat = (random.nextFloat() * ul.M(5.0f)) + (V() * 1.1f * l) + (Utilities.t(f13, f11, A, xg4.A(f4, f20, 0.2f, f20)) * (-0.45f));
                            f5 = l;
                            arrayList = arrayList2;
                        } else {
                            float f21 = f11 * l * l;
                            float f22 = l * l;
                            int size4 = arrayList2.size();
                            float f23 = f13 * l * l;
                            int i4 = 0;
                            float f24 = Float.MAX_VALUE;
                            float f25 = 0.0f;
                            while (i4 < size4) {
                                Object obj2 = arrayList2.get(i4);
                                int i5 = i4 + 1;
                                z0d z0dVar4 = (z0d) obj2;
                                float f26 = l;
                                y0d y0dVar = z0dVar4.e;
                                int i6 = size4;
                                y0d y0dVar2 = z0dVar4.h;
                                ArrayList arrayList5 = arrayList2;
                                y0d y0dVar3 = z0dVar4.f;
                                f24 = Math.min(f24, Utilities.t(f13, f11, y0dVar.b, y0dVar3.b) - ((y0dVar2.b + f26) * (V() * 0.4f)));
                                float f27 = y0dVar2.b;
                                float f28 = f27 * f27;
                                float f29 = z0dVar4.e.b;
                                f23 = (f29 * f28) + f23;
                                f21 = (y0dVar3.b * f28) + f21;
                                f22 += f28;
                                f25 = Math.max(0.0f, 1.0f - (Math.abs(y0dVar3.b - f11) / (V() * 0.12f))) + Math.max(0.0f, 1.0f - (Math.abs(f29 - f13) / (V() * 0.12f))) + f25;
                                l = f26;
                                i4 = i5;
                                size4 = i6;
                                arrayList2 = arrayList5;
                            }
                            f5 = l;
                            arrayList = arrayList2;
                            nextFloat = ((random.nextFloat() * ul.M(10.0f)) + (((((Math.min(Math.min(min, f18), V()) * 0.2f) + ((V() * (f5 * 0.9f)) + ((f24 < 0.0f ? f24 * 2.5f : Math.min(f24, V() * 0.3f)) * 1.2f))) - (Utilities.t(f23 / f22, f21 / f22, nextFloat2, nextFloat3) * 0.35f)) - ((V() * f25) * 0.08f)) - (Utilities.t(f13, f11, this.Z0 * f12, this.a1 * 0.55f) * 0.04f))) - (z3 ? Utilities.t(f13, f11, f3, f4) * 0.04f : 0.0f);
                        }
                        if (nextFloat > f10) {
                            f10 = nextFloat;
                            fArr = new float[]{f13, f11, f5};
                        }
                    }
                    f13 += ul.M(5.0f);
                    e = f15;
                    M = f16;
                    f8 = f17;
                    stickerObstacles = arrayList4;
                    z2 = z3;
                    arrayList2 = arrayList;
                }
            }
            f11 += ul.M(5.0f);
            f9 = f12;
            e = e;
        }
        return fArr;
    }
}
