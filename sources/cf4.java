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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class cf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cf4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int Q;
        js5 js5Var;
        ws5 ws5Var;
        TLRPC.Document document;
        l6a l6aVar;
        q6d q6dVar;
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
                hf4 hf4Var = (hf4) obj2;
                String str3 = (String) obj;
                re4 re4Var = (re4) hf4Var.w.get(str3);
                if (re4Var != null && re4Var.W0 != (Q = hf4Var.Q(b3))) {
                    re4Var.W0 = Q;
                    jf4 jf4Var = re4Var.e1;
                    ((ArrayList) jf4Var.d).remove(re4Var);
                    jf4Var.a(re4Var);
                    jf4Var.b(false);
                    StringBuilder p = js8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) re4Var.e1.d).indexOf(re4Var));
                    p.append(" account=");
                    k10.q(hf4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((w29) ((hh3) obj2).c).h(b3, (Serializable) obj);
                break;
            case 2:
                xt3 xt3Var = (xt3) obj2;
                ((yt3) obj).n(xt3Var.a, xt3Var.b, b3);
                break;
            case 3:
                vs5 vs5Var = (vs5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                int i2 = 0;
                while (i2 < 3) {
                    int A = imageReceiver.A(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (A != 0 && (js5Var = (js5) vs5Var.k.get(A)) != null && (ws5Var = js5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = ws5Var.f;
                        if (tL_fileLocationToBeDeprecated2 != null) {
                            str = js5Var.g;
                            document = null;
                            l6aVar = null;
                            q6dVar = null;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                        } else {
                            TLRPC.Document document2 = ws5Var.i;
                            if (document2 != null) {
                                l6aVar = null;
                                q6dVar = null;
                                tL_fileLocationToBeDeprecated = null;
                                str = 0;
                                document = document2;
                            } else {
                                l6a l6aVar2 = ws5Var.h;
                                if (l6aVar2 != null) {
                                    document = null;
                                    q6dVar = null;
                                    tL_fileLocationToBeDeprecated = null;
                                    str = 0;
                                    l6aVar = l6aVar2;
                                } else {
                                    q6d q6dVar2 = ws5Var.v;
                                    if (q6dVar2 != null) {
                                        q6dVar = q6dVar2;
                                        document = null;
                                        l6aVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        document = null;
                                        l6aVar = null;
                                        q6dVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    }
                                    str = tL_fileLocationToBeDeprecated;
                                }
                            }
                        }
                        hf4.H(js5Var.o).i(this.b, document, l6aVar, q6dVar, tL_fileLocationToBeDeprecated, str);
                    }
                    i2++;
                }
                break;
            case 4:
                vs5 vs5Var2 = (vs5) obj2;
                ms5 ms5Var = (ms5) obj;
                LinkedList linkedList = vs5Var2.B;
                HashMap hashMap = vs5Var2.C;
                if (ms5Var != null) {
                    File file = ms5Var.b;
                    vs5Var2.E--;
                    int i3 = ms5Var.h;
                    String str4 = ms5Var.a;
                    if (b3 == 1) {
                        if (ms5Var.f) {
                            ms5 ms5Var2 = new ms5(vs5Var2, ms5Var.a, file, ms5Var.c, ms5Var.h);
                            vs5Var2 = vs5Var2;
                            ui5 ui5Var = new ui5(vs5Var2, ms5Var2, (byte) 10);
                            vs5Var2.D.put(str4, ui5Var);
                            bm.g3(ui5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            dv7.f(i3).k(dv7.U1, str4, 0);
                        }
                    } else if (b3 == 2) {
                        hashMap.remove(str4);
                        File file2 = new File(hf4.A(4), Utilities.a(str4) + "." + ms5Var.c);
                        dv7.f(i3).k(dv7.T1, str4, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (vs5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((ms5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    vs5Var2.E++;
                }
            case 5:
                ej6 ej6Var = (ej6) obj2;
                dj6 dj6Var = (dj6) obj;
                try {
                    if (b3 == 2) {
                        ej6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b3 == 1) {
                        if (dj6Var != null) {
                            ej6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + dj6Var.a).stepThis().dispose();
                        }
                    } else if (dj6Var != null) {
                        SQLitePreparedStatement executeFast = ej6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dj6Var.h.k.getObjectSize());
                        dj6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, dj6Var.a);
                        executeFast.bindInteger(2, dj6Var.b);
                        executeFast.bindInteger(3, dj6Var.c);
                        executeFast.bindInteger(4, dj6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, dj6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 6:
                dy6 dy6Var = (dy6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b3 == 0) {
                    i = 3;
                } else if (b3 == 1) {
                    i = 4;
                } else if (b3 == 5) {
                    i = 7;
                }
                try {
                    dy6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 7:
                dy6 dy6Var2 = (dy6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    dy6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b3)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = dy6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b3);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    mf4.g(e3, true);
                }
                dy6Var2.I0[b3] = false;
                break;
            case 8:
                dy6 dy6Var3 = (dy6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                dy6Var3.U.l(stickerSet.id);
                dy6Var3.d1(this.b, false, true, false, new bx6(dy6Var3, stickerSet, b2));
                break;
            case 9:
                Pair pair = (Pair) obj;
                ((x57) obj2).b.i.n(((Integer) pair.first).intValue(), (n57) pair.second, b3);
                break;
            case 10:
                xi7 xi7Var = (xi7) obj2;
                oq2 oq2Var = (oq2) obj;
                if (oq2Var != null) {
                    oq2Var.a(Integer.valueOf(b3), null);
                }
                xi7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                ml7 ml7Var = (ml7) obj2;
                ml7Var.g1((TLRPC.messages_Dialogs) obj, b3);
                try {
                    ml7Var.a.b(new jj7(ml7Var, (byte) 25));
                    break;
                } catch (Exception e4) {
                    ml7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList = (ArrayList) obj;
                ws3 downloadController = ((ml7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b3 == 1 ? downloadController.b : b3 == 2 ? downloadController.c : b3 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        xs3 xs3Var = (xs3) arrayList.get(i4);
                        TLObject tLObject = xs3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = hf4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = hf4.x(((TLRPC.Photo) tLObject).sizes, bm.a1(false), false, null, false);
                            photoSize = x;
                            str2 = hf4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = xs3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().X(ws5.i(photoSize, (TLRPC.Photo) tLObject2), xs3Var.f, null, 0, xs3Var.d ? 2 : xs3Var.e ? 1 : 0);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().Z((TLRPC.Document) tLObject2, xs3Var.f, 0, xs3Var.d ? 2 : 0);
                            }
                            arrayList2.add(xs3Var);
                            hashMap2.put(str2, xs3Var);
                            downloadController.h.put(new Pair(Long.valueOf(xs3Var.c), Integer.valueOf(xs3Var.b)), xs3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((w88) obj2).x1((l6a) obj, b3);
                break;
            default:
                vl0 vl0Var = (vl0) obj;
                fu9 fu9Var = ((au9) obj2).a;
                if (fu9Var.E != null) {
                    fu9.c(vl0Var.b, "");
                    ((tp9) fu9Var.E).c(vl0Var, b3);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cf4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
