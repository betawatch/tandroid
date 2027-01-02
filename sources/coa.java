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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class coa extends TextView implements mte {
    public static Field V;
    public static Class W;
    public static Method a0;
    public final ave H;
    public CharacterStyle I;
    public w76 J;
    public w76 K;
    public y76 L;
    public PorterDuffColorFilter M;
    public final boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public Layout R;
    public int S;
    public boolean T;
    public Object U;
    public final fm0 a;
    public final ArrayList b;
    public final Stack c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int h;
    private Path n;
    public boolean r;
    public byte s;
    public ln w;
    public boolean x;
    public final u76 y;

    public coa(ave aveVar, Context context, boolean z) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = new Stack();
        this.n = new Path();
        this.r = true;
        this.s = (byte) 0;
        this.x = true;
        this.N = true;
        this.R = null;
        this.y = new u76(this);
        this.H = aveVar;
        this.a = new fm0(this, arrayList, new s51(this, z, (byte) 14));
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
            if (clickableSpanArr.length != 0 && !pm.E1()) {
                return clickableSpanArr[0];
            }
        }
        return null;
    }

    public final void b() {
        coa coaVar;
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
            coaVar = this;
        } else {
            short s = wna.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i = measuredWidth;
            coaVar = this;
            wna.a(coaVar, layout, 0, i, (Spanned) getText(), stack, arrayList, null);
        }
        coaVar.invalidate();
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
        ((wna) arrayList.get(0)).q = new boa(this, i, (byte) 0);
        float hypot = (float) Math.hypot(getWidth(), getHeight());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((wna) obj).j(f, f2, hypot, false);
        }
    }

    public final void d(boolean z) {
        int length = (getLayout() == null || getLayout().getText() == null) ? 0 : getLayout().getText().length();
        if (!z && this.R == getLayout() && this.S == length) {
            return;
        }
        this.w = pn.update(this.s, this, this.w, getLayout());
        this.R = getLayout();
        this.S = length;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        CharacterStyle characterStyle;
        u76 u76Var = this.y;
        if (u76Var != null) {
            Layout layout = getLayout();
            ClickableSpan a = a((int) motionEvent.getX(), (int) motionEvent.getY());
            if (a != null && motionEvent.getAction() == 0) {
                y76 y76Var = new y76(a, this.H, motionEvent.getX(), motionEvent.getY(), 0);
                y76Var.d(eve.u0(eve.we, this.H));
                this.L = y76Var;
                u76Var.a(y76Var, null);
                SpannableString spannableString = new SpannableString(layout.getText());
                int spanStart = spannableString.getSpanStart(this.L.i);
                int spanEnd = spannableString.getSpanEnd(this.L.i);
                n76 b = this.L.b();
                b.d(layout, spanStart, this.N ? 0.0f : getPaddingTop());
                layout.getSelectionPath(spanStart, spanEnd, b);
                pm.i3(new y9a((Object) this, (Object) y76Var, (Object) a, (byte) 11), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                u76Var.f(true);
                y76 y76Var2 = this.L;
                if (y76Var2 != null && (characterStyle = y76Var2.i) == a) {
                    w76 w76Var = this.J;
                    if (w76Var != null) {
                        w76Var.a((ClickableSpan) characterStyle);
                    } else if (characterStyle != null) {
                        ((ClickableSpan) characterStyle).onClick(this);
                    }
                    this.L = null;
                    return true;
                }
                this.L = null;
            }
            if (motionEvent.getAction() == 3) {
                u76Var.f(true);
                this.L = null;
            }
        }
        if (this.L != null || (this.r && ((GestureDetector) ((ya3) this.a.d).b).onTouchEvent(motionEvent))) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // mte
    public Layout getStaticTextLayout() {
        return getLayout();
    }

    @Override // android.view.View, lte
    public final void invalidate() {
        if (!this.T) {
            this.T = true;
            try {
                if (W == null) {
                    Field declaredField = TextView.class.getDeclaredField("mEditor");
                    V = declaredField;
                    declaredField.setAccessible(true);
                    Class<?> cls = Class.forName("android.widget.Editor");
                    W = cls;
                    try {
                        Method declaredMethod = cls.getDeclaredMethod("invalidateTextDisplayList", null);
                        a0 = declaredMethod;
                        declaredMethod.setAccessible(true);
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        super.invalidate();
        if (isHardwareAccelerated()) {
            try {
                if (a0 != null) {
                    Object obj = this.U;
                    if (obj == null) {
                        obj = V.get(this);
                        this.U = obj;
                    }
                    if (obj != null) {
                        a0.invoke(obj, null);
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
        if (!this.O) {
            canvas.translate(this.P ? 0.0f : paddingLeft, this.Q ? 0.0f : paddingTop);
        }
        u76 u76Var = this.y;
        if (u76Var != null && u76Var.h(canvas)) {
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
                Rect bounds = ((wna) obj).getBounds();
                this.n.addRect(bounds.left + paddingLeft, bounds.top + paddingTop, bounds.right + paddingLeft, bounds.bottom + paddingTop, Path.Direction.CW);
            }
            canvas.clipPath(this.n, Region.Op.DIFFERENCE);
            lw3.n = this.x;
            super.onDraw(canvas);
            lw3.n = true;
            canvas.restore();
            if (((wna) arrayList2.get(0)).f()) {
                canvas.save();
                canvas.clipPath(this.n);
                this.n.rewind();
                ((wna) arrayList2.get(0)).e(this.n);
                canvas.clipPath(this.n);
                super.onDraw(canvas);
                canvas.restore();
            }
        }
        d(false);
        if (this.w != null) {
            canvas.save();
            canvas.translate(paddingLeft, paddingTop);
            pn.drawAnimatedEmojis(canvas, getLayout(), this.w, 0.0f, arrayList2, 0.0f, getHeight(), 0.0f, 1.0f, this.M);
            arrayList = arrayList2;
            canvas.restore();
        } else {
            arrayList = arrayList2;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = ((wna) arrayList.get(0)).n != -1.0f;
        if (z) {
            canvas2 = canvas;
            canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        canvas2.translate(paddingLeft, pm.M(2.0f) + paddingTop);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            wna wnaVar = (wna) obj2;
            wnaVar.h(getPaint().getColor());
            wnaVar.draw(canvas2);
        }
        if (z) {
            this.n.rewind();
            ((wna) arrayList.get(0)).e(this.n);
            canvas2.drawPath(this.n, eve.ym);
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
        this.O = z;
    }

    public void setDisablePaddingsOffsetX(boolean z) {
        this.P = z;
    }

    public void setDisablePaddingsOffsetY(boolean z) {
        this.Q = z;
    }

    public void setLoading(CharacterStyle characterStyle) {
        if (this.I != characterStyle) {
            u76 u76Var = this.y;
            u76Var.g();
            this.I = characterStyle;
            ec6 k = u76.k(getLayout(), characterStyle, getPaddingTop());
            if (k != null) {
                int u0 = eve.u0(eve.we, this.H);
                k.g(eve.q1(0.8f, u0), eve.q1(1.3f, u0), eve.q1(1.0f, u0), eve.q1(4.0f, u0));
                k.x.setStrokeWidth(pm.O(1.25f));
                u76Var.b(k, null);
            }
        }
    }

    public void setOnLinkLongPressListener(w76 w76Var) {
        this.K = w76Var;
    }

    public void setOnLinkPressListener(w76 w76Var) {
        this.J = w76Var;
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
        this.M = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
    }

    public void setUseAlphaForEmoji(boolean z) {
        this.x = z;
    }

    public void setClearLinkOnLongPress(boolean z) {
    }

    public coa(Context context) {
        this(null, context, true);
    }
}
