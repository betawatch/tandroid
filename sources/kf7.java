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
import org.telegram.tlgen.TLMethod_messages_getBotCallbackAnswer;
import org.telegram.tlgen.TLMethod_messages_getPeerDialogs;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class kf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kf7(en7 en7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = en7Var;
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
        kf7 kf7Var = this;
        en7 en7Var = (en7) kf7Var.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) kf7Var.e;
        try {
            long e = en7Var.getUserConfig().e();
            en7Var.b.beginTransaction();
            long j2 = 0;
            int i = 0;
            TLRPC.TL_messageReactions tL_messageReactions2 = null;
            while (true) {
                sQLiteDatabase2 = en7Var.b;
                j = kf7Var.c;
                if (i >= 2) {
                    break;
                }
                int i2 = kf7Var.d;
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
                                TLdeserialize.readAttachPath(byteBufferValue, en7Var.getUserConfig().n);
                                byteBufferValue.reuse();
                                if (tL_messageReactions2 == null) {
                                    TLRPC.TL_messageReactions tL_messageReactions3 = TLdeserialize.reactions;
                                    j2 = fc7.U1(e, TLdeserialize);
                                    tL_messageReactions2 = tL_messageReactions3;
                                }
                                fc7.r6(TLdeserialize, tL_messageReactions);
                                SQLiteDatabase sQLiteDatabase3 = en7Var.b;
                                SQLitePreparedStatement executeFast = i == 0 ? sQLiteDatabase3.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase3.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                                fc7.C5(TLdeserialize);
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
                                    en7Var.b.executeFast("DELETE FROM tag_message_id WHERE mid = " + TLdeserialize.id).stepThis().dispose();
                                    SQLitePreparedStatement executeFast2 = en7Var.b.executeFast("REPLACE INTO tag_message_id VALUES(?, ?, ?, ?)");
                                    en7Var.f(executeFast2, TLdeserialize);
                                    executeFast2.dispose();
                                }
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = sQLiteCursor3;
                                z = true;
                                try {
                                    en7Var.p(e, z);
                                    SQLiteDatabase sQLiteDatabase4 = en7Var.b;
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
                                    sQLiteDatabase = en7Var.b;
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
                                sQLiteDatabase = en7Var.b;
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
                    kf7Var = this;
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
                bm.g3(new ph7((Object) en7Var, (Object) tL_messageReactions2, (Object) tL_messageReactions, j2, (byte) 19));
            }
            SQLiteDatabase sQLiteDatabase5 = en7Var.b;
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
        pia piaVar = (pia) this.b;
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
        piaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = piaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (!qi3.D(j)) {
            long j2 = -j;
            if (piaVar.getMessagesController().M0(Long.valueOf(j2)) == null && (Q = piaVar.getMessagesStorage().Q(j2)) != null) {
                piaVar.getMessagesController().d4(Q, true);
            }
        } else if (piaVar.getMessagesController().Z1(Long.valueOf(j)) == null && (j0 = piaVar.getMessagesStorage().j0(j)) != null) {
            piaVar.getMessagesController().l4(j0, true, false);
        }
        TLMethod_messages_getBotCallbackAnswer tLMethod_messages_getBotCallbackAnswer = new TLMethod_messages_getBotCallbackAnswer();
        tLMethod_messages_getBotCallbackAnswer.peer = piaVar.getMessagesController().l1(j);
        tLMethod_messages_getBotCallbackAnswer.msg_id = i;
        tLMethod_messages_getBotCallbackAnswer.game = false;
        if (bArr != null) {
            tLMethod_messages_getBotCallbackAnswer.data = bArr;
        }
        piaVar.getConnectionsManager().sendRequest(tLMethod_messages_getBotCallbackAnswer, new lc8((Object) piaVar, (Object) sb2, (Object) list, (byte) 15), 2);
        piaVar.getMessagesController().t3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        rwb rwbVar = (rwb) this.b;
        en7 en7Var = (en7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = en7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.readAttachPath(byteBufferValue, znc.h(i).n);
                    byteBufferValue.reuse();
                    if (fc7.U3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        fc7 fc7Var = new fc7(i, TLdeserialize, false, true);
                        arrayList.add(fc7Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), fc7Var.C1(true), fc7Var.A1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
        bm.g3(new h00((Object) rwbVar, i, j, (Object) arrayList, (Object) arrayList2, (byte) 13));
    }

    private final void d() {
        aic aicVar = (aic) this.b;
        fc7 fc7Var = (fc7) this.e;
        fc7Var.k.originalLanguage = "und";
        aicVar.getMessagesStorage().c2(this.c, fc7Var.k);
        aicVar.x.remove(Integer.valueOf(this.d));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        long[] jArr;
        final long j;
        final long j2;
        long j3;
        yq0 yq0Var;
        int i2;
        long[] jArr2;
        long j4;
        long j5;
        long j6;
        yq0 yq0Var2;
        int i3;
        dr0 dr0Var;
        boolean isEmpty;
        SQLiteDatabase sQLiteDatabase;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteCursor queryFinalized;
        TLRPC.Chat chat;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte b2 = 2;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r9 = null;
        r9 = null;
        r9 = null;
        SQLiteCursor sQLiteCursor = null;
        r9 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        long j7 = this.c;
        int i4 = this.d;
        int i5 = 0;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_sendMessageTextDraftAction tL_sendMessageTextDraftAction = (TLRPC.TL_sendMessageTextDraftAction) obj;
                final dr0 b3 = dr0.b(((pk7) obj2).currentAccount);
                vx9 vx9Var = b3.a;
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
                zf4.b(sb.toString());
                long j10 = i6;
                LongSparseArray Z = b3.b.Z(j9, j10);
                if ((Z == null ? null : Z.get(j8)) != null) {
                    zf4.b("[BotForum] onDraftNewDraft ignore " + j9 + " " + i6 + " " + j8);
                    return;
                }
                LongSparseArray Z2 = vx9Var.Z(j9, j10);
                if (Z2 == null || Z2.size() <= 0) {
                    i = i6;
                    jArr = null;
                } else {
                    long[] jArr3 = new long[Z2.size()];
                    int size = Z2.size();
                    i = i6;
                    for (int i7 = 0; i7 < size; i7++) {
                        jArr3[i7] = Z2.keyAt(i7);
                    }
                    jArr = jArr3;
                }
                LongSparseArray Z3 = vx9Var.Z(j9, j10);
                yq0 yq0Var3 = (yq0) (Z3 == null ? null : Z3.get(j8));
                if (yq0Var3 == null) {
                    yq0 yq0Var4 = new yq0(j8, b3.getUserConfig().i());
                    j = j8;
                    vx9Var.e0(j9, j10, j, yq0Var4);
                    j3 = j10;
                    j2 = j9;
                    yq0Var = yq0Var4;
                } else {
                    j = j8;
                    j2 = j9;
                    j3 = j10;
                    yq0Var = yq0Var3;
                }
                yq0Var.d = z2;
                yq0Var.c = z;
                if (jArr != null) {
                    int length = jArr.length;
                    int i8 = 0;
                    while (i8 < length) {
                        long j11 = jArr[i8];
                        if (j11 == j) {
                            i2 = i;
                        } else {
                            Runnable runnable = ((yq0) Z2.get(j11)).f;
                            if (runnable != null) {
                                bm.r(runnable);
                            }
                            int i9 = i;
                            long j12 = j2;
                            b3.f(j12, i9, j11);
                            j2 = j12;
                            i2 = i9;
                        }
                        i8++;
                        i = i2;
                    }
                }
                final int i10 = i;
                Runnable runnable2 = yq0Var.f;
                if (runnable2 != null) {
                    bm.r(runnable2);
                }
                final byte b4 = 1;
                long j13 = j2;
                yq0Var.f = new Runnable() { // from class: uq0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b4) {
                            case 0:
                                b3.f(j2, i10, j);
                                break;
                            default:
                                b3.f(j2, i10, j);
                                break;
                        }
                    }
                };
                yq0Var.g = tL_textWithEntities;
                int i11 = yq0Var.b;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.dialog_id = j13;
                tL_message.peer_id = b3.getMessagesController().A1(j13);
                tL_message.from_id = b3.getMessagesController().A1(j13);
                tL_message.local_id = i11;
                tL_message.id = i11;
                tL_message.random_id = j;
                tL_message.message = tL_textWithEntities.text;
                tL_message.entities = tL_textWithEntities.entities;
                tL_message.flags |= 128;
                tL_message.date = b3.getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                tL_message.flags |= 16;
                tL_messageReplyHeader.forum_topic = true;
                tL_messageReplyHeader.reply_to_top_id = i10;
                tL_messageReplyHeader.flags |= 2;
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.flags |= 512;
                fc7 fc7Var = new fc7(b3.currentAccount, tL_message, false, true);
                fc7Var.Z1 = true;
                fc7Var.S1 = false;
                yq0Var.h = fc7Var;
                bm.h3(yq0Var.f, b3.getAppGlobalConfig().I.g(timeUnit));
                b3.getNotificationCenter().k(xw7.S5, new ar0(j13, j3, yq0Var.h));
                return;
            case 1:
                TLRPC.TL_sendMessageRichMessageDraftAction tL_sendMessageRichMessageDraftAction = (TLRPC.TL_sendMessageRichMessageDraftAction) obj;
                dr0 b5 = dr0.b(((pk7) obj2).currentAccount);
                vx9 vx9Var2 = b5.a;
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
                zf4.b(sb2.toString());
                long j16 = i12;
                LongSparseArray Z4 = b5.b.Z(j15, j16);
                if ((Z4 == null ? null : Z4.get(j14)) != null) {
                    zf4.b("[BotForum] onDraftNewDraft (rich_message) ignore " + j15 + " " + i12 + " " + j14);
                    return;
                }
                LongSparseArray Z5 = vx9Var2.Z(j15, j16);
                if (Z5 == null || Z5.size() <= 0) {
                    jArr2 = null;
                } else {
                    jArr2 = new long[Z5.size()];
                    int size2 = Z5.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        jArr2[i13] = Z5.keyAt(i13);
                    }
                }
                LongSparseArray Z6 = vx9Var2.Z(j15, j16);
                yq0 yq0Var5 = (yq0) (Z6 == null ? null : Z6.get(j14));
                if (yq0Var5 == null) {
                    yq0 yq0Var6 = new yq0(j14, b5.getUserConfig().i());
                    j4 = j15;
                    vx9Var2.e0(j4, j16, j14, yq0Var6);
                    j6 = j16;
                    j5 = j14;
                    yq0Var2 = yq0Var6;
                } else {
                    j4 = j15;
                    j5 = j14;
                    j6 = j16;
                    yq0Var2 = yq0Var5;
                }
                yq0Var2.d = z4;
                yq0Var2.c = z3;
                if (jArr2 != null) {
                    int length2 = jArr2.length;
                    int i14 = 0;
                    while (i14 < length2) {
                        long j17 = jArr2[i14];
                        if (j17 == j5) {
                            i3 = i12;
                            dr0Var = b5;
                        } else {
                            Runnable runnable3 = ((yq0) Z5.get(j17)).f;
                            if (runnable3 != null) {
                                bm.r(runnable3);
                            }
                            i3 = i12;
                            dr0Var = b5;
                            dr0Var.f(j4, i3, j17);
                        }
                        i14++;
                        b5 = dr0Var;
                        i12 = i3;
                    }
                }
                final int i15 = i12;
                final dr0 dr0Var2 = b5;
                Runnable runnable4 = yq0Var2.f;
                if (runnable4 != null) {
                    bm.r(runnable4);
                }
                final long j18 = j4;
                final byte b6 = 0;
                final long j19 = j5;
                yq0Var2.f = new Runnable() { // from class: uq0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b6) {
                            case 0:
                                dr0Var2.f(j18, i15, j19);
                                break;
                            default:
                                dr0Var2.f(j18, i15, j19);
                                break;
                        }
                    }
                };
                int i16 = yq0Var2.b;
                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                tL_message2.dialog_id = j18;
                tL_message2.peer_id = dr0Var2.getMessagesController().A1(j18);
                tL_message2.from_id = dr0Var2.getMessagesController().A1(j18);
                tL_message2.local_id = i16;
                tL_message2.id = i16;
                tL_message2.random_id = j5;
                tL_message2.message = "";
                tL_message2.flags |= TLObject.FLAG_13;
                tL_message2.rich_message = richMessage;
                tL_message2.date = dr0Var2.getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
                tL_message2.reply_to = tL_messageReplyHeader2;
                tL_message2.flags |= 16;
                tL_messageReplyHeader2.forum_topic = true;
                tL_messageReplyHeader2.reply_to_top_id = i15;
                tL_messageReplyHeader2.flags |= 2;
                tL_message2.media = new TLRPC.TL_messageMediaEmpty();
                tL_message2.flags |= 512;
                fc7 fc7Var2 = new fc7(dr0Var2.currentAccount, tL_message2, false, true);
                fc7Var2.Z1 = true;
                fc7Var2.S1 = false;
                yq0Var2.h = fc7Var2;
                bm.h3(yq0Var2.f, dr0Var2.getAppGlobalConfig().I.g(timeUnit));
                dr0Var2.getNotificationCenter().k(xw7.S5, new ar0(j18, j6, yq0Var2.h));
                return;
            case 2:
                o oVar = (o) obj2;
                TLObject tLObject = (TLObject) obj;
                if (oVar.I0 != 0) {
                    oVar.I0 = 0;
                    oVar.Z(false);
                    if (tLObject != null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        pk7.u1(i4).m4(tL_contacts_resolvedPeer.users, false);
                        en7.a0(i4).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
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
                j11 j11Var = (j11) obj2;
                byte[] bArr = (byte[]) obj;
                if (j11Var.u) {
                    return;
                }
                j11Var.f.put(Long.valueOf(j7), new g11(i4, bArr));
                if (j7 == j11Var.m) {
                    j11Var.m = -1L;
                }
                if (j11Var.t || j11Var.u) {
                    return;
                }
                j11Var.t = true;
                j11Var.c.postDelayed(new h11(j11Var, b2), 16L);
                return;
            case 4:
                ((p) obj2).a(Float.valueOf(((int[]) obj)[0] / i4), Boolean.valueOf(System.currentTimeMillis() - j7 > 250));
                return;
            case 5:
                cdd cddVar = (cdd) obj;
                ia5 ia5Var = ((ha5) obj2).c;
                if (!ia5Var.c(cddVar, i4)) {
                    ia5Var.d("closing stale connected websocket; attempt=" + i4);
                    cddVar.c();
                    return;
                }
                ia5Var.d("websocket connected after " + (SystemClock.elapsedRealtime() - j7) + " ms");
                ea5 ea5Var = ia5Var.o;
                try {
                    JSONArray put = new JSONArray().put(ia5Var.b);
                    StringBuilder sb3 = new StringBuilder("wallet-");
                    int i17 = ia5Var.g + 1;
                    ia5Var.g = i17;
                    sb3.append(i17);
                    ia5Var.f = sb3.toString();
                    JSONObject put2 = new JSONObject().put("operation", "subscribe").put("id", ia5Var.f).put("types", new JSONArray().put("transactions").put("account_state_change")).put("include_address_book", true).put("addresses", put).put("min_finality", "pending");
                    bm.r(ea5Var);
                    bm.h3(ea5Var, 30000L);
                    ia5Var.g(put2.toString());
                    return;
                } catch (JSONException unused) {
                    ia5Var.f("could not encode subscription");
                    return;
                }
            case 6:
                pb5 pb5Var = (pb5) obj2;
                pb5Var.getClass();
                TL_wallet.tonConnectGetPending tonconnectgetpending = new TL_wallet.tonConnectGetPending();
                long j20 = this.c;
                tonconnectgetpending.session_id = Long.valueOf(j20);
                pb5Var.f.sendRequestTyped(tonconnectgetpending, new tc(r13 ? (byte) 1 : (byte) 0), new eb5(pb5Var, (ua5) obj, j20, this.d, (byte) 0));
                return;
            case 7:
                uz6 uz6Var = (uz6) obj2;
                TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) obj;
                try {
                    if (tL_attachMenuBots != null) {
                        uz6Var.getMessagesStorage().b.executeFast("DELETE FROM attach_menu_bots").stepThis().dispose();
                        SQLitePreparedStatement executeFast = uz6Var.getMessagesStorage().b.executeFast("REPLACE INTO attach_menu_bots VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = uz6Var.getMessagesStorage().b.executeFast("UPDATE attach_menu_bots SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i4);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 8:
                uz6 uz6Var2 = (uz6) obj2;
                if (((ArrayList) obj) != null && j7 != 0) {
                    uz6Var2.Y[i4] = j7;
                }
                uz6Var2.d1(i4, false, false);
                return;
            case 9:
                pk7 pk7Var = (pk7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                pk7Var.F4 = pk7Var.getConnectionsManager().getCurrentTime();
                TLRPC.Dialog dialog = pk7Var.s2;
                long j21 = this.c;
                if (dialog != null && j21 != dialog.id) {
                    pk7Var.x4();
                }
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) pk7Var.T.f(j21);
                pk7Var.s2 = dialog2;
                if (dialog2 != null) {
                    pk7Var.p2 = false;
                    pk7Var.k5(null);
                    pk7Var.getNotificationCenter().k(3, Boolean.TRUE);
                    return;
                }
                kp6 kp6Var = new kp6();
                kp6 kp6Var2 = new kp6();
                for (int i18 = 0; i18 < tL_help_promoData.users.size(); i18++) {
                    TLRPC.User user = tL_help_promoData.users.get(i18);
                    kp6Var.k(user.id, user);
                }
                for (int i19 = 0; i19 < tL_help_promoData.chats.size(); i19++) {
                    TLRPC.Chat chat2 = tL_help_promoData.chats.get(i19);
                    kp6Var2.k(chat2.id, chat2);
                }
                TLMethod_messages_getPeerDialogs tLMethod_messages_getPeerDialogs = new TLMethod_messages_getPeerDialogs();
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                TLRPC.Peer peer = tL_help_promoData.peer;
                if (peer == null) {
                    TLRPC.Dialog dialog3 = pk7Var.s2;
                    if (dialog3 != null) {
                        long j22 = dialog3.id;
                        if (j22 < 0) {
                            TLRPC.Chat M0 = pk7Var.M0(Long.valueOf(-j22));
                            if (bf2.r0(M0) || M0.restricted) {
                                pk7Var.t4(pk7Var.s2);
                            }
                        } else {
                            pk7Var.t4(dialog3);
                        }
                        pk7Var.s2 = null;
                        pk7Var.k5(null);
                        pk7Var.getNotificationCenter().k(3, new Object[0]);
                        return;
                    }
                    return;
                }
                if (peer.user_id != 0) {
                    TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                    tL_inputDialogPeer.peer = tL_inputPeerUser;
                    long j23 = tL_help_promoData.peer.user_id;
                    tL_inputPeerUser.user_id = j23;
                    TLRPC.User user2 = (TLRPC.User) kp6Var.f(j23);
                    if (user2 != null) {
                        tL_inputDialogPeer.peer.access_hash = user2.access_hash;
                    }
                } else if (peer.chat_id != 0) {
                    TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                    tL_inputDialogPeer.peer = tL_inputPeerChat;
                    long j24 = tL_help_promoData.peer.chat_id;
                    tL_inputPeerChat.chat_id = j24;
                    TLRPC.Chat chat3 = (TLRPC.Chat) kp6Var2.f(j24);
                    if (chat3 != null) {
                        tL_inputDialogPeer.peer.access_hash = chat3.access_hash;
                    }
                } else {
                    TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                    tL_inputDialogPeer.peer = tL_inputPeerChannel;
                    long j25 = tL_help_promoData.peer.channel_id;
                    tL_inputPeerChannel.channel_id = j25;
                    TLRPC.Chat chat4 = (TLRPC.Chat) kp6Var2.f(j25);
                    if (chat4 != null) {
                        tL_inputDialogPeer.peer.access_hash = chat4.access_hash;
                    }
                }
                tLMethod_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                pk7Var.q2 = pk7Var.getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new ah((Object) pk7Var, this.d, (Object) tL_help_promoData, j21, (byte) 5));
                return;
            case 10:
                en7 en7Var = (en7) obj2;
                String str = (String) obj;
                try {
                    try {
                        isEmpty = str.isEmpty();
                        sQLiteDatabase = en7Var.b;
                    } catch (Throwable th) {
                        if (0 != 0) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    en7Var.p(e2, true);
                    if (0 == 0) {
                        return;
                    }
                }
                if (isEmpty) {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM widget_state WHERE uid = " + j7 + " AND mid = " + i4).stepThis().dispose();
                    return;
                }
                sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO widget_state VALUES(?, ?, ?)");
                sQLitePreparedStatement2.bindLong(1, j7);
                sQLitePreparedStatement2.bindInteger(2, i4);
                sQLitePreparedStatement2.bindString(3, str);
                sQLitePreparedStatement2.step();
                sQLitePreparedStatement2.dispose();
                return;
            case 11:
                ((en7) obj2).getMessagesController().j4.E(j7, (TLRPC.TL_forumTopic) obj, i4);
                return;
            case 12:
                en7 en7Var2 = (en7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                try {
                    try {
                        en7Var2.b.beginTransaction();
                        TLRPC.TL_message e0 = en7Var2.e0(i4, j7);
                        e0.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                        e0.voiceTranscriptionRated = message.voiceTranscriptionRated;
                        e0.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                        e0.voiceTranscriptionForce = message.voiceTranscriptionForce;
                        e0.voiceTranscriptionId = message.voiceTranscriptionId;
                        e0.voiceTranscriptionExpanded = message.voiceTranscriptionExpanded;
                        while (true) {
                            SQLiteDatabase sQLiteDatabase2 = en7Var2.b;
                            if (i5 >= 2) {
                                sQLiteDatabase2.commitTransaction();
                                SQLiteDatabase sQLiteDatabase3 = en7Var2.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast3 = i5 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast3.requery();
                                NativeByteBuffer c = cb7.c(e0);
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
                            } catch (Exception e3) {
                                e = e3;
                                sQLitePreparedStatement3 = executeFast3;
                                en7Var2.p(e, true);
                                SQLiteDatabase sQLiteDatabase4 = en7Var2.b;
                                if (sQLiteDatabase4 != null) {
                                    sQLiteDatabase4.commitTransaction();
                                }
                                if (sQLitePreparedStatement3 != null) {
                                    sQLitePreparedStatement3.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                sQLitePreparedStatement3 = executeFast3;
                                SQLiteDatabase sQLiteDatabase5 = en7Var2.b;
                                if (sQLiteDatabase5 != null) {
                                    sQLiteDatabase5.commitTransaction();
                                }
                                if (sQLitePreparedStatement3 != null) {
                                    sQLitePreparedStatement3.dispose();
                                }
                                throw th;
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            case 13:
                en7 en7Var3 = (en7) obj2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj;
                try {
                    SQLiteDatabase sQLiteDatabase6 = en7Var3.b;
                    Locale locale2 = Locale.US;
                    queryFinalized = sQLiteDatabase6.queryFinalized("SELECT data FROM chats WHERE uid = " + j7, new Object[0]);
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement = null;
                }
                try {
                    if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        chat = null;
                    } else {
                        chat = TLRPC.Chat.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (chat != null) {
                        if (chat.default_banned_rights == null || i4 >= chat.version) {
                            chat.default_banned_rights = tL_chatBannedRights;
                            chat.flags |= 262144;
                            chat.version = i4;
                            sQLitePreparedStatement = en7Var3.b.executeFast("UPDATE chats SET data = ? WHERE uid = ?");
                            try {
                                try {
                                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(chat.getObjectSize());
                                    chat.serializeToStream(nativeByteBuffer2);
                                    sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer2);
                                    sQLitePreparedStatement.bindLong(2, chat.id);
                                    sQLitePreparedStatement.step();
                                    nativeByteBuffer2.reuse();
                                    sQLitePreparedStatement.dispose();
                                    return;
                                } catch (Exception e6) {
                                    e = e6;
                                    en7Var3.p(e, true);
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e7) {
                    e = e7;
                    sQLiteCursor = queryFinalized;
                    sQLitePreparedStatement = null;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = queryFinalized;
                    sQLitePreparedStatement = null;
                    if (sQLiteCursor != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    throw th;
                }
                break;
            case 14:
                a();
                return;
            case 15:
                ((boolean[]) obj2)[0] = true;
                t28.b.add(Long.valueOf(j7));
                t28.j(j7, 60000L);
                t28.d.put(t28.a(i4, j7), Long.valueOf(SystemClock.elapsedRealtime() + 600000));
                t28.c();
                b41 Q = t28.h().Q(R.raw.contact_check, 36, wi6.a0(null, null, 2131749461, (String) obj));
                Q.u = true;
                Q.j();
                return;
            case 16:
                RectF rectF = ProfileActivity.g7;
                ((ProfileActivity) obj2).getMessagesController().Q1().a(i4, j7, (ArrayList) obj);
                return;
            case 17:
                b();
                return;
            case 18:
                ((l61) obj2).setLoading(false);
                ry0 ry0Var = ((ry0[]) obj)[0];
                if (ry0Var != null) {
                    ry0Var.dismiss();
                }
                a9b.v(i4, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(zv1.fa(j7));
                    return;
                }
                return;
            case 19:
                c();
                return;
            case 20:
                d();
                return;
            default:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (k0c) obj, (Context) obj2);
                String M02 = wi6.M0(2131742543, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M02;
                deVar.U = bm.V2(wi6.V(null, null, 2131742541, c.F(i4).s(j7, true)));
                o40.v(null, 2131742533, alertDialog$Builder, null);
                return;
        }
    }

    public /* synthetic */ kf7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public /* synthetic */ kf7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public /* synthetic */ kf7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public /* synthetic */ kf7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
