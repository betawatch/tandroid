// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class aq2 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new aq2());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        long j = cecVar.C;
        ((bq2) view).a((int) j, (int) (j >>> 32), cecVar.k, cecVar.m, cecVar.o, cecVar.r);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new bq2(stbVar, context, false);
    }
}
