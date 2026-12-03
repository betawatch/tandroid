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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l51 extends mfc implements zr7 {
    public static pd e;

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
    public static void g0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, rtb rtbVar) {
        e Q = LaunchActivity.Q();
        Activity X = ol.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof osa) && ((osa) Q.getFragmentView()).R() > ol.M(20.0f);
        pd[] pdVarArr = new pd[1];
        ?? udVar = z ? new ud(0, rtbVar, activity) : new AlertDialog$Builder(0, rtbVar, activity);
        String M0 = of6.M0(2131752672, null);
        pd pdVar = udVar.a;
        pdVar.S = M0;
        i51 i51Var = new i51(activity, rtbVar);
        gw6.d0(i).O(ol.G0(), true);
        i51Var.setInputType(49153);
        i51Var.setTextSize(1, 18.0f);
        i51Var.setText(tL_businessChatLink.title);
        int i2 = wtb.j5;
        uub.X(i51Var, i2, rtbVar);
        uub.l(i51Var, 34, wtb.Oi, rtbVar);
        uub.l(i51Var, 30, wtb.Ne, null);
        i51Var.setHintText(of6.M0(2131752674, null));
        i51Var.setSingleLine(true);
        i51Var.setFocusable(true);
        uub.F(i51Var, wtb.k6, wtb.l6, wtb.p7, rtbVar);
        i51Var.setImeOptions(6);
        i51Var.setBackgroundDrawable(null);
        i51Var.setPadding(0, 0, ol.M(42.0f), 0);
        LinearLayout m = wt2.m(activity, 1);
        TextView textView = new TextView(activity);
        uub.X(textView, i2, rtbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(of6.M0(2131752673, null));
        m.addView(textView, sye.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(i51Var, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        udVar.n(m);
        pdVar.a = ol.M(292.0f);
        i51Var.setOnEditorActionListener(new hf(i51Var, i, tL_businessChatLink, pdVarArr, currentFocus, (byte) 1));
        udVar.j(of6.M0(2131751311, null), new jf(i51Var, i, tL_businessChatLink, b));
        udVar.g(of6.M0(2131752562, null), new on0((byte) 14));
        if (z) {
            e = pdVar;
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new g51(currentFocus, (byte) 0));
            e.setOnShowListener(new pg(i51Var, (byte) 2));
            e.q(250L);
        } else {
            pdVar.P = new y0(currentFocus, i51Var, (byte) 11);
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new o1(i51Var, (byte) 9));
            pdVarArr[0].setOnShowListener(new h51(currentFocus, i51Var, b2));
            pdVarArr[0].show();
        }
        pdVarArr[0].k0 = false;
        i51Var.setSelection(i51Var.getText().length());
    }

    @Override // mfc
    public final void Z(ArrayList arrayList, kfc kfcVar) {
        osb osbVar = null;
        String M0 = of6.M0(2131752683, null);
        String M02 = of6.M0(2131752676, null);
        bec becVar = new bec(2);
        becVar.m = M0;
        becVar.p = M02;
        becVar.k = R.raw.biz_links;
        arrayList.add(becVar);
        kfcVar.V();
        p51 d = p51.d(this.currentAccount);
        if (d.b.size() < yg7.s1(d.a).l4.w2.f()) {
            bec c = bec.c(1, R.drawable.menu_link_create, of6.M0(2131752682, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = p51.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            k51 k51Var = new k51();
            k51Var.a = (TL_account.TL_businessChatLink) obj;
            bec becVar2 = new bec(29);
            becVar2.H = k51Var;
            arrayList.add(becVar2);
        }
        kfcVar.U();
        TLRPC.User f = xgc.h(this.currentAccount).f();
        String k = z00.k(new StringBuilder(), yg7.s1(this.currentAccount).N2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = lhc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = ix2.r(this.currentAccount).v(6);
        ArrayList v2 = ix2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (d0(v) != 1 || d0(v2) != 2)) {
            StringBuilder l = z00.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        String a0 = arrayList3.size() == 2 ? of6.a0(null, null, 2131752677, arrayList3.get(0), arrayList3.get(1)) : of6.a0(null, null, 2131752678, arrayList3.get(0));
        SpannableString spannableString = new SpannableString(a0);
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            String str = (String) obj2;
            int indexOf = a0.indexOf(str);
            if (indexOf > -1) {
                cj cjVar = new cj(z00.i("https://", str), osbVar);
                cjVar.f = this;
                spannableString.setSpan(cjVar, indexOf, str.length() + indexOf, 33);
            }
        }
        arrayList.add(bec.D(spannableString));
    }

    @Override // mfc
    public final CharSequence a0() {
        return of6.M0(2131752683, null);
    }

    @Override // mfc
    public final boolean c0(bec becVar, View view) {
        final byte b = 0;
        if (becVar.a == 29) {
            Object obj = becVar.H;
            if (obj instanceof k51) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((k51) obj).a;
                by5 K = by5.K(this, view);
                K.b(R.drawable.msg_copy, of6.M0(2131751724, null), new ss0(tL_businessChatLink, (byte) 12), false);
                final byte b2 = 2;
                K.b(R.drawable.msg_share, of6.M0(2131748668, null), new Runnable(this) { // from class: f51
                    public final /* synthetic */ l51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        l51 l51Var = this.b;
                        switch (b3) {
                            case 0:
                                l51Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l51Var.getResourceProvider(), l51Var.getParentActivity());
                                String M0 = of6.M0(2131752680, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = of6.M0(2131752681, null);
                                alertDialog$Builder.j(of6.M0(2131746035, null), new f11(l51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                l51Var.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, l51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(l51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                l51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_edit, of6.M0(2131745992, null), new Runnable(this) { // from class: f51
                    public final /* synthetic */ l51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        l51 l51Var = this.b;
                        switch (b3) {
                            case 0:
                                l51Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l51Var.getResourceProvider(), l51Var.getParentActivity());
                                String M0 = of6.M0(2131752680, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = of6.M0(2131752681, null);
                                alertDialog$Builder.j(of6.M0(2131746035, null), new f11(l51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                l51Var.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, l51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(l51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                l51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                final byte b3 = 1;
                K.b(R.drawable.msg_delete, of6.M0(2131751555, null), new Runnable(this) { // from class: f51
                    public final /* synthetic */ l51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        l51 l51Var = this.b;
                        switch (b32) {
                            case 0:
                                l51Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l51Var.getResourceProvider(), l51Var.getParentActivity());
                                String M0 = of6.M0(2131752680, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = of6.M0(2131752681, null);
                                alertDialog$Builder.j(of6.M0(2131746035, null), new f11(l51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                l51Var.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, l51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(l51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                l51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, true);
                K.Z(this.a.Z0(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // mfc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(of6.M0(2131752683, null));
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        return this.fragmentView;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kfc kfcVar;
        if (i == ds7.J1 || i == ds7.k0) {
            wa waVar = this.a;
            if (waVar == null || (kfcVar = waVar.g3) == null) {
                return;
            }
            kfcVar.O(true);
            return;
        }
        if (i != ds7.K1) {
            if (i == ds7.L1) {
                p51.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
            }
        } else {
            TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) objArr[0];
            Bundle j = my6.j(6, "chatMode");
            j.putString("business_link", tL_businessChatLink.link);
            presentFragment(new bw1(j));
        }
    }

    public final void e0(TL_account.TL_businessChatLink tL_businessChatLink) {
        g0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final /* synthetic */ void f0(TL_account.TL_businessChatLink tL_businessChatLink) {
        p51.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        pd pdVar = e;
        if (pdVar == null || !pdVar.isShowing()) {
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
        getNotificationCenter().b(this, ds7.J1);
        getNotificationCenter().b(this, ds7.K1);
        getNotificationCenter().b(this, ds7.L1);
        getNotificationCenter().b(this, ds7.k0);
        p51 d = p51.d(this.currentAccount);
        if (d.d) {
            d.e(false, true);
        } else {
            d.e(true, true);
        }
        ix2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ds7.J1);
        getNotificationCenter().n(this, ds7.K1);
        getNotificationCenter().n(this, ds7.L1);
        getNotificationCenter().n(this, ds7.k0);
        t31.e();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
