// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c66 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ c66(rx6 rx6Var, y0c y0cVar, vn6 vn6Var, AtomicInteger atomicInteger, Runnable runnable, int i, z0c z0cVar, vn6 vn6Var2, vn6 vn6Var3, boolean z, long j) {
        this.e = rx6Var;
        this.f = y0cVar;
        this.h = vn6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = z0cVar;
        this.w = vn6Var2;
        this.x = vn6Var3;
        this.c = z;
        this.d = j;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0171 A[Catch: Exception -> 0x039d, TryCatch #1 {Exception -> 0x039d, blocks: (B:20:0x00a7, B:24:0x00ce, B:28:0x023b, B:36:0x01d4, B:37:0x0109, B:39:0x016b, B:41:0x0171, B:43:0x0177, B:45:0x01a8, B:46:0x01ad, B:48:0x01b5, B:50:0x01c4, B:54:0x01ce, B:56:0x013b, B:58:0x01e0, B:60:0x01f4, B:63:0x0206, B:68:0x0212, B:70:0x0218, B:72:0x0227, B:76:0x024d, B:78:0x025d, B:79:0x0265, B:81:0x026b, B:82:0x0276, B:84:0x0285, B:86:0x028f, B:88:0x0295, B:93:0x02d7, B:95:0x02dd, B:97:0x0386, B:109:0x02fb, B:114:0x0335, B:116:0x033b, B:122:0x0347, B:124:0x037f, B:127:0x038e, B:130:0x0399), top: B:19:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ce A[Catch: Exception -> 0x039d, TryCatch #1 {Exception -> 0x039d, blocks: (B:20:0x00a7, B:24:0x00ce, B:28:0x023b, B:36:0x01d4, B:37:0x0109, B:39:0x016b, B:41:0x0171, B:43:0x0177, B:45:0x01a8, B:46:0x01ad, B:48:0x01b5, B:50:0x01c4, B:54:0x01ce, B:56:0x013b, B:58:0x01e0, B:60:0x01f4, B:63:0x0206, B:68:0x0212, B:70:0x0218, B:72:0x0227, B:76:0x024d, B:78:0x025d, B:79:0x0265, B:81:0x026b, B:82:0x0276, B:84:0x0285, B:86:0x028f, B:88:0x0295, B:93:0x02d7, B:95:0x02dd, B:97:0x0386, B:109:0x02fb, B:114:0x0335, B:116:0x033b, B:122:0x0347, B:124:0x037f, B:127:0x038e, B:130:0x0399), top: B:19:0x00a7 }] */
    /* JADX WARN: Type inference failed for: r0v78, types: [zk7] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r1v27, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r28v4, types: [rx6, zg0] */
    /* JADX WARN: Type inference failed for: r2v32, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r5v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.lang.Object, org.telegram.tgnet.TLRPC$Message] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x01ca -> B:36:0x0139). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        c66 c66Var;
        char c;
        Runnable runnable;
        int i;
        z0c z0cVar;
        int i2;
        vn6 vn6Var;
        int i3;
        z0c z0cVar2;
        int i4;
        int i5;
        int i6;
        ?? r5;
        ?? r1;
        z0c z0cVar3;
        z0c z0cVar4;
        c66 c66Var2 = this;
        byte b = c66Var2.a;
        byte b2 = 10;
        Object obj = c66Var2.x;
        Object obj2 = c66Var2.w;
        Object obj3 = c66Var2.s;
        Object obj4 = c66Var2.r;
        Object obj5 = c66Var2.n;
        Object obj6 = c66Var2.h;
        Object obj7 = c66Var2.f;
        Object obj8 = c66Var2.e;
        switch (b) {
            case 0:
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = null;
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                String str = (String) obj7;
                TLRPC.TL_chatAdminRights tL_chatAdminRights3 = (TLRPC.TL_chatAdminRights) obj4;
                String str2 = (String) obj6;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                am3 am3Var = (am3) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                String str3 = (String) obj5;
                String str4 = LaunchActivity.D1;
                if (str != null) {
                    String[] split = str.split("\\+| ");
                    TLRPC.TL_chatAdminRights tL_chatAdminRights4 = new TLRPC.TL_chatAdminRights();
                    for (String str5 : split) {
                        str5.getClass();
                        char c2 = 65535;
                        switch (str5.hashCode()) {
                            case -2110462504:
                                if (str5.equals("ban_users")) {
                                    c2 = 0;
                                    break;
                                }
                                break;
                            case -2095811475:
                                if (str5.equals("anonymous")) {
                                    c2 = 1;
                                    break;
                                }
                                break;
                            case -1654794275:
                                if (str5.equals("change_info")) {
                                    c2 = 2;
                                    break;
                                }
                                break;
                            case -1593320096:
                                if (str5.equals("delete_messages")) {
                                    c = 3;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case -939200543:
                                if (str5.equals("edit_messages")) {
                                    c = 4;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 22162680:
                                if (str5.equals("manage_call")) {
                                    c = 5;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 22169074:
                                if (str5.equals("manage_chat")) {
                                    c = 6;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 106069776:
                                if (str5.equals("other")) {
                                    c = 7;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 323243326:
                                if (str5.equals("manage_topics")) {
                                    c = '\b';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 449085338:
                                if (str5.equals("promote_members")) {
                                    c = '\t';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 632157522:
                                if (str5.equals("invite_users")) {
                                    c2 = '\n';
                                    break;
                                }
                                break;
                            case 703163861:
                                if (str5.equals("manage_topic")) {
                                    c = 11;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 758599179:
                                if (str5.equals("post_messages")) {
                                    c = '\f';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 1357805750:
                                if (str5.equals("pin_messages")) {
                                    c = '\r';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 1529816162:
                                if (str5.equals("add_admins")) {
                                    c = 14;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 1542893206:
                                if (str5.equals("restrict_members")) {
                                    c = 15;
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 1641337725:
                                if (str5.equals("manage_video_chats")) {
                                    c = 16;
                                    c2 = c;
                                    break;
                                }
                                break;
                        }
                        switch (c2) {
                            case 0:
                            case 15:
                                tL_chatAdminRights4.ban_users = true;
                                break;
                            case 1:
                                tL_chatAdminRights4.anonymous = true;
                                break;
                            case 2:
                                tL_chatAdminRights4.change_info = true;
                                break;
                            case 3:
                                tL_chatAdminRights4.delete_messages = true;
                                break;
                            case 4:
                                tL_chatAdminRights4.edit_messages = true;
                                break;
                            case 5:
                            case 16:
                                tL_chatAdminRights4.manage_call = true;
                                break;
                            case 6:
                            case 7:
                                tL_chatAdminRights4.other = true;
                                break;
                            case '\b':
                            case 11:
                                tL_chatAdminRights4.manage_topics = true;
                                break;
                            case '\t':
                            case 14:
                                tL_chatAdminRights4.add_admins = true;
                                break;
                            case '\n':
                                tL_chatAdminRights4.invite_users = true;
                                break;
                            case '\f':
                                tL_chatAdminRights4.post_messages = true;
                                break;
                            case '\r':
                                tL_chatAdminRights4.pin_messages = true;
                                break;
                        }
                    }
                    tL_chatAdminRights = tL_chatAdminRights4;
                } else {
                    tL_chatAdminRights = null;
                }
                if (tL_chatAdminRights == null) {
                    if (tL_chatAdminRights3 == null) {
                        c66Var = this;
                    }
                    c66Var = this;
                    tL_chatAdminRights2 = tL_chatAdminRights3;
                } else if (tL_chatAdminRights3 == null) {
                    c66Var = this;
                    tL_chatAdminRights2 = tL_chatAdminRights;
                } else {
                    tL_chatAdminRights3.change_info = tL_chatAdminRights.change_info || tL_chatAdminRights3.change_info;
                    tL_chatAdminRights3.post_messages = tL_chatAdminRights.post_messages || tL_chatAdminRights3.post_messages;
                    tL_chatAdminRights3.edit_messages = tL_chatAdminRights.edit_messages || tL_chatAdminRights3.edit_messages;
                    tL_chatAdminRights3.add_admins = tL_chatAdminRights.add_admins || tL_chatAdminRights3.add_admins;
                    tL_chatAdminRights3.delete_messages = tL_chatAdminRights.delete_messages || tL_chatAdminRights3.delete_messages;
                    tL_chatAdminRights3.ban_users = tL_chatAdminRights.ban_users || tL_chatAdminRights3.ban_users;
                    tL_chatAdminRights3.invite_users = tL_chatAdminRights.invite_users || tL_chatAdminRights3.invite_users;
                    tL_chatAdminRights3.pin_messages = tL_chatAdminRights.pin_messages || tL_chatAdminRights3.pin_messages;
                    tL_chatAdminRights3.manage_call = tL_chatAdminRights.manage_call || tL_chatAdminRights3.manage_call;
                    tL_chatAdminRights3.anonymous = tL_chatAdminRights.anonymous || tL_chatAdminRights3.anonymous;
                    tL_chatAdminRights3.other = tL_chatAdminRights.other || tL_chatAdminRights3.other;
                    c66Var = this;
                    tL_chatAdminRights2 = tL_chatAdminRights3;
                }
                boolean z = c66Var.c;
                int i7 = c66Var.b;
                if (!z || tL_chatAdminRights != null || TextUtils.isEmpty(str2)) {
                    of2 of2Var = new of2(user.id, -c66Var.d, tL_chatAdminRights2, null, null, str3, 2, true, !z, str2);
                    of2Var.Y0 = new i76(am3Var, i7);
                    ((ActionBarLayout) launchActivity.N()).S(of2Var, false);
                    break;
                } else {
                    li7.s1(launchActivity.P).k(chat.id, user, str2, am3Var, true, new ou6((Object) launchActivity, i7, (Object) chat, (Object) am3Var, (byte) 29), null);
                    break;
                }
                break;
            case 1:
                final ?? r28 = (rx6) obj8;
                vn6 vn6Var2 = (vn6) obj6;
                AtomicInteger atomicInteger = (AtomicInteger) obj5;
                ?? r10 = (Runnable) obj4;
                int i8 = c66Var2.b;
                z0c z0cVar5 = (z0c) obj3;
                vn6 vn6Var3 = (vn6) obj2;
                vn6 vn6Var4 = (vn6) obj;
                z0c.a((y0c) obj7);
                try {
                    r28.getMessagesController().O1().k.c(vn6Var2, new jn6(atomicInteger, (Object) r10, b2), i8, true, z0cVar5);
                    int i9 = i8;
                    z0c z0cVar6 = z0cVar5;
                    if (vn6Var3.i()) {
                        z0c.c(z0cVar6, "loadReplyMessagesForMessages: empty replyMessageOwners");
                        if (atomicInteger.decrementAndGet() == 0 && r10 != 0) {
                            am.f3(r10);
                        }
                    } else {
                        y0c d = z0c.d(z0cVar6, "loadReplyMessagesForMessages: getting reply messages");
                        ArrayList arrayList = new ArrayList();
                        runnable = r10;
                        try {
                            r10 = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList();
                            int m = vn6Var3.m();
                            int i10 = 0;
                            while (true) {
                                boolean z2 = c66Var2.c;
                                vn6 vn6Var5 = vn6Var4;
                                long j = c66Var2.d;
                                final AtomicInteger atomicInteger2 = atomicInteger;
                                if (i10 < m) {
                                    long j2 = vn6Var3.j(i10);
                                    int i11 = i10;
                                    ArrayList arrayList5 = (ArrayList) vn6Var5.f(-j2);
                                    if (arrayList5 == null) {
                                        i2 = i9;
                                        vn6Var = vn6Var3;
                                        i3 = m;
                                        z0cVar2 = z0cVar6;
                                    } else {
                                        int i12 = 0;
                                        int i13 = 2;
                                        while (i12 < i13) {
                                            vn6 vn6Var6 = vn6Var3;
                                            if (i12 != 1) {
                                                i4 = i12;
                                                i5 = i9;
                                                i6 = m;
                                                SQLiteDatabase sQLiteDatabase = r28.getMessagesStorage().b;
                                                Locale locale = Locale.US;
                                                r5 = 0;
                                                r1 = sQLiteDatabase.queryFinalized("SELECT data, mid, date, uid FROM messages_v2 WHERE mid IN(" + TextUtils.join(",", arrayList5) + ") AND uid = " + j, new Object[0]);
                                                if (r1.next()) {
                                                }
                                            } else if (z2) {
                                                SQLiteDatabase sQLiteDatabase2 = r28.getMessagesStorage().b;
                                                Locale locale2 = Locale.US;
                                                i4 = i12;
                                                String join = TextUtils.join(",", arrayList5);
                                                i6 = m;
                                                StringBuilder sb = new StringBuilder();
                                                i5 = i9;
                                                sb.append("SELECT data, mid, date, uid FROM scheduled_messages_v2 WHERE mid IN(");
                                                sb.append(join);
                                                sb.append(") AND uid = ");
                                                sb.append(j);
                                                SQLiteCursor sQLiteCursor = sQLiteDatabase2.queryFinalized(sb.toString(), new Object[0]);
                                                r5 = 0;
                                                r1 = sQLiteCursor;
                                                if (r1.next()) {
                                                    ?? byteBufferValue = r1.byteBufferValue(r5);
                                                    if (byteBufferValue != 0) {
                                                        ?? TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r5), r5);
                                                        z0cVar4 = z0cVar6;
                                                        TLdeserialize.readAttachPath(byteBufferValue, r28.getUserConfig().n);
                                                        byteBufferValue.reuse();
                                                        TLdeserialize.id = r1.intValue(1);
                                                        TLdeserialize.date = r1.intValue(2);
                                                        TLdeserialize.dialog_id = j;
                                                        zk7.d(TLdeserialize, arrayList3, arrayList4, null);
                                                        arrayList.add(TLdeserialize);
                                                        TLRPC.Peer peer = TLdeserialize.peer_id;
                                                        long j3 = peer != null ? peer.channel_id : 0L;
                                                        ArrayList arrayList6 = (ArrayList) vn6Var5.f(j3);
                                                        if (arrayList6 != null) {
                                                            arrayList6.remove(Integer.valueOf(TLdeserialize.id));
                                                            if (arrayList6.isEmpty()) {
                                                                vn6Var5.l(j3);
                                                            }
                                                        }
                                                    } else {
                                                        z0cVar4 = z0cVar6;
                                                    }
                                                    z0cVar6 = z0cVar4;
                                                    sQLiteCursor = r1;
                                                    r5 = 0;
                                                    r1 = sQLiteCursor;
                                                    if (r1.next()) {
                                                    }
                                                } else {
                                                    z0cVar3 = z0cVar6;
                                                    i13 = 2;
                                                    r1.dispose();
                                                    i12 = i4 + 1;
                                                    m = i6;
                                                    i9 = i5;
                                                    vn6Var3 = vn6Var6;
                                                    z0cVar6 = z0cVar3;
                                                }
                                            } else {
                                                i4 = i12;
                                                i5 = i9;
                                                i6 = m;
                                                z0cVar3 = z0cVar6;
                                                i13 = 2;
                                                i12 = i4 + 1;
                                                m = i6;
                                                i9 = i5;
                                                vn6Var3 = vn6Var6;
                                                z0cVar6 = z0cVar3;
                                            }
                                        }
                                        i2 = i9;
                                        vn6Var = vn6Var3;
                                        i3 = m;
                                        z0cVar2 = z0cVar6;
                                        ArrayList arrayList7 = new ArrayList();
                                        int size = arrayList5.size();
                                        int i14 = 0;
                                        while (i14 < size) {
                                            Object obj9 = arrayList5.get(i14);
                                            i14++;
                                            int intValue = ((Integer) obj9).intValue();
                                            if (ca7.g3(intValue)) {
                                                arrayList7.add(Integer.valueOf(ca7.S(intValue)));
                                            }
                                        }
                                        if (!arrayList7.isEmpty()) {
                                            ArrayList Y = r28.getMessagesStorage().Y(arrayList7, j);
                                            int size2 = Y.size();
                                            int i15 = 0;
                                            while (i15 < size2) {
                                                Object obj10 = Y.get(i15);
                                                i15++;
                                                TLRPC.TL_message b3 = x64.b((TL_ephemeral.EphemeralMessage) obj10);
                                                zk7.d(b3, arrayList3, arrayList4, null);
                                                arrayList.add(b3);
                                            }
                                        }
                                    }
                                    vn6Var4 = vn6Var5;
                                    m = i3;
                                    i9 = i2;
                                    vn6Var3 = vn6Var;
                                    z0cVar6 = z0cVar2;
                                    atomicInteger = atomicInteger2;
                                    i10 = i11 + 1;
                                    c66Var2 = this;
                                } else {
                                    int i16 = i9;
                                    final boolean z3 = z2;
                                    final vn6 vn6Var7 = vn6Var3;
                                    z0c z0cVar7 = z0cVar6;
                                    if (!arrayList3.isEmpty()) {
                                        r28.getMessagesStorage().m0(arrayList3, r10, false);
                                    }
                                    if (!arrayList4.isEmpty()) {
                                        r28.getMessagesStorage().R(TextUtils.join(",", arrayList4), arrayList2);
                                    }
                                    long j4 = j;
                                    r28.n(arrayList, vn6Var7, r10, arrayList2, j4, true);
                                    if (vn6Var5.i()) {
                                        z0c.a(d);
                                        if (atomicInteger2.decrementAndGet() == 0 && runnable != null) {
                                            am.f3(runnable);
                                        }
                                    } else {
                                        z0c.a(d);
                                        int m2 = vn6Var5.m();
                                        int i17 = 0;
                                        while (i17 < m2) {
                                            final long j5 = vn6Var5.j(i17);
                                            if (z3) {
                                                final z0c z0cVar8 = z0cVar7;
                                                final y0c d2 = z0c.d(z0cVar8, "loadReplyMessagesForMessages: load scheduled");
                                                final TLRPC.TL_messages_getScheduledMessages tL_messages_getScheduledMessages = new TLRPC.TL_messages_getScheduledMessages();
                                                tL_messages_getScheduledMessages.peer = r28.getMessagesController().j1(j4);
                                                tL_messages_getScheduledMessages.id = (ArrayList) vn6Var5.n(i17);
                                                ConnectionsManager connectionsManager = r28.getConnectionsManager();
                                                final Runnable runnable2 = runnable;
                                                final boolean z4 = z3;
                                                final vn6 vn6Var8 = vn6Var7;
                                                final long j6 = j4;
                                                try {
                                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: kv6
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                            Runnable runnable3;
                                                            ArrayList<TLRPC.Message> arrayList8;
                                                            ArrayList<TLRPC.Message> arrayList9;
                                                            TLRPC.TL_messages_getMessages tL_messages_getMessages;
                                                            z0c.a(d2);
                                                            if (tL_error == null) {
                                                                final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                                int i18 = 0;
                                                                int i19 = 0;
                                                                while (true) {
                                                                    int size3 = messages_messages.messages.size();
                                                                    arrayList8 = messages_messages.messages;
                                                                    if (i19 >= size3) {
                                                                        break;
                                                                    }
                                                                    if (arrayList8.get(i19) instanceof TLRPC.TL_messageEmpty) {
                                                                        messages_messages.messages.remove(i19);
                                                                        i19--;
                                                                    }
                                                                    i19++;
                                                                }
                                                                int size4 = arrayList8.size();
                                                                TLRPC.TL_messages_getScheduledMessages tL_messages_getScheduledMessages2 = tL_messages_getScheduledMessages;
                                                                int size5 = tL_messages_getScheduledMessages2.id.size();
                                                                final rx6 rx6Var = rx6.this;
                                                                final long j7 = j5;
                                                                final long j8 = j6;
                                                                final vn6 vn6Var9 = vn6Var8;
                                                                final boolean z5 = z4;
                                                                if (size4 < size5) {
                                                                    if (j7 != 0) {
                                                                        TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
                                                                        tL_channels_getMessages.channel = rx6Var.getMessagesController().h1(j7);
                                                                        tL_channels_getMessages.id = tL_messages_getScheduledMessages2.id;
                                                                        tL_messages_getMessages = tL_channels_getMessages;
                                                                    } else {
                                                                        TLRPC.TL_messages_getMessages tL_messages_getMessages2 = new TLRPC.TL_messages_getMessages();
                                                                        tL_messages_getMessages2.id = tL_messages_getScheduledMessages2.id;
                                                                        tL_messages_getMessages = tL_messages_getMessages2;
                                                                    }
                                                                    rx6Var.getConnectionsManager().sendRequest(tL_messages_getMessages, new RequestDelegate() { // from class: fw6
                                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                                                            if (tL_error != null) {
                                                                                return;
                                                                            }
                                                                            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                                                                            TLRPC.messages_Messages messages_messages3 = messages_messages;
                                                                            messages_messages3.messages.addAll(messages_messages2.messages);
                                                                            messages_messages3.users.addAll(messages_messages2.users);
                                                                            messages_messages3.chats.addAll(messages_messages2.chats);
                                                                            int i20 = 0;
                                                                            while (true) {
                                                                                int size6 = messages_messages3.messages.size();
                                                                                ArrayList<TLRPC.Message> arrayList10 = messages_messages3.messages;
                                                                                long j9 = j8;
                                                                                if (i20 >= size6) {
                                                                                    ca7.b0(arrayList10, j7);
                                                                                    us5.T(messages_messages3.messages);
                                                                                    ArrayList<TLRPC.Message> arrayList11 = messages_messages3.messages;
                                                                                    ArrayList<TLRPC.User> arrayList12 = messages_messages3.users;
                                                                                    ArrayList<TLRPC.Chat> arrayList13 = messages_messages3.chats;
                                                                                    rx6 rx6Var2 = rx6.this;
                                                                                    vn6 vn6Var10 = vn6Var9;
                                                                                    rx6Var2.n(arrayList11, vn6Var10, arrayList12, arrayList13, j9, false);
                                                                                    rx6Var2.getMessagesStorage().o1(messages_messages3.users, messages_messages3.chats, true, true);
                                                                                    rx6Var2.X1(vn6Var10, messages_messages3.messages, z5);
                                                                                    return;
                                                                                }
                                                                                TLRPC.Message message = arrayList10.get(i20);
                                                                                if (message.dialog_id == 0) {
                                                                                    message.dialog_id = j9;
                                                                                }
                                                                                i20++;
                                                                            }
                                                                        }
                                                                    });
                                                                } else {
                                                                    while (true) {
                                                                        int size6 = messages_messages.messages.size();
                                                                        arrayList9 = messages_messages.messages;
                                                                        if (i18 >= size6) {
                                                                            break;
                                                                        }
                                                                        TLRPC.Message message = arrayList9.get(i18);
                                                                        if (message.dialog_id == 0) {
                                                                            message.dialog_id = j8;
                                                                        }
                                                                        i18++;
                                                                    }
                                                                    ca7.b0(arrayList9, j7);
                                                                    us5.T(messages_messages.messages);
                                                                    rx6Var.n(messages_messages.messages, vn6Var9, messages_messages.users, messages_messages.chats, j8, false);
                                                                    rx6Var.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
                                                                    rx6Var.X1(vn6Var9, messages_messages.messages, z5);
                                                                }
                                                            } else {
                                                                z0c.c(z0cVar8, "getScheduledMessages error: " + tL_error.code + " " + tL_error.text);
                                                            }
                                                            if (atomicInteger2.decrementAndGet() != 0 || (runnable3 = runnable2) == null) {
                                                                return;
                                                            }
                                                            am.f3(runnable3);
                                                        }
                                                    };
                                                    j4 = j6;
                                                    vn6Var7 = vn6Var8;
                                                    z3 = z4;
                                                    z0cVar = z0cVar8;
                                                    runnable = runnable2;
                                                    int sendRequest = connectionsManager.sendRequest(tL_messages_getScheduledMessages, requestDelegate);
                                                    if (i16 != 0) {
                                                        i = i16;
                                                        r28.getConnectionsManager().bindRequestToGuid(sendRequest, i);
                                                    } else {
                                                        i = i16;
                                                    }
                                                } catch (Exception e) {
                                                    e = e;
                                                    runnable = runnable2;
                                                    if (runnable != null) {
                                                        am.f3(runnable);
                                                    }
                                                    lf4.g(e, true);
                                                    return;
                                                }
                                            } else {
                                                i = i16;
                                                final z0c z0cVar9 = z0cVar7;
                                                if (j5 != 0) {
                                                    final y0c d3 = z0c.d(z0cVar9, "loadReplyMessagesForMessages: load channel messages");
                                                    TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
                                                    tL_channels_getMessages.channel = r28.getMessagesController().h1(j5);
                                                    tL_channels_getMessages.id = (ArrayList) vn6Var5.n(i17);
                                                    ConnectionsManager connectionsManager2 = r28.getConnectionsManager();
                                                    final long j7 = j4;
                                                    final AtomicInteger atomicInteger3 = atomicInteger2;
                                                    final Runnable runnable3 = runnable;
                                                    try {
                                                        RequestDelegate requestDelegate2 = new RequestDelegate() { // from class: lv6
                                                            @Override // org.telegram.tgnet.RequestDelegate
                                                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                                Runnable runnable4;
                                                                ArrayList<TLRPC.Message> arrayList8;
                                                                long j8;
                                                                z0c.a(d3);
                                                                if (tL_error == null) {
                                                                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                                    int i18 = 0;
                                                                    while (true) {
                                                                        int size3 = messages_messages.messages.size();
                                                                        arrayList8 = messages_messages.messages;
                                                                        j8 = j7;
                                                                        if (i18 >= size3) {
                                                                            break;
                                                                        }
                                                                        TLRPC.Message message = arrayList8.get(i18);
                                                                        if (message.dialog_id == 0) {
                                                                            message.dialog_id = j8;
                                                                        }
                                                                        i18++;
                                                                    }
                                                                    ca7.b0(arrayList8, j5);
                                                                    us5.T(messages_messages.messages);
                                                                    ArrayList<TLRPC.Message> arrayList9 = messages_messages.messages;
                                                                    ArrayList<TLRPC.User> arrayList10 = messages_messages.users;
                                                                    ArrayList<TLRPC.Chat> arrayList11 = messages_messages.chats;
                                                                    rx6 rx6Var = rx6.this;
                                                                    vn6 vn6Var9 = vn6Var7;
                                                                    rx6Var.n(arrayList9, vn6Var9, arrayList10, arrayList11, j8, false);
                                                                    rx6Var.getMessagesStorage().o1(messages_messages.users, messages_messages.chats, true, true);
                                                                    rx6Var.X1(vn6Var9, messages_messages.messages, z3);
                                                                } else {
                                                                    z0c.c(z0cVar9, "channels.getMessages error: " + tL_error.code + " " + tL_error.text);
                                                                }
                                                                if (atomicInteger3.decrementAndGet() != 0 || (runnable4 = runnable3) == null) {
                                                                    return;
                                                                }
                                                                am.f3(runnable4);
                                                            }
                                                        };
                                                        j4 = j7;
                                                        z0cVar = z0cVar9;
                                                        runnable = runnable3;
                                                        atomicInteger2 = atomicInteger3;
                                                        int sendRequest2 = connectionsManager2.sendRequest(tL_channels_getMessages, requestDelegate2);
                                                        if (i != 0) {
                                                            r28.getConnectionsManager().bindRequestToGuid(sendRequest2, i);
                                                        }
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        runnable = runnable3;
                                                        if (runnable != null) {
                                                        }
                                                        lf4.g(e, true);
                                                        return;
                                                    }
                                                } else {
                                                    y0c d4 = z0c.d(z0cVar9, "loadReplyMessagesForMessages: load messages");
                                                    TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                                    tL_messages_getMessages.id = (ArrayList) vn6Var5.n(i17);
                                                    ConnectionsManager connectionsManager3 = r28.getConnectionsManager();
                                                    long j8 = j4;
                                                    vn6 vn6Var9 = vn6Var7;
                                                    boolean z5 = z3;
                                                    AtomicInteger atomicInteger4 = atomicInteger2;
                                                    mv6 mv6Var = new mv6((rx6) r28, d4, j8, vn6Var9, z5, z0cVar9, atomicInteger4, runnable);
                                                    j4 = j8;
                                                    z0cVar = z0cVar9;
                                                    atomicInteger2 = atomicInteger4;
                                                    vn6Var7 = vn6Var9;
                                                    z3 = z5;
                                                    int sendRequest3 = connectionsManager3.sendRequest(tL_messages_getMessages, mv6Var);
                                                    if (i != 0) {
                                                        r28.getConnectionsManager().bindRequestToGuid(sendRequest3, i);
                                                    }
                                                }
                                            }
                                            i17++;
                                            i16 = i;
                                            z0cVar7 = z0cVar;
                                        }
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    }
                    break;
                } catch (Exception e4) {
                    e = e4;
                    runnable = r10;
                }
            default:
                q08.d((Context) obj8, c66Var2.b, (TL_stars.TL_starGiftUnique) obj7, c66Var2.d, (TLRPC.TL_textWithEntities) obj6, c66Var2.c, (ewb) obj5, (zza) obj4, (m41) obj3, (a0b) obj2, (b0b) obj);
                break;
        }
    }

    public /* synthetic */ c66(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, ewb ewbVar, zza zzaVar, m41 m41Var, a0b a0bVar, b0b b0bVar) {
        this.e = context;
        this.b = i;
        this.f = tL_starGiftUnique;
        this.d = j;
        this.h = tL_textWithEntities;
        this.c = z;
        this.n = ewbVar;
        this.r = zzaVar;
        this.s = m41Var;
        this.w = a0bVar;
        this.x = b0bVar;
    }

    public /* synthetic */ c66(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, am3 am3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = am3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
