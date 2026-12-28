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
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d89(ArrayList arrayList, xl7 xl7Var, jo4 jo4Var) {
        this.a = (byte) 5;
        this.d = arrayList;
        this.b = xl7Var;
        this.c = jo4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x030d, code lost:
    
        if (r10 == null) goto L99;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x06e9  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:400:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [org.telegram.SQLite.SQLitePreparedStatement] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [org.telegram.SQLite.SQLitePreparedStatement] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [org.telegram.SQLite.SQLitePreparedStatement] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26, types: [org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r3v28, types: [org.telegram.tgnet.NativeByteBuffer, org.telegram.tgnet.OutputSerializedData] */
    /* JADX WARN: Type inference failed for: r3v60 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        w89 w89Var;
        String str;
        int i;
        String str2;
        m89 m89Var;
        int i2;
        int i3;
        int i4;
        ?? r3 = 6;
        ?? r32 = 6;
        byte b = 4;
        long j = 0;
        int i5 = 8;
        byte b2 = 3;
        ?? r10 = 0;
        r10 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r10 = null;
        Surface surface = null;
        r10 = 0;
        r10 = 0;
        r10 = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                i89 i89Var = (i89) this.b;
                e79 e79Var = (e79) this.c;
                ArrayList<qoc> arrayList = (ArrayList) this.d;
                soc socVar = e79Var.b;
                ArrayList<qoc> arrayList2 = socVar != null ? socVar.backdrops : null;
                if (arrayList2 == null || arrayList2 == arrayList || (w89Var = i89Var.d) == null || i89Var.isFinished) {
                    return;
                }
                u89 u89Var = w89Var.n;
                if (u89Var != null && u89Var.a == 0 && (i3 = u89Var.f) >= 0) {
                    String[] strArr = v41.a;
                    if (i3 < strArr.length) {
                        str = strArr[i3];
                        i = w89Var.Q7;
                        if (i >= 0) {
                            String[] strArr2 = v41.a;
                            if (i < strArr2.length) {
                                str2 = strArr2[i];
                                if (v41.a(arrayList2)) {
                                    if (str2 != null) {
                                        i2 = 0;
                                        while (true) {
                                            String[] strArr3 = v41.a;
                                            if (i2 < strArr3.length) {
                                                if (!str2.equals(strArr3[i2])) {
                                                    i2++;
                                                }
                                            }
                                        }
                                        w89Var.Q7 = i2;
                                        if (str != null) {
                                            if (w89Var.r != null) {
                                                w89Var.r = null;
                                                w89Var.s = 1.0f;
                                            }
                                            while (true) {
                                                String[] strArr4 = v41.a;
                                                if (r11 >= strArr4.length) {
                                                    r11 = w89.J9;
                                                } else if (!str.equals(strArr4[r11])) {
                                                    r11++;
                                                }
                                            }
                                            w89Var.n = w89.t(r11);
                                            q19 q19Var = w89Var.c;
                                            if (q19Var != null) {
                                                ((i89) q19Var.b).h0();
                                            }
                                        }
                                        w89Var.invalidate();
                                    }
                                    i2 = w89.J9;
                                    w89Var.Q7 = i2;
                                    if (str != null) {
                                    }
                                    w89Var.invalidate();
                                }
                                m89Var = i89Var.e;
                                if (m89Var == null || m89Var.I) {
                                    return;
                                }
                                if (m89Var.H) {
                                    m89Var.j();
                                    return;
                                }
                                if (m89Var.y) {
                                    return;
                                }
                                poc pocVar = m89Var.L;
                                if (!(pocVar instanceof woc) || (((woc) pocVar).flags & 1) == 0) {
                                    return;
                                }
                                m89Var.a(pocVar);
                                return;
                            }
                        }
                        str2 = null;
                        if (v41.a(arrayList2)) {
                        }
                        m89Var = i89Var.e;
                        if (m89Var == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                str = null;
                i = w89Var.Q7;
                if (i >= 0) {
                }
                str2 = null;
                if (v41.a(arrayList2)) {
                }
                m89Var = i89Var.e;
                if (m89Var == null) {
                }
                break;
            case 1:
                w89 w89Var2 = (w89) this.b;
                t89 t89Var = (t89) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (t89Var.G || bitmap == null) {
                    return;
                }
                t89Var.D = bitmap;
                w89Var2.invalidate();
                return;
            case 2:
                v96 v96Var = (v96) this.b;
                ii9 ii9Var = (ii9) this.c;
                String str3 = (String) this.d;
                if (v96Var != null) {
                    try {
                        if ((((fa6) v96Var).b.compareTo(u96.c) >= 0 ? 1 : 0) != 0) {
                            ii9Var.a();
                            return;
                        }
                    } catch (l51 e) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str3), e);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + ii9Var);
                return;
            case 3:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str4 = (String) this.c;
                try {
                    e.d(str4.concat(" onSuccess"), new bd8(iOnDoneCallback, ((ii9) this.d).a(), str4, b));
                    return;
                } catch (RuntimeException e2) {
                    e.f(iOnDoneCallback, str4, e2);
                    wte.l(e2);
                    return;
                } catch (l51 e3) {
                    e.f(iOnDoneCallback, str4, e3);
                    return;
                }
            case 4:
                ol9 ol9Var = (ol9) this.b;
                g16 g16Var = (g16) this.c;
                a8[] a8VarArr = (a8[]) this.d;
                dl9 dl9Var = ol9Var.d;
                g16Var.J0 = true;
                ji2 ji2Var = ol9Var.s;
                if (ji2Var != null) {
                    ji2Var.a(dl9Var.o(), true);
                }
                a8 a8Var = a8VarArr[1];
                if (a8Var != null) {
                    a8Var.setChecked(dl9Var.t);
                }
                a8 a8Var2 = a8VarArr[2];
                if (a8Var2 != null) {
                    a8Var2.setChecked(dl9Var.u);
                }
                a8 a8Var3 = a8VarArr[3];
                if (a8Var3 != null) {
                    a8Var3.setChecked(dl9Var.v);
                    return;
                }
                return;
            case 5:
                ArrayList arrayList3 = (ArrayList) this.d;
                xl7 xl7Var = (xl7) this.b;
                jo4 jo4Var = (jo4) this.c;
                try {
                    try {
                        int size = arrayList3.size();
                        while (r11 < size) {
                            Object obj = arrayList3.get(r11);
                            r11++;
                            i5 += ((fpc) obj).getObjectSize();
                        }
                        r3 = new NativeByteBuffer(i5);
                        try {
                            Vector.serialize(r3, arrayList3);
                            r10 = xl7Var.b.executeFast("REPLACE INTO star_gift_attributes VALUES(0, ?, ?)");
                            r10.bindByteBuffer(1, r3);
                            r10.bindLong(2, jo4Var.a);
                            r10.step();
                            r10.dispose();
                        } catch (Exception e4) {
                            e = e4;
                            tg4.g(e, true);
                            if (r10 != 0) {
                                r10.dispose();
                            }
                            if (r3 == 0) {
                                return;
                            }
                            r3.reuse();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (r10 != 0) {
                            r10.dispose();
                        }
                        if (r3 != 0) {
                            r3.reuse();
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    r3 = 0;
                } catch (Throwable th2) {
                    th = th2;
                    r3 = 0;
                    if (r10 != 0) {
                    }
                    if (r3 != 0) {
                    }
                    throw th;
                }
                r3.reuse();
                return;
            case 6:
                lk5 lk5Var = (lk5) this.b;
                float[] fArr = (float[]) this.c;
                tm9 tm9Var = (tm9) this.d;
                kf9 kf9Var = lk5Var.m1;
                float z = ss6.z((kf9Var.computeVerticalScrollRange() - kf9Var.computeVerticalScrollExtent()) - kf9Var.computeVerticalScrollOffset(), nm.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != z) {
                    fArr[0] = z;
                    tm9Var.invalidate();
                    return;
                }
                return;
            case 7:
                mq9 mq9Var = (mq9) this.b;
                g16 g16Var2 = (g16) this.c;
                ut9 ut9Var = (ut9) this.d;
                if (mq9Var.u4 == g16Var2) {
                    mq9Var.u4 = null;
                    if (mq9Var.N3 && mq9Var.t4 == ut9Var && !ut9Var.L.isEmpty()) {
                        mq9Var.R2();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                mq9 mq9Var2 = (mq9) this.b;
                nm0 nm0Var = (nm0) this.c;
                nm0 nm0Var2 = (nm0) this.d;
                ArrayList arrayList4 = mq9Var2.A4;
                aq9 aq9Var = mq9Var2.y3;
                if (aq9Var == null || nm0Var == null || nm0Var2 == null) {
                    return;
                }
                int indexOf = arrayList4.indexOf(nm0Var);
                int indexOf2 = arrayList4.indexOf(nm0Var2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return;
                }
                while (r11 < arrayList4.size()) {
                    nm0 nm0Var3 = (nm0) arrayList4.get(r11);
                    long j2 = nm0Var3.t;
                    if (j2 != 0) {
                        aq9Var.W(r11, ju9.l((TL_iv.RichText) mq9Var2.x3.get(Long.valueOf(j2))));
                    } else {
                        aq9Var.W(r11, hu9.y(nm0Var3.b));
                    }
                    r11++;
                }
                aq9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 9:
                ((mq9) this.b).m5((nm0) this.c, (String) this.d);
                return;
            case 10:
                cu9 cu9Var = (cu9) this.b;
                nm0 nm0Var4 = (nm0) this.c;
                gu9 gu9Var = (gu9) this.d;
                eu9 eu9Var = cu9Var.a.H;
                if (eu9Var != null) {
                    ((wp9) eu9Var).d(nm0Var4, gu9Var.a, gu9Var.b, gu9Var.c, gu9Var.d, gu9Var.e);
                    return;
                }
                return;
            case 11:
                vu9 vu9Var = (vu9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str5 = vu9Var.b;
                int i6 = vu9Var.a;
                if (tLObject != null) {
                    sy6.e0(i6).l1(str5, (TLRPC.Document) tLObject, false);
                } else {
                    vu9Var.a();
                    sy6.e0(i6).l1(str5, null, true);
                    if (tL_error != null) {
                        yv7.f(i6).d(new or9(vu9Var, tL_error, r32));
                    }
                }
                vu9Var.a();
                return;
            case 12:
                ew9 ew9Var = (ew9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    ew9Var.v();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 13:
                ox9 ox9Var = (ox9) this.b;
                lx9 lx9Var = (lx9) this.c;
                File file = (File) this.d;
                gfe gfeVar = ox9Var.e;
                long j3 = lx9Var.a;
                synchronized (gfeVar) {
                    if (gfeVar.d) {
                        return;
                    }
                    gfeVar.c.put(Long.valueOf(j3), new ffe(file));
                    return;
                }
            case 14:
                ox9 ox9Var2 = (ox9) this.b;
                iw9 iw9Var = (iw9) this.c;
                File file2 = (File) this.d;
                Handler handler = ox9Var2.i;
                try {
                    iw9Var.c(file2);
                    ox9Var2.k();
                    long h = iw9Var.h();
                    ox9Var2.o.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + ox9.i(ox9Var2.V));
                    handler.post(new tu((Object) ox9Var2, h, (byte) 29));
                    return;
                } catch (Exception e6) {
                    handler.post(new bx9(ox9Var2, e6, b2));
                    return;
                }
            case 15:
                kz9 kz9Var = (kz9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                vub vubVar = (vub) this.d;
                if (tLObject2 instanceof xzb) {
                    xzb xzbVar = (xzb) tLObject2;
                    if (vubVar != null) {
                        vubVar.exported_invite = xzbVar;
                    }
                    kz9Var.i(xzbVar.link, true);
                    return;
                }
                return;
            case 16:
                kz9 kz9Var2 = (kz9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str6 = (String) this.d;
                if (tLObject3 instanceof ngd) {
                    ngd ngdVar = (ngd) tLObject3;
                    if (!TextUtils.isEmpty(ngdVar.link)) {
                        kz9Var2.i(ngdVar.link, false);
                        return;
                    }
                }
                kz9Var2.i(str6, true);
                return;
            case 17:
                wz9 wz9Var = (wz9) this.b;
                vz9 vz9Var = (vz9) this.c;
                Runnable runnable = (Runnable) this.d;
                if (wz9Var.g != vz9Var) {
                    wz9Var.g = vz9Var;
                    ea4 ea4Var = wz9Var.f;
                    if (ea4Var != null) {
                        if (wz9Var.o && vz9Var != null) {
                            surface = vz9Var.getSurface();
                        }
                        ea4Var.u1(surface);
                        if (vz9Var != null) {
                            ea4 ea4Var2 = wz9Var.f;
                            ea4Var2.B1();
                            edf edfVar = ea4Var2.k0;
                            int i7 = edfVar.a;
                            if (i7 > 0 && (i4 = edfVar.b) > 0) {
                                vz9Var.a(i7, i4);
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
                s1a s1aVar = (s1a) this.b;
                xl7 xl7Var2 = (xl7) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = xl7Var2.b;
                try {
                    try {
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                        executeFast.requery();
                        executeFast.bindLong(1, 0L);
                        executeFast.step();
                        executeFast.dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        int i8 = 0;
                        while (i8 < arrayList5.size()) {
                            r1a r1aVar = (r1a) arrayList5.get(i8);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindLong(1, r1aVar.a);
                            sQLitePreparedStatement.bindInteger(2, r1aVar.c());
                            sQLitePreparedStatement.bindInteger(3, r1aVar.c);
                            sQLitePreparedStatement.bindInteger(4, r1aVar.b ? i8 : 999);
                            sQLitePreparedStatement.bindInteger(5, r1aVar.i ? 1 : 0);
                            sQLitePreparedStatement.bindInteger(6, 0);
                            sQLitePreparedStatement.bindInteger(7, 0);
                            sQLitePreparedStatement.bindInteger(8, r1aVar.e);
                            sQLitePreparedStatement.bindLong(9, j);
                            sQLitePreparedStatement.bindLong(10, r1aVar.f);
                            sQLitePreparedStatement.bindLong(11, r1aVar.g);
                            sQLitePreparedStatement.bindLong(12, r1aVar.h);
                            sQLitePreparedStatement.step();
                            i8++;
                            j = j;
                        }
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e7) {
                        tg4.g(e7, true);
                        break;
                    }
                    sQLitePreparedStatement.dispose();
                    nm.h3(new q1a(s1aVar, b3));
                    return;
                } catch (Throwable th3) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th3;
                }
            case 19:
                v3a v3aVar = (v3a) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.c;
                v3aVar.q = arrayList6;
                v3aVar.r = hashMap;
                v3aVar.s = true;
                v3aVar.a.F1(arrayList6);
                return;
            case 20:
                e4a e4aVar = (e4a) this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.c;
                int i9 = e4aVar.d;
                for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                    au3 q = au3.q(i9);
                    xa7 xa7Var = (xa7) arrayList7.get(i10);
                    if (xa7Var != null && xa7Var.I0() != null) {
                        nm.h3(new xt3(q, xa7Var.I0(), xa7Var, b3));
                    }
                }
                if (!arrayList8.isEmpty()) {
                    au3.q(i9).j(arrayList8);
                }
                e4aVar.S = false;
                e4aVar.d(true);
                return;
            case 21:
                i5a i5aVar = (i5a) this.b;
                zm3 zm3Var = (zm3) this.c;
                g16 g16Var3 = (g16) this.d;
                if (b6f.h(i5aVar.O0.N0).p()) {
                    zm3Var.getMessagesController().o0(true);
                    i5aVar.S();
                    u41.b0(zm3Var).c(ki6.M0(2131754481, null)).j();
                } else {
                    new lt8((org.telegram.ui.ActionBar.e) zm3Var, 3, true).show();
                }
                g16Var3.v();
                return;
            case 22:
                y5a y5aVar = (y5a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    y5aVar.getMessagesController().m4(encryptedChat2, false);
                }
                y5aVar.getMessagesStorage().b2(encryptedChat2);
                y5aVar.getNotificationCenter().k(38, encryptedChat2);
                return;
            case 23:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                qn1 qn1Var = (qn1) this.c;
                xa7 xa7Var2 = (xa7) this.d;
                secretMediaViewer.o0 = (byte) 0;
                secretMediaViewer.M0 = null;
                if (qn1Var != null) {
                    qn1Var.run();
                }
                u6a u6aVar = secretMediaViewer.e;
                if (u6aVar != null) {
                    u6aVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    f6a f6aVar = secretMediaViewer.n;
                    TLRPC.Message message = xa7Var2.k;
                    long j4 = message.destroyTimeMillis;
                    long j5 = message.ttl;
                    int i11 = f6a.H;
                    f6aVar.e = false;
                    f6aVar.f = j4;
                    f6aVar.h = j5;
                    f6aVar.n.start();
                    f6aVar.invalidate();
                    if (secretMediaViewer.j1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.s1 || gj7.g1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 24:
                vfa vfaVar = (vfa) this.b;
                String str7 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                vfaVar.w.remove(str7);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 25:
                lfa lfaVar = (lfa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                p3e p3eVar = (p3e) this.d;
                mfa mfaVar = lfaVar.b;
                vfa vfaVar2 = mfaVar.q;
                vfaVar2.H.l(mfaVar.j);
                if (tL_error2 == null) {
                    vfaVar2.getNotificationCenter().k(yv7.x1, Long.valueOf(mfaVar.j));
                    return;
                } else {
                    vfaVar2.getNotificationCenter().k(yv7.x1, Long.valueOf(mfaVar.j), p3eVar, tL_error2);
                    return;
                }
            case 26:
                nfa nfaVar = (nfa) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z2 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                ofa ofaVar = nfaVar.b;
                if (z2) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    ofaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new i3c((byte) 0);
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = ofaVar.f;
                    h3c h3cVar = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    h3cVar.id = document.id;
                    h3cVar.access_hash = document.access_hash;
                    h3cVar.file_reference = document.file_reference;
                    String str8 = ofaVar.b;
                    if (str8 == null) {
                        str8 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str8;
                    ofaVar.d = document.mime_type;
                } else if (ofaVar.e) {
                    ofaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            case 27:
                zia ziaVar = (zia) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                aqb aqbVar = (aqb) this.d;
                SessionsActivity sessionsActivity = ziaVar.n0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(aqbVar);
                    sessionsActivity.e.remove(aqbVar);
                    sessionsActivity.z0();
                    m82 m82Var = sessionsActivity.a;
                    if (m82Var != null) {
                        m82Var.f();
                    }
                    sessionsActivity.x0(true);
                    return;
                }
                return;
            case 28:
                aja ajaVar = (aja) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                aqb aqbVar2 = (aqb) this.d;
                SessionsActivity sessionsActivity2 = ajaVar.a;
                if (tL_error4 == null) {
                    sessionsActivity2.d.remove(aqbVar2);
                    sessionsActivity2.e.remove(aqbVar2);
                    sessionsActivity2.z0();
                    m82 m82Var2 = sessionsActivity2.a;
                    if (m82Var2 != null) {
                        m82Var2.f();
                        return;
                    }
                    return;
                }
                return;
            default:
                cja cjaVar = (cja) this.b;
                String str9 = (String) this.c;
                tb1 tb1Var = (tb1) this.d;
                try {
                    byte[] decode = Base64.decode(str9.substring(17).replaceAll("\\/", "_").replaceAll("\\+", "-"), 8);
                    jod jodVar = new jod();
                    jodVar.token = decode;
                    cjaVar.c.getConnectionsManager().sendRequest(jodVar, new eh7(cjaVar, tb1Var, (byte) 25));
                    return;
                } catch (Exception e8) {
                    tg4.e("Failed to pass qr code auth", e8);
                    nm.h3(new bja(cjaVar, b3));
                    tb1Var.run();
                    return;
                }
        }
    }

    public /* synthetic */ d89(Object obj, ArrayList arrayList, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = arrayList;
        this.c = obj2;
    }

    public /* synthetic */ d89(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
