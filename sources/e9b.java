// default package

import android.text.TextUtils;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class e9b {
    public int a;
    public wi7 b;

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(int i, long j, z77 z77Var, e0d e0dVar) {
        tcd tcdVar;
        fac facVar = z77Var.k;
        ihc ihcVar = facVar.reply_to;
        if ((ihcVar instanceof phc) && ihcVar.story_id == e0dVar.id) {
            facVar.replyStory = b(i, j, e0dVar);
        }
        int i2 = z77Var.D;
        Object[] objArr = 0;
        if (i2 == 23 || i2 == 24) {
            p77 p77Var = new p77(objArr == true ? 1 : 0);
            p77Var.user_id = nth.n(z77Var.k.media.peer);
            mfc mfcVar = z77Var.k.media;
            p77Var.peer = mfcVar.peer;
            p77Var.id = mfcVar.id;
            p77Var.storyItem = b(i, j, e0dVar);
            fac facVar2 = z77Var.k;
            p77Var.via_mention = facVar2.media.via_mention;
            facVar2.media = p77Var;
        }
        mfc mfcVar2 = z77Var.k.media;
        if (mfcVar2 == null || (tcdVar = mfcVar2.webpage) == null || tcdVar.attributes == null) {
            return;
        }
        for (int i3 = 0; i3 < z77Var.k.media.webpage.attributes.size(); i3++) {
            ucd ucdVar = z77Var.k.media.webpage.attributes.get(i3);
            if (ucdVar instanceof zcd) {
                zcd zcdVar = (zcd) ucdVar;
                if (zcdVar.id == e0dVar.id) {
                    ucdVar.flags |= 1;
                    zcdVar.storyItem = b(i, j, e0dVar);
                }
            }
        }
    }

    public static e0d b(int i, long j, e0d e0dVar) {
        if (e0dVar instanceof g0d) {
            return e0dVar;
        }
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        int i2 = e0dVar.expire_date;
        boolean z = false;
        if (i2 <= 0 ? currentTime - e0dVar.date > 86400 : currentTime > i2) {
            z = true;
        }
        if (e0dVar.pinned || !z || j == 0 || j == zhf.h(i).n) {
            return e0dVar;
        }
        g0d g0dVar = new g0d();
        g0dVar.id = e0dVar.id;
        return g0dVar;
    }

    public static int d(z77 z77Var) {
        tcd tcdVar;
        int i = z77Var.D;
        if (i == 23 || i == 24) {
            return z77Var.k.media.id;
        }
        mfc mfcVar = z77Var.k.media;
        if (mfcVar != null && (tcdVar = mfcVar.webpage) != null && tcdVar.attributes != null) {
            for (int i2 = 0; i2 < z77Var.k.media.webpage.attributes.size(); i2++) {
                ucd ucdVar = z77Var.k.media.webpage.attributes.get(i2);
                if (ucdVar instanceof zcd) {
                    return ((zcd) ucdVar).id;
                }
            }
        }
        return z77Var.k.reply_to.story_id;
    }

    public final void c(bm6 bm6Var, Runnable runnable, int i, boolean z, uze uzeVar) {
        e9b e9bVar = this;
        uze uzeVar2 = uzeVar;
        int i2 = e9bVar.a;
        if (bm6Var == null) {
            runnable.run();
            return;
        }
        ArrayList arrayList = new ArrayList();
        tze d = uze.d(uzeVar2, "fillMessagesWithStories: applying stories for existing array");
        int i3 = 0;
        while (i3 < bm6Var.m()) {
            long j = bm6Var.j(i3);
            ArrayList arrayList2 = (ArrayList) bm6Var.n(i3);
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                z77 z77Var = (z77) arrayList2.get(i4);
                e0d e = e9bVar.e(d(z77Var), j);
                if (e != null && !(e instanceof h0d)) {
                    a(i2, j, z77Var, e);
                    arrayList.add(z77Var);
                    arrayList2.remove(i4);
                    i4--;
                    if (arrayList2.isEmpty()) {
                        Object[] objArr = bm6Var.c;
                        Object obj = objArr[i3];
                        Object obj2 = mog.a;
                        if (obj != obj2) {
                            objArr[i3] = obj2;
                            bm6Var.a = true;
                        }
                        i3--;
                    }
                }
                i4++;
            }
            i3++;
        }
        uze.a(d);
        if (z) {
            e9bVar.j(arrayList);
        }
        if (bm6Var.i()) {
            runnable.run();
            return;
        }
        int[] iArr = {bm6Var.m()};
        int i5 = 0;
        while (i5 < bm6Var.m()) {
            long j2 = bm6Var.j(i5);
            ArrayList arrayList3 = (ArrayList) bm6Var.n(i5);
            lme lmeVar = new lme();
            lmeVar.peer = gg7.w1(i2).n1(j2);
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                lmeVar.id.add(Integer.valueOf(d((z77) arrayList3.get(i6))));
            }
            StringBuilder o = qp8.o(j2, "fillMessagesWithStories: getStoriesByID did=", " ids=");
            o.append(TextUtils.join(",", lmeVar.id));
            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(lmeVar, new yt6(e9bVar, uze.d(uzeVar2, o.toString()), arrayList3, j2, z, uzeVar2, iArr, runnable));
            if (i != 0) {
                ConnectionsManager.getInstance(i2).bindRequestToGuid(sendRequest, i);
            }
            i5++;
            e9bVar = this;
            uzeVar2 = uzeVar;
        }
    }

    public final e0d e(int i, long j) {
        SQLiteDatabase sQLiteDatabase = this.b.b;
        e0d e0dVar = null;
        try {
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + j + " AND story_id = " + i, new Object[0]);
            if (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                if (byteBufferValue != null) {
                    e0dVar = e0d.a(byteBufferValue, byteBufferValue.readInt32(true), true);
                    e0dVar.dialogId = j;
                    byteBufferValue.reuse();
                }
                if (e0dVar != null) {
                    vab.a(e0dVar, byteBufferValue2);
                }
                if (byteBufferValue2 != null) {
                    byteBufferValue2.reuse();
                }
            }
            queryFinalized.dispose();
            return e0dVar;
        } catch (SQLiteException e) {
            qe4.g(e, true);
            return e0dVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0252 A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(z7b z7bVar) {
        boolean z;
        SQLiteCursor sQLiteCursor;
        SQLiteCursor sQLiteCursor2;
        SQLiteDatabase sQLiteDatabase;
        int i;
        int i2;
        int i3;
        bnc bncVar;
        wi7 wi7Var = this.b;
        SQLiteDatabase sQLiteDatabase2 = wi7Var.b;
        ArrayList<qnc> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i4 = this.a;
        ConnectionsManager.getInstance(i4).getCurrentTime();
        boolean z2 = true;
        try {
            int i5 = 0;
            SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
            try {
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                while (queryFinalized.next()) {
                    try {
                        long longValue = queryFinalized.longValue(0);
                        longSparseIntArray.put(longValue, queryFinalized.intValue(1));
                        if (longValue > 0) {
                            arrayList2.add(Long.valueOf(longValue));
                        } else {
                            arrayList3.add(Long.valueOf(longValue));
                        }
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        sQLiteCursor = queryFinalized;
                        try {
                            qe4.g(th, z);
                            pm.h3(new jva((Object) z7bVar, (byte) 22));
                            return;
                        } finally {
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                        }
                    }
                }
                queryFinalized.dispose();
                int i6 = 0;
                while (i6 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i6);
                    int valueAt = longSparseIntArray.valueAt(i6);
                    Locale locale = Locale.US;
                    sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + keyAt, new Object[i5]);
                    try {
                        ArrayList<e0d> arrayList4 = new ArrayList<>();
                        ?? r8 = z2;
                        while (sQLiteCursor2.next()) {
                            LongSparseIntArray longSparseIntArray2 = longSparseIntArray;
                            NativeByteBuffer byteBufferValue = sQLiteCursor2.byteBufferValue(i5);
                            NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(r8);
                            if (byteBufferValue != 0) {
                                sQLiteDatabase = sQLiteDatabase2;
                                e0d a = e0d.a(byteBufferValue, byteBufferValue.readInt32(r8), r8);
                                a.dialogId = keyAt;
                                d0d d0dVar = a.fwd_from;
                                if (d0dVar != null && (bncVar = d0dVar.from) != null) {
                                    wi7.b(bncVar, arrayList2, arrayList3);
                                }
                                int i7 = 0;
                                while (i7 < a.media_areas.size()) {
                                    if (a.media_areas.get(i7) instanceof x9c) {
                                        i2 = i4;
                                        i3 = i7;
                                        long j = ((x9c) a.media_areas.get(i7)).channel_id;
                                        if (!arrayList3.contains(Long.valueOf(j))) {
                                            arrayList3.add(Long.valueOf(j));
                                        }
                                    } else {
                                        i2 = i4;
                                        i3 = i7;
                                    }
                                    i7 = i3 + 1;
                                    i4 = i2;
                                }
                                i = i4;
                                bnc bncVar2 = a.from_id;
                                if (bncVar2 != null) {
                                    wi7.b(bncVar2, arrayList2, arrayList3);
                                }
                                vab.a(a, byteBufferValue2);
                                arrayList4.add(a);
                                byteBufferValue.reuse();
                            } else {
                                sQLiteDatabase = sQLiteDatabase2;
                                i = i4;
                            }
                            if (byteBufferValue2 != null) {
                                byteBufferValue2.reuse();
                            }
                            longSparseIntArray = longSparseIntArray2;
                            sQLiteDatabase2 = sQLiteDatabase;
                            i4 = i;
                            r8 = 1;
                            i5 = 0;
                        }
                        LongSparseIntArray longSparseIntArray3 = longSparseIntArray;
                        SQLiteDatabase sQLiteDatabase3 = sQLiteDatabase2;
                        int i8 = i4;
                        sQLiteCursor2.dispose();
                        rnc rncVar = new rnc();
                        rncVar.stories = arrayList4;
                        rncVar.max_read_id = valueAt;
                        rncVar.peer = gg7.w1(i8).C1(keyAt);
                        arrayList.add(rncVar);
                        i6++;
                        longSparseIntArray = longSparseIntArray3;
                        sQLiteDatabase2 = sQLiteDatabase3;
                        i4 = i8;
                        z2 = true;
                        i5 = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        z = true;
                        sQLiteCursor = sQLiteCursor2;
                        qe4.g(th, z);
                        pm.h3(new jva((Object) z7bVar, (byte) 22));
                        return;
                    }
                }
                int i9 = i4;
                dtd dtdVar = new dtd();
                dtdVar.peer_stories = arrayList;
                dtdVar.users = wi7Var.m0(arrayList2);
                ArrayList<iqb> arrayList5 = new ArrayList<>();
                try {
                    wi7Var.T(TextUtils.join(",", arrayList3), arrayList5);
                } catch (Exception e) {
                    arrayList5.clear();
                    wi7Var.p(e, true);
                }
                dtdVar.chats = arrayList5;
                int i10 = 0;
                while (true) {
                    int size = dtdVar.peer_stories.size();
                    ArrayList<qnc> arrayList6 = dtdVar.peer_stories;
                    if (i10 >= size) {
                        Collections.sort(arrayList6, Comparator$-CC.comparingInt(new vn((byte) 21)));
                        pm.h3(new q8b(z7bVar, dtdVar, (byte) 7));
                        return;
                    }
                    qnc qncVar = arrayList6.get(i10);
                    long n = nth.n(qncVar.peer);
                    ArrayList<e0d> arrayList7 = qncVar.stories;
                    int currentTime = ConnectionsManager.getInstance(i9).getCurrentTime();
                    SQLiteDatabase sQLiteDatabase4 = wi7Var.b;
                    int i11 = 0;
                    ArrayList arrayList8 = null;
                    ArrayList arrayList9 = null;
                    while (i11 < arrayList7.size()) {
                        e0d e0dVar = arrayList7.get(i11);
                        if (currentTime > arrayList7.get(i11).expire_date) {
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                                arrayList8 = new ArrayList();
                            }
                            arrayList9.add(Integer.valueOf(e0dVar.id));
                            arrayList8.add(e0dVar);
                            arrayList7.remove(i11);
                            i11--;
                        }
                        i11++;
                    }
                    if (arrayList8 != null) {
                        String join = TextUtils.join(", ", arrayList9);
                        try {
                            Locale locale2 = Locale.US;
                            sQLiteDatabase4.executeFast("DELETE FROM stories WHERE dialog_id = " + n + " AND story_id IN (" + join + ")").stepThis().dispose();
                        } catch (SQLiteException e2) {
                            qe4.g(e2, true);
                        }
                    }
                    if (qncVar.stories.isEmpty()) {
                        dtdVar.peer_stories.remove(i10);
                        i10--;
                    }
                    Collections.sort(qncVar.stories, t8b.X);
                    i10++;
                }
            } catch (Throwable th3) {
                th = th3;
                sQLiteCursor2 = queryFinalized;
            }
        } catch (Throwable th4) {
            th = th4;
            z = true;
            sQLiteCursor = null;
        }
    }

    public final void g(long j, qnc qncVar) {
        SQLiteDatabase sQLiteDatabase = this.b.b;
        if (qncVar != null) {
            try {
                ArrayList<e0d> arrayList = qncVar.stories;
                SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
                for (int i = 0; i < arrayList.size(); i++) {
                    executeFast.requery();
                    e0d e0dVar = arrayList.get(i);
                    if (e0dVar instanceof g0d) {
                        qe4.d("try write deleted story");
                    } else {
                        executeFast.bindLong(1, j);
                        executeFast.bindLong(2, e0dVar.id);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(e0dVar.getObjectSize());
                        e0dVar.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(3, nativeByteBuffer);
                        NativeByteBuffer b = vab.b(e0dVar);
                        if (b != null) {
                            executeFast.bindByteBuffer(4, b);
                            b.reuse();
                        } else {
                            executeFast.bindNull(4);
                        }
                        executeFast.step();
                        nativeByteBuffer.reuse();
                    }
                }
                executeFast.dispose();
                Locale locale = Locale.US;
                sQLiteDatabase.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + qncVar.max_read_id + ")").stepThis().dispose();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final void h(long j, e0d e0dVar) {
        try {
            SQLitePreparedStatement executeFast = this.b.b.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
            if (e0dVar instanceof g0d) {
                qe4.d("putStoryInternal: try write deleted story");
                return;
            }
            executeFast.bindLong(1, j);
            executeFast.bindLong(2, e0dVar.id);
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(e0dVar.getObjectSize());
            e0dVar.serializeToStream(nativeByteBuffer);
            executeFast.bindByteBuffer(3, nativeByteBuffer);
            NativeByteBuffer b = vab.b(e0dVar);
            if (b != null) {
                executeFast.bindByteBuffer(4, b);
                b.reuse();
            } else {
                executeFast.bindNull(4);
            }
            executeFast.step();
            nativeByteBuffer.reuse();
            executeFast.dispose();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void i(int i, long j) {
        qnc qncVar;
        qnc qncVar2;
        wi7 wi7Var = this.b;
        int i2 = this.a;
        if (j > 0) {
            t8d c2 = gg7.w1(i2).c2(j);
            if (c2 != null && (qncVar2 = c2.stories) != null) {
                qncVar2.max_read_id = i;
                wi7Var.r2(c2, false);
            }
        } else {
            lqb P0 = gg7.w1(i2).P0(-j);
            if (P0 != null && (qncVar = P0.stories) != null) {
                qncVar.max_read_id = i;
                wi7Var.U1(P0, false);
            }
        }
        wi7Var.a.b(new c9b(this, j, i, (byte) 1));
    }

    public final void j(List list) {
        wi7 wi7Var = this.b;
        try {
            SQLiteDatabase sQLiteDatabase = wi7Var.b;
            if (list.isEmpty()) {
                return;
            }
            SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("UPDATE messages_v2 SET replydata = ? WHERE mid = ? AND uid = ?");
            SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("UPDATE messages_topics SET replydata = ? WHERE mid = ? AND uid = ?");
            SQLitePreparedStatement executeFast3 = sQLiteDatabase.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
            SQLitePreparedStatement executeFast4 = sQLiteDatabase.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
            for (int i = 0; i < list.size(); i++) {
                z77 z77Var = (z77) list.get(i);
                int i2 = 0;
                while (i2 < 2) {
                    if (z77Var.k.replyStory != null) {
                        SQLitePreparedStatement sQLitePreparedStatement = i2 == 0 ? executeFast : executeFast2;
                        if (sQLitePreparedStatement != null) {
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(z77Var.k.replyStory.getObjectSize());
                            z77Var.k.replyStory.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.bindInteger(2, z77Var.j1());
                            sQLitePreparedStatement.bindLong(3, z77.E0(z77Var.k));
                            sQLitePreparedStatement.step();
                        }
                    } else {
                        SQLitePreparedStatement sQLitePreparedStatement2 = i2 == 0 ? executeFast3 : executeFast4;
                        if (sQLitePreparedStatement2 != null) {
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(z77Var.k.getObjectSize());
                            z77Var.k.serializeToStream(nativeByteBuffer2);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer2);
                            sQLitePreparedStatement2.bindInteger(2, z77Var.j1());
                            sQLitePreparedStatement2.bindLong(3, z77.E0(z77Var.k));
                            sQLitePreparedStatement2.step();
                        }
                    }
                    i2++;
                }
            }
            executeFast.dispose();
            executeFast2.dispose();
            executeFast3.dispose();
            executeFast4.dispose();
        } catch (Throwable th) {
            wi7Var.p(th, true);
        }
    }

    public final void k(long j, e0d e0dVar) {
        if (j == 0) {
            return;
        }
        this.b.a.b(new nx9((Object) this, j, (Object) e0dVar, (byte) 8));
    }

    public final void l(long j, e0d e0dVar) {
        if (j == 0 || e0dVar == null) {
            return;
        }
        if (e0dVar instanceof g0d) {
            qe4.d("StoriesStorage: try write deleted story");
        }
        if (h9b.w(this.a, e0dVar)) {
            qe4.d("StoriesStorage: try write expired story");
        }
        try {
            SQLitePreparedStatement executeFast = this.b.b.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindLong(2, e0dVar.id);
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(e0dVar.getObjectSize());
            e0dVar.serializeToStream(nativeByteBuffer);
            executeFast.bindByteBuffer(3, nativeByteBuffer);
            NativeByteBuffer b = vab.b(e0dVar);
            if (b != null) {
                executeFast.bindByteBuffer(4, b);
                b.reuse();
            } else {
                executeFast.bindNull(4);
            }
            executeFast.step();
            nativeByteBuffer.reuse();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
