// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c5a extends FrameLayout implements xxb {
    private final Path a;
    public rm0 b;

    public c5a(Activity activity) {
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
        this.a.addRoundRect(bm.M(9.0f), bm.M(9.0f), i - bm.M(9.0f), i2 - bm.M(9.0f), bm.M(16.0f), bm.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(rm0 rm0Var) {
        this.b = rm0Var;
        setBackground(rm0Var);
    }

    @Override // xxb
    public final void updateColors() {
        rm0 rm0Var = this.b;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
