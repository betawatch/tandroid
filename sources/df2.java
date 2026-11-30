// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ df2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        int i;
        mu1 mu1Var = (mu1) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        cv1 cv1Var = mu1Var.a;
        i = ((e) cv1Var).currentAccount;
        ij.q0(eaa.B(i).p0(arrayList, this.b, false, false, true, 0, 0, null, -1, 0L, cv1Var.j7(), cv1Var.y5), null, cv1Var);
    }

    private final void b() {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        ny1 ny1Var = (ny1) this.d;
        int i = ChatActivityEnterView.X7;
        ny1Var.run();
        t1f.c(chatActivityEnterView.R, this.b);
    }

    private final void c() {
        s12 s12Var = (s12) this.c;
        kqb kqbVar = (kqb) this.d;
        ij.J(s12Var.getContext(), this.b, new a02(s12Var, (byte) 15), kqbVar);
    }

    private final void d() {
        f62 f62Var;
        h62 h62Var = (h62) this.c;
        f62 f62Var2 = (f62) this.d;
        i62 i62Var = h62Var.Q;
        if (!i62Var.r.J1 && h62Var.E == this.b && (f62Var = h62Var.G) == f62Var2) {
            i62Var.K = f62Var;
            i62Var.N = f62Var.a.a;
            i62Var.L = false;
            h62Var.H = 0.0f;
            h62Var.invalidate();
            ValueAnimator valueAnimator = i62Var.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            i62Var.M = ofFloat;
            ofFloat.addUpdateListener(new d62(h62Var, (byte) 1));
            i62Var.M.setDuration(200L);
            i62Var.M.start();
            f62 f62Var3 = i62Var.K;
            RectF e = f62Var3.e(f62Var3.c());
            RectF b = i62Var.K.b();
            i62Var.H = (((i62Var.E - e.left) / e.width()) + 0.5f) / 2.0f;
            i62Var.G = (i62Var.F - e.top) / e.height();
            i62Var.I = b.width();
            i62Var.J = b.height();
            try {
                i62Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void e() {
        kg2 kg2Var = (kg2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        kg2Var.getMessagesController().d0(kg2Var.N, user);
        kg2Var.y0(this.b);
        if (kg2Var.n == null || user == null || !e31.a(kg2Var)) {
            return;
        }
        e31.D(kg2Var, user, kg2Var.n.title).j();
    }

    private final void f() {
        boolean z;
        boolean z2;
        boolean z3;
        yg3 yg3Var = (yg3) this.c;
        xg3 xg3Var = (xg3) this.d;
        s8b s8bVar = yg3Var.s;
        ArrayList arrayList = yg3Var.y;
        dk3 dk3Var = yg3Var.f0;
        if (dk3Var == null || dk3Var.getParentActivity() == null) {
            return;
        }
        int i = xg3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((vg3) arrayList.get(i2)).c;
            if (j != pdc.h(yg3Var.f).n && s8bVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (xg3Var.G && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(xg3Var.F));
            z3 = false;
            z2 = true;
        } else if (xg3Var.G || !s8bVar.K(xg3Var.F)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (s8bVar.J(((vg3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((vg3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((vg3) arrayList.get(i4)).c;
                if (!xg3Var.G && s8bVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == xg3Var.F) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        cfb orCreateStoryViewer = dk3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.t(new jt((Object) yg3Var, this.b, (byte) 13));
        Context context = yg3Var.getContext();
        a9b a = a9b.a(yg3Var.h);
        a.e = new u41((byte) 4, yg3Var, z2);
        a.f = yg3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void g() {
        dk3 dk3Var = (dk3) this.c;
        n30 n30Var = (n30) this.d;
        if (dk3Var.H.bot_admin_rights == null) {
            n30Var.run();
        } else {
            dk3Var.getMessagesController().d5(-this.b, dk3Var.getMessagesController().X1(Long.valueOf(dk3Var.I)), dk3Var.H.bot_admin_rights, null, false, dk3Var, true, true, null, n30Var, new qt2(n30Var, (byte) 24));
        }
    }

    private final void h() {
        vy4 vy4Var = (vy4) this.c;
        gfc gfcVar = (gfc) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        vy4Var.dismiss();
        if (gfcVar != null) {
            gfcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        ha5 ha5Var = (ha5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        ha5Var.getClass();
        TLRPC.Update update = updates.update;
        int i = 0;
        if (update instanceof TL_update.TL_updateNewMessage) {
            TLRPC.Message message = ((TL_update.TL_updateNewMessage) update).message;
            if (message != null && (message.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                i = message.id;
            }
        } else if (update instanceof TL_update.TL_updateMessageID) {
            i = ((TL_update.TL_updateMessageID) update).id;
        } else if (updates.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= updates.updates.size()) {
                    break;
                }
                TLRPC.Update update2 = updates.updates.get(i2);
                if (update2 instanceof TL_update.TL_updateNewMessage) {
                    TLRPC.Message message2 = ((TL_update.TL_updateNewMessage) update2).message;
                    if (message2 != null && (message2.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else {
                    if (update2 instanceof TL_update.TL_updateMessageID) {
                        i = ((TL_update.TL_updateMessageID) update2).id;
                        break;
                    }
                    i2++;
                }
            }
        }
        dd2 dd2Var = ha5Var.T2;
        if (dd2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = dd2Var.k;
        Long valueOf = Long.valueOf(this.b);
        cd2 cd2Var = new cd2();
        cd2Var.a = i;
        cd2Var.b = true;
        cd2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, cd2Var);
        ha5Var.E0(true);
    }

    private final void j() {
        ((jx5) this.c).Gd(this.b, (TLRPC.Chat) this.d);
    }

    private final void k() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            cv1 ga = cv1.ga(l.longValue());
            S.presentFragment(ga);
            TLRPC.Chat M0 = ce7.s1(launchActivity.P).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                gl.e3(new a26(ga, this.b, M0, (byte) 0), 250L);
            }
        }
    }

    private final void l() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        l26 l26Var = (l26) this.d;
        String str = LaunchActivity.C1;
        gl.d3(new lt5((Object) launchActivity, (Object) rg7.a0(launchActivity.P).i0(this.b), (Object) l26Var, (byte) 10));
    }

    private final void m() {
        yd6 yd6Var = (yd6) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (yd6Var.F != null) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            byte b = 0;
            int i = 0;
            while (i < messages_messages.messages.size()) {
                if (!(messages_messages.messages.get(i).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                    messages_messages.messages.remove(i);
                    i--;
                }
                i++;
            }
            yd6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
            yd6Var.getMessagesController().j4(messages_messages.users, false);
            yd6Var.getMessagesController().c4(messages_messages.chats, false);
            ej6 ej6Var = yd6Var.getLocationController().c;
            ArrayList<TLRPC.Message> arrayList = messages_messages.messages;
            long j = this.b;
            ej6Var.k(j, arrayList);
            yd6Var.getNotificationCenter().k(ep7.I4, Long.valueOf(j));
            yd6Var.i0(messages_messages.messages);
            yd6Var.getLocationController().j(yd6Var.m0);
            if (yd6Var.Q0 == null) {
                hd6 hd6Var = new hd6(yd6Var, b);
                yd6Var.Q0 = hd6Var;
                gl.e3(hd6Var, 5000L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x062d  */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        Consumer consumer;
        ArrayList arrayList;
        boolean z;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor2;
        SQLiteCursor queryFinalized;
        String str;
        String str2;
        byte b;
        SparseArray sparseArray;
        String str3;
        String str4;
        SQLiteCursor sQLiteCursor3;
        NativeByteBuffer byteBufferValue;
        SparseArray sparseArray2;
        HashSet hashSet;
        int i;
        ArrayList arrayList3;
        Boolean bool;
        byte b2 = 11;
        int i2 = 2;
        int i3 = 1;
        ?? r9 = 0;
        switch (this.a) {
            case 0:
                ep7.f(((jf2) this.c).currentAccount).k(68, Long.valueOf(this.b), (TLRPC.UserFull) this.d);
                return;
            case 1:
                me6 me6Var = (me6) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                me6Var.H.e(j);
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                int i4 = 0;
                while (i4 < messages_messages.messages.size()) {
                    if (!(messages_messages.messages.get(i4).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                        messages_messages.messages.remove(i4);
                        i4--;
                    }
                    i4++;
                }
                me6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                me6Var.getMessagesController().j4(messages_messages.users, false);
                me6Var.getMessagesController().c4(messages_messages.chats, false);
                me6Var.c.k(j, messages_messages.messages);
                ep7.e().k(ep7.I4, Long.valueOf(j), Integer.valueOf(me6Var.currentAccount));
                return;
            case 2:
                ce7 ce7Var = (ce7) this.c;
                long j2 = this.b;
                TL_update.TL_updateMessageWidgetData tL_updateMessageWidgetData = (TL_update.TL_updateMessageWidgetData) this.d;
                int i5 = ce7Var.currentAccount;
                int i6 = tL_updateMessageWidgetData.msg_id;
                String str5 = tL_updateMessageWidgetData.public_data;
                long j3 = tL_updateMessageWidgetData.public_data_hash;
                String str6 = tL_updateMessageWidgetData.chat_data;
                for (e3d e3dVar : h3d.a.values()) {
                    if (!e3dVar.k && e3dVar.b == i5 && e3dVar.c == j2 && e3dVar.d == i6) {
                        if (str5 != null) {
                            e3dVar.s = j3;
                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = e3dVar.t;
                            if (tL_messageMediaWidget != null) {
                                tL_messageMediaWidget.public_data_hash = j3;
                            }
                        }
                        h3d.a(e3dVar, str6 != null ? h3d.D(str6) : e3dVar.q, str5 != null ? h3d.D(str5) : e3dVar.r);
                    }
                }
                return;
            case 3:
                ce7 ce7Var2 = (ce7) this.c;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.d;
                long j4 = this.b;
                ce7Var2.j4(tL_chatInviteJoinResultWebView.users, false);
                bq0.b(ce7Var2.currentAccount).c(-j4, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 4:
                ce7 ce7Var3 = (ce7) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.d;
                long j5 = this.b;
                ce7Var3.j4(tL_messages_invitedUsers.updates.users, false);
                ce7Var3.c4(tL_messages_invitedUsers.updates.chats, false);
                ij.f(ce7Var3.currentAccount, ce7Var3.M0(Long.valueOf(j5)), tL_messages_invitedUsers);
                return;
            case 5:
                rg7 rg7Var = (rg7) this.c;
                long j6 = this.b;
                Consumer consumer2 = (Consumer) this.d;
                String str7 = ")";
                String str8 = " AND mid IN (";
                try {
                    SQLiteDatabase sQLiteDatabase = rg7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT top_message, data, topic_message, unread_count, max_read_id, unread_mentions, unread_reactions, read_outbox, pinned, total_messages_count, nopaid_messages_exception, unread_poll_votes FROM topics WHERE did = " + j6 + " ORDER BY pinned ASC", new Object[0]);
                    arrayList2 = null;
                    SparseArray sparseArray3 = null;
                    HashSet hashSet2 = null;
                    while (queryFinalized2.next()) {
                        try {
                            if (arrayList2 == null) {
                                try {
                                    try {
                                        ArrayList arrayList4 = new ArrayList();
                                        try {
                                            sparseArray2 = new SparseArray();
                                            hashSet = new HashSet();
                                            arrayList2 = arrayList4;
                                        } catch (Exception e) {
                                            e = e;
                                            consumer = consumer2;
                                            sQLiteCursor = queryFinalized2;
                                            z = i3;
                                            arrayList = arrayList4;
                                            try {
                                                rg7Var.p(e, z);
                                                if (sQLiteCursor != null) {
                                                }
                                                arrayList2 = arrayList;
                                                consumer.x(arrayList2);
                                                return;
                                            } catch (Throwable th) {
                                                th = th;
                                                if (sQLiteCursor != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        sQLiteCursor = queryFinalized2;
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    consumer = consumer2;
                                    arrayList = arrayList2;
                                    sQLiteCursor = queryFinalized2;
                                    z = i3;
                                }
                            } else {
                                sparseArray2 = sparseArray3;
                                hashSet = hashSet2;
                            }
                            try {
                                int intValue = queryFinalized2.intValue(r9);
                                NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(i3);
                                if (byteBufferValue2 != 0) {
                                    i = i3;
                                    try {
                                        TLRPC.TL_forumTopic TLdeserialize = TLRPC.TL_forumTopic.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r9), r9);
                                        if (TLdeserialize != null) {
                                            TLdeserialize.top_message = intValue;
                                            ArrayList arrayList5 = (ArrayList) sparseArray2.get(intValue);
                                            if (arrayList5 == null) {
                                                arrayList3 = new ArrayList();
                                                sparseArray2.put(intValue, arrayList3);
                                            } else {
                                                arrayList3 = arrayList5;
                                            }
                                            arrayList3.add(TLdeserialize);
                                            hashSet.add(Integer.valueOf(intValue));
                                            arrayList2.add(TLdeserialize);
                                            NativeByteBuffer byteBufferValue3 = queryFinalized2.byteBufferValue(i2);
                                            TLdeserialize.topicStartMessage = TLRPC.Message.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                            byteBufferValue3.reuse();
                                            TLdeserialize.unread_count = queryFinalized2.intValue(3);
                                            TLdeserialize.read_inbox_max_id = queryFinalized2.intValue(4);
                                            TLdeserialize.unread_mentions_count = queryFinalized2.intValue(5);
                                            TLdeserialize.unread_reactions_count = queryFinalized2.intValue(6);
                                            TLdeserialize.read_outbox_max_id = queryFinalized2.intValue(7);
                                            int intValue2 = queryFinalized2.intValue(8) - 1;
                                            TLdeserialize.pinnedOrder = intValue2;
                                            TLdeserialize.pinned = intValue2 >= 0 ? i : 0;
                                            TLdeserialize.totalMessagesCount = queryFinalized2.intValue(9);
                                            TLdeserialize.nopaid_messages_exception = queryFinalized2.intValue(10) != 0 ? i : 0;
                                            TLdeserialize.unread_poll_votes_count = queryFinalized2.intValue(11);
                                        }
                                        byteBufferValue2.reuse();
                                    } catch (Exception e3) {
                                        e = e3;
                                        consumer = consumer2;
                                        arrayList = arrayList2;
                                        sQLiteCursor = queryFinalized2;
                                        z = i;
                                        rg7Var.p(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        arrayList2 = arrayList;
                                        consumer.x(arrayList2);
                                        return;
                                    }
                                } else {
                                    i = i3;
                                }
                                sparseArray3 = sparseArray2;
                                hashSet2 = hashSet;
                                i3 = i;
                                i2 = 2;
                                r9 = 0;
                            } catch (Exception e4) {
                                e = e4;
                                i = i3;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            consumer = consumer2;
                            sQLiteCursor2 = queryFinalized2;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteCursor2 = queryFinalized2;
                        }
                    }
                    int i7 = i3;
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ej6 ej6Var = new ej6();
                    ej6 ej6Var2 = new ej6();
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        consumer = consumer2;
                        sQLiteCursor2 = queryFinalized2;
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = rg7Var.b;
                        StringBuilder sb = new StringBuilder();
                        sb.append("SELECT mid, data, replydata FROM messages_v2 WHERE uid = ");
                        sb.append(j6);
                        sb.append(" AND mid IN (");
                        sQLiteCursor2 = queryFinalized2;
                        HashSet hashSet3 = hashSet2;
                        try {
                            try {
                                sb.append(TextUtils.join(",", hashSet3));
                                sb.append(")");
                                String sb2 = sb.toString();
                                consumer = consumer2;
                                int i8 = 0;
                                try {
                                    queryFinalized = sQLiteDatabase2.queryFinalized(sb2, new Object[0]);
                                    while (queryFinalized.next()) {
                                        try {
                                            int intValue3 = queryFinalized.intValue(i8);
                                            NativeByteBuffer byteBufferValue4 = queryFinalized.byteBufferValue(i7);
                                            if (byteBufferValue4 != null) {
                                                arrayList = arrayList2;
                                                try {
                                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                                    if (TLdeserialize2 != null) {
                                                        str3 = str7;
                                                        str4 = str8;
                                                        TLdeserialize2.readAttachPath(byteBufferValue4, pdc.h(rg7Var.currentAccount).n);
                                                    } else {
                                                        str3 = str7;
                                                        str4 = str8;
                                                    }
                                                    byteBufferValue4.reuse();
                                                    hashSet3.remove(Integer.valueOf(intValue3));
                                                    SparseArray sparseArray4 = sparseArray3;
                                                    ArrayList arrayList8 = (ArrayList) sparseArray4.get(intValue3);
                                                    if (arrayList8 != null) {
                                                        for (int i9 = 0; i9 < arrayList8.size(); i9++) {
                                                            ((TLRPC.TL_forumTopic) arrayList8.get(i9)).topMessage = TLdeserialize2;
                                                        }
                                                    }
                                                    rg7.d(TLdeserialize2, arrayList6, arrayList7, null);
                                                    try {
                                                        TLRPC.MessageReplyHeader messageReplyHeader = TLdeserialize2.reply_to;
                                                        if (messageReplyHeader == null || messageReplyHeader.reply_to_msg_id == 0 || !rg7.v0(TLdeserialize2.action)) {
                                                            sQLiteCursor3 = queryFinalized;
                                                            sparseArray3 = sparseArray4;
                                                        } else {
                                                            if (queryFinalized.isNull(2) || (byteBufferValue = queryFinalized.byteBufferValue(2)) == null) {
                                                                sQLiteCursor3 = queryFinalized;
                                                                sparseArray3 = sparseArray4;
                                                            } else {
                                                                TLRPC.Message TLdeserialize3 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                                TLdeserialize2.replyMessage = TLdeserialize3;
                                                                sQLiteCursor3 = queryFinalized;
                                                                sparseArray3 = sparseArray4;
                                                                try {
                                                                    TLdeserialize3.readAttachPath(byteBufferValue, rg7Var.getUserConfig().n);
                                                                    byteBufferValue.reuse();
                                                                    TLRPC.Message message = TLdeserialize2.replyMessage;
                                                                    if (message != null) {
                                                                        rg7.d(message, arrayList6, arrayList7, null);
                                                                    }
                                                                } catch (Exception e6) {
                                                                    e = e6;
                                                                    rg7Var.p(e, true);
                                                                    queryFinalized = sQLiteCursor3;
                                                                    arrayList2 = arrayList;
                                                                    str7 = str3;
                                                                    str8 = str4;
                                                                    i8 = 0;
                                                                    i7 = 1;
                                                                }
                                                            }
                                                            if (TLdeserialize2.replyMessage == null) {
                                                                rg7.c(TLdeserialize2, ej6Var, ej6Var2);
                                                            }
                                                        }
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        sQLiteCursor3 = queryFinalized;
                                                        sparseArray3 = sparseArray4;
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    sQLiteCursor = sQLiteCursor2;
                                                    z = 1;
                                                    rg7Var.p(e, z);
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    arrayList2 = arrayList;
                                                    consumer.x(arrayList2);
                                                    return;
                                                }
                                            } else {
                                                arrayList = arrayList2;
                                                str3 = str7;
                                                str4 = str8;
                                                sQLiteCursor3 = queryFinalized;
                                            }
                                            queryFinalized = sQLiteCursor3;
                                            arrayList2 = arrayList;
                                            str7 = str3;
                                            str8 = str4;
                                            i8 = 0;
                                            i7 = 1;
                                        } catch (Exception e9) {
                                            e = e9;
                                            arrayList = arrayList2;
                                            sQLiteCursor = sQLiteCursor2;
                                            z = 1;
                                            rg7Var.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            arrayList2 = arrayList;
                                            consumer.x(arrayList2);
                                            return;
                                        }
                                    }
                                    arrayList = arrayList2;
                                    str = str7;
                                    str2 = str8;
                                } catch (Exception e10) {
                                    e = e10;
                                    arrayList = arrayList2;
                                    z = 1;
                                    sQLiteCursor = sQLiteCursor2;
                                    rg7Var.p(e, z);
                                    if (sQLiteCursor != null) {
                                    }
                                    arrayList2 = arrayList;
                                    consumer.x(arrayList2);
                                    return;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                consumer = consumer2;
                            }
                            try {
                                queryFinalized.dispose();
                                if (!hashSet3.isEmpty()) {
                                    ?? r8 = 0;
                                    SQLiteCursor queryFinalized3 = rg7Var.b.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = " + j6 + str2 + TextUtils.join(",", hashSet3) + str, new Object[0]);
                                    while (queryFinalized3.next()) {
                                        try {
                                            int intValue4 = queryFinalized3.intValue(r8);
                                            NativeByteBuffer byteBufferValue5 = queryFinalized3.byteBufferValue(1);
                                            if (byteBufferValue5 != 0) {
                                                TLRPC.Message TLdeserialize4 = TLRPC.Message.TLdeserialize(byteBufferValue5, byteBufferValue5.readInt32(r8), r8);
                                                if (TLdeserialize4 != null) {
                                                    TLdeserialize4.readAttachPath(byteBufferValue5, pdc.h(rg7Var.currentAccount).n);
                                                }
                                                byteBufferValue5.reuse();
                                                hashSet3.remove(Integer.valueOf(intValue4));
                                                rg7.d(TLdeserialize4, arrayList6, arrayList7, null);
                                                sparseArray = sparseArray3;
                                                ArrayList arrayList9 = (ArrayList) sparseArray.get(intValue4);
                                                if (arrayList9 != null) {
                                                    for (int i10 = 0; i10 < arrayList9.size(); i10++) {
                                                        ((TLRPC.TL_forumTopic) arrayList9.get(i10)).topMessage = TLdeserialize4;
                                                    }
                                                }
                                            } else {
                                                sparseArray = sparseArray3;
                                            }
                                            sparseArray3 = sparseArray;
                                            r8 = 0;
                                        } catch (Exception e12) {
                                            rg7Var.p(e12, true);
                                        }
                                    }
                                }
                                int size = arrayList.size();
                                int i11 = 0;
                                while (i11 < size) {
                                    ArrayList arrayList10 = arrayList;
                                    Object obj = arrayList10.get(i11);
                                    i11++;
                                    long n = fg3.n(((TLRPC.TL_forumTopic) obj).from_id);
                                    if (n != 0) {
                                        if (n > 0) {
                                            if (!arrayList6.contains(Long.valueOf(n))) {
                                                arrayList6.add(Long.valueOf(n));
                                            }
                                        } else if (!arrayList7.contains(Long.valueOf(n))) {
                                            arrayList7.add(Long.valueOf(n));
                                        }
                                    }
                                    arrayList = arrayList10;
                                }
                                arrayList2 = arrayList;
                                rg7Var.K0(ej6Var, ej6Var2, arrayList6, arrayList7, 0);
                                ArrayList arrayList11 = new ArrayList();
                                ArrayList arrayList12 = new ArrayList();
                                if (!arrayList7.isEmpty()) {
                                    rg7Var.R(TextUtils.join(",", arrayList7), arrayList11);
                                }
                                if (arrayList6.isEmpty()) {
                                    b = 0;
                                } else {
                                    b = 0;
                                    rg7Var.m0(arrayList6, arrayList12, false);
                                }
                                gl.d3(new mf7(rg7Var, arrayList12, arrayList11, b));
                                rg7Var.J0(arrayList2, j6);
                            } catch (Exception e13) {
                                e = e13;
                                z = 1;
                                sQLiteCursor = sQLiteCursor2;
                                rg7Var.p(e, z);
                                if (sQLiteCursor != null) {
                                }
                                arrayList2 = arrayList;
                                consumer.x(arrayList2);
                                return;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            sQLiteCursor = sQLiteCursor2;
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    sQLiteCursor2.dispose();
                } catch (Exception e14) {
                    e = e14;
                    consumer = consumer2;
                    sQLiteCursor = null;
                    arrayList = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteCursor = null;
                }
                consumer.x(arrayList2);
                return;
            case 6:
                dr7 dr7Var = (dr7) this.c;
                long j7 = this.b;
                zr8 zr8Var = (zr8) this.d;
                HashSet hashSet4 = new HashSet();
                Iterator<Map.Entry<String, ?>> it = ce7.s1(dr7Var.currentAccount).X3.getAll().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key.startsWith("notify2_" + j7)) {
                        Integer z2 = Utilities.z(key.replace("notify2_" + j7, ""));
                        int intValue5 = z2.intValue();
                        if (intValue5 != 0 && dr7Var.getMessagesController().p2(j7, intValue5, null) != dr7Var.getMessagesController().p2(j7, 0L, null)) {
                            hashSet4.add(z2);
                        }
                    }
                }
                gl.d3(new an7(zr8Var, hashSet4, b2));
                return;
            case 7:
                h0a h0aVar = (h0a) this.c;
                TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) this.d;
                long j8 = this.b;
                h0aVar.getClass();
                if (tL_dialog.folder_id == 1) {
                    SharedPreferences.Editor edit = ce7.s1(h0aVar.currentAccount).X3.edit();
                    edit.putBoolean("dialog_bar_archived" + j8, true);
                    edit.commit();
                }
                h0aVar.getMessagesController().R.k(tL_dialog.id, tL_dialog);
                h0aVar.getMessagesController().y.add(tL_dialog);
                h0aVar.getMessagesController().h5(null);
                h0aVar.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                r7c r7cVar = (r7c) this.c;
                ep7.f(r7cVar.currentAccount).k(ep7.M1, (y57) this.d, Boolean.FALSE, Boolean.valueOf(r7cVar.A(this.b)));
                return;
            case 9:
                r7c r7cVar2 = (r7c) this.c;
                long j9 = this.b;
                String str9 = (String) this.d;
                synchronized (r7cVar2) {
                    r7cVar2.d.put(Long.valueOf(j9), str9);
                    LongSparseArray longSparseArray = r7cVar2.a;
                    bool = Boolean.TRUE;
                    longSparseArray.put(j9, bool);
                    r7cVar2.H();
                }
                ep7.f(r7cVar2.currentAccount).k(ep7.P1, Long.valueOf(j9), bool);
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                long j10 = this.b;
                z41[] z41VarArr = (z41[]) this.d;
                zArr[0] = false;
                if (j10 == -1) {
                    z41VarArr[0].setText(sc6.M0(2131743560, null));
                    nrb.X(z41VarArr[0], pqb.p7, null);
                    return;
                } else {
                    z41VarArr[0].setText(sc6.a0(null, null, 2131746954, Long.valueOf(j10)));
                    nrb.X(z41VarArr[0], pqb.w6, null);
                    return;
                }
            case 11:
                m20 m20Var = (m20) this.c;
                long j11 = this.b;
                Exception exc = (Exception) this.d;
                h30 h30Var = (h30) m20Var.c;
                if (j11 == h30Var.o) {
                    h30Var.n = null;
                    int i12 = h30Var.G;
                    if (i12 != 10 && i12 != 9) {
                        h30Var.g(exc);
                        return;
                    }
                    h30Var.h.a("capture error after session end", exc);
                    h30Var.c();
                    h30Var.t();
                    return;
                }
                return;
            case 12:
                a31 a31Var = (a31) this.c;
                e eVar = (e) this.d;
                long j12 = this.b;
                if (a31Var != null) {
                    a31Var.run();
                }
                if (eVar != null) {
                    eVar.presentFragment(cv1.ga(j12));
                    return;
                }
                return;
            case 13:
                long[] jArr = (long[]) this.c;
                long j13 = this.b;
                s87 s87Var = (s87) this.d;
                jArr[0] = j13;
                s87Var.run();
                return;
            case 14:
                cv1 cv1Var = (cv1) this.c;
                cv1Var.getMessagesController().o0(this.b, ((y57) this.d).e1(), cv1Var.l6);
                return;
            case 15:
                a();
                return;
            case 16:
                b();
                return;
            case 17:
                c();
                return;
            case 18:
                d();
                return;
            case 19:
                e();
                return;
            case 20:
                f();
                return;
            case 21:
                g();
                return;
            case 22:
                lw4 lw4Var = (lw4) this.c;
                iw4 iw4Var = (iw4) this.d;
                long j14 = this.b;
                iw4Var.d = null;
                lw4Var.m(j14);
                return;
            case 23:
                h();
                return;
            case 24:
                i();
                return;
            case 25:
                j();
                return;
            case 26:
                k();
                return;
            case 27:
                l();
                return;
            case 28:
                m();
                return;
            default:
                ot6 ot6Var = (ot6) this.c;
                TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.d;
                long j15 = this.b;
                ot6Var.getClass();
                try {
                    SQLitePreparedStatement executeFast = ot6Var.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(botInfo.getObjectSize());
                    botInfo.serializeToStream(nativeByteBuffer);
                    executeFast.bindLong(1, botInfo.user_id);
                    executeFast.bindLong(2, j15);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    return;
                } catch (Exception e15) {
                    yc4.g(e15, true);
                    return;
                }
        }
    }

    public /* synthetic */ df2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
