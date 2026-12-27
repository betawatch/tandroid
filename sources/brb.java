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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class brb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public brb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new o71(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                frb frbVar = (frb) obj;
                if (frbVar.H <= 0.0f || frbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    frbVar.w.reset();
                    float width = getWidth() / frbVar.n.getWidth();
                    frbVar.w.postScale(width, width);
                    frbVar.r.setLocalMatrix(frbVar.w);
                    frbVar.s.setAlpha((int) (frbVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), frbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                vxb vxbVar = (vxb) obj;
                vxbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = vxbVar.j0.c;
                float f2 = vxbVar.i0.c;
                float f3 = f / 2.0f;
                float translationX = vxbVar.e.getTranslationX() + (f2 - f3) + vxbVar.e.getPaddingLeft();
                float paddingTop = vxbVar.e.getPaddingTop() + vxbVar.e.getTop();
                float min = Math.min(vxbVar.e.getTranslationX() + f2 + f3 + vxbVar.e.getPaddingLeft(), vxbVar.getWidth() - vxbVar.d.getPaddingRight());
                float bottom = vxbVar.e.getBottom();
                float f4 = vxbVar.a0.f(false, vxbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (f4 > 0.0f) {
                    int i = (int) translationX;
                    fqd.z4.setBounds(i, (int) paddingTop, an.M(32.0f) + i, (int) bottom);
                    fqd.z4.setAlpha((int) (f4 * 255.0f));
                    fqd.z4.draw(canvas);
                }
                float f5 = vxbVar.b0.f(false, vxbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (f5 > 0.0f) {
                    int i2 = (int) min;
                    fqd.y4.setBounds(i2 - an.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    fqd.y4.setAlpha((int) (f5 * 255.0f));
                    fqd.y4.draw(canvas);
                }
                canvas.restore();
                if (vxbVar.V.c < 1.0f) {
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
                ((frb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((o71) this.b).a(0.03f);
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
        ww5 ww5Var;
        ww5 ww5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                atd atdVar = (atd) obj;
                aVar = ((e) atdVar).actionBar;
                if (view == aVar) {
                    ww5Var = ((e) atdVar).parentLayout;
                    if (ww5Var != null) {
                        ww5Var2 = ((e) atdVar).parentLayout;
                        aVar2 = ((e) atdVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) atdVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) ww5Var2).o(canvas, q28.d4, i);
                    }
                }
                return drawChild;
            case 4:
                h2e h2eVar = (h2e) obj;
                if (view == h2eVar.e1 && h2eVar.isInPreviewMode()) {
                    ((ActionBarLayout) h2eVar.getParentLayout()).o(canvas, (int) (h2eVar.a0 * 255.0f), (int) (h2eVar.e1.getY() + h2eVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((hwe) obj).a || view.getTag() == hwe.r0) {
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
                mde mdeVar = (mde) this.b;
                int translationY = (int) ((mdeVar.p1 - mdeVar.u0) - getTranslationY());
                Drawable drawable = mdeVar.k1;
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
                mde mdeVar = (mde) obj;
                if (motionEvent.getAction() != 0 || mdeVar.p1 == 0 || motionEvent.getY() >= mdeVar.p1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                mdeVar.dismiss();
                return true;
            case 8:
                return ((hwe) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        r26 r26Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                vxb vxbVar = (vxb) obj;
                setPadding(vxbVar.n, vxbVar.h == 0 ? an.M(8.0f) : an.M(6.66f), vxbVar.n, vxbVar.h == 0 ? an.M(6.66f) : an.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                atd atdVar = (atd) obj;
                aVar = ((e) atdVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) atdVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) atdVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) atdVar.s0.getLayoutParams()).topMargin = measuredHeight;
                atdVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(atdVar.u0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                mae maeVar = (mae) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) maeVar.b.getLayoutParams();
                int M = an.M(16.0f);
                r26Var = ((e) maeVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + r26Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((mde) this.b).L && super.onTouchEvent(motionEvent);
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
                    ((vze) this.b).s0(true);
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
                ((o71) this.b).c(z);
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
                nub nubVar = (nub) obj;
                if (getTranslationY() != f && nubVar.g1 != null) {
                    super.setTranslationY(f);
                    nubVar.g1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((mde) obj).A0();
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
                vxb vxbVar = (vxb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (vxbVar.e != null) {
                        for (int i2 = 0; i2 < vxbVar.e.getChildCount(); i2++) {
                            sxb sxbVar = vxbVar.e;
                            if (z2) {
                                uxb uxbVar = (uxb) sxbVar.getChildAt(i2);
                                Drawable drawable = uxbVar.b;
                                if (drawable instanceof pn) {
                                    ((pn) drawable).b(uxbVar);
                                }
                                uxbVar.c = true;
                            } else {
                                uxb uxbVar2 = (uxb) sxbVar.getChildAt(i2);
                                Drawable drawable2 = uxbVar2.b;
                                if (drawable2 instanceof pn) {
                                    ((pn) drawable2).o(uxbVar2);
                                }
                                uxbVar2.c = false;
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
    public /* synthetic */ brb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
