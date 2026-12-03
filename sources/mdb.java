// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class mdb extends bec {
    public static final /* synthetic */ int c = 0;
    public os2 b;

    static {
        bec.h(new mdb());
    }

    @Override // bec
    public final void a(mc9 mc9Var, View view, cec cecVar) {
        ((yoa) view).l(cecVar != null && cecVar.h, false);
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        yoa yoaVar = (yoa) view;
        yoaVar.k(cecVar.w, (u87) cecVar.H, false);
        yoaVar.i(cecVar.e, false);
        yoaVar.l(cecVar.h, false);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        if (this.b == null) {
            this.b = new os2(context, stbVar);
        }
        yoa yoaVar = new yoa(context, this.b, i);
        yoaVar.x0 = true;
        yoaVar.e0 = true;
        return yoaVar;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.r == cecVar2.r && cecVar.e == cecVar2.e && cecVar.C == cecVar2.C;
    }
}
