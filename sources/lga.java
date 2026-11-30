// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lga {
    public final vc a;
    public final long b;
    public final float c;
    public final float d;
    public final float e;

    public lga(View view) {
        vc vcVar = new vc(view, (byte) 6);
        this.b = System.currentTimeMillis();
        this.a = vcVar;
        e8d e8dVar = Utilities.c;
        this.c = hl.S1(5.0f, 9.0f, Utilities.l(e8dVar.nextFloat()));
        this.d = hl.S1(2.5f, 5.0f, Utilities.l(e8dVar.nextFloat()));
        this.e = hl.S1(2.5f, 5.2f, Utilities.l(e8dVar.nextFloat()));
    }

    public final void a(Canvas canvas, float f) {
        float currentTimeMillis = (System.currentTimeMillis() - this.b) / 1000.0f;
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(((float) Math.sin(this.c * currentTimeMillis * 3.141592653589793d)) * 1.0f * f);
        canvas.translate(((float) Math.cos(this.d * currentTimeMillis * 3.141592653589793d)) * hl.M(0.5f) * f, ((float) Math.sin(currentTimeMillis * this.e * 3.141592653589793d)) * hl.M(0.5f) * f);
        canvas.translate(-0.0f, -0.0f);
        if (f > 0.0f) {
            this.a.run();
        }
    }
}
