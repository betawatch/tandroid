// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ac extends bec {
    static {
        bec.h(new ac());
    }

    public static cec i(int i, String str, String str2) {
        cec L = cec.L(ac.class);
        L.k = i;
        L.m = str;
        L.n = str2;
        return L;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((bc) view).a(cecVar.k, cecVar.m, cecVar.n);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new bc(stbVar, context, false);
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
