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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class i04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i04(Object obj, Object obj2, byte b) {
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
                xi7.s1(((j04) this.c).a.a).w5((TLRPC.EmojiStatus) this.b, null);
                return;
            case 1:
                xi7.s1(((w24) this.c).a.d1).w5((TLRPC.EmojiStatus) this.b, null);
                return;
            case 2:
                w24 w24Var = (w24) this.c;
                TLObject tLObject = (TLObject) this.b;
                int i3 = w24Var.a.d1;
                if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                    dy6.d0(i3).M1(tL_messages_stickerSet, true);
                    dy6.d0(i3).T1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 3:
                s34 s34Var = (s34) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.b;
                s34Var.x.f = true;
                ArrayList arrayList = s34Var.H.q1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                s34Var.a(true);
                return;
            case 4:
                z34 z34Var = (z34) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                a44 a44Var = z34Var.a;
                a44Var.G.W.d(false);
                ArrayList arrayList3 = a44Var.r;
                a44Var.F = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                a44Var.f();
                return;
            case 5:
                final z34 z34Var2 = (z34) this.c;
                final String str = (String) this.b;
                String[] G0 = bm.G0();
                a54 a54Var = z34Var2.a.G;
                if (!Arrays.equals(a54Var.X0, G0)) {
                    dy6.d0(a54Var.d1).O(G0, false);
                }
                a54Var.X0 = G0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                glc glcVar = new glc() { // from class: y34
                    @Override // glc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b3 = b2;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        z34 z34Var3 = z34Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b3) {
                            case 0:
                                dy6.d0(z34Var3.a.G.d1).b2(true, str2, new rd(z34Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                a54 a54Var2 = z34Var3.a.G;
                                if (bna.E || njc.h(a54Var2.d1).p()) {
                                    String L3 = bm.L3((str2 + "").toLowerCase());
                                    int i4 = a54Var2.d1;
                                    ArrayList t0 = dy6.d0(a54Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i5 = 0; i5 < t0.size(); i5++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String L32 = bm.L3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                                    arrayList9.add(new t34(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = dy6.d0(i4).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i6 = 0; i6 < arrayList10.size(); i6++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i6);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String L33 = bm.L3(stickerSetCovered.set.title.toLowerCase());
                                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = dy6.d0(i4).m0(dy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new t34(stickerSetCovered, arrayList7));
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
                xx1 xx1Var = new xx1((Object) z34Var2, (Object) str, (byte) 19);
                final byte b3 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, glcVar, xx1Var, new glc() { // from class: y34
                    @Override // glc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b32 = b3;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        z34 z34Var3 = z34Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b32) {
                            case 0:
                                dy6.d0(z34Var3.a.G.d1).b2(true, str2, new rd(z34Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                a54 a54Var2 = z34Var3.a.G;
                                if (bna.E || njc.h(a54Var2.d1).p()) {
                                    String L3 = bm.L3((str2 + "").toLowerCase());
                                    int i4 = a54Var2.d1;
                                    ArrayList t0 = dy6.d0(a54Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i5 = 0; i5 < t0.size(); i5++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i5);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String L32 = bm.L3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                                    arrayList9.add(new t34(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = dy6.d0(i4).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i6 = 0; i6 < arrayList10.size(); i6++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i6);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String L33 = bm.L3(stickerSetCovered.set.title.toLowerCase());
                                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = dy6.d0(i4).m0(dy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new t34(stickerSetCovered, arrayList7));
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
                }, new xx1((Object) z34Var2, (Object) arrayList4, (byte) 20), new qv0(z34Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 6:
                f44 f44Var = (f44) this.c;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.b);
                int i4 = f44Var.M.d1;
                xi7.s1(i4).k4(tL_contacts_resolvedPeer.users, false);
                xi7.s1(i4).d4(tL_contacts_resolvedPeer.chats, false);
                ml7.a0(i4).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = f44Var.x;
                f44Var.x = null;
                f44Var.F(str2, "", false, false, false);
                return;
            case 7:
                ((f44) this.c).F((String) this.b, "", true, false, false);
                return;
            case 8:
                ((d64) this.c).a.setOnClickListener((View.OnClickListener) this.b);
                return;
            case 9:
                b94 b94Var = (b94) this.c;
                i94 i94Var = (i94) this.b;
                int i5 = b94Var.J - i94Var.c;
                b94Var.J = i5;
                if (i94Var.d) {
                    b94Var.K = i94Var.e;
                    b94Var.L = true;
                }
                if (i5 == 0) {
                    o0c o0cVar = i94Var.b.a;
                    if (!b94Var.p0.a.p() && o0cVar.p()) {
                        b94Var.q0 = -1;
                        b94Var.r0 = 0L;
                    }
                    if (!o0cVar.p()) {
                        List asList = Arrays.asList(((so8) o0cVar).k);
                        p5f.p(asList.size() == b94Var.p.size());
                        for (int i6 = 0; i6 < asList.size(); i6++) {
                            ((y84) b94Var.p.get(i6)).c = (o0c) asList.get(i6);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (b94Var.L) {
                        boolean z3 = i94Var.b.a.p() && b94Var.p0.a.p();
                        boolean b4 = i94Var.b.b.b(b94Var.p0.b);
                        boolean z4 = i94Var.b.d == b94Var.p0.s;
                        if (z3 || (b4 && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i2 = b94Var.l0();
                            if (o0cVar.p() || i94Var.b.b.c()) {
                                j2 = i94Var.b.d;
                            } else {
                                on8 on8Var = i94Var.b;
                                n57 n57Var = on8Var.b;
                                long j3 = on8Var.d;
                                Object obj = n57Var.a;
                                l0c l0cVar = b94Var.o;
                                o0cVar.g(obj, l0cVar);
                                j2 = j3 + l0cVar.e;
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
                    b94Var.L = false;
                    b94Var.w1(i94Var.b, 1, z, b94Var.K, j, i, false);
                    return;
                }
                return;
            case 10:
                w84 w84Var = (w84) this.c;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.b;
                ArrayList arrayList7 = w84Var.a.t0;
                int size = arrayList7.size();
                while (b2 < size) {
                    ((doc) ((vnc) arrayList7.get(b2))).K.onSurfaceTextureUpdated(surfaceTexture);
                    b2++;
                }
                return;
            case 11:
                ((ddc) this.c).a((ArrayList) this.b);
                return;
            case 12:
                xi7.s1(((ya4) this.c).a).Z3((TLRPC.Updates) ((TLObject) this.b), false);
                return;
            case 13:
                ml7 ml7Var = (ml7) this.c;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.b;
                try {
                    try {
                        sQLitePreparedStatement = ml7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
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
                    mf4.g(e, true);
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                }
                return;
            case 14:
                ((hb4) this.c).a((Intent) this.b);
                return;
            case 15:
                fd4 fd4Var = (fd4) this.c;
                String str3 = (String) this.b;
                TextView textView = fd4Var.c;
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
                re4 re4Var = (re4) this.c;
                ArrayList arrayList8 = (ArrayList) this.b;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    mf4.g(e2, false);
                    if (bm.G1(e2)) {
                        LaunchActivity.E(1);
                    } else if (bm.H1(e2)) {
                        bna.h(re4Var.L0);
                    }
                }
                if (re4Var.S0 != null) {
                    int size2 = arrayList8.size();
                    int i7 = (size2 << 4) + 4;
                    tt5 tt5Var = re4.l1;
                    if (tt5Var == null) {
                        re4.l1 = new tt5(i7);
                    } else {
                        tt5Var.b();
                    }
                    re4.l1.c(size2);
                    for (int i8 = 0; i8 < size2; i8++) {
                        pe4 pe4Var = (pe4) arrayList8.get(i8);
                        re4.l1.d(pe4Var.a);
                        re4.l1.d(pe4Var.b);
                    }
                    synchronized (re4Var) {
                        RandomAccessFile randomAccessFile = re4Var.S0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        re4Var.S0.write(re4.l1.a, 0, i7);
                        re4Var.Y0 = false;
                        if (re4Var.Z0) {
                            try {
                                re4Var.S0.getChannel().close();
                            } catch (Exception e3) {
                                mf4.g(e3, true);
                            }
                            re4Var.S0.close();
                            re4Var.S0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 18:
                re4 re4Var2 = (re4) this.c;
                boolean z5 = re4Var2.y && ((boolean[]) this.b)[0];
                int i9 = re4Var2.J;
                boolean z6 = i9 > 0 && re4Var2.a0 >= ((long) i9) && re4Var2.j && re4Var2.W0 < 3;
                long j4 = re4Var2.b0;
                if (j4 == 0 || !(z5 || re4Var2.a0 == j4 || z6)) {
                    re4Var2.q(-1);
                    return;
                }
                try {
                    re4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    re4Var2.h(0, true);
                    return;
                }
            case 19:
                hf4 hf4Var = (hf4) this.c;
                zu7[] zu7VarArr = (zu7[]) this.b;
                hf4Var.getNotificationCenter().n(zu7VarArr[0], dv7.W1);
                hf4Var.getNotificationCenter().n(zu7VarArr[0], dv7.X1);
                return;
            case 20:
                re4 re4Var3 = (re4) ((hf4) this.c).w.get(hf4.s("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.b));
                if (re4Var3 != null) {
                    if (re4Var3.y) {
                        re4Var3.o(false);
                    }
                    re4Var3.V0 = true;
                    re4Var3.W0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) re4Var3.e1.d).remove(re4Var3);
                    re4Var3.e1.a(re4Var3);
                    re4Var3.e1.b(false);
                    return;
                }
                return;
            case 21:
                hf4 hf4Var2 = (hf4) this.c;
                hf4Var2.getDownloadController().I.removeAll((ArrayList) this.b);
                hf4Var2.getNotificationCenter().k(dv7.g5, new Object[0]);
                return;
            case 22:
                re4 re4Var4 = (re4) this.c;
                jf4 jf4Var = (jf4) this.b;
                re4Var4.a = true;
                jf4Var.b(false);
                return;
            case 23:
                String str4 = (String) this.c;
                Throwable th2 = (Throwable) this.b;
                try {
                    mf4.j().a.write(mf4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    mf4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        mf4.j().a.write(mf4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    mf4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 24:
                tf4 tf4Var = (tf4) this.c;
                List list = (List) this.b;
                tf4Var.getClass();
                try {
                    tf4Var.c();
                    tf4Var.c.beginTransaction();
                    sQLitePreparedStatement = tf4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((l81) list.get(i10)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        mf4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        tf4Var.c.commitTransaction();
                    }
                }
            case 25:
                ((ig4) this.c).getMessagesController().j4((TLRPC.User) this.b, false, false);
                return;
            case 26:
                ((ig4) this.c).getMediaDataController().T1((TLRPC.TL_messages_stickerSet) this.b);
                return;
            case 27:
                th4 th4Var = (th4) this.c;
                ((de) this.b).dismiss();
                vh4 vh4Var = th4Var.F.c;
                glc glcVar2 = vh4Var.x;
                if (glcVar2 != null) {
                    glcVar2.a(vh4Var.d);
                }
                vh4Var.finishFragment();
                return;
            case 28:
                zi4 zi4Var = (zi4) this.c;
                vh4 vh4Var2 = new vh4(zi4Var.r, ((qi4) this.b).m);
                vh4Var2.y = new zh4(zi4Var, r9 ? (byte) 1 : (byte) 0);
                vh4Var2.x = new zh4(zi4Var, b);
                zi4Var.presentFragment(vh4Var2);
                return;
            default:
                zi4 zi4Var2 = (zi4) this.c;
                Runnable runnable2 = (Runnable) this.b;
                zi4Var2.h = false;
                zi4Var2.s = false;
                zi4Var2.r.g = zi4Var2.E;
                zi4Var2.l0(true);
                zi4Var2.getNotificationCenter().k(dv7.P2, new Object[0]);
                runnable2.run();
                return;
        }
    }
}
