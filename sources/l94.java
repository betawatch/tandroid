// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class l94 extends bec {
    static {
        bec.h(new l94());
    }

    public static cec i(String str, CharSequence charSequence, int i) {
        cec L = cec.L(l94.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((m94) view).a(cecVar.A, cecVar.m, cecVar.n);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new m94(0, stbVar, context);
    }
}
