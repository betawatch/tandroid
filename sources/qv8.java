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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qv8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0299, code lost:
    
        if (r8 == null) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:303:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        v19 v19Var;
        String str;
        int i;
        String str2;
        l19 l19Var;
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
                uv8 uv8Var = (uv8) this.b;
                btc btcVar = (btc) this.c;
                b05 b05Var = (b05) this.d;
                if (!uv8Var.d && btcVar.pinned_to_top && !btcVar.unsaved) {
                    b05Var.d(false, true);
                    uv8Var.e.r(btcVar, false, false);
                }
                btcVar.unsaved = !btcVar.unsaved;
                b05Var.i(btcVar, true, uv8Var.d);
                uv8Var.a.e.n(btcVar, btcVar.unsaved);
                bje bjeVar = new bje();
                bjeVar.stargift = uv8Var.e.h(btcVar);
                bjeVar.unsave = btcVar.unsaved;
                ConnectionsManager.getInstance(uv8Var.b).sendRequest(bjeVar, null);
                return;
            case 1:
                uv8 uv8Var2 = (uv8) this.b;
                btc btcVar2 = (btc) this.c;
                uv5 uv5Var = (uv5) this.d;
                cfa cfaVar = uv8Var2.a;
                cfaVar.e.k(uv8Var2.e.d, btcVar2);
                uv5Var.v();
                cfaVar.r();
                hxc c = cfaVar.e.c(uv8Var2.e.d);
                if (c != null) {
                    d41.b0(cfaVar.a).R(vci.b(btcVar2.gift), pm.X2(md6.a0(null, null, 2131749914, bta.t1(btcVar2.gift), c.title))).j();
                    return;
                }
                return;
            case 2:
                lx8 lx8Var = (lx8) this.b;
                lx8Var.Y = new ix8((e) this.c, (tud) this.d, i5);
                lx8Var.dismiss();
                return;
            case 3:
                h19 h19Var = (h19) this.b;
                g09 g09Var = (g09) this.c;
                ArrayList<ovc> arrayList = (ArrayList) this.d;
                qvc qvcVar = (qvc) g09Var.d;
                ArrayList<ovc> arrayList2 = qvcVar != null ? qvcVar.backdrops : null;
                if (arrayList2 == null || arrayList2 == arrayList || (v19Var = h19Var.d) == null || h19Var.isFinished) {
                    return;
                }
                t19 t19Var = v19Var.n;
                if (t19Var != null && t19Var.a == 0 && (i3 = t19Var.f) >= 0) {
                    String[] strArr = e41.a;
                    if (i3 < strArr.length) {
                        str = strArr[i3];
                        i = v19Var.V7;
                        if (i >= 0) {
                            String[] strArr2 = e41.a;
                            if (i < strArr2.length) {
                                str2 = strArr2[i];
                                if (e41.a(arrayList2)) {
                                    if (str2 != null) {
                                        i2 = 0;
                                        while (true) {
                                            String[] strArr3 = e41.a;
                                            if (i2 < strArr3.length) {
                                                if (!str2.equals(strArr3[i2])) {
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                    i2 = v19.O9;
                                    v19Var.V7 = i2;
                                    if (str != null) {
                                        if (v19Var.r != null) {
                                            v19Var.r = null;
                                            v19Var.s = 1.0f;
                                        }
                                        while (true) {
                                            String[] strArr4 = e41.a;
                                            if (i5 >= strArr4.length) {
                                                i5 = v19.O9;
                                            } else if (!str.equals(strArr4[i5])) {
                                                i5++;
                                            }
                                        }
                                        v19Var.n = v19.t(i5);
                                        dk8 dk8Var = v19Var.c;
                                        if (dk8Var != null) {
                                            ((h19) dk8Var.b).e0();
                                        }
                                    }
                                    v19Var.invalidate();
                                }
                                l19Var = h19Var.e;
                                if (l19Var == null || l19Var.I) {
                                    return;
                                }
                                if (l19Var.H) {
                                    l19Var.j();
                                    return;
                                }
                                if (l19Var.y) {
                                    return;
                                }
                                nvc nvcVar = l19Var.L;
                                if (!(nvcVar instanceof uvc) || (((uvc) nvcVar).flags & 1) == 0) {
                                    return;
                                }
                                l19Var.a(nvcVar);
                                return;
                            }
                        }
                        str2 = null;
                        if (e41.a(arrayList2)) {
                        }
                        l19Var = h19Var.e;
                        if (l19Var == null) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
                str = null;
                i = v19Var.V7;
                if (i >= 0) {
                }
                str2 = null;
                if (e41.a(arrayList2)) {
                }
                l19Var = h19Var.e;
                if (l19Var == null) {
                }
                break;
            case 4:
                v19 v19Var2 = (v19) this.b;
                s19 s19Var = (s19) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (s19Var.G || bitmap == null) {
                    return;
                }
                s19Var.D = bitmap;
                v19Var2.invalidate();
                return;
            case 5:
                j46 j46Var = (j46) this.b;
                xa9 xa9Var = (xa9) this.c;
                String str3 = (String) this.d;
                if (j46Var != null) {
                    try {
                        if ((((t46) j46Var).b.compareTo(i46.c) >= 0 ? 1 : null) != null) {
                            xa9Var.a();
                            return;
                        }
                    } catch (u41 e) {
                        Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str3), e);
                        return;
                    }
                }
                Log.w("CarApp.Dispatch", "Lifecycle is not at least created when dispatching " + xa9Var);
                return;
            case 6:
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
                String str4 = (String) this.c;
                try {
                    androidx.car.app.utils.e.d(str4.concat(" onSuccess"), new k78(iOnDoneCallback, ((xa9) this.d).a(), str4, b2));
                    return;
                } catch (RuntimeException e2) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str4, e2);
                    o7f.i(e2);
                    return;
                } catch (u41 e3) {
                    androidx.car.app.utils.e.f(iOnDoneCallback, str4, e3);
                    return;
                }
            case 7:
                zd9 zd9Var = (zd9) this.b;
                uv5 uv5Var2 = (uv5) this.c;
                c8[] c8VarArr = (c8[]) this.d;
                pd9 pd9Var = zd9Var.d;
                uv5Var2.J0 = true;
                cg2 cg2Var = zd9Var.s;
                if (cg2Var != null) {
                    cg2Var.a(pd9Var.p(), true);
                }
                c8 c8Var = c8VarArr[1];
                if (c8Var != null) {
                    c8Var.setChecked(pd9Var.u);
                }
                c8 c8Var2 = c8VarArr[2];
                if (c8Var2 != null) {
                    c8Var2.setChecked(pd9Var.v);
                }
                c8 c8Var3 = c8VarArr[3];
                if (c8Var3 != null) {
                    c8Var3.setChecked(pd9Var.w);
                    return;
                }
                return;
            case 8:
                pf5 pf5Var = (pf5) this.b;
                float[] fArr = (float[]) this.c;
                ef9 ef9Var = (ef9) this.d;
                a89 a89Var = pf5Var.m1;
                float A = tm6.A((a89Var.computeVerticalScrollRange() - a89Var.computeVerticalScrollExtent()) - a89Var.computeVerticalScrollOffset(), pm.M(24.0f), 1.0f, 0.0f);
                if (fArr[0] != A) {
                    fArr[0] = A;
                    ef9Var.invalidate();
                    return;
                }
                return;
            case 9:
                ni9 ni9Var = (ni9) this.b;
                uv5 uv5Var3 = (uv5) this.c;
                nl9 nl9Var = (nl9) this.d;
                if (ni9Var.u4 == uv5Var3) {
                    ni9Var.u4 = null;
                    if (ni9Var.N3 && ni9Var.t4 == nl9Var && !nl9Var.L.isEmpty()) {
                        ni9Var.R2();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ni9 ni9Var2 = (ni9) this.b;
                em0 em0Var = (em0) this.c;
                em0 em0Var2 = (em0) this.d;
                ArrayList arrayList3 = ni9Var2.A4;
                di9 di9Var = ni9Var2.y3;
                if (di9Var == null || em0Var == null || em0Var2 == null) {
                    return;
                }
                int indexOf = arrayList3.indexOf(em0Var);
                int indexOf2 = arrayList3.indexOf(em0Var2);
                if (indexOf < 0 || indexOf2 < 0) {
                    return;
                }
                for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                    em0 em0Var3 = (em0) arrayList3.get(i6);
                    long j = em0Var3.t;
                    if (j != 0) {
                        di9Var.W(i6, gqg.l((qrc) ni9Var2.x3.get(Long.valueOf(j))));
                    } else {
                        di9Var.W(i6, wl9.y(em0Var3.b));
                    }
                }
                di9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
                return;
            case 11:
                ((ni9) this.b).m5((em0) this.c, (String) this.d);
                return;
            case 12:
                vm7 vm7Var = (vm7) this.b;
                em0 em0Var4 = (em0) this.c;
                d66 d66Var = (d66) this.d;
                ai9 ai9Var = ((wl9) vm7Var.b).H;
                if (ai9Var != null) {
                    ai9Var.d(em0Var4, (oic) d66Var.f, d66Var.b, d66Var.c, d66Var.d, d66Var.e);
                    return;
                }
                return;
            case 13:
                jm9 jm9Var = (jm9) this.b;
                TLObject tLObject = (TLObject) this.c;
                bvb bvbVar = (bvb) this.d;
                String str5 = jm9Var.b;
                int i7 = jm9Var.a;
                if (tLObject != null) {
                    ut6.e0(i7).l1(str5, (dsb) tLObject, false);
                } else {
                    jm9Var.a();
                    ut6.e0(i7).l1(str5, null, true);
                    if (bvbVar != null) {
                        jq7.f(i7).d(new hf9(jm9Var, bvbVar, b));
                    }
                }
                jm9Var.a();
                return;
            case 14:
                rn9 rn9Var = (rn9) this.b;
                HandlerThread handlerThread = (HandlerThread) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                try {
                    rn9Var.v();
                    return;
                } finally {
                    handlerThread.quitSafely();
                    countDownLatch.countDown();
                }
            case 15:
                bp9 bp9Var = (bp9) this.b;
                yo9 yo9Var = (yo9) this.c;
                File file = (File) this.d;
                jre jreVar = bp9Var.e;
                long j2 = yo9Var.a;
                synchronized (jreVar) {
                    if (jreVar.d) {
                        return;
                    }
                    jreVar.c.put(Long.valueOf(j2), new ire(file));
                    return;
                }
            case 16:
                bp9 bp9Var2 = (bp9) this.b;
                vn9 vn9Var = (vn9) this.c;
                File file2 = (File) this.d;
                Handler handler = bp9Var2.i;
                try {
                    vn9Var.c(file2);
                    bp9Var2.k();
                    long h = vn9Var.h();
                    bp9Var2.o.b("preview snapshot completed: durationMs=" + h + ", size=" + file2.length() + ", elapsedMs=" + bp9.i(bp9Var2.V));
                    handler.post(new po9(bp9Var2, h, i5));
                    return;
                } catch (Exception e4) {
                    handler.post(new no9(bp9Var2, e4, b3));
                    return;
                }
            case 17:
                vq9 vq9Var = (vq9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                nlb nlbVar = (nlb) this.d;
                if (tLObject2 instanceof cvb) {
                    cvb cvbVar = (cvb) tLObject2;
                    if (nlbVar != null) {
                        nlbVar.exported_invite = cvbVar;
                    }
                    vq9Var.i(cvbVar.link, true);
                    return;
                }
                return;
            case 18:
                vq9 vq9Var2 = (vq9) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str6 = (String) this.d;
                if (tLObject3 instanceof gsd) {
                    gsd gsdVar = (gsd) tLObject3;
                    if (!TextUtils.isEmpty(gsdVar.link)) {
                        vq9Var2.i(gsdVar.link, false);
                        return;
                    }
                }
                vq9Var2.i(str6, true);
                return;
            case 19:
                ir9 ir9Var = (ir9) this.b;
                hr9 hr9Var = (hr9) this.c;
                Runnable runnable = (Runnable) this.d;
                if (ir9Var.g != hr9Var) {
                    ir9Var.g = hr9Var;
                    m64 m64Var = ir9Var.f;
                    if (m64Var != null) {
                        if (ir9Var.o && hr9Var != null) {
                            surface = hr9Var.getSurface();
                        }
                        m64Var.u1(surface);
                        if (hr9Var != null) {
                            m64 m64Var2 = ir9Var.f;
                            m64Var2.B1();
                            bpf bpfVar = m64Var2.k0;
                            int i8 = bpfVar.a;
                            if (i8 > 0 && (i4 = bpfVar.b) > 0) {
                                hr9Var.a(i8, i4);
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
                ht9 ht9Var = (ht9) this.b;
                hg7 hg7Var = (hg7) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                SQLiteDatabase sQLiteDatabase = hg7Var.b;
                try {
                    try {
                        SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("DELETE FROM saved_dialogs WHERE forumChatId = ?");
                        executeFast.requery();
                        executeFast.bindLong(1, 0L);
                        executeFast.step();
                        executeFast.dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO saved_dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                            gt9 gt9Var = (gt9) arrayList4.get(i9);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindLong(1, gt9Var.a);
                            sQLitePreparedStatement.bindInteger(2, gt9Var.c());
                            sQLitePreparedStatement.bindInteger(3, gt9Var.c);
                            sQLitePreparedStatement.bindInteger(4, gt9Var.b ? i9 : 999);
                            sQLitePreparedStatement.bindInteger(5, gt9Var.i ? 1 : 0);
                            sQLitePreparedStatement.bindInteger(6, 0);
                            sQLitePreparedStatement.bindInteger(7, 0);
                            sQLitePreparedStatement.bindInteger(8, gt9Var.e);
                            sQLitePreparedStatement.bindLong(9, 0L);
                            sQLitePreparedStatement.bindLong(10, gt9Var.f);
                            sQLitePreparedStatement.bindLong(11, gt9Var.g);
                            sQLitePreparedStatement.bindLong(12, gt9Var.h);
                            sQLitePreparedStatement.step();
                        }
                        sQLitePreparedStatement.dispose();
                    } finally {
                    }
                } catch (Exception e5) {
                    xc4.g(e5, true);
                    break;
                }
                sQLitePreparedStatement.dispose();
                pm.h3(new dt9(ht9Var, b4));
                return;
            case 21:
                jv9 jv9Var = (jv9) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.d;
                jv9Var.q = arrayList5;
                jv9Var.r = hashMap;
                jv9Var.s = true;
                jv9Var.a.L2(arrayList5);
                return;
            case 22:
                rv9 rv9Var = (rv9) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                int i10 = rv9Var.d;
                for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                    cr3 q = cr3.q(i10);
                    n57 n57Var = (n57) arrayList6.get(i11);
                    if (n57Var != null && n57Var.I0() != null) {
                        pm.h3(new yq3(q, n57Var.I0(), n57Var, b4));
                    }
                }
                if (!arrayList7.isEmpty()) {
                    cr3.q(i10).j(arrayList7);
                }
                rv9Var.S = false;
                rv9Var.d(true);
                return;
            case 23:
                uw9 uw9Var = (uw9) this.b;
                dk3 dk3Var = (dk3) this.c;
                uv5 uv5Var4 = (uv5) this.d;
                if (yhf.h(uw9Var.O0.N0).p()) {
                    dk3Var.getMessagesController().o0(true);
                    uw9Var.S();
                    d41.b0(dk3Var).c(md6.M0(2131754481, null)).j();
                } else {
                    new gn8((e) dk3Var, 3, true).show();
                }
                uv5Var4.v();
                return;
            case 24:
                jx9 jx9Var = (jx9) this.b;
                eub eubVar = (eub) this.c;
                eub eubVar2 = (eub) this.d;
                if (eubVar != null) {
                    jx9Var.getMessagesController().k4(eubVar2, false);
                }
                jx9Var.getMessagesStorage().c2(eubVar2);
                jx9Var.getNotificationCenter().k(38, eubVar2);
                return;
            case 25:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                rm1 rm1Var = (rm1) this.c;
                n57 n57Var2 = (n57) this.d;
                secretMediaViewer.o0 = (byte) 0;
                secretMediaViewer.M0 = null;
                if (rm1Var != null) {
                    rm1Var.run();
                }
                ey9 ey9Var = secretMediaViewer.e;
                if (ey9Var != null) {
                    ey9Var.setLayerType(0, null);
                    secretMediaViewer.e.invalidate();
                    qx9 qx9Var = secretMediaViewer.n;
                    a9c a9cVar = n57Var2.k;
                    long j3 = a9cVar.destroyTimeMillis;
                    long j4 = a9cVar.ttl;
                    int i12 = qx9.H;
                    qx9Var.e = false;
                    qx9Var.f = j3;
                    qx9Var.h = j4;
                    qx9Var.n.start();
                    qx9Var.invalidate();
                    if (secretMediaViewer.j1) {
                        secretMediaViewer.c(true, true);
                        return;
                    } else {
                        if (!secretMediaViewer.s1 || rd7.g1().getInt("viewoncehint", 0) >= 3) {
                            return;
                        }
                        secretMediaViewer.m();
                        return;
                    }
                }
                return;
            case 26:
                u6a u6aVar = (u6a) this.b;
                String str7 = (String) this.c;
                Runnable runnable2 = (Runnable) this.d;
                u6aVar.w.remove(str7);
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 27:
                m6a m6aVar = (m6a) this.b;
                bvb bvbVar2 = (bvb) this.c;
                vfe vfeVar = (vfe) this.d;
                n6a n6aVar = (n6a) m6aVar.b;
                u6a u6aVar2 = n6aVar.q;
                u6aVar2.H.l(n6aVar.j);
                if (bvbVar2 == null) {
                    u6aVar2.getNotificationCenter().k(jq7.x1, Long.valueOf(n6aVar.j));
                    return;
                } else {
                    u6aVar2.getNotificationCenter().k(jq7.x1, Long.valueOf(n6aVar.j), vfeVar, bvbVar2);
                    return;
                }
            case 28:
                m6a m6aVar2 = (m6a) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                Runnable runnable3 = (Runnable) this.d;
                boolean z = tLObject4 instanceof kec;
                o6a o6aVar = (o6a) m6aVar2.b;
                if (z) {
                    b5c b5cVar = new b5c();
                    o6aVar.f = b5cVar;
                    b5cVar.document = new izb((byte) 0);
                    b5c b5cVar2 = o6aVar.f;
                    hzb hzbVar = b5cVar2.document;
                    dsb dsbVar = ((kec) tLObject4).document;
                    hzbVar.id = dsbVar.id;
                    hzbVar.access_hash = dsbVar.access_hash;
                    hzbVar.file_reference = dsbVar.file_reference;
                    String str8 = o6aVar.b;
                    if (str8 == null) {
                        str8 = "";
                    }
                    b5cVar2.emoji = str8;
                    o6aVar.d = dsbVar.mime_type;
                } else if (o6aVar.e) {
                    o6aVar.d = "application/x-bad-tgsticker";
                }
                runnable3.run();
                return;
            default:
                is1 is1Var = (is1) this.b;
                bvb bvbVar3 = (bvb) this.c;
                qfb qfbVar = (qfb) this.d;
                SessionsActivity sessionsActivity = (SessionsActivity) is1Var.o0;
                if (bvbVar3 == null) {
                    sessionsActivity.d.remove(qfbVar);
                    sessionsActivity.e.remove(qfbVar);
                    sessionsActivity.z0();
                    aaa aaaVar = sessionsActivity.a;
                    if (aaaVar != null) {
                        aaaVar.f();
                    }
                    sessionsActivity.x0(true);
                    return;
                }
                return;
        }
    }
}
