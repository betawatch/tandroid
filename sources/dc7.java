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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dc7 {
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

    /* JADX WARN: Can't wrap try/catch for region: R(15:213|(3:214|215|216)|217|(1:219)(11:249|(1:251)|221|222|223|(1:225)(1:246)|226|227|(1:245)(1:231)|(5:234|235|(1:240)|237|238)|239)|220|221|222|223|(0)(0)|226|227|(1:229)|245|(1:244)(5:234|235|(0)|237|238)|239) */
    /* JADX WARN: Can't wrap try/catch for region: R(46:121|(1:123)|124|(1:126)(1:369)|127|(1:129)(1:368)|130|(1:132)|133|(1:367)(2:136|(35:138|139|(3:141|(1:(1:144))(1:340)|339)(2:341|(1:(5:344|(1:346)(1:352)|347|(1:349)(1:351)|350)(7:353|(1:355)(1:365)|356|(1:358)(1:364)|359|(1:361)(1:363)|362)))|145|(2:147|(1:149)(2:334|(1:336)(1:337)))(1:338)|150|(1:152)(1:(1:332)(28:333|154|(3:156|(1:313)(3:162|(1:164)(1:312)|165)|166)(4:(1:315)(6:318|319|320|(1:327)(1:324)|325|326)|316|317|280)|167|(1:173)|174|175|176|(1:180)|181|182|183|184|185|(1:187)|188|(1:190)|191|(3:193|(7:195|196|197|198|199|201|202)|208)|209|(6:211|(17:213|214|215|216|217|(1:219)(11:249|(1:251)|221|222|223|(1:225)(1:246)|226|227|(1:245)(1:231)|(5:234|235|(1:240)|237|238)|239)|220|221|222|223|(0)(0)|226|227|(1:229)|245|(1:244)(5:234|235|(0)|237|238)|239)|254|255|(1:(1:258))(2:(1:289)|290)|259)(3:291|(5:293|(1:295)(1:302)|296|(1:298)(1:301)|299)(1:303)|300)|260|(1:262)(2:281|(3:283|(1:285)(1:287)|286))|263|(5:269|(1:271)(4:275|(1:277)|273|274)|272|273|274)|278|279|280))|153|154|(0)(0)|167|(3:169|171|173)|174|175|176|(2:178|180)|181|182|183|184|185|(0)|188|(0)|191|(0)|209|(0)(0)|260|(0)(0)|263|(7:265|267|269|(0)(0)|272|273|274)|278|279|280))|366|139|(0)(0)|145|(0)(0)|150|(0)(0)|153|154|(0)(0)|167|(0)|174|175|176|(0)|181|182|183|184|185|(0)|188|(0)|191|(0)|209|(0)(0)|260|(0)(0)|263|(0)|278|279|280|119) */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x054e, code lost:
    
        r4 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x04c0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x04c1, code lost:
    
        zf4.g(r0, true);
        r0 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x04aa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x04ab, code lost:
    
        if (r10 == 0) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x04ad, code lost:
    
        r36.e = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x04b1, code lost:
    
        zf4.g(r0, true);
        r11 = 0.0f;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x059d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dc7(fc7 fc7Var, CharSequence charSequence, TextPaint textPaint, int i) {
        boolean z;
        boolean z2;
        int i2;
        int M;
        StaticLayout r5;
        float f;
        StaticLayout staticLayout;
        CharSequence charSequence2;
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
        CharSequence charSequence3;
        float f2;
        boolean z9;
        StaticLayout staticLayout2;
        int lineCount;
        int i6;
        int ceil;
        int i7;
        int max;
        int c2;
        float f3;
        float f4;
        boolean z10;
        float f5;
        int i8;
        int c3;
        int i9;
        float lineLeft;
        int i10;
        StaticLayout staticLayout3;
        int i11;
        TLRPC.Message message;
        fc7 fc7Var2 = fc7Var;
        CharSequence charSequence4 = charSequence;
        this.a = charSequence4;
        this.c = 0;
        boolean z11 = (fc7Var2 == null || (message = fc7Var2.k) == null || !message.noforwards) ? false : true;
        if (fc7Var2 != null && !z11) {
            z11 = pk7.u1(fc7Var2.K1).F2(fc7.E0(fc7Var2.k));
        }
        boolean z12 = z11;
        boolean z13 = fc7Var2 != null && fc7Var2.Y2() && !fc7Var2.Y3() && textPaint == p0c.i2;
        float M3 = (fc7Var2 == null || !fc7Var2.Y2() || fc7Var2.Y3()) ? 0.0f : bm.M(1.0f);
        boolean z14 = charSequence4 instanceof Spanned;
        this.g = z14 && ((tm2[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), tm2.class)).length > 0;
        this.j = z14 && ((qc9[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), qc9.class)).length > 0;
        this.l = false;
        this.i = false;
        if (z14) {
            Spanned spanned = (Spanned) charSequence4;
            rc9[] rc9VarArr = (rc9[]) spanned.getSpans(0, spanned.length(), rc9.class);
            for (rc9 rc9Var : rc9VarArr) {
                rc9Var.b = false;
            }
            z2 = rc9VarArr.length == 1 && spanned.getSpanStart(rc9VarArr[0]) == 0 && spanned.getSpanEnd(rc9VarArr[0]) == spanned.length();
            this.l = z2;
            tm2[] tm2VarArr = (tm2[]) spanned.getSpans(0, spanned.length(), tm2.class);
            z = tm2VarArr.length == 1 && spanned.getSpanStart(tm2VarArr[0]) == 0 && spanned.getSpanEnd(tm2VarArr[0]) == spanned.length();
            this.i = z;
        } else {
            z = false;
            z2 = false;
        }
        try {
            if (z2) {
                M = bm.M(32.0f);
            } else {
                if (!z) {
                    i2 = i;
                    r5 = fc7.r5(charSequence4, textPaint, i2, 1.0f, M3, false, Layout.Alignment.ALIGN_NORMAL, fc7Var2 == null && fc7Var2.d5());
                    if (fc7Var2 != null && fc7Var2.k2) {
                        i11 = fc7Var2.D == 0 ? fc7Var2.F2() ? 7 : 12 : 22;
                        i11 = fc7Var2.j5() ? i11 - 8 : i11;
                        if (r5.getLineCount() > i11) {
                            String M0 = wi6.M0(2131745963, null);
                            f = 0.0f;
                            int ceil2 = (int) Math.ceil(textPaint.measureText("… ".concat(M0)) + bm.M(1.0f));
                            float f6 = 0.0f;
                            for (int i12 = 0; i12 < i11; i12++) {
                                f6 = Math.max(f6, r5.getLineRight(i12));
                            }
                            int i13 = i11 - 1;
                            int lineStart = r5.getLineStart(i13);
                            int lineEnd = r5.getLineEnd(i13) - 1;
                            while (lineEnd >= lineStart) {
                                StaticLayout staticLayout4 = r5;
                                if (r5.getPrimaryHorizontal(lineEnd) < f6 - ceil2) {
                                    break;
                                }
                                lineEnd--;
                                r5 = staticLayout4;
                            }
                            while (lineEnd >= lineStart && !Character.isWhitespace(charSequence4.charAt(lineEnd))) {
                                lineEnd--;
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(charSequence4.subSequence(0, lineEnd)).append((CharSequence) "… ").append((CharSequence) M0);
                            append.setSpan(new za7((byte) 2), append.length() - M0.length(), append.length(), 33);
                            try {
                                staticLayout = fc7.s5(append, textPaint, i2, M3, false);
                                charSequence2 = append;
                                if (this.l) {
                                    M2 = bm.M(32.0f);
                                } else {
                                    if (!this.i) {
                                        i3 = i2;
                                        int lineCount2 = staticLayout.getLineCount();
                                        z3 = Build.VERSION.SDK_INT < 24;
                                        int ceil3 = !z3 ? 1 : (int) Math.ceil(lineCount2 / 10.0f);
                                        arrayList = new ArrayList();
                                        if (!(charSequence2 instanceof Spanned) && (this.j || this.g)) {
                                            fc7.S((Spanned) charSequence2, arrayList);
                                        } else {
                                            if (!z3 || ceil3 == 1) {
                                                z4 = false;
                                                arrayList.add(new ec7(0, staticLayout.getText().length()));
                                                int size = arrayList.size();
                                                this.h = z4;
                                                this.k = z4;
                                                this.l = z4;
                                                i4 = 0;
                                                CharSequence charSequence5 = charSequence2;
                                                while (i4 < arrayList.size()) {
                                                    cc7 cc7Var = new cc7();
                                                    ec7 ec7Var = (ec7) arrayList.get(i4);
                                                    boolean z15 = ec7Var.d;
                                                    String str = ec7Var.f;
                                                    StaticLayout staticLayout5 = staticLayout;
                                                    int i14 = ec7Var.a;
                                                    ArrayList arrayList2 = arrayList;
                                                    int i15 = ec7Var.b;
                                                    cc7Var.I = z15;
                                                    cc7Var.J = ec7Var.c;
                                                    boolean z16 = ec7Var.e;
                                                    cc7Var.K = z16;
                                                    if (z16) {
                                                        cc7Var.F = fc7Var2;
                                                    }
                                                    cc7Var.c = i4;
                                                    cc7Var.a = i4 == 0;
                                                    boolean z17 = i4 == arrayList2.size() + (-1);
                                                    cc7Var.b = z17;
                                                    if (z17) {
                                                        this.k = cc7Var.J;
                                                        this.h = cc7Var.I;
                                                    }
                                                    boolean z18 = cc7Var.a;
                                                    if (z18 && z17) {
                                                        z5 = z17;
                                                        if (cc7Var.J) {
                                                            z6 = true;
                                                            this.l = z6;
                                                            float f7 = 8.0f;
                                                            if (!cc7Var.J) {
                                                                if (!z18) {
                                                                    f7 = 6.0f;
                                                                } else if (z5) {
                                                                    int M4 = bm.M(6.0f);
                                                                    cc7Var.h = M4;
                                                                    cc7Var.f = M4;
                                                                }
                                                                cc7Var.f = bm.M(f7);
                                                                cc7Var.h = bm.M(7.0f);
                                                            } else if (cc7Var.I) {
                                                                if (z13) {
                                                                    cc7Var.p(str, z12);
                                                                    cc7Var.f = cc7Var.i() + (cc7Var.a ? 0 : bm.M(8.0f));
                                                                    cc7Var.h = bm.M(12.0f) + (cc7Var.b ? 0 : bm.M(8.0f));
                                                                } else {
                                                                    cc7Var.o(i15 - i14, str, z12);
                                                                    cc7Var.f = bm.M(4.0f) + cc7Var.N + (cc7Var.a ? 0 : bm.M(5.0f));
                                                                    cc7Var.h = bm.M(4.0f) + (cc7Var.b ? 0 : bm.M(7.0f)) + (cc7Var.O ? bm.M(38.0f) : 0);
                                                                }
                                                            }
                                                            z7 = cc7Var.I;
                                                            if (z7) {
                                                                z8 = z7;
                                                                textPaint2 = textPaint;
                                                            } else {
                                                                int i16 = i15 - i14;
                                                                z8 = z7;
                                                                textPaint2 = i16 > 220 ? p0c.l2 : i16 > 80 ? p0c.k2 : p0c.j2;
                                                            }
                                                            if (!cc7Var.J) {
                                                                c = bm.M(32.0f);
                                                            } else if (z8) {
                                                                c = cc7Var.c();
                                                            } else {
                                                                i5 = i3;
                                                                boolean z19 = z12;
                                                                if (size == 1) {
                                                                    if (cc7Var.I && !cc7Var.J && (staticLayout5.getText() instanceof Spannable)) {
                                                                        SpannableString b = !TextUtils.isEmpty(str) ? wm2.b(charSequence5.subSequence(i14, i15).toString(), str) : new SpannableString(charSequence5.subSequence(i14, i15));
                                                                        cc7Var.s = i5;
                                                                        i10 = 0;
                                                                        staticLayout3 = fc7.s5(b, textPaint2, i5, M3, false);
                                                                        i2 = i5;
                                                                    } else {
                                                                        i10 = 0;
                                                                        cc7Var.s = i2;
                                                                        staticLayout3 = staticLayout5;
                                                                    }
                                                                    cc7Var.e = staticLayout3;
                                                                    cc7Var.n = i10;
                                                                    cc7Var.r = staticLayout3.getText().length();
                                                                    cc7Var.w = staticLayout3.getHeight();
                                                                    cc7Var.G = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, cc7Var.w);
                                                                    staticLayout2 = staticLayout3;
                                                                } else {
                                                                    if (i15 < i14) {
                                                                        charSequence3 = charSequence5;
                                                                        f2 = M3;
                                                                        z9 = z13;
                                                                    } else {
                                                                        cc7Var.n = i14;
                                                                        cc7Var.r = i15;
                                                                        try {
                                                                            SpannableString valueOf = (!cc7Var.I || cc7Var.J) ? SpannableString.valueOf(charSequence5.subSequence(i14, i15)) : wm2.b(charSequence5.subSequence(i14, i15).toString(), str);
                                                                            cc7Var.s = i5;
                                                                            StaticLayout s5 = fc7.s5(valueOf, textPaint2, i5, M3, false);
                                                                            cc7Var.e = s5;
                                                                            cc7Var.w = s5.getHeight();
                                                                            cc7Var.G = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, cc7Var.w);
                                                                            staticLayout2 = staticLayout5;
                                                                        } catch (Exception e) {
                                                                            charSequence3 = charSequence5;
                                                                            f2 = M3;
                                                                            z9 = z13;
                                                                            zf4.g(e, true);
                                                                        }
                                                                    }
                                                                    staticLayout = staticLayout5;
                                                                    i4++;
                                                                    arrayList = arrayList2;
                                                                    charSequence5 = charSequence3;
                                                                    z12 = z19;
                                                                    M3 = f2;
                                                                    z13 = z9;
                                                                }
                                                                if (cc7Var.I && (cc7Var.e.getText() instanceof Spannable) && TextUtils.isEmpty(str)) {
                                                                    wm2.c((Spannable) cc7Var.e.getText(), 0, cc7Var.e.getText().length(), str);
                                                                }
                                                                this.f.add(cc7Var);
                                                                lineCount = cc7Var.e.getLineCount();
                                                                lineLeft = cc7Var.e.getLineLeft(lineCount - 1);
                                                                if (i4 == 0 && lineLeft >= f) {
                                                                    this.e = lineLeft;
                                                                }
                                                                float f8 = lineLeft;
                                                                float f9 = cc7Var.e.getLineWidth(lineCount - 1);
                                                                boolean z20 = z13;
                                                                int ceil4 = (int) Math.ceil(f9);
                                                                ceil4 = ceil4 > i3 + 80 ? i3 : ceil4;
                                                                i6 = size - 1;
                                                                if (i4 == i6) {
                                                                    this.b = ceil4;
                                                                }
                                                                float f10 = ceil4;
                                                                charSequence3 = charSequence5;
                                                                int i17 = i2;
                                                                StaticLayout staticLayout6 = staticLayout2;
                                                                ceil = (int) Math.ceil(Math.max(0.0f, f8) + f10);
                                                                if (cc7Var.J) {
                                                                    cc7Var.E = 0.0f;
                                                                    int i18 = 0;
                                                                    while (i18 < lineCount) {
                                                                        try {
                                                                            i9 = ceil4;
                                                                            try {
                                                                                cc7Var.E = Math.max(cc7Var.E, cc7Var.e.getLineRight(i18));
                                                                            } catch (Exception unused) {
                                                                                cc7Var.E = this.c;
                                                                                i18++;
                                                                                ceil4 = i9;
                                                                            }
                                                                        } catch (Exception unused2) {
                                                                            i9 = ceil4;
                                                                        }
                                                                        i18++;
                                                                        ceil4 = i9;
                                                                    }
                                                                }
                                                                int i19 = ceil4;
                                                                f2 = M3;
                                                                if (lineCount > 1) {
                                                                    int i20 = i19;
                                                                    int i21 = 0;
                                                                    float f11 = 0.0f;
                                                                    float f12 = 0.0f;
                                                                    boolean z21 = false;
                                                                    int i22 = ceil;
                                                                    while (i21 < lineCount) {
                                                                        int i23 = lineCount;
                                                                        try {
                                                                            f3 = cc7Var.e.getLineWidth(i21);
                                                                        } catch (Exception unused3) {
                                                                            f3 = 0.0f;
                                                                        }
                                                                        if (cc7Var.J) {
                                                                            c3 = bm.M(32.0f);
                                                                        } else {
                                                                            c3 = cc7Var.I ? cc7Var.c() : c3;
                                                                            float f13 = cc7Var.e.getLineLeft(i21);
                                                                            float f14 = f13;
                                                                            if (f3 <= i3 + 20) {
                                                                                f4 = i3;
                                                                                z10 = z21;
                                                                                f5 = 0.0f;
                                                                            } else {
                                                                                f4 = f3;
                                                                                z10 = z21;
                                                                                f5 = f14;
                                                                            }
                                                                            boolean z22 = z20;
                                                                            if (f5 <= 0.0f || cc7Var.e.getParagraphDirection(i21) == -1) {
                                                                                this.e = Math.min(this.e, f5);
                                                                                i8 = 1;
                                                                                cc7Var.x = (byte) (cc7Var.x | 1);
                                                                                this.d = true;
                                                                            } else {
                                                                                cc7Var.x = (byte) (cc7Var.x | 2);
                                                                                i8 = 1;
                                                                            }
                                                                            if (!z10 && f5 == 0.0f) {
                                                                                try {
                                                                                    if (cc7Var.e.getParagraphDirection(i21) != i8) {
                                                                                    }
                                                                                } catch (Exception unused4) {
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            f11 = Math.max(f11, f4);
                                                                            float f15 = f5 + f4;
                                                                            f12 = Math.max(f12, f15);
                                                                            i20 = Math.max(i20, (int) Math.ceil(f4));
                                                                            i22 = Math.max(i22, (int) Math.ceil(f15));
                                                                            i21++;
                                                                            z21 = z10;
                                                                            lineCount = i23;
                                                                            z20 = z22;
                                                                        }
                                                                        f3 += c3;
                                                                        float f132 = cc7Var.e.getLineLeft(i21);
                                                                        float f142 = f132;
                                                                        if (f3 <= i3 + 20) {
                                                                        }
                                                                        boolean z222 = z20;
                                                                        if (f5 <= 0.0f) {
                                                                        }
                                                                        this.e = Math.min(this.e, f5);
                                                                        i8 = 1;
                                                                        cc7Var.x = (byte) (cc7Var.x | 1);
                                                                        this.d = true;
                                                                        if (!z10) {
                                                                            if (cc7Var.e.getParagraphDirection(i21) != i8) {
                                                                            }
                                                                            z10 = true;
                                                                        }
                                                                        f11 = Math.max(f11, f4);
                                                                        float f152 = f5 + f4;
                                                                        f12 = Math.max(f12, f152);
                                                                        i20 = Math.max(i20, (int) Math.ceil(f4));
                                                                        i22 = Math.max(i22, (int) Math.ceil(f152));
                                                                        i21++;
                                                                        z21 = z10;
                                                                        lineCount = i23;
                                                                        z20 = z222;
                                                                    }
                                                                    z9 = z20;
                                                                    if (!z21) {
                                                                        if (i4 == i6) {
                                                                            this.b = i20;
                                                                        }
                                                                        f12 = f11;
                                                                    } else if (i4 == i6) {
                                                                        this.b = ceil;
                                                                    }
                                                                    max = Math.max(this.c, (int) Math.ceil(f12));
                                                                    this.c = max;
                                                                    ceil = i22;
                                                                    f = 0.0f;
                                                                } else {
                                                                    z9 = z20;
                                                                    f = 0.0f;
                                                                    if (f8 > 0.0f) {
                                                                        float min = Math.min(this.e, f8);
                                                                        this.e = min;
                                                                        i7 = min == 0.0f ? (int) (f10 + f8) : i19;
                                                                        this.d = size != 1;
                                                                        cc7Var.x = (byte) (cc7Var.x | 1);
                                                                    } else {
                                                                        cc7Var.x = (byte) (cc7Var.x | 2);
                                                                        i7 = i19;
                                                                    }
                                                                    max = Math.max(this.c, Math.min(i3, i7));
                                                                    this.c = max;
                                                                }
                                                                if (cc7Var.V) {
                                                                    this.c = Math.max(max, i3);
                                                                } else {
                                                                    dxb dxbVar = cc7Var.M;
                                                                    if (dxbVar != null) {
                                                                        this.c = (int) Math.max(max, Math.min(dxbVar.c + bm.M(15.0f), cc7Var.e == null ? f : r4.getWidth()));
                                                                    }
                                                                }
                                                                fc7Var2 = fc7Var;
                                                                if (fc7Var != null && !fc7Var2.N0 && !fc7Var2.L2) {
                                                                    if (cc7Var.J) {
                                                                        c2 = cc7Var.I ? cc7Var.c() : c2;
                                                                        d1b.b(null, cc7Var.e, -1, ceil, null, cc7Var.y);
                                                                    } else {
                                                                        c2 = bm.M(32.0f);
                                                                    }
                                                                    ceil -= c2;
                                                                    d1b.b(null, cc7Var.e, -1, ceil, null, cc7Var.y);
                                                                }
                                                                i2 = i17;
                                                                staticLayout = staticLayout6;
                                                                i4++;
                                                                arrayList = arrayList2;
                                                                charSequence5 = charSequence3;
                                                                z12 = z19;
                                                                M3 = f2;
                                                                z13 = z9;
                                                            }
                                                            i5 = i3 - c;
                                                            boolean z192 = z12;
                                                            if (size == 1) {
                                                            }
                                                            if (cc7Var.I) {
                                                                wm2.c((Spannable) cc7Var.e.getText(), 0, cc7Var.e.getText().length(), str);
                                                            }
                                                            this.f.add(cc7Var);
                                                            lineCount = cc7Var.e.getLineCount();
                                                            lineLeft = cc7Var.e.getLineLeft(lineCount - 1);
                                                            if (i4 == 0) {
                                                                this.e = lineLeft;
                                                            }
                                                            float f82 = lineLeft;
                                                            float f92 = cc7Var.e.getLineWidth(lineCount - 1);
                                                            boolean z202 = z13;
                                                            int ceil42 = (int) Math.ceil(f92);
                                                            if (ceil42 > i3 + 80) {
                                                            }
                                                            i6 = size - 1;
                                                            if (i4 == i6) {
                                                            }
                                                            float f102 = ceil42;
                                                            charSequence3 = charSequence5;
                                                            int i172 = i2;
                                                            StaticLayout staticLayout62 = staticLayout2;
                                                            ceil = (int) Math.ceil(Math.max(0.0f, f82) + f102);
                                                            if (cc7Var.J) {
                                                            }
                                                            int i192 = ceil42;
                                                            f2 = M3;
                                                            if (lineCount > 1) {
                                                            }
                                                            if (cc7Var.V) {
                                                            }
                                                            fc7Var2 = fc7Var;
                                                            if (fc7Var != null) {
                                                                if (cc7Var.J) {
                                                                }
                                                                ceil -= c2;
                                                                d1b.b(null, cc7Var.e, -1, ceil, null, cc7Var.y);
                                                            }
                                                            i2 = i172;
                                                            staticLayout = staticLayout62;
                                                            i4++;
                                                            arrayList = arrayList2;
                                                            charSequence5 = charSequence3;
                                                            z12 = z192;
                                                            M3 = f2;
                                                            z13 = z9;
                                                        }
                                                    } else {
                                                        z5 = z17;
                                                    }
                                                    z6 = false;
                                                    this.l = z6;
                                                    float f72 = 8.0f;
                                                    if (!cc7Var.J) {
                                                    }
                                                    z7 = cc7Var.I;
                                                    if (z7) {
                                                    }
                                                    if (!cc7Var.J) {
                                                    }
                                                    i5 = i3 - c;
                                                    boolean z1922 = z12;
                                                    if (size == 1) {
                                                    }
                                                    if (cc7Var.I) {
                                                    }
                                                    this.f.add(cc7Var);
                                                    lineCount = cc7Var.e.getLineCount();
                                                    lineLeft = cc7Var.e.getLineLeft(lineCount - 1);
                                                    if (i4 == 0) {
                                                    }
                                                    float f822 = lineLeft;
                                                    float f922 = cc7Var.e.getLineWidth(lineCount - 1);
                                                    boolean z2022 = z13;
                                                    int ceil422 = (int) Math.ceil(f922);
                                                    if (ceil422 > i3 + 80) {
                                                    }
                                                    i6 = size - 1;
                                                    if (i4 == i6) {
                                                    }
                                                    float f1022 = ceil422;
                                                    charSequence3 = charSequence5;
                                                    int i1722 = i2;
                                                    StaticLayout staticLayout622 = staticLayout2;
                                                    ceil = (int) Math.ceil(Math.max(0.0f, f822) + f1022);
                                                    if (cc7Var.J) {
                                                    }
                                                    int i1922 = ceil422;
                                                    f2 = M3;
                                                    if (lineCount > 1) {
                                                    }
                                                    if (cc7Var.V) {
                                                    }
                                                    fc7Var2 = fc7Var;
                                                    if (fc7Var != null) {
                                                    }
                                                    i2 = i1722;
                                                    staticLayout = staticLayout622;
                                                    i4++;
                                                    arrayList = arrayList2;
                                                    charSequence5 = charSequence3;
                                                    z12 = z1922;
                                                    M3 = f2;
                                                    z13 = z9;
                                                }
                                                return;
                                            }
                                            int i24 = 0;
                                            int i25 = 0;
                                            while (i24 < ceil3) {
                                                int i26 = lineCount2;
                                                int min2 = Math.min(10, lineCount2 - i25);
                                                int lineStart2 = staticLayout.getLineStart(i25);
                                                int i27 = min2 + i25;
                                                int lineEnd2 = staticLayout.getLineEnd(i27 - 1);
                                                if (lineEnd2 >= lineStart2) {
                                                    arrayList.add(new ec7(lineStart2, lineEnd2));
                                                    i25 = i27;
                                                }
                                                i24++;
                                                lineCount2 = i26;
                                            }
                                        }
                                        z4 = false;
                                        int size2 = arrayList.size();
                                        this.h = z4;
                                        this.k = z4;
                                        this.l = z4;
                                        i4 = 0;
                                        CharSequence charSequence52 = charSequence2;
                                        while (i4 < arrayList.size()) {
                                        }
                                        return;
                                    }
                                    M2 = bm.M(15.0f);
                                }
                                i3 = M2 + i2;
                                int lineCount22 = staticLayout.getLineCount();
                                if (Build.VERSION.SDK_INT < 24) {
                                }
                                if (!z3) {
                                }
                                arrayList = new ArrayList();
                                if (!(charSequence2 instanceof Spanned)) {
                                }
                                if (z3) {
                                }
                                z4 = false;
                                arrayList.add(new ec7(0, staticLayout.getText().length()));
                                int size22 = arrayList.size();
                                this.h = z4;
                                this.k = z4;
                                this.l = z4;
                                i4 = 0;
                                CharSequence charSequence522 = charSequence2;
                                while (i4 < arrayList.size()) {
                                }
                                return;
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                                return;
                            }
                        }
                    }
                    f = 0.0f;
                    staticLayout = r5;
                    charSequence2 = charSequence4;
                    if (this.l) {
                    }
                    i3 = M2 + i2;
                    int lineCount222 = staticLayout.getLineCount();
                    if (Build.VERSION.SDK_INT < 24) {
                    }
                    if (!z3) {
                    }
                    arrayList = new ArrayList();
                    if (!(charSequence2 instanceof Spanned)) {
                    }
                    if (z3) {
                    }
                    z4 = false;
                    arrayList.add(new ec7(0, staticLayout.getText().length()));
                    int size222 = arrayList.size();
                    this.h = z4;
                    this.k = z4;
                    this.l = z4;
                    i4 = 0;
                    CharSequence charSequence5222 = charSequence2;
                    while (i4 < arrayList.size()) {
                    }
                    return;
                }
                M = bm.M(15.0f);
            }
            r5 = fc7.r5(charSequence4, textPaint, i2, 1.0f, M3, false, Layout.Alignment.ALIGN_NORMAL, fc7Var2 == null && fc7Var2.d5());
            if (fc7Var2 != null) {
                if (fc7Var2.D == 0) {
                }
                if (fc7Var2.j5()) {
                }
                if (r5.getLineCount() > i11) {
                }
            }
            f = 0.0f;
            staticLayout = r5;
            charSequence2 = charSequence4;
            if (this.l) {
            }
            i3 = M2 + i2;
            int lineCount2222 = staticLayout.getLineCount();
            if (Build.VERSION.SDK_INT < 24) {
            }
            if (!z3) {
            }
            arrayList = new ArrayList();
            if (!(charSequence2 instanceof Spanned)) {
            }
            if (z3) {
            }
            z4 = false;
            arrayList.add(new ec7(0, staticLayout.getText().length()));
            int size2222 = arrayList.size();
            this.h = z4;
            this.k = z4;
            this.l = z4;
            i4 = 0;
            CharSequence charSequence52222 = charSequence2;
            while (i4 < arrayList.size()) {
            }
            return;
        } catch (Exception e3) {
            zf4.g(e3, true);
            return;
        }
        i2 = i - M;
    }

    public final void a(dc7 dc7Var) {
        if (dc7Var == null) {
            return;
        }
        ArrayList arrayList = dc7Var.f;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i >= Math.min(arrayList2.size(), arrayList.size())) {
                return;
            }
            ((cc7) arrayList2.get(i)).H = ((cc7) arrayList.get(i)).H;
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
            int i3 = ((cc7) arrayList.get(i)).f;
            cc7 cc7Var = (cc7) arrayList.get(i);
            i2 += ((cc7Var.K && cc7Var.h()) ? cc7Var.G : cc7Var.w) + i3 + ((cc7) arrayList.get(i)).h;
            i++;
        }
    }

    public final int c(fe2 fe2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                return i2;
            }
            i2 += ((cc7) arrayList.get(i)).l(fe2Var) + ((cc7) arrayList.get(i)).f + ((cc7) arrayList.get(i)).h;
            i++;
        }
    }
}
