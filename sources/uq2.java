// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uq2 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new uq2());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        long j = zhcVar.C;
        ((vq2) view).a((int) j, (int) (j >>> 32), zhcVar.k, zhcVar.m, zhcVar.o, zhcVar.r);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new vq2(rxbVar, context, false);
    }
}
