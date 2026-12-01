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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class kk3 extends FrameLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public kk3(Context context) {
        super(context);
        LinearLayout i = nm9.i(context, 1);
        addView(i, vxe.e(-2, -2, 17));
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        i.addView(ne0Var, vxe.r(or7.N1, or7.N1, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(ue6.M0(2131748568, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        i.addView(textView, vxe.t(-2, -2, 1, 0, 8, 0, 0));
        o51 o51Var = new o51(null, context, true);
        this.d = o51Var;
        o51Var.i(ue6.M0(2131748567, null), false, true);
        i.addView(o51Var, vxe.t((int) ((o51Var.d.e() + gl.M(24.0f)) / gl.p), 38, 1, 0, 18, 0, 0));
        o51Var.setOnClickListener(new i10((byte) 1));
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
                    paint.setStrokeWidth(gl.M(1.33f));
                    paint.setColor(((yk3) obj).getThemedColor(etb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, gl.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(gl.M(1.33f));
                    paint2.setColor(((lm6) obj).getThemedColor(etb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, gl.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                z4a z4aVar = (z4a) obj;
                if (!this.c && z4aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, gl.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), or7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (z4aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, gl.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((wo0) ((ng0) limitPreviewView.f0).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = gl.M(13.0f);
                mn8 mn8Var = (mn8) this.d;
                Drawable drawable = mn8Var.j1;
                int i = (mn8Var.u1 - mn8Var.r0) - M;
                if (mn8Var.z0 == 1) {
                    i = (int) (mn8Var.h1.getTranslationY() + i);
                }
                int M2 = gl.M(20.0f) + i;
                int M3 = gl.M(15.0f) + getMeasuredHeight();
                int i2 = mn8Var.r0;
                int i3 = M3 + i2;
                if (i2 + i < a.getCurrentActionBarHeight()) {
                    float M4 = gl.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i) - mn8Var.r0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i3 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i4 = gl.m;
                int i5 = M2 + i4;
                drawable.setBounds(0, i + i4, getMeasuredWidth(), i3);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    etb.s0.setColor(etb.w0(null, etb.h5, false));
                    rectF.set(mn8Var.s0, mn8Var.r0 + r4, getMeasuredWidth() - mn8Var.s0, gl.M(24.0f) + mn8Var.r0 + r4);
                    canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, etb.s0);
                }
                if (f != 0.0f) {
                    int M5 = gl.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, gl.M(4.0f) + i5);
                    int w0 = etb.w0(null, etb.zj, false);
                    int alpha = Color.alpha(w0);
                    etb.s0.setColor(w0);
                    etb.s0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), etb.s0);
                }
                int w02 = etb.w0(null, etb.h5, false);
                etb.s0.setColor(Color.argb((int) (mn8Var.l1.getAlpha() * 255.0f), Color.red(w02), Color.green(w02), Color.blue(w02)));
                canvas.drawRect(mn8Var.s0, 0.0f, getMeasuredWidth() - mn8Var.s0, gl.m, etb.s0);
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
                mn8 mn8Var = (mn8) this.d;
                if (motionEvent.getAction() == 0 && mn8Var.u1 != 0) {
                    if (motionEvent.getY() < gl.M(12.0f) + mn8Var.u1 && mn8Var.l1.getAlpha() == 0.0f) {
                        mn8Var.dismiss();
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
                ((mn8) this.d).B0();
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
                mn8 mn8Var = (mn8) this.d;
                fm fmVar = mn8Var.t1;
                in8 in8Var = mn8Var.i1;
                gn8 gn8Var = mn8Var.h1;
                if (!mn8Var.V) {
                    this.c = true;
                    int i3 = mn8Var.s0;
                    setPadding(i3, gl.m, i3, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) gn8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) mn8Var.k1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = gl.M(15.0f) + mn8Var.r0 + gl.m;
                int R = in8Var.R();
                for (int i4 = 0; i4 < R; i4++) {
                    if (i4 == 0) {
                        fmVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (mn8Var.s0 << 1)), TLObject.FLAG_30), i2);
                        M = fmVar.getMeasuredHeight();
                    } else {
                        M = ((in8Var.M(i4) - 1) * gl.M(50.0f)) + gl.M(32.0f);
                    }
                    M2 = M + M2;
                }
                int M3 = gl.M(8.0f) + (M2 < paddingTop ? paddingTop - M2 : paddingTop - ((paddingTop / 5) * 3));
                if (gn8Var.getPaddingTop() != M3) {
                    this.c = true;
                    gn8Var.setPinnedSectionOffsetY(-M3);
                    gn8Var.setPadding(0, M3, 0, gl.n);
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
                return !((mn8) this.d).I && super.onTouchEvent(motionEvent);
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
                    ((ne0) this.b).setImageDrawable(new t69(R.raw.utyan_empty2, gl.M(130.0f), gl.M(130.0f)));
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
    public kk3(mn8 mn8Var, Context context) {
        super(context);
        this.d = mn8Var;
        this.c = false;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(lm6 lm6Var, Activity activity, boolean z) {
        super(activity);
        this.d = lm6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(z4a z4aVar, Context context, boolean z) {
        super(context);
        this.d = z4aVar;
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(yk3 yk3Var, Activity activity, boolean z) {
        super(activity);
        this.d = yk3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
