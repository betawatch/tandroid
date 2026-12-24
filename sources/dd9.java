// default package

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import androidx.car.app.IOnDoneCallback;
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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dd9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x02b8, code lost:
    
        if (r8 == null) goto L94;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:384:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        bi9 bi9Var;
        String str;
        int i;
        String str2;
        qh9 qh9Var;
        int i2;
        int i3;
        int i4;
        byte b = 11;
        byte b2 = 4;
        byte b3 = 3;
        Surface surface = null;
        r8 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        surface = null;
        int i5 = 0;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                kd9 kd9Var = (kd9) this.b;
                kd9Var.Y = new ed9((e) this.c, (TL_wallet.card) this.d, i5);
                kd9Var.dismiss();
                return;
            case 1:
                mh9 mh9Var = (mh9) this.b;
                jg9 jg9Var = (jg9) this.c;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = jg9Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList2 == null || arrayList2 == arrayList || (bi9Var = mh9Var.d) == null || mh9Var.isFinished) {
                    return;
                }
                zh9 zh9Var = bi9Var.n;
                if (zh9Var != null && zh9Var.a == 0 && (i3 = zh9Var.f) >= 0) {
                    String[] strArr = hg0.a;
                    if (i3 < strArr.length) {
                        str = strArr[i3];
                        i = bi9Var.Q7;
                        if (i >= 0) {
                            String[] strArr2 = hg0.a;
                            if (i < strArr2.length) {
                                str2 = strArr2[i];
                                if (hg0.a(arrayList2)) {
                                    if (str2 != null) {
                                        i2 = 0;
                                        while (true) {
                                            String[] strArr3 = hg0.a;
                                            if (i2 < strArr3.length) {
                                                if (!str2.equals(strArr3[i2])) {
                                                    i2++;
                                                }
                                            }
                                        }
                                        bi9Var.Q7 = i2;
                                        if (str != null) {
                                            if (bi9Var.r != null) {
                                                bi9Var.r = null;
                                                bi9Var.s = 1.0f;
                                            }
                                            while (true) {
                                                String[] strArr4 = hg0.a;
                                                if (i5 >= strArr4.length) {
                                                    i5 = bi9.J9;
                                                } else if (!str.equals(strArr4[i5])) {
                                                    i5++;
                                                }
                                            }
                                            bi9Var.n = bi9.t(i5);
                                            r39 r39Var = bi9Var.c;
                                            if (r39Var != null) {
                                                ((mh9) r39Var.b).g0();
                                            }
                                        }
                                        bi9Var.invalidate();
                                    }
                                    i2 = bi9.J9;
                                    bi9Var.Q7 = i2;
                                    if (str != null) {
                                    }
                                    bi9Var.invalidate();
                                }
                                qh9Var = mh9Var.e;
                                if (qh9Var == null || qh9Var.I) {
                                    return;
                                }
                                if (qh9Var.H) {
                                    qh9Var.j();
                                    return;
                                }
                                if (qh9Var.y) {
                                    return;
                                }
                                TLRPC.ShareTheme shareTheme = qh9Var.L;
                                if (!(shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) || (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) == 0) {
                                    return;
                                }
                                qh9Var.a(shareTheme);
                                return;
                            }
                        }
                        str2 = null;
                        if (hg0.a(arrayList2)) {
                        }
                        qh9Var = mh9Var.e;
                        if (qh9Var == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                str = null;
                i = bi9Var.Q7;
                if (i >= 0) {
                }
                str2 = null;
                if (hg0.a(arrayList2)) {
                }
                qh9Var = mh9Var.e;
                if (qh9Var == null) {
                }
                break;
            case 2:
                bi9 bi9Var2 = (bi9) this.b;
                yh9 yh9Var = (yh9) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (yh9Var.G || bitmap == null) {
                    return;
                }
                yh9Var.D = bitmap;
                bi9Var2.invalidate();
                return;
            case 3:
                fg6 fg6Var = (fg6) this.b;
                tr9 tr9Var = (tr9) this.c;
                String str3 = (String) this.d;
                if (fg6Var != null) {
                    try {
                        if ((((pg6) fg6Var).b.compareTo(eg6.c) >= 0 ? 1 : null) != null) {
                            tr9Var.a();
                            return;
                        }
                    } catch (u61 e) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str3), e);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + tr9Var);
                return;
            case 4:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str4 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str4.concat(" onSuccess"), new kl8(iOnDoneCallback, ((tr9) this.d).a(), str4, b2));
                    return;
                } catch (RuntimeException e2) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str4, e2);
                    w5c.m(e2);
                    return;
                } catch (u61 e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str4, e3);
                    return;
                }
            case 5:
                zu9 zu9Var = (zu9) this.b;
                HashMap hashMap = (HashMap) this.c;
                j65 j65Var = (j65) this.d;
                zu9Var.getClass();
                ArrayList arrayList3 = new ArrayList();
                pu9 pu9Var = zu9Var.d;
                ArrayList arrayList4 = pu9Var.h;
                int size = arrayList4.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList4.get(i6);
                    i6++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    TLRPC.Document document = stargiftattributemodel.document;
                    if (document != null) {
                        f65 f65Var = new f65();
                        long j = document.id;
                        f65Var.a = j;
                        f65Var.b = stargiftattributemodel.name;
                        f65Var.d = document;
                        Integer num = (Integer) pu9Var.o.get(Long.valueOf(j));
                        f65Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        f65Var.f = meb.y1(stargiftattributemodel.rarity, numArr);
                        f65Var.g = numArr[0];
                        Double d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id));
                        f65Var.h = d != null ? d.doubleValue() : -1.0d;
                        arrayList3.add(f65Var);
                    }
                }
                j65Var.E0(arrayList3);
                return;
            case 6:
                zu9 zu9Var2 = (zu9) this.b;
                g76 g76Var = (g76) this.c;
                c8[] c8VarArr = (c8[]) this.d;
                pu9 pu9Var2 = zu9Var2.d;
                g76Var.G0 = true;
                fl2 fl2Var = zu9Var2.s;
                if (fl2Var != null) {
                    fl2Var.a(pu9Var2.o(), true);
                }
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(pu9Var2.t);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(pu9Var2.u);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(pu9Var2.v);
                    return;
                }
                return;
            case 7:
                iq5 iq5Var = (iq5) this.b;
                float[] fArr = (float[]) this.c;
                ew9 ew9Var = (ew9) this.d;
                uo9 uo9Var = iq5Var.m1;
                float x = yz6.x((uo9Var.computeVerticalScrollRange() - uo9Var.computeVerticalScrollExtent()) - uo9Var.computeVerticalScrollOffset(), cn.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != x) {
                    fArr[0] = x;
                    ew9Var.invalidate();
                    return;
                }
                return;
            case 8:
                b0a b0aVar = (b0a) this.b;
                g76 g76Var2 = (g76) this.c;
                j3a j3aVar = (j3a) this.d;
                if (b0aVar.u4 == g76Var2) {
                    b0aVar.u4 = null;
                    if (b0aVar.N3 && b0aVar.t4 == j3aVar && !j3aVar.L.isEmpty()) {
                        b0aVar.Q2();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                b0a b0aVar2 = (b0a) this.b;
                nn0 nn0Var = (nn0) this.c;
                nn0 nn0Var2 = (nn0) this.d;
                ArrayList arrayList5 = b0aVar2.A4;
                pz9 pz9Var = b0aVar2.y3;
                if (pz9Var == null || nn0Var == null || nn0Var2 == null) {
                    return;
                }
                int indexOf = arrayList5.indexOf(nn0Var);
                int indexOf2 = arrayList5.indexOf(nn0Var2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    nn0 nn0Var3 = (nn0) arrayList5.get(i7);
                    long j2 = nn0Var3.t;
                    if (j2 != 0) {
                        pz9Var.W(i7, y3a.l((TL_iv.RichText) b0aVar2.x3.get(Long.valueOf(j2))));
                    } else {
                        pz9Var.W(i7, w3a.y(nn0Var3.b));
                    }
                }
                pz9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 10:
                ((b0a) this.b).l5((nn0) this.c, (String) this.d);
                return;
            case 11:
                r3a r3aVar = (r3a) this.b;
                nn0 nn0Var4 = (nn0) this.c;
                v3a v3aVar = (v3a) this.d;
                t3a t3aVar = r3aVar.a.H;
                if (t3aVar != null) {
                    ((lz9) t3aVar).d(nn0Var4, v3aVar.a, v3aVar.b, v3aVar.c, v3aVar.d, v3aVar.e);
                    return;
                }
                return;
            case 12:
                k4a k4aVar = (k4a) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str5 = k4aVar.b;
                int i8 = k4aVar.a;
                if (tLObject != null) {
                    x57.e0(i8).l1(str5, (TLRPC.Document) tLObject, false);
                } else {
                    k4aVar.a();
                    x57.e0(i8).l1(str5, null, true);
                    if (tL_error != null) {
                        j38.f(i8).d(new hw9(k4aVar, tL_error, b));
                    }
                }
                k4aVar.a();
                return;
            case 13:
                v5a v5aVar = (v5a) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    v5aVar.t();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 14:
                f7a f7aVar = (f7a) this.b;
                b7a b7aVar = (b7a) this.c;
                File file = (File) this.d;
                c7a c7aVar = f7aVar.e;
                long j3 = b7aVar.a;
                p4c p4cVar = (p4c) c7aVar;
                synchronized (p4cVar) {
                    if (p4cVar.d) {
                        return;
                    }
                    p4cVar.c.put(Long.valueOf(j3), new n4c(file));
                    return;
                }
            case 15:
                f7a f7aVar2 = (f7a) this.b;
                z5a z5aVar = (z5a) this.c;
                File file2 = (File) this.d;
                Handler handler = f7aVar2.i;
                try {
                    z5aVar.c(file2);
                    f7aVar2.j();
                    long h = z5aVar.h();
                    f7aVar2.o.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + f7a.h(f7aVar2.V));
                    handler.post(new yx9(f7aVar2, h, b4));
                    return;
                } catch (Exception e4) {
                    handler.post(new s6a(f7aVar2, e4, b3));
                    return;
                }
            case 16:
                f9a f9aVar = (f9a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str6 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        f9aVar.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                f9aVar.i(str6, true);
                return;
            case 17:
                f9a f9aVar2 = (f9a) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    f9aVar2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 18:
                s9a s9aVar = (s9a) this.b;
                r9a r9aVar = (r9a) this.c;
                Runnable runnable = (Runnable) this.d;
                if (s9aVar.g != r9aVar) {
                    s9aVar.g = r9aVar;
                    ae4 ae4Var = s9aVar.f;
                    if (ae4Var != null) {
                        if (s9aVar.o && r9aVar != null) {
                            surface = r9aVar.getSurface();
                        }
                        ae4Var.u1(surface);
                        if (r9aVar != null) {
                            ae4 ae4Var2 = s9aVar.f;
                            ae4Var2.B1();
                            l3d l3dVar = ae4Var2.k0;
                            int i9 = l3dVar.a;
                            if (i9 > 0 && (i4 = l3dVar.b) > 0) {
                                r9aVar.a(i9, i4);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                qba qbaVar = (qba) this.b;
                et7 et7Var = (et7) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = et7Var.b;
                try {
                    try {
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                        executeFast.requery();
                        executeFast.bindLong(1, 0L);
                        executeFast.step();
                        executeFast.dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                            pba pbaVar = (pba) arrayList6.get(i10);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindLong(1, pbaVar.a);
                            sQLitePreparedStatement.bindInteger(2, pbaVar.c());
                            sQLitePreparedStatement.bindInteger(3, pbaVar.c);
                            sQLitePreparedStatement.bindInteger(4, pbaVar.b ? i10 : 999);
                            sQLitePreparedStatement.bindInteger(5, pbaVar.i ? 1 : 0);
                            sQLitePreparedStatement.bindInteger(6, 0);
                            sQLitePreparedStatement.bindInteger(7, 0);
                            sQLitePreparedStatement.bindInteger(8, pbaVar.e);
                            sQLitePreparedStatement.bindLong(9, 0L);
                            sQLitePreparedStatement.bindLong(10, pbaVar.f);
                            sQLitePreparedStatement.bindLong(11, pbaVar.g);
                            sQLitePreparedStatement.bindLong(12, pbaVar.h);
                            sQLitePreparedStatement.step();
                        }
                        sQLitePreparedStatement.dispose();
                    } finally {
                    }
                } catch (Exception e5) {
                    tk4.g(e5, true);
                    break;
                }
                sQLitePreparedStatement.dispose();
                cn.g3(new oba(qbaVar, b4));
                return;
            case 20:
                wda wdaVar = (wda) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap2 = (HashMap) this.d;
                wdaVar.q = arrayList7;
                wdaVar.r = hashMap2;
                wdaVar.s = true;
                wdaVar.a.l1(arrayList7);
                return;
            case 21:
                gea geaVar = (gea) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i11 = geaVar.d;
                for (int i12 = 0; i12 < arrayList8.size(); i12++) {
                    ix3 q = ix3.q(i11);
                    fi7 fi7Var = (fi7) arrayList8.get(i12);
                    if (fi7Var != null && fi7Var.I0() != null) {
                        cn.g3(new fx3(q, fi7Var.I0(), fi7Var, b4));
                    }
                }
                if (!arrayList9.isEmpty()) {
                    ix3.q(i11).j(arrayList9);
                }
                geaVar.S = false;
                geaVar.d(true);
                return;
            case 22:
                lfa lfaVar = (lfa) this.b;
                gq3 gq3Var = (gq3) this.c;
                g76 g76Var3 = (g76) this.d;
                if (hwc.h(lfaVar.O0.N0).p()) {
                    gq3Var.getMessagesController().n0(true);
                    lfaVar.S();
                    d61.b0(gq3Var).c(xo6.M0(2131754481, null)).j();
                } else {
                    new z19((e) gq3Var, 3, true).show();
                }
                g76Var3.v();
                return;
            case 23:
                bga bgaVar = (bga) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    bgaVar.getMessagesController().k4(encryptedChat2, false);
                }
                bgaVar.getMessagesStorage().a2(encryptedChat2);
                bgaVar.getNotificationCenter().k(38, encryptedChat2);
                return;
            case 24:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                hp1 hp1Var = (hp1) this.c;
                fi7 fi7Var2 = (fi7) this.d;
                secretMediaViewer.o0 = (byte) 0;
                secretMediaViewer.M0 = null;
                if (hp1Var != null) {
                    hp1Var.run();
                }
                wga wgaVar = secretMediaViewer.e;
                if (wgaVar != null) {
                    wgaVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    iga igaVar = secretMediaViewer.n;
                    TLRPC.Message message = fi7Var2.k;
                    long j4 = message.destroyTimeMillis;
                    long j5 = message.ttl;
                    int i13 = iga.H;
                    igaVar.e = false;
                    igaVar.f = j4;
                    igaVar.h = j5;
                    igaVar.n.start();
                    igaVar.invalidate();
                    if (secretMediaViewer.j1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.s1 || pq7.f1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 25:
                eqa eqaVar = (eqa) this.b;
                String str7 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                eqaVar.w.remove(str7);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 26:
                upa upaVar = (upa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport = (TLMethod_messages_startHistoryImport) this.d;
                vpa vpaVar = upaVar.b;
                eqa eqaVar2 = vpaVar.q;
                eqaVar2.H.l(vpaVar.j);
                if (tL_error2 == null) {
                    eqaVar2.getNotificationCenter().k(j38.x1, Long.valueOf(vpaVar.j));
                    return;
                } else {
                    eqaVar2.getNotificationCenter().k(j38.x1, Long.valueOf(vpaVar.j), tLMethod_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 27:
                wpa wpaVar = (wpa) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                xpa xpaVar = wpaVar.b;
                if (z) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    xpaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = xpaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document2 = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document2.id;
                    inputDocument.access_hash = document2.access_hash;
                    inputDocument.file_reference = document2.file_reference;
                    String str8 = xpaVar.b;
                    if (str8 == null) {
                        str8 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str8;
                    xpaVar.d = document2.mime_type;
                } else if (xpaVar.e) {
                    xpaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 28:
                pta ptaVar = (pta) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = ptaVar.n0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.z0();
                    uta utaVar = sessionsActivity.a;
                    if (utaVar != null) {
                        utaVar.f();
                    }
                    sessionsActivity.x0(true);
                    return;
                }
                return;
            default:
                qta qtaVar = (qta) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = qtaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.z0();
                    uta utaVar2 = sessionsActivity2.a;
                    if (utaVar2 != null) {
                        utaVar2.f();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
