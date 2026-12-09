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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rcb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rcb(Activity activity) {
        super(activity);
        this.a = (byte) 6;
        this.b = new e61(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                xgb xgbVar = (xgb) obj;
                if (xgbVar.E <= 0.0f || xgbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    xgbVar.w.reset();
                    float width = getWidth() / xgbVar.n.getWidth();
                    xgbVar.w.postScale(width, width);
                    xgbVar.r.setLocalMatrix(xgbVar.w);
                    xgbVar.s.setAlpha((int) (xgbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), xgbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 2:
            default:
                super.dispatchDraw(canvas);
                break;
            case 3:
                nnb nnbVar = (nnb) obj;
                nnbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = nnbVar.g0.c;
                float f2 = nnbVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = nnbVar.e.getTranslationX() + (f2 - f3) + nnbVar.e.getPaddingLeft();
                float paddingTop = nnbVar.e.getPaddingTop() + nnbVar.e.getTop();
                float min = Math.min(nnbVar.e.getTranslationX() + f2 + f3 + nnbVar.e.getPaddingLeft(), nnbVar.getWidth() - nnbVar.d.getPaddingRight());
                float bottom = nnbVar.e.getBottom();
                float e = nnbVar.U.e(false, nnbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    nwb.F4.setBounds(i, (int) paddingTop, bm.M(32.0f) + i, (int) bottom);
                    nwb.F4.setAlpha((int) (e * 255.0f));
                    nwb.F4.draw(canvas);
                }
                float e2 = nnbVar.V.e(false, nnbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    nwb.E4.setBounds(i2 - bm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    nwb.E4.setAlpha((int) (e2 * 255.0f));
                    nwb.E4.draw(canvas);
                }
                canvas.restore();
                if (nnbVar.S.c < 1.0f) {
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
            case 1:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((xgb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 6:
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
        jq5 jq5Var;
        jq5 jq5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 4:
                boolean drawChild = super.drawChild(canvas, view, j);
                dzb dzbVar = (dzb) obj;
                aVar = ((e) dzbVar).actionBar;
                if (view == aVar) {
                    jq5Var = ((e) dzbVar).parentLayout;
                    if (jq5Var != null) {
                        jq5Var2 = ((e) dzbVar).parentLayout;
                        aVar2 = ((e) dzbVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) dzbVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) jq5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 5:
                f8c f8cVar = (f8c) obj;
                if (view == f8cVar.b1 && f8cVar.isInPreviewMode()) {
                    ((ActionBarLayout) f8cVar.getParentLayout()).n(canvas, (int) (f8cVar.X * 255.0f), (int) (f8cVar.b1.getY() + f8cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 9:
                if (!((vzc) obj).a || view.getTag() == vzc.o0) {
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
            case 8:
                zic zicVar = (zic) this.b;
                int translationY = (int) ((zicVar.m1 - zicVar.r0) - getTranslationY());
                Drawable drawable = zicVar.h1;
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
            case 8:
                zic zicVar = (zic) obj;
                if (motionEvent.getAction() != 0 || zicVar.m1 == 0 || motionEvent.getY() >= zicVar.m1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                zicVar.dismiss();
                return true;
            case 9:
                return ((vzc) obj).a || super.onInterceptTouchEvent(motionEvent);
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
            case 3:
                nnb nnbVar = (nnb) obj;
                setPadding(nnbVar.n, nnbVar.h == 0 ? bm.M(8.0f) : bm.M(6.66f), nnbVar.n, nnbVar.h == 0 ? bm.M(6.66f) : bm.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 4:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                dzb dzbVar = (dzb) obj;
                aVar = ((e) dzbVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) dzbVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) dzbVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) dzbVar.p0.getLayoutParams()).topMargin = measuredHeight;
                dzbVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(dzbVar.r0, i, 0, i2, 0);
                break;
            case 5:
            case 6:
            default:
                super.onMeasure(i, i2);
                break;
            case 7:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((fgc) obj).M.getLayoutParams()).topMargin = bm.M(16.0f) + bm.m;
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 8:
                return !((zic) this.b).I && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        switch (this.a) {
            case 10:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((i3d) this.b).k0(true);
                    break;
                }
                break;
            default:
                super.onWindowFocusChanged(z);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!((fdb) this.b).W1) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // android.view.View
    public final void setPressed(boolean z) {
        switch (this.a) {
            case 6:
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
            case 2:
                gkb gkbVar = (gkb) obj;
                if (getTranslationY() != f && gkbVar.d1 != null) {
                    super.setTranslationY(f);
                    gkbVar.d1.y();
                    break;
                }
                break;
            case 8:
                super.setTranslationY(f);
                ((zic) obj).z0();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                nnb nnbVar = (nnb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (nnbVar.e != null) {
                        for (int i2 = 0; i2 < nnbVar.e.getChildCount(); i2++) {
                            knb knbVar = nnbVar.e;
                            if (z2) {
                                mnb mnbVar = (mnb) knbVar.getChildAt(i2);
                                Drawable drawable = mnbVar.b;
                                if (drawable instanceof qm) {
                                    ((qm) drawable).b(mnbVar);
                                }
                                mnbVar.c = true;
                            } else {
                                mnb mnbVar2 = (mnb) knbVar.getChildAt(i2);
                                Drawable drawable2 = mnbVar2.b;
                                if (drawable2 instanceof qm) {
                                    ((qm) drawable2).o(mnbVar2);
                                }
                                mnbVar2.c = false;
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
    public /* synthetic */ rcb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
