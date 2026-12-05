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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ts9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ts9(Object obj, Object obj2, Object obj3, byte b) {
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
        hna hnaVar;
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
                us9 us9Var = (us9) this.b;
                kl0 kl0Var = (kl0) this.c;
                ys9 ys9Var = (ys9) this.d;
                ws9 ws9Var = us9Var.a.E;
                if (ws9Var != null) {
                    ((no9) ws9Var).d(kl0Var, ys9Var.a, ys9Var.b, ys9Var.c, ys9Var.d, ys9Var.e);
                    return;
                }
                return;
            case 1:
                ot9 ot9Var = (ot9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str4 = ot9Var.b;
                int i6 = ot9Var.a;
                if (tLObject != null) {
                    sw6.d0(i6).k1(str4, (TLRPC.Document) tLObject, false);
                } else {
                    ot9Var.a();
                    sw6.d0(i6).k1(str4, null, true);
                    if (tL_error != null) {
                        rt7.f(i6).d(new hi9(ot9Var, tL_error, (byte) 15));
                    }
                }
                ot9Var.a();
                return;
            case 2:
                ou9 ou9Var = (ou9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    ou9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 3:
                yv9 yv9Var = (yv9) this.b;
                uv9 uv9Var = (uv9) this.c;
                File file = (File) this.d;
                vv9 vv9Var = yv9Var.e;
                long j = uv9Var.a;
                srb srbVar = (srb) vv9Var;
                synchronized (srbVar) {
                    if (srbVar.d) {
                        return;
                    }
                    srbVar.c.put(Long.valueOf(j), new qrb(file));
                    return;
                }
            case 4:
                yv9 yv9Var2 = (yv9) this.b;
                su9 su9Var = (su9) this.c;
                File file2 = (File) this.d;
                Handler handler = yv9Var2.i;
                try {
                    su9Var.c(file2);
                    yv9Var2.g();
                    long h = su9Var.h();
                    yv9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + yv9.f(yv9Var2.O));
                    handler.post(new mv9(yv9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new lv9(yv9Var2, e, b4));
                    return;
                }
            case 5:
                wx9 wx9Var = (wx9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str5 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        wx9Var.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                wx9Var.i(str5, true);
                return;
            case 6:
                wx9 wx9Var2 = (wx9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    wx9Var2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 7:
                jy9 jy9Var = (jy9) this.b;
                iy9 iy9Var = (iy9) this.c;
                Runnable runnable = (Runnable) this.d;
                if (jy9Var.g != iy9Var) {
                    jy9Var.g = iy9Var;
                    t84 t84Var = jy9Var.f;
                    if (t84Var != null) {
                        t84Var.r1((!jy9Var.o || iy9Var == null) ? null : iy9Var.getSurface());
                        if (iy9Var != null) {
                            t84 t84Var2 = jy9Var.f;
                            t84Var2.y1();
                            ync yncVar = t84Var2.k0;
                            int i7 = yncVar.a;
                            if (i7 > 0 && (i = yncVar.b) > 0) {
                                iy9Var.a(i7, i);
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
                e0a e0aVar = (e0a) this.b;
                ak7 ak7Var = (ak7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = ak7Var.b;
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
                            d0a d0aVar = (d0a) arrayList2.get(i9);
                            executeFast2.requery();
                            executeFast2.bindLong(1, d0aVar.a);
                            int i10 = i8;
                            executeFast2.bindInteger(i10, d0aVar.c());
                            executeFast2.bindInteger(3, d0aVar.c);
                            executeFast2.bindInteger(4, d0aVar.b ? i9 : 999);
                            executeFast2.bindInteger(5, d0aVar.i ? 1 : 0);
                            executeFast2.bindInteger(i4, 0);
                            executeFast2.bindInteger(i5, 0);
                            executeFast2.bindInteger(i3, d0aVar.e);
                            executeFast2.bindLong(9, 0L);
                            executeFast2.bindLong(10, d0aVar.f);
                            executeFast2.bindLong(11, d0aVar.g);
                            executeFast2.bindLong(12, d0aVar.h);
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
                                ef4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                pl.e3(new c0a(e0aVar, b));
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
                pl.e3(new c0a(e0aVar, b));
                return;
            case 9:
                j2a j2aVar = (j2a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                j2aVar.q = arrayList3;
                j2aVar.r = hashMap;
                j2aVar.s = true;
                j2aVar.a.Y1(arrayList3);
                return;
            case 10:
                r2a r2aVar = (r2a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                int i11 = r2aVar.d;
                for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                    os3 q = os3.q(i11);
                    e97 e97Var = (e97) arrayList4.get(i12);
                    if (e97Var != null && e97Var.F0() != null) {
                        pl.e3(new ls3(q, e97Var.F0(), e97Var, (byte) 1));
                    }
                }
                if (!arrayList5.isEmpty()) {
                    os3.q(i11).j(arrayList5);
                }
                r2aVar.P = false;
                r2aVar.d(true);
                return;
            case 11:
                z3a z3aVar = (z3a) this.b;
                rl3 rl3Var = (rl3) this.c;
                ny5 ny5Var = (ny5) this.d;
                if (nic.h(z3aVar.L0.K0).p()) {
                    rl3Var.getMessagesController().n0(true);
                    z3aVar.S();
                    c41.b0(rl3Var).c(ag6.M0(2131754481, null)).j();
                } else {
                    new mr8((e) rl3Var, 3, true).show();
                }
                ny5Var.v();
                return;
            case 12:
                p4a p4aVar = (p4a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    p4aVar.getMessagesController().g4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                p4aVar.getMessagesStorage().Y1(encryptedChat2);
                rt7 notificationCenter = p4aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(38, objArr);
                return;
            case 13:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                gn1 gn1Var = (gn1) this.c;
                e97 e97Var2 = (e97) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (gn1Var != null) {
                    gn1Var.run();
                }
                fu fuVar = secretMediaViewer.e;
                if (fuVar != null) {
                    fuVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    w4a w4aVar = secretMediaViewer.n;
                    TLRPC.Message message2 = e97Var2.k;
                    long j2 = message2.destroyTimeMillis;
                    long j3 = message2.ttl;
                    int i13 = w4a.E;
                    w4aVar.e = false;
                    w4aVar.f = j2;
                    w4aVar.h = j3;
                    w4aVar.n.start();
                    w4aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || kh7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 14:
                kea keaVar = (kea) this.b;
                String str6 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                keaVar.w.remove(str6);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 15:
                aea aeaVar = (aea) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.d;
                bea beaVar = aeaVar.b;
                kea keaVar2 = beaVar.q;
                keaVar2.E.l(beaVar.j);
                if (tL_error2 == null) {
                    keaVar2.getNotificationCenter().k(rt7.x1, Long.valueOf(beaVar.j));
                    return;
                } else {
                    keaVar2.getNotificationCenter().k(rt7.x1, Long.valueOf(beaVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 16:
                cea ceaVar = (cea) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z5 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                dea deaVar = ceaVar.b;
                if (z5) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    deaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = deaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str7 = deaVar.b;
                    if (str7 == null) {
                        str7 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str7;
                    deaVar.d = document.mime_type;
                } else if (deaVar.e) {
                    deaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 17:
                nha nhaVar = (nha) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = nhaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.r0();
                    rha rhaVar = sessionsActivity.a;
                    if (rhaVar != null) {
                        rhaVar.f();
                    }
                    sessionsActivity.p0(true);
                    return;
                }
                return;
            case 18:
                oha ohaVar = (oha) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = ohaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.r0();
                    rha rhaVar2 = sessionsActivity2.a;
                    if (rhaVar2 != null) {
                        rhaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 19:
                qha qhaVar = (qha) this.b;
                String str8 = (String) this.c;
                eb1 eb1Var = (eb1) this.d;
                try {
                    byte[] decode = Base64.decode(str8.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    qhaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new cq7(qhaVar, eb1Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    ef4.e("Failed to pass qr code auth", e4);
                    pl.e3(new pha(qhaVar, (byte) 1));
                    eb1Var.run();
                    return;
                }
            case 20:
                bqa bqaVar = (bqa) this.b;
                String str9 = (String) this.c;
                e eVar = (e) this.d;
                eVar.showDialog(new ioa(bqaVar.getContext(), str9, str9, bqaVar.I1, eVar));
                return;
            case 21:
                bqa bqaVar2 = (bqa) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                ny5 ny5Var2 = (ny5) this.d;
                rj.P(bqaVar2.getContext(), null, bqaVar2.I1, new tma(bqaVar2, storyItem));
                ny5Var2.v();
                return;
            case 22:
                qoa qoaVar = (qoa) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                bqa bqaVar3 = qoaVar.r;
                qoaVar.n = 0;
                int b5 = qoaVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    bqaVar3.y1.getMessagesController().d4(messages_chats.chats, false);
                    qoaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    qoaVar.d.addAll(messages_chats.chats);
                } else {
                    qoaVar.h = true;
                }
                int i14 = 0;
                while (true) {
                    xoa[] xoaVarArr = bqaVar3.n0;
                    if (i14 >= xoaVarArr.length) {
                        qoaVar.e = false;
                        qoaVar.f = true;
                        qoaVar.f();
                        return;
                    } else {
                        xoa xoaVar = xoaVarArr[i14];
                        if (xoaVar.F == 6 && (hnaVar = xoaVar.h) != null && (qoaVar.f || b5 == 0)) {
                            bqaVar3.j(hnaVar, 0, null);
                        }
                        i14++;
                    }
                }
                break;
            case 23:
                voa voaVar = (voa) this.b;
                String str10 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str11 = " ";
                e eVar2 = voaVar.s.y1;
                String lowerCase = str10.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    pl.e3(new ts9(voaVar, new ArrayList(), new ArrayList(), b3));
                    return;
                }
                String S0 = ag6.D0().S0(lowerCase, true, false);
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
                            C1 = e97.C1(((TLRPC.ChannelParticipant) tLObject6).peer);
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
                        String lowerCase2 = bjc.r(X1).toLowerCase();
                        arrayList = arrayList6;
                        String S02 = ag6.D0().S0(lowerCase2, z4, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i17 = 0;
                        boolean z6 = false;
                        while (i17 < i15) {
                            String str12 = strArr[i17];
                            if (lowerCase2.startsWith(str12) || io9.s(str11, str12, lowerCase2) || (S02 != null && (S02.startsWith(str12) || io9.s(str11, str12, S02)))) {
                                i2 = i17;
                                z2 = true;
                            } else {
                                i2 = i17;
                                String p = bjc.p(X1);
                                z2 = (p == null || !p.startsWith(str12)) ? z6 : 2;
                            }
                            str = str11;
                            if (z2) {
                                if (z2) {
                                    arrayList7.add(pl.s0(X1.first_name, X1.last_name, str12));
                                } else {
                                    arrayList7.add(pl.s0("@" + bjc.p(X1), null, "@" + str12));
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
                pl.e3(new ts9(voaVar, arrayList7, arrayList8, (byte) 24));
                return;
            case 24:
                voa voaVar2 = (voa) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                bqa bqaVar4 = voaVar2.s;
                if (bqaVar4.Y0) {
                    voaVar2.d = arrayList9;
                    voaVar2.r--;
                    if (!ne2.T(voaVar2.n)) {
                        ArrayList arrayList11 = voaVar2.e.g;
                        arrayList11.clear();
                        arrayList11.addAll(arrayList10);
                    }
                    if (voaVar2.r == 0) {
                        int i18 = 0;
                        while (true) {
                            xoa[] xoaVarArr2 = bqaVar4.n0;
                            if (i18 < xoaVarArr2.length) {
                                xoa xoaVar2 = xoaVarArr2[i18];
                                if (xoaVar2.F == 7) {
                                    if (voaVar2.h == 0) {
                                        xoaVar2.w.e(false, true);
                                    } else {
                                        bqaVar4.j(xoaVar2.h, 0, null);
                                    }
                                }
                                i18++;
                            }
                        }
                    }
                    voaVar2.f();
                    return;
                }
                return;
            case 25:
                yoa yoaVar = (yoa) this.b;
                String str13 = (String) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                yoaVar.getClass();
                String lowerCase3 = str13.trim().toLowerCase();
                byte b6 = 23;
                if (lowerCase3.length() == 0) {
                    pl.e3(new r3a(yoaVar, new ArrayList(), b6));
                    return;
                }
                String S03 = ag6.D0().S0(lowerCase3, true, false);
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
                    e97 e97Var3 = (e97) arrayList12.get(i20);
                    int i21 = 0;
                    while (true) {
                        if (i21 < i19) {
                            String str14 = strArr2[i21];
                            String J0 = e97Var3.J0();
                            if (J0 != null && J0.length() != 0) {
                                if (J0.toLowerCase().contains(str14)) {
                                    arrayList13.add(e97Var3);
                                } else if (yoaVar.r == 4) {
                                    int i22 = e97Var3.D;
                                    TLRPC.Message message3 = e97Var3.k;
                                    TLRPC.Document document2 = i22 == 0 ? e97.o1(message3).webpage.document : e97.o1(message3).document;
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
                                        arrayList13.add(e97Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i21++;
                        }
                    }
                }
                pl.e3(new r3a(yoaVar, arrayList13, b6));
                return;
            case 26:
                gsa gsaVar = (gsa) this.b;
                boolean[] zArr = (boolean[]) this.c;
                fd7 fd7Var = (fd7) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                gsaVar.g = false;
                gsaVar.a();
                fd7Var.run();
                return;
            case 27:
                ywa ywaVar = (ywa) this.b;
                za6 za6Var = (za6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                xa6 xa6Var = ywaVar.H;
                if (xa6Var == null || ywaVar.I != za6Var) {
                    return;
                }
                xa6Var.a(clickableSpan);
                ywaVar.I = null;
                ywaVar.y.e(true);
                return;
            case 28:
                d2b d2bVar = (d2b) this.b;
                Long l = (Long) this.c;
                d2bVar.X1(l.longValue(), new xr7(d2bVar, l, (t05[]) this.d, b2));
                return;
            default:
                d2b d2bVar2 = (d2b) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                e97 e97Var4 = (e97) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject7;
                kh7.s1(d2bVar2.a).k4(messages_messages.users, false);
                kh7.s1(d2bVar2.a).d4(messages_messages.chats, false);
                d2bVar2.D2 = true;
                d2bVar2.C2 = false;
                if (d2bVar2.g3 != null && (message = e97Var4.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                d2bVar2.g2(e97Var4, null);
                return;
        }
    }
}
