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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ecb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ecb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new w41(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                icb icbVar = (icb) obj;
                if (icbVar.E <= 0.0f || icbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    icbVar.w.reset();
                    float width = getWidth() / icbVar.n.getWidth();
                    icbVar.w.postScale(width, width);
                    icbVar.r.setLocalMatrix(icbVar.w);
                    icbVar.s.setAlpha((int) (icbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), icbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                xib xibVar = (xib) obj;
                xibVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = xibVar.g0.c;
                float f2 = xibVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = xibVar.e.getTranslationX() + (f2 - f3) + xibVar.e.getPaddingLeft();
                float paddingTop = xibVar.e.getPaddingTop() + xibVar.e.getTop();
                float min = Math.min(xibVar.e.getTranslationX() + f2 + f3 + xibVar.e.getPaddingLeft(), xibVar.getWidth() - xibVar.d.getPaddingRight());
                float bottom = xibVar.e.getBottom();
                float e = xibVar.U.e(false, xibVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    xrb.F4.setBounds(i, (int) paddingTop, hl.M(32.0f) + i, (int) bottom);
                    xrb.F4.setAlpha((int) (e * 255.0f));
                    xrb.F4.draw(canvas);
                }
                float e2 = xibVar.V.e(false, xibVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    xrb.E4.setBounds(i2 - hl.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    xrb.E4.setAlpha((int) (e2 * 255.0f));
                    xrb.E4.draw(canvas);
                }
                canvas.restore();
                if (xibVar.S.c < 1.0f) {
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
                ((icb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((w41) this.b).a(0.03f);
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
        zm5 zm5Var;
        zm5 zm5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                nub nubVar = (nub) obj;
                aVar = ((e) nubVar).actionBar;
                if (view == aVar) {
                    zm5Var = ((e) nubVar).parentLayout;
                    if (zm5Var != null) {
                        zm5Var2 = ((e) nubVar).parentLayout;
                        aVar2 = ((e) nubVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) nubVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) zm5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                r3c r3cVar = (r3c) obj;
                if (view == r3cVar.b1 && r3cVar.isInPreviewMode()) {
                    ((ActionBarLayout) r3cVar.getParentLayout()).n(canvas, (int) (r3cVar.X * 255.0f), (int) (r3cVar.b1.getY() + r3cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((fvc) obj).a || view.getTag() == fvc.o0) {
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
                hec hecVar = (hec) this.b;
                int translationY = (int) ((hecVar.q1 - hecVar.t0) - getTranslationY());
                Drawable drawable = hecVar.l1;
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
                hec hecVar = (hec) obj;
                if (motionEvent.getAction() != 0 || hecVar.q1 == 0 || motionEvent.getY() >= hecVar.q1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                hecVar.dismiss();
                return true;
            case 8:
                return ((fvc) obj).a || super.onInterceptTouchEvent(motionEvent);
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
                xib xibVar = (xib) obj;
                setPadding(xibVar.n, xibVar.h == 0 ? hl.M(8.0f) : hl.M(6.66f), xibVar.n, xibVar.h == 0 ? hl.M(6.66f) : hl.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                nub nubVar = (nub) obj;
                aVar = ((e) nubVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) nubVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) nubVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) nubVar.p0.getLayoutParams()).topMargin = measuredHeight;
                nubVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(nubVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((nbc) obj).M.getLayoutParams()).topMargin = hl.M(16.0f) + hl.m;
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((hec) this.b).J && super.onTouchEvent(motionEvent);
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
                    ((syc) this.b).j0(true);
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
                ((w41) this.b).c(z);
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
                qfb qfbVar = (qfb) obj;
                if (getTranslationY() != f && qfbVar.d1 != null) {
                    super.setTranslationY(f);
                    qfbVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((hec) obj).F0();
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
                xib xibVar = (xib) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (xibVar.e != null) {
                        for (int i2 = 0; i2 < xibVar.e.getChildCount(); i2++) {
                            uib uibVar = xibVar.e;
                            if (z2) {
                                wib wibVar = (wib) uibVar.getChildAt(i2);
                                Drawable drawable = wibVar.b;
                                if (drawable instanceof wl) {
                                    ((wl) drawable).b(wibVar);
                                }
                                wibVar.c = true;
                            } else {
                                wib wibVar2 = (wib) uibVar.getChildAt(i2);
                                Drawable drawable2 = wibVar2.b;
                                if (drawable2 instanceof wl) {
                                    ((wl) drawable2).o(wibVar2);
                                }
                                wibVar2.c = false;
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
    public /* synthetic */ ecb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
