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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g00(rga rgaVar, bb7 bb7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 10;
        this.d = rgaVar;
        this.e = bb7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        am7 am7Var = (am7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        uo6 uo6Var = am7Var.K;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                am7Var.b.beginTransaction();
                executeFast = am7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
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
                    TLRPC.TL_folderPeer tL_folderPeer = (TLRPC.TL_folderPeer) arrayList.get(i2);
                    long n = si3.n(tL_folderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_folderPeer.folder_id);
                    if (tL_folderPeer.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    uo6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.TL_inputFolderPeer tL_inputFolderPeer = (TLRPC.TL_inputFolderPeer) arrayList2.get(i3);
                    long m = si3.m(tL_inputFolderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_inputFolderPeer.folder_id);
                    if (tL_inputFolderPeer.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    uo6Var.l(m);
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
            am7Var.b.commitTransaction();
            if (!z) {
                am7Var.m(1);
            }
            am7Var.x1(false);
            SQLiteDatabase sQLiteDatabase = am7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            am7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = am7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = am7Var.b;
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
        cgb cgbVar = (cgb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = cgbVar.a;
        HashSet hashSet = cgbVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            mj7.s1(i).k4(tL_stories_stories.users, false);
            mj7.s1(i).d4(tL_stories_stories.chats, false);
            for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                if (tL_stories_stories.stories.get(i3).id == i2) {
                    storyItem = tL_stories_stories.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        cgbVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            TL_stories.TL_updateStory tL_updateStory = new TL_stories.TL_updateStory();
            tL_updateStory.peer = mj7.s1(i).y1(j);
            tL_updateStory.story = storyItem;
            cgbVar.b0(tL_updateStory);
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
        cgbVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void c() {
        jub jubVar = (jub) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        uo6 uo6Var = jubVar.l;
        uo6 uo6Var2 = jubVar.k;
        uo6 uo6Var3 = jubVar.j;
        if (this.c == jubVar.c) {
            long j = this.b;
            uo6Var3.k(j, arrayList);
            uo6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) uo6Var.f(j);
            uo6Var.l(j);
            if (j == jubVar.d) {
                w37 w37Var = jubVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) uo6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) uo6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        w37Var.p0(arrayList5);
                        j37 j37Var = (j37) w37Var.b;
                        if (si3.D(j)) {
                            TLRPC.User user = (TLRPC.User) jubVar.h.f(j);
                            j37Var.a.setQueueTitle(user != null ? by2.m(0, user.first_name, user.last_name) : "DELETED USER");
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) jubVar.i.f(-j);
                            j37Var.a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                        }
                        bb7 bb7Var = (bb7) arrayList4.get(0);
                        uz6 uz6Var = new uz6();
                        uz6Var.i((long) (bb7Var.M0() * 1000.0d));
                        uz6Var.j("android.media.metadata.ARTIST", bb7Var.x1(true));
                        uz6Var.j("android.media.metadata.TITLE", bb7Var.z1(true));
                        w37Var.n0(new MediaMetadataCompat(uz6Var.a));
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
                new zda((Context) this.d, this.c, ((b05) this.e).d, null, this.b, (w25) this.f, false, false).show();
                return;
            case 1:
                fr0 fr0Var = (fr0) this.d;
                long[] jArr = (long[]) this.e;
                long j = this.b;
                int i3 = this.c;
                Runnable runnable = (Runnable) this.f;
                for (long j2 : jArr) {
                    am7 messagesStorage = fr0Var.getMessagesStorage();
                    messagesStorage.getClass();
                    messagesStorage.J(new sk7(messagesStorage, i3, j, j2, (byte) 4));
                }
                bm.f3(runnable);
                return;
            case 2:
                tu0 tu0Var = (tu0) this.d;
                su0 su0Var = (su0) this.e;
                int i4 = this.c;
                TLObject tLObject = (TLObject) this.f;
                long j3 = this.b;
                int i5 = tu0Var.a;
                boolean[] zArr = su0Var.d;
                boolean[] zArr2 = su0Var.b;
                ArrayList[] arrayListArr = su0Var.a;
                zArr[i4] = false;
                if (tLObject instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                    mj7.s1(i5).k4(starsStatus.users, false);
                    mj7.s1(i5).d4(starsStatus.chats, false);
                    arrayListArr[i4].addAll(starsStatus.history);
                    zArr2[i4] = !arrayListArr[i4].isEmpty() || zArr2[i4];
                    boolean[] zArr3 = su0Var.e;
                    boolean z3 = (starsStatus.flags & 1) == 0;
                    zArr3[i4] = z3;
                    su0Var.c[i4] = z3 ? null : starsStatus.next_offset;
                    sv7.f(i5).k(sv7.G3, Long.valueOf(j3));
                    return;
                }
                return;
            case 3:
                yd2 yd2Var = (yd2) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.f;
                long j4 = this.b;
                ad0[] ad0VarArr = yd2Var.q7;
                if (user != null) {
                    ad0VarArr[i6].q(user);
                    yd2Var.p7[i6].U(user, yd2Var.q7[i6], null);
                    return;
                } else if (chat == null) {
                    ad0VarArr[i6].j(j4, "", "", null);
                    return;
                } else {
                    ad0VarArr[i6].p(chat);
                    yd2Var.p7[i6].U(chat, yd2Var.q7[i6], null);
                    return;
                }
            case 4:
                zmc zmcVar = (zmc) this.d;
                int i7 = this.c;
                long j5 = this.b;
                e eVar = (e) this.e;
                k18 k18Var = (k18) this.f;
                zmcVar.a(Boolean.TRUE);
                m41.Y().Q(R.raw.contact_check, 36, ii6.M0(2131749246, null)).j();
                v75.a(i7, j5, System.currentTimeMillis() + 180000, 0, new kr2(zmcVar, eVar, i7, k18Var));
                return;
            case 5:
                byte b = 5;
                byte b2 = 4;
                qy6 qy6Var = (qy6) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                int i8 = this.c;
                zmc zmcVar2 = (zmc) this.f;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.TL_messages_allStickers) {
                    qy6Var.t1(i8, (TLRPC.TL_messages_allStickers) tLObject2, new so0(zmcVar2, b2));
                    return;
                } else {
                    qy6Var.B1(i8, null, false, (int) (System.currentTimeMillis() / 1000), j6, new so0(zmcVar2, b));
                    return;
                }
            case 6:
                am7 am7Var = (am7) this.d;
                int i9 = this.c;
                long j7 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.e;
                String str = (String) this.f;
                try {
                    am7Var.b.beginTransaction();
                    TLRPC.TL_message e0 = am7Var.e0(i9, j7);
                    e0.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                    e0.voiceTranscriptionRated = message.voiceTranscriptionRated;
                    e0.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                    e0.voiceTranscriptionForce = message.voiceTranscriptionForce;
                    e0.voiceTranscriptionId = message.voiceTranscriptionId;
                    e0.voiceTranscriptionExpanded = message.voiceTranscriptionExpanded;
                    e0.voiceTranscription = str;
                    e0.voiceTranscriptionLocal = message.voiceTranscriptionLocal;
                    e0.voiceTranscriptionWords = message.voiceTranscriptionWords;
                    int i10 = 0;
                    while (i10 < 2) {
                        SQLiteDatabase sQLiteDatabase2 = am7Var.b;
                        SQLitePreparedStatement executeFast = i10 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                        try {
                            executeFast.requery();
                            NativeByteBuffer c = y97.c(e0);
                            if (c != null) {
                                executeFast.bindByteBuffer(1, c);
                            } else {
                                executeFast.bindNull(1);
                            }
                            executeFast.bindInteger(2, i9);
                            executeFast.bindLong(3, j7);
                            executeFast.step();
                            executeFast.dispose();
                            am7Var.b.commitTransaction();
                            if (c != null) {
                                c.reuse();
                            }
                            i10++;
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            try {
                                am7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase3 = am7Var.b;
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
                                sQLiteDatabase = am7Var.b;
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
                            sQLiteDatabase = am7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    SQLiteDatabase sQLiteDatabase4 = am7Var.b;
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
                am7 am7Var2 = (am7) this.d;
                long j8 = this.b;
                int i11 = this.c;
                TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong = (TLRPC.TL_updates_channelDifferenceTooLong) this.e;
                je7 je7Var = (je7) this.f;
                long j9 = -j8;
                try {
                    try {
                        i = 0;
                        queryFinalized = am7Var2.b.queryFinalized("SELECT pinned FROM dialogs WHERE did = " + j9, new Object[0]);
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
                    am7Var2.b.executeFast("DELETE FROM chat_pinned_count WHERE uid = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("DELETE FROM bot_keyboard WHERE uid = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("UPDATE media_counts_v2 SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("DELETE FROM messages_holes WHERE uid = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("DELETE FROM media_holes_v2 WHERE uid = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("DELETE FROM topics WHERE did = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("DELETE FROM media_topics WHERE uid = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("DELETE FROM media_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j9).stepThis().dispose();
                    am7Var2.b.executeFast("DELETE FROM messages_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    qy6 mediaDataController = am7Var2.getMediaDataController();
                    mediaDataController.getClass();
                    bm.f3(new rw6(mediaDataController, j9, (byte) 0));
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
                        am7Var2.i1(tL_messages_dialogs, 0);
                        am7Var2.W1(j9, j8, new ArrayList(), null);
                        boolean z4 = z2;
                        try {
                            try {
                                iw6 iw6Var = new iw6((Object) am7Var2, j9, (Object) tL_updates_channelDifferenceTooLong, (byte) 18);
                                am7Var2 = am7Var2;
                                bm.f3(iw6Var);
                                if (z4) {
                                    i2 = i11;
                                    if (i2 == 1) {
                                        am7Var2.getMessagesController().E(j8, true);
                                    } else {
                                        am7Var2.getMessagesController().B0(j8, false);
                                    }
                                } else {
                                    i2 = i11;
                                }
                                z = true;
                                if (i2 != 1) {
                                    try {
                                        b9c b9cVar = am7Var2.getMessagesController().j4;
                                        b9cVar.getClass();
                                        bm.f3(new or2((Object) b9cVar, j8, z, (byte) 4));
                                    } catch (Exception e4) {
                                        e = e4;
                                        sQLiteCursor = null;
                                        try {
                                            am7Var2.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            je7Var.run();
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
                                am7Var2 = am7Var2;
                                z = true;
                                sQLiteCursor = null;
                                am7Var2.p(e, z);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                je7Var.run();
                                return;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            am7Var2 = am7Var2;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    am7Var2.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    je7Var.run();
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                je7Var.run();
                return;
            case 8:
                a();
                return;
            case 9:
                b1b b1bVar = (b1b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                String str2 = (String) this.f;
                int i12 = this.c;
                long j10 = this.b;
                b1bVar.run();
                w18.x(tL_starGiftUnique, ii6.a0(null, null, 2131749583, str2), null);
                String str3 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                bm.g3(new bx1(i12, 0, j10, str3, true), w18.b[0]);
                return;
            case 10:
                rga rgaVar = (rga) this.d;
                bb7 bb7Var = (bb7) this.e;
                TLRPC.Message message2 = (TLRPC.Message) this.f;
                long j11 = this.b;
                int i13 = this.c;
                int f1 = bb7Var.f1();
                bb7Var.k = message2;
                bb7Var.M1 = true;
                sv7 notificationCenter = rgaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(f1);
                Integer valueOf2 = Integer.valueOf(message2.id);
                Long valueOf3 = Long.valueOf(j11);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message2, valueOf3, 0L, 0, bool);
                rgaVar.getNotificationCenter().k(22, Integer.valueOf(f1), Integer.valueOf(message2.id), message2, Long.valueOf(j11), 0L, 0, bool);
                rgaVar.c0(i13);
                rgaVar.h0(i13, false);
                return;
            case 11:
                o61 o61Var = (o61) this.d;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.e;
                int i14 = this.c;
                vy0[] vy0VarArr = (vy0[]) this.f;
                long j12 = this.b;
                o61Var.setLoading(true);
                TL_stars.TL_fulfillStarsSubscription tL_fulfillStarsSubscription = new TL_stars.TL_fulfillStarsSubscription();
                tL_fulfillStarsSubscription.subscription_id = starsSubscription.id;
                tL_fulfillStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i14).sendRequest(tL_fulfillStarsSubscription, new ah((Object) o61Var, (Object) vy0VarArr, i14, j12, (byte) 6));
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
                    bcd.a.execute(new h0b(zVar, j13, (byte) 9));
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

    public /* synthetic */ g00(fr0 fr0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = fr0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public /* synthetic */ g00(Context context, int i, b05 b05Var, long j, w25 w25Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = b05Var;
        this.b = j;
        this.f = w25Var;
    }

    public /* synthetic */ g00(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ g00(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ g00(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public /* synthetic */ g00(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
