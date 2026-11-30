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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class PasskeysActivity extends org.telegram.ui.ActionBar.e {
    public hcc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void d0(int i, kqb kqbVar, Context context, boolean z) {
        nx0 h = ck9.h(1, kqbVar, context, false);
        LinearLayout j = ck9.j(context, 1);
        j.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(8.0f));
        h.O = j;
        m49 m49Var = new m49(context);
        m49Var.f(R.raw.passkey, gl.M(115.0f), gl.M(115.0f), null);
        m49Var.d();
        j.addView(m49Var, que.t(ep7.z1, ep7.z1, 17, 0, 0, 0, 9));
        int i2 = pqb.j5;
        TextView b = y2f.b(context, 18.0f, i2, true, kqbVar);
        ck9.q(b, 17, null, 2131747355);
        j.addView(b, que.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = y2f.b(context, 14.0f, i2, false, kqbVar);
        ck9.q(b2, 17, null, 2131747356);
        j.addView(b2, que.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        t74 t74Var = new t74(1, kqbVar, context);
        t74Var.a(R.drawable.msg2_permissions, sc6.M0(2131747362, null), sc6.M0(2131747363, null));
        j.addView(t74Var, que.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        t74 t74Var2 = new t74(1, kqbVar, context);
        t74Var2.a(R.drawable.menu_face, sc6.M0(2131747360, null), sc6.M0(2131747361, null));
        j.addView(t74Var2, que.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        t74 t74Var3 = new t74(1, kqbVar, context);
        t74Var3.a(R.drawable.menu_privacy, sc6.M0(2131747358, null), sc6.M0(2131747359, null));
        j.addView(t74Var3, que.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        d51 i3 = mqb.i(24, kqbVar, context, true);
        i3.i(sc6.M0(2131747357, null), false, true);
        i3.setOnClickListener(new hf((Object) i3, (Object) context, i, (Object) h, (byte) 5));
        if (z) {
            j.addView(i3, que.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.J();
        h.show();
    }

    public final void X(TL_account.Passkey passkey) {
        ccc cccVar;
        this.b.add(passkey);
        hcc hccVar = this.a;
        if (hccVar != null && (cccVar = hccVar.g3) != null) {
            cccVar.O(true);
        }
        w21 I = e31.b0(this).I(R.raw.passcode_lock_close, sc6.M0(2131747367, null), sc6.a0(null, null, 2131747368, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void Y() {
        d0(this.currentAccount, this.resourceProvider, getParentActivity(), this.b.size() + 1 <= getMessagesController().l4.F.f());
    }

    public final void Z(TL_account.Passkey passkey, String str) {
        if (str == null) {
            if (passkey != null) {
                ce7.s1(this.currentAccount).v4(0L, "SETUP_PASSKEY");
                X(passkey);
                return;
            }
            return;
        }
        if ("CANCELLED".equalsIgnoreCase(str)) {
            return;
        }
        if (!"EMPTY".equalsIgnoreCase(str)) {
            e31.b0(this).f0(str, true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = sc6.M0(2131747351, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131747352, null);
        b00.u(null, 2131747550, alertDialog$Builder, null);
    }

    public final /* synthetic */ void a0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.g3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new hc((byte) 0), new rn1(this, i, passkey, (byte) 2));
    }

    public final void b0(tac tacVar, View view) {
        if (tacVar.d == -1) {
            o18.a(getParentActivity(), this.currentAccount, new h18(this, (byte) 1));
        } else if (tacVar.H != null) {
            c0(view);
        }
    }

    public final void c0(View view) {
        ArrayList arrayList;
        boolean z = view instanceof ImageView;
        ViewParent viewParent = view;
        if (z) {
            viewParent = view.getParent();
        }
        j18 j18Var = (j18) viewParent;
        String str = j18Var.w;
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
        gv5 K = gv5.K(this, j18Var);
        K.b(R.drawable.msg_delete, sc6.M0(2131751555, null), new a56((Object) this, (Object) passkey, (Object) str, i2, (byte) 16), true);
        K.Z(this.a.Y0(j18Var, false));
        K.c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(sc6.M0(2131747370, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        hcc hccVar = new hcc(this, new h18(this, (byte) 0), new t08(this, (byte) 1), null);
        this.a = hccVar;
        hccVar.u1();
        this.a.setSectionsDrawBackground(true);
        hcc hccVar2 = this.a;
        hccVar2.g3.r = false;
        frameLayout.addView(hccVar2, que.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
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
