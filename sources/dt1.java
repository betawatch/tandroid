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
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dt1(nv6 nv6Var, int i, boolean z, vhc vhcVar) {
        this.a = (byte) 8;
        this.d = nv6Var;
        this.c = i;
        this.b = z;
        this.e = vhcVar;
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
                et1 et1Var = (et1) this.d;
                boolean z4 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                int i3 = this.c;
                ov1 ov1Var = et1Var.b;
                if (!z4) {
                    if (ov1Var.x4) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            ov1Var.getMessagesController().L3(ov1Var.e, ov1Var.f, ((Integer) arrayList3.get(i4)).intValue(), true, false, false);
                        }
                    } else {
                        fg7 messagesController = ov1Var.getMessagesController();
                        TLRPC.Chat chat = ov1Var.e;
                        TLRPC.User user = ov1Var.f;
                        messagesController.getClass();
                        if (chat != null || user != null) {
                            TLRPC.TL_messages_unpinAllMessages tL_messages_unpinAllMessages = new TLRPC.TL_messages_unpinAllMessages();
                            tL_messages_unpinAllMessages.peer = messagesController.j1(chat != null ? -chat.id : user.id);
                            messagesController.getConnectionsManager().sendRequest(tL_messages_unpinAllMessages, new k95(messagesController, chat, user, (byte) 21));
                        }
                    }
                }
                if (i3 == ov1Var.R3) {
                    ov1Var.P3 = null;
                    return;
                }
                return;
            case 1:
                ((j22) this.d).e0((EditTextBoldCursor) this.e, this.b, this.c - 1);
                return;
            case 2:
                ((ConnectionsManager) this.d).lambda$cancelRequest$10((Runnable) this.e, this.c, this.b);
                return;
            case 3:
                ql3 ql3Var = (ql3) this.d;
                int i5 = this.c;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) this.e;
                boolean z5 = this.b;
                if (i5 == ql3Var.g0 && TextUtils.equals(tL_messages_searchGlobal.q, ql3Var.h0)) {
                    ConnectionsManager.getInstance(ql3Var.Q).sendRequest(tL_messages_searchGlobal, new ml3(ql3Var, i5, tL_messages_searchGlobal, z5, (byte) 0));
                    return;
                }
                return;
            case 4:
                sl3 sl3Var = (sl3) this.d;
                int i6 = this.c;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) this.e;
                boolean z6 = this.b;
                if (i6 == sl3Var.d0 && TextUtils.equals(tL_messages_searchGlobal2.q, sl3Var.e0)) {
                    ConnectionsManager.getInstance(sl3Var.Q).sendRequest(tL_messages_searchGlobal2, new ml3(sl3Var, i6, tL_messages_searchGlobal2, z6, (byte) 1));
                    return;
                }
                return;
            case 5:
                jc5 jc5Var = (jc5) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i7 = this.c;
                boolean z7 = this.b;
                boolean z8 = tLObject instanceof TL_phone.exportedGroupCallInvite;
                String[] strArr = jc5Var.E4;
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
                if (z7 || !jc5Var.B0() || jc5Var.P2.b.join_muted) {
                    c = 0;
                } else {
                    c = 0;
                    strArr[0] = null;
                }
                if (strArr[c] != null || strArr[1] != null || !ae2.t0(jc5Var.O2)) {
                    jc5Var.j1(strArr[0], strArr[1], false, z7);
                    return;
                }
                jc5Var.j1(null, fg7.s1(jc5Var.j1.a).N2 + "/" + ae2.K(jc5Var.O2, false), true, z7);
                return;
            case 6:
                rp5 rp5Var = (rp5) this.d;
                int i9 = this.c;
                String str2 = (String) this.e;
                boolean z9 = this.b;
                rp5Var.getClass();
                gl.d3(new qp5(i9, str2, z9));
                rp5Var.b.u.remove(str2);
                return;
            case 7:
                ue6 ue6Var = (ue6) this.d;
                Vector vector = (Vector) this.e;
                boolean z10 = this.b;
                int i10 = this.c;
                HashMap hashMap = ue6Var.N;
                ArrayList arrayList4 = ue6Var.J;
                HashMap hashMap2 = ue6Var.M;
                ue6Var.I = false;
                ArrayList arrayList5 = ue6Var.L;
                int size = arrayList5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((re6) arrayList5.get(i11)).k = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                int size2 = vector.objects.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) vector.objects.get(i12);
                    if (r11.a) {
                        nm9.r(tL_langPackLanguage.name, new StringBuilder("loaded lang "));
                    }
                    re6 re6Var = new re6();
                    re6Var.b = tL_langPackLanguage.name;
                    re6Var.a = tL_langPackLanguage.native_name;
                    re6Var.c = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    String str3 = tL_langPackLanguage.base_lang_code;
                    if (str3 != null) {
                        re6Var.e = str3.replace('-', '_').toLowerCase();
                    } else {
                        re6Var.e = "";
                    }
                    re6Var.f = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    re6Var.g = tL_langPackLanguage.rtl;
                    re6Var.d = "remote";
                    re6Var.k = i12;
                    re6 F0 = ue6Var.F0(re6Var.b());
                    if (F0 == null) {
                        arrayList4.add(re6Var);
                        hashMap.put(re6Var.b(), re6Var);
                    } else {
                        F0.b = re6Var.b;
                        F0.a = re6Var.a;
                        F0.e = re6Var.e;
                        F0.f = re6Var.f;
                        F0.d = re6Var.d;
                        F0.k = re6Var.k;
                        re6Var = F0;
                    }
                    if (!hashMap2.containsKey(re6Var.b())) {
                        arrayList5.add(re6Var);
                        hashMap2.put(re6Var.b(), re6Var);
                    }
                }
                int i13 = 0;
                while (i13 < arrayList5.size()) {
                    re6 re6Var2 = (re6) arrayList5.get(i13);
                    if (re6Var2.k == Integer.MAX_VALUE && re6Var2 != ue6Var.B) {
                        if (r11.a) {
                            zd4.b("remove lang " + re6Var2.b());
                        }
                        arrayList5.remove(i13);
                        hashMap2.remove(re6Var2.b());
                        arrayList4.remove(re6Var2);
                        hashMap.remove(re6Var2.b());
                        i13--;
                    }
                    i13++;
                }
                ue6Var.a1();
                or7.e().k(or7.B4, new Object[0]);
                if (z10) {
                    ue6Var.d(ue6Var.B, true, false, i10);
                    return;
                }
                return;
            case 8:
                ((nv6) this.d).d1(this.c, false, this.b, false, (vhc) this.e);
                return;
            case 9:
                vi7 vi7Var = (vi7) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                boolean z11 = this.b;
                int i14 = this.c;
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList6 = new ArrayList();
                try {
                    queryFinalized = vi7Var.b.queryFinalized("SELECT info, pinned FROM user_settings WHERE uid = " + user2.id, new Object[0]);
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
                                        SQLiteDatabase sQLiteDatabase = vi7Var.getMessagesStorage().b;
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
                                                    vi7Var.p(e, z2);
                                                    fg7 messagesController2 = vi7Var.getMessagesController();
                                                    messagesController2.getClass();
                                                    gl.d3(new qaa(messagesController2, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                    if (sQLiteCursor == null) {
                                                        sQLiteCursor.dispose();
                                                        return;
                                                    }
                                                    return;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    fg7 messagesController3 = vi7Var.getMessagesController();
                                                    messagesController3.getClass();
                                                    gl.d3(new qaa(messagesController3, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                    }
                                                    throw th;
                                                }
                                            }
                                        }
                                        queryFinalized.dispose();
                                        queryFinalized = vi7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + user2.id, new Object[0]);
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
                                                vi7Var.p(e, z2);
                                                fg7 messagesController22 = vi7Var.getMessagesController();
                                                messagesController22.getClass();
                                                gl.d3(new qaa(messagesController22, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor == null) {
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                sQLiteCursor = queryFinalized;
                                                i = intValue2;
                                                z = false;
                                                fg7 messagesController32 = vi7Var.getMessagesController();
                                                messagesController32.getClass();
                                                gl.d3(new qaa(messagesController32, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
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
                                                    fg7 messagesController322 = vi7Var.getMessagesController();
                                                    messagesController322.getClass();
                                                    gl.d3(new qaa(messagesController322, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    throw th;
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                z = z3;
                                                i = i2;
                                                z2 = true;
                                                vi7Var.p(e, z2);
                                                fg7 messagesController222 = vi7Var.getMessagesController();
                                                messagesController222.getClass();
                                                gl.d3(new qaa(messagesController222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor == null) {
                                                }
                                            }
                                        }
                                        if (!arrayList6.isEmpty()) {
                                            try {
                                                ArrayList S0 = vi7Var.getMediaDataController().S0(user2.id, 0L, arrayList6, true);
                                                if (S0 != null) {
                                                    int size3 = S0.size();
                                                    for (int i15 = 0; i15 < size3; i15++) {
                                                        z77 z77Var = (z77) S0.get(i15);
                                                        hashMap3.put(Integer.valueOf(z77Var.e1()), z77Var);
                                                    }
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                arrayList6 = arrayList6;
                                                z = z3;
                                                i = i2;
                                                z2 = true;
                                                vi7Var.p(e, z2);
                                                fg7 messagesController2222 = vi7Var.getMessagesController();
                                                messagesController2222.getClass();
                                                gl.d3(new qaa(messagesController2222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor == null) {
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                arrayList6 = arrayList6;
                                                z = z3;
                                                i = i2;
                                                fg7 messagesController3222 = vi7Var.getMessagesController();
                                                messagesController3222.getClass();
                                                gl.d3(new qaa(messagesController3222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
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
                                            vi7Var.R(TextUtils.join(",", arrayList), arrayList7);
                                            gl.d3(new c51(vi7Var, arrayList7, (byte) 21));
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
                                            vi7Var.m0(arrayList2, arrayList8, false);
                                            if (!arrayList8.isEmpty()) {
                                                gl.d3(new c51(vi7Var, arrayList8, (byte) 22));
                                            }
                                        }
                                        fg7 messagesController4 = vi7Var.getMessagesController();
                                        messagesController4.getClass();
                                        gl.d3(new qaa(messagesController4, user2, i14, z11, userFull, arrayList6, hashMap3, i2, z3));
                                        return;
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLiteCursor = queryFinalized;
                                        userFull = TLdeserialize;
                                        i = 0;
                                        z = false;
                                        z2 = true;
                                        vi7Var.p(e, z2);
                                        fg7 messagesController22222 = vi7Var.getMessagesController();
                                        messagesController22222.getClass();
                                        gl.d3(new qaa(messagesController22222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                        if (sQLiteCursor == null) {
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        sQLiteCursor = queryFinalized;
                                        userFull = TLdeserialize;
                                        i = 0;
                                        z = false;
                                        fg7 messagesController32222 = vi7Var.getMessagesController();
                                        messagesController32222.getClass();
                                        gl.d3(new qaa(messagesController32222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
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
                                vi7Var.p(e, z2);
                                fg7 messagesController222222 = vi7Var.getMessagesController();
                                messagesController222222.getClass();
                                gl.d3(new qaa(messagesController222222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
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
                        fg7 messagesController42 = vi7Var.getMessagesController();
                        messagesController42.getClass();
                        gl.d3(new qaa(messagesController42, user2, i14, z11, userFull, arrayList6, hashMap3, i2, z3));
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
                    vi7Var.p(e, z2);
                    fg7 messagesController2222222 = vi7Var.getMessagesController();
                    messagesController2222222.getClass();
                    gl.d3(new qaa(messagesController2222222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                    if (sQLiteCursor == null) {
                    }
                } catch (Throwable th8) {
                    th = th8;
                    z = z3;
                    i = i2;
                    sQLiteCursor = queryFinalized;
                    fg7 messagesController322222 = vi7Var.getMessagesController();
                    messagesController322222.getClass();
                    gl.d3(new qaa(messagesController322222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                userFull = null;
                queryFinalized.dispose();
                SQLiteDatabase sQLiteDatabase2 = vi7Var.getMessagesStorage().b;
                Locale locale2 = Locale.US;
                queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + user2.id + " ORDER BY mid DESC", new Object[0]);
                while (queryFinalized.next()) {
                }
                queryFinalized.dispose();
                queryFinalized = vi7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + user2.id, new Object[0]);
                if (queryFinalized.next()) {
                }
                break;
            case 10:
                lsa lsaVar = (lsa) this.d;
                boolean z12 = this.b;
                int i16 = this.c;
                yc2 yc2Var = (yc2) this.e;
                if (z12 && lsaVar.R == null && lsaVar.S == null && lsaVar.Q == null) {
                    lsaVar.K = (byte) 2;
                    lsaVar.Y0 = true;
                }
                lsaVar.W0 = false;
                if (!lsaVar.Z0 && lsaVar.X0) {
                    lsaVar.x(true);
                    return;
                }
                lsaVar.V0 = lsaVar.j1[0];
                sr3.q(i16).v(yc2Var);
                lsaVar.D();
                lsaVar.s();
                return;
            default:
                ((VoIPService) this.d).lambda$startConferenceGroupCall$58((String) this.e, this.c, this.b);
                return;
        }
    }

    public /* synthetic */ dt1(et1 et1Var, boolean z, ArrayList arrayList, int i) {
        this.a = (byte) 0;
        this.d = et1Var;
        this.b = z;
        this.e = arrayList;
        this.c = i;
    }

    public /* synthetic */ dt1(lsa lsaVar, boolean z, int i, yc2 yc2Var) {
        this.a = (byte) 10;
        this.d = lsaVar;
        this.b = z;
        this.c = i;
        this.e = yc2Var;
    }

    public /* synthetic */ dt1(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
        this.b = z;
    }

    public /* synthetic */ dt1(Object obj, Object obj2, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.b = z;
    }

    public /* synthetic */ dt1(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }
}
