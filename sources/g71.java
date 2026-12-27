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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g71 extends mce implements m28 {
    public static df e;

    public static int l0(ArrayList arrayList) {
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
    public static void o0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, bqd bqdVar) {
        e R = LaunchActivity.R();
        Activity X = an.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = R != null && (R.getFragmentView() instanceof c5b) && ((c5b) R.getFragmentView()).J() > an.M(20.0f);
        df[] dfVarArr = new df[1];
        ?? jfVar = z ? new jf(0, bqdVar, activity) : new AlertDialog$Builder(0, bqdVar, activity);
        String M0 = oo6.M0(2131752642, null);
        df dfVar = jfVar.a;
        dfVar.V = M0;
        d71 d71Var = new d71(activity, bqdVar);
        c57.e0(i).P(an.H0(), true);
        d71Var.setInputType(49153);
        d71Var.setTextSize(1, 18.0f);
        d71Var.setText(tL_businessChatLink.title);
        int i2 = fqd.d5;
        hrd.X(d71Var, i2, bqdVar);
        hrd.l(d71Var, 34, fqd.Gi, bqdVar);
        hrd.l(d71Var, 30, fqd.He, null);
        d71Var.setHintText(oo6.M0(2131752644, null));
        d71Var.setSingleLine(true);
        d71Var.setFocusable(true);
        hrd.F(d71Var, fqd.e6, fqd.f6, fqd.j7, bqdVar);
        d71Var.setImeOptions(6);
        d71Var.setBackgroundDrawable(null);
        d71Var.setPadding(0, 0, an.M(42.0f), 0);
        LinearLayout m = jl4.m(activity, 1);
        TextView textView = new TextView(activity);
        hrd.X(textView, i2, bqdVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(oo6.M0(2131752643, null));
        m.addView(textView, hyg.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(d71Var, hyg.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        jfVar.n(m);
        dfVar.a = an.M(292.0f);
        d71Var.setOnEditorActionListener(new vg(d71Var, i, tL_businessChatLink, dfVarArr, currentFocus, (byte) 1));
        jfVar.j(oo6.M0(2131751277, null), new wg(d71Var, i, tL_businessChatLink, b));
        jfVar.g(oo6.M0(2131752532, null), new lo0((byte) 16));
        if (z) {
            e = dfVar;
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new b71(currentFocus, b2));
            e.setOnShowListener(new ci(d71Var, (byte) 2));
            e.r(250L);
        } else {
            dfVar.S = new x0(currentFocus, d71Var, (byte) 13);
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new n1(d71Var, (byte) 9));
            dfVarArr[0].setOnShowListener(new c71(currentFocus, d71Var, b2));
            dfVarArr[0].show();
        }
        dfVarArr[0].n0 = false;
        d71Var.setSelection(d71Var.getText().length());
    }

    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(oo6.M0(2131752653, null));
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kce kceVar;
        if (i == q28.L1 || i == q28.m0) {
            za zaVar = this.a;
            if (zaVar == null || (kceVar = zaVar.j3) == null) {
                return;
            }
            kceVar.O(true);
            return;
        }
        if (i != q28.M1) {
            if (i == q28.N1) {
                k71.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
            }
        } else {
            TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) objArr[0];
            Bundle i3 = dd9.i(6, "chatMode");
            i3.putString("business_link", tL_businessChatLink.link);
            presentFragment(new qx1(i3));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mce
    public final void h0(ArrayList arrayList, kce kceVar) {
        xod xodVar = null;
        String M0 = oo6.M0(2131752653, null);
        String M02 = oo6.M0(2131752646, null);
        zae zaeVar = new zae(2);
        zaeVar.m = M0;
        zaeVar.p = M02;
        zaeVar.k = R.raw.biz_links;
        arrayList.add(zaeVar);
        kceVar.V();
        k71 d = k71.d(this.currentAccount);
        if (d.b.size() < wp7.w1(d.a).r4.C2.f()) {
            zae c = zae.c(1, R.drawable.menu_link_create, oo6.M0(2131752652, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = k71.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            f71 f71Var = new f71();
            f71Var.a = (TL_account.TL_businessChatLink) obj;
            zae zaeVar2 = new zae(29);
            zaeVar2.H = f71Var;
            arrayList.add(zaeVar2);
        }
        kceVar.U();
        TLRPC.User f = aee.h(this.currentAccount).f();
        String k = w50.k(new StringBuilder(), wp7.w1(this.currentAccount).S2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = nee.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = a03.r(this.currentAccount).v(6);
        ArrayList v2 = a03.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (l0(v) != 1 || l0(v2) != 2)) {
            StringBuilder l = w50.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        String a0 = arrayList3.size() == 2 ? oo6.a0(null, null, 2131752647, arrayList3.get(0), arrayList3.get(1)) : oo6.a0(null, null, 2131752648, arrayList3.get(0));
        SpannableString spannableString = new SpannableString(a0);
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            String str = (String) obj2;
            int indexOf = a0.indexOf(str);
            if (indexOf > -1) {
                pk pkVar = new pk(w50.i("https://", str), xodVar);
                pkVar.f = this;
                spannableString.setSpan(pkVar, indexOf, str.length() + indexOf, 33);
            }
        }
        arrayList.add(zae.E(spannableString));
    }

    @Override // mce
    public final CharSequence i0() {
        return oo6.M0(2131752653, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mce
    public final boolean k0(zae zaeVar, View view) {
        final byte b = 0;
        if (zaeVar.a == 29) {
            Object obj = zaeVar.H;
            if (obj instanceof f71) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((f71) obj).a;
                w66 K = w66.K(this, view);
                K.b(R.drawable.msg_copy, oo6.M0(2131751690, null), new lu0(tL_businessChatLink, (byte) 14), false);
                final byte b2 = 2;
                K.b(R.drawable.msg_share, oo6.M0(2131748564, null), new Runnable(this) { // from class: a71
                    public final /* synthetic */ g71 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        g71 g71Var = this.b;
                        switch (b3) {
                            case 0:
                                g71Var.m0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g71Var.getResourceProvider(), g71Var.getParentActivity());
                                String M0 = oo6.M0(2131752650, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M0;
                                dfVar.X = oo6.M0(2131752651, null);
                                alertDialog$Builder.j(oo6.M0(2131745885, null), new z21(g71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                g71Var.showDialog(dfVar);
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    hrd.X(textView, fqd.k7, g71Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(g71Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                g71Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_edit, oo6.M0(2131745842, null), new Runnable(this) { // from class: a71
                    public final /* synthetic */ g71 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        g71 g71Var = this.b;
                        switch (b3) {
                            case 0:
                                g71Var.m0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g71Var.getResourceProvider(), g71Var.getParentActivity());
                                String M0 = oo6.M0(2131752650, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M0;
                                dfVar.X = oo6.M0(2131752651, null);
                                alertDialog$Builder.j(oo6.M0(2131745885, null), new z21(g71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                g71Var.showDialog(dfVar);
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    hrd.X(textView, fqd.k7, g71Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(g71Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                g71Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                final byte b3 = 1;
                K.b(R.drawable.msg_delete, oo6.M0(2131751521, null), new Runnable(this) { // from class: a71
                    public final /* synthetic */ g71 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        g71 g71Var = this.b;
                        switch (b32) {
                            case 0:
                                g71Var.m0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g71Var.getResourceProvider(), g71Var.getParentActivity());
                                String M0 = oo6.M0(2131752650, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M0;
                                dfVar.X = oo6.M0(2131752651, null);
                                alertDialog$Builder.j(oo6.M0(2131745885, null), new z21(g71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                g71Var.showDialog(dfVar);
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    hrd.X(textView, fqd.k7, g71Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(g71Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                g71Var.startActivityForResult(intent, 500);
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

    public final void m0(TL_account.TL_businessChatLink tL_businessChatLink) {
        o0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final /* synthetic */ void n0(TL_account.TL_businessChatLink tL_businessChatLink) {
        k71.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        df dfVar = e;
        if (dfVar == null || !dfVar.isShowing()) {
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
        getNotificationCenter().b(this, q28.L1);
        getNotificationCenter().b(this, q28.M1);
        getNotificationCenter().b(this, q28.N1);
        getNotificationCenter().b(this, q28.m0);
        k71 d = k71.d(this.currentAccount);
        if (d.d) {
            d.e(false, true);
        } else {
            d.e(true, true);
        }
        a03.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, q28.L1);
        getNotificationCenter().n(this, q28.M1);
        getNotificationCenter().n(this, q28.N1);
        getNotificationCenter().n(this, q28.m0);
        p51.e();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
