// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dxa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ exa g;

    public dxa(exa exaVar) {
        this.g = exaVar;
    }

    public final void a(long j, boolean z) {
        exa exaVar = this.g;
        RectF rectF = exaVar.a;
        mcd mcdVar = Utilities.c;
        this.e = j + 2000 + mcdVar.nextInt(1000);
        RectF rectF2 = z ? exaVar.b : rectF;
        float abs = Math.abs(((int) mcdVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) mcdVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        mcdVar.nextInt(50);
        this.f = 0.0f;
    }
}
