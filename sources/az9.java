// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class az9 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new az9());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ((bz9) view).g((mm0) zqcVar.H, (zy9) zqcVar.I);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new bz9(i, f6cVar, context);
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}
