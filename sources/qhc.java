// default package

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qhc extends ColorDrawable {
    public final int a;
    public final ewb b;

    public qhc(int i, ewb ewbVar) {
        super(jwb.w0(i, ewbVar));
        this.a = i;
        this.b = ewbVar;
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int w0 = jwb.w0(this.a, this.b);
        if (getColor() != w0) {
            setColor(w0);
        }
        super.draw(canvas);
    }
}
