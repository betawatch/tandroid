// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sua {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ tua g;

    public sua(tua tuaVar) {
        this.g = tuaVar;
    }

    public final void a(long j, boolean z) {
        tua tuaVar = this.g;
        RectF rectF = tuaVar.a;
        had hadVar = Utilities.c;
        this.e = j + 2000 + hadVar.nextInt(1000);
        RectF rectF2 = z ? tuaVar.b : rectF;
        float abs = Math.abs(((int) hadVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) hadVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        hadVar.nextInt(50);
        this.f = 0.0f;
    }
}
