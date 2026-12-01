// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
