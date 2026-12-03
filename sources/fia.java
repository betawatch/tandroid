// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fia {
    public final cd a;
    public final long b;
    public final float c;
    public final float d;
    public final float e;

    public fia(View view) {
        cd cdVar = new cd(view, (byte) 6);
        this.b = System.currentTimeMillis();
        this.a = cdVar;
        gad gadVar = Utilities.c;
        this.c = ol.S1(5.0f, 9.0f, Utilities.l(gadVar.nextFloat()));
        this.d = ol.S1(2.5f, 5.0f, Utilities.l(gadVar.nextFloat()));
        this.e = ol.S1(2.5f, 5.2f, Utilities.l(gadVar.nextFloat()));
    }

    public final void a(Canvas canvas, float f) {
        float currentTimeMillis = (System.currentTimeMillis() - this.b) / 1000.0f;
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(((float) Math.sin(this.c * currentTimeMillis * 3.141592653589793d)) * 1.0f * f);
        canvas.translate(((float) Math.cos(this.d * currentTimeMillis * 3.141592653589793d)) * ol.M(0.5f) * f, ((float) Math.sin(currentTimeMillis * this.e * 3.141592653589793d)) * ol.M(0.5f) * f);
        canvas.translate(-0.0f, -0.0f);
        if (f > 0.0f) {
            this.a.run();
        }
    }
}
