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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class asb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public asb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new p71(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                esb esbVar = (esb) obj;
                if (esbVar.H <= 0.0f || esbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    esbVar.w.reset();
                    float width = getWidth() / esbVar.n.getWidth();
                    esbVar.w.postScale(width, width);
                    esbVar.r.setLocalMatrix(esbVar.w);
                    esbVar.s.setAlpha((int) (esbVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), esbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                czb czbVar = (czb) obj;
                czbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = czbVar.j0.c;
                float f2 = czbVar.i0.c;
                float f3 = f / 2.0f;
                float translationX = czbVar.e.getTranslationX() + (f2 - f3) + czbVar.e.getPaddingLeft();
                float paddingTop = czbVar.e.getPaddingTop() + czbVar.e.getTop();
                float min = Math.min(czbVar.e.getTranslationX() + f2 + f3 + czbVar.e.getPaddingLeft(), czbVar.getWidth() - czbVar.d.getPaddingRight());
                float bottom = czbVar.e.getBottom();
                float f4 = czbVar.a0.f(false, czbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (f4 > 0.0f) {
                    int i = (int) translationX;
                    ord.z4.setBounds(i, (int) paddingTop, an.M(32.0f) + i, (int) bottom);
                    ord.z4.setAlpha((int) (f4 * 255.0f));
                    ord.z4.draw(canvas);
                }
                float f5 = czbVar.b0.f(false, czbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (f5 > 0.0f) {
                    int i2 = (int) min;
                    ord.y4.setBounds(i2 - an.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    ord.y4.setAlpha((int) (f5 * 255.0f));
                    ord.y4.draw(canvas);
                }
                canvas.restore();
                if (czbVar.V.c < 1.0f) {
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
                ((esb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((p71) this.b).a(0.03f);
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
        yw5 yw5Var;
        yw5 yw5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                jud judVar = (jud) obj;
                aVar = ((e) judVar).actionBar;
                if (view == aVar) {
                    yw5Var = ((e) judVar).parentLayout;
                    if (yw5Var != null) {
                        yw5Var2 = ((e) judVar).parentLayout;
                        aVar2 = ((e) judVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) judVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) yw5Var2).o(canvas, e38.d4, i);
                    }
                }
                return drawChild;
            case 4:
                u3e u3eVar = (u3e) obj;
                if (view == u3eVar.e1 && u3eVar.isInPreviewMode()) {
                    ((ActionBarLayout) u3eVar.getParentLayout()).o(canvas, (int) (u3eVar.a0 * 255.0f), (int) (u3eVar.e1.getY() + u3eVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((vxe) obj).a || view.getTag() == vxe.r0) {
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
                yee yeeVar = (yee) this.b;
                int translationY = (int) ((yeeVar.p1 - yeeVar.u0) - getTranslationY());
                Drawable drawable = yeeVar.k1;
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
                yee yeeVar = (yee) obj;
                if (motionEvent.getAction() != 0 || yeeVar.p1 == 0 || motionEvent.getY() >= yeeVar.p1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                yeeVar.dismiss();
                return true;
            case 8:
                return ((vxe) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        t26 t26Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                czb czbVar = (czb) obj;
                setPadding(czbVar.n, czbVar.h == 0 ? an.M(8.0f) : an.M(6.66f), czbVar.n, czbVar.h == 0 ? an.M(6.66f) : an.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                jud judVar = (jud) obj;
                aVar = ((e) judVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) judVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) judVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) judVar.s0.getLayoutParams()).topMargin = measuredHeight;
                judVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(judVar.u0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                ybe ybeVar = (ybe) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ybeVar.b.getLayoutParams();
                int M = an.M(16.0f);
                t26Var = ((e) ybeVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + t26Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((yee) this.b).L && super.onTouchEvent(motionEvent);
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
                    ((k1f) this.b).s0(true);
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
                ((p71) this.b).c(z);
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
                lvb lvbVar = (lvb) obj;
                if (getTranslationY() != f && lvbVar.g1 != null) {
                    super.setTranslationY(f);
                    lvbVar.g1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((yee) obj).A0();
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
                czb czbVar = (czb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (czbVar.e != null) {
                        for (int i2 = 0; i2 < czbVar.e.getChildCount(); i2++) {
                            zyb zybVar = czbVar.e;
                            if (z2) {
                                bzb bzbVar = (bzb) zybVar.getChildAt(i2);
                                Drawable drawable = bzbVar.b;
                                if (drawable instanceof pn) {
                                    ((pn) drawable).b(bzbVar);
                                }
                                bzbVar.c = true;
                            } else {
                                bzb bzbVar2 = (bzb) zybVar.getChildAt(i2);
                                Drawable drawable2 = bzbVar2.b;
                                if (drawable2 instanceof pn) {
                                    ((pn) drawable2).o(bzbVar2);
                                }
                                bzbVar2.c = false;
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
    public /* synthetic */ asb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
