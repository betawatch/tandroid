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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class s34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s34(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b6, code lost:
    
        if (r8 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c7, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r0v69 */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r11v2, types: [vc4] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r1v109, types: [bn4, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v64 */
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
                ep7.s1(((t34) this.c).a.a).w5((TLRPC.EmojiStatus) this.b, null);
                return;
            case 1:
                ep7.s1(((f64) this.c).a.g1).w5((TLRPC.EmojiStatus) this.b, null);
                return;
            case 2:
                f64 f64Var = (f64) this.c;
                TLObject tLObject = (TLObject) this.b;
                int i4 = f64Var.a.g1;
                if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                    l47.d0(i4).M1(tL_messages_stickerSet, true);
                    l47.d0(i4).T1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 3:
                a74 a74Var = (a74) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.b;
                a74Var.x.f = true;
                ArrayList arrayList = a74Var.K.t1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                a74Var.a(true);
                return;
            case 4:
                h74 h74Var = (h74) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                i74 i74Var = h74Var.a;
                i74Var.J.c0.d(false);
                ArrayList arrayList3 = i74Var.r;
                i74Var.I = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                i74Var.f();
                return;
            case 5:
                final h74 h74Var2 = (h74) this.c;
                final String str = (String) this.b;
                String[] G0 = cm.G0();
                i84 i84Var = h74Var2.a.J;
                if (!Arrays.equals(i84Var.a1, G0)) {
                    l47.d0(i84Var.g1).O(G0, false);
                }
                i84Var.a1 = G0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                final byte b3 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, new yvc() { // from class: g74
                    @Override // yvc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b3;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        h74 h74Var3 = h74Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                l47.d0(h74Var3.a.J.g1).b2(true, str2, new sd(h74Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                i84 i84Var2 = h74Var3.a.J;
                                if (hwa.E || ztc.h(i84Var2.g1).p()) {
                                    String L3 = cm.L3((str2 + "").toLowerCase());
                                    int i5 = i84Var2.g1;
                                    ArrayList t0 = l47.d0(i84Var2.g1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String L32 = cm.L3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                                    arrayList9.add(new b74(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = l47.d0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String L33 = cm.L3(stickerSetCovered.set.title.toLowerCase());
                                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = l47.d0(i5).m0(l47.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new b74(stickerSetCovered, arrayList7));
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
                }, new py1((Object) h74Var2, (Object) str, (byte) 19), new yvc() { // from class: g74
                    @Override // yvc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        h74 h74Var3 = h74Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                l47.d0(h74Var3.a.J.g1).b2(true, str2, new sd(h74Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                i84 i84Var2 = h74Var3.a.J;
                                if (hwa.E || ztc.h(i84Var2.g1).p()) {
                                    String L3 = cm.L3((str2 + "").toLowerCase());
                                    int i5 = i84Var2.g1;
                                    ArrayList t0 = l47.d0(i84Var2.g1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String L32 = cm.L3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                                    arrayList9.add(new b74(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = l47.d0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String L33 = cm.L3(stickerSetCovered.set.title.toLowerCase());
                                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = l47.d0(i5).m0(l47.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new b74(stickerSetCovered, arrayList7));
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
                }, new py1((Object) h74Var2, (Object) arrayList4, (byte) 20), new ew0(h74Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 6:
                n74 n74Var = (n74) this.c;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.b);
                int i5 = n74Var.P.g1;
                ep7.s1(i5).k4(tL_contacts_resolvedPeer.users, false);
                ep7.s1(i5).d4(tL_contacts_resolvedPeer.chats, false);
                sr7.a0(i5).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = n74Var.x;
                n74Var.x = null;
                n74Var.F(str2, "", false, false, false);
                return;
            case 7:
                ((n74) this.c).F((String) this.b, "", true, false, false);
                return;
            case 8:
                ((o94) this.c).a.setOnClickListener((View.OnClickListener) this.b);
                return;
            case 9:
                ?? r11 = (vc4) this.c;
                cd4 cd4Var = (cd4) this.b;
                int i6 = r11.J - cd4Var.c;
                r11.J = i6;
                if (cd4Var.d) {
                    r11.K = cd4Var.e;
                    r11.L = true;
                }
                if (i6 == 0) {
                    uac uacVar = cd4Var.b.a;
                    if (!r11.p0.a.p() && uacVar.p()) {
                        r11.q0 = -1;
                        r11.r0 = 0L;
                    }
                    if (!uacVar.p()) {
                        List asList = Arrays.asList(((fw8) uacVar).k);
                        nif.q(asList.size() == r11.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((rc4) r11.p.get(i7)).c = (uac) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (r11.L) {
                        ?? r2 = cd4Var.b.a.p() && r11.p0.a.p();
                        boolean b4 = cd4Var.b.b.b(r11.p0.b);
                        ?? r7 = cd4Var.b.d == r11.p0.s;
                        if (r2 != false || (b4 && r7 != false)) {
                            b2 = 0;
                        }
                        if (b2 != 0) {
                            i2 = r11.l0();
                            if (uacVar.p() || cd4Var.b.b.c()) {
                                j2 = cd4Var.b.d;
                            } else {
                                av8 av8Var = cd4Var.b;
                                sb7 sb7Var = av8Var.b;
                                long j3 = av8Var.d;
                                Object obj = sb7Var.a;
                                rac racVar = r11.o;
                                uacVar.g(obj, racVar);
                                j2 = j3 + racVar.e;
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
                    r11.z1(cd4Var.b, 1, r14, r11.K, j, i, false);
                    return;
                }
                return;
            case 10:
                pc4 pc4Var = (pc4) this.c;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.b;
                ArrayList arrayList7 = pc4Var.a.t0;
                int size = arrayList7.size();
                while (i3 < size) {
                    Object obj2 = arrayList7.get(i3);
                    i3++;
                    ((b0d) ((fzc) obj2)).N.onSurfaceTextureUpdated(surfaceTexture);
                }
                return;
            case 11:
                ((rnc) this.c).a((ArrayList) this.b);
                return;
            case 12:
                ep7.s1(((bf4) this.c).a).Z3((TLRPC.Updates) ((TLObject) this.b), false);
                return;
            case 13:
                sr7 sr7Var = (sr7) this.c;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.b;
                try {
                    try {
                        sQLitePreparedStatement = sr7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, tL_factCheck.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_factCheck.getObjectSize());
                        tL_factCheck.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e) {
                        pj4.g(e, true);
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
                pp2 pp2Var = (pp2) this.c;
                ((bk6) pp2Var.b).e(-1, new b04(pp2Var, (qlc) this.b));
                return;
            case 15:
                ((kf4) this.c).a((Intent) this.b);
                return;
            case 16:
                ih4 ih4Var = (ih4) this.c;
                String str3 = (String) this.b;
                TextView textView = ih4Var.c;
                textView.setText(str3);
                textView.animate().alpha(1.0f).setDuration(125L).withEndAction(null).start();
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.c;
                Runnable runnable = (Runnable) this.b;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                ui4 ui4Var = (ui4) this.c;
                ArrayList arrayList8 = (ArrayList) this.b;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    pj4.g(e2, false);
                    if (cm.G1(e2)) {
                        LaunchActivity.E(1);
                    } else if (cm.H1(e2)) {
                        hwa.h(ui4Var.L0);
                    }
                }
                if (ui4Var.S0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    mz5 mz5Var = ui4.l1;
                    if (mz5Var == null) {
                        ui4.l1 = new mz5(i8);
                    } else {
                        mz5Var.b();
                    }
                    ui4.l1.c(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        si4 si4Var = (si4) arrayList8.get(i9);
                        ui4.l1.d(si4Var.a);
                        ui4.l1.d(si4Var.b);
                    }
                    synchronized (ui4Var) {
                        RandomAccessFile randomAccessFile = ui4Var.S0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        ui4Var.S0.write(ui4.l1.a, 0, i8);
                        ui4Var.Y0 = false;
                        if (ui4Var.Z0) {
                            try {
                                ui4Var.S0.getChannel().close();
                            } catch (Exception e3) {
                                pj4.g(e3, true);
                            }
                            ui4Var.S0.close();
                            ui4Var.S0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 19:
                ui4 ui4Var2 = (ui4) this.c;
                ?? r0 = ui4Var2.y && ((boolean[]) this.b)[0];
                int i10 = ui4Var2.J;
                ?? r22 = i10 > 0 && ui4Var2.a0 >= ((long) i10) && ui4Var2.j && ui4Var2.W0 < 3;
                long j4 = ui4Var2.b0;
                if (j4 == 0 || !(r0 == true || ui4Var2.a0 == j4 || r22 == true)) {
                    ui4Var2.q(-1);
                    return;
                }
                try {
                    ui4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    ui4Var2.h(0, true);
                    return;
                }
            case 20:
                kj4 kj4Var = (kj4) this.c;
                r18[] r18VarArr = (r18[]) this.b;
                kj4Var.getNotificationCenter().n(r18VarArr[0], v18.W1);
                kj4Var.getNotificationCenter().n(r18VarArr[0], v18.X1);
                return;
            case 21:
                ui4 ui4Var3 = (ui4) ((kj4) this.c).w.get(kj4.s("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.b));
                if (ui4Var3 != null) {
                    if (ui4Var3.y) {
                        ui4Var3.o(false);
                    }
                    ui4Var3.V0 = true;
                    ui4Var3.W0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) ui4Var3.e1.d).remove(ui4Var3);
                    ui4Var3.e1.a(ui4Var3);
                    ui4Var3.e1.b(false);
                    return;
                }
                return;
            case 22:
                kj4 kj4Var2 = (kj4) this.c;
                kj4Var2.getDownloadController().L.removeAll((ArrayList) this.b);
                kj4Var2.getNotificationCenter().k(v18.g5, new Object[0]);
                return;
            case 23:
                ui4 ui4Var4 = (ui4) this.c;
                mj4 mj4Var = (mj4) this.b;
                ui4Var4.a = true;
                mj4Var.b(false);
                return;
            case 24:
                String str4 = (String) this.c;
                Throwable th2 = (Throwable) this.b;
                try {
                    pj4.j().a.write(pj4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    pj4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        pj4.j().a.write(pj4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    pj4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 25:
                xj4 xj4Var = (xj4) this.c;
                List list = (List) this.b;
                xj4Var.getClass();
                try {
                    xj4Var.c();
                    xj4Var.c.beginTransaction();
                    sQLitePreparedStatement = xj4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((f91) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        pj4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        xj4Var.c.commitTransaction();
                    }
                }
            case 26:
                ((mk4) this.c).getMessagesController().j4((TLRPC.User) this.b, false, false);
                return;
            case 27:
                ((mk4) this.c).getMediaDataController().T1((TLRPC.TL_messages_stickerSet) this.b);
                return;
            case 28:
                xl4 xl4Var = (xl4) this.c;
                ((ee) this.b).dismiss();
                zl4 zl4Var = xl4Var.I.c;
                yvc yvcVar = zl4Var.x;
                if (yvcVar != null) {
                    yvcVar.a(zl4Var.d);
                }
                zl4Var.finishFragment();
                return;
            default:
                ?? r1 = (bn4) this.c;
                zl4 zl4Var2 = new zl4(r1.r, ((tm4) this.b).m);
                zl4Var2.y = new dm4(r1, b2);
                zl4Var2.x = new dm4(r1, b);
                r1.presentFragment(zl4Var2);
                return;
        }
    }
}
