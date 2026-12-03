// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fi9 extends bec {
    static {
        bec.h(new fi9());
    }

    public static cec i(String str) {
        cec L = cec.L(fi9.class);
        L.m = str;
        return L;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((gi9) view).set(cecVar.m);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new gi9(context, stbVar);
    }
}
