// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class doa {
    public final int a;
    public final int b;
    public final coa c;
    public final boa d;
    public final /* synthetic */ eoa e;

    public doa(eoa eoaVar, Context context, int i) {
        this.e = eoaVar;
        this.b = i;
        int i2 = eoaVar.o2;
        eoaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new coa(this, context, i);
        this.d = new boa(eoaVar, context, i, false);
    }
}
