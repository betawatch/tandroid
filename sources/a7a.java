// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class a7a extends FrameLayout implements h0c {
    private final Path a;
    public qm0 b;

    public a7a(Activity activity) {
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

    public void setBlurredBackground(qm0 qm0Var) {
        this.b = qm0Var;
        setBackground(qm0Var);
    }

    @Override // h0c
    public final void updateColors() {
        qm0 qm0Var = this.b;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
