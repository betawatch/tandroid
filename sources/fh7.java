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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fh7 {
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

    /* JADX WARN: Can't wrap try/catch for region: R(15:217|(3:218|219|220)|221|(1:223)(11:253|(1:255)|225|226|227|(1:229)(1:250)|230|231|(1:249)(1:235)|(5:238|239|(1:244)|241|242)|243)|224|225|226|227|(0)(0)|230|231|(1:233)|249|(1:248)(5:238|239|(0)|241|242)|243) */
    /* JADX WARN: Can't wrap try/catch for region: R(46:123|(1:125)|126|(1:128)(1:372)|129|(1:131)(1:371)|132|(1:134)|135|(1:370)(2:138|(35:140|141|(4:143|(1:(2:146|147))(1:343)|342|147)(2:344|(1:(5:347|(1:349)(1:355)|350|(1:352)(1:354)|353)(7:356|(1:358)(1:368)|359|(1:361)(1:367)|362|(1:364)(1:366)|365)))|148|(2:150|(1:152)(2:337|(1:339)(1:340)))(1:341)|153|(1:155)(1:(1:335)(28:336|157|(3:159|(1:317)(3:165|(1:167)(1:316)|168)|169)(4:318|(1:320)(6:321|322|323|(1:330)(1:327)|328|329)|283|284)|170|(1:176)|177|178|179|(1:183)|184|185|186|187|188|(1:190)|191|(1:193)|194|(3:196|(8:198|199|200|201|202|203|205|206)|212)|213|(6:215|(17:217|218|219|220|221|(1:223)(11:253|(1:255)|225|226|227|(1:229)(1:250)|230|231|(1:249)(1:235)|(5:238|239|(1:244)|241|242)|243)|224|225|226|227|(0)(0)|230|231|(1:233)|249|(1:248)(5:238|239|(0)|241|242)|243)|258|259|(1:(1:262))(2:(1:293)|294)|263)(3:295|(5:297|(1:299)(1:306)|300|(1:302)(1:305)|303)(1:307)|304)|264|(1:266)(2:285|(3:287|(1:289)(1:291)|290))|267|(5:273|(1:275)(4:279|(1:281)|277|278)|276|277|278)|282|283|284))|156|157|(0)(0)|170|(3:172|174|176)|177|178|179|(2:181|183)|184|185|186|187|188|(0)|191|(0)|194|(0)|213|(0)(0)|264|(0)(0)|267|(7:269|271|273|(0)(0)|276|277|278)|282|283|284))|369|141|(0)(0)|148|(0)(0)|153|(0)(0)|156|157|(0)(0)|170|(0)|177|178|179|(0)|184|185|186|187|188|(0)|191|(0)|194|(0)|213|(0)(0)|264|(0)(0)|267|(0)|282|283|284|121) */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x055f, code lost:
    
        r4 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x04d0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x04d1, code lost:
    
        lk4.g(r0, true);
        r0 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x04b9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x04ba, code lost:
    
        if (r6 == 0) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x04bc, code lost:
    
        r34.e = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x04c0, code lost:
    
        lk4.g(r0, true);
        r13 = 0.0f;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fh7(hh7 hh7Var, CharSequence charSequence, TextPaint textPaint, int i) {
        boolean z;
        boolean z2;
        int i2;
        int M;
        StaticLayout t5;
        boolean z3;
        float f;
        int i3;
        int M2;
        boolean z4;
        ArrayList arrayList;
        boolean z5;
        int i4;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        ArrayList arrayList2;
        TextPaint textPaint2;
        int i5;
        int c;
        boolean z10;
        CharSequence charSequence2;
        float f2;
        int i6;
        StaticLayout staticLayout;
        int lineCount;
        int i7;
        int ceil;
        int i8;
        int i9;
        int max;
        int c2;
        float f3;
        float f4;
        int i10;
        float f5;
        int i11;
        int c3;
        CharSequence charSequence3;
        float lineLeft;
        int i12;
        StaticLayout staticLayout2;
        int i13;
        boolean z11;
        TLRPC.Message message;
        hh7 hh7Var2 = hh7Var;
        CharSequence charSequence4 = charSequence;
        this.a = charSequence4;
        this.c = 0;
        boolean z12 = (hh7Var2 == null || (message = hh7Var2.k) == null || !message.noforwards) ? false : true;
        if (hh7Var2 != null && !z12) {
            z12 = wp7.w1(hh7Var2.K1).I2(hh7.E0(hh7Var2.k));
        }
        boolean z13 = z12;
        boolean z14 = hh7Var2 != null && pwa.B0 && !hh7Var2.a4() && textPaint == fqd.i2;
        float M3 = (hh7Var2 == null || !pwa.B0 || hh7Var2.a4()) ? 0.0f : an.M(1.0f);
        boolean z15 = charSequence4 instanceof Spanned;
        this.g = z15 && ((qo2[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), qo2.class)).length > 0;
        this.j = z15 && ((fi9[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), fi9.class)).length > 0;
        this.l = false;
        this.i = false;
        if (z15) {
            Spanned spanned = (Spanned) charSequence4;
            gi9[] gi9VarArr = (gi9[]) spanned.getSpans(0, spanned.length(), gi9.class);
            for (gi9 gi9Var : gi9VarArr) {
                gi9Var.b = false;
            }
            z2 = gi9VarArr.length == 1 && spanned.getSpanStart(gi9VarArr[0]) == 0 && spanned.getSpanEnd(gi9VarArr[0]) == spanned.length();
            this.l = z2;
            qo2[] qo2VarArr = (qo2[]) spanned.getSpans(0, spanned.length(), qo2.class);
            z = qo2VarArr.length == 1 && spanned.getSpanStart(qo2VarArr[0]) == 0 && spanned.getSpanEnd(qo2VarArr[0]) == spanned.length();
            this.i = z;
        } else {
            z = false;
            z2 = false;
        }
        try {
            if (z2) {
                M = an.M(32.0f);
            } else {
                if (!z) {
                    i2 = i;
                    t5 = hh7.t5(charSequence4, textPaint, i2, 1.0f, M3, false, Layout.Alignment.ALIGN_NORMAL, hh7Var2 == null && hh7Var2.f5());
                    if (hh7Var2 != null && hh7Var2.k2) {
                        i13 = hh7Var2.D == 0 ? hh7Var2.J2() ? 7 : 12 : 22;
                        i13 = hh7Var2.l5() ? i13 - 8 : i13;
                        if (t5.getLineCount() > i13) {
                            String M0 = oo6.M0(2131745935, null);
                            f = 0.0f;
                            boolean z16 = true;
                            z3 = z13;
                            int ceil2 = (int) Math.ceil(textPaint.measureText("… ".concat(M0)) + an.M(1.0f));
                            int i14 = 0;
                            float f6 = 0.0f;
                            while (true) {
                                z11 = z16;
                                if (i14 >= i13) {
                                    break;
                                }
                                f6 = Math.max(f6, t5.getLineRight(i14));
                                i14++;
                                z16 = z11;
                            }
                            int i15 = i13 - 1;
                            int lineStart = t5.getLineStart(i15);
                            int lineEnd = t5.getLineEnd(i15) - 1;
                            while (lineEnd >= lineStart && t5.getPrimaryHorizontal(lineEnd) >= f6 - ceil2) {
                                lineEnd--;
                            }
                            while (lineEnd >= lineStart && !Character.isWhitespace(charSequence4.charAt(lineEnd))) {
                                lineEnd--;
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(charSequence4.subSequence(0, lineEnd)).append((CharSequence) "… ").append((CharSequence) M0);
                            append.setSpan(new xz4((byte) 3), append.length() - M0.length(), append.length(), 33);
                            try {
                                t5 = hh7.u5(append, textPaint, i2, M3, false);
                                charSequence4 = append;
                                if (this.l) {
                                    M2 = an.M(32.0f);
                                } else {
                                    if (!this.i) {
                                        i3 = i2;
                                        int lineCount2 = t5.getLineCount();
                                        z4 = Build.VERSION.SDK_INT < 24;
                                        int ceil3 = !z4 ? 1 : (int) Math.ceil(lineCount2 / 10.0f);
                                        arrayList = new ArrayList();
                                        if (!(charSequence4 instanceof Spanned) && (this.j || this.g)) {
                                            hh7.S((Spanned) charSequence4, arrayList);
                                        } else {
                                            if (!z4 || ceil3 == 1) {
                                                z5 = false;
                                                arrayList.add(new gh7(0, t5.getText().length()));
                                                int size = arrayList.size();
                                                this.h = z5;
                                                this.k = z5;
                                                this.l = z5;
                                                StaticLayout staticLayout3 = t5;
                                                i4 = 0;
                                                while (i4 < arrayList.size()) {
                                                    eh7 eh7Var = new eh7();
                                                    gh7 gh7Var = (gh7) arrayList.get(i4);
                                                    boolean z17 = gh7Var.d;
                                                    String str = gh7Var.f;
                                                    int i16 = gh7Var.a;
                                                    StaticLayout staticLayout4 = staticLayout3;
                                                    int i17 = gh7Var.b;
                                                    eh7Var.L = z17;
                                                    eh7Var.M = gh7Var.c;
                                                    boolean z18 = gh7Var.e;
                                                    eh7Var.N = z18;
                                                    if (z18) {
                                                        eh7Var.I = hh7Var2;
                                                    }
                                                    eh7Var.c = i4;
                                                    eh7Var.a = i4 == 0;
                                                    boolean z19 = i4 == arrayList.size() - 1;
                                                    eh7Var.b = z19;
                                                    if (z19) {
                                                        this.k = eh7Var.M;
                                                        this.h = eh7Var.L;
                                                    }
                                                    boolean z20 = eh7Var.a;
                                                    if (z20 && z19) {
                                                        z6 = z19;
                                                        if (eh7Var.M) {
                                                            z7 = true;
                                                            this.l = z7;
                                                            float f7 = 8.0f;
                                                            if (eh7Var.M) {
                                                                z8 = z3;
                                                                if (eh7Var.L) {
                                                                    if (z14) {
                                                                        eh7Var.p(str, z8);
                                                                        eh7Var.f = eh7Var.i() + (eh7Var.a ? 0 : an.M(8.0f));
                                                                        eh7Var.h = an.M(12.0f) + (eh7Var.b ? 0 : an.M(8.0f));
                                                                    } else {
                                                                        eh7Var.o(i17 - i16, str, z8);
                                                                        eh7Var.f = an.M(4.0f) + eh7Var.Q + (eh7Var.a ? 0 : an.M(5.0f));
                                                                        eh7Var.h = an.M(4.0f) + (eh7Var.b ? 0 : an.M(7.0f)) + (eh7Var.R ? an.M(38.0f) : 0);
                                                                    }
                                                                }
                                                            } else {
                                                                if (!z20) {
                                                                    f7 = 6.0f;
                                                                } else if (z6) {
                                                                    int M4 = an.M(6.0f);
                                                                    eh7Var.h = M4;
                                                                    eh7Var.f = M4;
                                                                    z8 = z3;
                                                                }
                                                                eh7Var.f = an.M(f7);
                                                                eh7Var.h = an.M(7.0f);
                                                                z8 = z3;
                                                            }
                                                            z9 = eh7Var.L;
                                                            if (z9) {
                                                                arrayList2 = arrayList;
                                                                textPaint2 = textPaint;
                                                            } else {
                                                                int i18 = i17 - i16;
                                                                arrayList2 = arrayList;
                                                                textPaint2 = i18 > 220 ? fqd.l2 : i18 > 80 ? fqd.k2 : fqd.j2;
                                                            }
                                                            if (!eh7Var.M) {
                                                                c = an.M(32.0f);
                                                            } else if (z9) {
                                                                c = eh7Var.c();
                                                            } else {
                                                                i5 = i3;
                                                                boolean z21 = z14;
                                                                if (size == 1) {
                                                                    z10 = z8;
                                                                    if (eh7Var.L && !eh7Var.M && (staticLayout4.getText() instanceof Spannable)) {
                                                                        SpannableString b = !TextUtils.isEmpty(str) ? to2.b(charSequence4.subSequence(i16, i17).toString(), str) : new SpannableString(charSequence4.subSequence(i16, i17));
                                                                        eh7Var.s = i5;
                                                                        i12 = 0;
                                                                        staticLayout2 = hh7.u5(b, textPaint2, i5, M3, false);
                                                                        i2 = i5;
                                                                    } else {
                                                                        i12 = 0;
                                                                        eh7Var.s = i2;
                                                                        staticLayout2 = staticLayout4;
                                                                    }
                                                                    eh7Var.e = staticLayout2;
                                                                    eh7Var.n = i12;
                                                                    eh7Var.r = staticLayout2.getText().length();
                                                                    eh7Var.w = staticLayout2.getHeight();
                                                                    eh7Var.J = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, eh7Var.w);
                                                                    staticLayout = staticLayout2;
                                                                } else {
                                                                    z10 = z8;
                                                                    if (i17 < i16) {
                                                                        charSequence2 = charSequence4;
                                                                        f2 = M3;
                                                                        i6 = i3;
                                                                        z3 = z10;
                                                                    } else {
                                                                        eh7Var.n = i16;
                                                                        eh7Var.r = i17;
                                                                        try {
                                                                            SpannableString valueOf = (!eh7Var.L || eh7Var.M) ? SpannableString.valueOf(charSequence4.subSequence(i16, i17)) : to2.b(charSequence4.subSequence(i16, i17).toString(), str);
                                                                            eh7Var.s = i5;
                                                                            StaticLayout u5 = hh7.u5(valueOf, textPaint2, i5, M3, false);
                                                                            eh7Var.e = u5;
                                                                            eh7Var.w = u5.getHeight();
                                                                            eh7Var.J = (int) Math.min(textPaint.getTextSize() * 1.4f * 3.0f, eh7Var.w);
                                                                            staticLayout = staticLayout4;
                                                                        } catch (Exception e) {
                                                                            charSequence2 = charSequence4;
                                                                            f2 = M3;
                                                                            i6 = i3;
                                                                            z3 = z10;
                                                                            lk4.g(e, true);
                                                                        }
                                                                    }
                                                                    staticLayout3 = staticLayout4;
                                                                    i4++;
                                                                    i3 = i6;
                                                                    arrayList = arrayList2;
                                                                    z14 = z21;
                                                                    charSequence4 = charSequence2;
                                                                    M3 = f2;
                                                                }
                                                                if (eh7Var.L && (eh7Var.e.getText() instanceof Spannable) && TextUtils.isEmpty(str)) {
                                                                    to2.c((Spannable) eh7Var.e.getText(), 0, eh7Var.e.getText().length(), str);
                                                                }
                                                                this.f.add(eh7Var);
                                                                lineCount = eh7Var.e.getLineCount();
                                                                lineLeft = eh7Var.e.getLineLeft(lineCount - 1);
                                                                if (i4 == 0 && lineLeft >= f) {
                                                                    this.e = lineLeft;
                                                                }
                                                                float f8 = lineLeft;
                                                                float f9 = eh7Var.e.getLineWidth(lineCount - 1);
                                                                staticLayout4 = staticLayout;
                                                                int ceil4 = (int) Math.ceil(f9);
                                                                ceil4 = ceil4 > i3 + 80 ? i3 : ceil4;
                                                                i7 = size - 1;
                                                                if (i4 == i7) {
                                                                    this.b = ceil4;
                                                                }
                                                                float f10 = ceil4;
                                                                z3 = z10;
                                                                ceil = (int) Math.ceil(Math.max(0.0f, f8) + f10);
                                                                if (eh7Var.M) {
                                                                    eh7Var.H = 0.0f;
                                                                    int i19 = 0;
                                                                    while (i19 < lineCount) {
                                                                        int i20 = ceil4;
                                                                        try {
                                                                            charSequence3 = charSequence4;
                                                                            try {
                                                                                eh7Var.H = Math.max(eh7Var.H, eh7Var.e.getLineRight(i19));
                                                                            } catch (Exception unused) {
                                                                                eh7Var.H = this.c;
                                                                                i19++;
                                                                                ceil4 = i20;
                                                                                charSequence4 = charSequence3;
                                                                            }
                                                                        } catch (Exception unused2) {
                                                                            charSequence3 = charSequence4;
                                                                        }
                                                                        i19++;
                                                                        ceil4 = i20;
                                                                        charSequence4 = charSequence3;
                                                                    }
                                                                }
                                                                int i21 = ceil4;
                                                                charSequence2 = charSequence4;
                                                                if (lineCount > 1) {
                                                                    int i22 = ceil;
                                                                    int i23 = i21;
                                                                    int i24 = 0;
                                                                    float f11 = 0.0f;
                                                                    float f12 = 0.0f;
                                                                    boolean z22 = false;
                                                                    while (i24 < lineCount) {
                                                                        int i25 = lineCount;
                                                                        try {
                                                                            f3 = eh7Var.e.getLineWidth(i24);
                                                                        } catch (Exception unused3) {
                                                                            f3 = 0.0f;
                                                                        }
                                                                        if (eh7Var.M) {
                                                                            c3 = an.M(32.0f);
                                                                        } else {
                                                                            c3 = eh7Var.L ? eh7Var.c() : c3;
                                                                            float f13 = eh7Var.e.getLineLeft(i24);
                                                                            float f14 = f13;
                                                                            if (f3 <= i3 + 20) {
                                                                                f4 = i3;
                                                                                i10 = i2;
                                                                                f5 = 0.0f;
                                                                            } else {
                                                                                f4 = f3;
                                                                                i10 = i2;
                                                                                f5 = f14;
                                                                            }
                                                                            float f15 = M3;
                                                                            if (f5 <= 0.0f || eh7Var.e.getParagraphDirection(i24) == -1) {
                                                                                this.e = Math.min(this.e, f5);
                                                                                i11 = 1;
                                                                                eh7Var.x = (byte) (eh7Var.x | 1);
                                                                                this.d = true;
                                                                            } else {
                                                                                eh7Var.x = (byte) (eh7Var.x | 2);
                                                                                i11 = 1;
                                                                            }
                                                                            if (!z22 && f5 == 0.0f) {
                                                                                try {
                                                                                    if (eh7Var.e.getParagraphDirection(i24) != i11) {
                                                                                    }
                                                                                } catch (Exception unused4) {
                                                                                }
                                                                                z22 = true;
                                                                            }
                                                                            f11 = Math.max(f11, f4);
                                                                            float f16 = f5 + f4;
                                                                            f12 = Math.max(f12, f16);
                                                                            i23 = Math.max(i23, (int) Math.ceil(f4));
                                                                            i22 = Math.max(i22, (int) Math.ceil(f16));
                                                                            i24++;
                                                                            i3 = i3;
                                                                            lineCount = i25;
                                                                            i2 = i10;
                                                                            M3 = f15;
                                                                        }
                                                                        f3 += c3;
                                                                        float f132 = eh7Var.e.getLineLeft(i24);
                                                                        float f142 = f132;
                                                                        if (f3 <= i3 + 20) {
                                                                        }
                                                                        float f152 = M3;
                                                                        if (f5 <= 0.0f) {
                                                                        }
                                                                        this.e = Math.min(this.e, f5);
                                                                        i11 = 1;
                                                                        eh7Var.x = (byte) (eh7Var.x | 1);
                                                                        this.d = true;
                                                                        if (!z22) {
                                                                            if (eh7Var.e.getParagraphDirection(i24) != i11) {
                                                                            }
                                                                            z22 = true;
                                                                        }
                                                                        f11 = Math.max(f11, f4);
                                                                        float f162 = f5 + f4;
                                                                        f12 = Math.max(f12, f162);
                                                                        i23 = Math.max(i23, (int) Math.ceil(f4));
                                                                        i22 = Math.max(i22, (int) Math.ceil(f162));
                                                                        i24++;
                                                                        i3 = i3;
                                                                        lineCount = i25;
                                                                        i2 = i10;
                                                                        M3 = f152;
                                                                    }
                                                                    i8 = i2;
                                                                    f2 = M3;
                                                                    int i26 = i3;
                                                                    if (!z22) {
                                                                        if (i4 == i7) {
                                                                            this.b = i23;
                                                                        }
                                                                        f12 = f11;
                                                                    } else if (i4 == i7) {
                                                                        this.b = ceil;
                                                                    }
                                                                    max = Math.max(this.c, (int) Math.ceil(f12));
                                                                    this.c = max;
                                                                    i6 = i26;
                                                                    ceil = i22;
                                                                    f = 0.0f;
                                                                } else {
                                                                    i8 = i2;
                                                                    f2 = M3;
                                                                    int i27 = i3;
                                                                    f = 0.0f;
                                                                    if (f8 > 0.0f) {
                                                                        float min = Math.min(this.e, f8);
                                                                        this.e = min;
                                                                        i9 = min == 0.0f ? (int) (f10 + f8) : i21;
                                                                        this.d = size != 1;
                                                                        eh7Var.x = (byte) (eh7Var.x | 1);
                                                                    } else {
                                                                        eh7Var.x = (byte) (eh7Var.x | 2);
                                                                        i9 = i21;
                                                                    }
                                                                    i6 = i27;
                                                                    max = Math.max(this.c, Math.min(i6, i9));
                                                                    this.c = max;
                                                                }
                                                                if (eh7Var.Y) {
                                                                    this.c = Math.max(max, i6);
                                                                } else {
                                                                    vmd vmdVar = eh7Var.P;
                                                                    if (vmdVar != null) {
                                                                        this.c = (int) Math.max(max, Math.min(vmdVar.c + an.M(15.0f), eh7Var.e == null ? f : r4.getWidth()));
                                                                    }
                                                                }
                                                                hh7Var2 = hh7Var;
                                                                if (hh7Var != null && !hh7Var2.N0 && !hh7Var2.L2) {
                                                                    if (eh7Var.M) {
                                                                        c2 = eh7Var.L ? eh7Var.c() : c2;
                                                                        s7b.b(null, eh7Var.e, -1, ceil, null, eh7Var.y);
                                                                    } else {
                                                                        c2 = an.M(32.0f);
                                                                    }
                                                                    ceil -= c2;
                                                                    s7b.b(null, eh7Var.e, -1, ceil, null, eh7Var.y);
                                                                }
                                                                i2 = i8;
                                                                staticLayout3 = staticLayout4;
                                                                i4++;
                                                                i3 = i6;
                                                                arrayList = arrayList2;
                                                                z14 = z21;
                                                                charSequence4 = charSequence2;
                                                                M3 = f2;
                                                            }
                                                            i5 = i3 - c;
                                                            boolean z212 = z14;
                                                            if (size == 1) {
                                                            }
                                                            if (eh7Var.L) {
                                                                to2.c((Spannable) eh7Var.e.getText(), 0, eh7Var.e.getText().length(), str);
                                                            }
                                                            this.f.add(eh7Var);
                                                            lineCount = eh7Var.e.getLineCount();
                                                            lineLeft = eh7Var.e.getLineLeft(lineCount - 1);
                                                            if (i4 == 0) {
                                                                this.e = lineLeft;
                                                            }
                                                            float f82 = lineLeft;
                                                            float f92 = eh7Var.e.getLineWidth(lineCount - 1);
                                                            staticLayout4 = staticLayout;
                                                            int ceil42 = (int) Math.ceil(f92);
                                                            if (ceil42 > i3 + 80) {
                                                            }
                                                            i7 = size - 1;
                                                            if (i4 == i7) {
                                                            }
                                                            float f102 = ceil42;
                                                            z3 = z10;
                                                            ceil = (int) Math.ceil(Math.max(0.0f, f82) + f102);
                                                            if (eh7Var.M) {
                                                            }
                                                            int i212 = ceil42;
                                                            charSequence2 = charSequence4;
                                                            if (lineCount > 1) {
                                                            }
                                                            if (eh7Var.Y) {
                                                            }
                                                            hh7Var2 = hh7Var;
                                                            if (hh7Var != null) {
                                                                if (eh7Var.M) {
                                                                }
                                                                ceil -= c2;
                                                                s7b.b(null, eh7Var.e, -1, ceil, null, eh7Var.y);
                                                            }
                                                            i2 = i8;
                                                            staticLayout3 = staticLayout4;
                                                            i4++;
                                                            i3 = i6;
                                                            arrayList = arrayList2;
                                                            z14 = z212;
                                                            charSequence4 = charSequence2;
                                                            M3 = f2;
                                                        }
                                                    } else {
                                                        z6 = z19;
                                                    }
                                                    z7 = false;
                                                    this.l = z7;
                                                    float f72 = 8.0f;
                                                    if (eh7Var.M) {
                                                    }
                                                    z9 = eh7Var.L;
                                                    if (z9) {
                                                    }
                                                    if (!eh7Var.M) {
                                                    }
                                                    i5 = i3 - c;
                                                    boolean z2122 = z14;
                                                    if (size == 1) {
                                                    }
                                                    if (eh7Var.L) {
                                                    }
                                                    this.f.add(eh7Var);
                                                    lineCount = eh7Var.e.getLineCount();
                                                    lineLeft = eh7Var.e.getLineLeft(lineCount - 1);
                                                    if (i4 == 0) {
                                                    }
                                                    float f822 = lineLeft;
                                                    float f922 = eh7Var.e.getLineWidth(lineCount - 1);
                                                    staticLayout4 = staticLayout;
                                                    int ceil422 = (int) Math.ceil(f922);
                                                    if (ceil422 > i3 + 80) {
                                                    }
                                                    i7 = size - 1;
                                                    if (i4 == i7) {
                                                    }
                                                    float f1022 = ceil422;
                                                    z3 = z10;
                                                    ceil = (int) Math.ceil(Math.max(0.0f, f822) + f1022);
                                                    if (eh7Var.M) {
                                                    }
                                                    int i2122 = ceil422;
                                                    charSequence2 = charSequence4;
                                                    if (lineCount > 1) {
                                                    }
                                                    if (eh7Var.Y) {
                                                    }
                                                    hh7Var2 = hh7Var;
                                                    if (hh7Var != null) {
                                                    }
                                                    i2 = i8;
                                                    staticLayout3 = staticLayout4;
                                                    i4++;
                                                    i3 = i6;
                                                    arrayList = arrayList2;
                                                    z14 = z2122;
                                                    charSequence4 = charSequence2;
                                                    M3 = f2;
                                                }
                                                return;
                                            }
                                            int i28 = 0;
                                            int i29 = 0;
                                            while (i28 < ceil3) {
                                                int min2 = Math.min(10, lineCount2 - i29);
                                                int lineStart2 = t5.getLineStart(i29);
                                                int i30 = min2 + i29;
                                                int i31 = lineCount2;
                                                int lineEnd2 = t5.getLineEnd(i30 - 1);
                                                if (lineEnd2 >= lineStart2) {
                                                    arrayList.add(new gh7(lineStart2, lineEnd2));
                                                    i29 = i30;
                                                }
                                                i28++;
                                                lineCount2 = i31;
                                            }
                                        }
                                        z5 = false;
                                        int size2 = arrayList.size();
                                        this.h = z5;
                                        this.k = z5;
                                        this.l = z5;
                                        StaticLayout staticLayout32 = t5;
                                        i4 = 0;
                                        while (i4 < arrayList.size()) {
                                        }
                                        return;
                                    }
                                    M2 = an.M(15.0f);
                                }
                                i3 = M2 + i2;
                                int lineCount22 = t5.getLineCount();
                                if (Build.VERSION.SDK_INT < 24) {
                                }
                                if (!z4) {
                                }
                                arrayList = new ArrayList();
                                if (!(charSequence4 instanceof Spanned)) {
                                }
                                if (z4) {
                                }
                                z5 = false;
                                arrayList.add(new gh7(0, t5.getText().length()));
                                int size22 = arrayList.size();
                                this.h = z5;
                                this.k = z5;
                                this.l = z5;
                                StaticLayout staticLayout322 = t5;
                                i4 = 0;
                                while (i4 < arrayList.size()) {
                                }
                                return;
                            } catch (Exception e2) {
                                lk4.g(e2, z11);
                                return;
                            }
                        }
                    }
                    z3 = z13;
                    f = 0.0f;
                    if (this.l) {
                    }
                    i3 = M2 + i2;
                    int lineCount222 = t5.getLineCount();
                    if (Build.VERSION.SDK_INT < 24) {
                    }
                    if (!z4) {
                    }
                    arrayList = new ArrayList();
                    if (!(charSequence4 instanceof Spanned)) {
                    }
                    if (z4) {
                    }
                    z5 = false;
                    arrayList.add(new gh7(0, t5.getText().length()));
                    int size222 = arrayList.size();
                    this.h = z5;
                    this.k = z5;
                    this.l = z5;
                    StaticLayout staticLayout3222 = t5;
                    i4 = 0;
                    while (i4 < arrayList.size()) {
                    }
                    return;
                }
                M = an.M(15.0f);
            }
            t5 = hh7.t5(charSequence4, textPaint, i2, 1.0f, M3, false, Layout.Alignment.ALIGN_NORMAL, hh7Var2 == null && hh7Var2.f5());
            if (hh7Var2 != null) {
                if (hh7Var2.D == 0) {
                }
                if (hh7Var2.l5()) {
                }
                if (t5.getLineCount() > i13) {
                }
            }
            z3 = z13;
            f = 0.0f;
            if (this.l) {
            }
            i3 = M2 + i2;
            int lineCount2222 = t5.getLineCount();
            if (Build.VERSION.SDK_INT < 24) {
            }
            if (!z4) {
            }
            arrayList = new ArrayList();
            if (!(charSequence4 instanceof Spanned)) {
            }
            if (z4) {
            }
            z5 = false;
            arrayList.add(new gh7(0, t5.getText().length()));
            int size2222 = arrayList.size();
            this.h = z5;
            this.k = z5;
            this.l = z5;
            StaticLayout staticLayout32222 = t5;
            i4 = 0;
            while (i4 < arrayList.size()) {
            }
            return;
        } catch (Exception e3) {
            lk4.g(e3, true);
            return;
        }
        i2 = i - M;
    }

    public final void a(fh7 fh7Var) {
        if (fh7Var == null) {
            return;
        }
        ArrayList arrayList = fh7Var.f;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i >= Math.min(arrayList2.size(), arrayList.size())) {
                return;
            }
            ((eh7) arrayList2.get(i)).K = ((eh7) arrayList.get(i)).K;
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
            int i3 = ((eh7) arrayList.get(i)).f;
            eh7 eh7Var = (eh7) arrayList.get(i);
            i2 += ((eh7Var.N && eh7Var.h()) ? eh7Var.J : eh7Var.w) + i3 + ((eh7) arrayList.get(i)).h;
            i++;
        }
    }

    public final int c(cg2 cg2Var) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                return i2;
            }
            i2 += ((eh7) arrayList.get(i)).l(cg2Var) + ((eh7) arrayList.get(i)).f + ((eh7) arrayList.get(i)).h;
            i++;
        }
    }
}
