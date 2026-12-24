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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
import org.telegram.tlgen.TLMethod_messages_unpinAllMessages;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mv1(x57 x57Var, int i, boolean z, kyc kycVar) {
        this.a = (byte) 8;
        this.d = x57Var;
        this.c = i;
        this.b = z;
        this.e = kycVar;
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
                nv1 nv1Var = (nv1) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                int i3 = this.c;
                yx1 yx1Var = nv1Var.b;
                if (!z5) {
                    if (yx1Var.B4) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            yx1Var.getMessagesController().Q3(yx1Var.e, yx1Var.f, ((Integer) arrayList3.get(i4)).intValue(), true, false, false);
                        }
                    } else {
                        pq7 messagesController = yx1Var.getMessagesController();
                        TLRPC.Chat chat = yx1Var.e;
                        TLRPC.User user = yx1Var.f;
                        messagesController.getClass();
                        if (chat != null || user != null) {
                            TLMethod_messages_unpinAllMessages tLMethod_messages_unpinAllMessages = new TLMethod_messages_unpinAllMessages();
                            tLMethod_messages_unpinAllMessages.peer = messagesController.m1(chat != null ? -chat.id : user.id);
                            messagesController.getConnectionsManager().sendRequest(tLMethod_messages_unpinAllMessages, new zi5(messagesController, chat, user, (byte) 24));
                        }
                    }
                }
                if (i3 == yx1Var.V3) {
                    yx1Var.T3 = null;
                    return;
                }
                return;
            case 1:
                ((a52) this.d).d0((EditTextBoldCursor) this.e, this.b, this.c - 1);
                return;
            case 2:
                ((ConnectionsManager) this.d).lambda$cancelRequest$10((Runnable) this.e, this.c, this.b);
                return;
            case 3:
                yq3 yq3Var = (yq3) this.d;
                int i5 = this.c;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = (TLMethod_messages_searchGlobal) this.e;
                boolean z6 = this.b;
                if (i5 == yq3Var.j0 && TextUtils.equals(tLMethod_messages_searchGlobal.q, yq3Var.k0)) {
                    ConnectionsManager.getInstance(yq3Var.T).sendRequest(tLMethod_messages_searchGlobal, new sq3(yq3Var, i5, tLMethod_messages_searchGlobal, z6, (byte) 0));
                    return;
                }
                return;
            case 4:
                ar3 ar3Var = (ar3) this.d;
                int i6 = this.c;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = (TLMethod_messages_searchGlobal) this.e;
                boolean z7 = this.b;
                if (i6 == ar3Var.g0 && TextUtils.equals(tLMethod_messages_searchGlobal2.q, ar3Var.h0)) {
                    ConnectionsManager.getInstance(ar3Var.T).sendRequest(tLMethod_messages_searchGlobal2, new sq3(ar3Var, i6, tLMethod_messages_searchGlobal2, z7, (byte) 1));
                    return;
                }
                return;
            case 5:
                yl5 yl5Var = (yl5) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i7 = this.c;
                boolean z8 = this.b;
                boolean z9 = tLObject instanceof TL_phone.exportedGroupCallInvite;
                String[] strArr = yl5Var.H4;
                if (z9) {
                    strArr[i7] = ((TL_phone.exportedGroupCallInvite) tLObject).link;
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
                if (z8 || !yl5Var.C0() || yl5Var.S2.b.join_muted) {
                    c = 0;
                } else {
                    c = 0;
                    strArr[0] = null;
                }
                if (strArr[c] != null || strArr[1] != null || !hh2.t0(yl5Var.R2)) {
                    yl5Var.k1(strArr[0], strArr[1], false, z8);
                    return;
                }
                yl5Var.k1(null, pq7.v1(yl5Var.m1.a).S2 + "/" + hh2.K(yl5Var.R2, false), true, z8);
                return;
            case 6:
                gz5 gz5Var = (gz5) this.d;
                int i9 = this.c;
                String str2 = (String) this.e;
                boolean z10 = this.b;
                gz5Var.getClass();
                cn.g3(new fz5(i9, str2, z10));
                gz5Var.b.u.remove(str2);
                return;
            case 7:
                xo6 xo6Var = (xo6) this.d;
                Vector vector = (Vector) this.e;
                boolean z11 = this.b;
                int i10 = this.c;
                HashMap hashMap = xo6Var.N;
                ArrayList arrayList4 = xo6Var.J;
                HashMap hashMap2 = xo6Var.M;
                xo6Var.I = false;
                ArrayList arrayList5 = xo6Var.L;
                int size = arrayList5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((uo6) arrayList5.get(i11)).k = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                int size2 = vector.objects.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) vector.objects.get(i12);
                    if (g41.a) {
                        dg9.s(tL_langPackLanguage.name, new StringBuilder("loaded lang "));
                    }
                    uo6 uo6Var = new uo6();
                    uo6Var.b = tL_langPackLanguage.name;
                    uo6Var.a = tL_langPackLanguage.native_name;
                    uo6Var.c = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    String str3 = tL_langPackLanguage.base_lang_code;
                    if (str3 != null) {
                        uo6Var.e = str3.replace('-', '_').toLowerCase();
                    } else {
                        uo6Var.e = "";
                    }
                    uo6Var.f = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    uo6Var.g = tL_langPackLanguage.rtl;
                    uo6Var.d = "remote";
                    uo6Var.k = i12;
                    uo6 F0 = xo6Var.F0(uo6Var.b());
                    if (F0 == null) {
                        arrayList4.add(uo6Var);
                        hashMap.put(uo6Var.b(), uo6Var);
                    } else {
                        F0.b = uo6Var.b;
                        F0.a = uo6Var.a;
                        F0.e = uo6Var.e;
                        F0.f = uo6Var.f;
                        F0.d = uo6Var.d;
                        F0.k = uo6Var.k;
                        uo6Var = F0;
                    }
                    if (!hashMap2.containsKey(uo6Var.b())) {
                        arrayList5.add(uo6Var);
                        hashMap2.put(uo6Var.b(), uo6Var);
                    }
                }
                int i13 = 0;
                while (i13 < arrayList5.size()) {
                    uo6 uo6Var2 = (uo6) arrayList5.get(i13);
                    if (uo6Var2.k == Integer.MAX_VALUE && uo6Var2 != xo6Var.B) {
                        if (g41.a) {
                            tk4.b("remove lang " + uo6Var2.b());
                        }
                        arrayList5.remove(i13);
                        hashMap2.remove(uo6Var2.b());
                        arrayList4.remove(uo6Var2);
                        hashMap.remove(uo6Var2.b());
                        i13--;
                    }
                    i13++;
                }
                xo6Var.a1();
                j38.e().k(j38.H4, new Object[0]);
                if (z11) {
                    xo6Var.d(xo6Var.B, true, false, i10);
                    return;
                }
                return;
            case 8:
                ((x57) this.d).e1(this.c, false, this.b, false, (kyc) this.e);
                return;
            case 9:
                et7 et7Var = (et7) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                boolean z12 = this.b;
                int i14 = this.c;
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList6 = new ArrayList();
                try {
                    queryFinalized = et7Var.b.queryFinalized("SELECT info, pinned FROM user_settings WHERE uid = " + user2.id, new Object[0]);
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
                                et7Var.p(e, z);
                                pq7 messagesController2 = et7Var.getMessagesController();
                                messagesController2.getClass();
                                cn.g3(new coa(messagesController2, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                                if (sQLiteCursor != null) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                pq7 messagesController3 = et7Var.getMessagesController();
                                messagesController3.getClass();
                                cn.g3(new coa(messagesController3, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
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
                        pq7 messagesController32 = et7Var.getMessagesController();
                        messagesController32.getClass();
                        cn.g3(new coa(messagesController32, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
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
                                            SQLiteDatabase sQLiteDatabase = et7Var.getMessagesStorage().b;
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
                                            queryFinalized = et7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + user2.id, new Object[0]);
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
                                                    et7Var.p(e, z);
                                                    pq7 messagesController22 = et7Var.getMessagesController();
                                                    messagesController22.getClass();
                                                    cn.g3(new coa(messagesController22, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    i = i2;
                                                    userFull = TLdeserialize;
                                                    z2 = false;
                                                    sQLiteCursor = queryFinalized;
                                                    pq7 messagesController322 = et7Var.getMessagesController();
                                                    messagesController322.getClass();
                                                    cn.g3(new coa(messagesController322, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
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
                                                    et7Var.p(e, z);
                                                    pq7 messagesController222 = et7Var.getMessagesController();
                                                    messagesController222.getClass();
                                                    cn.g3(new coa(messagesController222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    i = i2;
                                                    userFull = TLdeserialize;
                                                    z2 = z3;
                                                    sQLiteCursor = null;
                                                    pq7 messagesController3222 = et7Var.getMessagesController();
                                                    messagesController3222.getClass();
                                                    cn.g3(new coa(messagesController3222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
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
                                                            ArrayList T0 = et7Var.getMediaDataController().T0(user2.id, 0L, arrayList6, true);
                                                            if (T0 != null) {
                                                                int size3 = T0.size();
                                                                for (int i16 = 0; i16 < size3; i16++) {
                                                                    fi7 fi7Var = (fi7) T0.get(i16);
                                                                    hashMap3.put(Integer.valueOf(fi7Var.i1()), fi7Var);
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
                                                            et7Var.p(e, z);
                                                            pq7 messagesController2222 = et7Var.getMessagesController();
                                                            messagesController2222.getClass();
                                                            cn.g3(new coa(messagesController2222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                                                            if (sQLiteCursor != null) {
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            arrayList6 = arrayList6;
                                                            z2 = z4;
                                                            i = i2;
                                                            userFull = TLdeserialize;
                                                            sQLiteCursor = null;
                                                            pq7 messagesController32222 = et7Var.getMessagesController();
                                                            messagesController32222.getClass();
                                                            cn.g3(new coa(messagesController32222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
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
                                                et7Var.R(TextUtils.join(",", arrayList), arrayList7);
                                                cn.g3(new q71(et7Var, arrayList7, (byte) 20));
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
                                                et7Var.m0(arrayList2, arrayList8, false);
                                                if (!arrayList8.isEmpty()) {
                                                    cn.g3(new q71(et7Var, arrayList8, (byte) 21));
                                                }
                                            }
                                            pq7 messagesController4 = et7Var.getMessagesController();
                                            messagesController4.getClass();
                                            cn.g3(new coa(messagesController4, user2, i14, z12, TLdeserialize, arrayList6, hashMap3, i2, z4));
                                            return;
                                        } catch (Exception e8) {
                                            e = e8;
                                            userFull = TLdeserialize;
                                            z = true;
                                            i = 0;
                                            z2 = false;
                                            sQLiteCursor = queryFinalized;
                                            et7Var.p(e, z);
                                            pq7 messagesController22222 = et7Var.getMessagesController();
                                            messagesController22222.getClass();
                                            cn.g3(new coa(messagesController22222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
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
                                        pq7 messagesController322222 = et7Var.getMessagesController();
                                        messagesController322222.getClass();
                                        cn.g3(new coa(messagesController322222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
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
                                et7Var.p(e, z);
                                pq7 messagesController222222 = et7Var.getMessagesController();
                                messagesController222222.getClass();
                                cn.g3(new coa(messagesController222222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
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
                        pq7 messagesController42 = et7Var.getMessagesController();
                        messagesController42.getClass();
                        cn.g3(new coa(messagesController42, user2, i14, z12, TLdeserialize, arrayList6, hashMap3, i2, z4));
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
                    et7Var.p(e, z);
                    pq7 messagesController2222222 = et7Var.getMessagesController();
                    messagesController2222222.getClass();
                    cn.g3(new coa(messagesController2222222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                    if (sQLiteCursor != null) {
                    }
                } catch (Throwable th11) {
                    th = th11;
                    i = i2;
                    z2 = z3;
                    userFull = TLdeserialize;
                    sQLiteCursor = queryFinalized;
                    pq7 messagesController3222222 = et7Var.getMessagesController();
                    messagesController3222222.getClass();
                    cn.g3(new coa(messagesController3222222, user2, i14, z12, userFull, arrayList6, hashMap3, i, z2));
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                TLdeserialize = null;
                queryFinalized.dispose();
                SQLiteDatabase sQLiteDatabase2 = et7Var.getMessagesStorage().b;
                Locale locale2 = Locale.US;
                int i152 = 0;
                queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + user2.id + " ORDER BY mid DESC", new Object[0]);
                while (queryFinalized2.next()) {
                }
                queryFinalized2.dispose();
                queryFinalized = et7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + user2.id, new Object[0]);
                if (queryFinalized.next()) {
                }
                break;
            case 10:
                w6b w6bVar = (w6b) this.d;
                boolean z13 = this.b;
                int i17 = this.c;
                eg2 eg2Var = (eg2) this.e;
                if (z13 && w6bVar.U == null && w6bVar.V == null && w6bVar.T == null) {
                    w6bVar.N = (byte) 2;
                    w6bVar.Z0 = true;
                }
                w6bVar.X0 = false;
                if (!w6bVar.a1 && w6bVar.Y0) {
                    w6bVar.y(true);
                    return;
                }
                w6bVar.W0 = w6bVar.k1[0];
                ix3.q(i17).v(eg2Var);
                w6bVar.E();
                w6bVar.t();
                return;
            default:
                ((VoIPService) this.d).lambda$startConferenceGroupCall$58((String) this.e, this.c, this.b);
                return;
        }
    }

    public /* synthetic */ mv1(nv1 nv1Var, boolean z, ArrayList arrayList, int i) {
        this.a = (byte) 0;
        this.d = nv1Var;
        this.b = z;
        this.e = arrayList;
        this.c = i;
    }

    public /* synthetic */ mv1(w6b w6bVar, boolean z, int i, eg2 eg2Var) {
        this.a = (byte) 10;
        this.d = w6bVar;
        this.b = z;
        this.c = i;
        this.e = eg2Var;
    }

    public /* synthetic */ mv1(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
        this.b = z;
    }

    public /* synthetic */ mv1(Object obj, Object obj2, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.b = z;
    }

    public /* synthetic */ mv1(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }
}
