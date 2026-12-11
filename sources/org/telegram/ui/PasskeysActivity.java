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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class PasskeysActivity extends org.telegram.ui.ActionBar.e {
    public whc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void g0(int i, ewb ewbVar, Context context, boolean z) {
        vy0 h = gp9.h(1, ewbVar, context, false);
        LinearLayout j = gp9.j(context, 1);
        j.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(8.0f));
        h.N = j;
        ca9 ca9Var = new ca9(context);
        ca9Var.f(R.raw.passkey, am.M(115.0f), am.M(115.0f), null);
        ca9Var.d();
        j.addView(ca9Var, b1f.t(ru7.z1, ru7.z1, 17, 0, 0, 0, 9));
        int i2 = jwb.j5;
        TextView b = e9f.b(context, 18.0f, i2, true, ewbVar);
        gp9.q(b, 17, null, 2131747294);
        j.addView(b, b1f.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = e9f.b(context, 14.0f, i2, false, ewbVar);
        gp9.q(b2, 17, null, 2131747295);
        j.addView(b2, b1f.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        s94 s94Var = new s94(1, ewbVar, context);
        s94Var.a(R.drawable.msg2_permissions, jh6.M0(2131747301, null), jh6.M0(2131747302, null));
        j.addView(s94Var, b1f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        s94 s94Var2 = new s94(1, ewbVar, context);
        s94Var2.a(R.drawable.menu_face, jh6.M0(2131747299, null), jh6.M0(2131747300, null));
        j.addView(s94Var2, b1f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        s94 s94Var3 = new s94(1, ewbVar, context);
        s94Var3.a(R.drawable.menu_privacy, jh6.M0(2131747297, null), jh6.M0(2131747298, null));
        j.addView(s94Var3, b1f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        l61 i3 = gwb.i(24, ewbVar, context, true);
        i3.i(jh6.M0(2131747296, null), false, true);
        i3.setOnClickListener(new cg((Object) i3, (Object) context, i, (Object) h, (byte) 5));
        if (z) {
            j.addView(i3, b1f.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.F();
        h.show();
    }

    public final void a0(TL_account.Passkey passkey) {
        rhc rhcVar;
        this.b.add(passkey);
        whc whcVar = this.a;
        if (whcVar != null && (rhcVar = whcVar.h3) != null) {
            rhcVar.O(true);
        }
        e41 I = m41.b0(this).I(R.raw.passcode_lock_close, jh6.M0(2131747306, null), jh6.a0(null, null, 2131747307, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void b0() {
        g0(this.currentAccount, this.resourceProvider, getParentActivity(), this.b.size() + 1 <= getMessagesController().n4.H.f());
    }

    public final void c0(TL_account.Passkey passkey, String str) {
        if (str == null) {
            if (passkey != null) {
                li7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
                a0(passkey);
                return;
            }
            return;
        }
        if ("CANCELLED".equalsIgnoreCase(str)) {
            return;
        }
        if (!"EMPTY".equalsIgnoreCase(str)) {
            m41.b0(this).f0(str, true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(2131747290, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131747291, null);
        j10.u(null, 2131747489, alertDialog$Builder, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(jh6.M0(2131747309, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        whc whcVar = new whc(this, new t68(this, (byte) 0), new e68((Object) this, (byte) 1), null);
        this.a = whcVar;
        whcVar.y1();
        this.a.setSectionsDrawBackground(true);
        whc whcVar2 = this.a;
        whcVar2.h3.r = false;
        frameLayout.addView(whcVar2, b1f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final /* synthetic */ void d0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.h3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new sc((byte) 0), new ap1(this, i, passkey, (byte) 2));
    }

    public final void e0(ggc ggcVar, View view) {
        if (ggcVar.d == -1) {
            a78.a(getParentActivity(), this.currentAccount, new t68(this, (byte) 1));
        } else if (ggcVar.H != null) {
            f0(view);
        }
    }

    public final void f0(View view) {
        ArrayList arrayList;
        boolean z = view instanceof ImageView;
        ViewParent viewParent = view;
        if (z) {
            viewParent = view.getParent();
        }
        v68 v68Var = (v68) viewParent;
        String str = v68Var.w;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (str.equals(((TL_account.Passkey) arrayList.get(i)).id)) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i;
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        TL_account.Passkey passkey = (TL_account.Passkey) arrayList.get(i2);
        uz5 K = uz5.K(this, v68Var);
        K.b(R.drawable.msg_delete, jh6.M0(2131751557, null), new p96((Object) this, (Object) passkey, (Object) str, i2, (byte) 19), true);
        K.Z(this.a.a1(v68Var, false));
        K.c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
