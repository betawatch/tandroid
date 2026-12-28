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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e90 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ e90(int i, int i2, long j, xl7 xl7Var, ArrayList arrayList) {
        this.a = (byte) 5;
        this.b = xl7Var;
        this.d = j;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x022a, code lost:
    
        if (r12 != null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0139, code lost:
    
        r12.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0137, code lost:
    
        if (r6 == 16) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0254  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        bl2 A0;
        String nativeSessionPush;
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement executeFast;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i;
        int i2;
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        sQLitePreparedStatement = null;
        long j = this.d;
        int i3 = this.e;
        int i4 = this.c;
        Object obj = this.f;
        Object obj2 = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                int i5 = AutoMessageHeardReceiver.a;
                gj7.w1(((j5) obj2).a).p4((qzc) obj, true, false);
                gj7 w1 = gj7.w1(i4);
                long j2 = this.d;
                int i6 = this.e;
                w1.w3(j2, i6, i6, 0, false, 0L, 0, true, 0);
                gj7.w1(i4).G3(j2, 0L);
                return;
            case 1:
                int i7 = AutoMessageHeardReceiver.a;
                gj7.w1(((j5) obj2).a).h4((tub) obj, true);
                gj7 w12 = gj7.w1(i4);
                long j3 = this.d;
                int i8 = this.e;
                w12.w3(j3, i8, i8, 0, false, 0L, 0, true, 0);
                gj7.w1(i4).G3(j3, 0L);
                return;
            case 2:
                nf6 nf6Var = (nf6) obj2;
                float[] fArr = (float[]) obj;
                ByteArrayOutputStream byteArrayOutputStream = nf6Var.q;
                boolean z = false;
                nf6Var.u = false;
                if (i4 != nf6Var.r || nf6Var.d == null || fArr == null) {
                    return;
                }
                int i9 = 0;
                while (true) {
                    int[] iArr = DictationLid.m;
                    if (i9 >= iArr.length) {
                        i9 = -1;
                    } else if (iArr[i9] <= i3) {
                        i9++;
                    }
                }
                nf6Var.s = i9;
                if (i9 < 0) {
                    nf6Var.p.reset();
                    byteArrayOutputStream.reset();
                }
                yq3 n = DictationLid.n(DictationLid.i(i3), fArr);
                bl2 bl2Var = (bl2) nf6Var.d.d;
                StringBuilder sb = new StringBuilder("Dictation: live captions ");
                int i10 = nf6Var.a;
                du2.w(sb, i10, ": tinylid ", i3, " ms speech in ");
                sb.append(j);
                sb.append(" ms: ");
                sb.append(n);
                sb.append(" (");
                sb.append(bl2Var);
                sb.append(")");
                tg4.b(sb.toString());
                if (n != null) {
                    String str = n.a;
                    if (!n.c || (A0 = DictationAsr.A0(str, bl2Var, false)) == null) {
                        return;
                    }
                    xp3 xp3Var = (xp3) A0.b;
                    int max = Math.max(0, i3 - nf6Var.o);
                    nf6Var.o = Math.max(nf6Var.o, i3);
                    if (xp3Var == ((xp3) bl2Var.b) && ((String) A0.c).equals((String) bl2Var.c)) {
                        nf6Var.v = true;
                        if (!str.equals(nf6Var.k)) {
                            nf6Var.l = 0;
                        }
                        nf6Var.k = str;
                        nf6Var.l = Math.min(30000, nf6Var.l + max);
                        nf6Var.m = null;
                        nf6Var.n = 0;
                        return;
                    }
                    if (!nf6Var.v || n.b >= 0.8f) {
                        if (!str.equals(nf6Var.m)) {
                            nf6Var.m = str;
                            nf6Var.n = 0;
                        }
                        int min = Math.min(30000, nf6Var.n + max);
                        nf6Var.n = min;
                        if (min < nf6Var.l / 4) {
                            StringBuilder m = emb.m(i10, "Dictation: live captions ", ": staying in ");
                            m.append(nf6Var.k);
                            m.append(" (");
                            m.append(nf6Var.l);
                            m.append(" ms), ");
                            m.append(nf6Var.m);
                            m.append(" has ");
                            m.append(nf6Var.n);
                            m.append(" ms");
                            tg4.b(m.toString());
                            return;
                        }
                        if (!DictationAsr.S(xp3Var)) {
                            nm.h3(new mp3(A0, b2));
                            return;
                        }
                        cq3 c = cq3.c(A0, nf6Var);
                        if (c != null) {
                            nf6Var.v = true;
                            nf6Var.k = str;
                            nf6Var.l = nf6Var.n;
                            nf6Var.m = null;
                            nf6Var.n = 0;
                            StringBuilder m2 = emb.m(i10, "Dictation: live captions ", ": replaying ");
                            m2.append(byteArrayOutputStream.size() / 32);
                            m2.append(" ms in ");
                            m2.append(A0);
                            tg4.b(m2.toString());
                            cq3 cq3Var = nf6Var.d;
                            long j4 = cq3Var.c;
                            if (j4 != 0) {
                                DictationAsr.nativeSessionFree(j4);
                                cq3Var.c = 0L;
                                DictationAsr.s0((xp3) cq3Var.e);
                            }
                            nf6Var.d = c;
                            nf6Var.h = 0;
                            nf6Var.g = 0;
                            int i11 = nf6Var.w;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            cq3 cq3Var2 = nf6Var.d;
                            int length = byteArray.length;
                            long j5 = cq3Var2.c;
                            if (j5 != 0) {
                                nativeSessionPush = DictationAsr.nativeSessionPush(j5, byteArray, 0, length);
                                cq3Var2.b(nativeSessionPush);
                            }
                            if (nf6Var.w != i11 || nf6Var.j.isEmpty()) {
                                return;
                            }
                            nf6Var.j = "";
                            nm.h3(new b81((Object) nf6Var, nf6Var.f, (Object) "", z, (byte) 2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                sy6 sy6Var = (sy6) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    if (arrayList == null) {
                        SQLitePreparedStatement executeFast2 = sy6Var.getMessagesStorage().b.executeFast("UPDATE stickers_v2 SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i3);
                        executeFast2.step();
                        executeFast2.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast3 = sy6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.requery();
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
                    executeFast3.bindInteger(1, i4 + 1);
                    executeFast3.bindByteBuffer(2, nativeByteBuffer);
                    executeFast3.bindInteger(3, i3);
                    executeFast3.bindLong(4, j);
                    executeFast3.step();
                    nativeByteBuffer.reuse();
                    executeFast3.dispose();
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 4:
                xl7 xl7Var = (xl7) obj2;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj;
                int i14 = this.c;
                int i15 = i14 & 16;
                long j6 = this.d;
                if (i15 != 0) {
                    try {
                        executeFast = xl7Var.b.executeFast("UPDATE topics SET total_messages_count = ? WHERE did = ? AND topic_id = ?");
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        try {
                            xl7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            xl7Var.b.commitTransaction();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            xl7Var.b.commitTransaction();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        xl7Var.b.commitTransaction();
                        throw th;
                    }
                    try {
                        executeFast.requery();
                        executeFast.bindInteger(1, tL_forumTopic2.totalMessagesCount);
                        executeFast.bindLong(2, j6);
                        executeFast.bindLong(3, xl7Var.v0(4, j6) ? fj3.n(tL_forumTopic2.from_id) : tL_forumTopic2.id);
                        executeFast.step();
                        executeFast.dispose();
                        break;
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = executeFast;
                        xl7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        xl7Var.b.commitTransaction();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = executeFast;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        xl7Var.b.commitTransaction();
                        throw th;
                    }
                } else {
                    executeFast = null;
                }
                SQLiteDatabase sQLiteDatabase = xl7Var.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data, edit_date FROM topics WHERE did = " + j6 + " AND topic_id = " + tL_forumTopic2.id, new Object[0]);
                try {
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        i = sQLiteCursor.intValue(1);
                        if (byteBufferValue != null) {
                            tL_forumTopic = TLRPC.TL_forumTopic.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                            byteBufferValue.reuse();
                        } else {
                            tL_forumTopic = null;
                        }
                    } else {
                        tL_forumTopic = null;
                        i = 0;
                    }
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
                        SQLitePreparedStatement executeFast4 = xl7Var.b.executeFast("UPDATE topics SET data = ?, pinned = ?, hidden = ?, edit_date = ? WHERE did = ? AND topic_id = ?");
                        try {
                            xl7Var.b.beginTransaction();
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_forumTopic.getObjectSize());
                            tL_forumTopic.serializeToStream(nativeByteBuffer2);
                            executeFast4.bindByteBuffer(1, nativeByteBuffer2);
                            executeFast4.bindInteger(2, r10);
                            executeFast4.bindInteger(3, tL_forumTopic.hidden ? 1 : 0);
                            executeFast4.bindInteger(4, i3);
                            executeFast4.bindLong(5, j6);
                            executeFast4.bindLong(6, tL_forumTopic.id);
                            executeFast4.step();
                            nativeByteBuffer2.reuse();
                            nm.h3(new xd7((Object) xl7Var, j6, (Object) tL_forumTopic2, i14, (byte) 11));
                            executeFast = executeFast4;
                            break;
                        } catch (Exception e4) {
                            e = e4;
                            sQLitePreparedStatement = executeFast4;
                            sQLiteCursor = null;
                            xl7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            xl7Var.b.commitTransaction();
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            sQLitePreparedStatement = executeFast4;
                            sQLiteCursor = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            xl7Var.b.commitTransaction();
                            throw th;
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = executeFast;
                    xl7Var.p(e, true);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    xl7Var.b.commitTransaction();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    xl7Var.b.commitTransaction();
                    throw th;
                }
                break;
            default:
                xl7 xl7Var2 = (xl7) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                try {
                    if (j != 0) {
                        xl7Var2.X0(i3, j, arrayList2);
                        return;
                    }
                    try {
                        xo6 xo6Var = new xo6();
                        xo6 xo6Var2 = new xo6();
                        SQLiteDatabase sQLiteDatabase2 = xl7Var2.b;
                        Locale locale2 = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT uid, mid, ttl FROM messages_v2 WHERE mid IN (" + TextUtils.join(",", arrayList2) + ") AND is_channel = 0", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                int intValue = queryFinalized.intValue(1);
                                int intValue2 = queryFinalized.intValue(2);
                                if (intValue2 <= 0 || intValue2 == Integer.MAX_VALUE || i4 == 0 || (i2 = intValue2 + i4) < i3) {
                                    ArrayList arrayList3 = (ArrayList) xo6Var.f(longValue);
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                        xo6Var.k(longValue, arrayList3);
                                    }
                                    arrayList3.add(Integer.valueOf(intValue));
                                } else {
                                    SparseArray sparseArray = (SparseArray) xo6Var2.f(longValue);
                                    if (sparseArray == null) {
                                        sparseArray = new SparseArray();
                                        xo6Var2.k(longValue, sparseArray);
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
                                xl7Var2.p(e, true);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th6) {
                                th = th6;
                                sQLiteCursor3 = queryFinalized;
                                if (sQLiteCursor3 != null) {
                                    sQLiteCursor3.dispose();
                                }
                                throw th;
                            }
                        }
                        queryFinalized.dispose();
                        int m3 = xo6Var.m();
                        for (int i17 = 0; i17 < m3; i17++) {
                            xl7Var2.X0(i3, xo6Var.j(i17), (ArrayList) xo6Var.n(i17));
                        }
                        int m4 = xo6Var2.m();
                        while (r10 < m4) {
                            xl7Var2.D(xo6Var2.j(r10), (SparseArray) xo6Var2.n(r10));
                            r10++;
                        }
                        return;
                    } catch (Exception e7) {
                        e = e7;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
                break;
        }
    }

    public /* synthetic */ e90(j5 j5Var, TLObject tLObject, int i, long j, int i2, byte b) {
        this.a = b;
        this.b = j5Var;
        this.f = tLObject;
        this.c = i;
        this.d = j;
        this.e = i2;
    }

    public /* synthetic */ e90(nf6 nf6Var, int i, float[] fArr, int i2, long j) {
        this.a = (byte) 2;
        this.b = nf6Var;
        this.c = i;
        this.f = fArr;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ e90(sy6 sy6Var, ArrayList arrayList, int i, int i2, long j) {
        this.a = (byte) 3;
        this.b = sy6Var;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ e90(xl7 xl7Var, int i, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2) {
        this.a = (byte) 4;
        this.b = xl7Var;
        this.c = i;
        this.f = tL_forumTopic;
        this.d = j;
        this.e = i2;
    }
}
