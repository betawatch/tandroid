// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class msa {
    public final int a;
    public final int b;
    public final lsa c;
    public final ksa d;
    public final /* synthetic */ nsa e;

    public msa(nsa nsaVar, Context context, int i) {
        this.e = nsaVar;
        this.b = i;
        int i2 = nsaVar.t2;
        nsaVar.t2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new lsa(this, context, i);
        this.d = new ksa(nsaVar, context, i, false);
    }
}
