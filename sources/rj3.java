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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rj3 extends FrameLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public rj3(Context context) {
        super(context);
        LinearLayout i = jl9.i(context, 1);
        addView(i, rwe.e(-2, -2, 17));
        de0 de0Var = new de0(context);
        this.b = de0Var;
        i.addView(de0Var, rwe.r(lq7.N1, lq7.N1, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(xd6.M0(2131748568, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        i.addView(textView, rwe.t(-2, -2, 1, 0, 8, 0, 0));
        d51 d51Var = new d51(null, context, true);
        this.d = d51Var;
        d51Var.i(xd6.M0(2131748567, null), false, true);
        i.addView(d51Var, rwe.t((int) ((d51Var.d.e() + hl.M(24.0f)) / hl.p), 38, 1, 0, 18, 0, 0));
        d51Var.setOnClickListener(new x00((byte) 1));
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
                    paint.setStrokeWidth(hl.M(1.33f));
                    paint.setColor(((gk3) obj).getThemedColor(xrb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, hl.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(hl.M(1.33f));
                    paint2.setColor(((ol6) obj).getThemedColor(xrb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, hl.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                w3a w3aVar = (w3a) obj;
                if (!this.c && w3aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, hl.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), lq7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (w3aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, hl.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((lo0) ((tg0) limitPreviewView.f0).b).u0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = hl.M(13.0f);
                gm8 gm8Var = (gm8) this.d;
                Drawable drawable = gm8Var.n1;
                int i = (gm8Var.y1 - gm8Var.t0) - M;
                if (gm8Var.B0 == 1) {
                    i = (int) (gm8Var.l1.getTranslationY() + i);
                }
                int M2 = hl.M(20.0f) + i;
                int M3 = hl.M(15.0f) + getMeasuredHeight();
                int i2 = gm8Var.t0;
                int i3 = M3 + i2;
                if (i2 + i < a.getCurrentActionBarHeight()) {
                    float M4 = hl.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i) - gm8Var.t0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i3 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i4 = hl.m;
                int i5 = M2 + i4;
                drawable.setBounds(0, i + i4, getMeasuredWidth(), i3);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    xrb.s0.setColor(xrb.w0(null, xrb.h5, false));
                    rectF.set(gm8Var.u0, gm8Var.t0 + r4, getMeasuredWidth() - gm8Var.u0, hl.M(24.0f) + gm8Var.t0 + r4);
                    canvas.drawRoundRect(rectF, hl.M(12.0f) * f, hl.M(12.0f) * f, xrb.s0);
                }
                if (f != 0.0f) {
                    int M5 = hl.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, hl.M(4.0f) + i5);
                    int w0 = xrb.w0(null, xrb.zj, false);
                    int alpha = Color.alpha(w0);
                    xrb.s0.setColor(w0);
                    xrb.s0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), xrb.s0);
                }
                int w02 = xrb.w0(null, xrb.h5, false);
                xrb.s0.setColor(Color.argb((int) (gm8Var.p1.getAlpha() * 255.0f), Color.red(w02), Color.green(w02), Color.blue(w02)));
                canvas.drawRect(gm8Var.u0, 0.0f, getMeasuredWidth() - gm8Var.u0, hl.m, xrb.s0);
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
                gm8 gm8Var = (gm8) this.d;
                if (motionEvent.getAction() == 0 && gm8Var.y1 != 0) {
                    if (motionEvent.getY() < hl.M(12.0f) + gm8Var.y1 && gm8Var.p1.getAlpha() == 0.0f) {
                        gm8Var.dismiss();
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
                ((gm8) this.d).H0();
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
                gm8 gm8Var = (gm8) this.d;
                gm gmVar = gm8Var.x1;
                cm8 cm8Var = gm8Var.m1;
                am8 am8Var = gm8Var.l1;
                if (!gm8Var.W) {
                    this.c = true;
                    int i3 = gm8Var.u0;
                    setPadding(i3, hl.m, i3, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) am8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) gm8Var.o1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = hl.M(15.0f) + gm8Var.t0 + hl.m;
                int R = cm8Var.R();
                for (int i4 = 0; i4 < R; i4++) {
                    if (i4 == 0) {
                        gmVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (gm8Var.u0 << 1)), TLObject.FLAG_30), i2);
                        M = gmVar.getMeasuredHeight();
                    } else {
                        M = ((cm8Var.M(i4) - 1) * hl.M(50.0f)) + hl.M(32.0f);
                    }
                    M2 = M + M2;
                }
                int M3 = hl.M(8.0f) + (M2 < paddingTop ? paddingTop - M2 : paddingTop - ((paddingTop / 5) * 3));
                if (am8Var.getPaddingTop() != M3) {
                    this.c = true;
                    am8Var.setPinnedSectionOffsetY(-M3);
                    am8Var.setPadding(0, M3, 0, hl.n);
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
                return !((gm8) this.d).J && super.onTouchEvent(motionEvent);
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
                    ((de0) this.b).setImageDrawable(new p59(R.raw.utyan_empty2, hl.M(130.0f), hl.M(130.0f)));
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
    public rj3(gm8 gm8Var, Context context) {
        super(context);
        this.d = gm8Var;
        this.c = false;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj3(ol6 ol6Var, Activity activity, boolean z) {
        super(activity);
        this.d = ol6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj3(w3a w3aVar, Context context, boolean z) {
        super(context);
        this.d = w3aVar;
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj3(gk3 gk3Var, Activity activity, boolean z) {
        super(activity);
        this.d = gk3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
