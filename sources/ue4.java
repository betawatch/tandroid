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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ue4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ue4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [ze4] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7, types: [h5a] */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r17v5, types: [q5d] */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int Q;
        yq5 yq5Var;
        lr5 lr5Var;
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
        byte b2 = 7;
        byte b3 = 1;
        byte b4 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ze4 ze4Var = (ze4) obj2;
                String str2 = (String) obj;
                je4 je4Var = (je4) ze4Var.w.get(str2);
                if (je4Var != null && je4Var.W0 != (Q = ze4Var.Q(b4))) {
                    je4Var.W0 = Q;
                    bf4 bf4Var = je4Var.e1;
                    ((ArrayList) bf4Var.d).remove(je4Var);
                    bf4Var.a(je4Var);
                    bf4Var.b(false);
                    StringBuilder p = xq8.p("update priority ", str2, " position in queue ");
                    p.append(((ArrayList) je4Var.e1.d).indexOf(je4Var));
                    p.append(" account=");
                    a10.q(ze4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((e19) ((wg3) obj2).c).f(b4, (Serializable) obj);
                break;
            case 2:
                pt3 pt3Var = (pt3) obj2;
                ((qt3) obj).n(pt3Var.a, pt3Var.b, b4);
                break;
            case 3:
                kr5 kr5Var = (kr5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                int i = 0;
                while (i < 3) {
                    int A = imageReceiver.A(i == 0 ? 1 : i == 1 ? 0 : 3);
                    if (A != 0 && (yq5Var = (yq5) kr5Var.k.get(A)) != null && (lr5Var = yq5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = lr5Var.f;
                        if (tL_fileLocationToBeDeprecated3 != null) {
                            r19 = yq5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated3;
                            document = null;
                            r16 = null;
                            r17 = 0;
                        } else {
                            TLRPC.Document document2 = lr5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r16 = null;
                            } else {
                                h5a h5aVar = lr5Var.h;
                                if (h5aVar != null) {
                                    r16 = h5aVar;
                                    document = null;
                                    tL_fileLocationToBeDeprecated2 = null;
                                    tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                                    tLObject = tL_fileLocationToBeDeprecated2;
                                    r19 = tL_fileLocationToBeDeprecated;
                                    r17 = tLObject;
                                } else {
                                    TLObject tLObject2 = lr5Var.v;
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
                        ze4.H(yq5Var.o).i(this.b, document, r16, r17, tL_fileLocationToBeDeprecated, r19);
                    }
                    i++;
                }
                break;
            case 4:
                kr5 kr5Var2 = (kr5) obj2;
                br5 br5Var = (br5) obj;
                LinkedList linkedList = kr5Var2.B;
                HashMap hashMap = kr5Var2.C;
                if (br5Var != null) {
                    File file = br5Var.b;
                    kr5Var2.E--;
                    int i2 = br5Var.h;
                    String str3 = br5Var.a;
                    if (b4 == 1) {
                        if (br5Var.f) {
                            br5 br5Var2 = new br5(kr5Var2, br5Var.a, file, br5Var.c, br5Var.h);
                            kr5Var2 = kr5Var2;
                            oh5 oh5Var = new oh5(kr5Var2, br5Var2, b2);
                            kr5Var2.D.put(str3, oh5Var);
                            pl.f3(oh5Var, 1000L);
                        } else {
                            hashMap.remove(str3);
                            rt7.f(i2).k(rt7.U1, str3, 0);
                        }
                    } else if (b4 == 2) {
                        hashMap.remove(str3);
                        File file2 = new File(ze4.A(4), Utilities.a(str3) + "." + br5Var.c);
                        rt7.f(i2).k(rt7.T1, str3, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (kr5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((br5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    kr5Var2.E++;
                }
            case 5:
                uh6 uh6Var = (uh6) obj2;
                th6 th6Var = (th6) obj;
                try {
                    if (b4 == 2) {
                        uh6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b4 == 1) {
                        if (th6Var != null) {
                            uh6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + th6Var.a).stepThis().dispose();
                        }
                    } else if (th6Var != null) {
                        SQLitePreparedStatement executeFast = uh6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(th6Var.h.k.getObjectSize());
                        th6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, th6Var.a);
                        executeFast.bindInteger(2, th6Var.b);
                        executeFast.bindInteger(3, th6Var.c);
                        executeFast.bindInteger(4, th6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, th6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 6:
                sw6 sw6Var = (sw6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b4 == 0) {
                    b2 = 3;
                } else if (b4 == 1) {
                    b2 = 4;
                } else if (b4 != 5) {
                    b2 = 5;
                }
                try {
                    sw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + ((int) b2)).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 7:
                sw6 sw6Var2 = (sw6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    sw6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b4)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = sw6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b4);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    ef4.g(e3, true);
                }
                sw6Var2.I0[b4] = false;
                break;
            case 8:
                sw6 sw6Var3 = (sw6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                sw6Var3.U.l(stickerSet.id);
                sw6Var3.d1(this.b, false, true, false, new qv6(sw6Var3, stickerSet, b3));
                break;
            case 9:
                Pair pair = (Pair) obj;
                ((n47) obj2).b.i.n(((Integer) pair.first).intValue(), (d47) pair.second, b4);
                break;
            case 10:
                kh7 kh7Var = (kh7) obj2;
                fq2 fq2Var = (fq2) obj;
                if (fq2Var != null) {
                    fq2Var.a(Integer.valueOf(b4), null);
                }
                kh7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                ak7 ak7Var = (ak7) obj2;
                ak7Var.g1((TLRPC.messages_Dialogs) obj, b4);
                try {
                    ak7Var.a.b(new xh7(ak7Var, (byte) 25));
                    break;
                } catch (Exception e4) {
                    ak7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList = (ArrayList) obj;
                os3 downloadController = ((ak7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b4 == 1 ? downloadController.b : b4 == 2 ? downloadController.c : b4 == 4 ? downloadController.e : downloadController.d;
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        ps3 ps3Var = (ps3) arrayList.get(i3);
                        TLObject tLObject3 = ps3Var.a;
                        if (tLObject3 instanceof TLRPC.Document) {
                            str = ze4.s(null, (TLRPC.Document) tLObject3);
                            photoSize = null;
                        } else if (tLObject3 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = ze4.x(((TLRPC.Photo) tLObject3).sizes, pl.Z0(false), false, null, false);
                            photoSize = x;
                            str = ze4.s(null, x);
                        } else {
                            str = null;
                            photoSize = null;
                        }
                        if (str != null && !hashMap2.containsKey(str)) {
                            TLObject tLObject4 = ps3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().X(lr5.i(photoSize, (TLRPC.Photo) tLObject4), ps3Var.f, null, 0, ps3Var.d ? 2 : ps3Var.e ? 1 : 0);
                            } else if (tLObject4 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().Z((TLRPC.Document) tLObject4, ps3Var.f, 0, ps3Var.d ? 2 : 0);
                            }
                            arrayList2.add(ps3Var);
                            hashMap2.put(str, ps3Var);
                            downloadController.h.put(new Pair(Long.valueOf(ps3Var.c), Integer.valueOf(ps3Var.b)), ps3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((k78) obj2).x1((h5a) obj, b4);
                break;
            default:
                kl0 kl0Var = (kl0) obj;
                zs9 zs9Var = ((us9) obj2).a;
                if (zs9Var.E != null) {
                    zs9.c(kl0Var.b, "");
                    ((no9) zs9Var.E).c(kl0Var, b4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ue4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
