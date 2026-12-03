// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class el9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new el9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        fl9 fl9Var = (fl9) view;
        jl0 jl0Var = (jl0) cecVar.H;
        wm9 wm9Var = (wm9) cecVar.I;
        fl9Var.a = jl0Var;
        fl9Var.w = wm9Var;
        fl9Var.x = pf6.a0;
        fl9Var.c(jl0Var);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new fl9(context, stbVar);
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
