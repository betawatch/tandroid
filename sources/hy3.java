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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hy3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hy3(Object obj, Object obj2, byte b) {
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
    /* JADX WARN: Type inference failed for: r11v2, types: [d74] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r1v100, types: [org.telegram.ui.ActionBar.e, qg4] */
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
                ef7.s1(((iy3) this.c).a.a).v5((TLRPC.EmojiStatus) this.b, null);
                return;
            case 1:
                ef7.s1(((w04) this.c).a.d1).v5((TLRPC.EmojiStatus) this.b, null);
                return;
            case 2:
                w04 w04Var = (w04) this.c;
                TLObject tLObject = (TLObject) this.b;
                int i4 = w04Var.a.d1;
                if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                    qu6.d0(i4).M1(tL_messages_stickerSet, true);
                    qu6.d0(i4).T1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 3:
                s14 s14Var = (s14) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.b;
                s14Var.x.f = true;
                ArrayList arrayList = s14Var.H.q1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                s14Var.a(true);
                return;
            case 4:
                z14 z14Var = (z14) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                a24 a24Var = z14Var.a;
                a24Var.G.W.d(false);
                ArrayList arrayList3 = a24Var.r;
                a24Var.F = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                a24Var.f();
                return;
            case 5:
                final z14 z14Var2 = (z14) this.c;
                final String str = (String) this.b;
                String[] G0 = hl.G0();
                a34 a34Var = z14Var2.a.G;
                if (!Arrays.equals(a34Var.X0, G0)) {
                    qu6.d0(a34Var.d1).O(G0, false);
                }
                a34Var.X0 = G0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                final byte b3 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, new ngc() { // from class: y14
                    @Override // ngc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b3;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        z14 z14Var3 = z14Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                qu6.d0(z14Var3.a.G.d1).b2(true, str2, new ft(z14Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                a34 a34Var2 = z14Var3.a.G;
                                if (qia.E || wec.h(a34Var2.d1).p()) {
                                    String J3 = hl.J3((str2 + "").toLowerCase());
                                    int i5 = a34Var2.d1;
                                    ArrayList t0 = qu6.d0(a34Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String J32 = hl.J3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                                    arrayList9.add(new t14(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = qu6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String J33 = hl.J3(stickerSetCovered.set.title.toLowerCase());
                                                if (J33.startsWith(J3) || J33.contains(" ".concat(J3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = qu6.d0(i5).m0(qu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new t14(stickerSetCovered, arrayList7));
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
                }, new ux1((Object) z14Var2, (Object) str, (byte) 18), new ngc() { // from class: y14
                    @Override // ngc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        z14 z14Var3 = z14Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                qu6.d0(z14Var3.a.G.d1).b2(true, str2, new ft(z14Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                a34 a34Var2 = z14Var3.a.G;
                                if (qia.E || wec.h(a34Var2.d1).p()) {
                                    String J3 = hl.J3((str2 + "").toLowerCase());
                                    int i5 = a34Var2.d1;
                                    ArrayList t0 = qu6.d0(a34Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String J32 = hl.J3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                                    arrayList9.add(new t14(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = qu6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String J33 = hl.J3(stickerSetCovered.set.title.toLowerCase());
                                                if (J33.startsWith(J3) || J33.contains(" ".concat(J3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = qu6.d0(i5).m0(qu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new t14(stickerSetCovered, arrayList7));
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
                }, new ux1((Object) z14Var2, (Object) arrayList4, (byte) 19), new hu0(z14Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 6:
                f24 f24Var = (f24) this.c;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.b);
                int i5 = f24Var.M.d1;
                ef7.s1(i5).j4(tL_contacts_resolvedPeer.users, false);
                ef7.s1(i5).c4(tL_contacts_resolvedPeer.chats, false);
                uh7.a0(i5).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = f24Var.x;
                f24Var.x = null;
                f24Var.F(str2, "", false, false, false);
                return;
            case 7:
                ((f24) this.c).F((String) this.b, "", true, false, false);
                return;
            case 8:
                ((d44) this.c).a.setOnClickListener((View.OnClickListener) this.b);
                return;
            case 9:
                ?? r11 = (d74) this.c;
                k74 k74Var = (k74) this.b;
                int i6 = r11.J - k74Var.c;
                r11.J = i6;
                if (k74Var.d) {
                    r11.K = k74Var.e;
                    r11.L = true;
                }
                if (i6 == 0) {
                    xvb xvbVar = k74Var.b.a;
                    if (!r11.p0.a.p() && xvbVar.p()) {
                        r11.q0 = -1;
                        r11.r0 = 0L;
                    }
                    if (!xvbVar.p()) {
                        List asList = Arrays.asList(((bk8) xvbVar).k);
                        u0f.p(asList.size() == r11.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((a74) r11.p.get(i7)).c = (xvb) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (r11.L) {
                        ?? r2 = k74Var.b.a.p() && r11.p0.a.p();
                        boolean b4 = k74Var.b.b.b(r11.p0.b);
                        ?? r7 = k74Var.b.d == r11.p0.s;
                        if (r2 != false || (b4 && r7 != false)) {
                            b2 = 0;
                        }
                        if (b2 != 0) {
                            i2 = r11.l0();
                            if (xvbVar.p() || k74Var.b.b.c()) {
                                j2 = k74Var.b.d;
                            } else {
                                xi8 xi8Var = k74Var.b;
                                a27 a27Var = xi8Var.b;
                                long j3 = xi8Var.d;
                                Object obj = a27Var.a;
                                uvb uvbVar = r11.o;
                                xvbVar.g(obj, uvbVar);
                                j2 = j3 + uvbVar.e;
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
                    r11.w1(k74Var.b, 1, r14, r11.K, j, i, false);
                    return;
                }
                return;
            case 10:
                y64 y64Var = (y64) this.c;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.b;
                ArrayList arrayList7 = y64Var.a.t0;
                int size = arrayList7.size();
                while (i3 < size) {
                    Object obj2 = arrayList7.get(i3);
                    i3++;
                    ((jjc) ((bjc) obj2)).K.onSurfaceTextureUpdated(surfaceTexture);
                }
                return;
            case 11:
                ((p8c) this.c).a((ArrayList) this.b);
                return;
            case 12:
                ef7.s1(((b94) this.c).a).Y3((TLRPC.Updates) ((TLObject) this.b), false);
                return;
            case 13:
                uh7 uh7Var = (uh7) this.c;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.b;
                try {
                    try {
                        sQLitePreparedStatement = uh7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, tL_factCheck.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_factCheck.getObjectSize());
                        tL_factCheck.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e) {
                        ed4.g(e, true);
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
                ((k94) this.c).a((Intent) this.b);
                return;
            case 15:
                jc4 jc4Var = (jc4) this.c;
                ArrayList arrayList8 = (ArrayList) this.b;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    ed4.g(e2, false);
                    if (hl.E1(e2)) {
                        LaunchActivity.F(1);
                    } else if (hl.F1(e2)) {
                        qia.h(jc4Var.L0);
                    }
                }
                if (jc4Var.S0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    jq5 jq5Var = jc4.l1;
                    if (jq5Var == null) {
                        jc4.l1 = new jq5(i8);
                    } else {
                        jq5Var.b();
                    }
                    jc4.l1.c(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        hc4 hc4Var = (hc4) arrayList8.get(i9);
                        jc4.l1.d(hc4Var.a);
                        jc4.l1.d(hc4Var.b);
                    }
                    synchronized (jc4Var) {
                        RandomAccessFile randomAccessFile = jc4Var.S0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        jc4Var.S0.write(jc4.l1.a, 0, i8);
                        jc4Var.Y0 = false;
                        if (jc4Var.Z0) {
                            try {
                                jc4Var.S0.getChannel().close();
                            } catch (Exception e3) {
                                ed4.g(e3, true);
                            }
                            jc4Var.S0.close();
                            jc4Var.S0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 16:
                jc4 jc4Var2 = (jc4) this.c;
                ?? r0 = jc4Var2.y && ((boolean[]) this.b)[0];
                int i10 = jc4Var2.J;
                ?? r22 = i10 > 0 && jc4Var2.a0 >= ((long) i10) && jc4Var2.j && jc4Var2.W0 < 3;
                long j4 = jc4Var2.b0;
                if (j4 == 0 || !(r0 == true || jc4Var2.a0 == j4 || r22 == true)) {
                    jc4Var2.q(-1);
                    return;
                }
                try {
                    jc4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    jc4Var2.h(0, true);
                    return;
                }
            case 17:
                zc4 zc4Var = (zc4) this.c;
                hq7[] hq7VarArr = (hq7[]) this.b;
                zc4Var.getNotificationCenter().n(hq7VarArr[0], lq7.U1);
                zc4Var.getNotificationCenter().n(hq7VarArr[0], lq7.V1);
                return;
            case 18:
                jc4 jc4Var3 = (jc4) ((zc4) this.c).w.get(zc4.s("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.b));
                if (jc4Var3 != null) {
                    if (jc4Var3.y) {
                        jc4Var3.o(false);
                    }
                    jc4Var3.V0 = true;
                    jc4Var3.W0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) jc4Var3.e1.d).remove(jc4Var3);
                    jc4Var3.e1.a(jc4Var3);
                    jc4Var3.e1.b(false);
                    return;
                }
                return;
            case 19:
                zc4 zc4Var2 = (zc4) this.c;
                zc4Var2.getDownloadController().I.removeAll((ArrayList) this.b);
                zc4Var2.getNotificationCenter().k(lq7.e5, new Object[0]);
                return;
            case 20:
                jc4 jc4Var4 = (jc4) this.c;
                bd4 bd4Var = (bd4) this.b;
                jc4Var4.a = true;
                bd4Var.b(false);
                return;
            case 21:
                String str3 = (String) this.c;
                Throwable th2 = (Throwable) this.b;
                try {
                    ed4.j().a.write(ed4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str3 + "\n");
                    ed4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        ed4.j().a.write(ed4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    ed4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 22:
                kd4 kd4Var = (kd4) this.c;
                List list = (List) this.b;
                kd4Var.getClass();
                try {
                    kd4Var.c();
                    kd4Var.c.beginTransaction();
                    sQLitePreparedStatement = kd4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((d71) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        ed4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        kd4Var.c.commitTransaction();
                    }
                }
            case 23:
                ((zd4) this.c).getMessagesController().i4((TLRPC.User) this.b, false, false);
                return;
            case 24:
                ((zd4) this.c).getMediaDataController().T1((TLRPC.TL_messages_stickerSet) this.b);
                return;
            case 25:
                kf4 kf4Var = (kf4) this.c;
                ((id) this.b).dismiss();
                mf4 mf4Var = kf4Var.F.c;
                ngc ngcVar = mf4Var.x;
                if (ngcVar != null) {
                    ngcVar.a(mf4Var.d);
                }
                mf4Var.finishFragment();
                return;
            case 26:
                ?? r1 = (qg4) this.c;
                mf4 mf4Var2 = new mf4(r1.r, ((hg4) this.b).m);
                mf4Var2.y = new qf4(r1, b2);
                mf4Var2.x = new qf4(r1, b);
                r1.presentFragment(mf4Var2);
                return;
            case 27:
                qg4 qg4Var = (qg4) this.c;
                Runnable runnable = (Runnable) this.b;
                qg4Var.h = false;
                qg4Var.s = false;
                qg4Var.r.g = qg4Var.E;
                qg4Var.k0(true);
                qg4Var.getNotificationCenter().k(lq7.N2, new Object[0]);
                runnable.run();
                return;
            case 28:
                qg4 qg4Var2 = (qg4) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                ArrayList arrayList9 = qg4Var2.M;
                qg4Var2.O = false;
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject2;
                    qg4Var2.getMessagesController().c4(tL_chatlists_exportedInvites.chats, false);
                    qg4Var2.getMessagesController().j4(tL_chatlists_exportedInvites.users, false);
                    arrayList9.clear();
                    arrayList9.addAll(tL_chatlists_exportedInvites.invites);
                    qg4Var2.B0();
                }
                qg4Var2.N = 0;
                return;
            default:
                qg4 qg4Var3 = (qg4) this.c;
                id idVar = (id) this.b;
                ke7 ke7Var = qg4Var3.r;
                if (idVar != null) {
                    try {
                        idVar.dismiss();
                    } catch (Exception e5) {
                        ed4.g(e5, true);
                    }
                }
                qg4Var3.getMessagesController().s4(ke7Var);
                uh7 messagesStorage = qg4Var3.getMessagesStorage();
                messagesStorage.a.c(new ya7(messagesStorage, ke7Var, (byte) 21));
                qg4Var3.finishFragment();
                return;
        }
    }
}
