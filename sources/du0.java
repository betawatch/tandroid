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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ du0(bgb bgbVar, TLRPC.TL_error tL_error, boolean z, long j, xmc xmcVar, yxb yxbVar) {
        this.a = (byte) 9;
        this.d = bgbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = xmcVar;
        this.h = yxbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v6, types: [int] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r5 = 0;
        int i = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                ju0 ju0Var = (ju0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j = this.b;
                ju0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.g0(password);
                    ju0Var.q0(z, j, twoStepVerificationActivity.f0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                xz1 xz1Var = (xz1) this.d;
                xw3 xw3Var = (xw3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j2 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = xz1Var.a;
                if (xw3Var != null) {
                    int selectionEnd = xw3Var.getSelectionEnd();
                    if (selectionEnd < 0) {
                        selectionEnd = 0;
                    }
                    try {
                        try {
                            chatActivityEnterView.H3 = (byte) 2;
                            if (str == null) {
                                str = "😀";
                            }
                            SpannableString spannableString = new SpannableString(str);
                            bn bnVar = document != null ? new bn(document, xw3Var.getPaint().getFontMetricsInt()) : new bn(j2, xw3Var.getPaint().getFontMetricsInt());
                            if (!z2) {
                                bnVar.fromEmojiKeyboard = true;
                            }
                            bnVar.cacheType = qm.f();
                            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                            xw3Var.setText(xw3Var.getText().insert(selectionEnd, spannableString));
                            xw3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            bg4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                uf5 uf5Var = (uf5) this.d;
                de[] deVarArr = (de[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j3 = this.b;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) this.h;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    uf5Var.m1(null, j3, 3);
                    return;
                } else {
                    dk.c0(uf5Var.a, tL_error2, (e) uf5Var.X1.N().getFragmentStack().get(uf5Var.X1.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                uc6 uc6Var = (uc6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j4 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = uc6Var.b;
                uc6Var.c();
                if (!(tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer)) {
                    if (tL_error3 != null) {
                        uc6.d().g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                lj7.s1(i2).k4(tL_contacts_resolvedPeer.users, false);
                lj7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                TLRPC.User X1 = lj7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                if (X1 != null) {
                    t4d t4dVar = new t4d(X1);
                    t4dVar.s = j4;
                    t4dVar.h0 = str2;
                    t4dVar.i0 = z4;
                    t4dVar.g0 = true;
                    uc6Var.v(t4dVar, false);
                    return;
                }
                return;
            case 4:
                lj7 lj7Var = (lj7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                to6 to6Var = (to6) this.f;
                long j5 = this.b;
                hj7 hj7Var = (hj7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    to6Var.l(j5);
                    return;
                }
                SystemClock.elapsedRealtime();
                hj7Var.a = tL_channels_sendAsPeers;
                lj7Var.getNotificationCenter().k(16, Long.valueOf(j5), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                ef8 ef8Var = (ef8) this.d;
                final lj7 lj7Var2 = (lj7) this.e;
                final long j6 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                lj7Var2.O1().l0(j6, z6, false);
                u37 u37Var = new u37((byte) 9, (boolean) r5);
                final byte b2 = 0;
                u37Var.b = new Runnable() { // from class: kd8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        boolean z7 = z6;
                        long j7 = j6;
                        lj7 lj7Var3 = lj7Var2;
                        switch (b3) {
                            case 0:
                                lj7Var3.O1().l0(j7, !z7, false);
                                break;
                            default:
                                lj7Var3.O1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                final byte b3 = 1;
                u37Var.c = new Runnable() { // from class: kd8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        boolean z7 = z6;
                        long j7 = j6;
                        lj7 lj7Var3 = lj7Var2;
                        switch (b32) {
                            case 0:
                                lj7Var3.O1().l0(j7, !z7, false);
                                break;
                            default:
                                lj7Var3.O1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                e41 V = new m41(ef8Var.E0, ef8Var.c0).V(Arrays.asList(tLObject3), !z6 ? bm.V2(hi6.a0(null, null, 2131744318, by2.m(10, str3, null))) : bm.V2(hi6.a0(null, null, 2131744319, by2.m(10, str3, null))), null, u37Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                f09 f09Var = (f09) this.d;
                long j7 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                om3 om3Var = (om3) this.h;
                ProfileActivity profileActivity = f09Var.b;
                xf2 xf2Var = new xf2(profileActivity.e1, -j7, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                xf2Var.Y0 = new e09(f09Var, om3Var);
                profileActivity.presentFragment(xf2Var);
                return;
            case 7:
                s4b s4bVar = (s4b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j8 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                a25 a25Var = (a25) this.h;
                v18.e(s4bVar.getContext(), s4bVar.a, tL_starGiftUnique, j8, tL_textWithEntities, !z8, s4bVar.H0, new n1b(s4bVar, a25Var, b), a25Var != null ? new m41(a25Var.c, s4bVar.H0) : s4bVar.j(), new o1b(s4bVar, a25Var, b), new p1b(s4bVar.A2, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                d7b d7bVar = (d7b) this.d;
                xmc xmcVar = (xmc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (d7bVar.e) {
                    d7bVar.E(starGift, j9, tL_textWithEntities2, z9, xmcVar);
                    return;
                } else {
                    d7b.c("NO_BALANCE");
                    xmcVar.a(null);
                    return;
                }
            case 9:
                bgb bgbVar = (bgb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j10 = this.b;
                xmc xmcVar2 = (xmc) this.f;
                yxb yxbVar = (yxb) this.h;
                if (tL_error4 == null) {
                    xmcVar2.a(Boolean.TRUE);
                    return;
                }
                if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                    if (!z10) {
                        xmcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        lj7 s1 = lj7.s1(bgbVar.a);
                        s1.G0().a(j10, new xec((Object) bgbVar, (Object) xmcVar2, (Object) s1, j10, (byte) 9));
                        return;
                    }
                }
                if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                    e Q = LaunchActivity.Q();
                    if (z10 && Q != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, Q.getContext());
                        alertDialog$Builder.a.S = hi6.M0(2131748544, null);
                        alertDialog$Builder.a.U = hi6.M0(2131748545, null);
                        o40.v(null, 2131747473, alertDialog$Builder, null);
                    }
                    xmcVar2.a(Boolean.FALSE);
                    return;
                }
                if (!tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                    m41 Y = m41.Y();
                    if (Y != null) {
                        Y.g0(tL_error4, false);
                    }
                    xmcVar2.a(Boolean.FALSE);
                    return;
                }
                e Q2 = LaunchActivity.Q();
                if (z10 && Q2 != null) {
                    Q2.showDialog(new rt8(Q2, 14, true));
                }
                xmcVar2.a(Boolean.FALSE);
                return;
            case 10:
                z8c z8cVar = (z8c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j11 = this.b;
                HashSet hashSet = (HashSet) this.e;
                w40 w40Var = (w40) this.h;
                if (tLObject4 != null) {
                    if (!z11) {
                        to6 to6Var2 = new to6();
                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                        while (r5 < tL_messages_forumTopics.messages.size()) {
                            to6Var2.k(tL_messages_forumTopics.messages.get(r5).id, tL_messages_forumTopics.messages.get(r5));
                            r5++;
                        }
                        bm.f3(new vn1((Object) z8cVar, (Object) tLObject4, j11, (Object) tL_messages_forumTopics, (Object) to6Var2, (Object) w40Var, (byte) 7));
                        return;
                    }
                    to6 to6Var3 = new to6();
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                    ArrayList l = os4.l(tL_messages_savedDialogs.dialogs);
                    for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                        to6Var3.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                    }
                    bm.f3(new yv6(z8cVar, tL_messages_savedDialogs, j11, l, to6Var3, hashSet, w40Var));
                    return;
                }
                return;
            default:
                hfc hfcVar = (hfc) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j12 = this.b;
                dfc dfcVar = (dfc) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (hfcVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j12));
                    if (arrayList != null) {
                        arrayList.remove(dfcVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j12));
                        }
                    }
                }
                String str5 = hfcVar.getMessagesController().n4.T2.f;
                if ("alternative".equals(str5) || "system".equals(str5)) {
                    String str6 = dfcVar.e;
                    while (i < dfcVar.b.size()) {
                        String str7 = str6;
                        xdc.y0(((TLRPC.TL_textWithEntities) dfcVar.c.get(i)).text, null, str7, new tec(hfcVar, (umc) dfcVar.d.get(i), z12, ((Integer) dfcVar.b.get(i)).intValue(), str6, j12, (byte) 0));
                        i++;
                        str6 = str7;
                    }
                    return;
                }
                TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                int i4 = tL_messages_translateText.flags;
                if (z12) {
                    tL_messages_translateText.flags = i4 | 2;
                    tL_messages_translateText.text.addAll(dfcVar.c);
                } else {
                    tL_messages_translateText.flags = i4 | 1;
                    tL_messages_translateText.peer = hfcVar.getMessagesController().j1(j12);
                    tL_messages_translateText.id = dfcVar.b;
                }
                tL_messages_translateText.to_lang = hfc.E(dfcVar.e);
                int sendRequest = hfcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new au0((zg0) hfcVar, (Object) dfcVar, z12, j12, (Object) hashSet2, (byte) 6));
                synchronized (hfcVar) {
                    dfcVar.h = sendRequest;
                }
                return;
        }
    }

    public /* synthetic */ du0(xz1 xz1Var, xw3 xw3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = xz1Var;
        this.e = xw3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public /* synthetic */ du0(uf5 uf5Var, de[] deVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = uf5Var;
        this.f = deVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public /* synthetic */ du0(uc6 uc6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = uc6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public /* synthetic */ du0(ef8 ef8Var, lj7 lj7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = ef8Var;
        this.e = lj7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public /* synthetic */ du0(f09 f09Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, om3 om3Var) {
        this.a = (byte) 6;
        this.d = f09Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = om3Var;
    }

    public /* synthetic */ du0(ju0 ju0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = ju0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ du0(z8c z8cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, w40 w40Var) {
        this.a = (byte) 10;
        this.d = z8cVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = w40Var;
    }

    public /* synthetic */ du0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public /* synthetic */ du0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
