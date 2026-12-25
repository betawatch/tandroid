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
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class hk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hk4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [mk4] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [ufa] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v5, types: [bkd] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int R;
        gz5 gz5Var;
        tz5 tz5Var;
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
                mk4 mk4Var = (mk4) this.c;
                String str2 = (String) this.d;
                byte b3 = this.b;
                wj4 wj4Var = (wj4) mk4Var.w.get(str2);
                if (wj4Var != null && wj4Var.X0 != (R = mk4Var.R(b3))) {
                    wj4Var.X0 = R;
                    ok4 ok4Var = wj4Var.f1;
                    ((ArrayList) ok4Var.d).remove(wj4Var);
                    ok4Var.a(wj4Var);
                    ok4Var.b(false);
                    StringBuilder p = k09.p("update priority ", str2, " position in queue ");
                    p.append(((ArrayList) wj4Var.f1.d).indexOf(wj4Var));
                    p.append(" account=");
                    y50.q(mk4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((cb9) ((kl3) this.c).c).g(this.b, (Serializable) this.d);
                break;
            case 2:
                gy3 gy3Var = (gy3) this.c;
                ((hy3) this.d).o(gy3Var.a, gy3Var.b, this.b);
                break;
            case 3:
                sz5 sz5Var = (sz5) this.c;
                ImageReceiver imageReceiver = (ImageReceiver) this.d;
                byte b4 = this.b;
                int i2 = 0;
                while (i2 < 3) {
                    int z = imageReceiver.z(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (z != 0 && (gz5Var = (gz5) sz5Var.k.get(z)) != null && (tz5Var = gz5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = tz5Var.f;
                        if (tL_fileLocationToBeDeprecated3 != null) {
                            r17 = gz5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated3;
                            document = null;
                            r14 = null;
                            r15 = 0;
                        } else {
                            TLRPC.Document document2 = tz5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r14 = null;
                            } else {
                                ufa ufaVar = tz5Var.h;
                                if (ufaVar != null) {
                                    r14 = ufaVar;
                                    document = null;
                                    tL_fileLocationToBeDeprecated2 = null;
                                    tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                                    tLObject = tL_fileLocationToBeDeprecated2;
                                    r17 = tL_fileLocationToBeDeprecated;
                                    r15 = tLObject;
                                } else {
                                    TLObject tLObject2 = tz5Var.v;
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
                        mk4.I(gz5Var.o).i(b4, document, r14, r15, tL_fileLocationToBeDeprecated, r17);
                    }
                    i2++;
                }
                break;
            case 4:
                sz5 sz5Var2 = (sz5) this.c;
                jz5 jz5Var = (jz5) this.d;
                byte b5 = this.b;
                LinkedList linkedList = sz5Var2.B;
                HashMap hashMap = sz5Var2.C;
                if (jz5Var != null) {
                    File file = jz5Var.b;
                    sz5Var2.E--;
                    int i3 = jz5Var.h;
                    String str3 = jz5Var.a;
                    if (b5 == 1) {
                        if (jz5Var.f) {
                            af5 af5Var = new af5(sz5Var2, new jz5(sz5Var2, jz5Var.a, file, jz5Var.c, jz5Var.h), (byte) 18);
                            sz5Var2.D.put(str3, af5Var);
                            cn.h3(af5Var, 1000L);
                        } else {
                            hashMap.remove(str3);
                            v28.f(i3).k(v28.U1, str3, 0);
                        }
                    } else if (b5 == 2) {
                        hashMap.remove(str3);
                        File file2 = new File(mk4.B(4), Utilities.a(str3) + "." + jz5Var.c);
                        v28.f(i3).k(v28.T1, str3, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (sz5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((jz5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    sz5Var2.E++;
                }
            case 5:
                pq6 pq6Var = (pq6) this.c;
                byte b6 = this.b;
                oq6 oq6Var = (oq6) this.d;
                try {
                    if (b6 == 2) {
                        pq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b6 == 1) {
                        if (oq6Var != null) {
                            pq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + oq6Var.a).stepThis().dispose();
                        }
                    } else if (oq6Var != null) {
                        SQLitePreparedStatement executeFast = pq6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(oq6Var.h.k.getObjectSize());
                        oq6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, oq6Var.a);
                        executeFast.bindInteger(2, oq6Var.b);
                        executeFast.bindInteger(3, oq6Var.c);
                        executeFast.bindInteger(4, oq6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, oq6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 6:
                i57 i57Var = (i57) this.c;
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
                    i57Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 7:
                i57 i57Var2 = (i57) this.c;
                byte b8 = this.b;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) this.d;
                try {
                    i57Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b8)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = i57Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b8);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
                i57Var2.L0[b8] = false;
                break;
            case 8:
                i57 i57Var3 = (i57) this.c;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) this.d;
                byte b9 = this.b;
                i57Var3.X.l(stickerSet.id);
                i57Var3.e1(b9, false, true, false, new e47(i57Var3, stickerSet, b2));
                break;
            case 9:
                ad7 ad7Var = (ad7) this.c;
                Pair pair = (Pair) this.d;
                ad7Var.b.i.o(((Integer) pair.first).intValue(), (qc7) pair.second, this.b);
                break;
            case 10:
                cq7 cq7Var = (cq7) this.c;
                gt2 gt2Var = (gt2) this.d;
                byte b10 = this.b;
                if (gt2Var != null) {
                    gt2Var.a(Integer.valueOf(b10), null);
                }
                cq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                qs7 qs7Var = (qs7) this.c;
                qs7Var.i1((TLRPC.messages_Dialogs) this.d, this.b);
                try {
                    qs7Var.a.b(new oq7(qs7Var, (byte) 26));
                    break;
                } catch (Exception e4) {
                    qs7Var.p(e4, true);
                    return;
                }
            case 12:
                qs7 qs7Var2 = (qs7) this.c;
                byte b11 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                gx3 downloadController = qs7Var2.getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b11 == 1 ? downloadController.b : b11 == 2 ? downloadController.c : b11 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hx3 hx3Var = (hx3) arrayList.get(i4);
                        TLObject tLObject3 = hx3Var.a;
                        if (tLObject3 instanceof TLRPC.Document) {
                            str = mk4.t(null, (TLRPC.Document) tLObject3);
                            photoSize = null;
                        } else if (tLObject3 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = mk4.y(((TLRPC.Photo) tLObject3).sizes, cn.b1(false), false, null, false);
                            photoSize = y;
                            str = mk4.t(null, y);
                        } else {
                            str = null;
                            photoSize = null;
                        }
                        if (str != null && !hashMap2.containsKey(str)) {
                            TLObject tLObject4 = hx3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().Y(tz5.i(photoSize, (TLRPC.Photo) tLObject4), hx3Var.f, null, 0, hx3Var.d ? 2 : hx3Var.e ? 1 : 0);
                            } else if (tLObject4 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().a0((TLRPC.Document) tLObject4, hx3Var.f, 0, hx3Var.d ? 2 : 0);
                            }
                            arrayList2.add(hx3Var);
                            hashMap2.put(str, hx3Var);
                            downloadController.h.put(new Pair(Long.valueOf(hx3Var.c), Integer.valueOf(hx3Var.b)), hx3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((wg8) this.c).F1((ufa) this.d, this.b);
                break;
            case 14:
                q2a q2aVar = (q2a) this.c;
                mn0 mn0Var = (mn0) this.d;
                byte b12 = this.b;
                v2a v2aVar = q2aVar.a;
                if (v2aVar.H != null) {
                    v2a.c(mn0Var.b, "");
                    ((jy9) v2aVar.H).c(mn0Var, b12);
                    break;
                }
                break;
            default:
                k3b k3bVar = (k3b) this.c;
                final uw1 uw1Var = (uw1) this.d;
                byte b13 = this.b;
                if (k3bVar.r()) {
                    TL_account.inputSimStatus inputsimstatus = p3b.d(k3bVar.d, a.b, k3bVar.a()).a;
                    if (inputsimstatus == null) {
                        inputsimstatus = new TL_account.inputSimStatus();
                    }
                    if (b13 == 1) {
                        inputsimstatus.status = new TL_account.simMatchStatusSimMissing();
                        inputsimstatus.slots = null;
                        int i5 = inputsimstatus.flags & (-3);
                        inputsimstatus.ambiguous = false;
                        inputsimstatus.active_subscription_count = 0;
                        inputsimstatus.flags = i5 | 16;
                    } else if (b13 == 2) {
                        inputsimstatus.status = new TL_account.simMatchStatusNumberMismatch();
                        ArrayList<TL_account.inputSimSlot> arrayList3 = inputsimstatus.slots;
                        if (arrayList3 != null) {
                            int size = arrayList3.size();
                            int i6 = 0;
                            while (i6 < size) {
                                TL_account.inputSimSlot inputsimslot = arrayList3.get(i6);
                                i6++;
                                TL_account.inputSimSlot inputsimslot2 = inputsimslot;
                                inputsimslot2.number_readable = (inputsimslot2.flags & 1) != 0;
                                inputsimslot2.number_matches = false;
                            }
                        }
                    } else {
                        inputsimstatus.status = new TL_account.simMatchStatusMatched();
                        ArrayList<TL_account.inputSimSlot> arrayList4 = inputsimstatus.slots;
                        if (arrayList4 != null && !arrayList4.isEmpty()) {
                            TL_account.inputSimSlot inputsimslot3 = inputsimstatus.slots.get(0);
                            ArrayList<TL_account.inputSimSlot> arrayList5 = inputsimstatus.slots;
                            int size2 = arrayList5.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                TL_account.inputSimSlot inputsimslot4 = arrayList5.get(i7);
                                i7++;
                                TL_account.inputSimSlot inputsimslot5 = inputsimslot4;
                                if (inputsimslot5.subscription_id == k3bVar.d) {
                                    inputsimslot3 = inputsimslot5;
                                }
                            }
                            boolean z2 = (inputsimslot3.flags & 1) != 0;
                            inputsimslot3.number_matches = z2;
                            inputsimslot3.number_readable = z2;
                            if (z2) {
                                inputsimstatus.matched_subscription_id = inputsimslot3.subscription_id;
                                inputsimstatus.flags |= 2;
                                inputsimstatus.ambiguous = false;
                            }
                        }
                    }
                    if (inputsimstatus.status == null) {
                        cn.g3(new Runnable() { // from class: h3b
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b14 = b2;
                                uw1 uw1Var2 = uw1Var;
                                switch (b14) {
                                    case 0:
                                        uw1Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        uw1Var2.a(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        inputsimstatus.env = p3b.e(a.b);
                        inputsimstatus.trigger = "recovery";
                        inputsimstatus.seq = k3bVar.w();
                        inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                        inputsimstatus.fresh = true;
                        k3bVar.v("debug report: ".concat(k3b.f(inputsimstatus)));
                        k3bVar.k(inputsimstatus, k3b.C(inputsimstatus));
                        k3bVar.D();
                        k3bVar.K = inputsimstatus.seq;
                        k3bVar.L = new yw9(uw1Var, (byte) 10);
                        k3bVar.w = 0;
                        k3bVar.m();
                        break;
                    }
                } else {
                    cn.g3(new Runnable() { // from class: h3b
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b14 = b;
                            uw1 uw1Var2 = uw1Var;
                            switch (b14) {
                                case 0:
                                    uw1Var2.a(Boolean.FALSE);
                                    break;
                                default:
                                    uw1Var2.a(Boolean.FALSE);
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
    public /* synthetic */ hk4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
