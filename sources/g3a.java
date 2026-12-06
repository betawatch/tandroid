// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g3a extends FrameLayout implements kvb {
    private final Path a;
    public lm0 b;

    public g3a(Activity activity) {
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
        this.a.addRoundRect(ul.M(9.0f), ul.M(9.0f), i - ul.M(9.0f), i2 - ul.M(9.0f), ul.M(16.0f), ul.M(16.0f), Path.Direction.CW);
    }

    public void setBlurredBackground(lm0 lm0Var) {
        this.b = lm0Var;
        setBackground(lm0Var);
    }

    @Override // kvb
    public final void updateColors() {
        lm0 lm0Var = this.b;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
