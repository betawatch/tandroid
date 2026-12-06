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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class h24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h24(Object obj, Object obj2, byte b) {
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
                qh7.s1(((s24) this.b).a.d1).w5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 1:
                s24 s24Var = (s24) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i3 = s24Var.a.d1;
                if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                    yw6.d0(i3).M1(tL_messages_stickerSet, true);
                    yw6.d0(i3).T1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 2:
                o34 o34Var = (o34) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                o34Var.x.f = true;
                ArrayList arrayList = o34Var.H.q1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                o34Var.a(true);
                return;
            case 3:
                v34 v34Var = (v34) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                w34 w34Var = v34Var.a;
                w34Var.G.W.d(false);
                ArrayList arrayList3 = w34Var.r;
                w34Var.F = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                w34Var.f();
                return;
            case 4:
                final v34 v34Var2 = (v34) this.b;
                final String str = (String) this.c;
                String[] G0 = ul.G0();
                w44 w44Var = v34Var2.a.G;
                if (!Arrays.equals(w44Var.X0, G0)) {
                    yw6.d0(w44Var.d1).O(G0, false);
                }
                w44Var.X0 = G0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                mkc mkcVar = new mkc() { // from class: u34
                    @Override // mkc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b3 = b2;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        v34 v34Var3 = v34Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b3) {
                            case 0:
                                yw6.d0(v34Var3.a.G.d1).b2(true, str2, new yt(v34Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                w44 w44Var2 = v34Var3.a.G;
                                if (fma.E || uic.h(w44Var2.d1).p()) {
                                    String K3 = ul.K3((str2 + "").toLowerCase());
                                    int i4 = w44Var2.d1;
                                    ArrayList t0 = yw6.d0(w44Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i5 = 0; i5 < t0.size(); i5++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String K32 = ul.K3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (K32.startsWith(K3) || K32.contains(" ".concat(K3))) {
                                                    arrayList9.add(new p34(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = yw6.d0(i4).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i6 = 0; i6 < arrayList10.size(); i6++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i6);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String K33 = ul.K3(stickerSetCovered.set.title.toLowerCase());
                                                if (K33.startsWith(K3) || K33.contains(" ".concat(K3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = yw6.d0(i4).m0(yw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new p34(stickerSetCovered, arrayList7));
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
                yy1 yy1Var = new yy1((Object) v34Var2, (Object) str, (byte) 18);
                final byte b3 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, mkcVar, yy1Var, new mkc() { // from class: u34
                    @Override // mkc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b32 = b3;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        v34 v34Var3 = v34Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b32) {
                            case 0:
                                yw6.d0(v34Var3.a.G.d1).b2(true, str2, new yt(v34Var3, arrayList9, runnable, (byte) 15));
                                break;
                            default:
                                w44 w44Var2 = v34Var3.a.G;
                                if (fma.E || uic.h(w44Var2.d1).p()) {
                                    String K3 = ul.K3((str2 + "").toLowerCase());
                                    int i4 = w44Var2.d1;
                                    ArrayList t0 = yw6.d0(w44Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i5 = 0; i5 < t0.size(); i5++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String K32 = ul.K3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (K32.startsWith(K3) || K32.contains(" ".concat(K3))) {
                                                    arrayList9.add(new p34(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = yw6.d0(i4).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i6 = 0; i6 < arrayList10.size(); i6++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i6);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String K33 = ul.K3(stickerSetCovered.set.title.toLowerCase());
                                                if (K33.startsWith(K3) || K33.contains(" ".concat(K3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = yw6.d0(i4).m0(yw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new p34(stickerSetCovered, arrayList7));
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
                }, new yy1((Object) v34Var2, (Object) arrayList4, (byte) 19), new lv0(v34Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 5:
                b44 b44Var = (b44) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                int i4 = b44Var.M.d1;
                qh7.s1(i4).k4(tL_contacts_resolvedPeer.users, false);
                qh7.s1(i4).d4(tL_contacts_resolvedPeer.chats, false);
                gk7.a0(i4).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = b44Var.x;
                b44Var.x = null;
                b44Var.F(str2, "", false, false, false);
                return;
            case 6:
                ((b44) this.b).F((String) this.c, "", true, false, false);
                return;
            case 7:
                ((z54) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 8:
                x84 x84Var = (x84) this.b;
                e94 e94Var = (e94) this.c;
                int i5 = x84Var.J - e94Var.c;
                x84Var.J = i5;
                if (e94Var.d) {
                    x84Var.K = e94Var.e;
                    x84Var.L = true;
                }
                if (i5 == 0) {
                    uzb uzbVar = e94Var.b.a;
                    if (!x84Var.p0.a.p() && uzbVar.p()) {
                        x84Var.q0 = -1;
                        x84Var.r0 = 0L;
                    }
                    if (!uzbVar.p()) {
                        List asList = Arrays.asList(((ln8) uzbVar).k);
                        u4f.p(asList.size() == x84Var.p.size());
                        for (int i6 = 0; i6 < asList.size(); i6++) {
                            ((u84) x84Var.p.get(i6)).c = (uzb) asList.get(i6);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (x84Var.L) {
                        boolean z3 = e94Var.b.a.p() && x84Var.p0.a.p();
                        boolean b4 = e94Var.b.b.b(x84Var.p0.b);
                        boolean z4 = e94Var.b.d == x84Var.p0.s;
                        if (z3 || (b4 && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i2 = x84Var.l0();
                            if (uzbVar.p() || e94Var.b.b.c()) {
                                j2 = e94Var.b.d;
                            } else {
                                hm8 hm8Var = e94Var.b;
                                j47 j47Var = hm8Var.b;
                                long j3 = hm8Var.d;
                                Object obj = j47Var.a;
                                rzb rzbVar = x84Var.o;
                                uzbVar.g(obj, rzbVar);
                                j2 = j3 + rzbVar.e;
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
                    x84Var.L = false;
                    x84Var.w1(e94Var.b, 1, z, x84Var.K, j, i, false);
                    return;
                }
                return;
            case 9:
                s84 s84Var = (s84) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = s84Var.a.t0;
                int size = arrayList7.size();
                while (b2 < size) {
                    ((inc) ((zmc) arrayList7.get(b2))).K.onSurfaceTextureUpdated(surfaceTexture);
                    b2++;
                }
                return;
            case 10:
                ((jcc) this.b).a((ArrayList) this.c);
                return;
            case 11:
                qh7.s1(((ua4) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 12:
                gk7 gk7Var = (gk7) this.b;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.c;
                try {
                    try {
                        sQLitePreparedStatement = gk7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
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
                        if4.g(e, true);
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
                ((db4) this.b).a((Intent) this.c);
                return;
            case 14:
                bd4 bd4Var = (bd4) this.b;
                String str3 = (String) this.c;
                TextView textView = bd4Var.c;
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
                ne4 ne4Var = (ne4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    if4.g(e2, false);
                    if (ul.F1(e2)) {
                        LaunchActivity.E(1);
                    } else if (ul.G1(e2)) {
                        fma.h(ne4Var.L0);
                    }
                }
                if (ne4Var.S0 != null) {
                    int size2 = arrayList8.size();
                    int i7 = (size2 << 4) + 4;
                    ps5 ps5Var = ne4.l1;
                    if (ps5Var == null) {
                        ne4.l1 = new ps5(i7);
                    } else {
                        ps5Var.b();
                    }
                    ne4.l1.c(size2);
                    for (int i8 = 0; i8 < size2; i8++) {
                        le4 le4Var = (le4) arrayList8.get(i8);
                        ne4.l1.d(le4Var.a);
                        ne4.l1.d(le4Var.b);
                    }
                    synchronized (ne4Var) {
                        RandomAccessFile randomAccessFile = ne4Var.S0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        ne4Var.S0.write(ne4.l1.a, 0, i7);
                        ne4Var.Y0 = false;
                        if (ne4Var.Z0) {
                            try {
                                ne4Var.S0.getChannel().close();
                            } catch (Exception e3) {
                                if4.g(e3, true);
                            }
                            ne4Var.S0.close();
                            ne4Var.S0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 17:
                ne4 ne4Var2 = (ne4) this.b;
                boolean z5 = ne4Var2.y && ((boolean[]) this.c)[0];
                int i9 = ne4Var2.J;
                boolean z6 = i9 > 0 && ne4Var2.a0 >= ((long) i9) && ne4Var2.j && ne4Var2.W0 < 3;
                long j4 = ne4Var2.b0;
                if (j4 == 0 || !(z5 || ne4Var2.a0 == j4 || z6)) {
                    ne4Var2.q(-1);
                    return;
                }
                try {
                    ne4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    ne4Var2.h(0, true);
                    return;
                }
            case 18:
                df4 df4Var = (df4) this.b;
                ut7[] ut7VarArr = (ut7[]) this.c;
                df4Var.getNotificationCenter().n(ut7VarArr[0], yt7.W1);
                df4Var.getNotificationCenter().n(ut7VarArr[0], yt7.X1);
                return;
            case 19:
                ne4 ne4Var3 = (ne4) ((df4) this.b).w.get(df4.s("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (ne4Var3 != null) {
                    if (ne4Var3.y) {
                        ne4Var3.o(false);
                    }
                    ne4Var3.V0 = true;
                    ne4Var3.W0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) ne4Var3.e1.d).remove(ne4Var3);
                    ne4Var3.e1.a(ne4Var3);
                    ne4Var3.e1.b(false);
                    return;
                }
                return;
            case 20:
                df4 df4Var2 = (df4) this.b;
                df4Var2.getDownloadController().I.removeAll((ArrayList) this.c);
                df4Var2.getNotificationCenter().k(yt7.g5, new Object[0]);
                return;
            case 21:
                ne4 ne4Var4 = (ne4) this.b;
                ff4 ff4Var = (ff4) this.c;
                ne4Var4.a = true;
                ff4Var.b(false);
                return;
            case 22:
                String str4 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    if4.j().a.write(if4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    if4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        if4.j().a.write(if4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    if4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 23:
                pf4 pf4Var = (pf4) this.b;
                List list = (List) this.c;
                pf4Var.getClass();
                try {
                    pf4Var.c();
                    pf4Var.c.beginTransaction();
                    sQLitePreparedStatement = pf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((g81) list.get(i10)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        if4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        pf4Var.c.commitTransaction();
                    }
                }
            case 24:
                ((eg4) this.b).getMessagesController().j4((TLRPC.User) this.c, false, false);
                return;
            case 25:
                ((eg4) this.b).getMediaDataController().T1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            case 26:
                ph4 ph4Var = (ph4) this.b;
                ((wd) this.c).dismiss();
                rh4 rh4Var = ph4Var.F.c;
                mkc mkcVar2 = rh4Var.x;
                if (mkcVar2 != null) {
                    mkcVar2.a(rh4Var.d);
                }
                rh4Var.finishFragment();
                return;
            case 27:
                vi4 vi4Var = (vi4) this.b;
                rh4 rh4Var2 = new rh4(vi4Var.r, ((mi4) this.c).m);
                rh4Var2.y = new vh4(vi4Var, r9 ? (byte) 1 : (byte) 0);
                rh4Var2.x = new vh4(vi4Var, b);
                vi4Var.presentFragment(rh4Var2);
                return;
            case 28:
                vi4 vi4Var2 = (vi4) this.b;
                Runnable runnable2 = (Runnable) this.c;
                vi4Var2.h = false;
                vi4Var2.s = false;
                vi4Var2.r.g = vi4Var2.E;
                vi4Var2.l0(true);
                vi4Var2.getNotificationCenter().k(yt7.P2, new Object[0]);
                runnable2.run();
                return;
            default:
                vi4 vi4Var3 = (vi4) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = vi4Var3.M;
                vi4Var3.O = false;
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject2;
                    vi4Var3.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                    vi4Var3.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                    arrayList9.clear();
                    arrayList9.addAll(tL_chatlists_exportedInvites.invites);
                    vi4Var3.C0();
                }
                vi4Var3.N = 0;
                return;
        }
    }
}
