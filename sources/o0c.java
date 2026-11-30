// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o0c extends FrameLayout implements hqb {
    public boolean a;
    public de0 b;
    public TextView c;
    public TextView d;

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.c9));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(gl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, pqb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30));
    }

    @Override // hqb
    public final void updateColors() {
        de0 de0Var = this.b;
        if (de0Var != null) {
            try {
                if (de0Var.getImageReceiver() == null || !(de0Var.getImageReceiver().t() instanceof op4)) {
                    return;
                }
                ((op4) de0Var.getImageReceiver().t()).a(pqb.w0(null, pqb.c9, false));
                de0Var.invalidate();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}
