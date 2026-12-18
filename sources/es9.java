// default package

import android.os.Handler;
import android.os.HandlerThread;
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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class es9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ es9(ica icaVar, ArrayList arrayList, HashMap hashMap) {
        this.a = (byte) 15;
        this.b = icaVar;
        this.d = arrayList;
        this.c = hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0543  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b;
        char c;
        txa txaVar;
        long C1;
        ArrayList arrayList;
        String str;
        e eVar;
        boolean z2;
        byte b2 = 7;
        byte b3 = 3;
        byte b4 = 0;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                it9 it9Var = (it9) this.b;
                HashMap hashMap = (HashMap) this.c;
                c55 c55Var = (c55) this.d;
                it9Var.getClass();
                ArrayList arrayList2 = new ArrayList();
                ys9 ys9Var = it9Var.d;
                ArrayList arrayList3 = ys9Var.h;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    TLRPC.Document document = stargiftattributemodel.document;
                    if (document != null) {
                        y45 y45Var = new y45();
                        long j = document.id;
                        y45Var.a = j;
                        y45Var.b = stargiftattributemodel.name;
                        y45Var.d = document;
                        Integer num = (Integer) ys9Var.o.get(Long.valueOf(j));
                        y45Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        y45Var.f = pcb.w1(stargiftattributemodel.rarity, numArr);
                        y45Var.g = numArr[0];
                        Double d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id));
                        y45Var.h = d != null ? d.doubleValue() : -1.0d;
                        arrayList2.add(y45Var);
                    }
                }
                c55Var.D0(arrayList2);
                return;
            case 1:
                it9 it9Var2 = (it9) this.b;
                y56 y56Var = (y56) this.c;
                c8[] c8VarArr = (c8[]) this.d;
                ys9 ys9Var2 = it9Var2.d;
                y56Var.G0 = true;
                ck2 ck2Var = it9Var2.s;
                if (ck2Var != null) {
                    ck2Var.a(ys9Var2.o(), true);
                }
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(ys9Var2.t);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(ys9Var2.u);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(ys9Var2.v);
                    return;
                }
                return;
            case 2:
                bp5 bp5Var = (bp5) this.b;
                float[] fArr = (float[]) this.c;
                nu9 nu9Var = (nu9) this.d;
                bn9 bn9Var = bp5Var.m1;
                float x = ny6.x((bn9Var.computeVerticalScrollRange() - bn9Var.computeVerticalScrollExtent()) - bn9Var.computeVerticalScrollOffset(), cm.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != x) {
                    fArr[0] = x;
                    nu9Var.invalidate();
                    return;
                }
                return;
            case 3:
                ky9 ky9Var = (ky9) this.b;
                y56 y56Var2 = (y56) this.c;
                t1a t1aVar = (t1a) this.d;
                if (ky9Var.v4 == y56Var2) {
                    ky9Var.v4 = null;
                    if (ky9Var.O3 && ky9Var.u4 == t1aVar && !t1aVar.L.isEmpty()) {
                        ky9Var.P2();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ky9 ky9Var2 = (ky9) this.b;
                mm0 mm0Var = (mm0) this.c;
                mm0 mm0Var2 = (mm0) this.d;
                ArrayList arrayList4 = ky9Var2.B4;
                xx9 xx9Var = ky9Var2.z3;
                if (xx9Var == null || mm0Var == null || mm0Var2 == null) {
                    return;
                }
                int indexOf = arrayList4.indexOf(mm0Var);
                int indexOf2 = arrayList4.indexOf(mm0Var2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return;
                }
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    mm0 mm0Var3 = (mm0) arrayList4.get(i3);
                    long j2 = mm0Var3.t;
                    if (j2 != 0) {
                        xx9Var.W(i3, i2a.l((TL_iv.RichText) ky9Var2.y3.get(Long.valueOf(j2))));
                    } else {
                        xx9Var.W(i3, g2a.y(mm0Var3.b));
                    }
                }
                xx9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 5:
                ((ky9) this.b).k5((mm0) this.c, (String) this.d);
                return;
            case 6:
                b2a b2aVar = (b2a) this.b;
                mm0 mm0Var4 = (mm0) this.c;
                f2a f2aVar = (f2a) this.d;
                d2a d2aVar = b2aVar.a.H;
                if (d2aVar != null) {
                    ((tx9) d2aVar).d(mm0Var4, f2aVar.a, f2aVar.b, f2aVar.c, f2aVar.d, f2aVar.e);
                    return;
                }
                return;
            case 7:
                v2a v2aVar = (v2a) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str2 = v2aVar.b;
                int i4 = v2aVar.a;
                if (tLObject != null) {
                    l47.d0(i4).k1(str2, (TLRPC.Document) tLObject, false);
                } else {
                    v2aVar.a();
                    l47.d0(i4).k1(str2, null, true);
                    if (tL_error != null) {
                        v18.f(i4).d(new ay9(v2aVar, tL_error, b2));
                    }
                }
                v2aVar.a();
                return;
            case 8:
                g4a g4aVar = (g4a) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    g4aVar.s();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 9:
                r5a r5aVar = (r5a) this.b;
                n5a n5aVar = (n5a) this.c;
                File file = (File) this.d;
                o5a o5aVar = r5aVar.e;
                long j3 = n5aVar.a;
                o2c o2cVar = (o2c) o5aVar;
                synchronized (o2cVar) {
                    if (o2cVar.d) {
                        return;
                    }
                    o2cVar.c.put(Long.valueOf(j3), new m2c(file));
                    return;
                }
            case 10:
                r5a r5aVar2 = (r5a) this.b;
                k4a k4aVar = (k4a) this.c;
                File file2 = (File) this.d;
                Handler handler = r5aVar2.i;
                try {
                    k4aVar.c(file2);
                    r5aVar2.j();
                    long h = k4aVar.h();
                    r5aVar2.o.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + r5a.h(r5aVar2.V));
                    handler.post(new hw9(r5aVar2, h, (byte) 1));
                    return;
                } catch (Exception e) {
                    handler.post(new e5a(r5aVar2, e, b3));
                    return;
                }
            case 11:
                r7a r7aVar = (r7a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str3 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        r7aVar.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                r7aVar.i(str3, true);
                return;
            case 12:
                r7a r7aVar2 = (r7a) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    r7aVar2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 13:
                d8a d8aVar = (d8a) this.b;
                c8a c8aVar = (c8a) this.c;
                Runnable runnable = (Runnable) this.d;
                if (d8aVar.g != c8aVar) {
                    d8aVar.g = c8aVar;
                    vc4 vc4Var = d8aVar.f;
                    if (vc4Var != null) {
                        vc4Var.u1((!d8aVar.o || c8aVar == null) ? null : c8aVar.getSurface());
                        if (c8aVar != null) {
                            vc4 vc4Var2 = d8aVar.f;
                            vc4Var2.B1();
                            b1d b1dVar = vc4Var2.k0;
                            int i5 = b1dVar.a;
                            if (i5 > 0 && (i = b1dVar.b) > 0) {
                                c8aVar.a(i5, i);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                int i6 = 2;
                caa caaVar = (caa) this.b;
                sr7 sr7Var = (sr7) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = sr7Var.b;
                try {
                    try {
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                        executeFast.requery();
                        executeFast.bindLong(1, 0L);
                        executeFast.step();
                        executeFast.dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        int i7 = 0;
                        while (i7 < arrayList5.size()) {
                            try {
                                baa baaVar = (baa) arrayList5.get(i7);
                                sQLitePreparedStatement2.requery();
                                sQLitePreparedStatement2.bindLong(1, baaVar.a);
                                sQLitePreparedStatement2.bindInteger(i6, baaVar.c());
                                sQLitePreparedStatement2.bindInteger(3, baaVar.c);
                                sQLitePreparedStatement2.bindInteger(4, baaVar.b ? i7 : 999);
                                sQLitePreparedStatement2.bindInteger(5, baaVar.i ? 1 : 0);
                                sQLitePreparedStatement2.bindInteger(6, 0);
                                sQLitePreparedStatement2.bindInteger(7, 0);
                                sQLitePreparedStatement2.bindInteger(8, baaVar.e);
                                sQLitePreparedStatement2.bindLong(9, 0L);
                                sQLitePreparedStatement2.bindLong(10, baaVar.f);
                                sQLitePreparedStatement2.bindLong(11, baaVar.g);
                                sQLitePreparedStatement2.bindLong(12, baaVar.h);
                                sQLitePreparedStatement2.step();
                                i7++;
                                i6 = 2;
                            } catch (Exception e2) {
                                e = e2;
                                z = true;
                                pj4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                    b = z;
                                }
                                cm.f3(new z9a(caaVar, b));
                                return;
                            }
                        }
                        sQLitePreparedStatement2.dispose();
                        sQLitePreparedStatement2.dispose();
                        b = 1;
                    } catch (Throwable th) {
                        th = th;
                        if (0 != 0) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                    sQLitePreparedStatement2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLitePreparedStatement = null;
                    if (0 != 0) {
                    }
                    throw th;
                }
                cm.f3(new z9a(caaVar, b));
                return;
            case 15:
                ica icaVar = (ica) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.c;
                icaVar.q = arrayList6;
                icaVar.r = hashMap2;
                icaVar.s = true;
                icaVar.a.V1(arrayList6);
                return;
            case 16:
                rca rcaVar = (rca) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                int i8 = rcaVar.d;
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    bw3 q = bw3.q(i8);
                    ug7 ug7Var = (ug7) arrayList7.get(i9);
                    if (ug7Var != null && ug7Var.F0() != null) {
                        cm.f3(new yv3(q, ug7Var.F0(), ug7Var, (byte) 1));
                    }
                }
                if (!arrayList8.isEmpty()) {
                    bw3.q(i8).j(arrayList8);
                }
                rcaVar.S = false;
                rcaVar.d(true);
                return;
            case 17:
                wda wdaVar = (wda) this.b;
                bp3 bp3Var = (bp3) this.c;
                y56 y56Var3 = (y56) this.d;
                if (ztc.h(wdaVar.O0.N0).p()) {
                    bp3Var.getMessagesController().n0(true);
                    wdaVar.S();
                    d51.b0(bp3Var).c(on6.M0(2131754481, null)).j();
                } else {
                    new m09((e) bp3Var, 3, true).show();
                }
                y56Var3.v();
                return;
            case 18:
                lea leaVar = (lea) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    c = 0;
                    leaVar.getMessagesController().g4(encryptedChat2, false);
                } else {
                    c = 0;
                }
                leaVar.getMessagesStorage().a2(encryptedChat2);
                v18 notificationCenter = leaVar.getNotificationCenter();
                Object[] objArr = new Object[1];
                objArr[c] = encryptedChat2;
                notificationCenter.k(38, objArr);
                return;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                io1 io1Var = (io1) this.c;
                ug7 ug7Var2 = (ug7) this.d;
                secretMediaViewer.o0 = (byte) 0;
                secretMediaViewer.M0 = null;
                if (io1Var != null) {
                    io1Var.run();
                }
                gfa gfaVar = secretMediaViewer.e;
                if (gfaVar != null) {
                    gfaVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    sea seaVar = secretMediaViewer.n;
                    TLRPC.Message message = ug7Var2.k;
                    long j4 = message.destroyTimeMillis;
                    long j5 = message.ttl;
                    int i10 = sea.H;
                    seaVar.e = false;
                    seaVar.f = j4;
                    seaVar.h = j5;
                    seaVar.n.start();
                    seaVar.invalidate();
                    if (secretMediaViewer.j1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.s1 || ep7.e1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 20:
                noa noaVar = (noa) this.b;
                String str4 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                noaVar.w.remove(str4);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 21:
                doa doaVar = (doa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = (TLRPC.TL_messages_startHistoryImport) this.d;
                eoa eoaVar = doaVar.b;
                noa noaVar2 = eoaVar.q;
                noaVar2.H.l(eoaVar.j);
                if (tL_error2 == null) {
                    noaVar2.getNotificationCenter().k(v18.x1, Long.valueOf(eoaVar.j));
                    return;
                } else {
                    noaVar2.getNotificationCenter().k(v18.x1, Long.valueOf(eoaVar.j), tL_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 22:
                foa foaVar = (foa) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z4 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                goa goaVar = foaVar.b;
                if (z4) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    goaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = goaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document2 = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document2.id;
                    inputDocument.access_hash = document2.access_hash;
                    inputDocument.file_reference = document2.file_reference;
                    String str5 = goaVar.b;
                    if (str5 == null) {
                        str5 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str5;
                    goaVar.d = document2.mime_type;
                } else if (goaVar.e) {
                    goaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 23:
                yra yraVar = (yra) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = yraVar.n0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.y0();
                    csa csaVar = sessionsActivity.a;
                    if (csaVar != null) {
                        csaVar.f();
                    }
                    sessionsActivity.w0(true);
                    return;
                }
                return;
            case 24:
                zra zraVar = (zra) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = zraVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.y0();
                    csa csaVar2 = sessionsActivity2.a;
                    if (csaVar2 != null) {
                        csaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 25:
                bsa bsaVar = (bsa) this.b;
                String str6 = (String) this.c;
                ic1 ic1Var = (ic1) this.d;
                try {
                    byte[] decode = Base64.decode(str6.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
                    tL_auth_acceptLoginToken.token = decode;
                    bsaVar.c.getConnectionsManager().sendRequest(tL_auth_acceptLoginToken, new ym7(bsaVar, ic1Var, (byte) 24));
                    return;
                } catch (Exception e4) {
                    pj4.e("Failed to pass qr code auth", e4);
                    cm.f3(new asa(bsaVar, (byte) 1));
                    ic1Var.run();
                    return;
                }
            case 26:
                m0b m0bVar = (m0b) this.b;
                String str7 = (String) this.c;
                e eVar2 = (e) this.d;
                eVar2.showDialog(new pya(m0bVar.getContext(), str7, str7, m0bVar.s1, eVar2));
                return;
            case 27:
                m0b m0bVar2 = (m0b) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                y56 y56Var4 = (y56) this.d;
                ek.P(m0bVar2.getContext(), null, m0bVar2.s1, new hxa(m0bVar2, storyItem));
                y56Var4.v();
                return;
            case 28:
                zya zyaVar = (zya) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                m0b m0bVar3 = zyaVar.r;
                zyaVar.n = 0;
                int b5 = zyaVar.b();
                if (tL_error5 == null) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject5;
                    m0bVar3.i1.getMessagesController().d4(messages_chats.chats, false);
                    zyaVar.h = messages_chats.chats.isEmpty() || messages_chats.chats.size() != 100;
                    zyaVar.d.addAll(messages_chats.chats);
                } else {
                    zyaVar.h = true;
                }
                int i11 = 0;
                while (true) {
                    hza[] hzaVarArr = m0bVar3.b0;
                    if (i11 >= hzaVarArr.length) {
                        zyaVar.e = false;
                        zyaVar.f = true;
                        zyaVar.f();
                        return;
                    } else {
                        hza hzaVar = hzaVarArr[i11];
                        if (hzaVar.y == 6 && (txaVar = hzaVar.h) != null && (zyaVar.f || b5 == 0)) {
                            m0bVar3.j(txaVar, 0, null);
                        }
                        i11++;
                    }
                }
                break;
            default:
                fza fzaVar = (fza) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                String str9 = " ";
                e eVar3 = fzaVar.s.i1;
                String lowerCase = str8.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cm.f3(new eza(fzaVar, new ArrayList(), new ArrayList(), b4));
                    return;
                }
                String S0 = on6.D0().S0(lowerCase, true, false);
                if (lowerCase.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i12 = (S0 != null ? 1 : 0) + 1;
                String[] strArr = new String[i12];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                int size2 = arrayList9.size();
                int i13 = 0;
                while (i13 < size2) {
                    TLObject tLObject6 = (TLObject) arrayList9.get(i13);
                    if (tLObject6 instanceof TLRPC.ChatParticipant) {
                        C1 = ((TLRPC.ChatParticipant) tLObject6).user_id;
                    } else {
                        if (tLObject6 instanceof TLRPC.ChannelParticipant) {
                            C1 = ug7.C1(((TLRPC.ChannelParticipant) tLObject6).peer);
                        }
                        arrayList = arrayList9;
                        str = str9;
                        eVar = eVar3;
                        i13++;
                        arrayList9 = arrayList;
                        eVar3 = eVar;
                        str9 = str;
                        z3 = true;
                    }
                    TLRPC.User X1 = eVar3.getMessagesController().X1(Long.valueOf(C1));
                    if (X1.id != eVar3.getUserConfig().e()) {
                        String lowerCase2 = muc.r(X1).toLowerCase();
                        arrayList = arrayList9;
                        String S02 = on6.D0().S0(lowerCase2, z3, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        boolean z5 = false;
                        int i14 = 0;
                        while (i14 < i12) {
                            boolean z6 = z5;
                            String str10 = strArr[i14];
                            if (lowerCase2.startsWith(str10) || le9.t(str9, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || le9.t(str9, str10, S02)))) {
                                str = str9;
                                z2 = true;
                            } else {
                                str = str9;
                                String p = muc.p(X1);
                                z2 = (p == null || !p.startsWith(str10)) ? z6 : 2;
                            }
                            if (z2) {
                                eVar = eVar3;
                                if (z2) {
                                    arrayList10.add(cm.s0(X1.first_name, X1.last_name, str10));
                                } else {
                                    arrayList10.add(cm.s0("@" + muc.p(X1), null, "@" + str10));
                                }
                                arrayList11.add(tLObject6);
                                i13++;
                                arrayList9 = arrayList;
                                eVar3 = eVar;
                                str9 = str;
                                z3 = true;
                            } else {
                                i14++;
                                z5 = z2;
                                str9 = str;
                            }
                        }
                        str = str9;
                        eVar = eVar3;
                        i13++;
                        arrayList9 = arrayList;
                        eVar3 = eVar;
                        str9 = str;
                        z3 = true;
                    }
                    arrayList = arrayList9;
                    str = str9;
                    eVar = eVar3;
                    i13++;
                    arrayList9 = arrayList;
                    eVar3 = eVar;
                    str9 = str;
                    z3 = true;
                }
                cm.f3(new eza((Object) fzaVar, (Object) arrayList10, (Object) arrayList11, (byte) 0));
                return;
        }
    }

    public /* synthetic */ es9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
