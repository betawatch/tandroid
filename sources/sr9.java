// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
