// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rla {
    public final int a;
    public final int b;
    public final qla c;
    public final pla d;
    public final /* synthetic */ sla e;

    public rla(sla slaVar, Context context, int i) {
        this.e = slaVar;
        this.b = i;
        int i2 = slaVar.o2;
        slaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new qla(this, context, i);
        this.d = new pla(slaVar, context, i, false);
    }
}
