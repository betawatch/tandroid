// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class mc5 extends mc9 {
    public final LongSparseIntArray f3;
    public final /* synthetic */ ed5 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc5(ed5 ed5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = ed5Var;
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
        mc5 mc5Var = this;
        ed5 ed5Var = mc5Var.g3;
        RectF rectF = ed5Var.l2;
        LongSparseIntArray longSparseIntArray = ed5Var.n4;
        uc5 uc5Var = ed5Var.M1;
        boolean z = uc5Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = mc5Var.f3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = mc5Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = mc5Var.getChildAt(i4);
            pd9 H = mc5Var.H(childAt);
            if (H == null || (i2 = H.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = H.a;
                    if (view2 instanceof uf5) {
                        uf5 uf5Var = (uf5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(uf5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(uf5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(uf5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!uc5Var.I.contains(H)) {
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
            mc5Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            ed5Var.H1();
        }
        if (z) {
            float f4 = uc5Var.K;
            float f5 = uc5Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * uc5Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (ol.P1() ? Math.min(ol.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, ol.M(13.0f), ol.M(13.0f), ed5Var.s2);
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
        uc5 uc5Var = this.g3.M1;
        HashSet hashSet = uc5Var.I;
        ed5 ed5Var = uc5Var.L;
        HashSet hashSet2 = uc5Var.H;
        if (uc5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(uc5Var.q);
            hashSet.clear();
            hashSet.addAll(uc5Var.p);
            uc5Var.J = 0.0f;
            uc5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            mc5 mc5Var = ed5Var.F1;
            int childCount = mc5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = mc5Var.getChildAt(i6);
                pd9 H = mc5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    uc5Var.J = Math.max(uc5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    uc5Var.K = Math.min(uc5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            uc5Var.F = 0.0f;
            mc5Var.invalidate();
        }
    }

    @Override // mc9, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof ld5) {
                    this.g3.z0((ld5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
