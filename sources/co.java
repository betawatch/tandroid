// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import android.util.LongSparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class co extends ReplacementSpan {
    private static boolean lockPositionChanging;
    private boolean animateChanges;
    public int cacheType;
    public TLRPC.Document document;
    public String documentAbsolutePath;
    public long documentId;
    public String emoji;
    public float extraScale;
    private Paint.FontMetricsInt fontMetrics;
    public boolean fromEmojiKeyboard;
    public boolean full;
    public boolean invert;
    private boolean isAdded;
    private boolean isRemoved;
    float lastDrawnCx;
    float lastDrawnCy;
    protected int measuredSize;
    private int minimumLineHeight;
    private ValueAnimator moveAnimator;
    boolean positionChanged;
    private boolean preserveFontMetrics;
    private boolean recordPositions;
    private Runnable removedAction;
    private float scale;
    private ValueAnimator scaleAnimator;
    public float size;
    boolean spanDrawn;
    public boolean standard;
    public boolean top;

    public co(long j, float f, Paint.FontMetricsInt fontMetricsInt) {
        this.extraScale = 1.0f;
        this.full = false;
        this.top = false;
        this.invert = false;
        this.size = cn.M(20.0f);
        this.cacheType = -1;
        this.recordPositions = true;
        this.documentId = j;
        this.scale = f;
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = cn.M(20.0f);
            }
        }
    }

    public static void applyFontMetricsForString(CharSequence charSequence, Paint paint) {
        if (charSequence instanceof Spannable) {
            co[] coVarArr = (co[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), co.class);
            if (coVarArr != null) {
                for (co coVar : coVarArr) {
                    coVar.applyFontMetrics(paint.getFontMetricsInt());
                }
            }
        }
    }

    public static co cloneSpan(co coVar, Paint.FontMetricsInt fontMetricsInt) {
        co coVar2;
        TLRPC.Document document = coVar.document;
        if (document != null) {
            coVar2 = new co(document, coVar.scale, fontMetricsInt != null ? fontMetricsInt : coVar.fontMetrics);
        } else {
            coVar2 = new co(coVar.documentId, coVar.scale, fontMetricsInt != null ? fontMetricsInt : coVar.fontMetrics);
        }
        if (fontMetricsInt != null) {
            coVar2.size = coVar.size;
        }
        coVar2.fromEmojiKeyboard = coVar.fromEmojiKeyboard;
        coVar2.isAdded = coVar.isAdded;
        coVar2.isRemoved = coVar.isRemoved;
        return coVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.text.SpannableString] */
    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt, float f) {
        co[] coVarArr;
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0 && ((coVarArr = (co[]) spanned.getSpans(0, spanned.length(), co.class)) == null || coVarArr.length > 0)) {
            charSequence = new SpannableString(spanned);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                CharacterStyle characterStyle = characterStyleArr[i2];
                if (characterStyle != null && (characterStyle instanceof co)) {
                    int spanStart = spanned.getSpanStart(characterStyle);
                    int spanEnd = spanned.getSpanEnd(characterStyleArr[i2]);
                    co coVar = (co) characterStyleArr[i2];
                    charSequence.removeSpan(coVar);
                    co cloneSpan = cloneSpan(coVar, fontMetricsInt);
                    if (i != -1) {
                        cloneSpan.cacheType = i;
                    }
                    cloneSpan.scale = coVar.scale * f;
                    charSequence.setSpan(cloneSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return charSequence;
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, yn ynVar, float f, List<y8b> list, float f2, float f3, float f4, float f5, ColorFilter colorFilter) {
        boolean z;
        float f6;
        float f7;
        if (canvas == null || layout == null || ynVar == null) {
            return;
        }
        ArrayList arrayList = ynVar.c;
        if (u24.m == 0.0f && f == 0.0f) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(0.0f, u24.m + cn.M(20.0f * f));
            z = true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                break;
            }
            ao aoVar = (ao) arrayList.get(i);
            if (aoVar.a == layout) {
                ArrayList arrayList2 = aoVar.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    xn xnVar = (xn) arrayList2.get(i2);
                    if (xnVar != null) {
                        rn rnVar = xnVar.f;
                        if (rnVar != null) {
                            rnVar.setColorFilter(colorFilter);
                        }
                        co coVar = xnVar.d;
                        if (coVar.spanDrawn) {
                            float f8 = coVar.measuredSize / 2.0f;
                            float f9 = coVar.lastDrawnCx;
                            float f10 = coVar.lastDrawnCy;
                            xnVar.e.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
                            if (list == null || list.isEmpty() || !xnVar.w) {
                                f6 = 0.0f;
                                f7 = 1.0f;
                            } else {
                                f6 = 0.0f;
                                f7 = Math.max(0.0f, list.get(0).n);
                            }
                            xnVar.r = f4;
                            xnVar.s = f7;
                            if (f2 != f6 || f3 != f6) {
                                Rect rect = xnVar.e;
                                if (rect.bottom < f2 || rect.top > f3) {
                                    xnVar.n = true;
                                }
                            }
                            xnVar.n = false;
                            rn rnVar2 = xnVar.f;
                            if (rnVar2 == null) {
                                if (xnVar.h != null) {
                                    float extraScale = xnVar.d.getExtraScale();
                                    xnVar.h.setAlpha((int) (xnVar.s * 255.0f * f5));
                                    xnVar.h.setBounds(xnVar.e);
                                    if (extraScale != 1.0f || xnVar.d.invert) {
                                        canvas.save();
                                        canvas.scale((xnVar.d.invert ? -1 : 1) * extraScale, extraScale, xnVar.e.centerX(), xnVar.e.centerY());
                                        xnVar.h.draw(canvas);
                                        canvas.restore();
                                    } else {
                                        xnVar.h.draw(canvas);
                                    }
                                }
                            } else if (rnVar2.k != null) {
                                rnVar2.setColorFilter(colorFilter == null ? l8c.p3 : colorFilter);
                                xnVar.f.p(currentTimeMillis);
                                float extraScale2 = xnVar.d.getExtraScale();
                                if (extraScale2 != 1.0f || xnVar.d.invert) {
                                    canvas.save();
                                    canvas.scale((xnVar.d.invert ? -1 : 1) * extraScale2, extraScale2, xnVar.e.centerX(), xnVar.e.centerY());
                                    rn rnVar3 = xnVar.f;
                                    Rect rect2 = xnVar.e;
                                    float f11 = xnVar.s * f5;
                                    in inVar = rnVar3.k;
                                    if (inVar != null) {
                                        inVar.i0(rect2);
                                        rnVar3.k.setAlpha(f11);
                                        rnVar3.k.g(canvas);
                                    }
                                    canvas.restore();
                                } else {
                                    rn rnVar4 = xnVar.f;
                                    Rect rect3 = xnVar.e;
                                    float f12 = xnVar.s * f5;
                                    in inVar2 = rnVar4.k;
                                    if (inVar2 != null) {
                                        inVar2.i0(rect3);
                                        rnVar4.k.setAlpha(f12);
                                        rnVar4.k.g(canvas);
                                    }
                                }
                                co coVar2 = xnVar.d;
                                if (coVar2.moveAnimator != null || coVar2.scaleAnimator != null) {
                                    xnVar.invalidate();
                                }
                            }
                        }
                    }
                }
            } else {
                i++;
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public static boolean g(Layout layout, int i, int i2) {
        if (layout.getText() instanceof Spanned) {
            d7c[] d7cVarArr = (d7c[]) ((Spanned) layout.getText()).getSpans(Math.max(0, i), Math.min(layout.getText().length() - 1, i2), d7c.class);
            for (int i3 = 0; d7cVarArr != null && i3 < d7cVarArr.length; i3++) {
                d7c d7cVar = d7cVarArr[i3];
                if (d7cVar != null && d7cVar.b()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static CharSequence onlyEmojiSpans(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), CharacterStyle.class)) {
            if (!(characterStyle instanceof co) && !(characterStyle instanceof r24)) {
                spannableStringBuilder.removeSpan(characterStyle);
            }
        }
        return spannableStringBuilder;
    }

    public static void release(View view, LongSparseArray<rn> longSparseArray) {
        if (longSparseArray == null) {
            return;
        }
        for (int i = 0; i < longSparseArray.size(); i++) {
            rn valueAt = longSparseArray.valueAt(i);
            if (valueAt != null) {
                valueAt.o(view);
            }
        }
        longSparseArray.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static yn update(int i, View view, boolean z, yn ynVar, boolean z2, Layout... layoutArr) {
        int i2;
        int i3;
        co[] coVarArr;
        int i4;
        xn xnVar;
        int i5;
        int i6;
        yn ynVar2 = ynVar;
        Paint.FontMetricsInt fontMetricsInt = null;
        int i7 = 0;
        if (layoutArr == null || layoutArr.length <= 0) {
            if (ynVar2 == null) {
                return null;
            }
            ArrayList arrayList = ynVar2.a;
            arrayList.clear();
            while (arrayList.size() > 0) {
                ynVar2.b(0);
            }
            return null;
        }
        int i8 = 0;
        while (i8 < layoutArr.length) {
            Layout layout = layoutArr[i8];
            if (layout == null || !(layout.getText() instanceof Spanned)) {
                i3 = i8;
                coVarArr = null;
            } else {
                Spanned spanned = (Spanned) layout.getText();
                coVarArr = (co[]) spanned.getSpans(i7, spanned.length(), co.class);
                int i9 = i7;
                while (coVarArr != null && i9 < coVarArr.length) {
                    co coVar = coVarArr[i9];
                    if (coVar == null) {
                        i5 = i8;
                    } else {
                        if (z2 && (layout.getText() instanceof Spannable)) {
                            int spanStart = spanned.getSpanStart(coVar);
                            int spanEnd = spanned.getSpanEnd(coVar);
                            Spannable spannable = (Spannable) spanned;
                            spannable.removeSpan(coVar);
                            coVar = cloneSpan(coVar, fontMetricsInt);
                            coVarArr[i9] = coVar;
                            spannable.setSpan(coVar, spanStart, spanEnd, 33);
                        }
                        if (ynVar2 == null) {
                            ynVar2 = new yn();
                            ynVar2.a = new ArrayList();
                            ynVar2.b = new HashMap();
                            ynVar2.c = new ArrayList();
                        }
                        ArrayList arrayList2 = ynVar2.a;
                        int i10 = i7;
                        while (true) {
                            if (i10 >= arrayList2.size()) {
                                xnVar = fontMetricsInt;
                                break;
                            }
                            if (((xn) arrayList2.get(i10)).d == coVar && ((xn) arrayList2.get(i10)).c == layout) {
                                xnVar = (xn) arrayList2.get(i10);
                                break;
                            }
                            i10++;
                        }
                        if (xnVar == 0) {
                            xn xnVar2 = new xn(view, z);
                            xnVar2.c = layout;
                            if (coVar.standard) {
                                i6 = 8;
                            } else {
                                i6 = coVar.cacheType;
                                if (i6 < 0) {
                                    i6 = i;
                                }
                            }
                            if (coVar.documentAbsolutePath != null) {
                                i5 = i8;
                                xnVar2.f = rn.m(hwc.w0, coVar.getDocumentId(), coVar.documentAbsolutePath, i6);
                            } else {
                                i5 = i8;
                                TLRPC.Document document = coVar.document;
                                if (document != null) {
                                    xnVar2.f = rn.l(hwc.w0, i6, document);
                                } else {
                                    long j = coVar.documentId;
                                    if (j != 0) {
                                        xnVar2.f = rn.m(hwc.w0, j, null, i6);
                                    }
                                }
                            }
                            int i11 = coVar.cacheType;
                            if ((i11 == 20 || i11 == 21) && !TextUtils.isEmpty(coVar.emoji)) {
                                rn rnVar = xnVar2.f;
                                String str = coVar.emoji;
                                if (rnVar != null) {
                                    rnVar.q(str);
                                } else {
                                    xnVar2.h = u24.g(str);
                                }
                            }
                            xnVar2.w = g(layout, spanned.getSpanStart(coVar), spanned.getSpanEnd(coVar));
                            xnVar2.e = new Rect();
                            xnVar2.d = coVar;
                            arrayList2.add(xnVar2);
                            HashMap hashMap = ynVar2.b;
                            ao aoVar = (ao) hashMap.get(layout);
                            if (aoVar == null) {
                                aoVar = new ao();
                                aoVar.b = new ArrayList();
                                aoVar.a = layout;
                                hashMap.put(layout, aoVar);
                                ynVar2.c.add(aoVar);
                            }
                            aoVar.b.add(xnVar2);
                            rn rnVar2 = xnVar2.f;
                            if (rnVar2 != null) {
                                rnVar2.a(xnVar2);
                            }
                        } else {
                            i5 = i8;
                            xnVar.w = g(layout, spanned.getSpanStart(coVar), spanned.getSpanEnd(coVar));
                        }
                    }
                    i9++;
                    i8 = i5;
                    fontMetricsInt = null;
                    i7 = 0;
                }
                i3 = i8;
            }
            if (ynVar2 != null) {
                ArrayList arrayList3 = ynVar2.a;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    if (((xn) arrayList3.get(i12)).c == layout) {
                        co coVar2 = ((xn) arrayList3.get(i12)).d;
                        while (coVarArr != null && i4 < coVarArr.length) {
                            i4 = coVarArr[i4] != coVar2 ? i4 + 1 : 0;
                        }
                        ynVar2.b(i12);
                        i12--;
                    }
                    i12++;
                }
            }
            i8 = i3 + 1;
            fontMetricsInt = null;
            i7 = 0;
        }
        if (ynVar2 != null) {
            ArrayList arrayList4 = ynVar2.a;
            int i13 = 0;
            while (i13 < arrayList4.size()) {
                Layout layout2 = ((xn) arrayList4.get(i13)).c;
                while (true) {
                    if (i2 >= layoutArr.length) {
                        ynVar2.b(i13);
                        i13--;
                        break;
                    }
                    i2 = layoutArr[i2] != layout2 ? i2 + 1 : 0;
                }
                i13++;
            }
        }
        return ynVar2;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i) {
        this.fontMetrics = fontMetricsInt;
        this.cacheType = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0029, code lost:
    
        if (r11 != 0.0f) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    @Override // android.text.style.ReplacementSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        if (!this.recordPositions) {
            return;
        }
        this.spanDrawn = true;
        float f2 = (this.measuredSize / 2.0f) + f;
        float f3 = ((i5 - i3) / 2.0f) + i3;
        float f4 = this.lastDrawnCy;
        if (f3 == f4 || f4 == 0.0f) {
            float f5 = this.lastDrawnCx;
            if (f2 != f5) {
            }
            if (lockPositionChanging) {
                if (f2 == this.lastDrawnCx && f3 == f4) {
                    return;
                }
                this.lastDrawnCx = f2;
                this.lastDrawnCy = f3;
                this.positionChanged = true;
                return;
            }
            return;
        }
        if (this.moveAnimator != null) {
            return;
        }
        if (this.animateChanges) {
            this.animateChanges = false;
            float f6 = this.lastDrawnCx;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.moveAnimator = ofFloat;
            ofFloat.addUpdateListener(new vn(this, f4, f3, f6, f2, (byte) 0));
            this.moveAnimator.addListener(new wn(this, (byte) 2));
            this.moveAnimator.setDuration(140L);
            this.moveAnimator.setInterpolator(m93.f);
            this.moveAnimator.start();
            return;
        }
        if (lockPositionChanging) {
        }
    }

    public long getDocumentId() {
        TLRPC.Document document = this.document;
        return document != null ? document.id : this.documentId;
    }

    public float getExtraScale() {
        final byte b = 1;
        final byte b2 = 0;
        if (this.isAdded) {
            lockPositionChanging = true;
            this.isAdded = false;
            this.extraScale = 0.0f;
            ValueAnimator valueAnimator = this.scaleAnimator;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.scaleAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.extraScale, 1.0f);
            this.scaleAnimator = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: un
                public final /* synthetic */ co b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b2;
                    co coVar = this.b;
                    switch (b3) {
                        case 0:
                            coVar.h(valueAnimator2);
                            break;
                        default:
                            coVar.i(valueAnimator2);
                            break;
                    }
                }
            });
            this.scaleAnimator.addListener(new wn(this, b2));
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.setInterpolator(m93.f);
            this.scaleAnimator.start();
        } else if (this.isRemoved) {
            this.isRemoved = false;
            this.extraScale = 1.0f;
            ValueAnimator valueAnimator2 = this.scaleAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllListeners();
                this.scaleAnimator.cancel();
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.extraScale, 0.0f);
            this.scaleAnimator = ofFloat2;
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: un
                public final /* synthetic */ co b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b;
                    co coVar = this.b;
                    switch (b3) {
                        case 0:
                            coVar.h(valueAnimator22);
                            break;
                        default:
                            coVar.i(valueAnimator22);
                            break;
                    }
                }
            });
            this.scaleAnimator.addListener(new wn(this, b));
            this.scaleAnimator.setInterpolator(m93.f);
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.start();
        }
        return this.extraScale;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Paint.FontMetricsInt fontMetricsInt2 = fontMetricsInt;
        boolean z = this.preserveFontMetrics && fontMetricsInt2 != null;
        if (z) {
            i3 = fontMetricsInt2.top;
            i4 = fontMetricsInt2.ascent;
            i5 = fontMetricsInt2.descent;
            i6 = fontMetricsInt2.bottom;
            i7 = fontMetricsInt2.leading;
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (fontMetricsInt2 == null && this.top) {
            fontMetricsInt2 = paint.getFontMetricsInt();
        }
        if (fontMetricsInt2 == null) {
            i8 = 0;
            i9 = 0;
        } else {
            i8 = fontMetricsInt2.ascent;
            i9 = fontMetricsInt2.descent;
        }
        Paint.FontMetricsInt fontMetricsInt3 = this.fontMetrics;
        float f = this.size;
        if (fontMetricsInt3 == null) {
            int i10 = (int) f;
            int M = cn.M(8.0f);
            int M2 = cn.M(10.0f);
            if (fontMetricsInt2 != null) {
                float f2 = (-M2) - M;
                float f3 = this.scale;
                fontMetricsInt2.top = (int) (f2 * f3);
                float f4 = M2 - M;
                fontMetricsInt2.bottom = (int) (f4 * f3);
                fontMetricsInt2.ascent = (int) (f2 * f3);
                fontMetricsInt2.descent = (int) (f4 * f3);
                fontMetricsInt2.leading = 0;
            }
            this.measuredSize = (int) (i10 * this.scale);
        } else {
            this.measuredSize = (int) (f * this.scale);
            if (fontMetricsInt2 != null) {
                if (this.full) {
                    float abs = Math.abs(this.fontMetrics.top) + Math.abs(fontMetricsInt3.bottom);
                    fontMetricsInt2.ascent = (int) Math.ceil((this.fontMetrics.top / abs) * this.measuredSize);
                    fontMetricsInt2.descent = (int) Math.ceil((this.fontMetrics.bottom / abs) * this.measuredSize);
                    fontMetricsInt2.top = (int) Math.ceil((this.fontMetrics.top / abs) * this.measuredSize);
                    fontMetricsInt2.bottom = (int) Math.ceil((this.fontMetrics.bottom / abs) * this.measuredSize);
                } else {
                    fontMetricsInt2.ascent = fontMetricsInt3.ascent;
                    fontMetricsInt2.descent = fontMetricsInt3.descent;
                    fontMetricsInt2.top = fontMetricsInt3.top;
                    fontMetricsInt2.bottom = fontMetricsInt3.bottom;
                }
            }
        }
        if (fontMetricsInt2 != null && this.top) {
            int i11 = fontMetricsInt2.ascent;
            int i12 = fontMetricsInt2.descent;
            int i13 = ((i9 - i12) + (i8 - i11)) / 2;
            fontMetricsInt2.ascent = i11 + i13;
            fontMetricsInt2.descent = i12 - i13;
        }
        if (z) {
            fontMetricsInt2.top = i3;
            fontMetricsInt2.ascent = i4;
            fontMetricsInt2.descent = i5;
            fontMetricsInt2.bottom = i6;
            fontMetricsInt2.leading = i7;
            int i14 = this.minimumLineHeight;
            int i15 = i5 - i4;
            if (i14 > i15) {
                int i16 = i14 - i15;
                int i17 = (i16 + 1) / 2;
                int i18 = i4 - i17;
                fontMetricsInt2.ascent = i18;
                fontMetricsInt2.descent = i5 + (i16 - i17);
                fontMetricsInt2.top = Math.min(i3, i18);
                fontMetricsInt2.bottom = Math.max(fontMetricsInt2.bottom, fontMetricsInt2.descent);
            }
        }
        return Math.max(0, this.measuredSize - 1);
    }

    public final /* synthetic */ void h(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = cn.V1(0.2f, 1.0f, floatValue);
        lockPositionChanging = false;
    }

    public final /* synthetic */ void i(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = cn.V1(0.0f, 1.0f, floatValue);
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(this.fontMetrics.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = cn.M(20.0f);
            }
        }
    }

    public void setAdded() {
        this.isAdded = true;
        this.extraScale = 0.0f;
    }

    public void setAnimateChanges() {
        this.animateChanges = true;
    }

    public co setMinimumLineHeight(int i) {
        this.minimumLineHeight = i;
        return this;
    }

    public co setPreserveFontMetrics(boolean z) {
        this.preserveFontMetrics = z;
        return this;
    }

    public void setRemoved(Runnable runnable) {
        this.removedAction = runnable;
        this.isRemoved = true;
        this.extraScale = 1.0f;
    }

    public co setSize(int i) {
        this.size = i;
        return this;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
    }

    public static void release(View view, yn ynVar) {
        if (ynVar != null) {
            while (ynVar.a.size() > 0) {
                ynVar.b(0);
            }
        }
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        this.fontMetrics = fontMetricsInt;
        this.size = i;
        this.cacheType = i2;
    }

    public co(TLRPC.Document document, float f, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, f, fontMetricsInt);
        this.document = document;
    }

    public co(long j, Paint.FontMetricsInt fontMetricsInt) {
        this(j, 1.2f, fontMetricsInt);
    }

    public co(TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, 1.2f, fontMetricsInt);
        this.document = document;
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i) {
        return cloneSpans(charSequence, i, null);
    }

    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt) {
        return cloneSpans(charSequence, i, fontMetricsInt, 1.0f);
    }

    public static CharSequence cloneSpans(CharSequence charSequence) {
        return cloneSpans(charSequence, -1, null);
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, yn ynVar, float f, List<y8b> list, float f2, float f3, float f4, float f5) {
        drawAnimatedEmojis(canvas, layout, ynVar, f, list, f2, f3, f4, f5, null);
    }

    public static yn update(int i, View view, yn ynVar, ArrayList<ci7> arrayList, boolean z) {
        return update(i, view, false, ynVar, arrayList, z);
    }

    public static yn update(int i, View view, boolean z, yn ynVar, ArrayList<ci7> arrayList) {
        return update(i, view, z, ynVar, arrayList, false);
    }

    public static yn update(int i, View view, boolean z, yn ynVar, ArrayList<ci7> arrayList, boolean z2) {
        Layout[] layoutArr = new Layout[arrayList == null ? 0 : arrayList.size()];
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                layoutArr[i2] = arrayList.get(i2).e;
            }
        }
        return update(i, view, z, ynVar, z2, layoutArr);
    }

    public static yn update(int i, View view, yn ynVar, Layout... layoutArr) {
        return update(i, view, false, ynVar, layoutArr);
    }

    public static yn update(int i, View view, boolean z, yn ynVar, Layout... layoutArr) {
        return update(i, view, z, ynVar, false, layoutArr);
    }

    public static yn update(int i, View view, yn ynVar, ArrayList<ci7> arrayList) {
        return update(i, view, ynVar, arrayList, false);
    }

    public static LongSparseArray<rn> update(View view, co[] coVarArr, LongSparseArray<rn> longSparseArray) {
        return update(0, view, coVarArr, longSparseArray);
    }

    public static LongSparseArray<rn> update(int i, View view, co[] coVarArr, LongSparseArray<rn> longSparseArray) {
        int i2;
        rn m;
        int i3;
        if (coVarArr == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            rn rnVar = longSparseArray.get(keyAt);
            if (rnVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (co coVar : coVarArr) {
                    i3 = (coVar == null || coVar.getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                rnVar.o(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (co coVar2 : coVarArr) {
            if (coVar2 != null && longSparseArray.get(coVar2.getDocumentId()) == null) {
                if (coVar2.standard) {
                    i2 = 8;
                } else {
                    i2 = coVar2.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                TLRPC.Document document = coVar2.document;
                int i5 = hwc.w0;
                if (document != null) {
                    m = rn.l(i5, i2, document);
                } else {
                    m = rn.m(i5, coVar2.documentId, null, i2);
                }
                m.b(view);
                longSparseArray.put(coVar2.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }

    public static LongSparseArray<rn> update(View view, ArrayList<co> arrayList, LongSparseArray<rn> longSparseArray) {
        return update(0, view, arrayList, longSparseArray);
    }

    public static LongSparseArray<rn> update(int i, View view, ArrayList<co> arrayList, LongSparseArray<rn> longSparseArray) {
        int i2;
        int i3;
        if (arrayList == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            rn rnVar = longSparseArray.get(keyAt);
            if (rnVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (0; i3 < arrayList.size(); i3 + 1) {
                    i3 = (arrayList.get(i3) == null || arrayList.get(i3).getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                rnVar.b(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            co coVar = arrayList.get(i5);
            if (coVar != null && longSparseArray.get(coVar.getDocumentId()) == null) {
                if (coVar.standard) {
                    i2 = 8;
                } else {
                    i2 = coVar.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                rn m = rn.m(hwc.w0, coVar.documentId, null, i2);
                m.b(view);
                longSparseArray.put(coVar.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }
}
