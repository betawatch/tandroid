// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class oo9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new oo9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((po9) view).g((jl0) cecVar.H, (no9) cecVar.I);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new po9(i, stbVar, context);
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
