// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uo0 extends sy0 {
    public static uo0 n1;
    public final so0 k1;
    public final q6a l1;
    public boolean m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo0(Activity activity, rp0 rp0Var, q6a q6aVar, wue wueVar, boolean z) {
        super(1, wueVar, (Context) activity, true);
        byte b = 1;
        this.l1 = q6aVar;
        byte b2 = 0;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        o0(0);
        D();
        pm.q3(this, en2.h(ave.u0(ave.b5, this.K0)) > 0.699999988079071d);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
        so0 so0Var = new so0(this, getContext(), q6aVar, wueVar, rp0Var);
        this.k1 = so0Var;
        so0Var.setOverScrollMode(2);
        so0Var.setClipToPadding(false);
        so0Var.setAdapter(new to0(rp0Var, q6aVar));
        so0Var.setPosition(0);
        this.Q = so0Var;
        rp0Var.n2 = new ro0(this, b2);
        rp0Var.l2 = new uh2(this, q6aVar, (byte) 9);
        q6aVar.o2 = new f17((Object) this, (Object) rp0Var, (Object) wueVar, (byte) 11);
        q6aVar.m2 = new ro0(this, b);
        if (!z) {
            gg7.w1(this.a).S1().T();
        }
        c41.a(this.c, new k00(b));
    }

    public static void y0(e eVar, wue wueVar, long j, upc upcVar) {
        if (n1 != null) {
            return;
        }
        boolean z = wueVar instanceof j63;
        e wv0Var = z ? new wv0(eVar) : eVar;
        uo0 uo0Var = new uo0(eVar.getParentActivity(), new rp0(wv0Var, j, upcVar), new q6a(wv0Var, j), wv0Var.getResourceProvider(), z);
        uo0Var.show();
        n1 = uo0Var;
    }

    @Override // sy0
    public final void C() {
        super.C();
        n1 = null;
    }

    @Override // sy0
    public final void W(Configuration configuration) {
        this.l1.W(configuration);
        this.m1 = getContext().getResources().getConfiguration().orientation == 2;
    }

    @Override // sy0, android.app.Dialog
    public final void onBackPressed() {
        so0 so0Var = this.k1;
        if (so0Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        q6a q6aVar = this.l1;
        HashSet hashSet = q6aVar.Y1;
        int size = hashSet.size();
        HashSet hashSet2 = q6aVar.Z1;
        if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
            if (this.d) {
                pm.x1(q6aVar.b);
            }
            so0Var.C(0);
            return;
        }
        byte b = q6aVar.l2;
        Context context = q6aVar.getContext();
        wue wueVar = q6aVar.K0;
        k6a k6aVar = new k6a(q6aVar, (byte) 0);
        byte b2 = 6;
        k6a k6aVar2 = new k6a(q6aVar, (byte) 6);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
        String M0 = rf6.M0(2131743248, "UnsavedChanges");
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = b != 1 ? b != 2 ? b != 3 ? "" : rf6.M0(2131753551, "BoostingApplyChangesCountries") : rf6.M0(2131753552, "BoostingApplyChangesChannels") : rf6.M0(2131753550, "BoostingApplyChangesUsers");
        alertDialog$Builder.j(rf6.M0(2131754169, "ApplyTheme"), new uf0(k6aVar, b2));
        alertDialog$Builder.g(rf6.M0(2131751329, "Discard"), new uf0(k6aVar2, (byte) 7));
        alertDialog$Builder.o();
    }

    @Override // sy0
    public final boolean z() {
        return false;
    }
}
