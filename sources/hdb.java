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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hdb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hdb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new h51(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ldb ldbVar = (ldb) obj;
                if (ldbVar.E <= 0.0f || ldbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    ldbVar.w.reset();
                    float width = getWidth() / ldbVar.n.getWidth();
                    ldbVar.w.postScale(width, width);
                    ldbVar.r.setLocalMatrix(ldbVar.w);
                    ldbVar.s.setAlpha((int) (ldbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ldbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                ckb ckbVar = (ckb) obj;
                ckbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = ckbVar.g0.c;
                float f2 = ckbVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = ckbVar.e.getTranslationX() + (f2 - f3) + ckbVar.e.getPaddingLeft();
                float paddingTop = ckbVar.e.getPaddingTop() + ckbVar.e.getTop();
                float min = Math.min(ckbVar.e.getTranslationX() + f2 + f3 + ckbVar.e.getPaddingLeft(), ckbVar.getWidth() - ckbVar.d.getPaddingRight());
                float bottom = ckbVar.e.getBottom();
                float e = ckbVar.U.e(false, ckbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    ctb.F4.setBounds(i, (int) paddingTop, gl.M(32.0f) + i, (int) bottom);
                    ctb.F4.setAlpha((int) (e * 255.0f));
                    ctb.F4.draw(canvas);
                }
                float e2 = ckbVar.V.e(false, ckbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    ctb.E4.setBounds(i2 - gl.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    ctb.E4.setAlpha((int) (e2 * 255.0f));
                    ctb.E4.draw(canvas);
                }
                canvas.restore();
                if (ckbVar.S.c < 1.0f) {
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
                ((ldb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((h51) this.b).a(0.03f);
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
        xn5 xn5Var;
        xn5 xn5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                svb svbVar = (svb) obj;
                aVar = ((e) svbVar).actionBar;
                if (view == aVar) {
                    xn5Var = ((e) svbVar).parentLayout;
                    if (xn5Var != null) {
                        xn5Var2 = ((e) svbVar).parentLayout;
                        aVar2 = ((e) svbVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) svbVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) xn5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                w4c w4cVar = (w4c) obj;
                if (view == w4cVar.b1 && w4cVar.isInPreviewMode()) {
                    ((ActionBarLayout) w4cVar.getParentLayout()).n(canvas, (int) (w4cVar.X * 255.0f), (int) (w4cVar.b1.getY() + w4cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((iwc) obj).a || view.getTag() == iwc.o0) {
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
                mfc mfcVar = (mfc) this.b;
                int translationY = (int) ((mfcVar.m1 - mfcVar.r0) - getTranslationY());
                Drawable drawable = mfcVar.h1;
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
                mfc mfcVar = (mfc) obj;
                if (motionEvent.getAction() != 0 || mfcVar.m1 == 0 || motionEvent.getY() >= mfcVar.m1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                mfcVar.dismiss();
                return true;
            case 8:
                return ((iwc) obj).a || super.onInterceptTouchEvent(motionEvent);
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
                ckb ckbVar = (ckb) obj;
                setPadding(ckbVar.n, ckbVar.h == 0 ? gl.M(8.0f) : gl.M(6.66f), ckbVar.n, ckbVar.h == 0 ? gl.M(6.66f) : gl.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                svb svbVar = (svb) obj;
                aVar = ((e) svbVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) svbVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) svbVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) svbVar.p0.getLayoutParams()).topMargin = measuredHeight;
                svbVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(svbVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((scc) obj).M.getLayoutParams()).topMargin = gl.M(16.0f) + gl.m;
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((mfc) this.b).I && super.onTouchEvent(motionEvent);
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
                    ((vzc) this.b).j0(true);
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
                ((h51) this.b).c(z);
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
                ugb ugbVar = (ugb) obj;
                if (getTranslationY() != f && ugbVar.d1 != null) {
                    super.setTranslationY(f);
                    ugbVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((mfc) obj).z0();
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
                ckb ckbVar = (ckb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (ckbVar.e != null) {
                        for (int i2 = 0; i2 < ckbVar.e.getChildCount(); i2++) {
                            zjb zjbVar = ckbVar.e;
                            if (z2) {
                                bkb bkbVar = (bkb) zjbVar.getChildAt(i2);
                                Drawable drawable = bkbVar.b;
                                if (drawable instanceof vl) {
                                    ((vl) drawable).b(bkbVar);
                                }
                                bkbVar.c = true;
                            } else {
                                bkb bkbVar2 = (bkb) zjbVar.getChildAt(i2);
                                Drawable drawable2 = bkbVar2.b;
                                if (drawable2 instanceof vl) {
                                    ((vl) drawable2).o(bkbVar2);
                                }
                                bkbVar2.c = false;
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
    public /* synthetic */ hdb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
