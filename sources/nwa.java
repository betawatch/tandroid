// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nwa {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ owa g;

    public nwa(owa owaVar) {
        this.g = owaVar;
    }

    public final void a(long j, boolean z) {
        owa owaVar = this.g;
        RectF rectF = owaVar.a;
        bcd bcdVar = Utilities.c;
        this.e = j + 2000 + bcdVar.nextInt(1000);
        RectF rectF2 = z ? owaVar.b : rectF;
        float abs = Math.abs(((int) bcdVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) bcdVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        bcdVar.nextInt(50);
        this.f = 0.0f;
    }
}
