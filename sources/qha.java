// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qha {
    public final uc a;
    public final long b;
    public final float c;
    public final float d;
    public final float e;

    public qha(View view) {
        uc ucVar = new uc(view, (byte) 6);
        this.b = System.currentTimeMillis();
        this.a = ucVar;
        i9d i9dVar = Utilities.c;
        this.c = gl.S1(5.0f, 9.0f, Utilities.l(i9dVar.nextFloat()));
        this.d = gl.S1(2.5f, 5.0f, Utilities.l(i9dVar.nextFloat()));
        this.e = gl.S1(2.5f, 5.2f, Utilities.l(i9dVar.nextFloat()));
    }

    public final void a(Canvas canvas, float f) {
        float currentTimeMillis = (System.currentTimeMillis() - this.b) / 1000.0f;
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(((float) Math.sin(this.c * currentTimeMillis * 3.141592653589793d)) * 1.0f * f);
        canvas.translate(((float) Math.cos(this.d * currentTimeMillis * 3.141592653589793d)) * gl.M(0.5f) * f, ((float) Math.sin(currentTimeMillis * this.e * 3.141592653589793d)) * gl.M(0.5f) * f);
        canvas.translate(-0.0f, -0.0f);
        if (f > 0.0f) {
            this.a.run();
        }
    }
}
