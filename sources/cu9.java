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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cu9 {
    public int A;
    public final int B;
    public int C;
    public yxb D;
    public yd2 E;
    public sd2 F;
    public e61 G;
    public Paint H;
    public tub I;
    public nh6 J;
    public final RectF K;
    public boolean L;
    public int M;
    public float N;
    public boolean O;
    public cu9 P;
    public View Q;
    public bza R;
    public int S;
    public int T;
    public gn U;
    public float V;
    public ys9 W;
    public int X;
    public IdentityHashMap Y;
    public final int a;
    public final ab7 b;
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
    public gp7 r;
    public boolean s;
    public float t;
    public boolean u;
    public boolean v;
    public final TextPaint w;
    public final TextPaint x;
    public final zj9 y;
    public final lp3 z;

    public cu9(int i, int i2, yxb yxbVar) {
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
        this.y = new zj9(null);
        this.z = new lp3((byte) 8);
        this.K = new RectF();
        this.b = null;
        this.a = i;
        this.B = i2;
        this.D = yxbVar;
        this.M = goa.S0;
        this.N = bm.p;
        textPaint.setTextSize(bm.M(r6));
        textPaint2.setTextSize(bm.M(this.M));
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
            return endsWith ? str : io4.o(str, ".");
        }
        if (TLObject.hasFlag(pageListOrderedItem.flags, 8)) {
            return ps9.k(new StringBuilder(), pageListOrderedItem.value, ".");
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
            arrayList.add((vs9) arrayList2.get(arrayList.size()));
        }
    }

    public static SpannableStringBuilder Z(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (zt9 zt9Var : (zt9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zt9.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(zt9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(zt9Var);
            if (spanEnd > spanStart) {
                int i = zt9Var.b;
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
                    vwb vwbVar = new vwb();
                    vwbVar.a = i2;
                    spannableStringBuilder.setSpan(new wwb(vwbVar, 0), spanStart, spanEnd, 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static void a(StringBuilder sb, CharSequence charSequence, int i, int i2, boolean z) {
        if (i2 > i) {
            SpannableStringBuilder Z = Z(charSequence.subSequence(i, i2));
            StringBuilder sb2 = new StringBuilder();
            qr9.g(sb2, Z);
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
            sb.append(((Boolean) io4.l(1, arrayList)).booleanValue() ? "</ol>" : "</ul>");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0530, code lost:
    
        if (r12[r5] > r12[r14]) goto L153;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static sa7[] e(float[] fArr) {
        sa7 sa7Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        int length = fArr.length;
        sa7[] sa7VarArr = new sa7[length];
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
                sa7 sa7Var2 = new sa7();
                sa7VarArr[i7] = sa7Var2;
                sa7Var2.g = f4;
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
            int M = bm.M(120.0f);
            float M2 = bm.M(120.0f);
            Point point = bm.q;
            int min = (int) (M2 / (Math.min(point.x, point.y) / 1000.0f));
            int M3 = (int) (bm.M(40.0f) / (Math.min(point.x, point.y) / 1000.0f));
            float f6 = 814.0f;
            float M4 = bm.M(100.0f) / 814.0f;
            if (length == 1) {
                sa7VarArr[0].a(Math.round(Math.min(1000.0f / r0.g, 407.0f)) / 814.0f, 0, 0, 0, 0, 1000, 15);
                return sa7VarArr;
            }
            int i8 = 2;
            int i9 = 1;
            int i10 = 3;
            if (!z && (length == 2 || length == 3 || length == 4)) {
                if (length == 2) {
                    sa7 sa7Var3 = sa7VarArr[0];
                    sa7 sa7Var4 = sa7VarArr[1];
                    String sb2 = sb.toString();
                    if (sb2.equals("ww") && f5 > 1.7199017f) {
                        if (sa7Var3.g - sa7Var4.g < 0.2f) {
                            float round = Math.round(Math.min(1000.0f / r7, Math.min(1000.0f / r11, 407.0f))) / 814.0f;
                            sa7Var3.a(round, 0, 0, 0, 0, 1000, 7);
                            sa7Var4.a(round, 0, 0, 1, 1, 1000, 11);
                            return sa7VarArr;
                        }
                    }
                    if (sb2.equals("ww") || sb2.equals("qq")) {
                        float round2 = Math.round(Math.min(500.0f / sa7Var3.g, Math.min(500.0f / sa7Var4.g, 814.0f))) / 814.0f;
                        sa7Var3.a(round2, 0, 0, 0, 0, 500, 13);
                        sa7Var4.a(round2, 1, 1, 0, 0, 500, 14);
                        return sa7VarArr;
                    }
                    float f7 = sa7Var3.g;
                    int max = (int) Math.max(400.0f, Math.round((1000.0f / f7) / ((1.0f / sa7Var4.g) + (1.0f / f7))));
                    int i11 = 1000 - max;
                    if (i11 < min) {
                        max -= min - i11;
                    } else {
                        min = i11;
                    }
                    float min2 = Math.min(814.0f, Math.round(Math.min(min / sa7Var3.g, max / sa7Var4.g))) / 814.0f;
                    sa7Var3.a(min2, 0, 0, 0, 0, min, 13);
                    sa7Var4.a(min2, 1, 1, 0, 0, max, 14);
                    return sa7VarArr;
                }
                if (length == 3) {
                    sa7 sa7Var5 = sa7VarArr[0];
                    sa7 sa7Var6 = sa7VarArr[1];
                    sa7 sa7Var7 = sa7VarArr[2];
                    if (sb.charAt(0) != 'n') {
                        float round3 = Math.round(Math.min(1000.0f / sa7Var5.g, 537.24005f)) / 814.0f;
                        sa7Var5.a(round3, 0, 1, 0, 0, 1000, 7);
                        float min3 = Math.min(814.0f - round3, Math.round(Math.min(500.0f / sa7Var6.g, 500.0f / sa7Var7.g))) / 814.0f;
                        float f8 = min3 < M4 ? M4 : min3;
                        sa7Var6.a(f8, 0, 0, 1, 1, 500, 9);
                        sa7Var7.a(f8, 1, 1, 1, 1, 500, 10);
                        return sa7VarArr;
                    }
                    float f9 = sa7Var6.g;
                    float min4 = Math.min(407.0f, Math.round((f9 * 1000.0f) / (sa7Var7.g + f9)));
                    int max2 = (int) Math.max(min, Math.min(500.0f, Math.round(Math.min(sa7Var7.g * min4, sa7Var6.g * r4))));
                    sa7Var5.a(1.0f, 0, 0, 0, 1, Math.round(Math.min((sa7Var5.g * 814.0f) + M3, 1000 - max2)), 13);
                    sa7Var6.a((814.0f - min4) / 814.0f, 1, 1, 0, 0, max2, 6);
                    sa7Var7.a(min4 / 814.0f, 1, 1, 1, 1, max2, 10);
                    return sa7VarArr;
                }
                sa7 sa7Var8 = sa7VarArr[0];
                sa7 sa7Var9 = sa7VarArr[1];
                sa7 sa7Var10 = sa7VarArr[2];
                sa7 sa7Var11 = sa7VarArr[3];
                if (sb.charAt(0) != 'w') {
                    int max3 = Math.max(min, Math.round(814.0f / ((1.0f / sa7Var11.g) + ((1.0f / sa7Var10.g) + (1.0f / sa7Var9.g)))));
                    float f10 = M;
                    float f11 = max3;
                    float min5 = Math.min(0.33f, Math.max(f10, f11 / sa7Var9.g) / 814.0f);
                    float min6 = Math.min(0.33f, Math.max(f10, f11 / sa7Var10.g) / 814.0f);
                    float f12 = (1.0f - min5) - min6;
                    sa7Var8.a(min5 + min6 + f12, 0, 0, 0, 2, Math.round(Math.min((sa7Var8.g * 814.0f) + M3, 1000 - max3)), 13);
                    sa7Var9.a(min5, 1, 1, 0, 0, max3, 6);
                    sa7Var10.a(min6, 1, 1, 1, 1, max3, 2);
                    sa7Var11.a(f12, 1, 1, 2, 2, max3, 10);
                    return sa7VarArr;
                }
                float round4 = Math.round(Math.min(1000.0f / sa7Var8.g, 537.24005f)) / 814.0f;
                sa7Var8.a(round4, 0, 2, 0, 0, 1000, 7);
                float round5 = Math.round(1000.0f / ((sa7Var9.g + sa7Var10.g) + sa7Var11.g));
                float f13 = min;
                int max4 = (int) Math.max(f13, Math.min(400.0f, sa7Var9.g * round5));
                int max5 = (int) Math.max(Math.max(f13, 330.0f), sa7Var11.g * round5);
                int i12 = (1000 - max4) - max5;
                if (i12 < bm.M(58.0f)) {
                    int M5 = bm.M(58.0f) - i12;
                    i12 = bm.M(58.0f);
                    int i13 = M5 / 2;
                    max4 -= i13;
                    max5 -= M5 - i13;
                }
                int i14 = max4;
                float min7 = Math.min(814.0f - round4, round5) / 814.0f;
                float f14 = min7 < M4 ? M4 : min7;
                sa7Var9.a(f14, 0, 0, 1, 1, i14, 9);
                sa7Var10.a(f14, 1, 1, 1, 1, i12, 8);
                sa7Var11.a(f14, 2, 2, 1, 1, max5, 10);
                return sa7VarArr;
            }
            float[] fArr2 = new float[length];
            for (int i15 = 0; i15 < length; i15++) {
                float f15 = sa7VarArr[i15].g;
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
                    sa7VarArr[i40].a(0.4f, 0, 0, i41, i40, 1000, 3);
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
                    sa7 sa7Var12 = null;
                    int i45 = i42;
                    int i46 = i32;
                    int i47 = 1000;
                    while (i46 < i44) {
                        int i48 = (int) (fArr2[i45] * f21);
                        int i49 = i47 - i48;
                        sa7 sa7Var13 = sa7VarArr[i45];
                        int i50 = i43 == 0 ? 4 : i32;
                        if (i43 == iArr2.length - 1) {
                            i50 |= 8;
                        }
                        if (i46 == 0) {
                            i50 |= 1;
                        }
                        if (i46 == i44 - 1) {
                            i50 |= 2;
                            sa7Var = sa7Var13;
                        } else {
                            sa7Var = sa7Var12;
                        }
                        sa7Var13.a(Math.max(M4, f21 / f16), i46, i46, i43, i43, i48, i50);
                        i45++;
                        i46++;
                        i47 = i49;
                        sa7Var12 = sa7Var;
                    }
                    if (sa7Var12 != null) {
                        sa7Var12.e += i47;
                        sa7Var12.i += i47;
                    }
                    i43++;
                    i42 = i45;
                }
            }
        }
        return sa7VarArr;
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
            if (!hv9.j(textdiff.text)) {
                x(textdiff.text, sb);
                return;
            } else {
                if (hv9.j(textdiff.old_text)) {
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

    public static vwb y(int i) {
        vwb vwbVar = new vwb();
        vwbVar.a = i;
        return vwbVar;
    }

    public static boolean z(TLRPC.PeerColor peerColor) {
        return (peerColor instanceof TLRPC.TL_peerColorCollectible) || ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 1) != 0);
    }

    public final boolean A() {
        yd2 yd2Var = this.E;
        return yd2Var != null && yd2Var.mb > 0;
    }

    public final boolean B() {
        xm xmVar;
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.n;
                if (i >= arrayList.size()) {
                    break;
                }
                pwb pwbVar = (pwb) arrayList.get(i);
                if ((pwbVar instanceof bu9) && (xmVar = ((bu9) pwbVar).F) != null && !xmVar.a.isEmpty()) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final boolean C() {
        ab7 ab7Var = this.b;
        return (ab7Var == null || !ab7Var.R2() || ab7Var.Q3()) ? false : true;
    }

    public final boolean D() {
        ab7 ab7Var = this.b;
        return ab7Var != null && ab7Var.Q3();
    }

    public final boolean E() {
        gp7 gp7Var = this.r;
        return gp7Var == null || !gp7Var.h;
    }

    public final boolean F() {
        yd2 yd2Var = this.E;
        return yd2Var != null && yd2Var.M2();
    }

    public final boolean G() {
        pwb[] M;
        ys9 ys9Var = this.W;
        if (ys9Var != null && (M = ys9Var.M()) != null) {
            for (pwb pwbVar : M) {
                if (pwbVar instanceof bu9) {
                    bu9 bu9Var = (bu9) pwbVar;
                    if (bu9Var.N != null || bu9Var.R != null) {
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

    public final void I(cu9 cu9Var) {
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
                ys9 ys9Var = (ys9) arrayList.get(i2);
                View view2 = ys9Var.Y;
                if (view2 != null && view2 == view) {
                    ys9Var.W();
                    CheckBoxBase checkBoxBase = ys9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    ys9Var.Y = null;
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
        this.M = goa.S0;
        this.N = bm.p;
        this.w.setTextSize(bm.M(goa.S0));
        this.x.setTextSize(bm.M(goa.S0));
        this.d = false;
        this.c = null;
        ab7 ab7Var = this.b;
        if (ab7Var == null || ab7Var.k == null || ab7Var.E0() == null) {
            return;
        }
        TL_iv.RichMessage E0 = ab7Var.E0();
        this.c = E0;
        this.d = E0.part;
        this.P = cu9Var;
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
            ys9 j = j(pageBlock2, 0, new Rect(), 0, N(i5, arrayList2));
            for (int i6 = size; i6 < arrayList.size(); i6++) {
                ((ys9) arrayList.get(i6)).M = str6;
                ((ys9) arrayList.get(i6)).N = pageblockgroup4 != null && pageblockgroup4.no_animate;
            }
            if ((j instanceof st9) && (((z = pageBlock2 instanceof TL_iv.pageBlockParagraph)) || o.H(pageBlock2))) {
                st9 st9Var = (st9) j;
                st9Var.k0((i5 == 0 && z) ? 0 : st9Var.c0, i5 == arrayList2.size() + (-1) ? 0 : st9Var.d0);
            }
            i5++;
            str3 = str6;
            pageblockgroup3 = pageblockgroup;
            str4 = str2;
            i = 0;
        }
        int i7 = 0;
        while (i7 < arrayList.size()) {
            ys9 ys9Var2 = (ys9) arrayList.get(i7);
            if ((ys9Var2 instanceof st9) && ys9Var2.w > 0) {
                int i8 = i7 + 1;
                ((st9) ys9Var2).k0(bm.M(i7 > 0 && ((ys9) arrayList.get(i7 + (-1))).w > 0 ? 3.0f : 6.0f), bm.M(i8 < arrayList.size() && ((ys9) arrayList.get(i8)).w > 0 ? 3.0f : 6.0f));
            }
            i7++;
        }
        this.P = null;
        if (this.r != null) {
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                ((ys9) arrayList.get(i9)).L = this.r;
            }
            this.r.k(p());
        }
        if (view != null) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                ((ys9) arrayList.get(i10)).o(view);
            }
        }
        P();
        W();
    }

    public final boolean K(TL_iv.RichMessage richMessage, int i) {
        return (this.c == richMessage && this.M == goa.S0 && Math.abs(this.N - bm.p) <= 0.1f && i == this.B) ? false : true;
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
        if (X && (arrayList.get(0) instanceof jv9)) {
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
                                e61 e61Var = this.G;
                                if (e61Var != null) {
                                    e61Var.c(true);
                                    return true;
                                }
                                return true;
                            }
                        } else if (this.L) {
                            if (actionMasked == 2) {
                                if (!rectF.contains(x, y)) {
                                    e61 e61Var2 = this.G;
                                    if (e61Var2 != null) {
                                        e61Var2.c(false);
                                    }
                                    this.L = false;
                                    return true;
                                }
                            } else if (actionMasked == 1 || actionMasked == 3) {
                                e61 e61Var3 = this.G;
                                if (e61Var3 != null) {
                                    e61Var3.c(false);
                                }
                                boolean z = actionMasked == 1 && rectF.contains(x, y);
                                this.L = false;
                                if (z && this.F != null && this.E != null) {
                                    View view = this.Q;
                                    if (view != null) {
                                        view.performHapticFeedback(3, 2);
                                    }
                                    this.F.E(this.E);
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
                            ys9 ys9Var = (ys9) arrayList.get(i2);
                            if (ys9Var.T()) {
                                int J = ys9Var.J();
                                float f2 = i3;
                                if (y2 < f2 || y2 >= i3 + J) {
                                    i3 += J;
                                } else {
                                    motionEvent.offsetLocation(0.0f, -i3);
                                    boolean g0 = ys9Var.g0(motionEvent);
                                    motionEvent.offsetLocation(0.0f, f2);
                                    if (g0) {
                                        this.W = ys9Var;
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
                vs9 vs9Var = (vs9) obj;
                if (i >= vs9Var.a && i <= vs9Var.b) {
                    arrayList.add(vs9Var);
                }
            }
            Collections.sort(arrayList, new ns7((byte) 19));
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
            this.C = Math.max(this.C, ((ys9) arrayList.get(i)).L());
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ys9 ys9Var = (ys9) arrayList.get(i2);
            if (ys9Var instanceof rt9) {
                rt9 rt9Var = (rt9) ys9Var;
                int i3 = this.C;
                int i4 = rt9Var.h0;
                int i5 = rt9Var.g0;
                Rect rect = rt9Var.b;
                int max = Math.max(i4, Math.min(i5, Math.max(0, (i3 - rect.left) - rect.right)));
                rt9Var.i0 = max;
                ctb ctbVar = rt9Var.a0;
                ctbVar.setRenderWidth(max);
                rt9Var.j0 = ctbVar.getRenderHeight();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ys9 ys9Var2 = (ys9) arrayList.get(i7);
            boolean T = ys9Var2.T();
            ys9Var2.P = i6;
            ys9Var2.Q = 0;
            ys9Var2.T = T;
            Rect rect2 = ys9Var2.b;
            ys9Var2.a0(rect2.left, rect2.top + i6, i7);
            if (T) {
                pwb[] M = ys9Var2.M();
                if (M != null) {
                    for (pwb pwbVar : M) {
                        if (pwbVar != null && pwbVar.a() != null) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            arrayList3.add(Integer.valueOf(sb.length()));
                            arrayList4.add(Integer.valueOf(i7));
                            arrayList2.add(pwbVar);
                            CharSequence text = pwbVar.a().getText();
                            if (text != null) {
                                sb.append(text);
                            }
                        }
                    }
                }
                int J = ys9Var2.J();
                ys9Var2.Q = J;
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
            ys9 ys9Var = (ys9) arrayList.get(i3);
            if (ys9Var instanceof et9) {
                et9 et9Var = (et9) ys9Var;
                bu9 bu9Var = et9Var.a0;
                bu9Var.c = (bm.M(53.0f) + (et9Var.V - et9Var.a.S)) - bu9Var.f;
            }
            i3++;
        }
    }

    public final void S(yd2 yd2Var, sd2 sd2Var) {
        this.E = yd2Var;
        this.F = sd2Var;
    }

    public final void T(CharacterStyle characterStyle, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (!(characterStyle instanceof zt9)) {
            spannableStringBuilder.setSpan(characterStyle, i, i2, 33);
            return;
        }
        int i3 = ((zt9) characterStyle).b;
        zt9[] zt9VarArr = (zt9[]) spannableStringBuilder.getSpans(i, i2, zt9.class);
        if (zt9VarArr == null || zt9VarArr.length <= 0) {
            U(spannableStringBuilder, i, i2, i3);
            return;
        }
        Arrays.sort(zt9VarArr, Comparator$-CC.comparingInt(new ap1(spannableStringBuilder, (byte) 2)));
        for (int i4 = 0; i4 < zt9VarArr.length; i4++) {
            int spanStart = spannableStringBuilder.getSpanStart(zt9VarArr[i4]);
            int spanEnd = spannableStringBuilder.getSpanEnd(zt9VarArr[i4]);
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
            spannableStringBuilder.setSpan(new zt9(this, i3, ((URLSpan[]) spannableStringBuilder.getSpans(i, nextSpanTransition, URLSpan.class)).length > 0), i, nextSpanTransition, 33);
            i = nextSpanTransition;
        }
    }

    public final void V(gp7 gp7Var) {
        this.r = gp7Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            ((ys9) arrayList.get(i)).L = gp7Var;
            arrayList.get(i);
            ((ys9) arrayList.get(i)).getClass();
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
            ((ys9) arrayList.get(i)).e0();
            i++;
        }
    }

    public final boolean X() {
        ArrayList arrayList = this.g;
        if (arrayList.isEmpty()) {
            return false;
        }
        ys9 ys9Var = (ys9) arrayList.get(0);
        return (ys9Var instanceof lt9) || (ys9Var instanceof xt9) || (ys9Var instanceof dt9) || (ys9Var instanceof pt9) || (ys9Var instanceof jv9);
    }

    public final void a0(int i) {
        bu9 bu9Var;
        View view;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 >= arrayList.size()) {
                return;
            }
            pwb pwbVar = (pwb) arrayList.get(i2);
            if ((pwbVar instanceof bu9) && (view = (bu9Var = (bu9) pwbVar).T) != null) {
                bn.release(view, bu9Var.F);
                bu9Var.F = null;
                bu9Var.F = bn.update(i, bu9Var.T, bu9Var.a.v && !bu9Var.w, (xm) null, bu9Var.b);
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
            ((ys9) arrayList.get(i)).o(view);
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
        ab7 ab7Var = this.b;
        if (ab7Var == null || ab7Var.Q3() || ab7Var.T5()) {
            return;
        }
        boolean z = true;
        if (ab7Var.e1 < 0 && ab7Var.g1 == null && (!ab7Var.s4() || (peerColor = ab7Var.Z0) == null || peerColor.color == -1)) {
            TLRPC.Message message = ab7Var.k;
            int i = this.a;
            if (message != null && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                long n = si3.n(peer);
                z = n >= 0 ? false : false;
            } else if (si3.B(ab7.B0(message)) || ab7Var.r3()) {
                if (user != null) {
                }
            } else {
                if (ab7Var.p3() && chat != null) {
                    if (chat.signature_profiles) {
                        long a1 = ab7Var.a1();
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
        yxb yxbVar = this.D;
        this.y.p(cyb.u0(cyb.xi, this.D), yxbVar != null ? yxbVar.a() : cyb.I.o());
    }

    public final void f(View view) {
        View view2 = this.Q;
        if (view2 != view || view2 == null) {
            return;
        }
        bza bzaVar = this.R;
        if (bzaVar != null) {
            bzaVar.b(view);
            this.R = null;
        }
        this.Q = null;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                break;
            }
            ys9 ys9Var = (ys9) arrayList.get(i);
            View view3 = ys9Var.Y;
            if (view3 != null && view3 == view) {
                ys9Var.W();
                CheckBoxBase checkBoxBase = ys9Var.r;
                if (checkBoxBase != null) {
                    checkBoxBase.l = false;
                }
                ys9Var.Y = null;
            }
            i++;
        }
        if (view == this.E) {
            this.E = null;
            this.F = null;
        }
    }

    public final void g(Canvas canvas, int i, int i2, fe2 fe2Var) {
        float f;
        float f2;
        cu9 cu9Var;
        fe2 fe2Var2;
        sd2 sd2Var;
        R(i, i2);
        this.w.linkColor = cyb.u0(D() ? cyb.Sc : cyb.Rc, this.D);
        boolean z = this.d;
        int min = Math.min(this.A, bm.M(900.0f));
        if (z) {
            canvas.saveLayerAlpha(-i, 0.0f, this.C + i2, min, rv7.d4, 31);
        }
        yd2 yd2Var = this.E;
        boolean z2 = yd2Var != null && yd2Var.Mc > 0;
        if (z2) {
            float f3 = yd2Var.Kc - yd2Var.u0;
            f2 = yd2Var.Mc + f3;
            f = f3;
            fe2Var2 = fe2Var;
            cu9Var = this;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            cu9Var = this;
            fe2Var2 = fe2Var;
        }
        cu9Var.h(canvas, fe2Var2, z2, f, f2);
        if (z) {
            RectF rectF = bm.P;
            rectF.set(-i, min - bm.M(32.0f), this.C + i2, min);
            this.z.q(canvas, rectF, 3, 1.0f);
            canvas.restore();
            int u0 = cyb.u0(D() ? cyb.Ib : cyb.vd, this.D);
            if (this.I == null) {
                this.I = new tub(hi6.M0(2131744973, null), 16.0f, bm.o());
            }
            e61 e61Var = this.G;
            if (e61Var == null) {
                this.G = new e61(this.Q, 1.5f, 2.0f);
            } else {
                View view = e61Var.a;
                View view2 = this.Q;
                if (view != view2) {
                    e61Var.a = view2;
                }
            }
            Paint paint = this.H;
            if (paint == null) {
                paint = new Paint(1);
                this.H = paint;
            }
            paint.setColor(cyb.p1(0.1f, u0));
            float M = bm.M(42.0f);
            float f4 = this.I.c;
            float M2 = ((this.C + this.S) + this.T) - bm.M(24.0f);
            int i3 = this.C;
            float f5 = (((i3 + r13) + this.T) / 2.0f) - this.S;
            float M3 = bm.M(4.0f) + min;
            float f6 = M2 / 2.0f;
            RectF rectF2 = this.K;
            rectF2.set(f5 - f6, M3, f5 + f6, M + M3);
            yd2 yd2Var2 = this.E;
            boolean z3 = (yd2Var2 == null || (sd2Var = this.F) == null || !sd2Var.B1(yd2Var2, 7)) ? false : true;
            nh6 nh6Var = this.J;
            if (nh6Var != null && !z3 && !nh6Var.c() && !this.J.d()) {
                this.J.a();
            }
            nh6 nh6Var2 = this.J;
            if (nh6Var2 == null) {
                if (z3) {
                    nh6 nh6Var3 = new nh6();
                    this.J = nh6Var3;
                    nh6Var3.x.setStrokeWidth(bm.M(1.25f));
                    this.J.D = true;
                }
            } else if (z3 && (nh6Var2.c() || this.J.d())) {
                nh6 nh6Var4 = this.J;
                nh6Var4.b = -1L;
                nh6Var4.c = -1L;
            }
            nh6 nh6Var5 = this.J;
            if (nh6Var5 != null) {
                nh6Var5.h(cyb.p1(0.1f, u0), cyb.p1(0.3f, u0), cyb.p1(0.3f, u0), cyb.p1(1.2f, u0));
            }
            float a = this.G.a(0.075f);
            boolean z4 = a != 1.0f;
            if (z4) {
                canvas.save();
                canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            }
            canvas.drawRoundRect(rectF2, bm.M(8.0f), bm.M(8.0f), this.H);
            nh6 nh6Var6 = this.J;
            if (nh6Var6 != null && !nh6Var6.c()) {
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

    public final void h(Canvas canvas, fe2 fe2Var, boolean z, float f, float f2) {
        View view;
        float f3;
        float f4;
        Canvas canvas2;
        et9 et9Var;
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
                vs9 vs9Var = (vs9) arrayList.get(i4);
                int r = r(vs9Var.a, fe2Var);
                int i6 = vs9Var.b;
                ArrayList arrayList2 = this.g;
                float f10 = 4.0f;
                if (i6 < 0 || i6 >= arrayList2.size() || fe2Var == null || !(this.s || this.u)) {
                    int i7 = i3;
                    int i8 = i7;
                    while (true) {
                        if (i7 >= arrayList2.size()) {
                            i2 = this.A;
                            break;
                        }
                        ys9 ys9Var = (ys9) arrayList2.get(i7);
                        boolean T = ys9Var.T();
                        Rect rect = ys9Var.b;
                        if (T) {
                            float f11 = f10;
                            int J2 = ((fe2Var == null || !(this.s || this.u)) ? ys9Var.J() : bm.X1(Math.max(f8, Math.min(1.0f, fe2Var.L1)), ys9Var.S, ys9Var.Q)) + i8;
                            if (i7 != i6 || rect.bottom <= bm.M(f11)) {
                                f7 = f11;
                            } else {
                                f7 = f11;
                                J2 = ps9.f(f7, rect.bottom, J2);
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
                    float max = Math.max(f8, Math.min(1.0f, fe2Var.L1));
                    ys9 ys9Var2 = (ys9) arrayList2.get(i6);
                    int d = o40.d(4.0f, ys9Var2.b.bottom, i3);
                    float f12 = (ys9Var2.R + ys9Var2.S) - (ys9Var2.U ? d : i3);
                    float f13 = ys9Var2.P + ys9Var2.Q;
                    if (!ys9Var2.T) {
                        d = i3;
                    }
                    i2 = Math.round(bm.U1(f12, f13 - d, max));
                }
                int i9 = vs9Var.b;
                ArrayList arrayList3 = this.g;
                float f14 = 1.0f;
                for (int i10 = vs9Var.a; i10 < Math.min(i9 + 1, arrayList3.size()); i10++) {
                    ys9 ys9Var3 = (ys9) arrayList3.get(i10);
                    if (ys9Var3.T()) {
                        f14 *= ys9Var3.A();
                    }
                }
                int M = bm.M(3.0f) * vs9Var.d;
                int i11 = vs9Var.e + M;
                int i12 = M + vs9Var.f;
                if (i2 - r > i11 + i12) {
                    r += i11;
                    i2 -= i12;
                }
                RectF rectF = bm.P;
                rectF.set(vs9Var.c, r, this.C - bm.M(vs9Var.d * 12), i2);
                canvas3.save();
                canvas3.scale(f14, f14, rectF.centerX(), rectF.centerY());
                float floor = (float) Math.floor(goa.U0 / 3.0f);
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
            ys9 ys9Var4 = (ys9) this.g.get(i13);
            if ((ys9Var4 instanceof nt9) && (ys9Var4.T || ys9Var4.U)) {
                nt9 nt9Var = (nt9) ys9Var4;
                int r2 = nt9Var.Z.r();
                bu9 bu9Var = nt9Var.a0;
                int max2 = Math.max(r2, bu9Var != null ? bu9Var.r() : 0);
                if (max2 > 0) {
                    boolean z2 = fe2Var != null && (this.s || this.u);
                    float max3 = z2 ? Math.max(0.0f, Math.min(f9, fe2Var.L1)) : f9;
                    float U1 = z2 ? bm.U1(nt9Var.U ? f9 : 0.0f, nt9Var.T ? f9 : 0.0f, max3) : nt9Var.T ? f9 : 0.0f;
                    if (U1 > 0.0f) {
                        float f15 = ((this.C + this.T) - this.S) / 2.0f;
                        float f16 = max2 / 2.0f;
                        float M2 = (f15 - f16) - bm.M(30.0f);
                        float M3 = f15 + f16 + bm.M(30.0f);
                        if (z2) {
                            f6 = bm.U1(nt9Var.R, nt9Var.P, max3);
                            J = bm.X1(max3, nt9Var.S, nt9Var.Q);
                        } else {
                            f6 = nt9Var.P;
                            J = nt9Var.J();
                        }
                        float M4 = bm.M(8.0f) + f6;
                        float M5 = (f6 + J) - bm.M(8.0f);
                        if (M5 > M4) {
                            RectF rectF2 = bm.P;
                            rectF2.set(M2, M4, M3, M5);
                            float floor2 = (float) Math.floor(goa.U0 / 2.0f);
                            this.y.d(canvas3, rectF2, floor2, floor2, floor2, U1, false, false);
                            Drawable drawable = this.i;
                            if (drawable == null) {
                                drawable = a.b.getDrawable(R.drawable.mini_quote).mutate();
                                this.i = drawable;
                            }
                            drawable.setColorFilter(this.y.h(), PorterDuff.Mode.SRC_IN);
                            this.i.setAlpha((int) (U1 * 255.0f));
                            int intrinsicWidth = this.i.getIntrinsicWidth();
                            int intrinsicHeight = this.i.getIntrinsicHeight();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i14 = (int) M2;
                            int i15 = (int) M4;
                            i = i13;
                            this.i.setBounds(bm.M(8.0f) + i14, bm.M(7.0f) + i15, ps9.v(8.0f, i14, intrinsicWidth), ps9.v(7.0f, i15, intrinsicHeight));
                            canvas3.scale(-1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i16 = (int) M3;
                            int i17 = (int) M5;
                            this.i.setBounds(d37.x(8.0f, i16, intrinsicWidth), d37.x(7.0f, i17, intrinsicHeight), i16 - bm.M(8.0f), i17 - bm.M(7.0f));
                            canvas3.scale(1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            this.i.setAlpha(rv7.d4);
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
        ab7 ab7Var = this.b;
        boolean z3 = this.O || (ab7Var != null && lj7.s1(this.a).l4.A(ab7Var));
        if (z3 || this.U != null) {
            gn gnVar = this.U;
            if (gnVar == null) {
                gn gnVar2 = new gn(0L, 350L, f73.h);
                this.U = gnVar2;
                gnVar = gnVar2;
            }
            float e = gnVar.e(false, z3 ? 1.0f : 0.0f);
            this.V = e;
            if (e > 0.0f && (view = this.Q) != null) {
                view.invalidate();
            }
        } else {
            this.V = 0.0f;
        }
        if (fe2Var == null || !(this.s || this.u)) {
            f3 = 1.0f;
            f4 = 1.0f;
        } else {
            f3 = 1.0f;
            f4 = Math.max(0.0f, Math.min(1.0f, fe2Var.L1));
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
                ys9 ys9Var5 = (ys9) arrayList4.get(i18);
                if (ys9Var5 instanceof et9) {
                    et9 et9Var2 = (et9) ys9Var5;
                    et9Var2.g0 = bm.U1(et9Var2.R, et9Var2.P, f4) + et9Var2.J();
                    int i19 = i18 + 1;
                    while (true) {
                        if (i19 >= arrayList4.size()) {
                            f5 = Float.MAX_VALUE;
                            break;
                        }
                        ys9 ys9Var6 = (ys9) arrayList4.get(i19);
                        do {
                            ys9Var6 = ys9Var6.O;
                            if (ys9Var6 == null) {
                                f5 = bm.U1(((ys9) arrayList4.get(i19)).R, ((ys9) arrayList4.get(i19)).P, f4);
                                break;
                            }
                        } while (ys9Var6 != et9Var2);
                        i19++;
                    }
                    et9Var2.h0 = f5;
                }
            }
        }
        ArrayList arrayList5 = this.g;
        for (int i20 = 0; i20 < arrayList5.size(); i20++) {
            ys9 ys9Var7 = (ys9) arrayList5.get(i20);
            if (ys9Var7 instanceof tt9) {
                tt9 tt9Var = (tt9) ys9Var7;
                tt9Var.l0 = bm.U1(tt9Var.k0 ? 1.0f : 0.0f, tt9Var.j0 ? 1.0f : 0.0f, f4);
                tt9Var.m0 = bm.X1(f4, tt9Var.S, tt9Var.Q);
            }
        }
        int i21 = 0;
        while (i21 < this.g.size()) {
            ys9 ys9Var8 = (ys9) this.g.get(i21);
            if (ys9Var8.T || ys9Var8.U) {
                float U12 = bm.U1(ys9Var8.R, ys9Var8.P, f4);
                boolean z7 = ys9Var8 instanceof ft9;
                float U13 = z7 ? 1.0f : bm.U1(ys9Var8.U ? 1.0f : 0.0f, ys9Var8.T ? 1.0f : 0.0f, f4);
                if (U13 > 0.0f) {
                    int J3 = ys9Var8.J();
                    if (!z5 || (J3 + U12 > f && U12 < f2)) {
                        canvas3.save();
                        if (z6 && (et9Var = ys9Var8.O) != null && !z7) {
                            float f17 = -3.4028235E38f;
                            float f18 = Float.MAX_VALUE;
                            for (et9Var = ys9Var8.O; et9Var != null; et9Var = et9Var.O) {
                                f17 = Math.max(f17, et9Var.g0);
                                f18 = Math.min(f18, et9Var.h0);
                            }
                            if (f18 <= f17) {
                                canvas3.restore();
                            } else {
                                canvas3.clipRect(-this.S, f17, this.C + this.T, f18);
                            }
                        }
                        canvas3.translate(0.0f, U12);
                        if (U13 < 1.0f) {
                            canvas2 = canvas3;
                            int saveLayerAlpha = canvas2.saveLayerAlpha(-this.S, 0.0f, this.C + this.T, J3, (int) (U13 * 255.0f), 31);
                            ys9Var8.u(canvas2);
                            canvas2.restoreToCount(saveLayerAlpha);
                        } else {
                            canvas2 = canvas3;
                            ys9Var8.u(canvas2);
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
            ys9 ys9Var = (ys9) arrayList.get(i);
            if (ys9Var.T) {
                canvas.save();
                canvas.translate(0.0f, ys9Var.P);
                ys9Var.t(canvas, colorFilter);
                canvas.restore();
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v121 */
    /* JADX WARN: Type inference failed for: r0v69, types: [st9, tt9] */
    /* JADX WARN: Type inference failed for: r0v96, types: [int] */
    public final ys9 j(TL_iv.PageBlock pageBlock, int i, Rect rect, int i2, boolean z) {
        int i3;
        TLRPC.Document s;
        TL_iv.pageBlockBlockquote pageblockblockquote;
        ot9 ot9Var;
        int i4;
        int i5;
        int i6;
        cu9 cu9Var;
        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks;
        ys9 ys9Var;
        TL_iv.PageBlock pageBlock2;
        cu9 cu9Var2;
        boolean N;
        cu9 cu9Var3 = this;
        Rect rect2 = rect;
        int i7 = rect2.left + rect2.right;
        int i8 = cu9Var3.B;
        if (i7 < i8) {
            boolean z2 = false;
            int i9 = 0;
            if (pageBlock instanceof TL_iv.pageBlockGroup) {
                ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(((TL_iv.pageBlockGroup) pageBlock).blocks);
                if (unwrap != null) {
                    ys9 ys9Var2 = null;
                    while (i9 < unwrap.size()) {
                        TL_iv.PageBlock pageBlock3 = unwrap.get(i9);
                        if (i9 == 0) {
                            cu9 cu9Var4 = cu9Var3;
                            pageBlock2 = pageBlock3;
                            cu9Var2 = cu9Var4;
                            N = z;
                        } else {
                            cu9 cu9Var5 = cu9Var3;
                            pageBlock2 = pageBlock3;
                            cu9Var2 = cu9Var5;
                            N = N(i9, unwrap);
                        }
                        ys9 j = cu9Var2.j(pageBlock2, i, rect2, i2, N);
                        cu9 cu9Var6 = cu9Var2;
                        if (j != null) {
                            ys9Var2 = j;
                        }
                        i9++;
                        cu9Var3 = cu9Var6;
                        rect2 = rect;
                    }
                    return ys9Var2;
                }
            } else {
                int i10 = i2;
                boolean z3 = pageBlock instanceof TL_iv.pageBlockThinking;
                ArrayList arrayList = cu9Var3.g;
                if (z3) {
                    vt9 vt9Var = new vt9(cu9Var3, new Rect(), i8, cu9Var3.l(pageBlock.text, 0));
                    arrayList.add(vt9Var);
                    return vt9Var;
                }
                if (o.H(pageBlock) || (pageBlock instanceof TL_iv.pageBlockFooter) || (pageBlock instanceof TL_iv.pageBlockParagraph)) {
                    boolean H = o.H(pageBlock);
                    st9 st9Var = new st9(cu9Var3, rect, i8, cu9Var3.l(pageBlock.text, Q(i10, q(pageBlock))));
                    if (H) {
                        st9Var.k0(bm.M(10.0f), bm.M(6.0f));
                    } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        st9Var.k0(z ? 0 : bm.M(6.0f), bm.M(6.0f));
                    }
                    st9Var.G = pageBlock instanceof TL_iv.pageBlockHeading1 ? 2131754015 : pageBlock instanceof TL_iv.pageBlockHeading2 ? 2131754014 : pageBlock instanceof TL_iv.pageBlockHeading3 ? 2131754013 : pageBlock instanceof TL_iv.pageBlockHeading4 ? 2131754012 : pageBlock instanceof TL_iv.pageBlockHeading5 ? 2131754011 : pageBlock instanceof TL_iv.pageBlockHeading6 ? 2131754010 : pageBlock instanceof TL_iv.pageBlockFooter ? 2131754017 : 0;
                    arrayList.add(st9Var);
                    return st9Var;
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                    cu9 cu9Var7 = cu9Var3.P;
                    if (cu9Var7 != null) {
                        ArrayList arrayList2 = cu9Var7.g;
                        int size = arrayList2.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList2.get(i11);
                            i11++;
                            ys9 ys9Var3 = (ys9) obj;
                            if (mt9.class.isInstance(ys9Var3) && (ys9Var3 instanceof mt9)) {
                                String str = ((mt9) ys9Var3).q0;
                                String w = w(pageBlock.text);
                                if ((str == null || str.length() > w.length() || w.length() <= 0) ? false : w.startsWith(str)) {
                                    ys9Var = (ys9) mt9.class.cast(ys9Var3);
                                    break;
                                }
                            }
                        }
                    }
                    ys9Var = null;
                    mt9 mt9Var = new mt9(cu9Var3, rect, cu9Var3.B, pageblockpreformatted, (mt9) ys9Var);
                    mt9Var.G = 2131754040;
                    arrayList.add(mt9Var);
                    return mt9Var;
                }
                cu9 cu9Var8 = cu9Var3;
                boolean z4 = pageBlock instanceof TL_iv.pageBlockList;
                TextPaint textPaint = cu9Var8.x;
                if (!z4) {
                    cu9 cu9Var9 = cu9Var8;
                    boolean z5 = true;
                    if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                        TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                        int i12 = i + 1;
                        textPaint.setTextSize(bm.M(goa.S0));
                        new TextPaint(textPaint).setTypeface(bm.o());
                        int M = bm.M(16.0f);
                        for (int i13 = 0; i13 < pageblockorderedlist.items.size(); i13++) {
                            M = Math.max(M, bm.M(8.0f) + ((int) Math.ceil(r1.measureText(M(pageblockorderedlist, r12, i13)))) + (pageblockorderedlist.items.get(i13).checkbox ? bm.M(26.0f) : 0));
                        }
                        Rect rect3 = new Rect(rect);
                        if (cu9Var9.H()) {
                            rect3.right += M;
                        } else {
                            rect3.left += M;
                        }
                        int i14 = 0;
                        while (i14 < pageblockorderedlist.items.size()) {
                            TL_iv.PageListOrderedItem pageListOrderedItem = pageblockorderedlist.items.get(i14);
                            if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemText) {
                                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = (TL_iv.TL_pageListOrderedItemText) pageListOrderedItem;
                                st9 st9Var2 = new st9(cu9Var9, new Rect(rect3), i8, cu9Var9.l(tL_pageListOrderedItemText.text, i10));
                                st9Var2.n = M;
                                st9Var2.d0(M(pageblockorderedlist, tL_pageListOrderedItemText, i14));
                                if (tL_pageListOrderedItemText.checkbox) {
                                    st9Var2.c0(tL_pageListOrderedItemText, tL_pageListOrderedItemText.checked);
                                }
                                boolean z6 = tL_pageListOrderedItemText.checkbox;
                                boolean z7 = tL_pageListOrderedItemText.checked;
                                st9Var2.w = i12;
                                st9Var2.x = z5;
                                st9Var2.y = z6;
                                st9Var2.E = z7;
                                arrayList.add(st9Var2);
                            } else if (pageListOrderedItem instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                                TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = (TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem;
                                if (!tL_pageListOrderedItemBlocks.blocks.isEmpty()) {
                                    boolean z8 = false;
                                    int i15 = 0;
                                    while (i15 < tL_pageListOrderedItemBlocks.blocks.size()) {
                                        cu9 cu9Var10 = cu9Var9;
                                        int i16 = i12;
                                        ys9 j2 = cu9Var10.j(tL_pageListOrderedItemBlocks.blocks.get(i15), i16, new Rect(rect3), i10, N(i15, tL_pageListOrderedItemBlocks.blocks));
                                        cu9Var9 = cu9Var10;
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
                                        ys9 ys9Var4 = (ys9) arrayList.get(size3);
                                        if (ys9Var4.w == 0) {
                                            ys9Var4.w = i12;
                                            ys9Var4.x = true;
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
                    ArrayList arrayList3 = cu9Var9.h;
                    if (z11) {
                        int i19 = rect.left;
                        int size4 = arrayList.size();
                        TL_iv.pageBlockBlockquote pageblockblockquote2 = (TL_iv.pageBlockBlockquote) pageBlock;
                        SpannableStringBuilder l = cu9Var9.l(pageBlock.text, Q(i18, q(pageBlock)));
                        TL_iv.RichText richText = pageblockblockquote2.caption;
                        SpannableStringBuilder l2 = (richText == null || TextUtils.isEmpty(w(richText))) ? null : cu9Var9.l(pageblockblockquote2.caption, Q(i18, 11));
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
                            ?? tt9Var = new tt9(cu9Var9, new Rect(bm.M(12.0f) + rect.left, bm.M(4.0f) + rect.top, bm.M(20.0f) + rect.right, bm.M(4.0f) + rect.bottom), cu9Var9.B, pageblockblockquote2, spannableStringBuilder);
                            pageblockblockquote = pageblockblockquote2;
                            tt9Var.e0 = i20;
                            tt9Var.k0(bm.M(8.0f), bm.M(8.0f));
                            ot9Var = tt9Var;
                        } else {
                            pageblockblockquote = pageblockblockquote2;
                            ot9Var = new ot9(cu9Var9, new Rect(bm.M(12.0f) + rect.left, bm.M(12.0f) + rect.top, bm.M(12.0f) + rect.right, bm.M(14.0f) + rect.bottom), cu9Var9.B, l, l2, Layout.Alignment.ALIGN_NORMAL);
                        }
                        ot9Var.G = 2131753981;
                        arrayList.add(ot9Var);
                        arrayList3.add(new vs9(size4, arrayList.size() - 1, i19, i, bm.M(8.0f), pageblockblockquote.collapsed ? bm.M(8.0f) : 0));
                        return ot9Var;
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
                            j(pageblockblockquoteblocks.blocks.get(i23), i22, new Rect(bm.M(12.0f) + rect.left, rect.top + (i23 == 0 ? bm.M(4.0f) : 0), bm.M(12.0f) + rect.right, rect.bottom + ((!(i23 == pageblockblockquoteblocks.blocks.size() + (-1)) || z12) ? 0 : bm.M(4.0f))), Q(i18, 9), N(i23, pageblockblockquoteblocks.blocks));
                            i23++;
                            i18 = i18;
                            arrayList4 = arrayList5;
                            f = f2;
                        }
                        int i24 = i18;
                        float f3 = f;
                        ArrayList arrayList6 = arrayList4;
                        if (arrayList6.size() > size5) {
                            ((ys9) arrayList6.get(size5)).F = 2131753981;
                        }
                        if (z12) {
                            st9 st9Var3 = new st9(this, new Rect(bm.M(12.0f) + rect.left, rect.top, bm.M(12.0f) + rect.right, bm.M(f3) + rect.bottom), i8, new SpannableStringBuilder(l(pageblockblockquoteblocks.caption, Q(i24, 11))));
                            st9Var3.e0 = 0;
                            st9Var3.k0(bm.M(2.0f), 0);
                            arrayList6.add(st9Var3);
                        }
                        arrayList3.add(new vs9(size5, arrayList6.size() - 1, i21, i, 0, 0));
                        return null;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                        SpannableStringBuilder l3 = l(pageBlock.text, Q(i18, q(pageBlock)));
                        TL_iv.RichText richText3 = pageblockpullquote.caption;
                        nt9 nt9Var = new nt9(this, new Rect(bm.M(30.0f) + rect.left, bm.M(16.0f) + rect.top, bm.M(30.0f) + rect.right, bm.M(16.0f) + rect.bottom), this.B, l3, (richText3 == null || TextUtils.isEmpty(w(richText3))) ? null : l(pageblockpullquote.caption, Q(i18, 11)), Layout.Alignment.ALIGN_CENTER);
                        nt9Var.G = 2131753982;
                        arrayList4.add(nt9Var);
                        return nt9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                        at9 at9Var = new at9(this, rect, i8, (TL_iv.pageBlockButtonRow) pageBlock);
                        at9Var.G = 2131754867;
                        arrayList4.add(at9Var);
                        return at9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockTable) {
                        try {
                            rt9 rt9Var = new rt9(this, rect, i8, (TL_iv.pageBlockTable) pageBlock);
                            rt9Var.G = 2131754850;
                            arrayList4.add(rt9Var);
                            return rt9Var;
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                    }
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        jt9 jt9Var = new jt9(this, rect, i8, (TL_iv.pageBlockMath) pageBlock);
                        arrayList4.add(jt9Var);
                        return jt9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockDivider) {
                        gt9 gt9Var = new gt9(this, rect, i8);
                        arrayList4.add(gt9Var);
                        return gt9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                        TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                        lt9 lt9Var = new lt9(this, rect, this.B, pageblockphoto, arrayList4.isEmpty());
                        arrayList4.add(lt9Var);
                        k(pageblockphoto.caption, rect, i18);
                        return lt9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockVideo) {
                        TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                        xt9 xt9Var = new xt9(this, rect, this.B, pageblockvideo, arrayList4.isEmpty());
                        arrayList4.add(xt9Var);
                        k(pageblockvideo.caption, rect, i18);
                        return xt9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockCollage) {
                        TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                        dt9 dt9Var = new dt9(this, rect, this.B, pageblockcollage, arrayList4.isEmpty());
                        arrayList4.add(dt9Var);
                        k(pageblockcollage.caption, rect, i18);
                        return dt9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                        pt9 pt9Var = new pt9(this, rect, this.B, pageblockslideshow, arrayList4.isEmpty());
                        arrayList4.add(pt9Var);
                        k(pageblockslideshow.caption, rect, i18);
                        return pt9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockMap) {
                        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                        it9 it9Var = new it9(this, rect, i8, pageblockmap);
                        arrayList4.add(it9Var);
                        k(pageblockmap.caption, rect, i18);
                        return it9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockAudio) {
                        TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                        HashMap hashMap = this.m;
                        if (((ab7) hashMap.get(pageblockaudio)) == null && (s = s(pageblockaudio.audio_id)) != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            int i25 = -Long.valueOf(pageblockaudio.audio_id).hashCode();
                            pageblockaudio.mid = i25;
                            tL_message.id = i25;
                            ab7 ab7Var = this.b;
                            tL_message.realId = ab7Var.M1();
                            tL_message.dialog_id = ab7.B0(ab7Var.k);
                            TLRPC.Peer peer = ab7Var.k.peer_id;
                            tL_message.peer_id = peer;
                            int i26 = this.a;
                            if (peer == null) {
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.peer_id = tL_peerUser;
                                tL_peerUser.user_id = dlc.h(i26).e();
                            }
                            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                            tL_message.from_id = tL_peerUser2;
                            tL_peerUser2.user_id = dlc.h(i26).e();
                            tL_message.date = (int) (System.currentTimeMillis() / 1000);
                            tL_message.message = "";
                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                            tL_message.media = tL_messageMediaDocument;
                            tL_messageMediaDocument.flags |= 3;
                            tL_messageMediaDocument.document = s;
                            tL_message.flags |= 768;
                            ab7 ab7Var2 = new ab7(i26, tL_message, false, true);
                            this.l.add(ab7Var2);
                            hashMap.put(pageblockaudio, ab7Var2);
                        }
                        xs9 xs9Var = new xs9(this, rect, i8, pageblockaudio);
                        arrayList4.add(xs9Var);
                        k(pageblockaudio.caption, rect, i18);
                        return xs9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockDocument) {
                        TL_iv.pageBlockDocument pageblockdocument = (TL_iv.pageBlockDocument) pageBlock;
                        ht9 ht9Var = new ht9(this, rect, i8, pageblockdocument);
                        arrayList4.add(ht9Var);
                        k(pageblockdocument.caption, rect, i18);
                        return ht9Var;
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
                        AtomicInteger atomicInteger = jv9.v0;
                        if (pageblockembed.html != null && nbd.m(pageblockembed.url)) {
                            if (nbd.m(pageblockembed.url)) {
                                String str3 = pageblockembed.url;
                                int k0 = i8 + (jv9.k0() << 1);
                                kbd kbdVar = nbd.m(str3) ? (kbd) nbd.a.get(str3) : null;
                                if (kbdVar != null && (i3 = kbdVar.e) != 0) {
                                    k0 = Math.min(k0, bm.M(Math.max(rv7.d3, i3)));
                                }
                                i8 = k0 - (jv9.k0() << 1);
                            }
                            jv9 jv9Var = new jv9(this, rect, i8, pageblockembed, arrayList4.isEmpty());
                            arrayList4.add(jv9Var);
                            k(pageblockembed.caption, rect, i18);
                            return jv9Var;
                        }
                    }
                    if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
                        int M2 = j4e.a(i18, 9) ? bm.M(6.0f) : i > 0 ? bm.M(4.0f) : 0;
                        wt9 wt9Var = new wt9(this, new Rect((rect.left + M2) - bm.M(7.0f), Math.max(bm.M(14.0f), rect.top), (rect.right + M2) - bm.M(7.0f), Math.max(bm.M(14.0f), rect.bottom)), this.B, arrayList4.size(), i);
                        this.e.add(wt9Var);
                        if (i == 0) {
                            this.f.add(wt9Var);
                        }
                        arrayList4.add(wt9Var);
                        return wt9Var;
                    }
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        boolean z13 = o21.a;
                        return null;
                    }
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    et9 et9Var = new et9(this, rect, this.B, pageblockdetails, l(pageblockdetails.title, i18 & (-17)));
                    arrayList4.add(et9Var);
                    for (int i27 = 0; i27 < pageblockdetails.blocks.size(); i27++) {
                        j(pageblockdetails.blocks.get(i27), i + 1, rect, i18, N(i27, pageblockdetails.blocks));
                    }
                    arrayList4.add(new ft9(this, new Rect(rect.left, 0, rect.right, 0), i8));
                    for (int size6 = arrayList4.size(); size6 < arrayList4.size(); size6++) {
                        ys9 ys9Var5 = (ys9) arrayList4.get(size6);
                        if (ys9Var5.O == null) {
                            ys9Var5.O = et9Var;
                        }
                    }
                    return et9Var;
                }
                TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                int i28 = i + 1;
                textPaint.setTextSize(bm.M(goa.S0));
                int M3 = bm.M(16.0f);
                for (int i29 = 0; i29 < pageblocklist.items.size(); i29++) {
                    M3 = Math.max(M3, pageblocklist.items.get(i29).checkbox ? bm.M(26.0f) : bm.M(16.0f));
                }
                Rect rect4 = new Rect(rect);
                if (cu9Var8.H()) {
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
                        st9 st9Var4 = new st9(cu9Var8, new Rect(rect4), i8, cu9Var8.l(tL_pageListItemText.text, i10));
                        st9Var4.n = M3;
                        if (tL_pageListItemText.checkbox) {
                            st9Var4.c0(tL_pageListItemText, tL_pageListItemText.checked);
                        } else {
                            st9Var4.d0("•◦▪".charAt(i % 3) + "");
                        }
                        boolean z14 = tL_pageListItemText.checkbox;
                        boolean z15 = tL_pageListItemText.checked;
                        st9Var4.w = i28;
                        st9Var4.x = z2;
                        st9Var4.y = z14;
                        st9Var4.E = z15;
                        arrayList.add(st9Var4);
                    } else if (pageListItem instanceof TL_iv.TL_pageListItemBlocks) {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks2 = (TL_iv.TL_pageListItemBlocks) pageListItem;
                        if (!tL_pageListItemBlocks2.blocks.isEmpty()) {
                            boolean z16 = z2;
                            char c = z16 ? 1 : 0;
                            ?? r0 = z16;
                            while (r0 < tL_pageListItemBlocks2.blocks.size()) {
                                String str5 = str4;
                                int i31 = r0;
                                ys9 j3 = j(tL_pageListItemBlocks2.blocks.get(r0), i28, new Rect(rect4), i10, N(r0, tL_pageListItemBlocks2.blocks));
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
                                cu9Var8 = this;
                                tL_pageListItemBlocks2 = tL_pageListItemBlocks;
                                str4 = str5;
                                c = c;
                            }
                            i6 = i28;
                            cu9Var = cu9Var8;
                            int size7 = arrayList.size();
                            for (int size8 = arrayList.size(); size8 < size7; size8++) {
                                ys9 ys9Var6 = (ys9) arrayList.get(size8);
                                if (ys9Var6.w == 0) {
                                    ys9Var6.w = i6;
                                    ys9Var6.x = false;
                                }
                            }
                            i30++;
                            cu9Var8 = cu9Var;
                            z2 = false;
                            i28 = i6;
                        }
                    }
                    i6 = i28;
                    cu9Var = cu9Var8;
                    i30++;
                    cu9Var8 = cu9Var;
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
                this.g.add(new ct9(this, new Rect(rect.left, bm.M(6.0f) + rect.top, rect.right, rect.bottom), this.B, z2 ? l(pageCaption.text, Q) : null, z ? l(pageCaption.credit, Q) : null));
            }
        }
    }

    public final SpannableStringBuilder l(TL_iv.RichText richText, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 0) {
            m(richText, spannableStringBuilder, 0);
        } else {
            n(richText, spannableStringBuilder, i, new zt9(this, i, false));
        }
        if (richText != null && spannableStringBuilder.length() > 0) {
            spannableStringBuilder.setSpan(new ws9(richText, i), 0, spannableStringBuilder.length(), 33);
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
                    boolean j = hv9.j(textdiff.text);
                    boolean j2 = hv9.j(textdiff.old_text);
                    if (!j) {
                        TL_iv.RichText richText2 = textdiff.text;
                        if (j2) {
                            n(richText2, spannableStringBuilder, i, new wwb(y(TLObject.FLAG_12), 0));
                        } else {
                            n(richText2, spannableStringBuilder, i, new oza());
                        }
                    } else if (!j2) {
                        n(textdiff.old_text, spannableStringBuilder, i, new wwb(y(TLObject.FLAG_13), 0));
                    }
                } else if (richText instanceof TL_iv.textBold) {
                    int i2 = i | 16;
                    n(richText.text, spannableStringBuilder, i2, new zt9(this, i2, false));
                } else if (richText instanceof TL_iv.textItalic) {
                    int i3 = i | 32;
                    n(richText.text, spannableStringBuilder, i3, new zt9(this, i3, false));
                } else if (richText instanceof TL_iv.textUnderline) {
                    int i4 = i | 64;
                    n(richText.text, spannableStringBuilder, i4, new zt9(this, i4, false));
                } else if (richText instanceof TL_iv.textStrike) {
                    int i5 = i | 128;
                    n(richText.text, spannableStringBuilder, i5, new zt9(this, i5, false));
                } else if (richText instanceof TL_iv.textFixed) {
                    int i6 = i | 256;
                    n(richText.text, spannableStringBuilder, i6, new zt9(this, i6, false));
                } else if (richText instanceof TL_iv.textUrl) {
                    n(richText.text, spannableStringBuilder, i, new mic(((TL_iv.textUrl) richText).url, y(1024)));
                } else if (richText instanceof TL_iv.textEmail) {
                    n(richText.text, spannableStringBuilder, i, new mic("mailto:" + ((TL_iv.textEmail) richText).email, y(1024)));
                } else if (richText instanceof TL_iv.textConcat) {
                    for (int i7 = 0; i7 < richText.texts.size(); i7++) {
                        m(richText.texts.get(i7), spannableStringBuilder, i);
                    }
                } else if (richText instanceof TL_iv.textSubscript) {
                    int i8 = i | 2048;
                    n(richText.text, spannableStringBuilder, i8, new zt9(this, i8, false));
                } else if (richText instanceof TL_iv.textSuperscript) {
                    int i9 = i | TLObject.FLAG_12;
                    n(richText.text, spannableStringBuilder, i9, new zt9(this, i9, false));
                } else if (richText instanceof TL_iv.textMarked) {
                    int i10 = i | TLObject.FLAG_13;
                    n(richText.text, spannableStringBuilder, i10, new zt9(this, i10, false));
                } else if (richText instanceof TL_iv.textPhone) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i11 = vf8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i11 = o40.j("+", i11);
                    }
                    n(richText.text, spannableStringBuilder, i, new mic(o40.j("tel:", i11), y(1024)));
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
                    n(richText3, spannableStringBuilder, i, new u97((byte) 3));
                } else if (richText instanceof TL_iv.textMath) {
                    TL_iv.textMath textmath = (TL_iv.textMath) richText;
                    if (textmath.bitmap == null && !textmath.tried) {
                        textmath.tried = true;
                        d66 a = d66.a(textmath.source, bm.M(this.M + 4), true);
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
                        spannableStringBuilder.setSpan(new qvb(null, textmath.bitmap, textmath.w, textmath.h, cyb.u0(cyb.A6, this.D), textmath.depth), length2, length3, 33);
                        String str3 = textmath.source;
                        if (str3 != null && !str3.isEmpty()) {
                            spannableStringBuilder.setSpan(new kwb(textmath.source), length2, length3, 33);
                        }
                    }
                } else if (richText instanceof TL_iv.textCustomEmoji) {
                    TL_iv.textCustomEmoji textcustomemoji = (TL_iv.textCustomEmoji) richText;
                    CharSequence charSequence = TextUtils.isEmpty(textcustomemoji.alt) ? "😀" : textcustomemoji.alt;
                    int length4 = spannableStringBuilder.length();
                    spannableStringBuilder.append(charSequence);
                    int length5 = spannableStringBuilder.length();
                    boolean a2 = j4e.a(i, 13);
                    int i12 = i & 15;
                    if (i12 < 1 || i12 > 6) {
                        size = new bn(textcustomemoji.document_id, a2 ? 1.0f : 1.2f, (Paint.FontMetricsInt) null).setSize(bm.M(this.M + 4 + (a2 ? -2 : 4)));
                    } else {
                        TextPaint textPaint = new TextPaint(this.w);
                        new zt9(this, i, true).a(textPaint);
                        size = new bn(textcustomemoji.document_id, 0.85f, textPaint.getFontMetricsInt());
                    }
                    spannableStringBuilder.setSpan(size, length4, length5, 33);
                } else if (richText instanceof TL_iv.textSpoiler) {
                    n(richText.text, spannableStringBuilder, i, new wwb(y(256), 0));
                } else if (richText instanceof TL_iv.textMention) {
                    TLRPC.TL_messageEntityMention tL_messageEntityMention = new TLRPC.TL_messageEntityMention();
                    vwb vwbVar = new vwb();
                    vwbVar.d = tL_messageEntityMention;
                    n(richText.text, spannableStringBuilder, i, new kic(w(richText), vwbVar));
                } else if (richText instanceof TL_iv.textHashtag) {
                    TLRPC.TL_messageEntityHashtag tL_messageEntityHashtag = new TLRPC.TL_messageEntityHashtag();
                    vwb vwbVar2 = new vwb();
                    vwbVar2.d = tL_messageEntityHashtag;
                    n(richText.text, spannableStringBuilder, i, new kic(w(richText), vwbVar2));
                } else if (richText instanceof TL_iv.textBotCommand) {
                    n(richText.text, spannableStringBuilder, i, new hic(w(richText), D() ? 1 : 0, null));
                } else if (richText instanceof TL_iv.textCashtag) {
                    TLRPC.TL_messageEntityCashtag tL_messageEntityCashtag = new TLRPC.TL_messageEntityCashtag();
                    vwb vwbVar3 = new vwb();
                    vwbVar3.d = tL_messageEntityCashtag;
                    n(richText.text, spannableStringBuilder, i, new kic(w(richText), vwbVar3));
                } else if (richText instanceof TL_iv.textAutoUrl) {
                    n(richText.text, spannableStringBuilder, i, new mic(w(richText), y(1024)));
                } else if (richText instanceof TL_iv.textAutoEmail) {
                    n(richText.text, spannableStringBuilder, i, new mic("mailto:".concat(w(richText)), y(1024)));
                } else if (richText instanceof TL_iv.textAutoPhone) {
                    String w = w(richText);
                    String i13 = vf8.i(w, false);
                    if (w.startsWith("+")) {
                        i13 = o40.j("+", i13);
                    }
                    n(richText.text, spannableStringBuilder, i, new mic(o40.j("tel:", i13), y(1024)));
                } else if (richText instanceof TL_iv.textTonAddress) {
                    n(richText.text, spannableStringBuilder, i, new kic("tonaddress:".concat(w(richText)), (vwb) null));
                } else if (richText instanceof TL_iv.textBankCard) {
                    n(richText.text, spannableStringBuilder, i, new kic("card:".concat(w(richText)), (vwb) null));
                } else if (richText instanceof TL_iv.textMentionName) {
                    n(richText.text, spannableStringBuilder, i, new nic(String.valueOf(((TL_iv.textMentionName) richText).user_id), D() ? 1 : 0, null));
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
                    zt9 zt9Var = new zt9(this, i14, false);
                    ks4 ks4Var = new ks4(w(richText), null, tL_messageEntityFormattedDate);
                    int length6 = spannableStringBuilder.length();
                    m(richText4, spannableStringBuilder, i14);
                    if (spannableStringBuilder.length() > length6) {
                        T(zt9Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                        T(ks4Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                    }
                } else if (richText instanceof TL_iv.textButton) {
                    int length7 = spannableStringBuilder.length();
                    spannableStringBuilder.append("*");
                    bt9 bt9Var = new bt9(this, this.B, (TL_iv.textButton) richText, null);
                    bt9Var.d = 1.2f;
                    spannableStringBuilder.setSpan(bt9Var, length7, spannableStringBuilder.length(), 33);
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
            ((ys9) arrayList.get(i)).q(arrayList2);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((ep7) arrayList2.get(i2)).getClass();
        }
        return arrayList2;
    }

    public final int r(int i, fe2 fe2Var) {
        ArrayList arrayList = this.g;
        if (i >= 0 && i < arrayList.size() && fe2Var != null && (this.s || this.u)) {
            float max = Math.max(0.0f, Math.min(1.0f, fe2Var.L1));
            ys9 ys9Var = (ys9) arrayList.get(i);
            return Math.round(bm.U1(ys9Var.R, ys9Var.P, max));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ys9 ys9Var2 = (ys9) arrayList.get(i3);
            boolean T = ys9Var2.T();
            if (i3 == i) {
                return i2;
            }
            if (T) {
                i2 = ((fe2Var == null || !(this.s || this.u)) ? ys9Var2.J() : bm.X1(Math.max(0.0f, Math.min(1.0f, fe2Var.L1)), ys9Var2.S, ys9Var2.Q)) + i2;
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
        if (!this.d || this.A <= bm.M(900.0f)) {
            return this.A + (this.d ? bm.M(50.0f) : 0);
        }
        return bm.M(950.0f);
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
        ys9 ys9Var;
        int i4;
        String str;
        cu9 cu9Var = this;
        ArrayList arrayList = cu9Var.n;
        if (arrayList.isEmpty() || (max = Math.max(i, i2)) <= (min = Math.min(i, i2))) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        int i6 = -1;
        while (i5 < arrayList.size()) {
            Layout a = ((pwb) arrayList.get(i5)).a();
            if (a != null && a.getText() != null) {
                CharSequence text = a.getText();
                ArrayList arrayList4 = cu9Var.o;
                int intValue = i5 < arrayList4.size() ? ((Integer) arrayList4.get(i5)).intValue() : 0;
                int length = text.length() + intValue;
                int max2 = Math.max(min, intValue);
                int min2 = Math.min(max, length);
                if (min2 > max2) {
                    ArrayList arrayList5 = cu9Var.p;
                    int intValue2 = i5 < arrayList5.size() ? ((Integer) arrayList5.get(i5)).intValue() : -1;
                    if (intValue2 >= 0) {
                        ArrayList arrayList6 = cu9Var.g;
                        if (intValue2 < arrayList6.size()) {
                            ys9Var = (ys9) arrayList6.get(intValue2);
                            String str2 = "";
                            if (ys9Var instanceof rt9) {
                                ArrayList O = cu9Var.O(intValue2);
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
                                    int i10 = !(ys9Var instanceof st9) ? ((st9) ys9Var).e0 : -1;
                                    boolean z = !(ys9Var instanceof ut9) && ((ut9) ys9Var).a0 == arrayList.get(i5);
                                    i4 = ys9Var == null ? ys9Var.w : 0;
                                    if (i4 > 0 || i10 >= 0) {
                                        d(sb, arrayList3);
                                        if (!(ys9Var instanceof mt9)) {
                                            SpannableStringBuilder Z = Z(text.subSequence(i8, i9));
                                            String str3 = ((mt9) ys9Var).s0;
                                            StringBuilder sb2 = new StringBuilder();
                                            qr9.g(sb2, Z);
                                            String sb3 = sb2.toString();
                                            if (!sb3.isEmpty()) {
                                                StringBuilder sb4 = new StringBuilder();
                                                if (TextUtils.isEmpty(str3)) {
                                                    sb4.append("<pre>");
                                                } else {
                                                    sb4.append("<pre language=\"");
                                                    sb4.append(qr9.s(str3));
                                                    sb4.append("\">");
                                                }
                                                str2 = o40.l(sb4, sb3, "</pre>");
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
                                        boolean z2 = ys9Var.x;
                                        while (true) {
                                            str = "</ul>";
                                            if (arrayList3.size() <= i4) {
                                                break;
                                            }
                                            if (((Boolean) io4.l(1, arrayList3)).booleanValue()) {
                                                str = "</ol>";
                                            }
                                            sb.append(str);
                                        }
                                        while (arrayList3.size() < i4) {
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        if (!arrayList3.isEmpty() && ((Boolean) o40.h(1, arrayList3)).booleanValue() != z2) {
                                            sb.append(((Boolean) io4.l(1, arrayList3)).booleanValue() ? "</ol>" : "</ul>");
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        sb.append("<li");
                                        if (ys9Var.y) {
                                            sb.append(" data-checkbox=\"1\"");
                                            if (ys9Var.E) {
                                                sb.append(" data-checked=\"1\"");
                                            }
                                        }
                                        sb.append('>');
                                        SpannableStringBuilder Z2 = Z(text.subSequence(i8, i9));
                                        StringBuilder sb5 = new StringBuilder();
                                        qr9.g(sb5, Z2);
                                        sb.append(sb5.toString());
                                        sb.append("</li>");
                                    }
                                }
                                d(sb, arrayList3);
                                Y(sb, arrayList2, O);
                                int i82 = max2 - intValue;
                                int i92 = min2 - intValue;
                                if (!(ys9Var instanceof st9)) {
                                }
                                if (ys9Var instanceof ut9) {
                                }
                                if (ys9Var == null) {
                                }
                                if (i4 > 0) {
                                }
                                d(sb, arrayList3);
                                if (!(ys9Var instanceof mt9)) {
                                }
                            } else if (intValue2 != i6) {
                                d(sb, arrayList3);
                                Y(sb, arrayList2, cu9Var.O(intValue2));
                                TL_iv.pageBlockTable pageblocktable = ((rt9) ys9Var).Z;
                                if (pageblocktable != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    qr9.H(sb6, pageblocktable);
                                    str2 = sb6.toString();
                                }
                                sb.append(str2);
                                i3 = min;
                                i6 = intValue2;
                            }
                            i5++;
                            cu9Var = this;
                            min = i3;
                        }
                    }
                    ys9Var = null;
                    String str22 = "";
                    if (ys9Var instanceof rt9) {
                    }
                    i5++;
                    cu9Var = this;
                    min = i3;
                }
            }
            i3 = min;
            i5++;
            cu9Var = this;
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

    public cu9(ab7 ab7Var, int i, cu9 cu9Var) {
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
        this.y = new zj9(null);
        this.z = new lp3((byte) 8);
        this.K = new RectF();
        this.b = ab7Var;
        this.B = i;
        this.a = ab7Var.K1;
        I(cu9Var);
    }
}
