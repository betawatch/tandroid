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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dl3 extends FrameLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public dl3(Context context) {
        super(context);
        LinearLayout i = io9.i(context, 1);
        addView(i, j0f.e(-2, -2, 17));
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        i.addView(bf0Var, j0f.r(rt7.N1, rt7.N1, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(ag6.M0(2131748565, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        i.addView(textView, j0f.t(-2, -2, 1, 0, 8, 0, 0));
        b61 b61Var = new b61(null, context, true);
        this.d = b61Var;
        b61Var.i(ag6.M0(2131748564, null), false, true);
        i.addView(b61Var, j0f.t((int) ((b61Var.d.e() + pl.M(24.0f)) / pl.p), 38, 1, 0, 18, 0, 0));
        b61Var.setOnClickListener(new w10((byte) 1));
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
                    paint.setStrokeWidth(pl.M(1.33f));
                    paint.setColor(((rl3) obj).getThemedColor(lvb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, pl.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(pl.M(1.33f));
                    paint2.setColor(((qn6) obj).getThemedColor(lvb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, pl.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                x6a x6aVar = (x6a) obj;
                if (!this.c && x6aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, pl.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rt7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (x6aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, pl.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((jp0) ((bh0) limitPreviewView.f0).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = pl.M(13.0f);
                jp8 jp8Var = (jp8) this.d;
                Drawable drawable = jp8Var.j1;
                int i = (jp8Var.u1 - jp8Var.r0) - M;
                if (jp8Var.z0 == 1) {
                    i = (int) (jp8Var.h1.getTranslationY() + i);
                }
                int M2 = pl.M(20.0f) + i;
                int M3 = pl.M(15.0f) + getMeasuredHeight();
                int i2 = jp8Var.r0;
                int i3 = M3 + i2;
                if (i2 + i < a.getCurrentActionBarHeight()) {
                    float M4 = pl.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i) - jp8Var.r0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i3 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i4 = pl.m;
                int i5 = M2 + i4;
                drawable.setBounds(0, i + i4, getMeasuredWidth(), i3);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    lvb.s0.setColor(lvb.w0(null, lvb.h5, false));
                    rectF.set(jp8Var.s0, jp8Var.r0 + r4, getMeasuredWidth() - jp8Var.s0, pl.M(24.0f) + jp8Var.r0 + r4);
                    canvas.drawRoundRect(rectF, pl.M(12.0f) * f, pl.M(12.0f) * f, lvb.s0);
                }
                if (f != 0.0f) {
                    int M5 = pl.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, pl.M(4.0f) + i5);
                    int w0 = lvb.w0(null, lvb.zj, false);
                    int alpha = Color.alpha(w0);
                    lvb.s0.setColor(w0);
                    lvb.s0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), lvb.s0);
                }
                int w02 = lvb.w0(null, lvb.h5, false);
                lvb.s0.setColor(Color.argb((int) (jp8Var.l1.getAlpha() * 255.0f), Color.red(w02), Color.green(w02), Color.blue(w02)));
                canvas.drawRect(jp8Var.s0, 0.0f, getMeasuredWidth() - jp8Var.s0, pl.m, lvb.s0);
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
                jp8 jp8Var = (jp8) this.d;
                if (motionEvent.getAction() == 0 && jp8Var.u1 != 0) {
                    if (motionEvent.getY() < pl.M(12.0f) + jp8Var.u1 && jp8Var.l1.getAlpha() == 0.0f) {
                        jp8Var.dismiss();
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
                ((jp8) this.d).B0();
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
                jp8 jp8Var = (jp8) this.d;
                om omVar = jp8Var.t1;
                fp8 fp8Var = jp8Var.i1;
                dp8 dp8Var = jp8Var.h1;
                if (!jp8Var.V) {
                    this.c = true;
                    int i3 = jp8Var.s0;
                    setPadding(i3, pl.m, i3, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) dp8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) jp8Var.k1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = pl.M(15.0f) + jp8Var.r0 + pl.m;
                int R = fp8Var.R();
                for (int i4 = 0; i4 < R; i4++) {
                    if (i4 == 0) {
                        omVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (jp8Var.s0 << 1)), TLObject.FLAG_30), i2);
                        M = omVar.getMeasuredHeight();
                    } else {
                        M = ((fp8Var.M(i4) - 1) * pl.M(50.0f)) + pl.M(32.0f);
                    }
                    M2 = M + M2;
                }
                int M3 = pl.M(8.0f) + (M2 < paddingTop ? paddingTop - M2 : paddingTop - ((paddingTop / 5) * 3));
                if (dp8Var.getPaddingTop() != M3) {
                    this.c = true;
                    dp8Var.setPinnedSectionOffsetY(-M3);
                    dp8Var.setPadding(0, M3, 0, pl.n);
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
                return !((jp8) this.d).I && super.onTouchEvent(motionEvent);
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
                    ((bf0) this.b).setImageDrawable(new u89(R.raw.utyan_empty2, pl.M(130.0f), pl.M(130.0f)));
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
    public dl3(jp8 jp8Var, Context context) {
        super(context);
        this.d = jp8Var;
        this.c = false;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl3(qn6 qn6Var, Activity activity, boolean z) {
        super(activity);
        this.d = qn6Var;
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
    public dl3(x6a x6aVar, Context context, boolean z) {
        super(context);
        this.d = x6aVar;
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
