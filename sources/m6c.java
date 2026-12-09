// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m6c extends FrameLayout implements fwb {
    public boolean a;
    public lf0 b;
    public TextView c;
    public TextView d;

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.c9));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, nwb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // fwb
    public final void updateColors() {
        lf0 lf0Var = this.b;
        if (lf0Var != null) {
            try {
                if (lf0Var.getImageReceiver() == null || !(lf0Var.getImageReceiver().t() instanceof as4)) {
                    return;
                }
                ((as4) lf0Var.getImageReceiver().t()).a(nwb.x0(null, nwb.c9, false));
                lf0Var.invalidate();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }
}
