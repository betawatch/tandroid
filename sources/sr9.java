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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sr9(Object obj, Object obj2, Object obj3, byte b) {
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
        jla jlaVar;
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
                tr9 tr9Var = (tr9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str3 = tr9Var.b;
                int i6 = tr9Var.a;
                if (tLObject != null) {
                    nv6.d0(i6).k1(str3, (TLRPC.Document) tLObject, false);
                } else {
                    tr9Var.a();
                    nv6.d0(i6).k1(str3, null, true);
                    if (tL_error != null) {
                        or7.f(i6).d(new ko9(tr9Var, tL_error, b2));
                    }
                }
                tr9Var.a();
                return;
            case 1:
                ts9 ts9Var = (ts9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    ts9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 2:
                du9 du9Var = (du9) this.b;
                zt9 zt9Var = (zt9) this.c;
                File file = (File) this.d;
                au9 au9Var = du9Var.e;
                long j = zt9Var.a;
                mpb mpbVar = (mpb) au9Var;
                synchronized (mpbVar) {
                    if (mpbVar.d) {
                        return;
                    }
                    mpbVar.c.put(Long.valueOf(j), new kpb(file));
                    return;
                }
            case 3:
                du9 du9Var2 = (du9) this.b;
                xs9 xs9Var = (xs9) this.c;
                File file2 = (File) this.d;
                Handler handler = du9Var2.i;
                try {
                    xs9Var.c(file2);
                    du9Var2.g();
                    long h = xs9Var.h();
                    du9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + du9.f(du9Var2.O));
                    handler.post(new rt9(du9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new qt9(du9Var2, e, b4));
                    return;
                }
            case 4:
                yv9 yv9Var = (yv9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str4 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        yv9Var.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                yv9Var.i(str4, true);
                return;
            case 5:
                yv9 yv9Var2 = (yv9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    yv9Var2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 6:
                mw9 mw9Var = (mw9) this.b;
                lw9 lw9Var = (lw9) this.c;
                Runnable runnable = (Runnable) this.d;
                if (mw9Var.g != lw9Var) {
                    mw9Var.g = lw9Var;
                    y74 y74Var = mw9Var.f;
                    if (y74Var != null) {
                        y74Var.r1((!mw9Var.o || lw9Var == null) ? null : lw9Var.getSurface());
                        if (lw9Var != null) {
                            y74 y74Var2 = mw9Var.f;
                            y74Var2.y1();
                            nlc nlcVar = y74Var2.k0;
                            int i7 = nlcVar.a;
                            if (i7 > 0 && (i = nlcVar.b) > 0) {
                                lw9Var.a(i7, i);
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
                hy9 hy9Var = (hy9) this.b;
                vi7 vi7Var = (vi7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = vi7Var.b;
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
                                gy9 gy9Var = (gy9) arrayList2.get(i9);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindLong(1, gy9Var.a);
                                int i10 = i8;
                                sQLitePreparedStatement.bindInteger(i10, gy9Var.c());
                                sQLitePreparedStatement.bindInteger(3, gy9Var.c);
                                sQLitePreparedStatement.bindInteger(4, gy9Var.b ? i9 : 999);
                                sQLitePreparedStatement.bindInteger(5, gy9Var.i ? 1 : 0);
                                sQLitePreparedStatement.bindInteger(i4, 0);
                                sQLitePreparedStatement.bindInteger(i5, 0);
                                sQLitePreparedStatement.bindInteger(i3, gy9Var.e);
                                sQLitePreparedStatement.bindLong(9, 0L);
                                sQLitePreparedStatement.bindLong(10, gy9Var.f);
                                sQLitePreparedStatement.bindLong(11, gy9Var.g);
                                sQLitePreparedStatement.bindLong(12, gy9Var.h);
                                sQLitePreparedStatement.step();
                                i9++;
                                i8 = i10;
                                i3 = 8;
                                i4 = 6;
                                i5 = 7;
                            } catch (Exception e2) {
                                e = e2;
                                z = true;
                                zd4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                gl.d3(new fy9(hy9Var, b));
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
                gl.d3(new fy9(hy9Var, b));
                return;
            case 8:
                m0a m0aVar = (m0a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                m0aVar.q = arrayList3;
                m0aVar.r = hashMap;
                m0aVar.s = true;
                m0aVar.a.a2(arrayList3);
                return;
            case 9:
                v0a v0aVar = (v0a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                int i11 = v0aVar.d;
                for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                    sr3 q = sr3.q(i11);
                    z77 z77Var = (z77) arrayList4.get(i12);
                    if (z77Var != null && z77Var.F0() != null) {
                        gl.d3(new pr3(q, z77Var.F0(), z77Var, (byte) 1));
                    }
                }
                if (!arrayList5.isEmpty()) {
                    sr3.q(i11).j(arrayList5);
                }
                v0aVar.P = false;
                v0aVar.d(true);
                return;
            case 10:
                c2a c2aVar = (c2a) this.b;
                yk3 yk3Var = (yk3) this.c;
                hx5 hx5Var = (hx5) this.d;
                if (dgc.h(c2aVar.L0.K0).p()) {
                    yk3Var.getMessagesController().n0(true);
                    c2aVar.S();
                    p31.b0(yk3Var).c(ue6.M0(2131754481, null)).j();
                } else {
                    new op8((e) yk3Var, 3, true).show();
                }
                hx5Var.v();
                return;
            case 11:
                r2a r2aVar = (r2a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    r2aVar.getMessagesController().f4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                r2aVar.getMessagesStorage().X1(encryptedChat2);
                or7 notificationCenter = r2aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(36, objArr);
                return;
            case 12:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                tm1 tm1Var = (tm1) this.c;
                z77 z77Var2 = (z77) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (tm1Var != null) {
                    tm1Var.run();
                }
                rt rtVar = secretMediaViewer.e;
                if (rtVar != null) {
                    rtVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    y2a y2aVar = secretMediaViewer.n;
                    TLRPC.Message message2 = z77Var2.k;
                    long j2 = message2.destroyTimeMillis;
                    long j3 = message2.ttl;
                    int i13 = y2a.E;
                    y2aVar.e = false;
                    y2aVar.f = j2;
                    y2aVar.h = j3;
                    y2aVar.n.start();
                    y2aVar.invalidate();
                    if (secretMediaViewer.g1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.p1 || fg7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 13:
                oca ocaVar = (oca) this.b;
                String str5 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ocaVar.w.remove(str5);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 14:
                eca ecaVar = (eca) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.c;
                fca fcaVar = ecaVar.b;
                oca ocaVar2 = fcaVar.q;
                ocaVar2.E.l(fcaVar.j);
                if (tL_error2 == null) {
                    ocaVar2.getNotificationCenter().k(or7.v1, Long.valueOf(fcaVar.j));
                    return;
                } else {
                    ocaVar2.getNotificationCenter().k(or7.v1, Long.valueOf(fcaVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 15:
                gca gcaVar = (gca) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z5 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                hca hcaVar = gcaVar.b;
                if (z5) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    hcaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = hcaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str6 = hcaVar.b;
                    if (str6 == null) {
                        str6 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str6;
                    hcaVar.d = document.mime_type;
                } else if (hcaVar.e) {
                    hcaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 16:
                rfa rfaVar = (rfa) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.c;
                SessionsActivity sessionsActivity = rfaVar.k0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.r0();
                    vfa vfaVar = sessionsActivity.a;
                    if (vfaVar != null) {
                        vfaVar.f();
                    }
                    sessionsActivity.p0(true);
                    return;
                }
                return;
            case 17:
                sfa sfaVar = (sfa) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.c;
                SessionsActivity sessionsActivity2 = sfaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.r0();
                    vfa vfaVar2 = sessionsActivity2.a;
                    if (vfaVar2 != null) {
                        vfaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ufa ufaVar = (ufa) this.b;
                String str7 = (String) this.c;
                ra1 ra1Var = (ra1) this.d;
                try {
                    byte[] decode = Base64.decode(str7.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    ufaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new bp7(ufaVar, ra1Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    zd4.e("Failed to pass qr code auth", e4);
                    gl.d3(new tfa(ufaVar, (byte) 1));
                    ra1Var.run();
                    return;
                }
            case 19:
                foa foaVar = (foa) this.b;
                String str8 = (String) this.c;
                e eVar = (e) this.d;
                eVar.showDialog(new kma(foaVar.getContext(), str8, str8, foaVar.I1, eVar));
                return;
            case 20:
                foa foaVar2 = (foa) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                hx5 hx5Var2 = (hx5) this.d;
                ij.P(foaVar2.getContext(), null, foaVar2.I1, new uka(foaVar2, storyItem));
                hx5Var2.v();
                return;
            case 21:
                sma smaVar = (sma) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.c;
                foa foaVar3 = smaVar.r;
                smaVar.n = 0;
                int b5 = smaVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    foaVar3.y1.getMessagesController().c4(messages_chats.chats, false);
                    smaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    smaVar.d.addAll(messages_chats.chats);
                } else {
                    smaVar.h = true;
                }
                int i14 = 0;
                while (true) {
                    zma[] zmaVarArr = foaVar3.n0;
                    if (i14 >= zmaVarArr.length) {
                        smaVar.e = false;
                        smaVar.f = true;
                        smaVar.f();
                        return;
                    } else {
                        zma zmaVar = zmaVarArr[i14];
                        if (zmaVar.F == 6 && (jlaVar = zmaVar.h) != null && (smaVar.f || b5 == 0)) {
                            foaVar3.i(jlaVar, 0, null);
                        }
                        i14++;
                    }
                }
                break;
            case 22:
                xma xmaVar = (xma) this.b;
                String str9 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str10 = " ";
                e eVar2 = xmaVar.s.y1;
                String lowerCase = str9.trim().toLowerCase();
                byte b6 = 23;
                if (lowerCase.length() == 0) {
                    gl.d3(new sr9(xmaVar, new ArrayList(), new ArrayList(), b6));
                    return;
                }
                String S0 = ue6.D0().S0(lowerCase, true, false);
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
                            B1 = z77.B1(((TLRPC.ChannelParticipant) tLObject6).peer);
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
                        String lowerCase2 = rgc.r(X1).toLowerCase();
                        arrayList = arrayList6;
                        String S02 = ue6.D0().S0(lowerCase2, z4, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i17 = 0;
                        boolean z6 = false;
                        while (i17 < i15) {
                            String str11 = strArr[i17];
                            if (lowerCase2.startsWith(str11) || nm9.s(str10, str11, lowerCase2) || (S02 != null && (S02.startsWith(str11) || nm9.s(str10, str11, S02)))) {
                                i2 = i17;
                                z2 = true;
                            } else {
                                i2 = i17;
                                String p = rgc.p(X1);
                                z2 = (p == null || !p.startsWith(str11)) ? z6 : 2;
                            }
                            str = str10;
                            if (z2) {
                                if (z2) {
                                    arrayList7.add(gl.s0(X1.first_name, X1.last_name, str11));
                                } else {
                                    arrayList7.add(gl.s0("@" + rgc.p(X1), null, "@" + str11));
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
                gl.d3(new sr9((Object) xmaVar, (Object) arrayList7, (Object) arrayList8, (byte) 23));
                return;
            case 23:
                xma xmaVar2 = (xma) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                foa foaVar4 = xmaVar2.s;
                if (foaVar4.Y0) {
                    xmaVar2.d = arrayList9;
                    xmaVar2.r--;
                    if (!ae2.T(xmaVar2.n)) {
                        ArrayList arrayList11 = xmaVar2.e.g;
                        arrayList11.clear();
                        arrayList11.addAll(arrayList10);
                    }
                    if (xmaVar2.r == 0) {
                        int i18 = 0;
                        while (true) {
                            zma[] zmaVarArr2 = foaVar4.n0;
                            if (i18 < zmaVarArr2.length) {
                                zma zmaVar2 = zmaVarArr2[i18];
                                if (zmaVar2.F == 7) {
                                    if (xmaVar2.h == 0) {
                                        zmaVar2.w.e(false, true);
                                    } else {
                                        foaVar4.i(zmaVar2.h, 0, null);
                                    }
                                }
                                i18++;
                            }
                        }
                    }
                    xmaVar2.f();
                    return;
                }
                return;
            case 24:
                bna bnaVar = (bna) this.b;
                String str12 = (String) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                bnaVar.getClass();
                String lowerCase3 = str12.trim().toLowerCase();
                byte b7 = 13;
                if (lowerCase3.length() == 0) {
                    gl.d3(new vba(bnaVar, new ArrayList(), b7));
                    return;
                }
                String S03 = ue6.D0().S0(lowerCase3, true, false);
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
                    z77 z77Var3 = (z77) arrayList12.get(i20);
                    int i21 = 0;
                    while (true) {
                        if (i21 < i19) {
                            PrecomputedText precomputedText = strArr2[i21];
                            String I0 = z77Var3.I0();
                            if (I0 != null && I0.length() != 0) {
                                if (I0.toLowerCase().contains(precomputedText)) {
                                    arrayList13.add(z77Var3);
                                } else if (bnaVar.r == 4) {
                                    int i22 = z77Var3.D;
                                    TLRPC.Message message3 = z77Var3.k;
                                    TLRPC.Document document2 = i22 == 0 ? z77.n1(message3).webpage.document : z77.n1(message3).document;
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
                                        arrayList13.add(z77Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i21++;
                        }
                    }
                }
                gl.d3(new vba(bnaVar, arrayList13, b7));
                return;
            case 25:
                sua suaVar = (sua) this.b;
                u96 u96Var = (u96) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                s96 s96Var = suaVar.H;
                if (s96Var == null || suaVar.I != u96Var) {
                    return;
                }
                s96Var.a(clickableSpan);
                suaVar.I = null;
                suaVar.y.e(true);
                return;
            case 26:
                xza xzaVar = (xza) this.b;
                Long l = (Long) this.c;
                xzaVar.X1(l.longValue(), new mq7(xzaVar, l, (pz4[]) this.d, b3));
                return;
            case 27:
                xza xzaVar2 = (xza) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                z77 z77Var4 = (z77) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject7;
                fg7.s1(xzaVar2.a).j4(messages_messages.users, false);
                fg7.s1(xzaVar2.a).c4(messages_messages.chats, false);
                xzaVar2.D2 = true;
                xzaVar2.C2 = false;
                if (xzaVar2.g3 != null && (message = z77Var4.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                xzaVar2.g2(z77Var4, null);
                return;
            case 28:
                xza xzaVar3 = (xza) this.b;
                x01 x01Var = (x01) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                x01Var.c(false);
                tL_starGiftUnique.flags &= -17;
                tL_starGiftUnique.resale_ton_only = false;
                tL_starGiftUnique.resell_amount = null;
                xzaVar3.W1.setResellPrice(nj.j(0L, oj.a));
                jy8 jy8Var = xzaVar3.e3;
                if (jy8Var != null) {
                    jy8Var.run();
                }
                xzaVar3.j().Q(R.raw.contact_check, 36, ue6.a0(null, null, 2131749973, xzaVar3.n1())).j();
                return;
            default:
                xza xzaVar4 = (xza) this.b;
                x01 x01Var2 = (x01) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                x01Var2.c(false);
                xzaVar4.j().g0(tL_error6, false);
                return;
        }
    }

    public /* synthetic */ sr9(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tL_error;
        this.c = tLObject;
    }
}
