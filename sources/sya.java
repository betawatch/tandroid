// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sya {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ tya g;

    public sya(tya tyaVar) {
        this.g = tyaVar;
    }

    public final void a(long j, boolean z) {
        tya tyaVar = this.g;
        RectF rectF = tyaVar.a;
        sed sedVar = Utilities.c;
        this.e = j + 2000 + sedVar.nextInt(1000);
        RectF rectF2 = z ? tyaVar.b : rectF;
        float abs = Math.abs(((int) sedVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) sedVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        sedVar.nextInt(50);
        this.f = 0.0f;
    }
}
