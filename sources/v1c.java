// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v1c extends FrameLayout implements qrb {
    public boolean a;
    public de0 b;
    public TextView c;
    public TextView d;

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.c9));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(hl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, xrb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        de0 de0Var = this.b;
        if (de0Var != null) {
            try {
                if (de0Var.getImageReceiver() == null || !(de0Var.getImageReceiver().t() instanceof tp4)) {
                    return;
                }
                ((tp4) de0Var.getImageReceiver().t()).a(xrb.w0(null, xrb.c9, false));
                de0Var.invalidate();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}
