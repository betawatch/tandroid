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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class tj6 extends TextView {
    public static Field M;
    public static Class N;
    public static Method O;
    public Object H;
    public boolean I;
    public boolean J;
    public PorterDuffColorFilter K;
    public int L;
    public final boolean a;
    public final qj6 b;
    public final z6c c;
    public yn d;
    public uj6 e;
    public sj6 f;
    public sj6 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public CharacterStyle w;
    public int x;
    public boolean y;

    public tj6(Context context, z6c z6cVar) {
        super(context);
        this.I = false;
        this.J = true;
        this.a = false;
        this.b = new qj6(this);
        this.c = z6cVar;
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
            if (clickableSpanArr.length != 0 && !cn.E1()) {
                return clickableSpanArr[0];
            }
        }
        return null;
    }

    public int c() {
        return d7c.u0(d7c.we, this.c);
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
                if (N == null) {
                    Field declaredField = TextView.class.getDeclaredField("mEditor");
                    M = declaredField;
                    declaredField.setAccessible(true);
                    Class<?> cls = Class.forName("android.widget.Editor");
                    N = cls;
                    try {
                        Method declaredMethod = cls.getDeclaredMethod("invalidateTextDisplayList", null);
                        O = declaredMethod;
                        declaredMethod.setAccessible(true);
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                rk4.g(th, true);
            }
        }
        super.invalidate();
        if (isHardwareAccelerated()) {
            try {
                if (O != null) {
                    Object obj = this.H;
                    if (obj == null) {
                        obj = M.get(this);
                        this.H = obj;
                    }
                    if (obj != null) {
                        O.invoke(obj, null);
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = co.update(a(), this, this.d, getLayout());
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        co.release(this, this.d);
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
            qj6 qj6Var = this.b;
            if (qj6Var != null && qj6Var.g(canvas)) {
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
                    if (!this.I) {
                        rk4.g(e, true);
                    }
                    this.I = true;
                    z = z2;
                    if (z) {
                    }
                }
            }
            try {
                this.d = co.update(a(), this, this.d, getLayout());
                if (this.J && (this.K == null || this.L != getPaint().linkColor)) {
                    int i = getPaint().linkColor;
                    this.L = i;
                    this.K = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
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
            co.drawAnimatedEmojis(canvas2, layout, this.d, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, this.K);
        } catch (Exception e4) {
            e = e4;
            z2 = z;
            if (!this.I) {
            }
            this.I = true;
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
        this.d = co.update(a(), this, this.d, getLayout());
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        CharacterStyle characterStyle;
        qj6 qj6Var = this.b;
        if (qj6Var != null) {
            Layout layout = getLayout();
            ClickableSpan b = b((int) motionEvent.getX(), (int) motionEvent.getY());
            if (b != null && motionEvent.getAction() == 0) {
                uj6 uj6Var = new uj6(b, this.c, motionEvent.getX(), motionEvent.getY(), 0);
                uj6Var.d(c());
                this.e = uj6Var;
                qj6Var.a(uj6Var, null);
                SpannableString spannableString = new SpannableString(layout.getText());
                int spanStart = spannableString.getSpanStart(this.e.i);
                int spanEnd = spannableString.getSpanEnd(this.e.i);
                jj6 b2 = this.e.b();
                b2.d(layout, spanStart, getPaddingTop());
                layout.getSelectionPath(spanStart, spanEnd, b2);
                cn.h3(new h56((Object) this, (Object) uj6Var, (Object) b, (byte) 18), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                qj6Var.e(true);
                uj6 uj6Var2 = this.e;
                if (uj6Var2 != null && (characterStyle = uj6Var2.i) == b) {
                    sj6 sj6Var = this.f;
                    if (sj6Var != null) {
                        sj6Var.a((ClickableSpan) characterStyle);
                    } else if (characterStyle != null) {
                        ((ClickableSpan) characterStyle).onClick(this);
                    }
                    this.e = null;
                    return true;
                }
                this.e = null;
            }
            if (motionEvent.getAction() == 3) {
                qj6Var.e(true);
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
        this.J = false;
        this.K = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        invalidate();
    }

    public void setLoading(CharacterStyle characterStyle) {
        if (this.w != characterStyle) {
            qj6 qj6Var = this.b;
            qj6Var.f();
            this.w = characterStyle;
            ao6 j = qj6.j(getLayout(), characterStyle, getPaddingTop());
            if (j != null) {
                int d = d(d7c.u0(d7c.we, this.c));
                j.h(d7c.q1(0.8f, d), d7c.q1(1.3f, d), d7c.q1(1.0f, d), d7c.q1(4.0f, d));
                j.x.setStrokeWidth(cn.O(1.25f));
                qj6Var.b(j, null);
            }
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        this.x = i;
    }

    public void setOnLinkLongPressListener(sj6 sj6Var) {
        this.h = sj6Var;
    }

    public void setOnLinkPressListener(sj6 sj6Var) {
        this.f = sj6Var;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.d = co.update(a(), this, this.d, getLayout());
    }

    public tj6(Context context) {
        this(context, null);
    }

    public tj6(Context context, qj6 qj6Var, z6c z6cVar) {
        super(context);
        this.I = false;
        this.J = true;
        this.a = true;
        this.b = qj6Var;
        this.c = z6cVar;
    }

    public int d(int i) {
        return i;
    }
}
