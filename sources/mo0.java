// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mo0 extends vy0 {
    public static mo0 k1;
    public final jo0 h1;
    public final rba i1;
    public boolean j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo0(Activity activity, jp0 jp0Var, rba rbaVar, yxb yxbVar, boolean z) {
        super(1, yxbVar, (Context) activity, true);
        byte b = 1;
        this.i1 = rbaVar;
        byte b2 = 0;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        G();
        bm.o3(this, hp2.h(cyb.u0(cyb.b5, this.H0)) > 0.699999988079071d);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
        jo0 jo0Var = new jo0(this, getContext(), rbaVar, yxbVar, jp0Var);
        this.h1 = jo0Var;
        jo0Var.setOverScrollMode(2);
        jo0Var.setClipToPadding(false);
        jo0Var.setAdapter(new ko0(jp0Var, rbaVar));
        jo0Var.setPosition(0);
        this.N = jo0Var;
        jp0Var.k2 = new io0(this, b2);
        jp0Var.i2 = new u37(this, rbaVar, (byte) 8);
        rbaVar.l2 = new lo0(this, jp0Var, yxbVar);
        rbaVar.j2 = new io0(this, b);
        if (!z) {
            lj7.s1(this.a).O1().T();
        }
        e41.a(this.c, new zz(b));
    }

    public static void y0(e eVar, yxb yxbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (k1 != null) {
            return;
        }
        boolean z = yxbVar instanceof s83;
        e zv0Var = z ? new zv0(eVar) : eVar;
        mo0 mo0Var = new mo0(eVar.getParentActivity(), new jp0(zv0Var, j, prepaidGiveaway), new rba(zv0Var, j), zv0Var.getResourceProvider(), z);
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
        rba rbaVar = this.i1;
        HashSet hashSet = rbaVar.V1;
        int size = hashSet.size();
        HashSet hashSet2 = rbaVar.W1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                bm.w1(rbaVar.b);
            }
            jo0Var.E(0);
            return;
        }
        byte b = rbaVar.i2;
        Context context = rbaVar.getContext();
        yxb yxbVar = rbaVar.H0;
        mba mbaVar = new mba(rbaVar, (byte) 0);
        mba mbaVar2 = new mba(rbaVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context);
        String M0 = hi6.M0(2131743393, "UnsavedChanges");
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = b != 1 ? b != 2 ? b != 3 ? "" : hi6.M0(2131753583, "BoostingApplyChangesCountries") : hi6.M0(2131753584, "BoostingApplyChangesChannels") : hi6.M0(2131753582, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(hi6.M0(2131754201, "ApplyTheme"), new mh0(mbaVar, (byte) 4));
        alertDialog$Builder.g(hi6.M0(2131751365, "Discard"), new mh0(mbaVar2, (byte) 5));
        alertDialog$Builder.o();
    }
}
