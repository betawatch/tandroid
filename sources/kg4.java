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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class kg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kg4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [og4] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [r6a] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v5, types: [zuf] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int R;
        lt5 lt5Var;
        yt5 yt5Var;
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
                og4 og4Var = (og4) this.c;
                String str2 = (String) this.d;
                byte b3 = this.b;
                zf4 zf4Var = (zf4) og4Var.w.get(str2);
                if (zf4Var != null && zf4Var.T0 != (R = og4Var.R(b3))) {
                    zf4Var.T0 = R;
                    qg4 qg4Var = zf4Var.b1;
                    ((ArrayList) qg4Var.d).remove(zf4Var);
                    qg4Var.a(zf4Var);
                    qg4Var.b(false);
                    StringBuilder p = vs8.p("update priority ", str2, " position in queue ");
                    p.append(((ArrayList) zf4Var.b1.d).indexOf(zf4Var));
                    p.append(" account=");
                    h50.q(og4Var.currentAccount, p);
                    break;
                }
                break;
            case 1:
                ((c39) ((ii3) this.c).c).f(this.b, (Serializable) this.d);
                break;
            case 2:
                bv3 bv3Var = (bv3) this.c;
                ((cv3) this.d).n(bv3Var.a, bv3Var.b, this.b);
                break;
            case 3:
                xt5 xt5Var = (xt5) this.c;
                ImageReceiver imageReceiver = (ImageReceiver) this.d;
                byte b4 = this.b;
                int i2 = 0;
                while (i2 < 3) {
                    int z = imageReceiver.z(i2 == 0 ? 1 : i2 == 1 ? 0 : 3);
                    if (z != 0 && (lt5Var = (lt5) xt5Var.k.get(z)) != null && (yt5Var = lt5Var.i) != null) {
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = yt5Var.f;
                        if (tL_fileLocationToBeDeprecated3 != null) {
                            r17 = lt5Var.g;
                            tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated3;
                            document = null;
                            r14 = null;
                            r15 = 0;
                        } else {
                            TLRPC.Document document2 = yt5Var.i;
                            if (document2 != null) {
                                document = document2;
                                r14 = null;
                            } else {
                                r6a r6aVar = yt5Var.h;
                                if (r6aVar != null) {
                                    r14 = r6aVar;
                                    document = null;
                                    tL_fileLocationToBeDeprecated2 = null;
                                    tL_fileLocationToBeDeprecated = tL_fileLocationToBeDeprecated2;
                                    tLObject = tL_fileLocationToBeDeprecated2;
                                    r17 = tL_fileLocationToBeDeprecated;
                                    r15 = tLObject;
                                } else {
                                    TLObject tLObject2 = yt5Var.v;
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
                        og4.I(lt5Var.o).i(b4, document, r14, r15, tL_fileLocationToBeDeprecated, r17);
                    }
                    i2++;
                }
                break;
            case 4:
                xt5 xt5Var2 = (xt5) this.c;
                ot5 ot5Var = (ot5) this.d;
                byte b5 = this.b;
                LinkedList linkedList = xt5Var2.B;
                HashMap hashMap = xt5Var2.C;
                if (ot5Var != null) {
                    File file = ot5Var.b;
                    xt5Var2.E--;
                    int i3 = ot5Var.h;
                    String str3 = ot5Var.a;
                    if (b5 == 1) {
                        if (ot5Var.f) {
                            va5 va5Var = new va5(xt5Var2, new ot5(xt5Var2, ot5Var.a, file, ot5Var.c, ot5Var.h), (byte) 18);
                            xt5Var2.D.put(str3, va5Var);
                            nm.i3(va5Var, 1000L);
                        } else {
                            hashMap.remove(str3);
                            yv7.f(i3).k(yv7.U1, str3, 0);
                        }
                    } else if (b5 == 2) {
                        hashMap.remove(str3);
                        File file2 = new File(og4.B(4), Utilities.a(str3) + "." + ot5Var.c);
                        yv7.f(i3).k(yv7.T1, str3, file.renameTo(file2) ? file2.toString() : file.toString());
                    }
                }
                while (xt5Var2.E < 2 && !linkedList.isEmpty()) {
                    ((ot5) linkedList.poll()).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                    xt5Var2.E++;
                }
            case 5:
                ek6 ek6Var = (ek6) this.c;
                byte b6 = this.b;
                dk6 dk6Var = (dk6) this.d;
                try {
                    if (b6 == 2) {
                        ek6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
                    } else if (b6 == 1) {
                        if (dk6Var != null) {
                            ek6Var.getMessagesStorage().b.executeFast("DELETE FROM sharing_locations WHERE uid = " + dk6Var.a).stepThis().dispose();
                        }
                    } else if (dk6Var != null) {
                        SQLitePreparedStatement executeFast = ek6Var.getMessagesStorage().b.executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dk6Var.h.k.getObjectSize());
                        dk6Var.h.k.serializeToStream(nativeByteBuffer);
                        executeFast.bindLong(1, dk6Var.a);
                        executeFast.bindInteger(2, dk6Var.b);
                        executeFast.bindInteger(3, dk6Var.c);
                        executeFast.bindInteger(4, dk6Var.d);
                        executeFast.bindByteBuffer(5, nativeByteBuffer);
                        executeFast.bindInteger(6, dk6Var.f);
                        executeFast.step();
                        executeFast.dispose();
                        nativeByteBuffer.reuse();
                    }
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 6:
                sy6 sy6Var = (sy6) this.c;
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
                    sy6Var.getMessagesStorage().b.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document3.id + "' AND type = " + i).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 7:
                sy6 sy6Var2 = (sy6) this.c;
                byte b8 = this.b;
                k3d k3dVar = (k3d) this.d;
                try {
                    sy6Var2.getMessagesStorage().b.executeFast("DELETE FROM emoji_statuses WHERE type = " + ((int) b8)).stepThis().dispose();
                    SQLitePreparedStatement executeFast2 = sy6Var2.getMessagesStorage().b.executeFast("INSERT INTO emoji_statuses VALUES(?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(k3dVar.getObjectSize());
                    k3dVar.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                    executeFast2.bindInteger(2, b8);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                sy6Var2.L0[b8] = false;
                break;
            case 8:
                sy6 sy6Var3 = (sy6) this.c;
                TLRPC.StickerSet stickerSet = (TLRPC.StickerSet) this.d;
                byte b9 = this.b;
                sy6Var3.X.l(stickerSet.id);
                sy6Var3.e1(b9, false, true, false, new px6(sy6Var3, stickerSet, b2));
                break;
            case 9:
                k67 k67Var = (k67) this.c;
                Pair pair = (Pair) this.d;
                k67Var.b.i.n(((Integer) pair.first).intValue(), (a67) pair.second, this.b);
                break;
            case 10:
                gj7 gj7Var = (gj7) this.c;
                lq2 lq2Var = (lq2) this.d;
                byte b10 = this.b;
                if (lq2Var != null) {
                    lq2Var.a(Integer.valueOf(b10), null);
                }
                gj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
            case 11:
                xl7 xl7Var = (xl7) this.c;
                byte b11 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                au3 downloadController = xl7Var.getDownloadController();
                HashMap hashMap2 = downloadController.f;
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = b11 == 1 ? downloadController.b : b11 == 2 ? downloadController.c : b11 == 4 ? downloadController.e : downloadController.d;
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        bu3 bu3Var = (bu3) arrayList.get(i4);
                        TLObject tLObject3 = bu3Var.a;
                        if (tLObject3 instanceof TLRPC.Document) {
                            str = og4.t(null, (TLRPC.Document) tLObject3);
                            photoSize = null;
                        } else if (tLObject3 instanceof TLRPC.Photo) {
                            TLRPC.PhotoSize y = og4.y(((TLRPC.Photo) tLObject3).sizes, nm.b1(false), false, null, false);
                            photoSize = y;
                            str = og4.t(null, y);
                        } else {
                            str = null;
                            photoSize = null;
                        }
                        if (str != null && !hashMap2.containsKey(str)) {
                            TLObject tLObject4 = bu3Var.a;
                            if (photoSize != null) {
                                downloadController.getFileLoader().Y(yt5.i(photoSize, (TLRPC.Photo) tLObject4), bu3Var.f, null, 0, bu3Var.d ? 2 : bu3Var.e ? 1 : 0);
                            } else if (tLObject4 instanceof TLRPC.Document) {
                                downloadController.getFileLoader().a0((TLRPC.Document) tLObject4, bu3Var.f, 0, bu3Var.d ? 2 : 0);
                            }
                            arrayList2.add(bu3Var);
                            hashMap2.put(str, bu3Var);
                            downloadController.h.put(new Pair(Long.valueOf(bu3Var.c), Integer.valueOf(bu3Var.b)), bu3Var);
                        }
                    }
                    break;
                }
                break;
            case 12:
                xl7 xl7Var2 = (xl7) this.c;
                xl7Var2.j1((ebd) this.d, this.b);
                try {
                    xl7Var2.a.b(new lj7(xl7Var2, (byte) 26));
                    break;
                } catch (Exception e4) {
                    xl7Var2.p(e4, true);
                    return;
                }
            case 13:
                ((u98) this.c).F1((r6a) this.d, this.b);
                break;
            case 14:
                cu9 cu9Var = (cu9) this.c;
                nm0 nm0Var = (nm0) this.d;
                byte b12 = this.b;
                hu9 hu9Var = cu9Var.a;
                if (hu9Var.H != null) {
                    hu9.c(nm0Var.b, "");
                    ((wp9) hu9Var.H).c(nm0Var, b12);
                    break;
                }
                break;
            default:
                eta etaVar = (eta) this.c;
                final av1 av1Var = (av1) this.d;
                byte b13 = this.b;
                if (etaVar.r()) {
                    s7c s7cVar = (s7c) t4.m(etaVar.d, a.b, etaVar.a()).c;
                    if (s7cVar == null) {
                        s7cVar = new s7c();
                    }
                    if (b13 == 1) {
                        s7cVar.status = apc.e;
                        s7cVar.slots = null;
                        int i5 = s7cVar.flags & (-3);
                        s7cVar.ambiguous = false;
                        s7cVar.active_subscription_count = 0;
                        s7cVar.flags = i5 | 16;
                    } else if (b13 == 2) {
                        s7cVar.status = apc.d;
                        ArrayList<r7c> arrayList3 = s7cVar.slots;
                        if (arrayList3 != null) {
                            int size = arrayList3.size();
                            int i6 = 0;
                            while (i6 < size) {
                                r7c r7cVar = arrayList3.get(i6);
                                i6++;
                                r7c r7cVar2 = r7cVar;
                                r7cVar2.number_readable = (r7cVar2.flags & 1) != 0;
                                r7cVar2.number_matches = false;
                            }
                        }
                    } else {
                        s7cVar.status = apc.a;
                        ArrayList<r7c> arrayList4 = s7cVar.slots;
                        if (arrayList4 != null && !arrayList4.isEmpty()) {
                            r7c r7cVar3 = s7cVar.slots.get(0);
                            ArrayList<r7c> arrayList5 = s7cVar.slots;
                            int size2 = arrayList5.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                r7c r7cVar4 = arrayList5.get(i7);
                                i7++;
                                r7c r7cVar5 = r7cVar4;
                                if (r7cVar5.subscription_id == etaVar.d) {
                                    r7cVar3 = r7cVar5;
                                }
                            }
                            boolean z2 = (r7cVar3.flags & 1) != 0;
                            r7cVar3.number_matches = z2;
                            r7cVar3.number_readable = z2;
                            if (z2) {
                                s7cVar.matched_subscription_id = r7cVar3.subscription_id;
                                s7cVar.flags |= 2;
                                s7cVar.ambiguous = false;
                            }
                        }
                    }
                    if (s7cVar.status == null) {
                        nm.h3(new Runnable() { // from class: bta
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b14 = b2;
                                av1 av1Var2 = av1Var;
                                switch (b14) {
                                    case 0:
                                        av1Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        av1Var2.a(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        s7cVar.env = t4.n(a.b);
                        s7cVar.trigger = "recovery";
                        s7cVar.seq = etaVar.w();
                        s7cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                        s7cVar.fresh = true;
                        etaVar.v("debug report: ".concat(eta.f(s7cVar)));
                        etaVar.k(s7cVar, eta.C(s7cVar));
                        etaVar.D();
                        etaVar.K = s7cVar.seq;
                        etaVar.L = new mo9(av1Var, (byte) 10);
                        etaVar.w = 0;
                        etaVar.m();
                        break;
                    }
                } else {
                    nm.h3(new Runnable() { // from class: bta
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b14 = b;
                            av1 av1Var2 = av1Var;
                            switch (b14) {
                                case 0:
                                    av1Var2.a(Boolean.FALSE);
                                    break;
                                default:
                                    av1Var2.a(Boolean.FALSE);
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
    public /* synthetic */ kg4(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
