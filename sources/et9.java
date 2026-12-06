// default package

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class et9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ et9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:343:0x072b  */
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
        tna tnaVar;
        long C1;
        ArrayList arrayList;
        String str;
        int i2;
        boolean z2;
        boolean z3;
        String str2;
        TLRPC.Message message;
        int i3 = 8;
        int i4 = 6;
        int i5 = 7;
        byte b2 = 9;
        byte b3 = 24;
        byte b4 = 3;
        String str3 = null;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                ft9 ft9Var = (ft9) this.b;
                ql0 ql0Var = (ql0) this.c;
                jt9 jt9Var = (jt9) this.d;
                ht9 ht9Var = ft9Var.a.E;
                if (ht9Var != null) {
                    ((yo9) ht9Var).d(ql0Var, jt9Var.a, jt9Var.b, jt9Var.c, jt9Var.d, jt9Var.e);
                    return;
                }
                return;
            case 1:
                zt9 zt9Var = (zt9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str4 = zt9Var.b;
                int i6 = zt9Var.a;
                if (tLObject != null) {
                    yw6.d0(i6).k1(str4, (TLRPC.Document) tLObject, false);
                } else {
                    zt9Var.a();
                    yw6.d0(i6).k1(str4, null, true);
                    if (tL_error != null) {
                        yt7.f(i6).d(new si9(zt9Var, tL_error, (byte) 15));
                    }
                }
                zt9Var.a();
                return;
            case 2:
                zu9 zu9Var = (zu9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    zu9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 3:
                jw9 jw9Var = (jw9) this.b;
                fw9 fw9Var = (fw9) this.c;
                File file = (File) this.d;
                gw9 gw9Var = jw9Var.e;
                long j = fw9Var.a;
                zrb zrbVar = (zrb) gw9Var;
                synchronized (zrbVar) {
                    if (zrbVar.d) {
                        return;
                    }
                    zrbVar.c.put(Long.valueOf(j), new xrb(file));
                    return;
                }
            case 4:
                jw9 jw9Var2 = (jw9) this.b;
                dv9 dv9Var = (dv9) this.c;
                File file2 = (File) this.d;
                Handler handler = jw9Var2.i;
                try {
                    dv9Var.c(file2);
                    jw9Var2.g();
                    long h = dv9Var.h();
                    jw9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + jw9.f(jw9Var2.O));
                    handler.post(new xv9(jw9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new wv9(jw9Var2, e, b4));
                    return;
                }
            case 5:
                hy9 hy9Var = (hy9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str5 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        hy9Var.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                hy9Var.i(str5, true);
                return;
            case 6:
                hy9 hy9Var2 = (hy9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    hy9Var2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 7:
                uy9 uy9Var = (uy9) this.b;
                ty9 ty9Var = (ty9) this.c;
                Runnable runnable = (Runnable) this.d;
                if (uy9Var.g != ty9Var) {
                    uy9Var.g = ty9Var;
                    x84 x84Var = uy9Var.f;
                    if (x84Var != null) {
                        x84Var.r1((!uy9Var.o || ty9Var == null) ? null : ty9Var.getSurface());
                        if (ty9Var != null) {
                            x84 x84Var2 = uy9Var.f;
                            x84Var2.y1();
                            foc focVar = x84Var2.k0;
                            int i7 = focVar.a;
                            if (i7 > 0 && (i = focVar.b) > 0) {
                                ty9Var.a(i7, i);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                int i8 = 2;
                p0a p0aVar = (p0a) this.b;
                gk7 gk7Var = (gk7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = gk7Var.b;
                try {
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                    SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    int i9 = 0;
                    while (i9 < arrayList2.size()) {
                        try {
                            o0a o0aVar = (o0a) arrayList2.get(i9);
                            executeFast2.requery();
                            executeFast2.bindLong(1, o0aVar.a);
                            int i10 = i8;
                            executeFast2.bindInteger(i10, o0aVar.c());
                            executeFast2.bindInteger(3, o0aVar.c);
                            executeFast2.bindInteger(4, o0aVar.b ? i9 : 999);
                            executeFast2.bindInteger(5, o0aVar.i ? 1 : 0);
                            executeFast2.bindInteger(i4, 0);
                            executeFast2.bindInteger(i5, 0);
                            executeFast2.bindInteger(i3, o0aVar.e);
                            executeFast2.bindLong(9, 0L);
                            executeFast2.bindLong(10, o0aVar.f);
                            executeFast2.bindLong(11, o0aVar.g);
                            executeFast2.bindLong(12, o0aVar.h);
                            executeFast2.step();
                            i9++;
                            i8 = i10;
                            i3 = 8;
                            i4 = 6;
                            i5 = 7;
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement = executeFast2;
                            z = true;
                            try {
                                if4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                ul.e3(new n0a(p0aVar, b));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLitePreparedStatement = executeFast2;
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    executeFast2.dispose();
                    executeFast2.dispose();
                    b = 1;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                    sQLitePreparedStatement = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLitePreparedStatement = null;
                }
                ul.e3(new n0a(p0aVar, b));
                return;
            case 9:
                u2a u2aVar = (u2a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                u2aVar.q = arrayList3;
                u2aVar.r = hashMap;
                u2aVar.s = true;
                u2aVar.a.W1(arrayList3);
                return;
            case 10:
                c3a c3aVar = (c3a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                int i11 = c3aVar.d;
                for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                    ss3 q = ss3.q(i11);
                    k97 k97Var = (k97) arrayList4.get(i12);
                    if (k97Var != null && k97Var.F0() != null) {
                        ul.e3(new ps3(q, k97Var.F0(), k97Var, (byte) 1));
                    }
                }
                if (!arrayList5.isEmpty()) {
                    ss3.q(i11).j(arrayList5);
                }
                c3aVar.P = false;
                c3aVar.d(true);
                return;
            case 11:
                j4a j4aVar = (j4a) this.b;
                xl3 xl3Var = (xl3) this.c;
                sy5 sy5Var = (sy5) this.d;
                if (uic.h(j4aVar.L0.K0).p()) {
                    xl3Var.getMessagesController().n0(true);
                    j4aVar.S();
                    h41.b0(xl3Var).c(fg6.M0(2131754481, null)).j();
                } else {
                    new tr8((e) xl3Var, 3, true).show();
                }
                sy5Var.v();
                return;
            case 12:
                z4a z4aVar = (z4a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    z4aVar.getMessagesController().g4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                z4aVar.getMessagesStorage().Y1(encryptedChat2);
                yt7 notificationCenter = z4aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(38, objArr);
                return;
            case 13:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                mn1 mn1Var = (mn1) this.c;
                k97 k97Var2 = (k97) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (mn1Var != null) {
                    mn1Var.run();
                }
                ku kuVar = secretMediaViewer.e;
                if (kuVar != null) {
                    kuVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    g5a g5aVar = secretMediaViewer.n;
                    TLRPC.Message message2 = k97Var2.k;
                    long j2 = message2.destroyTimeMillis;
                    long j3 = message2.ttl;
                    int i13 = g5a.E;
                    g5aVar.e = false;
                    g5aVar.f = j2;
                    g5aVar.h = j3;
                    g5aVar.n.start();
                    g5aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || qh7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 14:
                vea veaVar = (vea) this.b;
                String str6 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                veaVar.w.remove(str6);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 15:
                lea leaVar = (lea) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.d;
                mea meaVar = leaVar.b;
                vea veaVar2 = meaVar.q;
                veaVar2.E.l(meaVar.j);
                if (tL_error2 == null) {
                    veaVar2.getNotificationCenter().k(yt7.x1, Long.valueOf(meaVar.j));
                    return;
                } else {
                    veaVar2.getNotificationCenter().k(yt7.x1, Long.valueOf(meaVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 16:
                nea neaVar = (nea) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z5 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                oea oeaVar = neaVar.b;
                if (z5) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    oeaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = oeaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str7 = oeaVar.b;
                    if (str7 == null) {
                        str7 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str7;
                    oeaVar.d = document.mime_type;
                } else if (oeaVar.e) {
                    oeaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 17:
                yha yhaVar = (yha) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = yhaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.r0();
                    cia ciaVar = sessionsActivity.a;
                    if (ciaVar != null) {
                        ciaVar.f();
                    }
                    sessionsActivity.p0(true);
                    return;
                }
                return;
            case 18:
                zha zhaVar = (zha) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = zhaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.r0();
                    cia ciaVar2 = sessionsActivity2.a;
                    if (ciaVar2 != null) {
                        ciaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 19:
                bia biaVar = (bia) this.b;
                String str8 = (String) this.c;
                jb1 jb1Var = (jb1) this.d;
                try {
                    byte[] decode = Base64.decode(str8.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    biaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new iq7(biaVar, jb1Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    if4.e("Failed to pass qr code auth", e4);
                    ul.e3(new aia(biaVar, (byte) 1));
                    jb1Var.run();
                    return;
                }
            case 20:
                oqa oqaVar = (oqa) this.b;
                String str9 = (String) this.c;
                e eVar = (e) this.d;
                eVar.showDialog(new uoa(oqaVar.getContext(), str9, str9, oqaVar.I1, eVar));
                return;
            case 21:
                oqa oqaVar2 = (oqa) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                sy5 sy5Var2 = (sy5) this.d;
                xj.P(oqaVar2.getContext(), null, oqaVar2.I1, new fna(oqaVar2, storyItem));
                sy5Var2.v();
                return;
            case 22:
                cpa cpaVar = (cpa) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                oqa oqaVar3 = cpaVar.r;
                cpaVar.n = 0;
                int b5 = cpaVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    oqaVar3.y1.getMessagesController().d4(messages_chats.chats, false);
                    cpaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    cpaVar.d.addAll(messages_chats.chats);
                } else {
                    cpaVar.h = true;
                }
                int i14 = 0;
                while (true) {
                    jpa[] jpaVarArr = oqaVar3.n0;
                    if (i14 >= jpaVarArr.length) {
                        cpaVar.e = false;
                        cpaVar.f = true;
                        cpaVar.f();
                        return;
                    } else {
                        jpa jpaVar = jpaVarArr[i14];
                        if (jpaVar.F == 6 && (tnaVar = jpaVar.h) != null && (cpaVar.f || b5 == 0)) {
                            oqaVar3.j(tnaVar, 0, null);
                        }
                        i14++;
                    }
                }
                break;
            case 23:
                hpa hpaVar = (hpa) this.b;
                String str10 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str11 = " ";
                e eVar2 = hpaVar.s.y1;
                String lowerCase = str10.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    ul.e3(new et9(hpaVar, new ArrayList(), new ArrayList(), b3));
                    return;
                }
                String S0 = fg6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i15 = (S0 != null ? 1 : 0) + 1;
                String[] strArr = new String[i15];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                int size = arrayList6.size();
                int i16 = 0;
                while (i16 < size) {
                    TLObject tLObject6 = (TLObject) arrayList6.get(i16);
                    if (tLObject6 instanceof TLRPC.ChatParticipant) {
                        C1 = ((TLRPC.ChatParticipant) tLObject6).user_id;
                    } else {
                        if (tLObject6 instanceof TLRPC.ChannelParticipant) {
                            C1 = k97.C1(((TLRPC.ChannelParticipant) tLObject6).peer);
                        }
                        arrayList = arrayList6;
                        str = str11;
                        i16++;
                        arrayList6 = arrayList;
                        str11 = str;
                        z4 = true;
                    }
                    TLRPC.User X1 = eVar2.getMessagesController().X1(Long.valueOf(C1));
                    if (X1.id != eVar2.getUserConfig().e()) {
                        String lowerCase2 = ijc.r(X1).toLowerCase();
                        arrayList = arrayList6;
                        String S02 = fg6.D0().S0(lowerCase2, z4, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i17 = 0;
                        boolean z6 = false;
                        while (i17 < i15) {
                            String str12 = strArr[i17];
                            if (lowerCase2.startsWith(str12) || to9.t(str11, str12, lowerCase2) || (S02 != null && (S02.startsWith(str12) || to9.t(str11, str12, S02)))) {
                                i2 = i17;
                                z2 = true;
                            } else {
                                i2 = i17;
                                String p = ijc.p(X1);
                                z2 = (p == null || !p.startsWith(str12)) ? z6 : 2;
                            }
                            str = str11;
                            if (z2) {
                                if (z2) {
                                    arrayList7.add(ul.s0(X1.first_name, X1.last_name, str12));
                                } else {
                                    arrayList7.add(ul.s0("@" + ijc.p(X1), null, "@" + str12));
                                }
                                arrayList8.add(tLObject6);
                                i16++;
                                arrayList6 = arrayList;
                                str11 = str;
                                z4 = true;
                            } else {
                                z6 = z2;
                                i17 = i2 + 1;
                                str11 = str;
                            }
                        }
                        str = str11;
                        i16++;
                        arrayList6 = arrayList;
                        str11 = str;
                        z4 = true;
                    }
                    arrayList = arrayList6;
                    str = str11;
                    i16++;
                    arrayList6 = arrayList;
                    str11 = str;
                    z4 = true;
                }
                ul.e3(new et9(hpaVar, arrayList7, arrayList8, (byte) 24));
                return;
            case 24:
                hpa hpaVar2 = (hpa) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                oqa oqaVar4 = hpaVar2.s;
                if (oqaVar4.Y0) {
                    hpaVar2.d = arrayList9;
                    hpaVar2.r--;
                    if (!se2.T(hpaVar2.n)) {
                        ArrayList arrayList11 = hpaVar2.e.g;
                        arrayList11.clear();
                        arrayList11.addAll(arrayList10);
                    }
                    if (hpaVar2.r == 0) {
                        int i18 = 0;
                        while (true) {
                            jpa[] jpaVarArr2 = oqaVar4.n0;
                            if (i18 < jpaVarArr2.length) {
                                jpa jpaVar2 = jpaVarArr2[i18];
                                if (jpaVar2.F == 7) {
                                    if (hpaVar2.h == 0) {
                                        jpaVar2.w.e(false, true);
                                    } else {
                                        oqaVar4.j(jpaVar2.h, 0, null);
                                    }
                                }
                                i18++;
                            }
                        }
                    }
                    hpaVar2.f();
                    return;
                }
                return;
            case 25:
                kpa kpaVar = (kpa) this.b;
                String str13 = (String) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                kpaVar.getClass();
                String lowerCase3 = str13.trim().toLowerCase();
                byte b6 = 23;
                if (lowerCase3.length() == 0) {
                    ul.e3(new b4a(kpaVar, new ArrayList(), b6));
                    return;
                }
                String S03 = fg6.D0().S0(lowerCase3, true, false);
                if (!lowerCase3.equals(S03) && S03.length() != 0) {
                    str3 = S03;
                }
                int i19 = (str3 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i19];
                strArr2[0] = lowerCase3;
                if (str3 != null) {
                    strArr2[1] = str3;
                }
                ArrayList arrayList13 = new ArrayList();
                for (int i20 = 0; i20 < arrayList12.size(); i20++) {
                    k97 k97Var3 = (k97) arrayList12.get(i20);
                    int i21 = 0;
                    while (true) {
                        if (i21 < i19) {
                            String str14 = strArr2[i21];
                            String J0 = k97Var3.J0();
                            if (J0 != null && J0.length() != 0) {
                                if (J0.toLowerCase().contains(str14)) {
                                    arrayList13.add(k97Var3);
                                } else if (kpaVar.r == 4) {
                                    int i22 = k97Var3.D;
                                    TLRPC.Message message3 = k97Var3.k;
                                    TLRPC.Document document2 = i22 == 0 ? k97.o1(message3).webpage.document : k97.o1(message3).document;
                                    int i23 = 0;
                                    while (true) {
                                        if (i23 < document2.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document2.attributes.get(i23);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str15 = documentAttribute.performer;
                                                z3 = str15 != null ? str15.toLowerCase().contains(str14) : false;
                                                if (!z3 && (str2 = documentAttribute.title) != null) {
                                                    z3 = str2.toLowerCase().contains(str14);
                                                }
                                            } else {
                                                i23++;
                                            }
                                        } else {
                                            z3 = false;
                                        }
                                    }
                                    if (z3) {
                                        arrayList13.add(k97Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i21++;
                        }
                    }
                }
                ul.e3(new b4a(kpaVar, arrayList13, b6));
                return;
            case 26:
                tsa tsaVar = (tsa) this.b;
                boolean[] zArr = (boolean[]) this.c;
                od7 od7Var = (od7) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                tsaVar.g = false;
                tsaVar.a();
                od7Var.run();
                return;
            case 27:
                hxa hxaVar = (hxa) this.b;
                eb6 eb6Var = (eb6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                cb6 cb6Var = hxaVar.H;
                if (cb6Var == null || hxaVar.I != eb6Var) {
                    return;
                }
                cb6Var.a(clickableSpan);
                hxaVar.I = null;
                hxaVar.y.e(true);
                return;
            case 28:
                m2b m2bVar = (m2b) this.b;
                Long l = (Long) this.c;
                m2bVar.X1(l.longValue(), new ds7(m2bVar, l, (z05[]) this.d, b2));
                return;
            default:
                m2b m2bVar2 = (m2b) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                k97 k97Var4 = (k97) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject7;
                qh7.s1(m2bVar2.a).k4(messages_messages.users, false);
                qh7.s1(m2bVar2.a).d4(messages_messages.chats, false);
                m2bVar2.D2 = true;
                m2bVar2.C2 = false;
                if (m2bVar2.g3 != null && (message = k97Var4.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                m2bVar2.g2(k97Var4, null);
                return;
        }
    }
}
