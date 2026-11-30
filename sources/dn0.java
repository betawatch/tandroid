// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dn0 extends nx0 {
    public static dn0 o1;
    public final an0 l1;
    public final l6a m1;
    public boolean n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn0(Activity activity, ao0 ao0Var, l6a l6aVar, trb trbVar, boolean z) {
        super(1, trbVar, (Context) activity, true);
        byte b = 1;
        this.m1 = l6aVar;
        byte b2 = 0;
        this.w0 = false;
        this.v0 = false;
        this.T0 = false;
        t0(0);
        J();
        hl.m3(this, fn2.h(xrb.v0(xrb.h5, this.J0)) > 0.699999988079071d);
        this.n1 = getContext().getResources().getConfiguration().orientation == 2;
        an0 an0Var = new an0(this, getContext(), l6aVar, trbVar, ao0Var);
        this.l1 = an0Var;
        an0Var.setOverScrollMode(2);
        an0Var.setClipToPadding(false);
        an0Var.setAdapter(new bn0(ao0Var, l6aVar));
        an0Var.setPosition(0);
        this.O = an0Var;
        ao0Var.o2 = new zm0(this, b2);
        ao0Var.m2 = new vz6((Object) this, (Object) l6aVar, (byte) 9);
        l6aVar.p2 = new cn0(this, ao0Var, trbVar);
        l6aVar.n2 = new zm0(this, b);
        if (!z) {
            ef7.s1(this.a).O1().T();
        }
        w21.a(this.c, new oy(b));
    }

    public static void E0(e eVar, trb trbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (o1 != null) {
            return;
        }
        boolean z = trbVar instanceof j63;
        e qu0Var = z ? new qu0(eVar) : eVar;
        dn0 dn0Var = new dn0(eVar.getParentActivity(), new ao0(qu0Var, j, prepaidGiveaway), new l6a(qu0Var, j), qu0Var.getResourceProvider(), z);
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
    public final void a0(Configuration configuration) {
        this.m1.a0(configuration);
        this.n1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        an0 an0Var = this.l1;
        if (an0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        l6a l6aVar = this.m1;
        HashSet hashSet = l6aVar.Z1;
        int size = hashSet.size();
        HashSet hashSet2 = l6aVar.a2;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                hl.u1(l6aVar.b);
            }
            an0Var.F(0);
            return;
        }
        byte b = l6aVar.m2;
        Context context = l6aVar.getContext();
        trb trbVar = l6aVar.J0;
        g6a g6aVar = new g6a(l6aVar, (byte) 0);
        g6a g6aVar2 = new g6a(l6aVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        String M0 = xd6.M0(2131743482, "UnsavedChanges");
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        byte b2 = 3;
        idVar.U = b != 1 ? b != 2 ? b != 3 ? "" : xd6.M0(2131753581, "BoostingApplyChangesCountries") : xd6.M0(2131753582, "BoostingApplyChangesChannels") : xd6.M0(2131753580, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(xd6.M0(2131754201, "ApplyTheme"), new tg0(g6aVar, b2));
        alertDialog$Builder.g(xd6.M0(2131751363, "Discard"), new tg0(g6aVar2, (byte) 4));
        alertDialog$Builder.o();
    }
}
