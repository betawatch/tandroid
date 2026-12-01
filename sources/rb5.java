// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rb5 extends ub9 {
    public final LongSparseIntArray f3;
    public final /* synthetic */ jc5 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = jc5Var;
        this.f3 = new LongSparseIntArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    @Override // ub9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        View view;
        rb5 rb5Var = this;
        jc5 jc5Var = rb5Var.g3;
        RectF rectF = jc5Var.l2;
        LongSparseIntArray longSparseIntArray = jc5Var.n4;
        zb5 zb5Var = jc5Var.M1;
        boolean z = zb5Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = rb5Var.f3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = rb5Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = rb5Var.getChildAt(i4);
            zc9 H = rb5Var.H(childAt);
            if (H == null || (i2 = H.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = H.a;
                    if (view2 instanceof ze5) {
                        ze5 ze5Var = (ze5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(ze5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(ze5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(ze5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!zb5Var.I.contains(H)) {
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
            rb5Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            jc5Var.H1();
        }
        if (z) {
            float f4 = zb5Var.K;
            float f5 = zb5Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * zb5Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (gl.P1() ? Math.min(gl.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), jc5Var.s2);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.g3.I4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        zb5 zb5Var = this.g3.M1;
        HashSet hashSet = zb5Var.I;
        jc5 jc5Var = zb5Var.L;
        HashSet hashSet2 = zb5Var.H;
        if (zb5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(zb5Var.q);
            hashSet.clear();
            hashSet.addAll(zb5Var.p);
            zb5Var.J = 0.0f;
            zb5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            rb5 rb5Var = jc5Var.F1;
            int childCount = rb5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = rb5Var.getChildAt(i6);
                zc9 H = rb5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    zb5Var.J = Math.max(zb5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    zb5Var.K = Math.min(zb5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            zb5Var.F = 0.0f;
            rb5Var.invalidate();
        }
    }

    @Override // ub9, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof qc5) {
                    this.g3.z0((qc5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
