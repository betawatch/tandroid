// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dda extends FrameLayout implements ypd {
    private final Path a;
    public eo0 b;

    public dda(Activity activity) {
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

    @Override // ypd
    public final void updateColors() {
        eo0 eo0Var = this.b;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
