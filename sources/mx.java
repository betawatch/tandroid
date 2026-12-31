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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mx extends rb9 {
    public final /* synthetic */ byte i3 = 4;
    public final Object j3;
    public final /* synthetic */ KeyEvent.Callback k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx(ml2 ml2Var, Activity activity) {
        super(activity, null);
        this.k3 = ml2Var;
        this.j3 = new oh2((byte) 20);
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

    @Override // rb9
    public final boolean L0(float f) {
        switch (this.i3) {
            case 4:
                return f >= ((float) (pm.M(58.0f) + ((edf) this.k3).I));
            default:
                return super.L0(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    @Override // rb9, android.view.ViewGroup, android.view.View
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
                ml2 ml2Var = (ml2) callback;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (ml2Var.d * 255.0f), 31);
                canvas.save();
                float paddingLeft = getPaddingLeft();
                float width = getWidth() - getPaddingRight();
                canvas.clipRect(paddingLeft, 0.0f, width, getHeight());
                canvas.translate((1.0f - ml2Var.d) * width, 0.0f);
                super.dispatchDraw(canvas);
                canvas.restore();
                canvas.save();
                RectF rectF = pm.P;
                rectF.set(paddingLeft, 0.0f, pm.M(12.0f) + paddingLeft, getHeight());
                oh2 oh2Var = (oh2) obj;
                oh2Var.l(canvas, rectF, 0, ml2Var.d);
                rectF.set(width - pm.M(12.0f), 0.0f, width, getHeight());
                oh2Var.l(canvas, rectF, 2, ml2Var.d);
                canvas.restore();
                canvas.restore();
                break;
            case 2:
                Paint paint = (Paint) obj;
                l04 l04Var = (l04) callback;
                un unVar = l04Var.F1;
                if (unVar != null && l04Var.D1 >= 0 && l04Var.E1 >= 0 && l04Var.q1 != null && this.K) {
                    float f2 = unVar.f(false, 0.0f);
                    if (f2 > 0.0f) {
                        int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i3 = TLObject.FLAG_31;
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            View childAt = getChildAt(i4);
                            int U = RecyclerView.U(childAt);
                            if (U != -1 && U >= l04Var.D1 && U <= l04Var.E1) {
                                i2 = Math.min(i2, childAt.getTop() + ((int) childAt.getTranslationY()));
                                i3 = Math.max(i3, childAt.getBottom() + ((int) childAt.getTranslationY()));
                            }
                        }
                        if (i2 < i3) {
                            paint.setColor(ave.q1(f2, ave.u0(ave.we, this.r2)));
                            canvas.drawRect(0.0f, i2, getMeasuredWidth(), i3, paint);
                        }
                        invalidate();
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj;
                rd5 rd5Var = (rd5) callback;
                RectF rectF2 = rd5Var.o2;
                LongSparseIntArray longSparseIntArray2 = rd5Var.q4;
                hd5 hd5Var = rd5Var.P1;
                float f3 = Float.MAX_VALUE;
                boolean z2 = hd5Var.K != Float.MAX_VALUE;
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
                    rc9 J = J(childAt2);
                    if (J != null) {
                        int i7 = J.f;
                        z = z2;
                        if (i7 != 3 && i7 != 4 && i7 != 5 && i7 != 6 && i7 != 7) {
                            if (i7 == 1) {
                                View view = J.a;
                                if (view instanceof vf5) {
                                    vf5 vf5Var = (vf5) view;
                                    i = childCount;
                                    longSparseIntArray2.append(vf5Var.getPeerId(), 1);
                                    if (longSparseIntArray.get(vf5Var.getPeerId(), 0) == 0) {
                                        z3 = true;
                                    } else {
                                        longSparseIntArray.delete(vf5Var.getPeerId());
                                    }
                                    if (z) {
                                        f4 = Math.max(f4, childAt2.getY() + childAt2.getMeasuredHeight());
                                        f3 = Math.min(f3, Math.max(0.0f, childAt2.getY()));
                                    } else if (!hd5Var.I.contains(J)) {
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
                    rd5Var.I1();
                }
                if (z4) {
                    float f5 = hd5Var.K;
                    float f6 = hd5Var.F;
                    float f7 = 1.0f - f6;
                    f = (f3 * f6) + (f5 * f7);
                    f4 = (f4 * f6) + (f7 * hd5Var.J);
                } else {
                    f = f3;
                }
                if (f3 != Float.MAX_VALUE) {
                    rectF2.set((getMeasuredWidth() - (pm.S1() ? Math.min(pm.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r5, Math.min(getMeasuredHeight() - getTranslationY(), f4));
                    canvas.drawRoundRect(rectF2, pm.M(13.0f), pm.M(13.0f), rd5Var.v2);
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

    @Override // rb9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getX() > getPaddingLeft() && motionEvent.getX() < getWidth() - getPaddingRight()) {
                    break;
                }
                break;
            case 4:
                ((edf) this.k3).J = true;
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 3:
                if (view != ((rd5) this.k3).L4) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 2:
                super.onDetachedFromWindow();
                l04 l04Var = (l04) this.k3;
                pn.release(l04Var.b, (LongSparseArray<en>) l04Var.k1);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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
                } else if (lVar.d != null && lVar.b != null && motionEvent.getAction() == 1 && (getAdapter() instanceof iy)) {
                    motionEvent2 = motionEvent;
                    l.i(lVar, (iy) getAdapter(), motionEvent2, lVar.f, lVar.d, 0, 0);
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
                zw2 e = zw2.e();
                l04 l04Var = (l04) this.k3;
                return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, l04Var.p1, l04Var.G1, this.r2);
            case 3:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 4:
                return super.onInterceptTouchEvent(motionEvent) || ((bdf) obj).d(this, motionEvent);
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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
                ((l04) callback).o1.a();
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                hd5 hd5Var = ((rd5) callback).P1;
                HashSet hashSet = hd5Var.I;
                rd5 rd5Var = hd5Var.L;
                HashSet hashSet2 = hd5Var.H;
                if (hd5Var.G == null) {
                    hashSet2.clear();
                    hashSet2.addAll(hd5Var.q);
                    hashSet.clear();
                    hashSet.addAll(hd5Var.p);
                    hd5Var.J = 0.0f;
                    hd5Var.K = Float.MAX_VALUE;
                    if (!hashSet2.isEmpty() || !hashSet.isEmpty()) {
                        mx mxVar = rd5Var.I1;
                        int childCount = mxVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = mxVar.getChildAt(i6);
                            rc9 J = mxVar.J(childAt);
                            if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                                hd5Var.J = Math.max(hd5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                                hd5Var.K = Math.min(hd5Var.K, Math.max(0.0f, childAt.getY()));
                            }
                        }
                        hd5Var.F = 0.0f;
                        mxVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 2:
                View.MeasureSpec.getSize(i);
                ((l04) this.k3).w1.x1(40);
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                if (((edf) this.k3).P == null) {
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
                l04 l04Var = (l04) this.k3;
                l04Var.o1.a();
                l04Var.b.invalidate();
                break;
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.i3) {
            case 4:
                if (!((edf) this.k3).L) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // rb9, android.view.View
    public final void setVisibility(int i) {
        switch (this.i3) {
            case 3:
                if (getVisibility() != i) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt = getChildAt(i2);
                        if (childAt instanceof xd5) {
                            ((rd5) this.k3).z0((xd5) childAt, childAt.isAttachedToWindow() && i == 0);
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
    public mx(edf edfVar, Context context, bdf bdfVar) {
        super(context, null);
        this.k3 = edfVar;
        this.j3 = bdfVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx(l04 l04Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.k3 = l04Var;
        this.j3 = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx(rd5 rd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.k3 = rd5Var;
        this.j3 = new LongSparseIntArray();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx(k kVar, Activity activity) {
        super(activity, null);
        this.k3 = kVar;
        this.j3 = kVar.P;
    }
}
