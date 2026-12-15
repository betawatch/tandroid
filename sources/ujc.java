// default package

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ujc extends ColorDrawable {
    public final int a;
    public final cyb b;

    public ujc(int i, cyb cybVar) {
        super(gyb.u0(i, cybVar));
        this.a = i;
        this.b = cybVar;
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int u0 = gyb.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
