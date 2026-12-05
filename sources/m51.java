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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class m51 extends chc implements nt7 {
    public static qd e;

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
    public static void g0(Activity activity, int i, TL_account.TL_businessChatLink tL_businessChatLink, hvb hvbVar) {
        e Q = LaunchActivity.Q();
        Activity X = pl.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        byte b = 1;
        byte b2 = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof bua) && ((bua) Q.getFragmentView()).R() > pl.M(20.0f);
        qd[] qdVarArr = new qd[1];
        ?? vdVar = z ? new vd(0, hvbVar, activity) : new AlertDialog$Builder(0, hvbVar, activity);
        String M0 = ag6.M0(2131752672, null);
        qd qdVar = vdVar.a;
        qdVar.S = M0;
        j51 j51Var = new j51(activity, hvbVar);
        sw6.d0(i).O(pl.G0(), true);
        j51Var.setInputType(49153);
        j51Var.setTextSize(1, 18.0f);
        j51Var.setText(tL_businessChatLink.title);
        int i2 = lvb.j5;
        jwb.X(j51Var, i2, hvbVar);
        jwb.l(j51Var, 34, lvb.Oi, hvbVar);
        jwb.l(j51Var, 30, lvb.Ne, null);
        j51Var.setHintText(ag6.M0(2131752674, null));
        j51Var.setSingleLine(true);
        j51Var.setFocusable(true);
        jwb.F(j51Var, lvb.k6, lvb.l6, lvb.p7, hvbVar);
        j51Var.setImeOptions(6);
        j51Var.setBackgroundDrawable(null);
        j51Var.setPadding(0, 0, pl.M(42.0f), 0);
        LinearLayout l = tg4.l(activity, 1);
        TextView textView = new TextView(activity);
        jwb.X(textView, i2, hvbVar);
        textView.setTextSize(1, 16.0f);
        textView.setText(ag6.M0(2131752673, null));
        l.addView(textView, j0f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(j51Var, j0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        vdVar.n(l);
        qdVar.a = pl.M(292.0f);
        j51Var.setOnEditorActionListener(new jf(j51Var, i, tL_businessChatLink, qdVarArr, currentFocus, (byte) 1));
        vdVar.j(ag6.M0(2131751311, null), new kf(j51Var, i, tL_businessChatLink, b));
        vdVar.g(ag6.M0(2131752562, null), new pn0((byte) 14));
        if (z) {
            e = qdVar;
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new h51(currentFocus, (byte) 0));
            e.setOnShowListener(new qg(j51Var, (byte) 2));
            e.q(250L);
        } else {
            qdVar.P = new y0(currentFocus, j51Var, (byte) 11);
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new o1(j51Var, (byte) 9));
            qdVarArr[0].setOnShowListener(new i51(currentFocus, j51Var, b2));
            qdVarArr[0].show();
        }
        qdVarArr[0].k0 = false;
        j51Var.setSelection(j51Var.getText().length());
    }

    @Override // chc
    public final void Z(ArrayList arrayList, ahc ahcVar) {
        cub cubVar = null;
        String M0 = ag6.M0(2131752683, null);
        String M02 = ag6.M0(2131752676, null);
        rfc rfcVar = new rfc(2);
        rfcVar.m = M0;
        rfcVar.p = M02;
        rfcVar.k = R.raw.biz_links;
        arrayList.add(rfcVar);
        ahcVar.V();
        q51 d = q51.d(this.currentAccount);
        if (d.b.size() < kh7.s1(d.a).n4.x2.f()) {
            rfc c = rfc.c(1, R.drawable.menu_link_create, ag6.M0(2131752682, null));
            c.r = true;
            arrayList.add(c);
        }
        ArrayList arrayList2 = q51.d(this.currentAccount).b;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            l51 l51Var = new l51();
            l51Var.a = (TL_account.TL_businessChatLink) obj;
            rfc rfcVar2 = new rfc(29);
            rfcVar2.H = l51Var;
            arrayList.add(rfcVar2);
        }
        ahcVar.U();
        TLRPC.User f = nic.h(this.currentAccount).f();
        String k = a10.k(new StringBuilder(), kh7.s1(this.currentAccount).P2, "/");
        ArrayList arrayList3 = new ArrayList(2);
        String p = bjc.p(f);
        if (p != null) {
            arrayList3.add(k.concat(p));
        }
        ArrayList v = ix2.r(this.currentAccount).v(6);
        ArrayList v2 = ix2.r(this.currentAccount).v(7);
        if (!TextUtils.isEmpty(f.phone) && v != null && v2 != null && (d0(v) != 1 || d0(v2) != 2)) {
            StringBuilder l = a10.l(k, "+");
            l.append(f.phone);
            arrayList3.add(l.toString());
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        String a0 = arrayList3.size() == 2 ? ag6.a0(null, null, 2131752677, arrayList3.get(0), arrayList3.get(1)) : ag6.a0(null, null, 2131752678, arrayList3.get(0));
        SpannableString spannableString = new SpannableString(a0);
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            String str = (String) obj2;
            int indexOf = a0.indexOf(str);
            if (indexOf > -1) {
                dj djVar = new dj(a10.i("https://", str), cubVar);
                djVar.f = this;
                spannableString.setSpan(djVar, indexOf, str.length() + indexOf, 33);
            }
        }
        arrayList.add(rfc.D(spannableString));
    }

    @Override // chc
    public final CharSequence a0() {
        return ag6.M0(2131752683, null);
    }

    @Override // chc
    public final boolean c0(rfc rfcVar, View view) {
        final byte b = 0;
        if (rfcVar.a == 29) {
            Object obj = rfcVar.H;
            if (obj instanceof l51) {
                final TL_account.TL_businessChatLink tL_businessChatLink = ((l51) obj).a;
                ny5 K = ny5.K(this, view);
                K.b(R.drawable.msg_copy, ag6.M0(2131751724, null), new ts0(tL_businessChatLink, (byte) 12), false);
                final byte b2 = 2;
                K.b(R.drawable.msg_share, ag6.M0(2131748668, null), new Runnable(this) { // from class: g51
                    public final /* synthetic */ m51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        m51 m51Var = this.b;
                        switch (b3) {
                            case 0:
                                m51Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m51Var.getResourceProvider(), m51Var.getParentActivity());
                                String M0 = ag6.M0(2131752680, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = ag6.M0(2131752681, null);
                                alertDialog$Builder.j(ag6.M0(2131745995, null), new g11(m51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                m51Var.showDialog(qdVar);
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    jwb.X(textView, lvb.q7, m51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(m51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                m51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_edit, ag6.M0(2131745952, null), new Runnable(this) { // from class: g51
                    public final /* synthetic */ m51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        m51 m51Var = this.b;
                        switch (b3) {
                            case 0:
                                m51Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m51Var.getResourceProvider(), m51Var.getParentActivity());
                                String M0 = ag6.M0(2131752680, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = ag6.M0(2131752681, null);
                                alertDialog$Builder.j(ag6.M0(2131745995, null), new g11(m51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                m51Var.showDialog(qdVar);
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    jwb.X(textView, lvb.q7, m51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(m51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                m51Var.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                }, false);
                final byte b3 = 1;
                K.b(R.drawable.msg_delete, ag6.M0(2131751555, null), new Runnable(this) { // from class: g51
                    public final /* synthetic */ m51 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TL_account.TL_businessChatLink tL_businessChatLink2 = tL_businessChatLink;
                        m51 m51Var = this.b;
                        switch (b32) {
                            case 0:
                                m51Var.e0(tL_businessChatLink2);
                                break;
                            case 1:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m51Var.getResourceProvider(), m51Var.getParentActivity());
                                String M0 = ag6.M0(2131752680, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = ag6.M0(2131752681, null);
                                alertDialog$Builder.j(ag6.M0(2131745995, null), new g11(m51Var, tL_businessChatLink2, (byte) 2));
                                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                m51Var.showDialog(qdVar);
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    jwb.X(textView, lvb.q7, m51Var.getResourceProvider());
                                    break;
                                }
                                break;
                            default:
                                Intent intent = new Intent(m51Var.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", tL_businessChatLink2.link);
                                m51Var.startActivityForResult(intent, 500);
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

    @Override // chc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        super.createView(context);
        this.simpleActionBar.setTitle(ag6.M0(2131752683, null));
        this.b.setBackground(null);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        return this.fragmentView;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ahc ahcVar;
        if (i == rt7.L1 || i == rt7.m0) {
            wa waVar = this.a;
            if (waVar == null || (ahcVar = waVar.g3) == null) {
                return;
            }
            ahcVar.O(true);
            return;
        }
        if (i != rt7.M1) {
            if (i == rt7.N1) {
                q51.d(this.currentAccount).a(this, ((TL_account.TL_businessChatLink) objArr[0]).link);
            }
        } else {
            TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) objArr[0];
            Bundle j = wx6.j(6, "chatMode");
            j.putString("business_link", tL_businessChatLink.link);
            presentFragment(new bw1(j));
        }
    }

    public final void e0(TL_account.TL_businessChatLink tL_businessChatLink) {
        g0(getParentActivity(), this.currentAccount, tL_businessChatLink, this.resourceProvider);
    }

    public final /* synthetic */ void f0(TL_account.TL_businessChatLink tL_businessChatLink) {
        q51.d(this.currentAccount).a(this, tL_businessChatLink.link);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        qd qdVar = e;
        if (qdVar == null || !qdVar.isShowing()) {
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
        getNotificationCenter().b(this, rt7.L1);
        getNotificationCenter().b(this, rt7.M1);
        getNotificationCenter().b(this, rt7.N1);
        getNotificationCenter().b(this, rt7.m0);
        q51 d = q51.d(this.currentAccount);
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
        getNotificationCenter().n(this, rt7.L1);
        getNotificationCenter().n(this, rt7.M1);
        getNotificationCenter().n(this, rt7.N1);
        getNotificationCenter().n(this, rt7.m0);
        u31.e();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
