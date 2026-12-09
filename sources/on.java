// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class on extends Drawable {
    public final TextPaint a;
    public TextPaint b;
    public StaticLayout c;
    public CharSequence d;
    public final ArrayList e;
    public final ArrayList f;
    private final Path g;
    public final RectF h;
    public final short i;
    public final byte j;
    public final short k;
    public final float l;
    public final float m;
    public final t63 n;
    public int o;

    public on() {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new Path();
        this.h = new RectF();
        this.i = (short) 260;
        this.j = (byte) 14;
        this.k = (short) 300;
        this.l = 0.18f;
        this.m = 0.18f;
        this.n = t63.h;
        this.o = dv7.d4;
        textPaint.setTextSize(bm.M(16.0f));
    }

    public final void a(ArrayList arrayList, StaticLayout staticLayout, CharSequence charSequence, int i, int i2, Class cls, boolean z) {
        int lineForOffset = staticLayout.getLineForOffset(i);
        int lineForOffset2 = staticLayout.getLineForOffset(Math.max(i, i2 - 1));
        for (int i3 = lineForOffset; i3 <= lineForOffset2; i3++) {
            int max = Math.max(i, staticLayout.getLineStart(i3));
            int min = Math.min(i2, staticLayout.getLineEnd(i3));
            if (min > max) {
                this.g.reset();
                staticLayout.getSelectionPath(max, min, this.g);
                Path path = this.g;
                RectF rectF = this.h;
                path.computeBounds(rectF, true);
                if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                    float primaryHorizontal = staticLayout.getPrimaryHorizontal(max);
                    float lineRight = min >= staticLayout.getLineEnd(i3) ? staticLayout.getLineRight(i3) : staticLayout.getPrimaryHorizontal(min);
                    rectF.set(Math.min(primaryHorizontal, lineRight), staticLayout.getLineTop(i3), Math.max(primaryHorizontal, lineRight), staticLayout.getLineBottom(i3));
                }
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    arrayList.add(new nn(charSequence.subSequence(max, min).toString(), cls, i3, max, min, new RectF((float) Math.floor(rectF.left), staticLayout.getLineTop(i3), (float) Math.ceil(rectF.right), staticLayout.getLineBottom(i3)), z));
                }
            }
        }
    }

    public final void b(Canvas canvas, StaticLayout staticLayout, RectF rectF, int i, float f, float f2, float f3, float f4, boolean z) {
        int max = Math.max(0, Math.min(dv7.d4, Math.round(this.o * f4)));
        if (max <= 0) {
            return;
        }
        float f5 = f - (rectF.left + 0.0f);
        float f6 = rectF.top;
        float f7 = f2 - f6;
        if (i == 0) {
            f6 -= bm.M(4.0f);
        }
        int lineCount = staticLayout.getLineCount() - 1;
        float f8 = rectF.bottom;
        if (i == lineCount) {
            f8 += bm.M(4.0f);
        }
        canvas.save();
        canvas.translate(f5, f7);
        if (f3 != 1.0f) {
            canvas.scale(f3, f3, rectF.centerX() + 0.0f, rectF.centerY());
        }
        canvas.translate(0.0f, 0.0f);
        canvas.clipRect(rectF.left, f6, rectF.right, f8);
        if (max >= 255) {
            staticLayout.draw(canvas);
        } else if (z) {
            int saveLayerAlpha = canvas.saveLayerAlpha(rectF.left, f6, rectF.right, f8, max, 31);
            staticLayout.draw(canvas);
            canvas.restoreToCount(saveLayerAlpha);
        } else {
            TextPaint paint = staticLayout.getPaint();
            int alpha = paint.getAlpha();
            paint.setAlpha((max * alpha) / dv7.d4);
            staticLayout.draw(canvas);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }

    public final float c(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        t63 t63Var = this.n;
        return t63Var == null ? f : t63Var.getInterpolation(f);
    }

    public final boolean d() {
        if (!this.f.isEmpty()) {
            return true;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((nn) arrayList.get(i)).a(uptimeMillis)) {
                return true;
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e8  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        ArrayList arrayList;
        float f;
        int i;
        int i2;
        float f2;
        float f3;
        float f4;
        int i3;
        nn nnVar;
        nn nnVar2;
        float f5;
        int i4;
        ArrayList arrayList2;
        int i5;
        on onVar = this;
        Canvas canvas2 = canvas;
        if (onVar.c != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int lineCount = onVar.c.getLineCount();
            int i6 = 0;
            boolean z = false;
            while (true) {
                arrayList = onVar.e;
                if (i6 >= arrayList.size()) {
                    break;
                }
                nn nnVar3 = (nn) arrayList.get(i6);
                if (nnVar3.a(uptimeMillis)) {
                    int i7 = nnVar3.c;
                    if (i7 < lineCount) {
                        lineCount = i7;
                    }
                    z = true;
                }
                i6++;
            }
            int i8 = dv7.d4;
            ArrayList arrayList3 = onVar.f;
            float f6 = 0.0f;
            if (!z && arrayList3.isEmpty()) {
                StaticLayout staticLayout = onVar.c;
                int i9 = onVar.o;
                if (i9 > 0) {
                    canvas2.save();
                    canvas2.translate(0.0f, 0.0f);
                    if (i9 >= 255) {
                        staticLayout.draw(canvas2);
                    } else {
                        TextPaint paint = staticLayout.getPaint();
                        int alpha = paint.getAlpha();
                        paint.setAlpha((i9 * alpha) / dv7.d4);
                        staticLayout.draw(canvas2);
                        paint.setAlpha(alpha);
                    }
                    canvas2.restore();
                    return;
                }
                return;
            }
            int size = arrayList3.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                mn mnVar = (mn) arrayList3.get(size);
                long j = mnVar.j;
                int i10 = lineCount;
                long j2 = mnVar.k;
                if (uptimeMillis >= j + j2) {
                    arrayList3.remove(size);
                } else {
                    float c = onVar.c(j2 > 0 ? j07.w(uptimeMillis - j, j2, 1.0f, f6) : 1.0f);
                    float f7 = (1.0f - c) * mnVar.h;
                    if (f7 > 0.005f) {
                        float U1 = bm.U1(mnVar.f, mnVar.g, c);
                        float U12 = bm.U1(mnVar.i, 1.0f - onVar.m, c);
                        f = Math.abs(1.0f - U12) >= 0.001f ? U12 : 1.0f;
                        StaticLayout staticLayout2 = mnVar.a;
                        ArrayList arrayList4 = arrayList3;
                        RectF rectF = mnVar.c;
                        f5 = f6;
                        int i11 = mnVar.b;
                        i4 = size;
                        float f8 = mnVar.e;
                        boolean z2 = mnVar.d;
                        arrayList2 = arrayList4;
                        i5 = dv7.d4;
                        onVar.b(canvas2, staticLayout2, rectF, i11, f8, U1, f, f7, z2);
                        size = i4 - 1;
                        i8 = i5;
                        f6 = f5;
                        lineCount = i10;
                        arrayList3 = arrayList2;
                    }
                }
                i5 = i8;
                arrayList2 = arrayList3;
                f5 = f6;
                i4 = size;
                size = i4 - 1;
                i8 = i5;
                f6 = f5;
                lineCount = i10;
                arrayList3 = arrayList2;
            }
            int i12 = i8;
            ArrayList arrayList5 = arrayList3;
            int i13 = lineCount;
            float f9 = f6;
            if (i13 > 0) {
                i = i13;
                int min = Math.min(i, onVar.c.getLineCount()) - 1;
                canvas2.save();
                canvas2.translate(f9, f9);
                int lineCount2 = onVar.c.getLineCount() - 1;
                StaticLayout staticLayout3 = onVar.c;
                canvas2.clipRect(-bm.M(4.0f), -bm.M(4.0f), bm.M(4.0f) + onVar.c.getWidth(), min == lineCount2 ? bm.M(4.0f) + staticLayout3.getHeight() : staticLayout3.getLineBottom(min));
                StaticLayout staticLayout4 = onVar.c;
                int i14 = onVar.o;
                if (i14 >= i12) {
                    staticLayout4.draw(canvas2);
                } else {
                    TextPaint paint2 = staticLayout4.getPaint();
                    int alpha2 = paint2.getAlpha();
                    paint2.setAlpha((i14 * alpha2) / i12);
                    staticLayout4.draw(canvas2);
                    paint2.setAlpha(alpha2);
                }
                canvas2.restore();
            } else {
                i = i13;
            }
            int i15 = 0;
            while (i15 < arrayList.size()) {
                nn nnVar4 = (nn) arrayList.get(i15);
                int i16 = nnVar4.c;
                RectF rectF2 = nnVar4.f;
                if (i16 < i) {
                    i2 = i;
                    f3 = f;
                    f2 = f9;
                } else if (nnVar4.a(uptimeMillis)) {
                    i2 = i;
                    f2 = f9;
                    float f10 = f;
                    if (nnVar4.q != null) {
                        int i17 = 0;
                        while (true) {
                            ln[] lnVarArr = nnVar4.q;
                            if (i17 >= lnVarArr.length) {
                                break;
                            }
                            ln lnVar = lnVarArr[i17];
                            short s = lnVar.g;
                            RectF rectF3 = lnVar.a;
                            long j3 = s;
                            if (j3 > 0) {
                                long j4 = lnVar.f;
                                if (uptimeMillis <= j4) {
                                    f4 = f2;
                                } else if (uptimeMillis < j4 + j3) {
                                    f4 = (uptimeMillis - j4) / j3;
                                }
                                if (f4 > f2) {
                                    i3 = i17;
                                    nnVar2 = nnVar4;
                                } else {
                                    if (f4 >= f10) {
                                        nnVar = nnVar4;
                                        i3 = i17;
                                        onVar.b(canvas, onVar.c, rectF3, nnVar4.c, lnVar.b, lnVar.c, 1.0f, 1.0f, nnVar4.g);
                                    } else {
                                        i3 = i17;
                                        nnVar = nnVar4;
                                        float c2 = onVar.c(f4);
                                        if (c2 > 0.005f) {
                                            float U13 = bm.U1(lnVar.d, lnVar.c, c2);
                                            float U14 = bm.U1(lnVar.e, f10, c2);
                                            if (Math.abs(f10 - U14) < 0.001f) {
                                                U14 = f10;
                                            }
                                            nnVar2 = nnVar;
                                            onVar.b(canvas, onVar.c, rectF3, nnVar.c, lnVar.b, U13, U14, c2, nnVar.g);
                                        }
                                    }
                                    nnVar2 = nnVar;
                                }
                                i17 = i3 + 1;
                                nnVar4 = nnVar2;
                                f10 = 1.0f;
                            }
                            f4 = f10;
                            if (f4 > f2) {
                            }
                            i17 = i3 + 1;
                            nnVar4 = nnVar2;
                            f10 = 1.0f;
                        }
                        f3 = f10;
                    } else {
                        float b = nnVar4.b(uptimeMillis);
                        if (b > f2 || nnVar4.l > 0.005f) {
                            float c3 = onVar.c(b);
                            float U15 = bm.U1(nnVar4.l, 1.0f, c3);
                            if (U15 <= 0.005f) {
                                f3 = 1.0f;
                            } else {
                                float U16 = bm.U1(nnVar4.j, nnVar4.h, c3);
                                float U17 = bm.U1(nnVar4.k, nnVar4.i, c3);
                                float U18 = bm.U1(nnVar4.m, 1.0f, c3);
                                f3 = 1.0f;
                                onVar.b(canvas, onVar.c, rectF2, nnVar4.c, U16, U17, Math.abs(1.0f - U18) < 0.001f ? 1.0f : U18, U15, nnVar4.g);
                            }
                        } else {
                            f3 = 1.0f;
                        }
                    }
                } else {
                    i2 = i;
                    f3 = f;
                    f2 = f9;
                    onVar.b(canvas2, onVar.c, rectF2, nnVar4.c, nnVar4.h, nnVar4.i, 1.0f, 1.0f, nnVar4.g);
                }
                i15++;
                onVar = this;
                canvas2 = canvas;
                f = f3;
                i = i2;
                f9 = f2;
            }
            if (z || !arrayList5.isEmpty()) {
                invalidateSelf();
            }
        }
    }

    public final void e() {
        this.c = null;
        this.d = null;
        this.e.clear();
        this.f.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02e8  */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(StaticLayout staticLayout, boolean z) {
        ArrayList arrayList;
        char c;
        List list;
        List list2;
        long j;
        short s;
        List list3;
        List list4;
        int i;
        long j2;
        ArrayList arrayList2;
        short s2;
        List list5;
        int charCount;
        int i2;
        List list6;
        ?? r0;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int[] iArr;
        int[] iArr2;
        int i3;
        long j3;
        long j4;
        int i4;
        long j5;
        ArrayList arrayList5;
        int i5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        int i6;
        ArrayList arrayList9;
        int i7;
        long j6;
        int i8;
        long j7;
        long j8;
        CharSequence charSequence;
        long j9;
        char c2;
        ln[] lnVarArr;
        long j10;
        CharSequence charSequence2;
        int i9;
        ArrayList arrayList10;
        long j11;
        long j12;
        int i10;
        long j13;
        float f;
        int i11;
        int i12;
        ReplacementSpan[] replacementSpanArr;
        on onVar = this;
        StaticLayout staticLayout2 = staticLayout;
        long j14 = onVar.k;
        short s3 = onVar.i;
        long j15 = s3;
        if (staticLayout2 == null) {
            onVar.e();
            onVar.invalidateSelf();
            return;
        }
        CharSequence text = staticLayout2.getText();
        if (onVar.c != null && TextUtils.equals(onVar.d, text) && onVar.c.getWidth() == staticLayout2.getWidth()) {
            CharSequence charSequence3 = onVar.d;
            boolean z2 = text instanceof Spanned;
            if (!(charSequence3 instanceof Spanned)) {
                if (z2) {
                    replacementSpanArr = null;
                }
                onVar.c = staticLayout2;
                onVar.d = text;
                return;
            }
            replacementSpanArr = (ReplacementSpan[]) ((Spanned) charSequence3).getSpans(0, charSequence3.length(), ReplacementSpan.class);
            ReplacementSpan[] replacementSpanArr2 = z2 ? (ReplacementSpan[]) ((Spanned) text).getSpans(0, text.length(), ReplacementSpan.class) : null;
            int length = replacementSpanArr != null ? replacementSpanArr.length : 0;
            if (length == (replacementSpanArr2 != null ? replacementSpanArr2.length : 0)) {
                int i13 = 0;
                while (i13 < length) {
                    if (replacementSpanArr[i13].getClass() == replacementSpanArr2[i13].getClass()) {
                        Spanned spanned = (Spanned) charSequence3;
                        CharSequence charSequence4 = charSequence3;
                        Spanned spanned2 = (Spanned) text;
                        ReplacementSpan[] replacementSpanArr3 = replacementSpanArr;
                        if (spanned.getSpanStart(replacementSpanArr[i13]) == spanned2.getSpanStart(replacementSpanArr2[i13]) && spanned.getSpanEnd(replacementSpanArr3[i13]) == spanned2.getSpanEnd(replacementSpanArr2[i13])) {
                            i13++;
                            charSequence3 = charSequence4;
                            replacementSpanArr = replacementSpanArr3;
                        }
                    }
                }
                onVar.c = staticLayout2;
                onVar.d = text;
                return;
            }
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList11 = new ArrayList();
        CharSequence text2 = staticLayout2.getText();
        int length2 = text2.length();
        if (length2 == 0) {
            s = s3;
            j = uptimeMillis;
        } else {
            Spanned spanned3 = text2 instanceof Spanned ? (Spanned) text2 : null;
            if (spanned3 != null) {
                c = 1;
                ReplacementSpan[] replacementSpanArr4 = (ReplacementSpan[]) spanned3.getSpans(0, length2, ReplacementSpan.class);
                if (replacementSpanArr4 == null || replacementSpanArr4.length <= 0) {
                    arrayList = arrayList11;
                    r0 = Collections.EMPTY_LIST;
                    arrayList3 = r0;
                } else {
                    Arrays.sort(replacementSpanArr4, new kn(spanned3, (byte) 0));
                    r0 = new ArrayList(replacementSpanArr4.length);
                    arrayList = arrayList11;
                    arrayList3 = new ArrayList(replacementSpanArr4.length);
                    int length3 = replacementSpanArr4.length;
                    int i14 = 0;
                    while (i14 < length3) {
                        int i15 = length3;
                        ReplacementSpan replacementSpan = replacementSpanArr4[i14];
                        int i16 = i14;
                        int spanStart = spanned3.getSpanStart(replacementSpan);
                        ReplacementSpan[] replacementSpanArr5 = replacementSpanArr4;
                        int spanEnd = spanned3.getSpanEnd(replacementSpan);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            r0.add(new int[]{spanStart, spanEnd});
                            arrayList3.add(replacementSpan.getClass());
                        }
                        i14 = i16 + 1;
                        length3 = i15;
                        replacementSpanArr4 = replacementSpanArr5;
                    }
                }
                list = arrayList3;
                list2 = r0;
            } else {
                arrayList = arrayList11;
                c = 1;
                List list7 = Collections.EMPTY_LIST;
                list = list7;
                list2 = list7;
            }
            int i17 = 0;
            int i18 = 0;
            List list8 = list2;
            while (i18 < length2) {
                while (i17 < list8.size() && ((int[]) list8.get(i17))[c] <= i18) {
                    i17++;
                }
                if (i17 >= list8.size() || ((int[]) list8.get(i17))[0] != i18) {
                    list3 = list8;
                    list4 = list;
                    CharSequence charSequence5 = text2;
                    i = length2;
                    j2 = uptimeMillis;
                    arrayList2 = arrayList;
                    int i19 = i17;
                    s2 = s3;
                    Spanned spanned4 = spanned3;
                    if (Character.isWhitespace(charSequence5.charAt(i18))) {
                        i18++;
                        text2 = charSequence5;
                        spanned3 = spanned4;
                        i17 = i19;
                    } else {
                        int codePointAt = Character.codePointAt(charSequence5, i18);
                        if (!Character.isIdeographic(codePointAt)) {
                            switch (codePointAt) {
                                case 33:
                                case 44:
                                case 46:
                                case dv7.u0 /* 58 */:
                                case dv7.v0 /* 59 */:
                                case dv7.z0 /* 63 */:
                                case dv7.A2 /* 171 */:
                                case dv7.Q2 /* 187 */:
                                case 1548:
                                case 1563:
                                case 1567:
                                case 8230:
                                case 12290:
                                case 65292:
                                    break;
                                default:
                                    list5 = list3;
                                    int i20 = i19 < list3.size() ? ((int[]) list5.get(i19))[0] : i;
                                    charCount = i18;
                                    while (charCount < i20 && !Character.isWhitespace(charSequence5.charAt(charCount))) {
                                        int codePointAt2 = Character.codePointAt(charSequence5, charCount);
                                        if (charCount > i18) {
                                            if (Character.isIdeographic(codePointAt2)) {
                                                break;
                                            } else {
                                                switch (codePointAt2) {
                                                    case 33:
                                                    case 44:
                                                    case 46:
                                                    case dv7.u0 /* 58 */:
                                                    case dv7.v0 /* 59 */:
                                                    case dv7.z0 /* 63 */:
                                                    case dv7.A2 /* 171 */:
                                                    case dv7.Q2 /* 187 */:
                                                    case 1548:
                                                    case 1563:
                                                    case 1567:
                                                    case 8230:
                                                    case 12290:
                                                    case 65292:
                                                        break;
                                                }
                                            }
                                        }
                                        charCount += Character.charCount(codePointAt2);
                                    }
                                    break;
                            }
                            i2 = charCount;
                            if (i2 > i18) {
                                a(arrayList2, staticLayout, charSequence5, i18, i2, null, spanned4 != null && spanned4.getSpans(i18, i2, Object.class).length > 0);
                            }
                            text2 = charSequence5;
                            i18 = i2;
                            spanned3 = spanned4;
                            i17 = i19;
                            list6 = list5;
                            length2 = i;
                            s3 = s2;
                            uptimeMillis = j2;
                            c = 1;
                            arrayList = arrayList2;
                            list = list4;
                            list8 = list6;
                        }
                        list5 = list3;
                        charCount = Character.charCount(codePointAt) + i18;
                        i2 = charCount;
                        if (i2 > i18) {
                        }
                        text2 = charSequence5;
                        i18 = i2;
                        spanned3 = spanned4;
                        i17 = i19;
                        list6 = list5;
                        length2 = i;
                        s3 = s2;
                        uptimeMillis = j2;
                        c = 1;
                        arrayList = arrayList2;
                        list = list4;
                        list8 = list6;
                    }
                } else {
                    int i21 = ((int[]) list8.get(i17))[0];
                    int i22 = ((int[]) list8.get(i17))[c];
                    Class cls = (Class) list.get(i17);
                    list4 = list;
                    arrayList2 = arrayList;
                    s2 = s3;
                    CharSequence charSequence6 = text2;
                    i = length2;
                    j2 = uptimeMillis;
                    list3 = list8;
                    a(arrayList2, staticLayout, charSequence6, i21, i22, cls, true);
                    i17++;
                    text2 = charSequence6;
                    i18 = i22;
                    spanned3 = spanned3;
                }
                length2 = i;
                s3 = s2;
                list6 = list3;
                uptimeMillis = j2;
                c = 1;
                arrayList = arrayList2;
                list = list4;
                list8 = list6;
            }
            onVar = this;
            staticLayout2 = staticLayout;
            arrayList11 = arrayList;
            j = uptimeMillis;
            s = s3;
        }
        ArrayList arrayList12 = onVar.f;
        ArrayList arrayList13 = onVar.e;
        if (!z) {
            onVar.c = staticLayout2;
            onVar.d = text;
            arrayList13.clear();
            arrayList13.addAll(arrayList11);
            arrayList12.clear();
            onVar.invalidateSelf();
            return;
        }
        StaticLayout staticLayout3 = onVar.c;
        ArrayList arrayList14 = new ArrayList(arrayList13);
        int size = arrayList14.size();
        int size2 = arrayList11.size();
        int[] iArr3 = new int[size];
        int[] iArr4 = new int[size2];
        Arrays.fill(iArr3, -1);
        Arrays.fill(iArr4, -1);
        if (size <= 0 || size2 <= 0) {
            arrayList4 = arrayList13;
            iArr = iArr3;
        } else {
            iArr = iArr3;
            int min = Math.min(arrayList14.size(), arrayList11.size());
            int i23 = 0;
            while (i23 < min) {
                int i24 = min;
                nn nnVar = (nn) arrayList14.get(i23);
                int i25 = i23;
                nn nnVar2 = (nn) arrayList11.get(i23);
                iArr2 = iArr4;
                String str = nnVar.a;
                Class cls2 = nnVar.b;
                arrayList4 = arrayList13;
                if (!((cls2 == null && nnVar2.b == null) ? str.equals(nnVar2.a) : cls2 != nnVar2.b ? false : str.equals(nnVar2.a))) {
                    float textSize = staticLayout2.getPaint().getTextSize() * onVar.l * 1.0f;
                    i3 = 0;
                    int i26 = 0;
                    while (i3 < size2) {
                        if (iArr2[i3] < 0) {
                            nn nnVar3 = (nn) arrayList11.get(i3);
                            f = textSize;
                            Class cls3 = nnVar3.b;
                            int i27 = nnVar3.e;
                            int i28 = nnVar3.d;
                            if (cls3 == null) {
                                int i29 = i28;
                                while (i28 < i27) {
                                    int codePointAt3 = Character.codePointAt(text, i28);
                                    int i30 = i28;
                                    byte directionality = Character.getDirectionality(codePointAt3);
                                    i11 = i3;
                                    if (directionality != 1 && directionality != 2) {
                                        i28 = Character.charCount(codePointAt3) + i30;
                                        i3 = i11;
                                    }
                                }
                                i11 = i3;
                                int i31 = 0;
                                while (true) {
                                    int i32 = i29;
                                    if (i32 < i27) {
                                        int charCount2 = Character.charCount(Character.codePointAt(text, i32)) + i32;
                                        while (true) {
                                            if (charCount2 < i27) {
                                                i12 = i27;
                                                i29 = charCount2;
                                                if (Character.getType(text.charAt(charCount2)) == 6) {
                                                    charCount2 = i29 + 1;
                                                    i27 = i12;
                                                }
                                            } else {
                                                i12 = i27;
                                                i29 = charCount2;
                                            }
                                        }
                                        i31++;
                                        i27 = i12;
                                    } else {
                                        i26 += i31;
                                    }
                                }
                            } else {
                                i11 = i3;
                            }
                            i26++;
                        } else {
                            f = textSize;
                            i11 = i3;
                        }
                        i3 = i11 + 1;
                        textSize = f;
                    }
                    float f2 = textSize;
                    float min2 = i26 <= 1 ? Math.min(onVar.j, j14 / (i26 - 1)) : 0.0f;
                    long max = Math.max(110L, (long) (j15 * 0.45f));
                    if (staticLayout3 != null) {
                        for (int i33 = 0; i33 < size; i33++) {
                            if (iArr[i33] < 0 && ((nn) arrayList14.get(i33)).b == null) {
                                j3 = (long) (max * 0.7f);
                                j4 = j;
                                i4 = 0;
                                while (i4 < size2) {
                                    int i34 = iArr2[i4];
                                    if (i34 < 0) {
                                        i10 = i4;
                                        j11 = j14;
                                        j13 = j3;
                                        j12 = j;
                                    } else {
                                        nn nnVar4 = (nn) arrayList14.get(i34);
                                        j11 = j14;
                                        j12 = j;
                                        if (nnVar4.a(j12)) {
                                            i10 = i4;
                                            ln[] lnVarArr2 = nnVar4.q;
                                            j13 = j3;
                                            long j16 = (lnVarArr2 == null || lnVarArr2.length <= 0) ? nnVar4.n : lnVarArr2[lnVarArr2.length - 1].f;
                                            if (j16 > j4) {
                                                j4 = j16;
                                            }
                                        } else {
                                            i10 = i4;
                                            j13 = j3;
                                        }
                                    }
                                    i4 = i10 + 1;
                                    j = j12;
                                    j14 = j11;
                                    j3 = j13;
                                }
                                long j17 = j14;
                                j5 = j;
                                long j18 = j5 + j3;
                                if (j4 > j5) {
                                    arrayList5 = arrayList12;
                                    j18 = Math.max(j18, Math.min(Math.max(1L, Math.round(min2)) + j4, j5 + j17 + 150));
                                } else {
                                    arrayList5 = arrayList12;
                                }
                                i5 = 0;
                                int i35 = 0;
                                while (i5 < size2) {
                                    nn nnVar5 = (nn) arrayList11.get(i5);
                                    int i36 = iArr2[i5];
                                    if (i36 >= 0) {
                                        nn nnVar6 = (nn) arrayList14.get(i36);
                                        i6 = i5;
                                        int i37 = nnVar6.c;
                                        i7 = size2;
                                        float f3 = nnVar6.i;
                                        j6 = j18;
                                        float f4 = nnVar6.h;
                                        int i38 = nnVar5.c;
                                        arrayList8 = arrayList11;
                                        float f5 = nnVar5.i;
                                        arrayList9 = arrayList14;
                                        float f6 = nnVar5.h;
                                        boolean z3 = i37 == i38;
                                        if (Math.abs(f6 - f4) > 0.5f || Math.abs(f5 - f3) > 0.5f) {
                                            if (z3 && nnVar5.b == null) {
                                                float c3 = onVar.c(nnVar6.b(j5));
                                                nnVar5.j = bm.U1(nnVar6.j, f4, c3);
                                                nnVar5.k = bm.U1(nnVar6.k, f3, c3);
                                                nnVar5.l = bm.U1(nnVar6.l, 1.0f, c3);
                                                nnVar5.m = bm.U1(nnVar6.m, 1.0f, c3);
                                                nnVar5.n = j5;
                                                nnVar5.o = j15;
                                                nnVar5.p = j5 + j15;
                                            } else {
                                                if (staticLayout3 != null) {
                                                    float c4 = onVar.c(nnVar6.b(j5));
                                                    long j19 = j5;
                                                    float U1 = bm.U1(nnVar6.l, 1.0f, c4);
                                                    if (U1 > 0.01f) {
                                                        float U12 = bm.U1(nnVar6.j, f4, c4);
                                                        float U13 = bm.U1(nnVar6.k, f3, c4);
                                                        mn mnVar = new mn(staticLayout3, nnVar6.c, nnVar6.f, nnVar6.g, U12, U13, U13, U1, bm.U1(nnVar6.m, 1.0f, c4), j19, max);
                                                        j5 = j19;
                                                        arrayList10 = arrayList5;
                                                        arrayList10.add(mnVar);
                                                        nnVar5.j = f6;
                                                        nnVar5.k = f5;
                                                        nnVar5.l = 0.0f;
                                                        nnVar5.m = 1.0f;
                                                        long j20 = (max / 2) + j5;
                                                        nnVar5.n = j20;
                                                        nnVar5.o = j15;
                                                        nnVar5.p = j20 + j15;
                                                        arrayList5 = arrayList10;
                                                        i8 = size;
                                                        j7 = j5;
                                                        j9 = j15;
                                                        charSequence = text;
                                                    } else {
                                                        j5 = j19;
                                                    }
                                                }
                                                arrayList10 = arrayList5;
                                                nnVar5.j = f6;
                                                nnVar5.k = f5;
                                                nnVar5.l = 0.0f;
                                                nnVar5.m = 1.0f;
                                                long j202 = (max / 2) + j5;
                                                nnVar5.n = j202;
                                                nnVar5.o = j15;
                                                nnVar5.p = j202 + j15;
                                                arrayList5 = arrayList10;
                                                i8 = size;
                                                j7 = j5;
                                                j9 = j15;
                                                charSequence = text;
                                            }
                                        } else if (nnVar6.a(j5)) {
                                            nnVar5.j = nnVar6.j;
                                            nnVar5.k = nnVar6.k;
                                            nnVar5.l = nnVar6.l;
                                            nnVar5.m = nnVar6.m;
                                            nnVar5.n = nnVar6.n;
                                            nnVar5.o = nnVar6.o;
                                            nnVar5.p = nnVar6.p;
                                            nnVar5.q = nnVar6.q;
                                        }
                                        arrayList10 = arrayList5;
                                        arrayList5 = arrayList10;
                                        i8 = size;
                                        j7 = j5;
                                        j9 = j15;
                                        charSequence = text;
                                    } else {
                                        arrayList8 = arrayList11;
                                        i6 = i5;
                                        arrayList9 = arrayList14;
                                        i7 = size2;
                                        j6 = j18;
                                        ArrayList arrayList15 = arrayList5;
                                        Class cls4 = nnVar5.b;
                                        int i39 = nnVar5.d;
                                        int i40 = nnVar5.e;
                                        if (cls4 == null) {
                                            int i41 = i40 - i39;
                                            byte b = 1;
                                            if (i41 > 1) {
                                                int i42 = i39;
                                                while (i42 < i40) {
                                                    int codePointAt4 = Character.codePointAt(text, i42);
                                                    int i43 = i42;
                                                    byte directionality2 = Character.getDirectionality(codePointAt4);
                                                    if (directionality2 != b && directionality2 != 2) {
                                                        i42 = Character.charCount(codePointAt4) + i43;
                                                        b = 1;
                                                    }
                                                }
                                                int i44 = nnVar5.c;
                                                j7 = j5;
                                                long j21 = s;
                                                ArrayList arrayList16 = new ArrayList(i41);
                                                float lineTop = staticLayout.getLineTop(i44);
                                                float lineBottom = staticLayout.getLineBottom(i44);
                                                arrayList5 = arrayList15;
                                                int i45 = i39;
                                                int i46 = i35;
                                                while (i45 < i40) {
                                                    int i47 = size;
                                                    int charCount3 = Character.charCount(Character.codePointAt(text, i45)) + i45;
                                                    while (true) {
                                                        if (charCount3 < i40) {
                                                            charSequence2 = text;
                                                            j10 = j15;
                                                            if (Character.getType(text.charAt(charCount3)) == 6) {
                                                                charCount3++;
                                                                text = charSequence2;
                                                                j15 = j10;
                                                            }
                                                        } else {
                                                            j10 = j15;
                                                            charSequence2 = text;
                                                        }
                                                    }
                                                    onVar.g.reset();
                                                    staticLayout.getSelectionPath(i45, charCount3, onVar.g);
                                                    Path path = onVar.g;
                                                    RectF rectF = onVar.h;
                                                    path.computeBounds(rectF, true);
                                                    if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                                                        float primaryHorizontal = staticLayout.getPrimaryHorizontal(i45);
                                                        float lineRight = charCount3 >= staticLayout.getLineEnd(i44) ? staticLayout.getLineRight(i44) : staticLayout.getPrimaryHorizontal(charCount3);
                                                        i9 = i44;
                                                        rectF.set(Math.min(primaryHorizontal, lineRight), lineTop, Math.max(primaryHorizontal, lineRight), lineBottom);
                                                    } else {
                                                        i9 = i44;
                                                    }
                                                    if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                                                        float f7 = rectF.left;
                                                        if (i45 == i39) {
                                                            f7 = (float) Math.floor(f7);
                                                        }
                                                        float f8 = rectF.right;
                                                        if (charCount3 == i40) {
                                                            f8 = (float) Math.ceil(f8);
                                                        }
                                                        arrayList16.add(new ln(new RectF(f7, lineTop, f8, lineBottom), f2, onVar.m, j6 + Math.round(i46 * min2), j21));
                                                        i46++;
                                                    }
                                                    i45 = charCount3;
                                                    i44 = i9;
                                                    size = i47;
                                                    text = charSequence2;
                                                    j15 = j10;
                                                }
                                                i8 = size;
                                                j8 = j15;
                                                charSequence = text;
                                                if (arrayList16.isEmpty()) {
                                                    lnVarArr = null;
                                                    c2 = 0;
                                                } else {
                                                    c2 = 0;
                                                    lnVarArr = (ln[]) arrayList16.toArray(new ln[0]);
                                                }
                                                if (lnVarArr != null && lnVarArr.length > 0) {
                                                    nnVar5.q = lnVarArr;
                                                    long j22 = lnVarArr[c2].f;
                                                    nnVar5.n = j22;
                                                    long j23 = lnVarArr[lnVarArr.length - 1].f + lnVarArr[lnVarArr.length - 1].g;
                                                    nnVar5.p = j23;
                                                    nnVar5.o = j23 - j22;
                                                    nnVar5.l = 0.0f;
                                                    i35 += lnVarArr.length;
                                                    j9 = j8;
                                                }
                                                nnVar5.j = nnVar5.h;
                                                nnVar5.k = nnVar5.i + f2;
                                                nnVar5.l = 0.0f;
                                                nnVar5.m = 1.0f - onVar.m;
                                                long round = j6 + Math.round(i35 * min2);
                                                nnVar5.n = round;
                                                j9 = j8;
                                                nnVar5.o = j9;
                                                nnVar5.p = round + j9;
                                                i35++;
                                            }
                                        }
                                        arrayList5 = arrayList15;
                                        i8 = size;
                                        j7 = j5;
                                        j8 = j15;
                                        charSequence = text;
                                        nnVar5.j = nnVar5.h;
                                        nnVar5.k = nnVar5.i + f2;
                                        nnVar5.l = 0.0f;
                                        nnVar5.m = 1.0f - onVar.m;
                                        long round2 = j6 + Math.round(i35 * min2);
                                        nnVar5.n = round2;
                                        j9 = j8;
                                        nnVar5.o = j9;
                                        nnVar5.p = round2 + j9;
                                        i35++;
                                    }
                                    i5 = i6 + 1;
                                    j15 = j9;
                                    j5 = j7;
                                    size2 = i7;
                                    j18 = j6;
                                    arrayList11 = arrayList8;
                                    arrayList14 = arrayList9;
                                    size = i8;
                                    text = charSequence;
                                }
                                ArrayList arrayList17 = arrayList11;
                                ArrayList arrayList18 = arrayList14;
                                int i48 = size;
                                long j24 = j5;
                                CharSequence charSequence7 = text;
                                if (staticLayout3 != null) {
                                    int i49 = 0;
                                    while (i49 < i48) {
                                        if (iArr[i49] >= 0) {
                                            arrayList7 = arrayList5;
                                            arrayList6 = arrayList18;
                                        } else {
                                            arrayList6 = arrayList18;
                                            nn nnVar7 = (nn) arrayList6.get(i49);
                                            long j25 = j24;
                                            float c5 = onVar.c(nnVar7.b(j25));
                                            float U14 = bm.U1(nnVar7.l, 1.0f, c5);
                                            if (U14 <= 0.01f) {
                                                j24 = j25;
                                                arrayList7 = arrayList5;
                                            } else {
                                                float U15 = bm.U1(nnVar7.j, nnVar7.h, c5);
                                                float U16 = bm.U1(nnVar7.k, nnVar7.i, c5);
                                                j24 = j25;
                                                mn mnVar2 = new mn(staticLayout3, nnVar7.c, nnVar7.f, nnVar7.g, U15, U16, U16, U14, bm.U1(nnVar7.m, 1.0f, c5), j24, max);
                                                arrayList7 = arrayList5;
                                                arrayList7.add(mnVar2);
                                            }
                                        }
                                        i49++;
                                        arrayList18 = arrayList6;
                                        arrayList5 = arrayList7;
                                    }
                                }
                                onVar.c = staticLayout;
                                onVar.d = charSequence7;
                                arrayList4.clear();
                                arrayList4.addAll(arrayList17);
                                onVar.invalidateSelf();
                            }
                        }
                    }
                    j3 = 0;
                    j4 = j;
                    i4 = 0;
                    while (i4 < size2) {
                    }
                    long j172 = j14;
                    j5 = j;
                    long j182 = j5 + j3;
                    if (j4 > j5) {
                    }
                    i5 = 0;
                    int i352 = 0;
                    while (i5 < size2) {
                    }
                    ArrayList arrayList172 = arrayList11;
                    ArrayList arrayList182 = arrayList14;
                    int i482 = size;
                    long j242 = j5;
                    CharSequence charSequence72 = text;
                    if (staticLayout3 != null) {
                    }
                    onVar.c = staticLayout;
                    onVar.d = charSequence72;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList172);
                    onVar.invalidateSelf();
                }
                iArr[i25] = i25;
                iArr2[i25] = i25;
                i23 = i25 + 1;
                min = i24;
                iArr4 = iArr2;
                arrayList13 = arrayList4;
            }
            arrayList4 = arrayList13;
        }
        iArr2 = iArr4;
        float textSize2 = staticLayout2.getPaint().getTextSize() * onVar.l * 1.0f;
        i3 = 0;
        int i262 = 0;
        while (i3 < size2) {
        }
        float f22 = textSize2;
        float min22 = i262 <= 1 ? Math.min(onVar.j, j14 / (i262 - 1)) : 0.0f;
        long max2 = Math.max(110L, (long) (j15 * 0.45f));
        if (staticLayout3 != null) {
        }
        j3 = 0;
        j4 = j;
        i4 = 0;
        while (i4 < size2) {
        }
        long j1722 = j14;
        j5 = j;
        long j1822 = j5 + j3;
        if (j4 > j5) {
        }
        i5 = 0;
        int i3522 = 0;
        while (i5 < size2) {
        }
        ArrayList arrayList1722 = arrayList11;
        ArrayList arrayList1822 = arrayList14;
        int i4822 = size;
        long j2422 = j5;
        CharSequence charSequence722 = text;
        if (staticLayout3 != null) {
        }
        onVar.c = staticLayout;
        onVar.d = charSequence722;
        arrayList4.clear();
        arrayList4.addAll(arrayList1722);
        onVar.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.o = Math.max(0, Math.min(dv7.d4, i));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
