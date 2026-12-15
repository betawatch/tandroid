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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bib extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bib(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new e61(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fib fibVar = (fib) obj;
                if (fibVar.E <= 0.0f || fibVar.s == null) {
                    canvas2 = canvas;
                } else {
                    fibVar.w.reset();
                    float width = getWidth() / fibVar.n.getWidth();
                    fibVar.w.postScale(width, width);
                    fibVar.r.setLocalMatrix(fibVar.w);
                    fibVar.s.setAlpha((int) (fibVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), fibVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                uob uobVar = (uob) obj;
                uobVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = uobVar.g0.c;
                float f2 = uobVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = uobVar.e.getTranslationX() + (f2 - f3) + uobVar.e.getPaddingLeft();
                float paddingTop = uobVar.e.getPaddingTop() + uobVar.e.getTop();
                float min = Math.min(uobVar.e.getTranslationX() + f2 + f3 + uobVar.e.getPaddingLeft(), uobVar.getWidth() - uobVar.d.getPaddingRight());
                float bottom = uobVar.e.getBottom();
                float e = uobVar.U.e(false, uobVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    vxb.z4.setBounds(i, (int) paddingTop, bm.M(32.0f) + i, (int) bottom);
                    vxb.z4.setAlpha((int) (e * 255.0f));
                    vxb.z4.draw(canvas);
                }
                float e2 = uobVar.V.e(false, uobVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    vxb.y4.setBounds(i2 - bm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    vxb.y4.setAlpha((int) (e2 * 255.0f));
                    vxb.y4.draw(canvas);
                }
                canvas.restore();
                if (uobVar.S.c < 1.0f) {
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
                ((fib) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((e61) this.b).a(0.03f);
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
        dr5 dr5Var;
        dr5 dr5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                p0c p0cVar = (p0c) obj;
                aVar = ((e) p0cVar).actionBar;
                if (view == aVar) {
                    dr5Var = ((e) p0cVar).parentLayout;
                    if (dr5Var != null) {
                        dr5Var2 = ((e) p0cVar).parentLayout;
                        aVar2 = ((e) p0cVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) p0cVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) dr5Var2).n(canvas, ov7.d4, i);
                    }
                }
                return drawChild;
            case 4:
                s9c s9cVar = (s9c) obj;
                if (view == s9cVar.b1 && s9cVar.isInPreviewMode()) {
                    ((ActionBarLayout) s9cVar.getParentLayout()).n(canvas, (int) (s9cVar.X * 255.0f), (int) (s9cVar.b1.getY() + s9cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((f1d) obj).a || view.getTag() == f1d.o0) {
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
                ikc ikcVar = (ikc) this.b;
                int translationY = (int) ((ikcVar.m1 - ikcVar.r0) - getTranslationY());
                Drawable drawable = ikcVar.h1;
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
                ikc ikcVar = (ikc) obj;
                if (motionEvent.getAction() != 0 || ikcVar.m1 == 0 || motionEvent.getY() >= ikcVar.m1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                ikcVar.dismiss();
                return true;
            case 8:
                return ((f1d) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        sw5 sw5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                uob uobVar = (uob) obj;
                setPadding(uobVar.n, uobVar.h == 0 ? bm.M(8.0f) : bm.M(6.66f), uobVar.n, uobVar.h == 0 ? bm.M(6.66f) : bm.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                p0c p0cVar = (p0c) obj;
                aVar = ((e) p0cVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) p0cVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) p0cVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) p0cVar.p0.getLayoutParams()).topMargin = measuredHeight;
                p0cVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(p0cVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                mhc mhcVar = (mhc) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mhcVar.b.getLayoutParams();
                int M = bm.M(16.0f);
                sw5Var = ((e) mhcVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + sw5Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((ikc) this.b).I && super.onTouchEvent(motionEvent);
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
                    ((r4d) this.b).l0(true);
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
                ((e61) this.b).c(z);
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
                nlb nlbVar = (nlb) obj;
                if (getTranslationY() != f && nlbVar.d1 != null) {
                    super.setTranslationY(f);
                    nlbVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((ikc) obj).z0();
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
                uob uobVar = (uob) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (uobVar.e != null) {
                        for (int i2 = 0; i2 < uobVar.e.getChildCount(); i2++) {
                            rob robVar = uobVar.e;
                            if (z2) {
                                tob tobVar = (tob) robVar.getChildAt(i2);
                                Drawable drawable = tobVar.b;
                                if (drawable instanceof qm) {
                                    ((qm) drawable).b(tobVar);
                                }
                                tobVar.c = true;
                            } else {
                                tob tobVar2 = (tob) robVar.getChildAt(i2);
                                Drawable drawable2 = tobVar2.b;
                                if (drawable2 instanceof qm) {
                                    ((qm) drawable2).o(tobVar2);
                                }
                                tobVar2.c = false;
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
    public /* synthetic */ bib(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
