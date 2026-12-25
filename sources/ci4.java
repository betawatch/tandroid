// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ci4 extends tj6 {
    public final z6c P;
    public ai4 Q;
    public int R;
    public ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public final Stack V;
    public boolean W;
    public boolean a0;
    private final Path b0;
    public Layout c0;
    public SpannableStringBuilder d0;
    public int e0;
    public final Paint f0;
    private final Path g0;
    public final float[] h0;
    public Drawable i0;
    public int j0;
    public byte k0;
    public zh4 l0;
    public bsc m0;
    public float n0;
    public float o0;
    public boolean p0;

    public ci4(Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.V = new Stack();
        this.b0 = new Path();
        this.f0 = new Paint(1);
        this.g0 = new Path();
        this.h0 = new float[8];
        this.k0 = (byte) 0;
        this.P = z6cVar;
    }

    public final void e(SpannableStringBuilder spannableStringBuilder) {
        setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (getText() instanceof Spannable) {
            Spannable spannable = (Spannable) getText();
            for (yh4 yh4Var : (yh4[]) spannable.getSpans(0, spannable.length(), yh4.class)) {
                if (!TextUtils.isEmpty(yh4Var.a.a)) {
                    try {
                        ap2.c(spannable, spannable.getSpanStart(yh4Var), spannable.getSpanEnd(yh4Var), yh4Var.a.a);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public final void f() {
        this.p0 = false;
        this.k0 = (byte) 0;
        this.m0 = null;
        if (this.l0 != null) {
            this.l0 = null;
            invalidate();
        }
    }

    public final void g() {
        ci4 ci4Var;
        ArrayList arrayList = this.U;
        if (arrayList == null) {
            return;
        }
        Stack stack = this.V;
        stack.addAll(arrayList);
        arrayList.clear();
        if (this.W || getLayout() == null || !(getText() instanceof Spanned)) {
            ci4Var = this;
        } else {
            ArrayList arrayList2 = this.S;
            short s = z7b.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i = measuredWidth;
            ci4Var = this;
            z7b.a(ci4Var, layout, 0, i, (Spanned) getText(), stack, arrayList, arrayList2);
        }
        ci4Var.invalidate();
    }

    public final boolean h(SpannableStringBuilder spannableStringBuilder, Class cls, int i) {
        Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cls);
        if (spans.length != 0 && i > 0) {
            StaticLayout build = StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), getPaint(), i).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).setIncludePad(getIncludeFontPadding()).setBreakStrategy(getBreakStrategy()).setHyphenationFrequency(getHyphenationFrequency()).build();
            ArrayList arrayList = new ArrayList();
            for (Object obj : spans) {
                int spanStart = spannableStringBuilder.getSpanStart(obj);
                int spanEnd = spannableStringBuilder.getSpanEnd(obj);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    int lineForOffset = build.getLineForOffset(spanEnd - 1);
                    for (int lineForOffset2 = build.getLineForOffset(spanStart); lineForOffset2 < lineForOffset; lineForOffset2++) {
                        int lineEnd = build.getLineEnd(lineForOffset2);
                        if (lineEnd > spanStart && lineEnd < spanEnd && spannableStringBuilder.charAt(lineEnd - 1) != '\n') {
                            arrayList.add(Integer.valueOf(lineEnd));
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList);
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    spannableStringBuilder.insert(((Integer) arrayList.get(size)).intValue(), "\n");
                }
                return true;
            }
        }
        return false;
    }

    @Override // tj6, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList;
        float f;
        boolean z;
        li9[] li9VarArr;
        int i;
        float f2;
        float f3;
        int i2;
        float f4;
        float[] fArr;
        Canvas canvas2 = canvas;
        Layout layout = getLayout();
        Layout layout2 = this.c0;
        ArrayList arrayList2 = this.T;
        if (layout != layout2) {
            this.c0 = layout;
            this.S = li9.g(layout, this.S);
            arrayList2.clear();
            if (layout != null && (layout.getText() instanceof Spanned)) {
                Spanned spanned = (Spanned) layout.getText();
                for (yh4 yh4Var : (yh4[]) spanned.getSpans(0, spanned.length(), yh4.class)) {
                    int spanStart = spanned.getSpanStart(yh4Var);
                    int spanEnd = spanned.getSpanEnd(yh4Var);
                    if (spanStart >= 0 && spanEnd > spanStart) {
                        zh4 zh4Var = new zh4();
                        zh4Var.a = yh4Var;
                        int lineForOffset = layout.getLineForOffset(spanStart);
                        int lineForOffset2 = layout.getLineForOffset(Math.max(spanStart, spanEnd - 1));
                        zh4Var.b = yh4Var.c() + layout.getLineTop(lineForOffset);
                        yh4Var.d.w = Math.max(0, (layout.getLineBottom(lineForOffset2) - yh4Var.b()) - zh4Var.b);
                        arrayList2.add(zh4Var);
                    }
                }
            }
            g();
        }
        float totalPaddingLeft = getTotalPaddingLeft() - getScrollX();
        float totalPaddingTop = getTotalPaddingTop() - getScrollY();
        Layout layout3 = getLayout();
        if (layout3 != null && (((arrayList = this.S) != null && !arrayList.isEmpty()) || !arrayList2.isEmpty())) {
            canvas2.save();
            canvas2.translate(totalPaddingLeft, totalPaddingTop);
            boolean z2 = layout3.getText() instanceof Spanned;
            z6c z6cVar = this.P;
            if (z2) {
                Spanned spanned2 = (Spanned) layout3.getText();
                li9[] li9VarArr2 = (li9[]) spanned2.getSpans(0, spanned2.length(), li9.class);
                if (li9VarArr2.length != 0) {
                    int i3 = this.R;
                    if (i3 == 0) {
                        i3 = d7c.u0(d7c.Fd, z6cVar);
                    }
                    Drawable drawable = this.i0;
                    if (drawable == null) {
                        drawable = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                        this.i0 = drawable;
                    }
                    if (this.j0 != i3) {
                        this.j0 = i3;
                        drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
                    }
                    float width = layout3.getWidth();
                    float M = cn.M(5.0f);
                    int length = li9VarArr2.length;
                    int i4 = 0;
                    while (i4 < length) {
                        li9 li9Var = li9VarArr2[i4];
                        int spanStart2 = spanned2.getSpanStart(li9Var);
                        int spanEnd2 = spanned2.getSpanEnd(li9Var);
                        if (spanStart2 < 0 || spanEnd2 <= spanStart2) {
                            li9VarArr = li9VarArr2;
                            i = i3;
                            f2 = width;
                            f3 = M;
                            i2 = length;
                        } else {
                            li9VarArr = li9VarArr2;
                            int lineForOffset3 = layout3.getLineForOffset(spanStart2);
                            int lineForOffset4 = layout3.getLineForOffset(Math.max(spanStart2, spanEnd2 - 1));
                            float M2 = cn.M(4.0f) + layout3.getLineTop(lineForOffset3);
                            float lineBottom = layout3.getLineBottom(lineForOffset4) - cn.M(4.0f);
                            f3 = M;
                            cn.P.set(0.0f, M2, width, lineBottom);
                            int i5 = 0;
                            while (true) {
                                f4 = M2;
                                fArr = this.h0;
                                if (i5 >= 8) {
                                    break;
                                }
                                fArr[i5] = f3;
                                i5++;
                                M2 = f4;
                            }
                            this.g0.rewind();
                            Path path = this.g0;
                            RectF rectF = cn.P;
                            f2 = width;
                            path.addRoundRect(rectF, fArr, Path.Direction.CW);
                            canvas2.save();
                            canvas2.clipPath(this.g0);
                            int q1 = d7c.q1(0.1f, i3);
                            int i6 = length;
                            Paint paint = this.f0;
                            paint.setColor(q1);
                            canvas2.drawRect(rectF, paint);
                            paint.setColor(i3);
                            i2 = i6;
                            canvas2.drawRect(0.0f, f4, cn.M(3.0f), lineBottom, paint);
                            canvas2.restore();
                            i = i3;
                            this.i0.setBounds((int) ((f2 - cn.M(4.0f)) - this.i0.getIntrinsicWidth()), (int) (cn.M(4.0f) + f4), (int) (f2 - cn.M(4.0f)), (int) (f4 + cn.M(4.0f) + this.i0.getIntrinsicHeight()));
                            this.i0.draw(canvas2);
                        }
                        i4++;
                        length = i2;
                        li9VarArr2 = li9VarArr;
                        M = f3;
                        width = f2;
                        i3 = i;
                    }
                }
            }
            int u0 = d7c.u0(d7c.gl, z6cVar);
            int q12 = d7c.q1(0.5f, d7c.u0(d7c.Pc, z6cVar));
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                int i8 = i7 + 1;
                zh4 zh4Var2 = (zh4) arrayList2.get(i7);
                canvas2.save();
                canvas2.translate(0.0f, zh4Var2.b);
                nh7 nh7Var = zh4Var2.a.d;
                float width2 = layout3.getWidth();
                if (this.l0 == zh4Var2) {
                    f = width2;
                    z = true;
                } else {
                    f = width2;
                    z = false;
                }
                Canvas canvas3 = canvas2;
                nh7Var.k(canvas3, f, u0, q12, z, 1.0f);
                canvas2 = canvas3;
                canvas2.restore();
                i7 = i8;
            }
            canvas2.restore();
        }
        ArrayList arrayList3 = this.U;
        if (arrayList3.isEmpty()) {
            super.onDraw(canvas);
            return;
        }
        canvas2.save();
        this.b0.rewind();
        int size2 = arrayList3.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj = arrayList3.get(i9);
            i9++;
            Rect bounds = ((z7b) obj).getBounds();
            this.b0.addRect(bounds.left + totalPaddingLeft, bounds.top + totalPaddingTop, bounds.right + totalPaddingLeft, bounds.bottom + totalPaddingTop, Path.Direction.CW);
        }
        canvas2.clipPath(this.b0, Region.Op.DIFFERENCE);
        super.onDraw(canvas);
        canvas2.restore();
        if (((z7b) arrayList3.get(0)).f()) {
            canvas2.save();
            canvas2.clipPath(this.b0);
            this.b0.rewind();
            ((z7b) arrayList3.get(0)).e(this.b0);
            canvas2.clipPath(this.b0);
            super.onDraw(canvas);
            canvas2.restore();
        }
        boolean z3 = ((z7b) arrayList3.get(0)).n != -1.0f;
        if (z3) {
            canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null, 31);
        } else {
            canvas2.save();
        }
        canvas2.translate(totalPaddingLeft, totalPaddingTop + cn.M(2.0f));
        int size3 = arrayList3.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj2 = arrayList3.get(i10);
            i10++;
            z7b z7bVar = (z7b) obj2;
            z7bVar.h(getPaint().getColor());
            z7bVar.draw(canvas2);
        }
        if (z3) {
            this.b0.rewind();
            ((z7b) arrayList3.get(0)).e(this.b0);
            canvas2.drawPath(this.b0, d7c.ym);
        }
        canvas2.restore();
    }

    @Override // tj6, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        if (this.d0 != null && size > 0 && size != this.e0) {
            this.e0 = size;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.d0);
            if ((h(spannableStringBuilder, li9.class, size - cn.M(26.0f)) | h(spannableStringBuilder, yh4.class, size - cn.M(14.0f))) || getText() == null || getText().length() != this.d0.length()) {
                e(spannableStringBuilder);
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c0 = null;
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = null;
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e9  */
    @Override // tj6, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        bsc bscVar;
        ai4 ai4Var;
        vh4 vh4Var;
        rh4 rh4Var;
        qh7 qh7Var;
        int actionMasked = motionEvent.getActionMasked();
        byte b = 3;
        if ((this.p0 || this.k0 != 0) && actionMasked == 2) {
            float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
            if (Math.abs(motionEvent.getX() - this.n0) > scaledTouchSlop || Math.abs(motionEvent.getY() - this.o0) > scaledTouchSlop) {
                if (this.p0) {
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    super.onTouchEvent(obtain);
                    obtain.recycle();
                }
                f();
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
        }
        byte b2 = this.k0;
        ArrayList arrayList = this.U;
        if (b2 != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    f();
                }
                return true;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            byte b3 = this.k0;
            if (b3 == 1) {
                float totalPaddingLeft = (x - getTotalPaddingLeft()) + getScrollX();
                float totalPaddingTop = (y - getTotalPaddingTop()) + getScrollY();
                if (!this.W && !this.a0 && !arrayList.isEmpty()) {
                    this.a0 = true;
                    ((z7b) arrayList.get(0)).q = new xh4(this, (byte) 1);
                    float hypot = (float) Math.hypot(getWidth(), getHeight());
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((z7b) obj).j(totalPaddingLeft, totalPaddingTop, hypot, false);
                    }
                }
            } else if (b3 == 2) {
                zh4 zh4Var = this.l0;
                if (zh4Var != null && (str = zh4Var.a.a.b) != null) {
                    cn.g(str);
                    b61.Y().i(uo6.M0(2131751945, null)).j();
                    performHapticFeedback(3);
                }
            } else if (b3 == 3 && (bscVar = this.m0) != null && (ai4Var = this.Q) != null && (rh4Var = (vh4Var = ((jh4) ai4Var).a).T) != null && (qh7Var = vh4Var.U) != null) {
                ((j08) rh4Var).u3.b(qh7Var, bscVar);
            }
            f();
            return true;
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1 && actionMasked != 3) {
                return onTouchEvent;
            }
            this.p0 = false;
            return onTouchEvent;
        }
        this.n0 = motionEvent.getX();
        this.o0 = motionEvent.getY();
        this.p0 = onTouchEvent;
        if (!onTouchEvent) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            Layout layout = getLayout();
            if (layout != null) {
                float totalPaddingLeft2 = (x2 - getTotalPaddingLeft()) + getScrollX();
                float totalPaddingTop2 = (y2 - getTotalPaddingTop()) + getScrollY();
                int size2 = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size2) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        if (((z7b) obj2).getBounds().contains((int) totalPaddingLeft2, (int) totalPaddingTop2)) {
                            b = 1;
                            break;
                        }
                    } else {
                        ArrayList arrayList2 = this.T;
                        int size3 = arrayList2.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size3) {
                                Object obj3 = arrayList2.get(i3);
                                i3++;
                                zh4 zh4Var2 = (zh4) obj3;
                                if (zh4Var2.a.d.m(totalPaddingLeft2, totalPaddingTop2 - zh4Var2.b, layout.getWidth())) {
                                    this.l0 = zh4Var2;
                                    b = 2;
                                    break;
                                }
                            } else if (totalPaddingTop2 >= 0.0f && totalPaddingTop2 <= layout.getHeight()) {
                                int lineForVertical = layout.getLineForVertical((int) totalPaddingTop2);
                                if (totalPaddingLeft2 >= layout.getLineLeft(lineForVertical) && totalPaddingLeft2 <= layout.getLineRight(lineForVertical)) {
                                    int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft2);
                                    if (layout.getText() instanceof Spanned) {
                                        bsc[] bscVarArr = (bsc[]) ((Spanned) layout.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, bsc.class);
                                        if (bscVarArr.length > 0 && this.Q != null) {
                                            this.m0 = bscVarArr[0];
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                this.k0 = b;
                boolean z = b != 0;
                if (b == 2) {
                    invalidate();
                }
                onTouchEvent = z;
            }
            b = 0;
            this.k0 = b;
            if (b != 0) {
            }
            if (b == 2) {
            }
            onTouchEvent = z;
        }
        if (onTouchEvent) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return onTouchEvent;
    }

    public void setAccentColor(int i) {
        if (this.R != i) {
            this.R = i;
            invalidate();
        }
    }

    public void setMonoCopier(ai4 ai4Var) {
        this.Q = ai4Var;
    }
}
