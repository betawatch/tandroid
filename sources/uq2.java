// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uq2 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new uq2());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        long j = gicVar.C;
        ((vq2) view).a((int) j, (int) (j >>> 32), gicVar.k, gicVar.m, gicVar.o, gicVar.r);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new vq2(yxbVar, context, false);
    }
}
