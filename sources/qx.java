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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qx extends kf9 {
    public final /* synthetic */ byte i3 = 2;
    public final Object j3;
    public final /* synthetic */ KeyEvent.Callback k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx(ym2 ym2Var, Activity activity) {
        super(activity, null);
        this.k3 = ym2Var;
        this.j3 = new bl2((byte) 17);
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

    @Override // kf9
    public final boolean L0(float f) {
        switch (this.i3) {
            case 4:
                return f >= ((float) (nm.M(58.0f) + ((g1f) this.k3).I));
            default:
                return super.L0(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    @Override // kf9, android.view.ViewGroup, android.view.View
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
                ym2 ym2Var = (ym2) callback;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (ym2Var.d * 255.0f), 31);
                canvas.save();
                float paddingLeft = getPaddingLeft();
                float width = getWidth() - getPaddingRight();
                canvas.clipRect(paddingLeft, 0.0f, width, getHeight());
                canvas.translate((1.0f - ym2Var.d) * width, 0.0f);
                super.dispatchDraw(canvas);
                canvas.restore();
                canvas.save();
                RectF rectF = nm.P;
                rectF.set(paddingLeft, 0.0f, nm.M(12.0f) + paddingLeft, getHeight());
                bl2 bl2Var = (bl2) obj;
                bl2Var.l(canvas, rectF, 0, ym2Var.d);
                rectF.set(width - nm.M(12.0f), 0.0f, width, getHeight());
                bl2Var.l(canvas, rectF, 2, ym2Var.d);
                canvas.restore();
                canvas.restore();
                break;
            case 2:
                Paint paint = (Paint) obj;
                e24 e24Var = (e24) callback;
                sn snVar = e24Var.F1;
                if (snVar != null && e24Var.D1 >= 0 && e24Var.E1 >= 0 && e24Var.q1 != null && this.K) {
                    float f2 = snVar.f(false, 0.0f);
                    if (f2 > 0.0f) {
                        int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i3 = TLObject.FLAG_31;
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            View childAt = getChildAt(i4);
                            int U = RecyclerView.U(childAt);
                            if (U != -1 && U >= e24Var.D1 && U <= e24Var.E1) {
                                i2 = Math.min(i2, childAt.getTop() + ((int) childAt.getTranslationY()));
                                i3 = Math.max(i3, childAt.getBottom() + ((int) childAt.getTranslationY()));
                            }
                        }
                        if (i2 < i3) {
                            paint.setColor(aje.q1(f2, aje.u0(aje.we, this.r2)));
                            canvas.drawRect(0.0f, i2, getMeasuredWidth(), i3, paint);
                        }
                        invalidate();
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj;
                mg5 mg5Var = (mg5) callback;
                RectF rectF2 = mg5Var.o2;
                LongSparseIntArray longSparseIntArray2 = mg5Var.q4;
                cg5 cg5Var = mg5Var.P1;
                float f3 = Float.MAX_VALUE;
                boolean z2 = cg5Var.K != Float.MAX_VALUE;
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
                    kg9 J = J(childAt2);
                    if (J != null) {
                        int i7 = J.f;
                        z = z2;
                        if (i7 != 3 && i7 != 4 && i7 != 5 && i7 != 6 && i7 != 7) {
                            if (i7 == 1) {
                                View view = J.a;
                                if (view instanceof si5) {
                                    si5 si5Var = (si5) view;
                                    i = childCount;
                                    longSparseIntArray2.append(si5Var.getPeerId(), 1);
                                    if (longSparseIntArray.get(si5Var.getPeerId(), 0) == 0) {
                                        z3 = true;
                                    } else {
                                        longSparseIntArray.delete(si5Var.getPeerId());
                                    }
                                    if (z) {
                                        f4 = Math.max(f4, childAt2.getY() + childAt2.getMeasuredHeight());
                                        f3 = Math.min(f3, Math.max(0.0f, childAt2.getY()));
                                    } else if (!cg5Var.I.contains(J)) {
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
                    mg5Var.I1();
                }
                if (z4) {
                    float f5 = cg5Var.K;
                    float f6 = cg5Var.F;
                    float f7 = 1.0f - f6;
                    f = (f3 * f6) + (f5 * f7);
                    f4 = (f4 * f6) + (f7 * cg5Var.J);
                } else {
                    f = f3;
                }
                if (f3 != Float.MAX_VALUE) {
                    rectF2.set((getMeasuredWidth() - (nm.S1() ? Math.min(nm.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r5, Math.min(getMeasuredHeight() - getTranslationY(), f4));
                    canvas.drawRoundRect(rectF2, nm.M(13.0f), nm.M(13.0f), mg5Var.v2);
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

    @Override // kf9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getX() > getPaddingLeft() && motionEvent.getX() < getWidth() - getPaddingRight()) {
                    break;
                }
                break;
            case 4:
                ((g1f) this.k3).J = true;
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 3:
                if (view != ((mg5) this.k3).L4) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 2:
                super.onDetachedFromWindow();
                e24 e24Var = (e24) this.k3;
                nn.release(e24Var.b, (LongSparseArray<cn>) e24Var.k1);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        m8 m8Var;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                l lVar = (l) obj;
                if (lVar.d != null && lVar.b == null && (((m8Var = lVar.L) == null || !m8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    lVar.b = null;
                    lVar.d = null;
                    lVar.f = null;
                } else if (lVar.d != null && lVar.b != null && motionEvent.getAction() == 1 && (getAdapter() instanceof my)) {
                    motionEvent2 = motionEvent;
                    l.i(lVar, (my) getAdapter(), motionEvent2, lVar.f, lVar.d, 0, 0);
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
                my2 e = my2.e();
                e24 e24Var = (e24) this.k3;
                return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, e24Var.p1, e24Var.G1, this.r2);
            case 3:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 4:
                return super.onInterceptTouchEvent(motionEvent) || ((d1f) obj).d(this, motionEvent);
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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
                ((e24) callback).o1.a();
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                cg5 cg5Var = ((mg5) callback).P1;
                HashSet hashSet = cg5Var.I;
                mg5 mg5Var = cg5Var.L;
                HashSet hashSet2 = cg5Var.H;
                if (cg5Var.G == null) {
                    hashSet2.clear();
                    hashSet2.addAll(cg5Var.q);
                    hashSet.clear();
                    hashSet.addAll(cg5Var.p);
                    cg5Var.J = 0.0f;
                    cg5Var.K = Float.MAX_VALUE;
                    if (!hashSet2.isEmpty() || !hashSet.isEmpty()) {
                        qx qxVar = mg5Var.I1;
                        int childCount = qxVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = qxVar.getChildAt(i6);
                            kg9 J = qxVar.J(childAt);
                            if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                                cg5Var.J = Math.max(cg5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                                cg5Var.K = Math.min(cg5Var.K, Math.max(0.0f, childAt.getY()));
                            }
                        }
                        cg5Var.F = 0.0f;
                        qxVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 2:
                View.MeasureSpec.getSize(i);
                ((e24) this.k3).w1.x1(40);
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        m8 m8Var;
        switch (this.i3) {
            case 0:
                l lVar = (l) this.j3;
                if (lVar.d != null && lVar.b == null && (((m8Var = lVar.L) == null || !m8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    lVar.b = null;
                    lVar.d = null;
                    lVar.f = null;
                }
                break;
            case 4:
                if (((g1f) this.k3).P == null) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        zx zxVar;
        switch (this.i3) {
            case 0:
                ay ayVar = ((l) this.j3).O;
                if (ayVar != null && (zxVar = ayVar.c) != null) {
                    zxVar.invalidate();
                    break;
                }
                break;
            case 2:
                e24 e24Var = (e24) this.k3;
                e24Var.o1.a();
                e24Var.b.invalidate();
                break;
        }
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.i3) {
            case 4:
                if (!((g1f) this.k3).L) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // kf9, android.view.View
    public final void setVisibility(int i) {
        switch (this.i3) {
            case 3:
                if (getVisibility() != i) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt = getChildAt(i2);
                        if (childAt instanceof sg5) {
                            ((mg5) this.k3).A0((sg5) childAt, childAt.isAttachedToWindow() && i == 0);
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
    public qx(g1f g1fVar, Context context, d1f d1fVar) {
        super(context, null);
        this.k3 = g1fVar;
        this.j3 = d1fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx(e24 e24Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.k3 = e24Var;
        this.j3 = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx(mg5 mg5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.k3 = mg5Var;
        this.j3 = new LongSparseIntArray();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx(k kVar, Activity activity) {
        super(activity, null);
        this.k3 = kVar;
        this.j3 = kVar.P;
    }
}
