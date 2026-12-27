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
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dg9(ArrayList arrayList, ms7 ms7Var, it9 it9Var) {
        this.a = (byte) 5;
        this.d = arrayList;
        this.b = ms7Var;
        this.c = it9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x030d, code lost:
    
        if (r10 == null) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:400:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        wg9 wg9Var;
        String str;
        int i;
        String str2;
        mg9 mg9Var;
        int i2;
        int i3;
        NativeByteBuffer nativeByteBuffer;
        int i4;
        byte b = 6;
        byte b2 = 4;
        long j = 0;
        int i5 = 8;
        byte b3 = 3;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r10 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r10 = null;
        Surface surface = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        sQLitePreparedStatement = null;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                ig9 ig9Var = (ig9) this.b;
                ef9 ef9Var = (ef9) this.c;
                ArrayList<l7c> arrayList = (ArrayList) this.d;
                TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = ef9Var.b;
                ArrayList<l7c> arrayList2 = tL_shareThemeBackdrops != null ? tL_shareThemeBackdrops.backdrops : null;
                if (arrayList2 == null || arrayList2 == arrayList || (wg9Var = ig9Var.d) == null || ig9Var.isFinished) {
                    return;
                }
                ug9 ug9Var = wg9Var.n;
                if (ug9Var != null && ug9Var.a == 0 && (i3 = ug9Var.f) >= 0) {
                    String[] strArr = x51.a;
                    if (i3 < strArr.length) {
                        str = strArr[i3];
                        i = wg9Var.Q7;
                        if (i >= 0) {
                            String[] strArr2 = x51.a;
                            if (i < strArr2.length) {
                                str2 = strArr2[i];
                                if (x51.a(arrayList2)) {
                                    if (str2 != null) {
                                        i2 = 0;
                                        while (true) {
                                            String[] strArr3 = x51.a;
                                            if (i2 < strArr3.length) {
                                                if (!str2.equals(strArr3[i2])) {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                    i2 = wg9.J9;
                                    wg9Var.Q7 = i2;
                                    if (str != null) {
                                        if (wg9Var.r != null) {
                                            wg9Var.r = null;
                                            wg9Var.s = 1.0f;
                                        }
                                        while (true) {
                                            String[] strArr4 = x51.a;
                                            if (r11 >= strArr4.length) {
                                                r11 = wg9.J9;
                                            } else if (!str.equals(strArr4[r11])) {
                                                r11++;
                                            }
                                        }
                                        wg9Var.n = wg9.t(r11);
                                        zk8 zk8Var = wg9Var.c;
                                        if (zk8Var != null) {
                                            ((ig9) zk8Var.b).h0();
                                        }
                                    }
                                    wg9Var.invalidate();
                                }
                                mg9Var = ig9Var.e;
                                if (mg9Var == null || mg9Var.I) {
                                    return;
                                }
                                if (mg9Var.H) {
                                    mg9Var.j();
                                    return;
                                }
                                if (mg9Var.y) {
                                    return;
                                }
                                TLRPC.ShareTheme shareTheme = mg9Var.L;
                                if (!(shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) || (((TLRPC.TL_shareThemeEmojiBackdrop) shareTheme).flags & 1) == 0) {
                                    return;
                                }
                                mg9Var.a(shareTheme);
                                return;
                            }
                        }
                        str2 = null;
                        if (x51.a(arrayList2)) {
                        }
                        mg9Var = ig9Var.e;
                        if (mg9Var == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                str = null;
                i = wg9Var.Q7;
                if (i >= 0) {
                }
                str2 = null;
                if (x51.a(arrayList2)) {
                }
                mg9Var = ig9Var.e;
                if (mg9Var == null) {
                }
                break;
            case 1:
                wg9 wg9Var2 = (wg9) this.b;
                tg9 tg9Var = (tg9) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (tg9Var.G || bitmap == null) {
                    return;
                }
                tg9Var.D = bitmap;
                wg9Var2.invalidate();
                return;
            case 2:
                vf6 vf6Var = (vf6) this.b;
                oq9 oq9Var = (oq9) this.c;
                String str3 = (String) this.d;
                if (vf6Var != null) {
                    try {
                        if ((((fg6) vf6Var).b.compareTo(uf6.c) >= 0 ? 1 : 0) != 0) {
                            oq9Var.a();
                            return;
                        }
                    } catch (n61 e) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str3), e);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + oq9Var);
                return;
            case 3:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str4 = (String) this.c;
                try {
                    e.d(str4.concat(" onSuccess"), new ek8(iOnDoneCallback, ((oq9) this.d).a(), str4, b2));
                    return;
                } catch (RuntimeException e2) {
                    e.f(iOnDoneCallback, str4, e2);
                    mvd.j(e2);
                    return;
                } catch (n61 e3) {
                    e.f(iOnDoneCallback, str4, e3);
                    return;
                }
            case 4:
                vt9 vt9Var = (vt9) this.b;
                w66 w66Var = (w66) this.c;
                c8[] c8VarArr = (c8[]) this.d;
                kt9 kt9Var = vt9Var.d;
                w66Var.J0 = true;
                vk2 vk2Var = vt9Var.s;
                if (vk2Var != null) {
                    vk2Var.a(kt9Var.o(), true);
                }
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(kt9Var.t);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(kt9Var.u);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(kt9Var.v);
                    return;
                }
                return;
            case 5:
                ArrayList arrayList3 = (ArrayList) this.d;
                ms7 ms7Var = (ms7) this.b;
                it9 it9Var = (it9) this.c;
                try {
                    int size = arrayList3.size();
                    while (r11 < size) {
                        Object obj = arrayList3.get(r11);
                        r11++;
                        i5 += ((TL_stars.StarGiftAttribute) obj).getObjectSize();
                    }
                    nativeByteBuffer = new NativeByteBuffer(i5);
                    try {
                        try {
                            Vector.serialize(nativeByteBuffer, arrayList3);
                            sQLitePreparedStatement = ms7Var.b.executeFast("REPLACE INTO star_gift_attributes VALUES(0, ?, ?)");
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.bindLong(2, it9Var.a);
                            sQLitePreparedStatement.step();
                            sQLitePreparedStatement.dispose();
                        } catch (Exception e4) {
                            e = e4;
                            lk4.g(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (nativeByteBuffer == null) {
                                return;
                            }
                            nativeByteBuffer.reuse();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (nativeByteBuffer != null) {
                            nativeByteBuffer.reuse();
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    nativeByteBuffer = null;
                } catch (Throwable th2) {
                    th = th2;
                    nativeByteBuffer = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (nativeByteBuffer != null) {
                    }
                    throw th;
                }
                nativeByteBuffer.reuse();
                return;
            case 6:
                xp5 xp5Var = (xp5) this.b;
                float[] fArr = (float[]) this.c;
                av9 av9Var = (av9) this.d;
                pn9 pn9Var = xp5Var.m1;
                float y = cz6.y((pn9Var.computeVerticalScrollRange() - pn9Var.computeVerticalScrollExtent()) - pn9Var.computeVerticalScrollOffset(), an.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != y) {
                    fArr[0] = y;
                    av9Var.invalidate();
                    return;
                }
                return;
            case 7:
                uy9 uy9Var = (uy9) this.b;
                w66 w66Var2 = (w66) this.c;
                d2a d2aVar = (d2a) this.d;
                if (uy9Var.u4 == w66Var2) {
                    uy9Var.u4 = null;
                    if (uy9Var.N3 && uy9Var.t4 == d2aVar && !d2aVar.L.isEmpty()) {
                        uy9Var.R2();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                uy9 uy9Var2 = (uy9) this.b;
                jn0 jn0Var = (jn0) this.c;
                jn0 jn0Var2 = (jn0) this.d;
                ArrayList arrayList4 = uy9Var2.A4;
                iy9 iy9Var = uy9Var2.y3;
                if (iy9Var == null || jn0Var == null || jn0Var2 == null) {
                    return;
                }
                int indexOf = arrayList4.indexOf(jn0Var);
                int indexOf2 = arrayList4.indexOf(jn0Var2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return;
                }
                while (r11 < arrayList4.size()) {
                    jn0 jn0Var3 = (jn0) arrayList4.get(r11);
                    long j2 = jn0Var3.t;
                    if (j2 != 0) {
                        iy9Var.W(r11, s2a.l((TL_iv.RichText) uy9Var2.x3.get(Long.valueOf(j2))));
                    } else {
                        iy9Var.W(r11, q2a.y(jn0Var3.b));
                    }
                    r11++;
                }
                iy9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 9:
                ((uy9) this.b).m5((jn0) this.c, (String) this.d);
                return;
            case 10:
                l2a l2aVar = (l2a) this.b;
                jn0 jn0Var4 = (jn0) this.c;
                p2a p2aVar = (p2a) this.d;
                n2a n2aVar = l2aVar.a.H;
                if (n2aVar != null) {
                    ((ey9) n2aVar).d(jn0Var4, p2aVar.a, p2aVar.b, p2aVar.c, p2aVar.d, p2aVar.e);
                    return;
                }
                return;
            case 11:
                e3a e3aVar = (e3a) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str5 = e3aVar.b;
                int i6 = e3aVar.a;
                if (tLObject != null) {
                    c57.e0(i6).l1(str5, (TLRPC.Document) tLObject, false);
                } else {
                    e3aVar.a();
                    c57.e0(i6).l1(str5, null, true);
                    if (tL_error != null) {
                        q28.f(i6).d(new wz9(e3aVar, tL_error, b));
                    }
                }
                e3aVar.a();
                return;
            case 12:
                n4a n4aVar = (n4a) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    n4aVar.v();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 13:
                y5a y5aVar = (y5a) this.b;
                u5a u5aVar = (u5a) this.c;
                File file = (File) this.d;
                v5a v5aVar = y5aVar.e;
                long j3 = u5aVar.a;
                lmd lmdVar = (lmd) v5aVar;
                synchronized (lmdVar) {
                    if (lmdVar.d) {
                        return;
                    }
                    lmdVar.c.put(Long.valueOf(j3), new jmd(file));
                    return;
                }
            case 14:
                y5a y5aVar2 = (y5a) this.b;
                r4a r4aVar = (r4a) this.c;
                File file2 = (File) this.d;
                Handler handler = y5aVar2.i;
                try {
                    r4aVar.c(file2);
                    y5aVar2.k();
                    long h = r4aVar.h();
                    y5aVar2.o.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + y5a.i(y5aVar2.V));
                    handler.post(new hv((Object) y5aVar2, h, (byte) 29));
                    return;
                } catch (Exception e6) {
                    handler.post(new k5a(y5aVar2, e6, b3));
                    return;
                }
            case 15:
                z7a z7aVar = (z7a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                String str6 = (String) this.d;
                if (tLObject2 instanceof xnc) {
                    xnc xncVar = (xnc) tLObject2;
                    if (!TextUtils.isEmpty(xncVar.link)) {
                        z7aVar.i(xncVar.link, false);
                        return;
                    }
                }
                z7aVar.i(str6, true);
                return;
            case 16:
                z7a z7aVar2 = (z7a) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.d;
                if (tLObject3 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject3;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    z7aVar2.i(tL_chatInviteExported.link, true);
                    return;
                }
                return;
            case 17:
                m8a m8aVar = (m8a) this.b;
                l8a l8aVar = (l8a) this.c;
                Runnable runnable = (Runnable) this.d;
                if (m8aVar.g != l8aVar) {
                    m8aVar.g = l8aVar;
                    sd4 sd4Var = m8aVar.f;
                    if (sd4Var != null) {
                        if (m8aVar.o && l8aVar != null) {
                            surface = l8aVar.getSurface();
                        }
                        sd4Var.u1(surface);
                        if (l8aVar != null) {
                            sd4 sd4Var2 = m8aVar.f;
                            sd4Var2.B1();
                            cle cleVar = sd4Var2.k0;
                            int i7 = cleVar.a;
                            if (i7 > 0 && (i4 = cleVar.b) > 0) {
                                l8aVar.a(i7, i4);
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
                jaa jaaVar = (jaa) this.b;
                ms7 ms7Var2 = (ms7) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = ms7Var2.b;
                try {
                    try {
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                        executeFast.requery();
                        executeFast.bindLong(1, 0L);
                        executeFast.step();
                        executeFast.dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        int i8 = 0;
                        while (i8 < arrayList5.size()) {
                            iaa iaaVar = (iaa) arrayList5.get(i8);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindLong(1, iaaVar.a);
                            sQLitePreparedStatement2.bindInteger(2, iaaVar.c());
                            sQLitePreparedStatement2.bindInteger(3, iaaVar.c);
                            sQLitePreparedStatement2.bindInteger(4, iaaVar.b ? i8 : 999);
                            sQLitePreparedStatement2.bindInteger(5, iaaVar.i ? 1 : 0);
                            sQLitePreparedStatement2.bindInteger(6, 0);
                            sQLitePreparedStatement2.bindInteger(7, 0);
                            sQLitePreparedStatement2.bindInteger(8, iaaVar.e);
                            sQLitePreparedStatement2.bindLong(9, j);
                            sQLitePreparedStatement2.bindLong(10, iaaVar.f);
                            sQLitePreparedStatement2.bindLong(11, iaaVar.g);
                            sQLitePreparedStatement2.bindLong(12, iaaVar.h);
                            sQLitePreparedStatement2.step();
                            i8++;
                            j = j;
                        }
                        sQLitePreparedStatement2.dispose();
                    } catch (Exception e7) {
                        lk4.g(e7, true);
                        break;
                    }
                    sQLitePreparedStatement2.dispose();
                    an.h3(new haa(jaaVar, b4));
                    return;
                } catch (Throwable th3) {
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                    }
                    throw th3;
                }
            case 19:
                pca pcaVar = (pca) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.c;
                pcaVar.q = arrayList6;
                pcaVar.r = hashMap;
                pcaVar.s = true;
                pcaVar.a.L(arrayList6);
                return;
            case 20:
                zca zcaVar = (zca) this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.c;
                int i9 = zcaVar.d;
                for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                    bx3 q = bx3.q(i9);
                    hh7 hh7Var = (hh7) arrayList7.get(i10);
                    if (hh7Var != null && hh7Var.I0() != null) {
                        an.h3(new yw3(q, hh7Var.I0(), hh7Var, b4));
                    }
                }
                if (!arrayList8.isEmpty()) {
                    bx3.q(i9).j(arrayList8);
                }
                zcaVar.S = false;
                zcaVar.d(true);
                return;
            case 21:
                eea eeaVar = (eea) this.b;
                yp3 yp3Var = (yp3) this.c;
                w66 w66Var3 = (w66) this.d;
                if (aee.h(eeaVar.O0.N0).p()) {
                    yp3Var.getMessagesController().o0(true);
                    eeaVar.S();
                    w51.b0(yp3Var).c(oo6.M0(2131754481, null)).j();
                } else {
                    new w09((org.telegram.ui.ActionBar.e) yp3Var, 3, true).show();
                }
                w66Var3.v();
                return;
            case 22:
                uea ueaVar = (uea) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    ueaVar.getMessagesController().m4(encryptedChat2, false);
                }
                ueaVar.getMessagesStorage().b2(encryptedChat2);
                ueaVar.getNotificationCenter().k(38, encryptedChat2);
                return;
            case 23:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                ap1 ap1Var = (ap1) this.c;
                hh7 hh7Var2 = (hh7) this.d;
                secretMediaViewer.o0 = (byte) 0;
                secretMediaViewer.M0 = null;
                if (ap1Var != null) {
                    ap1Var.run();
                }
                qfa qfaVar = secretMediaViewer.e;
                if (qfaVar != null) {
                    qfaVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    bfa bfaVar = secretMediaViewer.n;
                    TLRPC.Message message = hh7Var2.k;
                    long j4 = message.destroyTimeMillis;
                    long j5 = message.ttl;
                    int i11 = bfa.H;
                    bfaVar.e = false;
                    bfaVar.f = j4;
                    bfaVar.h = j5;
                    bfaVar.n.start();
                    bfaVar.invalidate();
                    if (secretMediaViewer.j1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.s1 || wp7.g1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 24:
                xoa xoaVar = (xoa) this.b;
                String str7 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                xoaVar.w.remove(str7);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 25:
                noa noaVar = (noa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                had hadVar = (had) this.d;
                ooa ooaVar = noaVar.b;
                xoa xoaVar2 = ooaVar.q;
                xoaVar2.H.l(ooaVar.j);
                if (tL_error2 == null) {
                    xoaVar2.getNotificationCenter().k(q28.x1, Long.valueOf(ooaVar.j));
                    return;
                } else {
                    xoaVar2.getNotificationCenter().k(q28.x1, Long.valueOf(ooaVar.j), hadVar, tL_error2);
                    return;
                }
            case 26:
                poa poaVar = (poa) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                qoa qoaVar = poaVar.b;
                if (z) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    qoaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new TLRPC.TL_inputDocument();
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = qoaVar.f;
                    TLRPC.InputDocument inputDocument = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    inputDocument.id = document.id;
                    inputDocument.access_hash = document.access_hash;
                    inputDocument.file_reference = document.file_reference;
                    String str8 = qoaVar.b;
                    if (str8 == null) {
                        str8 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str8;
                    qoaVar.d = document.mime_type;
                } else if (qoaVar.e) {
                    qoaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 27:
                isa isaVar = (isa) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity = isaVar.n0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(tL_authorization);
                    sessionsActivity.e.remove(tL_authorization);
                    sessionsActivity.z0();
                    msa msaVar = sessionsActivity.a;
                    if (msaVar != null) {
                        msaVar.f();
                    }
                    sessionsActivity.x0(true);
                    return;
                }
                return;
            case 28:
                jsa jsaVar = (jsa) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.TL_authorization tL_authorization2 = (TLRPC.TL_authorization) this.d;
                SessionsActivity sessionsActivity2 = jsaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(tL_authorization2);
                    sessionsActivity2.e.remove(tL_authorization2);
                    sessionsActivity2.z0();
                    msa msaVar2 = sessionsActivity2.a;
                    if (msaVar2 != null) {
                        msaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            default:
                lsa lsaVar = (lsa) this.b;
                String str9 = (String) this.c;
                ad1 ad1Var = (ad1) this.d;
                try {
                    byte[] decode = Base64.decode(str9.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    xuc xucVar = new xuc();
                    xucVar.token = decode;
                    lsaVar.c.getConnectionsManager().sendRequest(xucVar, new tn7(lsaVar, ad1Var, (byte) 25));
                    return;
                } catch (Exception e8) {
                    lk4.e("Failed to pass qr code auth", e8);
                    an.h3(new ksa(lsaVar, b4));
                    ad1Var.run();
                    return;
                }
        }
    }

    public /* synthetic */ dg9(Object obj, ArrayList arrayList, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = arrayList;
        this.c = obj2;
    }

    public /* synthetic */ dg9(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
