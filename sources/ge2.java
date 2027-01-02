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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ge2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        u52 u52Var;
        w52 w52Var = (w52) this.c;
        u52 u52Var2 = (u52) this.d;
        x52 x52Var = w52Var.T;
        if (!x52Var.N.M1 && w52Var.H == this.b && (u52Var = w52Var.J) == u52Var2) {
            x52Var.b0 = u52Var;
            x52Var.e0 = u52Var.a.a;
            x52Var.c0 = false;
            w52Var.K = 0.0f;
            w52Var.invalidate();
            ValueAnimator valueAnimator = x52Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            x52Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new s52(w52Var, (byte) 1));
            x52Var.d0.setDuration(200L);
            x52Var.d0.start();
            u52 u52Var3 = x52Var.b0;
            RectF e = u52Var3.e(u52Var3.c());
            RectF b = x52Var.b0.b();
            x52Var.V = (((x52Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            x52Var.U = (x52Var.T - e.top) / e.height();
            x52Var.W = b.width();
            x52Var.a0 = b.height();
            try {
                x52Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        nf2 nf2Var = (nf2) this.c;
        w8d w8dVar = (w8d) this.d;
        nf2Var.getMessagesController().e0(nf2Var.Q, w8dVar);
        nf2Var.H0(this.b);
        if (nf2Var.n == null || w8dVar == null || !d41.a(nf2Var)) {
            return;
        }
        d41.D(nf2Var, w8dVar, nf2Var.n.title).j();
    }

    private final void c() {
        ((w83) this.c).g.d(kmf.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        gh3 gh3Var = (gh3) this.c;
        fh3 fh3Var = (fh3) this.d;
        o3b o3bVar = gh3Var.s;
        ArrayList arrayList = gh3Var.y;
        dk3 dk3Var = gh3Var.i0;
        if (dk3Var == null || dk3Var.getParentActivity() == null) {
            return;
        }
        int i = fh3Var.b;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                z = true;
                break;
            }
            long j = ((dh3) arrayList.get(i2)).c;
            if (j != yhf.h(gh3Var.f).n && o3bVar.K(j)) {
                z = false;
                break;
            }
            i2++;
        }
        if (fh3Var.J && (!z || arrayList.size() == 1)) {
            arrayList2.add(Long.valueOf(fh3Var.I));
            z3 = false;
            z2 = true;
        } else if (fh3Var.J || !o3bVar.K(fh3Var.I)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (o3bVar.J(((dh3) arrayList.get(i3)).c)) {
                    arrayList2.add(Long.valueOf(((dh3) arrayList.get(i3)).c));
                } else if (i3 <= i) {
                    i--;
                }
            }
            z2 = false;
            z3 = false;
        } else {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                long j2 = ((dh3) arrayList.get(i4)).c;
                if (!fh3Var.J && o3bVar.K(j2)) {
                    arrayList2.add(Long.valueOf(j2));
                }
                if (j2 == fh3Var.I) {
                    i = arrayList2.size() - 1;
                }
            }
            z2 = false;
            z3 = true;
        }
        v9b orCreateStoryViewer = dk3Var.getOrCreateStoryViewer();
        orCreateStoryViewer.u(new uu((Object) gh3Var, this.b, (byte) 12));
        Context context = gh3Var.getContext();
        w3b a = w3b.a(gh3Var.h);
        a.e = new s51(gh3Var, z2, (byte) 4);
        a.f = gh3Var.b == 1;
        a.h = z3;
        a.n = z2;
        a.r = true;
        orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
    }

    private final void e() {
        dk3 dk3Var = (dk3) this.c;
        j50 j50Var = (j50) this.d;
        if (dk3Var.K.bot_admin_rights == null) {
            j50Var.run();
        } else {
            dk3Var.getMessagesController().i5(-this.b, dk3Var.getMessagesController().b2(Long.valueOf(dk3Var.L)), dk3Var.K.bot_admin_rights, null, false, dk3Var, true, true, null, j50Var, new ql2(j50Var, (byte) 25));
        }
    }

    private final void f() {
        ((ji4) this.c).j.d(kmf.a((Exception) this.d, this.b));
    }

    private final void g() {
        xw4 xw4Var = (xw4) this.c;
        ((uw4) this.d).d = null;
        xw4Var.m(this.b);
    }

    private final void h() {
        h05 h05Var = (h05) this.c;
        xjf xjfVar = (xjf) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        h05Var.dismiss();
        if (xjfVar != null) {
            xjfVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        vb5 vb5Var = (vb5) this.c;
        k8d k8dVar = (k8d) this.d;
        vb5Var.getClass();
        e2d e2dVar = k8dVar.update;
        int i = 0;
        if (e2dVar instanceof l5d) {
            a9c a9cVar = ((l5d) e2dVar).message;
            if (a9cVar != null && (a9cVar.action instanceof bac)) {
                i = a9cVar.id;
            }
        } else if (e2dVar instanceof z4d) {
            i = ((z4d) e2dVar).id;
        } else if (k8dVar.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= k8dVar.updates.size()) {
                    break;
                }
                e2d e2dVar2 = k8dVar.updates.get(i2);
                if (e2dVar2 instanceof l5d) {
                    a9c a9cVar2 = ((l5d) e2dVar2).message;
                    if (a9cVar2 != null && (a9cVar2.action instanceof bac)) {
                        i = a9cVar2.id;
                        break;
                    }
                    i2++;
                } else {
                    if (e2dVar2 instanceof z4d) {
                        i = ((z4d) e2dVar2).id;
                        break;
                    }
                    i2++;
                }
            }
        }
        jc2 jc2Var = vb5Var.S2;
        if (jc2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = jc2Var.k;
        Long valueOf = Long.valueOf(this.b);
        ic2 ic2Var = new ic2();
        ic2Var.a = i;
        ic2Var.b = true;
        ic2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, ic2Var);
        vb5Var.z0(true);
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            ku1 ra = ku1.ra(l.longValue());
            T.presentFragment(ra);
            jlb O0 = rd7.w1(launchActivity.S).O0(Long.valueOf(-l.longValue()));
            if (O0 != null) {
                pm.i3(new i26(ra, this.b, O0, (byte) 0), 250L);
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
                jq7.f(((le2) this.c).currentAccount).k(70, Long.valueOf(this.b), (x8d) this.d);
                return;
            case 1:
                df6 df6Var = (df6) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                df6Var.K.e(j);
                und undVar = (und) tLObject;
                int i5 = 0;
                while (i5 < undVar.messages.size()) {
                    if (!(undVar.messages.get(i5).media instanceof qec)) {
                        undVar.messages.remove(i5);
                        i5--;
                    }
                    i5++;
                }
                df6Var.getMessagesStorage().s1(undVar.users, undVar.chats, true, true);
                df6Var.getMessagesController().o4(undVar.users, false);
                df6Var.getMessagesController().h4(undVar.chats, false);
                df6Var.c.k(j, undVar.messages);
                jq7.e().k(jq7.O4, Long.valueOf(j), Integer.valueOf(df6Var.currentAccount));
                return;
            case 2:
                rd7 rd7Var = (rd7) this.c;
                long j2 = this.b;
                d5d d5dVar = (d5d) this.d;
                int i6 = rd7Var.currentAccount;
                int i7 = d5dVar.msg_id;
                String str5 = d5dVar.public_data;
                long j3 = d5dVar.public_data_hash;
                String str6 = d5dVar.chat_data;
                for (i9g i9gVar : l9g.a.values()) {
                    if (!i9gVar.k && i9gVar.b == i6 && i9gVar.c == j2 && i9gVar.d == i7) {
                        if (str5 != null) {
                            i9gVar.s = j3;
                            kfc kfcVar = i9gVar.t;
                            if (kfcVar != null) {
                                kfcVar.public_data_hash = j3;
                            }
                        }
                        l9g.a(i9gVar, str6 != null ? l9g.C(str6) : i9gVar.q, str5 != null ? l9g.C(str5) : i9gVar.r);
                    }
                }
                return;
            case 3:
                rd7 rd7Var2 = (rd7) this.c;
                yld yldVar = (yld) this.d;
                long j4 = this.b;
                rd7Var2.o4(yldVar.users, false);
                mr0.b(rd7Var2.currentAccount).c(-j4, yldVar.bot_id, yldVar.query_id, false);
                return;
            case 4:
                rd7 rd7Var3 = (rd7) this.c;
                qnd qndVar = (qnd) this.d;
                long j5 = this.b;
                rd7Var3.o4(qndVar.updates.users, false);
                rd7Var3.h4(qndVar.updates.chats, false);
                sk.f(rd7Var3.currentAccount, rd7Var3.O0(Long.valueOf(j5)), qndVar);
                return;
            case 5:
                hg7 hg7Var = (hg7) this.c;
                long j6 = this.b;
                Consumer consumer2 = (Consumer) this.d;
                String str7 = ")";
                String str8 = " AND mid IN (";
                try {
                    SQLiteDatabase sQLiteDatabase = hg7Var.b;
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
                                            hg7Var.p(e, z);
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
                                        xvb a = xvb.a(byteBufferValue2, byteBufferValue2.readInt32(r9), r9);
                                        if (a != null) {
                                            a.top_message = intValue;
                                            ArrayList arrayList4 = (ArrayList) sparseArray2.get(intValue);
                                            if (arrayList4 == null) {
                                                arrayList3 = new ArrayList();
                                                sparseArray2.put(intValue, arrayList3);
                                            } else {
                                                arrayList3 = arrayList4;
                                            }
                                            arrayList3.add(a);
                                            hashSet.add(Integer.valueOf(intValue));
                                            arrayList2.add(a);
                                            NativeByteBuffer byteBufferValue3 = queryFinalized2.byteBufferValue(i3);
                                            a.topicStartMessage = a9c.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                            byteBufferValue3.reuse();
                                            a.unread_count = queryFinalized2.intValue(3);
                                            a.read_inbox_max_id = queryFinalized2.intValue(4);
                                            a.unread_mentions_count = queryFinalized2.intValue(5);
                                            a.unread_reactions_count = queryFinalized2.intValue(6);
                                            a.read_outbox_max_id = queryFinalized2.intValue(7);
                                            int intValue2 = queryFinalized2.intValue(8) - 1;
                                            a.pinnedOrder = intValue2;
                                            a.pinned = intValue2 >= 0 ? i : 0;
                                            a.totalMessagesCount = queryFinalized2.intValue(9);
                                            a.nopaid_messages_exception = queryFinalized2.intValue(10) != 0 ? i : 0;
                                            a.unread_poll_votes_count = queryFinalized2.intValue(11);
                                        }
                                        byteBufferValue2.reuse();
                                    } catch (Exception e3) {
                                        e = e3;
                                        consumer = consumer2;
                                        arrayList = arrayList2;
                                        sQLiteCursor = queryFinalized2;
                                        z = i;
                                        hg7Var.p(e, z);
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
                    xj6 xj6Var = new xj6();
                    xj6 xj6Var2 = new xj6();
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        consumer = consumer2;
                        sQLiteCursor2 = queryFinalized2;
                    } else {
                        SQLiteDatabase sQLiteDatabase2 = hg7Var.b;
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
                                                    a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                                    if (TLdeserialize != null) {
                                                        str3 = str7;
                                                        str4 = str8;
                                                        pvd.b(TLdeserialize, byteBufferValue4, yhf.h(hg7Var.currentAccount).n);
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
                                                            ((xvb) arrayList7.get(i10)).topMessage = TLdeserialize;
                                                        }
                                                    }
                                                    hg7.d(TLdeserialize, arrayList5, arrayList6, null);
                                                    try {
                                                        agc agcVar = TLdeserialize.reply_to;
                                                        if (agcVar == null || agcVar.reply_to_msg_id == 0 || !hg7.x0(TLdeserialize.action)) {
                                                            sQLiteCursor3 = queryFinalized;
                                                            sparseArray3 = sparseArray4;
                                                        } else {
                                                            if (queryFinalized.isNull(2) || (byteBufferValue = queryFinalized.byteBufferValue(2)) == null) {
                                                                sQLiteCursor3 = queryFinalized;
                                                                sparseArray3 = sparseArray4;
                                                            } else {
                                                                a9c TLdeserialize2 = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                                                TLdeserialize.replyMessage = TLdeserialize2;
                                                                sQLiteCursor3 = queryFinalized;
                                                                sparseArray3 = sparseArray4;
                                                                try {
                                                                    pvd.b(TLdeserialize2, byteBufferValue, hg7Var.getUserConfig().n);
                                                                    byteBufferValue.reuse();
                                                                    a9c a9cVar = TLdeserialize.replyMessage;
                                                                    if (a9cVar != null) {
                                                                        hg7.d(a9cVar, arrayList5, arrayList6, null);
                                                                    }
                                                                } catch (Exception e6) {
                                                                    e = e6;
                                                                    hg7Var.p(e, true);
                                                                    queryFinalized = sQLiteCursor3;
                                                                    arrayList2 = arrayList;
                                                                    str7 = str3;
                                                                    str8 = str4;
                                                                    i9 = 0;
                                                                    i8 = 1;
                                                                }
                                                            }
                                                            if (TLdeserialize.replyMessage == null) {
                                                                hg7.c(TLdeserialize, xj6Var, xj6Var2);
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
                                                    hg7Var.p(e, z);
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
                                            hg7Var.p(e, z);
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
                                    hg7Var.p(e, z);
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
                                        SQLiteCursor queryFinalized3 = hg7Var.b.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = " + j6 + str2 + TextUtils.join(",", hashSet3) + str, new Object[0]);
                                        while (queryFinalized3.next()) {
                                            try {
                                                int intValue4 = queryFinalized3.intValue(r8);
                                                NativeByteBuffer byteBufferValue5 = queryFinalized3.byteBufferValue(1);
                                                if (byteBufferValue5 != 0) {
                                                    a9c TLdeserialize3 = a9c.TLdeserialize(byteBufferValue5, byteBufferValue5.readInt32(r8), r8);
                                                    if (TLdeserialize3 != null) {
                                                        pvd.b(TLdeserialize3, byteBufferValue5, yhf.h(hg7Var.currentAccount).n);
                                                    }
                                                    byteBufferValue5.reuse();
                                                    hashSet3.remove(Integer.valueOf(intValue4));
                                                    hg7.d(TLdeserialize3, arrayList5, arrayList6, null);
                                                    sparseArray = sparseArray3;
                                                    ArrayList arrayList8 = (ArrayList) sparseArray.get(intValue4);
                                                    if (arrayList8 != null) {
                                                        for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                            ((xvb) arrayList8.get(i11)).topMessage = TLdeserialize3;
                                                        }
                                                    }
                                                } else {
                                                    sparseArray = sparseArray3;
                                                }
                                                sparseArray3 = sparseArray;
                                                r8 = 0;
                                            } catch (Exception e11) {
                                                hg7Var.p(e11, true);
                                            }
                                        }
                                    }
                                    int size = arrayList.size();
                                    int i12 = 0;
                                    while (i12 < size) {
                                        ArrayList arrayList9 = arrayList;
                                        Object obj = arrayList9.get(i12);
                                        i12++;
                                        long n = pth.n(((xvb) obj).from_id);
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
                                    hg7Var.P0(xj6Var, xj6Var2, arrayList5, arrayList6, 0);
                                    ArrayList arrayList10 = new ArrayList();
                                    ArrayList arrayList11 = new ArrayList();
                                    if (!arrayList6.isEmpty()) {
                                        hg7Var.T(TextUtils.join(",", arrayList6), arrayList10);
                                    }
                                    if (arrayList5.isEmpty()) {
                                        b = 0;
                                    } else {
                                        b = 0;
                                        hg7Var.o0(arrayList5, arrayList11, false);
                                    }
                                    pm.h3(new ne7(hg7Var, arrayList11, arrayList10, b));
                                    hg7Var.O0(arrayList2, j6);
                                } catch (Exception e12) {
                                    e = e12;
                                    z = 1;
                                    sQLiteCursor = sQLiteCursor2;
                                    hg7Var.p(e, z);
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
                is7 is7Var = (is7) this.c;
                long j7 = this.b;
                ur8 ur8Var = (ur8) this.d;
                HashSet hashSet4 = new HashSet();
                Iterator<Map.Entry<String, ?>> it = rd7.w1(is7Var.currentAccount).c4.getAll().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (key.startsWith("notify2_" + j7)) {
                        Integer A = Utilities.A(key.replace("notify2_" + j7, ""));
                        int intValue5 = A.intValue();
                        if (intValue5 != 0 && is7Var.getMessagesController().t2(j7, intValue5, null) != is7Var.getMessagesController().t2(j7, 0L, null)) {
                            hashSet4.add(A);
                        }
                    }
                }
                pm.h3(new qo7(ur8Var, hashSet4, b3));
                return;
            case 7:
                jx9 jx9Var = (jx9) this.c;
                yrb yrbVar = (yrb) this.d;
                long j8 = this.b;
                jx9Var.getClass();
                if (yrbVar.folder_id == 1) {
                    SharedPreferences.Editor edit = rd7.w1(jx9Var.currentAccount).c4.edit();
                    edit.putBoolean("dialog_bar_archived" + j8, true);
                    edit.commit();
                }
                jx9Var.getMessagesController().W.k(yrbVar.id, yrbVar);
                jx9Var.getMessagesController().y.add(yrbVar);
                jx9Var.getMessagesController().m5(null);
                jx9Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                fcf fcfVar = (fcf) this.c;
                jq7.f(fcfVar.currentAccount).k(jq7.O1, (n57) this.d, Boolean.FALSE, Boolean.valueOf(fcfVar.F(this.b)));
                return;
            case 9:
                fcf fcfVar2 = (fcf) this.c;
                long j9 = this.b;
                String str9 = (String) this.d;
                synchronized (fcfVar2) {
                    fcfVar2.d.put(Long.valueOf(j9), str9);
                    LongSparseArray longSparseArray = fcfVar2.a;
                    bool = Boolean.TRUE;
                    longSparseArray.put(j9, bool);
                    fcfVar2.P();
                }
                jq7.f(fcfVar2.currentAccount).k(jq7.R1, Long.valueOf(j9), bool);
                return;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                long j10 = this.b;
                a61[] a61VarArr = (a61[]) this.d;
                zArr[0] = false;
                if (j10 == -1) {
                    a61VarArr[0].setText(md6.M0(2131743264, null));
                    fwe.X(a61VarArr[0], eve.j7, null);
                    return;
                } else {
                    a61VarArr[0].setText(md6.a0(null, null, 2131746766, Long.valueOf(j10)));
                    fwe.X(a61VarArr[0], eve.q6, null);
                    return;
                }
            case 11:
                h40 h40Var = (h40) this.c;
                long j11 = this.b;
                Exception exc = (Exception) this.d;
                d50 d50Var = (d50) h40Var.c;
                if (j11 == d50Var.o) {
                    d50Var.n = null;
                    int i13 = d50Var.G;
                    if (i13 != 10 && i13 != 9) {
                        d50Var.h(exc);
                        return;
                    }
                    d50Var.h.a("capture error after session end", exc);
                    d50Var.c();
                    d50Var.v();
                    return;
                }
                return;
            case 12:
                k11 k11Var = (k11) this.c;
                e eVar = (e) this.d;
                long j12 = this.b;
                if (k11Var != null) {
                    k11Var.run();
                }
                if (eVar != null) {
                    eVar.presentFragment(ku1.ra(j12));
                    return;
                }
                return;
            case 13:
                long[] jArr = (long[]) this.c;
                long j13 = this.b;
                h87 h87Var = (h87) this.d;
                jArr[0] = j13;
                h87Var.run();
                return;
            case 14:
                ku1 ku1Var = (ku1) this.c;
                ku1Var.getMessagesController().p0(this.b, ((n57) this.d).j1(), ku1Var.q6);
                return;
            case 15:
                wt1 wt1Var = (wt1) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                long j14 = this.b;
                ku1 ku1Var2 = wt1Var.a;
                i2 = ((e) ku1Var2).currentAccount;
                sk.q0(u6a.B(i2).p0(arrayList12, j14, false, false, true, 0, 0, null, -1, 0L, ku1Var2.t7(), ku1Var2.D5), null, ku1Var2);
                return;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                yx1 yx1Var = (yx1) this.d;
                long j15 = this.b;
                float f = ChatActivityEnterView.s9;
                yx1Var.run();
                xai.c(chatActivityEnterView.U, j15);
                return;
            case 17:
                f12 f12Var = (f12) this.c;
                t25 I = sk.I(f12Var.getContext(), this.b, new lz1(f12Var, (byte) 17), (ave) this.d);
                f12Var.q1 = I != null ? (ny0) I.a : null;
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
                ((tx5) this.c).ce(this.b, (jlb) this.d);
                return;
            case 28:
                j();
                return;
            default:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                long j16 = this.b;
                w26 w26Var = (w26) this.d;
                String str10 = LaunchActivity.I1;
                pm.h3(new vt5(launchActivity, hg7.c0(launchActivity.S).k0(j16), w26Var, b2));
                return;
        }
    }

    public /* synthetic */ ge2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
