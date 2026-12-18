// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class gl6 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new gl6());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((hl6) view).set((ml6) zqcVar.H);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        hl6 hl6Var = new hl6(i, context, false);
        hl6Var.setLayoutParams(new on9(-2, -2));
        return hl6Var;
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.H == zqcVar2.H;
    }
}
