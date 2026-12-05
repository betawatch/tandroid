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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qfb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qfb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new u51(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ufb ufbVar = (ufb) obj;
                if (ufbVar.E <= 0.0f || ufbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    ufbVar.w.reset();
                    float width = getWidth() / ufbVar.n.getWidth();
                    ufbVar.w.postScale(width, width);
                    ufbVar.r.setLocalMatrix(ufbVar.w);
                    ufbVar.s.setAlpha((int) (ufbVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ufbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                jmb jmbVar = (jmb) obj;
                jmbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = jmbVar.g0.c;
                float f2 = jmbVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = jmbVar.e.getTranslationX() + (f2 - f3) + jmbVar.e.getPaddingLeft();
                float paddingTop = jmbVar.e.getPaddingTop() + jmbVar.e.getTop();
                float min = Math.min(jmbVar.e.getTranslationX() + f2 + f3 + jmbVar.e.getPaddingLeft(), jmbVar.getWidth() - jmbVar.d.getPaddingRight());
                float bottom = jmbVar.e.getBottom();
                float e = jmbVar.U.e(false, jmbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    lvb.F4.setBounds(i, (int) paddingTop, pl.M(32.0f) + i, (int) bottom);
                    lvb.F4.setAlpha((int) (e * 255.0f));
                    lvb.F4.draw(canvas);
                }
                float e2 = jmbVar.V.e(false, jmbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    lvb.E4.setBounds(i2 - pl.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    lvb.E4.setAlpha((int) (e2 * 255.0f));
                    lvb.E4.draw(canvas);
                }
                canvas.restore();
                if (jmbVar.S.c < 1.0f) {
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
                ((ufb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((u51) this.b).a(0.03f);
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
        zo5 zo5Var;
        zo5 zo5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                cyb cybVar = (cyb) obj;
                aVar = ((e) cybVar).actionBar;
                if (view == aVar) {
                    zo5Var = ((e) cybVar).parentLayout;
                    if (zo5Var != null) {
                        zo5Var2 = ((e) cybVar).parentLayout;
                        aVar2 = ((e) cybVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) cybVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) zo5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                f7c f7cVar = (f7c) obj;
                if (view == f7cVar.b1 && f7cVar.isInPreviewMode()) {
                    ((ActionBarLayout) f7cVar.getParentLayout()).n(canvas, (int) (f7cVar.X * 255.0f), (int) (f7cVar.b1.getY() + f7cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((wyc) obj).a || view.getTag() == wyc.o0) {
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
                yhc yhcVar = (yhc) this.b;
                int translationY = (int) ((yhcVar.m1 - yhcVar.r0) - getTranslationY());
                Drawable drawable = yhcVar.h1;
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
                yhc yhcVar = (yhc) obj;
                if (motionEvent.getAction() != 0 || yhcVar.m1 == 0 || motionEvent.getY() >= yhcVar.m1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                yhcVar.dismiss();
                return true;
            case 8:
                return ((wyc) obj).a || super.onInterceptTouchEvent(motionEvent);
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
                jmb jmbVar = (jmb) obj;
                setPadding(jmbVar.n, jmbVar.h == 0 ? pl.M(8.0f) : pl.M(6.66f), jmbVar.n, jmbVar.h == 0 ? pl.M(6.66f) : pl.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                cyb cybVar = (cyb) obj;
                aVar = ((e) cybVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) cybVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) cybVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) cybVar.p0.getLayoutParams()).topMargin = measuredHeight;
                cybVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(cybVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((efc) obj).M.getLayoutParams()).topMargin = pl.M(16.0f) + pl.m;
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((yhc) this.b).I && super.onTouchEvent(motionEvent);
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
                    ((f2d) this.b).k0(true);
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
                ((u51) this.b).c(z);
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
                bjb bjbVar = (bjb) obj;
                if (getTranslationY() != f && bjbVar.d1 != null) {
                    super.setTranslationY(f);
                    bjbVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((yhc) obj).z0();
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
                jmb jmbVar = (jmb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (jmbVar.e != null) {
                        for (int i2 = 0; i2 < jmbVar.e.getChildCount(); i2++) {
                            gmb gmbVar = jmbVar.e;
                            if (z2) {
                                imb imbVar = (imb) gmbVar.getChildAt(i2);
                                Drawable drawable = imbVar.b;
                                if (drawable instanceof em) {
                                    ((em) drawable).b(imbVar);
                                }
                                imbVar.c = true;
                            } else {
                                imb imbVar2 = (imb) gmbVar.getChildAt(i2);
                                Drawable drawable2 = imbVar2.b;
                                if (drawable2 instanceof em) {
                                    ((em) drawable2).o(imbVar2);
                                }
                                imbVar2.c = false;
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
    public /* synthetic */ qfb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
