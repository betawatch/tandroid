// default package

import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.AutoMessageHeardReceiver;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c80 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ c80(int i, int i2, long j, nh7 nh7Var, ArrayList arrayList) {
        this.a = (byte) 5;
        this.b = nh7Var;
        this.d = j;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x022c, code lost:
    
        if (r12 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x013f, code lost:
    
        r12.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x013d, code lost:
    
        if (r6 == 16) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01d0 A[Catch: all -> 0x023a, Exception -> 0x023c, TryCatch #10 {Exception -> 0x023c, all -> 0x023a, blocks: (B:151:0x0115, B:153:0x0126, B:154:0x0132, B:75:0x0154, B:88:0x01a1, B:89:0x01a5, B:91:0x01a9, B:93:0x01b6, B:94:0x01b8, B:96:0x01bc, B:97:0x01c4, B:99:0x01c8, B:100:0x01cc, B:102:0x01d0, B:103:0x01d4, B:105:0x01d8, B:106:0x01dc, B:157:0x012f), top: B:150:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d8 A[Catch: all -> 0x023a, Exception -> 0x023c, TryCatch #10 {Exception -> 0x023c, all -> 0x023a, blocks: (B:151:0x0115, B:153:0x0126, B:154:0x0132, B:75:0x0154, B:88:0x01a1, B:89:0x01a5, B:91:0x01a9, B:93:0x01b6, B:94:0x01b8, B:96:0x01bc, B:97:0x01c4, B:99:0x01c8, B:100:0x01cc, B:102:0x01d0, B:103:0x01d4, B:105:0x01d8, B:106:0x01dc, B:157:0x012f), top: B:150:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a1 A[Catch: all -> 0x023a, Exception -> 0x023c, TRY_ENTER, TryCatch #10 {Exception -> 0x023c, all -> 0x023a, blocks: (B:151:0x0115, B:153:0x0126, B:154:0x0132, B:75:0x0154, B:88:0x01a1, B:89:0x01a5, B:91:0x01a9, B:93:0x01b6, B:94:0x01b8, B:96:0x01bc, B:97:0x01c4, B:99:0x01c8, B:100:0x01cc, B:102:0x01d0, B:103:0x01d4, B:105:0x01d8, B:106:0x01dc, B:157:0x012f), top: B:150:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a9 A[Catch: all -> 0x023a, Exception -> 0x023c, TryCatch #10 {Exception -> 0x023c, all -> 0x023a, blocks: (B:151:0x0115, B:153:0x0126, B:154:0x0132, B:75:0x0154, B:88:0x01a1, B:89:0x01a5, B:91:0x01a9, B:93:0x01b6, B:94:0x01b8, B:96:0x01bc, B:97:0x01c4, B:99:0x01c8, B:100:0x01cc, B:102:0x01d0, B:103:0x01d4, B:105:0x01d8, B:106:0x01dc, B:157:0x012f), top: B:150:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01bc A[Catch: all -> 0x023a, Exception -> 0x023c, TryCatch #10 {Exception -> 0x023c, all -> 0x023a, blocks: (B:151:0x0115, B:153:0x0126, B:154:0x0132, B:75:0x0154, B:88:0x01a1, B:89:0x01a5, B:91:0x01a9, B:93:0x01b6, B:94:0x01b8, B:96:0x01bc, B:97:0x01c4, B:99:0x01c8, B:100:0x01cc, B:102:0x01d0, B:103:0x01d4, B:105:0x01d8, B:106:0x01dc, B:157:0x012f), top: B:150:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c8 A[Catch: all -> 0x023a, Exception -> 0x023c, TryCatch #10 {Exception -> 0x023c, all -> 0x023a, blocks: (B:151:0x0115, B:153:0x0126, B:154:0x0132, B:75:0x0154, B:88:0x01a1, B:89:0x01a5, B:91:0x01a9, B:93:0x01b6, B:94:0x01b8, B:96:0x01bc, B:97:0x01c4, B:99:0x01c8, B:100:0x01cc, B:102:0x01d0, B:103:0x01d4, B:105:0x01d8, B:106:0x01dc, B:157:0x012f), top: B:150:0x0115 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        wn3 Z;
        String nativeSessionPush;
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement executeFast;
        int i;
        TLRPC.TL_forumTopic tL_forumTopic;
        SQLitePreparedStatement executeFast2;
        SQLiteCursor sQLiteCursor2;
        int i2;
        byte b = this.a;
        long j = this.d;
        int i3 = this.e;
        int i4 = this.c;
        Object obj = this.f;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                int i5 = AutoMessageHeardReceiver.a;
                ye7.t1(((k5) obj2).a).j4((TLRPC.User) obj, true, false);
                ye7 t1 = ye7.t1(i4);
                long j2 = this.d;
                int i6 = this.e;
                t1.s3(j2, i6, i6, 0, false, 0L, 0, true, 0);
                ye7.t1(i4).C3(j2, 0L);
                return;
            case 1:
                int i7 = AutoMessageHeardReceiver.a;
                ye7.t1(((k5) obj2).a).b4((TLRPC.Chat) obj, true);
                ye7 t12 = ye7.t1(i4);
                long j3 = this.d;
                int i8 = this.e;
                t12.s3(j3, i8, i8, 0, false, 0L, 0, true, 0);
                ye7.t1(i4).C3(j3, 0L);
                return;
            case 2:
                ra6 ra6Var = (ra6) obj2;
                float[] fArr = (float[]) obj;
                ByteArrayOutputStream byteArrayOutputStream = ra6Var.q;
                boolean z = false;
                ra6Var.u = false;
                if (i4 != ra6Var.r || ra6Var.d == null || fArr == null) {
                    return;
                }
                int i9 = 0;
                while (true) {
                    int[] iArr = DictationLid.j;
                    if (i9 >= iArr.length) {
                        i9 = -1;
                    } else if (iArr[i9] <= i3) {
                        i9++;
                    }
                }
                ra6Var.s = i9;
                if (i9 < 0) {
                    ra6Var.p.reset();
                    byteArrayOutputStream.reset();
                }
                to3 l = DictationLid.l(DictationLid.h(i3), fArr);
                wn3 wn3Var = (wn3) ra6Var.d.d;
                StringBuilder sb = new StringBuilder("live captions ");
                int i10 = ra6Var.a;
                ht2.w(sb, i10, ": tinylid ", i3, " ms speech in ");
                sb.append(j);
                sb.append(" ms: ");
                sb.append(l);
                sb.append(" (");
                sb.append(wn3Var);
                sb.append(")");
                Log.d("Dictation", sb.toString());
                if (l != null) {
                    String str = l.a;
                    if (!l.c || (Z = DictationAsr.Z(str, wn3Var, false)) == null) {
                        return;
                    }
                    un3 un3Var = (un3) Z.b;
                    int max = Math.max(0, i3 - ra6Var.o);
                    ra6Var.o = Math.max(ra6Var.o, i3);
                    if (un3Var == ((un3) wn3Var.b) && ((String) Z.c).equals((String) wn3Var.c)) {
                        ra6Var.v = true;
                        if (!str.equals(ra6Var.k)) {
                            ra6Var.l = 0;
                        }
                        ra6Var.k = str;
                        ra6Var.l = Math.min(30000, ra6Var.l + max);
                        ra6Var.m = null;
                        ra6Var.n = 0;
                        return;
                    }
                    if (!ra6Var.v || l.b >= 0.8f) {
                        if (!str.equals(ra6Var.m)) {
                            ra6Var.m = str;
                            ra6Var.n = 0;
                        }
                        int min = Math.min(30000, ra6Var.n + max);
                        ra6Var.n = min;
                        if (min < ra6Var.l / 4) {
                            StringBuilder m = mk9.m(i10, "live captions ", ": staying in ");
                            m.append(ra6Var.k);
                            m.append(" (");
                            m.append(ra6Var.l);
                            m.append(" ms), ");
                            m.append(ra6Var.m);
                            m.append(" has ");
                            m.append(ra6Var.n);
                            m.append(" ms");
                            Log.d("Dictation", m.toString());
                            return;
                        }
                        if (!DictationAsr.B(un3Var)) {
                            hm.c3(new z76(Z, (byte) 1));
                            return;
                        }
                        yn3 c = yn3.c(Z, ra6Var);
                        if (c != null) {
                            ra6Var.v = true;
                            ra6Var.k = str;
                            ra6Var.l = ra6Var.n;
                            ra6Var.m = null;
                            ra6Var.n = 0;
                            StringBuilder m2 = mk9.m(i10, "live captions ", ": replaying ");
                            m2.append(byteArrayOutputStream.size() / 32);
                            m2.append(" ms in ");
                            m2.append(Z);
                            Log.d("Dictation", m2.toString());
                            yn3 yn3Var = ra6Var.d;
                            long j4 = yn3Var.c;
                            if (j4 != 0) {
                                DictationAsr.nativeSessionFree(j4);
                                yn3Var.c = 0L;
                                DictationAsr.U((un3) yn3Var.e);
                            }
                            ra6Var.d = c;
                            ra6Var.h = 0;
                            ra6Var.g = 0;
                            int i11 = ra6Var.w;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            yn3 yn3Var2 = ra6Var.d;
                            int length = byteArray.length;
                            long j5 = yn3Var2.c;
                            if (j5 != 0) {
                                nativeSessionPush = DictationAsr.nativeSessionPush(j5, byteArray, 0, length);
                                yn3Var2.b(nativeSessionPush);
                            }
                            if (ra6Var.w != i11 || ra6Var.j.isEmpty()) {
                                return;
                            }
                            ra6Var.j = "";
                            hm.c3(new j71((Object) ra6Var, ra6Var.f, (Object) "", z, (byte) 2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                iu6 iu6Var = (iu6) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    if (arrayList == null) {
                        SQLitePreparedStatement executeFast3 = iu6Var.getMessagesStorage().b.executeFast("UPDATE stickers_v2 SET date = ?");
                        executeFast3.requery();
                        executeFast3.bindLong(1, i3);
                        executeFast3.step();
                        executeFast3.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast4 = iu6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_v2 VALUES(?, ?, ?, ?)");
                    executeFast4.requery();
                    int i12 = 4;
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        i12 += ((TLRPC.TL_messages_stickerSet) arrayList.get(i13)).getObjectSize();
                    }
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i12);
                    nativeByteBuffer.writeInt32(arrayList.size());
                    while (r10 < arrayList.size()) {
                        ((TLRPC.TL_messages_stickerSet) arrayList.get(r10)).serializeToStream(nativeByteBuffer);
                        r10++;
                    }
                    executeFast4.bindInteger(1, i4 + 1);
                    executeFast4.bindByteBuffer(2, nativeByteBuffer);
                    executeFast4.bindInteger(3, i3);
                    executeFast4.bindLong(4, j);
                    executeFast4.step();
                    nativeByteBuffer.reuse();
                    executeFast4.dispose();
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 4:
                nh7 nh7Var = (nh7) obj2;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj;
                int i14 = this.c;
                int i15 = i14 & 16;
                long j6 = this.d;
                if (i15 != 0) {
                    try {
                        executeFast = nh7Var.b.executeFast("UPDATE topics SET total_messages_count = ? WHERE did = ? AND topic_id = ?");
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = null;
                        try {
                            nh7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            nh7Var.b.commitTransaction();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            nh7Var.b.commitTransaction();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        nh7Var.b.commitTransaction();
                        throw th;
                    }
                    try {
                        executeFast.requery();
                        executeFast.bindInteger(1, tL_forumTopic2.totalMessagesCount);
                        executeFast.bindLong(2, j6);
                        executeFast.bindLong(3, nh7Var.u0(4, j6) ? fh3.n(tL_forumTopic2.from_id) : tL_forumTopic2.id);
                        executeFast.step();
                        executeFast.dispose();
                        break;
                    } catch (Exception e3) {
                        e = e3;
                        sQLitePreparedStatement = executeFast;
                        sQLiteCursor = null;
                        nh7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        nh7Var.b.commitTransaction();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLitePreparedStatement = executeFast;
                        sQLiteCursor = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        nh7Var.b.commitTransaction();
                        throw th;
                    }
                } else {
                    executeFast = null;
                }
                SQLiteDatabase sQLiteDatabase = nh7Var.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data, edit_date FROM topics WHERE did = " + j6 + " AND topic_id = " + tL_forumTopic2.id, new Object[0]);
                try {
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        i = sQLiteCursor.intValue(1);
                        if (byteBufferValue != null) {
                            tL_forumTopic = TLRPC.TL_forumTopic.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                            byteBufferValue.reuse();
                            sQLiteCursor.dispose();
                            if (tL_forumTopic != null && (i == 0 || i <= i3)) {
                                if ((i14 & 1) != 0) {
                                    tL_forumTopic.title = tL_forumTopic2.title;
                                }
                                if ((i14 & 2) != 0) {
                                    tL_forumTopic.icon_emoji_id = tL_forumTopic2.icon_emoji_id;
                                    tL_forumTopic.flags |= 1;
                                    int i16 = tL_forumTopic2.icon_color;
                                    if (i16 != 0) {
                                        tL_forumTopic.icon_color = i16;
                                    }
                                }
                                if ((i14 & 4) != 0) {
                                    tL_forumTopic.pinned = tL_forumTopic2.pinned;
                                    tL_forumTopic.pinnedOrder = tL_forumTopic2.pinnedOrder;
                                }
                                r10 = tL_forumTopic.pinned ? tL_forumTopic.pinnedOrder + 1 : 0;
                                if ((i14 & 8) != 0) {
                                    tL_forumTopic.closed = tL_forumTopic2.closed;
                                }
                                if ((i14 & 32) != 0) {
                                    tL_forumTopic.hidden = tL_forumTopic2.hidden;
                                }
                                executeFast2 = nh7Var.b.executeFast("UPDATE topics SET data = ?, pinned = ?, hidden = ?, edit_date = ? WHERE did = ? AND topic_id = ?");
                                try {
                                    nh7Var.b.beginTransaction();
                                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_forumTopic.getObjectSize());
                                    tL_forumTopic.serializeToStream(nativeByteBuffer2);
                                    executeFast2.bindByteBuffer(1, nativeByteBuffer2);
                                    executeFast2.bindInteger(2, r10);
                                    executeFast2.bindInteger(3, tL_forumTopic.hidden ? 1 : 0);
                                    executeFast2.bindInteger(4, i3);
                                    executeFast2.bindLong(5, j6);
                                    executeFast2.bindLong(6, tL_forumTopic.id);
                                    executeFast2.step();
                                    nativeByteBuffer2.reuse();
                                    hm.c3(new u97((Object) nh7Var, j6, (Object) tL_forumTopic2, i14, (byte) 10));
                                    executeFast = executeFast2;
                                    break;
                                } catch (Exception e4) {
                                    e = e4;
                                    sQLitePreparedStatement = executeFast2;
                                    sQLiteCursor = null;
                                    nh7Var.p(e, true);
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    if (sQLiteCursor != null) {
                                    }
                                    nh7Var.b.commitTransaction();
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                    sQLitePreparedStatement = executeFast2;
                                    sQLiteCursor = null;
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    if (sQLiteCursor != null) {
                                    }
                                    nh7Var.b.commitTransaction();
                                    throw th;
                                }
                            }
                        }
                    } else {
                        i = 0;
                    }
                    tL_forumTopic = null;
                    sQLiteCursor.dispose();
                    if (tL_forumTopic != null) {
                        if ((i14 & 1) != 0) {
                        }
                        if ((i14 & 2) != 0) {
                        }
                        if ((i14 & 4) != 0) {
                        }
                        if (tL_forumTopic.pinned) {
                        }
                        if ((i14 & 8) != 0) {
                        }
                        if ((i14 & 32) != 0) {
                        }
                        executeFast2 = nh7Var.b.executeFast("UPDATE topics SET data = ?, pinned = ?, hidden = ?, edit_date = ? WHERE did = ? AND topic_id = ?");
                        nh7Var.b.beginTransaction();
                        NativeByteBuffer nativeByteBuffer22 = new NativeByteBuffer(tL_forumTopic.getObjectSize());
                        tL_forumTopic.serializeToStream(nativeByteBuffer22);
                        executeFast2.bindByteBuffer(1, nativeByteBuffer22);
                        executeFast2.bindInteger(2, r10);
                        executeFast2.bindInteger(3, tL_forumTopic.hidden ? 1 : 0);
                        executeFast2.bindInteger(4, i3);
                        executeFast2.bindLong(5, j6);
                        executeFast2.bindLong(6, tL_forumTopic.id);
                        executeFast2.step();
                        nativeByteBuffer22.reuse();
                        hm.c3(new u97((Object) nh7Var, j6, (Object) tL_forumTopic2, i14, (byte) 10));
                        executeFast = executeFast2;
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = executeFast;
                    nh7Var.p(e, true);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    nh7Var.b.commitTransaction();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    nh7Var.b.commitTransaction();
                    throw th;
                }
                break;
            default:
                nh7 nh7Var2 = (nh7) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                if (j != 0) {
                    nh7Var2.T0(i3, j, arrayList2);
                    return;
                }
                try {
                    zj6 zj6Var = new zj6();
                    zj6 zj6Var2 = new zj6();
                    SQLiteDatabase sQLiteDatabase2 = nh7Var2.b;
                    Locale locale2 = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT uid, mid, ttl FROM messages_v2 WHERE mid IN (" + TextUtils.join(",", arrayList2) + ") AND is_channel = 0", new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            long longValue = queryFinalized.longValue(0);
                            int intValue = queryFinalized.intValue(1);
                            int intValue2 = queryFinalized.intValue(2);
                            if (intValue2 <= 0 || intValue2 == Integer.MAX_VALUE || i4 == 0 || (i2 = intValue2 + i4) < i3) {
                                ArrayList arrayList3 = (ArrayList) zj6Var.f(longValue);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    zj6Var.k(longValue, arrayList3);
                                }
                                arrayList3.add(Integer.valueOf(intValue));
                            } else {
                                SparseArray sparseArray = (SparseArray) zj6Var2.f(longValue);
                                if (sparseArray == null) {
                                    sparseArray = new SparseArray();
                                    zj6Var2.k(longValue, sparseArray);
                                }
                                ArrayList arrayList4 = (ArrayList) sparseArray.get(i2);
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                    sparseArray.put(i2, arrayList4);
                                }
                                arrayList4.add(Integer.valueOf(intValue));
                            }
                        } catch (Exception e6) {
                            e = e6;
                            sQLiteCursor2 = queryFinalized;
                            try {
                                nh7Var2.p(e, true);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th6) {
                                th = th6;
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            sQLiteCursor2 = queryFinalized;
                            if (sQLiteCursor2 != null) {
                            }
                            throw th;
                        }
                    }
                    queryFinalized.dispose();
                    int m3 = zj6Var.m();
                    for (int i17 = 0; i17 < m3; i17++) {
                        nh7Var2.T0(i3, zj6Var.j(i17), (ArrayList) zj6Var.n(i17));
                    }
                    int m4 = zj6Var2.m();
                    while (r10 < m4) {
                        nh7Var2.C(zj6Var2.j(r10), (SparseArray) zj6Var2.n(r10));
                        r10++;
                    }
                    return;
                } catch (Exception e7) {
                    e = e7;
                    sQLiteCursor2 = null;
                } catch (Throwable th8) {
                    th = th8;
                    sQLiteCursor2 = null;
                }
                break;
        }
    }

    public /* synthetic */ c80(k5 k5Var, TLObject tLObject, int i, long j, int i2, byte b) {
        this.a = b;
        this.b = k5Var;
        this.f = tLObject;
        this.c = i;
        this.d = j;
        this.e = i2;
    }

    public /* synthetic */ c80(ra6 ra6Var, int i, float[] fArr, int i2, long j) {
        this.a = (byte) 2;
        this.b = ra6Var;
        this.c = i;
        this.f = fArr;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ c80(iu6 iu6Var, ArrayList arrayList, int i, int i2, long j) {
        this.a = (byte) 3;
        this.b = iu6Var;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ c80(nh7 nh7Var, int i, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2) {
        this.a = (byte) 4;
        this.b = nh7Var;
        this.c = i;
        this.f = tL_forumTopic;
        this.d = j;
        this.e = i2;
    }
}
