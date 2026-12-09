// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jra {
    public final int a;
    public final int b;
    public final ira c;
    public final hra d;
    public final /* synthetic */ kra e;

    public jra(kra kraVar, Context context, int i) {
        this.e = kraVar;
        this.b = i;
        int i2 = kraVar.t2;
        kraVar.t2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new ira(this, context, i);
        this.d = new hra(kraVar, context, i, false);
    }
}
