// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class u77 extends FrameLayout implements evb {
    public TLRPC.User a;
    public ya6 b;
    public vn4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ya6 ya6Var = this.b;
        vn4 vn4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = vn4Var.getVisibility() == 0;
        ya6Var.setVisibility(8);
        if (z) {
            vn4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            vn4Var.getLayoutParams().width = getMeasuredWidth();
            vn4Var.setVisibility(0);
        }
        ya6Var.setVisibility(0);
        ya6Var.getLayoutParams().width = getMeasuredWidth() - pl.M(24.0f);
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

    @Override // evb
    public final void updateColors() {
        try {
            int w0 = lvb.w0(null, lvb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                lvb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
