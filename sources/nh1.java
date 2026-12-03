// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class nh1 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new nh1());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        oh1 oh1Var = (oh1) view;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        oh1Var.setText(charSequence);
        oh1Var.r.setText(charSequence2);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new oh1(context, stbVar);
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
