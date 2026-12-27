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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fv1(q57 q57Var, int i, boolean z, qhe qheVar) {
        this.a = (byte) 8;
        this.d = q57Var;
        this.c = i;
        this.b = z;
        this.e = qheVar;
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
        TLRPC.UserFull userFull;
        boolean z;
        int i;
        boolean z2;
        SQLiteCursor queryFinalized;
        TLRPC.UserFull TLdeserialize;
        SQLiteCursor queryFinalized2;
        int i2;
        boolean z3;
        boolean z4;
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        TLRPC.PeerSettings peerSettings;
        long j2;
        long j3;
        switch (this.a) {
            case 0:
                gv1 gv1Var = (gv1) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                int i3 = this.c;
                rx1 rx1Var = gv1Var.b;
                if (!z5) {
                    if (rx1Var.B4) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            rx1Var.getMessagesController().S3(rx1Var.e, rx1Var.f, ((Integer) arrayList3.get(i4)).intValue(), true, false, false);
                        }
                    } else {
                        kq7 messagesController = rx1Var.getMessagesController();
                        TLRPC.Chat chat = rx1Var.e;
                        TLRPC.User user = rx1Var.f;
                        messagesController.getClass();
                        if (chat != null || user != null) {
                            gcd gcdVar = new gcd();
                            gcdVar.peer = messagesController.n1(chat != null ? -chat.id : user.id);
                            messagesController.getConnectionsManager().sendRequest(gcdVar, new qi5(messagesController, chat, user, (byte) 24));
                        }
                    }
                }
                if (i3 == rx1Var.V3) {
                    rx1Var.T3 = null;
                    return;
                }
                return;
            case 1:
                ((t42) this.d).d0((EditTextBoldCursor) this.e, this.b, this.c - 1);
                return;
            case 2:
                ((ConnectionsManager) this.d).lambda$cancelRequest$9((Runnable) this.e, this.c, this.b);
                return;
            case 3:
                rq3 rq3Var = (rq3) this.d;
                int i5 = this.c;
                sad sadVar = (sad) this.e;
                boolean z6 = this.b;
                if (i5 == rq3Var.j0 && TextUtils.equals(sadVar.q, rq3Var.k0)) {
                    ConnectionsManager.getInstance(rq3Var.T).sendRequest(sadVar, new lq3(rq3Var, i5, sadVar, z6, (byte) 0));
                    return;
                }
                return;
            case 4:
                tq3 tq3Var = (tq3) this.d;
                int i6 = this.c;
                sad sadVar2 = (sad) this.e;
                boolean z7 = this.b;
                if (i6 == tq3Var.g0 && TextUtils.equals(sadVar2.q, tq3Var.h0)) {
                    ConnectionsManager.getInstance(tq3Var.T).sendRequest(sadVar2, new lq3(tq3Var, i6, sadVar2, z7, (byte) 1));
                    return;
                }
                return;
            case 5:
                pl5 pl5Var = (pl5) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i7 = this.c;
                boolean z8 = this.b;
                boolean z9 = tLObject instanceof fpc;
                String[] strArr = pl5Var.H4;
                if (z9) {
                    strArr[i7] = ((fpc) tLObject).link;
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
                if (z8 || !pl5Var.C0() || pl5Var.S2.b.join_muted) {
                    c = 0;
                } else {
                    c = 0;
                    strArr[0] = null;
                }
                if (strArr[c] != null || strArr[1] != null || !yg2.t0(pl5Var.R2)) {
                    pl5Var.k1(strArr[0], strArr[1], false, z8);
                    return;
                }
                pl5Var.k1(null, kq7.w1(pl5Var.m1.a).S2 + "/" + yg2.K(pl5Var.R2, false), true, z8);
                return;
            case 6:
                xy5 xy5Var = (xy5) this.d;
                int i9 = this.c;
                String str2 = (String) this.e;
                boolean z10 = this.b;
                xy5Var.getClass();
                an.h3(new wy5(i9, str2, z10));
                xy5Var.b.u.remove(str2);
                return;
            case 7:
                qo6 qo6Var = (qo6) this.d;
                Vector vector = (Vector) this.e;
                boolean z11 = this.b;
                int i10 = this.c;
                HashMap hashMap = qo6Var.N;
                ArrayList arrayList4 = qo6Var.J;
                HashMap hashMap2 = qo6Var.M;
                qo6Var.I = false;
                ArrayList arrayList5 = qo6Var.L;
                int size = arrayList5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((no6) arrayList5.get(i11)).k = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                int size2 = vector.objects.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) vector.objects.get(i12);
                    if (a41.a) {
                        de9.r(tL_langPackLanguage.name, new StringBuilder("loaded lang "));
                    }
                    no6 no6Var = new no6();
                    no6Var.b = tL_langPackLanguage.name;
                    no6Var.a = tL_langPackLanguage.native_name;
                    no6Var.c = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    String str3 = tL_langPackLanguage.base_lang_code;
                    if (str3 != null) {
                        no6Var.e = str3.replace('-', '_').toLowerCase();
                    } else {
                        no6Var.e = "";
                    }
                    no6Var.f = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    no6Var.g = tL_langPackLanguage.rtl;
                    no6Var.d = "remote";
                    no6Var.k = i12;
                    no6 F0 = qo6Var.F0(no6Var.b());
                    if (F0 == null) {
                        arrayList4.add(no6Var);
                        hashMap.put(no6Var.b(), no6Var);
                    } else {
                        F0.b = no6Var.b;
                        F0.a = no6Var.a;
                        F0.e = no6Var.e;
                        F0.f = no6Var.f;
                        F0.d = no6Var.d;
                        F0.k = no6Var.k;
                        no6Var = F0;
                    }
                    if (!hashMap2.containsKey(no6Var.b())) {
                        arrayList5.add(no6Var);
                        hashMap2.put(no6Var.b(), no6Var);
                    }
                }
                int i13 = 0;
                while (i13 < arrayList5.size()) {
                    no6 no6Var2 = (no6) arrayList5.get(i13);
                    if (no6Var2.k == Integer.MAX_VALUE && no6Var2 != qo6Var.B) {
                        if (a41.a) {
                            mk4.b("remove lang " + no6Var2.b());
                        }
                        arrayList5.remove(i13);
                        hashMap2.remove(no6Var2.b());
                        arrayList4.remove(no6Var2);
                        hashMap.remove(no6Var2.b());
                        i13--;
                    }
                    i13++;
                }
                qo6Var.a1();
                e38.e().k(e38.H4, new Object[0]);
                if (z11) {
                    qo6Var.d(qo6Var.B, true, false, i10);
                    return;
                }
                return;
            case 8:
                ((q57) this.d).e1(this.c, false, this.b, false, (qhe) this.e);
                return;
            case 9:
                at7 at7Var = (at7) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                boolean z12 = this.b;
                int i14 = this.c;
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList6 = new ArrayList();
                try {
                    queryFinalized = at7Var.b.queryFinalized("SELECT info, pinned FROM user_settings WHERE uid = " + user2.id, new Object[0]);
                    try {
                        try {
                        } catch (Exception e) {
                            e = e;
                            sQLiteCursor = queryFinalized;
                            z = true;
                            userFull = null;
                            i = 0;
                            z2 = false;
                            try {
                                at7Var.p(e, z);
                                kq7 messagesController2 = at7Var.getMessagesController();
                                messagesController2.getClass();
                                an.h3(new una(messagesController2, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                                if (sQLiteCursor != null) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                kq7 messagesController3 = at7Var.getMessagesController();
                                messagesController3.getClass();
                                an.h3(new una(messagesController3, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = queryFinalized;
                        userFull = null;
                        i = 0;
                        z2 = false;
                        kq7 messagesController32 = at7Var.getMessagesController();
                        messagesController32.getClass();
                        an.h3(new una(messagesController32, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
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
                                    TLdeserialize = TLRPC.UserFull.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    try {
                                        try {
                                            TLdeserialize.pinned_msg_id = queryFinalized.intValue(1);
                                            byteBufferValue.reuse();
                                            queryFinalized.dispose();
                                            SQLiteDatabase sQLiteDatabase = at7Var.getMessagesStorage().b;
                                            Locale locale = Locale.US;
                                            int i15 = 0;
                                            queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + user2.id + " ORDER BY mid DESC", new Object[0]);
                                            while (queryFinalized2.next()) {
                                                int intValue = queryFinalized2.intValue(i15);
                                                arrayList6.add(Integer.valueOf(intValue));
                                                hashMap3.put(Integer.valueOf(intValue), null);
                                                i15 = 0;
                                            }
                                            queryFinalized2.dispose();
                                            queryFinalized = at7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + user2.id, new Object[0]);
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
                                                    userFull = TLdeserialize;
                                                    z = true;
                                                    z2 = false;
                                                    sQLiteCursor = queryFinalized;
                                                    at7Var.p(e, z);
                                                    kq7 messagesController22 = at7Var.getMessagesController();
                                                    messagesController22.getClass();
                                                    an.h3(new una(messagesController22, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    i = i2;
                                                    userFull = TLdeserialize;
                                                    z2 = false;
                                                    sQLiteCursor = queryFinalized;
                                                    kq7 messagesController322 = at7Var.getMessagesController();
                                                    messagesController322.getClass();
                                                    an.h3(new una(messagesController322, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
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
                                                    userFull = TLdeserialize;
                                                    z2 = z3;
                                                    sQLiteCursor = null;
                                                    z = true;
                                                    at7Var.p(e, z);
                                                    kq7 messagesController222 = at7Var.getMessagesController();
                                                    messagesController222.getClass();
                                                    an.h3(new una(messagesController222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    i = i2;
                                                    userFull = TLdeserialize;
                                                    z2 = z3;
                                                    sQLiteCursor = null;
                                                    kq7 messagesController3222 = at7Var.getMessagesController();
                                                    messagesController3222.getClass();
                                                    an.h3(new una(messagesController3222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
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
                                                            ArrayList T0 = at7Var.getMediaDataController().T0(user2.id, 0L, arrayList6, true);
                                                            if (T0 != null) {
                                                                int size3 = T0.size();
                                                                for (int i16 = 0; i16 < size3; i16++) {
                                                                    vh7 vh7Var = (vh7) T0.get(i16);
                                                                    hashMap3.put(Integer.valueOf(vh7Var.i1()), vh7Var);
                                                                }
                                                            }
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            arrayList6 = arrayList6;
                                                            z2 = z4;
                                                            i = i2;
                                                            userFull = TLdeserialize;
                                                            sQLiteCursor = null;
                                                            z = true;
                                                            at7Var.p(e, z);
                                                            kq7 messagesController2222 = at7Var.getMessagesController();
                                                            messagesController2222.getClass();
                                                            an.h3(new una(messagesController2222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                                                            if (sQLiteCursor != null) {
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            arrayList6 = arrayList6;
                                                            z2 = z4;
                                                            i = i2;
                                                            userFull = TLdeserialize;
                                                            sQLiteCursor = null;
                                                            kq7 messagesController32222 = at7Var.getMessagesController();
                                                            messagesController32222.getClass();
                                                            an.h3(new una(messagesController32222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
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
                                                at7Var.S(TextUtils.join(",", arrayList), arrayList7);
                                                an.h3(new k71(at7Var, arrayList7, (byte) 20));
                                            }
                                            arrayList2 = new ArrayList();
                                            if (TLdeserialize != null && (peerSettings = TLdeserialize.settings) != null) {
                                                j2 = peerSettings.bot_inviter_id;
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
                                                at7Var.n0(arrayList2, arrayList8, false);
                                                if (!arrayList8.isEmpty()) {
                                                    an.h3(new k71(at7Var, arrayList8, (byte) 21));
                                                }
                                            }
                                            kq7 messagesController4 = at7Var.getMessagesController();
                                            messagesController4.getClass();
                                            an.h3(new una(messagesController4, user2, i14, z12, TLdeserialize, arrayList6, hashMap3, i2, z4));
                                            return;
                                        } catch (Exception e8) {
                                            e = e8;
                                            userFull = TLdeserialize;
                                            z = true;
                                            i = 0;
                                            z2 = false;
                                            sQLiteCursor = queryFinalized;
                                            at7Var.p(e, z);
                                            kq7 messagesController22222 = at7Var.getMessagesController();
                                            messagesController22222.getClass();
                                            an.h3(new una(messagesController22222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        userFull = TLdeserialize;
                                        i = 0;
                                        z2 = false;
                                        sQLiteCursor = queryFinalized;
                                        kq7 messagesController322222 = at7Var.getMessagesController();
                                        messagesController322222.getClass();
                                        an.h3(new una(messagesController322222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                                        if (sQLiteCursor != null) {
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Exception e9) {
                                e = e9;
                                sQLiteCursor = queryFinalized;
                                z = true;
                                userFull = null;
                                i = 0;
                                z2 = false;
                                at7Var.p(e, z);
                                kq7 messagesController222222 = at7Var.getMessagesController();
                                messagesController222222.getClass();
                                an.h3(new una(messagesController222222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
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
                            j2 = peerSettings.bot_inviter_id;
                            if (j2 != j) {
                            }
                            j3 = TLdeserialize.settings.bot_owner_id;
                            if (j3 != j) {
                                arrayList2.add(Long.valueOf(TLdeserialize.settings.bot_owner_id));
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                        }
                        kq7 messagesController42 = at7Var.getMessagesController();
                        messagesController42.getClass();
                        an.h3(new una(messagesController42, user2, i14, z12, TLdeserialize, arrayList6, hashMap3, i2, z4));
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
                    userFull = TLdeserialize;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    at7Var.p(e, z);
                    kq7 messagesController2222222 = at7Var.getMessagesController();
                    messagesController2222222.getClass();
                    an.h3(new una(messagesController2222222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                    if (sQLiteCursor != null) {
                    }
                } catch (Throwable th11) {
                    th = th11;
                    i = i2;
                    z2 = z3;
                    userFull = TLdeserialize;
                    sQLiteCursor = queryFinalized;
                    kq7 messagesController3222222 = at7Var.getMessagesController();
                    messagesController3222222.getClass();
                    an.h3(new una(messagesController3222222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                TLdeserialize = null;
                queryFinalized.dispose();
                SQLiteDatabase sQLiteDatabase2 = at7Var.getMessagesStorage().b;
                Locale locale2 = Locale.US;
                int i152 = 0;
                queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + user2.id + " ORDER BY mid DESC", new Object[0]);
                while (queryFinalized2.next()) {
                }
                queryFinalized2.dispose();
                queryFinalized = at7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + user2.id, new Object[0]);
                if (queryFinalized.next()) {
                }
                break;
            case 10:
                p6b p6bVar = (p6b) this.d;
                boolean z13 = this.b;
                int i17 = this.c;
                wf2 wf2Var = (wf2) this.e;
                if (z13 && p6bVar.U == null && p6bVar.V == null && p6bVar.T == null) {
                    p6bVar.N = (byte) 2;
                    p6bVar.Z0 = true;
                }
                p6bVar.X0 = false;
                if (!p6bVar.a1 && p6bVar.Y0) {
                    p6bVar.y(true);
                    return;
                }
                p6bVar.W0 = p6bVar.k1[0];
                cx3.q(i17).v(wf2Var);
                p6bVar.E();
                p6bVar.t();
                return;
            default:
                ((VoIPService) this.d).lambda$startConferenceGroupCall$58((String) this.e, this.c, this.b);
                return;
        }
    }

    public /* synthetic */ fv1(gv1 gv1Var, boolean z, ArrayList arrayList, int i) {
        this.a = (byte) 0;
        this.d = gv1Var;
        this.b = z;
        this.e = arrayList;
        this.c = i;
    }

    public /* synthetic */ fv1(p6b p6bVar, boolean z, int i, wf2 wf2Var) {
        this.a = (byte) 10;
        this.d = p6bVar;
        this.b = z;
        this.c = i;
        this.e = wf2Var;
    }

    public /* synthetic */ fv1(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
        this.b = z;
    }

    public /* synthetic */ fv1(Object obj, Object obj2, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.b = z;
    }

    public /* synthetic */ fv1(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }
}
