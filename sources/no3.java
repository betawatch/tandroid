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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class no3 extends FrameLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public no3(Context context) {
        super(context);
        LinearLayout k = le9.k(context, 1);
        addView(k, zdf.e(-2, -2, 17));
        xf0 xf0Var = new xf0(context);
        this.b = xf0Var;
        k.addView(xf0Var, zdf.r(v18.N1, v18.N1, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(on6.M0(2131748504, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        k.addView(textView, zdf.t(-2, -2, 1, 0, 8, 0, 0));
        f71 f71Var = new f71(null, context, true);
        this.d = f71Var;
        f71Var.i(on6.M0(2131748503, null), false, true);
        k.addView(f71Var, zdf.t((int) ((f71Var.d.e() + cm.M(24.0f)) / cm.p), 38, 1, 0, 18, 0, 0));
        f71Var.setOnClickListener(new p20((byte) 1));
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
                    paint.setStrokeWidth(cm.M(1.33f));
                    paint.setColor(((bp3) obj).getThemedColor(j6c.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, cm.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(cm.M(1.33f));
                    paint2.setColor(((iv6) obj).getThemedColor(j6c.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, cm.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                zga zgaVar = (zga) obj;
                if (!this.c && zgaVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, cm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), v18.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (zgaVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, cm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((kq0) ((xh0) limitPreviewView.i0).b).D0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = cm.M(13.0f);
                jy8 jy8Var = (jy8) this.d;
                Drawable drawable = jy8Var.m1;
                int i = (jy8Var.x1 - jy8Var.u0) - M;
                if (jy8Var.C0 == 1) {
                    i = (int) (jy8Var.k1.getTranslationY() + i);
                }
                int M2 = cm.M(20.0f) + i;
                int M3 = cm.M(15.0f) + getMeasuredHeight();
                int i2 = jy8Var.u0;
                int i3 = M3 + i2;
                if (i2 + i < a.getCurrentActionBarHeight()) {
                    float M4 = cm.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i) - jy8Var.u0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i3 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i4 = cm.m;
                int i5 = M2 + i4;
                drawable.setBounds(0, i + i4, getMeasuredWidth(), i3);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    j6c.q0.setColor(j6c.v0(null, j6c.b5, false));
                    rectF.set(jy8Var.v0, jy8Var.u0 + r4, getMeasuredWidth() - jy8Var.v0, cm.M(24.0f) + jy8Var.u0 + r4);
                    canvas.drawRoundRect(rectF, cm.M(12.0f) * f, cm.M(12.0f) * f, j6c.q0);
                }
                if (f != 0.0f) {
                    int M5 = cm.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, cm.M(4.0f) + i5);
                    int v0 = j6c.v0(null, j6c.rj, false);
                    int alpha = Color.alpha(v0);
                    j6c.q0.setColor(v0);
                    j6c.q0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), j6c.q0);
                }
                int v02 = j6c.v0(null, j6c.b5, false);
                j6c.q0.setColor(Color.argb((int) (jy8Var.o1.getAlpha() * 255.0f), Color.red(v02), Color.green(v02), Color.blue(v02)));
                canvas.drawRect(jy8Var.v0, 0.0f, getMeasuredWidth() - jy8Var.v0, cm.m, j6c.q0);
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
                jy8 jy8Var = (jy8) this.d;
                if (motionEvent.getAction() == 0 && jy8Var.x1 != 0) {
                    if (motionEvent.getY() < cm.M(12.0f) + jy8Var.x1 && jy8Var.o1.getAlpha() == 0.0f) {
                        jy8Var.dismiss();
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
                ((jy8) this.d).B0();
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
                jy8 jy8Var = (jy8) this.d;
                bn bnVar = jy8Var.w1;
                fy8 fy8Var = jy8Var.l1;
                dy8 dy8Var = jy8Var.k1;
                if (!jy8Var.Y) {
                    this.c = true;
                    int i3 = jy8Var.v0;
                    setPadding(i3, cm.m, i3, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) dy8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) jy8Var.n1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = cm.M(15.0f) + jy8Var.u0 + cm.m;
                int R = fy8Var.R();
                for (int i4 = 0; i4 < R; i4++) {
                    if (i4 == 0) {
                        bnVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (jy8Var.v0 << 1)), TLObject.FLAG_30), i2);
                        M = bnVar.getMeasuredHeight();
                    } else {
                        M = ((fy8Var.M(i4) - 1) * cm.M(50.0f)) + cm.M(32.0f);
                    }
                    M2 = M + M2;
                }
                int M3 = cm.M(8.0f) + (M2 < paddingTop ? paddingTop - M2 : paddingTop - ((paddingTop / 5) * 3));
                if (dy8Var.getPaddingTop() != M3) {
                    this.c = true;
                    dy8Var.setPinnedSectionOffsetY(-M3);
                    dy8Var.setPadding(0, M3, 0, cm.n);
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
                return !((jy8) this.d).L && super.onTouchEvent(motionEvent);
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
                    ((xf0) this.b).setImageDrawable(new bi9(R.raw.utyan_empty2, cm.M(130.0f), cm.M(130.0f)));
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
    public no3(jy8 jy8Var, Context context) {
        super(context);
        this.d = jy8Var;
        this.c = false;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no3(iv6 iv6Var, Activity activity, boolean z) {
        super(activity);
        this.d = iv6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no3(zga zgaVar, Context context, boolean z) {
        super(context);
        this.d = zgaVar;
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no3(bp3 bp3Var, Activity activity, boolean z) {
        super(activity);
        this.d = bp3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
