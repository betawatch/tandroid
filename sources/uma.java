// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uma {
    public final de a;
    public final long b;
    public final float c;
    public final float d;
    public final float e;

    public uma(View view) {
        de deVar = new de(view, (byte) 5);
        this.b = System.currentTimeMillis();
        this.a = deVar;
        c5g c5gVar = Utilities.c;
        this.c = nm.V1(5.0f, 9.0f, Utilities.l(c5gVar.nextFloat()));
        this.d = nm.V1(2.5f, 5.0f, Utilities.l(c5gVar.nextFloat()));
        this.e = nm.V1(2.5f, 5.2f, Utilities.l(c5gVar.nextFloat()));
    }

    public final void a(Canvas canvas, float f) {
        float currentTimeMillis = (System.currentTimeMillis() - this.b) / 1000.0f;
        canvas.translate(0.0f, 0.0f);
        canvas.rotate(((float) Math.sin(this.c * currentTimeMillis * 3.141592653589793d)) * 1.0f * f);
        canvas.translate(((float) Math.cos(this.d * currentTimeMillis * 3.141592653589793d)) * nm.M(0.5f) * f, ((float) Math.sin(currentTimeMillis * this.e * 3.141592653589793d)) * nm.M(0.5f) * f);
        canvas.translate(-0.0f, -0.0f);
        if (f > 0.0f) {
            this.a.run();
        }
    }
}
