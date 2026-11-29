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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pt1(hqa hqaVar, boolean z, int i, bd2 bd2Var) {
        this.a = (byte) 9;
        this.d = hqaVar;
        this.c = z;
        this.b = i;
        this.e = bd2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01e9 A[Catch: all -> 0x026b, Exception -> 0x0274, TryCatch #16 {Exception -> 0x0274, all -> 0x026b, blocks: (B:99:0x01d4, B:101:0x01da, B:102:0x01e3, B:104:0x01e9, B:105:0x0201, B:107:0x0208, B:109:0x020c, B:111:0x0212, B:112:0x0219, B:114:0x0221, B:116:0x022b, B:117:0x0236, B:119:0x023c, B:121:0x024a), top: B:98:0x01d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0212 A[Catch: all -> 0x026b, Exception -> 0x0274, TryCatch #16 {Exception -> 0x0274, all -> 0x026b, blocks: (B:99:0x01d4, B:101:0x01da, B:102:0x01e3, B:104:0x01e9, B:105:0x0201, B:107:0x0208, B:109:0x020c, B:111:0x0212, B:112:0x0219, B:114:0x0221, B:116:0x022b, B:117:0x0236, B:119:0x023c, B:121:0x024a), top: B:98:0x01d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x023c A[Catch: all -> 0x026b, Exception -> 0x0274, TryCatch #16 {Exception -> 0x0274, all -> 0x026b, blocks: (B:99:0x01d4, B:101:0x01da, B:102:0x01e3, B:104:0x01e9, B:105:0x0201, B:107:0x0208, B:109:0x020c, B:111:0x0212, B:112:0x0219, B:114:0x0221, B:116:0x022b, B:117:0x0236, B:119:0x023c, B:121:0x024a), top: B:98:0x01d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0300  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        int i;
        boolean z;
        SQLiteCursor sQLiteCursor;
        boolean z2;
        TLRPC.UserFull userFull;
        SQLiteCursor queryFinalized;
        TLRPC.UserFull userFull2;
        boolean z3;
        int i2;
        TLRPC.User user;
        ArrayList arrayList;
        TLRPC.PeerSettings peerSettings;
        long j;
        long j2;
        NativeByteBuffer byteBufferValue;
        switch (this.a) {
            case 0:
                qt1 qt1Var = (qt1) this.d;
                boolean z4 = this.c;
                ArrayList arrayList2 = (ArrayList) this.e;
                int i3 = this.b;
                zv1 zv1Var = qt1Var.b;
                if (!z4) {
                    if (zv1Var.x4) {
                        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                            zv1Var.getMessagesController().M3(zv1Var.e, zv1Var.f, ((Integer) arrayList2.get(i4)).intValue(), true, false, false);
                        }
                    } else {
                        ye7 messagesController = zv1Var.getMessagesController();
                        TLRPC.Chat chat = zv1Var.e;
                        TLRPC.User user2 = zv1Var.f;
                        messagesController.getClass();
                        if (chat != null || user2 != null) {
                            TLRPC.TL_messages_unpinAllMessages tL_messages_unpinAllMessages = new TLRPC.TL_messages_unpinAllMessages();
                            tL_messages_unpinAllMessages.peer = messagesController.k1(chat != null ? -chat.id : user2.id);
                            messagesController.getConnectionsManager().sendRequest(tL_messages_unpinAllMessages, new e85(messagesController, chat, user2, (byte) 21));
                        }
                    }
                }
                if (i3 == zv1Var.R3) {
                    zv1Var.P3 = null;
                    return;
                }
                return;
            case 1:
                ((ConnectionsManager) this.d).lambda$cancelRequest$10((Runnable) this.e, this.b, this.c);
                return;
            case 2:
                tl3 tl3Var = (tl3) this.d;
                int i5 = this.b;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) this.e;
                boolean z5 = this.c;
                if (i5 == tl3Var.g0 && TextUtils.equals(tL_messages_searchGlobal.q, tl3Var.h0)) {
                    ConnectionsManager.getInstance(tl3Var.Q).sendRequest(tL_messages_searchGlobal, new pl3(tl3Var, i5, tL_messages_searchGlobal, z5, (byte) 0));
                    return;
                }
                return;
            case 3:
                vl3 vl3Var = (vl3) this.d;
                int i6 = this.b;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) this.e;
                boolean z6 = this.c;
                if (i6 == vl3Var.d0 && TextUtils.equals(tL_messages_searchGlobal2.q, vl3Var.e0)) {
                    ConnectionsManager.getInstance(vl3Var.Q).sendRequest(tL_messages_searchGlobal2, new pl3(vl3Var, i6, tL_messages_searchGlobal2, z6, (byte) 1));
                    return;
                }
                return;
            case 4:
                db5 db5Var = (db5) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i7 = this.b;
                boolean z7 = this.c;
                boolean z8 = tLObject instanceof TL_phone.exportedGroupCallInvite;
                String[] strArr = db5Var.I4;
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
                if (z7 || !db5Var.H0() || db5Var.T2.b.join_muted) {
                    c = 0;
                } else {
                    c = 0;
                    strArr[0] = null;
                }
                if (strArr[c] != null || strArr[1] != null || !de2.t0(db5Var.S2)) {
                    db5Var.p1(strArr[0], strArr[1], false, z7);
                    return;
                }
                db5Var.p1(null, ye7.t1(db5Var.n1.a).N2 + "/" + de2.K(db5Var.S2, false), true, z7);
                return;
            case 5:
                mo5 mo5Var = (mo5) this.d;
                int i9 = this.b;
                String str2 = (String) this.e;
                boolean z9 = this.c;
                mo5Var.getClass();
                hm.c3(new lo5(i9, str2, z9));
                mo5Var.b.u.remove(str2);
                return;
            case 6:
                nd6 nd6Var = (nd6) this.d;
                Vector vector = (Vector) this.e;
                boolean z10 = this.c;
                int i10 = this.b;
                HashMap hashMap = nd6Var.N;
                ArrayList arrayList3 = nd6Var.J;
                HashMap hashMap2 = nd6Var.M;
                nd6Var.I = false;
                ArrayList arrayList4 = nd6Var.L;
                int size = arrayList4.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((ld6) arrayList4.get(i11)).k = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                int size2 = vector.objects.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) vector.objects.get(i12);
                    if (f21.a) {
                        mk9.s(tL_langPackLanguage.name, new StringBuilder("loaded lang "));
                    }
                    ld6 ld6Var = new ld6();
                    ld6Var.b = tL_langPackLanguage.name;
                    ld6Var.a = tL_langPackLanguage.native_name;
                    ld6Var.c = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    String str3 = tL_langPackLanguage.base_lang_code;
                    if (str3 != null) {
                        ld6Var.e = str3.replace('-', '_').toLowerCase();
                    } else {
                        ld6Var.e = "";
                    }
                    ld6Var.f = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    ld6Var.g = tL_langPackLanguage.rtl;
                    ld6Var.d = "remote";
                    ld6Var.k = i12;
                    ld6 F0 = nd6Var.F0(ld6Var.b());
                    if (F0 == null) {
                        arrayList3.add(ld6Var);
                        hashMap.put(ld6Var.b(), ld6Var);
                    } else {
                        F0.b = ld6Var.b;
                        F0.a = ld6Var.a;
                        F0.e = ld6Var.e;
                        F0.f = ld6Var.f;
                        F0.d = ld6Var.d;
                        F0.k = ld6Var.k;
                        ld6Var = F0;
                    }
                    if (!hashMap2.containsKey(ld6Var.b())) {
                        arrayList4.add(ld6Var);
                        hashMap2.put(ld6Var.b(), ld6Var);
                    }
                }
                int i13 = 0;
                while (i13 < arrayList4.size()) {
                    ld6 ld6Var2 = (ld6) arrayList4.get(i13);
                    if (ld6Var2.k == Integer.MAX_VALUE && ld6Var2 != nd6Var.B) {
                        if (f21.a) {
                            fd4.b("remove lang " + ld6Var2.b());
                        }
                        arrayList4.remove(i13);
                        hashMap2.remove(ld6Var2.b());
                        arrayList3.remove(ld6Var2);
                        hashMap.remove(ld6Var2.b());
                        i13--;
                    }
                    i13++;
                }
                nd6Var.a1();
                op7.e().k(op7.B4, new Object[0]);
                if (z10) {
                    nd6Var.d(nd6Var.B, true, false, i10);
                    return;
                }
                return;
            case 7:
                ((iu6) this.d).d1(this.b, false, this.c, false, (rfc) this.e);
                return;
            case 8:
                nh7 nh7Var = (nh7) this.d;
                TLRPC.User user3 = (TLRPC.User) this.e;
                boolean z11 = this.c;
                int i14 = this.b;
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList5 = new ArrayList();
                try {
                    queryFinalized = nh7Var.b.queryFinalized("SELECT info, pinned FROM user_settings WHERE uid = " + user3.id, new Object[0]);
                } catch (Exception e) {
                    e = e;
                    i = 0;
                    z = false;
                    z2 = true;
                    sQLiteCursor = null;
                } catch (Throwable th) {
                    th = th;
                    i = 0;
                    z = false;
                    sQLiteCursor = null;
                }
                try {
                    if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        userFull2 = null;
                    } else {
                        userFull2 = TLRPC.UserFull.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        try {
                            userFull2.pinned_msg_id = queryFinalized.intValue(1);
                            byteBufferValue.reuse();
                        } catch (Exception e2) {
                            e = e2;
                            userFull = userFull2;
                            i = 0;
                            z = false;
                            sQLiteCursor = queryFinalized;
                            z2 = true;
                            try {
                                nh7Var.p(e, z2);
                                ye7 messagesController2 = nh7Var.getMessagesController();
                                messagesController2.getClass();
                                hm.c3(new m8a(messagesController2, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                                if (sQLiteCursor == null) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                ye7 messagesController3 = nh7Var.getMessagesController();
                                messagesController3.getClass();
                                hm.c3(new m8a(messagesController3, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            userFull = userFull2;
                            i = 0;
                            z = false;
                            sQLiteCursor = queryFinalized;
                            ye7 messagesController32 = nh7Var.getMessagesController();
                            messagesController32.getClass();
                            hm.c3(new m8a(messagesController32, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    try {
                        queryFinalized.dispose();
                        try {
                            SQLiteDatabase sQLiteDatabase = nh7Var.getMessagesStorage().b;
                            Locale locale = Locale.US;
                            SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + user3.id + " ORDER BY mid DESC", new Object[0]);
                            while (queryFinalized2.next()) {
                                int intValue = queryFinalized2.intValue(0);
                                arrayList5.add(Integer.valueOf(intValue));
                                hashMap3.put(Integer.valueOf(intValue), null);
                            }
                            queryFinalized2.dispose();
                            queryFinalized = nh7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + user3.id, new Object[0]);
                            if (queryFinalized.next()) {
                                int intValue2 = queryFinalized.intValue(0);
                                try {
                                    i2 = intValue2;
                                    z3 = queryFinalized.intValue(1) != 0;
                                } catch (Exception e3) {
                                    e = e3;
                                    i = intValue2;
                                    userFull = userFull2;
                                    z = false;
                                    sQLiteCursor = queryFinalized;
                                    z2 = true;
                                    nh7Var.p(e, z2);
                                    ye7 messagesController22 = nh7Var.getMessagesController();
                                    messagesController22.getClass();
                                    hm.c3(new m8a(messagesController22, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                                    if (sQLiteCursor == null) {
                                        sQLiteCursor.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                    i = intValue2;
                                    userFull = userFull2;
                                    z = false;
                                    sQLiteCursor = queryFinalized;
                                    ye7 messagesController322 = nh7Var.getMessagesController();
                                    messagesController322.getClass();
                                    hm.c3(new m8a(messagesController322, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                                    if (sQLiteCursor != null) {
                                    }
                                    throw th;
                                }
                            } else {
                                z3 = false;
                                i2 = 0;
                            }
                            try {
                                queryFinalized.dispose();
                                if (userFull2 != null) {
                                    try {
                                        if (userFull2.pinned_msg_id != 0 && (arrayList5.isEmpty() || userFull2.pinned_msg_id > ((Integer) arrayList5.get(0)).intValue())) {
                                            arrayList5.clear();
                                            arrayList5.add(Integer.valueOf(userFull2.pinned_msg_id));
                                            hashMap3.put(Integer.valueOf(userFull2.pinned_msg_id), null);
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        z = z3;
                                        i = i2;
                                        userFull = userFull2;
                                        z2 = true;
                                        sQLiteCursor = null;
                                        nh7Var.p(e, z2);
                                        ye7 messagesController222 = nh7Var.getMessagesController();
                                        messagesController222.getClass();
                                        hm.c3(new m8a(messagesController222, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                                        if (sQLiteCursor == null) {
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        z = z3;
                                        i = i2;
                                        userFull = userFull2;
                                        sQLiteCursor = null;
                                        ye7 messagesController3222 = nh7Var.getMessagesController();
                                        messagesController3222.getClass();
                                        hm.c3(new m8a(messagesController3222, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                                        if (sQLiteCursor != null) {
                                        }
                                        throw th;
                                    }
                                }
                                if (!arrayList5.isEmpty()) {
                                    try {
                                        ArrayList S0 = nh7Var.getMediaDataController().S0(user3.id, 0L, arrayList5, true);
                                        arrayList5 = arrayList5;
                                        if (S0 != null) {
                                            int size3 = S0.size();
                                            for (int i15 = 0; i15 < size3; i15++) {
                                                s67 s67Var = (s67) S0.get(i15);
                                                hashMap3.put(Integer.valueOf(s67Var.e1()), s67Var);
                                            }
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        arrayList5 = arrayList5;
                                        z = z3;
                                        i = i2;
                                        userFull = userFull2;
                                        z2 = true;
                                        sQLiteCursor = null;
                                        nh7Var.p(e, z2);
                                        ye7 messagesController2222 = nh7Var.getMessagesController();
                                        messagesController2222.getClass();
                                        hm.c3(new m8a(messagesController2222, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                                        if (sQLiteCursor == null) {
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        arrayList5 = arrayList5;
                                        z = z3;
                                        i = i2;
                                        userFull = userFull2;
                                        sQLiteCursor = null;
                                        ye7 messagesController32222 = nh7Var.getMessagesController();
                                        messagesController32222.getClass();
                                        hm.c3(new m8a(messagesController32222, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                                        if (sQLiteCursor != null) {
                                        }
                                        throw th;
                                    }
                                }
                                ArrayList arrayList6 = new ArrayList();
                                if (userFull2 != null) {
                                    if ((userFull2.flags2 & 64) != 0) {
                                        user = user3;
                                        try {
                                            long j3 = userFull2.personal_channel_id;
                                            if (j3 != 0) {
                                                arrayList6.add(Long.valueOf(j3));
                                            }
                                            if (!arrayList6.isEmpty()) {
                                                ArrayList arrayList7 = new ArrayList();
                                                nh7Var.R(TextUtils.join(",", arrayList6), arrayList7);
                                                hm.c3(new q51(nh7Var, arrayList7, (byte) 20));
                                            }
                                            arrayList = new ArrayList();
                                            if (userFull2 != null && (peerSettings = userFull2.settings) != null) {
                                                j = peerSettings.bot_inviter_id;
                                                if (j != 0) {
                                                    arrayList.add(Long.valueOf(j));
                                                }
                                                j2 = userFull2.settings.bot_owner_id;
                                                if (j2 != 0 && !arrayList.contains(Long.valueOf(j2))) {
                                                    arrayList.add(Long.valueOf(userFull2.settings.bot_owner_id));
                                                }
                                            }
                                            if (!arrayList.isEmpty()) {
                                                ArrayList arrayList8 = new ArrayList();
                                                nh7Var.m0(arrayList, arrayList8, false);
                                                if (!arrayList8.isEmpty()) {
                                                    hm.c3(new q51(nh7Var, arrayList8, (byte) 21));
                                                }
                                            }
                                            ye7 messagesController4 = nh7Var.getMessagesController();
                                            messagesController4.getClass();
                                            hm.c3(new m8a(messagesController4, user, i14, z11, userFull2, arrayList5, hashMap3, i2, z3));
                                            return;
                                        } catch (Exception e6) {
                                            e = e6;
                                            z = z3;
                                            i = i2;
                                            userFull = userFull2;
                                            user3 = user;
                                            z2 = true;
                                            sQLiteCursor = null;
                                            nh7Var.p(e, z2);
                                            ye7 messagesController22222 = nh7Var.getMessagesController();
                                            messagesController22222.getClass();
                                            hm.c3(new m8a(messagesController22222, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                                            if (sQLiteCursor == null) {
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            z = z3;
                                            i = i2;
                                            userFull = userFull2;
                                            user3 = user;
                                            sQLiteCursor = null;
                                            ye7 messagesController322222 = nh7Var.getMessagesController();
                                            messagesController322222.getClass();
                                            hm.c3(new m8a(messagesController322222, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                                            if (sQLiteCursor != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                user = user3;
                                if (!arrayList6.isEmpty()) {
                                }
                                arrayList = new ArrayList();
                                if (userFull2 != null) {
                                    j = peerSettings.bot_inviter_id;
                                    if (j != 0) {
                                    }
                                    j2 = userFull2.settings.bot_owner_id;
                                    if (j2 != 0) {
                                        arrayList.add(Long.valueOf(userFull2.settings.bot_owner_id));
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                }
                                ye7 messagesController42 = nh7Var.getMessagesController();
                                messagesController42.getClass();
                                hm.c3(new m8a(messagesController42, user, i14, z11, userFull2, arrayList5, hashMap3, i2, z3));
                                return;
                            } catch (Exception e7) {
                                e = e7;
                                z = z3;
                                i = i2;
                                userFull = userFull2;
                                sQLiteCursor = queryFinalized;
                                z2 = true;
                                nh7Var.p(e, z2);
                                ye7 messagesController222222 = nh7Var.getMessagesController();
                                messagesController222222.getClass();
                                hm.c3(new m8a(messagesController222222, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                                if (sQLiteCursor == null) {
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                z = z3;
                                i = i2;
                                userFull = userFull2;
                                sQLiteCursor = queryFinalized;
                                ye7 messagesController3222222 = nh7Var.getMessagesController();
                                messagesController3222222.getClass();
                                hm.c3(new m8a(messagesController3222222, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                                if (sQLiteCursor != null) {
                                }
                                throw th;
                            }
                        } catch (Exception e8) {
                            e = e8;
                            userFull = userFull2;
                            i = 0;
                            z = false;
                        } catch (Throwable th9) {
                            th = th9;
                            userFull = userFull2;
                            i = 0;
                            z = false;
                        }
                    } catch (Exception e9) {
                        e = e9;
                        userFull = userFull2;
                        sQLiteCursor = queryFinalized;
                        i = 0;
                        z = false;
                        z2 = true;
                        nh7Var.p(e, z2);
                        ye7 messagesController2222222 = nh7Var.getMessagesController();
                        messagesController2222222.getClass();
                        hm.c3(new m8a(messagesController2222222, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                        if (sQLiteCursor == null) {
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        userFull = userFull2;
                        sQLiteCursor = queryFinalized;
                        i = 0;
                        z = false;
                    }
                } catch (Exception e10) {
                    e = e10;
                    sQLiteCursor = queryFinalized;
                    i = 0;
                    z = false;
                    z2 = true;
                    userFull = null;
                    nh7Var.p(e, z2);
                    ye7 messagesController22222222 = nh7Var.getMessagesController();
                    messagesController22222222.getClass();
                    hm.c3(new m8a(messagesController22222222, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                    if (sQLiteCursor == null) {
                    }
                } catch (Throwable th11) {
                    th = th11;
                    sQLiteCursor = queryFinalized;
                    i = 0;
                    z = false;
                    userFull = null;
                    ye7 messagesController32222222 = nh7Var.getMessagesController();
                    messagesController32222222.getClass();
                    hm.c3(new m8a(messagesController32222222, user3, i14, z11, userFull, arrayList5, hashMap3, i, z));
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                break;
            case 9:
                hqa hqaVar = (hqa) this.d;
                boolean z12 = this.c;
                int i16 = this.b;
                bd2 bd2Var = (bd2) this.e;
                if (z12 && hqaVar.R == null && hqaVar.S == null && hqaVar.Q == null) {
                    hqaVar.K = (byte) 2;
                    hqaVar.Y0 = true;
                }
                hqaVar.W0 = false;
                if (!hqaVar.Z0 && hqaVar.X0) {
                    hqaVar.x(true);
                    return;
                }
                hqaVar.V0 = hqaVar.j1[0];
                sr3.q(i16).v(bd2Var);
                hqaVar.D();
                hqaVar.s();
                return;
            default:
                ((VoIPService) this.d).lambda$startConferenceGroupCall$58((String) this.e, this.b, this.c);
                return;
        }
    }

    public /* synthetic */ pt1(iu6 iu6Var, int i, boolean z, rfc rfcVar) {
        this.a = (byte) 7;
        this.d = iu6Var;
        this.b = i;
        this.c = z;
        this.e = rfcVar;
    }

    public /* synthetic */ pt1(qt1 qt1Var, boolean z, ArrayList arrayList, int i) {
        this.a = (byte) 0;
        this.d = qt1Var;
        this.c = z;
        this.e = arrayList;
        this.b = i;
    }

    public /* synthetic */ pt1(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ pt1(Object obj, Object obj2, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = z;
    }

    public /* synthetic */ pt1(Object obj, TLObject tLObject, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.c = z;
        this.b = i;
    }
}
