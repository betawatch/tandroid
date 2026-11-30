// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sh4 extends View implements qrb {
    public final hn a;
    public jl0 b;
    public String c;

    public sh4(Activity activity) {
        super(activity);
        hn hnVar = new hn(true, false, false);
        this.a = hnVar;
        hnVar.u(-1);
        hnVar.b = 17;
        hnVar.x(hl.o());
        hnVar.w(hl.M(14.0f));
        hnVar.setCallback(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        hn hnVar = this.a;
        int O = (int) (hl.O(30.0f) + hnVar.c());
        int width = (getWidth() - O) / 2;
        int i = O + width;
        jl0 jl0Var = this.b;
        if (jl0Var != null) {
            jl0Var.setBounds(width, 0, i, getHeight());
            this.b.draw(canvas);
        }
        hnVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.setBounds(0, 0, i, i2);
    }

    @Override // qrb
    public final void updateColors() {
        jl0 jl0Var = this.b;
        if (jl0Var != null) {
            jl0Var.updateColors();
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
