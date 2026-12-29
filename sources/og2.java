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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class og2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ og2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        m72 m72Var;
        o72 o72Var = (o72) this.c;
        m72 m72Var2 = (m72) this.d;
        p72 p72Var = o72Var.T;
        if (!p72Var.N.M1 && o72Var.H == this.b && (m72Var = o72Var.J) == m72Var2) {
            p72Var.b0 = m72Var;
            p72Var.e0 = m72Var.a.a;
            p72Var.c0 = false;
            o72Var.K = 0.0f;
            o72Var.invalidate();
            ValueAnimator valueAnimator = p72Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            p72Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new k72(o72Var, (byte) 1));
            p72Var.d0.setDuration(200L);
            p72Var.d0.start();
            m72 m72Var3 = p72Var.b0;
            RectF e = m72Var3.e(m72Var3.c());
            RectF b = p72Var.b0.b();
            p72Var.V = (((p72Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            p72Var.U = (p72Var.T - e.top) / e.height();
            p72Var.W = b.width();
            p72Var.a0 = b.height();
            try {
                p72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        vh2 vh2Var = (vh2) this.c;
        k2d k2dVar = (k2d) this.d;
        vh2Var.getMessagesController().e0(vh2Var.Q, k2dVar);
        vh2Var.H0(this.b);
        if (vh2Var.n == null || k2dVar == null || !v41.a(vh2Var)) {
            return;
        }
        v41.D(vh2Var, k2dVar, vh2Var.n.title).j();
    }

    private final void c() {
        ((qb3) this.c).g.d(hef.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        ak3 ak3Var = (ak3) this.c;
        zj3 zj3Var = (zj3) this.d;
        xfb xfbVar = ak3Var.s;
        ArrayList arrayList = ak3Var.y;
        an3 an3Var = ak3Var.i0;
        if (an3Var == null || an3Var.getParentActivity() == null) {
            return;
        }
        int i = zj3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((xj3) arrayList.get(i2)).c;
            if (j != t9f.h(ak3Var.f).n && xfbVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (zj3Var.J && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(zj3Var.I));
            z3 = false;
            z2 = true;
        } else if (zj3Var.J || !xfbVar.K(zj3Var.I)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (xfbVar.J(((xj3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((xj3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((xj3) arrayList.get(i4)).c;
                if (!zj3Var.J && xfbVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == zj3Var.I) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        lmb orCreateStoryViewer = an3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.u(new tu((Object) ak3Var, this.b, (byte) 12));
        Context context = ak3Var.getContext();
        fgb a = fgb.a(ak3Var.h);
        a.e = new k61(ak3Var, z2, (byte) 4);
        a.f = ak3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void e() {
        an3 an3Var = (an3) this.c;
        p50 p50Var = (p50) this.d;
        if (an3Var.K.bot_admin_rights == null) {
            p50Var.run();
        } else {
            an3Var.getMessagesController().i5(-this.b, an3Var.getMessagesController().b2(Long.valueOf(an3Var.L)), an3Var.K.bot_admin_rights, null, false, an3Var, true, true, null, p50Var, new ao2(p50Var, (byte) 25));
        }
    }

    private final void f() {
        ((qm4) this.c).j.d(hef.a((Exception) this.d, this.b));
    }

    private final void g() {
        h15 h15Var = (h15) this.c;
        ((e15) this.d).d = null;
        h15Var.m(this.b);
    }

    private final void h() {
        x45 x45Var = (x45) this.c;
        ubf ubfVar = (ubf) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        x45Var.dismiss();
        if (ubfVar != null) {
            ubfVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        og5 og5Var = (og5) this.c;
        y1d y1dVar = (y1d) this.d;
        og5Var.getClass();
        rvc rvcVar = y1dVar.update;
        int i = 0;
        if (rvcVar instanceof zyc) {
            TLRPC.Message message = ((zyc) rvcVar).message;
            if (message != null && (message.action instanceof yec)) {
                i = message.id;
            }
        } else if (rvcVar instanceof nyc) {
            i = ((nyc) rvcVar).id;
        } else if (y1dVar.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= y1dVar.updates.size()) {
                    break;
                }
                rvc rvcVar2 = y1dVar.updates.get(i2);
                if (rvcVar2 instanceof zyc) {
                    TLRPC.Message message2 = ((zyc) rvcVar2).message;
                    if (message2 != null && (message2.action instanceof yec)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else {
                    if (rvcVar2 instanceof nyc) {
                        i = ((nyc) rvcVar2).id;
                        break;
                    }
                    i2++;
                }
            }
        }
        oe2 oe2Var = og5Var.S2;
        if (oe2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = oe2Var.k;
        Long valueOf = Long.valueOf(this.b);
        ne2 ne2Var = new ne2();
        ne2Var.a = i;
        ne2Var.b = true;
        ne2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, ne2Var);
        og5Var.z0(true);
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            yv1 ra = yv1.ra(l.longValue());
            T.presentFragment(ra);
            bxb O0 = mk7.w1(launchActivity.S).O0(Long.valueOf(-l.longValue()));
            if (O0 != null) {
                nm.i3(new x76(ra, this.b, O0, (byte) 0), 250L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0660  */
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
        int i2;
        byte b2 = 8;
        byte b3 = 9;
        int i3 = 2;
        int i4 = 1;
        ?? r9 = 0;
        switch (this.a) {
            case 0:
                ex7.f(((tg2) this.c).currentAccount).k(70, Long.valueOf(this.b), (l2d) this.d);
                return;
            case 1:
                zk6 zk6Var = (zk6) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                zk6Var.K.e(j);
                ifd ifdVar = (ifd) tLObject;
                int i5 = 0;
                while (i5 < ifdVar.messages.size()) {
                    if (!(ifdVar.messages.get(i5).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                        ifdVar.messages.remove(i5);
                        i5--;
                    }
                    i5++;
                }
                zk6Var.getMessagesStorage().s1(ifdVar.users, ifdVar.chats, true, true);
                zk6Var.getMessagesController().o4(ifdVar.users, false);
                zk6Var.getMessagesController().h4(ifdVar.chats, false);
                zk6Var.c.k(j, ifdVar.messages);
                ex7.e().k(ex7.O4, Long.valueOf(j), Integer.valueOf(zk6Var.currentAccount));
                return;
            case 2:
                mk7 mk7Var = (mk7) this.c;
                long j2 = this.b;
                ryc rycVar = (ryc) this.d;
                int i6 = mk7Var.currentAccount;
                int i7 = rycVar.msg_id;
                String str5 = rycVar.public_data;
                long j3 = rycVar.public_data_hash;
                String str6 = rycVar.chat_data;
                for (w1g w1gVar : z1g.a.values()) {
                    if (!w1gVar.k && w1gVar.b == i6 && w1gVar.c == j2 && w1gVar.d == i7) {
                        if (str5 != null) {
                            w1gVar.s = j3;
                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = w1gVar.t;
                            if (tL_messageMediaWidget != null) {
                                tL_messageMediaWidget.public_data_hash = j3;
                            }
                        }
                        z1g.a(w1gVar, str6 != null ? z1g.C(str6) : w1gVar.q, str5 != null ? z1g.C(str5) : w1gVar.r);
                    }
                }
                return;
            case 3:
                mk7 mk7Var2 = (mk7) this.c;
                ndd nddVar = (ndd) this.d;
                long j4 = this.b;
                mk7Var2.o4(nddVar.users, false);
                xr0.b(mk7Var2.currentAccount).c(-j4, nddVar.bot_id, nddVar.query_id, false);
                return;
            case 4:
                mk7 mk7Var3 = (mk7) this.c;
                efd efdVar = (efd) this.d;
                long j5 = this.b;
                mk7Var3.o4(efdVar.updates.users, false);
                mk7Var3.h4(efdVar.updates.chats, false);
                qk.f(mk7Var3.currentAccount, mk7Var3.O0(Long.valueOf(j5)), efdVar);
                return;
            case 5:
                cn7 cn7Var = (cn7) this.c;
                long j6 = this.b;
                Consumer consumer2 = (Consumer) this.d;
                String str7 = ")";
                String str8 = " AND mid IN (";
                try {
                    SQLiteDatabase sQLiteDatabase = cn7Var.b;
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
                                        arrayList = new ArrayList();
                                    } catch (Exception e) {
                                        e = e;
                                        consumer = consumer2;
                                        arrayList = arrayList2;
                                    }
                                    try {
                                        sparseArray2 = new SparseArray();
                                        hashSet = new HashSet();
                                        arrayList2 = arrayList;
                                    } catch (Exception e2) {
                                        e = e2;
                                        consumer = consumer2;
                                        sQLiteCursor = queryFinalized2;
                                        z = i4;
                                        try {
                                            cn7Var.p(e, z);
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
                                    }
                                    throw th;
                                }
                            } else {
                                sparseArray2 = sparseArray3;
                                hashSet = hashSet2;
                            }
                            try {
                                int intValue = queryFinalized2.intValue(r9);
                                NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(i4);
                                if (byteBufferValue2 != 0) {
                                    i = i4;
                                    try {
                                        TLRPC.TL_forumTopic TLdeserialize = TLRPC.TL_forumTopic.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r9), r9);
                                        if (TLdeserialize != null) {
                                            TLdeserialize.top_message = intValue;
                                            ArrayList arrayList4 = (ArrayList) sparseArray2.get(intValue);
                                            if (arrayList4 == null) {
                                                arrayList3 = new ArrayList();
                                                sparseArray2.put(intValue, arrayList3);
                                            } else {
                                                arrayList3 = arrayList4;
                                            }
                                            arrayList3.add(TLdeserialize);
                                            hashSet.add(Integer.valueOf(intValue));
                                            arrayList2.add(TLdeserialize);
                                            NativeByteBuffer byteBufferValue3 = queryFinalized2.byteBufferValue(i3);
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
                                        cn7Var.p(e, z);
                                        if (sQLiteCursor != null) {
                                        }
                                        arrayList2 = arrayList;
                                        consumer.x(arrayList2);
                                        return;
                                    }
                                } else {
                                    i = i4;
                                }
                                sparseArray3 = sparseArray2;
                                hashSet2 = hashSet;
                                i4 = i;
                                i3 = 2;
                                r9 = 0;
                            } catch (Exception e4) {
                                e = e4;
                                i = i4;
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
                    int i8 = i4;
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    sp6 sp6Var = new sp6();
                    sp6 sp6Var2 = new sp6();
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        consumer = consumer2;
                        sQLiteCursor2 = queryFinalized2;
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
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
                                int i9 = 0;
                                try {
                                    queryFinalized = sQLiteDatabase2.queryFinalized(sb2, new Object[0]);
                                    while (queryFinalized.next()) {
                                        try {
                                            int intValue3 = queryFinalized.intValue(i9);
                                            NativeByteBuffer byteBufferValue4 = queryFinalized.byteBufferValue(i8);
                                            if (byteBufferValue4 != null) {
                                                arrayList = arrayList2;
                                                try {
                                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                                    if (TLdeserialize2 != null) {
                                                        str3 = str7;
                                                        str4 = str8;
                                                        TLdeserialize2.readAttachPath(byteBufferValue4, t9f.h(cn7Var.currentAccount).n);
                                                    } else {
                                                        str3 = str7;
                                                        str4 = str8;
                                                    }
                                                    byteBufferValue4.reuse();
                                                    hashSet3.remove(Integer.valueOf(intValue3));
                                                    SparseArray sparseArray4 = sparseArray3;
                                                    ArrayList arrayList7 = (ArrayList) sparseArray4.get(intValue3);
                                                    if (arrayList7 != null) {
                                                        for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                                            ((TLRPC.TL_forumTopic) arrayList7.get(i10)).topMessage = TLdeserialize2;
                                                        }
                                                    }
                                                    cn7.d(TLdeserialize2, arrayList5, arrayList6, null);
                                                    try {
                                                        TLRPC.MessageReplyHeader messageReplyHeader = TLdeserialize2.reply_to;
                                                        if (messageReplyHeader == null || messageReplyHeader.reply_to_msg_id == 0 || !cn7.x0(TLdeserialize2.action)) {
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
                                                                    TLdeserialize3.readAttachPath(byteBufferValue, cn7Var.getUserConfig().n);
                                                                    byteBufferValue.reuse();
                                                                    TLRPC.Message message = TLdeserialize2.replyMessage;
                                                                    if (message != null) {
                                                                        cn7.d(message, arrayList5, arrayList6, null);
                                                                    }
                                                                } catch (Exception e6) {
                                                                    e = e6;
                                                                    cn7Var.p(e, true);
                                                                    queryFinalized = sQLiteCursor3;
                                                                    arrayList2 = arrayList;
                                                                    str7 = str3;
                                                                    str8 = str4;
                                                                    i9 = 0;
                                                                    i8 = 1;
                                                                }
                                                            }
                                                            if (TLdeserialize2.replyMessage == null) {
                                                                cn7.c(TLdeserialize2, sp6Var, sp6Var2);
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
                                                    cn7Var.p(e, z);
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
                                            i9 = 0;
                                            i8 = 1;
                                        } catch (Exception e9) {
                                            e = e9;
                                            arrayList = arrayList2;
                                            sQLiteCursor = sQLiteCursor2;
                                            z = 1;
                                            cn7Var.p(e, z);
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
                                } catch (Exception e10) {
                                    e = e10;
                                    arrayList = arrayList2;
                                    z = 1;
                                    sQLiteCursor = sQLiteCursor2;
                                    cn7Var.p(e, z);
                                    if (sQLiteCursor != null) {
                                    }
                                    arrayList2 = arrayList;
                                    consumer.x(arrayList2);
                                    return;
                                }
                                try {
                                    queryFinalized.dispose();
                                    if (!hashSet3.isEmpty()) {
                                        ?? r8 = 0;
                                        SQLiteCursor queryFinalized3 = cn7Var.b.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = " + j6 + str2 + TextUtils.join(",", hashSet3) + str, new Object[0]);
                                        while (queryFinalized3.next()) {
                                            try {
                                                int intValue4 = queryFinalized3.intValue(r8);
                                                NativeByteBuffer byteBufferValue5 = queryFinalized3.byteBufferValue(1);
                                                if (byteBufferValue5 != 0) {
                                                    TLRPC.Message TLdeserialize4 = TLRPC.Message.TLdeserialize(byteBufferValue5, byteBufferValue5.readInt32(r8), r8);
                                                    if (TLdeserialize4 != null) {
                                                        TLdeserialize4.readAttachPath(byteBufferValue5, t9f.h(cn7Var.currentAccount).n);
                                                    }
                                                    byteBufferValue5.reuse();
                                                    hashSet3.remove(Integer.valueOf(intValue4));
                                                    cn7.d(TLdeserialize4, arrayList5, arrayList6, null);
                                                    sparseArray = sparseArray3;
                                                    ArrayList arrayList8 = (ArrayList) sparseArray.get(intValue4);
                                                    if (arrayList8 != null) {
                                                        for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                            ((TLRPC.TL_forumTopic) arrayList8.get(i11)).topMessage = TLdeserialize4;
                                                        }
                                                    }
                                                } else {
                                                    sparseArray = sparseArray3;
                                                }
                                                sparseArray3 = sparseArray;
                                                r8 = 0;
                                            } catch (Exception e11) {
                                                cn7Var.p(e11, true);
                                            }
                                        }
                                    }
                                    int size = arrayList.size();
                                    int i12 = 0;
                                    while (i12 < size) {
                                        ArrayList arrayList9 = arrayList;
                                        Object obj = arrayList9.get(i12);
                                        i12++;
                                        long n = gj3.n(((TLRPC.TL_forumTopic) obj).from_id);
                                        if (n != 0) {
                                            if (n > 0) {
                                                if (!arrayList5.contains(Long.valueOf(n))) {
                                                    arrayList5.add(Long.valueOf(n));
                                                }
                                            } else if (!arrayList6.contains(Long.valueOf(n))) {
                                                arrayList6.add(Long.valueOf(n));
                                            }
                                        }
                                        arrayList = arrayList9;
                                    }
                                    arrayList2 = arrayList;
                                    cn7Var.P0(sp6Var, sp6Var2, arrayList5, arrayList6, 0);
                                    ArrayList arrayList10 = new ArrayList();
                                    ArrayList arrayList11 = new ArrayList();
                                    if (!arrayList6.isEmpty()) {
                                        cn7Var.T(TextUtils.join(",", arrayList6), arrayList10);
                                    }
                                    if (arrayList5.isEmpty()) {
                                        b = 0;
                                    } else {
                                        b = 0;
                                        cn7Var.o0(arrayList5, arrayList11, false);
                                    }
                                    nm.h3(new gl7(cn7Var, arrayList11, arrayList10, b));
                                    cn7Var.O0(arrayList2, j6);
                                } catch (Exception e12) {
                                    e = e12;
                                    z = 1;
                                    sQLiteCursor = sQLiteCursor2;
                                    cn7Var.p(e, z);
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
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e13) {
                            e = e13;
                            consumer = consumer2;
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
                dz7 dz7Var = (dz7) this.c;
                long j7 = this.b;
                xz8 xz8Var = (xz8) this.d;
                HashSet hashSet4 = new HashSet();
                Iterator<Map.Entry<String, ?>> it = mk7.w1(dz7Var.currentAccount).c4.getAll().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key.startsWith("notify2_" + j7)) {
                        Integer A = Utilities.A(key.replace("notify2_" + j7, ""));
                        int intValue5 = A.intValue();
                        if (intValue5 != 0 && dz7Var.getMessagesController().t2(j7, intValue5, null) != dz7Var.getMessagesController().t2(j7, 0L, null)) {
                            hashSet4.add(A);
                        }
                    }
                }
                nm.h3(new lv7(xz8Var, hashSet4, b3));
                return;
            case 7:
                t7a t7aVar = (t7a) this.c;
                q0c q0cVar = (q0c) this.d;
                long j8 = this.b;
                t7aVar.getClass();
                if (q0cVar.folder_id == 1) {
                    SharedPreferences.Editor edit = mk7.w1(t7aVar.currentAccount).c4.edit();
                    edit.putBoolean("dialog_bar_archived" + j8, true);
                    edit.commit();
                }
                t7aVar.getMessagesController().W.k(q0cVar.id, q0cVar);
                t7aVar.getMessagesController().y.add(q0cVar);
                t7aVar.getMessagesController().m5(null);
                t7aVar.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                x3f x3fVar = (x3f) this.c;
                ex7.f(x3fVar.currentAccount).k(ex7.O1, (dc7) this.d, Boolean.FALSE, Boolean.valueOf(x3fVar.F(this.b)));
                return;
            case 9:
                x3f x3fVar2 = (x3f) this.c;
                long j9 = this.b;
                String str9 = (String) this.d;
                synchronized (x3fVar2) {
                    x3fVar2.d.put(Long.valueOf(j9), str9);
                    LongSparseArray longSparseArray = x3fVar2.a;
                    bool = Boolean.TRUE;
                    longSparseArray.put(j9, bool);
                    x3fVar2.P();
                }
                ex7.f(x3fVar2.currentAccount).k(ex7.R1, Long.valueOf(j9), bool);
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                long j10 = this.b;
                s61[] s61VarArr = (s61[]) this.d;
                zArr[0] = false;
                if (j10 == -1) {
                    s61VarArr[0].setText(fj6.M0(2131743328, null));
                    ane.X(s61VarArr[0], yle.j7, null);
                    return;
                } else {
                    s61VarArr[0].setText(fj6.a0(null, null, 2131746766, Long.valueOf(j10)));
                    ane.X(s61VarArr[0], yle.q6, null);
                    return;
                }
            case 11:
                n40 n40Var = (n40) this.c;
                long j11 = this.b;
                Exception exc = (Exception) this.d;
                j50 j50Var = (j50) n40Var.c;
                if (j11 == j50Var.o) {
                    j50Var.n = null;
                    int i13 = j50Var.G;
                    if (i13 != 10 && i13 != 9) {
                        j50Var.h(exc);
                        return;
                    }
                    j50Var.h.a("capture error after session end", exc);
                    j50Var.c();
                    j50Var.v();
                    return;
                }
                return;
            case 12:
                a21 a21Var = (a21) this.c;
                e eVar = (e) this.d;
                long j12 = this.b;
                if (a21Var != null) {
                    a21Var.run();
                }
                if (eVar != null) {
                    eVar.presentFragment(yv1.ra(j12));
                    return;
                }
                return;
            case 13:
                long[] jArr = (long[]) this.c;
                long j13 = this.b;
                xe7 xe7Var = (xe7) this.d;
                jArr[0] = j13;
                xe7Var.run();
                return;
            case 14:
                yv1 yv1Var = (yv1) this.c;
                yv1Var.getMessagesController().p0(this.b, ((dc7) this.d).j1(), yv1Var.q6);
                return;
            case 15:
                kv1 kv1Var = (kv1) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                long j14 = this.b;
                yv1 yv1Var2 = kv1Var.a;
                i2 = ((e) yv1Var2).currentAccount;
                qk.q0(oha.B(i2).p0(arrayList12, j14, false, false, true, 0, 0, null, -1, 0L, yv1Var2.t7(), yv1Var2.D5), null, yv1Var2);
                return;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                nz1 nz1Var = (nz1) this.d;
                long j15 = this.b;
                float f = ChatActivityEnterView.s9;
                nz1Var.run();
                f1i.c(chatActivityEnterView.U, j15);
                return;
            case 17:
                w22 w22Var = (w22) this.c;
                j75 I = qk.I(w22Var.getContext(), this.b, new c12(w22Var, (byte) 17), (ule) this.d);
                w22Var.q1 = I != null ? (dz0) I.b : null;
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
                ((g36) this.c).ce(this.b, (bxb) this.d);
                return;
            case 28:
                j();
                return;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                long j16 = this.b;
                k86 k86Var = (k86) this.d;
                String str10 = LaunchActivity.I1;
                nm.h3(new hz5(launchActivity, cn7.c0(launchActivity.S).k0(j16), k86Var, b2));
                return;
        }
    }

    public /* synthetic */ og2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
