// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d8b {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ e8b g;

    public d8b(e8b e8bVar) {
        this.g = e8bVar;
    }

    public final void a(long j, boolean z) {
        e8b e8bVar = this.g;
        RectF rectF = e8bVar.a;
        xaf xafVar = Utilities.c;
        this.e = j + 2000 + xafVar.nextInt(1000);
        RectF rectF2 = z ? e8bVar.b : rectF;
        float abs = Math.abs(((int) xafVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) xafVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        xafVar.nextInt(50);
        this.f = 0.0f;
    }
}
