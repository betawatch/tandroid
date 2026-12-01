// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c3c extends FrameLayout implements vsb {
    public boolean a;
    public ne0 b;
    public TextView c;
    public TextView d;

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.c9));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(gl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ctb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
    }

    @Override // vsb
    public final void updateColors() {
        ne0 ne0Var = this.b;
        if (ne0Var != null) {
            try {
                if (ne0Var.getImageReceiver() == null || !(ne0Var.getImageReceiver().t() instanceof qq4)) {
                    return;
                }
                ((qq4) ne0Var.getImageReceiver().t()).a(ctb.w0(null, ctb.c9, false));
                ne0Var.invalidate();
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }
}
