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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dl3 extends FrameLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public dl3(Context context) {
        super(context);
        LinearLayout j = cn9.j(context, 1);
        addView(j, sye.e(-2, -2, 17));
        af0 af0Var = new af0(context);
        this.b = af0Var;
        j.addView(af0Var, sye.r(ds7.N1, ds7.N1, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(of6.M0(2131748565, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        j.addView(textView, sye.t(-2, -2, 1, 0, 8, 0, 0));
        a61 a61Var = new a61(null, context, true);
        this.d = a61Var;
        a61Var.i(of6.M0(2131748564, null), false, true);
        j.addView(a61Var, sye.t((int) ((a61Var.d.e() + ol.M(24.0f)) / ol.p), 38, 1, 0, 18, 0, 0));
        a61Var.setOnClickListener(new v10((byte) 1));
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
                    paint.setStrokeWidth(ol.M(1.33f));
                    paint.setColor(((rl3) obj).getThemedColor(wtb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ol.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(ol.M(1.33f));
                    paint2.setColor(((en6) obj).getThemedColor(wtb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ol.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                o5a o5aVar = (o5a) obj;
                if (!this.c && o5aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, ol.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ds7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (o5aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, ol.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((ip0) ((ah0) limitPreviewView.f0).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = ol.M(13.0f);
                ao8 ao8Var = (ao8) this.d;
                Drawable drawable = ao8Var.j1;
                int i = (ao8Var.u1 - ao8Var.r0) - M;
                if (ao8Var.z0 == 1) {
                    i = (int) (ao8Var.h1.getTranslationY() + i);
                }
                int M2 = ol.M(20.0f) + i;
                int M3 = ol.M(15.0f) + getMeasuredHeight();
                int i2 = ao8Var.r0;
                int i3 = M3 + i2;
                if (i2 + i < a.getCurrentActionBarHeight()) {
                    float M4 = ol.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i) - ao8Var.r0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i3 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i4 = ol.m;
                int i5 = M2 + i4;
                drawable.setBounds(0, i + i4, getMeasuredWidth(), i3);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    wtb.s0.setColor(wtb.w0(null, wtb.h5, false));
                    rectF.set(ao8Var.s0, ao8Var.r0 + r4, getMeasuredWidth() - ao8Var.s0, ol.M(24.0f) + ao8Var.r0 + r4);
                    canvas.drawRoundRect(rectF, ol.M(12.0f) * f, ol.M(12.0f) * f, wtb.s0);
                }
                if (f != 0.0f) {
                    int M5 = ol.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, ol.M(4.0f) + i5);
                    int w0 = wtb.w0(null, wtb.zj, false);
                    int alpha = Color.alpha(w0);
                    wtb.s0.setColor(w0);
                    wtb.s0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), wtb.s0);
                }
                int w02 = wtb.w0(null, wtb.h5, false);
                wtb.s0.setColor(Color.argb((int) (ao8Var.l1.getAlpha() * 255.0f), Color.red(w02), Color.green(w02), Color.blue(w02)));
                canvas.drawRect(ao8Var.s0, 0.0f, getMeasuredWidth() - ao8Var.s0, ol.m, wtb.s0);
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
                ao8 ao8Var = (ao8) this.d;
                if (motionEvent.getAction() == 0 && ao8Var.u1 != 0) {
                    if (motionEvent.getY() < ol.M(12.0f) + ao8Var.u1 && ao8Var.l1.getAlpha() == 0.0f) {
                        ao8Var.dismiss();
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
                ((ao8) this.d).B0();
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
                ao8 ao8Var = (ao8) this.d;
                nm nmVar = ao8Var.t1;
                wn8 wn8Var = ao8Var.i1;
                un8 un8Var = ao8Var.h1;
                if (!ao8Var.V) {
                    this.c = true;
                    int i3 = ao8Var.s0;
                    setPadding(i3, ol.m, i3, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) un8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) ao8Var.k1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = ol.M(15.0f) + ao8Var.r0 + ol.m;
                int R = wn8Var.R();
                for (int i4 = 0; i4 < R; i4++) {
                    if (i4 == 0) {
                        nmVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (ao8Var.s0 << 1)), TLObject.FLAG_30), i2);
                        M = nmVar.getMeasuredHeight();
                    } else {
                        M = ((wn8Var.M(i4) - 1) * ol.M(50.0f)) + ol.M(32.0f);
                    }
                    M2 = M + M2;
                }
                int M3 = ol.M(8.0f) + (M2 < paddingTop ? paddingTop - M2 : paddingTop - ((paddingTop / 5) * 3));
                if (un8Var.getPaddingTop() != M3) {
                    this.c = true;
                    un8Var.setPinnedSectionOffsetY(-M3);
                    un8Var.setPadding(0, M3, 0, ol.n);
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
                return !((ao8) this.d).I && super.onTouchEvent(motionEvent);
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
                    ((af0) this.b).setImageDrawable(new k79(R.raw.utyan_empty2, ol.M(130.0f), ol.M(130.0f)));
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
    public dl3(ao8 ao8Var, Context context) {
        super(context);
        this.d = ao8Var;
        this.c = false;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl3(en6 en6Var, Activity activity, boolean z) {
        super(activity);
        this.d = en6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl3(o5a o5aVar, Context context, boolean z) {
        super(context);
        this.d = o5aVar;
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl3(rl3 rl3Var, Activity activity, boolean z) {
        super(activity);
        this.d = rl3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
