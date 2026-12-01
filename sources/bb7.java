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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class bb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bb7(vi7 vi7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = vi7Var;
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
        bb7 bb7Var = this;
        vi7 vi7Var = (vi7) bb7Var.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) bb7Var.e;
        try {
            long e = vi7Var.getUserConfig().e();
            vi7Var.b.beginTransaction();
            long j2 = 0;
            int i = 0;
            TLRPC.TL_messageReactions tL_messageReactions2 = null;
            while (true) {
                sQLiteDatabase2 = vi7Var.b;
                j = bb7Var.c;
                if (i >= 2) {
                    break;
                }
                int i2 = bb7Var.d;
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
                                TLdeserialize.readAttachPath(byteBufferValue, vi7Var.getUserConfig().n);
                                byteBufferValue.reuse();
                                if (tL_messageReactions2 == null) {
                                    TLRPC.TL_messageReactions tL_messageReactions3 = TLdeserialize.reactions;
                                    j2 = z77.Q1(e, TLdeserialize);
                                    tL_messageReactions2 = tL_messageReactions3;
                                }
                                z77.e6(TLdeserialize, tL_messageReactions);
                                SQLiteDatabase sQLiteDatabase3 = vi7Var.b;
                                SQLitePreparedStatement executeFast = i == 0 ? sQLiteDatabase3.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase3.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                                z77.p5(TLdeserialize);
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
                                    vi7Var.b.executeFast("DELETE FROM tag_message_id WHERE mid = " + TLdeserialize.id).stepThis().dispose();
                                    SQLitePreparedStatement executeFast2 = vi7Var.b.executeFast("REPLACE INTO tag_message_id VALUES(?, ?, ?, ?)");
                                    vi7Var.f(executeFast2, TLdeserialize);
                                    executeFast2.dispose();
                                }
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = sQLiteCursor3;
                                z = true;
                                try {
                                    vi7Var.p(e, z);
                                    SQLiteDatabase sQLiteDatabase4 = vi7Var.b;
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
                                    sQLiteDatabase = vi7Var.b;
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
                                sQLiteDatabase = vi7Var.b;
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
                    bb7Var = this;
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
                gl.d3(new md7((Object) vi7Var, (Object) tL_messageReactions2, (Object) tL_messageReactions, j2, (byte) 20));
            }
            SQLiteDatabase sQLiteDatabase5 = vi7Var.b;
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
        oca ocaVar = (oca) this.b;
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
        ocaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = ocaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (!bh3.D(j)) {
            long j2 = -j;
            if (ocaVar.getMessagesController().M0(Long.valueOf(j2)) == null && (Q = ocaVar.getMessagesStorage().Q(j2)) != null) {
                ocaVar.getMessagesController().a4(Q, true);
            }
        } else if (ocaVar.getMessagesController().X1(Long.valueOf(j)) == null && (j0 = ocaVar.getMessagesStorage().j0(j)) != null) {
            ocaVar.getMessagesController().i4(j0, true, false);
        }
        TLRPC.TL_messages_getBotCallbackAnswer tL_messages_getBotCallbackAnswer = new TLRPC.TL_messages_getBotCallbackAnswer();
        tL_messages_getBotCallbackAnswer.peer = ocaVar.getMessagesController().j1(j);
        tL_messages_getBotCallbackAnswer.msg_id = i;
        tL_messages_getBotCallbackAnswer.game = false;
        if (bArr != null) {
            tL_messages_getBotCallbackAnswer.flags |= 1;
            tL_messages_getBotCallbackAnswer.data = bArr;
        }
        ocaVar.getConnectionsManager().sendRequest(tL_messages_getBotCallbackAnswer, new es8(ocaVar, sb2, list, (byte) 11), 2);
        ocaVar.getMessagesController().r3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        ipb ipbVar = (ipb) this.b;
        vi7 vi7Var = (vi7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = vi7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.readAttachPath(byteBufferValue, dgc.h(i).n);
                    byteBufferValue.reuse();
                    if (z77.K3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        z77 z77Var = new z77(i, TLdeserialize, false, true);
                        arrayList.add(z77Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), z77Var.y1(true), z77Var.w1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            zd4.g(e, true);
        }
        gl.d3(new hz((Object) ipbVar, i, j, (Object) arrayList, (Object) arrayList2, (byte) 14));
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
        cq0 cq0Var;
        int i2;
        long[] jArr2;
        long j4;
        long j5;
        long j6;
        cq0 cq0Var2;
        int i3;
        hq0 hq0Var;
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
                final hq0 b2 = hq0.b(((fg7) obj2).currentAccount);
                vr9 vr9Var = b2.a;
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
                zd4.b(sb.toString());
                long j10 = i6;
                LongSparseArray u = b2.b.u(j9, j10);
                if ((u == null ? null : u.get(j8)) != null) {
                    zd4.b("[BotForum] onDraftNewDraft ignore " + j9 + " " + i6 + " " + j8);
                    return;
                }
                LongSparseArray u2 = vr9Var.u(j9, j10);
                if (u2 == null || u2.size() <= 0) {
                    i = i6;
                    jArr = null;
                } else {
                    long[] jArr3 = new long[u2.size()];
                    int size = u2.size();
                    i = i6;
                    for (int i7 = 0; i7 < size; i7++) {
                        jArr3[i7] = u2.keyAt(i7);
                    }
                    jArr = jArr3;
                }
                LongSparseArray u3 = vr9Var.u(j9, j10);
                cq0 cq0Var3 = (cq0) (u3 == null ? null : u3.get(j8));
                if (cq0Var3 == null) {
                    cq0 cq0Var4 = new cq0(j8, b2.getUserConfig().i());
                    j = j8;
                    vr9Var.C(j9, j10, j, cq0Var4);
                    j3 = j10;
                    j2 = j9;
                    cq0Var = cq0Var4;
                } else {
                    j = j8;
                    j2 = j9;
                    j3 = j10;
                    cq0Var = cq0Var3;
                }
                cq0Var.d = z2;
                cq0Var.c = z;
                if (jArr != null) {
                    int length = jArr.length;
                    int i8 = 0;
                    while (i8 < length) {
                        long j11 = jArr[i8];
                        if (j11 == j) {
                            i2 = i;
                        } else {
                            Runnable runnable = ((cq0) u2.get(j11)).f;
                            if (runnable != null) {
                                gl.r(runnable);
                            }
                            int i9 = i;
                            long j12 = j2;
                            b2.e(j12, i9, j11);
                            j2 = j12;
                            i2 = i9;
                        }
                        i8++;
                        i = i2;
                    }
                }
                final int i10 = i;
                Runnable runnable2 = cq0Var.f;
                if (runnable2 != null) {
                    gl.r(runnable2);
                }
                final byte b3 = 1;
                long j13 = j2;
                cq0Var.f = new Runnable() { // from class: zp0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b3) {
                            case 0:
                                b2.e(j2, i10, j);
                                break;
                            default:
                                b2.e(j2, i10, j);
                                break;
                        }
                    }
                };
                cq0Var.g = tL_textWithEntities;
                int i11 = cq0Var.b;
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
                z77 z77Var = new z77(b2.currentAccount, tL_message, false, true);
                z77Var.Y1 = true;
                z77Var.S1 = false;
                cq0Var.h = z77Var;
                gl.e3(cq0Var.f, b2.getAppGlobalConfig().B.g(timeUnit));
                b2.getNotificationCenter().k(or7.N5, new eq0(j13, j3, cq0Var.h));
                return;
            case 1:
                TLRPC.TL_sendMessageRichMessageDraftAction tL_sendMessageRichMessageDraftAction = (TLRPC.TL_sendMessageRichMessageDraftAction) obj;
                hq0 b4 = hq0.b(((fg7) obj2).currentAccount);
                vr9 vr9Var2 = b4.a;
                long j14 = tL_sendMessageRichMessageDraftAction.random_id;
                TL_iv.RichMessage richMessage = tL_sendMessageRichMessageDraftAction.rich_message;
                boolean z3 = tL_sendMessageRichMessageDraftAction.can_stop;
                boolean z4 = tL_sendMessageRichMessageDraftAction.keep_on_stop;
                StringBuilder sb2 = new StringBuilder("[BotForum] onDraftNewDraft (rich_message) ");
                long j15 = this.c;
                sb2.append(j15);
                sb2.append(" ");
                int i12 = this.d;
                sb2.append(i12);
                sb2.append(" ");
                sb2.append(j14);
                zd4.b(sb2.toString());
                long j16 = i12;
                LongSparseArray u4 = b4.b.u(j15, j16);
                if ((u4 == null ? null : u4.get(j14)) != null) {
                    zd4.b("[BotForum] onDraftNewDraft (rich_message) ignore " + j15 + " " + i12 + " " + j14);
                    return;
                }
                LongSparseArray u5 = vr9Var2.u(j15, j16);
                if (u5 == null || u5.size() <= 0) {
                    jArr2 = null;
                } else {
                    jArr2 = new long[u5.size()];
                    int size2 = u5.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        jArr2[i13] = u5.keyAt(i13);
                    }
                }
                LongSparseArray u6 = vr9Var2.u(j15, j16);
                cq0 cq0Var5 = (cq0) (u6 == null ? null : u6.get(j14));
                if (cq0Var5 == null) {
                    cq0 cq0Var6 = new cq0(j14, b4.getUserConfig().i());
                    j4 = j15;
                    vr9Var2.C(j4, j16, j14, cq0Var6);
                    j6 = j16;
                    j5 = j14;
                    cq0Var2 = cq0Var6;
                } else {
                    j4 = j15;
                    j5 = j14;
                    j6 = j16;
                    cq0Var2 = cq0Var5;
                }
                cq0Var2.d = z4;
                cq0Var2.c = z3;
                if (jArr2 != null) {
                    int length2 = jArr2.length;
                    int i14 = 0;
                    while (i14 < length2) {
                        long j17 = jArr2[i14];
                        if (j17 == j5) {
                            i3 = i12;
                            hq0Var = b4;
                        } else {
                            Runnable runnable3 = ((cq0) u5.get(j17)).f;
                            if (runnable3 != null) {
                                gl.r(runnable3);
                            }
                            i3 = i12;
                            hq0Var = b4;
                            hq0Var.e(j4, i3, j17);
                        }
                        i14++;
                        b4 = hq0Var;
                        i12 = i3;
                    }
                }
                final int i15 = i12;
                final hq0 hq0Var2 = b4;
                Runnable runnable4 = cq0Var2.f;
                if (runnable4 != null) {
                    gl.r(runnable4);
                }
                final long j18 = j4;
                final byte b5 = 0;
                final long j19 = j5;
                cq0Var2.f = new Runnable() { // from class: zp0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b5) {
                            case 0:
                                hq0Var2.e(j18, i15, j19);
                                break;
                            default:
                                hq0Var2.e(j18, i15, j19);
                                break;
                        }
                    }
                };
                int i16 = cq0Var2.b;
                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                tL_message2.dialog_id = j18;
                tL_message2.peer_id = hq0Var2.getMessagesController().y1(j18);
                tL_message2.from_id = hq0Var2.getMessagesController().y1(j18);
                tL_message2.local_id = i16;
                tL_message2.id = i16;
                tL_message2.random_id = j5;
                tL_message2.message = "";
                tL_message2.flags |= TLObject.FLAG_13;
                tL_message2.rich_message = richMessage;
                tL_message2.date = hq0Var2.getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
                tL_message2.reply_to = tL_messageReplyHeader2;
                tL_message2.flags |= 16;
                tL_messageReplyHeader2.forum_topic = true;
                tL_messageReplyHeader2.reply_to_top_id = i15;
                tL_messageReplyHeader2.flags |= 2;
                tL_message2.media = new TLRPC.TL_messageMediaEmpty();
                tL_message2.flags |= 512;
                z77 z77Var2 = new z77(hq0Var2.currentAccount, tL_message2, false, true);
                z77Var2.Y1 = true;
                z77Var2.S1 = false;
                cq0Var2.h = z77Var2;
                gl.e3(cq0Var2.f, hq0Var2.getAppGlobalConfig().B.g(timeUnit));
                hq0Var2.getNotificationCenter().k(or7.N5, new eq0(j18, j6, cq0Var2.h));
                return;
            case 2:
                o oVar = (o) obj2;
                TLObject tLObject = (TLObject) obj;
                if (oVar.I0 != 0) {
                    oVar.I0 = 0;
                    oVar.Z(false);
                    if (tLObject != null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        fg7.s1(i4).j4(tL_contacts_resolvedPeer.users, false);
                        vi7.a0(i4).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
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
                p01 p01Var = (p01) obj2;
                byte[] bArr = (byte[]) obj;
                if (p01Var.u) {
                    return;
                }
                p01Var.f.put(Long.valueOf(j7), new m01(i4, bArr));
                if (j7 == p01Var.m) {
                    p01Var.m = -1L;
                }
                if (p01Var.t || p01Var.u) {
                    return;
                }
                p01Var.t = true;
                p01Var.c.postDelayed(new n01(p01Var, b), 16L);
                return;
            case 4:
                ((p) obj2).a(Float.valueOf(((int[]) obj)[0] / i4), Boolean.valueOf(System.currentTimeMillis() - j7 > 250));
                return;
            case 5:
                k4d k4dVar = (k4d) obj;
                r65 r65Var = ((q65) obj2).c;
                if (!r65Var.c(k4dVar, i4)) {
                    r65Var.d("closing stale connected websocket; attempt=" + i4);
                    k4dVar.c();
                    return;
                }
                r65Var.d("websocket connected after " + (SystemClock.elapsedRealtime() - j7) + " ms");
                o65 o65Var = r65Var.o;
                try {
                    JSONArray put = new JSONArray().put(r65Var.b);
                    StringBuilder sb3 = new StringBuilder("wallet-");
                    int i17 = r65Var.g + 1;
                    r65Var.g = i17;
                    sb3.append(i17);
                    r65Var.f = sb3.toString();
                    JSONObject put2 = new JSONObject().put("operation", "subscribe").put("id", r65Var.f).put("types", new JSONArray().put("transactions").put("account_state_change")).put("include_address_book", true).put("addresses", put).put("min_finality", "pending");
                    gl.r(o65Var);
                    gl.e3(o65Var, 30000L);
                    r65Var.g(put2.toString());
                    return;
                } catch (JSONException unused) {
                    r65Var.f("could not encode subscription");
                    return;
                }
            case 6:
                x75 x75Var = (x75) obj2;
                x75Var.getClass();
                TL_wallet.tonConnectGetPending tonconnectgetpending = new TL_wallet.tonConnectGetPending();
                long j20 = this.c;
                tonconnectgetpending.session_id = Long.valueOf(j20);
                x75Var.f.sendRequestTyped(tonconnectgetpending, new hc(r13 ? (byte) 1 : (byte) 0), new m75(x75Var, (d75) obj, j20, this.d, (byte) 0));
                return;
            case 7:
                nv6 nv6Var = (nv6) obj2;
                TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) obj;
                try {
                    if (tL_attachMenuBots != null) {
                        nv6Var.getMessagesStorage().b.executeFast("DELETE FROM attach_menu_bots").stepThis().dispose();
                        SQLitePreparedStatement executeFast = nv6Var.getMessagesStorage().b.executeFast("REPLACE INTO attach_menu_bots VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = nv6Var.getMessagesStorage().b.executeFast("UPDATE attach_menu_bots SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i4);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 8:
                nv6 nv6Var2 = (nv6) obj2;
                if (((ArrayList) obj) != null && j7 != 0) {
                    nv6Var2.Y[i4] = j7;
                }
                nv6Var2.c1(i4, false, false);
                return;
            case 9:
                fg7 fg7Var = (fg7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                fg7Var.B4 = fg7Var.getConnectionsManager().getCurrentTime();
                TLRPC.Dialog dialog = fg7Var.q2;
                long j21 = this.c;
                if (dialog != null && j21 != dialog.id) {
                    fg7Var.u4();
                }
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) fg7Var.R.f(j21);
                fg7Var.q2 = dialog2;
                if (dialog2 != null) {
                    fg7Var.n2 = false;
                    fg7Var.h5(null);
                    fg7Var.getNotificationCenter().k(3, Boolean.TRUE);
                    return;
                }
                fl6 fl6Var = new fl6();
                fl6 fl6Var2 = new fl6();
                for (int i18 = 0; i18 < tL_help_promoData.users.size(); i18++) {
                    TLRPC.User user = tL_help_promoData.users.get(i18);
                    fl6Var.k(user.id, user);
                }
                for (int i19 = 0; i19 < tL_help_promoData.chats.size(); i19++) {
                    TLRPC.Chat chat2 = tL_help_promoData.chats.get(i19);
                    fl6Var2.k(chat2.id, chat2);
                }
                TLRPC.TL_messages_getPeerDialogs tL_messages_getPeerDialogs = new TLRPC.TL_messages_getPeerDialogs();
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                TLRPC.Peer peer = tL_help_promoData.peer;
                if (peer == null) {
                    TLRPC.Dialog dialog3 = fg7Var.q2;
                    if (dialog3 != null) {
                        long j22 = dialog3.id;
                        if (j22 < 0) {
                            TLRPC.Chat M0 = fg7Var.M0(Long.valueOf(-j22));
                            if (ae2.r0(M0) || M0.restricted) {
                                fg7Var.q4(fg7Var.q2);
                            }
                        } else {
                            fg7Var.q4(dialog3);
                        }
                        fg7Var.q2 = null;
                        fg7Var.h5(null);
                        fg7Var.getNotificationCenter().k(3, new Object[0]);
                        return;
                    }
                    return;
                }
                if (peer.user_id != 0) {
                    TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                    tL_inputDialogPeer.peer = tL_inputPeerUser;
                    long j23 = tL_help_promoData.peer.user_id;
                    tL_inputPeerUser.user_id = j23;
                    TLRPC.User user2 = (TLRPC.User) fl6Var.f(j23);
                    if (user2 != null) {
                        tL_inputDialogPeer.peer.access_hash = user2.access_hash;
                    }
                } else if (peer.chat_id != 0) {
                    TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                    tL_inputDialogPeer.peer = tL_inputPeerChat;
                    long j24 = tL_help_promoData.peer.chat_id;
                    tL_inputPeerChat.chat_id = j24;
                    TLRPC.Chat chat3 = (TLRPC.Chat) fl6Var2.f(j24);
                    if (chat3 != null) {
                        tL_inputDialogPeer.peer.access_hash = chat3.access_hash;
                    }
                } else {
                    TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                    tL_inputDialogPeer.peer = tL_inputPeerChannel;
                    long j25 = tL_help_promoData.peer.channel_id;
                    tL_inputPeerChannel.channel_id = j25;
                    TLRPC.Chat chat4 = (TLRPC.Chat) fl6Var2.f(j25);
                    if (chat4 != null) {
                        tL_inputDialogPeer.peer.access_hash = chat4.access_hash;
                    }
                }
                tL_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                fg7Var.o2 = fg7Var.getConnectionsManager().sendRequest(tL_messages_getPeerDialogs, new fg((Object) fg7Var, this.d, (Object) tL_help_promoData, j21, (byte) 5));
                return;
            case 10:
                ((vi7) obj2).getMessagesController().h4.D(j7, (TLRPC.TL_forumTopic) obj, i4);
                return;
            case 11:
                vi7 vi7Var = (vi7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                try {
                    try {
                        vi7Var.b.beginTransaction();
                        TLRPC.TL_message e0 = vi7Var.e0(i4, j7);
                        e0.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                        e0.voiceTranscriptionRated = message.voiceTranscriptionRated;
                        e0.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                        e0.voiceTranscriptionForce = message.voiceTranscriptionForce;
                        e0.voiceTranscriptionId = message.voiceTranscriptionId;
                        while (true) {
                            SQLiteDatabase sQLiteDatabase2 = vi7Var.b;
                            if (i5 >= 2) {
                                sQLiteDatabase2.commitTransaction();
                                SQLiteDatabase sQLiteDatabase3 = vi7Var.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast3 = i5 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast3.requery();
                                NativeByteBuffer c = w67.c(e0);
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
                                vi7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase4 = vi7Var.b;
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
                                SQLiteDatabase sQLiteDatabase5 = vi7Var.b;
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
                vi7 vi7Var2 = (vi7) obj2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase6 = vi7Var2.b;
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
                        sQLitePreparedStatement = vi7Var2.b.executeFast("UPDATE chats SET data = ? WHERE uid = ?");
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
                            vi7Var2.p(e, true);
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
                vi7 vi7Var3 = (vi7) obj2;
                String str = (String) obj;
                try {
                    try {
                        isEmpty = str.isEmpty();
                        sQLiteDatabase = vi7Var3.b;
                    } catch (Throwable th6) {
                        if (0 != 0) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th6;
                    }
                } catch (Exception e7) {
                    vi7Var3.p(e7, true);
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
                dx7.b.add(Long.valueOf(j7));
                dx7.j(j7, 60000L);
                dx7.d.put(dx7.a(i4, j7), Long.valueOf(SystemClock.elapsedRealtime() + 600000));
                dx7.c();
                h31 Q = dx7.h().Q(R.raw.contact_check, 36, ue6.a0(null, null, 2131749523, (String) obj));
                Q.u = true;
                Q.j();
                return;
            case 16:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj2).getMessagesController().O1().a(i4, j7, (ArrayList) obj);
                return;
            case 17:
                b();
                return;
            case 18:
                ((o51) obj2).setLoading(false);
                yx0 yx0Var = ((yx0[]) obj)[0];
                if (yx0Var != null) {
                    yx0Var.dismiss();
                }
                j2b.v(i4, false).P();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ov1.ga(j7));
                    return;
                }
                return;
            case 19:
                c();
                return;
            case 20:
                gac gacVar = (gac) obj2;
                z77 z77Var3 = (z77) obj;
                z77Var3.k.originalLanguage = "und";
                gacVar.getMessagesStorage().Z1(j7, z77Var3.k);
                gacVar.w.remove(Integer.valueOf(i4));
                return;
            default:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (atb) obj, (Context) obj2);
                String M02 = ue6.M0(2131742713, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M02;
                hdVar.U = gl.S2(ue6.V(null, null, 2131742711, c.D(i4).q(j7, true)));
                m00.u(null, 2131742703, alertDialog$Builder, null);
                return;
        }
    }

    public /* synthetic */ bb7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public /* synthetic */ bb7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public /* synthetic */ bb7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public /* synthetic */ bb7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
