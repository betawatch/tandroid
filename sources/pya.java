// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pya {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ qya g;

    public pya(qya qyaVar) {
        this.g = qyaVar;
    }

    public final void a(long j, boolean z) {
        qya qyaVar = this.g;
        RectF rectF = qyaVar.a;
        oed oedVar = Utilities.c;
        this.e = j + 2000 + oedVar.nextInt(1000);
        RectF rectF2 = z ? qyaVar.b : rectF;
        float abs = Math.abs(((int) oedVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) oedVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        oedVar.nextInt(50);
        this.f = 0.0f;
    }
}
