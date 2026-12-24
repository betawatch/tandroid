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
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tlgen.TLMethod_channels_getMessages;
import org.telegram.tlgen.TLMethod_messages_getMessages;
import org.telegram.tlgen.TLMethod_messages_getScheduledMessages;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t76 implements Runnable {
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

    public /* synthetic */ t76(uz6 uz6Var, r5c r5cVar, kp6 kp6Var, AtomicInteger atomicInteger, Runnable runnable, int i, s5c s5cVar, kp6 kp6Var2, kp6 kp6Var3, boolean z, long j) {
        this.e = uz6Var;
        this.f = r5cVar;
        this.h = kp6Var;
        this.n = atomicInteger;
        this.r = runnable;
        this.b = i;
        this.s = s5cVar;
        this.w = kp6Var2;
        this.x = kp6Var3;
        this.c = z;
        this.d = j;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013d A[Catch: Exception -> 0x0384, TryCatch #1 {Exception -> 0x0384, blocks: (B:20:0x009e, B:25:0x020b, B:33:0x01a4, B:34:0x00d5, B:36:0x0137, B:38:0x013d, B:40:0x0143, B:42:0x0175, B:43:0x017a, B:45:0x0182, B:47:0x0191, B:51:0x019d, B:53:0x0107, B:55:0x01b1, B:57:0x01c4, B:60:0x01d6, B:65:0x01e2, B:67:0x01e8, B:69:0x01f7, B:78:0x021f, B:80:0x022c, B:81:0x0234, B:83:0x023a, B:84:0x0247, B:86:0x0262, B:88:0x026c, B:90:0x0272, B:92:0x02b5, B:94:0x0366, B:99:0x02d3, B:104:0x0315, B:106:0x031b, B:112:0x0327, B:117:0x0359, B:119:0x035f, B:125:0x0375, B:128:0x0380), top: B:19:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019d A[Catch: Exception -> 0x0384, TryCatch #1 {Exception -> 0x0384, blocks: (B:20:0x009e, B:25:0x020b, B:33:0x01a4, B:34:0x00d5, B:36:0x0137, B:38:0x013d, B:40:0x0143, B:42:0x0175, B:43:0x017a, B:45:0x0182, B:47:0x0191, B:51:0x019d, B:53:0x0107, B:55:0x01b1, B:57:0x01c4, B:60:0x01d6, B:65:0x01e2, B:67:0x01e8, B:69:0x01f7, B:78:0x021f, B:80:0x022c, B:81:0x0234, B:83:0x023a, B:84:0x0247, B:86:0x0262, B:88:0x026c, B:90:0x0272, B:92:0x02b5, B:94:0x0366, B:99:0x02d3, B:104:0x0315, B:106:0x031b, B:112:0x0327, B:117:0x0359, B:119:0x035f, B:125:0x0375, B:128:0x0380), top: B:19:0x009e }] */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.lang.Object, org.telegram.tgnet.TLRPC$Message] */
    /* JADX WARN: Type inference failed for: r1v21, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r6v21, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r8v12, types: [org.telegram.tgnet.ConnectionsManager] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r9v65 */
    /* JADX WARN: Type inference failed for: r9v66, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v72 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x0198 -> B:81:0x0105). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        t76 t76Var;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        char c;
        final Runnable runnable;
        s5c s5cVar;
        final long j;
        final boolean z;
        int i;
        s5c s5cVar2;
        AtomicInteger atomicInteger;
        int i2;
        int i3;
        s5c s5cVar3;
        int i4;
        int i5;
        int i6;
        ?? r9;
        CharSequence charSequence;
        ?? r1;
        s5c s5cVar4;
        CharSequence charSequence2;
        s5c s5cVar5;
        CharSequence charSequence3;
        t76 t76Var2 = this;
        byte b = t76Var2.a;
        byte b2 = 11;
        Object obj = t76Var2.x;
        Object obj2 = t76Var2.w;
        Object obj3 = t76Var2.s;
        Object obj4 = t76Var2.r;
        Serializable serializable = t76Var2.n;
        Object obj5 = t76Var2.h;
        Object obj6 = t76Var2.f;
        Object obj7 = t76Var2.e;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                String str = (String) obj6;
                TLRPC.TL_chatAdminRights tL_chatAdminRights3 = (TLRPC.TL_chatAdminRights) obj4;
                String str2 = (String) obj5;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                om3 om3Var = (om3) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                String str3 = (String) serializable;
                String str4 = LaunchActivity.G1;
                if (str != null) {
                    String[] split = str.split("\\+| ");
                    tL_chatAdminRights = new TLRPC.TL_chatAdminRights();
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
                                    c = '\n';
                                    c2 = c;
                                    break;
                                }
                                break;
                            case 703163861:
                                if (str5.equals("manage_topic")) {
                                    c2 = 11;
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
                    if (tL_chatAdminRights3 == null) {
                        t76Var = this;
                        tL_chatAdminRights2 = null;
                    }
                    t76Var = this;
                    tL_chatAdminRights2 = tL_chatAdminRights3;
                } else if (tL_chatAdminRights3 == null) {
                    t76Var = this;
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
                    t76Var = this;
                    tL_chatAdminRights2 = tL_chatAdminRights3;
                }
                boolean z2 = t76Var.c;
                int i7 = t76Var.b;
                if (!z2 || tL_chatAdminRights != null || TextUtils.isEmpty(str2)) {
                    xf2 xf2Var = new xf2(user.id, -t76Var.d, tL_chatAdminRights2, null, null, str3, 2, true, !z2, str2);
                    xf2Var.Y0 = new x86(om3Var, i7);
                    ((ActionBarLayout) launchActivity.O()).S(xf2Var, false);
                    break;
                } else {
                    pk7.u1(launchActivity.P).k(chat.id, user, str2, om3Var, true, new rw6((Object) launchActivity, i7, (Object) chat, (Object) om3Var, (byte) 29), null);
                    break;
                }
                break;
            default:
                final uz6 uz6Var = (uz6) obj7;
                kp6 kp6Var = (kp6) obj5;
                AtomicInteger atomicInteger2 = (AtomicInteger) serializable;
                ?? r8 = (Runnable) obj4;
                int i8 = t76Var2.b;
                s5c s5cVar6 = (s5c) obj3;
                kp6 kp6Var2 = (kp6) obj2;
                kp6 kp6Var3 = (kp6) obj;
                s5c.a((r5c) obj6);
                try {
                    uz6Var.getMessagesController().Q1().k.c(kp6Var, new xo6(atomicInteger2, (Object) r8, b2), i8, true, s5cVar6);
                    s5cVar = s5cVar6;
                } catch (Exception e) {
                    e = e;
                    runnable = r8;
                }
                if (!kp6Var2.i()) {
                    r5c d = s5c.d(s5cVar, "loadReplyMessagesForMessages: getting reply messages");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    int m = kp6Var2.m();
                    int i9 = 0;
                    Runnable runnable2 = r8;
                    while (true) {
                        r5c r5cVar = d;
                        boolean z3 = t76Var2.c;
                        long j2 = t76Var2.d;
                        runnable = runnable2;
                        r8 = ",";
                        int i10 = i8;
                        if (i9 < m) {
                            try {
                                long j3 = kp6Var2.j(i9);
                                ArrayList arrayList6 = (ArrayList) kp6Var3.f(-j3);
                                kp6 kp6Var4 = kp6Var2;
                                if (arrayList6 == null) {
                                    atomicInteger = atomicInteger2;
                                    i2 = m;
                                    i3 = i9;
                                    s5cVar3 = s5cVar;
                                } else {
                                    int i11 = 0;
                                    int i12 = 2;
                                    CharSequence charSequence4 = r8;
                                    while (i11 < i12) {
                                        AtomicInteger atomicInteger3 = atomicInteger2;
                                        if (i11 != 1) {
                                            i4 = i11;
                                            i5 = m;
                                            i6 = i9;
                                            SQLiteDatabase sQLiteDatabase = uz6Var.getMessagesStorage().b;
                                            Locale locale = Locale.US;
                                            r9 = 0;
                                            r1 = sQLiteDatabase.queryFinalized("SELECT data, mid, date, uid FROM messages_v2 WHERE mid IN(" + TextUtils.join(charSequence4, arrayList6) + ") AND uid = " + j2, new Object[0]);
                                            charSequence = charSequence4;
                                            if (r1.next()) {
                                            }
                                        } else if (z3) {
                                            SQLiteDatabase sQLiteDatabase2 = uz6Var.getMessagesStorage().b;
                                            Locale locale2 = Locale.US;
                                            i4 = i11;
                                            String join = TextUtils.join(charSequence4, arrayList6);
                                            i5 = m;
                                            StringBuilder sb = new StringBuilder();
                                            i6 = i9;
                                            sb.append("SELECT data, mid, date, uid FROM scheduled_messages_v2 WHERE mid IN(");
                                            sb.append(join);
                                            sb.append(") AND uid = ");
                                            sb.append(j2);
                                            SQLiteCursor sQLiteCursor = sQLiteDatabase2.queryFinalized(sb.toString(), new Object[0]);
                                            CharSequence charSequence5 = charSequence4;
                                            r9 = 0;
                                            r1 = sQLiteCursor;
                                            charSequence = charSequence5;
                                            if (r1.next()) {
                                                ?? byteBufferValue = r1.byteBufferValue(r9);
                                                if (byteBufferValue != 0) {
                                                    ?? TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r9), r9);
                                                    s5cVar5 = s5cVar;
                                                    charSequence3 = charSequence;
                                                    TLdeserialize.readAttachPath(byteBufferValue, uz6Var.getUserConfig().n);
                                                    byteBufferValue.reuse();
                                                    TLdeserialize.id = r1.intValue(1);
                                                    TLdeserialize.date = r1.intValue(2);
                                                    TLdeserialize.dialog_id = j2;
                                                    en7.d(TLdeserialize, arrayList4, arrayList5, null);
                                                    arrayList.add(TLdeserialize);
                                                    TLRPC.Peer peer = TLdeserialize.peer_id;
                                                    long j4 = peer != null ? peer.channel_id : 0L;
                                                    ArrayList arrayList7 = (ArrayList) kp6Var3.f(j4);
                                                    if (arrayList7 != null) {
                                                        arrayList7.remove(Integer.valueOf(TLdeserialize.id));
                                                        if (arrayList7.isEmpty()) {
                                                            kp6Var3.l(j4);
                                                        }
                                                    }
                                                } else {
                                                    s5cVar5 = s5cVar;
                                                    charSequence3 = charSequence;
                                                }
                                                s5cVar = s5cVar5;
                                                charSequence5 = charSequence3;
                                                sQLiteCursor = r1;
                                                r9 = 0;
                                                r1 = sQLiteCursor;
                                                charSequence = charSequence5;
                                                if (r1.next()) {
                                                }
                                            } else {
                                                s5cVar4 = s5cVar;
                                                charSequence2 = charSequence;
                                                i12 = 2;
                                                r1.dispose();
                                                i11 = i4 + 1;
                                                s5cVar = s5cVar4;
                                                m = i5;
                                                i9 = i6;
                                                atomicInteger2 = atomicInteger3;
                                                charSequence4 = charSequence2;
                                            }
                                        } else {
                                            i4 = i11;
                                            charSequence2 = charSequence4;
                                            i5 = m;
                                            i6 = i9;
                                            i12 = 2;
                                            s5cVar4 = s5cVar;
                                            i11 = i4 + 1;
                                            s5cVar = s5cVar4;
                                            m = i5;
                                            i9 = i6;
                                            atomicInteger2 = atomicInteger3;
                                            charSequence4 = charSequence2;
                                        }
                                    }
                                    atomicInteger = atomicInteger2;
                                    i2 = m;
                                    i3 = i9;
                                    s5cVar3 = s5cVar;
                                    ArrayList arrayList8 = new ArrayList();
                                    int size = arrayList6.size();
                                    int i13 = 0;
                                    while (i13 < size) {
                                        Object obj8 = arrayList6.get(i13);
                                        i13++;
                                        int intValue = ((Integer) obj8).intValue();
                                        if (fc7.p3(intValue)) {
                                            arrayList8.add(Integer.valueOf(fc7.T(intValue)));
                                        }
                                    }
                                    if (!arrayList8.isEmpty()) {
                                        ArrayList Y = uz6Var.getMessagesStorage().Y(arrayList8, j2);
                                        int size2 = Y.size();
                                        int i14 = 0;
                                        while (i14 < size2) {
                                            Object obj9 = Y.get(i14);
                                            i14++;
                                            TLRPC.TL_message b3 = l74.b((TL_ephemeral.EphemeralMessage) obj9);
                                            en7.d(b3, arrayList4, arrayList5, null);
                                            arrayList.add(b3);
                                        }
                                    }
                                }
                                s5cVar = s5cVar3;
                                m = i2;
                                kp6Var2 = kp6Var4;
                                d = r5cVar;
                                atomicInteger2 = atomicInteger;
                                runnable2 = runnable;
                                i8 = i10;
                                i9 = i3 + 1;
                                t76Var2 = this;
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } else {
                            kp6 kp6Var5 = kp6Var2;
                            s5c s5cVar7 = s5cVar;
                            final AtomicInteger atomicInteger4 = atomicInteger2;
                            if (!arrayList4.isEmpty()) {
                                uz6Var.getMessagesStorage().m0(arrayList4, arrayList2, false);
                            }
                            if (!arrayList5.isEmpty()) {
                                uz6Var.getMessagesStorage().R(TextUtils.join(",", arrayList5), arrayList3);
                            }
                            kp6 kp6Var6 = kp6Var5;
                            uz6Var.o(arrayList, kp6Var6, arrayList2, arrayList3, j2, true);
                            long j5 = j2;
                            if (kp6Var3.i()) {
                                s5c.a(r5cVar);
                                if (atomicInteger4.decrementAndGet() == 0 && runnable != null) {
                                    bm.g3(runnable);
                                }
                            } else {
                                s5c.a(r5cVar);
                                int m2 = kp6Var3.m();
                                int i15 = 0;
                                r8 = r8;
                                while (i15 < m2) {
                                    final long j6 = kp6Var3.j(i15);
                                    if (z3) {
                                        final s5c s5cVar8 = s5cVar7;
                                        final r5c d2 = s5c.d(s5cVar8, "loadReplyMessagesForMessages: load scheduled");
                                        final TLMethod_messages_getScheduledMessages tLMethod_messages_getScheduledMessages = new TLMethod_messages_getScheduledMessages();
                                        tLMethod_messages_getScheduledMessages.peer = uz6Var.getMessagesController().l1(j5);
                                        tLMethod_messages_getScheduledMessages.id = (ArrayList) kp6Var3.n(i15);
                                        ConnectionsManager connectionsManager = uz6Var.getConnectionsManager();
                                        final long j7 = j5;
                                        final kp6 kp6Var7 = kp6Var6;
                                        final boolean z4 = z3;
                                        RequestDelegate requestDelegate = new RequestDelegate() { // from class: lx6
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                Runnable runnable3;
                                                ArrayList<TLRPC.Message> arrayList9;
                                                ArrayList<TLRPC.Message> arrayList10;
                                                TLMethod_messages_getMessages tLMethod_messages_getMessages;
                                                s5c.a(d2);
                                                if (tL_error == null) {
                                                    final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                    int i16 = 0;
                                                    int i17 = 0;
                                                    while (true) {
                                                        int size3 = messages_messages.messages.size();
                                                        arrayList9 = messages_messages.messages;
                                                        if (i17 >= size3) {
                                                            break;
                                                        }
                                                        if (arrayList9.get(i17) instanceof TLRPC.TL_messageEmpty) {
                                                            messages_messages.messages.remove(i17);
                                                            i17--;
                                                        }
                                                        i17++;
                                                    }
                                                    int size4 = arrayList9.size();
                                                    TLMethod_messages_getScheduledMessages tLMethod_messages_getScheduledMessages2 = tLMethod_messages_getScheduledMessages;
                                                    int size5 = tLMethod_messages_getScheduledMessages2.id.size();
                                                    final uz6 uz6Var2 = uz6.this;
                                                    final long j8 = j6;
                                                    final long j9 = j7;
                                                    final kp6 kp6Var8 = kp6Var7;
                                                    final boolean z5 = z4;
                                                    if (size4 < size5) {
                                                        if (j8 != 0) {
                                                            TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
                                                            tLMethod_channels_getMessages.channel = uz6Var2.getMessagesController().h1(j8);
                                                            tLMethod_channels_getMessages.id = pk7.k1(tLMethod_messages_getScheduledMessages2.id);
                                                            tLMethod_messages_getMessages = tLMethod_channels_getMessages;
                                                        } else {
                                                            TLMethod_messages_getMessages tLMethod_messages_getMessages2 = new TLMethod_messages_getMessages();
                                                            tLMethod_messages_getMessages2.id = pk7.k1(tLMethod_messages_getScheduledMessages2.id);
                                                            tLMethod_messages_getMessages = tLMethod_messages_getMessages2;
                                                        }
                                                        uz6Var2.getConnectionsManager().sendRequest(tLMethod_messages_getMessages, new RequestDelegate() { // from class: my6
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
                                                                int i18 = 0;
                                                                while (true) {
                                                                    int size6 = messages_messages3.messages.size();
                                                                    ArrayList<TLRPC.Message> arrayList11 = messages_messages3.messages;
                                                                    long j10 = j9;
                                                                    if (i18 >= size6) {
                                                                        fc7.c0(arrayList11, j8);
                                                                        fu5.T(messages_messages3.messages);
                                                                        ArrayList<TLRPC.Message> arrayList12 = messages_messages3.messages;
                                                                        ArrayList<TLRPC.User> arrayList13 = messages_messages3.users;
                                                                        ArrayList<TLRPC.Chat> arrayList14 = messages_messages3.chats;
                                                                        uz6 uz6Var3 = uz6.this;
                                                                        kp6 kp6Var9 = kp6Var8;
                                                                        uz6Var3.o(arrayList12, kp6Var9, arrayList13, arrayList14, j10, false);
                                                                        uz6Var3.getMessagesStorage().q1(messages_messages3.users, messages_messages3.chats, true, true);
                                                                        uz6Var3.Y1(kp6Var9, messages_messages3.messages, z5);
                                                                        return;
                                                                    }
                                                                    TLRPC.Message message = arrayList11.get(i18);
                                                                    if (message.dialog_id == 0) {
                                                                        message.dialog_id = j10;
                                                                    }
                                                                    i18++;
                                                                }
                                                            }
                                                        });
                                                    } else {
                                                        while (true) {
                                                            int size6 = messages_messages.messages.size();
                                                            arrayList10 = messages_messages.messages;
                                                            if (i16 >= size6) {
                                                                break;
                                                            }
                                                            TLRPC.Message message = arrayList10.get(i16);
                                                            if (message.dialog_id == 0) {
                                                                message.dialog_id = j9;
                                                            }
                                                            i16++;
                                                        }
                                                        fc7.c0(arrayList10, j8);
                                                        fu5.T(messages_messages.messages);
                                                        uz6Var2.o(messages_messages.messages, kp6Var8, messages_messages.users, messages_messages.chats, j9, false);
                                                        uz6Var2.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                                                        uz6Var2.Y1(kp6Var8, messages_messages.messages, z5);
                                                    }
                                                } else {
                                                    s5c.c(s5cVar8, "getScheduledMessages error: " + tL_error.code + " " + tL_error.text);
                                                }
                                                if (atomicInteger4.decrementAndGet() != 0 || (runnable3 = runnable) == null) {
                                                    return;
                                                }
                                                bm.g3(runnable3);
                                            }
                                        };
                                        j = j7;
                                        kp6Var6 = kp6Var7;
                                        z = z4;
                                        s5cVar2 = s5cVar8;
                                        int sendRequest = connectionsManager.sendRequest(tLMethod_messages_getScheduledMessages, requestDelegate);
                                        if (i10 != 0) {
                                            i = i10;
                                            uz6Var.getConnectionsManager().bindRequestToGuid(sendRequest, i);
                                        } else {
                                            i = i10;
                                        }
                                    } else {
                                        j = j5;
                                        final s5c s5cVar9 = s5cVar7;
                                        z = z3;
                                        i = i10;
                                        if (j6 != 0) {
                                            final r5c d3 = s5c.d(s5cVar9, "loadReplyMessagesForMessages: load channel messages");
                                            TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
                                            tLMethod_channels_getMessages.channel = uz6Var.getMessagesController().h1(j6);
                                            tLMethod_channels_getMessages.id = pk7.k1((ArrayList) kp6Var3.n(i15));
                                            r8 = uz6Var.getConnectionsManager();
                                            final kp6 kp6Var8 = kp6Var6;
                                            final AtomicInteger atomicInteger5 = atomicInteger4;
                                            final Runnable runnable3 = runnable;
                                            try {
                                                RequestDelegate requestDelegate2 = new RequestDelegate() { // from class: mx6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                        Runnable runnable4;
                                                        ArrayList<TLRPC.Message> arrayList9;
                                                        long j8;
                                                        s5c.a(d3);
                                                        if (tL_error == null) {
                                                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                                                            int i16 = 0;
                                                            while (true) {
                                                                int size3 = messages_messages.messages.size();
                                                                arrayList9 = messages_messages.messages;
                                                                j8 = j;
                                                                if (i16 >= size3) {
                                                                    break;
                                                                }
                                                                TLRPC.Message message = arrayList9.get(i16);
                                                                if (message.dialog_id == 0) {
                                                                    message.dialog_id = j8;
                                                                }
                                                                i16++;
                                                            }
                                                            fc7.c0(arrayList9, j6);
                                                            fu5.T(messages_messages.messages);
                                                            ArrayList<TLRPC.Message> arrayList10 = messages_messages.messages;
                                                            ArrayList<TLRPC.User> arrayList11 = messages_messages.users;
                                                            ArrayList<TLRPC.Chat> arrayList12 = messages_messages.chats;
                                                            uz6 uz6Var2 = uz6.this;
                                                            kp6 kp6Var9 = kp6Var8;
                                                            uz6Var2.o(arrayList10, kp6Var9, arrayList11, arrayList12, j8, false);
                                                            uz6Var2.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                                                            uz6Var2.Y1(kp6Var9, messages_messages.messages, z);
                                                        } else {
                                                            s5c.c(s5cVar9, "channels.getMessages error: " + tL_error.code + " " + tL_error.text);
                                                        }
                                                        if (atomicInteger5.decrementAndGet() != 0 || (runnable4 = runnable3) == null) {
                                                            return;
                                                        }
                                                        bm.g3(runnable4);
                                                    }
                                                };
                                                kp6Var6 = kp6Var8;
                                                z = z;
                                                s5cVar2 = s5cVar9;
                                                runnable = runnable3;
                                                atomicInteger4 = atomicInteger5;
                                                int sendRequest2 = r8.sendRequest(tLMethod_channels_getMessages, requestDelegate2);
                                                if (i != 0) {
                                                    uz6Var.getConnectionsManager().bindRequestToGuid(sendRequest2, i);
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                runnable = runnable3;
                                            }
                                        } else {
                                            r5c d4 = s5c.d(s5cVar9, "loadReplyMessagesForMessages: load messages");
                                            TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                                            tLMethod_messages_getMessages.id = pk7.k1((ArrayList) kp6Var3.n(i15));
                                            ConnectionsManager connectionsManager2 = uz6Var.getConnectionsManager();
                                            kp6 kp6Var9 = kp6Var6;
                                            AtomicInteger atomicInteger6 = atomicInteger4;
                                            Runnable runnable4 = runnable;
                                            try {
                                                nx6 nx6Var = new nx6(uz6Var, d4, j, kp6Var9, z, s5cVar9, atomicInteger6, runnable4);
                                                kp6Var6 = kp6Var9;
                                                s5cVar2 = s5cVar9;
                                                atomicInteger4 = atomicInteger6;
                                                runnable = runnable4;
                                                int sendRequest3 = connectionsManager2.sendRequest(tLMethod_messages_getMessages, nx6Var);
                                                if (i != 0) {
                                                    uz6Var.getConnectionsManager().bindRequestToGuid(sendRequest3, i);
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                runnable = runnable4;
                                            }
                                        }
                                    }
                                    i15++;
                                    i10 = i;
                                    s5cVar7 = s5cVar2;
                                    j5 = j;
                                    z3 = z;
                                    r8 = r8;
                                }
                            }
                        }
                        if (runnable != null) {
                            bm.g3(runnable);
                        }
                        zf4.g(e, true);
                        break;
                    }
                } else {
                    s5c.c(s5cVar, "loadReplyMessagesForMessages: empty replyMessageOwners");
                    if (atomicInteger2.decrementAndGet() == 0 && r8 != 0) {
                        bm.g3(r8);
                    }
                }
                break;
        }
    }

    public /* synthetic */ t76(LaunchActivity launchActivity, String str, TLRPC.TL_chatAdminRights tL_chatAdminRights, boolean z, String str2, int i, TLRPC.Chat chat, om3 om3Var, TLRPC.User user, long j, String str3) {
        this.e = launchActivity;
        this.f = str;
        this.r = tL_chatAdminRights;
        this.c = z;
        this.h = str2;
        this.b = i;
        this.s = chat;
        this.w = om3Var;
        this.x = user;
        this.d = j;
        this.n = str3;
    }
}
