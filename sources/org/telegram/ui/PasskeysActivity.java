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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class PasskeysActivity extends org.telegram.ui.ActionBar.e {
    public wjc a;
    public int addPasskeyRow;
    public final ArrayList b;

    public PasskeysActivity(ArrayList arrayList) {
        super(null);
        this.b = arrayList;
    }

    public static void g0(int i, yxb yxbVar, Context context, boolean z) {
        vy0 g = ps9.g(1, yxbVar, context, false);
        LinearLayout i2 = ps9.i(context, 1);
        i2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(8.0f));
        g.N = i2;
        gb9 gb9Var = new gb9(context);
        gb9Var.f(R.raw.passkey, bm.M(115.0f), bm.M(115.0f), null);
        gb9Var.d();
        i2.addView(gb9Var, h3f.t(rv7.z1, rv7.z1, 17, 0, 0, 0, 9));
        int i3 = cyb.d5;
        TextView b = kbf.b(context, 18.0f, i3, true, yxbVar);
        ps9.p(b, 17, null, 2131747278);
        i2.addView(b, h3f.k(32.0f, 0.0f, 32.0f, 6.0f, -1, -2));
        TextView b2 = kbf.b(context, 14.0f, i3, false, yxbVar);
        ps9.p(b2, 17, null, 2131747279);
        i2.addView(b2, h3f.k(32.0f, 0.0f, 32.0f, 24.0f, -1, -2));
        ia4 ia4Var = new ia4(1, yxbVar, context);
        ia4Var.a(R.drawable.msg2_permissions, hi6.M0(2131747285, null), hi6.M0(2131747286, null));
        i2.addView(ia4Var, h3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        ia4 ia4Var2 = new ia4(1, yxbVar, context);
        ia4Var2.a(R.drawable.menu_face, hi6.M0(2131747283, null), hi6.M0(2131747284, null));
        i2.addView(ia4Var2, h3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        ia4 ia4Var3 = new ia4(1, yxbVar, context);
        ia4Var3.a(R.drawable.menu_privacy, hi6.M0(2131747281, null), hi6.M0(2131747282, null));
        i2.addView(ia4Var3, h3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, -2));
        o61 i4 = j4c.i(24, yxbVar, context, true);
        i4.i(hi6.M0(2131747280, null), false, true);
        i4.setOnClickListener(new dg((Object) i4, (Object) context, i, (Object) g, (byte) 5));
        if (z) {
            i2.addView(i4, h3f.k(0.0f, 16.0f, 0.0f, 8.0f, -1, 48));
        }
        g.G();
        g.show();
    }

    public final void a0(TL_account.Passkey passkey) {
        rjc rjcVar;
        this.b.add(passkey);
        wjc wjcVar = this.a;
        if (wjcVar != null && (rjcVar = wjcVar.h3) != null) {
            rjcVar.O(true);
        }
        e41 I = m41.b0(this).I(R.raw.passcode_lock_close, hi6.M0(2131747290, null), hi6.a0(null, null, 2131747291, passkey.name));
        I.j = 5000;
        I.k(true);
    }

    public final void b0() {
        g0(this.currentAccount, this.resourceProvider, getParentActivity(), this.b.size() + 1 <= getMessagesController().n4.H.f());
    }

    public final void c0(TL_account.Passkey passkey, String str) {
        if (str == null) {
            if (passkey != null) {
                lj7.s1(this.currentAccount).w4(0L, "SETUP_PASSKEY");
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
        String M0 = hi6.M0(2131747274, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131747275, null);
        o40.v(null, 2131747473, alertDialog$Builder, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(hi6.M0(2131747293, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ny5(this, (byte) 17));
        FrameLayout frameLayout = new FrameLayout(context);
        byte b = 0;
        wjc wjcVar = new wjc(this, new w78(this, b), new x78(this, b), null);
        this.a = wjcVar;
        wjcVar.y1();
        this.a.setSectionsDrawBackground(true);
        wjc wjcVar2 = this.a;
        wjcVar2.h3.r = false;
        frameLayout.addView(wjcVar2, h3f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final /* synthetic */ void d0(TL_account.Passkey passkey, String str, int i) {
        this.b.remove(passkey);
        this.a.h3.O(true);
        TL_account.deletePasskey deletepasskey = new TL_account.deletePasskey();
        deletepasskey.id = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequestTyped(deletepasskey, new tc((byte) 0), new yo1(this, i, passkey, (byte) 2));
    }

    public final void e0(gic gicVar, View view) {
        if (gicVar.d == -1) {
            e88.a(getParentActivity(), this.currentAccount, new w78(this, (byte) 1));
        } else if (gicVar.H != null) {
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
        z78 z78Var = (z78) viewParent;
        String str = z78Var.w;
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
        s06 K = s06.K(this, z78Var);
        K.b(R.drawable.msg_delete, hi6.M0(2131751557, null), new na6((Object) this, (Object) passkey, (Object) str, i2, (byte) 19), true);
        K.Z(this.a.b1(z78Var, false));
        K.c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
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
