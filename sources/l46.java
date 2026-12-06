// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class l46 implements rl3, td {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ l46(s52 s52Var, ov0 ov0Var, int i, c89 c89Var, TextView textView, mkc mkcVar) {
        this.b = s52Var;
        this.c = ov0Var;
        this.a = i;
        this.d = c89Var;
        this.e = textView;
        this.f = mkcVar;
    }

    @Override // rl3
    public final boolean F() {
        return false;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        s52 s52Var = (s52) this.b;
        ov0 ov0Var = (ov0) this.c;
        c89 c89Var = (c89) this.d;
        TextView textView = (TextView) this.e;
        mkc mkcVar = (mkc) this.f;
        String obj = s52Var.getText().toString();
        if (obj.length() <= 0 || obj.length() > 32) {
            ul.B3(s52Var);
            ov0Var.a(Boolean.FALSE);
            return;
        }
        d89 f = d89.f(this.a);
        int i2 = c89Var == null ? -1 : c89Var.a;
        c89 d = f.d(obj);
        if (d == null || d.a == i2) {
            mkcVar.a(obj);
            wdVar.dismiss();
        } else {
            ul.B3(s52Var);
            textView.setText(fg6.M0(2131752636, null));
            ov0Var.a(Boolean.TRUE);
        }
    }

    @Override // rl3
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        final LaunchActivity launchActivity = (LaunchActivity) this.b;
        final TLRPC.User user = (TLRPC.User) this.c;
        final String str = (String) this.d;
        final String str2 = (String) this.e;
        final xl3 xl3Var2 = (xl3) this.f;
        String str3 = LaunchActivity.C1;
        final long j = ((fk7) arrayList.get(0)).a;
        final TLRPC.Chat M0 = qh7.s1(launchActivity.P).M0(Long.valueOf(-j));
        final int i3 = this.a;
        if (M0 == null || (!M0.creator && ((tL_chatAdminRights = M0.admin_rights) == null || !tL_chatAdminRights.add_admins))) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M02 = fg6.M0(2131754456, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M02;
            wdVar.U = ul.U2(fg6.a0("AddMembersAlertNamesText", null, 2131754392, ijc.r(user), M0 == null ? "" : M0.title));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            alertDialog$Builder.j(fg6.M0(2131754456, null), new td() { // from class: s46
                @Override // td
                public final void r(wd wdVar2, int i4) {
                    String str4 = LaunchActivity.C1;
                    Bundle k = gu2.k("scrollToTopOnResume", true);
                    long j2 = -j;
                    k.putLong("chat_id", j2);
                    gw1 gw1Var = new gw1(k);
                    int i5 = i3;
                    yt7.f(i5).k(yt7.s, new Object[0]);
                    qh7.s1(i5).k(j2, user, str2, gw1Var, false, null, null);
                    ((ActionBarLayout) LaunchActivity.this.N()).U(gw1Var, true, false);
                }
            });
            alertDialog$Builder.o();
        } else {
            qh7.s1(i3).I(M0, user, new eh7() { // from class: r46
                @Override // eh7
                public final void a(boolean z3, TLRPC.TL_chatAdminRights tL_chatAdminRights2, String str4) {
                    String str5 = LaunchActivity.C1;
                    ul.e3(new h56(LaunchActivity.this, str, tL_chatAdminRights2, z3, str2, i3, M0, xl3Var2, user, j, str4));
                }
            });
        }
        return true;
    }

    @Override // rl3
    public final boolean u(xl3 xl3Var) {
        return false;
    }

    public /* synthetic */ l46(LaunchActivity launchActivity, int i, TLRPC.User user, String str, String str2, xl3 xl3Var) {
        this.b = launchActivity;
        this.a = i;
        this.c = user;
        this.d = str;
        this.e = str2;
        this.f = xl3Var;
    }
}
