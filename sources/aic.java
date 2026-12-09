// default package

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class aic extends ColorDrawable {
    public final int a;
    public final iwb b;

    public aic(int i, iwb iwbVar) {
        super(nwb.w0(i, iwbVar));
        this.a = i;
        this.b = iwbVar;
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int w0 = nwb.w0(this.a, this.b);
        if (getColor() != w0) {
            setColor(w0);
        }
        super.draw(canvas);
    }
}
