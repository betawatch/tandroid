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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class g04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g04(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00da, code lost:
    
        if (r8 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00eb, code lost:
    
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
        byte b = 2;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r9 = true;
        boolean z2 = true;
        final byte b2 = 0;
        switch (this.a) {
            case 0:
                li7.s1(((h04) this.c).a.a).w5((TLRPC.EmojiStatus) this.b, null);
                return;
            case 1:
                li7.s1(((u24) this.c).a.d1).w5((TLRPC.EmojiStatus) this.b, null);
                return;
            case 2:
                u24 u24Var = (u24) this.c;
                TLObject tLObject = (TLObject) this.b;
                int i3 = u24Var.a.d1;
                if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                    rx6.d0(i3).M1(tL_messages_stickerSet, true);
                    rx6.d0(i3).T1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 3:
                q34 q34Var = (q34) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.b;
                q34Var.x.f = true;
                ArrayList arrayList = q34Var.H.q1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                q34Var.a(true);
                return;
            case 4:
                x34 x34Var = (x34) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                y34 y34Var = x34Var.a;
                y34Var.G.W.d(false);
                ArrayList arrayList3 = y34Var.r;
                y34Var.F = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                y34Var.f();
                return;
            case 5:
                final x34 x34Var2 = (x34) this.c;
                final String str = (String) this.b;
                String[] G0 = am.G0();
                y44 y44Var = x34Var2.a.G;
                if (!Arrays.equals(y44Var.X0, G0)) {
                    rx6.d0(y44Var.d1).O(G0, false);
                }
                y44Var.X0 = G0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                xkc xkcVar = new xkc() { // from class: w34
                    @Override // xkc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b3 = b2;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        x34 x34Var3 = x34Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b3) {
                            case 0:
                                rx6.d0(x34Var3.a.G.d1).b2(true, str2, new qd(x34Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                y44 y44Var2 = x34Var3.a.G;
                                if (uma.E || djc.h(y44Var2.d1).p()) {
                                    String L3 = am.L3((str2 + "").toLowerCase());
                                    int i4 = y44Var2.d1;
                                    ArrayList t0 = rx6.d0(y44Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i5 = 0; i5 < t0.size(); i5++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String L32 = am.L3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                                    arrayList9.add(new r34(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = rx6.d0(i4).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i6 = 0; i6 < arrayList10.size(); i6++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i6);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String L33 = am.L3(stickerSetCovered.set.title.toLowerCase());
                                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = rx6.d0(i4).m0(rx6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new r34(stickerSetCovered, arrayList7));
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
                tx1 tx1Var = new tx1((Object) x34Var2, (Object) str, (byte) 19);
                final byte b3 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, xkcVar, tx1Var, new xkc() { // from class: w34
                    @Override // xkc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b32 = b3;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        x34 x34Var3 = x34Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b32) {
                            case 0:
                                rx6.d0(x34Var3.a.G.d1).b2(true, str2, new qd(x34Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                y44 y44Var2 = x34Var3.a.G;
                                if (uma.E || djc.h(y44Var2.d1).p()) {
                                    String L3 = am.L3((str2 + "").toLowerCase());
                                    int i4 = y44Var2.d1;
                                    ArrayList t0 = rx6.d0(y44Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i5 = 0; i5 < t0.size(); i5++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String L32 = am.L3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                                    arrayList9.add(new r34(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = rx6.d0(i4).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i6 = 0; i6 < arrayList10.size(); i6++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i6);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String L33 = am.L3(stickerSetCovered.set.title.toLowerCase());
                                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = rx6.d0(i4).m0(rx6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new r34(stickerSetCovered, arrayList7));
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
                }, new tx1((Object) x34Var2, (Object) arrayList4, (byte) 20), new qv0(x34Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 6:
                d44 d44Var = (d44) this.c;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.b);
                int i4 = d44Var.M.d1;
                li7.s1(i4).k4(tL_contacts_resolvedPeer.users, false);
                li7.s1(i4).d4(tL_contacts_resolvedPeer.chats, false);
                zk7.a0(i4).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = d44Var.x;
                d44Var.x = null;
                d44Var.F(str2, "", false, false, false);
                return;
            case 7:
                ((d44) this.c).F((String) this.b, "", true, false, false);
                return;
            case 8:
                ((b64) this.c).a.setOnClickListener((View.OnClickListener) this.b);
                return;
            case 9:
                a94 a94Var = (a94) this.c;
                h94 h94Var = (h94) this.b;
                int i5 = a94Var.J - h94Var.c;
                a94Var.J = i5;
                if (h94Var.d) {
                    a94Var.K = h94Var.e;
                    a94Var.L = true;
                }
                if (i5 == 0) {
                    j0c j0cVar = h94Var.b.a;
                    if (!a94Var.p0.a.p() && j0cVar.p()) {
                        a94Var.q0 = -1;
                        a94Var.r0 = 0L;
                    }
                    if (!j0cVar.p()) {
                        List asList = Arrays.asList(((io8) j0cVar).k);
                        g5f.p(asList.size() == a94Var.p.size());
                        for (int i6 = 0; i6 < asList.size(); i6++) {
                            ((x84) a94Var.p.get(i6)).c = (j0c) asList.get(i6);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (a94Var.L) {
                        boolean z3 = h94Var.b.a.p() && a94Var.p0.a.p();
                        boolean b4 = h94Var.b.b.b(a94Var.p0.b);
                        boolean z4 = h94Var.b.d == a94Var.p0.s;
                        if (z3 || (b4 && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i2 = a94Var.l0();
                            if (j0cVar.p() || h94Var.b.b.c()) {
                                j2 = h94Var.b.d;
                            } else {
                                en8 en8Var = h94Var.b;
                                b57 b57Var = en8Var.b;
                                long j3 = en8Var.d;
                                Object obj = b57Var.a;
                                g0c g0cVar = a94Var.o;
                                j0cVar.g(obj, g0cVar);
                                j2 = j3 + g0cVar.e;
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
                    a94Var.L = false;
                    a94Var.w1(h94Var.b, 1, z, a94Var.K, j, i, false);
                    return;
                }
                return;
            case 10:
                v84 v84Var = (v84) this.c;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.b;
                ArrayList arrayList7 = v84Var.a.t0;
                int size = arrayList7.size();
                while (b2 < size) {
                    ((tnc) ((lnc) arrayList7.get(b2))).K.onSurfaceTextureUpdated(surfaceTexture);
                    b2++;
                }
                return;
            case 11:
                ((xcc) this.c).a((ArrayList) this.b);
                return;
            case 12:
                li7.s1(((xa4) this.c).a).Z3((TLRPC.Updates) ((TLObject) this.b), false);
                return;
            case 13:
                zk7 zk7Var = (zk7) this.c;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.b;
                try {
                    try {
                        sQLitePreparedStatement = zk7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, tL_factCheck.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_factCheck.getObjectSize());
                        tL_factCheck.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                    } catch (Throwable th) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                }
                return;
            case 14:
                ((gb4) this.c).a((Intent) this.b);
                return;
            case 15:
                ed4 ed4Var = (ed4) this.c;
                String str3 = (String) this.b;
                TextView textView = ed4Var.c;
                textView.setText(str3);
                textView.animate().alpha(1.0f).setDuration(125L).withEndAction(null).start();
                return;
            case 16:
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
            case 17:
                qe4 qe4Var = (qe4) this.c;
                ArrayList arrayList8 = (ArrayList) this.b;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    lf4.g(e2, false);
                    if (am.G1(e2)) {
                        LaunchActivity.E(1);
                    } else if (am.H1(e2)) {
                        uma.h(qe4Var.L0);
                    }
                }
                if (qe4Var.S0 != null) {
                    int size2 = arrayList8.size();
                    int i7 = (size2 << 4) + 4;
                    st5 st5Var = qe4.l1;
                    if (st5Var == null) {
                        qe4.l1 = new st5(i7);
                    } else {
                        st5Var.b();
                    }
                    qe4.l1.c(size2);
                    for (int i8 = 0; i8 < size2; i8++) {
                        oe4 oe4Var = (oe4) arrayList8.get(i8);
                        qe4.l1.d(oe4Var.a);
                        qe4.l1.d(oe4Var.b);
                    }
                    synchronized (qe4Var) {
                        RandomAccessFile randomAccessFile = qe4Var.S0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        qe4Var.S0.write(qe4.l1.a, 0, i7);
                        qe4Var.Y0 = false;
                        if (qe4Var.Z0) {
                            try {
                                qe4Var.S0.getChannel().close();
                            } catch (Exception e3) {
                                lf4.g(e3, true);
                            }
                            qe4Var.S0.close();
                            qe4Var.S0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 18:
                qe4 qe4Var2 = (qe4) this.c;
                boolean z5 = qe4Var2.y && ((boolean[]) this.b)[0];
                int i9 = qe4Var2.J;
                boolean z6 = i9 > 0 && qe4Var2.a0 >= ((long) i9) && qe4Var2.j && qe4Var2.W0 < 3;
                long j4 = qe4Var2.b0;
                if (j4 == 0 || !(z5 || qe4Var2.a0 == j4 || z6)) {
                    qe4Var2.q(-1);
                    return;
                }
                try {
                    qe4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    qe4Var2.h(0, true);
                    return;
                }
            case 19:
                gf4 gf4Var = (gf4) this.c;
                nu7[] nu7VarArr = (nu7[]) this.b;
                gf4Var.getNotificationCenter().n(nu7VarArr[0], ru7.W1);
                gf4Var.getNotificationCenter().n(nu7VarArr[0], ru7.X1);
                return;
            case 20:
                qe4 qe4Var3 = (qe4) ((gf4) this.c).w.get(gf4.s("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.b));
                if (qe4Var3 != null) {
                    if (qe4Var3.y) {
                        qe4Var3.o(false);
                    }
                    qe4Var3.V0 = true;
                    qe4Var3.W0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) qe4Var3.e1.d).remove(qe4Var3);
                    qe4Var3.e1.a(qe4Var3);
                    qe4Var3.e1.b(false);
                    return;
                }
                return;
            case 21:
                gf4 gf4Var2 = (gf4) this.c;
                gf4Var2.getDownloadController().I.removeAll((ArrayList) this.b);
                gf4Var2.getNotificationCenter().k(ru7.g5, new Object[0]);
                return;
            case 22:
                qe4 qe4Var4 = (qe4) this.c;
                if4 if4Var = (if4) this.b;
                qe4Var4.a = true;
                if4Var.b(false);
                return;
            case 23:
                String str4 = (String) this.c;
                Throwable th2 = (Throwable) this.b;
                try {
                    lf4.j().a.write(lf4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    lf4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        lf4.j().a.write(lf4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    lf4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 24:
                sf4 sf4Var = (sf4) this.c;
                List list = (List) this.b;
                sf4Var.getClass();
                try {
                    sf4Var.c();
                    sf4Var.c.beginTransaction();
                    sQLitePreparedStatement = sf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((l81) list.get(i10)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        lf4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        sf4Var.c.commitTransaction();
                    }
                }
            case 25:
                ((hg4) this.c).getMessagesController().j4((TLRPC.User) this.b, false, false);
                return;
            case 26:
                ((hg4) this.c).getMediaDataController().T1((TLRPC.TL_messages_stickerSet) this.b);
                return;
            case 27:
                sh4 sh4Var = (sh4) this.c;
                ((ce) this.b).dismiss();
                uh4 uh4Var = sh4Var.F.c;
                xkc xkcVar2 = uh4Var.x;
                if (xkcVar2 != null) {
                    xkcVar2.a(uh4Var.d);
                }
                uh4Var.finishFragment();
                return;
            case 28:
                yi4 yi4Var = (yi4) this.c;
                uh4 uh4Var2 = new uh4(yi4Var.r, ((oi4) this.b).m);
                uh4Var2.y = new yh4(yi4Var, r9 ? (byte) 1 : (byte) 0);
                uh4Var2.x = new yh4(yi4Var, b);
                yi4Var.presentFragment(uh4Var2);
                return;
            default:
                yi4 yi4Var2 = (yi4) this.c;
                Runnable runnable2 = (Runnable) this.b;
                yi4Var2.h = false;
                yi4Var2.s = false;
                yi4Var2.r.g = yi4Var2.E;
                yi4Var2.m0(true);
                yi4Var2.getNotificationCenter().k(ru7.P2, new Object[0]);
                runnable2.run();
                return;
        }
    }
}
