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
import org.telegram.ui.ActionBar.e;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ s00(pd9 pd9Var, int i, TLObject tLObject, String str, long j) {
        this.a = (byte) 10;
        this.d = pd9Var;
        this.c = i;
        this.e = tLObject;
        this.f = str;
        this.b = j;
    }

    private final void a() {
        hg7 hg7Var = (hg7) this.d;
        int i = this.c;
        long j = this.b;
        a9c a9cVar = (a9c) this.e;
        String str = (String) this.f;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                hg7Var.b.beginTransaction();
                lgc g0 = hg7Var.g0(i, j);
                g0.voiceTranscriptionOpen = a9cVar.voiceTranscriptionOpen;
                g0.voiceTranscriptionRated = a9cVar.voiceTranscriptionRated;
                g0.voiceTranscriptionFinal = a9cVar.voiceTranscriptionFinal;
                g0.voiceTranscriptionForce = a9cVar.voiceTranscriptionForce;
                g0.voiceTranscriptionId = a9cVar.voiceTranscriptionId;
                g0.voiceTranscriptionExpanded = a9cVar.voiceTranscriptionExpanded;
                g0.voiceTranscription = str;
                g0.voiceTranscriptionLocal = a9cVar.voiceTranscriptionLocal;
                g0.voiceTranscriptionWords = a9cVar.voiceTranscriptionWords;
                int i2 = 0;
                while (i2 < 2) {
                    SQLiteDatabase sQLiteDatabase = hg7Var.b;
                    SQLitePreparedStatement executeFast = i2 == 0 ? sQLiteDatabase.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                    try {
                        executeFast.requery();
                        NativeByteBuffer c = d4i.c(g0);
                        if (c != null) {
                            executeFast.bindByteBuffer(1, c);
                        } else {
                            executeFast.bindNull(1);
                        }
                        executeFast.bindInteger(2, i);
                        executeFast.bindLong(3, j);
                        executeFast.step();
                        executeFast.dispose();
                        hg7Var.b.commitTransaction();
                        if (c != null) {
                            c.reuse();
                        }
                        i2++;
                    } catch (Exception e) {
                        e = e;
                        sQLitePreparedStatement = executeFast;
                        hg7Var.p(e, true);
                        SQLiteDatabase sQLiteDatabase2 = hg7Var.b;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        sQLitePreparedStatement = executeFast;
                        SQLiteDatabase sQLiteDatabase3 = hg7Var.b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteDatabase3.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                }
                SQLiteDatabase sQLiteDatabase4 = hg7Var.b;
                if (sQLiteDatabase4 != null) {
                    sQLiteDatabase4.commitTransaction();
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void b() {
        boolean z;
        boolean z2;
        pd9 pd9Var = (pd9) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        HashMap hashMap = pd9Var.p;
        HashMap hashMap2 = pd9Var.r;
        HashMap hashMap3 = pd9Var.q;
        xjf xjfVar = pd9Var.d;
        int i = pd9Var.a;
        ArrayList arrayList = pd9Var.e;
        if (this.c == pd9Var.D) {
            pd9Var.C = -1;
            boolean z3 = true;
            if (!(tLObject instanceof wqd)) {
                pd9Var.A = false;
                pd9Var.B = true;
                if (xjfVar != null) {
                    xjfVar.a(Boolean.valueOf(TextUtils.isEmpty(str)));
                    return;
                }
                return;
            }
            wqd wqdVar = (wqd) tLObject;
            rd7.w1(i).o4(wqdVar.users, false);
            rd7.w1(i).h4(wqdVar.chats, false);
            if (TextUtils.isEmpty(str)) {
                arrayList.clear();
                pd9Var.g = 0;
                pd9Var.x = 0;
                z = true;
            } else {
                z = false;
            }
            ArrayList<cwc> arrayList2 = wqdVar.gifts;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                cwc cwcVar = arrayList2.get(i2);
                i2++;
                boolean z4 = z3;
                cwc cwcVar2 = cwcVar;
                if (cwcVar2 instanceof kxc) {
                    kxc kxcVar = (kxc) cwcVar2;
                    if (bta.E1(i, kxcVar) || (pd9Var.y && ww7.p(kxcVar))) {
                        pd9Var.x++;
                    } else {
                        arrayList.add(kxcVar);
                    }
                }
                z3 = z4;
            }
            boolean z5 = z3;
            pd9Var.f = Math.max(arrayList.size(), wqdVar.count - pd9Var.x);
            if (TLObject.hasFlag(wqdVar.flags, 8)) {
                pd9Var.g = wqdVar.unlisted_count;
            }
            pd9Var.B = (arrayList.size() >= pd9Var.f || TextUtils.isEmpty(wqdVar.next_offset)) ? z5 : false;
            pd9Var.t = wqdVar.next_offset;
            pd9Var.A = false;
            ArrayList<ewc> arrayList3 = wqdVar.attributes;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                z2 = z;
            } else {
                ArrayList<ewc> arrayList4 = wqdVar.attributes;
                long j = wqdVar.attributes_hash;
                HashMap l = pd9.l(i);
                z2 = z;
                long j2 = this.b;
                l.put(Long.valueOf(j2), new nd9(arrayList4, j));
                hg7 c0 = hg7.c0(i);
                c0.a.b(new j50((Object) arrayList4, (Object) c0, j2, j, (byte) 13));
                pd9Var.z();
            }
            if (!wqdVar.counters.isEmpty() || TextUtils.isEmpty(str)) {
                hashMap3.clear();
                hashMap2.clear();
                hashMap.clear();
                ArrayList<fwc> arrayList5 = wqdVar.counters;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    fwc fwcVar = arrayList5.get(i3);
                    i3++;
                    fwc fwcVar2 = fwcVar;
                    gwc gwcVar = fwcVar2.attribute;
                    if (gwcVar instanceof hwc) {
                        hashMap3.put(Integer.valueOf(((hwc) gwcVar).backdrop_id), Integer.valueOf(fwcVar2.count));
                    } else if (gwcVar instanceof jwc) {
                        hashMap2.put(Long.valueOf(gwcVar.document_id), Integer.valueOf(fwcVar2.count));
                    } else if (gwcVar instanceof iwc) {
                        hashMap.put(Long.valueOf(gwcVar.document_id), Integer.valueOf(fwcVar2.count));
                    }
                }
            }
            if (xjfVar != null) {
                xjfVar.a(Boolean.valueOf(z2));
            }
        }
    }

    private final void c() {
        u6a u6aVar = (u6a) this.d;
        n57 n57Var = (n57) this.e;
        a9c a9cVar = (a9c) this.f;
        int j1 = n57Var.j1();
        n57Var.k = a9cVar;
        n57Var.M1 = true;
        jq7 notificationCenter = u6aVar.getNotificationCenter();
        Integer valueOf = Integer.valueOf(j1);
        Integer valueOf2 = Integer.valueOf(a9cVar.id);
        long j = this.b;
        Long valueOf3 = Long.valueOf(j);
        Boolean bool = Boolean.FALSE;
        notificationCenter.k(jq7.J, valueOf, valueOf2, a9cVar, valueOf3, 0L, 0, bool);
        u6aVar.getNotificationCenter().k(jq7.K, Integer.valueOf(j1), Integer.valueOf(a9cVar.id), a9cVar, Long.valueOf(j), 0L, 0, bool);
        int i = this.c;
        u6aVar.c0(i);
        u6aVar.h0(i, false);
    }

    private final void d() {
        i0d i0dVar;
        o3b o3bVar = (o3b) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = o3bVar.a;
        HashSet hashSet = o3bVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            ntd ntdVar = (ntd) tLObject;
            rd7.w1(i).o4(ntdVar.users, false);
            rd7.w1(i).h4(ntdVar.chats, false);
            for (int i3 = 0; i3 < ntdVar.stories.size(); i3++) {
                if (ntdVar.stories.get(i3).id == i2) {
                    i0dVar = ntdVar.stories.get(i3);
                    break;
                }
            }
        }
        i0dVar = null;
        o3bVar.W.remove(str);
        long j = this.b;
        if (i0dVar != null) {
            i0dVar.dialogId = j;
            q7d q7dVar = new q7d();
            q7dVar.peer = rd7.w1(i).C1(j);
            q7dVar.story = i0dVar;
            o3bVar.b0(q7dVar);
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
        o3bVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void e() {
        gre greVar = (gre) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        xj6 xj6Var = greVar.l;
        xj6 xj6Var2 = greVar.k;
        xj6 xj6Var3 = greVar.j;
        if (this.c == greVar.c) {
            long j = this.b;
            xj6Var3.k(j, arrayList);
            xj6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) xj6Var.f(j);
            xj6Var.l(j);
            if (j == greVar.d) {
                yy6 yy6Var = greVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) xj6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) xj6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        yy6Var.s0(arrayList5);
                        ly6 ly6Var = (ly6) yy6Var.b;
                        if (pth.D(j)) {
                            w8d w8dVar = (w8d) greVar.h.f(j);
                            ly6Var.a.setQueueTitle(w8dVar != null ? wu2.m(0, w8dVar.first_name, w8dVar.last_name) : "DELETED USER");
                        } else {
                            jlb jlbVar = (jlb) greVar.i.f(-j);
                            ly6Var.a.setQueueTitle(jlbVar != null ? jlbVar.title : "DELETED CHAT");
                        }
                        n57 n57Var = (n57) arrayList4.get(0);
                        yu6 yu6Var = new yu6();
                        yu6Var.i((long) (n57Var.P0() * 1000.0d));
                        yu6Var.j("android.media.metadata.ARTIST", n57Var.B1(true));
                        yu6Var.j("android.media.metadata.TITLE", n57Var.D1(true));
                        yy6Var.p0(new MediaMetadataCompat(yu6Var.a));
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

    /* JADX WARN: Removed duplicated region for block: B:140:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x047a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        SQLiteCursor sQLiteCursor;
        int i;
        SQLiteCursor queryFinalized;
        boolean z2;
        SQLitePreparedStatement executeFast;
        boolean z3;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        switch (this.a) {
            case 0:
                new h4a((Context) this.d, this.c, ((tw4) this.e).d, null, this.b, (oz4) this.f, false, false).show();
                return;
            case 1:
                hr0 hr0Var = (hr0) this.d;
                long[] jArr = (long[]) this.e;
                long j = this.b;
                int i2 = this.c;
                Runnable runnable = (Runnable) this.f;
                for (long j2 : jArr) {
                    hg7 messagesStorage = hr0Var.getMessagesStorage();
                    messagesStorage.getClass();
                    messagesStorage.L(new xe7(messagesStorage, i2, j, j2, (byte) 4));
                }
                pm.h3(runnable);
                return;
            case 2:
                nu0 nu0Var = (nu0) this.d;
                mu0 mu0Var = (mu0) this.e;
                int i3 = this.c;
                TLObject tLObject = (TLObject) this.f;
                long j3 = this.b;
                int i4 = nu0Var.a;
                boolean[] zArr = mu0Var.d;
                boolean[] zArr2 = mu0Var.b;
                ArrayList[] arrayListArr = mu0Var.a;
                zArr[i3] = false;
                if (tLObject instanceof yrd) {
                    yrd yrdVar = (yrd) tLObject;
                    rd7.w1(i4).o4(yrdVar.users, false);
                    rd7.w1(i4).h4(yrdVar.chats, false);
                    arrayListArr[i3].addAll(yrdVar.history);
                    zArr2[i3] = !arrayListArr[i3].isEmpty() || zArr2[i3];
                    boolean[] zArr3 = mu0Var.e;
                    boolean z4 = (yrdVar.flags & 1) == 0;
                    zArr3[i3] = z4;
                    mu0Var.c[i3] = z4 ? null : yrdVar.next_offset;
                    jq7.f(i4).k(jq7.J3, Long.valueOf(j3));
                    return;
                }
                return;
            case 3:
                nb2 nb2Var = (nb2) this.d;
                w8d w8dVar = (w8d) this.e;
                int i5 = this.c;
                jlb jlbVar = (jlb) this.f;
                long j4 = this.b;
                md0[] md0VarArr = nb2Var.t7;
                if (w8dVar != null) {
                    md0VarArr[i5].p(w8dVar);
                    nb2Var.s7[i5].S(w8dVar, nb2Var.t7[i5], null);
                    return;
                } else if (jlbVar == null) {
                    md0VarArr[i5].j(j4, "", "", null);
                    return;
                } else {
                    md0VarArr[i5].o(jlbVar);
                    nb2Var.s7[i5].S(jlbVar, nb2Var.t7[i5], null);
                    return;
                }
            case 4:
                xjf xjfVar = (xjf) this.d;
                int i6 = this.c;
                long j5 = this.b;
                e eVar = (e) this.e;
                jw7 jw7Var = (jw7) this.f;
                xjfVar.a(Boolean.TRUE);
                d41.Y().Q(R.raw.contact_check, 36, md6.M0(2131749167, null)).j();
                u45.a(i6, j5, System.currentTimeMillis() + 180000, 0, new lo2(xjfVar, eVar, i6, jw7Var));
                return;
            case 5:
                ut6 ut6Var = (ut6) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                int i7 = this.c;
                xjf xjfVar2 = (xjf) this.f;
                long j6 = this.b;
                if (tLObject2 instanceof dld) {
                    ut6Var.u1(i7, (dld) tLObject2, new xo0(xjfVar2, (byte) 4));
                    return;
                } else {
                    ut6Var.C1(i7, null, false, (int) (System.currentTimeMillis() / 1000), j6, new xo0(xjfVar2, (byte) 5));
                    return;
                }
            case 6:
                hg7 hg7Var = (hg7) this.d;
                long j7 = this.b;
                int i8 = this.c;
                ytd ytdVar = (ytd) this.e;
                u77 u77Var = (u77) this.f;
                long j8 = -j7;
                try {
                    try {
                        i = 0;
                        queryFinalized = hg7Var.b.queryFinalized("SELECT pinned FROM dialogs WHERE did = " + j8, new Object[0]);
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor = null;
                    }
                } catch (Exception e) {
                    e = e;
                    z = true;
                }
                try {
                    if (queryFinalized.next()) {
                        i = queryFinalized.intValue(0);
                        z2 = false;
                    } else {
                        z2 = i8 != 0;
                    }
                    queryFinalized.dispose();
                    hg7Var.b.executeFast("DELETE FROM chat_pinned_count WHERE uid = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM bot_keyboard WHERE uid = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("UPDATE media_counts_v2 SET old = 1 WHERE uid = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM messages_holes WHERE uid = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM media_holes_v2 WHERE uid = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM topics WHERE did = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM media_topics WHERE uid = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM media_holes_topics WHERE uid = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j8).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM messages_holes_topics WHERE uid = " + j8).stepThis().dispose();
                    ut6 mediaDataController = hg7Var.getMediaDataController();
                    mediaDataController.getClass();
                    pm.h3(new ur6(mediaDataController, j8, (byte) 0));
                    lmd lmdVar = new lmd();
                    lmdVar.chats.addAll(ytdVar.chats);
                    lmdVar.users.addAll(ytdVar.users);
                    lmdVar.messages.addAll(ytdVar.messages);
                    krb krbVar = ytdVar.dialog;
                    krbVar.id = j8;
                    z = true;
                    try {
                        krbVar.flags = 1;
                        krbVar.notify_settings = null;
                        krbVar.pinned = i != 0;
                        krbVar.pinnedNum = i;
                        lmdVar.dialogs.add(krbVar);
                        hg7Var.k1(lmdVar, 0);
                        hg7Var.Y1(j8, j7, new ArrayList(), null);
                        try {
                            vd6 vd6Var = new vd6((Object) hg7Var, j8, (Object) ytdVar, (byte) 19);
                            hg7Var = hg7Var;
                            pm.h3(vd6Var);
                            if (z2) {
                                if (i8 == 1) {
                                    hg7Var.getMessagesController().E(j7, true);
                                } else {
                                    hg7Var.getMessagesController().C0(j7, false);
                                }
                            }
                            if (i8 != 1) {
                                t5f t5fVar = hg7Var.getMessagesController().m4;
                                t5fVar.getClass();
                                try {
                                    pm.h3(new po2((Object) t5fVar, j7, z, (byte) 6));
                                } catch (Exception e2) {
                                    e = e2;
                                    z = true;
                                    sQLiteCursor = null;
                                    try {
                                        hg7Var.p(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        u77Var.run();
                                        return;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        throw th;
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            hg7Var = hg7Var;
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                } catch (Exception e5) {
                    e = e5;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    hg7Var.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    u77Var.run();
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                u77Var.run();
                return;
            case 7:
                hg7 hg7Var2 = (hg7) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                int i9 = this.c;
                long j9 = this.b;
                xj6 xj6Var = hg7Var2.N;
                try {
                    try {
                        hg7Var2.b.beginTransaction();
                        executeFast = hg7Var2.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Exception e6) {
                    e = e6;
                }
                try {
                    if (arrayList != null) {
                        int size = arrayList.size();
                        z3 = false;
                        for (int i10 = 0; i10 < size; i10++) {
                            wvb wvbVar = (wvb) arrayList.get(i10);
                            long n = pth.n(wvbVar.peer);
                            executeFast.requery();
                            executeFast.bindInteger(1, wvbVar.folder_id);
                            if (wvbVar.folder_id == 1) {
                                z3 = true;
                            }
                            executeFast.bindInteger(2, 0);
                            executeFast.bindLong(3, n);
                            executeFast.step();
                            xj6Var.l(n);
                        }
                    } else if (arrayList2 != null) {
                        int size2 = arrayList2.size();
                        z3 = false;
                        for (int i11 = 0; i11 < size2; i11++) {
                            c0c c0cVar = (c0c) arrayList2.get(i11);
                            long m = pth.m(c0cVar.peer);
                            executeFast.requery();
                            executeFast.bindInteger(1, c0cVar.folder_id);
                            if (c0cVar.folder_id == 1) {
                                z3 = true;
                            }
                            executeFast.bindInteger(2, 0);
                            executeFast.bindLong(3, m);
                            executeFast.step();
                            xj6Var.l(m);
                        }
                    } else {
                        executeFast.requery();
                        executeFast.bindInteger(1, i9);
                        boolean z5 = i9 == 1;
                        executeFast.bindInteger(2, 0);
                        executeFast.bindLong(3, j9);
                        executeFast.step();
                        z3 = z5;
                    }
                    executeFast.dispose();
                    hg7Var2.b.commitTransaction();
                    if (!z3) {
                        hg7Var2.m(1);
                    }
                    hg7Var2.z1(false);
                    SQLiteDatabase sQLiteDatabase = hg7Var2.b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.commitTransaction();
                        return;
                    }
                    return;
                } catch (Exception e7) {
                    e = e7;
                    sQLitePreparedStatement = executeFast;
                    hg7Var2.p(e, true);
                    SQLiteDatabase sQLiteDatabase2 = hg7Var2.b;
                    if (sQLiteDatabase2 != null) {
                        sQLiteDatabase2.commitTransaction();
                    }
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                        return;
                    }
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast;
                    SQLiteDatabase sQLiteDatabase3 = hg7Var2.b;
                    if (sQLiteDatabase3 != null) {
                        sQLiteDatabase3.commitTransaction();
                    }
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 8:
                a();
                return;
            case 9:
                opa opaVar = (opa) this.d;
                kxc kxcVar = (kxc) this.e;
                String str = (String) this.f;
                int i12 = this.c;
                long j10 = this.b;
                opaVar.run();
                ww7.x(kxcVar, md6.a0(null, null, 2131749516, str), null);
                String str2 = kxcVar.slug;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                pm.i3(new kv1(i12, 0, j10, str2, true), ww7.b[0]);
                return;
            case 10:
                b();
                return;
            case 11:
                c();
                return;
            case 12:
                e61 e61Var = (e61) this.d;
                iyc iycVar = (iyc) this.e;
                int i13 = this.c;
                ny0[] ny0VarArr = (ny0[]) this.f;
                long j11 = this.b;
                e61Var.setLoading(true);
                phe pheVar = new phe();
                pheVar.subscription_id = iycVar.id;
                pheVar.peer = new a3c();
                ConnectionsManager.getInstance(i13).sendRequest(pheVar, new bi((Object) e61Var, (Object) ny0VarArr, i13, j11, (byte) 7));
                return;
            case 13:
                d();
                return;
            case 14:
                e();
                return;
            default:
                z zVar = (z) this.d;
                long j12 = this.b;
                int i14 = this.c;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                if (zVar.A) {
                    x9g.a.execute(new po9(zVar, j12, (byte) 13));
                    return;
                }
                zVar.v = j12;
                int i15 = zVar.M;
                if (i15 != i14 && i15 > 0) {
                    zVar.c.m(j12, i15 / zVar.l);
                }
                if (!zVar.H.equals(str3)) {
                    zVar.c.i(j12, zVar.H.getBytes(StandardCharsets.UTF_8));
                }
                if (zVar.k != null && !zVar.k.equals(str4)) {
                    zVar.c.h(j12, zVar.k.getBytes(StandardCharsets.UTF_8));
                }
                zVar.I = true;
                zVar.c.l(j12, zVar.L);
                zVar.e();
                return;
        }
    }

    public /* synthetic */ s00(hr0 hr0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = hr0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public /* synthetic */ s00(u6a u6aVar, n57 n57Var, a9c a9cVar, long j, int i) {
        this.a = (byte) 11;
        this.d = u6aVar;
        this.e = n57Var;
        this.f = a9cVar;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ s00(Context context, int i, tw4 tw4Var, long j, oz4 oz4Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = tw4Var;
        this.b = j;
        this.f = oz4Var;
    }

    public /* synthetic */ s00(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ s00(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ s00(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public /* synthetic */ s00(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
