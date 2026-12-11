// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sqc extends brc {
    public final /* synthetic */ crc v0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sqc(crc crcVar, Context context, boolean z, int i, ewb ewbVar) {
        super(i, ewbVar, context, z);
        this.v0 = crcVar;
    }

    @Override // brc
    public final void g(float f, int i, int i2) {
        super.g(f, i, i2);
        this.v0.x(f <= 0.5f ? i : i2, i < i2);
    }
}
