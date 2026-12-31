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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class j46 implements Runnable {
    public final /* synthetic */ byte a = 1;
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

    public /* synthetic */ j46(cw6 cw6Var, tze tzeVar, bm6 bm6Var, AtomicInteger atomicInteger, Runnable runnable, int i, uze uzeVar, bm6 bm6Var2, bm6 bm6Var3, boolean z, long j) {
        this.e = cw6Var;
        this.f = tzeVar;
        this.h = bm6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = uzeVar;
        this.w = bm6Var2;
        this.x = bm6Var3;
        this.c = z;
        this.d = j;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013b A[Catch: Exception -> 0x0377, TryCatch #1 {Exception -> 0x0377, blocks: (B:21:0x00a2, B:25:0x0206, B:33:0x01a2, B:34:0x00d7, B:36:0x0135, B:38:0x013b, B:40:0x0141, B:42:0x0173, B:43:0x0178, B:45:0x0180, B:47:0x018f, B:51:0x019b, B:53:0x0107, B:55:0x01ae, B:57:0x01bf, B:60:0x01d1, B:65:0x01dd, B:67:0x01e3, B:69:0x01f2, B:78:0x021a, B:80:0x0229, B:81:0x0231, B:83:0x0237, B:84:0x0244, B:86:0x025c, B:88:0x0266, B:90:0x026c, B:92:0x02aa, B:94:0x035c, B:99:0x02c5, B:104:0x0307, B:106:0x030d, B:112:0x0319, B:117:0x034f, B:119:0x0355, B:125:0x0368, B:128:0x0373), top: B:20:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019b A[Catch: Exception -> 0x0377, TryCatch #1 {Exception -> 0x0377, blocks: (B:21:0x00a2, B:25:0x0206, B:33:0x01a2, B:34:0x00d7, B:36:0x0135, B:38:0x013b, B:40:0x0141, B:42:0x0173, B:43:0x0178, B:45:0x0180, B:47:0x018f, B:51:0x019b, B:53:0x0107, B:55:0x01ae, B:57:0x01bf, B:60:0x01d1, B:65:0x01dd, B:67:0x01e3, B:69:0x01f2, B:78:0x021a, B:80:0x0229, B:81:0x0231, B:83:0x0237, B:84:0x0244, B:86:0x025c, B:88:0x0266, B:90:0x026c, B:92:0x02aa, B:94:0x035c, B:99:0x02c5, B:104:0x0307, B:106:0x030d, B:112:0x0319, B:117:0x034f, B:119:0x0355, B:125:0x0368, B:128:0x0373), top: B:20:0x00a2 }] */
    /* JADX WARN: Type inference failed for: r0v59, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r0v62, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v71 */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r18v1, types: [cw6, jh0] */
    /* JADX WARN: Type inference failed for: r1v21, types: [wi7] */
    /* JADX WARN: Type inference failed for: r1v27, types: [org.telegram.tgnet.AbstractSerializedData, org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r5v56, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [org.telegram.tgnet.TLMethod, u2e] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v17, types: [org.telegram.tgnet.ConnectionsManager] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9, types: [long] */
    /* JADX WARN: Type inference failed for: r8v55, types: [org.telegram.tgnet.ConnectionsManager] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0196 -> B:33:0x0105). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        jqb jqbVar;
        j46 j46Var;
        char c;
        final Runnable runnable;
        uze uzeVar;
        final long j;
        int i;
        int i2;
        int i3;
        bm6 bm6Var;
        ArrayList arrayList;
        int i4;
        int i5;
        ?? r2;
        ?? r0;
        String str;
        ArrayList arrayList2;
        String str2;
        ArrayList arrayList3;
        j46 j46Var2 = this;
        byte b = j46Var2.a;
        Object obj = j46Var2.x;
        Object obj2 = j46Var2.w;
        Object obj3 = j46Var2.s;
        Object obj4 = j46Var2.r;
        Serializable serializable = j46Var2.n;
        Object obj5 = j46Var2.h;
        Object obj6 = j46Var2.f;
        Object obj7 = j46Var2.e;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                String str3 = (String) obj6;
                jqb jqbVar2 = (jqb) obj4;
                String str4 = (String) obj5;
                iqb iqbVar = (iqb) obj3;
                jl3 jl3Var = (jl3) obj2;
                s8d s8dVar = (s8d) obj;
                String str5 = (String) serializable;
                String str6 = LaunchActivity.I1;
                if (str3 != null) {
                    String[] split = str3.split("\\+| ");
                    jqbVar = new jqb();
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
                                    c = '\t';
                                    c2 = c;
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
                                jqbVar.ban_users = true;
                                break;
                            case 1:
                                jqbVar.anonymous = true;
                                break;
                            case 2:
                                jqbVar.change_info = true;
                                break;
                            case 3:
                                jqbVar.delete_messages = true;
                                break;
                            case 4:
                                jqbVar.edit_messages = true;
                                break;
                            case 5:
                            case 16:
                                jqbVar.manage_call = true;
                                break;
                            case 6:
                            case 7:
                                jqbVar.other = true;
                                break;
                            case '\b':
                            case 11:
                                jqbVar.manage_topics = true;
                                break;
                            case '\t':
                            case 14:
                                jqbVar.add_admins = true;
                                break;
                            case '\n':
                                jqbVar.invite_users = true;
                                break;
                            case '\f':
                                jqbVar.post_messages = true;
                                break;
                            case '\r':
                                jqbVar.pin_messages = true;
                                break;
                        }
                    }
                } else {
                    jqbVar = null;
                }
                if (jqbVar == null) {
                    if (jqbVar2 == null) {
                        j46Var = this;
                        jqbVar2 = null;
                    }
                    j46Var = this;
                } else if (jqbVar2 == null) {
                    j46Var = this;
                    jqbVar2 = jqbVar;
                } else {
                    jqbVar2.change_info = jqbVar.change_info || jqbVar2.change_info;
                    jqbVar2.post_messages = jqbVar.post_messages || jqbVar2.post_messages;
                    jqbVar2.edit_messages = jqbVar.edit_messages || jqbVar2.edit_messages;
                    jqbVar2.add_admins = jqbVar.add_admins || jqbVar2.add_admins;
                    jqbVar2.delete_messages = jqbVar.delete_messages || jqbVar2.delete_messages;
                    jqbVar2.ban_users = jqbVar.ban_users || jqbVar2.ban_users;
                    jqbVar2.invite_users = jqbVar.invite_users || jqbVar2.invite_users;
                    jqbVar2.pin_messages = jqbVar.pin_messages || jqbVar2.pin_messages;
                    jqbVar2.manage_call = jqbVar.manage_call || jqbVar2.manage_call;
                    jqbVar2.anonymous = jqbVar.anonymous || jqbVar2.anonymous;
                    jqbVar2.other = jqbVar.other || jqbVar2.other;
                    j46Var = this;
                }
                boolean z = j46Var.c;
                int i6 = j46Var.b;
                if (!z || jqbVar != null || TextUtils.isEmpty(str4)) {
                    ce2 ce2Var = new ce2(s8dVar.id, -j46Var.d, jqbVar2, null, null, str5, 2, true, !z, str4);
                    ce2Var.b1 = new i56(jl3Var, i6);
                    ((ActionBarLayout) launchActivity.O()).T(ce2Var, false);
                    break;
                } else {
                    gg7.w1(launchActivity.S).k(iqbVar.id, s8dVar, str4, jl3Var, true, new jt6(launchActivity, i6, iqbVar, jl3Var, (byte) 29), null);
                    break;
                }
                break;
            default:
                cw6 cw6Var = (cw6) obj7;
                bm6 bm6Var2 = (bm6) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                ?? r7 = (Runnable) obj4;
                int i7 = j46Var2.b;
                uze uzeVar2 = (uze) obj3;
                bm6 bm6Var3 = (bm6) obj2;
                bm6 bm6Var4 = (bm6) obj;
                uze.a((tze) obj6);
                try {
                    cw6Var.getMessagesController().S1().k.c(bm6Var2, new mj6(atomicInteger, (Object) r7, (byte) 22), i7, true, uzeVar2);
                    uzeVar = uzeVar2;
                } catch (Exception e) {
                    e = e;
                    runnable = r7;
                }
                if (!bm6Var3.i()) {
                    tze d = uze.d(uzeVar, "loadReplyMessagesForMessages: getting reply messages");
                    cw6 cw6Var2 = cw6Var;
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    int m = bm6Var3.m();
                    runnable = r7;
                    int i8 = 0;
                    while (true) {
                        final boolean z2 = j46Var2.c;
                        final AtomicInteger atomicInteger2 = atomicInteger;
                        r7 = j46Var2.d;
                        tze tzeVar = d;
                        String str8 = ",";
                        if (i8 < m) {
                            int i9 = m;
                            cw6 cw6Var3 = cw6Var2;
                            try {
                                long j2 = bm6Var3.j(i8);
                                ArrayList arrayList9 = (ArrayList) bm6Var4.f(-j2);
                                if (arrayList9 == null) {
                                    i3 = i7;
                                    i2 = i8;
                                    bm6Var = bm6Var3;
                                    arrayList = arrayList5;
                                } else {
                                    i2 = i8;
                                    int i10 = 2;
                                    for (int i11 = 0; i11 < i10; i11 = i5 + 1) {
                                        bm6 bm6Var5 = bm6Var3;
                                        if (i11 != 1) {
                                            i4 = i7;
                                            i5 = i11;
                                            SQLiteDatabase sQLiteDatabase = cw6Var3.getMessagesStorage().b;
                                            Locale locale = Locale.US;
                                            r2 = 0;
                                            r0 = sQLiteDatabase.queryFinalized("SELECT data, mid, date, uid FROM messages_v2 WHERE mid IN(" + TextUtils.join(str8, arrayList9) + ") AND uid = " + r7, new Object[0]);
                                            if (r0.next()) {
                                            }
                                        } else if (z2) {
                                            SQLiteDatabase sQLiteDatabase2 = cw6Var3.getMessagesStorage().b;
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
                                                    fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r2), r2);
                                                    str2 = str8;
                                                    arrayList3 = arrayList5;
                                                    kvd.b(TLdeserialize, byteBufferValue, cw6Var3.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    TLdeserialize.id = r0.intValue(1);
                                                    TLdeserialize.date = r0.intValue(2);
                                                    TLdeserialize.dialog_id = r7;
                                                    wi7.d(TLdeserialize, arrayList7, arrayList8, null);
                                                    arrayList4.add(TLdeserialize);
                                                    bnc bncVar = TLdeserialize.peer_id;
                                                    long j3 = bncVar != null ? bncVar.channel_id : 0L;
                                                    ArrayList arrayList10 = (ArrayList) bm6Var4.f(j3);
                                                    if (arrayList10 != null) {
                                                        arrayList10.remove(Integer.valueOf(TLdeserialize.id));
                                                        if (arrayList10.isEmpty()) {
                                                            bm6Var4.l(j3);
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
                                                bm6Var3 = bm6Var5;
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
                                            bm6Var3 = bm6Var5;
                                            i7 = i4;
                                            str8 = str;
                                        }
                                    }
                                    i3 = i7;
                                    bm6Var = bm6Var3;
                                    arrayList = arrayList5;
                                    ArrayList arrayList11 = new ArrayList();
                                    int size = arrayList9.size();
                                    int i12 = 0;
                                    while (i12 < size) {
                                        Object obj8 = arrayList9.get(i12);
                                        i12++;
                                        int intValue = ((Integer) obj8).intValue();
                                        if (z77.t3(intValue)) {
                                            arrayList11.add(Integer.valueOf(z77.T(intValue)));
                                        }
                                    }
                                    if (!arrayList11.isEmpty()) {
                                        ArrayList a0 = cw6Var3.getMessagesStorage().a0(arrayList11, r7);
                                        int size2 = a0.size();
                                        int i13 = 0;
                                        while (i13 < size2) {
                                            Object obj9 = a0.get(i13);
                                            i13++;
                                            thc b2 = u54.b((fxb) obj9);
                                            wi7.d(b2, arrayList7, arrayList8, null);
                                            arrayList4.add(b2);
                                        }
                                    }
                                }
                                i8 = i2 + 1;
                                arrayList5 = arrayList;
                                cw6Var2 = cw6Var3;
                                m = i9;
                                bm6Var3 = bm6Var;
                                d = tzeVar;
                                atomicInteger = atomicInteger2;
                                i7 = i3;
                                j46Var2 = this;
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } else {
                            int i14 = i7;
                            bm6 bm6Var6 = bm6Var3;
                            final ?? r18 = cw6Var2;
                            ArrayList arrayList12 = arrayList5;
                            if (!arrayList7.isEmpty()) {
                                r18.getMessagesStorage().o0(arrayList7, arrayList12, false);
                            }
                            if (!arrayList8.isEmpty()) {
                                r18.getMessagesStorage().T(TextUtils.join(",", arrayList8), arrayList6);
                            }
                            bm6 bm6Var7 = bm6Var6;
                            r18.o(arrayList4, bm6Var7, arrayList12, arrayList6, r7, true);
                            long j4 = r7;
                            if (bm6Var4.i()) {
                                uze.a(tzeVar);
                                if (atomicInteger2.decrementAndGet() == 0 && runnable != null) {
                                    pm.h3(runnable);
                                }
                            } else {
                                uze.a(tzeVar);
                                int m2 = bm6Var4.m();
                                int i15 = 0;
                                r7 = r7;
                                while (i15 < m2) {
                                    final long j5 = bm6Var4.j(i15);
                                    if (z2) {
                                        final tze d2 = uze.d(uzeVar, "loadReplyMessagesForMessages: load scheduled");
                                        final zbe zbeVar = new zbe();
                                        zbeVar.peer = r18.getMessagesController().n1(j4);
                                        zbeVar.id = (ArrayList) bm6Var4.n(i15);
                                        r7 = r18.getConnectionsManager();
                                        final long j6 = j4;
                                        final uze uzeVar3 = uzeVar;
                                        final bm6 bm6Var8 = bm6Var7;
                                        j = j6;
                                        bm6Var7 = bm6Var8;
                                        uzeVar = uzeVar3;
                                        int sendRequest = r7.sendRequest(zbeVar, new RequestDelegate() { // from class: wt6
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, final jxb jxbVar) {
                                                Runnable runnable2;
                                                ArrayList<fac> arrayList13;
                                                ArrayList<fac> arrayList14;
                                                zae zaeVar;
                                                uze.a(d2);
                                                if (jxbVar == null) {
                                                    final pnd pndVar = (pnd) tLObject;
                                                    int i16 = 0;
                                                    int i17 = 0;
                                                    while (true) {
                                                        int size3 = pndVar.messages.size();
                                                        arrayList13 = pndVar.messages;
                                                        if (i17 >= size3) {
                                                            break;
                                                        }
                                                        if (arrayList13.get(i17) instanceof uhc) {
                                                            pndVar.messages.remove(i17);
                                                            i17--;
                                                        }
                                                        i17++;
                                                    }
                                                    int size4 = arrayList13.size();
                                                    zbe zbeVar2 = zbeVar;
                                                    int size5 = zbeVar2.id.size();
                                                    final cw6 cw6Var4 = cw6.this;
                                                    final long j7 = j5;
                                                    final long j8 = j6;
                                                    final bm6 bm6Var9 = bm6Var8;
                                                    final boolean z3 = z2;
                                                    if (size4 < size5) {
                                                        if (j7 != 0) {
                                                            u2e u2eVar = new u2e();
                                                            u2eVar.channel = cw6Var4.getMessagesController().j1(j7);
                                                            u2eVar.id = gg7.m1(zbeVar2.id);
                                                            zaeVar = u2eVar;
                                                        } else {
                                                            zae zaeVar2 = new zae();
                                                            zaeVar2.id = gg7.m1(zbeVar2.id);
                                                            zaeVar = zaeVar2;
                                                        }
                                                        cw6Var4.getConnectionsManager().sendRequest(zaeVar, new RequestDelegate() { // from class: qu6
                                                            @Override // org.telegram.tgnet.RequestDelegate
                                                            public final void run(TLObject tLObject2, jxb jxbVar2) {
                                                                if (jxbVar != null) {
                                                                    return;
                                                                }
                                                                pnd pndVar2 = (pnd) tLObject2;
                                                                pnd pndVar3 = pndVar;
                                                                pndVar3.messages.addAll(pndVar2.messages);
                                                                pndVar3.users.addAll(pndVar2.users);
                                                                pndVar3.chats.addAll(pndVar2.chats);
                                                                int i18 = 0;
                                                                while (true) {
                                                                    int size6 = pndVar3.messages.size();
                                                                    ArrayList<fac> arrayList15 = pndVar3.messages;
                                                                    long j9 = j8;
                                                                    if (i18 >= size6) {
                                                                        z77.c0(arrayList15, j7);
                                                                        sq5.T(pndVar3.messages);
                                                                        ArrayList<fac> arrayList16 = pndVar3.messages;
                                                                        ArrayList<s8d> arrayList17 = pndVar3.users;
                                                                        ArrayList<iqb> arrayList18 = pndVar3.chats;
                                                                        cw6 cw6Var5 = cw6.this;
                                                                        bm6 bm6Var10 = bm6Var9;
                                                                        cw6Var5.o(arrayList16, bm6Var10, arrayList17, arrayList18, j9, false);
                                                                        cw6Var5.getMessagesStorage().s1(pndVar3.users, pndVar3.chats, true, true);
                                                                        cw6Var5.Y1(bm6Var10, pndVar3.messages, z3);
                                                                        return;
                                                                    }
                                                                    fac facVar = arrayList15.get(i18);
                                                                    if (facVar.dialog_id == 0) {
                                                                        facVar.dialog_id = j9;
                                                                    }
                                                                    i18++;
                                                                }
                                                            }
                                                        });
                                                    } else {
                                                        while (true) {
                                                            int size6 = pndVar.messages.size();
                                                            arrayList14 = pndVar.messages;
                                                            if (i16 >= size6) {
                                                                break;
                                                            }
                                                            fac facVar = arrayList14.get(i16);
                                                            if (facVar.dialog_id == 0) {
                                                                facVar.dialog_id = j8;
                                                            }
                                                            i16++;
                                                        }
                                                        z77.c0(arrayList14, j7);
                                                        sq5.T(pndVar.messages);
                                                        cw6Var4.o(pndVar.messages, bm6Var9, pndVar.users, pndVar.chats, j8, false);
                                                        cw6Var4.getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                                                        cw6Var4.Y1(bm6Var9, pndVar.messages, z3);
                                                    }
                                                } else {
                                                    uze.c(uzeVar3, "getScheduledMessages error: " + jxbVar.code + " " + jxbVar.text);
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
                                            final tze d3 = uze.d(uzeVar, "loadReplyMessagesForMessages: load channel messages");
                                            r7 = new u2e();
                                            r7.channel = r18.getMessagesController().j1(j5);
                                            r7.id = gg7.m1((ArrayList) bm6Var4.n(i15));
                                            ?? connectionsManager = r18.getConnectionsManager();
                                            final bm6 bm6Var9 = bm6Var7;
                                            final boolean z3 = z2;
                                            final AtomicInteger atomicInteger3 = atomicInteger2;
                                            final Runnable runnable2 = runnable;
                                            final uze uzeVar4 = uzeVar;
                                            try {
                                                RequestDelegate requestDelegate = new RequestDelegate() { // from class: xt6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(TLObject tLObject, jxb jxbVar) {
                                                        Runnable runnable3;
                                                        ArrayList<fac> arrayList13;
                                                        long j7;
                                                        uze.a(d3);
                                                        if (jxbVar == null) {
                                                            pnd pndVar = (pnd) tLObject;
                                                            int i16 = 0;
                                                            while (true) {
                                                                int size3 = pndVar.messages.size();
                                                                arrayList13 = pndVar.messages;
                                                                j7 = j;
                                                                if (i16 >= size3) {
                                                                    break;
                                                                }
                                                                fac facVar = arrayList13.get(i16);
                                                                if (facVar.dialog_id == 0) {
                                                                    facVar.dialog_id = j7;
                                                                }
                                                                i16++;
                                                            }
                                                            z77.c0(arrayList13, j5);
                                                            sq5.T(pndVar.messages);
                                                            ArrayList<fac> arrayList14 = pndVar.messages;
                                                            ArrayList<s8d> arrayList15 = pndVar.users;
                                                            ArrayList<iqb> arrayList16 = pndVar.chats;
                                                            cw6 cw6Var4 = cw6.this;
                                                            bm6 bm6Var10 = bm6Var9;
                                                            cw6Var4.o(arrayList14, bm6Var10, arrayList15, arrayList16, j7, false);
                                                            cw6Var4.getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                                                            cw6Var4.Y1(bm6Var10, pndVar.messages, z3);
                                                        } else {
                                                            uze.c(uzeVar4, "channels.getMessages error: " + jxbVar.code + " " + jxbVar.text);
                                                        }
                                                        if (atomicInteger3.decrementAndGet() != 0 || (runnable3 = runnable2) == null) {
                                                            return;
                                                        }
                                                        pm.h3(runnable3);
                                                    }
                                                };
                                                bm6Var7 = bm6Var9;
                                                uzeVar = uzeVar4;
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
                                            tze d4 = uze.d(uzeVar, "loadReplyMessagesForMessages: load messages");
                                            zae zaeVar = new zae();
                                            zaeVar.id = gg7.m1((ArrayList) bm6Var4.n(i15));
                                            ConnectionsManager connectionsManager2 = r18.getConnectionsManager();
                                            uze uzeVar5 = uzeVar;
                                            bm6 bm6Var10 = bm6Var7;
                                            boolean z4 = z2;
                                            AtomicInteger atomicInteger4 = atomicInteger2;
                                            Runnable runnable3 = runnable;
                                            try {
                                                yt6 yt6Var = new yt6((cw6) r18, d4, j, bm6Var10, z4, uzeVar5, atomicInteger4, runnable3);
                                                bm6Var7 = bm6Var10;
                                                uzeVar = uzeVar5;
                                                atomicInteger2 = atomicInteger4;
                                                runnable = runnable3;
                                                z2 = z4;
                                                int sendRequest3 = connectionsManager2.sendRequest(zaeVar, yt6Var);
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
                        qe4.g(e, true);
                        break;
                    }
                } else {
                    uze.c(uzeVar, "loadReplyMessagesForMessages: empty replyMessageOwners");
                    if (atomicInteger.decrementAndGet() == 0 && r7 != 0) {
                        pm.h3(r7);
                    }
                }
                break;
        }
    }

    public /* synthetic */ j46(LaunchActivity launchActivity, String str, jqb jqbVar, boolean z, String str2, int i, iqb iqbVar, jl3 jl3Var, s8d s8dVar, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = jqbVar;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = iqbVar;
        this.w = jl3Var;
        this.x = s8dVar;
        this.d = j;
        this.n = str3;
    }
}
