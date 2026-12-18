// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class mv9 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new mv9());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((nv9) view).c = (mm0) zqcVar.H;
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new nv9(context, f6cVar);
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}
