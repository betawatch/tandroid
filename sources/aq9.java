// default package

import android.os.Handler;
import android.os.HandlerThread;
import android.text.PrecomputedText;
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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ aq9(Object obj, Object obj2, q06 q06Var, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = q06Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0698  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        SQLitePreparedStatement sQLitePreparedStatement;
        byte b;
        char c;
        qpa qpaVar;
        long C1;
        ArrayList arrayList;
        String str;
        int i2;
        boolean z2;
        boolean z3;
        String str2;
        byte b2 = 23;
        byte b3 = 3;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        boolean z4 = true;
        boolean z5 = true;
        boolean z6 = true;
        switch (this.a) {
            case 0:
                gr9 gr9Var = (gr9) this.b;
                q06 q06Var = (q06) this.c;
                pu9 pu9Var = (pu9) this.d;
                if (gr9Var.s4 == q06Var) {
                    gr9Var.s4 = null;
                    if (gr9Var.L3 && gr9Var.r4 == pu9Var && !pu9Var.I.isEmpty()) {
                        gr9Var.P2();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gr9 gr9Var2 = (gr9) this.b;
                wl0 wl0Var = (wl0) this.c;
                wl0 wl0Var2 = (wl0) this.d;
                ArrayList arrayList2 = gr9Var2.y4;
                uq9 uq9Var = gr9Var2.w3;
                if (uq9Var == null || wl0Var == null || wl0Var2 == null) {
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
                        uq9Var.W(i3, ev9.l((TL_iv.RichText) gr9Var2.v3.get(Long.valueOf(j))));
                    } else {
                        uq9Var.W(i3, cv9.y(wl0Var3.b));
                    }
                }
                uq9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 2:
                ((gr9) this.b).k5((wl0) this.c, (String) this.d);
                return;
            case 3:
                xu9 xu9Var = (xu9) this.b;
                wl0 wl0Var4 = (wl0) this.c;
                bv9 bv9Var = (bv9) this.d;
                zu9 zu9Var = xu9Var.a.E;
                if (zu9Var != null) {
                    ((qq9) zu9Var).d(wl0Var4, bv9Var.a, bv9Var.b, bv9Var.c, bv9Var.d, bv9Var.e);
                    return;
                }
                return;
            case 4:
                sv9 sv9Var = (sv9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str3 = sv9Var.b;
                int i4 = sv9Var.a;
                if (tLObject != null) {
                    my6.d0(i4).k1(str3, (TLRPC.Document) tLObject, false);
                } else {
                    sv9Var.a();
                    my6.d0(i4).k1(str3, null, true);
                    if (tL_error != null) {
                        ov7.f(i4).d(new ak9(sv9Var, tL_error, b2));
                    }
                }
                sv9Var.a();
                return;
            case 5:
                sw9 sw9Var = (sw9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    sw9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 6:
                cy9 cy9Var = (cy9) this.b;
                yx9 yx9Var = (yx9) this.c;
                File file = (File) this.d;
                zx9 zx9Var = cy9Var.e;
                long j2 = yx9Var.a;
                eub eubVar = (eub) zx9Var;
                synchronized (eubVar) {
                    if (eubVar.d) {
                        return;
                    }
                    eubVar.c.put(Long.valueOf(j2), new cub(file));
                    return;
                }
            case 7:
                cy9 cy9Var2 = (cy9) this.b;
                ww9 ww9Var = (ww9) this.c;
                File file2 = (File) this.d;
                Handler handler = cy9Var2.i;
                try {
                    ww9Var.c(file2);
                    cy9Var2.g();
                    long h = ww9Var.h();
                    cy9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + cy9.f(cy9Var2.O));
                    handler.post(new qx9(cy9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new px9(cy9Var2, e, b3));
                    return;
                }
            case 8:
                zz9 zz9Var = (zz9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str4 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        zz9Var.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                zz9Var.i(str4, true);
                return;
            case 9:
                zz9 zz9Var2 = (zz9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    zz9Var2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 10:
                l0a l0aVar = (l0a) this.b;
                k0a k0aVar = (k0a) this.c;
                Runnable runnable = (Runnable) this.d;
                if (l0aVar.g != k0aVar) {
                    l0aVar.g = k0aVar;
                    o94 o94Var = l0aVar.f;
                    if (o94Var != null) {
                        o94Var.r1((!l0aVar.o || k0aVar == null) ? null : k0aVar.getSurface());
                        if (k0aVar != null) {
                            o94 o94Var2 = l0aVar.f;
                            o94Var2.y1();
                            iqc iqcVar = o94Var2.k0;
                            int i5 = iqcVar.a;
                            if (i5 > 0 && (i = iqcVar.b) > 0) {
                                k0aVar.a(i5, i);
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
                h2a h2aVar = (h2a) this.b;
                wl7 wl7Var = (wl7) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = wl7Var.b;
                try {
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
                                g2a g2aVar = (g2a) arrayList3.get(i7);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindLong(1, g2aVar.a);
                                int i8 = i6;
                                sQLitePreparedStatement.bindInteger(i8, g2aVar.c());
                                sQLitePreparedStatement.bindInteger(3, g2aVar.c);
                                sQLitePreparedStatement.bindInteger(4, g2aVar.b ? i7 : 999);
                                sQLitePreparedStatement.bindInteger(5, g2aVar.i ? 1 : 0);
                                sQLitePreparedStatement.bindInteger(6, 0);
                                sQLitePreparedStatement.bindInteger(7, 0);
                                sQLitePreparedStatement.bindInteger(8, g2aVar.e);
                                sQLitePreparedStatement.bindLong(9, 0L);
                                sQLitePreparedStatement.bindLong(10, g2aVar.f);
                                sQLitePreparedStatement.bindLong(11, g2aVar.g);
                                sQLitePreparedStatement.bindLong(12, g2aVar.h);
                                sQLitePreparedStatement.step();
                                i7++;
                                i6 = i8;
                            } catch (Exception e2) {
                                e = e2;
                                z = true;
                                zf4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                bm.f3(new f2a(h2aVar, b));
                                return;
                            }
                        }
                        sQLitePreparedStatement.dispose();
                        sQLitePreparedStatement.dispose();
                        b = 1;
                    } catch (Throwable th) {
                        th = th;
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                    sQLitePreparedStatement = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLitePreparedStatement2 = null;
                    if (sQLitePreparedStatement2 != null) {
                    }
                    throw th;
                }
                bm.f3(new f2a(h2aVar, b));
                return;
            case 12:
                m4a m4aVar = (m4a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                m4aVar.q = arrayList4;
                m4aVar.r = hashMap;
                m4aVar.s = true;
                m4aVar.a.l2(arrayList4);
                return;
            case 13:
                u4a u4aVar = (u4a) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                int i9 = u4aVar.d;
                for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                    it3 q = it3.q(i9);
                    xa7 xa7Var = (xa7) arrayList5.get(i10);
                    if (xa7Var != null && xa7Var.F0() != null) {
                        bm.f3(new ft3(q, xa7Var.F0(), xa7Var, (byte) 1));
                    }
                }
                if (!arrayList6.isEmpty()) {
                    it3.q(i9).j(arrayList6);
                }
                u4aVar.P = false;
                u4aVar.d(true);
                return;
            case 14:
                z5a z5aVar = (z5a) this.b;
                nm3 nm3Var = (nm3) this.d;
                q06 q06Var2 = (q06) this.c;
                if (wkc.h(z5aVar.L0.K0).p()) {
                    nm3Var.getMessagesController().n0(true);
                    z5aVar.S();
                    m41.b0(nm3Var).c(fi6.M0(2131754481, null)).j();
                } else {
                    new ot8((e) nm3Var, 3, true).show();
                }
                q06Var2.v();
                return;
            case 15:
                p6a p6aVar = (p6a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    p6aVar.getMessagesController().g4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                p6aVar.getMessagesStorage().Z1(encryptedChat2);
                ov7 notificationCenter = p6aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(38, objArr);
                return;
            case 16:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                nn1 nn1Var = (nn1) this.c;
                xa7 xa7Var2 = (xa7) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (nn1Var != null) {
                    nn1Var.run();
                }
                j7a j7aVar = secretMediaViewer.e;
                if (j7aVar != null) {
                    j7aVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    w6a w6aVar = secretMediaViewer.n;
                    TLRPC.Message message = xa7Var2.k;
                    long j3 = message.destroyTimeMillis;
                    long j4 = message.ttl;
                    int i11 = w6a.E;
                    w6aVar.e = false;
                    w6aVar.f = j3;
                    w6aVar.h = j4;
                    w6aVar.n.start();
                    w6aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || ij7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 17:
                nga ngaVar = (nga) this.b;
                String str5 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ngaVar.w.remove(str5);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 18:
                dga dgaVar = (dga) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.d;
                ega egaVar = dgaVar.b;
                nga ngaVar2 = egaVar.q;
                ngaVar2.E.l(egaVar.j);
                if (tL_error2 == null) {
                    ngaVar2.getNotificationCenter().k(ov7.x1, Long.valueOf(egaVar.j));
                    return;
                } else {
                    ngaVar2.getNotificationCenter().k(ov7.x1, Long.valueOf(egaVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 19:
                fga fgaVar = (fga) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z7 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                gga ggaVar = fgaVar.b;
                if (z7) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    ggaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = ggaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str6 = ggaVar.b;
                    if (str6 == null) {
                        str6 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str6;
                    ggaVar.d = document.mime_type;
                } else if (ggaVar.e) {
                    ggaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 20:
                wja wjaVar = (wja) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = wjaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.s0();
                    aka akaVar = sessionsActivity.a;
                    if (akaVar != null) {
                        akaVar.f();
                    }
                    sessionsActivity.q0(true);
                    return;
                }
                return;
            case 21:
                xja xjaVar = (xja) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = xjaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.s0();
                    aka akaVar2 = sessionsActivity2.a;
                    if (akaVar2 != null) {
                        akaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                zja zjaVar = (zja) this.b;
                String str7 = (String) this.c;
                rb1 rb1Var = (rb1) this.d;
                try {
                    byte[] decode = Base64.decode(str7.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    zjaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new zr7(zjaVar, rb1Var, b2));
                    return;
                } catch (Exception e4) {
                    zf4.e("Failed to pass qr code auth", e4);
                    bm.f3(new yja(zjaVar, (byte) 1));
                    rb1Var.run();
                    return;
                }
            case 23:
                nsa nsaVar = (nsa) this.b;
                String str8 = (String) this.c;
                e eVar = (e) this.d;
                eVar.showDialog(new rqa(nsaVar.getContext(), str8, str8, nsaVar.I1, eVar));
                return;
            case 24:
                nsa nsaVar2 = (nsa) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                q06 q06Var3 = (q06) this.c;
                dk.P(nsaVar2.getContext(), null, nsaVar2.I1, new cpa(nsaVar2, storyItem));
                q06Var3.v();
                return;
            case 25:
                zqa zqaVar = (zqa) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                nsa nsaVar3 = zqaVar.r;
                zqaVar.n = 0;
                int b4 = zqaVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    nsaVar3.y1.getMessagesController().d4(messages_chats.chats, false);
                    zqaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    zqaVar.d.addAll(messages_chats.chats);
                } else {
                    zqaVar.h = true;
                }
                int i12 = 0;
                while (true) {
                    gra[] graVarArr = nsaVar3.n0;
                    if (i12 >= graVarArr.length) {
                        zqaVar.e = false;
                        zqaVar.f = true;
                        zqaVar.f();
                        return;
                    } else {
                        gra graVar = graVarArr[i12];
                        if (graVar.F == 6 && (qpaVar = graVar.h) != null && (zqaVar.f || b4 == 0)) {
                            nsaVar3.j(qpaVar, 0, null);
                        }
                        i12++;
                    }
                }
                break;
            case 26:
                era eraVar = (era) this.b;
                String str9 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                String str10 = " ";
                e eVar2 = eraVar.s.y1;
                String lowerCase = str9.trim().toLowerCase();
                byte b5 = 27;
                if (lowerCase.length() == 0) {
                    bm.f3(new aq9(eraVar, new ArrayList(), new ArrayList(), b5));
                    return;
                }
                String S0 = fi6.D0().S0(lowerCase, true, false);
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
                    TLObject tLObject6 = (TLObject) arrayList7.get(i14);
                    if (tLObject6 instanceof TLRPC.ChatParticipant) {
                        C1 = ((TLRPC.ChatParticipant) tLObject6).user_id;
                    } else {
                        if (tLObject6 instanceof TLRPC.ChannelParticipant) {
                            C1 = xa7.C1(((TLRPC.ChannelParticipant) tLObject6).peer);
                        }
                        arrayList = arrayList7;
                        str = str10;
                        i14++;
                        arrayList7 = arrayList;
                        str10 = str;
                        z4 = true;
                    }
                    TLRPC.User X1 = eVar2.getMessagesController().X1(Long.valueOf(C1));
                    if (X1.id != eVar2.getUserConfig().e()) {
                        String lowerCase2 = klc.r(X1).toLowerCase();
                        arrayList = arrayList7;
                        String S02 = fi6.D0().S0(lowerCase2, z4, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i15 = 0;
                        boolean z8 = false;
                        while (i15 < i13) {
                            String str11 = strArr[i15];
                            if (lowerCase2.startsWith(str11) || ms9.s(str10, str11, lowerCase2) || (S02 != null && (S02.startsWith(str11) || ms9.s(str10, str11, S02)))) {
                                i2 = i15;
                                z2 = true;
                            } else {
                                i2 = i15;
                                String p = klc.p(X1);
                                z2 = (p == null || !p.startsWith(str11)) ? z8 : 2;
                            }
                            str = str10;
                            if (z2) {
                                if (z2) {
                                    arrayList8.add(bm.s0(X1.first_name, X1.last_name, str11));
                                } else {
                                    arrayList8.add(bm.s0("@" + klc.p(X1), null, "@" + str11));
                                }
                                arrayList9.add(tLObject6);
                                i14++;
                                arrayList7 = arrayList;
                                str10 = str;
                                z4 = true;
                            } else {
                                z8 = z2;
                                i15 = i2 + 1;
                                str10 = str;
                            }
                        }
                        str = str10;
                        i14++;
                        arrayList7 = arrayList;
                        str10 = str;
                        z4 = true;
                    }
                    arrayList = arrayList7;
                    str = str10;
                    i14++;
                    arrayList7 = arrayList;
                    str10 = str;
                    z4 = true;
                }
                bm.f3(new aq9((Object) eraVar, (Object) arrayList8, (Object) arrayList9, (byte) 27));
                return;
            case 27:
                era eraVar2 = (era) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                nsa nsaVar4 = eraVar2.s;
                if (nsaVar4.Y0) {
                    eraVar2.d = arrayList10;
                    eraVar2.r--;
                    if (!bf2.T(eraVar2.n)) {
                        ArrayList arrayList12 = eraVar2.e.g;
                        arrayList12.clear();
                        arrayList12.addAll(arrayList11);
                    }
                    if (eraVar2.r == 0) {
                        int i16 = 0;
                        while (true) {
                            gra[] graVarArr2 = nsaVar4.n0;
                            if (i16 < graVarArr2.length) {
                                gra graVar2 = graVarArr2[i16];
                                if (graVar2.F == 7) {
                                    if (eraVar2.h == 0) {
                                        graVar2.w.e(false, true);
                                    } else {
                                        nsaVar4.j(graVar2.h, 0, null);
                                    }
                                }
                                i16++;
                            }
                        }
                    }
                    eraVar2.f();
                    return;
                }
                return;
            case 28:
                ira iraVar = (ira) this.b;
                String str12 = (String) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                iraVar.getClass();
                String lowerCase3 = str12.trim().toLowerCase();
                if (lowerCase3.length() == 0) {
                    bm.f3(new hra((Object) iraVar, (Object) new ArrayList(), (byte) (z6 ? 1 : 0)));
                    return;
                }
                String S03 = fi6.D0().S0(lowerCase3, true, false);
                if (!lowerCase3.equals(S03) && S03.length() != 0) {
                    sQLitePreparedStatement2 = S03;
                }
                int i17 = (sQLitePreparedStatement2 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i17];
                strArr2[0] = lowerCase3;
                if (sQLitePreparedStatement2 != null) {
                    strArr2[1] = sQLitePreparedStatement2;
                }
                ArrayList arrayList14 = new ArrayList();
                for (int i18 = 0; i18 < arrayList13.size(); i18++) {
                    xa7 xa7Var3 = (xa7) arrayList13.get(i18);
                    int i19 = 0;
                    while (true) {
                        if (i19 < i17) {
                            PrecomputedText precomputedText = strArr2[i19];
                            String J0 = xa7Var3.J0();
                            if (J0 != null && J0.length() != 0) {
                                if (J0.toLowerCase().contains(precomputedText)) {
                                    arrayList14.add(xa7Var3);
                                } else if (iraVar.r == 4) {
                                    int i20 = xa7Var3.D;
                                    TLRPC.Message message2 = xa7Var3.k;
                                    TLRPC.Document document2 = i20 == 0 ? xa7.o1(message2).webpage.document : xa7.o1(message2).document;
                                    int i21 = 0;
                                    while (true) {
                                        if (i21 < document2.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document2.attributes.get(i21);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str13 = documentAttribute.performer;
                                                z3 = str13 != null ? str13.toLowerCase().contains(precomputedText) : false;
                                                if (!z3 && (str2 = documentAttribute.title) != null) {
                                                    z3 = str2.toLowerCase().contains(precomputedText);
                                                }
                                            } else {
                                                i21++;
                                            }
                                        } else {
                                            z3 = false;
                                        }
                                    }
                                    if (z3) {
                                        arrayList14.add(xa7Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i19++;
                        }
                    }
                }
                bm.f3(new hra((Object) iraVar, (Object) arrayList14, (byte) (z5 ? 1 : 0)));
                return;
            default:
                rua ruaVar = (rua) this.b;
                boolean[] zArr = (boolean[]) this.c;
                xe7 xe7Var = (xe7) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                ruaVar.g = false;
                ruaVar.a();
                xe7Var.run();
                return;
        }
    }

    public /* synthetic */ aq9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
