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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nib extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nib(Activity activity) {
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
                rib ribVar = (rib) obj;
                if (ribVar.E <= 0.0f || ribVar.s == null) {
                    canvas2 = canvas;
                } else {
                    ribVar.w.reset();
                    float width = getWidth() / ribVar.n.getWidth();
                    ribVar.w.postScale(width, width);
                    ribVar.r.setLocalMatrix(ribVar.w);
                    ribVar.s.setAlpha((int) (ribVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ribVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                hpb hpbVar = (hpb) obj;
                hpbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = hpbVar.g0.c;
                float f2 = hpbVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = hpbVar.e.getTranslationX() + (f2 - f3) + hpbVar.e.getPaddingLeft();
                float paddingTop = hpbVar.e.getPaddingTop() + hpbVar.e.getTop();
                float min = Math.min(hpbVar.e.getTranslationX() + f2 + f3 + hpbVar.e.getPaddingLeft(), hpbVar.getWidth() - hpbVar.d.getPaddingRight());
                float bottom = hpbVar.e.getBottom();
                float e = hpbVar.U.e(false, hpbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    gyb.z4.setBounds(i, (int) paddingTop, bm.M(32.0f) + i, (int) bottom);
                    gyb.z4.setAlpha((int) (e * 255.0f));
                    gyb.z4.draw(canvas);
                }
                float e2 = hpbVar.V.e(false, hpbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    gyb.y4.setBounds(i2 - bm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    gyb.y4.setAlpha((int) (e2 * 255.0f));
                    gyb.y4.draw(canvas);
                }
                canvas.restore();
                if (hpbVar.S.c < 1.0f) {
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
                ((rib) this.b).onBackPressed();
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
        ir5 ir5Var;
        ir5 ir5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                a1c a1cVar = (a1c) obj;
                aVar = ((e) a1cVar).actionBar;
                if (view == aVar) {
                    ir5Var = ((e) a1cVar).parentLayout;
                    if (ir5Var != null) {
                        ir5Var2 = ((e) a1cVar).parentLayout;
                        aVar2 = ((e) a1cVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) a1cVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) ir5Var2).n(canvas, uv7.d4, i);
                    }
                }
                return drawChild;
            case 4:
                dac dacVar = (dac) obj;
                if (view == dacVar.b1 && dacVar.isInPreviewMode()) {
                    ((ActionBarLayout) dacVar.getParentLayout()).n(canvas, (int) (dacVar.X * 255.0f), (int) (dacVar.b1.getY() + dacVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((s1d) obj).a || view.getTag() == s1d.o0) {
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
                tkc tkcVar = (tkc) this.b;
                int translationY = (int) ((tkcVar.m1 - tkcVar.r0) - getTranslationY());
                Drawable drawable = tkcVar.h1;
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
                tkc tkcVar = (tkc) obj;
                if (motionEvent.getAction() != 0 || tkcVar.m1 == 0 || motionEvent.getY() >= tkcVar.m1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                tkcVar.dismiss();
                return true;
            case 8:
                return ((s1d) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        xw5 xw5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                hpb hpbVar = (hpb) obj;
                setPadding(hpbVar.n, hpbVar.h == 0 ? bm.M(8.0f) : bm.M(6.66f), hpbVar.n, hpbVar.h == 0 ? bm.M(6.66f) : bm.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                a1c a1cVar = (a1c) obj;
                aVar = ((e) a1cVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) a1cVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) a1cVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) a1cVar.p0.getLayoutParams()).topMargin = measuredHeight;
                a1cVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(a1cVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                xhc xhcVar = (xhc) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xhcVar.b.getLayoutParams();
                int M = bm.M(16.0f);
                xw5Var = ((e) xhcVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + xw5Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((tkc) this.b).I && super.onTouchEvent(motionEvent);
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
                    ((f5d) this.b).l0(true);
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
                zlb zlbVar = (zlb) obj;
                if (getTranslationY() != f && zlbVar.d1 != null) {
                    super.setTranslationY(f);
                    zlbVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((tkc) obj).z0();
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
                hpb hpbVar = (hpb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (hpbVar.e != null) {
                        for (int i2 = 0; i2 < hpbVar.e.getChildCount(); i2++) {
                            epb epbVar = hpbVar.e;
                            if (z2) {
                                gpb gpbVar = (gpb) epbVar.getChildAt(i2);
                                Drawable drawable = gpbVar.b;
                                if (drawable instanceof qm) {
                                    ((qm) drawable).b(gpbVar);
                                }
                                gpbVar.c = true;
                            } else {
                                gpb gpbVar2 = (gpb) epbVar.getChildAt(i2);
                                Drawable drawable2 = gpbVar2.b;
                                if (drawable2 instanceof qm) {
                                    ((qm) drawable2).o(gpbVar2);
                                }
                                gpbVar2.c = false;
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
    public /* synthetic */ nib(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
