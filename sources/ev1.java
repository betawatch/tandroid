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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ev1(c57 c57Var, int i, boolean z, ege egeVar) {
        this.a = (byte) 8;
        this.d = c57Var;
        this.c = i;
        this.b = z;
        this.e = egeVar;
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
                fv1 fv1Var = (fv1) this.d;
                boolean z4 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                int i3 = this.c;
                qx1 qx1Var = fv1Var.b;
                if (!z4) {
                    if (qx1Var.B4) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            qx1Var.getMessagesController().S3(qx1Var.e, qx1Var.f, ((Integer) arrayList3.get(i4)).intValue(), true, false, false);
                        }
                    } else {
                        wp7 messagesController = qx1Var.getMessagesController();
                        TLRPC.Chat chat = qx1Var.e;
                        TLRPC.User user = qx1Var.f;
                        messagesController.getClass();
                        if (chat != null || user != null) {
                            wad wadVar = new wad();
                            wadVar.peer = messagesController.n1(chat != null ? -chat.id : user.id);
                            messagesController.getConnectionsManager().sendRequest(wadVar, new oi5(messagesController, chat, user, (byte) 21));
                        }
                    }
                }
                if (i3 == qx1Var.V3) {
                    qx1Var.T3 = null;
                    return;
                }
                return;
            case 1:
                ((s42) this.d).d0((EditTextBoldCursor) this.e, this.b, this.c - 1);
                return;
            case 2:
                ((ConnectionsManager) this.d).lambda$cancelRequest$9((Runnable) this.e, this.c, this.b);
                return;
            case 3:
                qq3 qq3Var = (qq3) this.d;
                int i5 = this.c;
                i9d i9dVar = (i9d) this.e;
                boolean z5 = this.b;
                if (i5 == qq3Var.j0 && TextUtils.equals(i9dVar.q, qq3Var.k0)) {
                    ConnectionsManager.getInstance(qq3Var.T).sendRequest(i9dVar, new kq3(qq3Var, i5, i9dVar, z5, (byte) 0));
                    return;
                }
                return;
            case 4:
                sq3 sq3Var = (sq3) this.d;
                int i6 = this.c;
                i9d i9dVar2 = (i9d) this.e;
                boolean z6 = this.b;
                if (i6 == sq3Var.g0 && TextUtils.equals(i9dVar2.q, sq3Var.h0)) {
                    ConnectionsManager.getInstance(sq3Var.T).sendRequest(i9dVar2, new kq3(sq3Var, i6, i9dVar2, z6, (byte) 1));
                    return;
                }
                return;
            case 5:
                nl5 nl5Var = (nl5) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i7 = this.c;
                boolean z7 = this.b;
                boolean z8 = tLObject instanceof xnc;
                String[] strArr = nl5Var.H4;
                if (z8) {
                    strArr[i7] = ((xnc) tLObject).link;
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
                if (z7 || !nl5Var.C0() || nl5Var.S2.b.join_muted) {
                    c = 0;
                } else {
                    c = 0;
                    strArr[0] = null;
                }
                if (strArr[c] != null || strArr[1] != null || !xg2.t0(nl5Var.R2)) {
                    nl5Var.k1(strArr[0], strArr[1], false, z7);
                    return;
                }
                nl5Var.k1(null, wp7.w1(nl5Var.m1.a).S2 + "/" + xg2.K(nl5Var.R2, false), true, z7);
                return;
            case 6:
                vy5 vy5Var = (vy5) this.d;
                int i9 = this.c;
                String str2 = (String) this.e;
                boolean z9 = this.b;
                vy5Var.getClass();
                an.h3(new uy5(i9, str2, z9));
                vy5Var.b.u.remove(str2);
                return;
            case 7:
                oo6 oo6Var = (oo6) this.d;
                Vector vector = (Vector) this.e;
                boolean z10 = this.b;
                int i10 = this.c;
                HashMap hashMap = oo6Var.N;
                ArrayList arrayList4 = oo6Var.J;
                HashMap hashMap2 = oo6Var.M;
                oo6Var.I = false;
                ArrayList arrayList5 = oo6Var.L;
                int size = arrayList5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((lo6) arrayList5.get(i11)).k = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                int size2 = vector.objects.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) vector.objects.get(i12);
                    if (z31.a) {
                        dd9.r(tL_langPackLanguage.name, new StringBuilder("loaded lang "));
                    }
                    lo6 lo6Var = new lo6();
                    lo6Var.b = tL_langPackLanguage.name;
                    lo6Var.a = tL_langPackLanguage.native_name;
                    lo6Var.c = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    String str3 = tL_langPackLanguage.base_lang_code;
                    if (str3 != null) {
                        lo6Var.e = str3.replace('-', '_').toLowerCase();
                    } else {
                        lo6Var.e = "";
                    }
                    lo6Var.f = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    lo6Var.g = tL_langPackLanguage.rtl;
                    lo6Var.d = "remote";
                    lo6Var.k = i12;
                    lo6 F0 = oo6Var.F0(lo6Var.b());
                    if (F0 == null) {
                        arrayList4.add(lo6Var);
                        hashMap.put(lo6Var.b(), lo6Var);
                    } else {
                        F0.b = lo6Var.b;
                        F0.a = lo6Var.a;
                        F0.e = lo6Var.e;
                        F0.f = lo6Var.f;
                        F0.d = lo6Var.d;
                        F0.k = lo6Var.k;
                        lo6Var = F0;
                    }
                    if (!hashMap2.containsKey(lo6Var.b())) {
                        arrayList5.add(lo6Var);
                        hashMap2.put(lo6Var.b(), lo6Var);
                    }
                }
                int i13 = 0;
                while (i13 < arrayList5.size()) {
                    lo6 lo6Var2 = (lo6) arrayList5.get(i13);
                    if (lo6Var2.k == Integer.MAX_VALUE && lo6Var2 != oo6Var.B) {
                        if (z31.a) {
                            lk4.b("remove lang " + lo6Var2.b());
                        }
                        arrayList5.remove(i13);
                        hashMap2.remove(lo6Var2.b());
                        arrayList4.remove(lo6Var2);
                        hashMap.remove(lo6Var2.b());
                        i13--;
                    }
                    i13++;
                }
                oo6Var.a1();
                q28.e().k(q28.H4, new Object[0]);
                if (z10) {
                    oo6Var.d(oo6Var.B, true, false, i10);
                    return;
                }
                return;
            case 8:
                ((c57) this.d).e1(this.c, false, this.b, false, (ege) this.e);
                return;
            case 9:
                ms7 ms7Var = (ms7) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                boolean z11 = this.b;
                int i14 = this.c;
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList6 = new ArrayList();
                try {
                    queryFinalized = ms7Var.b.queryFinalized("SELECT info, pinned FROM user_settings WHERE uid = " + user2.id, new Object[0]);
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
                                        SQLiteDatabase sQLiteDatabase = ms7Var.getMessagesStorage().b;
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
                                                    ms7Var.p(e, z2);
                                                    wp7 messagesController2 = ms7Var.getMessagesController();
                                                    messagesController2.getClass();
                                                    an.h3(new vma(messagesController2, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                    if (sQLiteCursor == null) {
                                                        sQLiteCursor.dispose();
                                                        return;
                                                    }
                                                    return;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    wp7 messagesController3 = ms7Var.getMessagesController();
                                                    messagesController3.getClass();
                                                    an.h3(new vma(messagesController3, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                    }
                                                    throw th;
                                                }
                                            }
                                        }
                                        queryFinalized.dispose();
                                        queryFinalized = ms7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + user2.id, new Object[0]);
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
                                                ms7Var.p(e, z2);
                                                wp7 messagesController22 = ms7Var.getMessagesController();
                                                messagesController22.getClass();
                                                an.h3(new vma(messagesController22, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor == null) {
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                sQLiteCursor = queryFinalized;
                                                i = intValue2;
                                                z = false;
                                                wp7 messagesController32 = ms7Var.getMessagesController();
                                                messagesController32.getClass();
                                                an.h3(new vma(messagesController32, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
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
                                                    wp7 messagesController322 = ms7Var.getMessagesController();
                                                    messagesController322.getClass();
                                                    an.h3(new vma(messagesController322, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    throw th;
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                z = z3;
                                                i = i2;
                                                z2 = true;
                                                ms7Var.p(e, z2);
                                                wp7 messagesController222 = ms7Var.getMessagesController();
                                                messagesController222.getClass();
                                                an.h3(new vma(messagesController222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor == null) {
                                                }
                                            }
                                        }
                                        if (!arrayList6.isEmpty()) {
                                            try {
                                                ArrayList T0 = ms7Var.getMediaDataController().T0(user2.id, 0L, arrayList6, true);
                                                if (T0 != null) {
                                                    int size3 = T0.size();
                                                    for (int i15 = 0; i15 < size3; i15++) {
                                                        hh7 hh7Var = (hh7) T0.get(i15);
                                                        hashMap3.put(Integer.valueOf(hh7Var.i1()), hh7Var);
                                                    }
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                arrayList6 = arrayList6;
                                                z = z3;
                                                i = i2;
                                                z2 = true;
                                                ms7Var.p(e, z2);
                                                wp7 messagesController2222 = ms7Var.getMessagesController();
                                                messagesController2222.getClass();
                                                an.h3(new vma(messagesController2222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor == null) {
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                arrayList6 = arrayList6;
                                                z = z3;
                                                i = i2;
                                                wp7 messagesController3222 = ms7Var.getMessagesController();
                                                messagesController3222.getClass();
                                                an.h3(new vma(messagesController3222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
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
                                            ms7Var.S(TextUtils.join(",", arrayList), arrayList7);
                                            an.h3(new j71(ms7Var, arrayList7, (byte) 20));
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
                                            ms7Var.n0(arrayList2, arrayList8, false);
                                            if (!arrayList8.isEmpty()) {
                                                an.h3(new j71(ms7Var, arrayList8, (byte) 21));
                                            }
                                        }
                                        wp7 messagesController4 = ms7Var.getMessagesController();
                                        messagesController4.getClass();
                                        an.h3(new vma(messagesController4, user2, i14, z11, userFull, arrayList6, hashMap3, i2, z3));
                                        return;
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLiteCursor = queryFinalized;
                                        userFull = TLdeserialize;
                                        i = 0;
                                        z = false;
                                        z2 = true;
                                        ms7Var.p(e, z2);
                                        wp7 messagesController22222 = ms7Var.getMessagesController();
                                        messagesController22222.getClass();
                                        an.h3(new vma(messagesController22222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                        if (sQLiteCursor == null) {
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        sQLiteCursor = queryFinalized;
                                        userFull = TLdeserialize;
                                        i = 0;
                                        z = false;
                                        wp7 messagesController32222 = ms7Var.getMessagesController();
                                        messagesController32222.getClass();
                                        an.h3(new vma(messagesController32222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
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
                                ms7Var.p(e, z2);
                                wp7 messagesController222222 = ms7Var.getMessagesController();
                                messagesController222222.getClass();
                                an.h3(new vma(messagesController222222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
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
                        wp7 messagesController42 = ms7Var.getMessagesController();
                        messagesController42.getClass();
                        an.h3(new vma(messagesController42, user2, i14, z11, userFull, arrayList6, hashMap3, i2, z3));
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
                    ms7Var.p(e, z2);
                    wp7 messagesController2222222 = ms7Var.getMessagesController();
                    messagesController2222222.getClass();
                    an.h3(new vma(messagesController2222222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                    if (sQLiteCursor == null) {
                    }
                } catch (Throwable th8) {
                    th = th8;
                    z = z3;
                    i = i2;
                    sQLiteCursor = queryFinalized;
                    wp7 messagesController322222 = ms7Var.getMessagesController();
                    messagesController322222.getClass();
                    an.h3(new vma(messagesController322222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                userFull = null;
                queryFinalized.dispose();
                SQLiteDatabase sQLiteDatabase2 = ms7Var.getMessagesStorage().b;
                Locale locale2 = Locale.US;
                queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + user2.id + " ORDER BY mid DESC", new Object[0]);
                while (queryFinalized.next()) {
                }
                queryFinalized.dispose();
                queryFinalized = ms7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + user2.id, new Object[0]);
                if (queryFinalized.next()) {
                }
                break;
            case 10:
                q5b q5bVar = (q5b) this.d;
                boolean z12 = this.b;
                int i16 = this.c;
                vf2 vf2Var = (vf2) this.e;
                if (z12 && q5bVar.U == null && q5bVar.V == null && q5bVar.T == null) {
                    q5bVar.N = (byte) 2;
                    q5bVar.Z0 = true;
                }
                q5bVar.X0 = false;
                if (!q5bVar.a1 && q5bVar.Y0) {
                    q5bVar.y(true);
                    return;
                }
                q5bVar.W0 = q5bVar.k1[0];
                bx3.q(i16).v(vf2Var);
                q5bVar.E();
                q5bVar.t();
                return;
            default:
                ((VoIPService) this.d).lambda$startConferenceGroupCall$58((String) this.e, this.c, this.b);
                return;
        }
    }

    public /* synthetic */ ev1(fv1 fv1Var, boolean z, ArrayList arrayList, int i) {
        this.a = (byte) 0;
        this.d = fv1Var;
        this.b = z;
        this.e = arrayList;
        this.c = i;
    }

    public /* synthetic */ ev1(q5b q5bVar, boolean z, int i, vf2 vf2Var) {
        this.a = (byte) 10;
        this.d = q5bVar;
        this.b = z;
        this.c = i;
        this.e = vf2Var;
    }

    public /* synthetic */ ev1(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
        this.b = z;
    }

    public /* synthetic */ ev1(Object obj, Object obj2, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.b = z;
    }

    public /* synthetic */ ev1(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }
}
