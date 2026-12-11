// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class g6c extends FrameLayout implements bwb {
    public boolean a;
    public lf0 b;
    public TextView c;
    public TextView d;

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.c9));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(am.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, jwb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(56.0f), TLObject.FLAG_30));
    }

    @Override // bwb
    public final void updateColors() {
        lf0 lf0Var = this.b;
        if (lf0Var != null) {
            try {
                if (lf0Var.getImageReceiver() == null || !(lf0Var.getImageReceiver().t() instanceof yr4)) {
                    return;
                }
                ((yr4) lf0Var.getImageReceiver().t()).a(jwb.x0(null, jwb.c9, false));
                lf0Var.invalidate();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }
}
