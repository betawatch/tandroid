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
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a34(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x013b, code lost:
    
        if (r8 != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x014c, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r11v2, types: [r94] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r1v97, types: [nj4, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v62 */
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
                l34 l34Var = (l34) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i4 = l34Var.a.d1;
                if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                    qy6.d0(i4).M1(tL_messages_stickerSet, true);
                    qy6.d0(i4).T1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 1:
                h44 h44Var = (h44) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                h44Var.x.f = true;
                ArrayList arrayList = h44Var.H.q1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                h44Var.a(true);
                return;
            case 2:
                o44 o44Var = (o44) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                p44 p44Var = o44Var.a;
                p44Var.G.W.d(false);
                ArrayList arrayList3 = p44Var.r;
                p44Var.F = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                p44Var.f();
                return;
            case 3:
                final o44 o44Var2 = (o44) this.b;
                final String str = (String) this.c;
                String[] G0 = bm.G0();
                p54 p54Var = o44Var2.a.G;
                if (!Arrays.equals(p54Var.X0, G0)) {
                    qy6.d0(p54Var.d1).O(G0, false);
                }
                p54Var.X0 = G0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                final byte b3 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, new zmc() { // from class: n44
                    @Override // zmc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b3;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        o44 o44Var3 = o44Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                qy6.d0(o44Var3.a.G.d1).b2(true, str2, new rd(o44Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                p54 p54Var2 = o44Var3.a.G;
                                if (hoa.E || glc.h(p54Var2.d1).p()) {
                                    String L3 = bm.L3((str2 + "").toLowerCase());
                                    int i5 = p54Var2.d1;
                                    ArrayList t0 = qy6.d0(p54Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String L32 = bm.L3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                                    arrayList9.add(new i44(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = qy6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String L33 = bm.L3(stickerSetCovered.set.title.toLowerCase());
                                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = qy6.d0(i5).m0(qy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new i44(stickerSetCovered, arrayList7));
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
                }, new ux1((Object) o44Var2, (Object) str, (byte) 19), new zmc() { // from class: n44
                    @Override // zmc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        o44 o44Var3 = o44Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                qy6.d0(o44Var3.a.G.d1).b2(true, str2, new rd(o44Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                p54 p54Var2 = o44Var3.a.G;
                                if (hoa.E || glc.h(p54Var2.d1).p()) {
                                    String L3 = bm.L3((str2 + "").toLowerCase());
                                    int i5 = p54Var2.d1;
                                    ArrayList t0 = qy6.d0(p54Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String L32 = bm.L3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                                    arrayList9.add(new i44(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = qy6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String L33 = bm.L3(stickerSetCovered.set.title.toLowerCase());
                                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = qy6.d0(i5).m0(qy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new i44(stickerSetCovered, arrayList7));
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
                }, new ux1((Object) o44Var2, (Object) arrayList4, (byte) 20), new qv0(o44Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 4:
                u44 u44Var = (u44) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                int i5 = u44Var.M.d1;
                mj7.s1(i5).k4(tL_contacts_resolvedPeer.users, false);
                mj7.s1(i5).d4(tL_contacts_resolvedPeer.chats, false);
                am7.a0(i5).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = u44Var.x;
                u44Var.x = null;
                u44Var.F(str2, "", false, false, false);
                return;
            case 5:
                ((u44) this.b).F((String) this.c, "", true, false, false);
                return;
            case 6:
                ((s64) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 7:
                ?? r11 = (r94) this.b;
                y94 y94Var = (y94) this.c;
                int i6 = r11.J - y94Var.c;
                r11.J = i6;
                if (y94Var.d) {
                    r11.K = y94Var.e;
                    r11.L = true;
                }
                if (i6 == 0) {
                    j2c j2cVar = y94Var.b.a;
                    if (!r11.p0.a.p() && j2cVar.p()) {
                        r11.q0 = -1;
                        r11.r0 = 0L;
                    }
                    if (!j2cVar.p()) {
                        List asList = Arrays.asList(((mp8) j2cVar).k);
                        m7f.p(asList.size() == r11.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((o94) r11.p.get(i7)).c = (j2c) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (r11.L) {
                        ?? r2 = y94Var.b.a.p() && r11.p0.a.p();
                        boolean b4 = y94Var.b.b.b(r11.p0.b);
                        ?? r7 = y94Var.b.d == r11.p0.s;
                        if (r2 != false || (b4 && r7 != false)) {
                            b2 = 0;
                        }
                        if (b2 != 0) {
                            i2 = r11.l0();
                            if (j2cVar.p() || y94Var.b.b.c()) {
                                j2 = y94Var.b.d;
                            } else {
                                io8 io8Var = y94Var.b;
                                a67 a67Var = io8Var.b;
                                long j3 = io8Var.d;
                                Object obj = a67Var.a;
                                g2c g2cVar = r11.o;
                                j2cVar.g(obj, g2cVar);
                                j2 = j3 + g2cVar.e;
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
                    r11.w1(y94Var.b, 1, r14, r11.K, j, i, false);
                    return;
                }
                return;
            case 8:
                m94 m94Var = (m94) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = m94Var.a.t0;
                int size = arrayList7.size();
                while (i3 < size) {
                    Object obj2 = arrayList7.get(i3);
                    i3++;
                    ((vpc) ((npc) obj2)).K.onSurfaceTextureUpdated(surfaceTexture);
                }
                return;
            case 9:
                ((zec) this.b).a((ArrayList) this.c);
                return;
            case 10:
                mj7.s1(((ob4) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 11:
                am7 am7Var = (am7) this.b;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.c;
                try {
                    try {
                        sQLitePreparedStatement = am7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, tL_factCheck.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_factCheck.getObjectSize());
                        tL_factCheck.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e) {
                        cg4.g(e, true);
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
            case 12:
                ((xb4) this.b).a((Intent) this.c);
                return;
            case 13:
                vd4 vd4Var = (vd4) this.b;
                String str3 = (String) this.c;
                TextView textView = vd4Var.c;
                textView.setText(str3);
                textView.animate().alpha(1.0f).setDuration(125L).withEndAction(null).start();
                return;
            case 14:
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
            case 15:
                hf4 hf4Var = (hf4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    cg4.g(e2, false);
                    if (bm.G1(e2)) {
                        LaunchActivity.E(1);
                    } else if (bm.H1(e2)) {
                        hoa.h(hf4Var.L0);
                    }
                }
                if (hf4Var.S0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    qu5 qu5Var = hf4.l1;
                    if (qu5Var == null) {
                        hf4.l1 = new qu5(i8);
                    } else {
                        qu5Var.b();
                    }
                    hf4.l1.c(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        ff4 ff4Var = (ff4) arrayList8.get(i9);
                        hf4.l1.d(ff4Var.a);
                        hf4.l1.d(ff4Var.b);
                    }
                    synchronized (hf4Var) {
                        RandomAccessFile randomAccessFile = hf4Var.S0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        hf4Var.S0.write(hf4.l1.a, 0, i8);
                        hf4Var.Y0 = false;
                        if (hf4Var.Z0) {
                            try {
                                hf4Var.S0.getChannel().close();
                            } catch (Exception e3) {
                                cg4.g(e3, true);
                            }
                            hf4Var.S0.close();
                            hf4Var.S0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 16:
                hf4 hf4Var2 = (hf4) this.b;
                ?? r0 = hf4Var2.y && ((boolean[]) this.c)[0];
                int i10 = hf4Var2.J;
                ?? r22 = i10 > 0 && hf4Var2.a0 >= ((long) i10) && hf4Var2.j && hf4Var2.W0 < 3;
                long j4 = hf4Var2.b0;
                if (j4 == 0 || !(r0 == true || hf4Var2.a0 == j4 || r22 == true)) {
                    hf4Var2.q(-1);
                    return;
                }
                try {
                    hf4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    hf4Var2.h(0, true);
                    return;
                }
            case 17:
                xf4 xf4Var = (xf4) this.b;
                ov7[] ov7VarArr = (ov7[]) this.c;
                xf4Var.getNotificationCenter().n(ov7VarArr[0], sv7.W1);
                xf4Var.getNotificationCenter().n(ov7VarArr[0], sv7.X1);
                return;
            case 18:
                hf4 hf4Var3 = (hf4) ((xf4) this.b).w.get(xf4.s("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (hf4Var3 != null) {
                    if (hf4Var3.y) {
                        hf4Var3.o(false);
                    }
                    hf4Var3.V0 = true;
                    hf4Var3.W0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) hf4Var3.e1.d).remove(hf4Var3);
                    hf4Var3.e1.a(hf4Var3);
                    hf4Var3.e1.b(false);
                    return;
                }
                return;
            case 19:
                xf4 xf4Var2 = (xf4) this.b;
                xf4Var2.getDownloadController().I.removeAll((ArrayList) this.c);
                xf4Var2.getNotificationCenter().k(sv7.g5, new Object[0]);
                return;
            case 20:
                hf4 hf4Var4 = (hf4) this.b;
                zf4 zf4Var = (zf4) this.c;
                hf4Var4.a = true;
                zf4Var.b(false);
                return;
            case 21:
                String str4 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    cg4.j().a.write(cg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    cg4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        cg4.j().a.write(cg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    cg4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 22:
                jg4 jg4Var = (jg4) this.b;
                List list = (List) this.c;
                jg4Var.getClass();
                try {
                    jg4Var.c();
                    jg4Var.c.beginTransaction();
                    sQLitePreparedStatement = jg4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((o81) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        cg4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        jg4Var.c.commitTransaction();
                    }
                }
            case 23:
                ((yg4) this.b).getMessagesController().j4((TLRPC.User) this.c, false, false);
                return;
            case 24:
                ((yg4) this.b).getMediaDataController().T1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            case 25:
                ii4 ii4Var = (ii4) this.b;
                ((de) this.c).dismiss();
                ki4 ki4Var = ii4Var.F.c;
                zmc zmcVar = ki4Var.x;
                if (zmcVar != null) {
                    zmcVar.a(ki4Var.d);
                }
                ki4Var.finishFragment();
                return;
            case 26:
                ?? r1 = (nj4) this.b;
                ki4 ki4Var2 = new ki4(r1.r, ((ej4) this.c).m);
                ki4Var2.y = new oi4(r1, b2);
                ki4Var2.x = new oi4(r1, b);
                r1.presentFragment(ki4Var2);
                return;
            case 27:
                nj4 nj4Var = (nj4) this.b;
                Runnable runnable2 = (Runnable) this.c;
                nj4Var.h = false;
                nj4Var.s = false;
                nj4Var.r.g = nj4Var.E;
                nj4Var.m0(true);
                nj4Var.getNotificationCenter().k(sv7.P2, new Object[0]);
                runnable2.run();
                return;
            case 28:
                nj4 nj4Var2 = (nj4) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = nj4Var2.M;
                nj4Var2.O = false;
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject2;
                    nj4Var2.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                    nj4Var2.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                    arrayList9.clear();
                    arrayList9.addAll(tL_chatlists_exportedInvites.invites);
                    nj4Var2.D0();
                }
                nj4Var2.N = 0;
                return;
            default:
                nj4 nj4Var3 = (nj4) this.b;
                de deVar = (de) this.c;
                ri7 ri7Var = nj4Var3.r;
                if (deVar != null) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e5) {
                        cg4.g(e5, true);
                    }
                }
                nj4Var3.getMessagesController().t4(ri7Var);
                am7 messagesStorage = nj4Var3.getMessagesStorage();
                messagesStorage.a.b(new bf7(messagesStorage, ri7Var, (byte) 27));
                nj4Var3.finishFragment();
                return;
        }
    }
}
