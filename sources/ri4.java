// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ri4 extends View implements vsb {
    public final gn a;
    public ul0 b;
    public String c;

    public ri4(Activity activity) {
        super(activity);
        gn gnVar = new gn(true, false, false);
        this.a = gnVar;
        gnVar.u(-1);
        gnVar.b = 17;
        gnVar.x(gl.o());
        gnVar.w(gl.M(14.0f));
        gnVar.setCallback(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        gn gnVar = this.a;
        int O = (int) (gl.O(30.0f) + gnVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        ul0 ul0Var = this.b;
        if (ul0Var != null) {
            ul0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        gnVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override // vsb
    public final void updateColors() {
        ul0 ul0Var = this.b;
        if (ul0Var != null) {
            ul0Var.updateColors();
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
