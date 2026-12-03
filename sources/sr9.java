// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class sr9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new sr9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((ur9) view).d((kl0) cecVar.H, (rr9) cecVar.I, cecVar.s);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        ur9 ur9Var = new ur9(context, stbVar);
        ur9Var.setBackground(new em9(wtb.v0(wtb.d6, stbVar)));
        return ur9Var;
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
