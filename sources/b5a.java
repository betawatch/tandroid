// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b5a extends FrameLayout implements vxb {
    private final Path a;
    public rm0 b;

    public b5a(Activity activity) {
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

    @Override // vxb
    public final void updateColors() {
        rm0 rm0Var = this.b;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
