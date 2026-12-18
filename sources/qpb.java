// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qpb extends yqc {
    public static final /* synthetic */ int c = 0;
    public nu2 b;

    static {
        yqc.h(new qpb());
    }

    @Override // yqc
    public final void a(bn9 bn9Var, View view, zqc zqcVar) {
        ((p0b) view).l(zqcVar != null && zqcVar.h, false);
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        p0b p0bVar = (p0b) view;
        p0bVar.k(zqcVar.w, (ug7) zqcVar.H, false);
        p0bVar.j(zqcVar.e, false);
        p0bVar.l(zqcVar.h, false);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        if (this.b == null) {
            this.b = new nu2(context, f6cVar);
        }
        p0b p0bVar = new p0b(context, this.b, i);
        p0bVar.A0 = true;
        p0bVar.h0 = true;
        return p0bVar;
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.r == zqcVar2.r && zqcVar.e == zqcVar2.e && zqcVar.C == zqcVar2.C;
    }
}
