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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fj4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int Q;
        dy5 dy5Var;
        qy5 qy5Var;
        TLRPC.Document document;
        dfa dfaVar;
        vid vidVar;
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
                kj4 kj4Var = (kj4) obj2;
                String str3 = (String) obj;
                ui4 ui4Var = (ui4) kj4Var.w.get(str3);
                if (ui4Var != null && ui4Var.W0 != (Q = kj4Var.Q(b3))) {
                    ui4Var.W0 = Q;
                    mj4 mj4Var = ui4Var.e1;
                    ((ArrayList) mj4Var.d).remove(ui4Var);
                    mj4Var.a(ui4Var);
                    mj4Var.b(false);
                    StringBuilder p = wz8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) ui4Var.e1.d).indexOf(ui4Var));
                    p.append(" account=");
                    y40.q(kj4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((ma9) ((hk3) obj2).c).n(b3, (Serializable) obj);
                break;
            case 2:
                ax3 ax3Var = (ax3) obj2;
                ((bx3) obj).o(ax3Var.a, ax3Var.b, b3);
                break;
            case 3:
                py5 py5Var = (py5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                int i2 = 0;
                while (i2 < 3) {
                    int z = imageReceiver.z(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (z != 0 && (dy5Var = (dy5) py5Var.k.get(z)) != null && (qy5Var = dy5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = qy5Var.f;
                        if (tL_fileLocationToBeDeprecated2 != null) {
                            str = dy5Var.g;
                            document = null;
                            dfaVar = null;
                            vidVar = null;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                        } else {
                            TLRPC.Document document2 = qy5Var.i;
                            if (document2 != null) {
                                dfaVar = null;
                                vidVar = null;
                                tL_fileLocationToBeDeprecated = null;
                                str = 0;
                                document = document2;
                            } else {
                                dfa dfaVar2 = qy5Var.h;
                                if (dfaVar2 != null) {
                                    document = null;
                                    vidVar = null;
                                    tL_fileLocationToBeDeprecated = null;
                                    str = 0;
                                    dfaVar = dfaVar2;
                                } else {
                                    vid vidVar2 = qy5Var.v;
                                    if (vidVar2 != null) {
                                        vidVar = vidVar2;
                                        document = null;
                                        dfaVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        document = null;
                                        dfaVar = null;
                                        vidVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    }
                                    str = tL_fileLocationToBeDeprecated;
                                }
                            }
                        }
                        kj4.H(dy5Var.o).i(this.b, document, dfaVar, vidVar, tL_fileLocationToBeDeprecated, str);
                    }
                    i2++;
                }
                break;
            case 4:
                py5 py5Var2 = (py5) obj2;
                gy5 gy5Var = (gy5) obj;
                LinkedList linkedList = py5Var2.B;
                HashMap hashMap = py5Var2.C;
                if (gy5Var != null) {
                    File file = gy5Var.b;
                    py5Var2.E--;
                    int i3 = gy5Var.h;
                    String str4 = gy5Var.a;
                    if (b3 == 1) {
                        if (gy5Var.f) {
                            gy5 gy5Var2 = new gy5(py5Var2, gy5Var.a, file, gy5Var.c, gy5Var.h);
                            py5Var2 = py5Var2;
                            dg5 dg5Var = new dg5(py5Var2, gy5Var2, (byte) 16);
                            py5Var2.D.put(str4, dg5Var);
                            cm.g3(dg5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            v18.f(i3).k(v18.U1, str4, 0);
                        }
                    } else if (b3 == 2) {
                        hashMap.remove(str4);
                        File file2 = new File(kj4.A(4), Utilities.a(str4) + "." + gy5Var.c);
                        v18.f(i3).k(v18.T1, str4, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (py5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((gy5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    py5Var2.E++;
                }
            case 5:
                jp6 jp6Var = (jp6) obj2;
                ip6 ip6Var = (ip6) obj;
                try {
                    if (b3 == 2) {
                        jp6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b3 == 1) {
                        if (ip6Var != null) {
                            jp6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + ip6Var.a).stepThis().dispose();
                        }
                    } else if (ip6Var != null) {
                        SQLitePreparedStatement executeFast = jp6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ip6Var.h.k.getObjectSize());
                        ip6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, ip6Var.a);
                        executeFast.bindInteger(2, ip6Var.b);
                        executeFast.bindInteger(3, ip6Var.c);
                        executeFast.bindInteger(4, ip6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, ip6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 6:
                l47 l47Var = (l47) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b3 == 0) {
                    i = 3;
                } else if (b3 == 1) {
                    i = 4;
                } else if (b3 == 5) {
                    i = 7;
                }
                try {
                    l47Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 7:
                l47 l47Var2 = (l47) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    l47Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b3)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = l47Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b3);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    pj4.g(e3, true);
                }
                l47Var2.L0[b3] = false;
                break;
            case 8:
                l47 l47Var3 = (l47) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                l47Var3.X.l(stickerSet.id);
                l47Var3.d1(this.b, false, true, false, new i37(l47Var3, stickerSet, b2));
                break;
            case 9:
                Pair pair = (Pair) obj;
                ((cc7) obj2).b.i.o(((Integer) pair.first).intValue(), (sb7) pair.second, b3);
                break;
            case 10:
                ep7 ep7Var = (ep7) obj2;
                es2 es2Var = (es2) obj;
                if (es2Var != null) {
                    es2Var.a(Integer.valueOf(b3), null);
                }
                ep7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                sr7 sr7Var = (sr7) obj2;
                sr7Var.i1((TLRPC.messages_Dialogs) obj, b3);
                try {
                    sr7Var.a.b(new qp7(sr7Var, (byte) 26));
                    break;
                } catch (Exception e4) {
                    sr7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList = (ArrayList) obj;
                bw3 downloadController = ((sr7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b3 == 1 ? downloadController.b : b3 == 2 ? downloadController.c : b3 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        cw3 cw3Var = (cw3) arrayList.get(i4);
                        TLObject tLObject = cw3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = kj4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = kj4.x(((TLRPC.Photo) tLObject).sizes, cm.a1(false), false, null, false);
                            photoSize = x;
                            str2 = kj4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = cw3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().X(qy5.i(photoSize, (TLRPC.Photo) tLObject2), cw3Var.f, null, 0, cw3Var.d ? 2 : cw3Var.e ? 1 : 0);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().Z((TLRPC.Document) tLObject2, cw3Var.f, 0, cw3Var.d ? 2 : 0);
                            }
                            arrayList2.add(cw3Var);
                            hashMap2.put(str2, cw3Var);
                            downloadController.h.put(new Pair(Long.valueOf(cw3Var.c), Integer.valueOf(cw3Var.b)), cw3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((lg8) obj2).F1((dfa) obj, b3);
                break;
            default:
                mm0 mm0Var = (mm0) obj;
                g2a g2aVar = ((b2a) obj2).a;
                if (g2aVar.H != null) {
                    g2a.c(mm0Var.b, "");
                    ((tx9) g2aVar.H).c(mm0Var, b3);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fj4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
