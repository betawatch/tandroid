// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class do0 extends my0 {
    public static do0 o1;
    public final ao0 l1;
    public final l5a m1;
    public boolean n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public do0(Activity activity, ap0 ap0Var, l5a l5aVar, wqb wqbVar, boolean z) {
        super(1, wqbVar, (Context) activity, true);
        byte b = 1;
        this.m1 = l5aVar;
        byte b2 = 0;
        Object[] objArr = 0;
        this.w0 = false;
        this.v0 = false;
        this.T0 = false;
        t0(0);
        J();
        hm.l3(this, co2.h(brb.v0(brb.h5, this.J0)) > 0.699999988079071d);
        this.n1 = getContext().getResources().getConfiguration().orientation == 2;
        ao0 ao0Var = new ao0(this, getContext(), l5aVar, wqbVar, ap0Var);
        this.l1 = ao0Var;
        ao0Var.setOverScrollMode(2);
        ao0Var.setClipToPadding(false);
        ao0Var.setAdapter(new bo0(ap0Var, l5aVar));
        ao0Var.setPosition(0);
        this.O = ao0Var;
        ap0Var.o2 = new zn0(this, b2);
        ap0Var.m2 = new si2(this, l5aVar, objArr == true ? 1 : 0, (byte) 11);
        l5aVar.p2 = new co0(this, ap0Var, wqbVar);
        l5aVar.n2 = new zn0(this, b);
        if (!z) {
            ye7.t1(this.a).P1().T();
        }
        v31.a(this.c, new oz(b));
    }

    public static void E0(e eVar, wqb wqbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (o1 != null) {
            return;
        }
        boolean z = wqbVar instanceof f73;
        e qv0Var = z ? new qv0(eVar) : eVar;
        do0 do0Var = new do0(eVar.getParentActivity(), new ap0(qv0Var, j, prepaidGiveaway), new l5a(qv0Var, j), qv0Var.getResourceProvider(), z);
        do0Var.show();
        o1 = do0Var;
    }

    @Override // my0
    public final boolean D() {
        return false;
    }

    @Override // my0
    public final void H() {
        super.H();
        o1 = null;
    }

    @Override // my0
    public final void a0(Configuration configuration) {
        this.m1.a0(configuration);
        this.n1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // my0, android.app.Dialog
    public final void onBackPressed() {
        ao0 ao0Var = this.l1;
        if (ao0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        l5a l5aVar = this.m1;
        HashSet hashSet = l5aVar.Z1;
        int size = hashSet.size();
        HashSet hashSet2 = l5aVar.a2;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                hm.t1(l5aVar.b);
            }
            ao0Var.F(0);
            return;
        }
        byte b = l5aVar.m2;
        Context context = l5aVar.getContext();
        wqb wqbVar = l5aVar.J0;
        g5a g5aVar = new g5a(l5aVar, (byte) 0);
        byte b2 = 6;
        g5a g5aVar2 = new g5a(l5aVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        String M0 = nd6.M0(2131743458, "UnsavedChanges");
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = b != 1 ? b != 2 ? b != 3 ? "" : nd6.M0(2131753557, "BoostingApplyChangesCountries") : nd6.M0(2131753558, "BoostingApplyChangesChannels") : nd6.M0(2131753556, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(nd6.M0(2131754177, "ApplyTheme"), new zg0(g5aVar, (byte) 5));
        alertDialog$Builder.g(nd6.M0(2131751339, "Discard"), new zg0(g5aVar2, b2));
        alertDialog$Builder.o();
    }
}
