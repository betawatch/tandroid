// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qk4 extends View implements xxb {
    public final io a;
    public rm0 b;
    public String c;

    public qk4(Activity activity) {
        super(activity);
        io ioVar = new io(true, false, false);
        this.a = ioVar;
        ioVar.u(-1);
        ioVar.b = 17;
        ioVar.x(bm.o());
        ioVar.w(bm.M(14.0f));
        ioVar.setCallback(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        io ioVar = this.a;
        int O = (int) (bm.O(30.0f) + ioVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        rm0 rm0Var = this.b;
        if (rm0Var != null) {
            rm0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        ioVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override // xxb
    public final void updateColors() {
        rm0 rm0Var = this.b;
        if (rm0Var != null) {
            rm0Var.updateColors();
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
