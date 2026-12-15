// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mo0 extends vy0 {
    public static mo0 k1;
    public final jo0 h1;
    public final sba i1;
    public boolean j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo0(Activity activity, jp0 jp0Var, sba sbaVar, ayb aybVar, boolean z) {
        super(1, aybVar, (Context) activity, true);
        byte b = 1;
        this.i1 = sbaVar;
        byte b2 = 0;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        G();
        bm.o3(this, hp2.h(eyb.u0(eyb.b5, this.H0)) > 0.699999988079071d);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
        jo0 jo0Var = new jo0(this, getContext(), sbaVar, aybVar, jp0Var);
        this.h1 = jo0Var;
        jo0Var.setOverScrollMode(2);
        jo0Var.setClipToPadding(false);
        jo0Var.setAdapter(new ko0(jp0Var, sbaVar));
        jo0Var.setPosition(0);
        this.N = jo0Var;
        jp0Var.k2 = new io0(this, b2);
        jp0Var.i2 = new v37(this, sbaVar, (byte) 8);
        sbaVar.l2 = new lo0(this, jp0Var, aybVar);
        sbaVar.j2 = new io0(this, b);
        if (!z) {
            mj7.s1(this.a).O1().T();
        }
        e41.a(this.c, new zz(b));
    }

    public static void y0(e eVar, ayb aybVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (k1 != null) {
            return;
        }
        boolean z = aybVar instanceof s83;
        e zv0Var = z ? new zv0(eVar) : eVar;
        mo0 mo0Var = new mo0(eVar.getParentActivity(), new jp0(zv0Var, j, prepaidGiveaway), new sba(zv0Var, j), zv0Var.getResourceProvider(), z);
        mo0Var.show();
        k1 = mo0Var;
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    @Override // vy0
    public final void F() {
        super.F();
        k1 = null;
    }

    @Override // vy0
    public final void W(Configuration configuration) {
        this.i1.W(configuration);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        jo0 jo0Var = this.h1;
        if (jo0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        sba sbaVar = this.i1;
        HashSet hashSet = sbaVar.V1;
        int size = hashSet.size();
        HashSet hashSet2 = sbaVar.W1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                bm.w1(sbaVar.b);
            }
            jo0Var.E(0);
            return;
        }
        byte b = sbaVar.i2;
        Context context = sbaVar.getContext();
        ayb aybVar = sbaVar.H0;
        nba nbaVar = new nba(sbaVar, (byte) 0);
        nba nbaVar2 = new nba(sbaVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
        String M0 = ii6.M0(2131743393, "UnsavedChanges");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = b != 1 ? b != 2 ? b != 3 ? "" : ii6.M0(2131753583, "BoostingApplyChangesCountries") : ii6.M0(2131753584, "BoostingApplyChangesChannels") : ii6.M0(2131753582, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(ii6.M0(2131754201, "ApplyTheme"), new mh0(nbaVar, (byte) 4));
        alertDialog$Builder.g(ii6.M0(2131751365, "Discard"), new mh0(nbaVar2, (byte) 5));
        alertDialog$Builder.o();
    }
}
