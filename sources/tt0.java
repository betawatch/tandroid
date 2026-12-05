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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ tt0(mdb mdbVar, TLRPC.TL_error tL_error, boolean z, long j, fkc fkcVar, hvb hvbVar) {
        this.a = (byte) 9;
        this.d = mdbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = fkcVar;
        this.h = hvbVar;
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
                zt0 zt0Var = (zt0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j = this.b;
                zt0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    zt0Var.p0(z, j, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                sz1 sz1Var = (sz1) this.d;
                bw3 bw3Var = (bw3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j2 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = sz1Var.a;
                if (bw3Var != null) {
                    int selectionEnd = bw3Var.getSelectionEnd();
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
                            pm pmVar = document != null ? new pm(document, bw3Var.getPaint().getFontMetricsInt()) : new pm(j2, bw3Var.getPaint().getFontMetricsInt());
                            if (!z2) {
                                pmVar.fromEmojiKeyboard = true;
                            }
                            pmVar.cacheType = em.f();
                            spannableString.setSpan(pmVar, 0, spannableString.length(), 33);
                            bw3Var.setText(bw3Var.getText().insert(selectionEnd, spannableString));
                            bw3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                nd5 nd5Var = (nd5) this.d;
                qd[] qdVarArr = (qd[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j3 = this.b;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) this.h;
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                qdVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    nd5Var.m1(null, j3, 3);
                    return;
                } else {
                    rj.c0(nd5Var.a, tL_error2, (e) nd5Var.X1.N().getFragmentStack().get(nd5Var.X1.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                na6 na6Var = (na6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j4 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = na6Var.b;
                na6Var.c();
                if (!(tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer)) {
                    if (tL_error3 != null) {
                        na6.d().g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                kh7.s1(i2).k4(tL_contacts_resolvedPeer.users, false);
                kh7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                if (X1 != null) {
                    x1d x1dVar = new x1d(X1);
                    x1dVar.s = j4;
                    x1dVar.h0 = str2;
                    x1dVar.i0 = z4;
                    x1dVar.g0 = true;
                    na6Var.u(x1dVar, false);
                    return;
                }
                return;
            case 4:
                kh7 kh7Var = (kh7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                lm6 lm6Var = (lm6) this.f;
                long j5 = this.b;
                gh7 gh7Var = (gh7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    lm6Var.l(j5);
                    return;
                }
                SystemClock.elapsedRealtime();
                gh7Var.a = tL_channels_sendAsPeers;
                kh7Var.getNotificationCenter().k(16, Long.valueOf(j5), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                wc8 wc8Var = (wc8) this.d;
                final kh7 kh7Var2 = (kh7) this.e;
                final long j6 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                kh7Var2.O1().l0(j6, z6, false);
                y17 y17Var = new y17((byte) 10, (boolean) r5);
                final byte b2 = 0;
                y17Var.b = new Runnable() { // from class: cb8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        boolean z7 = z6;
                        long j7 = j6;
                        kh7 kh7Var3 = kh7Var2;
                        switch (b3) {
                            case 0:
                                kh7Var3.O1().l0(j7, !z7, false);
                                break;
                            default:
                                kh7Var3.O1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                final byte b3 = 1;
                y17Var.c = new Runnable() { // from class: cb8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        boolean z7 = z6;
                        long j7 = j6;
                        kh7 kh7Var3 = kh7Var2;
                        switch (b32) {
                            case 0:
                                kh7Var3.O1().l0(j7, !z7, false);
                                break;
                            default:
                                kh7Var3.O1().l0(j7, z7, true);
                                break;
                        }
                    }
                };
                u31 V = new c41(wc8Var.X0, wc8Var.v0).V(Arrays.asList(tLObject3), !z6 ? pl.U2(ag6.a0(null, null, 2131744356, ix2.m(10, str3, null))) : pl.U2(ag6.a0(null, null, 2131744357, ix2.m(10, str3, null))), null, y17Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                sx8 sx8Var = (sx8) this.d;
                long j7 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                rl3 rl3Var = (rl3) this.h;
                ProfileActivity profileActivity = sx8Var.b;
                gf2 gf2Var = new gf2(profileActivity.e1, -j7, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                gf2Var.Y0 = new rx8(sx8Var, rl3Var);
                profileActivity.presentFragment(gf2Var);
                return;
            case 7:
                d2b d2bVar = (d2b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j8 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                zz4 zz4Var = (zz4) this.h;
                pz7.e(d2bVar.getContext(), d2bVar.a, tL_starGiftUnique, j8, tL_textWithEntities, !z8, d2bVar.H0, new bza(d2bVar, zz4Var, b), zz4Var != null ? new c41(zz4Var.c, d2bVar.H0) : d2bVar.j(), new cza(d2bVar, zz4Var, b), new dza(d2bVar.x2, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                o4b o4bVar = (o4b) this.d;
                fkc fkcVar = (fkc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (o4bVar.e) {
                    o4bVar.E(starGift, j9, tL_textWithEntities2, z9, fkcVar);
                    return;
                } else {
                    o4b.c("NO_BALANCE");
                    fkcVar.a(null);
                    return;
                }
            case 9:
                mdb mdbVar = (mdb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j10 = this.b;
                fkc fkcVar2 = (fkc) this.f;
                hvb hvbVar = (hvb) this.h;
                if (tL_error4 == null) {
                    fkcVar2.a(Boolean.TRUE);
                    return;
                }
                if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                    if (!z10) {
                        fkcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        kh7 s1 = kh7.s1(mdbVar.a);
                        s1.G0().a(j10, new dcc((Object) mdbVar, (Object) fkcVar2, (Object) s1, j10, (byte) 9));
                        return;
                    }
                }
                if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                    e Q = LaunchActivity.Q();
                    if (z10 && Q != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, Q.getContext());
                        alertDialog$Builder.a.S = ag6.M0(2131748569, null);
                        alertDialog$Builder.a.U = ag6.M0(2131748570, null);
                        a10.u(null, 2131747505, alertDialog$Builder, null);
                    }
                    fkcVar2.a(Boolean.FALSE);
                    return;
                }
                if (!tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                    c41 Y = c41.Y();
                    if (Y != null) {
                        Y.g0(tL_error4, false);
                    }
                    fkcVar2.a(Boolean.FALSE);
                    return;
                }
                e Q2 = LaunchActivity.Q();
                if (z10 && Q2 != null) {
                    Q2.showDialog(new mr8(Q2, 14, true));
                }
                fkcVar2.a(Boolean.FALSE);
                return;
            case 10:
                e6c e6cVar = (e6c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j11 = this.b;
                HashSet hashSet = (HashSet) this.e;
                l40 l40Var = (l40) this.h;
                if (tLObject4 != null) {
                    if (!z11) {
                        lm6 lm6Var2 = new lm6();
                        TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                        while (r5 < tL_messages_forumTopics.messages.size()) {
                            lm6Var2.k(tL_messages_forumTopics.messages.get(r5).id, tL_messages_forumTopics.messages.get(r5));
                            r5++;
                        }
                        pl.e3(new on1((Object) e6cVar, (Object) tLObject4, j11, (Object) tL_messages_forumTopics, (Object) lm6Var2, (Object) l40Var, (byte) 7));
                        return;
                    }
                    lm6 lm6Var3 = new lm6();
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                    ArrayList m = tr4.m(tL_messages_savedDialogs.dialogs);
                    for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                        lm6Var3.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                    }
                    pl.e3(new bu6(e6cVar, tL_messages_savedDialogs, j11, m, lm6Var3, hashSet, l40Var));
                    return;
                }
                return;
            default:
                ncc nccVar = (ncc) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j12 = this.b;
                jcc jccVar = (jcc) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (nccVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j12));
                    if (arrayList != null) {
                        arrayList.remove(jccVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j12));
                        }
                    }
                }
                String str5 = nccVar.getMessagesController().n4.V2.f;
                if ("alternative".equals(str5) || "system".equals(str5)) {
                    String str6 = jccVar.e;
                    while (i < jccVar.b.size()) {
                        String str7 = str6;
                        dbc.y0(((TLRPC.TL_textWithEntities) jccVar.c.get(i)).text, null, str7, new zbc(nccVar, (ckc) jccVar.d.get(i), z12, ((Integer) jccVar.b.get(i)).intValue(), str6, j12, (byte) 0));
                        i++;
                        str6 = str7;
                    }
                    return;
                }
                TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                int i4 = tL_messages_translateText.flags;
                if (z12) {
                    tL_messages_translateText.flags = i4 | 2;
                    tL_messages_translateText.text.addAll(jccVar.c);
                } else {
                    tL_messages_translateText.flags = i4 | 1;
                    tL_messages_translateText.peer = nccVar.getMessagesController().j1(j12);
                    tL_messages_translateText.id = jccVar.b;
                }
                tL_messages_translateText.to_lang = ncc.E(jccVar.e);
                int sendRequest = nccVar.getConnectionsManager().sendRequest(tL_messages_translateText, new qt0((pg0) nccVar, (Object) jccVar, z12, j12, (Object) hashSet2, (byte) 6));
                synchronized (nccVar) {
                    jccVar.h = sendRequest;
                }
                return;
        }
    }

    public /* synthetic */ tt0(sz1 sz1Var, bw3 bw3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = sz1Var;
        this.e = bw3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public /* synthetic */ tt0(nd5 nd5Var, qd[] qdVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = nd5Var;
        this.f = qdVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public /* synthetic */ tt0(na6 na6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = na6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public /* synthetic */ tt0(wc8 wc8Var, kh7 kh7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = wc8Var;
        this.e = kh7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public /* synthetic */ tt0(sx8 sx8Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, rl3 rl3Var) {
        this.a = (byte) 6;
        this.d = sx8Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = rl3Var;
    }

    public /* synthetic */ tt0(zt0 zt0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = zt0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ tt0(e6c e6cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, l40 l40Var) {
        this.a = (byte) 10;
        this.d = e6cVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = l40Var;
    }

    public /* synthetic */ tt0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public /* synthetic */ tt0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
