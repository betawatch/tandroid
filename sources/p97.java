// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class p97 extends FrameLayout implements tie {
    public qzc a;
    public kd6 b;
    public kp4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        kd6 kd6Var = this.b;
        kp4 kp4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = kp4Var.getVisibility() == 0;
        kd6Var.setVisibility(8);
        if (z) {
            kp4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            kp4Var.getLayoutParams().width = getMeasuredWidth();
            kp4Var.setVisibility(0);
        }
        kd6Var.setVisibility(0);
        kd6Var.getLayoutParams().width = getMeasuredWidth() - nm.M(24.0f);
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

    @Override // tie
    public final void updateColors() {
        try {
            int v0 = aje.v0(null, aje.C5, false);
            if (v0 != this.e) {
                this.e = v0;
                aje.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
