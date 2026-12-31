// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fk3 extends q5a {
    public final /* synthetic */ h5a[] i2;
    public final /* synthetic */ jl3 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk3(jl3 jl3Var, jl3 jl3Var2, Activity activity, Integer num, wue wueVar, h5a[] h5aVarArr) {
        super(jl3Var2, activity, true, num, 0, wueVar);
        this.j2 = jl3Var;
        this.i2 = h5aVarArr;
    }

    @Override // q5a
    public final boolean E(nxc nxcVar) {
        int i;
        if (nxcVar == null) {
            return true;
        }
        i = ((e) this.j2).currentAccount;
        return l0b.v(i, false).k(nxcVar.id) == null || gg7.g1().getInt("statusgiftpage", 0) >= 2;
    }

    @Override // q5a
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        int i;
        int i2;
        int i3;
        wue wueVar;
        rwb rwbVar;
        h5a[] h5aVarArr = this.i2;
        jl3 jl3Var = this.j2;
        if (l == null) {
            rwbVar = new uwb();
        } else if (nxcVar != null) {
            i = ((e) jl3Var).currentAccount;
            etc k = l0b.v(i, false).k(nxcVar.id);
            if (k != null && gg7.g1().getInt("statusgiftpage", 0) < 2) {
                gg7.g1().edit().putInt("statusgiftpage", gg7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) jl3Var).currentAccount;
                i3 = ((e) jl3Var).currentAccount;
                long e = zhf.h(i3).e();
                wueVar = ((e) jl3Var).resourceProvider;
                zxa zxaVar = new zxa(context, i2, e, wueVar, null);
                zxaVar.n2(k, null);
                zxaVar.u2();
                zxaVar.show();
                h5a h5aVar = h5aVarArr[0];
                if (h5aVar != null) {
                    jl3Var.Q0 = null;
                    h5aVar.dismiss();
                    return;
                }
                return;
            }
            wwb wwbVar = new wwb();
            wwbVar.collectible_id = nxcVar.id;
            rwbVar = wwbVar;
            if (num != null) {
                wwbVar.flags |= 1;
                wwbVar.until = num.intValue();
                rwbVar = wwbVar;
            }
        } else {
            swb swbVar = new swb();
            swbVar.document_id = l.longValue();
            rwbVar = swbVar;
            if (num != null) {
                swbVar.flags |= 1;
                swbVar.until = num.intValue();
                rwbVar = swbVar;
            }
        }
        jl3Var.getMessagesController().A5(rwbVar, nxcVar);
        if (l != null) {
            no noVar = jl3Var.J3;
            p99 p99Var = new p99();
            long longValue = l.longValue();
            p99Var.g = longValue;
            p99Var.h = longValue;
            noVar.a(p99Var);
        }
        h5a h5aVar2 = h5aVarArr[0];
        if (h5aVar2 != null) {
            jl3Var.Q0 = null;
            h5aVar2.dismiss();
        }
    }
}
