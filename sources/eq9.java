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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eq9(Object obj, Object obj2, s06 s06Var, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = s06Var;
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
        tpa tpaVar;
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
                jr9 jr9Var = (jr9) this.b;
                s06 s06Var = (s06) this.c;
                su9 su9Var = (su9) this.d;
                if (jr9Var.s4 == s06Var) {
                    jr9Var.s4 = null;
                    if (jr9Var.L3 && jr9Var.r4 == su9Var && !su9Var.I.isEmpty()) {
                        jr9Var.P2();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                jr9 jr9Var2 = (jr9) this.b;
                wl0 wl0Var = (wl0) this.c;
                wl0 wl0Var2 = (wl0) this.d;
                ArrayList arrayList2 = jr9Var2.y4;
                xq9 xq9Var = jr9Var2.w3;
                if (xq9Var == null || wl0Var == null || wl0Var2 == null) {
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
                        xq9Var.W(i3, hv9.l((TL_iv.RichText) jr9Var2.v3.get(Long.valueOf(j))));
                    } else {
                        xq9Var.W(i3, fv9.y(wl0Var3.b));
                    }
                }
                xq9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 2:
                ((jr9) this.b).k5((wl0) this.c, (String) this.d);
                return;
            case 3:
                av9 av9Var = (av9) this.b;
                wl0 wl0Var4 = (wl0) this.c;
                ev9 ev9Var = (ev9) this.d;
                cv9 cv9Var = av9Var.a.E;
                if (cv9Var != null) {
                    ((tq9) cv9Var).d(wl0Var4, ev9Var.a, ev9Var.b, ev9Var.c, ev9Var.d, ev9Var.e);
                    return;
                }
                return;
            case 4:
                vv9 vv9Var = (vv9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str4 = vv9Var.b;
                int i4 = vv9Var.a;
                if (tLObject != null) {
                    py6.d0(i4).k1(str4, (TLRPC.Document) tLObject, false);
                } else {
                    vv9Var.a();
                    py6.d0(i4).k1(str4, null, true);
                    if (tL_error != null) {
                        rv7.f(i4).d(new dk9(vv9Var, tL_error, (byte) 24));
                    }
                }
                vv9Var.a();
                return;
            case 5:
                vw9 vw9Var = (vw9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    vw9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 6:
                fy9 fy9Var = (fy9) this.b;
                by9 by9Var = (by9) this.c;
                File file = (File) this.d;
                cy9 cy9Var = fy9Var.e;
                long j2 = by9Var.a;
                lub lubVar = (lub) cy9Var;
                synchronized (lubVar) {
                    if (lubVar.d) {
                        return;
                    }
                    lubVar.c.put(Long.valueOf(j2), new jub(file));
                    return;
                }
            case 7:
                fy9 fy9Var2 = (fy9) this.b;
                zw9 zw9Var = (zw9) this.c;
                File file2 = (File) this.d;
                Handler handler = fy9Var2.i;
                try {
                    zw9Var.c(file2);
                    fy9Var2.g();
                    long h = zw9Var.h();
                    fy9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + fy9.f(fy9Var2.O));
                    handler.post(new tx9(fy9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new sx9(fy9Var2, e, b3));
                    return;
                }
            case 8:
                c0a c0aVar = (c0a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str5 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        c0aVar.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                c0aVar.i(str5, true);
                return;
            case 9:
                c0a c0aVar2 = (c0a) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    c0aVar2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 10:
                o0a o0aVar = (o0a) this.b;
                n0a n0aVar = (n0a) this.c;
                Runnable runnable = (Runnable) this.d;
                if (o0aVar.g != n0aVar) {
                    o0aVar.g = n0aVar;
                    q94 q94Var = o0aVar.f;
                    if (q94Var != null) {
                        q94Var.r1((!o0aVar.o || n0aVar == null) ? null : n0aVar.getSurface());
                        if (n0aVar != null) {
                            q94 q94Var2 = o0aVar.f;
                            q94Var2.y1();
                            qqc qqcVar = q94Var2.k0;
                            int i5 = qqcVar.a;
                            if (i5 > 0 && (i = qqcVar.b) > 0) {
                                n0aVar.a(i5, i);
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
                k2a k2aVar = (k2a) this.b;
                zl7 zl7Var = (zl7) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = zl7Var.b;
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
                                j2a j2aVar = (j2a) arrayList3.get(i7);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindLong(1, j2aVar.a);
                                int i8 = i6;
                                sQLitePreparedStatement.bindInteger(i8, j2aVar.c());
                                sQLitePreparedStatement.bindInteger(3, j2aVar.c);
                                sQLitePreparedStatement.bindInteger(4, j2aVar.b ? i7 : 999);
                                sQLitePreparedStatement.bindInteger(5, j2aVar.i ? 1 : 0);
                                sQLitePreparedStatement.bindInteger(6, 0);
                                sQLitePreparedStatement.bindInteger(7, 0);
                                sQLitePreparedStatement.bindInteger(8, j2aVar.e);
                                sQLitePreparedStatement.bindLong(9, 0L);
                                sQLitePreparedStatement.bindLong(10, j2aVar.f);
                                sQLitePreparedStatement.bindLong(11, j2aVar.g);
                                sQLitePreparedStatement.bindLong(12, j2aVar.h);
                                sQLitePreparedStatement.step();
                                i7++;
                                i6 = i8;
                            } catch (Exception e2) {
                                e = e2;
                                z = true;
                                bg4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                bm.f3(new i2a(k2aVar, b));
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
                bm.f3(new i2a(k2aVar, b));
                return;
            case 12:
                p4a p4aVar = (p4a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                p4aVar.q = arrayList4;
                p4aVar.r = hashMap;
                p4aVar.s = true;
                p4aVar.a.l2(arrayList4);
                return;
            case 13:
                x4a x4aVar = (x4a) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                int i9 = x4aVar.d;
                for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                    kt3 q = kt3.q(i9);
                    ab7 ab7Var = (ab7) arrayList5.get(i10);
                    if (ab7Var != null && ab7Var.F0() != null) {
                        bm.f3(new ht3(q, ab7Var.F0(), ab7Var, (byte) 1));
                    }
                }
                if (!arrayList6.isEmpty()) {
                    kt3.q(i9).j(arrayList6);
                }
                x4aVar.P = false;
                x4aVar.d(true);
                return;
            case 14:
                c6a c6aVar = (c6a) this.b;
                om3 om3Var = (om3) this.d;
                s06 s06Var2 = (s06) this.c;
                if (dlc.h(c6aVar.L0.K0).p()) {
                    om3Var.getMessagesController().n0(true);
                    c6aVar.S();
                    m41.b0(om3Var).c(hi6.M0(2131754481, null)).j();
                } else {
                    new rt8((e) om3Var, 3, true).show();
                }
                s06Var2.v();
                return;
            case 15:
                s6a s6aVar = (s6a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    s6aVar.getMessagesController().g4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                s6aVar.getMessagesStorage().a2(encryptedChat2);
                rv7 notificationCenter = s6aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(38, objArr);
                return;
            case 16:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                nn1 nn1Var = (nn1) this.c;
                ab7 ab7Var2 = (ab7) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (nn1Var != null) {
                    nn1Var.run();
                }
                m7a m7aVar = secretMediaViewer.e;
                if (m7aVar != null) {
                    m7aVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    z6a z6aVar = secretMediaViewer.n;
                    TLRPC.Message message = ab7Var2.k;
                    long j3 = message.destroyTimeMillis;
                    long j4 = message.ttl;
                    int i11 = z6a.E;
                    z6aVar.e = false;
                    z6aVar.f = j3;
                    z6aVar.h = j4;
                    z6aVar.n.start();
                    z6aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || lj7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 17:
                qga qgaVar = (qga) this.b;
                String str6 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                qgaVar.w.remove(str6);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 18:
                gga ggaVar = (gga) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.d;
                hga hgaVar = ggaVar.b;
                qga qgaVar2 = hgaVar.q;
                qgaVar2.E.l(hgaVar.j);
                if (tL_error2 == null) {
                    qgaVar2.getNotificationCenter().k(rv7.x1, Long.valueOf(hgaVar.j));
                    return;
                } else {
                    qgaVar2.getNotificationCenter().k(rv7.x1, Long.valueOf(hgaVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 19:
                iga igaVar = (iga) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z4 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                jga jgaVar = igaVar.b;
                if (z4) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    jgaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = jgaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str7 = jgaVar.b;
                    if (str7 == null) {
                        str7 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str7;
                    jgaVar.d = document.mime_type;
                } else if (jgaVar.e) {
                    jgaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 20:
                zja zjaVar = (zja) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = zjaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.s0();
                    dka dkaVar = sessionsActivity.a;
                    if (dkaVar != null) {
                        dkaVar.f();
                    }
                    sessionsActivity.q0(true);
                    return;
                }
                return;
            case 21:
                aka akaVar = (aka) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = akaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.s0();
                    dka dkaVar2 = sessionsActivity2.a;
                    if (dkaVar2 != null) {
                        dkaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                cka ckaVar = (cka) this.b;
                String str8 = (String) this.c;
                rb1 rb1Var = (rb1) this.d;
                try {
                    byte[] decode = Base64.decode(str8.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    ckaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new cs7(ckaVar, rb1Var, (byte) 23));
                    return;
                } catch (Exception e4) {
                    bg4.e("Failed to pass qr code auth", e4);
                    bm.f3(new bka(ckaVar, (byte) 1));
                    rb1Var.run();
                    return;
                }
            case 23:
                qsa qsaVar = (qsa) this.b;
                String str9 = (String) this.c;
                e eVar = (e) this.d;
                eVar.showDialog(new uqa(qsaVar.getContext(), str9, str9, qsaVar.I1, eVar));
                return;
            case 24:
                qsa qsaVar2 = (qsa) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                s06 s06Var3 = (s06) this.c;
                dk.P(qsaVar2.getContext(), null, qsaVar2.I1, new fpa(qsaVar2, storyItem));
                s06Var3.v();
                return;
            case 25:
                dra draVar = (dra) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                qsa qsaVar3 = draVar.r;
                draVar.n = 0;
                int b5 = draVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    qsaVar3.y1.getMessagesController().d4(messages_chats.chats, false);
                    draVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    draVar.d.addAll(messages_chats.chats);
                } else {
                    draVar.h = true;
                }
                int i12 = 0;
                while (true) {
                    kra[] kraVarArr = qsaVar3.n0;
                    if (i12 >= kraVarArr.length) {
                        draVar.e = false;
                        draVar.f = true;
                        draVar.f();
                        return;
                    } else {
                        kra kraVar = kraVarArr[i12];
                        if (kraVar.F == 6 && (tpaVar = kraVar.h) != null && (draVar.f || b5 == 0)) {
                            qsaVar3.j(tpaVar, 0, null);
                        }
                        i12++;
                    }
                }
                break;
            case 26:
                ira iraVar = (ira) this.b;
                String str10 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                String str11 = " ";
                e eVar2 = iraVar.s.y1;
                String lowerCase = str10.trim().toLowerCase();
                byte b6 = 27;
                if (lowerCase.length() == 0) {
                    bm.f3(new eq9(iraVar, new ArrayList(), new ArrayList(), b6));
                    return;
                }
                String S0 = hi6.D0().S0(lowerCase, true, false);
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
                            C1 = ab7.C1(((TLRPC.ChannelParticipant) tLObject6).peer);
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
                        String lowerCase2 = rlc.r(X1).toLowerCase();
                        arrayList = arrayList7;
                        String S02 = hi6.D0().S0(lowerCase2, z3, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i15 = 0;
                        byte b8 = 0;
                        while (i15 < i13) {
                            String str12 = strArr[i15];
                            if (lowerCase2.startsWith(str12) || ps9.s(str11, str12, lowerCase2) || (S02 != null && (S02.startsWith(str12) || ps9.s(str11, str12, S02)))) {
                                i2 = i15;
                                b2 = 1;
                            } else {
                                i2 = i15;
                                String p = rlc.p(X1);
                                b2 = (p == null || !p.startsWith(str12)) ? b8 : b7;
                            }
                            str = str11;
                            if (b2 != 0) {
                                if (b2 == 1) {
                                    arrayList8.add(bm.s0(X1.first_name, X1.last_name, str12));
                                } else {
                                    arrayList8.add(bm.s0("@" + rlc.p(X1), null, "@" + str12));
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
                bm.f3(new eq9((Object) iraVar, (Object) arrayList8, (Object) arrayList9, (byte) 27));
                return;
            case 27:
                ira iraVar2 = (ira) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                qsa qsaVar4 = iraVar2.s;
                if (qsaVar4.Y0) {
                    iraVar2.d = arrayList10;
                    iraVar2.r--;
                    if (!bf2.T(iraVar2.n)) {
                        ArrayList arrayList12 = iraVar2.e.g;
                        arrayList12.clear();
                        arrayList12.addAll(arrayList11);
                    }
                    if (iraVar2.r == 0) {
                        int i16 = 0;
                        while (true) {
                            kra[] kraVarArr2 = qsaVar4.n0;
                            if (i16 < kraVarArr2.length) {
                                kra kraVar2 = kraVarArr2[i16];
                                if (kraVar2.F == 7) {
                                    if (iraVar2.h == 0) {
                                        kraVar2.w.e(false, true);
                                    } else {
                                        qsaVar4.j(kraVar2.h, 0, null);
                                    }
                                }
                                i16++;
                            }
                        }
                    }
                    iraVar2.f();
                    return;
                }
                return;
            case 28:
                lra lraVar = (lra) this.b;
                String str13 = (String) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                lraVar.getClass();
                String lowerCase3 = str13.trim().toLowerCase();
                if (lowerCase3.length() == 0) {
                    bm.f3(new ara(lraVar, new ArrayList(), b4));
                    return;
                }
                String S03 = hi6.D0().S0(lowerCase3, true, false);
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
                    ab7 ab7Var3 = (ab7) arrayList13.get(i18);
                    int i19 = 0;
                    while (true) {
                        if (i19 < i17) {
                            String str14 = strArr2[i19];
                            String J0 = ab7Var3.J0();
                            if (J0 != null && J0.length() != 0) {
                                if (J0.toLowerCase().contains(str14)) {
                                    arrayList14.add(ab7Var3);
                                } else if (lraVar.r == 4) {
                                    int i20 = ab7Var3.D;
                                    TLRPC.Message message2 = ab7Var3.k;
                                    TLRPC.Document document2 = i20 == 0 ? ab7.o1(message2).webpage.document : ab7.o1(message2).document;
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
                                        arrayList14.add(ab7Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i19++;
                        }
                    }
                }
                bm.f3(new ara(lraVar, arrayList14, b4));
                return;
            default:
                uua uuaVar = (uua) this.b;
                boolean[] zArr = (boolean[]) this.c;
                af7 af7Var = (af7) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                uuaVar.g = false;
                uuaVar.a();
                af7Var.run();
                return;
        }
    }

    public /* synthetic */ eq9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
