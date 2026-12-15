// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ef5 extends eg9 {
    public final LongSparseIntArray g3;
    public final /* synthetic */ vf5 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef5(vf5 vf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h3 = vf5Var;
        this.g3 = new LongSparseIntArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    @Override // eg9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        View view;
        ef5 ef5Var = this;
        vf5 vf5Var = ef5Var.h3;
        RectF rectF = vf5Var.l2;
        LongSparseIntArray longSparseIntArray = vf5Var.n4;
        lf5 lf5Var = vf5Var.M1;
        boolean z = lf5Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = ef5Var.g3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = ef5Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = ef5Var.getChildAt(i4);
            fh9 I = ef5Var.I(childAt);
            if (I == null || (i2 = I.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = I.a;
                    if (view2 instanceof ki5) {
                        ki5 ki5Var = (ki5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(ki5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(ki5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(ki5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!lf5Var.I.contains(I)) {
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
            ef5Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            vf5Var.H1();
        }
        if (z) {
            float f4 = lf5Var.K;
            float f5 = lf5Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * lf5Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (bm.R1() ? Math.min(bm.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), vf5Var.s2);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.h3.I4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        lf5 lf5Var = this.h3.M1;
        HashSet hashSet = lf5Var.I;
        vf5 vf5Var = lf5Var.L;
        HashSet hashSet2 = lf5Var.H;
        if (lf5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(lf5Var.q);
            hashSet.clear();
            hashSet.addAll(lf5Var.p);
            lf5Var.J = 0.0f;
            lf5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            ef5 ef5Var = vf5Var.F1;
            int childCount = ef5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = ef5Var.getChildAt(i6);
                fh9 I = ef5Var.I(childAt);
                if (I != null && (i5 = I.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(I)) {
                    lf5Var.J = Math.max(lf5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    lf5Var.K = Math.min(lf5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            lf5Var.F = 0.0f;
            ef5Var.invalidate();
        }
    }

    @Override // eg9, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof cg5) {
                    this.h3.z0((cg5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
