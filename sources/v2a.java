// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v2a extends FrameLayout implements evb {
    private final Path a;
    public hm0 b;

    public v2a(Activity activity) {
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
        this.a.addRoundRect(pl.M(9.0f), pl.M(9.0f), i - pl.M(9.0f), i2 - pl.M(9.0f), pl.M(16.0f), pl.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(hm0 hm0Var) {
        this.b = hm0Var;
        setBackground(hm0Var);
    }

    @Override // evb
    public final void updateColors() {
        hm0 hm0Var = this.b;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
