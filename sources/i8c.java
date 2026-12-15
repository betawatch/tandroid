// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i8c extends FrameLayout implements xxb {
    public boolean a;
    public mf0 b;
    public TextView c;
    public TextView d;

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.W8));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, eyb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // xxb
    public final void updateColors() {
        mf0 mf0Var = this.b;
        if (mf0Var != null) {
            try {
                if (mf0Var.getImageReceiver() == null || !(mf0Var.getImageReceiver().t() instanceof os4)) {
                    return;
                }
                ((os4) mf0Var.getImageReceiver().t()).a(eyb.v0(null, eyb.W8, false));
                mf0Var.invalidate();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }
}
