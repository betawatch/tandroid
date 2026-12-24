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
import org.telegram.tlgen.TLMethod_payments_fulfillStarsSubscription;
import org.telegram.ui.ActionBar.e;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ h00(pia piaVar, fc7 fc7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 10;
        this.d = piaVar;
        this.e = fc7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        en7 en7Var = (en7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        kp6 kp6Var = en7Var.K;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                en7Var.b.beginTransaction();
                executeFast = en7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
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
                    long n = qi3.n(tL_folderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_folderPeer.folder_id);
                    if (tL_folderPeer.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    kp6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.TL_inputFolderPeer tL_inputFolderPeer = (TLRPC.TL_inputFolderPeer) arrayList2.get(i3);
                    long m = qi3.m(tL_inputFolderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_inputFolderPeer.folder_id);
                    if (tL_inputFolderPeer.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    kp6Var.l(m);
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
            en7Var.b.commitTransaction();
            if (!z) {
                en7Var.m(1);
            }
            en7Var.x1(false);
            SQLiteDatabase sQLiteDatabase = en7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            en7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = en7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = en7Var.b;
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
        yhb yhbVar = (yhb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = yhbVar.a;
        HashSet hashSet = yhbVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            pk7.u1(i).m4(tL_stories_stories.users, false);
            pk7.u1(i).f4(tL_stories_stories.chats, false);
            for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                if (tL_stories_stories.stories.get(i3).id == i2) {
                    storyItem = tL_stories_stories.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        yhbVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            TL_stories.TL_updateStory tL_updateStory = new TL_stories.TL_updateStory();
            tL_updateStory.peer = pk7.u1(i).A1(j);
            tL_updateStory.story = storyItem;
            yhbVar.b0(tL_updateStory);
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
        yhbVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void c() {
        rwb rwbVar = (rwb) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        kp6 kp6Var = rwbVar.l;
        kp6 kp6Var2 = rwbVar.k;
        kp6 kp6Var3 = rwbVar.j;
        if (this.c == rwbVar.c) {
            long j = this.b;
            kp6Var3.k(j, arrayList);
            kp6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) kp6Var.f(j);
            kp6Var.l(j);
            if (j == rwbVar.d) {
                b57 b57Var = rwbVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) kp6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) kp6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        b57Var.t0(arrayList5);
                        o47 o47Var = (o47) b57Var.b;
                        if (qi3.D(j)) {
                            TLRPC.User user = (TLRPC.User) rwbVar.h.f(j);
                            o47Var.a.setQueueTitle(user != null ? yx2.m(0, user.first_name, user.last_name) : "DELETED USER");
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) rwbVar.i.f(-j);
                            o47Var.a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                        }
                        fc7 fc7Var = (fc7) arrayList4.get(0);
                        y07 y07Var = new y07();
                        y07Var.i((long) (fc7Var.P0() * 1000.0d));
                        y07Var.j("android.media.metadata.ARTIST", fc7Var.A1(true));
                        y07Var.j("android.media.metadata.TITLE", fc7Var.C1(true));
                        b57Var.r0(new MediaMetadataCompat(y07Var.a));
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
                new xfa((Context) this.d, this.c, ((h05) this.e).d, null, this.b, (g35) this.f, false, false).show();
                return;
            case 1:
                dr0 dr0Var = (dr0) this.d;
                long[] jArr = (long[]) this.e;
                long j = this.b;
                int i3 = this.c;
                Runnable runnable = (Runnable) this.f;
                for (long j2 : jArr) {
                    en7 messagesStorage = dr0Var.getMessagesStorage();
                    messagesStorage.getClass();
                    messagesStorage.J(new vl7(messagesStorage, i3, j, j2, (byte) 4));
                }
                bm.g3(runnable);
                return;
            case 2:
                pu0 pu0Var = (pu0) this.d;
                ou0 ou0Var = (ou0) this.e;
                int i4 = this.c;
                TLObject tLObject = (TLObject) this.f;
                long j3 = this.b;
                int i5 = pu0Var.a;
                boolean[] zArr = ou0Var.d;
                boolean[] zArr2 = ou0Var.b;
                ArrayList[] arrayListArr = ou0Var.a;
                zArr[i4] = false;
                if (tLObject instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                    pk7.u1(i5).m4(starsStatus.users, false);
                    pk7.u1(i5).f4(starsStatus.chats, false);
                    arrayListArr[i4].addAll(starsStatus.history);
                    zArr2[i4] = !arrayListArr[i4].isEmpty() || zArr2[i4];
                    boolean[] zArr3 = ou0Var.e;
                    boolean z3 = (starsStatus.flags & 1) == 0;
                    zArr3[i4] = z3;
                    ou0Var.c[i4] = z3 ? null : starsStatus.next_offset;
                    xw7.f(i5).k(xw7.J3, Long.valueOf(j3));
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
                    yd2Var.p7[i6].S(user, yd2Var.q7[i6], null);
                    return;
                } else if (chat == null) {
                    ad0VarArr[i6].j(j4, "", "", null);
                    return;
                } else {
                    ad0VarArr[i6].p(chat);
                    yd2Var.p7[i6].S(chat, yd2Var.q7[i6], null);
                    return;
                }
            case 4:
                cqc cqcVar = (cqc) this.d;
                int i7 = this.c;
                long j5 = this.b;
                e eVar = (e) this.e;
                z28 z28Var = (z28) this.f;
                cqcVar.a(Boolean.TRUE);
                j41.Y().Q(R.raw.contact_check, 36, wi6.M0(2131749197, null)).j();
                f85.a(i7, j5, System.currentTimeMillis() + 180000, 0, new ir2(cqcVar, eVar, i7, z28Var));
                return;
            case 5:
                byte b = 5;
                byte b2 = 4;
                uz6 uz6Var = (uz6) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                int i8 = this.c;
                cqc cqcVar2 = (cqc) this.f;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.TL_messages_allStickers) {
                    uz6Var.u1(i8, (TLRPC.TL_messages_allStickers) tLObject2, new qo0(cqcVar2, b2));
                    return;
                } else {
                    uz6Var.C1(i8, null, false, (int) (System.currentTimeMillis() / 1000), j6, new qo0(cqcVar2, b));
                    return;
                }
            case 6:
                en7 en7Var = (en7) this.d;
                int i9 = this.c;
                long j7 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.e;
                String str = (String) this.f;
                try {
                    en7Var.b.beginTransaction();
                    TLRPC.TL_message e0 = en7Var.e0(i9, j7);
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
                        SQLiteDatabase sQLiteDatabase2 = en7Var.b;
                        SQLitePreparedStatement executeFast = i10 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                        try {
                            executeFast.requery();
                            NativeByteBuffer c = cb7.c(e0);
                            if (c != null) {
                                executeFast.bindByteBuffer(1, c);
                            } else {
                                executeFast.bindNull(1);
                            }
                            executeFast.bindInteger(2, i9);
                            executeFast.bindLong(3, j7);
                            executeFast.step();
                            executeFast.dispose();
                            en7Var.b.commitTransaction();
                            if (c != null) {
                                c.reuse();
                            }
                            i10++;
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            try {
                                en7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase3 = en7Var.b;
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
                                sQLiteDatabase = en7Var.b;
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
                            sQLiteDatabase = en7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    SQLiteDatabase sQLiteDatabase4 = en7Var.b;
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
                en7 en7Var2 = (en7) this.d;
                long j8 = this.b;
                int i11 = this.c;
                TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong = (TLRPC.TL_updates_channelDifferenceTooLong) this.e;
                mf7 mf7Var = (mf7) this.f;
                long j9 = -j8;
                try {
                    try {
                        i = 0;
                        queryFinalized = en7Var2.b.queryFinalized("SELECT pinned FROM dialogs WHERE did = " + j9, new Object[0]);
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
                    en7Var2.b.executeFast("DELETE FROM chat_pinned_count WHERE uid = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("DELETE FROM bot_keyboard WHERE uid = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("UPDATE media_counts_v2 SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("DELETE FROM messages_holes WHERE uid = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("DELETE FROM media_holes_v2 WHERE uid = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("DELETE FROM topics WHERE did = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("DELETE FROM media_topics WHERE uid = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("DELETE FROM media_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j9).stepThis().dispose();
                    en7Var2.b.executeFast("DELETE FROM messages_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    uz6 mediaDataController = en7Var2.getMediaDataController();
                    mediaDataController.getClass();
                    bm.g3(new sx6(mediaDataController, j9, (byte) 0));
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
                        en7Var2.i1(tL_messages_dialogs, 0);
                        en7Var2.W1(j9, j8, new ArrayList(), null);
                        boolean z4 = z2;
                        try {
                            try {
                                kx6 kx6Var = new kx6((Object) en7Var2, j9, (Object) tL_updates_channelDifferenceTooLong, (byte) 18);
                                en7Var2 = en7Var2;
                                bm.g3(kx6Var);
                                if (z4) {
                                    i2 = i11;
                                    if (i2 == 1) {
                                        en7Var2.getMessagesController().E(j8, true);
                                    } else {
                                        en7Var2.getMessagesController().B0(j8, false);
                                    }
                                } else {
                                    i2 = i11;
                                }
                                z = true;
                                if (i2 != 1) {
                                    try {
                                        sbc sbcVar = en7Var2.getMessagesController().j4;
                                        sbcVar.getClass();
                                        bm.g3(new mr2((Object) sbcVar, j8, z, (byte) 4));
                                    } catch (Exception e4) {
                                        e = e4;
                                        sQLiteCursor = null;
                                        try {
                                            en7Var2.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            mf7Var.run();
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
                                en7Var2 = en7Var2;
                                z = true;
                                sQLiteCursor = null;
                                en7Var2.p(e, z);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                mf7Var.run();
                                return;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            en7Var2 = en7Var2;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    en7Var2.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    mf7Var.run();
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                mf7Var.run();
                return;
            case 8:
                a();
                return;
            case 9:
                y2b y2bVar = (y2b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                String str2 = (String) this.f;
                int i12 = this.c;
                long j10 = this.b;
                y2bVar.run();
                l38.x(tL_starGiftUnique, wi6.a0(null, null, 2131749546, str2), null);
                String str3 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                bm.h3(new uw1(i12, 0, j10, str3, true), l38.b[0]);
                return;
            case 10:
                pia piaVar = (pia) this.d;
                fc7 fc7Var = (fc7) this.e;
                TLRPC.Message message2 = (TLRPC.Message) this.f;
                long j11 = this.b;
                int i13 = this.c;
                int i1 = fc7Var.i1();
                fc7Var.k = message2;
                fc7Var.M1 = true;
                xw7 notificationCenter = piaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i1);
                Integer valueOf2 = Integer.valueOf(message2.id);
                Long valueOf3 = Long.valueOf(j11);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message2, valueOf3, 0L, 0, bool);
                piaVar.getNotificationCenter().k(22, Integer.valueOf(i1), Integer.valueOf(message2.id), message2, Long.valueOf(j11), 0L, 0, bool);
                piaVar.c0(i13);
                piaVar.h0(i13, false);
                return;
            case 11:
                l61 l61Var = (l61) this.d;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.e;
                int i14 = this.c;
                ry0[] ry0VarArr = (ry0[]) this.f;
                long j12 = this.b;
                l61Var.setLoading(true);
                TLMethod_payments_fulfillStarsSubscription tLMethod_payments_fulfillStarsSubscription = new TLMethod_payments_fulfillStarsSubscription();
                tLMethod_payments_fulfillStarsSubscription.subscription_id = starsSubscription.id;
                tLMethod_payments_fulfillStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i14).sendRequest(tLMethod_payments_fulfillStarsSubscription, new ah((Object) l61Var, (Object) ry0VarArr, i14, j12, (byte) 6));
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
                    lfd.a.execute(new fr9(zVar, j13, (byte) 11));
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

    public /* synthetic */ h00(dr0 dr0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = dr0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public /* synthetic */ h00(Context context, int i, h05 h05Var, long j, g35 g35Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = h05Var;
        this.b = j;
        this.f = g35Var;
    }

    public /* synthetic */ h00(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ h00(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ h00(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public /* synthetic */ h00(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
