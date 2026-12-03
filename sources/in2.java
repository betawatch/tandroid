// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class in2 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new in2());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        view.requestLayout();
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        jn2 jn2Var = new jn2(context, stbVar, (byte) 0);
        jn2Var.setIsSingleCell(true);
        jn2Var.setViewType(35);
        return jn2Var;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d;
    }

    @Override // bec
    public final boolean f() {
        return false;
    }
}
