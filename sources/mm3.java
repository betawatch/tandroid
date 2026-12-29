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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mm3 extends FrameLayout {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public boolean c;
    public final Object d;

    public mm3(Context context) {
        super(context);
        LinearLayout j = y69.j(context, 1);
        addView(j, euh.e(-2, -2, 17));
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        j.addView(cg0Var, euh.r(ex7.N1, ex7.N1, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(fj6.M0(2131748458, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        j.addView(textView, euh.t(-2, -2, 1, 0, 8, 0, 0));
        w61 w61Var = new w61(null, context, true);
        this.d = w61Var;
        w61Var.i(fj6.M0(2131748457, null), false, true);
        j.addView(w61Var, euh.t((int) ((w61Var.d.e() + nm.M(24.0f)) / nm.p), 38, 1, 0, 18, 0, 0));
        w61Var.setOnClickListener(new z20((byte) 1));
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
                    paint.setStrokeWidth(nm.M(1.33f));
                    paint.setColor(((an3) obj).getThemedColor(yle.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, nm.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(nm.M(1.33f));
                    paint2.setColor(((yq6) obj).getThemedColor(yle.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, nm.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                iaa iaaVar = (iaa) obj;
                if (!this.c && iaaVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, nm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ex7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (iaaVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, nm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((hq0) ((ag0) limitPreviewView.i0).b).D0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = nm.M(13.0f);
                at8 at8Var = (at8) this.d;
                Drawable drawable = at8Var.m1;
                int i = (at8Var.x1 - at8Var.u0) - M;
                if (at8Var.C0 == 1) {
                    i = (int) (at8Var.k1.getTranslationY() + i);
                }
                int M2 = nm.M(20.0f) + i;
                int M3 = nm.M(15.0f) + getMeasuredHeight();
                int i2 = at8Var.u0;
                int i3 = M3 + i2;
                if (i2 + i < a.getCurrentActionBarHeight()) {
                    float M4 = nm.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i) - at8Var.u0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i3 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i4 = nm.m;
                int i5 = M2 + i4;
                drawable.setBounds(0, i + i4, getMeasuredWidth(), i3);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    yle.q0.setColor(yle.v0(null, yle.b5, false));
                    rectF.set(at8Var.v0, at8Var.u0 + r4, getMeasuredWidth() - at8Var.v0, nm.M(24.0f) + at8Var.u0 + r4);
                    canvas.drawRoundRect(rectF, nm.M(12.0f) * f, nm.M(12.0f) * f, yle.q0);
                }
                if (f != 0.0f) {
                    int M5 = nm.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, nm.M(4.0f) + i5);
                    int v0 = yle.v0(null, yle.rj, false);
                    int alpha = Color.alpha(v0);
                    yle.q0.setColor(v0);
                    yle.q0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), yle.q0);
                }
                int v02 = yle.v0(null, yle.b5, false);
                yle.q0.setColor(Color.argb((int) (at8Var.o1.getAlpha() * 255.0f), Color.red(v02), Color.green(v02), Color.blue(v02)));
                canvas.drawRect(at8Var.v0, 0.0f, getMeasuredWidth() - at8Var.v0, nm.m, yle.q0);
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
                at8 at8Var = (at8) this.d;
                if (motionEvent.getAction() == 0 && at8Var.x1 != 0) {
                    if (motionEvent.getY() < nm.M(12.0f) + at8Var.x1 && at8Var.o1.getAlpha() == 0.0f) {
                        at8Var.dismiss();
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
                ((at8) this.d).C0();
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
                at8 at8Var = (at8) this.d;
                mn mnVar = at8Var.w1;
                vs8 vs8Var = at8Var.l1;
                ts8 ts8Var = at8Var.k1;
                if (!at8Var.Y) {
                    this.c = true;
                    int i3 = at8Var.v0;
                    setPadding(i3, nm.m, i3, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) ts8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) at8Var.n1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = nm.M(15.0f) + at8Var.u0 + nm.m;
                int R = vs8Var.R();
                for (int i4 = 0; i4 < R; i4++) {
                    if (i4 == 0) {
                        mnVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (at8Var.v0 << 1)), TLObject.FLAG_30), i2);
                        M = mnVar.getMeasuredHeight();
                    } else {
                        M = ((vs8Var.M(i4) - 1) * nm.M(50.0f)) + nm.M(32.0f);
                    }
                    M2 = M + M2;
                }
                int M3 = nm.M(8.0f) + (M2 < paddingTop ? paddingTop - M2 : paddingTop - ((paddingTop / 5) * 3));
                if (ts8Var.getPaddingTop() != M3) {
                    this.c = true;
                    ts8Var.setPinnedSectionOffsetY(-M3);
                    ts8Var.setPadding(0, M3, 0, nm.n);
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
                return !((at8) this.d).L && super.onTouchEvent(motionEvent);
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
                    ((cg0) this.b).setImageDrawable(new ic9(R.raw.utyan_empty2, nm.M(130.0f), nm.M(130.0f)));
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
    public mm3(at8 at8Var, Context context) {
        super(context);
        this.d = at8Var;
        this.c = false;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm3(yq6 yq6Var, Activity activity, boolean z) {
        super(activity);
        this.d = yq6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm3(iaa iaaVar, Context context, boolean z) {
        super(context);
        this.d = iaaVar;
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm3(an3 an3Var, Activity activity, boolean z) {
        super(activity);
        this.d = an3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
