// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e7b {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ f7b g;

    public e7b(f7b f7bVar) {
        this.g = f7bVar;
    }

    public final void a(long j, boolean z) {
        f7b f7bVar = this.g;
        RectF rectF = f7bVar.a;
        i9f i9fVar = Utilities.c;
        this.e = j + 2000 + i9fVar.nextInt(1000);
        RectF rectF2 = z ? f7bVar.b : rectF;
        float abs = Math.abs(((int) i9fVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) i9fVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        i9fVar.nextInt(50);
        this.f = 0.0f;
    }
}
