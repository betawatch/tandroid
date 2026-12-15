// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ln {
    public final RectF a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final short g;

    /* JADX WARN: Type inference failed for: r3v5, types: [int, short] */
    public ln(RectF rectF, float f, float f2, long j, long j2) {
        this.a = rectF;
        this.b = 0.0f + rectF.left;
        float f3 = rectF.top;
        this.c = f3;
        this.d = f3 + f;
        this.e = 1.0f - f2;
        this.f = j;
        this.g = (int) j2;
    }
}
