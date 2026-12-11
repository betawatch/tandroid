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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class aa7 {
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
    
        lf4.g(r0, true);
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
    
        lf4.g(r0, true);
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
    public aa7(ca7 ca7Var, CharSequence charSequence, TextPaint textPaint, int i) {
        boolean z;
        boolean z2;
        int i2;
        int M;
        StaticLayout h5;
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
        float f5;
        int i9;
        float f6;
        int i10;
        int c3;
        StaticLayout staticLayout2;
        float lineLeft;
        int i11;
        int i12;
        TLRPC.Message message;
        ca7 ca7Var2 = ca7Var;
        CharSequence charSequence3 = charSequence;
        this.a = charSequence3;
        this.c = 0;
        boolean z11 = (ca7Var2 == null || (message = ca7Var2.k) == null || !message.noforwards) ? false : true;
        if (ca7Var2 != null && !z11) {
            z11 = li7.s1(ca7Var2.K1).E2(ca7.B0(ca7Var2.k));
        }
        boolean z12 = z11;
        boolean z13 = ca7Var2 != null && ca7Var2.Q2() && !ca7Var2.P3() && textPaint == jwb.o2;
        boolean z14 = charSequence3 instanceof Spanned;
        this.g = z14 && ((im2[]) ((Spanned) charSequence3).getSpans(0, charSequence3.length(), im2.class)).length > 0;
        this.j = z14 && ((o99[]) ((Spanned) charSequence3).getSpans(0, charSequence3.length(), o99.class)).length > 0;
        this.l = false;
        this.i = false;
        if (z14) {
            Spanned spanned = (Spanned) charSequence3;
            p99[] p99VarArr = (p99[]) spanned.getSpans(0, spanned.length(), p99.class);
            for (p99 p99Var : p99VarArr) {
                p99Var.b = false;
            }
            z2 = p99VarArr.length == 1 && spanned.getSpanStart(p99VarArr[0]) == 0 && spanned.getSpanEnd(p99VarArr[0]) == spanned.length();
            this.l = z2;
            im2[] im2VarArr = (im2[]) spanned.getSpans(0, spanned.length(), im2.class);
            z = im2VarArr.length == 1 && spanned.getSpanStart(im2VarArr[0]) == 0 && spanned.getSpanEnd(im2VarArr[0]) == spanned.length();
            this.i = z;
        } else {
            z = false;
            z2 = false;
        }
        try {
            if (z2) {
                M = am.M(32.0f);
            } else {
                if (!z) {
                    i2 = i;
                    h5 = ca7.h5(charSequence3, textPaint, i2, 1.0f, 0.0f, false, Layout.Alignment.ALIGN_NORMAL, ca7Var2 == null && ca7Var2.T4());
                    if (ca7Var2 != null && ca7Var2.j2) {
                        i12 = ca7Var2.D == 0 ? ca7Var2.A2() ? 7 : 12 : 22;
                        i12 = ca7Var2.Z4() ? i12 - 8 : i12;
                        if (h5.getLineCount() > i12) {
                            String M0 = jh6.M0(2131746029, null);
                            f = 15.0f;
                            int ceil2 = (int) Math.ceil(textPaint.measureText("… ".concat(M0)) + am.M(1.0f));
                            float f7 = 0.0f;
                            for (int i13 = 0; i13 < i12; i13++) {
                                f7 = Math.max(f7, h5.getLineRight(i13));
                            }
                            int i14 = i12 - 1;
                            int lineStart = h5.getLineStart(i14);
                            int lineEnd = h5.getLineEnd(i14) - 1;
                            while (lineEnd >= lineStart && h5.getPrimaryHorizontal(lineEnd) >= f7 - ceil2) {
                                lineEnd--;
                            }
                            while (lineEnd >= lineStart && !Character.isWhitespace(charSequence3.charAt(lineEnd))) {
                                lineEnd--;
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(charSequence3.subSequence(0, lineEnd)).append((CharSequence) "… ").append((CharSequence) M0);
                            append.setSpan(new w87((byte) 2), append.length() - M0.length(), append.length(), 33);
                            try {
                                charSequence3 = append;
                                h5 = ca7.i5(append, textPaint, i2, 0.0f, false);
                                if (this.l) {
                                    M2 = am.M(32.0f);
                                } else {
                                    if (!this.i) {
                                        i3 = i2;
                                        int lineCount2 = h5.getLineCount();
                                        z3 = Build.VERSION.SDK_INT < 24;
                                        int ceil3 = !z3 ? 1 : (int) Math.ceil(lineCount2 / 10.0f);
                                        arrayList = new ArrayList();
                                        if (!(charSequence3 instanceof Spanned) && (this.j || this.g)) {
                                            ca7.R((Spanned) charSequence3, arrayList);
                                        } else {
                                            if (!z3 || ceil3 == 1) {
                                                z4 = false;
                                                arrayList.add(new ba7(0, h5.getText().length()));
                                                int size = arrayList.size();
                                                this.h = z4;
                                                this.k = z4;
                                                this.l = z4;
                                                int i15 = i2;
                                                i4 = 0;
                                                StaticLayout staticLayout3 = h5;
                                                while (i4 < arrayList.size()) {
                                                    z97 z97Var = new z97();
                                                    ba7 ba7Var = (ba7) arrayList.get(i4);
                                                    boolean z15 = ba7Var.d;
                                                    String str = ba7Var.f;
                                                    int i16 = ba7Var.a;
                                                    StaticLayout staticLayout4 = staticLayout3;
                                                    int i17 = ba7Var.b;
                                                    z97Var.I = z15;
                                                    z97Var.J = ba7Var.c;
                                                    boolean z16 = ba7Var.e;
                                                    z97Var.K = z16;
                                                    if (z16) {
                                                        z97Var.F = ca7Var2;
                                                    }
                                                    z97Var.c = i4;
                                                    z97Var.a = i4 == 0;
                                                    boolean z17 = i4 == arrayList.size() + (-1);
                                                    z97Var.b = z17;
                                                    if (z17) {
                                                        this.k = z97Var.J;
                                                        this.h = z97Var.I;
                                                    }
                                                    boolean z18 = z97Var.a;
                                                    if (z18 && z17) {
                                                        z5 = z17;
                                                        if (z97Var.J) {
                                                            z6 = true;
                                                            this.l = z6;
                                                            float f8 = 8.0f;
                                                            if (!z97Var.J) {
                                                                if (!z18) {
                                                                    f8 = 6.0f;
                                                                } else if (z5) {
                                                                    int M3 = am.M(6.0f);
                                                                    z97Var.h = M3;
                                                                    z97Var.f = M3;
                                                                }
                                                                z97Var.f = am.M(f8);
                                                                z97Var.h = am.M(7.0f);
                                                            } else if (z97Var.I) {
                                                                if (z13) {
                                                                    z97Var.p(str, z12);
                                                                    z97Var.f = z97Var.i() + (z97Var.a ? 0 : am.M(8.0f));
                                                                    z97Var.h = am.M(12.0f) + (z97Var.b ? 0 : am.M(8.0f));
                                                                } else {
                                                                    z97Var.o(i17 - i16, str, z12);
                                                                    z97Var.f = am.M(4.0f) + z97Var.N + (z97Var.a ? 0 : am.M(5.0f));
                                                                    z97Var.h = am.M(4.0f) + (z97Var.b ? 0 : am.M(7.0f)) + (z97Var.O ? am.M(38.0f) : 0);
                                                                }
                                                            }
                                                            z7 = z97Var.I;
                                                            if (z7) {
                                                                z8 = z7;
                                                                textPaint2 = textPaint;
                                                            } else {
                                                                int i18 = i17 - i16;
                                                                z8 = z7;
                                                                textPaint2 = i18 > 220 ? jwb.r2 : i18 > 80 ? jwb.q2 : jwb.p2;
                                                            }
                                                            if (!z97Var.J) {
                                                                c = am.M(32.0f);
                                                            } else if (z8) {
                                                                c = z97Var.c();
                                                            } else {
                                                                i5 = i3;
                                                                ArrayList arrayList2 = arrayList;
                                                                if (size == 1) {
                                                                    if (z97Var.I && !z97Var.J && (staticLayout4.getText() instanceof Spannable)) {
                                                                        SpannableString b = !TextUtils.isEmpty(str) ? lm2.b(charSequence3.subSequence(i16, i17).toString(), str) : new SpannableString(charSequence3.subSequence(i16, i17));
                                                                        z97Var.s = i5;
                                                                        i11 = 0;
                                                                        staticLayout = ca7.i5(b, textPaint2, i5, 0.0f, false);
                                                                        i15 = i5;
                                                                    } else {
                                                                        i11 = 0;
                                                                        z97Var.s = i15;
                                                                        staticLayout = staticLayout4;
                                                                    }
                                                                    z97Var.e = staticLayout;
                                                                    z97Var.n = i11;
                                                                    z97Var.r = staticLayout.getText().length();
                                                                    z97Var.w = staticLayout.getHeight();
                                                                    z97Var.G = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, z97Var.w);
                                                                } else {
                                                                    if (i17 < i16) {
                                                                        charSequence2 = charSequence3;
                                                                        z9 = z12;
                                                                        z10 = z13;
                                                                    } else {
                                                                        z97Var.n = i16;
                                                                        z97Var.r = i17;
                                                                        try {
                                                                            SpannableString valueOf = (!z97Var.I || z97Var.J) ? SpannableString.valueOf(charSequence3.subSequence(i16, i17)) : lm2.b(charSequence3.subSequence(i16, i17).toString(), str);
                                                                            z97Var.s = i5;
                                                                            StaticLayout i52 = ca7.i5(valueOf, textPaint2, i5, 0.0f, false);
                                                                            z97Var.e = i52;
                                                                            z97Var.w = i52.getHeight();
                                                                            z97Var.G = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, z97Var.w);
                                                                            staticLayout = staticLayout4;
                                                                        } catch (Exception e) {
                                                                            charSequence2 = charSequence3;
                                                                            z9 = z12;
                                                                            z10 = z13;
                                                                            lf4.g(e, true);
                                                                        }
                                                                    }
                                                                    staticLayout3 = staticLayout4;
                                                                    i4++;
                                                                    z12 = z9;
                                                                    charSequence3 = charSequence2;
                                                                    arrayList = arrayList2;
                                                                    z13 = z10;
                                                                }
                                                                if (z97Var.I && (z97Var.e.getText() instanceof Spannable) && TextUtils.isEmpty(str)) {
                                                                    lm2.c((Spannable) z97Var.e.getText(), 0, z97Var.e.getText().length(), str);
                                                                }
                                                                this.f.add(z97Var);
                                                                lineCount = z97Var.e.getLineCount();
                                                                lineLeft = z97Var.e.getLineLeft(lineCount - 1);
                                                                if (i4 == 0 && lineLeft >= 0.0f) {
                                                                    this.e = lineLeft;
                                                                }
                                                                float f9 = lineLeft;
                                                                float f10 = z97Var.e.getLineWidth(lineCount - 1);
                                                                boolean z19 = z12;
                                                                int ceil4 = (int) Math.ceil(f10);
                                                                ceil4 = ceil4 > i3 + 80 ? i3 : ceil4;
                                                                i6 = size - 1;
                                                                if (i4 == i6) {
                                                                    this.b = ceil4;
                                                                }
                                                                float f11 = ceil4;
                                                                charSequence2 = charSequence3;
                                                                z9 = z19;
                                                                ceil = (int) Math.ceil(Math.max(0.0f, f9) + f11);
                                                                if (z97Var.J) {
                                                                    z97Var.E = 0.0f;
                                                                    f2 = f11;
                                                                    int i19 = 0;
                                                                    while (i19 < lineCount) {
                                                                        int i20 = ceil4;
                                                                        try {
                                                                            staticLayout2 = staticLayout;
                                                                            try {
                                                                                z97Var.E = Math.max(z97Var.E, z97Var.e.getLineRight(i19));
                                                                            } catch (Exception unused) {
                                                                                z97Var.E = this.c;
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
                                                                    f2 = f11;
                                                                }
                                                                int i21 = ceil4;
                                                                StaticLayout staticLayout5 = staticLayout;
                                                                if (lineCount > 1) {
                                                                    int i22 = i21;
                                                                    int i23 = ceil;
                                                                    int i24 = 0;
                                                                    float f12 = 0.0f;
                                                                    float f13 = 0.0f;
                                                                    boolean z20 = false;
                                                                    while (i24 < lineCount) {
                                                                        int i25 = i15;
                                                                        try {
                                                                            f4 = z97Var.e.getLineWidth(i24);
                                                                        } catch (Exception unused3) {
                                                                            f4 = 0.0f;
                                                                        }
                                                                        if (z97Var.J) {
                                                                            c3 = am.M(32.0f);
                                                                        } else {
                                                                            c3 = z97Var.I ? z97Var.c() : c3;
                                                                            float f14 = z97Var.e.getLineLeft(i24);
                                                                            float f15 = f14;
                                                                            if (f4 <= i3 + 20) {
                                                                                f5 = i3;
                                                                                i9 = lineCount;
                                                                                f6 = 0.0f;
                                                                            } else {
                                                                                f5 = f4;
                                                                                i9 = lineCount;
                                                                                f6 = f15;
                                                                            }
                                                                            int i26 = i23;
                                                                            boolean z21 = z13;
                                                                            if (f6 <= 0.0f || z97Var.e.getParagraphDirection(i24) == -1) {
                                                                                this.e = Math.min(this.e, f6);
                                                                                i10 = 1;
                                                                                z97Var.x = (byte) (z97Var.x | 1);
                                                                                this.d = true;
                                                                            } else {
                                                                                z97Var.x = (byte) (z97Var.x | 2);
                                                                                i10 = 1;
                                                                            }
                                                                            if (!z20 && f6 == 0.0f) {
                                                                                try {
                                                                                    if (z97Var.e.getParagraphDirection(i24) != i10) {
                                                                                    }
                                                                                } catch (Exception unused4) {
                                                                                }
                                                                                z20 = true;
                                                                            }
                                                                            float max2 = Math.max(f13, f5);
                                                                            float f16 = f6 + f5;
                                                                            f12 = Math.max(f12, f16);
                                                                            i22 = Math.max(i22, (int) Math.ceil(f5));
                                                                            i23 = Math.max(i26, (int) Math.ceil(f16));
                                                                            i24++;
                                                                            f13 = max2;
                                                                            lineCount = i9;
                                                                            i15 = i25;
                                                                            z13 = z21;
                                                                        }
                                                                        f4 += c3;
                                                                        float f142 = z97Var.e.getLineLeft(i24);
                                                                        float f152 = f142;
                                                                        if (f4 <= i3 + 20) {
                                                                        }
                                                                        int i262 = i23;
                                                                        boolean z212 = z13;
                                                                        if (f6 <= 0.0f) {
                                                                        }
                                                                        this.e = Math.min(this.e, f6);
                                                                        i10 = 1;
                                                                        z97Var.x = (byte) (z97Var.x | 1);
                                                                        this.d = true;
                                                                        if (!z20) {
                                                                            if (z97Var.e.getParagraphDirection(i24) != i10) {
                                                                            }
                                                                            z20 = true;
                                                                        }
                                                                        float max22 = Math.max(f13, f5);
                                                                        float f162 = f6 + f5;
                                                                        f12 = Math.max(f12, f162);
                                                                        i22 = Math.max(i22, (int) Math.ceil(f5));
                                                                        i23 = Math.max(i262, (int) Math.ceil(f162));
                                                                        i24++;
                                                                        f13 = max22;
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
                                                                        f12 = f13;
                                                                    } else if (i4 == i6) {
                                                                        this.b = ceil;
                                                                    }
                                                                    max = Math.max(this.c, (int) Math.ceil(f12));
                                                                    this.c = max;
                                                                    ceil = i23;
                                                                    f3 = 0.0f;
                                                                } else {
                                                                    i7 = i15;
                                                                    z10 = z13;
                                                                    f3 = 0.0f;
                                                                    if (f9 > 0.0f) {
                                                                        float min = Math.min(this.e, f9);
                                                                        this.e = min;
                                                                        i8 = min == 0.0f ? (int) (f2 + f9) : i21;
                                                                        this.d = size != 1;
                                                                        z97Var.x = (byte) (z97Var.x | 1);
                                                                    } else {
                                                                        z97Var.x = (byte) (z97Var.x | 2);
                                                                        i8 = i21;
                                                                    }
                                                                    max = Math.max(this.c, Math.min(i3, i8));
                                                                    this.c = max;
                                                                }
                                                                if (z97Var.V) {
                                                                    this.c = Math.max(max, i3);
                                                                } else {
                                                                    ysb ysbVar = z97Var.M;
                                                                    if (ysbVar != null) {
                                                                        this.c = (int) Math.max(max, Math.min(ysbVar.c + am.M(f), z97Var.e == null ? f3 : r5.getWidth()));
                                                                    }
                                                                }
                                                                ca7Var2 = ca7Var;
                                                                if (ca7Var != null && !ca7Var2.N0 && !ca7Var2.K2) {
                                                                    if (z97Var.J) {
                                                                        c2 = z97Var.I ? z97Var.c() : c2;
                                                                        qxa.b(null, z97Var.e, -1, ceil, null, z97Var.y);
                                                                    } else {
                                                                        c2 = am.M(32.0f);
                                                                    }
                                                                    ceil -= c2;
                                                                    qxa.b(null, z97Var.e, -1, ceil, null, z97Var.y);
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
                                                            if (z97Var.I) {
                                                                lm2.c((Spannable) z97Var.e.getText(), 0, z97Var.e.getText().length(), str);
                                                            }
                                                            this.f.add(z97Var);
                                                            lineCount = z97Var.e.getLineCount();
                                                            lineLeft = z97Var.e.getLineLeft(lineCount - 1);
                                                            if (i4 == 0) {
                                                                this.e = lineLeft;
                                                            }
                                                            float f92 = lineLeft;
                                                            float f102 = z97Var.e.getLineWidth(lineCount - 1);
                                                            boolean z192 = z12;
                                                            int ceil42 = (int) Math.ceil(f102);
                                                            if (ceil42 > i3 + 80) {
                                                            }
                                                            i6 = size - 1;
                                                            if (i4 == i6) {
                                                            }
                                                            float f112 = ceil42;
                                                            charSequence2 = charSequence3;
                                                            z9 = z192;
                                                            ceil = (int) Math.ceil(Math.max(0.0f, f92) + f112);
                                                            if (z97Var.J) {
                                                            }
                                                            int i212 = ceil42;
                                                            StaticLayout staticLayout52 = staticLayout;
                                                            if (lineCount > 1) {
                                                            }
                                                            if (z97Var.V) {
                                                            }
                                                            ca7Var2 = ca7Var;
                                                            if (ca7Var != null) {
                                                                if (z97Var.J) {
                                                                }
                                                                ceil -= c2;
                                                                qxa.b(null, z97Var.e, -1, ceil, null, z97Var.y);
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
                                                    float f82 = 8.0f;
                                                    if (!z97Var.J) {
                                                    }
                                                    z7 = z97Var.I;
                                                    if (z7) {
                                                    }
                                                    if (!z97Var.J) {
                                                    }
                                                    i5 = i3 - c;
                                                    ArrayList arrayList222 = arrayList;
                                                    if (size == 1) {
                                                    }
                                                    if (z97Var.I) {
                                                    }
                                                    this.f.add(z97Var);
                                                    lineCount = z97Var.e.getLineCount();
                                                    lineLeft = z97Var.e.getLineLeft(lineCount - 1);
                                                    if (i4 == 0) {
                                                    }
                                                    float f922 = lineLeft;
                                                    float f1022 = z97Var.e.getLineWidth(lineCount - 1);
                                                    boolean z1922 = z12;
                                                    int ceil422 = (int) Math.ceil(f1022);
                                                    if (ceil422 > i3 + 80) {
                                                    }
                                                    i6 = size - 1;
                                                    if (i4 == i6) {
                                                    }
                                                    float f1122 = ceil422;
                                                    charSequence2 = charSequence3;
                                                    z9 = z1922;
                                                    ceil = (int) Math.ceil(Math.max(0.0f, f922) + f1122);
                                                    if (z97Var.J) {
                                                    }
                                                    int i2122 = ceil422;
                                                    StaticLayout staticLayout522 = staticLayout;
                                                    if (lineCount > 1) {
                                                    }
                                                    if (z97Var.V) {
                                                    }
                                                    ca7Var2 = ca7Var;
                                                    if (ca7Var != null) {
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
                                                int lineStart2 = h5.getLineStart(i27);
                                                int i29 = min2 + i27;
                                                int lineEnd2 = h5.getLineEnd(i29 - 1);
                                                if (lineEnd2 >= lineStart2) {
                                                    arrayList.add(new ba7(lineStart2, lineEnd2));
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
                                        StaticLayout staticLayout32 = h5;
                                        while (i4 < arrayList.size()) {
                                        }
                                        return;
                                    }
                                    M2 = am.M(f);
                                }
                                i3 = M2 + i2;
                                int lineCount22 = h5.getLineCount();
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
                                arrayList.add(new ba7(0, h5.getText().length()));
                                int size22 = arrayList.size();
                                this.h = z4;
                                this.k = z4;
                                this.l = z4;
                                int i1522 = i2;
                                i4 = 0;
                                StaticLayout staticLayout322 = h5;
                                while (i4 < arrayList.size()) {
                                }
                                return;
                            } catch (Exception e2) {
                                lf4.g(e2, true);
                                return;
                            }
                        }
                    }
                    f = 15.0f;
                    if (this.l) {
                    }
                    i3 = M2 + i2;
                    int lineCount222 = h5.getLineCount();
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
                    arrayList.add(new ba7(0, h5.getText().length()));
                    int size222 = arrayList.size();
                    this.h = z4;
                    this.k = z4;
                    this.l = z4;
                    int i15222 = i2;
                    i4 = 0;
                    StaticLayout staticLayout3222 = h5;
                    while (i4 < arrayList.size()) {
                    }
                    return;
                }
                M = am.M(15.0f);
            }
            h5 = ca7.h5(charSequence3, textPaint, i2, 1.0f, 0.0f, false, Layout.Alignment.ALIGN_NORMAL, ca7Var2 == null && ca7Var2.T4());
            if (ca7Var2 != null) {
                if (ca7Var2.D == 0) {
                }
                if (ca7Var2.Z4()) {
                }
                if (h5.getLineCount() > i12) {
                }
            }
            f = 15.0f;
            if (this.l) {
            }
            i3 = M2 + i2;
            int lineCount2222 = h5.getLineCount();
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
            arrayList.add(new ba7(0, h5.getText().length()));
            int size2222 = arrayList.size();
            this.h = z4;
            this.k = z4;
            this.l = z4;
            int i152222 = i2;
            i4 = 0;
            StaticLayout staticLayout32222 = h5;
            while (i4 < arrayList.size()) {
            }
            return;
        } catch (Exception e3) {
            lf4.g(e3, true);
            return;
        }
        i2 = i - M;
    }

    public final void a(aa7 aa7Var) {
        if (aa7Var == null) {
            return;
        }
        ArrayList arrayList = aa7Var.f;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i >= Math.min(arrayList2.size(), arrayList.size())) {
                return;
            }
            ((z97) arrayList2.get(i)).H = ((z97) arrayList.get(i)).H;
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
            int i3 = ((z97) arrayList.get(i)).f;
            z97 z97Var = (z97) arrayList.get(i);
            i2 += ((z97Var.K && z97Var.h()) ? z97Var.G : z97Var.w) + i3 + ((z97) arrayList.get(i)).h;
            i++;
        }
    }

    public final int c(ae2 ae2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                return i2;
            }
            i2 += ((z97) arrayList.get(i)).l(ae2Var) + ((z97) arrayList.get(i)).f + ((z97) arrayList.get(i)).h;
            i++;
        }
    }
}
