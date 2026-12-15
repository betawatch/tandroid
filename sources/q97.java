// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class q97 extends FrameLayout implements vxb {
    public TLRPC.User a;
    public fd6 b;
    public qo4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        fd6 fd6Var = this.b;
        qo4 qo4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = qo4Var.getVisibility() == 0;
        fd6Var.setVisibility(8);
        if (z) {
            qo4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            qo4Var.getLayoutParams().width = getMeasuredWidth();
            qo4Var.setVisibility(0);
        }
        fd6Var.setVisibility(0);
        fd6Var.getLayoutParams().width = getMeasuredWidth() - bm.M(24.0f);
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

    @Override // vxb
    public final void updateColors() {
        try {
            int v0 = cyb.v0(null, cyb.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                cyb.F1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
