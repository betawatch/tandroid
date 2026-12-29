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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class c04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c04(Object obj, Object obj2, byte b) {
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
                d04 d04Var = (d04) this.b;
                TLObject tLObject = (TLObject) this.c;
                f04 f04Var = d04Var.s;
                if (tLObject instanceof fad) {
                    fad fadVar = (fad) tLObject;
                    w04 w04Var = f04Var.r;
                    int i3 = w04.B1;
                    mk7.w1(w04Var.a).o4(fadVar.users, false);
                    mk7.w1(w04Var.a).h4(fadVar.chats, false);
                    cn7.c0(w04Var.a).s1(fadVar.users, fadVar.chats, true, true);
                }
                d04Var.n = true;
                d04Var.F();
                return;
            case 1:
                mk7.w1(((s14) this.b).a.a).A5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 2:
                mk7.w1(((w34) this.b).a.g1).A5((TLRPC.EmojiStatus) this.c, null);
                return;
            case 3:
                w34 w34Var = (w34) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i4 = w34Var.a.g1;
                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                    zz6.e0(i4).N1(tL_messages_stickerSet, true);
                    zz6.e0(i4).U1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 4:
                n44 n44Var = (n44) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                n44Var.x.f = true;
                ArrayList arrayList = n44Var.K.t1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                n44Var.a(true);
                return;
            case 5:
                u44 u44Var = (u44) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                v44 v44Var = u44Var.a;
                v44Var.J.c0.d(false);
                ArrayList arrayList3 = v44Var.r;
                v44Var.I = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                v44Var.f();
                return;
            case 6:
                final u44 u44Var2 = (u44) this.b;
                final String str = (String) this.c;
                String[] H0 = nm.H0();
                u54 u54Var = u44Var2.a.J;
                if (!Arrays.equals(u54Var.a1, H0)) {
                    zz6.e0(u54Var.g1).P(H0, false);
                }
                u54Var.a1 = H0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                ubf ubfVar = new ubf() { // from class: t44
                    @Override // ubf
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b2 = b;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        u44 u44Var3 = u44Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b2) {
                            case 0:
                                zz6.e0(u44Var3.a.J.g1).c2(true, str2, new xi7(u44Var3, arrayList9, runnable, (byte) 18));
                                break;
                            default:
                                u54 u54Var2 = u44Var3.a.J;
                                if (apa.D || t9f.h(u54Var2.g1).p()) {
                                    String N3 = nm.N3((str2 + "").toLowerCase());
                                    int i5 = u54Var2.g1;
                                    ArrayList u0 = zz6.e0(u54Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String N32 = nm.N3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                                    arrayList9.add(new o44(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = zz6.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            juc jucVar = (juc) arrayList10.get(i7);
                                            if (jucVar != null && (stickerSet = jucVar.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String N33 = nm.N3(jucVar.set.title.toLowerCase());
                                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                                    if (jucVar instanceof luc) {
                                                        arrayList7 = ((luc) jucVar).documents;
                                                    } else if (jucVar instanceof nuc) {
                                                        TLRPC.TL_messages_stickerSet n0 = zz6.e0(i5).n0(zz6.c0(jucVar.set), Integer.valueOf(jucVar.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = jucVar.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new o44(jucVar, arrayList7));
                                                        hashSet.add(Long.valueOf(jucVar.set.id));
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
                ox1 ox1Var = new ox1(u44Var2, str, (byte) 20);
                final byte b2 = r9 ? (byte) 1 : (byte) 0;
                Utilities.v(0, ubfVar, ox1Var, new ubf() { // from class: t44
                    @Override // ubf
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b22 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        u44 u44Var3 = u44Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b22) {
                            case 0:
                                zz6.e0(u44Var3.a.J.g1).c2(true, str2, new xi7(u44Var3, arrayList9, runnable, (byte) 18));
                                break;
                            default:
                                u54 u54Var2 = u44Var3.a.J;
                                if (apa.D || t9f.h(u54Var2.g1).p()) {
                                    String N3 = nm.N3((str2 + "").toLowerCase());
                                    int i5 = u54Var2.g1;
                                    ArrayList u0 = zz6.e0(u54Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String N32 = nm.N3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                                    arrayList9.add(new o44(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = zz6.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            juc jucVar = (juc) arrayList10.get(i7);
                                            if (jucVar != null && (stickerSet = jucVar.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String N33 = nm.N3(jucVar.set.title.toLowerCase());
                                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                                    if (jucVar instanceof luc) {
                                                        arrayList7 = ((luc) jucVar).documents;
                                                    } else if (jucVar instanceof nuc) {
                                                        TLRPC.TL_messages_stickerSet n0 = zz6.e0(i5).n0(zz6.c0(jucVar.set), Integer.valueOf(jucVar.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = jucVar.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new o44(jucVar, arrayList7));
                                                        hashSet.add(Long.valueOf(jucVar.set.id));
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
                }, new ox1(u44Var2, arrayList4, (byte) 21), new yv0(u44Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 7:
                a54 a54Var = (a54) this.b;
                fad fadVar2 = (fad) ((TLObject) this.c);
                int i5 = a54Var.P.g1;
                mk7.w1(i5).o4(fadVar2.users, false);
                mk7.w1(i5).h4(fadVar2.chats, false);
                cn7.c0(i5).s1(fadVar2.users, fadVar2.chats, true, true);
                String str2 = a54Var.x;
                a54Var.x = null;
                a54Var.F(str2, "", false, false, false);
                return;
            case 8:
                ((a54) this.b).F((String) this.c, "", true, false, false);
                return;
            case 9:
                ((a74) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 10:
                fa4 fa4Var = (fa4) this.b;
                ma4 ma4Var = (ma4) this.c;
                int i6 = fa4Var.J - ma4Var.c;
                fa4Var.J = i6;
                if (ma4Var.d) {
                    fa4Var.K = ma4Var.e;
                    fa4Var.L = true;
                }
                if (i6 == 0) {
                    dqe dqeVar = ma4Var.b.a;
                    if (!fa4Var.p0.a.p() && dqeVar.p()) {
                        fa4Var.q0 = -1;
                        fa4Var.r0 = 0L;
                    }
                    if (!dqeVar.p()) {
                        List asList = Arrays.asList(((vq8) dqeVar).k);
                        wyh.q(asList.size() == fa4Var.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((ba4) fa4Var.p.get(i7)).c = (dqe) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (fa4Var.L) {
                        boolean z3 = ma4Var.b.a.p() && fa4Var.p0.a.p();
                        boolean b3 = ma4Var.b.b.b(fa4Var.p0.b);
                        boolean z4 = ma4Var.b.d == fa4Var.p0.s;
                        if (z3 || (b3 && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i2 = fa4Var.l0();
                            if (dqeVar.p() || ma4Var.b.b.c()) {
                                j2 = ma4Var.b.d;
                            } else {
                                qp8 qp8Var = ma4Var.b;
                                h77 h77Var = qp8Var.b;
                                long j3 = qp8Var.d;
                                Object obj = h77Var.a;
                                aqe aqeVar = fa4Var.o;
                                dqeVar.g(obj, aqeVar);
                                j2 = j3 + aqeVar.e;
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
                    fa4Var.L = false;
                    fa4Var.z1(ma4Var.b, 1, z, fa4Var.K, j, i, false);
                    return;
                }
                return;
            case 11:
                z94 z94Var = (z94) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = z94Var.a.t0;
                int size = arrayList7.size();
                while (b < size) {
                    ((yff) ((cff) arrayList7.get(b))).N.onSurfaceTextureUpdated(surfaceTexture);
                    b++;
                }
                return;
            case 12:
                ((k3f) this.b).a((ArrayList) this.c);
                return;
            case 13:
                mk7.w1(((jc4) this.b).a).d4((y1d) ((TLObject) this.c), false);
                return;
            case 14:
                cn7 cn7Var = (cn7) this.b;
                x2c x2cVar = (x2c) this.c;
                try {
                    try {
                        sQLitePreparedStatement = cn7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, x2cVar.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(x2cVar.getObjectSize());
                        x2cVar.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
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
                vn2 vn2Var = (vn2) this.b;
                ((df6) vn2Var.b).e(-1, new uu3(vn2Var, (d1f) this.c));
                return;
            case 16:
                ((sc4) this.b).a((Intent) this.c);
                return;
            case 17:
                ne4 ne4Var = (ne4) this.b;
                String str3 = (String) this.c;
                TextView textView = ne4Var.c;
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
                ag4 ag4Var = (ag4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    ug4.g(e2, false);
                    if (nm.H1(e2)) {
                        LaunchActivity.E(1);
                    } else if (nm.I1(e2)) {
                        apa.h(ag4Var.I0);
                    }
                }
                if (ag4Var.P0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    xu5 xu5Var = ag4.i1;
                    if (xu5Var == null) {
                        ag4.i1 = new xu5(i8);
                    } else {
                        xu5Var.b();
                    }
                    ag4.i1.d(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        yf4 yf4Var = (yf4) arrayList8.get(i9);
                        ag4.i1.e(yf4Var.a);
                        ag4.i1.e(yf4Var.b);
                    }
                    synchronized (ag4Var) {
                        RandomAccessFile randomAccessFile = ag4Var.P0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        ag4Var.P0.write(ag4.i1.a, 0, i8);
                        ag4Var.V0 = false;
                        if (ag4Var.W0) {
                            try {
                                ag4Var.P0.getChannel().close();
                            } catch (Exception e3) {
                                ug4.g(e3, true);
                            }
                            ag4Var.P0.close();
                            ag4Var.P0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 20:
                ag4 ag4Var2 = (ag4) this.b;
                boolean z5 = ag4Var2.y && ((boolean[]) this.c)[0];
                int i10 = ag4Var2.J;
                boolean z6 = i10 > 0 && ag4Var2.Z >= ((long) i10) && ag4Var2.j && ag4Var2.T0 < 3;
                long j4 = ag4Var2.a0;
                if (j4 == 0 || !(z5 || ag4Var2.Z == j4 || z6)) {
                    ag4Var2.s(-1);
                    return;
                }
                try {
                    ag4Var2.k(1, false, true);
                    return;
                } catch (Exception unused) {
                    ag4Var2.j(0, true);
                    return;
                }
            case 21:
                pg4 pg4Var = (pg4) this.b;
                ax7[] ax7VarArr = (ax7[]) this.c;
                pg4Var.getNotificationCenter().n(ax7VarArr[0], ex7.W1);
                pg4Var.getNotificationCenter().n(ax7VarArr[0], ex7.X1);
                return;
            case 22:
                ag4 ag4Var3 = (ag4) ((pg4) this.b).w.get(pg4.t("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (ag4Var3 != null) {
                    if (ag4Var3.y) {
                        ag4Var3.q(false);
                    }
                    ag4Var3.S0 = true;
                    ag4Var3.T0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) ag4Var3.b1.d).remove(ag4Var3);
                    ag4Var3.b1.a(ag4Var3);
                    ag4Var3.b1.b(false);
                    return;
                }
                return;
            case 23:
                pg4 pg4Var2 = (pg4) this.b;
                pg4Var2.getDownloadController().L.removeAll((ArrayList) this.c);
                pg4Var2.getNotificationCenter().k(ex7.k5, new Object[0]);
                return;
            case 24:
                ag4 ag4Var4 = (ag4) this.b;
                rg4 rg4Var = (rg4) this.c;
                ag4Var4.a = true;
                rg4Var.b(false);
                return;
            case 25:
                String str4 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    ug4.j().a.write(ug4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    ug4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        ug4.j().a.write(ug4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    ug4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 26:
                ch4 ch4Var = (ch4) this.b;
                List list = (List) this.c;
                ch4Var.getClass();
                try {
                    ch4Var.c();
                    ch4Var.c.beginTransaction();
                    sQLitePreparedStatement = ch4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((w81) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        ug4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        ch4Var.c.commitTransaction();
                    }
                }
            case 27:
                ((rh4) this.b).getMessagesController().n4((k2d) this.c, false, false);
                return;
            case 28:
                ((rh4) this.b).getMediaDataController().U1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            default:
                dj4 dj4Var = (dj4) this.b;
                ((ze) this.c).dismiss();
                fj4 fj4Var = dj4Var.I.c;
                ubf ubfVar2 = fj4Var.x;
                if (ubfVar2 != null) {
                    ubfVar2.a(fj4Var.d);
                }
                fj4Var.finishFragment();
                return;
        }
    }
}
