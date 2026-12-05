// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bo0 extends ly0 {
    public static bo0 k1;
    public final yn0 h1;
    public final l9a i1;
    public boolean j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo0(Activity activity, yo0 yo0Var, l9a l9aVar, hvb hvbVar, boolean z) {
        super(1, hvbVar, (Context) activity, true);
        byte b = 1;
        this.i1 = l9aVar;
        byte b2 = 0;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        F();
        pl.n3(this, mo2.h(lvb.v0(lvb.h5, this.H0)) > 0.699999988079071d);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
        yn0 yn0Var = new yn0(this, getContext(), l9aVar, hvbVar, yo0Var);
        this.h1 = yn0Var;
        yn0Var.setOverScrollMode(2);
        yn0Var.setClipToPadding(false);
        yn0Var.setAdapter(new zn0(yo0Var, l9aVar));
        yn0Var.setPosition(0);
        this.N = yn0Var;
        yo0Var.k2 = new xn0(this, b2);
        yo0Var.i2 = new y17(this, l9aVar, (byte) 9);
        l9aVar.l2 = new ao0(this, yo0Var, hvbVar);
        l9aVar.j2 = new xn0(this, b);
        if (!z) {
            kh7.s1(this.a).O1().T();
        }
        u31.a(this.c, new oz(b));
    }

    public static void y0(e eVar, hvb hvbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (k1 != null) {
            return;
        }
        boolean z = hvbVar instanceof w73;
        e pv0Var = z ? new pv0(eVar) : eVar;
        bo0 bo0Var = new bo0(eVar.getParentActivity(), new yo0(pv0Var, j, prepaidGiveaway), new l9a(pv0Var, j), pv0Var.getResourceProvider(), z);
        bo0Var.show();
        k1 = bo0Var;
    }

    @Override // ly0
    public final void E() {
        super.E();
        k1 = null;
    }

    @Override // ly0
    public final void W(Configuration configuration) {
        this.i1.W(configuration);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        yn0 yn0Var = this.h1;
        if (yn0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        l9a l9aVar = this.i1;
        HashSet hashSet = l9aVar.V1;
        int size = hashSet.size();
        HashSet hashSet2 = l9aVar.W1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                pl.v1(l9aVar.b);
            }
            yn0Var.D(0);
            return;
        }
        byte b = l9aVar.i2;
        Context context = l9aVar.getContext();
        hvb hvbVar = l9aVar.H0;
        g9a g9aVar = new g9a(l9aVar, (byte) 0);
        g9a g9aVar2 = new g9a(l9aVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
        String M0 = ag6.M0(2131743431, "UnsavedChanges");
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = b != 1 ? b != 2 ? b != 3 ? "" : ag6.M0(2131753581, "BoostingApplyChangesCountries") : ag6.M0(2131753582, "BoostingApplyChangesChannels") : ag6.M0(2131753580, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(ag6.M0(2131754201, "ApplyTheme"), new bh0(g9aVar, (byte) 4));
        alertDialog$Builder.g(ag6.M0(2131751363, "Discard"), new bh0(g9aVar2, (byte) 5));
        alertDialog$Builder.o();
    }

    @Override // ly0
    public final boolean z() {
        return false;
    }
}
