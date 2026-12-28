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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class s76 implements Runnable {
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

    public /* synthetic */ s76(sy6 sy6Var, vne vneVar, xo6 xo6Var, AtomicInteger atomicInteger, Runnable runnable, int i, wne wneVar, xo6 xo6Var2, xo6 xo6Var3, boolean z, long j) {
        this.e = sy6Var;
        this.f = vneVar;
        this.h = xo6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = wneVar;
        this.w = xo6Var2;
        this.x = xo6Var3;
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
    /* JADX WARN: Type inference failed for: r18v1, types: [ph0, sy6] */
    /* JADX WARN: Type inference failed for: r1v21, types: [xl7] */
    /* JADX WARN: Type inference failed for: r1v27, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r5v56, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v59, types: [java.lang.Object, org.telegram.tgnet.TLRPC$Message] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [org.telegram.tgnet.TLMethod, xqd] */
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
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        s76 s76Var;
        char c;
        final Runnable runnable;
        wne wneVar;
        final long j;
        int i;
        int i2;
        int i3;
        xo6 xo6Var;
        ArrayList arrayList;
        int i4;
        int i5;
        ?? r2;
        ?? r0;
        String str;
        ArrayList arrayList2;
        String str2;
        ArrayList arrayList3;
        s76 s76Var2 = this;
        byte b = s76Var2.a;
        Object obj = s76Var2.x;
        Object obj2 = s76Var2.w;
        Object obj3 = s76Var2.s;
        Object obj4 = s76Var2.r;
        Serializable serializable = s76Var2.n;
        Object obj5 = s76Var2.h;
        Object obj6 = s76Var2.f;
        Object obj7 = s76Var2.e;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                String str3 = (String) obj6;
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = (TLRPC.TL_chatAdminRights) obj4;
                String str4 = (String) obj5;
                tub tubVar = (tub) obj3;
                zm3 zm3Var = (zm3) obj2;
                qzc qzcVar = (qzc) obj;
                String str5 = (String) serializable;
                String str6 = LaunchActivity.I1;
                if (str3 != null) {
                    String[] split = str3.split("\\+| ");
                    tL_chatAdminRights = new TLRPC.TL_chatAdminRights();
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
                                tL_chatAdminRights.ban_users = true;
                                break;
                            case 1:
                                tL_chatAdminRights.anonymous = true;
                                break;
                            case 2:
                                tL_chatAdminRights.change_info = true;
                                break;
                            case 3:
                                tL_chatAdminRights.delete_messages = true;
                                break;
                            case 4:
                                tL_chatAdminRights.edit_messages = true;
                                break;
                            case 5:
                            case 16:
                                tL_chatAdminRights.manage_call = true;
                                break;
                            case 6:
                            case 7:
                                tL_chatAdminRights.other = true;
                                break;
                            case '\b':
                            case 11:
                                tL_chatAdminRights.manage_topics = true;
                                break;
                            case '\t':
                            case 14:
                                tL_chatAdminRights.add_admins = true;
                                break;
                            case '\n':
                                tL_chatAdminRights.invite_users = true;
                                break;
                            case '\f':
                                tL_chatAdminRights.post_messages = true;
                                break;
                            case '\r':
                                tL_chatAdminRights.pin_messages = true;
                                break;
                        }
                    }
                } else {
                    tL_chatAdminRights = null;
                }
                if (tL_chatAdminRights == null) {
                    if (tL_chatAdminRights2 == null) {
                        s76Var = this;
                        tL_chatAdminRights2 = null;
                    }
                    s76Var = this;
                } else if (tL_chatAdminRights2 == null) {
                    s76Var = this;
                    tL_chatAdminRights2 = tL_chatAdminRights;
                } else {
                    tL_chatAdminRights2.change_info = tL_chatAdminRights.change_info || tL_chatAdminRights2.change_info;
                    tL_chatAdminRights2.post_messages = tL_chatAdminRights.post_messages || tL_chatAdminRights2.post_messages;
                    tL_chatAdminRights2.edit_messages = tL_chatAdminRights.edit_messages || tL_chatAdminRights2.edit_messages;
                    tL_chatAdminRights2.add_admins = tL_chatAdminRights.add_admins || tL_chatAdminRights2.add_admins;
                    tL_chatAdminRights2.delete_messages = tL_chatAdminRights.delete_messages || tL_chatAdminRights2.delete_messages;
                    tL_chatAdminRights2.ban_users = tL_chatAdminRights.ban_users || tL_chatAdminRights2.ban_users;
                    tL_chatAdminRights2.invite_users = tL_chatAdminRights.invite_users || tL_chatAdminRights2.invite_users;
                    tL_chatAdminRights2.pin_messages = tL_chatAdminRights.pin_messages || tL_chatAdminRights2.pin_messages;
                    tL_chatAdminRights2.manage_call = tL_chatAdminRights.manage_call || tL_chatAdminRights2.manage_call;
                    tL_chatAdminRights2.anonymous = tL_chatAdminRights.anonymous || tL_chatAdminRights2.anonymous;
                    tL_chatAdminRights2.other = tL_chatAdminRights.other || tL_chatAdminRights2.other;
                    s76Var = this;
                }
                boolean z = s76Var.c;
                int i6 = s76Var.b;
                if (!z || tL_chatAdminRights != null || TextUtils.isEmpty(str4)) {
                    lf2 lf2Var = new lf2(qzcVar.id, -s76Var.d, tL_chatAdminRights2, null, null, str5, 2, true, !z, str4);
                    lf2Var.b1 = new q86(zm3Var, i6);
                    ((ActionBarLayout) launchActivity.O()).T(lf2Var, false);
                    break;
                } else {
                    gj7.w1(launchActivity.S).k(tubVar.id, qzcVar, str4, zm3Var, true, new qv6(launchActivity, i6, tubVar, zm3Var, (byte) 29), null);
                    break;
                }
                break;
            default:
                sy6 sy6Var = (sy6) obj7;
                xo6 xo6Var2 = (xo6) obj5;
                AtomicInteger atomicInteger = (AtomicInteger) serializable;
                ?? r7 = (Runnable) obj4;
                int i7 = s76Var2.b;
                wne wneVar2 = (wne) obj3;
                xo6 xo6Var3 = (xo6) obj2;
                xo6 xo6Var4 = (xo6) obj;
                wne.a((vne) obj6);
                try {
                    sy6Var.getMessagesController().S1().k.c(xo6Var2, new vm6(atomicInteger, (Object) r7, (byte) 20), i7, true, wneVar2);
                    wneVar = wneVar2;
                } catch (Exception e) {
                    e = e;
                    runnable = r7;
                }
                if (!xo6Var3.i()) {
                    vne d = wne.d(wneVar, "loadReplyMessagesForMessages: getting reply messages");
                    sy6 sy6Var2 = sy6Var;
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    int m = xo6Var3.m();
                    runnable = r7;
                    int i8 = 0;
                    while (true) {
                        final boolean z2 = s76Var2.c;
                        final AtomicInteger atomicInteger2 = atomicInteger;
                        r7 = s76Var2.d;
                        vne vneVar = d;
                        String str8 = ",";
                        if (i8 < m) {
                            int i9 = m;
                            sy6 sy6Var3 = sy6Var2;
                            try {
                                long j2 = xo6Var3.j(i8);
                                ArrayList arrayList9 = (ArrayList) xo6Var4.f(-j2);
                                if (arrayList9 == null) {
                                    i3 = i7;
                                    i2 = i8;
                                    xo6Var = xo6Var3;
                                    arrayList = arrayList5;
                                } else {
                                    i2 = i8;
                                    int i10 = 2;
                                    for (int i11 = 0; i11 < i10; i11 = i5 + 1) {
                                        xo6 xo6Var5 = xo6Var3;
                                        if (i11 != 1) {
                                            i4 = i7;
                                            i5 = i11;
                                            SQLiteDatabase sQLiteDatabase = sy6Var3.getMessagesStorage().b;
                                            Locale locale = Locale.US;
                                            r2 = 0;
                                            r0 = sQLiteDatabase.queryFinalized("SELECT data, mid, date, uid FROM messages_v2 WHERE mid IN(" + TextUtils.join(str8, arrayList9) + ") AND uid = " + r7, new Object[0]);
                                            if (r0.next()) {
                                            }
                                        } else if (z2) {
                                            SQLiteDatabase sQLiteDatabase2 = sy6Var3.getMessagesStorage().b;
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
                                                    ?? TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r2), r2);
                                                    str2 = str8;
                                                    arrayList3 = arrayList5;
                                                    TLdeserialize.readAttachPath(byteBufferValue, sy6Var3.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    TLdeserialize.id = r0.intValue(1);
                                                    TLdeserialize.date = r0.intValue(2);
                                                    TLdeserialize.dialog_id = r7;
                                                    xl7.d(TLdeserialize, arrayList7, arrayList8, null);
                                                    arrayList4.add(TLdeserialize);
                                                    cic cicVar = TLdeserialize.peer_id;
                                                    long j3 = cicVar != null ? cicVar.channel_id : 0L;
                                                    ArrayList arrayList10 = (ArrayList) xo6Var4.f(j3);
                                                    if (arrayList10 != null) {
                                                        arrayList10.remove(Integer.valueOf(TLdeserialize.id));
                                                        if (arrayList10.isEmpty()) {
                                                            xo6Var4.l(j3);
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
                                                xo6Var3 = xo6Var5;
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
                                            xo6Var3 = xo6Var5;
                                            i7 = i4;
                                            str8 = str;
                                        }
                                    }
                                    i3 = i7;
                                    xo6Var = xo6Var3;
                                    arrayList = arrayList5;
                                    ArrayList arrayList11 = new ArrayList();
                                    int size = arrayList9.size();
                                    int i12 = 0;
                                    while (i12 < size) {
                                        Object obj8 = arrayList9.get(i12);
                                        i12++;
                                        int intValue = ((Integer) obj8).intValue();
                                        if (xa7.s3(intValue)) {
                                            arrayList11.add(Integer.valueOf(xa7.T(intValue)));
                                        }
                                    }
                                    if (!arrayList11.isEmpty()) {
                                        ArrayList Z = sy6Var3.getMessagesStorage().Z(arrayList11, r7);
                                        int size2 = Z.size();
                                        int i13 = 0;
                                        while (i13 < size2) {
                                            Object obj9 = Z.get(i13);
                                            i13++;
                                            TLRPC.TL_message b2 = u74.b((tzb) obj9);
                                            xl7.d(b2, arrayList7, arrayList8, null);
                                            arrayList4.add(b2);
                                        }
                                    }
                                }
                                i8 = i2 + 1;
                                arrayList5 = arrayList;
                                sy6Var2 = sy6Var3;
                                m = i9;
                                xo6Var3 = xo6Var;
                                d = vneVar;
                                atomicInteger = atomicInteger2;
                                i7 = i3;
                                s76Var2 = this;
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } else {
                            int i14 = i7;
                            xo6 xo6Var6 = xo6Var3;
                            final ?? r18 = sy6Var2;
                            ArrayList arrayList12 = arrayList5;
                            if (!arrayList7.isEmpty()) {
                                r18.getMessagesStorage().n0(arrayList7, arrayList12, false);
                            }
                            if (!arrayList8.isEmpty()) {
                                r18.getMessagesStorage().S(TextUtils.join(",", arrayList8), arrayList6);
                            }
                            xo6 xo6Var7 = xo6Var6;
                            r18.o(arrayList4, xo6Var7, arrayList12, arrayList6, r7, true);
                            long j4 = r7;
                            if (xo6Var4.i()) {
                                wne.a(vneVar);
                                if (atomicInteger2.decrementAndGet() == 0 && runnable != null) {
                                    nm.h3(runnable);
                                }
                            } else {
                                wne.a(vneVar);
                                int m2 = xo6Var4.m();
                                int i15 = 0;
                                r7 = r7;
                                while (i15 < m2) {
                                    final long j5 = xo6Var4.j(i15);
                                    if (z2) {
                                        final vne d2 = wne.d(wneVar, "loadReplyMessagesForMessages: load scheduled");
                                        final b0e b0eVar = new b0e();
                                        b0eVar.peer = r18.getMessagesController().n1(j4);
                                        b0eVar.id = (ArrayList) xo6Var4.n(i15);
                                        r7 = r18.getConnectionsManager();
                                        final long j6 = j4;
                                        final wne wneVar3 = wneVar;
                                        final xo6 xo6Var8 = xo6Var7;
                                        j = j6;
                                        xo6Var7 = xo6Var8;
                                        wneVar = wneVar3;
                                        int sendRequest = r7.sendRequest(b0eVar, new RequestDelegate() { // from class: lw6
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                Runnable runnable2;
                                                ArrayList<TLRPC.Message> arrayList13;
                                                ArrayList<TLRPC.Message> arrayList14;
                                                bzd bzdVar;
                                                wne.a(d2);
                                                if (tL_error == null) {
                                                    final pcd pcdVar = (pcd) tLObject;
                                                    int i16 = 0;
                                                    int i17 = 0;
                                                    while (true) {
                                                        int size3 = pcdVar.messages.size();
                                                        arrayList13 = pcdVar.messages;
                                                        if (i17 >= size3) {
                                                            break;
                                                        }
                                                        if (arrayList13.get(i17) instanceof TLRPC.TL_messageEmpty) {
                                                            pcdVar.messages.remove(i17);
                                                            i17--;
                                                        }
                                                        i17++;
                                                    }
                                                    int size4 = arrayList13.size();
                                                    b0e b0eVar2 = b0eVar;
                                                    int size5 = b0eVar2.id.size();
                                                    final sy6 sy6Var4 = sy6.this;
                                                    final long j7 = j5;
                                                    final long j8 = j6;
                                                    final xo6 xo6Var9 = xo6Var8;
                                                    final boolean z3 = z2;
                                                    if (size4 < size5) {
                                                        if (j7 != 0) {
                                                            xqd xqdVar = new xqd();
                                                            xqdVar.channel = sy6Var4.getMessagesController().j1(j7);
                                                            xqdVar.id = gj7.m1(b0eVar2.id);
                                                            bzdVar = xqdVar;
                                                        } else {
                                                            bzd bzdVar2 = new bzd();
                                                            bzdVar2.id = gj7.m1(b0eVar2.id);
                                                            bzdVar = bzdVar2;
                                                        }
                                                        sy6Var4.getConnectionsManager().sendRequest(bzdVar, new RequestDelegate() { // from class: mx6
                                                            @Override // org.telegram.tgnet.RequestDelegate
                                                            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                                                if (tL_error != null) {
                                                                    return;
                                                                }
                                                                pcd pcdVar2 = (pcd) tLObject2;
                                                                pcd pcdVar3 = pcdVar;
                                                                pcdVar3.messages.addAll(pcdVar2.messages);
                                                                pcdVar3.users.addAll(pcdVar2.users);
                                                                pcdVar3.chats.addAll(pcdVar2.chats);
                                                                int i18 = 0;
                                                                while (true) {
                                                                    int size6 = pcdVar3.messages.size();
                                                                    ArrayList<TLRPC.Message> arrayList15 = pcdVar3.messages;
                                                                    long j9 = j8;
                                                                    if (i18 >= size6) {
                                                                        xa7.c0(arrayList15, j7);
                                                                        xt5.T(pcdVar3.messages);
                                                                        ArrayList<TLRPC.Message> arrayList16 = pcdVar3.messages;
                                                                        ArrayList<qzc> arrayList17 = pcdVar3.users;
                                                                        ArrayList<tub> arrayList18 = pcdVar3.chats;
                                                                        sy6 sy6Var5 = sy6.this;
                                                                        xo6 xo6Var10 = xo6Var9;
                                                                        sy6Var5.o(arrayList16, xo6Var10, arrayList17, arrayList18, j9, false);
                                                                        sy6Var5.getMessagesStorage().r1(pcdVar3.users, pcdVar3.chats, true, true);
                                                                        sy6Var5.Y1(xo6Var10, pcdVar3.messages, z3);
                                                                        return;
                                                                    }
                                                                    TLRPC.Message message = arrayList15.get(i18);
                                                                    if (message.dialog_id == 0) {
                                                                        message.dialog_id = j9;
                                                                    }
                                                                    i18++;
                                                                }
                                                            }
                                                        });
                                                    } else {
                                                        while (true) {
                                                            int size6 = pcdVar.messages.size();
                                                            arrayList14 = pcdVar.messages;
                                                            if (i16 >= size6) {
                                                                break;
                                                            }
                                                            TLRPC.Message message = arrayList14.get(i16);
                                                            if (message.dialog_id == 0) {
                                                                message.dialog_id = j8;
                                                            }
                                                            i16++;
                                                        }
                                                        xa7.c0(arrayList14, j7);
                                                        xt5.T(pcdVar.messages);
                                                        sy6Var4.o(pcdVar.messages, xo6Var9, pcdVar.users, pcdVar.chats, j8, false);
                                                        sy6Var4.getMessagesStorage().r1(pcdVar.users, pcdVar.chats, true, true);
                                                        sy6Var4.Y1(xo6Var9, pcdVar.messages, z3);
                                                    }
                                                } else {
                                                    wne.c(wneVar3, "getScheduledMessages error: " + tL_error.code + " " + tL_error.text);
                                                }
                                                if (atomicInteger2.decrementAndGet() != 0 || (runnable2 = runnable) == null) {
                                                    return;
                                                }
                                                nm.h3(runnable2);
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
                                            final vne d3 = wne.d(wneVar, "loadReplyMessagesForMessages: load channel messages");
                                            r7 = new xqd();
                                            r7.channel = r18.getMessagesController().j1(j5);
                                            r7.id = gj7.m1((ArrayList) xo6Var4.n(i15));
                                            ?? connectionsManager = r18.getConnectionsManager();
                                            final xo6 xo6Var9 = xo6Var7;
                                            final boolean z3 = z2;
                                            final AtomicInteger atomicInteger3 = atomicInteger2;
                                            final Runnable runnable2 = runnable;
                                            final wne wneVar4 = wneVar;
                                            try {
                                                RequestDelegate requestDelegate = new RequestDelegate() { // from class: mw6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                        Runnable runnable3;
                                                        ArrayList<TLRPC.Message> arrayList13;
                                                        long j7;
                                                        wne.a(d3);
                                                        if (tL_error == null) {
                                                            pcd pcdVar = (pcd) tLObject;
                                                            int i16 = 0;
                                                            while (true) {
                                                                int size3 = pcdVar.messages.size();
                                                                arrayList13 = pcdVar.messages;
                                                                j7 = j;
                                                                if (i16 >= size3) {
                                                                    break;
                                                                }
                                                                TLRPC.Message message = arrayList13.get(i16);
                                                                if (message.dialog_id == 0) {
                                                                    message.dialog_id = j7;
                                                                }
                                                                i16++;
                                                            }
                                                            xa7.c0(arrayList13, j5);
                                                            xt5.T(pcdVar.messages);
                                                            ArrayList<TLRPC.Message> arrayList14 = pcdVar.messages;
                                                            ArrayList<qzc> arrayList15 = pcdVar.users;
                                                            ArrayList<tub> arrayList16 = pcdVar.chats;
                                                            sy6 sy6Var4 = sy6.this;
                                                            xo6 xo6Var10 = xo6Var9;
                                                            sy6Var4.o(arrayList14, xo6Var10, arrayList15, arrayList16, j7, false);
                                                            sy6Var4.getMessagesStorage().r1(pcdVar.users, pcdVar.chats, true, true);
                                                            sy6Var4.Y1(xo6Var10, pcdVar.messages, z3);
                                                        } else {
                                                            wne.c(wneVar4, "channels.getMessages error: " + tL_error.code + " " + tL_error.text);
                                                        }
                                                        if (atomicInteger3.decrementAndGet() != 0 || (runnable3 = runnable2) == null) {
                                                            return;
                                                        }
                                                        nm.h3(runnable3);
                                                    }
                                                };
                                                xo6Var7 = xo6Var9;
                                                wneVar = wneVar4;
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
                                            vne d4 = wne.d(wneVar, "loadReplyMessagesForMessages: load messages");
                                            bzd bzdVar = new bzd();
                                            bzdVar.id = gj7.m1((ArrayList) xo6Var4.n(i15));
                                            ConnectionsManager connectionsManager2 = r18.getConnectionsManager();
                                            wne wneVar5 = wneVar;
                                            xo6 xo6Var10 = xo6Var7;
                                            boolean z4 = z2;
                                            AtomicInteger atomicInteger4 = atomicInteger2;
                                            Runnable runnable3 = runnable;
                                            try {
                                                nw6 nw6Var = new nw6((sy6) r18, d4, j, xo6Var10, z4, wneVar5, atomicInteger4, runnable3);
                                                xo6Var7 = xo6Var10;
                                                wneVar = wneVar5;
                                                atomicInteger2 = atomicInteger4;
                                                runnable = runnable3;
                                                z2 = z4;
                                                int sendRequest3 = connectionsManager2.sendRequest(bzdVar, nw6Var);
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
                            nm.h3(runnable);
                        }
                        tg4.g(e, true);
                        break;
                    }
                } else {
                    wne.c(wneVar, "loadReplyMessagesForMessages: empty replyMessageOwners");
                    if (atomicInteger.decrementAndGet() == 0 && r7 != 0) {
                        nm.h3(r7);
                    }
                }
                break;
        }
    }

    public /* synthetic */ s76(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, tub tubVar, zm3 zm3Var, qzc qzcVar, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = tubVar;
        this.w = zm3Var;
        this.x = qzcVar;
        this.d = j;
        this.n = str3;
    }
}
