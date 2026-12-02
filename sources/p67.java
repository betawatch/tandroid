// default package

import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class p67 extends FrameLayout implements xsb {
    public TLRPC.User a;
    public t96 b;
    public rm4 c;
    public boolean d;
    public int e;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        t96 t96Var = this.b;
        rm4 rm4Var = this.c;
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), TLObject.FLAG_30);
        this.d = true;
        boolean z = rm4Var.getVisibility() == 0;
        t96Var.setVisibility(8);
        if (z) {
            rm4Var.setVisibility(8);
        }
        super.onMeasure(i, makeMeasureSpec);
        if (z) {
            rm4Var.getLayoutParams().width = getMeasuredWidth();
            rm4Var.setVisibility(0);
        }
        t96Var.setVisibility(0);
        t96Var.getLayoutParams().width = getMeasuredWidth() - gl.M(24.0f);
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

    @Override // xsb
    public final void updateColors() {
        try {
            int w0 = etb.w0(null, etb.I5, false);
            if (w0 != this.e) {
                this.e = w0;
                etb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
