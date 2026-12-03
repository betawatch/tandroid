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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class aeb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aeb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new t51(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                eeb eebVar = (eeb) obj;
                if (eebVar.E <= 0.0f || eebVar.s == null) {
                    canvas2 = canvas;
                } else {
                    eebVar.w.reset();
                    float width = getWidth() / eebVar.n.getWidth();
                    eebVar.w.postScale(width, width);
                    eebVar.r.setLocalMatrix(eebVar.w);
                    eebVar.s.setAlpha((int) (eebVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), eebVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                vkb vkbVar = (vkb) obj;
                vkbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = vkbVar.g0.c;
                float f2 = vkbVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = vkbVar.e.getTranslationX() + (f2 - f3) + vkbVar.e.getPaddingLeft();
                float paddingTop = vkbVar.e.getPaddingTop() + vkbVar.e.getTop();
                float min = Math.min(vkbVar.e.getTranslationX() + f2 + f3 + vkbVar.e.getPaddingLeft(), vkbVar.getWidth() - vkbVar.d.getPaddingRight());
                float bottom = vkbVar.e.getBottom();
                float e = vkbVar.U.e(false, vkbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    wtb.F4.setBounds(i, (int) paddingTop, ol.M(32.0f) + i, (int) bottom);
                    wtb.F4.setAlpha((int) (e * 255.0f));
                    wtb.F4.draw(canvas);
                }
                float e2 = vkbVar.V.e(false, vkbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    wtb.E4.setBounds(i2 - ol.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    wtb.E4.setAlpha((int) (e2 * 255.0f));
                    wtb.E4.draw(canvas);
                }
                canvas.restore();
                if (vkbVar.S.c < 1.0f) {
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
                ((eeb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((t51) this.b).a(0.03f);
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
        qo5 qo5Var;
        qo5 qo5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                mwb mwbVar = (mwb) obj;
                aVar = ((e) mwbVar).actionBar;
                if (view == aVar) {
                    qo5Var = ((e) mwbVar).parentLayout;
                    if (qo5Var != null) {
                        qo5Var2 = ((e) mwbVar).parentLayout;
                        aVar2 = ((e) mwbVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) mwbVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) qo5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                q5c q5cVar = (q5c) obj;
                if (view == q5cVar.b1 && q5cVar.isInPreviewMode()) {
                    ((ActionBarLayout) q5cVar.getParentLayout()).n(canvas, (int) (q5cVar.X * 255.0f), (int) (q5cVar.b1.getY() + q5cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((exc) obj).a || view.getTag() == exc.o0) {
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
                igc igcVar = (igc) this.b;
                int translationY = (int) ((igcVar.m1 - igcVar.r0) - getTranslationY());
                Drawable drawable = igcVar.h1;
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
                igc igcVar = (igc) obj;
                if (motionEvent.getAction() != 0 || igcVar.m1 == 0 || motionEvent.getY() >= igcVar.m1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                igcVar.dismiss();
                return true;
            case 8:
                return ((exc) obj).a || super.onInterceptTouchEvent(motionEvent);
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
                vkb vkbVar = (vkb) obj;
                setPadding(vkbVar.n, vkbVar.h == 0 ? ol.M(8.0f) : ol.M(6.66f), vkbVar.n, vkbVar.h == 0 ? ol.M(6.66f) : ol.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                mwb mwbVar = (mwb) obj;
                aVar = ((e) mwbVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) mwbVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) mwbVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) mwbVar.p0.getLayoutParams()).topMargin = measuredHeight;
                mwbVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(mwbVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((odc) obj).M.getLayoutParams()).topMargin = ol.M(16.0f) + ol.m;
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((igc) this.b).I && super.onTouchEvent(motionEvent);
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
                    ((r0d) this.b).k0(true);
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
                ((t51) this.b).c(z);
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
                nhb nhbVar = (nhb) obj;
                if (getTranslationY() != f && nhbVar.d1 != null) {
                    super.setTranslationY(f);
                    nhbVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((igc) obj).z0();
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
                vkb vkbVar = (vkb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (vkbVar.e != null) {
                        for (int i2 = 0; i2 < vkbVar.e.getChildCount(); i2++) {
                            skb skbVar = vkbVar.e;
                            if (z2) {
                                ukb ukbVar = (ukb) skbVar.getChildAt(i2);
                                Drawable drawable = ukbVar.b;
                                if (drawable instanceof dm) {
                                    ((dm) drawable).b(ukbVar);
                                }
                                ukbVar.c = true;
                            } else {
                                ukb ukbVar2 = (ukb) skbVar.getChildAt(i2);
                                Drawable drawable2 = ukbVar2.b;
                                if (drawable2 instanceof dm) {
                                    ((dm) drawable2).o(ukbVar2);
                                }
                                ukbVar2.c = false;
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
    public /* synthetic */ aeb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
