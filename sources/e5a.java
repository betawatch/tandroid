// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class e5a extends FrameLayout implements zxb {
    private final Path a;
    public rm0 b;

    public e5a(Activity activity) {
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

    @Override // zxb
    public final void updateColors() {
        rm0 rm0Var = this.b;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
