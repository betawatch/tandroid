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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dx extends ye9 {
    public final /* synthetic */ byte g3 = 1;
    public final Object h3;
    public final /* synthetic */ KeyEvent.Callback i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx(en2 en2Var, Activity activity) {
        super(activity, null);
        this.i3 = en2Var;
        this.h3 = new wo3((byte) 8);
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

    @Override // ye9, android.view.ViewGroup, android.view.View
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
                en2 en2Var = (en2) callback;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (en2Var.d * 255.0f), 31);
                canvas.save();
                float paddingLeft = getPaddingLeft();
                float width = getWidth() - getPaddingRight();
                canvas.clipRect(paddingLeft, 0.0f, width, getHeight());
                canvas.translate((1.0f - en2Var.d) * width, 0.0f);
                super.dispatchDraw(canvas);
                canvas.restore();
                canvas.save();
                RectF rectF = am.P;
                rectF.set(paddingLeft, 0.0f, am.M(12.0f) + paddingLeft, getHeight());
                wo3 wo3Var = (wo3) obj;
                wo3Var.r(canvas, rectF, 0, en2Var.d);
                rectF.set(width - am.M(12.0f), 0.0f, width, getHeight());
                wo3Var.r(canvas, rectF, 2, en2Var.d);
                canvas.restore();
                canvas.restore();
                break;
            default:
                Paint paint = (Paint) obj;
                w04 w04Var = (w04) callback;
                fn fnVar = w04Var.C1;
                if (fnVar != null && w04Var.A1 >= 0 && w04Var.B1 >= 0 && w04Var.n1 != null && this.H) {
                    float e = fnVar.e(false, 0.0f);
                    if (e > 0.0f) {
                        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i2 = TLObject.FLAG_31;
                        for (int i3 = 0; i3 < getChildCount(); i3++) {
                            View childAt = getChildAt(i3);
                            int S = RecyclerView.S(childAt);
                            if (S != -1 && S >= w04Var.A1 && S <= w04Var.B1) {
                                i = Math.min(i, childAt.getTop() + ((int) childAt.getTranslationY()));
                                i2 = Math.max(i2, childAt.getBottom() + ((int) childAt.getTranslationY()));
                            }
                        }
                        if (i < i2) {
                            paint.setColor(jwb.r1(e, jwb.w0(jwb.Ce, this.o2)));
                            canvas.drawRect(0.0f, i, getMeasuredWidth(), i2, paint);
                        }
                        invalidate();
                    }
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ye9, android.view.ViewGroup, android.view.View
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

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.g3) {
            case 2:
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        nx nxVar;
        switch (this.g3) {
            case 0:
                ox oxVar = ((o) this.h3).L;
                if (oxVar != null && (nxVar = oxVar.c) != null) {
                    nxVar.invalidate();
                    break;
                }
                break;
            case 2:
                w04 w04Var = (w04) this.i3;
                w04Var.l1.a();
                w04Var.b.invalidate();
                break;
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.g3) {
            case 2:
                super.onDetachedFromWindow();
                w04 w04Var = (w04) this.i3;
                an.release(w04Var.b, (LongSparseArray<pm>) w04Var.h1);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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
                } else if (oVar.d != null && oVar.b != null && motionEvent.getAction() == 1 && (getAdapter() instanceof zx)) {
                    motionEvent2 = motionEvent;
                    o.i(oVar, (zx) getAdapter(), motionEvent2, oVar.f, oVar.d, 0, 0);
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
                vy2 e = vy2.e();
                w04 w04Var = (w04) this.i3;
                return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, w04Var.m1, w04Var.D1, this.o2);
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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
                ((w04) callback).l1.a();
                break;
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.g3) {
            case 2:
                View.MeasureSpec.getSize(i);
                ((w04) this.i3).t1.x1(40);
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.View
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx(w04 w04Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.i3 = w04Var;
        this.h3 = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx(m mVar, Activity activity) {
        super(activity, null);
        this.i3 = mVar;
        this.h3 = mVar.M;
    }
}
