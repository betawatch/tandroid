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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bf2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        h62 h62Var;
        j62 j62Var = (j62) this.c;
        h62 h62Var2 = (h62) this.d;
        k62 k62Var = j62Var.T;
        if (!k62Var.N.M1 && j62Var.H == this.b && (h62Var = j62Var.J) == h62Var2) {
            k62Var.b0 = h62Var;
            k62Var.e0 = h62Var.a.a;
            k62Var.c0 = false;
            j62Var.K = 0.0f;
            j62Var.invalidate();
            ValueAnimator valueAnimator = k62Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            k62Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new f62(j62Var, (byte) 1));
            k62Var.d0.setDuration(200L);
            k62Var.d0.start();
            h62 h62Var3 = k62Var.b0;
            RectF e = h62Var3.e(h62Var3.c());
            RectF b = k62Var.b0.b();
            k62Var.V = (((k62Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            k62Var.U = (k62Var.T - e.top) / e.height();
            k62Var.W = b.width();
            k62Var.a0 = b.height();
            try {
                k62Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        ig2 ig2Var = (ig2) this.c;
        s8d s8dVar = (s8d) this.d;
        ig2Var.getMessagesController().e0(ig2Var.Q, s8dVar);
        ig2Var.H0(this.b);
        if (ig2Var.n == null || s8dVar == null || !j41.a(ig2Var)) {
            return;
        }
        j41.D(ig2Var, s8dVar, ig2Var.n.title).j();
    }

    private final void c() {
        ((ba3) this.c).g.d(kmf.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        ji3 ji3Var = (ji3) this.c;
        ii3 ii3Var = (ii3) this.d;
        t8b t8bVar = ji3Var.s;
        ArrayList arrayList = ji3Var.y;
        jl3 jl3Var = ji3Var.i0;
        if (jl3Var == null || jl3Var.getParentActivity() == null) {
            return;
        }
        int i = ii3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((gi3) arrayList.get(i2)).c;
            if (j != zhf.h(ji3Var.f).n && t8bVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (ii3Var.J && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(ii3Var.I));
            z3 = false;
            z2 = true;
        } else if (ii3Var.J || !t8bVar.K(ii3Var.I)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (t8bVar.J(((gi3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((gi3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((gi3) arrayList.get(i4)).c;
                if (!ii3Var.J && t8bVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == ii3Var.I) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        efb orCreateStoryViewer = jl3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.u(new uu((Object) ji3Var, this.b, (byte) 12));
        Context context = ji3Var.getContext();
        b9b a = b9b.a(ji3Var.h);
        a.e = new y51(ji3Var, z2, (byte) 4);
        a.f = ji3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void e() {
        jl3 jl3Var = (jl3) this.c;
        k50 k50Var = (k50) this.d;
        if (jl3Var.K.bot_admin_rights == null) {
            k50Var.run();
        } else {
            jl3Var.getMessagesController().i5(-this.b, jl3Var.getMessagesController().b2(Long.valueOf(jl3Var.L)), jl3Var.K.bot_admin_rights, null, false, jl3Var, true, true, null, k50Var, new mm2(k50Var, (byte) 25));
        }
    }

    private final void f() {
        ((dk4) this.c).j.d(kmf.a((Exception) this.d, this.b));
    }

    private final void g() {
        ry4 ry4Var = (ry4) this.c;
        ((oy4) this.d).d = null;
        ry4Var.m(this.b);
    }

    private final void h() {
        d25 d25Var = (d25) this.c;
        yjf yjfVar = (yjf) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        d25Var.dismiss();
        if (yjfVar != null) {
            yjfVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        rd5 rd5Var = (rd5) this.c;
        g8d g8dVar = (g8d) this.d;
        rd5Var.getClass();
        a2d a2dVar = g8dVar.update;
        int i = 0;
        if (a2dVar instanceof h5d) {
            fac facVar = ((h5d) a2dVar).message;
            if (facVar != null && (facVar.action instanceof gbc)) {
                i = facVar.id;
            }
        } else if (a2dVar instanceof v4d) {
            i = ((v4d) a2dVar).id;
        } else if (g8dVar.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= g8dVar.updates.size()) {
                    break;
                }
                a2d a2dVar2 = g8dVar.updates.get(i2);
                if (a2dVar2 instanceof h5d) {
                    fac facVar2 = ((h5d) a2dVar2).message;
                    if (facVar2 != null && (facVar2.action instanceof gbc)) {
                        i = facVar2.id;
                        break;
                    }
                    i2++;
                } else {
                    if (a2dVar2 instanceof v4d) {
                        i = ((v4d) a2dVar2).id;
                        break;
                    }
                    i2++;
                }
            }
        }
        ed2 ed2Var = rd5Var.S2;
        if (ed2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = ed2Var.k;
        Long valueOf = Long.valueOf(this.b);
        dd2 dd2Var = new dd2();
        dd2Var.a = i;
        dd2Var.b = true;
        dd2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, dd2Var);
        rd5Var.y0(true);
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            wu1 ra = wu1.ra(l.longValue());
            T.presentFragment(ra);
            iqb O0 = gg7.w1(launchActivity.S).O0(Long.valueOf(-l.longValue()));
            if (O0 != null) {
                pm.i3(new m46(ra, this.b, O0, (byte) 0), 250L);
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
                ws7.f(((gf2) this.c).currentAccount).k(70, Long.valueOf(this.b), (t8d) this.d);
                return;
            case 1:
                ih6 ih6Var = (ih6) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                ih6Var.K.e(j);
                pnd pndVar = (pnd) tLObject;
                int i5 = 0;
                while (i5 < pndVar.messages.size()) {
                    if (!(pndVar.messages.get(i5).media instanceof yfc)) {
                        pndVar.messages.remove(i5);
                        i5--;
                    }
                    i5++;
                }
                ih6Var.getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                ih6Var.getMessagesController().o4(pndVar.users, false);
                ih6Var.getMessagesController().h4(pndVar.chats, false);
                ih6Var.c.k(j, pndVar.messages);
                ws7.e().k(ws7.O4, Long.valueOf(j), Integer.valueOf(ih6Var.currentAccount));
                return;
            case 2:
                gg7 gg7Var = (gg7) this.c;
                long j2 = this.b;
                z4d z4dVar = (z4d) this.d;
                int i6 = gg7Var.currentAccount;
                int i7 = z4dVar.msg_id;
                String str5 = z4dVar.public_data;
                long j3 = z4dVar.public_data_hash;
                String str6 = z4dVar.chat_data;
                for (n9g n9gVar : q9g.a.values()) {
                    if (!n9gVar.k && n9gVar.b == i6 && n9gVar.c == j2 && n9gVar.d == i7) {
                        if (str5 != null) {
                            n9gVar.s = j3;
                            qgc qgcVar = n9gVar.t;
                            if (qgcVar != null) {
                                qgcVar.public_data_hash = j3;
                            }
                        }
                        q9g.a(n9gVar, str6 != null ? q9g.C(str6) : n9gVar.q, str5 != null ? q9g.C(str5) : n9gVar.r);
                    }
                }
                return;
            case 3:
                gg7 gg7Var2 = (gg7) this.c;
                uld uldVar = (uld) this.d;
                long j4 = this.b;
                gg7Var2.o4(uldVar.users, false);
                pr0.b(gg7Var2.currentAccount).c(-j4, uldVar.bot_id, uldVar.query_id, false);
                return;
            case 4:
                gg7 gg7Var3 = (gg7) this.c;
                lnd lndVar = (lnd) this.d;
                long j5 = this.b;
                gg7Var3.o4(lndVar.updates.users, false);
                gg7Var3.h4(lndVar.updates.chats, false);
                sk.f(gg7Var3.currentAccount, gg7Var3.O0(Long.valueOf(j5)), lndVar);
                return;
            case 5:
                wi7 wi7Var = (wi7) this.c;
                long j6 = this.b;
                Consumer consumer2 = (Consumer) this.d;
                String str7 = ")";
                String str8 = " AND mid IN (";
                try {
                    SQLiteDatabase sQLiteDatabase = wi7Var.b;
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
                                            wi7Var.p(e, z);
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
                                        fyb TLdeserialize = fyb.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r9), r9);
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
                                            TLdeserialize.topicStartMessage = fac.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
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
                                        wi7Var.p(e, z);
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
                    bm6 bm6Var = new bm6();
                    bm6 bm6Var2 = new bm6();
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        consumer = consumer2;
                        sQLiteCursor2 = queryFinalized2;
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = wi7Var.b;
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
                                                    fac TLdeserialize2 = fac.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                                    if (TLdeserialize2 != null) {
                                                        str3 = str7;
                                                        str4 = str8;
                                                        kvd.b(TLdeserialize2, byteBufferValue4, zhf.h(wi7Var.currentAccount).n);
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
                                                            ((fyb) arrayList7.get(i10)).topMessage = TLdeserialize2;
                                                        }
                                                    }
                                                    wi7.d(TLdeserialize2, arrayList5, arrayList6, null);
                                                    try {
                                                        ihc ihcVar = TLdeserialize2.reply_to;
                                                        if (ihcVar == null || ihcVar.reply_to_msg_id == 0 || !wi7.x0(TLdeserialize2.action)) {
                                                            sQLiteCursor3 = queryFinalized;
                                                            sparseArray3 = sparseArray4;
                                                        } else {
                                                            if (queryFinalized.isNull(2) || (byteBufferValue = queryFinalized.byteBufferValue(2)) == null) {
                                                                sQLiteCursor3 = queryFinalized;
                                                                sparseArray3 = sparseArray4;
                                                            } else {
                                                                fac TLdeserialize3 = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                                TLdeserialize2.replyMessage = TLdeserialize3;
                                                                sQLiteCursor3 = queryFinalized;
                                                                sparseArray3 = sparseArray4;
                                                                try {
                                                                    kvd.b(TLdeserialize3, byteBufferValue, wi7Var.getUserConfig().n);
                                                                    byteBufferValue.reuse();
                                                                    fac facVar = TLdeserialize2.replyMessage;
                                                                    if (facVar != null) {
                                                                        wi7.d(facVar, arrayList5, arrayList6, null);
                                                                    }
                                                                } catch (Exception e6) {
                                                                    e = e6;
                                                                    wi7Var.p(e, true);
                                                                    queryFinalized = sQLiteCursor3;
                                                                    arrayList2 = arrayList;
                                                                    str7 = str3;
                                                                    str8 = str4;
                                                                    i9 = 0;
                                                                    i8 = 1;
                                                                }
                                                            }
                                                            if (TLdeserialize2.replyMessage == null) {
                                                                wi7.c(TLdeserialize2, bm6Var, bm6Var2);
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
                                                    wi7Var.p(e, z);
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
                                            wi7Var.p(e, z);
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
                                    wi7Var.p(e, z);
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
                                        SQLiteCursor queryFinalized3 = wi7Var.b.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = " + j6 + str2 + TextUtils.join(",", hashSet3) + str, new Object[0]);
                                        while (queryFinalized3.next()) {
                                            try {
                                                int intValue4 = queryFinalized3.intValue(r8);
                                                NativeByteBuffer byteBufferValue5 = queryFinalized3.byteBufferValue(1);
                                                if (byteBufferValue5 != 0) {
                                                    fac TLdeserialize4 = fac.TLdeserialize(byteBufferValue5, byteBufferValue5.readInt32(r8), r8);
                                                    if (TLdeserialize4 != null) {
                                                        kvd.b(TLdeserialize4, byteBufferValue5, zhf.h(wi7Var.currentAccount).n);
                                                    }
                                                    byteBufferValue5.reuse();
                                                    hashSet3.remove(Integer.valueOf(intValue4));
                                                    wi7.d(TLdeserialize4, arrayList5, arrayList6, null);
                                                    sparseArray = sparseArray3;
                                                    ArrayList arrayList8 = (ArrayList) sparseArray.get(intValue4);
                                                    if (arrayList8 != null) {
                                                        for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                            ((fyb) arrayList8.get(i11)).topMessage = TLdeserialize4;
                                                        }
                                                    }
                                                } else {
                                                    sparseArray = sparseArray3;
                                                }
                                                sparseArray3 = sparseArray;
                                                r8 = 0;
                                            } catch (Exception e11) {
                                                wi7Var.p(e11, true);
                                            }
                                        }
                                    }
                                    int size = arrayList.size();
                                    int i12 = 0;
                                    while (i12 < size) {
                                        ArrayList arrayList9 = arrayList;
                                        Object obj = arrayList9.get(i12);
                                        i12++;
                                        long n = nth.n(((fyb) obj).from_id);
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
                                    wi7Var.P0(bm6Var, bm6Var2, arrayList5, arrayList6, 0);
                                    ArrayList arrayList10 = new ArrayList();
                                    ArrayList arrayList11 = new ArrayList();
                                    if (!arrayList6.isEmpty()) {
                                        wi7Var.T(TextUtils.join(",", arrayList6), arrayList10);
                                    }
                                    if (arrayList5.isEmpty()) {
                                        b = 0;
                                    } else {
                                        b = 0;
                                        wi7Var.o0(arrayList5, arrayList11, false);
                                    }
                                    pm.h3(new ch7(wi7Var, arrayList11, arrayList10, b));
                                    wi7Var.O0(arrayList2, j6);
                                } catch (Exception e12) {
                                    e = e12;
                                    z = 1;
                                    sQLiteCursor = sQLiteCursor2;
                                    wi7Var.p(e, z);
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
                vu7 vu7Var = (vu7) this.c;
                long j7 = this.b;
                xu8 xu8Var = (xu8) this.d;
                HashSet hashSet4 = new HashSet();
                Iterator<Map.Entry<String, ?>> it = gg7.w1(vu7Var.currentAccount).c4.getAll().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key.startsWith("notify2_" + j7)) {
                        Integer A = Utilities.A(key.replace("notify2_" + j7, ""));
                        int intValue5 = A.intValue();
                        if (intValue5 != 0 && vu7Var.getMessagesController().t2(j7, intValue5, null) != vu7Var.getMessagesController().t2(j7, 0L, null)) {
                            hashSet4.add(A);
                        }
                    }
                }
                pm.h3(new dr7(xu8Var, hashSet4, b3));
                return;
            case 7:
                t1a t1aVar = (t1a) this.c;
                evb evbVar = (evb) this.d;
                long j8 = this.b;
                t1aVar.getClass();
                if (evbVar.folder_id == 1) {
                    SharedPreferences.Editor edit = gg7.w1(t1aVar.currentAccount).c4.edit();
                    edit.putBoolean("dialog_bar_archived" + j8, true);
                    edit.commit();
                }
                t1aVar.getMessagesController().W.k(evbVar.id, evbVar);
                t1aVar.getMessagesController().y.add(evbVar);
                t1aVar.getMessagesController().m5(null);
                t1aVar.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ecf ecfVar = (ecf) this.c;
                ws7.f(ecfVar.currentAccount).k(ws7.O1, (z77) this.d, Boolean.FALSE, Boolean.valueOf(ecfVar.F(this.b)));
                return;
            case 9:
                ecf ecfVar2 = (ecf) this.c;
                long j9 = this.b;
                String str9 = (String) this.d;
                synchronized (ecfVar2) {
                    ecfVar2.d.put(Long.valueOf(j9), str9);
                    LongSparseArray longSparseArray = ecfVar2.a;
                    bool = Boolean.TRUE;
                    longSparseArray.put(j9, bool);
                    ecfVar2.P();
                }
                ws7.f(ecfVar2.currentAccount).k(ws7.R1, Long.valueOf(j9), bool);
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                long j10 = this.b;
                g61[] g61VarArr = (g61[]) this.d;
                zArr[0] = false;
                if (j10 == -1) {
                    g61VarArr[0].setText(rf6.M0(2131743326, null));
                    bwe.X(g61VarArr[0], ave.j7, null);
                    return;
                } else {
                    g61VarArr[0].setText(rf6.a0(null, null, 2131746766, Long.valueOf(j10)));
                    bwe.X(g61VarArr[0], ave.q6, null);
                    return;
                }
            case 11:
                i40 i40Var = (i40) this.c;
                long j11 = this.b;
                Exception exc = (Exception) this.d;
                e50 e50Var = (e50) i40Var.c;
                if (j11 == e50Var.o) {
                    e50Var.n = null;
                    int i13 = e50Var.G;
                    if (i13 != 10 && i13 != 9) {
                        e50Var.h(exc);
                        return;
                    }
                    e50Var.h.a("capture error after session end", exc);
                    e50Var.c();
                    e50Var.v();
                    return;
                }
                return;
            case 12:
                p11 p11Var = (p11) this.c;
                e eVar = (e) this.d;
                long j12 = this.b;
                if (p11Var != null) {
                    p11Var.run();
                }
                if (eVar != null) {
                    eVar.presentFragment(wu1.ra(j12));
                    return;
                }
                return;
            case 13:
                long[] jArr = (long[]) this.c;
                long j13 = this.b;
                ua7 ua7Var = (ua7) this.d;
                jArr[0] = j13;
                ua7Var.run();
                return;
            case 14:
                wu1 wu1Var = (wu1) this.c;
                wu1Var.getMessagesController().p0(this.b, ((z77) this.d).j1(), wu1Var.q6);
                return;
            case 15:
                iu1 iu1Var = (iu1) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                long j14 = this.b;
                wu1 wu1Var2 = iu1Var.a;
                i2 = ((e) wu1Var2).currentAccount;
                sk.q0(hba.B(i2).p0(arrayList12, j14, false, false, true, 0, 0, null, -1, 0L, wu1Var2.t7(), wu1Var2.D5), null, wu1Var2);
                return;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ly1 ly1Var = (ly1) this.d;
                long j15 = this.b;
                float f = ChatActivityEnterView.s9;
                ly1Var.run();
                i9i.c(chatActivityEnterView.U, j15);
                return;
            case 17:
                s12 s12Var = (s12) this.c;
                jt2 I = sk.I(s12Var.getContext(), this.b, new yz1(s12Var, (byte) 17), (wue) this.d);
                s12Var.q1 = I != null ? (sy0) I.b : null;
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
                ((vz5) this.c).ce(this.b, (iqb) this.d);
                return;
            case 28:
                j();
                return;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                long j16 = this.b;
                a56 a56Var = (a56) this.d;
                String str10 = LaunchActivity.I1;
                pm.h3(new vv5(launchActivity, wi7.c0(launchActivity.S).k0(j16), a56Var, b2));
                return;
        }
    }

    public /* synthetic */ bf2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
