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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k80 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k80(int i, int i2, long j, zk7 zk7Var, ArrayList arrayList) {
        this.a = (byte) 5;
        this.b = zk7Var;
        this.d = j;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x022c, code lost:
    
        if (r12 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x013e, code lost:
    
        r12.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x013c, code lost:
    
        if (r6 == 16) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01d1 A[Catch: all -> 0x0240, Exception -> 0x0242, TryCatch #15 {Exception -> 0x0242, all -> 0x0240, blocks: (B:150:0x0115, B:152:0x0126, B:153:0x0131, B:75:0x0155, B:88:0x01a2, B:89:0x01a6, B:91:0x01aa, B:93:0x01b7, B:94:0x01b9, B:96:0x01bd, B:97:0x01c5, B:99:0x01c9, B:100:0x01cd, B:102:0x01d1, B:103:0x01d5, B:105:0x01d9, B:106:0x01dd, B:156:0x012e), top: B:149:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d9 A[Catch: all -> 0x0240, Exception -> 0x0242, TryCatch #15 {Exception -> 0x0242, all -> 0x0240, blocks: (B:150:0x0115, B:152:0x0126, B:153:0x0131, B:75:0x0155, B:88:0x01a2, B:89:0x01a6, B:91:0x01aa, B:93:0x01b7, B:94:0x01b9, B:96:0x01bd, B:97:0x01c5, B:99:0x01c9, B:100:0x01cd, B:102:0x01d1, B:103:0x01d5, B:105:0x01d9, B:106:0x01dd, B:156:0x012e), top: B:149:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a2 A[Catch: all -> 0x0240, Exception -> 0x0242, TRY_ENTER, TryCatch #15 {Exception -> 0x0242, all -> 0x0240, blocks: (B:150:0x0115, B:152:0x0126, B:153:0x0131, B:75:0x0155, B:88:0x01a2, B:89:0x01a6, B:91:0x01aa, B:93:0x01b7, B:94:0x01b9, B:96:0x01bd, B:97:0x01c5, B:99:0x01c9, B:100:0x01cd, B:102:0x01d1, B:103:0x01d5, B:105:0x01d9, B:106:0x01dd, B:156:0x012e), top: B:149:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01aa A[Catch: all -> 0x0240, Exception -> 0x0242, TryCatch #15 {Exception -> 0x0242, all -> 0x0240, blocks: (B:150:0x0115, B:152:0x0126, B:153:0x0131, B:75:0x0155, B:88:0x01a2, B:89:0x01a6, B:91:0x01aa, B:93:0x01b7, B:94:0x01b9, B:96:0x01bd, B:97:0x01c5, B:99:0x01c9, B:100:0x01cd, B:102:0x01d1, B:103:0x01d5, B:105:0x01d9, B:106:0x01dd, B:156:0x012e), top: B:149:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01bd A[Catch: all -> 0x0240, Exception -> 0x0242, TryCatch #15 {Exception -> 0x0242, all -> 0x0240, blocks: (B:150:0x0115, B:152:0x0126, B:153:0x0131, B:75:0x0155, B:88:0x01a2, B:89:0x01a6, B:91:0x01aa, B:93:0x01b7, B:94:0x01b9, B:96:0x01bd, B:97:0x01c5, B:99:0x01c9, B:100:0x01cd, B:102:0x01d1, B:103:0x01d5, B:105:0x01d9, B:106:0x01dd, B:156:0x012e), top: B:149:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c9 A[Catch: all -> 0x0240, Exception -> 0x0242, TryCatch #15 {Exception -> 0x0242, all -> 0x0240, blocks: (B:150:0x0115, B:152:0x0126, B:153:0x0131, B:75:0x0155, B:88:0x01a2, B:89:0x01a6, B:91:0x01aa, B:93:0x01b7, B:94:0x01b9, B:96:0x01bd, B:97:0x01c5, B:99:0x01c9, B:100:0x01cd, B:102:0x01d1, B:103:0x01d5, B:105:0x01d9, B:106:0x01dd, B:156:0x012e), top: B:149:0x0115 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        wo3 k0;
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
                li7.s1(((k5) obj2).a).j4((TLRPC.User) obj, true, false);
                li7 s1 = li7.s1(i4);
                long j2 = this.d;
                int i6 = this.e;
                s1.r3(j2, i6, i6, 0, false, 0L, 0, true, 0);
                li7.s1(i4).B3(j2, 0L);
                return;
            case 1:
                int i7 = AutoMessageHeardReceiver.a;
                li7.s1(((k5) obj2).a).b4((TLRPC.Chat) obj, true);
                li7 s12 = li7.s1(i4);
                long j3 = this.d;
                int i8 = this.e;
                s12.r3(j3, i8, i8, 0, false, 0L, 0, true, 0);
                li7.s1(i4).B3(j3, 0L);
                return;
            case 2:
                le6 le6Var = (le6) obj2;
                float[] fArr = (float[]) obj;
                ByteArrayOutputStream byteArrayOutputStream = le6Var.q;
                boolean z = false;
                le6Var.u = false;
                if (i4 != le6Var.r || le6Var.d == null || fArr == null) {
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
                le6Var.s = i9;
                if (i9 < 0) {
                    le6Var.p.reset();
                    byteArrayOutputStream.reset();
                }
                up3 l = DictationLid.l(DictationLid.h(i3), fArr);
                wo3 wo3Var = (wo3) le6Var.d.d;
                StringBuilder sb = new StringBuilder("Dictation: live captions ");
                int i10 = le6Var.a;
                ku2.v(sb, i10, ": tinylid ", i3, " ms speech in ");
                sb.append(j);
                sb.append(" ms: ");
                sb.append(l);
                sb.append(" (");
                sb.append(wo3Var);
                sb.append(")");
                lf4.b(sb.toString());
                if (l != null) {
                    String str = l.a;
                    if (!l.c || (k0 = DictationAsr.k0(str, wo3Var, false)) == null) {
                        return;
                    }
                    uo3 uo3Var = (uo3) k0.b;
                    int max = Math.max(0, i3 - le6Var.o);
                    le6Var.o = Math.max(le6Var.o, i3);
                    if (uo3Var == ((uo3) wo3Var.b) && ((String) k0.c).equals((String) wo3Var.c)) {
                        le6Var.v = true;
                        if (!str.equals(le6Var.k)) {
                            le6Var.l = 0;
                        }
                        le6Var.k = str;
                        le6Var.l = Math.min(30000, le6Var.l + max);
                        le6Var.m = null;
                        le6Var.n = 0;
                        return;
                    }
                    if (!le6Var.v || l.b >= 0.8f) {
                        if (!str.equals(le6Var.m)) {
                            le6Var.m = str;
                            le6Var.n = 0;
                        }
                        int min = Math.min(30000, le6Var.n + max);
                        le6Var.n = min;
                        if (min < le6Var.l / 4) {
                            StringBuilder m = gp9.m(i10, "Dictation: live captions ", ": staying in ");
                            m.append(le6Var.k);
                            m.append(" (");
                            m.append(le6Var.l);
                            m.append(" ms), ");
                            m.append(le6Var.m);
                            m.append(" has ");
                            m.append(le6Var.n);
                            m.append(" ms");
                            lf4.b(m.toString());
                            return;
                        }
                        if (!DictationAsr.F(uo3Var)) {
                            am.f3(new s76(k0, (byte) 3));
                            return;
                        }
                        ap3 c = ap3.c(k0, le6Var);
                        if (c != null) {
                            le6Var.v = true;
                            le6Var.k = str;
                            le6Var.l = le6Var.n;
                            le6Var.m = null;
                            le6Var.n = 0;
                            StringBuilder m2 = gp9.m(i10, "Dictation: live captions ", ": replaying ");
                            m2.append(byteArrayOutputStream.size() / 32);
                            m2.append(" ms in ");
                            m2.append(k0);
                            lf4.b(m2.toString());
                            ap3 ap3Var = le6Var.d;
                            long j4 = ap3Var.c;
                            if (j4 != 0) {
                                DictationAsr.nativeSessionFree(j4);
                                ap3Var.c = 0L;
                                DictationAsr.d0((uo3) ap3Var.e);
                            }
                            le6Var.d = c;
                            le6Var.h = 0;
                            le6Var.g = 0;
                            int i11 = le6Var.w;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            ap3 ap3Var2 = le6Var.d;
                            int length = byteArray.length;
                            long j5 = ap3Var2.c;
                            if (j5 != 0) {
                                nativeSessionPush = DictationAsr.nativeSessionPush(j5, byteArray, 0, length);
                                ap3Var2.b(nativeSessionPush);
                            }
                            if (le6Var.w != i11 || le6Var.j.isEmpty()) {
                                return;
                            }
                            le6Var.j = "";
                            am.f3(new s71((Object) le6Var, le6Var.f, (Object) "", z, (byte) 2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                rx6 rx6Var = (rx6) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    if (arrayList == null) {
                        SQLitePreparedStatement executeFast3 = rx6Var.getMessagesStorage().b.executeFast("UPDATE stickers_v2 SET date = ?");
                        executeFast3.requery();
                        executeFast3.bindLong(1, i3);
                        executeFast3.step();
                        executeFast3.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast4 = rx6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_v2 VALUES(?, ?, ?, ?)");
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
                    lf4.g(e, true);
                    return;
                }
            case 4:
                zk7 zk7Var = (zk7) obj2;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj;
                int i14 = this.c;
                int i15 = i14 & 16;
                long j6 = this.d;
                if (i15 != 0) {
                    try {
                        executeFast = zk7Var.b.executeFast("UPDATE topics SET total_messages_count = ? WHERE did = ? AND topic_id = ?");
                        try {
                            executeFast.requery();
                            executeFast.bindInteger(1, tL_forumTopic2.totalMessagesCount);
                            executeFast.bindLong(2, j6);
                            executeFast.bindLong(3, zk7Var.u0(4, j6) ? fi3.n(tL_forumTopic2.from_id) : tL_forumTopic2.id);
                            executeFast.step();
                            executeFast.dispose();
                            break;
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement = executeFast;
                            sQLiteCursor = null;
                            try {
                                zk7Var.p(e, true);
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                zk7Var.b.commitTransaction();
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                zk7Var.b.commitTransaction();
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
                            zk7Var.b.commitTransaction();
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        sQLitePreparedStatement = null;
                        sQLiteCursor = null;
                        zk7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        zk7Var.b.commitTransaction();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLitePreparedStatement = null;
                        sQLiteCursor = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        zk7Var.b.commitTransaction();
                        throw th;
                    }
                } else {
                    executeFast = null;
                }
                SQLiteDatabase sQLiteDatabase = zk7Var.b;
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
                                executeFast2 = zk7Var.b.executeFast("UPDATE topics SET data = ?, pinned = ?, hidden = ?, edit_date = ? WHERE did = ? AND topic_id = ?");
                                try {
                                    zk7Var.b.beginTransaction();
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
                                    am.f3(new gd7((Object) zk7Var, j6, (Object) tL_forumTopic2, i14, (byte) 10));
                                    executeFast = executeFast2;
                                    break;
                                } catch (Exception e4) {
                                    e = e4;
                                    sQLitePreparedStatement = executeFast2;
                                    sQLiteCursor = null;
                                    zk7Var.p(e, true);
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    if (sQLiteCursor != null) {
                                    }
                                    zk7Var.b.commitTransaction();
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                    sQLitePreparedStatement = executeFast2;
                                    sQLiteCursor = null;
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    if (sQLiteCursor != null) {
                                    }
                                    zk7Var.b.commitTransaction();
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
                        executeFast2 = zk7Var.b.executeFast("UPDATE topics SET data = ?, pinned = ?, hidden = ?, edit_date = ? WHERE did = ? AND topic_id = ?");
                        zk7Var.b.beginTransaction();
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
                        am.f3(new gd7((Object) zk7Var, j6, (Object) tL_forumTopic2, i14, (byte) 10));
                        executeFast = executeFast2;
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLiteCursor = queryFinalized;
                    sQLitePreparedStatement = executeFast;
                    zk7Var.p(e, true);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    zk7Var.b.commitTransaction();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteCursor = queryFinalized;
                    sQLitePreparedStatement = executeFast;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    zk7Var.b.commitTransaction();
                    throw th;
                }
                break;
            default:
                zk7 zk7Var2 = (zk7) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                if (j != 0) {
                    zk7Var2.U0(i3, j, arrayList2);
                    return;
                }
                try {
                    vn6 vn6Var = new vn6();
                    vn6 vn6Var2 = new vn6();
                    SQLiteDatabase sQLiteDatabase2 = zk7Var2.b;
                    Locale locale2 = Locale.US;
                    SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT uid, mid, ttl FROM messages_v2 WHERE mid IN (" + TextUtils.join(",", arrayList2) + ") AND is_channel = 0", new Object[0]);
                    while (queryFinalized2.next()) {
                        try {
                            long longValue = queryFinalized2.longValue(0);
                            int intValue = queryFinalized2.intValue(1);
                            int intValue2 = queryFinalized2.intValue(2);
                            if (intValue2 <= 0 || intValue2 == Integer.MAX_VALUE || i4 == 0 || (i2 = intValue2 + i4) < i3) {
                                ArrayList arrayList3 = (ArrayList) vn6Var.f(longValue);
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                    vn6Var.k(longValue, arrayList3);
                                }
                                arrayList3.add(Integer.valueOf(intValue));
                            } else {
                                SparseArray sparseArray = (SparseArray) vn6Var2.f(longValue);
                                if (sparseArray == null) {
                                    sparseArray = new SparseArray();
                                    vn6Var2.k(longValue, sparseArray);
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
                                zk7Var2.p(e, true);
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
                    int m3 = vn6Var.m();
                    for (int i17 = 0; i17 < m3; i17++) {
                        zk7Var2.U0(i3, vn6Var.j(i17), (ArrayList) vn6Var.n(i17));
                    }
                    int m4 = vn6Var2.m();
                    while (r10 < m4) {
                        zk7Var2.C(vn6Var2.j(r10), (SparseArray) vn6Var2.n(r10));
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

    public /* synthetic */ k80(k5 k5Var, TLObject tLObject, int i, long j, int i2, byte b) {
        this.a = b;
        this.b = k5Var;
        this.f = tLObject;
        this.c = i;
        this.d = j;
        this.e = i2;
    }

    public /* synthetic */ k80(le6 le6Var, int i, float[] fArr, int i2, long j) {
        this.a = (byte) 2;
        this.b = le6Var;
        this.c = i;
        this.f = fArr;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ k80(rx6 rx6Var, ArrayList arrayList, int i, int i2, long j) {
        this.a = (byte) 3;
        this.b = rx6Var;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ k80(zk7 zk7Var, int i, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2) {
        this.a = (byte) 4;
        this.b = zk7Var;
        this.c = i;
        this.f = tL_forumTopic;
        this.d = j;
        this.e = i2;
    }
}
