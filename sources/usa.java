// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class usa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ vsa g;

    public usa(vsa vsaVar) {
        this.g = vsaVar;
    }

    public final void a(long j, boolean z) {
        vsa vsaVar = this.g;
        RectF rectF = vsaVar.a;
        e8d e8dVar = Utilities.c;
        this.e = j + 2000 + e8dVar.nextInt(1000);
        RectF rectF2 = z ? vsaVar.b : rectF;
        float abs = Math.abs(((int) e8dVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) e8dVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        e8dVar.nextInt(50);
        this.f = 0.0f;
    }
}
