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
import org.telegram.messenger.a;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class lg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lg4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [pg4] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [n8a] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v5, types: [wyf] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int R;
        nt5 nt5Var;
        au5 au5Var;
        TLRPC.Document document;
        ?? r14;
        TLObject tLObject;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2;
        ?? r17;
        ?? r15;
        String str;
        TLRPC.PhotoSize photoSize;
        int i = 5;
        final byte b = 0;
        final byte b2 = 1;
        switch (this.a) {
            case 0:
                pg4 pg4Var = (pg4) this.c;
                String str2 = (String) this.d;
                byte b3 = this.b;
                ag4 ag4Var = (ag4) pg4Var.w.get(str2);
                if (ag4Var != null && ag4Var.T0 != (R = pg4Var.R(b3))) {
                    ag4Var.T0 = R;
                    rg4 rg4Var = ag4Var.b1;
                    ((ArrayList) rg4Var.d).remove(ag4Var);
                    rg4Var.a(ag4Var);
                    rg4Var.b(false);
                    StringBuilder p = nu8.p("update priority ", str2, " position in queue ");
                    p.append(((ArrayList) ag4Var.b1.d).indexOf(ag4Var));
                    p.append(" account=");
                    h50.q(pg4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((u49) ((ji3) this.c).c).f(this.b, (Serializable) this.d);
                break;
            case 2:
                cv3 cv3Var = (cv3) this.c;
                ((dv3) this.d).n(cv3Var.a, cv3Var.b, this.b);
                break;
            case 3:
                zt5 zt5Var = (zt5) this.c;
                ImageReceiver imageReceiver = (ImageReceiver) this.d;
                byte b4 = this.b;
                int i2 = 0;
                while (i2 < 3) {
                    int z = imageReceiver.z(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (z != 0 && (nt5Var = (nt5) zt5Var.k.get(z)) != null && (au5Var = nt5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = au5Var.f;
                        if (tL_fileLocationToBeDeprecated3 != null) {
                            r17 = nt5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated3;
                            document = null;
                            r14 = null;
                            r15 = 0;
                        } else {
                            TLRPC.Document document2 = au5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r14 = null;
                            } else {
                                n8a n8aVar = au5Var.h;
                                if (n8aVar != null) {
                                    r14 = n8aVar;
                                    document = null;
                                    tL_fileLocationToBeDeprecated2 = null;
                                    tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                                    tLObject = tL_fileLocationToBeDeprecated2;
                                    r17 = tL_fileLocationToBeDeprecated;
                                    r15 = tLObject;
                                } else {
                                    TLObject tLObject2 = au5Var.v;
                                    if (tLObject2 != null) {
                                        tLObject = tLObject2;
                                        document = null;
                                        r14 = null;
                                        tL_fileLocationToBeDeprecated = null;
                                        r17 = tL_fileLocationToBeDeprecated;
                                        r15 = tLObject;
                                    } else {
                                        document = null;
                                        r14 = null;
                                    }
                                }
                            }
                            tL_fileLocationToBeDeprecated2 = r14;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                            tLObject = tL_fileLocationToBeDeprecated2;
                            r17 = tL_fileLocationToBeDeprecated;
                            r15 = tLObject;
                        }
                        pg4.I(nt5Var.o).i(b4, document, r14, r15, tL_fileLocationToBeDeprecated, r17);
                    }
                    i2++;
                }
                break;
            case 4:
                zt5 zt5Var2 = (zt5) this.c;
                qt5 qt5Var = (qt5) this.d;
                byte b5 = this.b;
                LinkedList linkedList = zt5Var2.B;
                HashMap hashMap = zt5Var2.C;
                if (qt5Var != null) {
                    File file = qt5Var.b;
                    zt5Var2.E--;
                    int i3 = qt5Var.h;
                    String str3 = qt5Var.a;
                    if (b5 == 1) {
                        if (qt5Var.f) {
                            va5 va5Var = new va5(zt5Var2, new qt5(zt5Var2, qt5Var.a, file, qt5Var.c, qt5Var.h), (byte) 18);
                            zt5Var2.D.put(str3, va5Var);
                            nm.i3(va5Var, 1000L);
                        } else {
                            hashMap.remove(str3);
                            ex7.f(i3).k(ex7.U1, str3, 0);
                        }
                    } else if (b5 == 2) {
                        hashMap.remove(str3);
                        File file2 = new File(pg4.B(4), Utilities.a(str3) + "." + qt5Var.c);
                        ex7.f(i3).k(ex7.T1, str3, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (zt5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((qt5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    zt5Var2.E++;
                }
            case 5:
                zk6 zk6Var = (zk6) this.c;
                byte b6 = this.b;
                yk6 yk6Var = (yk6) this.d;
                try {
                    if (b6 == 2) {
                        zk6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b6 == 1) {
                        if (yk6Var != null) {
                            zk6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + yk6Var.a).stepThis().dispose();
                        }
                    } else if (yk6Var != null) {
                        SQLitePreparedStatement executeFast = zk6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(yk6Var.h.k.getObjectSize());
                        yk6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, yk6Var.a);
                        executeFast.bindInteger(2, yk6Var.b);
                        executeFast.bindInteger(3, yk6Var.c);
                        executeFast.bindInteger(4, yk6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, yk6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 6:
                zz6 zz6Var = (zz6) this.c;
                byte b7 = this.b;
                TLRPC.Document document3 = (TLRPC.Document) this.d;
                if (b7 == 0) {
                    i = 3;
                } else if (b7 == 1) {
                    i = 4;
                } else if (b7 == 5) {
                    i = 7;
                }
                try {
                    zz6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 7:
                zz6 zz6Var2 = (zz6) this.c;
                byte b8 = this.b;
                e6d e6dVar = (e6d) this.d;
                try {
                    zz6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b8)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = zz6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(e6dVar.getObjectSize());
                    e6dVar.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b8);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
                zz6Var2.L0[b8] = false;
                break;
            case 8:
                zz6 zz6Var3 = (zz6) this.c;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) this.d;
                byte b9 = this.b;
                zz6Var3.X.l(stickerSet.id);
                zz6Var3.e1(b9, false, true, false, new vy6(zz6Var3, stickerSet, b2));
                break;
            case 9:
                r77 r77Var = (r77) this.c;
                Pair pair = (Pair) this.d;
                r77Var.b.i.n(((Integer) pair.first).intValue(), (h77) pair.second, this.b);
                break;
            case 10:
                mk7 mk7Var = (mk7) this.c;
                mq2 mq2Var = (mq2) this.d;
                byte b10 = this.b;
                if (mq2Var != null) {
                    mq2Var.a(Integer.valueOf(b10), null);
                }
                mk7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                cn7 cn7Var = (cn7) this.c;
                byte b11 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                bu3 downloadController = cn7Var.getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b11 == 1 ? downloadController.b : b11 == 2 ? downloadController.c : b11 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        cu3 cu3Var = (cu3) arrayList.get(i4);
                        TLObject tLObject3 = cu3Var.a;
                        if (tLObject3 instanceof TLRPC.Document) {
                            str = pg4.t(null, (TLRPC.Document) tLObject3);
                            photoSize = null;
                        } else if (tLObject3 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = pg4.y(((TLRPC.Photo) tLObject3).sizes, nm.b1(false), false, null, false);
                            photoSize = y;
                            str = pg4.t(null, y);
                        } else {
                            str = null;
                            photoSize = null;
                        }
                        if (str != null && !hashMap2.containsKey(str)) {
                            TLObject tLObject4 = cu3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().Y(au5.i(photoSize, (TLRPC.Photo) tLObject4), cu3Var.f, null, 0, cu3Var.d ? 2 : cu3Var.e ? 1 : 0);
                            } else if (tLObject4 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().a0((TLRPC.Document) tLObject4, cu3Var.f, 0, cu3Var.d ? 2 : 0);
                            }
                            arrayList2.add(cu3Var);
                            hashMap2.put(str, cu3Var);
                            downloadController.h.put(new Pair(Long.valueOf(cu3Var.c), Integer.valueOf(cu3Var.b)), cu3Var);
                        }
                    }
                    break;
                }
                break;
            case 12:
                cn7 cn7Var2 = (cn7) this.c;
                cn7Var2.k1((ydd) this.d, this.b);
                try {
                    cn7Var2.a.b(new rk7(cn7Var2, (byte) 26));
                    break;
                } catch (Exception e4) {
                    cn7Var2.p(e4, true);
                    return;
                }
            case 13:
                ((mb8) this.c).F1((n8a) this.d, this.b);
                break;
            case 14:
                wv9 wv9Var = (wv9) this.c;
                nm0 nm0Var = (nm0) this.d;
                byte b12 = this.b;
                bw9 bw9Var = wv9Var.a;
                if (bw9Var.H != null) {
                    bw9.c(nm0Var.b, "");
                    ((pr9) bw9Var.H).c(nm0Var, b12);
                    break;
                }
                break;
            default:
                yua yuaVar = (yua) this.c;
                final ox1 ox1Var = (ox1) this.d;
                byte b13 = this.b;
                if (yuaVar.r()) {
                    jac jacVar = (jac) t4.m(yuaVar.d, a.b, yuaVar.a()).c;
                    if (jacVar == null) {
                        jacVar = new jac();
                    }
                    if (b13 == 1) {
                        jacVar.status = src.e;
                        jacVar.slots = null;
                        int i5 = jacVar.flags & (-3);
                        jacVar.ambiguous = false;
                        jacVar.active_subscription_count = 0;
                        jacVar.flags = i5 | 16;
                    } else if (b13 == 2) {
                        jacVar.status = src.d;
                        ArrayList<iac> arrayList3 = jacVar.slots;
                        if (arrayList3 != null) {
                            int size = arrayList3.size();
                            int i6 = 0;
                            while (i6 < size) {
                                iac iacVar = arrayList3.get(i6);
                                i6++;
                                iac iacVar2 = iacVar;
                                iacVar2.number_readable = (iacVar2.flags & 1) != 0;
                                iacVar2.number_matches = false;
                            }
                        }
                    } else {
                        jacVar.status = src.a;
                        ArrayList<iac> arrayList4 = jacVar.slots;
                        if (arrayList4 != null && !arrayList4.isEmpty()) {
                            iac iacVar3 = jacVar.slots.get(0);
                            ArrayList<iac> arrayList5 = jacVar.slots;
                            int size2 = arrayList5.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                iac iacVar4 = arrayList5.get(i7);
                                i7++;
                                iac iacVar5 = iacVar4;
                                if (iacVar5.subscription_id == yuaVar.d) {
                                    iacVar3 = iacVar5;
                                }
                            }
                            boolean z2 = (iacVar3.flags & 1) != 0;
                            iacVar3.number_matches = z2;
                            iacVar3.number_readable = z2;
                            if (z2) {
                                jacVar.matched_subscription_id = iacVar3.subscription_id;
                                jacVar.flags |= 2;
                                jacVar.ambiguous = false;
                            }
                        }
                    }
                    if (jacVar.status == null) {
                        nm.h3(new Runnable() { // from class: vua
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b14 = b2;
                                ox1 ox1Var2 = ox1Var;
                                switch (b14) {
                                    case 0:
                                        ox1Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        ox1Var2.a(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        jacVar.env = t4.n(a.b);
                        jacVar.trigger = "recovery";
                        jacVar.seq = yuaVar.w();
                        jacVar.check_date = (int) (System.currentTimeMillis() / 1000);
                        jacVar.fresh = true;
                        yuaVar.v("debug report: ".concat(yua.f(jacVar)));
                        yuaVar.k(jacVar, yua.C(jacVar));
                        yuaVar.D();
                        yuaVar.K = jacVar.seq;
                        yuaVar.L = new fq9(ox1Var, (byte) 10);
                        yuaVar.w = 0;
                        yuaVar.m();
                        break;
                    }
                } else {
                    nm.h3(new Runnable() { // from class: vua
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b14 = b;
                            ox1 ox1Var2 = ox1Var;
                            switch (b14) {
                                case 0:
                                    ox1Var2.a(Boolean.FALSE);
                                    break;
                                default:
                                    ox1Var2.a(Boolean.FALSE);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lg4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
