// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rf5 extends bi9 {
    public final LongSparseIntArray f3;
    public final /* synthetic */ jg5 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = jg5Var;
        this.f3 = new LongSparseIntArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    @Override // bi9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        View view;
        rf5 rf5Var = this;
        jg5 jg5Var = rf5Var.g3;
        RectF rectF = jg5Var.l2;
        LongSparseIntArray longSparseIntArray = jg5Var.n4;
        zf5 zf5Var = jg5Var.M1;
        boolean z = zf5Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = rf5Var.f3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = rf5Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = rf5Var.getChildAt(i4);
            cj9 J = rf5Var.J(childAt);
            if (J == null || (i2 = J.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = J.a;
                    if (view2 instanceof xi5) {
                        xi5 xi5Var = (xi5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(xi5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(xi5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(xi5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!zf5Var.I.contains(J)) {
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
            rf5Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            jg5Var.I1();
        }
        if (z) {
            float f4 = zf5Var.K;
            float f5 = zf5Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * zf5Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (bm.S1() ? Math.min(bm.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), jg5Var.s2);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.g3.I4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        zf5 zf5Var = this.g3.M1;
        HashSet hashSet = zf5Var.I;
        jg5 jg5Var = zf5Var.L;
        HashSet hashSet2 = zf5Var.H;
        if (zf5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(zf5Var.q);
            hashSet.clear();
            hashSet.addAll(zf5Var.p);
            zf5Var.J = 0.0f;
            zf5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            rf5 rf5Var = jg5Var.F1;
            int childCount = rf5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = rf5Var.getChildAt(i6);
                cj9 J = rf5Var.J(childAt);
                if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                    zf5Var.J = Math.max(zf5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    zf5Var.K = Math.min(zf5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            zf5Var.F = 0.0f;
            rf5Var.invalidate();
        }
    }

    @Override // bi9, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof qg5) {
                    this.g3.A0((qg5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
