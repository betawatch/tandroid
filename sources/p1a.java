// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class p1a extends FrameLayout implements ptb {
    private final Path a;
    public gm0 b;

    public p1a(Activity activity) {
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

    @Override // ptb
    public final void updateColors() {
        gm0 gm0Var = this.b;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
