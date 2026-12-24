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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ m10(eqa eqaVar, fi7 fi7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 10;
        this.d = eqaVar;
        this.e = fi7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        et7 et7Var = (et7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        mv6 mv6Var = et7Var.N;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                et7Var.b.beginTransaction();
                executeFast = et7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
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
                    long n = km3.n(tL_folderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_folderPeer.folder_id);
                    if (tL_folderPeer.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    mv6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.TL_inputFolderPeer tL_inputFolderPeer = (TLRPC.TL_inputFolderPeer) arrayList2.get(i3);
                    long m = km3.m(tL_inputFolderPeer.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, tL_inputFolderPeer.folder_id);
                    if (tL_inputFolderPeer.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    mv6Var.l(m);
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
            et7Var.b.commitTransaction();
            if (!z) {
                et7Var.m(1);
            }
            et7Var.x1(false);
            SQLiteDatabase sQLiteDatabase = et7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            et7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = et7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = et7Var.b;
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
        upb upbVar = (upb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = upbVar.a;
        HashSet hashSet = upbVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            pq7.v1(i).o4(tL_stories_stories.users, false);
            pq7.v1(i).h4(tL_stories_stories.chats, false);
            for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                if (tL_stories_stories.stories.get(i3).id == i2) {
                    storyItem = tL_stories_stories.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        upbVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            TL_stories.TL_updateStory tL_updateStory = new TL_stories.TL_updateStory();
            tL_updateStory.peer = pq7.v1(i).B1(j);
            tL_updateStory.story = storyItem;
            upbVar.b0(tL_updateStory);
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
        upbVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void c() {
        l4c l4cVar = (l4c) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        mv6 mv6Var = l4cVar.l;
        mv6 mv6Var2 = l4cVar.k;
        mv6 mv6Var3 = l4cVar.j;
        if (this.c == l4cVar.c) {
            long j = this.b;
            mv6Var3.k(j, arrayList);
            mv6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) mv6Var.f(j);
            mv6Var.l(j);
            if (j == l4cVar.d) {
                bb7 bb7Var = l4cVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) mv6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) mv6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        bb7Var.w0(arrayList5);
                        oa7 oa7Var = (oa7) bb7Var.b;
                        if (km3.D(j)) {
                            TLRPC.User user = (TLRPC.User) l4cVar.h.f(j);
                            oa7Var.a.setQueueTitle(user != null ? j03.m(0, user.first_name, user.last_name) : "DELETED USER");
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) l4cVar.i.f(-j);
                            oa7Var.a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                        }
                        fi7 fi7Var = (fi7) arrayList4.get(0);
                        ei3 ei3Var = new ei3((byte) 23);
                        ei3Var.R0((long) (fi7Var.P0() * 1000.0d));
                        ei3Var.S0("android.media.metadata.ARTIST", fi7Var.A1(true));
                        ei3Var.S0("android.media.metadata.TITLE", fi7Var.C1(true));
                        bb7Var.u0(new MediaMetadataCompat((Bundle) ei3Var.a));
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
                new nna((Context) this.d, this.c, ((i55) this.e).d, null, this.b, (i85) this.f, false, false).show();
                return;
            case 1:
                vs0 vs0Var = (vs0) this.d;
                long[] jArr = (long[]) this.e;
                long j = this.b;
                int i3 = this.c;
                Runnable runnable = (Runnable) this.f;
                for (long j2 : jArr) {
                    et7 messagesStorage = vs0Var.getMessagesStorage();
                    messagesStorage.getClass();
                    messagesStorage.J(new wr7(messagesStorage, i3, j, j2, (byte) 4));
                }
                cn.g3(runnable);
                return;
            case 2:
                gw0 gw0Var = (gw0) this.d;
                fw0 fw0Var = (fw0) this.e;
                int i4 = this.c;
                TLObject tLObject = (TLObject) this.f;
                long j3 = this.b;
                int i5 = gw0Var.a;
                boolean[] zArr = fw0Var.d;
                boolean[] zArr2 = fw0Var.b;
                ArrayList[] arrayListArr = fw0Var.a;
                zArr[i4] = false;
                if (tLObject instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject;
                    pq7.v1(i5).o4(starsStatus.users, false);
                    pq7.v1(i5).h4(starsStatus.chats, false);
                    arrayListArr[i4].addAll(starsStatus.history);
                    zArr2[i4] = !arrayListArr[i4].isEmpty() || zArr2[i4];
                    boolean[] zArr3 = fw0Var.e;
                    boolean z3 = (starsStatus.flags & 1) == 0;
                    zArr3[i4] = z3;
                    fw0Var.c[i4] = z3 ? null : starsStatus.next_offset;
                    j38.f(i5).k(j38.J3, Long.valueOf(j3));
                    return;
                }
                return;
            case 3:
                eg2 eg2Var = (eg2) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.f;
                long j4 = this.b;
                le0[] le0VarArr = eg2Var.t7;
                if (user != null) {
                    le0VarArr[i6].q(user);
                    eg2Var.s7[i6].T(user, eg2Var.t7[i6], null);
                    return;
                } else if (chat == null) {
                    le0VarArr[i6].j(j4, "", "", null);
                    return;
                } else {
                    le0VarArr[i6].p(chat);
                    eg2Var.s7[i6].T(chat, eg2Var.t7[i6], null);
                    return;
                }
            case 4:
                kyc kycVar = (kyc) this.d;
                int i7 = this.c;
                long j5 = this.b;
                e eVar = (e) this.e;
                m98 m98Var = (m98) this.f;
                kycVar.a(Boolean.TRUE);
                d61.Y().Q(R.raw.contact_check, 36, xo6.M0(2131749164, null)).j();
                ud5.a(i7, j5, System.currentTimeMillis() + 180000, 0, new st2(kycVar, eVar, i7, m98Var));
                return;
            case 5:
                byte b = 5;
                byte b2 = 4;
                x57 x57Var = (x57) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                int i8 = this.c;
                kyc kycVar2 = (kyc) this.f;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.TL_messages_allStickers) {
                    x57Var.u1(i8, (TLRPC.TL_messages_allStickers) tLObject2, new iq0(kycVar2, b2));
                    return;
                } else {
                    x57Var.C1(i8, null, false, (int) (System.currentTimeMillis() / 1000), j6, new iq0(kycVar2, b));
                    return;
                }
            case 6:
                et7 et7Var = (et7) this.d;
                int i9 = this.c;
                long j7 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.e;
                String str = (String) this.f;
                try {
                    et7Var.b.beginTransaction();
                    TLRPC.TL_message e0 = et7Var.e0(i9, j7);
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
                        SQLiteDatabase sQLiteDatabase2 = et7Var.b;
                        SQLitePreparedStatement executeFast = i10 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                        try {
                            executeFast.requery();
                            NativeByteBuffer c = dh7.c(e0);
                            if (c != null) {
                                executeFast.bindByteBuffer(1, c);
                            } else {
                                executeFast.bindNull(1);
                            }
                            executeFast.bindInteger(2, i9);
                            executeFast.bindLong(3, j7);
                            executeFast.step();
                            executeFast.dispose();
                            et7Var.b.commitTransaction();
                            if (c != null) {
                                c.reuse();
                            }
                            i10++;
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            try {
                                et7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase3 = et7Var.b;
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
                                sQLiteDatabase = et7Var.b;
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
                            sQLiteDatabase = et7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    SQLiteDatabase sQLiteDatabase4 = et7Var.b;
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
                et7 et7Var2 = (et7) this.d;
                long j8 = this.b;
                int i11 = this.c;
                TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong = (TLRPC.TL_updates_channelDifferenceTooLong) this.e;
                nl7 nl7Var = (nl7) this.f;
                long j9 = -j8;
                try {
                    try {
                        i = 0;
                        queryFinalized = et7Var2.b.queryFinalized("SELECT pinned FROM dialogs WHERE did = " + j9, new Object[0]);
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
                    et7Var2.b.executeFast("DELETE FROM chat_pinned_count WHERE uid = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("DELETE FROM bot_keyboard WHERE uid = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("UPDATE media_counts_v2 SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("DELETE FROM messages_holes WHERE uid = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("DELETE FROM media_holes_v2 WHERE uid = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("DELETE FROM topics WHERE did = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("DELETE FROM media_topics WHERE uid = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("DELETE FROM media_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j9).stepThis().dispose();
                    et7Var2.b.executeFast("DELETE FROM messages_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    x57 mediaDataController = et7Var2.getMediaDataController();
                    mediaDataController.getClass();
                    cn.g3(new u37(mediaDataController, j9, (byte) 0));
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
                        et7Var2.i1(tL_messages_dialogs, 0);
                        et7Var2.W1(j9, j8, new ArrayList(), null);
                        boolean z4 = z2;
                        try {
                            try {
                                gp6 gp6Var = new gp6((Object) et7Var2, j9, (Object) tL_updates_channelDifferenceTooLong, (byte) 20);
                                et7Var2 = et7Var2;
                                cn.g3(gp6Var);
                                if (z4) {
                                    i2 = i11;
                                    if (i2 == 1) {
                                        et7Var2.getMessagesController().E(j8, true);
                                    } else {
                                        et7Var2.getMessagesController().B0(j8, false);
                                    }
                                } else {
                                    i2 = i11;
                                }
                                z = true;
                                if (i2 != 1) {
                                    try {
                                        qjc qjcVar = et7Var2.getMessagesController().m4;
                                        qjcVar.getClass();
                                        cn.g3(new wt2((Object) qjcVar, j8, z, (byte) 6));
                                    } catch (Exception e4) {
                                        e = e4;
                                        sQLiteCursor = null;
                                        try {
                                            et7Var2.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            nl7Var.run();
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
                                et7Var2 = et7Var2;
                                z = true;
                                sQLiteCursor = null;
                                et7Var2.p(e, z);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                nl7Var.run();
                                return;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            et7Var2 = et7Var2;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    et7Var2.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    nl7Var.run();
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                nl7Var.run();
                return;
            case 8:
                a();
                return;
            case 9:
                tab tabVar = (tab) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                String str2 = (String) this.f;
                int i12 = this.c;
                long j10 = this.b;
                tabVar.run();
                z98.x(tL_starGiftUnique, xo6.a0(null, null, 2131749513, str2), null);
                String str3 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                cn.h3(new az1(i12, 0, j10, str3, true), z98.b[0]);
                return;
            case 10:
                eqa eqaVar = (eqa) this.d;
                fi7 fi7Var = (fi7) this.e;
                TLRPC.Message message2 = (TLRPC.Message) this.f;
                long j11 = this.b;
                int i13 = this.c;
                int i1 = fi7Var.i1();
                fi7Var.k = message2;
                fi7Var.M1 = true;
                j38 notificationCenter = eqaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i1);
                Integer valueOf2 = Integer.valueOf(message2.id);
                Long valueOf3 = Long.valueOf(j11);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message2, valueOf3, 0L, 0, bool);
                eqaVar.getNotificationCenter().k(22, Integer.valueOf(i1), Integer.valueOf(message2.id), message2, Long.valueOf(j11), 0L, 0, bool);
                eqaVar.c0(i13);
                eqaVar.h0(i13, false);
                return;
            case 11:
                f81 f81Var = (f81) this.d;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.e;
                int i14 = this.c;
                i01[] i01VarArr = (i01[]) this.f;
                long j12 = this.b;
                f81Var.setLoading(true);
                TLMethod_payments_fulfillStarsSubscription tLMethod_payments_fulfillStarsSubscription = new TLMethod_payments_fulfillStarsSubscription();
                tLMethod_payments_fulfillStarsSubscription.subscription_id = starsSubscription.id;
                tLMethod_payments_fulfillStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i14).sendRequest(tLMethod_payments_fulfillStarsSubscription, new bi((Object) f81Var, (Object) i01VarArr, i14, j12, (byte) 6));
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
                    cpd.a.execute(new yx9(zVar, j13, (byte) 14));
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

    public /* synthetic */ m10(vs0 vs0Var, long[] jArr, long j, int i, Runnable runnable) {
        this.a = (byte) 1;
        this.d = vs0Var;
        this.e = jArr;
        this.b = j;
        this.c = i;
        this.f = runnable;
    }

    public /* synthetic */ m10(Context context, int i, i55 i55Var, long j, i85 i85Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = i55Var;
        this.b = j;
        this.f = i85Var;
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
