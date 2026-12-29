// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d6a extends FrameLayout implements rle {
    private final Path a;
    public in0 b;

    public d6a(Activity activity) {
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
        this.a.addRoundRect(nm.M(9.0f), nm.M(9.0f), i - nm.M(9.0f), i2 - nm.M(9.0f), nm.M(16.0f), nm.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(in0 in0Var) {
        this.b = in0Var;
        setBackground(in0Var);
    }

    @Override // rle
    public final void updateColors() {
        in0 in0Var = this.b;
        if (in0Var != null) {
            in0Var.updateColors();
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
