// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rt1(sy6 sy6Var, int i, boolean z, d8f d8fVar) {
        this.a = (byte) 8;
        this.d = sy6Var;
        this.c = i;
        this.b = z;
        this.e = d8fVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:23|(4:24|25|26|27)|(18:(3:178|179|(29:181|182|183|30|31|32|33|(2:36|34)|37|38|39|40|(6:42|43|44|45|(1:47)(1:156)|48)(1:167)|49|50|(3:136|137|(1:143))|52|53|(9:108|109|110|111|112|113|114|115|(3:117|(1:119)|120))(1:55)|56|(1:107)(2:60|(1:62))|63|(1:65)|66|(4:70|(1:72)|73|(1:77))|78|(2:80|(1:82))|105|106))|49|50|(0)|52|53|(0)(0)|56|(1:58)|107|63|(0)|66|(5:68|70|(0)|73|(2:75|77))|78|(0)|105|106)|29|30|31|32|33|(1:34)|37|38|39|40|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02af, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02a8, code lost:
    
        r12 = r4;
        r4 = null;
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02ad, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02a2, code lost:
    
        r12 = r4;
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02b6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02b7, code lost:
    
        r12 = r4;
        r5 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0190 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ea A[Catch: all -> 0x02b1, Exception -> 0x02b6, LOOP:0: B:34:0x00e4->B:36:0x00ea, LOOP_END, TryCatch #9 {Exception -> 0x02b6, blocks: (B:31:0x00bf, B:34:0x00e4, B:36:0x00ea, B:38:0x00ff, B:40:0x011e, B:42:0x0124), top: B:30:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0124 A[Catch: all -> 0x02b1, Exception -> 0x02b6, TRY_LEAVE, TryCatch #9 {Exception -> 0x02b6, blocks: (B:31:0x00bf, B:34:0x00e4, B:36:0x00ea, B:38:0x00ff, B:40:0x011e, B:42:0x0124), top: B:30:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0200 A[Catch: all -> 0x0281, Exception -> 0x0284, TryCatch #24 {Exception -> 0x0284, all -> 0x0281, blocks: (B:112:0x0196, B:117:0x01a6, B:119:0x01ad, B:56:0x01db, B:58:0x01e2, B:60:0x01e8, B:62:0x01f0, B:63:0x01fa, B:65:0x0200, B:66:0x0218, B:68:0x021f, B:70:0x0223, B:72:0x0229, B:73:0x0230, B:75:0x0238, B:77:0x0242, B:78:0x024d, B:80:0x0253, B:82:0x0262), top: B:111:0x0196 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0229 A[Catch: all -> 0x0281, Exception -> 0x0284, TryCatch #24 {Exception -> 0x0284, all -> 0x0281, blocks: (B:112:0x0196, B:117:0x01a6, B:119:0x01ad, B:56:0x01db, B:58:0x01e2, B:60:0x01e8, B:62:0x01f0, B:63:0x01fa, B:65:0x0200, B:66:0x0218, B:68:0x021f, B:70:0x0223, B:72:0x0229, B:73:0x0230, B:75:0x0238, B:77:0x0242, B:78:0x024d, B:80:0x0253, B:82:0x0262), top: B:111:0x0196 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0253 A[Catch: all -> 0x0281, Exception -> 0x0284, TryCatch #24 {Exception -> 0x0284, all -> 0x0281, blocks: (B:112:0x0196, B:117:0x01a6, B:119:0x01ad, B:56:0x01db, B:58:0x01e2, B:60:0x01e8, B:62:0x01f0, B:63:0x01fa, B:65:0x0200, B:66:0x0218, B:68:0x021f, B:70:0x0223, B:72:0x0229, B:73:0x0230, B:75:0x0238, B:77:0x0242, B:78:0x024d, B:80:0x0253, B:82:0x0262), top: B:111:0x0196 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02f4  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        SQLiteCursor sQLiteCursor;
        rzc rzcVar;
        boolean z;
        int i;
        boolean z2;
        SQLiteCursor queryFinalized;
        rzc TLdeserialize;
        SQLiteCursor queryFinalized2;
        int i2;
        boolean z3;
        boolean z4;
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        kic kicVar;
        long j2;
        long j3;
        switch (this.a) {
            case 0:
                fj2 fj2Var = (fj2) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                int i3 = this.c;
                yv1 yv1Var = (yv1) fj2Var.c;
                if (!z5) {
                    if (yv1Var.B4) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            yv1Var.getMessagesController().S3(yv1Var.e, yv1Var.f, ((Integer) arrayList3.get(i4)).intValue(), true, false, false);
                        }
                    } else {
                        gj7 messagesController = yv1Var.getMessagesController();
                        tub tubVar = yv1Var.e;
                        qzc qzcVar = yv1Var.f;
                        messagesController.getClass();
                        if (tubVar != null || qzcVar != null) {
                            e4e e4eVar = new e4e();
                            e4eVar.peer = messagesController.n1(tubVar != null ? -tubVar.id : qzcVar.id);
                            messagesController.getConnectionsManager().sendRequest(e4eVar, new me5(messagesController, tubVar, qzcVar, (byte) 21));
                        }
                    }
                }
                if (i3 == yv1Var.V3) {
                    yv1Var.T3 = null;
                    return;
                }
                return;
            case 1:
                ((v22) this.d).e0((EditTextBoldCursor) this.e, this.b, this.c - 1);
                return;
            case 2:
                ((ConnectionsManager) this.d).lambda$cancelRequest$9((Runnable) this.e, this.c, this.b);
                return;
            case 3:
                rn3 rn3Var = (rn3) this.d;
                int i5 = this.c;
                q2e q2eVar = (q2e) this.e;
                boolean z6 = this.b;
                if (i5 == rn3Var.j0 && TextUtils.equals(q2eVar.q, rn3Var.k0)) {
                    ConnectionsManager.getInstance(rn3Var.T).sendRequest(q2eVar, new ln3(rn3Var, i5, q2eVar, z6, (byte) 0));
                    return;
                }
                return;
            case 4:
                tn3 tn3Var = (tn3) this.d;
                int i6 = this.c;
                q2e q2eVar2 = (q2e) this.e;
                boolean z7 = this.b;
                if (i6 == tn3Var.g0 && TextUtils.equals(q2eVar2.q, tn3Var.h0)) {
                    ConnectionsManager.getInstance(tn3Var.T).sendRequest(q2eVar2, new ln3(tn3Var, i6, q2eVar2, z7, (byte) 1));
                    return;
                }
                return;
            case 5:
                mg5 mg5Var = (mg5) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i7 = this.c;
                boolean z8 = this.b;
                boolean z9 = tLObject instanceof ngd;
                String[] strArr = mg5Var.H4;
                if (z9) {
                    strArr[i7] = ((ngd) tLObject).link;
                } else {
                    strArr[i7] = "";
                }
                for (int i8 = 0; i8 < 2; i8++) {
                    String str = strArr[i8];
                    if (str == null) {
                        return;
                    }
                    if (str.length() == 0) {
                        strArr[i8] = null;
                    }
                }
                if (z8 || !mg5Var.C0() || mg5Var.S2.b.join_muted) {
                    c = 0;
                } else {
                    c = 0;
                    strArr[0] = null;
                }
                if (strArr[c] != null || strArr[1] != null || !pe2.t0(mg5Var.R2)) {
                    mg5Var.k1(strArr[0], strArr[1], false, z8);
                    return;
                }
                mg5Var.k1(null, gj7.w1(mg5Var.m1.a).S2 + "/" + pe2.K(mg5Var.R2, false), true, z8);
                return;
            case 6:
                ne neVar = (ne) this.d;
                int i9 = this.c;
                String str2 = (String) this.e;
                boolean z10 = this.b;
                neVar.getClass();
                nm.h3(new ht5(i9, str2, z10));
                ((xt5) neVar.c).u.remove(str2);
                return;
            case 7:
                ki6 ki6Var = (ki6) this.d;
                Vector vector = (Vector) this.e;
                boolean z11 = this.b;
                int i10 = this.c;
                HashMap hashMap = ki6Var.N;
                ArrayList arrayList4 = ki6Var.J;
                HashMap hashMap2 = ki6Var.M;
                ki6Var.I = false;
                ArrayList arrayList5 = ki6Var.L;
                int size = arrayList5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((hi6) arrayList5.get(i11)).k = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                int size2 = vector.objects.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    oac oacVar = (oac) vector.objects.get(i12);
                    if (y21.a) {
                        g59.r(oacVar.name, new StringBuilder("loaded lang "));
                    }
                    hi6 hi6Var = new hi6();
                    hi6Var.b = oacVar.name;
                    hi6Var.a = oacVar.native_name;
                    hi6Var.c = oacVar.lang_code.replace('-', '_').toLowerCase();
                    String str3 = oacVar.base_lang_code;
                    if (str3 != null) {
                        hi6Var.e = str3.replace('-', '_').toLowerCase();
                    } else {
                        hi6Var.e = "";
                    }
                    hi6Var.f = oacVar.plural_code.replace('-', '_').toLowerCase();
                    hi6Var.g = oacVar.rtl;
                    hi6Var.d = "remote";
                    hi6Var.k = i12;
                    hi6 F0 = ki6Var.F0(hi6Var.b());
                    if (F0 == null) {
                        arrayList4.add(hi6Var);
                        hashMap.put(hi6Var.b(), hi6Var);
                    } else {
                        F0.b = hi6Var.b;
                        F0.a = hi6Var.a;
                        F0.e = hi6Var.e;
                        F0.f = hi6Var.f;
                        F0.d = hi6Var.d;
                        F0.k = hi6Var.k;
                        hi6Var = F0;
                    }
                    if (!hashMap2.containsKey(hi6Var.b())) {
                        arrayList5.add(hi6Var);
                        hashMap2.put(hi6Var.b(), hi6Var);
                    }
                }
                int i13 = 0;
                while (i13 < arrayList5.size()) {
                    hi6 hi6Var2 = (hi6) arrayList5.get(i13);
                    if (hi6Var2.k == Integer.MAX_VALUE && hi6Var2 != ki6Var.B) {
                        if (y21.a) {
                            tg4.b("remove lang " + hi6Var2.b());
                        }
                        arrayList5.remove(i13);
                        hashMap2.remove(hi6Var2.b());
                        arrayList4.remove(hi6Var2);
                        hashMap.remove(hi6Var2.b());
                        i13--;
                    }
                    i13++;
                }
                ki6Var.a1();
                yv7.e().k(yv7.H4, new Object[0]);
                if (z11) {
                    ki6Var.d(ki6Var.B, true, false, i10);
                    return;
                }
                return;
            case 8:
                ((sy6) this.d).e1(this.c, false, this.b, false, (d8f) this.e);
                return;
            case 9:
                xl7 xl7Var = (xl7) this.d;
                qzc qzcVar2 = (qzc) this.e;
                boolean z12 = this.b;
                int i14 = this.c;
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList6 = new ArrayList();
                try {
                    queryFinalized = xl7Var.b.queryFinalized("SELECT info, pinned FROM user_settings WHERE uid = " + qzcVar2.id, new Object[0]);
                    try {
                        try {
                        } catch (Exception e) {
                            e = e;
                            sQLiteCursor = queryFinalized;
                            z = true;
                            rzcVar = null;
                            i = 0;
                            z2 = false;
                            try {
                                xl7Var.p(e, z);
                                gj7 messagesController2 = xl7Var.getMessagesController();
                                messagesController2.getClass();
                                nm.h3(new tda(messagesController2, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                                if (sQLiteCursor != null) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                gj7 messagesController3 = xl7Var.getMessagesController();
                                messagesController3.getClass();
                                nm.h3(new tda(messagesController3, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = queryFinalized;
                        rzcVar = null;
                        i = 0;
                        z2 = false;
                        gj7 messagesController32 = xl7Var.getMessagesController();
                        messagesController32.getClass();
                        nm.h3(new tda(messagesController32, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
                try {
                    try {
                        if (queryFinalized.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    TLdeserialize = rzc.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    try {
                                        try {
                                            TLdeserialize.pinned_msg_id = queryFinalized.intValue(1);
                                            byteBufferValue.reuse();
                                            queryFinalized.dispose();
                                            SQLiteDatabase sQLiteDatabase = xl7Var.getMessagesStorage().b;
                                            Locale locale = Locale.US;
                                            int i15 = 0;
                                            queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + qzcVar2.id + " ORDER BY mid DESC", new Object[0]);
                                            while (queryFinalized2.next()) {
                                                int intValue = queryFinalized2.intValue(i15);
                                                arrayList6.add(Integer.valueOf(intValue));
                                                hashMap3.put(Integer.valueOf(intValue), null);
                                                i15 = 0;
                                            }
                                            queryFinalized2.dispose();
                                            queryFinalized = xl7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + qzcVar2.id, new Object[0]);
                                            if (queryFinalized.next()) {
                                                i2 = 0;
                                                z3 = false;
                                            } else {
                                                i2 = queryFinalized.intValue(0);
                                                try {
                                                    z3 = queryFinalized.intValue(1) != 0;
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    i = i2;
                                                    rzcVar = TLdeserialize;
                                                    z = true;
                                                    z2 = false;
                                                    sQLiteCursor = queryFinalized;
                                                    xl7Var.p(e, z);
                                                    gj7 messagesController22 = xl7Var.getMessagesController();
                                                    messagesController22.getClass();
                                                    nm.h3(new tda(messagesController22, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    i = i2;
                                                    rzcVar = TLdeserialize;
                                                    z2 = false;
                                                    sQLiteCursor = queryFinalized;
                                                    gj7 messagesController322 = xl7Var.getMessagesController();
                                                    messagesController322.getClass();
                                                    nm.h3(new tda(messagesController322, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    throw th;
                                                }
                                            }
                                            queryFinalized.dispose();
                                            if (TLdeserialize != null) {
                                                try {
                                                    if (TLdeserialize.pinned_msg_id != 0 && (arrayList6.isEmpty() || TLdeserialize.pinned_msg_id > ((Integer) arrayList6.get(0)).intValue())) {
                                                        arrayList6.clear();
                                                        arrayList6.add(Integer.valueOf(TLdeserialize.pinned_msg_id));
                                                        hashMap3.put(Integer.valueOf(TLdeserialize.pinned_msg_id), null);
                                                    }
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    i = i2;
                                                    rzcVar = TLdeserialize;
                                                    z2 = z3;
                                                    sQLiteCursor = null;
                                                    z = true;
                                                    xl7Var.p(e, z);
                                                    gj7 messagesController222 = xl7Var.getMessagesController();
                                                    messagesController222.getClass();
                                                    nm.h3(new tda(messagesController222, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    i = i2;
                                                    rzcVar = TLdeserialize;
                                                    z2 = z3;
                                                    sQLiteCursor = null;
                                                    gj7 messagesController3222 = xl7Var.getMessagesController();
                                                    messagesController3222.getClass();
                                                    nm.h3(new tda(messagesController3222, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    throw th;
                                                }
                                            }
                                            if (arrayList6.isEmpty()) {
                                                try {
                                                    z4 = z3;
                                                    try {
                                                        try {
                                                            ArrayList T0 = xl7Var.getMediaDataController().T0(qzcVar2.id, 0L, arrayList6, true);
                                                            if (T0 != null) {
                                                                int size3 = T0.size();
                                                                for (int i16 = 0; i16 < size3; i16++) {
                                                                    xa7 xa7Var = (xa7) T0.get(i16);
                                                                    hashMap3.put(Integer.valueOf(xa7Var.j1()), xa7Var);
                                                                }
                                                            }
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            arrayList6 = arrayList6;
                                                            z2 = z4;
                                                            i = i2;
                                                            rzcVar = TLdeserialize;
                                                            sQLiteCursor = null;
                                                            z = true;
                                                            xl7Var.p(e, z);
                                                            gj7 messagesController2222 = xl7Var.getMessagesController();
                                                            messagesController2222.getClass();
                                                            nm.h3(new tda(messagesController2222, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                                                            if (sQLiteCursor != null) {
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            arrayList6 = arrayList6;
                                                            z2 = z4;
                                                            i = i2;
                                                            rzcVar = TLdeserialize;
                                                            sQLiteCursor = null;
                                                            gj7 messagesController32222 = xl7Var.getMessagesController();
                                                            messagesController32222.getClass();
                                                            nm.h3(new tda(messagesController32222, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                                                            if (sQLiteCursor != null) {
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                    }
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    z4 = z3;
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    z4 = z3;
                                                }
                                            } else {
                                                z4 = z3;
                                            }
                                            arrayList = new ArrayList();
                                            if (TLdeserialize != null || (TLdeserialize.flags2 & 64) == 0) {
                                                j = 0;
                                            } else {
                                                j = 0;
                                                long j4 = TLdeserialize.personal_channel_id;
                                                if (j4 != 0) {
                                                    arrayList.add(Long.valueOf(j4));
                                                }
                                            }
                                            if (!arrayList.isEmpty()) {
                                                ArrayList arrayList7 = new ArrayList();
                                                xl7Var.S(TextUtils.join(",", arrayList), arrayList7);
                                                nm.h3(new h61(xl7Var, arrayList7, (byte) 17));
                                            }
                                            arrayList2 = new ArrayList();
                                            if (TLdeserialize != null && (kicVar = TLdeserialize.settings) != null) {
                                                j2 = kicVar.bot_inviter_id;
                                                if (j2 != j) {
                                                    arrayList2.add(Long.valueOf(j2));
                                                }
                                                j3 = TLdeserialize.settings.bot_owner_id;
                                                if (j3 != j && !arrayList2.contains(Long.valueOf(j3))) {
                                                    arrayList2.add(Long.valueOf(TLdeserialize.settings.bot_owner_id));
                                                }
                                            }
                                            if (!arrayList2.isEmpty()) {
                                                ArrayList arrayList8 = new ArrayList();
                                                xl7Var.n0(arrayList2, arrayList8, false);
                                                if (!arrayList8.isEmpty()) {
                                                    nm.h3(new h61(xl7Var, arrayList8, (byte) 18));
                                                }
                                            }
                                            gj7 messagesController4 = xl7Var.getMessagesController();
                                            messagesController4.getClass();
                                            nm.h3(new tda(messagesController4, qzcVar2, i14, z12, TLdeserialize, arrayList6, hashMap3, i2, z4));
                                            return;
                                        } catch (Exception e8) {
                                            e = e8;
                                            rzcVar = TLdeserialize;
                                            z = true;
                                            i = 0;
                                            z2 = false;
                                            sQLiteCursor = queryFinalized;
                                            xl7Var.p(e, z);
                                            gj7 messagesController22222 = xl7Var.getMessagesController();
                                            messagesController22222.getClass();
                                            nm.h3(new tda(messagesController22222, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        rzcVar = TLdeserialize;
                                        i = 0;
                                        z2 = false;
                                        sQLiteCursor = queryFinalized;
                                        gj7 messagesController322222 = xl7Var.getMessagesController();
                                        messagesController322222.getClass();
                                        nm.h3(new tda(messagesController322222, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                                        if (sQLiteCursor != null) {
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Exception e9) {
                                e = e9;
                                sQLiteCursor = queryFinalized;
                                z = true;
                                rzcVar = null;
                                i = 0;
                                z2 = false;
                                xl7Var.p(e, z);
                                gj7 messagesController222222 = xl7Var.getMessagesController();
                                messagesController222222.getClass();
                                nm.h3(new tda(messagesController222222, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                                if (sQLiteCursor != null) {
                                }
                            }
                        }
                        if (arrayList6.isEmpty()) {
                        }
                        arrayList = new ArrayList();
                        if (TLdeserialize != null) {
                        }
                        j = 0;
                        if (!arrayList.isEmpty()) {
                        }
                        arrayList2 = new ArrayList();
                        if (TLdeserialize != null) {
                            j2 = kicVar.bot_inviter_id;
                            if (j2 != j) {
                            }
                            j3 = TLdeserialize.settings.bot_owner_id;
                            if (j3 != j) {
                                arrayList2.add(Long.valueOf(TLdeserialize.settings.bot_owner_id));
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                        }
                        gj7 messagesController42 = xl7Var.getMessagesController();
                        messagesController42.getClass();
                        nm.h3(new tda(messagesController42, qzcVar2, i14, z12, TLdeserialize, arrayList6, hashMap3, i2, z4));
                        return;
                    } catch (Exception e10) {
                        e = e10;
                        i = i2;
                        z2 = z3;
                    } catch (Throwable th10) {
                        th = th10;
                        i = i2;
                        z2 = z3;
                    }
                    queryFinalized.dispose();
                    if (TLdeserialize != null) {
                    }
                } catch (Exception e11) {
                    e = e11;
                    i = i2;
                    z2 = z3;
                    rzcVar = TLdeserialize;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    xl7Var.p(e, z);
                    gj7 messagesController2222222 = xl7Var.getMessagesController();
                    messagesController2222222.getClass();
                    nm.h3(new tda(messagesController2222222, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                    if (sQLiteCursor != null) {
                    }
                } catch (Throwable th11) {
                    th = th11;
                    i = i2;
                    z2 = z3;
                    rzcVar = TLdeserialize;
                    sQLiteCursor = queryFinalized;
                    gj7 messagesController3222222 = xl7Var.getMessagesController();
                    messagesController3222222.getClass();
                    nm.h3(new tda(messagesController3222222, qzcVar2, i14, z12, rzcVar, arrayList6, hashMap3, i, z2));
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                TLdeserialize = null;
                queryFinalized.dispose();
                SQLiteDatabase sQLiteDatabase2 = xl7Var.getMessagesStorage().b;
                Locale locale2 = Locale.US;
                int i152 = 0;
                queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + qzcVar2.id + " ORDER BY mid DESC", new Object[0]);
                while (queryFinalized2.next()) {
                }
                queryFinalized2.dispose();
                queryFinalized = xl7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + qzcVar2.id, new Object[0]);
                if (queryFinalized.next()) {
                }
                break;
            case 10:
                nva nvaVar = (nva) this.d;
                boolean z13 = this.b;
                int i17 = this.c;
                od2 od2Var = (od2) this.e;
                if (z13 && nvaVar.U == null && nvaVar.V == null && nvaVar.T == null) {
                    nvaVar.N = (byte) 2;
                    nvaVar.Z0 = true;
                }
                nvaVar.X0 = false;
                if (!nvaVar.a1 && nvaVar.Y0) {
                    nvaVar.y(true);
                    return;
                }
                nvaVar.W0 = nvaVar.k1[0];
                au3.q(i17).v(od2Var);
                nvaVar.E();
                nvaVar.t();
                return;
            default:
                ((VoIPService) this.d).lambda$startConferenceGroupCall$58((String) this.e, this.c, this.b);
                return;
        }
    }

    public /* synthetic */ rt1(fj2 fj2Var, boolean z, ArrayList arrayList, int i) {
        this.a = (byte) 0;
        this.d = fj2Var;
        this.b = z;
        this.e = arrayList;
        this.c = i;
    }

    public /* synthetic */ rt1(nva nvaVar, boolean z, int i, od2 od2Var) {
        this.a = (byte) 10;
        this.d = nvaVar;
        this.b = z;
        this.c = i;
        this.e = od2Var;
    }

    public /* synthetic */ rt1(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
        this.b = z;
    }

    public /* synthetic */ rt1(Object obj, Object obj2, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.b = z;
    }

    public /* synthetic */ rt1(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }
}
