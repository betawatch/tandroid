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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class sb4 extends t96 {
    public final atb M;
    public qb4 N;
    public int O;
    public ArrayList P;
    public final ArrayList Q;
    public final ArrayList R;
    public final Stack S;
    public boolean T;
    public boolean U;
    private final Path V;
    public Layout W;
    public SpannableStringBuilder a0;
    public int b0;
    public final Paint c0;
    private final Path d0;
    public final float[] e0;
    public Drawable f0;
    public int g0;
    public byte h0;
    public pb4 i0;
    public kdc j0;
    public float k0;
    public float l0;
    public boolean m0;

    public sb4(Context context, atb atbVar) {
        super(context, atbVar);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new Stack();
        this.V = new Path();
        this.c0 = new Paint(1);
        this.d0 = new Path();
        this.e0 = new float[8];
        this.h0 = (byte) 0;
        this.M = atbVar;
    }

    public final void e(SpannableStringBuilder spannableStringBuilder) {
        setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (getText() instanceof Spannable) {
            Spannable spannable = (Spannable) getText();
            for (ob4 ob4Var : (ob4[]) spannable.getSpans(0, spannable.length(), ob4.class)) {
                if (!TextUtils.isEmpty(ob4Var.a.a)) {
                    try {
                        pl2.c(spannable, spannable.getSpanStart(ob4Var), spannable.getSpanEnd(ob4Var), ob4Var.a.a);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public final void f() {
        this.m0 = false;
        this.h0 = (byte) 0;
        this.j0 = null;
        if (this.i0 != null) {
            this.i0 = null;
            invalidate();
        }
    }

    public final void g() {
        sb4 sb4Var;
        ArrayList arrayList = this.R;
        if (arrayList == null) {
            return;
        }
        Stack stack = this.S;
        stack.addAll(arrayList);
        arrayList.clear();
        if (this.T || getLayout() == null || !(getText() instanceof Spanned)) {
            sb4Var = this;
        } else {
            ArrayList arrayList2 = this.P;
            short s = mua.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i = measuredWidth;
            sb4Var = this;
            mua.a(sb4Var, layout, 0, i, (Spanned) getText(), stack, arrayList, arrayList2);
        }
        sb4Var.invalidate();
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

    @Override // t96, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList;
        float f;
        boolean z;
        j69[] j69VarArr;
        int i;
        float f2;
        float f3;
        int i2;
        float f4;
        float[] fArr;
        Canvas canvas2 = canvas;
        Layout layout = getLayout();
        Layout layout2 = this.W;
        ArrayList arrayList2 = this.Q;
        if (layout != layout2) {
            this.W = layout;
            this.P = j69.g(layout, this.P);
            arrayList2.clear();
            if (layout != null && (layout.getText() instanceof Spanned)) {
                Spanned spanned = (Spanned) layout.getText();
                for (ob4 ob4Var : (ob4[]) spanned.getSpans(0, spanned.length(), ob4.class)) {
                    int spanStart = spanned.getSpanStart(ob4Var);
                    int spanEnd = spanned.getSpanEnd(ob4Var);
                    if (spanStart >= 0 && spanEnd > spanStart) {
                        pb4 pb4Var = new pb4();
                        pb4Var.a = ob4Var;
                        int lineForOffset = layout.getLineForOffset(spanStart);
                        int lineForOffset2 = layout.getLineForOffset(Math.max(spanStart, spanEnd - 1));
                        pb4Var.b = ob4Var.c() + layout.getLineTop(lineForOffset);
                        ob4Var.d.w = Math.max(0, (layout.getLineBottom(lineForOffset2) - ob4Var.b()) - pb4Var.b);
                        arrayList2.add(pb4Var);
                    }
                }
            }
            g();
        }
        float totalPaddingLeft = getTotalPaddingLeft() - getScrollX();
        float totalPaddingTop = getTotalPaddingTop() - getScrollY();
        Layout layout3 = getLayout();
        if (layout3 != null && (((arrayList = this.P) != null && !arrayList.isEmpty()) || !arrayList2.isEmpty())) {
            canvas2.save();
            canvas2.translate(totalPaddingLeft, totalPaddingTop);
            boolean z2 = layout3.getText() instanceof Spanned;
            atb atbVar = this.M;
            if (z2) {
                Spanned spanned2 = (Spanned) layout3.getText();
                j69[] j69VarArr2 = (j69[]) spanned2.getSpans(0, spanned2.length(), j69.class);
                if (j69VarArr2.length != 0) {
                    int i3 = this.O;
                    if (i3 == 0) {
                        i3 = etb.v0(etb.Ld, atbVar);
                    }
                    Drawable drawable = this.f0;
                    if (drawable == null) {
                        drawable = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                        this.f0 = drawable;
                    }
                    if (this.g0 != i3) {
                        this.g0 = i3;
                        drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
                    }
                    float width = layout3.getWidth();
                    float M = gl.M(5.0f);
                    int length = j69VarArr2.length;
                    int i4 = 0;
                    while (i4 < length) {
                        j69 j69Var = j69VarArr2[i4];
                        int spanStart2 = spanned2.getSpanStart(j69Var);
                        int spanEnd2 = spanned2.getSpanEnd(j69Var);
                        if (spanStart2 < 0 || spanEnd2 <= spanStart2) {
                            j69VarArr = j69VarArr2;
                            i = i3;
                            f2 = width;
                            f3 = M;
                            i2 = length;
                        } else {
                            j69VarArr = j69VarArr2;
                            int lineForOffset3 = layout3.getLineForOffset(spanStart2);
                            int lineForOffset4 = layout3.getLineForOffset(Math.max(spanStart2, spanEnd2 - 1));
                            float M2 = gl.M(4.0f) + layout3.getLineTop(lineForOffset3);
                            float lineBottom = layout3.getLineBottom(lineForOffset4) - gl.M(4.0f);
                            f3 = M;
                            gl.P.set(0.0f, M2, width, lineBottom);
                            int i5 = 0;
                            while (true) {
                                f4 = M2;
                                fArr = this.e0;
                                if (i5 >= 8) {
                                    break;
                                }
                                fArr[i5] = f3;
                                i5++;
                                M2 = f4;
                            }
                            this.d0.rewind();
                            Path path = this.d0;
                            RectF rectF = gl.P;
                            f2 = width;
                            path.addRoundRect(rectF, fArr, Path.Direction.CW);
                            canvas2.save();
                            canvas2.clipPath(this.d0);
                            int p1 = etb.p1(0.1f, i3);
                            int i6 = length;
                            Paint paint = this.c0;
                            paint.setColor(p1);
                            canvas2.drawRect(rectF, paint);
                            paint.setColor(i3);
                            i2 = i6;
                            canvas2.drawRect(0.0f, f4, gl.M(3.0f), lineBottom, paint);
                            canvas2.restore();
                            i = i3;
                            this.f0.setBounds((int) ((f2 - gl.M(4.0f)) - this.f0.getIntrinsicWidth()), (int) (gl.M(4.0f) + f4), (int) (f2 - gl.M(4.0f)), (int) (f4 + gl.M(4.0f) + this.f0.getIntrinsicHeight()));
                            this.f0.draw(canvas2);
                        }
                        i4++;
                        length = i2;
                        j69VarArr2 = j69VarArr;
                        M = f3;
                        width = f2;
                        i3 = i;
                    }
                }
            }
            int v0 = etb.v0(etb.ol, atbVar);
            int p12 = etb.p1(0.5f, etb.v0(etb.Vc, atbVar));
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                int i8 = i7 + 1;
                pb4 pb4Var2 = (pb4) arrayList2.get(i7);
                canvas2.save();
                canvas2.translate(0.0f, pb4Var2.b);
                w77 w77Var = pb4Var2.a.d;
                float width2 = layout3.getWidth();
                if (this.i0 == pb4Var2) {
                    f = width2;
                    z = true;
                } else {
                    f = width2;
                    z = false;
                }
                Canvas canvas3 = canvas2;
                w77Var.k(canvas3, f, v0, p12, z, 1.0f);
                canvas2 = canvas3;
                canvas2.restore();
                i7 = i8;
            }
            canvas2.restore();
        }
        ArrayList arrayList3 = this.R;
        if (arrayList3.isEmpty()) {
            super.onDraw(canvas);
            return;
        }
        canvas2.save();
        this.V.rewind();
        int size2 = arrayList3.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj = arrayList3.get(i9);
            i9++;
            Rect bounds = ((mua) obj).getBounds();
            this.V.addRect(bounds.left + totalPaddingLeft, bounds.top + totalPaddingTop, bounds.right + totalPaddingLeft, bounds.bottom + totalPaddingTop, Path.Direction.CW);
        }
        canvas2.clipPath(this.V, Region.Op.DIFFERENCE);
        super.onDraw(canvas);
        canvas2.restore();
        if (((mua) arrayList3.get(0)).f()) {
            canvas2.save();
            canvas2.clipPath(this.V);
            this.V.rewind();
            ((mua) arrayList3.get(0)).e(this.V);
            canvas2.clipPath(this.V);
            super.onDraw(canvas);
            canvas2.restore();
        }
        boolean z3 = ((mua) arrayList3.get(0)).n != -1.0f;
        if (z3) {
            canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null, 31);
        } else {
            canvas2.save();
        }
        canvas2.translate(totalPaddingLeft, totalPaddingTop + gl.M(2.0f));
        int size3 = arrayList3.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj2 = arrayList3.get(i10);
            i10++;
            mua muaVar = (mua) obj2;
            muaVar.i(getPaint().getColor());
            muaVar.draw(canvas2);
        }
        if (z3) {
            this.V.rewind();
            ((mua) arrayList3.get(0)).e(this.V);
            canvas2.drawPath(this.V, etb.Gm);
        }
        canvas2.restore();
    }

    @Override // t96, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i) - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        if (this.a0 != null && size > 0 && size != this.b0) {
            this.b0 = size;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.a0);
            if ((h(spannableStringBuilder, j69.class, size - gl.M(26.0f)) | h(spannableStringBuilder, ob4.class, size - gl.M(14.0f))) || getText() == null || getText().length() != this.a0.length()) {
                e(spannableStringBuilder);
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.W = null;
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.W = null;
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e9  */
    @Override // t96, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        kdc kdcVar;
        qb4 qb4Var;
        mb4 mb4Var;
        jb4 jb4Var;
        z77 z77Var;
        int actionMasked = motionEvent.getActionMasked();
        byte b = 3;
        if ((this.m0 || this.h0 != 0) && actionMasked == 2) {
            float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
            if (Math.abs(motionEvent.getX() - this.k0) > scaledTouchSlop || Math.abs(motionEvent.getY() - this.l0) > scaledTouchSlop) {
                if (this.m0) {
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
        byte b2 = this.h0;
        ArrayList arrayList = this.R;
        if (b2 != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    f();
                }
                return true;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            byte b3 = this.h0;
            if (b3 == 1) {
                float totalPaddingLeft = (x - getTotalPaddingLeft()) + getScrollX();
                float totalPaddingTop = (y - getTotalPaddingTop()) + getScrollY();
                if (!this.T && !this.U && !arrayList.isEmpty()) {
                    this.U = true;
                    ((mua) arrayList.get(0)).q = new nb4(this, (byte) 1);
                    float hypot = (float) Math.hypot(getWidth(), getHeight());
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((mua) obj).k(totalPaddingLeft, totalPaddingTop, hypot, false);
                    }
                }
            } else if (b3 == 2) {
                pb4 pb4Var = this.i0;
                if (pb4Var != null && (str = pb4Var.a.a.b) != null) {
                    gl.g(str);
                    p31.Y().i(ue6.M0(2131751979, null)).j();
                    performHapticFeedback(3);
                }
            } else if (b3 == 3 && (kdcVar = this.j0) != null && (qb4Var = this.N) != null && (jb4Var = (mb4Var = ((db4) qb4Var).a).J) != null && (z77Var = mb4Var.K) != null) {
                ((dq7) jb4Var).q3.b(z77Var, kdcVar);
            }
            f();
            return true;
        }
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1 && actionMasked != 3) {
                return onTouchEvent;
            }
            this.m0 = false;
            return onTouchEvent;
        }
        this.k0 = motionEvent.getX();
        this.l0 = motionEvent.getY();
        this.m0 = onTouchEvent;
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
                        if (((mua) obj2).getBounds().contains((int) totalPaddingLeft2, (int) totalPaddingTop2)) {
                            b = 1;
                            break;
                        }
                    } else {
                        ArrayList arrayList2 = this.Q;
                        int size3 = arrayList2.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size3) {
                                Object obj3 = arrayList2.get(i3);
                                i3++;
                                pb4 pb4Var2 = (pb4) obj3;
                                if (pb4Var2.a.d.m(totalPaddingLeft2, totalPaddingTop2 - pb4Var2.b, layout.getWidth())) {
                                    this.i0 = pb4Var2;
                                    b = 2;
                                    break;
                                }
                            } else if (totalPaddingTop2 >= 0.0f && totalPaddingTop2 <= layout.getHeight()) {
                                int lineForVertical = layout.getLineForVertical((int) totalPaddingTop2);
                                if (totalPaddingLeft2 >= layout.getLineLeft(lineForVertical) && totalPaddingLeft2 <= layout.getLineRight(lineForVertical)) {
                                    int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft2);
                                    if (layout.getText() instanceof Spanned) {
                                        kdc[] kdcVarArr = (kdc[]) ((Spanned) layout.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, kdc.class);
                                        if (kdcVarArr.length > 0 && this.N != null) {
                                            this.j0 = kdcVarArr[0];
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                this.h0 = b;
                boolean z = b != 0;
                if (b == 2) {
                    invalidate();
                }
                onTouchEvent = z;
            }
            b = 0;
            this.h0 = b;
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
        if (this.O != i) {
            this.O = i;
            invalidate();
        }
    }

    public void setMonoCopier(qb4 qb4Var) {
        this.N = qb4Var;
    }
}
