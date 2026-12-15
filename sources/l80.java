// default package

import android.text.TextUtils;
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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l80 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ l80(int i, int i2, long j, wl7 wl7Var, ArrayList arrayList) {
        this.a = (byte) 5;
        this.b = wl7Var;
        this.d = j;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x022d, code lost:
    
        if (r8 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x013f, code lost:
    
        r8.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x013d, code lost:
    
        if (r5 == 16) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01d2 A[Catch: all -> 0x0241, Exception -> 0x0243, TryCatch #15 {Exception -> 0x0243, all -> 0x0241, blocks: (B:150:0x0115, B:152:0x0126, B:153:0x0132, B:75:0x0156, B:88:0x01a3, B:89:0x01a7, B:91:0x01ab, B:93:0x01b8, B:94:0x01ba, B:96:0x01be, B:97:0x01c6, B:99:0x01ca, B:100:0x01ce, B:102:0x01d2, B:103:0x01d6, B:105:0x01da, B:106:0x01de, B:156:0x012f), top: B:149:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01da A[Catch: all -> 0x0241, Exception -> 0x0243, TryCatch #15 {Exception -> 0x0243, all -> 0x0241, blocks: (B:150:0x0115, B:152:0x0126, B:153:0x0132, B:75:0x0156, B:88:0x01a3, B:89:0x01a7, B:91:0x01ab, B:93:0x01b8, B:94:0x01ba, B:96:0x01be, B:97:0x01c6, B:99:0x01ca, B:100:0x01ce, B:102:0x01d2, B:103:0x01d6, B:105:0x01da, B:106:0x01de, B:156:0x012f), top: B:149:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a3 A[Catch: all -> 0x0241, Exception -> 0x0243, TRY_ENTER, TryCatch #15 {Exception -> 0x0243, all -> 0x0241, blocks: (B:150:0x0115, B:152:0x0126, B:153:0x0132, B:75:0x0156, B:88:0x01a3, B:89:0x01a7, B:91:0x01ab, B:93:0x01b8, B:94:0x01ba, B:96:0x01be, B:97:0x01c6, B:99:0x01ca, B:100:0x01ce, B:102:0x01d2, B:103:0x01d6, B:105:0x01da, B:106:0x01de, B:156:0x012f), top: B:149:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ab A[Catch: all -> 0x0241, Exception -> 0x0243, TryCatch #15 {Exception -> 0x0243, all -> 0x0241, blocks: (B:150:0x0115, B:152:0x0126, B:153:0x0132, B:75:0x0156, B:88:0x01a3, B:89:0x01a7, B:91:0x01ab, B:93:0x01b8, B:94:0x01ba, B:96:0x01be, B:97:0x01c6, B:99:0x01ca, B:100:0x01ce, B:102:0x01d2, B:103:0x01d6, B:105:0x01da, B:106:0x01de, B:156:0x012f), top: B:149:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01be A[Catch: all -> 0x0241, Exception -> 0x0243, TryCatch #15 {Exception -> 0x0243, all -> 0x0241, blocks: (B:150:0x0115, B:152:0x0126, B:153:0x0132, B:75:0x0156, B:88:0x01a3, B:89:0x01a7, B:91:0x01ab, B:93:0x01b8, B:94:0x01ba, B:96:0x01be, B:97:0x01c6, B:99:0x01ca, B:100:0x01ce, B:102:0x01d2, B:103:0x01d6, B:105:0x01da, B:106:0x01de, B:156:0x012f), top: B:149:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ca A[Catch: all -> 0x0241, Exception -> 0x0243, TryCatch #15 {Exception -> 0x0243, all -> 0x0241, blocks: (B:150:0x0115, B:152:0x0126, B:153:0x0132, B:75:0x0156, B:88:0x01a3, B:89:0x01a7, B:91:0x01ab, B:93:0x01b8, B:94:0x01ba, B:96:0x01be, B:97:0x01c6, B:99:0x01ca, B:100:0x01ce, B:102:0x01d2, B:103:0x01d6, B:105:0x01da, B:106:0x01de, B:156:0x012f), top: B:149:0x0115 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        jp3 m0;
        String nativeSessionPush;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement executeFast;
        SQLiteCursor sQLiteCursor;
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
                ij7.s1(((k5) obj2).a).j4((TLRPC.User) obj, true, false);
                ij7 s1 = ij7.s1(i4);
                long j2 = this.d;
                int i6 = this.e;
                s1.r3(j2, i6, i6, 0, false, 0L, 0, true, 0);
                ij7.s1(i4).B3(j2, 0L);
                return;
            case 1:
                int i7 = AutoMessageHeardReceiver.a;
                ij7.s1(((k5) obj2).a).b4((TLRPC.Chat) obj, true);
                ij7 s12 = ij7.s1(i4);
                long j3 = this.d;
                int i8 = this.e;
                s12.r3(j3, i8, i8, 0, false, 0L, 0, true, 0);
                ij7.s1(i4).B3(j3, 0L);
                return;
            case 2:
                hf6 hf6Var = (hf6) obj2;
                float[] fArr = (float[]) obj;
                ByteArrayOutputStream byteArrayOutputStream = hf6Var.q;
                boolean z = false;
                hf6Var.u = false;
                if (i4 != hf6Var.r || hf6Var.d == null || fArr == null) {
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
                hf6Var.s = i9;
                if (i9 < 0) {
                    hf6Var.p.reset();
                    byteArrayOutputStream.reset();
                }
                hq3 l = DictationLid.l(DictationLid.h(i3), fArr);
                jp3 jp3Var = (jp3) hf6Var.d.d;
                StringBuilder sb = new StringBuilder("Dictation: live captions ");
                int i10 = hf6Var.a;
                zu2.v(sb, i10, ": tinylid ", i3, " ms speech in ");
                sb.append(j);
                sb.append(" ms: ");
                sb.append(l);
                sb.append(" (");
                sb.append(jp3Var);
                sb.append(")");
                zf4.b(sb.toString());
                if (l != null) {
                    String str = l.a;
                    if (!l.c || (m0 = DictationAsr.m0(str, jp3Var, false)) == null) {
                        return;
                    }
                    hp3 hp3Var = (hp3) m0.b;
                    int max = Math.max(0, i3 - hf6Var.o);
                    hf6Var.o = Math.max(hf6Var.o, i3);
                    if (hp3Var == ((hp3) jp3Var.b) && ((String) m0.c).equals((String) jp3Var.c)) {
                        hf6Var.v = true;
                        if (!str.equals(hf6Var.k)) {
                            hf6Var.l = 0;
                        }
                        hf6Var.k = str;
                        hf6Var.l = Math.min(30000, hf6Var.l + max);
                        hf6Var.m = null;
                        hf6Var.n = 0;
                        return;
                    }
                    if (!hf6Var.v || l.b >= 0.8f) {
                        if (!str.equals(hf6Var.m)) {
                            hf6Var.m = str;
                            hf6Var.n = 0;
                        }
                        int min = Math.min(30000, hf6Var.n + max);
                        hf6Var.n = min;
                        if (min < hf6Var.l / 4) {
                            StringBuilder l2 = ms9.l(i10, "Dictation: live captions ", ": staying in ");
                            l2.append(hf6Var.k);
                            l2.append(" (");
                            l2.append(hf6Var.l);
                            l2.append(" ms), ");
                            l2.append(hf6Var.m);
                            l2.append(" has ");
                            l2.append(hf6Var.n);
                            l2.append(" ms");
                            zf4.b(l2.toString());
                            return;
                        }
                        if (!DictationAsr.G(hp3Var)) {
                            bm.f3(new d86(m0, (byte) 4));
                            return;
                        }
                        np3 c = np3.c(m0, hf6Var);
                        if (c != null) {
                            hf6Var.v = true;
                            hf6Var.k = str;
                            hf6Var.l = hf6Var.n;
                            hf6Var.m = null;
                            hf6Var.n = 0;
                            StringBuilder l3 = ms9.l(i10, "Dictation: live captions ", ": replaying ");
                            l3.append(byteArrayOutputStream.size() / 32);
                            l3.append(" ms in ");
                            l3.append(m0);
                            zf4.b(l3.toString());
                            np3 np3Var = hf6Var.d;
                            long j4 = np3Var.c;
                            if (j4 != 0) {
                                DictationAsr.nativeSessionFree(j4);
                                np3Var.c = 0L;
                                DictationAsr.e0((hp3) np3Var.e);
                            }
                            hf6Var.d = c;
                            hf6Var.h = 0;
                            hf6Var.g = 0;
                            int i11 = hf6Var.w;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            np3 np3Var2 = hf6Var.d;
                            int length = byteArray.length;
                            long j5 = np3Var2.c;
                            if (j5 != 0) {
                                nativeSessionPush = DictationAsr.nativeSessionPush(j5, byteArray, 0, length);
                                np3Var2.b(nativeSessionPush);
                            }
                            if (hf6Var.w != i11 || hf6Var.j.isEmpty()) {
                                return;
                            }
                            hf6Var.j = "";
                            bm.f3(new v71((Object) hf6Var, hf6Var.f, (Object) "", z, (byte) 2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                my6 my6Var = (my6) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    if (arrayList == null) {
                        SQLitePreparedStatement executeFast3 = my6Var.getMessagesStorage().b.executeFast("UPDATE stickers_v2 SET date = ?");
                        executeFast3.requery();
                        executeFast3.bindLong(1, i3);
                        executeFast3.step();
                        executeFast3.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast4 = my6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_v2 VALUES(?, ?, ?, ?)");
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
                    zf4.g(e, true);
                    return;
                }
            case 4:
                wl7 wl7Var = (wl7) obj2;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj;
                int i14 = this.c;
                int i15 = i14 & 16;
                long j6 = this.d;
                if (i15 != 0) {
                    try {
                        executeFast = wl7Var.b.executeFast("UPDATE topics SET total_messages_count = ? WHERE did = ? AND topic_id = ?");
                        try {
                            executeFast.requery();
                            executeFast.bindInteger(1, tL_forumTopic2.totalMessagesCount);
                            executeFast.bindLong(2, j6);
                            executeFast.bindLong(3, wl7Var.u0(4, j6) ? ri3.n(tL_forumTopic2.from_id) : tL_forumTopic2.id);
                            executeFast.step();
                            executeFast.dispose();
                            break;
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement = executeFast;
                            sQLiteCursor = null;
                            try {
                                wl7Var.p(e, true);
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                wl7Var.b.commitTransaction();
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                wl7Var.b.commitTransaction();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLitePreparedStatement = executeFast;
                            sQLiteCursor = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            wl7Var.b.commitTransaction();
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        sQLitePreparedStatement = null;
                        sQLiteCursor = null;
                        wl7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        wl7Var.b.commitTransaction();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLitePreparedStatement = null;
                        sQLiteCursor = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        wl7Var.b.commitTransaction();
                        throw th;
                    }
                } else {
                    executeFast = null;
                }
                SQLiteDatabase sQLiteDatabase = wl7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, edit_date FROM topics WHERE did = " + j6 + " AND topic_id = " + tL_forumTopic2.id, new Object[0]);
                try {
                    if (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        i = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            tL_forumTopic = TLRPC.TL_forumTopic.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                            byteBufferValue.reuse();
                            queryFinalized.dispose();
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
                                executeFast2 = wl7Var.b.executeFast("UPDATE topics SET data = ?, pinned = ?, hidden = ?, edit_date = ? WHERE did = ? AND topic_id = ?");
                                try {
                                    wl7Var.b.beginTransaction();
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
                                    bm.f3(new de7((Object) wl7Var, j6, (Object) tL_forumTopic2, i14, (byte) 11));
                                    executeFast = executeFast2;
                                    break;
                                } catch (Exception e4) {
                                    e = e4;
                                    sQLitePreparedStatement = executeFast2;
                                    sQLiteCursor = null;
                                    wl7Var.p(e, true);
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    if (sQLiteCursor != null) {
                                    }
                                    wl7Var.b.commitTransaction();
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                    sQLitePreparedStatement = executeFast2;
                                    sQLiteCursor = null;
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    if (sQLiteCursor != null) {
                                    }
                                    wl7Var.b.commitTransaction();
                                    throw th;
                                }
                            }
                        }
                    } else {
                        i = 0;
                    }
                    tL_forumTopic = null;
                    queryFinalized.dispose();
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
                        executeFast2 = wl7Var.b.executeFast("UPDATE topics SET data = ?, pinned = ?, hidden = ?, edit_date = ? WHERE did = ? AND topic_id = ?");
                        wl7Var.b.beginTransaction();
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
                        bm.f3(new de7((Object) wl7Var, j6, (Object) tL_forumTopic2, i14, (byte) 11));
                        executeFast = executeFast2;
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLiteCursor = queryFinalized;
                    sQLitePreparedStatement = executeFast;
                    wl7Var.p(e, true);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    wl7Var.b.commitTransaction();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteCursor = queryFinalized;
                    sQLitePreparedStatement = executeFast;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    wl7Var.b.commitTransaction();
                    throw th;
                }
                break;
            default:
                wl7 wl7Var2 = (wl7) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                if (j != 0) {
                    wl7Var2.V0(i3, j, arrayList2);
                    return;
                }
                try {
                    ro6 ro6Var = new ro6();
                    ro6 ro6Var2 = new ro6();
                    SQLiteDatabase sQLiteDatabase2 = wl7Var2.b;
                    Locale locale2 = Locale.US;
                    SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid, mid, ttl FROM messages_v2 WHERE mid IN (" + TextUtils.join(",", arrayList2) + ") AND is_channel = 0", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            long longValue = queryFinalized2.longValue(0);
                            int intValue = queryFinalized2.intValue(1);
                            int intValue2 = queryFinalized2.intValue(2);
                            if (intValue2 <= 0 || intValue2 == Integer.MAX_VALUE || i4 == 0 || (i2 = intValue2 + i4) < i3) {
                                ArrayList arrayList3 = (ArrayList) ro6Var.f(longValue);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    ro6Var.k(longValue, arrayList3);
                                }
                                arrayList3.add(Integer.valueOf(intValue));
                            } else {
                                SparseArray sparseArray = (SparseArray) ro6Var2.f(longValue);
                                if (sparseArray == null) {
                                    sparseArray = new SparseArray();
                                    ro6Var2.k(longValue, sparseArray);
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
                            sQLiteCursor2 = queryFinalized2;
                            try {
                                wl7Var2.p(e, true);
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
                            sQLiteCursor2 = queryFinalized2;
                            if (sQLiteCursor2 != null) {
                            }
                            throw th;
                        }
                    }
                    queryFinalized2.dispose();
                    int m = ro6Var.m();
                    for (int i17 = 0; i17 < m; i17++) {
                        wl7Var2.V0(i3, ro6Var.j(i17), (ArrayList) ro6Var.n(i17));
                    }
                    int m2 = ro6Var2.m();
                    while (r10 < m2) {
                        wl7Var2.C(ro6Var2.j(r10), (SparseArray) ro6Var2.n(r10));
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

    public /* synthetic */ l80(k5 k5Var, TLObject tLObject, int i, long j, int i2, byte b) {
        this.a = b;
        this.b = k5Var;
        this.f = tLObject;
        this.c = i;
        this.d = j;
        this.e = i2;
    }

    public /* synthetic */ l80(hf6 hf6Var, int i, float[] fArr, int i2, long j) {
        this.a = (byte) 2;
        this.b = hf6Var;
        this.c = i;
        this.f = fArr;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ l80(my6 my6Var, ArrayList arrayList, int i, int i2, long j) {
        this.a = (byte) 3;
        this.b = my6Var;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ l80(wl7 wl7Var, int i, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2) {
        this.a = (byte) 4;
        this.b = wl7Var;
        this.c = i;
        this.f = tL_forumTopic;
        this.d = j;
        this.e = i2;
    }
}
