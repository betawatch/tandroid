// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ih4 extends View implements xue {
    public final wo a;
    public zm0 b;
    public String c;

    public ih4(Activity activity) {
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
        zm0 zm0Var = this.b;
        if (zm0Var != null) {
            zm0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        woVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override // xue
    public final void updateColors() {
        zm0 zm0Var = this.b;
        if (zm0Var != null) {
            zm0Var.updateColors();
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
