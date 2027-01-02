// default package

import android.os.AsyncTask;
import android.util.Pair;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class oc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oc4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [sc4] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [cy9] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v5, types: [k6g] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int R;
        io5 io5Var;
        vo5 vo5Var;
        dsb dsbVar;
        ?? r14;
        TLObject tLObject;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2;
        ?? r17;
        ?? r15;
        String str;
        qnc qncVar;
        int i = 5;
        final byte b = 0;
        final byte b2 = 1;
        switch (this.a) {
            case 0:
                sc4 sc4Var = (sc4) this.c;
                String str2 = (String) this.d;
                byte b3 = this.b;
                dc4 dc4Var = (dc4) sc4Var.w.get(str2);
                if (dc4Var != null && dc4Var.T0 != (R = sc4Var.R(b3))) {
                    dc4Var.T0 = R;
                    uc4 uc4Var = dc4Var.b1;
                    ((ArrayList) uc4Var.d).remove(dc4Var);
                    uc4Var.a(dc4Var);
                    uc4Var.b(false);
                    StringBuilder p = qm8.p("update priority ", str2, " position in queue ");
                    p.append(((ArrayList) dc4Var.b1.d).indexOf(dc4Var));
                    p.append(" account=");
                    b50.q(sc4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((gw8) ((pf3) this.c).c).h(this.b, (Serializable) this.d);
                break;
            case 2:
                cs3 cs3Var = (cs3) this.c;
                ((ds3) this.d).e(cs3Var.a, cs3Var.b, this.b);
                break;
            case 3:
                uo5 uo5Var = (uo5) this.c;
                ImageReceiver imageReceiver = (ImageReceiver) this.d;
                byte b4 = this.b;
                int i2 = 0;
                while (i2 < 3) {
                    int z = imageReceiver.z(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (z != 0 && (io5Var = (io5) uo5Var.k.get(z)) != null && (vo5Var = io5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = vo5Var.f;
                        if (tL_fileLocationToBeDeprecated3 != null) {
                            r17 = io5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated3;
                            dsbVar = null;
                            r14 = null;
                            r15 = 0;
                        } else {
                            dsb dsbVar2 = vo5Var.i;
                            if (dsbVar2 != null) {
                                dsbVar = dsbVar2;
                                r14 = null;
                            } else {
                                cy9 cy9Var = vo5Var.h;
                                if (cy9Var != null) {
                                    r14 = cy9Var;
                                    dsbVar = null;
                                    tL_fileLocationToBeDeprecated2 = null;
                                    tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                                    tLObject = tL_fileLocationToBeDeprecated2;
                                    r17 = tL_fileLocationToBeDeprecated;
                                    r15 = tLObject;
                                } else {
                                    TLObject tLObject2 = vo5Var.v;
                                    if (tLObject2 != null) {
                                        tLObject = tLObject2;
                                        dsbVar = null;
                                        r14 = null;
                                        tL_fileLocationToBeDeprecated = null;
                                        r17 = tL_fileLocationToBeDeprecated;
                                        r15 = tLObject;
                                    } else {
                                        dsbVar = null;
                                        r14 = null;
                                    }
                                }
                            }
                            tL_fileLocationToBeDeprecated2 = r14;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                            tLObject = tL_fileLocationToBeDeprecated2;
                            r17 = tL_fileLocationToBeDeprecated;
                            r15 = tLObject;
                        }
                        sc4.I(io5Var.o).i(b4, dsbVar, r14, r15, tL_fileLocationToBeDeprecated, r17);
                    }
                    i2++;
                }
                break;
            case 4:
                uo5 uo5Var2 = (uo5) this.c;
                lo5 lo5Var = (lo5) this.d;
                byte b5 = this.b;
                LinkedList linkedList = uo5Var2.B;
                HashMap hashMap = uo5Var2.C;
                if (lo5Var != null) {
                    File file = lo5Var.b;
                    uo5Var2.E--;
                    int i3 = lo5Var.h;
                    String str3 = lo5Var.a;
                    if (b5 == 1) {
                        if (lo5Var.f) {
                            f65 f65Var = new f65(uo5Var2, new lo5(uo5Var2, lo5Var.a, file, lo5Var.c, lo5Var.h), (byte) 18);
                            uo5Var2.D.put(str3, f65Var);
                            pm.i3(f65Var, 1000L);
                        } else {
                            hashMap.remove(str3);
                            jq7.f(i3).k(jq7.U1, str3, 0);
                        }
                    } else if (b5 == 2) {
                        hashMap.remove(str3);
                        File file2 = new File(sc4.B(4), Utilities.a(str3) + "." + lo5Var.c);
                        jq7.f(i3).k(jq7.T1, str3, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (uo5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((lo5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    uo5Var2.E++;
                }
            case 5:
                df6 df6Var = (df6) this.c;
                byte b6 = this.b;
                cf6 cf6Var = (cf6) this.d;
                try {
                    if (b6 == 2) {
                        df6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b6 == 1) {
                        if (cf6Var != null) {
                            df6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + cf6Var.a).stepThis().dispose();
                        }
                    } else if (cf6Var != null) {
                        SQLitePreparedStatement executeFast = df6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(cf6Var.h.k.getObjectSize());
                        cf6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, cf6Var.a);
                        executeFast.bindInteger(2, cf6Var.b);
                        executeFast.bindInteger(3, cf6Var.c);
                        executeFast.bindInteger(4, cf6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, cf6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 6:
                ut6 ut6Var = (ut6) this.c;
                byte b7 = this.b;
                jed jedVar = (jed) this.d;
                try {
                    ut6Var.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b7)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = ut6Var.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(jedVar.getObjectSize());
                    jedVar.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b7);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
                ut6Var.L0[b7] = false;
                break;
            case 7:
                ut6 ut6Var2 = (ut6) this.c;
                uzc uzcVar = (uzc) this.d;
                byte b8 = this.b;
                ut6Var2.X.l(uzcVar.id);
                ut6Var2.e1(b8, false, true, false, new rs6(ut6Var2, uzcVar, b));
                break;
            case 8:
                ut6 ut6Var3 = (ut6) this.c;
                byte b9 = this.b;
                dsb dsbVar3 = (dsb) this.d;
                if (b9 == 0) {
                    i = 3;
                } else if (b9 == 1) {
                    i = 4;
                } else if (b9 == 5) {
                    i = 7;
                }
                try {
                    ut6Var3.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + dsbVar3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e3) {
                    xc4.g(e3, true);
                    return;
                }
            case 9:
                m17 m17Var = (m17) this.c;
                Pair pair = (Pair) this.d;
                m17Var.b.i.e(((Integer) pair.first).intValue(), (c17) pair.second, this.b);
                break;
            case 10:
                rd7 rd7Var = (rd7) this.c;
                bo2 bo2Var = (bo2) this.d;
                byte b10 = this.b;
                if (bo2Var != null) {
                    bo2Var.a(Integer.valueOf(b10), null);
                }
                rd7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                hg7 hg7Var = (hg7) this.c;
                byte b11 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                cr3 downloadController = hg7Var.getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b11 == 1 ? downloadController.b : b11 == 2 ? downloadController.c : b11 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        dr3 dr3Var = (dr3) arrayList.get(i4);
                        TLObject tLObject3 = dr3Var.a;
                        if (tLObject3 instanceof dsb) {
                            str = sc4.t(null, (dsb) tLObject3);
                            qncVar = null;
                        } else if (tLObject3 instanceof TLRPC.Photo) {
                            qnc y = sc4.y(((TLRPC.Photo) tLObject3).sizes, pm.b1(false), false, null, false);
                            qncVar = y;
                            str = sc4.t(null, y);
                        } else {
                            str = null;
                            qncVar = null;
                        }
                        if (str != null && !hashMap2.containsKey(str)) {
                            TLObject tLObject4 = dr3Var.a;
                            if (qncVar != null) {
                                downloadController.getFileLoader().Y(vo5.h(qncVar, (TLRPC.Photo) tLObject4), dr3Var.f, null, 0, dr3Var.d ? 2 : dr3Var.e ? 1 : 0);
                            } else if (tLObject4 instanceof dsb) {
                                downloadController.getFileLoader().a0((dsb) tLObject4, dr3Var.f, 0, dr3Var.d ? 2 : 0);
                            }
                            arrayList2.add(dr3Var);
                            hashMap2.put(str, dr3Var);
                            downloadController.h.put(new Pair(Long.valueOf(dr3Var.c), Integer.valueOf(dr3Var.b)), dr3Var);
                        }
                    }
                    break;
                }
                break;
            case 12:
                hg7 hg7Var2 = (hg7) this.c;
                hg7Var2.k1((jmd) this.d, this.b);
                try {
                    hg7Var2.a.b(new de7(hg7Var2, (byte) 26));
                    break;
                } catch (Exception e4) {
                    hg7Var2.p(e4, true);
                    return;
                }
            case 13:
                ((i48) this.c).F1((cy9) this.d, this.b);
                break;
            case 14:
                vm7 vm7Var = (vm7) this.c;
                em0 em0Var = (em0) this.d;
                byte b12 = this.b;
                wl9 wl9Var = (wl9) vm7Var.b;
                if (wl9Var.H != null) {
                    wl9.c(em0Var.b, "");
                    wl9Var.H.c(em0Var, b12);
                    break;
                }
                break;
            default:
                lja ljaVar = (lja) this.c;
                final aw1 aw1Var = (aw1) this.d;
                byte b13 = this.b;
                if (ljaVar.r()) {
                    v4c v4cVar = (v4c) v4.m(ljaVar.d, a.b, ljaVar.a()).c;
                    if (v4cVar == null) {
                        v4cVar = new v4c();
                    }
                    if (b13 == 1) {
                        v4cVar.status = yvc.e;
                        v4cVar.slots = null;
                        int i5 = v4cVar.flags & (-3);
                        v4cVar.ambiguous = false;
                        v4cVar.active_subscription_count = 0;
                        v4cVar.flags = i5 | 16;
                    } else if (b13 == 2) {
                        v4cVar.status = yvc.d;
                        ArrayList<u4c> arrayList3 = v4cVar.slots;
                        if (arrayList3 != null) {
                            int size = arrayList3.size();
                            int i6 = 0;
                            while (i6 < size) {
                                u4c u4cVar = arrayList3.get(i6);
                                i6++;
                                u4c u4cVar2 = u4cVar;
                                u4cVar2.number_readable = (u4cVar2.flags & 1) != 0;
                                u4cVar2.number_matches = false;
                            }
                        }
                    } else {
                        v4cVar.status = yvc.a;
                        ArrayList<u4c> arrayList4 = v4cVar.slots;
                        if (arrayList4 != null && !arrayList4.isEmpty()) {
                            u4c u4cVar3 = v4cVar.slots.get(0);
                            ArrayList<u4c> arrayList5 = v4cVar.slots;
                            int size2 = arrayList5.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                u4c u4cVar4 = arrayList5.get(i7);
                                i7++;
                                u4c u4cVar5 = u4cVar4;
                                if (u4cVar5.subscription_id == ljaVar.d) {
                                    u4cVar3 = u4cVar5;
                                }
                            }
                            boolean z2 = (u4cVar3.flags & 1) != 0;
                            u4cVar3.number_matches = z2;
                            u4cVar3.number_readable = z2;
                            if (z2) {
                                v4cVar.matched_subscription_id = u4cVar3.subscription_id;
                                v4cVar.flags |= 2;
                                v4cVar.ambiguous = false;
                            }
                        }
                    }
                    if (v4cVar.status == null) {
                        pm.h3(new Runnable() { // from class: ija
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b14 = b2;
                                aw1 aw1Var2 = aw1Var;
                                switch (b14) {
                                    case 0:
                                        aw1Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        aw1Var2.a(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        v4cVar.env = v4.n(a.b);
                        v4cVar.trigger = "recovery";
                        v4cVar.seq = ljaVar.w();
                        v4cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                        v4cVar.fresh = true;
                        ljaVar.v("debug report: ".concat(lja.f(v4cVar)));
                        ljaVar.k(v4cVar, lja.C(v4cVar));
                        ljaVar.D();
                        ljaVar.K = v4cVar.seq;
                        ljaVar.L = new tg9(aw1Var, (byte) 10);
                        ljaVar.w = 0;
                        ljaVar.m();
                        break;
                    }
                } else {
                    pm.h3(new Runnable() { // from class: ija
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b14 = b;
                            aw1 aw1Var2 = aw1Var;
                            switch (b14) {
                                case 0:
                                    aw1Var2.a(Boolean.FALSE);
                                    break;
                                default:
                                    aw1Var2.a(Boolean.FALSE);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oc4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
