// default package

import android.content.Context;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class v00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ v00(xm9 xm9Var, int i, TLObject tLObject, String str, long j) {
        this.a = (byte) 10;
        this.d = xm9Var;
        this.c = i;
        this.e = tLObject;
        this.f = str;
        this.b = j;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        cn7 cn7Var = (cn7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        sp6 sp6Var = cn7Var.N;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                cn7Var.b.beginTransaction();
                executeFast = cn7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (arrayList != null) {
                int size = arrayList.size();
                z = false;
                for (int i2 = 0; i2 < size; i2++) {
                    h3c h3cVar = (h3c) arrayList.get(i2);
                    long n = gj3.n(h3cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, h3cVar.folder_id);
                    if (h3cVar.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    sp6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    s6c s6cVar = (s6c) arrayList2.get(i3);
                    long m = gj3.m(s6cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, s6cVar.folder_id);
                    if (s6cVar.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    sp6Var.l(m);
                }
            } else {
                executeFast.requery();
                executeFast.bindInteger(1, i);
                boolean z2 = i == 1;
                executeFast.bindInteger(2, 0);
                executeFast.bindLong(3, j);
                executeFast.step();
                z = z2;
            }
            executeFast.dispose();
            cn7Var.b.commitTransaction();
            if (!z) {
                cn7Var.m(1);
            }
            cn7Var.z1(false);
            SQLiteDatabase sQLiteDatabase = cn7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            cn7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = cn7Var.b;
            if (sQLiteDatabase3 != null) {
                sQLiteDatabase3.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
            throw th;
        }
    }

    private final void b() {
        boolean z;
        boolean z2;
        xm9 xm9Var = (xm9) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        HashMap hashMap = xm9Var.p;
        HashMap hashMap2 = xm9Var.r;
        HashMap hashMap3 = xm9Var.q;
        ubf ubfVar = xm9Var.d;
        int i = xm9Var.a;
        ArrayList arrayList = xm9Var.e;
        if (this.c == xm9Var.D) {
            xm9Var.C = -1;
            boolean z3 = true;
            if (!(tLObject instanceof TL_stars.resaleStarGifts)) {
                xm9Var.A = false;
                xm9Var.B = true;
                if (ubfVar != null) {
                    ubfVar.a(Boolean.valueOf(TextUtils.isEmpty(str)));
                    return;
                }
                return;
            }
            TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject;
            mk7.w1(i).o4(resalestargifts.users, false);
            mk7.w1(i).h4(resalestargifts.chats, false);
            if (TextUtils.isEmpty(str)) {
                arrayList.clear();
                xm9Var.g = 0;
                xm9Var.x = 0;
                z = true;
            } else {
                z = false;
            }
            ArrayList<TL_stars.StarGift> arrayList2 = resalestargifts.gifts;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                TL_stars.StarGift starGift = arrayList2.get(i2);
                i2++;
                boolean z4 = z3;
                TL_stars.StarGift starGift2 = starGift;
                if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                    if (v4b.D1(i, tL_starGiftUnique) || (xm9Var.y && v38.p(tL_starGiftUnique))) {
                        xm9Var.x++;
                    } else {
                        arrayList.add(tL_starGiftUnique);
                    }
                }
                z3 = z4;
            }
            boolean z5 = z3;
            xm9Var.f = Math.max(arrayList.size(), resalestargifts.count - xm9Var.x);
            if (TLObject.hasFlag(resalestargifts.flags, 8)) {
                xm9Var.g = resalestargifts.unlisted_count;
            }
            xm9Var.B = (arrayList.size() >= xm9Var.f || TextUtils.isEmpty(resalestargifts.next_offset)) ? z5 : false;
            xm9Var.t = resalestargifts.next_offset;
            xm9Var.A = false;
            ArrayList<xrc> arrayList3 = resalestargifts.attributes;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                z2 = z;
            } else {
                ArrayList<xrc> arrayList4 = resalestargifts.attributes;
                long j = resalestargifts.attributes_hash;
                HashMap l = xm9.l(i);
                z2 = z;
                long j2 = this.b;
                l.put(Long.valueOf(j2), new vm9(arrayList4, j));
                cn7 c0 = cn7.c0(i);
                c0.a.b(new p50((Object) arrayList4, (Object) c0, j2, j, (byte) 13));
                xm9Var.z();
            }
            if (!resalestargifts.counters.isEmpty() || TextUtils.isEmpty(str)) {
                hashMap3.clear();
                hashMap2.clear();
                hashMap.clear();
                ArrayList<yrc> arrayList5 = resalestargifts.counters;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    yrc yrcVar = arrayList5.get(i3);
                    i3++;
                    yrc yrcVar2 = yrcVar;
                    zrc zrcVar = yrcVar2.attribute;
                    if (zrcVar instanceof asc) {
                        hashMap3.put(Integer.valueOf(zrcVar.backdrop_id), Integer.valueOf(yrcVar2.count));
                    } else if (zrcVar instanceof csc) {
                        hashMap2.put(Long.valueOf(zrcVar.document_id), Integer.valueOf(yrcVar2.count));
                    } else if (zrcVar instanceof bsc) {
                        hashMap.put(Long.valueOf(zrcVar.document_id), Integer.valueOf(yrcVar2.count));
                    }
                }
            }
            if (ubfVar != null) {
                ubfVar.a(Boolean.valueOf(z2));
            }
        }
    }

    private final void c() {
        TL_stories.StoryItem storyItem;
        xfb xfbVar = (xfb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = xfbVar.a;
        HashSet hashSet = xfbVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            okd okdVar = (okd) tLObject;
            mk7.w1(i).o4(okdVar.users, false);
            mk7.w1(i).h4(okdVar.chats, false);
            for (int i3 = 0; i3 < okdVar.stories.size(); i3++) {
                if (okdVar.stories.get(i3).id == i2) {
                    storyItem = okdVar.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        xfbVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            e1d e1dVar = new e1d();
            e1dVar.peer = mk7.w1(i).C1(j);
            e1dVar.story = storyItem;
            xfbVar.b0(e1dVar);
            return;
        }
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (str2.endsWith(":" + j + ":" + i2)) {
                hashSet.remove(str2);
                break;
            }
        }
        hashSet.add(str);
        xfbVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void d() {
        zhe zheVar = (zhe) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        sp6 sp6Var = zheVar.l;
        sp6 sp6Var2 = zheVar.k;
        sp6 sp6Var3 = zheVar.j;
        if (this.c == zheVar.c) {
            long j = this.b;
            sp6Var3.k(j, arrayList);
            sp6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) sp6Var.f(j);
            sp6Var.l(j);
            if (j == zheVar.d) {
                d57 d57Var = zheVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) sp6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) sp6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        d57Var.l0(arrayList5);
                        q47 q47Var = (q47) d57Var.b;
                        if (gj3.D(j)) {
                            k2d k2dVar = (k2d) zheVar.h.f(j);
                            q47Var.a.setQueueTitle(k2dVar != null ? jx2.m(0, k2dVar.first_name, k2dVar.last_name) : "DELETED USER");
                        } else {
                            bxb bxbVar = (bxb) zheVar.i.f(-j);
                            q47Var.a.setQueueTitle(bxbVar != null ? bxbVar.title : "DELETED CHAT");
                        }
                        dc7 dc7Var = (dc7) arrayList4.get(0);
                        d17 d17Var = new d17();
                        d17Var.i((long) (dc7Var.P0() * 1000.0d));
                        d17Var.j("android.media.metadata.ARTIST", dc7Var.B1(true));
                        d17Var.j("android.media.metadata.TITLE", dc7Var.D1(true));
                        d57Var.j0(new MediaMetadataCompat(d17Var.a));
                    }
                }
            }
            if (arrayList3 != null) {
                for (int i = 0; i < arrayList3.size(); i++) {
                    ((Runnable) arrayList3.get(i)).run();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0428  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        SQLiteCursor sQLiteCursor;
        boolean z;
        int i;
        SQLiteCursor queryFinalized;
        boolean z2;
        boolean z3;
        int i2;
        switch (this.a) {
            case 0:
                new xea((Context) this.d, this.c, ((d15) this.e).d, null, this.b, (c45) this.f, false, false).show();
                return;
            case 1:
                sr0 sr0Var = (sr0) this.d;
                long[] jArr = (long[]) this.e;
                long j = this.b;
                int i3 = this.c;
                Runnable runnable = (Runnable) this.f;
                for (long j2 : jArr) {
                    cn7 messagesStorage = sr0Var.getMessagesStorage();
                    messagesStorage.getClass();
                    messagesStorage.L(new ql7(messagesStorage, i3, j, j2, (byte) 4));
                }
                nm.h3(runnable);
                return;
            case 2:
                bv0 bv0Var = (bv0) this.d;
                av0 av0Var = (av0) this.e;
                int i4 = this.c;
                TLObject tLObject = (TLObject) this.f;
                long j3 = this.b;
                int i5 = bv0Var.a;
                boolean[] zArr = av0Var.d;
                boolean[] zArr2 = av0Var.b;
                ArrayList[] arrayListArr = av0Var.a;
                zArr[i4] = false;
                if (tLObject instanceof ajd) {
                    ajd ajdVar = (ajd) tLObject;
                    mk7.w1(i5).o4(ajdVar.users, false);
                    mk7.w1(i5).h4(ajdVar.chats, false);
                    arrayListArr[i4].addAll(ajdVar.history);
                    zArr2[i4] = !arrayListArr[i4].isEmpty() || zArr2[i4];
                    boolean[] zArr3 = av0Var.e;
                    boolean z4 = (ajdVar.flags & 1) == 0;
                    zArr3[i4] = z4;
                    av0Var.c[i4] = z4 ? null : ajdVar.next_offset;
                    ex7.f(i5).k(ex7.J3, Long.valueOf(j3));
                    return;
                }
                return;
            case 3:
                pd2 pd2Var = (pd2) this.d;
                k2d k2dVar = (k2d) this.e;
                int i6 = this.c;
                bxb bxbVar = (bxb) this.f;
                long j4 = this.b;
                sd0[] sd0VarArr = pd2Var.t7;
                if (k2dVar != null) {
                    sd0VarArr[i6].p(k2dVar);
                    pd2Var.s7[i6].S(k2dVar, pd2Var.t7[i6], null);
                    return;
                } else if (bxbVar == null) {
                    sd0VarArr[i6].j(j4, "", "", null);
                    return;
                } else {
                    sd0VarArr[i6].o(bxbVar);
                    pd2Var.s7[i6].S(bxbVar, pd2Var.t7[i6], null);
                    return;
                }
            case 4:
                ubf ubfVar = (ubf) this.d;
                int i7 = this.c;
                long j5 = this.b;
                e eVar = (e) this.e;
                j38 j38Var = (j38) this.f;
                ubfVar.a(Boolean.TRUE);
                v41.Y().Q(R.raw.contact_check, 36, fj6.M0(2131749167, null)).j();
                l95.a(i7, j5, System.currentTimeMillis() + 180000, 0, new wq2(ubfVar, eVar, i7, j38Var));
                return;
            case 5:
                byte b = 5;
                byte b2 = 4;
                zz6 zz6Var = (zz6) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                int i8 = this.c;
                ubf ubfVar2 = (ubf) this.f;
                long j6 = this.b;
                if (tLObject2 instanceof tcd) {
                    zz6Var.u1(i8, (tcd) tLObject2, new gp0(ubfVar2, b2));
                    return;
                } else {
                    zz6Var.C1(i8, null, false, (int) (System.currentTimeMillis() / 1000), j6, new gp0(ubfVar2, b));
                    return;
                }
            case 6:
                cn7 cn7Var = (cn7) this.d;
                int i9 = this.c;
                long j7 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.e;
                String str = (String) this.f;
                try {
                    cn7Var.b.beginTransaction();
                    TLRPC.TL_message g0 = cn7Var.g0(i9, j7);
                    g0.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                    g0.voiceTranscriptionRated = message.voiceTranscriptionRated;
                    g0.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                    g0.voiceTranscriptionForce = message.voiceTranscriptionForce;
                    g0.voiceTranscriptionId = message.voiceTranscriptionId;
                    g0.voiceTranscriptionExpanded = message.voiceTranscriptionExpanded;
                    g0.voiceTranscription = str;
                    g0.voiceTranscriptionLocal = message.voiceTranscriptionLocal;
                    g0.voiceTranscriptionWords = message.voiceTranscriptionWords;
                    int i10 = 0;
                    while (i10 < 2) {
                        SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
                        SQLitePreparedStatement executeFast = i10 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                        try {
                            executeFast.requery();
                            NativeByteBuffer c = bb7.c(g0);
                            if (c != null) {
                                executeFast.bindByteBuffer(1, c);
                            } else {
                                executeFast.bindNull(1);
                            }
                            executeFast.bindInteger(2, i9);
                            executeFast.bindLong(3, j7);
                            executeFast.step();
                            executeFast.dispose();
                            cn7Var.b.commitTransaction();
                            if (c != null) {
                                c.reuse();
                            }
                            i10++;
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            try {
                                cn7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase3 = cn7Var.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteDatabase = cn7Var.b;
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.commitTransaction();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLitePreparedStatement = executeFast;
                            sQLiteDatabase = cn7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    SQLiteDatabase sQLiteDatabase4 = cn7Var.b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.commitTransaction();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLitePreparedStatement = null;
                }
            case 7:
                cn7 cn7Var2 = (cn7) this.d;
                long j8 = this.b;
                int i11 = this.c;
                ykd ykdVar = (ykd) this.e;
                ki7 ki7Var = (ki7) this.f;
                long j9 = -j8;
                try {
                    try {
                        i = 0;
                        queryFinalized = cn7Var2.b.queryFinalized("SELECT pinned FROM dialogs WHERE did = " + j9, new Object[0]);
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteCursor = null;
                }
                try {
                    if (queryFinalized.next()) {
                        i = queryFinalized.intValue(0);
                        z2 = false;
                    } else {
                        z2 = i11 != 0;
                    }
                    queryFinalized.dispose();
                    cn7Var2.b.executeFast("DELETE FROM chat_pinned_count WHERE uid = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("DELETE FROM bot_keyboard WHERE uid = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("UPDATE media_counts_v2 SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("DELETE FROM messages_holes WHERE uid = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("DELETE FROM media_holes_v2 WHERE uid = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("DELETE FROM topics WHERE did = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("DELETE FROM media_topics WHERE uid = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("DELETE FROM media_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j9).stepThis().dispose();
                    cn7Var2.b.executeFast("DELETE FROM messages_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    zz6 mediaDataController = cn7Var2.getMediaDataController();
                    mediaDataController.getClass();
                    nm.h3(new xx6(mediaDataController, j9, (byte) 0));
                    zdd zddVar = new zdd();
                    zddVar.chats.addAll(ykdVar.chats);
                    zddVar.users.addAll(ykdVar.users);
                    zddVar.messages.addAll(ykdVar.messages);
                    g0c g0cVar = ykdVar.dialog;
                    g0cVar.id = j9;
                    try {
                        g0cVar.flags = 1;
                        g0cVar.notify_settings = null;
                        g0cVar.pinned = i != 0;
                        g0cVar.pinnedNum = i;
                        zddVar.dialogs.add(g0cVar);
                        cn7Var2.k1(zddVar, 0);
                        cn7Var2.Y1(j9, j8, new ArrayList(), null);
                        z3 = z2;
                        try {
                        } catch (Exception e4) {
                            e = e4;
                            cn7Var2 = cn7Var2;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        z = true;
                    }
                    try {
                        oj6 oj6Var = new oj6((Object) cn7Var2, j9, (Object) ykdVar, (byte) 20);
                        cn7Var2 = cn7Var2;
                        nm.h3(oj6Var);
                        if (z3) {
                            i2 = i11;
                            if (i2 == 1) {
                                cn7Var2.getMessagesController().E(j8, true);
                            } else {
                                cn7Var2.getMessagesController().C0(j8, false);
                            }
                        } else {
                            i2 = i11;
                        }
                        z = true;
                        if (i2 != 1) {
                            try {
                                wwe wweVar = cn7Var2.getMessagesController().m4;
                                wweVar.getClass();
                                nm.h3(new ar2((Object) wweVar, j8, z, (byte) 6));
                            } catch (Exception e6) {
                                e = e6;
                                sQLiteCursor = null;
                                try {
                                    cn7Var2.p(e, z);
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    ki7Var.run();
                                    return;
                                } catch (Throwable th5) {
                                    th = th5;
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    throw th;
                                }
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                        cn7Var2 = cn7Var2;
                        z = true;
                        sQLiteCursor = null;
                        cn7Var2.p(e, z);
                        if (sQLiteCursor != null) {
                        }
                        ki7Var.run();
                        return;
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    cn7Var2.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    ki7Var.run();
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                ki7Var.run();
                return;
            case 8:
                a();
                return;
            case 9:
                f1b f1bVar = (f1b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                String str2 = (String) this.f;
                int i12 = this.c;
                long j10 = this.b;
                f1bVar.run();
                v38.x(tL_starGiftUnique, fj6.a0(null, null, 2131749516, str2), null);
                String str3 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                nm.i3(new zw1(i12, 0, j10, str3, true), v38.b[0]);
                return;
            case 10:
                b();
                return;
            case 11:
                oha ohaVar = (oha) this.d;
                dc7 dc7Var = (dc7) this.e;
                TLRPC.Message message2 = (TLRPC.Message) this.f;
                long j11 = this.b;
                int i13 = this.c;
                int j1 = dc7Var.j1();
                dc7Var.k = message2;
                dc7Var.M1 = true;
                ex7 notificationCenter = ohaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(j1);
                Integer valueOf2 = Integer.valueOf(message2.id);
                Long valueOf3 = Long.valueOf(j11);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message2, valueOf3, 0L, 0, bool);
                ohaVar.getNotificationCenter().k(22, Integer.valueOf(j1), Integer.valueOf(message2.id), message2, Long.valueOf(j11), 0L, 0, bool);
                ohaVar.c0(i13);
                ohaVar.h0(i13, false);
                return;
            case 12:
                w61 w61Var = (w61) this.d;
                itc itcVar = (itc) this.e;
                int i14 = this.c;
                dz0[] dz0VarArr = (dz0[]) this.f;
                long j12 = this.b;
                w61Var.setLoading(true);
                g8e g8eVar = new g8e();
                g8eVar.subscription_id = itcVar.id;
                g8eVar.peer = new p8c();
                ConnectionsManager.getInstance(i14).sendRequest(g8eVar, new yh((Object) w61Var, (Object) dz0VarArr, i14, j12, (byte) 7));
                return;
            case 13:
                c();
                return;
            case 14:
                d();
                return;
            default:
                z zVar = (z) this.d;
                long j13 = this.b;
                int i15 = this.c;
                String str4 = (String) this.e;
                String str5 = (String) this.f;
                if (zVar.A) {
                    l2g.a.execute(new xy9(zVar, j13, (byte) 13));
                    return;
                }
                zVar.v = j13;
                int i16 = zVar.M;
                if (i16 != i15 && i16 > 0) {
                    zVar.c.m(j13, i16 / zVar.l);
                }
                if (!zVar.H.equals(str4)) {
                    zVar.c.i(j13, zVar.H.getBytes(StandardCharsets.UTF_8));
                }
                if (zVar.k != null && !zVar.k.equals(str5)) {
                    zVar.c.h(j13, zVar.k.getBytes(StandardCharsets.UTF_8));
                }
                zVar.I = true;
                zVar.c.l(j13, zVar.L);
                zVar.e();
                return;
        }
    }

    public /* synthetic */ v00(sr0 sr0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = sr0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public /* synthetic */ v00(oha ohaVar, dc7 dc7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 11;
        this.d = ohaVar;
        this.e = dc7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ v00(Context context, int i, d15 d15Var, long j, c45 c45Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = d15Var;
        this.b = j;
        this.f = c45Var;
    }

    public /* synthetic */ v00(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ v00(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ v00(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public /* synthetic */ v00(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
