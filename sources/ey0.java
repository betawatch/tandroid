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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ey0 extends TextView {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey0(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 4:
                super(context);
                this.b = new tw2(this, (byte) 2);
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
            vq4 vq4Var = fragmentContextView.d;
            vq4Var.setPadding(vq4Var.getPaddingLeft(), fragmentContextView.d.getPaddingTop(), (fragmentContextView.d.getPaddingRight() - fragmentContextView.N) + i, fragmentContextView.d.getPaddingBottom());
            fragmentContextView.N = i;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 2:
                super.draw(canvas);
                int L = hm.L(1.0f);
                RectF rectF = hm.P;
                float f = L;
                rectF.set(f, f, getWidth() - L, getHeight() - L);
                ((FragmentContextView) this.b).O.a(hm.L(16.0f), canvas, rectF, this);
                break;
            case 5:
                super.draw(canvas);
                rda rdaVar = (rda) this.b;
                ff1 ff1Var = rdaVar.c;
                if (ff1Var.g <= 1.0f) {
                    SessionsActivity sessionsActivity = rdaVar.f;
                    if (sessionsActivity.W && sessionsActivity.X) {
                        RectF rectF2 = hm.P;
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                        ff1Var.f = getMeasuredWidth();
                        ff1Var.a(hm.L(8.0f), canvas, rectF2, null);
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
            case 4:
                super.onAttachedToWindow();
                op7.e().b((tw2) this.b, op7.l4);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 4:
                super.onDetachedFromWindow();
                op7.e().n((tw2) this.b, op7.l4);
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
                ff1 ff1Var = (ff1) this.b;
                if (ff1Var == null) {
                    ff1Var = new ff1();
                    this.b = ff1Var;
                    ff1Var.k = false;
                    ff1Var.m = 2.0f;
                }
                ff1Var.f = getMeasuredWidth();
                RectF rectF = hm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((ff1) this.b).a(hm.L(22.0f), canvas, rectF, null);
                invalidate();
                break;
            case 6:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(getCurrentTextColor());
                RectF rectF2 = hm.P;
                rectF2.set(hm.L(1.0f), hm.L(1.0f), getMeasuredWidth() - hm.L(1.0f), getMeasuredHeight() - hm.L(1.0f));
                canvas.drawRoundRect(rectF2, hm.L(4.0f), hm.L(4.0f), paint);
                break;
            case 9:
                kuc kucVar = (kuc) this.b;
                float e = kucVar.h0.e(false, kucVar.f0);
                TextPaint paint2 = getPaint();
                Objects.requireNonNull(paint2);
                kucVar.c(e, new gd1(paint2, (byte) 2), new xmc((Object) this, (Object) canvas, (byte) 16));
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 8:
                super.onLayout(z, i, i2, i3, i4);
                if (z) {
                    ((pnc) this.b).y();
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
                my0 my0Var = (my0) this.b;
                if (my0Var.R) {
                    int measuredHeight = getMeasuredHeight();
                    ViewGroup viewGroup = my0Var.O;
                    if (viewGroup != null) {
                        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).topMargin = measuredHeight;
                        break;
                    } else if (my0Var.b != null) {
                        for (int i3 = 1; i3 < my0Var.b.getChildCount(); i3++) {
                            View childAt = my0Var.b.getChildAt(i3);
                            if (childAt instanceof gy0) {
                                ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin = measuredHeight;
                                measuredHeight = hm.L(48.0f) + measuredHeight;
                            }
                        }
                        break;
                    }
                }
                break;
            case 2:
                super.onMeasure(i, i2);
                b(getMeasuredWidth());
                break;
            case 7:
                super.onMeasure(i, i2);
                if (nd6.a0) {
                    ((p6c) this.b).b.setPivotX(getMeasuredWidth());
                    break;
                }
                break;
            case 10:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round(getMeasuredHeight() * ((jxc) this.b).Y));
                break;
            case 11:
                super.onMeasure(i, i2);
                ((p0d) this.b).c.setPivotY(getMeasuredHeight() / 2.0f);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 2:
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
            case 3:
                if (Math.abs(((ec5) this.b).O.getAlpha() - 1.0f) <= 0.001f) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 2:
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
    public ey0(Activity activity, Paint paint) {
        super(activity);
        this.a = (byte) 6;
        this.b = paint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ey0(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
