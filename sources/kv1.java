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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kv1(i57 i57Var, int i, boolean z, cxc cxcVar) {
        this.a = (byte) 8;
        this.d = i57Var;
        this.c = i;
        this.b = z;
        this.e = cxcVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:23|(4:24|25|26|27)|(18:(3:158|159|(30:161|163|164|165|30|31|32|33|(3:36|37|34)|55|56|57|58|(5:60|62|63|(1:65)(1:141)|66)(1:147)|67|68|(3:123|124|(1:130))|70|71|(5:73|74|75|76|(3:78|(1:80)|81))|90|(1:121)(2:94|(1:96))|97|(1:99)|100|(4:104|(1:106)|107|(1:111))|112|(2:114|(1:116))|119|120))|67|68|(0)|70|71|(0)|90|(1:92)|121|97|(0)|100|(5:102|104|(0)|107|(2:109|111))|112|(0)|119|120)|29|30|31|32|33|(1:34)|55|56|57|58|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0296, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x028d, code lost:
    
        r16 = 0;
        r17 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0293, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x029c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x029d, code lost:
    
        r5 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0298, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0299, code lost:
    
        r5 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0221 A[Catch: all -> 0x0278, Exception -> 0x027b, TryCatch #11 {Exception -> 0x027b, blocks: (B:71:0x018b, B:73:0x0191, B:78:0x01a5, B:80:0x01ac, B:90:0x01d3, B:92:0x01da, B:94:0x01e0, B:96:0x01e8, B:97:0x01f2, B:99:0x01f8, B:100:0x0210, B:102:0x0217, B:104:0x021b, B:106:0x0221, B:107:0x0228, B:109:0x0230, B:111:0x023a, B:112:0x0245, B:114:0x024b, B:116:0x0259), top: B:70:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x024b A[Catch: all -> 0x0278, Exception -> 0x027b, TryCatch #11 {Exception -> 0x027b, blocks: (B:71:0x018b, B:73:0x0191, B:78:0x01a5, B:80:0x01ac, B:90:0x01d3, B:92:0x01da, B:94:0x01e0, B:96:0x01e8, B:97:0x01f2, B:99:0x01f8, B:100:0x0210, B:102:0x0217, B:104:0x021b, B:106:0x0221, B:107:0x0228, B:109:0x0230, B:111:0x023a, B:112:0x0245, B:114:0x024b, B:116:0x0259), top: B:70:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012b A[Catch: Exception -> 0x014b, all -> 0x0298, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x014b, blocks: (B:37:0x00f4, B:60:0x012b), top: B:36:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0191 A[Catch: all -> 0x0278, Exception -> 0x027b, TRY_LEAVE, TryCatch #11 {Exception -> 0x027b, blocks: (B:71:0x018b, B:73:0x0191, B:78:0x01a5, B:80:0x01ac, B:90:0x01d3, B:92:0x01da, B:94:0x01e0, B:96:0x01e8, B:97:0x01f2, B:99:0x01f8, B:100:0x0210, B:102:0x0217, B:104:0x021b, B:106:0x0221, B:107:0x0228, B:109:0x0230, B:111:0x023a, B:112:0x0245, B:114:0x024b, B:116:0x0259), top: B:70:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f8 A[Catch: all -> 0x0278, Exception -> 0x027b, TryCatch #11 {Exception -> 0x027b, blocks: (B:71:0x018b, B:73:0x0191, B:78:0x01a5, B:80:0x01ac, B:90:0x01d3, B:92:0x01da, B:94:0x01e0, B:96:0x01e8, B:97:0x01f2, B:99:0x01f8, B:100:0x0210, B:102:0x0217, B:104:0x021b, B:106:0x0221, B:107:0x0228, B:109:0x0230, B:111:0x023a, B:112:0x0245, B:114:0x024b, B:116:0x0259), top: B:70:0x018b }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        TLRPC.UserFull userFull;
        int i;
        boolean z;
        boolean z2;
        SQLiteCursor queryFinalized;
        boolean z3;
        int i2;
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        TLRPC.PeerSettings peerSettings;
        long j2;
        long j3;
        SQLiteCursor sQLiteCursor = null;
        switch (this.a) {
            case 0:
                lv1 lv1Var = (lv1) this.d;
                boolean z4 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                int i3 = this.c;
                wx1 wx1Var = lv1Var.b;
                if (!z4) {
                    if (wx1Var.B4) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            wx1Var.getMessagesController().R3(wx1Var.e, wx1Var.f, ((Integer) arrayList3.get(i4)).intValue(), true, false, false);
                        }
                    } else {
                        cq7 messagesController = wx1Var.getMessagesController();
                        TLRPC.Chat chat = wx1Var.e;
                        TLRPC.User user = wx1Var.f;
                        messagesController.getClass();
                        if (chat != null || user != null) {
                            TLMethod_messages_unpinAllMessages tLMethod_messages_unpinAllMessages = new TLMethod_messages_unpinAllMessages();
                            tLMethod_messages_unpinAllMessages.peer = messagesController.n1(chat != null ? -chat.id : user.id);
                            messagesController.getConnectionsManager().sendRequest(tLMethod_messages_unpinAllMessages, new vi5(messagesController, chat, user, (byte) 21));
                        }
                    }
                }
                if (i3 == wx1Var.V3) {
                    wx1Var.T3 = null;
                    return;
                }
                return;
            case 1:
                ((y42) this.d).d0((EditTextBoldCursor) this.e, this.b, this.c - 1);
                return;
            case 2:
                ((ConnectionsManager) this.d).lambda$cancelRequest$10((Runnable) this.e, this.c, this.b);
                return;
            case 3:
                wq3 wq3Var = (wq3) this.d;
                int i5 = this.c;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = (TLMethod_messages_searchGlobal) this.e;
                boolean z5 = this.b;
                if (i5 == wq3Var.j0 && TextUtils.equals(tLMethod_messages_searchGlobal.q, wq3Var.k0)) {
                    ConnectionsManager.getInstance(wq3Var.T).sendRequest(tLMethod_messages_searchGlobal, new qq3(wq3Var, i5, tLMethod_messages_searchGlobal, z5, (byte) 0));
                    return;
                }
                return;
            case 4:
                yq3 yq3Var = (yq3) this.d;
                int i6 = this.c;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = (TLMethod_messages_searchGlobal) this.e;
                boolean z6 = this.b;
                if (i6 == yq3Var.g0 && TextUtils.equals(tLMethod_messages_searchGlobal2.q, yq3Var.h0)) {
                    ConnectionsManager.getInstance(yq3Var.T).sendRequest(tLMethod_messages_searchGlobal2, new qq3(yq3Var, i6, tLMethod_messages_searchGlobal2, z6, (byte) 1));
                    return;
                }
                return;
            case 5:
                ul5 ul5Var = (ul5) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i7 = this.c;
                boolean z7 = this.b;
                boolean z8 = tLObject instanceof TL_phone.exportedGroupCallInvite;
                String[] strArr = ul5Var.H4;
                if (z8) {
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
                if (z7 || !ul5Var.C0() || ul5Var.S2.b.join_muted) {
                    c = 0;
                } else {
                    c = 0;
                    strArr[0] = null;
                }
                if (strArr[c] != null || strArr[1] != null || !fh2.t0(ul5Var.R2)) {
                    ul5Var.k1(strArr[0], strArr[1], false, z7);
                    return;
                }
                ul5Var.k1(null, cq7.w1(ul5Var.m1.a).S2 + "/" + fh2.K(ul5Var.R2, false), true, z7);
                return;
            case 6:
                cz5 cz5Var = (cz5) this.d;
                int i9 = this.c;
                String str2 = (String) this.e;
                boolean z9 = this.b;
                cz5Var.getClass();
                cn.g3(new bz5(i9, str2, z9));
                cz5Var.b.u.remove(str2);
                return;
            case 7:
                uo6 uo6Var = (uo6) this.d;
                Vector vector = (Vector) this.e;
                boolean z10 = this.b;
                int i10 = this.c;
                HashMap hashMap = uo6Var.N;
                ArrayList arrayList4 = uo6Var.J;
                HashMap hashMap2 = uo6Var.M;
                uo6Var.I = false;
                ArrayList arrayList5 = uo6Var.L;
                int size = arrayList5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((ro6) arrayList5.get(i11)).k = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                int size2 = vector.objects.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) vector.objects.get(i12);
                    if (e41.a) {
                        hd9.r(tL_langPackLanguage.name, new StringBuilder("loaded lang "));
                    }
                    ro6 ro6Var = new ro6();
                    ro6Var.b = tL_langPackLanguage.name;
                    ro6Var.a = tL_langPackLanguage.native_name;
                    ro6Var.c = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    String str3 = tL_langPackLanguage.base_lang_code;
                    if (str3 != null) {
                        ro6Var.e = str3.replace('-', '_').toLowerCase();
                    } else {
                        ro6Var.e = "";
                    }
                    ro6Var.f = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    ro6Var.g = tL_langPackLanguage.rtl;
                    ro6Var.d = "remote";
                    ro6Var.k = i12;
                    ro6 F0 = uo6Var.F0(ro6Var.b());
                    if (F0 == null) {
                        arrayList4.add(ro6Var);
                        hashMap.put(ro6Var.b(), ro6Var);
                    } else {
                        F0.b = ro6Var.b;
                        F0.a = ro6Var.a;
                        F0.e = ro6Var.e;
                        F0.f = ro6Var.f;
                        F0.d = ro6Var.d;
                        F0.k = ro6Var.k;
                        ro6Var = F0;
                    }
                    if (!hashMap2.containsKey(ro6Var.b())) {
                        arrayList5.add(ro6Var);
                        hashMap2.put(ro6Var.b(), ro6Var);
                    }
                }
                int i13 = 0;
                while (i13 < arrayList5.size()) {
                    ro6 ro6Var2 = (ro6) arrayList5.get(i13);
                    if (ro6Var2.k == Integer.MAX_VALUE && ro6Var2 != uo6Var.B) {
                        if (e41.a) {
                            rk4.b("remove lang " + ro6Var2.b());
                        }
                        arrayList5.remove(i13);
                        hashMap2.remove(ro6Var2.b());
                        arrayList4.remove(ro6Var2);
                        hashMap.remove(ro6Var2.b());
                        i13--;
                    }
                    i13++;
                }
                uo6Var.a1();
                v28.e().k(v28.H4, new Object[0]);
                if (z10) {
                    uo6Var.d(uo6Var.B, true, false, i10);
                    return;
                }
                return;
            case 8:
                ((i57) this.d).e1(this.c, false, this.b, false, (cxc) this.e);
                return;
            case 9:
                qs7 qs7Var = (qs7) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                boolean z11 = this.b;
                int i14 = this.c;
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList6 = new ArrayList();
                try {
                    queryFinalized = qs7Var.b.queryFinalized("SELECT info, pinned FROM user_settings WHERE uid = " + user2.id, new Object[0]);
                    try {
                        try {
                        } catch (Exception e) {
                            e = e;
                            userFull = null;
                            i = 0;
                            z = false;
                        }
                    } catch (Throwable th) {
                        th = th;
                        userFull = null;
                        i = 0;
                        z = false;
                    }
                } catch (Exception e2) {
                    e = e2;
                    userFull = null;
                    break;
                } catch (Throwable th2) {
                    th = th2;
                    userFull = null;
                }
                try {
                    try {
                        if (queryFinalized.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    TLRPC.UserFull TLdeserialize = TLRPC.UserFull.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    try {
                                        TLdeserialize.pinned_msg_id = queryFinalized.intValue(1);
                                        byteBufferValue.reuse();
                                        userFull = TLdeserialize;
                                        queryFinalized.dispose();
                                        SQLiteDatabase sQLiteDatabase = qs7Var.getMessagesStorage().b;
                                        Locale locale = Locale.US;
                                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + user2.id + " ORDER BY mid DESC", new Object[0]);
                                        while (queryFinalized.next()) {
                                            try {
                                                int intValue = queryFinalized.intValue(0);
                                                arrayList6.add(Integer.valueOf(intValue));
                                                hashMap3.put(Integer.valueOf(intValue), null);
                                            } catch (Exception e3) {
                                                e = e3;
                                                sQLiteCursor = queryFinalized;
                                                i = 0;
                                                z = false;
                                                z2 = true;
                                                try {
                                                    qs7Var.p(e, z2);
                                                    cq7 messagesController2 = qs7Var.getMessagesController();
                                                    messagesController2.getClass();
                                                    cn.g3(new cna(messagesController2, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                    if (sQLiteCursor == null) {
                                                        sQLiteCursor.dispose();
                                                        return;
                                                    }
                                                    return;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    cq7 messagesController3 = qs7Var.getMessagesController();
                                                    messagesController3.getClass();
                                                    cn.g3(new cna(messagesController3, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                    }
                                                    throw th;
                                                }
                                            }
                                        }
                                        queryFinalized.dispose();
                                        queryFinalized = qs7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + user2.id, new Object[0]);
                                        if (queryFinalized.next()) {
                                            z3 = false;
                                            i2 = 0;
                                        } else {
                                            int intValue2 = queryFinalized.intValue(0);
                                            try {
                                                i2 = intValue2;
                                                z3 = queryFinalized.intValue(1) != 0;
                                            } catch (Exception e4) {
                                                e = e4;
                                                sQLiteCursor = queryFinalized;
                                                i = intValue2;
                                                z = false;
                                                z2 = true;
                                                qs7Var.p(e, z2);
                                                cq7 messagesController22 = qs7Var.getMessagesController();
                                                messagesController22.getClass();
                                                cn.g3(new cna(messagesController22, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor == null) {
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                sQLiteCursor = queryFinalized;
                                                i = intValue2;
                                                z = false;
                                                cq7 messagesController32 = qs7Var.getMessagesController();
                                                messagesController32.getClass();
                                                cn.g3(new cna(messagesController32, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                        queryFinalized.dispose();
                                        if (userFull != null) {
                                            try {
                                                try {
                                                    if (userFull.pinned_msg_id != 0 && (arrayList6.isEmpty() || userFull.pinned_msg_id > ((Integer) arrayList6.get(0)).intValue())) {
                                                        arrayList6.clear();
                                                        arrayList6.add(Integer.valueOf(userFull.pinned_msg_id));
                                                        hashMap3.put(Integer.valueOf(userFull.pinned_msg_id), null);
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    z = z3;
                                                    i = i2;
                                                    cq7 messagesController322 = qs7Var.getMessagesController();
                                                    messagesController322.getClass();
                                                    cn.g3(new cna(messagesController322, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    throw th;
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                z = z3;
                                                i = i2;
                                                z2 = true;
                                                qs7Var.p(e, z2);
                                                cq7 messagesController222 = qs7Var.getMessagesController();
                                                messagesController222.getClass();
                                                cn.g3(new cna(messagesController222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor == null) {
                                                }
                                            }
                                        }
                                        if (!arrayList6.isEmpty()) {
                                            try {
                                                ArrayList T0 = qs7Var.getMediaDataController().T0(user2.id, 0L, arrayList6, true);
                                                if (T0 != null) {
                                                    int size3 = T0.size();
                                                    for (int i15 = 0; i15 < size3; i15++) {
                                                        qh7 qh7Var = (qh7) T0.get(i15);
                                                        hashMap3.put(Integer.valueOf(qh7Var.i1()), qh7Var);
                                                    }
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                arrayList6 = arrayList6;
                                                z = z3;
                                                i = i2;
                                                z2 = true;
                                                qs7Var.p(e, z2);
                                                cq7 messagesController2222 = qs7Var.getMessagesController();
                                                messagesController2222.getClass();
                                                cn.g3(new cna(messagesController2222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor == null) {
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                arrayList6 = arrayList6;
                                                z = z3;
                                                i = i2;
                                                cq7 messagesController3222 = qs7Var.getMessagesController();
                                                messagesController3222.getClass();
                                                cn.g3(new cna(messagesController3222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                        arrayList = new ArrayList();
                                        if (userFull != null || (userFull.flags2 & 64) == 0) {
                                            j = 0;
                                        } else {
                                            j = 0;
                                            long j4 = userFull.personal_channel_id;
                                            if (j4 != 0) {
                                                arrayList.add(Long.valueOf(j4));
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            ArrayList arrayList7 = new ArrayList();
                                            qs7Var.R(TextUtils.join(",", arrayList), arrayList7);
                                            cn.g3(new o71(qs7Var, arrayList7, (byte) 20));
                                        }
                                        arrayList2 = new ArrayList();
                                        if (userFull != null && (peerSettings = userFull.settings) != null) {
                                            j2 = peerSettings.bot_inviter_id;
                                            if (j2 != j) {
                                                arrayList2.add(Long.valueOf(j2));
                                            }
                                            j3 = userFull.settings.bot_owner_id;
                                            if (j3 != j && !arrayList2.contains(Long.valueOf(j3))) {
                                                arrayList2.add(Long.valueOf(userFull.settings.bot_owner_id));
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            ArrayList arrayList8 = new ArrayList();
                                            qs7Var.m0(arrayList2, arrayList8, false);
                                            if (!arrayList8.isEmpty()) {
                                                cn.g3(new o71(qs7Var, arrayList8, (byte) 21));
                                            }
                                        }
                                        cq7 messagesController4 = qs7Var.getMessagesController();
                                        messagesController4.getClass();
                                        cn.g3(new cna(messagesController4, user2, i14, z11, userFull, arrayList6, hashMap3, i2, z3));
                                        return;
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLiteCursor = queryFinalized;
                                        userFull = TLdeserialize;
                                        i = 0;
                                        z = false;
                                        z2 = true;
                                        qs7Var.p(e, z2);
                                        cq7 messagesController22222 = qs7Var.getMessagesController();
                                        messagesController22222.getClass();
                                        cn.g3(new cna(messagesController22222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                        if (sQLiteCursor == null) {
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        sQLiteCursor = queryFinalized;
                                        userFull = TLdeserialize;
                                        i = 0;
                                        z = false;
                                        cq7 messagesController32222 = qs7Var.getMessagesController();
                                        messagesController32222.getClass();
                                        cn.g3(new cna(messagesController32222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                        if (sQLiteCursor != null) {
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Exception e8) {
                                e = e8;
                                userFull = null;
                                i = 0;
                                z = false;
                                sQLiteCursor = queryFinalized;
                                z2 = true;
                                qs7Var.p(e, z2);
                                cq7 messagesController222222 = qs7Var.getMessagesController();
                                messagesController222222.getClass();
                                cn.g3(new cna(messagesController222222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                if (sQLiteCursor == null) {
                                }
                            }
                        }
                        if (!arrayList6.isEmpty()) {
                        }
                        arrayList = new ArrayList();
                        if (userFull != null) {
                        }
                        j = 0;
                        if (!arrayList.isEmpty()) {
                        }
                        arrayList2 = new ArrayList();
                        if (userFull != null) {
                            j2 = peerSettings.bot_inviter_id;
                            if (j2 != j) {
                            }
                            j3 = userFull.settings.bot_owner_id;
                            if (j3 != j) {
                                arrayList2.add(Long.valueOf(userFull.settings.bot_owner_id));
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                        }
                        cq7 messagesController42 = qs7Var.getMessagesController();
                        messagesController42.getClass();
                        cn.g3(new cna(messagesController42, user2, i14, z11, userFull, arrayList6, hashMap3, i2, z3));
                        return;
                    } catch (Exception e9) {
                        e = e9;
                    }
                    queryFinalized.dispose();
                    if (userFull != null) {
                    }
                } catch (Exception e10) {
                    e = e10;
                    z = z3;
                    i = i2;
                    sQLiteCursor = queryFinalized;
                    z2 = true;
                    qs7Var.p(e, z2);
                    cq7 messagesController2222222 = qs7Var.getMessagesController();
                    messagesController2222222.getClass();
                    cn.g3(new cna(messagesController2222222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                    if (sQLiteCursor == null) {
                    }
                } catch (Throwable th8) {
                    th = th8;
                    z = z3;
                    i = i2;
                    sQLiteCursor = queryFinalized;
                    cq7 messagesController322222 = qs7Var.getMessagesController();
                    messagesController322222.getClass();
                    cn.g3(new cna(messagesController322222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                userFull = null;
                queryFinalized.dispose();
                SQLiteDatabase sQLiteDatabase2 = qs7Var.getMessagesStorage().b;
                Locale locale2 = Locale.US;
                queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + user2.id + " ORDER BY mid DESC", new Object[0]);
                while (queryFinalized.next()) {
                }
                queryFinalized.dispose();
                queryFinalized = qs7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + user2.id, new Object[0]);
                if (queryFinalized.next()) {
                }
                break;
            case 10:
                x5b x5bVar = (x5b) this.d;
                boolean z12 = this.b;
                int i16 = this.c;
                dg2 dg2Var = (dg2) this.e;
                if (z12 && x5bVar.U == null && x5bVar.V == null && x5bVar.T == null) {
                    x5bVar.N = (byte) 2;
                    x5bVar.Z0 = true;
                }
                x5bVar.X0 = false;
                if (!x5bVar.a1 && x5bVar.Y0) {
                    x5bVar.y(true);
                    return;
                }
                x5bVar.W0 = x5bVar.k1[0];
                gx3.q(i16).v(dg2Var);
                x5bVar.E();
                x5bVar.t();
                return;
            default:
                ((VoIPService) this.d).lambda$startConferenceGroupCall$58((String) this.e, this.c, this.b);
                return;
        }
    }

    public /* synthetic */ kv1(lv1 lv1Var, boolean z, ArrayList arrayList, int i) {
        this.a = (byte) 0;
        this.d = lv1Var;
        this.b = z;
        this.e = arrayList;
        this.c = i;
    }

    public /* synthetic */ kv1(x5b x5bVar, boolean z, int i, dg2 dg2Var) {
        this.a = (byte) 10;
        this.d = x5bVar;
        this.b = z;
        this.c = i;
        this.e = dg2Var;
    }

    public /* synthetic */ kv1(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
        this.b = z;
    }

    public /* synthetic */ kv1(Object obj, Object obj2, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.b = z;
    }

    public /* synthetic */ kv1(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }
}
