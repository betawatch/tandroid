// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
