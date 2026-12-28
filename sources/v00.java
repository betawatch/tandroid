// default package

import android.content.Context;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class v00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ v00(vfa vfaVar, xa7 xa7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 10;
        this.d = vfaVar;
        this.e = xa7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        xl7 xl7Var = (xl7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        xo6 xo6Var = xl7Var.N;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                xl7Var.b.beginTransaction();
                executeFast = xl7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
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
                    q0c q0cVar = (q0c) arrayList.get(i2);
                    long n = fj3.n(q0cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, q0cVar.folder_id);
                    if (q0cVar.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    xo6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    b4c b4cVar = (b4c) arrayList2.get(i3);
                    long m = fj3.m(b4cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, b4cVar.folder_id);
                    if (b4cVar.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    xo6Var.l(m);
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
            xl7Var.b.commitTransaction();
            if (!z) {
                xl7Var.m(1);
            }
            xl7Var.y1(false);
            SQLiteDatabase sQLiteDatabase = xl7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            xl7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = xl7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = xl7Var.b;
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
        TL_stories.StoryItem storyItem;
        deb debVar = (deb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = debVar.a;
        HashSet hashSet = debVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            uhd uhdVar = (uhd) tLObject;
            gj7.w1(i).q4(uhdVar.users, false);
            gj7.w1(i).j4(uhdVar.chats, false);
            for (int i3 = 0; i3 < uhdVar.stories.size(); i3++) {
                if (uhdVar.stories.get(i3).id == i2) {
                    storyItem = uhdVar.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        debVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            lyc lycVar = new lyc();
            lycVar.peer = gj7.w1(i).C1(j);
            lycVar.story = storyItem;
            debVar.b0(lycVar);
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
        debVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void c() {
        dfe dfeVar = (dfe) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        xo6 xo6Var = dfeVar.l;
        xo6 xo6Var2 = dfeVar.k;
        xo6 xo6Var3 = dfeVar.j;
        if (this.c == dfeVar.c) {
            long j = this.b;
            xo6Var3.k(j, arrayList);
            xo6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) xo6Var.f(j);
            xo6Var.l(j);
            if (j == dfeVar.d) {
                w37 w37Var = dfeVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) xo6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) xo6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        w37Var.l0(arrayList5);
                        j37 j37Var = (j37) w37Var.b;
                        if (fj3.D(j)) {
                            qzc qzcVar = (qzc) dfeVar.h.f(j);
                            j37Var.a.setQueueTitle(qzcVar != null ? hx2.m(0, qzcVar.first_name, qzcVar.last_name) : "DELETED USER");
                        } else {
                            tub tubVar = (tub) dfeVar.i.f(-j);
                            j37Var.a.setQueueTitle(tubVar != null ? tubVar.title : "DELETED CHAT");
                        }
                        xa7 xa7Var = (xa7) arrayList4.get(0);
                        wz6 wz6Var = new wz6();
                        wz6Var.i((long) (xa7Var.P0() * 1000.0d));
                        wz6Var.j("android.media.metadata.ARTIST", xa7Var.B1(true));
                        wz6Var.j("android.media.metadata.TITLE", xa7Var.D1(true));
                        w37Var.j0(new MediaMetadataCompat(wz6Var.a));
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

    /* JADX WARN: Removed duplicated region for block: B:143:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0424  */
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
        int i2;
        switch (this.a) {
            case 0:
                new dda((Context) this.d, this.c, ((c15) this.e).d, null, this.b, (b45) this.f, false, false).show();
                return;
            case 1:
                sr0 sr0Var = (sr0) this.d;
                long[] jArr = (long[]) this.e;
                long j = this.b;
                int i3 = this.c;
                Runnable runnable = (Runnable) this.f;
                for (long j2 : jArr) {
                    xl7 messagesStorage = sr0Var.getMessagesStorage();
                    messagesStorage.getClass();
                    messagesStorage.K(new lk7(messagesStorage, i3, j, j2, (byte) 4));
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
                if (tLObject instanceof ggd) {
                    ggd ggdVar = (ggd) tLObject;
                    gj7.w1(i5).q4(ggdVar.users, false);
                    gj7.w1(i5).j4(ggdVar.chats, false);
                    arrayListArr[i4].addAll(ggdVar.history);
                    zArr2[i4] = !arrayListArr[i4].isEmpty() || zArr2[i4];
                    boolean[] zArr3 = av0Var.e;
                    boolean z3 = (ggdVar.flags & 1) == 0;
                    zArr3[i4] = z3;
                    av0Var.c[i4] = z3 ? null : ggdVar.next_offset;
                    yv7.f(i5).k(yv7.J3, Long.valueOf(j3));
                    return;
                }
                return;
            case 3:
                od2 od2Var = (od2) this.d;
                qzc qzcVar = (qzc) this.e;
                int i6 = this.c;
                tub tubVar = (tub) this.f;
                long j4 = this.b;
                sd0[] sd0VarArr = od2Var.t7;
                if (qzcVar != null) {
                    sd0VarArr[i6].p(qzcVar);
                    od2Var.s7[i6].S(qzcVar, od2Var.t7[i6], null);
                    return;
                } else if (tubVar == null) {
                    sd0VarArr[i6].j(j4, "", "", null);
                    return;
                } else {
                    sd0VarArr[i6].o(tubVar);
                    od2Var.s7[i6].S(tubVar, od2Var.t7[i6], null);
                    return;
                }
            case 4:
                d8f d8fVar = (d8f) this.d;
                int i7 = this.c;
                long j5 = this.b;
                e eVar = (e) this.e;
                r18 r18Var = (r18) this.f;
                d8fVar.a(Boolean.TRUE);
                u41.Y().Q(R.raw.contact_check, 36, ki6.M0(2131749167, null)).j();
                k95.a(i7, j5, System.currentTimeMillis() + 180000, 0, new vq2(d8fVar, eVar, i7, r18Var));
                return;
            case 5:
                byte b = 5;
                byte b2 = 4;
                sy6 sy6Var = (sy6) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                int i8 = this.c;
                d8f d8fVar2 = (d8f) this.f;
                long j6 = this.b;
                if (tLObject2 instanceof z9d) {
                    sy6Var.u1(i8, (z9d) tLObject2, new gp0(d8fVar2, b2));
                    return;
                } else {
                    sy6Var.C1(i8, null, false, (int) (System.currentTimeMillis() / 1000), j6, new gp0(d8fVar2, b));
                    return;
                }
            case 6:
                xl7 xl7Var = (xl7) this.d;
                int i9 = this.c;
                long j7 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.e;
                String str = (String) this.f;
                try {
                    xl7Var.b.beginTransaction();
                    TLRPC.TL_message f0 = xl7Var.f0(i9, j7);
                    f0.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                    f0.voiceTranscriptionRated = message.voiceTranscriptionRated;
                    f0.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                    f0.voiceTranscriptionForce = message.voiceTranscriptionForce;
                    f0.voiceTranscriptionId = message.voiceTranscriptionId;
                    f0.voiceTranscriptionExpanded = message.voiceTranscriptionExpanded;
                    f0.voiceTranscription = str;
                    f0.voiceTranscriptionLocal = message.voiceTranscriptionLocal;
                    f0.voiceTranscriptionWords = message.voiceTranscriptionWords;
                    int i10 = 0;
                    while (i10 < 2) {
                        SQLiteDatabase sQLiteDatabase2 = xl7Var.b;
                        SQLitePreparedStatement executeFast = i10 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                        try {
                            executeFast.requery();
                            NativeByteBuffer c = v97.c(f0);
                            if (c != null) {
                                executeFast.bindByteBuffer(1, c);
                            } else {
                                executeFast.bindNull(1);
                            }
                            executeFast.bindInteger(2, i9);
                            executeFast.bindLong(3, j7);
                            executeFast.step();
                            executeFast.dispose();
                            xl7Var.b.commitTransaction();
                            if (c != null) {
                                c.reuse();
                            }
                            i10++;
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            try {
                                xl7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase3 = xl7Var.b;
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
                                sQLiteDatabase = xl7Var.b;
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
                            sQLiteDatabase = xl7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    SQLiteDatabase sQLiteDatabase4 = xl7Var.b;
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
                xl7 xl7Var2 = (xl7) this.d;
                long j8 = this.b;
                int i11 = this.c;
                eid eidVar = (eid) this.e;
                fh7 fh7Var = (fh7) this.f;
                long j9 = -j8;
                try {
                    try {
                        i = 0;
                        queryFinalized = xl7Var2.b.queryFinalized("SELECT pinned FROM dialogs WHERE did = " + j9, new Object[0]);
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
                    xl7Var2.b.executeFast("DELETE FROM chat_pinned_count WHERE uid = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("DELETE FROM bot_keyboard WHERE uid = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("UPDATE media_counts_v2 SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("DELETE FROM messages_holes WHERE uid = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("DELETE FROM media_holes_v2 WHERE uid = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("DELETE FROM topics WHERE did = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("DELETE FROM media_topics WHERE uid = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("DELETE FROM media_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j9).stepThis().dispose();
                    xl7Var2.b.executeFast("DELETE FROM messages_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    sy6 mediaDataController = xl7Var2.getMediaDataController();
                    mediaDataController.getClass();
                    nm.h3(new rw6(mediaDataController, j9, (byte) 0));
                    fbd fbdVar = new fbd();
                    fbdVar.chats.addAll(eidVar.chats);
                    fbdVar.users.addAll(eidVar.users);
                    fbdVar.messages.addAll(eidVar.messages);
                    yxb yxbVar = eidVar.dialog;
                    yxbVar.id = j9;
                    try {
                        yxbVar.flags = 1;
                        yxbVar.notify_settings = null;
                        yxbVar.pinned = i != 0;
                        yxbVar.pinnedNum = i;
                        fbdVar.dialogs.add(yxbVar);
                        xl7Var2.j1(fbdVar, 0);
                        xl7Var2.X1(j9, j8, new ArrayList(), null);
                        boolean z4 = z2;
                        try {
                            try {
                                ti6 ti6Var = new ti6((Object) xl7Var2, j9, (Object) eidVar, (byte) 20);
                                xl7Var2 = xl7Var2;
                                nm.h3(ti6Var);
                                if (z4) {
                                    i2 = i11;
                                    if (i2 == 1) {
                                        xl7Var2.getMessagesController().E(j8, true);
                                    } else {
                                        xl7Var2.getMessagesController().C0(j8, false);
                                    }
                                } else {
                                    i2 = i11;
                                }
                                z = true;
                                if (i2 != 1) {
                                    try {
                                        tte tteVar = xl7Var2.getMessagesController().m4;
                                        tteVar.getClass();
                                        nm.h3(new zq2((Object) tteVar, j8, z, (byte) 6));
                                    } catch (Exception e4) {
                                        e = e4;
                                        sQLiteCursor = null;
                                        try {
                                            xl7Var2.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            fh7Var.run();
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
                            } catch (Exception e5) {
                                e = e5;
                                xl7Var2 = xl7Var2;
                                z = true;
                                sQLiteCursor = null;
                                xl7Var2.p(e, z);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                fh7Var.run();
                                return;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            xl7Var2 = xl7Var2;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    xl7Var2.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    fh7Var.run();
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                fh7Var.run();
                return;
            case 8:
                a();
                return;
            case 9:
                lza lzaVar = (lza) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                String str2 = (String) this.f;
                int i12 = this.c;
                long j10 = this.b;
                lzaVar.run();
                d28.x(tL_starGiftUnique, ki6.a0(null, null, 2131749516, str2), null);
                String str3 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                nm.i3(new zw1(i12, 0, j10, str3, true), d28.b[0]);
                return;
            case 10:
                vfa vfaVar = (vfa) this.d;
                xa7 xa7Var = (xa7) this.e;
                TLRPC.Message message2 = (TLRPC.Message) this.f;
                long j11 = this.b;
                int i13 = this.c;
                int j1 = xa7Var.j1();
                xa7Var.k = message2;
                xa7Var.M1 = true;
                yv7 notificationCenter = vfaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(j1);
                Integer valueOf2 = Integer.valueOf(message2.id);
                Long valueOf3 = Long.valueOf(j11);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message2, valueOf3, 0L, 0, bool);
                vfaVar.getNotificationCenter().k(22, Integer.valueOf(j1), Integer.valueOf(message2.id), message2, Long.valueOf(j11), 0L, 0, bool);
                vfaVar.c0(i13);
                vfaVar.h0(i13, false);
                return;
            case 11:
                v61 v61Var = (v61) this.d;
                qqc qqcVar = (qqc) this.e;
                int i14 = this.c;
                dz0[] dz0VarArr = (dz0[]) this.f;
                long j12 = this.b;
                v61Var.setLoading(true);
                j5e j5eVar = new j5e();
                j5eVar.subscription_id = qqcVar.id;
                j5eVar.peer = new y5c();
                ConnectionsManager.getInstance(i14).sendRequest(j5eVar, new yh((Object) v61Var, (Object) dz0VarArr, i14, j12, (byte) 6));
                return;
            case 12:
                b();
                return;
            case 13:
                c();
                return;
            default:
                z zVar = (z) this.d;
                long j13 = this.b;
                int i15 = this.c;
                String str4 = (String) this.e;
                String str5 = (String) this.f;
                if (zVar.A) {
                    ryf.a.execute(new vx9(zVar, j13, (byte) 12));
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

    public /* synthetic */ v00(Context context, int i, c15 c15Var, long j, b45 b45Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = c15Var;
        this.b = j;
        this.f = b45Var;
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
