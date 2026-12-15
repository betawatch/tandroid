// default package

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sjc extends ColorDrawable {
    public final int a;
    public final ayb b;

    public sjc(int i, ayb aybVar) {
        super(eyb.u0(i, aybVar));
        this.a = i;
        this.b = aybVar;
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int u0 = eyb.u0(this.a, this.b);
        if (getColor() != u0) {
            setColor(u0);
        }
        super.draw(canvas);
    }
}
