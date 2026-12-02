// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class eoa {
    public final int a;
    public final int b;
    public final doa c;
    public final coa d;
    public final /* synthetic */ foa e;

    public eoa(foa foaVar, Context context, int i) {
        this.e = foaVar;
        this.b = i;
        int i2 = foaVar.o2;
        foaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new doa(this, context, i);
        this.d = new coa(foaVar, context, i, false);
    }
}
