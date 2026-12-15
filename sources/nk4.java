// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nk4 extends View implements oxb {
    public final io a;
    public rm0 b;
    public String c;

    public nk4(Activity activity) {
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

    @Override // oxb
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

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
