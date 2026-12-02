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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class cy0 extends TextView {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy0(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                this.b = new kx2(this, (byte) 2);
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
            ls4 ls4Var = fragmentContextView.d;
            ls4Var.setPadding(ls4Var.getPaddingLeft(), fragmentContextView.d.getPaddingTop(), (fragmentContextView.d.getPaddingRight() - fragmentContextView.N) + i, fragmentContextView.d.getPaddingBottom());
            fragmentContextView.N = i;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.draw(canvas);
                int M = ol.M(1.0f);
                RectF rectF = ol.P;
                float f = M;
                rectF.set(f, f, getWidth() - M, getHeight() - M);
                ((FragmentContextView) this.b).O.a(ol.M(16.0f), canvas, rectF, this);
                break;
            case 6:
                super.draw(canvas);
                lga lgaVar = (lga) this.b;
                gf1 gf1Var = lgaVar.c;
                if (gf1Var.g <= 1.0f) {
                    SessionsActivity sessionsActivity = lgaVar.f;
                    if (sessionsActivity.W && sessionsActivity.X) {
                        RectF rectF2 = ol.P;
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                        gf1Var.f = getMeasuredWidth();
                        gf1Var.a(ol.M(8.0f), canvas, rectF2, null);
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
                es7.e().b((kx2) this.b, es7.l4);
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
                es7.e().n((kx2) this.b, es7.l4);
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
                gf1 gf1Var = (gf1) this.b;
                if (gf1Var == null) {
                    gf1Var = new gf1();
                    this.b = gf1Var;
                    gf1Var.k = false;
                    gf1Var.m = 2.0f;
                }
                gf1Var.f = getMeasuredWidth();
                RectF rectF = ol.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((gf1) this.b).a(ol.M(22.0f), canvas, rectF, null);
                invalidate();
                break;
            case 7:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(getCurrentTextColor());
                RectF rectF2 = ol.P;
                rectF2.set(ol.M(1.0f), ol.M(1.0f), getMeasuredWidth() - ol.M(1.0f), getMeasuredHeight() - ol.M(1.0f));
                canvas.drawRoundRect(rectF2, ol.M(4.0f), ol.M(4.0f), paint);
                break;
            case 10:
                lxc lxcVar = (lxc) this.b;
                float e = lxcVar.h0.e(false, lxcVar.f0);
                TextPaint paint2 = getPaint();
                Objects.requireNonNull(paint2);
                lxcVar.c(e, new dd1(paint2, (byte) 2), new jmc(this, canvas, (byte) 20));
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
                    ((qqc) this.b).y();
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
                ky0 ky0Var = (ky0) this.b;
                if (ky0Var.Q) {
                    int measuredHeight = getMeasuredHeight();
                    ViewGroup viewGroup = ky0Var.N;
                    if (viewGroup != null) {
                        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).topMargin = measuredHeight;
                        break;
                    } else if (ky0Var.b != null) {
                        for (int i3 = 1; i3 < ky0Var.b.getChildCount(); i3++) {
                            View childAt = ky0Var.b.getChildAt(i3);
                            if (childAt instanceof ey0) {
                                ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin = measuredHeight;
                                measuredHeight = ol.M(48.0f) + measuredHeight;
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
                if (pf6.a0) {
                    ((m9c) this.b).b.setPivotX(getMeasuredWidth());
                    break;
                }
                break;
            case 11:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round(getMeasuredHeight() * ((k0d) this.b).Y));
                break;
            case 12:
                super.onMeasure(i, i2);
                ((z3d) this.b).c.setPivotY(getMeasuredHeight() / 2.0f);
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
                if (Math.abs(((fe5) this.b).O.getAlpha() - 1.0f) <= 0.001f) {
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
                ((w22) this.b).E(true);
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
    public cy0(Activity activity, Paint paint) {
        super(activity);
        this.a = (byte) 7;
        this.b = paint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cy0(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
