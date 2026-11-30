// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mra {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ nra g;

    public mra(nra nraVar) {
        this.g = nraVar;
    }

    public final void a(long j, boolean z) {
        nra nraVar = this.g;
        RectF rectF = nraVar.a;
        l6d l6dVar = Utilities.c;
        this.e = j + 2000 + l6dVar.nextInt(1000);
        RectF rectF2 = z ? nraVar.b : rectF;
        float abs = Math.abs(((int) l6dVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) l6dVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        l6dVar.nextInt(50);
        this.f = 0.0f;
    }
}
