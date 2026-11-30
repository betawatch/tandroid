// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q95 extends l99 {
    public final LongSparseIntArray f3;
    public final /* synthetic */ ha5 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q95(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = ha5Var;
        this.f3 = new LongSparseIntArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    @Override // l99, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        View view;
        q95 q95Var = this;
        ha5 ha5Var = q95Var.g3;
        RectF rectF = ha5Var.p2;
        LongSparseIntArray longSparseIntArray = ha5Var.r4;
        x95 x95Var = ha5Var.Q1;
        boolean z = x95Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = q95Var.f3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = q95Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = q95Var.getChildAt(i4);
            na9 H = q95Var.H(childAt);
            if (H == null || (i2 = H.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = H.a;
                    if (view2 instanceof xc5) {
                        xc5 xc5Var = (xc5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(xc5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(xc5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(xc5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!x95Var.I.contains(H)) {
                            f2 = Math.min(f2, Math.max(0, view.getTop()));
                            f3 = Math.max(f3, view.getBottom());
                        }
                    }
                }
                i = childCount;
                view = childAt;
                if (z) {
                }
            }
            i4++;
            q95Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            ha5Var.N1();
        }
        if (z) {
            float f4 = x95Var.K;
            float f5 = x95Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * x95Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (gl.P1() ? Math.min(gl.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), ha5Var.w2);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.g3.M4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        x95 x95Var = this.g3.Q1;
        HashSet hashSet = x95Var.I;
        ha5 ha5Var = x95Var.L;
        HashSet hashSet2 = x95Var.H;
        if (x95Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(x95Var.q);
            hashSet.clear();
            hashSet.addAll(x95Var.p);
            x95Var.J = 0.0f;
            x95Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            q95 q95Var = ha5Var.J1;
            int childCount = q95Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = q95Var.getChildAt(i6);
                na9 H = q95Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    x95Var.J = Math.max(x95Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    x95Var.K = Math.min(x95Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            x95Var.F = 0.0f;
            q95Var.invalidate();
        }
    }

    @Override // l99, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof oa5) {
                    this.g3.F0((oa5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
