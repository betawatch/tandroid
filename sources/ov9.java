// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ov9 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new ov9());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        pv9 pv9Var = (pv9) view;
        mm0 mm0Var = (mm0) zqcVar.H;
        ix9 ix9Var = (ix9) zqcVar.I;
        pv9Var.a = mm0Var;
        pv9Var.w = ix9Var;
        pv9Var.x = on6.a0;
        pv9Var.c(mm0Var);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new pv9(context, f6cVar);
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}
