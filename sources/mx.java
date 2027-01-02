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
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mx extends a89 {
    public final /* synthetic */ byte i3 = 4;
    public final Object j3;
    public final /* synthetic */ KeyEvent.Callback k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx(qk2 qk2Var, Activity activity) {
        super(activity, null);
        this.k3 = qk2Var;
        this.j3 = new qg2((byte) 21);
    }

    public final void I1(boolean z, int i, int i2, int i3, int i4) {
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

    @Override // a89
    public final boolean L0(float f) {
        switch (this.i3) {
            case 4:
                return f >= ((float) (pm.M(58.0f) + ((ddf) this.k3).I));
            default:
                return super.L0(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    @Override // a89, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        int i;
        byte b = this.i3;
        KeyEvent.Callback callback = this.k3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                HashSet hashSet = l.g1;
                ((l) obj).k();
                super.dispatchDraw(canvas);
                break;
            case 1:
                qk2 qk2Var = (qk2) callback;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (qk2Var.d * 255.0f), 31);
                canvas.save();
                float paddingLeft = getPaddingLeft();
                float width = getWidth() - getPaddingRight();
                canvas.clipRect(paddingLeft, 0.0f, width, getHeight());
                canvas.translate((1.0f - qk2Var.d) * width, 0.0f);
                super.dispatchDraw(canvas);
                canvas.restore();
                canvas.save();
                RectF rectF = pm.P;
                rectF.set(paddingLeft, 0.0f, pm.M(12.0f) + paddingLeft, getHeight());
                qg2 qg2Var = (qg2) obj;
                qg2Var.l(canvas, rectF, 0, qk2Var.d);
                rectF.set(width - pm.M(12.0f), 0.0f, width, getHeight());
                qg2Var.l(canvas, rectF, 2, qk2Var.d);
                canvas.restore();
                canvas.restore();
                break;
            case 2:
                Paint paint = (Paint) obj;
                wy3 wy3Var = (wy3) callback;
                un unVar = wy3Var.F1;
                if (unVar != null && wy3Var.D1 >= 0 && wy3Var.E1 >= 0 && wy3Var.q1 != null && this.K) {
                    float f2 = unVar.f(false, 0.0f);
                    if (f2 > 0.0f) {
                        int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i3 = TLObject.FLAG_31;
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            View childAt = getChildAt(i4);
                            int U = RecyclerView.U(childAt);
                            if (U != -1 && U >= wy3Var.D1 && U <= wy3Var.E1) {
                                i2 = Math.min(i2, childAt.getTop() + ((int) childAt.getTranslationY()));
                                i3 = Math.max(i3, childAt.getBottom() + ((int) childAt.getTranslationY()));
                            }
                        }
                        if (i2 < i3) {
                            paint.setColor(eve.q1(f2, eve.u0(eve.we, this.r2)));
                            canvas.drawRect(0.0f, i2, getMeasuredWidth(), i3, paint);
                        }
                        invalidate();
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj;
                vb5 vb5Var = (vb5) callback;
                RectF rectF2 = vb5Var.o2;
                LongSparseIntArray longSparseIntArray2 = vb5Var.q4;
                lb5 lb5Var = vb5Var.P1;
                float f3 = Float.MAX_VALUE;
                boolean z2 = lb5Var.K != Float.MAX_VALUE;
                longSparseIntArray.clear();
                for (int i5 = 0; i5 < longSparseIntArray2.size(); i5++) {
                    longSparseIntArray.put(longSparseIntArray2.keyAt(i5), 1);
                }
                longSparseIntArray2.clear();
                int childCount = getChildCount();
                float f4 = 0.0f;
                int i6 = 0;
                boolean z3 = false;
                while (i6 < childCount) {
                    View childAt2 = getChildAt(i6);
                    z89 J = J(childAt2);
                    if (J != null) {
                        int i7 = J.f;
                        z = z2;
                        if (i7 != 3 && i7 != 4 && i7 != 5 && i7 != 6 && i7 != 7) {
                            if (i7 == 1) {
                                View view = J.a;
                                if (view instanceof zd5) {
                                    zd5 zd5Var = (zd5) view;
                                    i = childCount;
                                    longSparseIntArray2.append(zd5Var.getPeerId(), 1);
                                    if (longSparseIntArray.get(zd5Var.getPeerId(), 0) == 0) {
                                        z3 = true;
                                    } else {
                                        longSparseIntArray.delete(zd5Var.getPeerId());
                                    }
                                    if (z) {
                                        f4 = Math.max(f4, childAt2.getY() + childAt2.getMeasuredHeight());
                                        f3 = Math.min(f3, Math.max(0.0f, childAt2.getY()));
                                    } else if (!lb5Var.I.contains(J)) {
                                        f3 = Math.min(f3, Math.max(0, childAt2.getTop()));
                                        f4 = Math.max(f4, childAt2.getBottom());
                                    }
                                    i6++;
                                    z2 = z;
                                    childCount = i;
                                }
                            }
                            i = childCount;
                            if (z) {
                            }
                            i6++;
                            z2 = z;
                            childCount = i;
                        }
                    } else {
                        z = z2;
                    }
                    i = childCount;
                    i6++;
                    z2 = z;
                    childCount = i;
                }
                boolean z4 = z2;
                if (longSparseIntArray.size() > 0) {
                    z3 = true;
                }
                if (z3) {
                    vb5Var.I1();
                }
                if (z4) {
                    float f5 = lb5Var.K;
                    float f6 = lb5Var.F;
                    float f7 = 1.0f - f6;
                    f = (f3 * f6) + (f5 * f7);
                    f4 = (f4 * f6) + (f7 * lb5Var.J);
                } else {
                    f = f3;
                }
                if (f3 != Float.MAX_VALUE) {
                    rectF2.set((getMeasuredWidth() - (pm.S1() ? Math.min(pm.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r5, Math.min(getMeasuredHeight() - getTranslationY(), f4));
                    canvas.drawRoundRect(rectF2, pm.M(13.0f), pm.M(13.0f), vb5Var.v2);
                }
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getX() > getPaddingLeft() && motionEvent.getX() < getWidth() - getPaddingRight()) {
                    break;
                }
                break;
            case 4:
                ((ddf) this.k3).J = true;
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 3:
                if (view != ((vb5) this.k3).L4) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 2:
                super.onDetachedFromWindow();
                wy3 wy3Var = (wy3) this.k3;
                pn.release(wy3Var.b, (LongSparseArray<en>) wy3Var.k1);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        o8 o8Var;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                l lVar = (l) obj;
                if (lVar.d != null && lVar.b == null && (((o8Var = lVar.L) == null || !o8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    lVar.b = null;
                    lVar.d = null;
                    lVar.f = null;
                } else if (lVar.d != null && lVar.b != null && motionEvent.getAction() == 1 && (getAdapter() instanceof hy)) {
                    motionEvent2 = motionEvent;
                    l.i(lVar, (hy) getAdapter(), motionEvent2, lVar.f, lVar.d, 0, 0);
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
            case 2:
                aw2 e = aw2.e();
                wy3 wy3Var = (wy3) this.k3;
                return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, wy3Var.p1, wy3Var.G1, this.r2);
            case 3:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 4:
                return super.onInterceptTouchEvent(motionEvent) || ((i13) obj).g(this, motionEvent);
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        byte b = this.i3;
        KeyEvent.Callback callback = this.k3;
        switch (b) {
            case 0:
                I1(z, i, i2, i3, i4);
                ((k) callback).N = -1.0f;
                break;
            case 1:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((wy3) callback).o1.a();
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                lb5 lb5Var = ((vb5) callback).P1;
                HashSet hashSet = lb5Var.I;
                vb5 vb5Var = lb5Var.L;
                HashSet hashSet2 = lb5Var.H;
                if (lb5Var.G == null) {
                    hashSet2.clear();
                    hashSet2.addAll(lb5Var.q);
                    hashSet.clear();
                    hashSet.addAll(lb5Var.p);
                    lb5Var.J = 0.0f;
                    lb5Var.K = Float.MAX_VALUE;
                    if (!hashSet2.isEmpty() || !hashSet.isEmpty()) {
                        mx mxVar = vb5Var.I1;
                        int childCount = mxVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = mxVar.getChildAt(i6);
                            z89 J = mxVar.J(childAt);
                            if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                                lb5Var.J = Math.max(lb5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                                lb5Var.K = Math.min(lb5Var.K, Math.max(0.0f, childAt.getY()));
                            }
                        }
                        lb5Var.F = 0.0f;
                        mxVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 2:
                View.MeasureSpec.getSize(i);
                ((wy3) this.k3).w1.x1(40);
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o8 o8Var;
        switch (this.i3) {
            case 0:
                l lVar = (l) this.j3;
                if (lVar.d != null && lVar.b == null && (((o8Var = lVar.L) == null || !o8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    lVar.b = null;
                    lVar.d = null;
                    lVar.f = null;
                }
                break;
            case 4:
                if (((ddf) this.k3).P == null) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        vx vxVar;
        switch (this.i3) {
            case 0:
                wx wxVar = ((l) this.j3).O;
                if (wxVar != null && (vxVar = wxVar.c) != null) {
                    vxVar.invalidate();
                    break;
                }
                break;
            case 2:
                wy3 wy3Var = (wy3) this.k3;
                wy3Var.o1.a();
                wy3Var.b.invalidate();
                break;
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.i3) {
            case 4:
                if (!((ddf) this.k3).L) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // a89, android.view.View
    public final void setVisibility(int i) {
        switch (this.i3) {
            case 3:
                if (getVisibility() != i) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt = getChildAt(i2);
                        if (childAt instanceof bc5) {
                            ((vb5) this.k3).A0((bc5) childAt, childAt.isAttachedToWindow() && i == 0);
                        }
                    }
                }
                super.setVisibility(i);
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx(ddf ddfVar, Context context, i13 i13Var) {
        super(context, null);
        this.k3 = ddfVar;
        this.j3 = i13Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx(wy3 wy3Var, Context context, ave aveVar) {
        super(context, aveVar);
        this.k3 = wy3Var;
        this.j3 = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx(vb5 vb5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.k3 = vb5Var;
        this.j3 = new LongSparseIntArray();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx(k kVar, Activity activity) {
        super(activity, null);
        this.k3 = kVar;
        this.j3 = kVar.P;
    }
}
