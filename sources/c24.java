// default package

import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c24(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x014c, code lost:
    
        if (r8 != null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x015d, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r11v2, types: [t84] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r1v95, types: [gi4, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        long j;
        ?? r14;
        int i2 = -1;
        byte b = 2;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        int i3 = 0;
        final byte b2 = 1;
        switch (this.a) {
            case 0:
                yg7.s1(((n24) this.b).a.d1).u5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 1:
                n24 n24Var = (n24) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i4 = n24Var.a.d1;
                if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                    gw6.d0(i4).M1(tL_messages_stickerSet, true);
                    gw6.d0(i4).T1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 2:
                j34 j34Var = (j34) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                j34Var.x.f = true;
                ArrayList arrayList = j34Var.H.q1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                j34Var.a(true);
                return;
            case 3:
                q34 q34Var = (q34) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                r34 r34Var = q34Var.a;
                r34Var.G.W.d(false);
                ArrayList arrayList3 = r34Var.r;
                r34Var.F = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                r34Var.f();
                return;
            case 4:
                final q34 q34Var2 = (q34) this.b;
                final String str = (String) this.c;
                String[] G0 = ol.G0();
                r44 r44Var = q34Var2.a.G;
                if (!Arrays.equals(r44Var.X0, G0)) {
                    gw6.d0(r44Var.d1).O(G0, false);
                }
                r44Var.X0 = G0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                final byte b3 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, new pic() { // from class: p34
                    @Override // pic
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b3;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        q34 q34Var3 = q34Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                gw6.d0(q34Var3.a.G.d1).b2(true, str2, new st(q34Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                r44 r44Var2 = q34Var3.a.G;
                                if (lka.D || xgc.h(r44Var2.d1).p()) {
                                    String J3 = ol.J3((str2 + "").toLowerCase());
                                    int i5 = r44Var2.d1;
                                    ArrayList t0 = gw6.d0(r44Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String J32 = ol.J3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                                    arrayList9.add(new k34(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = gw6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String J33 = ol.J3(stickerSetCovered.set.title.toLowerCase());
                                                if (J33.startsWith(J3) || J33.contains(" ".concat(J3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = gw6.d0(i5).m0(gw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new k34(stickerSetCovered, arrayList7));
                                                        hashSet.add(Long.valueOf(stickerSetCovered.set.id));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                runnable.run();
                                break;
                        }
                    }
                }, new ty1((Object) q34Var2, (Object) str, (byte) 18), new pic() { // from class: p34
                    @Override // pic
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        q34 q34Var3 = q34Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                gw6.d0(q34Var3.a.G.d1).b2(true, str2, new st(q34Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                r44 r44Var2 = q34Var3.a.G;
                                if (lka.D || xgc.h(r44Var2.d1).p()) {
                                    String J3 = ol.J3((str2 + "").toLowerCase());
                                    int i5 = r44Var2.d1;
                                    ArrayList t0 = gw6.d0(r44Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String J32 = ol.J3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                                    arrayList9.add(new k34(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = gw6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String J33 = ol.J3(stickerSetCovered.set.title.toLowerCase());
                                                if (J33.startsWith(J3) || J33.contains(" ".concat(J3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = gw6.d0(i5).m0(gw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new k34(stickerSetCovered, arrayList7));
                                                        hashSet.add(Long.valueOf(stickerSetCovered.set.id));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                runnable.run();
                                break;
                        }
                    }
                }, new ty1((Object) q34Var2, (Object) arrayList4, (byte) 19), new fv0(q34Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 5:
                w34 w34Var = (w34) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                int i5 = w34Var.M.d1;
                yg7.s1(i5).i4(tL_contacts_resolvedPeer.users, false);
                yg7.s1(i5).b4(tL_contacts_resolvedPeer.chats, false);
                oj7.a0(i5).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = w34Var.x;
                w34Var.x = null;
                w34Var.F(str2, "", false, false, false);
                return;
            case 6:
                ((w34) this.b).F((String) this.c, "", true, false, false);
                return;
            case 7:
                ((u54) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 8:
                ?? r11 = (t84) this.b;
                a94 a94Var = (a94) this.c;
                int i6 = r11.J - a94Var.c;
                r11.J = i6;
                if (a94Var.d) {
                    r11.K = a94Var.e;
                    r11.L = true;
                }
                if (i6 == 0) {
                    wxb wxbVar = a94Var.b.a;
                    if (!r11.p0.a.p() && wxbVar.p()) {
                        r11.q0 = -1;
                        r11.r0 = 0L;
                    }
                    if (!wxbVar.p()) {
                        List asList = Arrays.asList(((wl8) wxbVar).k);
                        v2f.p(asList.size() == r11.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((q84) r11.p.get(i7)).c = (wxb) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (r11.L) {
                        ?? r2 = a94Var.b.a.p() && r11.p0.a.p();
                        boolean b4 = a94Var.b.b.b(r11.p0.b);
                        ?? r7 = a94Var.b.d == r11.p0.s;
                        if (r2 != false || (b4 && r7 != false)) {
                            b2 = 0;
                        }
                        if (b2 != 0) {
                            i2 = r11.l0();
                            if (wxbVar.p() || a94Var.b.b.c()) {
                                j2 = a94Var.b.d;
                            } else {
                                sk8 sk8Var = a94Var.b;
                                r37 r37Var = sk8Var.b;
                                long j3 = sk8Var.d;
                                Object obj = r37Var.a;
                                txb txbVar = r11.o;
                                wxbVar.g(obj, txbVar);
                                j2 = j3 + txbVar.e;
                            }
                        }
                        i = i2;
                        j = j2;
                        r14 = b2;
                    } else {
                        i = -1;
                        j = -9223372036854775807L;
                        r14 = 0;
                    }
                    r11.L = false;
                    r11.w1(a94Var.b, 1, r14, r11.K, j, i, false);
                    return;
                }
                return;
            case 9:
                o84 o84Var = (o84) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = o84Var.a.t0;
                int size = arrayList7.size();
                while (i3 < size) {
                    Object obj2 = arrayList7.get(i3);
                    i3++;
                    ((llc) ((dlc) obj2)).K.onSurfaceTextureUpdated(surfaceTexture);
                }
                return;
            case 10:
                ((pac) this.b).a((ArrayList) this.c);
                return;
            case 11:
                yg7.s1(((qa4) this.b).a).X3((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 12:
                oj7 oj7Var = (oj7) this.b;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.c;
                try {
                    try {
                        sQLitePreparedStatement = oj7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, tL_factCheck.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_factCheck.getObjectSize());
                        tL_factCheck.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e) {
                        ue4.g(e, true);
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 13:
                ((za4) this.b).a((Intent) this.c);
                return;
            case 14:
                zd4 zd4Var = (zd4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    ue4.g(e2, false);
                    if (ol.E1(e2)) {
                        LaunchActivity.E(1);
                    } else if (ol.F1(e2)) {
                        lka.h(zd4Var.L0);
                    }
                }
                if (zd4Var.S0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    zr5 zr5Var = zd4.l1;
                    if (zr5Var == null) {
                        zd4.l1 = new zr5(i8);
                    } else {
                        zr5Var.b();
                    }
                    zd4.l1.c(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        xd4 xd4Var = (xd4) arrayList8.get(i9);
                        zd4.l1.d(xd4Var.a);
                        zd4.l1.d(xd4Var.b);
                    }
                    synchronized (zd4Var) {
                        RandomAccessFile randomAccessFile = zd4Var.S0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        zd4Var.S0.write(zd4.l1.a, 0, i8);
                        zd4Var.Y0 = false;
                        if (zd4Var.Z0) {
                            try {
                                zd4Var.S0.getChannel().close();
                            } catch (Exception e3) {
                                ue4.g(e3, true);
                            }
                            zd4Var.S0.close();
                            zd4Var.S0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 15:
                zd4 zd4Var2 = (zd4) this.b;
                ?? r0 = zd4Var2.y && ((boolean[]) this.c)[0];
                int i10 = zd4Var2.J;
                ?? r22 = i10 > 0 && zd4Var2.a0 >= ((long) i10) && zd4Var2.j && zd4Var2.W0 < 3;
                long j4 = zd4Var2.b0;
                if (j4 == 0 || !(r0 == true || zd4Var2.a0 == j4 || r22 == true)) {
                    zd4Var2.q(-1);
                    return;
                }
                try {
                    zd4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    zd4Var2.h(0, true);
                    return;
                }
            case 16:
                pe4 pe4Var = (pe4) this.b;
                zr7[] zr7VarArr = (zr7[]) this.c;
                pe4Var.getNotificationCenter().n(zr7VarArr[0], ds7.U1);
                pe4Var.getNotificationCenter().n(zr7VarArr[0], ds7.V1);
                return;
            case 17:
                zd4 zd4Var3 = (zd4) ((pe4) this.b).w.get(pe4.s("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (zd4Var3 != null) {
                    if (zd4Var3.y) {
                        zd4Var3.o(false);
                    }
                    zd4Var3.V0 = true;
                    zd4Var3.W0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) zd4Var3.e1.d).remove(zd4Var3);
                    zd4Var3.e1.a(zd4Var3);
                    zd4Var3.e1.b(false);
                    return;
                }
                return;
            case 18:
                pe4 pe4Var2 = (pe4) this.b;
                pe4Var2.getDownloadController().I.removeAll((ArrayList) this.c);
                pe4Var2.getNotificationCenter().k(ds7.e5, new Object[0]);
                return;
            case 19:
                zd4 zd4Var4 = (zd4) this.b;
                re4 re4Var = (re4) this.c;
                zd4Var4.a = true;
                re4Var.b(false);
                return;
            case 20:
                String str3 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    ue4.j().a.write(ue4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str3 + "\n");
                    ue4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        ue4.j().a.write(ue4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    ue4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 21:
                af4 af4Var = (af4) this.b;
                List list = (List) this.c;
                af4Var.getClass();
                try {
                    af4Var.c();
                    af4Var.c.beginTransaction();
                    sQLitePreparedStatement = af4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((a81) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        ue4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        af4Var.c.commitTransaction();
                    }
                }
            case 22:
                ((pf4) this.b).getMessagesController().h4((TLRPC.User) this.c, false, false);
                return;
            case 23:
                ((pf4) this.b).getMediaDataController().T1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            case 24:
                ah4 ah4Var = (ah4) this.b;
                ((pd) this.c).dismiss();
                ch4 ch4Var = ah4Var.F.c;
                pic picVar = ch4Var.x;
                if (picVar != null) {
                    picVar.a(ch4Var.d);
                }
                ch4Var.finishFragment();
                return;
            case 25:
                ?? r1 = (gi4) this.b;
                ch4 ch4Var2 = new ch4(r1.r, ((wh4) this.c).m);
                ch4Var2.y = new gh4(r1, b2);
                ch4Var2.x = new gh4(r1, b);
                r1.presentFragment(ch4Var2);
                return;
            case 26:
                gi4 gi4Var = (gi4) this.b;
                Runnable runnable = (Runnable) this.c;
                gi4Var.h = false;
                gi4Var.s = false;
                gi4Var.r.g = gi4Var.E;
                gi4Var.l0(true);
                gi4Var.getNotificationCenter().k(ds7.N2, new Object[0]);
                runnable.run();
                return;
            case 27:
                gi4 gi4Var2 = (gi4) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = gi4Var2.M;
                gi4Var2.O = false;
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject2;
                    gi4Var2.getMessagesController().b4(tL_chatlists_exportedInvites.chats, false);
                    gi4Var2.getMessagesController().i4(tL_chatlists_exportedInvites.users, false);
                    arrayList9.clear();
                    arrayList9.addAll(tL_chatlists_exportedInvites.invites);
                    gi4Var2.C0();
                }
                gi4Var2.N = 0;
                return;
            case 28:
                gi4 gi4Var3 = (gi4) this.b;
                pd pdVar = (pd) this.c;
                eg7 eg7Var = gi4Var3.r;
                if (pdVar != null) {
                    try {
                        pdVar.dismiss();
                    } catch (Exception e5) {
                        ue4.g(e5, true);
                    }
                }
                gi4Var3.getMessagesController().r4(eg7Var);
                oj7 messagesStorage = gi4Var3.getMessagesStorage();
                messagesStorage.a.c(new vc7(messagesStorage, eg7Var, (byte) 20));
                gi4Var3.finishFragment();
                return;
            default:
                gi4 gi4Var4 = (gi4) this.b;
                TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) this.c;
                gi4Var4.getClass();
                gi4Var4.s0(tL_chatlists_exportedChatlistInvite.invite);
                return;
        }
    }
}
