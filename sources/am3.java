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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class am3 extends FrameLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public am3(Context context) {
        super(context);
        LinearLayout i = ss9.i(context, 1);
        addView(i, l3f.e(-2, -2, 17));
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        i.addView(mf0Var, l3f.r(uv7.N1, uv7.N1, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(ki6.M0(2131748540, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        i.addView(textView, l3f.t(-2, -2, 1, 0, 8, 0, 0));
        o61 o61Var = new o61(null, context, true);
        this.d = o61Var;
        o61Var.i(ki6.M0(2131748539, null), false, true);
        i.addView(o61Var, l3f.t((int) ((o61Var.d.e() + bm.M(24.0f)) / bm.p), 38, 1, 0, 18, 0, 0));
        o61Var.setOnClickListener(new f20((byte) 1));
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
                    paint.setStrokeWidth(bm.M(1.33f));
                    paint.setColor(((om3) obj).getThemedColor(gyb.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, bm.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(bm.M(1.33f));
                    paint2.setColor(((bq6) obj).getThemedColor(gyb.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, bm.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                f9a f9aVar = (f9a) obj;
                if (!this.c && f9aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, bm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), uv7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (f9aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, bm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((up0) ((mh0) limitPreviewView.f0).b).w0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = bm.M(13.0f);
                sr8 sr8Var = (sr8) this.d;
                Drawable drawable = sr8Var.j1;
                int i = (sr8Var.u1 - sr8Var.r0) - M;
                if (sr8Var.z0 == 1) {
                    i = (int) (sr8Var.h1.getTranslationY() + i);
                }
                int M2 = bm.M(20.0f) + i;
                int M3 = bm.M(15.0f) + getMeasuredHeight();
                int i2 = sr8Var.r0;
                int i3 = M3 + i2;
                if (i2 + i < a.getCurrentActionBarHeight()) {
                    float M4 = bm.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i) - sr8Var.r0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i3 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i4 = bm.m;
                int i5 = M2 + i4;
                drawable.setBounds(0, i + i4, getMeasuredWidth(), i3);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    gyb.q0.setColor(gyb.v0(null, gyb.b5, false));
                    rectF.set(sr8Var.s0, sr8Var.r0 + r4, getMeasuredWidth() - sr8Var.s0, bm.M(24.0f) + sr8Var.r0 + r4);
                    canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, gyb.q0);
                }
                if (f != 0.0f) {
                    int M5 = bm.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, bm.M(4.0f) + i5);
                    int v0 = gyb.v0(null, gyb.rj, false);
                    int alpha = Color.alpha(v0);
                    gyb.q0.setColor(v0);
                    gyb.q0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), gyb.q0);
                }
                int v02 = gyb.v0(null, gyb.b5, false);
                gyb.q0.setColor(Color.argb((int) (sr8Var.l1.getAlpha() * 255.0f), Color.red(v02), Color.green(v02), Color.blue(v02)));
                canvas.drawRect(sr8Var.s0, 0.0f, getMeasuredWidth() - sr8Var.s0, bm.m, gyb.q0);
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
                sr8 sr8Var = (sr8) this.d;
                if (motionEvent.getAction() == 0 && sr8Var.u1 != 0) {
                    if (motionEvent.getY() < bm.M(12.0f) + sr8Var.u1 && sr8Var.l1.getAlpha() == 0.0f) {
                        sr8Var.dismiss();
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
                ((sr8) this.d).B0();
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
                sr8 sr8Var = (sr8) this.d;
                an anVar = sr8Var.t1;
                or8 or8Var = sr8Var.i1;
                mr8 mr8Var = sr8Var.h1;
                if (!sr8Var.V) {
                    this.c = true;
                    int i3 = sr8Var.s0;
                    setPadding(i3, bm.m, i3, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) mr8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) sr8Var.k1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = bm.M(15.0f) + sr8Var.r0 + bm.m;
                int R = or8Var.R();
                for (int i4 = 0; i4 < R; i4++) {
                    if (i4 == 0) {
                        anVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (sr8Var.s0 << 1)), TLObject.FLAG_30), i2);
                        M = anVar.getMeasuredHeight();
                    } else {
                        M = ((or8Var.M(i4) - 1) * bm.M(50.0f)) + bm.M(32.0f);
                    }
                    M2 = M + M2;
                }
                int M3 = bm.M(8.0f) + (M2 < paddingTop ? paddingTop - M2 : paddingTop - ((paddingTop / 5) * 3));
                if (mr8Var.getPaddingTop() != M3) {
                    this.c = true;
                    mr8Var.setPinnedSectionOffsetY(-M3);
                    mr8Var.setPadding(0, M3, 0, bm.n);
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
                return !((sr8) this.d).I && super.onTouchEvent(motionEvent);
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
                    ((mf0) this.b).setImageDrawable(new gb9(R.raw.utyan_empty2, bm.M(130.0f), bm.M(130.0f)));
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
    public am3(sr8 sr8Var, Context context) {
        super(context);
        this.d = sr8Var;
        this.c = false;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am3(bq6 bq6Var, Activity activity, boolean z) {
        super(activity);
        this.d = bq6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am3(f9a f9aVar, Context context, boolean z) {
        super(context);
        this.d = f9aVar;
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am3(om3 om3Var, Activity activity, boolean z) {
        super(activity);
        this.d = om3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
