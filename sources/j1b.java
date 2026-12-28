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
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class j1b extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1b(Activity activity) {
        super(activity);
        this.a = (byte) 9;
        this.b = new l61(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                tgb tgbVar = (tgb) obj;
                if (tgbVar.H <= 0.0f || tgbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    tgbVar.w.reset();
                    float width = getWidth() / tgbVar.n.getWidth();
                    tgbVar.w.postScale(width, width);
                    tgbVar.r.setLocalMatrix(tgbVar.w);
                    tgbVar.s.setAlpha((int) (tgbVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), tgbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 5:
            default:
                super.dispatchDraw(canvas);
                break;
            case 6:
                enb enbVar = (enb) obj;
                enbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = enbVar.j0.c;
                float f2 = enbVar.i0.c;
                float f3 = f / 2.0f;
                float translationX = enbVar.e.getTranslationX() + (f2 - f3) + enbVar.e.getPaddingLeft();
                float paddingTop = enbVar.e.getPaddingTop() + enbVar.e.getTop();
                float min = Math.min(enbVar.e.getTranslationX() + f2 + f3 + enbVar.e.getPaddingLeft(), enbVar.getWidth() - enbVar.d.getPaddingRight());
                float bottom = enbVar.e.getBottom();
                float f4 = enbVar.a0.f(false, enbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (f4 > 0.0f) {
                    int i = (int) translationX;
                    aje.z4.setBounds(i, (int) paddingTop, nm.M(32.0f) + i, (int) bottom);
                    aje.z4.setAlpha((int) (f4 * 255.0f));
                    aje.z4.draw(canvas);
                }
                float f5 = enbVar.b0.f(false, enbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (f5 > 0.0f) {
                    int i2 = (int) min;
                    aje.y4.setBounds(i2 - nm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    aje.y4.setAlpha((int) (f5 * 255.0f));
                    aje.y4.draw(canvas);
                }
                canvas.restore();
                if (enbVar.V.c < 1.0f) {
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
            case 4:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((tgb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (((s7b) this.b).x0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 9:
                float a = ((l61) this.b).a(0.03f);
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
        jr5 jr5Var;
        jr5 jr5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 7:
                boolean drawChild = super.drawChild(canvas, view, j);
                ple pleVar = (ple) obj;
                aVar = ((e) pleVar).actionBar;
                if (view == aVar) {
                    jr5Var = ((e) pleVar).parentLayout;
                    if (jr5Var != null) {
                        jr5Var2 = ((e) pleVar).parentLayout;
                        aVar2 = ((e) pleVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) pleVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) jr5Var2).o(canvas, yv7.d4, i);
                    }
                }
                return drawChild;
            case 8:
                uue uueVar = (uue) obj;
                if (view == uueVar.e1 && uueVar.isInPreviewMode()) {
                    ((ActionBarLayout) uueVar.getParentLayout()).o(canvas, (int) (uueVar.a0 * 255.0f), (int) (uueVar.e1.getY() + uueVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 12:
                if (!((iof) obj).a || view.getTag() == iof.r0) {
                    return super.drawChild(canvas, view, j);
                }
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                xbb xbbVar = (xbb) obj;
                ImageReceiver imageReceiver = xbbVar.C0;
                uua uuaVar = xbbVar.A0;
                if (xbbVar.B0 != null) {
                    canvas.save();
                    float e = xbbVar.z0.e(xbbVar.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, uuaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, rh4.h(1.0f, e, 4.0f * e, 0.25f));
                    imageReceiver.g0(0.0f, 0.0f, (int) uuaVar.a, (int) uuaVar.b);
                    imageReceiver.g(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 11:
                int translationY = (int) ((r1.p1 - r1.u0) - getTranslationY());
                Drawable drawable = ((o5f) obj).k1;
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
            case 11:
                o5f o5fVar = (o5f) obj;
                if (motionEvent.getAction() != 0 || o5fVar.p1 == 0 || motionEvent.getY() >= o5fVar.p1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                o5fVar.dismiss();
                return true;
            case 12:
                return ((iof) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        dx5 dx5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                enb enbVar = (enb) obj;
                setPadding(enbVar.n, enbVar.h == 0 ? nm.M(8.0f) : nm.M(6.66f), enbVar.n, enbVar.h == 0 ? nm.M(6.66f) : nm.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 7:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                ple pleVar = (ple) obj;
                aVar = ((e) pleVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) pleVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) pleVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) pleVar.s0.getLayoutParams()).topMargin = measuredHeight;
                pleVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(pleVar.u0, i, 0, i2, 0);
                break;
            case 8:
            case 9:
            default:
                super.onMeasure(i, i2);
                break;
            case 10:
                q2f q2fVar = (q2f) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) q2fVar.b.getLayoutParams();
                int M = nm.M(16.0f);
                dx5Var = ((e) q2fVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + dx5Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 11:
                return !((o5f) this.b).L && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        switch (this.a) {
            case 13:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((wrf) this.b).s0(true);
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
            case 3:
                if (!((tcb) this.b).Z1) {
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
            case 9:
                super.setPressed(z);
                ((l61) this.b).c(z);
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
                super.setTranslationY(f);
                m1b m1bVar = ((c3b) obj).Y1;
                if (m1bVar != null && m1bVar.getVisibility() == 0) {
                    m1bVar.invalidate();
                    break;
                }
                break;
            case 5:
                xjb xjbVar = (xjb) obj;
                if (getTranslationY() != f && xjbVar.g1 != null) {
                    super.setTranslationY(f);
                    xjbVar.g1.y();
                    break;
                }
                break;
            case 11:
                super.setTranslationY(f);
                ((o5f) obj).A0();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 6:
                enb enbVar = (enb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (enbVar.e != null) {
                        for (int i2 = 0; i2 < enbVar.e.getChildCount(); i2++) {
                            j34 j34Var = enbVar.e;
                            if (z2) {
                                dnb dnbVar = (dnb) j34Var.getChildAt(i2);
                                Drawable drawable = dnbVar.b;
                                if (drawable instanceof cn) {
                                    ((cn) drawable).b(dnbVar);
                                }
                                dnbVar.c = true;
                            } else {
                                dnb dnbVar2 = (dnb) j34Var.getChildAt(i2);
                                Drawable drawable2 = dnbVar2.b;
                                if (drawable2 instanceof cn) {
                                    ((cn) drawable2).o(dnbVar2);
                                }
                                dnbVar2.c = false;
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
    public j1b(xbb xbbVar, Context context) {
        super(context);
        this.a = (byte) 2;
        this.b = xbbVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j1b(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
