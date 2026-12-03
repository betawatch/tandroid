// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class k77 extends FrameLayout implements ptb {
    public TLRPC.User a;
    public oa6 b;
    public mn4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        oa6 oa6Var = this.b;
        mn4 mn4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = mn4Var.getVisibility() == 0;
        oa6Var.setVisibility(8);
        if (z) {
            mn4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            mn4Var.getLayoutParams().width = getMeasuredWidth();
            mn4Var.setVisibility(0);
        }
        oa6Var.setVisibility(0);
        oa6Var.getLayoutParams().width = getMeasuredWidth() - pl.M(24.0f);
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
            int w0 = wtb.w0(null, wtb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                wtb.F1(getBackground(), w0, true);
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
