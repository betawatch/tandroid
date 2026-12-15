// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mya {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ nya g;

    public mya(nya nyaVar) {
        this.g = nyaVar;
    }

    public final void a(long j, boolean z) {
        nya nyaVar = this.g;
        RectF rectF = nyaVar.a;
        fed fedVar = Utilities.c;
        this.e = j + 2000 + fedVar.nextInt(1000);
        RectF rectF2 = z ? nyaVar.b : rectF;
        float abs = Math.abs(((int) fedVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) fedVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        fedVar.nextInt(50);
        this.f = 0.0f;
    }
}
