// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ffa {
    public final uc a;
    public final long b;
    public final float c;
    public final float d;
    public final float e;

    public ffa(View view) {
        uc ucVar = new uc(view, (byte) 6);
        this.b = System.currentTimeMillis();
        this.a = ucVar;
        l6d l6dVar = Utilities.c;
        this.c = gl.S1(5.0f, 9.0f, Utilities.l(l6dVar.nextFloat()));
        this.d = gl.S1(2.5f, 5.0f, Utilities.l(l6dVar.nextFloat()));
        this.e = gl.S1(2.5f, 5.2f, Utilities.l(l6dVar.nextFloat()));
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
