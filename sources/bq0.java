// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bq0 extends h01 {
    public static bq0 n1;
    public final yp0 k1;
    public final fka l1;
    public boolean m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq0(Activity activity, yq0 yq0Var, fka fkaVar, z6c z6cVar, boolean z) {
        super(1, z6cVar, (Context) activity, true);
        byte b = 1;
        this.l1 = fkaVar;
        byte b2 = 0;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        o0(0);
        E();
        cn.p3(this, mr2.h(d7c.u0(d7c.b5, this.K0)) > 0.699999988079071d);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
        yp0 yp0Var = new yp0(this, getContext(), fkaVar, z6cVar, yq0Var);
        this.k1 = yp0Var;
        yp0Var.setOverScrollMode(2);
        yp0Var.setClipToPadding(false);
        yp0Var.setAdapter(new zp0(yq0Var, fkaVar));
        yp0Var.setPosition(0);
        this.Q = yp0Var;
        yq0Var.n2 = new xp0(this, b2);
        yq0Var.l2 = new zl2(this, fkaVar, (byte) 9);
        fkaVar.o2 = new aq0(this, yq0Var, z6cVar);
        fkaVar.m2 = new xp0(this, b);
        if (!z) {
            cq7.w1(this.a).S1().T();
        }
        u51.a(this.c, new f10(b));
    }

    public static void z0(e eVar, z6c z6cVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (n1 != null) {
            return;
        }
        boolean z = z6cVar instanceof ab3;
        e lx0Var = z ? new lx0(eVar) : eVar;
        bq0 bq0Var = new bq0(eVar.getParentActivity(), new yq0(lx0Var, j, prepaidGiveaway), new fka(lx0Var, j), lx0Var.getResourceProvider(), z);
        bq0Var.show();
        n1 = bq0Var;
    }

    @Override // h01
    public final boolean A() {
        return false;
    }

    @Override // h01
    public final void D() {
        super.D();
        n1 = null;
    }

    @Override // h01
    public final void W(Configuration configuration) {
        this.l1.W(configuration);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // h01, android.app.Dialog
    public final void onBackPressed() {
        yp0 yp0Var = this.k1;
        if (yp0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        fka fkaVar = this.l1;
        HashSet hashSet = fkaVar.Y1;
        int size = hashSet.size();
        HashSet hashSet2 = fkaVar.Z1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                cn.x1(fkaVar.b);
            }
            yp0Var.E(0);
            return;
        }
        byte b = fkaVar.l2;
        Context context = fkaVar.getContext();
        z6c z6cVar = fkaVar.K0;
        zja zjaVar = new zja(fkaVar, (byte) 0);
        byte b2 = 6;
        zja zjaVar2 = new zja(fkaVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        String M0 = uo6.M0(2131743284, "UnsavedChanges");
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = b != 1 ? b != 2 ? b != 3 ? "" : uo6.M0(2131753551, "BoostingApplyChangesCountries") : uo6.M0(2131753552, "BoostingApplyChangesChannels") : uo6.M0(2131753550, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(uo6.M0(2131754169, "ApplyTheme"), new wg0(zjaVar, b2));
        alertDialog$Builder.g(uo6.M0(2131751329, "Discard"), new wg0(zjaVar2, (byte) 7));
        alertDialog$Builder.o();
    }
}
