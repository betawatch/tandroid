// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ml4 extends View implements tie {
    public final uo a;
    public in0 b;
    public String c;

    public ml4(Activity activity) {
        super(activity);
        uo uoVar = new uo(true, false, false);
        this.a = uoVar;
        uoVar.u(-1);
        uoVar.b = 17;
        uoVar.x(nm.o());
        uoVar.w(nm.M(14.0f));
        uoVar.setCallback(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        uo uoVar = this.a;
        int O = (int) (nm.O(30.0f) + uoVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        in0 in0Var = this.b;
        if (in0Var != null) {
            in0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        uoVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override // tie
    public final void updateColors() {
        in0 in0Var = this.b;
        if (in0Var != null) {
            in0Var.updateColors();
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
