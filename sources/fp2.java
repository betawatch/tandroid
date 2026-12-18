// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class fp2 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new fp2());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        view.requestLayout();
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        gp2 gp2Var = new gp2(context, f6cVar, (byte) 0);
        gp2Var.setIsSingleCell(true);
        gp2Var.setViewType(35);
        return gp2Var;
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.d == zqcVar2.d;
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}
