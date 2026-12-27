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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class bk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bk4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [gk4] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [nfa] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v5, types: [b3f] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int R;
        zy5 zy5Var;
        mz5 mz5Var;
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
                gk4 gk4Var = (gk4) this.c;
                String str2 = (String) this.d;
                byte b3 = this.b;
                qj4 qj4Var = (qj4) gk4Var.w.get(str2);
                if (qj4Var != null && qj4Var.X0 != (R = gk4Var.R(b3))) {
                    qj4Var.X0 = R;
                    ik4 ik4Var = qj4Var.f1;
                    ((ArrayList) ik4Var.d).remove(qj4Var);
                    ik4Var.a(qj4Var);
                    ik4Var.b(false);
                    StringBuilder p = g09.p("update priority ", str2, " position in queue ");
                    p.append(((ArrayList) qj4Var.f1.d).indexOf(qj4Var));
                    p.append(" account=");
                    w50.q(gk4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((ya9) ((el3) this.c).c).a(this.b, (Serializable) this.d);
                break;
            case 2:
                by3 by3Var = (by3) this.c;
                ((cy3) this.d).o(by3Var.a, by3Var.b, this.b);
                break;
            case 3:
                lz5 lz5Var = (lz5) this.c;
                ImageReceiver imageReceiver = (ImageReceiver) this.d;
                byte b4 = this.b;
                int i2 = 0;
                while (i2 < 3) {
                    int z = imageReceiver.z(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (z != 0 && (zy5Var = (zy5) lz5Var.k.get(z)) != null && (mz5Var = zy5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = mz5Var.f;
                        if (tL_fileLocationToBeDeprecated3 != null) {
                            r17 = zy5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated3;
                            document = null;
                            r14 = null;
                            r15 = 0;
                        } else {
                            TLRPC.Document document2 = mz5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r14 = null;
                            } else {
                                nfa nfaVar = mz5Var.h;
                                if (nfaVar != null) {
                                    r14 = nfaVar;
                                    document = null;
                                    tL_fileLocationToBeDeprecated2 = null;
                                    tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                                    tLObject = tL_fileLocationToBeDeprecated2;
                                    r17 = tL_fileLocationToBeDeprecated;
                                    r15 = tLObject;
                                } else {
                                    TLObject tLObject2 = mz5Var.v;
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
                        gk4.I(zy5Var.o).i(b4, document, r14, r15, tL_fileLocationToBeDeprecated, r17);
                    }
                    i2++;
                }
                break;
            case 4:
                lz5 lz5Var2 = (lz5) this.c;
                cz5 cz5Var = (cz5) this.d;
                byte b5 = this.b;
                LinkedList linkedList = lz5Var2.B;
                HashMap hashMap = lz5Var2.C;
                if (cz5Var != null) {
                    File file = cz5Var.b;
                    lz5Var2.E--;
                    int i3 = cz5Var.h;
                    String str3 = cz5Var.a;
                    if (b5 == 1) {
                        if (cz5Var.f) {
                            xe5 xe5Var = new xe5(lz5Var2, new cz5(lz5Var2, cz5Var.a, file, cz5Var.c, cz5Var.h), (byte) 18);
                            lz5Var2.D.put(str3, xe5Var);
                            an.i3(xe5Var, 1000L);
                        } else {
                            hashMap.remove(str3);
                            q28.f(i3).k(q28.U1, str3, 0);
                        }
                    } else if (b5 == 2) {
                        hashMap.remove(str3);
                        File file2 = new File(gk4.B(4), Utilities.a(str3) + "." + cz5Var.c);
                        q28.f(i3).k(q28.T1, str3, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (lz5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((cz5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    lz5Var2.E++;
                }
            case 5:
                jq6 jq6Var = (jq6) this.c;
                byte b6 = this.b;
                iq6 iq6Var = (iq6) this.d;
                try {
                    if (b6 == 2) {
                        jq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b6 == 1) {
                        if (iq6Var != null) {
                            jq6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + iq6Var.a).stepThis().dispose();
                        }
                    } else if (iq6Var != null) {
                        SQLitePreparedStatement executeFast = jq6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(iq6Var.h.k.getObjectSize());
                        iq6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, iq6Var.a);
                        executeFast.bindInteger(2, iq6Var.b);
                        executeFast.bindInteger(3, iq6Var.c);
                        executeFast.bindInteger(4, iq6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, iq6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 6:
                c57 c57Var = (c57) this.c;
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
                    c57Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            case 7:
                c57 c57Var2 = (c57) this.c;
                byte b8 = this.b;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) this.d;
                try {
                    c57Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b8)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = c57Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b8);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    lk4.g(e3, true);
                }
                c57Var2.L0[b8] = false;
                break;
            case 8:
                c57 c57Var3 = (c57) this.c;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) this.d;
                byte b9 = this.b;
                c57Var3.X.l(stickerSet.id);
                c57Var3.e1(b9, false, true, false, new x37(c57Var3, stickerSet, b2));
                break;
            case 9:
                tc7 tc7Var = (tc7) this.c;
                Pair pair = (Pair) this.d;
                tc7Var.b.i.o(((Integer) pair.first).intValue(), (jc7) pair.second, this.b);
                break;
            case 10:
                wp7 wp7Var = (wp7) this.c;
                zs2 zs2Var = (zs2) this.d;
                byte b10 = this.b;
                if (zs2Var != null) {
                    zs2Var.a(Integer.valueOf(b10), null);
                }
                wp7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                ms7 ms7Var = (ms7) this.c;
                ms7Var.j1((TLRPC.messages_Dialogs) this.d, this.b);
                try {
                    ms7Var.a.b(new iq7(ms7Var, (byte) 26));
                    break;
                } catch (Exception e4) {
                    ms7Var.p(e4, true);
                    return;
                }
            case 12:
                ms7 ms7Var2 = (ms7) this.c;
                byte b11 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                bx3 downloadController = ms7Var2.getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b11 == 1 ? downloadController.b : b11 == 2 ? downloadController.c : b11 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        cx3 cx3Var = (cx3) arrayList.get(i4);
                        TLObject tLObject3 = cx3Var.a;
                        if (tLObject3 instanceof TLRPC.Document) {
                            str = gk4.t(null, (TLRPC.Document) tLObject3);
                            photoSize = null;
                        } else if (tLObject3 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = gk4.y(((TLRPC.Photo) tLObject3).sizes, an.b1(false), false, null, false);
                            photoSize = y;
                            str = gk4.t(null, y);
                        } else {
                            str = null;
                            photoSize = null;
                        }
                        if (str != null && !hashMap2.containsKey(str)) {
                            TLObject tLObject4 = cx3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().Y(mz5.i(photoSize, (TLRPC.Photo) tLObject4), cx3Var.f, null, 0, cx3Var.d ? 2 : cx3Var.e ? 1 : 0);
                            } else if (tLObject4 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().a0((TLRPC.Document) tLObject4, cx3Var.f, 0, cx3Var.d ? 2 : 0);
                            }
                            arrayList2.add(cx3Var);
                            hashMap2.put(str, cx3Var);
                            downloadController.h.put(new Pair(Long.valueOf(cx3Var.c), Integer.valueOf(cx3Var.b)), cx3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((rg8) this.c).F1((nfa) this.d, this.b);
                break;
            case 14:
                l2a l2aVar = (l2a) this.c;
                jn0 jn0Var = (jn0) this.d;
                byte b12 = this.b;
                q2a q2aVar = l2aVar.a;
                if (q2aVar.H != null) {
                    q2a.c(jn0Var.b, "");
                    ((ey9) q2aVar.H).c(jn0Var, b12);
                    break;
                }
                break;
            default:
                d3b d3bVar = (d3b) this.c;
                final ow1 ow1Var = (ow1) this.d;
                byte b13 = this.b;
                if (d3bVar.r()) {
                    TL_account.inputSimStatus inputsimstatus = i3b.d(d3bVar.d, a.b, d3bVar.a()).a;
                    if (inputsimstatus == null) {
                        inputsimstatus = new TL_account.inputSimStatus();
                    }
                    if (b13 == 1) {
                        inputsimstatus.status = o7c.e;
                        inputsimstatus.slots = null;
                        int i5 = inputsimstatus.flags & (-3);
                        inputsimstatus.ambiguous = false;
                        inputsimstatus.active_subscription_count = 0;
                        inputsimstatus.flags = i5 | 16;
                    } else if (b13 == 2) {
                        inputsimstatus.status = o7c.d;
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
                        inputsimstatus.status = o7c.a;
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
                                if (inputsimslot5.subscription_id == d3bVar.d) {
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
                        an.h3(new Runnable() { // from class: a3b
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b14 = b2;
                                ow1 ow1Var2 = ow1Var;
                                switch (b14) {
                                    case 0:
                                        ow1Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        ow1Var2.a(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        inputsimstatus.env = i3b.e(a.b);
                        inputsimstatus.trigger = "recovery";
                        inputsimstatus.seq = d3bVar.w();
                        inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                        inputsimstatus.fresh = true;
                        d3bVar.v("debug report: ".concat(d3b.f(inputsimstatus)));
                        d3bVar.k(inputsimstatus, d3b.C(inputsimstatus));
                        d3bVar.D();
                        d3bVar.K = inputsimstatus.seq;
                        d3bVar.L = new sw9(ow1Var, (byte) 10);
                        d3bVar.w = 0;
                        d3bVar.m();
                        break;
                    }
                } else {
                    an.h3(new Runnable() { // from class: a3b
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b14 = b;
                            ow1 ow1Var2 = ow1Var;
                            switch (b14) {
                                case 0:
                                    ow1Var2.a(Boolean.FALSE);
                                    break;
                                default:
                                    ow1Var2.a(Boolean.FALSE);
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
    public /* synthetic */ bk4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
