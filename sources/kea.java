// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kea extends FrameLayout implements e8c {
    private final Path a;
    public io0 b;

    public kea(Activity activity) {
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
        this.a.addRoundRect(cn.M(9.0f), cn.M(9.0f), i - cn.M(9.0f), i2 - cn.M(9.0f), cn.M(16.0f), cn.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(io0 io0Var) {
        this.b = io0Var;
        setBackground(io0Var);
    }

    @Override // e8c
    public final void updateColors() {
        io0 io0Var = this.b;
        if (io0Var != null) {
            io0Var.updateColors();
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
