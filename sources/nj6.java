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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class nj6 extends TextView {
    public static Field M;
    public static Class N;
    public static Method O;
    public Object H;
    public boolean I;
    public boolean J;
    public PorterDuffColorFilter K;
    public int L;
    public final boolean a;
    public final kj6 b;
    public final bqd c;
    public wn d;
    public oj6 e;
    public mj6 f;
    public mj6 h;
    public boolean n;
    public boolean r;
    public boolean s;
    public CharacterStyle w;
    public int x;
    public boolean y;

    public nj6(Context context, bqd bqdVar) {
        super(context);
        this.I = false;
        this.J = true;
        this.a = false;
        this.b = new kj6(this);
        this.c = bqdVar;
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
            if (clickableSpanArr.length != 0 && !an.E1()) {
                return clickableSpanArr[0];
            }
        }
        return null;
    }

    public int c() {
        return fqd.u0(fqd.we, this.c);
    }

    public final void e() {
        this.J = false;
        this.K = null;
        invalidate();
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
                lk4.g(th, true);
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
        this.d = ao.update(a(), this, this.d, getLayout());
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ao.release(this, this.d);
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
            kj6 kj6Var = this.b;
            if (kj6Var != null && kj6Var.g(canvas)) {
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
                        lk4.g(e, true);
                    }
                    this.I = true;
                    z = z2;
                    if (z) {
                    }
                }
            }
            try {
                this.d = ao.update(a(), this, this.d, getLayout());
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
            ao.drawAnimatedEmojis(canvas2, layout, this.d, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, this.K);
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
        this.d = ao.update(a(), this, this.d, getLayout());
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        CharacterStyle characterStyle;
        kj6 kj6Var = this.b;
        if (kj6Var != null) {
            Layout layout = getLayout();
            ClickableSpan b = b((int) motionEvent.getX(), (int) motionEvent.getY());
            if (b != null && motionEvent.getAction() == 0) {
                oj6 oj6Var = new oj6(b, this.c, motionEvent.getX(), motionEvent.getY(), 0);
                oj6Var.d(c());
                this.e = oj6Var;
                kj6Var.a(oj6Var, null);
                SpannableString spannableString = new SpannableString(layout.getText());
                int spanStart = spannableString.getSpanStart(this.e.i);
                int spanEnd = spannableString.getSpanEnd(this.e.i);
                dj6 b2 = this.e.b();
                b2.d(layout, spanStart, getPaddingTop());
                layout.getSelectionPath(spanStart, spanEnd, b2);
                an.i3(new a56((Object) this, (Object) oj6Var, (Object) b, (byte) 18), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                kj6Var.e(true);
                oj6 oj6Var2 = this.e;
                if (oj6Var2 != null && (characterStyle = oj6Var2.i) == b) {
                    mj6 mj6Var = this.f;
                    if (mj6Var != null) {
                        mj6Var.a((ClickableSpan) characterStyle);
                    } else if (characterStyle != null) {
                        ((ClickableSpan) characterStyle).onClick(this);
                    }
                    this.e = null;
                    return true;
                }
                this.e = null;
            }
            if (motionEvent.getAction() == 3) {
                kj6Var.e(true);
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
            kj6 kj6Var = this.b;
            kj6Var.f();
            this.w = characterStyle;
            un6 j = kj6.j(getLayout(), characterStyle, getPaddingTop());
            if (j != null) {
                int d = d(fqd.u0(fqd.we, this.c));
                j.h(fqd.q1(0.8f, d), fqd.q1(1.3f, d), fqd.q1(1.0f, d), fqd.q1(4.0f, d));
                j.x.setStrokeWidth(an.O(1.25f));
                kj6Var.b(j, null);
            }
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        this.x = i;
    }

    public void setOnLinkLongPressListener(mj6 mj6Var) {
        this.h = mj6Var;
    }

    public void setOnLinkPressListener(mj6 mj6Var) {
        this.f = mj6Var;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.d = ao.update(a(), this, this.d, getLayout());
    }

    public nj6(Context context) {
        this(context, null);
    }

    public nj6(Context context, kj6 kj6Var, bqd bqdVar) {
        super(context);
        this.I = false;
        this.J = true;
        this.a = true;
        this.b = kj6Var;
        this.c = bqdVar;
    }

    public int d(int i) {
        return i;
    }
}
