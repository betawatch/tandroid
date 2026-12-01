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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qx0 extends TextView {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx0(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                this.b = new rw2(this, (byte) 2);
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
        if (fragmentContextView.N != i) {
            rr4 rr4Var = fragmentContextView.d;
            rr4Var.setPadding(rr4Var.getPaddingLeft(), fragmentContextView.d.getPaddingTop(), (fragmentContextView.d.getPaddingRight() - fragmentContextView.N) + i, fragmentContextView.d.getPaddingBottom());
            fragmentContextView.N = i;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.draw(canvas);
                int M = gl.M(1.0f);
                RectF rectF = gl.P;
                float f = M;
                rectF.set(f, f, getWidth() - M, getHeight() - M);
                ((FragmentContextView) this.b).O.a(gl.M(16.0f), canvas, rectF, this);
                break;
            case 6:
                super.draw(canvas);
                wfa wfaVar = (wfa) this.b;
                te1 te1Var = wfaVar.c;
                if (te1Var.g <= 1.0f) {
                    SessionsActivity sessionsActivity = wfaVar.f;
                    if (sessionsActivity.W && sessionsActivity.X) {
                        RectF rectF2 = gl.P;
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                        te1Var.f = getMeasuredWidth();
                        te1Var.a(gl.M(8.0f), canvas, rectF2, null);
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
                or7.e().b((rw2) this.b, or7.l4);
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
                or7.e().n((rw2) this.b, or7.l4);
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
                te1 te1Var = (te1) this.b;
                if (te1Var == null) {
                    te1Var = new te1();
                    this.b = te1Var;
                    te1Var.k = false;
                    te1Var.m = 2.0f;
                }
                te1Var.f = getMeasuredWidth();
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((te1) this.b).a(gl.M(22.0f), canvas, rectF, null);
                invalidate();
                break;
            case 7:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(getCurrentTextColor());
                RectF rectF2 = gl.P;
                rectF2.set(gl.M(1.0f), gl.M(1.0f), getMeasuredWidth() - gl.M(1.0f), getMeasuredHeight() - gl.M(1.0f));
                canvas.drawRoundRect(rectF2, gl.M(4.0f), gl.M(4.0f), paint);
                break;
            case 10:
                pwc pwcVar = (pwc) this.b;
                float e = pwcVar.h0.e(false, pwcVar.f0);
                TextPaint paint2 = getPaint();
                Objects.requireNonNull(paint2);
                pwcVar.c(e, new rc1(paint2, (byte) 2), new olc(this, canvas, (byte) 20));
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
                    ((vpc) this.b).y();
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
                yx0 yx0Var = (yx0) this.b;
                if (yx0Var.Q) {
                    int measuredHeight = getMeasuredHeight();
                    ViewGroup viewGroup = yx0Var.N;
                    if (viewGroup != null) {
                        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).topMargin = measuredHeight;
                        break;
                    } else if (yx0Var.b != null) {
                        for (int i3 = 1; i3 < yx0Var.b.getChildCount(); i3++) {
                            View childAt = yx0Var.b.getChildAt(i3);
                            if (childAt instanceof sx0) {
                                ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin = measuredHeight;
                                measuredHeight = gl.M(48.0f) + measuredHeight;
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
                if (ue6.a0) {
                    ((t8c) this.b).b.setPivotX(getMeasuredWidth());
                    break;
                }
                break;
            case 11:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round(getMeasuredHeight() * ((pzc) this.b).Y));
                break;
            case 12:
                super.onMeasure(i, i2);
                ((a3d) this.b).c.setPivotY(getMeasuredHeight() / 2.0f);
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
                ((FragmentContextView) this.b).O.f = getWidth();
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
                if (Math.abs(((kd5) this.b).O.getAlpha() - 1.0f) <= 0.001f) {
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
                ((j22) this.b).F(true);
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
                    ((FragmentContextView) this.b).N = 0;
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx0(Activity activity, Paint paint) {
        super(activity);
        this.a = (byte) 7;
        this.b = paint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qx0(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
