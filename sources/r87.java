// default package

import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class r87 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final boolean d;
    public float e;
    public final ArrayList f = new ArrayList();
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    /* JADX WARN: Can't wrap try/catch for region: R(15:208|(3:209|210|211)|212|(1:214)(11:244|(1:246)|216|217|218|(1:220)(1:241)|221|222|(1:240)(1:226)|(5:229|230|(1:235)|232|233)|234)|215|216|217|218|(0)(0)|221|222|(1:224)|240|(1:239)(5:229|230|(0)|232|233)|234) */
    /* JADX WARN: Can't wrap try/catch for region: R(46:115|(1:117)|118|(1:120)(1:366)|121|(1:123)(1:365)|124|(1:126)|127|(1:364)(2:130|(35:132|133|(3:135|(1:(1:138))(1:337)|336)(2:338|(1:(5:341|(1:343)(1:349)|344|(1:346)(1:348)|347)(7:350|(1:352)(1:362)|353|(1:355)(1:361)|356|(1:358)(1:360)|359)))|139|(2:141|(1:143)(2:331|(1:333)(1:334)))(1:335)|144|(1:146)(1:(1:329)(28:330|148|(3:150|(1:309)(3:156|(1:158)(1:308)|159)|160)(5:310|(1:312)(6:315|316|317|(1:324)(1:321)|322|323)|313|314|275)|161|(1:167)|168|169|170|(1:174)|175|176|177|178|179|(1:181)|182|(1:184)|185|(3:187|(8:189|190|191|192|193|194|196|197)|203)(1:299)|204|(6:206|(17:208|209|210|211|212|(1:214)(11:244|(1:246)|216|217|218|(1:220)(1:241)|221|222|(1:240)(1:226)|(5:229|230|(1:235)|232|233)|234)|215|216|217|218|(0)(0)|221|222|(1:224)|240|(1:239)(5:229|230|(0)|232|233)|234)|249|250|(1:(1:253))(2:(1:284)|285)|254)(3:286|(5:288|(1:290)(1:297)|291|(1:293)(1:296)|294)(1:298)|295)|255|(1:257)(2:276|(3:278|(1:280)(1:282)|281))|258|(5:264|(1:266)(4:270|(1:272)|268|269)|267|268|269)|273|274|275))|147|148|(0)(0)|161|(3:163|165|167)|168|169|170|(2:172|174)|175|176|177|178|179|(0)|182|(0)|185|(0)(0)|204|(0)(0)|255|(0)(0)|258|(7:260|262|264|(0)(0)|267|268|269)|273|274|275))|363|133|(0)(0)|139|(0)(0)|144|(0)(0)|147|148|(0)(0)|161|(0)|168|169|170|(0)|175|176|177|178|179|(0)|182|(0)|185|(0)(0)|204|(0)(0)|255|(0)(0)|258|(0)|273|274|275|113) */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x053b, code lost:
    
        r7 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x04a2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x04a3, code lost:
    
        ve4.g(r0, true);
        r0 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x048d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x048e, code lost:
    
        if (r8 == 0) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0490, code lost:
    
        r34.e = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0493, code lost:
    
        ve4.g(r0, true);
        r15 = 0.0f;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x058d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r87(t87 t87Var, CharSequence charSequence, TextPaint textPaint, int i) {
        boolean z;
        boolean z2;
        int i2;
        int M;
        StaticLayout f5;
        float f;
        int i3;
        int M2;
        boolean z3;
        ArrayList arrayList;
        boolean z4;
        int i4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        TextPaint textPaint2;
        int i5;
        int c;
        CharSequence charSequence2;
        boolean z9;
        boolean z10;
        StaticLayout staticLayout;
        int lineCount;
        int i6;
        int ceil;
        float f2;
        int i7;
        float f3;
        int i8;
        int max;
        int c2;
        float f4;
        float f6;
        int i9;
        float f7;
        int i10;
        int c3;
        StaticLayout staticLayout2;
        float lineLeft;
        int i11;
        int i12;
        TLRPC.Message message;
        t87 t87Var2 = t87Var;
        CharSequence charSequence3 = charSequence;
        this.a = charSequence3;
        this.c = 0;
        boolean z11 = (t87Var2 == null || (message = t87Var2.k) == null || !message.noforwards) ? false : true;
        if (t87Var2 != null && !z11) {
            z11 = zg7.s1(t87Var2.K1).D2(t87.B0(t87Var2.k));
        }
        boolean z12 = z11;
        boolean z13 = t87Var2 != null && t87Var2.P2() && !t87Var2.O3() && textPaint == xtb.o2;
        boolean z14 = charSequence3 instanceof Spanned;
        this.g = z14 && ((zl2[]) ((Spanned) charSequence3).getSpans(0, charSequence3.length(), zl2.class)).length > 0;
        this.j = z14 && ((a79[]) ((Spanned) charSequence3).getSpans(0, charSequence3.length(), a79.class)).length > 0;
        this.l = false;
        this.i = false;
        if (z14) {
            Spanned spanned = (Spanned) charSequence3;
            b79[] b79VarArr = (b79[]) spanned.getSpans(0, spanned.length(), b79.class);
            for (b79 b79Var : b79VarArr) {
                b79Var.b = false;
            }
            z2 = b79VarArr.length == 1 && spanned.getSpanStart(b79VarArr[0]) == 0 && spanned.getSpanEnd(b79VarArr[0]) == spanned.length();
            this.l = z2;
            zl2[] zl2VarArr = (zl2[]) spanned.getSpans(0, spanned.length(), zl2.class);
            z = zl2VarArr.length == 1 && spanned.getSpanStart(zl2VarArr[0]) == 0 && spanned.getSpanEnd(zl2VarArr[0]) == spanned.length();
            this.i = z;
        } else {
            z = false;
            z2 = false;
        }
        try {
            if (z2) {
                M = ol.M(32.0f);
            } else {
                if (!z) {
                    i2 = i;
                    f5 = t87.f5(charSequence3, textPaint, i2, 1.0f, 0.0f, false, Layout.Alignment.ALIGN_NORMAL, t87Var2 == null && t87Var2.S4());
                    if (t87Var2 != null && t87Var2.j2) {
                        i12 = t87Var2.D == 0 ? t87Var2.z2() ? 7 : 12 : 22;
                        i12 = t87Var2.Y4() ? i12 - 8 : i12;
                        if (f5.getLineCount() > i12) {
                            String M0 = pf6.M0(2131746085, null);
                            f = 15.0f;
                            int ceil2 = (int) Math.ceil(textPaint.measureText("… ".concat(M0)) + ol.M(1.0f));
                            float f8 = 0.0f;
                            for (int i13 = 0; i13 < i12; i13++) {
                                f8 = Math.max(f8, f5.getLineRight(i13));
                            }
                            int i14 = i12 - 1;
                            int lineStart = f5.getLineStart(i14);
                            int lineEnd = f5.getLineEnd(i14) - 1;
                            while (lineEnd >= lineStart && f5.getPrimaryHorizontal(lineEnd) >= f8 - ceil2) {
                                lineEnd--;
                            }
                            while (lineEnd >= lineStart && !Character.isWhitespace(charSequence3.charAt(lineEnd))) {
                                lineEnd--;
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(charSequence3.subSequence(0, lineEnd)).append((CharSequence) "… ").append((CharSequence) M0);
                            append.setSpan(new n77((byte) 2), append.length() - M0.length(), append.length(), 33);
                            try {
                                charSequence3 = append;
                                f5 = t87.g5(append, textPaint, i2, 0.0f, false);
                                if (this.l) {
                                    M2 = ol.M(32.0f);
                                } else {
                                    if (!this.i) {
                                        i3 = i2;
                                        int lineCount2 = f5.getLineCount();
                                        z3 = Build.VERSION.SDK_INT < 24;
                                        int ceil3 = !z3 ? 1 : (int) Math.ceil(lineCount2 / 10.0f);
                                        arrayList = new ArrayList();
                                        if (!(charSequence3 instanceof Spanned) && (this.j || this.g)) {
                                            t87.R((Spanned) charSequence3, arrayList);
                                        } else {
                                            if (!z3 || ceil3 == 1) {
                                                z4 = false;
                                                arrayList.add(new s87(0, f5.getText().length()));
                                                int size = arrayList.size();
                                                this.h = z4;
                                                this.k = z4;
                                                this.l = z4;
                                                int i15 = i2;
                                                i4 = 0;
                                                StaticLayout staticLayout3 = f5;
                                                while (i4 < arrayList.size()) {
                                                    q87 q87Var = new q87();
                                                    s87 s87Var = (s87) arrayList.get(i4);
                                                    boolean z15 = s87Var.d;
                                                    String str = s87Var.f;
                                                    int i16 = s87Var.a;
                                                    StaticLayout staticLayout4 = staticLayout3;
                                                    int i17 = s87Var.b;
                                                    q87Var.I = z15;
                                                    q87Var.J = s87Var.c;
                                                    boolean z16 = s87Var.e;
                                                    q87Var.K = z16;
                                                    if (z16) {
                                                        q87Var.F = t87Var2;
                                                    }
                                                    q87Var.c = i4;
                                                    q87Var.a = i4 == 0;
                                                    boolean z17 = i4 == arrayList.size() + (-1);
                                                    q87Var.b = z17;
                                                    if (z17) {
                                                        this.k = q87Var.J;
                                                        this.h = q87Var.I;
                                                    }
                                                    boolean z18 = q87Var.a;
                                                    if (z18 && z17) {
                                                        z5 = z17;
                                                        if (q87Var.J) {
                                                            z6 = true;
                                                            this.l = z6;
                                                            float f9 = 8.0f;
                                                            if (!q87Var.J) {
                                                                if (!z18) {
                                                                    f9 = 6.0f;
                                                                } else if (z5) {
                                                                    int M3 = ol.M(6.0f);
                                                                    q87Var.h = M3;
                                                                    q87Var.f = M3;
                                                                }
                                                                q87Var.f = ol.M(f9);
                                                                q87Var.h = ol.M(7.0f);
                                                            } else if (q87Var.I) {
                                                                if (z13) {
                                                                    q87Var.p(str, z12);
                                                                    q87Var.f = q87Var.i() + (q87Var.a ? 0 : ol.M(8.0f));
                                                                    q87Var.h = ol.M(12.0f) + (q87Var.b ? 0 : ol.M(8.0f));
                                                                } else {
                                                                    q87Var.o(i17 - i16, str, z12);
                                                                    q87Var.f = ol.M(4.0f) + q87Var.N + (q87Var.a ? 0 : ol.M(5.0f));
                                                                    q87Var.h = ol.M(4.0f) + (q87Var.b ? 0 : ol.M(7.0f)) + (q87Var.O ? ol.M(38.0f) : 0);
                                                                }
                                                            }
                                                            z7 = q87Var.I;
                                                            if (z7) {
                                                                z8 = z7;
                                                                textPaint2 = textPaint;
                                                            } else {
                                                                int i18 = i17 - i16;
                                                                z8 = z7;
                                                                textPaint2 = i18 > 220 ? xtb.r2 : i18 > 80 ? xtb.q2 : xtb.p2;
                                                            }
                                                            if (!q87Var.J) {
                                                                c = ol.M(32.0f);
                                                            } else if (z8) {
                                                                c = q87Var.c();
                                                            } else {
                                                                i5 = i3;
                                                                ArrayList arrayList2 = arrayList;
                                                                if (size == 1) {
                                                                    if (q87Var.I && !q87Var.J && (staticLayout4.getText() instanceof Spannable)) {
                                                                        SpannableString b = !TextUtils.isEmpty(str) ? cm2.b(charSequence3.subSequence(i16, i17).toString(), str) : new SpannableString(charSequence3.subSequence(i16, i17));
                                                                        q87Var.s = i5;
                                                                        i11 = 0;
                                                                        staticLayout = t87.g5(b, textPaint2, i5, 0.0f, false);
                                                                        i15 = i5;
                                                                    } else {
                                                                        i11 = 0;
                                                                        q87Var.s = i15;
                                                                        staticLayout = staticLayout4;
                                                                    }
                                                                    q87Var.e = staticLayout;
                                                                    q87Var.n = i11;
                                                                    q87Var.r = staticLayout.getText().length();
                                                                    q87Var.w = staticLayout.getHeight();
                                                                    q87Var.G = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, q87Var.w);
                                                                } else {
                                                                    if (i17 < i16) {
                                                                        charSequence2 = charSequence3;
                                                                        z9 = z12;
                                                                        z10 = z13;
                                                                    } else {
                                                                        q87Var.n = i16;
                                                                        q87Var.r = i17;
                                                                        try {
                                                                            SpannableString valueOf = (!q87Var.I || q87Var.J) ? SpannableString.valueOf(charSequence3.subSequence(i16, i17)) : cm2.b(charSequence3.subSequence(i16, i17).toString(), str);
                                                                            q87Var.s = i5;
                                                                            StaticLayout g5 = t87.g5(valueOf, textPaint2, i5, 0.0f, false);
                                                                            q87Var.e = g5;
                                                                            q87Var.w = g5.getHeight();
                                                                            q87Var.G = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, q87Var.w);
                                                                            staticLayout = staticLayout4;
                                                                        } catch (Exception e) {
                                                                            charSequence2 = charSequence3;
                                                                            z9 = z12;
                                                                            z10 = z13;
                                                                            ve4.g(e, true);
                                                                        }
                                                                    }
                                                                    staticLayout3 = staticLayout4;
                                                                    i4++;
                                                                    z12 = z9;
                                                                    charSequence3 = charSequence2;
                                                                    arrayList = arrayList2;
                                                                    z13 = z10;
                                                                }
                                                                if (q87Var.I && (q87Var.e.getText() instanceof Spannable) && TextUtils.isEmpty(str)) {
                                                                    cm2.c((Spannable) q87Var.e.getText(), 0, q87Var.e.getText().length(), str);
                                                                }
                                                                this.f.add(q87Var);
                                                                lineCount = q87Var.e.getLineCount();
                                                                lineLeft = q87Var.e.getLineLeft(lineCount - 1);
                                                                if (i4 == 0 && lineLeft >= 0.0f) {
                                                                    this.e = lineLeft;
                                                                }
                                                                float f10 = lineLeft;
                                                                float f11 = q87Var.e.getLineWidth(lineCount - 1);
                                                                boolean z19 = z12;
                                                                int ceil4 = (int) Math.ceil(f11);
                                                                ceil4 = ceil4 > i3 + 80 ? i3 : ceil4;
                                                                i6 = size - 1;
                                                                if (i4 == i6) {
                                                                    this.b = ceil4;
                                                                }
                                                                float f12 = ceil4;
                                                                charSequence2 = charSequence3;
                                                                z9 = z19;
                                                                ceil = (int) Math.ceil(Math.max(0.0f, f10) + f12);
                                                                if (q87Var.J) {
                                                                    q87Var.E = 0.0f;
                                                                    f2 = f12;
                                                                    int i19 = 0;
                                                                    while (i19 < lineCount) {
                                                                        int i20 = ceil4;
                                                                        try {
                                                                            staticLayout2 = staticLayout;
                                                                            try {
                                                                                q87Var.E = Math.max(q87Var.E, q87Var.e.getLineRight(i19));
                                                                            } catch (Exception unused) {
                                                                                q87Var.E = this.c;
                                                                                i19++;
                                                                                ceil4 = i20;
                                                                                staticLayout = staticLayout2;
                                                                            }
                                                                        } catch (Exception unused2) {
                                                                            staticLayout2 = staticLayout;
                                                                        }
                                                                        i19++;
                                                                        ceil4 = i20;
                                                                        staticLayout = staticLayout2;
                                                                    }
                                                                } else {
                                                                    f2 = f12;
                                                                }
                                                                int i21 = ceil4;
                                                                StaticLayout staticLayout5 = staticLayout;
                                                                if (lineCount > 1) {
                                                                    int i22 = i21;
                                                                    int i23 = ceil;
                                                                    int i24 = 0;
                                                                    float f13 = 0.0f;
                                                                    float f14 = 0.0f;
                                                                    boolean z20 = false;
                                                                    while (i24 < lineCount) {
                                                                        int i25 = i15;
                                                                        try {
                                                                            f4 = q87Var.e.getLineWidth(i24);
                                                                        } catch (Exception unused3) {
                                                                            f4 = 0.0f;
                                                                        }
                                                                        if (q87Var.J) {
                                                                            c3 = ol.M(32.0f);
                                                                        } else {
                                                                            c3 = q87Var.I ? q87Var.c() : c3;
                                                                            float f15 = q87Var.e.getLineLeft(i24);
                                                                            float f16 = f15;
                                                                            if (f4 <= i3 + 20) {
                                                                                f6 = i3;
                                                                                i9 = lineCount;
                                                                                f7 = 0.0f;
                                                                            } else {
                                                                                f6 = f4;
                                                                                i9 = lineCount;
                                                                                f7 = f16;
                                                                            }
                                                                            int i26 = i23;
                                                                            boolean z21 = z13;
                                                                            if (f7 <= 0.0f || q87Var.e.getParagraphDirection(i24) == -1) {
                                                                                this.e = Math.min(this.e, f7);
                                                                                i10 = 1;
                                                                                q87Var.x = (byte) (q87Var.x | 1);
                                                                                this.d = true;
                                                                            } else {
                                                                                q87Var.x = (byte) (q87Var.x | 2);
                                                                                i10 = 1;
                                                                            }
                                                                            if (!z20 && f7 == 0.0f) {
                                                                                try {
                                                                                    if (q87Var.e.getParagraphDirection(i24) != i10) {
                                                                                    }
                                                                                } catch (Exception unused4) {
                                                                                }
                                                                                z20 = true;
                                                                            }
                                                                            float max2 = Math.max(f14, f6);
                                                                            float f17 = f7 + f6;
                                                                            f13 = Math.max(f13, f17);
                                                                            i22 = Math.max(i22, (int) Math.ceil(f6));
                                                                            i23 = Math.max(i26, (int) Math.ceil(f17));
                                                                            i24++;
                                                                            f14 = max2;
                                                                            lineCount = i9;
                                                                            i15 = i25;
                                                                            z13 = z21;
                                                                        }
                                                                        f4 += c3;
                                                                        float f152 = q87Var.e.getLineLeft(i24);
                                                                        float f162 = f152;
                                                                        if (f4 <= i3 + 20) {
                                                                        }
                                                                        int i262 = i23;
                                                                        boolean z212 = z13;
                                                                        if (f7 <= 0.0f) {
                                                                        }
                                                                        this.e = Math.min(this.e, f7);
                                                                        i10 = 1;
                                                                        q87Var.x = (byte) (q87Var.x | 1);
                                                                        this.d = true;
                                                                        if (!z20) {
                                                                            if (q87Var.e.getParagraphDirection(i24) != i10) {
                                                                            }
                                                                            z20 = true;
                                                                        }
                                                                        float max22 = Math.max(f14, f6);
                                                                        float f172 = f7 + f6;
                                                                        f13 = Math.max(f13, f172);
                                                                        i22 = Math.max(i22, (int) Math.ceil(f6));
                                                                        i23 = Math.max(i262, (int) Math.ceil(f172));
                                                                        i24++;
                                                                        f14 = max22;
                                                                        lineCount = i9;
                                                                        i15 = i25;
                                                                        z13 = z212;
                                                                    }
                                                                    i7 = i15;
                                                                    z10 = z13;
                                                                    if (!z20) {
                                                                        if (i4 == i6) {
                                                                            this.b = i22;
                                                                        }
                                                                        f13 = f14;
                                                                    } else if (i4 == i6) {
                                                                        this.b = ceil;
                                                                    }
                                                                    max = Math.max(this.c, (int) Math.ceil(f13));
                                                                    this.c = max;
                                                                    ceil = i23;
                                                                    f3 = 0.0f;
                                                                } else {
                                                                    i7 = i15;
                                                                    z10 = z13;
                                                                    f3 = 0.0f;
                                                                    if (f10 > 0.0f) {
                                                                        float min = Math.min(this.e, f10);
                                                                        this.e = min;
                                                                        i8 = min == 0.0f ? (int) (f2 + f10) : i21;
                                                                        this.d = size != 1;
                                                                        q87Var.x = (byte) (q87Var.x | 1);
                                                                    } else {
                                                                        q87Var.x = (byte) (q87Var.x | 2);
                                                                        i8 = i21;
                                                                    }
                                                                    max = Math.max(this.c, Math.min(i3, i8));
                                                                    this.c = max;
                                                                }
                                                                if (q87Var.V) {
                                                                    this.c = Math.max(max, i3);
                                                                } else {
                                                                    nqb nqbVar = q87Var.M;
                                                                    if (nqbVar != null) {
                                                                        this.c = (int) Math.max(max, Math.min(nqbVar.c + ol.M(f), q87Var.e == null ? f3 : r5.getWidth()));
                                                                    }
                                                                }
                                                                t87Var2 = t87Var;
                                                                if (t87Var != null && !t87Var2.N0 && !t87Var2.K2) {
                                                                    if (q87Var.J) {
                                                                        c2 = q87Var.I ? q87Var.c() : c2;
                                                                        fva.b(null, q87Var.e, -1, ceil, null, q87Var.y);
                                                                    } else {
                                                                        c2 = ol.M(32.0f);
                                                                    }
                                                                    ceil -= c2;
                                                                    fva.b(null, q87Var.e, -1, ceil, null, q87Var.y);
                                                                }
                                                                staticLayout3 = staticLayout5;
                                                                i15 = i7;
                                                                i4++;
                                                                z12 = z9;
                                                                charSequence3 = charSequence2;
                                                                arrayList = arrayList2;
                                                                z13 = z10;
                                                            }
                                                            i5 = i3 - c;
                                                            ArrayList arrayList22 = arrayList;
                                                            if (size == 1) {
                                                            }
                                                            if (q87Var.I) {
                                                                cm2.c((Spannable) q87Var.e.getText(), 0, q87Var.e.getText().length(), str);
                                                            }
                                                            this.f.add(q87Var);
                                                            lineCount = q87Var.e.getLineCount();
                                                            lineLeft = q87Var.e.getLineLeft(lineCount - 1);
                                                            if (i4 == 0) {
                                                                this.e = lineLeft;
                                                            }
                                                            float f102 = lineLeft;
                                                            float f112 = q87Var.e.getLineWidth(lineCount - 1);
                                                            boolean z192 = z12;
                                                            int ceil42 = (int) Math.ceil(f112);
                                                            if (ceil42 > i3 + 80) {
                                                            }
                                                            i6 = size - 1;
                                                            if (i4 == i6) {
                                                            }
                                                            float f122 = ceil42;
                                                            charSequence2 = charSequence3;
                                                            z9 = z192;
                                                            ceil = (int) Math.ceil(Math.max(0.0f, f102) + f122);
                                                            if (q87Var.J) {
                                                            }
                                                            int i212 = ceil42;
                                                            StaticLayout staticLayout52 = staticLayout;
                                                            if (lineCount > 1) {
                                                            }
                                                            if (q87Var.V) {
                                                            }
                                                            t87Var2 = t87Var;
                                                            if (t87Var != null) {
                                                                if (q87Var.J) {
                                                                }
                                                                ceil -= c2;
                                                                fva.b(null, q87Var.e, -1, ceil, null, q87Var.y);
                                                            }
                                                            staticLayout3 = staticLayout52;
                                                            i15 = i7;
                                                            i4++;
                                                            z12 = z9;
                                                            charSequence3 = charSequence2;
                                                            arrayList = arrayList22;
                                                            z13 = z10;
                                                        }
                                                    } else {
                                                        z5 = z17;
                                                    }
                                                    z6 = false;
                                                    this.l = z6;
                                                    float f92 = 8.0f;
                                                    if (!q87Var.J) {
                                                    }
                                                    z7 = q87Var.I;
                                                    if (z7) {
                                                    }
                                                    if (!q87Var.J) {
                                                    }
                                                    i5 = i3 - c;
                                                    ArrayList arrayList222 = arrayList;
                                                    if (size == 1) {
                                                    }
                                                    if (q87Var.I) {
                                                    }
                                                    this.f.add(q87Var);
                                                    lineCount = q87Var.e.getLineCount();
                                                    lineLeft = q87Var.e.getLineLeft(lineCount - 1);
                                                    if (i4 == 0) {
                                                    }
                                                    float f1022 = lineLeft;
                                                    float f1122 = q87Var.e.getLineWidth(lineCount - 1);
                                                    boolean z1922 = z12;
                                                    int ceil422 = (int) Math.ceil(f1122);
                                                    if (ceil422 > i3 + 80) {
                                                    }
                                                    i6 = size - 1;
                                                    if (i4 == i6) {
                                                    }
                                                    float f1222 = ceil422;
                                                    charSequence2 = charSequence3;
                                                    z9 = z1922;
                                                    ceil = (int) Math.ceil(Math.max(0.0f, f1022) + f1222);
                                                    if (q87Var.J) {
                                                    }
                                                    int i2122 = ceil422;
                                                    StaticLayout staticLayout522 = staticLayout;
                                                    if (lineCount > 1) {
                                                    }
                                                    if (q87Var.V) {
                                                    }
                                                    t87Var2 = t87Var;
                                                    if (t87Var != null) {
                                                    }
                                                    staticLayout3 = staticLayout522;
                                                    i15 = i7;
                                                    i4++;
                                                    z12 = z9;
                                                    charSequence3 = charSequence2;
                                                    arrayList = arrayList222;
                                                    z13 = z10;
                                                }
                                                return;
                                            }
                                            int i27 = 0;
                                            for (int i28 = 0; i28 < ceil3; i28++) {
                                                int min2 = Math.min(10, lineCount2 - i27);
                                                int lineStart2 = f5.getLineStart(i27);
                                                int i29 = min2 + i27;
                                                int lineEnd2 = f5.getLineEnd(i29 - 1);
                                                if (lineEnd2 >= lineStart2) {
                                                    arrayList.add(new s87(lineStart2, lineEnd2));
                                                    i27 = i29;
                                                }
                                            }
                                        }
                                        z4 = false;
                                        int size2 = arrayList.size();
                                        this.h = z4;
                                        this.k = z4;
                                        this.l = z4;
                                        int i152 = i2;
                                        i4 = 0;
                                        StaticLayout staticLayout32 = f5;
                                        while (i4 < arrayList.size()) {
                                        }
                                        return;
                                    }
                                    M2 = ol.M(f);
                                }
                                i3 = M2 + i2;
                                int lineCount22 = f5.getLineCount();
                                if (Build.VERSION.SDK_INT < 24) {
                                }
                                if (!z3) {
                                }
                                arrayList = new ArrayList();
                                if (!(charSequence3 instanceof Spanned)) {
                                }
                                if (z3) {
                                }
                                z4 = false;
                                arrayList.add(new s87(0, f5.getText().length()));
                                int size22 = arrayList.size();
                                this.h = z4;
                                this.k = z4;
                                this.l = z4;
                                int i1522 = i2;
                                i4 = 0;
                                StaticLayout staticLayout322 = f5;
                                while (i4 < arrayList.size()) {
                                }
                                return;
                            } catch (Exception e2) {
                                ve4.g(e2, true);
                                return;
                            }
                        }
                    }
                    f = 15.0f;
                    if (this.l) {
                    }
                    i3 = M2 + i2;
                    int lineCount222 = f5.getLineCount();
                    if (Build.VERSION.SDK_INT < 24) {
                    }
                    if (!z3) {
                    }
                    arrayList = new ArrayList();
                    if (!(charSequence3 instanceof Spanned)) {
                    }
                    if (z3) {
                    }
                    z4 = false;
                    arrayList.add(new s87(0, f5.getText().length()));
                    int size222 = arrayList.size();
                    this.h = z4;
                    this.k = z4;
                    this.l = z4;
                    int i15222 = i2;
                    i4 = 0;
                    StaticLayout staticLayout3222 = f5;
                    while (i4 < arrayList.size()) {
                    }
                    return;
                }
                M = ol.M(15.0f);
            }
            f5 = t87.f5(charSequence3, textPaint, i2, 1.0f, 0.0f, false, Layout.Alignment.ALIGN_NORMAL, t87Var2 == null && t87Var2.S4());
            if (t87Var2 != null) {
                if (t87Var2.D == 0) {
                }
                if (t87Var2.Y4()) {
                }
                if (f5.getLineCount() > i12) {
                }
            }
            f = 15.0f;
            if (this.l) {
            }
            i3 = M2 + i2;
            int lineCount2222 = f5.getLineCount();
            if (Build.VERSION.SDK_INT < 24) {
            }
            if (!z3) {
            }
            arrayList = new ArrayList();
            if (!(charSequence3 instanceof Spanned)) {
            }
            if (z3) {
            }
            z4 = false;
            arrayList.add(new s87(0, f5.getText().length()));
            int size2222 = arrayList.size();
            this.h = z4;
            this.k = z4;
            this.l = z4;
            int i152222 = i2;
            i4 = 0;
            StaticLayout staticLayout32222 = f5;
            while (i4 < arrayList.size()) {
            }
            return;
        } catch (Exception e3) {
            ve4.g(e3, true);
            return;
        }
        i2 = i - M;
    }

    public final void a(r87 r87Var) {
        if (r87Var == null) {
            return;
        }
        ArrayList arrayList = r87Var.f;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i >= Math.min(arrayList2.size(), arrayList.size())) {
                return;
            }
            ((q87) arrayList2.get(i)).H = ((q87) arrayList.get(i)).H;
            i++;
        }
    }

    public final int b() {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                return i2;
            }
            int i3 = ((q87) arrayList.get(i)).f;
            q87 q87Var = (q87) arrayList.get(i);
            i2 += ((q87Var.K && q87Var.h()) ? q87Var.G : q87Var.w) + i3 + ((q87) arrayList.get(i)).h;
            i++;
        }
    }

    public final int c(sd2 sd2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                return i2;
            }
            i2 += ((q87) arrayList.get(i)).l(sd2Var) + ((q87) arrayList.get(i)).f + ((q87) arrayList.get(i)).h;
            i++;
        }
    }
}
