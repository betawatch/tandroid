// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class soa {
    public final int a;
    public final int b;
    public final roa c;
    public final qoa d;
    public final /* synthetic */ toa e;

    public soa(toa toaVar, Context context, int i) {
        this.e = toaVar;
        this.b = i;
        int i2 = toaVar.o2;
        toaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new roa(this, context, i);
        this.d = new qoa(toaVar, context, i, false);
    }
}
