// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o1a extends FrameLayout implements otb {
    private final Path a;
    public gm0 b;

    public o1a(Activity activity) {
        super(activity);
        this.a = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.rewind();
        this.a.addRoundRect(ol.M(9.0f), ol.M(9.0f), i - ol.M(9.0f), i2 - ol.M(9.0f), ol.M(16.0f), ol.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(gm0 gm0Var) {
        this.b = gm0Var;
        setBackground(gm0Var);
    }

    @Override // otb
    public final void updateColors() {
        gm0 gm0Var = this.b;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
