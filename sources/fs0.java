// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class fs0 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new fs0());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        gs0 gs0Var = (gs0) view;
        sac sacVar = (sac) cecVar.H;
        gs0Var.a.setText(sacVar.b);
        gs0Var.b.setText(sacVar.c);
        if (gs0Var.c != z) {
            gs0Var.invalidate();
        }
        gs0Var.c = z;
        gs0Var.setWillNotDraw(!z);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new gs0(context);
    }
}
