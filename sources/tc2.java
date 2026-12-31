// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class tc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tc2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = c8Var;
        this.f = c8Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01aa  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        char c;
        long j;
        long j2;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteCursor sQLiteCursor;
        byte b = 1;
        switch (this.a) {
            case 0:
                int i2 = this.d;
                long j3 = this.b;
                long j4 = this.c;
                c8 c8Var = (c8) this.e;
                c8 c8Var2 = (c8) this.f;
                if (gg7.w1(i2).t2(j3, j4, null)) {
                    c8Var.k(rf6.M0(2131743261, null), R.drawable.msg_unmute, null);
                    i = ave.r6;
                    c8Var2.setVisibility(8);
                } else {
                    c8Var.k(rf6.M0(2131747907, null), R.drawable.msg_mute, null);
                    int i3 = ave.k7;
                    c8Var2.setVisibility(0);
                    if (gg7.w1(i2).u2(j3, j4)) {
                        c8Var2.k(rf6.M0(2131744769, null), R.drawable.msg_tone_off, null);
                    } else {
                        c8Var2.k(rf6.M0(2131744767, null), R.drawable.msg_tone_on, null);
                    }
                    i = i3;
                }
                yc2.c(c8Var, i);
                return;
            case 1:
                cw6 cw6Var = (cw6) this.e;
                long j5 = this.b;
                long j6 = this.c;
                dc7 dc7Var = (dc7) this.f;
                int i4 = this.d;
                try {
                    qlb L0 = cw6Var.L0(j5, j6);
                    if (L0 != null) {
                        pm.h3(new sc2(cw6Var, j5, j6, L0, dc7Var, i4));
                    } else if (dc7Var != null) {
                        pm.h3(new pt6(dc7Var, b));
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 2:
                gg7 gg7Var = (gg7) this.e;
                long j7 = this.b;
                qld qldVar = (qld) this.f;
                int i5 = this.d;
                long j8 = this.c;
                LongSparseIntArray longSparseIntArray = gg7Var.C0;
                bm6 bm6Var = gg7Var.h1;
                lqb lqbVar = (lqb) bm6Var.f(j7);
                if (lqbVar != null) {
                    c = 2;
                    j = j8;
                    qldVar.full_chat.inviterId = lqbVar.inviterId;
                } else {
                    c = 2;
                    j = j8;
                }
                bm6Var.k(j7, qldVar.full_chat);
                long j9 = -j7;
                gg7Var.o4.X(j9);
                knc kncVar = qldVar.full_chat.notify_settings;
                jv7 jv7Var = gg7Var.getNotificationsController().k0;
                jv7Var.getClass();
                if (kncVar == null) {
                    j2 = j9;
                } else {
                    tq3 tq3Var = Utilities.e;
                    k50 k50Var = new k50((Object) jv7Var, j9, 0L, (Object) kncVar, (byte) 12);
                    j2 = j9;
                    tq3Var.b(k50Var);
                }
                for (int i6 = 0; i6 < qldVar.full_chat.bot_info.size(); i6++) {
                    gg7Var.getMediaDataController().I1(j2, qldVar.full_chat.bot_info.get(i6));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j2);
                if (qldVar.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j2, 1);
                        gg7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    gg7Var.getNotificationCenter().k(46, new Object[0]);
                }
                gg7Var.r.k(j7, qldVar.full_chat.exported_invite);
                gg7Var.q1.remove(Long.valueOf(j7));
                gg7Var.u1.put(j7, System.currentTimeMillis());
                gg7Var.o4(qldVar.users, false);
                gg7Var.h4(qldVar.chats, false);
                if (qldVar.full_chat.stickerset != null) {
                    gg7Var.getMediaDataController().b0(qldVar.full_chat.stickerset);
                }
                if (qldVar.full_chat.emojiset != null) {
                    gg7Var.getMediaDataController().b0(qldVar.full_chat.emojiset);
                }
                ws7 notificationCenter = gg7Var.getNotificationCenter();
                lqb lqbVar2 = qldVar.full_chat;
                Integer valueOf = Integer.valueOf(i5);
                Object[] objArr = new Object[4];
                objArr[0] = lqbVar2;
                objArr[1] = valueOf;
                objArr[c] = Boolean.FALSE;
                objArr[3] = Boolean.TRUE;
                notificationCenter.k(33, objArr);
                qub qubVar = (qub) gg7Var.W.f(j2);
                if (qubVar != null) {
                    lqb lqbVar3 = qldVar.full_chat;
                    if ((lqbVar3.flags & 2048) != 0) {
                        int i7 = qubVar.folder_id;
                        int i8 = lqbVar3.folder_id;
                        if (i7 != i8) {
                            qubVar.folder_id = i8;
                            gg7Var.m5(null);
                            gg7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    }
                    int i9 = qubVar.ttl_period;
                    int i10 = qldVar.full_chat.ttl_period;
                    if (i9 != i10) {
                        qubVar.ttl_period = i10;
                        gg7Var.getNotificationCenter().k(3, new Object[0]);
                    }
                    boolean z = qubVar.view_forum_as_messages;
                    boolean z2 = qldVar.full_chat.view_forum_as_messages;
                    if (z != z2) {
                        qubVar.view_forum_as_messages = z2;
                        wi7 messagesStorage = gg7Var.getMessagesStorage();
                        messagesStorage.a.b(new sh7(messagesStorage, j, qldVar.full_chat.view_forum_as_messages, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                wi7 wi7Var = (wi7) this.e;
                long j10 = this.b;
                int i11 = this.d;
                jab jabVar = (jab) this.f;
                long j11 = this.c;
                try {
                    SQLitePreparedStatement executeFast = wi7Var.b.executeFast("REPLACE INTO video_captions VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    try {
                        executeFast.requery();
                        executeFast.bindLong(1, j10);
                        executeFast.bindInteger(2, i11);
                        executeFast.bindInteger(3, jabVar.a);
                        executeFast.bindInteger(4, jabVar.h ? 1 : 0);
                        String str = jabVar.i;
                        executeFast.bindString(5, str != null ? str : "");
                        executeFast.bindLong(6, j11);
                        executeFast.bindString(7, jabVar.b);
                        executeFast.bindLong(8, jabVar.c);
                        executeFast.bindLong(9, jabVar.d);
                        executeFast.bindLong(10, jabVar.e);
                        String str2 = jabVar.f;
                        if (str2 != null) {
                            executeFast.bindString(11, str2);
                        } else {
                            executeFast.bindNull(11);
                        }
                        int[] iArr = jabVar.g;
                        if (iArr == null || iArr.length <= 0) {
                            executeFast.bindNull(12);
                        } else {
                            ByteBuffer order = ByteBuffer.allocateDirect(iArr.length << 2).order(ByteOrder.LITTLE_ENDIAN);
                            order.asIntBuffer().put(jabVar.g);
                            executeFast.bindByteBuffer(12, order);
                        }
                        executeFast.step();
                        executeFast.dispose();
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        sQLitePreparedStatement = executeFast;
                        try {
                            wi7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement = executeFast;
                        if (sQLitePreparedStatement != null) {
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    sQLitePreparedStatement = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLitePreparedStatement = null;
                }
                break;
            case 4:
                wi7 wi7Var2 = (wi7) this.e;
                long j12 = this.b;
                int i12 = this.d;
                long j13 = this.c;
                qbf qbfVar = (qbf) this.f;
                ArrayList arrayList = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = wi7Var2.b.queryFinalized("SELECT chunk, route, cut_from, cut_to, audio_end, text, words, original, lang FROM video_captions WHERE uid = ? AND mid = ? AND doc = ?", Long.valueOf(j12), Integer.valueOf(i12), Long.valueOf(j13));
                    while (queryFinalized.next()) {
                        try {
                            jab jabVar2 = new jab();
                            jabVar2.a = queryFinalized.intValue(0);
                            jabVar2.b = queryFinalized.stringValue(1);
                            jabVar2.c = queryFinalized.longValue(2);
                            jabVar2.d = queryFinalized.longValue(3);
                            jabVar2.e = queryFinalized.longValue(4);
                            jabVar2.f = queryFinalized.isNull(5) ? null : queryFinalized.stringValue(5);
                            byte[] byteArrayValue = queryFinalized.isNull(6) ? null : queryFinalized.byteArrayValue(6);
                            if (byteArrayValue != null) {
                                IntBuffer asIntBuffer = ByteBuffer.wrap(byteArrayValue).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
                                int[] iArr2 = new int[asIntBuffer.remaining()];
                                jabVar2.g = iArr2;
                                asIntBuffer.get(iArr2);
                            }
                            jabVar2.h = queryFinalized.intValue(7) != 0;
                            jabVar2.i = queryFinalized.isNull(8) ? "" : queryFinalized.stringValue(8);
                            arrayList.add(jabVar2);
                        } catch (Exception e4) {
                            e = e4;
                            sQLiteCursor = queryFinalized;
                            try {
                                wi7Var2.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                pm.h3(new zf7(qbfVar, arrayList, (byte) 8));
                                return;
                            } catch (Throwable th4) {
                                th = th4;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            sQLiteCursor = queryFinalized;
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e5) {
                    e = e5;
                    sQLiteCursor = null;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = null;
                }
                pm.h3(new zf7(qbfVar, arrayList, (byte) 8));
                return;
            default:
                ((wi7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
        }
    }

    public /* synthetic */ tc2(jh0 jh0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = jh0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public /* synthetic */ tc2(gg7 gg7Var, long j, qld qldVar, int i, long j2) {
        this.a = (byte) 2;
        this.e = gg7Var;
        this.b = j;
        this.f = qldVar;
        this.d = i;
        this.c = j2;
    }

    public /* synthetic */ tc2(wi7 wi7Var, long j, int i, long j2, qbf qbfVar) {
        this.a = (byte) 4;
        this.e = wi7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = qbfVar;
    }

    public /* synthetic */ tc2(wi7 wi7Var, long j, int i, jab jabVar, long j2) {
        this.a = (byte) 3;
        this.e = wi7Var;
        this.b = j;
        this.d = i;
        this.f = jabVar;
        this.c = j2;
    }
}
