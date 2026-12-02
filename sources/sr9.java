// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class sr9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new sr9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((ur9) view).d((jl0) cecVar.H, (rr9) cecVar.I, cecVar.s);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        ur9 ur9Var = new ur9(context, stbVar);
        ur9Var.setBackground(new em9(xtb.v0(xtb.d6, stbVar)));
        return ur9Var;
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
