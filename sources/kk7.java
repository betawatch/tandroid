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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class kk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kk7(zz1 zz1Var, int i, MediaMetadataRetriever mediaMetadataRetriever, long j) {
        this.a = (byte) 21;
        this.b = zz1Var;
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
        kk7 kk7Var = this;
        ms7 ms7Var = (ms7) kk7Var.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) kk7Var.e;
        try {
            long e = ms7Var.getUserConfig().e();
            ms7Var.b.beginTransaction();
            long j2 = 0;
            int i = 0;
            TLRPC.TL_messageReactions tL_messageReactions2 = null;
            while (true) {
                sQLiteDatabase2 = ms7Var.b;
                j = kk7Var.c;
                if (i >= 2) {
                    break;
                }
                int i2 = kk7Var.d;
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
                                TLdeserialize.readAttachPath(byteBufferValue, ms7Var.getUserConfig().n);
                                byteBufferValue.reuse();
                                if (tL_messageReactions2 == null) {
                                    TLRPC.TL_messageReactions tL_messageReactions3 = TLdeserialize.reactions;
                                    j2 = hh7.X1(e, TLdeserialize);
                                    tL_messageReactions2 = tL_messageReactions3;
                                }
                                hh7.t6(TLdeserialize, tL_messageReactions);
                                SQLiteDatabase sQLiteDatabase3 = ms7Var.b;
                                SQLitePreparedStatement executeFast = i == 0 ? sQLiteDatabase3.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase3.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                                hh7.E5(TLdeserialize);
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
                                    ms7Var.b.executeFast("DELETE FROM tag_message_id WHERE mid = " + TLdeserialize.id).stepThis().dispose();
                                    SQLitePreparedStatement executeFast2 = ms7Var.b.executeFast("REPLACE INTO tag_message_id VALUES(?, ?, ?, ?)");
                                    ms7Var.f(executeFast2, TLdeserialize);
                                    executeFast2.dispose();
                                }
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = sQLiteCursor3;
                                z = true;
                                try {
                                    ms7Var.p(e, z);
                                    SQLiteDatabase sQLiteDatabase4 = ms7Var.b;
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
                                    sQLiteDatabase = ms7Var.b;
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
                                sQLiteDatabase = ms7Var.b;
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
                    kk7Var = this;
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
                an.h3(new dn7((Object) ms7Var, (Object) tL_messageReactions2, (Object) tL_messageReactions, j2, (byte) 19));
            }
            SQLiteDatabase sQLiteDatabase5 = ms7Var.b;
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
        TLRPC.Chat R;
        TLRPC.User k0;
        xoa xoaVar = (xoa) this.b;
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
        xoaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = xoaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (!cm3.D(j)) {
            long j2 = -j;
            if (xoaVar.getMessagesController().O0(Long.valueOf(j2)) == null && (R = xoaVar.getMessagesStorage().R(j2)) != null) {
                xoaVar.getMessagesController().h4(R, true);
            }
        } else if (xoaVar.getMessagesController().b2(Long.valueOf(j)) == null && (k0 = xoaVar.getMessagesStorage().k0(j)) != null) {
            xoaVar.getMessagesController().p4(k0, true, false);
        }
        h4d h4dVar = new h4d();
        h4dVar.peer = xoaVar.getMessagesController().n1(j);
        h4dVar.msg_id = i;
        h4dVar.game = false;
        if (bArr != null) {
            h4dVar.data = bArr;
        }
        xoaVar.getConnectionsManager().sendRequest(h4dVar, new l39(xoaVar, sb2, list, (byte) 11), 2);
        xoaVar.getMessagesController().w3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        hmd hmdVar = (hmd) this.b;
        ms7 ms7Var = (ms7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = ms7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.readAttachPath(byteBufferValue, aee.h(i).n);
                    byteBufferValue.reuse();
                    if (hh7.W3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        hh7 hh7Var = new hh7(i, TLdeserialize, false, true);
                        arrayList.add(hh7Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), hh7Var.C1(true), hh7Var.A1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            lk4.g(e, true);
        }
        an.h3(new k10((Object) hmdVar, i, j, (Object) arrayList, (Object) arrayList2, (byte) 13));
    }

    private final void d() {
        z7e z7eVar = (z7e) this.b;
        hh7 hh7Var = (hh7) this.e;
        hh7Var.k.originalLanguage = "und";
        z7eVar.getMessagesStorage().d2(this.c, hh7Var.k);
        z7eVar.y.remove(Integer.valueOf(this.d));
    }

    private final void e() {
        zz1 zz1Var = (zz1) this.b;
        int i = this.d;
        MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) this.e;
        long j = this.c;
        if (i != zz1Var.k0) {
            try {
                mediaMetadataRetriever.release();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        synchronized (mle.m0) {
            zz1Var.r = mediaMetadataRetriever;
        }
        if (j > 0) {
            zz1Var.a = j;
        }
        zz1Var.invalidate();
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
        ls0 ls0Var;
        int i2;
        long[] jArr2;
        long j4;
        long j5;
        long j6;
        ls0 ls0Var2;
        int i3;
        qs0 qs0Var;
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
                final qs0 b3 = qs0.b(((wp7) obj2).currentAccount);
                h3a h3aVar = b3.a;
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
                lk4.b(sb.toString());
                long j10 = i6;
                LongSparseArray B = b3.b.B(j9, j10);
                if ((B == null ? null : B.get(j8)) != null) {
                    lk4.b("[BotForum] onDraftNewDraft ignore " + j9 + " " + i6 + " " + j8);
                    return;
                }
                LongSparseArray B2 = h3aVar.B(j9, j10);
                if (B2 == null || B2.size() <= 0) {
                    i = i6;
                    jArr = null;
                } else {
                    long[] jArr3 = new long[B2.size()];
                    int size = B2.size();
                    i = i6;
                    for (int i7 = 0; i7 < size; i7++) {
                        jArr3[i7] = B2.keyAt(i7);
                    }
                    jArr = jArr3;
                }
                LongSparseArray B3 = h3aVar.B(j9, j10);
                ls0 ls0Var3 = (ls0) (B3 == null ? null : B3.get(j8));
                if (ls0Var3 == null) {
                    ls0 ls0Var4 = new ls0(j8, b3.getUserConfig().i());
                    j = j8;
                    h3aVar.R(j9, j10, j, ls0Var4);
                    j3 = j10;
                    j2 = j9;
                    ls0Var = ls0Var4;
                } else {
                    j = j8;
                    j2 = j9;
                    j3 = j10;
                    ls0Var = ls0Var3;
                }
                ls0Var.d = z2;
                ls0Var.c = z;
                if (jArr != null) {
                    int length = jArr.length;
                    int i8 = 0;
                    while (i8 < length) {
                        long j11 = jArr[i8];
                        if (j11 == j) {
                            i2 = i;
                        } else {
                            Runnable runnable = ((ls0) B2.get(j11)).f;
                            if (runnable != null) {
                                an.r(runnable);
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
                Runnable runnable2 = ls0Var.f;
                if (runnable2 != null) {
                    an.r(runnable2);
                }
                final byte b4 = 1;
                long j13 = j2;
                ls0Var.f = new Runnable() { // from class: hs0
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
                ls0Var.g = tL_textWithEntities;
                int i11 = ls0Var.b;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.dialog_id = j13;
                tL_message.peer_id = b3.getMessagesController().C1(j13);
                tL_message.from_id = b3.getMessagesController().C1(j13);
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
                hh7 hh7Var = new hh7(b3.currentAccount, tL_message, false, true);
                hh7Var.Z1 = true;
                hh7Var.S1 = false;
                ls0Var.h = hh7Var;
                an.i3(ls0Var.f, b3.getAppGlobalConfig().H.g(timeUnit));
                b3.getNotificationCenter().k(q28.T5, new ns0(j13, j3, ls0Var.h));
                return;
            case 1:
                TLRPC.TL_sendMessageRichMessageDraftAction tL_sendMessageRichMessageDraftAction = (TLRPC.TL_sendMessageRichMessageDraftAction) obj;
                qs0 b5 = qs0.b(((wp7) obj2).currentAccount);
                h3a h3aVar2 = b5.a;
                long j14 = tL_sendMessageRichMessageDraftAction.random_id;
                j6c j6cVar = tL_sendMessageRichMessageDraftAction.rich_message;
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
                lk4.b(sb2.toString());
                long j16 = i12;
                LongSparseArray B4 = b5.b.B(j15, j16);
                if ((B4 == null ? null : B4.get(j14)) != null) {
                    lk4.b("[BotForum] onDraftNewDraft (rich_message) ignore " + j15 + " " + i12 + " " + j14);
                    return;
                }
                LongSparseArray B5 = h3aVar2.B(j15, j16);
                if (B5 == null || B5.size() <= 0) {
                    jArr2 = null;
                } else {
                    jArr2 = new long[B5.size()];
                    int size2 = B5.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        jArr2[i13] = B5.keyAt(i13);
                    }
                }
                LongSparseArray B6 = h3aVar2.B(j15, j16);
                ls0 ls0Var5 = (ls0) (B6 == null ? null : B6.get(j14));
                if (ls0Var5 == null) {
                    ls0 ls0Var6 = new ls0(j14, b5.getUserConfig().i());
                    j4 = j15;
                    h3aVar2.R(j4, j16, j14, ls0Var6);
                    j6 = j16;
                    j5 = j14;
                    ls0Var2 = ls0Var6;
                } else {
                    j4 = j15;
                    j5 = j14;
                    j6 = j16;
                    ls0Var2 = ls0Var5;
                }
                ls0Var2.d = z4;
                ls0Var2.c = z3;
                if (jArr2 != null) {
                    int length2 = jArr2.length;
                    int i14 = 0;
                    while (i14 < length2) {
                        long j17 = jArr2[i14];
                        if (j17 == j5) {
                            i3 = i12;
                            qs0Var = b5;
                        } else {
                            Runnable runnable3 = ((ls0) B5.get(j17)).f;
                            if (runnable3 != null) {
                                an.r(runnable3);
                            }
                            i3 = i12;
                            qs0Var = b5;
                            qs0Var.f(j4, i3, j17);
                        }
                        i14++;
                        b5 = qs0Var;
                        i12 = i3;
                    }
                }
                final int i15 = i12;
                final qs0 qs0Var2 = b5;
                Runnable runnable4 = ls0Var2.f;
                if (runnable4 != null) {
                    an.r(runnable4);
                }
                final long j18 = j4;
                final byte b6 = 0;
                final long j19 = j5;
                ls0Var2.f = new Runnable() { // from class: hs0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b6) {
                            case 0:
                                qs0Var2.f(j18, i15, j19);
                                break;
                            default:
                                qs0Var2.f(j18, i15, j19);
                                break;
                        }
                    }
                };
                int i16 = ls0Var2.b;
                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                tL_message2.dialog_id = j18;
                tL_message2.peer_id = qs0Var2.getMessagesController().C1(j18);
                tL_message2.from_id = qs0Var2.getMessagesController().C1(j18);
                tL_message2.local_id = i16;
                tL_message2.id = i16;
                tL_message2.random_id = j5;
                tL_message2.message = "";
                tL_message2.flags |= TLObject.FLAG_13;
                tL_message2.rich_message = j6cVar;
                tL_message2.date = qs0Var2.getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
                tL_message2.reply_to = tL_messageReplyHeader2;
                tL_message2.flags |= 16;
                tL_messageReplyHeader2.forum_topic = true;
                tL_messageReplyHeader2.reply_to_top_id = i15;
                tL_messageReplyHeader2.flags |= 2;
                tL_message2.media = new TLRPC.TL_messageMediaEmpty();
                tL_message2.flags |= 512;
                hh7 hh7Var2 = new hh7(qs0Var2.currentAccount, tL_message2, false, true);
                hh7Var2.Z1 = true;
                hh7Var2.S1 = false;
                ls0Var2.h = hh7Var2;
                an.i3(ls0Var2.f, qs0Var2.getAppGlobalConfig().H.g(timeUnit));
                qs0Var2.getNotificationCenter().k(q28.T5, new ns0(j18, j6, ls0Var2.h));
                return;
            case 2:
                o oVar = (o) obj2;
                TLObject tLObject = (TLObject) obj;
                if (oVar.L0 != 0) {
                    oVar.L0 = 0;
                    oVar.Z(false);
                    if (tLObject != null) {
                        aic aicVar = (aic) tLObject;
                        wp7.w1(i4).q4(aicVar.users, false);
                        ms7.b0(i4).r1(aicVar.users, aicVar.chats, false, true);
                        if (aicVar.users.isEmpty()) {
                            return;
                        }
                        oVar.N(j7, aicVar.users.get(0));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                v21 v21Var = (v21) obj2;
                byte[] bArr = (byte[]) obj;
                if (v21Var.u) {
                    return;
                }
                v21Var.f.put(Long.valueOf(j7), new s21(i4, bArr));
                if (j7 == v21Var.m) {
                    v21Var.m = -1L;
                }
                if (v21Var.t || v21Var.u) {
                    return;
                }
                v21Var.t = true;
                v21Var.c.postDelayed(new t21(v21Var, b2), 16L);
                return;
            case 4:
                ((o) obj2).a(Float.valueOf(((int[]) obj)[0] / i4), Boolean.valueOf(System.currentTimeMillis() - j7 > 250));
                return;
            case 5:
                k4f k4fVar = (k4f) obj;
                pf5 pf5Var = ((of5) obj2).c;
                if (!pf5Var.c(k4fVar, i4)) {
                    pf5Var.d("closing stale connected websocket; attempt=" + i4);
                    k4fVar.c();
                    return;
                }
                pf5Var.d("websocket connected after " + (SystemClock.elapsedRealtime() - j7) + " ms");
                lf5 lf5Var = pf5Var.o;
                try {
                    JSONArray put = new JSONArray().put(pf5Var.b);
                    StringBuilder sb3 = new StringBuilder("wallet-");
                    int i17 = pf5Var.g + 1;
                    pf5Var.g = i17;
                    sb3.append(i17);
                    pf5Var.f = sb3.toString();
                    JSONObject put2 = new JSONObject().put("operation", "subscribe").put("id", pf5Var.f).put("types", new JSONArray().put("transactions").put("account_state_change")).put("include_address_book", true).put("addresses", put).put("min_finality", "pending");
                    an.r(lf5Var);
                    an.i3(lf5Var, 30000L);
                    pf5Var.g(put2.toString());
                    return;
                } catch (JSONException unused) {
                    pf5Var.f("could not encode subscription");
                    return;
                }
            case 6:
                ug5 ug5Var = (ug5) obj2;
                ug5Var.getClass();
                hjd hjdVar = new hjd();
                long j20 = this.c;
                hjdVar.session_id = Long.valueOf(j20);
                ug5Var.f.sendRequestTyped(hjdVar, new oc(r13 ? (byte) 1 : (byte) 0), new kg5(ug5Var, (bg5) obj, j20, this.d, (byte) 0));
                return;
            case 7:
                c57 c57Var = (c57) obj2;
                TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) obj;
                try {
                    if (tL_attachMenuBots != null) {
                        c57Var.getMessagesStorage().b.executeFast("DELETE FROM attach_menu_bots").stepThis().dispose();
                        SQLitePreparedStatement executeFast = c57Var.getMessagesStorage().b.executeFast("REPLACE INTO attach_menu_bots VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = c57Var.getMessagesStorage().b.executeFast("UPDATE attach_menu_bots SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i4);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 8:
                c57 c57Var2 = (c57) obj2;
                if (((ArrayList) obj) != null && j7 != 0) {
                    c57Var2.b0[i4] = j7;
                }
                c57Var2.d1(i4, false, false);
                return;
            case 9:
                wp7 wp7Var = (wp7) obj2;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) obj;
                wp7Var.J4 = wp7Var.getConnectionsManager().getCurrentTime();
                TLRPC.Dialog dialog = wp7Var.v2;
                long j21 = this.c;
                if (dialog != null && j21 != dialog.id) {
                    wp7Var.B4();
                }
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) wp7Var.W.f(j21);
                wp7Var.v2 = dialog2;
                if (dialog2 != null) {
                    wp7Var.s2 = false;
                    wp7Var.o5(null);
                    wp7Var.getNotificationCenter().k(3, Boolean.TRUE);
                    return;
                }
                dv6 dv6Var = new dv6();
                dv6 dv6Var2 = new dv6();
                for (int i18 = 0; i18 < tL_help_promoData.users.size(); i18++) {
                    TLRPC.User user = tL_help_promoData.users.get(i18);
                    dv6Var.k(user.id, user);
                }
                for (int i19 = 0; i19 < tL_help_promoData.chats.size(); i19++) {
                    TLRPC.Chat chat2 = tL_help_promoData.chats.get(i19);
                    dv6Var2.k(chat2.id, chat2);
                }
                a6d a6dVar = new a6d();
                b3c b3cVar = new b3c();
                TLRPC.Peer peer = tL_help_promoData.peer;
                if (peer == null) {
                    TLRPC.Dialog dialog3 = wp7Var.v2;
                    if (dialog3 != null) {
                        long j22 = dialog3.id;
                        if (j22 < 0) {
                            TLRPC.Chat O0 = wp7Var.O0(Long.valueOf(-j22));
                            if (xg2.r0(O0) || O0.restricted) {
                                wp7Var.x4(wp7Var.v2);
                            }
                        } else {
                            wp7Var.x4(dialog3);
                        }
                        wp7Var.v2 = null;
                        wp7Var.o5(null);
                        wp7Var.getNotificationCenter().k(3, new Object[0]);
                        return;
                    }
                    return;
                }
                if (peer.user_id != 0) {
                    TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                    b3cVar.peer = tL_inputPeerUser;
                    long j23 = tL_help_promoData.peer.user_id;
                    tL_inputPeerUser.user_id = j23;
                    TLRPC.User user2 = (TLRPC.User) dv6Var.f(j23);
                    if (user2 != null) {
                        b3cVar.peer.access_hash = user2.access_hash;
                    }
                } else if (peer.chat_id != 0) {
                    TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                    b3cVar.peer = tL_inputPeerChat;
                    long j24 = tL_help_promoData.peer.chat_id;
                    tL_inputPeerChat.chat_id = j24;
                    TLRPC.Chat chat3 = (TLRPC.Chat) dv6Var2.f(j24);
                    if (chat3 != null) {
                        b3cVar.peer.access_hash = chat3.access_hash;
                    }
                } else {
                    TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                    b3cVar.peer = tL_inputPeerChannel;
                    long j25 = tL_help_promoData.peer.channel_id;
                    tL_inputPeerChannel.channel_id = j25;
                    TLRPC.Chat chat4 = (TLRPC.Chat) dv6Var2.f(j25);
                    if (chat4 != null) {
                        b3cVar.peer.access_hash = chat4.access_hash;
                    }
                }
                a6dVar.peers.add(b3cVar);
                wp7Var.t2 = wp7Var.getConnectionsManager().sendRequest(a6dVar, new ai((Object) wp7Var, this.d, (Object) tL_help_promoData, j21, (byte) 5));
                return;
            case 10:
                ms7 ms7Var = (ms7) obj2;
                String str = (String) obj;
                try {
                    try {
                        isEmpty = str.isEmpty();
                        sQLiteDatabase = ms7Var.b;
                    } catch (Throwable th) {
                        if (0 != 0) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    ms7Var.p(e2, true);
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
                ((ms7) obj2).getMessagesController().m4.E(j7, (TLRPC.TL_forumTopic) obj, i4);
                return;
            case 12:
                ms7 ms7Var2 = (ms7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                try {
                    try {
                        ms7Var2.b.beginTransaction();
                        TLRPC.TL_message f0 = ms7Var2.f0(i4, j7);
                        f0.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                        f0.voiceTranscriptionRated = message.voiceTranscriptionRated;
                        f0.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                        f0.voiceTranscriptionForce = message.voiceTranscriptionForce;
                        f0.voiceTranscriptionId = message.voiceTranscriptionId;
                        f0.voiceTranscriptionExpanded = message.voiceTranscriptionExpanded;
                        while (true) {
                            SQLiteDatabase sQLiteDatabase2 = ms7Var2.b;
                            if (i5 >= 2) {
                                sQLiteDatabase2.commitTransaction();
                                SQLiteDatabase sQLiteDatabase3 = ms7Var2.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast3 = i5 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast3.requery();
                                NativeByteBuffer c = fg7.c(f0);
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
                                ms7Var2.p(e, true);
                                SQLiteDatabase sQLiteDatabase4 = ms7Var2.b;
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
                                SQLiteDatabase sQLiteDatabase5 = ms7Var2.b;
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
                ms7 ms7Var3 = (ms7) obj2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj;
                try {
                    SQLiteDatabase sQLiteDatabase6 = ms7Var3.b;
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
                            sQLitePreparedStatement = ms7Var3.b.executeFast("UPDATE chats SET data = ? WHERE uid = ?");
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
                                    ms7Var3.p(e, true);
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
                e88.b.add(Long.valueOf(j7));
                e88.j(j7, 60000L);
                e88.d.put(e88.a(i4, j7), Long.valueOf(SystemClock.elapsedRealtime() + 600000));
                e88.c();
                p51 Q = e88.h().Q(R.raw.contact_check, 36, oo6.a0(null, null, 2131749431, (String) obj));
                Q.u = true;
                Q.j();
                return;
            case 16:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj2).getMessagesController().S1().a(i4, j7, (ArrayList) obj);
                return;
            case 17:
                b();
                return;
            case 18:
                ((y71) obj2).setLoading(false);
                d01 d01Var = ((d01[]) obj)[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                }
                tfb.v(i4, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(qx1.ra(j7));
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
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (bqd) obj, (Context) obj2);
                String M0 = oo6.M0(2131742515, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = an.W2(oo6.V(null, null, 2131742513, c.F(i4).s(j7, true)));
                w50.v(null, 2131742505, alertDialog$Builder, null);
                return;
        }
    }

    public /* synthetic */ kk7(ms7 ms7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = ms7Var;
        this.d = i;
        this.c = j;
        this.e = tLObject;
    }

    public /* synthetic */ kk7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public /* synthetic */ kk7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public /* synthetic */ kk7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public /* synthetic */ kk7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
