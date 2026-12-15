// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dma {
    public final gd a;
    public final long b;
    public final float c;
    public final float d;
    public final float e;

    public dma(View view) {
        gd gdVar = new gd(view, (byte) 5);
        this.b = System.currentTimeMillis();
        this.a = gdVar;
        sed sedVar = Utilities.c;
        this.c = bm.U1(5.0f, 9.0f, Utilities.l(sedVar.nextFloat()));
        this.d = bm.U1(2.5f, 5.0f, Utilities.l(sedVar.nextFloat()));
        this.e = bm.U1(2.5f, 5.2f, Utilities.l(sedVar.nextFloat()));
    }

    public final void a(Canvas canvas, float f) {
        float currentTimeMillis = (System.currentTimeMillis() - this.b) / 1000.0f;
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(((float) Math.sin(this.c * currentTimeMillis * 3.141592653589793d)) * 1.0f * f);
        canvas.translate(((float) Math.cos(this.d * currentTimeMillis * 3.141592653589793d)) * bm.M(0.5f) * f, ((float) Math.sin(currentTimeMillis * this.e * 3.141592653589793d)) * bm.M(0.5f) * f);
        canvas.translate(-0.0f, -0.0f);
        if (f > 0.0f) {
            this.a.run();
        }
    }
}
