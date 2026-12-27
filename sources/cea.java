// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cea extends FrameLayout implements hrd {
    private final Path a;
    public eo0 b;

    public cea(Activity activity) {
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
        this.a.addRoundRect(an.M(9.0f), an.M(9.0f), i - an.M(9.0f), i2 - an.M(9.0f), an.M(16.0f), an.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(eo0 eo0Var) {
        this.b = eo0Var;
        setBackground(eo0Var);
    }

    @Override // hrd
    public final void updateColors() {
        eo0 eo0Var = this.b;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
