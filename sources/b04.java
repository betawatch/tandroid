// default package

import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.view.View;
import android.widget.TextView;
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
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class b04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b04(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0093, code lost:
    
        if (r8 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a4, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        long j;
        boolean z;
        int i2 = -1;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r9 = true;
        boolean z2 = true;
        final byte b = 0;
        switch (this.a) {
            case 0:
                c04 c04Var = (c04) this.b;
                TLObject tLObject = (TLObject) this.c;
                e04 e04Var = c04Var.s;
                if (tLObject instanceof l7d) {
                    l7d l7dVar = (l7d) tLObject;
                    v04 v04Var = e04Var.r;
                    int i3 = v04.B1;
                    gj7.w1(v04Var.a).q4(l7dVar.users, false);
                    gj7.w1(v04Var.a).j4(l7dVar.chats, false);
                    xl7.b0(v04Var.a).r1(l7dVar.users, l7dVar.chats, true, true);
                }
                c04Var.n = true;
                c04Var.F();
                return;
            case 1:
                gj7.w1(((r14) this.b).a.a).C5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 2:
                gj7.w1(((v34) this.b).a.g1).C5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 3:
                v34 v34Var = (v34) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i4 = v34Var.a.g1;
                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                    sy6.e0(i4).N1(tL_messages_stickerSet, true);
                    sy6.e0(i4).U1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 4:
                m44 m44Var = (m44) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                m44Var.x.f = true;
                ArrayList arrayList = m44Var.K.t1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                m44Var.a(true);
                return;
            case 5:
                t44 t44Var = (t44) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                u44 u44Var = t44Var.a;
                u44Var.J.c0.d(false);
                ArrayList arrayList3 = u44Var.r;
                u44Var.I = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                u44Var.f();
                return;
            case 6:
                final t44 t44Var2 = (t44) this.b;
                final String str = (String) this.c;
                String[] H0 = nm.H0();
                t54 t54Var = t44Var2.a.J;
                if (!Arrays.equals(t54Var.a1, H0)) {
                    sy6.e0(t54Var.g1).P(H0, false);
                }
                t54Var.a1 = H0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                d8f d8fVar = new d8f() { // from class: s44
                    @Override // d8f
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b2 = b;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        t44 t44Var3 = t44Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b2) {
                            case 0:
                                sy6.e0(t44Var3.a.J.g1).c2(true, str2, new sh7(t44Var3, arrayList9, runnable, (byte) 17));
                                break;
                            default:
                                t54 t54Var2 = t44Var3.a.J;
                                if (fna.D || b6f.h(t54Var2.g1).p()) {
                                    String N3 = nm.N3((str2 + "").toLowerCase());
                                    int i5 = t54Var2.g1;
                                    ArrayList u0 = sy6.e0(t54Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String N32 = nm.N3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                                    arrayList9.add(new n44(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = sy6.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            rrc rrcVar = (rrc) arrayList10.get(i7);
                                            if (rrcVar != null && (stickerSet = rrcVar.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String N33 = nm.N3(rrcVar.set.title.toLowerCase());
                                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                                    if (rrcVar instanceof trc) {
                                                        arrayList7 = ((trc) rrcVar).documents;
                                                    } else if (rrcVar instanceof vrc) {
                                                        TLRPC.TL_messages_stickerSet n0 = sy6.e0(i5).n0(sy6.c0(rrcVar.set), Integer.valueOf(rrcVar.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = rrcVar.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new n44(rrcVar, arrayList7));
                                                        hashSet.add(Long.valueOf(rrcVar.set.id));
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
                };
                av1 av1Var = new av1(t44Var2, str, (byte) 21);
                final byte b2 = r9 ? (byte) 1 : (byte) 0;
                Utilities.v(0, d8fVar, av1Var, new d8f() { // from class: s44
                    @Override // d8f
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b22 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        t44 t44Var3 = t44Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b22) {
                            case 0:
                                sy6.e0(t44Var3.a.J.g1).c2(true, str2, new sh7(t44Var3, arrayList9, runnable, (byte) 17));
                                break;
                            default:
                                t54 t54Var2 = t44Var3.a.J;
                                if (fna.D || b6f.h(t54Var2.g1).p()) {
                                    String N3 = nm.N3((str2 + "").toLowerCase());
                                    int i5 = t54Var2.g1;
                                    ArrayList u0 = sy6.e0(t54Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String N32 = nm.N3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                                    arrayList9.add(new n44(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = sy6.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            rrc rrcVar = (rrc) arrayList10.get(i7);
                                            if (rrcVar != null && (stickerSet = rrcVar.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String N33 = nm.N3(rrcVar.set.title.toLowerCase());
                                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                                    if (rrcVar instanceof trc) {
                                                        arrayList7 = ((trc) rrcVar).documents;
                                                    } else if (rrcVar instanceof vrc) {
                                                        TLRPC.TL_messages_stickerSet n0 = sy6.e0(i5).n0(sy6.c0(rrcVar.set), Integer.valueOf(rrcVar.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = rrcVar.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new n44(rrcVar, arrayList7));
                                                        hashSet.add(Long.valueOf(rrcVar.set.id));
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
                }, new av1(t44Var2, arrayList4, (byte) 22), new yv0(t44Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 7:
                z44 z44Var = (z44) this.b;
                l7d l7dVar2 = (l7d) ((TLObject) this.c);
                int i5 = z44Var.P.g1;
                gj7.w1(i5).q4(l7dVar2.users, false);
                gj7.w1(i5).j4(l7dVar2.chats, false);
                xl7.b0(i5).r1(l7dVar2.users, l7dVar2.chats, true, true);
                String str2 = z44Var.x;
                z44Var.x = null;
                z44Var.F(str2, "", false, false, false);
                return;
            case 8:
                ((z44) this.b).F((String) this.c, "", true, false, false);
                return;
            case 9:
                ((z64) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 10:
                ea4 ea4Var = (ea4) this.b;
                la4 la4Var = (la4) this.c;
                int i6 = ea4Var.J - la4Var.c;
                ea4Var.J = i6;
                if (la4Var.d) {
                    ea4Var.K = la4Var.e;
                    ea4Var.L = true;
                }
                if (i6 == 0) {
                    cne cneVar = la4Var.b.a;
                    if (!ea4Var.p0.a.p() && cneVar.p()) {
                        ea4Var.q0 = -1;
                        ea4Var.r0 = 0L;
                    }
                    if (!cneVar.p()) {
                        List asList = Arrays.asList(((dp8) cneVar).k);
                        evh.q(asList.size() == ea4Var.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((aa4) ea4Var.p.get(i7)).c = (cne) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (ea4Var.L) {
                        boolean z3 = la4Var.b.a.p() && ea4Var.p0.a.p();
                        boolean b3 = la4Var.b.b.b(ea4Var.p0.b);
                        boolean z4 = la4Var.b.d == ea4Var.p0.s;
                        if (z3 || (b3 && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i2 = ea4Var.l0();
                            if (cneVar.p() || la4Var.b.b.c()) {
                                j2 = la4Var.b.d;
                            } else {
                                yn8 yn8Var = la4Var.b;
                                a67 a67Var = yn8Var.b;
                                long j3 = yn8Var.d;
                                Object obj = a67Var.a;
                                zme zmeVar = ea4Var.o;
                                cneVar.g(obj, zmeVar);
                                j2 = j3 + zmeVar.e;
                            }
                        }
                        i = i2;
                        j = j2;
                        z = z2;
                    } else {
                        i = -1;
                        j = -9223372036854775807L;
                        z = false;
                    }
                    ea4Var.L = false;
                    ea4Var.z1(la4Var.b, 1, z, ea4Var.K, j, i, false);
                    return;
                }
                return;
            case 11:
                y94 y94Var = (y94) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = y94Var.a.t0;
                int size = arrayList7.size();
                while (b < size) {
                    ((ccf) ((gbf) arrayList7.get(b))).N.onSurfaceTextureUpdated(surfaceTexture);
                    b++;
                }
                return;
            case 12:
                ((yze) this.b).a((ArrayList) this.c);
                return;
            case 13:
                gj7.w1(((ic4) this.b).a).f4((ezc) ((TLObject) this.c), false);
                return;
            case 14:
                xl7 xl7Var = (xl7) this.b;
                g0c g0cVar = (g0c) this.c;
                try {
                    try {
                        sQLitePreparedStatement = xl7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, g0cVar.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(g0cVar.getObjectSize());
                        g0cVar.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                        return;
                    }
                } catch (Throwable th) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 15:
                un2 un2Var = (un2) this.b;
                ((ze6) un2Var.b).e(-1, new tu3(un2Var, (aye) this.c));
                return;
            case 16:
                ((rc4) this.b).a((Intent) this.c);
                return;
            case 17:
                me4 me4Var = (me4) this.b;
                String str3 = (String) this.c;
                TextView textView = me4Var.c;
                textView.setText(str3);
                textView.animate().alpha(1.0f).setDuration(125L).withEndAction(null).start();
                return;
            case 18:
                boolean[] zArr = (boolean[]) this.b;
                Runnable runnable = (Runnable) this.c;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                zf4 zf4Var = (zf4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    tg4.g(e2, false);
                    if (nm.H1(e2)) {
                        LaunchActivity.E(1);
                    } else if (nm.I1(e2)) {
                        fna.h(zf4Var.I0);
                    }
                }
                if (zf4Var.P0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    vu5 vu5Var = zf4.i1;
                    if (vu5Var == null) {
                        zf4.i1 = new vu5(i8);
                    } else {
                        vu5Var.b();
                    }
                    zf4.i1.d(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        xf4 xf4Var = (xf4) arrayList8.get(i9);
                        zf4.i1.e(xf4Var.a);
                        zf4.i1.e(xf4Var.b);
                    }
                    synchronized (zf4Var) {
                        RandomAccessFile randomAccessFile = zf4Var.P0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        zf4Var.P0.write(zf4.i1.a, 0, i8);
                        zf4Var.V0 = false;
                        if (zf4Var.W0) {
                            try {
                                zf4Var.P0.getChannel().close();
                            } catch (Exception e3) {
                                tg4.g(e3, true);
                            }
                            zf4Var.P0.close();
                            zf4Var.P0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 20:
                zf4 zf4Var2 = (zf4) this.b;
                boolean z5 = zf4Var2.y && ((boolean[]) this.c)[0];
                int i10 = zf4Var2.J;
                boolean z6 = i10 > 0 && zf4Var2.Z >= ((long) i10) && zf4Var2.j && zf4Var2.T0 < 3;
                long j4 = zf4Var2.a0;
                if (j4 == 0 || !(z5 || zf4Var2.Z == j4 || z6)) {
                    zf4Var2.s(-1);
                    return;
                }
                try {
                    zf4Var2.k(1, false, true);
                    return;
                } catch (Exception unused) {
                    zf4Var2.j(0, true);
                    return;
                }
            case 21:
                og4 og4Var = (og4) this.b;
                uv7[] uv7VarArr = (uv7[]) this.c;
                og4Var.getNotificationCenter().n(uv7VarArr[0], yv7.W1);
                og4Var.getNotificationCenter().n(uv7VarArr[0], yv7.X1);
                return;
            case 22:
                zf4 zf4Var3 = (zf4) ((og4) this.b).w.get(og4.t("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (zf4Var3 != null) {
                    if (zf4Var3.y) {
                        zf4Var3.q(false);
                    }
                    zf4Var3.S0 = true;
                    zf4Var3.T0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) zf4Var3.b1.d).remove(zf4Var3);
                    zf4Var3.b1.a(zf4Var3);
                    zf4Var3.b1.b(false);
                    return;
                }
                return;
            case 23:
                og4 og4Var2 = (og4) this.b;
                og4Var2.getDownloadController().L.removeAll((ArrayList) this.c);
                og4Var2.getNotificationCenter().k(yv7.k5, new Object[0]);
                return;
            case 24:
                zf4 zf4Var4 = (zf4) this.b;
                qg4 qg4Var = (qg4) this.c;
                zf4Var4.a = true;
                qg4Var.b(false);
                return;
            case 25:
                String str4 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    tg4.j().a.write(tg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    tg4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        tg4.j().a.write(tg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    tg4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 26:
                bh4 bh4Var = (bh4) this.b;
                List list = (List) this.c;
                bh4Var.getClass();
                try {
                    bh4Var.c();
                    bh4Var.c.beginTransaction();
                    sQLitePreparedStatement = bh4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((v81) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        tg4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        bh4Var.c.commitTransaction();
                    }
                }
            case 27:
                ((qh4) this.b).getMessagesController().p4((qzc) this.c, false, false);
                return;
            case 28:
                ((qh4) this.b).getMediaDataController().U1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            default:
                cj4 cj4Var = (cj4) this.b;
                ((ze) this.c).dismiss();
                ej4 ej4Var = cj4Var.I.c;
                d8f d8fVar2 = ej4Var.x;
                if (d8fVar2 != null) {
                    d8fVar2.a(ej4Var.d);
                }
                ej4Var.finishFragment();
                return;
        }
    }
}
