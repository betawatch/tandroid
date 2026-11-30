// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dn0 extends nx0 {
    public static dn0 o1;
    public final an0 l1;
    public final e5a m1;
    public boolean n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn0(Activity activity, ao0 ao0Var, e5a e5aVar, kqb kqbVar, boolean z) {
        super(1, kqbVar, (Context) activity, true);
        byte b = 1;
        this.m1 = e5aVar;
        byte b2 = 0;
        this.w0 = false;
        this.v0 = false;
        this.T0 = false;
        s0(0);
        J();
        gl.m3(this, en2.h(pqb.v0(pqb.h5, this.J0)) > 0.699999988079071d);
        this.n1 = getContext().getResources().getConfiguration().orientation == 2;
        an0 an0Var = new an0(this, getContext(), e5aVar, kqbVar, ao0Var);
        this.l1 = an0Var;
        an0Var.setOverScrollMode(2);
        an0Var.setClipToPadding(false);
        an0Var.setAdapter(new bn0(ao0Var, e5aVar));
        an0Var.setPosition(0);
        this.O = an0Var;
        ao0Var.o2 = new zm0(this, b2);
        ao0Var.m2 = new uy6((Object) this, (Object) e5aVar, (byte) 9);
        e5aVar.p2 = new cn0(this, ao0Var, kqbVar);
        e5aVar.n2 = new zm0(this, b);
        if (!z) {
            ce7.s1(this.a).O1().T();
        }
        w21.a(this.c, new oy(b));
    }

    public static void E0(e eVar, kqb kqbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (o1 != null) {
            return;
        }
        boolean z = kqbVar instanceof g63;
        e qu0Var = z ? new qu0(eVar) : eVar;
        dn0 dn0Var = new dn0(eVar.getParentActivity(), new ao0(qu0Var, j, prepaidGiveaway), new e5a(qu0Var, j), qu0Var.getResourceProvider(), z);
        dn0Var.show();
        o1 = dn0Var;
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    @Override // nx0
    public final void H() {
        super.H();
        o1 = null;
    }

    @Override // nx0
    public final void Z(Configuration configuration) {
        this.m1.Z(configuration);
        this.n1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        an0 an0Var = this.l1;
        if (an0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        e5a e5aVar = this.m1;
        HashSet hashSet = e5aVar.Z1;
        int size = hashSet.size();
        HashSet hashSet2 = e5aVar.a2;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                gl.u1(e5aVar.b);
            }
            an0Var.F(0);
            return;
        }
        byte b = e5aVar.m2;
        Context context = e5aVar.getContext();
        kqb kqbVar = e5aVar.J0;
        z4a z4aVar = new z4a(e5aVar, (byte) 0);
        z4a z4aVar2 = new z4a(e5aVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        String M0 = sc6.M0(2131743482, "UnsavedChanges");
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        byte b2 = 3;
        hdVar.U = b != 1 ? b != 2 ? b != 3 ? "" : sc6.M0(2131753581, "BoostingApplyChangesCountries") : sc6.M0(2131753582, "BoostingApplyChangesChannels") : sc6.M0(2131753580, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(sc6.M0(2131754201, "ApplyTheme"), new tg0(z4aVar, b2));
        alertDialog$Builder.g(sc6.M0(2131751363, "Discard"), new tg0(z4aVar2, (byte) 4));
        alertDialog$Builder.o();
    }
}
