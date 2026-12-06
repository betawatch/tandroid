// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class a87 extends FrameLayout implements kvb {
    public TLRPC.User a;
    public db6 b;
    public wn4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        db6 db6Var = this.b;
        wn4 wn4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ul.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = wn4Var.getVisibility() == 0;
        db6Var.setVisibility(8);
        if (z) {
            wn4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            wn4Var.getLayoutParams().width = getMeasuredWidth();
            wn4Var.setVisibility(0);
        }
        db6Var.setVisibility(0);
        db6Var.getLayoutParams().width = getMeasuredWidth() - ul.M(24.0f);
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

    @Override // kvb
    public final void updateColors() {
        try {
            int x0 = svb.x0(null, svb.I5, false);
            if (x0 != this.e) {
                this.e = x0;
                svb.H1(getBackground(), x0, true);
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
