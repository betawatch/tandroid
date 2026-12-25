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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l71 extends ltc implements r28 {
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
    public static void n0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, z6c z6cVar) {
        e R = LaunchActivity.R();
        Activity X = cn.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = R != null && (R.getFragmentView() instanceof j5b) && ((j5b) R.getFragmentView()).J() > cn.M(20.0f);
        ef[] efVarArr = new ef[1];
        ?? kfVar = z ? new kf(0, z6cVar, activity) : new AlertDialog$Builder(0, z6cVar, activity);
        String M0 = uo6.M0(2131752642, null);
        ef efVar = kfVar.a;
        efVar.V = M0;
        i71 i71Var = new i71(activity, z6cVar);
        i57.e0(i).P(cn.H0(), true);
        i71Var.setInputType(49153);
        i71Var.setTextSize(1, 18.0f);
        i71Var.setText(tL_businessChatLink.title);
        int i2 = d7c.d5;
        f8c.X(i71Var, i2, z6cVar);
        f8c.l(i71Var, 34, d7c.Gi, z6cVar);
        f8c.l(i71Var, 30, d7c.He, null);
        i71Var.setHintText(uo6.M0(2131752644, null));
        i71Var.setSingleLine(true);
        i71Var.setFocusable(true);
        f8c.F(i71Var, d7c.e6, d7c.f6, d7c.j7, z6cVar);
        i71Var.setImeOptions(6);
        i71Var.setBackgroundDrawable(null);
        i71Var.setPadding(0, 0, cn.M(42.0f), 0);
        LinearLayout m = pl4.m(activity, 1);
        TextView textView = new TextView(activity);
        f8c.X(textView, i2, z6cVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(uo6.M0(2131752643, null));
        m.addView(textView, eff.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(i71Var, eff.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        kfVar.n(m);
        efVar.a = cn.M(292.0f);
        i71Var.setOnEditorActionListener(new wg(i71Var, i, tL_businessChatLink, efVarArr, currentFocus, (byte) 1));
        kfVar.j(uo6.M0(2131751277, null), new xg(i71Var, i, tL_businessChatLink, b));
        kfVar.g(uo6.M0(2131752532, null), new oo0((byte) 16));
        if (z) {
            e = efVar;
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new g71(currentFocus, b2));
            e.setOnShowListener(new di(i71Var, (byte) 2));
            e.r(250L);
        } else {
            efVar.S = new x0(currentFocus, i71Var, (byte) 13);
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new n1(i71Var, (byte) 9));
            efVarArr[0].setOnShowListener(new h71(currentFocus, i71Var, b2));
            efVarArr[0].show();
        }
        efVarArr[0].n0 = false;
        i71Var.setSelection(i71Var.getText().length());
    }

    @Override // ltc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(uo6.M0(2131752653, null));
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jtc jtcVar;
        if (i == v28.L1 || i == v28.m0) {
            za zaVar = this.a;
            if (zaVar == null || (jtcVar = zaVar.j3) == null) {
                return;
            }
            jtcVar.O(true);
            return;
        }
        if (i != v28.M1) {
            if (i == v28.N1) {
                p71.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
            }
        } else {
            TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) objArr[0];
            Bundle i3 = hd9.i(6, "chatMode");
            i3.putString("business_link", tL_businessChatLink.link);
            presentFragment(new wx1(i3));
        }
    }

    @Override // ltc
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        v5c v5cVar = null;
        String M0 = uo6.M0(2131752653, null);
        String M02 = uo6.M0(2131752646, null);
        yrc yrcVar = new yrc(2);
        yrcVar.m = M0;
        yrcVar.p = M02;
        yrcVar.k = R.raw.biz_links;
        arrayList.add(yrcVar);
        jtcVar.V();
        p71 d = p71.d(this.currentAccount);
        if (d.b.size() < cq7.w1(d.a).r4.B2.f()) {
            yrc c = yrc.c(1, R.drawable.menu_link_create, uo6.M0(2131752652, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = p71.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            k71 k71Var = new k71();
            k71Var.a = (TL_account.TL_businessChatLink) obj;
            yrc yrcVar2 = new yrc(29);
            yrcVar2.H = k71Var;
            arrayList.add(yrcVar2);
        }
        jtcVar.U();
        TLRPC.User f = yuc.h(this.currentAccount).f();
        String k = y50.k(new StringBuilder(), cq7.w1(this.currentAccount).S2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = lvc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = h03.r(this.currentAccount).v(6);
        ArrayList v2 = h03.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (k0(v) != 1 || k0(v2) != 2)) {
            StringBuilder l = y50.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        String a0 = arrayList3.size() == 2 ? uo6.a0(null, null, 2131752647, arrayList3.get(0), arrayList3.get(1)) : uo6.a0(null, null, 2131752648, arrayList3.get(0));
        SpannableString spannableString = new SpannableString(a0);
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            String str = (String) obj2;
            int indexOf = a0.indexOf(str);
            if (indexOf > -1) {
                qk qkVar = new qk(y50.i("https://", str), v5cVar);
                qkVar.f = this;
                spannableString.setSpan(qkVar, indexOf, str.length() + indexOf, 33);
            }
        }
        arrayList.add(yrc.E(spannableString));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // ltc
    public final CharSequence h0() {
        return uo6.M0(2131752653, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ltc
    public final boolean j0(yrc yrcVar, View view) {
        final byte b = 0;
        if (yrcVar.a == 29) {
            Object obj = yrcVar.H;
            if (obj instanceof k71) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((k71) obj).a;
                d76 K = d76.K(this, view);
                K.b(R.drawable.msg_copy, uo6.M0(2131751690, null), new pu0(tL_businessChatLink, (byte) 14), false);
                final byte b2 = 2;
                K.b(R.drawable.msg_share, uo6.M0(2131748564, null), new Runnable(this) { // from class: f71
                    public final /* synthetic */ l71 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        l71 l71Var = this.b;
                        switch (b3) {
                            case 0:
                                l71Var.l0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l71Var.getResourceProvider(), l71Var.getParentActivity());
                                String M0 = uo6.M0(2131752650, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = uo6.M0(2131752651, null);
                                alertDialog$Builder.j(uo6.M0(2131745885, null), new e31(l71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                l71Var.showDialog(efVar);
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    f8c.X(textView, d7c.k7, l71Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(l71Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                l71Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_edit, uo6.M0(2131745842, null), new Runnable(this) { // from class: f71
                    public final /* synthetic */ l71 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        l71 l71Var = this.b;
                        switch (b3) {
                            case 0:
                                l71Var.l0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l71Var.getResourceProvider(), l71Var.getParentActivity());
                                String M0 = uo6.M0(2131752650, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = uo6.M0(2131752651, null);
                                alertDialog$Builder.j(uo6.M0(2131745885, null), new e31(l71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                l71Var.showDialog(efVar);
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    f8c.X(textView, d7c.k7, l71Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(l71Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                l71Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                final byte b3 = 1;
                K.b(R.drawable.msg_delete, uo6.M0(2131751521, null), new Runnable(this) { // from class: f71
                    public final /* synthetic */ l71 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        l71 l71Var = this.b;
                        switch (b32) {
                            case 0:
                                l71Var.l0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l71Var.getResourceProvider(), l71Var.getParentActivity());
                                String M0 = uo6.M0(2131752650, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = uo6.M0(2131752651, null);
                                alertDialog$Builder.j(uo6.M0(2131745885, null), new e31(l71Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                l71Var.showDialog(efVar);
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    f8c.X(textView, d7c.k7, l71Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(l71Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                l71Var.startActivityForResult(intent, 500);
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
        p71.d(this.currentAccount).a(this, tL_businessChatLink.link);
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
        getNotificationCenter().b(this, v28.L1);
        getNotificationCenter().b(this, v28.M1);
        getNotificationCenter().b(this, v28.N1);
        getNotificationCenter().b(this, v28.m0);
        p71 d = p71.d(this.currentAccount);
        if (d.d) {
            d.e(false, true);
        } else {
            d.e(true, true);
        }
        h03.r(this.currentAccount).D(false);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.L1);
        getNotificationCenter().n(this, v28.M1);
        getNotificationCenter().n(this, v28.N1);
        getNotificationCenter().n(this, v28.m0);
        u51.e();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
