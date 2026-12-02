// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class on0 extends yx0 {
    public static on0 k1;
    public final ln0 h1;
    public final p7a i1;
    public boolean j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on0(Activity activity, lo0 lo0Var, p7a p7aVar, atb atbVar, boolean z) {
        super(1, atbVar, (Context) activity, true);
        byte b = 1;
        this.i1 = p7aVar;
        byte b2 = 0;
        this.u0 = false;
        this.t0 = false;
        this.R0 = false;
        o0(0);
        G();
        gl.m3(this, yn2.h(etb.v0(etb.h5, this.H0)) > 0.699999988079071d);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
        ln0 ln0Var = new ln0(this, getContext(), p7aVar, atbVar, lo0Var);
        this.h1 = ln0Var;
        ln0Var.setOverScrollMode(2);
        ln0Var.setClipToPadding(false);
        ln0Var.setAdapter(new mn0(lo0Var, p7aVar));
        ln0Var.setPosition(0);
        this.N = ln0Var;
        lo0Var.k2 = new kn0(this, b2);
        lo0Var.i2 = new t07(this, p7aVar, (byte) 9);
        p7aVar.l2 = new nn0(this, lo0Var, atbVar);
        p7aVar.j2 = new kn0(this, b);
        if (!z) {
            fg7.s1(this.a).O1().T();
        }
        h31.a(this.c, new az(b));
    }

    public static void y0(e eVar, atb atbVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (k1 != null) {
            return;
        }
        boolean z = atbVar instanceof d73;
        e cv0Var = z ? new cv0(eVar) : eVar;
        on0 on0Var = new on0(eVar.getParentActivity(), new lo0(cv0Var, j, prepaidGiveaway), new p7a(cv0Var, j), cv0Var.getResourceProvider(), z);
        on0Var.show();
        k1 = on0Var;
    }

    @Override // yx0
    public final boolean A() {
        return false;
    }

    @Override // yx0
    public final void F() {
        super.F();
        k1 = null;
    }

    @Override // yx0
    public final void W(Configuration configuration) {
        this.i1.W(configuration);
        this.j1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // yx0, android.app.Dialog
    public final void onBackPressed() {
        ln0 ln0Var = this.h1;
        if (ln0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        p7a p7aVar = this.i1;
        HashSet hashSet = p7aVar.V1;
        int size = hashSet.size();
        HashSet hashSet2 = p7aVar.W1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                gl.u1(p7aVar.b);
            }
            ln0Var.E(0);
            return;
        }
        byte b = p7aVar.i2;
        Context context = p7aVar.getContext();
        atb atbVar = p7aVar.H0;
        k7a k7aVar = new k7a(p7aVar, (byte) 0);
        k7a k7aVar2 = new k7a(p7aVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        String M0 = ue6.M0(2131743477, "UnsavedChanges");
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = b != 1 ? b != 2 ? b != 3 ? "" : ue6.M0(2131753581, "BoostingApplyChangesCountries") : ue6.M0(2131753582, "BoostingApplyChangesChannels") : ue6.M0(2131753580, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(ue6.M0(2131754201, "ApplyTheme"), new ng0(k7aVar, (byte) 4));
        alertDialog$Builder.g(ue6.M0(2131751363, "Discard"), new ng0(k7aVar2, (byte) 5));
        alertDialog$Builder.o();
    }
}
