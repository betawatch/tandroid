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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class bb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bb7(fx1 fx1Var, int i, MediaMetadataRetriever mediaMetadataRetriever, long j) {
        this.a = (byte) 21;
        this.b = fx1Var;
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
        ArrayList<rqc> arrayList;
        ?? r2;
        SQLiteCursor sQLiteCursor2;
        SQLiteCursor sQLiteCursor3;
        NativeByteBuffer byteBufferValue;
        bb7 bb7Var = this;
        wi7 wi7Var = (wi7) bb7Var.b;
        ygc ygcVar = (ygc) bb7Var.e;
        try {
            long e = wi7Var.getUserConfig().e();
            wi7Var.b.beginTransaction();
            long j2 = 0;
            int i = 0;
            ygc ygcVar2 = null;
            while (true) {
                sQLiteDatabase2 = wi7Var.b;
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
                        fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r2), r2);
                        if (TLdeserialize != null) {
                            sQLiteCursor3 = sQLiteCursor2;
                            try {
                                kvd.b(TLdeserialize, byteBufferValue, wi7Var.getUserConfig().n);
                                byteBufferValue.reuse();
                                if (ygcVar2 == null) {
                                    ygc ygcVar3 = TLdeserialize.reactions;
                                    j2 = z77.Y1(e, TLdeserialize);
                                    ygcVar2 = ygcVar3;
                                }
                                z77.v6(TLdeserialize, ygcVar);
                                SQLiteDatabase sQLiteDatabase3 = wi7Var.b;
                                SQLitePreparedStatement executeFast = i == 0 ? sQLiteDatabase3.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase3.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                                z77.G5(TLdeserialize);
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
                                    wi7Var.b.executeFast("DELETE FROM tag_message_id WHERE mid = " + TLdeserialize.id).stepThis().dispose();
                                    SQLitePreparedStatement executeFast2 = wi7Var.b.executeFast("REPLACE INTO tag_message_id VALUES(?, ?, ?, ?)");
                                    wi7Var.f(executeFast2, TLdeserialize);
                                    executeFast2.dispose();
                                }
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = sQLiteCursor3;
                                z = true;
                                try {
                                    wi7Var.p(e, z);
                                    SQLiteDatabase sQLiteDatabase4 = wi7Var.b;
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
                                    sQLiteDatabase = wi7Var.b;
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
                                sQLiteDatabase = wi7Var.b;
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
            if (j == e && ygcVar2 != null && (arrayList = ygcVar2.results) != null && (!arrayList.isEmpty() || ygcVar == null || !ygcVar.results.isEmpty())) {
                pm.h3(new dd7((Object) wi7Var, (Object) ygcVar2, (Object) ygcVar, j2, (byte) 19));
            }
            SQLiteDatabase sQLiteDatabase5 = wi7Var.b;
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
        iqb S;
        s8d l0;
        hba hbaVar = (hba) this.b;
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
        hbaVar.r.put(sb2, Boolean.TRUE);
        HashMap hashMap = hbaVar.s;
        List list = (List) hashMap.get(j + "_" + i);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(j + "_" + i, list);
        }
        list.add(sb2);
        if (!nth.D(j)) {
            long j2 = -j;
            if (hbaVar.getMessagesController().O0(Long.valueOf(j2)) == null && (S = hbaVar.getMessagesStorage().S(j2)) != null) {
                hbaVar.getMessagesController().f4(true, S);
            }
        } else if (hbaVar.getMessagesController().b2(Long.valueOf(j)) == null && (l0 = hbaVar.getMessagesStorage().l0(j)) != null) {
            hbaVar.getMessagesController().n4(l0, true, false);
        }
        n9e n9eVar = new n9e();
        n9eVar.peer = hbaVar.getMessagesController().n1(j);
        n9eVar.msg_id = i;
        n9eVar.game = false;
        if (bArr != null) {
            n9eVar.data = bArr;
        }
        hbaVar.getConnectionsManager().sendRequest(n9eVar, new z78((Object) hbaVar, (Object) sb2, (Object) list, (byte) 14), 2);
        hbaVar.getMessagesController().u3(j, i, i, 0, false, 0L, 0, true, 0);
    }

    private final void c() {
        bre breVar = (bre) this.b;
        wi7 wi7Var = (wi7) this.e;
        long j = this.c;
        int i = this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = wi7Var.b;
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM media_v4 WHERE uid = " + j + " AND +mid > 0 AND type = 4 ORDER BY date DESC, mid DESC", new Object[0]);
            while (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                if (byteBufferValue != null) {
                    fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                    kvd.b(TLdeserialize, byteBufferValue, zhf.h(i).n);
                    byteBufferValue.reuse();
                    if (z77.Y3(TLdeserialize)) {
                        TLdeserialize.id = queryFinalized.intValue(1);
                        TLdeserialize.dialog_id = j;
                        z77 z77Var = new z77(i, TLdeserialize, false, true);
                        arrayList.add(z77Var);
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, new MediaDescriptionCompat(j + "_" + arrayList.size(), z77Var.D1(true), z77Var.B1(true), null, null, null, null, null), arrayList2.size()));
                    }
                }
            }
            queryFinalized.dispose();
            Collections.reverse(arrayList);
            Collections.reverse(arrayList2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        pm.h3(new t00((Object) breVar, i, j, (Object) arrayList, (Object) arrayList2, (byte) 14));
    }

    private final void d() {
        ecf ecfVar = (ecf) this.b;
        z77 z77Var = (z77) this.e;
        z77Var.k.originalLanguage = "und";
        ecfVar.getMessagesStorage().e2(this.c, z77Var.k);
        ecfVar.y.remove(Integer.valueOf(this.d));
    }

    private final void e() {
        fx1 fx1Var = (fx1) this.b;
        int i = this.d;
        MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) this.e;
        long j = this.c;
        if (i != fx1Var.k0) {
            try {
                mediaMetadataRetriever.release();
                return;
            } catch (Exception unused) {
                return;
            }
        }
        synchronized (opf.m0) {
            fx1Var.r = mediaMetadataRetriever;
        }
        if (j > 0) {
            fx1Var.a = j;
        }
        fx1Var.invalidate();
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
        fr0 fr0Var;
        int i2;
        long[] jArr2;
        long j4;
        long j5;
        long j6;
        fr0 fr0Var2;
        int i3;
        kr0 kr0Var;
        boolean isEmpty;
        SQLiteDatabase sQLiteDatabase;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteCursor queryFinalized;
        iqb iqbVar;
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
                ivc ivcVar = (ivc) obj;
                final kr0 b3 = kr0.b(((gg7) obj2).currentAccount);
                jt2 jt2Var = b3.a;
                long j8 = ivcVar.random_id;
                TLRPC.TL_textWithEntities tL_textWithEntities = ivcVar.text;
                boolean z = ivcVar.can_stop;
                boolean z2 = ivcVar.keep_on_stop;
                StringBuilder sb = new StringBuilder("[BotForum] onDraftNewDraft ");
                long j9 = this.c;
                sb.append(j9);
                sb.append(" ");
                int i6 = this.d;
                sb.append(i6);
                sb.append(" ");
                sb.append(j8);
                qe4.b(sb.toString());
                long j10 = i6;
                LongSparseArray k = b3.b.k(j9, j10);
                if ((k == null ? null : k.get(j8)) != null) {
                    qe4.b("[BotForum] onDraftNewDraft ignore " + j9 + " " + i6 + " " + j8);
                    return;
                }
                LongSparseArray k2 = jt2Var.k(j9, j10);
                if (k2 == null || k2.size() <= 0) {
                    i = i6;
                    jArr = null;
                } else {
                    long[] jArr3 = new long[k2.size()];
                    int size = k2.size();
                    i = i6;
                    for (int i7 = 0; i7 < size; i7++) {
                        jArr3[i7] = k2.keyAt(i7);
                    }
                    jArr = jArr3;
                }
                LongSparseArray k3 = jt2Var.k(j9, j10);
                fr0 fr0Var3 = (fr0) (k3 == null ? null : k3.get(j8));
                if (fr0Var3 == null) {
                    fr0 fr0Var4 = new fr0(j8, b3.getUserConfig().i());
                    j = j8;
                    jt2Var.o(j9, j10, j, fr0Var4);
                    j3 = j10;
                    j2 = j9;
                    fr0Var = fr0Var4;
                } else {
                    j = j8;
                    j2 = j9;
                    j3 = j10;
                    fr0Var = fr0Var3;
                }
                fr0Var.d = z2;
                fr0Var.c = z;
                if (jArr != null) {
                    int length = jArr.length;
                    int i8 = 0;
                    while (i8 < length) {
                        long j11 = jArr[i8];
                        if (j11 == j) {
                            i2 = i;
                        } else {
                            Runnable runnable = ((fr0) k2.get(j11)).f;
                            if (runnable != null) {
                                pm.r(runnable);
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
                Runnable runnable2 = fr0Var.f;
                if (runnable2 != null) {
                    pm.r(runnable2);
                }
                final byte b4 = 1;
                long j13 = j2;
                fr0Var.f = new Runnable() { // from class: br0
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
                fr0Var.g = tL_textWithEntities;
                int i11 = fr0Var.b;
                thc thcVar = new thc();
                thcVar.dialog_id = j13;
                thcVar.peer_id = b3.getMessagesController().C1(j13);
                thcVar.from_id = b3.getMessagesController().C1(j13);
                thcVar.local_id = i11;
                thcVar.id = i11;
                thcVar.random_id = j;
                thcVar.message = tL_textWithEntities.text;
                thcVar.entities = tL_textWithEntities.entities;
                thcVar.flags |= 128;
                thcVar.date = b3.getConnectionsManager().getCurrentTime();
                jhc jhcVar = new jhc();
                thcVar.reply_to = jhcVar;
                thcVar.flags |= 16;
                jhcVar.forum_topic = true;
                jhcVar.reply_to_top_id = i10;
                jhcVar.flags |= 2;
                thcVar.media = new vfc();
                thcVar.flags |= 512;
                z77 z77Var = new z77(b3.currentAccount, thcVar, false, true);
                z77Var.Z1 = true;
                z77Var.S1 = false;
                fr0Var.h = z77Var;
                pm.i3(fr0Var.f, b3.getAppGlobalConfig().I.g(timeUnit));
                b3.getNotificationCenter().k(ws7.T5, new hr0(j13, j3, fr0Var.h));
                return;
            case 1:
                gvc gvcVar = (gvc) obj;
                kr0 b5 = kr0.b(((gg7) obj2).currentAccount);
                jt2 jt2Var2 = b5.a;
                long j14 = gvcVar.random_id;
                trc trcVar = gvcVar.rich_message;
                boolean z3 = gvcVar.can_stop;
                boolean z4 = gvcVar.keep_on_stop;
                StringBuilder sb2 = new StringBuilder("[BotForum] onDraftNewDraft (rich_message) ");
                long j15 = this.c;
                sb2.append(j15);
                sb2.append(" ");
                int i12 = this.d;
                sb2.append(i12);
                sb2.append(" ");
                sb2.append(j14);
                qe4.b(sb2.toString());
                long j16 = i12;
                LongSparseArray k4 = b5.b.k(j15, j16);
                if ((k4 == null ? null : k4.get(j14)) != null) {
                    qe4.b("[BotForum] onDraftNewDraft (rich_message) ignore " + j15 + " " + i12 + " " + j14);
                    return;
                }
                LongSparseArray k5 = jt2Var2.k(j15, j16);
                if (k5 == null || k5.size() <= 0) {
                    jArr2 = null;
                } else {
                    jArr2 = new long[k5.size()];
                    int size2 = k5.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        jArr2[i13] = k5.keyAt(i13);
                    }
                }
                LongSparseArray k6 = jt2Var2.k(j15, j16);
                fr0 fr0Var5 = (fr0) (k6 == null ? null : k6.get(j14));
                if (fr0Var5 == null) {
                    fr0 fr0Var6 = new fr0(j14, b5.getUserConfig().i());
                    j4 = j15;
                    jt2Var2.o(j4, j16, j14, fr0Var6);
                    j6 = j16;
                    j5 = j14;
                    fr0Var2 = fr0Var6;
                } else {
                    j4 = j15;
                    j5 = j14;
                    j6 = j16;
                    fr0Var2 = fr0Var5;
                }
                fr0Var2.d = z4;
                fr0Var2.c = z3;
                if (jArr2 != null) {
                    int length2 = jArr2.length;
                    int i14 = 0;
                    while (i14 < length2) {
                        long j17 = jArr2[i14];
                        if (j17 == j5) {
                            i3 = i12;
                            kr0Var = b5;
                        } else {
                            Runnable runnable3 = ((fr0) k5.get(j17)).f;
                            if (runnable3 != null) {
                                pm.r(runnable3);
                            }
                            i3 = i12;
                            kr0Var = b5;
                            kr0Var.f(j4, i3, j17);
                        }
                        i14++;
                        b5 = kr0Var;
                        i12 = i3;
                    }
                }
                final int i15 = i12;
                final kr0 kr0Var2 = b5;
                Runnable runnable4 = fr0Var2.f;
                if (runnable4 != null) {
                    pm.r(runnable4);
                }
                final long j18 = j4;
                final byte b6 = 0;
                final long j19 = j5;
                fr0Var2.f = new Runnable() { // from class: br0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b6) {
                            case 0:
                                kr0Var2.f(j18, i15, j19);
                                break;
                            default:
                                kr0Var2.f(j18, i15, j19);
                                break;
                        }
                    }
                };
                int i16 = fr0Var2.b;
                thc thcVar2 = new thc();
                thcVar2.dialog_id = j18;
                thcVar2.peer_id = kr0Var2.getMessagesController().C1(j18);
                thcVar2.from_id = kr0Var2.getMessagesController().C1(j18);
                thcVar2.local_id = i16;
                thcVar2.id = i16;
                thcVar2.random_id = j5;
                thcVar2.message = "";
                thcVar2.flags |= TLObject.FLAG_13;
                thcVar2.rich_message = trcVar;
                thcVar2.date = kr0Var2.getConnectionsManager().getCurrentTime();
                jhc jhcVar2 = new jhc();
                thcVar2.reply_to = jhcVar2;
                thcVar2.flags |= 16;
                jhcVar2.forum_topic = true;
                jhcVar2.reply_to_top_id = i15;
                jhcVar2.flags |= 2;
                thcVar2.media = new vfc();
                thcVar2.flags |= 512;
                z77 z77Var2 = new z77(kr0Var2.currentAccount, thcVar2, false, true);
                z77Var2.Z1 = true;
                z77Var2.S1 = false;
                fr0Var2.h = z77Var2;
                pm.i3(fr0Var2.f, kr0Var2.getAppGlobalConfig().I.g(timeUnit));
                kr0Var2.getNotificationCenter().k(ws7.T5, new hr0(j18, j6, fr0Var2.h));
                return;
            case 2:
                l lVar = (l) obj2;
                TLObject tLObject = (TLObject) obj;
                if (lVar.L0 != 0) {
                    lVar.L0 = 0;
                    lVar.Z(false);
                    if (tLObject != null) {
                        hid hidVar = (hid) tLObject;
                        gg7.w1(i4).o4(hidVar.users, false);
                        wi7.c0(i4).s1(hidVar.users, hidVar.chats, false, true);
                        if (hidVar.users.isEmpty()) {
                            return;
                        }
                        lVar.N(j7, hidVar.users.get(0));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                k11 k11Var = (k11) obj2;
                byte[] bArr = (byte[]) obj;
                if (k11Var.u) {
                    return;
                }
                k11Var.f.put(Long.valueOf(j7), new h11(i4, bArr));
                if (j7 == k11Var.m) {
                    k11Var.m = -1L;
                }
                if (k11Var.t || k11Var.u) {
                    return;
                }
                k11Var.t = true;
                k11Var.c.postDelayed(new i11(k11Var, b2), 16L);
                return;
            case 4:
                ((p) obj2).a(Float.valueOf(((int[]) obj)[0] / i4), Boolean.valueOf(System.currentTimeMillis() - j7 > 250));
                return;
            case 5:
                x7g x7gVar = (x7g) obj;
                v85 v85Var = ((u85) obj2).c;
                if (!v85Var.c(x7gVar, i4)) {
                    v85Var.d("closing stale connected websocket; attempt=" + i4);
                    x7gVar.c();
                    return;
                }
                v85Var.d("websocket connected after " + (SystemClock.elapsedRealtime() - j7) + " ms");
                r85 r85Var = v85Var.o;
                try {
                    JSONArray put = new JSONArray().put(v85Var.b);
                    StringBuilder sb3 = new StringBuilder("wallet-");
                    int i17 = v85Var.g + 1;
                    v85Var.g = i17;
                    sb3.append(i17);
                    v85Var.f = sb3.toString();
                    JSONObject put2 = new JSONObject().put("operation", "subscribe").put("id", v85Var.f).put("types", new JSONArray().put("transactions").put("account_state_change")).put("include_address_book", true).put("addresses", put).put("min_finality", "pending");
                    pm.r(r85Var);
                    pm.i3(r85Var, 30000L);
                    v85Var.g(put2.toString());
                    return;
                } catch (JSONException unused) {
                    v85Var.f("could not encode subscription");
                    return;
                }
            case 6:
                aa5 aa5Var = (aa5) obj2;
                aa5Var.getClass();
                ioe ioeVar = new ioe();
                long j20 = this.c;
                ioeVar.session_id = Long.valueOf(j20);
                aa5Var.f.sendRequestTyped(ioeVar, new mc(r13 ? (byte) 1 : (byte) 0), new p95(aa5Var, (g95) obj, j20, this.d, (byte) 0));
                return;
            case 7:
                cw6 cw6Var = (cw6) obj2;
                if (((ArrayList) obj) != null && j7 != 0) {
                    cw6Var.b0[i4] = j7;
                }
                cw6Var.d1(i4, false, false);
                return;
            case 8:
                cw6 cw6Var2 = (cw6) obj2;
                ukb ukbVar = (ukb) obj;
                try {
                    if (ukbVar != null) {
                        cw6Var2.getMessagesStorage().b.executeFast("DELETE FROM attach_menu_bots").stepThis().dispose();
                        SQLitePreparedStatement executeFast = cw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO attach_menu_bots VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ukbVar.getObjectSize());
                        ukbVar.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindLong(2, j7);
                        executeFast.bindInteger(3, i4);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = cw6Var2.getMessagesStorage().b.executeFast("UPDATE attach_menu_bots SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i4);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 9:
                gg7 gg7Var = (gg7) obj2;
                jkd jkdVar = (jkd) obj;
                gg7Var.J4 = gg7Var.getConnectionsManager().getCurrentTime();
                qub qubVar = gg7Var.v2;
                long j21 = this.c;
                if (qubVar != null && j21 != qubVar.id) {
                    gg7Var.z4();
                }
                qub qubVar2 = (qub) gg7Var.W.f(j21);
                gg7Var.v2 = qubVar2;
                if (qubVar2 != null) {
                    gg7Var.s2 = false;
                    gg7Var.m5(null);
                    gg7Var.getNotificationCenter().k(3, Boolean.TRUE);
                    return;
                }
                bm6 bm6Var = new bm6();
                bm6 bm6Var2 = new bm6();
                for (int i18 = 0; i18 < jkdVar.users.size(); i18++) {
                    s8d s8dVar = jkdVar.users.get(i18);
                    bm6Var.k(s8dVar.id, s8dVar);
                }
                for (int i19 = 0; i19 < jkdVar.chats.size(); i19++) {
                    iqb iqbVar2 = jkdVar.chats.get(i19);
                    bm6Var2.k(iqbVar2.id, iqbVar2);
                }
                gbe gbeVar = new gbe();
                z0c z0cVar = new z0c();
                bnc bncVar = jkdVar.peer;
                if (bncVar == null) {
                    qub qubVar3 = gg7Var.v2;
                    if (qubVar3 != null) {
                        long j22 = qubVar3.id;
                        if (j22 < 0) {
                            iqb O0 = gg7Var.O0(Long.valueOf(-j22));
                            if (gd2.r0(O0) || O0.restricted) {
                                gg7Var.v4(gg7Var.v2);
                            }
                        } else {
                            gg7Var.v4(qubVar3);
                        }
                        gg7Var.v2 = null;
                        gg7Var.m5(null);
                        gg7Var.getNotificationCenter().k(3, new Object[0]);
                        return;
                    }
                    return;
                }
                if (bncVar.user_id != 0) {
                    r4c r4cVar = new r4c();
                    z0cVar.peer = r4cVar;
                    long j23 = jkdVar.peer.user_id;
                    r4cVar.user_id = j23;
                    s8d s8dVar2 = (s8d) bm6Var.f(j23);
                    if (s8dVar2 != null) {
                        z0cVar.peer.access_hash = s8dVar2.access_hash;
                    }
                } else if (bncVar.chat_id != 0) {
                    n4c n4cVar = new n4c();
                    z0cVar.peer = n4cVar;
                    long j24 = jkdVar.peer.chat_id;
                    n4cVar.chat_id = j24;
                    iqb iqbVar3 = (iqb) bm6Var2.f(j24);
                    if (iqbVar3 != null) {
                        z0cVar.peer.access_hash = iqbVar3.access_hash;
                    }
                } else {
                    j4c j4cVar = new j4c();
                    z0cVar.peer = j4cVar;
                    long j25 = jkdVar.peer.channel_id;
                    j4cVar.channel_id = j25;
                    iqb iqbVar4 = (iqb) bm6Var2.f(j25);
                    if (iqbVar4 != null) {
                        z0cVar.peer.access_hash = iqbVar4.access_hash;
                    }
                }
                gbeVar.peers.add(z0cVar);
                gg7Var.t2 = gg7Var.getConnectionsManager().sendRequest(gbeVar, new ai((Object) gg7Var, this.d, (Object) jkdVar, j21, (byte) 5));
                return;
            case 10:
                wi7 wi7Var = (wi7) obj2;
                fac facVar = (fac) obj;
                try {
                    try {
                        wi7Var.b.beginTransaction();
                        thc g0 = wi7Var.g0(i4, j7);
                        g0.voiceTranscriptionOpen = facVar.voiceTranscriptionOpen;
                        g0.voiceTranscriptionRated = facVar.voiceTranscriptionRated;
                        g0.voiceTranscriptionFinal = facVar.voiceTranscriptionFinal;
                        g0.voiceTranscriptionForce = facVar.voiceTranscriptionForce;
                        g0.voiceTranscriptionId = facVar.voiceTranscriptionId;
                        g0.voiceTranscriptionExpanded = facVar.voiceTranscriptionExpanded;
                        while (true) {
                            SQLiteDatabase sQLiteDatabase2 = wi7Var.b;
                            if (i5 >= 2) {
                                sQLiteDatabase2.commitTransaction();
                                SQLiteDatabase sQLiteDatabase3 = wi7Var.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast3 = i5 == 0 ? sQLiteDatabase2.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase2.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast3.requery();
                                NativeByteBuffer c = a77.c(g0);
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
                                wi7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase4 = wi7Var.b;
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
                                SQLiteDatabase sQLiteDatabase5 = wi7Var.b;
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
            case 11:
                wi7 wi7Var2 = (wi7) obj2;
                String str = (String) obj;
                try {
                    try {
                        isEmpty = str.isEmpty();
                        sQLiteDatabase = wi7Var2.b;
                    } catch (Throwable th3) {
                        if (0 != 0) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th3;
                    }
                } catch (Exception e4) {
                    wi7Var2.p(e4, true);
                    if (0 == 0) {
                        return;
                    }
                }
                if (isEmpty) {
                    Locale locale = Locale.US;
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
            case 12:
                ((wi7) obj2).getMessagesController().m4.E(j7, (fyb) obj, i4);
                return;
            case 13:
                wi7 wi7Var3 = (wi7) obj2;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) obj;
                try {
                    SQLiteDatabase sQLiteDatabase6 = wi7Var3.b;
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
                        iqbVar = null;
                    } else {
                        iqbVar = iqb.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (iqbVar != null) {
                        if (iqbVar.default_banned_rights == null || i4 >= iqbVar.version) {
                            iqbVar.default_banned_rights = tL_chatBannedRights;
                            iqbVar.flags |= 262144;
                            iqbVar.version = i4;
                            sQLitePreparedStatement = wi7Var3.b.executeFast("UPDATE chats SET data = ? WHERE uid = ?");
                            try {
                                try {
                                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(iqbVar.getObjectSize());
                                    iqbVar.serializeToStream(nativeByteBuffer2);
                                    sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer2);
                                    sQLitePreparedStatement.bindLong(2, iqbVar.id);
                                    sQLitePreparedStatement.step();
                                    nativeByteBuffer2.reuse();
                                    sQLitePreparedStatement.dispose();
                                    return;
                                } catch (Exception e6) {
                                    e = e6;
                                    wi7Var3.p(e, true);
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
                uy7.b.add(Long.valueOf(j7));
                uy7.j(j7, 60000L);
                uy7.d.put(uy7.a(i4, j7), Long.valueOf(SystemClock.elapsedRealtime() + 600000));
                uy7.c();
                c41 Q = uy7.h().Q(R.raw.contact_check, 36, rf6.a0(null, null, 2131749431, (String) obj));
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
                ((k61) obj2).setLoading(false);
                sy0 sy0Var = ((sy0[]) obj)[0];
                if (sy0Var != null) {
                    sy0Var.dismiss();
                }
                l0b.v(i4, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(wu1.ra(j7));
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
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (wue) obj, (Context) obj2);
                String M0 = rf6.M0(2131742478, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = pm.W2(rf6.V(null, null, 2131742476, c.F(i4).s(j7, true)));
                c50.v(null, 2131742468, alertDialog$Builder, null);
                return;
        }
    }

    public /* synthetic */ bb7(wi7 wi7Var, int i, long j, TLObject tLObject, byte b) {
        this.a = b;
        this.b = wi7Var;
        this.d = i;
        this.c = j;
        this.e = tLObject;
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
