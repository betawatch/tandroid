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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class oh7 {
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
    /* JADX WARN: Code restructure failed: missing block: B:248:0x054a, code lost:
    
        r4 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x04bc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x04bd, code lost:
    
        rk4.g(r0, true);
        r0 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x04a6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x04a7, code lost:
    
        if (r10 == 0) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x04a9, code lost:
    
        r36.e = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x04ad, code lost:
    
        rk4.g(r0, true);
        r11 = 0.0f;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0599 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oh7(qh7 qh7Var, CharSequence charSequence, TextPaint textPaint, int i) {
        boolean z;
        boolean z2;
        int i2;
        int M;
        StaticLayout t5;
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
        qh7 qh7Var2 = qh7Var;
        CharSequence charSequence4 = charSequence;
        this.a = charSequence4;
        this.c = 0;
        boolean z11 = (qh7Var2 == null || (message = qh7Var2.k) == null || !message.noforwards) ? false : true;
        if (qh7Var2 != null && !z11) {
            z11 = cq7.w1(qh7Var2.K1).I2(qh7.E0(qh7Var2.k));
        }
        boolean z12 = z11;
        boolean z13 = qh7Var2 != null && xwa.B0 && !qh7Var2.a4() && textPaint == d7c.i2;
        float M3 = (qh7Var2 == null || !xwa.B0 || qh7Var2.a4()) ? 0.0f : cn.M(1.0f);
        boolean z14 = charSequence4 instanceof Spanned;
        this.g = z14 && ((xo2[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), xo2.class)).length > 0;
        this.j = z14 && ((ki9[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), ki9.class)).length > 0;
        this.l = false;
        this.i = false;
        if (z14) {
            Spanned spanned = (Spanned) charSequence4;
            li9[] li9VarArr = (li9[]) spanned.getSpans(0, spanned.length(), li9.class);
            for (li9 li9Var : li9VarArr) {
                li9Var.b = false;
            }
            z2 = li9VarArr.length == 1 && spanned.getSpanStart(li9VarArr[0]) == 0 && spanned.getSpanEnd(li9VarArr[0]) == spanned.length();
            this.l = z2;
            xo2[] xo2VarArr = (xo2[]) spanned.getSpans(0, spanned.length(), xo2.class);
            z = xo2VarArr.length == 1 && spanned.getSpanStart(xo2VarArr[0]) == 0 && spanned.getSpanEnd(xo2VarArr[0]) == spanned.length();
            this.i = z;
        } else {
            z = false;
            z2 = false;
        }
        try {
            if (z2) {
                M = cn.M(32.0f);
            } else {
                if (!z) {
                    i2 = i;
                    t5 = qh7.t5(charSequence4, textPaint, i2, 1.0f, M3, false, Layout.Alignment.ALIGN_NORMAL, qh7Var2 == null && qh7Var2.f5());
                    if (qh7Var2 != null && qh7Var2.k2) {
                        i11 = qh7Var2.D == 0 ? qh7Var2.J2() ? 7 : 12 : 22;
                        i11 = qh7Var2.l5() ? i11 - 8 : i11;
                        if (t5.getLineCount() > i11) {
                            String M0 = uo6.M0(2131745935, null);
                            f = 0.0f;
                            int ceil2 = (int) Math.ceil(textPaint.measureText("… ".concat(M0)) + cn.M(1.0f));
                            float f6 = 0.0f;
                            for (int i12 = 0; i12 < i11; i12++) {
                                f6 = Math.max(f6, t5.getLineRight(i12));
                            }
                            int i13 = i11 - 1;
                            int lineStart = t5.getLineStart(i13);
                            int lineEnd = t5.getLineEnd(i13) - 1;
                            while (lineEnd >= lineStart) {
                                StaticLayout staticLayout4 = t5;
                                if (t5.getPrimaryHorizontal(lineEnd) < f6 - ceil2) {
                                    break;
                                }
                                lineEnd--;
                                t5 = staticLayout4;
                            }
                            while (lineEnd >= lineStart && !Character.isWhitespace(charSequence4.charAt(lineEnd))) {
                                lineEnd--;
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(charSequence4.subSequence(0, lineEnd)).append((CharSequence) "… ").append((CharSequence) M0);
                            append.setSpan(new lg7((byte) 2), append.length() - M0.length(), append.length(), 33);
                            try {
                                staticLayout = qh7.u5(append, textPaint, i2, M3, false);
                                charSequence2 = append;
                                if (this.l) {
                                    M2 = cn.M(32.0f);
                                } else {
                                    if (!this.i) {
                                        i3 = i2;
                                        int lineCount2 = staticLayout.getLineCount();
                                        z3 = Build.VERSION.SDK_INT < 24;
                                        int ceil3 = !z3 ? 1 : (int) Math.ceil(lineCount2 / 10.0f);
                                        arrayList = new ArrayList();
                                        if (!(charSequence2 instanceof Spanned) && (this.j || this.g)) {
                                            qh7.S((Spanned) charSequence2, arrayList);
                                        } else {
                                            if (!z3 || ceil3 == 1) {
                                                z4 = false;
                                                arrayList.add(new ph7(0, staticLayout.getText().length()));
                                                int size = arrayList.size();
                                                this.h = z4;
                                                this.k = z4;
                                                this.l = z4;
                                                i4 = 0;
                                                CharSequence charSequence5 = charSequence2;
                                                while (i4 < arrayList.size()) {
                                                    nh7 nh7Var = new nh7();
                                                    ph7 ph7Var = (ph7) arrayList.get(i4);
                                                    boolean z15 = ph7Var.d;
                                                    String str = ph7Var.f;
                                                    StaticLayout staticLayout5 = staticLayout;
                                                    int i14 = ph7Var.a;
                                                    ArrayList arrayList2 = arrayList;
                                                    int i15 = ph7Var.b;
                                                    nh7Var.L = z15;
                                                    nh7Var.M = ph7Var.c;
                                                    boolean z16 = ph7Var.e;
                                                    nh7Var.N = z16;
                                                    if (z16) {
                                                        nh7Var.I = qh7Var2;
                                                    }
                                                    nh7Var.c = i4;
                                                    nh7Var.a = i4 == 0;
                                                    boolean z17 = i4 == arrayList2.size() + (-1);
                                                    nh7Var.b = z17;
                                                    if (z17) {
                                                        this.k = nh7Var.M;
                                                        this.h = nh7Var.L;
                                                    }
                                                    boolean z18 = nh7Var.a;
                                                    if (z18 && z17) {
                                                        z5 = z17;
                                                        if (nh7Var.M) {
                                                            z6 = true;
                                                            this.l = z6;
                                                            float f7 = 8.0f;
                                                            if (!nh7Var.M) {
                                                                if (!z18) {
                                                                    f7 = 6.0f;
                                                                } else if (z5) {
                                                                    int M4 = cn.M(6.0f);
                                                                    nh7Var.h = M4;
                                                                    nh7Var.f = M4;
                                                                }
                                                                nh7Var.f = cn.M(f7);
                                                                nh7Var.h = cn.M(7.0f);
                                                            } else if (nh7Var.L) {
                                                                if (z13) {
                                                                    nh7Var.p(str, z12);
                                                                    nh7Var.f = nh7Var.i() + (nh7Var.a ? 0 : cn.M(8.0f));
                                                                    nh7Var.h = cn.M(12.0f) + (nh7Var.b ? 0 : cn.M(8.0f));
                                                                } else {
                                                                    nh7Var.o(i15 - i14, str, z12);
                                                                    nh7Var.f = cn.M(4.0f) + nh7Var.Q + (nh7Var.a ? 0 : cn.M(5.0f));
                                                                    nh7Var.h = cn.M(4.0f) + (nh7Var.b ? 0 : cn.M(7.0f)) + (nh7Var.R ? cn.M(38.0f) : 0);
                                                                }
                                                            }
                                                            z7 = nh7Var.L;
                                                            if (z7) {
                                                                z8 = z7;
                                                                textPaint2 = textPaint;
                                                            } else {
                                                                int i16 = i15 - i14;
                                                                z8 = z7;
                                                                textPaint2 = i16 > 220 ? d7c.l2 : i16 > 80 ? d7c.k2 : d7c.j2;
                                                            }
                                                            if (!nh7Var.M) {
                                                                c = cn.M(32.0f);
                                                            } else if (z8) {
                                                                c = nh7Var.c();
                                                            } else {
                                                                i5 = i3;
                                                                boolean z19 = z12;
                                                                if (size == 1) {
                                                                    if (nh7Var.L && !nh7Var.M && (staticLayout5.getText() instanceof Spannable)) {
                                                                        SpannableString b = !TextUtils.isEmpty(str) ? ap2.b(charSequence5.subSequence(i14, i15).toString(), str) : new SpannableString(charSequence5.subSequence(i14, i15));
                                                                        nh7Var.s = i5;
                                                                        i10 = 0;
                                                                        staticLayout3 = qh7.u5(b, textPaint2, i5, M3, false);
                                                                        i2 = i5;
                                                                    } else {
                                                                        i10 = 0;
                                                                        nh7Var.s = i2;
                                                                        staticLayout3 = staticLayout5;
                                                                    }
                                                                    nh7Var.e = staticLayout3;
                                                                    nh7Var.n = i10;
                                                                    nh7Var.r = staticLayout3.getText().length();
                                                                    nh7Var.w = staticLayout3.getHeight();
                                                                    nh7Var.J = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, nh7Var.w);
                                                                    staticLayout2 = staticLayout3;
                                                                } else {
                                                                    if (i15 < i14) {
                                                                        charSequence3 = charSequence5;
                                                                        f2 = M3;
                                                                        z9 = z13;
                                                                    } else {
                                                                        nh7Var.n = i14;
                                                                        nh7Var.r = i15;
                                                                        try {
                                                                            SpannableString valueOf = (!nh7Var.L || nh7Var.M) ? SpannableString.valueOf(charSequence5.subSequence(i14, i15)) : ap2.b(charSequence5.subSequence(i14, i15).toString(), str);
                                                                            nh7Var.s = i5;
                                                                            StaticLayout u5 = qh7.u5(valueOf, textPaint2, i5, M3, false);
                                                                            nh7Var.e = u5;
                                                                            nh7Var.w = u5.getHeight();
                                                                            nh7Var.J = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, nh7Var.w);
                                                                            staticLayout2 = staticLayout5;
                                                                        } catch (Exception e) {
                                                                            charSequence3 = charSequence5;
                                                                            f2 = M3;
                                                                            z9 = z13;
                                                                            rk4.g(e, true);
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
                                                                if (nh7Var.L && (nh7Var.e.getText() instanceof Spannable) && TextUtils.isEmpty(str)) {
                                                                    ap2.c((Spannable) nh7Var.e.getText(), 0, nh7Var.e.getText().length(), str);
                                                                }
                                                                this.f.add(nh7Var);
                                                                lineCount = nh7Var.e.getLineCount();
                                                                lineLeft = nh7Var.e.getLineLeft(lineCount - 1);
                                                                if (i4 == 0 && lineLeft >= f) {
                                                                    this.e = lineLeft;
                                                                }
                                                                float f8 = lineLeft;
                                                                float f9 = nh7Var.e.getLineWidth(lineCount - 1);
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
                                                                if (nh7Var.M) {
                                                                    nh7Var.H = 0.0f;
                                                                    int i18 = 0;
                                                                    while (i18 < lineCount) {
                                                                        try {
                                                                            i9 = ceil4;
                                                                            try {
                                                                                nh7Var.H = Math.max(nh7Var.H, nh7Var.e.getLineRight(i18));
                                                                            } catch (Exception unused) {
                                                                                nh7Var.H = this.c;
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
                                                                            f3 = nh7Var.e.getLineWidth(i21);
                                                                        } catch (Exception unused3) {
                                                                            f3 = 0.0f;
                                                                        }
                                                                        if (nh7Var.M) {
                                                                            c3 = cn.M(32.0f);
                                                                        } else {
                                                                            c3 = nh7Var.L ? nh7Var.c() : c3;
                                                                            float f13 = nh7Var.e.getLineLeft(i21);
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
                                                                            if (f5 <= 0.0f || nh7Var.e.getParagraphDirection(i21) == -1) {
                                                                                this.e = Math.min(this.e, f5);
                                                                                i8 = 1;
                                                                                nh7Var.x = (byte) (nh7Var.x | 1);
                                                                                this.d = true;
                                                                            } else {
                                                                                nh7Var.x = (byte) (nh7Var.x | 2);
                                                                                i8 = 1;
                                                                            }
                                                                            if (!z10 && f5 == 0.0f) {
                                                                                try {
                                                                                    if (nh7Var.e.getParagraphDirection(i21) != i8) {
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
                                                                        float f132 = nh7Var.e.getLineLeft(i21);
                                                                        float f142 = f132;
                                                                        if (f3 <= i3 + 20) {
                                                                        }
                                                                        boolean z222 = z20;
                                                                        if (f5 <= 0.0f) {
                                                                        }
                                                                        this.e = Math.min(this.e, f5);
                                                                        i8 = 1;
                                                                        nh7Var.x = (byte) (nh7Var.x | 1);
                                                                        this.d = true;
                                                                        if (!z10) {
                                                                            if (nh7Var.e.getParagraphDirection(i21) != i8) {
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
                                                                        nh7Var.x = (byte) (nh7Var.x | 1);
                                                                    } else {
                                                                        nh7Var.x = (byte) (nh7Var.x | 2);
                                                                        i7 = i19;
                                                                    }
                                                                    max = Math.max(this.c, Math.min(i3, i7));
                                                                    this.c = max;
                                                                }
                                                                if (nh7Var.Y) {
                                                                    this.c = Math.max(max, i3);
                                                                } else {
                                                                    t3c t3cVar = nh7Var.P;
                                                                    if (t3cVar != null) {
                                                                        this.c = (int) Math.max(max, Math.min(t3cVar.c + cn.M(15.0f), nh7Var.e == null ? f : r4.getWidth()));
                                                                    }
                                                                }
                                                                qh7Var2 = qh7Var;
                                                                if (qh7Var != null && !qh7Var2.N0 && !qh7Var2.L2) {
                                                                    if (nh7Var.M) {
                                                                        c2 = nh7Var.L ? nh7Var.c() : c2;
                                                                        z7b.b(null, nh7Var.e, -1, ceil, null, nh7Var.y);
                                                                    } else {
                                                                        c2 = cn.M(32.0f);
                                                                    }
                                                                    ceil -= c2;
                                                                    z7b.b(null, nh7Var.e, -1, ceil, null, nh7Var.y);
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
                                                            if (nh7Var.L) {
                                                                ap2.c((Spannable) nh7Var.e.getText(), 0, nh7Var.e.getText().length(), str);
                                                            }
                                                            this.f.add(nh7Var);
                                                            lineCount = nh7Var.e.getLineCount();
                                                            lineLeft = nh7Var.e.getLineLeft(lineCount - 1);
                                                            if (i4 == 0) {
                                                                this.e = lineLeft;
                                                            }
                                                            float f82 = lineLeft;
                                                            float f92 = nh7Var.e.getLineWidth(lineCount - 1);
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
                                                            if (nh7Var.M) {
                                                            }
                                                            int i192 = ceil42;
                                                            f2 = M3;
                                                            if (lineCount > 1) {
                                                            }
                                                            if (nh7Var.Y) {
                                                            }
                                                            qh7Var2 = qh7Var;
                                                            if (qh7Var != null) {
                                                                if (nh7Var.M) {
                                                                }
                                                                ceil -= c2;
                                                                z7b.b(null, nh7Var.e, -1, ceil, null, nh7Var.y);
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
                                                    if (!nh7Var.M) {
                                                    }
                                                    z7 = nh7Var.L;
                                                    if (z7) {
                                                    }
                                                    if (!nh7Var.M) {
                                                    }
                                                    i5 = i3 - c;
                                                    boolean z1922 = z12;
                                                    if (size == 1) {
                                                    }
                                                    if (nh7Var.L) {
                                                    }
                                                    this.f.add(nh7Var);
                                                    lineCount = nh7Var.e.getLineCount();
                                                    lineLeft = nh7Var.e.getLineLeft(lineCount - 1);
                                                    if (i4 == 0) {
                                                    }
                                                    float f822 = lineLeft;
                                                    float f922 = nh7Var.e.getLineWidth(lineCount - 1);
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
                                                    if (nh7Var.M) {
                                                    }
                                                    int i1922 = ceil422;
                                                    f2 = M3;
                                                    if (lineCount > 1) {
                                                    }
                                                    if (nh7Var.Y) {
                                                    }
                                                    qh7Var2 = qh7Var;
                                                    if (qh7Var != null) {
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
                                                    arrayList.add(new ph7(lineStart2, lineEnd2));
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
                                    M2 = cn.M(15.0f);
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
                                arrayList.add(new ph7(0, staticLayout.getText().length()));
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
                                rk4.g(e2, true);
                                return;
                            }
                        }
                    }
                    f = 0.0f;
                    staticLayout = t5;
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
                    arrayList.add(new ph7(0, staticLayout.getText().length()));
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
                M = cn.M(15.0f);
            }
            t5 = qh7.t5(charSequence4, textPaint, i2, 1.0f, M3, false, Layout.Alignment.ALIGN_NORMAL, qh7Var2 == null && qh7Var2.f5());
            if (qh7Var2 != null) {
                if (qh7Var2.D == 0) {
                }
                if (qh7Var2.l5()) {
                }
                if (t5.getLineCount() > i11) {
                }
            }
            f = 0.0f;
            staticLayout = t5;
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
            arrayList.add(new ph7(0, staticLayout.getText().length()));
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
            rk4.g(e3, true);
            return;
        }
        i2 = i - M;
    }

    public final void a(oh7 oh7Var) {
        if (oh7Var == null) {
            return;
        }
        ArrayList arrayList = oh7Var.f;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i >= Math.min(arrayList2.size(), arrayList.size())) {
                return;
            }
            ((nh7) arrayList2.get(i)).K = ((nh7) arrayList.get(i)).K;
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
            int i3 = ((nh7) arrayList.get(i)).f;
            nh7 nh7Var = (nh7) arrayList.get(i);
            i2 += ((nh7Var.N && nh7Var.h()) ? nh7Var.J : nh7Var.w) + i3 + ((nh7) arrayList.get(i)).h;
            i++;
        }
    }

    public final int c(kg2 kg2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                return i2;
            }
            i2 += ((nh7) arrayList.get(i)).l(kg2Var) + ((nh7) arrayList.get(i)).f + ((nh7) arrayList.get(i)).h;
            i++;
        }
    }
}
