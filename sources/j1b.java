// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Stack;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class j1b extends TextView implements yyb {
    public static Field S;
    public static Class T;
    public static Method U;
    public final k0c E;
    public CharacterStyle F;
    public td6 G;
    public td6 H;
    public vd6 I;
    public PorterDuffColorFilter J;
    public final boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public Layout O;
    public int P;
    public boolean Q;
    public Object R;
    public final wl0 a;
    public final ArrayList b;
    public final Stack c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int h;
    private Path n;
    public boolean r;
    public byte s;
    public xm w;
    public boolean x;
    public final rd6 y;

    public j1b(k0c k0cVar, Context context, boolean z) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = new Stack();
        this.n = new Path();
        this.r = true;
        this.s = (byte) 0;
        this.x = true;
        this.K = true;
        this.O = null;
        this.y = new rd6(this);
        this.E = k0cVar;
        this.a = new wl0(this, arrayList, new z51((byte) 14, this, z));
    }

    public ClickableSpan a(int i, int i2) {
        Layout layout = getLayout();
        if (layout == null) {
            return null;
        }
        int paddingLeft = i - getPaddingLeft();
        int paddingTop = i2 - getPaddingTop();
        int lineForVertical = layout.getLineForVertical(paddingTop);
        float f = paddingLeft;
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
        float lineLeft = layout.getLineLeft(lineForVertical);
        if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && paddingTop >= 0 && paddingTop <= layout.getHeight()) {
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) new SpannableString(layout.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0 && !bm.E1()) {
                return clickableSpanArr[0];
            }
        }
        return null;
    }

    public final void b() {
        j1b j1bVar;
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return;
        }
        Stack stack = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (this.d) {
            invalidate();
            return;
        }
        if (getLayout() == null || !(getText() instanceof Spanned)) {
            j1bVar = this;
        } else {
            short s = d1b.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i = measuredWidth;
            j1bVar = this;
            d1b.a(j1bVar, layout, 0, i, (Spanned) getText(), stack, arrayList, null);
        }
        j1bVar.invalidate();
    }

    public final void c(float f, float f2) {
        this.e = false;
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            this.d = true;
            b();
            return;
        }
        this.f = true;
        int i = this.h + 1;
        this.h = i;
        ((d1b) arrayList.get(0)).q = new i1b(this, i, (byte) 0);
        float hypot = (float) Math.hypot(getWidth(), getHeight());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((d1b) obj).j(f, f2, hypot, false);
        }
    }

    public final void d(boolean z) {
        int length = (getLayout() == null || getLayout().getText() == null) ? 0 : getLayout().getText().length();
        if (!z && this.O == getLayout() && this.P == length) {
            return;
        }
        this.w = bn.update(this.s, this, this.w, getLayout());
        this.O = getLayout();
        this.P = length;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        CharacterStyle characterStyle;
        rd6 rd6Var = this.y;
        if (rd6Var != null) {
            Layout layout = getLayout();
            ClickableSpan a = a((int) motionEvent.getX(), (int) motionEvent.getY());
            if (a != null && motionEvent.getAction() == 0) {
                vd6 vd6Var = new vd6(a, this.E, motionEvent.getX(), motionEvent.getY(), 0);
                vd6Var.d(p0c.u0(p0c.we, this.E));
                this.I = vd6Var;
                rd6Var.a(vd6Var, null);
                SpannableString spannableString = new SpannableString(layout.getText());
                int spanStart = spannableString.getSpanStart(this.I.i);
                int spanEnd = spannableString.getSpanEnd(this.I.i);
                kd6 b = this.I.b();
                b.d(layout, spanStart, this.K ? 0.0f : getPaddingTop());
                layout.getSelectionPath(spanStart, spanEnd, b);
                bm.h3(new dra((Object) this, (Object) vd6Var, (Object) a, (byte) 8), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                rd6Var.e(true);
                vd6 vd6Var2 = this.I;
                if (vd6Var2 != null && (characterStyle = vd6Var2.i) == a) {
                    td6 td6Var = this.G;
                    if (td6Var != null) {
                        td6Var.a((ClickableSpan) characterStyle);
                    } else if (characterStyle != null) {
                        ((ClickableSpan) characterStyle).onClick(this);
                    }
                    this.I = null;
                    return true;
                }
                this.I = null;
            }
            if (motionEvent.getAction() == 3) {
                rd6Var.e(true);
                this.I = null;
            }
        }
        if (this.I != null || (this.r && ((GestureDetector) ((pr4) this.a.d).b).onTouchEvent(motionEvent))) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // yyb
    public Layout getStaticTextLayout() {
        return getLayout();
    }

    @Override // android.view.View, xyb
    public final void invalidate() {
        if (!this.Q) {
            this.Q = true;
            try {
                if (T == null) {
                    Field declaredField = TextView.class.getDeclaredField("mEditor");
                    S = declaredField;
                    declaredField.setAccessible(true);
                    Class<?> cls = Class.forName("android.widget.Editor");
                    T = cls;
                    try {
                        Method declaredMethod = cls.getDeclaredMethod("invalidateTextDisplayList", null);
                        U = declaredMethod;
                        declaredMethod.setAccessible(true);
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                zf4.g(th, true);
            }
        }
        super.invalidate();
        if (isHardwareAccelerated()) {
            try {
                if (U != null) {
                    Object obj = this.R;
                    if (obj == null) {
                        obj = S.get(this);
                        this.R = obj;
                    }
                    if (obj != null) {
                        U.invoke(obj, null);
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d(true);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        ArrayList arrayList;
        Canvas canvas2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        canvas.save();
        if (!this.L) {
            canvas.translate(this.M ? 0.0f : paddingLeft, this.N ? 0.0f : paddingTop);
        }
        rd6 rd6Var = this.y;
        if (rd6Var != null && rd6Var.g(canvas)) {
            invalidate();
        }
        canvas.restore();
        ArrayList arrayList2 = this.b;
        if (arrayList2.isEmpty()) {
            super.onDraw(canvas);
        } else {
            canvas.save();
            this.n.rewind();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                Rect bounds = ((d1b) obj).getBounds();
                this.n.addRect(bounds.left + paddingLeft, bounds.top + paddingTop, bounds.right + paddingLeft, bounds.bottom + paddingTop, Path.Direction.CW);
            }
            canvas.clipPath(this.n, Region.Op.DIFFERENCE);
            sy3.n = this.x;
            super.onDraw(canvas);
            sy3.n = true;
            canvas.restore();
            if (((d1b) arrayList2.get(0)).f()) {
                canvas.save();
                canvas.clipPath(this.n);
                this.n.rewind();
                ((d1b) arrayList2.get(0)).e(this.n);
                canvas.clipPath(this.n);
                super.onDraw(canvas);
                canvas.restore();
            }
        }
        d(false);
        if (this.w != null) {
            canvas.save();
            canvas.translate(paddingLeft, paddingTop);
            bn.drawAnimatedEmojis(canvas, getLayout(), this.w, 0.0f, arrayList2, 0.0f, getHeight(), 0.0f, 1.0f, this.J);
            arrayList = arrayList2;
            canvas.restore();
        } else {
            arrayList = arrayList2;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = ((d1b) arrayList.get(0)).n != -1.0f;
        if (z) {
            canvas2 = canvas;
            canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        canvas2.translate(paddingLeft, bm.M(2.0f) + paddingTop);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            d1b d1bVar = (d1b) obj2;
            d1bVar.h(getPaint().getColor());
            d1bVar.draw(canvas2);
        }
        if (z) {
            this.n.rewind();
            ((d1b) arrayList.get(0)).e(this.n);
            canvas2.drawPath(this.n, p0c.ym);
        }
        canvas2.restore();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
        if (this.e) {
            c((getWidth() / 2.0f) - getPaddingLeft(), ((getHeight() / 2.0f) - getPaddingTop()) + getScrollY());
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        b();
        d(true);
    }

    public void setDisablePaddingsOffset(boolean z) {
        this.L = z;
    }

    public void setDisablePaddingsOffsetX(boolean z) {
        this.M = z;
    }

    public void setDisablePaddingsOffsetY(boolean z) {
        this.N = z;
    }

    public void setLoading(CharacterStyle characterStyle) {
        if (this.F != characterStyle) {
            rd6 rd6Var = this.y;
            rd6Var.f();
            this.F = characterStyle;
            ci6 j = rd6.j(getLayout(), characterStyle, getPaddingTop());
            if (j != null) {
                int u0 = p0c.u0(p0c.we, this.E);
                j.h(p0c.p1(0.8f, u0), p0c.p1(1.3f, u0), p0c.p1(1.0f, u0), p0c.p1(4.0f, u0));
                j.x.setStrokeWidth(bm.O(1.25f));
                rd6Var.b(j, null);
            }
        }
    }

    public void setOnLinkLongPressListener(td6 td6Var) {
        this.H = td6Var;
    }

    public void setOnLinkPressListener(td6 td6Var) {
        this.G = td6Var;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.h++;
        this.e = false;
        this.f = false;
        this.d = false;
        super.setText(charSequence, bufferType);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.J = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
    }

    public void setUseAlphaForEmoji(boolean z) {
        this.x = z;
    }

    public void setClearLinkOnLongPress(boolean z) {
    }

    public j1b(Context context) {
        this(null, context, true);
    }
}
