// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cq0 extends i01 {
    public static cq0 n1;
    public final zp0 k1;
    public final gla l1;
    public boolean m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq0(Activity activity, zq0 zq0Var, gla glaVar, h8c h8cVar, boolean z) {
        super(1, h8cVar, (Context) activity, true);
        byte b = 1;
        this.l1 = glaVar;
        byte b2 = 0;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        o0(0);
        E();
        cn.p3(this, or2.h(l8c.u0(l8c.b5, this.K0)) > 0.699999988079071d);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
        zp0 zp0Var = new zp0(this, getContext(), glaVar, h8cVar, zq0Var);
        this.k1 = zp0Var;
        zp0Var.setOverScrollMode(2);
        zp0Var.setClipToPadding(false);
        zp0Var.setAdapter(new aq0(zq0Var, glaVar));
        zp0Var.setPosition(0);
        this.Q = zp0Var;
        zq0Var.n2 = new yp0(this, b2);
        zq0Var.l2 = new bm2(this, glaVar, (byte) 9);
        glaVar.o2 = new bq0(this, zq0Var, h8cVar);
        glaVar.m2 = new yp0(this, b);
        if (!z) {
            pq7.v1(this.a).R1().T();
        }
        w51.a(this.c, new f10(b));
    }

    public static void z0(e eVar, h8c h8cVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        if (n1 != null) {
            return;
        }
        boolean z = h8cVar instanceof cb3;
        e mx0Var = z ? new mx0(eVar) : eVar;
        cq0 cq0Var = new cq0(eVar.getParentActivity(), new zq0(mx0Var, j, prepaidGiveaway), new gla(mx0Var, j), mx0Var.getResourceProvider(), z);
        cq0Var.show();
        n1 = cq0Var;
    }

    @Override // i01
    public final boolean A() {
        return false;
    }

    @Override // i01
    public final void D() {
        super.D();
        n1 = null;
    }

    @Override // i01
    public final void W(Configuration configuration) {
        this.l1.W(configuration);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // i01, android.app.Dialog
    public final void onBackPressed() {
        zp0 zp0Var = this.k1;
        if (zp0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        gla glaVar = this.l1;
        HashSet hashSet = glaVar.Y1;
        int size = hashSet.size();
        HashSet hashSet2 = glaVar.Z1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                cn.x1(glaVar.b);
            }
            zp0Var.E(0);
            return;
        }
        byte b = glaVar.l2;
        Context context = glaVar.getContext();
        h8c h8cVar = glaVar.K0;
        bla blaVar = new bla(glaVar, (byte) 0);
        byte b2 = 6;
        bla blaVar2 = new bla(glaVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        String M0 = xo6.M0(2131743281, "UnsavedChanges");
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = b != 1 ? b != 2 ? b != 3 ? "" : xo6.M0(2131753551, "BoostingApplyChangesCountries") : xo6.M0(2131753552, "BoostingApplyChangesChannels") : xo6.M0(2131753550, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(xo6.M0(2131754169, "ApplyTheme"), new wg0(blaVar, b2));
        alertDialog$Builder.g(xo6.M0(2131751329, "Discard"), new wg0(blaVar2, (byte) 7));
        alertDialog$Builder.o();
    }
}
