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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ly3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ly3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
    
        if (r8 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a6, code lost:
    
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
                my3 my3Var = (my3) this.b;
                TLObject tLObject = (TLObject) this.c;
                oy3 oy3Var = my3Var.s;
                if (tLObject instanceof hid) {
                    hid hidVar = (hid) tLObject;
                    fz3 fz3Var = oy3Var.r;
                    int i3 = fz3.B1;
                    gg7.w1(fz3Var.a).o4(hidVar.users, false);
                    gg7.w1(fz3Var.a).h4(hidVar.chats, false);
                    wi7.c0(fz3Var.a).s1(hidVar.users, hidVar.chats, true, true);
                }
                my3Var.n = true;
                my3Var.F();
                return;
            case 1:
                gg7.w1(((b04) this.b).a.a).A5((rwb) this.c, null);
                return;
            case 2:
                gg7.w1(((c24) this.b).a.g1).A5((rwb) this.c, null);
                return;
            case 3:
                c24 c24Var = (c24) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i4 = c24Var.a.g1;
                if (tLObject2 instanceof dpd) {
                    dpd dpdVar = (dpd) tLObject2;
                    cw6.e0(i4).N1(dpdVar, true);
                    cw6.e0(i4).U1(dpdVar);
                    return;
                }
                return;
            case 4:
                s24 s24Var = (s24) this.b;
                dpd dpdVar2 = (dpd) this.c;
                s24Var.x.f = true;
                ArrayList arrayList = s24Var.K.t1;
                if (!arrayList.contains(Long.valueOf(dpdVar2.set.id))) {
                    arrayList.add(Long.valueOf(dpdVar2.set.id));
                }
                s24Var.a(true);
                return;
            case 5:
                y24 y24Var = (y24) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                z24 z24Var = y24Var.a;
                z24Var.J.c0.d(false);
                ArrayList arrayList3 = z24Var.r;
                z24Var.I = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                z24Var.f();
                return;
            case 6:
                final y24 y24Var2 = (y24) this.b;
                final String str = (String) this.c;
                String[] H0 = pm.H0();
                w34 w34Var = y24Var2.a.J;
                if (!Arrays.equals(w34Var.a1, H0)) {
                    cw6.e0(w34Var.g1).P(H0, false);
                }
                w34Var.a1 = H0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                yjf yjfVar = new yjf() { // from class: x24
                    @Override // yjf
                    public final void a(Object obj) {
                        rzc rzcVar;
                        ArrayList<TLRPC.Document> arrayList7;
                        rzc rzcVar2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b2 = b;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        y24 y24Var3 = y24Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b2) {
                            case 0:
                                cw6.e0(y24Var3.a.J.g1).c2(true, str2, new se7(y24Var3, arrayList9, runnable, (byte) 18));
                                break;
                            default:
                                w34 w34Var2 = y24Var3.a.J;
                                if (oia.D || zhf.h(w34Var2.g1).p()) {
                                    String N3 = pm.N3((str2 + "").toLowerCase());
                                    int i5 = w34Var2.g1;
                                    ArrayList u0 = cw6.e0(w34Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            dpd dpdVar3 = (dpd) u0.get(i6);
                                            if (dpdVar3 != null && (rzcVar2 = dpdVar3.set) != null && rzcVar2.title != null && (arrayList8 = dpdVar3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(dpdVar3.set.id))) {
                                                String N32 = pm.N3(dpdVar3.set.title.toLowerCase());
                                                if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                                    arrayList9.add(new t24(dpdVar3, dpdVar3.documents));
                                                    hashSet.add(Long.valueOf(dpdVar3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = cw6.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            szc szcVar = (szc) arrayList10.get(i7);
                                            if (szcVar != null && (rzcVar = szcVar.set) != null && rzcVar.title != null && !hashSet.contains(Long.valueOf(rzcVar.id))) {
                                                String N33 = pm.N3(szcVar.set.title.toLowerCase());
                                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                                    if (szcVar instanceof uzc) {
                                                        arrayList7 = ((uzc) szcVar).documents;
                                                    } else if (szcVar instanceof xzc) {
                                                        dpd n0 = cw6.e0(i5).n0(cw6.c0(szcVar.set), Integer.valueOf(szcVar.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = szcVar.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new t24(szcVar, arrayList7));
                                                        hashSet.add(Long.valueOf(szcVar.set.id));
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
                mw1 mw1Var = new mw1(y24Var2, str, (byte) 20);
                final byte b2 = r9 ? (byte) 1 : (byte) 0;
                Utilities.v(0, yjfVar, mw1Var, new yjf() { // from class: x24
                    @Override // yjf
                    public final void a(Object obj) {
                        rzc rzcVar;
                        ArrayList<TLRPC.Document> arrayList7;
                        rzc rzcVar2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b22 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        y24 y24Var3 = y24Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b22) {
                            case 0:
                                cw6.e0(y24Var3.a.J.g1).c2(true, str2, new se7(y24Var3, arrayList9, runnable, (byte) 18));
                                break;
                            default:
                                w34 w34Var2 = y24Var3.a.J;
                                if (oia.D || zhf.h(w34Var2.g1).p()) {
                                    String N3 = pm.N3((str2 + "").toLowerCase());
                                    int i5 = w34Var2.g1;
                                    ArrayList u0 = cw6.e0(w34Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            dpd dpdVar3 = (dpd) u0.get(i6);
                                            if (dpdVar3 != null && (rzcVar2 = dpdVar3.set) != null && rzcVar2.title != null && (arrayList8 = dpdVar3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(dpdVar3.set.id))) {
                                                String N32 = pm.N3(dpdVar3.set.title.toLowerCase());
                                                if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                                    arrayList9.add(new t24(dpdVar3, dpdVar3.documents));
                                                    hashSet.add(Long.valueOf(dpdVar3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = cw6.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            szc szcVar = (szc) arrayList10.get(i7);
                                            if (szcVar != null && (rzcVar = szcVar.set) != null && rzcVar.title != null && !hashSet.contains(Long.valueOf(rzcVar.id))) {
                                                String N33 = pm.N3(szcVar.set.title.toLowerCase());
                                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                                    if (szcVar instanceof uzc) {
                                                        arrayList7 = ((uzc) szcVar).documents;
                                                    } else if (szcVar instanceof xzc) {
                                                        dpd n0 = cw6.e0(i5).n0(cw6.c0(szcVar.set), Integer.valueOf(szcVar.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = szcVar.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new t24(szcVar, arrayList7));
                                                        hashSet.add(Long.valueOf(szcVar.set.id));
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
                }, new mw1(y24Var2, arrayList4, (byte) 21), new nv0(y24Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 7:
                e34 e34Var = (e34) this.b;
                hid hidVar2 = (hid) ((TLObject) this.c);
                int i5 = e34Var.P.g1;
                gg7.w1(i5).o4(hidVar2.users, false);
                gg7.w1(i5).h4(hidVar2.chats, false);
                wi7.c0(i5).s1(hidVar2.users, hidVar2.chats, true, true);
                String str2 = e34Var.x;
                e34Var.x = null;
                e34Var.F(str2, "", false, false, false);
                return;
            case 8:
                ((e34) this.b).F((String) this.c, "", true, false, false);
                return;
            case 9:
                ((c54) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 10:
                e84 e84Var = (e84) this.b;
                l84 l84Var = (l84) this.c;
                int i6 = e84Var.J - l84Var.c;
                e84Var.J = i6;
                if (l84Var.d) {
                    e84Var.K = l84Var.e;
                    e84Var.L = true;
                }
                if (i6 == 0) {
                    zye zyeVar = l84Var.b.a;
                    if (!e84Var.p0.a.p() && zyeVar.p()) {
                        e84Var.q0 = -1;
                        e84Var.r0 = 0L;
                    }
                    if (!zyeVar.p()) {
                        List asList = Arrays.asList(((bm8) zyeVar).k);
                        a7i.q(asList.size() == e84Var.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((a84) e84Var.p.get(i7)).c = (zye) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (e84Var.L) {
                        boolean z3 = l84Var.b.a.p() && e84Var.p0.a.p();
                        boolean b3 = l84Var.b.b.b(e84Var.p0.b);
                        boolean z4 = l84Var.b.d == e84Var.p0.s;
                        if (z3 || (b3 && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i2 = e84Var.l0();
                            if (zyeVar.p() || l84Var.b.b.c()) {
                                j2 = l84Var.b.d;
                            } else {
                                wk8 wk8Var = l84Var.b;
                                k37 k37Var = wk8Var.b;
                                long j3 = wk8Var.d;
                                Object obj = k37Var.a;
                                wye wyeVar = e84Var.o;
                                zyeVar.g(obj, wyeVar);
                                j2 = j3 + wyeVar.e;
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
                    e84Var.L = false;
                    e84Var.z1(l84Var.b, 1, z, e84Var.K, j, i, false);
                    return;
                }
                return;
            case 11:
                y74 y74Var = (y74) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = y74Var.a.t0;
                int size = arrayList7.size();
                while (b < size) {
                    ((bof) ((fnf) arrayList7.get(b))).N.onSurfaceTextureUpdated(surfaceTexture);
                    b++;
                }
                return;
            case 12:
                ((sbf) this.b).a((ArrayList) this.c);
                return;
            case 13:
                gg7.w1(((ia4) this.b).a).d4((g8d) ((TLObject) this.c), false);
                return;
            case 14:
                wi7 wi7Var = (wi7) this.b;
                uxb uxbVar = (uxb) this.c;
                try {
                    try {
                        sQLitePreparedStatement = wi7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, uxbVar.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(uxbVar.getObjectSize());
                        uxbVar.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e) {
                        qe4.g(e, true);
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
                hm2 hm2Var = (hm2) this.b;
                ((pb6) hm2Var.b).e(-1, new et3(hm2Var, (n9f) this.c));
                return;
            case 16:
                ((ra4) this.b).a((Intent) this.c);
                return;
            case 17:
                mc4 mc4Var = (mc4) this.b;
                String str3 = (String) this.c;
                TextView textView = mc4Var.c;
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
                wd4 wd4Var = (wd4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    qe4.g(e2, false);
                    if (pm.H1(e2)) {
                        LaunchActivity.E(1);
                    } else if (pm.I1(e2)) {
                        oia.h(wd4Var.I0);
                    }
                }
                if (wd4Var.P0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    or5 or5Var = wd4.i1;
                    if (or5Var == null) {
                        wd4.i1 = new or5(i8);
                    } else {
                        or5Var.b();
                    }
                    wd4.i1.d(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        ud4 ud4Var = (ud4) arrayList8.get(i9);
                        wd4.i1.e(ud4Var.a);
                        wd4.i1.e(ud4Var.b);
                    }
                    synchronized (wd4Var) {
                        RandomAccessFile randomAccessFile = wd4Var.P0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        wd4Var.P0.write(wd4.i1.a, 0, i8);
                        wd4Var.V0 = false;
                        if (wd4Var.W0) {
                            try {
                                wd4Var.P0.getChannel().close();
                            } catch (Exception e3) {
                                qe4.g(e3, true);
                            }
                            wd4Var.P0.close();
                            wd4Var.P0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 20:
                wd4 wd4Var2 = (wd4) this.b;
                boolean z5 = wd4Var2.y && ((boolean[]) this.c)[0];
                int i10 = wd4Var2.J;
                boolean z6 = i10 > 0 && wd4Var2.Z >= ((long) i10) && wd4Var2.j && wd4Var2.T0 < 3;
                long j4 = wd4Var2.a0;
                if (j4 == 0 || !(z5 || wd4Var2.Z == j4 || z6)) {
                    wd4Var2.s(-1);
                    return;
                }
                try {
                    wd4Var2.k(1, false, true);
                    return;
                } catch (Exception unused) {
                    wd4Var2.j(0, true);
                    return;
                }
            case 21:
                le4 le4Var = (le4) this.b;
                ss7[] ss7VarArr = (ss7[]) this.c;
                le4Var.getNotificationCenter().n(ss7VarArr[0], ws7.W1);
                le4Var.getNotificationCenter().n(ss7VarArr[0], ws7.X1);
                return;
            case 22:
                wd4 wd4Var3 = (wd4) ((le4) this.b).w.get(le4.t("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (wd4Var3 != null) {
                    if (wd4Var3.y) {
                        wd4Var3.q(false);
                    }
                    wd4Var3.S0 = true;
                    wd4Var3.T0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) wd4Var3.b1.d).remove(wd4Var3);
                    wd4Var3.b1.a(wd4Var3);
                    wd4Var3.b1.b(false);
                    return;
                }
                return;
            case 23:
                le4 le4Var2 = (le4) this.b;
                le4Var2.getDownloadController().L.removeAll((ArrayList) this.c);
                le4Var2.getNotificationCenter().k(ws7.k5, new Object[0]);
                return;
            case 24:
                wd4 wd4Var4 = (wd4) this.b;
                ne4 ne4Var = (ne4) this.c;
                wd4Var4.a = true;
                ne4Var.b(false);
                return;
            case 25:
                String str4 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    qe4.j().a.write(qe4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    qe4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        qe4.j().a.write(qe4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    qe4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 26:
                ye4 ye4Var = (ye4) this.b;
                List list = (List) this.c;
                ye4Var.getClass();
                try {
                    ye4Var.c();
                    ye4Var.c.beginTransaction();
                    sQLitePreparedStatement = ye4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((k81) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        qe4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        ye4Var.c.commitTransaction();
                    }
                }
            case 27:
                ((nf4) this.b).getMessagesController().n4((s8d) this.c, false, false);
                return;
            case 28:
                ((nf4) this.b).getMediaDataController().U1((dpd) this.c);
                return;
            default:
                yg4 yg4Var = (yg4) this.b;
                ((bf) this.c).dismiss();
                zg4 zg4Var = (zg4) yg4Var.I.d;
                yjf yjfVar2 = zg4Var.x;
                if (yjfVar2 != null) {
                    yjfVar2.a(zg4Var.d);
                }
                zg4Var.finishFragment();
                return;
        }
    }
}
