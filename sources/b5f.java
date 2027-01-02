// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b5f extends FrameLayout implements xue {
    public boolean a;
    public vf0 b;
    public TextView c;
    public TextView d;

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.W8));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(pm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, eve.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        vf0 vf0Var = this.b;
        if (vf0Var != null) {
            try {
                if (vf0Var.getImageReceiver() == null || !(vf0Var.getImageReceiver().s() instanceof cp4)) {
                    return;
                }
                ((cp4) vf0Var.getImageReceiver().s()).a(eve.v0(null, eve.W8, false));
                vf0Var.invalidate();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }
}
