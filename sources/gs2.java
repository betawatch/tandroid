// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gs2 extends FrameLayout implements ypd {
    public final vg0 a;

    public gs2(Context context) {
        super(context);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(20.0f));
        addView(vg0Var, hyg.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = fqd.P0;
        vg0 vg0Var = this.a;
        rx3.a(canvas, drawable, (vg0Var.getWidth() / 2.0f) + vg0Var.getLeft(), (vg0Var.getHeight() / 2.0f) + vg0Var.getTop(), vg0Var.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(136.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
