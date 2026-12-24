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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class t2a {
    public int A;
    public final int B;
    public int C;
    public h8c D;
    public eg2 E;
    public xf2 F;
    public v71 G;
    public Paint H;
    public z4c I;
    public do6 J;
    public final RectF K;
    public boolean L;
    public int M;
    public float N;
    public boolean O;
    public t2a P;
    public View Q;
    public x8b R;
    public int S;
    public int T;
    public io U;
    public float V;
    public p1a W;
    public int X;
    public IdentityHashMap Y;
    public final int a;
    public final fi7 b;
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
    public pw7 r;
    public boolean s;
    public float t;
    public boolean u;
    public boolean v;
    public final TextPaint w;
    public final TextPaint x;
    public final ss9 y;
    public final b73 z;

    public t2a(int i, int i2, h8c h8cVar) {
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
        this.y = new ss9(null);
        this.z = new b73((byte) 13);
        this.K = new RectF();
        this.b = null;
        this.a = i;
        this.B = i2;
        this.D = h8cVar;
        this.M = yxa.S0;
        this.N = cn.p;
        textPaint.setTextSize(cn.M(r6));
        textPaint2.setTextSize(cn.M(this.M));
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
            return endsWith ? str : rl4.q(str, ".");
        }
        if (TLObject.hasFlag(pageListOrderedItem.flags, 8)) {
            return xyb.i(new StringBuilder(), pageListOrderedItem.value, ".");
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
            arrayList.add((m1a) arrayList2.get(arrayList.size()));
        }
    }

    public static SpannableStringBuilder Z(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (q2a q2aVar : (q2a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), q2a.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(q2aVar);
            int spanEnd = spannableStringBuilder.getSpanEnd(q2aVar);
            if (spanEnd > spanStart) {
                int i = q2aVar.b;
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
                    c7c c7cVar = new c7c();
                    c7cVar.a = i2;
                    spannableStringBuilder.setSpan(new d7c(c7cVar, 0), spanStart, spanEnd, 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static void a(StringBuilder sb, CharSequence charSequence, int i, int i2, boolean z) {
        if (i2 > i) {
            SpannableStringBuilder Z = Z(charSequence.subSequence(i, i2));
            StringBuilder sb2 = new StringBuilder();
            i0a.g(sb2, Z);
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
            sb.append(((Boolean) rl4.n(1, arrayList)).booleanValue() ? "</ol>" : "</ul>");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0530, code lost:
    
        if (r12[r5] > r12[r14]) goto L153;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xh7[] e(float[] fArr) {
        xh7 xh7Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        int length = fArr.length;
        xh7[] xh7VarArr = new xh7[length];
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
                xh7 xh7Var2 = new xh7();
                xh7VarArr[i7] = xh7Var2;
                xh7Var2.g = f4;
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
            int M = cn.M(120.0f);
            float M2 = cn.M(120.0f);
            Point point = cn.q;
            int min = (int) (M2 / (Math.min(point.x, point.y) / 1000.0f));
            int M3 = (int) (cn.M(40.0f) / (Math.min(point.x, point.y) / 1000.0f));
            float f6 = 814.0f;
            float M4 = cn.M(100.0f) / 814.0f;
            if (length == 1) {
                xh7VarArr[0].a(Math.round(Math.min(1000.0f / r0.g, 407.0f)) / 814.0f, 0, 0, 0, 0, 1000, 15);
                return xh7VarArr;
            }
            int i8 = 2;
            int i9 = 1;
            int i10 = 3;
            if (!z && (length == 2 || length == 3 || length == 4)) {
                if (length == 2) {
                    xh7 xh7Var3 = xh7VarArr[0];
                    xh7 xh7Var4 = xh7VarArr[1];
                    String sb2 = sb.toString();
                    if (sb2.equals("ww") && f5 > 1.7199017f) {
                        if (xh7Var3.g - xh7Var4.g < 0.2f) {
                            float round = Math.round(Math.min(1000.0f / r7, Math.min(1000.0f / r11, 407.0f))) / 814.0f;
                            xh7Var3.a(round, 0, 0, 0, 0, 1000, 7);
                            xh7Var4.a(round, 0, 0, 1, 1, 1000, 11);
                            return xh7VarArr;
                        }
                    }
                    if (sb2.equals("ww") || sb2.equals("qq")) {
                        float round2 = Math.round(Math.min(500.0f / xh7Var3.g, Math.min(500.0f / xh7Var4.g, 814.0f))) / 814.0f;
                        xh7Var3.a(round2, 0, 0, 0, 0, 500, 13);
                        xh7Var4.a(round2, 1, 1, 0, 0, 500, 14);
                        return xh7VarArr;
                    }
                    float f7 = xh7Var3.g;
                    int max = (int) Math.max(400.0f, Math.round((1000.0f / f7) / ((1.0f / xh7Var4.g) + (1.0f / f7))));
                    int i11 = 1000 - max;
                    if (i11 < min) {
                        max -= min - i11;
                    } else {
                        min = i11;
                    }
                    float min2 = Math.min(814.0f, Math.round(Math.min(min / xh7Var3.g, max / xh7Var4.g))) / 814.0f;
                    xh7Var3.a(min2, 0, 0, 0, 0, min, 13);
                    xh7Var4.a(min2, 1, 1, 0, 0, max, 14);
                    return xh7VarArr;
                }
                if (length == 3) {
                    xh7 xh7Var5 = xh7VarArr[0];
                    xh7 xh7Var6 = xh7VarArr[1];
                    xh7 xh7Var7 = xh7VarArr[2];
                    if (sb.charAt(0) != 'n') {
                        float round3 = Math.round(Math.min(1000.0f / xh7Var5.g, 537.24005f)) / 814.0f;
                        xh7Var5.a(round3, 0, 1, 0, 0, 1000, 7);
                        float min3 = Math.min(814.0f - round3, Math.round(Math.min(500.0f / xh7Var6.g, 500.0f / xh7Var7.g))) / 814.0f;
                        float f8 = min3 < M4 ? M4 : min3;
                        xh7Var6.a(f8, 0, 0, 1, 1, 500, 9);
                        xh7Var7.a(f8, 1, 1, 1, 1, 500, 10);
                        return xh7VarArr;
                    }
                    float f9 = xh7Var6.g;
                    float min4 = Math.min(407.0f, Math.round((f9 * 1000.0f) / (xh7Var7.g + f9)));
                    int max2 = (int) Math.max(min, Math.min(500.0f, Math.round(Math.min(xh7Var7.g * min4, xh7Var6.g * r4))));
                    xh7Var5.a(1.0f, 0, 0, 0, 1, Math.round(Math.min((xh7Var5.g * 814.0f) + M3, 1000 - max2)), 13);
                    xh7Var6.a((814.0f - min4) / 814.0f, 1, 1, 0, 0, max2, 6);
                    xh7Var7.a(min4 / 814.0f, 1, 1, 1, 1, max2, 10);
                    return xh7VarArr;
                }
                xh7 xh7Var8 = xh7VarArr[0];
                xh7 xh7Var9 = xh7VarArr[1];
                xh7 xh7Var10 = xh7VarArr[2];
                xh7 xh7Var11 = xh7VarArr[3];
                if (sb.charAt(0) != 'w') {
                    int max3 = Math.max(min, Math.round(814.0f / ((1.0f / xh7Var11.g) + ((1.0f / xh7Var10.g) + (1.0f / xh7Var9.g)))));
                    float f10 = M;
                    float f11 = max3;
                    float min5 = Math.min(0.33f, Math.max(f10, f11 / xh7Var9.g) / 814.0f);
                    float min6 = Math.min(0.33f, Math.max(f10, f11 / xh7Var10.g) / 814.0f);
                    float f12 = (1.0f - min5) - min6;
                    xh7Var8.a(min5 + min6 + f12, 0, 0, 0, 2, Math.round(Math.min((xh7Var8.g * 814.0f) + M3, 1000 - max3)), 13);
                    xh7Var9.a(min5, 1, 1, 0, 0, max3, 6);
                    xh7Var10.a(min6, 1, 1, 1, 1, max3, 2);
                    xh7Var11.a(f12, 1, 1, 2, 2, max3, 10);
                    return xh7VarArr;
                }
                float round4 = Math.round(Math.min(1000.0f / xh7Var8.g, 537.24005f)) / 814.0f;
                xh7Var8.a(round4, 0, 2, 0, 0, 1000, 7);
                float round5 = Math.round(1000.0f / ((xh7Var9.g + xh7Var10.g) + xh7Var11.g));
                float f13 = min;
                int max4 = (int) Math.max(f13, Math.min(400.0f, xh7Var9.g * round5));
                int max5 = (int) Math.max(Math.max(f13, 330.0f), xh7Var11.g * round5);
                int i12 = (1000 - max4) - max5;
                if (i12 < cn.M(58.0f)) {
                    int M5 = cn.M(58.0f) - i12;
                    i12 = cn.M(58.0f);
                    int i13 = M5 / 2;
                    max4 -= i13;
                    max5 -= M5 - i13;
                }
                int i14 = max4;
                float min7 = Math.min(814.0f - round4, round5) / 814.0f;
                float f14 = min7 < M4 ? M4 : min7;
                xh7Var9.a(f14, 0, 0, 1, 1, i14, 9);
                xh7Var10.a(f14, 1, 1, 1, 1, i12, 8);
                xh7Var11.a(f14, 2, 2, 1, 1, max5, 10);
                return xh7VarArr;
            }
            float[] fArr2 = new float[length];
            for (int i15 = 0; i15 < length; i15++) {
                float f15 = xh7VarArr[i15].g;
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
                    xh7VarArr[i40].a(0.4f, 0, 0, i41, i40, 1000, 3);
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
                    xh7 xh7Var12 = null;
                    int i45 = i42;
                    int i46 = i32;
                    int i47 = 1000;
                    while (i46 < i44) {
                        int i48 = (int) (fArr2[i45] * f21);
                        int i49 = i47 - i48;
                        xh7 xh7Var13 = xh7VarArr[i45];
                        int i50 = i43 == 0 ? 4 : i32;
                        if (i43 == iArr2.length - 1) {
                            i50 |= 8;
                        }
                        if (i46 == 0) {
                            i50 |= 1;
                        }
                        if (i46 == i44 - 1) {
                            i50 |= 2;
                            xh7Var = xh7Var13;
                        } else {
                            xh7Var = xh7Var12;
                        }
                        xh7Var13.a(Math.max(M4, f21 / f16), i46, i46, i43, i43, i48, i50);
                        i45++;
                        i46++;
                        i47 = i49;
                        xh7Var12 = xh7Var;
                    }
                    if (xh7Var12 != null) {
                        xh7Var12.e += i47;
                        xh7Var12.i += i47;
                    }
                    i43++;
                    i42 = i45;
                }
            }
        }
        return xh7VarArr;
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
            if (!y3a.j(textdiff.text)) {
                x(textdiff.text, sb);
                return;
            } else {
                if (y3a.j(textdiff.old_text)) {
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

    public static c7c y(int i) {
        c7c c7cVar = new c7c();
        c7cVar.a = i;
        return c7cVar;
    }

    public static boolean z(TLRPC.PeerColor peerColor) {
        return (peerColor instanceof TLRPC.TL_peerColorCollectible) || ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 1) != 0);
    }

    public final boolean A() {
        eg2 eg2Var = this.E;
        return eg2Var != null && eg2Var.tb > 0;
    }

    public final boolean B() {
        yn ynVar;
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.n;
                if (i >= arrayList.size()) {
                    break;
                }
                w6c w6cVar = (w6c) arrayList.get(i);
                if ((w6cVar instanceof s2a) && (ynVar = ((s2a) w6cVar).I) != null && !ynVar.a.isEmpty()) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final boolean C() {
        fi7 fi7Var = this.b;
        if (fi7Var == null) {
            return false;
        }
        fi7Var.getClass();
        return yxa.B0 && !fi7Var.a4();
    }

    public final boolean D() {
        fi7 fi7Var = this.b;
        return fi7Var != null && fi7Var.a4();
    }

    public final boolean E() {
        pw7 pw7Var = this.r;
        return pw7Var == null || !pw7Var.h;
    }

    public final boolean F() {
        eg2 eg2Var = this.E;
        return eg2Var != null && eg2Var.V2();
    }

    public final boolean G() {
        w6c[] M;
        p1a p1aVar = this.W;
        if (p1aVar != null && (M = p1aVar.M()) != null) {
            for (w6c w6cVar : M) {
                if (w6cVar instanceof s2a) {
                    s2a s2aVar = (s2a) w6cVar;
                    if (s2aVar.Q != null || s2aVar.U != null) {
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

    public final void I(t2a t2aVar) {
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
                p1a p1aVar = (p1a) arrayList.get(i2);
                View view2 = p1aVar.b0;
                if (view2 != null && view2 == view) {
                    p1aVar.W();
                    CheckBoxBase checkBoxBase = p1aVar.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    p1aVar.b0 = null;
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
        this.M = yxa.S0;
        this.N = cn.p;
        this.w.setTextSize(cn.M(yxa.S0));
        this.x.setTextSize(cn.M(yxa.S0));
        this.d = false;
        this.c = null;
        fi7 fi7Var = this.b;
        if (fi7Var == null || fi7Var.k == null || fi7Var.H0() == null) {
            return;
        }
        TL_iv.RichMessage H0 = fi7Var.H0();
        this.c = H0;
        this.d = H0.part;
        this.P = t2aVar;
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
            p1a j = j(pageBlock2, 0, new Rect(), 0, N(i5, arrayList2));
            for (int i6 = size; i6 < arrayList.size(); i6++) {
                ((p1a) arrayList.get(i6)).P = str6;
                ((p1a) arrayList.get(i6)).Q = pageblockgroup4 != null && pageblockgroup4.no_animate;
            }
            if ((j instanceof j2a) && (((z = pageBlock2 instanceof TL_iv.pageBlockParagraph)) || o.H(pageBlock2))) {
                j2a j2aVar = (j2a) j;
                j2aVar.k0((i5 == 0 && z) ? 0 : j2aVar.f0, i5 == arrayList2.size() + (-1) ? 0 : j2aVar.g0);
            }
            i5++;
            str3 = str6;
            pageblockgroup3 = pageblockgroup;
            str4 = str2;
            i = 0;
        }
        int i7 = 0;
        while (i7 < arrayList.size()) {
            p1a p1aVar2 = (p1a) arrayList.get(i7);
            if ((p1aVar2 instanceof j2a) && p1aVar2.w > 0) {
                int i8 = i7 + 1;
                ((j2a) p1aVar2).k0(cn.M(i7 > 0 && ((p1a) arrayList.get(i7 + (-1))).w > 0 ? 3.0f : 6.0f), cn.M(i8 < arrayList.size() && ((p1a) arrayList.get(i8)).w > 0 ? 3.0f : 6.0f));
            }
            i7++;
        }
        this.P = null;
        if (this.r != null) {
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                ((p1a) arrayList.get(i9)).O = this.r;
            }
            this.r.k(p());
        }
        if (view != null) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                ((p1a) arrayList.get(i10)).o(view);
            }
        }
        P();
        W();
    }

    public final boolean K(TL_iv.RichMessage richMessage, int i) {
        return (this.c == richMessage && this.M == yxa.S0 && Math.abs(this.N - cn.p) <= 0.1f && i == this.B) ? false : true;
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
        if (X && (arrayList.get(0) instanceof z3a)) {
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
                                v71 v71Var = this.G;
                                if (v71Var != null) {
                                    v71Var.c(true);
                                    return true;
                                }
                                return true;
                            }
                        } else if (this.L) {
                            if (actionMasked == 2) {
                                if (!rectF.contains(x, y)) {
                                    v71 v71Var2 = this.G;
                                    if (v71Var2 != null) {
                                        v71Var2.c(false);
                                    }
                                    this.L = false;
                                    return true;
                                }
                            } else if (actionMasked == 1 || actionMasked == 3) {
                                v71 v71Var3 = this.G;
                                if (v71Var3 != null) {
                                    v71Var3.c(false);
                                }
                                boolean z = actionMasked == 1 && rectF.contains(x, y);
                                this.L = false;
                                if (z && this.F != null && this.E != null) {
                                    View view = this.Q;
                                    if (view != null) {
                                        view.performHapticFeedback(3, 2);
                                    }
                                    this.F.z(this.E);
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
                            p1a p1aVar = (p1a) arrayList.get(i2);
                            if (p1aVar.T()) {
                                int J = p1aVar.J();
                                float f2 = i3;
                                if (y2 < f2 || y2 >= i3 + J) {
                                    i3 += J;
                                } else {
                                    motionEvent.offsetLocation(0.0f, -i3);
                                    boolean g0 = p1aVar.g0(motionEvent);
                                    motionEvent.offsetLocation(0.0f, f2);
                                    if (g0) {
                                        this.W = p1aVar;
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
                m1a m1aVar = (m1a) obj;
                if (i >= m1aVar.a && i <= m1aVar.b) {
                    arrayList.add(m1aVar);
                }
            }
            Collections.sort(arrayList, new wv7((byte) 22));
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
            this.C = Math.max(this.C, ((p1a) arrayList.get(i)).L());
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            p1a p1aVar = (p1a) arrayList.get(i2);
            if (p1aVar instanceof i2a) {
                i2a i2aVar = (i2a) p1aVar;
                int i3 = this.C;
                int i4 = i2aVar.k0;
                int i5 = i2aVar.j0;
                Rect rect = i2aVar.b;
                int max = Math.max(i4, Math.min(i5, Math.max(0, (i3 - rect.left) - rect.right)));
                i2aVar.l0 = max;
                k3c k3cVar = i2aVar.d0;
                k3cVar.setRenderWidth(max);
                i2aVar.m0 = k3cVar.getRenderHeight();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            p1a p1aVar2 = (p1a) arrayList.get(i7);
            boolean T = p1aVar2.T();
            p1aVar2.S = i6;
            p1aVar2.T = 0;
            p1aVar2.W = T;
            Rect rect2 = p1aVar2.b;
            p1aVar2.a0(rect2.left, rect2.top + i6, i7);
            if (T) {
                w6c[] M = p1aVar2.M();
                if (M != null) {
                    for (w6c w6cVar : M) {
                        if (w6cVar != null && w6cVar.a() != null) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            arrayList3.add(Integer.valueOf(sb.length()));
                            arrayList4.add(Integer.valueOf(i7));
                            arrayList2.add(w6cVar);
                            CharSequence text = w6cVar.a().getText();
                            if (text != null) {
                                sb.append(text);
                            }
                        }
                    }
                }
                int J = p1aVar2.J();
                p1aVar2.T = J;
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
            p1a p1aVar = (p1a) arrayList.get(i3);
            if (p1aVar instanceof v1a) {
                v1a v1aVar = (v1a) p1aVar;
                s2a s2aVar = v1aVar.d0;
                s2aVar.c = (cn.M(53.0f) + (v1aVar.Y - v1aVar.a.S)) - s2aVar.f;
            }
            i3++;
        }
    }

    public final void S(eg2 eg2Var, xf2 xf2Var) {
        this.E = eg2Var;
        this.F = xf2Var;
    }

    public final void T(CharacterStyle characterStyle, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (!(characterStyle instanceof q2a)) {
            spannableStringBuilder.setSpan(characterStyle, i, i2, 33);
            return;
        }
        int i3 = ((q2a) characterStyle).b;
        q2a[] q2aVarArr = (q2a[]) spannableStringBuilder.getSpans(i, i2, q2a.class);
        if (q2aVarArr == null || q2aVarArr.length <= 0) {
            U(spannableStringBuilder, i, i2, i3);
            return;
        }
        Arrays.sort(q2aVarArr, Comparator$-CC.comparingInt(new pq1(spannableStringBuilder, (byte) 2)));
        for (int i4 = 0; i4 < q2aVarArr.length; i4++) {
            int spanStart = spannableStringBuilder.getSpanStart(q2aVarArr[i4]);
            int spanEnd = spannableStringBuilder.getSpanEnd(q2aVarArr[i4]);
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
            spannableStringBuilder.setSpan(new q2a(this, i3, ((URLSpan[]) spannableStringBuilder.getSpans(i, nextSpanTransition, URLSpan.class)).length > 0), i, nextSpanTransition, 33);
            i = nextSpanTransition;
        }
    }

    public final void V(pw7 pw7Var) {
        this.r = pw7Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            ((p1a) arrayList.get(i)).O = pw7Var;
            arrayList.get(i);
            ((p1a) arrayList.get(i)).getClass();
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
            ((p1a) arrayList.get(i)).e0();
            i++;
        }
    }

    public final boolean X() {
        ArrayList arrayList = this.g;
        if (arrayList.isEmpty()) {
            return false;
        }
        p1a p1aVar = (p1a) arrayList.get(0);
        return (p1aVar instanceof c2a) || (p1aVar instanceof o2a) || (p1aVar instanceof u1a) || (p1aVar instanceof g2a) || (p1aVar instanceof z3a);
    }

    public final void a0(int i) {
        s2a s2aVar;
        View view;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 >= arrayList.size()) {
                return;
            }
            w6c w6cVar = (w6c) arrayList.get(i2);
            if ((w6cVar instanceof s2a) && (view = (s2aVar = (s2a) w6cVar).W) != null) {
                co.release(view, s2aVar.I);
                s2aVar.I = null;
                s2aVar.I = co.update(i, s2aVar.W, s2aVar.a.v && !s2aVar.w, (yn) null, s2aVar.b);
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
            ((p1a) arrayList.get(i)).o(view);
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
        fi7 fi7Var = this.b;
        if (fi7Var == null || fi7Var.a4() || fi7Var.d6()) {
            return;
        }
        boolean z = true;
        if (fi7Var.e1 < 0 && fi7Var.g1 == null && (!fi7Var.C4() || (peerColor = fi7Var.Z0) == null || peerColor.color == -1)) {
            TLRPC.Message message = fi7Var.k;
            int i = this.a;
            if (message != null && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                long n = km3.n(peer);
                z = n >= 0 ? false : false;
            } else if (km3.B(fi7.E0(message)) || fi7Var.B3()) {
                if (user != null) {
                }
            } else {
                if (fi7Var.z3() && chat != null) {
                    if (chat.signature_profiles) {
                        long d1 = fi7Var.d1();
                        if (d1 < 0) {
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
        h8c h8cVar = this.D;
        this.y.p(l8c.u0(l8c.xi, this.D), h8cVar != null ? h8cVar.a() : l8c.I.o());
    }

    public final void f(View view) {
        View view2 = this.Q;
        if (view2 != view || view2 == null) {
            return;
        }
        x8b x8bVar = this.R;
        if (x8bVar != null) {
            x8bVar.b(view);
            this.R = null;
        }
        this.Q = null;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                break;
            }
            p1a p1aVar = (p1a) arrayList.get(i);
            View view3 = p1aVar.b0;
            if (view3 != null && view3 == view) {
                p1aVar.W();
                CheckBoxBase checkBoxBase = p1aVar.r;
                if (checkBoxBase != null) {
                    checkBoxBase.l = false;
                }
                p1aVar.b0 = null;
            }
            i++;
        }
        if (view == this.E) {
            this.E = null;
            this.F = null;
        }
    }

    public final void g(Canvas canvas, int i, int i2, lg2 lg2Var) {
        float f;
        float f2;
        t2a t2aVar;
        lg2 lg2Var2;
        xf2 xf2Var;
        R(i, i2);
        this.w.linkColor = l8c.u0(D() ? l8c.Sc : l8c.Rc, this.D);
        boolean z = this.d;
        int min = Math.min(this.A, cn.M(900.0f));
        if (z) {
            canvas.saveLayerAlpha(-i, 0.0f, this.C + i2, min, j38.d4, 31);
        }
        eg2 eg2Var = this.E;
        boolean z2 = eg2Var != null && eg2Var.cd > 0;
        if (z2) {
            float f3 = eg2Var.ad - eg2Var.x0;
            f2 = eg2Var.cd + f3;
            f = f3;
            lg2Var2 = lg2Var;
            t2aVar = this;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            t2aVar = this;
            lg2Var2 = lg2Var;
        }
        t2aVar.h(canvas, lg2Var2, z2, f, f2);
        if (z) {
            RectF rectF = cn.P;
            rectF.set(-i, min - cn.M(32.0f), this.C + i2, min);
            this.z.l(canvas, rectF, 3, 1.0f);
            canvas.restore();
            int u0 = l8c.u0(D() ? l8c.Ib : l8c.vd, this.D);
            if (this.I == null) {
                this.I = new z4c(xo6.M0(2131744892, null), 16.0f, cn.o());
            }
            v71 v71Var = this.G;
            if (v71Var == null) {
                this.G = new v71(this.Q, 1.5f, 2.0f);
            } else {
                View view = v71Var.a;
                View view2 = this.Q;
                if (view != view2) {
                    v71Var.a = view2;
                }
            }
            Paint paint = this.H;
            if (paint == null) {
                paint = new Paint(1);
                this.H = paint;
            }
            paint.setColor(l8c.q1(0.1f, u0));
            float M = cn.M(42.0f);
            float f4 = this.I.c;
            float M2 = ((this.C + this.S) + this.T) - cn.M(24.0f);
            int i3 = this.C;
            float f5 = (((i3 + r13) + this.T) / 2.0f) - this.S;
            float M3 = cn.M(4.0f) + min;
            float f6 = M2 / 2.0f;
            RectF rectF2 = this.K;
            rectF2.set(f5 - f6, M3, f5 + f6, M + M3);
            eg2 eg2Var2 = this.E;
            boolean z3 = (eg2Var2 == null || (xf2Var = this.F) == null || !xf2Var.g1(eg2Var2, 7)) ? false : true;
            do6 do6Var = this.J;
            if (do6Var != null && !z3 && !do6Var.c() && !this.J.d()) {
                this.J.a();
            }
            do6 do6Var2 = this.J;
            if (do6Var2 == null) {
                if (z3) {
                    do6 do6Var3 = new do6();
                    this.J = do6Var3;
                    do6Var3.x.setStrokeWidth(cn.M(1.25f));
                    this.J.D = true;
                }
            } else if (z3 && (do6Var2.c() || this.J.d())) {
                do6 do6Var4 = this.J;
                do6Var4.b = -1L;
                do6Var4.c = -1L;
            }
            do6 do6Var5 = this.J;
            if (do6Var5 != null) {
                do6Var5.h(l8c.q1(0.1f, u0), l8c.q1(0.3f, u0), l8c.q1(0.3f, u0), l8c.q1(1.2f, u0));
            }
            float a = this.G.a(0.075f);
            boolean z4 = a != 1.0f;
            if (z4) {
                canvas.save();
                canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            }
            canvas.drawRoundRect(rectF2, cn.M(8.0f), cn.M(8.0f), this.H);
            do6 do6Var6 = this.J;
            if (do6Var6 != null && !do6Var6.c()) {
                this.J.f(rectF2);
                this.J.k(8.0f);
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

    public final void h(Canvas canvas, lg2 lg2Var, boolean z, float f, float f2) {
        View view;
        float f3;
        float f4;
        Canvas canvas2;
        v1a v1aVar;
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
                m1a m1aVar = (m1a) arrayList.get(i4);
                int r = r(m1aVar.a, lg2Var);
                int i6 = m1aVar.b;
                ArrayList arrayList2 = this.g;
                float f10 = 4.0f;
                if (i6 < 0 || i6 >= arrayList2.size() || lg2Var == null || !(this.s || this.u)) {
                    int i7 = i3;
                    int i8 = i7;
                    while (true) {
                        if (i7 >= arrayList2.size()) {
                            i2 = this.A;
                            break;
                        }
                        p1a p1aVar = (p1a) arrayList2.get(i7);
                        boolean T = p1aVar.T();
                        Rect rect = p1aVar.b;
                        if (T) {
                            float f11 = f10;
                            int J2 = ((lg2Var == null || !(this.s || this.u)) ? p1aVar.J() : cn.Y1(Math.max(f8, Math.min(1.0f, lg2Var.N1)), p1aVar.V, p1aVar.T)) + i8;
                            if (i7 != i6 || rect.bottom <= cn.M(f11)) {
                                f7 = f11;
                            } else {
                                f7 = f11;
                                J2 = dg9.f(f7, rect.bottom, J2);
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
                    float max = Math.max(f8, Math.min(1.0f, lg2Var.N1));
                    p1a p1aVar2 = (p1a) arrayList2.get(i6);
                    int d = y50.d(4.0f, p1aVar2.b.bottom, i3);
                    float f12 = (p1aVar2.U + p1aVar2.V) - (p1aVar2.X ? d : i3);
                    float f13 = p1aVar2.S + p1aVar2.T;
                    if (!p1aVar2.W) {
                        d = i3;
                    }
                    i2 = Math.round(cn.V1(f12, f13 - d, max));
                }
                int i9 = m1aVar.b;
                ArrayList arrayList3 = this.g;
                float f14 = 1.0f;
                for (int i10 = m1aVar.a; i10 < Math.min(i9 + 1, arrayList3.size()); i10++) {
                    p1a p1aVar3 = (p1a) arrayList3.get(i10);
                    if (p1aVar3.T()) {
                        f14 *= p1aVar3.A();
                    }
                }
                int M = cn.M(3.0f) * m1aVar.d;
                int i11 = m1aVar.e + M;
                int i12 = M + m1aVar.f;
                if (i2 - r > i11 + i12) {
                    r += i11;
                    i2 -= i12;
                }
                RectF rectF = cn.P;
                rectF.set(m1aVar.c, r, this.C - cn.M(m1aVar.d * 12), i2);
                canvas3.save();
                canvas3.scale(f14, f14, rectF.centerX(), rectF.centerY());
                float floor = (float) Math.floor(yxa.U0 / 3.0f);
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
            p1a p1aVar4 = (p1a) this.g.get(i13);
            if ((p1aVar4 instanceof e2a) && (p1aVar4.W || p1aVar4.X)) {
                e2a e2aVar = (e2a) p1aVar4;
                int r2 = e2aVar.c0.r();
                s2a s2aVar = e2aVar.d0;
                int max2 = Math.max(r2, s2aVar != null ? s2aVar.r() : 0);
                if (max2 > 0) {
                    boolean z2 = lg2Var != null && (this.s || this.u);
                    float max3 = z2 ? Math.max(0.0f, Math.min(f9, lg2Var.N1)) : f9;
                    float V1 = z2 ? cn.V1(e2aVar.X ? f9 : 0.0f, e2aVar.W ? f9 : 0.0f, max3) : e2aVar.W ? f9 : 0.0f;
                    if (V1 > 0.0f) {
                        float f15 = ((this.C + this.T) - this.S) / 2.0f;
                        float f16 = max2 / 2.0f;
                        float M2 = (f15 - f16) - cn.M(30.0f);
                        float M3 = f15 + f16 + cn.M(30.0f);
                        if (z2) {
                            f6 = cn.V1(e2aVar.U, e2aVar.S, max3);
                            J = cn.Y1(max3, e2aVar.V, e2aVar.T);
                        } else {
                            f6 = e2aVar.S;
                            J = e2aVar.J();
                        }
                        float M4 = cn.M(8.0f) + f6;
                        float M5 = (f6 + J) - cn.M(8.0f);
                        if (M5 > M4) {
                            RectF rectF2 = cn.P;
                            rectF2.set(M2, M4, M3, M5);
                            float floor2 = (float) Math.floor(yxa.U0 / 2.0f);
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
                            this.i.setBounds(cn.M(8.0f) + i14, cn.M(7.0f) + i15, dg9.w(8.0f, i14, intrinsicWidth), dg9.w(7.0f, i15, intrinsicHeight));
                            canvas3.scale(-1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i16 = (int) M3;
                            int i17 = (int) M5;
                            this.i.setBounds(yz6.y(8.0f, i16, intrinsicWidth), yz6.y(7.0f, i17, intrinsicHeight), i16 - cn.M(8.0f), i17 - cn.M(7.0f));
                            canvas3.scale(1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            this.i.setAlpha(j38.d4);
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
        fi7 fi7Var = this.b;
        boolean z3 = this.O || (fi7Var != null && pq7.v1(this.a).o4.A(fi7Var));
        if (z3 || this.U != null) {
            io ioVar = this.U;
            if (ioVar == null) {
                io ioVar2 = new io(0L, 350L, m93.h);
                this.U = ioVar2;
                ioVar = ioVar2;
            }
            float f17 = ioVar.f(false, z3 ? 1.0f : 0.0f);
            this.V = f17;
            if (f17 > 0.0f && (view = this.Q) != null) {
                view.invalidate();
            }
        } else {
            this.V = 0.0f;
        }
        if (lg2Var == null || !(this.s || this.u)) {
            f3 = 1.0f;
            f4 = 1.0f;
        } else {
            f3 = 1.0f;
            f4 = Math.max(0.0f, Math.min(1.0f, lg2Var.N1));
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
                p1a p1aVar5 = (p1a) arrayList4.get(i18);
                if (p1aVar5 instanceof v1a) {
                    v1a v1aVar2 = (v1a) p1aVar5;
                    v1aVar2.j0 = cn.V1(v1aVar2.U, v1aVar2.S, f4) + v1aVar2.J();
                    int i19 = i18 + 1;
                    while (true) {
                        if (i19 >= arrayList4.size()) {
                            f5 = Float.MAX_VALUE;
                            break;
                        }
                        p1a p1aVar6 = (p1a) arrayList4.get(i19);
                        do {
                            p1aVar6 = p1aVar6.R;
                            if (p1aVar6 == null) {
                                f5 = cn.V1(((p1a) arrayList4.get(i19)).U, ((p1a) arrayList4.get(i19)).S, f4);
                                break;
                            }
                        } while (p1aVar6 != v1aVar2);
                        i19++;
                    }
                    v1aVar2.k0 = f5;
                }
            }
        }
        ArrayList arrayList5 = this.g;
        for (int i20 = 0; i20 < arrayList5.size(); i20++) {
            p1a p1aVar7 = (p1a) arrayList5.get(i20);
            if (p1aVar7 instanceof k2a) {
                k2a k2aVar = (k2a) p1aVar7;
                k2aVar.o0 = cn.V1(k2aVar.n0 ? 1.0f : 0.0f, k2aVar.m0 ? 1.0f : 0.0f, f4);
                k2aVar.p0 = cn.Y1(f4, k2aVar.V, k2aVar.T);
            }
        }
        int i21 = 0;
        while (i21 < this.g.size()) {
            p1a p1aVar8 = (p1a) this.g.get(i21);
            if (p1aVar8.W || p1aVar8.X) {
                float V12 = cn.V1(p1aVar8.U, p1aVar8.S, f4);
                boolean z7 = p1aVar8 instanceof w1a;
                float V13 = z7 ? 1.0f : cn.V1(p1aVar8.X ? 1.0f : 0.0f, p1aVar8.W ? 1.0f : 0.0f, f4);
                if (V13 > 0.0f) {
                    int J3 = p1aVar8.J();
                    if (!z5 || (J3 + V12 > f && V12 < f2)) {
                        canvas3.save();
                        if (z6 && (v1aVar = p1aVar8.R) != null && !z7) {
                            float f18 = -3.4028235E38f;
                            float f19 = Float.MAX_VALUE;
                            for (v1aVar = p1aVar8.R; v1aVar != null; v1aVar = v1aVar.R) {
                                f18 = Math.max(f18, v1aVar.j0);
                                f19 = Math.min(f19, v1aVar.k0);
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
                            p1aVar8.u(canvas2);
                            canvas2.restoreToCount(saveLayerAlpha);
                        } else {
                            canvas2 = canvas3;
                            p1aVar8.u(canvas2);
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
            p1a p1aVar = (p1a) arrayList.get(i);
            if (p1aVar.W) {
                canvas.save();
                canvas.translate(0.0f, p1aVar.S);
                p1aVar.t(canvas, colorFilter);
                canvas.restore();
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v121 */
    /* JADX WARN: Type inference failed for: r0v69, types: [j2a, k2a] */
    /* JADX WARN: Type inference failed for: r0v96, types: [int] */
    public final p1a j(TL_iv.PageBlock pageBlock, int i, Rect rect, int i2, boolean z) {
        int i3;
        TLRPC.Document s;
        TL_iv.pageBlockBlockquote pageblockblockquote;
        f2a f2aVar;
        int i4;
        int i5;
        int i6;
        t2a t2aVar;
        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks;
        p1a p1aVar;
        TL_iv.PageBlock pageBlock2;
        t2a t2aVar2;
        boolean N;
        t2a t2aVar3 = this;
        Rect rect2 = rect;
        int i7 = rect2.left + rect2.right;
        int i8 = t2aVar3.B;
        if (i7 < i8) {
            boolean z2 = false;
            int i9 = 0;
            if (pageBlock instanceof TL_iv.pageBlockGroup) {
                ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(((TL_iv.pageBlockGroup) pageBlock).blocks);
                if (unwrap != null) {
                    p1a p1aVar2 = null;
                    while (i9 < unwrap.size()) {
                        TL_iv.PageBlock pageBlock3 = unwrap.get(i9);
                        if (i9 == 0) {
                            t2a t2aVar4 = t2aVar3;
                            pageBlock2 = pageBlock3;
                            t2aVar2 = t2aVar4;
                            N = z;
                        } else {
                            t2a t2aVar5 = t2aVar3;
                            pageBlock2 = pageBlock3;
                            t2aVar2 = t2aVar5;
                            N = N(i9, unwrap);
                        }
                        p1a j = t2aVar2.j(pageBlock2, i, rect2, i2, N);
                        t2a t2aVar6 = t2aVar2;
                        if (j != null) {
                            p1aVar2 = j;
                        }
                        i9++;
                        t2aVar3 = t2aVar6;
                        rect2 = rect;
                    }
                    return p1aVar2;
                }
            } else {
                int i10 = i2;
                boolean z3 = pageBlock instanceof TL_iv.pageBlockThinking;
                ArrayList arrayList = t2aVar3.g;
                if (z3) {
                    m2a m2aVar = new m2a(t2aVar3, new Rect(), i8, t2aVar3.l(pageBlock.text, 0));
                    arrayList.add(m2aVar);
                    return m2aVar;
                }
                if (o.H(pageBlock) || (pageBlock instanceof TL_iv.pageBlockFooter) || (pageBlock instanceof TL_iv.pageBlockParagraph)) {
                    boolean H = o.H(pageBlock);
                    j2a j2aVar = new j2a(t2aVar3, rect, i8, t2aVar3.l(pageBlock.text, Q(i10, q(pageBlock))));
                    if (H) {
                        j2aVar.k0(cn.M(10.0f), cn.M(6.0f));
                    } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        j2aVar.k0(z ? 0 : cn.M(6.0f), cn.M(6.0f));
                    }
                    j2aVar.J = pageBlock instanceof TL_iv.pageBlockHeading1 ? 2131753983 : pageBlock instanceof TL_iv.pageBlockHeading2 ? 2131753982 : pageBlock instanceof TL_iv.pageBlockHeading3 ? 2131753981 : pageBlock instanceof TL_iv.pageBlockHeading4 ? 2131753980 : pageBlock instanceof TL_iv.pageBlockHeading5 ? 2131753979 : pageBlock instanceof TL_iv.pageBlockHeading6 ? 2131753978 : pageBlock instanceof TL_iv.pageBlockFooter ? 2131753985 : 0;
                    arrayList.add(j2aVar);
                    return j2aVar;
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                    t2a t2aVar7 = t2aVar3.P;
                    if (t2aVar7 != null) {
                        ArrayList arrayList2 = t2aVar7.g;
                        int size = arrayList2.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList2.get(i11);
                            i11++;
                            p1a p1aVar3 = (p1a) obj;
                            if (d2a.class.isInstance(p1aVar3) && (p1aVar3 instanceof d2a)) {
                                String str = ((d2a) p1aVar3).t0;
                                String w = w(pageBlock.text);
                                if ((str == null || str.length() > w.length() || w.length() <= 0) ? false : w.startsWith(str)) {
                                    p1aVar = (p1a) d2a.class.cast(p1aVar3);
                                    break;
                                }
                            }
                        }
                    }
                    p1aVar = null;
                    d2a d2aVar = new d2a(t2aVar3, rect, t2aVar3.B, pageblockpreformatted, (d2a) p1aVar);
                    d2aVar.J = 2131754008;
                    arrayList.add(d2aVar);
                    return d2aVar;
                }
                t2a t2aVar8 = t2aVar3;
                boolean z4 = pageBlock instanceof TL_iv.pageBlockList;
                TextPaint textPaint = t2aVar8.x;
                if (!z4) {
                    t2a t2aVar9 = t2aVar8;
                    boolean z5 = true;
                    if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                        TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                        int i12 = i + 1;
                        textPaint.setTextSize(cn.M(yxa.S0));
                        new TextPaint(textPaint).setTypeface(cn.o());
                        int M = cn.M(16.0f);
                        for (int i13 = 0; i13 < pageblockorderedlist.items.size(); i13++) {
                            M = Math.max(M, cn.M(8.0f) + ((int) Math.ceil(r1.measureText(M(pageblockorderedlist, r12, i13)))) + (pageblockorderedlist.items.get(i13).checkbox ? cn.M(26.0f) : 0));
                        }
                        Rect rect3 = new Rect(rect);
                        if (t2aVar9.H()) {
                            rect3.right += M;
                        } else {
                            rect3.left += M;
                        }
                        int i14 = 0;
                        while (i14 < pageblockorderedlist.items.size()) {
                            TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i14);
                            if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemText) {
                                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = (TL_iv.TL_pageListOrderedItemText) pageListOrderedItem;
                                j2a j2aVar2 = new j2a(t2aVar9, new Rect(rect3), i8, t2aVar9.l(tL_pageListOrderedItemText.text, i10));
                                j2aVar2.n = M;
                                j2aVar2.d0(M(pageblockorderedlist, tL_pageListOrderedItemText, i14));
                                if (tL_pageListOrderedItemText.checkbox) {
                                    j2aVar2.c0(tL_pageListOrderedItemText, tL_pageListOrderedItemText.checked);
                                }
                                boolean z6 = tL_pageListOrderedItemText.checkbox;
                                boolean z7 = tL_pageListOrderedItemText.checked;
                                j2aVar2.w = i12;
                                j2aVar2.x = z5;
                                j2aVar2.y = z6;
                                j2aVar2.H = z7;
                                arrayList.add(j2aVar2);
                            } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                                TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = (TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem;
                                if (!tL_pageListOrderedItemBlocks.blocks.isEmpty()) {
                                    boolean z8 = false;
                                    int i15 = 0;
                                    while (i15 < tL_pageListOrderedItemBlocks.blocks.size()) {
                                        t2a t2aVar10 = t2aVar9;
                                        int i16 = i12;
                                        p1a j2 = t2aVar10.j(tL_pageListOrderedItemBlocks.blocks.get(i15), i16, new Rect(rect3), i10, N(i15, tL_pageListOrderedItemBlocks.blocks));
                                        t2aVar9 = t2aVar10;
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
                                            j2.H = z10;
                                            z8 = true;
                                        }
                                        i15++;
                                        i10 = i17;
                                    }
                                    i5 = i10;
                                    int size2 = arrayList.size();
                                    for (int size3 = arrayList.size(); size3 < size2; size3++) {
                                        p1a p1aVar4 = (p1a) arrayList.get(size3);
                                        if (p1aVar4.w == 0) {
                                            p1aVar4.w = i12;
                                            p1aVar4.x = true;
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
                    ArrayList arrayList3 = t2aVar9.h;
                    if (z11) {
                        int i19 = rect.left;
                        int size4 = arrayList.size();
                        TL_iv.pageBlockBlockquote pageblockblockquote2 = (TL_iv.pageBlockBlockquote) pageBlock;
                        SpannableStringBuilder l = t2aVar9.l(pageBlock.text, Q(i18, q(pageBlock)));
                        TL_iv.RichText richText = pageblockblockquote2.caption;
                        SpannableStringBuilder l2 = (richText == null || TextUtils.isEmpty(w(richText))) ? null : t2aVar9.l(pageblockblockquote2.caption, Q(i18, 11));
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
                            ?? k2aVar = new k2a(t2aVar9, new Rect(cn.M(12.0f) + rect.left, cn.M(4.0f) + rect.top, cn.M(20.0f) + rect.right, cn.M(4.0f) + rect.bottom), t2aVar9.B, pageblockblockquote2, spannableStringBuilder);
                            pageblockblockquote = pageblockblockquote2;
                            k2aVar.h0 = i20;
                            k2aVar.k0(cn.M(8.0f), cn.M(8.0f));
                            f2aVar = k2aVar;
                        } else {
                            pageblockblockquote = pageblockblockquote2;
                            f2aVar = new f2a(t2aVar9, new Rect(cn.M(12.0f) + rect.left, cn.M(12.0f) + rect.top, cn.M(12.0f) + rect.right, cn.M(14.0f) + rect.bottom), t2aVar9.B, l, l2, Layout.Alignment.ALIGN_NORMAL);
                        }
                        f2aVar.J = 2131753949;
                        arrayList.add(f2aVar);
                        arrayList3.add(new m1a(size4, arrayList.size() - 1, i19, i, cn.M(8.0f), pageblockblockquote.collapsed ? cn.M(8.0f) : 0));
                        return f2aVar;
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
                            j(pageblockblockquoteblocks.blocks.get(i23), i22, new Rect(cn.M(12.0f) + rect.left, rect.top + (i23 == 0 ? cn.M(4.0f) : 0), cn.M(12.0f) + rect.right, rect.bottom + ((!(i23 == pageblockblockquoteblocks.blocks.size() + (-1)) || z12) ? 0 : cn.M(4.0f))), Q(i18, 9), N(i23, pageblockblockquoteblocks.blocks));
                            i23++;
                            i18 = i18;
                            arrayList4 = arrayList5;
                            f = f2;
                        }
                        int i24 = i18;
                        float f3 = f;
                        ArrayList arrayList6 = arrayList4;
                        if (arrayList6.size() > size5) {
                            ((p1a) arrayList6.get(size5)).I = 2131753949;
                        }
                        if (z12) {
                            j2a j2aVar3 = new j2a(this, new Rect(cn.M(12.0f) + rect.left, rect.top, cn.M(12.0f) + rect.right, cn.M(f3) + rect.bottom), i8, new SpannableStringBuilder(l(pageblockblockquoteblocks.caption, Q(i24, 11))));
                            j2aVar3.h0 = 0;
                            j2aVar3.k0(cn.M(2.0f), 0);
                            arrayList6.add(j2aVar3);
                        }
                        arrayList3.add(new m1a(size5, arrayList6.size() - 1, i21, i, 0, 0));
                        return null;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                        SpannableStringBuilder l3 = l(pageBlock.text, Q(i18, q(pageBlock)));
                        TL_iv.RichText richText3 = pageblockpullquote.caption;
                        e2a e2aVar = new e2a(this, new Rect(cn.M(30.0f) + rect.left, cn.M(16.0f) + rect.top, cn.M(30.0f) + rect.right, cn.M(16.0f) + rect.bottom), this.B, l3, (richText3 == null || TextUtils.isEmpty(w(richText3))) ? null : l(pageblockpullquote.caption, Q(i18, 11)), Layout.Alignment.ALIGN_CENTER);
                        e2aVar.J = 2131753950;
                        arrayList4.add(e2aVar);
                        return e2aVar;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                        r1a r1aVar = new r1a(this, rect, i8, (TL_iv.pageBlockButtonRow) pageBlock);
                        r1aVar.J = 2131754867;
                        arrayList4.add(r1aVar);
                        return r1aVar;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockTable) {
                        try {
                            i2a i2aVar = new i2a(this, rect, i8, (TL_iv.pageBlockTable) pageBlock);
                            i2aVar.J = 2131754850;
                            arrayList4.add(i2aVar);
                            return i2aVar;
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                    }
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        a2a a2aVar = new a2a(this, rect, i8, (TL_iv.pageBlockMath) pageBlock);
                        arrayList4.add(a2aVar);
                        return a2aVar;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockDivider) {
                        x1a x1aVar = new x1a(this, rect, i8);
                        arrayList4.add(x1aVar);
                        return x1aVar;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                        TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                        c2a c2aVar = new c2a(this, rect, this.B, pageblockphoto, arrayList4.isEmpty());
                        arrayList4.add(c2aVar);
                        k(pageblockphoto.caption, rect, i18);
                        return c2aVar;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockVideo) {
                        TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                        o2a o2aVar = new o2a(this, rect, this.B, pageblockvideo, arrayList4.isEmpty());
                        arrayList4.add(o2aVar);
                        k(pageblockvideo.caption, rect, i18);
                        return o2aVar;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockCollage) {
                        TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                        u1a u1aVar = new u1a(this, rect, this.B, pageblockcollage, arrayList4.isEmpty());
                        arrayList4.add(u1aVar);
                        k(pageblockcollage.caption, rect, i18);
                        return u1aVar;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                        g2a g2aVar = new g2a(this, rect, this.B, pageblockslideshow, arrayList4.isEmpty());
                        arrayList4.add(g2aVar);
                        k(pageblockslideshow.caption, rect, i18);
                        return g2aVar;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockMap) {
                        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                        z1a z1aVar = new z1a(this, rect, i8, pageblockmap);
                        arrayList4.add(z1aVar);
                        k(pageblockmap.caption, rect, i18);
                        return z1aVar;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockAudio) {
                        TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                        HashMap hashMap = this.m;
                        if (((fi7) hashMap.get(pageblockaudio)) == null && (s = s(pageblockaudio.audio_id)) != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            int i25 = -Long.valueOf(pageblockaudio.audio_id).hashCode();
                            pageblockaudio.mid = i25;
                            tL_message.id = i25;
                            fi7 fi7Var = this.b;
                            tL_message.realId = fi7Var.P1();
                            tL_message.dialog_id = fi7.E0(fi7Var.k);
                            TLRPC.Peer peer = fi7Var.k.peer_id;
                            tL_message.peer_id = peer;
                            int i26 = this.a;
                            if (peer == null) {
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.peer_id = tL_peerUser;
                                tL_peerUser.user_id = hwc.h(i26).e();
                            }
                            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                            tL_message.from_id = tL_peerUser2;
                            tL_peerUser2.user_id = hwc.h(i26).e();
                            tL_message.date = (int) (System.currentTimeMillis() / 1000);
                            tL_message.message = "";
                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                            tL_message.media = tL_messageMediaDocument;
                            tL_messageMediaDocument.flags |= 3;
                            tL_messageMediaDocument.document = s;
                            tL_message.flags |= 768;
                            fi7 fi7Var2 = new fi7(i26, tL_message, false, true);
                            this.l.add(fi7Var2);
                            hashMap.put(pageblockaudio, fi7Var2);
                        }
                        o1a o1aVar = new o1a(this, rect, i8, pageblockaudio);
                        arrayList4.add(o1aVar);
                        k(pageblockaudio.caption, rect, i18);
                        return o1aVar;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockDocument) {
                        TL_iv.pageBlockDocument pageblockdocument = (TL_iv.pageBlockDocument) pageBlock;
                        y1a y1aVar = new y1a(this, rect, i8, pageblockdocument);
                        arrayList4.add(y1aVar);
                        k(pageblockdocument.caption, rect, i18);
                        return y1aVar;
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
                        AtomicInteger atomicInteger = z3a.y0;
                        if (pageblockembed.html != null && ood.m(pageblockembed.url)) {
                            if (ood.m(pageblockembed.url)) {
                                String str3 = pageblockembed.url;
                                int k0 = i8 + (z3a.k0() << 1);
                                lod lodVar = ood.m(str3) ? (lod) ood.a.get(str3) : null;
                                if (lodVar != null && (i3 = lodVar.e) != 0) {
                                    k0 = Math.min(k0, cn.M(Math.max(j38.d3, i3)));
                                }
                                i8 = k0 - (z3a.k0() << 1);
                            }
                            z3a z3aVar = new z3a(this, rect, i8, pageblockembed, arrayList4.isEmpty());
                            arrayList4.add(z3aVar);
                            k(pageblockembed.caption, rect, i18);
                            return z3aVar;
                        }
                    }
                    if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
                        int M2 = the.a(i18, 9) ? cn.M(6.0f) : i > 0 ? cn.M(4.0f) : 0;
                        n2a n2aVar = new n2a(this, new Rect((rect.left + M2) - cn.M(7.0f), Math.max(cn.M(14.0f), rect.top), (rect.right + M2) - cn.M(7.0f), Math.max(cn.M(14.0f), rect.bottom)), this.B, arrayList4.size(), i);
                        this.e.add(n2aVar);
                        if (i == 0) {
                            this.f.add(n2aVar);
                        }
                        arrayList4.add(n2aVar);
                        return n2aVar;
                    }
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        boolean z13 = g41.a;
                        return null;
                    }
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    v1a v1aVar = new v1a(this, rect, this.B, pageblockdetails, l(pageblockdetails.title, i18 & (-17)));
                    arrayList4.add(v1aVar);
                    for (int i27 = 0; i27 < pageblockdetails.blocks.size(); i27++) {
                        j(pageblockdetails.blocks.get(i27), i + 1, rect, i18, N(i27, pageblockdetails.blocks));
                    }
                    arrayList4.add(new w1a(this, new Rect(rect.left, 0, rect.right, 0), i8));
                    for (int size6 = arrayList4.size(); size6 < arrayList4.size(); size6++) {
                        p1a p1aVar5 = (p1a) arrayList4.get(size6);
                        if (p1aVar5.R == null) {
                            p1aVar5.R = v1aVar;
                        }
                    }
                    return v1aVar;
                }
                TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                int i28 = i + 1;
                textPaint.setTextSize(cn.M(yxa.S0));
                int M3 = cn.M(16.0f);
                for (int i29 = 0; i29 < pageblocklist.items.size(); i29++) {
                    M3 = Math.max(M3, pageblocklist.items.get(i29).checkbox ? cn.M(26.0f) : cn.M(16.0f));
                }
                Rect rect4 = new Rect(rect);
                if (t2aVar8.H()) {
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
                        j2a j2aVar4 = new j2a(t2aVar8, new Rect(rect4), i8, t2aVar8.l(tL_pageListItemText.text, i10));
                        j2aVar4.n = M3;
                        if (tL_pageListItemText.checkbox) {
                            j2aVar4.c0(tL_pageListItemText, tL_pageListItemText.checked);
                        } else {
                            j2aVar4.d0("•◦▪".charAt(i % 3) + "");
                        }
                        boolean z14 = tL_pageListItemText.checkbox;
                        boolean z15 = tL_pageListItemText.checked;
                        j2aVar4.w = i28;
                        j2aVar4.x = z2;
                        j2aVar4.y = z14;
                        j2aVar4.H = z15;
                        arrayList.add(j2aVar4);
                    } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks2 = (TL_iv.TL_pageListItemBlocks) pageListItem;
                        if (!tL_pageListItemBlocks2.blocks.isEmpty()) {
                            boolean z16 = z2;
                            char c = z16 ? 1 : 0;
                            ?? r0 = z16;
                            while (r0 < tL_pageListItemBlocks2.blocks.size()) {
                                String str5 = str4;
                                int i31 = r0;
                                p1a j3 = j(tL_pageListItemBlocks2.blocks.get(r0), i28, new Rect(rect4), i10, N(r0, tL_pageListItemBlocks2.blocks));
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
                                    j3.H = z18;
                                    c = 1;
                                }
                                i28 = i32;
                                r0 = i31 + 1;
                                t2aVar8 = this;
                                tL_pageListItemBlocks2 = tL_pageListItemBlocks;
                                str4 = str5;
                                c = c;
                            }
                            i6 = i28;
                            t2aVar = t2aVar8;
                            int size7 = arrayList.size();
                            for (int size8 = arrayList.size(); size8 < size7; size8++) {
                                p1a p1aVar6 = (p1a) arrayList.get(size8);
                                if (p1aVar6.w == 0) {
                                    p1aVar6.w = i6;
                                    p1aVar6.x = false;
                                }
                            }
                            i30++;
                            t2aVar8 = t2aVar;
                            z2 = false;
                            i28 = i6;
                        }
                    }
                    i6 = i28;
                    t2aVar = t2aVar8;
                    i30++;
                    t2aVar8 = t2aVar;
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
                this.g.add(new t1a(this, new Rect(rect.left, cn.M(6.0f) + rect.top, rect.right, rect.bottom), this.B, z2 ? l(pageCaption.text, Q) : null, z ? l(pageCaption.credit, Q) : null));
            }
        }
    }

    public final SpannableStringBuilder l(TL_iv.RichText richText, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 0) {
            m(richText, spannableStringBuilder, 0);
        } else {
            n(richText, spannableStringBuilder, i, new q2a(this, i, false));
        }
        if (richText != null && spannableStringBuilder.length() > 0) {
            spannableStringBuilder.setSpan(new n1a(richText, i), 0, spannableStringBuilder.length(), 33);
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
                    boolean j = y3a.j(textdiff.text);
                    boolean j2 = y3a.j(textdiff.old_text);
                    if (!j) {
                        TL_iv.RichText richText2 = textdiff.text;
                        if (j2) {
                            n(richText2, spannableStringBuilder, i, new d7c(y(TLObject.FLAG_12), 0));
                        } else {
                            n(richText2, spannableStringBuilder, i, new i9b());
                        }
                    } else if (!j2) {
                        n(textdiff.old_text, spannableStringBuilder, i, new d7c(y(TLObject.FLAG_13), 0));
                    }
                } else if (richText instanceof TL_iv.textBold) {
                    int i2 = i | 16;
                    n(richText.text, spannableStringBuilder, i2, new q2a(this, i2, false));
                } else if (richText instanceof TL_iv.textItalic) {
                    int i3 = i | 32;
                    n(richText.text, spannableStringBuilder, i3, new q2a(this, i3, false));
                } else if (richText instanceof TL_iv.textUnderline) {
                    int i4 = i | 64;
                    n(richText.text, spannableStringBuilder, i4, new q2a(this, i4, false));
                } else if (richText instanceof TL_iv.textStrike) {
                    int i5 = i | 128;
                    n(richText.text, spannableStringBuilder, i5, new q2a(this, i5, false));
                } else if (richText instanceof TL_iv.textFixed) {
                    int i6 = i | 256;
                    n(richText.text, spannableStringBuilder, i6, new q2a(this, i6, false));
                } else if (richText instanceof TL_iv.textUrl) {
                    n(richText.text, spannableStringBuilder, i, new ntc(((TL_iv.textUrl) richText).url, y(1024)));
                } else if (richText instanceof TL_iv.textEmail) {
                    n(richText.text, spannableStringBuilder, i, new ntc("mailto:" + ((TL_iv.textEmail) richText).email, y(1024)));
                } else if (richText instanceof TL_iv.textConcat) {
                    for (int i7 = 0; i7 < richText.texts.size(); i7++) {
                        m(richText.texts.get(i7), spannableStringBuilder, i);
                    }
                } else if (richText instanceof TL_iv.textSubscript) {
                    int i8 = i | 2048;
                    n(richText.text, spannableStringBuilder, i8, new q2a(this, i8, false));
                } else if (richText instanceof TL_iv.textSuperscript) {
                    int i9 = i | TLObject.FLAG_12;
                    n(richText.text, spannableStringBuilder, i9, new q2a(this, i9, false));
                } else if (richText instanceof TL_iv.textMarked) {
                    int i10 = i | TLObject.FLAG_13;
                    n(richText.text, spannableStringBuilder, i10, new q2a(this, i10, false));
                } else if (richText instanceof TL_iv.textPhone) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i11 = ao8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i11 = y50.i("+", i11);
                    }
                    n(richText.text, spannableStringBuilder, i, new ntc(y50.i("tel:", i11), y(1024)));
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
                    n(richText3, spannableStringBuilder, i, new ah7((byte) 3));
                } else if (richText instanceof TL_iv.textMath) {
                    TL_iv.textMath textmath = (TL_iv.textMath) richText;
                    if (textmath.bitmap == null && !textmath.tried) {
                        textmath.tried = true;
                        uc6 a = uc6.a(textmath.source, cn.M(this.M + 4), true);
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
                        spannableStringBuilder.setSpan(new x5c(null, textmath.bitmap, textmath.w, textmath.h, l8c.u0(l8c.A6, this.D), textmath.depth), length2, length3, 33);
                        String str3 = textmath.source;
                        if (str3 != null && !str3.isEmpty()) {
                            spannableStringBuilder.setSpan(new r6c(textmath.source), length2, length3, 33);
                        }
                    }
                } else if (richText instanceof TL_iv.textCustomEmoji) {
                    TL_iv.textCustomEmoji textcustomemoji = (TL_iv.textCustomEmoji) richText;
                    CharSequence charSequence = TextUtils.isEmpty(textcustomemoji.alt) ? "😀" : textcustomemoji.alt;
                    int length4 = spannableStringBuilder.length();
                    spannableStringBuilder.append(charSequence);
                    int length5 = spannableStringBuilder.length();
                    boolean a2 = the.a(i, 13);
                    int i12 = i & 15;
                    if (i12 < 1 || i12 > 6) {
                        size = new co(textcustomemoji.document_id, a2 ? 1.0f : 1.2f, (Paint.FontMetricsInt) null).setSize(cn.M(this.M + 4 + (a2 ? -2 : 4)));
                    } else {
                        TextPaint textPaint = new TextPaint(this.w);
                        new q2a(this, i, true).a(textPaint);
                        size = new co(textcustomemoji.document_id, 0.85f, textPaint.getFontMetricsInt());
                    }
                    spannableStringBuilder.setSpan(size, length4, length5, 33);
                } else if (richText instanceof TL_iv.textSpoiler) {
                    n(richText.text, spannableStringBuilder, i, new d7c(y(256), 0));
                } else if (richText instanceof TL_iv.textMention) {
                    TLRPC.TL_messageEntityMention tL_messageEntityMention = new TLRPC.TL_messageEntityMention();
                    c7c c7cVar = new c7c();
                    c7cVar.d = tL_messageEntityMention;
                    n(richText.text, spannableStringBuilder, i, new ltc(w(richText), c7cVar));
                } else if (richText instanceof TL_iv.textHashtag) {
                    TLRPC.TL_messageEntityHashtag tL_messageEntityHashtag = new TLRPC.TL_messageEntityHashtag();
                    c7c c7cVar2 = new c7c();
                    c7cVar2.d = tL_messageEntityHashtag;
                    n(richText.text, spannableStringBuilder, i, new ltc(w(richText), c7cVar2));
                } else if (richText instanceof TL_iv.textBotCommand) {
                    n(richText.text, spannableStringBuilder, i, new itc(w(richText), D() ? 1 : 0, null));
                } else if (richText instanceof TL_iv.textCashtag) {
                    TLRPC.TL_messageEntityCashtag tL_messageEntityCashtag = new TLRPC.TL_messageEntityCashtag();
                    c7c c7cVar3 = new c7c();
                    c7cVar3.d = tL_messageEntityCashtag;
                    n(richText.text, spannableStringBuilder, i, new ltc(w(richText), c7cVar3));
                } else if (richText instanceof TL_iv.textAutoUrl) {
                    n(richText.text, spannableStringBuilder, i, new ntc(w(richText), y(1024)));
                } else if (richText instanceof TL_iv.textAutoEmail) {
                    n(richText.text, spannableStringBuilder, i, new ntc("mailto:".concat(w(richText)), y(1024)));
                } else if (richText instanceof TL_iv.textAutoPhone) {
                    String w = w(richText);
                    String i13 = ao8.i(w, false);
                    if (w.startsWith("+")) {
                        i13 = y50.i("+", i13);
                    }
                    n(richText.text, spannableStringBuilder, i, new ntc(y50.i("tel:", i13), y(1024)));
                } else if (richText instanceof TL_iv.textTonAddress) {
                    n(richText.text, spannableStringBuilder, i, new ltc("tonaddress:".concat(w(richText)), (c7c) null));
                } else if (richText instanceof TL_iv.textBankCard) {
                    n(richText.text, spannableStringBuilder, i, new ltc("card:".concat(w(richText)), (c7c) null));
                } else if (richText instanceof TL_iv.textMentionName) {
                    n(richText.text, spannableStringBuilder, i, new otc(String.valueOf(((TL_iv.textMentionName) richText).user_id), D() ? 1 : 0, null));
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
                    q2a q2aVar = new q2a(this, i14, false);
                    lx4 lx4Var = new lx4(w(richText), null, tL_messageEntityFormattedDate);
                    int length6 = spannableStringBuilder.length();
                    m(richText4, spannableStringBuilder, i14);
                    if (spannableStringBuilder.length() > length6) {
                        T(q2aVar, spannableStringBuilder, length6, spannableStringBuilder.length());
                        T(lx4Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                    }
                } else if (richText instanceof TL_iv.textButton) {
                    int length7 = spannableStringBuilder.length();
                    spannableStringBuilder.append("*");
                    s1a s1aVar = new s1a(this, this.B, (TL_iv.textButton) richText, null);
                    s1aVar.d = 1.2f;
                    spannableStringBuilder.setSpan(s1aVar, length7, spannableStringBuilder.length(), 33);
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
            ((p1a) arrayList.get(i)).q(arrayList2);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((nw7) arrayList2.get(i2)).getClass();
        }
        return arrayList2;
    }

    public final int r(int i, lg2 lg2Var) {
        ArrayList arrayList = this.g;
        if (i >= 0 && i < arrayList.size() && lg2Var != null && (this.s || this.u)) {
            float max = Math.max(0.0f, Math.min(1.0f, lg2Var.N1));
            p1a p1aVar = (p1a) arrayList.get(i);
            return Math.round(cn.V1(p1aVar.U, p1aVar.S, max));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            p1a p1aVar2 = (p1a) arrayList.get(i3);
            boolean T = p1aVar2.T();
            if (i3 == i) {
                return i2;
            }
            if (T) {
                i2 = ((lg2Var == null || !(this.s || this.u)) ? p1aVar2.J() : cn.Y1(Math.max(0.0f, Math.min(1.0f, lg2Var.N1)), p1aVar2.V, p1aVar2.T)) + i2;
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
        if (!this.d || this.A <= cn.M(900.0f)) {
            return this.A + (this.d ? cn.M(50.0f) : 0);
        }
        return cn.M(950.0f);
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
        p1a p1aVar;
        int i4;
        String str;
        t2a t2aVar = this;
        ArrayList arrayList = t2aVar.n;
        if (arrayList.isEmpty() || (max = Math.max(i, i2)) <= (min = Math.min(i, i2))) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        int i6 = -1;
        while (i5 < arrayList.size()) {
            Layout a = ((w6c) arrayList.get(i5)).a();
            if (a != null && a.getText() != null) {
                CharSequence text = a.getText();
                ArrayList arrayList4 = t2aVar.o;
                int intValue = i5 < arrayList4.size() ? ((Integer) arrayList4.get(i5)).intValue() : 0;
                int length = text.length() + intValue;
                int max2 = Math.max(min, intValue);
                int min2 = Math.min(max, length);
                if (min2 > max2) {
                    ArrayList arrayList5 = t2aVar.p;
                    int intValue2 = i5 < arrayList5.size() ? ((Integer) arrayList5.get(i5)).intValue() : -1;
                    if (intValue2 >= 0) {
                        ArrayList arrayList6 = t2aVar.g;
                        if (intValue2 < arrayList6.size()) {
                            p1aVar = (p1a) arrayList6.get(intValue2);
                            String str2 = "";
                            if (p1aVar instanceof i2a) {
                                ArrayList O = t2aVar.O(intValue2);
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
                                    int i10 = !(p1aVar instanceof j2a) ? ((j2a) p1aVar).h0 : -1;
                                    boolean z = !(p1aVar instanceof l2a) && ((l2a) p1aVar).d0 == arrayList.get(i5);
                                    i4 = p1aVar == null ? p1aVar.w : 0;
                                    if (i4 > 0 || i10 >= 0) {
                                        d(sb, arrayList3);
                                        if (!(p1aVar instanceof d2a)) {
                                            SpannableStringBuilder Z = Z(text.subSequence(i8, i9));
                                            String str3 = ((d2a) p1aVar).v0;
                                            StringBuilder sb2 = new StringBuilder();
                                            i0a.g(sb2, Z);
                                            String sb3 = sb2.toString();
                                            if (!sb3.isEmpty()) {
                                                StringBuilder sb4 = new StringBuilder();
                                                if (TextUtils.isEmpty(str3)) {
                                                    sb4.append("<pre>");
                                                } else {
                                                    sb4.append("<pre language=\"");
                                                    sb4.append(i0a.s(str3));
                                                    sb4.append("\">");
                                                }
                                                str2 = y50.k(sb4, sb3, "</pre>");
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
                                        boolean z2 = p1aVar.x;
                                        while (true) {
                                            str = "</ul>";
                                            if (arrayList3.size() <= i4) {
                                                break;
                                            }
                                            if (((Boolean) rl4.n(1, arrayList3)).booleanValue()) {
                                                str = "</ol>";
                                            }
                                            sb.append(str);
                                        }
                                        while (arrayList3.size() < i4) {
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        if (!arrayList3.isEmpty() && ((Boolean) y50.g(1, arrayList3)).booleanValue() != z2) {
                                            sb.append(((Boolean) rl4.n(1, arrayList3)).booleanValue() ? "</ol>" : "</ul>");
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        sb.append("<li");
                                        if (p1aVar.y) {
                                            sb.append(" data-checkbox=\"1\"");
                                            if (p1aVar.H) {
                                                sb.append(" data-checked=\"1\"");
                                            }
                                        }
                                        sb.append('>');
                                        SpannableStringBuilder Z2 = Z(text.subSequence(i8, i9));
                                        StringBuilder sb5 = new StringBuilder();
                                        i0a.g(sb5, Z2);
                                        sb.append(sb5.toString());
                                        sb.append("</li>");
                                    }
                                }
                                d(sb, arrayList3);
                                Y(sb, arrayList2, O);
                                int i82 = max2 - intValue;
                                int i92 = min2 - intValue;
                                if (!(p1aVar instanceof j2a)) {
                                }
                                if (p1aVar instanceof l2a) {
                                }
                                if (p1aVar == null) {
                                }
                                if (i4 > 0) {
                                }
                                d(sb, arrayList3);
                                if (!(p1aVar instanceof d2a)) {
                                }
                            } else if (intValue2 != i6) {
                                d(sb, arrayList3);
                                Y(sb, arrayList2, t2aVar.O(intValue2));
                                TL_iv.pageBlockTable pageblocktable = ((i2a) p1aVar).c0;
                                if (pageblocktable != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    i0a.H(sb6, pageblocktable);
                                    str2 = sb6.toString();
                                }
                                sb.append(str2);
                                i3 = min;
                                i6 = intValue2;
                            }
                            i5++;
                            t2aVar = this;
                            min = i3;
                        }
                    }
                    p1aVar = null;
                    String str22 = "";
                    if (p1aVar instanceof i2a) {
                    }
                    i5++;
                    t2aVar = this;
                    min = i3;
                }
            }
            i3 = min;
            i5++;
            t2aVar = this;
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

    public t2a(fi7 fi7Var, int i, t2a t2aVar) {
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
        this.y = new ss9(null);
        this.z = new b73((byte) 13);
        this.K = new RectF();
        this.b = fi7Var;
        this.B = i;
        this.a = fi7Var.K1;
        I(t2aVar);
    }
}
