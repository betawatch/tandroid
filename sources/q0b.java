// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class q0b {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ r0b g;

    public q0b(r0b r0bVar) {
        this.g = r0bVar;
    }

    public final void a(long j, boolean z) {
        r0b r0bVar = this.g;
        RectF rectF = r0bVar.a;
        cid cidVar = Utilities.c;
        this.e = j + 2000 + cidVar.nextInt(1000);
        RectF rectF2 = z ? r0bVar.b : rectF;
        float abs = Math.abs(((int) cidVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) cidVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        cidVar.nextInt(50);
        this.f = 0.0f;
    }
}
