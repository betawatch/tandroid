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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class cn extends Drawable {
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
    public final j63 n;
    public int o;

    public cn() {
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
        this.n = j63.h;
        this.o = rt7.d4;
        textPaint.setTextSize(pl.M(16.0f));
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
                    arrayList.add(new bn(charSequence.subSequence(max, min).toString(), cls, i3, max, min, new RectF((float) Math.floor(rectF.left), staticLayout.getLineTop(i3), (float) Math.ceil(rectF.right), staticLayout.getLineBottom(i3)), z));
                }
            }
        }
    }

    public final void b(Canvas canvas, StaticLayout staticLayout, RectF rectF, int i, float f, float f2, float f3, float f4, boolean z) {
        int max = Math.max(0, Math.min(rt7.d4, Math.round(this.o * f4)));
        if (max <= 0) {
            return;
        }
        float f5 = f - (rectF.left + 0.0f);
        float f6 = rectF.top;
        float f7 = f2 - f6;
        if (i == 0) {
            f6 -= pl.M(4.0f);
        }
        int lineCount = staticLayout.getLineCount() - 1;
        float f8 = rectF.bottom;
        if (i == lineCount) {
            f8 += pl.M(4.0f);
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
            paint.setAlpha((max * alpha) / rt7.d4);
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
        j63 j63Var = this.n;
        return j63Var == null ? f : j63Var.getInterpolation(f);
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
            if (((bn) arrayList.get(i)).a(uptimeMillis)) {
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
        bn bnVar;
        bn bnVar2;
        float f5;
        int i4;
        ArrayList arrayList2;
        int i5;
        cn cnVar = this;
        Canvas canvas2 = canvas;
        if (cnVar.c != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int lineCount = cnVar.c.getLineCount();
            int i6 = 0;
            boolean z = false;
            while (true) {
                arrayList = cnVar.e;
                if (i6 >= arrayList.size()) {
                    break;
                }
                bn bnVar3 = (bn) arrayList.get(i6);
                if (bnVar3.a(uptimeMillis)) {
                    int i7 = bnVar3.c;
                    if (i7 < lineCount) {
                        lineCount = i7;
                    }
                    z = true;
                }
                i6++;
            }
            int i8 = rt7.d4;
            ArrayList arrayList3 = cnVar.f;
            float f6 = 0.0f;
            if (!z && arrayList3.isEmpty()) {
                StaticLayout staticLayout = cnVar.c;
                int i9 = cnVar.o;
                if (i9 > 0) {
                    canvas2.save();
                    canvas2.translate(0.0f, 0.0f);
                    if (i9 >= 255) {
                        staticLayout.draw(canvas2);
                    } else {
                        TextPaint paint = staticLayout.getPaint();
                        int alpha = paint.getAlpha();
                        paint.setAlpha((i9 * alpha) / rt7.d4);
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
                an anVar = (an) arrayList3.get(size);
                long j = anVar.j;
                int i10 = lineCount;
                long j2 = anVar.k;
                if (uptimeMillis >= j + j2) {
                    arrayList3.remove(size);
                } else {
                    float c = cnVar.c(j2 > 0 ? wx6.x(uptimeMillis - j, j2, 1.0f, f6) : 1.0f);
                    float f7 = (1.0f - c) * anVar.h;
                    if (f7 > 0.005f) {
                        float T1 = pl.T1(anVar.f, anVar.g, c);
                        float T12 = pl.T1(anVar.i, 1.0f - cnVar.m, c);
                        f = Math.abs(1.0f - T12) >= 0.001f ? T12 : 1.0f;
                        StaticLayout staticLayout2 = anVar.a;
                        ArrayList arrayList4 = arrayList3;
                        RectF rectF = anVar.c;
                        f5 = f6;
                        int i11 = anVar.b;
                        i4 = size;
                        float f8 = anVar.e;
                        boolean z2 = anVar.d;
                        arrayList2 = arrayList4;
                        i5 = rt7.d4;
                        cnVar.b(canvas2, staticLayout2, rectF, i11, f8, T1, f, f7, z2);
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
                int min = Math.min(i, cnVar.c.getLineCount()) - 1;
                canvas2.save();
                canvas2.translate(f9, f9);
                int lineCount2 = cnVar.c.getLineCount() - 1;
                StaticLayout staticLayout3 = cnVar.c;
                canvas2.clipRect(-pl.M(4.0f), -pl.M(4.0f), pl.M(4.0f) + cnVar.c.getWidth(), min == lineCount2 ? pl.M(4.0f) + staticLayout3.getHeight() : staticLayout3.getLineBottom(min));
                StaticLayout staticLayout4 = cnVar.c;
                int i14 = cnVar.o;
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
                bn bnVar4 = (bn) arrayList.get(i15);
                int i16 = bnVar4.c;
                RectF rectF2 = bnVar4.f;
                if (i16 < i) {
                    i2 = i;
                    f3 = f;
                    f2 = f9;
                } else if (bnVar4.a(uptimeMillis)) {
                    i2 = i;
                    f2 = f9;
                    float f10 = f;
                    if (bnVar4.q != null) {
                        int i17 = 0;
                        while (true) {
                            zm[] zmVarArr = bnVar4.q;
                            if (i17 >= zmVarArr.length) {
                                break;
                            }
                            zm zmVar = zmVarArr[i17];
                            short s = zmVar.g;
                            RectF rectF3 = zmVar.a;
                            long j3 = s;
                            if (j3 > 0) {
                                long j4 = zmVar.f;
                                if (uptimeMillis <= j4) {
                                    f4 = f2;
                                } else if (uptimeMillis < j4 + j3) {
                                    f4 = (uptimeMillis - j4) / j3;
                                }
                                if (f4 > f2) {
                                    i3 = i17;
                                    bnVar2 = bnVar4;
                                } else {
                                    if (f4 >= f10) {
                                        bnVar = bnVar4;
                                        i3 = i17;
                                        cnVar.b(canvas, cnVar.c, rectF3, bnVar4.c, zmVar.b, zmVar.c, 1.0f, 1.0f, bnVar4.g);
                                    } else {
                                        i3 = i17;
                                        bnVar = bnVar4;
                                        float c2 = cnVar.c(f4);
                                        if (c2 > 0.005f) {
                                            float T13 = pl.T1(zmVar.d, zmVar.c, c2);
                                            float T14 = pl.T1(zmVar.e, f10, c2);
                                            if (Math.abs(f10 - T14) < 0.001f) {
                                                T14 = f10;
                                            }
                                            bnVar2 = bnVar;
                                            cnVar.b(canvas, cnVar.c, rectF3, bnVar.c, zmVar.b, T13, T14, c2, bnVar.g);
                                        }
                                    }
                                    bnVar2 = bnVar;
                                }
                                i17 = i3 + 1;
                                bnVar4 = bnVar2;
                                f10 = 1.0f;
                            }
                            f4 = f10;
                            if (f4 > f2) {
                            }
                            i17 = i3 + 1;
                            bnVar4 = bnVar2;
                            f10 = 1.0f;
                        }
                        f3 = f10;
                    } else {
                        float b = bnVar4.b(uptimeMillis);
                        if (b > f2 || bnVar4.l > 0.005f) {
                            float c3 = cnVar.c(b);
                            float T15 = pl.T1(bnVar4.l, 1.0f, c3);
                            if (T15 <= 0.005f) {
                                f3 = 1.0f;
                            } else {
                                float T16 = pl.T1(bnVar4.j, bnVar4.h, c3);
                                float T17 = pl.T1(bnVar4.k, bnVar4.i, c3);
                                float T18 = pl.T1(bnVar4.m, 1.0f, c3);
                                f3 = 1.0f;
                                cnVar.b(canvas, cnVar.c, rectF2, bnVar4.c, T16, T17, Math.abs(1.0f - T18) < 0.001f ? 1.0f : T18, T15, bnVar4.g);
                            }
                        } else {
                            f3 = 1.0f;
                        }
                    }
                } else {
                    i2 = i;
                    f3 = f;
                    f2 = f9;
                    cnVar.b(canvas2, cnVar.c, rectF2, bnVar4.c, bnVar4.h, bnVar4.i, 1.0f, 1.0f, bnVar4.g);
                }
                i15++;
                cnVar = this;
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
        zm[] zmVarArr;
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
        cn cnVar = this;
        StaticLayout staticLayout2 = staticLayout;
        long j14 = cnVar.k;
        short s3 = cnVar.i;
        long j15 = s3;
        if (staticLayout2 == null) {
            cnVar.e();
            cnVar.invalidateSelf();
            return;
        }
        CharSequence text = staticLayout2.getText();
        if (cnVar.c != null && TextUtils.equals(cnVar.d, text) && cnVar.c.getWidth() == staticLayout2.getWidth()) {
            CharSequence charSequence3 = cnVar.d;
            boolean z2 = text instanceof Spanned;
            if (!(charSequence3 instanceof Spanned)) {
                if (z2) {
                    replacementSpanArr = null;
                }
                cnVar.c = staticLayout2;
                cnVar.d = text;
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
                cnVar.c = staticLayout2;
                cnVar.d = text;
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
                    Arrays.sort(replacementSpanArr4, new ym(spanned3, (byte) 0));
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
                                case rt7.u0 /* 58 */:
                                case rt7.v0 /* 59 */:
                                case rt7.z0 /* 63 */:
                                case rt7.A2 /* 171 */:
                                case rt7.Q2 /* 187 */:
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
                                                    case rt7.u0 /* 58 */:
                                                    case rt7.v0 /* 59 */:
                                                    case rt7.z0 /* 63 */:
                                                    case rt7.A2 /* 171 */:
                                                    case rt7.Q2 /* 187 */:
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
            cnVar = this;
            staticLayout2 = staticLayout;
            arrayList11 = arrayList;
            j = uptimeMillis;
            s = s3;
        }
        ArrayList arrayList12 = cnVar.f;
        ArrayList arrayList13 = cnVar.e;
        if (!z) {
            cnVar.c = staticLayout2;
            cnVar.d = text;
            arrayList13.clear();
            arrayList13.addAll(arrayList11);
            arrayList12.clear();
            cnVar.invalidateSelf();
            return;
        }
        StaticLayout staticLayout3 = cnVar.c;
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
                bn bnVar = (bn) arrayList14.get(i23);
                int i25 = i23;
                bn bnVar2 = (bn) arrayList11.get(i23);
                iArr2 = iArr4;
                String str = bnVar.a;
                Class cls2 = bnVar.b;
                arrayList4 = arrayList13;
                if (!((cls2 == null && bnVar2.b == null) ? str.equals(bnVar2.a) : cls2 != bnVar2.b ? false : str.equals(bnVar2.a))) {
                    float textSize = staticLayout2.getPaint().getTextSize() * cnVar.l * 1.0f;
                    i3 = 0;
                    int i26 = 0;
                    while (i3 < size2) {
                        if (iArr2[i3] < 0) {
                            bn bnVar3 = (bn) arrayList11.get(i3);
                            f = textSize;
                            Class cls3 = bnVar3.b;
                            int i27 = bnVar3.e;
                            int i28 = bnVar3.d;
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
                    float min2 = i26 <= 1 ? Math.min(cnVar.j, j14 / (i26 - 1)) : 0.0f;
                    long max = Math.max(110L, (long) (j15 * 0.45f));
                    if (staticLayout3 != null) {
                        for (int i33 = 0; i33 < size; i33++) {
                            if (iArr[i33] < 0 && ((bn) arrayList14.get(i33)).b == null) {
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
                                        bn bnVar4 = (bn) arrayList14.get(i34);
                                        j11 = j14;
                                        j12 = j;
                                        if (bnVar4.a(j12)) {
                                            i10 = i4;
                                            zm[] zmVarArr2 = bnVar4.q;
                                            j13 = j3;
                                            long j16 = (zmVarArr2 == null || zmVarArr2.length <= 0) ? bnVar4.n : zmVarArr2[zmVarArr2.length - 1].f;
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
                                    bn bnVar5 = (bn) arrayList11.get(i5);
                                    int i36 = iArr2[i5];
                                    if (i36 >= 0) {
                                        bn bnVar6 = (bn) arrayList14.get(i36);
                                        i6 = i5;
                                        int i37 = bnVar6.c;
                                        i7 = size2;
                                        float f3 = bnVar6.i;
                                        j6 = j18;
                                        float f4 = bnVar6.h;
                                        int i38 = bnVar5.c;
                                        arrayList8 = arrayList11;
                                        float f5 = bnVar5.i;
                                        arrayList9 = arrayList14;
                                        float f6 = bnVar5.h;
                                        boolean z3 = i37 == i38;
                                        if (Math.abs(f6 - f4) > 0.5f || Math.abs(f5 - f3) > 0.5f) {
                                            if (z3 && bnVar5.b == null) {
                                                float c3 = cnVar.c(bnVar6.b(j5));
                                                bnVar5.j = pl.T1(bnVar6.j, f4, c3);
                                                bnVar5.k = pl.T1(bnVar6.k, f3, c3);
                                                bnVar5.l = pl.T1(bnVar6.l, 1.0f, c3);
                                                bnVar5.m = pl.T1(bnVar6.m, 1.0f, c3);
                                                bnVar5.n = j5;
                                                bnVar5.o = j15;
                                                bnVar5.p = j5 + j15;
                                            } else {
                                                if (staticLayout3 != null) {
                                                    float c4 = cnVar.c(bnVar6.b(j5));
                                                    long j19 = j5;
                                                    float T1 = pl.T1(bnVar6.l, 1.0f, c4);
                                                    if (T1 > 0.01f) {
                                                        float T12 = pl.T1(bnVar6.j, f4, c4);
                                                        float T13 = pl.T1(bnVar6.k, f3, c4);
                                                        an anVar = new an(staticLayout3, bnVar6.c, bnVar6.f, bnVar6.g, T12, T13, T13, T1, pl.T1(bnVar6.m, 1.0f, c4), j19, max);
                                                        j5 = j19;
                                                        arrayList10 = arrayList5;
                                                        arrayList10.add(anVar);
                                                        bnVar5.j = f6;
                                                        bnVar5.k = f5;
                                                        bnVar5.l = 0.0f;
                                                        bnVar5.m = 1.0f;
                                                        long j20 = (max / 2) + j5;
                                                        bnVar5.n = j20;
                                                        bnVar5.o = j15;
                                                        bnVar5.p = j20 + j15;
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
                                                bnVar5.j = f6;
                                                bnVar5.k = f5;
                                                bnVar5.l = 0.0f;
                                                bnVar5.m = 1.0f;
                                                long j202 = (max / 2) + j5;
                                                bnVar5.n = j202;
                                                bnVar5.o = j15;
                                                bnVar5.p = j202 + j15;
                                                arrayList5 = arrayList10;
                                                i8 = size;
                                                j7 = j5;
                                                j9 = j15;
                                                charSequence = text;
                                            }
                                        } else if (bnVar6.a(j5)) {
                                            bnVar5.j = bnVar6.j;
                                            bnVar5.k = bnVar6.k;
                                            bnVar5.l = bnVar6.l;
                                            bnVar5.m = bnVar6.m;
                                            bnVar5.n = bnVar6.n;
                                            bnVar5.o = bnVar6.o;
                                            bnVar5.p = bnVar6.p;
                                            bnVar5.q = bnVar6.q;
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
                                        Class cls4 = bnVar5.b;
                                        int i39 = bnVar5.d;
                                        int i40 = bnVar5.e;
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
                                                int i44 = bnVar5.c;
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
                                                    cnVar.g.reset();
                                                    staticLayout.getSelectionPath(i45, charCount3, cnVar.g);
                                                    Path path = cnVar.g;
                                                    RectF rectF = cnVar.h;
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
                                                        arrayList16.add(new zm(new RectF(f7, lineTop, f8, lineBottom), f2, cnVar.m, j6 + Math.round(i46 * min2), j21));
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
                                                    zmVarArr = null;
                                                    c2 = 0;
                                                } else {
                                                    c2 = 0;
                                                    zmVarArr = (zm[]) arrayList16.toArray(new zm[0]);
                                                }
                                                if (zmVarArr != null && zmVarArr.length > 0) {
                                                    bnVar5.q = zmVarArr;
                                                    long j22 = zmVarArr[c2].f;
                                                    bnVar5.n = j22;
                                                    long j23 = zmVarArr[zmVarArr.length - 1].f + zmVarArr[zmVarArr.length - 1].g;
                                                    bnVar5.p = j23;
                                                    bnVar5.o = j23 - j22;
                                                    bnVar5.l = 0.0f;
                                                    i35 += zmVarArr.length;
                                                    j9 = j8;
                                                }
                                                bnVar5.j = bnVar5.h;
                                                bnVar5.k = bnVar5.i + f2;
                                                bnVar5.l = 0.0f;
                                                bnVar5.m = 1.0f - cnVar.m;
                                                long round = j6 + Math.round(i35 * min2);
                                                bnVar5.n = round;
                                                j9 = j8;
                                                bnVar5.o = j9;
                                                bnVar5.p = round + j9;
                                                i35++;
                                            }
                                        }
                                        arrayList5 = arrayList15;
                                        i8 = size;
                                        j7 = j5;
                                        j8 = j15;
                                        charSequence = text;
                                        bnVar5.j = bnVar5.h;
                                        bnVar5.k = bnVar5.i + f2;
                                        bnVar5.l = 0.0f;
                                        bnVar5.m = 1.0f - cnVar.m;
                                        long round2 = j6 + Math.round(i35 * min2);
                                        bnVar5.n = round2;
                                        j9 = j8;
                                        bnVar5.o = j9;
                                        bnVar5.p = round2 + j9;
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
                                            bn bnVar7 = (bn) arrayList6.get(i49);
                                            long j25 = j24;
                                            float c5 = cnVar.c(bnVar7.b(j25));
                                            float T14 = pl.T1(bnVar7.l, 1.0f, c5);
                                            if (T14 <= 0.01f) {
                                                j24 = j25;
                                                arrayList7 = arrayList5;
                                            } else {
                                                float T15 = pl.T1(bnVar7.j, bnVar7.h, c5);
                                                float T16 = pl.T1(bnVar7.k, bnVar7.i, c5);
                                                j24 = j25;
                                                an anVar2 = new an(staticLayout3, bnVar7.c, bnVar7.f, bnVar7.g, T15, T16, T16, T14, pl.T1(bnVar7.m, 1.0f, c5), j24, max);
                                                arrayList7 = arrayList5;
                                                arrayList7.add(anVar2);
                                            }
                                        }
                                        i49++;
                                        arrayList18 = arrayList6;
                                        arrayList5 = arrayList7;
                                    }
                                }
                                cnVar.c = staticLayout;
                                cnVar.d = charSequence7;
                                arrayList4.clear();
                                arrayList4.addAll(arrayList17);
                                cnVar.invalidateSelf();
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
                    cnVar.c = staticLayout;
                    cnVar.d = charSequence72;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList172);
                    cnVar.invalidateSelf();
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
        float textSize2 = staticLayout2.getPaint().getTextSize() * cnVar.l * 1.0f;
        i3 = 0;
        int i262 = 0;
        while (i3 < size2) {
        }
        float f22 = textSize2;
        float min22 = i262 <= 1 ? Math.min(cnVar.j, j14 / (i262 - 1)) : 0.0f;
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
        cnVar.c = staticLayout;
        cnVar.d = charSequence722;
        arrayList4.clear();
        arrayList4.addAll(arrayList1722);
        cnVar.invalidateSelf();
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
        this.o = Math.max(0, Math.min(rt7.d4, i));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
