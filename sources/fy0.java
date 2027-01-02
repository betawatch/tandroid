// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fy0 extends TextView {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy0(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                this.b = new yu2(this, (byte) 3);
                break;
            default:
                break;
        }
    }

    public final /* synthetic */ void a(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final void b(int i) {
        FragmentContextView fragmentContextView = (FragmentContextView) this.b;
        if (fragmentContextView.Q != i) {
            dq4 dq4Var = fragmentContextView.d;
            dq4Var.setPadding(dq4Var.getPaddingLeft(), fragmentContextView.d.getPaddingTop(), (fragmentContextView.d.getPaddingRight() - fragmentContextView.Q) + i, fragmentContextView.d.getPaddingBottom());
            fragmentContextView.Q = i;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.draw(canvas);
                int M = pm.M(1.0f);
                RectF rectF = pm.P;
                float f = M;
                rectF.set(f, f, getWidth() - M, getHeight() - M);
                ((FragmentContextView) this.b).R.a(pm.M(16.0f), canvas, rectF, this);
                break;
            case 6:
                super.draw(canvas);
                caa caaVar = (caa) this.b;
                af1 af1Var = caaVar.c;
                if (af1Var.g <= 1.0f) {
                    SessionsActivity sessionsActivity = caaVar.f;
                    if (sessionsActivity.Z && sessionsActivity.a0) {
                        RectF rectF2 = pm.P;
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                        af1Var.f = getMeasuredWidth();
                        af1Var.a(pm.M(8.0f), canvas, rectF2, null);
                        invalidate();
                        break;
                    }
                }
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 5:
                super.onAttachedToWindow();
                jq7.e().b((yu2) this.b, jq7.r4);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 5:
                super.onDetachedFromWindow();
                jq7.e().n((yu2) this.b, jq7.r4);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                af1 af1Var = (af1) this.b;
                if (af1Var == null) {
                    af1Var = new af1();
                    this.b = af1Var;
                    af1Var.k = false;
                    af1Var.m = 2.0f;
                }
                af1Var.f = getMeasuredWidth();
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((af1) this.b).a(pm.M(22.0f), canvas, rectF, null);
                invalidate();
                break;
            case 7:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(getCurrentTextColor());
                RectF rectF2 = pm.P;
                rectF2.set(pm.M(1.0f), pm.M(1.0f), getMeasuredWidth() - pm.M(1.0f), getMeasuredHeight() - pm.M(1.0f));
                canvas.drawRoundRect(rectF2, pm.M(4.0f), pm.M(4.0f), paint);
                break;
            case 10:
                e0g e0gVar = (e0g) this.b;
                float f = e0gVar.l0.f(false, e0gVar.j0);
                TextPaint paint2 = getPaint();
                Objects.requireNonNull(paint2);
                e0gVar.c(f, new zc1(paint2, (byte) 3), new nsf(this, canvas, (byte) 20));
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                if (z) {
                    ((ktf) this.b).y();
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                ny0 ny0Var = (ny0) this.b;
                if (ny0Var.T) {
                    int measuredHeight = getMeasuredHeight();
                    ViewGroup viewGroup = ny0Var.Q;
                    if (viewGroup != null) {
                        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).topMargin = measuredHeight;
                        break;
                    } else if (ny0Var.b != null) {
                        for (int i3 = 1; i3 < ny0Var.b.getChildCount(); i3++) {
                            View childAt = ny0Var.b.getChildAt(i3);
                            if (childAt instanceof hy0) {
                                ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin = measuredHeight;
                                measuredHeight = pm.M(48.0f) + measuredHeight;
                            }
                        }
                        break;
                    }
                }
                break;
            case 3:
                super.onMeasure(i, i2);
                b(getMeasuredWidth());
                break;
            case 8:
                super.onMeasure(i, i2);
                if (md6.a0) {
                    ((naf) this.b).c.setPivotX(getMeasuredWidth());
                    break;
                }
                break;
            case 11:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round(getMeasuredHeight() * ((b3g) this.b).b0));
                break;
            case 12:
                super.onMeasure(i, i2);
                ((i6g) this.b).c.setPivotY(getMeasuredHeight() / 2.0f);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onSizeChanged(i, i2, i3, i4);
                ((FragmentContextView) this.b).R.f = getWidth();
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 4:
                if (Math.abs(((uc5) this.b).R.getAlpha() - 1.0f) <= 0.001f) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        switch (this.a) {
            case 2:
                super.setText(charSequence, bufferType);
                ((f12) this.b).D(true);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                super.setVisibility(i);
                if (i != 0) {
                    b(0);
                    ((FragmentContextView) this.b).Q = 0;
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy0(Activity activity, Paint paint) {
        super(activity);
        this.a = (byte) 7;
        this.b = paint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fy0(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
