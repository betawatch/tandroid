// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bf5 extends ag9 {
    public final LongSparseIntArray g3;
    public final /* synthetic */ sf5 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h3 = sf5Var;
        this.g3 = new LongSparseIntArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    @Override // ag9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        View view;
        bf5 bf5Var = this;
        sf5 sf5Var = bf5Var.h3;
        RectF rectF = sf5Var.l2;
        LongSparseIntArray longSparseIntArray = sf5Var.n4;
        if5 if5Var = sf5Var.M1;
        boolean z = if5Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = bf5Var.g3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = bf5Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = bf5Var.getChildAt(i4);
            bh9 I = bf5Var.I(childAt);
            if (I == null || (i2 = I.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = I.a;
                    if (view2 instanceof hi5) {
                        hi5 hi5Var = (hi5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(hi5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(hi5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(hi5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!if5Var.I.contains(I)) {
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
            bf5Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            sf5Var.H1();
        }
        if (z) {
            float f4 = if5Var.K;
            float f5 = if5Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * if5Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (bm.R1() ? Math.min(bm.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), sf5Var.s2);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.h3.I4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if5 if5Var = this.h3.M1;
        HashSet hashSet = if5Var.I;
        sf5 sf5Var = if5Var.L;
        HashSet hashSet2 = if5Var.H;
        if (if5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(if5Var.q);
            hashSet.clear();
            hashSet.addAll(if5Var.p);
            if5Var.J = 0.0f;
            if5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            bf5 bf5Var = sf5Var.F1;
            int childCount = bf5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = bf5Var.getChildAt(i6);
                bh9 I = bf5Var.I(childAt);
                if (I != null && (i5 = I.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(I)) {
                    if5Var.J = Math.max(if5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    if5Var.K = Math.min(if5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            if5Var.F = 0.0f;
            bf5Var.invalidate();
        }
    }

    @Override // ag9, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof zf5) {
                    this.h3.z0((zf5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
