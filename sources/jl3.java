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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jl3 extends FrameLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public jl3(Context context) {
        super(context);
        LinearLayout j = to9.j(context, 1);
        addView(j, n0f.e(-2, -2, 17));
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        j.addView(gf0Var, n0f.r(yt7.N1, yt7.N1, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(fg6.M0(2131748566, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        j.addView(textView, n0f.t(-2, -2, 1, 0, 8, 0, 0));
        g61 g61Var = new g61(null, context, true);
        this.d = g61Var;
        g61Var.i(fg6.M0(2131748565, null), false, true);
        j.addView(g61Var, n0f.t((int) ((g61Var.d.e() + ul.M(24.0f)) / ul.p), 38, 1, 0, 18, 0, 0));
        g61Var.setOnClickListener(new b20((byte) 1));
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
                    paint.setStrokeWidth(ul.M(1.33f));
                    paint.setColor(((xl3) obj).getThemedColor(svb.Di));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ul.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(ul.M(1.33f));
                    paint2.setColor(((wn6) obj).getThemedColor(svb.Di));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ul.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                i7a i7aVar = (i7a) obj;
                if (!this.c && i7aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, ul.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yt7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (i7aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, ul.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((op0) ((wh0) limitPreviewView.f0).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = ul.M(13.0f);
                rp8 rp8Var = (rp8) this.d;
                Drawable drawable = rp8Var.j1;
                int i = (rp8Var.u1 - rp8Var.r0) - M;
                if (rp8Var.z0 == 1) {
                    i = (int) (rp8Var.h1.getTranslationY() + i);
                }
                int M2 = ul.M(20.0f) + i;
                int M3 = ul.M(15.0f) + getMeasuredHeight();
                int i2 = rp8Var.r0;
                int i3 = M3 + i2;
                if (i2 + i < a.getCurrentActionBarHeight()) {
                    float M4 = ul.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i) - rp8Var.r0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i3 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i4 = ul.m;
                int i5 = M2 + i4;
                drawable.setBounds(0, i + i4, getMeasuredWidth(), i3);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    svb.s0.setColor(svb.x0(null, svb.h5, false));
                    rectF.set(rp8Var.s0, rp8Var.r0 + r4, getMeasuredWidth() - rp8Var.s0, ul.M(24.0f) + rp8Var.r0 + r4);
                    canvas.drawRoundRect(rectF, ul.M(12.0f) * f, ul.M(12.0f) * f, svb.s0);
                }
                if (f != 0.0f) {
                    int M5 = ul.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, ul.M(4.0f) + i5);
                    int x0 = svb.x0(null, svb.xj, false);
                    int alpha = Color.alpha(x0);
                    svb.s0.setColor(x0);
                    svb.s0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, ul.M(2.0f), ul.M(2.0f), svb.s0);
                }
                int x02 = svb.x0(null, svb.h5, false);
                svb.s0.setColor(Color.argb((int) (rp8Var.l1.getAlpha() * 255.0f), Color.red(x02), Color.green(x02), Color.blue(x02)));
                canvas.drawRect(rp8Var.s0, 0.0f, getMeasuredWidth() - rp8Var.s0, ul.m, svb.s0);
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
                rp8 rp8Var = (rp8) this.d;
                if (motionEvent.getAction() == 0 && rp8Var.u1 != 0) {
                    if (motionEvent.getY() < ul.M(12.0f) + rp8Var.u1 && rp8Var.l1.getAlpha() == 0.0f) {
                        rp8Var.dismiss();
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
                ((rp8) this.d).B0();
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
                rp8 rp8Var = (rp8) this.d;
                tm tmVar = rp8Var.t1;
                np8 np8Var = rp8Var.i1;
                lp8 lp8Var = rp8Var.h1;
                if (!rp8Var.V) {
                    this.c = true;
                    int i3 = rp8Var.s0;
                    setPadding(i3, ul.m, i3, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) lp8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) rp8Var.k1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = ul.M(15.0f) + rp8Var.r0 + ul.m;
                int R = np8Var.R();
                for (int i4 = 0; i4 < R; i4++) {
                    if (i4 == 0) {
                        tmVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (rp8Var.s0 << 1)), TLObject.FLAG_30), i2);
                        M = tmVar.getMeasuredHeight();
                    } else {
                        M = ((np8Var.M(i4) - 1) * ul.M(50.0f)) + ul.M(32.0f);
                    }
                    M2 = M + M2;
                }
                int M3 = ul.M(8.0f) + (M2 < paddingTop ? paddingTop - M2 : paddingTop - ((paddingTop / 5) * 3));
                if (lp8Var.getPaddingTop() != M3) {
                    this.c = true;
                    lp8Var.setPinnedSectionOffsetY(-M3);
                    lp8Var.setPadding(0, M3, 0, ul.n);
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
                return !((rp8) this.d).I && super.onTouchEvent(motionEvent);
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
                    ((gf0) this.b).setImageDrawable(new d99(R.raw.utyan_empty2, ul.M(130.0f), ul.M(130.0f)));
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
    public jl3(rp8 rp8Var, Context context) {
        super(context);
        this.d = rp8Var;
        this.c = false;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl3(wn6 wn6Var, Activity activity, boolean z) {
        super(activity);
        this.d = wn6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl3(i7a i7aVar, Context context, boolean z) {
        super(context);
        this.d = i7aVar;
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl3(xl3 xl3Var, Activity activity, boolean z) {
        super(activity);
        this.d = xl3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
