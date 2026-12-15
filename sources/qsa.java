// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qsa {
    public final int a;
    public final int b;
    public final psa c;
    public final osa d;
    public final /* synthetic */ rsa e;

    public qsa(rsa rsaVar, Context context, int i) {
        this.e = rsaVar;
        this.b = i;
        int i2 = rsaVar.t2;
        rsaVar.t2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new psa(this, context, i);
        this.d = new osa(rsaVar, context, i, false);
    }
}
