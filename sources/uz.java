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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ uz(cda cdaVar, s87 s87Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 11;
        this.d = cdaVar;
        this.e = s87Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        oj7 oj7Var = (oj7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        zl6 zl6Var = oj7Var.K;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                oj7Var.b.beginTransaction();
                executeFast = oj7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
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
                    long n = uh3.n(tL_folderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_folderPeer.folder_id);
                    if (tL_folderPeer.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    zl6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.TL_inputFolderPeer tL_inputFolderPeer = (TLRPC.TL_inputFolderPeer) arrayList2.get(i3);
                    long m = uh3.m(tL_inputFolderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_inputFolderPeer.folder_id);
                    if (tL_inputFolderPeer.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    zl6Var.l(m);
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
            oj7Var.b.commitTransaction();
            if (!z) {
                oj7Var.m(1);
            }
            oj7Var.u1(false);
            SQLiteDatabase sQLiteDatabase = oj7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            oj7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = oj7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = oj7Var.b;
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
        a61 a61Var = (a61) this.d;
        TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.e;
        ky0[] ky0VarArr = (ky0[]) this.f;
        a61Var.setLoading(true);
        TL_stars.TL_fulfillStarsSubscription tL_fulfillStarsSubscription = new TL_stars.TL_fulfillStarsSubscription();
        tL_fulfillStarsSubscription.subscription_id = starsSubscription.id;
        tL_fulfillStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
        int i = this.c;
        ConnectionsManager.getInstance(i).sendRequest(tL_fulfillStarsSubscription, new ng((Object) a61Var, (Object) ky0VarArr, i, this.b, (byte) 6));
    }

    private final void c() {
        TL_stories.StoryItem storyItem;
        wbb wbbVar = (wbb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = wbbVar.a;
        HashSet hashSet = wbbVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            yg7.s1(i).i4(tL_stories_stories.users, false);
            yg7.s1(i).b4(tL_stories_stories.chats, false);
            for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                if (tL_stories_stories.stories.get(i3).id == i2) {
                    storyItem = tL_stories_stories.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        wbbVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            TL_stories.TL_updateStory tL_updateStory = new TL_stories.TL_updateStory();
            tL_updateStory.peer = yg7.s1(i).y1(j);
            tL_updateStory.story = storyItem;
            wbbVar.b0(tL_updateStory);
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
        wbbVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void d() {
        aqb aqbVar = (aqb) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        zl6 zl6Var = aqbVar.l;
        zl6 zl6Var2 = aqbVar.k;
        zl6 zl6Var3 = aqbVar.j;
        if (this.c == aqbVar.c) {
            long j = this.b;
            zl6Var3.k(j, arrayList);
            zl6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) zl6Var.f(j);
            zl6Var.l(j);
            if (j == aqbVar.d) {
                n17 n17Var = aqbVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) zl6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) zl6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        n17Var.v0(arrayList5);
                        a17 a17Var = (a17) n17Var.b;
                        if (uh3.D(j)) {
                            TLRPC.User user = (TLRPC.User) aqbVar.h.f(j);
                            a17Var.a.setQueueTitle(user != null ? ix2.m(0, user.first_name, user.last_name) : "DELETED USER");
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) aqbVar.i.f(-j);
                            a17Var.a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                        }
                        s87 s87Var = (s87) arrayList4.get(0);
                        nz3 nz3Var = new nz3((byte) 20);
                        nz3Var.H((long) (s87Var.L0() * 1000.0d));
                        nz3Var.K("android.media.metadata.ARTIST", s87Var.w1(true));
                        nz3Var.K("android.media.metadata.TITLE", s87Var.y1(true));
                        n17Var.s0(new MediaMetadataCompat((Bundle) nz3Var.b));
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

    /* JADX WARN: Removed duplicated region for block: B:142:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x042d  */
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
        switch (this.a) {
            case 0:
                new kaa((Context) this.d, this.c, ((sy4) this.e).d, null, this.b, (m05) this.f, false, false).show();
                return;
            case 1:
                tq0 tq0Var = (tq0) this.d;
                long[] jArr = (long[]) this.e;
                long j = this.b;
                int i2 = this.c;
                Runnable runnable = (Runnable) this.f;
                for (long j2 : jArr) {
                    oj7 messagesStorage = tq0Var.getMessagesStorage();
                    messagesStorage.getClass();
                    messagesStorage.J(new ei7(messagesStorage, i2, j, j2, (byte) 4));
                }
                ol.d3(runnable);
                return;
            case 2:
                iu0 iu0Var = (iu0) this.d;
                hu0 hu0Var = (hu0) this.e;
                int i3 = this.c;
                TLObject tLObject = (TLObject) this.f;
                long j3 = this.b;
                int i4 = iu0Var.a;
                boolean[] zArr = hu0Var.d;
                boolean[] zArr2 = hu0Var.b;
                ArrayList[] arrayListArr = hu0Var.a;
                zArr[i3] = false;
                if (tLObject instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                    yg7.s1(i4).i4(starsStatus.users, false);
                    yg7.s1(i4).b4(starsStatus.chats, false);
                    arrayListArr[i3].addAll(starsStatus.history);
                    zArr2[i3] = !arrayListArr[i3].isEmpty() || zArr2[i3];
                    boolean[] zArr3 = hu0Var.e;
                    boolean z3 = (starsStatus.flags & 1) == 0;
                    zArr3[i3] = z3;
                    hu0Var.c[i3] = z3 ? null : starsStatus.next_offset;
                    ds7.f(i4).k(ds7.E3, Long.valueOf(j3));
                    return;
                }
                return;
            case 3:
                ld2 ld2Var = (ld2) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i5 = this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.f;
                long j4 = this.b;
                oc0[] oc0VarArr = ld2Var.o7;
                if (user != null) {
                    oc0VarArr[i5].q(user);
                    ld2Var.n7[i5].U(user, ld2Var.o7[i5], null);
                    return;
                } else if (chat == null) {
                    oc0VarArr[i5].j(j4, "", "", null);
                    return;
                } else {
                    oc0VarArr[i5].p(chat);
                    ld2Var.n7[i5].U(chat, ld2Var.o7[i5], null);
                    return;
                }
            case 4:
                mxa mxaVar = (mxa) this.d;
                int i6 = this.c;
                long j5 = this.b;
                e eVar = (e) this.e;
                r46 r46Var = (r46) this.f;
                mxaVar.a(Boolean.TRUE);
                b41.Y().Q(R.raw.contact_check, 36, of6.M0(2131749271, null)).j();
                i55.a(i6, j5, System.currentTimeMillis() + 180000, 0, new pq2(mxaVar, eVar, i6, r46Var));
                return;
            case 5:
                byte b = 5;
                byte b2 = 4;
                gw6 gw6Var = (gw6) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                int i7 = this.c;
                pic picVar = (pic) this.f;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.TL_messages_allStickers) {
                    gw6Var.t1(i7, (TLRPC.TL_messages_allStickers) tLObject2, new go0(picVar, b2));
                    return;
                } else {
                    gw6Var.B1(i7, null, false, (int) (System.currentTimeMillis() / 1000), j6, new go0(picVar, b));
                    return;
                }
            case 6:
                oj7 oj7Var = (oj7) this.d;
                int i8 = this.c;
                long j7 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.e;
                String str = (String) this.f;
                try {
                    oj7Var.b.beginTransaction();
                    TLRPC.TL_message e0 = oj7Var.e0(i8, j7);
                    e0.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                    e0.voiceTranscriptionRated = message.voiceTranscriptionRated;
                    e0.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                    e0.voiceTranscriptionForce = message.voiceTranscriptionForce;
                    e0.voiceTranscriptionId = message.voiceTranscriptionId;
                    e0.voiceTranscription = str;
                    e0.voiceTranscriptionLocal = message.voiceTranscriptionLocal;
                    e0.voiceTranscriptionWords = message.voiceTranscriptionWords;
                    int i9 = 0;
                    while (i9 < 2) {
                        SQLiteDatabase sQLiteDatabase2 = oj7Var.b;
                        SQLitePreparedStatement executeFast = i9 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                        try {
                            executeFast.requery();
                            NativeByteBuffer c = p77.c(e0);
                            if (c != null) {
                                executeFast.bindByteBuffer(1, c);
                            } else {
                                executeFast.bindNull(1);
                            }
                            executeFast.bindInteger(2, i8);
                            executeFast.bindLong(3, j7);
                            executeFast.step();
                            executeFast.dispose();
                            oj7Var.b.commitTransaction();
                            if (c != null) {
                                c.reuse();
                            }
                            i9++;
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            try {
                                oj7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase3 = oj7Var.b;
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
                                sQLiteDatabase = oj7Var.b;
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
                            sQLiteDatabase = oj7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    SQLiteDatabase sQLiteDatabase4 = oj7Var.b;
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
                oj7 oj7Var2 = (oj7) this.d;
                long j8 = this.b;
                int i10 = this.c;
                TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong = (TLRPC.TL_updates_channelDifferenceTooLong) this.e;
                vb7 vb7Var = (vb7) this.f;
                long j9 = -j8;
                try {
                    try {
                        i = 0;
                        queryFinalized = oj7Var2.b.queryFinalized("SELECT pinned FROM dialogs WHERE did = " + j9, new Object[0]);
                    } catch (Exception e3) {
                        e = e3;
                        z = true;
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
                        z2 = i10 != 0;
                    }
                    queryFinalized.dispose();
                    oj7Var2.b.executeFast("DELETE FROM chat_pinned_count WHERE uid = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("DELETE FROM bot_keyboard WHERE uid = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("UPDATE media_counts_v2 SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("DELETE FROM messages_holes WHERE uid = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("DELETE FROM media_holes_v2 WHERE uid = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("DELETE FROM topics WHERE did = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("DELETE FROM media_topics WHERE uid = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("DELETE FROM media_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j9).stepThis().dispose();
                    oj7Var2.b.executeFast("DELETE FROM messages_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    gw6 mediaDataController = oj7Var2.getMediaDataController();
                    mediaDataController.getClass();
                    ol.d3(new hu6(mediaDataController, j9, (byte) 0));
                    TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                    tL_messages_dialogs.chats.addAll(tL_updates_channelDifferenceTooLong.chats);
                    tL_messages_dialogs.users.addAll(tL_updates_channelDifferenceTooLong.users);
                    tL_messages_dialogs.messages.addAll(tL_updates_channelDifferenceTooLong.messages);
                    TLRPC.Dialog dialog = tL_updates_channelDifferenceTooLong.dialog;
                    dialog.id = j9;
                    z = true;
                    try {
                        dialog.flags = 1;
                        dialog.notify_settings = null;
                        dialog.pinned = i != 0;
                        dialog.pinnedNum = i;
                        tL_messages_dialogs.dialogs.add(dialog);
                        oj7Var2.f1(tL_messages_dialogs, 0);
                        try {
                            oj7Var2.T1(j9, j8, new ArrayList(), null);
                        } catch (Exception e4) {
                            e = e4;
                            z = true;
                            oj7Var2 = oj7Var2;
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                    try {
                        ol.d3(new yt6((Object) oj7Var2, j9, (Object) tL_updates_channelDifferenceTooLong, (byte) 18));
                        if (z2) {
                            if (i10 == 1) {
                                oj7Var2.getMessagesController().E(j8, true);
                            } else {
                                oj7Var2.getMessagesController().B0(j8, false);
                            }
                        }
                        if (i10 != 1) {
                            p4c p4cVar = oj7Var2.getMessagesController().h4;
                            p4cVar.getClass();
                            z = true;
                            ol.d3(new tq2((Object) p4cVar, j8, z, (byte) 4));
                        }
                    } catch (Exception e6) {
                        e = e6;
                        z = true;
                        sQLiteCursor = null;
                        try {
                            oj7Var2.p(e, z);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            vb7Var.run();
                            return;
                        } catch (Throwable th5) {
                            th = th5;
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            throw th;
                        }
                    }
                } catch (Exception e7) {
                    e = e7;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    oj7Var2.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    vb7Var.run();
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                vb7Var.run();
                return;
            case 8:
                a();
                return;
            case 9:
                nxa nxaVar = (nxa) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j10 = this.b;
                String str2 = (String) this.f;
                int i11 = this.c;
                nxaVar.run();
                fy7.v(tL_starGiftUnique, j10 != 0 ? of6.a0(null, null, 2131749610, str2, uh3.r(i11, j10)) : of6.a0(null, null, 2131749611, str2));
                return;
            case 10:
                axa axaVar = (axa) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.e;
                String str3 = (String) this.f;
                int i12 = this.c;
                long j11 = this.b;
                axaVar.run();
                fy7.v(tL_starGiftUnique2, of6.a0(null, null, 2131749605, str3));
                String str4 = tL_starGiftUnique2.slug;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                ol.e3(new vw1(i12, 0, j11, str4, true), fy7.b[0]);
                return;
            case 11:
                cda cdaVar = (cda) this.d;
                s87 s87Var = (s87) this.e;
                TLRPC.Message message2 = (TLRPC.Message) this.f;
                long j12 = this.b;
                int i13 = this.c;
                int e1 = s87Var.e1();
                s87Var.k = message2;
                s87Var.M1 = true;
                ds7 notificationCenter = cdaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(e1);
                Integer valueOf2 = Integer.valueOf(message2.id);
                Long valueOf3 = Long.valueOf(j12);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message2, valueOf3, 0L, 0, bool);
                cdaVar.getNotificationCenter().k(22, Integer.valueOf(e1), Integer.valueOf(message2.id), message2, Long.valueOf(j12), 0L, 0, bool);
                cdaVar.c0(i13);
                cdaVar.h0(i13, false);
                return;
            case 12:
                b();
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
                int i14 = this.c;
                String str5 = (String) this.e;
                String str6 = (String) this.f;
                if (zVar.A) {
                    o7d.a.execute(new gwa(zVar, j13, (byte) 9));
                    return;
                }
                zVar.v = j13;
                int i15 = zVar.M;
                if (i15 != i14 && i15 > 0) {
                    zVar.c.m(j13, i15 / zVar.l);
                }
                if (!zVar.H.equals(str5)) {
                    zVar.c.i(j13, zVar.H.getBytes(StandardCharsets.UTF_8));
                }
                if (zVar.k != null && !zVar.k.equals(str6)) {
                    zVar.c.h(j13, zVar.k.getBytes(StandardCharsets.UTF_8));
                }
                zVar.I = true;
                zVar.c.l(j13, zVar.L);
                zVar.e();
                return;
        }
    }

    public /* synthetic */ uz(tq0 tq0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = tq0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public /* synthetic */ uz(nxa nxaVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, String str, int i) {
        this.a = (byte) 9;
        this.d = nxaVar;
        this.e = tL_starGiftUnique;
        this.b = j;
        this.f = str;
        this.c = i;
    }

    public /* synthetic */ uz(Context context, int i, sy4 sy4Var, long j, m05 m05Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = sy4Var;
        this.b = j;
        this.f = m05Var;
    }

    public /* synthetic */ uz(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ uz(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ uz(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public /* synthetic */ uz(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
