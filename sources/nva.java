// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qva b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;

    public /* synthetic */ nva(qva qvaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = qvaVar;
        this.c = i;
        this.d = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:201:0x03b4, code lost:
    
        if (r6.contains(" " + r9) == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0173, code lost:
    
        if (r5.contains(" " + r12) == false) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0429 A[Catch: Exception -> 0x044f, LOOP:7: B:192:0x037a->B:207:0x0429, LOOP_END, TryCatch #0 {Exception -> 0x044f, blocks: (B:5:0x0010, B:12:0x0037, B:19:0x0053, B:22:0x005b, B:23:0x007a, B:47:0x00c6, B:50:0x00d9, B:51:0x0103, B:53:0x0109, B:56:0x0123, B:58:0x012a, B:61:0x0137, B:63:0x0141, B:66:0x015a, B:68:0x0160, B:71:0x0177, B:77:0x0187, B:79:0x018e, B:85:0x01bb, B:86:0x01ef, B:89:0x01c6, B:75:0x01ff, B:105:0x0216, B:106:0x022e, B:108:0x0234, B:109:0x025d, B:111:0x0263, B:116:0x027b, B:118:0x0283, B:121:0x029a, B:123:0x02a0, B:157:0x02b5, B:126:0x02b8, B:129:0x02bf, B:132:0x02cc, B:135:0x02d2, B:137:0x02d8, B:139:0x02dc, B:141:0x02e0, B:147:0x02e4, B:144:0x02e8, B:164:0x0307, B:165:0x030a, B:166:0x0312, B:168:0x0318, B:170:0x0322, B:172:0x0326, B:174:0x0329, B:178:0x032c, B:179:0x033d, B:181:0x0344, B:184:0x034e, B:188:0x0369, B:190:0x0370, B:193:0x037c, B:195:0x0384, B:198:0x039b, B:200:0x03a1, B:203:0x03b8, B:209:0x03c3, B:211:0x03ca, B:213:0x03de, B:214:0x03e5, B:216:0x03f1, B:217:0x0425, B:221:0x03fc, B:207:0x0429, B:229:0x0433), top: B:4:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03c3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ff A[Catch: Exception -> 0x044f, LOOP:2: B:60:0x0135->B:75:0x01ff, LOOP_END, TryCatch #0 {Exception -> 0x044f, blocks: (B:5:0x0010, B:12:0x0037, B:19:0x0053, B:22:0x005b, B:23:0x007a, B:47:0x00c6, B:50:0x00d9, B:51:0x0103, B:53:0x0109, B:56:0x0123, B:58:0x012a, B:61:0x0137, B:63:0x0141, B:66:0x015a, B:68:0x0160, B:71:0x0177, B:77:0x0187, B:79:0x018e, B:85:0x01bb, B:86:0x01ef, B:89:0x01c6, B:75:0x01ff, B:105:0x0216, B:106:0x022e, B:108:0x0234, B:109:0x025d, B:111:0x0263, B:116:0x027b, B:118:0x0283, B:121:0x029a, B:123:0x02a0, B:157:0x02b5, B:126:0x02b8, B:129:0x02bf, B:132:0x02cc, B:135:0x02d2, B:137:0x02d8, B:139:0x02dc, B:141:0x02e0, B:147:0x02e4, B:144:0x02e8, B:164:0x0307, B:165:0x030a, B:166:0x0312, B:168:0x0318, B:170:0x0322, B:172:0x0326, B:174:0x0329, B:178:0x032c, B:179:0x033d, B:181:0x0344, B:184:0x034e, B:188:0x0369, B:190:0x0370, B:193:0x037c, B:195:0x0384, B:198:0x039b, B:200:0x03a1, B:203:0x03b8, B:209:0x03c3, B:211:0x03ca, B:213:0x03de, B:214:0x03e5, B:216:0x03f1, B:217:0x0425, B:221:0x03fc, B:207:0x0429, B:229:0x0433), top: B:4:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v37 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        qva qvaVar;
        String str;
        String[] strArr;
        int i2;
        int i3;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        int i4;
        qva qvaVar2;
        String str2;
        ?? r3;
        byte b = this.a;
        int i5 = this.c;
        String str3 = this.d;
        qva qvaVar3 = this.b;
        switch (b) {
            case 0:
                qvaVar3.f = null;
                sr7.a0(qvaVar3.O.a).a.b(new nva(qvaVar3, str3, i5, (byte) 2));
                nva nvaVar = new nva(qvaVar3, i5, str3);
                qvaVar3.h = nvaVar;
                cm.f3(nvaVar);
                break;
            case 1:
                qvaVar3.h = null;
                int i6 = qvaVar3.r;
                int i7 = this.c;
                if (i7 == i6) {
                    qvaVar3.e.g(this.d, true, true, true, true, 0L, false, 0, i7);
                    break;
                }
                break;
            default:
                tva tvaVar = qvaVar3.O;
                try {
                    String lowerCase = str3.trim().toLowerCase();
                    byte b2 = 9;
                    try {
                        if (lowerCase.length() == 0) {
                            qvaVar3.r = -1;
                            cm.f3(new e59(qvaVar3, qvaVar3.r, new ArrayList(), b2));
                            break;
                        } else {
                            String S0 = on6.D0().S0(lowerCase, true, false);
                            if (lowerCase.equals(S0) || S0.length() == 0) {
                                S0 = null;
                            }
                            int i8 = (S0 != null ? 1 : 0) + 1;
                            String[] strArr2 = new String[i8];
                            strArr2[0] = lowerCase;
                            if (S0 != null) {
                                strArr2[1] = S0;
                            }
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            cu6 cu6Var = new cu6();
                            SQLiteCursor queryFinalized = sr7.a0(tvaVar.a).b.queryFinalized("SELECT did, date FROM dialogs ORDER BY date DESC LIMIT 400", new Object[0]);
                            while (queryFinalized.next()) {
                                long longValue = queryFinalized.longValue(0);
                                iva ivaVar = new iva();
                                ivaVar.c = queryFinalized.intValue(1);
                                cu6Var.k(longValue, ivaVar);
                                if (gl3.D(longValue)) {
                                    if (!arrayList.contains(Long.valueOf(longValue))) {
                                        arrayList.add(Long.valueOf(longValue));
                                    }
                                } else if (gl3.y(longValue)) {
                                    long j = -longValue;
                                    if (!arrayList2.contains(Long.valueOf(j))) {
                                        arrayList2.add(Long.valueOf(j));
                                    }
                                }
                            }
                            queryFinalized.dispose();
                            String str4 = ";;;";
                            if (arrayList.isEmpty()) {
                                i = i5;
                                qvaVar = qvaVar3;
                                str = ";;;";
                                strArr = strArr2;
                                i2 = 0;
                            } else {
                                SQLiteDatabase sQLiteDatabase = sr7.a0(tvaVar.a).b;
                                Locale locale = Locale.US;
                                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT data, status, name FROM users WHERE uid IN(" + TextUtils.join(",", arrayList) + ")", new Object[0]);
                                int i9 = 0;
                                while (queryFinalized2.next()) {
                                    String stringValue = queryFinalized2.stringValue(2);
                                    int i10 = i9;
                                    String[] strArr3 = strArr2;
                                    String S02 = on6.D0().S0(stringValue, true, false);
                                    if (stringValue.equals(S02)) {
                                        S02 = null;
                                    }
                                    int lastIndexOf = stringValue.lastIndexOf(str4);
                                    String substring = lastIndexOf != -1 ? stringValue.substring(lastIndexOf + 3) : null;
                                    int i11 = 0;
                                    boolean z2 = false;
                                    while (true) {
                                        if (i11 < i8) {
                                            int i12 = i11;
                                            String str5 = strArr3[i12];
                                            if (stringValue.startsWith(str5)) {
                                                i4 = i5;
                                            } else {
                                                i4 = i5;
                                                if (!stringValue.contains(" " + str5)) {
                                                    if (S02 != null) {
                                                        if (!S02.startsWith(str5)) {
                                                            break;
                                                        }
                                                    }
                                                    r3 = (substring == null || !substring.startsWith(str5)) ? z2 : 2;
                                                    if (r3 == 0) {
                                                        NativeByteBuffer byteBufferValue = queryFinalized2.byteBufferValue(0);
                                                        if (byteBufferValue != null) {
                                                            TLRPC.User TLdeserialize = TLRPC.User.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                            byteBufferValue.reuse();
                                                            iva ivaVar2 = (iva) cu6Var.f(TLdeserialize.id);
                                                            TLRPC.UserStatus userStatus = TLdeserialize.status;
                                                            if (userStatus != null) {
                                                                qvaVar2 = qvaVar3;
                                                                str2 = str4;
                                                                z = true;
                                                                try {
                                                                    userStatus.expires = queryFinalized2.intValue(1);
                                                                } catch (Exception e) {
                                                                    e = e;
                                                                    pj4.g(e, z);
                                                                }
                                                            } else {
                                                                qvaVar2 = qvaVar3;
                                                                str2 = str4;
                                                                z = true;
                                                            }
                                                            if (r3 == z) {
                                                                ivaVar2.d = cm.s0(TLdeserialize.first_name, TLdeserialize.last_name, str5);
                                                            } else {
                                                                ivaVar2.d = cm.s0("@" + muc.p(TLdeserialize), null, "@" + str5);
                                                            }
                                                            ivaVar2.b = TLdeserialize;
                                                            ivaVar2.a.id = TLdeserialize.id;
                                                            i9 = i10 + 1;
                                                        }
                                                    } else {
                                                        i11 = i12 + 1;
                                                        z2 = r3;
                                                        i5 = i4;
                                                    }
                                                }
                                            }
                                            r3 = 1;
                                            if (r3 == 0) {
                                            }
                                        } else {
                                            i4 = i5;
                                        }
                                    }
                                    qvaVar2 = qvaVar3;
                                    str2 = str4;
                                    i9 = i10;
                                    strArr2 = strArr3;
                                    i5 = i4;
                                    qvaVar3 = qvaVar2;
                                    str4 = str2;
                                }
                                i = i5;
                                i2 = i9;
                                qvaVar = qvaVar3;
                                str = str4;
                                strArr = strArr2;
                                queryFinalized2.dispose();
                            }
                            if (!arrayList2.isEmpty()) {
                                SQLiteDatabase sQLiteDatabase2 = sr7.a0(tvaVar.a).b;
                                Locale locale2 = Locale.US;
                                SQLiteCursor queryFinalized3 = sQLiteDatabase2.queryFinalized("SELECT data, name FROM chats WHERE uid IN(" + TextUtils.join(",", arrayList2) + ")", new Object[0]);
                                while (queryFinalized3.next()) {
                                    String stringValue2 = queryFinalized3.stringValue(1);
                                    String S03 = on6.D0().S0(stringValue2, true, false);
                                    if (stringValue2.equals(S03)) {
                                        S03 = null;
                                    }
                                    for (int i13 = 0; i13 < i8; i13++) {
                                        String str6 = strArr[i13];
                                        if (!stringValue2.startsWith(str6)) {
                                            if (!stringValue2.contains(" " + str6)) {
                                                if (S03 != null) {
                                                    if (!S03.startsWith(str6)) {
                                                        if (!S03.contains(" " + str6)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        NativeByteBuffer byteBufferValue2 = queryFinalized3.byteBufferValue(0);
                                        if (byteBufferValue2 != null) {
                                            TLRPC.Chat TLdeserialize2 = TLRPC.Chat.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                            byteBufferValue2.reuse();
                                            if (TLdeserialize2 != null && !dg2.r0(TLdeserialize2) && (!dg2.T(TLdeserialize2) || TLdeserialize2.creator || (((tL_chatAdminRights = TLdeserialize2.admin_rights) != null && tL_chatAdminRights.post_messages) || TLdeserialize2.megagroup))) {
                                                iva ivaVar3 = (iva) cu6Var.f(-TLdeserialize2.id);
                                                ivaVar3.d = cm.s0(TLdeserialize2.title, null, str6);
                                                ivaVar3.b = TLdeserialize2;
                                                ivaVar3.a.id = -TLdeserialize2.id;
                                                i2++;
                                            }
                                        }
                                    }
                                }
                                queryFinalized3.dispose();
                            }
                            ArrayList arrayList3 = new ArrayList(i2);
                            for (int i14 = 0; i14 < cu6Var.m(); i14++) {
                                iva ivaVar4 = (iva) cu6Var.n(i14);
                                if (ivaVar4.b != null && ivaVar4.d != null) {
                                    arrayList3.add(ivaVar4);
                                }
                            }
                            SQLiteCursor queryFinalized4 = sr7.a0(tvaVar.a).b.queryFinalized("SELECT u.data, u.status, u.name, u.uid FROM contacts as c CROSS JOIN users as u ON u.uid = c.uid", new Object[0]);
                            while (queryFinalized4.next()) {
                                if (cu6Var.h(queryFinalized4.longValue(3)) < 0) {
                                    String stringValue3 = queryFinalized4.stringValue(2);
                                    String S04 = on6.D0().S0(stringValue3, true, false);
                                    String str7 = stringValue3.equals(S04) ? null : S04;
                                    String str8 = str;
                                    int lastIndexOf2 = stringValue3.lastIndexOf(str8);
                                    String substring2 = lastIndexOf2 != -1 ? stringValue3.substring(lastIndexOf2 + 3) : null;
                                    int i15 = 0;
                                    char c = 0;
                                    while (true) {
                                        if (i15 < i8) {
                                            String str9 = strArr[i15];
                                            if (!stringValue3.startsWith(str9)) {
                                                if (!stringValue3.contains(" " + str9)) {
                                                    if (str7 != null) {
                                                        if (!str7.startsWith(str9)) {
                                                            break;
                                                        }
                                                    }
                                                    if (substring2 != null && substring2.startsWith(str9)) {
                                                        c = 2;
                                                    }
                                                    if (c == 0) {
                                                        NativeByteBuffer byteBufferValue3 = queryFinalized4.byteBufferValue(0);
                                                        if (byteBufferValue3 != null) {
                                                            TLRPC.User TLdeserialize3 = TLRPC.User.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                                            byteBufferValue3.reuse();
                                                            iva ivaVar5 = new iva();
                                                            TLRPC.UserStatus userStatus2 = TLdeserialize3.status;
                                                            if (userStatus2 != null) {
                                                                userStatus2.expires = queryFinalized4.intValue(1);
                                                            }
                                                            i3 = i8;
                                                            ivaVar5.a.id = TLdeserialize3.id;
                                                            ivaVar5.b = TLdeserialize3;
                                                            if (c == 1) {
                                                                ivaVar5.d = cm.s0(TLdeserialize3.first_name, TLdeserialize3.last_name, str9);
                                                            } else {
                                                                ivaVar5.d = cm.s0("@" + muc.p(TLdeserialize3), null, "@" + str9);
                                                            }
                                                            arrayList3.add(ivaVar5);
                                                        }
                                                    } else {
                                                        i15++;
                                                    }
                                                }
                                            }
                                            c = 1;
                                            if (c == 0) {
                                            }
                                        }
                                    }
                                    i3 = i8;
                                    str = str8;
                                    i8 = i3;
                                }
                            }
                            queryFinalized4.dispose();
                            Collections.sort(arrayList3, new lfa((byte) 3));
                            cm.f3(new e59((Object) qvaVar, i, (Object) arrayList3, (byte) 9));
                            break;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                    }
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
        }
    }

    public /* synthetic */ nva(qva qvaVar, String str, int i, byte b) {
        this.a = b;
        this.b = qvaVar;
        this.d = str;
        this.c = i;
    }
}
