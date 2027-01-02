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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nia extends FrameLayout {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nia(Activity activity) {
        super(activity);
        this.a = (byte) 11;
        this.b = new u51(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                b6b b6bVar = (b6b) obj;
                if (b6bVar.H <= 0.0f || b6bVar.s == null) {
                    canvas2 = canvas;
                } else {
                    b6bVar.w.reset();
                    float width = getWidth() / b6bVar.n.getWidth();
                    b6bVar.w.postScale(width, width);
                    b6bVar.r.setLocalMatrix(b6bVar.w);
                    b6bVar.s.setAlpha((int) (b6bVar.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), b6bVar.s);
                }
                super.dispatchDraw(canvas2);
                break;
            case 7:
            default:
                super.dispatchDraw(canvas);
                break;
            case 8:
                tcb tcbVar = (tcb) obj;
                tcbVar.c(canvas);
                super.dispatchDraw(canvas);
                float f = tcbVar.j0.c;
                float f2 = tcbVar.i0.c;
                float f3 = f / 2.0f;
                float translationX = tcbVar.e.getTranslationX() + (f2 - f3) + tcbVar.e.getPaddingLeft();
                float paddingTop = tcbVar.e.getPaddingTop() + tcbVar.e.getTop();
                float min = Math.min(tcbVar.e.getTranslationX() + f2 + f3 + tcbVar.e.getPaddingLeft(), tcbVar.getWidth() - tcbVar.d.getPaddingRight());
                float bottom = tcbVar.e.getBottom();
                float f4 = tcbVar.a0.f(false, tcbVar.e.canScrollHorizontally(-1) ? 1.0f : 0.0f);
                if (f4 > 0.0f) {
                    int i = (int) translationX;
                    eve.z4.setBounds(i, (int) paddingTop, pm.M(32.0f) + i, (int) bottom);
                    eve.z4.setAlpha((int) (f4 * 255.0f));
                    eve.z4.draw(canvas);
                }
                float f5 = tcbVar.b0.f(false, tcbVar.e.canScrollHorizontally(1) ? 1.0f : 0.0f);
                if (f5 > 0.0f) {
                    int i2 = (int) min;
                    eve.y4.setBounds(i2 - pm.M(32.0f), (int) paddingTop, i2, (int) bottom);
                    eve.y4.setAlpha((int) (f5 * 255.0f));
                    eve.y4.draw(canvas);
                }
                canvas.restore();
                if (tcbVar.V.c < 1.0f) {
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
                ((b6b) this.b).onBackPressed();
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
                ria riaVar = (ria) obj;
                if (motionEvent.getActionMasked() != 0 || (!riaVar.h0 && motionEvent.getY() < riaVar.e0)) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                return false;
            case 3:
                if (((oxa) obj).x0) {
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
        hm5 hm5Var;
        hm5 hm5Var2;
        a aVar2;
        a aVar3;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ria riaVar = (ria) obj;
                if (riaVar.h0) {
                    fi7 fi7Var = riaVar.H;
                    f = riaVar.P.getX();
                    break;
                }
                f = 0.0f;
                int save = canvas.save();
                canvas.clipRect(Math.max(0.0f, f), -riaVar.W, Math.min(getWidth(), getWidth() + f), Math.min(getHeight() + riaVar.a0, riaVar.e0));
                canvas.translate(f, 0.0f);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restoreToCount(save);
                return drawChild;
            case 9:
                boolean drawChild2 = super.drawChild(canvas, view, j);
                oxe oxeVar = (oxe) obj;
                aVar = ((e) oxeVar).actionBar;
                if (view == aVar) {
                    hm5Var = ((e) oxeVar).parentLayout;
                    if (hm5Var != null) {
                        hm5Var2 = ((e) oxeVar).parentLayout;
                        aVar2 = ((e) oxeVar).actionBar;
                        if (aVar2.getVisibility() == 0) {
                            aVar3 = ((e) oxeVar).actionBar;
                            i = aVar3.getMeasuredHeight();
                        }
                        ((ActionBarLayout) hm5Var2).o(canvas, jq7.d4, i);
                    }
                }
                return drawChild2;
            case 10:
                n6f n6fVar = (n6f) obj;
                if (view == n6fVar.e1 && n6fVar.isInPreviewMode()) {
                    ((ActionBarLayout) n6fVar.getParentLayout()).o(canvas, (int) (n6fVar.a0 * 255.0f), (int) (n6fVar.e1.getY() + n6fVar.e1.getMeasuredHeight()));
                }
                return super.drawChild(canvas, view, j);
            case 14:
                if (!((yzf) obj).a || view.getTag() == yzf.r0) {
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
                p1b p1bVar = (p1b) obj;
                ImageReceiver imageReceiver = p1bVar.C0;
                ala alaVar = p1bVar.A0;
                if (p1bVar.B0 != null) {
                    canvas.save();
                    float e = p1bVar.z0.e(p1bVar.y0);
                    canvas.scale(1.0f - (e * 2.0f), 1.0f, alaVar.a / 2.0f, 0.0f);
                    canvas.skew(0.0f, vd4.g(1.0f, e, 4.0f * e, 0.25f));
                    imageReceiver.g0(0.0f, 0.0f, (int) alaVar.a, (int) alaVar.b);
                    imageReceiver.g(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 13:
                int translationY = (int) ((r1.p1 - r1.u0) - getTranslationY());
                Drawable drawable = ((jhf) obj).k1;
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
                jhf jhfVar = (jhf) obj;
                if (motionEvent.getAction() != 0 || jhfVar.p1 == 0 || motionEvent.getY() >= jhfVar.p1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                jhfVar.dismiss();
                return true;
            case 14:
                return ((yzf) obj).a || super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                hsa hsaVar = (hsa) this.b;
                mj5 mj5Var = hsaVar.i;
                if (mj5Var != null && mj5Var.d.getChildCount() >= 2 && hsaVar.u != null && hsaVar.n != null) {
                    View childAt = mj5Var.d.getChildAt(1);
                    float f = 0.0f;
                    float f2 = 0.0f;
                    while (childAt != null) {
                        if (childAt == hsaVar.n) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hsaVar.u.getLayoutParams();
                            hsaVar.u.setTranslationY(((f2 - hsaVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - hsaVar.u.getMeasuredHeight());
                            hsaVar.u.q(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - hsaVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - pm.M(12.0f));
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
        wr5 wr5Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                tcb tcbVar = (tcb) obj;
                setPadding(tcbVar.n, tcbVar.h == 0 ? pm.M(8.0f) : pm.M(6.66f), tcbVar.n, tcbVar.h == 0 ? pm.M(6.66f) : pm.M(8.0f));
                super.onMeasure(i, i2);
                break;
            case 9:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                oxe oxeVar = (oxe) obj;
                aVar = ((e) oxeVar).actionBar;
                measureChildWithMargins(aVar, i, 0, i2, 0);
                aVar2 = ((e) oxeVar).actionBar;
                int measuredHeight = aVar2.getMeasuredHeight();
                aVar3 = ((e) oxeVar).actionBar;
                if (aVar3.getVisibility() == 0) {
                    size2 -= measuredHeight;
                }
                ((FrameLayout.LayoutParams) oxeVar.s0.getLayoutParams()).topMargin = measuredHeight;
                oxeVar.s0.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                measureChildWithMargins(oxeVar.u0, i, 0, i2, 0);
                break;
            case 10:
            case 11:
            default:
                super.onMeasure(i, i2);
                break;
            case 12:
                mef mefVar = (mef) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mefVar.b.getLayoutParams();
                int M = pm.M(16.0f);
                wr5Var = ((e) mefVar).mSystemInsets;
                marginLayoutParams.bottomMargin = M + wr5Var.d;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 13:
                return !((jhf) this.b).L && super.onTouchEvent(motionEvent);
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
                    ((j3g) this.b).s0(true);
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
                if (!((i2b) this.b).Z1) {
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
                super.setTranslationY(f);
                ora oraVar = ((bta) obj).Y1;
                if (oraVar != null && oraVar.getVisibility() == 0) {
                    oraVar.invalidate();
                    break;
                }
                break;
            case 7:
                e9b e9bVar = (e9b) obj;
                if (getTranslationY() != f && e9bVar.g1 != null) {
                    super.setTranslationY(f);
                    e9bVar.g1.y();
                    break;
                }
                break;
            case 13:
                super.setTranslationY(f);
                ((jhf) obj).A0();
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
                tcb tcbVar = (tcb) this.b;
                boolean z = getVisibility() == i;
                super.setVisibility(i);
                if (!z) {
                    boolean z2 = i == 0;
                    if (tcbVar.e != null) {
                        for (int i2 = 0; i2 < tcbVar.e.getChildCount(); i2++) {
                            a04 a04Var = tcbVar.e;
                            if (z2) {
                                scb scbVar = (scb) a04Var.getChildAt(i2);
                                Drawable drawable = scbVar.b;
                                if (drawable instanceof en) {
                                    ((en) drawable).b(scbVar);
                                }
                                scbVar.c = true;
                            } else {
                                scb scbVar2 = (scb) a04Var.getChildAt(i2);
                                Drawable drawable2 = scbVar2.b;
                                if (drawable2 instanceof en) {
                                    ((en) drawable2).o(scbVar2);
                                }
                                scbVar2.c = false;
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
    public nia(p1b p1bVar, Context context) {
        super(context);
        this.a = (byte) 4;
        this.b = p1bVar;
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nia(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nia(ria riaVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.b = riaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }
}
