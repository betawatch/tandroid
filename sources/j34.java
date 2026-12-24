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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class j34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j34(Object obj, Object obj2, byte b) {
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
                k34 k34Var = (k34) this.b;
                TLObject tLObject = (TLObject) this.c;
                m34 m34Var = k34Var.s;
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    d44 d44Var = m34Var.r;
                    int i3 = d44.B1;
                    pq7.v1(d44Var.a).o4(tL_contacts_resolvedPeer.users, false);
                    pq7.v1(d44Var.a).h4(tL_contacts_resolvedPeer.chats, false);
                    et7.a0(d44Var.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                k34Var.n = true;
                k34Var.F();
                return;
            case 1:
                pq7.v1(((a54) this.b).a.a).A5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 2:
                pq7.v1(((m74) this.b).a.g1).A5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 3:
                m74 m74Var = (m74) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i4 = m74Var.a.g1;
                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                    x57.e0(i4).N1(tL_messages_stickerSet, true);
                    x57.e0(i4).U1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 4:
                h84 h84Var = (h84) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                h84Var.x.f = true;
                ArrayList arrayList = h84Var.K.t1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                h84Var.a(true);
                return;
            case 5:
                o84 o84Var = (o84) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                p84 p84Var = o84Var.a;
                p84Var.J.c0.d(false);
                ArrayList arrayList3 = p84Var.r;
                p84Var.I = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                p84Var.f();
                return;
            case 6:
                final o84 o84Var2 = (o84) this.b;
                final String str = (String) this.c;
                String[] H0 = cn.H0();
                p94 p94Var = o84Var2.a.J;
                if (!Arrays.equals(p94Var.a1, H0)) {
                    x57.e0(p94Var.g1).P(H0, false);
                }
                p94Var.a1 = H0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                kyc kycVar = new kyc() { // from class: n84
                    @Override // kyc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b2 = b;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        o84 o84Var3 = o84Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b2) {
                            case 0:
                                x57.e0(o84Var3.a.J.g1).c2(true, str2, new se(o84Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                p94 p94Var2 = o84Var3.a.J;
                                if (yxa.D || hwc.h(p94Var2.g1).p()) {
                                    String M3 = cn.M3((str2 + "").toLowerCase());
                                    int i5 = p94Var2.g1;
                                    ArrayList u0 = x57.e0(p94Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String M32 = cn.M3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (M32.startsWith(M3) || M32.contains(" ".concat(M3))) {
                                                    arrayList9.add(new i84(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = x57.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String M33 = cn.M3(stickerSetCovered.set.title.toLowerCase());
                                                if (M33.startsWith(M3) || M33.contains(" ".concat(M3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet n0 = x57.e0(i5).n0(x57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new i84(stickerSetCovered, arrayList7));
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
                ww1 ww1Var = new ww1(o84Var2, str, (byte) 21);
                final byte b2 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, kycVar, ww1Var, new kyc() { // from class: n84
                    @Override // kyc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b22 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        o84 o84Var3 = o84Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b22) {
                            case 0:
                                x57.e0(o84Var3.a.J.g1).c2(true, str2, new se(o84Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                p94 p94Var2 = o84Var3.a.J;
                                if (yxa.D || hwc.h(p94Var2.g1).p()) {
                                    String M3 = cn.M3((str2 + "").toLowerCase());
                                    int i5 = p94Var2.g1;
                                    ArrayList u0 = x57.e0(p94Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String M32 = cn.M3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (M32.startsWith(M3) || M32.contains(" ".concat(M3))) {
                                                    arrayList9.add(new i84(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = x57.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String M33 = cn.M3(stickerSetCovered.set.title.toLowerCase());
                                                if (M33.startsWith(M3) || M33.contains(" ".concat(M3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet n0 = x57.e0(i5).n0(x57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new i84(stickerSetCovered, arrayList7));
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
                }, new ww1(o84Var2, arrayList4, (byte) 22), new dx0(o84Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 7:
                u84 u84Var = (u84) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer2 = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                int i5 = u84Var.P.g1;
                pq7.v1(i5).o4(tL_contacts_resolvedPeer2.users, false);
                pq7.v1(i5).h4(tL_contacts_resolvedPeer2.chats, false);
                et7.a0(i5).q1(tL_contacts_resolvedPeer2.users, tL_contacts_resolvedPeer2.chats, true, true);
                String str2 = u84Var.x;
                u84Var.x = null;
                u84Var.F(str2, "", false, false, false);
                return;
            case 8:
                ((u84) this.b).F((String) this.c, "", true, false, false);
                return;
            case 9:
                ((va4) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 10:
                ae4 ae4Var = (ae4) this.b;
                he4 he4Var = (he4) this.c;
                int i6 = ae4Var.J - he4Var.c;
                ae4Var.J = i6;
                if (he4Var.d) {
                    ae4Var.K = he4Var.e;
                    ae4Var.L = true;
                }
                if (i6 == 0) {
                    wcc wccVar = he4Var.b.a;
                    if (!ae4Var.p0.a.p() && wccVar.p()) {
                        ae4Var.q0 = -1;
                        ae4Var.r0 = 0L;
                    }
                    if (!wccVar.p()) {
                        List asList = Arrays.asList(((sx8) wccVar).k);
                        alf.q(asList.size() == ae4Var.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((wd4) ae4Var.p.get(i7)).c = (wcc) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (ae4Var.L) {
                        boolean z3 = he4Var.b.a.p() && ae4Var.p0.a.p();
                        boolean b3 = he4Var.b.b.b(ae4Var.p0.b);
                        boolean z4 = he4Var.b.d == ae4Var.p0.s;
                        if (z3 || (b3 && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i2 = ae4Var.l0();
                            if (wccVar.p() || he4Var.b.b.c()) {
                                j2 = he4Var.b.d;
                            } else {
                                nw8 nw8Var = he4Var.b;
                                fd7 fd7Var = nw8Var.b;
                                long j3 = nw8Var.d;
                                Object obj = fd7Var.a;
                                tcc tccVar = ae4Var.o;
                                wccVar.g(obj, tccVar);
                                j2 = j3 + tccVar.e;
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
                    ae4Var.L = false;
                    ae4Var.z1(he4Var.b, 1, z, ae4Var.K, j, i, false);
                    return;
                }
                return;
            case 11:
                ud4 ud4Var = (ud4) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = ud4Var.a.t0;
                int size = arrayList7.size();
                while (b < size) {
                    ((m2d) ((q1d) arrayList7.get(b))).N.onSurfaceTextureUpdated(surfaceTexture);
                    b++;
                }
                return;
            case 12:
                ((xpc) this.b).a((ArrayList) this.c);
                return;
            case 13:
                pq7.v1(((fg4) this.b).a).d4((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 14:
                et7 et7Var = (et7) this.b;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.c;
                try {
                    try {
                        sQLitePreparedStatement = et7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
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
                        tk4.g(e, true);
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
                rq2 rq2Var = (rq2) this.b;
                ((kl6) rq2Var.b).e(-1, new ay3(rq2Var, (unc) this.c));
                return;
            case 16:
                ((og4) this.b).a((Intent) this.c);
                return;
            case 17:
                mi4 mi4Var = (mi4) this.b;
                String str3 = (String) this.c;
                TextView textView = mi4Var.c;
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
                yj4 yj4Var = (yj4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    tk4.g(e2, false);
                    if (cn.H1(e2)) {
                        LaunchActivity.E(1);
                    } else if (cn.I1(e2)) {
                        yxa.h(yj4Var.M0);
                    }
                }
                if (yj4Var.T0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    t06 t06Var = yj4.m1;
                    if (t06Var == null) {
                        yj4.m1 = new t06(i8);
                    } else {
                        t06Var.b();
                    }
                    yj4.m1.d(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        wj4 wj4Var = (wj4) arrayList8.get(i9);
                        yj4.m1.e(wj4Var.a);
                        yj4.m1.e(wj4Var.b);
                    }
                    synchronized (yj4Var) {
                        RandomAccessFile randomAccessFile = yj4Var.T0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        yj4Var.T0.write(yj4.m1.a, 0, i8);
                        yj4Var.Z0 = false;
                        if (yj4Var.a1) {
                            try {
                                yj4Var.T0.getChannel().close();
                            } catch (Exception e3) {
                                tk4.g(e3, true);
                            }
                            yj4Var.T0.close();
                            yj4Var.T0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 20:
                yj4 yj4Var2 = (yj4) this.b;
                boolean z5 = yj4Var2.z && ((boolean[]) this.c)[0];
                int i10 = yj4Var2.K;
                boolean z6 = i10 > 0 && yj4Var2.b0 >= ((long) i10) && yj4Var2.j && yj4Var2.X0 < 3;
                long j4 = yj4Var2.c0;
                if (j4 == 0 || !(z5 || yj4Var2.b0 == j4 || z6)) {
                    yj4Var2.q(-1);
                    return;
                }
                try {
                    yj4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    yj4Var2.h(0, true);
                    return;
                }
            case 21:
                ok4 ok4Var = (ok4) this.b;
                f38[] f38VarArr = (f38[]) this.c;
                ok4Var.getNotificationCenter().n(f38VarArr[0], j38.W1);
                ok4Var.getNotificationCenter().n(f38VarArr[0], j38.X1);
                return;
            case 22:
                yj4 yj4Var3 = (yj4) ((ok4) this.b).w.get(ok4.t("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (yj4Var3 != null) {
                    if (yj4Var3.z) {
                        yj4Var3.o(false);
                    }
                    yj4Var3.W0 = true;
                    yj4Var3.X0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) yj4Var3.f1.d).remove(yj4Var3);
                    yj4Var3.f1.a(yj4Var3);
                    yj4Var3.f1.b(false);
                    return;
                }
                return;
            case 23:
                ok4 ok4Var2 = (ok4) this.b;
                ok4Var2.getDownloadController().L.removeAll((ArrayList) this.c);
                ok4Var2.getNotificationCenter().k(j38.k5, new Object[0]);
                return;
            case 24:
                yj4 yj4Var4 = (yj4) this.b;
                qk4 qk4Var = (qk4) this.c;
                yj4Var4.a = true;
                qk4Var.b(false);
                return;
            case 25:
                String str4 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    tk4.j().a.write(tk4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    tk4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        tk4.j().a.write(tk4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    tk4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 26:
                bl4 bl4Var = (bl4) this.b;
                List list = (List) this.c;
                bl4Var.getClass();
                try {
                    bl4Var.c();
                    bl4Var.c.beginTransaction();
                    sQLitePreparedStatement = bl4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((ga1) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        tk4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        bl4Var.c.commitTransaction();
                    }
                }
            case 27:
                ((ql4) this.b).getMessagesController().n4((TLRPC.User) this.c, false, false);
                return;
            case 28:
                ((ql4) this.b).getMediaDataController().U1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            default:
                bn4 bn4Var = (bn4) this.b;
                ((ef) this.c).dismiss();
                dn4 dn4Var = bn4Var.I.c;
                kyc kycVar2 = dn4Var.x;
                if (kycVar2 != null) {
                    kycVar2.a(dn4Var.d);
                }
                dn4Var.finishFragment();
                return;
        }
    }
}
