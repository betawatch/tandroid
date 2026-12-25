// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class irb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public irb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new t71(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mrb mrbVar = (mrb) obj;
                if (mrbVar.H <= 0.0f || mrbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    mrbVar.w.reset();
                    float width = getWidth() / mrbVar.n.getWidth();
                    mrbVar.w.postScale(width, width);
                    mrbVar.r.setLocalMatrix(mrbVar.w);
                    mrbVar.s.setAlpha((int) (mrbVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), mrbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                cyb cybVar = (cyb) obj;
                cybVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = cybVar.j0.c;
                float f2 = cybVar.i0.c;
                float f3 = f / 2.0f;
                float translationX = cybVar.e.getTranslationX() + (f2 - f3) + cybVar.e.getPaddingLeft();
                float paddingTop = cybVar.e.getPaddingTop() + cybVar.e.getTop();
                float min = Math.min(cybVar.e.getTranslationX() + f2 + f3 + cybVar.e.getPaddingLeft(), cybVar.getWidth() - cybVar.d.getPaddingRight());
                float bottom = cybVar.e.getBottom();
                float f4 = cybVar.a0.f(false, cybVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (f4 > 0.0f) {
                    int i = (int) translationX;
                    d7c.z4.setBounds(i, (int) paddingTop, cn.M(32.0f) + i, (int) bottom);
                    d7c.z4.setAlpha((int) (f4 * 255.0f));
                    d7c.z4.draw(canvas);
                }
                float f5 = cybVar.b0.f(false, cybVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (f5 > 0.0f) {
                    int i2 = (int) min;
                    d7c.y4.setBounds(i2 - cn.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    d7c.y4.setAlpha((int) (f5 * 255.0f));
                    d7c.y4.draw(canvas);
                }
                canvas.restore();
                if (cybVar.V.c < 1.0f) {
                    canvas.restore();
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((mrb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((t71) this.b).a(0.03f);
                canvas.save();
                canvas.scale(a, a, getWidth() / 2.0f, getHeight() / 2.0f);
                super.draw(canvas);
                canvas.restore();
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        dx5 dx5Var;
        dx5 dx5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                y9c y9cVar = (y9c) obj;
                aVar = ((e) y9cVar).actionBar;
                if (view == aVar) {
                    dx5Var = ((e) y9cVar).parentLayout;
                    if (dx5Var != null) {
                        dx5Var2 = ((e) y9cVar).parentLayout;
                        aVar2 = ((e) y9cVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) y9cVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) dx5Var2).o(canvas, v28.d4, i);
                    }
                }
                return drawChild;
            case 4:
                gjc gjcVar = (gjc) obj;
                if (view == gjcVar.e1 && gjcVar.isInPreviewMode()) {
                    ((ActionBarLayout) gjcVar.getParentLayout()).o(canvas, (int) (gjcVar.a0 * 255.0f), (int) (gjcVar.e1.getY() + gjcVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((edd) obj).a || view.getTag() == edd.r0) {
                    return super.drawChild(canvas, view, j);
                }
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 7:
                kuc kucVar = (kuc) this.b;
                int translationY = (int) ((kucVar.p1 - kucVar.u0) - getTranslationY());
                Drawable drawable = kucVar.k1;
                drawable.setBounds(0, translationY, getMeasuredWidth(), getMeasuredHeight());
                drawable.draw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                kuc kucVar = (kuc) obj;
                if (motionEvent.getAction() != 0 || kucVar.p1 == 0 || motionEvent.getY() >= kucVar.p1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                kucVar.dismiss();
                return true;
            case 8:
                return ((edd) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        x26 x26Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                cyb cybVar = (cyb) obj;
                setPadding(cybVar.n, cybVar.h == 0 ? cn.M(8.0f) : cn.M(6.66f), cybVar.n, cybVar.h == 0 ? cn.M(6.66f) : cn.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                y9c y9cVar = (y9c) obj;
                aVar = ((e) y9cVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) y9cVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) y9cVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) y9cVar.s0.getLayoutParams()).topMargin = measuredHeight;
                y9cVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(y9cVar.u0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                lrc lrcVar = (lrc) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lrcVar.b.getLayoutParams();
                int M = cn.M(16.0f);
                x26Var = ((e) lrcVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + x26Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((kuc) this.b).L && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        switch (this.a) {
            case 9:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((tgd) this.b).r0(true);
                    break;
                }
                break;
            default:
                super.onWindowFocusChanged(z);
                break;
        }
    }

    @Override // android.view.View
    public final void setPressed(boolean z) {
        switch (this.a) {
            case 5:
                super.setPressed(z);
                ((t71) this.b).c(z);
                break;
            default:
                super.setPressed(z);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                uub uubVar = (uub) obj;
                if (getTranslationY() != f && uubVar.g1 != null) {
                    super.setTranslationY(f);
                    uubVar.g1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((kuc) obj).A0();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 2:
                cyb cybVar = (cyb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (cybVar.e != null) {
                        for (int i2 = 0; i2 < cybVar.e.getChildCount(); i2++) {
                            zxb zxbVar = cybVar.e;
                            if (z2) {
                                byb bybVar = (byb) zxbVar.getChildAt(i2);
                                Drawable drawable = bybVar.b;
                                if (drawable instanceof rn) {
                                    ((rn) drawable).b(bybVar);
                                }
                                bybVar.c = true;
                            } else {
                                byb bybVar2 = (byb) zxbVar.getChildAt(i2);
                                Drawable drawable2 = bybVar2.b;
                                if (drawable2 instanceof rn) {
                                    ((rn) drawable2).o(bybVar2);
                                }
                                bybVar2.c = false;
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ irb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
