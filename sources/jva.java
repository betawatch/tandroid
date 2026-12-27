// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jva {
    public final he a;
    public final long b;
    public final float c;
    public final float d;
    public final float e;

    public jva(View view) {
        he heVar = new he(view, (byte) 5);
        this.b = System.currentTimeMillis();
        this.a = heVar;
        xaf xafVar = Utilities.c;
        this.c = an.V1(5.0f, 9.0f, Utilities.l(xafVar.nextFloat()));
        this.d = an.V1(2.5f, 5.0f, Utilities.l(xafVar.nextFloat()));
        this.e = an.V1(2.5f, 5.2f, Utilities.l(xafVar.nextFloat()));
    }

    public final void a(Canvas canvas, float f) {
        float currentTimeMillis = (System.currentTimeMillis() - this.b) / 1000.0f;
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(((float) Math.sin(this.c * currentTimeMillis * 3.141592653589793d)) * 1.0f * f);
        canvas.translate(((float) Math.cos(this.d * currentTimeMillis * 3.141592653589793d)) * an.M(0.5f) * f, ((float) Math.sin(currentTimeMillis * this.e * 3.141592653589793d)) * an.M(0.5f) * f);
        canvas.translate(-0.0f, -0.0f);
        if (f > 0.0f) {
            this.a.run();
        }
    }
}
