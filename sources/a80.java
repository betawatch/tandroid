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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a80 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ a80(int i, int i2, long j, pj7 pj7Var, ArrayList arrayList) {
        this.a = (byte) 5;
        this.b = pj7Var;
        this.d = j;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0229, code lost:
    
        if (r12 != null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0138, code lost:
    
        r12.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0136, code lost:
    
        if (r6 == 16) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0253  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        oo3 g0;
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
        switch (b) {
            case 0:
                int i5 = AutoMessageHeardReceiver.a;
                ah7.s1(((k5) obj2).a).j4((TLRPC.User) obj, true, false);
                ah7 s1 = ah7.s1(i4);
                long j2 = this.d;
                int i6 = this.e;
                s1.r3(j2, i6, i6, 0, false, 0L, 0, true, 0);
                ah7.s1(i4).B3(j2, 0L);
                return;
            case 1:
                int i7 = AutoMessageHeardReceiver.a;
                ah7.s1(((k5) obj2).a).b4((TLRPC.Chat) obj, true);
                ah7 s12 = ah7.s1(i4);
                long j3 = this.d;
                int i8 = this.e;
                s12.r3(j3, i8, i8, 0, false, 0L, 0, true, 0);
                ah7.s1(i4).B3(j3, 0L);
                return;
            case 2:
                tc6 tc6Var = (tc6) obj2;
                float[] fArr = (float[]) obj;
                ByteArrayOutputStream byteArrayOutputStream = tc6Var.q;
                boolean z = false;
                tc6Var.u = false;
                if (i4 != tc6Var.r || tc6Var.d == null || fArr == null) {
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
                tc6Var.s = i9;
                if (i9 < 0) {
                    tc6Var.p.reset();
                    byteArrayOutputStream.reset();
                }
                np3 l = DictationLid.l(DictationLid.h(i3), fArr);
                oo3 oo3Var = (oo3) tc6Var.d.d;
                StringBuilder sb = new StringBuilder("Dictation: live captions ");
                int i10 = tc6Var.a;
                zt2.w(sb, i10, ": tinylid ", i3, " ms speech in ");
                sb.append(j);
                sb.append(" ms: ");
                sb.append(l);
                sb.append(" (");
                sb.append(oo3Var);
                sb.append(")");
                ve4.b(sb.toString());
                if (l != null) {
                    String str = l.a;
                    if (!l.c || (g0 = DictationAsr.g0(str, oo3Var, false)) == null) {
                        return;
                    }
                    mo3 mo3Var = (mo3) g0.b;
                    int max = Math.max(0, i3 - tc6Var.o);
                    tc6Var.o = Math.max(tc6Var.o, i3);
                    if (mo3Var == ((mo3) oo3Var.b) && ((String) g0.c).equals((String) oo3Var.c)) {
                        tc6Var.v = true;
                        if (!str.equals(tc6Var.k)) {
                            tc6Var.l = 0;
                        }
                        tc6Var.k = str;
                        tc6Var.l = Math.min(30000, tc6Var.l + max);
                        tc6Var.m = null;
                        tc6Var.n = 0;
                        return;
                    }
                    if (!tc6Var.v || l.b >= 0.8f) {
                        if (!str.equals(tc6Var.m)) {
                            tc6Var.m = str;
                            tc6Var.n = 0;
                        }
                        int min = Math.min(30000, tc6Var.n + max);
                        tc6Var.n = min;
                        if (min < tc6Var.l / 4) {
                            StringBuilder l2 = ep9.l(i10, "Dictation: live captions ", ": staying in ");
                            l2.append(tc6Var.k);
                            l2.append(" (");
                            l2.append(tc6Var.l);
                            l2.append(" ms), ");
                            l2.append(tc6Var.m);
                            l2.append(" has ");
                            l2.append(tc6Var.n);
                            l2.append(" ms");
                            ve4.b(l2.toString());
                            return;
                        }
                        if (!DictationAsr.D(mo3Var)) {
                            pl.e3(new rc6(g0, (byte) 0));
                            return;
                        }
                        so3 c = so3.c(g0, tc6Var);
                        if (c != null) {
                            tc6Var.v = true;
                            tc6Var.k = str;
                            tc6Var.l = tc6Var.n;
                            tc6Var.m = null;
                            tc6Var.n = 0;
                            StringBuilder l3 = ep9.l(i10, "Dictation: live captions ", ": replaying ");
                            l3.append(byteArrayOutputStream.size() / 32);
                            l3.append(" ms in ");
                            l3.append(g0);
                            ve4.b(l3.toString());
                            so3 so3Var = tc6Var.d;
                            long j4 = so3Var.c;
                            if (j4 != 0) {
                                DictationAsr.nativeSessionFree(j4);
                                so3Var.c = 0L;
                                DictationAsr.a0((mo3) so3Var.e);
                            }
                            tc6Var.d = c;
                            tc6Var.h = 0;
                            tc6Var.g = 0;
                            int i11 = tc6Var.w;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            so3 so3Var2 = tc6Var.d;
                            int length = byteArray.length;
                            long j5 = so3Var2.c;
                            if (j5 != 0) {
                                nativeSessionPush = DictationAsr.nativeSessionPush(j5, byteArray, 0, length);
                                so3Var2.b(nativeSessionPush);
                            }
                            if (tc6Var.w != i11 || tc6Var.j.isEmpty()) {
                                return;
                            }
                            tc6Var.j = "";
                            pl.e3(new i71((Object) tc6Var, tc6Var.f, (Object) "", z, (byte) 2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                iw6 iw6Var = (iw6) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    if (arrayList == null) {
                        SQLitePreparedStatement executeFast2 = iw6Var.getMessagesStorage().b.executeFast("UPDATE stickers_v2 SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i3);
                        executeFast2.step();
                        executeFast2.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast3 = iw6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.requery();
                    int i12 = 4;
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        i12 += ((TLRPC.TL_messages_stickerSet) arrayList.get(i13)).getObjectSize();
                    }
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i12);
                    nativeByteBuffer.writeInt32(arrayList.size());
                    while (r11 < arrayList.size()) {
                        ((TLRPC.TL_messages_stickerSet) arrayList.get(r11)).serializeToStream(nativeByteBuffer);
                        r11++;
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
                    ve4.g(e, true);
                    return;
                }
            case 4:
                pj7 pj7Var = (pj7) obj2;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj;
                int i14 = this.c;
                int i15 = i14 & 16;
                long j6 = this.d;
                if (i15 != 0) {
                    try {
                        executeFast = pj7Var.b.executeFast("UPDATE topics SET total_messages_count = ? WHERE did = ? AND topic_id = ?");
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        try {
                            pj7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            pj7Var.b.commitTransaction();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            pj7Var.b.commitTransaction();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        pj7Var.b.commitTransaction();
                        throw th;
                    }
                    try {
                        executeFast.requery();
                        executeFast.bindInteger(1, tL_forumTopic2.totalMessagesCount);
                        executeFast.bindLong(2, j6);
                        executeFast.bindLong(3, pj7Var.u0(4, j6) ? vh3.n(tL_forumTopic2.from_id) : tL_forumTopic2.id);
                        executeFast.step();
                        executeFast.dispose();
                        break;
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = executeFast;
                        pj7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        pj7Var.b.commitTransaction();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = executeFast;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        pj7Var.b.commitTransaction();
                        throw th;
                    }
                } else {
                    executeFast = null;
                }
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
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
                        r11 = tL_forumTopic.pinned ? tL_forumTopic.pinnedOrder + 1 : 0;
                        if ((i14 & 8) != 0) {
                            tL_forumTopic.closed = tL_forumTopic2.closed;
                        }
                        if ((i14 & 32) != 0) {
                            tL_forumTopic.hidden = tL_forumTopic2.hidden;
                        }
                        SQLitePreparedStatement executeFast4 = pj7Var.b.executeFast("UPDATE topics SET data = ?, pinned = ?, hidden = ?, edit_date = ? WHERE did = ? AND topic_id = ?");
                        try {
                            pj7Var.b.beginTransaction();
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_forumTopic.getObjectSize());
                            tL_forumTopic.serializeToStream(nativeByteBuffer2);
                            executeFast4.bindByteBuffer(1, nativeByteBuffer2);
                            executeFast4.bindInteger(2, r11);
                            executeFast4.bindInteger(3, tL_forumTopic.hidden ? 1 : 0);
                            executeFast4.bindInteger(4, i3);
                            executeFast4.bindLong(5, j6);
                            executeFast4.bindLong(6, tL_forumTopic.id);
                            executeFast4.step();
                            nativeByteBuffer2.reuse();
                            pl.e3(new ub7((Object) pj7Var, j6, (Object) tL_forumTopic2, i14, (byte) 10));
                            executeFast = executeFast4;
                            break;
                        } catch (Exception e4) {
                            e = e4;
                            sQLitePreparedStatement = executeFast4;
                            sQLiteCursor = null;
                            pj7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            pj7Var.b.commitTransaction();
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            sQLitePreparedStatement = executeFast4;
                            sQLiteCursor = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            pj7Var.b.commitTransaction();
                            throw th;
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = executeFast;
                    pj7Var.p(e, true);
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    pj7Var.b.commitTransaction();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    pj7Var.b.commitTransaction();
                    throw th;
                }
                break;
            default:
                pj7 pj7Var2 = (pj7) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                try {
                    if (j != 0) {
                        pj7Var2.U0(i3, j, arrayList2);
                        return;
                    }
                    try {
                        bm6 bm6Var = new bm6();
                        bm6 bm6Var2 = new bm6();
                        SQLiteDatabase sQLiteDatabase2 = pj7Var2.b;
                        Locale locale2 = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT uid, mid, ttl FROM messages_v2 WHERE mid IN (" + TextUtils.join(",", arrayList2) + ") AND is_channel = 0", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                int intValue = queryFinalized.intValue(1);
                                int intValue2 = queryFinalized.intValue(2);
                                if (intValue2 <= 0 || intValue2 == Integer.MAX_VALUE || i4 == 0 || (i2 = intValue2 + i4) < i3) {
                                    ArrayList arrayList3 = (ArrayList) bm6Var.f(longValue);
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                        bm6Var.k(longValue, arrayList3);
                                    }
                                    arrayList3.add(Integer.valueOf(intValue));
                                } else {
                                    SparseArray sparseArray = (SparseArray) bm6Var2.f(longValue);
                                    if (sparseArray == null) {
                                        sparseArray = new SparseArray();
                                        bm6Var2.k(longValue, sparseArray);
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
                                pj7Var2.p(e, true);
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
                        int m = bm6Var.m();
                        for (int i17 = 0; i17 < m; i17++) {
                            pj7Var2.U0(i3, bm6Var.j(i17), (ArrayList) bm6Var.n(i17));
                        }
                        int m2 = bm6Var2.m();
                        while (r11 < m2) {
                            pj7Var2.C(bm6Var2.j(r11), (SparseArray) bm6Var2.n(r11));
                            r11++;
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

    public /* synthetic */ a80(k5 k5Var, TLObject tLObject, int i, long j, int i2, byte b) {
        this.a = b;
        this.b = k5Var;
        this.f = tLObject;
        this.c = i;
        this.d = j;
        this.e = i2;
    }

    public /* synthetic */ a80(tc6 tc6Var, int i, float[] fArr, int i2, long j) {
        this.a = (byte) 2;
        this.b = tc6Var;
        this.c = i;
        this.f = fArr;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ a80(iw6 iw6Var, ArrayList arrayList, int i, int i2, long j) {
        this.a = (byte) 3;
        this.b = iw6Var;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ a80(pj7 pj7Var, int i, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2) {
        this.a = (byte) 4;
        this.b = pj7Var;
        this.c = i;
        this.f = tL_forumTopic;
        this.d = j;
        this.e = i2;
    }
}
