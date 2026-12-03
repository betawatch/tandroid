// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class nc5 extends mc9 {
    public final LongSparseIntArray f3;
    public final /* synthetic */ fd5 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = fd5Var;
        this.f3 = new LongSparseIntArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    @Override // mc9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        View view;
        nc5 nc5Var = this;
        fd5 fd5Var = nc5Var.g3;
        RectF rectF = fd5Var.l2;
        LongSparseIntArray longSparseIntArray = fd5Var.n4;
        vc5 vc5Var = fd5Var.M1;
        boolean z = vc5Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = nc5Var.f3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = nc5Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = nc5Var.getChildAt(i4);
            pd9 H = nc5Var.H(childAt);
            if (H == null || (i2 = H.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = H.a;
                    if (view2 instanceof vf5) {
                        vf5 vf5Var = (vf5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(vf5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(vf5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(vf5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!vc5Var.I.contains(H)) {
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
            nc5Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            fd5Var.H1();
        }
        if (z) {
            float f4 = vc5Var.K;
            float f5 = vc5Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * vc5Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (pl.Q1() ? Math.min(pl.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), fd5Var.s2);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.g3.I4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        vc5 vc5Var = this.g3.M1;
        HashSet hashSet = vc5Var.I;
        fd5 fd5Var = vc5Var.L;
        HashSet hashSet2 = vc5Var.H;
        if (vc5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(vc5Var.q);
            hashSet.clear();
            hashSet.addAll(vc5Var.p);
            vc5Var.J = 0.0f;
            vc5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            nc5 nc5Var = fd5Var.F1;
            int childCount = nc5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = nc5Var.getChildAt(i6);
                pd9 H = nc5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    vc5Var.J = Math.max(vc5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    vc5Var.K = Math.min(vc5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            vc5Var.F = 0.0f;
            nc5Var.invalidate();
        }
    }

    @Override // mc9, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof md5) {
                    this.g3.z0((md5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
