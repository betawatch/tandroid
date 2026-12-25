// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l7b {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ m7b g;

    public l7b(m7b m7bVar) {
        this.g = m7bVar;
    }

    public final void a(long j, boolean z) {
        m7b m7bVar = this.g;
        RectF rectF = m7bVar.a;
        jqd jqdVar = Utilities.c;
        this.e = j + 2000 + jqdVar.nextInt(1000);
        RectF rectF2 = z ? m7bVar.b : rectF;
        float abs = Math.abs(((int) jqdVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) jqdVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        jqdVar.nextInt(50);
        this.f = 0.0f;
    }
}
