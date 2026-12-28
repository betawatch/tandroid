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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ft9 {
    public int A;
    public final int B;
    public int C;
    public wie D;
    public od2 E;
    public hd2 F;
    public l61 G;
    public Paint H;
    public qfe I;
    public qh6 J;
    public final RectF K;
    public boolean L;
    public int M;
    public float N;
    public boolean O;
    public ft9 P;
    public View Q;
    public oxa R;
    public int S;
    public int T;
    public sn U;
    public float V;
    public bs9 W;
    public int X;
    public IdentityHashMap Y;
    public final int a;
    public final xa7 b;
    public ylc c;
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
    public hp7 r;
    public boolean s;
    public float t;
    public boolean u;
    public boolean v;
    public final TextPaint w;
    public final TextPaint x;
    public final ij9 y;
    public final bl2 z;

    public ft9(int i, int i2, wie wieVar) {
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
        this.y = new ij9(null);
        this.z = new bl2((byte) 17);
        this.K = new RectF();
        this.b = null;
        this.a = i;
        this.B = i2;
        this.D = wieVar;
        this.M = fna.S0;
        this.N = nm.p;
        textPaint.setTextSize(nm.M(r6));
        textPaint2.setTextSize(nm.M(this.M));
    }

    public static float J(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return 1000.0f / Math.max(1.0E-4f, f);
    }

    public static String M(TL_iv.pageBlockOrderedList pageblockorderedlist, mhc mhcVar, int i) {
        if (!TextUtils.isEmpty(mhcVar.num)) {
            boolean endsWith = mhcVar.num.endsWith(".");
            String str = mhcVar.num;
            return endsWith ? str : rh4.q(str, ".");
        }
        if (TLObject.hasFlag(mhcVar.flags, 8)) {
            return emb.k(new StringBuilder(), mhcVar.value, ".");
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
            arrayList.add((yr9) arrayList2.get(arrayList.size()));
        }
    }

    public static SpannableStringBuilder Z(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (ct9 ct9Var : (ct9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ct9.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(ct9Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(ct9Var);
            if (spanEnd > spanStart) {
                int i = ct9Var.b;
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
                    she sheVar = new she();
                    sheVar.a = i2;
                    spannableStringBuilder.setSpan(new the(sheVar, 0), spanStart, spanEnd, 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static void a(StringBuilder sb, CharSequence charSequence, int i, int i2, boolean z) {
        if (i2 > i) {
            SpannableStringBuilder Z = Z(charSequence.subSequence(i, i2));
            StringBuilder sb2 = new StringBuilder();
            tq9.g(sb2, Z);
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
            sb.append(((Boolean) rh4.n(1, arrayList)).booleanValue() ? "</ol>" : "</ul>");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0530, code lost:
    
        if (r12[r5] > r12[r14]) goto L153;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static oa7[] e(float[] fArr) {
        oa7 oa7Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        int length = fArr.length;
        oa7[] oa7VarArr = new oa7[length];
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
                oa7 oa7Var2 = new oa7();
                oa7VarArr[i7] = oa7Var2;
                oa7Var2.g = f4;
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
            int M = nm.M(120.0f);
            float M2 = nm.M(120.0f);
            Point point = nm.q;
            int min = (int) (M2 / (Math.min(point.x, point.y) / 1000.0f));
            int M3 = (int) (nm.M(40.0f) / (Math.min(point.x, point.y) / 1000.0f));
            float f6 = 814.0f;
            float M4 = nm.M(100.0f) / 814.0f;
            if (length == 1) {
                oa7VarArr[0].a(Math.round(Math.min(1000.0f / r0.g, 407.0f)) / 814.0f, 0, 0, 0, 0, 1000, 15);
                return oa7VarArr;
            }
            int i8 = 2;
            int i9 = 1;
            int i10 = 3;
            if (!z && (length == 2 || length == 3 || length == 4)) {
                if (length == 2) {
                    oa7 oa7Var3 = oa7VarArr[0];
                    oa7 oa7Var4 = oa7VarArr[1];
                    String sb2 = sb.toString();
                    if (sb2.equals("ww") && f5 > 1.7199017f) {
                        if (oa7Var3.g - oa7Var4.g < 0.2f) {
                            float round = Math.round(Math.min(1000.0f / r7, Math.min(1000.0f / r11, 407.0f))) / 814.0f;
                            oa7Var3.a(round, 0, 0, 0, 0, 1000, 7);
                            oa7Var4.a(round, 0, 0, 1, 1, 1000, 11);
                            return oa7VarArr;
                        }
                    }
                    if (sb2.equals("ww") || sb2.equals("qq")) {
                        float round2 = Math.round(Math.min(500.0f / oa7Var3.g, Math.min(500.0f / oa7Var4.g, 814.0f))) / 814.0f;
                        oa7Var3.a(round2, 0, 0, 0, 0, 500, 13);
                        oa7Var4.a(round2, 1, 1, 0, 0, 500, 14);
                        return oa7VarArr;
                    }
                    float f7 = oa7Var3.g;
                    int max = (int) Math.max(400.0f, Math.round((1000.0f / f7) / ((1.0f / oa7Var4.g) + (1.0f / f7))));
                    int i11 = 1000 - max;
                    if (i11 < min) {
                        max -= min - i11;
                    } else {
                        min = i11;
                    }
                    float min2 = Math.min(814.0f, Math.round(Math.min(min / oa7Var3.g, max / oa7Var4.g))) / 814.0f;
                    oa7Var3.a(min2, 0, 0, 0, 0, min, 13);
                    oa7Var4.a(min2, 1, 1, 0, 0, max, 14);
                    return oa7VarArr;
                }
                if (length == 3) {
                    oa7 oa7Var5 = oa7VarArr[0];
                    oa7 oa7Var6 = oa7VarArr[1];
                    oa7 oa7Var7 = oa7VarArr[2];
                    if (sb.charAt(0) != 'n') {
                        float round3 = Math.round(Math.min(1000.0f / oa7Var5.g, 537.24005f)) / 814.0f;
                        oa7Var5.a(round3, 0, 1, 0, 0, 1000, 7);
                        float min3 = Math.min(814.0f - round3, Math.round(Math.min(500.0f / oa7Var6.g, 500.0f / oa7Var7.g))) / 814.0f;
                        float f8 = min3 < M4 ? M4 : min3;
                        oa7Var6.a(f8, 0, 0, 1, 1, 500, 9);
                        oa7Var7.a(f8, 1, 1, 1, 1, 500, 10);
                        return oa7VarArr;
                    }
                    float f9 = oa7Var6.g;
                    float min4 = Math.min(407.0f, Math.round((f9 * 1000.0f) / (oa7Var7.g + f9)));
                    int max2 = (int) Math.max(min, Math.min(500.0f, Math.round(Math.min(oa7Var7.g * min4, oa7Var6.g * r4))));
                    oa7Var5.a(1.0f, 0, 0, 0, 1, Math.round(Math.min((oa7Var5.g * 814.0f) + M3, 1000 - max2)), 13);
                    oa7Var6.a((814.0f - min4) / 814.0f, 1, 1, 0, 0, max2, 6);
                    oa7Var7.a(min4 / 814.0f, 1, 1, 1, 1, max2, 10);
                    return oa7VarArr;
                }
                oa7 oa7Var8 = oa7VarArr[0];
                oa7 oa7Var9 = oa7VarArr[1];
                oa7 oa7Var10 = oa7VarArr[2];
                oa7 oa7Var11 = oa7VarArr[3];
                if (sb.charAt(0) != 'w') {
                    int max3 = Math.max(min, Math.round(814.0f / ((1.0f / oa7Var11.g) + ((1.0f / oa7Var10.g) + (1.0f / oa7Var9.g)))));
                    float f10 = M;
                    float f11 = max3;
                    float min5 = Math.min(0.33f, Math.max(f10, f11 / oa7Var9.g) / 814.0f);
                    float min6 = Math.min(0.33f, Math.max(f10, f11 / oa7Var10.g) / 814.0f);
                    float f12 = (1.0f - min5) - min6;
                    oa7Var8.a(min5 + min6 + f12, 0, 0, 0, 2, Math.round(Math.min((oa7Var8.g * 814.0f) + M3, 1000 - max3)), 13);
                    oa7Var9.a(min5, 1, 1, 0, 0, max3, 6);
                    oa7Var10.a(min6, 1, 1, 1, 1, max3, 2);
                    oa7Var11.a(f12, 1, 1, 2, 2, max3, 10);
                    return oa7VarArr;
                }
                float round4 = Math.round(Math.min(1000.0f / oa7Var8.g, 537.24005f)) / 814.0f;
                oa7Var8.a(round4, 0, 2, 0, 0, 1000, 7);
                float round5 = Math.round(1000.0f / ((oa7Var9.g + oa7Var10.g) + oa7Var11.g));
                float f13 = min;
                int max4 = (int) Math.max(f13, Math.min(400.0f, oa7Var9.g * round5));
                int max5 = (int) Math.max(Math.max(f13, 330.0f), oa7Var11.g * round5);
                int i12 = (1000 - max4) - max5;
                if (i12 < nm.M(58.0f)) {
                    int M5 = nm.M(58.0f) - i12;
                    i12 = nm.M(58.0f);
                    int i13 = M5 / 2;
                    max4 -= i13;
                    max5 -= M5 - i13;
                }
                int i14 = max4;
                float min7 = Math.min(814.0f - round4, round5) / 814.0f;
                float f14 = min7 < M4 ? M4 : min7;
                oa7Var9.a(f14, 0, 0, 1, 1, i14, 9);
                oa7Var10.a(f14, 1, 1, 1, 1, i12, 8);
                oa7Var11.a(f14, 2, 2, 1, 1, max5, 10);
                return oa7VarArr;
            }
            float[] fArr2 = new float[length];
            for (int i15 = 0; i15 < length; i15++) {
                float f15 = oa7VarArr[i15].g;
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
                    oa7VarArr[i40].a(0.4f, 0, 0, i41, i40, 1000, 3);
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
                    oa7 oa7Var12 = null;
                    int i45 = i42;
                    int i46 = i32;
                    int i47 = 1000;
                    while (i46 < i44) {
                        int i48 = (int) (fArr2[i45] * f21);
                        int i49 = i47 - i48;
                        oa7 oa7Var13 = oa7VarArr[i45];
                        int i50 = i43 == 0 ? 4 : i32;
                        if (i43 == iArr2.length - 1) {
                            i50 |= 8;
                        }
                        if (i46 == 0) {
                            i50 |= 1;
                        }
                        if (i46 == i44 - 1) {
                            i50 |= 2;
                            oa7Var = oa7Var13;
                        } else {
                            oa7Var = oa7Var12;
                        }
                        oa7Var13.a(Math.max(M4, f21 / f16), i46, i46, i43, i43, i48, i50);
                        i45++;
                        i46++;
                        i47 = i49;
                        oa7Var12 = oa7Var;
                    }
                    if (oa7Var12 != null) {
                        oa7Var12.e += i47;
                        oa7Var12.i += i47;
                    }
                    i43++;
                    i42 = i45;
                }
            }
        }
        return oa7VarArr;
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
            if (!ju9.j(textdiff.text)) {
                x(textdiff.text, sb);
                return;
            } else {
                if (ju9.j(textdiff.old_text)) {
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

    public static she y(int i) {
        she sheVar = new she();
        sheVar.a = i;
        return sheVar;
    }

    public static boolean z(TLRPC.PeerColor peerColor) {
        return (peerColor instanceof TLRPC.TL_peerColorCollectible) || ((peerColor instanceof TLRPC.TL_peerColor) && (peerColor.flags & 1) != 0);
    }

    public final boolean A() {
        od2 od2Var = this.E;
        return od2Var != null && od2Var.tb > 0;
    }

    public final boolean B() {
        jn jnVar;
        if (E()) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.n;
                if (i >= arrayList.size()) {
                    break;
                }
                mhe mheVar = (mhe) arrayList.get(i);
                if ((mheVar instanceof et9) && (jnVar = ((et9) mheVar).I) != null && !jnVar.a.isEmpty()) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final boolean C() {
        xa7 xa7Var = this.b;
        if (xa7Var == null) {
            return false;
        }
        xa7Var.getClass();
        return fna.B0 && !xa7Var.b4();
    }

    public final boolean D() {
        xa7 xa7Var = this.b;
        return xa7Var != null && xa7Var.b4();
    }

    public final boolean E() {
        hp7 hp7Var = this.r;
        return hp7Var == null || !hp7Var.h;
    }

    public final boolean F() {
        od2 od2Var = this.E;
        return od2Var != null && od2Var.W2();
    }

    public final boolean G() {
        mhe[] M;
        bs9 bs9Var = this.W;
        if (bs9Var != null && (M = bs9Var.M()) != null) {
            for (mhe mheVar : M) {
                if (mheVar instanceof et9) {
                    et9 et9Var = (et9) mheVar;
                    if (et9Var.Q != null || et9Var.U != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean H() {
        ylc ylcVar = this.c;
        return ylcVar != null && ylcVar.rtl;
    }

    public final void I(ft9 ft9Var) {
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
                bs9 bs9Var = (bs9) arrayList.get(i2);
                View view2 = bs9Var.b0;
                if (view2 != null && view2 == view) {
                    bs9Var.W();
                    CheckBoxBase checkBoxBase = bs9Var.r;
                    if (checkBoxBase != null) {
                        checkBoxBase.l = false;
                    }
                    bs9Var.b0 = null;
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
        this.M = fna.S0;
        this.N = nm.p;
        this.w.setTextSize(nm.M(fna.S0));
        this.x.setTextSize(nm.M(fna.S0));
        this.d = false;
        this.c = null;
        xa7 xa7Var = this.b;
        if (xa7Var == null || xa7Var.k == null || xa7Var.H0() == null) {
            return;
        }
        ylc H0 = xa7Var.H0();
        this.c = H0;
        this.d = H0.part;
        this.P = ft9Var;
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
            bs9 j = j(pageBlock2, 0, new Rect(), 0, N(i5, arrayList2));
            for (int i6 = size; i6 < arrayList.size(); i6++) {
                ((bs9) arrayList.get(i6)).P = str6;
                ((bs9) arrayList.get(i6)).Q = pageblockgroup4 != null && pageblockgroup4.no_animate;
            }
            if ((j instanceof vs9) && (((z = pageBlock2 instanceof TL_iv.pageBlockParagraph)) || l.H(pageBlock2))) {
                vs9 vs9Var = (vs9) j;
                vs9Var.k0((i5 == 0 && z) ? 0 : vs9Var.f0, i5 == arrayList2.size() + (-1) ? 0 : vs9Var.g0);
            }
            i5++;
            str3 = str6;
            pageblockgroup3 = pageblockgroup;
            str4 = str2;
            i = 0;
        }
        int i7 = 0;
        while (i7 < arrayList.size()) {
            bs9 bs9Var2 = (bs9) arrayList.get(i7);
            if ((bs9Var2 instanceof vs9) && bs9Var2.w > 0) {
                int i8 = i7 + 1;
                ((vs9) bs9Var2).k0(nm.M(i7 > 0 && ((bs9) arrayList.get(i7 + (-1))).w > 0 ? 3.0f : 6.0f), nm.M(i8 < arrayList.size() && ((bs9) arrayList.get(i8)).w > 0 ? 3.0f : 6.0f));
            }
            i7++;
        }
        this.P = null;
        if (this.r != null) {
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                ((bs9) arrayList.get(i9)).O = this.r;
            }
            this.r.k(p());
        }
        if (view != null) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                ((bs9) arrayList.get(i10)).o(view);
            }
        }
        P();
        W();
    }

    public final boolean K(ylc ylcVar, int i) {
        return (this.c == ylcVar && this.M == fna.S0 && Math.abs(this.N - nm.p) <= 0.1f && i == this.B) ? false : true;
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
        if (X && (arrayList.get(0) instanceof ku9)) {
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
                                l61 l61Var = this.G;
                                if (l61Var != null) {
                                    l61Var.c(true);
                                    return true;
                                }
                                return true;
                            }
                        } else if (this.L) {
                            if (actionMasked == 2) {
                                if (!rectF.contains(x, y)) {
                                    l61 l61Var2 = this.G;
                                    if (l61Var2 != null) {
                                        l61Var2.c(false);
                                    }
                                    this.L = false;
                                    return true;
                                }
                            } else if (actionMasked == 1 || actionMasked == 3) {
                                l61 l61Var3 = this.G;
                                if (l61Var3 != null) {
                                    l61Var3.c(false);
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
                            bs9 bs9Var = (bs9) arrayList.get(i2);
                            if (bs9Var.S()) {
                                int J = bs9Var.J();
                                float f2 = i3;
                                if (y2 < f2 || y2 >= i3 + J) {
                                    i3 += J;
                                } else {
                                    motionEvent.offsetLocation(0.0f, -i3);
                                    boolean g0 = bs9Var.g0(motionEvent);
                                    motionEvent.offsetLocation(0.0f, f2);
                                    if (g0) {
                                        this.W = bs9Var;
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
                yr9 yr9Var = (yr9) obj;
                if (i >= yr9Var.a && i <= yr9Var.b) {
                    arrayList.add(yr9Var);
                }
            }
            Collections.sort(arrayList, new yk7((byte) 23));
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
            this.C = Math.max(this.C, ((bs9) arrayList.get(i)).L());
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            bs9 bs9Var = (bs9) arrayList.get(i2);
            if (bs9Var instanceof us9) {
                us9 us9Var = (us9) bs9Var;
                int i3 = this.C;
                int i4 = us9Var.k0;
                int i5 = us9Var.j0;
                Rect rect = us9Var.b;
                int max = Math.max(i4, Math.min(i5, Math.max(0, (i3 - rect.left) - rect.right)));
                us9Var.l0 = max;
                gee geeVar = us9Var.d0;
                geeVar.setRenderWidth(max);
                us9Var.m0 = geeVar.getRenderHeight();
            }
        }
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            bs9 bs9Var2 = (bs9) arrayList.get(i7);
            boolean S = bs9Var2.S();
            bs9Var2.S = i6;
            bs9Var2.T = 0;
            bs9Var2.W = S;
            Rect rect2 = bs9Var2.b;
            bs9Var2.a0(rect2.left, rect2.top + i6, i7);
            if (S) {
                mhe[] M = bs9Var2.M();
                if (M != null) {
                    for (mhe mheVar : M) {
                        if (mheVar != null && mheVar.a() != null) {
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            arrayList3.add(Integer.valueOf(sb.length()));
                            arrayList4.add(Integer.valueOf(i7));
                            arrayList2.add(mheVar);
                            CharSequence text = mheVar.a().getText();
                            if (text != null) {
                                sb.append(text);
                            }
                        }
                    }
                }
                int J = bs9Var2.J();
                bs9Var2.T = J;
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
            bs9 bs9Var = (bs9) arrayList.get(i3);
            if (bs9Var instanceof hs9) {
                hs9 hs9Var = (hs9) bs9Var;
                et9 et9Var = hs9Var.d0;
                et9Var.c = (nm.M(53.0f) + (hs9Var.Y - hs9Var.a.S)) - et9Var.f;
            }
            i3++;
        }
    }

    public final void S(od2 od2Var, hd2 hd2Var) {
        this.E = od2Var;
        this.F = hd2Var;
    }

    public final void T(CharacterStyle characterStyle, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        if (!(characterStyle instanceof ct9)) {
            spannableStringBuilder.setSpan(characterStyle, i, i2, 33);
            return;
        }
        int i3 = ((ct9) characterStyle).b;
        ct9[] ct9VarArr = (ct9[]) spannableStringBuilder.getSpans(i, i2, ct9.class);
        if (ct9VarArr == null || ct9VarArr.length <= 0) {
            U(spannableStringBuilder, i, i2, i3);
            return;
        }
        Arrays.sort(ct9VarArr, Comparator$-CC.comparingInt(new zo1(spannableStringBuilder, (byte) 2)));
        for (int i4 = 0; i4 < ct9VarArr.length; i4++) {
            int spanStart = spannableStringBuilder.getSpanStart(ct9VarArr[i4]);
            int spanEnd = spannableStringBuilder.getSpanEnd(ct9VarArr[i4]);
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
            spannableStringBuilder.setSpan(new ct9(this, i3, ((URLSpan[]) spannableStringBuilder.getSpans(i, nextSpanTransition, URLSpan.class)).length > 0), i, nextSpanTransition, 33);
            i = nextSpanTransition;
        }
    }

    public final void V(hp7 hp7Var) {
        this.r = hp7Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                return;
            }
            ((bs9) arrayList.get(i)).O = hp7Var;
            arrayList.get(i);
            ((bs9) arrayList.get(i)).getClass();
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
            ((bs9) arrayList.get(i)).e0();
            i++;
        }
    }

    public final boolean X() {
        ArrayList arrayList = this.g;
        if (arrayList.isEmpty()) {
            return false;
        }
        bs9 bs9Var = (bs9) arrayList.get(0);
        return (bs9Var instanceof os9) || (bs9Var instanceof at9) || (bs9Var instanceof gs9) || (bs9Var instanceof ss9) || (bs9Var instanceof ku9);
    }

    public final void a0(int i) {
        et9 et9Var;
        View view;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i2 >= arrayList.size()) {
                return;
            }
            mhe mheVar = (mhe) arrayList.get(i2);
            if ((mheVar instanceof et9) && (view = (et9Var = (et9) mheVar).W) != null) {
                nn.release(view, et9Var.I);
                et9Var.I = null;
                et9Var.I = nn.update(i, et9Var.W, et9Var.a.v && !et9Var.w, (jn) null, et9Var.b);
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
            ((bs9) arrayList.get(i)).o(view);
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00df, code lost:
    
        if (z(r11.color) != false) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(tub tubVar, qzc qzcVar) {
        hfc hfcVar;
        cic cicVar;
        TLRPC.PeerColor peerColor;
        this.y.a(this.b, qzcVar, tubVar, this.D, 1);
        xa7 xa7Var = this.b;
        if (xa7Var == null || xa7Var.b4() || xa7Var.e6()) {
            return;
        }
        boolean z = true;
        if (xa7Var.e1 < 0 && xa7Var.g1 == null && (!xa7Var.D4() || (peerColor = xa7Var.Z0) == null || peerColor.color == -1)) {
            TLRPC.Message message = xa7Var.k;
            int i = this.a;
            if (message != null && (hfcVar = message.fwd_from) != null && (cicVar = hfcVar.from_id) != null) {
                long n = fj3.n(cicVar);
                z = n >= 0 ? false : false;
            } else if (fj3.B(xa7.E0(message)) || xa7Var.C3()) {
                if (qzcVar != null) {
                }
            } else {
                if (xa7Var.A3() && tubVar != null) {
                    if (tubVar.signature_profiles) {
                        long d1 = xa7Var.d1();
                        if (d1 < 0) {
                        }
                    } else {
                        z = z(tubVar.color);
                    }
                }
            }
        }
        if (z) {
            return;
        }
        wie wieVar = this.D;
        this.y.p(aje.u0(aje.xi, this.D), wieVar != null ? wieVar.a() : aje.I.o());
    }

    public final void f(View view) {
        View view2 = this.Q;
        if (view2 != view || view2 == null) {
            return;
        }
        oxa oxaVar = this.R;
        if (oxaVar != null) {
            oxaVar.b(view);
            this.R = null;
        }
        this.Q = null;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.g;
            if (i >= arrayList.size()) {
                break;
            }
            bs9 bs9Var = (bs9) arrayList.get(i);
            View view3 = bs9Var.b0;
            if (view3 != null && view3 == view) {
                bs9Var.W();
                CheckBoxBase checkBoxBase = bs9Var.r;
                if (checkBoxBase != null) {
                    checkBoxBase.l = false;
                }
                bs9Var.b0 = null;
            }
            i++;
        }
        if (view == this.E) {
            this.E = null;
            this.F = null;
        }
    }

    public final void g(Canvas canvas, int i, int i2, vd2 vd2Var) {
        float f;
        float f2;
        ft9 ft9Var;
        vd2 vd2Var2;
        hd2 hd2Var;
        R(i, i2);
        this.w.linkColor = aje.u0(D() ? aje.Sc : aje.Rc, this.D);
        boolean z = this.d;
        int min = Math.min(this.A, nm.M(900.0f));
        if (z) {
            canvas.saveLayerAlpha(-i, 0.0f, this.C + i2, min, yv7.d4, 31);
        }
        od2 od2Var = this.E;
        boolean z2 = od2Var != null && od2Var.cd > 0;
        if (z2) {
            float f3 = od2Var.ad - od2Var.x0;
            f2 = od2Var.cd + f3;
            f = f3;
            vd2Var2 = vd2Var;
            ft9Var = this;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            ft9Var = this;
            vd2Var2 = vd2Var;
        }
        ft9Var.h(canvas, vd2Var2, z2, f, f2);
        if (z) {
            RectF rectF = nm.P;
            rectF.set(-i, min - nm.M(32.0f), this.C + i2, min);
            this.z.l(canvas, rectF, 3, 1.0f);
            canvas.restore();
            int u0 = aje.u0(D() ? aje.Ib : aje.vd, this.D);
            if (this.I == null) {
                this.I = new qfe(ki6.M0(2131744895, null), 16.0f, nm.o());
            }
            l61 l61Var = this.G;
            if (l61Var == null) {
                this.G = new l61(this.Q, 1.5f, 2.0f);
            } else {
                View view = l61Var.a;
                View view2 = this.Q;
                if (view != view2) {
                    l61Var.a = view2;
                }
            }
            Paint paint = this.H;
            if (paint == null) {
                paint = new Paint(1);
                this.H = paint;
            }
            paint.setColor(aje.q1(0.1f, u0));
            float M = nm.M(42.0f);
            float f4 = this.I.c;
            float M2 = ((this.C + this.S) + this.T) - nm.M(24.0f);
            int i3 = this.C;
            float f5 = (((i3 + r13) + this.T) / 2.0f) - this.S;
            float M3 = nm.M(4.0f) + min;
            float f6 = M2 / 2.0f;
            RectF rectF2 = this.K;
            rectF2.set(f5 - f6, M3, f5 + f6, M + M3);
            od2 od2Var2 = this.E;
            boolean z3 = (od2Var2 == null || (hd2Var = this.F) == null || !hd2Var.p1(od2Var2, 7)) ? false : true;
            qh6 qh6Var = this.J;
            if (qh6Var != null && !z3 && !qh6Var.c() && !this.J.d()) {
                this.J.a();
            }
            qh6 qh6Var2 = this.J;
            if (qh6Var2 == null) {
                if (z3) {
                    qh6 qh6Var3 = new qh6();
                    this.J = qh6Var3;
                    qh6Var3.x.setStrokeWidth(nm.M(1.25f));
                    this.J.D = true;
                }
            } else if (z3 && (qh6Var2.c() || this.J.d())) {
                qh6 qh6Var4 = this.J;
                qh6Var4.b = -1L;
                qh6Var4.c = -1L;
            }
            qh6 qh6Var5 = this.J;
            if (qh6Var5 != null) {
                qh6Var5.h(aje.q1(0.1f, u0), aje.q1(0.3f, u0), aje.q1(0.3f, u0), aje.q1(1.2f, u0));
            }
            float a = this.G.a(0.075f);
            boolean z4 = a != 1.0f;
            if (z4) {
                canvas.save();
                canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            }
            canvas.drawRoundRect(rectF2, nm.M(8.0f), nm.M(8.0f), this.H);
            qh6 qh6Var6 = this.J;
            if (qh6Var6 != null && !qh6Var6.c()) {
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

    public final void h(Canvas canvas, vd2 vd2Var, boolean z, float f, float f2) {
        View view;
        float f3;
        float f4;
        Canvas canvas2;
        hs9 hs9Var;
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
                yr9 yr9Var = (yr9) arrayList.get(i4);
                int r = r(yr9Var.a, vd2Var);
                int i6 = yr9Var.b;
                ArrayList arrayList2 = this.g;
                float f10 = 4.0f;
                if (i6 < 0 || i6 >= arrayList2.size() || vd2Var == null || !(this.s || this.u)) {
                    int i7 = i3;
                    int i8 = i7;
                    while (true) {
                        if (i7 >= arrayList2.size()) {
                            i2 = this.A;
                            break;
                        }
                        bs9 bs9Var = (bs9) arrayList2.get(i7);
                        boolean S = bs9Var.S();
                        Rect rect = bs9Var.b;
                        if (S) {
                            float f11 = f10;
                            int J2 = ((vd2Var == null || !(this.s || this.u)) ? bs9Var.J() : nm.Y1(Math.max(f8, Math.min(1.0f, vd2Var.N1)), bs9Var.V, bs9Var.T)) + i8;
                            if (i7 != i6 || rect.bottom <= nm.M(f11)) {
                                f7 = f11;
                            } else {
                                f7 = f11;
                                J2 = g59.f(f7, rect.bottom, J2);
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
                    float max = Math.max(f8, Math.min(1.0f, vd2Var.N1));
                    bs9 bs9Var2 = (bs9) arrayList2.get(i6);
                    int d = h50.d(4.0f, bs9Var2.b.bottom, i3);
                    float f12 = (bs9Var2.U + bs9Var2.V) - (bs9Var2.X ? d : i3);
                    float f13 = bs9Var2.S + bs9Var2.T;
                    if (!bs9Var2.W) {
                        d = i3;
                    }
                    i2 = Math.round(nm.V1(f12, f13 - d, max));
                }
                int i9 = yr9Var.b;
                ArrayList arrayList3 = this.g;
                float f14 = 1.0f;
                for (int i10 = yr9Var.a; i10 < Math.min(i9 + 1, arrayList3.size()); i10++) {
                    bs9 bs9Var3 = (bs9) arrayList3.get(i10);
                    if (bs9Var3.S()) {
                        f14 *= bs9Var3.A();
                    }
                }
                int M = nm.M(3.0f) * yr9Var.d;
                int i11 = yr9Var.e + M;
                int i12 = M + yr9Var.f;
                if (i2 - r > i11 + i12) {
                    r += i11;
                    i2 -= i12;
                }
                RectF rectF = nm.P;
                rectF.set(yr9Var.c, r, this.C - nm.M(yr9Var.d * 12), i2);
                canvas3.save();
                canvas3.scale(f14, f14, rectF.centerX(), rectF.centerY());
                float floor = (float) Math.floor(fna.U0 / 3.0f);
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
            bs9 bs9Var4 = (bs9) this.g.get(i13);
            if ((bs9Var4 instanceof qs9) && (bs9Var4.W || bs9Var4.X)) {
                qs9 qs9Var = (qs9) bs9Var4;
                int r2 = qs9Var.c0.r();
                et9 et9Var = qs9Var.d0;
                int max2 = Math.max(r2, et9Var != null ? et9Var.r() : 0);
                if (max2 > 0) {
                    boolean z2 = vd2Var != null && (this.s || this.u);
                    float max3 = z2 ? Math.max(0.0f, Math.min(f9, vd2Var.N1)) : f9;
                    float V1 = z2 ? nm.V1(qs9Var.X ? f9 : 0.0f, qs9Var.W ? f9 : 0.0f, max3) : qs9Var.W ? f9 : 0.0f;
                    if (V1 > 0.0f) {
                        float f15 = ((this.C + this.T) - this.S) / 2.0f;
                        float f16 = max2 / 2.0f;
                        float M2 = (f15 - f16) - nm.M(30.0f);
                        float M3 = f15 + f16 + nm.M(30.0f);
                        if (z2) {
                            f6 = nm.V1(qs9Var.U, qs9Var.S, max3);
                            J = nm.Y1(max3, qs9Var.V, qs9Var.T);
                        } else {
                            f6 = qs9Var.S;
                            J = qs9Var.J();
                        }
                        float M4 = nm.M(8.0f) + f6;
                        float M5 = (f6 + J) - nm.M(8.0f);
                        if (M5 > M4) {
                            RectF rectF2 = nm.P;
                            rectF2.set(M2, M4, M3, M5);
                            float floor2 = (float) Math.floor(fna.U0 / 2.0f);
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
                            this.i.setBounds(nm.M(8.0f) + i14, nm.M(7.0f) + i15, g59.v(8.0f, i14, intrinsicWidth), g59.v(7.0f, i15, intrinsicHeight));
                            canvas3.scale(-1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            canvas3.save();
                            canvas3.clipRect(M2, M4, M3, M5);
                            int i16 = (int) M3;
                            int i17 = (int) M5;
                            this.i.setBounds(ss6.A(8.0f, i16, intrinsicWidth), ss6.A(7.0f, i17, intrinsicHeight), i16 - nm.M(8.0f), i17 - nm.M(7.0f));
                            canvas3.scale(1.0f, -1.0f, this.i.getBounds().centerX(), this.i.getBounds().centerY());
                            this.i.draw(canvas3);
                            canvas3.restore();
                            this.i.setAlpha(yv7.d4);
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
        xa7 xa7Var = this.b;
        boolean z3 = this.O || (xa7Var != null && gj7.w1(this.a).o4.B(xa7Var));
        if (z3 || this.U != null) {
            sn snVar = this.U;
            if (snVar == null) {
                sn snVar2 = new sn(0L, 350L, h63.h);
                this.U = snVar2;
                snVar = snVar2;
            }
            float f17 = snVar.f(false, z3 ? 1.0f : 0.0f);
            this.V = f17;
            if (f17 > 0.0f && (view = this.Q) != null) {
                view.invalidate();
            }
        } else {
            this.V = 0.0f;
        }
        if (vd2Var == null || !(this.s || this.u)) {
            f3 = 1.0f;
            f4 = 1.0f;
        } else {
            f3 = 1.0f;
            f4 = Math.max(0.0f, Math.min(1.0f, vd2Var.N1));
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
                bs9 bs9Var5 = (bs9) arrayList4.get(i18);
                if (bs9Var5 instanceof hs9) {
                    hs9 hs9Var2 = (hs9) bs9Var5;
                    hs9Var2.j0 = nm.V1(hs9Var2.U, hs9Var2.S, f4) + hs9Var2.J();
                    int i19 = i18 + 1;
                    while (true) {
                        if (i19 >= arrayList4.size()) {
                            f5 = Float.MAX_VALUE;
                            break;
                        }
                        bs9 bs9Var6 = (bs9) arrayList4.get(i19);
                        do {
                            bs9Var6 = bs9Var6.R;
                            if (bs9Var6 == null) {
                                f5 = nm.V1(((bs9) arrayList4.get(i19)).U, ((bs9) arrayList4.get(i19)).S, f4);
                                break;
                            }
                        } while (bs9Var6 != hs9Var2);
                        i19++;
                    }
                    hs9Var2.k0 = f5;
                }
            }
        }
        ArrayList arrayList5 = this.g;
        for (int i20 = 0; i20 < arrayList5.size(); i20++) {
            bs9 bs9Var7 = (bs9) arrayList5.get(i20);
            if (bs9Var7 instanceof ws9) {
                ws9 ws9Var = (ws9) bs9Var7;
                ws9Var.o0 = nm.V1(ws9Var.n0 ? 1.0f : 0.0f, ws9Var.m0 ? 1.0f : 0.0f, f4);
                ws9Var.p0 = nm.Y1(f4, ws9Var.V, ws9Var.T);
            }
        }
        int i21 = 0;
        while (i21 < this.g.size()) {
            bs9 bs9Var8 = (bs9) this.g.get(i21);
            if (bs9Var8.W || bs9Var8.X) {
                float V12 = nm.V1(bs9Var8.U, bs9Var8.S, f4);
                boolean z7 = bs9Var8 instanceof is9;
                float V13 = z7 ? 1.0f : nm.V1(bs9Var8.X ? 1.0f : 0.0f, bs9Var8.W ? 1.0f : 0.0f, f4);
                if (V13 > 0.0f) {
                    int J3 = bs9Var8.J();
                    if (!z5 || (J3 + V12 > f && V12 < f2)) {
                        canvas3.save();
                        if (z6 && (hs9Var = bs9Var8.R) != null && !z7) {
                            float f18 = -3.4028235E38f;
                            float f19 = Float.MAX_VALUE;
                            for (hs9Var = bs9Var8.R; hs9Var != null; hs9Var = hs9Var.R) {
                                f18 = Math.max(f18, hs9Var.j0);
                                f19 = Math.min(f19, hs9Var.k0);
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
                            bs9Var8.u(canvas2);
                            canvas2.restoreToCount(saveLayerAlpha);
                        } else {
                            canvas2 = canvas3;
                            bs9Var8.u(canvas2);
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
            bs9 bs9Var = (bs9) arrayList.get(i);
            if (bs9Var.W) {
                canvas.save();
                canvas.translate(0.0f, bs9Var.S);
                bs9Var.t(canvas, colorFilter);
                canvas.restore();
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v121 */
    /* JADX WARN: Type inference failed for: r0v69, types: [vs9, ws9] */
    /* JADX WARN: Type inference failed for: r0v96, types: [int] */
    public final bs9 j(TL_iv.PageBlock pageBlock, int i, Rect rect, int i2, boolean z) {
        int i3;
        TLRPC.Document s;
        TL_iv.pageBlockBlockquote pageblockblockquote;
        rs9 rs9Var;
        int i4;
        int i5;
        int i6;
        ft9 ft9Var;
        ihc ihcVar;
        bs9 bs9Var;
        TL_iv.PageBlock pageBlock2;
        ft9 ft9Var2;
        boolean N;
        ft9 ft9Var3 = this;
        Rect rect2 = rect;
        int i7 = rect2.left + rect2.right;
        int i8 = ft9Var3.B;
        if (i7 < i8) {
            boolean z2 = false;
            int i9 = 0;
            if (pageBlock instanceof TL_iv.pageBlockGroup) {
                ArrayList<TL_iv.PageBlock> unwrap = TL_iv.pageBlockGroup.unwrap(((TL_iv.pageBlockGroup) pageBlock).blocks);
                if (unwrap != null) {
                    bs9 bs9Var2 = null;
                    while (i9 < unwrap.size()) {
                        TL_iv.PageBlock pageBlock3 = unwrap.get(i9);
                        if (i9 == 0) {
                            ft9 ft9Var4 = ft9Var3;
                            pageBlock2 = pageBlock3;
                            ft9Var2 = ft9Var4;
                            N = z;
                        } else {
                            ft9 ft9Var5 = ft9Var3;
                            pageBlock2 = pageBlock3;
                            ft9Var2 = ft9Var5;
                            N = N(i9, unwrap);
                        }
                        bs9 j = ft9Var2.j(pageBlock2, i, rect2, i2, N);
                        ft9 ft9Var6 = ft9Var2;
                        if (j != null) {
                            bs9Var2 = j;
                        }
                        i9++;
                        ft9Var3 = ft9Var6;
                        rect2 = rect;
                    }
                    return bs9Var2;
                }
            } else {
                int i10 = i2;
                boolean z3 = pageBlock instanceof TL_iv.pageBlockThinking;
                ArrayList arrayList = ft9Var3.g;
                if (z3) {
                    ys9 ys9Var = new ys9(ft9Var3, new Rect(), i8, ft9Var3.l(pageBlock.text, 0));
                    arrayList.add(ys9Var);
                    return ys9Var;
                }
                if (l.H(pageBlock) || (pageBlock instanceof TL_iv.pageBlockFooter) || (pageBlock instanceof TL_iv.pageBlockParagraph)) {
                    boolean H = l.H(pageBlock);
                    vs9 vs9Var = new vs9(ft9Var3, rect, i8, ft9Var3.l(pageBlock.text, Q(i10, q(pageBlock))));
                    if (H) {
                        vs9Var.k0(nm.M(10.0f), nm.M(6.0f));
                    } else if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        vs9Var.k0(z ? 0 : nm.M(6.0f), nm.M(6.0f));
                    }
                    vs9Var.J = pageBlock instanceof TL_iv.pageBlockHeading1 ? 2131753983 : pageBlock instanceof TL_iv.pageBlockHeading2 ? 2131753982 : pageBlock instanceof TL_iv.pageBlockHeading3 ? 2131753981 : pageBlock instanceof TL_iv.pageBlockHeading4 ? 2131753980 : pageBlock instanceof TL_iv.pageBlockHeading5 ? 2131753979 : pageBlock instanceof TL_iv.pageBlockHeading6 ? 2131753978 : pageBlock instanceof TL_iv.pageBlockFooter ? 2131753985 : 0;
                    arrayList.add(vs9Var);
                    return vs9Var;
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                    ft9 ft9Var7 = ft9Var3.P;
                    if (ft9Var7 != null) {
                        ArrayList arrayList2 = ft9Var7.g;
                        int size = arrayList2.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList2.get(i11);
                            i11++;
                            bs9 bs9Var3 = (bs9) obj;
                            if (ps9.class.isInstance(bs9Var3) && (bs9Var3 instanceof ps9)) {
                                String str = ((ps9) bs9Var3).t0;
                                String w = w(pageBlock.text);
                                if ((str == null || str.length() > w.length() || w.length() <= 0) ? false : w.startsWith(str)) {
                                    bs9Var = (bs9) ps9.class.cast(bs9Var3);
                                    break;
                                }
                            }
                        }
                    }
                    bs9Var = null;
                    ps9 ps9Var = new ps9(ft9Var3, rect, ft9Var3.B, pageblockpreformatted, (ps9) bs9Var);
                    ps9Var.J = 2131754008;
                    arrayList.add(ps9Var);
                    return ps9Var;
                }
                ft9 ft9Var8 = ft9Var3;
                boolean z4 = pageBlock instanceof TL_iv.pageBlockList;
                TextPaint textPaint = ft9Var8.x;
                if (!z4) {
                    ft9 ft9Var9 = ft9Var8;
                    boolean z5 = true;
                    if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                        TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                        int i12 = i + 1;
                        textPaint.setTextSize(nm.M(fna.S0));
                        new TextPaint(textPaint).setTypeface(nm.o());
                        int M = nm.M(16.0f);
                        for (int i13 = 0; i13 < pageblockorderedlist.items.size(); i13++) {
                            M = Math.max(M, nm.M(8.0f) + ((int) Math.ceil(r1.measureText(M(pageblockorderedlist, r12, i13)))) + (pageblockorderedlist.items.get(i13).checkbox ? nm.M(26.0f) : 0));
                        }
                        Rect rect3 = new Rect(rect);
                        if (ft9Var9.H()) {
                            rect3.right += M;
                        } else {
                            rect3.left += M;
                        }
                        int i14 = 0;
                        while (i14 < pageblockorderedlist.items.size()) {
                            mhc mhcVar = pageblockorderedlist.items.get(i14);
                            if (mhcVar instanceof ohc) {
                                ohc ohcVar = (ohc) mhcVar;
                                vs9 vs9Var2 = new vs9(ft9Var9, new Rect(rect3), i8, ft9Var9.l(ohcVar.text, i10));
                                vs9Var2.n = M;
                                vs9Var2.d0(M(pageblockorderedlist, ohcVar, i14));
                                if (ohcVar.checkbox) {
                                    vs9Var2.c0(ohcVar, ohcVar.checked);
                                }
                                boolean z6 = ohcVar.checkbox;
                                boolean z7 = ohcVar.checked;
                                vs9Var2.w = i12;
                                vs9Var2.x = z5;
                                vs9Var2.y = z6;
                                vs9Var2.H = z7;
                                arrayList.add(vs9Var2);
                            } else if (mhcVar instanceof nhc) {
                                nhc nhcVar = (nhc) mhcVar;
                                if (!nhcVar.blocks.isEmpty()) {
                                    boolean z8 = false;
                                    int i15 = 0;
                                    while (i15 < nhcVar.blocks.size()) {
                                        ft9 ft9Var10 = ft9Var9;
                                        int i16 = i12;
                                        bs9 j2 = ft9Var10.j(nhcVar.blocks.get(i15), i16, new Rect(rect3), i10, N(i15, nhcVar.blocks));
                                        ft9Var9 = ft9Var10;
                                        i12 = i16;
                                        int i17 = i10;
                                        if (j2 != null && !z8) {
                                            j2.n = M;
                                            if (nhcVar.checkbox) {
                                                j2.c0(nhcVar, nhcVar.checked);
                                            }
                                            j2.d0(M(pageblockorderedlist, nhcVar, i14));
                                            if (nhcVar.checkbox) {
                                                j2.c0(nhcVar, nhcVar.checked);
                                            }
                                            boolean z9 = nhcVar.checkbox;
                                            boolean z10 = nhcVar.checked;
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
                                        bs9 bs9Var4 = (bs9) arrayList.get(size3);
                                        if (bs9Var4.w == 0) {
                                            bs9Var4.w = i12;
                                            bs9Var4.x = true;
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
                    ArrayList arrayList3 = ft9Var9.h;
                    if (z11) {
                        int i19 = rect.left;
                        int size4 = arrayList.size();
                        TL_iv.pageBlockBlockquote pageblockblockquote2 = (TL_iv.pageBlockBlockquote) pageBlock;
                        SpannableStringBuilder l = ft9Var9.l(pageBlock.text, Q(i18, q(pageBlock)));
                        TL_iv.RichText richText = pageblockblockquote2.caption;
                        SpannableStringBuilder l2 = (richText == null || TextUtils.isEmpty(w(richText))) ? null : ft9Var9.l(pageblockblockquote2.caption, Q(i18, 11));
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
                            ?? ws9Var = new ws9(ft9Var9, new Rect(nm.M(12.0f) + rect.left, nm.M(4.0f) + rect.top, nm.M(20.0f) + rect.right, nm.M(4.0f) + rect.bottom), ft9Var9.B, pageblockblockquote2, spannableStringBuilder);
                            pageblockblockquote = pageblockblockquote2;
                            ws9Var.h0 = i20;
                            ws9Var.k0(nm.M(8.0f), nm.M(8.0f));
                            rs9Var = ws9Var;
                        } else {
                            pageblockblockquote = pageblockblockquote2;
                            rs9Var = new rs9(ft9Var9, new Rect(nm.M(12.0f) + rect.left, nm.M(12.0f) + rect.top, nm.M(12.0f) + rect.right, nm.M(14.0f) + rect.bottom), ft9Var9.B, l, l2, Layout.Alignment.ALIGN_NORMAL);
                        }
                        rs9Var.J = 2131753949;
                        arrayList.add(rs9Var);
                        arrayList3.add(new yr9(size4, arrayList.size() - 1, i19, i, nm.M(8.0f), pageblockblockquote.collapsed ? nm.M(8.0f) : 0));
                        return rs9Var;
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
                            j(pageblockblockquoteblocks.blocks.get(i23), i22, new Rect(nm.M(12.0f) + rect.left, rect.top + (i23 == 0 ? nm.M(4.0f) : 0), nm.M(12.0f) + rect.right, rect.bottom + ((!(i23 == pageblockblockquoteblocks.blocks.size() + (-1)) || z12) ? 0 : nm.M(4.0f))), Q(i18, 9), N(i23, pageblockblockquoteblocks.blocks));
                            i23++;
                            i18 = i18;
                            arrayList4 = arrayList5;
                            f = f2;
                        }
                        int i24 = i18;
                        float f3 = f;
                        ArrayList arrayList6 = arrayList4;
                        if (arrayList6.size() > size5) {
                            ((bs9) arrayList6.get(size5)).I = 2131753949;
                        }
                        if (z12) {
                            vs9 vs9Var3 = new vs9(this, new Rect(nm.M(12.0f) + rect.left, rect.top, nm.M(12.0f) + rect.right, nm.M(f3) + rect.bottom), i8, new SpannableStringBuilder(l(pageblockblockquoteblocks.caption, Q(i24, 11))));
                            vs9Var3.h0 = 0;
                            vs9Var3.k0(nm.M(2.0f), 0);
                            arrayList6.add(vs9Var3);
                        }
                        arrayList3.add(new yr9(size5, arrayList6.size() - 1, i21, i, 0, 0));
                        return null;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                        SpannableStringBuilder l3 = l(pageBlock.text, Q(i18, q(pageBlock)));
                        TL_iv.RichText richText3 = pageblockpullquote.caption;
                        qs9 qs9Var = new qs9(this, new Rect(nm.M(30.0f) + rect.left, nm.M(16.0f) + rect.top, nm.M(30.0f) + rect.right, nm.M(16.0f) + rect.bottom), this.B, l3, (richText3 == null || TextUtils.isEmpty(w(richText3))) ? null : l(pageblockpullquote.caption, Q(i18, 11)), Layout.Alignment.ALIGN_CENTER);
                        qs9Var.J = 2131753950;
                        arrayList4.add(qs9Var);
                        return qs9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                        ds9 ds9Var = new ds9(this, rect, i8, (TL_iv.pageBlockButtonRow) pageBlock);
                        ds9Var.J = 2131754867;
                        arrayList4.add(ds9Var);
                        return ds9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockTable) {
                        try {
                            us9 us9Var = new us9(this, rect, i8, (TL_iv.pageBlockTable) pageBlock);
                            us9Var.J = 2131754850;
                            arrayList4.add(us9Var);
                            return us9Var;
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                    }
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        ms9 ms9Var = new ms9(this, rect, i8, (TL_iv.pageBlockMath) pageBlock);
                        arrayList4.add(ms9Var);
                        return ms9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockDivider) {
                        js9 js9Var = new js9(this, rect, i8);
                        arrayList4.add(js9Var);
                        return js9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                        TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                        os9 os9Var = new os9(this, rect, this.B, pageblockphoto, arrayList4.isEmpty());
                        arrayList4.add(os9Var);
                        k(pageblockphoto.caption, rect, i18);
                        return os9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockVideo) {
                        TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                        at9 at9Var = new at9(this, rect, this.B, pageblockvideo, arrayList4.isEmpty());
                        arrayList4.add(at9Var);
                        k(pageblockvideo.caption, rect, i18);
                        return at9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockCollage) {
                        TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                        gs9 gs9Var = new gs9(this, rect, this.B, pageblockcollage, arrayList4.isEmpty());
                        arrayList4.add(gs9Var);
                        k(pageblockcollage.caption, rect, i18);
                        return gs9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                        ss9 ss9Var = new ss9(this, rect, this.B, pageblockslideshow, arrayList4.isEmpty());
                        arrayList4.add(ss9Var);
                        k(pageblockslideshow.caption, rect, i18);
                        return ss9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockMap) {
                        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                        ls9 ls9Var = new ls9(this, rect, i8, pageblockmap);
                        arrayList4.add(ls9Var);
                        k(pageblockmap.caption, rect, i18);
                        return ls9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockAudio) {
                        TL_iv.pageBlockAudio pageblockaudio = (TL_iv.pageBlockAudio) pageBlock;
                        HashMap hashMap = this.m;
                        if (((xa7) hashMap.get(pageblockaudio)) == null && (s = s(pageblockaudio.audio_id)) != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            int i25 = -Long.valueOf(pageblockaudio.audio_id).hashCode();
                            pageblockaudio.mid = i25;
                            tL_message.id = i25;
                            xa7 xa7Var = this.b;
                            tL_message.realId = xa7Var.Q1();
                            tL_message.dialog_id = xa7.E0(xa7Var.k);
                            cic cicVar = xa7Var.k.peer_id;
                            tL_message.peer_id = cicVar;
                            int i26 = this.a;
                            if (cicVar == null) {
                                tic ticVar = new tic();
                                tL_message.peer_id = ticVar;
                                ticVar.user_id = b6f.h(i26).e();
                            }
                            tic ticVar2 = new tic();
                            tL_message.from_id = ticVar2;
                            ticVar2.user_id = b6f.h(i26).e();
                            tL_message.date = (int) (System.currentTimeMillis() / 1000);
                            tL_message.message = "";
                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                            tL_message.media = tL_messageMediaDocument;
                            tL_messageMediaDocument.flags |= 3;
                            tL_messageMediaDocument.document = s;
                            tL_message.flags |= 768;
                            xa7 xa7Var2 = new xa7(i26, tL_message, false, true);
                            this.l.add(xa7Var2);
                            hashMap.put(pageblockaudio, xa7Var2);
                        }
                        as9 as9Var = new as9(this, rect, i8, pageblockaudio);
                        arrayList4.add(as9Var);
                        k(pageblockaudio.caption, rect, i18);
                        return as9Var;
                    }
                    if (pageBlock instanceof TL_iv.pageBlockDocument) {
                        TL_iv.pageBlockDocument pageblockdocument = (TL_iv.pageBlockDocument) pageBlock;
                        ks9 ks9Var = new ks9(this, rect, i8, pageblockdocument);
                        arrayList4.add(ks9Var);
                        k(pageblockdocument.caption, rect, i18);
                        return ks9Var;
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
                        AtomicInteger atomicInteger = ku9.y0;
                        if (pageblockembed.html != null && fyf.m(pageblockembed.url)) {
                            if (fyf.m(pageblockembed.url)) {
                                String str3 = pageblockembed.url;
                                int k0 = i8 + (ku9.k0() << 1);
                                cyf cyfVar = fyf.m(str3) ? (cyf) fyf.a.get(str3) : null;
                                if (cyfVar != null && (i3 = cyfVar.e) != 0) {
                                    k0 = Math.min(k0, nm.M(Math.max(yv7.d3, i3)));
                                }
                                i8 = k0 - (ku9.k0() << 1);
                            }
                            ku9 ku9Var = new ku9(this, rect, i8, pageblockembed, arrayList4.isEmpty());
                            arrayList4.add(ku9Var);
                            k(pageblockembed.caption, rect, i18);
                            return ku9Var;
                        }
                    }
                    if (pageBlock instanceof TL_iv.pageBlockUnsupported) {
                        int M2 = esg.a(i18, 9) ? nm.M(6.0f) : i > 0 ? nm.M(4.0f) : 0;
                        zs9 zs9Var = new zs9(this, new Rect((rect.left + M2) - nm.M(7.0f), Math.max(nm.M(14.0f), rect.top), (rect.right + M2) - nm.M(7.0f), Math.max(nm.M(14.0f), rect.bottom)), this.B, arrayList4.size(), i);
                        this.e.add(zs9Var);
                        if (i == 0) {
                            this.f.add(zs9Var);
                        }
                        arrayList4.add(zs9Var);
                        return zs9Var;
                    }
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        boolean z13 = y21.a;
                        return null;
                    }
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    hs9 hs9Var = new hs9(this, rect, this.B, pageblockdetails, l(pageblockdetails.title, i18 & (-17)));
                    arrayList4.add(hs9Var);
                    for (int i27 = 0; i27 < pageblockdetails.blocks.size(); i27++) {
                        j(pageblockdetails.blocks.get(i27), i + 1, rect, i18, N(i27, pageblockdetails.blocks));
                    }
                    arrayList4.add(new is9(this, new Rect(rect.left, 0, rect.right, 0), i8));
                    for (int size6 = arrayList4.size(); size6 < arrayList4.size(); size6++) {
                        bs9 bs9Var5 = (bs9) arrayList4.get(size6);
                        if (bs9Var5.R == null) {
                            bs9Var5.R = hs9Var;
                        }
                    }
                    return hs9Var;
                }
                TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                int i28 = i + 1;
                textPaint.setTextSize(nm.M(fna.S0));
                int M3 = nm.M(16.0f);
                for (int i29 = 0; i29 < pageblocklist.items.size(); i29++) {
                    M3 = Math.max(M3, pageblocklist.items.get(i29).checkbox ? nm.M(26.0f) : nm.M(16.0f));
                }
                Rect rect4 = new Rect(rect);
                if (ft9Var8.H()) {
                    rect4.right += M3;
                } else {
                    rect4.left += M3;
                }
                int i30 = 0;
                while (i30 < pageblocklist.items.size()) {
                    hhc hhcVar = pageblocklist.items.get(i30);
                    String str4 = "•◦▪";
                    if (hhcVar instanceof khc) {
                        khc khcVar = (khc) hhcVar;
                        vs9 vs9Var4 = new vs9(ft9Var8, new Rect(rect4), i8, ft9Var8.l(khcVar.text, i10));
                        vs9Var4.n = M3;
                        if (khcVar.checkbox) {
                            vs9Var4.c0(khcVar, khcVar.checked);
                        } else {
                            vs9Var4.d0("•◦▪".charAt(i % 3) + "");
                        }
                        boolean z14 = khcVar.checkbox;
                        boolean z15 = khcVar.checked;
                        vs9Var4.w = i28;
                        vs9Var4.x = z2;
                        vs9Var4.y = z14;
                        vs9Var4.H = z15;
                        arrayList.add(vs9Var4);
                    } else if (hhcVar instanceof ihc) {
                        ihc ihcVar2 = (ihc) hhcVar;
                        if (!ihcVar2.blocks.isEmpty()) {
                            boolean z16 = z2;
                            char c = z16 ? 1 : 0;
                            ?? r0 = z16;
                            while (r0 < ihcVar2.blocks.size()) {
                                String str5 = str4;
                                int i31 = r0;
                                bs9 j3 = j(ihcVar2.blocks.get(r0), i28, new Rect(rect4), i10, N(r0, ihcVar2.blocks));
                                int i32 = i28;
                                if (j3 == null || c != 0) {
                                    ihcVar = ihcVar2;
                                } else {
                                    j3.n = M3;
                                    if (ihcVar2.checkbox) {
                                        j3.c0(ihcVar2, ihcVar2.checked);
                                    } else {
                                        j3.d0(str5.charAt(i % 3) + "");
                                    }
                                    boolean z17 = ihcVar2.checkbox;
                                    boolean z18 = ihcVar2.checked;
                                    j3.w = i32;
                                    ihcVar = ihcVar2;
                                    j3.x = false;
                                    j3.y = z17;
                                    j3.H = z18;
                                    c = 1;
                                }
                                i28 = i32;
                                r0 = i31 + 1;
                                ft9Var8 = this;
                                ihcVar2 = ihcVar;
                                str4 = str5;
                                c = c;
                            }
                            i6 = i28;
                            ft9Var = ft9Var8;
                            int size7 = arrayList.size();
                            for (int size8 = arrayList.size(); size8 < size7; size8++) {
                                bs9 bs9Var6 = (bs9) arrayList.get(size8);
                                if (bs9Var6.w == 0) {
                                    bs9Var6.w = i6;
                                    bs9Var6.x = false;
                                }
                            }
                            i30++;
                            ft9Var8 = ft9Var;
                            z2 = false;
                            i28 = i6;
                        }
                    }
                    i6 = i28;
                    ft9Var = ft9Var8;
                    i30++;
                    ft9Var8 = ft9Var;
                    z2 = false;
                    i28 = i6;
                }
            }
        }
        return null;
    }

    public final void k(ghc ghcVar, Rect rect, int i) {
        if (ghcVar != null) {
            TL_iv.RichText richText = ghcVar.text;
            boolean z = false;
            boolean z2 = (richText == null || (richText instanceof TL_iv.textEmpty)) ? false : true;
            TL_iv.RichText richText2 = ghcVar.credit;
            if (richText2 != null && !(richText2 instanceof TL_iv.textEmpty)) {
                z = true;
            }
            if (z2 || z) {
                int Q = Q(i, 10);
                this.g.add(new fs9(this, new Rect(rect.left, nm.M(6.0f) + rect.top, rect.right, rect.bottom), this.B, z2 ? l(ghcVar.text, Q) : null, z ? l(ghcVar.credit, Q) : null));
            }
        }
    }

    public final SpannableStringBuilder l(TL_iv.RichText richText, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i == 0) {
            m(richText, spannableStringBuilder, 0);
        } else {
            n(richText, spannableStringBuilder, i, new ct9(this, i, false));
        }
        if (richText != null && spannableStringBuilder.length() > 0) {
            spannableStringBuilder.setSpan(new zr9(richText, i), 0, spannableStringBuilder.length(), 33);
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
                    boolean j = ju9.j(textdiff.text);
                    boolean j2 = ju9.j(textdiff.old_text);
                    if (!j) {
                        TL_iv.RichText richText2 = textdiff.text;
                        if (j2) {
                            n(richText2, spannableStringBuilder, i, new the(y(TLObject.FLAG_12), 0));
                        } else {
                            n(richText2, spannableStringBuilder, i, new zxa());
                        }
                    } else if (!j2) {
                        n(textdiff.old_text, spannableStringBuilder, i, new the(y(TLObject.FLAG_13), 0));
                    }
                } else if (richText instanceof TL_iv.textBold) {
                    int i2 = i | 16;
                    n(richText.text, spannableStringBuilder, i2, new ct9(this, i2, false));
                } else if (richText instanceof TL_iv.textItalic) {
                    int i3 = i | 32;
                    n(richText.text, spannableStringBuilder, i3, new ct9(this, i3, false));
                } else if (richText instanceof TL_iv.textUnderline) {
                    int i4 = i | 64;
                    n(richText.text, spannableStringBuilder, i4, new ct9(this, i4, false));
                } else if (richText instanceof TL_iv.textStrike) {
                    int i5 = i | 128;
                    n(richText.text, spannableStringBuilder, i5, new ct9(this, i5, false));
                } else if (richText instanceof TL_iv.textFixed) {
                    int i6 = i | 256;
                    n(richText.text, spannableStringBuilder, i6, new ct9(this, i6, false));
                } else if (richText instanceof TL_iv.textUrl) {
                    n(richText.text, spannableStringBuilder, i, new j3f(((TL_iv.textUrl) richText).url, y(1024)));
                } else if (richText instanceof TL_iv.textEmail) {
                    n(richText.text, spannableStringBuilder, i, new j3f("mailto:" + ((TL_iv.textEmail) richText).email, y(1024)));
                } else if (richText instanceof TL_iv.textConcat) {
                    for (int i7 = 0; i7 < richText.texts.size(); i7++) {
                        m(richText.texts.get(i7), spannableStringBuilder, i);
                    }
                } else if (richText instanceof TL_iv.textSubscript) {
                    int i8 = i | 2048;
                    n(richText.text, spannableStringBuilder, i8, new ct9(this, i8, false));
                } else if (richText instanceof TL_iv.textSuperscript) {
                    int i9 = i | TLObject.FLAG_12;
                    n(richText.text, spannableStringBuilder, i9, new ct9(this, i9, false));
                } else if (richText instanceof TL_iv.textMarked) {
                    int i10 = i | TLObject.FLAG_13;
                    n(richText.text, spannableStringBuilder, i10, new ct9(this, i10, false));
                } else if (richText instanceof TL_iv.textPhone) {
                    TL_iv.textPhone textphone = (TL_iv.textPhone) richText;
                    String i11 = sf8.i(textphone.phone, false);
                    if (textphone.phone.startsWith("+")) {
                        i11 = h50.i("+", i11);
                    }
                    n(richText.text, spannableStringBuilder, i, new j3f(h50.i("tel:", i11), y(1024)));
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
                    n(richText3, spannableStringBuilder, i, new yv4((byte) 5));
                } else if (richText instanceof TL_iv.textMath) {
                    TL_iv.textMath textmath = (TL_iv.textMath) richText;
                    if (textmath.bitmap == null && !textmath.tried) {
                        textmath.tried = true;
                        o66 a = o66.a(textmath.source, nm.M(this.M + 4), true);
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
                        spannableStringBuilder.setSpan(new nge(null, textmath.bitmap, textmath.w, textmath.h, aje.u0(aje.A6, this.D), textmath.depth), length2, length3, 33);
                        String str3 = textmath.source;
                        if (str3 != null && !str3.isEmpty()) {
                            spannableStringBuilder.setSpan(new hhe(textmath.source), length2, length3, 33);
                        }
                    }
                } else if (richText instanceof TL_iv.textCustomEmoji) {
                    TL_iv.textCustomEmoji textcustomemoji = (TL_iv.textCustomEmoji) richText;
                    CharSequence charSequence = TextUtils.isEmpty(textcustomemoji.alt) ? "😀" : textcustomemoji.alt;
                    int length4 = spannableStringBuilder.length();
                    spannableStringBuilder.append(charSequence);
                    int length5 = spannableStringBuilder.length();
                    boolean a2 = esg.a(i, 13);
                    int i12 = i & 15;
                    if (i12 < 1 || i12 > 6) {
                        size = new nn(textcustomemoji.document_id, a2 ? 1.0f : 1.2f, (Paint.FontMetricsInt) null).setSize(nm.M(this.M + 4 + (a2 ? -2 : 4)));
                    } else {
                        TextPaint textPaint = new TextPaint(this.w);
                        new ct9(this, i, true).a(textPaint);
                        size = new nn(textcustomemoji.document_id, 0.85f, textPaint.getFontMetricsInt());
                    }
                    spannableStringBuilder.setSpan(size, length4, length5, 33);
                } else if (richText instanceof TL_iv.textSpoiler) {
                    n(richText.text, spannableStringBuilder, i, new the(y(256), 0));
                } else if (richText instanceof TL_iv.textMention) {
                    TLRPC.TL_messageEntityMention tL_messageEntityMention = new TLRPC.TL_messageEntityMention();
                    she sheVar = new she();
                    sheVar.d = tL_messageEntityMention;
                    n(richText.text, spannableStringBuilder, i, new h3f(w(richText), sheVar));
                } else if (richText instanceof TL_iv.textHashtag) {
                    TLRPC.TL_messageEntityHashtag tL_messageEntityHashtag = new TLRPC.TL_messageEntityHashtag();
                    she sheVar2 = new she();
                    sheVar2.d = tL_messageEntityHashtag;
                    n(richText.text, spannableStringBuilder, i, new h3f(w(richText), sheVar2));
                } else if (richText instanceof TL_iv.textBotCommand) {
                    n(richText.text, spannableStringBuilder, i, new e3f(w(richText), D() ? 1 : 0, null));
                } else if (richText instanceof TL_iv.textCashtag) {
                    TLRPC.TL_messageEntityCashtag tL_messageEntityCashtag = new TLRPC.TL_messageEntityCashtag();
                    she sheVar3 = new she();
                    sheVar3.d = tL_messageEntityCashtag;
                    n(richText.text, spannableStringBuilder, i, new h3f(w(richText), sheVar3));
                } else if (richText instanceof TL_iv.textAutoUrl) {
                    n(richText.text, spannableStringBuilder, i, new j3f(w(richText), y(1024)));
                } else if (richText instanceof TL_iv.textAutoEmail) {
                    n(richText.text, spannableStringBuilder, i, new j3f("mailto:".concat(w(richText)), y(1024)));
                } else if (richText instanceof TL_iv.textAutoPhone) {
                    String w = w(richText);
                    String i13 = sf8.i(w, false);
                    if (w.startsWith("+")) {
                        i13 = h50.i("+", i13);
                    }
                    n(richText.text, spannableStringBuilder, i, new j3f(h50.i("tel:", i13), y(1024)));
                } else if (richText instanceof TL_iv.textTonAddress) {
                    n(richText.text, spannableStringBuilder, i, new h3f("tonaddress:".concat(w(richText)), (she) null));
                } else if (richText instanceof TL_iv.textBankCard) {
                    n(richText.text, spannableStringBuilder, i, new h3f("card:".concat(w(richText)), (she) null));
                } else if (richText instanceof TL_iv.textMentionName) {
                    n(richText.text, spannableStringBuilder, i, new k3f(String.valueOf(((TL_iv.textMentionName) richText).user_id), D() ? 1 : 0, null));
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
                    ct9 ct9Var = new ct9(this, i14, false);
                    gt4 gt4Var = new gt4(w(richText), null, tL_messageEntityFormattedDate);
                    int length6 = spannableStringBuilder.length();
                    m(richText4, spannableStringBuilder, i14);
                    if (spannableStringBuilder.length() > length6) {
                        T(ct9Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                        T(gt4Var, spannableStringBuilder, length6, spannableStringBuilder.length());
                    }
                } else if (richText instanceof TL_iv.textButton) {
                    int length7 = spannableStringBuilder.length();
                    spannableStringBuilder.append("*");
                    es9 es9Var = new es9(this, this.B, (TL_iv.textButton) richText, null);
                    es9Var.d = 1.2f;
                    spannableStringBuilder.setSpan(es9Var, length7, spannableStringBuilder.length(), 33);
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
            ((bs9) arrayList.get(i)).q(arrayList2);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            ((fp7) arrayList2.get(i2)).getClass();
        }
        return arrayList2;
    }

    public final int r(int i, vd2 vd2Var) {
        ArrayList arrayList = this.g;
        if (i >= 0 && i < arrayList.size() && vd2Var != null && (this.s || this.u)) {
            float max = Math.max(0.0f, Math.min(1.0f, vd2Var.N1));
            bs9 bs9Var = (bs9) arrayList.get(i);
            return Math.round(nm.V1(bs9Var.U, bs9Var.S, max));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            bs9 bs9Var2 = (bs9) arrayList.get(i3);
            boolean S = bs9Var2.S();
            if (i3 == i) {
                return i2;
            }
            if (S) {
                i2 = ((vd2Var == null || !(this.s || this.u)) ? bs9Var2.J() : nm.Y1(Math.max(0.0f, Math.min(1.0f, vd2Var.N1)), bs9Var2.V, bs9Var2.T)) + i2;
            }
        }
        return this.A;
    }

    public final TLRPC.Document s(long j) {
        ylc ylcVar = this.c;
        if (ylcVar == null) {
            return null;
        }
        ArrayList<TLRPC.Document> arrayList = ylcVar.documents;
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
        if (!this.d || this.A <= nm.M(900.0f)) {
            return this.A + (this.d ? nm.M(50.0f) : 0);
        }
        return nm.M(950.0f);
    }

    public final TLRPC.Photo u(long j) {
        ylc ylcVar = this.c;
        if (ylcVar == null) {
            return null;
        }
        ArrayList<TLRPC.Photo> arrayList = ylcVar.photos;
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
        bs9 bs9Var;
        int i4;
        String str;
        ft9 ft9Var = this;
        ArrayList arrayList = ft9Var.n;
        if (arrayList.isEmpty() || (max = Math.max(i, i2)) <= (min = Math.min(i, i2))) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i5 = 0;
        int i6 = -1;
        while (i5 < arrayList.size()) {
            Layout a = ((mhe) arrayList.get(i5)).a();
            if (a != null && a.getText() != null) {
                CharSequence text = a.getText();
                ArrayList arrayList4 = ft9Var.o;
                int intValue = i5 < arrayList4.size() ? ((Integer) arrayList4.get(i5)).intValue() : 0;
                int length = text.length() + intValue;
                int max2 = Math.max(min, intValue);
                int min2 = Math.min(max, length);
                if (min2 > max2) {
                    ArrayList arrayList5 = ft9Var.p;
                    int intValue2 = i5 < arrayList5.size() ? ((Integer) arrayList5.get(i5)).intValue() : -1;
                    if (intValue2 >= 0) {
                        ArrayList arrayList6 = ft9Var.g;
                        if (intValue2 < arrayList6.size()) {
                            bs9Var = (bs9) arrayList6.get(intValue2);
                            String str2 = "";
                            if (bs9Var instanceof us9) {
                                ArrayList O = ft9Var.O(intValue2);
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
                                    int i10 = !(bs9Var instanceof vs9) ? ((vs9) bs9Var).h0 : -1;
                                    boolean z = !(bs9Var instanceof xs9) && ((xs9) bs9Var).d0 == arrayList.get(i5);
                                    i4 = bs9Var == null ? bs9Var.w : 0;
                                    if (i4 > 0 || i10 >= 0) {
                                        d(sb, arrayList3);
                                        if (!(bs9Var instanceof ps9)) {
                                            SpannableStringBuilder Z = Z(text.subSequence(i8, i9));
                                            String str3 = ((ps9) bs9Var).v0;
                                            StringBuilder sb2 = new StringBuilder();
                                            tq9.g(sb2, Z);
                                            String sb3 = sb2.toString();
                                            if (!sb3.isEmpty()) {
                                                StringBuilder sb4 = new StringBuilder();
                                                if (TextUtils.isEmpty(str3)) {
                                                    sb4.append("<pre>");
                                                } else {
                                                    sb4.append("<pre language=\"");
                                                    sb4.append(tq9.s(str3));
                                                    sb4.append("\">");
                                                }
                                                str2 = h50.k(sb4, sb3, "</pre>");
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
                                        boolean z2 = bs9Var.x;
                                        while (true) {
                                            str = "</ul>";
                                            if (arrayList3.size() <= i4) {
                                                break;
                                            }
                                            if (((Boolean) rh4.n(1, arrayList3)).booleanValue()) {
                                                str = "</ol>";
                                            }
                                            sb.append(str);
                                        }
                                        while (arrayList3.size() < i4) {
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        if (!arrayList3.isEmpty() && ((Boolean) h50.g(1, arrayList3)).booleanValue() != z2) {
                                            sb.append(((Boolean) rh4.n(1, arrayList3)).booleanValue() ? "</ol>" : "</ul>");
                                            sb.append(z2 ? "<ol>" : "<ul>");
                                            arrayList3.add(Boolean.valueOf(z2));
                                        }
                                        sb.append("<li");
                                        if (bs9Var.y) {
                                            sb.append(" data-checkbox=\"1\"");
                                            if (bs9Var.H) {
                                                sb.append(" data-checked=\"1\"");
                                            }
                                        }
                                        sb.append('>');
                                        SpannableStringBuilder Z2 = Z(text.subSequence(i8, i9));
                                        StringBuilder sb5 = new StringBuilder();
                                        tq9.g(sb5, Z2);
                                        sb.append(sb5.toString());
                                        sb.append("</li>");
                                    }
                                }
                                d(sb, arrayList3);
                                Y(sb, arrayList2, O);
                                int i82 = max2 - intValue;
                                int i92 = min2 - intValue;
                                if (!(bs9Var instanceof vs9)) {
                                }
                                if (bs9Var instanceof xs9) {
                                }
                                if (bs9Var == null) {
                                }
                                if (i4 > 0) {
                                }
                                d(sb, arrayList3);
                                if (!(bs9Var instanceof ps9)) {
                                }
                            } else if (intValue2 != i6) {
                                d(sb, arrayList3);
                                Y(sb, arrayList2, ft9Var.O(intValue2));
                                TL_iv.pageBlockTable pageblocktable = ((us9) bs9Var).c0;
                                if (pageblocktable != null) {
                                    StringBuilder sb6 = new StringBuilder();
                                    tq9.H(sb6, pageblocktable);
                                    str2 = sb6.toString();
                                }
                                sb.append(str2);
                                i3 = min;
                                i6 = intValue2;
                            }
                            i5++;
                            ft9Var = this;
                            min = i3;
                        }
                    }
                    bs9Var = null;
                    String str22 = "";
                    if (bs9Var instanceof us9) {
                    }
                    i5++;
                    ft9Var = this;
                    min = i3;
                }
            }
            i3 = min;
            i5++;
            ft9Var = this;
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

    public ft9(xa7 xa7Var, int i, ft9 ft9Var) {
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
        this.y = new ij9(null);
        this.z = new bl2((byte) 17);
        this.K = new RectF();
        this.b = xa7Var;
        this.B = i;
        this.a = xa7Var.K1;
        I(ft9Var);
    }
}
