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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class de2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ de2(int i, long j, long j2, a8 a8Var, a8 a8Var2) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = a8Var;
        this.f = a8Var2;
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
        byte b = 4;
        switch (this.a) {
            case 0:
                int i2 = this.d;
                long j3 = this.b;
                long j4 = this.c;
                a8 a8Var = (a8) this.e;
                a8 a8Var2 = (a8) this.f;
                if (mk7.w1(i2).t2(j3, j4, null)) {
                    a8Var.k(fj6.M0(2131743263, null), R.drawable.msg_unmute, null);
                    i = yle.r6;
                    a8Var2.setVisibility(8);
                } else {
                    a8Var.k(fj6.M0(2131747907, null), R.drawable.msg_mute, null);
                    int i3 = yle.k7;
                    a8Var2.setVisibility(0);
                    if (mk7.w1(i2).u2(j3, j4)) {
                        a8Var2.k(fj6.M0(2131744771, null), R.drawable.msg_tone_off, null);
                    } else {
                        a8Var2.k(fj6.M0(2131744769, null), R.drawable.msg_tone_on, null);
                    }
                    i = i3;
                }
                ie2.c(a8Var, i);
                return;
            case 1:
                zz6 zz6Var = (zz6) this.e;
                long j5 = this.b;
                long j6 = this.c;
                dg7 dg7Var = (dg7) this.f;
                int i4 = this.d;
                try {
                    wsb L0 = zz6Var.L0(j5, j6);
                    if (L0 != null) {
                        nm.h3(new ce2(zz6Var, j5, j6, L0, dg7Var, i4));
                    } else if (dg7Var != null) {
                        nm.h3(new yv6(dg7Var, b));
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 2:
                mk7 mk7Var = (mk7) this.e;
                long j7 = this.b;
                jdd jddVar = (jdd) this.f;
                int i5 = this.d;
                long j8 = this.c;
                LongSparseIntArray longSparseIntArray = mk7Var.C0;
                sp6 sp6Var = mk7Var.h1;
                dxb dxbVar = (dxb) sp6Var.f(j7);
                if (dxbVar != null) {
                    c = 2;
                    j = j8;
                    jddVar.full_chat.inviterId = dxbVar.inviterId;
                } else {
                    c = 2;
                    j = j8;
                }
                sp6Var.k(j7, jddVar.full_chat);
                long j9 = -j7;
                mk7Var.o4.X(j9);
                zkc zkcVar = jddVar.full_chat.notify_settings;
                rz7 rz7Var = mk7Var.getNotificationsController().k0;
                rz7Var.getClass();
                if (zkcVar == null) {
                    j2 = j9;
                } else {
                    js3 js3Var = Utilities.e;
                    p50 p50Var = new p50((Object) rz7Var, j9, 0L, (Object) zkcVar, (byte) 12);
                    j2 = j9;
                    js3Var.b(p50Var);
                }
                for (int i6 = 0; i6 < jddVar.full_chat.bot_info.size(); i6++) {
                    mk7Var.getMediaDataController().I1(j2, jddVar.full_chat.bot_info.get(i6));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j2);
                if (jddVar.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j2, 1);
                        mk7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    mk7Var.getNotificationCenter().k(46, new Object[0]);
                }
                mk7Var.r.k(j7, jddVar.full_chat.exported_invite);
                mk7Var.q1.remove(Long.valueOf(j7));
                mk7Var.u1.put(j7, System.currentTimeMillis());
                mk7Var.o4(jddVar.users, false);
                mk7Var.h4(jddVar.chats, false);
                if (jddVar.full_chat.stickerset != null) {
                    mk7Var.getMediaDataController().b0(jddVar.full_chat.stickerset);
                }
                if (jddVar.full_chat.emojiset != null) {
                    mk7Var.getMediaDataController().b0(jddVar.full_chat.emojiset);
                }
                ex7 notificationCenter = mk7Var.getNotificationCenter();
                dxb dxbVar2 = jddVar.full_chat;
                Integer valueOf = Integer.valueOf(i5);
                Object[] objArr = new Object[4];
                objArr[0] = dxbVar2;
                objArr[1] = valueOf;
                objArr[c] = Boolean.FALSE;
                objArr[3] = Boolean.TRUE;
                notificationCenter.k(33, objArr);
                g0c g0cVar = (g0c) mk7Var.W.f(j2);
                if (g0cVar != null) {
                    dxb dxbVar3 = jddVar.full_chat;
                    if ((dxbVar3.flags & 2048) != 0) {
                        int i7 = g0cVar.folder_id;
                        int i8 = dxbVar3.folder_id;
                        if (i7 != i8) {
                            g0cVar.folder_id = i8;
                            mk7Var.m5(null);
                            mk7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    }
                    int i9 = g0cVar.ttl_period;
                    int i10 = jddVar.full_chat.ttl_period;
                    if (i9 != i10) {
                        g0cVar.ttl_period = i10;
                        mk7Var.getNotificationCenter().k(3, new Object[0]);
                    }
                    boolean z = g0cVar.view_forum_as_messages;
                    boolean z2 = jddVar.full_chat.view_forum_as_messages;
                    if (z != z2) {
                        g0cVar.view_forum_as_messages = z2;
                        cn7 messagesStorage = mk7Var.getMessagesStorage();
                        messagesStorage.a.b(new xl7(messagesStorage, j, jddVar.full_chat.view_forum_as_messages, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                cn7 cn7Var = (cn7) this.e;
                long j10 = this.b;
                int i11 = this.d;
                nhb nhbVar = (nhb) this.f;
                long j11 = this.c;
                try {
                    SQLitePreparedStatement executeFast = cn7Var.b.executeFast("REPLACE INTO video_captions VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    try {
                        executeFast.requery();
                        executeFast.bindLong(1, j10);
                        executeFast.bindInteger(2, i11);
                        executeFast.bindInteger(3, nhbVar.a);
                        executeFast.bindInteger(4, nhbVar.h ? 1 : 0);
                        String str = nhbVar.i;
                        executeFast.bindString(5, str != null ? str : "");
                        executeFast.bindLong(6, j11);
                        executeFast.bindString(7, nhbVar.b);
                        executeFast.bindLong(8, nhbVar.c);
                        executeFast.bindLong(9, nhbVar.d);
                        executeFast.bindLong(10, nhbVar.e);
                        String str2 = nhbVar.f;
                        if (str2 != null) {
                            executeFast.bindString(11, str2);
                        } else {
                            executeFast.bindNull(11);
                        }
                        int[] iArr = nhbVar.g;
                        if (iArr == null || iArr.length <= 0) {
                            executeFast.bindNull(12);
                        } else {
                            ByteBuffer order = ByteBuffer.allocateDirect(iArr.length << 2).order(ByteOrder.LITTLE_ENDIAN);
                            order.asIntBuffer().put(nhbVar.g);
                            executeFast.bindByteBuffer(12, order);
                        }
                        executeFast.step();
                        executeFast.dispose();
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        sQLitePreparedStatement = executeFast;
                        try {
                            cn7Var.p(e, true);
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
                cn7 cn7Var2 = (cn7) this.e;
                long j12 = this.b;
                int i12 = this.d;
                long j13 = this.c;
                i3f i3fVar = (i3f) this.f;
                ArrayList arrayList = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = cn7Var2.b.queryFinalized("SELECT chunk, route, cut_from, cut_to, audio_end, text, words, original, lang FROM video_captions WHERE uid = ? AND mid = ? AND doc = ?", Long.valueOf(j12), Integer.valueOf(i12), Long.valueOf(j13));
                    while (queryFinalized.next()) {
                        try {
                            nhb nhbVar2 = new nhb();
                            nhbVar2.a = queryFinalized.intValue(0);
                            nhbVar2.b = queryFinalized.stringValue(1);
                            nhbVar2.c = queryFinalized.longValue(2);
                            nhbVar2.d = queryFinalized.longValue(3);
                            nhbVar2.e = queryFinalized.longValue(4);
                            nhbVar2.f = queryFinalized.isNull(5) ? null : queryFinalized.stringValue(5);
                            byte[] byteArrayValue = queryFinalized.isNull(6) ? null : queryFinalized.byteArrayValue(6);
                            if (byteArrayValue != null) {
                                IntBuffer asIntBuffer = ByteBuffer.wrap(byteArrayValue).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
                                int[] iArr2 = new int[asIntBuffer.remaining()];
                                nhbVar2.g = iArr2;
                                asIntBuffer.get(iArr2);
                            }
                            nhbVar2.h = queryFinalized.intValue(7) != 0;
                            nhbVar2.i = queryFinalized.isNull(8) ? "" : queryFinalized.stringValue(8);
                            arrayList.add(nhbVar2);
                        } catch (Exception e4) {
                            e = e4;
                            sQLiteCursor = queryFinalized;
                            try {
                                cn7Var2.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                nm.h3(new fk7(i3fVar, arrayList, (byte) 8));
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
                nm.h3(new fk7(i3fVar, arrayList, (byte) 8));
                return;
            default:
                ((cn7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
        }
    }

    public /* synthetic */ de2(ph0 ph0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = ph0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public /* synthetic */ de2(mk7 mk7Var, long j, jdd jddVar, int i, long j2) {
        this.a = (byte) 2;
        this.e = mk7Var;
        this.b = j;
        this.f = jddVar;
        this.d = i;
        this.c = j2;
    }

    public /* synthetic */ de2(cn7 cn7Var, long j, int i, long j2, i3f i3fVar) {
        this.a = (byte) 4;
        this.e = cn7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = i3fVar;
    }

    public /* synthetic */ de2(cn7 cn7Var, long j, int i, nhb nhbVar, long j2) {
        this.a = (byte) 3;
        this.e = cn7Var;
        this.b = j;
        this.d = i;
        this.f = nhbVar;
        this.c = j2;
    }
}
