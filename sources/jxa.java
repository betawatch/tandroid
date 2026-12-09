// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jxa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ kxa g;

    public jxa(kxa kxaVar) {
        this.g = kxaVar;
    }

    public final void a(long j, boolean z) {
        kxa kxaVar = this.g;
        RectF rectF = kxaVar.a;
        ucd ucdVar = Utilities.c;
        this.e = j + 2000 + ucdVar.nextInt(1000);
        RectF rectF2 = z ? kxaVar.b : rectF;
        float abs = Math.abs(((int) ucdVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) ucdVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        ucdVar.nextInt(50);
        this.f = 0.0f;
    }
}
