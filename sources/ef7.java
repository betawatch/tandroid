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
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ef7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ef7(gy1 gy1Var, int i, MediaMetadataRetriever mediaMetadataRetriever, long j) {
        this.a = (byte) 21;
        this.b = gy1Var;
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
        ef7 ef7Var = this;
        cn7 cn7Var = (cn7) ef7Var.b;
        iic iicVar = (iic) ef7Var.e;
        try {
            long e = cn7Var.getUserConfig().e();
            cn7Var.b.beginTransaction();
            long j2 = 0;
            int i = 0;
            iic iicVar2 = null;
            while (true) {
                sQLiteDatabase2 = cn7Var.b;
                j = ef7Var.c;
                if (i >= 2) {
                    break;
                }
                int i2 = ef7Var.d;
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
                                TLdeserialize.readAttachPath(byteBufferValue, cn7Var.getUserConfig().n);
                                byteBufferValue.reuse();
                                if (iicVar2 == null) {
                                    iic iicVar3 = TLdeserialize.reactions;
                                    j2 = dc7.Y1(e, TLdeserialize);
                                    iicVar2 = iicVar3;
                                }
                                dc7.v6(TLdeserialize, iicVar);
                                SQLiteDatabase sQLiteDatabase3 = cn7Var.b;
                                SQLitePreparedStatement executeFast = i == 0 ? sQLiteDatabase3.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase3.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                                dc7.G5(TLdeserialize);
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
                                    cn7Var.b.executeFast("DELETE FROM tag_message_id WHERE mid = " + TLdeserialize.id).stepThis().dispose();
                                    SQLitePreparedStatement executeFast2 = cn7Var.b.executeFast("REPLACE INTO tag_message_id VALUES(?, ?, ?, ?)");
                                    cn7Var.f(executeFast2, TLdeserialize);
                                    executeFast2.dispose();
                                }
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = sQLiteCursor3;
                                z = true;
                                try {
                                    cn7Var.p(e, z);
                                    SQLiteDatabase sQLiteDatabase4 = cn7Var.b;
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
                                    sQLiteDatabase = cn7Var.b;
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
                                sQLiteDatabase = cn7Var.b;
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
                    ef7Var = this;
                } catch (Exception e3) {
                    e = e3;
                    sQLiteCursor3 = sQLiteCursor2;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor3 = sQLiteCursor2;
                }
            }
            sQLiteDatabase2.commitTransaction();
            if (j == e && iicVar2 != null && (arrayList = iicVar2.results) != null && (!arrayList.isEmpty() || iicVar == null || !iicVar.results.isEmpty())) {
                nm.h3(new qh7((Object) cn7Var, (Object) iicVar2, (Object) iicVar, j2, (byte) 19));
            }
            SQLiteDatabase sQLiteDatabase5 = cn7Var.b;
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
        bxb S;
        k2d l0;
        oha ohaVar = (oha) this.b;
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
        ohaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = ohaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (!gj3.D(j)) {
            long j2 = -j;
            if (ohaVar.getMessagesController().O0(Long.valueOf(j2)) == null && (S = ohaVar.getMessagesStorage().S(j2)) != null) {
                ohaVar.getMessagesController().f4(S, true);
            }
        } else if (ohaVar.getMessagesController().b2(Long.valueOf(j)) == null && (l0 = ohaVar.getMessagesStorage().l0(j)) != null) {
            ohaVar.getMessagesController().n4(l0, true, false);
        }
        l0e l0eVar = new l0e();
        l0eVar.peer = ohaVar.getMessagesController().n1(j);
        l0eVar.msg_id = i;
        l0eVar.game = false;
        if (bArr != null) {
            l0eVar.data = bArr;
        }
        ohaVar.getConnectionsManager().sendRequest(l0eVar, new pc8((Object) ohaVar, (Object) sb2, (Object) list, (byte) 14), 2);
        ohaVar.getMessagesController().u3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        zhe zheVar = (zhe) this.b;
        cn7 cn7Var = (cn7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = cn7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    TLdeserialize.readAttachPath(byteBufferValue, t9f.h(i).n);
                    byteBufferValue.reuse();
                    if (dc7.Y3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        dc7 dc7Var = new dc7(i, TLdeserialize, false, true);
                        arrayList.add(dc7Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), dc7Var.D1(true), dc7Var.B1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
        nm.h3(new v00((Object) zheVar, i, j, (Object) arrayList, (Object) arrayList2, (byte) 14));
    }

    private final void d() {
        x3f x3fVar = (x3f) this.b;
        dc7 dc7Var = (dc7) this.e;
        dc7Var.k.originalLanguage = "und";
        x3fVar.getMessagesStorage().e2(this.c, dc7Var.k);
        x3fVar.y.remove(Integer.valueOf(this.d));
    }

    private final void e() {
        gy1 gy1Var = (gy1) this.b;
        int i = this.d;
        MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) this.e;
        long j = this.c;
        if (i != gy1Var.k0) {
            try {
                mediaMetadataRetriever.release();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        synchronized (khf.m0) {
            gy1Var.r = mediaMetadataRetriever;
        }
        if (j > 0) {
            gy1Var.a = j;
        }
        gy1Var.invalidate();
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
        nr0 nr0Var;
        int i2;
        long[] jArr2;
        long j4;
        long j5;
        long j6;
        nr0 nr0Var2;
        int i3;
        sr0 sr0Var;
        boolean isEmpty;
        SQLiteDatabase sQLiteDatabase;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteCursor queryFinalized;
        bxb bxbVar;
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
                zqc zqcVar = (zqc) obj;
                final sr0 b3 = sr0.b(((mk7) obj2).currentAccount);
                j75 j75Var = b3.a;
                long j8 = zqcVar.random_id;
                TLRPC.TL_textWithEntities tL_textWithEntities = zqcVar.text;
                boolean z = zqcVar.can_stop;
                boolean z2 = zqcVar.keep_on_stop;
                StringBuilder sb = new StringBuilder("[BotForum] onDraftNewDraft ");
                long j9 = this.c;
                sb.append(j9);
                sb.append(" ");
                int i6 = this.d;
                sb.append(i6);
                sb.append(" ");
                sb.append(j8);
                ug4.b(sb.toString());
                long j10 = i6;
                LongSparseArray z3 = b3.b.z(j9, j10);
                if ((z3 == null ? null : z3.get(j8)) != null) {
                    ug4.b("[BotForum] onDraftNewDraft ignore " + j9 + " " + i6 + " " + j8);
                    return;
                }
                LongSparseArray z4 = j75Var.z(j9, j10);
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
                LongSparseArray z5 = j75Var.z(j9, j10);
                nr0 nr0Var3 = (nr0) (z5 == null ? null : z5.get(j8));
                if (nr0Var3 == null) {
                    nr0 nr0Var4 = new nr0(j8, b3.getUserConfig().i());
                    j = j8;
                    j75Var.J(j9, j10, j, nr0Var4);
                    j3 = j10;
                    j2 = j9;
                    nr0Var = nr0Var4;
                } else {
                    j = j8;
                    j2 = j9;
                    j3 = j10;
                    nr0Var = nr0Var3;
                }
                nr0Var.d = z2;
                nr0Var.c = z;
                if (jArr != null) {
                    int length = jArr.length;
                    int i8 = 0;
                    while (i8 < length) {
                        long j11 = jArr[i8];
                        if (j11 == j) {
                            i2 = i;
                        } else {
                            Runnable runnable = ((nr0) z4.get(j11)).f;
                            if (runnable != null) {
                                nm.r(runnable);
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
                Runnable runnable2 = nr0Var.f;
                if (runnable2 != null) {
                    nm.r(runnable2);
                }
                final byte b4 = 1;
                long j13 = j2;
                nr0Var.f = new Runnable() { // from class: jr0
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
                nr0Var.g = tL_textWithEntities;
                int i11 = nr0Var.b;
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
                dc7 dc7Var = new dc7(b3.currentAccount, tL_message, false, true);
                dc7Var.Z1 = true;
                dc7Var.S1 = false;
                nr0Var.h = dc7Var;
                nm.i3(nr0Var.f, b3.getAppGlobalConfig().I.g(timeUnit));
                b3.getNotificationCenter().k(ex7.T5, new pr0(j13, j3, nr0Var.h));
                return;
            case 1:
                xqc xqcVar = (xqc) obj;
                sr0 b5 = sr0.b(((mk7) obj2).currentAccount);
                j75 j75Var2 = b5.a;
                long j14 = xqcVar.random_id;
                qoc qocVar = xqcVar.rich_message;
                boolean z6 = xqcVar.can_stop;
                boolean z7 = xqcVar.keep_on_stop;
                StringBuilder sb2 = new StringBuilder("[BotForum] onDraftNewDraft (rich_message) ");
                long j15 = this.c;
                sb2.append(j15);
                sb2.append(" ");
                int i12 = this.d;
                sb2.append(i12);
                sb2.append(" ");
                sb2.append(j14);
                ug4.b(sb2.toString());
                long j16 = i12;
                LongSparseArray z8 = b5.b.z(j15, j16);
                if ((z8 == null ? null : z8.get(j14)) != null) {
                    ug4.b("[BotForum] onDraftNewDraft (rich_message) ignore " + j15 + " " + i12 + " " + j14);
                    return;
                }
                LongSparseArray z9 = j75Var2.z(j15, j16);
                if (z9 == null || z9.size() <= 0) {
                    jArr2 = null;
                } else {
                    jArr2 = new long[z9.size()];
                    int size2 = z9.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        jArr2[i13] = z9.keyAt(i13);
                    }
                }
                LongSparseArray z10 = j75Var2.z(j15, j16);
                nr0 nr0Var5 = (nr0) (z10 == null ? null : z10.get(j14));
                if (nr0Var5 == null) {
                    nr0 nr0Var6 = new nr0(j14, b5.getUserConfig().i());
                    j4 = j15;
                    j75Var2.J(j4, j16, j14, nr0Var6);
                    j6 = j16;
                    j5 = j14;
                    nr0Var2 = nr0Var6;
                } else {
                    j4 = j15;
                    j5 = j14;
                    j6 = j16;
                    nr0Var2 = nr0Var5;
                }
                nr0Var2.d = z7;
                nr0Var2.c = z6;
                if (jArr2 != null) {
                    int length2 = jArr2.length;
                    int i14 = 0;
                    while (i14 < length2) {
                        long j17 = jArr2[i14];
                        if (j17 == j5) {
                            i3 = i12;
                            sr0Var = b5;
                        } else {
                            Runnable runnable3 = ((nr0) z9.get(j17)).f;
                            if (runnable3 != null) {
                                nm.r(runnable3);
                            }
                            i3 = i12;
                            sr0Var = b5;
                            sr0Var.f(j4, i3, j17);
                        }
                        i14++;
                        b5 = sr0Var;
                        i12 = i3;
                    }
                }
                final int i15 = i12;
                final sr0 sr0Var2 = b5;
                Runnable runnable4 = nr0Var2.f;
                if (runnable4 != null) {
                    nm.r(runnable4);
                }
                final long j18 = j4;
                final byte b6 = 0;
                final long j19 = j5;
                nr0Var2.f = new Runnable() { // from class: jr0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b6) {
                            case 0:
                                sr0Var2.f(j18, i15, j19);
                                break;
                            default:
                                sr0Var2.f(j18, i15, j19);
                                break;
                        }
                    }
                };
                int i16 = nr0Var2.b;
                TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
                tL_message2.dialog_id = j18;
                tL_message2.peer_id = sr0Var2.getMessagesController().C1(j18);
                tL_message2.from_id = sr0Var2.getMessagesController().C1(j18);
                tL_message2.local_id = i16;
                tL_message2.id = i16;
                tL_message2.random_id = j5;
                tL_message2.message = "";
                tL_message2.flags |= TLObject.FLAG_13;
                tL_message2.rich_message = qocVar;
                tL_message2.date = sr0Var2.getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
                tL_message2.reply_to = tL_messageReplyHeader2;
                tL_message2.flags |= 16;
                tL_messageReplyHeader2.forum_topic = true;
                tL_messageReplyHeader2.reply_to_top_id = i15;
                tL_messageReplyHeader2.flags |= 2;
                tL_message2.media = new TLRPC.TL_messageMediaEmpty();
                tL_message2.flags |= 512;
                dc7 dc7Var2 = new dc7(sr0Var2.currentAccount, tL_message2, false, true);
                dc7Var2.Z1 = true;
                dc7Var2.S1 = false;
                nr0Var2.h = dc7Var2;
                nm.i3(nr0Var2.f, sr0Var2.getAppGlobalConfig().I.g(timeUnit));
                sr0Var2.getNotificationCenter().k(ex7.T5, new pr0(j18, j6, nr0Var2.h));
                return;
            case 2:
                l lVar = (l) obj2;
                TLObject tLObject = (TLObject) obj;
                if (lVar.L0 != 0) {
                    lVar.L0 = 0;
                    lVar.Z(false);
                    if (tLObject != null) {
                        fad fadVar = (fad) tLObject;
                        mk7.w1(i4).o4(fadVar.users, false);
                        cn7.c0(i4).s1(fadVar.users, fadVar.chats, false, true);
                        if (fadVar.users.isEmpty()) {
                            return;
                        }
                        lVar.N(j7, fadVar.users.get(0));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                v11 v11Var = (v11) obj2;
                byte[] bArr = (byte[]) obj;
                if (v11Var.u) {
                    return;
                }
                v11Var.f.put(Long.valueOf(j7), new s11(i4, bArr));
                if (j7 == v11Var.m) {
                    v11Var.m = -1L;
                }
                if (v11Var.t || v11Var.u) {
                    return;
                }
                v11Var.t = true;
                v11Var.c.postDelayed(new t11(v11Var, b2), 16L);
                return;
            case 4:
                ((p) obj2).a(Float.valueOf(((int[]) obj)[0] / i4), Boolean.valueOf(System.currentTimeMillis() - j7 > 250));
                return;
            case 5:
                e0g e0gVar = (e0g) obj;
                pb5 pb5Var = ((ob5) obj2).c;
                if (!pb5Var.c(e0gVar, i4)) {
                    pb5Var.d("closing stale connected websocket; attempt=" + i4);
                    e0gVar.c();
                    return;
                }
                pb5Var.d("websocket connected after " + (SystemClock.elapsedRealtime() - j7) + " ms");
                lb5 lb5Var = pb5Var.o;
                try {
                    JSONArray put = new JSONArray().put(pb5Var.b);
                    StringBuilder sb3 = new StringBuilder("wallet-");
                    int i17 = pb5Var.g + 1;
                    pb5Var.g = i17;
                    sb3.append(i17);
                    pb5Var.f = sb3.toString();
                    JSONObject put2 = new JSONObject().put("operation", "subscribe").put("id", pb5Var.f).put("types", new JSONArray().put("transactions").put("account_state_change")).put("include_address_book", true).put("addresses", put).put("min_finality", "pending");
                    nm.r(lb5Var);
                    nm.i3(lb5Var, 30000L);
                    pb5Var.g(put2.toString());
                    return;
                } catch (JSONException unused) {
                    pb5Var.f("could not encode subscription");
                    return;
                }
            case 6:
                uc5 uc5Var = (uc5) obj2;
                uc5Var.getClass();
                hfe hfeVar = new hfe();
                long j20 = this.c;
                hfeVar.session_id = Long.valueOf(j20);
                uc5Var.f.sendRequestTyped(hfeVar, new lc(r13 ? (byte) 1 : (byte) 0), new jc5(uc5Var, (ac5) obj, j20, this.d, (byte) 0));
                return;
            case 7:
                zz6 zz6Var = (zz6) obj2;
                if (((ArrayList) obj) != null && j7 != 0) {
                    zz6Var.b0[i4] = j7;
                }
                zz6Var.d1(i4, false, false);
                return;
            case 8:
                zz6 zz6Var2 = (zz6) obj2;
                esb esbVar = (esb) obj;
                try {
                    if (esbVar != null) {
                        zz6Var2.getMessagesStorage().b.executeFast("DELETE FROM attach_menu_bots").stepThis().dispose();
                        SQLitePreparedStatement executeFast = zz6Var2.getMessagesStorage().b.executeFast("REPLACE INTO attach_menu_bots VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(esbVar.getObjectSize());
                        esbVar.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindLong(2, j7);
                        executeFast.bindInteger(3, i4);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = zz6Var2.getMessagesStorage().b.executeFast("UPDATE attach_menu_bots SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i4);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 9:
                mk7 mk7Var = (mk7) obj2;
                ecd ecdVar = (ecd) obj;
                mk7Var.J4 = mk7Var.getConnectionsManager().getCurrentTime();
                g0c g0cVar = mk7Var.v2;
                long j21 = this.c;
                if (g0cVar != null && j21 != g0cVar.id) {
                    mk7Var.z4();
                }
                g0c g0cVar2 = (g0c) mk7Var.W.f(j21);
                mk7Var.v2 = g0cVar2;
                if (g0cVar2 != null) {
                    mk7Var.s2 = false;
                    mk7Var.m5(null);
                    mk7Var.getNotificationCenter().k(3, Boolean.TRUE);
                    return;
                }
                sp6 sp6Var = new sp6();
                sp6 sp6Var2 = new sp6();
                for (int i18 = 0; i18 < ecdVar.users.size(); i18++) {
                    k2d k2dVar = ecdVar.users.get(i18);
                    sp6Var.k(k2dVar.id, k2dVar);
                }
                for (int i19 = 0; i19 < ecdVar.chats.size(); i19++) {
                    bxb bxbVar2 = ecdVar.chats.get(i19);
                    sp6Var2.k(bxbVar2.id, bxbVar2);
                }
                f2e f2eVar = new f2e();
                v5c v5cVar = new v5c();
                ukc ukcVar = ecdVar.peer;
                if (ukcVar == null) {
                    g0c g0cVar3 = mk7Var.v2;
                    if (g0cVar3 != null) {
                        long j22 = g0cVar3.id;
                        if (j22 < 0) {
                            bxb O0 = mk7Var.O0(Long.valueOf(-j22));
                            if (qe2.r0(O0) || O0.restricted) {
                                mk7Var.v4(mk7Var.v2);
                            }
                        } else {
                            mk7Var.v4(g0cVar3);
                        }
                        mk7Var.v2 = null;
                        mk7Var.m5(null);
                        mk7Var.getNotificationCenter().k(3, new Object[0]);
                        return;
                    }
                    return;
                }
                if (ukcVar.user_id != 0) {
                    q8c q8cVar = new q8c();
                    v5cVar.peer = q8cVar;
                    long j23 = ecdVar.peer.user_id;
                    q8cVar.user_id = j23;
                    k2d k2dVar2 = (k2d) sp6Var.f(j23);
                    if (k2dVar2 != null) {
                        v5cVar.peer.access_hash = k2dVar2.access_hash;
                    }
                } else if (ukcVar.chat_id != 0) {
                    m8c m8cVar = new m8c();
                    v5cVar.peer = m8cVar;
                    long j24 = ecdVar.peer.chat_id;
                    m8cVar.chat_id = j24;
                    bxb bxbVar3 = (bxb) sp6Var2.f(j24);
                    if (bxbVar3 != null) {
                        v5cVar.peer.access_hash = bxbVar3.access_hash;
                    }
                } else {
                    i8c i8cVar = new i8c();
                    v5cVar.peer = i8cVar;
                    long j25 = ecdVar.peer.channel_id;
                    i8cVar.channel_id = j25;
                    bxb bxbVar4 = (bxb) sp6Var2.f(j25);
                    if (bxbVar4 != null) {
                        v5cVar.peer.access_hash = bxbVar4.access_hash;
                    }
                }
                f2eVar.peers.add(v5cVar);
                mk7Var.t2 = mk7Var.getConnectionsManager().sendRequest(f2eVar, new yh((Object) mk7Var, this.d, (Object) ecdVar, j21, (byte) 5));
                return;
            case 10:
                cn7 cn7Var = (cn7) obj2;
                String str = (String) obj;
                try {
                    try {
                        isEmpty = str.isEmpty();
                        sQLiteDatabase = cn7Var.b;
                    } catch (Throwable th) {
                        if (0 != 0) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    cn7Var.p(e2, true);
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
                ((cn7) obj2).getMessagesController().m4.E(j7, (TLRPC.TL_forumTopic) obj, i4);
                return;
            case 12:
                cn7 cn7Var2 = (cn7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                try {
                    try {
                        cn7Var2.b.beginTransaction();
                        TLRPC.TL_message g0 = cn7Var2.g0(i4, j7);
                        g0.voiceTranscriptionOpen = message.voiceTranscriptionOpen;
                        g0.voiceTranscriptionRated = message.voiceTranscriptionRated;
                        g0.voiceTranscriptionFinal = message.voiceTranscriptionFinal;
                        g0.voiceTranscriptionForce = message.voiceTranscriptionForce;
                        g0.voiceTranscriptionId = message.voiceTranscriptionId;
                        g0.voiceTranscriptionExpanded = message.voiceTranscriptionExpanded;
                        while (true) {
                            SQLiteDatabase sQLiteDatabase2 = cn7Var2.b;
                            if (i5 >= 2) {
                                sQLiteDatabase2.commitTransaction();
                                SQLiteDatabase sQLiteDatabase3 = cn7Var2.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast3 = i5 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast3.requery();
                                NativeByteBuffer c = bb7.c(g0);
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
                                cn7Var2.p(e, true);
                                SQLiteDatabase sQLiteDatabase4 = cn7Var2.b;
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
                                SQLiteDatabase sQLiteDatabase5 = cn7Var2.b;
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
                cn7 cn7Var3 = (cn7) obj2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj;
                try {
                    SQLiteDatabase sQLiteDatabase6 = cn7Var3.b;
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
                        bxbVar = null;
                    } else {
                        bxbVar = bxb.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (bxbVar != null) {
                        if (bxbVar.default_banned_rights == null || i4 >= bxbVar.version) {
                            bxbVar.default_banned_rights = tL_chatBannedRights;
                            bxbVar.flags |= 262144;
                            bxbVar.version = i4;
                            sQLitePreparedStatement = cn7Var3.b.executeFast("UPDATE chats SET data = ? WHERE uid = ?");
                            try {
                                try {
                                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(bxbVar.getObjectSize());
                                    bxbVar.serializeToStream(nativeByteBuffer2);
                                    sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer2);
                                    sQLitePreparedStatement.bindLong(2, bxbVar.id);
                                    sQLitePreparedStatement.step();
                                    nativeByteBuffer2.reuse();
                                    sQLitePreparedStatement.dispose();
                                    return;
                                } catch (Exception e6) {
                                    e = e6;
                                    cn7Var3.p(e, true);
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
                d38.b.add(Long.valueOf(j7));
                d38.j(j7, 60000L);
                d38.d.put(d38.a(i4, j7), Long.valueOf(SystemClock.elapsedRealtime() + 600000));
                d38.c();
                o41 Q = d38.h().Q(R.raw.contact_check, 36, fj6.a0(null, null, 2131749431, (String) obj));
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
                ((w61) obj2).setLoading(false);
                dz0 dz0Var = ((dz0[]) obj)[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                }
                h7b.v(i4, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(yv1.ra(j7));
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
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (ule) obj, (Context) obj2);
                String M0 = fj6.M0(2131742480, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = nm.W2(fj6.V(null, null, 2131742478, c.F(i4).s(j7, true)));
                h50.v(null, 2131742470, alertDialog$Builder, null);
                return;
        }
    }

    public /* synthetic */ ef7(cn7 cn7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = cn7Var;
        this.d = i;
        this.c = j;
        this.e = tLObject;
    }

    public /* synthetic */ ef7(Object obj, long j, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = i;
        this.e = obj2;
    }

    public /* synthetic */ ef7(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.e = obj2;
        this.d = i;
    }

    public /* synthetic */ ef7(Object obj, Object obj2, int i, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = i;
        this.c = j;
    }

    public /* synthetic */ ef7(Object obj, Object obj2, long j, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.d = i;
    }
}
