// default package

import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ina {
    public float a;
    public float b;
    public float c;
    public float d;
    public long e;
    public float f;
    public final /* synthetic */ jna g;

    public ina(jna jnaVar) {
        this.g = jnaVar;
    }

    public final void a(long j, boolean z) {
        jna jnaVar = this.g;
        RectF rectF = jnaVar.a;
        ocg ocgVar = Utilities.c;
        this.e = j + 2000 + ocgVar.nextInt(1000);
        RectF rectF2 = z ? jnaVar.b : rectF;
        float abs = Math.abs(((int) ocgVar.nextLong()) % rectF2.width()) + rectF2.left;
        float abs2 = Math.abs(((int) ocgVar.nextLong()) % rectF2.height()) + rectF2.top;
        this.a = abs;
        this.b = abs2;
        double atan2 = Math.atan2(abs - rectF.centerX(), this.b - rectF.centerY());
        this.c = (float) Math.sin(atan2);
        this.d = (float) Math.cos(atan2);
        ocgVar.nextInt(50);
        this.f = 0.0f;
    }
}
