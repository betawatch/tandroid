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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class am3 extends FrameLayout {
    public final /* synthetic */ byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public am3(Context context) {
        super(context);
        LinearLayout i = qs9.i(context, 1);
        addView(i, j3f.e(-2, -2, 17));
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        i.addView(mf0Var, j3f.r(sv7.N1, sv7.N1, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(ii6.M0(2131748540, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        i.addView(textView, j3f.t(-2, -2, 1, 0, 8, 0, 0));
        o61 o61Var = new o61(null, context, true);
        this.d = o61Var;
        o61Var.i(ii6.M0(2131748539, null), false, true);
        i.addView(o61Var, j3f.t((int) ((o61Var.d.e() + bm.M(24.0f)) / bm.p), 38, 1, 0, 18, 0, 0));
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
                    paint.setColor(((om3) obj).getThemedColor(eyb.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, bm.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(bm.M(1.33f));
                    paint2.setColor(((zp6) obj).getThemedColor(eyb.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, bm.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                break;
            case 5:
                d9a d9aVar = (d9a) obj;
                if (!this.c && d9aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, bm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), sv7.d4, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (d9aVar.r * 255.0f));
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
                qr8 qr8Var = (qr8) this.d;
                Drawable drawable = qr8Var.j1;
                int i = (qr8Var.u1 - qr8Var.r0) - M;
                if (qr8Var.z0 == 1) {
                    i = (int) (qr8Var.h1.getTranslationY() + i);
                }
                int M2 = bm.M(20.0f) + i;
                int M3 = bm.M(15.0f) + getMeasuredHeight();
                int i2 = qr8Var.r0;
                int i3 = M3 + i2;
                if (i2 + i < a.getCurrentActionBarHeight()) {
                    float M4 = bm.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i) - qr8Var.r0) / M4);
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
                    eyb.q0.setColor(eyb.v0(null, eyb.b5, false));
                    rectF.set(qr8Var.s0, qr8Var.r0 + r4, getMeasuredWidth() - qr8Var.s0, bm.M(24.0f) + qr8Var.r0 + r4);
                    canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, eyb.q0);
                }
                if (f != 0.0f) {
                    int M5 = bm.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, bm.M(4.0f) + i5);
                    int v0 = eyb.v0(null, eyb.rj, false);
                    int alpha = Color.alpha(v0);
                    eyb.q0.setColor(v0);
                    eyb.q0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), eyb.q0);
                }
                int v02 = eyb.v0(null, eyb.b5, false);
                eyb.q0.setColor(Color.argb((int) (qr8Var.l1.getAlpha() * 255.0f), Color.red(v02), Color.green(v02), Color.blue(v02)));
                canvas.drawRect(qr8Var.s0, 0.0f, getMeasuredWidth() - qr8Var.s0, bm.m, eyb.q0);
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
                qr8 qr8Var = (qr8) this.d;
                if (motionEvent.getAction() == 0 && qr8Var.u1 != 0) {
                    if (motionEvent.getY() < bm.M(12.0f) + qr8Var.u1 && qr8Var.l1.getAlpha() == 0.0f) {
                        qr8Var.dismiss();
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
                ((qr8) this.d).B0();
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
                qr8 qr8Var = (qr8) this.d;
                an anVar = qr8Var.t1;
                mr8 mr8Var = qr8Var.i1;
                kr8 kr8Var = qr8Var.h1;
                if (!qr8Var.V) {
                    this.c = true;
                    int i3 = qr8Var.s0;
                    setPadding(i3, bm.m, i3, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) kr8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) qr8Var.k1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = bm.M(15.0f) + qr8Var.r0 + bm.m;
                int R = mr8Var.R();
                for (int i4 = 0; i4 < R; i4++) {
                    if (i4 == 0) {
                        anVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (qr8Var.s0 << 1)), TLObject.FLAG_30), i2);
                        M = anVar.getMeasuredHeight();
                    } else {
                        M = ((mr8Var.M(i4) - 1) * bm.M(50.0f)) + bm.M(32.0f);
                    }
                    M2 = M + M2;
                }
                int M3 = bm.M(8.0f) + (M2 < paddingTop ? paddingTop - M2 : paddingTop - ((paddingTop / 5) * 3));
                if (kr8Var.getPaddingTop() != M3) {
                    this.c = true;
                    kr8Var.setPinnedSectionOffsetY(-M3);
                    kr8Var.setPadding(0, M3, 0, bm.n);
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
                return !((qr8) this.d).I && super.onTouchEvent(motionEvent);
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
                    ((mf0) this.b).setImageDrawable(new eb9(R.raw.utyan_empty2, bm.M(130.0f), bm.M(130.0f)));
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
    public am3(qr8 qr8Var, Context context) {
        super(context);
        this.d = qr8Var;
        this.c = false;
        this.b = new RectF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am3(zp6 zp6Var, Activity activity, boolean z) {
        super(activity);
        this.d = zp6Var;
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
    public am3(d9a d9aVar, Context context, boolean z) {
        super(context);
        this.d = d9aVar;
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
