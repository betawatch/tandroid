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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ey3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ey3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x013b, code lost:
    
        if (r8 != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x014c, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r11v2, types: [b74] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r1v100, types: [kg4, org.telegram.ui.ActionBar.e] */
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
                ce7.s1(((fy3) this.c).a.a).v5((TLRPC.EmojiStatus) this.b, null);
                return;
            case 1:
                ce7.s1(((t04) this.c).a.d1).v5((TLRPC.EmojiStatus) this.b, null);
                return;
            case 2:
                t04 t04Var = (t04) this.c;
                TLObject tLObject = (TLObject) this.b;
                int i4 = t04Var.a.d1;
                if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                    ot6.d0(i4).M1(tL_messages_stickerSet, true);
                    ot6.d0(i4).T1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 3:
                p14 p14Var = (p14) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.b;
                p14Var.x.f = true;
                ArrayList arrayList = p14Var.H.q1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                p14Var.a(true);
                return;
            case 4:
                w14 w14Var = (w14) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                x14 x14Var = w14Var.a;
                x14Var.G.W.d(false);
                ArrayList arrayList3 = x14Var.r;
                x14Var.F = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                x14Var.f();
                return;
            case 5:
                final w14 w14Var2 = (w14) this.c;
                final String str = (String) this.b;
                String[] G0 = gl.G0();
                x24 x24Var = w14Var2.a.G;
                if (!Arrays.equals(x24Var.X0, G0)) {
                    ot6.d0(x24Var.d1).O(G0, false);
                }
                x24Var.X0 = G0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                final byte b3 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, new gfc() { // from class: v14
                    @Override // gfc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b3;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        w14 w14Var3 = w14Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                ot6.d0(w14Var3.a.G.d1).b2(true, str2, new ft(w14Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                x24 x24Var2 = w14Var3.a.G;
                                if (kha.E || pdc.h(x24Var2.d1).p()) {
                                    String J3 = gl.J3((str2 + "").toLowerCase());
                                    int i5 = x24Var2.d1;
                                    ArrayList t0 = ot6.d0(x24Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String J32 = gl.J3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                                    arrayList9.add(new q14(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = ot6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String J33 = gl.J3(stickerSetCovered.set.title.toLowerCase());
                                                if (J33.startsWith(J3) || J33.contains(" ".concat(J3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = ot6.d0(i5).m0(ot6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new q14(stickerSetCovered, arrayList7));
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
                }, new ux1((Object) w14Var2, (Object) str, (byte) 18), new gfc() { // from class: v14
                    @Override // gfc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        w14 w14Var3 = w14Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                ot6.d0(w14Var3.a.G.d1).b2(true, str2, new ft(w14Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                x24 x24Var2 = w14Var3.a.G;
                                if (kha.E || pdc.h(x24Var2.d1).p()) {
                                    String J3 = gl.J3((str2 + "").toLowerCase());
                                    int i5 = x24Var2.d1;
                                    ArrayList t0 = ot6.d0(x24Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String J32 = gl.J3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                                    arrayList9.add(new q14(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = ot6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String J33 = gl.J3(stickerSetCovered.set.title.toLowerCase());
                                                if (J33.startsWith(J3) || J33.contains(" ".concat(J3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = ot6.d0(i5).m0(ot6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new q14(stickerSetCovered, arrayList7));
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
                }, new ux1((Object) w14Var2, (Object) arrayList4, (byte) 19), new hu0(w14Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 6:
                c24 c24Var = (c24) this.c;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.b);
                int i5 = c24Var.M.d1;
                ce7.s1(i5).j4(tL_contacts_resolvedPeer.users, false);
                ce7.s1(i5).c4(tL_contacts_resolvedPeer.chats, false);
                rg7.a0(i5).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = c24Var.x;
                c24Var.x = null;
                c24Var.F(str2, "", false, false, false);
                return;
            case 7:
                ((c24) this.c).F((String) this.b, "", true, false, false);
                return;
            case 8:
                ((a44) this.c).a.setOnClickListener((View.OnClickListener) this.b);
                return;
            case 9:
                ?? r11 = (b74) this.c;
                i74 i74Var = (i74) this.b;
                int i6 = r11.J - i74Var.c;
                r11.J = i6;
                if (i74Var.d) {
                    r11.K = i74Var.e;
                    r11.L = true;
                }
                if (i6 == 0) {
                    qub qubVar = i74Var.b.a;
                    if (!r11.p0.a.p() && qubVar.p()) {
                        r11.q0 = -1;
                        r11.r0 = 0L;
                    }
                    if (!qubVar.p()) {
                        List asList = Arrays.asList(((ti8) qubVar).k);
                        yye.p(asList.size() == r11.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((y64) r11.p.get(i7)).c = (qub) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (r11.L) {
                        ?? r2 = i74Var.b.a.p() && r11.p0.a.p();
                        boolean b4 = i74Var.b.b.b(r11.p0.b);
                        ?? r7 = i74Var.b.d == r11.p0.s;
                        if (r2 != false || (b4 && r7 != false)) {
                            b2 = 0;
                        }
                        if (b2 != 0) {
                            i2 = r11.l0();
                            if (qubVar.p() || i74Var.b.b.c()) {
                                j2 = i74Var.b.d;
                            } else {
                                ph8 ph8Var = i74Var.b;
                                z07 z07Var = ph8Var.b;
                                long j3 = ph8Var.d;
                                Object obj = z07Var.a;
                                nub nubVar = r11.o;
                                qubVar.g(obj, nubVar);
                                j2 = j3 + nubVar.e;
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
                    r11.w1(i74Var.b, 1, r14, r11.K, j, i, false);
                    return;
                }
                return;
            case 10:
                w64 w64Var = (w64) this.c;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.b;
                ArrayList arrayList7 = w64Var.a.t0;
                int size = arrayList7.size();
                while (i3 < size) {
                    Object obj2 = arrayList7.get(i3);
                    i3++;
                    ((bic) ((thc) obj2)).K.onSurfaceTextureUpdated(surfaceTexture);
                }
                return;
            case 11:
                ((i7c) this.c).a((ArrayList) this.b);
                return;
            case 12:
                ce7.s1(((z84) this.c).a).Y3((TLRPC.Updates) ((TLObject) this.b), false);
                return;
            case 13:
                rg7 rg7Var = (rg7) this.c;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.b;
                try {
                    try {
                        sQLitePreparedStatement = rg7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, tL_factCheck.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_factCheck.getObjectSize());
                        tL_factCheck.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e) {
                        yc4.g(e, true);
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
            case 14:
                ((i94) this.c).a((Intent) this.b);
                return;
            case 15:
                dc4 dc4Var = (dc4) this.c;
                ArrayList arrayList8 = (ArrayList) this.b;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    yc4.g(e2, false);
                    if (gl.E1(e2)) {
                        LaunchActivity.F(1);
                    } else if (gl.F1(e2)) {
                        kha.h(dc4Var.L0);
                    }
                }
                if (dc4Var.S0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    fp5 fp5Var = dc4.l1;
                    if (fp5Var == null) {
                        dc4.l1 = new fp5(i8);
                    } else {
                        fp5Var.b();
                    }
                    dc4.l1.c(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        bc4 bc4Var = (bc4) arrayList8.get(i9);
                        dc4.l1.d(bc4Var.a);
                        dc4.l1.d(bc4Var.b);
                    }
                    synchronized (dc4Var) {
                        RandomAccessFile randomAccessFile = dc4Var.S0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        dc4Var.S0.write(dc4.l1.a, 0, i8);
                        dc4Var.Y0 = false;
                        if (dc4Var.Z0) {
                            try {
                                dc4Var.S0.getChannel().close();
                            } catch (Exception e3) {
                                yc4.g(e3, true);
                            }
                            dc4Var.S0.close();
                            dc4Var.S0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 16:
                dc4 dc4Var2 = (dc4) this.c;
                ?? r0 = dc4Var2.y && ((boolean[]) this.b)[0];
                int i10 = dc4Var2.J;
                ?? r22 = i10 > 0 && dc4Var2.a0 >= ((long) i10) && dc4Var2.j && dc4Var2.W0 < 3;
                long j4 = dc4Var2.b0;
                if (j4 == 0 || !(r0 == true || dc4Var2.a0 == j4 || r22 == true)) {
                    dc4Var2.q(-1);
                    return;
                }
                try {
                    dc4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    dc4Var2.h(0, true);
                    return;
                }
            case 17:
                tc4 tc4Var = (tc4) this.c;
                ap7[] ap7VarArr = (ap7[]) this.b;
                tc4Var.getNotificationCenter().n(ap7VarArr[0], ep7.U1);
                tc4Var.getNotificationCenter().n(ap7VarArr[0], ep7.V1);
                return;
            case 18:
                dc4 dc4Var3 = (dc4) ((tc4) this.c).w.get(tc4.s("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.b));
                if (dc4Var3 != null) {
                    if (dc4Var3.y) {
                        dc4Var3.o(false);
                    }
                    dc4Var3.V0 = true;
                    dc4Var3.W0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) dc4Var3.e1.d).remove(dc4Var3);
                    dc4Var3.e1.a(dc4Var3);
                    dc4Var3.e1.b(false);
                    return;
                }
                return;
            case 19:
                tc4 tc4Var2 = (tc4) this.c;
                tc4Var2.getDownloadController().I.removeAll((ArrayList) this.b);
                tc4Var2.getNotificationCenter().k(ep7.e5, new Object[0]);
                return;
            case 20:
                dc4 dc4Var4 = (dc4) this.c;
                vc4 vc4Var = (vc4) this.b;
                dc4Var4.a = true;
                vc4Var.b(false);
                return;
            case 21:
                String str3 = (String) this.c;
                Throwable th2 = (Throwable) this.b;
                try {
                    yc4.j().a.write(yc4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str3 + "\n");
                    yc4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        yc4.j().a.write(yc4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    yc4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 22:
                ed4 ed4Var = (ed4) this.c;
                List list = (List) this.b;
                ed4Var.getClass();
                try {
                    ed4Var.c();
                    ed4Var.c.beginTransaction();
                    sQLitePreparedStatement = ed4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((d71) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        yc4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        ed4Var.c.commitTransaction();
                    }
                }
            case 23:
                ((td4) this.c).getMessagesController().i4((TLRPC.User) this.b, false, false);
                return;
            case 24:
                ((td4) this.c).getMediaDataController().T1((TLRPC.TL_messages_stickerSet) this.b);
                return;
            case 25:
                ef4 ef4Var = (ef4) this.c;
                ((hd) this.b).dismiss();
                gf4 gf4Var = ef4Var.F.c;
                gfc gfcVar = gf4Var.x;
                if (gfcVar != null) {
                    gfcVar.a(gf4Var.d);
                }
                gf4Var.finishFragment();
                return;
            case 26:
                ?? r1 = (kg4) this.c;
                gf4 gf4Var2 = new gf4(r1.r, ((bg4) this.b).m);
                gf4Var2.y = new kf4(r1, b2);
                gf4Var2.x = new kf4(r1, b);
                r1.presentFragment(gf4Var2);
                return;
            case 27:
                kg4 kg4Var = (kg4) this.c;
                Runnable runnable = (Runnable) this.b;
                kg4Var.h = false;
                kg4Var.s = false;
                kg4Var.r.g = kg4Var.E;
                kg4Var.j0(true);
                kg4Var.getNotificationCenter().k(ep7.O2, new Object[0]);
                runnable.run();
                return;
            case 28:
                kg4 kg4Var2 = (kg4) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                ArrayList arrayList9 = kg4Var2.M;
                kg4Var2.O = false;
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject2;
                    kg4Var2.getMessagesController().c4(tL_chatlists_exportedInvites.chats, false);
                    kg4Var2.getMessagesController().j4(tL_chatlists_exportedInvites.users, false);
                    arrayList9.clear();
                    arrayList9.addAll(tL_chatlists_exportedInvites.invites);
                    kg4Var2.B0();
                }
                kg4Var2.N = 0;
                return;
            default:
                kg4 kg4Var3 = (kg4) this.c;
                hd hdVar = (hd) this.b;
                id7 id7Var = kg4Var3.r;
                if (hdVar != null) {
                    try {
                        hdVar.dismiss();
                    } catch (Exception e5) {
                        yc4.g(e5, true);
                    }
                }
                kg4Var3.getMessagesController().s4(id7Var);
                rg7 messagesStorage = kg4Var3.getMessagesStorage();
                messagesStorage.a.c(new aa7(messagesStorage, id7Var, (byte) 20));
                kg4Var3.finishFragment();
                return;
        }
    }
}
