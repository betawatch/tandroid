// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class ng7 extends FrameLayout implements hrd {
    public TLRPC.User a;
    public pj6 b;
    public it4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        pj6 pj6Var = this.b;
        it4 it4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = it4Var.getVisibility() == 0;
        pj6Var.setVisibility(8);
        if (z) {
            it4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            it4Var.getLayoutParams().width = getMeasuredWidth();
            it4Var.setVisibility(0);
        }
        pj6Var.setVisibility(0);
        pj6Var.getLayoutParams().width = getMeasuredWidth() - an.M(24.0f);
        this.d = false;
        super.onMeasure(i, makeMeasureSpec);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d) {
            return;
        }
        super.requestLayout();
    }

    @Override // hrd
    public final void updateColors() {
        try {
            int v0 = ord.v0(null, ord.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                ord.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
