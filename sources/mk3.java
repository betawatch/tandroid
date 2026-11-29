// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mk3 extends FrameLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public mk3(Context context) {
        super(context);
        LinearLayout j = mk9.j(context, 1);
        addView(j, dve.e(-2, -2, 17));
        df0 df0Var = new df0(context);
        this.b = df0Var;
        j.addView(df0Var, dve.r(op7.N1, op7.N1, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(nd6.M0(2131748544, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        j.addView(textView, dve.t(-2, -2, 1, 0, 8, 0, 0));
        c61 c61Var = new c61(null, context, true);
        this.d = c61Var;
        c61Var.i(nd6.M0(2131748543, null), false, true);
        j.addView(c61Var, dve.t((int) ((c61Var.d.e() + hm.L(24.0f)) / hm.p), 38, 1, 0, 18, 0, 0));
        c61Var.setOnClickListener(new x10((byte) 1));
        setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-16777216, -11184811}));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                Paint paint = (Paint) this.b;
                if (this.c) {
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(hm.L(1.33f));
                    paint.setColor(((bl3) obj).getThemedColor(brb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, hm.L(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(hm.L(1.33f));
                    paint2.setColor(((fl6) obj).getThemedColor(brb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, hm.L(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                x2a x2aVar = (x2a) obj;
                if (!this.c && x2aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, hm.L(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), op7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (x2aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, hm.L(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    break;
                } else {
                    super.dispatchDraw(canvas);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 1:
                boolean z = this.c;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.d;
                if (!(view instanceof TextView)) {
                    return super.drawChild(canvas, view, j);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                float f = limitPreviewView.a;
                boolean z2 = false;
                boolean z3 = f != 0.0f && f <= 1.0f && z;
                if (f == 1.0f && !z) {
                    z2 = true;
                }
                if ((!z3 && !z2) || !limitPreviewView.e()) {
                    return drawChild;
                }
                canvas.saveLayer(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (Paint) this.b, 31);
                canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((lp0) ((zg0) limitPreviewView.f0).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                canvas.restore();
                invalidate();
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        switch (this.a) {
            case 4:
                RectF rectF = (RectF) this.b;
                int L = hm.L(13.0f);
                gl8 gl8Var = (gl8) this.d;
                Drawable drawable = gl8Var.n1;
                int i = (gl8Var.y1 - gl8Var.t0) - L;
                if (gl8Var.B0 == 1) {
                    i = (int) (gl8Var.l1.getTranslationY() + i);
                }
                int L2 = hm.L(20.0f) + i;
                int L3 = hm.L(15.0f) + getMeasuredHeight();
                int i2 = gl8Var.t0;
                int i3 = L3 + i2;
                if (i2 + i < a.getCurrentActionBarHeight()) {
                    float L4 = hm.L(4.0f) + L;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i) - gl8Var.t0) / L4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - L4) * min);
                    i -= currentActionBarHeight;
                    L2 -= currentActionBarHeight;
                    i3 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i4 = hm.m;
                int i5 = L2 + i4;
                drawable.setBounds(0, i + i4, getMeasuredWidth(), i3);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    brb.s0.setColor(brb.w0(null, brb.h5, false));
                    rectF.set(gl8Var.u0, gl8Var.t0 + r4, getMeasuredWidth() - gl8Var.u0, hm.L(24.0f) + gl8Var.t0 + r4);
                    canvas.drawRoundRect(rectF, hm.L(12.0f) * f, hm.L(12.0f) * f, brb.s0);
                }
                if (f != 0.0f) {
                    int L5 = hm.L(36.0f);
                    rectF.set((getMeasuredWidth() - L5) / 2, i5, (getMeasuredWidth() + L5) / 2, hm.L(4.0f) + i5);
                    int w0 = brb.w0(null, brb.zj, false);
                    int alpha = Color.alpha(w0);
                    brb.s0.setColor(w0);
                    brb.s0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
                }
                int w02 = brb.w0(null, brb.h5, false);
                brb.s0.setColor(Color.argb((int) (gl8Var.p1.getAlpha() * 255.0f), Color.red(w02), Color.green(w02), Color.blue(w02)));
                canvas.drawRect(gl8Var.u0, 0.0f, getMeasuredWidth() - gl8Var.u0, hm.m, brb.s0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 4:
                gl8 gl8Var = (gl8) this.d;
                if (motionEvent.getAction() == 0 && gl8Var.y1 != 0) {
                    if (motionEvent.getY() < hm.L(12.0f) + gl8Var.y1 && gl8Var.p1.getAlpha() == 0.0f) {
                        gl8Var.dismiss();
                        return true;
                    }
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((gl8) this.d).H0();
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        switch (this.a) {
            case 4:
                int size = View.MeasureSpec.getSize(i2);
                gl8 gl8Var = (gl8) this.d;
                gn gnVar = gl8Var.x1;
                cl8 cl8Var = gl8Var.m1;
                al8 al8Var = gl8Var.l1;
                if (!gl8Var.W) {
                    this.c = true;
                    int i3 = gl8Var.u0;
                    setPadding(i3, hm.m, i3, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) al8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) gl8Var.o1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int L = hm.L(15.0f) + gl8Var.t0 + hm.m;
                int R = cl8Var.R();
                for (int i4 = 0; i4 < R; i4++) {
                    if (i4 == 0) {
                        gnVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (gl8Var.u0 << 1)), TLObject.FLAG_30), i2);
                        M = gnVar.getMeasuredHeight();
                    } else {
                        M = ((cl8Var.M(i4) - 1) * hm.L(50.0f)) + hm.L(32.0f);
                    }
                    L = M + L;
                }
                int L2 = hm.L(8.0f) + (L < paddingTop ? paddingTop - L : paddingTop - ((paddingTop / 5) * 3));
                if (al8Var.getPaddingTop() != L2) {
                    this.c = true;
                    al8Var.setPinnedSectionOffsetY(-L2);
                    al8Var.setPadding(0, L2, 0, hm.n);
                    this.c = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 4:
                return !((gl8) this.d).J && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 4:
                if (!this.c) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 2:
                super.setVisibility(i);
                if (i == 0 && !this.c) {
                    ((df0) this.b).setImageDrawable(new q49(R.raw.utyan_empty2, hm.L(130.0f), hm.L(130.0f)));
                    this.c = true;
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk3(gl8 gl8Var, Context context) {
        super(context);
        this.d = gl8Var;
        this.c = false;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk3(fl6 fl6Var, Activity activity, boolean z) {
        super(activity);
        this.d = fl6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk3(x2a x2aVar, Context context, boolean z) {
        super(context);
        this.d = x2aVar;
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk3(bl3 bl3Var, Activity activity, boolean z) {
        super(activity);
        this.d = bl3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
