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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n61 extends msc implements r18 {
    public static ee e;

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
    public static void n0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, f6c f6cVar) {
        e Q = LaunchActivity.Q();
        Activity X = cm.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof l4b) && ((l4b) Q.getFragmentView()).J() > cm.M(20.0f);
        ee[] eeVarArr = new ee[1];
        ?? jeVar = z ? new je(0, f6cVar, activity) : new AlertDialog$Builder(0, f6cVar, activity);
        String M0 = on6.M0(2131752674, null);
        ee eeVar = jeVar.a;
        eeVar.V = M0;
        k61 k61Var = new k61(activity, f6cVar);
        l47.d0(i).O(cm.G0(), true);
        k61Var.setInputType(49153);
        k61Var.setTextSize(1, 18.0f);
        k61Var.setText(tL_businessChatLink.title);
        int i2 = j6c.d5;
        m7c.X(k61Var, i2, f6cVar);
        m7c.l(k61Var, 34, j6c.Gi, f6cVar);
        m7c.l(k61Var, 30, j6c.He, null);
        k61Var.setHintText(on6.M0(2131752676, null));
        k61Var.setSingleLine(true);
        k61Var.setFocusable(true);
        m7c.F(k61Var, j6c.e6, j6c.f6, j6c.j7, f6cVar);
        k61Var.setImeOptions(6);
        k61Var.setBackgroundDrawable(null);
        k61Var.setPadding(0, 0, cm.M(42.0f), 0);
        LinearLayout m = nk4.m(activity, 1);
        TextView textView = new TextView(activity);
        m7c.X(textView, i2, f6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(on6.M0(2131752675, null));
        m.addView(textView, zdf.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(k61Var, zdf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        jeVar.n(m);
        eeVar.a = cm.M(292.0f);
        k61Var.setOnEditorActionListener(new wf(k61Var, i, tL_businessChatLink, eeVarArr, currentFocus, (byte) 1));
        jeVar.j(on6.M0(2131751313, null), new xf(k61Var, i, tL_businessChatLink, b));
        jeVar.g(on6.M0(2131752564, null), new pn0((byte) 16));
        if (z) {
            e = eeVar;
            eeVarArr[0] = eeVar;
            eeVar.setOnDismissListener(new i61(currentFocus, b2));
            e.setOnShowListener(new dh(k61Var, (byte) 2));
            e.r(250L);
        } else {
            eeVar.S = new x0(currentFocus, k61Var, (byte) 12);
            eeVarArr[0] = eeVar;
            eeVar.setOnDismissListener(new n1(k61Var, (byte) 9));
            eeVarArr[0].setOnShowListener(new j61(currentFocus, k61Var, b2));
            eeVarArr[0].show();
        }
        eeVarArr[0].n0 = false;
        k61Var.setSelection(k61Var.getText().length());
    }

    @Override // msc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(on6.M0(2131752685, null));
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.k3.r = false;
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ksc kscVar;
        if (i == v18.L1 || i == v18.m0) {
            za zaVar = this.a;
            if (zaVar == null || (kscVar = zaVar.k3) == null) {
                return;
            }
            kscVar.O(true);
            return;
        }
        if (i != v18.M1) {
            if (i == v18.N1) {
                r61.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
            }
        } else {
            TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) objArr[0];
            Bundle j = le9.j(6, "chatMode");
            j.putString("business_link", tL_businessChatLink.link);
            presentFragment(new zw1(j));
        }
    }

    @Override // msc
    public final void g0(ArrayList arrayList, ksc kscVar) {
        a5c a5cVar = null;
        String M0 = on6.M0(2131752685, null);
        String M02 = on6.M0(2131752678, null);
        zqc zqcVar = new zqc(2);
        zqcVar.m = M0;
        zqcVar.p = M02;
        zqcVar.k = R.raw.biz_links;
        arrayList.add(zqcVar);
        kscVar.V();
        r61 d = r61.d(this.currentAccount);
        if (d.b.size() < ep7.s1(d.a).q4.w2.f()) {
            zqc c = zqc.c(1, R.drawable.menu_link_create, on6.M0(2131752684, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = r61.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            m61 m61Var = new m61();
            m61Var.a = (TL_account.TL_businessChatLink) obj;
            zqc zqcVar2 = new zqc(29);
            zqcVar2.H = m61Var;
            arrayList.add(zqcVar2);
        }
        kscVar.U();
        TLRPC.User f = ztc.h(this.currentAccount).f();
        String k = y40.k(new StringBuilder(), ep7.s1(this.currentAccount).S2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = muc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = gz2.r(this.currentAccount).v(6);
        ArrayList v2 = gz2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (k0(v) != 1 || k0(v2) != 2)) {
            StringBuilder l = y40.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        String a0 = arrayList3.size() == 2 ? on6.a0(null, null, 2131752679, arrayList3.get(0), arrayList3.get(1)) : on6.a0(null, null, 2131752680, arrayList3.get(0));
        SpannableString spannableString = new SpannableString(a0);
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            String str = (String) obj2;
            int indexOf = a0.indexOf(str);
            if (indexOf > -1) {
                qj qjVar = new qj(y40.i("https://", str), a5cVar);
                qjVar.f = this;
                spannableString.setSpan(qjVar, indexOf, str.length() + indexOf, 33);
            }
        }
        arrayList.add(zqc.E(spannableString));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // msc
    public final CharSequence h0() {
        return on6.M0(2131752685, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // msc
    public final boolean j0(zqc zqcVar, View view) {
        final byte b = 0;
        if (zqcVar.a == 29) {
            Object obj = zqcVar.H;
            if (obj instanceof m61) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((m61) obj).a;
                y56 K = y56.K(this, view);
                K.b(R.drawable.msg_copy, on6.M0(2131751726, null), new rt0(tL_businessChatLink, (byte) 12), false);
                final byte b2 = 2;
                K.b(R.drawable.msg_share, on6.M0(2131748607, null), new Runnable(this) { // from class: h61
                    public final /* synthetic */ n61 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n61 n61Var = this.b;
                        switch (b3) {
                            case 0:
                                n61Var.l0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n61Var.getResourceProvider(), n61Var.getParentActivity());
                                String M0 = on6.M0(2131752682, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                eeVar.X = on6.M0(2131752683, null);
                                alertDialog$Builder.j(on6.M0(2131745927, null), new g21(n61Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                n61Var.showDialog(eeVar);
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, n61Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(n61Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n61Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_edit, on6.M0(2131745884, null), new Runnable(this) { // from class: h61
                    public final /* synthetic */ n61 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n61 n61Var = this.b;
                        switch (b3) {
                            case 0:
                                n61Var.l0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n61Var.getResourceProvider(), n61Var.getParentActivity());
                                String M0 = on6.M0(2131752682, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                eeVar.X = on6.M0(2131752683, null);
                                alertDialog$Builder.j(on6.M0(2131745927, null), new g21(n61Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                n61Var.showDialog(eeVar);
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, n61Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(n61Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n61Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                final byte b3 = 1;
                K.b(R.drawable.msg_delete, on6.M0(2131751557, null), new Runnable(this) { // from class: h61
                    public final /* synthetic */ n61 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        n61 n61Var = this.b;
                        switch (b32) {
                            case 0:
                                n61Var.l0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n61Var.getResourceProvider(), n61Var.getParentActivity());
                                String M0 = on6.M0(2131752682, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M0;
                                eeVar.X = on6.M0(2131752683, null);
                                alertDialog$Builder.j(on6.M0(2131745927, null), new g21(n61Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                n61Var.showDialog(eeVar);
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, n61Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(n61Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                n61Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, true);
                K.Z(this.a.b1(view, false));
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
        r61.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        ee eeVar = e;
        if (eeVar == null || !eeVar.isShowing()) {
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
        getNotificationCenter().b(this, v18.L1);
        getNotificationCenter().b(this, v18.M1);
        getNotificationCenter().b(this, v18.N1);
        getNotificationCenter().b(this, v18.m0);
        r61 d = r61.d(this.currentAccount);
        if (d.d) {
            d.e(false, true);
        } else {
            d.e(true, true);
        }
        gz2.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.L1);
        getNotificationCenter().n(this, v18.M1);
        getNotificationCenter().n(this, v18.N1);
        getNotificationCenter().n(this, v18.m0);
        w41.e();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
