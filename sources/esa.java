// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class esa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ fsa g;

    public esa(fsa fsaVar) {
        this.g = fsaVar;
    }

    public final void a(long j, boolean z) {
        fsa fsaVar = this.g;
        RectF rectF = fsaVar.a;
        rcg rcgVar = Utilities.c;
        this.e = j + 2000 + rcgVar.nextInt(1000);
        RectF rectF2 = z ? fsaVar.b : rectF;
        float abs = Math.abs(((int) rcgVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) rcgVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        rcgVar.nextInt(50);
        this.f = 0.0f;
    }
}
