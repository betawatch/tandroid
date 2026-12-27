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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k10(wpa wpaVar, vh7 vh7Var, TLRPC.Message message, long j, int i) {
        this.a = (byte) 10;
        this.d = wpaVar;
        this.e = vh7Var;
        this.f = message;
        this.b = j;
        this.c = i;
    }

    private final void a() {
        SQLitePreparedStatement executeFast;
        boolean z;
        at7 at7Var = (at7) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        int i = this.c;
        long j = this.b;
        fv6 fv6Var = at7Var.N;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                at7Var.b.beginTransaction();
                executeFast = at7Var.b.executeFast("UPDATE dialogs SET folder_id = ?, pinned = ? WHERE did = ?");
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
                    j3c j3cVar = (j3c) arrayList.get(i2);
                    long n = dm3.n(j3cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, j3cVar.folder_id);
                    if (j3cVar.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, n);
                    executeFast.step();
                    fv6Var.l(n);
                }
            } else if (arrayList2 != null) {
                int size2 = arrayList2.size();
                z = false;
                for (int i3 = 0; i3 < size2; i3++) {
                    m4c m4cVar = (m4c) arrayList2.get(i3);
                    long m = dm3.m(m4cVar.peer);
                    executeFast.requery();
                    executeFast.bindInteger(1, m4cVar.folder_id);
                    if (m4cVar.folder_id == 1) {
                        z = true;
                    }
                    executeFast.bindInteger(2, 0);
                    executeFast.bindLong(3, m);
                    executeFast.step();
                    fv6Var.l(m);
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
            at7Var.b.commitTransaction();
            if (!z) {
                at7Var.m(1);
            }
            at7Var.y1(false);
            SQLiteDatabase sQLiteDatabase = at7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            e = e2;
            sQLitePreparedStatement = executeFast;
            at7Var.p(e, true);
            SQLiteDatabase sQLiteDatabase2 = at7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th2) {
            th = th2;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = at7Var.b;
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
        npb npbVar = (npb) this.d;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.f;
        int i = npbVar.a;
        HashSet hashSet = npbVar.t;
        int i2 = this.c;
        if (tLObject != null) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            kq7.w1(i).q4(tL_stories_stories.users, false);
            kq7.w1(i).j4(tL_stories_stories.chats, false);
            for (int i3 = 0; i3 < tL_stories_stories.stories.size(); i3++) {
                if (tL_stories_stories.stories.get(i3).id == i2) {
                    storyItem = tL_stories_stories.stories.get(i3);
                    break;
                }
            }
        }
        storyItem = null;
        npbVar.W.remove(str);
        long j = this.b;
        if (storyItem != null) {
            storyItem.dialogId = j;
            jfc jfcVar = new jfc();
            jfcVar.peer = kq7.w1(i).C1(j);
            jfcVar.story = storyItem;
            npbVar.b0(jfcVar);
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
        npbVar.l.edit().putStringSet("unsupported_stories_checked", hashSet).apply();
    }

    private final void c() {
        qnd qndVar = (qnd) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        fv6 fv6Var = qndVar.l;
        fv6 fv6Var2 = qndVar.k;
        fv6 fv6Var3 = qndVar.j;
        if (this.c == qndVar.c) {
            long j = this.b;
            fv6Var3.k(j, arrayList);
            fv6Var2.k(j, arrayList2);
            ArrayList arrayList3 = (ArrayList) fv6Var.f(j);
            fv6Var.l(j);
            if (j == qndVar.d) {
                ta7 ta7Var = qndVar.b;
                if (j != 0) {
                    ArrayList arrayList4 = (ArrayList) fv6Var3.f(j);
                    ArrayList arrayList5 = (ArrayList) fv6Var2.f(j);
                    if (arrayList4 != null && !arrayList4.isEmpty() && arrayList5 != null) {
                        ta7Var.v0(arrayList5);
                        ga7 ga7Var = (ga7) ta7Var.b;
                        if (dm3.D(j)) {
                            TLRPC.User user = (TLRPC.User) qndVar.h.f(j);
                            ga7Var.a.setQueueTitle(user != null ? b03.m(0, user.first_name, user.last_name) : "DELETED USER");
                        } else {
                            TLRPC.Chat chat = (TLRPC.Chat) qndVar.i.f(-j);
                            ga7Var.a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                        }
                        vh7 vh7Var = (vh7) arrayList4.get(0);
                        bl3 bl3Var = new bl3((byte) 21);
                        bl3Var.V((long) (vh7Var.P0() * 1000.0d));
                        bl3Var.X("android.media.metadata.ARTIST", vh7Var.A1(true));
                        bl3Var.X("android.media.metadata.TITLE", vh7Var.C1(true));
                        ta7Var.t0(new MediaMetadataCompat((Bundle) bl3Var.b));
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
                new fna((Context) this.d, this.c, ((d55) this.e).d, null, this.b, (d85) this.f, false, false).show();
                return;
            case 1:
                qs0 qs0Var = (qs0) this.d;
                long[] jArr = (long[]) this.e;
                long j = this.b;
                int i3 = this.c;
                Runnable runnable = (Runnable) this.f;
                for (long j2 : jArr) {
                    at7 messagesStorage = qs0Var.getMessagesStorage();
                    messagesStorage.getClass();
                    messagesStorage.K(new qr7(messagesStorage, i3, j, j2, (byte) 4));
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
                    kq7.w1(i5).q4(starsStatus.users, false);
                    kq7.w1(i5).j4(starsStatus.chats, false);
                    arrayListArr[i4].addAll(starsStatus.history);
                    zArr2[i4] = !arrayListArr[i4].isEmpty() || zArr2[i4];
                    boolean[] zArr3 = aw0Var.e;
                    boolean z3 = (starsStatus.flags & 1) == 0;
                    zArr3[i4] = z3;
                    aw0Var.c[i4] = z3 ? null : starsStatus.next_offset;
                    e38.f(i5).k(e38.J3, Long.valueOf(j3));
                    return;
                }
                return;
            case 3:
                wf2 wf2Var = (wf2) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.f;
                long j4 = this.b;
                je0[] je0VarArr = wf2Var.t7;
                if (user != null) {
                    je0VarArr[i6].q(user);
                    wf2Var.s7[i6].T(user, wf2Var.t7[i6], null);
                    return;
                } else if (chat == null) {
                    je0VarArr[i6].j(j4, "", "", null);
                    return;
                } else {
                    je0VarArr[i6].p(chat);
                    wf2Var.s7[i6].T(chat, wf2Var.t7[i6], null);
                    return;
                }
            case 4:
                qhe qheVar = (qhe) this.d;
                int i7 = this.c;
                long j5 = this.b;
                e eVar = (e) this.e;
                h98 h98Var = (h98) this.f;
                qheVar.a(Boolean.TRUE);
                x51.Y().Q(R.raw.contact_check, 36, qo6.M0(2131749167, null)).j();
                nd5.a(i7, j5, System.currentTimeMillis() + 180000, 0, new kt2(qheVar, eVar, i7, h98Var));
                return;
            case 5:
                byte b = 5;
                byte b2 = 4;
                q57 q57Var = (q57) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                int i8 = this.c;
                qhe qheVar2 = (qhe) this.f;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.TL_messages_allStickers) {
                    q57Var.u1(i8, (TLRPC.TL_messages_allStickers) tLObject2, new eq0(qheVar2, b2));
                    return;
                } else {
                    q57Var.C1(i8, null, false, (int) (System.currentTimeMillis() / 1000), j6, new eq0(qheVar2, b));
                    return;
                }
            case 6:
                at7 at7Var = (at7) this.d;
                int i9 = this.c;
                long j7 = this.b;
                TLRPC.Message message = (TLRPC.Message) this.e;
                String str = (String) this.f;
                try {
                    at7Var.b.beginTransaction();
                    TLRPC.TL_message f0 = at7Var.f0(i9, j7);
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
                        SQLiteDatabase sQLiteDatabase2 = at7Var.b;
                        SQLitePreparedStatement executeFast = i10 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                        try {
                            executeFast.requery();
                            NativeByteBuffer c = tg7.c(f0);
                            if (c != null) {
                                executeFast.bindByteBuffer(1, c);
                            } else {
                                executeFast.bindNull(1);
                            }
                            executeFast.bindInteger(2, i9);
                            executeFast.bindLong(3, j7);
                            executeFast.step();
                            executeFast.dispose();
                            at7Var.b.commitTransaction();
                            if (c != null) {
                                c.reuse();
                            }
                            i10++;
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            try {
                                at7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase3 = at7Var.b;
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
                                sQLiteDatabase = at7Var.b;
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
                            sQLiteDatabase = at7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    SQLiteDatabase sQLiteDatabase4 = at7Var.b;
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
                at7 at7Var2 = (at7) this.d;
                long j8 = this.b;
                int i11 = this.c;
                TLRPC.TL_updates_channelDifferenceTooLong tL_updates_channelDifferenceTooLong = (TLRPC.TL_updates_channelDifferenceTooLong) this.e;
                bl7 bl7Var = (bl7) this.f;
                long j9 = -j8;
                try {
                    try {
                        i = 0;
                        queryFinalized = at7Var2.b.queryFinalized("SELECT pinned FROM dialogs WHERE did = " + j9, new Object[0]);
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
                    at7Var2.b.executeFast("DELETE FROM chat_pinned_count WHERE uid = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("DELETE FROM bot_keyboard WHERE uid = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE uid = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("UPDATE media_counts_v2 SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("DELETE FROM messages_holes WHERE uid = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("DELETE FROM media_holes_v2 WHERE uid = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("DELETE FROM topics WHERE did = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("DELETE FROM media_topics WHERE uid = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("DELETE FROM media_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j9).stepThis().dispose();
                    at7Var2.b.executeFast("DELETE FROM messages_holes_topics WHERE uid = " + j9).stepThis().dispose();
                    q57 mediaDataController = at7Var2.getMediaDataController();
                    mediaDataController.getClass();
                    an.h3(new n37(mediaDataController, j9, (byte) 0));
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
                        at7Var2.j1(tL_messages_dialogs, 0);
                        at7Var2.X1(j9, j8, new ArrayList(), null);
                        boolean z4 = z2;
                        try {
                            try {
                                zo6 zo6Var = new zo6((Object) at7Var2, j9, (Object) tL_updates_channelDifferenceTooLong, (byte) 20);
                                at7Var2 = at7Var2;
                                an.h3(zo6Var);
                                if (z4) {
                                    i2 = i11;
                                    if (i2 == 1) {
                                        at7Var2.getMessagesController().E(j8, true);
                                    } else {
                                        at7Var2.getMessagesController().C0(j8, false);
                                    }
                                } else {
                                    i2 = i11;
                                }
                                z = true;
                                if (i2 != 1) {
                                    try {
                                        u2e u2eVar = at7Var2.getMessagesController().m4;
                                        u2eVar.getClass();
                                        an.h3(new ot2((Object) u2eVar, j8, z, (byte) 6));
                                    } catch (Exception e4) {
                                        e = e4;
                                        sQLiteCursor = null;
                                        try {
                                            at7Var2.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            bl7Var.run();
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
                                at7Var2 = at7Var2;
                                z = true;
                                sQLiteCursor = null;
                                at7Var2.p(e, z);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                bl7Var.run();
                                return;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            at7Var2 = at7Var2;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        z = true;
                    }
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    at7Var2.p(e, z);
                    if (sQLiteCursor != null) {
                    }
                    bl7Var.run();
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                bl7Var.run();
                return;
            case 8:
                a();
                return;
            case 9:
                mab mabVar = (mab) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                String str2 = (String) this.f;
                int i12 = this.c;
                long j10 = this.b;
                mabVar.run();
                u98.x(tL_starGiftUnique, qo6.a0(null, null, 2131749516, str2), null);
                String str3 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                an.i3(new ty1(i12, 0, j10, str3, true), u98.b[0]);
                return;
            case 10:
                wpa wpaVar = (wpa) this.d;
                vh7 vh7Var = (vh7) this.e;
                TLRPC.Message message2 = (TLRPC.Message) this.f;
                long j11 = this.b;
                int i13 = this.c;
                int i1 = vh7Var.i1();
                vh7Var.k = message2;
                vh7Var.M1 = true;
                e38 notificationCenter = wpaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i1);
                Integer valueOf2 = Integer.valueOf(message2.id);
                Long valueOf3 = Long.valueOf(j11);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message2, valueOf3, 0L, 0, bool);
                wpaVar.getNotificationCenter().k(22, Integer.valueOf(i1), Integer.valueOf(message2.id), message2, Long.valueOf(j11), 0L, 0, bool);
                wpaVar.c0(i13);
                wpaVar.h0(i13, false);
                return;
            case 11:
                z71 z71Var = (z71) this.d;
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) this.e;
                int i14 = this.c;
                d01[] d01VarArr = (d01[]) this.f;
                long j12 = this.b;
                z71Var.setLoading(true);
                ldd lddVar = new ldd();
                lddVar.subscription_id = starsSubscription.id;
                lddVar.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i14).sendRequest(lddVar, new ai((Object) z71Var, (Object) d01VarArr, i14, j12, (byte) 6));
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
                    h8f.a.execute(new l6a(zVar, j13, (byte) 13));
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

    public /* synthetic */ k10(Context context, int i, d55 d55Var, long j, d85 d85Var) {
        this.a = (byte) 0;
        this.d = context;
        this.c = i;
        this.e = d55Var;
        this.b = j;
        this.f = d85Var;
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
