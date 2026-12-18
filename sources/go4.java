// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class go4 extends View implements c6c {
    public final jo a;
    public hn0 b;
    public String c;

    public go4(Activity activity) {
        super(activity);
        jo joVar = new jo(true, false, false);
        this.a = joVar;
        joVar.u(-1);
        joVar.b = 17;
        joVar.x(cm.o());
        joVar.w(cm.M(14.0f));
        joVar.setCallback(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        jo joVar = this.a;
        int O = (int) (cm.O(30.0f) + joVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        hn0 hn0Var = this.b;
        if (hn0Var != null) {
            hn0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        joVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override // c6c
    public final void updateColors() {
        hn0 hn0Var = this.b;
        if (hn0Var != null) {
            hn0Var.updateColors();
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
