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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class e34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e34(Object obj, Object obj2, byte b) {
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
                f34 f34Var = (f34) this.b;
                TLObject tLObject = (TLObject) this.c;
                h34 h34Var = f34Var.s;
                if (tLObject instanceof ijc) {
                    ijc ijcVar = (ijc) tLObject;
                    y34 y34Var = h34Var.r;
                    int i3 = y34.B1;
                    kq7.w1(y34Var.a).q4(ijcVar.users, false);
                    kq7.w1(y34Var.a).j4(ijcVar.chats, false);
                    at7.b0(y34Var.a).r1(ijcVar.users, ijcVar.chats, true, true);
                }
                f34Var.n = true;
                f34Var.F();
                return;
            case 1:
                kq7.w1(((u44) this.b).a.a).C5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 2:
                kq7.w1(((g74) this.b).a.g1).C5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 3:
                g74 g74Var = (g74) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i4 = g74Var.a.g1;
                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                    q57.e0(i4).N1(tL_messages_stickerSet, true);
                    q57.e0(i4).U1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 4:
                b84 b84Var = (b84) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                b84Var.x.f = true;
                ArrayList arrayList = b84Var.K.t1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                b84Var.a(true);
                return;
            case 5:
                i84 i84Var = (i84) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                j84 j84Var = i84Var.a;
                j84Var.J.c0.d(false);
                ArrayList arrayList3 = j84Var.r;
                j84Var.I = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                j84Var.f();
                return;
            case 6:
                final i84 i84Var2 = (i84) this.b;
                final String str = (String) this.c;
                String[] H0 = an.H0();
                j94 j94Var = i84Var2.a.J;
                if (!Arrays.equals(j94Var.a1, H0)) {
                    q57.e0(j94Var.g1).P(H0, false);
                }
                j94Var.a1 = H0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                qhe qheVar = new qhe() { // from class: h84
                    @Override // qhe
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b2 = b;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        i84 i84Var3 = i84Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b2) {
                            case 0:
                                q57.e0(i84Var3.a.J.g1).c2(true, str2, new vo7(i84Var3, arrayList9, runnable, (byte) 17));
                                break;
                            default:
                                j94 j94Var2 = i84Var3.a.J;
                                if (pxa.D || mfe.h(j94Var2.g1).p()) {
                                    String N3 = an.N3((str2 + "").toLowerCase());
                                    int i5 = j94Var2.g1;
                                    ArrayList u0 = q57.e0(j94Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String N32 = an.N3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                                    arrayList9.add(new c84(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = q57.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String N33 = an.N3(stickerSetCovered.set.title.toLowerCase());
                                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet n0 = q57.e0(i5).n0(q57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new c84(stickerSetCovered, arrayList7));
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
                pw1 pw1Var = new pw1(i84Var2, str, (byte) 21);
                final byte b2 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, qheVar, pw1Var, new qhe() { // from class: h84
                    @Override // qhe
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b22 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        i84 i84Var3 = i84Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b22) {
                            case 0:
                                q57.e0(i84Var3.a.J.g1).c2(true, str2, new vo7(i84Var3, arrayList9, runnable, (byte) 17));
                                break;
                            default:
                                j94 j94Var2 = i84Var3.a.J;
                                if (pxa.D || mfe.h(j94Var2.g1).p()) {
                                    String N3 = an.N3((str2 + "").toLowerCase());
                                    int i5 = j94Var2.g1;
                                    ArrayList u0 = q57.e0(j94Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String N32 = an.N3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                                    arrayList9.add(new c84(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = q57.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String N33 = an.N3(stickerSetCovered.set.title.toLowerCase());
                                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet n0 = q57.e0(i5).n0(q57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new c84(stickerSetCovered, arrayList7));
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
                }, new pw1(i84Var2, arrayList4, (byte) 22), new yw0(i84Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 7:
                o84 o84Var = (o84) this.b;
                ijc ijcVar2 = (ijc) ((TLObject) this.c);
                int i5 = o84Var.P.g1;
                kq7.w1(i5).q4(ijcVar2.users, false);
                kq7.w1(i5).j4(ijcVar2.chats, false);
                at7.b0(i5).r1(ijcVar2.users, ijcVar2.chats, true, true);
                String str2 = o84Var.x;
                o84Var.x = null;
                o84Var.F(str2, "", false, false, false);
                return;
            case 8:
                ((o84) this.b).F((String) this.c, "", true, false, false);
                return;
            case 9:
                ((pa4) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 10:
                td4 td4Var = (td4) this.b;
                ae4 ae4Var = (ae4) this.c;
                int i6 = td4Var.J - ae4Var.c;
                td4Var.J = i6;
                if (ae4Var.d) {
                    td4Var.K = ae4Var.e;
                    td4Var.L = true;
                }
                if (i6 == 0) {
                    awd awdVar = ae4Var.b.a;
                    if (!td4Var.p0.a.p() && awdVar.p()) {
                        td4Var.q0 = -1;
                        td4Var.r0 = 0L;
                    }
                    if (!awdVar.p()) {
                        List asList = Arrays.asList(((nx8) awdVar).k);
                        i4h.q(asList.size() == td4Var.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((pd4) td4Var.p.get(i7)).c = (awd) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (td4Var.L) {
                        boolean z3 = ae4Var.b.a.p() && td4Var.p0.a.p();
                        boolean b3 = ae4Var.b.b.b(td4Var.p0.b);
                        boolean z4 = ae4Var.b.d == td4Var.p0.s;
                        if (z3 || (b3 && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i2 = td4Var.l0();
                            if (awdVar.p() || ae4Var.b.b.c()) {
                                j2 = ae4Var.b.d;
                            } else {
                                iw8 iw8Var = ae4Var.b;
                                xc7 xc7Var = iw8Var.b;
                                long j3 = iw8Var.d;
                                Object obj = xc7Var.a;
                                xvd xvdVar = td4Var.o;
                                awdVar.g(obj, xvdVar);
                                j2 = j3 + xvdVar.e;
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
                    td4Var.L = false;
                    td4Var.z1(ae4Var.b, 1, z, td4Var.K, j, i, false);
                    return;
                }
                return;
            case 11:
                nd4 nd4Var = (nd4) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = nd4Var.a.t0;
                int size = arrayList7.size();
                while (b < size) {
                    ((rle) ((vke) arrayList7.get(b))).N.onSurfaceTextureUpdated(surfaceTexture);
                    b++;
                }
                return;
            case 12:
                ((b9e) this.b).a((ArrayList) this.c);
                return;
            case 13:
                kq7.w1(((yf4) this.b).a).f4((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 14:
                at7 at7Var = (at7) this.b;
                c3c c3cVar = (c3c) this.c;
                try {
                    try {
                        sQLitePreparedStatement = at7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, c3cVar.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(c3cVar.getObjectSize());
                        c3cVar.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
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
                jq2 jq2Var = (jq2) this.b;
                ((el6) jq2Var.b).e(-1, new ux3(jq2Var, (y6e) this.c));
                return;
            case 16:
                ((hg4) this.b).a((Intent) this.c);
                return;
            case 17:
                fi4 fi4Var = (fi4) this.b;
                String str3 = (String) this.c;
                TextView textView = fi4Var.c;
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
                rj4 rj4Var = (rj4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    mk4.g(e2, false);
                    if (an.H1(e2)) {
                        LaunchActivity.E(1);
                    } else if (an.I1(e2)) {
                        pxa.h(rj4Var.M0);
                    }
                }
                if (rj4Var.T0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    l06 l06Var = rj4.m1;
                    if (l06Var == null) {
                        rj4.m1 = new l06(i8);
                    } else {
                        l06Var.b();
                    }
                    rj4.m1.d(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        pj4 pj4Var = (pj4) arrayList8.get(i9);
                        rj4.m1.e(pj4Var.a);
                        rj4.m1.e(pj4Var.b);
                    }
                    synchronized (rj4Var) {
                        RandomAccessFile randomAccessFile = rj4Var.T0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        rj4Var.T0.write(rj4.m1.a, 0, i8);
                        rj4Var.Z0 = false;
                        if (rj4Var.a1) {
                            try {
                                rj4Var.T0.getChannel().close();
                            } catch (Exception e3) {
                                mk4.g(e3, true);
                            }
                            rj4Var.T0.close();
                            rj4Var.T0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 20:
                rj4 rj4Var2 = (rj4) this.b;
                boolean z5 = rj4Var2.z && ((boolean[]) this.c)[0];
                int i10 = rj4Var2.K;
                boolean z6 = i10 > 0 && rj4Var2.b0 >= ((long) i10) && rj4Var2.j && rj4Var2.X0 < 3;
                long j4 = rj4Var2.c0;
                if (j4 == 0 || !(z5 || rj4Var2.b0 == j4 || z6)) {
                    rj4Var2.q(-1);
                    return;
                }
                try {
                    rj4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    rj4Var2.h(0, true);
                    return;
                }
            case 21:
                hk4 hk4Var = (hk4) this.b;
                a38[] a38VarArr = (a38[]) this.c;
                hk4Var.getNotificationCenter().n(a38VarArr[0], e38.W1);
                hk4Var.getNotificationCenter().n(a38VarArr[0], e38.X1);
                return;
            case 22:
                rj4 rj4Var3 = (rj4) ((hk4) this.b).w.get(hk4.t("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (rj4Var3 != null) {
                    if (rj4Var3.z) {
                        rj4Var3.o(false);
                    }
                    rj4Var3.W0 = true;
                    rj4Var3.X0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) rj4Var3.f1.d).remove(rj4Var3);
                    rj4Var3.f1.a(rj4Var3);
                    rj4Var3.f1.b(false);
                    return;
                }
                return;
            case 23:
                hk4 hk4Var2 = (hk4) this.b;
                hk4Var2.getDownloadController().L.removeAll((ArrayList) this.c);
                hk4Var2.getNotificationCenter().k(e38.k5, new Object[0]);
                return;
            case 24:
                rj4 rj4Var4 = (rj4) this.b;
                jk4 jk4Var = (jk4) this.c;
                rj4Var4.a = true;
                jk4Var.b(false);
                return;
            case 25:
                String str4 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    mk4.j().a.write(mk4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    mk4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        mk4.j().a.write(mk4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    mk4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 26:
                uk4 uk4Var = (uk4) this.b;
                List list = (List) this.c;
                uk4Var.getClass();
                try {
                    uk4Var.c();
                    uk4Var.c.beginTransaction();
                    sQLitePreparedStatement = uk4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((aa1) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        mk4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        uk4Var.c.commitTransaction();
                    }
                }
            case 27:
                ((jl4) this.b).getMessagesController().p4((TLRPC.User) this.c, false, false);
                return;
            case 28:
                ((jl4) this.b).getMediaDataController().U1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            default:
                um4 um4Var = (um4) this.b;
                ((df) this.c).dismiss();
                wm4 wm4Var = um4Var.I.c;
                qhe qheVar2 = wm4Var.x;
                if (qheVar2 != null) {
                    qheVar2.a(wm4Var.d);
                }
                wm4Var.finishFragment();
                return;
        }
    }
}
