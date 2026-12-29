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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class igb {
    public int a;
    public cn7 b;

    public static void a(int i, long j, dc7 dc7Var, TL_stories.StoryItem storyItem) {
        d5d d5dVar;
        TLRPC.Message message = dc7Var.k;
        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
        if ((messageReplyHeader instanceof TLRPC.TL_messageReplyStoryHeader) && messageReplyHeader.story_id == storyItem.id) {
            message.replyStory = b(i, j, storyItem);
        }
        int i2 = dc7Var.D;
        if (i2 == 23 || i2 == 24) {
            rb7 rb7Var = new rb7();
            rb7Var.user_id = gj3.n(dc7Var.k.media.peer);
            TLRPC.MessageMedia messageMedia = dc7Var.k.media;
            rb7Var.peer = messageMedia.peer;
            rb7Var.id = messageMedia.id;
            rb7Var.storyItem = b(i, j, storyItem);
            TLRPC.Message message2 = dc7Var.k;
            rb7Var.via_mention = message2.media.via_mention;
            message2.media = rb7Var;
        }
        TLRPC.MessageMedia messageMedia2 = dc7Var.k.media;
        if (messageMedia2 == null || (d5dVar = messageMedia2.webpage) == null || d5dVar.attributes == null) {
            return;
        }
        for (int i3 = 0; i3 < dc7Var.k.media.webpage.attributes.size(); i3++) {
            TLRPC.WebPageAttribute webPageAttribute = dc7Var.k.media.webpage.attributes.get(i3);
            if (webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) {
                TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPageAttribute;
                if (tL_webPageAttributeStory.id == storyItem.id) {
                    webPageAttribute.flags |= 1;
                    tL_webPageAttributeStory.storyItem = b(i, j, storyItem);
                }
            }
        }
    }

    public static TL_stories.StoryItem b(int i, long j, TL_stories.StoryItem storyItem) {
        if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
            return storyItem;
        }
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        int i2 = storyItem.expire_date;
        boolean z = false;
        if (i2 <= 0 ? currentTime - storyItem.date > 86400 : currentTime > i2) {
            z = true;
        }
        if (storyItem.pinned || !z || j == 0 || j == t9f.h(i).n) {
            return storyItem;
        }
        TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
        tL_storyItemDeleted.id = storyItem.id;
        return tL_storyItemDeleted;
    }

    public static int d(dc7 dc7Var) {
        d5d d5dVar;
        int i = dc7Var.D;
        if (i == 23 || i == 24) {
            return dc7Var.k.media.id;
        }
        TLRPC.MessageMedia messageMedia = dc7Var.k.media;
        if (messageMedia != null && (d5dVar = messageMedia.webpage) != null && d5dVar.attributes != null) {
            for (int i2 = 0; i2 < dc7Var.k.media.webpage.attributes.size(); i2++) {
                TLRPC.WebPageAttribute webPageAttribute = dc7Var.k.media.webpage.attributes.get(i2);
                if (webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) {
                    return ((TLRPC.TL_webPageAttributeStory) webPageAttribute).id;
                }
            }
        }
        return dc7Var.k.reply_to.story_id;
    }

    public final void c(sp6 sp6Var, Runnable runnable, int i, boolean z, xqe xqeVar) {
        igb igbVar = this;
        xqe xqeVar2 = xqeVar;
        int i2 = igbVar.a;
        if (sp6Var == null) {
            runnable.run();
            return;
        }
        ArrayList arrayList = new ArrayList();
        wqe d = xqe.d(xqeVar2, "fillMessagesWithStories: applying stories for existing array");
        int i3 = 0;
        while (i3 < sp6Var.m()) {
            long j = sp6Var.j(i3);
            ArrayList arrayList2 = (ArrayList) sp6Var.n(i3);
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                dc7 dc7Var = (dc7) arrayList2.get(i4);
                TL_stories.StoryItem e = igbVar.e(d(dc7Var), j);
                if (e != null && !(e instanceof TL_stories.TL_storyItemSkipped)) {
                    a(i2, j, dc7Var, e);
                    arrayList.add(dc7Var);
                    arrayList2.remove(i4);
                    i4--;
                    if (arrayList2.isEmpty()) {
                        Object[] objArr = sp6Var.c;
                        Object obj = objArr[i3];
                        Object obj2 = wgg.a;
                        if (obj != obj2) {
                            objArr[i3] = obj2;
                            sp6Var.a = true;
                        }
                        i3--;
                    }
                }
                i4++;
            }
            i3++;
        }
        xqe.a(d);
        if (z) {
            igbVar.j(arrayList);
        }
        if (sp6Var.i()) {
            runnable.run();
            return;
        }
        int[] iArr = {sp6Var.m()};
        int i5 = 0;
        while (i5 < sp6Var.m()) {
            long j2 = sp6Var.j(i5);
            ArrayList arrayList3 = (ArrayList) sp6Var.n(i5);
            kde kdeVar = new kde();
            kdeVar.peer = mk7.w1(i2).n1(j2);
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                kdeVar.id.add(Integer.valueOf(d((dc7) arrayList3.get(i6))));
            }
            StringBuilder o = nu8.o(j2, "fillMessagesWithStories: getStoriesByID did=", " ids=");
            o.append(TextUtils.join(",", kdeVar.id));
            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(kdeVar, new tx6(igbVar, xqe.d(xqeVar2, o.toString()), arrayList3, j2, z, xqeVar2, iArr, runnable));
            if (i != 0) {
                ConnectionsManager.getInstance(i2).bindRequestToGuid(sendRequest, i);
            }
            i5++;
            igbVar = this;
            xqeVar2 = xqeVar;
        }
    }

    public final TL_stories.StoryItem e(int i, long j) {
        SQLiteDatabase sQLiteDatabase = this.b.b;
        TL_stories.StoryItem storyItem = null;
        try {
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + j + " AND story_id = " + i, new Object[0]);
            if (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                if (byteBufferValue != null) {
                    storyItem = TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                    storyItem.dialogId = j;
                    byteBufferValue.reuse();
                }
                if (storyItem != null) {
                    zhb.a(storyItem, byteBufferValue2);
                }
                if (byteBufferValue2 != null) {
                    byteBufferValue2.reuse();
                }
            }
            queryFinalized.dispose();
            return storyItem;
        } catch (SQLiteException e) {
            ug4.g(e, true);
            return storyItem;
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
    public final void f(cfb cfbVar) {
        boolean z;
        SQLiteCursor sQLiteCursor;
        SQLiteCursor sQLiteCursor2;
        SQLiteDatabase sQLiteDatabase;
        int i;
        int i2;
        int i3;
        ukc ukcVar;
        cn7 cn7Var = this.b;
        SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
        ArrayList<flc> arrayList = new ArrayList<>();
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
                            ug4.g(th, z);
                            nm.h3(new qwa((Object) cfbVar, (byte) 25));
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
                        ArrayList<TL_stories.StoryItem> arrayList4 = new ArrayList<>();
                        ?? r8 = z2;
                        while (sQLiteCursor2.next()) {
                            LongSparseIntArray longSparseIntArray2 = longSparseIntArray;
                            NativeByteBuffer byteBufferValue = sQLiteCursor2.byteBufferValue(i5);
                            NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(r8);
                            if (byteBufferValue != 0) {
                                sQLiteDatabase = sQLiteDatabase2;
                                TL_stories.StoryItem TLdeserialize = TL_stories.StoryItem.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r8), r8);
                                TLdeserialize.dialogId = keyAt;
                                quc qucVar = TLdeserialize.fwd_from;
                                if (qucVar != null && (ukcVar = qucVar.from) != null) {
                                    cn7.b(ukcVar, arrayList2, arrayList3);
                                }
                                int i7 = 0;
                                while (i7 < TLdeserialize.media_areas.size()) {
                                    if (TLdeserialize.media_areas.get(i7) instanceof sdc) {
                                        i2 = i4;
                                        i3 = i7;
                                        long j = ((sdc) TLdeserialize.media_areas.get(i7)).channel_id;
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
                                ukc ukcVar2 = TLdeserialize.from_id;
                                if (ukcVar2 != null) {
                                    cn7.b(ukcVar2, arrayList2, arrayList3);
                                }
                                zhb.a(TLdeserialize, byteBufferValue2);
                                arrayList4.add(TLdeserialize);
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
                        glc glcVar = new glc();
                        glcVar.stories = arrayList4;
                        glcVar.max_read_id = valueAt;
                        glcVar.peer = mk7.w1(i8).C1(keyAt);
                        arrayList.add(glcVar);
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
                        ug4.g(th, z);
                        nm.h3(new qwa((Object) cfbVar, (byte) 25));
                        return;
                    }
                }
                int i9 = i4;
                jkd jkdVar = new jkd();
                jkdVar.peer_stories = arrayList;
                jkdVar.users = cn7Var.m0(arrayList2);
                ArrayList<bxb> arrayList5 = new ArrayList<>();
                try {
                    cn7Var.T(TextUtils.join(",", arrayList3), arrayList5);
                } catch (Exception e) {
                    arrayList5.clear();
                    cn7Var.p(e, true);
                }
                jkdVar.chats = arrayList5;
                int i10 = 0;
                while (true) {
                    int size = jkdVar.peer_stories.size();
                    ArrayList<flc> arrayList6 = jkdVar.peer_stories;
                    if (i10 >= size) {
                        Collections.sort(arrayList6, Comparator$-CC.comparingInt(new tn((byte) 21)));
                        nm.h3(new ufb(cfbVar, jkdVar, (byte) 7));
                        return;
                    }
                    flc flcVar = arrayList6.get(i10);
                    long n = gj3.n(flcVar.peer);
                    ArrayList<TL_stories.StoryItem> arrayList7 = flcVar.stories;
                    int currentTime = ConnectionsManager.getInstance(i9).getCurrentTime();
                    SQLiteDatabase sQLiteDatabase4 = cn7Var.b;
                    int i11 = 0;
                    ArrayList arrayList8 = null;
                    ArrayList arrayList9 = null;
                    while (i11 < arrayList7.size()) {
                        TL_stories.StoryItem storyItem = arrayList7.get(i11);
                        if (currentTime > arrayList7.get(i11).expire_date) {
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                                arrayList8 = new ArrayList();
                            }
                            arrayList9.add(Integer.valueOf(storyItem.id));
                            arrayList8.add(storyItem);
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
                            ug4.g(e2, true);
                        }
                    }
                    if (flcVar.stories.isEmpty()) {
                        jkdVar.peer_stories.remove(i10);
                        i10--;
                    }
                    Collections.sort(flcVar.stories, xfb.X);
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

    public final void g(long j, flc flcVar) {
        SQLiteDatabase sQLiteDatabase = this.b.b;
        if (flcVar != null) {
            try {
                ArrayList<TL_stories.StoryItem> arrayList = flcVar.stories;
                SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
                for (int i = 0; i < arrayList.size(); i++) {
                    executeFast.requery();
                    TL_stories.StoryItem storyItem = arrayList.get(i);
                    if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                        ug4.d("try write deleted story");
                    } else {
                        executeFast.bindLong(1, j);
                        executeFast.bindLong(2, storyItem.id);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                        storyItem.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(3, nativeByteBuffer);
                        NativeByteBuffer b = zhb.b(storyItem);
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
                sQLiteDatabase.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + flcVar.max_read_id + ")").stepThis().dispose();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final void h(long j, TL_stories.StoryItem storyItem) {
        try {
            SQLitePreparedStatement executeFast = this.b.b.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
            if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                ug4.d("putStoryInternal: try write deleted story");
                return;
            }
            executeFast.bindLong(1, j);
            executeFast.bindLong(2, storyItem.id);
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
            storyItem.serializeToStream(nativeByteBuffer);
            executeFast.bindByteBuffer(3, nativeByteBuffer);
            NativeByteBuffer b = zhb.b(storyItem);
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
            ug4.g(e, true);
        }
    }

    public final void i(int i, long j) {
        flc flcVar;
        flc flcVar2;
        cn7 cn7Var = this.b;
        int i2 = this.a;
        if (j > 0) {
            l2d c2 = mk7.w1(i2).c2(j);
            if (c2 != null && (flcVar2 = c2.stories) != null) {
                flcVar2.max_read_id = i;
                cn7Var.r2(c2, false);
            }
        } else {
            dxb P0 = mk7.w1(i2).P0(-j);
            if (P0 != null && (flcVar = P0.stories) != null) {
                flcVar.max_read_id = i;
                cn7Var.U1(P0, false);
            }
        }
        cn7Var.a.b(new ggb(this, j, i, (byte) 1));
    }

    public final void j(List list) {
        cn7 cn7Var = this.b;
        try {
            SQLiteDatabase sQLiteDatabase = cn7Var.b;
            if (list.isEmpty()) {
                return;
            }
            SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("UPDATE messages_v2 SET replydata = ? WHERE mid = ? AND uid = ?");
            SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("UPDATE messages_topics SET replydata = ? WHERE mid = ? AND uid = ?");
            SQLitePreparedStatement executeFast3 = sQLiteDatabase.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
            SQLitePreparedStatement executeFast4 = sQLiteDatabase.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
            for (int i = 0; i < list.size(); i++) {
                dc7 dc7Var = (dc7) list.get(i);
                int i2 = 0;
                while (i2 < 2) {
                    if (dc7Var.k.replyStory != null) {
                        SQLitePreparedStatement sQLitePreparedStatement = i2 == 0 ? executeFast : executeFast2;
                        if (sQLitePreparedStatement != null) {
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(dc7Var.k.replyStory.getObjectSize());
                            dc7Var.k.replyStory.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.bindInteger(2, dc7Var.j1());
                            sQLitePreparedStatement.bindLong(3, dc7.E0(dc7Var.k));
                            sQLitePreparedStatement.step();
                        }
                    } else {
                        SQLitePreparedStatement sQLitePreparedStatement2 = i2 == 0 ? executeFast3 : executeFast4;
                        if (sQLitePreparedStatement2 != null) {
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(dc7Var.k.getObjectSize());
                            dc7Var.k.serializeToStream(nativeByteBuffer2);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer2);
                            sQLitePreparedStatement2.bindInteger(2, dc7Var.j1());
                            sQLitePreparedStatement2.bindLong(3, dc7.E0(dc7Var.k));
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
            cn7Var.p(th, true);
        }
    }

    public final void k(long j, TL_stories.StoryItem storyItem) {
        if (j == 0) {
            return;
        }
        this.b.a.b(new l3a((Object) this, j, (Object) storyItem, (byte) 8));
    }

    public final void l(long j, TL_stories.StoryItem storyItem) {
        if (j == 0 || storyItem == null) {
            return;
        }
        if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
            ug4.d("StoriesStorage: try write deleted story");
        }
        if (mgb.w(this.a, storyItem)) {
            ug4.d("StoriesStorage: try write expired story");
        }
        try {
            SQLitePreparedStatement executeFast = this.b.b.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindLong(2, storyItem.id);
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
            storyItem.serializeToStream(nativeByteBuffer);
            executeFast.bindByteBuffer(3, nativeByteBuffer);
            NativeByteBuffer b = zhb.b(storyItem);
            if (b != null) {
                executeFast.bindByteBuffer(4, b);
                b.reuse();
            } else {
                executeFast.bindNull(4);
            }
            executeFast.step();
            nativeByteBuffer.reuse();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
