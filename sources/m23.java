// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m23 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new m23());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        pja pjaVar = (pja) view;
        pjaVar.w = (TLRPC.TL_help_country) zqcVar.H;
        pjaVar.f();
        pjaVar.setDivider(z);
        pjaVar.c(zqcVar.e, false);
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.K(zqcVar2);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        pja pjaVar = new pja(context, f6cVar);
        pjaVar.setBackground(null);
        return pjaVar;
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.L(zqcVar2);
    }
}
