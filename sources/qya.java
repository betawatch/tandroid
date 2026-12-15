// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qya {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ rya g;

    public qya(rya ryaVar) {
        this.g = ryaVar;
    }

    public final void a(long j, boolean z) {
        rya ryaVar = this.g;
        RectF rectF = ryaVar.a;
        qed qedVar = Utilities.c;
        this.e = j + 2000 + qedVar.nextInt(1000);
        RectF rectF2 = z ? ryaVar.b : rectF;
        float abs = Math.abs(((int) qedVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) qedVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        qedVar.nextInt(50);
        this.f = 0.0f;
    }
}
