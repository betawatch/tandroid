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
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gs9 {
    public int A;
    public final int B;
    public int C;
    public nvb D;
    public qd2 E;
    public kd2 F;
    public z51 G;
    public Paint H;
    public hsb I;
    public lf6 J;
    public final RectF K;
    public boolean L;
    public int M;
    public float N;
    public boolean O;
    public gs9 P;
    public View Q;
    public zwa R;
    public int S;
    public int T;
    public zm U;
    public float V;
    public cr9 W;
    public int X;
    public IdentityHashMap Y;
    public final int a;
    public final k97 b;
    public TL_iv.RichMessage c;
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
    public nn7 r;
    public boolean s;
    public float t;
    public boolean u;
    public boolean v;
    public final TextPaint w;
    public final TextPaint x;
    public final ai9 y;
    public final uo3 z;

    public gs9(int i, int i2, nvb nvbVar) {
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
        this.y = new ai9(null);
        this.z = new uo3((byte) 8);
        this.K = new RectF();
        this.b = null;
        this.a = i;
        this.B = i2;
        this.D = nvbVar;
        this.M = fma.R0;
        this.N = ul.p;
        textPaint.setTextSize(ul.M(r6));
        textPaint2.setTextSize(ul.M(this.M));
    }

    public static float J(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return 1000.0f / Math.max(1.0E-4f, f);
    }

    public static String M(TL_iv.pageBlockOrderedList pageblockorderedlist, TL_iv.PageListOrderedItem pageListOrderedItem, int i) {
        if (!TextUtils.isEmpty(pageListOrderedItem.num)) {
            boolean endsWith = pageListOrderedItem.num.endsWith(".");
            String str = pageListOrderedItem.num;
            return endsWith ? str : xg4.o(str, ".");
        }
        if (TLObject.hasFlag(pageListOrderedItem.flags, 8)) {
            return to9.l(new StringBuilder(), pageListOrderedItem.value, ".");
        }
        if (!TLObject.hasFlag(pageblockorderedlist.flags, 1)) {
            return (i + 1) + ".";
        }
        StringBuilder sb = new StringBuilder();
        int i2 = pageblockorderedlist.start;
        if (pageblockorderedlist.reversed) {
            i = -i;
        }
        sb.append(i2 + i);
        sb.append(".");
        return sb.toString();
    }

    public static boolean N(int i, ArrayList arrayList) {
        return i > 0 && (arrayList.get(i - 1) instanceof TL_iv.pageBlockParagraph);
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
            arrayList.add((zq9) arrayList2.get(arrayList.size()));
        }
    }

    public static SpannableStringBuilder Z(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (ds9 ds9Var : (ds9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ds9.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(ds9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(ds9Var);
            if (spanEnd > spanStart) {
                int i = ds9Var.b;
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
                    jub jubVar = new jub();
                    jubVar.a = i2;
                    spannableStringBuilder.setSpan(new kub(jubVar, 0), spanStart, spanEnd, 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static void a(StringBuilder sb, CharSequence charSequence, int i, int i2, boolean z) {
        if (i2 > i) {
            SpannableStringBuilder Z = Z(charSequence.subSequence(i, i2));
            StringBuilder sb2 = new StringBuilder();
            vp9.g(sb2, Z);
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
            sb.append(((Boolean) xg4.l(1, arrayList)).booleanValue() ? "</ol>" : "</ul>");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0530, code lost:
    
        if (r12[r5] > r12[r14]) goto L153;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c97[] e(float[] fArr) {
        c97 c97Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        int length = fArr.length;
        c97[] c97VarArr = new c97[length];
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
                c97 c97Var2 = new c97();
                c97VarArr[i7] = c97Var2;
                c97Var2.g = f4;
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
            int M = ul.M(120.0f);
            float M2 = ul.M(120.0f);
            Point point = ul.q;
            int min = (int) (M2 / (Math.min(point.x, point.y) / 1000.0f));
            int M3 = (int) (ul.M(40.0f) / (Math.min(point.x, point.y) / 1000.0f));
            float f6 = 814.0f;
            float M4 = ul.M(100.0f) / 814.0f;
            if (length == 1) {
                c97VarArr[0].a(Math.round(Math.min(1000.0f / r0.g, 407.0f)) / 814.0f, 0, 0, 0, 0, 1000, 15);
                return c97VarArr;
            }
            int i8 = 2;
            int i9 = 1;
            int i10 = 3;
            if (!z && (length == 2 || length == 3 || length == 4)) {
                if (length == 2) {
                    c97 c97Var3 = c97VarArr[0];
                    c97 c97Var4 = c97VarArr[1];
                    String sb2 = sb.toString();
                    if (sb2.equals("ww") && f5 > 1.7199017f) {
                        if (c97Var3.g - c97Var4.g < 0.2f) {
                            float round = Math.round(Math.min(1000.0f / r7, Math.min(1000.0f / r11, 407.0f))) / 814.0f;
                            c97Var3.a(round, 0, 0, 0, 0, 1000, 7);
                            c97Var4.a(round, 0, 0, 1, 1, 1000, 11);
                            return c97VarArr;
                        }
                    }
                    if (sb2.equals("ww") || sb2.equals("qq")) {
                        float round2 = Math.round(Math.min(500.0f / c97Var3.g, Math.min(500.0f / c97Var4.g, 814.0f))) / 814.0f;
                        c97Var3.a(round2, 0, 0, 0, 0, 500, 13);
                        c97Var4.a(round2, 1, 1, 0, 0, 500, 14);
                        return c97VarArr;
                    }
                    float f7 = c97Var3.g;
                    int max = (int) Math.max(400.0f, Math.round((1000.0f / f7) / ((1.0f / c97Var4.g) + (1.0f / f7))));
                    int i11 = 1000 - max;
                    if (i11 < min) {
                        max -= min - i11;
                    } else {
                        min = i11;
                    }
                    float min2 = Math.min(814.0f, Math.round(Math.min(min / c97Var3.g, max / c97Var4.g))) / 814.0f;
                    c97Var3.a(min2, 0, 0, 0, 0, min, 13);
                    c97Var4.a(min2, 1, 1, 0, 0, max, 14);
                    return c97VarArr;
                }
                if (length == 3) {
                    c97 c97Var5 = c97VarArr[0];
                    c97 c97Var6 = c97VarArr[1];
                    c97 c97Var7 = c97VarArr[2];
                    if (sb.charAt(0) != 'n') {
                        float round3 = Math.round(Math.min(1000.0f / c97Var5.g, 537.24005f)) / 814.0f;
                        c97Var5.a(round3, 0, 1, 0, 0, 1000, 7);
                        float min3 = Math.min(814.0f - round3, Math.round(Math.min(500.0f / c97Var6.g, 500.0f / c97Var7.g))) / 814.0f;
                        float f8 = min3 < M4 ? M4 : min3;
                        c97Var6.a(f8, 0, 0, 1, 1, 500, 9);
                        c97Var7.a(f8, 1, 1, 1, 1, 500, 10);
                        return c97VarArr;
                    }
                    float f9 = c97Var6.g;
                    float min4 = Math.min(407.0f, Math.round((f9 * 1000.0f) / (c97Var7.g + f9)));
                    int max2 = (int) Math.max(min, Math.min(500.0f, Math.round(Math.min(c97Var7.g * min4, c97Var6.g * r4))));
                    c97Var5.a(1.0f, 0, 0, 0, 1, Math.round(Math.min((c97Var5.g * 814.0f) + M3, 1000 - max2)), 13);
                    c97Var6.a((814.0f - min4) / 814.0f, 1, 1, 0, 0, max2, 6);
                    c97Var7.a(min4 / 814.0f, 1, 1, 1, 1, max2, 10);
                    return c97VarArr;
                }
                c97 c97Var8 = c97VarArr[0];
                c97 c97Var9 = c97VarArr[1];
                c97 c97Var10 = c97VarArr[2];
                c97 c97Var11 = c97VarArr[3];
                if (sb.charAt(0) != 'w') {
                    int max3 = Math.max(min, Math.round(814.0f / ((1.0f / c97Var11.g) + ((1.0f / c97Var10.g) + (1.0f / c97Var9.g)))));
                    float f10 = M;
                    float f11 = max3;
                    float min5 = Math.min(0.33f, Math.max(f10, f11 / c97Var9.g) / 814.0f);
                    float min6 = Math.min(0.33f, Math.max(f10, f11 / c97Var10.g) / 814.0f);
                    float f12 = (1.0f - min5) - min6;
                    c97Var8.a(min5 + min6 + f12, 0, 0, 0, 2, Math.round(Math.min((c97Var8.g * 814.0f) + M3, 1000 - max3)), 13);
                    c97Var9.a(min5, 1, 1, 0, 0, max3, 6);
                    c97Var10.a(min6, 1, 1, 1, 1, max3, 2);
                    c97Var11.a(f12, 1, 1, 2, 2, max3, 10);
                    return c97VarArr;
                }
                float round4 = Math.round(Math.min(1000.0f / c97Var8.g, 537.24005f)) / 814.0f;
                c97Var8.a(round4, 0, 2, 0, 0, 1000, 7);
                float round5 = Math.round(1000.0f / ((c97Var9.g + c97Var10.g) + c97Var11.g));
                float f13 = min;
                int max4 = (int) Math.max(f13, Math.min(400.0f, c97Var9.g * round5));
                int max5 = (int) Math.max(Math.max(f13, 330.0f), c97Var11.g * round5);
                int i12 = (1000 - max4) - max5;
                if (i12 < ul.M(58.0f)) {
                    int M5 = ul.M(58.0f) - i12;
                    i12 = ul.M(58.0f);
                    int i13 = M5 / 2;
                    max4 -= i13;
                    max5 -= M5 - i13;
                }
                int i14 = max4;
                float min7 = Math.min(814.0f - round4, round5) / 814.0f;
                float f14 = min7 < M4 ? M4 : min7;
                c97Var9.a(f14, 0, 0, 1, 1, i14, 9);
                c97Var10.a(f14, 1, 1, 1, 1, i12, 8);
                c97Var11.a(f14, 2, 2, 1, 1, max5, 10);
                return c97VarArr;
            }
            float[] fArr2 = new float[length];
            for (int i15 = 0; i15 < length; i15++) {
                float f15 = c97VarArr[i15].g;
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
                    c97VarArr[i40].a(0.4f, 0, 0, i41, i40, 1000, 3);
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
                    c97 c97Var12 = null;
                    int i45 = i42;
                    int i46 = i32;
                    int i47 = 1000;
                    while (i46 < i44) {
                        int i48 = (int) (fArr2[i45] * f21);
                        int i49 = i47 - i48;
                        c97 c97Var13 = c97VarArr[i45];
                        int i50 = i43 == 0 ? 4 : i32;
                        if (i43 == iArr2.length - 1) {
                            i50 |= 8;
                        }
                        if (i46 == 0) {
                            i50 |= 1;
                        }
                        if (i46 == i44 - 1) {
                            i50 |= 2;
                            c97Var = c97Var13;
                        } else {
                            c97Var = c97Var12;
                        }
                        c97Var13.a(Math.max(M4, f21 / f16), i46, i46, i43, i43, i48, i50);
                        i45++;
                        i46++;
                        i47 = i49;
                        c97Var12 = c97Var;
                    }
                    if (c97Var12 != null) {
                        c97Var12.e += i47;
                        c97Var12.i += i47;
                    }
                    i43++;
                    i42 = i45;
                }
            }
        }
        return c97VarArr;
    }

    public static int q(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockHeading1) {
            return 1;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading2) {
            return 2;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading3) {
            return 3;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading4) {
            return 4;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading5) {
            return 5;
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading6) {
            return 6;
        }
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks)) {
            return 9;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return 12;
        }
        return pageBlock instanceof TL_iv.pageBlockFooter ? 7 : 0;
    }

    public static String w(TL_iv.RichText richText) {
        StringBuilder sb = new StringBuilder();
        x(richText, sb);
        return sb.toString();
    }

    public static void x(TL_iv.RichText richText, StringBuilder sb) {
        if (richText instanceof TL_iv.textPlain) {
            sb.append(((TL_iv.textPlain) richText).text);
            return;
        }
        if (richText instanceof TL_iv.textDiff) {
            TL_iv.textDiff textdiff = (TL_iv.textDiff) richText;
            if (!mt9.j(textdiff.text)) {
                x(textdiff.text, sb);
                return;
            } else {
                if (mt9.j(textdiff.old_text)) {
                    return;
                }
                x(textdiff.old_text, sb);
                return;
            }
        }
        if (richText instanceof TL_iv.textConcat) {
            for (int i = 0; i < richText.texts.size(); i++) {
                x(richText.texts.get(i), sb);
            }
            return;
        }
        TL_iv.RichText richText2 = richText.text;
        if (richText2 != null) {
            x(richText2, sb);
        }
    }

    public static jub y(int i) {
        jub jubVar = new jub();
        jubVar.a = i;
        return jubVar;
    }

    public static boolean z(TLRPC.PeerColor peerColor) {
        return (peerColor instanceof TLRPC.TL_peerColorCollectible) || ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 1) != 0);
    }

    public final boolean A() {
        qd2 qd2Var = this.E;
        return qd2Var != null && qd2Var.jb > 0;
    }

    public final boolean B() {
        qm qmVar;
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.n;
                if (i >= arrayList.size()) {
                    break;
                }
                dub dubVar = (dub) arrayList.get(i);
                if ((dubVar instanceof fs9) && (qmVar = ((fs9) dubVar).F) != null && !qmVar.a.isEmpty()) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final boolean C() {
        k97 k97Var = this.b;
        return (k97Var == null || !k97Var.Q2() || k97Var.P3()) ? false : true;
    }

    public final boolean D() {
        k97 k97Var = this.b;
        return k97Var != null && k97Var.P3();
    }

    public final boolean E() {
        nn7 nn7Var = this.r;
        return nn7Var == null || !nn7Var.h;
    }

    public final boolean F() {
        qd2 qd2Var = this.E;
        return qd2Var != null && qd2Var.J2();
    }

    public final boolean G() {
        dub[] M;
        cr9 cr9Var = this.W;
        if (cr9Var != null && (M = cr9Var.M()) != null) {
            for (dub dubVar : M) {
                if (dubVar instanceof fs9) {
                    fs9 fs9Var = (fs9) dubVar;
                    if (fs9Var.N != null || fs9Var.R != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean H() {
        TL_iv.RichMessage richMessage = this.c;
        return richMessage != null && richMessage.rtl;
    }

    public final void I(gs9 gs9Var) {
        String str;
        String str2;
        TL_iv.pageBlockGroup pageblockgroup;
        boolean z;
        int i = 0;
        this.A = 0;
        this.C = 0;
        View view = this.Q;
        ArrayList arrayList = this.g;
        if (view != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                cr9 cr9Var = (cr9) arrayList.get(i2);
                View view2 = cr9Var.Y;
                if (view2 != null && view2 == view) {
                    cr9Var.W();
                    CheckBoxBase checkBoxBase = cr9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    cr9Var.Y = null;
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
        this.M = fma.R0;
        this.N = ul.p;
        this.w.setTextSize(ul.M(fma.R0));
        this.x.setTextSize(ul.M(fma.R0));
        this.d = false;
        this.c = null;
        k97 k97Var = this.b;
        if (k97Var == null || k97Var.k == null || k97Var.E0() == null) {
            return;
        }
        TL_iv.RichMessage E0 = k97Var.E0();
        this.c = E0;
        this.d = E0.part;
        this.P = gs9Var;
        ArrayList arrayList2 = new ArrayList(this.c.blocks.size());
        ArrayList arrayList3 = new ArrayList(this.c.blocks.size());
        for (int i3 = 0; i3 < this.c.blocks.size(); i3++) {
            TL_iv.PageBlock pageBlock = this.c.blocks.get(i3);
            if (pageBlock instanceof TL_iv.pageBlockGroup) {
                TL_iv.pageBlockGroup pageblockgroup2 = (TL_iv.pageBlockGroup) pageBlock;
                ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(pageblockgroup2.blocks);
                if (unwrap != null) {
                    for (int i4 = 0; i4 < unwrap.size(); i4++) {
                        arrayList2.add(unwrap.get(i4));
                        arrayList3.add(pageblockgroup2);
                    }
                }
            } else {
                arrayList2.add(pageBlock);
                arrayList3.add(null);
            }
        }
        HashMap hashMap = new HashMap();
        int i5 = 0;
        TL_iv.pageBlockGroup pageblockgroup3 = null;
        String str3 = null;
        String str4 = "after:";
        while (i5 < arrayList2.size()) {
            TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) arrayList2.get(i5);
            TL_iv.pageBlockGroup pageblockgroup4 = (TL_iv.pageBlockGroup) arrayList3.get(i5);
            if (pageblockgroup4 != pageblockgroup3 || i5 == 0) {
                if (pageblockgroup4 == null || pageblockgroup4.id == null) {
                    str = str4;
                } else {
                    String str5 = "group:" + pageblockgroup4.id;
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
                pageblockgroup = pageblockgroup4;
            } else {
                pageblockgroup = pageblockgroup3;
                str2 = str4;
            }
            int size = arrayList.size();
            String str6 = str3;
            cr9 j = j(pageBlock2, 0, new Rect(), 0, N(i5, arrayList2));
            for (int i6 = size; i6 < arrayList.size(); i6++) {
                ((cr9) arrayList.get(i6)).M = str6;
                ((cr9) arrayList.get(i6)).N = pageblockgroup4 != null && pageblockgroup4.no_animate;
            }
            if ((j instanceof wr9) && (((z = pageBlock2 instanceof TL_iv.pageBlockParagraph)) || o.H(pageBlock2))) {
                wr9 wr9Var = (wr9) j;
                wr9Var.k0((i5 == 0 && z) ? 0 : wr9Var.c0, i5 == arrayList2.size() + (-1) ? 0 : wr9Var.d0);
            }
            i5++;
            str3 = str6;
            pageblockgroup3 = pageblockgroup;
            str4 = str2;
            i = 0;
        }
        int i7 = 0;
        while (i7 < arrayList.size()) {
            cr9 cr9Var2 = (cr9) arrayList.get(i7);
            if ((cr9Var2 instanceof wr9) && cr9Var2.w > 0) {
                int i8 = i7 + 1;
                ((wr9) cr9Var2).k0(ul.M(i7 > 0 && ((cr9) arrayList.get(i7 + (-1))).w > 0 ? 3.0f : 6.0f), ul.M(i8 < arrayList.size() && ((cr9) arrayList.get(i8)).w > 0 ? 3.0f : 6.0f));
            }
            i7++;
        }
        this.P = null;
        if (this.r != null) {
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                ((cr9) arrayList.get(i9)).L = this.r;
            }
            this.r.k(p());
        }
        if (view != null) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                ((cr9) arrayList.get(i10)).o(view);
            }
        }
        P();
        W();
    }

    public final boolean K(TL_iv.RichMessage richMessage, int i) {
        return (this.c == richMessage && this.M == fma.R0 && Math.abs(this.N - ul.p) <= 0.1f && i == this.B) ? false : true;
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
        if (X && (arrayList.get(0) instanceof nt9)) {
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
                                z51 z51Var = this.G;
                                if (z51Var != null) {
                                    z51Var.c(true);
                                    return true;
                                }
                                return true;
                            }
                        } else if (this.L) {
                            if (actionMasked == 2) {
                                if (!rectF.contains(x, y)) {
                                    z51 z51Var2 = this.G;
                                    if (z51Var2 != null) {
                                        z51Var2.c(false);
                                    }
                                    this.L = false;
                                    return true;
                                }
                            } else if (actionMasked == 1 || actionMasked == 3) {
                                z51 z51Var3 = this.G;
                                if (z51Var3 != null) {
                                    z51Var3.c(false);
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
                            cr9 cr9Var = (cr9) arrayList.get(i2);
                            if (cr9Var.T()) {
                                int J = cr9Var.J();
                                float f2 = i3;
                                if (y2 < f2 || y2 >= i3 + J) {
                                    i3 += J;
                                } else {
                                    motionEvent.offsetLocation(0.0f, -i3);
                                    boolean g0 = cr9Var.g0(motionEvent);
                                    motionEvent.offsetLocation(0.0f, f2);
                                    if (g0) {
                                        this.W = cr9Var;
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
                zq9 zq9Var = (zq9) obj;
                if (i >= zq9Var.a && i <= zq9Var.b) {
                    arrayList.add(zq9Var);
                }
            }
            Collections.sort(arrayList, new ir7((byte) 17));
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
            this.C = Math.max(this.C, ((cr9) arrayList.get(i)).L());
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            cr9 cr9Var = (cr9) arrayList.get(i2);
            if (cr9Var instanceof vr9) {
                vr9 vr9Var = (vr9) cr9Var;
                int i3 = this.C;
                int i4 = vr9Var.h0;
                int i5 = vr9Var.g0;
                Rect rect = vr9Var.b;
                int max = Math.max(i4, Math.min(i5, Math.max(0, (i3 - rect.left) - rect.right)));
                vr9Var.i0 = max;
                rqb rqbVar = vr9Var.a0;
                rqbVar.setRenderWidth(max);
                vr9Var.j0 = rqbVar.getRenderHeight();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            cr9 cr9Var2 = (cr9) arrayList.get(i7);
            boolean T = cr9Var2.T();
            cr9Var2.P = i6;
            cr9Var2.Q = 0;
            cr9Var2.T = T;
            Rect rect2 = cr9Var2.b;
            cr9Var2.a0(rect2.left, rect2.top + i6, i7);
            if (T) {
                dub[] M = cr9Var2.M();
                if (M != null) {
                    for (dub dubVar : M) {
                        if (dubVar != null && dubVar.a() != null) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            arrayList3.add(Integer.valueOf(sb.length()));
                            arrayList4.add(Integer.valueOf(i7));
                            arrayList2.add(dubVar);
                            CharSequence text = dubVar.a().getText();
                            if (text != null) {
                                sb.append(text);
                            }
                        }
                    }
                }
                int J = cr9Var2.J();
                cr9Var2.Q = J;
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
            cr9 cr9Var = (cr9) arrayList.get(i3);
            if (cr9Var instanceof ir9) {
                ir9 ir9Var = (ir9) cr9Var;
                fs9 fs9Var = ir9Var.a0;
                fs9Var.c = (ul.M(53.0f) + (ir9Var.V - ir9Var.a.S)) - fs9Var.f;
            }
            i3++;
        }
    }

    public final void S(qd2 qd2Var, kd2 kd2Var) {
        this.E = qd2Var;
        this.F = kd2Var;
    }

    public final void T(CharacterStyle characterStyle, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (!(characterStyle instanceof ds9)) {
            spannableStringBuilder.setSpan(characterStyle, i, i2, 33);
            return;
        }
        int i3 = ((ds9) characterStyle).b;
        ds9[] ds9VarArr = (ds9[]) spannableStringBuilder.getSpans(i, i2, ds9.class);
        if (ds9VarArr == null || ds9VarArr.length <= 0) {
            U(spannableStringBuilder, i, i2, i3);
            return;
        }
        Arrays.sort(ds9VarArr, Comparator$-CC.comparingInt(new ap1(spannableStringBuilder, (byte) 2)));
        for (int i4 = 0; i4 < ds9VarArr.length; i4++) {
            int spanStart = spannableStringBuilder.getSpanStart(ds9VarArr[i4]);
            int spanEnd = spannableStringBuilder.getSpanEnd(ds9VarArr[i4]);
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
            spannableStringBuilder.setSpan(new ds9(this, i3, ((URLSpan[]) spannableStringBuilder.getSpans(i, nextSpanTransition, URLSpan.class)).length > 0), i, nextSpanTransition, 33);
            i = nextSpanTransition;
        }
    }

    public final void V(nn7 nn7Var) {
        this.r = nn7Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            ((cr9) arrayList.get(i)).L = nn7Var;
            arrayList.get(i);
            ((cr9) arrayList.get(i)).getClass();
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
            ((cr9) arrayList.get(i)).e0();
            i++;
        }
    }

    public final boolean X() {
        ArrayList arrayList = this.g;
        if (arrayList.isEmpty()) {
            return false;
        }
        cr9 cr9Var = (cr9) arrayList.get(0);
        return (cr9Var instanceof pr9) || (cr9Var instanceof bs9) || (cr9Var instanceof hr9) || (cr9Var instanceof tr9) || (cr9Var instanceof nt9);
    }

    public final void a0(int i) {
        fs9 fs9Var;
        View view;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 >= arrayList.size()) {
                return;
            }
            dub dubVar = (dub) arrayList.get(i2);
            if ((dubVar instanceof fs9) && (view = (fs9Var = (fs9) dubVar).T) != null) {
                um.release(view, fs9Var.F);
                fs9Var.F = null;
                fs9Var.F = um.update(i, fs9Var.T, fs9Var.a.v && !fs9Var.w, (qm) null, fs9Var.b);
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
            ((cr9) arrayList.get(i)).o(view);
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00df, code lost:
    
        if (z(r11.color) != false) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TLRPC.Chat chat, TLRPC.User user) {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.PeerColor peerColor;
        this.y.a(this.b, user, chat, this.D, 1);
        k97 k97Var = this.b;
        if (k97Var == null || k97Var.P3() || k97Var.Q5()) {
            return;
        }
        boolean z = true;
        if (k97Var.e1 < 0 && k97Var.g1 == null && (!k97Var.r4() || (peerColor = k97Var.Z0) == null || peerColor.color == -1)) {
            TLRPC.Message message = k97Var.k;
            int i = this.a;
            if (message != null && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                long n = ai3.n(peer);
                z = n >= 0 ? false : false;
            } else if (ai3.B(k97.B0(message)) || k97Var.q3()) {
                if (user != null) {
                }
            } else {
                if (k97Var.o3() && chat != null) {
                    if (chat.signature_profiles) {
                        long a1 = k97Var.a1();
                        if (a1 < 0) {
                        }
                    } else {
                        z = z(chat.color);
                    }
                }
            }
        }
        if (z) {
            return;
        }
        nvb nvbVar = this.D;
        this.y.p(svb.w0(svb.Di, this.D), nvbVar != null ? nvbVar.b() : svb.I.o());
    }

    public final void f(View view) {
        View view2 = this.Q;
        if (view2 != view || view2 == null) {
            return;
        }
        zwa zwaVar = this.R;
        if (zwaVar != null) {
            zwaVar.b(view);
            this.R = null;
        }
        this.Q = null;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                break;
            }
            cr9 cr9Var = (cr9) arrayList.get(i);
            View view3 = cr9Var.Y;
            if (view3 != null && view3 == view) {
                cr9Var.W();
                CheckBoxBase checkBoxBase = cr9Var.r;
                if (checkBoxBase != null) {
                    checkBoxBase.l = false;
                }
                cr9Var.Y = null;
            }
            i++;
        }
        if (view == this.E) {
            this.E = null;
            this.F = null;
        }
    }

    public final void g(Canvas canvas, int i, int i2, xd2 xd2Var) {
        float f;
        float f2;
        gs9 gs9Var;
        xd2 xd2Var2;
        kd2 kd2Var;
        R(i, i2);
        this.w.linkColor = svb.w0(D() ? svb.Yc : svb.Xc, this.D);
        boolean z = this.d;
        int min = Math.min(this.A, ul.M(900.0f));
        if (z) {
            canvas.saveLayerAlpha(-i, 0.0f, this.C + i2, min, yt7.d4, 31);
        }
        qd2 qd2Var = this.E;
        boolean z2 = qd2Var != null && qd2Var.Gc > 0;
        if (z2) {
            float f3 = qd2Var.Ec - qd2Var.t0;
            f2 = qd2Var.Gc + f3;
            f = f3;
            xd2Var2 = xd2Var;
            gs9Var = this;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            gs9Var = this;
            xd2Var2 = xd2Var;
        }
        gs9Var.h(canvas, xd2Var2, z2, f, f2);
        if (z) {
            RectF rectF = ul.P;
            rectF.set(-i, min - ul.M(32.0f), this.C + i2, min);
            this.z.r(canvas, rectF, 3, 1.0f);
            canvas.restore();
            int w0 = svb.w0(D() ? svb.Ob : svb.Bd, this.D);
            if (this.I == null) {
                this.I = new hsb(fg6.M0(2131745012, null), 16.0f, ul.o());
            }
            z51 z51Var = this.G;
            if (z51Var == null) {
                this.G = new z51(this.Q, 1.5f, 2.0f);
            } else {
                View view = z51Var.a;
                View view2 = this.Q;
                if (view != view2) {
                    z51Var.a = view2;
                }
            }
            Paint paint = this.H;
            if (paint == null) {
                paint = new Paint(1);
                this.H = paint;
            }
            paint.setColor(svb.r1(0.1f, w0));
            float M = ul.M(42.0f);
            float f4 = this.I.c;
            float M2 = ((this.C + this.S) + this.T) - ul.M(24.0f);
            int i3 = this.C;
            float f5 = (((i3 + r13) + this.T) / 2.0f) - this.S;
            float M3 = ul.M(4.0f) + min;
            float f6 = M2 / 2.0f;
            RectF rectF2 = this.K;
            rectF2.set(f5 - f6, M3, f5 + f6, M + M3);
            qd2 qd2Var2 = this.E;
            boolean z3 = (qd2Var2 == null || (kd2Var = this.F) == null || !kd2Var.n1(qd2Var2, 7)) ? false : true;
            lf6 lf6Var = this.J;
            if (lf6Var != null && !z3 && !lf6Var.c() && !this.J.d()) {
                this.J.a();
            }
            lf6 lf6Var2 = this.J;
            if (lf6Var2 == null) {
                if (z3) {
                    lf6 lf6Var3 = new lf6();
                    this.J = lf6Var3;
                    lf6Var3.x.setStrokeWidth(ul.M(1.25f));
                    this.J.D = true;
                }
            } else if (z3 && (lf6Var2.c() || this.J.d())) {
                lf6 lf6Var4 = this.J;
                lf6Var4.b = -1L;
                lf6Var4.c = -1L;
            }
            lf6 lf6Var5 = this.J;
            if (lf6Var5 != null) {
                lf6Var5.g(svb.r1(0.1f, w0), svb.r1(0.3f, w0), svb.r1(0.3f, w0), svb.r1(1.2f, w0));
            }
            float a = this.G.a(0.075f);
            boolean z4 = a != 1.0f;
            if (z4) {
                canvas.save();
                canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            }
            canvas.drawRoundRect(rectF2, ul.M(8.0f), ul.M(8.0f), this.H);
            lf6 lf6Var6 = this.J;
            if (lf6Var6 != null && !lf6Var6.c()) {
                this.J.e(rectF2);
                this.J.j(8.0f);
                this.J.draw(canvas);
                View view3 = this.Q;
                if (view3 != null) {
                    view3.invalidate();
                }
            }
            this.I.c(rectF2.centerX() - (f4 / 2.0f), rectF2.centerY(), 1.0f, w0, canvas);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final void h(Canvas canvas, xd2 xd2Var, boolean z, float f, float f2) {
        View view;
        float f3;
        float f4;
        Canvas canvas2;
        ir9 ir9Var;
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
                zq9 zq9Var = (zq9) arrayList.get(i4);
                int r = r(zq9Var.a, xd2Var);
                int i6 = zq9Var.b;
                ArrayList arrayList2 = this.g;
                float f10 = 4.0f;
                if (i6 < 0 || i6 >= arrayList2.size() || xd2Var == null || !(this.s || this.u)) {
                    int i7 = i3;
                    int i8 = i7;
                    while (true) {
                        if (i7 >= arrayList2.size()) {
                            i2 = this.A;
                            break;
                        }
                        cr9 cr9Var = (cr9) arrayList2.get(i7);
                        boolean T = cr9Var.T();
                        Rect rect = cr9Var.b;
                        if (T) {
                            float f11 = f10;
                            int J2 = ((xd2Var == null || !(this.s || this.u)) ? cr9Var.J() : ul.W1(Math.max(f8, Math.min(1.0f, xd2Var.L1)), cr9Var.S, cr9Var.Q)) + i8;
                            if (i7 != i6 || rect.bottom <= ul.M(f11)) {
                                f7 = f11;
                            } else {
                                f7 = f11;
                                J2 = to9.f(f7, rect.bottom, J2);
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
                    float max = Math.max(f8, Math.min(1.0f, xd2Var.L1));
                    cr9 cr9Var2 = (cr9) arrayList2.get(i6);
                    int d = f10.d(4.0f, cr9Var2.b.bottom, i3);
                    float f12 = (cr9Var2.R + cr9Var2.S) - (cr9Var2.U ? d : i3);
                    float f13 = cr9Var2.P + cr9Var2.Q;
                    if (!cr9Var2.T) {
                        d = i3;
                    }
                    i2 = Math.round(ul.T1(f12, f13 - d, max));
                }
                int i9 = zq9Var.b;
                ArrayList arrayList3 = this.g;
                float f14 = 1.0f;
                for (int i10 = zq9Var.a; i10 < Math.min(i9 + 1, arrayList3.size()); i10++) {
                    cr9 cr9Var3 = (cr9) arrayList3.get(i10);
                    if (cr9Var3.T()) {
                        f14 *= cr9Var3.A();
                    }
                }
                int M = ul.M(3.0f) * zq9Var.d;
                int i11 = zq9Var.e + M;
                int i12 = M + zq9Var.f;
                if (i2 - r > i11 + i12) {
                    r += i11;
                    i2 -= i12;
                }
                RectF rectF = ul.P;
                rectF.set(zq9Var.c, r, this.C - ul.M(zq9Var.d * 12), i2);
                canvas3.save();
                canvas3.scale(f14, f14, rectF.centerX(), rectF.centerY());
                float floor = (float) Math.floor(fma.T0 / 3.0f);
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
            cr9 cr9Var4 = (cr9) this.g.get(i13);
            if ((cr9Var4 instanceof rr9) && (cr9Var4.T || cr9Var4.U)) {
                rr9 rr9Var = (rr9) cr9Var4;
                int r2 = rr9Var.Z.r();
                fs9 fs9Var = rr9Var.a0;
                int max2 = Math.max(r2, fs9Var != null ? fs9Var.r() : 0);
                if (max2 > 0) {
                    boolean z2 = xd2Var != null && (this.s || this.u);
                    float max3 = z2 ? Math.max(0.0f, Math.min(f9, xd2Var.L1)) : f9;
                    float T1 = z2 ? ul.T1(rr9Var.U ? f9 : 0.0f, rr9Var.T ? f9 : 0.0f, max3) : rr9Var.T ? f9 : 0.0f;
                    if (T1 > 0.0f) {
                        float f15 = ((this.C + this.T) - this.S) / 2.0f;
                        float f16 = max2 / 2.0f;
                        float M2 = (f15 - f16) - ul.M(30.0f);
                        float M3 = f15 + f16 + ul.M(30.0f);
                        if (z2) {
                            f6 = ul.T1(rr9Var.R, rr9Var.P, max3);
                            J = ul.W1(max3, rr9Var.S, rr9Var.Q);
                        } else {
                            f6 = rr9Var.P;
                            J = rr9Var.J();
                        }
                        float M4 = ul.M(8.0f) + f6;
                        float M5 = (f6 + J) - ul.M(8.0f);
                        if (M5 > M4) {
                            RectF rectF2 = ul.P;
                            rectF2.set(M2, M4, M3, M5);
                            float floor2 = (float) Math.floor(fma.T0 / 2.0f);
                            this.y.d(canvas3, rectF2, floor2, floor2, floor2, T1, false, false);
                            Drawable drawable = this.i;
                            if (drawable == null) {
                                drawable = a.b.getDrawable(R.drawable.mini_quote).mutate();
                                this.i = drawable;
                            }
                            drawable.setColorFilter(this.y.h(), PorterDuff.Mode.SRC_IN);
                            this.i.setAlpha((int) (T1 * 255.0f));
                            int intrinsicWidth = this.i.getIntrinsicWidth();
                            int intrinsicHeight = this.i.getIntrinsicHeight();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i14 = (int) M2;
                            int i15 = (int) M4;
                            i = i13;
                            this.i.setBounds(ul.M(8.0f) + i14, ul.M(7.0f) + i15, to9.w(8.0f, i14, intrinsicWidth), to9.w(7.0f, i15, intrinsicHeight));
                            canvas3.scale(-1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i16 = (int) M3;
                            int i17 = (int) M5;
                            this.i.setBounds(ez6.x(8.0f, i16, intrinsicWidth), ez6.x(7.0f, i17, intrinsicHeight), i16 - ul.M(8.0f), i17 - ul.M(7.0f));
                            canvas3.scale(1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            this.i.setAlpha(yt7.d4);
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
        k97 k97Var = this.b;
        boolean z3 = this.O || (k97Var != null && qh7.s1(this.a).l4.A(k97Var));
        if (z3 || this.U != null) {
            zm zmVar = this.U;
            if (zmVar == null) {
                zm zmVar2 = new zm(0L, 350L, n63.h);
                this.U = zmVar2;
                zmVar = zmVar2;
            }
            float e = zmVar.e(false, z3 ? 1.0f : 0.0f);
            this.V = e;
            if (e > 0.0f && (view = this.Q) != null) {
                view.invalidate();
            }
        } else {
            this.V = 0.0f;
        }
        if (xd2Var == null || !(this.s || this.u)) {
            f3 = 1.0f;
            f4 = 1.0f;
        } else {
            f3 = 1.0f;
            f4 = Math.max(0.0f, Math.min(1.0f, xd2Var.L1));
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
                cr9 cr9Var5 = (cr9) arrayList4.get(i18);
                if (cr9Var5 instanceof ir9) {
                    ir9 ir9Var2 = (ir9) cr9Var5;
                    ir9Var2.g0 = ul.T1(ir9Var2.R, ir9Var2.P, f4) + ir9Var2.J();
                    int i19 = i18 + 1;
                    while (true) {
                        if (i19 >= arrayList4.size()) {
                            f5 = Float.MAX_VALUE;
                            break;
                        }
                        cr9 cr9Var6 = (cr9) arrayList4.get(i19);
                        do {
                            cr9Var6 = cr9Var6.O;
                            if (cr9Var6 == null) {
                                f5 = ul.T1(((cr9) arrayList4.get(i19)).R, ((cr9) arrayList4.get(i19)).P, f4);
                                break;
                            }
                        } while (cr9Var6 != ir9Var2);
                        i19++;
                    }
                    ir9Var2.h0 = f5;
                }
            }
        }
        ArrayList arrayList5 = this.g;
        for (int i20 = 0; i20 < arrayList5.size(); i20++) {
            cr9 cr9Var7 = (cr9) arrayList5.get(i20);
            if (cr9Var7 instanceof xr9) {
                xr9 xr9Var = (xr9) cr9Var7;
                xr9Var.l0 = ul.T1(xr9Var.k0 ? 1.0f : 0.0f, xr9Var.j0 ? 1.0f : 0.0f, f4);
                xr9Var.m0 = ul.W1(f4, xr9Var.S, xr9Var.Q);
            }
        }
        int i21 = 0;
        while (i21 < this.g.size()) {
            cr9 cr9Var8 = (cr9) this.g.get(i21);
            if (cr9Var8.T || cr9Var8.U) {
                float T12 = ul.T1(cr9Var8.R, cr9Var8.P, f4);
                boolean z7 = cr9Var8 instanceof jr9;
                float T13 = z7 ? 1.0f : ul.T1(cr9Var8.U ? 1.0f : 0.0f, cr9Var8.T ? 1.0f : 0.0f, f4);
                if (T13 > 0.0f) {
                    int J3 = cr9Var8.J();
                    if (!z5 || (J3 + T12 > f && T12 < f2)) {
                        canvas3.save();
                        if (z6 && (ir9Var = cr9Var8.O) != null && !z7) {
                            float f17 = -3.4028235E38f;
                            float f18 = Float.MAX_VALUE;
                            for (ir9Var = cr9Var8.O; ir9Var != null; ir9Var = ir9Var.O) {
                                f17 = Math.max(f17, ir9Var.g0);
                                f18 = Math.min(f18, ir9Var.h0);
                            }
                            if (f18 <= f17) {
                                canvas3.restore();
                            } else {
                                canvas3.clipRect(-this.S, f17, this.C + this.T, f18);
                            }
                        }
                        canvas3.translate(0.0f, T12);
                        if (T13 < 1.0f) {
                            canvas2 = canvas3;
                            int saveLayerAlpha = canvas2.saveLayerAlpha(-this.S, 0.0f, this.C + this.T, J3, (int) (T13 * 255.0f), 31);
                            cr9Var8.u(canvas2);
                            canvas2.restoreToCount(saveLayerAlpha);
                        } else {
                            canvas2 = canvas3;
                            cr9Var8.u(canvas2);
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
        if (!E()) {
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            cr9 cr9Var = (cr9) arrayList.get(i);
            if (cr9Var.T) {
                canvas.save();
                canvas.translate(0.0f, cr9Var.P);
                cr9Var.t(canvas, colorFilter);
                canvas.restore();
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v121 */
    /* JADX WARN: Type inference failed for: r0v69, types: [wr9, xr9] */
    /* JADX WARN: Type inference failed for: r0v96, types: [int] */
    public final cr9 j(TL_iv.PageBlock pageBlock, int i, Rect rect, int i2, boolean z) {
        int i3;
        TLRPC.Document s;
        TL_iv.pageBlockBlockquote pageblockblockquote;
        sr9 sr9Var;
        int i4;
        int i5;
        int i6;
        gs9 gs9Var;
        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks;
        cr9 cr9Var;
        TL_iv.PageBlock pageBlock2;
        gs9 gs9Var2;
        boolean N;
        gs9 gs9Var3 = this;
        Rect rect2 = rect;
        int i7 = rect2.left + rect2.right;
        int i8 = gs9Var3.B;
        if (i7 < i8) {
            boolean z2 = false;
            int i9 = 0;
            if (pageBlock instanceof TL_iv.pageBlockGroup) {
                ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(((TL_iv.pageBlockGroup) pageBlock).blocks);
                if (unwrap != null) {
                    cr9 cr9Var2 = null;
                    while (i9 < unwrap.size()) {
                        TL_iv.PageBlock pageBlock3 = unwrap.get(i9);
                        if (i9 == 0) {
                            gs9 gs9Var4 = gs9Var3;
                            pageBlock2 = pageBlock3;
                            gs9Var2 = gs9Var4;
                            N = z;
                        } else {
                            gs9 gs9Var5 = gs9Var3;
                            pageBlock2 = pageBlock3;
                            gs9Var2 = gs9Var5;
                            N = N(i9, unwrap);
                        }
                        cr9 j = gs9Var2.j(pageBlock2, i, rect2, i2, N);
                        gs9 gs9Var6 = gs9Var2;
                        if (j != null) {
                            cr9Var2 = j;
                        }
                        i9++;
                        gs9Var3 = gs9Var6;
                        rect2 = rect;
                    }
                    return cr9Var2;
                }
            } else {
                int i10 = i2;
                boolean z3 = pageBlock instanceof TL_iv.pageBlockThinking;
                ArrayList arrayList = gs9Var3.g;
                if (z3) {
                    zr9 zr9Var = new zr9(gs9Var3, new Rect(), i8, gs9Var3.l(pageBlock.text, 0));
                    arrayList.add(zr9Var);
                    return zr9Var;
                }
                if (o.H(pageBlock) || (pageBlock instanceof TL_iv.pageBlockFooter) || (pageBlock instanceof TL_iv.pageBlockParagraph)) {
                    boolean H = o.H(pageBlock);
                    wr9 wr9Var = new wr9(gs9Var3, rect, i8, gs9Var3.l(pageBlock.text, Q(i10, q(pageBlock))));
                    if (H) {
                        wr9Var.k0(ul.M(10.0f), ul.M(6.0f));
                    } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        wr9Var.k0(z ? 0 : ul.M(6.0f), ul.M(6.0f));
                    }
                    wr9Var.G = pageBlock instanceof TL_iv.pageBlockHeading1 ? 2131754015 : pageBlock instanceof TL_iv.pageBlockHeading2 ? 2131754014 : pageBlock instanceof TL_iv.pageBlockHeading3 ? 2131754013 : pageBlock instanceof TL_iv.pageBlockHeading4 ? 2131754012 : pageBlock instanceof TL_iv.pageBlockHeading5 ? 2131754011 : pageBlock instanceof TL_iv.pageBlockHeading6 ? 2131754010 : pageBlock instanceof TL_iv.pageBlockFooter ? 2131754017 : 0;
                    arrayList.add(wr9Var);
                    return wr9Var;
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                    gs9 gs9Var7 = gs9Var3.P;
                    if (gs9Var7 != null) {
                        ArrayList arrayList2 = gs9Var7.g;
                        int size = arrayList2.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList2.get(i11);
                            i11++;
                            cr9 cr9Var3 = (cr9) obj;
                            if (qr9.class.isInstance(cr9Var3) && (cr9Var3 instanceof qr9)) {
                                String str = ((qr9) cr9Var3).q0;
                                String w = w(pageBlock.text);
                                if ((str == null || str.length() > w.length() || w.length() <= 0) ? false : w.startsWith(str)) {
                                    cr9Var = (cr9) qr9.class.cast(cr9Var3);
                                    break;
                                }
                            }
                        }
                    }
                    cr9Var = null;
                    qr9 qr9Var = new qr9(gs9Var3, rect, gs9Var3.B, pageblockpreformatted, (qr9) cr9Var);
                    qr9Var.G = 2131754040;
                    arrayList.add(qr9Var);
                    return qr9Var;
                }
                gs9 gs9Var8 = gs9Var3;
                boolean z4 = pageBlock instanceof TL_iv.pageBlockList;
                TextPaint textPaint = gs9Var8.x;
                if (!z4) {
                    gs9 gs9Var9 = gs9Var8;
                    boolean z5 = true;
                    if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                        TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                        int i12 = i + 1;
                        textPaint.setTextSize(ul.M(fma.R0));
                        new TextPaint(textPaint).setTypeface(ul.o());
                        int M = ul.M(16.0f);
                        for (int i13 = 0; i13 < pageblockorderedlist.items.size(); i13++) {
                            M = Math.max(M, ul.M(8.0f) + ((int) Math.ceil(r1.measureText(M(pageblockorderedlist, r12, i13)))) + (pageblockorderedlist.items.get(i13).checkbox ? ul.M(26.0f) : 0));
                        }
                        Rect rect3 = new Rect(rect);
                        if (gs9Var9.H()) {
                            rect3.right += M;
                        } else {
                            rect3.left += M;
                        }
                        int i14 = 0;
                        while (i14 < pageblockorderedlist.items.size()) {
                            TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i14);
                            if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemText) {
                                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = (TL_iv.TL_pageListOrderedItemText) pageListOrderedItem;
                                wr9 wr9Var2 = new wr9(gs9Var9, new Rect(rect3), i8, gs9Var9.l(tL_pageListOrderedItemText.text, i10));
                                wr9Var2.n = M;
                                wr9Var2.d0(M(pageblockorderedlist, tL_pageListOrderedItemText, i14));
                                if (tL_pageListOrderedItemText.checkbox) {
                                    wr9Var2.c0(tL_pageListOrderedItemText, tL_pageListOrderedItemText.checked);
                                }
                                boolean z6 = tL_pageListOrderedItemText.checkbox;
                                boolean z7 = tL_pageListOrderedItemText.checked;
                                wr9Var2.w = i12;
                                wr9Var2.x = z5;
                                wr9Var2.y = z6;
                                wr9Var2.E = z7;
                                arrayList.add(wr9Var2);
                            } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                                TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = (TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem;
                                if (!tL_pageListOrderedItemBlocks.blocks.isEmpty()) {
                                    boolean z8 = false;
                                    int i15 = 0;
                                    while (i15 < tL_pageListOrderedItemBlocks.blocks.size()) {
                                        gs9 gs9Var10 = gs9Var9;
                                        int i16 = i12;
                                        cr9 j2 = gs9Var10.j(tL_pageListOrderedItemBlocks.blocks.get(i15), i16, new Rect(rect3), i10, N(i15, tL_pageListOrderedItemBlocks.blocks));
                                        gs9Var9 = gs9Var10;
                                        i12 = i16;
                                        int i17 = i10;
                                        if (j2 != null && !z8) {
                                            j2.n = M;
                                            if (tL_pageListOrderedItemBlocks.checkbox) {
                                                j2.c0(tL_pageListOrderedItemBlocks, tL_pageListOrderedItemBlocks.checked);
                                            }
                                            j2.d0(M(pageblockorderedlist, tL_pageListOrderedItemBlocks, i14));
                                            if (tL_pageListOrderedItemBlocks.checkbox) {
                                                j2.c0(tL_pageListOrderedItemBlocks, tL_pageListOrderedItemBlocks.checked);
                                            }
                                            boolean z9 = tL_pageListOrderedItemBlocks.checkbox;
                                            boolean z10 = tL_pageListOrderedItemBlocks.checked;
                                            j2.w = i12;
                                            j2.x = true;
                                            j2.y = z9;
                                            j2.E = z10;
                                            z8 = true;
                                        }
                                        i15++;
                                        i10 = i17;
                                    }
                                    i5 = i10;
                                    int size2 = arrayList.size();
                                    for (int size3 = arrayList.size(); size3 < size2; size3++) {
                                        cr9 cr9Var4 = (cr9) arrayList.get(size3);
                                        if (cr9Var4.w == 0) {
                                            cr9Var4.w = i12;
                                            cr9Var4.x = true;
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
                    boolean z11 = pageBlock instanceof TL_iv.pageBlockBlockquote;
                    ArrayList arrayList3 = gs9Var9.h;
                    if (z11) {
                        int i19 = rect.left;
                        int size4 = arrayList.size();
                        TL_iv.pageBlockBlockquote pageblockblockquote2 = (TL_iv.pageBlockBlockquote) pageBlock;
                        SpannableStringBuilder l = gs9Var9.l(pageBlock.text, Q(i18, q(pageBlock)));
                        TL_iv.RichText richText = pageblockblockquote2.caption;
                        SpannableStringBuilder l2 = (richText == null || TextUtils.isEmpty(w(richText))) ? null : gs9Var9.l(pageblockblockquote2.caption, Q(i18, 11));
                        if (pageblockblockquote2.collapsed) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
                            if (l2 != null) {
                                spannableStringBuilder.append('\n');
                                i4 = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) l2);
                            } else {
                                i4 = -1;
                            }
                            int i20 = i4;
                            ?? xr9Var = new xr9(gs9Var9, new Rect(ul.M(12.0f) + rect.left, ul.M(4.0f) + rect.top, ul.M(20.0f) + rect.right, ul.M(4.0f) + rect.bottom), gs9Var9.B, pageblockblockquote2, spannableStringBuilder);
                            pageblockblockquote = pageblockblockquote2;
                            xr9Var.e0 = i20;
                            xr9Var.k0(ul.M(8.0f), ul.M(8.0f));
                            sr9Var = xr9Var;
                        } else {
                            pageblockblockquote = pageblockblockquote2;
                            sr9Var = new sr9(gs9Var9, new Rect(ul.M(12.0f) + rect.left, ul.M(12.0f) + rect.top, ul.M(12.0f) + rect.right, ul.M(14.0f) + rect.bottom), gs9Var9.B, l, l2, Layout.Alignment.ALIGN_NORMAL);
                        }
                        sr9Var.G = 2131753981;
                        arrayList.add(sr9Var);
                        arrayList3.add(new zq9(size4, arrayList.size() - 1, i19, i, ul.M(8.0f), pageblockblockquote.collapsed ? ul.M(8.0f) : 0));
                        return sr9Var;
                    }
                    ArrayList arrayList4 = arrayList;
                    if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        int i21 = rect.left;
                        int i22 = i + 1;
                        float f = 6.0f;
                        int size5 = arrayList4.size();
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        TL_iv.RichText richText2 = pageblockblockquoteblocks.caption;
                        boolean z12 = (richText2 == null || TextUtils.isEmpty(w(richText2))) ? false : true;
                        int i23 = 0;
                        while (i23 < pageblockblockquoteblocks.blocks.size()) {
                            float f2 = f;
                            ArrayList arrayList5 = arrayList4;
                            j(pageblockblockquoteblocks.blocks.get(i23), i22, new Rect(ul.M(12.0f) + rect.left, rect.top + (i23 == 0 ? ul.M(4.0f) : 0), ul.M(12.0f) + rect.right, rect.bottom + ((!(i23 == pageblockblockquoteblocks.blocks.size() + (-1)) || z12) ? 0 : ul.M(4.0f))), Q(i18, 9), N(i23, pageblockblockquoteblocks.blocks));
                            i23++;
                            i18 = i18;
                            arrayList4 = arrayList5;
                            f = f2;
                        }
                        int i24 = i18;
                        float f3 = f;
                        ArrayList arrayList6 = arrayList4;
                        if (arrayList6.size() > size5) {
                            ((cr9) arrayList6.get(size5)).F = 2131753981;
                        }
                        if (z12) {
                            wr9 wr9Var3 = new wr9(this, new Rect(ul.M(12.0f) + rect.left, rect.top, ul.M(12.0f) + rect.right, ul.M(f3) + rect.bottom), i8, new SpannableStringBuilder(l(pageblockblockquoteblocks.caption, Q(i24, 11))));
                            wr9Var3.e0 = 0;
                            wr9Var3.k0(ul.M(2.0f), 0);
                            arrayList6.add(wr9Var3);
                        }
                        arrayList3.add(new zq9(size5, arrayList6.size() - 1, i21, i, 0, 0));
                        return null;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                        SpannableStringBuilder l3 = l(pageBlock.text, Q(i18, q(pageBlock)));
                        TL_iv.RichText richText3 = pageblockpullquote.caption;
                        rr9 rr9Var = new rr9(this, new Rect(ul.M(30.0f) + rect.left, ul.M(16.0f) + rect.top, ul.M(30.0f) + rect.right, ul.M(16.0f) + rect.bottom), this.B, l3, (richText3 == null || TextUtils.isEmpty(w(richText3))) ? null : l(pageblockpullquote.caption, Q(i18, 11)), Layout.Alignment.ALIGN_CENTER);
                        rr9Var.G = 2131753982;
                        arrayList4.add(rr9Var);
                        return rr9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                        er9 er9Var = new er9(this, rect, i8, (TL_iv.pageBlockButtonRow) pageBlock);
                        er9Var.G = 2131754867;
                        arrayList4.add(er9Var);
                        return er9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockTable) {
                        try {
                            vr9 vr9Var = new vr9(this, rect, i8, (TL_iv.pageBlockTable) pageBlock);
                            vr9Var.G = 2131754850;
                            arrayList4.add(vr9Var);
                            return vr9Var;
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                    }
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        nr9 nr9Var = new nr9(this, rect, i8, (TL_iv.pageBlockMath) pageBlock);
                        arrayList4.add(nr9Var);
                        return nr9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockDivider) {
                        kr9 kr9Var = new kr9(this, rect, i8);
                        arrayList4.add(kr9Var);
                        return kr9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                        TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                        pr9 pr9Var = new pr9(this, rect, this.B, pageblockphoto, arrayList4.isEmpty());
                        arrayList4.add(pr9Var);
                        k(pageblockphoto.caption, rect, i18);
                        return pr9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockVideo) {
                        TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                        bs9 bs9Var = new bs9(this, rect, this.B, pageblockvideo, arrayList4.isEmpty());
                        arrayList4.add(bs9Var);
                        k(pageblockvideo.caption, rect, i18);
                        return bs9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockCollage) {
                        TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                        hr9 hr9Var = new hr9(this, rect, this.B, pageblockcollage, arrayList4.isEmpty());
                        arrayList4.add(hr9Var);
                        k(pageblockcollage.caption, rect, i18);
                        return hr9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                        tr9 tr9Var = new tr9(this, rect, this.B, pageblockslideshow, arrayList4.isEmpty());
                        arrayList4.add(tr9Var);
                        k(pageblockslideshow.caption, rect, i18);
                        return tr9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockMap) {
                        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                        mr9 mr9Var = new mr9(this, rect, i8, pageblockmap);
                        arrayList4.add(mr9Var);
                        k(pageblockmap.caption, rect, i18);
                        return mr9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockAudio) {
                        TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                        HashMap hashMap = this.m;
                        if (((k97) hashMap.get(pageblockaudio)) == null && (s = s(pageblockaudio.audio_id)) != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            int i25 = -Long.valueOf(pageblockaudio.audio_id).hashCode();
                            pageblockaudio.mid = i25;
                            tL_message.id = i25;
                            k97 k97Var = this.b;
                            tL_message.realId = k97Var.M1();
                            tL_message.dialog_id = k97.B0(k97Var.k);
                            TLRPC.Peer peer = k97Var.k.peer_id;
                            tL_message.peer_id = peer;
                            int i26 = this.a;
                            if (peer == null) {
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.peer_id = tL_peerUser;
                                tL_peerUser.user_id = uic.h(i26).e();
                            }
                            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                            tL_message.from_id = tL_peerUser2;
                            tL_peerUser2.user_id = uic.h(i26).e();
                            tL_message.date = (int) (System.currentTimeMillis() / 1000);
                            tL_message.message = "";
                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                            tL_message.media = tL_messageMediaDocument;
                            tL_messageMediaDocument.flags |= 3;
                            tL_messageMediaDocument.document = s;
                            tL_message.flags |= 768;
                            k97 k97Var2 = new k97(i26, tL_message, false, true);
                            this.l.add(k97Var2);
                            hashMap.put(pageblockaudio, k97Var2);
                        }
                        br9 br9Var = new br9(this, rect, i8, pageblockaudio);
                        arrayList4.add(br9Var);
                        k(pageblockaudio.caption, rect, i18);
                        return br9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockDocument) {
                        TL_iv.pageBlockDocument pageblockdocument = (TL_iv.pageBlockDocument) pageBlock;
                        lr9 lr9Var = new lr9(this, rect, i8, pageblockdocument);
                        arrayList4.add(lr9Var);
                        k(pageblockdocument.caption, rect, i18);
                        return lr9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockCover) {
                        return j(((TL_iv.pageBlockCover) pageBlock).cover, i, rect, i18, false);
                    }
                    if (pageBlock instanceof TL_iv.pageBlockAnchor) {
                        String str2 = ((TL_iv.pageBlockAnchor) pageBlock).name;
                        if (str2 == null) {
                            return null;
                        }
                        this.j.put(str2.toLowerCase(), Integer.valueOf(arrayList4.size()));
                        return null;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockEmbed) {
                        TL_iv.pageBlockEmbed pageblockembed = (TL_iv.pageBlockEmbed) pageBlock;
                        AtomicInteger atomicInteger = nt9.v0;
                        if (pageblockembed.html != null && z8d.m(pageblockembed.url)) {
                            if (z8d.m(pageblockembed.url)) {
                                String str3 = pageblockembed.url;
                                int k0 = i8 + (nt9.k0() << 1);
                                w8d w8dVar = z8d.m(str3) ? (w8d) z8d.a.get(str3) : null;
                                if (w8dVar != null && (i3 = w8dVar.e) != 0) {
                                    k0 = Math.min(k0, ul.M(Math.max(yt7.d3, i3)));
                                }
                                i8 = k0 - (nt9.k0() << 1);
                            }
                            nt9 nt9Var = new nt9(this, rect, i8, pageblockembed, arrayList4.isEmpty());
                            arrayList4.add(nt9Var);
                            k(pageblockembed.caption, rect, i18);
                            return nt9Var;
                        }
                    }
                    if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
                        int M2 = v1e.a(i18, 9) ? ul.M(6.0f) : i > 0 ? ul.M(4.0f) : 0;
                        as9 as9Var = new as9(this, new Rect((rect.left + M2) - ul.M(7.0f), Math.max(ul.M(14.0f), rect.top), (rect.right + M2) - ul.M(7.0f), Math.max(ul.M(14.0f), rect.bottom)), this.B, arrayList4.size(), i);
                        this.e.add(as9Var);
                        if (i == 0) {
                            this.f.add(as9Var);
                        }
                        arrayList4.add(as9Var);
                        return as9Var;
                    }
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        boolean z13 = j21.a;
                        return null;
                    }
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    ir9 ir9Var = new ir9(this, rect, this.B, pageblockdetails, l(pageblockdetails.title, i18 & (-17)));
                    arrayList4.add(ir9Var);
                    for (int i27 = 0; i27 < pageblockdetails.blocks.size(); i27++) {
                        j(pageblockdetails.blocks.get(i27), i + 1, rect, i18, N(i27, pageblockdetails.blocks));
                    }
                    arrayList4.add(new jr9(this, new Rect(rect.left, 0, rect.right, 0), i8));
                    for (int size6 = arrayList4.size(); size6 < arrayList4.size(); size6++) {
                        cr9 cr9Var5 = (cr9) arrayList4.get(size6);
                        if (cr9Var5.O == null) {
                            cr9Var5.O = ir9Var;
                        }
                    }
                    return ir9Var;
                }
                TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                int i28 = i + 1;
                textPaint.setTextSize(ul.M(fma.R0));
                int M3 = ul.M(16.0f);
                for (int i29 = 0; i29 < pageblocklist.items.size(); i29++) {
                    M3 = Math.max(M3, pageblocklist.items.get(i29).checkbox ? ul.M(26.0f) : ul.M(16.0f));
                }
                Rect rect4 = new Rect(rect);
                if (gs9Var8.H()) {
                    rect4.right += M3;
                } else {
                    rect4.left += M3;
                }
                int i30 = 0;
                while (i30 < pageblocklist.items.size()) {
                    TL_iv.PageListItem pageListItem = pageblocklist.items.get(i30);
                    String str4 = "•◦▪";
                    if (pageListItem instanceof TL_iv.TL_pageListItemText) {
                        TL_iv.TL_pageListItemText tL_pageListItemText = (TL_iv.TL_pageListItemText) pageListItem;
                        wr9 wr9Var4 = new wr9(gs9Var8, new Rect(rect4), i8, gs9Var8.l(tL_pageListItemText.text, i10));
                        wr9Var4.n = M3;
                        if (tL_pageListItemText.checkbox) {
                            wr9Var4.c0(tL_pageListItemText, tL_pageListItemText.checked);
                        } else {
                            wr9Var4.d0("•◦▪".charAt(i % 3) + "");
                        }
                        boolean z14 = tL_pageListItemText.checkbox;
                        boolean z15 = tL_pageListItemText.checked;
                        wr9Var4.w = i28;
                        wr9Var4.x = z2;
                        wr9Var4.y = z14;
                        wr9Var4.E = z15;
                        arrayList.add(wr9Var4);
                    } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks2 = (TL_iv.TL_pageListItemBlocks) pageListItem;
                        if (!tL_pageListItemBlocks2.blocks.isEmpty()) {
                            boolean z16 = z2;
                            char c = z16 ? 1 : 0;
                            ?? r0 = z16;
                            while (r0 < tL_pageListItemBlocks2.blocks.size()) {
                                String str5 = str4;
                                int i31 = r0;
                                cr9 j3 = j(tL_pageListItemBlocks2.blocks.get(r0), i28, new Rect(rect4), i10, N(r0, tL_pageListItemBlocks2.blocks));
                                int i32 = i28;
                                if (j3 == null || c != 0) {
                                    tL_pageListItemBlocks = tL_pageListItemBlocks2;
                                } else {
                                    j3.n = M3;
                                    if (tL_pageListItemBlocks2.checkbox) {
                                        j3.c0(tL_pageListItemBlocks2, tL_pageListItemBlocks2.checked);
                                    } else {
                                        j3.d0(str5.charAt(i % 3) + "");
                                    }
                                    boolean z17 = tL_pageListItemBlocks2.checkbox;
                                    boolean z18 = tL_pageListItemBlocks2.checked;
                                    j3.w = i32;
                                    tL_pageListItemBlocks = tL_pageListItemBlocks2;
                                    j3.x = false;
                                    j3.y = z17;
                                    j3.E = z18;
                                    c = 1;
                                }
                                i28 = i32;
                                r0 = i31 + 1;
                                gs9Var8 = this;
                                tL_pageListItemBlocks2 = tL_pageListItemBlocks;
                                str4 = str5;
                                c = c;
                            }
                            i6 = i28;
                            gs9Var = gs9Var8;
                            int size7 = arrayList.size();
                            for (int size8 = arrayList.size(); size8 < size7; size8++) {
                                cr9 cr9Var6 = (cr9) arrayList.get(size8);
                                if (cr9Var6.w == 0) {
                                    cr9Var6.w = i6;
                                    cr9Var6.x = false;
                                }
                            }
                            i30++;
                            gs9Var8 = gs9Var;
                            z2 = false;
                            i28 = i6;
                        }
                    }
                    i6 = i28;
                    gs9Var = gs9Var8;
                    i30++;
                    gs9Var8 = gs9Var;
                    z2 = false;
                    i28 = i6;
                }
            }
        }
        return null;
    }

    public final void k(TL_iv.PageCaption pageCaption, Rect rect, int i) {
        if (pageCaption != null) {
            TL_iv.RichText richText = pageCaption.text;
            boolean z = false;
            boolean z2 = (richText == null || (richText instanceof TL_iv.textEmpty)) ? false : true;
            TL_iv.RichText richText2 = pageCaption.credit;
            if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty)) {
                z = true;
            }
            if (z2 || z) {
                int Q = Q(i, 10);
                this.g.add(new gr9(this, rect, this.B, z2 ? l(pageCaption.text, Q) : null, z ? l(pageCaption.credit, Q) : null));
            }
        }
    }

    public final SpannableStringBuilder l(TL_iv.RichText richText, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 0) {
            m(richText, spannableStringBuilder, 0);
        } else {
            n(richText, spannableStringBuilder, i, new ds9(this, i, false));
        }
        if (richText != null && spannableStringBuilder.length() > 0) {
            spannableStringBuilder.setSpan(new ar9(richText, i), 0, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void m(TL_iv.RichText richText, SpannableStringBuilder spannableStringBuilder, int i) {
        Object size;
        int length = spannableStringBuilder.length();
        if (!(richText instanceof TL_iv.textEmpty)) {
            if (richText instanceof TL_iv.textPlain) {
                spannableStringBuilder.append(((TL_iv.textPlain) richText).text);
            } else {
                if (richText instanceof TL_iv.textDiff) {
                    TL_iv.textDiff textdiff = (TL_iv.textDiff) richText;
                    boolean j = mt9.j(textdiff.text);
                    boolean j2 = mt9.j(textdiff.old_text);
                    if (!j) {
                        TL_iv.RichText richText2 = textdiff.text;
                        if (j2) {
                            n(richText2, spannableStringBuilder, i, new kub(y(TLObject.FLAG_12), 0));
                        } else {
                            n(richText2, spannableStringBuilder, i, new lxa());
                        }
                    } else if (!j2) {
                        n(textdiff.old_text, spannableStringBuilder, i, new kub(y(TLObject.FLAG_13), 0));
                    }
                } else if (richText instanceof TL_iv.textBold) {
                    int i2 = i | 16;
                    n(richText.text, spannableStringBuilder, i2, new ds9(this, i2, false));
                } else if (richText instanceof TL_iv.textItalic) {
                    int i3 = i | 32;
                    n(richText.text, spannableStringBuilder, i3, new ds9(this, i3, false));
                } else if (richText instanceof TL_iv.textUnderline) {
                    int i4 = i | 64;
                    n(richText.text, spannableStringBuilder, i4, new ds9(this, i4, false));
                } else if (richText instanceof TL_iv.textStrike) {
                    int i5 = i | 128;
                    n(richText.text, spannableStringBuilder, i5, new ds9(this, i5, false));
                } else if (richText instanceof TL_iv.textFixed) {
                    int i6 = i | 256;
                    n(richText.text, spannableStringBuilder, i6, new ds9(this, i6, false));
                } else if (richText instanceof TL_iv.textUrl) {
                    n(richText.text, spannableStringBuilder, i, new egc(((TL_iv.textUrl) richText).url, y(1024)));
                } else if (richText instanceof TL_iv.textEmail) {
                    n(richText.text, spannableStringBuilder, i, new egc("mailto:" + ((TL_iv.textEmail) richText).email, y(1024)));
                } else if (richText instanceof TL_iv.textConcat) {
                    for (int i7 = 0; i7 < richText.texts.size(); i7++) {
                        m(richText.texts.get(i7), spannableStringBuilder, i);
                    }
                } else if (richText instanceof TL_iv.textSubscript) {
                    int i8 = i | 2048;
                    n(richText.text, spannableStringBuilder, i8, new ds9(this, i8, false));
                } else if (richText instanceof TL_iv.textSuperscript) {
                    int i9 = i | TLObject.FLAG_12;
                    n(richText.text, spannableStringBuilder, i9, new ds9(this, i9, false));
                } else if (richText instanceof TL_iv.textMarked) {
                    int i10 = i | TLObject.FLAG_13;
                    n(richText.text, spannableStringBuilder, i10, new ds9(this, i10, false));
                } else if (richText instanceof TL_iv.textPhone) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i11 = ud8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i11 = f10.i("+", i11);
                    }
                    n(richText.text, spannableStringBuilder, i, new egc(f10.i("tel:", i11), y(1024)));
                } else if (richText instanceof TL_iv.textAnchor) {
                    TL_iv.textAnchor textanchor = (TL_iv.textAnchor) richText;
                    String str = textanchor.name;
                    if (str != null) {
                        String lowerCase = str.toLowerCase();
                        if (textanchor.text instanceof TL_iv.textEmpty) {
                            HashMap hashMap = this.j;
                            if (!hashMap.containsKey(lowerCase)) {
                                hashMap.put(lowerCase, Integer.valueOf(this.g.size()));
                            }
                        } else {
                            this.k.put(lowerCase, textanchor);
                        }
                    }
                    TL_iv.RichText richText3 = richText.text;
                    String str2 = textanchor.name;
                    if (str2 != null) {
                        str2.toLowerCase();
                    }
                    n(richText3, spannableStringBuilder, i, new e87((byte) 3));
                } else if (richText instanceof TL_iv.textMath) {
                    TL_iv.textMath textmath = (TL_iv.textMath) richText;
                    if (textmath.bitmap == null && !textmath.tried) {
                        textmath.tried = true;
                        c46 a = c46.a(textmath.source, ul.M(this.M + 4), true);
                        if (a != null) {
                            textmath.w = a.b;
                            textmath.h = a.c;
                            textmath.depth = a.d;
                            textmath.bitmap = a.a;
                        }
                    }
                    if (textmath.bitmap != null) {
                        int length2 = spannableStringBuilder.length();
                        spannableStringBuilder.append(" ");
                        int length3 = spannableStringBuilder.length();
                        spannableStringBuilder.setSpan(new etb(null, textmath.bitmap, textmath.w, textmath.h, svb.w0(svb.G6, this.D), textmath.depth), length2, length3, 33);
                        String str3 = textmath.source;
                        if (str3 != null && !str3.isEmpty()) {
                            spannableStringBuilder.setSpan(new ytb(textmath.source), length2, length3, 33);
                        }
                    }
                } else if (richText instanceof TL_iv.textCustomEmoji) {
                    TL_iv.textCustomEmoji textcustomemoji = (TL_iv.textCustomEmoji) richText;
                    CharSequence charSequence = TextUtils.isEmpty(textcustomemoji.alt) ? "😀" : textcustomemoji.alt;
                    int length4 = spannableStringBuilder.length();
                    spannableStringBuilder.append(charSequence);
                    int length5 = spannableStringBuilder.length();
                    boolean a2 = v1e.a(i, 13);
                    int i12 = i & 15;
                    if (i12 < 1 || i12 > 6) {
                        size = new um(textcustomemoji.document_id, a2 ? 1.0f : 1.2f, (Paint.FontMetricsInt) null).setSize(ul.M(this.M + 4 + (a2 ? -2 : 4)));
                    } else {
                        TextPaint textPaint = new TextPaint(this.w);
                        new ds9(this, i, true).a(textPaint);
                        size = new um(textcustomemoji.document_id, 0.85f, textPaint.getFontMetricsInt());
                    }
                    spannableStringBuilder.setSpan(size, length4, length5, 33);
                } else if (richText instanceof TL_iv.textSpoiler) {
                    n(richText.text, spannableStringBuilder, i, new kub(y(256), 0));
                } else if (richText instanceof TL_iv.textMention) {
                    TLRPC.TL_messageEntityMention tL_messageEntityMention = new TLRPC.TL_messageEntityMention();
                    jub jubVar = new jub();
                    jubVar.d = tL_messageEntityMention;
                    n(richText.text, spannableStringBuilder, i, new cgc(w(richText), jubVar));
                } else if (richText instanceof TL_iv.textHashtag) {
                    TLRPC.TL_messageEntityHashtag tL_messageEntityHashtag = new TLRPC.TL_messageEntityHashtag();
                    jub jubVar2 = new jub();
                    jubVar2.d = tL_messageEntityHashtag;
                    n(richText.text, spannableStringBuilder, i, new cgc(w(richText), jubVar2));
                } else if (richText instanceof TL_iv.textBotCommand) {
                    n(richText.text, spannableStringBuilder, i, new zfc(w(richText), D() ? 1 : 0, null));
                } else if (richText instanceof TL_iv.textCashtag) {
                    TLRPC.TL_messageEntityCashtag tL_messageEntityCashtag = new TLRPC.TL_messageEntityCashtag();
                    jub jubVar3 = new jub();
                    jubVar3.d = tL_messageEntityCashtag;
                    n(richText.text, spannableStringBuilder, i, new cgc(w(richText), jubVar3));
                } else if (richText instanceof TL_iv.textAutoUrl) {
                    n(richText.text, spannableStringBuilder, i, new egc(w(richText), y(1024)));
                } else if (richText instanceof TL_iv.textAutoEmail) {
                    n(richText.text, spannableStringBuilder, i, new egc("mailto:".concat(w(richText)), y(1024)));
                } else if (richText instanceof TL_iv.textAutoPhone) {
                    String w = w(richText);
                    String i13 = ud8.i(w, false);
                    if (w.startsWith("+")) {
                        i13 = f10.i("+", i13);
                    }
                    n(richText.text, spannableStringBuilder, i, new egc(f10.i("tel:", i13), y(1024)));
                } else if (richText instanceof TL_iv.textTonAddress) {
                    n(richText.text, spannableStringBuilder, i, new cgc("tonaddress:".concat(w(richText)), (jub) null));
                } else if (richText instanceof TL_iv.textBankCard) {
                    n(richText.text, spannableStringBuilder, i, new cgc("card:".concat(w(richText)), (jub) null));
                } else if (richText instanceof TL_iv.textMentionName) {
                    n(richText.text, spannableStringBuilder, i, new fgc(String.valueOf(((TL_iv.textMentionName) richText).user_id), D() ? 1 : 0, null));
                } else if (richText instanceof TL_iv.textDate) {
                    TL_iv.textDate textdate = (TL_iv.textDate) richText;
                    TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                    tL_messageEntityFormattedDate.relative = textdate.relative;
                    tL_messageEntityFormattedDate.short_time = textdate.short_time;
                    tL_messageEntityFormattedDate.long_time = textdate.long_time;
                    tL_messageEntityFormattedDate.short_date = textdate.short_date;
                    tL_messageEntityFormattedDate.long_date = textdate.long_date;
                    tL_messageEntityFormattedDate.day_of_week = textdate.day_of_week;
                    tL_messageEntityFormattedDate.date = textdate.date;
                    int i14 = i | 512;
                    TL_iv.RichText richText4 = richText.text;
                    ds9 ds9Var = new ds9(this, i14, false);
                    rr4 rr4Var = new rr4(w(richText), null, tL_messageEntityFormattedDate);
                    int length6 = spannableStringBuilder.length();
                    m(richText4, spannableStringBuilder, i14);
                    if (spannableStringBuilder.length() > length6) {
                        T(ds9Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                        T(rr4Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                    }
                } else if (richText instanceof TL_iv.textButton) {
                    int length7 = spannableStringBuilder.length();
                    spannableStringBuilder.append("*");
                    fr9 fr9Var = new fr9(this, this.B, (TL_iv.textButton) richText, null);
                    fr9Var.d = 1.2f;
                    spannableStringBuilder.setSpan(fr9Var, length7, spannableStringBuilder.length(), 33);
                }
            }
        }
        IdentityHashMap identityHashMap = this.Y;
        if (identityHashMap == null || richText == null) {
            return;
        }
        identityHashMap.put(richText, new int[]{length, spannableStringBuilder.length()});
    }

    public final void n(TL_iv.RichText richText, SpannableStringBuilder spannableStringBuilder, int i, CharacterStyle characterStyle) {
        int length = spannableStringBuilder.length();
        m(richText, spannableStringBuilder, i);
        if (spannableStringBuilder.length() > length) {
            T(characterStyle, spannableStringBuilder, length, spannableStringBuilder.length());
        }
    }

    public final SpannableStringBuilder o(TL_iv.RichText richText, int i, IdentityHashMap identityHashMap) {
        IdentityHashMap identityHashMap2 = this.Y;
        this.Y = identityHashMap;
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            m(richText, spannableStringBuilder, i);
            return spannableStringBuilder;
        } finally {
            this.Y = identityHashMap2;
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = this.g;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            ((cr9) arrayList.get(i)).q(arrayList2);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ln7) arrayList2.get(i2)).getClass();
        }
        return arrayList2;
    }

    public final int r(int i, xd2 xd2Var) {
        ArrayList arrayList = this.g;
        if (i >= 0 && i < arrayList.size() && xd2Var != null && (this.s || this.u)) {
            float max = Math.max(0.0f, Math.min(1.0f, xd2Var.L1));
            cr9 cr9Var = (cr9) arrayList.get(i);
            return Math.round(ul.T1(cr9Var.R, cr9Var.P, max));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            cr9 cr9Var2 = (cr9) arrayList.get(i3);
            boolean T = cr9Var2.T();
            if (i3 == i) {
                return i2;
            }
            if (T) {
                i2 = ((xd2Var == null || !(this.s || this.u)) ? cr9Var2.J() : ul.W1(Math.max(0.0f, Math.min(1.0f, xd2Var.L1)), cr9Var2.S, cr9Var2.Q)) + i2;
            }
        }
        return this.A;
    }

    public final TLRPC.Document s(long j) {
        TL_iv.RichMessage richMessage = this.c;
        if (richMessage == null) {
            return null;
        }
        ArrayList<TLRPC.Document> arrayList = richMessage.documents;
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
        if (!this.d || this.A <= ul.M(900.0f)) {
            return this.A + (this.d ? ul.M(50.0f) : 0);
        }
        return ul.M(950.0f);
    }

    public final TLRPC.Photo u(long j) {
        TL_iv.RichMessage richMessage = this.c;
        if (richMessage == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = richMessage.photos;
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
        cr9 cr9Var;
        int i4;
        String str;
        gs9 gs9Var = this;
        ArrayList arrayList = gs9Var.n;
        if (arrayList.isEmpty() || (max = Math.max(i, i2)) <= (min = Math.min(i, i2))) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        int i6 = -1;
        while (i5 < arrayList.size()) {
            Layout a = ((dub) arrayList.get(i5)).a();
            if (a != null && a.getText() != null) {
                CharSequence text = a.getText();
                ArrayList arrayList4 = gs9Var.o;
                int intValue = i5 < arrayList4.size() ? ((Integer) arrayList4.get(i5)).intValue() : 0;
                int length = text.length() + intValue;
                int max2 = Math.max(min, intValue);
                int min2 = Math.min(max, length);
                if (min2 > max2) {
                    ArrayList arrayList5 = gs9Var.p;
                    int intValue2 = i5 < arrayList5.size() ? ((Integer) arrayList5.get(i5)).intValue() : -1;
                    if (intValue2 >= 0) {
                        ArrayList arrayList6 = gs9Var.g;
                        if (intValue2 < arrayList6.size()) {
                            cr9Var = (cr9) arrayList6.get(intValue2);
                            String str2 = "";
                            if (cr9Var instanceof vr9) {
                                ArrayList O = gs9Var.O(intValue2);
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
                                    int i10 = !(cr9Var instanceof wr9) ? ((wr9) cr9Var).e0 : -1;
                                    boolean z = !(cr9Var instanceof yr9) && ((yr9) cr9Var).a0 == arrayList.get(i5);
                                    i4 = cr9Var == null ? cr9Var.w : 0;
                                    if (i4 > 0 || i10 >= 0) {
                                        d(sb, arrayList3);
                                        if (!(cr9Var instanceof qr9)) {
                                            SpannableStringBuilder Z = Z(text.subSequence(i8, i9));
                                            String str3 = ((qr9) cr9Var).s0;
                                            StringBuilder sb2 = new StringBuilder();
                                            vp9.g(sb2, Z);
                                            String sb3 = sb2.toString();
                                            if (!sb3.isEmpty()) {
                                                StringBuilder sb4 = new StringBuilder();
                                                if (TextUtils.isEmpty(str3)) {
                                                    sb4.append("<pre>");
                                                } else {
                                                    sb4.append("<pre language=\"");
                                                    sb4.append(vp9.s(str3));
                                                    sb4.append("\">");
                                                }
                                                str2 = f10.k(sb4, sb3, "</pre>");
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
                                        boolean z2 = cr9Var.x;
                                        while (true) {
                                            str = "</ul>";
                                            if (arrayList3.size() <= i4) {
                                                break;
                                            }
                                            if (((Boolean) xg4.l(1, arrayList3)).booleanValue()) {
                                                str = "</ol>";
                                            }
                                            sb.append(str);
                                        }
                                        while (arrayList3.size() < i4) {
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        if (!arrayList3.isEmpty() && ((Boolean) f10.g(1, arrayList3)).booleanValue() != z2) {
                                            sb.append(((Boolean) xg4.l(1, arrayList3)).booleanValue() ? "</ol>" : "</ul>");
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        sb.append("<li");
                                        if (cr9Var.y) {
                                            sb.append(" data-checkbox=\"1\"");
                                            if (cr9Var.E) {
                                                sb.append(" data-checked=\"1\"");
                                            }
                                        }
                                        sb.append('>');
                                        SpannableStringBuilder Z2 = Z(text.subSequence(i8, i9));
                                        StringBuilder sb5 = new StringBuilder();
                                        vp9.g(sb5, Z2);
                                        sb.append(sb5.toString());
                                        sb.append("</li>");
                                    }
                                }
                                d(sb, arrayList3);
                                Y(sb, arrayList2, O);
                                int i82 = max2 - intValue;
                                int i92 = min2 - intValue;
                                if (!(cr9Var instanceof wr9)) {
                                }
                                if (cr9Var instanceof yr9) {
                                }
                                if (cr9Var == null) {
                                }
                                if (i4 > 0) {
                                }
                                d(sb, arrayList3);
                                if (!(cr9Var instanceof qr9)) {
                                }
                            } else if (intValue2 != i6) {
                                d(sb, arrayList3);
                                Y(sb, arrayList2, gs9Var.O(intValue2));
                                TL_iv.pageBlockTable pageblocktable = ((vr9) cr9Var).Z;
                                if (pageblocktable != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    vp9.H(sb6, pageblocktable);
                                    str2 = sb6.toString();
                                }
                                sb.append(str2);
                                i3 = min;
                                i6 = intValue2;
                            }
                            i5++;
                            gs9Var = this;
                            min = i3;
                        }
                    }
                    cr9Var = null;
                    String str22 = "";
                    if (cr9Var instanceof vr9) {
                    }
                    i5++;
                    gs9Var = this;
                    min = i3;
                }
            }
            i3 = min;
            i5++;
            gs9Var = this;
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

    public gs9(k97 k97Var, int i, gs9 gs9Var) {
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
        this.y = new ai9(null);
        this.z = new uo3((byte) 8);
        this.K = new RectF();
        this.b = k97Var;
        this.B = i;
        this.a = k97Var.K1;
        I(gs9Var);
    }
}
