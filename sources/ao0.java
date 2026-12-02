// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ao0 extends ky0 {
    public static ao0 k1;
    public final xn0 h1;
    public final e8a i1;
    public boolean j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao0(Activity activity, xo0 xo0Var, e8a e8aVar, stb stbVar, boolean z) {
        super(1, stbVar, (Context) activity, true);
        byte b = 1;
        this.i1 = e8aVar;
        byte b2 = 0;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        F();
        ol.m3(this, lo2.h(xtb.v0(xtb.h5, this.H0)) > 0.699999988079071d);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
        xn0 xn0Var = new xn0(this, getContext(), e8aVar, stbVar, xo0Var);
        this.h1 = xn0Var;
        xn0Var.setOverScrollMode(2);
        xn0Var.setClipToPadding(false);
        xn0Var.setAdapter(new yn0(xo0Var, e8aVar));
        xn0Var.setPosition(0);
        this.N = xn0Var;
        xo0Var.k2 = new wn0(this, b2);
        xo0Var.i2 = new n17(this, e8aVar, (byte) 9);
        e8aVar.l2 = new zn0(this, xo0Var, stbVar);
        e8aVar.j2 = new wn0(this, b);
        if (!z) {
            zg7.s1(this.a).O1().T();
        }
        t31.a(this.c, new nz(b));
    }

    public static void y0(e eVar, stb stbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (k1 != null) {
            return;
        }
        boolean z = stbVar instanceof w73;
        e ov0Var = z ? new ov0(eVar) : eVar;
        ao0 ao0Var = new ao0(eVar.getParentActivity(), new xo0(ov0Var, j, prepaidGiveaway), new e8a(ov0Var, j), ov0Var.getResourceProvider(), z);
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
        e8a e8aVar = this.i1;
        HashSet hashSet = e8aVar.V1;
        int size = hashSet.size();
        HashSet hashSet2 = e8aVar.W1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                ol.u1(e8aVar.b);
            }
            xn0Var.D(0);
            return;
        }
        byte b = e8aVar.i2;
        Context context = e8aVar.getContext();
        stb stbVar = e8aVar.H0;
        z7a z7aVar = new z7a(e8aVar, (byte) 0);
        z7a z7aVar2 = new z7a(e8aVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = pf6.M0(2131743476, "UnsavedChanges");
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = b != 1 ? b != 2 ? b != 3 ? "" : pf6.M0(2131753581, "BoostingApplyChangesCountries") : pf6.M0(2131753582, "BoostingApplyChangesChannels") : pf6.M0(2131753580, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(pf6.M0(2131754201, "ApplyTheme"), new ah0(z7aVar, (byte) 4));
        alertDialog$Builder.g(pf6.M0(2131751363, "Discard"), new ah0(z7aVar2, (byte) 5));
        alertDialog$Builder.o();
    }

    @Override // ky0
    public final boolean z() {
        return false;
    }
}
