// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
