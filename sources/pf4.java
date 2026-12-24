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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class pf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pf4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [uf4] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [i9a] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v5, types: [vbd] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int R;
        tt5 tt5Var;
        gu5 gu5Var;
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
                uf4 uf4Var = (uf4) this.c;
                String str2 = (String) this.d;
                byte b3 = this.b;
                ef4 ef4Var = (ef4) uf4Var.w.get(str2);
                if (ef4Var != null && ef4Var.X0 != (R = uf4Var.R(b3))) {
                    ef4Var.X0 = R;
                    wf4 wf4Var = ef4Var.f1;
                    ((ArrayList) wf4Var.d).remove(ef4Var);
                    wf4Var.a(ef4Var);
                    wf4Var.b(false);
                    StringBuilder p = vu8.p("update priority ", str2, " position in queue ");
                    p.append(((ArrayList) ef4Var.f1.d).indexOf(ef4Var));
                    p.append(" account=");
                    o40.q(uf4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((l59) ((qh3) this.c).c).e(this.b, (Serializable) this.d);
                break;
            case 2:
                nu3 nu3Var = (nu3) this.c;
                ((ou3) this.d).n(nu3Var.a, nu3Var.b, this.b);
                break;
            case 3:
                fu5 fu5Var = (fu5) this.c;
                ImageReceiver imageReceiver = (ImageReceiver) this.d;
                byte b4 = this.b;
                int i2 = 0;
                while (i2 < 3) {
                    int z = imageReceiver.z(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (z != 0 && (tt5Var = (tt5) fu5Var.k.get(z)) != null && (gu5Var = tt5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = gu5Var.f;
                        if (tL_fileLocationToBeDeprecated3 != null) {
                            r17 = tt5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated3;
                            document = null;
                            r14 = null;
                            r15 = 0;
                        } else {
                            TLRPC.Document document2 = gu5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r14 = null;
                            } else {
                                i9a i9aVar = gu5Var.h;
                                if (i9aVar != null) {
                                    r14 = i9aVar;
                                    document = null;
                                    tL_fileLocationToBeDeprecated2 = null;
                                    tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                                    tLObject = tL_fileLocationToBeDeprecated2;
                                    r17 = tL_fileLocationToBeDeprecated;
                                    r15 = tLObject;
                                } else {
                                    TLObject tLObject2 = gu5Var.v;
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
                        uf4.I(tt5Var.o).i(b4, document, r14, r15, tL_fileLocationToBeDeprecated, r17);
                    }
                    i2++;
                }
                break;
            case 4:
                fu5 fu5Var2 = (fu5) this.c;
                wt5 wt5Var = (wt5) this.d;
                byte b5 = this.b;
                LinkedList linkedList = fu5Var2.B;
                HashMap hashMap = fu5Var2.C;
                if (wt5Var != null) {
                    File file = wt5Var.b;
                    fu5Var2.E--;
                    int i3 = wt5Var.h;
                    String str3 = wt5Var.a;
                    if (b5 == 1) {
                        if (wt5Var.f) {
                            ek5 ek5Var = new ek5(fu5Var2, new wt5(fu5Var2, wt5Var.a, file, wt5Var.c, wt5Var.h), (byte) 10);
                            fu5Var2.D.put(str3, ek5Var);
                            bm.h3(ek5Var, 1000L);
                        } else {
                            hashMap.remove(str3);
                            xw7.f(i3).k(xw7.U1, str3, 0);
                        }
                    } else if (b5 == 2) {
                        hashMap.remove(str3);
                        File file2 = new File(uf4.B(4), Utilities.a(str3) + "." + wt5Var.c);
                        xw7.f(i3).k(xw7.T1, str3, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (fu5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((wt5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    fu5Var2.E++;
                }
            case 5:
                qk6 qk6Var = (qk6) this.c;
                byte b6 = this.b;
                pk6 pk6Var = (pk6) this.d;
                try {
                    if (b6 == 2) {
                        qk6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b6 == 1) {
                        if (pk6Var != null) {
                            qk6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + pk6Var.a).stepThis().dispose();
                        }
                    } else if (pk6Var != null) {
                        SQLitePreparedStatement executeFast = qk6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(pk6Var.h.k.getObjectSize());
                        pk6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, pk6Var.a);
                        executeFast.bindInteger(2, pk6Var.b);
                        executeFast.bindInteger(3, pk6Var.c);
                        executeFast.bindInteger(4, pk6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, pk6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 6:
                uz6 uz6Var = (uz6) this.c;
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
                    uz6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 7:
                uz6 uz6Var2 = (uz6) this.c;
                byte b8 = this.b;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) this.d;
                try {
                    uz6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b8)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = uz6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b8);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                uz6Var2.I0[b8] = false;
                break;
            case 8:
                uz6 uz6Var3 = (uz6) this.c;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) this.d;
                byte b9 = this.b;
                uz6Var3.U.l(stickerSet.id);
                uz6Var3.e1(b9, false, true, false, new qy6(uz6Var3, stickerSet, b2));
                break;
            case 9:
                p77 p77Var = (p77) this.c;
                Pair pair = (Pair) this.d;
                p77Var.b.i.n(((Integer) pair.first).intValue(), (f77) pair.second, this.b);
                break;
            case 10:
                pk7 pk7Var = (pk7) this.c;
                xq2 xq2Var = (xq2) this.d;
                byte b10 = this.b;
                if (xq2Var != null) {
                    xq2Var.a(Integer.valueOf(b10), null);
                }
                pk7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                en7 en7Var = (en7) this.c;
                en7Var.i1((TLRPC.messages_Dialogs) this.d, this.b);
                try {
                    en7Var.a.b(new bl7(en7Var, (byte) 26));
                    break;
                } catch (Exception e4) {
                    en7Var.p(e4, true);
                    return;
                }
            case 12:
                en7 en7Var2 = (en7) this.c;
                byte b11 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                ot3 downloadController = en7Var2.getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b11 == 1 ? downloadController.b : b11 == 2 ? downloadController.c : b11 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        pt3 pt3Var = (pt3) arrayList.get(i4);
                        TLObject tLObject3 = pt3Var.a;
                        if (tLObject3 instanceof TLRPC.Document) {
                            str = uf4.t(null, (TLRPC.Document) tLObject3);
                            photoSize = null;
                        } else if (tLObject3 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = uf4.y(((TLRPC.Photo) tLObject3).sizes, bm.b1(false), false, null, false);
                            photoSize = y;
                            str = uf4.t(null, y);
                        } else {
                            str = null;
                            photoSize = null;
                        }
                        if (str != null && !hashMap2.containsKey(str)) {
                            TLObject tLObject4 = pt3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().Y(gu5.i(photoSize, (TLRPC.Photo) tLObject4), pt3Var.f, null, 0, pt3Var.d ? 2 : pt3Var.e ? 1 : 0);
                            } else if (tLObject4 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().a0((TLRPC.Document) tLObject4, pt3Var.f, 0, pt3Var.d ? 2 : 0);
                            }
                            arrayList2.add(pt3Var);
                            hashMap2.put(str, pt3Var);
                            downloadController.h.put(new Pair(Long.valueOf(pt3Var.c), Integer.valueOf(pt3Var.b)), pt3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((jb8) this.c).y1((i9a) this.d, this.b);
                break;
            case 14:
                yw9 yw9Var = (yw9) this.c;
                vl0 vl0Var = (vl0) this.d;
                byte b12 = this.b;
                dx9 dx9Var = yw9Var.a;
                if (dx9Var.E != null) {
                    dx9.c(vl0Var.b, "");
                    ((rs9) dx9Var.E).c(vl0Var, b12);
                    break;
                }
                break;
            default:
                swa swaVar = (swa) this.c;
                final nx1 nx1Var = (nx1) this.d;
                byte b13 = this.b;
                if (swaVar.r()) {
                    TL_account.inputSimStatus inputsimstatus = xwa.d(swaVar.d, a.b, swaVar.a()).a;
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
                                if (inputsimslot5.subscription_id == swaVar.d) {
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
                        bm.g3(new Runnable() { // from class: pwa
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b14 = b2;
                                nx1 nx1Var2 = nx1Var;
                                switch (b14) {
                                    case 0:
                                        nx1Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        nx1Var2.a(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        inputsimstatus.env = xwa.e(a.b);
                        inputsimstatus.trigger = "recovery";
                        inputsimstatus.seq = swaVar.w();
                        inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                        inputsimstatus.fresh = true;
                        swaVar.v("debug report: ".concat(swa.f(inputsimstatus)));
                        swaVar.k(inputsimstatus, swa.C(inputsimstatus));
                        swaVar.D();
                        swaVar.H = inputsimstatus.seq;
                        swaVar.I = new gr9(nx1Var, (byte) 11);
                        swaVar.w = 0;
                        swaVar.m();
                        break;
                    }
                } else {
                    bm.g3(new Runnable() { // from class: pwa
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b14 = b;
                            nx1 nx1Var2 = nx1Var;
                            switch (b14) {
                                case 0:
                                    nx1Var2.a(Boolean.FALSE);
                                    break;
                                default:
                                    nx1Var2.a(Boolean.FALSE);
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
    public /* synthetic */ pf4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
