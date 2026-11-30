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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hw extends ra9 {
    public final /* synthetic */ byte f3 = 1;
    public final Object g3;
    public final /* synthetic */ KeyEvent.Callback h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(ol2 ol2Var, Activity activity) {
        super(activity, null);
        this.h3 = ol2Var;
        this.g3 = new cn3((byte) 8);
    }

    public final void C1(boolean z, int i, int i2, int i3, int i4) {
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

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.f3;
        KeyEvent.Callback callback = this.h3;
        Object obj = this.g3;
        switch (b) {
            case 0:
                HashSet hashSet = o.d1;
                ((o) obj).k();
                super.dispatchDraw(canvas);
                break;
            case 1:
                ol2 ol2Var = (ol2) callback;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (ol2Var.d * 255.0f), 31);
                canvas.save();
                float paddingLeft = getPaddingLeft();
                float width = getWidth() - getPaddingRight();
                canvas.clipRect(paddingLeft, 0.0f, width, getHeight());
                canvas.translate((1.0f - ol2Var.d) * width, 0.0f);
                super.dispatchDraw(canvas);
                canvas.restore();
                canvas.save();
                RectF rectF = hl.P;
                rectF.set(paddingLeft, 0.0f, hl.M(12.0f) + paddingLeft, getHeight());
                cn3 cn3Var = (cn3) obj;
                cn3Var.r(canvas, rectF, 0, ol2Var.d);
                rectF.set(width - hl.M(12.0f), 0.0f, width, getHeight());
                cn3Var.r(canvas, rectF, 2, ol2Var.d);
                canvas.restore();
                canvas.restore();
                break;
            default:
                Paint paint = (Paint) obj;
                xy3 xy3Var = (xy3) callback;
                mm mmVar = xy3Var.G1;
                if (mmVar != null && xy3Var.E1 >= 0 && xy3Var.F1 >= 0 && xy3Var.r1 != null && this.H) {
                    float e = mmVar.e(false, 0.0f);
                    if (e > 0.0f) {
                        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i2 = TLObject.FLAG_31;
                        for (int i3 = 0; i3 < getChildCount(); i3++) {
                            View childAt = getChildAt(i3);
                            int S = RecyclerView.S(childAt);
                            if (S != -1 && S >= xy3Var.E1 && S <= xy3Var.F1) {
                                i = Math.min(i, childAt.getTop() + ((int) childAt.getTranslationY()));
                                i2 = Math.max(i2, childAt.getBottom() + ((int) childAt.getTranslationY()));
                            }
                        }
                        if (i < i2) {
                            paint.setColor(xrb.p1(e, xrb.v0(xrb.Ce, this.o2)));
                            canvas.drawRect(0.0f, i, getMeasuredWidth(), i2, paint);
                        }
                        invalidate();
                    }
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 1:
                if (motionEvent.getX() > getPaddingLeft() && motionEvent.getX() < getWidth() - getPaddingRight()) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.f3) {
            case 2:
                return false;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        rw rwVar;
        switch (this.f3) {
            case 0:
                sw swVar = ((o) this.g3).L;
                if (swVar != null && (rwVar = swVar.c) != null) {
                    rwVar.invalidate();
                    break;
                }
                break;
            case 2:
                xy3 xy3Var = (xy3) this.h3;
                xy3Var.p1.a();
                xy3Var.b.invalidate();
                break;
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.f3) {
            case 2:
                super.onDetachedFromWindow();
                xy3 xy3Var = (xy3) this.h3;
                hm.release(xy3Var.b, (LongSparseArray<wl>) xy3Var.l1);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        m8 m8Var;
        switch (this.f3) {
            case 0:
                o oVar = (o) this.g3;
                if (oVar.d != null && oVar.b == null && (((m8Var = oVar.I) == null || !m8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    oVar.b = null;
                    oVar.d = null;
                    oVar.f = null;
                } else if (oVar.d != null && oVar.b != null && motionEvent.getAction() == 1 && (getAdapter() instanceof dx)) {
                    motionEvent2 = motionEvent;
                    o.i(oVar, (dx) getAdapter(), motionEvent2, oVar.f, oVar.d, 0, 0);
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
                cx2 e = cx2.e();
                xy3 xy3Var = (xy3) this.h3;
                return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, xy3Var.q1, xy3Var.H1, this.o2);
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.f3;
        KeyEvent.Callback callback = this.h3;
        switch (b) {
            case 0:
                C1(z, i, i2, i3, i4);
                ((m) callback).K = -1.0f;
                break;
            case 1:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((xy3) callback).p1.a();
                break;
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.f3) {
            case 2:
                View.MeasureSpec.getSize(i);
                ((xy3) this.h3).x1.x1(40);
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        m8 m8Var;
        switch (this.f3) {
            case 0:
                o oVar = (o) this.g3;
                if (oVar.d != null && oVar.b == null && (((m8Var = oVar.I) == null || !m8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    oVar.b = null;
                    oVar.d = null;
                    oVar.f = null;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(xy3 xy3Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.h3 = xy3Var;
        this.g3 = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(m mVar, Activity activity) {
        super(activity, null);
        this.h3 = mVar;
        this.g3 = mVar.M;
    }
}
