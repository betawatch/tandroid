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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class h34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h34(Object obj, Object obj2, byte b) {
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
                i34 i34Var = (i34) this.b;
                TLObject tLObject = (TLObject) this.c;
                k34 k34Var = i34Var.s;
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    b44 b44Var = k34Var.r;
                    int i3 = b44.B1;
                    cq7.w1(b44Var.a).p4(tL_contacts_resolvedPeer.users, false);
                    cq7.w1(b44Var.a).i4(tL_contacts_resolvedPeer.chats, false);
                    qs7.a0(b44Var.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                i34Var.n = true;
                i34Var.F();
                return;
            case 1:
                cq7.w1(((y44) this.b).a.a).B5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 2:
                cq7.w1(((k74) this.b).a.g1).B5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 3:
                k74 k74Var = (k74) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i4 = k74Var.a.g1;
                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                    i57.e0(i4).N1(tL_messages_stickerSet, true);
                    i57.e0(i4).U1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 4:
                f84 f84Var = (f84) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                f84Var.x.f = true;
                ArrayList arrayList = f84Var.K.t1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                f84Var.a(true);
                return;
            case 5:
                m84 m84Var = (m84) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                n84 n84Var = m84Var.a;
                n84Var.J.c0.d(false);
                ArrayList arrayList3 = n84Var.r;
                n84Var.I = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                n84Var.f();
                return;
            case 6:
                final m84 m84Var2 = (m84) this.b;
                final String str = (String) this.c;
                String[] H0 = cn.H0();
                n94 n94Var = m84Var2.a.J;
                if (!Arrays.equals(n94Var.a1, H0)) {
                    i57.e0(n94Var.g1).P(H0, false);
                }
                n94Var.a1 = H0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                cxc cxcVar = new cxc() { // from class: l84
                    @Override // cxc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b2 = b;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        m84 m84Var3 = m84Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b2) {
                            case 0:
                                i57.e0(m84Var3.a.J.g1).c2(true, str2, new se(m84Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                n94 n94Var2 = m84Var3.a.J;
                                if (xwa.D || yuc.h(n94Var2.g1).p()) {
                                    String M3 = cn.M3((str2 + "").toLowerCase());
                                    int i5 = n94Var2.g1;
                                    ArrayList u0 = i57.e0(n94Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String M32 = cn.M3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (M32.startsWith(M3) || M32.contains(" ".concat(M3))) {
                                                    arrayList9.add(new g84(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = i57.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String M33 = cn.M3(stickerSetCovered.set.title.toLowerCase());
                                                if (M33.startsWith(M3) || M33.contains(" ".concat(M3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet n0 = i57.e0(i5).n0(i57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new g84(stickerSetCovered, arrayList7));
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
                };
                uw1 uw1Var = new uw1(m84Var2, str, (byte) 21);
                final byte b2 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, cxcVar, uw1Var, new cxc() { // from class: l84
                    @Override // cxc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b22 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        m84 m84Var3 = m84Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b22) {
                            case 0:
                                i57.e0(m84Var3.a.J.g1).c2(true, str2, new se(m84Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                n94 n94Var2 = m84Var3.a.J;
                                if (xwa.D || yuc.h(n94Var2.g1).p()) {
                                    String M3 = cn.M3((str2 + "").toLowerCase());
                                    int i5 = n94Var2.g1;
                                    ArrayList u0 = i57.e0(n94Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String M32 = cn.M3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (M32.startsWith(M3) || M32.contains(" ".concat(M3))) {
                                                    arrayList9.add(new g84(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = i57.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String M33 = cn.M3(stickerSetCovered.set.title.toLowerCase());
                                                if (M33.startsWith(M3) || M33.contains(" ".concat(M3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet n0 = i57.e0(i5).n0(i57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new g84(stickerSetCovered, arrayList7));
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
                }, new uw1(m84Var2, arrayList4, (byte) 22), new cx0(m84Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 7:
                s84 s84Var = (s84) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer2 = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                int i5 = s84Var.P.g1;
                cq7.w1(i5).p4(tL_contacts_resolvedPeer2.users, false);
                cq7.w1(i5).i4(tL_contacts_resolvedPeer2.chats, false);
                qs7.a0(i5).q1(tL_contacts_resolvedPeer2.users, tL_contacts_resolvedPeer2.chats, true, true);
                String str2 = s84Var.x;
                s84Var.x = null;
                s84Var.F(str2, "", false, false, false);
                return;
            case 8:
                ((s84) this.b).F((String) this.c, "", true, false, false);
                return;
            case 9:
                ((ta4) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 10:
                yd4 yd4Var = (yd4) this.b;
                fe4 fe4Var = (fe4) this.c;
                int i6 = yd4Var.J - fe4Var.c;
                yd4Var.J = i6;
                if (fe4Var.d) {
                    yd4Var.K = fe4Var.e;
                    yd4Var.L = true;
                }
                if (i6 == 0) {
                    lbc lbcVar = fe4Var.b.a;
                    if (!yd4Var.p0.a.p() && lbcVar.p()) {
                        yd4Var.q0 = -1;
                        yd4Var.r0 = 0L;
                    }
                    if (!lbcVar.p()) {
                        List asList = Arrays.asList(((sw8) lbcVar).k);
                        tjf.q(asList.size() == yd4Var.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((ud4) yd4Var.p.get(i7)).c = (lbc) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (yd4Var.L) {
                        boolean z3 = fe4Var.b.a.p() && yd4Var.p0.a.p();
                        boolean b3 = fe4Var.b.b.b(yd4Var.p0.b);
                        boolean z4 = fe4Var.b.d == yd4Var.p0.s;
                        if (z3 || (b3 && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i2 = yd4Var.l0();
                            if (lbcVar.p() || fe4Var.b.b.c()) {
                                j2 = fe4Var.b.d;
                            } else {
                                nv8 nv8Var = fe4Var.b;
                                qc7 qc7Var = nv8Var.b;
                                long j3 = nv8Var.d;
                                Object obj = qc7Var.a;
                                ibc ibcVar = yd4Var.o;
                                lbcVar.g(obj, ibcVar);
                                j2 = j3 + ibcVar.e;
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
                    yd4Var.L = false;
                    yd4Var.z1(fe4Var.b, 1, z, yd4Var.K, j, i, false);
                    return;
                }
                return;
            case 11:
                sd4 sd4Var = (sd4) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = sd4Var.a.t0;
                int size = arrayList7.size();
                while (b < size) {
                    ((a1d) ((e0d) arrayList7.get(b))).N.onSurfaceTextureUpdated(surfaceTexture);
                    b++;
                }
                return;
            case 12:
                ((ooc) this.b).a((ArrayList) this.c);
                return;
            case 13:
                cq7.w1(((dg4) this.b).a).e4((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 14:
                qs7 qs7Var = (qs7) this.b;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.c;
                try {
                    try {
                        sQLitePreparedStatement = qs7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, tL_factCheck.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_factCheck.getObjectSize());
                        tL_factCheck.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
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
                pq2 pq2Var = (pq2) this.b;
                ((il6) pq2Var.b).e(-1, new yx3(pq2Var, (mmc) this.c));
                return;
            case 16:
                ((mg4) this.b).a((Intent) this.c);
                return;
            case 17:
                ki4 ki4Var = (ki4) this.b;
                String str3 = (String) this.c;
                TextView textView = ki4Var.c;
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
                wj4 wj4Var = (wj4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    rk4.g(e2, false);
                    if (cn.H1(e2)) {
                        LaunchActivity.E(1);
                    } else if (cn.I1(e2)) {
                        xwa.h(wj4Var.M0);
                    }
                }
                if (wj4Var.T0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    p06 p06Var = wj4.m1;
                    if (p06Var == null) {
                        wj4.m1 = new p06(i8);
                    } else {
                        p06Var.b();
                    }
                    wj4.m1.d(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        uj4 uj4Var = (uj4) arrayList8.get(i9);
                        wj4.m1.e(uj4Var.a);
                        wj4.m1.e(uj4Var.b);
                    }
                    synchronized (wj4Var) {
                        RandomAccessFile randomAccessFile = wj4Var.T0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        wj4Var.T0.write(wj4.m1.a, 0, i8);
                        wj4Var.Z0 = false;
                        if (wj4Var.a1) {
                            try {
                                wj4Var.T0.getChannel().close();
                            } catch (Exception e3) {
                                rk4.g(e3, true);
                            }
                            wj4Var.T0.close();
                            wj4Var.T0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 20:
                wj4 wj4Var2 = (wj4) this.b;
                boolean z5 = wj4Var2.z && ((boolean[]) this.c)[0];
                int i10 = wj4Var2.K;
                boolean z6 = i10 > 0 && wj4Var2.b0 >= ((long) i10) && wj4Var2.j && wj4Var2.X0 < 3;
                long j4 = wj4Var2.c0;
                if (j4 == 0 || !(z5 || wj4Var2.b0 == j4 || z6)) {
                    wj4Var2.q(-1);
                    return;
                }
                try {
                    wj4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    wj4Var2.h(0, true);
                    return;
                }
            case 21:
                mk4 mk4Var = (mk4) this.b;
                r28[] r28VarArr = (r28[]) this.c;
                mk4Var.getNotificationCenter().n(r28VarArr[0], v28.W1);
                mk4Var.getNotificationCenter().n(r28VarArr[0], v28.X1);
                return;
            case 22:
                wj4 wj4Var3 = (wj4) ((mk4) this.b).w.get(mk4.t("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (wj4Var3 != null) {
                    if (wj4Var3.z) {
                        wj4Var3.o(false);
                    }
                    wj4Var3.W0 = true;
                    wj4Var3.X0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) wj4Var3.f1.d).remove(wj4Var3);
                    wj4Var3.f1.a(wj4Var3);
                    wj4Var3.f1.b(false);
                    return;
                }
                return;
            case 23:
                mk4 mk4Var2 = (mk4) this.b;
                mk4Var2.getDownloadController().L.removeAll((ArrayList) this.c);
                mk4Var2.getNotificationCenter().k(v28.k5, new Object[0]);
                return;
            case 24:
                wj4 wj4Var4 = (wj4) this.b;
                ok4 ok4Var = (ok4) this.c;
                wj4Var4.a = true;
                ok4Var.b(false);
                return;
            case 25:
                String str4 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    rk4.j().a.write(rk4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    rk4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        rk4.j().a.write(rk4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    rk4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 26:
                zk4 zk4Var = (zk4) this.b;
                List list = (List) this.c;
                zk4Var.getClass();
                try {
                    zk4Var.c();
                    zk4Var.c.beginTransaction();
                    sQLitePreparedStatement = zk4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((ea1) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        rk4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        zk4Var.c.commitTransaction();
                    }
                }
            case 27:
                ((ol4) this.b).getMessagesController().o4((TLRPC.User) this.c, false, false);
                return;
            case 28:
                ((ol4) this.b).getMediaDataController().U1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            default:
                zm4 zm4Var = (zm4) this.b;
                ((ef) this.c).dismiss();
                bn4 bn4Var = zm4Var.I.c;
                cxc cxcVar2 = bn4Var.x;
                if (cxcVar2 != null) {
                    cxcVar2.a(bn4Var.d);
                }
                bn4Var.finishFragment();
                return;
        }
    }
}
