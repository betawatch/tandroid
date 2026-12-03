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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class otc extends View {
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
    public ey D1;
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
    public final ktc F3;
    public final pc G;
    public long G0;
    public float G1;
    public int G2;
    public boolean G3;
    public final Drawable H;
    public float H0;
    public float H1;
    public float H2;
    public boolean H3;
    public hm0 I;
    public float I0;
    public float I1;
    public float I2;
    public final int[] I3;
    public hm0 J;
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
    public final k63 O2;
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
    public final f1b R2;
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
    public final d5d a;
    public float a0;
    public int a1;
    public final TextPaint a2;
    public float a3;
    public final stb b;
    public float b0;
    public float b1;
    public hm0 b2;
    public float b3;
    public final hp3 c;
    public float c0;
    public long c1;
    public hm0 c2;
    public float c3;
    public final TextPaint d;
    public float d0;
    public final ArrayList d1;
    public hm0 d2;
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
    public hm0 y2;
    public LinearGradient y3;
    public float z0;
    public float z1;
    public boolean z2;
    public LinearGradient z3;
    public static final float J3 = pl.M(19.0f);
    public static final float K3 = pl.M(3.0f);
    public static final float M3 = pl.M(3.0f);
    public static final float N3 = pl.O(0.5f);
    public static final float O3 = pl.M(6.0f);
    public static final k63 T3 = new k63(0.3d, 0.0d, 0.2d, 1.0d);
    public static final k63 U3 = tp3.J;

    public otc(Context context, stb stbVar, d5d d5dVar) {
        super(context);
        this.c = new hp3();
        this.d = new TextPaint(1);
        this.e = new TextPaint(1);
        this.f = new TextPaint(1);
        this.h = es7.d4;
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
        this.Q = es7.d4;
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
        paint3.setStrokeWidth(pl.O(1.0f));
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
        this.A1 = qf6.M0(2131744971, null);
        this.O1 = new RectF();
        this.P1 = new RectF();
        this.Q1 = new RectF();
        this.U1 = pl.M(36.0f);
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
        this.O2 = k63.h;
        this.P2 = new float[2];
        this.Q2 = new Path();
        this.R2 = new f1b(2200);
        this.W2 = 900L;
        this.j3 = new float[0];
        this.k3 = new float[0];
        this.u3 = new Paint();
        this.v3 = new Paint();
        this.w3 = new Paint();
        this.A3 = new Matrix();
        this.D3 = new Matrix();
        this.F3 = new ktc(this, (byte) 1);
        this.I3 = new int[2];
        this.b = stbVar;
        this.a = d5dVar;
        pc pcVar = new pc(context);
        this.G = pcVar;
        pcVar.setCallback(this);
        this.H = context.getResources().getDrawable(R.drawable.send_plane_24).mutate();
        textPaint.setTextSize(pl.M(15.0f));
        textPaint.setTypeface(pl.o());
        paint.setStyle(style);
        paint.setStrokeWidth(pl.O(0.66f));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        K();
    }

    public static void H(ntc ntcVar, float f, float[] fArr) {
        float max = Math.max(0.0f, Math.min(1.0f, (f - ntcVar.j) / 0.12f));
        float f2 = ntcVar.l;
        float f3 = ntcVar.d;
        float f4 = f2 - f3;
        if (ntcVar.m) {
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
        return en4.z(1.0f, (float) Math.exp((-f3) / f4), f2 - f, f);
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
            mtc mtcVar = (mtc) obj;
            int i2 = mtcVar.b;
            if (i2 > mtcVar.a && i2 <= spannableString.length()) {
                spannableString.setSpan(new iq3(mtcVar, (byte) 1), mtcVar.a, mtcVar.b, 33);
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
                spannableString.setSpan(new ltc((byte) 0), max, min, 33);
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
        f1b f1bVar;
        float f3;
        int i;
        f1b f1bVar2;
        int i2;
        float f4;
        float f5;
        float f6;
        ntc ntcVar;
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
                    if (arrayList7.isEmpty() || ((Integer) a10.g(1, arrayList7)).intValue() < length - 1) {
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
                mtc mtcVar = (mtc) arrayList8.get(size2);
                if (mtcVar.a >= i9 || uptimeMillis - mtcVar.c > 1550) {
                    arrayList8.remove(size2);
                } else if (mtcVar.b > i9) {
                    mtcVar.b = i9;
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
                mtc mtcVar2 = new mtc();
                mtcVar2.a = i9;
                mtcVar2.b = i11;
                mtcVar2.d = i9 < str3.length() ? 1.0f : 0.0f;
                mtcVar2.c = (Math.min(i10, 5) * 40) + uptimeMillis;
                arrayList8.add(mtcVar2);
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
                        ntc ntcVar2 = (ntc) obj;
                        if (!this.A2 || !ntcVar2.b) {
                            float f7 = ntcVar2.n;
                            float f8 = ntcVar2.o;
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
                            ntc ntcVar3 = new ntc();
                            ntcVar3.n = Float.NaN;
                            ntcVar3.o = Float.NaN;
                            ntcVar3.a = str2.substring(iArr4[i14], iArr4[z2 ? 1 : 0]);
                            boolean z6 = zArr2[i19];
                            ntcVar3.b = z6;
                            ntcVar3.c = (z5 == 0 && z6) ? z2 ? 1 : 0 : i14;
                            if (z5 != 0) {
                                int lineForOffset = staticLayout3.getLineForOffset(iArr4[i14]);
                                ntcVar3.d = staticLayout3.getPrimaryHorizontal(iArr4[i14]);
                                ntcVar3.e = staticLayout3.getLineBaseline(lineForOffset);
                                ntcVar3.f = staticLayout3.getLineTop(lineForOffset);
                                ntcVar3.g = staticLayout3.getLineBottom(lineForOffset);
                                o(ntcVar3, arrayList4, i19);
                            }
                            arrayList9.add(ntcVar3);
                        }
                        TextPaint textPaint = this.d;
                        f1b f1bVar3 = this.R2;
                        if (z5 == 0) {
                            int size4 = arrayList9.size();
                            int i20 = i14;
                            int i21 = i20;
                            f = 4.0f;
                            while (i20 < size4) {
                                Object obj2 = arrayList9.get(i20);
                                i20++;
                                ntc ntcVar4 = (ntc) obj2;
                                if (!ntcVar4.c) {
                                    int[] iArr5 = (int[]) J.get(i21);
                                    int lineForOffset2 = staticLayout3.getLineForOffset(iArr5[i14]);
                                    ntcVar4.d = staticLayout3.getPrimaryHorizontal(iArr5[i14]);
                                    ntcVar4.e = staticLayout3.getLineBaseline(lineForOffset2);
                                    o(ntcVar4, arrayList4, i21);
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
                                ntc ntcVar5 = (ntc) arrayList9.get(i22);
                                float measureText = textPaint.measureText(ntcVar5.a);
                                ntcVar5.k = measureText;
                                ntcVar5.l = ntcVar5.d + measureText;
                                if (ntcVar5.b) {
                                    int i23 = i22 + 1;
                                    ntc ntcVar6 = i23 < arrayList9.size() ? (ntc) arrayList9.get(i23) : null;
                                    if (ntcVar6 != null && ntcVar6.b && Math.abs(ntcVar6.f - ntcVar5.f) < 1.0f) {
                                        ntcVar5.l = ntcVar6.d;
                                    }
                                }
                            }
                            f1bVar3.a();
                            f1bVar3.e(this.M);
                            f1bVar3.b = hp3.k(this.M);
                            float f9 = 10.0f;
                            f1bVar3.R = pl.M(10.0f);
                            int size5 = arrayList9.size();
                            int i24 = i14;
                            int i25 = i24;
                            while (i25 < size5) {
                                Object obj3 = arrayList9.get(i25);
                                i25++;
                                ntc ntcVar7 = (ntc) obj3;
                                int indexOf = str3.indexOf(ntcVar7.a, i24);
                                int length2 = ntcVar7.a.length() + indexOf;
                                if (!ntcVar7.b) {
                                    spannableString.setSpan(new ForegroundColorSpan(i14), indexOf, length2, 33);
                                }
                                i24 = length2;
                                i14 = 0;
                            }
                            textPaint.setAlpha(es7.d4);
                            StaticLayout b = b(spannableString, textPaint);
                            try {
                                bitmap = Bitmap.createBitmap(b.getWidth() + pl.M(4.0f), Math.max(1, b.getHeight()), Bitmap.Config.ARGB_8888);
                                try {
                                    b.draw(new Canvas(bitmap));
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    int[] iArr6 = new int[width * height];
                                    try {
                                        bitmap.getPixels(iArr6, 0, width, 0, 0, width, height);
                                        int i26 = width;
                                        int max = Math.max(1, Math.round(pl.p * 0.8f));
                                        int i27 = 0;
                                        for (int i28 = 0; i28 < height; i28 += max) {
                                            for (int i29 = 0; i29 < i26; i29 += max) {
                                                if ((iArr6[(i28 * i26) + i29] >>> 24) > 90) {
                                                    i27++;
                                                }
                                            }
                                        }
                                        float f10 = i27 > 1400 ? 1400.0f / i27 : 1.0f;
                                        float f11 = pl.p;
                                        int i30 = 0;
                                        while (i30 < height) {
                                            float f12 = f9;
                                            float f13 = i30;
                                            float f14 = this.J2;
                                            float f15 = max;
                                            if (f13 >= f14 - f15 && f13 <= f14 + this.K2 + f15) {
                                                int i31 = 0;
                                                while (i31 < i26) {
                                                    f1bVar = f1bVar3;
                                                    if ((iArr6[(i30 * i26) + i31] >>> 24) > 90) {
                                                        try {
                                                            if (f1bVar.d() <= f10) {
                                                                float f16 = i31;
                                                                int size6 = arrayList9.size();
                                                                i2 = i26;
                                                                int i32 = 0;
                                                                ntc ntcVar8 = null;
                                                                while (i32 < size6) {
                                                                    Object obj4 = arrayList9.get(i32);
                                                                    int i33 = i32 + 1;
                                                                    ntc ntcVar9 = (ntc) obj4;
                                                                    float f17 = f13;
                                                                    if (ntcVar9.b && f17 >= ntcVar9.f && f17 <= ntcVar9.g && f16 >= ntcVar9.d - pl.M(2.0f)) {
                                                                        if (ntcVar8 != null) {
                                                                            ntcVar = ntcVar9;
                                                                            if (ntcVar9.d > ntcVar8.d) {
                                                                            }
                                                                        } else {
                                                                            ntcVar = ntcVar9;
                                                                        }
                                                                        ntcVar8 = ntcVar;
                                                                    }
                                                                    i32 = i33;
                                                                    f13 = f17;
                                                                }
                                                                f4 = f13;
                                                                float f18 = ntcVar8 != null ? ntcVar8.j : 0.0f;
                                                                if (ntcVar8 != null) {
                                                                    float f19 = ntcVar8.d;
                                                                    f5 = f18;
                                                                    f6 = Math.max(0.0f, Math.min(1.0f, (f16 - f19) / Math.max(1.0f, ntcVar8.l - f19)));
                                                                } else {
                                                                    f5 = f18;
                                                                    f6 = 0.0f;
                                                                }
                                                                if (ntcVar8 != null && ntcVar8.m) {
                                                                    f6 = 1.0f - f6;
                                                                }
                                                                f1bVar.h(((f1bVar.d() - 0.5f) * f15) + this.H2 + f16, ((f1bVar.d() - 0.5f) * f15) + this.I2 + f4, ((f1bVar.d() * 30.0f) + 8.0f) * f11, (-((f1bVar.d() * 26.0f) + f12)) * f11, (f1bVar.d() * 0.34f) + 0.32f, (f6 * 0.12f) + f5);
                                                                i31 += max;
                                                                f1bVar3 = f1bVar;
                                                                i26 = i2;
                                                                f13 = f4;
                                                            }
                                                        } catch (Throwable unused) {
                                                            f1bVar3 = f1bVar;
                                                            bitmap = bitmap;
                                                            if (bitmap != null) {
                                                                bitmap.recycle();
                                                            }
                                                            this.C2 = SystemClock.uptimeMillis();
                                                            this.z2 = true;
                                                            arrayList2.clear();
                                                            ntc ntcVar10 = null;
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
                                                    f1bVar3 = f1bVar;
                                                    i26 = i2;
                                                    f13 = f4;
                                                }
                                            }
                                            i30 += max;
                                            f1bVar3 = f1bVar3;
                                            f9 = f12;
                                            i26 = i26;
                                        }
                                        f1bVar = f1bVar3;
                                        float M = pl.M(3.0f);
                                        int size7 = arrayList9.size();
                                        int i34 = 0;
                                        while (i34 < size7) {
                                            Object obj5 = arrayList9.get(i34);
                                            i34++;
                                            ntc ntcVar11 = (ntc) obj5;
                                            if (ntcVar11.b) {
                                                float f20 = ntcVar11.f;
                                                float f21 = N3;
                                                float f22 = f20 + f21;
                                                float f23 = ntcVar11.g - f21;
                                                float f24 = this.J2;
                                                if (f23 >= f24 && f22 <= f24 + this.K2) {
                                                    float f25 = ntcVar11.d;
                                                    boolean r = r(ntcVar11);
                                                    float f26 = M3;
                                                    float f27 = f25 - (r ? f26 : 0.0f);
                                                    float f28 = ntcVar11.l;
                                                    if (!q(ntcVar11)) {
                                                        f26 = 0.0f;
                                                    }
                                                    float f29 = f28 + f26;
                                                    float f30 = M / 2.0f;
                                                    float f31 = f22 + f30;
                                                    while (f31 < f23) {
                                                        float f32 = f27 + f30;
                                                        while (f32 < f29) {
                                                            if (f1bVar.d() > 0.5f) {
                                                                f3 = M;
                                                                i = size7;
                                                                f1bVar2 = f1bVar;
                                                            } else {
                                                                f3 = M;
                                                                float f33 = ntcVar11.d;
                                                                i = size7;
                                                                float max2 = Math.max(0.0f, Math.min(1.0f, (f32 - f33) / Math.max(1.0f, ntcVar11.l - f33)));
                                                                if (ntcVar11.m) {
                                                                    max2 = 1.0f - max2;
                                                                }
                                                                f1bVar.h(((f1bVar.d() - 0.5f) * f3) + this.H2 + f32, ((f1bVar.d() - 0.5f) * f3) + this.I2 + f31, ((f1bVar.d() * 22.0f) + 6.0f) * f11, (-((f1bVar.d() * 20.0f) + 8.0f)) * f11, (f1bVar.d() * 0.3f) + 0.26f, (max2 * 0.12f) + ntcVar11.j);
                                                                f1bVar2 = f1bVar;
                                                            }
                                                            f32 += f3;
                                                            f1bVar = f1bVar2;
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
                                        f1bVar3 = f1bVar;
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
                        ntc ntcVar102 = null;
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
                                    ntc ntcVar12 = (ntc) obj6;
                                    if (!ntcVar12.b || !this.A2) {
                                        int indexOf2 = str4.indexOf(ntcVar12.a, i35);
                                        if (indexOf2 < 0) {
                                            this.z2 = false;
                                            break;
                                        }
                                        int length3 = ntcVar12.a.length() + indexOf2;
                                        int lineForOffset3 = this.Q0.getLineForOffset(indexOf2);
                                        ntcVar12.h = this.Q0.getPrimaryHorizontal(indexOf2);
                                        ntcVar12.i = this.Q0.getLineBaseline(lineForOffset3);
                                        ntcVar12.p = indexOf2;
                                        ntcVar12.k = textPaint.measureText(ntcVar12.a);
                                        ntcVar12.q = false;
                                        int i37 = 0;
                                        while (true) {
                                            int i38 = i37 + 1;
                                            int[] iArr7 = this.f1;
                                            if (i38 >= iArr7.length) {
                                                break;
                                            }
                                            if (indexOf2 >= iArr7[i37] && indexOf2 < iArr7[i38]) {
                                                ntcVar12.q = true;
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
                                            boolean z7 = ((ntc) obj7).c;
                                        }
                                        SpannableString spannableString2 = new SpannableString(str4);
                                        u(false, 0.14f);
                                        int size10 = arrayList9.size();
                                        int i40 = 0;
                                        while (i40 < size10) {
                                            Object obj8 = arrayList9.get(i40);
                                            i40++;
                                            ntc ntcVar13 = (ntc) obj8;
                                            if (ntcVar13.c) {
                                                this.D2 = Math.max(this.D2, ntcVar13.j + 0.26f + 0.12f + 0.45f);
                                            } else {
                                                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(0);
                                                int i41 = ntcVar13.p;
                                                spannableString2.setSpan(foregroundColorSpan, i41, ntcVar13.a.length() + i41, 33);
                                            }
                                        }
                                        f1bVar3.a();
                                        f1bVar3.e(this.M);
                                        f1bVar3.b = hp3.k(this.M);
                                        f1bVar3.R = 0.0f;
                                        textPaint.setAlpha(es7.d4);
                                        StaticLayout b2 = b(spannableString2, textPaint);
                                        try {
                                            createBitmap = Bitmap.createBitmap(b2.getWidth() + pl.M(f), Math.max(1, b2.getHeight()), Bitmap.Config.ARGB_8888);
                                        } catch (Throwable unused5) {
                                            bitmap2 = null;
                                        }
                                        try {
                                            b2.draw(new Canvas(createBitmap));
                                            int width2 = createBitmap.getWidth();
                                            int height2 = createBitmap.getHeight();
                                            int[] iArr8 = new int[width2 * height2];
                                            createBitmap.getPixels(iArr8, 0, width2, 0, 0, width2, height2);
                                            int max3 = Math.max(1, Math.round(pl.p * 0.8f));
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
                                                    if ((iArr8[(i45 * width2) + i46] >>> 24) <= 90 || f1bVar3.d() > f35 || (this.F2 + 1) * 3 > this.E2.length) {
                                                        i3 = max3;
                                                    } else {
                                                        int size11 = arrayList9.size();
                                                        ntc ntcVar14 = ntcVar102;
                                                        int i47 = 0;
                                                        while (i47 < size11) {
                                                            Object obj9 = arrayList9.get(i47);
                                                            i47++;
                                                            ntc ntcVar15 = (ntc) obj9;
                                                            if (ntcVar15.c) {
                                                                StaticLayout staticLayout4 = this.Q0;
                                                                i4 = max3;
                                                                if (i45 >= staticLayout4.getLineTop(staticLayout4.getLineForOffset(ntcVar15.p))) {
                                                                    StaticLayout staticLayout5 = this.Q0;
                                                                    if (i45 <= staticLayout5.getLineBottom(staticLayout5.getLineForOffset(ntcVar15.p)) && i46 >= ntcVar15.h - pl.M(f2) && (ntcVar14 == null || ntcVar15.h > ntcVar14.h)) {
                                                                        ntcVar14 = ntcVar15;
                                                                    }
                                                                }
                                                            } else {
                                                                i4 = max3;
                                                            }
                                                            max3 = i4;
                                                        }
                                                        i3 = max3;
                                                        if (ntcVar14 != null) {
                                                            float f36 = i46;
                                                            float max4 = Math.max(0.0f, Math.min(1.0f, (f36 - ntcVar14.h) / Math.max(1.0f, ntcVar14.k)));
                                                            if (ntcVar14.m) {
                                                                max4 = 1.0f - max4;
                                                            }
                                                            float[] fArr2 = this.E2;
                                                            int i48 = this.F2;
                                                            int i49 = i48 * 3;
                                                            fArr2[i49] = f36;
                                                            fArr2[i49 + 1] = i45;
                                                            fArr2[i49 + 2] = (max4 * 0.12f) + ntcVar14.j;
                                                            this.F2 = i48 + 1;
                                                        }
                                                    }
                                                    i46 += i3;
                                                    max3 = i3;
                                                    ntcVar102 = null;
                                                }
                                                i45 += max3;
                                                ntcVar102 = null;
                                            }
                                            float[] fArr3 = this.E2;
                                            Integer[] numArr = new Integer[this.F2];
                                            for (int i50 = 0; i50 < this.F2; i50++) {
                                                numArr[i50] = Integer.valueOf(i50);
                                            }
                                            Arrays.sort(numArr, new ko3(fArr3, (byte) 5));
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
                    mtc mtcVar3 = (mtc) arrayList3.get(size12);
                    if (mtcVar3.a >= i55 || j3 - mtcVar3.c > j2) {
                        arrayList3.remove(size12);
                    } else if (mtcVar3.b > i55) {
                        mtcVar3.b = i55;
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
                    mtc mtcVar4 = new mtc();
                    mtcVar4.a = i55;
                    mtcVar4.b = i56;
                    mtcVar4.d = i55 < str3.length() ? 0.8f : 0.0f;
                    mtcVar4.c = (Math.min(i53, 5) * 40) + j3;
                    arrayList3.add(mtcVar4);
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
                int e = this.M ? hp3.e(-10777345) : this.O | (-16777216);
                int e2 = this.M ? hp3.e(-6128385) : mo2.f(0.3f, this.O | (-16777216), -1);
                float f = this.M ? 0.6f : 0.95f;
                int f2 = mo2.f(f, this.N, e);
                int f3 = mo2.f(f, this.N, e2);
                this.B3 = new LinearGradient(0.0f, 0.0f, pl.M(150.0f), 0.0f, new int[]{this.N, f2, mo2.f(0.5f, f2, f3), f3, this.N}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.MIRROR);
            }
            float f4 = (j - this.s2) / 1000.0f;
            if (this.C3 == null) {
                int e3 = this.M ? hp3.e(-10777345) : this.O | (-16777216);
                int e4 = this.M ? hp3.e(-6128385) : mo2.f(0.3f, e3, -1);
                float M = pl.M(140.0f);
                int i = this.N;
                this.C3 = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{i, e3, e4, e3, i}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
            }
            float max = Math.max(pl.M(140.0f), this.a1);
            float f5 = (f4 % 1.4f) / 1.4f;
            float f6 = (3.0f - (f5 * 2.0f)) * f5 * f5;
            Matrix matrix = this.D3;
            matrix.reset();
            matrix.setRotate(12.0f);
            matrix.postTranslate(ep9.u(max, pl.M(140.0f), f6, -pl.M(140.0f)), 0.0f);
            this.C3.setLocalMatrix(matrix);
            this.d.setShader(this.C3);
        }
    }

    public final void F() {
        if (this.I == null) {
            d5d d5dVar = this.a;
            this.I = d5dVar.d(this);
            this.J = d5dVar.d(this);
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
            ey eyVar = this.D1;
            if (eyVar == null) {
                eyVar = new ey(this, this.e.getTextSize());
                this.D1 = eyVar;
            }
            eyVar.j(qf6.M0(2131744952, null), false);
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
        f1b f1bVar;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        ntc ntcVar;
        float f9;
        char c;
        ntc ntcVar2;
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
            ntc ntcVar3 = (ntc) arrayList.get(i3);
            if (ntcVar3.c) {
                float max = Math.max(f14, Math.min(f13, ((f11 - ntcVar3.j) - 0.26f) / 0.12f));
                if (max <= f14) {
                    i3 = i4;
                } else {
                    float M = pl.M(10.0f);
                    float f15 = ntcVar3.h;
                    float f16 = ntcVar3.k;
                    float f17 = (M + f16) * max;
                    float f18 = f17 + f15;
                    f4 = f12;
                    if (ntcVar3.m) {
                        f15 += f16;
                    } else {
                        f17 = pl.M(4.0f);
                    }
                    float f19 = f15 - f17;
                    float max2 = Math.max(f14, Math.min(f13, (((f11 - ntcVar3.j) - 0.26f) - 0.12f) / 0.45f));
                    f5 = f13;
                    textPaint.setColor(mo2.f(zzb.z(max2, 2.0f, 3.0f, max2 * max2), this.O, ntcVar3.q ? L3 : this.N));
                    textPaint.setAlpha((int) (255.0f * f3 * f5));
                    canvas2.save();
                    canvas2.clipRect(f + f19, (f2 + ntcVar3.i) - pl.M(40.0f), ntcVar3.m ? f + ntcVar3.h + ntcVar3.k + pl.M(4.0f) : f + f18, f2 + ntcVar3.i + pl.M(20.0f));
                    canvas2.drawText(ntcVar3.a, f + ntcVar3.h, f2 + ntcVar3.i, textPaint);
                    canvas2.restore();
                    textPaint.setColor(this.N);
                    ntcVar3.n = f + ntcVar3.h;
                    ntcVar3.o = f2 + ntcVar3.i;
                    i3 = i4;
                    f12 = f4;
                    f13 = f5;
                    f14 = 0.0f;
                }
            } else {
                f4 = f12;
                f5 = f13;
                if (ntcVar3.b) {
                    boolean r = r(ntcVar3);
                    float[] fArr = this.P2;
                    if (r) {
                        int indexOf = arrayList.indexOf(ntcVar3);
                        int i5 = indexOf;
                        while (!q((ntc) arrayList.get(i5))) {
                            i5++;
                        }
                        ntc ntcVar4 = (ntc) arrayList.get(i5);
                        float f20 = this.I2;
                        float f21 = ntcVar3.f + f20;
                        float f22 = N3;
                        float f23 = f21 + f22;
                        f9 = 0.5f;
                        float f24 = (f20 + ntcVar3.g) - f22;
                        float f25 = this.H2;
                        c = 1;
                        float f26 = ntcVar3.d + f25;
                        float f27 = M3;
                        float f28 = f25 + ntcVar4.l + f27;
                        RectF rectF = this.N2;
                        rectF.set(f26 - f27, f23, f28, f24);
                        this.Q2.rewind();
                        Path path = this.Q2;
                        float f29 = O3;
                        ntc ntcVar5 = ntcVar3;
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
                            ntc ntcVar6 = (ntc) arrayList.get(i7);
                            H(ntcVar6, f11, fArr);
                            float f31 = fArr[1];
                            float f32 = fArr[0];
                            if (f31 - f32 < 0.5f) {
                                ntcVar2 = ntcVar5;
                                i = i5;
                                f10 = f30;
                            } else {
                                if (f32 <= ntcVar6.d + 0.5f && i7 == indexOf) {
                                    f32 -= f27;
                                }
                                if (f31 >= ntcVar6.l - 0.5f && i7 == i5) {
                                    f31 += f27;
                                }
                                float f33 = this.H2;
                                float f34 = f33 + f32;
                                float f35 = f33 + f31;
                                ntcVar2 = ntcVar5;
                                i = i5;
                                f10 = f30;
                                canvas2 = canvas;
                                canvas2.drawRect(f34, f10, f35, f24, paint);
                            }
                            i7++;
                            f30 = f10;
                            i5 = i;
                            ntcVar5 = ntcVar2;
                        }
                        ntcVar = ntcVar5;
                        canvas2.restore();
                    } else {
                        ntcVar = ntcVar3;
                        f9 = 0.5f;
                        c = 1;
                    }
                    H(ntcVar, f11, fArr);
                    if (Math.min(fArr[c], (ntcVar.d + ntcVar.k) + pl.M(4.0f)) - Math.max(fArr[0], ntcVar.d - pl.M(4.0f)) >= f9) {
                        canvas2.save();
                        float f36 = this.H2;
                        float f37 = fArr[0];
                        float f38 = ntcVar.d;
                        if (f37 <= f38 + f9) {
                            f37 = f38 - pl.M(4.0f);
                        }
                        float f39 = f36 + f37;
                        float M2 = (this.I2 + ntcVar.f) - pl.M(4.0f);
                        float f40 = this.H2;
                        float f41 = fArr[c];
                        if (f41 >= ntcVar.l - f9) {
                            f41 = ntcVar.d + ntcVar.k + pl.M(4.0f);
                        }
                        canvas2.clipRect(f39, M2, f40 + f41, this.I2 + ntcVar.g + pl.M(4.0f));
                        textPaint.setColor(L3);
                        textPaint.setAlpha((int) (f3 * 255.0f));
                        canvas2.drawText(ntcVar.a, this.H2 + ntcVar.d, this.I2 + ntcVar.e, textPaint);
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
                    float f42 = this.H2 + ntcVar3.d;
                    float f43 = this.I2 + ntcVar3.e;
                    float f44 = f + ntcVar3.h;
                    float f45 = f2 + ntcVar3.i;
                    textPaint.setColor((this.A2 || !ntcVar3.q) ? this.N : L3);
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
                            canvas2.drawText(ntcVar3.a, f42, f43, textPaint);
                        }
                        if (max4 > 0.0f) {
                            textPaint.setAlpha((int) (f46 * max4));
                            canvas2.drawText(ntcVar3.a, f44, f45, textPaint);
                        }
                        textPaint.setColor(this.N);
                        ntcVar3.n = f44;
                        ntcVar3.o = f45;
                    } else {
                        f6 = f11;
                        f7 = f5;
                        f8 = 0.0f;
                        float z = en4.z(f44, f42, interpolation, f42);
                        float f48 = (f47 * interpolation) + f43;
                        textPaint.setAlpha((int) f46);
                        canvas2.drawText(ntcVar3.a, z, f48, textPaint);
                        textPaint.setColor(this.N);
                        ntcVar3.n = z;
                        ntcVar3.o = f48;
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
        textPaint.setAlpha(es7.d4);
        float f51 = pl.p;
        while (true) {
            int i8 = this.G2;
            int i9 = this.F2;
            f1bVar = this.R2;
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
                double d = f1bVar.d() * 3.141592653589793d * 2.0d;
                float d2 = ((f1bVar.d() * 18.0f) + 8.0f) * f51;
                this.R2.i((((float) Math.cos(d)) * d2) + f52, a10.x((float) Math.sin(d), d2, 0.7f, f53), f52, f53, ((f1bVar.d() * f50) + 0.8f) * 0.26f);
            }
        }
        if (f49 >= this.D2) {
            this.z2 = false;
            arrayList.clear();
            f1bVar.R = pl.M(10.0f);
        }
    }

    public final boolean I(ntc ntcVar, boolean z) {
        float M;
        float M2;
        if (z) {
            M = ntcVar.f;
            M2 = ntcVar.g;
        } else {
            M = ntcVar.i - pl.M(14.0f);
            M2 = ntcVar.i + pl.M(4.0f);
        }
        if (M2 >= this.g3 - pl.M(2.0f)) {
            return M <= (Math.max(1.0f, this.h3) + this.g3) + ((float) pl.M(2.0f));
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r6 = ((psa) r6).getBackgroundImage();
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
        stb stbVar = this.b;
        int v0 = wtb.v0(i3, stbVar);
        boolean c = hp3.c(v0);
        this.M = c;
        hp3 hp3Var = this.c;
        if (hp3Var.h != c) {
            hp3Var.h = c;
        }
        int i4 = -16777216;
        int v02 = wtb.v0(wtb.Pe, stbVar) | (-16777216);
        hp3.h(v02);
        k63 k63Var = dp3.J0;
        View view = this;
        while (true) {
            i = 0;
            if (view == null) {
                break;
            } else if (view instanceof psa) {
                break;
            } else {
                view = view.getParent() instanceof View ? (View) view.getParent() : null;
            }
        }
        if (i == 0) {
            i = -6440822;
        }
        hp3Var.g(i, v02);
        this.N = wtb.v0(wtb.Le, stbVar) | i2;
        boolean z = this.M;
        this.O = z ? mo2.f(0.12f, v02, -1) : dp3.x(v02, v0, z);
        S3 = this.M ? pl.M(7.0f) : 0.0f;
        this.P = wtb.p1(this.M ? 0.18f : 0.14f, this.O);
        L3 = this.O;
        this.d.setColor(this.N);
        int v03 = wtb.v0(wtb.Me, stbVar);
        TextPaint textPaint = this.e;
        textPaint.setColor(v03);
        this.Q = Color.alpha(textPaint.getColor());
        int v04 = wtb.v0(wtb.G6, stbVar);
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
        hm0 hm0Var = this.I;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        hm0 hm0Var2 = this.J;
        if (hm0Var2 != null) {
            hm0Var2.updateColors();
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
            stb stbVar = this.b;
            if (z) {
                i = wtb.Me;
                v0 = hp3.d(wtb.v0(i, stbVar));
            } else {
                i = wtb.Me;
                v0 = wtb.v0(i, stbVar);
            }
            int i2 = v0 | (-16777216);
            int e = this.M ? hp3.e(-7359233) : mo2.f(0.55f, iArr2[0], iArr2[4]);
            int e2 = this.M ? hp3.e(-7411982) : mo2.f(0.55f, iArr2[1], iArr2[4]);
            int e3 = this.M ? hp3.e(-4940545) : mo2.f(0.55f, iArr2[2], iArr2[4]);
            if (this.M) {
                int e4 = hp3.e(-7359233);
                int e5 = hp3.e(-5650177);
                iArr = new int[]{mo2.f(0.58f, i2, e4), mo2.f(0.45f, i2, e5), mo2.f(0.58f, i2, e4), mo2.f(0.45f, i2, e5)};
            } else {
                int v02 = wtb.v0(i, stbVar);
                int alpha = Color.alpha(v02);
                int[] iArr3 = new int[4];
                iArr3[0] = e;
                iArr3[1] = e2;
                iArr3[2] = e3;
                iArr3[3] = e;
                for (int i3 = 0; i3 < 4; i3++) {
                    iArr3[i3] = mo2.o(mo2.f(0.12f, v02 | (-16777216), iArr3[i3]), alpha);
                }
                iArr = iArr3;
            }
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr, (float[]) null, Shader.TileMode.MIRROR);
            this.N0 = linearGradient;
            TextPaint textPaint = this.e;
            textPaint.setShader(linearGradient);
            textPaint.setColor(-1);
            this.Q = es7.d2;
        }
        float M = pl.M(this.M ? 260.0f : 160.0f);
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
        d5d d5dVar = this.a;
        float max = Math.max(0.0f, Math.min(1.0f, d5dVar != null ? d5dVar.w() : 0.0f));
        this.p1 = max;
        if (d5dVar != null) {
            wtc wtcVar = (wtc) d5dVar.e;
            if (wtcVar.Y != null && Math.abs(max - wtcVar.b0) >= 0.002f) {
                wtcVar.b0 = max;
                if (max <= 0.002f) {
                    wtcVar.Y.setLayerType(0, null);
                } else {
                    int round = Math.round((1.0f - max) * 255.0f);
                    Paint paint = new Paint();
                    paint.setColorFilter(new LightingColorFilter(Color.rgb(round, round, round), 0));
                    wtcVar.Y.setLayerType(2, paint);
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
        float M = rectF.left + pl.M(12.0f);
        int i = (int) M;
        pc pcVar = this.G;
        pcVar.setBounds(i, (int) (centerY - pl.M(12.0f)), pl.M(24.0f) + i, (int) (pl.M(12.0f) + centerY));
        int i2 = (int) (255.0f * f);
        pcVar.setAlpha(i2);
        pcVar.draw(canvas);
        TextPaint textPaint = this.n;
        int alpha = textPaint.getAlpha();
        textPaint.setAlpha(i2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(str, M + pl.M(6.0f) + pl.M(24.0f), zt2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, centerY), textPaint);
        textPaint.setAlpha(alpha);
        boolean isEmpty = this.t1.isEmpty();
        Paint paint = this.u1;
        if (isEmpty) {
            this.t1.moveTo(-pl.O(3.8f), pl.O(1.9f));
            this.t1.lineTo(0.0f, -pl.O(1.9f));
            this.t1.lineTo(pl.O(3.8f), pl.O(1.9f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pl.O(1.75f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }
        float M2 = (((rectF.right - pl.M(10.0f)) - pl.M(14.0f)) - pl.M(8.0f)) - pl.M(1.0f);
        this.w1 = M2;
        int p1 = wtb.p1(0.14f * f, textPaint.getColor());
        Paint paint2 = this.v1;
        paint2.setColor(p1);
        canvas.drawRect(M2, rectF.centerY() - pl.M(10.0f), M2 + pl.M(1.0f), rectF.centerY() + pl.M(10.0f), paint2);
        paint.setColor(textPaint.getColor());
        paint.setAlpha(i2);
        canvas.save();
        canvas.translate((rectF.right - pl.M(10.0f)) - pl.M(7.0f), rectF.centerY());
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
                LinearGradient linearGradient2 = new LinearGradient(-1.0f, 0.0f, 1.0f, 0.0f, new int[]{hp3.e(-7447553), hp3.e(-13649665), hp3.e(-13665281)}, (float[]) null, Shader.TileMode.MIRROR);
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
            paint3.setStrokeWidth(Math.max(1.0f, pl.O(0.8f)));
            paint3.setAlpha(i);
            canvas.drawCircle(f, f2, f3 - pl.O(0.4f), paint3);
        }
    }

    public final void g(Canvas canvas, hm0 hm0Var, RectF rectF, float f) {
        float height = rectF.height() / 2.0f;
        if (hm0Var != null) {
            hm0Var.s(height);
            hm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            hm0Var.setAlpha((int) (f * 255.0f));
            hm0Var.draw(canvas);
            return;
        }
        int i = this.M ? es7.t3 : es7.K3;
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
        int M = (int) (rectF.left + pl.M(12.0f));
        int M2 = (int) (centerY - pl.M(9.0f));
        this.R1.setBounds(M, M2, pl.M(18.0f) + M, pl.M(18.0f) + M2);
        this.R1.draw(canvas);
        float M4 = (rectF.right - pl.M(13.0f)) - pl.M(4.0f);
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, M4 - pl.M(8.0f), rectF.bottom);
        int alpha = textPaint2.getAlpha();
        float M5 = rectF.left + pl.M(12.0f) + pl.M(18.0f) + pl.M(6.0f);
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
            float M6 = pl.M(36.0f);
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
        float B = zt2.B(fontMetrics.ascent, fontMetrics.descent, f2, centerY);
        if (z2 && this.M) {
            if (this.W1 == null) {
                int color2 = textPaint2.getColor() | (-16777216);
                int f4 = mo2.f(0.4f, color2, hp3.e(-7359233));
                z = z2;
                this.W1 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{f4, mo2.f(0.28f, color2, hp3.e(-5650177)), f4}, (float[]) null, Shader.TileMode.MIRROR);
            } else {
                z = z2;
            }
            float M7 = pl.M(200.0f);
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
            textPaint2.setAlpha((int) zzb.f(this.M1, 0.5f, 0.5f, f3));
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
            this.t1.moveTo(-pl.O(3.8f), pl.O(1.9f));
            this.t1.lineTo(0.0f, -pl.O(1.9f));
            this.t1.lineTo(pl.O(3.8f), pl.O(1.9f));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pl.O(1.75f));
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
            if (textPaint.measureText(this.B1) + pl.M(6.0f) + pl.M(18.0f) + pl.M(12.0f) + pl.M(8.0f) + pl.M(8.0f) + pl.M(13.0f) > (rectF.right - (((rectF.left + pl.M(2.0f)) + i) + pl.M(8.0f))) - ((this.T || !z) ? 0.0f : (textPaint.measureText(qf6.M0(2131745353, null)) + (pl.M(8.0f) + (pl.M(22.0f) + (pl.M(12.0f) + pl.M(8.0f))))) + pl.M(16.0f))) {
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
        float M = pl.M(36.0f);
        float M2 = rectF.top - pl.M(8.0f);
        float f7 = this.G1;
        float z2 = zzb.z(f7, 2.0f, 3.0f, f7 * f7);
        int color = textPaint.getColor();
        float M4 = rectF.left + pl.M(2.0f);
        float f8 = M2 - M;
        float f9 = i + M4;
        RectF rectF2 = this.P1;
        rectF2.set(M4, f8, f9, M2);
        hm0 hm0Var = this.c2;
        d5d d5dVar = this.a;
        if (hm0Var == null) {
            this.c2 = d5dVar.d(this);
        }
        canvas.save();
        float f10 = 1.0f - z2;
        canvas.translate(0.0f, pl.M(f3) * f10);
        float f11 = (z2 * 0.1f) + 0.9f;
        float z3 = zzb.z(this.I1, 0.06f, 1.0f, f11);
        canvas.scale(z3, z3, rectF2.centerX(), rectF2.centerY());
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
        int M5 = pl.M(18.5f);
        float f12 = M5 / 2.0f;
        float f13 = centerX - f12;
        float f14 = centerY - f12;
        this.S1.setBounds(Math.round(f13), Math.round(f14), Math.round(f13) + M5, Math.round(f14) + M5);
        float O = pl.O(0.05f);
        int i2 = 0;
        while (i2 < 4) {
            canvas.save();
            canvas.translate(i2 == 0 ? -O : i2 == 1 ? O : 0.0f, i2 == 2 ? -O : i2 == 3 ? O : 0.0f);
            this.S1.draw(canvas);
            canvas.restore();
            i2++;
        }
        canvas.restore();
        float M6 = rectF2.right + pl.M(8.0f);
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
                    this.b2 = d5dVar.d(this);
                }
                canvas.save();
                canvas.translate(0.0f, pl.M(f3) * f10);
                float z4 = zzb.z(this.H1, 0.04f, 1.0f, f11);
                canvas.scale(z4, z4, rectF3.left + pl.M(18.0f), rectF3.bottom);
                if (!this.m1) {
                    g(canvas, this.b2, rectF3, f15);
                    h(canvas, rectF3, f15);
                }
                canvas.restore();
            }
        } else {
            f5 = 0.01f;
            float x = dq1.x(this.a0, 0.5f, 1.0f, 0.0f);
            if (x > 0.0f) {
                canvas.save();
                canvas.clipPath(this.s1);
                h(canvas, rectF3, zzb.z(x, 2.0f, 3.0f, f * x * x));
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
        String M0 = qf6.M0(2131745353, null);
        float M7 = s + pl.M(8.0f);
        rectF4.set(M7, f8, textPaint.measureText(M0) + pl.M(12.0f) + M7 + pl.M(f4) + pl.M(8.0f) + pl.M(16.0f), M2);
        if (this.d2 == null) {
            this.d2 = d5dVar.d(this);
        }
        float f16 = this.K1;
        float z5 = zzb.z(f16, 2.0f, 3.0f, f16 * f16);
        float f17 = f16 * f * max;
        canvas.save();
        float z6 = zzb.z(this.J1, 0.04f, 1.0f, (z5 * 0.4f) + 0.6f);
        canvas.scale(z6, z6, rectF4.left, rectF4.centerY());
        g(canvas, this.d2, rectF4, f17);
        Drawable drawable2 = this.T1;
        if (drawable2 == null) {
            drawable2 = getContext().getResources().getDrawable(R.drawable.voice_field_send_text).mutate();
            this.T1 = drawable2;
        }
        drawable2.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        int i3 = (int) (f17 * 255.0f);
        this.T1.setAlpha(i3);
        int M8 = (int) (rectF4.left + pl.M(12.0f));
        int centerY2 = (int) (rectF4.centerY() - pl.M(11.0f));
        this.T1.setBounds(M8, centerY2, pl.M(f4) + M8, pl.M(f4) + centerY2);
        this.T1.draw(canvas);
        int alpha = textPaint.getAlpha();
        textPaint.setAlpha(i3);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(M0, rectF4.left + pl.M(12.0f) + pl.M(f4) + pl.M(8.0f), zt2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rectF4.centerY()), textPaint);
        textPaint.setAlpha(alpha);
        canvas.restore();
    }

    public final void j(Canvas canvas, float f) {
        float f2;
        float f3;
        float M;
        float f4 = this.a0;
        float M2 = pl.M(36.0f);
        String M0 = qf6.M0(this.q2 ? 2131744963 : 2131744964, null);
        float m = m();
        RectF rectF = this.j0;
        float M4 = rectF.left + pl.M(2.0f);
        float M5 = rectF.top - pl.M(8.0f);
        d5d d5dVar = this.a;
        boolean z = d5dVar.z();
        int i = this.U1;
        if (z) {
            float M6 = i + M4 + pl.M(8.0f);
            f2 = 2.0f;
            if (m() + ((!this.r2 || this.q2) ? 0 : pl.M(36.0f) + pl.M(6.0f)) + M6 <= rectF.right - pl.M(56.0f)) {
                M4 = M6;
                M = 0.0f;
            } else {
                M = pl.M(8.0f) + M2;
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
        if (!d5dVar.z() || this.N1 || this.m1) {
            f3 = 0.04f;
        } else {
            f3 = 0.04f;
            if (Math.abs(rectF2.left - (((rectF.left + pl.M(f2)) + i) + pl.M(8.0f))) < 1.0f && Math.abs(M5 - (rectF.top - pl.M(8.0f))) < 1.0f) {
                this.q1 = true;
                float z2 = zzb.z(f4, f2, 3.0f, f4 * f4);
                float f5 = rectF2.left;
                float f6 = rectF2.top;
                float s = ((m - s()) * z2) + s() + f5;
                float f7 = rectF2.bottom;
                RectF rectF3 = this.r1;
                rectF3.set(f5, f6, s, f7);
                float f8 = 1.0f - (this.d0 * 0.04f);
                canvas.save();
                canvas.scale(f8, f8, rectF2.left + pl.M(18.0f), rectF2.bottom);
                hm0 hm0Var = this.J;
                if (hm0Var == null) {
                    hm0Var = d5dVar.d(this);
                    this.J = hm0Var;
                }
                g(canvas, hm0Var, rectF3, f);
                float max = Math.max(0.0f, Math.min(1.0f, (f4 - 0.35f) / 0.55f));
                if (max > 0.0f) {
                    canvas.save();
                    this.s1.rewind();
                    this.s1.addRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.s1);
                    e(canvas, M0, zzb.z(max, 2.0f, 3.0f, f * max * max));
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
        boolean z3 = this.T;
        RectF rectF4 = this.m0;
        if (z3) {
            float f11 = rectF2.left;
            float f12 = rectF2.bottom;
            rectF4.set(f11, f12 - sin, max2 + f11, f12);
        } else {
            float width = rectF2.width();
            float z4 = zzb.z(f4, 2.0f, 3.0f, f4 * f4);
            float f13 = f * z4;
            float f14 = (z4 * 0.1f) + 0.9f;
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
        canvas.scale(f17, f17, rectF2.left + pl.M(18.0f), rectF2.bottom);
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
            int i2 = this.M ? es7.t3 : es7.K3;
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
        d5d d5dVar = this.a;
        if (drawable == null) {
            this.x2 = getContext().getResources().getDrawable(R.drawable.chats_undo).mutate();
            hm0 d = d5dVar.d(this);
            this.y2 = d;
            if (d != null) {
                d.s(pl.M(18.0f));
            }
        }
        float M = pl.M(36.0f);
        RectF rectF2 = this.k0;
        rectF.set(rectF2.right + pl.M(6.0f), rectF2.top, rectF2.right + pl.M(6.0f) + M, rectF2.top + M);
        float max = Math.max(0.0f, Math.min(1.0f, (this.a0 - 0.62f) / 0.38f));
        float f2 = this.u2;
        float f3 = f * f2 * max;
        if (f3 >= 0.01f) {
            float x = (1.0f - (this.v2 * 0.06f)) * a10.x(f2, 0.3f, max, 0.7f);
            canvas.save();
            canvas.scale(x, x, rectF.centerX(), rectF.centerY());
            hm0 hm0Var = this.y2;
            if (hm0Var != null) {
                hm0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.y2.setAlpha((int) (255.0f * f3));
                this.y2.draw(canvas);
            } else {
                int i = this.M ? es7.t3 : es7.K3;
                Paint paint = this.r;
                paint.setAlpha((int) (i * f3));
                float f4 = M / 2.0f;
                canvas.drawRoundRect(rectF, f4, f4, paint);
            }
            ((wtc) d5dVar.e).b.getClass();
            this.x2.setColorFilter(new PorterDuffColorFilter((-16777216) | this.n.getColor(), PorterDuff.Mode.SRC_IN));
            float M2 = pl.M(24.0f) / 2.0f;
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
        paint.setStrokeWidth(pl.O(2.0f));
        paint.setColor(-1);
        paint.setAlpha((int) (f3 * 255.0f));
        float f5 = zzb.f(f4, 0.3f, 0.7f, pl.O(8.5f));
        RectF rectF = this.p2;
        rectF.set(f - f5, f2 - f5, f + f5, f2 + f5);
        long j2 = j - this.g2;
        float f6 = ((j2 % 1400) / 1400.0f) * 2.0f;
        float min = Math.min(1.0f, f6);
        float z = zzb.z(min, 2.0f, 3.0f, min * min);
        float max = Math.max(0.0f, f6 - 1.0f);
        float f7 = ((j2 / 1400) % 18) * 220.0f;
        float z2 = (zzb.z(max, 2.0f, 3.0f, max * max) * 220.0f) + f7;
        canvas.drawArc(rectF, (((((j2 % 6000) / 6000.0f) * 360.0f) * 5.0f) + z2) % 360.0f, (((z * 220.0f) + f7) + 30.0f) - z2, false, paint);
    }

    public final float m() {
        return this.n.measureText(qf6.M0(this.q2 ? 2131744963 : 2131744964, null)) + pl.M(6.0f) + pl.M(24.0f) + pl.M(12.0f) + pl.M(12.0f) + pl.M(1.0f) + pl.M(8.0f) + pl.M(14.0f) + pl.M(10.0f);
    }

    public final boolean n() {
        long uptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList = this.d1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (uptimeMillis - ((mtc) obj).c < 1520) {
                return true;
            }
        }
        return false;
    }

    public final void o(ntc ntcVar, ArrayList arrayList, int i) {
        if (arrayList == null || i >= arrayList.size()) {
            return;
        }
        float[] fArr = (float[]) arrayList.get(i);
        if (Float.isNaN(fArr[0])) {
            return;
        }
        float f = fArr[1] - this.f3;
        float f2 = ntcVar.e;
        float f3 = f - f2;
        ntcVar.d = fArr[0] - this.e3;
        ntcVar.e = f2 + f3;
        ntcVar.f += f3;
        ntcVar.g += f3;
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
        float d;
        float max;
        float max2;
        float f6;
        Canvas canvas2;
        float f7;
        float f8;
        boolean z;
        TextPaint textPaint2;
        float f9;
        d5d d5dVar;
        RectF rectF;
        float f10;
        float f11;
        float f12;
        long j2;
        ArrayList arrayList;
        otc otcVar;
        ArrayList arrayList2;
        float f13;
        float f14;
        boolean z2;
        RectF rectF2;
        d5d d5dVar2;
        long j3;
        f1b f1bVar;
        boolean z3;
        boolean z4;
        float f15;
        d5d d5dVar3;
        float f16;
        float f17;
        float f18;
        RectF rectF3;
        float f19;
        otc otcVar2;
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
        float w = z5 ? x07.w(min, 0.3f, f38, 1.0f) : dq1.x(min, 0.26f, f38, 0.0f);
        this.W = w;
        boolean z6 = this.R;
        d5d d5dVar4 = this.a;
        byte b = 0;
        if (!z6 && w <= 0.0f) {
            d5dVar4.H(Float.NaN, 0.0f);
            this.g0 = 0L;
            this.n0 = false;
            post(new ktc(this, b));
            return;
        }
        boolean z7 = this.T;
        float f39 = this.a0;
        this.a0 = z7 ? x07.w(min, 0.32f, f39, 1.0f) : dq1.x(min, 0.2f, f39, 0.0f);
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
        boolean z8 = d5dVar4.s() >= 0.0f;
        float M4 = pl.M(16.0f);
        boolean z9 = this.T;
        float f43 = K3;
        float M5 = M4 + ((!z9 || (!z8 && this.P0.isEmpty())) ? 0.0f : (((J3 * 2.0f) + f43) + pl.M(8.0f)) - pl.M(16.0f));
        boolean z10 = this.T;
        RectF rectF6 = this.i0;
        boolean v = d5dVar4.v(rectF6, z10);
        boolean z11 = this.n0;
        if (v) {
            if (!z11) {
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
            this.o0 = en4.z(f47, f46, pow, f46);
            float f48 = this.w0;
            float f49 = this.z0;
            this.p0 = en4.z(f49, f48, pow, f48);
            float f50 = this.x0;
            float f51 = this.A0;
            this.u0 = en4.z(f51, f50, pow, f50);
            if (min2 >= 1.0f) {
                this.o0 = f47;
                this.p0 = f49;
                this.u0 = f51;
            }
            this.o1 = Math.abs(rectF6.bottom - this.q0) > 0.5f;
            this.q0 = rectF6.bottom;
        } else {
            j = 0;
            if (!z11) {
                postInvalidateOnAnimation();
                return;
            }
        }
        float x = d5dVar4.x();
        TextPaint textPaint3 = this.d;
        float abs = Math.abs(textPaint3.getTextSize() - x);
        TextPaint textPaint4 = this.e;
        if (abs > 0.5f) {
            textPaint3.setTextSize(x);
            textPaint4.setTextSize(x);
            this.S0 = null;
            this.a1 = 0;
        }
        boolean z12 = d5dVar4.s() >= 0.0f;
        boolean z13 = z12 || !this.P0.isEmpty();
        float f52 = this.a0;
        float z14 = zzb.z(f52, 2.0f, 3.0f, f52 * f52);
        float M6 = pl.M(16.0f);
        float f53 = this.u0;
        float f54 = ((this.z0 - this.y0) - M6) - this.A0;
        boolean z15 = z13;
        long j5 = this.B0;
        boolean z16 = j5 == j || uptimeMillis - j5 >= 320;
        if (!this.T && z16 && uptimeMillis - this.D0 > 250) {
            this.C0 = f54;
        }
        float M7 = pl.M(40.0f);
        float f55 = this.C0;
        if (f55 > 0.0f) {
            f54 = Math.min(f55, f54 + (this.T ? 0 : pl.M(400.0f)));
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
            this.S0 = b(qf6.L0(2131744952), textPaint4);
            i2 = -16777216;
            int v0 = wtb.v0(wtb.Me, this.b);
            textPaint5.setTextSize(textPaint4.getTextSize());
            if (this.M) {
                i = 2131744952;
                v0 = mo2.f(0.3f, hp3.d(v0) | (-16777216), hp3.e(-7359233));
            } else {
                i = 2131744952;
            }
            textPaint5.setColor(v0);
            this.h = Color.alpha(textPaint5.getColor());
            this.T0 = b(qf6.L0(2131744946), textPaint5);
        } else {
            i = 2131744952;
            i2 = -16777216;
        }
        float height = this.S0.getHeight();
        float f56 = height * 6.0f;
        this.t0 = f56;
        float g = dq1.g(pl.M(44.0f), height, 2.0f, pl.M(6.0f));
        float s = d5dVar4.s();
        if (s >= 0.0f) {
            f = Math.max(height, s);
        } else {
            f = this.Q0 != null ? r2.getHeight() : height;
        }
        float min3 = Math.min(f, f56);
        float f57 = f;
        float max4 = Math.max(pl.M(44.0f), (g * 2.0f) + min3);
        if (this.n0) {
            float f58 = this.F0;
            if (f58 >= 0.0f) {
                if (Math.abs(max4 - f58) > 0.5f) {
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
                    float d2 = x07.d(uptimeMillis - this.G0, this.T2 ? this.W2 : 320L, 1.0f, 0.0f);
                    if (this.B2) {
                        float f59 = (uptimeMillis - this.G0) / 1000.0f;
                        interpolation = this.O2.getInterpolation(Math.max(0.0f, Math.min(1.0f, (f59 - 0.08f) / 0.4f)));
                        if (f59 >= 0.48000002f) {
                            this.B2 = false;
                        }
                    } else {
                        interpolation = this.T2 ? U3.getInterpolation(d2) : 1.0f - ((float) Math.pow(1.0f - d2, 3.0d));
                    }
                    float f60 = this.E0;
                    this.r0 = en4.z(this.F0, f60, interpolation, f60);
                } else {
                    f2 = M6;
                    f3 = f53;
                }
                this.n0 = true;
                this.K0 = Math.max(0.0f, f57 - min3);
                if (!Float.isNaN(this.H0) && !this.L0 && this.H0 >= this.K0 - pl.M(4.0f)) {
                    this.H0 = Float.NaN;
                }
                boolean isNaN = Float.isNaN(this.H0);
                float f61 = this.K0;
                float max5 = !isNaN ? f61 : Math.max(0.0f, Math.min(f61, this.H0));
                if (this.L0) {
                    f4 = min;
                    a = a(this.s0, max5, f4, 0.12f);
                } else {
                    a = max5;
                    f4 = min;
                }
                this.s0 = a;
                float f62 = this.o0;
                float f63 = this.q0;
                float f64 = f63 - this.r0;
                float f65 = max5;
                float f66 = this.p0;
                RectF rectF7 = this.j0;
                rectF7.set(f62, f64, f66, f63);
                float min4 = Math.min(pl.M(22.0f), this.r0 / 2.0f);
                float f67 = this.W;
                float z19 = zzb.z(f67, 2.0f, 3.0f, f67 * f67);
                this.E3 = a(this.E3, (this.R || !d5dVar4.C()) ? 0.0f : 1.0f, f4, 0.04f);
                float f68 = !this.R ? z19 : z19 * z19;
                canvas.save();
                float z20 = zzb.z(this.e0, 0.015f, 1.0f, (z19 * 0.06f) + 0.94f);
                if (this.R) {
                    canvas.scale((z19 * 0.08f) + 0.92f, (0.65f * z19) + 0.35f, rectF7.centerX(), rectF7.bottom);
                } else {
                    canvas.translate(0.0f, (1.0f - z19) * pl.M(10.0f));
                    canvas.scale(z20, z20, rectF7.left + pl.M(24.0f), rectF7.bottom);
                }
                if (this.I == null) {
                    if (Math.abs(this.K - min4) > 0.5f) {
                        this.K = min4;
                        this.I.s(min4);
                    }
                    f5 = 255.0f;
                    textPaint = textPaint4;
                    this.I.setBounds((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
                    this.I.setAlpha((int) (f68 * 255.0f));
                    this.I.draw(canvas);
                } else {
                    textPaint = textPaint4;
                    f5 = 255.0f;
                    int i7 = this.M ? es7.t3 : es7.K3;
                    Paint paint = this.r;
                    paint.setAlpha((int) (i7 * f68));
                    canvas.drawRoundRect(rectF7, min4, min4, paint);
                    int i8 = this.M ? 38 : 20;
                    Paint paint2 = this.s;
                    paint2.setAlpha((int) (i8 * f68));
                    canvas.drawRoundRect(rectF7, min4, min4, paint2);
                }
                this.t2 = a(this.t2, !this.q2 ? 1.0f : 0.0f, f4, 0.12f);
                if (!this.T2 || this.U2) {
                    long j6 = this.V2 + ((long) (this.W2 * 0.87f));
                    d = x07.d(uptimeMillis - j6, 580.0f, 1.0f, 0.0f);
                    float f69 = this.X2;
                    max = uptimeMillis >= j6 ? Math.max(f69, Math.min(1.0f, (f4 / 0.12f) + f69)) : Math.min(f69, 1.0f - T3.getInterpolation(d));
                    this.X2 = max;
                    if (d >= 1.0f) {
                        this.X2 = 0.0f;
                        this.U2 = false;
                        max = 0.0f;
                    }
                } else {
                    max = a(this.X2, 0.0f, f4, 0.18f);
                    this.X2 = max;
                }
                max2 = Math.max(this.b0, Math.max(this.t2, max) * 0.85f) * f68;
                if (!this.M || this.b0 >= 0.5f) {
                    if (!this.T2) {
                        float A = A(uptimeMillis);
                        this.U2 = true;
                        f6 = A;
                    } else if (this.U2) {
                        f6 = 1.0f;
                    }
                    if (max2 > 0.002f) {
                        hp3 hp3Var = this.c;
                        hp3Var.i();
                        f8 = 0.002f;
                        hp3Var.H = x07.z(1.0f, this.b0, Math.max(this.t2, this.X2), 1.0f);
                        f7 = f4;
                        f10 = 1.0f;
                        z = z15;
                        textPaint2 = textPaint5;
                        f9 = z14;
                        d5dVar = d5dVar4;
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
                        f9 = z14;
                        d5dVar = d5dVar4;
                        rectF = rectF6;
                        f10 = 1.0f;
                        f11 = min3;
                        f12 = max4;
                        j2 = uptimeMillis;
                    }
                    float f70 = rectF7.left + f2;
                    d5dVar.J(f70, rectF7.top + g, Math.min(rectF7.right - f3, this.a1 + f70), rectF7.bottom - g);
                    arrayList = this.g1;
                    if (!z12 || this.G3) {
                        otcVar = this;
                        arrayList2 = arrayList;
                        f13 = f12;
                        f14 = f68;
                        z2 = z12;
                        rectF2 = rectF7;
                        d5dVar2 = d5dVar;
                        j3 = j2;
                    } else {
                        canvas2.save();
                        canvas2.clipRect(rectF7.left, rectF7.top + pl.M(2.0f), rectF7.right, rectF7.bottom - pl.M(2.0f));
                        float f71 = this.K0;
                        float f72 = this.s0;
                        float f73 = f71 - f72;
                        boolean z21 = f72 > f10 || f73 > f10;
                        if (z21) {
                            arrayList2 = arrayList;
                            f13 = f12;
                            i3 = canvas2.saveLayer(rectF7.left, rectF7.top, rectF7.right, rectF7.bottom, null);
                        } else {
                            arrayList2 = arrayList;
                            f13 = f12;
                            i3 = -1;
                        }
                        float f74 = rectF7.left + f2;
                        float f75 = rectF7.top + g;
                        float f76 = this.s0;
                        float f77 = f75 - f76;
                        this.e3 = f74;
                        this.f3 = f77;
                        this.g3 = f76;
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
                        boolean z22 = (this.R0 == null || this.e1) ? false : true;
                        if (z22 && f25 < 0.5f) {
                            float z23 = zzb.z(f25, 2.0f, 1.0f, f68);
                            if (z23 > 0.005f) {
                                f28 = f11;
                                f30 = f25;
                                f27 = f77;
                                i4 = i3;
                                f26 = f74;
                                f29 = f68;
                                rectF4 = rectF7;
                                canvas3 = canvas;
                                int saveLayerAlpha = canvas3.saveLayerAlpha(rectF7.left, rectF7.top, rectF7.right, rectF7.bottom, (int) (z23 * f5), 31);
                                canvas3.translate(f26, (rectF4.top + g) - Math.max(0.0f, this.R0.getHeight() - f56));
                                textPaint3.setAlpha(es7.d4);
                                this.R0.draw(canvas3);
                                canvas3.restoreToCount(saveLayerAlpha);
                                if (this.Q0 == null) {
                                    if (this.z2) {
                                        float f78 = this.F0;
                                        Canvas canvas6 = canvas3;
                                        float f79 = f26;
                                        long j7 = j2;
                                        float f80 = f29;
                                        G(f79, f78 >= 0.0f ? ((this.q0 - f78) + g) - f65 : f27, f80, j7, canvas6);
                                        otcVar = this;
                                        f31 = f79;
                                        f14 = f80;
                                        d5dVar2 = d5dVar;
                                        f32 = f27;
                                        i5 = es7.d4;
                                        canvas4 = canvas;
                                        z2 = z12;
                                        rectF2 = rectF4;
                                        j3 = j7;
                                    } else {
                                        float f81 = f26;
                                        long j8 = j2;
                                        if (this.T2) {
                                            float f82 = f27;
                                            float f83 = f29;
                                            canvas4 = canvas;
                                            w(canvas4, j8, f81, f82, f83, rectF4.top + g, f28);
                                            otcVar = this;
                                            f14 = f83;
                                            f31 = f81;
                                            f32 = f82;
                                            d5dVar2 = d5dVar;
                                            z2 = z12;
                                            rectF2 = rectF4;
                                            j3 = j8;
                                        } else {
                                            otcVar = this;
                                            f14 = f29;
                                            if (!z22) {
                                                f35 = f14;
                                            } else if (f30 >= 0.5f) {
                                                f35 = Math.min(1.0f, (f30 - 0.5f) * 2.0f) * f14;
                                            } else {
                                                f31 = f81;
                                                d5dVar2 = d5dVar;
                                                f32 = f27;
                                                i5 = es7.d4;
                                                canvas4 = canvas;
                                                z2 = z12;
                                                rectF2 = rectF4;
                                                j3 = j8;
                                            }
                                            if (f35 > 0.005f) {
                                                if (!z22 || f35 >= f14) {
                                                    float f84 = f27;
                                                    z2 = z12;
                                                    f36 = f84;
                                                    canvas5 = canvas;
                                                    rectF5 = rectF4;
                                                    d5dVar2 = d5dVar;
                                                    j3 = j8;
                                                    f37 = f81;
                                                    save = canvas5.save();
                                                } else {
                                                    float f85 = f27;
                                                    z2 = z12;
                                                    f36 = f85;
                                                    f37 = f81;
                                                    rectF5 = rectF4;
                                                    d5dVar2 = d5dVar;
                                                    j3 = j8;
                                                    canvas5 = canvas;
                                                    save = canvas5.saveLayerAlpha(rectF4.left, rectF4.top, rectF4.right, rectF4.bottom, (int) (f35 * f5), 31);
                                                }
                                                canvas5.translate(f37, f36);
                                                otcVar.E(j3);
                                                if (arrayList2.isEmpty()) {
                                                    a2 = 0.0f;
                                                } else {
                                                    a2 = a(otcVar.i1, otcVar.j1 ? 1.0f : 0.0f, f7, 0.1f);
                                                }
                                                otcVar.i1 = a2;
                                                if (!arrayList2.isEmpty()) {
                                                    int i9 = otcVar.P;
                                                    Paint paint3 = otcVar.h1;
                                                    paint3.setColor(i9);
                                                    paint3.setAlpha((int) (Color.alpha(otcVar.P) * f35 * otcVar.i1));
                                                    int size = arrayList2.size();
                                                    int i10 = 0;
                                                    while (i10 < size) {
                                                        Object obj = arrayList2.get(i10);
                                                        i10++;
                                                        int i11 = size;
                                                        float f86 = O3;
                                                        canvas5.drawRoundRect((RectF) obj, f86, f86, paint3);
                                                        size = i11;
                                                    }
                                                }
                                                arrayList3 = arrayList2;
                                                textPaint3.setAlpha(z22 ? es7.d4 : (int) (f14 * f5));
                                                otcVar.Q0.draw(canvas5);
                                                StaticLayout staticLayout3 = otcVar.R0;
                                                if (staticLayout3 != null && otcVar.e1 && staticLayout3.getText().length() == otcVar.Q0.getText().length()) {
                                                    float f87 = f14 * f5;
                                                    textPaint3.setAlpha((int) ((1.0f - zzb.z(f30, 2.0f, 3.0f, f30 * f30)) * f87));
                                                    otcVar.R0.draw(canvas5);
                                                    textPaint3.setAlpha((int) f87);
                                                }
                                                textPaint3.setShader(null);
                                                canvas5.restoreToCount(save);
                                            } else {
                                                float f88 = f27;
                                                z2 = z12;
                                                f36 = f88;
                                                canvas5 = canvas;
                                                rectF5 = rectF4;
                                                d5dVar2 = d5dVar;
                                                arrayList3 = arrayList2;
                                                j3 = j8;
                                                f37 = f81;
                                            }
                                            canvas4 = canvas5;
                                            arrayList2 = arrayList3;
                                            f31 = f37;
                                            f32 = f36;
                                            rectF2 = rectF5;
                                        }
                                    }
                                    textPaint3.setAlpha(i5);
                                    if (otcVar.b0 > 0.01f && otcVar.Q0 != null) {
                                        float min5 = Math.min(1.0f, ((((float) Math.cos(((j3 - otcVar.h0) / 530.0f) * 3.141592653589793d)) * 0.5f) + 0.5f) * 1.6f) * otcVar.b0 * f14;
                                        staticLayout = otcVar.Q0;
                                        if (staticLayout == null) {
                                            M = otcVar.Q0.getLineRight(staticLayout.getLineCount() - 1) + f31 + pl.M(2.0f);
                                            float lineTop = f32 + otcVar.Q0.getLineTop(r2) + pl.M(2.0f);
                                            float lineBottom = (f32 + otcVar.Q0.getLineBottom(r2)) - pl.M(2.0f);
                                            if (M > rectF2.right - pl.M(10.0f)) {
                                                M = rectF2.right - pl.M(10.0f);
                                            }
                                            M2 = lineBottom;
                                            f34 = lineTop;
                                            f33 = 2.0f;
                                        } else {
                                            M = f31 + pl.M(1.0f);
                                            f33 = 2.0f;
                                            float M8 = pl.M(2.0f) + ((rectF2.bottom - g) - height);
                                            M2 = (rectF2.bottom - g) - pl.M(2.0f);
                                            f34 = M8;
                                        }
                                        otcVar.w.setAlpha((int) (min5 * f5));
                                        canvas4.drawRoundRect(M, f34, pl.O(f33) + M, M2, pl.M(1.0f), pl.M(1.0f), otcVar.w);
                                    }
                                    if (z21) {
                                        LinearGradient linearGradient = otcVar.F;
                                        Paint paint4 = otcVar.y;
                                        if (linearGradient == null) {
                                            LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, -16777216, 0, Shader.TileMode.CLAMP);
                                            otcVar.F = linearGradient2;
                                            paint4.setShader(linearGradient2);
                                        }
                                        float M9 = pl.M(18.0f);
                                        Matrix matrix = otcVar.E;
                                        float f89 = 1.0f;
                                        matrix.setScale(1.0f, M9);
                                        matrix.postTranslate(0.0f, rectF2.top + pl.M(2.0f));
                                        otcVar.F.setLocalMatrix(matrix);
                                        float f90 = otcVar.s0;
                                        if (f90 > 1.0f) {
                                            paint4.setAlpha((int) (Math.min(1.0f, f90 / pl.M(8.0f)) * f5));
                                            float f91 = rectF2.left;
                                            float f92 = rectF2.top;
                                            canvas.drawRect(f91, f92, rectF2.right, pl.M(2.0f) + f92 + M9, paint4);
                                            f89 = 1.0f;
                                        }
                                        if (f73 > f89) {
                                            matrix.setScale(f89, -M9);
                                            matrix.postTranslate(0.0f, rectF2.bottom - pl.M(2.0f));
                                            otcVar.F.setLocalMatrix(matrix);
                                            paint4.setAlpha((int) (Math.min(f89, f73 / pl.M(8.0f)) * f5));
                                            canvas.drawRect(rectF2.left, (rectF2.bottom - pl.M(2.0f)) - M9, rectF2.right, rectF2.bottom, paint4);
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
                                    float f93 = f27;
                                    z2 = z12;
                                    otcVar = this;
                                    Canvas canvas7 = canvas3;
                                    float f94 = f26;
                                    RectF rectF8 = rectF4;
                                    ArrayList arrayList4 = arrayList2;
                                    f14 = f29;
                                    d5dVar2 = d5dVar;
                                    j3 = j2;
                                    otcVar.L();
                                    if (otcVar.a0 < 1.0f) {
                                        if (otcVar.D1 == null) {
                                            ey eyVar = new ey(otcVar, textPaint.getTextSize());
                                            otcVar.D1 = eyVar;
                                            String str = otcVar.C1;
                                            if (str == null) {
                                                str = qf6.L0(i);
                                            }
                                            eyVar.j(str, false);
                                        }
                                        ey eyVar2 = otcVar.D1;
                                        ((um) eyVar2.d).d(eyVar2.b);
                                        arrayList2 = arrayList4;
                                        f31 = f94;
                                        f32 = f93;
                                        rectF2 = rectF8;
                                        canvas4 = canvas;
                                        otcVar.D1.d(canvas4, f94 + pl.M(4.0f), f94 + otcVar.a1, rectF8.top + g + (height / 2.0f), textPaint.getTextSize(), textPaint.getColor() | i2, textPaint.getShader(), (int) ((1.0f - otcVar.a0) * otcVar.Q * f14));
                                    } else {
                                        canvas4 = canvas7;
                                        arrayList2 = arrayList4;
                                        f31 = f94;
                                        f32 = f93;
                                        rectF2 = rectF8;
                                    }
                                    float f95 = otcVar.a0;
                                    if (f95 > 0.0f && otcVar.T0 != null) {
                                        textPaint2.setAlpha((int) (otcVar.h * f14 * f95 * (otcVar.M ? 0.8f : 1.0f)));
                                        canvas4.save();
                                        canvas4.translate(f31 + pl.M(4.0f), rectF2.top + g);
                                        otcVar.T0.draw(canvas4);
                                        canvas4.restore();
                                    }
                                }
                                i5 = es7.d4;
                                textPaint3.setAlpha(i5);
                                if (otcVar.b0 > 0.01f) {
                                    float min52 = Math.min(1.0f, ((((float) Math.cos(((j3 - otcVar.h0) / 530.0f) * 3.141592653589793d)) * 0.5f) + 0.5f) * 1.6f) * otcVar.b0 * f14;
                                    staticLayout = otcVar.Q0;
                                    if (staticLayout == null) {
                                    }
                                    otcVar.w.setAlpha((int) (min52 * f5));
                                    canvas4.drawRoundRect(M, f34, pl.O(f33) + M, M2, pl.M(1.0f), pl.M(1.0f), otcVar.w);
                                }
                                if (z21) {
                                }
                                canvas2.restore();
                            }
                        }
                        f26 = f74;
                        i4 = i3;
                        f27 = f77;
                        f28 = f11;
                        f29 = f68;
                        canvas3 = canvas;
                        f30 = f25;
                        rectF4 = rectF7;
                        if (this.Q0 == null) {
                        }
                        i5 = es7.d4;
                        textPaint3.setAlpha(i5);
                        if (otcVar.b0 > 0.01f) {
                        }
                        if (z21) {
                        }
                        canvas2.restore();
                    }
                    f1bVar = otcVar.R2;
                    if (f1bVar.E > 0) {
                        f1bVar.b(canvas2, f14);
                    }
                    if (otcVar.T2 || !otcVar.t3) {
                        z3 = otcVar.q2;
                        if (z3 && otcVar.f2 < 0.01f) {
                            otcVar.g2 = j3;
                        }
                        otcVar.f2 = a(otcVar.f2, z3 ? 1.0f : 0.0f, f7, 0.09f);
                    } else {
                        float f96 = otcVar.r3;
                        otcVar.f2 = 1.0f - Math.max(0.0f, Math.min(1.0f, (((j3 - otcVar.V2) / 1000.0f) - f96) / Math.max(0.12f, otcVar.s3 - f96)));
                    }
                    z4 = z;
                    float a3 = a(otcVar.U0, (otcVar.T || !z4) ? 0.0f : 1.0f, f7, 0.06f);
                    otcVar.U0 = a3;
                    f15 = otcVar.a0;
                    RectF rectF9 = otcVar.l0;
                    if (f15 <= 0.0f && a3 > 0.01f && !otcVar.H3) {
                        float min6 = Math.min(f15, a3);
                        float z24 = zzb.z(min6, 2.0f, 3.0f, min6 * min6);
                        float f97 = rectF2.right - f43;
                        float f98 = J3;
                        float f99 = f97 - f98;
                        float f100 = rectF2.top + f43 + f98;
                        long j9 = j3;
                        rectF9.set(f99 - f98, f100 - f98, f99 + f98, f100 + f98);
                        float f101 = (1.0f - (otcVar.c0 * 0.08f)) * ((z24 * 0.4f) + 0.6f);
                        canvas2.save();
                        canvas2.scale(f101, f101, f99, f100);
                        float f102 = z24 * f5 * f14;
                        Paint paint5 = otcVar.x;
                        paint5.setAlpha((int) f102);
                        canvas2.drawCircle(f99, f100, f98, paint5);
                        float f103 = otcVar.f2;
                        if (f103 > 0.01f) {
                            float f104 = f103 * z24 * f14;
                            f19 = f99;
                            otcVar2 = otcVar;
                            f20 = f103;
                            f21 = f98;
                            j4 = j9;
                            otcVar2.f(canvas2, f19, f100, f21, f104, j4);
                        } else {
                            f19 = f99;
                            otcVar2 = otcVar;
                            f20 = f103;
                            f21 = f98;
                            j4 = j9;
                        }
                        if (otcVar2.V0 == null || otcVar2.W0 != f21) {
                            otcVar2.W0 = f21;
                            f22 = 0.6f;
                            LinearGradient linearGradient3 = new LinearGradient(0.0f, -f21, 0.0f, f21, new int[]{1442840575, 16777215, 16777215, 1442840575}, new float[]{0.0f, 0.3f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                            otcVar2.V0 = linearGradient3;
                            otcVar2.Y0.setShader(linearGradient3);
                        } else {
                            f22 = 0.6f;
                        }
                        Matrix matrix2 = otcVar2.X0;
                        matrix2.setTranslate(f19, f100);
                        otcVar2.V0.setLocalMatrix(matrix2);
                        int M10 = pl.M(24.0f);
                        float f105 = M10 / 2.0f;
                        float f106 = f19 - f105;
                        float f107 = f100 - f105;
                        int round = Math.round(f106);
                        int round2 = Math.round(f107);
                        int round3 = Math.round(f106) + M10;
                        long j10 = j4;
                        int round4 = Math.round(f107) + M10;
                        Drawable drawable = otcVar2.H;
                        drawable.setBounds(round, round2, round3, round4);
                        if (f20 < 0.99f) {
                            float f108 = 1.0f - f20;
                            float f109 = (0.4f * f108) + f22;
                            canvas2.save();
                            canvas2.scale(f109, f109, f19, f100);
                            drawable.setAlpha((int) (f108 * f102));
                            drawable.draw(canvas2);
                            canvas2.restore();
                        }
                        if (f103 > 0.01f) {
                            f23 = f20;
                            otcVar2.l(canvas2, f19, f100, f20 * z24 * f14, f23, j10);
                        } else {
                            f23 = f20;
                        }
                        otcVar = otcVar2;
                        px3 t = d5dVar2.t();
                        if (t != null) {
                            int M11 = pl.M(8.0f);
                            int M12 = (int) (f19 + pl.M(12.0f));
                            int M13 = (int) (f100 + pl.M(10.0f));
                            t.setBounds(M12 - M11, M13 - M11, M12 + M11, M13 + M11);
                            t.setAlpha((int) ((1.0f - f23) * f102));
                            t.draw(canvas2);
                        }
                        canvas2.restore();
                    } else if (!otcVar.H3) {
                        rectF9.setEmpty();
                    }
                    canvas2.restore();
                    if (otcVar.a0 > 0.0f) {
                        d5dVar3 = d5dVar2;
                        d5dVar3.H((rectF2.top - pl.M(8.0f)) - pl.M(18.0f), f9);
                    } else {
                        d5dVar3 = d5dVar2;
                        d5dVar3.H(Float.NaN, 0.0f);
                    }
                    d5dVar3.G(otcVar.R ? 1.0f : z19 * z19);
                    otcVar.q1 = false;
                    if (otcVar.a0 > 0.0f || !z4 || otcVar.x1 || !d5dVar3.y()) {
                        otcVar.k0.setEmpty();
                    } else {
                        otcVar.j(canvas2, f14 * otcVar.l1);
                        otcVar.k(canvas2, f14);
                    }
                    otcVar.G1 = a(otcVar.G1, (otcVar.R || !d5dVar3.z()) ? 0.0f : 1.0f, f7, 0.1f);
                    otcVar.H1 = a(otcVar.H1, otcVar.f0 == 6 ? 1.0f : 0.0f, f7, 0.05f);
                    otcVar.I1 = a(otcVar.I1, otcVar.f0 == 7 ? 1.0f : 0.0f, f7, 0.05f);
                    otcVar.J1 = a(otcVar.J1, otcVar.f0 == 8 ? 1.0f : 0.0f, f7, 0.05f);
                    f16 = otcVar.G1;
                    if (f16 > 0.01f) {
                        otcVar.i(f14 * f16, f7, canvas2, z4);
                        sp3.b(canvas, otcVar.e2, pl.M(2.0f) + rectF2.left, ((rectF2.top - pl.M(8.0f)) - pl.M(36.0f)) - pl.M(8.0f), otcVar.n.getColor(), otcVar.M, f14 * otcVar.G1);
                        f17 = 0.0f;
                    } else {
                        otcVar.O1.setEmpty();
                        otcVar.P1.setEmpty();
                        otcVar.Q1.setEmpty();
                        f17 = 0.0f;
                        otcVar.K1 = 0.0f;
                    }
                    if (otcVar.W >= 1.0f && otcVar.R && otcVar.b0 <= 0.01f) {
                        f18 = otcVar.a0;
                        if ((f18 > f17 || f18 >= 1.0f) && !otcVar.n() && otcVar.R0 == null) {
                            if (Math.abs(otcVar.U0 - ((otcVar.T || !z4) ? 0.0f : 1.0f)) <= 0.01f && !z2 && otcVar.t2 <= 0.01f && !otcVar.T2 && !otcVar.U2 && !otcVar.z2 && otcVar.X2 <= 0.01f && otcVar.f2 <= 0.01f && f1bVar.E <= 0) {
                                if (!arrayList2.isEmpty()) {
                                }
                                if (Math.abs(otcVar.G1 - ((otcVar.R || !d5dVar3.z()) ? 0.0f : 1.0f)) <= 0.01f && otcVar.H1 <= 0.01f && otcVar.I1 <= 0.01f && otcVar.J1 <= 0.01f) {
                                    if (otcVar.G1 > 0.01f) {
                                    }
                                    if (Math.abs(otcVar.E3 - ((otcVar.R || !d5dVar3.C()) ? 0.0f : 1.0f)) <= 0.01f && !otcVar.o1 && Math.abs(otcVar.p1 - d5dVar3.w()) <= f8 && ((otcVar.p1 <= 0.0f || !d5dVar3.C()) && Math.abs(otcVar.r0 - f13) <= 0.5f && Math.abs(otcVar.s0 - f65) <= 0.5f)) {
                                        rectF3 = rectF;
                                        if (Math.abs(otcVar.o0 - rectF3.left) <= 0.5f && Math.abs(otcVar.p0 - rectF3.right) <= 0.5f && Math.abs(otcVar.q0 - rectF3.bottom) <= 0.5f && otcVar.c0 <= 0.01f && otcVar.d0 <= 0.01f && otcVar.e0 <= 0.01f && otcVar.f0 < 0) {
                                            otcVar.g0 = j;
                                            otcVar.postInvalidateDelayed(120L);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    otcVar.postInvalidateOnAnimation();
                }
                this.U2 = false;
                f6 = -1.0f;
                if (max2 > 0.002f) {
                }
                float f702 = rectF7.left + f2;
                d5dVar.J(f702, rectF7.top + g, Math.min(rectF7.right - f3, this.a1 + f702), rectF7.bottom - g);
                arrayList = this.g1;
                if (z12) {
                }
                otcVar = this;
                arrayList2 = arrayList;
                f13 = f12;
                f14 = f68;
                z2 = z12;
                rectF2 = rectF7;
                d5dVar2 = d5dVar;
                j3 = j2;
                f1bVar = otcVar.R2;
                if (f1bVar.E > 0) {
                }
                if (otcVar.T2) {
                }
                z3 = otcVar.q2;
                if (z3) {
                    otcVar.g2 = j3;
                }
                otcVar.f2 = a(otcVar.f2, z3 ? 1.0f : 0.0f, f7, 0.09f);
                z4 = z;
                float a32 = a(otcVar.U0, (otcVar.T || !z4) ? 0.0f : 1.0f, f7, 0.06f);
                otcVar.U0 = a32;
                f15 = otcVar.a0;
                RectF rectF92 = otcVar.l0;
                if (f15 <= 0.0f) {
                }
                if (!otcVar.H3) {
                }
                canvas2.restore();
                if (otcVar.a0 > 0.0f) {
                }
                d5dVar3.G(otcVar.R ? 1.0f : z19 * z19);
                otcVar.q1 = false;
                if (otcVar.a0 > 0.0f) {
                }
                otcVar.k0.setEmpty();
                otcVar.G1 = a(otcVar.G1, (otcVar.R || !d5dVar3.z()) ? 0.0f : 1.0f, f7, 0.1f);
                otcVar.H1 = a(otcVar.H1, otcVar.f0 == 6 ? 1.0f : 0.0f, f7, 0.05f);
                otcVar.I1 = a(otcVar.I1, otcVar.f0 == 7 ? 1.0f : 0.0f, f7, 0.05f);
                otcVar.J1 = a(otcVar.J1, otcVar.f0 == 8 ? 1.0f : 0.0f, f7, 0.05f);
                f16 = otcVar.G1;
                if (f16 > 0.01f) {
                }
                if (otcVar.W >= 1.0f) {
                    f18 = otcVar.a0;
                    if (f18 > f17) {
                    }
                    if (Math.abs(otcVar.U0 - ((otcVar.T || !z4) ? 0.0f : 1.0f)) <= 0.01f) {
                        if (!arrayList2.isEmpty()) {
                        }
                        if (Math.abs(otcVar.G1 - ((otcVar.R || !d5dVar3.z()) ? 0.0f : 1.0f)) <= 0.01f) {
                            if (otcVar.G1 > 0.01f) {
                            }
                            if (Math.abs(otcVar.E3 - ((otcVar.R || !d5dVar3.C()) ? 0.0f : 1.0f)) <= 0.01f) {
                                rectF3 = rectF;
                                if (Math.abs(otcVar.o0 - rectF3.left) <= 0.5f) {
                                    otcVar.g0 = j;
                                    otcVar.postInvalidateDelayed(120L);
                                    return;
                                }
                            }
                        }
                    }
                }
                otcVar.postInvalidateOnAnimation();
            }
        }
        this.F0 = max4;
        this.E0 = max4;
        this.r0 = max4;
        this.b1 = -1.0f;
        if (this.F0 < 0.0f) {
        }
        this.n0 = true;
        this.K0 = Math.max(0.0f, f57 - min3);
        if (!Float.isNaN(this.H0)) {
            this.H0 = Float.NaN;
        }
        boolean isNaN2 = Float.isNaN(this.H0);
        float f612 = this.K0;
        if (!isNaN2) {
        }
        if (this.L0) {
        }
        this.s0 = a;
        float f622 = this.o0;
        float f632 = this.q0;
        float f642 = f632 - this.r0;
        float f652 = max5;
        float f662 = this.p0;
        RectF rectF72 = this.j0;
        rectF72.set(f622, f642, f662, f632);
        float min42 = Math.min(pl.M(22.0f), this.r0 / 2.0f);
        float f672 = this.W;
        float z192 = zzb.z(f672, 2.0f, 3.0f, f672 * f672);
        this.E3 = a(this.E3, (this.R || !d5dVar4.C()) ? 0.0f : 1.0f, f4, 0.04f);
        if (!this.R) {
        }
        canvas.save();
        float z202 = zzb.z(this.e0, 0.015f, 1.0f, (z192 * 0.06f) + 0.94f);
        if (this.R) {
        }
        if (this.I == null) {
        }
        this.t2 = a(this.t2, !this.q2 ? 1.0f : 0.0f, f4, 0.12f);
        if (this.T2) {
        }
        long j62 = this.V2 + ((long) (this.W2 * 0.87f));
        d = x07.d(uptimeMillis - j62, 580.0f, 1.0f, 0.0f);
        float f692 = this.X2;
        if (uptimeMillis >= j62) {
        }
        this.X2 = max;
        if (d >= 1.0f) {
        }
        max2 = Math.max(this.b0, Math.max(this.t2, max) * 0.85f) * f68;
        if (this.M) {
        }
        if (!this.T2) {
        }
        if (max2 > 0.002f) {
        }
        float f7022 = rectF72.left + f2;
        d5dVar.J(f7022, rectF72.top + g, Math.min(rectF72.right - f3, this.a1 + f7022), rectF72.bottom - g);
        arrayList = this.g1;
        if (z12) {
        }
        otcVar = this;
        arrayList2 = arrayList;
        f13 = f12;
        f14 = f68;
        z2 = z12;
        rectF2 = rectF72;
        d5dVar2 = d5dVar;
        j3 = j2;
        f1bVar = otcVar.R2;
        if (f1bVar.E > 0) {
        }
        if (otcVar.T2) {
        }
        z3 = otcVar.q2;
        if (z3) {
        }
        otcVar.f2 = a(otcVar.f2, z3 ? 1.0f : 0.0f, f7, 0.09f);
        z4 = z;
        float a322 = a(otcVar.U0, (otcVar.T || !z4) ? 0.0f : 1.0f, f7, 0.06f);
        otcVar.U0 = a322;
        f15 = otcVar.a0;
        RectF rectF922 = otcVar.l0;
        if (f15 <= 0.0f) {
        }
        if (!otcVar.H3) {
        }
        canvas2.restore();
        if (otcVar.a0 > 0.0f) {
        }
        d5dVar3.G(otcVar.R ? 1.0f : z192 * z192);
        otcVar.q1 = false;
        if (otcVar.a0 > 0.0f) {
        }
        otcVar.k0.setEmpty();
        otcVar.G1 = a(otcVar.G1, (otcVar.R || !d5dVar3.z()) ? 0.0f : 1.0f, f7, 0.1f);
        otcVar.H1 = a(otcVar.H1, otcVar.f0 == 6 ? 1.0f : 0.0f, f7, 0.05f);
        otcVar.I1 = a(otcVar.I1, otcVar.f0 == 7 ? 1.0f : 0.0f, f7, 0.05f);
        otcVar.J1 = a(otcVar.J1, otcVar.f0 == 8 ? 1.0f : 0.0f, f7, 0.05f);
        f16 = otcVar.G1;
        if (f16 > 0.01f) {
        }
        if (otcVar.W >= 1.0f) {
        }
        otcVar.postInvalidateOnAnimation();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        int actionMasked = motionEvent.getActionMasked();
        ktc ktcVar = this.F3;
        int i = 3;
        byte b2 = 2;
        byte b3 = 0;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                removeCallbacks(ktcVar);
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
                    d5d d5dVar = this.a;
                    if (i2 == 0) {
                        d5dVar.I();
                        return true;
                    }
                    if (i2 == 1) {
                        wtc wtcVar = (wtc) d5dVar.e;
                        c cVar = wtcVar.b;
                        cw1 cw1Var = cVar.a.E3;
                        if (cw1Var != null && cw1Var.y()) {
                            return true;
                        }
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i3 = ChatActivityEnterView.Y7;
                        ArrayList N = chatActivityEnterView.C0().N();
                        wtcVar.m(N.isEmpty() ? bo3.c : N.get(0));
                        return true;
                    }
                    if (i2 == 4) {
                        wtc wtcVar2 = (wtc) d5dVar.e;
                        if (wtcVar2.L != null && !wtcVar2.n.trim().isEmpty()) {
                            c cVar2 = wtcVar2.b;
                            otc otcVar = wtcVar2.L;
                            bn9 bn9Var = new bn9(d5dVar, (byte) 26);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            psa psaVar = chatActivityEnterView2.b2;
                            RectF rectF = new RectF();
                            rectF.set(otcVar.k0);
                            if (!rectF.isEmpty() && psaVar != null) {
                                FrameLayout frameLayout = new FrameLayout(chatActivityEnterView2.getContext());
                                psaVar.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                                hz1 hz1Var = new hz1(chatActivityEnterView2.getContext(), otcVar, (byte) 1);
                                frameLayout.addView(hz1Var, new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height(), 51));
                                frameLayout.post(new yc7((Object) cVar2, (Object) otcVar, (Object) frameLayout, (Object) hz1Var, (Object) rectF, (Object) bn9Var, (byte) 8));
                                return true;
                            }
                        }
                    } else if (i2 == 5) {
                        wtc wtcVar3 = (wtc) d5dVar.e;
                        if (wtcVar3.i0 != null && !wtcVar3.k0) {
                            ve4.b("VoiceLive: field: back to the text before the style");
                            if (wtcVar3.j0) {
                                wtcVar3.g0 = wtcVar3.i0;
                                wtcVar3.h0 = wtcVar3.b().size();
                            } else {
                                wtcVar3.g0 = null;
                            }
                            wtcVar3.i0 = null;
                            otc otcVar2 = wtcVar3.L;
                            if (otcVar2 != null) {
                                otcVar2.setRevertShown(false);
                                wtcVar3.L.setRebuildNext(true);
                            }
                            wtcVar3.p();
                            otc otcVar3 = wtcVar3.L;
                            if (otcVar3 != null) {
                                otcVar3.setRebuildNext(false);
                                return true;
                            }
                        }
                    } else if (i2 == 6) {
                        wtc wtcVar4 = (wtc) d5dVar.e;
                        if (wtcVar4.L != null && ((b = wtcVar4.c) == 2 || b == 4)) {
                            String[] M = DictationAsr.M();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(qf6.M0(2131744975, null));
                            boolean y = DictationAsr.y();
                            int i4 = y ? 0 : -1;
                            for (int i5 = 0; i5 < M.length; i5++) {
                                arrayList.add(dp3.t(M[i5]));
                                if (!y && i4 < 0 && DictationAsr.C(M[i5])) {
                                    i4 = i5 + 1;
                                }
                            }
                            rtc rtcVar = new rtc(wtcVar4, M, b3);
                            c cVar3 = wtcVar4.b;
                            otc otcVar4 = wtcVar4.L;
                            ArrayList w = wtc.w(M, y, rtcVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            psa psaVar2 = chatActivityEnterView3.b2;
                            RectF rectF2 = new RectF();
                            rectF2.set(otcVar4.O1);
                            if (!rectF2.isEmpty() && psaVar2 != null) {
                                FrameLayout frameLayout2 = new FrameLayout(chatActivityEnterView3.getContext());
                                psaVar2.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
                                hz1 hz1Var2 = new hz1(chatActivityEnterView3.getContext(), otcVar4, (byte) 0);
                                frameLayout2.addView(hz1Var2, new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height(), 51));
                                frameLayout2.post(new cz1(cVar3, otcVar4, frameLayout2, hz1Var2, rectF2, arrayList, w, i4, rtcVar));
                                return true;
                            }
                        }
                    } else if (i2 == 7) {
                        wtc wtcVar5 = (wtc) d5dVar.e;
                        c cVar4 = wtcVar5.b;
                        byte b4 = wtcVar5.c;
                        if (b4 == 4) {
                            wtcVar5.t();
                            cw1 cw1Var2 = cVar4.a.E3;
                            if (cw1Var2 != null) {
                                cw1Var2.presentFragment(new oua());
                                return true;
                            }
                        } else if (b4 == 2) {
                            cVar4.e();
                            pl.f3(new ptc(wtcVar5, b2), 300L);
                            return true;
                        }
                    } else {
                        if (i2 == 8) {
                            d5dVar.I();
                            return true;
                        }
                        wtc wtcVar6 = (wtc) d5dVar.e;
                        c cVar5 = wtcVar6.b;
                        if (wtcVar6.L != null && wtcVar6.c != 0) {
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            ChatActivityEnterView chatActivityEnterView5 = cVar5.a;
                            psa psaVar3 = chatActivityEnterView4.b2;
                            if (psaVar3 != null) {
                                l7 l7Var = wtcVar6.Y;
                                if (l7Var != null) {
                                    l7Var.requestFocus();
                                    pl.G3(wtcVar6.Y);
                                    return true;
                                }
                                stb stbVar = chatActivityEnterView4.K4;
                                byte b5 = 10;
                                l7 l7Var2 = new l7(b5, wtcVar6.a, wtcVar6);
                                l7Var2.setBackground(null);
                                l7Var2.setPadding(0, 0, 0, 0);
                                l7Var2.setIncludeFontPadding(false);
                                wy1 wy1Var = chatActivityEnterView5.F0;
                                l7Var2.setTextSize(0, wy1Var != null ? wy1Var.getTextSize() : pl.M(18.0f));
                                l7Var2.setTextColor(wtb.v0(wtb.Le, stbVar));
                                int i6 = wtb.Ne;
                                int i7 = ChatActivityEnterView.Y7;
                                l7Var2.setCursorColor(chatActivityEnterView5.I0(i6) | (-16777216));
                                uub.C(l7Var2, wtb.lg, stbVar);
                                uub.l(l7Var2, 36, wtb.mg, stbVar);
                                l7Var2.setCursorSize(pl.M(20.0f));
                                l7Var2.setCursorWidth(2.0f);
                                l7Var2.setGravity(51);
                                l7Var2.setVerticalFadingEdgeEnabled(true);
                                l7Var2.setFadingEdgeLength(pl.M(18.0f));
                                l7Var2.setInputType(147457);
                                l7Var2.setImeOptions(TLObject.FLAG_28);
                                l7Var2.setText(wtcVar6.n);
                                l7Var2.setSelection(l7Var2.length());
                                int size = wtcVar6.b().size();
                                wtcVar6.d0 = size;
                                wtcVar6.Z = size;
                                wtcVar6.a0 = l7Var2.length();
                                wtcVar6.c0 = "";
                                l7Var2.addTextChangedListener(new ql6(wtcVar6, (byte) 24));
                                psaVar3.addView(l7Var2, wtcVar6.L.getParent() == psaVar3 ? psaVar3.indexOfChild(wtcVar6.L) + 1 : psaVar3.getChildCount(), new FrameLayout.LayoutParams(1, 1, 51));
                                wtcVar6.Y = l7Var2;
                                l7Var2.requestFocus();
                                pl.f3(new jmc(wtcVar6, l7Var2, b5), 50L);
                                StringBuilder sb = new StringBuilder("VoiceLive: field: editing in place (");
                                sb.append(wtcVar6.n.length());
                                sb.append(" chars, recording ");
                                sb.append(wtcVar6.c == 2 ? "on" : "paused");
                                sb.append(")");
                                ve4.b(sb.toString());
                                wtcVar6.L.invalidate();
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
                    removeCallbacks(ktcVar);
                    this.f0 = -1;
                    invalidate();
                    return true;
                }
            } else if (actionMasked == 3) {
                removeCallbacks(ktcVar);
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
                postDelayed(ktcVar, ViewConfiguration.getLongPressTimeout());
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
        float M = pl.M(6.0f);
        if (this.G1 > 0.7f) {
            RectF rectF = this.P1;
            if (!rectF.isEmpty() && f >= rectF.left - M && f < rectF.right + pl.M(4.0f) && f2 >= rectF.top - M && f2 <= rectF.bottom + M) {
                return 7;
            }
            if (!this.T) {
                RectF rectF2 = this.O1;
                if (!rectF2.isEmpty() && !this.N1 && f >= rectF2.left - pl.M(4.0f) && f < rectF2.right + pl.M(4.0f) && f2 >= rectF2.top - M && f2 <= rectF2.bottom + M) {
                    return 6;
                }
            }
            if (this.K1 > 0.7f && !this.T) {
                RectF rectF3 = this.Q1;
                if (!rectF3.isEmpty() && f >= rectF3.left - pl.M(4.0f) && f <= rectF3.right + M && f2 >= rectF3.top - M && f2 <= rectF3.bottom + M) {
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

    public final boolean q(ntc ntcVar) {
        ArrayList arrayList = this.L2;
        int indexOf = arrayList.indexOf(ntcVar) + 1;
        ntc ntcVar2 = indexOf < arrayList.size() ? (ntc) arrayList.get(indexOf) : null;
        return ntcVar2 == null || !ntcVar2.b || Math.abs(ntcVar2.f - ntcVar.f) >= 1.0f;
    }

    public final boolean r(ntc ntcVar) {
        ArrayList arrayList = this.L2;
        int indexOf = arrayList.indexOf(ntcVar);
        ntc ntcVar2 = indexOf > 0 ? (ntc) arrayList.get(indexOf - 1) : null;
        return ntcVar2 == null || !ntcVar2.b || Math.abs(ntcVar2.f - ntcVar.f) >= 1.0f;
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
        return pl.M(6.0f) + pl.M(18.0f) + pl.M(12.0f) + f + pl.M(8.0f) + pl.M(8.0f) + pl.M(13.0f);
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
            str = qf6.M0(2131744952, null);
        }
        ey eyVar = this.D1;
        if (eyVar == null) {
            ey eyVar2 = new ey(this, this.e.getTextSize());
            this.D1 = eyVar2;
            eyVar2.j(str, false);
        } else {
            eyVar.j(str, true);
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
            ntc ntcVar = (ntc) arrayList.get(i);
            if (z) {
                i = ntcVar.b ? i + 1 : 0;
                if (i3 < 0) {
                    i3 = i;
                }
                i5 = i;
            } else {
                if (ntcVar.c) {
                }
                if (i3 < 0) {
                }
                i5 = i;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (0; i2 < arrayList.size(); i2 + 1) {
            ntc ntcVar2 = (ntc) arrayList.get(i2);
            if (z) {
                i2 = ntcVar2.b ? 0 : i2 + 1;
                if (i5 >= 0 || i2 < i5) {
                    arrayList2.add(ntcVar2);
                }
            } else {
                if (!ntcVar2.c) {
                }
                if (i5 >= 0) {
                }
                arrayList2.add(ntcVar2);
            }
        }
        for (int size = arrayList.size() - 1; size > i5 && i5 >= 0; size--) {
            ((ntc) arrayList.get(size)).m = true;
            arrayList2.add((ntc) arrayList.get(size));
        }
        int size2 = arrayList2.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size2) {
            Object obj = arrayList2.get(i7);
            i7++;
            if (I((ntc) obj, z)) {
                i6++;
            }
        }
        int size3 = arrayList2.size();
        int i8 = 0;
        while (i8 < size3) {
            Object obj2 = arrayList2.get(i8);
            i8++;
            ntc ntcVar3 = (ntc) obj2;
            ntcVar3.j = a10.B(i4, Math.max(1, i6), 0.16f, f);
            if (I(ntcVar3, z)) {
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
        paint.setColorFilter(new PorterDuffColorFilter(hp3.e(this.M ? -7358721 : -15363160), PorterDuff.Mode.SRC_IN));
        this.a3 = this.e3;
        this.b3 = this.f3;
        this.c3 = this.g3;
        this.d3 = Math.max(1.0f, this.h3);
        try {
            int width = staticLayout.getWidth() + pl.M(4.0f);
            int height = staticLayout.getHeight() + 2;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            this.i3 = Bitmap.createBitmap(width, height, config);
            TextPaint textPaint = this.d;
            textPaint.setAlpha(es7.d4);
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
                bitmap2 = Bitmap.createBitmap(staticLayout2.getWidth() + pl.M(4.0f), Math.max(1, staticLayout2.getHeight()), config);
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
            f1b f1bVar = this.R2;
            f1bVar.a();
            f1bVar.e(this.M);
            f1bVar.b = hp3.k(this.M);
            f1bVar.R = pl.M(10.0f);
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
        f1b f1bVar;
        float f7 = (j - this.V2) / 1000.0f;
        float x = x(f7);
        float x2 = x(f7 - 0.06f);
        float M = pl.M(22.0f);
        float f8 = -pl.M(8.0f);
        float M2 = pl.M(8.0f) + this.Q0.getWidth();
        float f9 = -pl.M(40.0f);
        float M4 = pl.M(40.0f) + this.Q0.getHeight();
        canvas.save();
        canvas.translate(f, f2);
        int saveLayer = canvas.saveLayer(f8, f9, M2, M4, null);
        int i = (int) (255.0f * f3);
        this.d.setAlpha(i);
        this.Q0.draw(canvas);
        y(this.z3, x2 - pl.M(48.0f), x2);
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
            int saveLayer2 = canvas.saveLayer(f8, this.c3 - pl.M(2.0f), max, this.c3 + this.d3 + pl.M(2.0f), null);
            Paint paint3 = this.u3;
            paint3.setAlpha(i);
            canvas.drawBitmap(this.i3, -this.p3, -this.q3, paint3);
            y(this.x3, x, M + x);
            paint2.setShader(this.x3);
            canvas.drawRect(f8, f9, max, Math.max(M4, pl.M(40.0f) + this.i3.getHeight()), paint2);
            canvas.restoreToCount(saveLayer2);
            canvas.restore();
        }
        float f10 = pl.p;
        long j2 = this.W2;
        float max2 = Math.max(0.05f, Math.min(j2, j2 - (j - this.V2)) / 1000.0f);
        while (true) {
            int i2 = this.n3;
            int i3 = this.l3;
            f1bVar = this.R2;
            if (i2 >= i3) {
                break;
            }
            float[] fArr = this.j3;
            int i4 = i2 * 3;
            if (fArr[i4 + 2] > x) {
                break;
            }
            f1bVar.h(this.a3 + fArr[i4], this.b3 + fArr[i4 + 1], ((f1bVar.d() * 34.0f) + 10.0f) * f10, (-((f1bVar.d() * 20.0f) + 6.0f)) * f10, Math.min(max2, (f1bVar.d() * 0.3f) + 0.26f), 0.0f);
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
            if (f12 >= f11 - pl.M(f6) && f12 <= f11 + f5 + pl.M(f6)) {
                float f13 = f + this.k3[i6];
                float f14 = f2 + f12;
                f1bVar.i((((f1bVar.d() * 16.0f) + 6.0f) * f10) + f13, ((f1bVar.d() - 0.5f) * 14.0f * f10) + f14, f13, f14, Math.min(max2, (f1bVar.d() * 0.08f) + 0.099999994f));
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
        return en4.z(this.Z2, f2, interpolation, f2);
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
        int max = Math.max(1, Math.round(pl.p * 0.8f));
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
                    f1b f1bVar = this.R2;
                    if (f1bVar.d() <= f4) {
                        int i8 = i5 + 1;
                        if (i8 * 3 <= fArr.length) {
                            float f8 = max;
                            float d = ((f1bVar.d() - 0.5f) * f8) + i7;
                            float d2 = ((f1bVar.d() - 0.5f) * f8) + i6;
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
        Arrays.sort(numArr, new ko3(fArr, (byte) 4));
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
