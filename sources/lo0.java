// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lo0 extends vy0 {
    public static lo0 k1;
    public final io0 h1;
    public final raa i1;
    public boolean j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo0(Activity activity, ip0 ip0Var, raa raaVar, iwb iwbVar, boolean z) {
        super(1, iwbVar, (Context) activity, true);
        byte b = 1;
        this.i1 = raaVar;
        byte b2 = 0;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        G();
        bm.o3(this, vo2.h(nwb.w0(nwb.h5, this.H0)) > 0.699999988079071d);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
        io0 io0Var = new io0(this, getContext(), raaVar, iwbVar, ip0Var);
        this.h1 = io0Var;
        io0Var.setOverScrollMode(2);
        io0Var.setClipToPadding(false);
        io0Var.setAdapter(new jo0(ip0Var, raaVar));
        io0Var.setPosition(0);
        this.N = io0Var;
        ip0Var.k2 = new ho0(this, b2);
        ip0Var.i2 = new i37(this, raaVar, (byte) 8);
        raaVar.l2 = new ko0(this, ip0Var, iwbVar);
        raaVar.j2 = new ho0(this, b);
        if (!z) {
            xi7.s1(this.a).O1().T();
        }
        e41.a(this.c, new zz(b));
    }

    public static void y0(e eVar, iwb iwbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (k1 != null) {
            return;
        }
        boolean z = iwbVar instanceof g83;
        e zv0Var = z ? new zv0(eVar) : eVar;
        lo0 lo0Var = new lo0(eVar.getParentActivity(), new ip0(zv0Var, j, prepaidGiveaway), new raa(zv0Var, j), zv0Var.getResourceProvider(), z);
        lo0Var.show();
        k1 = lo0Var;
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
        io0 io0Var = this.h1;
        if (io0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        raa raaVar = this.i1;
        HashSet hashSet = raaVar.V1;
        int size = hashSet.size();
        HashSet hashSet2 = raaVar.W1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                bm.w1(raaVar.b);
            }
            io0Var.E(0);
            return;
        }
        byte b = raaVar.i2;
        Context context = raaVar.getContext();
        iwb iwbVar = raaVar.H0;
        maa maaVar = new maa(raaVar, (byte) 0);
        maa maaVar2 = new maa(raaVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        String M0 = kh6.M0(2131743423, "UnsavedChanges");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = b != 1 ? b != 2 ? b != 3 ? "" : kh6.M0(2131753582, "BoostingApplyChangesCountries") : kh6.M0(2131753583, "BoostingApplyChangesChannels") : kh6.M0(2131753581, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(kh6.M0(2131754201, "ApplyTheme"), new lh0(maaVar, (byte) 4));
        alertDialog$Builder.g(kh6.M0(2131751364, "Discard"), new lh0(maaVar2, (byte) 5));
        alertDialog$Builder.o();
    }
}
