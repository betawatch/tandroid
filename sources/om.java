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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class om extends ReplacementSpan {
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

    public om(long j, float f, Paint.FontMetricsInt fontMetricsInt) {
        this.extraScale = 1.0f;
        this.full = false;
        this.top = false;
        this.invert = false;
        this.size = ol.M(20.0f);
        this.cacheType = -1;
        this.recordPositions = true;
        this.documentId = j;
        this.scale = f;
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(fontMetricsInt.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = ol.M(20.0f);
            }
        }
    }

    public static void applyFontMetricsForString(CharSequence charSequence, Paint paint) {
        if (charSequence instanceof Spannable) {
            om[] omVarArr = (om[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), om.class);
            if (omVarArr != null) {
                for (om omVar : omVarArr) {
                    omVar.applyFontMetrics(paint.getFontMetricsInt());
                }
            }
        }
    }

    public static om cloneSpan(om omVar, Paint.FontMetricsInt fontMetricsInt) {
        om omVar2;
        TLRPC.Document document = omVar.document;
        if (document != null) {
            omVar2 = new om(document, omVar.scale, fontMetricsInt != null ? fontMetricsInt : omVar.fontMetrics);
        } else {
            omVar2 = new om(omVar.documentId, omVar.scale, fontMetricsInt != null ? fontMetricsInt : omVar.fontMetrics);
        }
        if (fontMetricsInt != null) {
            omVar2.size = omVar.size;
        }
        omVar2.fromEmojiKeyboard = omVar.fromEmojiKeyboard;
        omVar2.isAdded = omVar.isAdded;
        omVar2.isRemoved = omVar.isRemoved;
        return omVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.text.SpannableString] */
    public static CharSequence cloneSpans(CharSequence charSequence, int i, Paint.FontMetricsInt fontMetricsInt, float f) {
        om[] omVarArr;
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null && characterStyleArr.length > 0 && ((omVarArr = (om[]) spanned.getSpans(0, spanned.length(), om.class)) == null || omVarArr.length > 0)) {
            charSequence = new SpannableString(spanned);
            for (int i2 = 0; i2 < characterStyleArr.length; i2++) {
                CharacterStyle characterStyle = characterStyleArr[i2];
                if (characterStyle != null && (characterStyle instanceof om)) {
                    int spanStart = spanned.getSpanStart(characterStyle);
                    int spanEnd = spanned.getSpanEnd(characterStyleArr[i2]);
                    om omVar = (om) characterStyleArr[i2];
                    charSequence.removeSpan(omVar);
                    om cloneSpan = cloneSpan(omVar, fontMetricsInt);
                    if (i != -1) {
                        cloneSpan.cacheType = i;
                    }
                    cloneSpan.scale = omVar.scale * f;
                    charSequence.setSpan(cloneSpan, spanStart, spanEnd, 33);
                }
            }
        }
        return charSequence;
    }

    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v3 */
    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, km kmVar, float f, List<fva> list, float f2, float f3, float f4, float f5, ColorFilter colorFilter) {
        boolean z;
        float f6;
        float f7;
        if (canvas == null || layout == null || kmVar == null) {
            return;
        }
        ArrayList arrayList = kmVar.c;
        boolean z2 = false;
        if (sx3.m == 0.0f && f == 0.0f) {
            z = false;
        } else {
            canvas.save();
            canvas.translate(0.0f, sx3.m + ol.M(20.0f * f));
            z = true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                break;
            }
            mm mmVar = (mm) arrayList.get(i);
            if (mmVar.a == layout) {
                ArrayList arrayList2 = mmVar.b;
                int i2 = z2 ? 1 : 0;
                ?? r8 = z2;
                while (i2 < arrayList2.size()) {
                    jm jmVar = (jm) arrayList2.get(i2);
                    if (jmVar != null) {
                        dm dmVar = jmVar.f;
                        if (dmVar != null) {
                            dmVar.setColorFilter(colorFilter);
                        }
                        om omVar = jmVar.d;
                        if (omVar.spanDrawn) {
                            float f8 = omVar.measuredSize / 2.0f;
                            float f9 = omVar.lastDrawnCx;
                            float f10 = omVar.lastDrawnCy;
                            jmVar.e.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
                            if (list == null || list.isEmpty() || !jmVar.w) {
                                f6 = 0.0f;
                                f7 = 1.0f;
                            } else {
                                f6 = 0.0f;
                                f7 = Math.max(0.0f, list.get(r8).n);
                            }
                            jmVar.r = f4;
                            jmVar.s = f7;
                            if (f2 != f6 || f3 != f6) {
                                Rect rect = jmVar.e;
                                if (rect.bottom < f2 || rect.top > f3) {
                                    jmVar.n = true;
                                }
                            }
                            jmVar.n = r8;
                            dm dmVar2 = jmVar.f;
                            if (dmVar2 == null) {
                                if (jmVar.h != null) {
                                    float extraScale = jmVar.d.getExtraScale();
                                    jmVar.h.setAlpha((int) (jmVar.s * 255.0f * f5));
                                    jmVar.h.setBounds(jmVar.e);
                                    if (extraScale != 1.0f || jmVar.d.invert) {
                                        canvas.save();
                                        canvas.scale((jmVar.d.invert ? -1 : 1) * extraScale, extraScale, jmVar.e.centerX(), jmVar.e.centerY());
                                        jmVar.h.draw(canvas);
                                        canvas.restore();
                                    } else {
                                        jmVar.h.draw(canvas);
                                    }
                                }
                            } else if (dmVar2.k != null) {
                                dmVar2.setColorFilter(colorFilter == null ? xtb.v3 : colorFilter);
                                jmVar.f.p(currentTimeMillis);
                                float extraScale2 = jmVar.d.getExtraScale();
                                if (extraScale2 != 1.0f || jmVar.d.invert) {
                                    canvas.save();
                                    canvas.scale((jmVar.d.invert ? -1 : 1) * extraScale2, extraScale2, jmVar.e.centerX(), jmVar.e.centerY());
                                    dm dmVar3 = jmVar.f;
                                    Rect rect2 = jmVar.e;
                                    float f11 = jmVar.s * f5;
                                    ul ulVar = dmVar3.k;
                                    if (ulVar != null) {
                                        ulVar.j0(rect2);
                                        dmVar3.k.setAlpha(f11);
                                        dmVar3.k.h(canvas, null);
                                    }
                                    canvas.restore();
                                } else {
                                    dm dmVar4 = jmVar.f;
                                    Rect rect3 = jmVar.e;
                                    float f12 = jmVar.s * f5;
                                    ul ulVar2 = dmVar4.k;
                                    if (ulVar2 != null) {
                                        ulVar2.j0(rect3);
                                        dmVar4.k.setAlpha(f12);
                                        dmVar4.k.h(canvas, null);
                                    }
                                }
                                if (jmVar.d.g()) {
                                    jmVar.invalidate();
                                }
                            }
                        }
                    }
                    i2++;
                    r8 = 0;
                }
            } else {
                i++;
                z2 = false;
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public static boolean h(Layout layout, int i, int i2) {
        if (layout.getText() instanceof Spanned) {
            qsb[] qsbVarArr = (qsb[]) ((Spanned) layout.getText()).getSpans(Math.max(0, i), Math.min(layout.getText().length() - 1, i2), qsb.class);
            for (int i3 = 0; qsbVarArr != null && i3 < qsbVarArr.length; i3++) {
                qsb qsbVar = qsbVarArr[i3];
                if (qsbVar != null && qsbVar.b()) {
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
            if (!(characterStyle instanceof om) && !(characterStyle instanceof px3)) {
                spannableStringBuilder.removeSpan(characterStyle);
            }
        }
        return spannableStringBuilder;
    }

    public static void release(View view, LongSparseArray<dm> longSparseArray) {
        if (longSparseArray == null) {
            return;
        }
        for (int i = 0; i < longSparseArray.size(); i++) {
            dm valueAt = longSparseArray.valueAt(i);
            if (valueAt != null) {
                valueAt.o(view);
            }
        }
        longSparseArray.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static km update(int i, View view, boolean z, km kmVar, boolean z2, Layout... layoutArr) {
        int i2;
        int i3;
        om[] omVarArr;
        int i4;
        jm jmVar;
        int i5;
        int i6;
        km kmVar2 = kmVar;
        Paint.FontMetricsInt fontMetricsInt = null;
        int i7 = 0;
        if (layoutArr == null || layoutArr.length <= 0) {
            if (kmVar2 == null) {
                return null;
            }
            ArrayList arrayList = kmVar2.a;
            arrayList.clear();
            while (arrayList.size() > 0) {
                kmVar2.b(0);
            }
            return null;
        }
        int i8 = 0;
        while (i8 < layoutArr.length) {
            Layout layout = layoutArr[i8];
            if (layout == null || !(layout.getText() instanceof Spanned)) {
                i3 = i8;
                omVarArr = null;
            } else {
                Spanned spanned = (Spanned) layout.getText();
                omVarArr = (om[]) spanned.getSpans(i7, spanned.length(), om.class);
                int i9 = i7;
                while (omVarArr != null && i9 < omVarArr.length) {
                    om omVar = omVarArr[i9];
                    if (omVar == null) {
                        i5 = i8;
                    } else {
                        if (z2 && (layout.getText() instanceof Spannable)) {
                            int spanStart = spanned.getSpanStart(omVar);
                            int spanEnd = spanned.getSpanEnd(omVar);
                            Spannable spannable = (Spannable) spanned;
                            spannable.removeSpan(omVar);
                            omVar = cloneSpan(omVar, fontMetricsInt);
                            omVarArr[i9] = omVar;
                            spannable.setSpan(omVar, spanStart, spanEnd, 33);
                        }
                        if (kmVar2 == null) {
                            kmVar2 = new km();
                            kmVar2.a = new ArrayList();
                            kmVar2.b = new HashMap();
                            kmVar2.c = new ArrayList();
                        }
                        ArrayList arrayList2 = kmVar2.a;
                        int i10 = i7;
                        while (true) {
                            if (i10 >= arrayList2.size()) {
                                jmVar = fontMetricsInt;
                                break;
                            }
                            if (((jm) arrayList2.get(i10)).d == omVar && ((jm) arrayList2.get(i10)).c == layout) {
                                jmVar = (jm) arrayList2.get(i10);
                                break;
                            }
                            i10++;
                        }
                        if (jmVar == 0) {
                            jm jmVar2 = new jm(view, z);
                            jmVar2.c = layout;
                            if (omVar.standard) {
                                i6 = 8;
                            } else {
                                i6 = omVar.cacheType;
                                if (i6 < 0) {
                                    i6 = i;
                                }
                            }
                            if (omVar.documentAbsolutePath != null) {
                                i5 = i8;
                                jmVar2.f = dm.m(ygc.t0, omVar.getDocumentId(), omVar.documentAbsolutePath, i6);
                            } else {
                                i5 = i8;
                                TLRPC.Document document = omVar.document;
                                if (document != null) {
                                    jmVar2.f = dm.l(ygc.t0, i6, document);
                                } else {
                                    long j = omVar.documentId;
                                    if (j != 0) {
                                        jmVar2.f = dm.m(ygc.t0, j, null, i6);
                                    }
                                }
                            }
                            int i11 = omVar.cacheType;
                            if ((i11 == 20 || i11 == 21) && !TextUtils.isEmpty(omVar.emoji)) {
                                dm dmVar = jmVar2.f;
                                String str = omVar.emoji;
                                if (dmVar != null) {
                                    dmVar.q(str);
                                } else {
                                    jmVar2.h = sx3.g(str);
                                }
                            }
                            jmVar2.w = h(layout, spanned.getSpanStart(omVar), spanned.getSpanEnd(omVar));
                            jmVar2.e = new Rect();
                            jmVar2.d = omVar;
                            arrayList2.add(jmVar2);
                            HashMap hashMap = kmVar2.b;
                            mm mmVar = (mm) hashMap.get(layout);
                            if (mmVar == null) {
                                mmVar = new mm(jmVar2.a, layout);
                                hashMap.put(layout, mmVar);
                                kmVar2.c.add(mmVar);
                            }
                            mmVar.b.add(jmVar2);
                            mmVar.a();
                            dm dmVar2 = jmVar2.f;
                            if (dmVar2 != null) {
                                dmVar2.a(jmVar2);
                            }
                        } else {
                            i5 = i8;
                            jmVar.w = h(layout, spanned.getSpanStart(omVar), spanned.getSpanEnd(omVar));
                        }
                    }
                    i9++;
                    i8 = i5;
                    fontMetricsInt = null;
                    i7 = 0;
                }
                i3 = i8;
            }
            if (kmVar2 != null) {
                ArrayList arrayList3 = kmVar2.a;
                int i12 = 0;
                while (i12 < arrayList3.size()) {
                    if (((jm) arrayList3.get(i12)).c == layout) {
                        om omVar2 = ((jm) arrayList3.get(i12)).d;
                        while (omVarArr != null && i4 < omVarArr.length) {
                            i4 = omVarArr[i4] != omVar2 ? i4 + 1 : 0;
                        }
                        kmVar2.b(i12);
                        i12--;
                    }
                    i12++;
                }
            }
            i8 = i3 + 1;
            fontMetricsInt = null;
            i7 = 0;
        }
        if (kmVar2 != null) {
            ArrayList arrayList4 = kmVar2.a;
            int i13 = 0;
            while (i13 < arrayList4.size()) {
                Layout layout2 = ((jm) arrayList4.get(i13)).c;
                while (true) {
                    if (i2 >= layoutArr.length) {
                        kmVar2.b(i13);
                        i13--;
                        break;
                    }
                    i2 = layoutArr[i2] != layout2 ? i2 + 1 : 0;
                }
                i13++;
            }
        }
        return kmVar2;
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
            ofFloat.addUpdateListener(new hm(this, f4, f3, f6, f2, (byte) 0));
            this.moveAnimator.addListener(new im(this, (byte) 2));
            this.moveAnimator.setDuration(140L);
            this.moveAnimator.setInterpolator(j63.f);
            this.moveAnimator.start();
            return;
        }
        if (lockPositionChanging) {
        }
    }

    public final boolean g() {
        return (this.moveAnimator == null && this.scaleAnimator == null) ? false : true;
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gm
                public final /* synthetic */ om b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b2;
                    om omVar = this.b;
                    switch (b3) {
                        case 0:
                            omVar.i(valueAnimator2);
                            break;
                        default:
                            omVar.j(valueAnimator2);
                            break;
                    }
                }
            });
            this.scaleAnimator.addListener(new im(this, b2));
            this.scaleAnimator.setDuration(130L);
            this.scaleAnimator.setInterpolator(j63.f);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gm
                public final /* synthetic */ om b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b;
                    om omVar = this.b;
                    switch (b3) {
                        case 0:
                            omVar.i(valueAnimator22);
                            break;
                        default:
                            omVar.j(valueAnimator22);
                            break;
                    }
                }
            });
            this.scaleAnimator.addListener(new im(this, b));
            this.scaleAnimator.setInterpolator(j63.f);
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
            int M = ol.M(8.0f);
            int M2 = ol.M(10.0f);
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

    public final /* synthetic */ void i(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = ol.S1(0.2f, 1.0f, floatValue);
        lockPositionChanging = false;
    }

    public final /* synthetic */ void j(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.extraScale = floatValue;
        this.scale = ol.S1(0.0f, 1.0f, floatValue);
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
        if (fontMetricsInt != null) {
            float abs = Math.abs(this.fontMetrics.ascent) + Math.abs(fontMetricsInt.descent);
            this.size = abs;
            if (abs == 0.0f) {
                this.size = ol.M(20.0f);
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

    public om setMinimumLineHeight(int i) {
        this.minimumLineHeight = i;
        return this;
    }

    public om setPreserveFontMetrics(boolean z) {
        this.preserveFontMetrics = z;
        return this;
    }

    public void setRemoved(Runnable runnable) {
        this.removedAction = runnable;
        this.isRemoved = true;
        this.extraScale = 1.0f;
    }

    public om setSize(int i) {
        this.size = i;
        return this;
    }

    public void applyFontMetrics(Paint.FontMetricsInt fontMetricsInt) {
        this.fontMetrics = fontMetricsInt;
    }

    public static void release(View view, km kmVar) {
        if (kmVar != null) {
            while (kmVar.a.size() > 0) {
                kmVar.b(0);
            }
        }
    }

    public void replaceFontMetrics(Paint.FontMetricsInt fontMetricsInt, int i, int i2) {
        this.fontMetrics = fontMetricsInt;
        this.size = i;
        this.cacheType = i2;
    }

    public om(TLRPC.Document document, float f, Paint.FontMetricsInt fontMetricsInt) {
        this(document.id, f, fontMetricsInt);
        this.document = document;
    }

    public om(long j, Paint.FontMetricsInt fontMetricsInt) {
        this(j, 1.2f, fontMetricsInt);
    }

    public om(TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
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

    public static void drawAnimatedEmojis(Canvas canvas, Layout layout, km kmVar, float f, List<fva> list, float f2, float f3, float f4, float f5) {
        drawAnimatedEmojis(canvas, layout, kmVar, f, list, f2, f3, f4, f5, null);
    }

    public static km update(int i, View view, km kmVar, ArrayList<q87> arrayList, boolean z) {
        return update(i, view, false, kmVar, arrayList, z);
    }

    public static km update(int i, View view, boolean z, km kmVar, ArrayList<q87> arrayList) {
        return update(i, view, z, kmVar, arrayList, false);
    }

    public static km update(int i, View view, boolean z, km kmVar, ArrayList<q87> arrayList, boolean z2) {
        Layout[] layoutArr = new Layout[arrayList == null ? 0 : arrayList.size()];
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                layoutArr[i2] = arrayList.get(i2).e;
            }
        }
        return update(i, view, z, kmVar, z2, layoutArr);
    }

    public static km update(int i, View view, km kmVar, Layout... layoutArr) {
        return update(i, view, false, kmVar, layoutArr);
    }

    public static km update(int i, View view, boolean z, km kmVar, Layout... layoutArr) {
        return update(i, view, z, kmVar, false, layoutArr);
    }

    public static km update(int i, View view, km kmVar, ArrayList<q87> arrayList) {
        return update(i, view, kmVar, arrayList, false);
    }

    public static LongSparseArray<dm> update(View view, om[] omVarArr, LongSparseArray<dm> longSparseArray) {
        return update(0, view, omVarArr, longSparseArray);
    }

    public static LongSparseArray<dm> update(int i, View view, om[] omVarArr, LongSparseArray<dm> longSparseArray) {
        int i2;
        dm m;
        int i3;
        if (omVarArr == null) {
            return longSparseArray;
        }
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
        }
        int i4 = 0;
        while (i4 < longSparseArray.size()) {
            long keyAt = longSparseArray.keyAt(i4);
            dm dmVar = longSparseArray.get(keyAt);
            if (dmVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (om omVar : omVarArr) {
                    i3 = (omVar == null || omVar.getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                dmVar.o(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (om omVar2 : omVarArr) {
            if (omVar2 != null && longSparseArray.get(omVar2.getDocumentId()) == null) {
                if (omVar2.standard) {
                    i2 = 8;
                } else {
                    i2 = omVar2.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                TLRPC.Document document = omVar2.document;
                int i5 = ygc.t0;
                if (document != null) {
                    m = dm.l(i5, i2, document);
                } else {
                    m = dm.m(i5, omVar2.documentId, null, i2);
                }
                m.b(view);
                longSparseArray.put(omVar2.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }

    public static LongSparseArray<dm> update(View view, ArrayList<om> arrayList, LongSparseArray<dm> longSparseArray) {
        return update(0, view, arrayList, longSparseArray);
    }

    public static LongSparseArray<dm> update(int i, View view, ArrayList<om> arrayList, LongSparseArray<dm> longSparseArray) {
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
            dm dmVar = longSparseArray.get(keyAt);
            if (dmVar == null) {
                longSparseArray.remove(keyAt);
            } else {
                for (0; i3 < arrayList.size(); i3 + 1) {
                    i3 = (arrayList.get(i3) == null || arrayList.get(i3).getDocumentId() != keyAt) ? i3 + 1 : 0;
                }
                dmVar.b(view);
                longSparseArray.remove(keyAt);
            }
            i4--;
            i4++;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            om omVar = arrayList.get(i5);
            if (omVar != null && longSparseArray.get(omVar.getDocumentId()) == null) {
                if (omVar.standard) {
                    i2 = 8;
                } else {
                    i2 = omVar.cacheType;
                    if (i2 < 0) {
                        i2 = i;
                    }
                }
                dm m = dm.m(ygc.t0, omVar.documentId, null, i2);
                m.b(view);
                longSparseArray.put(omVar.getDocumentId(), m);
            }
        }
        return longSparseArray;
    }
}
