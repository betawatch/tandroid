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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class iib extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iib(Activity activity) {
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
                mib mibVar = (mib) obj;
                if (mibVar.E <= 0.0f || mibVar.s == null) {
                    canvas2 = canvas;
                } else {
                    mibVar.w.reset();
                    float width = getWidth() / mibVar.n.getWidth();
                    mibVar.w.postScale(width, width);
                    mibVar.r.setLocalMatrix(mibVar.w);
                    mibVar.s.setAlpha((int) (mibVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), mibVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                bpb bpbVar = (bpb) obj;
                bpbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = bpbVar.g0.c;
                float f2 = bpbVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = bpbVar.e.getTranslationX() + (f2 - f3) + bpbVar.e.getPaddingLeft();
                float paddingTop = bpbVar.e.getPaddingTop() + bpbVar.e.getTop();
                float min = Math.min(bpbVar.e.getTranslationX() + f2 + f3 + bpbVar.e.getPaddingLeft(), bpbVar.getWidth() - bpbVar.d.getPaddingRight());
                float bottom = bpbVar.e.getBottom();
                float e = bpbVar.U.e(false, bpbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    cyb.z4.setBounds(i, (int) paddingTop, bm.M(32.0f) + i, (int) bottom);
                    cyb.z4.setAlpha((int) (e * 255.0f));
                    cyb.z4.draw(canvas);
                }
                float e2 = bpbVar.V.e(false, bpbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    cyb.y4.setBounds(i2 - bm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    cyb.y4.setAlpha((int) (e2 * 255.0f));
                    cyb.y4.draw(canvas);
                }
                canvas.restore();
                if (bpbVar.S.c < 1.0f) {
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
                ((mib) this.b).onBackPressed();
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
        fr5 fr5Var;
        fr5 fr5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                w0c w0cVar = (w0c) obj;
                aVar = ((e) w0cVar).actionBar;
                if (view == aVar) {
                    fr5Var = ((e) w0cVar).parentLayout;
                    if (fr5Var != null) {
                        fr5Var2 = ((e) w0cVar).parentLayout;
                        aVar2 = ((e) w0cVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) w0cVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) fr5Var2).n(canvas, rv7.d4, i);
                    }
                }
                return drawChild;
            case 4:
                z9c z9cVar = (z9c) obj;
                if (view == z9cVar.b1 && z9cVar.isInPreviewMode()) {
                    ((ActionBarLayout) z9cVar.getParentLayout()).n(canvas, (int) (z9cVar.X * 255.0f), (int) (z9cVar.b1.getY() + z9cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((o1d) obj).a || view.getTag() == o1d.o0) {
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
                pkc pkcVar = (pkc) this.b;
                int translationY = (int) ((pkcVar.m1 - pkcVar.r0) - getTranslationY());
                Drawable drawable = pkcVar.h1;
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
                pkc pkcVar = (pkc) obj;
                if (motionEvent.getAction() != 0 || pkcVar.m1 == 0 || motionEvent.getY() >= pkcVar.m1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                pkcVar.dismiss();
                return true;
            case 8:
                return ((o1d) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        uw5 uw5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                bpb bpbVar = (bpb) obj;
                setPadding(bpbVar.n, bpbVar.h == 0 ? bm.M(8.0f) : bm.M(6.66f), bpbVar.n, bpbVar.h == 0 ? bm.M(6.66f) : bm.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                w0c w0cVar = (w0c) obj;
                aVar = ((e) w0cVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) w0cVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) w0cVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) w0cVar.p0.getLayoutParams()).topMargin = measuredHeight;
                w0cVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(w0cVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                thc thcVar = (thc) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) thcVar.b.getLayoutParams();
                int M = bm.M(16.0f);
                uw5Var = ((e) thcVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + uw5Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((pkc) this.b).I && super.onTouchEvent(motionEvent);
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
                    ((b5d) this.b).l0(true);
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
                ulb ulbVar = (ulb) obj;
                if (getTranslationY() != f && ulbVar.d1 != null) {
                    super.setTranslationY(f);
                    ulbVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((pkc) obj).z0();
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
                bpb bpbVar = (bpb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (bpbVar.e != null) {
                        for (int i2 = 0; i2 < bpbVar.e.getChildCount(); i2++) {
                            yob yobVar = bpbVar.e;
                            if (z2) {
                                apb apbVar = (apb) yobVar.getChildAt(i2);
                                Drawable drawable = apbVar.b;
                                if (drawable instanceof qm) {
                                    ((qm) drawable).b(apbVar);
                                }
                                apbVar.c = true;
                            } else {
                                apb apbVar2 = (apb) yobVar.getChildAt(i2);
                                Drawable drawable2 = apbVar2.b;
                                if (drawable2 instanceof qm) {
                                    ((qm) drawable2).o(apbVar2);
                                }
                                apbVar2.c = false;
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
    public /* synthetic */ iib(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
