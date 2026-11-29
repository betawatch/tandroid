// default package

import android.text.style.ClickableSpan;
import android.util.Base64;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cu9(sxa sxaVar, Runnable runnable, l11 l11Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 24;
        this.d = runnable;
        this.b = l11Var;
        this.c = twoStepVerificationActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0980  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        SQLitePreparedStatement sQLitePreparedStatement;
        byte b;
        char c;
        eja ejaVar;
        long B1;
        ArrayList arrayList;
        e eVar;
        boolean z;
        String str;
        TLRPC.Message message;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        boolean z5;
        int i2 = 8;
        int i3 = 6;
        byte b2 = 17;
        byte b3 = 9;
        byte b4 = 7;
        boolean z6 = 0;
        int i4 = 2;
        switch (this.a) {
            case 0:
                ku9 ku9Var = (ku9) this.b;
                ju9 ju9Var = (ju9) this.c;
                Runnable runnable = (Runnable) this.d;
                if (ku9Var.g != ju9Var) {
                    ku9Var.g = ju9Var;
                    v74 v74Var = ku9Var.f;
                    if (v74Var != null) {
                        v74Var.r1((!ku9Var.o || ju9Var == null) ? null : ju9Var.getSurface());
                        if (ju9Var != null) {
                            v74 v74Var2 = ku9Var.f;
                            v74Var2.y1();
                            ijc ijcVar = v74Var2.k0;
                            int i5 = ijcVar.a;
                            if (i5 > 0 && (i = ijcVar.b) > 0) {
                                ju9Var.a(i5, i);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                SQLitePreparedStatement sQLitePreparedStatement2 = null;
                gw9 gw9Var = (gw9) this.b;
                nh7 nh7Var = (nh7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = nh7Var.b;
                try {
                    try {
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                        executeFast.requery();
                        executeFast.bindLong(1, 0L);
                        executeFast.step();
                        executeFast.dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        int i6 = 0;
                        while (i6 < arrayList2.size()) {
                            try {
                                fw9 fw9Var = (fw9) arrayList2.get(i6);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindLong(1, fw9Var.a);
                                int i7 = i4;
                                sQLitePreparedStatement.bindInteger(i7, fw9Var.c());
                                sQLitePreparedStatement.bindInteger(3, fw9Var.c);
                                sQLitePreparedStatement.bindInteger(4, fw9Var.b ? i6 : 999);
                                sQLitePreparedStatement.bindInteger(5, fw9Var.i ? 1 : 0);
                                sQLitePreparedStatement.bindInteger(i3, 0);
                                sQLitePreparedStatement.bindInteger(7, 0);
                                sQLitePreparedStatement.bindInteger(i2, fw9Var.e);
                                sQLitePreparedStatement.bindLong(b3, 0L);
                                sQLitePreparedStatement.bindLong(10, fw9Var.f);
                                sQLitePreparedStatement.bindLong(11, fw9Var.g);
                                sQLitePreparedStatement.bindLong(12, fw9Var.h);
                                sQLitePreparedStatement.step();
                                i6++;
                                i4 = i7;
                                i2 = 8;
                                i3 = 6;
                                b3 = 9;
                            } catch (Exception e) {
                                e = e;
                                b = 1;
                                fd4.g(e, true);
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                hm.c3(new ew9(gw9Var, b));
                                return;
                            }
                        }
                        sQLitePreparedStatement.dispose();
                        sQLitePreparedStatement.dispose();
                        b = 1;
                    } catch (Throwable th) {
                        th = th;
                        if (0 != 0) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                    }
                    throw th;
                }
                hm.c3(new ew9(gw9Var, b));
                return;
            case 2:
                ky9 ky9Var = (ky9) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                ky9Var.q = arrayList3;
                ky9Var.r = hashMap;
                ky9Var.s = true;
                ky9Var.a.X1(arrayList3);
                return;
            case 3:
                sy9 sy9Var = (sy9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                int i8 = sy9Var.d;
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    sr3 q = sr3.q(i8);
                    s67 s67Var = (s67) arrayList4.get(i9);
                    if (s67Var != null && s67Var.F0() != null) {
                        hm.c3(new pr3(q, s67Var.F0(), s67Var, (byte) 1));
                    }
                }
                if (!arrayList5.isEmpty()) {
                    sr3.q(i8).j(arrayList5);
                }
                sy9Var.P = false;
                sy9Var.d(true);
                return;
            case 4:
                a0a a0aVar = (a0a) this.b;
                bl3 bl3Var = (bl3) this.c;
                bw5 bw5Var = (bw5) this.d;
                if (aec.h(a0aVar.L0.K0).p()) {
                    bl3Var.getMessagesController().n0(true);
                    a0aVar.S();
                    d41.b0(bl3Var).c(nd6.M0(2131754481, null)).j();
                } else {
                    new jn8((e) bl3Var, 3, true).show();
                }
                bw5Var.u();
                return;
            case 5:
                p0a p0aVar = (p0a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    p0aVar.getMessagesController().g4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                p0aVar.getMessagesStorage().X1(encryptedChat2);
                op7 notificationCenter = p0aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(36, objArr);
                return;
            case 6:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                fn1 fn1Var = (fn1) this.c;
                s67 s67Var2 = (s67) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (fn1Var != null) {
                    fn1Var.run();
                }
                su suVar = secretMediaViewer.e;
                if (suVar != null) {
                    suVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    w0a w0aVar = secretMediaViewer.n;
                    TLRPC.Message message2 = s67Var2.k;
                    long j2 = message2.destroyTimeMillis;
                    long j3 = message2.ttl;
                    int i10 = w0a.E;
                    w0aVar.e = false;
                    w0aVar.f = j2;
                    w0aVar.h = j3;
                    w0aVar.n.start();
                    w0aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || ye7.f1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 7:
                jaa jaaVar = (jaa) this.b;
                String str2 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                jaaVar.w.remove(str2);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 8:
                z9a z9aVar = (z9a) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.d;
                aaa aaaVar = z9aVar.b;
                jaa jaaVar2 = aaaVar.q;
                jaaVar2.E.l(aaaVar.j);
                if (tL_error == null) {
                    jaaVar2.getNotificationCenter().k(op7.v1, Long.valueOf(aaaVar.j));
                    return;
                } else {
                    jaaVar2.getNotificationCenter().k(op7.v1, Long.valueOf(aaaVar.j), tL_messages_startHistoryImport, tL_error);
                    return;
                }
            case 9:
                baa baaVar = (baa) this.b;
                TLObject tLObject = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z7 = tLObject instanceof TLRPC.TL_messageMediaDocument;
                caa caaVar = baaVar.b;
                if (z7) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    caaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = caaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str3 = caaVar.b;
                    if (str3 == null) {
                        str3 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str3;
                    caaVar.d = document.mime_type;
                } else if (caaVar.e) {
                    caaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 10:
                mda mdaVar = (mda) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = mdaVar.k0;
                if (tL_error2 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.r0();
                    qda qdaVar = sessionsActivity.a;
                    if (qdaVar != null) {
                        qdaVar.f();
                    }
                    sessionsActivity.p0(true);
                    return;
                }
                return;
            case 11:
                nda ndaVar = (nda) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = ndaVar.a;
                if (tL_error3 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.r0();
                    qda qdaVar2 = sessionsActivity2.a;
                    if (qdaVar2 != null) {
                        qdaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                pda pdaVar = (pda) this.b;
                String str4 = (String) this.c;
                fb1 fb1Var = (fb1) this.d;
                try {
                    byte[] decode = Base64.decode(str4.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    pdaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new un7(pdaVar, fb1Var, (byte) 24));
                    return;
                } catch (Exception e3) {
                    fd4.e("Failed to pass qr code auth", e3);
                    hm.c3(new oda(pdaVar, (byte) 1));
                    fb1Var.run();
                    return;
                }
            case 13:
                zla zlaVar = (zla) this.b;
                String str5 = (String) this.c;
                e eVar2 = (e) this.d;
                eVar2.showDialog(new fka(zlaVar.getContext(), str5, str5, zlaVar.I1, eVar2));
                return;
            case 14:
                zla zlaVar2 = (zla) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                bw5 bw5Var2 = (bw5) this.d;
                jk.P(zlaVar2.getContext(), null, zlaVar2.I1, new qia(zlaVar2, storyItem));
                bw5Var2.u();
                return;
            case 15:
                nka nkaVar = (nka) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                zla zlaVar3 = nkaVar.r;
                nkaVar.n = 0;
                int b5 = nkaVar.b();
                if (tL_error4 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject2;
                    zlaVar3.y1.getMessagesController().d4(messages_chats.chats, false);
                    nkaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    nkaVar.d.addAll(messages_chats.chats);
                } else {
                    nkaVar.h = true;
                }
                int i11 = 0;
                while (true) {
                    uka[] ukaVarArr = zlaVar3.n0;
                    if (i11 >= ukaVarArr.length) {
                        nkaVar.e = false;
                        nkaVar.f = true;
                        nkaVar.f();
                        return;
                    } else {
                        uka ukaVar = ukaVarArr[i11];
                        if (ukaVar.F == 6 && (ejaVar = ukaVar.h) != null && (nkaVar.f || b5 == 0)) {
                            zlaVar3.i(ejaVar, 0, null);
                        }
                        i11++;
                    }
                }
                break;
            case 16:
                ska skaVar = (ska) this.b;
                String str6 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                e eVar3 = skaVar.s.y1;
                String lowerCase = str6.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    hm.c3(new cu9(skaVar, new ArrayList(), new ArrayList(), b2));
                    return;
                }
                String S0 = nd6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i12 = (S0 != null ? 1 : 0) + 1;
                String[] strArr = new String[i12];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                int size = arrayList6.size();
                int i13 = 0;
                while (i13 < size) {
                    TLObject tLObject3 = (TLObject) arrayList6.get(i13);
                    if (tLObject3 instanceof TLRPC.ChatParticipant) {
                        B1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                    } else {
                        if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                            B1 = s67.B1(((TLRPC.ChannelParticipant) tLObject3).peer);
                        }
                        arrayList = arrayList6;
                        eVar = eVar3;
                        i13++;
                        eVar3 = eVar;
                        z6 = 0;
                        arrayList6 = arrayList;
                    }
                    TLRPC.User Y1 = eVar3.getMessagesController().Y1(Long.valueOf(B1));
                    if (Y1.id != eVar3.getUserConfig().e()) {
                        String lowerCase2 = nec.r(Y1).toLowerCase();
                        String S02 = nd6.D0().S0(lowerCase2, true, z6);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        boolean z8 = z6;
                        for (int i14 = z6; i14 < i12; i14++) {
                            String str7 = strArr[i14];
                            arrayList = arrayList6;
                            if (lowerCase2.startsWith(str7) || mk9.t(" ", str7, lowerCase2) || (S02 != null && (S02.startsWith(str7) || mk9.t(" ", str7, S02)))) {
                                z8 = true;
                            } else {
                                String p = nec.p(Y1);
                                if (p != null && p.startsWith(str7)) {
                                    z8 = 2;
                                }
                            }
                            if (z8) {
                                eVar = eVar3;
                                if (z8) {
                                    arrayList7.add(hm.r0(Y1.first_name, Y1.last_name, str7));
                                } else {
                                    arrayList7.add(hm.r0("@" + nec.p(Y1), null, "@" + str7));
                                }
                                arrayList8.add(tLObject3);
                                i13++;
                                eVar3 = eVar;
                                z6 = 0;
                                arrayList6 = arrayList;
                            } else {
                                arrayList6 = arrayList;
                            }
                        }
                    }
                    arrayList = arrayList6;
                    eVar = eVar3;
                    i13++;
                    eVar3 = eVar;
                    z6 = 0;
                    arrayList6 = arrayList;
                }
                hm.c3(new cu9((Object) skaVar, (Object) arrayList7, (Object) arrayList8, (byte) 17));
                return;
            case 17:
                ska skaVar2 = (ska) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                zla zlaVar4 = skaVar2.s;
                if (zlaVar4.Y0) {
                    skaVar2.d = arrayList9;
                    skaVar2.r--;
                    if (!de2.T(skaVar2.n)) {
                        ArrayList arrayList11 = skaVar2.e.g;
                        arrayList11.clear();
                        arrayList11.addAll(arrayList10);
                    }
                    if (skaVar2.r == 0) {
                        int i15 = 0;
                        while (true) {
                            uka[] ukaVarArr2 = zlaVar4.n0;
                            if (i15 < ukaVarArr2.length) {
                                uka ukaVar2 = ukaVarArr2[i15];
                                if (ukaVar2.F == 7) {
                                    if (skaVar2.h == 0) {
                                        ukaVar2.w.e(false, true);
                                    } else {
                                        zlaVar4.i(ukaVar2.h, 0, null);
                                    }
                                }
                                i15++;
                            }
                        }
                    }
                    skaVar2.f();
                    return;
                }
                return;
            case 18:
                byte b6 = 4;
                wka wkaVar = (wka) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                wkaVar.getClass();
                String lowerCase3 = str8.trim().toLowerCase();
                if (lowerCase3.length() == 0) {
                    hm.c3(new naa(wkaVar, new ArrayList(), b3));
                    return;
                }
                String S03 = nd6.D0().S0(lowerCase3, true, false);
                String str9 = (lowerCase3.equals(S03) || S03.length() == 0) ? null : S03;
                int i16 = (str9 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i16];
                strArr2[0] = lowerCase3;
                if (str9 != null) {
                    strArr2[1] = str9;
                }
                ArrayList arrayList13 = new ArrayList();
                int i17 = 0;
                while (i17 < arrayList12.size()) {
                    s67 s67Var3 = (s67) arrayList12.get(i17);
                    int i18 = 0;
                    while (true) {
                        if (i18 < i16) {
                            String str10 = strArr2[i18];
                            String I0 = s67Var3.I0();
                            if (I0 != null && I0.length() != 0) {
                                if (I0.toLowerCase().contains(str10)) {
                                    arrayList13.add(s67Var3);
                                } else if (wkaVar.r == b6) {
                                    int i19 = s67Var3.D;
                                    TLRPC.Message message3 = s67Var3.k;
                                    TLRPC.Document document2 = i19 == 0 ? s67.n1(message3).webpage.document : s67.n1(message3).document;
                                    int i20 = 0;
                                    while (true) {
                                        if (i20 < document2.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document2.attributes.get(i20);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str11 = documentAttribute.performer;
                                                z = str11 != null ? str11.toLowerCase().contains(str10) : false;
                                                if (!z && (str = documentAttribute.title) != null) {
                                                    z = str.toLowerCase().contains(str10);
                                                }
                                            } else {
                                                i20++;
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (z) {
                                        arrayList13.add(s67Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i18++;
                            b6 = 4;
                        }
                    }
                    i17++;
                    b6 = 4;
                }
                hm.c3(new naa(wkaVar, arrayList13, b3));
                return;
            case 19:
                osa osaVar = (osa) this.b;
                o86 o86Var = (o86) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                m86 m86Var = osaVar.H;
                if (m86Var == null || osaVar.I != o86Var) {
                    return;
                }
                m86Var.a(clickableSpan);
                osaVar.I = null;
                osaVar.y.e(true);
                return;
            case 20:
                sxa sxaVar = (sxa) this.b;
                Long l = (Long) this.c;
                sxaVar.d2(l.longValue(), new e88(sxaVar, l, (uy4[]) this.d, b4));
                return;
            case 21:
                sxa sxaVar2 = (sxa) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                s67 s67Var4 = (s67) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                ye7.t1(sxaVar2.a).k4(messages_messages.users, false);
                ye7.t1(sxaVar2.a).d4(messages_messages.chats, false);
                sxaVar2.H2 = true;
                sxaVar2.G2 = false;
                if (sxaVar2.k3 != null && (message = s67Var4.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r3.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r3.booleanValue();
                    }
                }
                sxaVar2.m2(s67Var4, null);
                return;
            case 22:
                sxa sxaVar3 = (sxa) this.b;
                l11 l11Var = (l11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                l11Var.c(false);
                tL_starGiftUnique.flags &= -17;
                tL_starGiftUnique.resale_ton_only = false;
                tL_starGiftUnique.resell_amount = null;
                sxaVar3.a2.setResellPrice(ok.j(0L, pk.a));
                gw8 gw8Var = sxaVar3.i3;
                if (gw8Var != null) {
                    gw8Var.run();
                }
                sxaVar3.j().Q(R.raw.contact_check, 36, nd6.a0(null, null, 2131749949, sxaVar3.t1())).j();
                return;
            case 23:
                sxa sxaVar4 = (sxa) this.b;
                l11 l11Var2 = (l11) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                l11Var2.c(false);
                sxaVar4.j().g0(tL_error5, false);
                return;
            case 24:
                Runnable runnable4 = (Runnable) this.d;
                l11 l11Var3 = (l11) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                runnable4.run();
                l11Var3.c(false);
                sxa.h2(twoStepVerificationActivity);
                return;
            case 25:
                Runnable runnable5 = (Runnable) this.d;
                TLRPC.Document document3 = (TLRPC.Document) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                e S = LaunchActivity.S();
                d41 b0 = S != null ? d41.b0(S) : d41.Y();
                v31 q2 = runnable5 == null ? document3 != null ? b0.q(document3, charSequence) : b0.Q(R.raw.contact_check, 36, charSequence) : document3 != null ? b0.r(document3, charSequence, nd6.M0(2131749802, null), runnable5) : b0.K(R.raw.contact_check, charSequence, nd6.M0(2131749802, null), runnable5);
                q2.u = true;
                q2.j();
                return;
            case 26:
                ((sxa) this.b).L1((ie) this.c, (s67) this.d);
                return;
            case 27:
                sxa sxaVar5 = (sxa) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.c;
                String str12 = (String) this.d;
                long j4 = tL_starGiftUnique2.gift_id;
                String str13 = tL_starGiftUnique2.title;
                String t1 = sxaVar5.t1();
                TLRPC.Document document4 = tL_starGiftUnique2.getDocument();
                String str14 = tL_starGiftUnique2.slug;
                ie ieVar = new ie(3, null, a.b);
                ieVar.q(500L);
                TL_stars.getUniqueStarGiftValueInfo getuniquestargiftvalueinfo = new TL_stars.getUniqueStarGiftValueInfo();
                getuniquestargiftvalueinfo.slug = str14;
                ConnectionsManager.getInstance(sxaVar5.a).sendRequest(getuniquestargiftvalueinfo, new zb7(sxaVar5, ieVar, document4, str12, str13, t1, j4));
                return;
            case 28:
                TLObject tLObject5 = (TLObject) this.b;
                f fVar = (f) this.c;
                String str15 = (String) this.d;
                if (tLObject5 instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.StarGift starGift = ((TL_stars.TL_payments_uniqueStarGift) tLObject5).gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) starGift;
                        Long valueOf = Long.valueOf(tL_starGiftUnique3.gift_id);
                        String str16 = tL_starGiftUnique3.title;
                        if (str16 != null) {
                            str15 = str16;
                        }
                        fVar.a(valueOf, str15);
                        return;
                    }
                }
                fVar.a(0L, str15);
                return;
            default:
                e0b e0bVar = (e0b) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                Runnable runnable6 = (Runnable) this.d;
                ArrayList arrayList14 = e0bVar.v;
                boolean[] zArr = e0bVar.r;
                boolean[] zArr2 = e0bVar.t;
                ArrayList[] arrayListArr = e0bVar.q;
                int i21 = e0bVar.a;
                boolean z9 = !e0bVar.e;
                e0bVar.c = System.currentTimeMillis();
                if (tLObject6 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject6;
                    ye7.t1(i21).k4(starsStatus.users, false);
                    ye7.t1(i21).d4(starsStatus.chats, false);
                    if (!arrayListArr[0].isEmpty() || zArr2[0]) {
                        j = 0;
                        z4 = false;
                    } else {
                        ArrayList<TL_stars.StarsTransaction> arrayList15 = starsStatus.history;
                        int size2 = arrayList15.size();
                        int i22 = 0;
                        while (i22 < size2) {
                            TL_stars.StarsTransaction starsTransaction = arrayList15.get(i22);
                            int i23 = i22 + 1;
                            TL_stars.StarsTransaction starsTransaction2 = starsTransaction;
                            arrayListArr[0].add(starsTransaction2);
                            arrayListArr[starsTransaction2.amount.amount > 0 ? (char) 1 : (char) 2].add(starsTransaction2);
                            i22 = i23;
                        }
                        j = 0;
                        for (int i24 = 0; i24 < 3; i24++) {
                            zArr[i24] = !arrayListArr[i24].isEmpty() || zArr[i24];
                            boolean[] zArr3 = e0bVar.u;
                            boolean z10 = (starsStatus.flags & 1) == 0;
                            zArr3[i24] = z10;
                            if (z10) {
                                zArr2[i24] = false;
                            }
                            e0bVar.s[i24] = zArr3[i24] ? null : starsStatus.next_offset;
                        }
                        z4 = true;
                    }
                    if (arrayList14.isEmpty()) {
                        arrayList14.addAll(starsStatus.subscriptions);
                        e0bVar.x = false;
                        e0bVar.w = starsStatus.subscriptions_next_offset;
                        e0bVar.y = (starsStatus.flags & 4) == 0;
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j5 = e0bVar.f.amount;
                    TL_stars.StarsAmount starsAmount = starsStatus.balance;
                    if (j5 != starsAmount.amount) {
                        z9 = true;
                    }
                    e0bVar.f = starsAmount;
                    e0bVar.g = j;
                    z2 = z5;
                    z3 = z4;
                } else {
                    z2 = false;
                    z3 = false;
                }
                e0bVar.d = false;
                e0bVar.e = true;
                if (z9) {
                    op7.f(i21).k(op7.z3, new Object[0]);
                }
                if (z3) {
                    op7.f(i21).k(op7.A3, new Object[0]);
                }
                if (z2) {
                    op7.f(i21).k(op7.B3, new Object[0]);
                }
                if (runnable6 != null) {
                    runnable6.run();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ cu9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ cu9(Runnable runnable, TLRPC.Document document, CharSequence charSequence) {
        this.a = (byte) 25;
        this.d = runnable;
        this.b = document;
        this.c = charSequence;
    }
}
