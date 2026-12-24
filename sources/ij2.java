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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ij2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        s92 s92Var;
        u92 u92Var = (u92) this.c;
        s92 s92Var2 = (s92) this.d;
        v92 v92Var = u92Var.T;
        if (!v92Var.N.M1 && u92Var.H == this.b && (s92Var = u92Var.J) == s92Var2) {
            v92Var.b0 = s92Var;
            v92Var.e0 = s92Var.a.a;
            v92Var.c0 = false;
            u92Var.K = 0.0f;
            u92Var.invalidate();
            ValueAnimator valueAnimator = v92Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            v92Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new q92(u92Var, (byte) 1));
            v92Var.d0.setDuration(200L);
            v92Var.d0.start();
            s92 s92Var3 = v92Var.b0;
            RectF e = s92Var3.e(s92Var3.c());
            RectF b = v92Var.b0.b();
            v92Var.V = (((v92Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            v92Var.U = (v92Var.T - e.top) / e.height();
            v92Var.W = b.width();
            v92Var.a0 = b.height();
            try {
                v92Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        qk2 qk2Var = (qk2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        qk2Var.getMessagesController().d0(qk2Var.Q, user);
        qk2Var.H0(this.b);
        if (qk2Var.n == null || user == null || !d61.a(qk2Var)) {
            return;
        }
        d61.D(qk2Var, user, qk2Var.n.title).j();
    }

    private final void c() {
        ((ue3) this.c).g.c(v0d.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        en3 en3Var = (en3) this.c;
        dn3 dn3Var = (dn3) this.d;
        upb upbVar = en3Var.s;
        ArrayList arrayList = en3Var.y;
        gq3 gq3Var = en3Var.i0;
        if (gq3Var == null || gq3Var.getParentActivity() == null) {
            return;
        }
        int i = dn3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((bn3) arrayList.get(i2)).c;
            if (j != hwc.h(en3Var.f).n && upbVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (dn3Var.J && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(dn3Var.I));
            z3 = false;
            z2 = true;
        } else if (dn3Var.J || !upbVar.K(dn3Var.I)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (upbVar.J(((bn3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((bn3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((bn3) arrayList.get(i4)).c;
                if (!dn3Var.J && upbVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == dn3Var.I) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        lwb orCreateStoryViewer = gq3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.u(new jv((Object) en3Var, this.b, (byte) 13));
        Context context = en3Var.getContext();
        cqb a = cqb.a(en3Var.h);
        a.e = new t71((byte) 4, en3Var, z2);
        a.f = en3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void e() {
        gq3 gq3Var = (gq3) this.c;
        g60 g60Var = (g60) this.d;
        if (gq3Var.K.bot_admin_rights == null) {
            g60Var.run();
        } else {
            gq3Var.getMessagesController().i5(-this.b, gq3Var.getMessagesController().a2(Long.valueOf(gq3Var.L)), gq3Var.K.bot_admin_rights, null, false, gq3Var, true, true, null, g60Var, new wq2(g60Var, (byte) 25));
        }
    }

    private final void f() {
        ((sq4) this.c).j.c(v0d.a((Exception) this.d, this.b));
    }

    private final void g() {
        m55 m55Var = (m55) this.c;
        ((j55) this.d).d = null;
        m55Var.m(this.b);
    }

    private final void h() {
        c95 c95Var = (c95) this.c;
        kyc kycVar = (kyc) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        c95Var.dismiss();
        if (kycVar != null) {
            kycVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        yl5 yl5Var = (yl5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        yl5Var.getClass();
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
        fh2 fh2Var = yl5Var.S2;
        if (fh2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = fh2Var.k;
        Long valueOf = Long.valueOf(this.b);
        eh2 eh2Var = new eh2();
        eh2Var.a = i;
        eh2Var.b = true;
        eh2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, eh2Var);
        yl5Var.z0(true);
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            yx1 na = yx1.na(l.longValue());
            T.presentFragment(na);
            TLRPC.Chat N0 = pq7.v1(launchActivity.S).N0(Long.valueOf(-l.longValue()));
            if (N0 != null) {
                cn.h3(new wd6(na, this.b, N0, (byte) 0), 250L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0608 A[Catch: Exception -> 0x062c, all -> 0x0630, TryCatch #4 {Exception -> 0x062c, blocks: (B:182:0x0425, B:183:0x042b, B:278:0x05ae, B:281:0x05c4, B:283:0x05ce, B:287:0x05d6, B:289:0x05e0, B:294:0x05ea, B:296:0x0608, B:297:0x060f, B:299:0x0615, B:300:0x061b), top: B:181:0x0425 }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0615 A[Catch: Exception -> 0x062c, all -> 0x0630, TryCatch #4 {Exception -> 0x062c, blocks: (B:182:0x0425, B:183:0x042b, B:278:0x05ae, B:281:0x05c4, B:283:0x05ce, B:287:0x05d6, B:289:0x05e0, B:294:0x05ea, B:296:0x0608, B:297:0x060f, B:299:0x0615, B:300:0x061b), top: B:181:0x0425 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x061a  */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean, int] */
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
        SparseArray sparseArray;
        HashSet hashSet;
        mv6 mv6Var;
        mv6 mv6Var2;
        int size;
        int i;
        byte b;
        String str3;
        String str4;
        SparseArray sparseArray2;
        HashSet hashSet2;
        TLRPC.MessageReplyHeader messageReplyHeader;
        NativeByteBuffer byteBufferValue;
        SparseArray sparseArray3;
        HashSet hashSet3;
        int i2;
        ArrayList arrayList3;
        Boolean bool;
        int i3;
        byte b2 = 7;
        byte b3 = 9;
        int i4 = 2;
        int i5 = 1;
        ?? r9 = 0;
        switch (this.a) {
            case 0:
                j38.f(((oj2) this.c).currentAccount).k(70, Long.valueOf(this.b), (TLRPC.UserFull) this.d);
                return;
            case 1:
                sq6 sq6Var = (sq6) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                sq6Var.K.e(j);
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                int i6 = 0;
                while (i6 < messages_messages.messages.size()) {
                    if (!(messages_messages.messages.get(i6).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                        messages_messages.messages.remove(i6);
                        i6--;
                    }
                    i6++;
                }
                sq6Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                sq6Var.getMessagesController().o4(messages_messages.users, false);
                sq6Var.getMessagesController().h4(messages_messages.chats, false);
                sq6Var.c.k(j, messages_messages.messages);
                j38.e().k(j38.O4, Long.valueOf(j), Integer.valueOf(sq6Var.currentAccount));
                return;
            case 2:
                pq7 pq7Var = (pq7) this.c;
                long j2 = this.b;
                TL_update.TL_updateMessageWidgetData tL_updateMessageWidgetData = (TL_update.TL_updateMessageWidgetData) this.d;
                int i7 = pq7Var.currentAccount;
                int i8 = tL_updateMessageWidgetData.msg_id;
                String str5 = tL_updateMessageWidgetData.public_data;
                long j3 = tL_updateMessageWidgetData.public_data_hash;
                String str6 = tL_updateMessageWidgetData.chat_data;
                for (lod lodVar : ood.a.values()) {
                    if (!lodVar.k && lodVar.b == i7 && lodVar.c == j2 && lodVar.d == i8) {
                        if (str5 != null) {
                            lodVar.s = j3;
                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = lodVar.t;
                            if (tL_messageMediaWidget != null) {
                                tL_messageMediaWidget.public_data_hash = j3;
                            }
                        }
                        ood.a(lodVar, str6 != null ? ood.C(str6) : lodVar.q, str5 != null ? ood.C(str5) : lodVar.r);
                    }
                }
                return;
            case 3:
                pq7 pq7Var2 = (pq7) this.c;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.d;
                long j4 = this.b;
                pq7Var2.o4(tL_chatInviteJoinResultWebView.users, false);
                at0.b(pq7Var2.currentAccount).c(-j4, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 4:
                pq7 pq7Var3 = (pq7) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.d;
                long j5 = this.b;
                pq7Var3.o4(tL_messages_invitedUsers.updates.users, false);
                pq7Var3.h4(tL_messages_invitedUsers.updates.chats, false);
                el.f(pq7Var3.currentAccount, pq7Var3.N0(Long.valueOf(j5)), tL_messages_invitedUsers);
                return;
            case 5:
                et7 et7Var = (et7) this.c;
                long j6 = this.b;
                Consumer consumer2 = (Consumer) this.d;
                String str7 = ")";
                String str8 = " AND mid IN (";
                try {
                    SQLiteDatabase sQLiteDatabase = et7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT top_message, data, topic_message, unread_count, max_read_id, unread_mentions, unread_reactions, read_outbox, pinned, total_messages_count, nopaid_messages_exception, unread_poll_votes FROM topics WHERE did = " + j6 + " ORDER BY pinned ASC", new Object[0]);
                    arrayList2 = null;
                    SparseArray sparseArray4 = null;
                    HashSet hashSet4 = null;
                    while (queryFinalized2.next()) {
                        try {
                            if (arrayList2 == null) {
                                try {
                                    try {
                                        arrayList = new ArrayList();
                                        try {
                                            sparseArray3 = new SparseArray();
                                            hashSet3 = new HashSet();
                                            arrayList2 = arrayList;
                                        } catch (Exception e) {
                                            e = e;
                                            consumer = consumer2;
                                            sQLiteCursor = queryFinalized2;
                                            z = i5;
                                            try {
                                                et7Var.p(e, z);
                                                if (sQLiteCursor != null) {
                                                }
                                                arrayList2 = arrayList;
                                                consumer.x(arrayList2);
                                                return;
                                            } catch (Throwable th) {
                                                th = th;
                                                if (sQLiteCursor != null) {
                                                    sQLiteCursor.dispose();
                                                }
                                                throw th;
                                            }
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        consumer = consumer2;
                                        arrayList = arrayList2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteCursor = queryFinalized2;
                                    if (sQLiteCursor != null) {
                                    }
                                    throw th;
                                }
                            } else {
                                sparseArray3 = sparseArray4;
                                hashSet3 = hashSet4;
                            }
                            try {
                                int intValue = queryFinalized2.intValue(r9);
                                NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(i5);
                                if (byteBufferValue2 != 0) {
                                    i2 = i5;
                                    try {
                                        TLRPC.TL_forumTopic TLdeserialize = TLRPC.TL_forumTopic.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r9), r9);
                                        if (TLdeserialize != null) {
                                            TLdeserialize.top_message = intValue;
                                            ArrayList arrayList4 = (ArrayList) sparseArray3.get(intValue);
                                            if (arrayList4 == null) {
                                                arrayList3 = new ArrayList();
                                                sparseArray3.put(intValue, arrayList3);
                                            } else {
                                                arrayList3 = arrayList4;
                                            }
                                            arrayList3.add(TLdeserialize);
                                            hashSet3.add(Integer.valueOf(intValue));
                                            arrayList2.add(TLdeserialize);
                                            NativeByteBuffer byteBufferValue3 = queryFinalized2.byteBufferValue(i4);
                                            TLdeserialize.topicStartMessage = TLRPC.Message.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                            byteBufferValue3.reuse();
                                            TLdeserialize.unread_count = queryFinalized2.intValue(3);
                                            TLdeserialize.read_inbox_max_id = queryFinalized2.intValue(4);
                                            TLdeserialize.unread_mentions_count = queryFinalized2.intValue(5);
                                            TLdeserialize.unread_reactions_count = queryFinalized2.intValue(6);
                                            TLdeserialize.read_outbox_max_id = queryFinalized2.intValue(7);
                                            int intValue2 = queryFinalized2.intValue(8) - 1;
                                            TLdeserialize.pinnedOrder = intValue2;
                                            TLdeserialize.pinned = intValue2 >= 0 ? i2 : 0;
                                            TLdeserialize.totalMessagesCount = queryFinalized2.intValue(9);
                                            TLdeserialize.nopaid_messages_exception = queryFinalized2.intValue(10) != 0 ? i2 : 0;
                                            TLdeserialize.unread_poll_votes_count = queryFinalized2.intValue(11);
                                        }
                                        byteBufferValue2.reuse();
                                    } catch (Exception e3) {
                                        e = e3;
                                        consumer = consumer2;
                                        arrayList = arrayList2;
                                        sQLiteCursor = queryFinalized2;
                                        z = i2;
                                        et7Var.p(e, z);
                                        if (sQLiteCursor != null) {
                                        }
                                        arrayList2 = arrayList;
                                        consumer.x(arrayList2);
                                        return;
                                    }
                                } else {
                                    i2 = i5;
                                }
                                sparseArray4 = sparseArray3;
                                hashSet4 = hashSet3;
                                i5 = i2;
                                i4 = 2;
                                r9 = 0;
                            } catch (Exception e4) {
                                e = e4;
                                i2 = i5;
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
                    int i9 = i5;
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    mv6 mv6Var3 = new mv6();
                    mv6 mv6Var4 = new mv6();
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        consumer = consumer2;
                        sQLiteCursor2 = queryFinalized2;
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = et7Var.b;
                        StringBuilder sb = new StringBuilder();
                        sb.append("SELECT mid, data, replydata FROM messages_v2 WHERE uid = ");
                        sb.append(j6);
                        sb.append(" AND mid IN (");
                        sQLiteCursor2 = queryFinalized2;
                        HashSet hashSet5 = hashSet4;
                        try {
                            try {
                                sb.append(TextUtils.join(",", hashSet5));
                                sb.append(")");
                                String sb2 = sb.toString();
                                consumer = consumer2;
                                int i10 = 0;
                                try {
                                    queryFinalized = sQLiteDatabase2.queryFinalized(sb2, new Object[0]);
                                    while (queryFinalized.next()) {
                                        try {
                                            int intValue3 = queryFinalized.intValue(i10);
                                            NativeByteBuffer byteBufferValue4 = queryFinalized.byteBufferValue(i9);
                                            if (byteBufferValue4 != null) {
                                                arrayList = arrayList2;
                                                try {
                                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                                    if (TLdeserialize2 != null) {
                                                        str3 = str7;
                                                        str4 = str8;
                                                        TLdeserialize2.readAttachPath(byteBufferValue4, hwc.h(et7Var.currentAccount).n);
                                                    } else {
                                                        str3 = str7;
                                                        str4 = str8;
                                                    }
                                                    byteBufferValue4.reuse();
                                                    hashSet5.remove(Integer.valueOf(intValue3));
                                                    sparseArray2 = sparseArray4;
                                                    ArrayList arrayList7 = (ArrayList) sparseArray2.get(intValue3);
                                                    if (arrayList7 != null) {
                                                        for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                                                            ((TLRPC.TL_forumTopic) arrayList7.get(i11)).topMessage = TLdeserialize2;
                                                        }
                                                    }
                                                    et7.d(TLdeserialize2, arrayList5, arrayList6, null);
                                                    try {
                                                        messageReplyHeader = TLdeserialize2.reply_to;
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        hashSet2 = hashSet5;
                                                    }
                                                    if (messageReplyHeader != null && messageReplyHeader.reply_to_msg_id != 0 && et7.v0(TLdeserialize2.action)) {
                                                        if (queryFinalized.isNull(2) || (byteBufferValue = queryFinalized.byteBufferValue(2)) == null) {
                                                            hashSet2 = hashSet5;
                                                        } else {
                                                            TLRPC.Message TLdeserialize3 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                            TLdeserialize2.replyMessage = TLdeserialize3;
                                                            hashSet2 = hashSet5;
                                                            try {
                                                                TLdeserialize3.readAttachPath(byteBufferValue, et7Var.getUserConfig().n);
                                                                byteBufferValue.reuse();
                                                                TLRPC.Message message = TLdeserialize2.replyMessage;
                                                                if (message != null) {
                                                                    et7.d(message, arrayList5, arrayList6, null);
                                                                }
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                                et7Var.p(e, true);
                                                                sparseArray4 = sparseArray2;
                                                                hashSet5 = hashSet2;
                                                                arrayList2 = arrayList;
                                                                str7 = str3;
                                                                str8 = str4;
                                                                i10 = 0;
                                                                i9 = 1;
                                                            }
                                                        }
                                                        if (TLdeserialize2.replyMessage == null) {
                                                            et7.c(TLdeserialize2, mv6Var3, mv6Var4);
                                                        }
                                                        sparseArray4 = sparseArray2;
                                                        hashSet5 = hashSet2;
                                                        arrayList2 = arrayList;
                                                        str7 = str3;
                                                        str8 = str4;
                                                        i10 = 0;
                                                        i9 = 1;
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    sQLiteCursor = sQLiteCursor2;
                                                    z = 1;
                                                    et7Var.p(e, z);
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
                                                sparseArray2 = sparseArray4;
                                            }
                                            hashSet2 = hashSet5;
                                            sparseArray4 = sparseArray2;
                                            hashSet5 = hashSet2;
                                            arrayList2 = arrayList;
                                            str7 = str3;
                                            str8 = str4;
                                            i10 = 0;
                                            i9 = 1;
                                        } catch (Exception e9) {
                                            e = e9;
                                            arrayList = arrayList2;
                                            sQLiteCursor = sQLiteCursor2;
                                            z = 1;
                                            et7Var.p(e, z);
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            arrayList2 = arrayList;
                                            consumer.x(arrayList2);
                                            return;
                                        }
                                    }
                                    arrayList = arrayList2;
                                    str = str7;
                                    str2 = str8;
                                    sparseArray = sparseArray4;
                                    hashSet = hashSet5;
                                } catch (Exception e10) {
                                    e = e10;
                                    arrayList = arrayList2;
                                    z = 1;
                                    sQLiteCursor = sQLiteCursor2;
                                    et7Var.p(e, z);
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
                                if (!hashSet.isEmpty()) {
                                    ?? r8 = 0;
                                    SQLiteCursor queryFinalized3 = et7Var.b.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = " + j6 + str2 + TextUtils.join(",", hashSet) + str, new Object[0]);
                                    while (queryFinalized3.next()) {
                                        try {
                                            int intValue4 = queryFinalized3.intValue(r8);
                                            NativeByteBuffer byteBufferValue5 = queryFinalized3.byteBufferValue(1);
                                            if (byteBufferValue5 != 0) {
                                                TLRPC.Message TLdeserialize4 = TLRPC.Message.TLdeserialize(byteBufferValue5, byteBufferValue5.readInt32(r8), r8);
                                                if (TLdeserialize4 != null) {
                                                    mv6Var = mv6Var3;
                                                    mv6Var2 = mv6Var4;
                                                    try {
                                                        TLdeserialize4.readAttachPath(byteBufferValue5, hwc.h(et7Var.currentAccount).n);
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        et7Var.p(e, true);
                                                        size = arrayList.size();
                                                        i = 0;
                                                        while (i < size) {
                                                        }
                                                        arrayList2 = arrayList;
                                                        et7Var.N0(mv6Var, mv6Var2, arrayList5, arrayList6, 0);
                                                        ArrayList arrayList8 = new ArrayList();
                                                        ArrayList arrayList9 = new ArrayList();
                                                        if (!arrayList6.isEmpty()) {
                                                        }
                                                        if (arrayList5.isEmpty()) {
                                                        }
                                                        cn.g3(new mr7(et7Var, arrayList9, arrayList8, b));
                                                        et7Var.M0(arrayList2, j6);
                                                        sQLiteCursor2.dispose();
                                                        consumer.x(arrayList2);
                                                        return;
                                                    }
                                                } else {
                                                    mv6Var = mv6Var3;
                                                    mv6Var2 = mv6Var4;
                                                }
                                                byteBufferValue5.reuse();
                                                hashSet.remove(Integer.valueOf(intValue4));
                                                et7.d(TLdeserialize4, arrayList5, arrayList6, null);
                                                ArrayList arrayList10 = (ArrayList) sparseArray.get(intValue4);
                                                if (arrayList10 != null) {
                                                    for (int i12 = 0; i12 < arrayList10.size(); i12++) {
                                                        ((TLRPC.TL_forumTopic) arrayList10.get(i12)).topMessage = TLdeserialize4;
                                                    }
                                                }
                                            } else {
                                                mv6Var = mv6Var3;
                                                mv6Var2 = mv6Var4;
                                            }
                                            mv6Var3 = mv6Var;
                                            mv6Var4 = mv6Var2;
                                            r8 = 0;
                                        } catch (Exception e13) {
                                            e = e13;
                                            mv6Var = mv6Var3;
                                            mv6Var2 = mv6Var4;
                                        }
                                    }
                                }
                                mv6Var = mv6Var3;
                                mv6Var2 = mv6Var4;
                                size = arrayList.size();
                                i = 0;
                                while (i < size) {
                                    ArrayList arrayList11 = arrayList;
                                    Object obj = arrayList11.get(i);
                                    i++;
                                    long n = km3.n(((TLRPC.TL_forumTopic) obj).from_id);
                                    if (n != 0) {
                                        if (n > 0) {
                                            if (!arrayList5.contains(Long.valueOf(n))) {
                                                arrayList5.add(Long.valueOf(n));
                                            }
                                        } else if (!arrayList6.contains(Long.valueOf(n))) {
                                            arrayList6.add(Long.valueOf(n));
                                        }
                                    }
                                    arrayList = arrayList11;
                                }
                                arrayList2 = arrayList;
                                et7Var.N0(mv6Var, mv6Var2, arrayList5, arrayList6, 0);
                                ArrayList arrayList82 = new ArrayList();
                                ArrayList arrayList92 = new ArrayList();
                                if (!arrayList6.isEmpty()) {
                                    et7Var.R(TextUtils.join(",", arrayList6), arrayList82);
                                }
                                if (arrayList5.isEmpty()) {
                                    b = 0;
                                    et7Var.m0(arrayList5, arrayList92, false);
                                } else {
                                    b = 0;
                                }
                                cn.g3(new mr7(et7Var, arrayList92, arrayList82, b));
                                et7Var.M0(arrayList2, j6);
                            } catch (Exception e14) {
                                e = e14;
                                z = 1;
                                sQLiteCursor = sQLiteCursor2;
                                et7Var.p(e, z);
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
                } catch (Exception e15) {
                    e = e15;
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
                h58 h58Var = (h58) this.c;
                long j7 = this.b;
                y69 y69Var = (y69) this.d;
                HashSet hashSet6 = new HashSet();
                Iterator<Map.Entry<String, ?>> it = pq7.v1(h58Var.currentAccount).c4.getAll().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key.startsWith("notify2_" + j7)) {
                        Integer z2 = Utilities.z(key.replace("notify2_" + j7, ""));
                        int intValue5 = z2.intValue();
                        if (intValue5 != 0 && h58Var.getMessagesController().s2(j7, intValue5, null) != h58Var.getMessagesController().s2(j7, 0L, null)) {
                            hashSet6.add(z2);
                        }
                    }
                }
                cn.g3(new d28(y69Var, hashSet6, b2));
                return;
            case 7:
                bga bgaVar = (bga) this.c;
                TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) this.d;
                long j8 = this.b;
                bgaVar.getClass();
                if (tL_dialog.folder_id == 1) {
                    SharedPreferences.Editor edit = pq7.v1(bgaVar.currentAccount).c4.edit();
                    edit.putBoolean("dialog_bar_archived" + j8, true);
                    edit.commit();
                }
                bgaVar.getMessagesController().W.k(tL_dialog.id, tL_dialog);
                bgaVar.getMessagesController().y.add(tL_dialog);
                bgaVar.getMessagesController().m5(null);
                bgaVar.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                hqc hqcVar = (hqc) this.c;
                j38.f(hqcVar.currentAccount).k(j38.O1, (fi7) this.d, Boolean.FALSE, Boolean.valueOf(hqcVar.B(this.b)));
                return;
            case 9:
                hqc hqcVar2 = (hqc) this.c;
                long j9 = this.b;
                String str9 = (String) this.d;
                synchronized (hqcVar2) {
                    hqcVar2.d.put(Long.valueOf(j9), str9);
                    LongSparseArray longSparseArray = hqcVar2.a;
                    bool = Boolean.TRUE;
                    longSparseArray.put(j9, bool);
                    hqcVar2.I();
                }
                j38.f(hqcVar2.currentAccount).k(j38.R1, Long.valueOf(j9), bool);
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                long j10 = this.b;
                b81[] b81VarArr = (b81[]) this.d;
                zArr[0] = false;
                if (j10 == -1) {
                    b81VarArr[0].setText(xo6.M0(2131743359, null));
                    n9c.X(b81VarArr[0], l8c.j7, null);
                    return;
                } else {
                    b81VarArr[0].setText(xo6.a0(null, null, 2131746796, Long.valueOf(j10)));
                    n9c.X(b81VarArr[0], l8c.q6, null);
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
                h31 h31Var = (h31) this.c;
                e eVar = (e) this.d;
                long j12 = this.b;
                if (h31Var != null) {
                    h31Var.run();
                }
                if (eVar != null) {
                    eVar.presentFragment(yx1.na(j12));
                    return;
                }
                return;
            case 13:
                long[] jArr = (long[]) this.c;
                long j13 = this.b;
                fl7 fl7Var = (fl7) this.d;
                jArr[0] = j13;
                fl7Var.run();
                return;
            case 14:
                yx1 yx1Var = (yx1) this.c;
                yx1Var.getMessagesController().o0(this.b, ((fi7) this.d).i1(), yx1Var.p6);
                return;
            case 15:
                ix1 ix1Var = (ix1) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                long j14 = this.b;
                yx1 yx1Var2 = ix1Var.a;
                i3 = ((e) yx1Var2).currentAccount;
                el.q0(eqa.B(i3).p0(arrayList12, j14, false, false, true, 0, 0, null, -1, 0L, yx1Var2.q7(), yx1Var2.C5), null, yx1Var2);
                return;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                o12 o12Var = (o12) this.d;
                long j15 = this.b;
                float f = ChatActivityEnterView.s9;
                o12Var.run();
                nnf.c(chatActivityEnterView.U, j15);
                return;
            case 17:
                a52 a52Var = (a52) this.c;
                fxd I = el.I(a52Var.getContext(), this.b, new d32(a52Var, (byte) 17), (h8c) this.d);
                a52Var.q1 = I != null ? (i01) I.b : null;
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
                ((k96) this.c).Vd(this.b, (TLRPC.Chat) this.d);
                return;
            case 28:
                j();
                return;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                long j16 = this.b;
                le6 le6Var = (le6) this.d;
                String str10 = LaunchActivity.J1;
                cn.g3(new k56(launchActivity, et7.a0(launchActivity.S).i0(j16), le6Var, b3));
                return;
        }
    }

    public /* synthetic */ ij2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
