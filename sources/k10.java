// default package

import android.content.Context;
import android.os.Bundle;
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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k10(xoa xoaVar, hh7 hh7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 10;
        this.d = xoaVar;
        this.e = hh7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        ms7 ms7Var = (ms7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        dv6 dv6Var = ms7Var.N;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                ms7Var.b.beginTransaction();
                executeFast = ms7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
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
                    c2c c2cVar = (c2c) arrayList.get(i2);
                    long n = cm3.n(c2cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, c2cVar.folder_id);
                    if (c2cVar.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    dv6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    f3c f3cVar = (f3c) arrayList2.get(i3);
                    long m = cm3.m(f3cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, f3cVar.folder_id);
                    if (f3cVar.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    dv6Var.l(m);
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
            ms7Var.b.commitTransaction();
            if (!z) {
                ms7Var.m(1);
            }
            ms7Var.y1(false);
            SQLiteDatabase sQLiteDatabase = ms7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            ms7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = ms7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = ms7Var.b;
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
        nob nobVar = (nob) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = nobVar.a;
        HashSet hashSet = nobVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            wp7.w1(i).q4(tL_stories_stories.users, false);
            wp7.w1(i).j4(tL_stories_stories.chats, false);
            for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                if (tL_stories_stories.stories.get(i3).id == i2) {
                    storyItem = tL_stories_stories.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        nobVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            bec becVar = new bec();
            becVar.peer = wp7.w1(i).C1(j);
            becVar.story = storyItem;
            nobVar.b0(becVar);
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
        nobVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void c() {
        hmd hmdVar = (hmd) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        dv6 dv6Var = hmdVar.l;
        dv6 dv6Var2 = hmdVar.k;
        dv6 dv6Var3 = hmdVar.j;
        if (this.c == hmdVar.c) {
            long j = this.b;
            dv6Var3.k(j, arrayList);
            dv6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) dv6Var.f(j);
            dv6Var.l(j);
            if (j == hmdVar.d) {
                fa7 fa7Var = hmdVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) dv6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) dv6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        fa7Var.v0(arrayList5);
                        s97 s97Var = (s97) fa7Var.b;
                        if (cm3.D(j)) {
                            TLRPC.User user = (TLRPC.User) hmdVar.h.f(j);
                            s97Var.a.setQueueTitle(user != null ? a03.m(0, user.first_name, user.last_name) : "DELETED USER");
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) hmdVar.i.f(-j);
                            s97Var.a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                        }
                        hh7 hh7Var = (hh7) arrayList4.get(0);
                        al3 al3Var = new al3((byte) 21);
                        al3Var.V((long) (hh7Var.P0() * 1000.0d));
                        al3Var.Y("android.media.metadata.ARTIST", hh7Var.A1(true));
                        al3Var.Y("android.media.metadata.TITLE", hh7Var.C1(true));
                        fa7Var.t0(new MediaMetadataCompat((Bundle) al3Var.b));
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
                new fma((Context) this.d, this.c, ((c55) this.e).d, null, this.b, (c85) this.f, false, false).show();
                return;
            case 1:
                qs0 qs0Var = (qs0) this.d;
                long[] jArr = (long[]) this.e;
                long j = this.b;
                int i3 = this.c;
                Runnable runnable = (Runnable) this.f;
                for (long j2 : jArr) {
                    ms7 messagesStorage = qs0Var.getMessagesStorage();
                    messagesStorage.getClass();
                    messagesStorage.K(new cr7(messagesStorage, i3, j, j2, (byte) 4));
                }
                an.h3(runnable);
                return;
            case 2:
                bw0 bw0Var = (bw0) this.d;
                aw0 aw0Var = (aw0) this.e;
                int i4 = this.c;
                TLObject tLObject = (TLObject) this.f;
                long j3 = this.b;
                int i5 = bw0Var.a;
                boolean[] zArr = aw0Var.d;
                boolean[] zArr2 = aw0Var.b;
                ArrayList[] arrayListArr = aw0Var.a;
                zArr[i4] = false;
                if (tLObject instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                    wp7.w1(i5).q4(starsStatus.users, false);
                    wp7.w1(i5).j4(starsStatus.chats, false);
                    arrayListArr[i4].addAll(starsStatus.history);
                    zArr2[i4] = !arrayListArr[i4].isEmpty() || zArr2[i4];
                    boolean[] zArr3 = aw0Var.e;
                    boolean z3 = (starsStatus.flags & 1) == 0;
                    zArr3[i4] = z3;
                    aw0Var.c[i4] = z3 ? null : starsStatus.next_offset;
                    q28.f(i5).k(q28.J3, Long.valueOf(j3));
                    return;
                }
                return;
            case 3:
                vf2 vf2Var = (vf2) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.f;
                long j4 = this.b;
                je0[] je0VarArr = vf2Var.t7;
                if (user != null) {
                    je0VarArr[i6].q(user);
                    vf2Var.s7[i6].T(user, vf2Var.t7[i6], null);
                    return;
                } else if (chat == null) {
                    je0VarArr[i6].j(j4, "", "", null);
                    return;
                } else {
                    je0VarArr[i6].p(chat);
                    vf2Var.s7[i6].T(chat, vf2Var.t7[i6], null);
                    return;
                }
            case 4:
                ege egeVar = (ege) this.d;
                int i7 = this.c;
                long j5 = this.b;
                e eVar = (e) this.e;
                k88 k88Var = (k88) this.f;
                egeVar.a(Boolean.TRUE);
                w51.Y().Q(R.raw.contact_check, 36, oo6.M0(2131749167, null)).j();
                md5.a(i7, j5, System.currentTimeMillis() + 180000, 0, new jt2(egeVar, eVar, i7, k88Var));
                return;
            case 5:
                byte b = 5;
                byte b2 = 4;
                c57 c57Var = (c57) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                int i8 = this.c;
                ege egeVar2 = (ege) this.f;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.TL_messages_allStickers) {
                    c57Var.u1(i8, (TLRPC.TL_messages_allStickers) tLObject2, new eq0(egeVar2, b2));
                    return;
                } else {
                    c57Var.C1(i8, null, false, (int) (System.currentTimeMillis() / 1000), j6, new eq0(egeVar2, b));
                    return;
                }
            case 6:
                ms7 ms7Var = (ms7) this.d;
                int i9 = this.c;
                long j7 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.e;
                String str = (String) this.f;
                try {
                    ms7Var.b.beginTransaction();
                    TLRPC.TL_message f0 = ms7Var.f0(i9, j7);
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
                        SQLiteDatabase sQLiteDatabase2 = ms7Var.b;
                        SQLitePreparedStatement executeFast = i10 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                        try {
                            executeFast.requery();
                            NativeByteBuffer c = fg7.c(f0);
                            if (c != null) {
                                executeFast.bindByteBuffer(1, c);
                            } else {
                                executeFast.bindNull(1);
                            }
                            executeFast.bindInteger(2, i9);
                            executeFast.bindLong(3, j7);
                            executeFast.step();
                            executeFast.dispose();
                            ms7Var.b.commitTransaction();
                            if (c != null) {
                                c.reuse();
                            }
                            i10++;
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            try {
                                ms7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase3 = ms7Var.b;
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
                                sQLiteDatabase = ms7Var.b;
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
                            sQLiteDatabase = ms7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    SQLiteDatabase sQLiteDatabase4 = ms7Var.b;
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
                ms7 ms7Var2 = (ms7) this.d;
                long j8 = this.b;
                int i11 = this.c;
                TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong = (TLRPC.TL_updates_channelDifferenceTooLong) this.e;
                mk7 mk7Var = (mk7) this.f;
                long j9 = -j8;
                try {
                    try {
                        i = 0;
                        queryFinalized = ms7Var2.b.queryFinalized("SELECT pinned FROM dialogs WHERE did = " + j9, new Object[0]);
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
                    ms7Var2.b.executeFast("DELETE FROM chat_pinned_count WHERE uid = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("DELETE FROM bot_keyboard WHERE uid = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("UPDATE media_counts_v2 SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("DELETE FROM messages_holes WHERE uid = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("DELETE FROM media_holes_v2 WHERE uid = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("DELETE FROM topics WHERE did = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("DELETE FROM media_topics WHERE uid = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("DELETE FROM media_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j9).stepThis().dispose();
                    ms7Var2.b.executeFast("DELETE FROM messages_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    c57 mediaDataController = ms7Var2.getMediaDataController();
                    mediaDataController.getClass();
                    an.h3(new z27(mediaDataController, j9, (byte) 0));
                    TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                    tL_messages_dialogs.chats.addAll(tL_updates_channelDifferenceTooLong.chats);
                    tL_messages_dialogs.users.addAll(tL_updates_channelDifferenceTooLong.users);
                    tL_messages_dialogs.messages.addAll(tL_updates_channelDifferenceTooLong.messages);
                    TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
                    dialog.id = j9;
                    try {
                        dialog.flags = 1;
                        dialog.notify_settings = null;
                        dialog.pinned = i != 0;
                        dialog.pinnedNum = i;
                        tL_messages_dialogs.dialogs.add(dialog);
                        ms7Var2.j1(tL_messages_dialogs, 0);
                        ms7Var2.X1(j9, j8, new ArrayList(), null);
                        boolean z4 = z2;
                        try {
                            try {
                                xo6 xo6Var = new xo6((Object) ms7Var2, j9, (Object) tL_updates_channelDifferenceTooLong, (byte) 20);
                                ms7Var2 = ms7Var2;
                                an.h3(xo6Var);
                                if (z4) {
                                    i2 = i11;
                                    if (i2 == 1) {
                                        ms7Var2.getMessagesController().E(j8, true);
                                    } else {
                                        ms7Var2.getMessagesController().C0(j8, false);
                                    }
                                } else {
                                    i2 = i11;
                                }
                                z = true;
                                if (i2 != 1) {
                                    try {
                                        h1e h1eVar = ms7Var2.getMessagesController().m4;
                                        h1eVar.getClass();
                                        an.h3(new nt2((Object) h1eVar, j8, z, (byte) 6));
                                    } catch (Exception e4) {
                                        e = e4;
                                        sQLiteCursor = null;
                                        try {
                                            ms7Var2.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            mk7Var.run();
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
                                ms7Var2 = ms7Var2;
                                z = true;
                                sQLiteCursor = null;
                                ms7Var2.p(e, z);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                mk7Var.run();
                                return;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            ms7Var2 = ms7Var2;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    ms7Var2.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    mk7Var.run();
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                mk7Var.run();
                return;
            case 8:
                a();
                return;
            case 9:
                n9b n9bVar = (n9b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                String str2 = (String) this.f;
                int i12 = this.c;
                long j10 = this.b;
                n9bVar.run();
                w88.x(tL_starGiftUnique, oo6.a0(null, null, 2131749516, str2), null);
                String str3 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                an.i3(new sy1(i12, 0, j10, str3, true), w88.b[0]);
                return;
            case 10:
                xoa xoaVar = (xoa) this.d;
                hh7 hh7Var = (hh7) this.e;
                TLRPC.Message message2 = (TLRPC.Message) this.f;
                long j11 = this.b;
                int i13 = this.c;
                int i1 = hh7Var.i1();
                hh7Var.k = message2;
                hh7Var.M1 = true;
                q28 notificationCenter = xoaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i1);
                Integer valueOf2 = Integer.valueOf(message2.id);
                Long valueOf3 = Long.valueOf(j11);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message2, valueOf3, 0L, 0, bool);
                xoaVar.getNotificationCenter().k(22, Integer.valueOf(i1), Integer.valueOf(message2.id), message2, Long.valueOf(j11), 0L, 0, bool);
                xoaVar.c0(i13);
                xoaVar.h0(i13, false);
                return;
            case 11:
                y71 y71Var = (y71) this.d;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.e;
                int i14 = this.c;
                d01[] d01VarArr = (d01[]) this.f;
                long j12 = this.b;
                y71Var.setLoading(true);
                bcd bcdVar = new bcd();
                bcdVar.subscription_id = starsSubscription.id;
                bcdVar.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i14).sendRequest(bcdVar, new ai((Object) y71Var, (Object) d01VarArr, i14, j12, (byte) 6));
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
                    s6f.a.execute(new f6a(zVar, j13, (byte) 12));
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

    public /* synthetic */ k10(qs0 qs0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = qs0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public /* synthetic */ k10(Context context, int i, c55 c55Var, long j, c85 c85Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = c55Var;
        this.b = j;
        this.f = c85Var;
    }

    public /* synthetic */ k10(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ k10(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ k10(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public /* synthetic */ k10(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
