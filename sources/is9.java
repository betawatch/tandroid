// default package

import android.os.Handler;
import android.os.HandlerThread;
import android.text.PrecomputedText;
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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class is9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ is9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:344:0x076e  */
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
        yla ylaVar;
        long B1;
        ArrayList arrayList;
        String str;
        int i2;
        boolean z2;
        boolean z3;
        String str2;
        TLRPC.Message message;
        byte b2 = 5;
        int i3 = 8;
        int i4 = 6;
        int i5 = 7;
        byte b3 = 9;
        byte b4 = 3;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                js9 js9Var = (js9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str3 = js9Var.b;
                int i6 = js9Var.a;
                if (tLObject != null) {
                    hw6.d0(i6).k1(str3, (TLRPC.Document) tLObject, false);
                } else {
                    js9Var.a();
                    hw6.d0(i6).k1(str3, null, true);
                    if (tL_error != null) {
                        es7.f(i6).d(new ap9(js9Var, tL_error, b2));
                    }
                }
                js9Var.a();
                return;
            case 1:
                jt9 jt9Var = (jt9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    jt9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 2:
                tu9 tu9Var = (tu9) this.b;
                pu9 pu9Var = (pu9) this.c;
                File file = (File) this.d;
                qu9 qu9Var = tu9Var.e;
                long j = pu9Var.a;
                fqb fqbVar = (fqb) qu9Var;
                synchronized (fqbVar) {
                    if (fqbVar.d) {
                        return;
                    }
                    fqbVar.c.put(Long.valueOf(j), new dqb(file));
                    return;
                }
            case 3:
                tu9 tu9Var2 = (tu9) this.b;
                nt9 nt9Var = (nt9) this.c;
                File file2 = (File) this.d;
                Handler handler = tu9Var2.i;
                try {
                    nt9Var.c(file2);
                    tu9Var2.g();
                    long h = nt9Var.h();
                    tu9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + tu9.f(tu9Var2.O));
                    handler.post(new hu9(tu9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new gu9(tu9Var2, e, b4));
                    return;
                }
            case 4:
                ow9 ow9Var = (ow9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str4 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        ow9Var.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                ow9Var.i(str4, true);
                return;
            case 5:
                ow9 ow9Var2 = (ow9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    ow9Var2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 6:
                bx9 bx9Var = (bx9) this.b;
                ax9 ax9Var = (ax9) this.c;
                Runnable runnable = (Runnable) this.d;
                if (bx9Var.g != ax9Var) {
                    bx9Var.g = ax9Var;
                    t84 t84Var = bx9Var.f;
                    if (t84Var != null) {
                        t84Var.r1((!bx9Var.o || ax9Var == null) ? null : ax9Var.getSurface());
                        if (ax9Var != null) {
                            t84 t84Var2 = bx9Var.f;
                            t84Var2.y1();
                            imc imcVar = t84Var2.k0;
                            int i7 = imcVar.a;
                            if (i7 > 0 && (i = imcVar.b) > 0) {
                                ax9Var.a(i7, i);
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
                xy9 xy9Var = (xy9) this.b;
                pj7 pj7Var = (pj7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
                try {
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
                                wy9 wy9Var = (wy9) arrayList2.get(i9);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindLong(1, wy9Var.a);
                                int i10 = i8;
                                sQLitePreparedStatement.bindInteger(i10, wy9Var.c());
                                sQLitePreparedStatement.bindInteger(3, wy9Var.c);
                                sQLitePreparedStatement.bindInteger(4, wy9Var.b ? i9 : 999);
                                sQLitePreparedStatement.bindInteger(5, wy9Var.i ? 1 : 0);
                                sQLitePreparedStatement.bindInteger(i4, 0);
                                sQLitePreparedStatement.bindInteger(i5, 0);
                                sQLitePreparedStatement.bindInteger(i3, wy9Var.e);
                                sQLitePreparedStatement.bindLong(9, 0L);
                                sQLitePreparedStatement.bindLong(10, wy9Var.f);
                                sQLitePreparedStatement.bindLong(11, wy9Var.g);
                                sQLitePreparedStatement.bindLong(12, wy9Var.h);
                                sQLitePreparedStatement.step();
                                i9++;
                                i8 = i10;
                                i3 = 8;
                                i4 = 6;
                                i5 = 7;
                            } catch (Exception e2) {
                                e = e2;
                                z = true;
                                ve4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                ol.d3(new vy9(xy9Var, b));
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
                ol.d3(new vy9(xy9Var, b));
                return;
            case 8:
                c1a c1aVar = (c1a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                c1aVar.q = arrayList3;
                c1aVar.r = hashMap;
                c1aVar.s = true;
                c1aVar.a.X1(arrayList3);
                return;
            case 9:
                l1a l1aVar = (l1a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                int i11 = l1aVar.d;
                for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                    ms3 q = ms3.q(i11);
                    t87 t87Var = (t87) arrayList4.get(i12);
                    if (t87Var != null && t87Var.F0() != null) {
                        ol.d3(new js3(q, t87Var.F0(), t87Var, (byte) 1));
                    }
                }
                if (!arrayList5.isEmpty()) {
                    ms3.q(i11).j(arrayList5);
                }
                l1aVar.P = false;
                l1aVar.d(true);
                return;
            case 10:
                s2a s2aVar = (s2a) this.b;
                rl3 rl3Var = (rl3) this.c;
                cy5 cy5Var = (cy5) this.d;
                if (ygc.h(s2aVar.L0.K0).p()) {
                    rl3Var.getMessagesController().n0(true);
                    s2aVar.S();
                    b41.b0(rl3Var).c(pf6.M0(2131754481, null)).j();
                } else {
                    new dq8((e) rl3Var, 3, true).show();
                }
                cy5Var.v();
                return;
            case 11:
                h3a h3aVar = (h3a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    h3aVar.getMessagesController().e4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                h3aVar.getMessagesStorage().X1(encryptedChat2);
                es7 notificationCenter = h3aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(36, objArr);
                return;
            case 12:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                gn1 gn1Var = (gn1) this.c;
                t87 t87Var2 = (t87) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (gn1Var != null) {
                    gn1Var.run();
                }
                eu euVar = secretMediaViewer.e;
                if (euVar != null) {
                    euVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    o3a o3aVar = secretMediaViewer.n;
                    TLRPC.Message message2 = t87Var2.k;
                    long j2 = message2.destroyTimeMillis;
                    long j3 = message2.ttl;
                    int i13 = o3a.E;
                    o3aVar.e = false;
                    o3aVar.f = j2;
                    o3aVar.h = j3;
                    o3aVar.n.start();
                    o3aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || zg7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 13:
                dda ddaVar = (dda) this.b;
                String str5 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ddaVar.w.remove(str5);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 14:
                tca tcaVar = (tca) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.c;
                uca ucaVar = tcaVar.b;
                dda ddaVar2 = ucaVar.q;
                ddaVar2.E.l(ucaVar.j);
                if (tL_error2 == null) {
                    ddaVar2.getNotificationCenter().k(es7.v1, Long.valueOf(ucaVar.j));
                    return;
                } else {
                    ddaVar2.getNotificationCenter().k(es7.v1, Long.valueOf(ucaVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 15:
                vca vcaVar = (vca) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z5 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                wca wcaVar = vcaVar.b;
                if (z5) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    wcaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = wcaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str6 = wcaVar.b;
                    if (str6 == null) {
                        str6 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str6;
                    wcaVar.d = document.mime_type;
                } else if (wcaVar.e) {
                    wcaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 16:
                gga ggaVar = (gga) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.c;
                SessionsActivity sessionsActivity = ggaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.r0();
                    kga kgaVar = sessionsActivity.a;
                    if (kgaVar != null) {
                        kgaVar.f();
                    }
                    sessionsActivity.p0(true);
                    return;
                }
                return;
            case 17:
                hga hgaVar = (hga) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.c;
                SessionsActivity sessionsActivity2 = hgaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.r0();
                    kga kgaVar2 = sessionsActivity2.a;
                    if (kgaVar2 != null) {
                        kgaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                jga jgaVar = (jga) this.b;
                String str7 = (String) this.c;
                db1 db1Var = (db1) this.d;
                try {
                    byte[] decode = Base64.decode(str7.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    jgaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new rp7(jgaVar, db1Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    ve4.e("Failed to pass qr code auth", e4);
                    ol.d3(new iga(jgaVar, (byte) 1));
                    db1Var.run();
                    return;
                }
            case 19:
                uoa uoaVar = (uoa) this.b;
                String str8 = (String) this.c;
                e eVar = (e) this.d;
                eVar.showDialog(new zma(uoaVar.getContext(), str8, str8, uoaVar.I1, eVar));
                return;
            case 20:
                uoa uoaVar2 = (uoa) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                cy5 cy5Var2 = (cy5) this.d;
                qj.P(uoaVar2.getContext(), null, uoaVar2.I1, new kla(uoaVar2, storyItem));
                cy5Var2.v();
                return;
            case 21:
                hna hnaVar = (hna) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                uoa uoaVar3 = hnaVar.r;
                hnaVar.n = 0;
                int b5 = hnaVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    uoaVar3.y1.getMessagesController().b4(messages_chats.chats, false);
                    hnaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    hnaVar.d.addAll(messages_chats.chats);
                } else {
                    hnaVar.h = true;
                }
                int i14 = 0;
                while (true) {
                    ona[] onaVarArr = uoaVar3.n0;
                    if (i14 >= onaVarArr.length) {
                        hnaVar.e = false;
                        hnaVar.f = true;
                        hnaVar.f();
                        return;
                    } else {
                        ona onaVar = onaVarArr[i14];
                        if (onaVar.F == 6 && (ylaVar = onaVar.h) != null && (hnaVar.f || b5 == 0)) {
                            uoaVar3.i(ylaVar, 0, null);
                        }
                        i14++;
                    }
                }
                break;
            case 22:
                mna mnaVar = (mna) this.b;
                String str9 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str10 = " ";
                e eVar2 = mnaVar.s.y1;
                String lowerCase = str9.trim().toLowerCase();
                byte b6 = 23;
                if (lowerCase.length() == 0) {
                    ol.d3(new is9(mnaVar, new ArrayList(), new ArrayList(), b6));
                    return;
                }
                String S0 = pf6.D0().S0(lowerCase, true, false);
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
                            B1 = t87.B1(((TLRPC.ChannelParticipant) tLObject6).peer);
                        }
                        arrayList = arrayList6;
                        str = str10;
                        i16++;
                        arrayList6 = arrayList;
                        str10 = str;
                        z4 = true;
                    }
                    TLRPC.User X1 = eVar2.getMessagesController().X1(Long.valueOf(B1));
                    if (X1.id != eVar2.getUserConfig().e()) {
                        String lowerCase2 = mhc.r(X1).toLowerCase();
                        arrayList = arrayList6;
                        String S02 = pf6.D0().S0(lowerCase2, z4, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i17 = 0;
                        boolean z6 = false;
                        while (i17 < i15) {
                            String str11 = strArr[i17];
                            if (lowerCase2.startsWith(str11) || dn9.t(str10, str11, lowerCase2) || (S02 != null && (S02.startsWith(str11) || dn9.t(str10, str11, S02)))) {
                                i2 = i17;
                                z2 = true;
                            } else {
                                i2 = i17;
                                String p = mhc.p(X1);
                                z2 = (p == null || !p.startsWith(str11)) ? z6 : 2;
                            }
                            str = str10;
                            if (z2) {
                                if (z2) {
                                    arrayList7.add(ol.s0(X1.first_name, X1.last_name, str11));
                                } else {
                                    arrayList7.add(ol.s0("@" + mhc.p(X1), null, "@" + str11));
                                }
                                arrayList8.add(tLObject6);
                                i16++;
                                arrayList6 = arrayList;
                                str10 = str;
                                z4 = true;
                            } else {
                                z6 = z2;
                                i17 = i2 + 1;
                                str10 = str;
                            }
                        }
                        str = str10;
                        i16++;
                        arrayList6 = arrayList;
                        str10 = str;
                        z4 = true;
                    }
                    arrayList = arrayList6;
                    str = str10;
                    i16++;
                    arrayList6 = arrayList;
                    str10 = str;
                    z4 = true;
                }
                ol.d3(new is9((Object) mnaVar, (Object) arrayList7, (Object) arrayList8, (byte) 23));
                return;
            case 23:
                mna mnaVar2 = (mna) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                uoa uoaVar4 = mnaVar2.s;
                if (uoaVar4.Y0) {
                    mnaVar2.d = arrayList9;
                    mnaVar2.r--;
                    if (!ne2.T(mnaVar2.n)) {
                        ArrayList arrayList11 = mnaVar2.e.g;
                        arrayList11.clear();
                        arrayList11.addAll(arrayList10);
                    }
                    if (mnaVar2.r == 0) {
                        int i18 = 0;
                        while (true) {
                            ona[] onaVarArr2 = uoaVar4.n0;
                            if (i18 < onaVarArr2.length) {
                                ona onaVar2 = onaVarArr2[i18];
                                if (onaVar2.F == 7) {
                                    if (mnaVar2.h == 0) {
                                        onaVar2.w.e(false, true);
                                    } else {
                                        uoaVar4.i(onaVar2.h, 0, null);
                                    }
                                }
                                i18++;
                            }
                        }
                    }
                    mnaVar2.f();
                    return;
                }
                return;
            case 24:
                qna qnaVar = (qna) this.b;
                String str12 = (String) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                qnaVar.getClass();
                String lowerCase3 = str12.trim().toLowerCase();
                byte b7 = 13;
                if (lowerCase3.length() == 0) {
                    ol.d3(new kca(qnaVar, new ArrayList(), b7));
                    return;
                }
                String S03 = pf6.D0().S0(lowerCase3, true, false);
                if (!lowerCase3.equals(S03) && S03.length() != 0) {
                    sQLitePreparedStatement2 = S03;
                }
                int i19 = (sQLitePreparedStatement2 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i19];
                strArr2[0] = lowerCase3;
                if (sQLitePreparedStatement2 != null) {
                    strArr2[1] = sQLitePreparedStatement2;
                }
                ArrayList arrayList13 = new ArrayList();
                for (int i20 = 0; i20 < arrayList12.size(); i20++) {
                    t87 t87Var3 = (t87) arrayList12.get(i20);
                    int i21 = 0;
                    while (true) {
                        if (i21 < i19) {
                            PrecomputedText precomputedText = strArr2[i21];
                            String I0 = t87Var3.I0();
                            if (I0 != null && I0.length() != 0) {
                                if (I0.toLowerCase().contains(precomputedText)) {
                                    arrayList13.add(t87Var3);
                                } else if (qnaVar.r == 4) {
                                    int i22 = t87Var3.D;
                                    TLRPC.Message message3 = t87Var3.k;
                                    TLRPC.Document document2 = i22 == 0 ? t87.n1(message3).webpage.document : t87.n1(message3).document;
                                    int i23 = 0;
                                    while (true) {
                                        if (i23 < document2.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document2.attributes.get(i23);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str13 = documentAttribute.performer;
                                                z3 = str13 != null ? str13.toLowerCase().contains(precomputedText) : false;
                                                if (!z3 && (str2 = documentAttribute.title) != null) {
                                                    z3 = str2.toLowerCase().contains(precomputedText);
                                                }
                                            } else {
                                                i23++;
                                            }
                                        } else {
                                            z3 = false;
                                        }
                                    }
                                    if (z3) {
                                        arrayList13.add(t87Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i21++;
                        }
                    }
                }
                ol.d3(new kca(qnaVar, arrayList13, b7));
                return;
            case 25:
                lva lvaVar = (lva) this.b;
                oa6 oa6Var = (oa6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                ma6 ma6Var = lvaVar.H;
                if (ma6Var == null || lvaVar.I != oa6Var) {
                    return;
                }
                ma6Var.a(clickableSpan);
                lvaVar.I = null;
                lvaVar.y.e(true);
                return;
            case 26:
                q0b q0bVar = (q0b) this.b;
                Long l = (Long) this.c;
                q0bVar.X1(l.longValue(), new cr7(q0bVar, l, (k05[]) this.d, b3));
                return;
            case 27:
                q0b q0bVar2 = (q0b) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                t87 t87Var4 = (t87) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject7;
                zg7.s1(q0bVar2.a).i4(messages_messages.users, false);
                zg7.s1(q0bVar2.a).b4(messages_messages.chats, false);
                q0bVar2.D2 = true;
                q0bVar2.C2 = false;
                if (q0bVar2.g3 != null && (message = t87Var4.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                q0bVar2.g2(t87Var4, null);
                return;
            case 28:
                q0b q0bVar3 = (q0b) this.b;
                j11 j11Var = (j11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                j11Var.c(false);
                tL_starGiftUnique.flags &= -17;
                tL_starGiftUnique.resale_ton_only = false;
                tL_starGiftUnique.resell_amount = null;
                q0bVar3.W1.setResellPrice(vj.j(0L, wj.a));
                az8 az8Var = q0bVar3.e3;
                if (az8Var != null) {
                    az8Var.run();
                }
                q0bVar3.j().Q(R.raw.contact_check, 36, pf6.a0(null, null, 2131749973, q0bVar3.n1())).j();
                return;
            default:
                q0b q0bVar4 = (q0b) this.b;
                j11 j11Var2 = (j11) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                j11Var2.c(false);
                q0bVar4.j().g0(tL_error6, false);
                return;
        }
    }

    public /* synthetic */ is9(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tL_error;
        this.c = tLObject;
    }
}
