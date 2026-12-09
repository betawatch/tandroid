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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ du0(reb rebVar, TLRPC.TL_error tL_error, boolean z, long j, glc glcVar, iwb iwbVar) {
        this.a = (byte) 9;
        this.d = rebVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = glcVar;
        this.h = iwbVar;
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
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    ju0Var.p0(z, j, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                b02 b02Var = (b02) this.d;
                jw3 jw3Var = (jw3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j2 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = b02Var.a;
                if (jw3Var != null) {
                    int selectionEnd = jw3Var.getSelectionEnd();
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
                            bn bnVar = document != null ? new bn(document, jw3Var.getPaint().getFontMetricsInt()) : new bn(j2, jw3Var.getPaint().getFontMetricsInt());
                            if (!z2) {
                                bnVar.fromEmojiKeyboard = true;
                            }
                            bnVar.cacheType = qm.f();
                            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                            jw3Var.setText(jw3Var.getText().insert(selectionEnd, spannableString));
                            jw3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            mf4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                xe5 xe5Var = (xe5) this.d;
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
                    xe5Var.m1(null, j3, 3);
                    return;
                } else {
                    dk.c0(xe5Var.a, tL_error2, (e) xe5Var.X1.N().getFragmentStack().get(xe5Var.X1.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                xb6 xb6Var = (xb6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j4 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = xb6Var.b;
                xb6Var.c();
                if (!(tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer)) {
                    if (tL_error3 != null) {
                        xb6.d().g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                xi7.s1(i2).k4(tL_contacts_resolvedPeer.users, false);
                xi7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                if (X1 != null) {
                    a3d a3dVar = new a3d(X1);
                    a3dVar.s = j4;
                    a3dVar.h0 = str2;
                    a3dVar.i0 = z4;
                    a3dVar.g0 = true;
                    xb6Var.u(a3dVar, false);
                    return;
                }
                return;
            case 4:
                xi7 xi7Var = (xi7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                wn6 wn6Var = (wn6) this.f;
                long j5 = this.b;
                ti7 ti7Var = (ti7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    wn6Var.l(j5);
                    return;
                }
                SystemClock.elapsedRealtime();
                ti7Var.a = tL_channels_sendAsPeers;
                xi7Var.getNotificationCenter().k(16, Long.valueOf(j5), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                ie8 ie8Var = (ie8) this.d;
                final xi7 xi7Var2 = (xi7) this.e;
                final long j6 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                xi7Var2.O1().l0(j6, z6, false);
                i37 i37Var = new i37((byte) 9, (boolean) r5);
                final byte b2 = 0;
                i37Var.b = new Runnable() { // from class: oc8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        boolean z7 = z6;
                        long j7 = j6;
                        xi7 xi7Var3 = xi7Var2;
                        switch (b3) {
                            case 0:
                                xi7Var3.O1().l0(j7, !z7, false);
                                break;
                            default:
                                xi7Var3.O1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                final byte b3 = 1;
                i37Var.c = new Runnable() { // from class: oc8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        boolean z7 = z6;
                        long j7 = j6;
                        xi7 xi7Var3 = xi7Var2;
                        switch (b32) {
                            case 0:
                                xi7Var3.O1().l0(j7, !z7, false);
                                break;
                            default:
                                xi7Var3.O1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                e41 V = new m41(ie8Var.D0, ie8Var.b0).V(Arrays.asList(tLObject3), !z6 ? bm.V2(kh6.a0(null, null, 2131744348, sx2.m(10, str3, null))) : bm.V2(kh6.a0(null, null, 2131744349, sx2.m(10, str3, null))), null, i37Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                iz8 iz8Var = (iz8) this.d;
                long j7 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                bm3 bm3Var = (bm3) this.h;
                ProfileActivity profileActivity = iz8Var.b;
                pf2 pf2Var = new pf2(profileActivity.e1, -j7, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                pf2Var.Y0 = new hz8(iz8Var, bm3Var);
                profileActivity.presentFragment(pf2Var);
                return;
            case 7:
                h3b h3bVar = (h3b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j8 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                j15 j15Var = (j15) this.h;
                b18.e(h3bVar.getContext(), h3bVar.a, tL_starGiftUnique, j8, tL_textWithEntities, !z8, h3bVar.H0, new g0b(h3bVar, j15Var, b), j15Var != null ? new m41(j15Var.c, h3bVar.H0) : h3bVar.j(), new h0b(h3bVar, j15Var, b), new i0b(h3bVar.x2, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                s5b s5bVar = (s5b) this.d;
                glc glcVar = (glc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (s5bVar.e) {
                    s5bVar.E(starGift, j9, tL_textWithEntities2, z9, glcVar);
                    return;
                } else {
                    s5b.c("NO_BALANCE");
                    glcVar.a(null);
                    return;
                }
            case 9:
                reb rebVar = (reb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j10 = this.b;
                glc glcVar2 = (glc) this.f;
                iwb iwbVar = (iwb) this.h;
                if (tL_error4 == null) {
                    glcVar2.a(Boolean.TRUE);
                    return;
                }
                if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                    if (!z10) {
                        glcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        xi7 s1 = xi7.s1(rebVar.a);
                        s1.G0().a(j10, new ddc((Object) rebVar, (Object) glcVar2, (Object) s1, j10, (byte) 9));
                        return;
                    }
                }
                if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                    e Q = LaunchActivity.Q();
                    if (z10 && Q != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, Q.getContext());
                        alertDialog$Builder.a.S = kh6.M0(2131748561, null);
                        alertDialog$Builder.a.U = kh6.M0(2131748562, null);
                        k10.u(null, 2131747497, alertDialog$Builder, null);
                    }
                    glcVar2.a(Boolean.FALSE);
                    return;
                }
                if (!tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                    m41 Y = m41.Y();
                    if (Y != null) {
                        Y.g0(tL_error4, false);
                    }
                    glcVar2.a(Boolean.FALSE);
                    return;
                }
                e Q2 = LaunchActivity.Q();
                if (z10 && Q2 != null) {
                    Q2.showDialog(new ys8(Q2, 14, true));
                }
                glcVar2.a(Boolean.FALSE);
                return;
            case 10:
                f7c f7cVar = (f7c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j11 = this.b;
                HashSet hashSet = (HashSet) this.e;
                v40 v40Var = (v40) this.h;
                if (tLObject4 != null) {
                    if (!z11) {
                        wn6 wn6Var2 = new wn6();
                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                        while (r5 < tL_messages_forumTopics.messages.size()) {
                            wn6Var2.k(tL_messages_forumTopics.messages.get(r5).id, tL_messages_forumTopics.messages.get(r5));
                            r5++;
                        }
                        bm.f3(new zn1((Object) f7cVar, (Object) tLObject4, j11, (Object) tL_messages_forumTopics, (Object) wn6Var2, (Object) v40Var, (byte) 7));
                        return;
                    }
                    wn6 wn6Var3 = new wn6();
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                    ArrayList m = bs4.m(tL_messages_savedDialogs.dialogs);
                    for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                        wn6Var3.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                    }
                    bm.f3(new mv6(f7cVar, tL_messages_savedDialogs, j11, m, wn6Var3, hashSet, v40Var));
                    return;
                }
                return;
            default:
                ndc ndcVar = (ndc) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j12 = this.b;
                jdc jdcVar = (jdc) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (ndcVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j12));
                    if (arrayList != null) {
                        arrayList.remove(jdcVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j12));
                        }
                    }
                }
                String str5 = ndcVar.getMessagesController().n4.V2.f;
                if ("alternative".equals(str5) || "system".equals(str5)) {
                    String str6 = jdcVar.e;
                    while (i < jdcVar.b.size()) {
                        String str7 = str6;
                        dcc.y0(((TLRPC.TL_textWithEntities) jdcVar.c.get(i)).text, null, str7, new zcc(ndcVar, (dlc) jdcVar.d.get(i), z12, ((Integer) jdcVar.b.get(i)).intValue(), str6, j12, (byte) 0));
                        i++;
                        str6 = str7;
                    }
                    return;
                }
                TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                int i4 = tL_messages_translateText.flags;
                if (z12) {
                    tL_messages_translateText.flags = i4 | 2;
                    tL_messages_translateText.text.addAll(jdcVar.c);
                } else {
                    tL_messages_translateText.flags = i4 | 1;
                    tL_messages_translateText.peer = ndcVar.getMessagesController().j1(j12);
                    tL_messages_translateText.id = jdcVar.b;
                }
                tL_messages_translateText.to_lang = ndc.E(jdcVar.e);
                int sendRequest = ndcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new au0((zg0) ndcVar, (Object) jdcVar, z12, j12, (Object) hashSet2, (byte) 6));
                synchronized (ndcVar) {
                    jdcVar.h = sendRequest;
                }
                return;
        }
    }

    public /* synthetic */ du0(b02 b02Var, jw3 jw3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = b02Var;
        this.e = jw3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public /* synthetic */ du0(xe5 xe5Var, de[] deVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = xe5Var;
        this.f = deVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public /* synthetic */ du0(xb6 xb6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = xb6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public /* synthetic */ du0(ie8 ie8Var, xi7 xi7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = ie8Var;
        this.e = xi7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public /* synthetic */ du0(iz8 iz8Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, bm3 bm3Var) {
        this.a = (byte) 6;
        this.d = iz8Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = bm3Var;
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

    public /* synthetic */ du0(f7c f7cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, v40 v40Var) {
        this.a = (byte) 10;
        this.d = f7cVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = v40Var;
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
