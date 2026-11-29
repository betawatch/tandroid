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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lx3(Object obj, Object obj2, byte b) {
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
                mx3 mx3Var = (mx3) this.b;
                TLObject tLObject = (TLObject) this.c;
                ox3 ox3Var = mx3Var.s;
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    fy3 fy3Var = ox3Var.r;
                    int i3 = fy3.C1;
                    ye7.t1(fy3Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    ye7.t1(fy3Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    nh7.a0(fy3Var.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                mx3Var.n = true;
                mx3Var.F();
                return;
            case 1:
                ye7.t1(((bz3) this.b).a.a).w5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 2:
                ye7.t1(((p14) this.b).a.d1).w5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 3:
                p14 p14Var = (p14) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i4 = p14Var.a.d1;
                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                    iu6.d0(i4).M1(tL_messages_stickerSet, true);
                    iu6.d0(i4).T1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 4:
                l24 l24Var = (l24) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                l24Var.x.f = true;
                ArrayList arrayList = l24Var.H.q1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                l24Var.a(true);
                return;
            case 5:
                s24 s24Var = (s24) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                t24 t24Var = s24Var.a;
                t24Var.G.W.d(false);
                ArrayList arrayList3 = t24Var.r;
                t24Var.F = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                t24Var.f();
                return;
            case 6:
                final s24 s24Var2 = (s24) this.b;
                final String str = (String) this.c;
                String[] F0 = hm.F0();
                t34 t34Var = s24Var2.a.G;
                if (!Arrays.equals(t34Var.X0, F0)) {
                    iu6.d0(t34Var.d1).O(F0, false);
                }
                t34Var.X0 = F0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                rfc rfcVar = new rfc() { // from class: r24
                    @Override // rfc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b3 = b2;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        s24 s24Var3 = s24Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b3) {
                            case 0:
                                iu6.d0(s24Var3.a.G.d1).b2(true, str2, new gu(s24Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                t34 t34Var2 = s24Var3.a.G;
                                if (rha.E || aec.h(t34Var2.d1).p()) {
                                    String I3 = hm.I3((str2 + "").toLowerCase());
                                    int i5 = t34Var2.d1;
                                    ArrayList t0 = iu6.d0(t34Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String I32 = hm.I3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (I32.startsWith(I3) || I32.contains(" ".concat(I3))) {
                                                    arrayList9.add(new m24(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = iu6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String I33 = hm.I3(stickerSetCovered.set.title.toLowerCase());
                                                if (I33.startsWith(I3) || I33.contains(" ".concat(I3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = iu6.d0(i5).m0(iu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new m24(stickerSetCovered, arrayList7));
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
                ox1 ox1Var = new ox1((Object) s24Var2, (Object) str, (byte) 19);
                final byte b3 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, rfcVar, ox1Var, new rfc() { // from class: r24
                    @Override // rfc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b32 = b3;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        s24 s24Var3 = s24Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b32) {
                            case 0:
                                iu6.d0(s24Var3.a.G.d1).b2(true, str2, new gu(s24Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                t34 t34Var2 = s24Var3.a.G;
                                if (rha.E || aec.h(t34Var2.d1).p()) {
                                    String I3 = hm.I3((str2 + "").toLowerCase());
                                    int i5 = t34Var2.d1;
                                    ArrayList t0 = iu6.d0(t34Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String I32 = hm.I3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (I32.startsWith(I3) || I32.contains(" ".concat(I3))) {
                                                    arrayList9.add(new m24(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = iu6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String I33 = hm.I3(stickerSetCovered.set.title.toLowerCase());
                                                if (I33.startsWith(I3) || I33.contains(" ".concat(I3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = iu6.d0(i5).m0(iu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new m24(stickerSetCovered, arrayList7));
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
                }, new ox1((Object) s24Var2, (Object) arrayList4, (byte) 20), new hv0(s24Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 7:
                y24 y24Var = (y24) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer2 = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                int i5 = y24Var.M.d1;
                ye7.t1(i5).k4(tL_contacts_resolvedPeer2.users, false);
                ye7.t1(i5).d4(tL_contacts_resolvedPeer2.chats, false);
                nh7.a0(i5).n1(tL_contacts_resolvedPeer2.users, tL_contacts_resolvedPeer2.chats, true, true);
                String str2 = y24Var.x;
                y24Var.x = null;
                y24Var.F(str2, "", false, false, false);
                return;
            case 8:
                ((y24) this.b).F((String) this.c, "", true, false, false);
                return;
            case 9:
                ((w44) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 10:
                v74 v74Var = (v74) this.b;
                c84 c84Var = (c84) this.c;
                int i6 = v74Var.J - c84Var.c;
                v74Var.J = i6;
                if (c84Var.d) {
                    v74Var.K = c84Var.e;
                    v74Var.L = true;
                }
                if (i6 == 0) {
                    cvb cvbVar = c84Var.b.a;
                    if (!v74Var.p0.a.p() && cvbVar.p()) {
                        v74Var.q0 = -1;
                        v74Var.r0 = 0L;
                    }
                    if (!cvbVar.p()) {
                        List asList = Arrays.asList(((dj8) cvbVar).k);
                        kze.p(asList.size() == v74Var.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((s74) v74Var.p.get(i7)).c = (cvb) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (v74Var.L) {
                        boolean z3 = c84Var.b.a.p() && v74Var.p0.a.p();
                        boolean b4 = c84Var.b.b.b(v74Var.p0.b);
                        boolean z4 = c84Var.b.d == v74Var.p0.s;
                        if (z3 || (b4 && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i2 = v74Var.l0();
                            if (cvbVar.p() || c84Var.b.b.c()) {
                                j2 = c84Var.b.d;
                            } else {
                                yh8 yh8Var = c84Var.b;
                                s17 s17Var = yh8Var.b;
                                long j3 = yh8Var.d;
                                Object obj = s17Var.a;
                                zub zubVar = v74Var.o;
                                cvbVar.g(obj, zubVar);
                                j2 = j3 + zubVar.e;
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
                    v74Var.L = false;
                    v74Var.w1(c84Var.b, 1, z, v74Var.K, j, i, false);
                    return;
                }
                return;
            case 11:
                q74 q74Var = (q74) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = q74Var.a.t0;
                int size = arrayList7.size();
                while (b2 < size) {
                    ((mic) ((eic) arrayList7.get(b2))).K.onSurfaceTextureUpdated(surfaceTexture);
                    b2++;
                }
                return;
            case 12:
                ((s7c) this.b).a((ArrayList) this.c);
                return;
            case 13:
                ye7.t1(((t94) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 14:
                nh7 nh7Var = (nh7) this.b;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.c;
                try {
                    try {
                        sQLitePreparedStatement = nh7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, tL_factCheck.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_factCheck.getObjectSize());
                        tL_factCheck.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e) {
                        fd4.g(e, true);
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
            case 15:
                ((ca4) this.b).a((Intent) this.c);
                return;
            case 16:
                kc4 kc4Var = (kc4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    fd4.g(e2, false);
                    if (hm.D1(e2)) {
                        LaunchActivity.F(1);
                    } else if (hm.E1(e2)) {
                        rha.h(kc4Var.L0);
                    }
                }
                if (kc4Var.S0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    bq5 bq5Var = kc4.l1;
                    if (bq5Var == null) {
                        kc4.l1 = new bq5(i8);
                    } else {
                        bq5Var.b();
                    }
                    kc4.l1.c(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        ic4 ic4Var = (ic4) arrayList8.get(i9);
                        kc4.l1.d(ic4Var.a);
                        kc4.l1.d(ic4Var.b);
                    }
                    synchronized (kc4Var) {
                        RandomAccessFile randomAccessFile = kc4Var.S0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        kc4Var.S0.write(kc4.l1.a, 0, i8);
                        kc4Var.Y0 = false;
                        if (kc4Var.Z0) {
                            try {
                                kc4Var.S0.getChannel().close();
                            } catch (Exception e3) {
                                fd4.g(e3, true);
                            }
                            kc4Var.S0.close();
                            kc4Var.S0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 17:
                kc4 kc4Var2 = (kc4) this.b;
                boolean z5 = kc4Var2.y && ((boolean[]) this.c)[0];
                int i10 = kc4Var2.J;
                boolean z6 = i10 > 0 && kc4Var2.a0 >= ((long) i10) && kc4Var2.j && kc4Var2.W0 < 3;
                long j4 = kc4Var2.b0;
                if (j4 == 0 || !(z5 || kc4Var2.a0 == j4 || z6)) {
                    kc4Var2.q(-1);
                    return;
                }
                try {
                    kc4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    kc4Var2.h(0, true);
                    return;
                }
            case 18:
                ad4 ad4Var = (ad4) this.b;
                kp7[] kp7VarArr = (kp7[]) this.c;
                ad4Var.getNotificationCenter().n(kp7VarArr[0], op7.U1);
                ad4Var.getNotificationCenter().n(kp7VarArr[0], op7.V1);
                return;
            case 19:
                kc4 kc4Var3 = (kc4) ((ad4) this.b).w.get(ad4.r("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (kc4Var3 != null) {
                    if (kc4Var3.y) {
                        kc4Var3.o(false);
                    }
                    kc4Var3.V0 = true;
                    kc4Var3.W0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) kc4Var3.e1.d).remove(kc4Var3);
                    kc4Var3.e1.a(kc4Var3);
                    kc4Var3.e1.b(false);
                    return;
                }
                return;
            case 20:
                ad4 ad4Var2 = (ad4) this.b;
                ad4Var2.getDownloadController().I.removeAll((ArrayList) this.c);
                ad4Var2.getNotificationCenter().k(op7.e5, new Object[0]);
                return;
            case 21:
                kc4 kc4Var4 = (kc4) this.b;
                cd4 cd4Var = (cd4) this.c;
                kc4Var4.a = true;
                cd4Var.b(false);
                return;
            case 22:
                String str3 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    fd4.j().a.write(fd4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str3 + "\n");
                    fd4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        fd4.j().a.write(fd4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    fd4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 23:
                ld4 ld4Var = (ld4) this.b;
                List list = (List) this.c;
                ld4Var.getClass();
                try {
                    ld4Var.c();
                    ld4Var.c.beginTransaction();
                    sQLitePreparedStatement = ld4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((c81) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        fd4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        ld4Var.c.commitTransaction();
                    }
                }
            case 24:
                ((ae4) this.b).getMessagesController().j4((TLRPC.User) this.c, false, false);
                return;
            case 25:
                ((ae4) this.b).getMediaDataController().T1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            case 26:
                lf4 lf4Var = (lf4) this.b;
                ((ie) this.c).dismiss();
                nf4 nf4Var = lf4Var.F.c;
                rfc rfcVar2 = nf4Var.x;
                if (rfcVar2 != null) {
                    rfcVar2.a(nf4Var.d);
                }
                nf4Var.finishFragment();
                return;
            case 27:
                rg4 rg4Var = (rg4) this.b;
                nf4 nf4Var2 = new nf4(rg4Var.r, ((ig4) this.c).m);
                nf4Var2.y = new rf4(rg4Var, r9 ? (byte) 1 : (byte) 0);
                nf4Var2.x = new rf4(rg4Var, b);
                rg4Var.presentFragment(nf4Var2);
                return;
            case 28:
                rg4 rg4Var2 = (rg4) this.b;
                Runnable runnable = (Runnable) this.c;
                rg4Var2.h = false;
                rg4Var2.s = false;
                rg4Var2.r.g = rg4Var2.E;
                rg4Var2.l0(true);
                rg4Var2.getNotificationCenter().k(op7.N2, new Object[0]);
                runnable.run();
                return;
            default:
                rg4 rg4Var3 = (rg4) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList9 = rg4Var3.M;
                rg4Var3.O = false;
                if (tLObject3 instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject3;
                    rg4Var3.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                    rg4Var3.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                    arrayList9.clear();
                    arrayList9.addAll(tL_chatlists_exportedInvites.invites);
                    rg4Var3.C0();
                }
                rg4Var3.N = 0;
                return;
        }
    }
}
