// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class a4c extends FrameLayout {
    public static final ro N = new ro("animationProgress", 17);
    public boolean H;
    public int I;
    public final z6c J;
    public yi9 K;
    public boolean L;
    public boolean M;
    public boolean a;
    public int b;
    public final TextView c;
    public final TextView d;
    public final Switch e;
    public boolean f;
    public boolean h;
    public int n;
    public int r;
    public float s;
    public Paint w;
    public float x;
    public ObjectAnimator y;

    public a4c(int i, z6c z6cVar, Context context, boolean z) {
        super(context);
        this.n = 50;
        this.J = z6cVar;
        this.I = i;
        TextView textView = new TextView(context);
        this.c = textView;
        f8c.X(textView, z ? d7c.d5 : d7c.A6, z6cVar);
        k09.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((uo6.a0 ? 5 : 3) | 16);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        boolean z2 = uo6.a0;
        addView(textView, eff.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 70.0f : i, 0.0f, z2 ? i : 70.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        f8c.X(textView2, z ? d7c.D5 : d7c.t6, z6cVar);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(uo6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        textView2.setEllipsize(truncateAt);
        boolean z3 = uo6.a0;
        addView(textView2, eff.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 70.0f : i, 35.0f, z3 ? i : 70.0f, 0.0f));
        Switch r1 = new Switch(context, z6cVar);
        this.e = r1;
        int i2 = d7c.G6;
        int i3 = d7c.H6;
        int i4 = d7c.X5;
        r1.d(i2, i3, i4, i4);
        addView(r1, eff.d(37, 20.0f, (uo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        setClipChildren(false);
        this.L = uo6.a0;
    }

    private float getLastTouchX() {
        if (this.a) {
            return uo6.a0 ? cn.M(22.0f) : getMeasuredWidth() - cn.M(42.0f);
        }
        return this.x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAnimationProgress(float f) {
        this.s = f;
        float lastTouchX = getLastTouchX();
        float max = Math.max(lastTouchX, getMeasuredWidth() - lastTouchX) + cn.M(40.0f);
        int measuredHeight = getMeasuredHeight() / 2;
        float f2 = max * this.s;
        Switch r3 = this.e;
        r3.U = lastTouchX;
        r3.V = measuredHeight;
        r3.W = f2;
        r3.invalidate();
    }

    public final void b(int i, boolean z) {
        ObjectAnimator objectAnimator = this.y;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.y = null;
        }
        int i2 = this.r;
        if (i2 != 0) {
            setBackgroundColor(i2);
        }
        if (this.w == null) {
            this.w = new Paint(1);
        }
        this.e.setOverrideColor(z ? 1 : 2);
        this.r = i;
        this.w.setColor(i);
        this.s = 0.0f;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, N, 0.0f, 1.0f);
        this.y = ofFloat;
        ofFloat.addListener(new y3c(this, i, (byte) 0));
        this.y.setInterpolator(k93.g);
        this.y.setDuration(240L).start();
    }

    public final void c(int i, int i2) {
        if (this.K == null) {
            yi9 yi9Var = new yi9(getContext());
            this.K = yi9Var;
            yi9Var.setScaleType(ImageView.ScaleType.CENTER);
            addView(this.K, eff.d(29, 29.0f, (uo6.a0 ? 5 : 3) | 16, 19.0f, 0.0f, 19.0f, 0.0f));
            this.I = cn.M(65.0f);
            TextView textView = this.c;
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = uo6.a0 ? 70 : this.I;
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = uo6.a0 ? this.I : 70;
        }
        this.K.setVisibility(0);
        this.K.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        this.K.setImageResource(i2);
        this.K.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.K.setBackground(d7c.Z(cn.M(9.0f), i));
    }

    public final void d(int i, int i2, int i3, int i4, int i5) {
        z6c z6cVar = this.J;
        TextView textView = this.c;
        f8c.X(textView, i, z6cVar);
        this.e.d(i2, i3, i4, i5);
        textView.setTag(Integer.valueOf(i));
    }

    public final void e(ArrayList arrayList, boolean z) {
        super.setEnabled(z);
        Switch r0 = this.e;
        TextView textView = this.d;
        TextView textView2 = this.c;
        if (arrayList == null) {
            textView2.setAlpha(z ? 1.0f : 0.5f);
            r0.setAlpha(z ? 1.0f : 0.5f);
            if (textView.getVisibility() == 0) {
                textView.setAlpha(z ? 1.0f : 0.5f);
                return;
            }
            return;
        }
        float[] fArr = {z ? 1.0f : 0.5f};
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, fArr));
        arrayList.add(ObjectAnimator.ofFloat(r0, (Property<Switch, Float>) property, z ? 1.0f : 0.5f));
        if (textView.getVisibility() == 0) {
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, z ? 1.0f : 0.5f));
        }
    }

    public final void f(CharSequence charSequence, boolean z, boolean z2) {
        af0.a(charSequence, this);
        TextView textView = this.c;
        textView.setText(charSequence);
        this.h = false;
        Switch r1 = this.e;
        r1.setVisibility(0);
        r1.c(z, this.M);
        this.f = z2;
        this.d.setVisibility(8);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.topMargin = 0;
        textView.setLayoutParams(layoutParams);
        setWillNotDraw(!z2);
    }

    public final void g(String str, String str2, boolean z, boolean z2, boolean z3) {
        af0.a(str, this);
        TextView textView = this.c;
        textView.setText(str);
        TextView textView2 = this.d;
        textView2.setText(str2);
        Switch r4 = this.e;
        r4.setVisibility(0);
        r4.c(z, false);
        this.f = z3;
        textView2.setVisibility(0);
        this.h = z2;
        if (z2) {
            textView2.setLines(0);
            textView2.setMaxLines(0);
            textView2.setSingleLine(false);
            textView2.setEllipsize(null);
            textView2.setPadding(0, 0, 0, cn.M(11.0f));
        } else {
            textView2.setLines(1);
            textView2.setMaxLines(1);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setPadding(0, 0, 0, 0);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.topMargin = cn.M(10.0f);
        textView.setLayoutParams(layoutParams);
        setWillNotDraw(!z3);
    }

    public Switch getCheckBox() {
        return this.e;
    }

    public TextView getValueTextView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.M = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r != 0) {
            float lastTouchX = getLastTouchX();
            canvas.drawCircle(lastTouchX, getMeasuredHeight() / 2, (Math.max(lastTouchX, getMeasuredWidth() - lastTouchX) + cn.M(40.0f)) * this.s, this.w);
        }
        if (this.f) {
            z6c z6cVar = this.J;
            Paint c = z6cVar != null ? z6cVar.c("paintDivider") : d7c.h0;
            if (c != null) {
                yi9 yi9Var = this.K;
                boolean z = uo6.a0;
                if (yi9Var != null) {
                    canvas.drawLine(z ? 0.0f : this.I, getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? this.I : 0), getMeasuredHeight() - 1, c);
                } else {
                    canvas.drawLine(z ? 0.0f : cn.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(20.0f) : 0), getMeasuredHeight() - 1, c);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.e.h);
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.getText());
        TextView textView = this.d;
        if (!TextUtils.isEmpty(textView.getText())) {
            sb.append('\n');
            sb.append(textView.getText());
        }
        accessibilityNodeInfo.setContentDescription(sb);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.h) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(this.d.getVisibility() == 0 ? 64.0f : this.n) + (this.f ? 1 : 0), TLObject.FLAG_30));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.x = motionEvent.getX();
        return super.onTouchEvent(motionEvent);
    }

    public void setAnimatingToThumbInsteadOfTouch(boolean z) {
        this.a = z;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (this.r != i) {
            clearAnimation();
            this.r = 0;
            super.setBackgroundColor(i);
        }
    }

    public void setBackgroundColorAnimatedReverse(int i) {
        ObjectAnimator objectAnimator = this.y;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.y = null;
        }
        int i2 = this.r;
        if (i2 == 0) {
            i2 = getBackground() instanceof ColorDrawable ? ((ColorDrawable) getBackground()).getColor() : 0;
        }
        Paint paint = this.w;
        if (paint == null) {
            paint = new Paint(1);
            this.w = paint;
        }
        paint.setColor(i2);
        setBackgroundColor(i);
        this.e.setOverrideColor(1);
        this.r = i;
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, N, 1.0f, 0.0f).setDuration(240L);
        this.y = duration;
        duration.addListener(new y3c(this, i, (byte) 1));
        this.y.setInterpolator(k93.g);
        this.y.start();
    }

    public void setCheckBoxIcon(int i) {
        this.e.setIcon(i);
    }

    public void setChecked(boolean z) {
        this.e.c(z, true);
    }

    public void setDivider(boolean z) {
        this.f = z;
        setWillNotDraw(!z);
    }

    public void setDrawCheckRipple(boolean z) {
        this.H = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.e.setEnabled(z);
    }

    public void setHeight(int i) {
        this.n = i;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.H) {
            this.e.setDrawRipple(z);
        }
        super.setPressed(z);
    }

    public void setTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    public a4c(Context context, int i) {
        this(i, null, context, false);
    }

    public a4c(Context context, z6c z6cVar) {
        this(21, z6cVar, context, false);
    }

    public a4c(Context context) {
        this(context, 21);
    }
}
