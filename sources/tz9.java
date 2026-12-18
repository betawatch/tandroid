// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tz9 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new tz9());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        uz9 uz9Var = (uz9) view;
        uz9Var.set((TL_iv.RichMessage) zqcVar.H);
        uz9Var.setTranslationLoading(zqcVar.e);
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.d == zqcVar2.d && zqcVar.H == zqcVar2.H && zqcVar.e == zqcVar2.e;
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        uz9 uz9Var = new uz9(i, f6cVar, context);
        uz9Var.setPadding(cm.M(20.0f), 0, cm.M(20.0f), cm.M(16.0f));
        return uz9Var;
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.d == zqcVar2.d;
    }
}
