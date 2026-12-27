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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class PasskeysActivity extends org.telegram.ui.ActionBar.e {
    public qce a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void n0(int i, bqd bqdVar, Context context, boolean z) {
        d01 h = dd9.h(1, bqdVar, context, false);
        LinearLayout j = dd9.j(context, 1);
        j.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(8.0f));
        h.Q = j;
        ti9 ti9Var = new ti9(context);
        ti9Var.f(R.raw.passkey, an.M(115.0f), an.M(115.0f), null);
        ti9Var.d();
        j.addView(ti9Var, hyg.t(q28.z1, q28.z1, 17, 0, 0, 0, 9));
        int i2 = fqd.d5;
        TextView b = q7h.b(context, 18.0f, i2, true, bqdVar);
        dd9.p(b, 17, null, 2131747201);
        j.addView(b, hyg.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = q7h.b(context, 14.0f, i2, false, bqdVar);
        dd9.p(b2, 17, null, 2131747202);
        j.addView(b2, hyg.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        le4 le4Var = new le4(1, bqdVar, context);
        le4Var.a(R.drawable.msg2_permissions, oo6.M0(2131747208, null), oo6.M0(2131747209, null));
        j.addView(le4Var, hyg.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        le4 le4Var2 = new le4(1, bqdVar, context);
        le4Var2.a(R.drawable.menu_face, oo6.M0(2131747206, null), oo6.M0(2131747207, null));
        j.addView(le4Var2, hyg.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        le4 le4Var3 = new le4(1, bqdVar, context);
        le4Var3.a(R.drawable.menu_privacy, oo6.M0(2131747204, null), oo6.M0(2131747205, null));
        j.addView(le4Var3, hyg.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        y71 g = uwb.g(24, bqdVar, context, true);
        g.i(oo6.M0(2131747203, null), false, true);
        g.setOnClickListener(new dh((Object) g, (Object) context, i, (Object) h, (byte) 5));
        if (z) {
            j.addView(g, hyg.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        h.D();
        h.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131747216, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r46(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        qce qceVar = new qce(this, new ye8(this, (byte) 0), new yb8(this, (byte) 4), null);
        this.a = qceVar;
        qceVar.z1();
        this.a.setSectionsDrawBackground(true);
        qce qceVar2 = this.a;
        qceVar2.j3.r = false;
        frameLayout.addView(qceVar2, hyg.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(e5c e5cVar) {
        kce kceVar;
        this.b.add(e5cVar);
        qce qceVar = this.a;
        if (qceVar != null && (kceVar = qceVar.j3) != null) {
            kceVar.O(true);
        }
        p51 I = w51.b0(this).I(R.raw.passcode_lock_close, oo6.M0(2131747213, null), oo6.a0(null, null, 2131747214, e5cVar.name));
        I.j = 5000;
        I.k(true);
    }

    public final void i0() {
        n0(this.currentAccount, this.resourceProvider, getParentActivity(), this.b.size() + 1 <= getMessagesController().r4.L.f());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(e5c e5cVar, String str) {
        if (str == null) {
            if (e5cVar != null) {
                wp7.w1(this.currentAccount).C4(0L, "SETUP_PASSKEY");
                h0(e5cVar);
                return;
            }
            return;
        }
        if ("CANCELLED".equalsIgnoreCase(str)) {
            return;
        }
        if (!"EMPTY".equalsIgnoreCase(str)) {
            w51.b0(this).f0(str, true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = oo6.M0(2131747197, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131747198, null);
        w50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final void k0(e5c e5cVar, String str, int i) {
        this.b.remove(e5cVar);
        this.a.j3.O(true);
        nqc nqcVar = new nqc();
        nqcVar.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(nqcVar, new oc((byte) 0), new gq1(this, i, e5cVar, (byte) 2));
    }

    public final void l0(zae zaeVar, View view) {
        if (zaeVar.d == -1) {
            ff8.a(getParentActivity(), this.currentAccount, new ye8(this, (byte) 1));
        } else if (zaeVar.H != null) {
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
        af8 af8Var = (af8) viewParent;
        String str = af8Var.w;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (str.equals(((e5c) arrayList.get(i)).id)) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i;
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        e5c e5cVar = (e5c) arrayList.get(i2);
        w66 K = w66.K(this, af8Var);
        K.b(R.drawable.msg_delete, oo6.M0(2131751521, null), new ug6((Object) this, (Object) e5cVar, (Object) str, i2, (byte) 17), true);
        K.Z(this.a.c1(af8Var, false));
        K.c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
