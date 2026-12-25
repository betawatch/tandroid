// default package

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.Surface;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.e;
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
import org.telegram.tlgen.TLMethod_auth_acceptLoginToken;
import org.telegram.tlgen.TLMethod_messages_startHistoryImport;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ig9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x030d, code lost:
    
        if (r10 == null) goto L99;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:336:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:389:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        bh9 bh9Var;
        String str;
        int i;
        String str2;
        rg9 rg9Var;
        int i2;
        int i3;
        int i4;
        byte b = 7;
        byte b2 = 4;
        long j = 0;
        byte b3 = 3;
        Surface surface = null;
        r10 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        surface = null;
        int i5 = 0;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                ng9 ng9Var = (ng9) this.b;
                jf9 jf9Var = (jf9) this.c;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = jf9Var.b;
                ArrayList<TLRPC.TL_shareThemeBackdropOption> arrayList2 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList2 == null || arrayList2 == arrayList || (bh9Var = ng9Var.d) == null || ng9Var.isFinished) {
                    return;
                }
                zg9 zg9Var = bh9Var.n;
                if (zg9Var != null && zg9Var.a == 0 && (i3 = zg9Var.f) >= 0) {
                    String[] strArr = hg0.a;
                    if (i3 < strArr.length) {
                        str = strArr[i3];
                        i = bh9Var.Q7;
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
                                        bh9Var.Q7 = i2;
                                        if (str != null) {
                                            if (bh9Var.r != null) {
                                                bh9Var.r = null;
                                                bh9Var.s = 1.0f;
                                            }
                                            while (true) {
                                                String[] strArr4 = hg0.a;
                                                if (i5 >= strArr4.length) {
                                                    i5 = bh9.J9;
                                                } else if (!str.equals(strArr4[i5])) {
                                                    i5++;
                                                }
                                            }
                                            bh9Var.n = bh9.t(i5);
                                            r29 r29Var = bh9Var.c;
                                            if (r29Var != null) {
                                                ((ng9) r29Var.b).g0();
                                            }
                                        }
                                        bh9Var.invalidate();
                                    }
                                    i2 = bh9.J9;
                                    bh9Var.Q7 = i2;
                                    if (str != null) {
                                    }
                                    bh9Var.invalidate();
                                }
                                rg9Var = ng9Var.e;
                                if (rg9Var == null || rg9Var.I) {
                                    return;
                                }
                                if (rg9Var.H) {
                                    rg9Var.j();
                                    return;
                                }
                                if (rg9Var.y) {
                                    return;
                                }
                                TLRPC.ShareTheme shareTheme = rg9Var.L;
                                if (!(shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) || (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) == 0) {
                                    return;
                                }
                                rg9Var.a(shareTheme);
                                return;
                            }
                        }
                        str2 = null;
                        if (hg0.a(arrayList2)) {
                        }
                        rg9Var = ng9Var.e;
                        if (rg9Var == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                str = null;
                i = bh9Var.Q7;
                if (i >= 0) {
                }
                str2 = null;
                if (hg0.a(arrayList2)) {
                }
                rg9Var = ng9Var.e;
                if (rg9Var == null) {
                }
                break;
            case 1:
                bh9 bh9Var2 = (bh9) this.b;
                yg9 yg9Var = (yg9) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (yg9Var.G || bitmap == null) {
                    return;
                }
                yg9Var.D = bitmap;
                bh9Var2.invalidate();
                return;
            case 2:
                cg6 cg6Var = (cg6) this.b;
                tq9 tq9Var = (tq9) this.c;
                String str3 = (String) this.d;
                if (cg6Var != null) {
                    try {
                        if ((((mg6) cg6Var).b.compareTo(bg6.c) >= 0 ? 1 : null) != null) {
                            tq9Var.a();
                            return;
                        }
                    } catch (s61 e) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str3), e);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + tq9Var);
                return;
            case 3:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str4 = (String) this.c;
                try {
                    e.d(str4.concat(" onSuccess"), new jk8(iOnDoneCallback, ((tq9) this.d).a(), str4, b2));
                    return;
                } catch (RuntimeException e2) {
                    e.f(iOnDoneCallback, str4, e2);
                    qac.k(e2);
                    return;
                } catch (s61 e3) {
                    e.f(iOnDoneCallback, str4, e3);
                    return;
                }
            case 4:
                zt9 zt9Var = (zt9) this.b;
                HashMap hashMap = (HashMap) this.c;
                g65 g65Var = (g65) this.d;
                zt9Var.getClass();
                ArrayList arrayList3 = new ArrayList();
                ot9 ot9Var = zt9Var.d;
                ArrayList arrayList4 = ot9Var.h;
                int size = arrayList4.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList4.get(i6);
                    i6++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    TLRPC.Document document = stargiftattributemodel.document;
                    if (document != null) {
                        c65 c65Var = new c65();
                        long j2 = document.id;
                        c65Var.a = j2;
                        c65Var.b = stargiftattributemodel.name;
                        c65Var.e = document;
                        Integer num = (Integer) ot9Var.o.get(Long.valueOf(j2));
                        c65Var.c = num == null ? -1 : num.intValue();
                        Integer[] numArr = new Integer[1];
                        c65Var.g = ndb.y1(stargiftattributemodel.rarity, numArr);
                        c65Var.h = numArr[0];
                        Double d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id));
                        c65Var.i = d != null ? d.doubleValue() : -1.0d;
                        arrayList3.add(c65Var);
                    }
                }
                g65Var.F0(arrayList3);
                return;
            case 5:
                zt9 zt9Var2 = (zt9) this.b;
                d76 d76Var = (d76) this.c;
                c8[] c8VarArr = (c8[]) this.d;
                ot9 ot9Var2 = zt9Var2.d;
                d76Var.J0 = true;
                dl2 dl2Var = zt9Var2.s;
                if (dl2Var != null) {
                    dl2Var.a(ot9Var2.o(), true);
                }
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(ot9Var2.t);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(ot9Var2.u);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(ot9Var2.v);
                    return;
                }
                return;
            case 6:
                eq5 eq5Var = (eq5) this.b;
                float[] fArr = (float[]) this.c;
                ev9 ev9Var = (ev9) this.d;
                un9 un9Var = eq5Var.m1;
                float y = jz6.y((un9Var.computeVerticalScrollRange() - un9Var.computeVerticalScrollExtent()) - un9Var.computeVerticalScrollOffset(), cn.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != y) {
                    fArr[0] = y;
                    ev9Var.invalidate();
                    return;
                }
                return;
            case 7:
                az9 az9Var = (az9) this.b;
                d76 d76Var2 = (d76) this.c;
                i2a i2aVar = (i2a) this.d;
                if (az9Var.u4 == d76Var2) {
                    az9Var.u4 = null;
                    if (az9Var.N3 && az9Var.t4 == i2aVar && !i2aVar.L.isEmpty()) {
                        az9Var.R2();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                az9 az9Var2 = (az9) this.b;
                mn0 mn0Var = (mn0) this.c;
                mn0 mn0Var2 = (mn0) this.d;
                ArrayList arrayList5 = az9Var2.A4;
                ny9 ny9Var = az9Var2.y3;
                if (ny9Var == null || mn0Var == null || mn0Var2 == null) {
                    return;
                }
                int indexOf = arrayList5.indexOf(mn0Var);
                int indexOf2 = arrayList5.indexOf(mn0Var2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    mn0 mn0Var3 = (mn0) arrayList5.get(i7);
                    long j3 = mn0Var3.t;
                    if (j3 != 0) {
                        ny9Var.W(i7, x2a.l((TL_iv.RichText) az9Var2.x3.get(Long.valueOf(j3))));
                    } else {
                        ny9Var.W(i7, v2a.y(mn0Var3.b));
                    }
                }
                ny9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 9:
                ((az9) this.b).m5((mn0) this.c, (String) this.d);
                return;
            case 10:
                q2a q2aVar = (q2a) this.b;
                mn0 mn0Var4 = (mn0) this.c;
                u2a u2aVar = (u2a) this.d;
                s2a s2aVar = q2aVar.a.H;
                if (s2aVar != null) {
                    ((jy9) s2aVar).d(mn0Var4, u2aVar.a, u2aVar.b, u2aVar.c, u2aVar.d, u2aVar.e);
                    return;
                }
                return;
            case 11:
                j3a j3aVar = (j3a) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str5 = j3aVar.b;
                int i8 = j3aVar.a;
                if (tLObject != null) {
                    i57.e0(i8).l1(str5, (TLRPC.Document) tLObject, false);
                } else {
                    j3aVar.a();
                    i57.e0(i8).l1(str5, null, true);
                    if (tL_error != null) {
                        v28.f(i8).d(new qy9(j3aVar, tL_error, b));
                    }
                }
                j3aVar.a();
                return;
            case 12:
                u4a u4aVar = (u4a) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    u4aVar.v();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 13:
                f6a f6aVar = (f6a) this.b;
                b6a b6aVar = (b6a) this.c;
                File file = (File) this.d;
                c6a c6aVar = f6aVar.e;
                long j4 = b6aVar.a;
                j3c j3cVar = (j3c) c6aVar;
                synchronized (j3cVar) {
                    if (j3cVar.d) {
                        return;
                    }
                    j3cVar.c.put(Long.valueOf(j4), new h3c(file));
                    return;
                }
            case 14:
                f6a f6aVar2 = (f6a) this.b;
                y4a y4aVar = (y4a) this.c;
                File file2 = (File) this.d;
                Handler handler = f6aVar2.i;
                try {
                    y4aVar.c(file2);
                    f6aVar2.k();
                    long h = y4aVar.h();
                    f6aVar2.o.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + f6a.i(f6aVar2.V));
                    handler.post(new t5a(f6aVar2, h, i5));
                    return;
                } catch (Exception e4) {
                    handler.post(new r5a(f6aVar2, e4, b3));
                    return;
                }
            case 15:
                f8a f8aVar = (f8a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str6 = (String) this.d;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    TL_phone.exportedGroupCallInvite exportedgroupcallinvite = (TL_phone.exportedGroupCallInvite) tLObject2;
                    if (!TextUtils.isEmpty(exportedgroupcallinvite.link)) {
                        f8aVar.i(exportedgroupcallinvite.link, false);
                        return;
                    }
                }
                f8aVar.i(str6, true);
                return;
            case 16:
                f8a f8aVar2 = (f8a) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    f8aVar2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 17:
                s8a s8aVar = (s8a) this.b;
                r8a r8aVar = (r8a) this.c;
                Runnable runnable = (Runnable) this.d;
                if (s8aVar.g != r8aVar) {
                    s8aVar.g = r8aVar;
                    yd4 yd4Var = s8aVar.f;
                    if (yd4Var != null) {
                        if (s8aVar.o && r8aVar != null) {
                            surface = r8aVar.getSurface();
                        }
                        yd4Var.u1(surface);
                        if (r8aVar != null) {
                            yd4 yd4Var2 = s8aVar.f;
                            yd4Var2.B1();
                            a2d a2dVar = yd4Var2.k0;
                            int i9 = a2dVar.a;
                            if (i9 > 0 && (i4 = a2dVar.b) > 0) {
                                r8aVar.a(i9, i4);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                qaa qaaVar = (qaa) this.b;
                qs7 qs7Var = (qs7) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = qs7Var.b;
                try {
                    try {
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                        executeFast.requery();
                        executeFast.bindLong(1, 0L);
                        executeFast.step();
                        executeFast.dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        int i10 = 0;
                        while (i10 < arrayList6.size()) {
                            paa paaVar = (paa) arrayList6.get(i10);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindLong(1, paaVar.a);
                            sQLitePreparedStatement.bindInteger(2, paaVar.c());
                            sQLitePreparedStatement.bindInteger(3, paaVar.c);
                            sQLitePreparedStatement.bindInteger(4, paaVar.b ? i10 : 999);
                            sQLitePreparedStatement.bindInteger(5, paaVar.i ? 1 : 0);
                            sQLitePreparedStatement.bindInteger(6, 0);
                            sQLitePreparedStatement.bindInteger(7, 0);
                            sQLitePreparedStatement.bindInteger(8, paaVar.e);
                            sQLitePreparedStatement.bindLong(9, j);
                            sQLitePreparedStatement.bindLong(10, paaVar.f);
                            sQLitePreparedStatement.bindLong(11, paaVar.g);
                            sQLitePreparedStatement.bindLong(12, paaVar.h);
                            sQLitePreparedStatement.step();
                            i10++;
                            j = j;
                        }
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e5) {
                        rk4.g(e5, true);
                        break;
                    }
                    sQLitePreparedStatement.dispose();
                    cn.g3(new oaa(qaaVar, b4));
                    return;
                } catch (Throwable th) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 19:
                wca wcaVar = (wca) this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.c;
                wcaVar.q = arrayList7;
                wcaVar.r = hashMap2;
                wcaVar.s = true;
                wcaVar.a.k1(arrayList7);
                return;
            case 20:
                gda gdaVar = (gda) this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.c;
                int i11 = gdaVar.d;
                for (int i12 = 0; i12 < arrayList8.size(); i12++) {
                    gx3 q = gx3.q(i11);
                    qh7 qh7Var = (qh7) arrayList8.get(i12);
                    if (qh7Var != null && qh7Var.I0() != null) {
                        cn.g3(new dx3(q, qh7Var.I0(), qh7Var, b4));
                    }
                }
                if (!arrayList9.isEmpty()) {
                    gx3.q(i11).j(arrayList9);
                }
                gdaVar.S = false;
                gdaVar.d(true);
                return;
            case 21:
                lea leaVar = (lea) this.b;
                eq3 eq3Var = (eq3) this.c;
                d76 d76Var3 = (d76) this.d;
                if (yuc.h(leaVar.O0.N0).p()) {
                    eq3Var.getMessagesController().o0(true);
                    leaVar.S();
                    b61.b0(eq3Var).c(uo6.M0(2131754481, null)).j();
                } else {
                    new a19((org.telegram.ui.ActionBar.e) eq3Var, 3, true).show();
                }
                d76Var3.v();
                return;
            case 22:
                bfa bfaVar = (bfa) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    bfaVar.getMessagesController().l4(encryptedChat2, false);
                }
                bfaVar.getMessagesStorage().a2(encryptedChat2);
                bfaVar.getNotificationCenter().k(38, encryptedChat2);
                return;
            case 23:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                fp1 fp1Var = (fp1) this.c;
                qh7 qh7Var2 = (qh7) this.d;
                secretMediaViewer.o0 = (byte) 0;
                secretMediaViewer.M0 = null;
                if (fp1Var != null) {
                    fp1Var.run();
                }
                xfa xfaVar = secretMediaViewer.e;
                if (xfaVar != null) {
                    xfaVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    ifa ifaVar = secretMediaViewer.n;
                    TLRPC.Message message = qh7Var2.k;
                    long j5 = message.destroyTimeMillis;
                    long j6 = message.ttl;
                    int i13 = ifa.H;
                    ifaVar.e = false;
                    ifaVar.f = j5;
                    ifaVar.h = j6;
                    ifaVar.n.start();
                    ifaVar.invalidate();
                    if (secretMediaViewer.j1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.s1 || cq7.g1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 24:
                epa epaVar = (epa) this.b;
                String str7 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                epaVar.w.remove(str7);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 25:
                uoa uoaVar = (uoa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLMethod_messages_startHistoryImport tLMethod_messages_startHistoryImport = (TLMethod_messages_startHistoryImport) this.d;
                voa voaVar = uoaVar.b;
                epa epaVar2 = voaVar.q;
                epaVar2.H.l(voaVar.j);
                if (tL_error2 == null) {
                    epaVar2.getNotificationCenter().k(v28.x1, Long.valueOf(voaVar.j));
                    return;
                } else {
                    epaVar2.getNotificationCenter().k(v28.x1, Long.valueOf(voaVar.j), tLMethod_messages_startHistoryImport, tL_error2);
                    return;
                }
            case 26:
                woa woaVar = (woa) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                xoa xoaVar = woaVar.b;
                if (z) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    xoaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = xoaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document2 = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document2.id;
                    inputDocument.access_hash = document2.access_hash;
                    inputDocument.file_reference = document2.file_reference;
                    String str8 = xoaVar.b;
                    if (str8 == null) {
                        str8 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str8;
                    xoaVar.d = document2.mime_type;
                } else if (xoaVar.e) {
                    xoaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 27:
                psa psaVar = (psa) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = psaVar.n0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.z0();
                    tsa tsaVar = sessionsActivity.a;
                    if (tsaVar != null) {
                        tsaVar.f();
                    }
                    sessionsActivity.x0(true);
                    return;
                }
                return;
            case 28:
                qsa qsaVar = (qsa) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = qsaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.z0();
                    tsa tsaVar2 = sessionsActivity2.a;
                    if (tsaVar2 != null) {
                        tsaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            default:
                ssa ssaVar = (ssa) this.b;
                String str9 = (String) this.c;
                fd1 fd1Var = (fd1) this.d;
                try {
                    byte[] decode = Base64.decode(str9.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    TLMethod_auth_acceptLoginToken tLMethod_auth_acceptLoginToken = new TLMethod_auth_acceptLoginToken();
                    tLMethod_auth_acceptLoginToken.token = decode;
                    ssaVar.c.getConnectionsManager().sendRequest(tLMethod_auth_acceptLoginToken, new ao7(ssaVar, fd1Var, (byte) 25));
                    return;
                } catch (Exception e6) {
                    rk4.e("Failed to pass qr code auth", e6);
                    cn.g3(new rsa(ssaVar, b4));
                    fd1Var.run();
                    return;
                }
        }
    }

    public /* synthetic */ ig9(Object obj, ArrayList arrayList, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = arrayList;
        this.c = obj2;
    }
}
