// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class s87 extends FrameLayout implements bwb {
    public TLRPC.User a;
    public hc6 b;
    public ao4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        hc6 hc6Var = this.b;
        ao4 ao4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(am.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = ao4Var.getVisibility() == 0;
        hc6Var.setVisibility(8);
        if (z) {
            ao4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            ao4Var.getLayoutParams().width = getMeasuredWidth();
            ao4Var.setVisibility(0);
        }
        hc6Var.setVisibility(0);
        hc6Var.getLayoutParams().width = getMeasuredWidth() - am.M(24.0f);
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

    @Override // bwb
    public final void updateColors() {
        try {
            int x0 = jwb.x0(null, jwb.I5, false);
            if (x0 != this.e) {
                this.e = x0;
                jwb.H1(getBackground(), x0, true);
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
