// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class gd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gd7(zk7 zk7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = zk7Var;
        this.d = i;
        this.c = j;
        this.e = tLObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0182  */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        SQLiteCursor sQLiteCursor;
        boolean z;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        long j;
        ArrayList<TLRPC.ReactionCount> arrayList;
        ?? r2;
        SQLiteCursor sQLiteCursor2;
        SQLiteCursor sQLiteCursor3;
        NativeByteBuffer byteBufferValue;
        gd7 gd7Var = this;
        zk7 zk7Var = (zk7) gd7Var.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) gd7Var.e;
        try {
            long e = zk7Var.getUserConfig().e();
            zk7Var.b.beginTransaction();
            long j2 = 0;
            int i = 0;
            TLRPC.TL_messageReactions tL_messageReactions2 = null;
            while (true) {
                sQLiteDatabase2 = zk7Var.b;
                j = gd7Var.c;
                if (i >= 2) {
                    break;
                }
                int i2 = gd7Var.d;
                if (i == 0) {
                    Locale locale = Locale.US;
                    r2 = 0;
                    sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_v2 WHERE mid = " + i2 + " AND uid = " + j, new Object[0]);
                } else {
                    Locale locale2 = Locale.US;
                    r2 = 0;
                    sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE mid = " + i2 + " AND uid = " + j, new Object[0]);
                }
                try {
                    if (!sQLiteCursor2.next() || (byteBufferValue = sQLiteCursor2.byteBufferValue(r2)) == 0) {
                        sQLiteCursor3 = sQLiteCursor2;
                    } else {
                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r2), r2);
                        if (TLdeserialize != null) {
                            sQLiteCursor3 = sQLiteCursor2;
                            try {
                                TLdeserialize.readAttachPath(byteBufferValue, zk7Var.getUserConfig().n);
                                byteBufferValue.reuse();
                                if (tL_messageReactions2 == null) {
                                    TLRPC.TL_messageReactions tL_messageReactions3 = TLdeserialize.reactions;
                                    j2 = ca7.R1(e, TLdeserialize);
                                    tL_messageReactions2 = tL_messageReactions3;
                                }
                                ca7.h6(TLdeserialize, tL_messageReactions);
                                SQLiteDatabase sQLiteDatabase3 = zk7Var.b;
                                SQLitePreparedStatement executeFast = i == 0 ? sQLiteDatabase3.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase3.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                                ca7.s5(TLdeserialize);
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                TLdeserialize.serializeToStream(nativeByteBuffer);
                                executeFast.requery();
                                executeFast.bindByteBuffer(1, nativeByteBuffer);
                                executeFast.bindInteger(2, i2);
                                executeFast.bindLong(3, j);
                                executeFast.step();
                                nativeByteBuffer.reuse();
                                executeFast.dispose();
                                if (e == j) {
                                    zk7Var.b.executeFast("DELETE FROM tag_message_id WHERE mid = " + TLdeserialize.id).stepThis().dispose();
                                    SQLitePreparedStatement executeFast2 = zk7Var.b.executeFast("REPLACE INTO tag_message_id VALUES(?, ?, ?, ?)");
                                    zk7Var.f(executeFast2, TLdeserialize);
                                    executeFast2.dispose();
                                }
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = sQLiteCursor3;
                                z = true;
                                try {
                                    zk7Var.p(e, z);
                                    SQLiteDatabase sQLiteDatabase4 = zk7Var.b;
                                    if (sQLiteDatabase4 != null) {
                                        sQLiteDatabase4.commitTransaction();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    sQLiteDatabase = zk7Var.b;
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.commitTransaction();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                sQLiteCursor = sQLiteCursor3;
                                sQLiteDatabase = zk7Var.b;
                                if (sQLiteDatabase != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                throw th;
                            }
                        } else {
                            sQLiteCursor3 = sQLiteCursor2;
                            byteBufferValue.reuse();
                        }
                    }
                    sQLiteCursor3.dispose();
                    i++;
                    gd7Var = this;
                } catch (Exception e3) {
                    e = e3;
                    sQLiteCursor3 = sQLiteCursor2;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor3 = sQLiteCursor2;
                }
            }
            sQLiteDatabase2.commitTransaction();
            if (j == e && tL_messageReactions2 != null && (arrayList = tL_messageReactions2.results) != null && (!arrayList.isEmpty() || tL_messageReactions == null || !tL_messageReactions.results.isEmpty())) {
                am.f3(new rf7((Object) zk7Var, (Object) tL_messageReactions2, (Object) tL_messageReactions, j2, (byte) 20));
            }
            SQLiteDatabase sQLiteDatabase5 = zk7Var.b;
            if (sQLiteDatabase5 != null) {
                sQLiteDatabase5.commitTransaction();
            }
        } catch (Exception e4) {
            e = e4;
            z = true;
            sQLiteCursor = null;
        } catch (Throwable th4) {
            th = th4;
            sQLiteCursor = null;
        }
    }

    private final void b() {
        TLRPC.Chat Q;
        TLRPC.User j0;
        ifa ifaVar = (ifa) this.b;
        byte[] bArr = (byte[]) this.e;
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        sb.append(j);
        sb.append("_");
        int i = this.d;
        sb.append(i);
        sb.append("_");
        sb.append(Utilities.f(bArr));
        sb.append("_0");
        String sb2 = sb.toString();
        ifaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = ifaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (!fi3.D(j)) {
            long j2 = -j;
            if (ifaVar.getMessagesController().M0(Long.valueOf(j2)) == null && (Q = ifaVar.getMessagesStorage().Q(j2)) != null) {
                ifaVar.getMessagesController().b4(Q, true);
            }
        } else if (ifaVar.getMessagesController().X1(Long.valueOf(j)) == null && (j0 = ifaVar.getMessagesStorage().j0(j)) != null) {
            ifaVar.getMessagesController().j4(j0, true, false);
        }
        TLRPC.TL_messages_getBotCallbackAnswer tL_messages_getBotCallbackAnswer = new TLRPC.TL_messages_getBotCallbackAnswer();
        tL_messages_getBotCallbackAnswer.peer = ifaVar.getMessagesController().j1(j);
        tL_messages_getBotCallbackAnswer.msg_id = i;
        tL_messages_getBotCallbackAnswer.game = false;
        if (bArr != null) {
            tL_messages_getBotCallbackAnswer.flags |= 1;
            tL_messages_getBotCallbackAnswer.data = bArr;
        }
        ifaVar.getConnectionsManager().sendRequest(tL_messages_getBotCallbackAnswer, new fv8(ifaVar, sb2, list, (byte) 12), 2);
        ifaVar.getMessagesController().r3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        msb msbVar = (msb) this.b;
        zk7 zk7Var = (zk7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = zk7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.readAttachPath(byteBufferValue, djc.h(i).n);
                    byteBufferValue.reuse();
                    if (ca7.L3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        ca7 ca7Var = new ca7(i, TLdeserialize, false, true);
                        arrayList.add(ca7Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), ca7Var.z1(true), ca7Var.x1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
        am.f3(new f00((Object) msbVar, i, j, (Object) arrayList, (Object) arrayList2, (byte) 14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v87 */
    /* JADX WARN: Type inference failed for: r1v94, types: [org.telegram.SQLite.SQLitePreparedStatement] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        long[] jArr;
        final long j;
        final long j2;
        long j3;
        ar0 ar0Var;
        int i2;
        long[] jArr2;
        long j4;
        long j5;
        long j6;
        ar0 ar0Var2;
        int i3;
        fr0 fr0Var;
        SQLiteCursor queryFinalized;
        TLRPC.Chat chat;
        NativeByteBuffer byteBufferValue;
        boolean isEmpty;
        SQLiteDatabase sQLiteDatabase;
        SQLitePreparedStatement sQLitePreparedStatement = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte b = 2;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r9 = null;
        r9 = null;
        r9 = null;
        r9 = null;
        SQLiteCursor sQLiteCursor = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        long j7 = this.c;
        int i4 = this.d;
        int i5 = 0;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (sQLitePreparedStatement) {
            case 0:
                TLRPC.TL_sendMessageTextDraftAction tL_sendMessageTextDraftAction = (TLRPC.TL_sendMessageTextDraftAction) obj;
                final fr0 b2 = fr0.b(((li7) obj2).currentAccount);
                ou9 ou9Var = b2.a;
                long j8 = tL_sendMessageTextDraftAction.random_id;
                TLRPC.TL_textWithEntities tL_textWithEntities = tL_sendMessageTextDraftAction.text;
                boolean z = tL_sendMessageTextDraftAction.can_stop;
                boolean z2 = tL_sendMessageTextDraftAction.keep_on_stop;
                StringBuilder sb = new StringBuilder("[BotForum] onDraftNewDraft ");
                long j9 = this.c;
                sb.append(j9);
                sb.append(" ");
                int i6 = this.d;
                sb.append(i6);
                sb.append(" ");
                sb.append(j8);
                lf4.b(sb.toString());
                long j10 = i6;
                LongSparseArray z3 = b2.b.z(j9, j10);
                if ((z3 == null ? null : z3.get(j8)) != null) {
                    lf4.b("[BotForum] onDraftNewDraft ignore " + j9 + " " + i6 + " " + j8);
                    return;
                }
                LongSparseArray z4 = ou9Var.z(j9, j10);
                if (z4 == null || z4.size() <= 0) {
                    i = i6;
                    jArr = null;
                } else {
                    long[] jArr3 = new long[z4.size()];
                    int size = z4.size();
                    i = i6;
                    for (int i7 = 0; i7 < size; i7++) {
                        jArr3[i7] = z4.keyAt(i7);
                    }
                    jArr = jArr3;
                }
                LongSparseArray z5 = ou9Var.z(j9, j10);
                ar0 ar0Var3 = (ar0) (z5 == null ? null : z5.get(j8));
                if (ar0Var3 == null) {
                    ar0 ar0Var4 = new ar0(j8, b2.getUserConfig().i());
                    j = j8;
                    ou9Var.G(j9, j10, j, ar0Var4);
                    j3 = j10;
                    j2 = j9;
                    ar0Var = ar0Var4;
                } else {
                    j = j8;
                    j2 = j9;
                    j3 = j10;
                    ar0Var = ar0Var3;
                }
                ar0Var.d = z2;
                ar0Var.c = z;
                if (jArr != null) {
                    int length = jArr.length;
                    int i8 = 0;
                    while (i8 < length) {
                        long j11 = jArr[i8];
                        if (j11 == j) {
                            i2 = i;
                        } else {
                            Runnable runnable = ((ar0) z4.get(j11)).f;
                            if (runnable != null) {
                                am.r(runnable);
                            }
                            int i9 = i;
                            long j12 = j2;
                            b2.f(j12, i9, j11);
                            j2 = j12;
                            i2 = i9;
                        }
                        i8++;
                        i = i2;
                    }
                }
                final int i10 = i;
                Runnable runnable2 = ar0Var.f;
                if (runnable2 != null) {
                    am.r(runnable2);
                }
                final byte b3 = 1;
                long j13 = j2;
                ar0Var.f = new Runnable() { // from class: xq0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b3) {
                            case 0:
                                b2.f(j2, i10, j);
                                break;
                            default:
                                b2.f(j2, i10, j);
                                break;
                        }
                    }
                };
                ar0Var.g = tL_textWithEntities;
                int i11 = ar0Var.b;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.dialog_id = j13;
                tL_message.peer_id = b2.getMessagesController().y1(j13);
                tL_message.from_id = b2.getMessagesController().y1(j13);
                tL_message.local_id = i11;
                tL_message.id = i11;
                tL_message.random_id = j;
                tL_message.message = tL_textWithEntities.text;
                tL_message.entities = tL_textWithEntities.entities;
                tL_message.flags |= 128;
                tL_message.date = b2.getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                tL_message.flags |= 16;
                tL_messageReplyHeader.forum_topic = true;
                tL_messageReplyHeader.reply_to_top_id = i10;
                tL_messageReplyHeader.flags |= 2;
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.flags |= 512;
                ca7 ca7Var = new ca7(b2.currentAccount, tL_message, false, true);
                ca7Var.Y1 = true;
                ca7Var.S1 = false;
                ar0Var.h = ca7Var;
                am.g3(ar0Var.f, b2.getAppGlobalConfig().D.g(timeUnit));
                b2.getNotificationCenter().k(ru7.P5, new cr0(j13, j3, ar0Var.h));
                return;
            case 1:
                TLRPC.TL_sendMessageRichMessageDraftAction tL_sendMessageRichMessageDraftAction = (TLRPC.TL_sendMessageRichMessageDraftAction) obj;
                fr0 b4 = fr0.b(((li7) obj2).currentAccount);
                ou9 ou9Var2 = b4.a;
                long j14 = tL_sendMessageRichMessageDraftAction.random_id;
                TL_iv.RichMessage richMessage = tL_sendMessageRichMessageDraftAction.rich_message;
                boolean z6 = tL_sendMessageRichMessageDraftAction.can_stop;
                boolean z7 = tL_sendMessageRichMessageDraftAction.keep_on_stop;
                StringBuilder sb2 = new StringBuilder("[BotForum] onDraftNewDraft (rich_message) ");
                long j15 = this.c;
                sb2.append(j15);
                sb2.append(" ");
                int i12 = this.d;
                sb2.append(i12);
                sb2.append(" ");
                sb2.append(j14);
                lf4.b(sb2.toString());
                long j16 = i12;
                LongSparseArray z8 = b4.b.z(j15, j16);
                if ((z8 == null ? null : z8.get(j14)) != null) {
                    lf4.b("[BotForum] onDraftNewDraft (rich_message) ignore " + j15 + " " + i12 + " " + j14);
                    return;
                }
                LongSparseArray z9 = ou9Var2.z(j15, j16);
                if (z9 == null || z9.size() <= 0) {
                    jArr2 = null;
                } else {
                    jArr2 = new long[z9.size()];
                    int size2 = z9.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        jArr2[i13] = z9.keyAt(i13);
                    }
                }
                LongSparseArray z10 = ou9Var2.z(j15, j16);
                ar0 ar0Var5 = (ar0) (z10 == null ? null : z10.get(j14));
                if (ar0Var5 == null) {
                    ar0 ar0Var6 = new ar0(j14, b4.getUserConfig().i());
                    j4 = j15;
                    ou9Var2.G(j4, j16, j14, ar0Var6);
                    j6 = j16;
                    j5 = j14;
                    ar0Var2 = ar0Var6;
                } else {
                    j4 = j15;
                    j5 = j14;
                    j6 = j16;
                    ar0Var2 = ar0Var5;
                }
                ar0Var2.d = z7;
                ar0Var2.c = z6;
                if (jArr2 != null) {
                    int length2 = jArr2.length;
                    int i14 = 0;
                    while (i14 < length2) {
                        long j17 = jArr2[i14];
                        if (j17 == j5) {
                            i3 = i12;
                            fr0Var = b4;
                        } else {
                            Runnable runnable3 = ((ar0) z9.get(j17)).f;
                            if (runnable3 != null) {
                                am.r(runnable3);
                            }
                            i3 = i12;
                            fr0Var = b4;
                            fr0Var.f(j4, i3, j17);
                        }
                        i14++;
                        b4 = fr0Var;
                        i12 = i3;
                    }
                }
                final int i15 = i12;
                final fr0 fr0Var2 = b4;
                Runnable runnable4 = ar0Var2.f;
                if (runnable4 != null) {
                    am.r(runnable4);
                }
                final long j18 = j4;
                final byte b5 = 0;
                final long j19 = j5;
                ar0Var2.f = new Runnable() { // from class: xq0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b5) {
                            case 0:
                                fr0Var2.f(j18, i15, j19);
                                break;
                            default:
                                fr0Var2.f(j18, i15, j19);
                                break;
                        }
                    }
                };
                int i16 = ar0Var2.b;
                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                tL_message2.dialog_id = j18;
                tL_message2.peer_id = fr0Var2.getMessagesController().y1(j18);
                tL_message2.from_id = fr0Var2.getMessagesController().y1(j18);
                tL_message2.local_id = i16;
                tL_message2.id = i16;
                tL_message2.random_id = j5;
                tL_message2.message = "";
                tL_message2.flags |= TLObject.FLAG_13;
                tL_message2.rich_message = richMessage;
                tL_message2.date = fr0Var2.getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
                tL_message2.reply_to = tL_messageReplyHeader2;
                tL_message2.flags |= 16;
                tL_messageReplyHeader2.forum_topic = true;
                tL_messageReplyHeader2.reply_to_top_id = i15;
                tL_messageReplyHeader2.flags |= 2;
                tL_message2.media = new TLRPC.TL_messageMediaEmpty();
                tL_message2.flags |= 512;
                ca7 ca7Var2 = new ca7(fr0Var2.currentAccount, tL_message2, false, true);
                ca7Var2.Y1 = true;
                ca7Var2.S1 = false;
                ar0Var2.h = ca7Var2;
                am.g3(ar0Var2.f, fr0Var2.getAppGlobalConfig().D.g(timeUnit));
                fr0Var2.getNotificationCenter().k(ru7.P5, new cr0(j18, j6, ar0Var2.h));
                return;
            case 2:
                o oVar = (o) obj2;
                TLObject tLObject = (TLObject) obj;
                if (oVar.I0 != 0) {
                    oVar.I0 = 0;
                    oVar.Z(false);
                    if (tLObject != null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        li7.s1(i4).k4(tL_contacts_resolvedPeer.users, false);
                        zk7.a0(i4).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                        if (tL_contacts_resolvedPeer.users.isEmpty()) {
                            return;
                        }
                        oVar.N(j7, tL_contacts_resolvedPeer.users.get(0));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                m11 m11Var = (m11) obj2;
                byte[] bArr = (byte[]) obj;
                if (m11Var.u) {
                    return;
                }
                m11Var.f.put(Long.valueOf(j7), new j11(i4, bArr));
                if (j7 == m11Var.m) {
                    m11Var.m = -1L;
                }
                if (m11Var.t || m11Var.u) {
                    return;
                }
                m11Var.t = true;
                m11Var.c.postDelayed(new k11(m11Var, b), 16L);
                return;
            case 4:
                ((p) obj2).a(Float.valueOf(((int[]) obj)[0] / i4), Boolean.valueOf(System.currentTimeMillis() - j7 > 250));
                return;
            case 5:
                p7d p7dVar = (p7d) obj;
                f95 f95Var = ((e95) obj2).c;
                if (!f95Var.c(p7dVar, i4)) {
                    f95Var.d("closing stale connected websocket; attempt=" + i4);
                    p7dVar.c();
                    return;
                }
                f95Var.d("websocket connected after " + (SystemClock.elapsedRealtime() - j7) + " ms");
                c95 c95Var = f95Var.o;
                try {
                    JSONArray put = new JSONArray().put(f95Var.b);
                    StringBuilder sb3 = new StringBuilder("wallet-");
                    int i17 = f95Var.g + 1;
                    f95Var.g = i17;
                    sb3.append(i17);
                    f95Var.f = sb3.toString();
                    JSONObject put2 = new JSONObject().put("operation", "subscribe").put("id", f95Var.f).put("types", new JSONArray().put("transactions").put("account_state_change")).put("include_address_book", true).put("addresses", put).put("min_finality", "pending");
                    am.r(c95Var);
                    am.g3(c95Var, 30000L);
                    f95Var.g(put2.toString());
                    return;
                } catch (JSONException unused) {
                    f95Var.f("could not encode subscription");
                    return;
                }
            case 6:
                la5 la5Var = (la5) obj2;
                la5Var.getClass();
                TL_wallet.tonConnectGetPending tonconnectgetpending = new TL_wallet.tonConnectGetPending();
                long j20 = this.c;
                tonconnectgetpending.session_id = Long.valueOf(j20);
                la5Var.f.sendRequestTyped(tonconnectgetpending, new sc(r13 ? (byte) 1 : (byte) 0), new aa5(la5Var, (r95) obj, j20, this.d, (byte) 0));
                return;
            case 7:
                rx6 rx6Var = (rx6) obj2;
                TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) obj;
                try {
                    if (tL_attachMenuBots != null) {
                        rx6Var.getMessagesStorage().b.executeFast("DELETE FROM attach_menu_bots").stepThis().dispose();
                        SQLitePreparedStatement executeFast = rx6Var.getMessagesStorage().b.executeFast("REPLACE INTO attach_menu_bots VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_attachMenuBots.getObjectSize());
                        tL_attachMenuBots.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindLong(2, j7);
                        executeFast.bindInteger(3, i4);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = rx6Var.getMessagesStorage().b.executeFast("UPDATE attach_menu_bots SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i4);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 8:
                rx6 rx6Var2 = (rx6) obj2;
                if (((ArrayList) obj) != null && j7 != 0) {
                    rx6Var2.Y[i4] = j7;
                }
                rx6Var2.c1(i4, false, false);
                return;
            case 9:
                li7 li7Var = (li7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                li7Var.F4 = li7Var.getConnectionsManager().getCurrentTime();
                TLRPC.Dialog dialog = li7Var.s2;
                long j21 = this.c;
                if (dialog != null && j21 != dialog.id) {
                    li7Var.v4();
                }
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) li7Var.T.f(j21);
                li7Var.s2 = dialog2;
                if (dialog2 != null) {
                    li7Var.p2 = false;
                    li7Var.i5(null);
                    li7Var.getNotificationCenter().k(3, Boolean.TRUE);
                    return;
                }
                vn6 vn6Var = new vn6();
                vn6 vn6Var2 = new vn6();
                for (int i18 = 0; i18 < tL_help_promoData.users.size(); i18++) {
                    TLRPC.User user = tL_help_promoData.users.get(i18);
                    vn6Var.k(user.id, user);
                }
                for (int i19 = 0; i19 < tL_help_promoData.chats.size(); i19++) {
                    TLRPC.Chat chat2 = tL_help_promoData.chats.get(i19);
                    vn6Var2.k(chat2.id, chat2);
                }
                TLRPC.TL_messages_getPeerDialogs tL_messages_getPeerDialogs = new TLRPC.TL_messages_getPeerDialogs();
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                TLRPC.Peer peer = tL_help_promoData.peer;
                if (peer == null) {
                    TLRPC.Dialog dialog3 = li7Var.s2;
                    if (dialog3 != null) {
                        long j22 = dialog3.id;
                        if (j22 < 0) {
                            TLRPC.Chat M0 = li7Var.M0(Long.valueOf(-j22));
                            if (ve2.r0(M0) || M0.restricted) {
                                li7Var.r4(li7Var.s2);
                            }
                        } else {
                            li7Var.r4(dialog3);
                        }
                        li7Var.s2 = null;
                        li7Var.i5(null);
                        li7Var.getNotificationCenter().k(3, new Object[0]);
                        return;
                    }
                    return;
                }
                if (peer.user_id != 0) {
                    TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                    tL_inputDialogPeer.peer = tL_inputPeerUser;
                    long j23 = tL_help_promoData.peer.user_id;
                    tL_inputPeerUser.user_id = j23;
                    TLRPC.User user2 = (TLRPC.User) vn6Var.f(j23);
                    if (user2 != null) {
                        tL_inputDialogPeer.peer.access_hash = user2.access_hash;
                    }
                } else if (peer.chat_id != 0) {
                    TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                    tL_inputDialogPeer.peer = tL_inputPeerChat;
                    long j24 = tL_help_promoData.peer.chat_id;
                    tL_inputPeerChat.chat_id = j24;
                    TLRPC.Chat chat3 = (TLRPC.Chat) vn6Var2.f(j24);
                    if (chat3 != null) {
                        tL_inputDialogPeer.peer.access_hash = chat3.access_hash;
                    }
                } else {
                    TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                    tL_inputDialogPeer.peer = tL_inputPeerChannel;
                    long j25 = tL_help_promoData.peer.channel_id;
                    tL_inputPeerChannel.channel_id = j25;
                    TLRPC.Chat chat4 = (TLRPC.Chat) vn6Var2.f(j25);
                    if (chat4 != null) {
                        tL_inputDialogPeer.peer.access_hash = chat4.access_hash;
                    }
                }
                tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                li7Var.q2 = li7Var.getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new zg((Object) li7Var, this.d, (Object) tL_help_promoData, j21, (byte) 5));
                return;
            case 10:
                ((zk7) obj2).getMessagesController().j4.D(j7, (TLRPC.TL_forumTopic) obj, i4);
                return;
            case 11:
                zk7 zk7Var = (zk7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                try {
                    try {
                        zk7Var.b.beginTransaction();
                        TLRPC.TL_message e0 = zk7Var.e0(i4, j7);
                        e0.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                        e0.voiceTranscriptionRated = message.voiceTranscriptionRated;
                        e0.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                        e0.voiceTranscriptionForce = message.voiceTranscriptionForce;
                        e0.voiceTranscriptionId = message.voiceTranscriptionId;
                        while (true) {
                            SQLiteDatabase sQLiteDatabase2 = zk7Var.b;
                            if (i5 >= 2) {
                                sQLiteDatabase2.commitTransaction();
                                SQLiteDatabase sQLiteDatabase3 = zk7Var.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast3 = i5 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast3.requery();
                                NativeByteBuffer c = z87.c(e0);
                                if (c != null) {
                                    executeFast3.bindByteBuffer(1, c);
                                } else {
                                    executeFast3.bindNull(1);
                                }
                                executeFast3.bindInteger(2, i4);
                                executeFast3.bindLong(3, j7);
                                executeFast3.step();
                                executeFast3.dispose();
                                if (c != null) {
                                    c.reuse();
                                }
                                i5++;
                            } catch (Exception e2) {
                                e = e2;
                                sQLitePreparedStatement2 = executeFast3;
                                zk7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase4 = zk7Var.b;
                                if (sQLiteDatabase4 != null) {
                                    sQLiteDatabase4.commitTransaction();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLitePreparedStatement4 = executeFast3;
                                SQLiteDatabase sQLiteDatabase5 = zk7Var.b;
                                if (sQLiteDatabase5 != null) {
                                    sQLiteDatabase5.commitTransaction();
                                }
                                if (sQLitePreparedStatement4 != null) {
                                    sQLitePreparedStatement4.dispose();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            case 12:
                zk7 zk7Var2 = (zk7) obj2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase6 = zk7Var2.b;
                        Locale locale = Locale.US;
                        queryFinalized = sQLiteDatabase6.queryFinalized("SELECT data FROM chats WHERE uid = " + j7, new Object[0]);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                            chat = null;
                        } else {
                            chat = TLRPC.Chat.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            byteBufferValue.reuse();
                        }
                        queryFinalized.dispose();
                    } catch (Exception e4) {
                        e = e4;
                        sQLiteCursor = queryFinalized;
                        sQLitePreparedStatement = 0;
                    } catch (Throwable th4) {
                        th = th4;
                        sQLiteCursor = queryFinalized;
                        sQLitePreparedStatement = 0;
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        if (sQLitePreparedStatement != 0) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = 0;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = 0;
                }
                if (chat != null) {
                    if (chat.default_banned_rights == null || i4 >= chat.version) {
                        chat.default_banned_rights = tL_chatBannedRights;
                        chat.flags |= 262144;
                        chat.version = i4;
                        sQLitePreparedStatement = zk7Var2.b.executeFast("UPDATE chats SET data = ? WHERE uid = ?");
                        try {
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(chat.getObjectSize());
                            chat.serializeToStream(nativeByteBuffer2);
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer2);
                            sQLitePreparedStatement.bindLong(2, chat.id);
                            sQLitePreparedStatement.step();
                            nativeByteBuffer2.reuse();
                            sQLitePreparedStatement.dispose();
                        } catch (Exception e6) {
                            e = e6;
                            zk7Var2.p(e, true);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            if (sQLitePreparedStatement != 0) {
                                sQLitePreparedStatement.dispose();
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                a();
                return;
            case 14:
                zk7 zk7Var3 = (zk7) obj2;
                String str = (String) obj;
                try {
                    try {
                        isEmpty = str.isEmpty();
                        sQLiteDatabase = zk7Var3.b;
                    } catch (Throwable th6) {
                        if (0 != 0) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th6;
                    }
                } catch (Exception e7) {
                    zk7Var3.p(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                if (isEmpty) {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM widget_state WHERE uid = " + j7 + " AND mid = " + i4).stepThis().dispose();
                    return;
                }
                sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO widget_state VALUES(?, ?, ?)");
                sQLitePreparedStatement3.bindLong(1, j7);
                sQLitePreparedStatement3.bindInteger(2, i4);
                sQLitePreparedStatement3.bindString(3, str);
                sQLitePreparedStatement3.step();
                sQLitePreparedStatement3.dispose();
                return;
            case 15:
                ((boolean[]) obj2)[0] = true;
                b08.b.add(Long.valueOf(j7));
                b08.j(j7, 60000L);
                b08.d.put(b08.a(i4, j7), Long.valueOf(SystemClock.elapsedRealtime() + 600000));
                b08.c();
                e41 Q = b08.h().Q(R.raw.contact_check, 36, jh6.a0(null, null, 2131749507, (String) obj));
                Q.u = true;
                Q.j();
                return;
            case 16:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) obj2).getMessagesController().O1().a(i4, j7, (ArrayList) obj);
                return;
            case 17:
                b();
                return;
            case 18:
                ((l61) obj2).setLoading(false);
                vy0 vy0Var = ((vy0[]) obj)[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                }
                o5b.v(i4, false).P();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(hw1.ha(j7));
                    return;
                }
                return;
            case 19:
                c();
                return;
            case 20:
                hdc hdcVar = (hdc) obj2;
                ca7 ca7Var3 = (ca7) obj;
                ca7Var3.k.originalLanguage = "und";
                hdcVar.getMessagesStorage().a2(j7, ca7Var3.k);
                hdcVar.x.remove(Integer.valueOf(i4));
                return;
            default:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (ewb) obj, (Context) obj2);
                String M02 = jh6.M0(2131742642, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M02;
                ceVar.U = am.U2(jh6.V(null, null, 2131742640, c.D(i4).q(j7, true)));
                j10.u(null, 2131742632, alertDialog$Builder, null);
                return;
        }
    }

    public /* synthetic */ gd7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public /* synthetic */ gd7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public /* synthetic */ gd7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public /* synthetic */ gd7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
