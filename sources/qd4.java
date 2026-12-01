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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qd4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int Q;
        wp5 wp5Var;
        jq5 jq5Var;
        TLRPC.Document document;
        i3a i3aVar;
        b3d b3dVar;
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
                vd4 vd4Var = (vd4) obj2;
                String str3 = (String) obj;
                fd4 fd4Var = (fd4) vd4Var.w.get(str3);
                if (fd4Var != null && fd4Var.W0 != (Q = vd4Var.Q(b4))) {
                    fd4Var.W0 = Q;
                    xd4 xd4Var = fd4Var.e1;
                    ((ArrayList) xd4Var.d).remove(fd4Var);
                    xd4Var.a(fd4Var);
                    xd4Var.b(false);
                    StringBuilder p = yo8.p("update priority ", str3, " position in queue ");
                    p.append(((ArrayList) fd4Var.e1.d).indexOf(fd4Var));
                    p.append(" account=");
                    m00.q(vd4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((ez8) ((dg3) obj2).c).f(b4, (Serializable) obj);
                break;
            case 2:
                us3 us3Var = (us3) obj2;
                ((vs3) obj).n(us3Var.a, us3Var.b, b4);
                break;
            case 3:
                iq5 iq5Var = (iq5) obj2;
                ImageReceiver imageReceiver = (ImageReceiver) obj;
                int i = 0;
                while (i < 3) {
                    int A = imageReceiver.A(i == 0 ? 1 : i == 1 ? 0 : 3);
                    if (A != 0 && (wp5Var = (wp5) iq5Var.k.get(A)) != null && (jq5Var = wp5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = jq5Var.f;
                        if (tL_fileLocationToBeDeprecated2 != null) {
                            str = wp5Var.g;
                            document = null;
                            i3aVar = null;
                            b3dVar = null;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                        } else {
                            TLRPC.Document document2 = jq5Var.i;
                            if (document2 != null) {
                                i3aVar = null;
                                b3dVar = null;
                                tL_fileLocationToBeDeprecated = null;
                                str = 0;
                                document = document2;
                            } else {
                                i3a i3aVar2 = jq5Var.h;
                                if (i3aVar2 != null) {
                                    document = null;
                                    b3dVar = null;
                                    tL_fileLocationToBeDeprecated = null;
                                    str = 0;
                                    i3aVar = i3aVar2;
                                } else {
                                    b3d b3dVar2 = jq5Var.v;
                                    if (b3dVar2 != null) {
                                        b3dVar = b3dVar2;
                                        document = null;
                                        i3aVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    } else {
                                        document = null;
                                        i3aVar = null;
                                        b3dVar = null;
                                        tL_fileLocationToBeDeprecated = null;
                                    }
                                    str = tL_fileLocationToBeDeprecated;
                                }
                            }
                        }
                        vd4.H(wp5Var.o).i(this.b, document, i3aVar, b3dVar, tL_fileLocationToBeDeprecated, str);
                    }
                    i++;
                }
                break;
            case 4:
                iq5 iq5Var2 = (iq5) obj2;
                zp5 zp5Var = (zp5) obj;
                LinkedList linkedList = iq5Var2.B;
                HashMap hashMap = iq5Var2.C;
                if (zp5Var != null) {
                    File file = zp5Var.b;
                    iq5Var2.E--;
                    int i2 = zp5Var.h;
                    String str4 = zp5Var.a;
                    if (b4 == 1) {
                        if (zp5Var.f) {
                            zp5 zp5Var2 = new zp5(iq5Var2, zp5Var.a, file, zp5Var.c, zp5Var.h);
                            iq5Var2 = iq5Var2;
                            uj5 uj5Var = new uj5(iq5Var2, zp5Var2, b2);
                            iq5Var2.D.put(str4, uj5Var);
                            gl.e3(uj5Var, 1000L);
                        } else {
                            hashMap.remove(str4);
                            nr7.f(i2).k(nr7.S1, str4, 0);
                        }
                    } else if (b4 == 2) {
                        hashMap.remove(str4);
                        File file2 = new File(vd4.A(4), Utilities.a(str4) + "." + zp5Var.c);
                        nr7.f(i2).k(nr7.R1, str4, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (iq5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((zp5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    iq5Var2.E++;
                }
            case 5:
                pg6 pg6Var = (pg6) obj2;
                og6 og6Var = (og6) obj;
                try {
                    if (b4 == 2) {
                        pg6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b4 == 1) {
                        if (og6Var != null) {
                            pg6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + og6Var.a).stepThis().dispose();
                        }
                    } else if (og6Var != null) {
                        SQLitePreparedStatement executeFast = pg6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(og6Var.h.k.getObjectSize());
                        og6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, og6Var.a);
                        executeFast.bindInteger(2, og6Var.b);
                        executeFast.bindInteger(3, og6Var.c);
                        executeFast.bindInteger(4, og6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, og6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 6:
                ov6 ov6Var = (ov6) obj2;
                TLRPC.Document document3 = (TLRPC.Document) obj;
                if (b4 == 0) {
                    b2 = 3;
                } else if (b4 == 1) {
                    b2 = 4;
                } else if (b4 == 5) {
                    b2 = 7;
                }
                try {
                    ov6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + ((int) b2)).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 7:
                ov6 ov6Var2 = (ov6) obj2;
                TL_account.TL_emojiStatuses tL_emojiStatuses = (TL_account.TL_emojiStatuses) obj;
                try {
                    ov6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b4)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = ov6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_emojiStatuses.getObjectSize());
                    tL_emojiStatuses.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b4);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    ae4.g(e3, true);
                }
                ov6Var2.I0[b4] = false;
                break;
            case 8:
                ov6 ov6Var3 = (ov6) obj2;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) obj;
                ov6Var3.U.l(stickerSet.id);
                ov6Var3.d1(this.b, false, true, false, new mu6(ov6Var3, stickerSet, b3));
                break;
            case 9:
                Pair pair = (Pair) obj;
                ((j37) obj2).b.i.n(((Integer) pair.first).intValue(), (z27) pair.second, b4);
                break;
            case 10:
                fg7 fg7Var = (fg7) obj2;
                rp2 rp2Var = (rp2) obj;
                if (rp2Var != null) {
                    rp2Var.a(Integer.valueOf(b4), null);
                }
                fg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                vi7 vi7Var = (vi7) obj2;
                vi7Var.f1((TLRPC.messages_Dialogs) obj, b4);
                try {
                    vi7Var.a.c(new sg7(vi7Var, (byte) 24));
                    break;
                } catch (Exception e4) {
                    vi7Var.p(e4, true);
                    return;
                }
            case 12:
                ArrayList arrayList = (ArrayList) obj;
                tr3 downloadController = ((vi7) obj2).getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b4 == 1 ? downloadController.b : b4 == 2 ? downloadController.c : b4 == 4 ? downloadController.e : downloadController.d;
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        ur3 ur3Var = (ur3) arrayList.get(i3);
                        TLObject tLObject = ur3Var.a;
                        if (tLObject instanceof TLRPC.Document) {
                            str2 = vd4.s(null, (TLRPC.Document) tLObject);
                            photoSize = null;
                        } else if (tLObject instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize x = vd4.x(((TLRPC.Photo) tLObject).sizes, gl.Z0(false), false, null, false);
                            photoSize = x;
                            str2 = vd4.s(null, x);
                        } else {
                            str2 = null;
                            photoSize = null;
                        }
                        if (str2 != null && !hashMap2.containsKey(str2)) {
                            TLObject tLObject2 = ur3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().X(jq5.i(photoSize, (TLRPC.Photo) tLObject2), ur3Var.f, null, 0, ur3Var.d ? 2 : ur3Var.e ? 1 : 0);
                            } else if (tLObject2 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().Z((TLRPC.Document) tLObject2, ur3Var.f, 0, ur3Var.d ? 2 : 0);
                            }
                            arrayList2.add(ur3Var);
                            hashMap2.put(str2, ur3Var);
                            downloadController.h.put(new Pair(Long.valueOf(ur3Var.c), Integer.valueOf(ur3Var.b)), ur3Var);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((j58) obj2).w1((i3a) obj, b4);
                break;
            default:
                xk0 xk0Var = (xk0) obj;
                dr9 dr9Var = ((yq9) obj2).a;
                if (dr9Var.E != null) {
                    dr9.c(xk0Var.b, "");
                    ((rm9) dr9Var.E).c(xk0Var, b4);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qd4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
