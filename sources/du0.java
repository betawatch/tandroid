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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ du0(egb egbVar, TLRPC.TL_error tL_error, boolean z, long j, cnc cncVar, cyb cybVar) {
        this.a = (byte) 9;
        this.d = egbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = cncVar;
        this.h = cybVar;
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
                yw3 yw3Var = (yw3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j2 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = xz1Var.a;
                if (yw3Var != null) {
                    int selectionEnd = yw3Var.getSelectionEnd();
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
                            bn bnVar = document != null ? new bn(document, yw3Var.getPaint().getFontMetricsInt()) : new bn(j2, yw3Var.getPaint().getFontMetricsInt());
                            if (!z2) {
                                bnVar.fromEmojiKeyboard = true;
                            }
                            bnVar.cacheType = qm.f();
                            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                            yw3Var.setText(yw3Var.getText().insert(selectionEnd, spannableString));
                            yw3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                xf5 xf5Var = (xf5) this.d;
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
                    xf5Var.m1(null, j3, 3);
                    return;
                } else {
                    dk.c0(xf5Var.a, tL_error2, (e) xf5Var.X1.N().getFragmentStack().get(xf5Var.X1.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                xc6 xc6Var = (xc6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j4 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = xc6Var.b;
                xc6Var.c();
                if (!(tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer)) {
                    if (tL_error3 != null) {
                        xc6.d().g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                oj7.s1(i2).k4(tL_contacts_resolvedPeer.users, false);
                oj7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                if (X1 != null) {
                    x4d x4dVar = new x4d(X1);
                    x4dVar.s = j4;
                    x4dVar.h0 = str2;
                    x4dVar.i0 = z4;
                    x4dVar.g0 = true;
                    xc6Var.v(x4dVar, false);
                    return;
                }
                return;
            case 4:
                oj7 oj7Var = (oj7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                wo6 wo6Var = (wo6) this.f;
                long j5 = this.b;
                kj7 kj7Var = (kj7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    wo6Var.l(j5);
                    return;
                }
                SystemClock.elapsedRealtime();
                kj7Var.a = tL_channels_sendAsPeers;
                oj7Var.getNotificationCenter().k(16, Long.valueOf(j5), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                hf8 hf8Var = (hf8) this.d;
                final oj7 oj7Var2 = (oj7) this.e;
                final long j6 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                oj7Var2.O1().l0(j6, z6, false);
                x37 x37Var = new x37((byte) 9, (boolean) r5);
                final byte b2 = 0;
                x37Var.b = new Runnable() { // from class: nd8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        boolean z7 = z6;
                        long j7 = j6;
                        oj7 oj7Var3 = oj7Var2;
                        switch (b3) {
                            case 0:
                                oj7Var3.O1().l0(j7, !z7, false);
                                break;
                            default:
                                oj7Var3.O1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                final byte b3 = 1;
                x37Var.c = new Runnable() { // from class: nd8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        boolean z7 = z6;
                        long j7 = j6;
                        oj7 oj7Var3 = oj7Var2;
                        switch (b32) {
                            case 0:
                                oj7Var3.O1().l0(j7, !z7, false);
                                break;
                            default:
                                oj7Var3.O1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                e41 V = new m41(hf8Var.E0, hf8Var.c0).V(Arrays.asList(tLObject3), !z6 ? bm.V2(ki6.a0(null, null, 2131744318, by2.m(10, str3, null))) : bm.V2(ki6.a0(null, null, 2131744319, by2.m(10, str3, null))), null, x37Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                i09 i09Var = (i09) this.d;
                long j7 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                om3 om3Var = (om3) this.h;
                ProfileActivity profileActivity = i09Var.b;
                xf2 xf2Var = new xf2(profileActivity.e1, -j7, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                xf2Var.Y0 = new h09(i09Var, om3Var);
                profileActivity.presentFragment(xf2Var);
                return;
            case 7:
                v4b v4bVar = (v4b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j8 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                d25 d25Var = (d25) this.h;
                y18.e(v4bVar.getContext(), v4bVar.a, tL_starGiftUnique, j8, tL_textWithEntities, !z8, v4bVar.H0, new q1b(v4bVar, d25Var, b), d25Var != null ? new m41(d25Var.c, v4bVar.H0) : v4bVar.j(), new r1b(v4bVar, d25Var, b), new s1b(v4bVar.A2, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                g7b g7bVar = (g7b) this.d;
                cnc cncVar = (cnc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (g7bVar.e) {
                    g7bVar.E(starGift, j9, tL_textWithEntities2, z9, cncVar);
                    return;
                } else {
                    g7b.c("NO_BALANCE");
                    cncVar.a(null);
                    return;
                }
            case 9:
                egb egbVar = (egb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j10 = this.b;
                cnc cncVar2 = (cnc) this.f;
                cyb cybVar = (cyb) this.h;
                if (tL_error4 == null) {
                    cncVar2.a(Boolean.TRUE);
                    return;
                }
                if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                    if (!z10) {
                        cncVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        oj7 s1 = oj7.s1(egbVar.a);
                        s1.G0().a(j10, new bfc((Object) egbVar, (Object) cncVar2, (Object) s1, j10, (byte) 9));
                        return;
                    }
                }
                if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                    e Q = LaunchActivity.Q();
                    if (z10 && Q != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, Q.getContext());
                        alertDialog$Builder.a.S = ki6.M0(2131748544, null);
                        alertDialog$Builder.a.U = ki6.M0(2131748545, null);
                        o40.v(null, 2131747473, alertDialog$Builder, null);
                    }
                    cncVar2.a(Boolean.FALSE);
                    return;
                }
                if (!tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                    m41 Y = m41.Y();
                    if (Y != null) {
                        Y.g0(tL_error4, false);
                    }
                    cncVar2.a(Boolean.FALSE);
                    return;
                }
                e Q2 = LaunchActivity.Q();
                if (z10 && Q2 != null) {
                    Q2.showDialog(new ut8(Q2, 14, true));
                }
                cncVar2.a(Boolean.FALSE);
                return;
            case 10:
                d9c d9cVar = (d9c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j11 = this.b;
                HashSet hashSet = (HashSet) this.e;
                w40 w40Var = (w40) this.h;
                if (tLObject4 != null) {
                    if (!z11) {
                        wo6 wo6Var2 = new wo6();
                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                        while (r5 < tL_messages_forumTopics.messages.size()) {
                            wo6Var2.k(tL_messages_forumTopics.messages.get(r5).id, tL_messages_forumTopics.messages.get(r5));
                            r5++;
                        }
                        bm.f3(new vn1((Object) d9cVar, (Object) tLObject4, j11, (Object) tL_messages_forumTopics, (Object) wo6Var2, (Object) w40Var, (byte) 7));
                        return;
                    }
                    wo6 wo6Var3 = new wo6();
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                    ArrayList l = ps4.l(tL_messages_savedDialogs.dialogs);
                    for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                        wo6Var3.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                    }
                    bm.f3(new bw6(d9cVar, tL_messages_savedDialogs, j11, l, wo6Var3, hashSet, w40Var));
                    return;
                }
                return;
            default:
                lfc lfcVar = (lfc) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j12 = this.b;
                hfc hfcVar = (hfc) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (lfcVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j12));
                    if (arrayList != null) {
                        arrayList.remove(hfcVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j12));
                        }
                    }
                }
                String str5 = lfcVar.getMessagesController().n4.T2.f;
                if ("alternative".equals(str5) || "system".equals(str5)) {
                    String str6 = hfcVar.e;
                    while (i < hfcVar.b.size()) {
                        String str7 = str6;
                        bec.y0(((TLRPC.TL_textWithEntities) hfcVar.c.get(i)).text, null, str7, new xec(lfcVar, (zmc) hfcVar.d.get(i), z12, ((Integer) hfcVar.b.get(i)).intValue(), str6, j12, (byte) 0));
                        i++;
                        str6 = str7;
                    }
                    return;
                }
                TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                int i4 = tL_messages_translateText.flags;
                if (z12) {
                    tL_messages_translateText.flags = i4 | 2;
                    tL_messages_translateText.text.addAll(hfcVar.c);
                } else {
                    tL_messages_translateText.flags = i4 | 1;
                    tL_messages_translateText.peer = lfcVar.getMessagesController().j1(j12);
                    tL_messages_translateText.id = hfcVar.b;
                }
                tL_messages_translateText.to_lang = lfc.E(hfcVar.e);
                int sendRequest = lfcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new au0((zg0) lfcVar, (Object) hfcVar, z12, j12, (Object) hashSet2, (byte) 6));
                synchronized (lfcVar) {
                    hfcVar.h = sendRequest;
                }
                return;
        }
    }

    public /* synthetic */ du0(xz1 xz1Var, yw3 yw3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = xz1Var;
        this.e = yw3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public /* synthetic */ du0(xf5 xf5Var, de[] deVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = xf5Var;
        this.f = deVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public /* synthetic */ du0(xc6 xc6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = xc6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public /* synthetic */ du0(hf8 hf8Var, oj7 oj7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = hf8Var;
        this.e = oj7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public /* synthetic */ du0(i09 i09Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, om3 om3Var) {
        this.a = (byte) 6;
        this.d = i09Var;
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

    public /* synthetic */ du0(d9c d9cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, w40 w40Var) {
        this.a = (byte) 10;
        this.d = d9cVar;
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
