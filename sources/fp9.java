// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fp9 {
    public int A;
    public final int B;
    public int C;
    public wue D;
    public hc2 E;
    public ac2 F;
    public a61 G;
    public Paint H;
    public ore I;
    public ge6 J;
    public final RectF K;
    public boolean L;
    public int M;
    public float N;
    public boolean O;
    public fp9 P;
    public View Q;
    public rsa R;
    public int S;
    public int T;
    public un U;
    public float V;
    public bo9 W;
    public int X;
    public IdentityHashMap Y;
    public final int a;
    public final z77 b;
    public trc c;
    public boolean d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public Drawable i;
    public final HashMap j;
    public final HashMap k;
    public final ArrayList l;
    public final HashMap m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;
    public CharSequence q;
    public gm7 r;
    public boolean s;
    public float t;
    public boolean u;
    public boolean v;
    public final TextPaint w;
    public final TextPaint x;
    public final pf9 y;
    public final oh2 z;

    public fp9(int i, int i2, wue wueVar) {
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.j = new HashMap();
        this.k = new HashMap();
        this.l = new ArrayList();
        this.m = new HashMap();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = "";
        this.t = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.w = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.x = textPaint2;
        this.y = new pf9(null);
        this.z = new oh2((byte) 20);
        this.K = new RectF();
        this.b = null;
        this.a = i;
        this.B = i2;
        this.D = wueVar;
        this.M = oia.S0;
        this.N = pm.p;
        textPaint.setTextSize(pm.M(r6));
        textPaint2.setTextSize(pm.M(this.M));
    }

    public static float J(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return 1000.0f / Math.max(1.0E-4f, f);
    }

    public static String M(glc glcVar, emc emcVar, int i) {
        if (!TextUtils.isEmpty(emcVar.num)) {
            boolean endsWith = emcVar.num.endsWith(".");
            String str = emcVar.num;
            return endsWith ? str : of4.r(str, ".");
        }
        if (TLObject.hasFlag(emcVar.flags, 8)) {
            return loa.l(new StringBuilder(), emcVar.value, ".");
        }
        if (!TLObject.hasFlag(glcVar.flags, 1)) {
            return (i + 1) + ".";
        }
        StringBuilder sb = new StringBuilder();
        int i2 = glcVar.start;
        if (glcVar.reversed) {
            i = -i;
        }
        sb.append(i2 + i);
        sb.append(".");
        return sb.toString();
    }

    public static boolean N(int i, ArrayList arrayList) {
        return i > 0 && (arrayList.get(i - 1) instanceof ilc);
    }

    public static int Q(int i, int i2) {
        return i2 == 0 ? i : (i & (-16)) | i2;
    }

    public static void Y(StringBuilder sb, ArrayList arrayList, ArrayList arrayList2) {
        int i = 0;
        while (i < arrayList.size() && i < arrayList2.size() && arrayList.get(i) == arrayList2.get(i)) {
            i++;
        }
        while (arrayList.size() > i) {
            sb.append("</blockquote>");
            arrayList.remove(arrayList.size() - 1);
        }
        while (arrayList.size() < arrayList2.size()) {
            sb.append("<blockquote>");
            arrayList.add((yn9) arrayList2.get(arrayList.size()));
        }
    }

    public static SpannableStringBuilder Z(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (cp9 cp9Var : (cp9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cp9.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(cp9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(cp9Var);
            if (spanEnd > spanStart) {
                int i = cp9Var.b;
                int i2 = (i & 16) != 0 ? 1 : 0;
                if ((i & 32) != 0) {
                    i2 |= 2;
                }
                if ((i & 64) != 0) {
                    i2 |= 16;
                }
                if ((i & 128) != 0) {
                    i2 |= 8;
                }
                if ((i & 256) != 0) {
                    i2 |= 4;
                }
                if ((i & 2048) != 0) {
                    i2 |= TLObject.FLAG_14;
                }
                if ((i & TLObject.FLAG_12) != 0) {
                    i2 |= 32768;
                }
                if ((i & TLObject.FLAG_13) != 0) {
                    i2 |= 65536;
                }
                if (i2 != 0) {
                    qte qteVar = new qte();
                    qteVar.a = i2;
                    spannableStringBuilder.setSpan(new rte(qteVar, 0), spanStart, spanEnd, 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static void a(StringBuilder sb, CharSequence charSequence, int i, int i2, boolean z) {
        if (i2 > i) {
            SpannableStringBuilder Z = Z(charSequence.subSequence(i, i2));
            StringBuilder sb2 = new StringBuilder();
            vm9.g(sb2, Z);
            String sb3 = sb2.toString();
            if (sb3.isEmpty()) {
                return;
            }
            sb.append(z ? "<cite>" : "<p>");
            sb.append(sb3);
            sb.append(z ? "</cite>" : "</p>");
        }
    }

    public static void d(StringBuilder sb, ArrayList arrayList) {
        while (!arrayList.isEmpty()) {
            sb.append(((Boolean) of4.o(1, arrayList)).booleanValue() ? "</ol>" : "</ul>");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0530, code lost:
    
        if (r12[r5] > r12[r14]) goto L153;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static r77[] e(float[] fArr) {
        r77 r77Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        int length = fArr.length;
        r77[] r77VarArr = new r77[length];
        if (length != 0) {
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            float f2 = 0.0f;
            int i7 = 0;
            boolean z = false;
            while (true) {
                if (i7 >= length) {
                    break;
                }
                float f3 = fArr[i7];
                float f4 = f3 > 0.0f ? f3 : 1.0f;
                r77 r77Var2 = new r77();
                r77VarArr[i7] = r77Var2;
                r77Var2.g = f4;
                if (f4 > 1.2f) {
                    sb.append("w");
                } else if (f4 < 0.8f) {
                    sb.append("n");
                } else {
                    sb.append("q");
                }
                f2 += f4;
                if (f4 > 2.0f) {
                    z = true;
                }
                i7++;
            }
            float f5 = f2 / length;
            int M = pm.M(120.0f);
            float M2 = pm.M(120.0f);
            Point point = pm.q;
            int min = (int) (M2 / (Math.min(point.x, point.y) / 1000.0f));
            int M3 = (int) (pm.M(40.0f) / (Math.min(point.x, point.y) / 1000.0f));
            float f6 = 814.0f;
            float M4 = pm.M(100.0f) / 814.0f;
            if (length == 1) {
                r77VarArr[0].a(Math.round(Math.min(1000.0f / r0.g, 407.0f)) / 814.0f, 0, 0, 0, 0, 1000, 15);
                return r77VarArr;
            }
            int i8 = 2;
            int i9 = 1;
            int i10 = 3;
            if (!z && (length == 2 || length == 3 || length == 4)) {
                if (length == 2) {
                    r77 r77Var3 = r77VarArr[0];
                    r77 r77Var4 = r77VarArr[1];
                    String sb2 = sb.toString();
                    if (sb2.equals("ww") && f5 > 1.7199017f) {
                        if (r77Var3.g - r77Var4.g < 0.2f) {
                            float round = Math.round(Math.min(1000.0f / r7, Math.min(1000.0f / r11, 407.0f))) / 814.0f;
                            r77Var3.a(round, 0, 0, 0, 0, 1000, 7);
                            r77Var4.a(round, 0, 0, 1, 1, 1000, 11);
                            return r77VarArr;
                        }
                    }
                    if (sb2.equals("ww") || sb2.equals("qq")) {
                        float round2 = Math.round(Math.min(500.0f / r77Var3.g, Math.min(500.0f / r77Var4.g, 814.0f))) / 814.0f;
                        r77Var3.a(round2, 0, 0, 0, 0, 500, 13);
                        r77Var4.a(round2, 1, 1, 0, 0, 500, 14);
                        return r77VarArr;
                    }
                    float f7 = r77Var3.g;
                    int max = (int) Math.max(400.0f, Math.round((1000.0f / f7) / ((1.0f / r77Var4.g) + (1.0f / f7))));
                    int i11 = 1000 - max;
                    if (i11 < min) {
                        max -= min - i11;
                    } else {
                        min = i11;
                    }
                    float min2 = Math.min(814.0f, Math.round(Math.min(min / r77Var3.g, max / r77Var4.g))) / 814.0f;
                    r77Var3.a(min2, 0, 0, 0, 0, min, 13);
                    r77Var4.a(min2, 1, 1, 0, 0, max, 14);
                    return r77VarArr;
                }
                if (length == 3) {
                    r77 r77Var5 = r77VarArr[0];
                    r77 r77Var6 = r77VarArr[1];
                    r77 r77Var7 = r77VarArr[2];
                    if (sb.charAt(0) != 'n') {
                        float round3 = Math.round(Math.min(1000.0f / r77Var5.g, 537.24005f)) / 814.0f;
                        r77Var5.a(round3, 0, 1, 0, 0, 1000, 7);
                        float min3 = Math.min(814.0f - round3, Math.round(Math.min(500.0f / r77Var6.g, 500.0f / r77Var7.g))) / 814.0f;
                        float f8 = min3 < M4 ? M4 : min3;
                        r77Var6.a(f8, 0, 0, 1, 1, 500, 9);
                        r77Var7.a(f8, 1, 1, 1, 1, 500, 10);
                        return r77VarArr;
                    }
                    float f9 = r77Var6.g;
                    float min4 = Math.min(407.0f, Math.round((f9 * 1000.0f) / (r77Var7.g + f9)));
                    int max2 = (int) Math.max(min, Math.min(500.0f, Math.round(Math.min(r77Var7.g * min4, r77Var6.g * r4))));
                    r77Var5.a(1.0f, 0, 0, 0, 1, Math.round(Math.min((r77Var5.g * 814.0f) + M3, 1000 - max2)), 13);
                    r77Var6.a((814.0f - min4) / 814.0f, 1, 1, 0, 0, max2, 6);
                    r77Var7.a(min4 / 814.0f, 1, 1, 1, 1, max2, 10);
                    return r77VarArr;
                }
                r77 r77Var8 = r77VarArr[0];
                r77 r77Var9 = r77VarArr[1];
                r77 r77Var10 = r77VarArr[2];
                r77 r77Var11 = r77VarArr[3];
                if (sb.charAt(0) != 'w') {
                    int max3 = Math.max(min, Math.round(814.0f / ((1.0f / r77Var11.g) + ((1.0f / r77Var10.g) + (1.0f / r77Var9.g)))));
                    float f10 = M;
                    float f11 = max3;
                    float min5 = Math.min(0.33f, Math.max(f10, f11 / r77Var9.g) / 814.0f);
                    float min6 = Math.min(0.33f, Math.max(f10, f11 / r77Var10.g) / 814.0f);
                    float f12 = (1.0f - min5) - min6;
                    r77Var8.a(min5 + min6 + f12, 0, 0, 0, 2, Math.round(Math.min((r77Var8.g * 814.0f) + M3, 1000 - max3)), 13);
                    r77Var9.a(min5, 1, 1, 0, 0, max3, 6);
                    r77Var10.a(min6, 1, 1, 1, 1, max3, 2);
                    r77Var11.a(f12, 1, 1, 2, 2, max3, 10);
                    return r77VarArr;
                }
                float round4 = Math.round(Math.min(1000.0f / r77Var8.g, 537.24005f)) / 814.0f;
                r77Var8.a(round4, 0, 2, 0, 0, 1000, 7);
                float round5 = Math.round(1000.0f / ((r77Var9.g + r77Var10.g) + r77Var11.g));
                float f13 = min;
                int max4 = (int) Math.max(f13, Math.min(400.0f, r77Var9.g * round5));
                int max5 = (int) Math.max(Math.max(f13, 330.0f), r77Var11.g * round5);
                int i12 = (1000 - max4) - max5;
                if (i12 < pm.M(58.0f)) {
                    int M5 = pm.M(58.0f) - i12;
                    i12 = pm.M(58.0f);
                    int i13 = M5 / 2;
                    max4 -= i13;
                    max5 -= M5 - i13;
                }
                int i14 = max4;
                float min7 = Math.min(814.0f - round4, round5) / 814.0f;
                float f14 = min7 < M4 ? M4 : min7;
                r77Var9.a(f14, 0, 0, 1, 1, i14, 9);
                r77Var10.a(f14, 1, 1, 1, 1, i12, 8);
                r77Var11.a(f14, 2, 2, 1, 1, max5, 10);
                return r77VarArr;
            }
            float[] fArr2 = new float[length];
            for (int i15 = 0; i15 < length; i15++) {
                float f15 = r77VarArr[i15].g;
                if (f5 > 1.1f) {
                    fArr2[i15] = Math.max(1.0f, f15);
                } else {
                    fArr2[i15] = Math.min(1.0f, f15);
                }
                fArr2[i15] = Math.max(0.66667f, Math.min(1.7f, fArr2[i15]));
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i16 = 1;
            while (i16 < length) {
                int i17 = length - i16;
                if (i16 > 3 || i17 > 3) {
                    f = f6;
                } else {
                    arrayList.add(new int[]{i16, i17});
                    f = f6;
                    arrayList2.add(new float[]{J(0, i16, fArr2), J(i16, length, fArr2)});
                }
                i16++;
                f6 = f;
            }
            float f16 = f6;
            for (int i18 = 1; i18 < length - 1; i18++) {
                int i19 = 1;
                while (true) {
                    int i20 = length - i18;
                    if (i19 < i20) {
                        int i21 = i20 - i19;
                        if (i18 <= 3) {
                            if (i19 <= (f5 < 0.85f ? 4 : 3) && i21 <= 3) {
                                arrayList.add(new int[]{i18, i19, i21});
                                float J = J(0, i18, fArr2);
                                int i22 = i18 + i19;
                                float J2 = J(i18, i22, fArr2);
                                float J3 = J(i22, length, fArr2);
                                i5 = i8;
                                float[] fArr3 = new float[3];
                                fArr3[0] = J;
                                fArr3[1] = J2;
                                fArr3[i5] = J3;
                                arrayList2.add(fArr3);
                                i19++;
                                i8 = i5;
                            }
                        }
                        i5 = i8;
                        i19++;
                        i8 = i5;
                    }
                }
            }
            int i23 = i8;
            for (int i24 = 1; i24 < length - 2; i24++) {
                int i25 = 1;
                while (true) {
                    int i26 = length - i24;
                    if (i25 < i26) {
                        int i27 = 1;
                        while (true) {
                            int i28 = i26 - i25;
                            if (i27 < i28) {
                                int i29 = i28 - i27;
                                if (i24 > i10 || i25 > i10 || i27 > i10 || i29 > i10) {
                                    i3 = i6;
                                    i4 = i10;
                                } else {
                                    arrayList.add(new int[]{i24, i25, i27, i29});
                                    float J4 = J(i6, i24, fArr2);
                                    int i30 = i24 + i25;
                                    float J5 = J(i24, i30, fArr2);
                                    i3 = i6;
                                    int i31 = i30 + i27;
                                    float J6 = J(i30, i31, fArr2);
                                    float J7 = J(i31, length, fArr2);
                                    i4 = i10;
                                    float[] fArr4 = new float[4];
                                    fArr4[i3] = J4;
                                    fArr4[1] = J5;
                                    fArr4[i23] = J6;
                                    fArr4[i4] = J7;
                                    arrayList2.add(fArr4);
                                }
                                i27++;
                                i6 = i3;
                                i10 = i4;
                            }
                        }
                        i25++;
                    }
                }
            }
            int i32 = i6;
            int i33 = i10;
            int i34 = i32;
            int i35 = -1;
            float f17 = 0.0f;
            while (i34 < arrayList.size()) {
                float[] fArr5 = (float[]) arrayList2.get(i34);
                int[] iArr = (int[]) arrayList.get(i34);
                int length2 = fArr5.length;
                float f18 = Float.MAX_VALUE;
                float f19 = 0.0f;
                for (int i36 = i32; i36 < length2; i36++) {
                    float f20 = fArr5[i36];
                    f19 += f20;
                    if (f20 < f18) {
                        f18 = f20;
                    }
                }
                float abs = Math.abs(f19 - 1333.3334f);
                int i37 = i9;
                if (iArr.length > i37) {
                    int i38 = iArr[i32];
                    int i39 = iArr[i37];
                    if (i38 <= i39) {
                        i = i23;
                        if (iArr.length <= i || i39 <= iArr[i]) {
                            i2 = i33;
                            if (iArr.length > i2) {
                            }
                        }
                    } else {
                        i = i23;
                    }
                    i2 = i33;
                    abs *= 1.2f;
                } else {
                    i = i23;
                    i2 = i33;
                }
                if (f18 < min) {
                    abs *= 1.5f;
                }
                if (i35 == -1 || abs < f17) {
                    i35 = i34;
                    f17 = abs;
                }
                i34++;
                i23 = i;
                i33 = i2;
                i9 = 1;
            }
            if (i35 == -1) {
                int i40 = i32;
                while (i40 < length) {
                    int i41 = i40;
                    r77VarArr[i40].a(0.4f, 0, 0, i41, i40, 1000, 3);
                    i40 = i41 + 1;
                }
            } else {
                int[] iArr2 = (int[]) arrayList.get(i35);
                float[] fArr6 = (float[]) arrayList2.get(i35);
                int i42 = i32;
                int i43 = i42;
                while (i43 < iArr2.length) {
                    int i44 = iArr2[i43];
                    float f21 = fArr6[i43];
                    r77 r77Var12 = null;
                    int i45 = i42;
                    int i46 = i32;
                    int i47 = 1000;
                    while (i46 < i44) {
                        int i48 = (int) (fArr2[i45] * f21);
                        int i49 = i47 - i48;
                        r77 r77Var13 = r77VarArr[i45];
                        int i50 = i43 == 0 ? 4 : i32;
                        if (i43 == iArr2.length - 1) {
                            i50 |= 8;
                        }
                        if (i46 == 0) {
                            i50 |= 1;
                        }
                        if (i46 == i44 - 1) {
                            i50 |= 2;
                            r77Var = r77Var13;
                        } else {
                            r77Var = r77Var12;
                        }
                        r77Var13.a(Math.max(M4, f21 / f16), i46, i46, i43, i43, i48, i50);
                        i45++;
                        i46++;
                        i47 = i49;
                        r77Var12 = r77Var;
                    }
                    if (r77Var12 != null) {
                        r77Var12.e += i47;
                        r77Var12.i += i47;
                    }
                    i43++;
                    i42 = i45;
                }
            }
        }
        return r77VarArr;
    }

    public static int q(wjc wjcVar) {
        if (wjcVar instanceof wkc) {
            return 1;
        }
        if (wjcVar instanceof xkc) {
            return 2;
        }
        if (wjcVar instanceof ykc) {
            return 3;
        }
        if (wjcVar instanceof zkc) {
            return 4;
        }
        if (wjcVar instanceof alc) {
            return 5;
        }
        if (wjcVar instanceof blc) {
            return 6;
        }
        if ((wjcVar instanceof dkc) || (wjcVar instanceof ekc)) {
            return 9;
        }
        if (wjcVar instanceof mlc) {
            return 12;
        }
        return wjcVar instanceof tkc ? 7 : 0;
    }

    public static String w(urc urcVar) {
        StringBuilder sb = new StringBuilder();
        x(urcVar, sb);
        return sb.toString();
    }

    public static void x(urc urcVar, StringBuilder sb) {
        if (urcVar instanceof ssc) {
            sb.append(((ssc) urcVar).text_plain);
            return;
        }
        if (urcVar instanceof gsc) {
            gsc gscVar = (gsc) urcVar;
            if (!eq9.j(gscVar.new_text)) {
                x(gscVar.new_text, sb);
                return;
            } else {
                if (eq9.j(gscVar.old_text)) {
                    return;
                }
                x(gscVar.old_text, sb);
                return;
            }
        }
        if (urcVar instanceof dsc) {
            for (int i = 0; i < urcVar.texts.size(); i++) {
                x(urcVar.texts.get(i), sb);
            }
            return;
        }
        urc urcVar2 = urcVar.text;
        if (urcVar2 != null) {
            x(urcVar2, sb);
        }
    }

    public static qte y(int i) {
        qte qteVar = new qte();
        qteVar.a = i;
        return qteVar;
    }

    public static boolean z(dnc dncVar) {
        return (dncVar instanceof gnc) || ((dncVar instanceof fnc) && (dncVar.flags & 1) != 0);
    }

    public final boolean A() {
        hc2 hc2Var = this.E;
        return hc2Var != null && hc2Var.Gb > 0;
    }

    public final boolean B() {
        ln lnVar;
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.n;
                if (i >= arrayList.size()) {
                    break;
                }
                kte kteVar = (kte) arrayList.get(i);
                if ((kteVar instanceof ep9) && (lnVar = ((ep9) kteVar).I) != null && !lnVar.a.isEmpty()) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final boolean C() {
        z77 z77Var = this.b;
        if (z77Var == null) {
            return false;
        }
        z77Var.getClass();
        return oia.B0 && !z77Var.c4();
    }

    public final boolean D() {
        z77 z77Var = this.b;
        return z77Var != null && z77Var.c4();
    }

    public final boolean E() {
        gm7 gm7Var = this.r;
        return gm7Var == null || !gm7Var.h;
    }

    public final boolean F() {
        hc2 hc2Var = this.E;
        return hc2Var != null && hc2Var.Y2();
    }

    public final boolean G() {
        kte[] M;
        bo9 bo9Var = this.W;
        if (bo9Var != null && (M = bo9Var.M()) != null) {
            for (kte kteVar : M) {
                if (kteVar instanceof ep9) {
                    ep9 ep9Var = (ep9) kteVar;
                    if (ep9Var.Q != null || ep9Var.U != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean H() {
        trc trcVar = this.c;
        return trcVar != null && trcVar.rtl;
    }

    public final void I(fp9 fp9Var) {
        String str;
        String str2;
        ukc ukcVar;
        boolean z;
        int i = 0;
        this.A = 0;
        this.C = 0;
        View view = this.Q;
        ArrayList arrayList = this.g;
        if (view != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                bo9 bo9Var = (bo9) arrayList.get(i2);
                View view2 = bo9Var.b0;
                if (view2 != null && view2 == view) {
                    bo9Var.W();
                    CheckBoxBase checkBoxBase = bo9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    bo9Var.b0 = null;
                }
            }
        }
        this.e.clear();
        this.f.clear();
        arrayList.clear();
        this.h.clear();
        this.j.clear();
        this.k.clear();
        this.l.clear();
        this.m.clear();
        this.n.clear();
        this.o.clear();
        this.p.clear();
        this.q = "";
        this.M = oia.S0;
        this.N = pm.p;
        this.w.setTextSize(pm.M(oia.S0));
        this.x.setTextSize(pm.M(oia.S0));
        this.d = false;
        this.c = null;
        z77 z77Var = this.b;
        if (z77Var == null || z77Var.k == null || z77Var.H0() == null) {
            return;
        }
        trc H0 = z77Var.H0();
        this.c = H0;
        this.d = H0.part;
        this.P = fp9Var;
        ArrayList arrayList2 = new ArrayList(this.c.blocks.size());
        ArrayList arrayList3 = new ArrayList(this.c.blocks.size());
        for (int i3 = 0; i3 < this.c.blocks.size(); i3++) {
            wjc wjcVar = this.c.blocks.get(i3);
            if (wjcVar instanceof ukc) {
                ukc ukcVar2 = (ukc) wjcVar;
                ArrayList b = qbi.b(ukcVar2.blocks);
                if (b != null) {
                    for (int i4 = 0; i4 < b.size(); i4++) {
                        arrayList2.add((wjc) b.get(i4));
                        arrayList3.add(ukcVar2);
                    }
                }
            } else {
                arrayList2.add(wjcVar);
                arrayList3.add(null);
            }
        }
        HashMap hashMap = new HashMap();
        int i5 = 0;
        ukc ukcVar3 = null;
        String str3 = null;
        String str4 = "after:";
        while (i5 < arrayList2.size()) {
            wjc wjcVar2 = (wjc) arrayList2.get(i5);
            ukc ukcVar4 = (ukc) arrayList3.get(i5);
            if (ukcVar4 != ukcVar3 || i5 == 0) {
                if (ukcVar4 == null || ukcVar4.id == null) {
                    str = str4;
                } else {
                    String str5 = "group:" + ukcVar4.id;
                    int intValue = hashMap.containsKey(str5) ? ((Integer) hashMap.get(str5)).intValue() : i;
                    hashMap.put(str5, Integer.valueOf(intValue + 1));
                    if (intValue != 0) {
                        str5 = str5 + "#" + intValue;
                    }
                    str4 = str5;
                    str = "after:".concat(str4);
                }
                str2 = str;
                str3 = str4;
                ukcVar = ukcVar4;
            } else {
                ukcVar = ukcVar3;
                str2 = str4;
            }
            int size = arrayList.size();
            String str6 = str3;
            bo9 j = j(wjcVar2, 0, new Rect(), 0, N(i5, arrayList2));
            for (int i6 = size; i6 < arrayList.size(); i6++) {
                ((bo9) arrayList.get(i6)).P = str6;
                ((bo9) arrayList.get(i6)).Q = ukcVar4 != null && ukcVar4.no_animate;
            }
            if ((j instanceof vo9) && (((z = wjcVar2 instanceof ilc)) || l.H(wjcVar2))) {
                vo9 vo9Var = (vo9) j;
                vo9Var.k0((i5 == 0 && z) ? 0 : vo9Var.f0, i5 == arrayList2.size() + (-1) ? 0 : vo9Var.g0);
            }
            i5++;
            str3 = str6;
            ukcVar3 = ukcVar;
            str4 = str2;
            i = 0;
        }
        int i7 = 0;
        while (i7 < arrayList.size()) {
            bo9 bo9Var2 = (bo9) arrayList.get(i7);
            if ((bo9Var2 instanceof vo9) && bo9Var2.w > 0) {
                int i8 = i7 + 1;
                ((vo9) bo9Var2).k0(pm.M(i7 > 0 && ((bo9) arrayList.get(i7 + (-1))).w > 0 ? 3.0f : 6.0f), pm.M(i8 < arrayList.size() && ((bo9) arrayList.get(i8)).w > 0 ? 3.0f : 6.0f));
            }
            i7++;
        }
        this.P = null;
        if (this.r != null) {
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                ((bo9) arrayList.get(i9)).O = this.r;
            }
            this.r.k(p());
        }
        if (view != null) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                ((bo9) arrayList.get(i10)).o(view);
            }
        }
        P();
        W();
    }

    public final boolean K(trc trcVar, int i) {
        return (this.c == trcVar && this.M == oia.S0 && Math.abs(this.N - pm.p) <= 0.1f && i == this.B) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L(MotionEvent motionEvent) {
        int i;
        float f;
        int actionMasked = motionEvent.getActionMasked();
        boolean X = X();
        ArrayList arrayList = this.g;
        if (X && (arrayList.get(0) instanceof fq9)) {
            i = -this.S;
        } else {
            if (C()) {
                f = 0.0f;
                if (actionMasked == 0 || (motionEvent.getX() >= f && motionEvent.getX() <= this.C + this.T)) {
                    if (this.d) {
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        RectF rectF = this.K;
                        if (actionMasked == 0) {
                            if (rectF.contains(x, y)) {
                                this.L = true;
                                a61 a61Var = this.G;
                                if (a61Var != null) {
                                    a61Var.c(true);
                                    return true;
                                }
                                return true;
                            }
                        } else if (this.L) {
                            if (actionMasked == 2) {
                                if (!rectF.contains(x, y)) {
                                    a61 a61Var2 = this.G;
                                    if (a61Var2 != null) {
                                        a61Var2.c(false);
                                    }
                                    this.L = false;
                                    return true;
                                }
                            } else if (actionMasked == 1 || actionMasked == 3) {
                                a61 a61Var3 = this.G;
                                if (a61Var3 != null) {
                                    a61Var3.c(false);
                                }
                                boolean z = actionMasked == 1 && rectF.contains(x, y);
                                this.L = false;
                                if (z && this.F != null && this.E != null) {
                                    View view = this.Q;
                                    if (view != null) {
                                        view.performHapticFeedback(3, 2);
                                    }
                                    this.F.A(this.E);
                                }
                            }
                            return true;
                        }
                    }
                    if (actionMasked != 0) {
                        this.W = null;
                        float y2 = motionEvent.getY();
                        int i2 = 0;
                        int i3 = 0;
                        while (true) {
                            if (i2 >= arrayList.size()) {
                                break;
                            }
                            bo9 bo9Var = (bo9) arrayList.get(i2);
                            if (bo9Var.T()) {
                                int J = bo9Var.J();
                                float f2 = i3;
                                if (y2 < f2 || y2 >= i3 + J) {
                                    i3 += J;
                                } else {
                                    motionEvent.offsetLocation(0.0f, -i3);
                                    boolean g0 = bo9Var.g0(motionEvent);
                                    motionEvent.offsetLocation(0.0f, f2);
                                    if (g0) {
                                        this.W = bo9Var;
                                        this.X = i3;
                                        return true;
                                    }
                                }
                            }
                            i2++;
                        }
                    } else if (this.W != null) {
                        motionEvent.offsetLocation(0.0f, -this.X);
                        boolean g02 = this.W.g0(motionEvent);
                        motionEvent.offsetLocation(0.0f, this.X);
                        if (actionMasked != 1 && actionMasked != 3) {
                            return g02;
                        }
                        this.W = null;
                        return g02;
                    }
                }
                return false;
            }
            i = this.S;
        }
        f = i;
        if (actionMasked == 0) {
        }
        if (this.d) {
        }
        if (actionMasked != 0) {
        }
        return false;
    }

    public final ArrayList O(int i) {
        ArrayList arrayList = new ArrayList();
        if (i >= 0) {
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                yn9 yn9Var = (yn9) obj;
                if (i >= yn9Var.a && i <= yn9Var.b) {
                    arrayList.add(yn9Var);
                }
            }
            Collections.sort(arrayList, new eh7((byte) 26));
        }
        return arrayList;
    }

    public final void P() {
        ArrayList arrayList;
        this.A = 0;
        this.C = 0;
        ArrayList arrayList2 = this.n;
        arrayList2.clear();
        ArrayList arrayList3 = this.o;
        arrayList3.clear();
        ArrayList arrayList4 = this.p;
        arrayList4.clear();
        int i = 0;
        while (true) {
            arrayList = this.g;
            if (i >= arrayList.size()) {
                break;
            }
            this.C = Math.max(this.C, ((bo9) arrayList.get(i)).L());
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            bo9 bo9Var = (bo9) arrayList.get(i2);
            if (bo9Var instanceof uo9) {
                uo9 uo9Var = (uo9) bo9Var;
                int i3 = this.C;
                int i4 = uo9Var.k0;
                int i5 = uo9Var.j0;
                Rect rect = uo9Var.b;
                int max = Math.max(i4, Math.min(i5, Math.max(0, (i3 - rect.left) - rect.right)));
                uo9Var.l0 = max;
                fqe fqeVar = uo9Var.d0;
                fqeVar.setRenderWidth(max);
                uo9Var.m0 = fqeVar.getRenderHeight();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            bo9 bo9Var2 = (bo9) arrayList.get(i7);
            boolean T = bo9Var2.T();
            bo9Var2.S = i6;
            bo9Var2.T = 0;
            bo9Var2.W = T;
            Rect rect2 = bo9Var2.b;
            bo9Var2.a0(rect2.left, rect2.top + i6, i7);
            if (T) {
                kte[] M = bo9Var2.M();
                if (M != null) {
                    for (kte kteVar : M) {
                        if (kteVar != null && kteVar.a() != null) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            arrayList3.add(Integer.valueOf(sb.length()));
                            arrayList4.add(Integer.valueOf(i7));
                            arrayList2.add(kteVar);
                            CharSequence text = kteVar.a().getText();
                            if (text != null) {
                                sb.append(text);
                            }
                        }
                    }
                }
                int J = bo9Var2.J();
                bo9Var2.T = J;
                i6 += J;
            }
        }
        this.A = i6;
        this.q = sb;
    }

    public final void R(int i, int i2) {
        if (this.S == i && this.T == i2) {
            return;
        }
        this.S = i;
        this.T = i2;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i3 >= arrayList.size()) {
                return;
            }
            bo9 bo9Var = (bo9) arrayList.get(i3);
            if (bo9Var instanceof ho9) {
                ho9 ho9Var = (ho9) bo9Var;
                ep9 ep9Var = ho9Var.d0;
                ep9Var.c = (pm.M(53.0f) + (ho9Var.Y - ho9Var.a.S)) - ep9Var.f;
            }
            i3++;
        }
    }

    public final void S(hc2 hc2Var, ac2 ac2Var) {
        this.E = hc2Var;
        this.F = ac2Var;
    }

    public final void T(CharacterStyle characterStyle, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (!(characterStyle instanceof cp9)) {
            spannableStringBuilder.setSpan(characterStyle, i, i2, 33);
            return;
        }
        int i3 = ((cp9) characterStyle).b;
        cp9[] cp9VarArr = (cp9[]) spannableStringBuilder.getSpans(i, i2, cp9.class);
        if (cp9VarArr == null || cp9VarArr.length <= 0) {
            U(spannableStringBuilder, i, i2, i3);
            return;
        }
        Arrays.sort(cp9VarArr, Comparator$-CC.comparingInt(new ko1(spannableStringBuilder, (byte) 2)));
        for (int i4 = 0; i4 < cp9VarArr.length; i4++) {
            int spanStart = spannableStringBuilder.getSpanStart(cp9VarArr[i4]);
            int spanEnd = spannableStringBuilder.getSpanEnd(cp9VarArr[i4]);
            if (spanStart > i) {
                U(spannableStringBuilder, i, spanStart, i3);
            }
            i = Math.max(i, spanEnd);
        }
        if (i < i2) {
            U(spannableStringBuilder, i, i2, i3);
        }
    }

    public final void U(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
        while (i < i2) {
            int nextSpanTransition = spannableStringBuilder.nextSpanTransition(i, i2, URLSpan.class);
            spannableStringBuilder.setSpan(new cp9(this, i3, ((URLSpan[]) spannableStringBuilder.getSpans(i, nextSpanTransition, URLSpan.class)).length > 0), i, nextSpanTransition, 33);
            i = nextSpanTransition;
        }
    }

    public final void V(gm7 gm7Var) {
        this.r = gm7Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            ((bo9) arrayList.get(i)).O = gm7Var;
            arrayList.get(i);
            ((bo9) arrayList.get(i)).getClass();
            i++;
        }
    }

    public final void W() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            ((bo9) arrayList.get(i)).e0();
            i++;
        }
    }

    public final boolean X() {
        ArrayList arrayList = this.g;
        if (arrayList.isEmpty()) {
            return false;
        }
        bo9 bo9Var = (bo9) arrayList.get(0);
        return (bo9Var instanceof oo9) || (bo9Var instanceof ap9) || (bo9Var instanceof go9) || (bo9Var instanceof so9) || (bo9Var instanceof fq9);
    }

    public final void a0(int i) {
        ep9 ep9Var;
        View view;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 >= arrayList.size()) {
                return;
            }
            kte kteVar = (kte) arrayList.get(i2);
            if ((kteVar instanceof ep9) && (view = (ep9Var = (ep9) kteVar).W) != null) {
                pn.release(view, ep9Var.I);
                ep9Var.I = null;
                ep9Var.I = pn.update(i, ep9Var.W, ep9Var.a.v && !ep9Var.w, (ln) null, ep9Var.b);
            }
            i2++;
        }
    }

    public final void b(View view) {
        View view2 = this.Q;
        if (view == view2) {
            return;
        }
        if (view2 != null) {
            f(view2);
        }
        this.Q = view;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            ((bo9) arrayList.get(i)).o(view);
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00df, code lost:
    
        if (z(r11.color) != false) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(iqb iqbVar, s8d s8dVar) {
        jfc jfcVar;
        bnc bncVar;
        dnc dncVar;
        this.y.a(this.b, s8dVar, iqbVar, this.D, 1);
        z77 z77Var = this.b;
        if (z77Var == null || z77Var.c4() || z77Var.f6()) {
            return;
        }
        boolean z = true;
        if (z77Var.e1 < 0 && z77Var.g1 == null && (!z77Var.E4() || (dncVar = z77Var.Z0) == null || dncVar.color == -1)) {
            fac facVar = z77Var.k;
            int i = this.a;
            if (facVar != null && (jfcVar = facVar.fwd_from) != null && (bncVar = jfcVar.from_id) != null) {
                long n = nth.n(bncVar);
                z = n >= 0 ? false : false;
            } else if (nth.B(z77.E0(facVar)) || z77Var.D3()) {
                if (s8dVar != null) {
                }
            } else {
                if (z77Var.B3() && iqbVar != null) {
                    if (iqbVar.signature_profiles) {
                        long d1 = z77Var.d1();
                        if (d1 < 0) {
                        }
                    } else {
                        z = z(iqbVar.color);
                    }
                }
            }
        }
        if (z) {
            return;
        }
        wue wueVar = this.D;
        this.y.p(ave.u0(ave.xi, this.D), wueVar != null ? wueVar.a() : ave.I.o());
    }

    public final void f(View view) {
        View view2 = this.Q;
        if (view2 != view || view2 == null) {
            return;
        }
        rsa rsaVar = this.R;
        if (rsaVar != null) {
            rsaVar.b(view);
            this.R = null;
        }
        this.Q = null;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                break;
            }
            bo9 bo9Var = (bo9) arrayList.get(i);
            View view3 = bo9Var.b0;
            if (view3 != null && view3 == view) {
                bo9Var.W();
                CheckBoxBase checkBoxBase = bo9Var.r;
                if (checkBoxBase != null) {
                    checkBoxBase.l = false;
                }
                bo9Var.b0 = null;
            }
            i++;
        }
        if (view == this.E) {
            this.E = null;
            this.F = null;
        }
    }

    public final void g(Canvas canvas, int i, int i2, nc2 nc2Var) {
        float f;
        float f2;
        fp9 fp9Var;
        nc2 nc2Var2;
        ac2 ac2Var;
        R(i, i2);
        this.w.linkColor = ave.u0(D() ? ave.Sc : ave.Rc, this.D);
        boolean z = this.d;
        int min = Math.min(this.A, pm.M(900.0f));
        if (z) {
            canvas.saveLayerAlpha(-i, 0.0f, this.C + i2, min, ws7.d4, 31);
        }
        hc2 hc2Var = this.E;
        boolean z2 = hc2Var != null && hc2Var.qd > 0;
        if (z2) {
            float f3 = hc2Var.od - hc2Var.x0;
            f2 = hc2Var.qd + f3;
            f = f3;
            nc2Var2 = nc2Var;
            fp9Var = this;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            fp9Var = this;
            nc2Var2 = nc2Var;
        }
        fp9Var.h(canvas, nc2Var2, z2, f, f2);
        if (z) {
            RectF rectF = pm.P;
            rectF.set(-i, min - pm.M(32.0f), this.C + i2, min);
            this.z.l(canvas, rectF, 3, 1.0f);
            canvas.restore();
            int u0 = ave.u0(D() ? ave.Ib : ave.vd, this.D);
            if (this.I == null) {
                this.I = new ore(rf6.M0(2131744862, null), 16.0f, pm.o());
            }
            a61 a61Var = this.G;
            if (a61Var == null) {
                this.G = new a61(this.Q, 1.5f, 2.0f);
            } else {
                View view = a61Var.a;
                View view2 = this.Q;
                if (view != view2) {
                    a61Var.a = view2;
                }
            }
            Paint paint = this.H;
            if (paint == null) {
                paint = new Paint(1);
                this.H = paint;
            }
            paint.setColor(ave.q1(0.1f, u0));
            float M = pm.M(42.0f);
            float f4 = this.I.c;
            float M2 = ((this.C + this.S) + this.T) - pm.M(24.0f);
            int i3 = this.C;
            float f5 = (((i3 + r13) + this.T) / 2.0f) - this.S;
            float M3 = pm.M(4.0f) + min;
            float f6 = M2 / 2.0f;
            RectF rectF2 = this.K;
            rectF2.set(f5 - f6, M3, f5 + f6, M + M3);
            hc2 hc2Var2 = this.E;
            boolean z3 = (hc2Var2 == null || (ac2Var = this.F) == null || !ac2Var.j1(hc2Var2, 7)) ? false : true;
            ge6 ge6Var = this.J;
            if (ge6Var != null && !z3 && !ge6Var.c() && !this.J.d()) {
                this.J.a();
            }
            ge6 ge6Var2 = this.J;
            if (ge6Var2 == null) {
                if (z3) {
                    ge6 ge6Var3 = new ge6();
                    this.J = ge6Var3;
                    ge6Var3.x.setStrokeWidth(pm.M(1.25f));
                    this.J.D = true;
                }
            } else if (z3 && (ge6Var2.c() || this.J.d())) {
                ge6 ge6Var4 = this.J;
                ge6Var4.b = -1L;
                ge6Var4.c = -1L;
            }
            ge6 ge6Var5 = this.J;
            if (ge6Var5 != null) {
                ge6Var5.g(ave.q1(0.1f, u0), ave.q1(0.3f, u0), ave.q1(0.3f, u0), ave.q1(1.2f, u0));
            }
            float a = this.G.a(0.075f);
            boolean z4 = a != 1.0f;
            if (z4) {
                canvas.save();
                canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            }
            canvas.drawRoundRect(rectF2, pm.M(8.0f), pm.M(8.0f), this.H);
            ge6 ge6Var6 = this.J;
            if (ge6Var6 != null && !ge6Var6.c()) {
                this.J.e(rectF2);
                this.J.j(8.0f);
                this.J.draw(canvas);
                View view3 = this.Q;
                if (view3 != null) {
                    view3.invalidate();
                }
            }
            this.I.c(rectF2.centerX() - (f4 / 2.0f), rectF2.centerY(), 1.0f, u0, canvas);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final void h(Canvas canvas, nc2 nc2Var, boolean z, float f, float f2) {
        View view;
        float f3;
        float f4;
        Canvas canvas2;
        ho9 ho9Var;
        float f5;
        int i;
        float f6;
        int J;
        int i2;
        float f7;
        Canvas canvas3 = canvas;
        float f8 = 0.0f;
        float f9 = 1.0f;
        int i3 = 0;
        if (!this.h.isEmpty()) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                yn9 yn9Var = (yn9) arrayList.get(i4);
                int r = r(yn9Var.a, nc2Var);
                int i6 = yn9Var.b;
                ArrayList arrayList2 = this.g;
                float f10 = 4.0f;
                if (i6 < 0 || i6 >= arrayList2.size() || nc2Var == null || !(this.s || this.u)) {
                    int i7 = i3;
                    int i8 = i7;
                    while (true) {
                        if (i7 >= arrayList2.size()) {
                            i2 = this.A;
                            break;
                        }
                        bo9 bo9Var = (bo9) arrayList2.get(i7);
                        boolean T = bo9Var.T();
                        Rect rect = bo9Var.b;
                        if (T) {
                            float f11 = f10;
                            int J2 = ((nc2Var == null || !(this.s || this.u)) ? bo9Var.J() : pm.Y1(Math.max(f8, Math.min(1.0f, nc2Var.N1)), bo9Var.V, bo9Var.T)) + i8;
                            if (i7 != i6 || rect.bottom <= pm.M(f11)) {
                                f7 = f11;
                            } else {
                                f7 = f11;
                                J2 = dd8.e(f7, rect.bottom, J2);
                            }
                            i8 = J2;
                        } else {
                            f7 = f10;
                        }
                        if (i7 == i6) {
                            i2 = i8;
                            break;
                        } else {
                            i7++;
                            f10 = f7;
                            f8 = 0.0f;
                        }
                    }
                } else {
                    float max = Math.max(f8, Math.min(1.0f, nc2Var.N1));
                    bo9 bo9Var2 = (bo9) arrayList2.get(i6);
                    int d = c50.d(4.0f, bo9Var2.b.bottom, i3);
                    float f12 = (bo9Var2.U + bo9Var2.V) - (bo9Var2.X ? d : i3);
                    float f13 = bo9Var2.S + bo9Var2.T;
                    if (!bo9Var2.W) {
                        d = i3;
                    }
                    i2 = Math.round(pm.V1(f12, f13 - d, max));
                }
                int i9 = yn9Var.b;
                ArrayList arrayList3 = this.g;
                float f14 = 1.0f;
                for (int i10 = yn9Var.a; i10 < Math.min(i9 + 1, arrayList3.size()); i10++) {
                    bo9 bo9Var3 = (bo9) arrayList3.get(i10);
                    if (bo9Var3.T()) {
                        f14 *= bo9Var3.A();
                    }
                }
                int M = pm.M(3.0f) * yn9Var.d;
                int i11 = yn9Var.e + M;
                int i12 = M + yn9Var.f;
                if (i2 - r > i11 + i12) {
                    r += i11;
                    i2 -= i12;
                }
                RectF rectF = pm.P;
                rectF.set(yn9Var.c, r, this.C - pm.M(yn9Var.d * 12), i2);
                canvas3.save();
                canvas3.scale(f14, f14, rectF.centerX(), rectF.centerY());
                float floor = (float) Math.floor(oia.U0 / 3.0f);
                this.y.d(canvas3, rectF, floor, floor, floor, 1.0f, false, false);
                this.y.f(canvas3, rectF, 1.0f);
                canvas3.restore();
                size = size;
                i4 = i5;
                f8 = 0.0f;
                i3 = 0;
            }
        }
        int i13 = 0;
        while (i13 < this.g.size()) {
            bo9 bo9Var4 = (bo9) this.g.get(i13);
            if ((bo9Var4 instanceof qo9) && (bo9Var4.W || bo9Var4.X)) {
                qo9 qo9Var = (qo9) bo9Var4;
                int r2 = qo9Var.c0.r();
                ep9 ep9Var = qo9Var.d0;
                int max2 = Math.max(r2, ep9Var != null ? ep9Var.r() : 0);
                if (max2 > 0) {
                    boolean z2 = nc2Var != null && (this.s || this.u);
                    float max3 = z2 ? Math.max(0.0f, Math.min(f9, nc2Var.N1)) : f9;
                    float V1 = z2 ? pm.V1(qo9Var.X ? f9 : 0.0f, qo9Var.W ? f9 : 0.0f, max3) : qo9Var.W ? f9 : 0.0f;
                    if (V1 > 0.0f) {
                        float f15 = ((this.C + this.T) - this.S) / 2.0f;
                        float f16 = max2 / 2.0f;
                        float M2 = (f15 - f16) - pm.M(30.0f);
                        float M3 = f15 + f16 + pm.M(30.0f);
                        if (z2) {
                            f6 = pm.V1(qo9Var.U, qo9Var.S, max3);
                            J = pm.Y1(max3, qo9Var.V, qo9Var.T);
                        } else {
                            f6 = qo9Var.S;
                            J = qo9Var.J();
                        }
                        float M4 = pm.M(8.0f) + f6;
                        float M5 = (f6 + J) - pm.M(8.0f);
                        if (M5 > M4) {
                            RectF rectF2 = pm.P;
                            rectF2.set(M2, M4, M3, M5);
                            float floor2 = (float) Math.floor(oia.U0 / 2.0f);
                            this.y.d(canvas3, rectF2, floor2, floor2, floor2, V1, false, false);
                            Drawable drawable = this.i;
                            if (drawable == null) {
                                drawable = a.b.getDrawable(R.drawable.mini_quote).mutate();
                                this.i = drawable;
                            }
                            drawable.setColorFilter(this.y.h(), PorterDuff.Mode.SRC_IN);
                            this.i.setAlpha((int) (V1 * 255.0f));
                            int intrinsicWidth = this.i.getIntrinsicWidth();
                            int intrinsicHeight = this.i.getIntrinsicHeight();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i14 = (int) M2;
                            int i15 = (int) M4;
                            i = i13;
                            this.i.setBounds(pm.M(8.0f) + i14, pm.M(7.0f) + i15, dd8.v(8.0f, i14, intrinsicWidth), dd8.v(7.0f, i15, intrinsicHeight));
                            canvas3.scale(-1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i16 = (int) M3;
                            int i17 = (int) M5;
                            this.i.setBounds(zo6.A(8.0f, i16, intrinsicWidth), zo6.A(7.0f, i17, intrinsicHeight), i16 - pm.M(8.0f), i17 - pm.M(7.0f));
                            canvas3.scale(1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            this.i.setAlpha(ws7.d4);
                            i13 = i + 1;
                            f9 = 1.0f;
                        }
                    }
                }
            }
            i = i13;
            i13 = i + 1;
            f9 = 1.0f;
        }
        z77 z77Var = this.b;
        boolean z3 = this.O || (z77Var != null && gg7.w1(this.a).o4.E(z77Var));
        if (z3 || this.U != null) {
            un unVar = this.U;
            if (unVar == null) {
                un unVar2 = new un(0L, 350L, t43.h);
                this.U = unVar2;
                unVar = unVar2;
            }
            float f17 = unVar.f(false, z3 ? 1.0f : 0.0f);
            this.V = f17;
            if (f17 > 0.0f && (view = this.Q) != null) {
                view.invalidate();
            }
        } else {
            this.V = 0.0f;
        }
        if (nc2Var == null || !(this.s || this.u)) {
            f3 = 1.0f;
            f4 = 1.0f;
        } else {
            f3 = 1.0f;
            f4 = Math.max(0.0f, Math.min(1.0f, nc2Var.N1));
        }
        this.t = f4;
        if (f4 >= f3) {
            this.s = false;
            this.u = false;
        }
        boolean z4 = this.s;
        boolean z5 = (z4 || this.u) ? false : z;
        boolean z6 = z4 && f4 < 1.0f;
        if (z6) {
            ArrayList arrayList4 = this.g;
            for (int i18 = 0; i18 < arrayList4.size(); i18++) {
                bo9 bo9Var5 = (bo9) arrayList4.get(i18);
                if (bo9Var5 instanceof ho9) {
                    ho9 ho9Var2 = (ho9) bo9Var5;
                    ho9Var2.j0 = pm.V1(ho9Var2.U, ho9Var2.S, f4) + ho9Var2.J();
                    int i19 = i18 + 1;
                    while (true) {
                        if (i19 >= arrayList4.size()) {
                            f5 = Float.MAX_VALUE;
                            break;
                        }
                        bo9 bo9Var6 = (bo9) arrayList4.get(i19);
                        do {
                            bo9Var6 = bo9Var6.R;
                            if (bo9Var6 == null) {
                                f5 = pm.V1(((bo9) arrayList4.get(i19)).U, ((bo9) arrayList4.get(i19)).S, f4);
                                break;
                            }
                        } while (bo9Var6 != ho9Var2);
                        i19++;
                    }
                    ho9Var2.k0 = f5;
                }
            }
        }
        ArrayList arrayList5 = this.g;
        for (int i20 = 0; i20 < arrayList5.size(); i20++) {
            bo9 bo9Var7 = (bo9) arrayList5.get(i20);
            if (bo9Var7 instanceof wo9) {
                wo9 wo9Var = (wo9) bo9Var7;
                wo9Var.o0 = pm.V1(wo9Var.n0 ? 1.0f : 0.0f, wo9Var.m0 ? 1.0f : 0.0f, f4);
                wo9Var.p0 = pm.Y1(f4, wo9Var.V, wo9Var.T);
            }
        }
        int i21 = 0;
        while (i21 < this.g.size()) {
            bo9 bo9Var8 = (bo9) this.g.get(i21);
            if (bo9Var8.W || bo9Var8.X) {
                float V12 = pm.V1(bo9Var8.U, bo9Var8.S, f4);
                boolean z7 = bo9Var8 instanceof io9;
                float V13 = z7 ? 1.0f : pm.V1(bo9Var8.X ? 1.0f : 0.0f, bo9Var8.W ? 1.0f : 0.0f, f4);
                if (V13 > 0.0f) {
                    int J3 = bo9Var8.J();
                    if (!z5 || (J3 + V12 > f && V12 < f2)) {
                        canvas3.save();
                        if (z6 && (ho9Var = bo9Var8.R) != null && !z7) {
                            float f18 = -3.4028235E38f;
                            float f19 = Float.MAX_VALUE;
                            for (ho9Var = bo9Var8.R; ho9Var != null; ho9Var = ho9Var.R) {
                                f18 = Math.max(f18, ho9Var.j0);
                                f19 = Math.min(f19, ho9Var.k0);
                            }
                            if (f19 <= f18) {
                                canvas3.restore();
                            } else {
                                canvas3.clipRect(-this.S, f18, this.C + this.T, f19);
                            }
                        }
                        canvas3.translate(0.0f, V12);
                        if (V13 < 1.0f) {
                            canvas2 = canvas3;
                            int saveLayerAlpha = canvas2.saveLayerAlpha(-this.S, 0.0f, this.C + this.T, J3, (int) (V13 * 255.0f), 31);
                            bo9Var8.u(canvas2);
                            canvas2.restoreToCount(saveLayerAlpha);
                        } else {
                            canvas2 = canvas3;
                            bo9Var8.u(canvas2);
                        }
                        canvas2.restore();
                        i21++;
                        canvas3 = canvas2;
                    }
                }
            }
            canvas2 = canvas3;
            i21++;
            canvas3 = canvas2;
        }
        if (f4 >= f3) {
            W();
        }
    }

    public final void i(Canvas canvas, ColorFilter colorFilter) {
        ho9 ho9Var;
        if (!E()) {
            return;
        }
        boolean z = this.s;
        float f = (z || this.u) ? this.t : 1.0f;
        boolean z2 = z && f < 1.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            bo9 bo9Var = (bo9) arrayList.get(i);
            boolean z3 = bo9Var.W;
            if (z3 || bo9Var.X) {
                boolean z4 = bo9Var instanceof io9;
                float V1 = z4 ? 1.0f : pm.V1(bo9Var.X ? 1.0f : 0.0f, z3 ? 1.0f : 0.0f, f);
                if (V1 > 0.0f) {
                    int save = canvas.save();
                    if (z2 && (ho9Var = bo9Var.R) != null && !z4) {
                        float f2 = -3.4028235E38f;
                        float f3 = Float.MAX_VALUE;
                        for (ho9Var = bo9Var.R; ho9Var != null; ho9Var = ho9Var.R) {
                            f2 = Math.max(f2, ho9Var.j0);
                            f3 = Math.min(f3, ho9Var.k0);
                        }
                        if (f3 <= f2) {
                            canvas.restore();
                        } else {
                            canvas.clipRect(-this.S, f2, this.C + this.T, f3);
                        }
                    }
                    canvas.translate(0.0f, pm.V1(bo9Var.U, bo9Var.S, f));
                    if (V1 < 1.0f) {
                        canvas.saveLayerAlpha(-this.S, 0.0f, this.C + this.T, bo9Var.J(), (int) (V1 * 255.0f), 31);
                    }
                    bo9Var.t(canvas, colorFilter);
                    canvas.restoreToCount(save);
                }
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v121 */
    /* JADX WARN: Type inference failed for: r0v69, types: [vo9, wo9] */
    /* JADX WARN: Type inference failed for: r0v96, types: [int] */
    public final bo9 j(wjc wjcVar, int i, Rect rect, int i2, boolean z) {
        int i3;
        TLRPC.Document s;
        dkc dkcVar;
        ro9 ro9Var;
        int i4;
        int i5;
        int i6;
        fp9 fp9Var;
        amc amcVar;
        bo9 bo9Var;
        wjc wjcVar2;
        fp9 fp9Var2;
        boolean N;
        fp9 fp9Var3 = this;
        Rect rect2 = rect;
        int i7 = rect2.left + rect2.right;
        int i8 = fp9Var3.B;
        if (i7 < i8) {
            boolean z2 = false;
            int i9 = 0;
            if (wjcVar instanceof ukc) {
                ArrayList b = qbi.b(((ukc) wjcVar).blocks);
                if (b != null) {
                    bo9 bo9Var2 = null;
                    while (i9 < b.size()) {
                        wjc wjcVar3 = (wjc) b.get(i9);
                        if (i9 == 0) {
                            fp9 fp9Var4 = fp9Var3;
                            wjcVar2 = wjcVar3;
                            fp9Var2 = fp9Var4;
                            N = z;
                        } else {
                            fp9 fp9Var5 = fp9Var3;
                            wjcVar2 = wjcVar3;
                            fp9Var2 = fp9Var5;
                            N = N(i9, b);
                        }
                        bo9 j = fp9Var2.j(wjcVar2, i, rect2, i2, N);
                        fp9 fp9Var6 = fp9Var2;
                        if (j != null) {
                            bo9Var2 = j;
                        }
                        i9++;
                        fp9Var3 = fp9Var6;
                        rect2 = rect;
                    }
                    return bo9Var2;
                }
            } else {
                int i10 = i2;
                boolean z3 = wjcVar instanceof tlc;
                ArrayList arrayList = fp9Var3.g;
                if (z3) {
                    yo9 yo9Var = new yo9(fp9Var3, new Rect(), i8, fp9Var3.l(wjcVar.text, 0));
                    arrayList.add(yo9Var);
                    return yo9Var;
                }
                if (l.H(wjcVar) || (wjcVar instanceof tkc) || (wjcVar instanceof ilc)) {
                    boolean H = l.H(wjcVar);
                    vo9 vo9Var = new vo9(fp9Var3, rect, i8, fp9Var3.l(wjcVar.text, Q(i10, q(wjcVar))));
                    if (H) {
                        vo9Var.k0(pm.M(10.0f), pm.M(6.0f));
                    } else if (wjcVar instanceof ilc) {
                        vo9Var.k0(z ? 0 : pm.M(6.0f), pm.M(6.0f));
                    }
                    vo9Var.J = wjcVar instanceof wkc ? 2131753983 : wjcVar instanceof xkc ? 2131753982 : wjcVar instanceof ykc ? 2131753981 : wjcVar instanceof zkc ? 2131753980 : wjcVar instanceof alc ? 2131753979 : wjcVar instanceof blc ? 2131753978 : wjcVar instanceof tkc ? 2131753985 : 0;
                    arrayList.add(vo9Var);
                    return vo9Var;
                }
                if (wjcVar instanceof llc) {
                    llc llcVar = (llc) wjcVar;
                    fp9 fp9Var7 = fp9Var3.P;
                    if (fp9Var7 != null) {
                        ArrayList arrayList2 = fp9Var7.g;
                        int size = arrayList2.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList2.get(i11);
                            i11++;
                            bo9 bo9Var3 = (bo9) obj;
                            if (po9.class.isInstance(bo9Var3) && (bo9Var3 instanceof po9)) {
                                String str = ((po9) bo9Var3).t0;
                                String w = w(wjcVar.text);
                                if ((str == null || str.length() > w.length() || w.length() <= 0) ? false : w.startsWith(str)) {
                                    bo9Var = (bo9) po9.class.cast(bo9Var3);
                                    break;
                                }
                            }
                        }
                    }
                    bo9Var = null;
                    po9 po9Var = new po9(fp9Var3, rect, fp9Var3.B, llcVar, (po9) bo9Var);
                    po9Var.J = 2131754008;
                    arrayList.add(po9Var);
                    return po9Var;
                }
                fp9 fp9Var8 = fp9Var3;
                boolean z4 = wjcVar instanceof dlc;
                TextPaint textPaint = fp9Var8.x;
                if (!z4) {
                    fp9 fp9Var9 = fp9Var8;
                    boolean z5 = true;
                    if (wjcVar instanceof glc) {
                        glc glcVar = (glc) wjcVar;
                        int i12 = i + 1;
                        textPaint.setTextSize(pm.M(oia.S0));
                        new TextPaint(textPaint).setTypeface(pm.o());
                        int M = pm.M(16.0f);
                        for (int i13 = 0; i13 < glcVar.items.size(); i13++) {
                            M = Math.max(M, pm.M(8.0f) + ((int) Math.ceil(r1.measureText(M(glcVar, r12, i13)))) + (glcVar.items.get(i13).checkbox ? pm.M(26.0f) : 0));
                        }
                        Rect rect3 = new Rect(rect);
                        if (fp9Var9.H()) {
                            rect3.right += M;
                        } else {
                            rect3.left += M;
                        }
                        int i14 = 0;
                        while (i14 < glcVar.items.size()) {
                            emc emcVar = glcVar.items.get(i14);
                            if (emcVar instanceof hmc) {
                                hmc hmcVar = (hmc) emcVar;
                                vo9 vo9Var2 = new vo9(fp9Var9, new Rect(rect3), i8, fp9Var9.l(hmcVar.text, i10));
                                vo9Var2.n = M;
                                vo9Var2.d0(M(glcVar, hmcVar, i14));
                                if (hmcVar.checkbox) {
                                    vo9Var2.c0(hmcVar, hmcVar.checked);
                                }
                                boolean z6 = hmcVar.checkbox;
                                boolean z7 = hmcVar.checked;
                                vo9Var2.w = i12;
                                vo9Var2.x = z5;
                                vo9Var2.y = z6;
                                vo9Var2.H = z7;
                                arrayList.add(vo9Var2);
                            } else if (emcVar instanceof fmc) {
                                fmc fmcVar = (fmc) emcVar;
                                if (!fmcVar.blocks.isEmpty()) {
                                    boolean z8 = false;
                                    int i15 = 0;
                                    while (i15 < fmcVar.blocks.size()) {
                                        fp9 fp9Var10 = fp9Var9;
                                        int i16 = i12;
                                        bo9 j2 = fp9Var10.j(fmcVar.blocks.get(i15), i16, new Rect(rect3), i10, N(i15, fmcVar.blocks));
                                        fp9Var9 = fp9Var10;
                                        i12 = i16;
                                        int i17 = i10;
                                        if (j2 != null && !z8) {
                                            j2.n = M;
                                            if (fmcVar.checkbox) {
                                                j2.c0(fmcVar, fmcVar.checked);
                                            }
                                            j2.d0(M(glcVar, fmcVar, i14));
                                            if (fmcVar.checkbox) {
                                                j2.c0(fmcVar, fmcVar.checked);
                                            }
                                            boolean z9 = fmcVar.checkbox;
                                            boolean z10 = fmcVar.checked;
                                            j2.w = i12;
                                            j2.x = true;
                                            j2.y = z9;
                                            j2.H = z10;
                                            z8 = true;
                                        }
                                        i15++;
                                        i10 = i17;
                                    }
                                    i5 = i10;
                                    int size2 = arrayList.size();
                                    for (int size3 = arrayList.size(); size3 < size2; size3++) {
                                        bo9 bo9Var4 = (bo9) arrayList.get(size3);
                                        if (bo9Var4.w == 0) {
                                            bo9Var4.w = i12;
                                            bo9Var4.x = true;
                                        }
                                    }
                                    i14++;
                                    i10 = i5;
                                    z5 = true;
                                }
                            }
                            i5 = i10;
                            i14++;
                            i10 = i5;
                            z5 = true;
                        }
                        return null;
                    }
                    int i18 = i10;
                    boolean z11 = wjcVar instanceof dkc;
                    ArrayList arrayList3 = fp9Var9.h;
                    if (z11) {
                        int i19 = rect.left;
                        int size4 = arrayList.size();
                        dkc dkcVar2 = (dkc) wjcVar;
                        SpannableStringBuilder l = fp9Var9.l(wjcVar.text, Q(i18, q(wjcVar)));
                        urc urcVar = dkcVar2.caption_text;
                        SpannableStringBuilder l2 = (urcVar == null || TextUtils.isEmpty(w(urcVar))) ? null : fp9Var9.l(dkcVar2.caption_text, Q(i18, 11));
                        if (dkcVar2.collapsed) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
                            if (l2 != null) {
                                spannableStringBuilder.append('\n');
                                i4 = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) l2);
                            } else {
                                i4 = -1;
                            }
                            int i20 = i4;
                            ?? wo9Var = new wo9(fp9Var9, new Rect(pm.M(12.0f) + rect.left, pm.M(4.0f) + rect.top, pm.M(20.0f) + rect.right, pm.M(4.0f) + rect.bottom), fp9Var9.B, dkcVar2, spannableStringBuilder);
                            dkcVar = dkcVar2;
                            wo9Var.h0 = i20;
                            wo9Var.k0(pm.M(8.0f), pm.M(8.0f));
                            ro9Var = wo9Var;
                        } else {
                            dkcVar = dkcVar2;
                            ro9Var = new ro9(fp9Var9, new Rect(pm.M(12.0f) + rect.left, pm.M(12.0f) + rect.top, pm.M(12.0f) + rect.right, pm.M(14.0f) + rect.bottom), fp9Var9.B, l, l2, Layout.Alignment.ALIGN_NORMAL);
                        }
                        ro9Var.J = 2131753949;
                        arrayList.add(ro9Var);
                        arrayList3.add(new yn9(size4, arrayList.size() - 1, i19, i, pm.M(8.0f), dkcVar.collapsed ? pm.M(8.0f) : 0));
                        return ro9Var;
                    }
                    ArrayList arrayList4 = arrayList;
                    if (wjcVar instanceof ekc) {
                        int i21 = rect.left;
                        int i22 = i + 1;
                        float f = 6.0f;
                        int size5 = arrayList4.size();
                        ekc ekcVar = (ekc) wjcVar;
                        urc urcVar2 = ekcVar.caption_text;
                        boolean z12 = (urcVar2 == null || TextUtils.isEmpty(w(urcVar2))) ? false : true;
                        int i23 = 0;
                        while (i23 < ekcVar.blocks.size()) {
                            float f2 = f;
                            ArrayList arrayList5 = arrayList4;
                            j(ekcVar.blocks.get(i23), i22, new Rect(pm.M(12.0f) + rect.left, rect.top + (i23 == 0 ? pm.M(4.0f) : 0), pm.M(12.0f) + rect.right, rect.bottom + ((!(i23 == ekcVar.blocks.size() + (-1)) || z12) ? 0 : pm.M(4.0f))), Q(i18, 9), N(i23, ekcVar.blocks));
                            i23++;
                            i18 = i18;
                            arrayList4 = arrayList5;
                            f = f2;
                        }
                        int i24 = i18;
                        float f3 = f;
                        ArrayList arrayList6 = arrayList4;
                        if (arrayList6.size() > size5) {
                            ((bo9) arrayList6.get(size5)).I = 2131753949;
                        }
                        if (z12) {
                            vo9 vo9Var3 = new vo9(this, new Rect(pm.M(12.0f) + rect.left, rect.top, pm.M(12.0f) + rect.right, pm.M(f3) + rect.bottom), i8, new SpannableStringBuilder(l(ekcVar.caption_text, Q(i24, 11))));
                            vo9Var3.h0 = 0;
                            vo9Var3.k0(pm.M(2.0f), 0);
                            arrayList6.add(vo9Var3);
                        }
                        arrayList3.add(new yn9(size5, arrayList6.size() - 1, i21, i, 0, 0));
                        return null;
                    }
                    if (wjcVar instanceof mlc) {
                        mlc mlcVar = (mlc) wjcVar;
                        SpannableStringBuilder l3 = l(wjcVar.text, Q(i18, q(wjcVar)));
                        urc urcVar3 = mlcVar.caption_text;
                        qo9 qo9Var = new qo9(this, new Rect(pm.M(30.0f) + rect.left, pm.M(16.0f) + rect.top, pm.M(30.0f) + rect.right, pm.M(16.0f) + rect.bottom), this.B, l3, (urcVar3 == null || TextUtils.isEmpty(w(urcVar3))) ? null : l(mlcVar.caption_text, Q(i18, 11)), Layout.Alignment.ALIGN_CENTER);
                        qo9Var.J = 2131753950;
                        arrayList4.add(qo9Var);
                        return qo9Var;
                    }
                    if (wjcVar instanceof hkc) {
                        do9 do9Var = new do9(this, rect, i8, (hkc) wjcVar);
                        do9Var.J = 2131754867;
                        arrayList4.add(do9Var);
                        return do9Var;
                    }
                    if (wjcVar instanceof slc) {
                        try {
                            uo9 uo9Var = new uo9(this, rect, i8, (slc) wjcVar);
                            uo9Var.J = 2131754850;
                            arrayList4.add(uo9Var);
                            return uo9Var;
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                    }
                    if (wjcVar instanceof flc) {
                        mo9 mo9Var = new mo9(this, rect, i8, (flc) wjcVar);
                        arrayList4.add(mo9Var);
                        return mo9Var;
                    }
                    if (wjcVar instanceof nkc) {
                        jo9 jo9Var = new jo9(this, rect, i8);
                        arrayList4.add(jo9Var);
                        return jo9Var;
                    }
                    if (wjcVar instanceof jlc) {
                        jlc jlcVar = (jlc) wjcVar;
                        oo9 oo9Var = new oo9(this, rect, this.B, jlcVar, arrayList4.isEmpty());
                        arrayList4.add(oo9Var);
                        k(jlcVar.caption, rect, i18);
                        return oo9Var;
                    }
                    if (wjcVar instanceof wlc) {
                        wlc wlcVar = (wlc) wjcVar;
                        ap9 ap9Var = new ap9(this, rect, this.B, wlcVar, arrayList4.isEmpty());
                        arrayList4.add(ap9Var);
                        k(wlcVar.caption, rect, i18);
                        return ap9Var;
                    }
                    if (wjcVar instanceof jkc) {
                        jkc jkcVar = (jkc) wjcVar;
                        go9 go9Var = new go9(this, rect, this.B, jkcVar, arrayList4.isEmpty());
                        arrayList4.add(go9Var);
                        k(jkcVar.caption, rect, i18);
                        return go9Var;
                    }
                    if (wjcVar instanceof olc) {
                        olc olcVar = (olc) wjcVar;
                        so9 so9Var = new so9(this, rect, this.B, olcVar, arrayList4.isEmpty());
                        arrayList4.add(so9Var);
                        k(olcVar.caption, rect, i18);
                        return so9Var;
                    }
                    if (wjcVar instanceof elc) {
                        elc elcVar = (elc) wjcVar;
                        lo9 lo9Var = new lo9(this, rect, i8, elcVar);
                        arrayList4.add(lo9Var);
                        k(elcVar.caption, rect, i18);
                        return lo9Var;
                    }
                    if (wjcVar instanceof zjc) {
                        zjc zjcVar = (zjc) wjcVar;
                        HashMap hashMap = this.m;
                        if (((z77) hashMap.get(zjcVar)) == null && (s = s(zjcVar.audio_id)) != null) {
                            thc thcVar = new thc();
                            thcVar.out = true;
                            int i25 = -Long.valueOf(zjcVar.audio_id).hashCode();
                            zjcVar.mid = i25;
                            thcVar.id = i25;
                            z77 z77Var = this.b;
                            thcVar.realId = z77Var.Q1();
                            thcVar.dialog_id = z77.E0(z77Var.k);
                            bnc bncVar = z77Var.k.peer_id;
                            thcVar.peer_id = bncVar;
                            int i26 = this.a;
                            if (bncVar == null) {
                                wnc wncVar = new wnc();
                                thcVar.peer_id = wncVar;
                                wncVar.user_id = zhf.h(i26).e();
                            }
                            wnc wncVar2 = new wnc();
                            thcVar.from_id = wncVar2;
                            wncVar2.user_id = zhf.h(i26).e();
                            thcVar.date = (int) (System.currentTimeMillis() / 1000);
                            thcVar.message = "";
                            rfc rfcVar = new rfc();
                            thcVar.media = rfcVar;
                            rfcVar.flags |= 3;
                            rfcVar.document = s;
                            thcVar.flags |= 768;
                            z77 z77Var2 = new z77(i26, thcVar, false, true);
                            this.l.add(z77Var2);
                            hashMap.put(zjcVar, z77Var2);
                        }
                        ao9 ao9Var = new ao9(this, rect, i8, zjcVar);
                        arrayList4.add(ao9Var);
                        k(zjcVar.caption, rect, i18);
                        return ao9Var;
                    }
                    if (wjcVar instanceof okc) {
                        okc okcVar = (okc) wjcVar;
                        ko9 ko9Var = new ko9(this, rect, i8, okcVar);
                        arrayList4.add(ko9Var);
                        k(okcVar.caption, rect, i18);
                        return ko9Var;
                    }
                    if (wjcVar instanceof lkc) {
                        return j(((lkc) wjcVar).cover, i, rect, i18, false);
                    }
                    if (wjcVar instanceof yjc) {
                        String str2 = ((yjc) wjcVar).name;
                        if (str2 == null) {
                            return null;
                        }
                        this.j.put(str2.toLowerCase(), Integer.valueOf(arrayList4.size()));
                        return null;
                    }
                    if (wjcVar instanceof pkc) {
                        pkc pkcVar = (pkc) wjcVar;
                        AtomicInteger atomicInteger = fq9.y0;
                        if (pkcVar.html != null && q9g.m(pkcVar.url)) {
                            if (q9g.m(pkcVar.url)) {
                                String str3 = pkcVar.url;
                                int k0 = i8 + (fq9.k0() << 1);
                                n9g n9gVar = q9g.m(str3) ? (n9g) q9g.a.get(str3) : null;
                                if (n9gVar != null && (i3 = n9gVar.e) != 0) {
                                    k0 = Math.min(k0, pm.M(Math.max(ws7.d3, i3)));
                                }
                                i8 = k0 - (fq9.k0() << 1);
                            }
                            fq9 fq9Var = new fq9(this, rect, i8, pkcVar, arrayList4.isEmpty());
                            arrayList4.add(fq9Var);
                            k(pkcVar.caption, rect, i18);
                            return fq9Var;
                        }
                    }
                    if (wjcVar instanceof vlc) {
                        int M2 = o3h.a(i18, 9) ? pm.M(6.0f) : i > 0 ? pm.M(4.0f) : 0;
                        zo9 zo9Var = new zo9(this, new Rect((rect.left + M2) - pm.M(7.0f), Math.max(pm.M(14.0f), rect.top), (rect.right + M2) - pm.M(7.0f), Math.max(pm.M(14.0f), rect.bottom)), this.B, arrayList4.size(), i);
                        this.e.add(zo9Var);
                        if (i == 0) {
                            this.f.add(zo9Var);
                        }
                        arrayList4.add(zo9Var);
                        return zo9Var;
                    }
                    if (!(wjcVar instanceof mkc)) {
                        boolean z13 = n21.a;
                        return null;
                    }
                    mkc mkcVar = (mkc) wjcVar;
                    ho9 ho9Var = new ho9(this, rect, this.B, mkcVar, l(mkcVar.title, i18 & (-17)));
                    arrayList4.add(ho9Var);
                    for (int i27 = 0; i27 < mkcVar.blocks.size(); i27++) {
                        j(mkcVar.blocks.get(i27), i + 1, rect, i18, N(i27, mkcVar.blocks));
                    }
                    arrayList4.add(new io9(this, new Rect(rect.left, 0, rect.right, 0), i8));
                    for (int size6 = arrayList4.size(); size6 < arrayList4.size(); size6++) {
                        bo9 bo9Var5 = (bo9) arrayList4.get(size6);
                        if (bo9Var5.R == null) {
                            bo9Var5.R = ho9Var;
                        }
                    }
                    return ho9Var;
                }
                dlc dlcVar = (dlc) wjcVar;
                int i28 = i + 1;
                textPaint.setTextSize(pm.M(oia.S0));
                int M3 = pm.M(16.0f);
                for (int i29 = 0; i29 < dlcVar.items.size(); i29++) {
                    M3 = Math.max(M3, dlcVar.items.get(i29).checkbox ? pm.M(26.0f) : pm.M(16.0f));
                }
                Rect rect4 = new Rect(rect);
                if (fp9Var8.H()) {
                    rect4.right += M3;
                } else {
                    rect4.left += M3;
                }
                int i30 = 0;
                while (i30 < dlcVar.items.size()) {
                    zlc zlcVar = dlcVar.items.get(i30);
                    String str4 = "•◦▪";
                    if (zlcVar instanceof cmc) {
                        cmc cmcVar = (cmc) zlcVar;
                        vo9 vo9Var4 = new vo9(fp9Var8, new Rect(rect4), i8, fp9Var8.l(cmcVar.text, i10));
                        vo9Var4.n = M3;
                        if (cmcVar.checkbox) {
                            vo9Var4.c0(cmcVar, cmcVar.checked);
                        } else {
                            vo9Var4.d0("•◦▪".charAt(i % 3) + "");
                        }
                        boolean z14 = cmcVar.checkbox;
                        boolean z15 = cmcVar.checked;
                        vo9Var4.w = i28;
                        vo9Var4.x = z2;
                        vo9Var4.y = z14;
                        vo9Var4.H = z15;
                        arrayList.add(vo9Var4);
                    } else if (zlcVar instanceof amc) {
                        amc amcVar2 = (amc) zlcVar;
                        if (!amcVar2.blocks.isEmpty()) {
                            boolean z16 = z2;
                            char c = z16 ? 1 : 0;
                            ?? r0 = z16;
                            while (r0 < amcVar2.blocks.size()) {
                                String str5 = str4;
                                int i31 = r0;
                                bo9 j3 = j(amcVar2.blocks.get(r0), i28, new Rect(rect4), i10, N(r0, amcVar2.blocks));
                                int i32 = i28;
                                if (j3 == null || c != 0) {
                                    amcVar = amcVar2;
                                } else {
                                    j3.n = M3;
                                    if (amcVar2.checkbox) {
                                        j3.c0(amcVar2, amcVar2.checked);
                                    } else {
                                        j3.d0(str5.charAt(i % 3) + "");
                                    }
                                    boolean z17 = amcVar2.checkbox;
                                    boolean z18 = amcVar2.checked;
                                    j3.w = i32;
                                    amcVar = amcVar2;
                                    j3.x = false;
                                    j3.y = z17;
                                    j3.H = z18;
                                    c = 1;
                                }
                                i28 = i32;
                                r0 = i31 + 1;
                                fp9Var8 = this;
                                amcVar2 = amcVar;
                                str4 = str5;
                                c = c;
                            }
                            i6 = i28;
                            fp9Var = fp9Var8;
                            int size7 = arrayList.size();
                            for (int size8 = arrayList.size(); size8 < size7; size8++) {
                                bo9 bo9Var6 = (bo9) arrayList.get(size8);
                                if (bo9Var6.w == 0) {
                                    bo9Var6.w = i6;
                                    bo9Var6.x = false;
                                }
                            }
                            i30++;
                            fp9Var8 = fp9Var;
                            z2 = false;
                            i28 = i6;
                        }
                    }
                    i6 = i28;
                    fp9Var = fp9Var8;
                    i30++;
                    fp9Var8 = fp9Var;
                    z2 = false;
                    i28 = i6;
                }
            }
        }
        return null;
    }

    public final void k(ylc ylcVar, Rect rect, int i) {
        if (ylcVar != null) {
            urc urcVar = ylcVar.text;
            boolean z = false;
            boolean z2 = (urcVar == null || (urcVar instanceof isc)) ? false : true;
            urc urcVar2 = ylcVar.credit;
            if (urcVar2 != null && !(urcVar2 instanceof isc)) {
                z = true;
            }
            if (z2 || z) {
                int Q = Q(i, 10);
                this.g.add(new fo9(this, new Rect(rect.left, pm.M(6.0f) + rect.top, rect.right, rect.bottom), this.B, z2 ? l(ylcVar.text, Q) : null, z ? l(ylcVar.credit, Q) : null));
            }
        }
    }

    public final SpannableStringBuilder l(urc urcVar, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 0) {
            m(urcVar, spannableStringBuilder, 0);
        } else {
            n(urcVar, spannableStringBuilder, i, new cp9(this, i, false));
        }
        if (urcVar != null && spannableStringBuilder.length() > 0) {
            spannableStringBuilder.setSpan(new zn9(urcVar, i), 0, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void m(urc urcVar, SpannableStringBuilder spannableStringBuilder, int i) {
        Object size;
        int length = spannableStringBuilder.length();
        if (!(urcVar instanceof isc)) {
            if (urcVar instanceof ssc) {
                spannableStringBuilder.append(((ssc) urcVar).text_plain);
            } else {
                if (urcVar instanceof gsc) {
                    gsc gscVar = (gsc) urcVar;
                    boolean j = eq9.j(gscVar.new_text);
                    boolean j2 = eq9.j(gscVar.old_text);
                    if (!j) {
                        urc urcVar2 = gscVar.new_text;
                        if (j2) {
                            n(urcVar2, spannableStringBuilder, i, new rte(y(TLObject.FLAG_12), 0));
                        } else {
                            n(urcVar2, spannableStringBuilder, i, new cta());
                        }
                    } else if (!j2) {
                        n(gscVar.old_text, spannableStringBuilder, i, new rte(y(TLObject.FLAG_13), 0));
                    }
                } else if (urcVar instanceof asc) {
                    int i2 = i | 16;
                    n(urcVar.text, spannableStringBuilder, i2, new cp9(this, i2, false));
                } else if (urcVar instanceof msc) {
                    int i3 = i | 32;
                    n(urcVar.text, spannableStringBuilder, i3, new cp9(this, i3, false));
                } else if (urcVar instanceof ysc) {
                    int i4 = i | 64;
                    n(urcVar.text, spannableStringBuilder, i4, new cp9(this, i4, false));
                } else if (urcVar instanceof usc) {
                    int i5 = i | 128;
                    n(urcVar.text, spannableStringBuilder, i5, new cp9(this, i5, false));
                } else if (urcVar instanceof jsc) {
                    int i6 = i | 256;
                    n(urcVar.text, spannableStringBuilder, i6, new cp9(this, i6, false));
                } else if (urcVar instanceof zsc) {
                    n(urcVar.text, spannableStringBuilder, i, new gff(((zsc) urcVar).url, y(1024)));
                } else if (urcVar instanceof hsc) {
                    n(urcVar.text, spannableStringBuilder, i, new gff("mailto:" + ((hsc) urcVar).email, y(1024)));
                } else if (urcVar instanceof dsc) {
                    for (int i7 = 0; i7 < urcVar.texts.size(); i7++) {
                        m(urcVar.texts.get(i7), spannableStringBuilder, i);
                    }
                } else if (urcVar instanceof vsc) {
                    int i8 = i | 2048;
                    n(urcVar.text, spannableStringBuilder, i8, new cp9(this, i8, false));
                } else if (urcVar instanceof wsc) {
                    int i9 = i | TLObject.FLAG_12;
                    n(urcVar.text, spannableStringBuilder, i9, new cp9(this, i9, false));
                } else if (urcVar instanceof nsc) {
                    int i10 = i | TLObject.FLAG_13;
                    n(urcVar.text, spannableStringBuilder, i10, new cp9(this, i10, false));
                } else if (urcVar instanceof rsc) {
                    rsc rscVar = (rsc) urcVar;
                    String i11 = oc8.i(rscVar.phone, false);
                    if (rscVar.phone.startsWith("+")) {
                        i11 = c50.i("+", i11);
                    }
                    n(urcVar.text, spannableStringBuilder, i, new gff(c50.i("tel:", i11), y(1024)));
                } else {
                    byte b = 6;
                    if (urcVar instanceof vrc) {
                        vrc vrcVar = (vrc) urcVar;
                        String str = vrcVar.name;
                        if (str != null) {
                            String lowerCase = str.toLowerCase();
                            if (vrcVar.text instanceof isc) {
                                HashMap hashMap = this.j;
                                if (!hashMap.containsKey(lowerCase)) {
                                    hashMap.put(lowerCase, Integer.valueOf(this.g.size()));
                                }
                            } else {
                                this.k.put(lowerCase, vrcVar);
                            }
                        }
                        urc urcVar3 = urcVar.text;
                        String str2 = vrcVar.name;
                        if (str2 != null) {
                            str2.toLowerCase();
                        }
                        n(urcVar3, spannableStringBuilder, i, new ul2(b));
                    } else if (urcVar instanceof osc) {
                        osc oscVar = (osc) urcVar;
                        if (oscVar.bitmap == null && !oscVar.tried) {
                            oscVar.tried = true;
                            g36 a = g36.a(oscVar.source, pm.M(this.M + 4), true);
                            if (a != null) {
                                oscVar.w = a.b;
                                oscVar.h = a.c;
                                oscVar.depth = a.d;
                                oscVar.bitmap = a.a;
                            }
                        }
                        if (oscVar.bitmap != null) {
                            int length2 = spannableStringBuilder.length();
                            spannableStringBuilder.append(" ");
                            int length3 = spannableStringBuilder.length();
                            spannableStringBuilder.setSpan(new lse(null, oscVar.bitmap, oscVar.w, oscVar.h, ave.u0(ave.A6, this.D), oscVar.depth), length2, length3, 33);
                            String str3 = oscVar.source;
                            if (str3 != null && !str3.isEmpty()) {
                                spannableStringBuilder.setSpan(new fte(oscVar.source), length2, length3, 33);
                            }
                        }
                    } else if (urcVar instanceof esc) {
                        esc escVar = (esc) urcVar;
                        CharSequence charSequence = TextUtils.isEmpty(escVar.alt) ? "😀" : escVar.alt;
                        int length4 = spannableStringBuilder.length();
                        spannableStringBuilder.append(charSequence);
                        int length5 = spannableStringBuilder.length();
                        boolean a2 = o3h.a(i, 13);
                        int i12 = i & 15;
                        if (i12 < 1 || i12 > 6) {
                            size = new pn(escVar.document_id, a2 ? 1.0f : 1.2f, (Paint.FontMetricsInt) null).setSize(pm.M(this.M + 4 + (a2 ? -2 : 4)));
                        } else {
                            TextPaint textPaint = new TextPaint(this.w);
                            new cp9(this, i, true).a(textPaint);
                            size = new pn(escVar.document_id, 0.85f, textPaint.getFontMetricsInt());
                        }
                        spannableStringBuilder.setSpan(size, length4, length5, 33);
                    } else if (urcVar instanceof tsc) {
                        n(urcVar.text, spannableStringBuilder, i, new rte(y(256), 0));
                    } else if (urcVar instanceof psc) {
                        vec vecVar = new vec();
                        qte qteVar = new qte();
                        qteVar.d = vecVar;
                        n(urcVar.text, spannableStringBuilder, i, new eff(w(urcVar), qteVar));
                    } else if (urcVar instanceof ksc) {
                        tec tecVar = new tec();
                        qte qteVar2 = new qte();
                        qteVar2.d = tecVar;
                        n(urcVar.text, spannableStringBuilder, i, new eff(w(urcVar), qteVar2));
                    } else if (urcVar instanceof bsc) {
                        n(urcVar.text, spannableStringBuilder, i, new bff(w(urcVar), D() ? 1 : 0, null));
                    } else if (urcVar instanceof csc) {
                        lec lecVar = new lec();
                        qte qteVar3 = new qte();
                        qteVar3.d = lecVar;
                        n(urcVar.text, spannableStringBuilder, i, new eff(w(urcVar), qteVar3));
                    } else if (urcVar instanceof yrc) {
                        n(urcVar.text, spannableStringBuilder, i, new gff(w(urcVar), y(1024)));
                    } else if (urcVar instanceof wrc) {
                        n(urcVar.text, spannableStringBuilder, i, new gff("mailto:".concat(w(urcVar)), y(1024)));
                    } else if (urcVar instanceof xrc) {
                        String w = w(urcVar);
                        String i13 = oc8.i(w, false);
                        if (w.startsWith("+")) {
                            i13 = c50.i("+", i13);
                        }
                        n(urcVar.text, spannableStringBuilder, i, new gff(c50.i("tel:", i13), y(1024)));
                    } else if (urcVar instanceof xsc) {
                        n(urcVar.text, spannableStringBuilder, i, new eff("tonaddress:".concat(w(urcVar)), (qte) null));
                    } else if (urcVar instanceof zrc) {
                        n(urcVar.text, spannableStringBuilder, i, new eff("card:".concat(w(urcVar)), (qte) null));
                    } else if (urcVar instanceof qsc) {
                        n(urcVar.text, spannableStringBuilder, i, new hff(String.valueOf(((qsc) urcVar).user_id), D() ? 1 : 0, null));
                    } else if (urcVar instanceof fsc) {
                        fsc fscVar = (fsc) urcVar;
                        sec secVar = new sec();
                        secVar.relative = fscVar.relative;
                        secVar.short_time = fscVar.short_time;
                        secVar.long_time = fscVar.long_time;
                        secVar.short_date = fscVar.short_date;
                        secVar.long_date = fscVar.long_date;
                        secVar.day_of_week = fscVar.day_of_week;
                        secVar.date = fscVar.date;
                        int i14 = i | 512;
                        urc urcVar4 = urcVar.text;
                        cp9 cp9Var = new cp9(this, i14, false);
                        tq4 tq4Var = new tq4(w(urcVar), null, secVar);
                        int length6 = spannableStringBuilder.length();
                        m(urcVar4, spannableStringBuilder, i14);
                        if (spannableStringBuilder.length() > length6) {
                            T(cp9Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                            T(tq4Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                        }
                    } else if (urcVar instanceof TL_iv.textButton) {
                        int length7 = spannableStringBuilder.length();
                        spannableStringBuilder.append("*");
                        eo9 eo9Var = new eo9(this, this.B, (TL_iv.textButton) urcVar, null);
                        eo9Var.d = 1.2f;
                        spannableStringBuilder.setSpan(eo9Var, length7, spannableStringBuilder.length(), 33);
                    }
                }
            }
        }
        IdentityHashMap identityHashMap = this.Y;
        if (identityHashMap == null || urcVar == null) {
            return;
        }
        identityHashMap.put(urcVar, new int[]{length, spannableStringBuilder.length()});
    }

    public final void n(urc urcVar, SpannableStringBuilder spannableStringBuilder, int i, CharacterStyle characterStyle) {
        int length = spannableStringBuilder.length();
        m(urcVar, spannableStringBuilder, i);
        if (spannableStringBuilder.length() > length) {
            T(characterStyle, spannableStringBuilder, length, spannableStringBuilder.length());
        }
    }

    public final SpannableStringBuilder o(urc urcVar, int i, IdentityHashMap identityHashMap) {
        IdentityHashMap identityHashMap2 = this.Y;
        this.Y = identityHashMap;
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            m(urcVar, spannableStringBuilder, i);
            return spannableStringBuilder;
        } finally {
            this.Y = identityHashMap2;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = this.g;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            ((bo9) arrayList.get(i)).q(arrayList2);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((em7) arrayList2.get(i2)).getClass();
        }
        return arrayList2;
    }

    public final int r(int i, nc2 nc2Var) {
        ArrayList arrayList = this.g;
        if (i >= 0 && i < arrayList.size() && nc2Var != null && (this.s || this.u)) {
            float max = Math.max(0.0f, Math.min(1.0f, nc2Var.N1));
            bo9 bo9Var = (bo9) arrayList.get(i);
            return Math.round(pm.V1(bo9Var.U, bo9Var.S, max));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            bo9 bo9Var2 = (bo9) arrayList.get(i3);
            boolean T = bo9Var2.T();
            if (i3 == i) {
                return i2;
            }
            if (T) {
                i2 = ((nc2Var == null || !(this.s || this.u)) ? bo9Var2.J() : pm.Y1(Math.max(0.0f, Math.min(1.0f, nc2Var.N1)), bo9Var2.V, bo9Var2.T)) + i2;
            }
        }
        return this.A;
    }

    public final TLRPC.Document s(long j) {
        trc trcVar = this.c;
        if (trcVar == null) {
            return null;
        }
        ArrayList<TLRPC.Document> arrayList = trcVar.documents;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.Document document = arrayList.get(i);
            i++;
            TLRPC.Document document2 = document;
            if (document2.id == j) {
                return document2;
            }
        }
        return null;
    }

    public final int t() {
        if (!this.d || this.A <= pm.M(900.0f)) {
            return this.A + (this.d ? pm.M(50.0f) : 0);
        }
        return pm.M(950.0f);
    }

    public final TLRPC.Photo u(long j) {
        trc trcVar = this.c;
        if (trcVar == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = trcVar.photos;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.Photo photo = arrayList.get(i);
            i++;
            TLRPC.Photo photo2 = photo;
            if (photo2.id == j) {
                return photo2;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String v(int i, int i2) {
        int min;
        int max;
        int i3;
        bo9 bo9Var;
        int i4;
        String str;
        fp9 fp9Var = this;
        ArrayList arrayList = fp9Var.n;
        if (arrayList.isEmpty() || (max = Math.max(i, i2)) <= (min = Math.min(i, i2))) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        int i6 = -1;
        while (i5 < arrayList.size()) {
            Layout a = ((kte) arrayList.get(i5)).a();
            if (a != null && a.getText() != null) {
                CharSequence text = a.getText();
                ArrayList arrayList4 = fp9Var.o;
                int intValue = i5 < arrayList4.size() ? ((Integer) arrayList4.get(i5)).intValue() : 0;
                int length = text.length() + intValue;
                int max2 = Math.max(min, intValue);
                int min2 = Math.min(max, length);
                if (min2 > max2) {
                    ArrayList arrayList5 = fp9Var.p;
                    int intValue2 = i5 < arrayList5.size() ? ((Integer) arrayList5.get(i5)).intValue() : -1;
                    if (intValue2 >= 0) {
                        ArrayList arrayList6 = fp9Var.g;
                        if (intValue2 < arrayList6.size()) {
                            bo9Var = (bo9) arrayList6.get(intValue2);
                            String str2 = "";
                            if (bo9Var instanceof uo9) {
                                ArrayList O = fp9Var.O(intValue2);
                                if (arrayList2.size() != O.size()) {
                                    i3 = min;
                                } else {
                                    int i7 = 0;
                                    while (i7 < arrayList2.size()) {
                                        i3 = min;
                                        if (arrayList2.get(i7) == O.get(i7)) {
                                            i7++;
                                            min = i3;
                                        }
                                    }
                                    i3 = min;
                                    int i8 = max2 - intValue;
                                    int i9 = min2 - intValue;
                                    int i10 = !(bo9Var instanceof vo9) ? ((vo9) bo9Var).h0 : -1;
                                    boolean z = !(bo9Var instanceof xo9) && ((xo9) bo9Var).d0 == arrayList.get(i5);
                                    i4 = bo9Var == null ? bo9Var.w : 0;
                                    if (i4 > 0 || i10 >= 0) {
                                        d(sb, arrayList3);
                                        if (!(bo9Var instanceof po9)) {
                                            SpannableStringBuilder Z = Z(text.subSequence(i8, i9));
                                            String str3 = ((po9) bo9Var).v0;
                                            StringBuilder sb2 = new StringBuilder();
                                            vm9.g(sb2, Z);
                                            String sb3 = sb2.toString();
                                            if (!sb3.isEmpty()) {
                                                StringBuilder sb4 = new StringBuilder();
                                                if (TextUtils.isEmpty(str3)) {
                                                    sb4.append("<pre>");
                                                } else {
                                                    sb4.append("<pre language=\"");
                                                    sb4.append(vm9.s(str3));
                                                    sb4.append("\">");
                                                }
                                                str2 = c50.k(sb4, sb3, "</pre>");
                                            }
                                            sb.append(str2);
                                        } else if (z) {
                                            a(sb, text, i8, i9, true);
                                        } else if (i10 < 0) {
                                            a(sb, text, i8, i9, false);
                                        } else {
                                            a(sb, text, i8, Math.min(i9, i10 > 0 ? i10 - 1 : 0), false);
                                            a(sb, text, Math.max(i8, i10), i9, true);
                                        }
                                    } else {
                                        boolean z2 = bo9Var.x;
                                        while (true) {
                                            str = "</ul>";
                                            if (arrayList3.size() <= i4) {
                                                break;
                                            }
                                            if (((Boolean) of4.o(1, arrayList3)).booleanValue()) {
                                                str = "</ol>";
                                            }
                                            sb.append(str);
                                        }
                                        while (arrayList3.size() < i4) {
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        if (!arrayList3.isEmpty() && ((Boolean) c50.g(1, arrayList3)).booleanValue() != z2) {
                                            sb.append(((Boolean) of4.o(1, arrayList3)).booleanValue() ? "</ol>" : "</ul>");
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        sb.append("<li");
                                        if (bo9Var.y) {
                                            sb.append(" data-checkbox=\"1\"");
                                            if (bo9Var.H) {
                                                sb.append(" data-checked=\"1\"");
                                            }
                                        }
                                        sb.append('>');
                                        SpannableStringBuilder Z2 = Z(text.subSequence(i8, i9));
                                        StringBuilder sb5 = new StringBuilder();
                                        vm9.g(sb5, Z2);
                                        sb.append(sb5.toString());
                                        sb.append("</li>");
                                    }
                                }
                                d(sb, arrayList3);
                                Y(sb, arrayList2, O);
                                int i82 = max2 - intValue;
                                int i92 = min2 - intValue;
                                if (!(bo9Var instanceof vo9)) {
                                }
                                if (bo9Var instanceof xo9) {
                                }
                                if (bo9Var == null) {
                                }
                                if (i4 > 0) {
                                }
                                d(sb, arrayList3);
                                if (!(bo9Var instanceof po9)) {
                                }
                            } else if (intValue2 != i6) {
                                d(sb, arrayList3);
                                Y(sb, arrayList2, fp9Var.O(intValue2));
                                slc slcVar = ((uo9) bo9Var).c0;
                                if (slcVar != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    vm9.H(sb6, slcVar);
                                    str2 = sb6.toString();
                                }
                                sb.append(str2);
                                i3 = min;
                                i6 = intValue2;
                            }
                            i5++;
                            fp9Var = this;
                            min = i3;
                        }
                    }
                    bo9Var = null;
                    String str22 = "";
                    if (bo9Var instanceof uo9) {
                    }
                    i5++;
                    fp9Var = this;
                    min = i3;
                }
            }
            i3 = min;
            i5++;
            fp9Var = this;
            min = i3;
        }
        d(sb, arrayList3);
        while (!arrayList2.isEmpty()) {
            sb.append("</blockquote>");
            arrayList2.remove(arrayList2.size() - 1);
        }
        if (sb.length() == 0) {
            return null;
        }
        return sb.toString();
    }

    public fp9(z77 z77Var, int i, fp9 fp9Var) {
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.j = new HashMap();
        this.k = new HashMap();
        this.l = new ArrayList();
        this.m = new HashMap();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = "";
        this.t = 1.0f;
        this.w = new TextPaint(1);
        this.x = new TextPaint(1);
        this.y = new pf9(null);
        this.z = new oh2((byte) 20);
        this.K = new RectF();
        this.b = z77Var;
        this.B = i;
        this.a = z77Var.K1;
        I(fp9Var);
    }
}
