// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class sua {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ tua g;

    public sua(tua tuaVar) {
        this.g = tuaVar;
    }

    public final void a(long j, boolean z) {
        tua tuaVar = this.g;
        RectF rectF = tuaVar.a;
        gad gadVar = Utilities.c;
        this.e = j + 2000 + gadVar.nextInt(1000);
        RectF rectF2 = z ? tuaVar.b : rectF;
        float abs = Math.abs(((int) gadVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) gadVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        gadVar.nextInt(50);
        this.f = 0.0f;
    }
}
