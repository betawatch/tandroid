// default package

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fq9(Object obj, Object obj2, t06 t06Var, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = t06Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:320:0x069b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        char c;
        upa upaVar;
        long C1;
        ArrayList arrayList;
        String str;
        int i2;
        byte b2;
        boolean z2;
        String str2;
        byte b3 = 3;
        byte b4 = 2;
        String str3 = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                kr9 kr9Var = (kr9) this.b;
                t06 t06Var = (t06) this.c;
                tu9 tu9Var = (tu9) this.d;
                if (kr9Var.s4 == t06Var) {
                    kr9Var.s4 = null;
                    if (kr9Var.L3 && kr9Var.r4 == tu9Var && !tu9Var.I.isEmpty()) {
                        kr9Var.P2();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                kr9 kr9Var2 = (kr9) this.b;
                wl0 wl0Var = (wl0) this.c;
                wl0 wl0Var2 = (wl0) this.d;
                ArrayList arrayList2 = kr9Var2.y4;
                yq9 yq9Var = kr9Var2.w3;
                if (yq9Var == null || wl0Var == null || wl0Var2 == null) {
                    return;
                }
                int indexOf = arrayList2.indexOf(wl0Var);
                int indexOf2 = arrayList2.indexOf(wl0Var2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return;
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    wl0 wl0Var3 = (wl0) arrayList2.get(i3);
                    long j = wl0Var3.t;
                    if (j != 0) {
                        yq9Var.W(i3, iv9.l((TL_iv.RichText) kr9Var2.v3.get(Long.valueOf(j))));
                    } else {
                        yq9Var.W(i3, gv9.y(wl0Var3.b));
                    }
                }
                yq9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 2:
                ((kr9) this.b).k5((wl0) this.c, (String) this.d);
                return;
            case 3:
                bv9 bv9Var = (bv9) this.b;
                wl0 wl0Var4 = (wl0) this.c;
                fv9 fv9Var = (fv9) this.d;
                dv9 dv9Var = bv9Var.a.E;
                if (dv9Var != null) {
                    ((uq9) dv9Var).d(wl0Var4, fv9Var.a, fv9Var.b, fv9Var.c, fv9Var.d, fv9Var.e);
                    return;
                }
                return;
            case 4:
                wv9 wv9Var = (wv9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str4 = wv9Var.b;
                int i4 = wv9Var.a;
                if (tLObject != null) {
                    qy6.d0(i4).k1(str4, (TLRPC.Document) tLObject, false);
                } else {
                    wv9Var.a();
                    qy6.d0(i4).k1(str4, null, true);
                    if (tL_error != null) {
                        sv7.f(i4).d(new ek9(wv9Var, tL_error, (byte) 24));
                    }
                }
                wv9Var.a();
                return;
            case 5:
                ww9 ww9Var = (ww9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    ww9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 6:
                gy9 gy9Var = (gy9) this.b;
                cy9 cy9Var = (cy9) this.c;
                File file = (File) this.d;
                dy9 dy9Var = gy9Var.e;
                long j2 = cy9Var.a;
                nub nubVar = (nub) dy9Var;
                synchronized (nubVar) {
                    if (nubVar.d) {
                        return;
                    }
                    nubVar.c.put(Long.valueOf(j2), new lub(file));
                    return;
                }
            case 7:
                gy9 gy9Var2 = (gy9) this.b;
                ax9 ax9Var = (ax9) this.c;
                File file2 = (File) this.d;
                Handler handler = gy9Var2.i;
                try {
                    ax9Var.c(file2);
                    gy9Var2.g();
                    long h = ax9Var.h();
                    gy9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + gy9.f(gy9Var2.O));
                    handler.post(new ux9(gy9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new tx9(gy9Var2, e, b3));
                    return;
                }
            case 8:
                d0a d0aVar = (d0a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str5 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        d0aVar.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                d0aVar.i(str5, true);
                return;
            case 9:
                d0a d0aVar2 = (d0a) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    d0aVar2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 10:
                p0a p0aVar = (p0a) this.b;
                o0a o0aVar = (o0a) this.c;
                Runnable runnable = (Runnable) this.d;
                if (p0aVar.g != o0aVar) {
                    p0aVar.g = o0aVar;
                    r94 r94Var = p0aVar.f;
                    if (r94Var != null) {
                        r94Var.r1((!p0aVar.o || o0aVar == null) ? null : o0aVar.getSurface());
                        if (o0aVar != null) {
                            r94 r94Var2 = p0aVar.f;
                            r94Var2.y1();
                            sqc sqcVar = r94Var2.k0;
                            int i5 = sqcVar.a;
                            if (i5 > 0 && (i = sqcVar.b) > 0) {
                                o0aVar.a(i5, i);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 11:
                int i6 = 2;
                l2a l2aVar = (l2a) this.b;
                am7 am7Var = (am7) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = am7Var.b;
                try {
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                    sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    int i7 = 0;
                    while (i7 < arrayList3.size()) {
                        try {
                            try {
                                k2a k2aVar = (k2a) arrayList3.get(i7);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindLong(1, k2aVar.a);
                                int i8 = i6;
                                sQLitePreparedStatement.bindInteger(i8, k2aVar.c());
                                sQLitePreparedStatement.bindInteger(3, k2aVar.c);
                                sQLitePreparedStatement.bindInteger(4, k2aVar.b ? i7 : 999);
                                sQLitePreparedStatement.bindInteger(5, k2aVar.i ? 1 : 0);
                                sQLitePreparedStatement.bindInteger(6, 0);
                                sQLitePreparedStatement.bindInteger(7, 0);
                                sQLitePreparedStatement.bindInteger(8, k2aVar.e);
                                sQLitePreparedStatement.bindLong(9, 0L);
                                sQLitePreparedStatement.bindLong(10, k2aVar.f);
                                sQLitePreparedStatement.bindLong(11, k2aVar.g);
                                sQLitePreparedStatement.bindLong(12, k2aVar.h);
                                sQLitePreparedStatement.step();
                                i7++;
                                i6 = i8;
                            } catch (Exception e2) {
                                e = e2;
                                z = true;
                                cg4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                bm.f3(new j2a(l2aVar, b));
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            throw th;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    sQLitePreparedStatement.dispose();
                    b = 1;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                    sQLitePreparedStatement = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLitePreparedStatement = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    throw th;
                }
                bm.f3(new j2a(l2aVar, b));
                return;
            case 12:
                q4a q4aVar = (q4a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                q4aVar.q = arrayList4;
                q4aVar.r = hashMap;
                q4aVar.s = true;
                q4aVar.a.l2(arrayList4);
                return;
            case 13:
                y4a y4aVar = (y4a) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                int i9 = y4aVar.d;
                for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                    lt3 q = lt3.q(i9);
                    bb7 bb7Var = (bb7) arrayList5.get(i10);
                    if (bb7Var != null && bb7Var.F0() != null) {
                        bm.f3(new it3(q, bb7Var.F0(), bb7Var, (byte) 1));
                    }
                }
                if (!arrayList6.isEmpty()) {
                    lt3.q(i9).j(arrayList6);
                }
                y4aVar.P = false;
                y4aVar.d(true);
                return;
            case 14:
                d6a d6aVar = (d6a) this.b;
                om3 om3Var = (om3) this.d;
                t06 t06Var2 = (t06) this.c;
                if (glc.h(d6aVar.L0.K0).p()) {
                    om3Var.getMessagesController().n0(true);
                    d6aVar.S();
                    m41.b0(om3Var).c(ii6.M0(2131754481, null)).j();
                } else {
                    new st8((e) om3Var, 3, true).show();
                }
                t06Var2.v();
                return;
            case 15:
                t6a t6aVar = (t6a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    t6aVar.getMessagesController().g4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                t6aVar.getMessagesStorage().a2(encryptedChat2);
                sv7 notificationCenter = t6aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(38, objArr);
                return;
            case 16:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                nn1 nn1Var = (nn1) this.c;
                bb7 bb7Var2 = (bb7) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (nn1Var != null) {
                    nn1Var.run();
                }
                n7a n7aVar = secretMediaViewer.e;
                if (n7aVar != null) {
                    n7aVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    a7a a7aVar = secretMediaViewer.n;
                    TLRPC.Message message = bb7Var2.k;
                    long j3 = message.destroyTimeMillis;
                    long j4 = message.ttl;
                    int i11 = a7a.E;
                    a7aVar.e = false;
                    a7aVar.f = j3;
                    a7aVar.h = j4;
                    a7aVar.n.start();
                    a7aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || mj7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 17:
                rga rgaVar = (rga) this.b;
                String str6 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                rgaVar.w.remove(str6);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 18:
                hga hgaVar = (hga) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.d;
                iga igaVar = hgaVar.b;
                rga rgaVar2 = igaVar.q;
                rgaVar2.E.l(igaVar.j);
                if (tL_error2 == null) {
                    rgaVar2.getNotificationCenter().k(sv7.x1, Long.valueOf(igaVar.j));
                    return;
                } else {
                    rgaVar2.getNotificationCenter().k(sv7.x1, Long.valueOf(igaVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 19:
                jga jgaVar = (jga) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z4 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                kga kgaVar = jgaVar.b;
                if (z4) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    kgaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = kgaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str7 = kgaVar.b;
                    if (str7 == null) {
                        str7 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str7;
                    kgaVar.d = document.mime_type;
                } else if (kgaVar.e) {
                    kgaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 20:
                aka akaVar = (aka) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = akaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.s0();
                    eka ekaVar = sessionsActivity.a;
                    if (ekaVar != null) {
                        ekaVar.f();
                    }
                    sessionsActivity.q0(true);
                    return;
                }
                return;
            case 21:
                bka bkaVar = (bka) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = bkaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.s0();
                    eka ekaVar2 = sessionsActivity2.a;
                    if (ekaVar2 != null) {
                        ekaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                dka dkaVar = (dka) this.b;
                String str8 = (String) this.c;
                rb1 rb1Var = (rb1) this.d;
                try {
                    byte[] decode = Base64.decode(str8.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    dkaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new ds7(dkaVar, rb1Var, (byte) 23));
                    return;
                } catch (Exception e4) {
                    cg4.e("Failed to pass qr code auth", e4);
                    bm.f3(new cka(dkaVar, (byte) 1));
                    rb1Var.run();
                    return;
                }
            case 23:
                rsa rsaVar = (rsa) this.b;
                String str9 = (String) this.c;
                e eVar = (e) this.d;
                eVar.showDialog(new vqa(rsaVar.getContext(), str9, str9, rsaVar.I1, eVar));
                return;
            case 24:
                rsa rsaVar2 = (rsa) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                t06 t06Var3 = (t06) this.c;
                dk.P(rsaVar2.getContext(), null, rsaVar2.I1, new gpa(rsaVar2, storyItem));
                t06Var3.v();
                return;
            case 25:
                era eraVar = (era) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                rsa rsaVar3 = eraVar.r;
                eraVar.n = 0;
                int b5 = eraVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    rsaVar3.y1.getMessagesController().d4(messages_chats.chats, false);
                    eraVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    eraVar.d.addAll(messages_chats.chats);
                } else {
                    eraVar.h = true;
                }
                int i12 = 0;
                while (true) {
                    lra[] lraVarArr = rsaVar3.n0;
                    if (i12 >= lraVarArr.length) {
                        eraVar.e = false;
                        eraVar.f = true;
                        eraVar.f();
                        return;
                    } else {
                        lra lraVar = lraVarArr[i12];
                        if (lraVar.F == 6 && (upaVar = lraVar.h) != null && (eraVar.f || b5 == 0)) {
                            rsaVar3.j(upaVar, 0, null);
                        }
                        i12++;
                    }
                }
                break;
            case 26:
                jra jraVar = (jra) this.b;
                String str10 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                String str11 = " ";
                e eVar2 = jraVar.s.y1;
                String lowerCase = str10.trim().toLowerCase();
                byte b6 = 27;
                if (lowerCase.length() == 0) {
                    bm.f3(new fq9(jraVar, new ArrayList(), new ArrayList(), b6));
                    return;
                }
                String S0 = ii6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i13 = (S0 != null ? 1 : 0) + 1;
                String[] strArr = new String[i13];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                int size = arrayList7.size();
                int i14 = 0;
                while (i14 < size) {
                    byte b7 = b4;
                    TLObject tLObject6 = (TLObject) arrayList7.get(i14);
                    if (tLObject6 instanceof TLRPC.ChatParticipant) {
                        C1 = ((TLRPC.ChatParticipant) tLObject6).user_id;
                    } else {
                        if (tLObject6 instanceof TLRPC.ChannelParticipant) {
                            C1 = bb7.C1(((TLRPC.ChannelParticipant) tLObject6).peer);
                        }
                        arrayList = arrayList7;
                        str = str11;
                        i14++;
                        b4 = b7;
                        arrayList7 = arrayList;
                        str11 = str;
                        z3 = true;
                    }
                    TLRPC.User X1 = eVar2.getMessagesController().X1(Long.valueOf(C1));
                    if (X1.id != eVar2.getUserConfig().e()) {
                        String lowerCase2 = tlc.r(X1).toLowerCase();
                        arrayList = arrayList7;
                        String S02 = ii6.D0().S0(lowerCase2, z3, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i15 = 0;
                        byte b8 = 0;
                        while (i15 < i13) {
                            String str12 = strArr[i15];
                            if (lowerCase2.startsWith(str12) || qs9.s(str11, str12, lowerCase2) || (S02 != null && (S02.startsWith(str12) || qs9.s(str11, str12, S02)))) {
                                i2 = i15;
                                b2 = 1;
                            } else {
                                i2 = i15;
                                String p = tlc.p(X1);
                                b2 = (p == null || !p.startsWith(str12)) ? b8 : b7;
                            }
                            str = str11;
                            if (b2 != 0) {
                                if (b2 == 1) {
                                    arrayList8.add(bm.s0(X1.first_name, X1.last_name, str12));
                                } else {
                                    arrayList8.add(bm.s0("@" + tlc.p(X1), null, "@" + str12));
                                }
                                arrayList9.add(tLObject6);
                                i14++;
                                b4 = b7;
                                arrayList7 = arrayList;
                                str11 = str;
                                z3 = true;
                            } else {
                                b8 = b2;
                                i15 = i2 + 1;
                                str11 = str;
                            }
                        }
                        str = str11;
                        i14++;
                        b4 = b7;
                        arrayList7 = arrayList;
                        str11 = str;
                        z3 = true;
                    }
                    arrayList = arrayList7;
                    str = str11;
                    i14++;
                    b4 = b7;
                    arrayList7 = arrayList;
                    str11 = str;
                    z3 = true;
                }
                bm.f3(new fq9((Object) jraVar, (Object) arrayList8, (Object) arrayList9, (byte) 27));
                return;
            case 27:
                jra jraVar2 = (jra) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                rsa rsaVar4 = jraVar2.s;
                if (rsaVar4.Y0) {
                    jraVar2.d = arrayList10;
                    jraVar2.r--;
                    if (!bf2.T(jraVar2.n)) {
                        ArrayList arrayList12 = jraVar2.e.g;
                        arrayList12.clear();
                        arrayList12.addAll(arrayList11);
                    }
                    if (jraVar2.r == 0) {
                        int i16 = 0;
                        while (true) {
                            lra[] lraVarArr2 = rsaVar4.n0;
                            if (i16 < lraVarArr2.length) {
                                lra lraVar2 = lraVarArr2[i16];
                                if (lraVar2.F == 7) {
                                    if (jraVar2.h == 0) {
                                        lraVar2.w.e(false, true);
                                    } else {
                                        rsaVar4.j(lraVar2.h, 0, null);
                                    }
                                }
                                i16++;
                            }
                        }
                    }
                    jraVar2.f();
                    return;
                }
                return;
            case 28:
                mra mraVar = (mra) this.b;
                String str13 = (String) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                mraVar.getClass();
                String lowerCase3 = str13.trim().toLowerCase();
                if (lowerCase3.length() == 0) {
                    bm.f3(new bra(mraVar, new ArrayList(), b4));
                    return;
                }
                String S03 = ii6.D0().S0(lowerCase3, true, false);
                if (!lowerCase3.equals(S03) && S03.length() != 0) {
                    str3 = S03;
                }
                int i17 = (str3 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i17];
                strArr2[0] = lowerCase3;
                if (str3 != null) {
                    strArr2[1] = str3;
                }
                ArrayList arrayList14 = new ArrayList();
                for (int i18 = 0; i18 < arrayList13.size(); i18++) {
                    bb7 bb7Var3 = (bb7) arrayList13.get(i18);
                    int i19 = 0;
                    while (true) {
                        if (i19 < i17) {
                            String str14 = strArr2[i19];
                            String J0 = bb7Var3.J0();
                            if (J0 != null && J0.length() != 0) {
                                if (J0.toLowerCase().contains(str14)) {
                                    arrayList14.add(bb7Var3);
                                } else if (mraVar.r == 4) {
                                    int i20 = bb7Var3.D;
                                    TLRPC.Message message2 = bb7Var3.k;
                                    TLRPC.Document document2 = i20 == 0 ? bb7.o1(message2).webpage.document : bb7.o1(message2).document;
                                    int i21 = 0;
                                    while (true) {
                                        if (i21 < document2.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document2.attributes.get(i21);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str15 = documentAttribute.performer;
                                                z2 = str15 != null ? str15.toLowerCase().contains(str14) : false;
                                                if (!z2 && (str2 = documentAttribute.title) != null) {
                                                    z2 = str2.toLowerCase().contains(str14);
                                                }
                                            } else {
                                                i21++;
                                            }
                                        } else {
                                            z2 = false;
                                        }
                                    }
                                    if (z2) {
                                        arrayList14.add(bb7Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i19++;
                        }
                    }
                }
                bm.f3(new bra(mraVar, arrayList14, b4));
                return;
            default:
                vua vuaVar = (vua) this.b;
                boolean[] zArr = (boolean[]) this.c;
                bf7 bf7Var = (bf7) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                vuaVar.g = false;
                vuaVar.a();
                bf7Var.run();
                return;
        }
    }

    public /* synthetic */ fq9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
