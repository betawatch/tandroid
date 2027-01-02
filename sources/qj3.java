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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qj3 extends FrameLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public qj3(Context context) {
        super(context);
        LinearLayout j = s98.j(context, 1);
        addView(j, f2i.e(-2, -2, 17));
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        j.addView(vf0Var, f2i.r(jq7.N1, jq7.N1, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(md6.M0(2131748458, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        j.addView(textView, f2i.t(-2, -2, 1, 0, 8, 0, 0));
        e61 e61Var = new e61(null, context, true);
        this.d = e61Var;
        e61Var.i(md6.M0(2131748457, null), false, true);
        j.addView(e61Var, f2i.t((int) ((e61Var.d.e() + pm.M(24.0f)) / pm.p), 38, 1, 0, 18, 0, 0));
        e61Var.setOnClickListener(new t20((byte) 1));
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
                    paint.setStrokeWidth(pm.M(1.33f));
                    paint.setColor(((dk3) obj).getThemedColor(eve.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, pm.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(pm.M(1.33f));
                    paint2.setColor(((dl6) obj).getThemedColor(eve.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, pm.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                wz9 wz9Var = (wz9) obj;
                if (!this.c && wz9Var.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, pm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), jq7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (wz9Var.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, pm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((wp0) ((tf0) limitPreviewView.i0).b).D0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = pm.M(13.0f);
                el8 el8Var = (el8) this.d;
                Drawable drawable = el8Var.m1;
                int i = (el8Var.x1 - el8Var.u0) - M;
                if (el8Var.C0 == 1) {
                    i = (int) (el8Var.k1.getTranslationY() + i);
                }
                int M2 = pm.M(20.0f) + i;
                int M3 = pm.M(15.0f) + getMeasuredHeight();
                int i2 = el8Var.u0;
                int i3 = M3 + i2;
                if (i2 + i < a.getCurrentActionBarHeight()) {
                    float M4 = pm.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i) - el8Var.u0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i3 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i4 = pm.m;
                int i5 = M2 + i4;
                drawable.setBounds(0, i + i4, getMeasuredWidth(), i3);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    eve.q0.setColor(eve.v0(null, eve.b5, false));
                    rectF.set(el8Var.v0, el8Var.u0 + r4, getMeasuredWidth() - el8Var.v0, pm.M(24.0f) + el8Var.u0 + r4);
                    canvas.drawRoundRect(rectF, pm.M(12.0f) * f, pm.M(12.0f) * f, eve.q0);
                }
                if (f != 0.0f) {
                    int M5 = pm.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, pm.M(4.0f) + i5);
                    int v0 = eve.v0(null, eve.rj, false);
                    int alpha = Color.alpha(v0);
                    eve.q0.setColor(v0);
                    eve.q0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), eve.q0);
                }
                int v02 = eve.v0(null, eve.b5, false);
                eve.q0.setColor(Color.argb((int) (el8Var.o1.getAlpha() * 255.0f), Color.red(v02), Color.green(v02), Color.blue(v02)));
                canvas.drawRect(el8Var.v0, 0.0f, getMeasuredWidth() - el8Var.v0, pm.m, eve.q0);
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
                el8 el8Var = (el8) this.d;
                if (motionEvent.getAction() == 0 && el8Var.x1 != 0) {
                    if (motionEvent.getY() < pm.M(12.0f) + el8Var.x1 && el8Var.o1.getAlpha() == 0.0f) {
                        el8Var.dismiss();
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
                ((el8) this.d).C0();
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
                el8 el8Var = (el8) this.d;
                on onVar = el8Var.w1;
                al8 al8Var = el8Var.l1;
                xk8 xk8Var = el8Var.k1;
                if (!el8Var.Y) {
                    this.c = true;
                    int i3 = el8Var.v0;
                    setPadding(i3, pm.m, i3, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) xk8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) el8Var.n1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = pm.M(15.0f) + el8Var.u0 + pm.m;
                int R = al8Var.R();
                for (int i4 = 0; i4 < R; i4++) {
                    if (i4 == 0) {
                        onVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (el8Var.v0 << 1)), TLObject.FLAG_30), i2);
                        M = onVar.getMeasuredHeight();
                    } else {
                        M = ((al8Var.M(i4) - 1) * pm.M(50.0f)) + pm.M(32.0f);
                    }
                    M2 = M + M2;
                }
                int M3 = pm.M(8.0f) + (M2 < paddingTop ? paddingTop - M2 : paddingTop - ((paddingTop / 5) * 3));
                if (xk8Var.getPaddingTop() != M3) {
                    this.c = true;
                    xk8Var.setPinnedSectionOffsetY(-M3);
                    xk8Var.setPadding(0, M3, 0, pm.n);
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
                return !((el8) this.d).L && super.onTouchEvent(motionEvent);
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
                    ((vf0) this.b).setImageDrawable(new n39(R.raw.utyan_empty2, pm.M(130.0f), pm.M(130.0f)));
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
    public qj3(el8 el8Var, Context context) {
        super(context);
        this.d = el8Var;
        this.c = false;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj3(dl6 dl6Var, Activity activity, boolean z) {
        super(activity);
        this.d = dl6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj3(wz9 wz9Var, Context context, boolean z) {
        super(context);
        this.d = wz9Var;
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj3(dk3 dk3Var, Activity activity, boolean z) {
        super(activity);
        this.d = dk3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
