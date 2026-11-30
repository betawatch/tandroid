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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oq9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:344:0x076c  */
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
        dka dkaVar;
        long B1;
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
        byte b3 = 4;
        byte b4 = 12;
        byte b5 = 3;
        String str3 = null;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                pq9 pq9Var = (pq9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str4 = pq9Var.b;
                int i6 = pq9Var.a;
                if (tLObject != null) {
                    qu6.d0(i6).k1(str4, (TLRPC.Document) tLObject, false);
                } else {
                    pq9Var.a();
                    qu6.d0(i6).k1(str4, null, true);
                    if (tL_error != null) {
                        lq7.f(i6).d(new fp9(pq9Var, tL_error, b3));
                    }
                }
                pq9Var.a();
                return;
            case 1:
                pr9 pr9Var = (pr9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    pr9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 2:
                at9 at9Var = (at9) this.b;
                ws9 ws9Var = (ws9) this.c;
                File file = (File) this.d;
                xs9 xs9Var = at9Var.e;
                long j = ws9Var.a;
                eob eobVar = (eob) xs9Var;
                synchronized (eobVar) {
                    if (eobVar.d) {
                        return;
                    }
                    eobVar.c.put(Long.valueOf(j), new cob(file));
                    return;
                }
            case 3:
                at9 at9Var2 = (at9) this.b;
                tr9 tr9Var = (tr9) this.c;
                File file2 = (File) this.d;
                Handler handler = at9Var2.i;
                try {
                    tr9Var.c(file2);
                    at9Var2.g();
                    long h = tr9Var.h();
                    at9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + at9.f(at9Var2.O));
                    handler.post(new os9(at9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new ns9(at9Var2, e, b5));
                    return;
                }
            case 4:
                vu9 vu9Var = (vu9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str5 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        vu9Var.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                vu9Var.i(str5, true);
                return;
            case 5:
                vu9 vu9Var2 = (vu9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    vu9Var2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 6:
                jv9 jv9Var = (jv9) this.b;
                iv9 iv9Var = (iv9) this.c;
                Runnable runnable = (Runnable) this.d;
                if (jv9Var.g != iv9Var) {
                    jv9Var.g = iv9Var;
                    d74 d74Var = jv9Var.f;
                    if (d74Var != null) {
                        d74Var.r1((!jv9Var.o || iv9Var == null) ? null : iv9Var.getSurface());
                        if (iv9Var != null) {
                            d74 d74Var2 = jv9Var.f;
                            d74Var2.y1();
                            fkc fkcVar = d74Var2.k0;
                            int i7 = fkcVar.a;
                            if (i7 > 0 && (i = fkcVar.b) > 0) {
                                iv9Var.a(i7, i);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                int i8 = 2;
                ex9 ex9Var = (ex9) this.b;
                uh7 uh7Var = (uh7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = uh7Var.b;
                try {
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                    executeFast.requery();
                    executeFast.bindLong(1, 0L);
                    executeFast.step();
                    executeFast.dispose();
                    sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    int i9 = 0;
                    while (i9 < arrayList2.size()) {
                        try {
                            try {
                                dx9 dx9Var = (dx9) arrayList2.get(i9);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindLong(1, dx9Var.a);
                                int i10 = i8;
                                sQLitePreparedStatement.bindInteger(i10, dx9Var.c());
                                sQLitePreparedStatement.bindInteger(3, dx9Var.c);
                                sQLitePreparedStatement.bindInteger(4, dx9Var.b ? i9 : 999);
                                sQLitePreparedStatement.bindInteger(5, dx9Var.i ? 1 : 0);
                                sQLitePreparedStatement.bindInteger(i4, 0);
                                sQLitePreparedStatement.bindInteger(i5, 0);
                                sQLitePreparedStatement.bindInteger(i3, dx9Var.e);
                                sQLitePreparedStatement.bindLong(9, 0L);
                                sQLitePreparedStatement.bindLong(10, dx9Var.f);
                                sQLitePreparedStatement.bindLong(11, dx9Var.g);
                                sQLitePreparedStatement.bindLong(12, dx9Var.h);
                                sQLitePreparedStatement.step();
                                i9++;
                                i8 = i10;
                                i3 = 8;
                                i4 = 6;
                                i5 = 7;
                            } catch (Exception e2) {
                                e = e2;
                                z = true;
                                ed4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                hl.d3(new cx9(ex9Var, b));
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
                hl.d3(new cx9(ex9Var, b));
                return;
            case 8:
                jz9 jz9Var = (jz9) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                jz9Var.q = arrayList3;
                jz9Var.r = hashMap;
                jz9Var.s = true;
                jz9Var.a.X1(arrayList3);
                return;
            case 9:
                rz9 rz9Var = (rz9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                int i11 = rz9Var.d;
                for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                    yq3 q = yq3.q(i11);
                    a77 a77Var = (a77) arrayList4.get(i12);
                    if (a77Var != null && a77Var.F0() != null) {
                        hl.d3(new vq3(q, a77Var.F0(), a77Var, (byte) 1));
                    }
                }
                if (!arrayList5.isEmpty()) {
                    yq3.q(i11).j(arrayList5);
                }
                rz9Var.P = false;
                rz9Var.d(true);
                return;
            case 10:
                z0a z0aVar = (z0a) this.b;
                gk3 gk3Var = (gk3) this.c;
                jw5 jw5Var = (jw5) this.d;
                if (wec.h(z0aVar.L0.K0).p()) {
                    gk3Var.getMessagesController().n0(true);
                    z0aVar.S();
                    e31.b0(gk3Var).c(xd6.M0(2131754481, null)).j();
                } else {
                    new io8((e) gk3Var, 3, true).show();
                }
                jw5Var.v();
                return;
            case 11:
                o1a o1aVar = (o1a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    o1aVar.getMessagesController().f4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                o1aVar.getMessagesStorage().X1(encryptedChat2);
                lq7 notificationCenter = o1aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(36, objArr);
                return;
            case 12:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                hm1 hm1Var = (hm1) this.c;
                a77 a77Var2 = (a77) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (hm1Var != null) {
                    hm1Var.run();
                }
                st stVar = secretMediaViewer.e;
                if (stVar != null) {
                    stVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    v1a v1aVar = secretMediaViewer.n;
                    TLRPC.Message message2 = a77Var2.k;
                    long j2 = message2.destroyTimeMillis;
                    long j3 = message2.ttl;
                    int i13 = v1a.E;
                    v1aVar.e = false;
                    v1aVar.f = j2;
                    v1aVar.h = j3;
                    v1aVar.n.start();
                    v1aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || ef7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 13:
                kba kbaVar = (kba) this.b;
                String str6 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                kbaVar.w.remove(str6);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 14:
                aba abaVar = (aba) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.c;
                bba bbaVar = abaVar.b;
                kba kbaVar2 = bbaVar.q;
                kbaVar2.E.l(bbaVar.j);
                if (tL_error2 == null) {
                    kbaVar2.getNotificationCenter().k(lq7.v1, Long.valueOf(bbaVar.j));
                    return;
                } else {
                    kbaVar2.getNotificationCenter().k(lq7.v1, Long.valueOf(bbaVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 15:
                cba cbaVar = (cba) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z5 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                dba dbaVar = cbaVar.b;
                if (z5) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    dbaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = dbaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str7 = dbaVar.b;
                    if (str7 == null) {
                        str7 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str7;
                    dbaVar.d = document.mime_type;
                } else if (dbaVar.e) {
                    dbaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 16:
                mea meaVar = (mea) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.c;
                SessionsActivity sessionsActivity = meaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.q0();
                    qea qeaVar = sessionsActivity.a;
                    if (qeaVar != null) {
                        qeaVar.f();
                    }
                    sessionsActivity.o0(true);
                    return;
                }
                return;
            case 17:
                nea neaVar = (nea) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.c;
                SessionsActivity sessionsActivity2 = neaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.q0();
                    qea qeaVar2 = sessionsActivity2.a;
                    if (qeaVar2 != null) {
                        qeaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                pea peaVar = (pea) this.b;
                String str8 = (String) this.c;
                fa1 fa1Var = (fa1) this.d;
                try {
                    byte[] decode = Base64.decode(str8.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    peaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new bo7(peaVar, fa1Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    ed4.e("Failed to pass qr code auth", e4);
                    hl.d3(new oea(peaVar, (byte) 1));
                    fa1Var.run();
                    return;
                }
            case 19:
                yma ymaVar = (yma) this.b;
                String str9 = (String) this.c;
                e eVar = (e) this.d;
                eVar.showDialog(new ela(ymaVar.getContext(), str9, str9, ymaVar.I1, eVar));
                return;
            case 20:
                yma ymaVar2 = (yma) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                jw5 jw5Var2 = (jw5) this.d;
                jj.P(ymaVar2.getContext(), null, ymaVar2.I1, new oja(ymaVar2, storyItem));
                jw5Var2.v();
                return;
            case 21:
                mla mlaVar = (mla) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                yma ymaVar3 = mlaVar.r;
                mlaVar.n = 0;
                int b6 = mlaVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    ymaVar3.y1.getMessagesController().c4(messages_chats.chats, false);
                    mlaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    mlaVar.d.addAll(messages_chats.chats);
                } else {
                    mlaVar.h = true;
                }
                int i14 = 0;
                while (true) {
                    tla[] tlaVarArr = ymaVar3.n0;
                    if (i14 >= tlaVarArr.length) {
                        mlaVar.e = false;
                        mlaVar.f = true;
                        mlaVar.f();
                        return;
                    } else {
                        tla tlaVar = tlaVarArr[i14];
                        if (tlaVar.F == 6 && (dkaVar = tlaVar.h) != null && (mlaVar.f || b6 == 0)) {
                            ymaVar3.i(dkaVar, 0, null);
                        }
                        i14++;
                    }
                }
                break;
            case 22:
                rla rlaVar = (rla) this.b;
                String str10 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str11 = " ";
                e eVar2 = rlaVar.s.y1;
                String lowerCase = str10.trim().toLowerCase();
                byte b7 = 23;
                if (lowerCase.length() == 0) {
                    hl.d3(new oq9(rlaVar, new ArrayList(), new ArrayList(), b7));
                    return;
                }
                String S0 = xd6.D0().S0(lowerCase, true, false);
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
                        B1 = ((TLRPC.ChatParticipant) tLObject6).user_id;
                    } else {
                        if (tLObject6 instanceof TLRPC.ChannelParticipant) {
                            B1 = a77.B1(((TLRPC.ChannelParticipant) tLObject6).peer);
                        }
                        arrayList = arrayList6;
                        str = str11;
                        i16++;
                        arrayList6 = arrayList;
                        str11 = str;
                        z4 = true;
                    }
                    TLRPC.User X1 = eVar2.getMessagesController().X1(Long.valueOf(B1));
                    if (X1.id != eVar2.getUserConfig().e()) {
                        String lowerCase2 = jfc.r(X1).toLowerCase();
                        arrayList = arrayList6;
                        String S02 = xd6.D0().S0(lowerCase2, z4, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i17 = 0;
                        boolean z6 = false;
                        while (i17 < i15) {
                            String str12 = strArr[i17];
                            if (lowerCase2.startsWith(str12) || jl9.s(str11, str12, lowerCase2) || (S02 != null && (S02.startsWith(str12) || jl9.s(str11, str12, S02)))) {
                                i2 = i17;
                                z2 = true;
                            } else {
                                i2 = i17;
                                String p = jfc.p(X1);
                                z2 = (p == null || !p.startsWith(str12)) ? z6 : 2;
                            }
                            str = str11;
                            if (z2) {
                                if (z2) {
                                    arrayList7.add(hl.s0(X1.first_name, X1.last_name, str12));
                                } else {
                                    arrayList7.add(hl.s0("@" + jfc.p(X1), null, "@" + str12));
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
                hl.d3(new oq9((Object) rlaVar, (Object) arrayList7, (Object) arrayList8, (byte) 23));
                return;
            case 23:
                rla rlaVar2 = (rla) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                yma ymaVar4 = rlaVar2.s;
                if (ymaVar4.Y0) {
                    rlaVar2.d = arrayList9;
                    rlaVar2.r--;
                    if (!gd2.T(rlaVar2.n)) {
                        ArrayList arrayList11 = rlaVar2.e.g;
                        arrayList11.clear();
                        arrayList11.addAll(arrayList10);
                    }
                    if (rlaVar2.r == 0) {
                        int i18 = 0;
                        while (true) {
                            tla[] tlaVarArr2 = ymaVar4.n0;
                            if (i18 < tlaVarArr2.length) {
                                tla tlaVar2 = tlaVarArr2[i18];
                                if (tlaVar2.F == 7) {
                                    if (rlaVar2.h == 0) {
                                        tlaVar2.w.e(false, true);
                                    } else {
                                        ymaVar4.i(tlaVar2.h, 0, null);
                                    }
                                }
                                i18++;
                            }
                        }
                    }
                    rlaVar2.f();
                    return;
                }
                return;
            case 24:
                vla vlaVar = (vla) this.b;
                String str13 = (String) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                vlaVar.getClass();
                String lowerCase3 = str13.trim().toLowerCase();
                if (lowerCase3.length() == 0) {
                    hl.d3(new yaa(vlaVar, new ArrayList(), b4));
                    return;
                }
                String S03 = xd6.D0().S0(lowerCase3, true, false);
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
                    a77 a77Var3 = (a77) arrayList12.get(i20);
                    int i21 = 0;
                    while (true) {
                        if (i21 < i19) {
                            String str14 = strArr2[i21];
                            String I0 = a77Var3.I0();
                            if (I0 != null && I0.length() != 0) {
                                if (I0.toLowerCase().contains(str14)) {
                                    arrayList13.add(a77Var3);
                                } else if (vlaVar.r == 4) {
                                    int i22 = a77Var3.D;
                                    TLRPC.Message message3 = a77Var3.k;
                                    TLRPC.Document document2 = i22 == 0 ? a77.n1(message3).webpage.document : a77.n1(message3).document;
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
                                        arrayList13.add(a77Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i21++;
                        }
                    }
                }
                hl.d3(new yaa(vlaVar, arrayList13, b4));
                return;
            case 25:
                nta ntaVar = (nta) this.b;
                w86 w86Var = (w86) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                u86 u86Var = ntaVar.H;
                if (u86Var == null || ntaVar.I != w86Var) {
                    return;
                }
                u86Var.a(clickableSpan);
                ntaVar.I = null;
                ntaVar.y.e(true);
                return;
            case 26:
                sya syaVar = (sya) this.b;
                Long l = (Long) this.c;
                syaVar.d2(l.longValue(), new jp7(syaVar, l, (ty4[]) this.d, b2));
                return;
            case 27:
                sya syaVar2 = (sya) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                a77 a77Var4 = (a77) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject7;
                ef7.s1(syaVar2.a).j4(messages_messages.users, false);
                ef7.s1(syaVar2.a).c4(messages_messages.chats, false);
                syaVar2.H2 = true;
                syaVar2.G2 = false;
                if (syaVar2.k3 != null && (message = a77Var4.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                syaVar2.m2(a77Var4, null);
                return;
            case 28:
                sya syaVar3 = (sya) this.b;
                m01 m01Var = (m01) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                m01Var.c(false);
                tL_starGiftUnique.flags &= -17;
                tL_starGiftUnique.resale_ton_only = false;
                tL_starGiftUnique.resell_amount = null;
                syaVar3.a2.setResellPrice(oj.j(0L, pj.a));
                fx8 fx8Var = syaVar3.i3;
                if (fx8Var != null) {
                    fx8Var.run();
                }
                syaVar3.j().Q(R.raw.contact_check, 36, xd6.a0(null, null, 2131749973, syaVar3.t1())).j();
                return;
            default:
                sya syaVar4 = (sya) this.b;
                m01 m01Var2 = (m01) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                m01Var2.c(false);
                syaVar4.j().g0(tL_error6, false);
                return;
        }
    }

    public /* synthetic */ oq9(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tL_error;
        this.c = tLObject;
    }
}
