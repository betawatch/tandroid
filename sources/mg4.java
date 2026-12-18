// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mg4 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new mg4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        tg4 tg4Var = (tg4) view;
        tg4Var.e0 = z;
        tg4Var.setHost(qscVar instanceof pg4 ? (pg4) qscVar : null);
        if (tg4Var.M0 != 0.0f) {
            tg4Var.M0 = 0.0f;
            tg4Var.invalidate();
        }
        tg4Var.setScrimHidden(false);
        tg4Var.x((ug7) zqcVar.H, (ArrayList) zqcVar.I);
        tg4Var.invalidate();
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.H == zqcVar2.H && Objects.equals(zqcVar.I, zqcVar2.I) && zqcVar.j == zqcVar2.j;
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new tg4(i, f6cVar, context);
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.d == zqcVar2.d && zqcVar.C == zqcVar2.C;
    }
}
