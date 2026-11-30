// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ua5 extends ra9 {
    public final LongSparseIntArray f3;
    public final /* synthetic */ lb5 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua5(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = lb5Var;
        this.f3 = new LongSparseIntArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    @Override // ra9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        View view;
        ua5 ua5Var = this;
        lb5 lb5Var = ua5Var.g3;
        RectF rectF = lb5Var.p2;
        LongSparseIntArray longSparseIntArray = lb5Var.r4;
        bb5 bb5Var = lb5Var.Q1;
        boolean z = bb5Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = ua5Var.f3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = ua5Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = ua5Var.getChildAt(i4);
            ub9 H = ua5Var.H(childAt);
            if (H == null || (i2 = H.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = H.a;
                    if (view2 instanceof be5) {
                        be5 be5Var = (be5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(be5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(be5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(be5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!bb5Var.I.contains(H)) {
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
            ua5Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            lb5Var.N1();
        }
        if (z) {
            float f4 = bb5Var.K;
            float f5 = bb5Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * bb5Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (hl.P1() ? Math.min(hl.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, hl.M(13.0f), hl.M(13.0f), lb5Var.w2);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.g3.M4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        bb5 bb5Var = this.g3.Q1;
        HashSet hashSet = bb5Var.I;
        lb5 lb5Var = bb5Var.L;
        HashSet hashSet2 = bb5Var.H;
        if (bb5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(bb5Var.q);
            hashSet.clear();
            hashSet.addAll(bb5Var.p);
            bb5Var.J = 0.0f;
            bb5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            ua5 ua5Var = lb5Var.J1;
            int childCount = ua5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = ua5Var.getChildAt(i6);
                ub9 H = ua5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    bb5Var.J = Math.max(bb5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    bb5Var.K = Math.min(bb5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            bb5Var.F = 0.0f;
            ua5Var.invalidate();
        }
    }

    @Override // ra9, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof sb5) {
                    this.g3.F0((sb5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
