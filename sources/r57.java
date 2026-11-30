// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class r57 extends FrameLayout implements qrb {
    public TLRPC.User a;
    public v86 b;
    public ul4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        v86 v86Var = this.b;
        ul4 ul4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hl.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = ul4Var.getVisibility() == 0;
        v86Var.setVisibility(8);
        if (z) {
            ul4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            ul4Var.getLayoutParams().width = getMeasuredWidth();
            ul4Var.setVisibility(0);
        }
        v86Var.setVisibility(0);
        v86Var.getLayoutParams().width = getMeasuredWidth() - hl.M(24.0f);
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

    @Override // qrb
    public final void updateColors() {
        try {
            int w0 = xrb.w0(null, xrb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                xrb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
