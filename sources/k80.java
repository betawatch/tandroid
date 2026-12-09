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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k80 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k80(int i, int i2, long j, ml7 ml7Var, ArrayList arrayList) {
        this.a = (byte) 5;
        this.b = ml7Var;
        this.d = j;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x022a, code lost:
    
        if (r13 != null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x013a, code lost:
    
        r13.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0138, code lost:
    
        if (r7 == 16) goto L59;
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
        xo3 k0;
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
                xi7.s1(((k5) obj2).a).j4((TLRPC.User) obj, true, false);
                xi7 s1 = xi7.s1(i4);
                long j2 = this.d;
                int i6 = this.e;
                s1.r3(j2, i6, i6, 0, false, 0L, 0, true, 0);
                xi7.s1(i4).B3(j2, 0L);
                return;
            case 1:
                int i7 = AutoMessageHeardReceiver.a;
                xi7.s1(((k5) obj2).a).b4((TLRPC.Chat) obj, true);
                xi7 s12 = xi7.s1(i4);
                long j3 = this.d;
                int i8 = this.e;
                s12.r3(j3, i8, i8, 0, false, 0L, 0, true, 0);
                xi7.s1(i4).B3(j3, 0L);
                return;
            case 2:
                me6 me6Var = (me6) obj2;
                float[] fArr = (float[]) obj;
                ByteArrayOutputStream byteArrayOutputStream = me6Var.q;
                boolean z = false;
                me6Var.u = false;
                if (i4 != me6Var.r || me6Var.d == null || fArr == null) {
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
                me6Var.s = i9;
                if (i9 < 0) {
                    me6Var.p.reset();
                    byteArrayOutputStream.reset();
                }
                vp3 l = DictationLid.l(DictationLid.h(i3), fArr);
                xo3 xo3Var = (xo3) me6Var.d.d;
                StringBuilder sb = new StringBuilder("Dictation: live captions ");
                int i10 = me6Var.a;
                lu2.v(sb, i10, ": tinylid ", i3, " ms speech in ");
                sb.append(j);
                sb.append(" ms: ");
                sb.append(l);
                sb.append(" (");
                sb.append(xo3Var);
                sb.append(")");
                mf4.b(sb.toString());
                if (l != null) {
                    String str = l.a;
                    if (!l.c || (k0 = DictationAsr.k0(str, xo3Var, false)) == null) {
                        return;
                    }
                    vo3 vo3Var = (vo3) k0.b;
                    int max = Math.max(0, i3 - me6Var.o);
                    me6Var.o = Math.max(me6Var.o, i3);
                    if (vo3Var == ((vo3) xo3Var.b) && ((String) k0.c).equals((String) xo3Var.c)) {
                        me6Var.v = true;
                        if (!str.equals(me6Var.k)) {
                            me6Var.l = 0;
                        }
                        me6Var.k = str;
                        me6Var.l = Math.min(30000, me6Var.l + max);
                        me6Var.m = null;
                        me6Var.n = 0;
                        return;
                    }
                    if (!me6Var.v || l.b >= 0.8f) {
                        if (!str.equals(me6Var.m)) {
                            me6Var.m = str;
                            me6Var.n = 0;
                        }
                        int min = Math.min(30000, me6Var.n + max);
                        me6Var.n = min;
                        if (min < me6Var.l / 4) {
                            StringBuilder m = op9.m(i10, "Dictation: live captions ", ": staying in ");
                            m.append(me6Var.k);
                            m.append(" (");
                            m.append(me6Var.l);
                            m.append(" ms), ");
                            m.append(me6Var.m);
                            m.append(" has ");
                            m.append(me6Var.n);
                            m.append(" ms");
                            mf4.b(m.toString());
                            return;
                        }
                        if (!DictationAsr.F(vo3Var)) {
                            bm.f3(new l66(k0, (byte) 5));
                            return;
                        }
                        bp3 c = bp3.c(k0, me6Var);
                        if (c != null) {
                            me6Var.v = true;
                            me6Var.k = str;
                            me6Var.l = me6Var.n;
                            me6Var.m = null;
                            me6Var.n = 0;
                            StringBuilder m2 = op9.m(i10, "Dictation: live captions ", ": replaying ");
                            m2.append(byteArrayOutputStream.size() / 32);
                            m2.append(" ms in ");
                            m2.append(k0);
                            mf4.b(m2.toString());
                            bp3 bp3Var = me6Var.d;
                            long j4 = bp3Var.c;
                            if (j4 != 0) {
                                DictationAsr.nativeSessionFree(j4);
                                bp3Var.c = 0L;
                                DictationAsr.d0((vo3) bp3Var.e);
                            }
                            me6Var.d = c;
                            me6Var.h = 0;
                            me6Var.g = 0;
                            int i11 = me6Var.w;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            bp3 bp3Var2 = me6Var.d;
                            int length = byteArray.length;
                            long j5 = bp3Var2.c;
                            if (j5 != 0) {
                                nativeSessionPush = DictationAsr.nativeSessionPush(j5, byteArray, 0, length);
                                bp3Var2.b(nativeSessionPush);
                            }
                            if (me6Var.w != i11 || me6Var.j.isEmpty()) {
                                return;
                            }
                            me6Var.j = "";
                            bm.f3(new s71((Object) me6Var, me6Var.f, (Object) "", z, (byte) 2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                dy6 dy6Var = (dy6) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    if (arrayList == null) {
                        SQLitePreparedStatement executeFast2 = dy6Var.getMessagesStorage().b.executeFast("UPDATE stickers_v2 SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i3);
                        executeFast2.step();
                        executeFast2.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast3 = dy6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_v2 VALUES(?, ?, ?, ?)");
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
                    mf4.g(e, true);
                    return;
                }
            case 4:
                ml7 ml7Var = (ml7) obj2;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj;
                int i14 = this.c;
                int i15 = i14 & 16;
                long j6 = this.d;
                if (i15 != 0) {
                    try {
                        executeFast = ml7Var.b.executeFast("UPDATE topics SET total_messages_count = ? WHERE did = ? AND topic_id = ?");
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        try {
                            ml7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            ml7Var.b.commitTransaction();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            ml7Var.b.commitTransaction();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        ml7Var.b.commitTransaction();
                        throw th;
                    }
                    try {
                        executeFast.requery();
                        executeFast.bindInteger(1, tL_forumTopic2.totalMessagesCount);
                        executeFast.bindLong(2, j6);
                        executeFast.bindLong(3, ml7Var.u0(4, j6) ? gi3.n(tL_forumTopic2.from_id) : tL_forumTopic2.id);
                        executeFast.step();
                        executeFast.dispose();
                        break;
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = executeFast;
                        ml7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        ml7Var.b.commitTransaction();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = executeFast;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        ml7Var.b.commitTransaction();
                        throw th;
                    }
                } else {
                    executeFast = null;
                }
                SQLiteDatabase sQLiteDatabase = ml7Var.b;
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
                        SQLitePreparedStatement executeFast4 = ml7Var.b.executeFast("UPDATE topics SET data = ?, pinned = ?, hidden = ?, edit_date = ? WHERE did = ? AND topic_id = ?");
                        try {
                            ml7Var.b.beginTransaction();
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
                            bm.f3(new sd7((Object) ml7Var, j6, (Object) tL_forumTopic2, i14, (byte) 10));
                            executeFast = executeFast4;
                            break;
                        } catch (Exception e4) {
                            e = e4;
                            sQLitePreparedStatement = executeFast4;
                            sQLiteCursor = null;
                            ml7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            ml7Var.b.commitTransaction();
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            sQLitePreparedStatement = executeFast4;
                            sQLiteCursor = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            ml7Var.b.commitTransaction();
                            throw th;
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = executeFast;
                    ml7Var.p(e, true);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    ml7Var.b.commitTransaction();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    ml7Var.b.commitTransaction();
                    throw th;
                }
                break;
            default:
                ml7 ml7Var2 = (ml7) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                try {
                    if (j != 0) {
                        ml7Var2.U0(i3, j, arrayList2);
                        return;
                    }
                    try {
                        wn6 wn6Var = new wn6();
                        wn6 wn6Var2 = new wn6();
                        SQLiteDatabase sQLiteDatabase2 = ml7Var2.b;
                        Locale locale2 = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT uid, mid, ttl FROM messages_v2 WHERE mid IN (" + TextUtils.join(",", arrayList2) + ") AND is_channel = 0", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                int intValue = queryFinalized.intValue(1);
                                int intValue2 = queryFinalized.intValue(2);
                                if (intValue2 <= 0 || intValue2 == Integer.MAX_VALUE || i4 == 0 || (i2 = intValue2 + i4) < i3) {
                                    ArrayList arrayList3 = (ArrayList) wn6Var.f(longValue);
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                        wn6Var.k(longValue, arrayList3);
                                    }
                                    arrayList3.add(Integer.valueOf(intValue));
                                } else {
                                    SparseArray sparseArray = (SparseArray) wn6Var2.f(longValue);
                                    if (sparseArray == null) {
                                        sparseArray = new SparseArray();
                                        wn6Var2.k(longValue, sparseArray);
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
                                ml7Var2.p(e, true);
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
                        int m3 = wn6Var.m();
                        for (int i17 = 0; i17 < m3; i17++) {
                            ml7Var2.U0(i3, wn6Var.j(i17), (ArrayList) wn6Var.n(i17));
                        }
                        int m4 = wn6Var2.m();
                        while (r11 < m4) {
                            ml7Var2.C(wn6Var2.j(r11), (SparseArray) wn6Var2.n(r11));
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

    public /* synthetic */ k80(k5 k5Var, TLObject tLObject, int i, long j, int i2, byte b) {
        this.a = b;
        this.b = k5Var;
        this.f = tLObject;
        this.c = i;
        this.d = j;
        this.e = i2;
    }

    public /* synthetic */ k80(me6 me6Var, int i, float[] fArr, int i2, long j) {
        this.a = (byte) 2;
        this.b = me6Var;
        this.c = i;
        this.f = fArr;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ k80(dy6 dy6Var, ArrayList arrayList, int i, int i2, long j) {
        this.a = (byte) 3;
        this.b = dy6Var;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ k80(ml7 ml7Var, int i, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2) {
        this.a = (byte) 4;
        this.b = ml7Var;
        this.c = i;
        this.f = tL_forumTopic;
        this.d = j;
        this.e = i2;
    }
}
