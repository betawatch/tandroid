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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
    @Override // java.lang.Runnable
    public final void run() {
        int Q;
        dt5 dt5Var;
        qt5 qt5Var;
        TLRPC.Document document;
        h7a h7aVar;
        b8d b8dVar;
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
                uf4 uf4Var = (uf4) obj2;
                String str3 = (String) obj;
                ef4 ef4Var = (ef4) uf4Var.w.get(str3);
                if (ef4Var != null && ef4Var.W0 != (Q = uf4Var.Q(b3))) {
                    ef4Var.W0 = Q;
                    wf4 wf4Var = ef4Var.e1;
                    ((ArrayList) wf4Var.d).remove(ef4Var);
                    wf4Var.a(ef4Var);
                    wf4Var.b(false);
                    StringBuilder p = zs8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) ef4Var.e1.d).indexOf(ef4Var));
                    p.append(" account=");
                    o40.q(uf4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((o39) ((sh3) obj2).c).i(b3, (Serializable) obj);
                break;
            case 2:
                ju3 ju3Var = (ju3) obj2;
                ((ku3) obj).n(ju3Var.a, ju3Var.b, b3);
                break;
            case 3:
                pt5 pt5Var = (pt5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                int i2 = 0;
                while (i2 < 3) {
                    int A = imageReceiver.A(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (A != 0 && (dt5Var = (dt5) pt5Var.k.get(A)) != null && (qt5Var = dt5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = qt5Var.f;
                        if (tL_fileLocationToBeDeprecated2 != null) {
                            str = dt5Var.g;
                            document = null;
                            h7aVar = null;
                            b8dVar = null;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                        } else {
                            TLRPC.Document document2 = qt5Var.i;
                            if (document2 != null) {
                                h7aVar = null;
                                b8dVar = null;
                                tL_fileLocationToBeDeprecated = null;
                                str = 0;
                                document = document2;
                            } else {
                                h7a h7aVar2 = qt5Var.h;
                                if (h7aVar2 != null) {
                                    document = null;
                                    b8dVar = null;
                                    tL_fileLocationToBeDeprecated = null;
                                    str = 0;
                                    h7aVar = h7aVar2;
                                } else {
                                    b8d b8dVar2 = qt5Var.v;
                                    if (b8dVar2 != null) {
                                        b8dVar = b8dVar2;
                                        document = null;
                                        h7aVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        document = null;
                                        h7aVar = null;
                                        b8dVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    }
                                    str = tL_fileLocationToBeDeprecated;
                                }
                            }
                        }
                        uf4.H(dt5Var.o).i(this.b, document, h7aVar, b8dVar, tL_fileLocationToBeDeprecated, str);
                    }
                    i2++;
                }
                break;
            case 4:
                pt5 pt5Var2 = (pt5) obj2;
                gt5 gt5Var = (gt5) obj;
                LinkedList linkedList = pt5Var2.B;
                HashMap hashMap = pt5Var2.C;
                if (gt5Var != null) {
                    File file = gt5Var.b;
                    pt5Var2.E--;
                    int i3 = gt5Var.h;
                    String str4 = gt5Var.a;
                    if (b3 == 1) {
                        if (gt5Var.f) {
                            gt5 gt5Var2 = new gt5(pt5Var2, gt5Var.a, file, gt5Var.c, gt5Var.h);
                            pt5Var2 = pt5Var2;
                            pj5 pj5Var = new pj5(pt5Var2, gt5Var2, (byte) 9);
                            pt5Var2.D.put(str4, pj5Var);
                            bm.g3(pj5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            ov7.f(i3).k(ov7.U1, str4, 0);
                        }
                    } else if (b3 == 2) {
                        hashMap.remove(str4);
                        File file2 = new File(uf4.A(4), Utilities.a(str4) + "." + gt5Var.c);
                        ov7.f(i3).k(ov7.T1, str4, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (pt5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((gt5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    pt5Var2.E++;
                }
            case 5:
                zj6 zj6Var = (zj6) obj2;
                yj6 yj6Var = (yj6) obj;
                try {
                    if (b3 == 2) {
                        zj6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b3 == 1) {
                        if (yj6Var != null) {
                            zj6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + yj6Var.a).stepThis().dispose();
                        }
                    } else if (yj6Var != null) {
                        SQLitePreparedStatement executeFast = zj6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(yj6Var.h.k.getObjectSize());
                        yj6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, yj6Var.a);
                        executeFast.bindInteger(2, yj6Var.b);
                        executeFast.bindInteger(3, yj6Var.c);
                        executeFast.bindInteger(4, yj6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, yj6Var.f);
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
                my6 my6Var = (my6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b3 == 0) {
                    i = 3;
                } else if (b3 == 1) {
                    i = 4;
                } else if (b3 == 5) {
                    i = 7;
                }
                try {
                    my6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 7:
                my6 my6Var2 = (my6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    my6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b3)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = my6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b3);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                my6Var2.I0[b3] = false;
                break;
            case 8:
                my6 my6Var3 = (my6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                my6Var3.U.l(stickerSet.id);
                my6Var3.d1(this.b, false, true, false, new kx6(my6Var3, stickerSet, b2));
                break;
            case 9:
                Pair pair = (Pair) obj;
                ((g67) obj2).b.i.n(((Integer) pair.first).intValue(), (w57) pair.second, b3);
                break;
            case 10:
                ij7 ij7Var = (ij7) obj2;
                zq2 zq2Var = (zq2) obj;
                if (zq2Var != null) {
                    zq2Var.a(Integer.valueOf(b3), null);
                }
                ij7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                wl7 wl7Var = (wl7) obj2;
                wl7Var.h1((TLRPC.messages_Dialogs) obj, b3);
                try {
                    wl7Var.a.b(new uj7(wl7Var, (byte) 25));
                    break;
                } catch (Exception e4) {
                    wl7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList = (ArrayList) obj;
                it3 downloadController = ((wl7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b3 == 1 ? downloadController.b : b3 == 2 ? downloadController.c : b3 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        jt3 jt3Var = (jt3) arrayList.get(i4);
                        TLObject tLObject = jt3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = uf4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = uf4.x(((TLRPC.Photo) tLObject).sizes, bm.a1(false), false, null, false);
                            photoSize = x;
                            str2 = uf4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = jt3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().X(qt5.i(photoSize, (TLRPC.Photo) tLObject2), jt3Var.f, null, 0, jt3Var.d ? 2 : jt3Var.e ? 1 : 0);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().Z((TLRPC.Document) tLObject2, jt3Var.f, 0, jt3Var.d ? 2 : 0);
                            }
                            arrayList2.add(jt3Var);
                            hashMap2.put(str2, jt3Var);
                            downloadController.h.put(new Pair(Long.valueOf(jt3Var.c), Integer.valueOf(jt3Var.b)), jt3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((o98) obj2).y1((h7a) obj, b3);
                break;
            default:
                wl0 wl0Var = (wl0) obj;
                cv9 cv9Var = ((xu9) obj2).a;
                if (cv9Var.E != null) {
                    cv9.c(wl0Var.b, "");
                    ((qq9) cv9Var.E).c(wl0Var, b3);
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
