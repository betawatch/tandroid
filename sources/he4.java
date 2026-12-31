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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class he4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ he4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [le4] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [m2a] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v5, types: [o6g] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int R;
        gq5 gq5Var;
        tq5 tq5Var;
        TLRPC.Document document;
        ?? r14;
        TLObject tLObject;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2;
        ?? r17;
        ?? r15;
        String str;
        TLRPC.PhotoSize photoSize;
        int i = 5;
        final byte b = 0;
        final byte b2 = 1;
        switch (this.a) {
            case 0:
                le4 le4Var = (le4) this.c;
                String str2 = (String) this.d;
                byte b3 = this.b;
                wd4 wd4Var = (wd4) le4Var.w.get(str2);
                if (wd4Var != null && wd4Var.T0 != (R = le4Var.R(b3))) {
                    wd4Var.T0 = R;
                    ne4 ne4Var = wd4Var.b1;
                    ((ArrayList) ne4Var.d).remove(wd4Var);
                    ne4Var.a(wd4Var);
                    ne4Var.b(false);
                    StringBuilder p = qp8.p("update priority ", str2, " position in queue ");
                    p.append(((ArrayList) wd4Var.b1.d).indexOf(wd4Var));
                    p.append(" account=");
                    c50.q(le4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((oz8) ((rg3) this.c).c).r(this.b, (Serializable) this.d);
                break;
            case 2:
                mt3 mt3Var = (mt3) this.c;
                ((nt3) this.d).n(mt3Var.a, mt3Var.b, this.b);
                break;
            case 3:
                sq5 sq5Var = (sq5) this.c;
                ImageReceiver imageReceiver = (ImageReceiver) this.d;
                byte b4 = this.b;
                int i2 = 0;
                while (i2 < 3) {
                    int z = imageReceiver.z(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (z != 0 && (gq5Var = (gq5) sq5Var.k.get(z)) != null && (tq5Var = gq5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = tq5Var.f;
                        if (tL_fileLocationToBeDeprecated3 != null) {
                            r17 = gq5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated3;
                            document = null;
                            r14 = null;
                            r15 = 0;
                        } else {
                            TLRPC.Document document2 = tq5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r14 = null;
                            } else {
                                m2a m2aVar = tq5Var.h;
                                if (m2aVar != null) {
                                    r14 = m2aVar;
                                    document = null;
                                    tL_fileLocationToBeDeprecated2 = null;
                                    tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                                    tLObject = tL_fileLocationToBeDeprecated2;
                                    r17 = tL_fileLocationToBeDeprecated;
                                    r15 = tLObject;
                                } else {
                                    TLObject tLObject2 = tq5Var.v;
                                    if (tLObject2 != null) {
                                        tLObject = tLObject2;
                                        document = null;
                                        r14 = null;
                                        tL_fileLocationToBeDeprecated = null;
                                        r17 = tL_fileLocationToBeDeprecated;
                                        r15 = tLObject;
                                    } else {
                                        document = null;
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
                        le4.I(gq5Var.o).i(b4, document, r14, r15, tL_fileLocationToBeDeprecated, r17);
                    }
                    i2++;
                }
                break;
            case 4:
                sq5 sq5Var2 = (sq5) this.c;
                jq5 jq5Var = (jq5) this.d;
                byte b5 = this.b;
                LinkedList linkedList = sq5Var2.B;
                HashMap hashMap = sq5Var2.C;
                if (jq5Var != null) {
                    File file = jq5Var.b;
                    sq5Var2.E--;
                    int i3 = jq5Var.h;
                    String str3 = jq5Var.a;
                    if (b5 == 1) {
                        if (jq5Var.f) {
                            b85 b85Var = new b85(sq5Var2, new jq5(sq5Var2, jq5Var.a, file, jq5Var.c, jq5Var.h), (byte) 18);
                            sq5Var2.D.put(str3, b85Var);
                            pm.i3(b85Var, 1000L);
                        } else {
                            hashMap.remove(str3);
                            ws7.f(i3).k(ws7.U1, str3, 0);
                        }
                    } else if (b5 == 2) {
                        hashMap.remove(str3);
                        File file2 = new File(le4.B(4), Utilities.a(str3) + "." + jq5Var.c);
                        ws7.f(i3).k(ws7.T1, str3, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (sq5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((jq5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    sq5Var2.E++;
                }
            case 5:
                ih6 ih6Var = (ih6) this.c;
                byte b6 = this.b;
                hh6 hh6Var = (hh6) this.d;
                try {
                    if (b6 == 2) {
                        ih6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b6 == 1) {
                        if (hh6Var != null) {
                            ih6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + hh6Var.a).stepThis().dispose();
                        }
                    } else if (hh6Var != null) {
                        SQLitePreparedStatement executeFast = ih6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(hh6Var.h.k.getObjectSize());
                        hh6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, hh6Var.a);
                        executeFast.bindInteger(2, hh6Var.b);
                        executeFast.bindInteger(3, hh6Var.c);
                        executeFast.bindInteger(4, hh6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, hh6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 6:
                cw6 cw6Var = (cw6) this.c;
                byte b7 = this.b;
                TLRPC.Document document3 = (TLRPC.Document) this.d;
                if (b7 == 0) {
                    i = 3;
                } else if (b7 == 1) {
                    i = 4;
                } else if (b7 == 5) {
                    i = 7;
                }
                try {
                    cw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 7:
                cw6 cw6Var2 = (cw6) this.c;
                byte b8 = this.b;
                ged gedVar = (ged) this.d;
                try {
                    cw6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b8)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = cw6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(gedVar.getObjectSize());
                    gedVar.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b8);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
                cw6Var2.L0[b8] = false;
                break;
            case 8:
                cw6 cw6Var3 = (cw6) this.c;
                rzc rzcVar = (rzc) this.d;
                byte b9 = this.b;
                cw6Var3.X.l(rzcVar.id);
                cw6Var3.e1(b9, false, true, false, new zu6(cw6Var3, rzcVar, b));
                break;
            case 9:
                u37 u37Var = (u37) this.c;
                Pair pair = (Pair) this.d;
                u37Var.b.i.n(((Integer) pair.first).intValue(), (k37) pair.second, this.b);
                break;
            case 10:
                gg7 gg7Var = (gg7) this.c;
                xo2 xo2Var = (xo2) this.d;
                byte b10 = this.b;
                if (xo2Var != null) {
                    xo2Var.a(Integer.valueOf(b10), null);
                }
                gg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                wi7 wi7Var = (wi7) this.c;
                byte b11 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                ls3 downloadController = wi7Var.getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b11 == 1 ? downloadController.b : b11 == 2 ? downloadController.c : b11 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        ms3 ms3Var = (ms3) arrayList.get(i4);
                        TLObject tLObject3 = ms3Var.a;
                        if (tLObject3 instanceof TLRPC.Document) {
                            str = le4.t(null, (TLRPC.Document) tLObject3);
                            photoSize = null;
                        } else if (tLObject3 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = le4.y(((TLRPC.Photo) tLObject3).sizes, pm.b1(false), false, null, false);
                            photoSize = y;
                            str = le4.t(null, y);
                        } else {
                            str = null;
                            photoSize = null;
                        }
                        if (str != null && !hashMap2.containsKey(str)) {
                            TLObject tLObject4 = ms3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().Y(tq5.j(photoSize, (TLRPC.Photo) tLObject4), ms3Var.f, null, 0, ms3Var.d ? 2 : ms3Var.e ? 1 : 0);
                            } else if (tLObject4 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().a0((TLRPC.Document) tLObject4, ms3Var.f, 0, ms3Var.d ? 2 : 0);
                            }
                            arrayList2.add(ms3Var);
                            hashMap2.put(str, ms3Var);
                            downloadController.h.put(new Pair(Long.valueOf(ms3Var.c), Integer.valueOf(ms3Var.b)), ms3Var);
                        }
                    }
                    break;
                }
                break;
            case 12:
                wi7 wi7Var2 = (wi7) this.c;
                wi7Var2.k1((fmd) this.d, this.b);
                try {
                    wi7Var2.a.b(new sg7(wi7Var2, (byte) 26));
                    break;
                } catch (Exception e4) {
                    wi7Var2.p(e4, true);
                    return;
                }
            case 13:
                ((x68) this.c).F1((m2a) this.d, this.b);
                break;
            case 14:
                fx6 fx6Var = (fx6) this.c;
                hm0 hm0Var = (hm0) this.d;
                byte b12 = this.b;
                cq9 cq9Var = (cq9) fx6Var.b;
                if (cq9Var.H != null) {
                    cq9.c(hm0Var.b, "");
                    cq9Var.H.c(hm0Var, b12);
                    break;
                }
                break;
            default:
                hoa hoaVar = (hoa) this.c;
                final mw1 mw1Var = (mw1) this.d;
                byte b13 = this.b;
                if (hoaVar.r()) {
                    l6c l6cVar = (l6c) v4.m(hoaVar.d, a.b, hoaVar.a()).c;
                    if (l6cVar == null) {
                        l6cVar = new l6c();
                    }
                    if (b13 == 1) {
                        l6cVar.status = bwc.e;
                        l6cVar.slots = null;
                        int i5 = l6cVar.flags & (-3);
                        l6cVar.ambiguous = false;
                        l6cVar.active_subscription_count = 0;
                        l6cVar.flags = i5 | 16;
                    } else if (b13 == 2) {
                        l6cVar.status = bwc.d;
                        ArrayList<k6c> arrayList3 = l6cVar.slots;
                        if (arrayList3 != null) {
                            int size = arrayList3.size();
                            int i6 = 0;
                            while (i6 < size) {
                                k6c k6cVar = arrayList3.get(i6);
                                i6++;
                                k6c k6cVar2 = k6cVar;
                                k6cVar2.number_readable = (k6cVar2.flags & 1) != 0;
                                k6cVar2.number_matches = false;
                            }
                        }
                    } else {
                        l6cVar.status = bwc.a;
                        ArrayList<k6c> arrayList4 = l6cVar.slots;
                        if (arrayList4 != null && !arrayList4.isEmpty()) {
                            k6c k6cVar3 = l6cVar.slots.get(0);
                            ArrayList<k6c> arrayList5 = l6cVar.slots;
                            int size2 = arrayList5.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                k6c k6cVar4 = arrayList5.get(i7);
                                i7++;
                                k6c k6cVar5 = k6cVar4;
                                if (k6cVar5.subscription_id == hoaVar.d) {
                                    k6cVar3 = k6cVar5;
                                }
                            }
                            boolean z2 = (k6cVar3.flags & 1) != 0;
                            k6cVar3.number_matches = z2;
                            k6cVar3.number_readable = z2;
                            if (z2) {
                                l6cVar.matched_subscription_id = k6cVar3.subscription_id;
                                l6cVar.flags |= 2;
                                l6cVar.ambiguous = false;
                            }
                        }
                    }
                    if (l6cVar.status == null) {
                        pm.h3(new Runnable() { // from class: eoa
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b14 = b2;
                                mw1 mw1Var2 = mw1Var;
                                switch (b14) {
                                    case 0:
                                        mw1Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        mw1Var2.a(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        l6cVar.env = v4.n(a.b);
                        l6cVar.trigger = "recovery";
                        l6cVar.seq = hoaVar.w();
                        l6cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                        l6cVar.fresh = true;
                        hoaVar.v("debug report: ".concat(hoa.f(l6cVar)));
                        hoaVar.k(l6cVar, hoa.C(l6cVar));
                        hoaVar.D();
                        hoaVar.K = l6cVar.seq;
                        hoaVar.L = new pk9(mw1Var, (byte) 10);
                        hoaVar.w = 0;
                        hoaVar.m();
                        break;
                    }
                } else {
                    pm.h3(new Runnable() { // from class: eoa
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b14 = b;
                            mw1 mw1Var2 = mw1Var;
                            switch (b14) {
                                case 0:
                                    mw1Var2.a(Boolean.FALSE);
                                    break;
                                default:
                                    mw1Var2.a(Boolean.FALSE);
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
    public /* synthetic */ he4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
