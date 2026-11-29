// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class la5 extends u99 {
    public final LongSparseIntArray f3;
    public final /* synthetic */ db5 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la5(db5 db5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.g3 = db5Var;
        this.f3 = new LongSparseIntArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    @Override // u99, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        View view;
        la5 la5Var = this;
        db5 db5Var = la5Var.g3;
        RectF rectF = db5Var.p2;
        LongSparseIntArray longSparseIntArray = db5Var.r4;
        ta5 ta5Var = db5Var.Q1;
        boolean z = ta5Var.K != Float.MAX_VALUE;
        LongSparseIntArray longSparseIntArray2 = la5Var.f3;
        longSparseIntArray2.clear();
        for (int i3 = 0; i3 < longSparseIntArray.size(); i3++) {
            longSparseIntArray2.put(longSparseIntArray.keyAt(i3), 1);
        }
        longSparseIntArray.clear();
        int childCount = la5Var.getChildCount();
        float f2 = Float.MAX_VALUE;
        float f3 = 0.0f;
        int i4 = 0;
        boolean z2 = false;
        while (i4 < childCount) {
            View childAt = la5Var.getChildAt(i4);
            xa9 H = la5Var.H(childAt);
            if (H == null || (i2 = H.f) == 3 || i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) {
                i = childCount;
            } else {
                if (i2 == 1) {
                    View view2 = H.a;
                    if (view2 instanceof td5) {
                        td5 td5Var = (td5) view2;
                        view = childAt;
                        i = childCount;
                        longSparseIntArray.append(td5Var.getPeerId(), 1);
                        if (longSparseIntArray2.get(td5Var.getPeerId(), 0) == 0) {
                            z2 = true;
                        } else {
                            longSparseIntArray2.delete(td5Var.getPeerId());
                        }
                        if (z) {
                            f3 = Math.max(f3, view.getY() + view.getMeasuredHeight());
                            f2 = Math.min(f2, Math.max(0.0f, view.getY()));
                        } else if (!ta5Var.I.contains(H)) {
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
            la5Var = this;
            childCount = i;
        }
        if (longSparseIntArray2.size() > 0) {
            z2 = true;
        }
        if (z2) {
            db5Var.N1();
        }
        if (z) {
            float f4 = ta5Var.K;
            float f5 = ta5Var.F;
            float f6 = 1.0f - f5;
            f = (f2 * f5) + (f4 * f6);
            f3 = (f3 * f5) + (f6 * ta5Var.J);
        } else {
            f = f2;
        }
        if (f2 != Float.MAX_VALUE) {
            rectF.set((getMeasuredWidth() - (hm.O1() ? Math.min(hm.L(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r4, Math.min(getMeasuredHeight() - getTranslationY(), f3));
            canvas.drawRoundRect(rectF, hm.L(13.0f), hm.L(13.0f), db5Var.w2);
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.g3.M4) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        ta5 ta5Var = this.g3.Q1;
        HashSet hashSet = ta5Var.I;
        db5 db5Var = ta5Var.L;
        HashSet hashSet2 = ta5Var.H;
        if (ta5Var.G == null) {
            hashSet2.clear();
            hashSet2.addAll(ta5Var.q);
            hashSet.clear();
            hashSet.addAll(ta5Var.p);
            ta5Var.J = 0.0f;
            ta5Var.K = Float.MAX_VALUE;
            if (hashSet2.isEmpty() && hashSet.isEmpty()) {
                return;
            }
            la5 la5Var = db5Var.J1;
            int childCount = la5Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = la5Var.getChildAt(i6);
                xa9 H = la5Var.H(childAt);
                if (H != null && (i5 = H.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(H)) {
                    ta5Var.J = Math.max(ta5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                    ta5Var.K = Math.min(ta5Var.K, Math.max(0.0f, childAt.getY()));
                }
            }
            ta5Var.F = 0.0f;
            la5Var.invalidate();
        }
    }

    @Override // u99, android.view.View
    public final void setVisibility(int i) {
        if (getVisibility() != i) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof kb5) {
                    this.g3.F0((kb5) childAt, childAt.isAttachedToWindow() && i == 0);
                }
            }
        }
        super.setVisibility(i);
    }
}
