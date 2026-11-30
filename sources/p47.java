// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class p47 extends FrameLayout implements hqb {
    public TLRPC.User a;
    public s76 b;
    public pl4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        s76 s76Var = this.b;
        pl4 pl4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = pl4Var.getVisibility() == 0;
        s76Var.setVisibility(8);
        if (z) {
            pl4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            pl4Var.getLayoutParams().width = getMeasuredWidth();
            pl4Var.setVisibility(0);
        }
        s76Var.setVisibility(0);
        s76Var.getLayoutParams().width = getMeasuredWidth() - gl.M(24.0f);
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

    @Override // hqb
    public final void updateColors() {
        try {
            int w0 = pqb.w0(null, pqb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                pqb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
