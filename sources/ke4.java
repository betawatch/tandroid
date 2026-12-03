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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ke4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ke4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int Q;
        pq5 pq5Var;
        cr5 cr5Var;
        TLRPC.Document document;
        y3a y3aVar;
        a4d a4dVar;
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
                pe4 pe4Var = (pe4) obj2;
                String str3 = (String) obj;
                zd4 zd4Var = (zd4) pe4Var.w.get(str3);
                if (zd4Var != null && zd4Var.W0 != (Q = pe4Var.Q(b4))) {
                    zd4Var.W0 = Q;
                    re4 re4Var = zd4Var.e1;
                    ((ArrayList) re4Var.d).remove(zd4Var);
                    re4Var.a(zd4Var);
                    re4Var.b(false);
                    StringBuilder p = np8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) zd4Var.e1.d).indexOf(zd4Var));
                    p.append(" account=");
                    z00.q(pe4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((vz8) ((wg3) obj2).c).i(b4, (Serializable) obj);
                break;
            case 2:
                nt3 nt3Var = (nt3) obj2;
                ((ot3) obj).n(nt3Var.a, nt3Var.b, b4);
                break;
            case 3:
                br5 br5Var = (br5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                int i = 0;
                while (i < 3) {
                    int A = imageReceiver.A(i == 0 ? 1 : i == 1 ? 0 : 3);
                    if (A != 0 && (pq5Var = (pq5) br5Var.k.get(A)) != null && (cr5Var = pq5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = cr5Var.f;
                        if (tL_fileLocationToBeDeprecated2 != null) {
                            str = pq5Var.g;
                            document = null;
                            y3aVar = null;
                            a4dVar = null;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                        } else {
                            TLRPC.Document document2 = cr5Var.i;
                            if (document2 != null) {
                                y3aVar = null;
                                a4dVar = null;
                                tL_fileLocationToBeDeprecated = null;
                                str = 0;
                                document = document2;
                            } else {
                                y3a y3aVar2 = cr5Var.h;
                                if (y3aVar2 != null) {
                                    document = null;
                                    a4dVar = null;
                                    tL_fileLocationToBeDeprecated = null;
                                    str = 0;
                                    y3aVar = y3aVar2;
                                } else {
                                    a4d a4dVar2 = cr5Var.v;
                                    if (a4dVar2 != null) {
                                        a4dVar = a4dVar2;
                                        document = null;
                                        y3aVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        document = null;
                                        y3aVar = null;
                                        a4dVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    }
                                    str = tL_fileLocationToBeDeprecated;
                                }
                            }
                        }
                        pe4.H(pq5Var.o).i(this.b, document, y3aVar, a4dVar, tL_fileLocationToBeDeprecated, str);
                    }
                    i++;
                }
                break;
            case 4:
                br5 br5Var2 = (br5) obj2;
                sq5 sq5Var = (sq5) obj;
                LinkedList linkedList = br5Var2.B;
                HashMap hashMap = br5Var2.C;
                if (sq5Var != null) {
                    File file = sq5Var.b;
                    br5Var2.E--;
                    int i2 = sq5Var.h;
                    String str4 = sq5Var.a;
                    if (b4 == 1) {
                        if (sq5Var.f) {
                            sq5 sq5Var2 = new sq5(br5Var2, sq5Var.a, file, sq5Var.c, sq5Var.h);
                            br5Var2 = br5Var2;
                            nk5 nk5Var = new nk5(br5Var2, sq5Var2, b2);
                            br5Var2.D.put(str4, nk5Var);
                            ol.e3(nk5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            ds7.f(i2).k(ds7.S1, str4, 0);
                        }
                    } else if (b4 == 2) {
                        hashMap.remove(str4);
                        File file2 = new File(pe4.A(4), Utilities.a(str4) + "." + sq5Var.c);
                        ds7.f(i2).k(ds7.R1, str4, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (br5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((sq5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    br5Var2.E++;
                }
            case 5:
                ih6 ih6Var = (ih6) obj2;
                hh6 hh6Var = (hh6) obj;
                try {
                    if (b4 == 2) {
                        ih6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b4 == 1) {
                        if (hh6Var != null) {
                            ih6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + hh6Var.a).stepThis().dispose();
                        }
                    } else if (hh6Var != null) {
                        SQLitePreparedStatement executeFast = ih6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(hh6Var.h.k.getObjectSize());
                        hh6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, hh6Var.a);
                        executeFast.bindInteger(2, hh6Var.b);
                        executeFast.bindInteger(3, hh6Var.c);
                        executeFast.bindInteger(4, hh6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, hh6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 6:
                gw6 gw6Var = (gw6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b4 == 0) {
                    b2 = 3;
                } else if (b4 == 1) {
                    b2 = 4;
                } else if (b4 == 5) {
                    b2 = 7;
                }
                try {
                    gw6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + ((int) b2)).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 7:
                gw6 gw6Var2 = (gw6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    gw6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b4)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = gw6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b4);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    ue4.g(e3, true);
                }
                gw6Var2.I0[b4] = false;
                break;
            case 8:
                gw6 gw6Var3 = (gw6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                gw6Var3.U.l(stickerSet.id);
                gw6Var3.d1(this.b, false, true, false, new ev6(gw6Var3, stickerSet, b3));
                break;
            case 9:
                Pair pair = (Pair) obj;
                ((b47) obj2).b.i.n(((Integer) pair.first).intValue(), (r37) pair.second, b4);
                break;
            case 10:
                yg7 yg7Var = (yg7) obj2;
                eq2 eq2Var = (eq2) obj;
                if (eq2Var != null) {
                    eq2Var.a(Integer.valueOf(b4), null);
                }
                yg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                ArrayList arrayList = (ArrayList) obj;
                ms3 downloadController = ((oj7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b4 == 1 ? downloadController.b : b4 == 2 ? downloadController.c : b4 == 4 ? downloadController.e : downloadController.d;
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        ns3 ns3Var = (ns3) arrayList.get(i3);
                        TLObject tLObject = ns3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = pe4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = pe4.x(((TLRPC.Photo) tLObject).sizes, ol.Z0(false), false, null, false);
                            photoSize = x;
                            str2 = pe4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = ns3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().X(cr5.i(photoSize, (TLRPC.Photo) tLObject2), ns3Var.f, null, 0, ns3Var.d ? 2 : ns3Var.e ? 1 : 0);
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
                oj7 oj7Var = (oj7) obj2;
                oj7Var.f1((TLRPC.messages_Dialogs) obj, b4);
                try {
                    oj7Var.a.c(new kh7(oj7Var, (byte) 24));
                    break;
                } catch (Exception e4) {
                    oj7Var.p(e4, true);
                    return;
                }
            case 13:
                ((a68) obj2).x1((y3a) obj, b4);
                break;
            default:
                jl0 jl0Var = (jl0) obj;
                tr9 tr9Var = ((or9) obj2).a;
                if (tr9Var.E != null) {
                    tr9.c(jl0Var.b, "");
                    ((hn9) tr9Var.E).c(jl0Var, b4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ke4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
