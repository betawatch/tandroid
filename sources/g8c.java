// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g8c extends FrameLayout implements vxb {
    public boolean a;
    public mf0 b;
    public TextView c;
    public TextView d;

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.W8));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, cyb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // vxb
    public final void updateColors() {
        mf0 mf0Var = this.b;
        if (mf0Var != null) {
            try {
                if (mf0Var.getImageReceiver() == null || !(mf0Var.getImageReceiver().t() instanceof ns4)) {
                    return;
                }
                ((ns4) mf0Var.getImageReceiver().t()).a(cyb.v0(null, cyb.W8, false));
                mf0Var.invalidate();
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }
}
