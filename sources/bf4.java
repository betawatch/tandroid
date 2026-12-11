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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class bf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bf4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int Q;
        is5 is5Var;
        vs5 vs5Var;
        TLRPC.Document document;
        d6a d6aVar;
        g6d g6dVar;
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
                gf4 gf4Var = (gf4) obj2;
                String str3 = (String) obj;
                qe4 qe4Var = (qe4) gf4Var.w.get(str3);
                if (qe4Var != null && qe4Var.W0 != (Q = gf4Var.Q(b3))) {
                    qe4Var.W0 = Q;
                    if4 if4Var = qe4Var.e1;
                    ((ArrayList) if4Var.d).remove(qe4Var);
                    if4Var.a(qe4Var);
                    if4Var.b(false);
                    StringBuilder p = zr8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) qe4Var.e1.d).indexOf(qe4Var));
                    p.append(" account=");
                    j10.q(gf4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((l29) ((gh3) obj2).c).h(b3, (Serializable) obj);
                break;
            case 2:
                vt3 vt3Var = (vt3) obj2;
                ((wt3) obj).n(vt3Var.a, vt3Var.b, b3);
                break;
            case 3:
                us5 us5Var = (us5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                int i2 = 0;
                while (i2 < 3) {
                    int A = imageReceiver.A(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (A != 0 && (is5Var = (is5) us5Var.k.get(A)) != null && (vs5Var = is5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = vs5Var.f;
                        if (tL_fileLocationToBeDeprecated2 != null) {
                            str = is5Var.g;
                            document = null;
                            d6aVar = null;
                            g6dVar = null;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                        } else {
                            TLRPC.Document document2 = vs5Var.i;
                            if (document2 != null) {
                                d6aVar = null;
                                g6dVar = null;
                                tL_fileLocationToBeDeprecated = null;
                                str = 0;
                                document = document2;
                            } else {
                                d6a d6aVar2 = vs5Var.h;
                                if (d6aVar2 != null) {
                                    document = null;
                                    g6dVar = null;
                                    tL_fileLocationToBeDeprecated = null;
                                    str = 0;
                                    d6aVar = d6aVar2;
                                } else {
                                    g6d g6dVar2 = vs5Var.v;
                                    if (g6dVar2 != null) {
                                        g6dVar = g6dVar2;
                                        document = null;
                                        d6aVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        document = null;
                                        d6aVar = null;
                                        g6dVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    }
                                    str = tL_fileLocationToBeDeprecated;
                                }
                            }
                        }
                        gf4.H(is5Var.o).i(this.b, document, d6aVar, g6dVar, tL_fileLocationToBeDeprecated, str);
                    }
                    i2++;
                }
                break;
            case 4:
                us5 us5Var2 = (us5) obj2;
                ls5 ls5Var = (ls5) obj;
                LinkedList linkedList = us5Var2.B;
                HashMap hashMap = us5Var2.C;
                if (ls5Var != null) {
                    File file = ls5Var.b;
                    us5Var2.E--;
                    int i3 = ls5Var.h;
                    String str4 = ls5Var.a;
                    if (b3 == 1) {
                        if (ls5Var.f) {
                            ls5 ls5Var2 = new ls5(us5Var2, ls5Var.a, file, ls5Var.c, ls5Var.h);
                            us5Var2 = us5Var2;
                            ti5 ti5Var = new ti5(us5Var2, ls5Var2, (byte) 10);
                            us5Var2.D.put(str4, ti5Var);
                            am.g3(ti5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            ru7.f(i3).k(ru7.U1, str4, 0);
                        }
                    } else if (b3 == 2) {
                        hashMap.remove(str4);
                        File file2 = new File(gf4.A(4), Utilities.a(str4) + "." + ls5Var.c);
                        ru7.f(i3).k(ru7.T1, str4, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (us5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((ls5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    us5Var2.E++;
                }
            case 5:
                dj6 dj6Var = (dj6) obj2;
                cj6 cj6Var = (cj6) obj;
                try {
                    if (b3 == 2) {
                        dj6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b3 == 1) {
                        if (cj6Var != null) {
                            dj6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + cj6Var.a).stepThis().dispose();
                        }
                    } else if (cj6Var != null) {
                        SQLitePreparedStatement executeFast = dj6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(cj6Var.h.k.getObjectSize());
                        cj6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, cj6Var.a);
                        executeFast.bindInteger(2, cj6Var.b);
                        executeFast.bindInteger(3, cj6Var.c);
                        executeFast.bindInteger(4, cj6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, cj6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 6:
                rx6 rx6Var = (rx6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b3 == 0) {
                    i = 3;
                } else if (b3 == 1) {
                    i = 4;
                } else if (b3 == 5) {
                    i = 7;
                }
                try {
                    rx6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 7:
                rx6 rx6Var2 = (rx6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    rx6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b3)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = rx6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b3);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    lf4.g(e3, true);
                }
                rx6Var2.I0[b3] = false;
                break;
            case 8:
                rx6 rx6Var3 = (rx6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                rx6Var3.U.l(stickerSet.id);
                rx6Var3.d1(this.b, false, true, false, new pw6(rx6Var3, stickerSet, b2));
                break;
            case 9:
                Pair pair = (Pair) obj;
                ((l57) obj2).b.i.n(((Integer) pair.first).intValue(), (b57) pair.second, b3);
                break;
            case 10:
                li7 li7Var = (li7) obj2;
                nq2 nq2Var = (nq2) obj;
                if (nq2Var != null) {
                    nq2Var.a(Integer.valueOf(b3), null);
                }
                li7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                zk7 zk7Var = (zk7) obj2;
                zk7Var.g1((TLRPC.messages_Dialogs) obj, b3);
                try {
                    zk7Var.a.b(new xi7(zk7Var, (byte) 25));
                    break;
                } catch (Exception e4) {
                    zk7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList = (ArrayList) obj;
                us3 downloadController = ((zk7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b3 == 1 ? downloadController.b : b3 == 2 ? downloadController.c : b3 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        vs3 vs3Var = (vs3) arrayList.get(i4);
                        TLObject tLObject = vs3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = gf4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = gf4.x(((TLRPC.Photo) tLObject).sizes, am.a1(false), false, null, false);
                            photoSize = x;
                            str2 = gf4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = vs3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().X(vs5.i(photoSize, (TLRPC.Photo) tLObject2), vs3Var.f, null, 0, vs3Var.d ? 2 : vs3Var.e ? 1 : 0);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().Z((TLRPC.Document) tLObject2, vs3Var.f, 0, vs3Var.d ? 2 : 0);
                            }
                            arrayList2.add(vs3Var);
                            hashMap2.put(str2, vs3Var);
                            downloadController.h.put(new Pair(Long.valueOf(vs3Var.c), Integer.valueOf(vs3Var.b)), vs3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((m88) obj2).y1((d6a) obj, b3);
                break;
            default:
                wl0 wl0Var = (wl0) obj;
                xt9 xt9Var = ((st9) obj2).a;
                if (xt9Var.E != null) {
                    xt9.c(wl0Var.b, "");
                    ((lp9) xt9Var.E).c(wl0Var, b3);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bf4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
