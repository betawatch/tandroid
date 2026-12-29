// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nl4 extends View implements rle {
    public final uo a;
    public in0 b;
    public String c;

    public nl4(Activity activity) {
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

    @Override // rle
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

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
