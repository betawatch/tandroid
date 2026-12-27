// default package

import android.os.SystemClock;
import android.text.SpannableString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ mv0(nob nobVar, TLRPC.TL_error tL_error, boolean z, long j, ege egeVar, bqd bqdVar) {
        this.a = (byte) 9;
        this.d = nobVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = egeVar;
        this.h = bqdVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = 0;
        int i = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                rv0 rv0Var = (rv0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j = this.b;
                rv0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.n0(password);
                    rv0Var.x0(z, j, twoStepVerificationActivity.m0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                m12 m12Var = (m12) this.d;
                n04 n04Var = (n04) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j2 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = m12Var.a;
                if (n04Var != null) {
                    int selectionEnd = n04Var.getSelectionEnd();
                    if (selectionEnd < 0) {
                        selectionEnd = 0;
                    }
                    try {
                        try {
                            chatActivityEnterView.K3 = (byte) 2;
                            if (str == null) {
                                str = "😀";
                            }
                            SpannableString spannableString = new SpannableString(str);
                            ao aoVar = document != null ? new ao(document, n04Var.getPaint().getFontMetricsInt()) : new ao(j2, n04Var.getPaint().getFontMetricsInt());
                            if (!z2) {
                                aoVar.fromEmojiKeyboard = true;
                            }
                            aoVar.cacheType = pn.f();
                            spannableString.setSpan(aoVar, 0, spannableString.length(), 33);
                            n04Var.setText(n04Var.getText().insert(selectionEnd, spannableString));
                            n04Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.K3 = (byte) 0;
                    }
                }
                return;
            case 2:
                nl5 nl5Var = (nl5) this.d;
                df[] dfVarArr = (df[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j3 = this.b;
                yed yedVar = (yed) this.h;
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                dfVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    nl5Var.n1(null, j3, 3);
                    return;
                } else {
                    dl.c0(nl5Var.a, tL_error2, (e) nl5Var.a2.O().getFragmentStack().get(nl5Var.a2.O().getFragmentStack().size() - 1), yedVar, new Object[0]);
                    return;
                }
            case 3:
                cj6 cj6Var = (cj6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j4 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = cj6Var.b;
                cj6Var.c();
                if (!(tLObject2 instanceof aic)) {
                    if (tL_error3 != null) {
                        cj6.d().g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                aic aicVar = (aic) tLObject2;
                wp7.w1(i2).q4(aicVar.users, false);
                wp7.w1(i2).j4(aicVar.chats, false);
                TLRPC.User b22 = wp7.w1(i2).b2(Long.valueOf(aicVar.peer.user_id));
                if (b22 != null) {
                    nze nzeVar = new nze(b22);
                    nzeVar.s = j4;
                    nzeVar.k0 = str2;
                    nzeVar.l0 = z4;
                    nzeVar.j0 = true;
                    cj6Var.v(nzeVar, false);
                    return;
                }
                return;
            case 4:
                wp7 wp7Var = (wp7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                dv6 dv6Var = (dv6) this.f;
                long j5 = this.b;
                sp7 sp7Var = (sp7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    dv6Var.l(j5);
                    return;
                }
                SystemClock.elapsedRealtime();
                sp7Var.a = tL_channels_sendAsPeers;
                wp7Var.getNotificationCenter().k(16, Long.valueOf(j5), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                fm8 fm8Var = (fm8) this.d;
                final wp7 wp7Var2 = (wp7) this.e;
                final long j6 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                wp7Var2.S1().l0(j6, z6, false);
                ea7 ea7Var = new ea7((byte) 10);
                final byte b3 = 0;
                ea7Var.b = new Runnable() { // from class: kk8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        boolean z7 = z6;
                        long j7 = j6;
                        wp7 wp7Var3 = wp7Var2;
                        switch (b4) {
                            case 0:
                                wp7Var3.S1().l0(j7, !z7, false);
                                break;
                            default:
                                wp7Var3.S1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                final byte b4 = 1;
                ea7Var.c = new Runnable() { // from class: kk8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        boolean z7 = z6;
                        long j7 = j6;
                        wp7 wp7Var3 = wp7Var2;
                        switch (b42) {
                            case 0:
                                wp7Var3.S1().l0(j7, !z7, false);
                                break;
                            default:
                                wp7Var3.S1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                p51 V = new w51(fm8Var.H0, fm8Var.f0).V(Arrays.asList(tLObject3), !z6 ? an.X2(oo6.a0(null, null, 2131744211, a03.m(10, str3, null))) : an.X2(oo6.a0(null, null, 2131744212, a03.m(10, str3, null))), null, ea7Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                j79 j79Var = (j79) this.d;
                long j7 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                yp3 yp3Var = (yp3) this.h;
                ProfileActivity profileActivity = j79Var.b;
                th2 th2Var = new th2(profileActivity.h1, -j7, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                th2Var.b1 = new i79(j79Var, yp3Var);
                profileActivity.presentFragment(th2Var);
                return;
            case 7:
                hdb hdbVar = (hdb) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j8 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                f75 f75Var = (f75) this.h;
                w88.e(hdbVar.getContext(), hdbVar.a, tL_starGiftUnique, j8, tL_textWithEntities, !z8, hdbVar.K0, new aab(hdbVar, f75Var, b2), f75Var != null ? new w51(f75Var.c, hdbVar.K0) : hdbVar.j(), new bab(hdbVar, f75Var, b2), new cab(hdbVar.D2, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                tfb tfbVar = (tfb) this.d;
                ege egeVar = (ege) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (tfbVar.e) {
                    tfbVar.E(starGift, j9, tL_textWithEntities2, z9, egeVar);
                    return;
                } else {
                    tfb.c("NO_BALANCE");
                    egeVar.a(null);
                    return;
                }
            case 9:
                nob nobVar = (nob) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j10 = this.b;
                ege egeVar2 = (ege) this.f;
                bqd bqdVar = (bqd) this.h;
                if (tL_error4 == null) {
                    egeVar2.a(Boolean.TRUE);
                    return;
                }
                if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                    if (!z10) {
                        egeVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        wp7 w1 = wp7.w1(nobVar.a);
                        w1.I0().a(j10, new p7e((Object) nobVar, (Object) egeVar2, (Object) w1, j10, (byte) 9));
                        return;
                    }
                }
                if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                    e R = LaunchActivity.R();
                    if (z10 && R != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, R.getContext());
                        alertDialog$Builder.a.V = oo6.M0(2131748465, null);
                        alertDialog$Builder.a.X = oo6.M0(2131748466, null);
                        w50.v(null, 2131747396, alertDialog$Builder, null);
                    }
                    egeVar2.a(Boolean.FALSE);
                    return;
                }
                if (!tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                    w51 Y = w51.Y();
                    if (Y != null) {
                        Y.g0(tL_error4, false);
                    }
                    egeVar2.a(Boolean.FALSE);
                    return;
                }
                e R2 = LaunchActivity.R();
                if (z10 && R2 != null) {
                    R2.showDialog(new w09(R2, 14, true));
                }
                egeVar2.a(Boolean.FALSE);
                return;
            case 10:
                h1e h1eVar = (h1e) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j11 = this.b;
                HashSet hashSet = (HashSet) this.e;
                e60 e60Var = (e60) this.h;
                if (tLObject4 != null) {
                    if (!z11) {
                        dv6 dv6Var2 = new dv6();
                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                        while (b < tL_messages_forumTopics.messages.size()) {
                            dv6Var2.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                            b++;
                        }
                        an.h3(new hp1((Object) h1eVar, (Object) tLObject4, j11, (Object) tL_messages_forumTopics, (Object) dv6Var2, (Object) e60Var, (byte) 7));
                        return;
                    }
                    dv6 dv6Var3 = new dv6();
                    slc slcVar = (slc) tLObject4;
                    ArrayList l = ix4.l(slcVar.dialogs);
                    for (int i3 = 0; i3 < slcVar.messages.size(); i3++) {
                        dv6Var3.k(slcVar.messages.get(i3).id, slcVar.messages.get(i3));
                    }
                    an.h3(new i27(h1eVar, slcVar, j11, l, dv6Var3, hashSet, e60Var));
                    return;
                }
                return;
            default:
                z7e z7eVar = (z7e) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j12 = this.b;
                v7e v7eVar = (v7e) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (z7eVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j12));
                    if (arrayList != null) {
                        arrayList.remove(v7eVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j12));
                        }
                    }
                }
                String str5 = z7eVar.getMessagesController().r4.a3.f;
                if ("alternative".equals(str5) || "system".equals(str5)) {
                    String str6 = v7eVar.e;
                    while (i < v7eVar.b.size()) {
                        String str7 = str6;
                        o6e.z0(((TLRPC.TL_textWithEntities) v7eVar.c.get(i)).text, null, str7, new l7e(z7eVar, (bge) v7eVar.d.get(i), z12, ((Integer) v7eVar.b.get(i)).intValue(), str6, j12, (byte) 0));
                        i++;
                        str6 = str7;
                    }
                    return;
                }
                uad uadVar = new uad();
                int i4 = uadVar.flags;
                if (z12) {
                    uadVar.flags = i4 | 2;
                    uadVar.text.addAll(v7eVar.c);
                } else {
                    uadVar.flags = i4 | 1;
                    uadVar.peer = z7eVar.getMessagesController().n1(j12);
                    uadVar.id = v7eVar.b;
                }
                if (z7eVar.x.contains(Long.valueOf(j12))) {
                    uadVar.ref = "news";
                }
                uadVar.to_lang = z7e.F(v7eVar.e);
                int sendRequest = z7eVar.getConnectionsManager().sendRequest(uadVar, new jv0((ii0) z7eVar, (Object) v7eVar, z12, j12, (Object) hashSet2, (byte) 6));
                synchronized (z7eVar) {
                    v7eVar.h = sendRequest;
                }
                return;
        }
    }

    public /* synthetic */ mv0(m12 m12Var, n04 n04Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = m12Var;
        this.e = n04Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public /* synthetic */ mv0(nl5 nl5Var, df[] dfVarArr, boolean z, TLRPC.TL_error tL_error, long j, yed yedVar) {
        this.a = (byte) 2;
        this.d = nl5Var;
        this.f = dfVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = yedVar;
    }

    public /* synthetic */ mv0(cj6 cj6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = cj6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public /* synthetic */ mv0(fm8 fm8Var, wp7 wp7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = fm8Var;
        this.e = wp7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public /* synthetic */ mv0(j79 j79Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, yp3 yp3Var) {
        this.a = (byte) 6;
        this.d = j79Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = yp3Var;
    }

    public /* synthetic */ mv0(rv0 rv0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = rv0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ mv0(h1e h1eVar, TLObject tLObject, boolean z, long j, HashSet hashSet, e60 e60Var) {
        this.a = (byte) 10;
        this.d = h1eVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = e60Var;
    }

    public /* synthetic */ mv0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public /* synthetic */ mv0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
