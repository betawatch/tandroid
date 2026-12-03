// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ao0 extends ky0 {
    public static ao0 k1;
    public final xn0 h1;
    public final d8a i1;
    public boolean j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao0(Activity activity, xo0 xo0Var, d8a d8aVar, rtb rtbVar, boolean z) {
        super(1, rtbVar, (Context) activity, true);
        byte b = 1;
        this.i1 = d8aVar;
        byte b2 = 0;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        F();
        ol.m3(this, lo2.h(wtb.v0(wtb.h5, this.H0)) > 0.699999988079071d);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
        xn0 xn0Var = new xn0(this, getContext(), d8aVar, rtbVar, xo0Var);
        this.h1 = xn0Var;
        xn0Var.setOverScrollMode(2);
        xn0Var.setClipToPadding(false);
        xn0Var.setAdapter(new yn0(xo0Var, d8aVar));
        xn0Var.setPosition(0);
        this.N = xn0Var;
        xo0Var.k2 = new wn0(this, b2);
        xo0Var.i2 = new m17(this, d8aVar, (byte) 9);
        d8aVar.l2 = new zn0(this, xo0Var, rtbVar);
        d8aVar.j2 = new wn0(this, b);
        if (!z) {
            yg7.s1(this.a).O1().T();
        }
        t31.a(this.c, new nz(b));
    }

    public static void y0(e eVar, rtb rtbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (k1 != null) {
            return;
        }
        boolean z = rtbVar instanceof w73;
        e ov0Var = z ? new ov0(eVar) : eVar;
        ao0 ao0Var = new ao0(eVar.getParentActivity(), new xo0(ov0Var, j, prepaidGiveaway), new d8a(ov0Var, j), ov0Var.getResourceProvider(), z);
        ao0Var.show();
        k1 = ao0Var;
    }

    @Override // ky0
    public final void E() {
        super.E();
        k1 = null;
    }

    @Override // ky0
    public final void W(Configuration configuration) {
        this.i1.W(configuration);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        xn0 xn0Var = this.h1;
        if (xn0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        d8a d8aVar = this.i1;
        HashSet hashSet = d8aVar.V1;
        int size = hashSet.size();
        HashSet hashSet2 = d8aVar.W1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                ol.u1(d8aVar.b);
            }
            xn0Var.D(0);
            return;
        }
        byte b = d8aVar.i2;
        Context context = d8aVar.getContext();
        rtb rtbVar = d8aVar.H0;
        y7a y7aVar = new y7a(d8aVar, (byte) 0);
        y7a y7aVar2 = new y7a(d8aVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        String M0 = of6.M0(2131743476, "UnsavedChanges");
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = b != 1 ? b != 2 ? b != 3 ? "" : of6.M0(2131753581, "BoostingApplyChangesCountries") : of6.M0(2131753582, "BoostingApplyChangesChannels") : of6.M0(2131753580, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(of6.M0(2131754201, "ApplyTheme"), new ah0(y7aVar, (byte) 4));
        alertDialog$Builder.g(of6.M0(2131751363, "Discard"), new ah0(y7aVar2, (byte) 5));
        alertDialog$Builder.o();
    }

    @Override // ky0
    public final boolean z() {
        return false;
    }
}
