// default package

import android.content.Context;
import android.graphics.RectF;
import android.media.MediaMetadataRetriever;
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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ll7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ll7(h02 h02Var, int i, MediaMetadataRetriever mediaMetadataRetriever, long j) {
        this.a = (byte) 21;
        this.b = h02Var;
        this.d = i;
        this.e = mediaMetadataRetriever;
        this.c = j;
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
        ll7 ll7Var = this;
        et7 et7Var = (et7) ll7Var.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) ll7Var.e;
        try {
            long e = et7Var.getUserConfig().e();
            et7Var.b.beginTransaction();
            long j2 = 0;
            int i = 0;
            TLRPC.TL_messageReactions tL_messageReactions2 = null;
            while (true) {
                sQLiteDatabase2 = et7Var.b;
                j = ll7Var.c;
                if (i >= 2) {
                    break;
                }
                int i2 = ll7Var.d;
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
                                TLdeserialize.readAttachPath(byteBufferValue, et7Var.getUserConfig().n);
                                byteBufferValue.reuse();
                                if (tL_messageReactions2 == null) {
                                    TLRPC.TL_messageReactions tL_messageReactions3 = TLdeserialize.reactions;
                                    j2 = fi7.X1(e, TLdeserialize);
                                    tL_messageReactions2 = tL_messageReactions3;
                                }
                                fi7.t6(TLdeserialize, tL_messageReactions);
                                SQLiteDatabase sQLiteDatabase3 = et7Var.b;
                                SQLitePreparedStatement executeFast = i == 0 ? sQLiteDatabase3.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase3.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                                fi7.E5(TLdeserialize);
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
                                    et7Var.b.executeFast("DELETE FROM tag_message_id WHERE mid = " + TLdeserialize.id).stepThis().dispose();
                                    SQLitePreparedStatement executeFast2 = et7Var.b.executeFast("REPLACE INTO tag_message_id VALUES(?, ?, ?, ?)");
                                    et7Var.f(executeFast2, TLdeserialize);
                                    executeFast2.dispose();
                                }
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = sQLiteCursor3;
                                z = true;
                                try {
                                    et7Var.p(e, z);
                                    SQLiteDatabase sQLiteDatabase4 = et7Var.b;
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
                                    sQLiteDatabase = et7Var.b;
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
                                sQLiteDatabase = et7Var.b;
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
                    ll7Var = this;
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
                cn.g3(new qn7((Object) et7Var, (Object) tL_messageReactions2, (Object) tL_messageReactions, j2, (byte) 19));
            }
            SQLiteDatabase sQLiteDatabase5 = et7Var.b;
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
        eqa eqaVar = (eqa) this.b;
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
        eqaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = eqaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (!km3.D(j)) {
            long j2 = -j;
            if (eqaVar.getMessagesController().N0(Long.valueOf(j2)) == null && (Q = eqaVar.getMessagesStorage().Q(j2)) != null) {
                eqaVar.getMessagesController().f4(Q, true);
            }
        } else if (eqaVar.getMessagesController().a2(Long.valueOf(j)) == null && (j0 = eqaVar.getMessagesStorage().j0(j)) != null) {
            eqaVar.getMessagesController().n4(j0, true, false);
        }
        TLMethod_messages_getBotCallbackAnswer tLMethod_messages_getBotCallbackAnswer = new TLMethod_messages_getBotCallbackAnswer();
        tLMethod_messages_getBotCallbackAnswer.peer = eqaVar.getMessagesController().m1(j);
        tLMethod_messages_getBotCallbackAnswer.msg_id = i;
        tLMethod_messages_getBotCallbackAnswer.game = false;
        if (bArr != null) {
            tLMethod_messages_getBotCallbackAnswer.data = bArr;
        }
        eqaVar.getConnectionsManager().sendRequest(tLMethod_messages_getBotCallbackAnswer, new zi8((Object) eqaVar, (Object) sb2, (Object) list, (byte) 15), 2);
        eqaVar.getMessagesController().v3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        l4c l4cVar = (l4c) this.b;
        et7 et7Var = (et7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = et7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.readAttachPath(byteBufferValue, hwc.h(i).n);
                    byteBufferValue.reuse();
                    if (fi7.W3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        fi7 fi7Var = new fi7(i, TLdeserialize, false, true);
                        arrayList.add(fi7Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), fi7Var.C1(true), fi7Var.A1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
        cn.g3(new m10((Object) l4cVar, i, j, (Object) arrayList, (Object) arrayList2, (byte) 13));
    }

    private final void d() {
        hqc hqcVar = (hqc) this.b;
        fi7 fi7Var = (fi7) this.e;
        fi7Var.k.originalLanguage = "und";
        hqcVar.getMessagesStorage().c2(this.c, fi7Var.k);
        hqcVar.x.remove(Integer.valueOf(this.d));
    }

    private final void e() {
        h02 h02Var = (h02) this.b;
        int i = this.d;
        MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) this.e;
        long j = this.c;
        if (i != h02Var.k0) {
            try {
                mediaMetadataRetriever.release();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        synchronized (v3d.m0) {
            h02Var.r = mediaMetadataRetriever;
        }
        if (j > 0) {
            h02Var.a = j;
        }
        h02Var.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0183  */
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
        qs0 qs0Var;
        int i2;
        long[] jArr2;
        long j4;
        long j5;
        long j6;
        qs0 qs0Var2;
        int i3;
        vs0 vs0Var;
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
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        long j7 = this.c;
        int i4 = this.d;
        int i5 = 0;
        Object obj = this.e;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_sendMessageTextDraftAction tL_sendMessageTextDraftAction = (TLRPC.TL_sendMessageTextDraftAction) obj;
                final vs0 b3 = vs0.b(((pq7) obj2).currentAccount);
                n4a n4aVar = b3.a;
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
                tk4.b(sb.toString());
                long j10 = i6;
                LongSparseArray U = b3.b.U(j9, j10);
                if ((U == null ? null : U.get(j8)) != null) {
                    tk4.b("[BotForum] onDraftNewDraft ignore " + j9 + " " + i6 + " " + j8);
                    return;
                }
                LongSparseArray U2 = n4aVar.U(j9, j10);
                if (U2 == null || U2.size() <= 0) {
                    i = i6;
                    jArr = null;
                } else {
                    long[] jArr3 = new long[U2.size()];
                    int size = U2.size();
                    i = i6;
                    for (int i7 = 0; i7 < size; i7++) {
                        jArr3[i7] = U2.keyAt(i7);
                    }
                    jArr = jArr3;
                }
                LongSparseArray U3 = n4aVar.U(j9, j10);
                qs0 qs0Var3 = (qs0) (U3 == null ? null : U3.get(j8));
                if (qs0Var3 == null) {
                    qs0 qs0Var4 = new qs0(j8, b3.getUserConfig().i());
                    j = j8;
                    n4aVar.c0(j9, j10, j, qs0Var4);
                    j3 = j10;
                    j2 = j9;
                    qs0Var = qs0Var4;
                } else {
                    j = j8;
                    j2 = j9;
                    j3 = j10;
                    qs0Var = qs0Var3;
                }
                qs0Var.d = z2;
                qs0Var.c = z;
                if (jArr != null) {
                    int length = jArr.length;
                    int i8 = 0;
                    while (i8 < length) {
                        long j11 = jArr[i8];
                        if (j11 == j) {
                            i2 = i;
                        } else {
                            Runnable runnable = ((qs0) U2.get(j11)).f;
                            if (runnable != null) {
                                cn.r(runnable);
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
                Runnable runnable2 = qs0Var.f;
                if (runnable2 != null) {
                    cn.r(runnable2);
                }
                final byte b4 = 1;
                long j13 = j2;
                qs0Var.f = new Runnable() { // from class: ms0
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
                qs0Var.g = tL_textWithEntities;
                int i11 = qs0Var.b;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.dialog_id = j13;
                tL_message.peer_id = b3.getMessagesController().B1(j13);
                tL_message.from_id = b3.getMessagesController().B1(j13);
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
                fi7 fi7Var = new fi7(b3.currentAccount, tL_message, false, true);
                fi7Var.Z1 = true;
                fi7Var.S1 = false;
                qs0Var.h = fi7Var;
                cn.h3(qs0Var.f, b3.getAppGlobalConfig().I.g(timeUnit));
                b3.getNotificationCenter().k(j38.T5, new ss0(j13, j3, qs0Var.h));
                return;
            case 1:
                TLRPC.TL_sendMessageRichMessageDraftAction tL_sendMessageRichMessageDraftAction = (TLRPC.TL_sendMessageRichMessageDraftAction) obj;
                vs0 b5 = vs0.b(((pq7) obj2).currentAccount);
                n4a n4aVar2 = b5.a;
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
                tk4.b(sb2.toString());
                long j16 = i12;
                LongSparseArray U4 = b5.b.U(j15, j16);
                if ((U4 == null ? null : U4.get(j14)) != null) {
                    tk4.b("[BotForum] onDraftNewDraft (rich_message) ignore " + j15 + " " + i12 + " " + j14);
                    return;
                }
                LongSparseArray U5 = n4aVar2.U(j15, j16);
                if (U5 == null || U5.size() <= 0) {
                    jArr2 = null;
                } else {
                    jArr2 = new long[U5.size()];
                    int size2 = U5.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        jArr2[i13] = U5.keyAt(i13);
                    }
                }
                LongSparseArray U6 = n4aVar2.U(j15, j16);
                qs0 qs0Var5 = (qs0) (U6 == null ? null : U6.get(j14));
                if (qs0Var5 == null) {
                    qs0 qs0Var6 = new qs0(j14, b5.getUserConfig().i());
                    j4 = j15;
                    n4aVar2.c0(j4, j16, j14, qs0Var6);
                    j6 = j16;
                    j5 = j14;
                    qs0Var2 = qs0Var6;
                } else {
                    j4 = j15;
                    j5 = j14;
                    j6 = j16;
                    qs0Var2 = qs0Var5;
                }
                qs0Var2.d = z4;
                qs0Var2.c = z3;
                if (jArr2 != null) {
                    int length2 = jArr2.length;
                    int i14 = 0;
                    while (i14 < length2) {
                        long j17 = jArr2[i14];
                        if (j17 == j5) {
                            i3 = i12;
                            vs0Var = b5;
                        } else {
                            Runnable runnable3 = ((qs0) U5.get(j17)).f;
                            if (runnable3 != null) {
                                cn.r(runnable3);
                            }
                            i3 = i12;
                            vs0Var = b5;
                            vs0Var.f(j4, i3, j17);
                        }
                        i14++;
                        b5 = vs0Var;
                        i12 = i3;
                    }
                }
                final int i15 = i12;
                final vs0 vs0Var2 = b5;
                Runnable runnable4 = qs0Var2.f;
                if (runnable4 != null) {
                    cn.r(runnable4);
                }
                final long j18 = j4;
                final byte b6 = 0;
                final long j19 = j5;
                qs0Var2.f = new Runnable() { // from class: ms0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b6) {
                            case 0:
                                vs0Var2.f(j18, i15, j19);
                                break;
                            default:
                                vs0Var2.f(j18, i15, j19);
                                break;
                        }
                    }
                };
                int i16 = qs0Var2.b;
                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                tL_message2.dialog_id = j18;
                tL_message2.peer_id = vs0Var2.getMessagesController().B1(j18);
                tL_message2.from_id = vs0Var2.getMessagesController().B1(j18);
                tL_message2.local_id = i16;
                tL_message2.id = i16;
                tL_message2.random_id = j5;
                tL_message2.message = "";
                tL_message2.flags |= TLObject.FLAG_13;
                tL_message2.rich_message = richMessage;
                tL_message2.date = vs0Var2.getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
                tL_message2.reply_to = tL_messageReplyHeader2;
                tL_message2.flags |= 16;
                tL_messageReplyHeader2.forum_topic = true;
                tL_messageReplyHeader2.reply_to_top_id = i15;
                tL_messageReplyHeader2.flags |= 2;
                tL_message2.media = new TLRPC.TL_messageMediaEmpty();
                tL_message2.flags |= 512;
                fi7 fi7Var2 = new fi7(vs0Var2.currentAccount, tL_message2, false, true);
                fi7Var2.Z1 = true;
                fi7Var2.S1 = false;
                qs0Var2.h = fi7Var2;
                cn.h3(qs0Var2.f, vs0Var2.getAppGlobalConfig().I.g(timeUnit));
                vs0Var2.getNotificationCenter().k(j38.T5, new ss0(j18, j6, qs0Var2.h));
                return;
            case 2:
                o oVar = (o) obj2;
                TLObject tLObject = (TLObject) obj;
                if (oVar.L0 != 0) {
                    oVar.L0 = 0;
                    oVar.Z(false);
                    if (tLObject != null) {
                        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                        pq7.v1(i4).o4(tL_contacts_resolvedPeer.users, false);
                        et7.a0(i4).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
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
                c31 c31Var = (c31) obj2;
                byte[] bArr = (byte[]) obj;
                if (c31Var.u) {
                    return;
                }
                c31Var.f.put(Long.valueOf(j7), new z21(i4, bArr));
                if (j7 == c31Var.m) {
                    c31Var.m = -1L;
                }
                if (c31Var.t || c31Var.u) {
                    return;
                }
                c31Var.t = true;
                c31Var.c.postDelayed(new a31(c31Var, b2), 16L);
                return;
            case 4:
                ((o) obj2).a(Float.valueOf(((int[]) obj)[0] / i4), Boolean.valueOf(System.currentTimeMillis() - j7 > 250));
                return;
            case 5:
                tmd tmdVar = (tmd) obj;
                zf5 zf5Var = ((yf5) obj2).c;
                if (!zf5Var.c(tmdVar, i4)) {
                    zf5Var.d("closing stale connected websocket; attempt=" + i4);
                    tmdVar.c();
                    return;
                }
                zf5Var.d("websocket connected after " + (SystemClock.elapsedRealtime() - j7) + " ms");
                vf5 vf5Var = zf5Var.o;
                try {
                    JSONArray put = new JSONArray().put(zf5Var.b);
                    StringBuilder sb3 = new StringBuilder("wallet-");
                    int i17 = zf5Var.g + 1;
                    zf5Var.g = i17;
                    sb3.append(i17);
                    zf5Var.f = sb3.toString();
                    JSONObject put2 = new JSONObject().put("operation", "subscribe").put("id", zf5Var.f).put("types", new JSONArray().put("transactions").put("account_state_change")).put("include_address_book", true).put("addresses", put).put("min_finality", "pending");
                    cn.r(vf5Var);
                    cn.h3(vf5Var, 30000L);
                    zf5Var.g(put2.toString());
                    return;
                } catch (JSONException unused) {
                    zf5Var.f("could not encode subscription");
                    return;
                }
            case 6:
                fh5 fh5Var = (fh5) obj2;
                fh5Var.getClass();
                TL_wallet.tonConnectGetPending tonconnectgetpending = new TL_wallet.tonConnectGetPending();
                long j20 = this.c;
                tonconnectgetpending.session_id = Long.valueOf(j20);
                fh5Var.f.sendRequestTyped(tonconnectgetpending, new oc(r13 ? (byte) 1 : (byte) 0), new ug5(fh5Var, (lg5) obj, j20, this.d, (byte) 0));
                return;
            case 7:
                x57 x57Var = (x57) obj2;
                TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) obj;
                try {
                    if (tL_attachMenuBots != null) {
                        x57Var.getMessagesStorage().b.executeFast("DELETE FROM attach_menu_bots").stepThis().dispose();
                        SQLitePreparedStatement executeFast = x57Var.getMessagesStorage().b.executeFast("REPLACE INTO attach_menu_bots VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = x57Var.getMessagesStorage().b.executeFast("UPDATE attach_menu_bots SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i4);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 8:
                x57 x57Var2 = (x57) obj2;
                if (((ArrayList) obj) != null && j7 != 0) {
                    x57Var2.b0[i4] = j7;
                }
                x57Var2.d1(i4, false, false);
                return;
            case 9:
                pq7 pq7Var = (pq7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                pq7Var.J4 = pq7Var.getConnectionsManager().getCurrentTime();
                TLRPC.Dialog dialog = pq7Var.v2;
                long j21 = this.c;
                if (dialog != null && j21 != dialog.id) {
                    pq7Var.z4();
                }
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) pq7Var.W.f(j21);
                pq7Var.v2 = dialog2;
                if (dialog2 != null) {
                    pq7Var.s2 = false;
                    pq7Var.m5(null);
                    pq7Var.getNotificationCenter().k(3, Boolean.TRUE);
                    return;
                }
                mv6 mv6Var = new mv6();
                mv6 mv6Var2 = new mv6();
                for (int i18 = 0; i18 < tL_help_promoData.users.size(); i18++) {
                    TLRPC.User user = tL_help_promoData.users.get(i18);
                    mv6Var.k(user.id, user);
                }
                for (int i19 = 0; i19 < tL_help_promoData.chats.size(); i19++) {
                    TLRPC.Chat chat2 = tL_help_promoData.chats.get(i19);
                    mv6Var2.k(chat2.id, chat2);
                }
                TLMethod_messages_getPeerDialogs tLMethod_messages_getPeerDialogs = new TLMethod_messages_getPeerDialogs();
                TLRPC.TL_inputDialogPeer tL_inputDialogPeer = new TLRPC.TL_inputDialogPeer();
                TLRPC.Peer peer = tL_help_promoData.peer;
                if (peer == null) {
                    TLRPC.Dialog dialog3 = pq7Var.v2;
                    if (dialog3 != null) {
                        long j22 = dialog3.id;
                        if (j22 < 0) {
                            TLRPC.Chat N0 = pq7Var.N0(Long.valueOf(-j22));
                            if (hh2.r0(N0) || N0.restricted) {
                                pq7Var.v4(pq7Var.v2);
                            }
                        } else {
                            pq7Var.v4(dialog3);
                        }
                        pq7Var.v2 = null;
                        pq7Var.m5(null);
                        pq7Var.getNotificationCenter().k(3, new Object[0]);
                        return;
                    }
                    return;
                }
                if (peer.user_id != 0) {
                    TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                    tL_inputDialogPeer.peer = tL_inputPeerUser;
                    long j23 = tL_help_promoData.peer.user_id;
                    tL_inputPeerUser.user_id = j23;
                    TLRPC.User user2 = (TLRPC.User) mv6Var.f(j23);
                    if (user2 != null) {
                        tL_inputDialogPeer.peer.access_hash = user2.access_hash;
                    }
                } else if (peer.chat_id != 0) {
                    TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                    tL_inputDialogPeer.peer = tL_inputPeerChat;
                    long j24 = tL_help_promoData.peer.chat_id;
                    tL_inputPeerChat.chat_id = j24;
                    TLRPC.Chat chat3 = (TLRPC.Chat) mv6Var2.f(j24);
                    if (chat3 != null) {
                        tL_inputDialogPeer.peer.access_hash = chat3.access_hash;
                    }
                } else {
                    TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                    tL_inputDialogPeer.peer = tL_inputPeerChannel;
                    long j25 = tL_help_promoData.peer.channel_id;
                    tL_inputPeerChannel.channel_id = j25;
                    TLRPC.Chat chat4 = (TLRPC.Chat) mv6Var2.f(j25);
                    if (chat4 != null) {
                        tL_inputDialogPeer.peer.access_hash = chat4.access_hash;
                    }
                }
                tLMethod_messages_getPeerDialogs.peers.add(tL_inputDialogPeer);
                pq7Var.t2 = pq7Var.getConnectionsManager().sendRequest(tLMethod_messages_getPeerDialogs, new bi((Object) pq7Var, this.d, (Object) tL_help_promoData, j21, (byte) 5));
                return;
            case 10:
                et7 et7Var = (et7) obj2;
                String str = (String) obj;
                try {
                    try {
                        isEmpty = str.isEmpty();
                        sQLiteDatabase = et7Var.b;
                    } catch (Throwable th) {
                        if (0 != 0) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    et7Var.p(e2, true);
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
                ((et7) obj2).getMessagesController().m4.E(j7, (TLRPC.TL_forumTopic) obj, i4);
                return;
            case 12:
                et7 et7Var2 = (et7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                try {
                    try {
                        et7Var2.b.beginTransaction();
                        TLRPC.TL_message e0 = et7Var2.e0(i4, j7);
                        e0.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                        e0.voiceTranscriptionRated = message.voiceTranscriptionRated;
                        e0.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                        e0.voiceTranscriptionForce = message.voiceTranscriptionForce;
                        e0.voiceTranscriptionId = message.voiceTranscriptionId;
                        e0.voiceTranscriptionExpanded = message.voiceTranscriptionExpanded;
                        while (true) {
                            SQLiteDatabase sQLiteDatabase2 = et7Var2.b;
                            if (i5 >= 2) {
                                sQLiteDatabase2.commitTransaction();
                                SQLiteDatabase sQLiteDatabase3 = et7Var2.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast3 = i5 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast3.requery();
                                NativeByteBuffer c = dh7.c(e0);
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
                                sQLitePreparedStatement4 = executeFast3;
                                et7Var2.p(e, true);
                                SQLiteDatabase sQLiteDatabase4 = et7Var2.b;
                                if (sQLiteDatabase4 != null) {
                                    sQLiteDatabase4.commitTransaction();
                                }
                                if (sQLitePreparedStatement4 != null) {
                                    sQLitePreparedStatement4.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                sQLitePreparedStatement3 = executeFast3;
                                SQLiteDatabase sQLiteDatabase5 = et7Var2.b;
                                if (sQLiteDatabase5 != null) {
                                    sQLiteDatabase5.commitTransaction();
                                }
                                if (sQLitePreparedStatement3 != null) {
                                    sQLitePreparedStatement3.dispose();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            case 13:
                et7 et7Var3 = (et7) obj2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj;
                try {
                    SQLiteDatabase sQLiteDatabase6 = et7Var3.b;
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
                            sQLitePreparedStatement = et7Var3.b.executeFast("UPDATE chats SET data = ? WHERE uid = ?");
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
                                    et7Var3.p(e, true);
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
                g98.b.add(Long.valueOf(j7));
                g98.j(j7, 60000L);
                g98.d.put(g98.a(i4, j7), Long.valueOf(SystemClock.elapsedRealtime() + 600000));
                g98.c();
                w51 Q = g98.h().Q(R.raw.contact_check, 36, xo6.a0(null, null, 2131749428, (String) obj));
                Q.u = true;
                Q.j();
                return;
            case 16:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj2).getMessagesController().R1().a(i4, j7, (ArrayList) obj);
                return;
            case 17:
                b();
                return;
            case 18:
                ((f81) obj2).setLoading(false);
                i01 i01Var = ((i01[]) obj)[0];
                if (i01Var != null) {
                    i01Var.dismiss();
                }
                ygb.v(i4, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(yx1.na(j7));
                    return;
                }
                return;
            case 19:
                c();
                return;
            case 20:
                d();
                return;
            case 21:
                e();
                return;
            default:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (h8c) obj, (Context) obj2);
                String M0 = xo6.M0(2131742512, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = cn.V2(xo6.V(null, null, 2131742510, c.F(i4).s(j7, true)));
                y50.v(null, 2131742502, alertDialog$Builder, null);
                return;
        }
    }

    public /* synthetic */ ll7(et7 et7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = et7Var;
        this.d = i;
        this.c = j;
        this.e = tLObject;
    }

    public /* synthetic */ ll7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public /* synthetic */ ll7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public /* synthetic */ ll7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public /* synthetic */ ll7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
