// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class su9 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new su9());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((tu9) view).h((mm0) zqcVar.H, (ey9) zqcVar.I);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        tu9 tu9Var = new tu9(i, f6cVar, context);
        tu9Var.setBackground(new qw9(j6c.u0(j6c.X5, f6cVar)));
        return tu9Var;
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}
