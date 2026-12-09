// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class e97 extends FrameLayout implements fwb {
    public TLRPC.User a;
    public ic6 b;
    public bo4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ic6 ic6Var = this.b;
        bo4 bo4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = bo4Var.getVisibility() == 0;
        ic6Var.setVisibility(8);
        if (z) {
            bo4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            bo4Var.getLayoutParams().width = getMeasuredWidth();
            bo4Var.setVisibility(0);
        }
        ic6Var.setVisibility(0);
        ic6Var.getLayoutParams().width = getMeasuredWidth() - bm.M(24.0f);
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

    @Override // fwb
    public final void updateColors() {
        try {
            int x0 = nwb.x0(null, nwb.I5, false);
            if (x0 != this.e) {
                this.e = x0;
                nwb.H1(getBackground(), x0, true);
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
