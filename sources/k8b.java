// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k8b {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ l8b g;

    public k8b(l8b l8bVar) {
        this.g = l8bVar;
    }

    public final void a(long j, boolean z) {
        l8b l8bVar = this.g;
        RectF rectF = l8bVar.a;
        srd srdVar = Utilities.c;
        this.e = j + 2000 + srdVar.nextInt(1000);
        RectF rectF2 = z ? l8bVar.b : rectF;
        float abs = Math.abs(((int) srdVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) srdVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        srdVar.nextInt(50);
        this.f = 0.0f;
    }
}
