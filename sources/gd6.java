// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class gd6 extends TextView {
    public static Field J;
    public static Class K;
    public static Method L;
    public Object E;
    public boolean F;
    public boolean G;
    public PorterDuffColorFilter H;
    public int I;
    public final boolean a;
    public final dd6 b;
    public final ayb c;
    public xm d;
    public hd6 e;
    public fd6 f;
    public fd6 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public CharacterStyle w;
    public int x;
    public boolean y;

    public gd6(Context context, ayb aybVar) {
        super(context);
        this.F = false;
        this.G = true;
        this.a = false;
        this.b = new dd6(this);
        this.c = aybVar;
    }

    public int a() {
        return 0;
    }

    public final ClickableSpan b(int i, int i2) {
        Layout layout = getLayout();
        if (layout == null) {
            return null;
        }
        int paddingLeft = i - getPaddingLeft();
        int textPaddingTop = i2 - getTextPaddingTop();
        int lineForVertical = layout.getLineForVertical(textPaddingTop);
        float f = paddingLeft;
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
        float lineLeft = layout.getLineLeft(lineForVertical);
        if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && textPaddingTop >= 0 && textPaddingTop <= layout.getHeight()) {
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) new SpannableString(layout.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0 && !bm.D1()) {
                return clickableSpanArr[0];
            }
        }
        return null;
    }

    public int c() {
        return eyb.u0(eyb.we, this.c);
    }

    public int getTextPaddingTop() {
        int paddingTop = getPaddingTop();
        return (getGravity() != 17 || getLayout() == null) ? paddingTop : Math.max(0, (((getHeight() - getPaddingTop()) - getPaddingBottom()) - getLayout().getHeight()) / 2) + paddingTop;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (!this.y) {
            this.y = true;
            try {
                if (K == null) {
                    Field declaredField = TextView.class.getDeclaredField("mEditor");
                    J = declaredField;
                    declaredField.setAccessible(true);
                    Class<?> cls = Class.forName("android.widget.Editor");
                    K = cls;
                    try {
                        Method declaredMethod = cls.getDeclaredMethod("invalidateTextDisplayList", null);
                        L = declaredMethod;
                        declaredMethod.setAccessible(true);
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                cg4.g(th, true);
            }
        }
        super.invalidate();
        if (isHardwareAccelerated()) {
            try {
                if (L != null) {
                    Object obj = this.E;
                    if (obj == null) {
                        obj = J.get(this);
                        this.E = obj;
                    }
                    if (obj != null) {
                        L.invoke(obj, null);
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = bn.update(a(), this, this.d, getLayout());
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bn.release(this, this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        boolean z;
        Layout layout;
        if (!this.a) {
            canvas.save();
            if (!this.n) {
                canvas.translate(this.r ? 0.0f : getPaddingLeft(), this.s ? 0.0f : getTextPaddingTop());
            }
            dd6 dd6Var = this.b;
            if (dd6Var != null && dd6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        boolean z2 = false;
        try {
            layout = getLayout();
            float height = ((getGravity() & 16) == 0 || layout == null) ? 0.0f : ((((getHeight() - getPaddingTop()) - getPaddingBottom()) - layout.getHeight()) / 2.0f) + getPaddingTop();
            if (height == 0.0f && getPaddingLeft() == 0) {
                z = false;
            } else {
                canvas.save();
                try {
                    canvas.translate(getPaddingLeft(), height);
                    z = true;
                } catch (Exception e) {
                    e = e;
                    canvas2 = canvas;
                    z2 = true;
                    if (!this.F) {
                        cg4.g(e, true);
                    }
                    this.F = true;
                    z = z2;
                    if (z) {
                    }
                }
            }
            try {
                this.d = bn.update(a(), this, this.d, getLayout());
                if (this.G && (this.H == null || this.I != getPaint().linkColor)) {
                    int i = getPaint().linkColor;
                    this.I = i;
                    this.H = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
                }
                canvas2 = canvas;
            } catch (Exception e2) {
                e = e2;
                canvas2 = canvas;
            }
        } catch (Exception e3) {
            e = e3;
            canvas2 = canvas;
        }
        try {
            bn.drawAnimatedEmojis(canvas2, layout, this.d, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, this.H);
        } catch (Exception e4) {
            e = e4;
            z2 = z;
            if (!this.F) {
            }
            this.F = true;
            z = z2;
            if (z) {
            }
        }
        if (z) {
            canvas2.restore();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.x;
        if (i3 > 0) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i)), View.MeasureSpec.getMode(i));
        }
        super.onMeasure(i, i2);
        this.d = bn.update(a(), this, this.d, getLayout());
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        CharacterStyle characterStyle;
        dd6 dd6Var = this.b;
        if (dd6Var != null) {
            Layout layout = getLayout();
            ClickableSpan b = b((int) motionEvent.getX(), (int) motionEvent.getY());
            if (b != null && motionEvent.getAction() == 0) {
                hd6 hd6Var = new hd6(b, this.c, motionEvent.getX(), motionEvent.getY(), 0);
                hd6Var.d(c());
                this.e = hd6Var;
                dd6Var.a(hd6Var, null);
                SpannableString spannableString = new SpannableString(layout.getText());
                int spanStart = spannableString.getSpanStart(this.e.i);
                int spanEnd = spannableString.getSpanEnd(this.e.i);
                wc6 b2 = this.e.b();
                b2.d(layout, spanStart, getPaddingTop());
                layout.getSelectionPath(spanStart, spanEnd, b2);
                bm.g3(new sz5(this, hd6Var, b, (byte) 15), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                dd6Var.e(true);
                hd6 hd6Var2 = this.e;
                if (hd6Var2 != null && (characterStyle = hd6Var2.i) == b) {
                    fd6 fd6Var = this.f;
                    if (fd6Var != null) {
                        fd6Var.a((ClickableSpan) characterStyle);
                    } else if (characterStyle != null) {
                        ((ClickableSpan) characterStyle).onClick(this);
                    }
                    this.e = null;
                    return true;
                }
                this.e = null;
            }
            if (motionEvent.getAction() == 3) {
                dd6Var.e(true);
                this.e = null;
            }
        }
        return this.e != null || super.onTouchEvent(motionEvent);
    }

    public void setDisablePaddingsOffset(boolean z) {
        this.n = z;
    }

    public void setDisablePaddingsOffsetX(boolean z) {
        this.r = z;
    }

    public void setDisablePaddingsOffsetY(boolean z) {
        this.s = z;
    }

    public void setEmojiColor(int i) {
        this.G = false;
        this.H = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        invalidate();
    }

    public void setLoading(CharacterStyle characterStyle) {
        if (this.w != characterStyle) {
            dd6 dd6Var = this.b;
            dd6Var.f();
            this.w = characterStyle;
            oh6 j = dd6.j(getLayout(), characterStyle, getPaddingTop());
            if (j != null) {
                int d = d(eyb.u0(eyb.we, this.c));
                j.h(eyb.p1(0.8f, d), eyb.p1(1.3f, d), eyb.p1(1.0f, d), eyb.p1(4.0f, d));
                j.x.setStrokeWidth(bm.O(1.25f));
                dd6Var.b(j, null);
            }
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        this.x = i;
    }

    public void setOnLinkLongPressListener(fd6 fd6Var) {
        this.h = fd6Var;
    }

    public void setOnLinkPressListener(fd6 fd6Var) {
        this.f = fd6Var;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.d = bn.update(a(), this, this.d, getLayout());
    }

    public gd6(Context context) {
        this(context, null);
    }

    public gd6(Context context, dd6 dd6Var, ayb aybVar) {
        super(context);
        this.F = false;
        this.G = true;
        this.a = true;
        this.b = dd6Var;
        this.c = aybVar;
    }

    public int d(int i) {
        return i;
    }
}
