// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class el9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new el9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        fl9 fl9Var = (fl9) view;
        kl0 kl0Var = (kl0) cecVar.H;
        wm9 wm9Var = (wm9) cecVar.I;
        fl9Var.a = kl0Var;
        fl9Var.w = wm9Var;
        fl9Var.x = qf6.a0;
        fl9Var.c(kl0Var);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new fl9(context, stbVar);
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
