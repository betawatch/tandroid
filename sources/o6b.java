// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o6b {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ p6b g;

    public o6b(p6b p6bVar) {
        this.g = p6bVar;
    }

    public final void a(long j, boolean z) {
        p6b p6bVar = this.g;
        RectF rectF = p6bVar.a;
        dpd dpdVar = Utilities.c;
        this.e = j + 2000 + dpdVar.nextInt(1000);
        RectF rectF2 = z ? p6bVar.b : rectF;
        float abs = Math.abs(((int) dpdVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) dpdVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        dpdVar.nextInt(50);
        this.f = 0.0f;
    }
}
