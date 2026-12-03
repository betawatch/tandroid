// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rua {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ sua g;

    public rua(sua suaVar) {
        this.g = suaVar;
    }

    public final void a(long j, boolean z) {
        sua suaVar = this.g;
        RectF rectF = suaVar.a;
        gad gadVar = Utilities.c;
        this.e = j + 2000 + gadVar.nextInt(1000);
        RectF rectF2 = z ? suaVar.b : rectF;
        float abs = Math.abs(((int) gadVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) gadVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        gadVar.nextInt(50);
        this.f = 0.0f;
    }
}
