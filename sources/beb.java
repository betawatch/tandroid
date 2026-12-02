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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class beb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public beb(Activity activity) {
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
                feb febVar = (feb) obj;
                if (febVar.E <= 0.0f || febVar.s == null) {
                    canvas2 = canvas;
                } else {
                    febVar.w.reset();
                    float width = getWidth() / febVar.n.getWidth();
                    febVar.w.postScale(width, width);
                    febVar.r.setLocalMatrix(febVar.w);
                    febVar.s.setAlpha((int) (febVar.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), febVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                wkb wkbVar = (wkb) obj;
                wkbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = wkbVar.g0.c;
                float f2 = wkbVar.f0.c;
                float f3 = f / 2.0f;
                float translationX = wkbVar.e.getTranslationX() + (f2 - f3) + wkbVar.e.getPaddingLeft();
                float paddingTop = wkbVar.e.getPaddingTop() + wkbVar.e.getTop();
                float min = Math.min(wkbVar.e.getTranslationX() + f2 + f3 + wkbVar.e.getPaddingLeft(), wkbVar.getWidth() - wkbVar.d.getPaddingRight());
                float bottom = wkbVar.e.getBottom();
                float e = wkbVar.U.e(false, wkbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (e > 0.0f) {
                    int i = (int) translationX;
                    xtb.F4.setBounds(i, (int) paddingTop, ol.M(32.0f) + i, (int) bottom);
                    xtb.F4.setAlpha((int) (e * 255.0f));
                    xtb.F4.draw(canvas);
                }
                float e2 = wkbVar.V.e(false, wkbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (e2 > 0.0f) {
                    int i2 = (int) min;
                    xtb.E4.setBounds(i2 - ol.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    xtb.E4.setAlpha((int) (e2 * 255.0f));
                    xtb.E4.draw(canvas);
                }
                canvas.restore();
                if (wkbVar.S.c < 1.0f) {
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
                ((feb) this.b).onBackPressed();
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
        ro5 ro5Var;
        ro5 ro5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                nwb nwbVar = (nwb) obj;
                aVar = ((e) nwbVar).actionBar;
                if (view == aVar) {
                    ro5Var = ((e) nwbVar).parentLayout;
                    if (ro5Var != null) {
                        ro5Var2 = ((e) nwbVar).parentLayout;
                        aVar2 = ((e) nwbVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) nwbVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) ro5Var2).o(canvas, i);
                    }
                }
                return drawChild;
            case 4:
                r5c r5cVar = (r5c) obj;
                if (view == r5cVar.b1 && r5cVar.isInPreviewMode()) {
                    ((ActionBarLayout) r5cVar.getParentLayout()).n(canvas, (int) (r5cVar.X * 255.0f), (int) (r5cVar.b1.getY() + r5cVar.b1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((fxc) obj).a || view.getTag() == fxc.o0) {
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
                jgc jgcVar = (jgc) this.b;
                int translationY = (int) ((jgcVar.m1 - jgcVar.r0) - getTranslationY());
                Drawable drawable = jgcVar.h1;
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
                jgc jgcVar = (jgc) obj;
                if (motionEvent.getAction() != 0 || jgcVar.m1 == 0 || motionEvent.getY() >= jgcVar.m1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                jgcVar.dismiss();
                return true;
            case 8:
                return ((fxc) obj).a || super.onInterceptTouchEvent(motionEvent);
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
                wkb wkbVar = (wkb) obj;
                setPadding(wkbVar.n, wkbVar.h == 0 ? ol.M(8.0f) : ol.M(6.66f), wkbVar.n, wkbVar.h == 0 ? ol.M(6.66f) : ol.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                nwb nwbVar = (nwb) obj;
                aVar = ((e) nwbVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) nwbVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) nwbVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) nwbVar.p0.getLayoutParams()).topMargin = measuredHeight;
                nwbVar.p0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(nwbVar.r0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(i, i2);
                ((ViewGroup.MarginLayoutParams) ((pdc) obj).M.getLayoutParams()).topMargin = ol.M(16.0f) + ol.m;
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((jgc) this.b).I && super.onTouchEvent(motionEvent);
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
                    ((s0d) this.b).k0(true);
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
                ohb ohbVar = (ohb) obj;
                if (getTranslationY() != f && ohbVar.d1 != null) {
                    super.setTranslationY(f);
                    ohbVar.d1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((jgc) obj).z0();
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
                wkb wkbVar = (wkb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (wkbVar.e != null) {
                        for (int i2 = 0; i2 < wkbVar.e.getChildCount(); i2++) {
                            tkb tkbVar = wkbVar.e;
                            if (z2) {
                                vkb vkbVar = (vkb) tkbVar.getChildAt(i2);
                                Drawable drawable = vkbVar.b;
                                if (drawable instanceof dm) {
                                    ((dm) drawable).b(vkbVar);
                                }
                                vkbVar.c = true;
                            } else {
                                vkb vkbVar2 = (vkb) tkbVar.getChildAt(i2);
                                Drawable drawable2 = vkbVar2.b;
                                if (drawable2 instanceof dm) {
                                    ((dm) drawable2).o(vkbVar2);
                                }
                                vkbVar2.c = false;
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
    public /* synthetic */ beb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
