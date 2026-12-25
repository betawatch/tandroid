// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nhc extends FrameLayout implements w6c {
    public boolean a;
    public yg0 b;
    public TextView c;
    public TextView d;

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.W8));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(cn.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, d7c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), TLObject.FLAG_30));
    }

    @Override // w6c
    public final void updateColors() {
        yg0 yg0Var = this.b;
        if (yg0Var != null) {
            try {
                if (yg0Var.getImageReceiver() == null || !(yg0Var.getImageReceiver().s() instanceof mx4)) {
                    return;
                }
                ((mx4) yg0Var.getImageReceiver().s()).a(d7c.v0(null, d7c.W8, false));
                yg0Var.invalidate();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }
}
