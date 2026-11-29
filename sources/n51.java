// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n51 extends pcc implements kp7 {
    public static ie e;

    public static int d0(ArrayList arrayList) {
        char c = 65535;
        boolean z = false;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.PrivacyRule privacyRule = (TLRPC.PrivacyRule) arrayList.get(i);
            if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowChatParticipants)) {
                if (!(privacyRule instanceof TLRPC.TL_privacyValueDisallowChatParticipants)) {
                    if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowUsers)) {
                        if (!(privacyRule instanceof TLRPC.TL_privacyValueDisallowUsers)) {
                            if (!(privacyRule instanceof TLRPC.TL_privacyValueAllowPremium) && c == 65535) {
                                c = privacyRule instanceof TLRPC.TL_privacyValueAllowAll ? (char) 0 : privacyRule instanceof TLRPC.TL_privacyValueDisallowAll ? (char) 1 : (char) 2;
                            }
                        }
                    }
                }
                z = true;
            }
        }
        if (c == 0 || (c == 65535 && z)) {
            return 0;
        }
        return c == 2 ? 2 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    public static void g0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, wqb wqbVar) {
        e Q = LaunchActivity.Q();
        Activity W = hm.W(activity);
        View currentFocus = W != null ? W.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof rpa) && ((rpa) Q.getFragmentView()).Q() > hm.L(20.0f);
        ie[] ieVarArr = new ie[1];
        ?? neVar = z ? new ne(0, wqbVar, activity) : new AlertDialog$Builder(0, wqbVar, activity);
        String M0 = nd6.M0(2131752648, null);
        ie ieVar = neVar.a;
        ieVar.S = M0;
        k51 k51Var = new k51(activity, wqbVar);
        iu6.d0(i).O(hm.F0(), true);
        k51Var.setInputType(49153);
        k51Var.setTextSize(1, 18.0f);
        k51Var.setText(tL_businessChatLink.title);
        int i2 = brb.j5;
        asb.X(k51Var, i2, wqbVar);
        asb.l(k51Var, 34, brb.Oi, wqbVar);
        asb.l(k51Var, 30, brb.Ne, null);
        k51Var.setHintText(nd6.M0(2131752650, null));
        k51Var.setSingleLine(true);
        k51Var.setFocusable(true);
        asb.F(k51Var, brb.k6, brb.l6, brb.p7, wqbVar);
        k51Var.setImeOptions(6);
        k51Var.setBackgroundDrawable(null);
        k51Var.setPadding(0, 0, hm.L(42.0f), 0);
        LinearLayout m = ht2.m(activity, 1);
        TextView textView = new TextView(activity);
        asb.X(textView, i2, wqbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(nd6.M0(2131752649, null));
        m.addView(textView, dve.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(k51Var, dve.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        neVar.n(m);
        ieVar.a = hm.L(292.0f);
        k51Var.setOnEditorActionListener(new bg(k51Var, i, tL_businessChatLink, ieVarArr, currentFocus, (byte) 1));
        neVar.j(nd6.M0(2131751287, null), new cg(k51Var, i, tL_businessChatLink, b));
        neVar.g(nd6.M0(2131752538, null), new rn0((byte) 14));
        if (z) {
            e = ieVar;
            ieVarArr[0] = ieVar;
            ieVar.setOnDismissListener(new i51(currentFocus, (byte) 0));
            e.setOnShowListener(new ih(k51Var, (byte) 2));
            e.q(250L);
        } else {
            ieVar.P = new y0(currentFocus, k51Var, (byte) 12);
            ieVarArr[0] = ieVar;
            ieVar.setOnDismissListener(new o1(k51Var, (byte) 9));
            ieVarArr[0].setOnShowListener(new j51(b2, currentFocus, k51Var));
            ieVarArr[0].show();
        }
        ieVarArr[0].k0 = false;
        k51Var.setSelection(k51Var.getText().length());
    }

    @Override // pcc
    public final void Z(ArrayList arrayList, ncc nccVar) {
        spb spbVar = null;
        String M0 = nd6.M0(2131752659, null);
        String M02 = nd6.M0(2131752652, null);
        ebc ebcVar = new ebc(2);
        ebcVar.m = M0;
        ebcVar.p = M02;
        ebcVar.k = R.raw.biz_links;
        arrayList.add(ebcVar);
        nccVar.V();
        r51 d = r51.d(this.currentAccount);
        if (d.b.size() < ye7.t1(d.a).m4.u2.f()) {
            ebc c = ebc.c(1, R.drawable.menu_link_create, nd6.M0(2131752658, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = r51.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            m51 m51Var = new m51();
            m51Var.a = (TL_account.TL_businessChatLink) obj;
            ebc ebcVar2 = new ebc(29);
            ebcVar2.H = m51Var;
            arrayList.add(ebcVar2);
        }
        nccVar.U();
        TLRPC.User f = aec.h(this.currentAccount).f();
        String k = b10.k(new StringBuilder(), ye7.t1(this.currentAccount).N2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = nec.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = rw2.r(this.currentAccount).v(6);
        ArrayList v2 = rw2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (d0(v) != 1 || d0(v2) != 2)) {
            StringBuilder l = b10.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        String a0 = arrayList3.size() == 2 ? nd6.a0(null, null, 2131752653, arrayList3.get(0), arrayList3.get(1)) : nd6.a0(null, null, 2131752654, arrayList3.get(0));
        SpannableString spannableString = new SpannableString(a0);
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            String str = (String) obj2;
            int indexOf = a0.indexOf(str);
            if (indexOf > -1) {
                vj vjVar = new vj(b10.i("https://", str), spbVar);
                vjVar.f = this;
                spannableString.setSpan(vjVar, indexOf, str.length() + indexOf, 33);
            }
        }
        arrayList.add(ebc.C(spannableString));
    }

    @Override // pcc
    public final CharSequence a0() {
        return nd6.M0(2131752659, null);
    }

    @Override // pcc
    public final boolean c0(ebc ebcVar, View view) {
        final byte b = 0;
        if (ebcVar.a == 29) {
            Object obj = ebcVar.H;
            if (obj instanceof m51) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((m51) obj).a;
                bw5 I = bw5.I(this, view);
                I.b(R.drawable.msg_copy, nd6.M0(2131751700, null), new vs0(tL_businessChatLink, (byte) 12), false);
                final byte b2 = 2;
                I.b(R.drawable.msg_share, nd6.M0(2131748647, null), new Runnable(this) { // from class: h51
                    public final /* synthetic */ n51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n51 n51Var = this.b;
                        switch (b3) {
                            case 0:
                                n51Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n51Var.getResourceProvider(), n51Var.getParentActivity());
                                String M0 = nd6.M0(2131752656, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = nd6.M0(2131752657, null);
                                alertDialog$Builder.j(nd6.M0(2131746016, null), new h11(n51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                n51Var.showDialog(ieVar);
                                TextView textView = (TextView) ieVar.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, n51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(n51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_edit, nd6.M0(2131745973, null), new Runnable(this) { // from class: h51
                    public final /* synthetic */ n51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n51 n51Var = this.b;
                        switch (b3) {
                            case 0:
                                n51Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n51Var.getResourceProvider(), n51Var.getParentActivity());
                                String M0 = nd6.M0(2131752656, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = nd6.M0(2131752657, null);
                                alertDialog$Builder.j(nd6.M0(2131746016, null), new h11(n51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                n51Var.showDialog(ieVar);
                                TextView textView = (TextView) ieVar.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, n51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(n51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                final byte b3 = 1;
                I.b(R.drawable.msg_delete, nd6.M0(2131751531, null), new Runnable(this) { // from class: h51
                    public final /* synthetic */ n51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n51 n51Var = this.b;
                        switch (b32) {
                            case 0:
                                n51Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n51Var.getResourceProvider(), n51Var.getParentActivity());
                                String M0 = nd6.M0(2131752656, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = nd6.M0(2131752657, null);
                                alertDialog$Builder.j(nd6.M0(2131746016, null), new h11(n51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                n51Var.showDialog(ieVar);
                                TextView textView = (TextView) ieVar.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, n51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(n51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, true);
                I.X(this.a.X0(view, false));
                I.a0();
                return true;
            }
        }
        return false;
    }

    @Override // pcc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(nd6.M0(2131752659, null));
        this.b.setBackground(null);
        this.a.t1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ncc nccVar;
        if (i == op7.J1 || i == op7.k0) {
            wa waVar = this.a;
            if (waVar == null || (nccVar = waVar.g3) == null) {
                return;
            }
            nccVar.O(true);
            return;
        }
        if (i != op7.K1) {
            if (i == op7.L1) {
                r51.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
            }
        } else {
            TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) objArr[0];
            Bundle j = ow6.j(6, "chatMode");
            j.putString("business_link", tL_businessChatLink.link);
            presentFragment(new zv1(j));
        }
    }

    public final void e0(TL_account.TL_businessChatLink tL_businessChatLink) {
        g0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final /* synthetic */ void f0(TL_account.TL_businessChatLink tL_businessChatLink) {
        r51.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        ie ieVar = e;
        if (ieVar == null || !ieVar.isShowing()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        e.dismiss();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, op7.J1);
        getNotificationCenter().b(this, op7.K1);
        getNotificationCenter().b(this, op7.L1);
        getNotificationCenter().b(this, op7.k0);
        r51 d = r51.d(this.currentAccount);
        if (d.d) {
            d.e(false, true);
        } else {
            d.e(true, true);
        }
        rw2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.J1);
        getNotificationCenter().n(this, op7.K1);
        getNotificationCenter().n(this, op7.L1);
        getNotificationCenter().n(this, op7.k0);
        v31.e();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
