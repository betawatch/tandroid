// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LightingColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ntc extends View {
    public static int L3;
    public static long P3;
    public static int Q3;
    public static int R3;
    public static float S3;
    public float A0;
    public final String A1;
    public boolean A2;
    public final Matrix A3;
    public long B0;
    public String B1;
    public boolean B2;
    public LinearGradient B3;
    public float C0;
    public String C1;
    public long C2;
    public LinearGradient C3;
    public long D0;
    public dy D1;
    public float D2;
    public final Matrix D3;
    public final Matrix E;
    public float E0;
    public String E1;
    public float[] E2;
    public float E3;
    public LinearGradient F;
    public float F0;
    public String F1;
    public int F2;
    public final jtc F3;
    public final oc G;
    public long G0;
    public float G1;
    public int G2;
    public boolean G3;
    public final Drawable H;
    public float H0;
    public float H1;
    public float H2;
    public boolean H3;
    public gm0 I;
    public float I0;
    public float I1;
    public float I2;
    public final int[] I3;
    public gm0 J;
    public float J0;
    public float J1;
    public float J2;
    public float K;
    public float K0;
    public float K1;
    public float K2;
    public float L;
    public boolean L0;
    public float L1;
    public final ArrayList L2;
    public boolean M;
    public final int M0;
    public float M1;
    public final Paint M2;
    public int N;
    public LinearGradient N0;
    public boolean N1;
    public final RectF N2;
    public int O;
    public final Matrix O0;
    public final RectF O1;
    public final j63 O2;
    public int P;
    public String P0;
    public final RectF P1;
    public final float[] P2;
    public int Q;
    public StaticLayout Q0;
    public final RectF Q1;
    private final Path Q2;
    public boolean R;
    public StaticLayout R0;
    public Drawable R1;
    public final e1b R2;
    public boolean S;
    public StaticLayout S0;
    public Drawable S1;
    public boolean S2;
    public boolean T;
    public StaticLayout T0;
    public Drawable T1;
    public boolean T2;
    public float U;
    public float U0;
    public final int U1;
    public boolean U2;
    public float V;
    public LinearGradient V0;
    public LinearGradient V1;
    public long V2;
    public float W;
    public float W0;
    public LinearGradient W1;
    public long W2;
    public final Matrix X0;
    public final Matrix X1;
    public float X2;
    public final Paint Y0;
    public final TextPaint Y1;
    public float Y2;
    public long Z0;
    public final Matrix Z1;
    public float Z2;
    public final c5d a;
    public float a0;
    public int a1;
    public final TextPaint a2;
    public float a3;
    public final rtb b;
    public float b0;
    public float b1;
    public gm0 b2;
    public float b3;
    public final gp3 c;
    public float c0;
    public long c1;
    public gm0 c2;
    public float c3;
    public final TextPaint d;
    public float d0;
    public final ArrayList d1;
    public gm0 d2;
    public float d3;
    public final TextPaint e;
    public float e0;
    public boolean e1;
    public String[] e2;
    public float e3;
    public final TextPaint f;
    public int f0;
    public int[] f1;
    public float f2;
    public float f3;
    public long g0;
    public final ArrayList g1;
    public long g2;
    public float g3;
    public int h;
    public long h0;
    public final Paint h1;
    public LinearGradient h2;
    public float h3;
    public final RectF i0;
    public float i1;
    public RadialGradient i2;
    public Bitmap i3;
    public final RectF j0;
    public boolean j1;
    public LinearGradient j2;
    public float[] j3;
    public final RectF k0;
    public float k1;
    public final Paint k2;
    public float[] k3;
    public final RectF l0;
    public float l1;
    public final Paint l2;
    public int l3;
    public final RectF m0;
    public boolean m1;
    public final Paint m2;
    public int m3;
    public final TextPaint n;
    public boolean n0;
    public int n1;
    public final Paint n2;
    public int n3;
    public float o0;
    public boolean o1;
    public final Matrix o2;
    public int o3;
    public float p0;
    public float p1;
    public final RectF p2;
    public float p3;
    public float q0;
    public boolean q1;
    public boolean q2;
    public float q3;
    public final Paint r;
    public float r0;
    public final RectF r1;
    public boolean r2;
    public float r3;
    public final Paint s;
    public float s0;
    private final Path s1;
    public long s2;
    public float s3;
    public float t0;
    private final Path t1;
    public float t2;
    public boolean t3;
    public float u0;
    public final Paint u1;
    public float u2;
    public final Paint u3;
    public float v0;
    public final Paint v1;
    public float v2;
    public final Paint v3;
    public final Paint w;
    public float w0;
    public float w1;
    public final RectF w2;
    public final Paint w3;
    public final Paint x;
    public float x0;
    public boolean x1;
    public Drawable x2;
    public LinearGradient x3;
    public final Paint y;
    public float y0;
    public float y1;
    public gm0 y2;
    public LinearGradient y3;
    public float z0;
    public float z1;
    public boolean z2;
    public LinearGradient z3;
    public static final float J3 = ol.M(19.0f);
    public static final float K3 = ol.M(3.0f);
    public static final float M3 = ol.M(3.0f);
    public static final float N3 = ol.O(0.5f);
    public static final float O3 = ol.M(6.0f);
    public static final j63 T3 = new j63(0.3d, 0.0d, 0.2d, 1.0d);
    public static final j63 U3 = sp3.J;

    public ntc(Context context, rtb rtbVar, c5d c5dVar) {
        super(context);
        this.c = new gp3();
        this.d = new TextPaint(1);
        this.e = new TextPaint(1);
        this.f = new TextPaint(1);
        this.h = ds7.d4;
        TextPaint textPaint = new TextPaint(1);
        this.n = textPaint;
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        this.w = new Paint(1);
        this.x = new Paint(1);
        Paint paint2 = new Paint(1);
        this.y = paint2;
        this.E = new Matrix();
        this.K = -1.0f;
        this.L = -1.0f;
        this.Q = ds7.d4;
        this.f0 = -1;
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = new RectF();
        this.l0 = new RectF();
        this.m0 = new RectF();
        this.t0 = -1.0f;
        this.C0 = -1.0f;
        this.F0 = -1.0f;
        this.H0 = Float.NaN;
        this.M0 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.O0 = new Matrix();
        this.P0 = "";
        this.X0 = new Matrix();
        Paint paint3 = new Paint(1);
        this.Y0 = paint3;
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setStrokeWidth(ol.O(1.0f));
        this.b1 = -1.0f;
        this.d1 = new ArrayList();
        this.f1 = new int[0];
        this.g1 = new ArrayList();
        this.h1 = new Paint(1);
        this.j1 = true;
        this.k1 = 1.0f;
        this.l1 = 1.0f;
        this.r1 = new RectF();
        this.s1 = new Path();
        this.t1 = new Path();
        this.u1 = new Paint(1);
        this.v1 = new Paint(1);
        this.y1 = Float.NaN;
        this.A1 = of6.M0(2131744973, null);
        this.O1 = new RectF();
        this.P1 = new RectF();
        this.Q1 = new RectF();
        this.U1 = ol.M(36.0f);
        this.X1 = new Matrix();
        this.Y1 = new TextPaint(1);
        this.Z1 = new Matrix();
        this.a2 = new TextPaint(1);
        this.k2 = new Paint(1);
        this.l2 = new Paint(1);
        this.m2 = new Paint(1);
        this.n2 = new Paint(1);
        this.o2 = new Matrix();
        this.p2 = new RectF();
        this.w2 = new RectF();
        this.E2 = new float[0];
        this.L2 = new ArrayList();
        this.M2 = new Paint(1);
        this.N2 = new RectF();
        this.O2 = j63.h;
        this.P2 = new float[2];
        this.Q2 = new Path();
        this.R2 = new e1b(2200);
        this.W2 = 900L;
        this.j3 = new float[0];
        this.k3 = new float[0];
        this.u3 = new Paint();
        this.v3 = new Paint();
        this.w3 = new Paint();
        this.A3 = new Matrix();
        this.D3 = new Matrix();
        this.F3 = new jtc(this, (byte) 1);
        this.I3 = new int[2];
        this.b = rtbVar;
        this.a = c5dVar;
        oc ocVar = new oc(context);
        this.G = ocVar;
        ocVar.setCallback(this);
        this.H = context.getResources().getDrawable(R.drawable.send_plane_24).mutate();
        textPaint.setTextSize(ol.M(15.0f));
        textPaint.setTypeface(ol.o());
        paint.setStyle(style);
        paint.setStrokeWidth(ol.O(0.66f));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        K();
    }

    public static void H(mtc mtcVar, float f, float[] fArr) {
        float max = Math.max(0.0f, Math.min(1.0f, (f - mtcVar.j) / 0.12f));
        float f2 = mtcVar.l;
        float f3 = mtcVar.d;
        float f4 = f2 - f3;
        if (mtcVar.m) {
            fArr[0] = f3;
            fArr[1] = f2 - (f4 * max);
        } else {
            fArr[0] = (f4 * max) + f3;
            fArr[1] = f2;
        }
    }

    public static ArrayList J(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str.length()) {
            while (i < str.length() && Character.isWhitespace(str.charAt(i))) {
                i++;
            }
            if (i >= str.length()) {
                break;
            }
            int i2 = i;
            while (i2 < str.length() && !Character.isWhitespace(str.charAt(i2))) {
                i2++;
            }
            arrayList.add(new int[]{i, i2});
            i = i2;
        }
        return arrayList;
    }

    public static float a(float f, float f2, float f3, float f4) {
        return ig4.A(1.0f, (float) Math.exp((-f3) / f4), f2 - f, f);
    }

    public static int d(String str, String str2) {
        int min = Math.min(str.length(), str2.length());
        int i = 0;
        while (i < min && str.charAt(i) == str2.charAt(i)) {
            i++;
        }
        while (i > 0 && !Character.isWhitespace(str2.charAt(i - 1))) {
            i--;
        }
        return i;
    }

    public static int t(int[] iArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 >= iArr.length) {
                return i2;
            }
            i2 += Math.max(0, iArr[i3] - iArr[i]);
            i += 2;
        }
    }

    public final float A(long j) {
        return U3.getInterpolation(Math.max(0.0f, Math.min(1.0f, (j - this.V2) / this.W2)));
    }

    public final float B(float f) {
        float f2 = 0.0f;
        if (this.Z2 <= this.Y2) {
            return 0.0f;
        }
        float f3 = this.W2 / 1000.0f;
        for (int i = 0; i < 24; i++) {
            float f4 = (f2 + f3) / 2.0f;
            if (x(f4) < f) {
                f2 = f4;
            } else {
                f3 = f4;
            }
        }
        return Math.min(f3, this.W2 / 1000.0f);
    }

    public final void C() {
        if (this.a1 <= 0) {
            return;
        }
        if (this.P0.isEmpty()) {
            this.Q0 = null;
            return;
        }
        SpannableString spannableString = new SpannableString(this.P0);
        ArrayList arrayList = this.d1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ltc ltcVar = (ltc) obj;
            int i2 = ltcVar.b;
            if (i2 > ltcVar.a && i2 <= spannableString.length()) {
                spannableString.setSpan(new hq3(ltcVar, (byte) 1), ltcVar.a, ltcVar.b, 33);
            }
        }
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            int[] iArr = this.f1;
            if (i4 >= iArr.length) {
                break;
            }
            int max = Math.max(0, iArr[i3]);
            int min = Math.min(spannableString.length(), this.f1[i4]);
            if (min > max) {
                spannableString.setSpan(new ktc((byte) 0), max, min, 33);
            }
            i3 += 2;
        }
        this.Q0 = b(spannableString, this.d);
        ArrayList arrayList2 = this.g1;
        arrayList2.clear();
        int i5 = 0;
        while (true) {
            int i6 = i5 + 1;
            int[] iArr2 = this.f1;
            if (i6 >= iArr2.length) {
                return;
            }
            int max2 = Math.max(0, iArr2[i5]);
            int min2 = Math.min(spannableString.length(), this.f1[i6]);
            if (min2 > max2) {
                int lineForOffset = this.Q0.getLineForOffset(max2);
                int lineForOffset2 = this.Q0.getLineForOffset(min2);
                int i7 = lineForOffset;
                while (i7 <= lineForOffset2) {
                    StaticLayout staticLayout = this.Q0;
                    float primaryHorizontal = i7 == lineForOffset ? staticLayout.getPrimaryHorizontal(max2) : staticLayout.getLineLeft(i7);
                    StaticLayout staticLayout2 = this.Q0;
                    float primaryHorizontal2 = i7 == lineForOffset2 ? staticLayout2.getPrimaryHorizontal(min2) : staticLayout2.getLineRight(i7);
                    if ((i7 != lineForOffset2 || min2 <= 0 || min2 != this.Q0.getLineStart(i7)) && primaryHorizontal2 - primaryHorizontal >= 1.0f) {
                        float f = M3;
                        float lineTop = this.Q0.getLineTop(i7);
                        float f2 = N3;
                        arrayList2.add(new RectF(primaryHorizontal - f, lineTop + f2, primaryHorizontal2 + f, this.Q0.getLineBottom(i7) - f2));
                    }
                    i7++;
                }
            }
            i5 += 2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:162:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0672  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(ArrayList arrayList, boolean[] zArr, boolean z) {
        long j;
        ArrayList arrayList2;
        long j2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str;
        boolean z2;
        ArrayList arrayList5;
        String str2;
        float f;
        float f2;
        Bitmap bitmap;
        e1b e1bVar;
        float f3;
        int i;
        e1b e1bVar2;
        int i2;
        float f4;
        float f5;
        float f6;
        mtc mtcVar;
        Bitmap bitmap2;
        Bitmap createBitmap;
        int i3;
        int i4;
        ArrayList arrayList6;
        int i5;
        StaticLayout staticLayout;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList7 = new ArrayList();
        int i6 = 0;
        int i7 = 0;
        while (i7 < arrayList.size()) {
            Object[] objArr = zArr != null && i7 < zArr.length && zArr[i7];
            if (objArr == false || z) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                int length = sb.length();
                sb.append((String) arrayList.get(i7));
                if (objArr != false) {
                    if (arrayList7.isEmpty() || ((Integer) z00.g(1, arrayList7)).intValue() < length - 1) {
                        arrayList7.add(Integer.valueOf(length));
                        arrayList7.add(Integer.valueOf(sb.length()));
                    } else {
                        arrayList7.set(arrayList7.size() - 1, Integer.valueOf(sb.length()));
                    }
                }
            }
            i7++;
        }
        int size = arrayList7.size();
        int[] iArr = new int[size];
        for (int i8 = 0; i8 < size; i8++) {
            iArr[i8] = ((Integer) arrayList7.get(i8)).intValue();
        }
        String sb2 = sb.toString();
        boolean equals = Arrays.equals(iArr, this.f1);
        if (t(iArr) > t(this.f1) && sb2.length() <= this.P0.length()) {
            this.j1 = true;
        } else if (sb2.length() > this.P0.length()) {
            this.j1 = false;
        }
        if (sb2.equals(this.P0) && equals) {
            if (!this.S2 || (staticLayout = this.Q0) == null) {
                return;
            }
            this.S2 = false;
            v(staticLayout, staticLayout);
            invalidate();
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        String str3 = this.P0;
        Object[] objArr2 = sb2.equals(str3) && t(iArr) < t(this.f1) && this.Q0 != null && !this.z2;
        this.f1 = iArr;
        boolean z3 = this.S2;
        ArrayList arrayList8 = this.d1;
        if (z3 && !str3.isEmpty() && !sb2.equals(str3) && this.Q0 != null) {
            this.S2 = false;
            arrayList8.clear();
            this.R0 = null;
            this.f1 = iArr;
            this.P0 = sb2;
            StaticLayout staticLayout2 = this.Q0;
            C();
            v(staticLayout2, this.Q0);
            invalidate();
            return;
        }
        if (sb2.equals(str3)) {
            if (objArr2 != false) {
                this.R0 = this.Q0;
                this.e1 = true;
                this.Z0 = uptimeMillis;
            }
        } else if (sb2.startsWith(str3) || str3.isEmpty()) {
            int min = Math.min(str3.length(), sb2.length());
            int i9 = 0;
            while (i9 < min && str3.charAt(i9) == sb2.charAt(i9)) {
                i9++;
            }
            for (int size2 = arrayList8.size() - 1; size2 >= 0; size2--) {
                ltc ltcVar = (ltc) arrayList8.get(size2);
                if (ltcVar.a >= i9 || uptimeMillis - ltcVar.c > 1550) {
                    arrayList8.remove(size2);
                } else if (ltcVar.b > i9) {
                    ltcVar.b = i9;
                }
            }
            while (i9 > 0 && !Character.isWhitespace(sb2.charAt(Math.min(i9, sb2.length()) - 1))) {
                i9--;
            }
            int i10 = 0;
            while (i9 < sb2.length()) {
                int i11 = i9;
                while (i11 < sb2.length() && Character.isWhitespace(sb2.charAt(i11))) {
                    i11++;
                }
                while (i11 < sb2.length() && !Character.isWhitespace(sb2.charAt(i11))) {
                    i11++;
                }
                ltc ltcVar2 = new ltc();
                ltcVar2.a = i9;
                ltcVar2.b = i11;
                ltcVar2.d = i9 < str3.length() ? 1.0f : 0.0f;
                ltcVar2.c = (Math.min(i10, 5) * 40) + uptimeMillis;
                arrayList8.add(ltcVar2);
                i10++;
                i9 = i11;
            }
        } else {
            if (this.S || !this.T || this.Q0 == null || sb2.isEmpty()) {
                j = uptimeMillis;
                arrayList2 = arrayList8;
                j2 = 1550;
            } else {
                StaticLayout staticLayout3 = this.Q0;
                j2 = 1550;
                boolean z4 = this.z2;
                ArrayList arrayList9 = this.L2;
                if (z4) {
                    arrayList4 = new ArrayList();
                    int size3 = arrayList9.size();
                    int i12 = 0;
                    while (i12 < size3) {
                        Object obj = arrayList9.get(i12);
                        i12++;
                        int i13 = i6;
                        mtc mtcVar2 = (mtc) obj;
                        if (!this.A2 || !mtcVar2.b) {
                            float f7 = mtcVar2.n;
                            float f8 = mtcVar2.o;
                            float[] fArr = new float[2];
                            fArr[i13] = f7;
                            fArr[1] = f8;
                            arrayList4.add(fArr);
                        }
                        i6 = i13;
                    }
                } else {
                    arrayList4 = null;
                }
                int i14 = i6;
                arrayList9.clear();
                ArrayList J = J(str3);
                ArrayList J2 = J(sb2);
                if (J.size() == J2.size() || J.size() > 400 || J2.size() > 400) {
                    j = uptimeMillis;
                    arrayList2 = arrayList8;
                } else {
                    boolean z5 = J2.size() < J.size() ? 1 : i14;
                    if (z5 != 0) {
                        str = sb2;
                        arrayList5 = J;
                        z2 = true;
                        str2 = str3;
                    } else {
                        str = str3;
                        z2 = true;
                        arrayList5 = J2;
                        str2 = sb2;
                        J2 = J;
                    }
                    arrayList2 = arrayList8;
                    boolean[] zArr2 = new boolean[arrayList5.size()];
                    j = uptimeMillis;
                    int i15 = i14;
                    int i16 = i15;
                    while (i16 < arrayList5.size()) {
                        int[] iArr2 = (int[]) arrayList5.get(i16);
                        if (i15 < J2.size()) {
                            int[] iArr3 = (int[]) J2.get(i15);
                            int i17 = iArr2[i14];
                            arrayList6 = J2;
                            int i18 = iArr3[i14];
                            i5 = i16;
                            if (str2.regionMatches(i17, str, i18, iArr3[z2 ? 1 : 0] - i18) && iArr2[z2 ? 1 : 0] - iArr2[i14] == iArr3[z2 ? 1 : 0] - iArr3[i14]) {
                                i15++;
                                i16 = i5 + 1;
                                J2 = arrayList6;
                            }
                        } else {
                            arrayList6 = J2;
                            i5 = i16;
                        }
                        zArr2[i5] = z2;
                        i16 = i5 + 1;
                        J2 = arrayList6;
                    }
                    if (i15 == J2.size()) {
                        this.A2 = z5;
                        for (int i19 = i14; i19 < arrayList5.size(); i19++) {
                            int[] iArr4 = (int[]) arrayList5.get(i19);
                            mtc mtcVar3 = new mtc();
                            mtcVar3.n = Float.NaN;
                            mtcVar3.o = Float.NaN;
                            mtcVar3.a = str2.substring(iArr4[i14], iArr4[z2 ? 1 : 0]);
                            boolean z6 = zArr2[i19];
                            mtcVar3.b = z6;
                            mtcVar3.c = (z5 == 0 && z6) ? z2 ? 1 : 0 : i14;
                            if (z5 != 0) {
                                int lineForOffset = staticLayout3.getLineForOffset(iArr4[i14]);
                                mtcVar3.d = staticLayout3.getPrimaryHorizontal(iArr4[i14]);
                                mtcVar3.e = staticLayout3.getLineBaseline(lineForOffset);
                                mtcVar3.f = staticLayout3.getLineTop(lineForOffset);
                                mtcVar3.g = staticLayout3.getLineBottom(lineForOffset);
                                o(mtcVar3, arrayList4, i19);
                            }
                            arrayList9.add(mtcVar3);
                        }
                        TextPaint textPaint = this.d;
                        e1b e1bVar3 = this.R2;
                        if (z5 == 0) {
                            int size4 = arrayList9.size();
                            int i20 = i14;
                            int i21 = i20;
                            f = 4.0f;
                            while (i20 < size4) {
                                Object obj2 = arrayList9.get(i20);
                                i20++;
                                mtc mtcVar4 = (mtc) obj2;
                                if (!mtcVar4.c) {
                                    int[] iArr5 = (int[]) J.get(i21);
                                    int lineForOffset2 = staticLayout3.getLineForOffset(iArr5[i14]);
                                    mtcVar4.d = staticLayout3.getPrimaryHorizontal(iArr5[i14]);
                                    mtcVar4.e = staticLayout3.getLineBaseline(lineForOffset2);
                                    o(mtcVar4, arrayList4, i21);
                                    i21++;
                                }
                            }
                            f2 = 2.0f;
                            this.H2 = this.e3;
                            this.I2 = this.f3;
                            this.C2 = SystemClock.uptimeMillis();
                            this.z2 = z2 ? 1 : 0;
                        } else {
                            f = 4.0f;
                            f2 = 2.0f;
                            this.H2 = this.e3;
                            this.I2 = this.f3;
                            this.J2 = this.g3;
                            this.K2 = Math.max(1.0f, this.h3);
                            SpannableString spannableString = new SpannableString(str3);
                            u(true, 0.0f);
                            for (int i22 = i14; i22 < arrayList9.size(); i22++) {
                                mtc mtcVar5 = (mtc) arrayList9.get(i22);
                                float measureText = textPaint.measureText(mtcVar5.a);
                                mtcVar5.k = measureText;
                                mtcVar5.l = mtcVar5.d + measureText;
                                if (mtcVar5.b) {
                                    int i23 = i22 + 1;
                                    mtc mtcVar6 = i23 < arrayList9.size() ? (mtc) arrayList9.get(i23) : null;
                                    if (mtcVar6 != null && mtcVar6.b && Math.abs(mtcVar6.f - mtcVar5.f) < 1.0f) {
                                        mtcVar5.l = mtcVar6.d;
                                    }
                                }
                            }
                            e1bVar3.a();
                            e1bVar3.e(this.M);
                            e1bVar3.b = gp3.k(this.M);
                            float f9 = 10.0f;
                            e1bVar3.R = ol.M(10.0f);
                            int size5 = arrayList9.size();
                            int i24 = i14;
                            int i25 = i24;
                            while (i25 < size5) {
                                Object obj3 = arrayList9.get(i25);
                                i25++;
                                mtc mtcVar7 = (mtc) obj3;
                                int indexOf = str3.indexOf(mtcVar7.a, i24);
                                int length2 = mtcVar7.a.length() + indexOf;
                                if (!mtcVar7.b) {
                                    spannableString.setSpan(new ForegroundColorSpan(i14), indexOf, length2, 33);
                                }
                                i24 = length2;
                                i14 = 0;
                            }
                            textPaint.setAlpha(ds7.d4);
                            StaticLayout b = b(spannableString, textPaint);
                            try {
                                bitmap = Bitmap.createBitmap(b.getWidth() + ol.M(4.0f), Math.max(1, b.getHeight()), Bitmap.Config.ARGB_8888);
                                try {
                                    b.draw(new Canvas(bitmap));
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    int[] iArr6 = new int[width * height];
                                    try {
                                        bitmap.getPixels(iArr6, 0, width, 0, 0, width, height);
                                        int i26 = width;
                                        int max = Math.max(1, Math.round(ol.p * 0.8f));
                                        int i27 = 0;
                                        for (int i28 = 0; i28 < height; i28 += max) {
                                            for (int i29 = 0; i29 < i26; i29 += max) {
                                                if ((iArr6[(i28 * i26) + i29] >>> 24) > 90) {
                                                    i27++;
                                                }
                                            }
                                        }
                                        float f10 = i27 > 1400 ? 1400.0f / i27 : 1.0f;
                                        float f11 = ol.p;
                                        int i30 = 0;
                                        while (i30 < height) {
                                            float f12 = f9;
                                            float f13 = i30;
                                            float f14 = this.J2;
                                            float f15 = max;
                                            if (f13 >= f14 - f15 && f13 <= f14 + this.K2 + f15) {
                                                int i31 = 0;
                                                while (i31 < i26) {
                                                    e1bVar = e1bVar3;
                                                    if ((iArr6[(i30 * i26) + i31] >>> 24) > 90) {
                                                        try {
                                                            if (e1bVar.d() <= f10) {
                                                                float f16 = i31;
                                                                int size6 = arrayList9.size();
                                                                i2 = i26;
                                                                int i32 = 0;
                                                                mtc mtcVar8 = null;
                                                                while (i32 < size6) {
                                                                    Object obj4 = arrayList9.get(i32);
                                                                    int i33 = i32 + 1;
                                                                    mtc mtcVar9 = (mtc) obj4;
                                                                    float f17 = f13;
                                                                    if (mtcVar9.b && f17 >= mtcVar9.f && f17 <= mtcVar9.g && f16 >= mtcVar9.d - ol.M(2.0f)) {
                                                                        if (mtcVar8 != null) {
                                                                            mtcVar = mtcVar9;
                                                                            if (mtcVar9.d > mtcVar8.d) {
                                                                            }
                                                                        } else {
                                                                            mtcVar = mtcVar9;
                                                                        }
                                                                        mtcVar8 = mtcVar;
                                                                    }
                                                                    i32 = i33;
                                                                    f13 = f17;
                                                                }
                                                                f4 = f13;
                                                                float f18 = mtcVar8 != null ? mtcVar8.j : 0.0f;
                                                                if (mtcVar8 != null) {
                                                                    float f19 = mtcVar8.d;
                                                                    f5 = f18;
                                                                    f6 = Math.max(0.0f, Math.min(1.0f, (f16 - f19) / Math.max(1.0f, mtcVar8.l - f19)));
                                                                } else {
                                                                    f5 = f18;
                                                                    f6 = 0.0f;
                                                                }
                                                                if (mtcVar8 != null && mtcVar8.m) {
                                                                    f6 = 1.0f - f6;
                                                                }
                                                                e1bVar.h(((e1bVar.d() - 0.5f) * f15) + this.H2 + f16, ((e1bVar.d() - 0.5f) * f15) + this.I2 + f4, ((e1bVar.d() * 30.0f) + 8.0f) * f11, (-((e1bVar.d() * 26.0f) + f12)) * f11, (e1bVar.d() * 0.34f) + 0.32f, (f6 * 0.12f) + f5);
                                                                i31 += max;
                                                                e1bVar3 = e1bVar;
                                                                i26 = i2;
                                                                f13 = f4;
                                                            }
                                                        } catch (Throwable unused) {
                                                            e1bVar3 = e1bVar;
                                                            bitmap = bitmap;
                                                            if (bitmap != null) {
                                                                bitmap.recycle();
                                                            }
                                                            this.C2 = SystemClock.uptimeMillis();
                                                            this.z2 = true;
                                                            arrayList2.clear();
                                                            mtc mtcVar10 = null;
                                                            this.R0 = null;
                                                            this.f1 = iArr;
                                                            this.P0 = sb2;
                                                            C();
                                                            if (this.Q0 != null) {
                                                            }
                                                            invalidate();
                                                            return;
                                                        }
                                                    }
                                                    i2 = i26;
                                                    f4 = f13;
                                                    i31 += max;
                                                    e1bVar3 = e1bVar;
                                                    i26 = i2;
                                                    f13 = f4;
                                                }
                                            }
                                            i30 += max;
                                            e1bVar3 = e1bVar3;
                                            f9 = f12;
                                            i26 = i26;
                                        }
                                        e1bVar = e1bVar3;
                                        float M = ol.M(3.0f);
                                        int size7 = arrayList9.size();
                                        int i34 = 0;
                                        while (i34 < size7) {
                                            Object obj5 = arrayList9.get(i34);
                                            i34++;
                                            mtc mtcVar11 = (mtc) obj5;
                                            if (mtcVar11.b) {
                                                float f20 = mtcVar11.f;
                                                float f21 = N3;
                                                float f22 = f20 + f21;
                                                float f23 = mtcVar11.g - f21;
                                                float f24 = this.J2;
                                                if (f23 >= f24 && f22 <= f24 + this.K2) {
                                                    float f25 = mtcVar11.d;
                                                    boolean r = r(mtcVar11);
                                                    float f26 = M3;
                                                    float f27 = f25 - (r ? f26 : 0.0f);
                                                    float f28 = mtcVar11.l;
                                                    if (!q(mtcVar11)) {
                                                        f26 = 0.0f;
                                                    }
                                                    float f29 = f28 + f26;
                                                    float f30 = M / 2.0f;
                                                    float f31 = f22 + f30;
                                                    while (f31 < f23) {
                                                        float f32 = f27 + f30;
                                                        while (f32 < f29) {
                                                            if (e1bVar.d() > 0.5f) {
                                                                f3 = M;
                                                                i = size7;
                                                                e1bVar2 = e1bVar;
                                                            } else {
                                                                f3 = M;
                                                                float f33 = mtcVar11.d;
                                                                i = size7;
                                                                float max2 = Math.max(0.0f, Math.min(1.0f, (f32 - f33) / Math.max(1.0f, mtcVar11.l - f33)));
                                                                if (mtcVar11.m) {
                                                                    max2 = 1.0f - max2;
                                                                }
                                                                e1bVar.h(((e1bVar.d() - 0.5f) * f3) + this.H2 + f32, ((e1bVar.d() - 0.5f) * f3) + this.I2 + f31, ((e1bVar.d() * 22.0f) + 6.0f) * f11, (-((e1bVar.d() * 20.0f) + 8.0f)) * f11, (e1bVar.d() * 0.3f) + 0.26f, (max2 * 0.12f) + mtcVar11.j);
                                                                e1bVar2 = e1bVar;
                                                            }
                                                            f32 += f3;
                                                            e1bVar = e1bVar2;
                                                            M = f3;
                                                            size7 = i;
                                                        }
                                                        float f34 = M;
                                                        f31 += f34;
                                                        M = f34;
                                                    }
                                                }
                                            }
                                        }
                                        e1bVar3 = e1bVar;
                                        bitmap.recycle();
                                    } catch (Throwable unused2) {
                                    }
                                } catch (Throwable unused3) {
                                }
                            } catch (Throwable unused4) {
                                bitmap = null;
                            }
                            this.C2 = SystemClock.uptimeMillis();
                            this.z2 = true;
                        }
                        arrayList2.clear();
                        mtc mtcVar102 = null;
                        this.R0 = null;
                        this.f1 = iArr;
                        this.P0 = sb2;
                        C();
                        if (this.Q0 != null) {
                            this.z2 = false;
                        } else {
                            String str4 = this.P0;
                            int size8 = arrayList9.size();
                            int i35 = 0;
                            int i36 = 0;
                            while (true) {
                                if (i36 < size8) {
                                    Object obj6 = arrayList9.get(i36);
                                    i36++;
                                    mtc mtcVar12 = (mtc) obj6;
                                    if (!mtcVar12.b || !this.A2) {
                                        int indexOf2 = str4.indexOf(mtcVar12.a, i35);
                                        if (indexOf2 < 0) {
                                            this.z2 = false;
                                            break;
                                        }
                                        int length3 = mtcVar12.a.length() + indexOf2;
                                        int lineForOffset3 = this.Q0.getLineForOffset(indexOf2);
                                        mtcVar12.h = this.Q0.getPrimaryHorizontal(indexOf2);
                                        mtcVar12.i = this.Q0.getLineBaseline(lineForOffset3);
                                        mtcVar12.p = indexOf2;
                                        mtcVar12.k = textPaint.measureText(mtcVar12.a);
                                        mtcVar12.q = false;
                                        int i37 = 0;
                                        while (true) {
                                            int i38 = i37 + 1;
                                            int[] iArr7 = this.f1;
                                            if (i38 >= iArr7.length) {
                                                break;
                                            }
                                            if (indexOf2 >= iArr7[i37] && indexOf2 < iArr7[i38]) {
                                                mtcVar12.q = true;
                                            }
                                            i37 += 2;
                                        }
                                        i35 = length3;
                                    }
                                } else {
                                    this.D2 = 0.48000002f;
                                    this.G2 = 0;
                                    this.F2 = 0;
                                    if (!this.A2) {
                                        int size9 = arrayList9.size();
                                        int i39 = 0;
                                        while (i39 < size9) {
                                            Object obj7 = arrayList9.get(i39);
                                            i39++;
                                            boolean z7 = ((mtc) obj7).c;
                                        }
                                        SpannableString spannableString2 = new SpannableString(str4);
                                        u(false, 0.14f);
                                        int size10 = arrayList9.size();
                                        int i40 = 0;
                                        while (i40 < size10) {
                                            Object obj8 = arrayList9.get(i40);
                                            i40++;
                                            mtc mtcVar13 = (mtc) obj8;
                                            if (mtcVar13.c) {
                                                this.D2 = Math.max(this.D2, mtcVar13.j + 0.26f + 0.12f + 0.45f);
                                            } else {
                                                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(0);
                                                int i41 = mtcVar13.p;
                                                spannableString2.setSpan(foregroundColorSpan, i41, mtcVar13.a.length() + i41, 33);
                                            }
                                        }
                                        e1bVar3.a();
                                        e1bVar3.e(this.M);
                                        e1bVar3.b = gp3.k(this.M);
                                        e1bVar3.R = 0.0f;
                                        textPaint.setAlpha(ds7.d4);
                                        StaticLayout b2 = b(spannableString2, textPaint);
                                        try {
                                            createBitmap = Bitmap.createBitmap(b2.getWidth() + ol.M(f), Math.max(1, b2.getHeight()), Bitmap.Config.ARGB_8888);
                                        } catch (Throwable unused5) {
                                            bitmap2 = null;
                                        }
                                        try {
                                            b2.draw(new Canvas(createBitmap));
                                            int width2 = createBitmap.getWidth();
                                            int height2 = createBitmap.getHeight();
                                            int[] iArr8 = new int[width2 * height2];
                                            createBitmap.getPixels(iArr8, 0, width2, 0, 0, width2, height2);
                                            int max3 = Math.max(1, Math.round(ol.p * 0.8f));
                                            int i42 = 0;
                                            for (int i43 = 0; i43 < height2; i43 += max3) {
                                                for (int i44 = 0; i44 < width2; i44 += max3) {
                                                    if ((iArr8[(i43 * width2) + i44] >>> 24) > 90) {
                                                        i42++;
                                                    }
                                                }
                                            }
                                            float f35 = i42 > 1300 ? 1300.0f / i42 : 1.0f;
                                            if (this.E2.length < Math.min(i42, 1340) * 3) {
                                                this.E2 = new float[Math.min(i42, 1340) * 3];
                                            }
                                            int i45 = 0;
                                            while (i45 < height2) {
                                                int i46 = 0;
                                                while (i46 < width2) {
                                                    if ((iArr8[(i45 * width2) + i46] >>> 24) <= 90 || e1bVar3.d() > f35 || (this.F2 + 1) * 3 > this.E2.length) {
                                                        i3 = max3;
                                                    } else {
                                                        int size11 = arrayList9.size();
                                                        mtc mtcVar14 = mtcVar102;
                                                        int i47 = 0;
                                                        while (i47 < size11) {
                                                            Object obj9 = arrayList9.get(i47);
                                                            i47++;
                                                            mtc mtcVar15 = (mtc) obj9;
                                                            if (mtcVar15.c) {
                                                                StaticLayout staticLayout4 = this.Q0;
                                                                i4 = max3;
                                                                if (i45 >= staticLayout4.getLineTop(staticLayout4.getLineForOffset(mtcVar15.p))) {
                                                                    StaticLayout staticLayout5 = this.Q0;
                                                                    if (i45 <= staticLayout5.getLineBottom(staticLayout5.getLineForOffset(mtcVar15.p)) && i46 >= mtcVar15.h - ol.M(f2) && (mtcVar14 == null || mtcVar15.h > mtcVar14.h)) {
                                                                        mtcVar14 = mtcVar15;
                                                                    }
                                                                }
                                                            } else {
                                                                i4 = max3;
                                                            }
                                                            max3 = i4;
                                                        }
                                                        i3 = max3;
                                                        if (mtcVar14 != null) {
                                                            float f36 = i46;
                                                            float max4 = Math.max(0.0f, Math.min(1.0f, (f36 - mtcVar14.h) / Math.max(1.0f, mtcVar14.k)));
                                                            if (mtcVar14.m) {
                                                                max4 = 1.0f - max4;
                                                            }
                                                            float[] fArr2 = this.E2;
                                                            int i48 = this.F2;
                                                            int i49 = i48 * 3;
                                                            fArr2[i49] = f36;
                                                            fArr2[i49 + 1] = i45;
                                                            fArr2[i49 + 2] = (max4 * 0.12f) + mtcVar14.j;
                                                            this.F2 = i48 + 1;
                                                        }
                                                    }
                                                    i46 += i3;
                                                    max3 = i3;
                                                    mtcVar102 = null;
                                                }
                                                i45 += max3;
                                                mtcVar102 = null;
                                            }
                                            float[] fArr3 = this.E2;
                                            Integer[] numArr = new Integer[this.F2];
                                            for (int i50 = 0; i50 < this.F2; i50++) {
                                                numArr[i50] = Integer.valueOf(i50);
                                            }
                                            Arrays.sort(numArr, new jo3(fArr3, (byte) 5));
                                            float[] copyOf = Arrays.copyOf(fArr3, this.F2 * 3);
                                            for (int i51 = 0; i51 < this.F2; i51++) {
                                                int i52 = i51 * 3;
                                                int intValue = numArr[i51].intValue() * 3;
                                                fArr3[i52] = copyOf[intValue];
                                                fArr3[i52 + 1] = copyOf[intValue + 1];
                                                fArr3[i52 + 2] = copyOf[intValue + 2];
                                            }
                                            createBitmap.recycle();
                                        } catch (Throwable unused6) {
                                            bitmap2 = createBitmap;
                                            if (bitmap2 != null) {
                                                bitmap2.recycle();
                                            }
                                            invalidate();
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        invalidate();
                        return;
                    }
                }
            }
            if (d(str3, sb2) > 0 || d(str3.toLowerCase(), sb2.toLowerCase()) > 0) {
                long j3 = j;
                int i53 = 0;
                int min2 = Math.min(str3.length(), sb2.length());
                int i54 = 0;
                while (i54 < min2 && Character.toLowerCase(str3.charAt(i54)) == Character.toLowerCase(sb2.charAt(i54))) {
                    i54++;
                }
                int i55 = 0;
                while (i55 < i54 && str3.charAt(i55) == sb2.charAt(i55)) {
                    i55++;
                }
                int size12 = arrayList2.size() - 1;
                while (true) {
                    arrayList3 = arrayList2;
                    if (size12 < 0) {
                        break;
                    }
                    ltc ltcVar3 = (ltc) arrayList3.get(size12);
                    if (ltcVar3.a >= i55 || j3 - ltcVar3.c > j2) {
                        arrayList3.remove(size12);
                    } else if (ltcVar3.b > i55) {
                        ltcVar3.b = i55;
                    }
                    size12--;
                    arrayList2 = arrayList3;
                }
                while (i55 > 0 && !Character.isWhitespace(sb2.charAt(Math.min(i55, sb2.length()) - 1))) {
                    i55--;
                }
                while (i55 < sb2.length()) {
                    int i56 = i55;
                    while (i56 < sb2.length() && Character.isWhitespace(sb2.charAt(i56))) {
                        i56++;
                    }
                    while (i56 < sb2.length() && !Character.isWhitespace(sb2.charAt(i56))) {
                        i56++;
                    }
                    ltc ltcVar4 = new ltc();
                    ltcVar4.a = i55;
                    ltcVar4.b = i56;
                    ltcVar4.d = i55 < str3.length() ? 0.8f : 0.0f;
                    ltcVar4.c = (Math.min(i53, 5) * 40) + j3;
                    arrayList3.add(ltcVar4);
                    i53++;
                    i55 = i56;
                }
            } else {
                arrayList2.clear();
                this.R0 = this.Q0;
                this.e1 = false;
                this.Z0 = j;
            }
        }
        this.P0 = sb2;
        C();
        invalidate();
    }

    public final void E(long j) {
        if (this.q2) {
            if (this.B3 == null) {
                int e = this.M ? gp3.e(-10777345) : this.O | (-16777216);
                int e2 = this.M ? gp3.e(-6128385) : lo2.f(0.3f, this.O | (-16777216), -1);
                float f = this.M ? 0.6f : 0.95f;
                int f2 = lo2.f(f, this.N, e);
                int f3 = lo2.f(f, this.N, e2);
                this.B3 = new LinearGradient(0.0f, 0.0f, ol.M(150.0f), 0.0f, new int[]{this.N, f2, lo2.f(0.5f, f2, f3), f3, this.N}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.MIRROR);
            }
            float f4 = (j - this.s2) / 1000.0f;
            if (this.C3 == null) {
                int e3 = this.M ? gp3.e(-10777345) : this.O | (-16777216);
                int e4 = this.M ? gp3.e(-6128385) : lo2.f(0.3f, e3, -1);
                float M = ol.M(140.0f);
                int i = this.N;
                this.C3 = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{i, e3, e4, e3, i}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
            }
            float max = Math.max(ol.M(140.0f), this.a1);
            float f5 = (f4 % 1.4f) / 1.4f;
            float f6 = (3.0f - (f5 * 2.0f)) * f5 * f5;
            Matrix matrix = this.D3;
            matrix.reset();
            matrix.setRotate(12.0f);
            matrix.postTranslate(cn9.v(max, ol.M(140.0f), f6, -ol.M(140.0f)), 0.0f);
            this.C3.setLocalMatrix(matrix);
            this.d.setShader(this.C3);
        }
    }

    public final void F() {
        if (this.I == null) {
            c5d c5dVar = this.a;
            this.I = c5dVar.d(this);
            this.J = c5dVar.d(this);
        }
        if (!this.R) {
            this.R = true;
            this.h0 = SystemClock.uptimeMillis();
            this.n0 = false;
            this.c.f();
            this.T2 = false;
            Bitmap bitmap = this.i3;
            if (bitmap != null) {
                bitmap.recycle();
                this.i3 = null;
            }
            this.z2 = false;
            this.R2.a();
            this.r2 = false;
            this.u2 = 0.0f;
            this.F1 = null;
            this.E1 = null;
            this.B1 = null;
            this.C1 = null;
            dy dyVar = this.D1;
            if (dyVar == null) {
                dyVar = new dy(this, this.e.getTextSize());
                this.D1 = dyVar;
            }
            dyVar.i(of6.M0(2131744954, null), false);
            this.S0 = null;
            this.G1 = 0.0f;
            this.q2 = false;
            this.t2 = 0.0f;
            this.f2 = 0.0f;
            this.S2 = false;
            this.G3 = false;
            this.H3 = false;
        }
        setVisibility(0);
        invalidate();
    }

    public final void G(float f, float f2, float f3, long j, Canvas canvas) {
        e1b e1bVar;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        mtc mtcVar;
        float f9;
        char c;
        mtc mtcVar2;
        int i;
        float f10;
        Canvas canvas2 = canvas;
        float f11 = (j - this.C2) / 1000.0f;
        float f12 = 0.4f;
        float f13 = 1.0f;
        float f14 = 0.0f;
        float interpolation = this.O2.getInterpolation(Math.max(0.0f, Math.min(1.0f, (f11 - 0.08f) / 0.4f)));
        int i2 = this.N;
        TextPaint textPaint = this.d;
        textPaint.setColor(i2);
        ArrayList arrayList = this.L2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            mtc mtcVar3 = (mtc) arrayList.get(i3);
            if (mtcVar3.c) {
                float max = Math.max(f14, Math.min(f13, ((f11 - mtcVar3.j) - 0.26f) / 0.12f));
                if (max <= f14) {
                    i3 = i4;
                } else {
                    float M = ol.M(10.0f);
                    float f15 = mtcVar3.h;
                    float f16 = mtcVar3.k;
                    float f17 = (M + f16) * max;
                    float f18 = f17 + f15;
                    f4 = f12;
                    if (mtcVar3.m) {
                        f15 += f16;
                    } else {
                        f17 = ol.M(4.0f);
                    }
                    float f19 = f15 - f17;
                    float max2 = Math.max(f14, Math.min(f13, (((f11 - mtcVar3.j) - 0.26f) - 0.12f) / 0.45f));
                    f5 = f13;
                    textPaint.setColor(lo2.f(ttb.B(max2, 2.0f, 3.0f, max2 * max2), this.O, mtcVar3.q ? L3 : this.N));
                    textPaint.setAlpha((int) (255.0f * f3 * f5));
                    canvas2.save();
                    canvas2.clipRect(f + f19, (f2 + mtcVar3.i) - ol.M(40.0f), mtcVar3.m ? f + mtcVar3.h + mtcVar3.k + ol.M(4.0f) : f + f18, f2 + mtcVar3.i + ol.M(20.0f));
                    canvas2.drawText(mtcVar3.a, f + mtcVar3.h, f2 + mtcVar3.i, textPaint);
                    canvas2.restore();
                    textPaint.setColor(this.N);
                    mtcVar3.n = f + mtcVar3.h;
                    mtcVar3.o = f2 + mtcVar3.i;
                    i3 = i4;
                    f12 = f4;
                    f13 = f5;
                    f14 = 0.0f;
                }
            } else {
                f4 = f12;
                f5 = f13;
                if (mtcVar3.b) {
                    boolean r = r(mtcVar3);
                    float[] fArr = this.P2;
                    if (r) {
                        int indexOf = arrayList.indexOf(mtcVar3);
                        int i5 = indexOf;
                        while (!q((mtc) arrayList.get(i5))) {
                            i5++;
                        }
                        mtc mtcVar4 = (mtc) arrayList.get(i5);
                        float f20 = this.I2;
                        float f21 = mtcVar3.f + f20;
                        float f22 = N3;
                        float f23 = f21 + f22;
                        f9 = 0.5f;
                        float f24 = (f20 + mtcVar3.g) - f22;
                        float f25 = this.H2;
                        c = 1;
                        float f26 = mtcVar3.d + f25;
                        float f27 = M3;
                        float f28 = f25 + mtcVar4.l + f27;
                        RectF rectF = this.N2;
                        rectF.set(f26 - f27, f23, f28, f24);
                        this.Q2.rewind();
                        Path path = this.Q2;
                        float f29 = O3;
                        mtc mtcVar5 = mtcVar3;
                        path.addRoundRect(rectF, f29, f29, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.Q2);
                        int i6 = this.P;
                        float f30 = f23;
                        Paint paint = this.M2;
                        paint.setColor(i6);
                        paint.setAlpha((int) (Color.alpha(this.P) * f3));
                        int i7 = indexOf;
                        while (i7 <= i5) {
                            mtc mtcVar6 = (mtc) arrayList.get(i7);
                            H(mtcVar6, f11, fArr);
                            float f31 = fArr[1];
                            float f32 = fArr[0];
                            if (f31 - f32 < 0.5f) {
                                mtcVar2 = mtcVar5;
                                i = i5;
                                f10 = f30;
                            } else {
                                if (f32 <= mtcVar6.d + 0.5f && i7 == indexOf) {
                                    f32 -= f27;
                                }
                                if (f31 >= mtcVar6.l - 0.5f && i7 == i5) {
                                    f31 += f27;
                                }
                                float f33 = this.H2;
                                float f34 = f33 + f32;
                                float f35 = f33 + f31;
                                mtcVar2 = mtcVar5;
                                i = i5;
                                f10 = f30;
                                canvas2 = canvas;
                                canvas2.drawRect(f34, f10, f35, f24, paint);
                            }
                            i7++;
                            f30 = f10;
                            i5 = i;
                            mtcVar5 = mtcVar2;
                        }
                        mtcVar = mtcVar5;
                        canvas2.restore();
                    } else {
                        mtcVar = mtcVar3;
                        f9 = 0.5f;
                        c = 1;
                    }
                    H(mtcVar, f11, fArr);
                    if (Math.min(fArr[c], (mtcVar.d + mtcVar.k) + ol.M(4.0f)) - Math.max(fArr[0], mtcVar.d - ol.M(4.0f)) >= f9) {
                        canvas2.save();
                        float f36 = this.H2;
                        float f37 = fArr[0];
                        float f38 = mtcVar.d;
                        if (f37 <= f38 + f9) {
                            f37 = f38 - ol.M(4.0f);
                        }
                        float f39 = f36 + f37;
                        float M2 = (this.I2 + mtcVar.f) - ol.M(4.0f);
                        float f40 = this.H2;
                        float f41 = fArr[c];
                        if (f41 >= mtcVar.l - f9) {
                            f41 = mtcVar.d + mtcVar.k + ol.M(4.0f);
                        }
                        canvas2.clipRect(f39, M2, f40 + f41, this.I2 + mtcVar.g + ol.M(4.0f));
                        textPaint.setColor(L3);
                        textPaint.setAlpha((int) (f3 * 255.0f));
                        canvas2.drawText(mtcVar.a, this.H2 + mtcVar.d, this.I2 + mtcVar.e, textPaint);
                        textPaint.setColor(this.N);
                        canvas2.restore();
                        f6 = f11;
                        f7 = f5;
                        f8 = 0.0f;
                    } else {
                        i3 = i4;
                        f12 = f4;
                        f13 = f5;
                        f14 = 0.0f;
                    }
                } else {
                    float f42 = this.H2 + mtcVar3.d;
                    float f43 = this.I2 + mtcVar3.e;
                    float f44 = f + mtcVar3.h;
                    float f45 = f2 + mtcVar3.i;
                    textPaint.setColor((this.A2 || !mtcVar3.q) ? this.N : L3);
                    float f46 = 255.0f * f3 * f5;
                    float f47 = f45 - f43;
                    if (Math.abs(f47) > textPaint.getTextSize() * 1.9f) {
                        f8 = 0.0f;
                        float max3 = Math.max(0.0f, f5 - (2.2f * interpolation));
                        f6 = f11;
                        f7 = f5;
                        float max4 = Math.max(0.0f, Math.min(f7, (interpolation - 0.25f) / 0.55f));
                        if (max3 > 0.0f) {
                            textPaint.setAlpha((int) (max3 * f46));
                            canvas2.drawText(mtcVar3.a, f42, f43, textPaint);
                        }
                        if (max4 > 0.0f) {
                            textPaint.setAlpha((int) (f46 * max4));
                            canvas2.drawText(mtcVar3.a, f44, f45, textPaint);
                        }
                        textPaint.setColor(this.N);
                        mtcVar3.n = f44;
                        mtcVar3.o = f45;
                    } else {
                        f6 = f11;
                        f7 = f5;
                        f8 = 0.0f;
                        float A = ig4.A(f44, f42, interpolation, f42);
                        float f48 = (f47 * interpolation) + f43;
                        textPaint.setAlpha((int) f46);
                        canvas2.drawText(mtcVar3.a, A, f48, textPaint);
                        textPaint.setColor(this.N);
                        mtcVar3.n = A;
                        mtcVar3.o = f48;
                    }
                }
                f13 = f7;
                f14 = f8;
                i3 = i4;
                f11 = f6;
                f12 = f4;
            }
        }
        float f49 = f11;
        float f50 = f12;
        textPaint.setAlpha(ds7.d4);
        float f51 = ol.p;
        while (true) {
            int i8 = this.G2;
            int i9 = this.F2;
            e1bVar = this.R2;
            if (i8 >= i9) {
                break;
            }
            float[] fArr2 = this.E2;
            int i10 = i8 * 3;
            if (fArr2[i10 + 2] > f49) {
                break;
            }
            this.G2 = i8 + 1;
            float f52 = f + fArr2[i10];
            float f53 = f2 + fArr2[i10 + 1];
            RectF rectF2 = this.j0;
            if (f53 >= rectF2.top && f53 <= rectF2.bottom) {
                double d = e1bVar.d() * 3.141592653589793d * 2.0d;
                float d2 = ((e1bVar.d() * 18.0f) + 8.0f) * f51;
                this.R2.i((((float) Math.cos(d)) * d2) + f52, z00.x((float) Math.sin(d), d2, 0.7f, f53), f52, f53, ((e1bVar.d() * f50) + 0.8f) * 0.26f);
            }
        }
        if (f49 >= this.D2) {
            this.z2 = false;
            arrayList.clear();
            e1bVar.R = ol.M(10.0f);
        }
    }

    public final boolean I(mtc mtcVar, boolean z) {
        float M;
        float M2;
        if (z) {
            M = mtcVar.f;
            M2 = mtcVar.g;
        } else {
            M = mtcVar.i - ol.M(14.0f);
            M2 = mtcVar.i + ol.M(4.0f);
        }
        if (M2 >= this.g3 - ol.M(2.0f)) {
            return M <= (Math.max(1.0f, this.h3) + this.g3) + ((float) ol.M(2.0f));
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r6 = ((osa) r6).getBackgroundImage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (r6 != null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        r17 = -16777216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x004b, code lost:
    
        r10 = 8;
        r9 = android.graphics.Bitmap.createBitmap(8, 8, android.graphics.Bitmap.Config.ARGB_8888);
        r11 = new android.graphics.Canvas(r9);
        r12 = new android.graphics.Rect(r6.getBounds());
        r6.setBounds(0, 0, 8, 8);
        r6.draw(r11);
        r6.setBounds(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x006a, code lost:
    
        r11 = 0;
        r6 = 0;
        r13 = 0;
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x006f, code lost:
    
        if (r6 >= r10) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0071, code lost:
    
        r17 = r5;
        r5 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0074, code lost:
    
        if (r5 >= r10) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0076, code lost:
    
        r18 = r9.getPixel(r5, r6);
        r13 = r13 + android.graphics.Color.green(r18);
        r15 = r15 + android.graphics.Color.blue(r18);
        r5 = r5 + 1;
        r11 = r11 + android.graphics.Color.red(r18);
        r10 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b0, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0095, code lost:
    
        r6 = r6 + 1;
        r5 = r17;
        r8 = 0;
        r10 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x009d, code lost:
    
        r17 = r5;
        r9.recycle();
        r8 = android.graphics.Color.rgb((int) (r11 / 64), (int) (r13 / 64), (int) (r15 / 64));
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b2, code lost:
    
        r17 = -16777216;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K() {
        int i;
        int i2;
        int i3 = wtb.d6;
        rtb rtbVar = this.b;
        int v0 = wtb.v0(i3, rtbVar);
        boolean c = gp3.c(v0);
        this.M = c;
        gp3 gp3Var = this.c;
        if (gp3Var.h != c) {
            gp3Var.h = c;
        }
        int i4 = -16777216;
        int v02 = wtb.v0(wtb.Pe, rtbVar) | (-16777216);
        gp3.h(v02);
        j63 j63Var = cp3.J0;
        View view = this;
        while (true) {
            i = 0;
            if (view == null) {
                break;
            } else if (view instanceof osa) {
                break;
            } else {
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
        }
        if (i == 0) {
            i = -6440822;
        }
        gp3Var.g(i, v02);
        this.N = wtb.v0(wtb.Le, rtbVar) | i2;
        boolean z = this.M;
        this.O = z ? lo2.f(0.12f, v02, -1) : cp3.x(v02, v0, z);
        S3 = this.M ? ol.M(7.0f) : 0.0f;
        this.P = wtb.p1(this.M ? 0.18f : 0.14f, this.O);
        L3 = this.O;
        this.d.setColor(this.N);
        int v03 = wtb.v0(wtb.Me, rtbVar);
        TextPaint textPaint = this.e;
        textPaint.setColor(v03);
        this.Q = Color.alpha(textPaint.getColor());
        int v04 = wtb.v0(wtb.G6, rtbVar);
        TextPaint textPaint2 = this.n;
        textPaint2.setColor(v04);
        int color = textPaint2.getColor();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.G.setColorFilter(new PorterDuffColorFilter(color, mode));
        this.x.setColor(v02);
        this.H.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.w.setColor(this.O);
        this.r.setColor(this.M ? -651810255 : -335544321);
        this.s.setColor(this.M ? 654311423 : 335544320);
        gm0 gm0Var = this.I;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        gm0 gm0Var2 = this.J;
        if (gm0Var2 != null) {
            gm0Var2.updateColors();
        }
        this.S0 = null;
        this.N0 = null;
        this.B3 = null;
        this.C3 = null;
        this.h2 = null;
        this.W1 = null;
        textPaint.setShader(null);
        invalidate();
    }

    public final void L() {
        int i;
        int v0;
        int[] iArr;
        if (this.N0 == null) {
            int[] iArr2 = this.c.B;
            boolean z = this.M;
            rtb rtbVar = this.b;
            if (z) {
                i = wtb.Me;
                v0 = gp3.d(wtb.v0(i, rtbVar));
            } else {
                i = wtb.Me;
                v0 = wtb.v0(i, rtbVar);
            }
            int i2 = v0 | (-16777216);
            int e = this.M ? gp3.e(-7359233) : lo2.f(0.55f, iArr2[0], iArr2[4]);
            int e2 = this.M ? gp3.e(-7411982) : lo2.f(0.55f, iArr2[1], iArr2[4]);
            int e3 = this.M ? gp3.e(-4940545) : lo2.f(0.55f, iArr2[2], iArr2[4]);
            if (this.M) {
                int e4 = gp3.e(-7359233);
                int e5 = gp3.e(-5650177);
                iArr = new int[]{lo2.f(0.58f, i2, e4), lo2.f(0.45f, i2, e5), lo2.f(0.58f, i2, e4), lo2.f(0.45f, i2, e5)};
            } else {
                int v02 = wtb.v0(i, rtbVar);
                int alpha = Color.alpha(v02);
                int[] iArr3 = new int[4];
                iArr3[0] = e;
                iArr3[1] = e2;
                iArr3[2] = e3;
                iArr3[3] = e;
                for (int i3 = 0; i3 < 4; i3++) {
                    iArr3[i3] = lo2.o(lo2.f(0.12f, v02 | (-16777216), iArr3[i3]), alpha);
                }
                iArr = iArr3;
            }
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr, (float[]) null, Shader.TileMode.MIRROR);
            this.N0 = linearGradient;
            TextPaint textPaint = this.e;
            textPaint.setShader(linearGradient);
            textPaint.setColor(-1);
            this.Q = ds7.d2;
        }
        float M = ol.M(this.M ? 260.0f : 160.0f);
        Matrix matrix = this.O0;
        matrix.setScale(M, 1.0f);
        matrix.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
        this.N0.setLocalMatrix(matrix);
    }

    public final StaticLayout b(CharSequence charSequence, TextPaint textPaint) {
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, Math.max(1, this.a1)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(false).build();
    }

    public final void c() {
        int v0 = wtb.v0(wtb.Pe, this.b);
        if (v0 != this.n1) {
            this.n1 = v0;
            K();
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        c5d c5dVar = this.a;
        float max = Math.max(0.0f, Math.min(1.0f, c5dVar != null ? c5dVar.w() : 0.0f));
        this.p1 = max;
        if (c5dVar != null) {
            vtc vtcVar = (vtc) c5dVar.e;
            if (vtcVar.Y != null && Math.abs(max - vtcVar.b0) >= 0.002f) {
                vtcVar.b0 = max;
                if (max <= 0.002f) {
                    vtcVar.Y.setLayerType(0, null);
                } else {
                    int round = Math.round((1.0f - max) * 255.0f);
                    Paint paint = new Paint();
                    paint.setColorFilter(new LightingColorFilter(Color.rgb(round, round, round), 0));
                    vtcVar.Y.setLayerType(2, paint);
                }
            }
        }
        if (max <= 0.002f) {
            super.draw(canvas);
            return;
        }
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.draw(canvas);
        canvas.drawColor(Color.argb(Math.round(max * 255.0f), 0, 0, 0), PorterDuff.Mode.SRC_ATOP);
        canvas.restoreToCount(saveLayer);
    }

    public final void e(Canvas canvas, String str, float f) {
        RectF rectF = this.k0;
        float centerY = rectF.centerY();
        float M = rectF.left + ol.M(12.0f);
        int i = (int) M;
        oc ocVar = this.G;
        ocVar.setBounds(i, (int) (centerY - ol.M(12.0f)), ol.M(24.0f) + i, (int) (ol.M(12.0f) + centerY));
        int i2 = (int) (255.0f * f);
        ocVar.setAlpha(i2);
        ocVar.draw(canvas);
        TextPaint textPaint = this.n;
        int alpha = textPaint.getAlpha();
        textPaint.setAlpha(i2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(str, M + ol.M(6.0f) + ol.M(24.0f), wt2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, centerY), textPaint);
        textPaint.setAlpha(alpha);
        boolean isEmpty = this.t1.isEmpty();
        Paint paint = this.u1;
        if (isEmpty) {
            this.t1.moveTo(-ol.O(3.8f), ol.O(1.9f));
            this.t1.lineTo(0.0f, -ol.O(1.9f));
            this.t1.lineTo(ol.O(3.8f), ol.O(1.9f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ol.O(1.75f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        float M2 = (((rectF.right - ol.M(10.0f)) - ol.M(14.0f)) - ol.M(8.0f)) - ol.M(1.0f);
        this.w1 = M2;
        int p1 = wtb.p1(0.14f * f, textPaint.getColor());
        Paint paint2 = this.v1;
        paint2.setColor(p1);
        canvas.drawRect(M2, rectF.centerY() - ol.M(10.0f), M2 + ol.M(1.0f), rectF.centerY() + ol.M(10.0f), paint2);
        paint.setColor(textPaint.getColor());
        paint.setAlpha(i2);
        canvas.save();
        canvas.translate((rectF.right - ol.M(10.0f)) - ol.M(7.0f), rectF.centerY());
        canvas.drawPath(this.t1, paint);
        canvas.restore();
    }

    public final void f(Canvas canvas, float f, float f2, float f3, float f4, long j) {
        if (this.M) {
            LinearGradient linearGradient = this.h2;
            Paint paint = this.l2;
            Paint paint2 = this.k2;
            Paint paint3 = this.m2;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(-1.0f, 0.0f, 1.0f, 0.0f, new int[]{gp3.e(-7447553), gp3.e(-13649665), gp3.e(-13665281)}, (float[]) null, Shader.TileMode.MIRROR);
                this.h2 = linearGradient2;
                paint2.setShader(linearGradient2);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{788529151, 536870911, 234881023, 16777215}, new float[]{0.0f, 0.35f, 0.7f, 1.0f}, tileMode);
                this.i2 = radialGradient;
                paint.setShader(radialGradient);
                LinearGradient linearGradient3 = new LinearGradient(0.0f, -1.0f, 0.0f, 1.0f, new int[]{1090519039, 184549375, 352321535}, new float[]{0.0f, 0.6f, 1.0f}, tileMode);
                this.j2 = linearGradient3;
                paint3.setShader(linearGradient3);
                paint3.setStyle(Paint.Style.STROKE);
            }
            float f5 = (j % 5000) / 5000.0f;
            Matrix matrix = this.o2;
            matrix.setTranslate(4.0f * f5, 0.0f);
            float f6 = 2.6f * f3;
            matrix.postScale(f6, f6);
            matrix.postRotate(35.0f);
            matrix.postTranslate(f, f2);
            this.h2.setLocalMatrix(matrix);
            int i = (int) (255.0f * f4);
            paint2.setAlpha(i);
            canvas.drawCircle(f, f2, f3, paint2);
            float sin = 0.06f * f3 * ((float) Math.sin(f5 * 3.141592653589793d * 2.0d));
            float f7 = 0.62f * f3;
            matrix.setScale(1.35f * f3, f7);
            matrix.postTranslate(f + sin, f2 - f7);
            this.i2.setLocalMatrix(matrix);
            paint.setAlpha(i);
            canvas.drawCircle(f, f2, f3, paint);
            matrix.setScale(f3, f3);
            matrix.postTranslate(f, f2);
            this.j2.setLocalMatrix(matrix);
            paint3.setStrokeWidth(Math.max(1.0f, ol.O(0.8f)));
            paint3.setAlpha(i);
            canvas.drawCircle(f, f2, f3 - ol.O(0.4f), paint3);
        }
    }

    public final void g(Canvas canvas, gm0 gm0Var, RectF rectF, float f) {
        float height = rectF.height() / 2.0f;
        if (gm0Var != null) {
            gm0Var.s(height);
            gm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            gm0Var.setAlpha((int) (f * 255.0f));
            gm0Var.draw(canvas);
            return;
        }
        int i = this.M ? ds7.t3 : ds7.K3;
        Paint paint = this.r;
        paint.setAlpha((int) (i * f));
        canvas.drawRoundRect(rectF, height, height, paint);
    }

    public float getFieldBottomInWindow() {
        if (getVisibility() != 0 || getAlpha() < 0.05f) {
            return Float.NaN;
        }
        RectF rectF = this.j0;
        if (rectF.isEmpty() || getParent() == null) {
            return Float.NaN;
        }
        getLocationInWindow(new int[2]);
        return r1[1] + rectF.bottom;
    }

    public float getMaxTextHeight() {
        return this.t0;
    }

    public String getShownText() {
        return this.P0;
    }

    public final void h(Canvas canvas, RectF rectF, float f) {
        TextPaint textPaint;
        float f2;
        boolean z;
        if (this.R1 == null) {
            this.R1 = getContext().getResources().getDrawable(R.drawable.msg_language).mutate();
        }
        TextPaint textPaint2 = this.n;
        int color = textPaint2.getColor();
        float centerY = rectF.centerY();
        this.R1.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        float f3 = 255.0f * f;
        int i = (int) f3;
        this.R1.setAlpha(i);
        int M = (int) (rectF.left + ol.M(12.0f));
        int M2 = (int) (centerY - ol.M(9.0f));
        this.R1.setBounds(M, M2, ol.M(18.0f) + M, ol.M(18.0f) + M2);
        this.R1.draw(canvas);
        float M4 = (rectF.right - ol.M(13.0f)) - ol.M(4.0f);
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, M4 - ol.M(8.0f), rectF.bottom);
        int alpha = textPaint2.getAlpha();
        float M5 = rectF.left + ol.M(12.0f) + ol.M(18.0f) + ol.M(6.0f);
        boolean z2 = this.B1 == null && this.M1 < 0.99f;
        String str = this.A1;
        TextPaint textPaint3 = this.a2;
        if (z2) {
            f2 = 2.0f;
            if (this.V1 == null) {
                this.V1 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{16777215, -1, 16777215}, (float[]) null, Shader.TileMode.CLAMP);
                textPaint3.setTypeface(textPaint2.getTypeface());
            }
            textPaint3.setTextSize(textPaint2.getTextSize());
            float measureText = textPaint2.measureText(str);
            float M6 = ol.M(36.0f);
            textPaint = textPaint3;
            float min = (Math.min(1.0f, (SystemClock.uptimeMillis() % 2200) / 1100.0f) * ((M6 * 2.0f) + measureText)) + (M5 - M6);
            Matrix matrix = this.Z1;
            matrix.setScale(M6, 1.0f);
            matrix.postTranslate(min - (M6 / 2.0f), 0.0f);
            this.V1.setLocalMatrix(matrix);
            postInvalidateOnAnimation();
        } else {
            textPaint = textPaint3;
            f2 = 2.0f;
        }
        Paint.FontMetrics fontMetrics = textPaint2.getFontMetrics();
        float B = wt2.B(fontMetrics.ascent, fontMetrics.descent, f2, centerY);
        if (z2 && this.M) {
            if (this.W1 == null) {
                int color2 = textPaint2.getColor() | (-16777216);
                int f4 = lo2.f(0.4f, color2, gp3.e(-7359233));
                z = z2;
                this.W1 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{f4, lo2.f(0.28f, color2, gp3.e(-5650177)), f4}, (float[]) null, Shader.TileMode.MIRROR);
            } else {
                z = z2;
            }
            float M7 = ol.M(200.0f);
            Matrix matrix2 = this.X1;
            matrix2.setScale(M7, 1.0f);
            matrix2.postTranslate((((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M7) + M5, 0.0f);
            this.W1.setLocalMatrix(matrix2);
            Typeface typeface = textPaint2.getTypeface();
            TextPaint textPaint4 = this.Y1;
            textPaint4.setTypeface(typeface);
            textPaint4.setTextSize(textPaint2.getTextSize());
            textPaint4.setShader(this.W1);
            textPaint4.setAlpha((int) ((1.0f - this.M1) * 0.62f * f3));
            canvas.drawText(str, M5, B, textPaint4);
            float f5 = this.M1;
            if (f5 > 0.01f && this.B1 != null) {
                textPaint2.setAlpha((int) (f5 * f3));
                canvas.drawText(this.F1, M5, B, textPaint2);
            }
        } else {
            z = z2;
            textPaint2.setAlpha((int) ttb.z(this.M1, 0.5f, 0.5f, f3));
            String str2 = this.F1;
            if (str2 == null) {
                str2 = str;
            }
            canvas.drawText(str2, M5, B, textPaint2);
        }
        if (z && SystemClock.uptimeMillis() % 2200 < 1100) {
            TextPaint textPaint5 = textPaint;
            textPaint5.setShader(this.V1);
            textPaint5.setAlpha((int) ((1.0f - this.M1) * f3 * 0.55f));
            canvas.drawText(str, M5, B, textPaint5);
        }
        textPaint2.setAlpha(alpha);
        canvas.restore();
        boolean isEmpty = this.t1.isEmpty();
        Paint paint = this.u1;
        if (isEmpty) {
            this.t1.moveTo(-ol.O(3.8f), ol.O(1.9f));
            this.t1.lineTo(0.0f, -ol.O(1.9f));
            this.t1.lineTo(ol.O(3.8f), ol.O(1.9f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(ol.O(1.75f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        paint.setColor(color);
        paint.setAlpha(i);
        canvas.save();
        canvas.translate(M4, centerY);
        canvas.drawPath(this.t1, paint);
        canvas.restore();
    }

    public final void i(float f, float f2, Canvas canvas, boolean z) {
        float f3;
        float f4;
        float f5;
        this.M1 = a(this.M1, this.B1 != null ? 1.0f : 0.0f, f2, 0.09f);
        this.F1 = this.B1;
        String str = this.E1;
        int i = this.U1;
        RectF rectF = this.j0;
        TextPaint textPaint = this.n;
        if (str != null) {
            f3 = 6.0f;
            f4 = 22.0f;
            if (textPaint.measureText(this.B1) + ol.M(6.0f) + ol.M(18.0f) + ol.M(12.0f) + ol.M(8.0f) + ol.M(8.0f) + ol.M(13.0f) > (rectF.right - (((rectF.left + ol.M(2.0f)) + i) + ol.M(8.0f))) - ((this.T || !z) ? 0.0f : (textPaint.measureText(of6.M0(2131745355, null)) + (ol.M(8.0f) + (ol.M(22.0f) + (ol.M(12.0f) + ol.M(8.0f))))) + ol.M(16.0f))) {
                this.F1 = this.E1;
            }
        } else {
            f3 = 6.0f;
            f4 = 22.0f;
        }
        String str2 = this.F1;
        if (str2 == null) {
            str2 = this.A1;
        }
        float measureText = textPaint.measureText(str2);
        float f6 = this.L1;
        if (f6 > 0.0f) {
            measureText = a(f6, measureText, f2, 0.11f);
        }
        this.L1 = measureText;
        float M = ol.M(36.0f);
        float M2 = rectF.top - ol.M(8.0f);
        float f7 = this.G1;
        float B = ttb.B(f7, 2.0f, 3.0f, f7 * f7);
        int color = textPaint.getColor();
        float M4 = rectF.left + ol.M(2.0f);
        float f8 = M2 - M;
        float f9 = i + M4;
        RectF rectF2 = this.P1;
        rectF2.set(M4, f8, f9, M2);
        gm0 gm0Var = this.c2;
        c5d c5dVar = this.a;
        if (gm0Var == null) {
            this.c2 = c5dVar.d(this);
        }
        canvas.save();
        float f10 = 1.0f - B;
        canvas.translate(0.0f, ol.M(f3) * f10);
        float f11 = (B * 0.1f) + 0.9f;
        float B2 = ttb.B(this.I1, 0.06f, 1.0f, f11);
        canvas.scale(B2, B2, rectF2.centerX(), rectF2.centerY());
        g(canvas, this.c2, rectF2, f);
        Drawable drawable = this.S1;
        if (drawable == null) {
            drawable = getContext().getResources().getDrawable(R.drawable.msg_settings).mutate();
            this.S1 = drawable;
        }
        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        this.S1.setAlpha((int) (f * 255.0f));
        int centerX = (int) rectF2.centerX();
        int centerY = (int) rectF2.centerY();
        int M5 = ol.M(18.5f);
        float f12 = M5 / 2.0f;
        float f13 = centerX - f12;
        float f14 = centerY - f12;
        this.S1.setBounds(Math.round(f13), Math.round(f14), Math.round(f13) + M5, Math.round(f14) + M5);
        float O = ol.O(0.05f);
        int i2 = 0;
        while (i2 < 4) {
            canvas.save();
            canvas.translate(i2 == 0 ? -O : i2 == 1 ? O : 0.0f, i2 == 2 ? -O : i2 == 3 ? O : 0.0f);
            this.S1.draw(canvas);
            canvas.restore();
            i2++;
        }
        canvas.restore();
        float M6 = rectF2.right + ol.M(8.0f);
        float s = s() + M6;
        RectF rectF3 = this.O1;
        rectF3.set(M6, f8, s, M2);
        if (this.N1) {
            s = rectF2.right;
        } else if (this.q1) {
            s = Math.max(s, this.r1.right);
        }
        float max = Math.max(0.0f, 1.0f - (this.a0 * 2.0f));
        if (max < 0.01f && !this.N1) {
            rectF3.setEmpty();
        }
        if (!this.q1 || this.N1) {
            f5 = 0.01f;
            if (!this.N1 && max >= 0.01f) {
                float f15 = f * max;
                if (this.b2 == null) {
                    this.b2 = c5dVar.d(this);
                }
                canvas.save();
                canvas.translate(0.0f, ol.M(f3) * f10);
                float B3 = ttb.B(this.H1, 0.04f, 1.0f, f11);
                canvas.scale(B3, B3, rectF3.left + ol.M(18.0f), rectF3.bottom);
                if (!this.m1) {
                    g(canvas, this.b2, rectF3, f15);
                    h(canvas, rectF3, f15);
                }
                canvas.restore();
            }
        } else {
            f5 = 0.01f;
            float x = cq1.x(this.a0, 0.5f, 1.0f, 0.0f);
            if (x > 0.0f) {
                canvas.save();
                canvas.clipPath(this.s1);
                h(canvas, rectF3, ttb.B(x, 2.0f, 3.0f, f * x * x));
                canvas.restore();
            }
        }
        float a = a(this.K1, (this.T || !z) ? 0.0f : 1.0f, f2, 0.06f);
        this.K1 = a;
        RectF rectF4 = this.Q1;
        if (a <= f5) {
            rectF4.setEmpty();
            return;
        }
        String M0 = of6.M0(2131745355, null);
        float M7 = s + ol.M(8.0f);
        rectF4.set(M7, f8, textPaint.measureText(M0) + ol.M(12.0f) + M7 + ol.M(f4) + ol.M(8.0f) + ol.M(16.0f), M2);
        if (this.d2 == null) {
            this.d2 = c5dVar.d(this);
        }
        float f16 = this.K1;
        float B4 = ttb.B(f16, 2.0f, 3.0f, f16 * f16);
        float f17 = f16 * f * max;
        canvas.save();
        float B5 = ttb.B(this.J1, 0.04f, 1.0f, (B4 * 0.4f) + 0.6f);
        canvas.scale(B5, B5, rectF4.left, rectF4.centerY());
        g(canvas, this.d2, rectF4, f17);
        Drawable drawable2 = this.T1;
        if (drawable2 == null) {
            drawable2 = getContext().getResources().getDrawable(R.drawable.voice_field_send_text).mutate();
            this.T1 = drawable2;
        }
        drawable2.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        int i3 = (int) (f17 * 255.0f);
        this.T1.setAlpha(i3);
        int M8 = (int) (rectF4.left + ol.M(12.0f));
        int centerY2 = (int) (rectF4.centerY() - ol.M(11.0f));
        this.T1.setBounds(M8, centerY2, ol.M(f4) + M8, ol.M(f4) + centerY2);
        this.T1.draw(canvas);
        int alpha = textPaint.getAlpha();
        textPaint.setAlpha(i3);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(M0, rectF4.left + ol.M(12.0f) + ol.M(f4) + ol.M(8.0f), wt2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rectF4.centerY()), textPaint);
        textPaint.setAlpha(alpha);
        canvas.restore();
    }

    public final void j(Canvas canvas, float f) {
        float f2;
        float f3;
        float M;
        float f4 = this.a0;
        float M2 = ol.M(36.0f);
        String M0 = of6.M0(this.q2 ? 2131744965 : 2131744966, null);
        float m = m();
        RectF rectF = this.j0;
        float M4 = rectF.left + ol.M(2.0f);
        float M5 = rectF.top - ol.M(8.0f);
        c5d c5dVar = this.a;
        boolean z = c5dVar.z();
        int i = this.U1;
        if (z) {
            float M6 = i + M4 + ol.M(8.0f);
            f2 = 2.0f;
            if (m() + ((!this.r2 || this.q2) ? 0 : ol.M(36.0f) + ol.M(6.0f)) + M6 <= rectF.right - ol.M(56.0f)) {
                M4 = M6;
                M = 0.0f;
            } else {
                M = ol.M(8.0f) + M2;
            }
            if (Float.isNaN(this.y1)) {
                this.y1 = M4;
                this.z1 = M;
            } else if (this.T) {
                this.y1 = a(this.y1, M4, 0.016f, 0.07f);
                this.z1 = a(this.z1, M, 0.016f, 0.07f);
                if (Math.abs(this.y1 - M4) > 0.5f || Math.abs(this.z1 - M) > 0.5f) {
                    postInvalidateOnAnimation();
                }
            }
            if (this.a0 < 0.01f) {
                this.y1 = Float.NaN;
            }
            if (!Float.isNaN(this.y1)) {
                M4 = this.y1;
            }
            if (!Float.isNaN(this.y1)) {
                M = this.z1;
            }
            M5 -= M;
        } else {
            f2 = 2.0f;
        }
        RectF rectF2 = this.k0;
        rectF2.set(M4, M5 - M2, M4 + m, M5);
        if (!c5dVar.z() || this.N1 || this.m1) {
            f3 = 0.04f;
        } else {
            f3 = 0.04f;
            if (Math.abs(rectF2.left - (((rectF.left + ol.M(f2)) + i) + ol.M(8.0f))) < 1.0f && Math.abs(M5 - (rectF.top - ol.M(8.0f))) < 1.0f) {
                this.q1 = true;
                float B = ttb.B(f4, f2, 3.0f, f4 * f4);
                float f5 = rectF2.left;
                float f6 = rectF2.top;
                float s = ((m - s()) * B) + s() + f5;
                float f7 = rectF2.bottom;
                RectF rectF3 = this.r1;
                rectF3.set(f5, f6, s, f7);
                float f8 = 1.0f - (this.d0 * 0.04f);
                canvas.save();
                canvas.scale(f8, f8, rectF2.left + ol.M(18.0f), rectF2.bottom);
                gm0 gm0Var = this.J;
                if (gm0Var == null) {
                    gm0Var = c5dVar.d(this);
                    this.J = gm0Var;
                }
                g(canvas, gm0Var, rectF3, f);
                float max = Math.max(0.0f, Math.min(1.0f, (f4 - 0.35f) / 0.55f));
                if (max > 0.0f) {
                    canvas.save();
                    this.s1.rewind();
                    this.s1.addRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.s1);
                    e(canvas, M0, ttb.B(max, 2.0f, 3.0f, f * max * max));
                    canvas.restore();
                }
                canvas.restore();
                return;
            }
        }
        float f9 = 1.0f - f4;
        float pow = 1.0f - ((float) Math.pow(f9, 3.0d));
        float min = 1.0f - Math.min(1.0f, f4 / 0.55f);
        float sin = ((((float) Math.sin(Math.min(1.0f, f4 / 0.8f) * 3.141592653589793d)) * 0.07f * f9) + ((1.0f - (min * min)) * 0.38f) + 0.62f) * M2;
        float f10 = M2 * 0.62f;
        float max2 = Math.max(sin, ((rectF2.width() - f10) * pow) + f10);
        float min2 = Math.min(1.0f, f4 * 3.0f) * f;
        float max3 = Math.max(0.0f, Math.min(1.0f, (f4 - 0.62f) / 0.38f)) * f;
        boolean z2 = this.T;
        RectF rectF4 = this.m0;
        if (z2) {
            float f11 = rectF2.left;
            float f12 = rectF2.bottom;
            rectF4.set(f11, f12 - sin, max2 + f11, f12);
        } else {
            float width = rectF2.width();
            float B2 = ttb.B(f4, 2.0f, 3.0f, f4 * f4);
            float f13 = f * B2;
            float f14 = (B2 * 0.1f) + 0.9f;
            float centerX = rectF2.centerX();
            float centerY = rectF2.centerY();
            float f15 = (width * f14) / 2.0f;
            float f16 = (M2 * f14) / 2.0f;
            rectF4.set(centerX - f15, centerY - f16, centerX + f15, centerY + f16);
            min2 = f13;
            max3 = min2;
        }
        float f17 = 1.0f - (this.d0 * f3);
        canvas.save();
        canvas.scale(f17, f17, rectF2.left + ol.M(18.0f), rectF2.bottom);
        float height = rectF4.height() / 2.0f;
        if (this.J != null) {
            if (Math.abs(this.L - height) > 0.5f) {
                this.L = height;
                this.J.s(height);
            }
            this.J.setBounds((int) rectF4.left, (int) rectF4.top, (int) rectF4.right, (int) rectF4.bottom);
            this.J.setAlpha((int) (min2 * 255.0f));
            this.J.draw(canvas);
        } else {
            int i2 = this.M ? ds7.t3 : ds7.K3;
            Paint paint = this.r;
            paint.setAlpha((int) (i2 * min2));
            canvas.drawRoundRect(rectF4, height, height, paint);
            int i3 = this.M ? 38 : 20;
            Paint paint2 = this.s;
            paint2.setAlpha((int) (i3 * min2));
            canvas.drawRoundRect(rectF4, height, height, paint2);
        }
        if (max3 > 0.0f) {
            e(canvas, M0, max3);
        }
        canvas.restore();
    }

    public final void k(Canvas canvas, float f) {
        float a = a(this.u2, (!this.r2 || this.q2) ? 0.0f : 1.0f, 0.016f, 0.06f);
        this.u2 = a;
        RectF rectF = this.w2;
        if (a < 0.01f) {
            rectF.setEmpty();
            return;
        }
        Drawable drawable = this.x2;
        c5d c5dVar = this.a;
        if (drawable == null) {
            this.x2 = getContext().getResources().getDrawable(R.drawable.chats_undo).mutate();
            gm0 d = c5dVar.d(this);
            this.y2 = d;
            if (d != null) {
                d.s(ol.M(18.0f));
            }
        }
        float M = ol.M(36.0f);
        RectF rectF2 = this.k0;
        rectF.set(rectF2.right + ol.M(6.0f), rectF2.top, rectF2.right + ol.M(6.0f) + M, rectF2.top + M);
        float max = Math.max(0.0f, Math.min(1.0f, (this.a0 - 0.62f) / 0.38f));
        float f2 = this.u2;
        float f3 = f * f2 * max;
        if (f3 >= 0.01f) {
            float x = (1.0f - (this.v2 * 0.06f)) * z00.x(f2, 0.3f, max, 0.7f);
            canvas.save();
            canvas.scale(x, x, rectF.centerX(), rectF.centerY());
            gm0 gm0Var = this.y2;
            if (gm0Var != null) {
                gm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.y2.setAlpha((int) (255.0f * f3));
                this.y2.draw(canvas);
            } else {
                int i = this.M ? ds7.t3 : ds7.K3;
                Paint paint = this.r;
                paint.setAlpha((int) (i * f3));
                float f4 = M / 2.0f;
                canvas.drawRoundRect(rectF, f4, f4, paint);
            }
            ((vtc) c5dVar.e).b.getClass();
            this.x2.setColorFilter(new PorterDuffColorFilter((-16777216) | this.n.getColor(), PorterDuff.Mode.SRC_IN));
            float M2 = ol.M(24.0f) / 2.0f;
            this.x2.setBounds((int) (rectF.centerX() - M2), (int) (rectF.centerY() - M2), (int) (rectF.centerX() + M2), (int) (rectF.centerY() + M2));
            this.x2.setAlpha((int) (Color.alpha(r0) * f3));
            this.x2.draw(canvas);
            canvas.restore();
            float f5 = this.u2;
            if (f5 <= 0.01f || f5 >= 0.99f) {
                return;
            }
            postInvalidateOnAnimation();
        }
    }

    public final void l(Canvas canvas, float f, float f2, float f3, float f4, long j) {
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.n2;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(ol.O(2.0f));
        paint.setColor(-1);
        paint.setAlpha((int) (f3 * 255.0f));
        float z = ttb.z(f4, 0.3f, 0.7f, ol.O(8.5f));
        RectF rectF = this.p2;
        rectF.set(f - z, f2 - z, f + z, f2 + z);
        long j2 = j - this.g2;
        float f5 = ((j2 % 1400) / 1400.0f) * 2.0f;
        float min = Math.min(1.0f, f5);
        float B = ttb.B(min, 2.0f, 3.0f, min * min);
        float max = Math.max(0.0f, f5 - 1.0f);
        float f6 = ((j2 / 1400) % 18) * 220.0f;
        float B2 = (ttb.B(max, 2.0f, 3.0f, max * max) * 220.0f) + f6;
        canvas.drawArc(rectF, (((((j2 % 6000) / 6000.0f) * 360.0f) * 5.0f) + B2) % 360.0f, (((B * 220.0f) + f6) + 30.0f) - B2, false, paint);
    }

    public final float m() {
        return this.n.measureText(of6.M0(this.q2 ? 2131744965 : 2131744966, null)) + ol.M(6.0f) + ol.M(24.0f) + ol.M(12.0f) + ol.M(12.0f) + ol.M(1.0f) + ol.M(8.0f) + ol.M(14.0f) + ol.M(10.0f);
    }

    public final boolean n() {
        long uptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList = this.d1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (uptimeMillis - ((ltc) obj).c < 1520) {
                return true;
            }
        }
        return false;
    }

    public final void o(mtc mtcVar, ArrayList arrayList, int i) {
        if (arrayList == null || i >= arrayList.size()) {
            return;
        }
        float[] fArr = (float[]) arrayList.get(i);
        if (Float.isNaN(fArr[0])) {
            return;
        }
        float f = fArr[1] - this.f3;
        float f2 = mtcVar.e;
        float f3 = f - f2;
        mtcVar.d = fArr[0] - this.e3;
        mtcVar.e = f2 + f3;
        mtcVar.f += f3;
        mtcVar.g += f3;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x03a4, code lost:
    
        if ((r8 - r72.c1) >= 34) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0f27, code lost:
    
        if (java.lang.Math.abs(r15.i1 - (r15.j1 ? 1.0f : 0.0f)) <= 0.01f) goto L548;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0f6d, code lost:
    
        if (java.lang.Math.abs(r15.K1 - ((r15.T || !r10) ? 0.0f : 1.0f)) <= 0.01f) goto L571;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x07ec  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0a5d  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0a8c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0ade  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0b2a  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0bff  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0c06  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0c54 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0c6e  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0dbe  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0ddf  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0df0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0e12  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0e2d  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0e42  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0e54  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0e64  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0eb9  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0f16  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0f5a  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0e9f  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0e57  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0e45  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0e33  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0de2  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0dd4  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0db1  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0c33  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0c3f  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0c42  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0be4  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x097b  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0458  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        long j;
        int i;
        int i2;
        float f;
        float f2;
        float f3;
        float f4;
        float a;
        TextPaint textPaint;
        float f5;
        float w;
        float max;
        float max2;
        float f6;
        Canvas canvas2;
        float f7;
        float f8;
        boolean z;
        TextPaint textPaint2;
        float f9;
        c5d c5dVar;
        RectF rectF;
        float f10;
        float f11;
        float f12;
        long j2;
        ArrayList arrayList;
        ntc ntcVar;
        ArrayList arrayList2;
        float f13;
        float f14;
        boolean z2;
        RectF rectF2;
        c5d c5dVar2;
        long j3;
        e1b e1bVar;
        boolean z3;
        boolean z4;
        float f15;
        c5d c5dVar3;
        float f16;
        float f17;
        float f18;
        RectF rectF3;
        float f19;
        ntc ntcVar2;
        float f20;
        float f21;
        long j4;
        float f22;
        float f23;
        int i3;
        float f24;
        float f25;
        float f26;
        int i4;
        float f27;
        float f28;
        float f29;
        Canvas canvas3;
        float f30;
        RectF rectF4;
        Canvas canvas4;
        float f31;
        float f32;
        int i5;
        StaticLayout staticLayout;
        float M;
        float f33;
        float M2;
        float f34;
        float f35;
        float f36;
        Canvas canvas5;
        RectF rectF5;
        ArrayList arrayList3;
        float f37;
        int save;
        float a2;
        float interpolation;
        c();
        long uptimeMillis = SystemClock.uptimeMillis();
        float min = this.g0 == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis - r2) / 1000.0f);
        this.g0 = uptimeMillis;
        P3 = uptimeMillis;
        Q3 = this.O;
        R3 = this.N;
        boolean z5 = this.R;
        float f38 = this.W;
        float z6 = z5 ? my6.z(min, 0.3f, f38, 1.0f) : cq1.x(min, 0.26f, f38, 0.0f);
        this.W = z6;
        boolean z7 = this.R;
        c5d c5dVar4 = this.a;
        byte b = 0;
        if (!z7 && z6 <= 0.0f) {
            c5dVar4.H(Float.NaN, 0.0f);
            this.g0 = 0L;
            this.n0 = false;
            post(new jtc(this, b));
            return;
        }
        boolean z8 = this.T;
        float f39 = this.a0;
        this.a0 = z8 ? my6.z(min, 0.32f, f39, 1.0f) : cq1.x(min, 0.2f, f39, 0.0f);
        this.b0 = a(this.b0, (this.S && this.R) ? 1.0f : 0.0f, min, 0.14f);
        float f40 = this.q2 ? 0.55f : this.U;
        float f41 = this.V;
        this.V = a(f41, f40, min, f40 > f41 ? 0.12f : 0.4f);
        this.c0 = a(this.c0, this.f0 == 0 ? 1.0f : 0.0f, min, 0.05f);
        float f42 = this.d0;
        int i6 = this.f0;
        this.d0 = a(f42, (i6 == 1 || i6 == 4) ? 1.0f : 0.0f, min, 0.05f);
        this.v2 = a(this.v2, this.f0 == 5 ? 1.0f : 0.0f, min, 0.05f);
        this.e0 = a(this.e0, this.f0 == 2 ? 1.0f : 0.0f, min, 0.05f);
        boolean z9 = c5dVar4.s() >= 0.0f;
        float M4 = ol.M(16.0f);
        boolean z10 = this.T;
        float f43 = K3;
        float M5 = M4 + ((!z10 || (!z9 && this.P0.isEmpty())) ? 0.0f : (((J3 * 2.0f) + f43) + ol.M(8.0f)) - ol.M(16.0f));
        boolean z11 = this.T;
        RectF rectF6 = this.i0;
        boolean v = c5dVar4.v(rectF6, z11);
        boolean z12 = this.n0;
        if (v) {
            if (!z12) {
                float f44 = rectF6.left;
                this.y0 = f44;
                this.o0 = f44;
                float f45 = rectF6.right;
                this.z0 = f45;
                this.p0 = f45;
                this.q0 = rectF6.bottom;
                this.A0 = M5;
                this.u0 = M5;
                this.B0 = 0L;
            }
            if (Math.abs(rectF6.left - this.y0) > 1.0f || Math.abs(rectF6.right - this.z0) > 1.0f || Math.abs(M5 - this.A0) > 1.0f) {
                this.v0 = this.o0;
                this.w0 = this.p0;
                this.x0 = this.u0;
                this.y0 = rectF6.left;
                this.z0 = rectF6.right;
                this.A0 = M5;
                this.B0 = uptimeMillis;
            }
            j = 0;
            float min2 = this.B0 == 0 ? 1.0f : Math.min(1.0f, (uptimeMillis - r10) / 320.0f);
            float pow = 1.0f - ((float) Math.pow(1.0f - min2, 3.0d));
            float f46 = this.v0;
            float f47 = this.y0;
            this.o0 = ig4.A(f47, f46, pow, f46);
            float f48 = this.w0;
            float f49 = this.z0;
            this.p0 = ig4.A(f49, f48, pow, f48);
            float f50 = this.x0;
            float f51 = this.A0;
            this.u0 = ig4.A(f51, f50, pow, f50);
            if (min2 >= 1.0f) {
                this.o0 = f47;
                this.p0 = f49;
                this.u0 = f51;
            }
            this.o1 = Math.abs(rectF6.bottom - this.q0) > 0.5f;
            this.q0 = rectF6.bottom;
        } else {
            j = 0;
            if (!z12) {
                postInvalidateOnAnimation();
                return;
            }
        }
        float x = c5dVar4.x();
        TextPaint textPaint3 = this.d;
        float abs = Math.abs(textPaint3.getTextSize() - x);
        TextPaint textPaint4 = this.e;
        if (abs > 0.5f) {
            textPaint3.setTextSize(x);
            textPaint4.setTextSize(x);
            this.S0 = null;
            this.a1 = 0;
        }
        boolean z13 = c5dVar4.s() >= 0.0f;
        boolean z14 = z13 || !this.P0.isEmpty();
        float f52 = this.a0;
        float B = ttb.B(f52, 2.0f, 3.0f, f52 * f52);
        float M6 = ol.M(16.0f);
        float f53 = this.u0;
        float f54 = ((this.z0 - this.y0) - M6) - this.A0;
        boolean z15 = z14;
        long j5 = this.B0;
        boolean z16 = j5 == j || uptimeMillis - j5 >= 320;
        if (!this.T && z16 && uptimeMillis - this.D0 > 250) {
            this.C0 = f54;
        }
        float M7 = ol.M(40.0f);
        float f55 = this.C0;
        if (f55 > 0.0f) {
            f54 = Math.min(f55, f54 + (this.T ? 0 : ol.M(400.0f)));
        }
        int max3 = (int) Math.max(M7, f54);
        if (Math.abs(max3 - this.a1) > 1) {
            this.a1 = max3;
            this.S0 = null;
            C();
        }
        StaticLayout staticLayout2 = this.S0;
        TextPaint textPaint5 = this.f;
        if (staticLayout2 == null) {
            this.S0 = b(of6.L0(2131744954), textPaint4);
            i2 = -16777216;
            int v0 = wtb.v0(wtb.Me, this.b);
            textPaint5.setTextSize(textPaint4.getTextSize());
            if (this.M) {
                i = 2131744954;
                v0 = lo2.f(0.3f, gp3.d(v0) | (-16777216), gp3.e(-7359233));
            } else {
                i = 2131744954;
            }
            textPaint5.setColor(v0);
            this.h = Color.alpha(textPaint5.getColor());
            this.T0 = b(of6.L0(2131744948), textPaint5);
        } else {
            i = 2131744954;
            i2 = -16777216;
        }
        float height = this.S0.getHeight();
        float f56 = height * 6.0f;
        this.t0 = f56;
        float f57 = cq1.f(ol.M(44.0f), height, 2.0f, ol.M(6.0f));
        float s = c5dVar4.s();
        if (s >= 0.0f) {
            f = Math.max(height, s);
        } else {
            f = this.Q0 != null ? r2.getHeight() : height;
        }
        float min3 = Math.min(f, f56);
        float f58 = f;
        float max4 = Math.max(ol.M(44.0f), (f57 * 2.0f) + min3);
        if (this.n0) {
            float f59 = this.F0;
            if (f59 >= 0.0f) {
                if (Math.abs(max4 - f59) > 0.5f) {
                    if (Math.abs(max4 - this.b1) > 0.5f) {
                        this.b1 = max4;
                        this.c1 = uptimeMillis;
                    }
                    boolean z17 = this.T2;
                    boolean z18 = (z17 || this.z2) ? z17 : z17;
                    this.E0 = this.r0;
                    this.F0 = max4;
                    this.G0 = z18 ? Math.max(uptimeMillis, this.V2) : this.z2 ? this.C2 : uptimeMillis;
                    this.B2 = !this.T2 && this.z2;
                    this.b1 = -1.0f;
                } else {
                    this.b1 = -1.0f;
                }
                if (this.F0 < 0.0f) {
                    f2 = M6;
                    f3 = f53;
                    float w2 = my6.w(uptimeMillis - this.G0, this.T2 ? this.W2 : 320L, 1.0f, 0.0f);
                    if (this.B2) {
                        float f60 = (uptimeMillis - this.G0) / 1000.0f;
                        interpolation = this.O2.getInterpolation(Math.max(0.0f, Math.min(1.0f, (f60 - 0.08f) / 0.4f)));
                        if (f60 >= 0.48000002f) {
                            this.B2 = false;
                        }
                    } else {
                        interpolation = this.T2 ? U3.getInterpolation(w2) : 1.0f - ((float) Math.pow(1.0f - w2, 3.0d));
                    }
                    float f61 = this.E0;
                    this.r0 = ig4.A(this.F0, f61, interpolation, f61);
                } else {
                    f2 = M6;
                    f3 = f53;
                }
                this.n0 = true;
                this.K0 = Math.max(0.0f, f58 - min3);
                if (!Float.isNaN(this.H0) && !this.L0 && this.H0 >= this.K0 - ol.M(4.0f)) {
                    this.H0 = Float.NaN;
                }
                boolean isNaN = Float.isNaN(this.H0);
                float f62 = this.K0;
                float max5 = !isNaN ? f62 : Math.max(0.0f, Math.min(f62, this.H0));
                if (this.L0) {
                    f4 = min;
                    a = a(this.s0, max5, f4, 0.12f);
                } else {
                    a = max5;
                    f4 = min;
                }
                this.s0 = a;
                float f63 = this.o0;
                float f64 = this.q0;
                float f65 = f64 - this.r0;
                float f66 = max5;
                float f67 = this.p0;
                RectF rectF7 = this.j0;
                rectF7.set(f63, f65, f67, f64);
                float min4 = Math.min(ol.M(22.0f), this.r0 / 2.0f);
                float f68 = this.W;
                float B2 = ttb.B(f68, 2.0f, 3.0f, f68 * f68);
                this.E3 = a(this.E3, (this.R || !c5dVar4.C()) ? 0.0f : 1.0f, f4, 0.04f);
                float f69 = !this.R ? B2 : B2 * B2;
                canvas.save();
                float B3 = ttb.B(this.e0, 0.015f, 1.0f, (B2 * 0.06f) + 0.94f);
                if (this.R) {
                    canvas.scale((B2 * 0.08f) + 0.92f, (0.65f * B2) + 0.35f, rectF7.centerX(), rectF7.bottom);
                } else {
                    canvas.translate(0.0f, (1.0f - B2) * ol.M(10.0f));
                    canvas.scale(B3, B3, rectF7.left + ol.M(24.0f), rectF7.bottom);
                }
                if (this.I == null) {
                    if (Math.abs(this.K - min4) > 0.5f) {
                        this.K = min4;
                        this.I.s(min4);
                    }
                    f5 = 255.0f;
                    textPaint = textPaint4;
                    this.I.setBounds((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
                    this.I.setAlpha((int) (f69 * 255.0f));
                    this.I.draw(canvas);
                } else {
                    textPaint = textPaint4;
                    f5 = 255.0f;
                    int i7 = this.M ? ds7.t3 : ds7.K3;
                    Paint paint = this.r;
                    paint.setAlpha((int) (i7 * f69));
                    canvas.drawRoundRect(rectF7, min4, min4, paint);
                    int i8 = this.M ? 38 : 20;
                    Paint paint2 = this.s;
                    paint2.setAlpha((int) (i8 * f69));
                    canvas.drawRoundRect(rectF7, min4, min4, paint2);
                }
                this.t2 = a(this.t2, !this.q2 ? 1.0f : 0.0f, f4, 0.12f);
                if (!this.T2 || this.U2) {
                    long j6 = this.V2 + ((long) (this.W2 * 0.87f));
                    w = my6.w(uptimeMillis - j6, 580.0f, 1.0f, 0.0f);
                    float f70 = this.X2;
                    max = uptimeMillis >= j6 ? Math.max(f70, Math.min(1.0f, (f4 / 0.12f) + f70)) : Math.min(f70, 1.0f - T3.getInterpolation(w));
                    this.X2 = max;
                    if (w >= 1.0f) {
                        this.X2 = 0.0f;
                        this.U2 = false;
                        max = 0.0f;
                    }
                } else {
                    max = a(this.X2, 0.0f, f4, 0.18f);
                    this.X2 = max;
                }
                max2 = Math.max(this.b0, Math.max(this.t2, max) * 0.85f) * f69;
                if (!this.M || this.b0 >= 0.5f) {
                    if (!this.T2) {
                        float A = A(uptimeMillis);
                        this.U2 = true;
                        f6 = A;
                    } else if (this.U2) {
                        f6 = 1.0f;
                    }
                    if (max2 > 0.002f) {
                        gp3 gp3Var = this.c;
                        gp3Var.i();
                        f8 = 0.002f;
                        gp3Var.H = my6.B(1.0f, this.b0, Math.max(this.t2, this.X2), 1.0f);
                        f7 = f4;
                        f10 = 1.0f;
                        z = z15;
                        textPaint2 = textPaint5;
                        f9 = B;
                        c5dVar = c5dVar4;
                        rectF = rectF6;
                        f11 = min3;
                        f12 = max4;
                        j2 = uptimeMillis;
                        this.c.b(min4, max2, f6, this.V, canvas, rectF7);
                        canvas2 = canvas;
                    } else {
                        canvas2 = canvas;
                        f7 = f4;
                        f8 = 0.002f;
                        z = z15;
                        textPaint2 = textPaint5;
                        f9 = B;
                        c5dVar = c5dVar4;
                        rectF = rectF6;
                        f10 = 1.0f;
                        f11 = min3;
                        f12 = max4;
                        j2 = uptimeMillis;
                    }
                    float f71 = rectF7.left + f2;
                    c5dVar.J(f71, rectF7.top + f57, Math.min(rectF7.right - f3, this.a1 + f71), rectF7.bottom - f57);
                    arrayList = this.g1;
                    if (!z13 || this.G3) {
                        ntcVar = this;
                        arrayList2 = arrayList;
                        f13 = f12;
                        f14 = f69;
                        z2 = z13;
                        rectF2 = rectF7;
                        c5dVar2 = c5dVar;
                        j3 = j2;
                    } else {
                        canvas2.save();
                        canvas2.clipRect(rectF7.left, rectF7.top + ol.M(2.0f), rectF7.right, rectF7.bottom - ol.M(2.0f));
                        float f72 = this.K0;
                        float f73 = this.s0;
                        float f74 = f72 - f73;
                        boolean z19 = f73 > f10 || f74 > f10;
                        if (z19) {
                            arrayList2 = arrayList;
                            f13 = f12;
                            i3 = canvas2.saveLayer(rectF7.left, rectF7.top, rectF7.right, rectF7.bottom, null);
                        } else {
                            arrayList2 = arrayList;
                            f13 = f12;
                            i3 = -1;
                        }
                        float f75 = rectF7.left + f2;
                        float f76 = rectF7.top + f57;
                        float f77 = this.s0;
                        float f78 = f76 - f77;
                        this.e3 = f75;
                        this.f3 = f78;
                        this.g3 = f77;
                        this.h3 = f11;
                        if (this.R0 != null) {
                            f24 = f10;
                            f25 = Math.min(f24, (j2 - this.Z0) / 220.0f);
                        } else {
                            f24 = f10;
                            f25 = f24;
                        }
                        if (this.R0 != null && f25 >= f24) {
                            this.R0 = null;
                            this.e1 = false;
                        }
                        boolean z20 = (this.R0 == null || this.e1) ? false : true;
                        if (z20 && f25 < 0.5f) {
                            float B4 = ttb.B(f25, 2.0f, 1.0f, f69);
                            if (B4 > 0.005f) {
                                f28 = f11;
                                f30 = f25;
                                f27 = f78;
                                i4 = i3;
                                f26 = f75;
                                f29 = f69;
                                rectF4 = rectF7;
                                canvas3 = canvas;
                                int saveLayerAlpha = canvas3.saveLayerAlpha(rectF7.left, rectF7.top, rectF7.right, rectF7.bottom, (int) (B4 * f5), 31);
                                canvas3.translate(f26, (rectF4.top + f57) - Math.max(0.0f, this.R0.getHeight() - f56));
                                textPaint3.setAlpha(ds7.d4);
                                this.R0.draw(canvas3);
                                canvas3.restoreToCount(saveLayerAlpha);
                                if (this.Q0 == null) {
                                    if (this.z2) {
                                        float f79 = this.F0;
                                        Canvas canvas6 = canvas3;
                                        float f80 = f26;
                                        long j7 = j2;
                                        float f81 = f29;
                                        G(f80, f79 >= 0.0f ? ((this.q0 - f79) + f57) - f66 : f27, f81, j7, canvas6);
                                        ntcVar = this;
                                        f31 = f80;
                                        f14 = f81;
                                        c5dVar2 = c5dVar;
                                        f32 = f27;
                                        i5 = ds7.d4;
                                        canvas4 = canvas;
                                        z2 = z13;
                                        rectF2 = rectF4;
                                        j3 = j7;
                                    } else {
                                        float f82 = f26;
                                        long j8 = j2;
                                        if (this.T2) {
                                            float f83 = f27;
                                            float f84 = f29;
                                            canvas4 = canvas;
                                            w(canvas4, j8, f82, f83, f84, rectF4.top + f57, f28);
                                            ntcVar = this;
                                            f14 = f84;
                                            f31 = f82;
                                            f32 = f83;
                                            c5dVar2 = c5dVar;
                                            z2 = z13;
                                            rectF2 = rectF4;
                                            j3 = j8;
                                        } else {
                                            ntcVar = this;
                                            f14 = f29;
                                            if (!z20) {
                                                f35 = f14;
                                            } else if (f30 >= 0.5f) {
                                                f35 = Math.min(1.0f, (f30 - 0.5f) * 2.0f) * f14;
                                            } else {
                                                f31 = f82;
                                                c5dVar2 = c5dVar;
                                                f32 = f27;
                                                i5 = ds7.d4;
                                                canvas4 = canvas;
                                                z2 = z13;
                                                rectF2 = rectF4;
                                                j3 = j8;
                                            }
                                            if (f35 > 0.005f) {
                                                if (!z20 || f35 >= f14) {
                                                    float f85 = f27;
                                                    z2 = z13;
                                                    f36 = f85;
                                                    canvas5 = canvas;
                                                    rectF5 = rectF4;
                                                    c5dVar2 = c5dVar;
                                                    j3 = j8;
                                                    f37 = f82;
                                                    save = canvas5.save();
                                                } else {
                                                    float f86 = f27;
                                                    z2 = z13;
                                                    f36 = f86;
                                                    f37 = f82;
                                                    rectF5 = rectF4;
                                                    c5dVar2 = c5dVar;
                                                    j3 = j8;
                                                    canvas5 = canvas;
                                                    save = canvas5.saveLayerAlpha(rectF4.left, rectF4.top, rectF4.right, rectF4.bottom, (int) (f35 * f5), 31);
                                                }
                                                canvas5.translate(f37, f36);
                                                ntcVar.E(j3);
                                                if (arrayList2.isEmpty()) {
                                                    a2 = 0.0f;
                                                } else {
                                                    a2 = a(ntcVar.i1, ntcVar.j1 ? 1.0f : 0.0f, f7, 0.1f);
                                                }
                                                ntcVar.i1 = a2;
                                                if (!arrayList2.isEmpty()) {
                                                    int i9 = ntcVar.P;
                                                    Paint paint3 = ntcVar.h1;
                                                    paint3.setColor(i9);
                                                    paint3.setAlpha((int) (Color.alpha(ntcVar.P) * f35 * ntcVar.i1));
                                                    int size = arrayList2.size();
                                                    int i10 = 0;
                                                    while (i10 < size) {
                                                        Object obj = arrayList2.get(i10);
                                                        i10++;
                                                        int i11 = size;
                                                        float f87 = O3;
                                                        canvas5.drawRoundRect((RectF) obj, f87, f87, paint3);
                                                        size = i11;
                                                    }
                                                }
                                                arrayList3 = arrayList2;
                                                textPaint3.setAlpha(z20 ? ds7.d4 : (int) (f14 * f5));
                                                ntcVar.Q0.draw(canvas5);
                                                StaticLayout staticLayout3 = ntcVar.R0;
                                                if (staticLayout3 != null && ntcVar.e1 && staticLayout3.getText().length() == ntcVar.Q0.getText().length()) {
                                                    float f88 = f14 * f5;
                                                    textPaint3.setAlpha((int) ((1.0f - ttb.B(f30, 2.0f, 3.0f, f30 * f30)) * f88));
                                                    ntcVar.R0.draw(canvas5);
                                                    textPaint3.setAlpha((int) f88);
                                                }
                                                textPaint3.setShader(null);
                                                canvas5.restoreToCount(save);
                                            } else {
                                                float f89 = f27;
                                                z2 = z13;
                                                f36 = f89;
                                                canvas5 = canvas;
                                                rectF5 = rectF4;
                                                c5dVar2 = c5dVar;
                                                arrayList3 = arrayList2;
                                                j3 = j8;
                                                f37 = f82;
                                            }
                                            canvas4 = canvas5;
                                            arrayList2 = arrayList3;
                                            f31 = f37;
                                            f32 = f36;
                                            rectF2 = rectF5;
                                        }
                                    }
                                    textPaint3.setAlpha(i5);
                                    if (ntcVar.b0 > 0.01f && ntcVar.Q0 != null) {
                                        float min5 = Math.min(1.0f, ((((float) Math.cos(((j3 - ntcVar.h0) / 530.0f) * 3.141592653589793d)) * 0.5f) + 0.5f) * 1.6f) * ntcVar.b0 * f14;
                                        staticLayout = ntcVar.Q0;
                                        if (staticLayout == null) {
                                            M = ntcVar.Q0.getLineRight(staticLayout.getLineCount() - 1) + f31 + ol.M(2.0f);
                                            float lineTop = f32 + ntcVar.Q0.getLineTop(r2) + ol.M(2.0f);
                                            float lineBottom = (f32 + ntcVar.Q0.getLineBottom(r2)) - ol.M(2.0f);
                                            if (M > rectF2.right - ol.M(10.0f)) {
                                                M = rectF2.right - ol.M(10.0f);
                                            }
                                            M2 = lineBottom;
                                            f34 = lineTop;
                                            f33 = 2.0f;
                                        } else {
                                            M = f31 + ol.M(1.0f);
                                            f33 = 2.0f;
                                            float M8 = ol.M(2.0f) + ((rectF2.bottom - f57) - height);
                                            M2 = (rectF2.bottom - f57) - ol.M(2.0f);
                                            f34 = M8;
                                        }
                                        ntcVar.w.setAlpha((int) (min5 * f5));
                                        canvas4.drawRoundRect(M, f34, ol.O(f33) + M, M2, ol.M(1.0f), ol.M(1.0f), ntcVar.w);
                                    }
                                    if (z19) {
                                        LinearGradient linearGradient = ntcVar.F;
                                        Paint paint4 = ntcVar.y;
                                        if (linearGradient == null) {
                                            LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, -16777216, 0, Shader.TileMode.CLAMP);
                                            ntcVar.F = linearGradient2;
                                            paint4.setShader(linearGradient2);
                                        }
                                        float M9 = ol.M(18.0f);
                                        Matrix matrix = ntcVar.E;
                                        float f90 = 1.0f;
                                        matrix.setScale(1.0f, M9);
                                        matrix.postTranslate(0.0f, rectF2.top + ol.M(2.0f));
                                        ntcVar.F.setLocalMatrix(matrix);
                                        float f91 = ntcVar.s0;
                                        if (f91 > 1.0f) {
                                            paint4.setAlpha((int) (Math.min(1.0f, f91 / ol.M(8.0f)) * f5));
                                            float f92 = rectF2.left;
                                            float f93 = rectF2.top;
                                            canvas.drawRect(f92, f93, rectF2.right, ol.M(2.0f) + f93 + M9, paint4);
                                            f90 = 1.0f;
                                        }
                                        if (f74 > f90) {
                                            matrix.setScale(f90, -M9);
                                            matrix.postTranslate(0.0f, rectF2.bottom - ol.M(2.0f));
                                            ntcVar.F.setLocalMatrix(matrix);
                                            paint4.setAlpha((int) (Math.min(f90, f74 / ol.M(8.0f)) * f5));
                                            canvas.drawRect(rectF2.left, (rectF2.bottom - ol.M(2.0f)) - M9, rectF2.right, rectF2.bottom, paint4);
                                            canvas2 = canvas;
                                        } else {
                                            canvas2 = canvas;
                                        }
                                        canvas2.restoreToCount(i4);
                                    } else {
                                        canvas2 = canvas;
                                    }
                                    canvas2.restore();
                                } else {
                                    float f94 = f27;
                                    z2 = z13;
                                    ntcVar = this;
                                    Canvas canvas7 = canvas3;
                                    float f95 = f26;
                                    RectF rectF8 = rectF4;
                                    ArrayList arrayList4 = arrayList2;
                                    f14 = f29;
                                    c5dVar2 = c5dVar;
                                    j3 = j2;
                                    ntcVar.L();
                                    if (ntcVar.a0 < 1.0f) {
                                        if (ntcVar.D1 == null) {
                                            dy dyVar = new dy(ntcVar, textPaint.getTextSize());
                                            ntcVar.D1 = dyVar;
                                            String str = ntcVar.C1;
                                            if (str == null) {
                                                str = of6.L0(i);
                                            }
                                            dyVar.i(str, false);
                                        }
                                        dy dyVar2 = ntcVar.D1;
                                        ((tm) dyVar2.d).d(dyVar2.b);
                                        arrayList2 = arrayList4;
                                        f31 = f95;
                                        f32 = f94;
                                        rectF2 = rectF8;
                                        canvas4 = canvas;
                                        ntcVar.D1.d(canvas4, f95 + ol.M(4.0f), f95 + ntcVar.a1, rectF8.top + f57 + (height / 2.0f), textPaint.getTextSize(), textPaint.getColor() | i2, textPaint.getShader(), (int) ((1.0f - ntcVar.a0) * ntcVar.Q * f14));
                                    } else {
                                        canvas4 = canvas7;
                                        arrayList2 = arrayList4;
                                        f31 = f95;
                                        f32 = f94;
                                        rectF2 = rectF8;
                                    }
                                    float f96 = ntcVar.a0;
                                    if (f96 > 0.0f && ntcVar.T0 != null) {
                                        textPaint2.setAlpha((int) (ntcVar.h * f14 * f96 * (ntcVar.M ? 0.8f : 1.0f)));
                                        canvas4.save();
                                        canvas4.translate(f31 + ol.M(4.0f), rectF2.top + f57);
                                        ntcVar.T0.draw(canvas4);
                                        canvas4.restore();
                                    }
                                }
                                i5 = ds7.d4;
                                textPaint3.setAlpha(i5);
                                if (ntcVar.b0 > 0.01f) {
                                    float min52 = Math.min(1.0f, ((((float) Math.cos(((j3 - ntcVar.h0) / 530.0f) * 3.141592653589793d)) * 0.5f) + 0.5f) * 1.6f) * ntcVar.b0 * f14;
                                    staticLayout = ntcVar.Q0;
                                    if (staticLayout == null) {
                                    }
                                    ntcVar.w.setAlpha((int) (min52 * f5));
                                    canvas4.drawRoundRect(M, f34, ol.O(f33) + M, M2, ol.M(1.0f), ol.M(1.0f), ntcVar.w);
                                }
                                if (z19) {
                                }
                                canvas2.restore();
                            }
                        }
                        f26 = f75;
                        i4 = i3;
                        f27 = f78;
                        f28 = f11;
                        f29 = f69;
                        canvas3 = canvas;
                        f30 = f25;
                        rectF4 = rectF7;
                        if (this.Q0 == null) {
                        }
                        i5 = ds7.d4;
                        textPaint3.setAlpha(i5);
                        if (ntcVar.b0 > 0.01f) {
                        }
                        if (z19) {
                        }
                        canvas2.restore();
                    }
                    e1bVar = ntcVar.R2;
                    if (e1bVar.E > 0) {
                        e1bVar.b(canvas2, f14);
                    }
                    if (ntcVar.T2 || !ntcVar.t3) {
                        z3 = ntcVar.q2;
                        if (z3 && ntcVar.f2 < 0.01f) {
                            ntcVar.g2 = j3;
                        }
                        ntcVar.f2 = a(ntcVar.f2, z3 ? 1.0f : 0.0f, f7, 0.09f);
                    } else {
                        float f97 = ntcVar.r3;
                        ntcVar.f2 = 1.0f - Math.max(0.0f, Math.min(1.0f, (((j3 - ntcVar.V2) / 1000.0f) - f97) / Math.max(0.12f, ntcVar.s3 - f97)));
                    }
                    z4 = z;
                    float a3 = a(ntcVar.U0, (ntcVar.T || !z4) ? 0.0f : 1.0f, f7, 0.06f);
                    ntcVar.U0 = a3;
                    f15 = ntcVar.a0;
                    RectF rectF9 = ntcVar.l0;
                    if (f15 <= 0.0f && a3 > 0.01f && !ntcVar.H3) {
                        float min6 = Math.min(f15, a3);
                        float B5 = ttb.B(min6, 2.0f, 3.0f, min6 * min6);
                        float f98 = rectF2.right - f43;
                        float f99 = J3;
                        float f100 = f98 - f99;
                        float f101 = rectF2.top + f43 + f99;
                        long j9 = j3;
                        rectF9.set(f100 - f99, f101 - f99, f100 + f99, f101 + f99);
                        float f102 = (1.0f - (ntcVar.c0 * 0.08f)) * ((B5 * 0.4f) + 0.6f);
                        canvas2.save();
                        canvas2.scale(f102, f102, f100, f101);
                        float f103 = B5 * f5 * f14;
                        Paint paint5 = ntcVar.x;
                        paint5.setAlpha((int) f103);
                        canvas2.drawCircle(f100, f101, f99, paint5);
                        float f104 = ntcVar.f2;
                        if (f104 > 0.01f) {
                            float f105 = f104 * B5 * f14;
                            f19 = f100;
                            ntcVar2 = ntcVar;
                            f20 = f104;
                            f21 = f99;
                            j4 = j9;
                            ntcVar2.f(canvas2, f19, f101, f21, f105, j4);
                        } else {
                            f19 = f100;
                            ntcVar2 = ntcVar;
                            f20 = f104;
                            f21 = f99;
                            j4 = j9;
                        }
                        if (ntcVar2.V0 == null || ntcVar2.W0 != f21) {
                            ntcVar2.W0 = f21;
                            f22 = 0.6f;
                            LinearGradient linearGradient3 = new LinearGradient(0.0f, -f21, 0.0f, f21, new int[]{1442840575, 16777215, 16777215, 1442840575}, new float[]{0.0f, 0.3f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                            ntcVar2.V0 = linearGradient3;
                            ntcVar2.Y0.setShader(linearGradient3);
                        } else {
                            f22 = 0.6f;
                        }
                        Matrix matrix2 = ntcVar2.X0;
                        matrix2.setTranslate(f19, f101);
                        ntcVar2.V0.setLocalMatrix(matrix2);
                        int M10 = ol.M(24.0f);
                        float f106 = M10 / 2.0f;
                        float f107 = f19 - f106;
                        float f108 = f101 - f106;
                        int round = Math.round(f107);
                        int round2 = Math.round(f108);
                        int round3 = Math.round(f107) + M10;
                        long j10 = j4;
                        int round4 = Math.round(f108) + M10;
                        Drawable drawable = ntcVar2.H;
                        drawable.setBounds(round, round2, round3, round4);
                        if (f20 < 0.99f) {
                            float f109 = 1.0f - f20;
                            float f110 = (0.4f * f109) + f22;
                            canvas2.save();
                            canvas2.scale(f110, f110, f19, f101);
                            drawable.setAlpha((int) (f109 * f103));
                            drawable.draw(canvas2);
                            canvas2.restore();
                        }
                        if (f104 > 0.01f) {
                            f23 = f20;
                            ntcVar2.l(canvas2, f19, f101, f20 * B5 * f14, f23, j10);
                        } else {
                            f23 = f20;
                        }
                        ntcVar = ntcVar2;
                        ox3 t = c5dVar2.t();
                        if (t != null) {
                            int M11 = ol.M(8.0f);
                            int M12 = (int) (f19 + ol.M(12.0f));
                            int M13 = (int) (f101 + ol.M(10.0f));
                            t.setBounds(M12 - M11, M13 - M11, M12 + M11, M13 + M11);
                            t.setAlpha((int) ((1.0f - f23) * f103));
                            t.draw(canvas2);
                        }
                        canvas2.restore();
                    } else if (!ntcVar.H3) {
                        rectF9.setEmpty();
                    }
                    canvas2.restore();
                    if (ntcVar.a0 > 0.0f) {
                        c5dVar3 = c5dVar2;
                        c5dVar3.H((rectF2.top - ol.M(8.0f)) - ol.M(18.0f), f9);
                    } else {
                        c5dVar3 = c5dVar2;
                        c5dVar3.H(Float.NaN, 0.0f);
                    }
                    c5dVar3.G(ntcVar.R ? 1.0f : B2 * B2);
                    ntcVar.q1 = false;
                    if (ntcVar.a0 > 0.0f || !z4 || ntcVar.x1 || !c5dVar3.y()) {
                        ntcVar.k0.setEmpty();
                    } else {
                        ntcVar.j(canvas2, f14 * ntcVar.l1);
                        ntcVar.k(canvas2, f14);
                    }
                    ntcVar.G1 = a(ntcVar.G1, (ntcVar.R || !c5dVar3.z()) ? 0.0f : 1.0f, f7, 0.1f);
                    ntcVar.H1 = a(ntcVar.H1, ntcVar.f0 == 6 ? 1.0f : 0.0f, f7, 0.05f);
                    ntcVar.I1 = a(ntcVar.I1, ntcVar.f0 == 7 ? 1.0f : 0.0f, f7, 0.05f);
                    ntcVar.J1 = a(ntcVar.J1, ntcVar.f0 == 8 ? 1.0f : 0.0f, f7, 0.05f);
                    f16 = ntcVar.G1;
                    if (f16 > 0.01f) {
                        ntcVar.i(f14 * f16, f7, canvas2, z4);
                        rp3.b(canvas, ntcVar.e2, ol.M(2.0f) + rectF2.left, ((rectF2.top - ol.M(8.0f)) - ol.M(36.0f)) - ol.M(8.0f), ntcVar.n.getColor(), ntcVar.M, f14 * ntcVar.G1);
                        f17 = 0.0f;
                    } else {
                        ntcVar.O1.setEmpty();
                        ntcVar.P1.setEmpty();
                        ntcVar.Q1.setEmpty();
                        f17 = 0.0f;
                        ntcVar.K1 = 0.0f;
                    }
                    if (ntcVar.W >= 1.0f && ntcVar.R && ntcVar.b0 <= 0.01f) {
                        f18 = ntcVar.a0;
                        if ((f18 > f17 || f18 >= 1.0f) && !ntcVar.n() && ntcVar.R0 == null) {
                            if (Math.abs(ntcVar.U0 - ((ntcVar.T || !z4) ? 0.0f : 1.0f)) <= 0.01f && !z2 && ntcVar.t2 <= 0.01f && !ntcVar.T2 && !ntcVar.U2 && !ntcVar.z2 && ntcVar.X2 <= 0.01f && ntcVar.f2 <= 0.01f && e1bVar.E <= 0) {
                                if (!arrayList2.isEmpty()) {
                                }
                                if (Math.abs(ntcVar.G1 - ((ntcVar.R || !c5dVar3.z()) ? 0.0f : 1.0f)) <= 0.01f && ntcVar.H1 <= 0.01f && ntcVar.I1 <= 0.01f && ntcVar.J1 <= 0.01f) {
                                    if (ntcVar.G1 > 0.01f) {
                                    }
                                    if (Math.abs(ntcVar.E3 - ((ntcVar.R || !c5dVar3.C()) ? 0.0f : 1.0f)) <= 0.01f && !ntcVar.o1 && Math.abs(ntcVar.p1 - c5dVar3.w()) <= f8 && ((ntcVar.p1 <= 0.0f || !c5dVar3.C()) && Math.abs(ntcVar.r0 - f13) <= 0.5f && Math.abs(ntcVar.s0 - f66) <= 0.5f)) {
                                        rectF3 = rectF;
                                        if (Math.abs(ntcVar.o0 - rectF3.left) <= 0.5f && Math.abs(ntcVar.p0 - rectF3.right) <= 0.5f && Math.abs(ntcVar.q0 - rectF3.bottom) <= 0.5f && ntcVar.c0 <= 0.01f && ntcVar.d0 <= 0.01f && ntcVar.e0 <= 0.01f && ntcVar.f0 < 0) {
                                            ntcVar.g0 = j;
                                            ntcVar.postInvalidateDelayed(120L);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ntcVar.postInvalidateOnAnimation();
                }
                this.U2 = false;
                f6 = -1.0f;
                if (max2 > 0.002f) {
                }
                float f712 = rectF7.left + f2;
                c5dVar.J(f712, rectF7.top + f57, Math.min(rectF7.right - f3, this.a1 + f712), rectF7.bottom - f57);
                arrayList = this.g1;
                if (z13) {
                }
                ntcVar = this;
                arrayList2 = arrayList;
                f13 = f12;
                f14 = f69;
                z2 = z13;
                rectF2 = rectF7;
                c5dVar2 = c5dVar;
                j3 = j2;
                e1bVar = ntcVar.R2;
                if (e1bVar.E > 0) {
                }
                if (ntcVar.T2) {
                }
                z3 = ntcVar.q2;
                if (z3) {
                    ntcVar.g2 = j3;
                }
                ntcVar.f2 = a(ntcVar.f2, z3 ? 1.0f : 0.0f, f7, 0.09f);
                z4 = z;
                float a32 = a(ntcVar.U0, (ntcVar.T || !z4) ? 0.0f : 1.0f, f7, 0.06f);
                ntcVar.U0 = a32;
                f15 = ntcVar.a0;
                RectF rectF92 = ntcVar.l0;
                if (f15 <= 0.0f) {
                }
                if (!ntcVar.H3) {
                }
                canvas2.restore();
                if (ntcVar.a0 > 0.0f) {
                }
                c5dVar3.G(ntcVar.R ? 1.0f : B2 * B2);
                ntcVar.q1 = false;
                if (ntcVar.a0 > 0.0f) {
                }
                ntcVar.k0.setEmpty();
                ntcVar.G1 = a(ntcVar.G1, (ntcVar.R || !c5dVar3.z()) ? 0.0f : 1.0f, f7, 0.1f);
                ntcVar.H1 = a(ntcVar.H1, ntcVar.f0 == 6 ? 1.0f : 0.0f, f7, 0.05f);
                ntcVar.I1 = a(ntcVar.I1, ntcVar.f0 == 7 ? 1.0f : 0.0f, f7, 0.05f);
                ntcVar.J1 = a(ntcVar.J1, ntcVar.f0 == 8 ? 1.0f : 0.0f, f7, 0.05f);
                f16 = ntcVar.G1;
                if (f16 > 0.01f) {
                }
                if (ntcVar.W >= 1.0f) {
                    f18 = ntcVar.a0;
                    if (f18 > f17) {
                    }
                    if (Math.abs(ntcVar.U0 - ((ntcVar.T || !z4) ? 0.0f : 1.0f)) <= 0.01f) {
                        if (!arrayList2.isEmpty()) {
                        }
                        if (Math.abs(ntcVar.G1 - ((ntcVar.R || !c5dVar3.z()) ? 0.0f : 1.0f)) <= 0.01f) {
                            if (ntcVar.G1 > 0.01f) {
                            }
                            if (Math.abs(ntcVar.E3 - ((ntcVar.R || !c5dVar3.C()) ? 0.0f : 1.0f)) <= 0.01f) {
                                rectF3 = rectF;
                                if (Math.abs(ntcVar.o0 - rectF3.left) <= 0.5f) {
                                    ntcVar.g0 = j;
                                    ntcVar.postInvalidateDelayed(120L);
                                    return;
                                }
                            }
                        }
                    }
                }
                ntcVar.postInvalidateOnAnimation();
            }
        }
        this.F0 = max4;
        this.E0 = max4;
        this.r0 = max4;
        this.b1 = -1.0f;
        if (this.F0 < 0.0f) {
        }
        this.n0 = true;
        this.K0 = Math.max(0.0f, f58 - min3);
        if (!Float.isNaN(this.H0)) {
            this.H0 = Float.NaN;
        }
        boolean isNaN2 = Float.isNaN(this.H0);
        float f622 = this.K0;
        if (!isNaN2) {
        }
        if (this.L0) {
        }
        this.s0 = a;
        float f632 = this.o0;
        float f642 = this.q0;
        float f652 = f642 - this.r0;
        float f662 = max5;
        float f672 = this.p0;
        RectF rectF72 = this.j0;
        rectF72.set(f632, f652, f672, f642);
        float min42 = Math.min(ol.M(22.0f), this.r0 / 2.0f);
        float f682 = this.W;
        float B22 = ttb.B(f682, 2.0f, 3.0f, f682 * f682);
        this.E3 = a(this.E3, (this.R || !c5dVar4.C()) ? 0.0f : 1.0f, f4, 0.04f);
        if (!this.R) {
        }
        canvas.save();
        float B32 = ttb.B(this.e0, 0.015f, 1.0f, (B22 * 0.06f) + 0.94f);
        if (this.R) {
        }
        if (this.I == null) {
        }
        this.t2 = a(this.t2, !this.q2 ? 1.0f : 0.0f, f4, 0.12f);
        if (this.T2) {
        }
        long j62 = this.V2 + ((long) (this.W2 * 0.87f));
        w = my6.w(uptimeMillis - j62, 580.0f, 1.0f, 0.0f);
        float f702 = this.X2;
        if (uptimeMillis >= j62) {
        }
        this.X2 = max;
        if (w >= 1.0f) {
        }
        max2 = Math.max(this.b0, Math.max(this.t2, max) * 0.85f) * f69;
        if (this.M) {
        }
        if (!this.T2) {
        }
        if (max2 > 0.002f) {
        }
        float f7122 = rectF72.left + f2;
        c5dVar.J(f7122, rectF72.top + f57, Math.min(rectF72.right - f3, this.a1 + f7122), rectF72.bottom - f57);
        arrayList = this.g1;
        if (z13) {
        }
        ntcVar = this;
        arrayList2 = arrayList;
        f13 = f12;
        f14 = f69;
        z2 = z13;
        rectF2 = rectF72;
        c5dVar2 = c5dVar;
        j3 = j2;
        e1bVar = ntcVar.R2;
        if (e1bVar.E > 0) {
        }
        if (ntcVar.T2) {
        }
        z3 = ntcVar.q2;
        if (z3) {
        }
        ntcVar.f2 = a(ntcVar.f2, z3 ? 1.0f : 0.0f, f7, 0.09f);
        z4 = z;
        float a322 = a(ntcVar.U0, (ntcVar.T || !z4) ? 0.0f : 1.0f, f7, 0.06f);
        ntcVar.U0 = a322;
        f15 = ntcVar.a0;
        RectF rectF922 = ntcVar.l0;
        if (f15 <= 0.0f) {
        }
        if (!ntcVar.H3) {
        }
        canvas2.restore();
        if (ntcVar.a0 > 0.0f) {
        }
        c5dVar3.G(ntcVar.R ? 1.0f : B22 * B22);
        ntcVar.q1 = false;
        if (ntcVar.a0 > 0.0f) {
        }
        ntcVar.k0.setEmpty();
        ntcVar.G1 = a(ntcVar.G1, (ntcVar.R || !c5dVar3.z()) ? 0.0f : 1.0f, f7, 0.1f);
        ntcVar.H1 = a(ntcVar.H1, ntcVar.f0 == 6 ? 1.0f : 0.0f, f7, 0.05f);
        ntcVar.I1 = a(ntcVar.I1, ntcVar.f0 == 7 ? 1.0f : 0.0f, f7, 0.05f);
        ntcVar.J1 = a(ntcVar.J1, ntcVar.f0 == 8 ? 1.0f : 0.0f, f7, 0.05f);
        f16 = ntcVar.G1;
        if (f16 > 0.01f) {
        }
        if (ntcVar.W >= 1.0f) {
        }
        ntcVar.postInvalidateOnAnimation();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        int actionMasked = motionEvent.getActionMasked();
        jtc jtcVar = this.F3;
        int i = 3;
        byte b2 = 2;
        byte b3 = 0;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                removeCallbacks(jtcVar);
                int i2 = this.f0;
                if (i2 == 3) {
                    i2 = 2;
                }
                this.f0 = -1;
                if (this.L0) {
                    this.L0 = false;
                    invalidate();
                    return true;
                }
                invalidate();
                if (i2 >= 0 && p(motionEvent.getX(), motionEvent.getY()) == i2) {
                    performHapticFeedback(3);
                    c5d c5dVar = this.a;
                    if (i2 == 0) {
                        c5dVar.I();
                        return true;
                    }
                    if (i2 == 1) {
                        vtc vtcVar = (vtc) c5dVar.e;
                        c cVar = vtcVar.b;
                        bw1 bw1Var = cVar.a.E3;
                        if (bw1Var != null && bw1Var.y()) {
                            return true;
                        }
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i3 = ChatActivityEnterView.Y7;
                        ArrayList N = chatActivityEnterView.D0().N();
                        vtcVar.m(N.isEmpty() ? ao3.c : N.get(0));
                        return true;
                    }
                    if (i2 == 4) {
                        vtc vtcVar2 = (vtc) c5dVar.e;
                        if (vtcVar2.L != null && !vtcVar2.n.trim().isEmpty()) {
                            c cVar2 = vtcVar2.b;
                            ntc ntcVar = vtcVar2.L;
                            an9 an9Var = new an9(c5dVar, (byte) 26);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            osa osaVar = chatActivityEnterView2.b2;
                            RectF rectF = new RectF();
                            rectF.set(ntcVar.k0);
                            if (!rectF.isEmpty() && osaVar != null) {
                                FrameLayout frameLayout = new FrameLayout(chatActivityEnterView2.getContext());
                                osaVar.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                                gz1 gz1Var = new gz1(chatActivityEnterView2.getContext(), ntcVar, (byte) 1);
                                frameLayout.addView(gz1Var, new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height(), 51));
                                frameLayout.post(new bd7((Object) cVar2, (Object) ntcVar, (Object) frameLayout, (Object) gz1Var, (Object) rectF, (Object) an9Var, (byte) 8));
                                return true;
                            }
                        }
                    } else if (i2 == 5) {
                        vtc vtcVar3 = (vtc) c5dVar.e;
                        if (vtcVar3.i0 != null && !vtcVar3.k0) {
                            ue4.b("VoiceLive: field: back to the text before the style");
                            if (vtcVar3.j0) {
                                vtcVar3.g0 = vtcVar3.i0;
                                vtcVar3.h0 = vtcVar3.b().size();
                            } else {
                                vtcVar3.g0 = null;
                            }
                            vtcVar3.i0 = null;
                            ntc ntcVar2 = vtcVar3.L;
                            if (ntcVar2 != null) {
                                ntcVar2.setRevertShown(false);
                                vtcVar3.L.setRebuildNext(true);
                            }
                            vtcVar3.p();
                            ntc ntcVar3 = vtcVar3.L;
                            if (ntcVar3 != null) {
                                ntcVar3.setRebuildNext(false);
                                return true;
                            }
                        }
                    } else if (i2 == 6) {
                        vtc vtcVar4 = (vtc) c5dVar.e;
                        if (vtcVar4.L != null && ((b = vtcVar4.c) == 2 || b == 4)) {
                            String[] L = DictationAsr.L();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(of6.M0(2131744977, null));
                            boolean y = DictationAsr.y();
                            int i4 = y ? 0 : -1;
                            for (int i5 = 0; i5 < L.length; i5++) {
                                arrayList.add(cp3.t(L[i5]));
                                if (!y && i4 < 0 && DictationAsr.C(L[i5])) {
                                    i4 = i5 + 1;
                                }
                            }
                            qtc qtcVar = new qtc(vtcVar4, L, b3);
                            c cVar3 = vtcVar4.b;
                            ntc ntcVar4 = vtcVar4.L;
                            ArrayList w = vtc.w(L, y, qtcVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            osa osaVar2 = chatActivityEnterView3.b2;
                            RectF rectF2 = new RectF();
                            rectF2.set(ntcVar4.O1);
                            if (!rectF2.isEmpty() && osaVar2 != null) {
                                FrameLayout frameLayout2 = new FrameLayout(chatActivityEnterView3.getContext());
                                osaVar2.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
                                gz1 gz1Var2 = new gz1(chatActivityEnterView3.getContext(), ntcVar4, (byte) 0);
                                frameLayout2.addView(gz1Var2, new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height(), 51));
                                frameLayout2.post(new bz1(cVar3, ntcVar4, frameLayout2, gz1Var2, rectF2, arrayList, w, i4, qtcVar));
                                return true;
                            }
                        }
                    } else if (i2 == 7) {
                        vtc vtcVar5 = (vtc) c5dVar.e;
                        c cVar4 = vtcVar5.b;
                        byte b4 = vtcVar5.c;
                        if (b4 == 4) {
                            vtcVar5.t();
                            bw1 bw1Var2 = cVar4.a.E3;
                            if (bw1Var2 != null) {
                                bw1Var2.presentFragment(new nua());
                                return true;
                            }
                        } else if (b4 == 2) {
                            cVar4.e();
                            ol.e3(new otc(vtcVar5, b2), 300L);
                            return true;
                        }
                    } else {
                        if (i2 == 8) {
                            c5dVar.I();
                            return true;
                        }
                        vtc vtcVar6 = (vtc) c5dVar.e;
                        c cVar5 = vtcVar6.b;
                        if (vtcVar6.L != null && vtcVar6.c != 0) {
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            ChatActivityEnterView chatActivityEnterView5 = cVar5.a;
                            osa osaVar3 = chatActivityEnterView4.b2;
                            if (osaVar3 != null) {
                                l7 l7Var = vtcVar6.Y;
                                if (l7Var != null) {
                                    l7Var.requestFocus();
                                    ol.F3(vtcVar6.Y);
                                    return true;
                                }
                                rtb rtbVar = chatActivityEnterView4.K4;
                                byte b5 = 10;
                                l7 l7Var2 = new l7(b5, vtcVar6.a, vtcVar6);
                                l7Var2.setBackground(null);
                                l7Var2.setPadding(0, 0, 0, 0);
                                l7Var2.setIncludeFontPadding(false);
                                vy1 vy1Var = chatActivityEnterView5.F0;
                                l7Var2.setTextSize(0, vy1Var != null ? vy1Var.getTextSize() : ol.M(18.0f));
                                l7Var2.setTextColor(wtb.v0(wtb.Le, rtbVar));
                                int i6 = wtb.Ne;
                                int i7 = ChatActivityEnterView.Y7;
                                l7Var2.setCursorColor(chatActivityEnterView5.J0(i6) | (-16777216));
                                uub.C(l7Var2, wtb.lg, rtbVar);
                                uub.l(l7Var2, 36, wtb.mg, rtbVar);
                                l7Var2.setCursorSize(ol.M(20.0f));
                                l7Var2.setCursorWidth(2.0f);
                                l7Var2.setGravity(51);
                                l7Var2.setVerticalFadingEdgeEnabled(true);
                                l7Var2.setFadingEdgeLength(ol.M(18.0f));
                                l7Var2.setInputType(147457);
                                l7Var2.setImeOptions(TLObject.FLAG_28);
                                l7Var2.setText(vtcVar6.n);
                                l7Var2.setSelection(l7Var2.length());
                                int size = vtcVar6.b().size();
                                vtcVar6.d0 = size;
                                vtcVar6.Z = size;
                                vtcVar6.a0 = l7Var2.length();
                                vtcVar6.c0 = "";
                                l7Var2.addTextChangedListener(new ol6(vtcVar6, (byte) 24));
                                osaVar3.addView(l7Var2, vtcVar6.L.getParent() == osaVar3 ? osaVar3.indexOfChild(vtcVar6.L) + 1 : osaVar3.getChildCount(), new FrameLayout.LayoutParams(1, 1, 51));
                                vtcVar6.Y = l7Var2;
                                l7Var2.requestFocus();
                                ol.e3(new imc(vtcVar6, l7Var2, b5), 50L);
                                StringBuilder sb = new StringBuilder("VoiceLive: field: editing in place (");
                                sb.append(vtcVar6.n.length());
                                sb.append(" chars, recording ");
                                sb.append(vtcVar6.c == 2 ? "on" : "paused");
                                sb.append(")");
                                ue4.b(sb.toString());
                                vtcVar6.L.invalidate();
                            }
                        }
                    }
                }
            } else if (actionMasked == 2) {
                int i8 = this.f0;
                if ((i8 == 2 || i8 == 3 || this.L0) && this.K0 > 0.0f) {
                    float y2 = motionEvent.getY() - this.I0;
                    if (!this.L0 && Math.abs(y2) > this.M0) {
                        this.L0 = true;
                        this.I0 = motionEvent.getY();
                        this.J0 = this.s0;
                        this.f0 = -1;
                    }
                    if (this.L0) {
                        this.H0 = Math.max(0.0f, Math.min(this.K0, this.J0 - (motionEvent.getY() - this.I0)));
                        invalidate();
                        return true;
                    }
                }
                int i9 = this.f0;
                if (i9 >= 0 && i9 != 3 && p(motionEvent.getX(), motionEvent.getY()) != this.f0) {
                    removeCallbacks(jtcVar);
                    this.f0 = -1;
                    invalidate();
                    return true;
                }
            } else if (actionMasked == 3) {
                removeCallbacks(jtcVar);
                this.f0 = -1;
                this.L0 = false;
                invalidate();
                return true;
            }
            return true;
        }
        this.L0 = false;
        int p = p(motionEvent.getX(), motionEvent.getY());
        this.f0 = p;
        if (p >= 0) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            this.I0 = motionEvent.getY();
            this.J0 = this.s0;
            int i10 = this.f0;
            if (i10 != 2 || this.T) {
                i = i10;
            } else {
                this.f0 = 3;
            }
            if (i == 0) {
                postDelayed(jtcVar, ViewConfiguration.getLongPressTimeout());
            }
            invalidate();
            return true;
        }
        return false;
    }

    public final int p(float f, float f2) {
        if (!this.R || this.W < 0.6f || this.E3 > 0.3f) {
            return -1;
        }
        float M = ol.M(6.0f);
        if (this.G1 > 0.7f) {
            RectF rectF = this.P1;
            if (!rectF.isEmpty() && f >= rectF.left - M && f < rectF.right + ol.M(4.0f) && f2 >= rectF.top - M && f2 <= rectF.bottom + M) {
                return 7;
            }
            if (!this.T) {
                RectF rectF2 = this.O1;
                if (!rectF2.isEmpty() && !this.N1 && f >= rectF2.left - ol.M(4.0f) && f < rectF2.right + ol.M(4.0f) && f2 >= rectF2.top - M && f2 <= rectF2.bottom + M) {
                    return 6;
                }
            }
            if (this.K1 > 0.7f && !this.T) {
                RectF rectF3 = this.Q1;
                if (!rectF3.isEmpty() && f >= rectF3.left - ol.M(4.0f) && f <= rectF3.right + M && f2 >= rectF3.top - M && f2 <= rectF3.bottom + M) {
                    return 8;
                }
            }
        }
        if (this.a0 > 0.7f && this.U0 > 0.7f && !this.q2) {
            RectF rectF4 = this.l0;
            if (!rectF4.isEmpty() && f >= rectF4.left - M && f <= rectF4.right + M && f2 >= rectF4.top - M && f2 <= rectF4.bottom + M) {
                return 0;
            }
        }
        RectF rectF5 = this.w2;
        if (!rectF5.isEmpty() && this.u2 > 0.7f && f >= rectF5.left - M && f <= rectF5.right + M && f2 >= rectF5.top - M && f2 <= rectF5.bottom + M) {
            return 5;
        }
        boolean z = this.q2;
        RectF rectF6 = this.k0;
        if (z && !rectF6.isEmpty() && rectF6.contains(f, f2)) {
            return -1;
        }
        return (this.a0 <= 0.7f || rectF6.isEmpty() || f < rectF6.left - M || f > rectF6.right + M || f2 < rectF6.top - M || f2 > rectF6.bottom + M) ? this.j0.contains(f, f2) ? 2 : -1 : f >= this.w1 ? 4 : 1;
    }

    public final boolean q(mtc mtcVar) {
        ArrayList arrayList = this.L2;
        int indexOf = arrayList.indexOf(mtcVar) + 1;
        mtc mtcVar2 = indexOf < arrayList.size() ? (mtc) arrayList.get(indexOf) : null;
        return mtcVar2 == null || !mtcVar2.b || Math.abs(mtcVar2.f - mtcVar.f) >= 1.0f;
    }

    public final boolean r(mtc mtcVar) {
        ArrayList arrayList = this.L2;
        int indexOf = arrayList.indexOf(mtcVar);
        mtc mtcVar2 = indexOf > 0 ? (mtc) arrayList.get(indexOf - 1) : null;
        return mtcVar2 == null || !mtcVar2.b || Math.abs(mtcVar2.f - mtcVar.f) >= 1.0f;
    }

    public final float s() {
        float f = this.L1;
        if (f <= 0.0f) {
            String str = this.F1;
            if (str == null) {
                str = this.A1;
            }
            f = this.n.measureText(str);
        }
        return ol.M(6.0f) + ol.M(18.0f) + ol.M(12.0f) + f + ol.M(8.0f) + ol.M(8.0f) + ol.M(13.0f);
    }

    public void setBusy(boolean z) {
        if (this.q2 == z) {
            return;
        }
        this.q2 = z;
        if (z) {
            this.s2 = SystemClock.uptimeMillis();
        }
        invalidate();
    }

    public void setDetected(String[] strArr) {
        this.e2 = strArr;
        invalidate();
    }

    public void setLanguage(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? null : charSequence.toString();
        this.B1 = charSequence2;
        int lastIndexOf = (charSequence2 == null || !charSequence2.endsWith(")")) ? -1 : this.B1.lastIndexOf(" (");
        this.E1 = lastIndexOf > 0 ? this.B1.substring(0, lastIndexOf) : null;
        this.F1 = this.B1;
        invalidate();
    }

    public void setLanguageMenuUp(boolean z) {
        if (this.m1 == z) {
            return;
        }
        this.m1 = z;
        invalidate();
    }

    public void setLanguagePillAlpha(float f) {
        if (this.k1 == f) {
            return;
        }
        this.k1 = f;
        invalidate();
    }

    public void setLanguagePillHidden(boolean z) {
        this.N1 = z;
        invalidate();
    }

    public void setLevel(float f) {
        this.U = Math.max(0.0f, Math.min(1.0f, f));
    }

    public void setListening(boolean z) {
        this.S = z;
        invalidate();
    }

    public void setPaused(boolean z) {
        if (this.T != z) {
            this.D0 = SystemClock.uptimeMillis();
        }
        this.T = z;
        invalidate();
    }

    public void setPillAlpha(float f) {
        if (this.l1 == f) {
            return;
        }
        this.l1 = f;
        invalidate();
    }

    public void setPillHidden(boolean z) {
        this.x1 = z;
        invalidate();
    }

    public void setPlaceholder(String str) {
        if (Objects.equals(str, this.C1)) {
            return;
        }
        this.C1 = str;
        if (str == null) {
            str = of6.M0(2131744954, null);
        }
        dy dyVar = this.D1;
        if (dyVar == null) {
            dy dyVar2 = new dy(this, this.e.getTextSize());
            this.D1 = dyVar2;
            dyVar2.i(str, false);
        } else {
            dyVar.i(str, true);
        }
        invalidate();
    }

    public void setRebuildNext(boolean z) {
        this.S2 = z;
    }

    public void setRevertShown(boolean z) {
        this.r2 = z;
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(boolean z, float f) {
        int i;
        ArrayList arrayList;
        int i2;
        int i3 = -1;
        int i4 = 0;
        int i5 = -1;
        while (true) {
            arrayList = this.L2;
            if (i >= arrayList.size()) {
                break;
            }
            mtc mtcVar = (mtc) arrayList.get(i);
            if (z) {
                i = mtcVar.b ? i + 1 : 0;
                if (i3 < 0) {
                    i3 = i;
                }
                i5 = i;
            } else {
                if (mtcVar.c) {
                }
                if (i3 < 0) {
                }
                i5 = i;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (0; i2 < arrayList.size(); i2 + 1) {
            mtc mtcVar2 = (mtc) arrayList.get(i2);
            if (z) {
                i2 = mtcVar2.b ? 0 : i2 + 1;
                if (i5 >= 0 || i2 < i5) {
                    arrayList2.add(mtcVar2);
                }
            } else {
                if (!mtcVar2.c) {
                }
                if (i5 >= 0) {
                }
                arrayList2.add(mtcVar2);
            }
        }
        for (int size = arrayList.size() - 1; size > i5 && i5 >= 0; size--) {
            ((mtc) arrayList.get(size)).m = true;
            arrayList2.add((mtc) arrayList.get(size));
        }
        int size2 = arrayList2.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size2) {
            Object obj = arrayList2.get(i7);
            i7++;
            if (I((mtc) obj, z)) {
                i6++;
            }
        }
        int size3 = arrayList2.size();
        int i8 = 0;
        while (i8 < size3) {
            Object obj2 = arrayList2.get(i8);
            i8++;
            mtc mtcVar3 = (mtc) obj2;
            mtcVar3.j = z00.B(i4, Math.max(1, i6), 0.16f, f);
            if (I(mtcVar3, z)) {
                i4++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x011d, code lost:
    
        if (r2 != null) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(StaticLayout staticLayout, StaticLayout staticLayout2) {
        this.T2 = false;
        Bitmap bitmap = this.i3;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            bitmap.recycle();
            this.i3 = null;
        }
        if (staticLayout == null || staticLayout2 == null || !this.n0 || staticLayout.getWidth() <= 0 || staticLayout.getHeight() <= 0) {
            return;
        }
        LinearGradient linearGradient = this.x3;
        Paint paint = this.w3;
        if (linearGradient == null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.x3 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, 0, -16777216, tileMode);
            this.y3 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, -16777216, 0, tileMode);
            this.z3 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, 16777215, -1, tileMode);
            this.v3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        }
        paint.setColorFilter(new PorterDuffColorFilter(gp3.e(this.M ? -7358721 : -15363160), PorterDuff.Mode.SRC_IN));
        this.a3 = this.e3;
        this.b3 = this.f3;
        this.c3 = this.g3;
        this.d3 = Math.max(1.0f, this.h3);
        try {
            int width = staticLayout.getWidth() + ol.M(4.0f);
            int height = staticLayout.getHeight() + 2;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            this.i3 = Bitmap.createBitmap(width, height, config);
            TextPaint textPaint = this.d;
            textPaint.setAlpha(ds7.d4);
            float f = this.a3;
            this.p3 = f - ((float) Math.floor(f));
            float f2 = this.b3;
            this.q3 = f2 - ((float) Math.floor(f2));
            Canvas canvas = new Canvas(this.i3);
            canvas.translate(this.p3, this.q3);
            E(SystemClock.uptimeMillis());
            staticLayout.draw(canvas);
            textPaint.setShader(null);
            this.t3 = this.q2;
            this.l3 = z(1100, this.i3, true);
            this.m3 = 0;
            try {
                bitmap2 = Bitmap.createBitmap(staticLayout2.getWidth() + ol.M(4.0f), Math.max(1, staticLayout2.getHeight()), config);
                staticLayout2.draw(new Canvas(bitmap2));
                this.m3 = z(1000, bitmap2, false);
            } catch (Throwable unused) {
            }
            bitmap2.recycle();
            RectF rectF = this.j0;
            float width2 = rectF.width();
            float centerY = rectF.centerY() - this.b3;
            float f3 = rectF.left;
            float f4 = this.a3;
            float f5 = centerY * 0.9f;
            this.Y2 = ((f3 - (0.35f * width2)) - f4) + f5;
            this.Z2 = (((width2 * 1.35f) + f3) - f4) + f5;
            this.W2 = Math.max(800L, Math.min(1200L, (Math.max(staticLayout.getLineCount(), staticLayout2.getLineCount()) * 70) + 700));
            float B = B(this.c3 * 0.9f);
            this.r3 = B;
            this.s3 = Math.max(B + 0.12f, B(((this.c3 + this.d3) * 0.9f) + staticLayout.getWidth()) + 0.06f);
            this.o3 = 0;
            this.n3 = 0;
            e1b e1bVar = this.R2;
            e1bVar.a();
            e1bVar.e(this.M);
            e1bVar.b = gp3.k(this.M);
            e1bVar.R = ol.M(10.0f);
            this.V2 = SystemClock.uptimeMillis();
            float f6 = this.t2;
            if (f6 > 0.05f) {
                this.X2 = Math.max(this.X2, f6);
            }
            this.T2 = true;
        } catch (Throwable unused2) {
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.G || super.verifyDrawable(drawable);
    }

    public final void w(Canvas canvas, long j, float f, float f2, float f3, float f4, float f5) {
        float f6;
        e1b e1bVar;
        float f7 = (j - this.V2) / 1000.0f;
        float x = x(f7);
        float x2 = x(f7 - 0.06f);
        float M = ol.M(22.0f);
        float f8 = -ol.M(8.0f);
        float M2 = ol.M(8.0f) + this.Q0.getWidth();
        float f9 = -ol.M(40.0f);
        float M4 = ol.M(40.0f) + this.Q0.getHeight();
        canvas.save();
        canvas.translate(f, f2);
        int saveLayer = canvas.saveLayer(f8, f9, M2, M4, null);
        int i = (int) (255.0f * f3);
        this.d.setAlpha(i);
        this.Q0.draw(canvas);
        y(this.z3, x2 - ol.M(48.0f), x2);
        LinearGradient linearGradient = this.z3;
        Paint paint = this.w3;
        paint.setShader(linearGradient);
        canvas.drawRect(f8, f9, M2, M4, paint);
        y(this.y3, x2 - M, x2);
        LinearGradient linearGradient2 = this.y3;
        Paint paint2 = this.v3;
        paint2.setShader(linearGradient2);
        canvas.drawRect(f8, f9, M2, M4, paint2);
        canvas.restoreToCount(saveLayer);
        canvas.restore();
        if (this.i3 == null || x - M >= this.Z2) {
            f6 = 2.0f;
        } else {
            canvas.save();
            canvas.translate(this.a3, this.b3);
            float max = Math.max(M2, this.i3.getWidth());
            f6 = 2.0f;
            int saveLayer2 = canvas.saveLayer(f8, this.c3 - ol.M(2.0f), max, this.c3 + this.d3 + ol.M(2.0f), null);
            Paint paint3 = this.u3;
            paint3.setAlpha(i);
            canvas.drawBitmap(this.i3, -this.p3, -this.q3, paint3);
            y(this.x3, x, M + x);
            paint2.setShader(this.x3);
            canvas.drawRect(f8, f9, max, Math.max(M4, ol.M(40.0f) + this.i3.getHeight()), paint2);
            canvas.restoreToCount(saveLayer2);
            canvas.restore();
        }
        float f10 = ol.p;
        long j2 = this.W2;
        float max2 = Math.max(0.05f, Math.min(j2, j2 - (j - this.V2)) / 1000.0f);
        while (true) {
            int i2 = this.n3;
            int i3 = this.l3;
            e1bVar = this.R2;
            if (i2 >= i3) {
                break;
            }
            float[] fArr = this.j3;
            int i4 = i2 * 3;
            if (fArr[i4 + 2] > x) {
                break;
            }
            e1bVar.h(this.a3 + fArr[i4], this.b3 + fArr[i4 + 1], ((e1bVar.d() * 34.0f) + 10.0f) * f10, (-((e1bVar.d() * 20.0f) + 6.0f)) * f10, Math.min(max2, (e1bVar.d() * 0.3f) + 0.26f), 0.0f);
            this.n3++;
        }
        float f11 = f4 - f2;
        while (true) {
            int i5 = this.o3;
            if (i5 >= this.m3) {
                break;
            }
            float[] fArr2 = this.k3;
            int i6 = i5 * 3;
            if (fArr2[i6 + 2] > x) {
                break;
            }
            this.o3 = i5 + 1;
            float f12 = fArr2[i6 + 1];
            if (f12 >= f11 - ol.M(f6) && f12 <= f11 + f5 + ol.M(f6)) {
                float f13 = f + this.k3[i6];
                float f14 = f2 + f12;
                e1bVar.i((((e1bVar.d() * 16.0f) + 6.0f) * f10) + f13, ((e1bVar.d() - 0.5f) * 14.0f * f10) + f14, f13, f14, Math.min(max2, (e1bVar.d() * 0.08f) + 0.099999994f));
            }
        }
        if (f7 * 1000.0f >= this.W2) {
            this.T2 = false;
            Bitmap bitmap = this.i3;
            if (bitmap != null) {
                bitmap.recycle();
                this.i3 = null;
            }
        }
    }

    public final float x(float f) {
        float interpolation = U3.getInterpolation(Math.max(0.0f, Math.min(1.0f, (f * 1000.0f) / (this.W2 - 60.0f))));
        float f2 = this.Y2;
        return ig4.A(this.Z2, f2, interpolation, f2);
    }

    public final void y(LinearGradient linearGradient, float f, float f2) {
        float f3 = f / 1.3453624f;
        Matrix matrix = this.A3;
        matrix.reset();
        matrix.setScale(Math.max(0.01f, (f2 / 1.3453624f) - f3), 1.0f);
        matrix.postRotate(41.987213f);
        matrix.postTranslate(0.7432941f * f3, f3 * 0.6689647f);
        linearGradient.setLocalMatrix(matrix);
    }

    public final int z(int i, Bitmap bitmap, boolean z) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int max = Math.max(1, Math.round(ol.p * 0.8f));
        int i2 = 0;
        for (int i3 = 0; i3 < height; i3 += max) {
            if (z) {
                float f = i3;
                float f2 = this.c3;
                float f3 = max;
                if (f >= f2 - f3) {
                    if (f > f2 + this.d3 + f3) {
                    }
                }
            }
            for (int i4 = 0; i4 < width; i4 += max) {
                if ((iArr[(i3 * width) + i4] >>> 24) > 90) {
                    i2++;
                }
            }
        }
        float f4 = i2 > i ? i / i2 : 1.0f;
        int min = Math.min(i2, i + 32) * 3;
        float[] fArr = z ? this.j3 : this.k3;
        if (fArr.length < min) {
            fArr = new float[min];
        }
        int i5 = 0;
        for (int i6 = 0; i6 < height; i6 += max) {
            if (z) {
                float f5 = i6;
                float f6 = this.c3;
                float f7 = max;
                if (f5 >= f6 - f7) {
                    if (f5 > f6 + this.d3 + f7) {
                    }
                }
            }
            for (int i7 = 0; i7 < width; i7 += max) {
                if ((iArr[(i6 * width) + i7] >>> 24) > 90) {
                    e1b e1bVar = this.R2;
                    if (e1bVar.d() <= f4) {
                        int i8 = i5 + 1;
                        if (i8 * 3 <= fArr.length) {
                            float f8 = max;
                            float d = ((e1bVar.d() - 0.5f) * f8) + i7;
                            float d2 = ((e1bVar.d() - 0.5f) * f8) + i6;
                            int i9 = i5 * 3;
                            fArr[i9] = d;
                            fArr[i9 + 1] = d2;
                            fArr[i9 + 2] = (d2 * 0.9f) + d;
                            i5 = i8;
                        }
                    }
                }
            }
        }
        Integer[] numArr = new Integer[i5];
        for (int i10 = 0; i10 < i5; i10++) {
            numArr[i10] = Integer.valueOf(i10);
        }
        Arrays.sort(numArr, new jo3(fArr, (byte) 4));
        float[] copyOf = Arrays.copyOf(fArr, i5 * 3);
        for (int i11 = 0; i11 < i5; i11++) {
            int i12 = i11 * 3;
            int intValue = numArr[i11].intValue() * 3;
            fArr[i12] = copyOf[intValue];
            fArr[i12 + 1] = copyOf[intValue + 1];
            fArr[i12 + 2] = copyOf[intValue + 2];
        }
        if (z) {
            this.j3 = fArr;
            return i5;
        }
        this.k3 = fArr;
        return i5;
    }
}
