// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bp0 extends dz0 {
    public static bp0 n1;
    public final zo0 k1;
    public final waa l1;
    public boolean m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public bp0(Activity activity, yp0 yp0Var, waa waaVar, wie wieVar, boolean z) {
        super(1, wieVar, (Context) activity, true);
        byte b = 1;
        this.l1 = waaVar;
        byte b2 = 0;
        Object[] objArr = 0;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        p0(0);
        D();
        nm.q3(this, ro2.h(aje.u0(aje.b5, this.K0)) > 0.699999988079071d);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
        zo0 zo0Var = new zo0(this, getContext(), waaVar, wieVar, yp0Var);
        this.k1 = zo0Var;
        zo0Var.setOverScrollMode(2);
        zo0Var.setClipToPadding(false);
        zo0Var.setAdapter(new ap0(yp0Var, waaVar));
        zo0Var.setPosition(0);
        this.Q = zo0Var;
        yp0Var.n2 = new yo0(this, b2);
        byte b3 = 10;
        yp0Var.l2 = new fj2(this, waaVar, objArr == true ? 1 : 0, b3);
        waaVar.o2 = new w37(this, yp0Var, wieVar, b3);
        waaVar.m2 = new yo0(this, b);
        if (!z) {
            gj7.w1(this.a).S1().T();
        }
        n41.a(this.c, new o00(b));
    }

    public static void z0(e eVar, wie wieVar, long j, gkc gkcVar) {
        if (n1 != null) {
            return;
        }
        boolean z = wieVar instanceof x73;
        e hw0Var = z ? new hw0(eVar) : eVar;
        bp0 bp0Var = new bp0(eVar.getParentActivity(), new yp0(hw0Var, j, gkcVar), new waa(hw0Var, j), hw0Var.getResourceProvider(), z);
        bp0Var.show();
        n1 = bp0Var;
    }

    @Override // dz0
    public final void C() {
        super.C();
        n1 = null;
    }

    @Override // dz0
    public final void W(Configuration configuration) {
        this.l1.W(configuration);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        zo0 zo0Var = this.k1;
        if (zo0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        waa waaVar = this.l1;
        HashSet hashSet = waaVar.Y1;
        int size = hashSet.size();
        HashSet hashSet2 = waaVar.Z1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                nm.x1(waaVar.b);
            }
            zo0Var.E(0);
            return;
        }
        byte b = waaVar.l2;
        Context context = waaVar.getContext();
        wie wieVar = waaVar.K0;
        paa paaVar = new paa(waaVar, (byte) 0);
        byte b2 = 6;
        paa paaVar2 = new paa(waaVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        String M0 = ki6.M0(2131743284, "UnsavedChanges");
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = b != 1 ? b != 2 ? b != 3 ? "" : ki6.M0(2131753551, "BoostingApplyChangesCountries") : ki6.M0(2131753552, "BoostingApplyChangesChannels") : ki6.M0(2131753550, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(ki6.M0(2131754169, "ApplyTheme"), new ag0(paaVar, b2));
        alertDialog$Builder.g(ki6.M0(2131751329, "Discard"), new ag0(paaVar2, (byte) 7));
        alertDialog$Builder.o();
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }
}
