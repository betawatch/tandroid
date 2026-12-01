// default package

import android.os.Handler;
import android.os.HandlerThread;
import android.text.Editable;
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
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class os9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ os9(wza wzaVar, Runnable runnable, x01 x01Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 29;
        this.b = runnable;
        this.c = x01Var;
        this.d = twoStepVerificationActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0783  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        SQLitePreparedStatement sQLitePreparedStatement;
        byte b;
        char c;
        jla jlaVar;
        long B1;
        ArrayList arrayList;
        String str;
        int i2;
        boolean z;
        boolean z2;
        String str2;
        TLRPC.Message message;
        int i3 = 8;
        int i4 = 6;
        int i5 = 7;
        byte b2 = 9;
        byte b3 = 12;
        byte b4 = 3;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ss9 ss9Var = (ss9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    ss9Var.i();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 1:
                cu9 cu9Var = (cu9) this.b;
                yt9 yt9Var = (yt9) this.c;
                File file = (File) this.d;
                zt9 zt9Var = cu9Var.e;
                long j = yt9Var.a;
                kpb kpbVar = (kpb) zt9Var;
                synchronized (kpbVar) {
                    if (kpbVar.d) {
                        return;
                    }
                    kpbVar.c.put(Long.valueOf(j), new ipb(file));
                    return;
                }
            case 2:
                cu9 cu9Var2 = (cu9) this.b;
                ws9 ws9Var = (ws9) this.c;
                File file2 = (File) this.d;
                Handler handler = cu9Var2.i;
                try {
                    ws9Var.c(file2);
                    cu9Var2.g();
                    long h = ws9Var.h();
                    cu9Var2.m.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + cu9.f(cu9Var2.O));
                    handler.post(new qt9(cu9Var2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new pt9(cu9Var2, e, b4));
                    return;
                }
            case 3:
                xv9 xv9Var = (xv9) this.b;
                TLObject tLObject = (TLObject) this.c;
                String str3 = (String) this.d;
                if (tLObject instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        xv9Var.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                xv9Var.i(str3, true);
                return;
            case 4:
                xv9 xv9Var2 = (xv9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject2;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    xv9Var2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 5:
                lw9 lw9Var = (lw9) this.b;
                kw9 kw9Var = (kw9) this.c;
                Runnable runnable = (Runnable) this.d;
                if (lw9Var.g != kw9Var) {
                    lw9Var.g = kw9Var;
                    z74 z74Var = lw9Var.f;
                    if (z74Var != null) {
                        z74Var.r1((!lw9Var.o || kw9Var == null) ? null : kw9Var.getSurface());
                        if (kw9Var != null) {
                            z74 z74Var2 = lw9Var.f;
                            z74Var2.y1();
                            klc klcVar = z74Var2.k0;
                            int i6 = klcVar.a;
                            if (i6 > 0 && (i = klcVar.b) > 0) {
                                kw9Var.a(i6, i);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                int i7 = 2;
                gy9 gy9Var = (gy9) this.b;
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
                        int i8 = 0;
                        while (i8 < arrayList2.size()) {
                            try {
                                fy9 fy9Var = (fy9) arrayList2.get(i8);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindLong(1, fy9Var.a);
                                int i9 = i7;
                                sQLitePreparedStatement.bindInteger(i9, fy9Var.c());
                                sQLitePreparedStatement.bindInteger(3, fy9Var.c);
                                sQLitePreparedStatement.bindInteger(4, fy9Var.b ? i8 : 999);
                                sQLitePreparedStatement.bindInteger(5, fy9Var.i ? 1 : 0);
                                sQLitePreparedStatement.bindInteger(i4, 0);
                                sQLitePreparedStatement.bindInteger(i5, 0);
                                sQLitePreparedStatement.bindInteger(i3, fy9Var.e);
                                sQLitePreparedStatement.bindLong(9, 0L);
                                sQLitePreparedStatement.bindLong(10, fy9Var.f);
                                sQLitePreparedStatement.bindLong(11, fy9Var.g);
                                sQLitePreparedStatement.bindLong(12, fy9Var.h);
                                sQLitePreparedStatement.step();
                                i8++;
                                i7 = i9;
                                i3 = 8;
                                i4 = 6;
                                i5 = 7;
                            } catch (Exception e2) {
                                e = e2;
                                b = 1;
                                ae4.g(e, true);
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                gl.d3(new ey9(gy9Var, b));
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
                    sQLitePreparedStatement = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLitePreparedStatement2 = null;
                    if (sQLitePreparedStatement2 != null) {
                    }
                    throw th;
                }
                gl.d3(new ey9(gy9Var, b));
                return;
            case 7:
                l0a l0aVar = (l0a) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                l0aVar.q = arrayList3;
                l0aVar.r = hashMap;
                l0aVar.s = true;
                l0aVar.a.a2(arrayList3);
                return;
            case 8:
                t0a t0aVar = (t0a) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                int i10 = t0aVar.d;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    tr3 q = tr3.q(i10);
                    a87 a87Var = (a87) arrayList4.get(i11);
                    if (a87Var != null && a87Var.F0() != null) {
                        gl.d3(new qr3(q, a87Var.F0(), a87Var, (byte) 1));
                    }
                }
                if (!arrayList5.isEmpty()) {
                    tr3.q(i10).j(arrayList5);
                }
                t0aVar.P = false;
                t0aVar.d(true);
                return;
            case 9:
                b2a b2aVar = (b2a) this.b;
                yk3 yk3Var = (yk3) this.c;
                ix5 ix5Var = (ix5) this.d;
                if (bgc.h(b2aVar.L0.K0).p()) {
                    yk3Var.getMessagesController().n0(true);
                    b2aVar.S();
                    p31.b0(yk3Var).c(ve6.M0(2131754481, null)).j();
                } else {
                    new np8((e) yk3Var, 3, true).show();
                }
                ix5Var.v();
                return;
            case 10:
                q2a q2aVar = (q2a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    q2aVar.getMessagesController().f4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                q2aVar.getMessagesStorage().X1(encryptedChat2);
                nr7 notificationCenter = q2aVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(36, objArr);
                return;
            case 11:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                tm1 tm1Var = (tm1) this.c;
                a87 a87Var2 = (a87) this.d;
                secretMediaViewer.l0 = (byte) 0;
                secretMediaViewer.J0 = null;
                if (tm1Var != null) {
                    tm1Var.run();
                }
                rt rtVar = secretMediaViewer.e;
                if (rtVar != null) {
                    rtVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    x2a x2aVar = secretMediaViewer.n;
                    TLRPC.Message message2 = a87Var2.k;
                    long j2 = message2.destroyTimeMillis;
                    long j3 = message2.ttl;
                    int i12 = x2a.E;
                    x2aVar.e = false;
                    x2aVar.f = j2;
                    x2aVar.h = j3;
                    x2aVar.n.start();
                    x2aVar.invalidate();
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
            case 12:
                nca ncaVar = (nca) this.b;
                String str4 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ncaVar.w.remove(str4);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 13:
                dca dcaVar = (dca) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.d;
                eca ecaVar = dcaVar.b;
                nca ncaVar2 = ecaVar.q;
                ncaVar2.E.l(ecaVar.j);
                if (tL_error == null) {
                    ncaVar2.getNotificationCenter().k(nr7.v1, Long.valueOf(ecaVar.j));
                    return;
                } else {
                    ncaVar2.getNotificationCenter().k(nr7.v1, Long.valueOf(ecaVar.j), tL_messages_startHistoryImport, tL_error);
                    return;
                }
            case 14:
                fca fcaVar = (fca) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z4 = tLObject3 instanceof TLRPC.TL_messageMediaDocument;
                gca gcaVar = fcaVar.b;
                if (z4) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    gcaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = gcaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str5 = gcaVar.b;
                    if (str5 == null) {
                        str5 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str5;
                    gcaVar.d = document.mime_type;
                } else if (gcaVar.e) {
                    gcaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 15:
                qfa qfaVar = (qfa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = qfaVar.k0;
                if (tL_error2 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.q0();
                    ufa ufaVar = sessionsActivity.a;
                    if (ufaVar != null) {
                        ufaVar.f();
                    }
                    sessionsActivity.o0(true);
                    return;
                }
                return;
            case 16:
                rfa rfaVar = (rfa) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = rfaVar.a;
                if (tL_error3 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.q0();
                    ufa ufaVar2 = sessionsActivity2.a;
                    if (ufaVar2 != null) {
                        ufaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                tfa tfaVar = (tfa) this.b;
                String str6 = (String) this.c;
                ra1 ra1Var = (ra1) this.d;
                try {
                    byte[] decode = Base64.decode(str6.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    tfaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new bp7(tfaVar, ra1Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    ae4.e("Failed to pass qr code auth", e4);
                    gl.d3(new sfa(tfaVar, (byte) 1));
                    ra1Var.run();
                    return;
                }
            case 18:
                eoa eoaVar = (eoa) this.b;
                String str7 = (String) this.c;
                e eVar = (e) this.d;
                eVar.showDialog(new kma(eoaVar.getContext(), str7, str7, eoaVar.I1, eVar));
                return;
            case 19:
                eoa eoaVar2 = (eoa) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                ix5 ix5Var2 = (ix5) this.d;
                ij.P(eoaVar2.getContext(), null, eoaVar2.I1, new tka(eoaVar2, storyItem));
                ix5Var2.v();
                return;
            case 20:
                sma smaVar = (sma) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                eoa eoaVar3 = smaVar.r;
                smaVar.n = 0;
                int b5 = smaVar.b();
                if (tL_error4 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject4;
                    eoaVar3.y1.getMessagesController().c4(messages_chats.chats, false);
                    smaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    smaVar.d.addAll(messages_chats.chats);
                } else {
                    smaVar.h = true;
                }
                int i13 = 0;
                while (true) {
                    zma[] zmaVarArr = eoaVar3.n0;
                    if (i13 >= zmaVarArr.length) {
                        smaVar.e = false;
                        smaVar.f = true;
                        smaVar.f();
                        return;
                    } else {
                        zma zmaVar = zmaVarArr[i13];
                        if (zmaVar.F == 6 && (jlaVar = zmaVar.h) != null && (smaVar.f || b5 == 0)) {
                            eoaVar3.i(jlaVar, 0, null);
                        }
                        i13++;
                    }
                }
                break;
            case 21:
                xma xmaVar = (xma) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str9 = " ";
                e eVar2 = xmaVar.s.y1;
                String lowerCase = str8.trim().toLowerCase();
                byte b6 = 22;
                if (lowerCase.length() == 0) {
                    gl.d3(new os9(xmaVar, new ArrayList(), new ArrayList(), b6));
                    return;
                }
                String S0 = ve6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i14 = (S0 != null ? 1 : 0) + 1;
                String[] strArr = new String[i14];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                int size = arrayList6.size();
                int i15 = 0;
                while (i15 < size) {
                    TLObject tLObject5 = (TLObject) arrayList6.get(i15);
                    if (tLObject5 instanceof TLRPC.ChatParticipant) {
                        B1 = ((TLRPC.ChatParticipant) tLObject5).user_id;
                    } else {
                        if (tLObject5 instanceof TLRPC.ChannelParticipant) {
                            B1 = a87.B1(((TLRPC.ChannelParticipant) tLObject5).peer);
                        }
                        arrayList = arrayList6;
                        str = str9;
                        i15++;
                        arrayList6 = arrayList;
                        str9 = str;
                        z3 = true;
                    }
                    TLRPC.User X1 = eVar2.getMessagesController().X1(Long.valueOf(B1));
                    if (X1.id != eVar2.getUserConfig().e()) {
                        String lowerCase2 = ogc.r(X1).toLowerCase();
                        arrayList = arrayList6;
                        String S02 = ve6.D0().S0(lowerCase2, z3, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        int i16 = 0;
                        boolean z5 = false;
                        while (i16 < i14) {
                            String str10 = strArr[i16];
                            if (lowerCase2.startsWith(str10) || mm9.s(str9, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || mm9.s(str9, str10, S02)))) {
                                i2 = i16;
                                z = true;
                            } else {
                                i2 = i16;
                                String p = ogc.p(X1);
                                z = (p == null || !p.startsWith(str10)) ? z5 : 2;
                            }
                            str = str9;
                            if (z) {
                                if (z) {
                                    arrayList7.add(gl.s0(X1.first_name, X1.last_name, str10));
                                } else {
                                    arrayList7.add(gl.s0("@" + ogc.p(X1), null, "@" + str10));
                                }
                                arrayList8.add(tLObject5);
                                i15++;
                                arrayList6 = arrayList;
                                str9 = str;
                                z3 = true;
                            } else {
                                z5 = z;
                                i16 = i2 + 1;
                                str9 = str;
                            }
                        }
                        str = str9;
                        i15++;
                        arrayList6 = arrayList;
                        str9 = str;
                        z3 = true;
                    }
                    arrayList = arrayList6;
                    str = str9;
                    i15++;
                    arrayList6 = arrayList;
                    str9 = str;
                    z3 = true;
                }
                gl.d3(new os9((Object) xmaVar, (Object) arrayList7, (Object) arrayList8, (byte) 22));
                return;
            case 22:
                xma xmaVar2 = (xma) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                eoa eoaVar4 = xmaVar2.s;
                if (eoaVar4.Y0) {
                    xmaVar2.d = arrayList9;
                    xmaVar2.r--;
                    if (!ae2.T(xmaVar2.n)) {
                        ArrayList arrayList11 = xmaVar2.e.g;
                        arrayList11.clear();
                        arrayList11.addAll(arrayList10);
                    }
                    if (xmaVar2.r == 0) {
                        int i17 = 0;
                        while (true) {
                            zma[] zmaVarArr2 = eoaVar4.n0;
                            if (i17 < zmaVarArr2.length) {
                                zma zmaVar2 = zmaVarArr2[i17];
                                if (zmaVar2.F == 7) {
                                    if (xmaVar2.h == 0) {
                                        zmaVar2.w.e(false, true);
                                    } else {
                                        eoaVar4.i(zmaVar2.h, 0, null);
                                    }
                                }
                                i17++;
                            }
                        }
                    }
                    xmaVar2.f();
                    return;
                }
                return;
            case 23:
                bna bnaVar = (bna) this.b;
                String str11 = (String) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                bnaVar.getClass();
                String lowerCase3 = str11.trim().toLowerCase();
                if (lowerCase3.length() == 0) {
                    gl.d3(new bca(bnaVar, new ArrayList(), b3));
                    return;
                }
                String S03 = ve6.D0().S0(lowerCase3, true, false);
                if (!lowerCase3.equals(S03) && S03.length() != 0) {
                    sQLitePreparedStatement2 = S03;
                }
                int i18 = (sQLitePreparedStatement2 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i18];
                strArr2[0] = lowerCase3;
                if (sQLitePreparedStatement2 != null) {
                    strArr2[1] = sQLitePreparedStatement2;
                }
                ArrayList arrayList13 = new ArrayList();
                for (int i19 = 0; i19 < arrayList12.size(); i19++) {
                    a87 a87Var3 = (a87) arrayList12.get(i19);
                    int i20 = 0;
                    while (true) {
                        if (i20 < i18) {
                            Editable editable = strArr2[i20];
                            String I0 = a87Var3.I0();
                            if (I0 != null && I0.length() != 0) {
                                if (I0.toLowerCase().contains(editable)) {
                                    arrayList13.add(a87Var3);
                                } else if (bnaVar.r == 4) {
                                    int i21 = a87Var3.D;
                                    TLRPC.Message message3 = a87Var3.k;
                                    TLRPC.Document document2 = i21 == 0 ? a87.n1(message3).webpage.document : a87.n1(message3).document;
                                    int i22 = 0;
                                    while (true) {
                                        if (i22 < document2.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = document2.attributes.get(i22);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                                String str12 = documentAttribute.performer;
                                                z2 = str12 != null ? str12.toLowerCase().contains(editable) : false;
                                                if (!z2 && (str2 = documentAttribute.title) != null) {
                                                    z2 = str2.toLowerCase().contains(editable);
                                                }
                                            } else {
                                                i22++;
                                            }
                                        } else {
                                            z2 = false;
                                        }
                                    }
                                    if (z2) {
                                        arrayList13.add(a87Var3);
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i20++;
                        }
                    }
                }
                gl.d3(new bca(bnaVar, arrayList13, b3));
                return;
            case 24:
                rua ruaVar = (rua) this.b;
                u96 u96Var = (u96) this.c;
                ClickableSpan clickableSpan = (ClickableSpan) this.d;
                s96 s96Var = ruaVar.H;
                if (s96Var == null || ruaVar.I != u96Var) {
                    return;
                }
                s96Var.a(clickableSpan);
                ruaVar.I = null;
                ruaVar.y.e(true);
                return;
            case 25:
                wza wzaVar = (wza) this.b;
                Long l = (Long) this.c;
                wzaVar.X1(l.longValue(), new lq7(wzaVar, l, (qz4[]) this.d, b2));
                return;
            case 26:
                wza wzaVar2 = (wza) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                a87 a87Var4 = (a87) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                fg7.s1(wzaVar2.a).j4(messages_messages.users, false);
                fg7.s1(wzaVar2.a).c4(messages_messages.chats, false);
                wzaVar2.D2 = true;
                wzaVar2.C2 = false;
                if (wzaVar2.g3 != null && (message = a87Var4.k) != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        ((TLRPC.TL_messageActionStarGift) messageAction).saved = !r2.booleanValue();
                    } else if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                        ((TLRPC.TL_messageActionStarGiftUnique) messageAction).saved = !r2.booleanValue();
                    }
                }
                wzaVar2.g2(a87Var4, null);
                return;
            case 27:
                wza wzaVar3 = (wza) this.b;
                x01 x01Var = (x01) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                x01Var.c(false);
                tL_starGiftUnique.flags &= -17;
                tL_starGiftUnique.resale_ton_only = false;
                tL_starGiftUnique.resell_amount = null;
                wzaVar3.W1.setResellPrice(nj.j(0L, oj.a));
                iy8 iy8Var = wzaVar3.e3;
                if (iy8Var != null) {
                    iy8Var.run();
                }
                wzaVar3.j().Q(R.raw.contact_check, 36, ve6.a0(null, null, 2131749973, wzaVar3.n1())).j();
                return;
            case 28:
                wza wzaVar4 = (wza) this.b;
                x01 x01Var2 = (x01) this.c;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.d;
                x01Var2.c(false);
                wzaVar4.j().g0(tL_error5, false);
                return;
            default:
                Runnable runnable4 = (Runnable) this.b;
                x01 x01Var3 = (x01) this.c;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
                runnable4.run();
                x01Var3.c(false);
                wza.b2(twoStepVerificationActivity);
                return;
        }
    }

    public /* synthetic */ os9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
