// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class aj4 extends View implements tue {
    public final wo a;
    public cn0 b;
    public String c;

    public aj4(Activity activity) {
        super(activity);
        wo woVar = new wo(true, false, false);
        this.a = woVar;
        woVar.u(-1);
        woVar.b = 17;
        woVar.x(pm.o());
        woVar.w(pm.M(14.0f));
        woVar.setCallback(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        wo woVar = this.a;
        int O = (int) (pm.O(30.0f) + woVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        cn0 cn0Var = this.b;
        if (cn0Var != null) {
            cn0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        woVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override // tue
    public final void updateColors() {
        cn0 cn0Var = this.b;
        if (cn0Var != null) {
            cn0Var.updateColors();
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
