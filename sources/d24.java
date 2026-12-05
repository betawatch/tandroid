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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d24(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x010c, code lost:
    
        if (r8 != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x011d, code lost:
    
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
                kh7.s1(((o24) this.b).a.d1).w5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 1:
                o24 o24Var = (o24) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i3 = o24Var.a.d1;
                if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                    sw6.d0(i3).M1(tL_messages_stickerSet, true);
                    sw6.d0(i3).T1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 2:
                k34 k34Var = (k34) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                k34Var.x.f = true;
                ArrayList arrayList = k34Var.H.q1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                k34Var.a(true);
                return;
            case 3:
                r34 r34Var = (r34) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                s34 s34Var = r34Var.a;
                s34Var.G.W.d(false);
                ArrayList arrayList3 = s34Var.r;
                s34Var.F = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                s34Var.f();
                return;
            case 4:
                final r34 r34Var2 = (r34) this.b;
                final String str = (String) this.c;
                String[] G0 = pl.G0();
                s44 s44Var = r34Var2.a.G;
                if (!Arrays.equals(s44Var.X0, G0)) {
                    sw6.d0(s44Var.d1).O(G0, false);
                }
                s44Var.X0 = G0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                fkc fkcVar = new fkc() { // from class: q34
                    @Override // fkc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b3 = b2;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        r34 r34Var3 = r34Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b3) {
                            case 0:
                                sw6.d0(r34Var3.a.G.d1).b2(true, str2, new tt(r34Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                s44 s44Var2 = r34Var3.a.G;
                                if (tla.D || nic.h(s44Var2.d1).p()) {
                                    String K3 = pl.K3((str2 + "").toLowerCase());
                                    int i4 = s44Var2.d1;
                                    ArrayList t0 = sw6.d0(s44Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i5 = 0; i5 < t0.size(); i5++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String K32 = pl.K3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (K32.startsWith(K3) || K32.contains(" ".concat(K3))) {
                                                    arrayList9.add(new l34(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = sw6.d0(i4).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i6 = 0; i6 < arrayList10.size(); i6++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i6);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String K33 = pl.K3(stickerSetCovered.set.title.toLowerCase());
                                                if (K33.startsWith(K3) || K33.contains(" ".concat(K3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = sw6.d0(i4).m0(sw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new l34(stickerSetCovered, arrayList7));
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
                ty1 ty1Var = new ty1((Object) r34Var2, (Object) str, (byte) 18);
                final byte b3 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, fkcVar, ty1Var, new fkc() { // from class: q34
                    @Override // fkc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b32 = b3;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        r34 r34Var3 = r34Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b32) {
                            case 0:
                                sw6.d0(r34Var3.a.G.d1).b2(true, str2, new tt(r34Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                s44 s44Var2 = r34Var3.a.G;
                                if (tla.D || nic.h(s44Var2.d1).p()) {
                                    String K3 = pl.K3((str2 + "").toLowerCase());
                                    int i4 = s44Var2.d1;
                                    ArrayList t0 = sw6.d0(s44Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i5 = 0; i5 < t0.size(); i5++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String K32 = pl.K3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (K32.startsWith(K3) || K32.contains(" ".concat(K3))) {
                                                    arrayList9.add(new l34(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = sw6.d0(i4).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i6 = 0; i6 < arrayList10.size(); i6++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i6);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String K33 = pl.K3(stickerSetCovered.set.title.toLowerCase());
                                                if (K33.startsWith(K3) || K33.contains(" ".concat(K3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = sw6.d0(i4).m0(sw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new l34(stickerSetCovered, arrayList7));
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
                }, new ty1((Object) r34Var2, (Object) arrayList4, (byte) 19), new gv0(r34Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 5:
                x34 x34Var = (x34) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                int i4 = x34Var.M.d1;
                kh7.s1(i4).k4(tL_contacts_resolvedPeer.users, false);
                kh7.s1(i4).d4(tL_contacts_resolvedPeer.chats, false);
                ak7.a0(i4).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = x34Var.x;
                x34Var.x = null;
                x34Var.F(str2, "", false, false, false);
                return;
            case 6:
                ((x34) this.b).F((String) this.c, "", true, false, false);
                return;
            case 7:
                ((v54) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 8:
                t84 t84Var = (t84) this.b;
                a94 a94Var = (a94) this.c;
                int i5 = t84Var.J - a94Var.c;
                t84Var.J = i5;
                if (a94Var.d) {
                    t84Var.K = a94Var.e;
                    t84Var.L = true;
                }
                if (i5 == 0) {
                    nzb nzbVar = a94Var.b.a;
                    if (!t84Var.p0.a.p() && nzbVar.p()) {
                        t84Var.q0 = -1;
                        t84Var.r0 = 0L;
                    }
                    if (!nzbVar.p()) {
                        List asList = Arrays.asList(((en8) nzbVar).k);
                        q4f.p(asList.size() == t84Var.p.size());
                        for (int i6 = 0; i6 < asList.size(); i6++) {
                            ((q84) t84Var.p.get(i6)).c = (nzb) asList.get(i6);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (t84Var.L) {
                        boolean z3 = a94Var.b.a.p() && t84Var.p0.a.p();
                        boolean b4 = a94Var.b.b.b(t84Var.p0.b);
                        boolean z4 = a94Var.b.d == t84Var.p0.s;
                        if (z3 || (b4 && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i2 = t84Var.l0();
                            if (nzbVar.p() || a94Var.b.b.c()) {
                                j2 = a94Var.b.d;
                            } else {
                                am8 am8Var = a94Var.b;
                                d47 d47Var = am8Var.b;
                                long j3 = am8Var.d;
                                Object obj = d47Var.a;
                                kzb kzbVar = t84Var.o;
                                nzbVar.g(obj, kzbVar);
                                j2 = j3 + kzbVar.e;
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
                    t84Var.L = false;
                    t84Var.w1(a94Var.b, 1, z, t84Var.K, j, i, false);
                    return;
                }
                return;
            case 9:
                o84 o84Var = (o84) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = o84Var.a.t0;
                int size = arrayList7.size();
                while (b2 < size) {
                    ((bnc) ((smc) arrayList7.get(b2))).K.onSurfaceTextureUpdated(surfaceTexture);
                    b2++;
                }
                return;
            case 10:
                ((dcc) this.b).a((ArrayList) this.c);
                return;
            case 11:
                kh7.s1(((qa4) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 12:
                ak7 ak7Var = (ak7) this.b;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.c;
                try {
                    try {
                        sQLitePreparedStatement = ak7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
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
                        ef4.g(e, true);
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
            case 13:
                ((za4) this.b).a((Intent) this.c);
                return;
            case 14:
                xc4 xc4Var = (xc4) this.b;
                String str3 = (String) this.c;
                TextView textView = xc4Var.c;
                textView.setText(str3);
                textView.animate().alpha(1.0f).setDuration(125L).withEndAction(null).start();
                return;
            case 15:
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
            case 16:
                je4 je4Var = (je4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    ef4.g(e2, false);
                    if (pl.F1(e2)) {
                        LaunchActivity.E(1);
                    } else if (pl.G1(e2)) {
                        tla.h(je4Var.L0);
                    }
                }
                if (je4Var.S0 != null) {
                    int size2 = arrayList8.size();
                    int i7 = (size2 << 4) + 4;
                    is5 is5Var = je4.l1;
                    if (is5Var == null) {
                        je4.l1 = new is5(i7);
                    } else {
                        is5Var.b();
                    }
                    je4.l1.c(size2);
                    for (int i8 = 0; i8 < size2; i8++) {
                        he4 he4Var = (he4) arrayList8.get(i8);
                        je4.l1.d(he4Var.a);
                        je4.l1.d(he4Var.b);
                    }
                    synchronized (je4Var) {
                        RandomAccessFile randomAccessFile = je4Var.S0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        je4Var.S0.write(je4.l1.a, 0, i7);
                        je4Var.Y0 = false;
                        if (je4Var.Z0) {
                            try {
                                je4Var.S0.getChannel().close();
                            } catch (Exception e3) {
                                ef4.g(e3, true);
                            }
                            je4Var.S0.close();
                            je4Var.S0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 17:
                je4 je4Var2 = (je4) this.b;
                boolean z5 = je4Var2.y && ((boolean[]) this.c)[0];
                int i9 = je4Var2.J;
                boolean z6 = i9 > 0 && je4Var2.a0 >= ((long) i9) && je4Var2.j && je4Var2.W0 < 3;
                long j4 = je4Var2.b0;
                if (j4 == 0 || !(z5 || je4Var2.a0 == j4 || z6)) {
                    je4Var2.q(-1);
                    return;
                }
                try {
                    je4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    je4Var2.h(0, true);
                    return;
                }
            case 18:
                ze4 ze4Var = (ze4) this.b;
                nt7[] nt7VarArr = (nt7[]) this.c;
                ze4Var.getNotificationCenter().n(nt7VarArr[0], rt7.W1);
                ze4Var.getNotificationCenter().n(nt7VarArr[0], rt7.X1);
                return;
            case 19:
                je4 je4Var3 = (je4) ((ze4) this.b).w.get(ze4.s("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (je4Var3 != null) {
                    if (je4Var3.y) {
                        je4Var3.o(false);
                    }
                    je4Var3.V0 = true;
                    je4Var3.W0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) je4Var3.e1.d).remove(je4Var3);
                    je4Var3.e1.a(je4Var3);
                    je4Var3.e1.b(false);
                    return;
                }
                return;
            case 20:
                ze4 ze4Var2 = (ze4) this.b;
                ze4Var2.getDownloadController().I.removeAll((ArrayList) this.c);
                ze4Var2.getNotificationCenter().k(rt7.g5, new Object[0]);
                return;
            case 21:
                je4 je4Var4 = (je4) this.b;
                bf4 bf4Var = (bf4) this.c;
                je4Var4.a = true;
                bf4Var.b(false);
                return;
            case 22:
                String str4 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    ef4.j().a.write(ef4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    ef4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        ef4.j().a.write(ef4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    ef4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 23:
                lf4 lf4Var = (lf4) this.b;
                List list = (List) this.c;
                lf4Var.getClass();
                try {
                    lf4Var.c();
                    lf4Var.c.beginTransaction();
                    sQLitePreparedStatement = lf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((b81) list.get(i10)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        ef4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        lf4Var.c.commitTransaction();
                    }
                }
            case 24:
                ((ag4) this.b).getMessagesController().j4((TLRPC.User) this.c, false, false);
                return;
            case 25:
                ((ag4) this.b).getMediaDataController().T1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            case 26:
                lh4 lh4Var = (lh4) this.b;
                ((qd) this.c).dismiss();
                nh4 nh4Var = lh4Var.F.c;
                fkc fkcVar2 = nh4Var.x;
                if (fkcVar2 != null) {
                    fkcVar2.a(nh4Var.d);
                }
                nh4Var.finishFragment();
                return;
            case 27:
                ri4 ri4Var = (ri4) this.b;
                nh4 nh4Var2 = new nh4(ri4Var.r, ((ii4) this.c).m);
                nh4Var2.y = new rh4(ri4Var, r9 ? (byte) 1 : (byte) 0);
                nh4Var2.x = new rh4(ri4Var, b);
                ri4Var.presentFragment(nh4Var2);
                return;
            case 28:
                ri4 ri4Var2 = (ri4) this.b;
                Runnable runnable2 = (Runnable) this.c;
                ri4Var2.h = false;
                ri4Var2.s = false;
                ri4Var2.r.g = ri4Var2.E;
                ri4Var2.l0(true);
                ri4Var2.getNotificationCenter().k(rt7.P2, new Object[0]);
                runnable2.run();
                return;
            default:
                ri4 ri4Var3 = (ri4) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = ri4Var3.M;
                ri4Var3.O = false;
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject2;
                    ri4Var3.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                    ri4Var3.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                    arrayList9.clear();
                    arrayList9.addAll(tL_chatlists_exportedInvites.invites);
                    ri4Var3.C0();
                }
                ri4Var3.N = 0;
                return;
        }
    }
}
