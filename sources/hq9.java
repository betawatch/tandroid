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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hq9(Object obj, Object obj2, v06 v06Var, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = v06Var;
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
        wpa wpaVar;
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
                mr9 mr9Var = (mr9) this.b;
                v06 v06Var = (v06) this.c;
                wu9 wu9Var = (wu9) this.d;
                if (mr9Var.s4 == v06Var) {
                    mr9Var.s4 = null;
                    if (mr9Var.L3 && mr9Var.r4 == wu9Var && !wu9Var.I.isEmpty()) {
                        mr9Var.P2();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                mr9 mr9Var2 = (mr9) this.b;
                wl0 wl0Var = (wl0) this.c;
                wl0 wl0Var2 = (wl0) this.d;
                ArrayList arrayList2 = mr9Var2.y4;
                ar9 ar9Var = mr9Var2.w3;
                if (ar9Var == null || wl0Var == null || wl0Var2 == null) {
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
                        ar9Var.W(i3, lv9.l((TL_iv.RichText) mr9Var2.v3.get(Long.valueOf(j))));
                    } else {
                        ar9Var.W(i3, jv9.y(wl0Var3.b));
                    }
                }
                ar9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 2:
                ((mr9) this.b).k5((wl0) this.c, (String) this.d);
                return;
            case 3:
                ev9 ev9Var = (ev9) this.b;
                wl0 wl0Var4 = (wl0) this.c;
                iv9 iv9Var = (iv9) this.d;
                gv9 gv9Var = ev9Var.a.E;
                if (gv9Var != null) {
                    ((wq9) gv9Var).d(wl0Var4, iv9Var.a, iv9Var.b, iv9Var.c, iv9Var.d, iv9Var.e);
                    return;
                }
                return;
            case 4:
                yv9 yv9Var = (yv9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str4 = yv9Var.b;
                int i4 = yv9Var.a;
                if (tLObject != null) {
                    sy6.d0(i4).k1(str4, (TLRPC.Document) tLObject, false);
                } else {
                    yv9Var.a();
                    sy6.d0(i4).k1(str4, null, true);
                    if (tL_error != null) {
                        uv7.f(i4).d(new gk9(yv9Var, tL_error, (byte) 24));
                    }
                }
                yv9Var.a();
                return;
            case 5:
                yw9 yw9Var = (yw9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    yw9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 6:
                iy9 iy9Var = (iy9) this.b;
                ey9 ey9Var = (ey9) this.c;
                File file = (File) this.d;
                fy9 fy9Var = iy9Var.e;
                long j2 = ey9Var.a;
                pub pubVar = (pub) fy9Var;
                synchronized (pubVar) {
                    if (pubVar.d) {
                        return;
                    }
                    pubVar.c.put(Long.valueOf(j2), new nub(file));
                    return;
                }
            case 7:
                iy9 iy9Var2 = (iy9) this.b;
                cx9 cx9Var = (cx9) this.c;
                File file2 = (File) this.d;
                Handler handler = iy9Var2.i;
                try {
                    cx9Var.c(file2);
                    iy9Var2.g();
                    long h = cx9Var.h();
                    iy9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + iy9.f(iy9Var2.O));
                    handler.post(new wx9(iy9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new vx9(iy9Var2, e, b3));
                    return;
                }
            case 8:
                f0a f0aVar = (f0a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str5 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        f0aVar.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                f0aVar.i(str5, true);
                return;
            case 9:
                f0a f0aVar2 = (f0a) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    f0aVar2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 10:
                r0a r0aVar = (r0a) this.b;
                q0a q0aVar = (q0a) this.c;
                Runnable runnable = (Runnable) this.d;
                if (r0aVar.g != q0aVar) {
                    r0aVar.g = q0aVar;
                    r94 r94Var = r0aVar.f;
                    if (r94Var != null) {
                        r94Var.r1((!r0aVar.o || q0aVar == null) ? null : q0aVar.getSurface());
                        if (q0aVar != null) {
                            r94 r94Var2 = r0aVar.f;
                            r94Var2.y1();
                            uqc uqcVar = r94Var2.k0;
                            int i5 = uqcVar.a;
                            if (i5 > 0 && (i = uqcVar.b) > 0) {
                                q0aVar.a(i5, i);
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
                n2a n2aVar = (n2a) this.b;
                cm7 cm7Var = (cm7) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = cm7Var.b;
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
                                m2a m2aVar = (m2a) arrayList3.get(i7);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindLong(1, m2aVar.a);
                                int i8 = i6;
                                sQLitePreparedStatement.bindInteger(i8, m2aVar.c());
                                sQLitePreparedStatement.bindInteger(3, m2aVar.c);
                                sQLitePreparedStatement.bindInteger(4, m2aVar.b ? i7 : 999);
                                sQLitePreparedStatement.bindInteger(5, m2aVar.i ? 1 : 0);
                                sQLitePreparedStatement.bindInteger(6, 0);
                                sQLitePreparedStatement.bindInteger(7, 0);
                                sQLitePreparedStatement.bindInteger(8, m2aVar.e);
                                sQLitePreparedStatement.bindLong(9, 0L);
                                sQLitePreparedStatement.bindLong(10, m2aVar.f);
                                sQLitePreparedStatement.bindLong(11, m2aVar.g);
                                sQLitePreparedStatement.bindLong(12, m2aVar.h);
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
                                bm.f3(new l2a(n2aVar, b));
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
                bm.f3(new l2a(n2aVar, b));
                return;
            case 12:
                s4a s4aVar = (s4a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                s4aVar.q = arrayList4;
                s4aVar.r = hashMap;
                s4aVar.s = true;
                s4aVar.a.l2(arrayList4);
                return;
            case 13:
                a5a a5aVar = (a5a) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                int i9 = a5aVar.d;
                for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                    lt3 q = lt3.q(i9);
                    db7 db7Var = (db7) arrayList5.get(i10);
                    if (db7Var != null && db7Var.F0() != null) {
                        bm.f3(new it3(q, db7Var.F0(), db7Var, (byte) 1));
                    }
                }
                if (!arrayList6.isEmpty()) {
                    lt3.q(i9).j(arrayList6);
                }
                a5aVar.P = false;
                a5aVar.d(true);
                return;
            case 14:
                f6a f6aVar = (f6a) this.b;
                om3 om3Var = (om3) this.d;
                v06 v06Var2 = (v06) this.c;
                if (ilc.h(f6aVar.L0.K0).p()) {
                    om3Var.getMessagesController().n0(true);
                    f6aVar.S();
                    m41.b0(om3Var).c(ki6.M0(2131754481, null)).j();
                } else {
                    new ut8((e) om3Var, 3, true).show();
                }
                v06Var2.v();
                return;
            case 15:
                v6a v6aVar = (v6a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    v6aVar.getMessagesController().g4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                v6aVar.getMessagesStorage().a2(encryptedChat2);
                uv7 notificationCenter = v6aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(38, objArr);
                return;
            case 16:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                nn1 nn1Var = (nn1) this.c;
                db7 db7Var2 = (db7) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (nn1Var != null) {
                    nn1Var.run();
                }
                p7a p7aVar = secretMediaViewer.e;
                if (p7aVar != null) {
                    p7aVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    c7a c7aVar = secretMediaViewer.n;
                    TLRPC.Message message = db7Var2.k;
                    long j3 = message.destroyTimeMillis;
                    long j4 = message.ttl;
                    int i11 = c7a.E;
                    c7aVar.e = false;
                    c7aVar.f = j3;
                    c7aVar.h = j4;
                    c7aVar.n.start();
                    c7aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || oj7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 17:
                tga tgaVar = (tga) this.b;
                String str6 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                tgaVar.w.remove(str6);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 18:
                jga jgaVar = (jga) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.d;
                kga kgaVar = jgaVar.b;
                tga tgaVar2 = kgaVar.q;
                tgaVar2.E.l(kgaVar.j);
                if (tL_error2 == null) {
                    tgaVar2.getNotificationCenter().k(uv7.x1, Long.valueOf(kgaVar.j));
                    return;
                } else {
                    tgaVar2.getNotificationCenter().k(uv7.x1, Long.valueOf(kgaVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 19:
                lga lgaVar = (lga) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z4 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                mga mgaVar = lgaVar.b;
                if (z4) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    mgaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = mgaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str7 = mgaVar.b;
                    if (str7 == null) {
                        str7 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str7;
                    mgaVar.d = document.mime_type;
                } else if (mgaVar.e) {
                    mgaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 20:
                cka ckaVar = (cka) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = ckaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.s0();
                    gka gkaVar = sessionsActivity.a;
                    if (gkaVar != null) {
                        gkaVar.f();
                    }
                    sessionsActivity.q0(true);
                    return;
                }
                return;
            case 21:
                dka dkaVar = (dka) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = dkaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.s0();
                    gka gkaVar2 = sessionsActivity2.a;
                    if (gkaVar2 != null) {
                        gkaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                fka fkaVar = (fka) this.b;
                String str8 = (String) this.c;
                rb1 rb1Var = (rb1) this.d;
                try {
                    byte[] decode = Base64.decode(str8.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    fkaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new fs7(fkaVar, rb1Var, (byte) 23));
                    return;
                } catch (Exception e4) {
                    cg4.e("Failed to pass qr code auth", e4);
                    bm.f3(new eka(fkaVar, (byte) 1));
                    rb1Var.run();
                    return;
                }
            case 23:
                tsa tsaVar = (tsa) this.b;
                String str9 = (String) this.c;
                e eVar = (e) this.d;
                eVar.showDialog(new xqa(tsaVar.getContext(), str9, str9, tsaVar.I1, eVar));
                return;
            case 24:
                tsa tsaVar2 = (tsa) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                v06 v06Var3 = (v06) this.c;
                dk.P(tsaVar2.getContext(), null, tsaVar2.I1, new ipa(tsaVar2, storyItem));
                v06Var3.v();
                return;
            case 25:
                gra graVar = (gra) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                tsa tsaVar3 = graVar.r;
                graVar.n = 0;
                int b5 = graVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    tsaVar3.y1.getMessagesController().d4(messages_chats.chats, false);
                    graVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    graVar.d.addAll(messages_chats.chats);
                } else {
                    graVar.h = true;
                }
                int i12 = 0;
                while (true) {
                    nra[] nraVarArr = tsaVar3.n0;
                    if (i12 >= nraVarArr.length) {
                        graVar.e = false;
                        graVar.f = true;
                        graVar.f();
                        return;
                    } else {
                        nra nraVar = nraVarArr[i12];
                        if (nraVar.F == 6 && (wpaVar = nraVar.h) != null && (graVar.f || b5 == 0)) {
                            tsaVar3.j(wpaVar, 0, null);
                        }
                        i12++;
                    }
                }
                break;
            case 26:
                lra lraVar = (lra) this.b;
                String str10 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                String str11 = " ";
                e eVar2 = lraVar.s.y1;
                String lowerCase = str10.trim().toLowerCase();
                byte b6 = 27;
                if (lowerCase.length() == 0) {
                    bm.f3(new hq9(lraVar, new ArrayList(), new ArrayList(), b6));
                    return;
                }
                String S0 = ki6.D0().S0(lowerCase, true, false);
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
                            C1 = db7.C1(((TLRPC.ChannelParticipant) tLObject6).peer);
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
                        String lowerCase2 = wlc.r(X1).toLowerCase();
                        arrayList = arrayList7;
                        String S02 = ki6.D0().S0(lowerCase2, z3, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i15 = 0;
                        byte b8 = 0;
                        while (i15 < i13) {
                            String str12 = strArr[i15];
                            if (lowerCase2.startsWith(str12) || ss9.s(str11, str12, lowerCase2) || (S02 != null && (S02.startsWith(str12) || ss9.s(str11, str12, S02)))) {
                                i2 = i15;
                                b2 = 1;
                            } else {
                                i2 = i15;
                                String p = wlc.p(X1);
                                b2 = (p == null || !p.startsWith(str12)) ? b8 : b7;
                            }
                            str = str11;
                            if (b2 != 0) {
                                if (b2 == 1) {
                                    arrayList8.add(bm.s0(X1.first_name, X1.last_name, str12));
                                } else {
                                    arrayList8.add(bm.s0("@" + wlc.p(X1), null, "@" + str12));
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
                bm.f3(new hq9((Object) lraVar, (Object) arrayList8, (Object) arrayList9, (byte) 27));
                return;
            case 27:
                lra lraVar2 = (lra) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                tsa tsaVar4 = lraVar2.s;
                if (tsaVar4.Y0) {
                    lraVar2.d = arrayList10;
                    lraVar2.r--;
                    if (!bf2.T(lraVar2.n)) {
                        ArrayList arrayList12 = lraVar2.e.g;
                        arrayList12.clear();
                        arrayList12.addAll(arrayList11);
                    }
                    if (lraVar2.r == 0) {
                        int i16 = 0;
                        while (true) {
                            nra[] nraVarArr2 = tsaVar4.n0;
                            if (i16 < nraVarArr2.length) {
                                nra nraVar2 = nraVarArr2[i16];
                                if (nraVar2.F == 7) {
                                    if (lraVar2.h == 0) {
                                        nraVar2.w.e(false, true);
                                    } else {
                                        tsaVar4.j(nraVar2.h, 0, null);
                                    }
                                }
                                i16++;
                            }
                        }
                    }
                    lraVar2.f();
                    return;
                }
                return;
            case 28:
                ora oraVar = (ora) this.b;
                String str13 = (String) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                oraVar.getClass();
                String lowerCase3 = str13.trim().toLowerCase();
                if (lowerCase3.length() == 0) {
                    bm.f3(new dra(oraVar, new ArrayList(), b4));
                    return;
                }
                String S03 = ki6.D0().S0(lowerCase3, true, false);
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
                    db7 db7Var3 = (db7) arrayList13.get(i18);
                    int i19 = 0;
                    while (true) {
                        if (i19 < i17) {
                            String str14 = strArr2[i19];
                            String J0 = db7Var3.J0();
                            if (J0 != null && J0.length() != 0) {
                                if (J0.toLowerCase().contains(str14)) {
                                    arrayList14.add(db7Var3);
                                } else if (oraVar.r == 4) {
                                    int i20 = db7Var3.D;
                                    TLRPC.Message message2 = db7Var3.k;
                                    TLRPC.Document document2 = i20 == 0 ? db7.o1(message2).webpage.document : db7.o1(message2).document;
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
                                        arrayList14.add(db7Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i19++;
                        }
                    }
                }
                bm.f3(new dra(oraVar, arrayList14, b4));
                return;
            default:
                xua xuaVar = (xua) this.b;
                boolean[] zArr = (boolean[]) this.c;
                df7 df7Var = (df7) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                xuaVar.g = false;
                xuaVar.a();
                df7Var.run();
                return;
        }
    }

    public /* synthetic */ hq9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
