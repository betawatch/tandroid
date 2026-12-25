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
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gj2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        q92 q92Var;
        s92 s92Var = (s92) this.c;
        q92 q92Var2 = (q92) this.d;
        t92 t92Var = s92Var.T;
        if (!t92Var.N.M1 && s92Var.H == this.b && (q92Var = s92Var.J) == q92Var2) {
            t92Var.b0 = q92Var;
            t92Var.e0 = q92Var.a.a;
            t92Var.c0 = false;
            s92Var.K = 0.0f;
            s92Var.invalidate();
            ValueAnimator valueAnimator = t92Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            t92Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new o92(s92Var, (byte) 1));
            t92Var.d0.setDuration(200L);
            t92Var.d0.start();
            q92 q92Var3 = t92Var.b0;
            RectF e = q92Var3.e(q92Var3.c());
            RectF b = t92Var.b0.b();
            t92Var.V = (((t92Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            t92Var.U = (t92Var.T - e.top) / e.height();
            t92Var.W = b.width();
            t92Var.a0 = b.height();
            try {
                t92Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        ok2 ok2Var = (ok2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        ok2Var.getMessagesController().e0(ok2Var.Q, user);
        ok2Var.H0(this.b);
        if (ok2Var.n == null || user == null || !b61.a(ok2Var)) {
            return;
        }
        b61.D(ok2Var, user, ok2Var.n.title).j();
    }

    private final void c() {
        ((se3) this.c).g.c(jzc.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        cn3 cn3Var = (cn3) this.c;
        bn3 bn3Var = (bn3) this.d;
        uob uobVar = cn3Var.s;
        ArrayList arrayList = cn3Var.y;
        eq3 eq3Var = cn3Var.i0;
        if (eq3Var == null || eq3Var.getParentActivity() == null) {
            return;
        }
        int i = bn3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((zm3) arrayList.get(i2)).c;
            if (j != yuc.h(cn3Var.f).n && uobVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (bn3Var.J && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(bn3Var.I));
            z3 = false;
            z2 = true;
        } else if (bn3Var.J || !uobVar.K(bn3Var.I)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (uobVar.J(((zm3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((zm3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((zm3) arrayList.get(i4)).c;
                if (!bn3Var.J && uobVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == bn3Var.I) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        nvb orCreateStoryViewer = eq3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.u(new jv((Object) cn3Var, this.b, (byte) 13));
        Context context = cn3Var.getContext();
        cpb a = cpb.a(cn3Var.h);
        a.e = new r71((byte) 4, cn3Var, z2);
        a.f = cn3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void e() {
        eq3 eq3Var = (eq3) this.c;
        g60 g60Var = (g60) this.d;
        if (eq3Var.K.bot_admin_rights == null) {
            g60Var.run();
        } else {
            eq3Var.getMessagesController().j5(-this.b, eq3Var.getMessagesController().b2(Long.valueOf(eq3Var.L)), eq3Var.K.bot_admin_rights, null, false, eq3Var, true, true, null, g60Var, new uq2(g60Var, (byte) 25));
        }
    }

    private final void f() {
        ((qq4) this.c).j.c(jzc.a((Exception) this.d, this.b));
    }

    private final void g() {
        k55 k55Var = (k55) this.c;
        ((h55) this.d).d = null;
        k55Var.m(this.b);
    }

    private final void h() {
        b95 b95Var = (b95) this.c;
        cxc cxcVar = (cxc) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        b95Var.dismiss();
        if (cxcVar != null) {
            cxcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        ul5 ul5Var = (ul5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        ul5Var.getClass();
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
        dh2 dh2Var = ul5Var.S2;
        if (dh2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = dh2Var.k;
        Long valueOf = Long.valueOf(this.b);
        ch2 ch2Var = new ch2();
        ch2Var.a = i;
        ch2Var.b = true;
        ch2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, ch2Var);
        ul5Var.z0(true);
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            wx1 oa = wx1.oa(l.longValue());
            T.presentFragment(oa);
            TLRPC.Chat O0 = cq7.w1(launchActivity.S).O0(Long.valueOf(-l.longValue()));
            if (O0 != null) {
                cn.h3(new zd6(oa, this.b, O0, (byte) 0), 250L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0601 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v18 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        Consumer consumer;
        ArrayList arrayList;
        boolean z;
        SQLiteCursor queryFinalized;
        ArrayList arrayList2;
        SparseArray sparseArray;
        HashSet hashSet;
        SQLiteCursor sQLiteCursor2;
        int i;
        ArrayList arrayList3;
        ArrayList arrayList4;
        jv6 jv6Var;
        jv6 jv6Var2;
        String sb;
        int i2;
        ArrayList arrayList5;
        jv6 jv6Var3;
        jv6 jv6Var4;
        String str;
        int size;
        int i3;
        byte b;
        String str2;
        String str3;
        String str4;
        SparseArray sparseArray2;
        NativeByteBuffer byteBufferValue;
        SparseArray sparseArray3;
        HashSet hashSet2;
        int i4;
        ArrayList arrayList6;
        Boolean bool;
        int i5;
        byte b2 = 6;
        byte b3 = 7;
        int i6 = 2;
        int i7 = 1;
        ?? r10 = 0;
        switch (this.a) {
            case 0:
                v28.f(((mj2) this.c).currentAccount).k(70, Long.valueOf(this.b), (TLRPC.UserFull) this.d);
                return;
            case 1:
                pq6 pq6Var = (pq6) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                pq6Var.K.e(j);
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                int i8 = 0;
                while (i8 < messages_messages.messages.size()) {
                    if (!(messages_messages.messages.get(i8).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                        messages_messages.messages.remove(i8);
                        i8--;
                    }
                    i8++;
                }
                pq6Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                pq6Var.getMessagesController().p4(messages_messages.users, false);
                pq6Var.getMessagesController().i4(messages_messages.chats, false);
                pq6Var.c.k(j, messages_messages.messages);
                v28.e().k(v28.O4, Long.valueOf(j), Integer.valueOf(pq6Var.currentAccount));
                return;
            case 2:
                cq7 cq7Var = (cq7) this.c;
                long j2 = this.b;
                TL_update.TL_updateMessageWidgetData tL_updateMessageWidgetData = (TL_update.TL_updateMessageWidgetData) this.d;
                int i9 = cq7Var.currentAccount;
                int i10 = tL_updateMessageWidgetData.msg_id;
                String str5 = tL_updateMessageWidgetData.public_data;
                long j3 = tL_updateMessageWidgetData.public_data_hash;
                String str6 = tL_updateMessageWidgetData.chat_data;
                for (dnd dndVar : gnd.a.values()) {
                    if (!dndVar.k && dndVar.b == i9 && dndVar.c == j2 && dndVar.d == i10) {
                        if (str5 != null) {
                            dndVar.s = j3;
                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = dndVar.t;
                            if (tL_messageMediaWidget != null) {
                                tL_messageMediaWidget.public_data_hash = j3;
                            }
                        }
                        gnd.a(dndVar, str6 != null ? gnd.C(str6) : dndVar.q, str5 != null ? gnd.C(str5) : dndVar.r);
                    }
                }
                return;
            case 3:
                cq7 cq7Var2 = (cq7) this.c;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.d;
                long j4 = this.b;
                cq7Var2.p4(tL_chatInviteJoinResultWebView.users, false);
                zs0.b(cq7Var2.currentAccount).c(-j4, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 4:
                cq7 cq7Var3 = (cq7) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.d;
                long j5 = this.b;
                cq7Var3.p4(tL_messages_invitedUsers.updates.users, false);
                cq7Var3.i4(tL_messages_invitedUsers.updates.chats, false);
                el.f(cq7Var3.currentAccount, cq7Var3.O0(Long.valueOf(j5)), tL_messages_invitedUsers);
                return;
            case 5:
                qs7 qs7Var = (qs7) this.c;
                long j6 = this.b;
                Consumer consumer2 = (Consumer) this.d;
                String str7 = ")";
                String str8 = " AND mid IN (";
                String str9 = ",";
                try {
                    SQLiteDatabase sQLiteDatabase = qs7Var.b;
                    Locale locale = Locale.US;
                    queryFinalized = sQLiteDatabase.queryFinalized("SELECT top_message, data, topic_message, unread_count, max_read_id, unread_mentions, unread_reactions, read_outbox, pinned, total_messages_count, nopaid_messages_exception, unread_poll_votes FROM topics WHERE did = " + j6 + " ORDER BY pinned ASC", new Object[0]);
                    arrayList2 = null;
                    sparseArray = null;
                    hashSet = null;
                    while (queryFinalized.next()) {
                        try {
                            if (arrayList2 == null) {
                                try {
                                    try {
                                        ArrayList arrayList7 = new ArrayList();
                                        try {
                                            sparseArray3 = new SparseArray();
                                            hashSet2 = new HashSet();
                                            arrayList2 = arrayList7;
                                        } catch (Exception e) {
                                            e = e;
                                            consumer = consumer2;
                                            sQLiteCursor = queryFinalized;
                                            z = i7;
                                            arrayList = arrayList7;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        consumer = consumer2;
                                        sQLiteCursor = queryFinalized;
                                        arrayList = arrayList2;
                                        z = i7;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    sQLiteCursor = queryFinalized;
                                    if (sQLiteCursor != null) {
                                    }
                                    throw th;
                                }
                            } else {
                                sparseArray3 = sparseArray;
                                hashSet2 = hashSet;
                            }
                            try {
                                int intValue = queryFinalized.intValue(r10);
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(i7);
                                if (byteBufferValue2 != 0) {
                                    i4 = i7;
                                    try {
                                        TLRPC.TL_forumTopic TLdeserialize = TLRPC.TL_forumTopic.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r10), r10);
                                        if (TLdeserialize != null) {
                                            TLdeserialize.top_message = intValue;
                                            ArrayList arrayList8 = (ArrayList) sparseArray3.get(intValue);
                                            if (arrayList8 == null) {
                                                arrayList6 = new ArrayList();
                                                sparseArray3.put(intValue, arrayList6);
                                            } else {
                                                arrayList6 = arrayList8;
                                            }
                                            arrayList6.add(TLdeserialize);
                                            hashSet2.add(Integer.valueOf(intValue));
                                            arrayList2.add(TLdeserialize);
                                            NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(i6);
                                            TLdeserialize.topicStartMessage = TLRPC.Message.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                            byteBufferValue3.reuse();
                                            TLdeserialize.unread_count = queryFinalized.intValue(3);
                                            TLdeserialize.read_inbox_max_id = queryFinalized.intValue(4);
                                            TLdeserialize.unread_mentions_count = queryFinalized.intValue(5);
                                            TLdeserialize.unread_reactions_count = queryFinalized.intValue(6);
                                            TLdeserialize.read_outbox_max_id = queryFinalized.intValue(7);
                                            int intValue2 = queryFinalized.intValue(8) - 1;
                                            TLdeserialize.pinnedOrder = intValue2;
                                            TLdeserialize.pinned = intValue2 >= 0 ? i4 : 0;
                                            TLdeserialize.totalMessagesCount = queryFinalized.intValue(9);
                                            TLdeserialize.nopaid_messages_exception = queryFinalized.intValue(10) != 0 ? i4 : 0;
                                            TLdeserialize.unread_poll_votes_count = queryFinalized.intValue(11);
                                        }
                                        byteBufferValue2.reuse();
                                    } catch (Exception e3) {
                                        e = e3;
                                        consumer = consumer2;
                                        sQLiteCursor = queryFinalized;
                                        arrayList = arrayList2;
                                        z = i4;
                                        try {
                                            qs7Var.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            consumer.x(arrayList);
                                            return;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            throw th;
                                        }
                                    }
                                } else {
                                    i4 = i7;
                                }
                                sparseArray = sparseArray3;
                                hashSet = hashSet2;
                                i7 = i4;
                                i6 = 2;
                                r10 = 0;
                            } catch (Exception e4) {
                                e = e4;
                                i4 = i7;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            consumer = consumer2;
                            sQLiteCursor2 = queryFinalized;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteCursor2 = queryFinalized;
                        }
                    }
                    i = i7;
                    arrayList3 = new ArrayList();
                    arrayList4 = new ArrayList();
                    jv6Var = new jv6();
                    jv6Var2 = new jv6();
                } catch (Exception e6) {
                    e = e6;
                    consumer = consumer2;
                    arrayList = null;
                    sQLiteCursor = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteCursor = null;
                }
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    SQLiteDatabase sQLiteDatabase2 = qs7Var.b;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SELECT mid, data, replydata FROM messages_v2 WHERE uid = ");
                    sb2.append(j6);
                    sb2.append(" AND mid IN (");
                    sQLiteCursor2 = queryFinalized;
                    HashSet hashSet3 = hashSet;
                    try {
                        try {
                            sb2.append(TextUtils.join(",", hashSet3));
                            sb2.append(")");
                            sb = sb2.toString();
                            consumer = consumer2;
                            i2 = 0;
                        } catch (Exception e7) {
                            e = e7;
                            consumer = consumer2;
                        }
                        try {
                            SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized(sb, new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    int intValue3 = queryFinalized2.intValue(i2);
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(i);
                                    if (byteBufferValue4 != null) {
                                        arrayList5 = arrayList2;
                                        try {
                                            TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                            if (TLdeserialize2 != null) {
                                                str3 = str7;
                                                str4 = str8;
                                                TLdeserialize2.readAttachPath(byteBufferValue4, yuc.h(qs7Var.currentAccount).n);
                                            } else {
                                                str3 = str7;
                                                str4 = str8;
                                            }
                                            byteBufferValue4.reuse();
                                            hashSet3.remove(Integer.valueOf(intValue3));
                                            sparseArray2 = sparseArray;
                                            ArrayList arrayList9 = (ArrayList) sparseArray2.get(intValue3);
                                            if (arrayList9 != null) {
                                                for (int i11 = 0; i11 < arrayList9.size(); i11++) {
                                                    ((TLRPC.TL_forumTopic) arrayList9.get(i11)).topMessage = TLdeserialize2;
                                                }
                                            }
                                            qs7.d(TLdeserialize2, arrayList3, arrayList4, null);
                                            try {
                                                TLRPC.MessageReplyHeader messageReplyHeader = TLdeserialize2.reply_to;
                                                if (messageReplyHeader == null || messageReplyHeader.reply_to_msg_id == 0 || !qs7.v0(TLdeserialize2.action)) {
                                                    str2 = str9;
                                                } else {
                                                    if (queryFinalized2.isNull(2) || (byteBufferValue = queryFinalized2.byteBufferValue(2)) == null) {
                                                        str2 = str9;
                                                    } else {
                                                        TLRPC.Message TLdeserialize3 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        TLdeserialize2.replyMessage = TLdeserialize3;
                                                        str2 = str9;
                                                        try {
                                                            TLdeserialize3.readAttachPath(byteBufferValue, qs7Var.getUserConfig().n);
                                                            byteBufferValue.reuse();
                                                            TLRPC.Message message = TLdeserialize2.replyMessage;
                                                            if (message != null) {
                                                                qs7.d(message, arrayList3, arrayList4, null);
                                                            }
                                                        } catch (Exception e8) {
                                                            e = e8;
                                                            qs7Var.p(e, true);
                                                            sparseArray = sparseArray2;
                                                            arrayList2 = arrayList5;
                                                            str7 = str3;
                                                            str8 = str4;
                                                            str9 = str2;
                                                            i2 = 0;
                                                            i = 1;
                                                        }
                                                    }
                                                    if (TLdeserialize2.replyMessage == null) {
                                                        qs7.c(TLdeserialize2, jv6Var, jv6Var2);
                                                    }
                                                }
                                            } catch (Exception e9) {
                                                e = e9;
                                                str2 = str9;
                                            }
                                        } catch (Exception e10) {
                                            e = e10;
                                            sQLiteCursor = sQLiteCursor2;
                                            arrayList = arrayList5;
                                            z = 1;
                                            qs7Var.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            consumer.x(arrayList);
                                            return;
                                        }
                                    } else {
                                        arrayList5 = arrayList2;
                                        str2 = str9;
                                        str3 = str7;
                                        str4 = str8;
                                        sparseArray2 = sparseArray;
                                    }
                                    sparseArray = sparseArray2;
                                    arrayList2 = arrayList5;
                                    str7 = str3;
                                    str8 = str4;
                                    str9 = str2;
                                    i2 = 0;
                                    i = 1;
                                } catch (Exception e11) {
                                    e = e11;
                                    arrayList5 = arrayList2;
                                    sQLiteCursor = sQLiteCursor2;
                                    arrayList = arrayList5;
                                    z = 1;
                                    qs7Var.p(e, z);
                                    if (sQLiteCursor != null) {
                                    }
                                    consumer.x(arrayList);
                                    return;
                                }
                            }
                            arrayList5 = arrayList2;
                            String str10 = str9;
                            String str11 = str7;
                            String str12 = str8;
                            SparseArray sparseArray4 = sparseArray;
                            try {
                                queryFinalized2.dispose();
                                if (hashSet3.isEmpty()) {
                                    jv6Var3 = jv6Var;
                                    jv6Var4 = jv6Var2;
                                    str = str10;
                                } else {
                                    SQLiteDatabase sQLiteDatabase3 = qs7Var.b;
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("SELECT mid, data FROM messages_topics WHERE uid = ");
                                    sb3.append(j6);
                                    sb3.append(str12);
                                    str = str10;
                                    sb3.append(TextUtils.join(str, hashSet3));
                                    sb3.append(str11);
                                    ?? r9 = 0;
                                    SQLiteCursor queryFinalized3 = sQLiteDatabase3.queryFinalized(sb3.toString(), new Object[0]);
                                    while (queryFinalized3.next()) {
                                        try {
                                            int intValue4 = queryFinalized3.intValue(r9);
                                            NativeByteBuffer byteBufferValue5 = queryFinalized3.byteBufferValue(1);
                                            if (byteBufferValue5 != 0) {
                                                TLRPC.Message TLdeserialize4 = TLRPC.Message.TLdeserialize(byteBufferValue5, byteBufferValue5.readInt32(r9), r9);
                                                if (TLdeserialize4 != null) {
                                                    jv6Var3 = jv6Var;
                                                    jv6Var4 = jv6Var2;
                                                    try {
                                                        TLdeserialize4.readAttachPath(byteBufferValue5, yuc.h(qs7Var.currentAccount).n);
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        qs7Var.p(e, true);
                                                        size = arrayList5.size();
                                                        i3 = 0;
                                                        while (true) {
                                                            arrayList = arrayList5;
                                                            if (i3 >= size) {
                                                            }
                                                            e = e;
                                                            sQLiteCursor = sQLiteCursor2;
                                                            z = 1;
                                                            qs7Var.p(e, z);
                                                            if (sQLiteCursor != null) {
                                                            }
                                                            consumer.x(arrayList);
                                                            return;
                                                            arrayList5 = arrayList;
                                                        }
                                                    }
                                                } else {
                                                    jv6Var3 = jv6Var;
                                                    jv6Var4 = jv6Var2;
                                                }
                                                byteBufferValue5.reuse();
                                                hashSet3.remove(Integer.valueOf(intValue4));
                                                qs7.d(TLdeserialize4, arrayList3, arrayList4, null);
                                                ArrayList arrayList10 = (ArrayList) sparseArray4.get(intValue4);
                                                if (arrayList10 != null) {
                                                    for (int i12 = 0; i12 < arrayList10.size(); i12++) {
                                                        ((TLRPC.TL_forumTopic) arrayList10.get(i12)).topMessage = TLdeserialize4;
                                                    }
                                                }
                                            } else {
                                                jv6Var3 = jv6Var;
                                                jv6Var4 = jv6Var2;
                                            }
                                            jv6Var = jv6Var3;
                                            jv6Var2 = jv6Var4;
                                            r9 = 0;
                                        } catch (Exception e13) {
                                            e = e13;
                                            jv6Var3 = jv6Var;
                                            jv6Var4 = jv6Var2;
                                        }
                                    }
                                    jv6Var3 = jv6Var;
                                    jv6Var4 = jv6Var2;
                                }
                                size = arrayList5.size();
                                i3 = 0;
                            } catch (Exception e14) {
                                e = e14;
                                arrayList = arrayList5;
                            }
                        } catch (Exception e15) {
                            e = e15;
                            arrayList = arrayList2;
                            sQLiteCursor = sQLiteCursor2;
                            z = 1;
                            qs7Var.p(e, z);
                            if (sQLiteCursor != null) {
                            }
                            consumer.x(arrayList);
                            return;
                        }
                        while (true) {
                            arrayList = arrayList5;
                            if (i3 >= size) {
                                try {
                                    Object obj = arrayList.get(i3);
                                    i3++;
                                    long n = im3.n(((TLRPC.TL_forumTopic) obj).from_id);
                                    if (n != 0) {
                                        if (n > 0) {
                                            if (!arrayList3.contains(Long.valueOf(n))) {
                                                arrayList3.add(Long.valueOf(n));
                                            }
                                        } else if (!arrayList4.contains(Long.valueOf(n))) {
                                            arrayList4.add(Long.valueOf(n));
                                        }
                                    }
                                    arrayList5 = arrayList;
                                } catch (Exception e16) {
                                    e = e16;
                                }
                            } else {
                                qs7Var.N0(jv6Var3, jv6Var4, arrayList3, arrayList4, 0);
                                ArrayList arrayList11 = new ArrayList();
                                ArrayList arrayList12 = new ArrayList();
                                if (!arrayList4.isEmpty()) {
                                    qs7Var.R(TextUtils.join(str, arrayList4), arrayList11);
                                }
                                if (arrayList3.isEmpty()) {
                                    b = 0;
                                } else {
                                    b = 0;
                                    qs7Var.m0(arrayList3, arrayList12, false);
                                }
                                cn.g3(new zq7(qs7Var, arrayList12, arrayList11, b));
                                qs7Var.M0(arrayList, j6);
                            }
                            e = e16;
                            sQLiteCursor = sQLiteCursor2;
                            z = 1;
                            qs7Var.p(e, z);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            consumer.x(arrayList);
                            return;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        sQLiteCursor = sQLiteCursor2;
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                }
                consumer = consumer2;
                sQLiteCursor2 = queryFinalized;
                arrayList = arrayList2;
                sQLiteCursor2.dispose();
                consumer.x(arrayList);
                return;
            case 6:
                t48 t48Var = (t48) this.c;
                long j7 = this.b;
                z59 z59Var = (z59) this.d;
                HashSet hashSet4 = new HashSet();
                Iterator<Map.Entry<String, ?>> it = cq7.w1(t48Var.currentAccount).c4.getAll().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key.startsWith("notify2_" + j7)) {
                        Integer z2 = Utilities.z(key.replace("notify2_" + j7, ""));
                        int intValue5 = z2.intValue();
                        if (intValue5 != 0 && t48Var.getMessagesController().t2(j7, intValue5, null) != t48Var.getMessagesController().t2(j7, 0L, null)) {
                            hashSet4.add(z2);
                        }
                    }
                }
                cn.g3(new t18(z59Var, hashSet4, b2));
                return;
            case 7:
                bfa bfaVar = (bfa) this.c;
                TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) this.d;
                long j8 = this.b;
                bfaVar.getClass();
                if (tL_dialog.folder_id == 1) {
                    SharedPreferences.Editor edit = cq7.w1(bfaVar.currentAccount).c4.edit();
                    edit.putBoolean("dialog_bar_archived" + j8, true);
                    edit.commit();
                }
                bfaVar.getMessagesController().W.k(tL_dialog.id, tL_dialog);
                bfaVar.getMessagesController().y.add(tL_dialog);
                bfaVar.getMessagesController().n5(null);
                bfaVar.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                yoc yocVar = (yoc) this.c;
                v28.f(yocVar.currentAccount).k(v28.O1, (qh7) this.d, Boolean.FALSE, Boolean.valueOf(yocVar.B(this.b)));
                return;
            case 9:
                yoc yocVar2 = (yoc) this.c;
                long j9 = this.b;
                String str13 = (String) this.d;
                synchronized (yocVar2) {
                    yocVar2.d.put(Long.valueOf(j9), str13);
                    LongSparseArray longSparseArray = yocVar2.a;
                    bool = Boolean.TRUE;
                    longSparseArray.put(j9, bool);
                    yocVar2.I();
                }
                v28.f(yocVar2.currentAccount).k(v28.R1, Long.valueOf(j9), bool);
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                long j10 = this.b;
                z71[] z71VarArr = (z71[]) this.d;
                zArr[0] = false;
                if (j10 == -1) {
                    z71VarArr[0].setText(uo6.M0(2131743362, null));
                    f8c.X(z71VarArr[0], d7c.j7, null);
                    return;
                } else {
                    z71VarArr[0].setText(uo6.a0(null, null, 2131746799, Long.valueOf(j10)));
                    f8c.X(z71VarArr[0], d7c.q6, null);
                    return;
                }
            case 11:
                e50 e50Var = (e50) this.c;
                long j11 = this.b;
                Exception exc = (Exception) this.d;
                a60 a60Var = (a60) e50Var.c;
                if (j11 == a60Var.o) {
                    a60Var.n = null;
                    int i13 = a60Var.G;
                    if (i13 != 10 && i13 != 9) {
                        a60Var.h(exc);
                        return;
                    }
                    a60Var.h.a("capture error after session end", exc);
                    a60Var.c();
                    a60Var.v();
                    return;
                }
                return;
            case 12:
                f31 f31Var = (f31) this.c;
                e eVar = (e) this.d;
                long j12 = this.b;
                if (f31Var != null) {
                    f31Var.run();
                }
                if (eVar != null) {
                    eVar.presentFragment(wx1.oa(j12));
                    return;
                }
                return;
            case 13:
                long[] jArr = (long[]) this.c;
                long j13 = this.b;
                pk7 pk7Var = (pk7) this.d;
                jArr[0] = j13;
                pk7Var.run();
                return;
            case 14:
                wx1 wx1Var = (wx1) this.c;
                wx1Var.getMessagesController().p0(this.b, ((qh7) this.d).i1(), wx1Var.p6);
                return;
            case 15:
                gx1 gx1Var = (gx1) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                long j14 = this.b;
                wx1 wx1Var2 = gx1Var.a;
                i5 = ((e) wx1Var2).currentAccount;
                el.q0(epa.B(i5).p0(arrayList13, j14, false, false, true, 0, 0, null, -1, 0L, wx1Var2.q7(), wx1Var2.C5), null, wx1Var2);
                return;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                m12 m12Var = (m12) this.d;
                long j15 = this.b;
                float f = ChatActivityEnterView.s9;
                m12Var.run();
                fmf.c(chatActivityEnterView.U, j15);
                return;
            case 17:
                y42 y42Var = (y42) this.c;
                wvd I = el.I(y42Var.getContext(), this.b, new b32(y42Var, (byte) 17), (z6c) this.d);
                y42Var.q1 = I != null ? (h01) I.b : null;
                return;
            case 18:
                a();
                return;
            case 19:
                b();
                return;
            case 20:
                c();
                return;
            case 21:
                d();
                return;
            case 22:
                e();
                return;
            case 23:
                f();
                return;
            case 24:
                g();
                return;
            case 25:
                h();
                return;
            case 26:
                i();
                return;
            case 27:
                ((h96) this.c).Wd(this.b, (TLRPC.Chat) this.d);
                return;
            case 28:
                j();
                return;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                long j16 = this.b;
                le6 le6Var = (le6) this.d;
                String str14 = LaunchActivity.I1;
                cn.g3(new h56(launchActivity, qs7.a0(launchActivity.S).i0(j16), le6Var, b3));
                return;
        }
    }

    public /* synthetic */ gj2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
