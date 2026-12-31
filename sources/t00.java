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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class t00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ t00(kh9 kh9Var, int i, TLObject tLObject, String str, long j) {
        this.a = (byte) 10;
        this.d = kh9Var;
        this.c = i;
        this.e = tLObject;
        this.f = str;
        this.b = j;
    }

    private final void a() {
        wi7 wi7Var = (wi7) this.d;
        int i = this.c;
        long j = this.b;
        fac facVar = (fac) this.e;
        String str = (String) this.f;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                wi7Var.b.beginTransaction();
                thc g0 = wi7Var.g0(i, j);
                g0.voiceTranscriptionOpen = facVar.voiceTranscriptionOpen;
                g0.voiceTranscriptionRated = facVar.voiceTranscriptionRated;
                g0.voiceTranscriptionFinal = facVar.voiceTranscriptionFinal;
                g0.voiceTranscriptionForce = facVar.voiceTranscriptionForce;
                g0.voiceTranscriptionId = facVar.voiceTranscriptionId;
                g0.voiceTranscriptionExpanded = facVar.voiceTranscriptionExpanded;
                g0.voiceTranscription = str;
                g0.voiceTranscriptionLocal = facVar.voiceTranscriptionLocal;
                g0.voiceTranscriptionWords = facVar.voiceTranscriptionWords;
                int i2 = 0;
                while (i2 < 2) {
                    SQLiteDatabase sQLiteDatabase = wi7Var.b;
                    SQLitePreparedStatement executeFast = i2 == 0 ? sQLiteDatabase.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                    try {
                        executeFast.requery();
                        NativeByteBuffer c = a77.c(g0);
                        if (c != null) {
                            executeFast.bindByteBuffer(1, c);
                        } else {
                            executeFast.bindNull(1);
                        }
                        executeFast.bindInteger(2, i);
                        executeFast.bindLong(3, j);
                        executeFast.step();
                        executeFast.dispose();
                        wi7Var.b.commitTransaction();
                        if (c != null) {
                            c.reuse();
                        }
                        i2++;
                    } catch (Exception e) {
                        e = e;
                        sQLitePreparedStatement = executeFast;
                        wi7Var.p(e, true);
                        SQLiteDatabase sQLiteDatabase2 = wi7Var.b;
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
                        SQLiteDatabase sQLiteDatabase3 = wi7Var.b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteDatabase3.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                }
                SQLiteDatabase sQLiteDatabase4 = wi7Var.b;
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
        kh9 kh9Var = (kh9) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        HashMap hashMap = kh9Var.p;
        HashMap hashMap2 = kh9Var.r;
        HashMap hashMap3 = kh9Var.q;
        yjf yjfVar = kh9Var.d;
        int i = kh9Var.a;
        ArrayList arrayList = kh9Var.e;
        if (this.c == kh9Var.D) {
            kh9Var.C = -1;
            boolean z3 = true;
            if (!(tLObject instanceof rqd)) {
                kh9Var.A = false;
                kh9Var.B = true;
                if (yjfVar != null) {
                    yjfVar.a(Boolean.valueOf(TextUtils.isEmpty(str)));
                    return;
                }
                return;
            }
            rqd rqdVar = (rqd) tLObject;
            gg7.w1(i).o4(rqdVar.users, false);
            gg7.w1(i).h4(rqdVar.chats, false);
            if (TextUtils.isEmpty(str)) {
                arrayList.clear();
                kh9Var.g = 0;
                kh9Var.x = 0;
                z = true;
            } else {
                z = false;
            }
            ArrayList<fwc> arrayList2 = rqdVar.gifts;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                fwc fwcVar = arrayList2.get(i2);
                i2++;
                boolean z4 = z3;
                fwc fwcVar2 = fwcVar;
                if (fwcVar2 instanceof nxc) {
                    nxc nxcVar = (nxc) fwcVar2;
                    if (zxa.E1(i, nxcVar) || (kh9Var.y && mz7.p(nxcVar))) {
                        kh9Var.x++;
                    } else {
                        arrayList.add(nxcVar);
                    }
                }
                z3 = z4;
            }
            boolean z5 = z3;
            kh9Var.f = Math.max(arrayList.size(), rqdVar.count - kh9Var.x);
            if (TLObject.hasFlag(rqdVar.flags, 8)) {
                kh9Var.g = rqdVar.unlisted_count;
            }
            kh9Var.B = (arrayList.size() >= kh9Var.f || TextUtils.isEmpty(rqdVar.next_offset)) ? z5 : false;
            kh9Var.t = rqdVar.next_offset;
            kh9Var.A = false;
            ArrayList<hwc> arrayList3 = rqdVar.attributes;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                z2 = z;
            } else {
                ArrayList<hwc> arrayList4 = rqdVar.attributes;
                long j = rqdVar.attributes_hash;
                HashMap l = kh9.l(i);
                z2 = z;
                long j2 = this.b;
                l.put(Long.valueOf(j2), new ih9(arrayList4, j));
                wi7 c0 = wi7.c0(i);
                c0.a.b(new k50((Object) arrayList4, (Object) c0, j2, j, (byte) 13));
                kh9Var.z();
            }
            if (!rqdVar.counters.isEmpty() || TextUtils.isEmpty(str)) {
                hashMap3.clear();
                hashMap2.clear();
                hashMap.clear();
                ArrayList<iwc> arrayList5 = rqdVar.counters;
                int size2 = arrayList5.size();
                int i3 = 0;
                while (i3 < size2) {
                    iwc iwcVar = arrayList5.get(i3);
                    i3++;
                    iwc iwcVar2 = iwcVar;
                    jwc jwcVar = iwcVar2.attribute;
                    if (jwcVar instanceof kwc) {
                        hashMap3.put(Integer.valueOf(jwcVar.backdrop_id), Integer.valueOf(iwcVar2.count));
                    } else if (jwcVar instanceof mwc) {
                        hashMap2.put(Long.valueOf(jwcVar.document_id), Integer.valueOf(iwcVar2.count));
                    } else if (jwcVar instanceof lwc) {
                        hashMap.put(Long.valueOf(jwcVar.document_id), Integer.valueOf(iwcVar2.count));
                    }
                }
            }
            if (yjfVar != null) {
                yjfVar.a(Boolean.valueOf(z2));
            }
        }
    }

    private final void c() {
        hba hbaVar = (hba) this.d;
        z77 z77Var = (z77) this.e;
        fac facVar = (fac) this.f;
        int j1 = z77Var.j1();
        z77Var.k = facVar;
        z77Var.M1 = true;
        ws7 notificationCenter = hbaVar.getNotificationCenter();
        Integer valueOf = Integer.valueOf(j1);
        Integer valueOf2 = Integer.valueOf(facVar.id);
        long j = this.b;
        Long valueOf3 = Long.valueOf(j);
        Boolean bool = Boolean.FALSE;
        notificationCenter.k(ws7.J, valueOf, valueOf2, facVar, valueOf3, 0L, 0, bool);
        hbaVar.getNotificationCenter().k(ws7.K, Integer.valueOf(j1), Integer.valueOf(facVar.id), facVar, Long.valueOf(j), 0L, 0, bool);
        int i = this.c;
        hbaVar.c0(i);
        hbaVar.h0(i, false);
    }

    private final void d() {
        e0d e0dVar;
        t8b t8bVar = (t8b) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = t8bVar.a;
        HashSet hashSet = t8bVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            itd itdVar = (itd) tLObject;
            gg7.w1(i).o4(itdVar.users, false);
            gg7.w1(i).h4(itdVar.chats, false);
            for (int i3 = 0; i3 < itdVar.stories.size(); i3++) {
                if (itdVar.stories.get(i3).id == i2) {
                    e0dVar = itdVar.stories.get(i3);
                    break;
                }
            }
        }
        e0dVar = null;
        t8bVar.W.remove(str);
        long j = this.b;
        if (e0dVar != null) {
            e0dVar.dialogId = j;
            m7d m7dVar = new m7d();
            m7dVar.peer = gg7.w1(i).C1(j);
            m7dVar.story = e0dVar;
            t8bVar.b0(m7dVar);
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
        t8bVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void e() {
        bre breVar = (bre) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        bm6 bm6Var = breVar.l;
        bm6 bm6Var2 = breVar.k;
        bm6 bm6Var3 = breVar.j;
        if (this.c == breVar.c) {
            long j = this.b;
            bm6Var3.k(j, arrayList);
            bm6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) bm6Var.f(j);
            bm6Var.l(j);
            if (j == breVar.d) {
                f17 f17Var = breVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) bm6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) bm6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        f17Var.s0(arrayList5);
                        s07 s07Var = (s07) f17Var.b;
                        if (nth.D(j)) {
                            s8d s8dVar = (s8d) breVar.h.f(j);
                            s07Var.a.setQueueTitle(s8dVar != null ? uv2.m(0, s8dVar.first_name, s8dVar.last_name) : "DELETED USER");
                        } else {
                            iqb iqbVar = (iqb) breVar.i.f(-j);
                            s07Var.a.setQueueTitle(iqbVar != null ? iqbVar.title : "DELETED CHAT");
                        }
                        z77 z77Var = (z77) arrayList4.get(0);
                        gx6 gx6Var = new gx6();
                        gx6Var.i((long) (z77Var.P0() * 1000.0d));
                        gx6Var.j("android.media.metadata.ARTIST", z77Var.B1(true));
                        gx6Var.j("android.media.metadata.TITLE", z77Var.D1(true));
                        f17Var.q0(new MediaMetadataCompat(gx6Var.a));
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
                new t8a((Context) this.d, this.c, ((ny4) this.e).d, null, this.b, (k15) this.f, false, false).show();
                return;
            case 1:
                kr0 kr0Var = (kr0) this.d;
                long[] jArr = (long[]) this.e;
                long j = this.b;
                int i2 = this.c;
                Runnable runnable = (Runnable) this.f;
                for (long j2 : jArr) {
                    wi7 messagesStorage = kr0Var.getMessagesStorage();
                    messagesStorage.getClass();
                    messagesStorage.L(new mh7(messagesStorage, i2, j, j2, (byte) 4));
                }
                pm.h3(runnable);
                return;
            case 2:
                qu0 qu0Var = (qu0) this.d;
                pu0 pu0Var = (pu0) this.e;
                int i3 = this.c;
                TLObject tLObject = (TLObject) this.f;
                long j3 = this.b;
                int i4 = qu0Var.a;
                boolean[] zArr = pu0Var.d;
                boolean[] zArr2 = pu0Var.b;
                ArrayList[] arrayListArr = pu0Var.a;
                zArr[i3] = false;
                if (tLObject instanceof trd) {
                    trd trdVar = (trd) tLObject;
                    gg7.w1(i4).o4(trdVar.users, false);
                    gg7.w1(i4).h4(trdVar.chats, false);
                    arrayListArr[i3].addAll(trdVar.history);
                    zArr2[i3] = !arrayListArr[i3].isEmpty() || zArr2[i3];
                    boolean[] zArr3 = pu0Var.e;
                    boolean z4 = (trdVar.flags & 1) == 0;
                    zArr3[i3] = z4;
                    pu0Var.c[i3] = z4 ? null : trdVar.next_offset;
                    ws7.f(i4).k(ws7.J3, Long.valueOf(j3));
                    return;
                }
                return;
            case 3:
                hc2 hc2Var = (hc2) this.d;
                s8d s8dVar = (s8d) this.e;
                int i5 = this.c;
                iqb iqbVar = (iqb) this.f;
                long j4 = this.b;
                nd0[] nd0VarArr = hc2Var.t7;
                if (s8dVar != null) {
                    nd0VarArr[i5].p(s8dVar);
                    hc2Var.s7[i5].S(s8dVar, hc2Var.t7[i5], null);
                    return;
                } else if (iqbVar == null) {
                    nd0VarArr[i5].j(j4, "", "", null);
                    return;
                } else {
                    nd0VarArr[i5].o(iqbVar);
                    hc2Var.s7[i5].S(iqbVar, hc2Var.t7[i5], null);
                    return;
                }
            case 4:
                yjf yjfVar = (yjf) this.d;
                int i6 = this.c;
                long j5 = this.b;
                e eVar = (e) this.e;
                az7 az7Var = (az7) this.f;
                yjfVar.a(Boolean.TRUE);
                j41.Y().Q(R.raw.contact_check, 36, rf6.M0(2131749167, null)).j();
                q65.a(i6, j5, System.currentTimeMillis() + 180000, 0, new hp2(yjfVar, eVar, i6, az7Var));
                return;
            case 5:
                cw6 cw6Var = (cw6) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                int i7 = this.c;
                yjf yjfVar2 = (yjf) this.f;
                long j6 = this.b;
                if (tLObject2 instanceof zkd) {
                    cw6Var.u1(i7, (zkd) tLObject2, new ap0(yjfVar2, (byte) 4));
                    return;
                } else {
                    cw6Var.C1(i7, null, false, (int) (System.currentTimeMillis() / 1000), j6, new ap0(yjfVar2, (byte) 5));
                    return;
                }
            case 6:
                wi7 wi7Var = (wi7) this.d;
                long j7 = this.b;
                int i8 = this.c;
                ttd ttdVar = (ttd) this.e;
                ce7 ce7Var = (ce7) this.f;
                long j8 = -j7;
                try {
                    try {
                        i = 0;
                        queryFinalized = wi7Var.b.queryFinalized("SELECT pinned FROM dialogs WHERE did = " + j8, new Object[0]);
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
                    wi7Var.b.executeFast("DELETE FROM chat_pinned_count WHERE uid = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM bot_keyboard WHERE uid = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("UPDATE media_counts_v2 SET old = 1 WHERE uid = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM messages_holes WHERE uid = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM media_holes_v2 WHERE uid = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM topics WHERE did = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM media_topics WHERE uid = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM media_holes_topics WHERE uid = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j8).stepThis().dispose();
                    wi7Var.b.executeFast("DELETE FROM messages_holes_topics WHERE uid = " + j8).stepThis().dispose();
                    cw6 mediaDataController = wi7Var.getMediaDataController();
                    mediaDataController.getClass();
                    pm.h3(new cu6(mediaDataController, j8, (byte) 0));
                    gmd gmdVar = new gmd();
                    gmdVar.chats.addAll(ttdVar.chats);
                    gmdVar.users.addAll(ttdVar.users);
                    gmdVar.messages.addAll(ttdVar.messages);
                    qub qubVar = ttdVar.dialog;
                    qubVar.id = j8;
                    z = true;
                    try {
                        qubVar.flags = 1;
                        qubVar.notify_settings = null;
                        qubVar.pinned = i != 0;
                        qubVar.pinnedNum = i;
                        gmdVar.dialogs.add(qubVar);
                        wi7Var.k1(gmdVar, 0);
                        wi7Var.Y1(j8, j7, new ArrayList(), null);
                        try {
                            ag6 ag6Var = new ag6((Object) wi7Var, j8, (Object) ttdVar, (byte) 19);
                            wi7Var = wi7Var;
                            pm.h3(ag6Var);
                            if (z2) {
                                if (i8 == 1) {
                                    wi7Var.getMessagesController().E(j7, true);
                                } else {
                                    wi7Var.getMessagesController().C0(j7, false);
                                }
                            }
                            if (i8 != 1) {
                                r5f r5fVar = wi7Var.getMessagesController().m4;
                                r5fVar.getClass();
                                try {
                                    pm.h3(new lp2((Object) r5fVar, j7, z, (byte) 6));
                                } catch (Exception e2) {
                                    e = e2;
                                    z = true;
                                    sQLiteCursor = null;
                                    try {
                                        wi7Var.p(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        ce7Var.run();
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
                            wi7Var = wi7Var;
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                } catch (Exception e5) {
                    e = e5;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    wi7Var.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    ce7Var.run();
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                ce7Var.run();
                return;
            case 7:
                wi7 wi7Var2 = (wi7) this.d;
                ArrayList arrayList = (ArrayList) this.e;
                ArrayList arrayList2 = (ArrayList) this.f;
                int i9 = this.c;
                long j9 = this.b;
                bm6 bm6Var = wi7Var2.N;
                try {
                    try {
                        wi7Var2.b.beginTransaction();
                        executeFast = wi7Var2.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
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
                            eyb eybVar = (eyb) arrayList.get(i10);
                            long n = nth.n(eybVar.peer);
                            executeFast.requery();
                            executeFast.bindInteger(1, eybVar.folder_id);
                            if (eybVar.folder_id == 1) {
                                z3 = true;
                            }
                            executeFast.bindInteger(2, 0);
                            executeFast.bindLong(3, n);
                            executeFast.step();
                            bm6Var.l(n);
                        }
                    } else if (arrayList2 != null) {
                        int size2 = arrayList2.size();
                        z3 = false;
                        for (int i11 = 0; i11 < size2; i11++) {
                            w1c w1cVar = (w1c) arrayList2.get(i11);
                            long m = nth.m(w1cVar.peer);
                            executeFast.requery();
                            executeFast.bindInteger(1, w1cVar.folder_id);
                            if (w1cVar.folder_id == 1) {
                                z3 = true;
                            }
                            executeFast.bindInteger(2, 0);
                            executeFast.bindLong(3, m);
                            executeFast.step();
                            bm6Var.l(m);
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
                    wi7Var2.b.commitTransaction();
                    if (!z3) {
                        wi7Var2.m(1);
                    }
                    wi7Var2.z1(false);
                    SQLiteDatabase sQLiteDatabase = wi7Var2.b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.commitTransaction();
                        return;
                    }
                    return;
                } catch (Exception e7) {
                    e = e7;
                    sQLitePreparedStatement = executeFast;
                    wi7Var2.p(e, true);
                    SQLiteDatabase sQLiteDatabase2 = wi7Var2.b;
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
                    SQLiteDatabase sQLiteDatabase3 = wi7Var2.b;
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
                rua ruaVar = (rua) this.d;
                nxc nxcVar = (nxc) this.e;
                String str = (String) this.f;
                int i12 = this.c;
                long j10 = this.b;
                ruaVar.run();
                mz7.x(nxcVar, rf6.a0(null, null, 2131749516, str), null);
                String str2 = nxcVar.slug;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                pm.i3(new xv1(i12, 0, j10, str2, true), mz7.b[0]);
                return;
            case 10:
                b();
                return;
            case 11:
                c();
                return;
            case 12:
                k61 k61Var = (k61) this.d;
                fyc fycVar = (fyc) this.e;
                int i13 = this.c;
                sy0[] sy0VarArr = (sy0[]) this.f;
                long j11 = this.b;
                k61Var.setLoading(true);
                hhe hheVar = new hhe();
                hheVar.subscription_id = fycVar.id;
                hheVar.peer = new q4c();
                ConnectionsManager.getInstance(i13).sendRequest(hheVar, new ai((Object) k61Var, (Object) sy0VarArr, i13, j11, (byte) 7));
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
                    cag.a.execute(new ys9(zVar, j12, (byte) 13));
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

    public /* synthetic */ t00(kr0 kr0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = kr0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public /* synthetic */ t00(hba hbaVar, z77 z77Var, fac facVar, long j, int i) {
        this.a = (byte) 11;
        this.d = hbaVar;
        this.e = z77Var;
        this.f = facVar;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ t00(Context context, int i, ny4 ny4Var, long j, k15 k15Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = ny4Var;
        this.b = j;
        this.f = k15Var;
    }

    public /* synthetic */ t00(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ t00(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ t00(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public /* synthetic */ t00(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
