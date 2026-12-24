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
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class qo extends Drawable {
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
    public final m93 n;
    public int o;

    public qo() {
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
        this.n = m93.h;
        this.o = j38.d4;
        textPaint.setTextSize(cn.M(16.0f));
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
                    arrayList.add(new po(charSequence.subSequence(max, min).toString(), cls, i3, max, min, new RectF((float) Math.floor(rectF.left), staticLayout.getLineTop(i3), (float) Math.ceil(rectF.right), staticLayout.getLineBottom(i3)), z));
                }
            }
        }
    }

    public final void b(Canvas canvas, StaticLayout staticLayout, RectF rectF, int i, float f, float f2, float f3, float f4, boolean z) {
        int max = Math.max(0, Math.min(j38.d4, Math.round(this.o * f4)));
        if (max <= 0) {
            return;
        }
        float f5 = f - (rectF.left + 0.0f);
        float f6 = rectF.top;
        float f7 = f2 - f6;
        if (i == 0) {
            f6 -= cn.M(4.0f);
        }
        int lineCount = staticLayout.getLineCount() - 1;
        float f8 = rectF.bottom;
        if (i == lineCount) {
            f8 += cn.M(4.0f);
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
            paint.setAlpha((max * alpha) / j38.d4);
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
        m93 m93Var = this.n;
        return m93Var == null ? f : m93Var.getInterpolation(f);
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
            if (((po) arrayList.get(i)).a(uptimeMillis)) {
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
        po poVar;
        po poVar2;
        float f5;
        int i4;
        ArrayList arrayList2;
        int i5;
        qo qoVar = this;
        Canvas canvas2 = canvas;
        if (qoVar.c != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int lineCount = qoVar.c.getLineCount();
            int i6 = 0;
            boolean z = false;
            while (true) {
                arrayList = qoVar.e;
                if (i6 >= arrayList.size()) {
                    break;
                }
                po poVar3 = (po) arrayList.get(i6);
                if (poVar3.a(uptimeMillis)) {
                    int i7 = poVar3.c;
                    if (i7 < lineCount) {
                        lineCount = i7;
                    }
                    z = true;
                }
                i6++;
            }
            int i8 = j38.d4;
            ArrayList arrayList3 = qoVar.f;
            float f6 = 0.0f;
            if (!z && arrayList3.isEmpty()) {
                StaticLayout staticLayout = qoVar.c;
                int i9 = qoVar.o;
                if (i9 > 0) {
                    canvas2.save();
                    canvas2.translate(0.0f, 0.0f);
                    if (i9 >= 255) {
                        staticLayout.draw(canvas2);
                    } else {
                        TextPaint paint = staticLayout.getPaint();
                        int alpha = paint.getAlpha();
                        paint.setAlpha((i9 * alpha) / j38.d4);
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
                oo ooVar = (oo) arrayList3.get(size);
                long j = ooVar.j;
                int i10 = lineCount;
                long j2 = ooVar.k;
                if (uptimeMillis >= j + j2) {
                    arrayList3.remove(size);
                } else {
                    float c = qoVar.c(j2 > 0 ? yz6.x(uptimeMillis - j, j2, 1.0f, f6) : 1.0f);
                    float f7 = (1.0f - c) * ooVar.h;
                    if (f7 > 0.005f) {
                        float V1 = cn.V1(ooVar.f, ooVar.g, c);
                        float V12 = cn.V1(ooVar.i, 1.0f - qoVar.m, c);
                        f = Math.abs(1.0f - V12) >= 0.001f ? V12 : 1.0f;
                        StaticLayout staticLayout2 = ooVar.a;
                        ArrayList arrayList4 = arrayList3;
                        RectF rectF = ooVar.c;
                        f5 = f6;
                        int i11 = ooVar.b;
                        i4 = size;
                        float f8 = ooVar.e;
                        boolean z2 = ooVar.d;
                        arrayList2 = arrayList4;
                        i5 = j38.d4;
                        qoVar.b(canvas2, staticLayout2, rectF, i11, f8, V1, f, f7, z2);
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
                int min = Math.min(i, qoVar.c.getLineCount()) - 1;
                canvas2.save();
                canvas2.translate(f9, f9);
                int lineCount2 = qoVar.c.getLineCount() - 1;
                StaticLayout staticLayout3 = qoVar.c;
                canvas2.clipRect(-cn.M(4.0f), -cn.M(4.0f), cn.M(4.0f) + qoVar.c.getWidth(), min == lineCount2 ? cn.M(4.0f) + staticLayout3.getHeight() : staticLayout3.getLineBottom(min));
                StaticLayout staticLayout4 = qoVar.c;
                int i14 = qoVar.o;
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
                po poVar4 = (po) arrayList.get(i15);
                int i16 = poVar4.c;
                RectF rectF2 = poVar4.f;
                if (i16 < i) {
                    i2 = i;
                    f3 = f;
                    f2 = f9;
                } else if (poVar4.a(uptimeMillis)) {
                    i2 = i;
                    f2 = f9;
                    float f10 = f;
                    if (poVar4.q != null) {
                        int i17 = 0;
                        while (true) {
                            no[] noVarArr = poVar4.q;
                            if (i17 >= noVarArr.length) {
                                break;
                            }
                            no noVar = noVarArr[i17];
                            short s = noVar.g;
                            RectF rectF3 = noVar.a;
                            long j3 = s;
                            if (j3 > 0) {
                                long j4 = noVar.f;
                                if (uptimeMillis <= j4) {
                                    f4 = f2;
                                } else if (uptimeMillis < j4 + j3) {
                                    f4 = (uptimeMillis - j4) / j3;
                                }
                                if (f4 > f2) {
                                    i3 = i17;
                                    poVar2 = poVar4;
                                } else {
                                    if (f4 >= f10) {
                                        poVar = poVar4;
                                        i3 = i17;
                                        qoVar.b(canvas, qoVar.c, rectF3, poVar4.c, noVar.b, noVar.c, 1.0f, 1.0f, poVar4.g);
                                    } else {
                                        i3 = i17;
                                        poVar = poVar4;
                                        float c2 = qoVar.c(f4);
                                        if (c2 > 0.005f) {
                                            float V13 = cn.V1(noVar.d, noVar.c, c2);
                                            float V14 = cn.V1(noVar.e, f10, c2);
                                            if (Math.abs(f10 - V14) < 0.001f) {
                                                V14 = f10;
                                            }
                                            poVar2 = poVar;
                                            qoVar.b(canvas, qoVar.c, rectF3, poVar.c, noVar.b, V13, V14, c2, poVar.g);
                                        }
                                    }
                                    poVar2 = poVar;
                                }
                                i17 = i3 + 1;
                                poVar4 = poVar2;
                                f10 = 1.0f;
                            }
                            f4 = f10;
                            if (f4 > f2) {
                            }
                            i17 = i3 + 1;
                            poVar4 = poVar2;
                            f10 = 1.0f;
                        }
                        f3 = f10;
                    } else {
                        float c3 = poVar4.c(uptimeMillis);
                        if (c3 > f2 || poVar4.l > 0.005f) {
                            float c4 = qoVar.c(c3);
                            float V15 = cn.V1(poVar4.l, 1.0f, c4);
                            if (V15 <= 0.005f) {
                                f3 = 1.0f;
                            } else {
                                float V16 = cn.V1(poVar4.j, poVar4.h, c4);
                                float V17 = cn.V1(poVar4.k, poVar4.i, c4);
                                float V18 = cn.V1(poVar4.m, 1.0f, c4);
                                f3 = 1.0f;
                                qoVar.b(canvas, qoVar.c, rectF2, poVar4.c, V16, V17, Math.abs(1.0f - V18) < 0.001f ? 1.0f : V18, V15, poVar4.g);
                            }
                        } else {
                            f3 = 1.0f;
                        }
                    }
                } else {
                    i2 = i;
                    f3 = f;
                    f2 = f9;
                    qoVar.b(canvas2, qoVar.c, rectF2, poVar4.c, poVar4.h, poVar4.i, 1.0f, 1.0f, poVar4.g);
                }
                i15++;
                qoVar = this;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0213  */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(StaticLayout staticLayout, boolean z) {
        ArrayList arrayList;
        boolean z2;
        List list;
        List list2;
        byte b;
        long j;
        short s;
        List list3;
        List list4;
        long j2;
        boolean z3;
        ArrayList arrayList2;
        int i;
        short s2;
        List list5;
        int charCount;
        int i2;
        List list6;
        ?? r0;
        ArrayList arrayList3;
        int[] iArr;
        int[] iArr2;
        ArrayList arrayList4;
        int i3;
        float min;
        long max;
        long j3;
        int i4;
        long j4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        long j5;
        int i5;
        ArrayList arrayList10;
        int i6;
        int i7;
        long j6;
        long j7;
        CharSequence charSequence;
        short s3;
        long j8;
        char c;
        no[] noVarArr;
        long j9;
        CharSequence charSequence2;
        int i8;
        ArrayList arrayList11;
        long j10;
        long j11;
        float f;
        float f2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        po poVar;
        int max2;
        ReplacementSpan[] replacementSpanArr;
        qo qoVar = this;
        StaticLayout staticLayout2 = staticLayout;
        long j12 = qoVar.k;
        short s4 = qoVar.i;
        long j13 = s4;
        if (staticLayout2 == null) {
            qoVar.e();
            qoVar.invalidateSelf();
            return;
        }
        CharSequence text = staticLayout2.getText();
        if (qoVar.c != null && TextUtils.equals(qoVar.d, text) && qoVar.c.getWidth() == staticLayout2.getWidth()) {
            CharSequence charSequence3 = qoVar.d;
            boolean z4 = text instanceof Spanned;
            if (!(charSequence3 instanceof Spanned)) {
                if (z4) {
                    replacementSpanArr = null;
                }
                qoVar.c = staticLayout2;
                qoVar.d = text;
                return;
            }
            replacementSpanArr = (ReplacementSpan[]) ((Spanned) charSequence3).getSpans(0, charSequence3.length(), ReplacementSpan.class);
            ReplacementSpan[] replacementSpanArr2 = z4 ? (ReplacementSpan[]) ((Spanned) text).getSpans(0, text.length(), ReplacementSpan.class) : null;
            int length = replacementSpanArr != null ? replacementSpanArr.length : 0;
            if (length == (replacementSpanArr2 != null ? replacementSpanArr2.length : 0)) {
                int i14 = 0;
                while (i14 < length) {
                    if (replacementSpanArr[i14].getClass() == replacementSpanArr2[i14].getClass()) {
                        Spanned spanned = (Spanned) charSequence3;
                        CharSequence charSequence4 = charSequence3;
                        Spanned spanned2 = (Spanned) text;
                        ReplacementSpan[] replacementSpanArr3 = replacementSpanArr;
                        if (spanned.getSpanStart(replacementSpanArr[i14]) == spanned2.getSpanStart(replacementSpanArr2[i14]) && spanned.getSpanEnd(replacementSpanArr3[i14]) == spanned2.getSpanEnd(replacementSpanArr2[i14])) {
                            i14++;
                            charSequence3 = charSequence4;
                            replacementSpanArr = replacementSpanArr3;
                        }
                    }
                }
                qoVar.c = staticLayout2;
                qoVar.d = text;
                return;
            }
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        ArrayList arrayList12 = new ArrayList();
        CharSequence text2 = staticLayout2.getText();
        int length2 = text2.length();
        if (length2 == 0) {
            b = 1;
            s = s4;
            j = uptimeMillis;
        } else {
            Spanned spanned3 = text2 instanceof Spanned ? (Spanned) text2 : null;
            if (spanned3 != null) {
                z2 = true;
                ReplacementSpan[] replacementSpanArr4 = (ReplacementSpan[]) spanned3.getSpans(0, length2, ReplacementSpan.class);
                if (replacementSpanArr4 == null || replacementSpanArr4.length <= 0) {
                    arrayList = arrayList12;
                    r0 = Collections.EMPTY_LIST;
                    arrayList3 = r0;
                } else {
                    Arrays.sort(replacementSpanArr4, new mo(spanned3, (byte) 0));
                    r0 = new ArrayList(replacementSpanArr4.length);
                    arrayList = arrayList12;
                    arrayList3 = new ArrayList(replacementSpanArr4.length);
                    int length3 = replacementSpanArr4.length;
                    int i15 = 0;
                    while (i15 < length3) {
                        int i16 = length3;
                        ReplacementSpan replacementSpan = replacementSpanArr4[i15];
                        int i17 = i15;
                        int spanStart = spanned3.getSpanStart(replacementSpan);
                        ReplacementSpan[] replacementSpanArr5 = replacementSpanArr4;
                        int spanEnd = spanned3.getSpanEnd(replacementSpan);
                        if (spanStart >= 0 && spanEnd > spanStart) {
                            r0.add(new int[]{spanStart, spanEnd});
                            arrayList3.add(replacementSpan.getClass());
                        }
                        i15 = i17 + 1;
                        length3 = i16;
                        replacementSpanArr4 = replacementSpanArr5;
                    }
                }
                list = arrayList3;
                list2 = r0;
            } else {
                arrayList = arrayList12;
                z2 = true;
                List list7 = Collections.EMPTY_LIST;
                list = list7;
                list2 = list7;
            }
            int i18 = 0;
            int i19 = 0;
            List list8 = list2;
            ?? r16 = z2;
            while (i19 < length2) {
                while (i18 < list8.size() && ((int[]) list8.get(i18))[r16] <= i19) {
                    i18++;
                }
                if (i18 >= list8.size() || ((int[]) list8.get(i18))[0] != i19) {
                    list3 = list8;
                    list4 = list;
                    j2 = uptimeMillis;
                    z3 = r16;
                    arrayList2 = arrayList;
                    int i20 = i18;
                    i = length2;
                    s2 = s4;
                    Spanned spanned4 = spanned3;
                    if (Character.isWhitespace(text2.charAt(i19))) {
                        i19++;
                        spanned3 = spanned4;
                        i18 = i20;
                    } else {
                        int codePointAt = Character.codePointAt(text2, i19);
                        if (!Character.isIdeographic(codePointAt)) {
                            switch (codePointAt) {
                                case 33:
                                case 44:
                                case 46:
                                case j38.u0 /* 58 */:
                                case j38.v0 /* 59 */:
                                case j38.z0 /* 63 */:
                                case j38.A2 /* 171 */:
                                case j38.Q2 /* 187 */:
                                case 1548:
                                case 1563:
                                case 1567:
                                case 8230:
                                case 12290:
                                case 65292:
                                    break;
                                default:
                                    list5 = list3;
                                    int i21 = i20 < list3.size() ? ((int[]) list5.get(i20))[0] : i;
                                    charCount = i19;
                                    while (charCount < i21 && !Character.isWhitespace(text2.charAt(charCount))) {
                                        int codePointAt2 = Character.codePointAt(text2, charCount);
                                        if (charCount > i19) {
                                            if (Character.isIdeographic(codePointAt2)) {
                                                break;
                                            } else {
                                                switch (codePointAt2) {
                                                    case 33:
                                                    case 44:
                                                    case 46:
                                                    case j38.u0 /* 58 */:
                                                    case j38.v0 /* 59 */:
                                                    case j38.z0 /* 63 */:
                                                    case j38.A2 /* 171 */:
                                                    case j38.Q2 /* 187 */:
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
                            if (i2 > i19) {
                                a(arrayList2, staticLayout, text2, i19, i2, null, (spanned4 == null || spanned4.getSpans(i19, i2, Object.class).length <= 0) ? false : z3);
                            }
                            i19 = i2;
                            spanned3 = spanned4;
                            i18 = i20;
                            list6 = list5;
                            length2 = i;
                            s4 = s2;
                            uptimeMillis = j2;
                            r16 = z3;
                            arrayList = arrayList2;
                            list = list4;
                            list8 = list6;
                        }
                        list5 = list3;
                        charCount = Character.charCount(codePointAt) + i19;
                        i2 = charCount;
                        if (i2 > i19) {
                        }
                        i19 = i2;
                        spanned3 = spanned4;
                        i18 = i20;
                        list6 = list5;
                        length2 = i;
                        s4 = s2;
                        uptimeMillis = j2;
                        r16 = z3;
                        arrayList = arrayList2;
                        list = list4;
                        list8 = list6;
                    }
                } else {
                    int i22 = ((int[]) list8.get(i18))[0];
                    int i23 = ((int[]) list8.get(i18))[r16];
                    Class cls = (Class) list.get(i18);
                    list4 = list;
                    arrayList2 = arrayList;
                    s2 = s4;
                    j2 = uptimeMillis;
                    z3 = r16;
                    i = length2;
                    list3 = list8;
                    a(arrayList2, staticLayout, text2, i22, i23, cls, true);
                    i18++;
                    i19 = i23;
                    spanned3 = spanned3;
                }
                length2 = i;
                s4 = s2;
                list6 = list3;
                uptimeMillis = j2;
                r16 = z3;
                arrayList = arrayList2;
                list = list4;
                list8 = list6;
            }
            qoVar = this;
            staticLayout2 = staticLayout;
            b = r16;
            arrayList12 = arrayList;
            j = uptimeMillis;
            s = s4;
        }
        ArrayList arrayList13 = qoVar.f;
        ArrayList arrayList14 = qoVar.e;
        if (!z) {
            qoVar.c = staticLayout2;
            qoVar.d = text;
            arrayList14.clear();
            arrayList14.addAll(arrayList12);
            arrayList13.clear();
            qoVar.invalidateSelf();
            return;
        }
        StaticLayout staticLayout3 = qoVar.c;
        ArrayList arrayList15 = new ArrayList(arrayList14);
        int size = arrayList15.size();
        int size2 = arrayList12.size();
        int[] iArr3 = new int[size];
        int[] iArr4 = new int[size2];
        Arrays.fill(iArr3, -1);
        Arrays.fill(iArr4, -1);
        if (size <= 0 || size2 <= 0) {
            iArr = iArr3;
            iArr2 = iArr4;
        } else {
            int size3 = arrayList15.size();
            iArr = iArr3;
            int size4 = arrayList12.size();
            iArr2 = iArr4;
            int min2 = Math.min(size3, size4);
            int i24 = 0;
            while (true) {
                if (i24 < min2) {
                    i12 = size4;
                    i11 = i24;
                    if (((po) arrayList15.get(i24)).b((po) arrayList12.get(i24))) {
                        iArr[i11] = i11;
                        iArr2[i11] = i11;
                        i24 = i11 + 1;
                        size4 = i12;
                    }
                } else {
                    i11 = i24;
                    i12 = size4;
                }
            }
            int i25 = 0;
            while (true) {
                if (i25 < min2 - i11) {
                    int i26 = (size3 - 1) - i25;
                    i13 = i25;
                    po poVar2 = (po) arrayList15.get(i26);
                    int i27 = (i12 - 1) - i13;
                    if (poVar2.b((po) arrayList12.get(i27))) {
                        iArr[i26] = i27;
                        iArr2[i27] = i26;
                        i25 = i13 + 1;
                    }
                } else {
                    i13 = i25;
                }
            }
            int i28 = (size3 - i11) - i13;
            int i29 = (i12 - i11) - i13;
            if (i28 > 0 && i29 > 0) {
                arrayList4 = arrayList13;
                if (i29 * i28 <= 250000) {
                    int[] iArr5 = new int[2];
                    iArr5[b] = i29 + 1;
                    iArr5[0] = i28 + 1;
                    int[][] iArr6 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr5);
                    int i30 = i28 - 1;
                    while (true) {
                        int[][] iArr7 = iArr6;
                        if (i30 >= 0) {
                            po poVar3 = (po) arrayList15.get(i11 + i30);
                            int i31 = i29 - 1;
                            while (i31 >= 0) {
                                int[] iArr8 = iArr7[i30];
                                int i32 = i30;
                                if (poVar3.b((po) arrayList12.get(i11 + i31))) {
                                    max2 = iArr7[i32 + 1][i31 + 1] + 1;
                                    poVar = poVar3;
                                } else {
                                    poVar = poVar3;
                                    max2 = Math.max(iArr7[i32 + 1][i31], iArr7[i32][i31 + 1]);
                                }
                                iArr8[i31] = max2;
                                i31--;
                                i30 = i32;
                                poVar3 = poVar;
                            }
                            i30--;
                            iArr6 = iArr7;
                        } else {
                            int i33 = 0;
                            int i34 = 0;
                            while (i33 < i28 && i34 < i29) {
                                int i35 = i33;
                                int i36 = i11 + i35;
                                int i37 = i34;
                                int i38 = i11 + i37;
                                if (((po) arrayList15.get(i36)).b((po) arrayList12.get(i38))) {
                                    iArr[i36] = i38;
                                    iArr2[i38] = i36;
                                    i33 = i35 + 1;
                                    i34 = i37 + 1;
                                } else {
                                    int i39 = i35 + 1;
                                    int i40 = i37 + 1;
                                    if (iArr7[i39][i37] >= iArr7[i35][i40]) {
                                        i34 = i37;
                                        i33 = i39;
                                    } else {
                                        i33 = i35;
                                        i34 = i40;
                                    }
                                }
                            }
                        }
                    }
                }
                float textSize = staticLayout.getPaint().getTextSize() * qoVar.l * 1.0f;
                i3 = 0;
                int i41 = 0;
                while (i3 < size2) {
                    if (iArr2[i3] < 0) {
                        po poVar4 = (po) arrayList12.get(i3);
                        f2 = textSize;
                        Class cls2 = poVar4.b;
                        int i42 = poVar4.e;
                        int i43 = poVar4.d;
                        if (cls2 == null) {
                            int i44 = i43;
                            while (i43 < i42) {
                                int codePointAt3 = Character.codePointAt(text, i43);
                                int i45 = i43;
                                byte directionality = Character.getDirectionality(codePointAt3);
                                i9 = i3;
                                if (directionality != b && directionality != 2) {
                                    i43 = Character.charCount(codePointAt3) + i45;
                                    i3 = i9;
                                    b = 1;
                                }
                            }
                            i9 = i3;
                            int i46 = 0;
                            while (true) {
                                int i47 = i44;
                                if (i47 < i42) {
                                    int charCount2 = Character.charCount(Character.codePointAt(text, i47)) + i47;
                                    while (true) {
                                        if (charCount2 < i42) {
                                            i10 = i42;
                                            i44 = charCount2;
                                            if (Character.getType(text.charAt(charCount2)) == 6) {
                                                charCount2 = i44 + 1;
                                                i42 = i10;
                                            }
                                        } else {
                                            i10 = i42;
                                            i44 = charCount2;
                                        }
                                    }
                                    i46++;
                                    i42 = i10;
                                } else {
                                    i41 += i46;
                                }
                            }
                        } else {
                            i9 = i3;
                        }
                        i41++;
                    } else {
                        f2 = textSize;
                        i9 = i3;
                    }
                    i3 = i9 + 1;
                    textSize = f2;
                    b = 1;
                }
                float f3 = textSize;
                min = i41 <= 1 ? Math.min(qoVar.j, j12 / (i41 - 1)) : 0.0f;
                max = Math.max(110L, (long) (j13 * 0.45f));
                if (staticLayout3 != null) {
                    for (int i48 = 0; i48 < size; i48++) {
                        if (iArr[i48] < 0 && ((po) arrayList15.get(i48)).b == null) {
                            j3 = (long) (max * 0.7f);
                            long j14 = j;
                            i4 = 0;
                            while (true) {
                                j4 = max;
                                if (i4 >= size2) {
                                    float f4 = min;
                                    long j15 = j3;
                                    long j16 = j;
                                    long j17 = j16 + j15;
                                    if (j14 > j16) {
                                        arrayList6 = arrayList4;
                                        arrayList5 = arrayList14;
                                        j17 = Math.max(j17, Math.min(Math.max(1L, Math.round(f4)) + j14, j16 + j12 + 150));
                                    } else {
                                        arrayList5 = arrayList14;
                                        arrayList6 = arrayList4;
                                    }
                                    int i49 = 0;
                                    int i50 = 0;
                                    while (i49 < size2) {
                                        po poVar5 = (po) arrayList12.get(i49);
                                        int i51 = iArr2[i49];
                                        if (i51 >= 0) {
                                            po poVar6 = (po) arrayList15.get(i51);
                                            j5 = j17;
                                            int i52 = poVar6.c;
                                            float f5 = poVar6.i;
                                            i5 = i49;
                                            float f6 = poVar6.h;
                                            i6 = size2;
                                            int i53 = poVar5.c;
                                            arrayList9 = arrayList12;
                                            float f7 = poVar5.i;
                                            arrayList10 = arrayList15;
                                            float f8 = poVar5.h;
                                            boolean z5 = i52 == i53;
                                            if (Math.abs(f8 - f6) > 0.5f || Math.abs(f7 - f5) > 0.5f) {
                                                if (z5 && poVar5.b == null) {
                                                    float c2 = qoVar.c(poVar6.c(j16));
                                                    poVar5.j = cn.V1(poVar6.j, f6, c2);
                                                    poVar5.k = cn.V1(poVar6.k, f5, c2);
                                                    poVar5.l = cn.V1(poVar6.l, 1.0f, c2);
                                                    poVar5.m = cn.V1(poVar6.m, 1.0f, c2);
                                                    poVar5.n = j16;
                                                    poVar5.o = j13;
                                                    poVar5.p = j16 + j13;
                                                } else {
                                                    if (staticLayout3 != null) {
                                                        float c3 = qoVar.c(poVar6.c(j16));
                                                        long j18 = j16;
                                                        float V1 = cn.V1(poVar6.l, 1.0f, c3);
                                                        if (V1 > 0.01f) {
                                                            float V12 = cn.V1(poVar6.j, f6, c3);
                                                            float V13 = cn.V1(poVar6.k, f5, c3);
                                                            j16 = j18;
                                                            arrayList11 = arrayList6;
                                                            arrayList11.add(new oo(staticLayout3, poVar6.c, poVar6.f, poVar6.g, V12, V13, V13, V1, cn.V1(poVar6.m, 1.0f, c3), j18, j4));
                                                            poVar5.j = f8;
                                                            poVar5.k = f7;
                                                            poVar5.l = 0.0f;
                                                            poVar5.m = 1.0f;
                                                            poVar5.n = j16;
                                                            poVar5.o = j13;
                                                            poVar5.p = j16 + j13;
                                                            arrayList6 = arrayList11;
                                                            i7 = size;
                                                            j6 = j16;
                                                            j8 = j13;
                                                            charSequence = text;
                                                            s3 = s;
                                                        } else {
                                                            j16 = j18;
                                                        }
                                                    }
                                                    arrayList11 = arrayList6;
                                                    poVar5.j = f8;
                                                    poVar5.k = f7;
                                                    poVar5.l = 0.0f;
                                                    poVar5.m = 1.0f;
                                                    poVar5.n = j16;
                                                    poVar5.o = j13;
                                                    poVar5.p = j16 + j13;
                                                    arrayList6 = arrayList11;
                                                    i7 = size;
                                                    j6 = j16;
                                                    j8 = j13;
                                                    charSequence = text;
                                                    s3 = s;
                                                }
                                            } else if (poVar6.a(j16)) {
                                                poVar5.j = poVar6.j;
                                                poVar5.k = poVar6.k;
                                                poVar5.l = poVar6.l;
                                                poVar5.m = poVar6.m;
                                                poVar5.n = poVar6.n;
                                                poVar5.o = poVar6.o;
                                                poVar5.p = poVar6.p;
                                                poVar5.q = poVar6.q;
                                            }
                                            arrayList11 = arrayList6;
                                            arrayList6 = arrayList11;
                                            i7 = size;
                                            j6 = j16;
                                            j8 = j13;
                                            charSequence = text;
                                            s3 = s;
                                        } else {
                                            arrayList9 = arrayList12;
                                            j5 = j17;
                                            i5 = i49;
                                            arrayList10 = arrayList15;
                                            i6 = size2;
                                            ArrayList arrayList16 = arrayList6;
                                            Class cls3 = poVar5.b;
                                            int i54 = poVar5.d;
                                            int i55 = poVar5.e;
                                            if (cls3 == null) {
                                                int i56 = i55 - i54;
                                                byte b2 = 1;
                                                if (i56 > 1) {
                                                    int i57 = i54;
                                                    while (i57 < i55) {
                                                        int codePointAt4 = Character.codePointAt(text, i57);
                                                        int i58 = i57;
                                                        byte directionality2 = Character.getDirectionality(codePointAt4);
                                                        if (directionality2 != b2 && directionality2 != 2) {
                                                            i57 = Character.charCount(codePointAt4) + i58;
                                                            b2 = 1;
                                                        }
                                                    }
                                                    int i59 = poVar5.c;
                                                    i7 = size;
                                                    short s5 = s;
                                                    long j19 = s5;
                                                    ArrayList arrayList17 = new ArrayList(i56);
                                                    float lineTop = staticLayout.getLineTop(i59);
                                                    s3 = s5;
                                                    float lineBottom = staticLayout.getLineBottom(i59);
                                                    arrayList6 = arrayList16;
                                                    j6 = j16;
                                                    int i60 = i54;
                                                    int i61 = i50;
                                                    while (i60 < i55) {
                                                        int charCount3 = Character.charCount(Character.codePointAt(text, i60)) + i60;
                                                        while (true) {
                                                            if (charCount3 < i55) {
                                                                charSequence2 = text;
                                                                j9 = j13;
                                                                if (Character.getType(text.charAt(charCount3)) == 6) {
                                                                    charCount3++;
                                                                    text = charSequence2;
                                                                    j13 = j9;
                                                                }
                                                            } else {
                                                                j9 = j13;
                                                                charSequence2 = text;
                                                            }
                                                        }
                                                        qoVar.g.reset();
                                                        staticLayout.getSelectionPath(i60, charCount3, qoVar.g);
                                                        Path path = qoVar.g;
                                                        RectF rectF = qoVar.h;
                                                        path.computeBounds(rectF, true);
                                                        if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                                                            float primaryHorizontal = staticLayout.getPrimaryHorizontal(i60);
                                                            float lineRight = charCount3 >= staticLayout.getLineEnd(i59) ? staticLayout.getLineRight(i59) : staticLayout.getPrimaryHorizontal(charCount3);
                                                            i8 = i59;
                                                            rectF.set(Math.min(primaryHorizontal, lineRight), lineTop, Math.max(primaryHorizontal, lineRight), lineBottom);
                                                        } else {
                                                            i8 = i59;
                                                        }
                                                        if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                                                            float f9 = rectF.left;
                                                            if (i60 == i54) {
                                                                f9 = (float) Math.floor(f9);
                                                            }
                                                            float f10 = rectF.right;
                                                            if (charCount3 == i55) {
                                                                f10 = (float) Math.ceil(f10);
                                                            }
                                                            arrayList17.add(new no(new RectF(f9, lineTop, f10, lineBottom), f3, qoVar.m, j5 + Math.round(i61 * f4), j19));
                                                            i61++;
                                                        }
                                                        i60 = charCount3;
                                                        i59 = i8;
                                                        text = charSequence2;
                                                        j13 = j9;
                                                    }
                                                    j7 = j13;
                                                    charSequence = text;
                                                    if (arrayList17.isEmpty()) {
                                                        c = 0;
                                                        noVarArr = null;
                                                    } else {
                                                        c = 0;
                                                        noVarArr = (no[]) arrayList17.toArray(new no[0]);
                                                    }
                                                    if (noVarArr != null && noVarArr.length > 0) {
                                                        poVar5.q = noVarArr;
                                                        long j20 = noVarArr[c].f;
                                                        poVar5.n = j20;
                                                        long j21 = noVarArr[noVarArr.length - 1].f + noVarArr[noVarArr.length - 1].g;
                                                        poVar5.p = j21;
                                                        poVar5.o = j21 - j20;
                                                        poVar5.l = 0.0f;
                                                        i50 += noVarArr.length;
                                                        j8 = j7;
                                                    }
                                                    poVar5.j = poVar5.h;
                                                    poVar5.k = poVar5.i + f3;
                                                    poVar5.l = 0.0f;
                                                    poVar5.m = 1.0f - qoVar.m;
                                                    long round = j5 + Math.round(i50 * f4);
                                                    poVar5.n = round;
                                                    j8 = j7;
                                                    poVar5.o = j8;
                                                    poVar5.p = round + j8;
                                                    i50++;
                                                }
                                            }
                                            arrayList6 = arrayList16;
                                            i7 = size;
                                            j6 = j16;
                                            j7 = j13;
                                            charSequence = text;
                                            s3 = s;
                                            poVar5.j = poVar5.h;
                                            poVar5.k = poVar5.i + f3;
                                            poVar5.l = 0.0f;
                                            poVar5.m = 1.0f - qoVar.m;
                                            long round2 = j5 + Math.round(i50 * f4);
                                            poVar5.n = round2;
                                            j8 = j7;
                                            poVar5.o = j8;
                                            poVar5.p = round2 + j8;
                                            i50++;
                                        }
                                        size = i7;
                                        i49 = i5 + 1;
                                        j13 = j8;
                                        s = s3;
                                        j16 = j6;
                                        j17 = j5;
                                        size2 = i6;
                                        arrayList12 = arrayList9;
                                        arrayList15 = arrayList10;
                                        text = charSequence;
                                    }
                                    ArrayList arrayList18 = arrayList12;
                                    ArrayList arrayList19 = arrayList15;
                                    int i62 = size;
                                    long j22 = j16;
                                    CharSequence charSequence5 = text;
                                    if (staticLayout3 != null) {
                                        int i63 = 0;
                                        while (i63 < i62) {
                                            if (iArr[i63] >= 0) {
                                                arrayList8 = arrayList6;
                                                arrayList7 = arrayList19;
                                            } else {
                                                arrayList7 = arrayList19;
                                                po poVar7 = (po) arrayList7.get(i63);
                                                long j23 = j22;
                                                float c4 = qoVar.c(poVar7.c(j23));
                                                float V14 = cn.V1(poVar7.l, 1.0f, c4);
                                                if (V14 <= 0.01f) {
                                                    j22 = j23;
                                                    arrayList8 = arrayList6;
                                                } else {
                                                    float V15 = cn.V1(poVar7.j, poVar7.h, c4);
                                                    float V16 = cn.V1(poVar7.k, poVar7.i, c4);
                                                    j22 = j23;
                                                    oo ooVar = new oo(staticLayout3, poVar7.c, poVar7.f, poVar7.g, V15, V16, V16, V14, cn.V1(poVar7.m, 1.0f, c4), j22, j4);
                                                    arrayList8 = arrayList6;
                                                    arrayList8.add(ooVar);
                                                }
                                            }
                                            i63++;
                                            arrayList19 = arrayList7;
                                            arrayList6 = arrayList8;
                                        }
                                    }
                                    qoVar.c = staticLayout;
                                    qoVar.d = charSequence5;
                                    arrayList5.clear();
                                    arrayList5.addAll(arrayList18);
                                    qoVar.invalidateSelf();
                                    return;
                                }
                                int i64 = iArr2[i4];
                                if (i64 < 0) {
                                    f = min;
                                    j10 = j3;
                                    j11 = j;
                                } else {
                                    po poVar8 = (po) arrayList15.get(i64);
                                    j10 = j3;
                                    j11 = j;
                                    if (poVar8.a(j11)) {
                                        no[] noVarArr2 = poVar8.q;
                                        f = min;
                                        long j24 = (noVarArr2 == null || noVarArr2.length <= 0) ? poVar8.n : noVarArr2[noVarArr2.length - 1].f;
                                        if (j24 > j14) {
                                            j14 = j24;
                                        }
                                    } else {
                                        f = min;
                                    }
                                }
                                i4++;
                                j = j11;
                                j3 = j10;
                                max = j4;
                                min = f;
                            }
                        }
                    }
                }
                j3 = 0;
                long j142 = j;
                i4 = 0;
                while (true) {
                    j4 = max;
                    if (i4 >= size2) {
                    }
                    i4++;
                    j = j11;
                    j3 = j10;
                    max = j4;
                    min = f;
                }
            }
        }
        arrayList4 = arrayList13;
        float textSize2 = staticLayout.getPaint().getTextSize() * qoVar.l * 1.0f;
        i3 = 0;
        int i412 = 0;
        while (i3 < size2) {
        }
        float f32 = textSize2;
        min = i412 <= 1 ? Math.min(qoVar.j, j12 / (i412 - 1)) : 0.0f;
        max = Math.max(110L, (long) (j13 * 0.45f));
        if (staticLayout3 != null) {
        }
        j3 = 0;
        long j1422 = j;
        i4 = 0;
        while (true) {
            j4 = max;
            if (i4 >= size2) {
            }
            i4++;
            j = j11;
            j3 = j10;
            max = j4;
            min = f;
        }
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
        this.o = Math.max(0, Math.min(j38.d4, i));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
