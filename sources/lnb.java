// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class lnb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lnb(Activity activity) {
        super(activity);
        this.a = (byte) 4;
        this.b = new b61(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                nrb nrbVar = (nrb) this.b;
                nrbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = nrbVar.g0.c;
                float f2 = nrbVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = nrbVar.e.getTranslationX() + (f2 - f3) + nrbVar.e.getPaddingLeft();
                float paddingTop = nrbVar.e.getPaddingTop() + nrbVar.e.getTop();
                float min = Math.min(nrbVar.e.getTranslationX() + f2 + f3 + nrbVar.e.getPaddingLeft(), nrbVar.getWidth() - nrbVar.d.getPaddingRight());
                float bottom = nrbVar.e.getBottom();
                float f4 = nrbVar.U.f(false, nrbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (f4 > 0.0f) {
                    int i = (int) translationX;
                    p0c.z4.setBounds(i, (int) paddingTop, bm.M(32.0f) + i, (int) bottom);
                    p0c.z4.setAlpha((int) (f4 * 255.0f));
                    p0c.z4.draw(canvas);
                }
                float f5 = nrbVar.V.f(false, nrbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (f5 > 0.0f) {
                    int i2 = (int) min;
                    p0c.y4.setBounds(i2 - bm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    p0c.y4.setAlpha((int) (f5 * 255.0f));
                    p0c.y4.draw(canvas);
                }
                canvas.restore();
                if (nrbVar.S.c < 1.0f) {
                    canvas.restore();
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 4:
                float a = ((b61) this.b).a(0.03f);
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
        tr5 tr5Var;
        tr5 tr5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 2:
                boolean drawChild = super.drawChild(canvas, view, j);
                k3c k3cVar = (k3c) obj;
                aVar = ((e) k3cVar).actionBar;
                if (view == aVar) {
                    tr5Var = ((e) k3cVar).parentLayout;
                    if (tr5Var != null) {
                        tr5Var2 = ((e) k3cVar).parentLayout;
                        aVar2 = ((e) k3cVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) k3cVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) tr5Var2).n(canvas, xw7.d4, i);
                    }
                }
                return drawChild;
            case 3:
                scc sccVar = (scc) obj;
                if (view == sccVar.b1 && sccVar.isInPreviewMode()) {
                    ((ActionBarLayout) sccVar.getParentLayout()).n(canvas, (int) (sccVar.X * 255.0f), (int) (sccVar.b1.getY() + sccVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 7:
                if (!((y4d) obj).a || view.getTag() == y4d.o0) {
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
            case 6:
                lnc lncVar = (lnc) this.b;
                int translationY = (int) ((lncVar.m1 - lncVar.r0) - getTranslationY());
                Drawable drawable = lncVar.h1;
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
            case 6:
                lnc lncVar = (lnc) obj;
                if (motionEvent.getAction() != 0 || lncVar.m1 == 0 || motionEvent.getY() >= lncVar.m1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                lncVar.dismiss();
                return true;
            case 7:
                return ((y4d) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        hx5 hx5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                nrb nrbVar = (nrb) obj;
                setPadding(nrbVar.n, nrbVar.h == 0 ? bm.M(8.0f) : bm.M(6.66f), nrbVar.n, nrbVar.h == 0 ? bm.M(6.66f) : bm.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                k3c k3cVar = (k3c) obj;
                aVar = ((e) k3cVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) k3cVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) k3cVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) k3cVar.p0.getLayoutParams()).topMargin = measuredHeight;
                k3cVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(k3cVar.r0, i, 0, i2, 0);
                break;
            case 3:
            case 4:
            default:
                super.onMeasure(i, i2);
                break;
            case 5:
                lkc lkcVar = (lkc) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lkcVar.b.getLayoutParams();
                int M = bm.M(16.0f);
                hx5Var = ((e) lkcVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + hx5Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 6:
                return !((lnc) this.b).I && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        switch (this.a) {
            case 8:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((m8d) this.b).k0(true);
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
            case 4:
                super.setPressed(z);
                ((b61) this.b).c(z);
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
            case 0:
                xnb xnbVar = (xnb) obj;
                if (getTranslationY() != f && xnbVar.d1 != null) {
                    super.setTranslationY(f);
                    xnbVar.d1.y();
                    break;
                }
                break;
            case 6:
                super.setTranslationY(f);
                ((lnc) obj).A0();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 1:
                nrb nrbVar = (nrb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (nrbVar.e != null) {
                        for (int i2 = 0; i2 < nrbVar.e.getChildCount(); i2++) {
                            krb krbVar = nrbVar.e;
                            if (z2) {
                                mrb mrbVar = (mrb) krbVar.getChildAt(i2);
                                Drawable drawable = mrbVar.b;
                                if (drawable instanceof qm) {
                                    ((qm) drawable).b(mrbVar);
                                }
                                mrbVar.c = true;
                            } else {
                                mrb mrbVar2 = (mrb) krbVar.getChildAt(i2);
                                Drawable drawable2 = mrbVar2.b;
                                if (drawable2 instanceof qm) {
                                    ((qm) drawable2).o(mrbVar2);
                                }
                                mrbVar2.c = false;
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
    public /* synthetic */ lnb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
