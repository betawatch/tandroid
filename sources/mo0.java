// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mo0 extends vy0 {
    public static mo0 k1;
    public final jo0 h1;
    public final jaa i1;
    public boolean j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo0(Activity activity, jp0 jp0Var, jaa jaaVar, ewb ewbVar, boolean z) {
        super(1, ewbVar, (Context) activity, true);
        byte b = 1;
        this.i1 = jaaVar;
        byte b2 = 0;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        F();
        am.o3(this, vo2.h(jwb.w0(jwb.h5, this.H0)) > 0.699999988079071d);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
        jo0 jo0Var = new jo0(this, getContext(), jaaVar, ewbVar, jp0Var);
        this.h1 = jo0Var;
        jo0Var.setOverScrollMode(2);
        jo0Var.setClipToPadding(false);
        jo0Var.setAdapter(new ko0(jp0Var, jaaVar));
        jo0Var.setPosition(0);
        this.N = jo0Var;
        jp0Var.k2 = new io0(this, b2);
        jp0Var.i2 = new w27(this, jaaVar, (byte) 8);
        jaaVar.l2 = new lo0(this, jp0Var, ewbVar);
        jaaVar.j2 = new io0(this, b);
        if (!z) {
            li7.s1(this.a).O1().T();
        }
        e41.a(this.c, new yz(b));
    }

    public static void y0(e eVar, ewb ewbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (k1 != null) {
            return;
        }
        boolean z = ewbVar instanceof e83;
        e zv0Var = z ? new zv0(eVar) : eVar;
        mo0 mo0Var = new mo0(eVar.getParentActivity(), new jp0(zv0Var, j, prepaidGiveaway), new jaa(zv0Var, j), zv0Var.getResourceProvider(), z);
        mo0Var.show();
        k1 = mo0Var;
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    @Override // vy0
    public final void E() {
        super.E();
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
        jaa jaaVar = this.i1;
        HashSet hashSet = jaaVar.V1;
        int size = hashSet.size();
        HashSet hashSet2 = jaaVar.W1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                am.w1(jaaVar.b);
            }
            jo0Var.C(0);
            return;
        }
        byte b = jaaVar.i2;
        Context context = jaaVar.getContext();
        ewb ewbVar = jaaVar.H0;
        eaa eaaVar = new eaa(jaaVar, (byte) 0);
        eaa eaaVar2 = new eaa(jaaVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        String M0 = jh6.M0(2131743409, "UnsavedChanges");
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = b != 1 ? b != 2 ? b != 3 ? "" : jh6.M0(2131753583, "BoostingApplyChangesCountries") : jh6.M0(2131753584, "BoostingApplyChangesChannels") : jh6.M0(2131753582, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(jh6.M0(2131754201, "ApplyTheme"), new mh0(eaaVar, (byte) 4));
        alertDialog$Builder.g(jh6.M0(2131751365, "Discard"), new mh0(eaaVar2, (byte) 5));
        alertDialog$Builder.o();
    }
}
