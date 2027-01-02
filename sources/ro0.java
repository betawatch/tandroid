// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ro0 extends ny0 {
    public static ro0 n1;
    public final po0 k1;
    public final e2a l1;
    public boolean m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro0(Activity activity, op0 op0Var, e2a e2aVar, ave aveVar, boolean z) {
        super(1, aveVar, (Context) activity, true);
        byte b = 1;
        this.l1 = e2aVar;
        byte b2 = 0;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        p0(0);
        D();
        pm.q3(this, im2.h(eve.u0(eve.b5, this.K0)) > 0.699999988079071d);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
        po0 po0Var = new po0(this, getContext(), e2aVar, aveVar, op0Var);
        this.k1 = po0Var;
        po0Var.setOverScrollMode(2);
        po0Var.setClipToPadding(false);
        po0Var.setAdapter(new qo0(op0Var, e2aVar));
        po0Var.setPosition(0);
        this.Q = po0Var;
        op0Var.n2 = new oo0(this, b2);
        op0Var.l2 = new yg2(this, e2aVar, (byte) 9);
        e2aVar.o2 = new yy6((Object) this, (Object) op0Var, (Object) aveVar, (byte) 11);
        e2aVar.m2 = new oo0(this, b);
        if (!z) {
            rd7.w1(this.a).S1().T();
        }
        w31.a(this.c, new j00(b));
    }

    public static void z0(e eVar, ave aveVar, long j, dpc dpcVar) {
        if (n1 != null) {
            return;
        }
        boolean z = aveVar instanceof e53;
        e sv0Var = z ? new sv0(eVar) : eVar;
        ro0 ro0Var = new ro0(eVar.getParentActivity(), new op0(sv0Var, j, dpcVar), new e2a(sv0Var, j), sv0Var.getResourceProvider(), z);
        ro0Var.show();
        n1 = ro0Var;
    }

    @Override // ny0
    public final void C() {
        super.C();
        n1 = null;
    }

    @Override // ny0
    public final void W(Configuration configuration) {
        this.l1.W(configuration);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        po0 po0Var = this.k1;
        if (po0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        e2a e2aVar = this.l1;
        HashSet hashSet = e2aVar.Y1;
        int size = hashSet.size();
        HashSet hashSet2 = e2aVar.Z1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                pm.x1(e2aVar.b);
            }
            po0Var.E(0);
            return;
        }
        byte b = e2aVar.l2;
        Context context = e2aVar.getContext();
        ave aveVar = e2aVar.K0;
        z1a z1aVar = new z1a(e2aVar, (byte) 0);
        byte b2 = 6;
        z1a z1aVar2 = new z1a(e2aVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
        String M0 = md6.M0(2131743186, "UnsavedChanges");
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = b != 1 ? b != 2 ? b != 3 ? "" : md6.M0(2131753551, "BoostingApplyChangesCountries") : md6.M0(2131753552, "BoostingApplyChangesChannels") : md6.M0(2131753550, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(md6.M0(2131754169, "ApplyTheme"), new tf0(z1aVar, b2));
        alertDialog$Builder.g(md6.M0(2131751329, "Discard"), new tf0(z1aVar2, (byte) 7));
        alertDialog$Builder.o();
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }
}
