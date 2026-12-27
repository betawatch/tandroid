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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ck4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ck4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [hk4] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [mga] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v5, types: [r4f] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int R;
        bz5 bz5Var;
        oz5 oz5Var;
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
                hk4 hk4Var = (hk4) this.c;
                String str2 = (String) this.d;
                byte b3 = this.b;
                rj4 rj4Var = (rj4) hk4Var.w.get(str2);
                if (rj4Var != null && rj4Var.X0 != (R = hk4Var.R(b3))) {
                    rj4Var.X0 = R;
                    jk4 jk4Var = rj4Var.f1;
                    ((ArrayList) jk4Var.d).remove(rj4Var);
                    jk4Var.a(rj4Var);
                    jk4Var.b(false);
                    StringBuilder p = g19.p("update priority ", str2, " position in queue ");
                    p.append(((ArrayList) rj4Var.f1.d).indexOf(rj4Var));
                    p.append(" account=");
                    w50.q(hk4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((xb9) ((fl3) this.c).c).a(this.b, (Serializable) this.d);
                break;
            case 2:
                cy3 cy3Var = (cy3) this.c;
                ((dy3) this.d).o(cy3Var.a, cy3Var.b, this.b);
                break;
            case 3:
                nz5 nz5Var = (nz5) this.c;
                ImageReceiver imageReceiver = (ImageReceiver) this.d;
                byte b4 = this.b;
                int i2 = 0;
                while (i2 < 3) {
                    int z = imageReceiver.z(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (z != 0 && (bz5Var = (bz5) nz5Var.k.get(z)) != null && (oz5Var = bz5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = oz5Var.f;
                        if (tL_fileLocationToBeDeprecated3 != null) {
                            r17 = bz5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated3;
                            document = null;
                            r14 = null;
                            r15 = 0;
                        } else {
                            TLRPC.Document document2 = oz5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r14 = null;
                            } else {
                                mga mgaVar = oz5Var.h;
                                if (mgaVar != null) {
                                    r14 = mgaVar;
                                    document = null;
                                    tL_fileLocationToBeDeprecated2 = null;
                                    tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                                    tLObject = tL_fileLocationToBeDeprecated2;
                                    r17 = tL_fileLocationToBeDeprecated;
                                    r15 = tLObject;
                                } else {
                                    TLObject tLObject2 = oz5Var.v;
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
                        hk4.I(bz5Var.o).i(b4, document, r14, r15, tL_fileLocationToBeDeprecated, r17);
                    }
                    i2++;
                }
                break;
            case 4:
                nz5 nz5Var2 = (nz5) this.c;
                ez5 ez5Var = (ez5) this.d;
                byte b5 = this.b;
                LinkedList linkedList = nz5Var2.B;
                HashMap hashMap = nz5Var2.C;
                if (ez5Var != null) {
                    File file = ez5Var.b;
                    nz5Var2.E--;
                    int i3 = ez5Var.h;
                    String str3 = ez5Var.a;
                    if (b5 == 1) {
                        if (ez5Var.f) {
                            xe5 xe5Var = new xe5(nz5Var2, new ez5(nz5Var2, ez5Var.a, file, ez5Var.c, ez5Var.h), (byte) 18);
                            nz5Var2.D.put(str3, xe5Var);
                            an.i3(xe5Var, 1000L);
                        } else {
                            hashMap.remove(str3);
                            e38.f(i3).k(e38.U1, str3, 0);
                        }
                    } else if (b5 == 2) {
                        hashMap.remove(str3);
                        File file2 = new File(hk4.B(4), Utilities.a(str3) + "." + ez5Var.c);
                        e38.f(i3).k(e38.T1, str3, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (nz5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((ez5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    nz5Var2.E++;
                }
            case 5:
                lq6 lq6Var = (lq6) this.c;
                byte b6 = this.b;
                kq6 kq6Var = (kq6) this.d;
                try {
                    if (b6 == 2) {
                        lq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b6 == 1) {
                        if (kq6Var != null) {
                            lq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + kq6Var.a).stepThis().dispose();
                        }
                    } else if (kq6Var != null) {
                        SQLitePreparedStatement executeFast = lq6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(kq6Var.h.k.getObjectSize());
                        kq6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, kq6Var.a);
                        executeFast.bindInteger(2, kq6Var.b);
                        executeFast.bindInteger(3, kq6Var.c);
                        executeFast.bindInteger(4, kq6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, kq6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 6:
                q57 q57Var = (q57) this.c;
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
                    q57Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 7:
                q57 q57Var2 = (q57) this.c;
                byte b8 = this.b;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) this.d;
                try {
                    q57Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b8)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = q57Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b8);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
                q57Var2.L0[b8] = false;
                break;
            case 8:
                q57 q57Var3 = (q57) this.c;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) this.d;
                byte b9 = this.b;
                q57Var3.X.l(stickerSet.id);
                q57Var3.e1(b9, false, true, false, new l47(q57Var3, stickerSet, b2));
                break;
            case 9:
                hd7 hd7Var = (hd7) this.c;
                Pair pair = (Pair) this.d;
                hd7Var.b.i.o(((Integer) pair.first).intValue(), (xc7) pair.second, this.b);
                break;
            case 10:
                kq7 kq7Var = (kq7) this.c;
                at2 at2Var = (at2) this.d;
                byte b10 = this.b;
                if (at2Var != null) {
                    at2Var.a(Integer.valueOf(b10), null);
                }
                kq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                at7 at7Var = (at7) this.c;
                at7Var.j1((TLRPC.messages_Dialogs) this.d, this.b);
                try {
                    at7Var.a.b(new xq7(at7Var, (byte) 26));
                    break;
                } catch (Exception e4) {
                    at7Var.p(e4, true);
                    return;
                }
            case 12:
                at7 at7Var2 = (at7) this.c;
                byte b11 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                cx3 downloadController = at7Var2.getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b11 == 1 ? downloadController.b : b11 == 2 ? downloadController.c : b11 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        dx3 dx3Var = (dx3) arrayList.get(i4);
                        TLObject tLObject3 = dx3Var.a;
                        if (tLObject3 instanceof TLRPC.Document) {
                            str = hk4.t(null, (TLRPC.Document) tLObject3);
                            photoSize = null;
                        } else if (tLObject3 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = hk4.y(((TLRPC.Photo) tLObject3).sizes, an.b1(false), false, null, false);
                            photoSize = y;
                            str = hk4.t(null, y);
                        } else {
                            str = null;
                            photoSize = null;
                        }
                        if (str != null && !hashMap2.containsKey(str)) {
                            TLObject tLObject4 = dx3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().Y(oz5.i(photoSize, (TLRPC.Photo) tLObject4), dx3Var.f, null, 0, dx3Var.d ? 2 : dx3Var.e ? 1 : 0);
                            } else if (tLObject4 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().a0((TLRPC.Document) tLObject4, dx3Var.f, 0, dx3Var.d ? 2 : 0);
                            }
                            arrayList2.add(dx3Var);
                            hashMap2.put(str, dx3Var);
                            downloadController.h.put(new Pair(Long.valueOf(dx3Var.c), Integer.valueOf(dx3Var.b)), dx3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((rh8) this.c).F1((mga) this.d, this.b);
                break;
            case 14:
                k3a k3aVar = (k3a) this.c;
                jn0 jn0Var = (jn0) this.d;
                byte b12 = this.b;
                p3a p3aVar = k3aVar.a;
                if (p3aVar.H != null) {
                    p3a.c(jn0Var.b, "");
                    ((ez9) p3aVar.H).c(jn0Var, b12);
                    break;
                }
                break;
            default:
                c4b c4bVar = (c4b) this.c;
                final pw1 pw1Var = (pw1) this.d;
                byte b13 = this.b;
                if (c4bVar.r()) {
                    TL_account.inputSimStatus inputsimstatus = h4b.d(c4bVar.d, a.b, c4bVar.a()).a;
                    if (inputsimstatus == null) {
                        inputsimstatus = new TL_account.inputSimStatus();
                    }
                    if (b13 == 1) {
                        inputsimstatus.status = w8c.e;
                        inputsimstatus.slots = null;
                        int i5 = inputsimstatus.flags & (-3);
                        inputsimstatus.ambiguous = false;
                        inputsimstatus.active_subscription_count = 0;
                        inputsimstatus.flags = i5 | 16;
                    } else if (b13 == 2) {
                        inputsimstatus.status = w8c.d;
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
                        inputsimstatus.status = w8c.a;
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
                                if (inputsimslot5.subscription_id == c4bVar.d) {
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
                        an.h3(new Runnable() { // from class: z3b
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b14 = b2;
                                pw1 pw1Var2 = pw1Var;
                                switch (b14) {
                                    case 0:
                                        pw1Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        pw1Var2.a(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        inputsimstatus.env = h4b.e(a.b);
                        inputsimstatus.trigger = "recovery";
                        inputsimstatus.seq = c4bVar.w();
                        inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                        inputsimstatus.fresh = true;
                        c4bVar.v("debug report: ".concat(c4b.f(inputsimstatus)));
                        c4bVar.k(inputsimstatus, c4b.C(inputsimstatus));
                        c4bVar.D();
                        c4bVar.K = inputsimstatus.seq;
                        c4bVar.L = new rx9(pw1Var, (byte) 10);
                        c4bVar.w = 0;
                        c4bVar.m();
                        break;
                    }
                } else {
                    an.h3(new Runnable() { // from class: z3b
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b14 = b;
                            pw1 pw1Var2 = pw1Var;
                            switch (b14) {
                                case 0:
                                    pw1Var2.a(Boolean.FALSE);
                                    break;
                                default:
                                    pw1Var2.a(Boolean.FALSE);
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
    public /* synthetic */ ck4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
