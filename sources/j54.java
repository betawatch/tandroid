// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class j54 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new j54());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        k54 k54Var = (k54) view;
        k54Var.n = (qic) cecVar.H;
        k54Var.r = cecVar;
        k54Var.b(cecVar.A, false);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new k54(context, stbVar);
    }
}
