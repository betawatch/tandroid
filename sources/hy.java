// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hy extends uo9 {
    public final /* synthetic */ byte i3 = 2;
    public final Object j3;
    public final /* synthetic */ KeyEvent.Callback k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy(vp2 vp2Var, Activity activity) {
        super(activity, null);
        this.k3 = vp2Var;
        this.j3 = new b73((byte) 13);
    }

    public final void H1(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 90 && childAt.getBottom() < getMeasuredHeight()) {
                int measuredHeight = getMeasuredHeight();
                childAt.layout(0, measuredHeight - childAt.getMeasuredHeight(), childAt.getMeasuredWidth(), measuredHeight);
                return;
            }
        }
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.i3;
        KeyEvent.Callback callback = this.k3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                HashSet hashSet = o.g1;
                ((o) obj).k();
                super.dispatchDraw(canvas);
                break;
            case 1:
                vp2 vp2Var = (vp2) callback;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (vp2Var.d * 255.0f), 31);
                canvas.save();
                float paddingLeft = getPaddingLeft();
                float width = getWidth() - getPaddingRight();
                canvas.clipRect(paddingLeft, 0.0f, width, getHeight());
                canvas.translate((1.0f - vp2Var.d) * width, 0.0f);
                super.dispatchDraw(canvas);
                canvas.restore();
                canvas.save();
                RectF rectF = cn.P;
                rectF.set(paddingLeft, 0.0f, cn.M(12.0f) + paddingLeft, getHeight());
                b73 b73Var = (b73) obj;
                b73Var.l(canvas, rectF, 0, vp2Var.d);
                rectF.set(width - cn.M(12.0f), 0.0f, width, getHeight());
                b73Var.l(canvas, rectF, 2, vp2Var.d);
                canvas.restore();
                canvas.restore();
                break;
            default:
                Paint paint = (Paint) obj;
                o54 o54Var = (o54) callback;
                io ioVar = o54Var.F1;
                if (ioVar != null && o54Var.D1 >= 0 && o54Var.E1 >= 0 && o54Var.q1 != null && this.K) {
                    float f = ioVar.f(false, 0.0f);
                    if (f > 0.0f) {
                        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i2 = TLObject.FLAG_31;
                        for (int i3 = 0; i3 < getChildCount(); i3++) {
                            View childAt = getChildAt(i3);
                            int U = RecyclerView.U(childAt);
                            if (U != -1 && U >= o54Var.D1 && U <= o54Var.E1) {
                                i = Math.min(i, childAt.getTop() + ((int) childAt.getTranslationY()));
                                i2 = Math.max(i2, childAt.getBottom() + ((int) childAt.getTranslationY()));
                            }
                        }
                        if (i < i2) {
                            paint.setColor(l8c.q1(f, l8c.u0(l8c.we, this.r2)));
                            canvas.drawRect(0.0f, i, getMeasuredWidth(), i2, paint);
                        }
                        invalidate();
                    }
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getX() > getPaddingLeft() && motionEvent.getX() < getWidth() - getPaddingRight()) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 2:
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 2:
                super.onDetachedFromWindow();
                o54 o54Var = (o54) this.k3;
                co.release(o54Var.b, (LongSparseArray<rn>) o54Var.k1);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        o8 o8Var;
        switch (this.i3) {
            case 0:
                o oVar = (o) this.j3;
                if (oVar.d != null && oVar.b == null && (((o8Var = oVar.L) == null || !o8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    oVar.b = null;
                    oVar.d = null;
                    oVar.f = null;
                } else if (oVar.d != null && oVar.b != null && motionEvent.getAction() == 1 && (getAdapter() instanceof dz)) {
                    motionEvent2 = motionEvent;
                    o.i(oVar, (dz) getAdapter(), motionEvent2, oVar.f, oVar.d, 0, 0);
                    return super.onInterceptTouchEvent(motionEvent2);
                }
                motionEvent2 = motionEvent;
                return super.onInterceptTouchEvent(motionEvent2);
            case 1:
                if (motionEvent.getX() <= getPaddingLeft() || motionEvent.getX() >= getWidth() - getPaddingRight()) {
                    return false;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                return super.onInterceptTouchEvent(motionEvent);
            default:
                p13 e = p13.e();
                o54 o54Var = (o54) this.k3;
                return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, o54Var.p1, o54Var.G1, this.r2);
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.i3;
        KeyEvent.Callback callback = this.k3;
        switch (b) {
            case 0:
                H1(z, i, i2, i3, i4);
                ((m) callback).N = -1.0f;
                break;
            case 1:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((o54) callback).o1.a();
                break;
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 2:
                View.MeasureSpec.getSize(i);
                ((o54) this.k3).w1.x1(40);
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o8 o8Var;
        switch (this.i3) {
            case 0:
                o oVar = (o) this.j3;
                if (oVar.d != null && oVar.b == null && (((o8Var = oVar.L) == null || !o8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    oVar.b = null;
                    oVar.d = null;
                    oVar.f = null;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        ry ryVar;
        switch (this.i3) {
            case 0:
                sy syVar = ((o) this.j3).O;
                if (syVar != null && (ryVar = syVar.c) != null) {
                    ryVar.invalidate();
                    break;
                }
                break;
            case 2:
                o54 o54Var = (o54) this.k3;
                o54Var.o1.a();
                o54Var.b.invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy(o54 o54Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.k3 = o54Var;
        this.j3 = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy(m mVar, Activity activity) {
        super(activity, null);
        this.k3 = mVar;
        this.j3 = mVar.P;
    }
}
