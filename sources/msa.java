// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class msa {
    public final int a;
    public final int b;
    public final ara c;
    public final /* synthetic */ nsa d;

    public msa(nsa nsaVar, Context context, int i) {
        this.d = nsaVar;
        this.b = i;
        int i2 = nsaVar.d2;
        nsaVar.d2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new ara(this, context, i);
    }
}
