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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gsb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gsb(Activity activity) {
        super(activity);
        this.a = (byte) 5;
        this.b = new v71(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ksb ksbVar = (ksb) obj;
                if (ksbVar.H <= 0.0f || ksbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    ksbVar.w.reset();
                    float width = getWidth() / ksbVar.n.getWidth();
                    ksbVar.w.postScale(width, width);
                    ksbVar.r.setLocalMatrix(ksbVar.w);
                    ksbVar.s.setAlpha((int) (ksbVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ksbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 1:
            default:
                super.dispatchDraw(canvas);
                break;
            case 2:
                izb izbVar = (izb) obj;
                izbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = izbVar.j0.c;
                float f2 = izbVar.i0.c;
                float f3 = f / 2.0f;
                float translationX = izbVar.e.getTranslationX() + (f2 - f3) + izbVar.e.getPaddingLeft();
                float paddingTop = izbVar.e.getPaddingTop() + izbVar.e.getTop();
                float min = Math.min(izbVar.e.getTranslationX() + f2 + f3 + izbVar.e.getPaddingLeft(), izbVar.getWidth() - izbVar.d.getPaddingRight());
                float bottom = izbVar.e.getBottom();
                float f4 = izbVar.a0.f(false, izbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (f4 > 0.0f) {
                    int i = (int) translationX;
                    l8c.z4.setBounds(i, (int) paddingTop, cn.M(32.0f) + i, (int) bottom);
                    l8c.z4.setAlpha((int) (f4 * 255.0f));
                    l8c.z4.draw(canvas);
                }
                float f5 = izbVar.b0.f(false, izbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (f5 > 0.0f) {
                    int i2 = (int) min;
                    l8c.y4.setBounds(i2 - cn.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    l8c.y4.setAlpha((int) (f5 * 255.0f));
                    l8c.y4.draw(canvas);
                }
                canvas.restore();
                if (izbVar.V.c < 1.0f) {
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
                ((ksb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 5:
                float a = ((v71) this.b).a(0.03f);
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
        hx5 hx5Var;
        hx5 hx5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 3:
                boolean drawChild = super.drawChild(canvas, view, j);
                hbc hbcVar = (hbc) obj;
                aVar = ((e) hbcVar).actionBar;
                if (view == aVar) {
                    hx5Var = ((e) hbcVar).parentLayout;
                    if (hx5Var != null) {
                        hx5Var2 = ((e) hbcVar).parentLayout;
                        aVar2 = ((e) hbcVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) hbcVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) hx5Var2).o(canvas, j38.d4, i);
                    }
                }
                return drawChild;
            case 4:
                qkc qkcVar = (qkc) obj;
                if (view == qkcVar.e1 && qkcVar.isInPreviewMode()) {
                    ((ActionBarLayout) qkcVar.getParentLayout()).o(canvas, (int) (qkcVar.a0 * 255.0f), (int) (qkcVar.e1.getY() + qkcVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 8:
                if (!((oed) obj).a || view.getTag() == oed.r0) {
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
                tvc tvcVar = (tvc) this.b;
                int translationY = (int) ((tvcVar.p1 - tvcVar.u0) - getTranslationY());
                Drawable drawable = tvcVar.k1;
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
                tvc tvcVar = (tvc) obj;
                if (motionEvent.getAction() != 0 || tvcVar.p1 == 0 || motionEvent.getY() >= tvcVar.p1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                tvcVar.dismiss();
                return true;
            case 8:
                return ((oed) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        b36 b36Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                izb izbVar = (izb) obj;
                setPadding(izbVar.n, izbVar.h == 0 ? cn.M(8.0f) : cn.M(6.66f), izbVar.n, izbVar.h == 0 ? cn.M(6.66f) : cn.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 3:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                hbc hbcVar = (hbc) obj;
                aVar = ((e) hbcVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) hbcVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) hbcVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) hbcVar.s0.getLayoutParams()).topMargin = measuredHeight;
                hbcVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(hbcVar.u0, i, 0, i2, 0);
                break;
            case 4:
            case 5:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                usc uscVar = (usc) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uscVar.b.getLayoutParams();
                int M = cn.M(16.0f);
                b36Var = ((e) uscVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + b36Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 7:
                return !((tvc) this.b).L && super.onTouchEvent(motionEvent);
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
                    ((cid) this.b).r0(true);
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
                ((v71) this.b).c(z);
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
                svb svbVar = (svb) obj;
                if (getTranslationY() != f && svbVar.g1 != null) {
                    super.setTranslationY(f);
                    svbVar.g1.y();
                    break;
                }
                break;
            case 7:
                super.setTranslationY(f);
                ((tvc) obj).A0();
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
                izb izbVar = (izb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (izbVar.e != null) {
                        for (int i2 = 0; i2 < izbVar.e.getChildCount(); i2++) {
                            fzb fzbVar = izbVar.e;
                            if (z2) {
                                hzb hzbVar = (hzb) fzbVar.getChildAt(i2);
                                Drawable drawable = hzbVar.b;
                                if (drawable instanceof rn) {
                                    ((rn) drawable).b(hzbVar);
                                }
                                hzbVar.c = true;
                            } else {
                                hzb hzbVar2 = (hzb) fzbVar.getChildAt(i2);
                                Drawable drawable2 = hzbVar2.b;
                                if (drawable2 instanceof rn) {
                                    ((rn) drawable2).o(hzbVar2);
                                }
                                hzbVar2.c = false;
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
    public /* synthetic */ gsb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
