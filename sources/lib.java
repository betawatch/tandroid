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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lib extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lib(Activity activity) {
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
                pib pibVar = (pib) obj;
                if (pibVar.E <= 0.0f || pibVar.s == null) {
                    canvas2 = canvas;
                } else {
                    pibVar.w.reset();
                    float width = getWidth() / pibVar.n.getWidth();
                    pibVar.w.postScale(width, width);
                    pibVar.r.setLocalMatrix(pibVar.w);
                    pibVar.s.setAlpha((int) (pibVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), pibVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                fpb fpbVar = (fpb) obj;
                fpbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = fpbVar.g0.c;
                float f2 = fpbVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = fpbVar.e.getTranslationX() + (f2 - f3) + fpbVar.e.getPaddingLeft();
                float paddingTop = fpbVar.e.getPaddingTop() + fpbVar.e.getTop();
                float min = Math.min(fpbVar.e.getTranslationX() + f2 + f3 + fpbVar.e.getPaddingLeft(), fpbVar.getWidth() - fpbVar.d.getPaddingRight());
                float bottom = fpbVar.e.getBottom();
                float e = fpbVar.U.e(false, fpbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    eyb.z4.setBounds(i, (int) paddingTop, bm.M(32.0f) + i, (int) bottom);
                    eyb.z4.setAlpha((int) (e * 255.0f));
                    eyb.z4.draw(canvas);
                }
                float e2 = fpbVar.V.e(false, fpbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    eyb.y4.setBounds(i2 - bm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    eyb.y4.setAlpha((int) (e2 * 255.0f));
                    eyb.y4.draw(canvas);
                }
                canvas.restore();
                if (fpbVar.S.c < 1.0f) {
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
                ((pib) this.b).onBackPressed();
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
        gr5 gr5Var;
        gr5 gr5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                y0c y0cVar = (y0c) obj;
                aVar = ((e) y0cVar).actionBar;
                if (view == aVar) {
                    gr5Var = ((e) y0cVar).parentLayout;
                    if (gr5Var != null) {
                        gr5Var2 = ((e) y0cVar).parentLayout;
                        aVar2 = ((e) y0cVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) y0cVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) gr5Var2).n(canvas, sv7.d4, i);
                    }
                }
                return drawChild;
            case 4:
                bac bacVar = (bac) obj;
                if (view == bacVar.b1 && bacVar.isInPreviewMode()) {
                    ((ActionBarLayout) bacVar.getParentLayout()).n(canvas, (int) (bacVar.X * 255.0f), (int) (bacVar.b1.getY() + bacVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((q1d) obj).a || view.getTag() == q1d.o0) {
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
                rkc rkcVar = (rkc) this.b;
                int translationY = (int) ((rkcVar.m1 - rkcVar.r0) - getTranslationY());
                Drawable drawable = rkcVar.h1;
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
                rkc rkcVar = (rkc) obj;
                if (motionEvent.getAction() != 0 || rkcVar.m1 == 0 || motionEvent.getY() >= rkcVar.m1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                rkcVar.dismiss();
                return true;
            case 8:
                return ((q1d) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        vw5 vw5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                fpb fpbVar = (fpb) obj;
                setPadding(fpbVar.n, fpbVar.h == 0 ? bm.M(8.0f) : bm.M(6.66f), fpbVar.n, fpbVar.h == 0 ? bm.M(6.66f) : bm.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                y0c y0cVar = (y0c) obj;
                aVar = ((e) y0cVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) y0cVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) y0cVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) y0cVar.p0.getLayoutParams()).topMargin = measuredHeight;
                y0cVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(y0cVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                vhc vhcVar = (vhc) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vhcVar.b.getLayoutParams();
                int M = bm.M(16.0f);
                vw5Var = ((e) vhcVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + vw5Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((rkc) this.b).I && super.onTouchEvent(motionEvent);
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
                    ((d5d) this.b).l0(true);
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
                xlb xlbVar = (xlb) obj;
                if (getTranslationY() != f && xlbVar.d1 != null) {
                    super.setTranslationY(f);
                    xlbVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((rkc) obj).z0();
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
                fpb fpbVar = (fpb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (fpbVar.e != null) {
                        for (int i2 = 0; i2 < fpbVar.e.getChildCount(); i2++) {
                            cpb cpbVar = fpbVar.e;
                            if (z2) {
                                epb epbVar = (epb) cpbVar.getChildAt(i2);
                                Drawable drawable = epbVar.b;
                                if (drawable instanceof qm) {
                                    ((qm) drawable).b(epbVar);
                                }
                                epbVar.c = true;
                            } else {
                                epb epbVar2 = (epb) cpbVar.getChildAt(i2);
                                Drawable drawable2 = epbVar2.b;
                                if (drawable2 instanceof qm) {
                                    ((qm) drawable2).o(epbVar2);
                                }
                                epbVar2.c = false;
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
    public /* synthetic */ lib(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
