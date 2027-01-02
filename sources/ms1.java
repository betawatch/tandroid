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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ms1(ut6 ut6Var, int i, boolean z, xjf xjfVar) {
        this.a = (byte) 8;
        this.d = ut6Var;
        this.c = i;
        this.b = z;
        this.e = xjfVar;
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
        x8d x8dVar;
        boolean z;
        int i;
        boolean z2;
        SQLiteCursor queryFinalized;
        x8d TLdeserialize;
        SQLiteCursor queryFinalized2;
        int i2;
        boolean z3;
        boolean z4;
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        kmc kmcVar;
        long j2;
        long j3;
        switch (this.a) {
            case 0:
                xy6 xy6Var = (xy6) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                int i3 = this.c;
                ku1 ku1Var = (ku1) xy6Var.c;
                if (!z5) {
                    if (ku1Var.B4) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            ku1Var.getMessagesController().Q3(ku1Var.e, ku1Var.f, ((Integer) arrayList3.get(i4)).intValue(), true, false, false);
                        }
                    } else {
                        rd7 messagesController = ku1Var.getMessagesController();
                        jlb jlbVar = ku1Var.e;
                        w8d w8dVar = ku1Var.f;
                        messagesController.getClass();
                        if (jlbVar != null || w8dVar != null) {
                            kge kgeVar = new kge();
                            kgeVar.peer = messagesController.n1(jlbVar != null ? -jlbVar.id : w8dVar.id);
                            messagesController.getConnectionsManager().sendRequest(kgeVar, new y95(messagesController, jlbVar, w8dVar, (byte) 24));
                        }
                    }
                }
                if (i3 == ku1Var.V3) {
                    ku1Var.T3 = null;
                    return;
                }
                return;
            case 1:
                ((f12) this.d).d0((EditTextBoldCursor) this.e, this.b, this.c - 1);
                return;
            case 2:
                ((ConnectionsManager) this.d).lambda$cancelRequest$9((Runnable) this.e, this.c, this.b);
                return;
            case 3:
                vk3 vk3Var = (vk3) this.d;
                int i5 = this.c;
                uee ueeVar = (uee) this.e;
                boolean z6 = this.b;
                if (i5 == vk3Var.j0 && TextUtils.equals(ueeVar.q, vk3Var.k0)) {
                    ConnectionsManager.getInstance(vk3Var.T).sendRequest(ueeVar, new pk3(vk3Var, i5, ueeVar, z6, (byte) 0));
                    return;
                }
                return;
            case 4:
                ww9 ww9Var = (ww9) this.d;
                int i6 = this.c;
                uee ueeVar2 = (uee) this.e;
                boolean z7 = this.b;
                if (i6 == ww9Var.g0 && TextUtils.equals(ueeVar2.q, ww9Var.h0)) {
                    ConnectionsManager.getInstance(ww9Var.T).sendRequest(ueeVar2, new pk3(ww9Var, i6, ueeVar2, z7, (byte) 1));
                    return;
                }
                return;
            case 5:
                vb5 vb5Var = (vb5) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i7 = this.c;
                boolean z8 = this.b;
                boolean z9 = tLObject instanceof gsd;
                String[] strArr = vb5Var.H4;
                if (z9) {
                    strArr[i7] = ((gsd) tLObject).link;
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
                if (z8 || !vb5Var.C0() || vb5Var.S2.b.join_muted) {
                    c = 0;
                } else {
                    c = 0;
                    strArr[0] = null;
                }
                if (strArr[c] != null || strArr[1] != null || !lc2.t0(vb5Var.R2)) {
                    vb5Var.k1(strArr[0], strArr[1], false, z8);
                    return;
                }
                vb5Var.k1(null, rd7.w1(vb5Var.m1.a).S2 + "/" + lc2.K(false, vb5Var.R2), true, z8);
                return;
            case 6:
                pe peVar = (pe) this.d;
                int i9 = this.c;
                String str2 = (String) this.e;
                boolean z10 = this.b;
                peVar.getClass();
                pm.h3(new eo5(i9, str2, z10));
                ((uo5) peVar.c).u.remove(str2);
                return;
            case 7:
                md6 md6Var = (md6) this.d;
                Vector vector = (Vector) this.e;
                boolean z11 = this.b;
                int i10 = this.c;
                HashMap hashMap = md6Var.N;
                ArrayList arrayList4 = md6Var.J;
                HashMap hashMap2 = md6Var.M;
                md6Var.I = false;
                ArrayList arrayList5 = md6Var.L;
                int size = arrayList5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((jd6) arrayList5.get(i11)).k = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                int size2 = vector.objects.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    f8c f8cVar = (f8c) vector.objects.get(i12);
                    if (i21.a) {
                        s98.q(f8cVar.name, new StringBuilder("loaded lang "));
                    }
                    jd6 jd6Var = new jd6();
                    jd6Var.b = f8cVar.name;
                    jd6Var.a = f8cVar.native_name;
                    jd6Var.c = f8cVar.lang_code.replace('-', '_').toLowerCase();
                    String str3 = f8cVar.base_lang_code;
                    if (str3 != null) {
                        jd6Var.e = str3.replace('-', '_').toLowerCase();
                    } else {
                        jd6Var.e = "";
                    }
                    jd6Var.f = f8cVar.plural_code.replace('-', '_').toLowerCase();
                    jd6Var.g = f8cVar.rtl;
                    jd6Var.d = "remote";
                    jd6Var.k = i12;
                    jd6 F0 = md6Var.F0(jd6Var.b());
                    if (F0 == null) {
                        arrayList4.add(jd6Var);
                        hashMap.put(jd6Var.b(), jd6Var);
                    } else {
                        F0.b = jd6Var.b;
                        F0.a = jd6Var.a;
                        F0.e = jd6Var.e;
                        F0.f = jd6Var.f;
                        F0.d = jd6Var.d;
                        F0.k = jd6Var.k;
                        jd6Var = F0;
                    }
                    if (!hashMap2.containsKey(jd6Var.b())) {
                        arrayList5.add(jd6Var);
                        hashMap2.put(jd6Var.b(), jd6Var);
                    }
                }
                int i13 = 0;
                while (i13 < arrayList5.size()) {
                    jd6 jd6Var2 = (jd6) arrayList5.get(i13);
                    if (jd6Var2.k == Integer.MAX_VALUE && jd6Var2 != md6Var.B) {
                        if (i21.a) {
                            xc4.b("remove lang " + jd6Var2.b());
                        }
                        arrayList5.remove(i13);
                        hashMap2.remove(jd6Var2.b());
                        arrayList4.remove(jd6Var2);
                        hashMap.remove(jd6Var2.b());
                        i13--;
                    }
                    i13++;
                }
                md6Var.a1();
                jq7.e().k(jq7.H4, new Object[0]);
                if (z11) {
                    md6Var.d(md6Var.B, true, false, i10);
                    return;
                }
                return;
            case 8:
                ((ut6) this.d).e1(this.c, false, this.b, false, (xjf) this.e);
                return;
            case 9:
                hg7 hg7Var = (hg7) this.d;
                w8d w8dVar2 = (w8d) this.e;
                boolean z12 = this.b;
                int i14 = this.c;
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList6 = new ArrayList();
                try {
                    queryFinalized = hg7Var.b.queryFinalized("SELECT info, pinned FROM user_settings WHERE uid = " + w8dVar2.id, new Object[0]);
                    try {
                        try {
                        } catch (Exception e) {
                            e = e;
                            sQLiteCursor = queryFinalized;
                            z = true;
                            x8dVar = null;
                            i = 0;
                            z2 = false;
                            try {
                                hg7Var.p(e, z);
                                rd7 messagesController2 = hg7Var.getMessagesController();
                                messagesController2.getClass();
                                pm.h3(new x4a(messagesController2, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
                                if (sQLiteCursor != null) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                rd7 messagesController3 = hg7Var.getMessagesController();
                                messagesController3.getClass();
                                pm.h3(new x4a(messagesController3, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = queryFinalized;
                        x8dVar = null;
                        i = 0;
                        z2 = false;
                        rd7 messagesController32 = hg7Var.getMessagesController();
                        messagesController32.getClass();
                        pm.h3(new x4a(messagesController32, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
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
                                    TLdeserialize = x8d.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    try {
                                        try {
                                            TLdeserialize.pinned_msg_id = queryFinalized.intValue(1);
                                            byteBufferValue.reuse();
                                            queryFinalized.dispose();
                                            SQLiteDatabase sQLiteDatabase = hg7Var.getMessagesStorage().b;
                                            Locale locale = Locale.US;
                                            int i15 = 0;
                                            queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + w8dVar2.id + " ORDER BY mid DESC", new Object[0]);
                                            while (queryFinalized2.next()) {
                                                int intValue = queryFinalized2.intValue(i15);
                                                arrayList6.add(Integer.valueOf(intValue));
                                                hashMap3.put(Integer.valueOf(intValue), null);
                                                i15 = 0;
                                            }
                                            queryFinalized2.dispose();
                                            queryFinalized = hg7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + w8dVar2.id, new Object[0]);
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
                                                    x8dVar = TLdeserialize;
                                                    z = true;
                                                    z2 = false;
                                                    sQLiteCursor = queryFinalized;
                                                    hg7Var.p(e, z);
                                                    rd7 messagesController22 = hg7Var.getMessagesController();
                                                    messagesController22.getClass();
                                                    pm.h3(new x4a(messagesController22, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    i = i2;
                                                    x8dVar = TLdeserialize;
                                                    z2 = false;
                                                    sQLiteCursor = queryFinalized;
                                                    rd7 messagesController322 = hg7Var.getMessagesController();
                                                    messagesController322.getClass();
                                                    pm.h3(new x4a(messagesController322, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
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
                                                    x8dVar = TLdeserialize;
                                                    z2 = z3;
                                                    sQLiteCursor = null;
                                                    z = true;
                                                    hg7Var.p(e, z);
                                                    rd7 messagesController222 = hg7Var.getMessagesController();
                                                    messagesController222.getClass();
                                                    pm.h3(new x4a(messagesController222, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    i = i2;
                                                    x8dVar = TLdeserialize;
                                                    z2 = z3;
                                                    sQLiteCursor = null;
                                                    rd7 messagesController3222 = hg7Var.getMessagesController();
                                                    messagesController3222.getClass();
                                                    pm.h3(new x4a(messagesController3222, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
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
                                                            ArrayList T0 = hg7Var.getMediaDataController().T0(w8dVar2.id, 0L, arrayList6, true);
                                                            if (T0 != null) {
                                                                int size3 = T0.size();
                                                                for (int i16 = 0; i16 < size3; i16++) {
                                                                    n57 n57Var = (n57) T0.get(i16);
                                                                    hashMap3.put(Integer.valueOf(n57Var.j1()), n57Var);
                                                                }
                                                            }
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            arrayList6 = arrayList6;
                                                            z2 = z4;
                                                            i = i2;
                                                            x8dVar = TLdeserialize;
                                                            sQLiteCursor = null;
                                                            z = true;
                                                            hg7Var.p(e, z);
                                                            rd7 messagesController2222 = hg7Var.getMessagesController();
                                                            messagesController2222.getClass();
                                                            pm.h3(new x4a(messagesController2222, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
                                                            if (sQLiteCursor != null) {
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            arrayList6 = arrayList6;
                                                            z2 = z4;
                                                            i = i2;
                                                            x8dVar = TLdeserialize;
                                                            sQLiteCursor = null;
                                                            rd7 messagesController32222 = hg7Var.getMessagesController();
                                                            messagesController32222.getClass();
                                                            pm.h3(new x4a(messagesController32222, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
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
                                                hg7Var.T(TextUtils.join(",", arrayList), arrayList7);
                                                pm.h3(new q51(hg7Var, arrayList7, (byte) 17));
                                            }
                                            arrayList2 = new ArrayList();
                                            if (TLdeserialize != null && (kmcVar = TLdeserialize.settings) != null) {
                                                j2 = kmcVar.bot_inviter_id;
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
                                                hg7Var.o0(arrayList2, arrayList8, false);
                                                if (!arrayList8.isEmpty()) {
                                                    pm.h3(new q51(hg7Var, arrayList8, (byte) 18));
                                                }
                                            }
                                            rd7 messagesController4 = hg7Var.getMessagesController();
                                            messagesController4.getClass();
                                            pm.h3(new x4a(messagesController4, w8dVar2, i14, z12, TLdeserialize, arrayList6, hashMap3, i2, z4));
                                            return;
                                        } catch (Exception e8) {
                                            e = e8;
                                            x8dVar = TLdeserialize;
                                            z = true;
                                            i = 0;
                                            z2 = false;
                                            sQLiteCursor = queryFinalized;
                                            hg7Var.p(e, z);
                                            rd7 messagesController22222 = hg7Var.getMessagesController();
                                            messagesController22222.getClass();
                                            pm.h3(new x4a(messagesController22222, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        x8dVar = TLdeserialize;
                                        i = 0;
                                        z2 = false;
                                        sQLiteCursor = queryFinalized;
                                        rd7 messagesController322222 = hg7Var.getMessagesController();
                                        messagesController322222.getClass();
                                        pm.h3(new x4a(messagesController322222, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
                                        if (sQLiteCursor != null) {
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Exception e9) {
                                e = e9;
                                sQLiteCursor = queryFinalized;
                                z = true;
                                x8dVar = null;
                                i = 0;
                                z2 = false;
                                hg7Var.p(e, z);
                                rd7 messagesController222222 = hg7Var.getMessagesController();
                                messagesController222222.getClass();
                                pm.h3(new x4a(messagesController222222, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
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
                            j2 = kmcVar.bot_inviter_id;
                            if (j2 != j) {
                            }
                            j3 = TLdeserialize.settings.bot_owner_id;
                            if (j3 != j) {
                                arrayList2.add(Long.valueOf(TLdeserialize.settings.bot_owner_id));
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                        }
                        rd7 messagesController42 = hg7Var.getMessagesController();
                        messagesController42.getClass();
                        pm.h3(new x4a(messagesController42, w8dVar2, i14, z12, TLdeserialize, arrayList6, hashMap3, i2, z4));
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
                    x8dVar = TLdeserialize;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    hg7Var.p(e, z);
                    rd7 messagesController2222222 = hg7Var.getMessagesController();
                    messagesController2222222.getClass();
                    pm.h3(new x4a(messagesController2222222, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
                    if (sQLiteCursor != null) {
                    }
                } catch (Throwable th11) {
                    th = th11;
                    i = i2;
                    z2 = z3;
                    x8dVar = TLdeserialize;
                    sQLiteCursor = queryFinalized;
                    rd7 messagesController3222222 = hg7Var.getMessagesController();
                    messagesController3222222.getClass();
                    pm.h3(new x4a(messagesController3222222, w8dVar2, i14, z12, x8dVar, arrayList6, hashMap3, i, z2));
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                TLdeserialize = null;
                queryFinalized.dispose();
                SQLiteDatabase sQLiteDatabase2 = hg7Var.getMessagesStorage().b;
                Locale locale2 = Locale.US;
                int i152 = 0;
                queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + w8dVar2.id + " ORDER BY mid DESC", new Object[0]);
                while (queryFinalized2.next()) {
                }
                queryFinalized2.dispose();
                queryFinalized = hg7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + w8dVar2.id, new Object[0]);
                if (queryFinalized.next()) {
                }
                break;
            case 10:
                ula ulaVar = (ula) this.d;
                boolean z13 = this.b;
                int i17 = this.c;
                nb2 nb2Var = (nb2) this.e;
                if (z13 && ulaVar.U == null && ulaVar.V == null && ulaVar.T == null) {
                    ulaVar.N = (byte) 2;
                    ulaVar.Z0 = true;
                }
                ulaVar.X0 = false;
                if (!ulaVar.a1 && ulaVar.Y0) {
                    ulaVar.y(true);
                    return;
                }
                ulaVar.W0 = ulaVar.k1[0];
                cr3.q(i17).v(nb2Var);
                ulaVar.E();
                ulaVar.t();
                return;
            default:
                ((VoIPService) this.d).lambda$startConferenceGroupCall$58((String) this.e, this.c, this.b);
                return;
        }
    }

    public /* synthetic */ ms1(xy6 xy6Var, boolean z, ArrayList arrayList, int i) {
        this.a = (byte) 0;
        this.d = xy6Var;
        this.b = z;
        this.e = arrayList;
        this.c = i;
    }

    public /* synthetic */ ms1(ula ulaVar, boolean z, int i, nb2 nb2Var) {
        this.a = (byte) 10;
        this.d = ulaVar;
        this.b = z;
        this.c = i;
        this.e = nb2Var;
    }

    public /* synthetic */ ms1(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
        this.b = z;
    }

    public /* synthetic */ ms1(Object obj, Object obj2, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.b = z;
    }

    public /* synthetic */ ms1(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }
}
