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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n71 extends uuc implements f38 {
    public static ef e;

    public static int k0(ArrayList arrayList) {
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
    public static void n0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, h8c h8cVar) {
        e R = LaunchActivity.R();
        Activity X = cn.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = R != null && (R.getFragmentView() instanceof i6b) && ((i6b) R.getFragmentView()).J() > cn.M(20.0f);
        ef[] efVarArr = new ef[1];
        ?? kfVar = z ? new kf(0, h8cVar, activity) : new AlertDialog$Builder(0, h8cVar, activity);
        String M0 = xo6.M0(2131752642, null);
        ef efVar = kfVar.a;
        efVar.V = M0;
        k71 k71Var = new k71(activity, h8cVar);
        x57.e0(i).P(cn.H0(), true);
        k71Var.setInputType(49153);
        k71Var.setTextSize(1, 18.0f);
        k71Var.setText(tL_businessChatLink.title);
        int i2 = l8c.d5;
        n9c.X(k71Var, i2, h8cVar);
        n9c.l(k71Var, 34, l8c.Gi, h8cVar);
        n9c.l(k71Var, 30, l8c.He, null);
        k71Var.setHintText(xo6.M0(2131752644, null));
        k71Var.setSingleLine(true);
        k71Var.setFocusable(true);
        n9c.F(k71Var, l8c.e6, l8c.f6, l8c.j7, h8cVar);
        k71Var.setImeOptions(6);
        k71Var.setBackgroundDrawable(null);
        k71Var.setPadding(0, 0, cn.M(42.0f), 0);
        LinearLayout m = rl4.m(activity, 1);
        TextView textView = new TextView(activity);
        n9c.X(textView, i2, h8cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(xo6.M0(2131752643, null));
        m.addView(textView, mgf.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(k71Var, mgf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        kfVar.n(m);
        efVar.a = cn.M(292.0f);
        k71Var.setOnEditorActionListener(new wg(k71Var, i, tL_businessChatLink, efVarArr, currentFocus, (byte) 1));
        kfVar.j(xo6.M0(2131751277, null), new xg(k71Var, i, tL_businessChatLink, b));
        kfVar.g(xo6.M0(2131752532, null), new po0((byte) 16));
        if (z) {
            e = efVar;
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new i71(currentFocus, b2));
            e.setOnShowListener(new di(k71Var, (byte) 2));
            e.r(250L);
        } else {
            efVar.S = new x0(currentFocus, k71Var, (byte) 13);
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new n1(k71Var, (byte) 9));
            efVarArr[0].setOnShowListener(new j71(currentFocus, k71Var, b2));
            efVarArr[0].show();
        }
        efVarArr[0].n0 = false;
        k71Var.setSelection(k71Var.getText().length());
    }

    @Override // uuc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(xo6.M0(2131752653, null));
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        suc sucVar;
        if (i == j38.L1 || i == j38.m0) {
            za zaVar = this.a;
            if (zaVar == null || (sucVar = zaVar.j3) == null) {
                return;
            }
            sucVar.O(true);
            return;
        }
        if (i != j38.M1) {
            if (i == j38.N1) {
                r71.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
            }
        } else {
            TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) objArr[0];
            Bundle i3 = dg9.i(6, "chatMode");
            i3.putString("business_link", tL_businessChatLink.link);
            presentFragment(new yx1(i3));
        }
    }

    @Override // uuc
    public final void g0(ArrayList arrayList, suc sucVar) {
        c7c c7cVar = null;
        String M0 = xo6.M0(2131752653, null);
        String M02 = xo6.M0(2131752646, null);
        htc htcVar = new htc(2);
        htcVar.m = M0;
        htcVar.p = M02;
        htcVar.k = R.raw.biz_links;
        arrayList.add(htcVar);
        sucVar.V();
        r71 d = r71.d(this.currentAccount);
        if (d.b.size() < pq7.v1(d.a).r4.B2.f()) {
            htc c = htc.c(1, R.drawable.menu_link_create, xo6.M0(2131752652, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = r71.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            m71 m71Var = new m71();
            m71Var.a = (TL_account.TL_businessChatLink) obj;
            htc htcVar2 = new htc(29);
            htcVar2.H = m71Var;
            arrayList.add(htcVar2);
        }
        sucVar.U();
        TLRPC.User f = hwc.h(this.currentAccount).f();
        String k = y50.k(new StringBuilder(), pq7.v1(this.currentAccount).S2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = uwc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = j03.r(this.currentAccount).v(6);
        ArrayList v2 = j03.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (k0(v) != 1 || k0(v2) != 2)) {
            StringBuilder l = y50.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        String a0 = arrayList3.size() == 2 ? xo6.a0(null, null, 2131752647, arrayList3.get(0), arrayList3.get(1)) : xo6.a0(null, null, 2131752648, arrayList3.get(0));
        SpannableString spannableString = new SpannableString(a0);
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            String str = (String) obj2;
            int indexOf = a0.indexOf(str);
            if (indexOf > -1) {
                qk qkVar = new qk(y50.i("https://", str), c7cVar);
                qkVar.f = this;
                spannableString.setSpan(qkVar, indexOf, str.length() + indexOf, 33);
            }
        }
        arrayList.add(htc.E(spannableString));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // uuc
    public final CharSequence h0() {
        return xo6.M0(2131752653, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // uuc
    public final boolean j0(htc htcVar, View view) {
        final byte b = 0;
        if (htcVar.a == 29) {
            Object obj = htcVar.H;
            if (obj instanceof m71) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((m71) obj).a;
                g76 K = g76.K(this, view);
                K.b(R.drawable.msg_copy, xo6.M0(2131751690, null), new qu0(tL_businessChatLink, (byte) 14), false);
                final byte b2 = 2;
                K.b(R.drawable.msg_share, xo6.M0(2131748561, null), new Runnable(this) { // from class: h71
                    public final /* synthetic */ n71 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n71 n71Var = this.b;
                        switch (b3) {
                            case 0:
                                n71Var.l0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n71Var.getResourceProvider(), n71Var.getParentActivity());
                                String M0 = xo6.M0(2131752650, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = xo6.M0(2131752651, null);
                                alertDialog$Builder.j(xo6.M0(2131745882, null), new g31(n71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                n71Var.showDialog(efVar);
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    n9c.X(textView, l8c.k7, n71Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(n71Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n71Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_edit, xo6.M0(2131745839, null), new Runnable(this) { // from class: h71
                    public final /* synthetic */ n71 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n71 n71Var = this.b;
                        switch (b3) {
                            case 0:
                                n71Var.l0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n71Var.getResourceProvider(), n71Var.getParentActivity());
                                String M0 = xo6.M0(2131752650, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = xo6.M0(2131752651, null);
                                alertDialog$Builder.j(xo6.M0(2131745882, null), new g31(n71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                n71Var.showDialog(efVar);
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    n9c.X(textView, l8c.k7, n71Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(n71Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n71Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                final byte b3 = 1;
                K.b(R.drawable.msg_delete, xo6.M0(2131751521, null), new Runnable(this) { // from class: h71
                    public final /* synthetic */ n71 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n71 n71Var = this.b;
                        switch (b32) {
                            case 0:
                                n71Var.l0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n71Var.getResourceProvider(), n71Var.getParentActivity());
                                String M0 = xo6.M0(2131752650, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = xo6.M0(2131752651, null);
                                alertDialog$Builder.j(xo6.M0(2131745882, null), new g31(n71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                n71Var.showDialog(efVar);
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    n9c.X(textView, l8c.k7, n71Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(n71Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n71Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, true);
                K.Z(this.a.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void l0(TL_account.TL_businessChatLink tL_businessChatLink) {
        n0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final /* synthetic */ void m0(TL_account.TL_businessChatLink tL_businessChatLink) {
        r71.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        ef efVar = e;
        if (efVar == null || !efVar.isShowing()) {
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
        getNotificationCenter().b(this, j38.L1);
        getNotificationCenter().b(this, j38.M1);
        getNotificationCenter().b(this, j38.N1);
        getNotificationCenter().b(this, j38.m0);
        r71 d = r71.d(this.currentAccount);
        if (d.d) {
            d.e(false, true);
        } else {
            d.e(true, true);
        }
        j03.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.L1);
        getNotificationCenter().n(this, j38.M1);
        getNotificationCenter().n(this, j38.N1);
        getNotificationCenter().n(this, j38.m0);
        w51.e();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
