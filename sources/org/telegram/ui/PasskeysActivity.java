package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class PasskeysActivity extends org.telegram.ui.ActionBar.e {
    public pgf a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void m0(int i, wue wueVar, Context context, boolean z) {
        sy0 g = dd8.g(1, wueVar, context, false);
        LinearLayout j = dd8.j(context, 1);
        j.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(8.0f));
        g.Q = j;
        d79 d79Var = new d79(context);
        d79Var.f(R.raw.passkey, pm.M(115.0f), pm.M(115.0f), null);
        d79Var.d();
        j.addView(d79Var, g2i.t(ws7.z1, ws7.z1, 17, 0, 0, 0, 9));
        int i2 = ave.d5;
        TextView b = nci.b(context, 18.0f, i2, true, wueVar);
        dd8.o(b, 17, null, 2131747168);
        j.addView(b, g2i.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = nci.b(context, 14.0f, i2, false, wueVar);
        dd8.o(b2, 17, null, 2131747169);
        j.addView(b2, g2i.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        x84 x84Var = new x84(1, wueVar, context);
        x84Var.a(R.drawable.msg2_permissions, rf6.M0(2131747175, null), rf6.M0(2131747176, null));
        j.addView(x84Var, g2i.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        x84 x84Var2 = new x84(1, wueVar, context);
        x84Var2.a(R.drawable.menu_face, rf6.M0(2131747173, null), rf6.M0(2131747174, null));
        j.addView(x84Var2, g2i.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        x84 x84Var3 = new x84(1, wueVar, context);
        x84Var3.a(R.drawable.menu_privacy, rf6.M0(2131747171, null), rf6.M0(2131747172, null));
        j.addView(x84Var3, g2i.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        k61 i3 = loa.i(24, wueVar, context, true);
        i3.i(rf6.M0(2131747170, null), false, true);
        i3.setOnClickListener(new ch((Object) i3, (Object) context, i, (Object) g, (byte) 5));
        if (z) {
            j.addView(i3, g2i.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        g.D();
        g.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(2131747183, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 19));
        FrameLayout frameLayout = new FrameLayout(context);
        pgf pgfVar = new pgf(this, new k58(this, (byte) 0), new kv7(this, (byte) 10), null);
        this.a = pgfVar;
        pgfVar.z1();
        this.a.setSectionsDrawBackground(true);
        pgf pgfVar2 = this.a;
        pgfVar2.j3.r = false;
        frameLayout.addView(pgfVar2, g2i.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void e0(tmc tmcVar) {
        kgf kgfVar;
        this.b.add(tmcVar);
        pgf pgfVar = this.a;
        if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
            kgfVar.O(true);
        }
        c41 I = j41.b0(this).I(R.raw.passcode_lock_close, rf6.M0(2131747180, null), rf6.a0(null, null, 2131747181, tmcVar.name));
        I.j = 5000;
        I.k(true);
    }

    public final void f0() {
        m0(this.currentAccount, this.resourceProvider, getParentActivity(), this.b.size() + 1 <= getMessagesController().r4.M.f());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(tmc tmcVar, String str) {
        if (str == null) {
            if (tmcVar != null) {
                gg7.w1(this.currentAccount).A4(0L, "SETUP_PASSKEY");
                e0(tmcVar);
                return;
            }
            return;
        }
        if ("CANCELLED".equalsIgnoreCase(str)) {
            return;
        }
        if (!"EMPTY".equalsIgnoreCase(str)) {
            j41.b0(this).g0(str, true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131747164, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131747165, null);
        c50.v(null, 2131747363, alertDialog$Builder, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(tmc tmcVar, String str, int i) {
        this.b.remove(tmcVar);
        this.a.j3.O(true);
        cwd cwdVar = new cwd();
        cwdVar.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(cwdVar, new mc((byte) 0), new jo1(this, i, tmcVar, (byte) 2));
    }

    public final void k0(aff affVar, View view) {
        if (affVar.d == -1) {
            up.c(getParentActivity(), this.currentAccount, new k58(this, (byte) 1));
        } else if (affVar.H != null) {
            l0(view);
        }
    }

    public final void l0(View view) {
        ArrayList arrayList;
        boolean z = view instanceof ImageView;
        ViewParent viewParent = view;
        if (z) {
            viewParent = view.getParent();
        }
        m58 m58Var = (m58) viewParent;
        String str = m58Var.w;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (str.equals(((tmc) arrayList.get(i)).id)) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i;
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        tmc tmcVar = (tmc) arrayList.get(i2);
        wx5 K = wx5.K(this, m58Var);
        K.b(R.drawable.msg_delete, rf6.M0(2131751521, null), new l76((Object) this, (Object) tmcVar, (Object) str, i2, (byte) 17), true);
        K.Z(this.a.c1(m58Var, false));
        K.c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
