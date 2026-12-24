// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ko0 extends ry0 {
    public static ko0 k1;
    public final ho0 h1;
    public final pda i1;
    public boolean j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko0(Activity activity, hp0 hp0Var, pda pdaVar, k0c k0cVar, boolean z) {
        super(1, k0cVar, (Context) activity, true);
        byte b = 1;
        this.i1 = pdaVar;
        byte b2 = 0;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        p0(0);
        F();
        bm.p3(this, fp2.h(p0c.u0(p0c.b5, this.H0)) > 0.699999988079071d);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
        ho0 ho0Var = new ho0(this, getContext(), pdaVar, k0cVar, hp0Var);
        this.h1 = ho0Var;
        ho0Var.setOverScrollMode(2);
        ho0Var.setClipToPadding(false);
        ho0Var.setAdapter(new io0(hp0Var, pdaVar));
        ho0Var.setPosition(0);
        this.N = ho0Var;
        hp0Var.k2 = new go0(this, b2);
        hp0Var.i2 = new a57((Object) this, (Object) pdaVar, (byte) 8);
        pdaVar.l2 = new jo0(this, hp0Var, k0cVar);
        pdaVar.j2 = new go0(this, b);
        if (!z) {
            pk7.u1(this.a).Q1().T();
        }
        b41.a(this.c, new a00(b));
    }

    public static void z0(e eVar, k0c k0cVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (k1 != null) {
            return;
        }
        boolean z = k0cVar instanceof n83;
        e vv0Var = z ? new vv0(eVar) : eVar;
        ko0 ko0Var = new ko0(eVar.getParentActivity(), new hp0(vv0Var, j, prepaidGiveaway), new pda(vv0Var, j), vv0Var.getResourceProvider(), z);
        ko0Var.show();
        k1 = ko0Var;
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    @Override // ry0
    public final void E() {
        super.E();
        k1 = null;
    }

    @Override // ry0
    public final void W(Configuration configuration) {
        this.i1.W(configuration);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // ry0, android.app.Dialog
    public final void onBackPressed() {
        ho0 ho0Var = this.h1;
        if (ho0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        pda pdaVar = this.i1;
        HashSet hashSet = pdaVar.V1;
        int size = hashSet.size();
        HashSet hashSet2 = pdaVar.W1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                bm.x1(pdaVar.b);
            }
            ho0Var.E(0);
            return;
        }
        byte b = pdaVar.i2;
        Context context = pdaVar.getContext();
        k0c k0cVar = pdaVar.H0;
        kda kdaVar = new kda(pdaVar, (byte) 0);
        kda kdaVar2 = new kda(pdaVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
        String M0 = wi6.M0(2131743312, "UnsavedChanges");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = b != 1 ? b != 2 ? b != 3 ? "" : wi6.M0(2131753583, "BoostingApplyChangesCountries") : wi6.M0(2131753584, "BoostingApplyChangesChannels") : wi6.M0(2131753582, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(wi6.M0(2131754201, "ApplyTheme"), new mh0(kdaVar, (byte) 4));
        alertDialog$Builder.g(wi6.M0(2131751362, "Discard"), new mh0(kdaVar2, (byte) 5));
        alertDialog$Builder.o();
    }
}
