// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class hn2 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new hn2());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        view.requestLayout();
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        in2 in2Var = new in2(context, stbVar, (byte) 0);
        in2Var.setIsSingleCell(true);
        in2Var.setViewType(35);
        return in2Var;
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
