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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i14 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i14(Object obj, Object obj2, byte b) {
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
    /* JADX WARN: Type inference failed for: r11v2, types: [z74] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r1v95, types: [mh4, org.telegram.ui.ActionBar.e] */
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
                fg7.s1(((t14) this.b).a.d1).v5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 1:
                t14 t14Var = (t14) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i4 = t14Var.a.d1;
                if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                    ov6.d0(i4).M1(tL_messages_stickerSet, true);
                    ov6.d0(i4).T1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 2:
                p24 p24Var = (p24) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                p24Var.x.f = true;
                ArrayList arrayList = p24Var.H.q1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                p24Var.a(true);
                return;
            case 3:
                w24 w24Var = (w24) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                x24 x24Var = w24Var.a;
                x24Var.G.W.d(false);
                ArrayList arrayList3 = x24Var.r;
                x24Var.F = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                x24Var.f();
                return;
            case 4:
                final w24 w24Var2 = (w24) this.b;
                final String str = (String) this.c;
                String[] G0 = gl.G0();
                x34 x34Var = w24Var2.a.G;
                if (!Arrays.equals(x34Var.X0, G0)) {
                    ov6.d0(x34Var.d1).O(G0, false);
                }
                x34Var.X0 = G0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                final byte b3 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, new shc() { // from class: v24
                    @Override // shc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b3;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        w24 w24Var3 = w24Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                ov6.d0(w24Var3.a.G.d1).b2(true, str2, new et(w24Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                x34 x34Var2 = w24Var3.a.G;
                                if (vja.E || bgc.h(x34Var2.d1).p()) {
                                    String J3 = gl.J3((str2 + "").toLowerCase());
                                    int i5 = x34Var2.d1;
                                    ArrayList t0 = ov6.d0(x34Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String J32 = gl.J3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                                    arrayList9.add(new q24(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = ov6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String J33 = gl.J3(stickerSetCovered.set.title.toLowerCase());
                                                if (J33.startsWith(J3) || J33.contains(" ".concat(J3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = ov6.d0(i5).m0(ov6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new q24(stickerSetCovered, arrayList7));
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
                }, new gy1((Object) w24Var2, (Object) str, (byte) 18), new shc() { // from class: v24
                    @Override // shc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        w24 w24Var3 = w24Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                ov6.d0(w24Var3.a.G.d1).b2(true, str2, new et(w24Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                x34 x34Var2 = w24Var3.a.G;
                                if (vja.E || bgc.h(x34Var2.d1).p()) {
                                    String J3 = gl.J3((str2 + "").toLowerCase());
                                    int i5 = x34Var2.d1;
                                    ArrayList t0 = ov6.d0(x34Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String J32 = gl.J3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                                    arrayList9.add(new q24(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = ov6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String J33 = gl.J3(stickerSetCovered.set.title.toLowerCase());
                                                if (J33.startsWith(J3) || J33.contains(" ".concat(J3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = ov6.d0(i5).m0(ov6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new q24(stickerSetCovered, arrayList7));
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
                }, new gy1((Object) w24Var2, (Object) arrayList4, (byte) 19), new tu0(w24Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 5:
                c34 c34Var = (c34) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                int i5 = c34Var.M.d1;
                fg7.s1(i5).j4(tL_contacts_resolvedPeer.users, false);
                fg7.s1(i5).c4(tL_contacts_resolvedPeer.chats, false);
                vi7.a0(i5).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = c34Var.x;
                c34Var.x = null;
                c34Var.F(str2, "", false, false, false);
                return;
            case 6:
                ((c34) this.b).F((String) this.c, "", true, false, false);
                return;
            case 7:
                ((a54) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 8:
                ?? r11 = (z74) this.b;
                g84 g84Var = (g84) this.c;
                int i6 = r11.J - g84Var.c;
                r11.J = i6;
                if (g84Var.d) {
                    r11.K = g84Var.e;
                    r11.L = true;
                }
                if (i6 == 0) {
                    cxb cxbVar = g84Var.b.a;
                    if (!r11.p0.a.p() && cxbVar.p()) {
                        r11.q0 = -1;
                        r11.r0 = 0L;
                    }
                    if (!cxbVar.p()) {
                        List asList = Arrays.asList(((gl8) cxbVar).k);
                        x1f.p(asList.size() == r11.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((w74) r11.p.get(i7)).c = (cxb) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (r11.L) {
                        ?? r2 = g84Var.b.a.p() && r11.p0.a.p();
                        boolean b4 = g84Var.b.b.b(r11.p0.b);
                        ?? r7 = g84Var.b.d == r11.p0.s;
                        if (r2 != false || (b4 && r7 != false)) {
                            b2 = 0;
                        }
                        if (b2 != 0) {
                            i2 = r11.l0();
                            if (cxbVar.p() || g84Var.b.b.c()) {
                                j2 = g84Var.b.d;
                            } else {
                                bk8 bk8Var = g84Var.b;
                                z27 z27Var = bk8Var.b;
                                long j3 = bk8Var.d;
                                Object obj = z27Var.a;
                                zwb zwbVar = r11.o;
                                cxbVar.g(obj, zwbVar);
                                j2 = j3 + zwbVar.e;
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
                    r11.w1(g84Var.b, 1, r14, r11.K, j, i, false);
                    return;
                }
                return;
            case 9:
                u74 u74Var = (u74) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = u74Var.a.t0;
                int size = arrayList7.size();
                while (i3 < size) {
                    Object obj2 = arrayList7.get(i3);
                    i3++;
                    ((okc) ((gkc) obj2)).K.onSurfaceTextureUpdated(surfaceTexture);
                }
                return;
            case 10:
                ((u9c) this.b).a((ArrayList) this.c);
                return;
            case 11:
                fg7.s1(((x94) this.b).a).Y3((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 12:
                vi7 vi7Var = (vi7) this.b;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.c;
                try {
                    try {
                        sQLitePreparedStatement = vi7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, tL_factCheck.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_factCheck.getObjectSize());
                        tL_factCheck.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e) {
                        ae4.g(e, true);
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
                ((ga4) this.b).a((Intent) this.c);
                return;
            case 14:
                fd4 fd4Var = (fd4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    ae4.g(e2, false);
                    if (gl.E1(e2)) {
                        LaunchActivity.E(1);
                    } else if (gl.F1(e2)) {
                        vja.h(fd4Var.L0);
                    }
                }
                if (fd4Var.S0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    gr5 gr5Var = fd4.l1;
                    if (gr5Var == null) {
                        fd4.l1 = new gr5(i8);
                    } else {
                        gr5Var.b();
                    }
                    fd4.l1.c(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        dd4 dd4Var = (dd4) arrayList8.get(i9);
                        fd4.l1.d(dd4Var.a);
                        fd4.l1.d(dd4Var.b);
                    }
                    synchronized (fd4Var) {
                        RandomAccessFile randomAccessFile = fd4Var.S0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        fd4Var.S0.write(fd4.l1.a, 0, i8);
                        fd4Var.Y0 = false;
                        if (fd4Var.Z0) {
                            try {
                                fd4Var.S0.getChannel().close();
                            } catch (Exception e3) {
                                ae4.g(e3, true);
                            }
                            fd4Var.S0.close();
                            fd4Var.S0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 15:
                fd4 fd4Var2 = (fd4) this.b;
                ?? r0 = fd4Var2.y && ((boolean[]) this.c)[0];
                int i10 = fd4Var2.J;
                ?? r22 = i10 > 0 && fd4Var2.a0 >= ((long) i10) && fd4Var2.j && fd4Var2.W0 < 3;
                long j4 = fd4Var2.b0;
                if (j4 == 0 || !(r0 == true || fd4Var2.a0 == j4 || r22 == true)) {
                    fd4Var2.q(-1);
                    return;
                }
                try {
                    fd4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    fd4Var2.h(0, true);
                    return;
                }
            case 16:
                vd4 vd4Var = (vd4) this.b;
                jr7[] jr7VarArr = (jr7[]) this.c;
                vd4Var.getNotificationCenter().n(jr7VarArr[0], nr7.U1);
                vd4Var.getNotificationCenter().n(jr7VarArr[0], nr7.V1);
                return;
            case 17:
                fd4 fd4Var3 = (fd4) ((vd4) this.b).w.get(vd4.s("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (fd4Var3 != null) {
                    if (fd4Var3.y) {
                        fd4Var3.o(false);
                    }
                    fd4Var3.V0 = true;
                    fd4Var3.W0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) fd4Var3.e1.d).remove(fd4Var3);
                    fd4Var3.e1.a(fd4Var3);
                    fd4Var3.e1.b(false);
                    return;
                }
                return;
            case 18:
                vd4 vd4Var2 = (vd4) this.b;
                vd4Var2.getDownloadController().I.removeAll((ArrayList) this.c);
                vd4Var2.getNotificationCenter().k(nr7.e5, new Object[0]);
                return;
            case 19:
                fd4 fd4Var4 = (fd4) this.b;
                xd4 xd4Var = (xd4) this.c;
                fd4Var4.a = true;
                xd4Var.b(false);
                return;
            case 20:
                String str3 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    ae4.j().a.write(ae4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str3 + "\n");
                    ae4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        ae4.j().a.write(ae4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    ae4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 21:
                ge4 ge4Var = (ge4) this.b;
                List list = (List) this.c;
                ge4Var.getClass();
                try {
                    ge4Var.c();
                    ge4Var.c.beginTransaction();
                    sQLitePreparedStatement = ge4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((o71) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        ae4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        ge4Var.c.commitTransaction();
                    }
                }
            case 22:
                ((ve4) this.b).getMessagesController().i4((TLRPC.User) this.c, false, false);
                return;
            case 23:
                ((ve4) this.b).getMediaDataController().T1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            case 24:
                gg4 gg4Var = (gg4) this.b;
                ((hd) this.c).dismiss();
                ig4 ig4Var = gg4Var.F.c;
                shc shcVar = ig4Var.x;
                if (shcVar != null) {
                    shcVar.a(ig4Var.d);
                }
                ig4Var.finishFragment();
                return;
            case 25:
                ?? r1 = (mh4) this.b;
                ig4 ig4Var2 = new ig4(r1.r, ((ch4) this.c).m);
                ig4Var2.y = new mg4(r1, b2);
                ig4Var2.x = new mg4(r1, b);
                r1.presentFragment(ig4Var2);
                return;
            case 26:
                mh4 mh4Var = (mh4) this.b;
                Runnable runnable = (Runnable) this.c;
                mh4Var.h = false;
                mh4Var.s = false;
                mh4Var.r.g = mh4Var.E;
                mh4Var.k0(true);
                mh4Var.getNotificationCenter().k(nr7.N2, new Object[0]);
                runnable.run();
                return;
            case 27:
                mh4 mh4Var2 = (mh4) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = mh4Var2.M;
                mh4Var2.O = false;
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject2;
                    mh4Var2.getMessagesController().c4(tL_chatlists_exportedInvites.chats, false);
                    mh4Var2.getMessagesController().j4(tL_chatlists_exportedInvites.users, false);
                    arrayList9.clear();
                    arrayList9.addAll(tL_chatlists_exportedInvites.invites);
                    mh4Var2.B0();
                }
                mh4Var2.N = 0;
                return;
            case 28:
                mh4 mh4Var3 = (mh4) this.b;
                hd hdVar = (hd) this.c;
                lf7 lf7Var = mh4Var3.r;
                if (hdVar != null) {
                    try {
                        hdVar.dismiss();
                    } catch (Exception e5) {
                        ae4.g(e5, true);
                    }
                }
                mh4Var3.getMessagesController().s4(lf7Var);
                vi7 messagesStorage = mh4Var3.getMessagesStorage();
                messagesStorage.a.c(new dc7(messagesStorage, lf7Var, (byte) 20));
                mh4Var3.finishFragment();
                return;
            default:
                mh4 mh4Var4 = (mh4) this.b;
                TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) this.c;
                mh4Var4.getClass();
                mh4Var4.r0(tL_chatlists_exportedChatlistInvite.invite);
                return;
        }
    }
}
