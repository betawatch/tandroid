// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
