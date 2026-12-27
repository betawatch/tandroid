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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class PasskeysActivity extends org.telegram.ui.ActionBar.e {
    public cee a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void n0(int i, krd krdVar, Context context, boolean z) {
        d01 h = de9.h(1, krdVar, context, false);
        LinearLayout j = de9.j(context, 1);
        j.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(8.0f));
        h.Q = j;
        tj9 tj9Var = new tj9(context);
        tj9Var.f(R.raw.passkey, an.M(115.0f), an.M(115.0f), null);
        tj9Var.d();
        j.addView(tj9Var, tzg.t(e38.z1, e38.z1, 17, 0, 0, 0, 9));
        int i2 = ord.d5;
        TextView b = c9h.b(context, 18.0f, i2, true, krdVar);
        de9.p(b, 17, null, 2131747201);
        j.addView(b, tzg.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = c9h.b(context, 14.0f, i2, false, krdVar);
        de9.p(b2, 17, null, 2131747202);
        j.addView(b2, tzg.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        me4 me4Var = new me4(1, krdVar, context);
        me4Var.a(R.drawable.msg2_permissions, qo6.M0(2131747208, null), qo6.M0(2131747209, null));
        j.addView(me4Var, tzg.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        me4 me4Var2 = new me4(1, krdVar, context);
        me4Var2.a(R.drawable.menu_face, qo6.M0(2131747206, null), qo6.M0(2131747207, null));
        j.addView(me4Var2, tzg.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        me4 me4Var3 = new me4(1, krdVar, context);
        me4Var3.a(R.drawable.menu_privacy, qo6.M0(2131747204, null), qo6.M0(2131747205, null));
        j.addView(me4Var3, tzg.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        z71 g = ayb.g(24, krdVar, context, true);
        g.i(qo6.M0(2131747203, null), false, true);
        g.setOnClickListener(new dh((Object) g, (Object) context, i, (Object) h, (byte) 5));
        if (z) {
            j.addView(g, tzg.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.D();
        h.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qo6.M0(2131747216, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 18));
        FrameLayout frameLayout = new FrameLayout(context);
        cee ceeVar = new cee(this, new yf8(this, (byte) 0), new ha8(this, (byte) 6), null);
        this.a = ceeVar;
        ceeVar.z1();
        this.a.setSectionsDrawBackground(true);
        cee ceeVar2 = this.a;
        ceeVar2.j3.r = false;
        frameLayout.addView(ceeVar2, tzg.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(m6c m6cVar) {
        wde wdeVar;
        this.b.add(m6cVar);
        cee ceeVar = this.a;
        if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
            wdeVar.O(true);
        }
        q51 I = x51.b0(this).I(R.raw.passcode_lock_close, qo6.M0(2131747213, null), qo6.a0(null, null, 2131747214, m6cVar.name));
        I.j = 5000;
        I.k(true);
    }

    public final void i0() {
        n0(this.currentAccount, this.resourceProvider, getParentActivity(), this.b.size() + 1 <= getMessagesController().r4.M.f());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(m6c m6cVar, String str) {
        if (str == null) {
            if (m6cVar != null) {
                kq7.w1(this.currentAccount).C4(0L, "SETUP_PASSKEY");
                h0(m6cVar);
                return;
            }
            return;
        }
        if ("CANCELLED".equalsIgnoreCase(str)) {
            return;
        }
        if (!"EMPTY".equalsIgnoreCase(str)) {
            x51.b0(this).f0(str, true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131747197, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131747198, null);
        w50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final void k0(m6c m6cVar, String str, int i) {
        this.b.remove(m6cVar);
        this.a.j3.O(true);
        vrc vrcVar = new vrc();
        vrcVar.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(vrcVar, new oc((byte) 0), new hq1(this, i, m6cVar, (byte) 2));
    }

    public final void l0(lce lceVar, View view) {
        if (lceVar.d == -1) {
            fg8.a(getParentActivity(), this.currentAccount, new yf8(this, (byte) 1));
        } else if (lceVar.H != null) {
            m0(view);
        }
    }

    public final void m0(View view) {
        ArrayList arrayList;
        boolean z = view instanceof ImageView;
        ViewParent viewParent = view;
        if (z) {
            viewParent = view.getParent();
        }
        ag8 ag8Var = (ag8) viewParent;
        String str = ag8Var.w;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (str.equals(((m6c) arrayList.get(i)).id)) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i;
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        m6c m6cVar = (m6c) arrayList.get(i2);
        y66 K = y66.K(this, ag8Var);
        K.b(R.drawable.msg_delete, qo6.M0(2131751521, null), new wg6((Object) this, (Object) m6cVar, (Object) str, i2, (byte) 17), true);
        K.Z(this.a.c1(ag8Var, false));
        K.c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
