// default package

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class f26 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Serializable n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ f26(ut6 ut6Var, xze xzeVar, xj6 xj6Var, AtomicInteger atomicInteger, Runnable runnable, int i, yze yzeVar, xj6 xj6Var2, xj6 xj6Var3, boolean z, long j) {
        this.e = ut6Var;
        this.f = xzeVar;
        this.h = xj6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = yzeVar;
        this.w = xj6Var2;
        this.x = xj6Var3;
        this.c = z;
        this.d = j;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013b A[Catch: Exception -> 0x0377, TryCatch #1 {Exception -> 0x0377, blocks: (B:21:0x00a2, B:25:0x0206, B:33:0x01a2, B:34:0x00d7, B:36:0x0135, B:38:0x013b, B:40:0x0141, B:42:0x0173, B:43:0x0178, B:45:0x0180, B:47:0x018f, B:51:0x019b, B:53:0x0107, B:55:0x01ae, B:57:0x01bf, B:60:0x01d1, B:65:0x01dd, B:67:0x01e3, B:69:0x01f2, B:78:0x021a, B:80:0x0229, B:81:0x0231, B:83:0x0237, B:84:0x0244, B:86:0x025c, B:88:0x0266, B:90:0x026c, B:92:0x02aa, B:94:0x035c, B:99:0x02c5, B:104:0x0307, B:106:0x030d, B:112:0x0319, B:117:0x034f, B:119:0x0355, B:125:0x0368, B:128:0x0373), top: B:20:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019b A[Catch: Exception -> 0x0377, TryCatch #1 {Exception -> 0x0377, blocks: (B:21:0x00a2, B:25:0x0206, B:33:0x01a2, B:34:0x00d7, B:36:0x0135, B:38:0x013b, B:40:0x0141, B:42:0x0173, B:43:0x0178, B:45:0x0180, B:47:0x018f, B:51:0x019b, B:53:0x0107, B:55:0x01ae, B:57:0x01bf, B:60:0x01d1, B:65:0x01dd, B:67:0x01e3, B:69:0x01f2, B:78:0x021a, B:80:0x0229, B:81:0x0231, B:83:0x0237, B:84:0x0244, B:86:0x025c, B:88:0x0266, B:90:0x026c, B:92:0x02aa, B:94:0x035c, B:99:0x02c5, B:104:0x0307, B:106:0x030d, B:112:0x0319, B:117:0x034f, B:119:0x0355, B:125:0x0368, B:128:0x0373), top: B:20:0x00a2 }] */
    /* JADX WARN: Type inference failed for: r0v33, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r18v1, types: [ih0, ut6] */
    /* JADX WARN: Type inference failed for: r1v22, types: [hg7] */
    /* JADX WARN: Type inference failed for: r1v28, types: [org.telegram.tgnet.AbstractSerializedData, org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r5v55, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [org.telegram.tgnet.TLMethod, z2e] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v17, types: [org.telegram.tgnet.ConnectionsManager] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9, types: [long] */
    /* JADX WARN: Type inference failed for: r8v12, types: [org.telegram.tgnet.ConnectionsManager] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0196 -> B:33:0x0105). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        klb klbVar;
        f26 f26Var;
        char c;
        final Runnable runnable;
        yze yzeVar;
        final long j;
        int i;
        int i2;
        int i3;
        xj6 xj6Var;
        ArrayList arrayList;
        int i4;
        int i5;
        ?? r2;
        ?? r0;
        String str;
        ArrayList arrayList2;
        String str2;
        ArrayList arrayList3;
        f26 f26Var2 = this;
        byte b = f26Var2.a;
        Object obj = f26Var2.x;
        Object obj2 = f26Var2.w;
        Object obj3 = f26Var2.s;
        Object obj4 = f26Var2.r;
        Serializable serializable = f26Var2.n;
        Object obj5 = f26Var2.h;
        Object obj6 = f26Var2.f;
        Object obj7 = f26Var2.e;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                String str3 = (String) obj6;
                klb klbVar2 = (klb) obj4;
                String str4 = (String) obj5;
                jlb jlbVar = (jlb) obj3;
                dk3 dk3Var = (dk3) obj2;
                w8d w8dVar = (w8d) obj;
                String str5 = (String) serializable;
                String str6 = LaunchActivity.I1;
                if (str3 != null) {
                    String[] split = str3.split("\\+| ");
                    klb klbVar3 = new klb();
                    for (String str7 : split) {
                        str7.getClass();
                        char c2 = 65535;
                        switch (str7.hashCode()) {
                            case -2110462504:
                                if (str7.equals("ban_users")) {
                                    c2 = 0;
                                    break;
                                }
                                break;
                            case -2095811475:
                                if (str7.equals("anonymous")) {
                                    c2 = 1;
                                    break;
                                }
                                break;
                            case -1654794275:
                                if (str7.equals("change_info")) {
                                    c2 = 2;
                                    break;
                                }
                                break;
                            case -1593320096:
                                if (str7.equals("delete_messages")) {
                                    c = 3;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case -939200543:
                                if (str7.equals("edit_messages")) {
                                    c = 4;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 22162680:
                                if (str7.equals("manage_call")) {
                                    c = 5;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 22169074:
                                if (str7.equals("manage_chat")) {
                                    c = 6;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 106069776:
                                if (str7.equals("other")) {
                                    c = 7;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 323243326:
                                if (str7.equals("manage_topics")) {
                                    c = '\b';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 449085338:
                                if (str7.equals("promote_members")) {
                                    c2 = '\t';
                                    break;
                                }
                                break;
                            case 632157522:
                                if (str7.equals("invite_users")) {
                                    c = '\n';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 703163861:
                                if (str7.equals("manage_topic")) {
                                    c = 11;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 758599179:
                                if (str7.equals("post_messages")) {
                                    c = '\f';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 1357805750:
                                if (str7.equals("pin_messages")) {
                                    c = '\r';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 1529816162:
                                if (str7.equals("add_admins")) {
                                    c = 14;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 1542893206:
                                if (str7.equals("restrict_members")) {
                                    c = 15;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 1641337725:
                                if (str7.equals("manage_video_chats")) {
                                    c = 16;
                                    c2 = c;
                                    break;
                                }
                                break;
                        }
                        switch (c2) {
                            case 0:
                            case 15:
                                klbVar3.ban_users = true;
                                break;
                            case 1:
                                klbVar3.anonymous = true;
                                break;
                            case 2:
                                klbVar3.change_info = true;
                                break;
                            case 3:
                                klbVar3.delete_messages = true;
                                break;
                            case 4:
                                klbVar3.edit_messages = true;
                                break;
                            case 5:
                            case 16:
                                klbVar3.manage_call = true;
                                break;
                            case 6:
                            case 7:
                                klbVar3.other = true;
                                break;
                            case '\b':
                            case 11:
                                klbVar3.manage_topics = true;
                                break;
                            case '\t':
                            case 14:
                                klbVar3.add_admins = true;
                                break;
                            case '\n':
                                klbVar3.invite_users = true;
                                break;
                            case '\f':
                                klbVar3.post_messages = true;
                                break;
                            case '\r':
                                klbVar3.pin_messages = true;
                                break;
                        }
                    }
                    klbVar = klbVar3;
                } else {
                    klbVar = null;
                }
                if (klbVar == null) {
                    if (klbVar2 == null) {
                        f26Var = this;
                        klbVar2 = null;
                    }
                    f26Var = this;
                } else if (klbVar2 == null) {
                    f26Var = this;
                    klbVar2 = klbVar;
                } else {
                    klbVar2.change_info = klbVar.change_info || klbVar2.change_info;
                    klbVar2.post_messages = klbVar.post_messages || klbVar2.post_messages;
                    klbVar2.edit_messages = klbVar.edit_messages || klbVar2.edit_messages;
                    klbVar2.add_admins = klbVar.add_admins || klbVar2.add_admins;
                    klbVar2.delete_messages = klbVar.delete_messages || klbVar2.delete_messages;
                    klbVar2.ban_users = klbVar.ban_users || klbVar2.ban_users;
                    klbVar2.invite_users = klbVar.invite_users || klbVar2.invite_users;
                    klbVar2.pin_messages = klbVar.pin_messages || klbVar2.pin_messages;
                    klbVar2.manage_call = klbVar.manage_call || klbVar2.manage_call;
                    klbVar2.anonymous = klbVar.anonymous || klbVar2.anonymous;
                    klbVar2.other = klbVar.other || klbVar2.other;
                    f26Var = this;
                }
                boolean z = f26Var.c;
                int i6 = f26Var.b;
                if (!z || klbVar != null || TextUtils.isEmpty(str4)) {
                    hd2 hd2Var = new hd2(w8dVar.id, -f26Var.d, klbVar2, null, null, str5, 2, true, !z, str4);
                    hd2Var.b1 = new pe(dk3Var, i6, (byte) 9);
                    ((ActionBarLayout) launchActivity.O()).T(hd2Var, false);
                    break;
                } else {
                    rd7.w1(launchActivity.S).k(jlbVar.id, w8dVar, str4, dk3Var, true, new er6(launchActivity, i6, jlbVar, dk3Var, (byte) 29), null);
                    break;
                }
                break;
            default:
                ut6 ut6Var = (ut6) obj7;
                xj6 xj6Var2 = (xj6) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                ?? r7 = (Runnable) obj4;
                int i7 = f26Var2.b;
                yze yzeVar2 = (yze) obj3;
                xj6 xj6Var3 = (xj6) obj2;
                xj6 xj6Var4 = (xj6) obj;
                yze.a((xze) obj6);
                try {
                    ut6Var.getMessagesController().S1().k.c(xj6Var2, new hh6(atomicInteger, (Object) r7, (byte) 22), i7, true, yzeVar2);
                    yzeVar = yzeVar2;
                } catch (Exception e) {
                    e = e;
                    runnable = r7;
                }
                if (!xj6Var3.i()) {
                    xze d = yze.d(yzeVar, "loadReplyMessagesForMessages: getting reply messages");
                    ut6 ut6Var2 = ut6Var;
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    int m = xj6Var3.m();
                    runnable = r7;
                    int i8 = 0;
                    while (true) {
                        final boolean z2 = f26Var2.c;
                        final AtomicInteger atomicInteger2 = atomicInteger;
                        r7 = f26Var2.d;
                        xze xzeVar = d;
                        String str8 = ",";
                        if (i8 < m) {
                            int i9 = m;
                            ut6 ut6Var3 = ut6Var2;
                            try {
                                long j2 = xj6Var3.j(i8);
                                ArrayList arrayList9 = (ArrayList) xj6Var4.f(-j2);
                                if (arrayList9 == null) {
                                    i3 = i7;
                                    i2 = i8;
                                    xj6Var = xj6Var3;
                                    arrayList = arrayList5;
                                } else {
                                    i2 = i8;
                                    int i10 = 2;
                                    for (int i11 = 0; i11 < i10; i11 = i5 + 1) {
                                        xj6 xj6Var5 = xj6Var3;
                                        if (i11 != 1) {
                                            i4 = i7;
                                            i5 = i11;
                                            SQLiteDatabase sQLiteDatabase = ut6Var3.getMessagesStorage().b;
                                            Locale locale = Locale.US;
                                            r2 = 0;
                                            r0 = sQLiteDatabase.queryFinalized("SELECT data, mid, date, uid FROM messages_v2 WHERE mid IN(" + TextUtils.join(str8, arrayList9) + ") AND uid = " + r7, new Object[0]);
                                            if (r0.next()) {
                                            }
                                        } else if (z2) {
                                            SQLiteDatabase sQLiteDatabase2 = ut6Var3.getMessagesStorage().b;
                                            Locale locale2 = Locale.US;
                                            i5 = i11;
                                            String join = TextUtils.join(str8, arrayList9);
                                            ?? sb = new StringBuilder();
                                            i4 = i7;
                                            sb.append("SELECT data, mid, date, uid FROM scheduled_messages_v2 WHERE mid IN(");
                                            sb.append(join);
                                            sb.append(") AND uid = ");
                                            sb.append(r7);
                                            SQLiteCursor sQLiteCursor = sQLiteDatabase2.queryFinalized(sb.toString(), new Object[0]);
                                            r2 = 0;
                                            r0 = sQLiteCursor;
                                            if (r0.next()) {
                                                ?? byteBufferValue = r0.byteBufferValue(r2);
                                                if (byteBufferValue != 0) {
                                                    a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r2), r2);
                                                    str2 = str8;
                                                    arrayList3 = arrayList5;
                                                    pvd.b(TLdeserialize, byteBufferValue, ut6Var3.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    TLdeserialize.id = r0.intValue(1);
                                                    TLdeserialize.date = r0.intValue(2);
                                                    TLdeserialize.dialog_id = r7;
                                                    hg7.d(TLdeserialize, arrayList7, arrayList8, null);
                                                    arrayList4.add(TLdeserialize);
                                                    ylc ylcVar = TLdeserialize.peer_id;
                                                    long j3 = ylcVar != null ? ylcVar.channel_id : 0L;
                                                    ArrayList arrayList10 = (ArrayList) xj6Var4.f(j3);
                                                    if (arrayList10 != null) {
                                                        arrayList10.remove(Integer.valueOf(TLdeserialize.id));
                                                        if (arrayList10.isEmpty()) {
                                                            xj6Var4.l(j3);
                                                        }
                                                    }
                                                } else {
                                                    str2 = str8;
                                                    arrayList3 = arrayList5;
                                                }
                                                arrayList5 = arrayList3;
                                                str8 = str2;
                                                sQLiteCursor = r0;
                                                r2 = 0;
                                                r0 = sQLiteCursor;
                                                if (r0.next()) {
                                                }
                                            } else {
                                                str = str8;
                                                arrayList2 = arrayList5;
                                                i10 = 2;
                                                r0.dispose();
                                                arrayList5 = arrayList2;
                                                xj6Var3 = xj6Var5;
                                                i7 = i4;
                                                str8 = str;
                                            }
                                        } else {
                                            i4 = i7;
                                            str = str8;
                                            i5 = i11;
                                            i10 = 2;
                                            arrayList2 = arrayList5;
                                            arrayList5 = arrayList2;
                                            xj6Var3 = xj6Var5;
                                            i7 = i4;
                                            str8 = str;
                                        }
                                    }
                                    i3 = i7;
                                    xj6Var = xj6Var3;
                                    arrayList = arrayList5;
                                    ArrayList arrayList11 = new ArrayList();
                                    int size = arrayList9.size();
                                    int i12 = 0;
                                    while (i12 < size) {
                                        Object obj8 = arrayList9.get(i12);
                                        i12++;
                                        int intValue = ((Integer) obj8).intValue();
                                        if (n57.t3(intValue)) {
                                            arrayList11.add(Integer.valueOf(n57.T(intValue)));
                                        }
                                    }
                                    if (!arrayList11.isEmpty()) {
                                        ArrayList a0 = ut6Var3.getMessagesStorage().a0(arrayList11, r7);
                                        int size2 = a0.size();
                                        int i13 = 0;
                                        while (i13 < size2) {
                                            Object obj9 = a0.get(i13);
                                            i13++;
                                            lgc b2 = d44.b((xub) obj9);
                                            hg7.d(b2, arrayList7, arrayList8, null);
                                            arrayList4.add(b2);
                                        }
                                    }
                                }
                                i8 = i2 + 1;
                                arrayList5 = arrayList;
                                ut6Var2 = ut6Var3;
                                m = i9;
                                xj6Var3 = xj6Var;
                                d = xzeVar;
                                atomicInteger = atomicInteger2;
                                i7 = i3;
                                f26Var2 = this;
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } else {
                            int i14 = i7;
                            xj6 xj6Var6 = xj6Var3;
                            final ?? r18 = ut6Var2;
                            ArrayList arrayList12 = arrayList5;
                            if (!arrayList7.isEmpty()) {
                                r18.getMessagesStorage().o0(arrayList7, arrayList12, false);
                            }
                            if (!arrayList8.isEmpty()) {
                                r18.getMessagesStorage().T(TextUtils.join(",", arrayList8), arrayList6);
                            }
                            xj6 xj6Var7 = xj6Var6;
                            r18.o(arrayList4, xj6Var7, arrayList12, arrayList6, r7, true);
                            long j4 = r7;
                            if (xj6Var4.i()) {
                                yze.a(xzeVar);
                                if (atomicInteger2.decrementAndGet() == 0 && runnable != null) {
                                    pm.h3(runnable);
                                }
                            } else {
                                yze.a(xzeVar);
                                int m2 = xj6Var4.m();
                                int i15 = 0;
                                r7 = r7;
                                while (i15 < m2) {
                                    final long j5 = xj6Var4.j(i15);
                                    if (z2) {
                                        final xze d2 = yze.d(yzeVar, "loadReplyMessagesForMessages: load scheduled");
                                        final ece eceVar = new ece();
                                        eceVar.peer = r18.getMessagesController().n1(j4);
                                        eceVar.id = (ArrayList) xj6Var4.n(i15);
                                        r7 = r18.getConnectionsManager();
                                        final long j6 = j4;
                                        final yze yzeVar3 = yzeVar;
                                        final xj6 xj6Var8 = xj6Var7;
                                        j = j6;
                                        xj6Var7 = xj6Var8;
                                        yzeVar = yzeVar3;
                                        int sendRequest = r7.sendRequest(eceVar, new RequestDelegate() { // from class: or6
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, final bvb bvbVar) {
                                                Runnable runnable2;
                                                ArrayList<a9c> arrayList13;
                                                ArrayList<a9c> arrayList14;
                                                ebe ebeVar;
                                                yze.a(d2);
                                                if (bvbVar == null) {
                                                    final und undVar = (und) tLObject;
                                                    int i16 = 0;
                                                    int i17 = 0;
                                                    while (true) {
                                                        int size3 = undVar.messages.size();
                                                        arrayList13 = undVar.messages;
                                                        if (i17 >= size3) {
                                                            break;
                                                        }
                                                        if (arrayList13.get(i17) instanceof mgc) {
                                                            undVar.messages.remove(i17);
                                                            i17--;
                                                        }
                                                        i17++;
                                                    }
                                                    int size4 = arrayList13.size();
                                                    ece eceVar2 = eceVar;
                                                    int size5 = eceVar2.id.size();
                                                    final ut6 ut6Var4 = ut6.this;
                                                    final long j7 = j5;
                                                    final long j8 = j6;
                                                    final xj6 xj6Var9 = xj6Var8;
                                                    final boolean z3 = z2;
                                                    if (size4 < size5) {
                                                        if (j7 != 0) {
                                                            z2e z2eVar = new z2e();
                                                            z2eVar.channel = ut6Var4.getMessagesController().j1(j7);
                                                            z2eVar.id = rd7.m1(eceVar2.id);
                                                            ebeVar = z2eVar;
                                                        } else {
                                                            ebe ebeVar2 = new ebe();
                                                            ebeVar2.id = rd7.m1(eceVar2.id);
                                                            ebeVar = ebeVar2;
                                                        }
                                                        ut6Var4.getConnectionsManager().sendRequest(ebeVar, new RequestDelegate() { // from class: is6
                                                            @Override // org.telegram.tgnet.RequestDelegate
                                                            public final void run(TLObject tLObject2, bvb bvbVar2) {
                                                                if (bvbVar != null) {
                                                                    return;
                                                                }
                                                                und undVar2 = (und) tLObject2;
                                                                und undVar3 = undVar;
                                                                undVar3.messages.addAll(undVar2.messages);
                                                                undVar3.users.addAll(undVar2.users);
                                                                undVar3.chats.addAll(undVar2.chats);
                                                                int i18 = 0;
                                                                while (true) {
                                                                    int size6 = undVar3.messages.size();
                                                                    ArrayList<a9c> arrayList15 = undVar3.messages;
                                                                    long j9 = j8;
                                                                    if (i18 >= size6) {
                                                                        n57.c0(arrayList15, j7);
                                                                        uo5.T(undVar3.messages);
                                                                        ArrayList<a9c> arrayList16 = undVar3.messages;
                                                                        ArrayList<w8d> arrayList17 = undVar3.users;
                                                                        ArrayList<jlb> arrayList18 = undVar3.chats;
                                                                        ut6 ut6Var5 = ut6.this;
                                                                        xj6 xj6Var10 = xj6Var9;
                                                                        ut6Var5.o(arrayList16, xj6Var10, arrayList17, arrayList18, j9, false);
                                                                        ut6Var5.getMessagesStorage().s1(undVar3.users, undVar3.chats, true, true);
                                                                        ut6Var5.Y1(xj6Var10, undVar3.messages, z3);
                                                                        return;
                                                                    }
                                                                    a9c a9cVar = arrayList15.get(i18);
                                                                    if (a9cVar.dialog_id == 0) {
                                                                        a9cVar.dialog_id = j9;
                                                                    }
                                                                    i18++;
                                                                }
                                                            }
                                                        });
                                                    } else {
                                                        while (true) {
                                                            int size6 = undVar.messages.size();
                                                            arrayList14 = undVar.messages;
                                                            if (i16 >= size6) {
                                                                break;
                                                            }
                                                            a9c a9cVar = arrayList14.get(i16);
                                                            if (a9cVar.dialog_id == 0) {
                                                                a9cVar.dialog_id = j8;
                                                            }
                                                            i16++;
                                                        }
                                                        n57.c0(arrayList14, j7);
                                                        uo5.T(undVar.messages);
                                                        ut6Var4.o(undVar.messages, xj6Var9, undVar.users, undVar.chats, j8, false);
                                                        ut6Var4.getMessagesStorage().s1(undVar.users, undVar.chats, true, true);
                                                        ut6Var4.Y1(xj6Var9, undVar.messages, z3);
                                                    }
                                                } else {
                                                    yze.c(yzeVar3, "getScheduledMessages error: " + bvbVar.code + " " + bvbVar.text);
                                                }
                                                if (atomicInteger2.decrementAndGet() != 0 || (runnable2 = runnable) == null) {
                                                    return;
                                                }
                                                pm.h3(runnable2);
                                            }
                                        });
                                        if (i14 != 0) {
                                            i = i14;
                                            r18.getConnectionsManager().bindRequestToGuid(sendRequest, i);
                                        } else {
                                            i = i14;
                                        }
                                    } else {
                                        j = j4;
                                        i = i14;
                                        if (j5 != 0) {
                                            final xze d3 = yze.d(yzeVar, "loadReplyMessagesForMessages: load channel messages");
                                            r7 = new z2e();
                                            r7.channel = r18.getMessagesController().j1(j5);
                                            r7.id = rd7.m1((ArrayList) xj6Var4.n(i15));
                                            ?? connectionsManager = r18.getConnectionsManager();
                                            final xj6 xj6Var9 = xj6Var7;
                                            final boolean z3 = z2;
                                            final AtomicInteger atomicInteger3 = atomicInteger2;
                                            final Runnable runnable2 = runnable;
                                            final yze yzeVar4 = yzeVar;
                                            try {
                                                RequestDelegate requestDelegate = new RequestDelegate() { // from class: pr6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(TLObject tLObject, bvb bvbVar) {
                                                        Runnable runnable3;
                                                        ArrayList<a9c> arrayList13;
                                                        long j7;
                                                        yze.a(d3);
                                                        if (bvbVar == null) {
                                                            und undVar = (und) tLObject;
                                                            int i16 = 0;
                                                            while (true) {
                                                                int size3 = undVar.messages.size();
                                                                arrayList13 = undVar.messages;
                                                                j7 = j;
                                                                if (i16 >= size3) {
                                                                    break;
                                                                }
                                                                a9c a9cVar = arrayList13.get(i16);
                                                                if (a9cVar.dialog_id == 0) {
                                                                    a9cVar.dialog_id = j7;
                                                                }
                                                                i16++;
                                                            }
                                                            n57.c0(arrayList13, j5);
                                                            uo5.T(undVar.messages);
                                                            ArrayList<a9c> arrayList14 = undVar.messages;
                                                            ArrayList<w8d> arrayList15 = undVar.users;
                                                            ArrayList<jlb> arrayList16 = undVar.chats;
                                                            ut6 ut6Var4 = ut6.this;
                                                            xj6 xj6Var10 = xj6Var9;
                                                            ut6Var4.o(arrayList14, xj6Var10, arrayList15, arrayList16, j7, false);
                                                            ut6Var4.getMessagesStorage().s1(undVar.users, undVar.chats, true, true);
                                                            ut6Var4.Y1(xj6Var10, undVar.messages, z3);
                                                        } else {
                                                            yze.c(yzeVar4, "channels.getMessages error: " + bvbVar.code + " " + bvbVar.text);
                                                        }
                                                        if (atomicInteger3.decrementAndGet() != 0 || (runnable3 = runnable2) == null) {
                                                            return;
                                                        }
                                                        pm.h3(runnable3);
                                                    }
                                                };
                                                xj6Var7 = xj6Var9;
                                                yzeVar = yzeVar4;
                                                runnable = runnable2;
                                                z2 = z3;
                                                atomicInteger2 = atomicInteger3;
                                                int sendRequest2 = connectionsManager.sendRequest(r7, requestDelegate);
                                                if (i != 0) {
                                                    r18.getConnectionsManager().bindRequestToGuid(sendRequest2, i);
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                runnable = runnable2;
                                            }
                                        } else {
                                            xze d4 = yze.d(yzeVar, "loadReplyMessagesForMessages: load messages");
                                            ebe ebeVar = new ebe();
                                            ebeVar.id = rd7.m1((ArrayList) xj6Var4.n(i15));
                                            ConnectionsManager connectionsManager2 = r18.getConnectionsManager();
                                            yze yzeVar5 = yzeVar;
                                            xj6 xj6Var10 = xj6Var7;
                                            boolean z4 = z2;
                                            AtomicInteger atomicInteger4 = atomicInteger2;
                                            Runnable runnable3 = runnable;
                                            try {
                                                qr6 qr6Var = new qr6((ut6) r18, d4, j, xj6Var10, z4, yzeVar5, atomicInteger4, runnable3);
                                                xj6Var7 = xj6Var10;
                                                yzeVar = yzeVar5;
                                                atomicInteger2 = atomicInteger4;
                                                runnable = runnable3;
                                                z2 = z4;
                                                int sendRequest3 = connectionsManager2.sendRequest(ebeVar, qr6Var);
                                                if (i != 0) {
                                                    r18.getConnectionsManager().bindRequestToGuid(sendRequest3, i);
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                runnable = runnable3;
                                            }
                                        }
                                    }
                                    i15++;
                                    i14 = i;
                                    j4 = j;
                                    r7 = r7;
                                }
                            }
                        }
                        if (runnable != null) {
                            pm.h3(runnable);
                        }
                        xc4.g(e, true);
                        break;
                    }
                } else {
                    yze.c(yzeVar, "loadReplyMessagesForMessages: empty replyMessageOwners");
                    if (atomicInteger.decrementAndGet() == 0 && r7 != 0) {
                        pm.h3(r7);
                    }
                }
                break;
        }
    }

    public /* synthetic */ f26(LaunchActivity launchActivity, String str, klb klbVar, boolean z, String str2, int i, jlb jlbVar, dk3 dk3Var, w8d w8dVar, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = klbVar;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = jlbVar;
        this.w = dk3Var;
        this.x = w8dVar;
        this.d = j;
        this.n = str3;
    }
}
