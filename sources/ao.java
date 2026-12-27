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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ao extends ReplacementSpan {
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

    public ao(long j, float f, Paint.FontMetricsInt fontMetricsInt) {
        this.extraScale = 1.0f;
        this.full = false;
        this.top = false;
        this.invert = false;
        this.size = an.M(20.0f);
        this.cacheType = -1;
        this.recordPositions = true;
        this.documentId = j;
        this.scale = f;
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = an.M(20.0f);
            }
        }
    }

    public static void applyFontMetricsForString(CharSequence charSequence, Paint paint) {
        if (charSequence instanceof Spannable) {
            ao[] aoVarArr = (ao[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), ao.class);
            if (aoVarArr != null) {
                for (ao aoVar : aoVarArr) {
                    aoVar.applyFontMetrics(paint.getFontMetricsInt());
                }
            }
        }
    }

    public static ao cloneSpan(ao aoVar, Paint.FontMetricsInt fontMetricsInt) {
        ao aoVar2;
        TLRPC.Document document = aoVar.document;
        if (document != null) {
            aoVar2 = new ao(document, aoVar.scale, fontMetricsInt != null ? fontMetricsInt : aoVar.fontMetrics);
        } else {
            aoVar2 = new ao(aoVar.documentId, aoVar.scale, fontMetricsInt != null ? fontMetricsInt : aoVar.fontMetrics);
        }
        if (fontMetricsInt != null) {
            aoVar2.size = aoVar.size;
        }
        aoVar2.fromEmojiKeyboard = aoVar.fromEmojiKeyboard;
        aoVar2.isAdded = aoVar.isAdded;
        aoVar2.isRemoved = aoVar.isRemoved;
        return aoVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.text.SpannableString] */
    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt, float f) {
        ao[] aoVarArr;
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0 && ((aoVarArr = (ao[]) spanned.getSpans(0, spanned.length(), ao.class)) == null || aoVarArr.length > 0)) {
            charSequence = new SpannableString(spanned);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                CharacterStyle characterStyle = characterStyleArr[i2];
                if (characterStyle != null && (characterStyle instanceof ao)) {
                    int spanStart = spanned.getSpanStart(characterStyle);
                    int spanEnd = spanned.getSpanEnd(characterStyleArr[i2]);
                    ao aoVar = (ao) characterStyleArr[i2];
                    charSequence.removeSpan(aoVar);
                    ao cloneSpan = cloneSpan(aoVar, fontMetricsInt);
                    if (i != -1) {
                        cloneSpan.cacheType = i;
                    }
                    cloneSpan.scale = aoVar.scale * f;
                    charSequence.setSpan(cloneSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return charSequence;
    }

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, wn wnVar, float f, List<s7b> list, float f2, float f3, float f4, float f5, ColorFilter colorFilter) {
        boolean z;
        float f6;
        float f7;
        if (canvas == null || layout == null || wnVar == null) {
            return;
        }
        ArrayList arrayList = wnVar.c;
        if (o24.m == 0.0f && f == 0.0f) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(0.0f, o24.m + an.M(20.0f * f));
            z = true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                break;
            }
            yn ynVar = (yn) arrayList.get(i);
            if (ynVar.a == layout) {
                ArrayList arrayList2 = ynVar.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    vn vnVar = (vn) arrayList2.get(i2);
                    if (vnVar != null) {
                        pn pnVar = vnVar.f;
                        if (pnVar != null) {
                            pnVar.setColorFilter(colorFilter);
                        }
                        ao aoVar = vnVar.d;
                        if (aoVar.spanDrawn) {
                            float f8 = aoVar.measuredSize / 2.0f;
                            float f9 = aoVar.lastDrawnCx;
                            float f10 = aoVar.lastDrawnCy;
                            vnVar.e.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
                            if (list == null || list.isEmpty() || !vnVar.w) {
                                f6 = 0.0f;
                                f7 = 1.0f;
                            } else {
                                f6 = 0.0f;
                                f7 = Math.max(0.0f, list.get(0).n);
                            }
                            vnVar.r = f4;
                            vnVar.s = f7;
                            if (f2 != f6 || f3 != f6) {
                                Rect rect = vnVar.e;
                                if (rect.bottom < f2 || rect.top > f3) {
                                    vnVar.n = true;
                                }
                            }
                            vnVar.n = false;
                            pn pnVar2 = vnVar.f;
                            if (pnVar2 == null) {
                                if (vnVar.h != null) {
                                    float extraScale = vnVar.d.getExtraScale();
                                    vnVar.h.setAlpha((int) (vnVar.s * 255.0f * f5));
                                    vnVar.h.setBounds(vnVar.e);
                                    if (extraScale != 1.0f || vnVar.d.invert) {
                                        canvas.save();
                                        canvas.scale((vnVar.d.invert ? -1 : 1) * extraScale, extraScale, vnVar.e.centerX(), vnVar.e.centerY());
                                        vnVar.h.draw(canvas);
                                        canvas.restore();
                                    } else {
                                        vnVar.h.draw(canvas);
                                    }
                                }
                            } else if (pnVar2.k != null) {
                                pnVar2.setColorFilter(colorFilter == null ? fqd.p3 : colorFilter);
                                vnVar.f.p(currentTimeMillis);
                                float extraScale2 = vnVar.d.getExtraScale();
                                if (extraScale2 != 1.0f || vnVar.d.invert) {
                                    canvas.save();
                                    canvas.scale((vnVar.d.invert ? -1 : 1) * extraScale2, extraScale2, vnVar.e.centerX(), vnVar.e.centerY());
                                    pn pnVar3 = vnVar.f;
                                    Rect rect2 = vnVar.e;
                                    float f11 = vnVar.s * f5;
                                    gn gnVar = pnVar3.k;
                                    if (gnVar != null) {
                                        gnVar.i0(rect2);
                                        pnVar3.k.setAlpha(f11);
                                        pnVar3.k.g(canvas);
                                    }
                                    canvas.restore();
                                } else {
                                    pn pnVar4 = vnVar.f;
                                    Rect rect3 = vnVar.e;
                                    float f12 = vnVar.s * f5;
                                    gn gnVar2 = pnVar4.k;
                                    if (gnVar2 != null) {
                                        gnVar2.i0(rect3);
                                        pnVar4.k.setAlpha(f12);
                                        pnVar4.k.g(canvas);
                                    }
                                }
                                ao aoVar2 = vnVar.d;
                                if (aoVar2.moveAnimator != null || aoVar2.scaleAnimator != null) {
                                    vnVar.invalidate();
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
            yod[] yodVarArr = (yod[]) ((Spanned) layout.getText()).getSpans(Math.max(0, i), Math.min(layout.getText().length() - 1, i2), yod.class);
            for (int i3 = 0; yodVarArr != null && i3 < yodVarArr.length; i3++) {
                yod yodVar = yodVarArr[i3];
                if (yodVar != null && yodVar.b()) {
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
            if (!(characterStyle instanceof ao) && !(characterStyle instanceof l24)) {
                spannableStringBuilder.removeSpan(characterStyle);
            }
        }
        return spannableStringBuilder;
    }

    public static void release(View view, LongSparseArray<pn> longSparseArray) {
        if (longSparseArray == null) {
            return;
        }
        for (int i = 0; i < longSparseArray.size(); i++) {
            pn valueAt = longSparseArray.valueAt(i);
            if (valueAt != null) {
                valueAt.o(view);
            }
        }
        longSparseArray.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static wn update(int i, View view, boolean z, wn wnVar, boolean z2, Layout... layoutArr) {
        int i2;
        int i3;
        ao[] aoVarArr;
        int i4;
        vn vnVar;
        int i5;
        int i6;
        wn wnVar2 = wnVar;
        Paint.FontMetricsInt fontMetricsInt = null;
        int i7 = 0;
        if (layoutArr == null || layoutArr.length <= 0) {
            if (wnVar2 == null) {
                return null;
            }
            ArrayList arrayList = wnVar2.a;
            arrayList.clear();
            while (arrayList.size() > 0) {
                wnVar2.b(0);
            }
            return null;
        }
        int i8 = 0;
        while (i8 < layoutArr.length) {
            Layout layout = layoutArr[i8];
            if (layout == null || !(layout.getText() instanceof Spanned)) {
                i3 = i8;
                aoVarArr = null;
            } else {
                Spanned spanned = (Spanned) layout.getText();
                aoVarArr = (ao[]) spanned.getSpans(i7, spanned.length(), ao.class);
                int i9 = i7;
                while (aoVarArr != null && i9 < aoVarArr.length) {
                    ao aoVar = aoVarArr[i9];
                    if (aoVar == null) {
                        i5 = i8;
                    } else {
                        if (z2 && (layout.getText() instanceof Spannable)) {
                            int spanStart = spanned.getSpanStart(aoVar);
                            int spanEnd = spanned.getSpanEnd(aoVar);
                            Spannable spannable = (Spannable) spanned;
                            spannable.removeSpan(aoVar);
                            aoVar = cloneSpan(aoVar, fontMetricsInt);
                            aoVarArr[i9] = aoVar;
                            spannable.setSpan(aoVar, spanStart, spanEnd, 33);
                        }
                        if (wnVar2 == null) {
                            wnVar2 = new wn();
                            wnVar2.a = new ArrayList();
                            wnVar2.b = new HashMap();
                            wnVar2.c = new ArrayList();
                        }
                        ArrayList arrayList2 = wnVar2.a;
                        int i10 = i7;
                        while (true) {
                            if (i10 >= arrayList2.size()) {
                                vnVar = fontMetricsInt;
                                break;
                            }
                            if (((vn) arrayList2.get(i10)).d == aoVar && ((vn) arrayList2.get(i10)).c == layout) {
                                vnVar = (vn) arrayList2.get(i10);
                                break;
                            }
                            i10++;
                        }
                        if (vnVar == 0) {
                            vn vnVar2 = new vn(view, z);
                            vnVar2.c = layout;
                            if (aoVar.standard) {
                                i6 = 8;
                            } else {
                                i6 = aoVar.cacheType;
                                if (i6 < 0) {
                                    i6 = i;
                                }
                            }
                            if (aoVar.documentAbsolutePath != null) {
                                i5 = i8;
                                vnVar2.f = pn.m(aee.w0, aoVar.getDocumentId(), aoVar.documentAbsolutePath, i6);
                            } else {
                                i5 = i8;
                                TLRPC.Document document = aoVar.document;
                                if (document != null) {
                                    vnVar2.f = pn.l(aee.w0, i6, document);
                                } else {
                                    long j = aoVar.documentId;
                                    if (j != 0) {
                                        vnVar2.f = pn.m(aee.w0, j, null, i6);
                                    }
                                }
                            }
                            int i11 = aoVar.cacheType;
                            if ((i11 == 20 || i11 == 21) && !TextUtils.isEmpty(aoVar.emoji)) {
                                pn pnVar = vnVar2.f;
                                String str = aoVar.emoji;
                                if (pnVar != null) {
                                    pnVar.q(str);
                                } else {
                                    vnVar2.h = o24.g(str);
                                }
                            }
                            vnVar2.w = g(layout, spanned.getSpanStart(aoVar), spanned.getSpanEnd(aoVar));
                            vnVar2.e = new Rect();
                            vnVar2.d = aoVar;
                            arrayList2.add(vnVar2);
                            HashMap hashMap = wnVar2.b;
                            yn ynVar = (yn) hashMap.get(layout);
                            if (ynVar == null) {
                                ynVar = new yn();
                                ynVar.b = new ArrayList();
                                ynVar.a = layout;
                                hashMap.put(layout, ynVar);
                                wnVar2.c.add(ynVar);
                            }
                            ynVar.b.add(vnVar2);
                            pn pnVar2 = vnVar2.f;
                            if (pnVar2 != null) {
                                pnVar2.a(vnVar2);
                            }
                        } else {
                            i5 = i8;
                            vnVar.w = g(layout, spanned.getSpanStart(aoVar), spanned.getSpanEnd(aoVar));
                        }
                    }
                    i9++;
                    i8 = i5;
                    fontMetricsInt = null;
                    i7 = 0;
                }
                i3 = i8;
            }
            if (wnVar2 != null) {
                ArrayList arrayList3 = wnVar2.a;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    if (((vn) arrayList3.get(i12)).c == layout) {
                        ao aoVar2 = ((vn) arrayList3.get(i12)).d;
                        while (aoVarArr != null && i4 < aoVarArr.length) {
                            i4 = aoVarArr[i4] != aoVar2 ? i4 + 1 : 0;
                        }
                        wnVar2.b(i12);
                        i12--;
                    }
                    i12++;
                }
            }
            i8 = i3 + 1;
            fontMetricsInt = null;
            i7 = 0;
        }
        if (wnVar2 != null) {
            ArrayList arrayList4 = wnVar2.a;
            int i13 = 0;
            while (i13 < arrayList4.size()) {
                Layout layout2 = ((vn) arrayList4.get(i13)).c;
                while (true) {
                    if (i2 >= layoutArr.length) {
                        wnVar2.b(i13);
                        i13--;
                        break;
                    }
                    i2 = layoutArr[i2] != layout2 ? i2 + 1 : 0;
                }
                i13++;
            }
        }
        return wnVar2;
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
            ofFloat.addUpdateListener(new tn(this, f4, f3, f6, f2, (byte) 0));
            this.moveAnimator.addListener(new un(this, (byte) 2));
            this.moveAnimator.setDuration(140L);
            this.moveAnimator.setInterpolator(c93.f);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: sn
                public final /* synthetic */ ao b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b2;
                    ao aoVar = this.b;
                    switch (b3) {
                        case 0:
                            aoVar.h(valueAnimator2);
                            break;
                        default:
                            aoVar.i(valueAnimator2);
                            break;
                    }
                }
            });
            this.scaleAnimator.addListener(new un(this, b2));
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.setInterpolator(c93.f);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: sn
                public final /* synthetic */ ao b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b;
                    ao aoVar = this.b;
                    switch (b3) {
                        case 0:
                            aoVar.h(valueAnimator22);
                            break;
                        default:
                            aoVar.i(valueAnimator22);
                            break;
                    }
                }
            });
            this.scaleAnimator.addListener(new un(this, b));
            this.scaleAnimator.setInterpolator(c93.f);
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
            int M = an.M(8.0f);
            int M2 = an.M(10.0f);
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
        this.scale = an.V1(0.2f, 1.0f, floatValue);
        lockPositionChanging = false;
    }

    public final /* synthetic */ void i(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = an.V1(0.0f, 1.0f, floatValue);
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(this.fontMetrics.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = an.M(20.0f);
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

    public ao setMinimumLineHeight(int i) {
        this.minimumLineHeight = i;
        return this;
    }

    public ao setPreserveFontMetrics(boolean z) {
        this.preserveFontMetrics = z;
        return this;
    }

    public void setRemoved(Runnable runnable) {
        this.removedAction = runnable;
        this.isRemoved = true;
        this.extraScale = 1.0f;
    }

    public ao setSize(int i) {
        this.size = i;
        return this;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
    }

    public static void release(View view, wn wnVar) {
        if (wnVar != null) {
            while (wnVar.a.size() > 0) {
                wnVar.b(0);
            }
        }
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        this.fontMetrics = fontMetricsInt;
        this.size = i;
        this.cacheType = i2;
    }

    public ao(TLRPC.Document document, float f, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, f, fontMetricsInt);
        this.document = document;
    }

    public ao(long j, Paint.FontMetricsInt fontMetricsInt) {
        this(j, 1.2f, fontMetricsInt);
    }

    public ao(TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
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

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, wn wnVar, float f, List<s7b> list, float f2, float f3, float f4, float f5) {
        drawAnimatedEmojis(canvas, layout, wnVar, f, list, f2, f3, f4, f5, null);
    }

    public static wn update(int i, View view, wn wnVar, ArrayList<eh7> arrayList, boolean z) {
        return update(i, view, false, wnVar, arrayList, z);
    }

    public static wn update(int i, View view, boolean z, wn wnVar, ArrayList<eh7> arrayList) {
        return update(i, view, z, wnVar, arrayList, false);
    }

    public static wn update(int i, View view, boolean z, wn wnVar, ArrayList<eh7> arrayList, boolean z2) {
        Layout[] layoutArr = new Layout[arrayList == null ? 0 : arrayList.size()];
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                layoutArr[i2] = arrayList.get(i2).e;
            }
        }
        return update(i, view, z, wnVar, z2, layoutArr);
    }

    public static wn update(int i, View view, wn wnVar, Layout... layoutArr) {
        return update(i, view, false, wnVar, layoutArr);
    }

    public static wn update(int i, View view, boolean z, wn wnVar, Layout... layoutArr) {
        return update(i, view, z, wnVar, false, layoutArr);
    }

    public static wn update(int i, View view, wn wnVar, ArrayList<eh7> arrayList) {
        return update(i, view, wnVar, arrayList, false);
    }

    public static LongSparseArray<pn> update(View view, ao[] aoVarArr, LongSparseArray<pn> longSparseArray) {
        return update(0, view, aoVarArr, longSparseArray);
    }

    public static LongSparseArray<pn> update(int i, View view, ao[] aoVarArr, LongSparseArray<pn> longSparseArray) {
        int i2;
        pn m;
        int i3;
        if (aoVarArr == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            pn pnVar = longSparseArray.get(keyAt);
            if (pnVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (ao aoVar : aoVarArr) {
                    i3 = (aoVar == null || aoVar.getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                pnVar.o(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (ao aoVar2 : aoVarArr) {
            if (aoVar2 != null && longSparseArray.get(aoVar2.getDocumentId()) == null) {
                if (aoVar2.standard) {
                    i2 = 8;
                } else {
                    i2 = aoVar2.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                TLRPC.Document document = aoVar2.document;
                int i5 = aee.w0;
                if (document != null) {
                    m = pn.l(i5, i2, document);
                } else {
                    m = pn.m(i5, aoVar2.documentId, null, i2);
                }
                m.b(view);
                longSparseArray.put(aoVar2.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }

    public static LongSparseArray<pn> update(View view, ArrayList<ao> arrayList, LongSparseArray<pn> longSparseArray) {
        return update(0, view, arrayList, longSparseArray);
    }

    public static LongSparseArray<pn> update(int i, View view, ArrayList<ao> arrayList, LongSparseArray<pn> longSparseArray) {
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
            pn pnVar = longSparseArray.get(keyAt);
            if (pnVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (0; i3 < arrayList.size(); i3 + 1) {
                    i3 = (arrayList.get(i3) == null || arrayList.get(i3).getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                pnVar.b(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            ao aoVar = arrayList.get(i5);
            if (aoVar != null && longSparseArray.get(aoVar.getDocumentId()) == null) {
                if (aoVar.standard) {
                    i2 = 8;
                } else {
                    i2 = aoVar.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                pn m = pn.m(aee.w0, aoVar.documentId, null, i2);
                m.b(view);
                longSparseArray.put(aoVar.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }
}
