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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class c97 {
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
    
        ef4.g(r0, true);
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
    
        ef4.g(r0, true);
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
    public c97(e97 e97Var, CharSequence charSequence, TextPaint textPaint, int i) {
        boolean z;
        boolean z2;
        int i2;
        int M;
        StaticLayout g5;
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
        e97 e97Var2 = e97Var;
        CharSequence charSequence3 = charSequence;
        this.a = charSequence3;
        this.c = 0;
        boolean z11 = (e97Var2 == null || (message = e97Var2.k) == null || !message.noforwards) ? false : true;
        if (e97Var2 != null && !z11) {
            z11 = kh7.s1(e97Var2.K1).E2(e97.B0(e97Var2.k));
        }
        boolean z12 = z11;
        boolean z13 = e97Var2 != null && e97Var2.Q2() && !e97Var2.P3() && textPaint == lvb.o2;
        boolean z14 = charSequence3 instanceof Spanned;
        this.g = z14 && ((zl2[]) ((Spanned) charSequence3).getSpans(0, charSequence3.length(), zl2.class)).length > 0;
        this.j = z14 && ((j89[]) ((Spanned) charSequence3).getSpans(0, charSequence3.length(), j89.class)).length > 0;
        this.l = false;
        this.i = false;
        if (z14) {
            Spanned spanned = (Spanned) charSequence3;
            k89[] k89VarArr = (k89[]) spanned.getSpans(0, spanned.length(), k89.class);
            for (k89 k89Var : k89VarArr) {
                k89Var.b = false;
            }
            z2 = k89VarArr.length == 1 && spanned.getSpanStart(k89VarArr[0]) == 0 && spanned.getSpanEnd(k89VarArr[0]) == spanned.length();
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
                M = pl.M(32.0f);
            } else {
                if (!z) {
                    i2 = i;
                    g5 = e97.g5(charSequence3, textPaint, i2, 1.0f, 0.0f, false, Layout.Alignment.ALIGN_NORMAL, e97Var2 == null && e97Var2.T4());
                    if (e97Var2 != null && e97Var2.j2) {
                        i12 = e97Var2.D == 0 ? e97Var2.A2() ? 7 : 12 : 22;
                        i12 = e97Var2.Z4() ? i12 - 8 : i12;
                        if (g5.getLineCount() > i12) {
                            String M0 = ag6.M0(2131746045, null);
                            f = 15.0f;
                            int ceil2 = (int) Math.ceil(textPaint.measureText("… ".concat(M0)) + pl.M(1.0f));
                            float f7 = 0.0f;
                            for (int i13 = 0; i13 < i12; i13++) {
                                f7 = Math.max(f7, g5.getLineRight(i13));
                            }
                            int i14 = i12 - 1;
                            int lineStart = g5.getLineStart(i14);
                            int lineEnd = g5.getLineEnd(i14) - 1;
                            while (lineEnd >= lineStart && g5.getPrimaryHorizontal(lineEnd) >= f7 - ceil2) {
                                lineEnd--;
                            }
                            while (lineEnd >= lineStart && !Character.isWhitespace(charSequence3.charAt(lineEnd))) {
                                lineEnd--;
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(charSequence3.subSequence(0, lineEnd)).append((CharSequence) "… ").append((CharSequence) M0);
                            append.setSpan(new y77((byte) 2), append.length() - M0.length(), append.length(), 33);
                            try {
                                charSequence3 = append;
                                g5 = e97.h5(append, textPaint, i2, 0.0f, false);
                                if (this.l) {
                                    M2 = pl.M(32.0f);
                                } else {
                                    if (!this.i) {
                                        i3 = i2;
                                        int lineCount2 = g5.getLineCount();
                                        z3 = Build.VERSION.SDK_INT < 24;
                                        int ceil3 = !z3 ? 1 : (int) Math.ceil(lineCount2 / 10.0f);
                                        arrayList = new ArrayList();
                                        if (!(charSequence3 instanceof Spanned) && (this.j || this.g)) {
                                            e97.R((Spanned) charSequence3, arrayList);
                                        } else {
                                            if (!z3 || ceil3 == 1) {
                                                z4 = false;
                                                arrayList.add(new d97(0, g5.getText().length()));
                                                int size = arrayList.size();
                                                this.h = z4;
                                                this.k = z4;
                                                this.l = z4;
                                                int i15 = i2;
                                                i4 = 0;
                                                StaticLayout staticLayout3 = g5;
                                                while (i4 < arrayList.size()) {
                                                    b97 b97Var = new b97();
                                                    d97 d97Var = (d97) arrayList.get(i4);
                                                    boolean z15 = d97Var.d;
                                                    String str = d97Var.f;
                                                    int i16 = d97Var.a;
                                                    StaticLayout staticLayout4 = staticLayout3;
                                                    int i17 = d97Var.b;
                                                    b97Var.I = z15;
                                                    b97Var.J = d97Var.c;
                                                    boolean z16 = d97Var.e;
                                                    b97Var.K = z16;
                                                    if (z16) {
                                                        b97Var.F = e97Var2;
                                                    }
                                                    b97Var.c = i4;
                                                    b97Var.a = i4 == 0;
                                                    boolean z17 = i4 == arrayList.size() + (-1);
                                                    b97Var.b = z17;
                                                    if (z17) {
                                                        this.k = b97Var.J;
                                                        this.h = b97Var.I;
                                                    }
                                                    boolean z18 = b97Var.a;
                                                    if (z18 && z17) {
                                                        z5 = z17;
                                                        if (b97Var.J) {
                                                            z6 = true;
                                                            this.l = z6;
                                                            float f8 = 8.0f;
                                                            if (!b97Var.J) {
                                                                if (!z18) {
                                                                    f8 = 6.0f;
                                                                } else if (z5) {
                                                                    int M3 = pl.M(6.0f);
                                                                    b97Var.h = M3;
                                                                    b97Var.f = M3;
                                                                }
                                                                b97Var.f = pl.M(f8);
                                                                b97Var.h = pl.M(7.0f);
                                                            } else if (b97Var.I) {
                                                                if (z13) {
                                                                    b97Var.p(str, z12);
                                                                    b97Var.f = b97Var.i() + (b97Var.a ? 0 : pl.M(8.0f));
                                                                    b97Var.h = pl.M(12.0f) + (b97Var.b ? 0 : pl.M(8.0f));
                                                                } else {
                                                                    b97Var.o(i17 - i16, str, z12);
                                                                    b97Var.f = pl.M(4.0f) + b97Var.N + (b97Var.a ? 0 : pl.M(5.0f));
                                                                    b97Var.h = pl.M(4.0f) + (b97Var.b ? 0 : pl.M(7.0f)) + (b97Var.O ? pl.M(38.0f) : 0);
                                                                }
                                                            }
                                                            z7 = b97Var.I;
                                                            if (z7) {
                                                                z8 = z7;
                                                                textPaint2 = textPaint;
                                                            } else {
                                                                int i18 = i17 - i16;
                                                                z8 = z7;
                                                                textPaint2 = i18 > 220 ? lvb.r2 : i18 > 80 ? lvb.q2 : lvb.p2;
                                                            }
                                                            if (!b97Var.J) {
                                                                c = pl.M(32.0f);
                                                            } else if (z8) {
                                                                c = b97Var.c();
                                                            } else {
                                                                i5 = i3;
                                                                ArrayList arrayList2 = arrayList;
                                                                if (size == 1) {
                                                                    if (b97Var.I && !b97Var.J && (staticLayout4.getText() instanceof Spannable)) {
                                                                        SpannableString b = !TextUtils.isEmpty(str) ? cm2.b(charSequence3.subSequence(i16, i17).toString(), str) : new SpannableString(charSequence3.subSequence(i16, i17));
                                                                        b97Var.s = i5;
                                                                        i11 = 0;
                                                                        staticLayout = e97.h5(b, textPaint2, i5, 0.0f, false);
                                                                        i15 = i5;
                                                                    } else {
                                                                        i11 = 0;
                                                                        b97Var.s = i15;
                                                                        staticLayout = staticLayout4;
                                                                    }
                                                                    b97Var.e = staticLayout;
                                                                    b97Var.n = i11;
                                                                    b97Var.r = staticLayout.getText().length();
                                                                    b97Var.w = staticLayout.getHeight();
                                                                    b97Var.G = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, b97Var.w);
                                                                } else {
                                                                    if (i17 < i16) {
                                                                        charSequence2 = charSequence3;
                                                                        z9 = z12;
                                                                        z10 = z13;
                                                                    } else {
                                                                        b97Var.n = i16;
                                                                        b97Var.r = i17;
                                                                        try {
                                                                            SpannableString valueOf = (!b97Var.I || b97Var.J) ? SpannableString.valueOf(charSequence3.subSequence(i16, i17)) : cm2.b(charSequence3.subSequence(i16, i17).toString(), str);
                                                                            b97Var.s = i5;
                                                                            StaticLayout h5 = e97.h5(valueOf, textPaint2, i5, 0.0f, false);
                                                                            b97Var.e = h5;
                                                                            b97Var.w = h5.getHeight();
                                                                            b97Var.G = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, b97Var.w);
                                                                            staticLayout = staticLayout4;
                                                                        } catch (Exception e) {
                                                                            charSequence2 = charSequence3;
                                                                            z9 = z12;
                                                                            z10 = z13;
                                                                            ef4.g(e, true);
                                                                        }
                                                                    }
                                                                    staticLayout3 = staticLayout4;
                                                                    i4++;
                                                                    z12 = z9;
                                                                    charSequence3 = charSequence2;
                                                                    arrayList = arrayList2;
                                                                    z13 = z10;
                                                                }
                                                                if (b97Var.I && (b97Var.e.getText() instanceof Spannable) && TextUtils.isEmpty(str)) {
                                                                    cm2.c((Spannable) b97Var.e.getText(), 0, b97Var.e.getText().length(), str);
                                                                }
                                                                this.f.add(b97Var);
                                                                lineCount = b97Var.e.getLineCount();
                                                                lineLeft = b97Var.e.getLineLeft(lineCount - 1);
                                                                if (i4 == 0 && lineLeft >= 0.0f) {
                                                                    this.e = lineLeft;
                                                                }
                                                                float f9 = lineLeft;
                                                                float f10 = b97Var.e.getLineWidth(lineCount - 1);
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
                                                                if (b97Var.J) {
                                                                    b97Var.E = 0.0f;
                                                                    f2 = f11;
                                                                    int i19 = 0;
                                                                    while (i19 < lineCount) {
                                                                        int i20 = ceil4;
                                                                        try {
                                                                            staticLayout2 = staticLayout;
                                                                            try {
                                                                                b97Var.E = Math.max(b97Var.E, b97Var.e.getLineRight(i19));
                                                                            } catch (Exception unused) {
                                                                                b97Var.E = this.c;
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
                                                                            f4 = b97Var.e.getLineWidth(i24);
                                                                        } catch (Exception unused3) {
                                                                            f4 = 0.0f;
                                                                        }
                                                                        if (b97Var.J) {
                                                                            c3 = pl.M(32.0f);
                                                                        } else {
                                                                            c3 = b97Var.I ? b97Var.c() : c3;
                                                                            float f14 = b97Var.e.getLineLeft(i24);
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
                                                                            if (f6 <= 0.0f || b97Var.e.getParagraphDirection(i24) == -1) {
                                                                                this.e = Math.min(this.e, f6);
                                                                                i10 = 1;
                                                                                b97Var.x = (byte) (b97Var.x | 1);
                                                                                this.d = true;
                                                                            } else {
                                                                                b97Var.x = (byte) (b97Var.x | 2);
                                                                                i10 = 1;
                                                                            }
                                                                            if (!z20 && f6 == 0.0f) {
                                                                                try {
                                                                                    if (b97Var.e.getParagraphDirection(i24) != i10) {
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
                                                                        float f142 = b97Var.e.getLineLeft(i24);
                                                                        float f152 = f142;
                                                                        if (f4 <= i3 + 20) {
                                                                        }
                                                                        int i262 = i23;
                                                                        boolean z212 = z13;
                                                                        if (f6 <= 0.0f) {
                                                                        }
                                                                        this.e = Math.min(this.e, f6);
                                                                        i10 = 1;
                                                                        b97Var.x = (byte) (b97Var.x | 1);
                                                                        this.d = true;
                                                                        if (!z20) {
                                                                            if (b97Var.e.getParagraphDirection(i24) != i10) {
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
                                                                        b97Var.x = (byte) (b97Var.x | 1);
                                                                    } else {
                                                                        b97Var.x = (byte) (b97Var.x | 2);
                                                                        i8 = i21;
                                                                    }
                                                                    max = Math.max(this.c, Math.min(i3, i8));
                                                                    this.c = max;
                                                                }
                                                                if (b97Var.V) {
                                                                    this.c = Math.max(max, i3);
                                                                } else {
                                                                    asb asbVar = b97Var.M;
                                                                    if (asbVar != null) {
                                                                        this.c = (int) Math.max(max, Math.min(asbVar.c + pl.M(f), b97Var.e == null ? f3 : r5.getWidth()));
                                                                    }
                                                                }
                                                                e97Var2 = e97Var;
                                                                if (e97Var != null && !e97Var2.N0 && !e97Var2.K2) {
                                                                    if (b97Var.J) {
                                                                        c2 = b97Var.I ? b97Var.c() : c2;
                                                                        swa.b(null, b97Var.e, -1, ceil, null, b97Var.y);
                                                                    } else {
                                                                        c2 = pl.M(32.0f);
                                                                    }
                                                                    ceil -= c2;
                                                                    swa.b(null, b97Var.e, -1, ceil, null, b97Var.y);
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
                                                            if (b97Var.I) {
                                                                cm2.c((Spannable) b97Var.e.getText(), 0, b97Var.e.getText().length(), str);
                                                            }
                                                            this.f.add(b97Var);
                                                            lineCount = b97Var.e.getLineCount();
                                                            lineLeft = b97Var.e.getLineLeft(lineCount - 1);
                                                            if (i4 == 0) {
                                                                this.e = lineLeft;
                                                            }
                                                            float f92 = lineLeft;
                                                            float f102 = b97Var.e.getLineWidth(lineCount - 1);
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
                                                            if (b97Var.J) {
                                                            }
                                                            int i212 = ceil42;
                                                            StaticLayout staticLayout52 = staticLayout;
                                                            if (lineCount > 1) {
                                                            }
                                                            if (b97Var.V) {
                                                            }
                                                            e97Var2 = e97Var;
                                                            if (e97Var != null) {
                                                                if (b97Var.J) {
                                                                }
                                                                ceil -= c2;
                                                                swa.b(null, b97Var.e, -1, ceil, null, b97Var.y);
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
                                                    if (!b97Var.J) {
                                                    }
                                                    z7 = b97Var.I;
                                                    if (z7) {
                                                    }
                                                    if (!b97Var.J) {
                                                    }
                                                    i5 = i3 - c;
                                                    ArrayList arrayList222 = arrayList;
                                                    if (size == 1) {
                                                    }
                                                    if (b97Var.I) {
                                                    }
                                                    this.f.add(b97Var);
                                                    lineCount = b97Var.e.getLineCount();
                                                    lineLeft = b97Var.e.getLineLeft(lineCount - 1);
                                                    if (i4 == 0) {
                                                    }
                                                    float f922 = lineLeft;
                                                    float f1022 = b97Var.e.getLineWidth(lineCount - 1);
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
                                                    if (b97Var.J) {
                                                    }
                                                    int i2122 = ceil422;
                                                    StaticLayout staticLayout522 = staticLayout;
                                                    if (lineCount > 1) {
                                                    }
                                                    if (b97Var.V) {
                                                    }
                                                    e97Var2 = e97Var;
                                                    if (e97Var != null) {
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
                                                int lineStart2 = g5.getLineStart(i27);
                                                int i29 = min2 + i27;
                                                int lineEnd2 = g5.getLineEnd(i29 - 1);
                                                if (lineEnd2 >= lineStart2) {
                                                    arrayList.add(new d97(lineStart2, lineEnd2));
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
                                        StaticLayout staticLayout32 = g5;
                                        while (i4 < arrayList.size()) {
                                        }
                                        return;
                                    }
                                    M2 = pl.M(f);
                                }
                                i3 = M2 + i2;
                                int lineCount22 = g5.getLineCount();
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
                                arrayList.add(new d97(0, g5.getText().length()));
                                int size22 = arrayList.size();
                                this.h = z4;
                                this.k = z4;
                                this.l = z4;
                                int i1522 = i2;
                                i4 = 0;
                                StaticLayout staticLayout322 = g5;
                                while (i4 < arrayList.size()) {
                                }
                                return;
                            } catch (Exception e2) {
                                ef4.g(e2, true);
                                return;
                            }
                        }
                    }
                    f = 15.0f;
                    if (this.l) {
                    }
                    i3 = M2 + i2;
                    int lineCount222 = g5.getLineCount();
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
                    arrayList.add(new d97(0, g5.getText().length()));
                    int size222 = arrayList.size();
                    this.h = z4;
                    this.k = z4;
                    this.l = z4;
                    int i15222 = i2;
                    i4 = 0;
                    StaticLayout staticLayout3222 = g5;
                    while (i4 < arrayList.size()) {
                    }
                    return;
                }
                M = pl.M(15.0f);
            }
            g5 = e97.g5(charSequence3, textPaint, i2, 1.0f, 0.0f, false, Layout.Alignment.ALIGN_NORMAL, e97Var2 == null && e97Var2.T4());
            if (e97Var2 != null) {
                if (e97Var2.D == 0) {
                }
                if (e97Var2.Z4()) {
                }
                if (g5.getLineCount() > i12) {
                }
            }
            f = 15.0f;
            if (this.l) {
            }
            i3 = M2 + i2;
            int lineCount2222 = g5.getLineCount();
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
            arrayList.add(new d97(0, g5.getText().length()));
            int size2222 = arrayList.size();
            this.h = z4;
            this.k = z4;
            this.l = z4;
            int i152222 = i2;
            i4 = 0;
            StaticLayout staticLayout32222 = g5;
            while (i4 < arrayList.size()) {
            }
            return;
        } catch (Exception e3) {
            ef4.g(e3, true);
            return;
        }
        i2 = i - M;
    }

    public final void a(c97 c97Var) {
        if (c97Var == null) {
            return;
        }
        ArrayList arrayList = c97Var.f;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i >= Math.min(arrayList2.size(), arrayList.size())) {
                return;
            }
            ((b97) arrayList2.get(i)).H = ((b97) arrayList.get(i)).H;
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
            int i3 = ((b97) arrayList.get(i)).f;
            b97 b97Var = (b97) arrayList.get(i);
            i2 += ((b97Var.K && b97Var.h()) ? b97Var.G : b97Var.w) + i3 + ((b97) arrayList.get(i)).h;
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
            i2 += ((b97) arrayList.get(i)).l(sd2Var) + ((b97) arrayList.get(i)).f + ((b97) arrayList.get(i)).h;
            i++;
        }
    }
}
