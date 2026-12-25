// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dl5 extends un9 {
    public final LongSparseIntArray i3;
    public final /* synthetic */ ul5 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.j3 = ul5Var;
        this.i3 = new LongSparseIntArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    @Override // un9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        View view;
        dl5 dl5Var = this;
        ul5 ul5Var = dl5Var.j3;
        RectF rectF = ul5Var.o2;
        LongSparseIntArray longSparseIntArray = ul5Var.q4;
        kl5 kl5Var = ul5Var.P1;
        boolean z = kl5Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = dl5Var.i3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = dl5Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = dl5Var.getChildAt(i4);
            vo9 J = dl5Var.J(childAt);
            if (J == null || (i2 = J.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = J.a;
                    if (view2 instanceof io5) {
                        io5 io5Var = (io5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(io5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(io5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(io5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!kl5Var.I.contains(J)) {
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
            dl5Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            ul5Var.I1();
        }
        if (z) {
            float f4 = kl5Var.K;
            float f5 = kl5Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * kl5Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (cn.S1() ? Math.min(cn.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), ul5Var.v2);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.j3.L4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        kl5 kl5Var = this.j3.P1;
        HashSet hashSet = kl5Var.I;
        ul5 ul5Var = kl5Var.L;
        HashSet hashSet2 = kl5Var.H;
        if (kl5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(kl5Var.q);
            hashSet.clear();
            hashSet.addAll(kl5Var.p);
            kl5Var.J = 0.0f;
            kl5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            dl5 dl5Var = ul5Var.I1;
            int childCount = dl5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = dl5Var.getChildAt(i6);
                vo9 J = dl5Var.J(childAt);
                if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                    kl5Var.J = Math.max(kl5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    kl5Var.K = Math.min(kl5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            kl5Var.F = 0.0f;
            dl5Var.invalidate();
        }
    }

    @Override // un9, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof bm5) {
                    this.j3.A0((bm5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
