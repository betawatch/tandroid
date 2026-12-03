// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class id6 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new id6());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((jd6) view).set((od6) cecVar.H);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        jd6 jd6Var = new jd6(i, context, false);
        jd6Var.setLayoutParams(new bd9(-2, -2));
        return jd6Var;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.H == cecVar2.H;
    }
}
