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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kna extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kna(Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.b = new a61(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                kbb kbbVar = (kbb) obj;
                if (kbbVar.H <= 0.0f || kbbVar.s == null) {
                    canvas2 = canvas;
                } else {
                    kbbVar.w.reset();
                    float width = getWidth() / kbbVar.n.getWidth();
                    kbbVar.w.postScale(width, width);
                    kbbVar.r.setLocalMatrix(kbbVar.w);
                    kbbVar.s.setAlpha((int) (kbbVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), kbbVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 7:
            default:
                super.dispatchDraw(canvas);
                break;
            case 8:
                bib bibVar = (bib) obj;
                bibVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = bibVar.j0.c;
                float f2 = bibVar.i0.c;
                float f3 = f / 2.0f;
                float translationX = bibVar.e.getTranslationX() + (f2 - f3) + bibVar.e.getPaddingLeft();
                float paddingTop = bibVar.e.getPaddingTop() + bibVar.e.getTop();
                float min = Math.min(bibVar.e.getTranslationX() + f2 + f3 + bibVar.e.getPaddingLeft(), bibVar.getWidth() - bibVar.d.getPaddingRight());
                float bottom = bibVar.e.getBottom();
                float f4 = bibVar.a0.f(false, bibVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (f4 > 0.0f) {
                    int i = (int) translationX;
                    ave.z4.setBounds(i, (int) paddingTop, pm.M(32.0f) + i, (int) bottom);
                    ave.z4.setAlpha((int) (f4 * 255.0f));
                    ave.z4.draw(canvas);
                }
                float f5 = bibVar.b0.f(false, bibVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (f5 > 0.0f) {
                    int i2 = (int) min;
                    ave.y4.setBounds(i2 - pm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    ave.y4.setAlpha((int) (f5 * 255.0f));
                    ave.y4.draw(canvas);
                }
                canvas.restore();
                if (bibVar.V.c < 1.0f) {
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
            case 6:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                ((kbb) this.b).onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ona onaVar = (ona) obj;
                if (motionEvent.getActionMasked() != 0 || (!onaVar.h0 && motionEvent.getY() < onaVar.e0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 3:
                if (((n2b) obj).x0) {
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
            case 11:
                float a = ((a61) this.b).a(0.03f);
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

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0090, code lost:
    
        if (r0.f == false) goto L32;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        a aVar;
        fo5 fo5Var;
        fo5 fo5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ona onaVar = (ona) obj;
                if (onaVar.h0) {
                    uk7 uk7Var = onaVar.H;
                    f = onaVar.P.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -onaVar.W, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + onaVar.a0, onaVar.e0));
                canvas.translate(f, 0.0f);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restoreToCount(save);
                return drawChild;
            case 9:
                boolean drawChild2 = super.drawChild(canvas, view, j);
                kxe kxeVar = (kxe) obj;
                aVar = ((e) kxeVar).actionBar;
                if (view == aVar) {
                    fo5Var = ((e) kxeVar).parentLayout;
                    if (fo5Var != null) {
                        fo5Var2 = ((e) kxeVar).parentLayout;
                        aVar2 = ((e) kxeVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) kxeVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) fo5Var2).o(canvas, ws7.d4, i);
                    }
                }
                return drawChild2;
            case 10:
                l6f l6fVar = (l6f) obj;
                if (view == l6fVar.e1 && l6fVar.isInPreviewMode()) {
                    ((ActionBarLayout) l6fVar.getParentLayout()).o(canvas, (int) (l6fVar.a0 * 255.0f), (int) (l6fVar.e1.getY() + l6fVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 14:
                if (!((c0g) obj).a || view.getTag() == c0g.r0) {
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
            case 4:
                p6b p6bVar = (p6b) obj;
                ImageReceiver imageReceiver = p6bVar.C0;
                xpa xpaVar = p6bVar.A0;
                if (p6bVar.B0 != null) {
                    canvas.save();
                    float e = p6bVar.z0.e(p6bVar.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, xpaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, of4.g(1.0f, e, 4.0f * e, 0.25f));
                    imageReceiver.g0(0.0f, 0.0f, (int) xpaVar.a, (int) xpaVar.b);
                    imageReceiver.g(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 13:
                int translationY = (int) ((r1.p1 - r1.u0) - getTranslationY());
                Drawable drawable = ((khf) obj).k1;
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
            case 13:
                khf khfVar = (khf) obj;
                if (motionEvent.getAction() != 0 || khfVar.p1 == 0 || motionEvent.getY() >= khfVar.p1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                khfVar.dismiss();
                return true;
            case 14:
                return ((c0g) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                exa exaVar = (exa) this.b;
                kl5 kl5Var = exaVar.i;
                if (kl5Var != null && kl5Var.d.getChildCount() >= 2 && exaVar.u != null && exaVar.n != null) {
                    View childAt = kl5Var.d.getChildAt(1);
                    float f = 0.0f;
                    float f2 = 0.0f;
                    while (childAt != null) {
                        if (childAt == exaVar.n) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) exaVar.u.getLayoutParams();
                            exaVar.u.setTranslationY(((f2 - exaVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - exaVar.u.getMeasuredHeight());
                            exaVar.u.q(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - exaVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - pm.M(12.0f));
                            break;
                        } else {
                            f += childAt.getLeft() - childAt.getScrollX();
                            f2 += childAt.getTop() - childAt.getScrollY();
                            childAt = childAt.getParent() instanceof View ? (View) childAt.getParent() : null;
                        }
                    }
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        ut5 ut5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                bib bibVar = (bib) obj;
                setPadding(bibVar.n, bibVar.h == 0 ? pm.M(8.0f) : pm.M(6.66f), bibVar.n, bibVar.h == 0 ? pm.M(6.66f) : pm.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 9:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                kxe kxeVar = (kxe) obj;
                aVar = ((e) kxeVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) kxeVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) kxeVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) kxeVar.s0.getLayoutParams()).topMargin = measuredHeight;
                kxeVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(kxeVar.u0, i, 0, i2, 0);
                break;
            case 10:
            case 11:
            default:
                super.onMeasure(i, i2);
                break;
            case 12:
                nef nefVar = (nef) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nefVar.b.getLayoutParams();
                int M = pm.M(16.0f);
                ut5Var = ((e) nefVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + ut5Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 13:
                return !((khf) this.b).L && super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        switch (this.a) {
            case 15:
                super.onWindowFocusChanged(z);
                if (z) {
                    ((m3g) this.b).r0(true);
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
            case 5:
                if (!((l7b) this.b).Z1) {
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
            case 11:
                super.setPressed(z);
                ((a61) this.b).c(z);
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
                super.setTranslationY(f);
                lwa lwaVar = ((zxa) obj).Y1;
                if (lwaVar != null && lwaVar.getVisibility() == 0) {
                    lwaVar.invalidate();
                    break;
                }
                break;
            case 7:
                neb nebVar = (neb) obj;
                if (getTranslationY() != f && nebVar.g1 != null) {
                    super.setTranslationY(f);
                    nebVar.g1.y();
                    break;
                }
                break;
            case 13:
                super.setTranslationY(f);
                ((khf) obj).z0();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 8:
                bib bibVar = (bib) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (bibVar.e != null) {
                        for (int i2 = 0; i2 < bibVar.e.getChildCount(); i2++) {
                            q14 q14Var = bibVar.e;
                            if (z2) {
                                aib aibVar = (aib) q14Var.getChildAt(i2);
                                Drawable drawable = aibVar.b;
                                if (drawable instanceof en) {
                                    ((en) drawable).b(aibVar);
                                }
                                aibVar.c = true;
                            } else {
                                aib aibVar2 = (aib) q14Var.getChildAt(i2);
                                Drawable drawable2 = aibVar2.b;
                                if (drawable2 instanceof en) {
                                    ((en) drawable2).o(aibVar2);
                                }
                                aibVar2.c = false;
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
    public kna(p6b p6bVar, Context context) {
        super(context);
        this.a = (byte) 4;
        this.b = p6bVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kna(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kna(ona onaVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = onaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }
}
