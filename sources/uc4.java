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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class uc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uc4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [zc4] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7, types: [g2a] */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r17v5, types: [y1d] */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int P;
        zo5 zo5Var;
        mp5 mp5Var;
        TLRPC.Document document;
        ?? r16;
        TLObject tLObject;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2;
        ?? r19;
        ?? r17;
        String str;
        TLRPC.PhotoSize photoSize;
        byte b = this.a;
        byte b2 = 6;
        int i = 5;
        byte b3 = 1;
        byte b4 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                zc4 zc4Var = (zc4) obj2;
                String str2 = (String) obj;
                jc4 jc4Var = (jc4) zc4Var.w.get(str2);
                if (jc4Var != null && jc4Var.W0 != (P = zc4Var.P(b4))) {
                    jc4Var.W0 = P;
                    bd4 bd4Var = jc4Var.e1;
                    ((ArrayList) bd4Var.d).remove(jc4Var);
                    bd4Var.a(jc4Var);
                    bd4Var.b(false);
                    StringBuilder p = tn8.p("update priority ", str2, " position in queue ");
                    p.append(((ArrayList) jc4Var.e1.d).indexOf(jc4Var));
                    p.append(" account=");
                    b00.q(zc4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((by8) ((kf3) obj2).c).f(b4, (Serializable) obj);
                break;
            case 2:
                zr3 zr3Var = (zr3) obj2;
                ((as3) obj).n(zr3Var.a, zr3Var.b, b4);
                break;
            case 3:
                lp5 lp5Var = (lp5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                int i2 = 0;
                while (i2 < 3) {
                    int A = imageReceiver.A(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (A != 0 && (zo5Var = (zo5) lp5Var.k.get(A)) != null && (mp5Var = zo5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = mp5Var.f;
                        if (tL_fileLocationToBeDeprecated3 != null) {
                            r19 = zo5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated3;
                            document = null;
                            r16 = null;
                            r17 = 0;
                        } else {
                            TLRPC.Document document2 = mp5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r16 = null;
                            } else {
                                g2a g2aVar = mp5Var.h;
                                if (g2aVar != null) {
                                    r16 = g2aVar;
                                    document = null;
                                    tL_fileLocationToBeDeprecated2 = null;
                                    tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                                    tLObject = tL_fileLocationToBeDeprecated2;
                                    r19 = tL_fileLocationToBeDeprecated;
                                    r17 = tLObject;
                                } else {
                                    TLObject tLObject2 = mp5Var.v;
                                    if (tLObject2 != null) {
                                        tLObject = tLObject2;
                                        document = null;
                                        r16 = null;
                                        tL_fileLocationToBeDeprecated = null;
                                        r19 = tL_fileLocationToBeDeprecated;
                                        r17 = tLObject;
                                    } else {
                                        document = null;
                                        r16 = null;
                                    }
                                }
                            }
                            tL_fileLocationToBeDeprecated2 = r16;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                            tLObject = tL_fileLocationToBeDeprecated2;
                            r19 = tL_fileLocationToBeDeprecated;
                            r17 = tLObject;
                        }
                        zc4.H(zo5Var.o).i(this.b, document, r16, r17, tL_fileLocationToBeDeprecated, r19);
                    }
                    i2++;
                }
                break;
            case 4:
                lp5 lp5Var2 = (lp5) obj2;
                cp5 cp5Var = (cp5) obj;
                LinkedList linkedList = lp5Var2.B;
                HashMap hashMap = lp5Var2.C;
                if (cp5Var != null) {
                    File file = cp5Var.b;
                    lp5Var2.E--;
                    int i3 = cp5Var.h;
                    String str3 = cp5Var.a;
                    if (b4 == 1) {
                        if (cp5Var.f) {
                            cp5 cp5Var2 = new cp5(lp5Var2, cp5Var.a, file, cp5Var.c, cp5Var.h);
                            lp5Var2 = lp5Var2;
                            qi5 qi5Var = new qi5(lp5Var2, cp5Var2, b2);
                            lp5Var2.D.put(str3, qi5Var);
                            hl.e3(qi5Var, 1000L);
                        } else {
                            hashMap.remove(str3);
                            lq7.f(i3).k(lq7.S1, str3, 0);
                        }
                    } else if (b4 == 2) {
                        hashMap.remove(str3);
                        File file2 = new File(zc4.A(4), Utilities.a(str3) + "." + cp5Var.c);
                        lq7.f(i3).k(lq7.R1, str3, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (lp5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((cp5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    lp5Var2.E++;
                }
            case 5:
                rf6 rf6Var = (rf6) obj2;
                qf6 qf6Var = (qf6) obj;
                try {
                    if (b4 == 2) {
                        rf6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b4 == 1) {
                        if (qf6Var != null) {
                            rf6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + qf6Var.a).stepThis().dispose();
                        }
                    } else if (qf6Var != null) {
                        SQLitePreparedStatement executeFast = rf6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(qf6Var.h.k.getObjectSize());
                        qf6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, qf6Var.a);
                        executeFast.bindInteger(2, qf6Var.b);
                        executeFast.bindInteger(3, qf6Var.c);
                        executeFast.bindInteger(4, qf6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, qf6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 6:
                qu6 qu6Var = (qu6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b4 == 0) {
                    i = 3;
                } else if (b4 == 1) {
                    i = 4;
                } else if (b4 == 5) {
                    i = 7;
                }
                try {
                    qu6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 7:
                qu6 qu6Var2 = (qu6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    qu6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b4)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = qu6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b4);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    ed4.g(e3, true);
                }
                qu6Var2.I0[b4] = false;
                break;
            case 8:
                qu6 qu6Var3 = (qu6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                qu6Var3.U.l(stickerSet.id);
                qu6Var3.d1(this.b, false, true, false, new ot6(qu6Var3, stickerSet, b3));
                break;
            case 9:
                Pair pair = (Pair) obj;
                ((k27) obj2).b.i.n(((Integer) pair.first).intValue(), (a27) pair.second, b4);
                break;
            case 10:
                ef7 ef7Var = (ef7) obj2;
                yo2 yo2Var = (yo2) obj;
                if (yo2Var != null) {
                    yo2Var.a(Integer.valueOf(b4), null);
                }
                ef7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                uh7 uh7Var = (uh7) obj2;
                uh7Var.f1((TLRPC.messages_Dialogs) obj, b4);
                try {
                    uh7Var.a.c(new rf7(uh7Var, (byte) 24));
                    break;
                } catch (Exception e4) {
                    uh7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList = (ArrayList) obj;
                yq3 downloadController = ((uh7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b4 == 1 ? downloadController.b : b4 == 2 ? downloadController.c : b4 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        zq3 zq3Var = (zq3) arrayList.get(i4);
                        TLObject tLObject3 = zq3Var.a;
                        if (tLObject3 instanceof TLRPC.Document) {
                            str = zc4.s(null, (TLRPC.Document) tLObject3);
                            photoSize = null;
                        } else if (tLObject3 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = zc4.x(((TLRPC.Photo) tLObject3).sizes, hl.Z0(false), false, null, false);
                            photoSize = x;
                            str = zc4.s(null, x);
                        } else {
                            str = null;
                            photoSize = null;
                        }
                        if (str != null && !hashMap2.containsKey(str)) {
                            TLObject tLObject4 = zq3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().W(mp5.i(photoSize, (TLRPC.Photo) tLObject4), zq3Var.f, null, 0, zq3Var.d ? 2 : zq3Var.e ? 1 : 0);
                            } else if (tLObject4 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().Y((TLRPC.Document) tLObject4, zq3Var.f, 0, zq3Var.d ? 2 : 0);
                            }
                            arrayList2.add(zq3Var);
                            hashMap2.put(str, zq3Var);
                            downloadController.h.put(new Pair(Long.valueOf(zq3Var.c), Integer.valueOf(zq3Var.b)), zq3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((g48) obj2).w1((g2a) obj, b4);
                break;
            default:
                mk0 mk0Var = (mk0) obj;
                aq9 aq9Var = ((vp9) obj2).a;
                if (aq9Var.E != null) {
                    aq9.c(mk0Var.b, "");
                    ((ol9) aq9Var.E).c(mk0Var, b4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uc4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
