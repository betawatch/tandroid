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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pgb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pgb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new e61(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tgb tgbVar = (tgb) obj;
                if (tgbVar.E <= 0.0f || tgbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    tgbVar.w.reset();
                    float width = getWidth() / tgbVar.n.getWidth();
                    tgbVar.w.postScale(width, width);
                    tgbVar.r.setLocalMatrix(tgbVar.w);
                    tgbVar.s.setAlpha((int) (tgbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), tgbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                jnb jnbVar = (jnb) obj;
                jnbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = jnbVar.g0.c;
                float f2 = jnbVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = jnbVar.e.getTranslationX() + (f2 - f3) + jnbVar.e.getPaddingLeft();
                float paddingTop = jnbVar.e.getPaddingTop() + jnbVar.e.getTop();
                float min = Math.min(jnbVar.e.getTranslationX() + f2 + f3 + jnbVar.e.getPaddingLeft(), jnbVar.getWidth() - jnbVar.d.getPaddingRight());
                float bottom = jnbVar.e.getBottom();
                float e = jnbVar.U.e(false, jnbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    jwb.F4.setBounds(i, (int) paddingTop, am.M(32.0f) + i, (int) bottom);
                    jwb.F4.setAlpha((int) (e * 255.0f));
                    jwb.F4.draw(canvas);
                }
                float e2 = jnbVar.V.e(false, jnbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    jwb.E4.setBounds(i2 - am.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    jwb.E4.setAlpha((int) (e2 * 255.0f));
                    jwb.E4.draw(canvas);
                }
                canvas.restore();
                if (jnbVar.S.c < 1.0f) {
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
                ((tgb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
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
        iq5 iq5Var;
        iq5 iq5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                zyb zybVar = (zyb) obj;
                aVar = ((e) zybVar).actionBar;
                if (view == aVar) {
                    iq5Var = ((e) zybVar).parentLayout;
                    if (iq5Var != null) {
                        iq5Var2 = ((e) zybVar).parentLayout;
                        aVar2 = ((e) zybVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) zybVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) iq5Var2).n(canvas, ru7.d4, i);
                    }
                }
                return drawChild;
            case 4:
                z7c z7cVar = (z7c) obj;
                if (view == z7cVar.b1 && z7cVar.isInPreviewMode()) {
                    ((ActionBarLayout) z7cVar.getParentLayout()).n(canvas, (int) (z7cVar.X * 255.0f), (int) (z7cVar.b1.getY() + z7cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((nzc) obj).a || view.getTag() == nzc.o0) {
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
                pic picVar = (pic) this.b;
                int translationY = (int) ((picVar.m1 - picVar.r0) - getTranslationY());
                Drawable drawable = picVar.h1;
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
                pic picVar = (pic) obj;
                if (motionEvent.getAction() != 0 || picVar.m1 == 0 || motionEvent.getY() >= picVar.m1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                picVar.dismiss();
                return true;
            case 8:
                return ((nzc) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        xv5 xv5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                jnb jnbVar = (jnb) obj;
                setPadding(jnbVar.n, jnbVar.h == 0 ? am.M(8.0f) : am.M(6.66f), jnbVar.n, jnbVar.h == 0 ? am.M(6.66f) : am.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                zyb zybVar = (zyb) obj;
                aVar = ((e) zybVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) zybVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) zybVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) zybVar.p0.getLayoutParams()).topMargin = measuredHeight;
                zybVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(zybVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                tfc tfcVar = (tfc) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tfcVar.b.getLayoutParams();
                int M = am.M(16.0f);
                xv5Var = ((e) tfcVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + xv5Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((pic) this.b).I && super.onTouchEvent(motionEvent);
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
                    ((x2d) this.b).l0(true);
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
            case 1:
                bkb bkbVar = (bkb) obj;
                if (getTranslationY() != f && bkbVar.d1 != null) {
                    super.setTranslationY(f);
                    bkbVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((pic) obj).z0();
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
                jnb jnbVar = (jnb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (jnbVar.e != null) {
                        for (int i2 = 0; i2 < jnbVar.e.getChildCount(); i2++) {
                            gnb gnbVar = jnbVar.e;
                            if (z2) {
                                inb inbVar = (inb) gnbVar.getChildAt(i2);
                                Drawable drawable = inbVar.b;
                                if (drawable instanceof pm) {
                                    ((pm) drawable).b(inbVar);
                                }
                                inbVar.c = true;
                            } else {
                                inb inbVar2 = (inb) gnbVar.getChildAt(i2);
                                Drawable drawable2 = inbVar2.b;
                                if (drawable2 instanceof pm) {
                                    ((pm) drawable2).o(inbVar2);
                                }
                                inbVar2.c = false;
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
    public /* synthetic */ pgb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
