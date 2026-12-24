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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class jk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jk4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [ok4] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [tga] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v5, types: [kld] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int R;
        kz5 kz5Var;
        xz5 xz5Var;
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
                ok4 ok4Var = (ok4) this.c;
                String str2 = (String) this.d;
                byte b3 = this.b;
                yj4 yj4Var = (yj4) ok4Var.w.get(str2);
                if (yj4Var != null && yj4Var.X0 != (R = ok4Var.R(b3))) {
                    yj4Var.X0 = R;
                    qk4 qk4Var = yj4Var.f1;
                    ((ArrayList) qk4Var.d).remove(yj4Var);
                    qk4Var.a(yj4Var);
                    qk4Var.b(false);
                    StringBuilder p = j19.p("update priority ", str2, " position in queue ");
                    p.append(((ArrayList) yj4Var.f1.d).indexOf(yj4Var));
                    p.append(" account=");
                    y50.q(ok4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((bc9) ((ml3) this.c).c).g(this.b, (Serializable) this.d);
                break;
            case 2:
                iy3 iy3Var = (iy3) this.c;
                ((jy3) this.d).o(iy3Var.a, iy3Var.b, this.b);
                break;
            case 3:
                wz5 wz5Var = (wz5) this.c;
                ImageReceiver imageReceiver = (ImageReceiver) this.d;
                byte b4 = this.b;
                int i2 = 0;
                while (i2 < 3) {
                    int z = imageReceiver.z(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (z != 0 && (kz5Var = (kz5) wz5Var.k.get(z)) != null && (xz5Var = kz5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = xz5Var.f;
                        if (tL_fileLocationToBeDeprecated3 != null) {
                            r17 = kz5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated3;
                            document = null;
                            r14 = null;
                            r15 = 0;
                        } else {
                            TLRPC.Document document2 = xz5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r14 = null;
                            } else {
                                tga tgaVar = xz5Var.h;
                                if (tgaVar != null) {
                                    r14 = tgaVar;
                                    document = null;
                                    tL_fileLocationToBeDeprecated2 = null;
                                    tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                                    tLObject = tL_fileLocationToBeDeprecated2;
                                    r17 = tL_fileLocationToBeDeprecated;
                                    r15 = tLObject;
                                } else {
                                    TLObject tLObject2 = xz5Var.v;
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
                        ok4.I(kz5Var.o).i(b4, document, r14, r15, tL_fileLocationToBeDeprecated, r17);
                    }
                    i2++;
                }
                break;
            case 4:
                wz5 wz5Var2 = (wz5) this.c;
                nz5 nz5Var = (nz5) this.d;
                byte b5 = this.b;
                LinkedList linkedList = wz5Var2.B;
                HashMap hashMap = wz5Var2.C;
                if (nz5Var != null) {
                    File file = nz5Var.b;
                    wz5Var2.E--;
                    int i3 = nz5Var.h;
                    String str3 = nz5Var.a;
                    if (b5 == 1) {
                        if (nz5Var.f) {
                            ef5 ef5Var = new ef5(wz5Var2, new nz5(wz5Var2, nz5Var.a, file, nz5Var.c, nz5Var.h), (byte) 18);
                            wz5Var2.D.put(str3, ef5Var);
                            cn.h3(ef5Var, 1000L);
                        } else {
                            hashMap.remove(str3);
                            j38.f(i3).k(j38.U1, str3, 0);
                        }
                    } else if (b5 == 2) {
                        hashMap.remove(str3);
                        File file2 = new File(ok4.B(4), Utilities.a(str3) + "." + nz5Var.c);
                        j38.f(i3).k(j38.T1, str3, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (wz5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((nz5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    wz5Var2.E++;
                }
            case 5:
                sq6 sq6Var = (sq6) this.c;
                byte b6 = this.b;
                rq6 rq6Var = (rq6) this.d;
                try {
                    if (b6 == 2) {
                        sq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b6 == 1) {
                        if (rq6Var != null) {
                            sq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + rq6Var.a).stepThis().dispose();
                        }
                    } else if (rq6Var != null) {
                        SQLitePreparedStatement executeFast = sq6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(rq6Var.h.k.getObjectSize());
                        rq6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, rq6Var.a);
                        executeFast.bindInteger(2, rq6Var.b);
                        executeFast.bindInteger(3, rq6Var.c);
                        executeFast.bindInteger(4, rq6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, rq6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 6:
                x57 x57Var = (x57) this.c;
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
                    x57Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 7:
                x57 x57Var2 = (x57) this.c;
                byte b8 = this.b;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) this.d;
                try {
                    x57Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b8)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = x57Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b8);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    tk4.g(e3, true);
                }
                x57Var2.L0[b8] = false;
                break;
            case 8:
                x57 x57Var3 = (x57) this.c;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) this.d;
                byte b9 = this.b;
                x57Var3.X.l(stickerSet.id);
                x57Var3.e1(b9, false, true, false, new s47(x57Var3, stickerSet, b2));
                break;
            case 9:
                pd7 pd7Var = (pd7) this.c;
                Pair pair = (Pair) this.d;
                pd7Var.b.i.o(((Integer) pair.first).intValue(), (fd7) pair.second, this.b);
                break;
            case 10:
                pq7 pq7Var = (pq7) this.c;
                it2 it2Var = (it2) this.d;
                byte b10 = this.b;
                if (it2Var != null) {
                    it2Var.a(Integer.valueOf(b10), null);
                }
                pq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                et7 et7Var = (et7) this.c;
                et7Var.i1((TLRPC.messages_Dialogs) this.d, this.b);
                try {
                    et7Var.a.b(new cr7(et7Var, (byte) 26));
                    break;
                } catch (Exception e4) {
                    et7Var.p(e4, true);
                    return;
                }
            case 12:
                et7 et7Var2 = (et7) this.c;
                byte b11 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                ix3 downloadController = et7Var2.getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b11 == 1 ? downloadController.b : b11 == 2 ? downloadController.c : b11 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        jx3 jx3Var = (jx3) arrayList.get(i4);
                        TLObject tLObject3 = jx3Var.a;
                        if (tLObject3 instanceof TLRPC.Document) {
                            str = ok4.t(null, (TLRPC.Document) tLObject3);
                            photoSize = null;
                        } else if (tLObject3 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = ok4.y(((TLRPC.Photo) tLObject3).sizes, cn.b1(false), false, null, false);
                            photoSize = y;
                            str = ok4.t(null, y);
                        } else {
                            str = null;
                            photoSize = null;
                        }
                        if (str != null && !hashMap2.containsKey(str)) {
                            TLObject tLObject4 = jx3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().Y(xz5.i(photoSize, (TLRPC.Photo) tLObject4), jx3Var.f, null, 0, jx3Var.d ? 2 : jx3Var.e ? 1 : 0);
                            } else if (tLObject4 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().a0((TLRPC.Document) tLObject4, jx3Var.f, 0, jx3Var.d ? 2 : 0);
                            }
                            arrayList2.add(jx3Var);
                            hashMap2.put(str, jx3Var);
                            downloadController.h.put(new Pair(Long.valueOf(jx3Var.c), Integer.valueOf(jx3Var.b)), jx3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((wh8) this.c).F1((tga) this.d, this.b);
                break;
            case 14:
                r3a r3aVar = (r3a) this.c;
                nn0 nn0Var = (nn0) this.d;
                byte b12 = this.b;
                w3a w3aVar = r3aVar.a;
                if (w3aVar.H != null) {
                    w3a.c(nn0Var.b, "");
                    ((lz9) w3aVar.H).c(nn0Var, b12);
                    break;
                }
                break;
            default:
                k4b k4bVar = (k4b) this.c;
                final ww1 ww1Var = (ww1) this.d;
                byte b13 = this.b;
                if (k4bVar.r()) {
                    TL_account.inputSimStatus inputsimstatus = p4b.d(k4bVar.d, a.b, k4bVar.a()).a;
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
                                if (inputsimslot5.subscription_id == k4bVar.d) {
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
                        cn.g3(new Runnable() { // from class: h4b
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b14 = b2;
                                ww1 ww1Var2 = ww1Var;
                                switch (b14) {
                                    case 0:
                                        ww1Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        ww1Var2.a(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        inputsimstatus.env = p4b.e(a.b);
                        inputsimstatus.trigger = "recovery";
                        inputsimstatus.seq = k4bVar.w();
                        inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                        inputsimstatus.fresh = true;
                        k4bVar.v("debug report: ".concat(k4b.f(inputsimstatus)));
                        k4bVar.k(inputsimstatus, k4b.C(inputsimstatus));
                        k4bVar.D();
                        k4bVar.K = inputsimstatus.seq;
                        k4bVar.L = new fz9(ww1Var, (byte) 10);
                        k4bVar.w = 0;
                        k4bVar.m();
                        break;
                    }
                } else {
                    cn.g3(new Runnable() { // from class: h4b
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b14 = b;
                            ww1 ww1Var2 = ww1Var;
                            switch (b14) {
                                case 0:
                                    ww1Var2.a(Boolean.FALSE);
                                    break;
                                default:
                                    ww1Var2.a(Boolean.FALSE);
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
    public /* synthetic */ jk4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
