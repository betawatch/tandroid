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
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sf4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int Q;
        gt5 gt5Var;
        tt5 tt5Var;
        TLRPC.Document document;
        l7a l7aVar;
        n8d n8dVar;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        String str;
        String str2;
        TLRPC.PhotoSize photoSize;
        byte b = this.a;
        int i = 5;
        byte b2 = 1;
        byte b3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                xf4 xf4Var = (xf4) obj2;
                String str3 = (String) obj;
                hf4 hf4Var = (hf4) xf4Var.w.get(str3);
                if (hf4Var != null && hf4Var.W0 != (Q = xf4Var.Q(b3))) {
                    hf4Var.W0 = Q;
                    zf4 zf4Var = hf4Var.e1;
                    ((ArrayList) zf4Var.d).remove(hf4Var);
                    zf4Var.a(hf4Var);
                    zf4Var.b(false);
                    StringBuilder p = dt8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) hf4Var.e1.d).indexOf(hf4Var));
                    p.append(" account=");
                    o40.q(xf4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((s39) ((sh3) obj2).c).i(b3, (Serializable) obj);
                break;
            case 2:
                mu3 mu3Var = (mu3) obj2;
                ((nu3) obj).n(mu3Var.a, mu3Var.b, b3);
                break;
            case 3:
                st5 st5Var = (st5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                int i2 = 0;
                while (i2 < 3) {
                    int A = imageReceiver.A(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (A != 0 && (gt5Var = (gt5) st5Var.k.get(A)) != null && (tt5Var = gt5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = tt5Var.f;
                        if (tL_fileLocationToBeDeprecated2 != null) {
                            str = gt5Var.g;
                            document = null;
                            l7aVar = null;
                            n8dVar = null;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                        } else {
                            TLRPC.Document document2 = tt5Var.i;
                            if (document2 != null) {
                                l7aVar = null;
                                n8dVar = null;
                                tL_fileLocationToBeDeprecated = null;
                                str = 0;
                                document = document2;
                            } else {
                                l7a l7aVar2 = tt5Var.h;
                                if (l7aVar2 != null) {
                                    document = null;
                                    n8dVar = null;
                                    tL_fileLocationToBeDeprecated = null;
                                    str = 0;
                                    l7aVar = l7aVar2;
                                } else {
                                    n8d n8dVar2 = tt5Var.v;
                                    if (n8dVar2 != null) {
                                        n8dVar = n8dVar2;
                                        document = null;
                                        l7aVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        document = null;
                                        l7aVar = null;
                                        n8dVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    }
                                    str = tL_fileLocationToBeDeprecated;
                                }
                            }
                        }
                        xf4.H(gt5Var.o).i(this.b, document, l7aVar, n8dVar, tL_fileLocationToBeDeprecated, str);
                    }
                    i2++;
                }
                break;
            case 4:
                st5 st5Var2 = (st5) obj2;
                jt5 jt5Var = (jt5) obj;
                LinkedList linkedList = st5Var2.B;
                HashMap hashMap = st5Var2.C;
                if (jt5Var != null) {
                    File file = jt5Var.b;
                    st5Var2.E--;
                    int i3 = jt5Var.h;
                    String str4 = jt5Var.a;
                    if (b3 == 1) {
                        if (jt5Var.f) {
                            jt5 jt5Var2 = new jt5(st5Var2, jt5Var.a, file, jt5Var.c, jt5Var.h);
                            st5Var2 = st5Var2;
                            sj5 sj5Var = new sj5(st5Var2, jt5Var2, (byte) 9);
                            st5Var2.D.put(str4, sj5Var);
                            bm.g3(sj5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            sv7.f(i3).k(sv7.U1, str4, 0);
                        }
                    } else if (b3 == 2) {
                        hashMap.remove(str4);
                        File file2 = new File(xf4.A(4), Utilities.a(str4) + "." + jt5Var.c);
                        sv7.f(i3).k(sv7.T1, str4, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (st5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((jt5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    st5Var2.E++;
                }
            case 5:
                ck6 ck6Var = (ck6) obj2;
                bk6 bk6Var = (bk6) obj;
                try {
                    if (b3 == 2) {
                        ck6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b3 == 1) {
                        if (bk6Var != null) {
                            ck6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + bk6Var.a).stepThis().dispose();
                        }
                    } else if (bk6Var != null) {
                        SQLitePreparedStatement executeFast = ck6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(bk6Var.h.k.getObjectSize());
                        bk6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, bk6Var.a);
                        executeFast.bindInteger(2, bk6Var.b);
                        executeFast.bindInteger(3, bk6Var.c);
                        executeFast.bindInteger(4, bk6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, bk6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 6:
                qy6 qy6Var = (qy6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b3 == 0) {
                    i = 3;
                } else if (b3 == 1) {
                    i = 4;
                } else if (b3 == 5) {
                    i = 7;
                }
                try {
                    qy6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 7:
                qy6 qy6Var2 = (qy6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    qy6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b3)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = qy6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b3);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    cg4.g(e3, true);
                }
                qy6Var2.I0[b3] = false;
                break;
            case 8:
                qy6 qy6Var3 = (qy6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                qy6Var3.U.l(stickerSet.id);
                qy6Var3.d1(this.b, false, true, false, new ox6(qy6Var3, stickerSet, b2));
                break;
            case 9:
                Pair pair = (Pair) obj;
                ((k67) obj2).b.i.n(((Integer) pair.first).intValue(), (a67) pair.second, b3);
                break;
            case 10:
                mj7 mj7Var = (mj7) obj2;
                zq2 zq2Var = (zq2) obj;
                if (zq2Var != null) {
                    zq2Var.a(Integer.valueOf(b3), null);
                }
                mj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                am7 am7Var = (am7) obj2;
                am7Var.i1((TLRPC.messages_Dialogs) obj, b3);
                try {
                    am7Var.a.b(new yj7(am7Var, (byte) 26));
                    break;
                } catch (Exception e4) {
                    am7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList = (ArrayList) obj;
                lt3 downloadController = ((am7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b3 == 1 ? downloadController.b : b3 == 2 ? downloadController.c : b3 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        mt3 mt3Var = (mt3) arrayList.get(i4);
                        TLObject tLObject = mt3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = xf4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = xf4.x(((TLRPC.Photo) tLObject).sizes, bm.a1(false), false, null, false);
                            photoSize = x;
                            str2 = xf4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = mt3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().X(tt5.i(photoSize, (TLRPC.Photo) tLObject2), mt3Var.f, null, 0, mt3Var.d ? 2 : mt3Var.e ? 1 : 0);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().Z((TLRPC.Document) tLObject2, mt3Var.f, 0, mt3Var.d ? 2 : 0);
                            }
                            arrayList2.add(mt3Var);
                            hashMap2.put(str2, mt3Var);
                            downloadController.h.put(new Pair(Long.valueOf(mt3Var.c), Integer.valueOf(mt3Var.b)), mt3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((s98) obj2).y1((l7a) obj, b3);
                break;
            default:
                wl0 wl0Var = (wl0) obj;
                gv9 gv9Var = ((bv9) obj2).a;
                if (gv9Var.E != null) {
                    gv9.c(wl0Var.b, "");
                    ((uq9) gv9Var.E).c(wl0Var, b3);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sf4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
