// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class hk9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new hk9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ((ik9) view).i((kl0) cecVar.H, (rn9) cecVar.I);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        ik9 ik9Var = new ik9(i, stbVar, context);
        ik9Var.setBackground(new em9(wtb.v0(wtb.d6, stbVar)));
        return ik9Var;
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
