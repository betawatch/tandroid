// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class j77 extends FrameLayout implements ptb {
    public TLRPC.User a;
    public na6 b;
    public ln4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        na6 na6Var = this.b;
        ln4 ln4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ol.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = ln4Var.getVisibility() == 0;
        na6Var.setVisibility(8);
        if (z) {
            ln4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            ln4Var.getLayoutParams().width = getMeasuredWidth();
            ln4Var.setVisibility(0);
        }
        na6Var.setVisibility(0);
        na6Var.getLayoutParams().width = getMeasuredWidth() - ol.M(24.0f);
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

    @Override // ptb
    public final void updateColors() {
        try {
            int w0 = xtb.w0(null, xtb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                xtb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
