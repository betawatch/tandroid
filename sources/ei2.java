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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ei2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        v82 v82Var;
        x82 x82Var = (x82) this.c;
        v82 v82Var2 = (v82) this.d;
        y82 y82Var = x82Var.T;
        if (!y82Var.N.M1 && x82Var.H == this.b && (v82Var = x82Var.J) == v82Var2) {
            y82Var.b0 = v82Var;
            y82Var.e0 = v82Var.a.a;
            y82Var.c0 = false;
            x82Var.K = 0.0f;
            x82Var.invalidate();
            ValueAnimator valueAnimator = y82Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            y82Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new t82(x82Var, (byte) 1));
            y82Var.d0.setDuration(200L);
            y82Var.d0.start();
            v82 v82Var3 = y82Var.b0;
            RectF e = v82Var3.e(v82Var3.c());
            RectF b = y82Var.b0.b();
            y82Var.V = (((y82Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            y82Var.U = (y82Var.T - e.top) / e.height();
            y82Var.W = b.width();
            y82Var.a0 = b.height();
            try {
                y82Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        mj2 mj2Var = (mj2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        mj2Var.getMessagesController().d0(mj2Var.Q, user);
        mj2Var.H0(this.b);
        if (mj2Var.n == null || user == null || !d51.a(mj2Var)) {
            return;
        }
        d51.D(mj2Var, user, mj2Var.n.title).j();
    }

    private final void c() {
        ((qd3) this.c).g.c(kyc.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        zl3 zl3Var = (zl3) this.c;
        yl3 yl3Var = (yl3) this.d;
        vnb vnbVar = zl3Var.s;
        ArrayList arrayList = zl3Var.y;
        bp3 bp3Var = zl3Var.i0;
        if (bp3Var == null || bp3Var.getParentActivity() == null) {
            return;
        }
        int i = yl3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((wl3) arrayList.get(i2)).c;
            if (j != ztc.h(zl3Var.f).n && vnbVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (yl3Var.J && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(yl3Var.I));
            z3 = false;
            z2 = true;
        } else if (yl3Var.J || !vnbVar.K(yl3Var.I)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (vnbVar.J(((wl3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((wl3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((wl3) arrayList.get(i4)).c;
                if (!yl3Var.J && vnbVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == yl3Var.I) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        kub orCreateStoryViewer = bp3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.u(new ju((Object) zl3Var, this.b, (byte) 13));
        Context context = zl3Var.getContext();
        dob a = dob.a(zl3Var.h);
        a.e = new t61((byte) 4, zl3Var, z2);
        a.f = zl3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void e() {
        bp3 bp3Var = (bp3) this.c;
        g50 g50Var = (g50) this.d;
        if (bp3Var.K.bot_admin_rights == null) {
            g50Var.run();
        } else {
            bp3Var.getMessagesController().e5(-this.b, bp3Var.getMessagesController().X1(Long.valueOf(bp3Var.L)), bp3Var.K.bot_admin_rights, null, false, bp3Var, true, true, null, g50Var, new lz2(g50Var, (byte) 22));
        }
    }

    private final void f() {
        ((mp4) this.c).j.c(kyc.a((Exception) this.d, this.b));
    }

    private final void g() {
        i45 i45Var = (i45) this.c;
        ((f45) this.d).d = null;
        i45Var.m(this.b);
    }

    private final void h() {
        u75 u75Var = (u75) this.c;
        yvc yvcVar = (yvc) this.d;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        u75Var.dismiss();
        if (yvcVar != null) {
            yvcVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        rk5 rk5Var = (rk5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        rk5Var.getClass();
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
        bg2 bg2Var = rk5Var.S2;
        if (bg2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = bg2Var.k;
        Long valueOf = Long.valueOf(this.b);
        ag2 ag2Var = new ag2();
        ag2Var.a = i;
        ag2Var.b = true;
        ag2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, ag2Var);
        rk5Var.x0(true);
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            zw1 ka = zw1.ka(l.longValue());
            S.presentFragment(ka);
            TLRPC.Chat M0 = ep7.s1(launchActivity.S).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                cm.g3(new rc6(ka, this.b, M0, (byte) 0), 250L);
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
        cu6 cu6Var;
        cu6 cu6Var2;
        String sb;
        int i2;
        ArrayList arrayList5;
        cu6 cu6Var3;
        cu6 cu6Var4;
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
        byte b2 = 4;
        byte b3 = 6;
        int i6 = 2;
        int i7 = 1;
        ?? r10 = 0;
        switch (this.a) {
            case 0:
                v18.f(((ki2) this.c).currentAccount).k(70, Long.valueOf(this.b), (TLRPC.UserFull) this.d);
                return;
            case 1:
                jp6 jp6Var = (jp6) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                jp6Var.K.e(j);
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                int i8 = 0;
                while (i8 < messages_messages.messages.size()) {
                    if (!(messages_messages.messages.get(i8).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                        messages_messages.messages.remove(i8);
                        i8--;
                    }
                    i8++;
                }
                jp6Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                jp6Var.getMessagesController().k4(messages_messages.users, false);
                jp6Var.getMessagesController().d4(messages_messages.chats, false);
                jp6Var.c.k(j, messages_messages.messages);
                v18.e().k(v18.K4, Long.valueOf(j), Integer.valueOf(jp6Var.currentAccount));
                return;
            case 2:
                ep7 ep7Var = (ep7) this.c;
                long j2 = this.b;
                TL_update.TL_updateMessageWidgetData tL_updateMessageWidgetData = (TL_update.TL_updateMessageWidgetData) this.d;
                int i9 = ep7Var.currentAccount;
                int i10 = tL_updateMessageWidgetData.msg_id;
                String str5 = tL_updateMessageWidgetData.public_data;
                long j3 = tL_updateMessageWidgetData.public_data_hash;
                String str6 = tL_updateMessageWidgetData.chat_data;
                for (xld xldVar : amd.a.values()) {
                    if (!xldVar.k && xldVar.b == i9 && xldVar.c == j2 && xldVar.d == i10) {
                        if (str5 != null) {
                            xldVar.s = j3;
                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = xldVar.t;
                            if (tL_messageMediaWidget != null) {
                                tL_messageMediaWidget.public_data_hash = j3;
                            }
                        }
                        amd.a(xldVar, str6 != null ? amd.D(str6) : xldVar.q, str5 != null ? amd.D(str5) : xldVar.r);
                    }
                }
                return;
            case 3:
                ep7 ep7Var2 = (ep7) this.c;
                TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = (TLRPC.TL_chatInviteJoinResultWebView) this.d;
                long j4 = this.b;
                ep7Var2.k4(tL_chatInviteJoinResultWebView.users, false);
                as0.b(ep7Var2.currentAccount).c(-j4, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            case 4:
                ep7 ep7Var3 = (ep7) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.d;
                long j5 = this.b;
                ep7Var3.k4(tL_messages_invitedUsers.updates.users, false);
                ep7Var3.d4(tL_messages_invitedUsers.updates.chats, false);
                ek.f(ep7Var3.currentAccount, ep7Var3.M0(Long.valueOf(j5)), tL_messages_invitedUsers);
                return;
            case 5:
                sr7 sr7Var = (sr7) this.c;
                long j6 = this.b;
                Consumer consumer2 = (Consumer) this.d;
                String str7 = ")";
                String str8 = " AND mid IN (";
                String str9 = ",";
                try {
                    SQLiteDatabase sQLiteDatabase = sr7Var.b;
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
                                            sr7Var.p(e, z);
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
                    cu6Var = new cu6();
                    cu6Var2 = new cu6();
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
                    SQLiteDatabase sQLiteDatabase2 = sr7Var.b;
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
                                                TLdeserialize2.readAttachPath(byteBufferValue4, ztc.h(sr7Var.currentAccount).n);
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
                                            sr7.d(TLdeserialize2, arrayList3, arrayList4, null);
                                            try {
                                                TLRPC.MessageReplyHeader messageReplyHeader = TLdeserialize2.reply_to;
                                                if (messageReplyHeader == null || messageReplyHeader.reply_to_msg_id == 0 || !sr7.v0(TLdeserialize2.action)) {
                                                    str2 = str9;
                                                } else {
                                                    if (queryFinalized2.isNull(2) || (byteBufferValue = queryFinalized2.byteBufferValue(2)) == null) {
                                                        str2 = str9;
                                                    } else {
                                                        TLRPC.Message TLdeserialize3 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        TLdeserialize2.replyMessage = TLdeserialize3;
                                                        str2 = str9;
                                                        try {
                                                            TLdeserialize3.readAttachPath(byteBufferValue, sr7Var.getUserConfig().n);
                                                            byteBufferValue.reuse();
                                                            TLRPC.Message message = TLdeserialize2.replyMessage;
                                                            if (message != null) {
                                                                sr7.d(message, arrayList3, arrayList4, null);
                                                            }
                                                        } catch (Exception e8) {
                                                            e = e8;
                                                            sr7Var.p(e, true);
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
                                                        sr7.c(TLdeserialize2, cu6Var, cu6Var2);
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
                                            sr7Var.p(e, z);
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
                                    sr7Var.p(e, z);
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
                                    cu6Var3 = cu6Var;
                                    cu6Var4 = cu6Var2;
                                    str = str10;
                                } else {
                                    SQLiteDatabase sQLiteDatabase3 = sr7Var.b;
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
                                                    cu6Var3 = cu6Var;
                                                    cu6Var4 = cu6Var2;
                                                    try {
                                                        TLdeserialize4.readAttachPath(byteBufferValue5, ztc.h(sr7Var.currentAccount).n);
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        sr7Var.p(e, true);
                                                        size = arrayList5.size();
                                                        i3 = 0;
                                                        while (true) {
                                                            arrayList = arrayList5;
                                                            if (i3 >= size) {
                                                            }
                                                            e = e;
                                                            sQLiteCursor = sQLiteCursor2;
                                                            z = 1;
                                                            sr7Var.p(e, z);
                                                            if (sQLiteCursor != null) {
                                                            }
                                                            consumer.x(arrayList);
                                                            return;
                                                            arrayList5 = arrayList;
                                                        }
                                                    }
                                                } else {
                                                    cu6Var3 = cu6Var;
                                                    cu6Var4 = cu6Var2;
                                                }
                                                byteBufferValue5.reuse();
                                                hashSet3.remove(Integer.valueOf(intValue4));
                                                sr7.d(TLdeserialize4, arrayList3, arrayList4, null);
                                                ArrayList arrayList10 = (ArrayList) sparseArray4.get(intValue4);
                                                if (arrayList10 != null) {
                                                    for (int i12 = 0; i12 < arrayList10.size(); i12++) {
                                                        ((TLRPC.TL_forumTopic) arrayList10.get(i12)).topMessage = TLdeserialize4;
                                                    }
                                                }
                                            } else {
                                                cu6Var3 = cu6Var;
                                                cu6Var4 = cu6Var2;
                                            }
                                            cu6Var = cu6Var3;
                                            cu6Var2 = cu6Var4;
                                            r9 = 0;
                                        } catch (Exception e13) {
                                            e = e13;
                                            cu6Var3 = cu6Var;
                                            cu6Var4 = cu6Var2;
                                        }
                                    }
                                    cu6Var3 = cu6Var;
                                    cu6Var4 = cu6Var2;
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
                            sr7Var.p(e, z);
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
                                    long n = gl3.n(((TLRPC.TL_forumTopic) obj).from_id);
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
                                sr7Var.N0(cu6Var3, cu6Var4, arrayList3, arrayList4, 0);
                                ArrayList arrayList11 = new ArrayList();
                                ArrayList arrayList12 = new ArrayList();
                                if (!arrayList4.isEmpty()) {
                                    sr7Var.R(TextUtils.join(str, arrayList4), arrayList11);
                                }
                                if (arrayList3.isEmpty()) {
                                    b = 0;
                                } else {
                                    b = 0;
                                    sr7Var.m0(arrayList3, arrayList12, false);
                                }
                                cm.f3(new aq7(sr7Var, arrayList12, arrayList11, b));
                                sr7Var.M0(arrayList, j6);
                            }
                            e = e16;
                            sQLiteCursor = sQLiteCursor2;
                            z = 1;
                            sr7Var.p(e, z);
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
                t38 t38Var = (t38) this.c;
                long j7 = this.b;
                l59 l59Var = (l59) this.d;
                HashSet hashSet4 = new HashSet();
                Iterator<Map.Entry<String, ?>> it = ep7.s1(t38Var.currentAccount).c4.getAll().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key.startsWith("notify2_" + j7)) {
                        Integer z2 = Utilities.z(key.replace("notify2_" + j7, ""));
                        int intValue5 = z2.intValue();
                        if (intValue5 != 0 && t38Var.getMessagesController().p2(j7, intValue5, null) != t38Var.getMessagesController().p2(j7, 0L, null)) {
                            hashSet4.add(z2);
                        }
                    }
                }
                cm.f3(new j18(l59Var, hashSet4, b2));
                return;
            case 7:
                lea leaVar = (lea) this.c;
                TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) this.d;
                long j8 = this.b;
                leaVar.getClass();
                if (tL_dialog.folder_id == 1) {
                    SharedPreferences.Editor edit = ep7.s1(leaVar.currentAccount).c4.edit();
                    edit.putBoolean("dialog_bar_archived" + j8, true);
                    edit.commit();
                }
                leaVar.getMessagesController().W.k(tL_dialog.id, tL_dialog);
                leaVar.getMessagesController().y.add(tL_dialog);
                leaVar.getMessagesController().i5(null);
                leaVar.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                boc bocVar = (boc) this.c;
                v18.f(bocVar.currentAccount).k(v18.O1, (ug7) this.d, Boolean.FALSE, Boolean.valueOf(bocVar.B(this.b)));
                return;
            case 9:
                boc bocVar2 = (boc) this.c;
                long j9 = this.b;
                String str13 = (String) this.d;
                synchronized (bocVar2) {
                    bocVar2.d.put(Long.valueOf(j9), str13);
                    LongSparseArray longSparseArray = bocVar2.a;
                    bool = Boolean.TRUE;
                    longSparseArray.put(j9, bool);
                    bocVar2.I();
                }
                v18.f(bocVar2.currentAccount).k(v18.R1, Long.valueOf(j9), bool);
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                long j10 = this.b;
                b71[] b71VarArr = (b71[]) this.d;
                zArr[0] = false;
                if (j10 == -1) {
                    b71VarArr[0].setText(on6.M0(2131743435, null));
                    m7c.X(b71VarArr[0], j6c.j7, null);
                    return;
                } else {
                    b71VarArr[0].setText(on6.a0(null, null, 2131746841, Long.valueOf(j10)));
                    m7c.X(b71VarArr[0], j6c.q6, null);
                    return;
                }
            case 11:
                d40 d40Var = (d40) this.c;
                long j11 = this.b;
                Exception exc = (Exception) this.d;
                a50 a50Var = (a50) d40Var.c;
                if (j11 == a50Var.o) {
                    a50Var.n = null;
                    int i13 = a50Var.G;
                    if (i13 != 10 && i13 != 9) {
                        a50Var.h(exc);
                        return;
                    }
                    a50Var.h.a("capture error after session end", exc);
                    a50Var.c();
                    a50Var.v();
                    return;
                }
                return;
            case 12:
                m21 m21Var = (m21) this.c;
                e eVar = (e) this.d;
                long j12 = this.b;
                if (m21Var != null) {
                    m21Var.run();
                }
                if (eVar != null) {
                    eVar.presentFragment(zw1.ka(j12));
                    return;
                }
                return;
            case 13:
                long[] jArr = (long[]) this.c;
                long j13 = this.b;
                tj7 tj7Var = (tj7) this.d;
                jArr[0] = j13;
                tj7Var.run();
                return;
            case 14:
                zw1 zw1Var = (zw1) this.c;
                zw1Var.getMessagesController().o0(this.b, ((ug7) this.d).f1(), zw1Var.o6);
                return;
            case 15:
                jw1 jw1Var = (jw1) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                long j14 = this.b;
                zw1 zw1Var2 = jw1Var.a;
                i5 = ((e) zw1Var2).currentAccount;
                ek.q0(noa.B(i5).p0(arrayList13, j14, false, false, true, 0, 0, null, -1, 0L, zw1Var2.p7(), zw1Var2.B5), null, zw1Var2);
                return;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                q02 q02Var = (q02) this.d;
                long j15 = this.b;
                float f = ChatActivityEnterView.j9;
                q02Var.run();
                alf.c(chatActivityEnterView.U, j15);
                return;
            case 17:
                d42 d42Var = (d42) this.c;
                sud I = ek.I(d42Var.getContext(), this.b, new g22(d42Var, (byte) 17), (f6c) this.d);
                d42Var.q1 = I != null ? (jz0) I.b : null;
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
                ((c86) this.c).Pd(this.b, (TLRPC.Chat) this.d);
                return;
            case 28:
                j();
                return;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                long j16 = this.b;
                ed6 ed6Var = (ed6) this.d;
                String str14 = LaunchActivity.G1;
                cm.f3(new t46(launchActivity, sr7.a0(launchActivity.S).i0(j16), ed6Var, b3));
                return;
        }
    }

    public /* synthetic */ ei2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
