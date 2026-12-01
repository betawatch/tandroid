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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kk3 extends FrameLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public kk3(Context context) {
        super(context);
        LinearLayout i = mm9.i(context, 1);
        addView(i, uxe.e(-2, -2, 17));
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        i.addView(ne0Var, uxe.r(nr7.N1, nr7.N1, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(ve6.M0(2131748568, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        i.addView(textView, uxe.t(-2, -2, 1, 0, 8, 0, 0));
        o51 o51Var = new o51(null, context, true);
        this.d = o51Var;
        o51Var.i(ve6.M0(2131748567, null), false, true);
        i.addView(o51Var, uxe.t((int) ((o51Var.d.e() + gl.M(24.0f)) / gl.p), 38, 1, 0, 18, 0, 0));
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
                    paint.setColor(((yk3) obj).getThemedColor(ctb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, gl.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(gl.M(1.33f));
                    paint2.setColor(((mm6) obj).getThemedColor(ctb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, gl.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                y4a y4aVar = (y4a) obj;
                if (!this.c && y4aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, gl.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), nr7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (y4aVar.r * 255.0f));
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
                canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((wo0) ((ng0) limitPreviewView.f0).b).u0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                ln8 ln8Var = (ln8) this.d;
                Drawable drawable = ln8Var.j1;
                int i = (ln8Var.u1 - ln8Var.r0) - M;
                if (ln8Var.z0 == 1) {
                    i = (int) (ln8Var.h1.getTranslationY() + i);
                }
                int M2 = gl.M(20.0f) + i;
                int M3 = gl.M(15.0f) + getMeasuredHeight();
                int i2 = ln8Var.r0;
                int i3 = M3 + i2;
                if (i2 + i < a.getCurrentActionBarHeight()) {
                    float M4 = gl.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i) - ln8Var.r0) / M4);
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
                    ctb.s0.setColor(ctb.w0(null, ctb.h5, false));
                    rectF.set(ln8Var.s0, ln8Var.r0 + r4, getMeasuredWidth() - ln8Var.s0, gl.M(24.0f) + ln8Var.r0 + r4);
                    canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, ctb.s0);
                }
                if (f != 0.0f) {
                    int M5 = gl.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, gl.M(4.0f) + i5);
                    int w0 = ctb.w0(null, ctb.zj, false);
                    int alpha = Color.alpha(w0);
                    ctb.s0.setColor(w0);
                    ctb.s0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), ctb.s0);
                }
                int w02 = ctb.w0(null, ctb.h5, false);
                ctb.s0.setColor(Color.argb((int) (ln8Var.l1.getAlpha() * 255.0f), Color.red(w02), Color.green(w02), Color.blue(w02)));
                canvas.drawRect(ln8Var.s0, 0.0f, getMeasuredWidth() - ln8Var.s0, gl.m, ctb.s0);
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
                ln8 ln8Var = (ln8) this.d;
                if (motionEvent.getAction() == 0 && ln8Var.u1 != 0) {
                    if (motionEvent.getY() < gl.M(12.0f) + ln8Var.u1 && ln8Var.l1.getAlpha() == 0.0f) {
                        ln8Var.dismiss();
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
                ((ln8) this.d).B0();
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
                ln8 ln8Var = (ln8) this.d;
                fm fmVar = ln8Var.t1;
                hn8 hn8Var = ln8Var.i1;
                fn8 fn8Var = ln8Var.h1;
                if (!ln8Var.V) {
                    this.c = true;
                    int i3 = ln8Var.s0;
                    setPadding(i3, gl.m, i3, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) fn8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) ln8Var.k1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = gl.M(15.0f) + ln8Var.r0 + gl.m;
                int R = hn8Var.R();
                for (int i4 = 0; i4 < R; i4++) {
                    if (i4 == 0) {
                        fmVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (ln8Var.s0 << 1)), TLObject.FLAG_30), i2);
                        M = fmVar.getMeasuredHeight();
                    } else {
                        M = ((hn8Var.M(i4) - 1) * gl.M(50.0f)) + gl.M(32.0f);
                    }
                    M2 = M + M2;
                }
                int M3 = gl.M(8.0f) + (M2 < paddingTop ? paddingTop - M2 : paddingTop - ((paddingTop / 5) * 3));
                if (fn8Var.getPaddingTop() != M3) {
                    this.c = true;
                    fn8Var.setPinnedSectionOffsetY(-M3);
                    fn8Var.setPadding(0, M3, 0, gl.n);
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
                return !((ln8) this.d).I && super.onTouchEvent(motionEvent);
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
                    ((ne0) this.b).setImageDrawable(new r69(R.raw.utyan_empty2, gl.M(130.0f), gl.M(130.0f)));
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
    public kk3(ln8 ln8Var, Context context) {
        super(context);
        this.d = ln8Var;
        this.c = false;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(mm6 mm6Var, Activity activity, boolean z) {
        super(activity);
        this.d = mm6Var;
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
    public kk3(y4a y4aVar, Context context, boolean z) {
        super(context);
        this.d = y4aVar;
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
