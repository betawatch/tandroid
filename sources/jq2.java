// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jq2 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new jq2());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        long j = sgcVar.C;
        ((kq2) view).a((int) j, (int) (j >>> 32), sgcVar.k, sgcVar.m, sgcVar.o, sgcVar.r);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new kq2(iwbVar, context, false);
    }
}
