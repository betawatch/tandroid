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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ex extends eg9 {
    public final /* synthetic */ byte g3 = 2;
    public final Object h3;
    public final /* synthetic */ KeyEvent.Callback i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex(qn2 qn2Var, Activity activity) {
        super(activity, null);
        this.i3 = qn2Var;
        this.h3 = new lp3((byte) 8);
    }

    public final void G1(boolean z, int i, int i2, int i3, int i4) {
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

    @Override // eg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.g3;
        KeyEvent.Callback callback = this.i3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                HashSet hashSet = o.d1;
                ((o) obj).k();
                super.dispatchDraw(canvas);
                break;
            case 1:
                qn2 qn2Var = (qn2) callback;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (qn2Var.d * 255.0f), 31);
                canvas.save();
                float paddingLeft = getPaddingLeft();
                float width = getWidth() - getPaddingRight();
                canvas.clipRect(paddingLeft, 0.0f, width, getHeight());
                canvas.translate((1.0f - qn2Var.d) * width, 0.0f);
                super.dispatchDraw(canvas);
                canvas.restore();
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(paddingLeft, 0.0f, bm.M(12.0f) + paddingLeft, getHeight());
                lp3 lp3Var = (lp3) obj;
                lp3Var.q(canvas, rectF, 0, qn2Var.d);
                rectF.set(width - bm.M(12.0f), 0.0f, width, getHeight());
                lp3Var.q(canvas, rectF, 2, qn2Var.d);
                canvas.restore();
                canvas.restore();
                break;
            default:
                Paint paint = (Paint) obj;
                m14 m14Var = (m14) callback;
                gn gnVar = m14Var.C1;
                if (gnVar != null && m14Var.A1 >= 0 && m14Var.B1 >= 0 && m14Var.n1 != null && this.H) {
                    float e = gnVar.e(false, 0.0f);
                    if (e > 0.0f) {
                        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i2 = TLObject.FLAG_31;
                        for (int i3 = 0; i3 < getChildCount(); i3++) {
                            View childAt = getChildAt(i3);
                            int T = RecyclerView.T(childAt);
                            if (T != -1 && T >= m14Var.A1 && T <= m14Var.B1) {
                                i = Math.min(i, childAt.getTop() + ((int) childAt.getTranslationY()));
                                i2 = Math.max(i2, childAt.getBottom() + ((int) childAt.getTranslationY()));
                            }
                        }
                        if (i < i2) {
                            paint.setColor(eyb.p1(e, eyb.u0(eyb.we, this.o2)));
                            canvas.drawRect(0.0f, i, getMeasuredWidth(), i2, paint);
                        }
                        invalidate();
                    }
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // eg9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 1:
                if (motionEvent.getX() > getPaddingLeft() && motionEvent.getX() < getWidth() - getPaddingRight()) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.g3) {
            case 2:
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.g3) {
            case 2:
                super.onDetachedFromWindow();
                m14 m14Var = (m14) this.i3;
                bn.release(m14Var.b, (LongSparseArray<qm>) m14Var.h1);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        o8 o8Var;
        switch (this.g3) {
            case 0:
                o oVar = (o) this.h3;
                if (oVar.d != null && oVar.b == null && (((o8Var = oVar.I) == null || !o8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    oVar.b = null;
                    oVar.d = null;
                    oVar.f = null;
                } else if (oVar.d != null && oVar.b != null && motionEvent.getAction() == 1 && (getAdapter() instanceof ay)) {
                    motionEvent2 = motionEvent;
                    o.i(oVar, (ay) getAdapter(), motionEvent2, oVar.f, oVar.d, 0, 0);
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
                iz2 e = iz2.e();
                m14 m14Var = (m14) this.i3;
                return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, m14Var.m1, m14Var.D1, this.o2);
        }
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.g3;
        KeyEvent.Callback callback = this.i3;
        switch (b) {
            case 0:
                G1(z, i, i2, i3, i4);
                ((m) callback).K = -1.0f;
                break;
            case 1:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((m14) callback).l1.a();
                break;
        }
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.g3) {
            case 2:
                View.MeasureSpec.getSize(i);
                ((m14) this.i3).t1.x1(40);
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o8 o8Var;
        switch (this.g3) {
            case 0:
                o oVar = (o) this.h3;
                if (oVar.d != null && oVar.b == null && (((o8Var = oVar.I) == null || !o8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    oVar.b = null;
                    oVar.d = null;
                    oVar.f = null;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        ox oxVar;
        switch (this.g3) {
            case 0:
                px pxVar = ((o) this.h3).L;
                if (pxVar != null && (oxVar = pxVar.c) != null) {
                    oxVar.invalidate();
                    break;
                }
                break;
            case 2:
                m14 m14Var = (m14) this.i3;
                m14Var.l1.a();
                m14Var.b.invalidate();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex(m14 m14Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.i3 = m14Var;
        this.h3 = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex(m mVar, Activity activity) {
        super(activity, null);
        this.i3 = mVar;
        this.h3 = mVar.M;
    }
}
