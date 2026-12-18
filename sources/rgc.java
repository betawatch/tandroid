// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rgc extends FrameLayout implements c6c {
    public boolean a;
    public xf0 b;
    public TextView c;
    public TextView d;

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.W8));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(cm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, j6c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // c6c
    public final void updateColors() {
        xf0 xf0Var = this.b;
        if (xf0Var != null) {
            try {
                if (xf0Var.getImageReceiver() == null || !(xf0Var.getImageReceiver().s() instanceof kw4)) {
                    return;
                }
                ((kw4) xf0Var.getImageReceiver().s()).a(j6c.v0(null, j6c.W8, false));
                xf0Var.invalidate();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}
