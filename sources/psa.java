// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class psa {
    public final int a;
    public final int b;
    public final osa c;
    public final nsa d;
    public final /* synthetic */ qsa e;

    public psa(qsa qsaVar, Context context, int i) {
        this.e = qsaVar;
        this.b = i;
        int i2 = qsaVar.t2;
        qsaVar.t2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new osa(this, context, i);
        this.d = new nsa(qsaVar, context, i, false);
    }
}
