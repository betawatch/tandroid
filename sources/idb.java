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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class idb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public idb(Activity activity) {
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
                mdb mdbVar = (mdb) obj;
                if (mdbVar.E <= 0.0f || mdbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    mdbVar.w.reset();
                    float width = getWidth() / mdbVar.n.getWidth();
                    mdbVar.w.postScale(width, width);
                    mdbVar.r.setLocalMatrix(mdbVar.w);
                    mdbVar.s.setAlpha((int) (mdbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), mdbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                dkb dkbVar = (dkb) obj;
                dkbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = dkbVar.g0.c;
                float f2 = dkbVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = dkbVar.e.getTranslationX() + (f2 - f3) + dkbVar.e.getPaddingLeft();
                float paddingTop = dkbVar.e.getPaddingTop() + dkbVar.e.getTop();
                float min = Math.min(dkbVar.e.getTranslationX() + f2 + f3 + dkbVar.e.getPaddingLeft(), dkbVar.getWidth() - dkbVar.d.getPaddingRight());
                float bottom = dkbVar.e.getBottom();
                float e = dkbVar.U.e(false, dkbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    etb.F4.setBounds(i, (int) paddingTop, gl.M(32.0f) + i, (int) bottom);
                    etb.F4.setAlpha((int) (e * 255.0f));
                    etb.F4.draw(canvas);
                }
                float e2 = dkbVar.V.e(false, dkbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    etb.E4.setBounds(i2 - gl.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    etb.E4.setAlpha((int) (e2 * 255.0f));
                    etb.E4.draw(canvas);
                }
                canvas.restore();
                if (dkbVar.S.c < 1.0f) {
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
                ((mdb) this.b).onBackPressed();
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
        wn5 wn5Var;
        wn5 wn5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                uvb uvbVar = (uvb) obj;
                aVar = ((e) uvbVar).actionBar;
                if (view == aVar) {
                    wn5Var = ((e) uvbVar).parentLayout;
                    if (wn5Var != null) {
                        wn5Var2 = ((e) uvbVar).parentLayout;
                        aVar2 = ((e) uvbVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) uvbVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) wn5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                y4c y4cVar = (y4c) obj;
                if (view == y4cVar.b1 && y4cVar.isInPreviewMode()) {
                    ((ActionBarLayout) y4cVar.getParentLayout()).n(canvas, (int) (y4cVar.X * 255.0f), (int) (y4cVar.b1.getY() + y4cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((jwc) obj).a || view.getTag() == jwc.o0) {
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
                ofc ofcVar = (ofc) this.b;
                int translationY = (int) ((ofcVar.m1 - ofcVar.r0) - getTranslationY());
                Drawable drawable = ofcVar.h1;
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
                ofc ofcVar = (ofc) obj;
                if (motionEvent.getAction() != 0 || ofcVar.m1 == 0 || motionEvent.getY() >= ofcVar.m1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                ofcVar.dismiss();
                return true;
            case 8:
                return ((jwc) obj).a || super.onInterceptTouchEvent(motionEvent);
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
                dkb dkbVar = (dkb) obj;
                setPadding(dkbVar.n, dkbVar.h == 0 ? gl.M(8.0f) : gl.M(6.66f), dkbVar.n, dkbVar.h == 0 ? gl.M(6.66f) : gl.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                uvb uvbVar = (uvb) obj;
                aVar = ((e) uvbVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) uvbVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) uvbVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) uvbVar.p0.getLayoutParams()).topMargin = measuredHeight;
                uvbVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(uvbVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((ucc) obj).M.getLayoutParams()).topMargin = gl.M(16.0f) + gl.m;
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((ofc) this.b).I && super.onTouchEvent(motionEvent);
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
                    ((xzc) this.b).k0(true);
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
                vgb vgbVar = (vgb) obj;
                if (getTranslationY() != f && vgbVar.d1 != null) {
                    super.setTranslationY(f);
                    vgbVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((ofc) obj).z0();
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
                dkb dkbVar = (dkb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (dkbVar.e != null) {
                        for (int i2 = 0; i2 < dkbVar.e.getChildCount(); i2++) {
                            akb akbVar = dkbVar.e;
                            if (z2) {
                                ckb ckbVar = (ckb) akbVar.getChildAt(i2);
                                Drawable drawable = ckbVar.b;
                                if (drawable instanceof vl) {
                                    ((vl) drawable).b(ckbVar);
                                }
                                ckbVar.c = true;
                            } else {
                                ckb ckbVar2 = (ckb) akbVar.getChildAt(i2);
                                Drawable drawable2 = ckbVar2.b;
                                if (drawable2 instanceof vl) {
                                    ((vl) drawable2).o(ckbVar2);
                                }
                                ckbVar2.c = false;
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
    public /* synthetic */ idb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
