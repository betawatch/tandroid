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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class d34 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d34(Object obj, Object obj2, byte b) {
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
                e34 e34Var = (e34) this.b;
                TLObject tLObject = (TLObject) this.c;
                g34 g34Var = e34Var.s;
                if (tLObject instanceof aic) {
                    aic aicVar = (aic) tLObject;
                    x34 x34Var = g34Var.r;
                    int i3 = x34.B1;
                    wp7.w1(x34Var.a).q4(aicVar.users, false);
                    wp7.w1(x34Var.a).j4(aicVar.chats, false);
                    ms7.b0(x34Var.a).r1(aicVar.users, aicVar.chats, true, true);
                }
                e34Var.n = true;
                e34Var.F();
                return;
            case 1:
                wp7.w1(((t44) this.b).a.a).C5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 2:
                wp7.w1(((f74) this.b).a.g1).C5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 3:
                f74 f74Var = (f74) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i4 = f74Var.a.g1;
                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                    c57.e0(i4).N1(tL_messages_stickerSet, true);
                    c57.e0(i4).U1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 4:
                a84 a84Var = (a84) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                a84Var.x.f = true;
                ArrayList arrayList = a84Var.K.t1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                a84Var.a(true);
                return;
            case 5:
                h84 h84Var = (h84) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                i84 i84Var = h84Var.a;
                i84Var.J.c0.d(false);
                ArrayList arrayList3 = i84Var.r;
                i84Var.I = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                i84Var.f();
                return;
            case 6:
                final h84 h84Var2 = (h84) this.b;
                final String str = (String) this.c;
                String[] H0 = an.H0();
                i94 i94Var = h84Var2.a.J;
                if (!Arrays.equals(i94Var.a1, H0)) {
                    c57.e0(i94Var.g1).P(H0, false);
                }
                i94Var.a1 = H0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                ege egeVar = new ege() { // from class: g84
                    @Override // ege
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b2 = b;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        h84 h84Var3 = h84Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b2) {
                            case 0:
                                c57.e0(h84Var3.a.J.g1).c2(true, str2, new ho7(h84Var3, arrayList9, runnable, (byte) 17));
                                break;
                            default:
                                i94 i94Var2 = h84Var3.a.J;
                                if (pwa.D || aee.h(i94Var2.g1).p()) {
                                    String N3 = an.N3((str2 + "").toLowerCase());
                                    int i5 = i94Var2.g1;
                                    ArrayList u0 = c57.e0(i94Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String N32 = an.N3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                                    arrayList9.add(new b84(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = c57.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String N33 = an.N3(stickerSetCovered.set.title.toLowerCase());
                                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet n0 = c57.e0(i5).n0(c57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new b84(stickerSetCovered, arrayList7));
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
                ow1 ow1Var = new ow1(h84Var2, str, (byte) 21);
                final byte b2 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, egeVar, ow1Var, new ege() { // from class: g84
                    @Override // ege
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b22 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        h84 h84Var3 = h84Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b22) {
                            case 0:
                                c57.e0(h84Var3.a.J.g1).c2(true, str2, new ho7(h84Var3, arrayList9, runnable, (byte) 17));
                                break;
                            default:
                                i94 i94Var2 = h84Var3.a.J;
                                if (pwa.D || aee.h(i94Var2.g1).p()) {
                                    String N3 = an.N3((str2 + "").toLowerCase());
                                    int i5 = i94Var2.g1;
                                    ArrayList u0 = c57.e0(i94Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String N32 = an.N3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                                    arrayList9.add(new b84(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = c57.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String N33 = an.N3(stickerSetCovered.set.title.toLowerCase());
                                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet n0 = c57.e0(i5).n0(c57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new b84(stickerSetCovered, arrayList7));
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
                }, new ow1(h84Var2, arrayList4, (byte) 22), new yw0(h84Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 7:
                n84 n84Var = (n84) this.b;
                aic aicVar2 = (aic) ((TLObject) this.c);
                int i5 = n84Var.P.g1;
                wp7.w1(i5).q4(aicVar2.users, false);
                wp7.w1(i5).j4(aicVar2.chats, false);
                ms7.b0(i5).r1(aicVar2.users, aicVar2.chats, true, true);
                String str2 = n84Var.x;
                n84Var.x = null;
                n84Var.F(str2, "", false, false, false);
                return;
            case 8:
                ((n84) this.b).F((String) this.c, "", true, false, false);
                return;
            case 9:
                ((oa4) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 10:
                sd4 sd4Var = (sd4) this.b;
                zd4 zd4Var = (zd4) this.c;
                int i6 = sd4Var.J - zd4Var.c;
                sd4Var.J = i6;
                if (zd4Var.d) {
                    sd4Var.K = zd4Var.e;
                    sd4Var.L = true;
                }
                if (i6 == 0) {
                    nud nudVar = zd4Var.b.a;
                    if (!sd4Var.p0.a.p() && nudVar.p()) {
                        sd4Var.q0 = -1;
                        sd4Var.r0 = 0L;
                    }
                    if (!nudVar.p()) {
                        List asList = Arrays.asList(((nw8) nudVar).k);
                        v2h.q(asList.size() == sd4Var.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((od4) sd4Var.p.get(i7)).c = (nud) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (sd4Var.L) {
                        boolean z3 = zd4Var.b.a.p() && sd4Var.p0.a.p();
                        boolean b3 = zd4Var.b.b.b(sd4Var.p0.b);
                        boolean z4 = zd4Var.b.d == sd4Var.p0.s;
                        if (z3 || (b3 && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i2 = sd4Var.l0();
                            if (nudVar.p() || zd4Var.b.b.c()) {
                                j2 = zd4Var.b.d;
                            } else {
                                iv8 iv8Var = zd4Var.b;
                                jc7 jc7Var = iv8Var.b;
                                long j3 = iv8Var.d;
                                Object obj = jc7Var.a;
                                kud kudVar = sd4Var.o;
                                nudVar.g(obj, kudVar);
                                j2 = j3 + kudVar.e;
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
                    sd4Var.L = false;
                    sd4Var.z1(zd4Var.b, 1, z, sd4Var.K, j, i, false);
                    return;
                }
                return;
            case 11:
                md4 md4Var = (md4) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = md4Var.a.t0;
                int size = arrayList7.size();
                while (b < size) {
                    ((cke) ((gje) arrayList7.get(b))).N.onSurfaceTextureUpdated(surfaceTexture);
                    b++;
                }
                return;
            case 12:
                ((p7e) this.b).a((ArrayList) this.c);
                return;
            case 13:
                wp7.w1(((xf4) this.b).a).f4((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 14:
                ms7 ms7Var = (ms7) this.b;
                v1c v1cVar = (v1c) this.c;
                try {
                    try {
                        sQLitePreparedStatement = ms7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, v1cVar.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(v1cVar.getObjectSize());
                        v1cVar.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                        return;
                    } catch (Exception e) {
                        lk4.g(e, true);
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
                iq2 iq2Var = (iq2) this.b;
                ((cl6) iq2Var.b).e(-1, new tx3(iq2Var, (m5e) this.c));
                return;
            case 16:
                ((gg4) this.b).a((Intent) this.c);
                return;
            case 17:
                ei4 ei4Var = (ei4) this.b;
                String str3 = (String) this.c;
                TextView textView = ei4Var.c;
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
                qj4 qj4Var = (qj4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    lk4.g(e2, false);
                    if (an.H1(e2)) {
                        LaunchActivity.E(1);
                    } else if (an.I1(e2)) {
                        pwa.h(qj4Var.M0);
                    }
                }
                if (qj4Var.T0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    j06 j06Var = qj4.m1;
                    if (j06Var == null) {
                        qj4.m1 = new j06(i8);
                    } else {
                        j06Var.b();
                    }
                    qj4.m1.d(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        oj4 oj4Var = (oj4) arrayList8.get(i9);
                        qj4.m1.e(oj4Var.a);
                        qj4.m1.e(oj4Var.b);
                    }
                    synchronized (qj4Var) {
                        RandomAccessFile randomAccessFile = qj4Var.T0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        qj4Var.T0.write(qj4.m1.a, 0, i8);
                        qj4Var.Z0 = false;
                        if (qj4Var.a1) {
                            try {
                                qj4Var.T0.getChannel().close();
                            } catch (Exception e3) {
                                lk4.g(e3, true);
                            }
                            qj4Var.T0.close();
                            qj4Var.T0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 20:
                qj4 qj4Var2 = (qj4) this.b;
                boolean z5 = qj4Var2.z && ((boolean[]) this.c)[0];
                int i10 = qj4Var2.K;
                boolean z6 = i10 > 0 && qj4Var2.b0 >= ((long) i10) && qj4Var2.j && qj4Var2.X0 < 3;
                long j4 = qj4Var2.c0;
                if (j4 == 0 || !(z5 || qj4Var2.b0 == j4 || z6)) {
                    qj4Var2.q(-1);
                    return;
                }
                try {
                    qj4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    qj4Var2.h(0, true);
                    return;
                }
            case 21:
                gk4 gk4Var = (gk4) this.b;
                m28[] m28VarArr = (m28[]) this.c;
                gk4Var.getNotificationCenter().n(m28VarArr[0], q28.W1);
                gk4Var.getNotificationCenter().n(m28VarArr[0], q28.X1);
                return;
            case 22:
                qj4 qj4Var3 = (qj4) ((gk4) this.b).w.get(gk4.t("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (qj4Var3 != null) {
                    if (qj4Var3.z) {
                        qj4Var3.o(false);
                    }
                    qj4Var3.W0 = true;
                    qj4Var3.X0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) qj4Var3.f1.d).remove(qj4Var3);
                    qj4Var3.f1.a(qj4Var3);
                    qj4Var3.f1.b(false);
                    return;
                }
                return;
            case 23:
                gk4 gk4Var2 = (gk4) this.b;
                gk4Var2.getDownloadController().L.removeAll((ArrayList) this.c);
                gk4Var2.getNotificationCenter().k(q28.k5, new Object[0]);
                return;
            case 24:
                qj4 qj4Var4 = (qj4) this.b;
                ik4 ik4Var = (ik4) this.c;
                qj4Var4.a = true;
                ik4Var.b(false);
                return;
            case 25:
                String str4 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    lk4.j().a.write(lk4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    lk4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        lk4.j().a.write(lk4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    lk4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 26:
                tk4 tk4Var = (tk4) this.b;
                List list = (List) this.c;
                tk4Var.getClass();
                try {
                    tk4Var.c();
                    tk4Var.c.beginTransaction();
                    sQLitePreparedStatement = tk4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((z91) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        lk4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        tk4Var.c.commitTransaction();
                    }
                }
            case 27:
                ((il4) this.b).getMessagesController().p4((TLRPC.User) this.c, false, false);
                return;
            case 28:
                ((il4) this.b).getMediaDataController().U1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            default:
                tm4 tm4Var = (tm4) this.b;
                ((df) this.c).dismiss();
                vm4 vm4Var = tm4Var.I.c;
                ege egeVar2 = vm4Var.x;
                if (egeVar2 != null) {
                    egeVar2.a(vm4Var.d);
                }
                vm4Var.finishFragment();
                return;
        }
    }
}
