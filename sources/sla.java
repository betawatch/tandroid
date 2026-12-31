// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sla {
    public final int a;
    public final int b;
    public final lka c;
    public final /* synthetic */ tla d;

    public sla(tla tlaVar, Context context, int i) {
        this.d = tlaVar;
        this.b = i;
        int i2 = tlaVar.d2;
        tlaVar.d2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new lka(this, context, i);
    }
}
