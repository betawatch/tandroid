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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hs9(Object obj, Object obj2, Object obj3, byte b) {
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
        xla xlaVar;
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
                is9 is9Var = (is9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str3 = is9Var.b;
                int i6 = is9Var.a;
                if (tLObject != null) {
                    gw6.d0(i6).k1(str3, (TLRPC.Document) tLObject, false);
                } else {
                    is9Var.a();
                    gw6.d0(i6).k1(str3, null, true);
                    if (tL_error != null) {
                        ds7.f(i6).d(new zo9(is9Var, tL_error, b2));
                    }
                }
                is9Var.a();
                return;
            case 1:
                it9 it9Var = (it9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    it9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 2:
                su9 su9Var = (su9) this.b;
                ou9 ou9Var = (ou9) this.c;
                File file = (File) this.d;
                pu9 pu9Var = su9Var.e;
                long j = ou9Var.a;
                eqb eqbVar = (eqb) pu9Var;
                synchronized (eqbVar) {
                    if (eqbVar.d) {
                        return;
                    }
                    eqbVar.c.put(Long.valueOf(j), new cqb(file));
                    return;
                }
            case 3:
                su9 su9Var2 = (su9) this.b;
                mt9 mt9Var = (mt9) this.c;
                File file2 = (File) this.d;
                Handler handler = su9Var2.i;
                try {
                    mt9Var.c(file2);
                    su9Var2.g();
                    long h = mt9Var.h();
                    su9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + su9.f(su9Var2.O));
                    handler.post(new gu9(su9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new fu9(su9Var2, e, b4));
                    return;
                }
            case 4:
                nw9 nw9Var = (nw9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str4 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        nw9Var.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                nw9Var.i(str4, true);
                return;
            case 5:
                nw9 nw9Var2 = (nw9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    nw9Var2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 6:
                ax9 ax9Var = (ax9) this.b;
                zw9 zw9Var = (zw9) this.c;
                Runnable runnable = (Runnable) this.d;
                if (ax9Var.g != zw9Var) {
                    ax9Var.g = zw9Var;
                    t84 t84Var = ax9Var.f;
                    if (t84Var != null) {
                        t84Var.r1((!ax9Var.o || zw9Var == null) ? null : zw9Var.getSurface());
                        if (zw9Var != null) {
                            t84 t84Var2 = ax9Var.f;
                            t84Var2.y1();
                            hmc hmcVar = t84Var2.k0;
                            int i7 = hmcVar.a;
                            if (i7 > 0 && (i = hmcVar.b) > 0) {
                                zw9Var.a(i7, i);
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
                wy9 wy9Var = (wy9) this.b;
                oj7 oj7Var = (oj7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = oj7Var.b;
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
                                vy9 vy9Var = (vy9) arrayList2.get(i9);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindLong(1, vy9Var.a);
                                int i10 = i8;
                                sQLitePreparedStatement.bindInteger(i10, vy9Var.c());
                                sQLitePreparedStatement.bindInteger(3, vy9Var.c);
                                sQLitePreparedStatement.bindInteger(4, vy9Var.b ? i9 : 999);
                                sQLitePreparedStatement.bindInteger(5, vy9Var.i ? 1 : 0);
                                sQLitePreparedStatement.bindInteger(i4, 0);
                                sQLitePreparedStatement.bindInteger(i5, 0);
                                sQLitePreparedStatement.bindInteger(i3, vy9Var.e);
                                sQLitePreparedStatement.bindLong(9, 0L);
                                sQLitePreparedStatement.bindLong(10, vy9Var.f);
                                sQLitePreparedStatement.bindLong(11, vy9Var.g);
                                sQLitePreparedStatement.bindLong(12, vy9Var.h);
                                sQLitePreparedStatement.step();
                                i9++;
                                i8 = i10;
                                i3 = 8;
                                i4 = 6;
                                i5 = 7;
                            } catch (Exception e2) {
                                e = e2;
                                z = true;
                                ue4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                ol.d3(new uy9(wy9Var, b));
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
                ol.d3(new uy9(wy9Var, b));
                return;
            case 8:
                b1a b1aVar = (b1a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                b1aVar.q = arrayList3;
                b1aVar.r = hashMap;
                b1aVar.s = true;
                b1aVar.a.X1(arrayList3);
                return;
            case 9:
                k1a k1aVar = (k1a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                int i11 = k1aVar.d;
                for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                    ms3 q = ms3.q(i11);
                    s87 s87Var = (s87) arrayList4.get(i12);
                    if (s87Var != null && s87Var.F0() != null) {
                        ol.d3(new js3(q, s87Var.F0(), s87Var, (byte) 1));
                    }
                }
                if (!arrayList5.isEmpty()) {
                    ms3.q(i11).j(arrayList5);
                }
                k1aVar.P = false;
                k1aVar.d(true);
                return;
            case 10:
                r2a r2aVar = (r2a) this.b;
                rl3 rl3Var = (rl3) this.c;
                by5 by5Var = (by5) this.d;
                if (xgc.h(r2aVar.L0.K0).p()) {
                    rl3Var.getMessagesController().n0(true);
                    r2aVar.S();
                    b41.b0(rl3Var).c(of6.M0(2131754481, null)).j();
                } else {
                    new cq8((e) rl3Var, 3, true).show();
                }
                by5Var.v();
                return;
            case 11:
                g3a g3aVar = (g3a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    g3aVar.getMessagesController().e4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                g3aVar.getMessagesStorage().X1(encryptedChat2);
                ds7 notificationCenter = g3aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(36, objArr);
                return;
            case 12:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                gn1 gn1Var = (gn1) this.c;
                s87 s87Var2 = (s87) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (gn1Var != null) {
                    gn1Var.run();
                }
                eu euVar = secretMediaViewer.e;
                if (euVar != null) {
                    euVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    n3a n3aVar = secretMediaViewer.n;
                    TLRPC.Message message2 = s87Var2.k;
                    long j2 = message2.destroyTimeMillis;
                    long j3 = message2.ttl;
                    int i13 = n3a.E;
                    n3aVar.e = false;
                    n3aVar.f = j2;
                    n3aVar.h = j3;
                    n3aVar.n.start();
                    n3aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || yg7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 13:
                cda cdaVar = (cda) this.b;
                String str5 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                cdaVar.w.remove(str5);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 14:
                sca scaVar = (sca) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.c;
                tca tcaVar = scaVar.b;
                cda cdaVar2 = tcaVar.q;
                cdaVar2.E.l(tcaVar.j);
                if (tL_error2 == null) {
                    cdaVar2.getNotificationCenter().k(ds7.v1, Long.valueOf(tcaVar.j));
                    return;
                } else {
                    cdaVar2.getNotificationCenter().k(ds7.v1, Long.valueOf(tcaVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 15:
                uca ucaVar = (uca) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z5 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                vca vcaVar = ucaVar.b;
                if (z5) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    vcaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = vcaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str6 = vcaVar.b;
                    if (str6 == null) {
                        str6 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str6;
                    vcaVar.d = document.mime_type;
                } else if (vcaVar.e) {
                    vcaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 16:
                fga fgaVar = (fga) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.c;
                SessionsActivity sessionsActivity = fgaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.r0();
                    jga jgaVar = sessionsActivity.a;
                    if (jgaVar != null) {
                        jgaVar.f();
                    }
                    sessionsActivity.p0(true);
                    return;
                }
                return;
            case 17:
                gga ggaVar = (gga) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.c;
                SessionsActivity sessionsActivity2 = ggaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.r0();
                    jga jgaVar2 = sessionsActivity2.a;
                    if (jgaVar2 != null) {
                        jgaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                iga igaVar = (iga) this.b;
                String str7 = (String) this.c;
                db1 db1Var = (db1) this.d;
                try {
                    byte[] decode = Base64.decode(str7.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    igaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new qp7(igaVar, db1Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    ue4.e("Failed to pass qr code auth", e4);
                    ol.d3(new hga(igaVar, (byte) 1));
                    db1Var.run();
                    return;
                }
            case 19:
                toa toaVar = (toa) this.b;
                String str8 = (String) this.c;
                e eVar = (e) this.d;
                eVar.showDialog(new yma(toaVar.getContext(), str8, str8, toaVar.I1, eVar));
                return;
            case 20:
                toa toaVar2 = (toa) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                by5 by5Var2 = (by5) this.d;
                qj.P(toaVar2.getContext(), null, toaVar2.I1, new jla(toaVar2, storyItem));
                by5Var2.v();
                return;
            case 21:
                gna gnaVar = (gna) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                toa toaVar3 = gnaVar.r;
                gnaVar.n = 0;
                int b5 = gnaVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    toaVar3.y1.getMessagesController().b4(messages_chats.chats, false);
                    gnaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    gnaVar.d.addAll(messages_chats.chats);
                } else {
                    gnaVar.h = true;
                }
                int i14 = 0;
                while (true) {
                    nna[] nnaVarArr = toaVar3.n0;
                    if (i14 >= nnaVarArr.length) {
                        gnaVar.e = false;
                        gnaVar.f = true;
                        gnaVar.f();
                        return;
                    } else {
                        nna nnaVar = nnaVarArr[i14];
                        if (nnaVar.F == 6 && (xlaVar = nnaVar.h) != null && (gnaVar.f || b5 == 0)) {
                            toaVar3.i(xlaVar, 0, null);
                        }
                        i14++;
                    }
                }
                break;
            case 22:
                lna lnaVar = (lna) this.b;
                String str9 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str10 = " ";
                e eVar2 = lnaVar.s.y1;
                String lowerCase = str9.trim().toLowerCase();
                byte b6 = 23;
                if (lowerCase.length() == 0) {
                    ol.d3(new hs9(lnaVar, new ArrayList(), new ArrayList(), b6));
                    return;
                }
                String S0 = of6.D0().S0(lowerCase, true, false);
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
                            B1 = s87.B1(((TLRPC.ChannelParticipant) tLObject6).peer);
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
                        String lowerCase2 = lhc.r(X1).toLowerCase();
                        arrayList = arrayList6;
                        String S02 = of6.D0().S0(lowerCase2, z4, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i17 = 0;
                        boolean z6 = false;
                        while (i17 < i15) {
                            String str11 = strArr[i17];
                            if (lowerCase2.startsWith(str11) || cn9.t(str10, str11, lowerCase2) || (S02 != null && (S02.startsWith(str11) || cn9.t(str10, str11, S02)))) {
                                i2 = i17;
                                z2 = true;
                            } else {
                                i2 = i17;
                                String p = lhc.p(X1);
                                z2 = (p == null || !p.startsWith(str11)) ? z6 : 2;
                            }
                            str = str10;
                            if (z2) {
                                if (z2) {
                                    arrayList7.add(ol.s0(X1.first_name, X1.last_name, str11));
                                } else {
                                    arrayList7.add(ol.s0("@" + lhc.p(X1), null, "@" + str11));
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
                ol.d3(new hs9((Object) lnaVar, (Object) arrayList7, (Object) arrayList8, (byte) 23));
                return;
            case 23:
                lna lnaVar2 = (lna) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                toa toaVar4 = lnaVar2.s;
                if (toaVar4.Y0) {
                    lnaVar2.d = arrayList9;
                    lnaVar2.r--;
                    if (!ne2.T(lnaVar2.n)) {
                        ArrayList arrayList11 = lnaVar2.e.g;
                        arrayList11.clear();
                        arrayList11.addAll(arrayList10);
                    }
                    if (lnaVar2.r == 0) {
                        int i18 = 0;
                        while (true) {
                            nna[] nnaVarArr2 = toaVar4.n0;
                            if (i18 < nnaVarArr2.length) {
                                nna nnaVar2 = nnaVarArr2[i18];
                                if (nnaVar2.F == 7) {
                                    if (lnaVar2.h == 0) {
                                        nnaVar2.w.e(false, true);
                                    } else {
                                        toaVar4.i(nnaVar2.h, 0, null);
                                    }
                                }
                                i18++;
                            }
                        }
                    }
                    lnaVar2.f();
                    return;
                }
                return;
            case 24:
                pna pnaVar = (pna) this.b;
                String str12 = (String) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                pnaVar.getClass();
                String lowerCase3 = str12.trim().toLowerCase();
                byte b7 = 13;
                if (lowerCase3.length() == 0) {
                    ol.d3(new jca(pnaVar, new ArrayList(), b7));
                    return;
                }
                String S03 = of6.D0().S0(lowerCase3, true, false);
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
                    s87 s87Var3 = (s87) arrayList12.get(i20);
                    int i21 = 0;
                    while (true) {
                        if (i21 < i19) {
                            PrecomputedText precomputedText = strArr2[i21];
                            String I0 = s87Var3.I0();
                            if (I0 != null && I0.length() != 0) {
                                if (I0.toLowerCase().contains(precomputedText)) {
                                    arrayList13.add(s87Var3);
                                } else if (pnaVar.r == 4) {
                                    int i22 = s87Var3.D;
                                    TLRPC.Message message3 = s87Var3.k;
                                    TLRPC.Document document2 = i22 == 0 ? s87.n1(message3).webpage.document : s87.n1(message3).document;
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
                                        arrayList13.add(s87Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i21++;
                        }
                    }
                }
                ol.d3(new jca(pnaVar, arrayList13, b7));
                return;
            case 25:
                kva kvaVar = (kva) this.b;
                na6 na6Var = (na6) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                la6 la6Var = kvaVar.H;
                if (la6Var == null || kvaVar.I != na6Var) {
                    return;
                }
                la6Var.a(clickableSpan);
                kvaVar.I = null;
                kvaVar.y.e(true);
                return;
            case 26:
                p0b p0bVar = (p0b) this.b;
                Long l = (Long) this.c;
                p0bVar.X1(l.longValue(), new br7(p0bVar, l, (j05[]) this.d, b3));
                return;
            case 27:
                p0b p0bVar2 = (p0b) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                s87 s87Var4 = (s87) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject7;
                yg7.s1(p0bVar2.a).i4(messages_messages.users, false);
                yg7.s1(p0bVar2.a).b4(messages_messages.chats, false);
                p0bVar2.D2 = true;
                p0bVar2.C2 = false;
                if (p0bVar2.g3 != null && (message = s87Var4.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                p0bVar2.g2(s87Var4, null);
                return;
            case 28:
                p0b p0bVar3 = (p0b) this.b;
                j11 j11Var = (j11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                j11Var.c(false);
                tL_starGiftUnique.flags &= -17;
                tL_starGiftUnique.resale_ton_only = false;
                tL_starGiftUnique.resell_amount = null;
                p0bVar3.W1.setResellPrice(vj.j(0L, wj.a));
                zy8 zy8Var = p0bVar3.e3;
                if (zy8Var != null) {
                    zy8Var.run();
                }
                p0bVar3.j().Q(R.raw.contact_check, 36, of6.a0(null, null, 2131749973, p0bVar3.n1())).j();
                return;
            default:
                p0b p0bVar4 = (p0b) this.b;
                j11 j11Var2 = (j11) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                j11Var2.c(false);
                p0bVar4.j().g0(tL_error6, false);
                return;
        }
    }

    public /* synthetic */ hs9(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tL_error;
        this.c = tLObject;
    }
}
