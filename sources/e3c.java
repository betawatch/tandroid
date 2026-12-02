// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class e3c extends FrameLayout implements xsb {
    public boolean a;
    public ne0 b;
    public TextView c;
    public TextView d;

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.c9));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(gl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, etb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
    }

    @Override // xsb
    public final void updateColors() {
        ne0 ne0Var = this.b;
        if (ne0Var != null) {
            try {
                if (ne0Var.getImageReceiver() == null || !(ne0Var.getImageReceiver().t() instanceof pq4)) {
                    return;
                }
                ((pq4) ne0Var.getImageReceiver().t()).a(etb.w0(null, etb.c9, false));
                ne0Var.invalidate();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
