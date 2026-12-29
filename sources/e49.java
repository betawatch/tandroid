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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class e49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e49(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0293, code lost:
    
        if (r8 == null) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:303:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        pa9 pa9Var;
        String str;
        int i;
        String str2;
        fa9 fa9Var;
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
                i49 i49Var = (i49) this.b;
                voc vocVar = (voc) this.c;
                q45 q45Var = (q45) this.d;
                if (!i49Var.d && vocVar.pinned_to_top && !vocVar.unsaved) {
                    q45Var.d(false, true);
                    i49Var.e.r(vocVar, false, false);
                }
                vocVar.unsaved = !vocVar.unsaved;
                q45Var.i(vocVar, true, i49Var.d);
                i49Var.a.e.n(vocVar, vocVar.unsaved);
                s9e s9eVar = new s9e();
                s9eVar.stargift = i49Var.e.h(vocVar);
                s9eVar.unsave = vocVar.unsaved;
                ConnectionsManager.getInstance(i49Var.b).sendRequest(s9eVar, null);
                return;
            case 1:
                i49 i49Var2 = (i49) this.b;
                voc vocVar2 = (voc) this.c;
                h16 h16Var = (h16) this.d;
                eqa eqaVar = i49Var2.a;
                eqaVar.e.k(i49Var2.e.d, vocVar2);
                h16Var.v();
                eqaVar.r();
                atc c = eqaVar.e.c(i49Var2.e.d);
                if (c != null) {
                    v41.b0(eqaVar.a).R(vocVar2.gift.getDocument(), nm.X2(fj6.a0(null, null, 2131749914, v4b.s1(vocVar2.gift), c.title))).j();
                    return;
                }
                return;
            case 2:
                b69 b69Var = (b69) this.b;
                b69Var.Y = new w59((e) this.c, (TL_wallet.card) this.d, i5);
                b69Var.dismiss();
                return;
            case 3:
                ba9 ba9Var = (ba9) this.b;
                y89 y89Var = (y89) this.c;
                ArrayList<irc> arrayList = (ArrayList) this.d;
                krc krcVar = y89Var.b;
                ArrayList<irc> arrayList2 = krcVar != null ? krcVar.backdrops : null;
                if (arrayList2 == null || arrayList2 == arrayList || (pa9Var = ba9Var.d) == null || ba9Var.isFinished) {
                    return;
                }
                na9 na9Var = pa9Var.n;
                if (na9Var != null && na9Var.a == 0 && (i3 = na9Var.f) >= 0) {
                    String[] strArr = w41.a;
                    if (i3 < strArr.length) {
                        str = strArr[i3];
                        i = pa9Var.V7;
                        if (i >= 0) {
                            String[] strArr2 = w41.a;
                            if (i < strArr2.length) {
                                str2 = strArr2[i];
                                if (w41.a(arrayList2)) {
                                    if (str2 != null) {
                                        i2 = 0;
                                        while (true) {
                                            String[] strArr3 = w41.a;
                                            if (i2 < strArr3.length) {
                                                if (!str2.equals(strArr3[i2])) {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                    i2 = pa9.O9;
                                    pa9Var.V7 = i2;
                                    if (str != null) {
                                        if (pa9Var.r != null) {
                                            pa9Var.r = null;
                                            pa9Var.s = 1.0f;
                                        }
                                        while (true) {
                                            String[] strArr4 = w41.a;
                                            if (i5 >= strArr4.length) {
                                                i5 = pa9.O9;
                                            } else if (!str.equals(strArr4[i5])) {
                                                i5++;
                                            }
                                        }
                                        pa9Var.n = pa9.t(i5);
                                        h39 h39Var = pa9Var.c;
                                        if (h39Var != null) {
                                            ((ba9) h39Var.b).h0();
                                        }
                                    }
                                    pa9Var.invalidate();
                                }
                                fa9Var = ba9Var.e;
                                if (fa9Var == null || fa9Var.I) {
                                    return;
                                }
                                if (fa9Var.H) {
                                    fa9Var.j();
                                    return;
                                }
                                if (fa9Var.y) {
                                    return;
                                }
                                hrc hrcVar = fa9Var.L;
                                if (!(hrcVar instanceof orc) || (((orc) hrcVar).flags & 1) == 0) {
                                    return;
                                }
                                fa9Var.a(hrcVar);
                                return;
                            }
                        }
                        str2 = null;
                        if (w41.a(arrayList2)) {
                        }
                        fa9Var = ba9Var.e;
                        if (fa9Var == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                str = null;
                i = pa9Var.V7;
                if (i >= 0) {
                }
                str2 = null;
                if (w41.a(arrayList2)) {
                }
                fa9Var = ba9Var.e;
                if (fa9Var == null) {
                }
                break;
            case 4:
                pa9 pa9Var2 = (pa9) this.b;
                ma9 ma9Var = (ma9) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (ma9Var.G || bitmap == null) {
                    return;
                }
                ma9Var.D = bitmap;
                pa9Var2.invalidate();
                return;
            case 5:
                z96 z96Var = (z96) this.b;
                ak9 ak9Var = (ak9) this.c;
                String str3 = (String) this.d;
                if (z96Var != null) {
                    try {
                        if ((((ja6) z96Var).b.compareTo(y96.c) >= 0 ? 1 : null) != null) {
                            ak9Var.a();
                            return;
                        }
                    } catch (m51 e) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str3), e);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + ak9Var);
                return;
            case 6:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str4 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str4.concat(" onSuccess"), new ue8(iOnDoneCallback, ((ak9) this.d).a(), str4, b2));
                    return;
                } catch (RuntimeException e2) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str4, e2);
                    cze.i(e2);
                    return;
                } catch (m51 e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str4, e3);
                    return;
                }
            case 7:
                hn9 hn9Var = (hn9) this.b;
                h16 h16Var2 = (h16) this.c;
                a8[] a8VarArr = (a8[]) this.d;
                xm9 xm9Var = hn9Var.d;
                h16Var2.J0 = true;
                ki2 ki2Var = hn9Var.s;
                if (ki2Var != null) {
                    ki2Var.a(xm9Var.p(), true);
                }
                a8 a8Var = a8VarArr[1];
                if (a8Var != null) {
                    a8Var.setChecked(xm9Var.u);
                }
                a8 a8Var2 = a8VarArr[2];
                if (a8Var2 != null) {
                    a8Var2.setChecked(xm9Var.v);
                }
                a8 a8Var3 = a8VarArr[3];
                if (a8Var3 != null) {
                    a8Var3.setChecked(xm9Var.w);
                    return;
                }
                return;
            case 8:
                nk5 nk5Var = (nk5) this.b;
                float[] fArr = (float[]) this.c;
                mo9 mo9Var = (mo9) this.d;
                ch9 ch9Var = nk5Var.m1;
                float z = zt6.z((ch9Var.computeVerticalScrollRange() - ch9Var.computeVerticalScrollExtent()) - ch9Var.computeVerticalScrollOffset(), nm.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != z) {
                    fArr[0] = z;
                    mo9Var.invalidate();
                    return;
                }
                return;
            case 9:
                fs9 fs9Var = (fs9) this.b;
                h16 h16Var3 = (h16) this.c;
                ov9 ov9Var = (ov9) this.d;
                if (fs9Var.u4 == h16Var3) {
                    fs9Var.u4 = null;
                    if (fs9Var.N3 && fs9Var.t4 == ov9Var && !ov9Var.L.isEmpty()) {
                        fs9Var.R2();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                fs9 fs9Var2 = (fs9) this.b;
                nm0 nm0Var = (nm0) this.c;
                nm0 nm0Var2 = (nm0) this.d;
                ArrayList arrayList3 = fs9Var2.A4;
                tr9 tr9Var = fs9Var2.y3;
                if (tr9Var == null || nm0Var == null || nm0Var2 == null) {
                    return;
                }
                int indexOf = arrayList3.indexOf(nm0Var);
                int indexOf2 = arrayList3.indexOf(nm0Var2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return;
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    nm0 nm0Var3 = (nm0) arrayList3.get(i6);
                    long j = nm0Var3.t;
                    if (j != 0) {
                        tr9Var.W(i6, dw9.l((TL_iv.RichText) fs9Var2.x3.get(Long.valueOf(j))));
                    } else {
                        tr9Var.W(i6, bw9.y(nm0Var3.b));
                    }
                }
                tr9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 11:
                ((fs9) this.b).m5((nm0) this.c, (String) this.d);
                return;
            case 12:
                wv9 wv9Var = (wv9) this.b;
                nm0 nm0Var4 = (nm0) this.c;
                aw9 aw9Var = (aw9) this.d;
                yv9 yv9Var = wv9Var.a.H;
                if (yv9Var != null) {
                    ((pr9) yv9Var).d(nm0Var4, aw9Var.a, aw9Var.b, aw9Var.c, aw9Var.d, aw9Var.e);
                    return;
                }
                return;
            case 13:
                pw9 pw9Var = (pw9) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                String str5 = pw9Var.b;
                int i7 = pw9Var.a;
                if (tLObject != null) {
                    zz6.e0(i7).l1(str5, (TLRPC.Document) tLObject, false);
                } else {
                    pw9Var.a();
                    zz6.e0(i7).l1(str5, null, true);
                    if (tL_error != null) {
                        ex7.f(i7).d(new po9(pw9Var, tL_error, b));
                    }
                }
                pw9Var.a();
                return;
            case 14:
                yx9 yx9Var = (yx9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    yx9Var.v();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 15:
                iz9 iz9Var = (iz9) this.b;
                fz9 fz9Var = (fz9) this.c;
                File file = (File) this.d;
                cie cieVar = iz9Var.e;
                long j2 = fz9Var.a;
                synchronized (cieVar) {
                    if (cieVar.d) {
                        return;
                    }
                    cieVar.c.put(Long.valueOf(j2), new bie(file));
                    return;
                }
            case 16:
                iz9 iz9Var2 = (iz9) this.b;
                cy9 cy9Var = (cy9) this.c;
                File file2 = (File) this.d;
                Handler handler = iz9Var2.i;
                try {
                    cy9Var.c(file2);
                    iz9Var2.k();
                    long h = cy9Var.h();
                    iz9Var2.o.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + iz9.i(iz9Var2.V));
                    handler.post(new xy9(iz9Var2, h, i5));
                    return;
                } catch (Exception e4) {
                    handler.post(new vy9(iz9Var2, e4, b3));
                    return;
                }
            case 17:
                d1a d1aVar = (d1a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                dxb dxbVar = (dxb) this.d;
                if (tLObject2 instanceof o2c) {
                    o2c o2cVar = (o2c) tLObject2;
                    if (dxbVar != null) {
                        dxbVar.exported_invite = o2cVar;
                    }
                    d1aVar.i(o2cVar.link, true);
                    return;
                }
                return;
            case 18:
                d1a d1aVar2 = (d1a) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str6 = (String) this.d;
                if (tLObject3 instanceof hjd) {
                    hjd hjdVar = (hjd) tLObject3;
                    if (!TextUtils.isEmpty(hjdVar.link)) {
                        d1aVar2.i(hjdVar.link, false);
                        return;
                    }
                }
                d1aVar2.i(str6, true);
                return;
            case 19:
                p1a p1aVar = (p1a) this.b;
                o1a o1aVar = (o1a) this.c;
                Runnable runnable = (Runnable) this.d;
                if (p1aVar.g != o1aVar) {
                    p1aVar.g = o1aVar;
                    fa4 fa4Var = p1aVar.f;
                    if (fa4Var != null) {
                        if (p1aVar.o && o1aVar != null) {
                            surface = o1aVar.getSurface();
                        }
                        fa4Var.u1(surface);
                        if (o1aVar != null) {
                            fa4 fa4Var2 = p1aVar.f;
                            fa4Var2.B1();
                            ahf ahfVar = fa4Var2.k0;
                            int i8 = ahfVar.a;
                            if (i8 > 0 && (i4 = ahfVar.b) > 0) {
                                o1aVar.a(i8, i4);
                            }
                        }
                    }
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 20:
                n3a n3aVar = (n3a) this.b;
                cn7 cn7Var = (cn7) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                try {
                    try {
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                        executeFast.requery();
                        executeFast.bindLong(1, 0L);
                        executeFast.step();
                        executeFast.dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                            m3a m3aVar = (m3a) arrayList4.get(i9);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindLong(1, m3aVar.a);
                            sQLitePreparedStatement.bindInteger(2, m3aVar.c());
                            sQLitePreparedStatement.bindInteger(3, m3aVar.c);
                            sQLitePreparedStatement.bindInteger(4, m3aVar.b ? i9 : 999);
                            sQLitePreparedStatement.bindInteger(5, m3aVar.i ? 1 : 0);
                            sQLitePreparedStatement.bindInteger(6, 0);
                            sQLitePreparedStatement.bindInteger(7, 0);
                            sQLitePreparedStatement.bindInteger(8, m3aVar.e);
                            sQLitePreparedStatement.bindLong(9, 0L);
                            sQLitePreparedStatement.bindLong(10, m3aVar.f);
                            sQLitePreparedStatement.bindLong(11, m3aVar.g);
                            sQLitePreparedStatement.bindLong(12, m3aVar.h);
                            sQLitePreparedStatement.step();
                        }
                        sQLitePreparedStatement.dispose();
                    } finally {
                    }
                } catch (Exception e5) {
                    ug4.g(e5, true);
                    break;
                }
                sQLitePreparedStatement.dispose();
                nm.h3(new j3a(n3aVar, b4));
                return;
            case 21:
                q5a q5aVar = (q5a) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                q5aVar.q = arrayList5;
                q5aVar.r = hashMap;
                q5aVar.s = true;
                q5aVar.a.H1(arrayList5);
                return;
            case 22:
                z5a z5aVar = (z5a) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                int i10 = z5aVar.d;
                for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                    bu3 q = bu3.q(i10);
                    dc7 dc7Var = (dc7) arrayList6.get(i11);
                    if (dc7Var != null && dc7Var.I0() != null) {
                        nm.h3(new yt3(q, dc7Var.I0(), dc7Var, b4));
                    }
                }
                if (!arrayList7.isEmpty()) {
                    bu3.q(i10).j(arrayList7);
                }
                z5aVar.S = false;
                z5aVar.d(true);
                return;
            case 23:
                e7a e7aVar = (e7a) this.b;
                an3 an3Var = (an3) this.c;
                h16 h16Var4 = (h16) this.d;
                if (t9f.h(e7aVar.O0.N0).p()) {
                    an3Var.getMessagesController().o0(true);
                    e7aVar.S();
                    v41.b0(an3Var).c(fj6.M0(2131754481, null)).j();
                } else {
                    new dv8((e) an3Var, 3, true).show();
                }
                h16Var4.v();
                return;
            case 24:
                t7a t7aVar = (t7a) this.b;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
                TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) this.d;
                if (encryptedChat != null) {
                    t7aVar.getMessagesController().k4(encryptedChat2, false);
                }
                t7aVar.getMessagesStorage().c2(encryptedChat2);
                t7aVar.getNotificationCenter().k(38, encryptedChat2);
                return;
            case 25:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                rn1 rn1Var = (rn1) this.c;
                dc7 dc7Var2 = (dc7) this.d;
                secretMediaViewer.o0 = (byte) 0;
                secretMediaViewer.M0 = null;
                if (rn1Var != null) {
                    rn1Var.run();
                }
                p8a p8aVar = secretMediaViewer.e;
                if (p8aVar != null) {
                    p8aVar.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    a8a a8aVar = secretMediaViewer.n;
                    TLRPC.Message message = dc7Var2.k;
                    long j3 = message.destroyTimeMillis;
                    long j4 = message.ttl;
                    int i12 = a8a.H;
                    a8aVar.e = false;
                    a8aVar.f = j3;
                    a8aVar.h = j4;
                    a8aVar.n.start();
                    a8aVar.invalidate();
                    if (secretMediaViewer.j1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.s1 || mk7.g1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 26:
                oha ohaVar = (oha) this.b;
                String str7 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ohaVar.w.remove(str7);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 27:
                eha ehaVar = (eha) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                m6e m6eVar = (m6e) this.d;
                fha fhaVar = ehaVar.b;
                oha ohaVar2 = fhaVar.q;
                ohaVar2.H.l(fhaVar.j);
                if (tL_error2 == null) {
                    ohaVar2.getNotificationCenter().k(ex7.x1, Long.valueOf(fhaVar.j));
                    return;
                } else {
                    ohaVar2.getNotificationCenter().k(ex7.x1, Long.valueOf(fhaVar.j), m6eVar, tL_error2);
                    return;
                }
            case 28:
                gha ghaVar = (gha) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z2 = tLObject4 instanceof TLRPC.TL_messageMediaDocument;
                hha hhaVar = ghaVar.b;
                if (z2) {
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem = new TLRPC.TL_inputStickerSetItem();
                    hhaVar.f = tL_inputStickerSetItem;
                    tL_inputStickerSetItem.document = new z5c((byte) 0);
                    TLRPC.TL_inputStickerSetItem tL_inputStickerSetItem2 = hhaVar.f;
                    y5c y5cVar = tL_inputStickerSetItem2.document;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject4).document;
                    y5cVar.id = document.id;
                    y5cVar.access_hash = document.access_hash;
                    y5cVar.file_reference = document.file_reference;
                    String str8 = hhaVar.b;
                    if (str8 == null) {
                        str8 = "";
                    }
                    tL_inputStickerSetItem2.emoji = str8;
                    hhaVar.d = document.mime_type;
                } else if (hhaVar.e) {
                    hhaVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            default:
                tka tkaVar = (tka) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                isb isbVar = (isb) this.d;
                SessionsActivity sessionsActivity = tkaVar.n0;
                if (tL_error3 == null) {
                    sessionsActivity.d.remove(isbVar);
                    sessionsActivity.e.remove(isbVar);
                    sessionsActivity.z0();
                    n82 n82Var = sessionsActivity.a;
                    if (n82Var != null) {
                        n82Var.f();
                    }
                    sessionsActivity.x0(true);
                    return;
                }
                return;
        }
    }
}
