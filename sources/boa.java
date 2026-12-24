// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class boa {
    public final gd a;
    public final long b;
    public final float c;
    public final float d;
    public final float e;

    public boa(View view) {
        gd gdVar = new gd(view, (byte) 5);
        this.b = System.currentTimeMillis();
        this.a = gdVar;
        cid cidVar = Utilities.c;
        this.c = bm.V1(5.0f, 9.0f, Utilities.l(cidVar.nextFloat()));
        this.d = bm.V1(2.5f, 5.0f, Utilities.l(cidVar.nextFloat()));
        this.e = bm.V1(2.5f, 5.2f, Utilities.l(cidVar.nextFloat()));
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
