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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class PasskeysActivity extends org.telegram.ui.ActionBar.e {
    public ogf a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void l0(int i, ave aveVar, Context context, boolean z) {
        ny0 g = s98.g(1, aveVar, context, false);
        LinearLayout j = s98.j(context, 1);
        j.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(8.0f));
        g.Q = j;
        p39 p39Var = new p39(context);
        p39Var.f(R.raw.passkey, pm.M(115.0f), pm.M(115.0f), null);
        p39Var.d();
        j.addView(p39Var, f2i.t(jq7.z1, jq7.z1, 17, 0, 0, 0, 9));
        int i2 = eve.d5;
        TextView b = wdi.b(context, 18.0f, i2, true, aveVar);
        s98.o(b, 17, null, 2131747168);
        j.addView(b, f2i.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = wdi.b(context, 14.0f, i2, false, aveVar);
        s98.o(b2, 17, null, 2131747169);
        j.addView(b2, f2i.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        f74 f74Var = new f74(1, aveVar, context);
        f74Var.a(R.drawable.msg2_permissions, md6.M0(2131747175, null), md6.M0(2131747176, null));
        j.addView(f74Var, f2i.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        f74 f74Var2 = new f74(1, aveVar, context);
        f74Var2.a(R.drawable.menu_face, md6.M0(2131747173, null), md6.M0(2131747174, null));
        j.addView(f74Var2, f2i.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        f74 f74Var3 = new f74(1, aveVar, context);
        f74Var3.a(R.drawable.menu_privacy, md6.M0(2131747171, null), md6.M0(2131747172, null));
        j.addView(f74Var3, f2i.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        e61 g2 = dja.g(24, aveVar, context, true);
        g2.i(md6.M0(2131747170, null), false, true);
        g2.setOnClickListener(new eh((Object) g2, (Object) context, i, (Object) g, (byte) 5));
        if (z) {
            j.addView(g2, f2i.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        g.D();
        g.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(2131747183, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 20));
        FrameLayout frameLayout = new FrameLayout(context);
        ogf ogfVar = new ogf(this, new u28(this, (byte) 0), new ws7(this, (byte) 10), null);
        this.a = ogfVar;
        ogfVar.z1();
        this.a.setSectionsDrawBackground(true);
        ogf ogfVar2 = this.a;
        ogfVar2.j3.r = false;
        frameLayout.addView(ogfVar2, f2i.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void e0(qlc qlcVar) {
        jgf jgfVar;
        this.b.add(qlcVar);
        ogf ogfVar = this.a;
        if (ogfVar != null && (jgfVar = ogfVar.j3) != null) {
            jgfVar.O(true);
        }
        w31 I = d41.b0(this).I(R.raw.passcode_lock_close, md6.M0(2131747180, null), md6.a0(null, null, 2131747181, qlcVar.name));
        I.j = 5000;
        I.k(true);
    }

    public final void g0() {
        l0(this.currentAccount, this.resourceProvider, getParentActivity(), this.b.size() + 1 <= getMessagesController().r4.M.f());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(qlc qlcVar, String str) {
        if (str == null) {
            if (qlcVar != null) {
                rd7.w1(this.currentAccount).A4(0L, "SETUP_PASSKEY");
                e0(qlcVar);
                return;
            }
            return;
        }
        if ("CANCELLED".equalsIgnoreCase(str)) {
            return;
        }
        if (!"EMPTY".equalsIgnoreCase(str)) {
            d41.b0(this).g0(str, true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(2131747164, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131747165, null);
        b50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public final void i0(qlc qlcVar, String str, int i) {
        this.b.remove(qlcVar);
        this.a.j3.O(true);
        hwd hwdVar = new hwd();
        hwdVar.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(hwdVar, new mc((byte) 0), new co1(this, i, qlcVar, (byte) 2));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(zef zefVar, View view) {
        if (zefVar.d == -1) {
            up.c(getParentActivity(), this.currentAccount, new u28(this, (byte) 1));
        } else if (zefVar.H != null) {
            k0(view);
        }
    }

    public final void k0(View view) {
        ArrayList arrayList;
        boolean z = view instanceof ImageView;
        ViewParent viewParent = view;
        if (z) {
            viewParent = view.getParent();
        }
        w28 w28Var = (w28) viewParent;
        String str = w28Var.w;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (str.equals(((qlc) arrayList.get(i)).id)) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i;
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        qlc qlcVar = (qlc) arrayList.get(i2);
        uv5 K = uv5.K(this, w28Var);
        K.b(R.drawable.msg_delete, md6.M0(2131751521, null), new g56((Object) this, (Object) qlcVar, (Object) str, i2, (byte) 17), true);
        K.Z(this.a.c1(w28Var, false));
        K.c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
