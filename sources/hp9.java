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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hp9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0769  */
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
        xia xiaVar;
        long B1;
        ArrayList arrayList;
        String str;
        int i2;
        boolean z2;
        boolean z3;
        String str2;
        TLRPC.Message message;
        int i3 = 6;
        int i4 = 7;
        int i5 = 4;
        byte b2 = 11;
        byte b3 = 8;
        byte b4 = 3;
        String str3 = null;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                ip9 ip9Var = (ip9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str4 = ip9Var.b;
                int i6 = ip9Var.a;
                if (tLObject != null) {
                    ot6.d0(i6).k1(str4, (TLRPC.Document) tLObject, false);
                } else {
                    ip9Var.a();
                    ot6.d0(i6).k1(str4, null, true);
                    if (tL_error != null) {
                        ep7.f(i6).d(new ep9(ip9Var, tL_error, b4));
                    }
                }
                ip9Var.a();
                return;
            case 1:
                hq9 hq9Var = (hq9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    hq9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 2:
                tr9 tr9Var = (tr9) this.b;
                pr9 pr9Var = (pr9) this.c;
                File file = (File) this.d;
                qr9 qr9Var = tr9Var.e;
                long j = pr9Var.a;
                wmb wmbVar = (wmb) qr9Var;
                synchronized (wmbVar) {
                    if (wmbVar.d) {
                        return;
                    }
                    wmbVar.c.put(Long.valueOf(j), new umb(file));
                    return;
                }
            case 3:
                tr9 tr9Var2 = (tr9) this.b;
                lq9 lq9Var = (lq9) this.c;
                File file2 = (File) this.d;
                Handler handler = tr9Var2.i;
                try {
                    lq9Var.c(file2);
                    tr9Var2.g();
                    long h = lq9Var.h();
                    tr9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + tr9.f(tr9Var2.O));
                    handler.post(new hr9(tr9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new gr9(tr9Var2, e, b4));
                    return;
                }
            case 4:
                ot9 ot9Var = (ot9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str5 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        ot9Var.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                ot9Var.i(str5, true);
                return;
            case 5:
                ot9 ot9Var2 = (ot9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    ot9Var2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 6:
                au9 au9Var = (au9) this.b;
                zt9 zt9Var = (zt9) this.c;
                Runnable runnable = (Runnable) this.d;
                if (au9Var.g != zt9Var) {
                    au9Var.g = zt9Var;
                    b74 b74Var = au9Var.f;
                    if (b74Var != null) {
                        b74Var.r1((!au9Var.o || zt9Var == null) ? null : zt9Var.getSurface());
                        if (zt9Var != null) {
                            b74 b74Var2 = au9Var.f;
                            b74Var2.y1();
                            xic xicVar = b74Var2.k0;
                            int i7 = xicVar.a;
                            if (i7 > 0 && (i = xicVar.b) > 0) {
                                zt9Var.a(i7, i);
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
                wv9 wv9Var = (wv9) this.b;
                rg7 rg7Var = (rg7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = rg7Var.b;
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
                                vv9 vv9Var = (vv9) arrayList2.get(i9);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindLong(1, vv9Var.a);
                                int i10 = i8;
                                sQLitePreparedStatement.bindInteger(i10, vv9Var.c());
                                sQLitePreparedStatement.bindInteger(3, vv9Var.c);
                                sQLitePreparedStatement.bindInteger(i5, vv9Var.b ? i9 : 999);
                                sQLitePreparedStatement.bindInteger(5, vv9Var.i ? 1 : 0);
                                sQLitePreparedStatement.bindInteger(i3, 0);
                                sQLitePreparedStatement.bindInteger(i4, 0);
                                sQLitePreparedStatement.bindInteger(8, vv9Var.e);
                                sQLitePreparedStatement.bindLong(9, 0L);
                                sQLitePreparedStatement.bindLong(10, vv9Var.f);
                                sQLitePreparedStatement.bindLong(11, vv9Var.g);
                                sQLitePreparedStatement.bindLong(12, vv9Var.h);
                                sQLitePreparedStatement.step();
                                i9++;
                                i8 = i10;
                                i3 = 6;
                                i4 = 7;
                                i5 = 4;
                            } catch (Exception e2) {
                                e = e2;
                                z = true;
                                yc4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                gl.d3(new uv9(wv9Var, b));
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
                gl.d3(new uv9(wv9Var, b));
                return;
            case 8:
                cy9 cy9Var = (cy9) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                cy9Var.q = arrayList3;
                cy9Var.r = hashMap;
                cy9Var.s = true;
                cy9Var.a.X1(arrayList3);
                return;
            case 9:
                ky9 ky9Var = (ky9) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                int i11 = ky9Var.d;
                for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                    vq3 q = vq3.q(i11);
                    y57 y57Var = (y57) arrayList4.get(i12);
                    if (y57Var != null && y57Var.F0() != null) {
                        gl.d3(new sq3(q, y57Var.F0(), y57Var, (byte) 1));
                    }
                }
                if (!arrayList5.isEmpty()) {
                    vq3.q(i11).j(arrayList5);
                }
                ky9Var.P = false;
                ky9Var.d(true);
                return;
            case 10:
                sz9 sz9Var = (sz9) this.b;
                dk3 dk3Var = (dk3) this.c;
                gv5 gv5Var = (gv5) this.d;
                if (pdc.h(sz9Var.L0.K0).p()) {
                    dk3Var.getMessagesController().n0(true);
                    sz9Var.S();
                    e31.b0(dk3Var).c(sc6.M0(2131754481, null)).j();
                } else {
                    new an8((e) dk3Var, 3, true).show();
                }
                gv5Var.v();
                return;
            case 11:
                h0a h0aVar = (h0a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    h0aVar.getMessagesController().f4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                h0aVar.getMessagesStorage().X1(encryptedChat2);
                ep7 notificationCenter = h0aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(36, objArr);
                return;
            case 12:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                hm1 hm1Var = (hm1) this.c;
                y57 y57Var2 = (y57) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (hm1Var != null) {
                    hm1Var.run();
                }
                st stVar = secretMediaViewer.e;
                if (stVar != null) {
                    stVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    o0a o0aVar = secretMediaViewer.n;
                    TLRPC.Message message2 = y57Var2.k;
                    long j2 = message2.destroyTimeMillis;
                    long j3 = message2.ttl;
                    int i13 = o0a.E;
                    o0aVar.e = false;
                    o0aVar.f = j2;
                    o0aVar.h = j3;
                    o0aVar.n.start();
                    o0aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || ce7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 13:
                eaa eaaVar = (eaa) this.b;
                String str6 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                eaaVar.w.remove(str6);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 14:
                t9a t9aVar = (t9a) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.c;
                u9a u9aVar = t9aVar.b;
                eaa eaaVar2 = u9aVar.q;
                eaaVar2.E.l(u9aVar.j);
                if (tL_error2 == null) {
                    eaaVar2.getNotificationCenter().k(ep7.v1, Long.valueOf(u9aVar.j));
                    return;
                } else {
                    eaaVar2.getNotificationCenter().k(ep7.v1, Long.valueOf(u9aVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 15:
                v9a v9aVar = (v9a) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z5 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                w9a w9aVar = v9aVar.b;
                if (z5) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    w9aVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = w9aVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str7 = w9aVar.b;
                    if (str7 == null) {
                        str7 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str7;
                    w9aVar.d = document.mime_type;
                } else if (w9aVar.e) {
                    w9aVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 16:
                gda gdaVar = (gda) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.c;
                SessionsActivity sessionsActivity = gdaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.p0();
                    kda kdaVar = sessionsActivity.a;
                    if (kdaVar != null) {
                        kdaVar.f();
                    }
                    sessionsActivity.n0(true);
                    return;
                }
                return;
            case 17:
                hda hdaVar = (hda) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.c;
                SessionsActivity sessionsActivity2 = hdaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.p0();
                    kda kdaVar2 = sessionsActivity2.a;
                    if (kdaVar2 != null) {
                        kdaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                jda jdaVar = (jda) this.b;
                String str8 = (String) this.c;
                fa1 fa1Var = (fa1) this.d;
                try {
                    byte[] decode = Base64.decode(str8.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    jdaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new zm7(jdaVar, fa1Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    yc4.e("Failed to pass qr code auth", e4);
                    gl.d3(new ida(jdaVar, (byte) 1));
                    fa1Var.run();
                    return;
                }
            case 19:
                sla slaVar = (sla) this.b;
                String str9 = (String) this.c;
                e eVar = (e) this.d;
                eVar.showDialog(new yja(slaVar.getContext(), str9, str9, slaVar.I1, eVar));
                return;
            case 20:
                sla slaVar2 = (sla) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                gv5 gv5Var2 = (gv5) this.d;
                ij.P(slaVar2.getContext(), null, slaVar2.I1, new iia(slaVar2, storyItem));
                gv5Var2.v();
                return;
            case 21:
                gka gkaVar = (gka) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                sla slaVar3 = gkaVar.r;
                gkaVar.n = 0;
                int b5 = gkaVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    slaVar3.y1.getMessagesController().c4(messages_chats.chats, false);
                    gkaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    gkaVar.d.addAll(messages_chats.chats);
                } else {
                    gkaVar.h = true;
                }
                int i14 = 0;
                while (true) {
                    nka[] nkaVarArr = slaVar3.n0;
                    if (i14 >= nkaVarArr.length) {
                        gkaVar.e = false;
                        gkaVar.f = true;
                        gkaVar.f();
                        return;
                    } else {
                        nka nkaVar = nkaVarArr[i14];
                        if (nkaVar.F == 6 && (xiaVar = nkaVar.h) != null && (gkaVar.f || b5 == 0)) {
                            slaVar3.i(xiaVar, 0, null);
                        }
                        i14++;
                    }
                }
                break;
            case 22:
                lka lkaVar = (lka) this.b;
                String str10 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str11 = " ";
                e eVar2 = lkaVar.s.y1;
                String lowerCase = str10.trim().toLowerCase();
                byte b6 = 23;
                if (lowerCase.length() == 0) {
                    gl.d3(new hp9(lkaVar, new ArrayList(), new ArrayList(), b6));
                    return;
                }
                String S0 = sc6.D0().S0(lowerCase, true, false);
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
                            B1 = y57.B1(((TLRPC.ChannelParticipant) tLObject6).peer);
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
                        String lowerCase2 = cec.r(X1).toLowerCase();
                        arrayList = arrayList6;
                        String S02 = sc6.D0().S0(lowerCase2, z4, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i17 = 0;
                        boolean z6 = false;
                        while (i17 < i15) {
                            String str12 = strArr[i17];
                            if (lowerCase2.startsWith(str12) || ck9.t(str11, str12, lowerCase2) || (S02 != null && (S02.startsWith(str12) || ck9.t(str11, str12, S02)))) {
                                i2 = i17;
                                z2 = true;
                            } else {
                                i2 = i17;
                                String p = cec.p(X1);
                                z2 = (p == null || !p.startsWith(str12)) ? z6 : 2;
                            }
                            str = str11;
                            if (z2) {
                                if (z2) {
                                    arrayList7.add(gl.s0(X1.first_name, X1.last_name, str12));
                                } else {
                                    arrayList7.add(gl.s0("@" + cec.p(X1), null, "@" + str12));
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
                gl.d3(new hp9((Object) lkaVar, (Object) arrayList7, (Object) arrayList8, (byte) 23));
                return;
            case 23:
                lka lkaVar2 = (lka) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                sla slaVar4 = lkaVar2.s;
                if (slaVar4.Y0) {
                    lkaVar2.d = arrayList9;
                    lkaVar2.r--;
                    if (!fd2.T(lkaVar2.n)) {
                        ArrayList arrayList11 = lkaVar2.e.g;
                        arrayList11.clear();
                        arrayList11.addAll(arrayList10);
                    }
                    if (lkaVar2.r == 0) {
                        int i18 = 0;
                        while (true) {
                            nka[] nkaVarArr2 = slaVar4.n0;
                            if (i18 < nkaVarArr2.length) {
                                nka nkaVar2 = nkaVarArr2[i18];
                                if (nkaVar2.F == 7) {
                                    if (lkaVar2.h == 0) {
                                        nkaVar2.w.e(false, true);
                                    } else {
                                        slaVar4.i(nkaVar2.h, 0, null);
                                    }
                                }
                                i18++;
                            }
                        }
                    }
                    lkaVar2.f();
                    return;
                }
                return;
            case 24:
                pka pkaVar = (pka) this.b;
                String str13 = (String) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                pkaVar.getClass();
                String lowerCase3 = str13.trim().toLowerCase();
                if (lowerCase3.length() == 0) {
                    gl.d3(new x9a(pkaVar, new ArrayList(), b2));
                    return;
                }
                String S03 = sc6.D0().S0(lowerCase3, true, false);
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
                    y57 y57Var3 = (y57) arrayList12.get(i20);
                    int i21 = 0;
                    while (true) {
                        if (i21 < i19) {
                            String str14 = strArr2[i21];
                            String I0 = y57Var3.I0();
                            if (I0 != null && I0.length() != 0) {
                                if (I0.toLowerCase().contains(str14)) {
                                    arrayList13.add(y57Var3);
                                } else if (pkaVar.r == 4) {
                                    int i22 = y57Var3.D;
                                    TLRPC.Message message3 = y57Var3.k;
                                    TLRPC.Document document2 = i22 == 0 ? y57.n1(message3).webpage.document : y57.n1(message3).document;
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
                                        arrayList13.add(y57Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i21++;
                        }
                    }
                }
                gl.d3(new x9a(pkaVar, arrayList13, b2));
                return;
            case 25:
                fsa fsaVar = (fsa) this.b;
                t76 t76Var = (t76) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                r76 r76Var = fsaVar.H;
                if (r76Var == null || fsaVar.I != t76Var) {
                    return;
                }
                r76Var.a(clickableSpan);
                fsaVar.I = null;
                fsaVar.y.e(true);
                return;
            case 26:
                kxa kxaVar = (kxa) this.b;
                Long l = (Long) this.c;
                kxaVar.d2(l.longValue(), new uu7(kxaVar, l, (yx4[]) this.d, b3));
                return;
            case 27:
                kxa kxaVar2 = (kxa) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                y57 y57Var4 = (y57) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject7;
                ce7.s1(kxaVar2.a).j4(messages_messages.users, false);
                ce7.s1(kxaVar2.a).c4(messages_messages.chats, false);
                kxaVar2.H2 = true;
                kxaVar2.G2 = false;
                if (kxaVar2.k3 != null && (message = y57Var4.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                kxaVar2.m2(y57Var4, null);
                return;
            case 28:
                kxa kxaVar3 = (kxa) this.b;
                m01 m01Var = (m01) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                m01Var.c(false);
                tL_starGiftUnique.flags &= -17;
                tL_starGiftUnique.resale_ton_only = false;
                tL_starGiftUnique.resell_amount = null;
                kxaVar3.a2.setResellPrice(nj.j(0L, oj.a));
                wv8 wv8Var = kxaVar3.i3;
                if (wv8Var != null) {
                    wv8Var.run();
                }
                kxaVar3.j().Q(R.raw.contact_check, 36, sc6.a0(null, null, 2131749973, kxaVar3.t1())).j();
                return;
            default:
                kxa kxaVar4 = (kxa) this.b;
                m01 m01Var2 = (m01) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                m01Var2.c(false);
                kxaVar4.j().g0(tL_error6, false);
                return;
        }
    }

    public /* synthetic */ hp9(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tL_error;
        this.c = tLObject;
    }
}
