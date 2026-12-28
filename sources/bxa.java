// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bxa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ cxa g;

    public bxa(cxa cxaVar) {
        this.g = cxaVar;
    }

    public final void a(long j, boolean z) {
        cxa cxaVar = this.g;
        RectF rectF = cxaVar.a;
        h1g h1gVar = Utilities.c;
        this.e = j + 2000 + h1gVar.nextInt(1000);
        RectF rectF2 = z ? cxaVar.b : rectF;
        float abs = Math.abs(((int) h1gVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) h1gVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        h1gVar.nextInt(50);
        this.f = 0.0f;
    }
}
