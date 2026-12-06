// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s5c extends FrameLayout implements kvb {
    public boolean a;
    public gf0 b;
    public TextView c;
    public TextView d;

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.c9));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(ul.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, svb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        gf0 gf0Var = this.b;
        if (gf0Var != null) {
            try {
                if (gf0Var.getImageReceiver() == null || !(gf0Var.getImageReceiver().t() instanceof ur4)) {
                    return;
                }
                ((ur4) gf0Var.getImageReceiver().t()).a(svb.x0(null, svb.c9, false));
                gf0Var.invalidate();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
