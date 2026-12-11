// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dra {
    public final int a;
    public final int b;
    public final cra c;
    public final bra d;
    public final /* synthetic */ era e;

    public dra(era eraVar, Context context, int i) {
        this.e = eraVar;
        this.b = i;
        int i2 = eraVar.t2;
        eraVar.t2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new cra(this, context, i);
        this.d = new bra(eraVar, context, i, false);
    }
}
