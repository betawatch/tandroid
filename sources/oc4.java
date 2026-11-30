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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class oc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oc4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int P;
        vn5 vn5Var;
        io5 io5Var;
        TLRPC.Document document;
        z0a z0aVar;
        g0d g0dVar;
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
                tc4 tc4Var = (tc4) obj2;
                String str3 = (String) obj;
                dc4 dc4Var = (dc4) tc4Var.w.get(str3);
                if (dc4Var != null && dc4Var.W0 != (P = tc4Var.P(b4))) {
                    dc4Var.W0 = P;
                    vc4 vc4Var = dc4Var.e1;
                    ((ArrayList) vc4Var.d).remove(dc4Var);
                    vc4Var.a(dc4Var);
                    vc4Var.b(false);
                    StringBuilder p = km8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) dc4Var.e1.d).indexOf(dc4Var));
                    p.append(" account=");
                    b00.q(tc4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((sw8) ((hf3) obj2).c).f(b4, (Serializable) obj);
                break;
            case 2:
                wr3 wr3Var = (wr3) obj2;
                ((xr3) obj).n(wr3Var.a, wr3Var.b, b4);
                break;
            case 3:
                ho5 ho5Var = (ho5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                int i = 0;
                while (i < 3) {
                    int A = imageReceiver.A(i == 0 ? 1 : i == 1 ? 0 : 3);
                    if (A != 0 && (vn5Var = (vn5) ho5Var.k.get(A)) != null && (io5Var = vn5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = io5Var.f;
                        if (tL_fileLocationToBeDeprecated2 != null) {
                            str = vn5Var.g;
                            document = null;
                            z0aVar = null;
                            g0dVar = null;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                        } else {
                            TLRPC.Document document2 = io5Var.i;
                            if (document2 != null) {
                                z0aVar = null;
                                g0dVar = null;
                                tL_fileLocationToBeDeprecated = null;
                                str = 0;
                                document = document2;
                            } else {
                                z0a z0aVar2 = io5Var.h;
                                if (z0aVar2 != null) {
                                    document = null;
                                    g0dVar = null;
                                    tL_fileLocationToBeDeprecated = null;
                                    str = 0;
                                    z0aVar = z0aVar2;
                                } else {
                                    g0d g0dVar2 = io5Var.v;
                                    if (g0dVar2 != null) {
                                        g0dVar = g0dVar2;
                                        document = null;
                                        z0aVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        document = null;
                                        z0aVar = null;
                                        g0dVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    }
                                    str = tL_fileLocationToBeDeprecated;
                                }
                            }
                        }
                        tc4.H(vn5Var.o).i(this.b, document, z0aVar, g0dVar, tL_fileLocationToBeDeprecated, str);
                    }
                    i++;
                }
                break;
            case 4:
                ho5 ho5Var2 = (ho5) obj2;
                yn5 yn5Var = (yn5) obj;
                LinkedList linkedList = ho5Var2.B;
                HashMap hashMap = ho5Var2.C;
                if (yn5Var != null) {
                    File file = yn5Var.b;
                    ho5Var2.E--;
                    int i2 = yn5Var.h;
                    String str4 = yn5Var.a;
                    if (b4 == 1) {
                        if (yn5Var.f) {
                            yn5 yn5Var2 = new yn5(ho5Var2, yn5Var.a, file, yn5Var.c, yn5Var.h);
                            ho5Var2 = ho5Var2;
                            sh5 sh5Var = new sh5(ho5Var2, yn5Var2, b2);
                            ho5Var2.D.put(str4, sh5Var);
                            gl.e3(sh5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            ep7.f(i2).k(ep7.S1, str4, 0);
                        }
                    } else if (b4 == 2) {
                        hashMap.remove(str4);
                        File file2 = new File(tc4.A(4), Utilities.a(str4) + "." + yn5Var.c);
                        ep7.f(i2).k(ep7.R1, str4, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (ho5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((yn5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    ho5Var2.E++;
                }
            case 5:
                me6 me6Var = (me6) obj2;
                le6 le6Var = (le6) obj;
                try {
                    if (b4 == 2) {
                        me6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b4 == 1) {
                        if (le6Var != null) {
                            me6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + le6Var.a).stepThis().dispose();
                        }
                    } else if (le6Var != null) {
                        SQLitePreparedStatement executeFast = me6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(le6Var.h.k.getObjectSize());
                        le6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, le6Var.a);
                        executeFast.bindInteger(2, le6Var.b);
                        executeFast.bindInteger(3, le6Var.c);
                        executeFast.bindInteger(4, le6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, le6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 6:
                ot6 ot6Var = (ot6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b4 == 0) {
                    b2 = 3;
                } else if (b4 == 1) {
                    b2 = 4;
                } else if (b4 == 5) {
                    b2 = 7;
                }
                try {
                    ot6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + ((int) b2)).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 7:
                ot6 ot6Var2 = (ot6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    ot6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b4)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = ot6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b4);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
                ot6Var2.I0[b4] = false;
                break;
            case 8:
                ot6 ot6Var3 = (ot6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                ot6Var3.U.l(stickerSet.id);
                ot6Var3.d1(this.b, false, true, false, new ms6(ot6Var3, stickerSet, b3));
                break;
            case 9:
                Pair pair = (Pair) obj;
                ((j17) obj2).b.i.n(((Integer) pair.first).intValue(), (z07) pair.second, b4);
                break;
            case 10:
                ce7 ce7Var = (ce7) obj2;
                xo2 xo2Var = (xo2) obj;
                if (xo2Var != null) {
                    xo2Var.a(Integer.valueOf(b4), null);
                }
                ce7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                rg7 rg7Var = (rg7) obj2;
                rg7Var.f1((TLRPC.messages_Dialogs) obj, b4);
                try {
                    rg7Var.a.c(new pe7(rg7Var, (byte) 24));
                    break;
                } catch (Exception e4) {
                    rg7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList = (ArrayList) obj;
                vq3 downloadController = ((rg7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b4 == 1 ? downloadController.b : b4 == 2 ? downloadController.c : b4 == 4 ? downloadController.e : downloadController.d;
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        wq3 wq3Var = (wq3) arrayList.get(i3);
                        TLObject tLObject = wq3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = tc4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = tc4.x(((TLRPC.Photo) tLObject).sizes, gl.Z0(false), false, null, false);
                            photoSize = x;
                            str2 = tc4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = wq3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().W(io5.i(photoSize, (TLRPC.Photo) tLObject2), wq3Var.f, null, 0, wq3Var.d ? 2 : wq3Var.e ? 1 : 0);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().Y((TLRPC.Document) tLObject2, wq3Var.f, 0, wq3Var.d ? 2 : 0);
                            }
                            arrayList2.add(wq3Var);
                            hashMap2.put(str2, wq3Var);
                            downloadController.h.put(new Pair(Long.valueOf(wq3Var.c), Integer.valueOf(wq3Var.b)), wq3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((z28) obj2).w1((z0a) obj, b4);
                break;
            default:
                mk0 mk0Var = (mk0) obj;
                so9 so9Var = ((no9) obj2).a;
                if (so9Var.E != null) {
                    so9.c(mk0Var.b, "");
                    ((hk9) so9Var.E).c(mk0Var, b4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oc4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
