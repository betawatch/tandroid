// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bp0 extends dz0 {
    public static bp0 n1;
    public final zo0 k1;
    public final qca l1;
    public boolean m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public bp0(Activity activity, yp0 yp0Var, qca qcaVar, ule uleVar, boolean z) {
        super(1, uleVar, (Context) activity, true);
        byte b = 1;
        this.l1 = qcaVar;
        byte b2 = 0;
        Object[] objArr = 0;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        p0(0);
        D();
        nm.q3(this, so2.h(yle.u0(yle.b5, this.K0)) > 0.699999988079071d);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
        zo0 zo0Var = new zo0(this, getContext(), qcaVar, uleVar, yp0Var);
        this.k1 = zo0Var;
        zo0Var.setOverScrollMode(2);
        zo0Var.setClipToPadding(false);
        zo0Var.setAdapter(new ap0(yp0Var, qcaVar));
        zo0Var.setPosition(0);
        this.Q = zo0Var;
        yp0Var.n2 = new yo0(this, b2);
        byte b3 = 10;
        yp0Var.l2 = new gj2(this, qcaVar, objArr == true ? 1 : 0, b3);
        qcaVar.o2 = new d57(this, yp0Var, uleVar, b3);
        qcaVar.m2 = new yo0(this, b);
        if (!z) {
            mk7.w1(this.a).S1().T();
        }
        o41.a(this.c, new o00(b));
    }

    public static void z0(e eVar, ule uleVar, long j, ymc ymcVar) {
        if (n1 != null) {
            return;
        }
        boolean z = uleVar instanceof y73;
        e hw0Var = z ? new hw0(eVar) : eVar;
        bp0 bp0Var = new bp0(eVar.getParentActivity(), new yp0(hw0Var, j, ymcVar), new qca(hw0Var, j), hw0Var.getResourceProvider(), z);
        bp0Var.show();
        n1 = bp0Var;
    }

    @Override // dz0
    public final void C() {
        super.C();
        n1 = null;
    }

    @Override // dz0
    public final void X(Configuration configuration) {
        this.l1.X(configuration);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        zo0 zo0Var = this.k1;
        if (zo0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        qca qcaVar = this.l1;
        HashSet hashSet = qcaVar.Y1;
        int size = hashSet.size();
        HashSet hashSet2 = qcaVar.Z1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                nm.x1(qcaVar.b);
            }
            zo0Var.E(0);
            return;
        }
        byte b = qcaVar.l2;
        Context context = qcaVar.getContext();
        ule uleVar = qcaVar.K0;
        kca kcaVar = new kca(qcaVar, (byte) 0);
        byte b2 = 6;
        kca kcaVar2 = new kca(qcaVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
        String M0 = fj6.M0(2131743250, "UnsavedChanges");
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = b != 1 ? b != 2 ? b != 3 ? "" : fj6.M0(2131753551, "BoostingApplyChangesCountries") : fj6.M0(2131753552, "BoostingApplyChangesChannels") : fj6.M0(2131753550, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(fj6.M0(2131754169, "ApplyTheme"), new ag0(kcaVar, b2));
        alertDialog$Builder.g(fj6.M0(2131751329, "Discard"), new ag0(kcaVar2, (byte) 7));
        alertDialog$Builder.o();
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }
}
