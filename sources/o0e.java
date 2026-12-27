// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o0e extends FrameLayout implements ypd {
    public boolean a;
    public vg0 b;
    public TextView c;
    public TextView d;

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.W8));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(an.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, fqd.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        vg0 vg0Var = this.b;
        if (vg0Var != null) {
            try {
                if (vg0Var.getImageReceiver() == null || !(vg0Var.getImageReceiver().s() instanceof hx4)) {
                    return;
                }
                ((hx4) vg0Var.getImageReceiver().s()).a(fqd.v0(null, fqd.W8, false));
                vg0Var.invalidate();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }
}
