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
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class al9 {
    public int A;
    public final int B;
    public int C;
    public ave D;
    public nb2 E;
    public gb2 F;
    public u51 G;
    public Paint H;
    public tre I;
    public ec6 J;
    public final RectF K;
    public boolean L;
    public int M;
    public float N;
    public boolean O;
    public al9 P;
    public View Q;
    public vna R;
    public int S;
    public int T;
    public un U;
    public float V;
    public wj9 W;
    public int X;
    public IdentityHashMap Y;
    public final int a;
    public final n57 b;
    public prc c;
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
    public rj7 r;
    public boolean s;
    public float t;
    public boolean u;
    public boolean v;
    public final TextPaint w;
    public final TextPaint x;
    public final wb9 y;
    public final qg2 z;

    public al9(int i, int i2, ave aveVar) {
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
        this.y = new wb9(null);
        this.z = new qg2((byte) 21);
        this.K = new RectF();
        this.b = null;
        this.a = i;
        this.B = i2;
        this.D = aveVar;
        this.M = yda.S0;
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

    public static String M(yjc yjcVar, xkc xkcVar, int i) {
        if (!TextUtils.isEmpty(xkcVar.num)) {
            boolean endsWith = xkcVar.num.endsWith(".");
            String str = xkcVar.num;
            return endsWith ? str : vd4.r(str, ".");
        }
        if (TLObject.hasFlag(xkcVar.flags, 8)) {
            return dja.k(new StringBuilder(), xkcVar.value, ".");
        }
        if (!TLObject.hasFlag(yjcVar.flags, 1)) {
            return (i + 1) + ".";
        }
        StringBuilder sb = new StringBuilder();
        int i2 = yjcVar.start;
        if (yjcVar.reversed) {
            i = -i;
        }
        sb.append(i2 + i);
        sb.append(".");
        return sb.toString();
    }

    public static boolean N(int i, ArrayList arrayList) {
        return i > 0 && (arrayList.get(i - 1) instanceof akc);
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
            arrayList.add((tj9) arrayList2.get(arrayList.size()));
        }
    }

    public static SpannableStringBuilder Z(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (xk9 xk9Var : (xk9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xk9.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(xk9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(xk9Var);
            if (spanEnd > spanStart) {
                int i = xk9Var.b;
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
                    ute uteVar = new ute();
                    uteVar.a = i2;
                    spannableStringBuilder.setSpan(new vte(uteVar, 0), spanStart, spanEnd, 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static void a(StringBuilder sb, CharSequence charSequence, int i, int i2, boolean z) {
        if (i2 > i) {
            SpannableStringBuilder Z = Z(charSequence.subSequence(i, i2));
            StringBuilder sb2 = new StringBuilder();
            j8i.g(sb2, Z);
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
            sb.append(((Boolean) vd4.o(1, arrayList)).booleanValue() ? "</ol>" : "</ul>");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0530, code lost:
    
        if (r12[r5] > r12[r14]) goto L153;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static f57[] e(float[] fArr) {
        f57 f57Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        int length = fArr.length;
        f57[] f57VarArr = new f57[length];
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
                f57 f57Var2 = new f57();
                f57VarArr[i7] = f57Var2;
                f57Var2.g = f4;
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
                f57VarArr[0].a(Math.round(Math.min(1000.0f / r0.g, 407.0f)) / 814.0f, 0, 0, 0, 0, 1000, 15);
                return f57VarArr;
            }
            int i8 = 2;
            int i9 = 1;
            int i10 = 3;
            if (!z && (length == 2 || length == 3 || length == 4)) {
                if (length == 2) {
                    f57 f57Var3 = f57VarArr[0];
                    f57 f57Var4 = f57VarArr[1];
                    String sb2 = sb.toString();
                    if (sb2.equals("ww") && f5 > 1.7199017f) {
                        if (f57Var3.g - f57Var4.g < 0.2f) {
                            float round = Math.round(Math.min(1000.0f / r7, Math.min(1000.0f / r11, 407.0f))) / 814.0f;
                            f57Var3.a(round, 0, 0, 0, 0, 1000, 7);
                            f57Var4.a(round, 0, 0, 1, 1, 1000, 11);
                            return f57VarArr;
                        }
                    }
                    if (sb2.equals("ww") || sb2.equals("qq")) {
                        float round2 = Math.round(Math.min(500.0f / f57Var3.g, Math.min(500.0f / f57Var4.g, 814.0f))) / 814.0f;
                        f57Var3.a(round2, 0, 0, 0, 0, 500, 13);
                        f57Var4.a(round2, 1, 1, 0, 0, 500, 14);
                        return f57VarArr;
                    }
                    float f7 = f57Var3.g;
                    int max = (int) Math.max(400.0f, Math.round((1000.0f / f7) / ((1.0f / f57Var4.g) + (1.0f / f7))));
                    int i11 = 1000 - max;
                    if (i11 < min) {
                        max -= min - i11;
                    } else {
                        min = i11;
                    }
                    float min2 = Math.min(814.0f, Math.round(Math.min(min / f57Var3.g, max / f57Var4.g))) / 814.0f;
                    f57Var3.a(min2, 0, 0, 0, 0, min, 13);
                    f57Var4.a(min2, 1, 1, 0, 0, max, 14);
                    return f57VarArr;
                }
                if (length == 3) {
                    f57 f57Var5 = f57VarArr[0];
                    f57 f57Var6 = f57VarArr[1];
                    f57 f57Var7 = f57VarArr[2];
                    if (sb.charAt(0) != 'n') {
                        float round3 = Math.round(Math.min(1000.0f / f57Var5.g, 537.24005f)) / 814.0f;
                        f57Var5.a(round3, 0, 1, 0, 0, 1000, 7);
                        float min3 = Math.min(814.0f - round3, Math.round(Math.min(500.0f / f57Var6.g, 500.0f / f57Var7.g))) / 814.0f;
                        float f8 = min3 < M4 ? M4 : min3;
                        f57Var6.a(f8, 0, 0, 1, 1, 500, 9);
                        f57Var7.a(f8, 1, 1, 1, 1, 500, 10);
                        return f57VarArr;
                    }
                    float f9 = f57Var6.g;
                    float min4 = Math.min(407.0f, Math.round((f9 * 1000.0f) / (f57Var7.g + f9)));
                    int max2 = (int) Math.max(min, Math.min(500.0f, Math.round(Math.min(f57Var7.g * min4, f57Var6.g * r4))));
                    f57Var5.a(1.0f, 0, 0, 0, 1, Math.round(Math.min((f57Var5.g * 814.0f) + M3, 1000 - max2)), 13);
                    f57Var6.a((814.0f - min4) / 814.0f, 1, 1, 0, 0, max2, 6);
                    f57Var7.a(min4 / 814.0f, 1, 1, 1, 1, max2, 10);
                    return f57VarArr;
                }
                f57 f57Var8 = f57VarArr[0];
                f57 f57Var9 = f57VarArr[1];
                f57 f57Var10 = f57VarArr[2];
                f57 f57Var11 = f57VarArr[3];
                if (sb.charAt(0) != 'w') {
                    int max3 = Math.max(min, Math.round(814.0f / ((1.0f / f57Var11.g) + ((1.0f / f57Var10.g) + (1.0f / f57Var9.g)))));
                    float f10 = M;
                    float f11 = max3;
                    float min5 = Math.min(0.33f, Math.max(f10, f11 / f57Var9.g) / 814.0f);
                    float min6 = Math.min(0.33f, Math.max(f10, f11 / f57Var10.g) / 814.0f);
                    float f12 = (1.0f - min5) - min6;
                    f57Var8.a(min5 + min6 + f12, 0, 0, 0, 2, Math.round(Math.min((f57Var8.g * 814.0f) + M3, 1000 - max3)), 13);
                    f57Var9.a(min5, 1, 1, 0, 0, max3, 6);
                    f57Var10.a(min6, 1, 1, 1, 1, max3, 2);
                    f57Var11.a(f12, 1, 1, 2, 2, max3, 10);
                    return f57VarArr;
                }
                float round4 = Math.round(Math.min(1000.0f / f57Var8.g, 537.24005f)) / 814.0f;
                f57Var8.a(round4, 0, 2, 0, 0, 1000, 7);
                float round5 = Math.round(1000.0f / ((f57Var9.g + f57Var10.g) + f57Var11.g));
                float f13 = min;
                int max4 = (int) Math.max(f13, Math.min(400.0f, f57Var9.g * round5));
                int max5 = (int) Math.max(Math.max(f13, 330.0f), f57Var11.g * round5);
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
                f57Var9.a(f14, 0, 0, 1, 1, i14, 9);
                f57Var10.a(f14, 1, 1, 1, 1, i12, 8);
                f57Var11.a(f14, 2, 2, 1, 1, max5, 10);
                return f57VarArr;
            }
            float[] fArr2 = new float[length];
            for (int i15 = 0; i15 < length; i15++) {
                float f15 = f57VarArr[i15].g;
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
                    f57VarArr[i40].a(0.4f, 0, 0, i41, i40, 1000, 3);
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
                    f57 f57Var12 = null;
                    int i45 = i42;
                    int i46 = i32;
                    int i47 = 1000;
                    while (i46 < i44) {
                        int i48 = (int) (fArr2[i45] * f21);
                        int i49 = i47 - i48;
                        f57 f57Var13 = f57VarArr[i45];
                        int i50 = i43 == 0 ? 4 : i32;
                        if (i43 == iArr2.length - 1) {
                            i50 |= 8;
                        }
                        if (i46 == 0) {
                            i50 |= 1;
                        }
                        if (i46 == i44 - 1) {
                            i50 |= 2;
                            f57Var = f57Var13;
                        } else {
                            f57Var = f57Var12;
                        }
                        f57Var13.a(Math.max(M4, f21 / f16), i46, i46, i43, i43, i48, i50);
                        i45++;
                        i46++;
                        i47 = i49;
                        f57Var12 = f57Var;
                    }
                    if (f57Var12 != null) {
                        f57Var12.e += i47;
                        f57Var12.i += i47;
                    }
                    i43++;
                    i42 = i45;
                }
            }
        }
        return f57VarArr;
    }

    public static int q(oic oicVar) {
        if (oicVar instanceof ojc) {
            return 1;
        }
        if (oicVar instanceof pjc) {
            return 2;
        }
        if (oicVar instanceof qjc) {
            return 3;
        }
        if (oicVar instanceof rjc) {
            return 4;
        }
        if (oicVar instanceof sjc) {
            return 5;
        }
        if (oicVar instanceof tjc) {
            return 6;
        }
        if ((oicVar instanceof vic) || (oicVar instanceof wic)) {
            return 9;
        }
        if (oicVar instanceof ekc) {
            return 12;
        }
        return oicVar instanceof ljc ? 7 : 0;
    }

    public static String w(qrc qrcVar) {
        StringBuilder sb = new StringBuilder();
        x(qrcVar, sb);
        return sb.toString();
    }

    public static void x(qrc qrcVar, StringBuilder sb) {
        if (qrcVar instanceof psc) {
            sb.append(((psc) qrcVar).text_plain);
            return;
        }
        if (qrcVar instanceof dsc) {
            dsc dscVar = (dsc) qrcVar;
            if (!gqg.j(dscVar.new_text)) {
                x(dscVar.new_text, sb);
                return;
            } else {
                if (gqg.j(dscVar.old_text)) {
                    return;
                }
                x(dscVar.old_text, sb);
                return;
            }
        }
        if (qrcVar instanceof asc) {
            for (int i = 0; i < qrcVar.texts.size(); i++) {
                x(qrcVar.texts.get(i), sb);
            }
            return;
        }
        qrc qrcVar2 = qrcVar.text;
        if (qrcVar2 != null) {
            x(qrcVar2, sb);
        }
    }

    public static ute y(int i) {
        ute uteVar = new ute();
        uteVar.a = i;
        return uteVar;
    }

    public static boolean z(amc amcVar) {
        return (amcVar instanceof dmc) || ((amcVar instanceof cmc) && (amcVar.flags & 1) != 0);
    }

    public final boolean A() {
        nb2 nb2Var = this.E;
        return nb2Var != null && nb2Var.Gb > 0;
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
                ote oteVar = (ote) arrayList.get(i);
                if ((oteVar instanceof zk9) && (lnVar = ((zk9) oteVar).I) != null && !lnVar.a.isEmpty()) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final boolean C() {
        n57 n57Var = this.b;
        if (n57Var == null) {
            return false;
        }
        n57Var.getClass();
        return yda.B0 && !n57Var.c4();
    }

    public final boolean D() {
        n57 n57Var = this.b;
        return n57Var != null && n57Var.c4();
    }

    public final boolean E() {
        rj7 rj7Var = this.r;
        return rj7Var == null || !rj7Var.h;
    }

    public final boolean F() {
        nb2 nb2Var = this.E;
        return nb2Var != null && nb2Var.Y2();
    }

    public final boolean G() {
        ote[] M;
        wj9 wj9Var = this.W;
        if (wj9Var != null && (M = wj9Var.M()) != null) {
            for (ote oteVar : M) {
                if (oteVar instanceof zk9) {
                    zk9 zk9Var = (zk9) oteVar;
                    if (zk9Var.Q != null || zk9Var.U != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean H() {
        prc prcVar = this.c;
        return prcVar != null && prcVar.rtl;
    }

    public final void I(al9 al9Var) {
        String str;
        String str2;
        mjc mjcVar;
        boolean z;
        int i = 0;
        this.A = 0;
        this.C = 0;
        View view = this.Q;
        ArrayList arrayList = this.g;
        if (view != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                wj9 wj9Var = (wj9) arrayList.get(i2);
                View view2 = wj9Var.b0;
                if (view2 != null && view2 == view) {
                    wj9Var.W();
                    CheckBoxBase checkBoxBase = wj9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    wj9Var.b0 = null;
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
        this.M = yda.S0;
        this.N = pm.p;
        this.w.setTextSize(pm.M(yda.S0));
        this.x.setTextSize(pm.M(yda.S0));
        this.d = false;
        this.c = null;
        n57 n57Var = this.b;
        if (n57Var == null || n57Var.k == null || n57Var.H0() == null) {
            return;
        }
        prc H0 = n57Var.H0();
        this.c = H0;
        this.d = H0.part;
        this.P = al9Var;
        ArrayList arrayList2 = new ArrayList(this.c.blocks.size());
        ArrayList arrayList3 = new ArrayList(this.c.blocks.size());
        for (int i3 = 0; i3 < this.c.blocks.size(); i3++) {
            oic oicVar = this.c.blocks.get(i3);
            if (oicVar instanceof mjc) {
                mjc mjcVar2 = (mjc) oicVar;
                ArrayList b = voe.b(mjcVar2.blocks);
                if (b != null) {
                    for (int i4 = 0; i4 < b.size(); i4++) {
                        arrayList2.add((oic) b.get(i4));
                        arrayList3.add(mjcVar2);
                    }
                }
            } else {
                arrayList2.add(oicVar);
                arrayList3.add(null);
            }
        }
        HashMap hashMap = new HashMap();
        int i5 = 0;
        mjc mjcVar3 = null;
        String str3 = null;
        String str4 = "after:";
        while (i5 < arrayList2.size()) {
            oic oicVar2 = (oic) arrayList2.get(i5);
            mjc mjcVar4 = (mjc) arrayList3.get(i5);
            if (mjcVar4 != mjcVar3 || i5 == 0) {
                if (mjcVar4 == null || mjcVar4.id == null) {
                    str = str4;
                } else {
                    String str5 = "group:" + mjcVar4.id;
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
                mjcVar = mjcVar4;
            } else {
                mjcVar = mjcVar3;
                str2 = str4;
            }
            int size = arrayList.size();
            String str6 = str3;
            wj9 j = j(oicVar2, 0, new Rect(), 0, N(i5, arrayList2));
            for (int i6 = size; i6 < arrayList.size(); i6++) {
                ((wj9) arrayList.get(i6)).P = str6;
                ((wj9) arrayList.get(i6)).Q = mjcVar4 != null && mjcVar4.no_animate;
            }
            if ((j instanceof qk9) && (((z = oicVar2 instanceof akc)) || l.H(oicVar2))) {
                qk9 qk9Var = (qk9) j;
                qk9Var.k0((i5 == 0 && z) ? 0 : qk9Var.f0, i5 == arrayList2.size() + (-1) ? 0 : qk9Var.g0);
            }
            i5++;
            str3 = str6;
            mjcVar3 = mjcVar;
            str4 = str2;
            i = 0;
        }
        int i7 = 0;
        while (i7 < arrayList.size()) {
            wj9 wj9Var2 = (wj9) arrayList.get(i7);
            if ((wj9Var2 instanceof qk9) && wj9Var2.w > 0) {
                int i8 = i7 + 1;
                ((qk9) wj9Var2).k0(pm.M(i7 > 0 && ((wj9) arrayList.get(i7 + (-1))).w > 0 ? 3.0f : 6.0f), pm.M(i8 < arrayList.size() && ((wj9) arrayList.get(i8)).w > 0 ? 3.0f : 6.0f));
            }
            i7++;
        }
        this.P = null;
        if (this.r != null) {
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                ((wj9) arrayList.get(i9)).O = this.r;
            }
            this.r.k(p());
        }
        if (view != null) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                ((wj9) arrayList.get(i10)).n(view);
            }
        }
        P();
        W();
    }

    public final boolean K(prc prcVar, int i) {
        return (this.c == prcVar && this.M == yda.S0 && Math.abs(this.N - pm.p) <= 0.1f && i == this.B) ? false : true;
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
        if (X && (arrayList.get(0) instanceof yl9)) {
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
                                u51 u51Var = this.G;
                                if (u51Var != null) {
                                    u51Var.c(true);
                                    return true;
                                }
                                return true;
                            }
                        } else if (this.L) {
                            if (actionMasked == 2) {
                                if (!rectF.contains(x, y)) {
                                    u51 u51Var2 = this.G;
                                    if (u51Var2 != null) {
                                        u51Var2.c(false);
                                    }
                                    this.L = false;
                                    return true;
                                }
                            } else if (actionMasked == 1 || actionMasked == 3) {
                                u51 u51Var3 = this.G;
                                if (u51Var3 != null) {
                                    u51Var3.c(false);
                                }
                                boolean z = actionMasked == 1 && rectF.contains(x, y);
                                this.L = false;
                                if (z && this.F != null && this.E != null) {
                                    View view = this.Q;
                                    if (view != null) {
                                        view.performHapticFeedback(3, 2);
                                    }
                                    this.F.P(this.E);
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
                            wj9 wj9Var = (wj9) arrayList.get(i2);
                            if (wj9Var.S()) {
                                int J = wj9Var.J();
                                float f2 = i3;
                                if (y2 < f2 || y2 >= i3 + J) {
                                    i3 += J;
                                } else {
                                    motionEvent.offsetLocation(0.0f, -i3);
                                    boolean g0 = wj9Var.g0(motionEvent);
                                    motionEvent.offsetLocation(0.0f, f2);
                                    if (g0) {
                                        this.W = wj9Var;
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
                tj9 tj9Var = (tj9) obj;
                if (i >= tj9Var.a && i <= tj9Var.b) {
                    arrayList.add(tj9Var);
                }
            }
            Collections.sort(arrayList, new pe7((byte) 26));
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
            this.C = Math.max(this.C, ((wj9) arrayList.get(i)).L());
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wj9 wj9Var = (wj9) arrayList.get(i2);
            if (wj9Var instanceof pk9) {
                pk9 pk9Var = (pk9) wj9Var;
                int i3 = this.C;
                int i4 = pk9Var.k0;
                int i5 = pk9Var.j0;
                Rect rect = pk9Var.b;
                int max = Math.max(i4, Math.min(i5, Math.max(0, (i3 - rect.left) - rect.right)));
                pk9Var.l0 = max;
                kqe kqeVar = pk9Var.d0;
                kqeVar.setRenderWidth(max);
                pk9Var.m0 = kqeVar.getRenderHeight();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            wj9 wj9Var2 = (wj9) arrayList.get(i7);
            boolean S = wj9Var2.S();
            wj9Var2.S = i6;
            wj9Var2.T = 0;
            wj9Var2.W = S;
            Rect rect2 = wj9Var2.b;
            wj9Var2.a0(rect2.left, rect2.top + i6, i7);
            if (S) {
                ote[] M = wj9Var2.M();
                if (M != null) {
                    for (ote oteVar : M) {
                        if (oteVar != null && oteVar.a() != null) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            arrayList3.add(Integer.valueOf(sb.length()));
                            arrayList4.add(Integer.valueOf(i7));
                            arrayList2.add(oteVar);
                            CharSequence text = oteVar.a().getText();
                            if (text != null) {
                                sb.append(text);
                            }
                        }
                    }
                }
                int J = wj9Var2.J();
                wj9Var2.T = J;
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
            wj9 wj9Var = (wj9) arrayList.get(i3);
            if (wj9Var instanceof ck9) {
                ck9 ck9Var = (ck9) wj9Var;
                zk9 zk9Var = ck9Var.d0;
                zk9Var.c = (pm.M(53.0f) + (ck9Var.Y - ck9Var.a.S)) - zk9Var.f;
            }
            i3++;
        }
    }

    public final void S(nb2 nb2Var, gb2 gb2Var) {
        this.E = nb2Var;
        this.F = gb2Var;
    }

    public final void T(CharacterStyle characterStyle, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (!(characterStyle instanceof xk9)) {
            spannableStringBuilder.setSpan(characterStyle, i, i2, 33);
            return;
        }
        int i3 = ((xk9) characterStyle).b;
        xk9[] xk9VarArr = (xk9[]) spannableStringBuilder.getSpans(i, i2, xk9.class);
        if (xk9VarArr == null || xk9VarArr.length <= 0) {
            U(spannableStringBuilder, i, i2, i3);
            return;
        }
        Arrays.sort(xk9VarArr, Comparator$-CC.comparingInt(new do1(spannableStringBuilder, (byte) 2)));
        for (int i4 = 0; i4 < xk9VarArr.length; i4++) {
            int spanStart = spannableStringBuilder.getSpanStart(xk9VarArr[i4]);
            int spanEnd = spannableStringBuilder.getSpanEnd(xk9VarArr[i4]);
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
            spannableStringBuilder.setSpan(new xk9(this, i3, ((URLSpan[]) spannableStringBuilder.getSpans(i, nextSpanTransition, URLSpan.class)).length > 0), i, nextSpanTransition, 33);
            i = nextSpanTransition;
        }
    }

    public final void V(rj7 rj7Var) {
        this.r = rj7Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            ((wj9) arrayList.get(i)).O = rj7Var;
            arrayList.get(i);
            ((wj9) arrayList.get(i)).getClass();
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
            ((wj9) arrayList.get(i)).e0();
            i++;
        }
    }

    public final boolean X() {
        ArrayList arrayList = this.g;
        if (arrayList.isEmpty()) {
            return false;
        }
        wj9 wj9Var = (wj9) arrayList.get(0);
        return (wj9Var instanceof jk9) || (wj9Var instanceof vk9) || (wj9Var instanceof bk9) || (wj9Var instanceof nk9) || (wj9Var instanceof yl9);
    }

    public final void a0(int i) {
        zk9 zk9Var;
        View view;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 >= arrayList.size()) {
                return;
            }
            ote oteVar = (ote) arrayList.get(i2);
            if ((oteVar instanceof zk9) && (view = (zk9Var = (zk9) oteVar).W) != null) {
                pn.release(view, zk9Var.I);
                zk9Var.I = null;
                zk9Var.I = pn.update(i, zk9Var.W, zk9Var.a.v && !zk9Var.w, (ln) null, zk9Var.b);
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
            ((wj9) arrayList.get(i)).n(view);
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00df, code lost:
    
        if (z(r11.color) != false) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(jlb jlbVar, w8d w8dVar) {
        cec cecVar;
        ylc ylcVar;
        amc amcVar;
        this.y.a(this.b, w8dVar, jlbVar, this.D, 1);
        n57 n57Var = this.b;
        if (n57Var == null || n57Var.c4() || n57Var.f6()) {
            return;
        }
        boolean z = true;
        if (n57Var.e1 < 0 && n57Var.g1 == null && (!n57Var.E4() || (amcVar = n57Var.Z0) == null || amcVar.color == -1)) {
            a9c a9cVar = n57Var.k;
            int i = this.a;
            if (a9cVar != null && (cecVar = a9cVar.fwd_from) != null && (ylcVar = cecVar.from_id) != null) {
                long n = pth.n(ylcVar);
                z = n >= 0 ? false : false;
            } else if (pth.B(n57.E0(a9cVar)) || n57Var.D3()) {
                if (w8dVar != null) {
                }
            } else {
                if (n57Var.B3() && jlbVar != null) {
                    if (jlbVar.signature_profiles) {
                        long d1 = n57Var.d1();
                        if (d1 < 0) {
                        }
                    } else {
                        z = z(jlbVar.color);
                    }
                }
            }
        }
        if (z) {
            return;
        }
        ave aveVar = this.D;
        this.y.p(eve.u0(eve.xi, this.D), aveVar != null ? aveVar.a() : eve.I.o());
    }

    public final void f(View view) {
        View view2 = this.Q;
        if (view2 != view || view2 == null) {
            return;
        }
        vna vnaVar = this.R;
        if (vnaVar != null) {
            vnaVar.b(view);
            this.R = null;
        }
        this.Q = null;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                break;
            }
            wj9 wj9Var = (wj9) arrayList.get(i);
            View view3 = wj9Var.b0;
            if (view3 != null && view3 == view) {
                wj9Var.W();
                CheckBoxBase checkBoxBase = wj9Var.r;
                if (checkBoxBase != null) {
                    checkBoxBase.l = false;
                }
                wj9Var.b0 = null;
            }
            i++;
        }
        if (view == this.E) {
            this.E = null;
            this.F = null;
        }
    }

    public final void g(Canvas canvas, int i, int i2, tb2 tb2Var) {
        float f;
        float f2;
        al9 al9Var;
        tb2 tb2Var2;
        gb2 gb2Var;
        R(i, i2);
        this.w.linkColor = eve.u0(D() ? eve.Sc : eve.Rc, this.D);
        boolean z = this.d;
        int min = Math.min(this.A, pm.M(900.0f));
        if (z) {
            canvas.saveLayerAlpha(-i, 0.0f, this.C + i2, min, jq7.d4, 31);
        }
        nb2 nb2Var = this.E;
        boolean z2 = nb2Var != null && nb2Var.qd > 0;
        if (z2) {
            float f3 = nb2Var.od - nb2Var.x0;
            f2 = nb2Var.qd + f3;
            f = f3;
            tb2Var2 = tb2Var;
            al9Var = this;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            al9Var = this;
            tb2Var2 = tb2Var;
        }
        al9Var.h(canvas, tb2Var2, z2, f, f2);
        if (z) {
            RectF rectF = pm.P;
            rectF.set(-i, min - pm.M(32.0f), this.C + i2, min);
            this.z.l(canvas, rectF, 3, 1.0f);
            canvas.restore();
            int u0 = eve.u0(D() ? eve.Ib : eve.vd, this.D);
            if (this.I == null) {
                this.I = new tre(md6.M0(2131744862, null), 16.0f, pm.o());
            }
            u51 u51Var = this.G;
            if (u51Var == null) {
                this.G = new u51(this.Q, 1.5f, 2.0f);
            } else {
                View view = u51Var.a;
                View view2 = this.Q;
                if (view != view2) {
                    u51Var.a = view2;
                }
            }
            Paint paint = this.H;
            if (paint == null) {
                paint = new Paint(1);
                this.H = paint;
            }
            paint.setColor(eve.q1(0.1f, u0));
            float M = pm.M(42.0f);
            float f4 = this.I.c;
            float M2 = ((this.C + this.S) + this.T) - pm.M(24.0f);
            int i3 = this.C;
            float f5 = (((i3 + r13) + this.T) / 2.0f) - this.S;
            float M3 = pm.M(4.0f) + min;
            float f6 = M2 / 2.0f;
            RectF rectF2 = this.K;
            rectF2.set(f5 - f6, M3, f5 + f6, M + M3);
            nb2 nb2Var2 = this.E;
            boolean z3 = (nb2Var2 == null || (gb2Var = this.F) == null || !gb2Var.R1(nb2Var2, 7)) ? false : true;
            ec6 ec6Var = this.J;
            if (ec6Var != null && !z3 && !ec6Var.c() && !this.J.d()) {
                this.J.a();
            }
            ec6 ec6Var2 = this.J;
            if (ec6Var2 == null) {
                if (z3) {
                    ec6 ec6Var3 = new ec6();
                    this.J = ec6Var3;
                    ec6Var3.x.setStrokeWidth(pm.M(1.25f));
                    this.J.D = true;
                }
            } else if (z3 && (ec6Var2.c() || this.J.d())) {
                ec6 ec6Var4 = this.J;
                ec6Var4.b = -1L;
                ec6Var4.c = -1L;
            }
            ec6 ec6Var5 = this.J;
            if (ec6Var5 != null) {
                ec6Var5.g(eve.q1(0.1f, u0), eve.q1(0.3f, u0), eve.q1(0.3f, u0), eve.q1(1.2f, u0));
            }
            float a = this.G.a(0.075f);
            boolean z4 = a != 1.0f;
            if (z4) {
                canvas.save();
                canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            }
            canvas.drawRoundRect(rectF2, pm.M(8.0f), pm.M(8.0f), this.H);
            ec6 ec6Var6 = this.J;
            if (ec6Var6 != null && !ec6Var6.c()) {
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

    public final void h(Canvas canvas, tb2 tb2Var, boolean z, float f, float f2) {
        View view;
        float f3;
        float f4;
        Canvas canvas2;
        ck9 ck9Var;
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
                tj9 tj9Var = (tj9) arrayList.get(i4);
                int r = r(tj9Var.a, tb2Var);
                int i6 = tj9Var.b;
                ArrayList arrayList2 = this.g;
                float f10 = 4.0f;
                if (i6 < 0 || i6 >= arrayList2.size() || tb2Var == null || !(this.s || this.u)) {
                    int i7 = i3;
                    int i8 = i7;
                    while (true) {
                        if (i7 >= arrayList2.size()) {
                            i2 = this.A;
                            break;
                        }
                        wj9 wj9Var = (wj9) arrayList2.get(i7);
                        boolean S = wj9Var.S();
                        Rect rect = wj9Var.b;
                        if (S) {
                            float f11 = f10;
                            int J2 = ((tb2Var == null || !(this.s || this.u)) ? wj9Var.J() : pm.Y1(Math.max(f8, Math.min(1.0f, tb2Var.N1)), wj9Var.V, wj9Var.T)) + i8;
                            if (i7 != i6 || rect.bottom <= pm.M(f11)) {
                                f7 = f11;
                            } else {
                                f7 = f11;
                                J2 = s98.e(f7, rect.bottom, J2);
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
                    float max = Math.max(f8, Math.min(1.0f, tb2Var.N1));
                    wj9 wj9Var2 = (wj9) arrayList2.get(i6);
                    int d = b50.d(4.0f, wj9Var2.b.bottom, i3);
                    float f12 = (wj9Var2.U + wj9Var2.V) - (wj9Var2.X ? d : i3);
                    float f13 = wj9Var2.S + wj9Var2.T;
                    if (!wj9Var2.W) {
                        d = i3;
                    }
                    i2 = Math.round(pm.V1(f12, f13 - d, max));
                }
                int i9 = tj9Var.b;
                ArrayList arrayList3 = this.g;
                float f14 = 1.0f;
                for (int i10 = tj9Var.a; i10 < Math.min(i9 + 1, arrayList3.size()); i10++) {
                    wj9 wj9Var3 = (wj9) arrayList3.get(i10);
                    if (wj9Var3.S()) {
                        f14 *= wj9Var3.A();
                    }
                }
                int M = pm.M(3.0f) * tj9Var.d;
                int i11 = tj9Var.e + M;
                int i12 = M + tj9Var.f;
                if (i2 - r > i11 + i12) {
                    r += i11;
                    i2 -= i12;
                }
                RectF rectF = pm.P;
                rectF.set(tj9Var.c, r, this.C - pm.M(tj9Var.d * 12), i2);
                canvas3.save();
                canvas3.scale(f14, f14, rectF.centerX(), rectF.centerY());
                float floor = (float) Math.floor(yda.U0 / 3.0f);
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
            wj9 wj9Var4 = (wj9) this.g.get(i13);
            if ((wj9Var4 instanceof lk9) && (wj9Var4.W || wj9Var4.X)) {
                lk9 lk9Var = (lk9) wj9Var4;
                int r2 = lk9Var.c0.r();
                zk9 zk9Var = lk9Var.d0;
                int max2 = Math.max(r2, zk9Var != null ? zk9Var.r() : 0);
                if (max2 > 0) {
                    boolean z2 = tb2Var != null && (this.s || this.u);
                    float max3 = z2 ? Math.max(0.0f, Math.min(f9, tb2Var.N1)) : f9;
                    float V1 = z2 ? pm.V1(lk9Var.X ? f9 : 0.0f, lk9Var.W ? f9 : 0.0f, max3) : lk9Var.W ? f9 : 0.0f;
                    if (V1 > 0.0f) {
                        float f15 = ((this.C + this.T) - this.S) / 2.0f;
                        float f16 = max2 / 2.0f;
                        float M2 = (f15 - f16) - pm.M(30.0f);
                        float M3 = f15 + f16 + pm.M(30.0f);
                        if (z2) {
                            f6 = pm.V1(lk9Var.U, lk9Var.S, max3);
                            J = pm.Y1(max3, lk9Var.V, lk9Var.T);
                        } else {
                            f6 = lk9Var.S;
                            J = lk9Var.J();
                        }
                        float M4 = pm.M(8.0f) + f6;
                        float M5 = (f6 + J) - pm.M(8.0f);
                        if (M5 > M4) {
                            RectF rectF2 = pm.P;
                            rectF2.set(M2, M4, M3, M5);
                            float floor2 = (float) Math.floor(yda.U0 / 2.0f);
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
                            this.i.setBounds(pm.M(8.0f) + i14, pm.M(7.0f) + i15, s98.u(8.0f, i14, intrinsicWidth), s98.u(7.0f, i15, intrinsicHeight));
                            canvas3.scale(-1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i16 = (int) M3;
                            int i17 = (int) M5;
                            this.i.setBounds(tm6.B(8.0f, i16, intrinsicWidth), tm6.B(7.0f, i17, intrinsicHeight), i16 - pm.M(8.0f), i17 - pm.M(7.0f));
                            canvas3.scale(1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            this.i.setAlpha(jq7.d4);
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
        n57 n57Var = this.b;
        boolean z3 = this.O || (n57Var != null && rd7.w1(this.a).o4.E(n57Var));
        if (z3 || this.U != null) {
            un unVar = this.U;
            if (unVar == null) {
                un unVar2 = new un(0L, 350L, q33.h);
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
        if (tb2Var == null || !(this.s || this.u)) {
            f3 = 1.0f;
            f4 = 1.0f;
        } else {
            f3 = 1.0f;
            f4 = Math.max(0.0f, Math.min(1.0f, tb2Var.N1));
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
                wj9 wj9Var5 = (wj9) arrayList4.get(i18);
                if (wj9Var5 instanceof ck9) {
                    ck9 ck9Var2 = (ck9) wj9Var5;
                    ck9Var2.j0 = pm.V1(ck9Var2.U, ck9Var2.S, f4) + ck9Var2.J();
                    int i19 = i18 + 1;
                    while (true) {
                        if (i19 >= arrayList4.size()) {
                            f5 = Float.MAX_VALUE;
                            break;
                        }
                        wj9 wj9Var6 = (wj9) arrayList4.get(i19);
                        do {
                            wj9Var6 = wj9Var6.R;
                            if (wj9Var6 == null) {
                                f5 = pm.V1(((wj9) arrayList4.get(i19)).U, ((wj9) arrayList4.get(i19)).S, f4);
                                break;
                            }
                        } while (wj9Var6 != ck9Var2);
                        i19++;
                    }
                    ck9Var2.k0 = f5;
                }
            }
        }
        ArrayList arrayList5 = this.g;
        for (int i20 = 0; i20 < arrayList5.size(); i20++) {
            wj9 wj9Var7 = (wj9) arrayList5.get(i20);
            if (wj9Var7 instanceof rk9) {
                rk9 rk9Var = (rk9) wj9Var7;
                rk9Var.o0 = pm.V1(rk9Var.n0 ? 1.0f : 0.0f, rk9Var.m0 ? 1.0f : 0.0f, f4);
                rk9Var.p0 = pm.Y1(f4, rk9Var.V, rk9Var.T);
            }
        }
        int i21 = 0;
        while (i21 < this.g.size()) {
            wj9 wj9Var8 = (wj9) this.g.get(i21);
            if (wj9Var8.W || wj9Var8.X) {
                float V12 = pm.V1(wj9Var8.U, wj9Var8.S, f4);
                boolean z7 = wj9Var8 instanceof dk9;
                float V13 = z7 ? 1.0f : pm.V1(wj9Var8.X ? 1.0f : 0.0f, wj9Var8.W ? 1.0f : 0.0f, f4);
                if (V13 > 0.0f) {
                    int J3 = wj9Var8.J();
                    if (!z5 || (J3 + V12 > f && V12 < f2)) {
                        canvas3.save();
                        if (z6 && (ck9Var = wj9Var8.R) != null && !z7) {
                            float f18 = -3.4028235E38f;
                            float f19 = Float.MAX_VALUE;
                            for (ck9Var = wj9Var8.R; ck9Var != null; ck9Var = ck9Var.R) {
                                f18 = Math.max(f18, ck9Var.j0);
                                f19 = Math.min(f19, ck9Var.k0);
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
                            wj9Var8.u(canvas2);
                            canvas2.restoreToCount(saveLayerAlpha);
                        } else {
                            canvas2 = canvas3;
                            wj9Var8.u(canvas2);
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
        ck9 ck9Var;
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
            wj9 wj9Var = (wj9) arrayList.get(i);
            boolean z3 = wj9Var.W;
            if (z3 || wj9Var.X) {
                boolean z4 = wj9Var instanceof dk9;
                float V1 = z4 ? 1.0f : pm.V1(wj9Var.X ? 1.0f : 0.0f, z3 ? 1.0f : 0.0f, f);
                if (V1 > 0.0f) {
                    int save = canvas.save();
                    if (z2 && (ck9Var = wj9Var.R) != null && !z4) {
                        float f2 = -3.4028235E38f;
                        float f3 = Float.MAX_VALUE;
                        for (ck9Var = wj9Var.R; ck9Var != null; ck9Var = ck9Var.R) {
                            f2 = Math.max(f2, ck9Var.j0);
                            f3 = Math.min(f3, ck9Var.k0);
                        }
                        if (f3 <= f2) {
                            canvas.restore();
                        } else {
                            canvas.clipRect(-this.S, f2, this.C + this.T, f3);
                        }
                    }
                    canvas.translate(0.0f, pm.V1(wj9Var.U, wj9Var.S, f));
                    if (V1 < 1.0f) {
                        canvas.saveLayerAlpha(-this.S, 0.0f, this.C + this.T, wj9Var.J(), (int) (V1 * 255.0f), 31);
                    }
                    wj9Var.t(canvas, colorFilter);
                    canvas.restoreToCount(save);
                }
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v121 */
    /* JADX WARN: Type inference failed for: r0v69, types: [qk9, rk9] */
    /* JADX WARN: Type inference failed for: r0v96, types: [int] */
    public final wj9 j(oic oicVar, int i, Rect rect, int i2, boolean z) {
        int i3;
        dsb s;
        vic vicVar;
        mk9 mk9Var;
        int i4;
        int i5;
        int i6;
        al9 al9Var;
        tkc tkcVar;
        wj9 wj9Var;
        oic oicVar2;
        al9 al9Var2;
        boolean N;
        al9 al9Var3 = this;
        Rect rect2 = rect;
        int i7 = rect2.left + rect2.right;
        int i8 = al9Var3.B;
        if (i7 < i8) {
            boolean z2 = false;
            int i9 = 0;
            if (oicVar instanceof mjc) {
                ArrayList b = voe.b(((mjc) oicVar).blocks);
                if (b != null) {
                    wj9 wj9Var2 = null;
                    while (i9 < b.size()) {
                        oic oicVar3 = (oic) b.get(i9);
                        if (i9 == 0) {
                            al9 al9Var4 = al9Var3;
                            oicVar2 = oicVar3;
                            al9Var2 = al9Var4;
                            N = z;
                        } else {
                            al9 al9Var5 = al9Var3;
                            oicVar2 = oicVar3;
                            al9Var2 = al9Var5;
                            N = N(i9, b);
                        }
                        wj9 j = al9Var2.j(oicVar2, i, rect2, i2, N);
                        al9 al9Var6 = al9Var2;
                        if (j != null) {
                            wj9Var2 = j;
                        }
                        i9++;
                        al9Var3 = al9Var6;
                        rect2 = rect;
                    }
                    return wj9Var2;
                }
            } else {
                int i10 = i2;
                boolean z3 = oicVar instanceof lkc;
                ArrayList arrayList = al9Var3.g;
                if (z3) {
                    tk9 tk9Var = new tk9(al9Var3, new Rect(), i8, al9Var3.l(oicVar.text, 0));
                    arrayList.add(tk9Var);
                    return tk9Var;
                }
                if (l.H(oicVar) || (oicVar instanceof ljc) || (oicVar instanceof akc)) {
                    boolean H = l.H(oicVar);
                    qk9 qk9Var = new qk9(al9Var3, rect, i8, al9Var3.l(oicVar.text, Q(i10, q(oicVar))));
                    if (H) {
                        qk9Var.k0(pm.M(10.0f), pm.M(6.0f));
                    } else if (oicVar instanceof akc) {
                        qk9Var.k0(z ? 0 : pm.M(6.0f), pm.M(6.0f));
                    }
                    qk9Var.J = oicVar instanceof ojc ? 2131753983 : oicVar instanceof pjc ? 2131753982 : oicVar instanceof qjc ? 2131753981 : oicVar instanceof rjc ? 2131753980 : oicVar instanceof sjc ? 2131753979 : oicVar instanceof tjc ? 2131753978 : oicVar instanceof ljc ? 2131753985 : 0;
                    arrayList.add(qk9Var);
                    return qk9Var;
                }
                if (oicVar instanceof dkc) {
                    dkc dkcVar = (dkc) oicVar;
                    al9 al9Var7 = al9Var3.P;
                    if (al9Var7 != null) {
                        ArrayList arrayList2 = al9Var7.g;
                        int size = arrayList2.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList2.get(i11);
                            i11++;
                            wj9 wj9Var3 = (wj9) obj;
                            if (kk9.class.isInstance(wj9Var3) && (wj9Var3 instanceof kk9)) {
                                String str = ((kk9) wj9Var3).t0;
                                String w = w(oicVar.text);
                                if ((str == null || str.length() > w.length() || w.length() <= 0) ? false : w.startsWith(str)) {
                                    wj9Var = (wj9) kk9.class.cast(wj9Var3);
                                    break;
                                }
                            }
                        }
                    }
                    wj9Var = null;
                    kk9 kk9Var = new kk9(al9Var3, rect, al9Var3.B, dkcVar, (kk9) wj9Var);
                    kk9Var.J = 2131754008;
                    arrayList.add(kk9Var);
                    return kk9Var;
                }
                al9 al9Var8 = al9Var3;
                boolean z4 = oicVar instanceof vjc;
                TextPaint textPaint = al9Var8.x;
                if (!z4) {
                    al9 al9Var9 = al9Var8;
                    boolean z5 = true;
                    if (oicVar instanceof yjc) {
                        yjc yjcVar = (yjc) oicVar;
                        int i12 = i + 1;
                        textPaint.setTextSize(pm.M(yda.S0));
                        new TextPaint(textPaint).setTypeface(pm.o());
                        int M = pm.M(16.0f);
                        for (int i13 = 0; i13 < yjcVar.items.size(); i13++) {
                            M = Math.max(M, pm.M(8.0f) + ((int) Math.ceil(r1.measureText(M(yjcVar, r12, i13)))) + (yjcVar.items.get(i13).checkbox ? pm.M(26.0f) : 0));
                        }
                        Rect rect3 = new Rect(rect);
                        if (al9Var9.H()) {
                            rect3.right += M;
                        } else {
                            rect3.left += M;
                        }
                        int i14 = 0;
                        while (i14 < yjcVar.items.size()) {
                            xkc xkcVar = yjcVar.items.get(i14);
                            if (xkcVar instanceof alc) {
                                alc alcVar = (alc) xkcVar;
                                qk9 qk9Var2 = new qk9(al9Var9, new Rect(rect3), i8, al9Var9.l(alcVar.text, i10));
                                qk9Var2.n = M;
                                qk9Var2.d0(M(yjcVar, alcVar, i14));
                                if (alcVar.checkbox) {
                                    qk9Var2.c0(alcVar, alcVar.checked);
                                }
                                boolean z6 = alcVar.checkbox;
                                boolean z7 = alcVar.checked;
                                qk9Var2.w = i12;
                                qk9Var2.x = z5;
                                qk9Var2.y = z6;
                                qk9Var2.H = z7;
                                arrayList.add(qk9Var2);
                            } else if (xkcVar instanceof ykc) {
                                ykc ykcVar = (ykc) xkcVar;
                                if (!ykcVar.blocks.isEmpty()) {
                                    boolean z8 = false;
                                    int i15 = 0;
                                    while (i15 < ykcVar.blocks.size()) {
                                        al9 al9Var10 = al9Var9;
                                        int i16 = i12;
                                        wj9 j2 = al9Var10.j(ykcVar.blocks.get(i15), i16, new Rect(rect3), i10, N(i15, ykcVar.blocks));
                                        al9Var9 = al9Var10;
                                        i12 = i16;
                                        int i17 = i10;
                                        if (j2 != null && !z8) {
                                            j2.n = M;
                                            if (ykcVar.checkbox) {
                                                j2.c0(ykcVar, ykcVar.checked);
                                            }
                                            j2.d0(M(yjcVar, ykcVar, i14));
                                            if (ykcVar.checkbox) {
                                                j2.c0(ykcVar, ykcVar.checked);
                                            }
                                            boolean z9 = ykcVar.checkbox;
                                            boolean z10 = ykcVar.checked;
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
                                        wj9 wj9Var4 = (wj9) arrayList.get(size3);
                                        if (wj9Var4.w == 0) {
                                            wj9Var4.w = i12;
                                            wj9Var4.x = true;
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
                    boolean z11 = oicVar instanceof vic;
                    ArrayList arrayList3 = al9Var9.h;
                    if (z11) {
                        int i19 = rect.left;
                        int size4 = arrayList.size();
                        vic vicVar2 = (vic) oicVar;
                        SpannableStringBuilder l = al9Var9.l(oicVar.text, Q(i18, q(oicVar)));
                        qrc qrcVar = vicVar2.caption_text;
                        SpannableStringBuilder l2 = (qrcVar == null || TextUtils.isEmpty(w(qrcVar))) ? null : al9Var9.l(vicVar2.caption_text, Q(i18, 11));
                        if (vicVar2.collapsed) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
                            if (l2 != null) {
                                spannableStringBuilder.append('\n');
                                i4 = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) l2);
                            } else {
                                i4 = -1;
                            }
                            int i20 = i4;
                            ?? rk9Var = new rk9(al9Var9, new Rect(pm.M(12.0f) + rect.left, pm.M(4.0f) + rect.top, pm.M(20.0f) + rect.right, pm.M(4.0f) + rect.bottom), al9Var9.B, vicVar2, spannableStringBuilder);
                            vicVar = vicVar2;
                            rk9Var.h0 = i20;
                            rk9Var.k0(pm.M(8.0f), pm.M(8.0f));
                            mk9Var = rk9Var;
                        } else {
                            vicVar = vicVar2;
                            mk9Var = new mk9(al9Var9, new Rect(pm.M(12.0f) + rect.left, pm.M(12.0f) + rect.top, pm.M(12.0f) + rect.right, pm.M(14.0f) + rect.bottom), al9Var9.B, l, l2, Layout.Alignment.ALIGN_NORMAL);
                        }
                        mk9Var.J = 2131753949;
                        arrayList.add(mk9Var);
                        arrayList3.add(new tj9(size4, arrayList.size() - 1, i19, i, pm.M(8.0f), vicVar.collapsed ? pm.M(8.0f) : 0));
                        return mk9Var;
                    }
                    ArrayList arrayList4 = arrayList;
                    if (oicVar instanceof wic) {
                        int i21 = rect.left;
                        int i22 = i + 1;
                        float f = 6.0f;
                        int size5 = arrayList4.size();
                        wic wicVar = (wic) oicVar;
                        qrc qrcVar2 = wicVar.caption_text;
                        boolean z12 = (qrcVar2 == null || TextUtils.isEmpty(w(qrcVar2))) ? false : true;
                        int i23 = 0;
                        while (i23 < wicVar.blocks.size()) {
                            float f2 = f;
                            ArrayList arrayList5 = arrayList4;
                            j(wicVar.blocks.get(i23), i22, new Rect(pm.M(12.0f) + rect.left, rect.top + (i23 == 0 ? pm.M(4.0f) : 0), pm.M(12.0f) + rect.right, rect.bottom + ((!(i23 == wicVar.blocks.size() + (-1)) || z12) ? 0 : pm.M(4.0f))), Q(i18, 9), N(i23, wicVar.blocks));
                            i23++;
                            i18 = i18;
                            arrayList4 = arrayList5;
                            f = f2;
                        }
                        int i24 = i18;
                        float f3 = f;
                        ArrayList arrayList6 = arrayList4;
                        if (arrayList6.size() > size5) {
                            ((wj9) arrayList6.get(size5)).I = 2131753949;
                        }
                        if (z12) {
                            qk9 qk9Var3 = new qk9(this, new Rect(pm.M(12.0f) + rect.left, rect.top, pm.M(12.0f) + rect.right, pm.M(f3) + rect.bottom), i8, new SpannableStringBuilder(l(wicVar.caption_text, Q(i24, 11))));
                            qk9Var3.h0 = 0;
                            qk9Var3.k0(pm.M(2.0f), 0);
                            arrayList6.add(qk9Var3);
                        }
                        arrayList3.add(new tj9(size5, arrayList6.size() - 1, i21, i, 0, 0));
                        return null;
                    }
                    if (oicVar instanceof ekc) {
                        ekc ekcVar = (ekc) oicVar;
                        SpannableStringBuilder l3 = l(oicVar.text, Q(i18, q(oicVar)));
                        qrc qrcVar3 = ekcVar.caption_text;
                        lk9 lk9Var = new lk9(this, new Rect(pm.M(30.0f) + rect.left, pm.M(16.0f) + rect.top, pm.M(30.0f) + rect.right, pm.M(16.0f) + rect.bottom), this.B, l3, (qrcVar3 == null || TextUtils.isEmpty(w(qrcVar3))) ? null : l(ekcVar.caption_text, Q(i18, 11)), Layout.Alignment.ALIGN_CENTER);
                        lk9Var.J = 2131753950;
                        arrayList4.add(lk9Var);
                        return lk9Var;
                    }
                    if (oicVar instanceof zic) {
                        yj9 yj9Var = new yj9(this, rect, i8, (zic) oicVar);
                        yj9Var.J = 2131754867;
                        arrayList4.add(yj9Var);
                        return yj9Var;
                    }
                    if (oicVar instanceof kkc) {
                        try {
                            pk9 pk9Var = new pk9(this, rect, i8, (kkc) oicVar);
                            pk9Var.J = 2131754850;
                            arrayList4.add(pk9Var);
                            return pk9Var;
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                    }
                    if (oicVar instanceof xjc) {
                        hk9 hk9Var = new hk9(this, rect, i8, (xjc) oicVar);
                        arrayList4.add(hk9Var);
                        return hk9Var;
                    }
                    if (oicVar instanceof fjc) {
                        ek9 ek9Var = new ek9(this, rect, i8);
                        arrayList4.add(ek9Var);
                        return ek9Var;
                    }
                    if (oicVar instanceof bkc) {
                        bkc bkcVar = (bkc) oicVar;
                        jk9 jk9Var = new jk9(this, rect, this.B, bkcVar, arrayList4.isEmpty());
                        arrayList4.add(jk9Var);
                        k(bkcVar.caption, rect, i18);
                        return jk9Var;
                    }
                    if (oicVar instanceof okc) {
                        okc okcVar = (okc) oicVar;
                        vk9 vk9Var = new vk9(this, rect, this.B, okcVar, arrayList4.isEmpty());
                        arrayList4.add(vk9Var);
                        k(okcVar.caption, rect, i18);
                        return vk9Var;
                    }
                    if (oicVar instanceof bjc) {
                        bjc bjcVar = (bjc) oicVar;
                        bk9 bk9Var = new bk9(this, rect, this.B, bjcVar, arrayList4.isEmpty());
                        arrayList4.add(bk9Var);
                        k(bjcVar.caption, rect, i18);
                        return bk9Var;
                    }
                    if (oicVar instanceof gkc) {
                        gkc gkcVar = (gkc) oicVar;
                        nk9 nk9Var = new nk9(this, rect, this.B, gkcVar, arrayList4.isEmpty());
                        arrayList4.add(nk9Var);
                        k(gkcVar.caption, rect, i18);
                        return nk9Var;
                    }
                    if (oicVar instanceof wjc) {
                        wjc wjcVar = (wjc) oicVar;
                        gk9 gk9Var = new gk9(this, rect, i8, wjcVar);
                        arrayList4.add(gk9Var);
                        k(wjcVar.caption, rect, i18);
                        return gk9Var;
                    }
                    if (oicVar instanceof ric) {
                        ric ricVar = (ric) oicVar;
                        HashMap hashMap = this.m;
                        if (((n57) hashMap.get(ricVar)) == null && (s = s(ricVar.audio_id)) != null) {
                            lgc lgcVar = new lgc();
                            lgcVar.out = true;
                            int i25 = -Long.valueOf(ricVar.audio_id).hashCode();
                            ricVar.mid = i25;
                            lgcVar.id = i25;
                            n57 n57Var = this.b;
                            lgcVar.realId = n57Var.Q1();
                            lgcVar.dialog_id = n57.E0(n57Var.k);
                            ylc ylcVar = n57Var.k.peer_id;
                            lgcVar.peer_id = ylcVar;
                            int i26 = this.a;
                            if (ylcVar == null) {
                                umc umcVar = new umc();
                                lgcVar.peer_id = umcVar;
                                umcVar.user_id = yhf.h(i26).e();
                            }
                            umc umcVar2 = new umc();
                            lgcVar.from_id = umcVar2;
                            umcVar2.user_id = yhf.h(i26).e();
                            lgcVar.date = (int) (System.currentTimeMillis() / 1000);
                            lgcVar.message = "";
                            kec kecVar = new kec();
                            lgcVar.media = kecVar;
                            kecVar.flags |= 3;
                            kecVar.document = s;
                            lgcVar.flags |= 768;
                            n57 n57Var2 = new n57(i26, lgcVar, false, true);
                            this.l.add(n57Var2);
                            hashMap.put(ricVar, n57Var2);
                        }
                        vj9 vj9Var = new vj9(this, rect, i8, ricVar);
                        arrayList4.add(vj9Var);
                        k(ricVar.caption, rect, i18);
                        return vj9Var;
                    }
                    if (oicVar instanceof gjc) {
                        gjc gjcVar = (gjc) oicVar;
                        fk9 fk9Var = new fk9(this, rect, i8, gjcVar);
                        arrayList4.add(fk9Var);
                        k(gjcVar.caption, rect, i18);
                        return fk9Var;
                    }
                    if (oicVar instanceof djc) {
                        return j(((djc) oicVar).cover, i, rect, i18, false);
                    }
                    if (oicVar instanceof qic) {
                        String str2 = ((qic) oicVar).name;
                        if (str2 == null) {
                            return null;
                        }
                        this.j.put(str2.toLowerCase(), Integer.valueOf(arrayList4.size()));
                        return null;
                    }
                    if (oicVar instanceof hjc) {
                        hjc hjcVar = (hjc) oicVar;
                        AtomicInteger atomicInteger = yl9.y0;
                        if (hjcVar.html != null && l9g.m(hjcVar.url)) {
                            if (l9g.m(hjcVar.url)) {
                                String str3 = hjcVar.url;
                                int k0 = i8 + (yl9.k0() << 1);
                                i9g i9gVar = l9g.m(str3) ? (i9g) l9g.a.get(str3) : null;
                                if (i9gVar != null && (i3 = i9gVar.e) != 0) {
                                    k0 = Math.min(k0, pm.M(Math.max(jq7.d3, i3)));
                                }
                                i8 = k0 - (yl9.k0() << 1);
                            }
                            yl9 yl9Var = new yl9(this, rect, i8, hjcVar, arrayList4.isEmpty());
                            arrayList4.add(yl9Var);
                            k(hjcVar.caption, rect, i18);
                            return yl9Var;
                        }
                    }
                    if (oicVar instanceof nkc) {
                        int M2 = h3h.a(i18, 9) ? pm.M(6.0f) : i > 0 ? pm.M(4.0f) : 0;
                        uk9 uk9Var = new uk9(this, new Rect((rect.left + M2) - pm.M(7.0f), Math.max(pm.M(14.0f), rect.top), (rect.right + M2) - pm.M(7.0f), Math.max(pm.M(14.0f), rect.bottom)), this.B, arrayList4.size(), i);
                        this.e.add(uk9Var);
                        if (i == 0) {
                            this.f.add(uk9Var);
                        }
                        arrayList4.add(uk9Var);
                        return uk9Var;
                    }
                    if (!(oicVar instanceof ejc)) {
                        boolean z13 = i21.a;
                        return null;
                    }
                    ejc ejcVar = (ejc) oicVar;
                    ck9 ck9Var = new ck9(this, rect, this.B, ejcVar, l(ejcVar.title, i18 & (-17)));
                    arrayList4.add(ck9Var);
                    for (int i27 = 0; i27 < ejcVar.blocks.size(); i27++) {
                        j(ejcVar.blocks.get(i27), i + 1, rect, i18, N(i27, ejcVar.blocks));
                    }
                    arrayList4.add(new dk9(this, new Rect(rect.left, 0, rect.right, 0), i8));
                    for (int size6 = arrayList4.size(); size6 < arrayList4.size(); size6++) {
                        wj9 wj9Var5 = (wj9) arrayList4.get(size6);
                        if (wj9Var5.R == null) {
                            wj9Var5.R = ck9Var;
                        }
                    }
                    return ck9Var;
                }
                vjc vjcVar = (vjc) oicVar;
                int i28 = i + 1;
                textPaint.setTextSize(pm.M(yda.S0));
                int M3 = pm.M(16.0f);
                for (int i29 = 0; i29 < vjcVar.items.size(); i29++) {
                    M3 = Math.max(M3, vjcVar.items.get(i29).checkbox ? pm.M(26.0f) : pm.M(16.0f));
                }
                Rect rect4 = new Rect(rect);
                if (al9Var8.H()) {
                    rect4.right += M3;
                } else {
                    rect4.left += M3;
                }
                int i30 = 0;
                while (i30 < vjcVar.items.size()) {
                    skc skcVar = vjcVar.items.get(i30);
                    String str4 = "•◦▪";
                    if (skcVar instanceof vkc) {
                        vkc vkcVar = (vkc) skcVar;
                        qk9 qk9Var4 = new qk9(al9Var8, new Rect(rect4), i8, al9Var8.l(vkcVar.text, i10));
                        qk9Var4.n = M3;
                        if (vkcVar.checkbox) {
                            qk9Var4.c0(vkcVar, vkcVar.checked);
                        } else {
                            qk9Var4.d0("•◦▪".charAt(i % 3) + "");
                        }
                        boolean z14 = vkcVar.checkbox;
                        boolean z15 = vkcVar.checked;
                        qk9Var4.w = i28;
                        qk9Var4.x = z2;
                        qk9Var4.y = z14;
                        qk9Var4.H = z15;
                        arrayList.add(qk9Var4);
                    } else if (skcVar instanceof tkc) {
                        tkc tkcVar2 = (tkc) skcVar;
                        if (!tkcVar2.blocks.isEmpty()) {
                            boolean z16 = z2;
                            char c = z16 ? 1 : 0;
                            ?? r0 = z16;
                            while (r0 < tkcVar2.blocks.size()) {
                                String str5 = str4;
                                int i31 = r0;
                                wj9 j3 = j(tkcVar2.blocks.get(r0), i28, new Rect(rect4), i10, N(r0, tkcVar2.blocks));
                                int i32 = i28;
                                if (j3 == null || c != 0) {
                                    tkcVar = tkcVar2;
                                } else {
                                    j3.n = M3;
                                    if (tkcVar2.checkbox) {
                                        j3.c0(tkcVar2, tkcVar2.checked);
                                    } else {
                                        j3.d0(str5.charAt(i % 3) + "");
                                    }
                                    boolean z17 = tkcVar2.checkbox;
                                    boolean z18 = tkcVar2.checked;
                                    j3.w = i32;
                                    tkcVar = tkcVar2;
                                    j3.x = false;
                                    j3.y = z17;
                                    j3.H = z18;
                                    c = 1;
                                }
                                i28 = i32;
                                r0 = i31 + 1;
                                al9Var8 = this;
                                tkcVar2 = tkcVar;
                                str4 = str5;
                                c = c;
                            }
                            i6 = i28;
                            al9Var = al9Var8;
                            int size7 = arrayList.size();
                            for (int size8 = arrayList.size(); size8 < size7; size8++) {
                                wj9 wj9Var6 = (wj9) arrayList.get(size8);
                                if (wj9Var6.w == 0) {
                                    wj9Var6.w = i6;
                                    wj9Var6.x = false;
                                }
                            }
                            i30++;
                            al9Var8 = al9Var;
                            z2 = false;
                            i28 = i6;
                        }
                    }
                    i6 = i28;
                    al9Var = al9Var8;
                    i30++;
                    al9Var8 = al9Var;
                    z2 = false;
                    i28 = i6;
                }
            }
        }
        return null;
    }

    public final void k(rkc rkcVar, Rect rect, int i) {
        if (rkcVar != null) {
            qrc qrcVar = rkcVar.text;
            boolean z = false;
            boolean z2 = (qrcVar == null || (qrcVar instanceof fsc)) ? false : true;
            qrc qrcVar2 = rkcVar.credit;
            if (qrcVar2 != null && !(qrcVar2 instanceof fsc)) {
                z = true;
            }
            if (z2 || z) {
                int Q = Q(i, 10);
                this.g.add(new ak9(this, new Rect(rect.left, pm.M(6.0f) + rect.top, rect.right, rect.bottom), this.B, z2 ? l(rkcVar.text, Q) : null, z ? l(rkcVar.credit, Q) : null));
            }
        }
    }

    public final SpannableStringBuilder l(qrc qrcVar, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 0) {
            m(qrcVar, spannableStringBuilder, 0);
        } else {
            n(qrcVar, spannableStringBuilder, i, new xk9(this, i, false));
        }
        if (qrcVar != null && spannableStringBuilder.length() > 0) {
            spannableStringBuilder.setSpan(new uj9(qrcVar, i), 0, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void m(qrc qrcVar, SpannableStringBuilder spannableStringBuilder, int i) {
        Object size;
        int length = spannableStringBuilder.length();
        if (!(qrcVar instanceof fsc)) {
            if (qrcVar instanceof psc) {
                spannableStringBuilder.append(((psc) qrcVar).text_plain);
            } else {
                if (qrcVar instanceof dsc) {
                    dsc dscVar = (dsc) qrcVar;
                    boolean j = gqg.j(dscVar.new_text);
                    boolean j2 = gqg.j(dscVar.old_text);
                    if (!j) {
                        qrc qrcVar2 = dscVar.new_text;
                        if (j2) {
                            n(qrcVar2, spannableStringBuilder, i, new vte(y(TLObject.FLAG_12), 0));
                        } else {
                            n(qrcVar2, spannableStringBuilder, i, new goa());
                        }
                    } else if (!j2) {
                        n(dscVar.old_text, spannableStringBuilder, i, new vte(y(TLObject.FLAG_13), 0));
                    }
                } else if (qrcVar instanceof wrc) {
                    int i2 = i | 16;
                    n(qrcVar.text, spannableStringBuilder, i2, new xk9(this, i2, false));
                } else if (qrcVar instanceof jsc) {
                    int i3 = i | 32;
                    n(qrcVar.text, spannableStringBuilder, i3, new xk9(this, i3, false));
                } else if (qrcVar instanceof vsc) {
                    int i4 = i | 64;
                    n(qrcVar.text, spannableStringBuilder, i4, new xk9(this, i4, false));
                } else if (qrcVar instanceof rsc) {
                    int i5 = i | 128;
                    n(qrcVar.text, spannableStringBuilder, i5, new xk9(this, i5, false));
                } else if (qrcVar instanceof gsc) {
                    int i6 = i | 256;
                    n(qrcVar.text, spannableStringBuilder, i6, new xk9(this, i6, false));
                } else if (qrcVar instanceof wsc) {
                    n(qrcVar.text, spannableStringBuilder, i, new fff(((wsc) qrcVar).url, y(1024)));
                } else if (qrcVar instanceof esc) {
                    n(qrcVar.text, spannableStringBuilder, i, new fff("mailto:" + ((esc) qrcVar).email, y(1024)));
                } else if (qrcVar instanceof asc) {
                    for (int i7 = 0; i7 < qrcVar.texts.size(); i7++) {
                        m(qrcVar.texts.get(i7), spannableStringBuilder, i);
                    }
                } else if (qrcVar instanceof ssc) {
                    int i8 = i | 2048;
                    n(qrcVar.text, spannableStringBuilder, i8, new xk9(this, i8, false));
                } else if (qrcVar instanceof tsc) {
                    int i9 = i | TLObject.FLAG_12;
                    n(qrcVar.text, spannableStringBuilder, i9, new xk9(this, i9, false));
                } else if (qrcVar instanceof ksc) {
                    int i10 = i | TLObject.FLAG_13;
                    n(qrcVar.text, spannableStringBuilder, i10, new xk9(this, i10, false));
                } else if (qrcVar instanceof osc) {
                    osc oscVar = (osc) qrcVar;
                    String i11 = x98.i(oscVar.phone, false);
                    if (oscVar.phone.startsWith("+")) {
                        i11 = b50.i("+", i11);
                    }
                    n(qrcVar.text, spannableStringBuilder, i, new fff(b50.i("tel:", i11), y(1024)));
                } else {
                    byte b = 6;
                    if (qrcVar instanceof rrc) {
                        rrc rrcVar = (rrc) qrcVar;
                        String str = rrcVar.name;
                        if (str != null) {
                            String lowerCase = str.toLowerCase();
                            if (rrcVar.text instanceof fsc) {
                                HashMap hashMap = this.j;
                                if (!hashMap.containsKey(lowerCase)) {
                                    hashMap.put(lowerCase, Integer.valueOf(this.g.size()));
                                }
                            } else {
                                this.k.put(lowerCase, rrcVar);
                            }
                        }
                        qrc qrcVar3 = qrcVar.text;
                        String str2 = rrcVar.name;
                        if (str2 != null) {
                            str2.toLowerCase();
                        }
                        n(qrcVar3, spannableStringBuilder, i, new yk2(b));
                    } else if (qrcVar instanceof lsc) {
                        lsc lscVar = (lsc) qrcVar;
                        if (lscVar.bitmap == null && !lscVar.tried) {
                            lscVar.tried = true;
                            c16 a = c16.a(lscVar.source, pm.M(this.M + 4), true);
                            if (a != null) {
                                lscVar.w = a.b;
                                lscVar.h = a.c;
                                lscVar.depth = a.d;
                                lscVar.bitmap = a.a;
                            }
                        }
                        if (lscVar.bitmap != null) {
                            int length2 = spannableStringBuilder.length();
                            spannableStringBuilder.append(" ");
                            int length3 = spannableStringBuilder.length();
                            spannableStringBuilder.setSpan(new qse(null, lscVar.bitmap, lscVar.w, lscVar.h, eve.u0(eve.A6, this.D), lscVar.depth), length2, length3, 33);
                            String str3 = lscVar.source;
                            if (str3 != null && !str3.isEmpty()) {
                                spannableStringBuilder.setSpan(new jte(lscVar.source), length2, length3, 33);
                            }
                        }
                    } else if (qrcVar instanceof bsc) {
                        bsc bscVar = (bsc) qrcVar;
                        CharSequence charSequence = TextUtils.isEmpty(bscVar.alt) ? "😀" : bscVar.alt;
                        int length4 = spannableStringBuilder.length();
                        spannableStringBuilder.append(charSequence);
                        int length5 = spannableStringBuilder.length();
                        boolean a2 = h3h.a(i, 13);
                        int i12 = i & 15;
                        if (i12 < 1 || i12 > 6) {
                            size = new pn(bscVar.document_id, a2 ? 1.0f : 1.2f, (Paint.FontMetricsInt) null).setSize(pm.M(this.M + 4 + (a2 ? -2 : 4)));
                        } else {
                            TextPaint textPaint = new TextPaint(this.w);
                            new xk9(this, i, true).a(textPaint);
                            size = new pn(bscVar.document_id, 0.85f, textPaint.getFontMetricsInt());
                        }
                        spannableStringBuilder.setSpan(size, length4, length5, 33);
                    } else if (qrcVar instanceof qsc) {
                        n(qrcVar.text, spannableStringBuilder, i, new vte(y(256), 0));
                    } else if (qrcVar instanceof msc) {
                        ndc ndcVar = new ndc();
                        ute uteVar = new ute();
                        uteVar.d = ndcVar;
                        n(qrcVar.text, spannableStringBuilder, i, new dff(w(qrcVar), uteVar));
                    } else if (qrcVar instanceof hsc) {
                        ldc ldcVar = new ldc();
                        ute uteVar2 = new ute();
                        uteVar2.d = ldcVar;
                        n(qrcVar.text, spannableStringBuilder, i, new dff(w(qrcVar), uteVar2));
                    } else if (qrcVar instanceof xrc) {
                        n(qrcVar.text, spannableStringBuilder, i, new aff(w(qrcVar), D() ? 1 : 0, null));
                    } else if (qrcVar instanceof zrc) {
                        ddc ddcVar = new ddc();
                        ute uteVar3 = new ute();
                        uteVar3.d = ddcVar;
                        n(qrcVar.text, spannableStringBuilder, i, new dff(w(qrcVar), uteVar3));
                    } else if (qrcVar instanceof urc) {
                        n(qrcVar.text, spannableStringBuilder, i, new fff(w(qrcVar), y(1024)));
                    } else if (qrcVar instanceof src) {
                        n(qrcVar.text, spannableStringBuilder, i, new fff("mailto:".concat(w(qrcVar)), y(1024)));
                    } else if (qrcVar instanceof trc) {
                        String w = w(qrcVar);
                        String i13 = x98.i(w, false);
                        if (w.startsWith("+")) {
                            i13 = b50.i("+", i13);
                        }
                        n(qrcVar.text, spannableStringBuilder, i, new fff(b50.i("tel:", i13), y(1024)));
                    } else if (qrcVar instanceof usc) {
                        n(qrcVar.text, spannableStringBuilder, i, new dff("tonaddress:".concat(w(qrcVar)), (ute) null));
                    } else if (qrcVar instanceof vrc) {
                        n(qrcVar.text, spannableStringBuilder, i, new dff("card:".concat(w(qrcVar)), (ute) null));
                    } else if (qrcVar instanceof nsc) {
                        n(qrcVar.text, spannableStringBuilder, i, new gff(String.valueOf(((nsc) qrcVar).user_id), D() ? 1 : 0, null));
                    } else if (qrcVar instanceof csc) {
                        csc cscVar = (csc) qrcVar;
                        kdc kdcVar = new kdc();
                        kdcVar.relative = cscVar.relative;
                        kdcVar.short_time = cscVar.short_time;
                        kdcVar.long_time = cscVar.long_time;
                        kdcVar.short_date = cscVar.short_date;
                        kdcVar.long_date = cscVar.long_date;
                        kdcVar.day_of_week = cscVar.day_of_week;
                        kdcVar.date = cscVar.date;
                        int i14 = i | 512;
                        qrc qrcVar4 = qrcVar.text;
                        xk9 xk9Var = new xk9(this, i14, false);
                        zo4 zo4Var = new zo4(w(qrcVar), null, kdcVar);
                        int length6 = spannableStringBuilder.length();
                        m(qrcVar4, spannableStringBuilder, i14);
                        if (spannableStringBuilder.length() > length6) {
                            T(xk9Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                            T(zo4Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                        }
                    } else if (qrcVar instanceof yrc) {
                        int length7 = spannableStringBuilder.length();
                        spannableStringBuilder.append("*");
                        zj9 zj9Var = new zj9(this, this.B, (yrc) qrcVar, null);
                        zj9Var.d = 1.2f;
                        spannableStringBuilder.setSpan(zj9Var, length7, spannableStringBuilder.length(), 33);
                    }
                }
            }
        }
        IdentityHashMap identityHashMap = this.Y;
        if (identityHashMap == null || qrcVar == null) {
            return;
        }
        identityHashMap.put(qrcVar, new int[]{length, spannableStringBuilder.length()});
    }

    public final void n(qrc qrcVar, SpannableStringBuilder spannableStringBuilder, int i, CharacterStyle characterStyle) {
        int length = spannableStringBuilder.length();
        m(qrcVar, spannableStringBuilder, i);
        if (spannableStringBuilder.length() > length) {
            T(characterStyle, spannableStringBuilder, length, spannableStringBuilder.length());
        }
    }

    public final SpannableStringBuilder o(qrc qrcVar, int i, IdentityHashMap identityHashMap) {
        IdentityHashMap identityHashMap2 = this.Y;
        this.Y = identityHashMap;
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            m(qrcVar, spannableStringBuilder, i);
            return spannableStringBuilder;
        } finally {
            this.Y = identityHashMap2;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = this.g;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            ((wj9) arrayList.get(i)).q(arrayList2);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((pj7) arrayList2.get(i2)).getClass();
        }
        return arrayList2;
    }

    public final int r(int i, tb2 tb2Var) {
        ArrayList arrayList = this.g;
        if (i >= 0 && i < arrayList.size() && tb2Var != null && (this.s || this.u)) {
            float max = Math.max(0.0f, Math.min(1.0f, tb2Var.N1));
            wj9 wj9Var = (wj9) arrayList.get(i);
            return Math.round(pm.V1(wj9Var.U, wj9Var.S, max));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            wj9 wj9Var2 = (wj9) arrayList.get(i3);
            boolean S = wj9Var2.S();
            if (i3 == i) {
                return i2;
            }
            if (S) {
                i2 = ((tb2Var == null || !(this.s || this.u)) ? wj9Var2.J() : pm.Y1(Math.max(0.0f, Math.min(1.0f, tb2Var.N1)), wj9Var2.V, wj9Var2.T)) + i2;
            }
        }
        return this.A;
    }

    public final dsb s(long j) {
        prc prcVar = this.c;
        if (prcVar == null) {
            return null;
        }
        ArrayList<dsb> arrayList = prcVar.documents;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            dsb dsbVar = arrayList.get(i);
            i++;
            dsb dsbVar2 = dsbVar;
            if (dsbVar2.id == j) {
                return dsbVar2;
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
        prc prcVar = this.c;
        if (prcVar == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = prcVar.photos;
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
        wj9 wj9Var;
        int i4;
        String str;
        al9 al9Var = this;
        ArrayList arrayList = al9Var.n;
        if (arrayList.isEmpty() || (max = Math.max(i, i2)) <= (min = Math.min(i, i2))) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        int i6 = -1;
        while (i5 < arrayList.size()) {
            Layout a = ((ote) arrayList.get(i5)).a();
            if (a != null && a.getText() != null) {
                CharSequence text = a.getText();
                ArrayList arrayList4 = al9Var.o;
                int intValue = i5 < arrayList4.size() ? ((Integer) arrayList4.get(i5)).intValue() : 0;
                int length = text.length() + intValue;
                int max2 = Math.max(min, intValue);
                int min2 = Math.min(max, length);
                if (min2 > max2) {
                    ArrayList arrayList5 = al9Var.p;
                    int intValue2 = i5 < arrayList5.size() ? ((Integer) arrayList5.get(i5)).intValue() : -1;
                    if (intValue2 >= 0) {
                        ArrayList arrayList6 = al9Var.g;
                        if (intValue2 < arrayList6.size()) {
                            wj9Var = (wj9) arrayList6.get(intValue2);
                            String str2 = "";
                            if (wj9Var instanceof pk9) {
                                ArrayList O = al9Var.O(intValue2);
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
                                    int i10 = !(wj9Var instanceof qk9) ? ((qk9) wj9Var).h0 : -1;
                                    boolean z = !(wj9Var instanceof sk9) && ((sk9) wj9Var).d0 == arrayList.get(i5);
                                    i4 = wj9Var == null ? wj9Var.w : 0;
                                    if (i4 > 0 || i10 >= 0) {
                                        d(sb, arrayList3);
                                        if (!(wj9Var instanceof kk9)) {
                                            SpannableStringBuilder Z = Z(text.subSequence(i8, i9));
                                            String str3 = ((kk9) wj9Var).v0;
                                            StringBuilder sb2 = new StringBuilder();
                                            j8i.g(sb2, Z);
                                            String sb3 = sb2.toString();
                                            if (!sb3.isEmpty()) {
                                                StringBuilder sb4 = new StringBuilder();
                                                if (TextUtils.isEmpty(str3)) {
                                                    sb4.append("<pre>");
                                                } else {
                                                    sb4.append("<pre language=\"");
                                                    sb4.append(j8i.s(str3));
                                                    sb4.append("\">");
                                                }
                                                str2 = b50.k(sb4, sb3, "</pre>");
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
                                        boolean z2 = wj9Var.x;
                                        while (true) {
                                            str = "</ul>";
                                            if (arrayList3.size() <= i4) {
                                                break;
                                            }
                                            if (((Boolean) vd4.o(1, arrayList3)).booleanValue()) {
                                                str = "</ol>";
                                            }
                                            sb.append(str);
                                        }
                                        while (arrayList3.size() < i4) {
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        if (!arrayList3.isEmpty() && ((Boolean) b50.g(1, arrayList3)).booleanValue() != z2) {
                                            sb.append(((Boolean) vd4.o(1, arrayList3)).booleanValue() ? "</ol>" : "</ul>");
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        sb.append("<li");
                                        if (wj9Var.y) {
                                            sb.append(" data-checkbox=\"1\"");
                                            if (wj9Var.H) {
                                                sb.append(" data-checked=\"1\"");
                                            }
                                        }
                                        sb.append('>');
                                        SpannableStringBuilder Z2 = Z(text.subSequence(i8, i9));
                                        StringBuilder sb5 = new StringBuilder();
                                        j8i.g(sb5, Z2);
                                        sb.append(sb5.toString());
                                        sb.append("</li>");
                                    }
                                }
                                d(sb, arrayList3);
                                Y(sb, arrayList2, O);
                                int i82 = max2 - intValue;
                                int i92 = min2 - intValue;
                                if (!(wj9Var instanceof qk9)) {
                                }
                                if (wj9Var instanceof sk9) {
                                }
                                if (wj9Var == null) {
                                }
                                if (i4 > 0) {
                                }
                                d(sb, arrayList3);
                                if (!(wj9Var instanceof kk9)) {
                                }
                            } else if (intValue2 != i6) {
                                d(sb, arrayList3);
                                Y(sb, arrayList2, al9Var.O(intValue2));
                                kkc kkcVar = ((pk9) wj9Var).c0;
                                if (kkcVar != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    j8i.H(sb6, kkcVar);
                                    str2 = sb6.toString();
                                }
                                sb.append(str2);
                                i3 = min;
                                i6 = intValue2;
                            }
                            i5++;
                            al9Var = this;
                            min = i3;
                        }
                    }
                    wj9Var = null;
                    String str22 = "";
                    if (wj9Var instanceof pk9) {
                    }
                    i5++;
                    al9Var = this;
                    min = i3;
                }
            }
            i3 = min;
            i5++;
            al9Var = this;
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

    public al9(n57 n57Var, int i, al9 al9Var) {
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
        this.y = new wb9(null);
        this.z = new qg2((byte) 21);
        this.K = new RectF();
        this.b = n57Var;
        this.B = i;
        this.a = n57Var.K1;
        I(al9Var);
    }
}
