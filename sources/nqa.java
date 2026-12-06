// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nqa {
    public final int a;
    public final int b;
    public final mqa c;
    public final lqa d;
    public final /* synthetic */ oqa e;

    public nqa(oqa oqaVar, Context context, int i) {
        this.e = oqaVar;
        this.b = i;
        int i2 = oqaVar.t2;
        oqaVar.t2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new mqa(this, context, i);
        this.d = new lqa(oqaVar, context, i, false);
    }
}
