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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ep9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:331:0x06d8  */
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
        hoa hoaVar;
        long C1;
        ArrayList arrayList;
        String str;
        int i2;
        boolean z2;
        boolean z3;
        String str2;
        byte b2 = 23;
        int i3 = 8;
        int i4 = 6;
        int i5 = 7;
        byte b3 = 9;
        byte b4 = 3;
        String str3 = null;
        boolean z4 = true;
        boolean z5 = true;
        boolean z6 = true;
        switch (this.a) {
            case 0:
                ((cq9) this.c).k5((wl0) this.b, (String) this.d);
                return;
            case 1:
                st9 st9Var = (st9) this.c;
                wl0 wl0Var = (wl0) this.b;
                wt9 wt9Var = (wt9) this.d;
                ut9 ut9Var = st9Var.a.E;
                if (ut9Var != null) {
                    ((lp9) ut9Var).d(wl0Var, wt9Var.a, wt9Var.b, wt9Var.c, wt9Var.d, wt9Var.e);
                    return;
                }
                return;
            case 2:
                mu9 mu9Var = (mu9) this.c;
                TLObject tLObject = (TLObject) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str4 = mu9Var.b;
                int i6 = mu9Var.a;
                if (tLObject != null) {
                    rx6.d0(i6).k1(str4, (TLRPC.Document) tLObject, false);
                } else {
                    mu9Var.a();
                    rx6.d0(i6).k1(str4, null, true);
                    if (tL_error != null) {
                        ru7.f(i6).d(new yi9(mu9Var, tL_error, b2));
                    }
                }
                mu9Var.a();
                return;
            case 3:
                lv9 lv9Var = (lv9) this.c;
                HandlerThread handlerThread = (HandlerThread) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    lv9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 4:
                ww9 ww9Var = (ww9) this.c;
                sw9 sw9Var = (sw9) this.b;
                File file = (File) this.d;
                tw9 tw9Var = ww9Var.e;
                long j = sw9Var.a;
                qsb qsbVar = (qsb) tw9Var;
                synchronized (qsbVar) {
                    if (qsbVar.d) {
                        return;
                    }
                    qsbVar.c.put(Long.valueOf(j), new osb(file));
                    return;
                }
            case 5:
                ww9 ww9Var2 = (ww9) this.c;
                pv9 pv9Var = (pv9) this.b;
                File file2 = (File) this.d;
                Handler handler = ww9Var2.i;
                try {
                    pv9Var.c(file2);
                    ww9Var2.g();
                    long h = pv9Var.h();
                    ww9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + ww9.f(ww9Var2.O));
                    handler.post(new jw9(ww9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new iw9(ww9Var2, e, b4));
                    return;
                }
            case 6:
                uy9 uy9Var = (uy9) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                String str5 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        uy9Var.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                uy9Var.i(str5, true);
                return;
            case 7:
                uy9 uy9Var2 = (uy9) this.c;
                TLObject tLObject3 = (TLObject) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    uy9Var2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 8:
                gz9 gz9Var = (gz9) this.c;
                fz9 fz9Var = (fz9) this.b;
                Runnable runnable = (Runnable) this.d;
                if (gz9Var.g != fz9Var) {
                    gz9Var.g = fz9Var;
                    a94 a94Var = gz9Var.f;
                    if (a94Var != null) {
                        a94Var.r1((!gz9Var.o || fz9Var == null) ? null : fz9Var.getSurface());
                        if (fz9Var != null) {
                            a94 a94Var2 = gz9Var.f;
                            a94Var2.y1();
                            poc pocVar = a94Var2.k0;
                            int i7 = pocVar.a;
                            if (i7 > 0 && (i = pocVar.b) > 0) {
                                fz9Var.a(i7, i);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 9:
                int i8 = 2;
                b1a b1aVar = (b1a) this.c;
                zk7 zk7Var = (zk7) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = zk7Var.b;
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
                            a1a a1aVar = (a1a) arrayList2.get(i9);
                            executeFast2.requery();
                            executeFast2.bindLong(1, a1aVar.a);
                            int i10 = i8;
                            executeFast2.bindInteger(i10, a1aVar.c());
                            executeFast2.bindInteger(3, a1aVar.c);
                            executeFast2.bindInteger(4, a1aVar.b ? i9 : 999);
                            executeFast2.bindInteger(5, a1aVar.i ? 1 : 0);
                            executeFast2.bindInteger(i4, 0);
                            executeFast2.bindInteger(i5, 0);
                            executeFast2.bindInteger(i3, a1aVar.e);
                            executeFast2.bindLong(9, 0L);
                            executeFast2.bindLong(10, a1aVar.f);
                            executeFast2.bindLong(11, a1aVar.g);
                            executeFast2.bindLong(12, a1aVar.h);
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
                                lf4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                am.f3(new z0a(b1aVar, b));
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
                am.f3(new z0a(b1aVar, b));
                return;
            case 10:
                g3a g3aVar = (g3a) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                HashMap hashMap = (HashMap) this.d;
                g3aVar.q = arrayList3;
                g3aVar.r = hashMap;
                g3aVar.s = true;
                g3aVar.a.X1(arrayList3);
                return;
            case 11:
                p3a p3aVar = (p3a) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                ArrayList arrayList5 = (ArrayList) this.d;
                int i11 = p3aVar.d;
                for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                    us3 q = us3.q(i11);
                    ca7 ca7Var = (ca7) arrayList4.get(i12);
                    if (ca7Var != null && ca7Var.F0() != null) {
                        am.f3(new rs3(q, ca7Var.F0(), ca7Var, (byte) 1));
                    }
                }
                if (!arrayList5.isEmpty()) {
                    us3.q(i11).j(arrayList5);
                }
                p3aVar.P = false;
                p3aVar.d(true);
                return;
            case 12:
                v4a v4aVar = (v4a) this.c;
                am3 am3Var = (am3) this.b;
                uz5 uz5Var = (uz5) this.d;
                if (djc.h(v4aVar.L0.K0).p()) {
                    am3Var.getMessagesController().n0(true);
                    v4aVar.S();
                    m41.b0(am3Var).c(jh6.M0(2131754481, null)).j();
                } else {
                    new os8((e) am3Var, 3, true).show();
                }
                uz5Var.v();
                return;
            case 13:
                l5a l5aVar = (l5a) this.c;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.b;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    l5aVar.getMessagesController().g4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                l5aVar.getMessagesStorage().Y1(encryptedChat2);
                ru7 notificationCenter = l5aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(38, objArr);
                return;
            case 14:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
                on1 on1Var = (on1) this.b;
                ca7 ca7Var2 = (ca7) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (on1Var != null) {
                    on1Var.run();
                }
                f6a f6aVar = secretMediaViewer.e;
                if (f6aVar != null) {
                    f6aVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    s5a s5aVar = secretMediaViewer.n;
                    TLRPC.Message message = ca7Var2.k;
                    long j2 = message.destroyTimeMillis;
                    long j3 = message.ttl;
                    int i13 = s5a.E;
                    s5aVar.e = false;
                    s5aVar.f = j2;
                    s5aVar.h = j3;
                    s5aVar.n.start();
                    s5aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || li7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 15:
                ifa ifaVar = (ifa) this.c;
                String str6 = (String) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ifaVar.w.remove(str6);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 16:
                yea yeaVar = (yea) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.d;
                zea zeaVar = yeaVar.b;
                ifa ifaVar2 = zeaVar.q;
                ifaVar2.E.l(zeaVar.j);
                if (tL_error2 == null) {
                    ifaVar2.getNotificationCenter().k(ru7.x1, Long.valueOf(zeaVar.j));
                    return;
                } else {
                    ifaVar2.getNotificationCenter().k(ru7.x1, Long.valueOf(zeaVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 17:
                afa afaVar = (afa) this.c;
                TLObject tLObject4 = (TLObject) this.b;
                Runnable runnable3 = (Runnable) this.d;
                boolean z7 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                bfa bfaVar = afaVar.b;
                if (z7) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    bfaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = bfaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str7 = bfaVar.b;
                    if (str7 == null) {
                        str7 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str7;
                    bfaVar.d = document.mime_type;
                } else if (bfaVar.e) {
                    bfaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 18:
                mia miaVar = (mia) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = miaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.s0();
                    qia qiaVar = sessionsActivity.a;
                    if (qiaVar != null) {
                        qiaVar.f();
                    }
                    sessionsActivity.q0(true);
                    return;
                }
                return;
            case 19:
                nia niaVar = (nia) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = niaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.s0();
                    qia qiaVar2 = sessionsActivity2.a;
                    if (qiaVar2 != null) {
                        qiaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                pia piaVar = (pia) this.c;
                String str8 = (String) this.d;
                ob1 ob1Var = (ob1) this.b;
                try {
                    byte[] decode = Base64.decode(str8.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    piaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new dr7(piaVar, ob1Var, b2));
                    return;
                } catch (Exception e4) {
                    lf4.e("Failed to pass qr code auth", e4);
                    am.f3(new oia(piaVar, (byte) 1));
                    ob1Var.run();
                    return;
                }
            case 21:
                era eraVar = (era) this.c;
                String str9 = (String) this.d;
                e eVar = (e) this.b;
                eVar.showDialog(new ipa(eraVar.getContext(), str9, str9, eraVar.I1, eVar));
                return;
            case 22:
                era eraVar2 = (era) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.b;
                uz5 uz5Var2 = (uz5) this.d;
                ck.P(eraVar2.getContext(), null, eraVar2.I1, new tna(eraVar2, storyItem));
                uz5Var2.v();
                return;
            case 23:
                rpa rpaVar = (rpa) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                era eraVar3 = rpaVar.r;
                rpaVar.n = 0;
                int b5 = rpaVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    eraVar3.y1.getMessagesController().d4(messages_chats.chats, false);
                    rpaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    rpaVar.d.addAll(messages_chats.chats);
                } else {
                    rpaVar.h = true;
                }
                int i14 = 0;
                while (true) {
                    ypa[] ypaVarArr = eraVar3.n0;
                    if (i14 >= ypaVarArr.length) {
                        rpaVar.e = false;
                        rpaVar.f = true;
                        rpaVar.f();
                        return;
                    } else {
                        ypa ypaVar = ypaVarArr[i14];
                        if (ypaVar.F == 6 && (hoaVar = ypaVar.h) != null && (rpaVar.f || b5 == 0)) {
                            eraVar3.j(hoaVar, 0, null);
                        }
                        i14++;
                    }
                }
                break;
            case 24:
                wpa wpaVar = (wpa) this.c;
                String str10 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.b;
                String str11 = " ";
                e eVar2 = wpaVar.s.y1;
                String lowerCase = str10.trim().toLowerCase();
                byte b6 = 25;
                if (lowerCase.length() == 0) {
                    am.f3(new ep9(wpaVar, new ArrayList(), new ArrayList(), b6));
                    return;
                }
                String S0 = jh6.D0().S0(lowerCase, true, false);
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
                            C1 = ca7.C1(((TLRPC.ChannelParticipant) tLObject6).peer);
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
                        String lowerCase2 = rjc.r(X1).toLowerCase();
                        arrayList = arrayList6;
                        String S02 = jh6.D0().S0(lowerCase2, z4, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i17 = 0;
                        boolean z8 = false;
                        while (i17 < i15) {
                            String str12 = strArr[i17];
                            if (lowerCase2.startsWith(str12) || gp9.t(str11, str12, lowerCase2) || (S02 != null && (S02.startsWith(str12) || gp9.t(str11, str12, S02)))) {
                                i2 = i17;
                                z2 = true;
                            } else {
                                i2 = i17;
                                String p = rjc.p(X1);
                                z2 = (p == null || !p.startsWith(str12)) ? z8 : 2;
                            }
                            str = str11;
                            if (z2) {
                                if (z2) {
                                    arrayList7.add(am.s0(X1.first_name, X1.last_name, str12));
                                } else {
                                    arrayList7.add(am.s0("@" + rjc.p(X1), null, "@" + str12));
                                }
                                arrayList8.add(tLObject6);
                                i16++;
                                arrayList6 = arrayList;
                                str11 = str;
                                z4 = true;
                            } else {
                                z8 = z2;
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
                am.f3(new ep9((Object) wpaVar, (Object) arrayList7, (Object) arrayList8, (byte) 25));
                return;
            case 25:
                wpa wpaVar2 = (wpa) this.c;
                ArrayList arrayList9 = (ArrayList) this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                era eraVar4 = wpaVar2.s;
                if (eraVar4.Y0) {
                    wpaVar2.d = arrayList9;
                    wpaVar2.r--;
                    if (!ve2.T(wpaVar2.n)) {
                        ArrayList arrayList11 = wpaVar2.e.g;
                        arrayList11.clear();
                        arrayList11.addAll(arrayList10);
                    }
                    if (wpaVar2.r == 0) {
                        int i18 = 0;
                        while (true) {
                            ypa[] ypaVarArr2 = eraVar4.n0;
                            if (i18 < ypaVarArr2.length) {
                                ypa ypaVar2 = ypaVarArr2[i18];
                                if (ypaVar2.F == 7) {
                                    if (wpaVar2.h == 0) {
                                        ypaVar2.w.e(false, true);
                                    } else {
                                        eraVar4.j(ypaVar2.h, 0, null);
                                    }
                                }
                                i18++;
                            }
                        }
                    }
                    wpaVar2.f();
                    return;
                }
                return;
            case 26:
                aqa aqaVar = (aqa) this.c;
                String str13 = (String) this.d;
                ArrayList arrayList12 = (ArrayList) this.b;
                aqaVar.getClass();
                String lowerCase3 = str13.trim().toLowerCase();
                if (lowerCase3.length() == 0) {
                    am.f3(new zpa((Object) aqaVar, (Object) new ArrayList(), (byte) (z6 ? 1 : 0)));
                    return;
                }
                String S03 = jh6.D0().S0(lowerCase3, true, false);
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
                    ca7 ca7Var3 = (ca7) arrayList12.get(i20);
                    int i21 = 0;
                    while (true) {
                        if (i21 < i19) {
                            String str14 = strArr2[i21];
                            String J0 = ca7Var3.J0();
                            if (J0 != null && J0.length() != 0) {
                                if (J0.toLowerCase().contains(str14)) {
                                    arrayList13.add(ca7Var3);
                                } else if (aqaVar.r == 4) {
                                    int i22 = ca7Var3.D;
                                    TLRPC.Message message2 = ca7Var3.k;
                                    TLRPC.Document document2 = i22 == 0 ? ca7.o1(message2).webpage.document : ca7.o1(message2).document;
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
                                        arrayList13.add(ca7Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i21++;
                        }
                    }
                }
                am.f3(new zpa((Object) aqaVar, (Object) arrayList13, (byte) (z5 ? 1 : 0)));
                return;
            case 27:
                jta jtaVar = (jta) this.c;
                boolean[] zArr = (boolean[]) this.b;
                zd7 zd7Var = (zd7) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                jtaVar.g = false;
                jtaVar.a();
                zd7Var.run();
                return;
            case 28:
                xxa xxaVar = (xxa) this.c;
                ic6 ic6Var = (ic6) this.b;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                gc6 gc6Var = xxaVar.H;
                if (gc6Var == null || xxaVar.I != ic6Var) {
                    return;
                }
                gc6Var.a(clickableSpan);
                xxaVar.I = null;
                xxaVar.y.e(true);
                return;
            default:
                d3b d3bVar = (d3b) this.c;
                Long l = (Long) this.b;
                d3bVar.Z1(l.longValue(), new xs7(d3bVar, l, (d25[]) this.d, b3));
                return;
        }
    }

    public /* synthetic */ ep9(Object obj, String str, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = str;
        this.b = obj2;
    }
}
