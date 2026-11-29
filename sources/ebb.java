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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ebb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ebb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new v51(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ibb ibbVar = (ibb) obj;
                if (ibbVar.E <= 0.0f || ibbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    ibbVar.w.reset();
                    float width = getWidth() / ibbVar.n.getWidth();
                    ibbVar.w.postScale(width, width);
                    ibbVar.r.setLocalMatrix(ibbVar.w);
                    ibbVar.s.setAlpha((int) (ibbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ibbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                aib aibVar = (aib) obj;
                aibVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = aibVar.g0.c;
                float f2 = aibVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = aibVar.e.getTranslationX() + (f2 - f3) + aibVar.e.getPaddingLeft();
                float paddingTop = aibVar.e.getPaddingTop() + aibVar.e.getTop();
                float min = Math.min(aibVar.e.getTranslationX() + f2 + f3 + aibVar.e.getPaddingLeft(), aibVar.getWidth() - aibVar.d.getPaddingRight());
                float bottom = aibVar.e.getBottom();
                float e = aibVar.U.e(false, aibVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    brb.F4.setBounds(i, (int) paddingTop, hm.L(32.0f) + i, (int) bottom);
                    brb.F4.setAlpha((int) (e * 255.0f));
                    brb.F4.draw(canvas);
                }
                float e2 = aibVar.V.e(false, aibVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    brb.E4.setBounds(i2 - hm.L(32.0f), (int) paddingTop, i2, (int) bottom);
                    brb.E4.setAlpha((int) (e2 * 255.0f));
                    brb.E4.draw(canvas);
                }
                canvas.restore();
                if (aibVar.S.c < 1.0f) {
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
                ((ibb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((v51) this.b).a(0.03f);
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
        qm5 qm5Var;
        qm5 qm5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                stb stbVar = (stb) obj;
                aVar = ((e) stbVar).actionBar;
                if (view == aVar) {
                    qm5Var = ((e) stbVar).parentLayout;
                    if (qm5Var != null) {
                        qm5Var2 = ((e) stbVar).parentLayout;
                        aVar2 = ((e) stbVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) stbVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) qm5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                u2c u2cVar = (u2c) obj;
                if (view == u2cVar.b1 && u2cVar.isInPreviewMode()) {
                    ((ActionBarLayout) u2cVar.getParentLayout()).n(canvas, (int) (u2cVar.X * 255.0f), (int) (u2cVar.b1.getY() + u2cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((euc) obj).a || view.getTag() == euc.o0) {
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
                ldc ldcVar = (ldc) this.b;
                int translationY = (int) ((ldcVar.q1 - ldcVar.t0) - getTranslationY());
                Drawable drawable = ldcVar.l1;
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
                ldc ldcVar = (ldc) obj;
                if (motionEvent.getAction() != 0 || ldcVar.q1 == 0 || motionEvent.getY() >= ldcVar.q1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                ldcVar.dismiss();
                return true;
            case 8:
                return ((euc) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                aib aibVar = (aib) obj;
                setPadding(aibVar.n, aibVar.h == 0 ? hm.L(8.0f) : hm.L(6.66f), aibVar.n, aibVar.h == 0 ? hm.L(6.66f) : hm.L(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                stb stbVar = (stb) obj;
                aVar = ((e) stbVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) stbVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) stbVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) stbVar.p0.getLayoutParams()).topMargin = measuredHeight;
                stbVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(stbVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((rac) obj).M.getLayoutParams()).topMargin = hm.L(16.0f) + hm.m;
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((ldc) this.b).J && super.onTouchEvent(motionEvent);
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
                    ((rxc) this.b).k0(true);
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
                ((v51) this.b).c(z);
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
                seb sebVar = (seb) obj;
                if (getTranslationY() != f && sebVar.d1 != null) {
                    super.setTranslationY(f);
                    sebVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((ldc) obj).F0();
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
                aib aibVar = (aib) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (aibVar.e != null) {
                        for (int i2 = 0; i2 < aibVar.e.getChildCount(); i2++) {
                            xhb xhbVar = aibVar.e;
                            if (z2) {
                                zhb zhbVar = (zhb) xhbVar.getChildAt(i2);
                                Drawable drawable = zhbVar.b;
                                if (drawable instanceof wm) {
                                    ((wm) drawable).b(zhbVar);
                                }
                                zhbVar.c = true;
                            } else {
                                zhb zhbVar2 = (zhb) xhbVar.getChildAt(i2);
                                Drawable drawable2 = zhbVar2.b;
                                if (drawable2 instanceof wm) {
                                    ((wm) drawable2).o(zhbVar2);
                                }
                                zhbVar2.c = false;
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
    public /* synthetic */ ebb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
