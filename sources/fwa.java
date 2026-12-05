// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fwa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ gwa g;

    public fwa(gwa gwaVar) {
        this.g = gwaVar;
    }

    public final void a(long j, boolean z) {
        gwa gwaVar = this.g;
        RectF rectF = gwaVar.a;
        vbd vbdVar = Utilities.c;
        this.e = j + 2000 + vbdVar.nextInt(1000);
        RectF rectF2 = z ? gwaVar.b : rectF;
        float abs = Math.abs(((int) vbdVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) vbdVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        vbdVar.nextInt(50);
        this.f = 0.0f;
    }
}
