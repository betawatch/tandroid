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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class le4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ le4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int Q;
        qq5 qq5Var;
        dr5 dr5Var;
        TLRPC.Document document;
        z3a z3aVar;
        b4d b4dVar;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        String str;
        String str2;
        TLRPC.PhotoSize photoSize;
        byte b = this.a;
        byte b2 = 5;
        byte b3 = 1;
        byte b4 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                qe4 qe4Var = (qe4) obj2;
                String str3 = (String) obj;
                ae4 ae4Var = (ae4) qe4Var.w.get(str3);
                if (ae4Var != null && ae4Var.W0 != (Q = qe4Var.Q(b4))) {
                    ae4Var.W0 = Q;
                    se4 se4Var = ae4Var.e1;
                    ((ArrayList) se4Var.d).remove(ae4Var);
                    se4Var.a(ae4Var);
                    se4Var.b(false);
                    StringBuilder p = op8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) ae4Var.e1.d).indexOf(ae4Var));
                    p.append(" account=");
                    z00.q(qe4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((wz8) ((wg3) obj2).c).i(b4, (Serializable) obj);
                break;
            case 2:
                nt3 nt3Var = (nt3) obj2;
                ((ot3) obj).n(nt3Var.a, nt3Var.b, b4);
                break;
            case 3:
                cr5 cr5Var = (cr5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                int i = 0;
                while (i < 3) {
                    int A = imageReceiver.A(i == 0 ? 1 : i == 1 ? 0 : 3);
                    if (A != 0 && (qq5Var = (qq5) cr5Var.k.get(A)) != null && (dr5Var = qq5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = dr5Var.f;
                        if (tL_fileLocationToBeDeprecated2 != null) {
                            str = qq5Var.g;
                            document = null;
                            z3aVar = null;
                            b4dVar = null;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                        } else {
                            TLRPC.Document document2 = dr5Var.i;
                            if (document2 != null) {
                                z3aVar = null;
                                b4dVar = null;
                                tL_fileLocationToBeDeprecated = null;
                                str = 0;
                                document = document2;
                            } else {
                                z3a z3aVar2 = dr5Var.h;
                                if (z3aVar2 != null) {
                                    document = null;
                                    b4dVar = null;
                                    tL_fileLocationToBeDeprecated = null;
                                    str = 0;
                                    z3aVar = z3aVar2;
                                } else {
                                    b4d b4dVar2 = dr5Var.v;
                                    if (b4dVar2 != null) {
                                        b4dVar = b4dVar2;
                                        document = null;
                                        z3aVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        document = null;
                                        z3aVar = null;
                                        b4dVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    }
                                    str = tL_fileLocationToBeDeprecated;
                                }
                            }
                        }
                        qe4.H(qq5Var.o).i(this.b, document, z3aVar, b4dVar, tL_fileLocationToBeDeprecated, str);
                    }
                    i++;
                }
                break;
            case 4:
                cr5 cr5Var2 = (cr5) obj2;
                tq5 tq5Var = (tq5) obj;
                LinkedList linkedList = cr5Var2.B;
                HashMap hashMap = cr5Var2.C;
                if (tq5Var != null) {
                    File file = tq5Var.b;
                    cr5Var2.E--;
                    int i2 = tq5Var.h;
                    String str4 = tq5Var.a;
                    if (b4 == 1) {
                        if (tq5Var.f) {
                            tq5 tq5Var2 = new tq5(cr5Var2, tq5Var.a, file, tq5Var.c, tq5Var.h);
                            cr5Var2 = cr5Var2;
                            ok5 ok5Var = new ok5(cr5Var2, tq5Var2, b2);
                            cr5Var2.D.put(str4, ok5Var);
                            ol.e3(ok5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            es7.f(i2).k(es7.S1, str4, 0);
                        }
                    } else if (b4 == 2) {
                        hashMap.remove(str4);
                        File file2 = new File(qe4.A(4), Utilities.a(str4) + "." + tq5Var.c);
                        es7.f(i2).k(es7.R1, str4, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (cr5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((tq5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    cr5Var2.E++;
                }
            case 5:
                jh6 jh6Var = (jh6) obj2;
                ih6 ih6Var = (ih6) obj;
                try {
                    if (b4 == 2) {
                        jh6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b4 == 1) {
                        if (ih6Var != null) {
                            jh6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + ih6Var.a).stepThis().dispose();
                        }
                    } else if (ih6Var != null) {
                        SQLitePreparedStatement executeFast = jh6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ih6Var.h.k.getObjectSize());
                        ih6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, ih6Var.a);
                        executeFast.bindInteger(2, ih6Var.b);
                        executeFast.bindInteger(3, ih6Var.c);
                        executeFast.bindInteger(4, ih6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, ih6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 6:
                hw6 hw6Var = (hw6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b4 == 0) {
                    b2 = 3;
                } else if (b4 == 1) {
                    b2 = 4;
                } else if (b4 == 5) {
                    b2 = 7;
                }
                try {
                    hw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + ((int) b2)).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 7:
                hw6 hw6Var2 = (hw6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    hw6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b4)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = hw6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b4);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    ve4.g(e3, true);
                }
                hw6Var2.I0[b4] = false;
                break;
            case 8:
                hw6 hw6Var3 = (hw6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                hw6Var3.U.l(stickerSet.id);
                hw6Var3.d1(this.b, false, true, false, new fv6(hw6Var3, stickerSet, b3));
                break;
            case 9:
                Pair pair = (Pair) obj;
                ((c47) obj2).b.i.n(((Integer) pair.first).intValue(), (s37) pair.second, b4);
                break;
            case 10:
                zg7 zg7Var = (zg7) obj2;
                eq2 eq2Var = (eq2) obj;
                if (eq2Var != null) {
                    eq2Var.a(Integer.valueOf(b4), null);
                }
                zg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                ArrayList arrayList = (ArrayList) obj;
                ms3 downloadController = ((pj7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b4 == 1 ? downloadController.b : b4 == 2 ? downloadController.c : b4 == 4 ? downloadController.e : downloadController.d;
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        ns3 ns3Var = (ns3) arrayList.get(i3);
                        TLObject tLObject = ns3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = qe4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = qe4.x(((TLRPC.Photo) tLObject).sizes, ol.Z0(false), false, null, false);
                            photoSize = x;
                            str2 = qe4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = ns3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().X(dr5.i(photoSize, (TLRPC.Photo) tLObject2), ns3Var.f, null, 0, ns3Var.d ? 2 : ns3Var.e ? 1 : 0);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().Z((TLRPC.Document) tLObject2, ns3Var.f, 0, ns3Var.d ? 2 : 0);
                            }
                            arrayList2.add(ns3Var);
                            hashMap2.put(str2, ns3Var);
                            downloadController.h.put(new Pair(Long.valueOf(ns3Var.c), Integer.valueOf(ns3Var.b)), ns3Var);
                        }
                    }
                    break;
                }
                break;
            case 12:
                pj7 pj7Var = (pj7) obj2;
                pj7Var.f1((TLRPC.messages_Dialogs) obj, b4);
                try {
                    pj7Var.a.c(new lh7(pj7Var, (byte) 24));
                    break;
                } catch (Exception e4) {
                    pj7Var.p(e4, true);
                    return;
                }
            case 13:
                ((b68) obj2).x1((z3a) obj, b4);
                break;
            default:
                jl0 jl0Var = (jl0) obj;
                ur9 ur9Var = ((pr9) obj2).a;
                if (ur9Var.E != null) {
                    ur9.c(jl0Var.b, "");
                    ((in9) ur9Var.E).c(jl0Var, b4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ le4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
