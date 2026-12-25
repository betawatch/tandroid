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
import org.telegram.tlgen.TLMethod_payments_fulfillStarsSubscription;
import org.telegram.ui.ActionBar.e;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class m10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ m10(epa epaVar, qh7 qh7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 10;
        this.d = epaVar;
        this.e = qh7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        qs7 qs7Var = (qs7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        jv6 jv6Var = qs7Var.N;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                qs7Var.b.beginTransaction();
                executeFast = qs7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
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
                    long n = im3.n(tL_folderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_folderPeer.folder_id);
                    if (tL_folderPeer.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    jv6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.TL_inputFolderPeer tL_inputFolderPeer = (TLRPC.TL_inputFolderPeer) arrayList2.get(i3);
                    long m = im3.m(tL_inputFolderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_inputFolderPeer.folder_id);
                    if (tL_inputFolderPeer.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    jv6Var.l(m);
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
            qs7Var.b.commitTransaction();
            if (!z) {
                qs7Var.m(1);
            }
            qs7Var.x1(false);
            SQLiteDatabase sQLiteDatabase = qs7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            qs7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = qs7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = qs7Var.b;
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
        uob uobVar = (uob) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = uobVar.a;
        HashSet hashSet = uobVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            cq7.w1(i).p4(tL_stories_stories.users, false);
            cq7.w1(i).i4(tL_stories_stories.chats, false);
            for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                if (tL_stories_stories.stories.get(i3).id == i2) {
                    storyItem = tL_stories_stories.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        uobVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            TL_stories.TL_updateStory tL_updateStory = new TL_stories.TL_updateStory();
            tL_updateStory.peer = cq7.w1(i).C1(j);
            tL_updateStory.story = storyItem;
            uobVar.b0(tL_updateStory);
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
        uobVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void c() {
        f3c f3cVar = (f3c) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        jv6 jv6Var = f3cVar.l;
        jv6 jv6Var2 = f3cVar.k;
        jv6 jv6Var3 = f3cVar.j;
        if (this.c == f3cVar.c) {
            long j = this.b;
            jv6Var3.k(j, arrayList);
            jv6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) jv6Var.f(j);
            jv6Var.l(j);
            if (j == f3cVar.d) {
                ma7 ma7Var = f3cVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) jv6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) jv6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        ma7Var.w0(arrayList5);
                        z97 z97Var = (z97) ma7Var.b;
                        if (im3.D(j)) {
                            TLRPC.User user = (TLRPC.User) f3cVar.h.f(j);
                            z97Var.a.setQueueTitle(user != null ? h03.m(0, user.first_name, user.last_name) : "DELETED USER");
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) f3cVar.i.f(-j);
                            z97Var.a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                        }
                        qh7 qh7Var = (qh7) arrayList4.get(0);
                        ci3 ci3Var = new ci3((byte) 23);
                        ci3Var.R0((long) (qh7Var.P0() * 1000.0d));
                        ci3Var.S0("android.media.metadata.ARTIST", qh7Var.A1(true));
                        ci3Var.S0("android.media.metadata.TITLE", qh7Var.C1(true));
                        ma7Var.u0(new MediaMetadataCompat((Bundle) ci3Var.a));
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
                new nma((Context) this.d, this.c, ((g55) this.e).d, null, this.b, (g85) this.f, false, false).show();
                return;
            case 1:
                us0 us0Var = (us0) this.d;
                long[] jArr = (long[]) this.e;
                long j = this.b;
                int i3 = this.c;
                Runnable runnable = (Runnable) this.f;
                for (long j2 : jArr) {
                    qs7 messagesStorage = us0Var.getMessagesStorage();
                    messagesStorage.getClass();
                    messagesStorage.J(new ir7(messagesStorage, i3, j, j2, (byte) 4));
                }
                cn.g3(runnable);
                return;
            case 2:
                fw0 fw0Var = (fw0) this.d;
                ew0 ew0Var = (ew0) this.e;
                int i4 = this.c;
                TLObject tLObject = (TLObject) this.f;
                long j3 = this.b;
                int i5 = fw0Var.a;
                boolean[] zArr = ew0Var.d;
                boolean[] zArr2 = ew0Var.b;
                ArrayList[] arrayListArr = ew0Var.a;
                zArr[i4] = false;
                if (tLObject instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                    cq7.w1(i5).p4(starsStatus.users, false);
                    cq7.w1(i5).i4(starsStatus.chats, false);
                    arrayListArr[i4].addAll(starsStatus.history);
                    zArr2[i4] = !arrayListArr[i4].isEmpty() || zArr2[i4];
                    boolean[] zArr3 = ew0Var.e;
                    boolean z3 = (starsStatus.flags & 1) == 0;
                    zArr3[i4] = z3;
                    ew0Var.c[i4] = z3 ? null : starsStatus.next_offset;
                    v28.f(i5).k(v28.J3, Long.valueOf(j3));
                    return;
                }
                return;
            case 3:
                dg2 dg2Var = (dg2) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.f;
                long j4 = this.b;
                le0[] le0VarArr = dg2Var.t7;
                if (user != null) {
                    le0VarArr[i6].q(user);
                    dg2Var.s7[i6].T(user, dg2Var.t7[i6], null);
                    return;
                } else if (chat == null) {
                    le0VarArr[i6].j(j4, "", "", null);
                    return;
                } else {
                    le0VarArr[i6].p(chat);
                    dg2Var.s7[i6].T(chat, dg2Var.t7[i6], null);
                    return;
                }
            case 4:
                cxc cxcVar = (cxc) this.d;
                int i7 = this.c;
                long j5 = this.b;
                e eVar = (e) this.e;
                p88 p88Var = (p88) this.f;
                cxcVar.a(Boolean.TRUE);
                b61.Y().Q(R.raw.contact_check, 36, uo6.M0(2131749167, null)).j();
                qd5.a(i7, j5, System.currentTimeMillis() + 180000, 0, new qt2(cxcVar, eVar, i7, p88Var));
                return;
            case 5:
                byte b = 5;
                byte b2 = 4;
                i57 i57Var = (i57) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                int i8 = this.c;
                cxc cxcVar2 = (cxc) this.f;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.TL_messages_allStickers) {
                    i57Var.u1(i8, (TLRPC.TL_messages_allStickers) tLObject2, new hq0(cxcVar2, b2));
                    return;
                } else {
                    i57Var.C1(i8, null, false, (int) (System.currentTimeMillis() / 1000), j6, new hq0(cxcVar2, b));
                    return;
                }
            case 6:
                qs7 qs7Var = (qs7) this.d;
                int i9 = this.c;
                long j7 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.e;
                String str = (String) this.f;
                try {
                    qs7Var.b.beginTransaction();
                    TLRPC.TL_message e0 = qs7Var.e0(i9, j7);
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
                        SQLiteDatabase sQLiteDatabase2 = qs7Var.b;
                        SQLitePreparedStatement executeFast = i10 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                        try {
                            executeFast.requery();
                            NativeByteBuffer c = og7.c(e0);
                            if (c != null) {
                                executeFast.bindByteBuffer(1, c);
                            } else {
                                executeFast.bindNull(1);
                            }
                            executeFast.bindInteger(2, i9);
                            executeFast.bindLong(3, j7);
                            executeFast.step();
                            executeFast.dispose();
                            qs7Var.b.commitTransaction();
                            if (c != null) {
                                c.reuse();
                            }
                            i10++;
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            try {
                                qs7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase3 = qs7Var.b;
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
                                sQLiteDatabase = qs7Var.b;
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
                            sQLiteDatabase = qs7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    SQLiteDatabase sQLiteDatabase4 = qs7Var.b;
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
                qs7 qs7Var2 = (qs7) this.d;
                long j8 = this.b;
                int i11 = this.c;
                TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong = (TLRPC.TL_updates_channelDifferenceTooLong) this.e;
                xk7 xk7Var = (xk7) this.f;
                long j9 = -j8;
                try {
                    try {
                        i = 0;
                        queryFinalized = qs7Var2.b.queryFinalized("SELECT pinned FROM dialogs WHERE did = " + j9, new Object[0]);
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
                    qs7Var2.b.executeFast("DELETE FROM chat_pinned_count WHERE uid = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("DELETE FROM bot_keyboard WHERE uid = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("UPDATE media_counts_v2 SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("DELETE FROM messages_holes WHERE uid = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("DELETE FROM media_holes_v2 WHERE uid = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("DELETE FROM topics WHERE did = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("DELETE FROM media_topics WHERE uid = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("DELETE FROM media_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j9).stepThis().dispose();
                    qs7Var2.b.executeFast("DELETE FROM messages_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    i57 mediaDataController = qs7Var2.getMediaDataController();
                    mediaDataController.getClass();
                    cn.g3(new g37(mediaDataController, j9, (byte) 0));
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
                        qs7Var2.i1(tL_messages_dialogs, 0);
                        qs7Var2.W1(j9, j8, new ArrayList(), null);
                        boolean z4 = z2;
                        try {
                            try {
                                dp6 dp6Var = new dp6((Object) qs7Var2, j9, (Object) tL_updates_channelDifferenceTooLong, (byte) 20);
                                qs7Var2 = qs7Var2;
                                cn.g3(dp6Var);
                                if (z4) {
                                    i2 = i11;
                                    if (i2 == 1) {
                                        qs7Var2.getMessagesController().E(j8, true);
                                    } else {
                                        qs7Var2.getMessagesController().C0(j8, false);
                                    }
                                } else {
                                    i2 = i11;
                                }
                                z = true;
                                if (i2 != 1) {
                                    try {
                                        gic gicVar = qs7Var2.getMessagesController().m4;
                                        gicVar.getClass();
                                        cn.g3(new ut2((Object) gicVar, j8, z, (byte) 6));
                                    } catch (Exception e4) {
                                        e = e4;
                                        sQLiteCursor = null;
                                        try {
                                            qs7Var2.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            xk7Var.run();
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
                                qs7Var2 = qs7Var2;
                                z = true;
                                sQLiteCursor = null;
                                qs7Var2.p(e, z);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                xk7Var.run();
                                return;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            qs7Var2 = qs7Var2;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    qs7Var2.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    xk7Var.run();
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                xk7Var.run();
                return;
            case 8:
                a();
                return;
            case 9:
                u9b u9bVar = (u9b) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                String str2 = (String) this.f;
                int i12 = this.c;
                long j10 = this.b;
                u9bVar.run();
                b98.x(tL_starGiftUnique, uo6.a0(null, null, 2131749516, str2), null);
                String str3 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                cn.h3(new yy1(i12, 0, j10, str3, true), b98.b[0]);
                return;
            case 10:
                epa epaVar = (epa) this.d;
                qh7 qh7Var = (qh7) this.e;
                TLRPC.Message message2 = (TLRPC.Message) this.f;
                long j11 = this.b;
                int i13 = this.c;
                int i1 = qh7Var.i1();
                qh7Var.k = message2;
                qh7Var.M1 = true;
                v28 notificationCenter = epaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i1);
                Integer valueOf2 = Integer.valueOf(message2.id);
                Long valueOf3 = Long.valueOf(j11);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message2, valueOf3, 0L, 0, bool);
                epaVar.getNotificationCenter().k(22, Integer.valueOf(i1), Integer.valueOf(message2.id), message2, Long.valueOf(j11), 0L, 0, bool);
                epaVar.c0(i13);
                epaVar.h0(i13, false);
                return;
            case 11:
                d81 d81Var = (d81) this.d;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.e;
                int i14 = this.c;
                h01[] h01VarArr = (h01[]) this.f;
                long j12 = this.b;
                d81Var.setLoading(true);
                TLMethod_payments_fulfillStarsSubscription tLMethod_payments_fulfillStarsSubscription = new TLMethod_payments_fulfillStarsSubscription();
                tLMethod_payments_fulfillStarsSubscription.subscription_id = starsSubscription.id;
                tLMethod_payments_fulfillStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i14).sendRequest(tLMethod_payments_fulfillStarsSubscription, new bi((Object) d81Var, (Object) h01VarArr, i14, j12, (byte) 6));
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
                    snd.a.execute(new t5a(zVar, j13, (byte) 13));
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

    public /* synthetic */ m10(us0 us0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = us0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public /* synthetic */ m10(Context context, int i, g55 g55Var, long j, g85 g85Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = g55Var;
        this.b = j;
        this.f = g85Var;
    }

    public /* synthetic */ m10(Object obj, int i, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ m10(Object obj, long j, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ m10(Object obj, Object obj2, int i, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.f = obj3;
        this.b = j;
    }

    public /* synthetic */ m10(Object obj, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = serializable;
        this.c = i;
        this.b = j;
    }
}
