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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ st0(wbb wbbVar, TLRPC.TL_error tL_error, boolean z, long j, pic picVar, rtb rtbVar) {
        this.a = (byte) 9;
        this.d = wbbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = picVar;
        this.h = rtbVar;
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
                yt0 yt0Var = (yt0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j = this.b;
                yt0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    yt0Var.p0(z, j, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                sz1 sz1Var = (sz1) this.d;
                zv3 zv3Var = (zv3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j2 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = sz1Var.a;
                if (zv3Var != null) {
                    int selectionEnd = zv3Var.getSelectionEnd();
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
                            om omVar = document != null ? new om(document, zv3Var.getPaint().getFontMetricsInt()) : new om(j2, zv3Var.getPaint().getFontMetricsInt());
                            if (!z2) {
                                omVar.fromEmojiKeyboard = true;
                            }
                            omVar.cacheType = dm.f();
                            spannableString.setSpan(omVar, 0, spannableString.length(), 33);
                            zv3Var.setText(zv3Var.getText().insert(selectionEnd, spannableString));
                            zv3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            ue4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                dd5 dd5Var = (dd5) this.d;
                pd[] pdVarArr = (pd[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j3 = this.b;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) this.h;
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                pdVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    dd5Var.m1(null, j3, 3);
                    return;
                } else {
                    qj.c0(dd5Var.a, tL_error2, (e) dd5Var.X1.N().getFragmentStack().get(dd5Var.X1.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                ba6 ba6Var = (ba6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j4 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = ba6Var.b;
                ba6Var.c();
                if (!(tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer)) {
                    if (tL_error3 != null) {
                        ba6.d().g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                yg7.s1(i2).i4(tL_contacts_resolvedPeer.users, false);
                yg7.s1(i2).b4(tL_contacts_resolvedPeer.chats, false);
                TLRPC.User X1 = yg7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                if (X1 != null) {
                    j0d j0dVar = new j0d(X1);
                    j0dVar.s = j4;
                    j0dVar.h0 = str2;
                    j0dVar.i0 = z4;
                    j0dVar.g0 = true;
                    ba6Var.u(j0dVar, false);
                    return;
                }
                return;
            case 4:
                yg7 yg7Var = (yg7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                zl6 zl6Var = (zl6) this.f;
                long j5 = this.b;
                ug7 ug7Var = (ug7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    zl6Var.l(j5);
                    return;
                }
                SystemClock.elapsedRealtime();
                ug7Var.a = tL_channels_sendAsPeers;
                yg7Var.getNotificationCenter().k(16, Long.valueOf(j5), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                nb8 nb8Var = (nb8) this.d;
                final yg7 yg7Var2 = (yg7) this.e;
                final long j6 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                yg7Var2.O1().l0(j6, z6, false);
                m17 m17Var = new m17((byte) 10, (boolean) r5);
                final byte b2 = 0;
                m17Var.b = new Runnable() { // from class: s98
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        boolean z7 = z6;
                        long j7 = j6;
                        yg7 yg7Var3 = yg7Var2;
                        switch (b3) {
                            case 0:
                                yg7Var3.O1().l0(j7, !z7, false);
                                break;
                            default:
                                yg7Var3.O1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                final byte b3 = 1;
                m17Var.c = new Runnable() { // from class: s98
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        boolean z7 = z6;
                        long j7 = j6;
                        yg7 yg7Var3 = yg7Var2;
                        switch (b32) {
                            case 0:
                                yg7Var3.O1().l0(j7, !z7, false);
                                break;
                            default:
                                yg7Var3.O1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                t31 V = new b41(nb8Var.X0, nb8Var.v0).V(Arrays.asList(tLObject3), !z6 ? ol.T2(of6.a0(null, null, 2131744401, ix2.m(10, str3, null))) : ol.T2(of6.a0(null, null, 2131744402, ix2.m(10, str3, null))), null, m17Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                lw8 lw8Var = (lw8) this.d;
                long j7 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                rl3 rl3Var = (rl3) this.h;
                ProfileActivity profileActivity = lw8Var.b;
                gf2 gf2Var = new gf2(profileActivity.e1, -j7, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                gf2Var.Y0 = new kw8(lw8Var, rl3Var);
                profileActivity.presentFragment(gf2Var);
                return;
            case 7:
                p0b p0bVar = (p0b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j8 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                pz4 pz4Var = (pz4) this.h;
                fy7.e(p0bVar.getContext(), p0bVar.a, tL_starGiftUnique, j8, tL_textWithEntities, !z8, p0bVar.H0, new mxa(p0bVar, pz4Var, b), pz4Var != null ? new b41(pz4Var.c, p0bVar.H0) : p0bVar.j(), new nxa(p0bVar, pz4Var, b), new oxa(p0bVar.x2, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                b3b b3bVar = (b3b) this.d;
                pic picVar = (pic) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (b3bVar.e) {
                    b3bVar.E(starGift, j9, tL_textWithEntities2, z9, picVar);
                    return;
                } else {
                    b3b.c("NO_BALANCE");
                    picVar.a(null);
                    return;
                }
            case 9:
                wbb wbbVar = (wbb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j10 = this.b;
                pic picVar2 = (pic) this.f;
                rtb rtbVar = (rtb) this.h;
                if (tL_error4 == null) {
                    picVar2.a(Boolean.TRUE);
                    return;
                }
                if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                    if (!z10) {
                        picVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        yg7 s1 = yg7.s1(wbbVar.a);
                        s1.G0().a(j10, new pac((Object) wbbVar, (Object) picVar2, (Object) s1, j10, (byte) 9));
                        return;
                    }
                }
                if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                    e Q = LaunchActivity.Q();
                    if (z10 && Q != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, Q.getContext());
                        alertDialog$Builder.a.S = of6.M0(2131748569, null);
                        alertDialog$Builder.a.U = of6.M0(2131748570, null);
                        z00.u(null, 2131747545, alertDialog$Builder, null);
                    }
                    picVar2.a(Boolean.FALSE);
                    return;
                }
                if (!tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                    b41 Y = b41.Y();
                    if (Y != null) {
                        Y.g0(tL_error4, false);
                    }
                    picVar2.a(Boolean.FALSE);
                    return;
                }
                e Q2 = LaunchActivity.Q();
                if (z10 && Q2 != null) {
                    Q2.showDialog(new cq8(Q2, 14, true));
                }
                picVar2.a(Boolean.FALSE);
                return;
            case 10:
                p4c p4cVar = (p4c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j11 = this.b;
                HashSet hashSet = (HashSet) this.e;
                k40 k40Var = (k40) this.h;
                if (tLObject4 != null) {
                    if (!z11) {
                        zl6 zl6Var2 = new zl6();
                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                        while (r5 < tL_messages_forumTopics.messages.size()) {
                            zl6Var2.k(tL_messages_forumTopics.messages.get(r5).id, tL_messages_forumTopics.messages.get(r5));
                            r5++;
                        }
                        ol.d3(new on1((Object) p4cVar, (Object) tLObject4, j11, (Object) tL_messages_forumTopics, (Object) zl6Var2, (Object) k40Var, (byte) 7));
                        return;
                    }
                    zl6 zl6Var3 = new zl6();
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                    ArrayList m = jr4.m(tL_messages_savedDialogs.dialogs);
                    for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                        zl6Var3.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                    }
                    ol.d3(new pt6(p4cVar, tL_messages_savedDialogs, j11, m, zl6Var3, hashSet, k40Var));
                    return;
                }
                return;
            default:
                yac yacVar = (yac) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j12 = this.b;
                uac uacVar = (uac) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (yacVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j12));
                    if (arrayList != null) {
                        arrayList.remove(uacVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j12));
                        }
                    }
                }
                String str5 = yacVar.getMessagesController().l4.U2.f;
                if ("alternative".equals(str5) || "system".equals(str5)) {
                    String str6 = uacVar.e;
                    while (i < uacVar.b.size()) {
                        String str7 = str6;
                        o9c.y0(((TLRPC.TL_textWithEntities) uacVar.c.get(i)).text, null, str7, new lac(yacVar, (mic) uacVar.d.get(i), z12, ((Integer) uacVar.b.get(i)).intValue(), str6, j12, (byte) 0));
                        i++;
                        str6 = str7;
                    }
                    return;
                }
                TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                int i4 = tL_messages_translateText.flags;
                if (z12) {
                    tL_messages_translateText.flags = i4 | 2;
                    tL_messages_translateText.text.addAll(uacVar.c);
                } else {
                    tL_messages_translateText.flags = i4 | 1;
                    tL_messages_translateText.peer = yacVar.getMessagesController().j1(j12);
                    tL_messages_translateText.id = uacVar.b;
                }
                tL_messages_translateText.to_lang = yac.D(uacVar.e);
                int sendRequest = yacVar.getConnectionsManager().sendRequest(tL_messages_translateText, new pt0((og0) yacVar, (Object) uacVar, z12, j12, (Object) hashSet2, (byte) 6));
                synchronized (yacVar) {
                    uacVar.h = sendRequest;
                }
                return;
        }
    }

    public /* synthetic */ st0(sz1 sz1Var, zv3 zv3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = sz1Var;
        this.e = zv3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public /* synthetic */ st0(dd5 dd5Var, pd[] pdVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = dd5Var;
        this.f = pdVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public /* synthetic */ st0(ba6 ba6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = ba6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public /* synthetic */ st0(nb8 nb8Var, yg7 yg7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = nb8Var;
        this.e = yg7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public /* synthetic */ st0(lw8 lw8Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, rl3 rl3Var) {
        this.a = (byte) 6;
        this.d = lw8Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = rl3Var;
    }

    public /* synthetic */ st0(yt0 yt0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = yt0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ st0(p4c p4cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, k40 k40Var) {
        this.a = (byte) 10;
        this.d = p4cVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = k40Var;
    }

    public /* synthetic */ st0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public /* synthetic */ st0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
