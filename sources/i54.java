// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class i54 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new i54());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        j54 j54Var = (j54) view;
        j54Var.n = (qic) cecVar.H;
        j54Var.r = cecVar;
        j54Var.b(cecVar.A, false);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new j54(context, stbVar);
    }
}
