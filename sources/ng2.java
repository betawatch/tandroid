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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ng2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        l72 l72Var;
        n72 n72Var = (n72) this.c;
        l72 l72Var2 = (l72) this.d;
        o72 o72Var = n72Var.T;
        if (!o72Var.N.M1 && n72Var.H == this.b && (l72Var = n72Var.J) == l72Var2) {
            o72Var.b0 = l72Var;
            o72Var.e0 = l72Var.a.a;
            o72Var.c0 = false;
            n72Var.K = 0.0f;
            n72Var.invalidate();
            ValueAnimator valueAnimator = o72Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            o72Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new j72(n72Var, (byte) 1));
            o72Var.d0.setDuration(200L);
            o72Var.d0.start();
            l72 l72Var3 = o72Var.b0;
            RectF e = l72Var3.e(l72Var3.c());
            RectF b = o72Var.b0.b();
            o72Var.V = (((o72Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            o72Var.U = (o72Var.T - e.top) / e.height();
            o72Var.W = b.width();
            o72Var.a0 = b.height();
            try {
                o72Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        uh2 uh2Var = (uh2) this.c;
        qzc qzcVar = (qzc) this.d;
        uh2Var.getMessagesController().e0(uh2Var.Q, qzcVar);
        uh2Var.H0(this.b);
        if (uh2Var.n == null || qzcVar == null || !u41.a(uh2Var)) {
            return;
        }
        u41.D(uh2Var, qzcVar, uh2Var.n.title).j();
    }

    private final void c() {
        ((pb3) this.c).g.d(laf.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        zj3 zj3Var = (zj3) this.c;
        yj3 yj3Var = (yj3) this.d;
        deb debVar = zj3Var.s;
        ArrayList arrayList = zj3Var.y;
        zm3 zm3Var = zj3Var.i0;
        if (zm3Var == null || zm3Var.getParentActivity() == null) {
            return;
        }
        int i = yj3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((wj3) arrayList.get(i2)).c;
            if (j != b6f.h(zj3Var.f).n && debVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (yj3Var.J && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(yj3Var.I));
            z3 = false;
            z2 = true;
        } else if (yj3Var.J || !debVar.K(yj3Var.I)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (debVar.J(((wj3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((wj3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((wj3) arrayList.get(i4)).c;
                if (!yj3Var.J && debVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == yj3Var.I) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        qkb orCreateStoryViewer = zm3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.u(new tu((Object) zj3Var, this.b, (byte) 12));
        Context context = zj3Var.getContext();
        leb a = leb.a(zj3Var.h);
        a.e = new j61(zj3Var, z2, (byte) 4);
        a.f = zj3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void e() {
        zm3 zm3Var = (zm3) this.c;
        p50 p50Var = (p50) this.d;
        if (zm3Var.K.bot_admin_rights == null) {
            p50Var.run();
        } else {
            zm3Var.getMessagesController().k5(-this.b, zm3Var.getMessagesController().b2(Long.valueOf(zm3Var.L)), zm3Var.K.bot_admin_rights, null, false, zm3Var, true, true, null, p50Var, new zn2(p50Var, (byte) 25));
        }
    }

    private final void f() {
        ((pm4) this.c).j.d(laf.a((Exception) this.d, this.b));
    }

    private final void g() {
        g15 g15Var = (g15) this.c;
        ((d15) this.d).d = null;
        g15Var.m(this.b);
    }

    private final void h() {
        w45 w45Var = (w45) this.c;
        d8f d8fVar = (d8f) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        w45Var.dismiss();
        if (d8fVar != null) {
            d8fVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        mg5 mg5Var = (mg5) this.c;
        ezc ezcVar = (ezc) this.d;
        mg5Var.getClass();
        zsc zscVar = ezcVar.update;
        int i = 0;
        if (zscVar instanceof gwc) {
            TLRPC.Message message = ((gwc) zscVar).message;
            if (message != null && (message.action instanceof gcc)) {
                i = message.id;
            }
        } else if (zscVar instanceof uvc) {
            i = ((uvc) zscVar).id;
        } else if (ezcVar.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= ezcVar.updates.size()) {
                    break;
                }
                zsc zscVar2 = ezcVar.updates.get(i2);
                if (zscVar2 instanceof gwc) {
                    TLRPC.Message message2 = ((gwc) zscVar2).message;
                    if (message2 != null && (message2.action instanceof gcc)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else {
                    if (zscVar2 instanceof uvc) {
                        i = ((uvc) zscVar2).id;
                        break;
                    }
                    i2++;
                }
            }
        }
        ne2 ne2Var = mg5Var.S2;
        if (ne2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = ne2Var.k;
        Long valueOf = Long.valueOf(this.b);
        me2 me2Var = new me2();
        me2Var.a = i;
        me2Var.b = true;
        me2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, me2Var);
        mg5Var.z0(true);
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            yv1 ra = yv1.ra(l.longValue());
            T.presentFragment(ra);
            tub O0 = gj7.w1(launchActivity.S).O0(Long.valueOf(-l.longValue()));
            if (O0 != null) {
                nm.i3(new u76(ra, this.b, O0, (byte) 0), 250L);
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
        xo6 xo6Var;
        xo6 xo6Var2;
        String sb;
        int i2;
        ArrayList arrayList5;
        xo6 xo6Var3;
        xo6 xo6Var4;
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
                yv7.f(((sg2) this.c).currentAccount).k(70, Long.valueOf(this.b), (rzc) this.d);
                return;
            case 1:
                ek6 ek6Var = (ek6) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                ek6Var.K.e(j);
                pcd pcdVar = (pcd) tLObject;
                int i8 = 0;
                while (i8 < pcdVar.messages.size()) {
                    if (!(pcdVar.messages.get(i8).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                        pcdVar.messages.remove(i8);
                        i8--;
                    }
                    i8++;
                }
                ek6Var.getMessagesStorage().r1(pcdVar.users, pcdVar.chats, true, true);
                ek6Var.getMessagesController().q4(pcdVar.users, false);
                ek6Var.getMessagesController().j4(pcdVar.chats, false);
                ek6Var.c.k(j, pcdVar.messages);
                yv7.e().k(yv7.O4, Long.valueOf(j), Integer.valueOf(ek6Var.currentAccount));
                return;
            case 2:
                gj7 gj7Var = (gj7) this.c;
                long j2 = this.b;
                yvc yvcVar = (yvc) this.d;
                int i9 = gj7Var.currentAccount;
                int i10 = yvcVar.msg_id;
                String str5 = yvcVar.public_data;
                long j3 = yvcVar.public_data_hash;
                String str6 = yvcVar.chat_data;
                for (cyf cyfVar : fyf.a.values()) {
                    if (!cyfVar.k && cyfVar.b == i9 && cyfVar.c == j2 && cyfVar.d == i10) {
                        if (str5 != null) {
                            cyfVar.s = j3;
                            TLRPC.TL_messageMediaWidget tL_messageMediaWidget = cyfVar.t;
                            if (tL_messageMediaWidget != null) {
                                tL_messageMediaWidget.public_data_hash = j3;
                            }
                        }
                        fyf.a(cyfVar, str6 != null ? fyf.C(str6) : cyfVar.q, str5 != null ? fyf.C(str5) : cyfVar.r);
                    }
                }
                return;
            case 3:
                gj7 gj7Var2 = (gj7) this.c;
                tad tadVar = (tad) this.d;
                long j4 = this.b;
                gj7Var2.q4(tadVar.users, false);
                xr0.b(gj7Var2.currentAccount).c(-j4, tadVar.bot_id, tadVar.query_id, false);
                return;
            case 4:
                gj7 gj7Var3 = (gj7) this.c;
                kcd kcdVar = (kcd) this.d;
                long j5 = this.b;
                gj7Var3.q4(kcdVar.updates.users, false);
                gj7Var3.j4(kcdVar.updates.chats, false);
                qk.f(gj7Var3.currentAccount, gj7Var3.O0(Long.valueOf(j5)), kcdVar);
                return;
            case 5:
                xl7 xl7Var = (xl7) this.c;
                long j6 = this.b;
                Consumer consumer2 = (Consumer) this.d;
                String str7 = ")";
                String str8 = " AND mid IN (";
                String str9 = ",";
                try {
                    SQLiteDatabase sQLiteDatabase = xl7Var.b;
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
                                            xl7Var.p(e, z);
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
                    xo6Var = new xo6();
                    xo6Var2 = new xo6();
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
                    SQLiteDatabase sQLiteDatabase2 = xl7Var.b;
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
                                                TLdeserialize2.readAttachPath(byteBufferValue4, b6f.h(xl7Var.currentAccount).n);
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
                                            xl7.d(TLdeserialize2, arrayList3, arrayList4, null);
                                            try {
                                                TLRPC.MessageReplyHeader messageReplyHeader = TLdeserialize2.reply_to;
                                                if (messageReplyHeader == null || messageReplyHeader.reply_to_msg_id == 0 || !xl7.w0(TLdeserialize2.action)) {
                                                    str2 = str9;
                                                } else {
                                                    if (queryFinalized2.isNull(2) || (byteBufferValue = queryFinalized2.byteBufferValue(2)) == null) {
                                                        str2 = str9;
                                                    } else {
                                                        TLRPC.Message TLdeserialize3 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                        TLdeserialize2.replyMessage = TLdeserialize3;
                                                        str2 = str9;
                                                        try {
                                                            TLdeserialize3.readAttachPath(byteBufferValue, xl7Var.getUserConfig().n);
                                                            byteBufferValue.reuse();
                                                            TLRPC.Message message = TLdeserialize2.replyMessage;
                                                            if (message != null) {
                                                                xl7.d(message, arrayList3, arrayList4, null);
                                                            }
                                                        } catch (Exception e8) {
                                                            e = e8;
                                                            xl7Var.p(e, true);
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
                                                        xl7.c(TLdeserialize2, xo6Var, xo6Var2);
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
                                            xl7Var.p(e, z);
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
                                    xl7Var.p(e, z);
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
                                    xo6Var3 = xo6Var;
                                    xo6Var4 = xo6Var2;
                                    str = str10;
                                } else {
                                    SQLiteDatabase sQLiteDatabase3 = xl7Var.b;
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
                                                    xo6Var3 = xo6Var;
                                                    xo6Var4 = xo6Var2;
                                                    try {
                                                        TLdeserialize4.readAttachPath(byteBufferValue5, b6f.h(xl7Var.currentAccount).n);
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        xl7Var.p(e, true);
                                                        size = arrayList5.size();
                                                        i3 = 0;
                                                        while (true) {
                                                            arrayList = arrayList5;
                                                            if (i3 >= size) {
                                                            }
                                                            e = e;
                                                            sQLiteCursor = sQLiteCursor2;
                                                            z = 1;
                                                            xl7Var.p(e, z);
                                                            if (sQLiteCursor != null) {
                                                            }
                                                            consumer.x(arrayList);
                                                            return;
                                                            arrayList5 = arrayList;
                                                        }
                                                    }
                                                } else {
                                                    xo6Var3 = xo6Var;
                                                    xo6Var4 = xo6Var2;
                                                }
                                                byteBufferValue5.reuse();
                                                hashSet3.remove(Integer.valueOf(intValue4));
                                                xl7.d(TLdeserialize4, arrayList3, arrayList4, null);
                                                ArrayList arrayList10 = (ArrayList) sparseArray4.get(intValue4);
                                                if (arrayList10 != null) {
                                                    for (int i12 = 0; i12 < arrayList10.size(); i12++) {
                                                        ((TLRPC.TL_forumTopic) arrayList10.get(i12)).topMessage = TLdeserialize4;
                                                    }
                                                }
                                            } else {
                                                xo6Var3 = xo6Var;
                                                xo6Var4 = xo6Var2;
                                            }
                                            xo6Var = xo6Var3;
                                            xo6Var2 = xo6Var4;
                                            r9 = 0;
                                        } catch (Exception e13) {
                                            e = e13;
                                            xo6Var3 = xo6Var;
                                            xo6Var4 = xo6Var2;
                                        }
                                    }
                                    xo6Var3 = xo6Var;
                                    xo6Var4 = xo6Var2;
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
                            xl7Var.p(e, z);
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
                                    long n = fj3.n(((TLRPC.TL_forumTopic) obj).from_id);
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
                                xl7Var.O0(xo6Var3, xo6Var4, arrayList3, arrayList4, 0);
                                ArrayList arrayList11 = new ArrayList();
                                ArrayList arrayList12 = new ArrayList();
                                if (!arrayList4.isEmpty()) {
                                    xl7Var.S(TextUtils.join(str, arrayList4), arrayList11);
                                }
                                if (arrayList3.isEmpty()) {
                                    b = 0;
                                } else {
                                    b = 0;
                                    xl7Var.n0(arrayList3, arrayList12, false);
                                }
                                nm.h3(new bk7(xl7Var, arrayList12, arrayList11, b));
                                xl7Var.N0(arrayList, j6);
                            }
                            e = e16;
                            sQLiteCursor = sQLiteCursor2;
                            z = 1;
                            xl7Var.p(e, z);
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
                xx7 xx7Var = (xx7) this.c;
                long j7 = this.b;
                fy8 fy8Var = (fy8) this.d;
                HashSet hashSet4 = new HashSet();
                Iterator<Map.Entry<String, ?>> it = gj7.w1(xx7Var.currentAccount).c4.getAll().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key.startsWith("notify2_" + j7)) {
                        Integer A = Utilities.A(key.replace("notify2_" + j7, ""));
                        int intValue5 = A.intValue();
                        if (intValue5 != 0 && xx7Var.getMessagesController().t2(j7, intValue5, null) != xx7Var.getMessagesController().t2(j7, 0L, null)) {
                            hashSet4.add(A);
                        }
                    }
                }
                nm.h3(new wu7(fy8Var, hashSet4, b2));
                return;
            case 7:
                y5a y5aVar = (y5a) this.c;
                iyb iybVar = (iyb) this.d;
                long j8 = this.b;
                y5aVar.getClass();
                if (iybVar.folder_id == 1) {
                    SharedPreferences.Editor edit = gj7.w1(y5aVar.currentAccount).c4.edit();
                    edit.putBoolean("dialog_bar_archived" + j8, true);
                    edit.commit();
                }
                y5aVar.getMessagesController().W.k(iybVar.id, iybVar);
                y5aVar.getMessagesController().y.add(iybVar);
                y5aVar.getMessagesController().o5(null);
                y5aVar.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                i0f i0fVar = (i0f) this.c;
                yv7.f(i0fVar.currentAccount).k(yv7.O1, (xa7) this.d, Boolean.FALSE, Boolean.valueOf(i0fVar.C(this.b)));
                return;
            case 9:
                i0f i0fVar2 = (i0f) this.c;
                long j9 = this.b;
                String str13 = (String) this.d;
                synchronized (i0fVar2) {
                    i0fVar2.d.put(Long.valueOf(j9), str13);
                    LongSparseArray longSparseArray = i0fVar2.a;
                    bool = Boolean.TRUE;
                    longSparseArray.put(j9, bool);
                    i0fVar2.J();
                }
                yv7.f(i0fVar2.currentAccount).k(yv7.R1, Long.valueOf(j9), bool);
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                long j10 = this.b;
                r61[] r61VarArr = (r61[]) this.d;
                zArr[0] = false;
                if (j10 == -1) {
                    r61VarArr[0].setText(ki6.M0(2131743362, null));
                    cke.X(r61VarArr[0], aje.j7, null);
                    return;
                } else {
                    r61VarArr[0].setText(ki6.a0(null, null, 2131746799, Long.valueOf(j10)));
                    cke.X(r61VarArr[0], aje.q6, null);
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
                z11 z11Var = (z11) this.c;
                e eVar = (e) this.d;
                long j12 = this.b;
                if (z11Var != null) {
                    z11Var.run();
                }
                if (eVar != null) {
                    eVar.presentFragment(yv1.ra(j12));
                    return;
                }
                return;
            case 13:
                long[] jArr = (long[]) this.c;
                long j13 = this.b;
                qd7 qd7Var = (qd7) this.d;
                jArr[0] = j13;
                qd7Var.run();
                return;
            case 14:
                yv1 yv1Var = (yv1) this.c;
                yv1Var.getMessagesController().p0(this.b, ((xa7) this.d).j1(), yv1Var.q6);
                return;
            case 15:
                kv1 kv1Var = (kv1) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                long j14 = this.b;
                yv1 yv1Var2 = kv1Var.a;
                i5 = ((e) yv1Var2).currentAccount;
                qk.q0(vfa.B(i5).p0(arrayList13, j14, false, false, true, 0, 0, null, -1, 0L, yv1Var2.t7(), yv1Var2.D5), null, yv1Var2);
                return;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                mz1 mz1Var = (mz1) this.d;
                long j15 = this.b;
                float f = ChatActivityEnterView.s9;
                mz1Var.run();
                nxh.c(chatActivityEnterView.U, j15);
                return;
            case 17:
                v22 v22Var = (v22) this.c;
                i75 I = qk.I(v22Var.getContext(), this.b, new b12(v22Var, (byte) 17), (wie) this.d);
                v22Var.q1 = I != null ? (dz0) I.b : null;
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
                ((f36) this.c).ae(this.b, (tub) this.d);
                return;
            case 28:
                j();
                return;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                long j16 = this.b;
                h86 h86Var = (h86) this.d;
                String str14 = LaunchActivity.I1;
                nm.h3(new oz5(launchActivity, xl7.b0(launchActivity.S).j0(j16), h86Var, b3));
                return;
        }
    }

    public /* synthetic */ ng2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
