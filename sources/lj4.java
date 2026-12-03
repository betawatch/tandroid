// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class lj4 extends View implements ptb {
    public final un a;
    public hm0 b;
    public String c;

    public lj4(Activity activity) {
        super(activity);
        un unVar = new un(true, false, false);
        this.a = unVar;
        unVar.u(-1);
        unVar.b = 17;
        unVar.x(pl.o());
        unVar.w(pl.M(14.0f));
        unVar.setCallback(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        un unVar = this.a;
        int O = (int) (pl.O(30.0f) + unVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        hm0 hm0Var = this.b;
        if (hm0Var != null) {
            hm0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        unVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override // ptb
    public final void updateColors() {
        hm0 hm0Var = this.b;
        if (hm0Var != null) {
            hm0Var.updateColors();
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
