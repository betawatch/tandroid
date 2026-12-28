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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ce2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ce2(int i, long j, long j2, a8 a8Var, a8 a8Var2) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = a8Var;
        this.f = a8Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0156, code lost:
    
        if (r2 == null) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0168  */
    /* JADX WARN: Type inference failed for: r2v22, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        char c;
        long j;
        int i3;
        int i4;
        int i5;
        boolean z;
        boolean z2;
        SQLiteCursor sQLiteCursor;
        SQLiteCursor sQLiteCursor2;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b = 5;
        byte b2 = 2;
        switch (this.a) {
            case 0:
                int i6 = this.d;
                long j2 = this.b;
                long j3 = this.c;
                a8 a8Var = (a8) this.e;
                a8 a8Var2 = (a8) this.f;
                if (gj7.w1(i6).t2(j2, j3, null)) {
                    a8Var.k(ki6.M0(2131743297, null), R.drawable.msg_unmute, null);
                    i = aje.r6;
                    a8Var2.setVisibility(8);
                } else {
                    a8Var.k(ki6.M0(2131747940, null), R.drawable.msg_mute, null);
                    int i7 = aje.k7;
                    a8Var2.setVisibility(0);
                    if (gj7.w1(i6).u2(j2, j3)) {
                        a8Var2.k(ki6.M0(2131744804, null), R.drawable.msg_tone_off, null);
                    } else {
                        a8Var2.k(ki6.M0(2131744802, null), R.drawable.msg_tone_on, null);
                    }
                    i = i7;
                }
                he2.c(a8Var, i);
                return;
            case 1:
                sy6 sy6Var = (sy6) this.e;
                long j4 = this.b;
                long j5 = this.c;
                we7 we7Var = (we7) this.f;
                int i8 = this.d;
                try {
                    oqb L0 = sy6Var.L0(j4, j5);
                    if (L0 != null) {
                        nm.h3(new be2(sy6Var, j4, j5, L0, we7Var, i8));
                    } else if (we7Var != null) {
                        nm.h3(new av6(we7Var, b2));
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 2:
                gj7 gj7Var = (gj7) this.e;
                long j6 = this.b;
                pad padVar = (pad) this.f;
                int i9 = this.d;
                long j7 = this.c;
                LongSparseIntArray longSparseIntArray = gj7Var.C0;
                xo6 xo6Var = gj7Var.h1;
                vub vubVar = (vub) xo6Var.f(j6);
                if (vubVar != null) {
                    i2 = 3;
                    c = 2;
                    padVar.full_chat.inviterId = vubVar.inviterId;
                } else {
                    i2 = 3;
                    c = 2;
                }
                xo6Var.k(j6, padVar.full_chat);
                long j8 = -j6;
                gj7Var.o4.O(j8);
                hic hicVar = padVar.full_chat.notify_settings;
                ly7 ly7Var = gj7Var.getNotificationsController().k0;
                ly7Var.getClass();
                if (hicVar == null) {
                    j = j8;
                } else {
                    is3 is3Var = Utilities.e;
                    p50 p50Var = new p50((Object) ly7Var, j8, 0L, (Object) hicVar, (byte) 12);
                    j = j8;
                    is3Var.b(p50Var);
                }
                for (int i10 = 0; i10 < padVar.full_chat.bot_info.size(); i10++) {
                    gj7Var.getMediaDataController().I1(j, padVar.full_chat.bot_info.get(i10));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j);
                if (padVar.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j, 1);
                        gj7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    gj7Var.getNotificationCenter().k(46, new Object[0]);
                }
                gj7Var.r.k(j6, padVar.full_chat.exported_invite);
                gj7Var.q1.remove(Long.valueOf(j6));
                gj7Var.u1.put(j6, System.currentTimeMillis());
                gj7Var.q4(padVar.users, false);
                gj7Var.j4(padVar.chats, false);
                if (padVar.full_chat.stickerset != null) {
                    gj7Var.getMediaDataController().b0(padVar.full_chat.stickerset);
                }
                if (padVar.full_chat.emojiset != null) {
                    gj7Var.getMediaDataController().b0(padVar.full_chat.emojiset);
                }
                yv7 notificationCenter = gj7Var.getNotificationCenter();
                vub vubVar2 = padVar.full_chat;
                Integer valueOf = Integer.valueOf(i9);
                Object[] objArr = new Object[4];
                objArr[0] = vubVar2;
                objArr[1] = valueOf;
                objArr[c] = Boolean.FALSE;
                objArr[i2] = Boolean.TRUE;
                notificationCenter.k(33, objArr);
                yxb yxbVar = (yxb) gj7Var.W.f(j);
                if (yxbVar == null) {
                    return;
                }
                vub vubVar3 = padVar.full_chat;
                if ((vubVar3.flags & 2048) != 0) {
                    int i11 = yxbVar.folder_id;
                    int i12 = vubVar3.folder_id;
                    if (i11 != i12) {
                        yxbVar.folder_id = i12;
                        gj7Var.o5(null);
                        i3 = i2;
                        gj7Var.getNotificationCenter().k(i3, new Object[0]);
                        i4 = yxbVar.ttl_period;
                        i5 = padVar.full_chat.ttl_period;
                        if (i4 != i5) {
                            yxbVar.ttl_period = i5;
                            gj7Var.getNotificationCenter().k(i3, new Object[0]);
                        }
                        z = yxbVar.view_forum_as_messages;
                        z2 = padVar.full_chat.view_forum_as_messages;
                        if (z == z2) {
                            yxbVar.view_forum_as_messages = z2;
                            xl7 messagesStorage = gj7Var.getMessagesStorage();
                            messagesStorage.a.b(new rk7(messagesStorage, j7, padVar.full_chat.view_forum_as_messages, (byte) 1));
                            return;
                        }
                        return;
                    }
                }
                i3 = i2;
                i4 = yxbVar.ttl_period;
                i5 = padVar.full_chat.ttl_period;
                if (i4 != i5) {
                }
                z = yxbVar.view_forum_as_messages;
                z2 = padVar.full_chat.view_forum_as_messages;
                if (z == z2) {
                }
            case 3:
                xl7 xl7Var = (xl7) this.e;
                long j9 = this.b;
                ?? r2 = this.d;
                long j10 = this.c;
                wze wzeVar = (wze) this.f;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        sQLiteCursor2 = xl7Var.b.queryFinalized("SELECT chunk, route, cut_from, cut_to, audio_end, text, words FROM video_captions WHERE uid = ? AND mid = ? AND doc = ?", Long.valueOf(j9), Integer.valueOf((int) r2), Long.valueOf(j10));
                        while (sQLiteCursor2.next()) {
                            try {
                                tfb tfbVar = new tfb();
                                tfbVar.a = sQLiteCursor2.intValue(0);
                                tfbVar.b = sQLiteCursor2.stringValue(1);
                                tfbVar.c = sQLiteCursor2.longValue(2);
                                tfbVar.d = sQLiteCursor2.longValue(3);
                                tfbVar.e = sQLiteCursor2.longValue(4);
                                tfbVar.f = sQLiteCursor2.isNull(5) ? null : sQLiteCursor2.stringValue(5);
                                byte[] byteArrayValue = sQLiteCursor2.isNull(6) ? null : sQLiteCursor2.byteArrayValue(6);
                                if (byteArrayValue != null) {
                                    IntBuffer asIntBuffer = ByteBuffer.wrap(byteArrayValue).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
                                    int[] iArr = new int[asIntBuffer.remaining()];
                                    tfbVar.g = iArr;
                                    asIntBuffer.get(iArr);
                                }
                                arrayList.add(tfbVar);
                            } catch (Exception e2) {
                                e = e2;
                                xl7Var.p(e, true);
                                break;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor = r2;
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    sQLiteCursor2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteCursor = null;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                sQLiteCursor2.dispose();
                nm.h3(new yj7(wzeVar, arrayList, b));
                return;
            case 4:
                ((xl7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
            default:
                xl7 xl7Var2 = (xl7) this.e;
                long j11 = this.b;
                int i13 = this.d;
                tfb tfbVar2 = (tfb) this.f;
                long j12 = this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = xl7Var2.b.executeFast("REPLACE INTO video_captions VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        try {
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindLong(1, j11);
                            sQLitePreparedStatement2.bindInteger(2, i13);
                            sQLitePreparedStatement2.bindInteger(3, tfbVar2.a);
                            sQLitePreparedStatement2.bindLong(4, j12);
                            sQLitePreparedStatement2.bindString(5, tfbVar2.b);
                            sQLitePreparedStatement2.bindLong(6, tfbVar2.c);
                            sQLitePreparedStatement2.bindLong(7, tfbVar2.d);
                            sQLitePreparedStatement2.bindLong(8, tfbVar2.e);
                            String str = tfbVar2.f;
                            if (str != null) {
                                sQLitePreparedStatement2.bindString(9, str);
                            } else {
                                sQLitePreparedStatement2.bindNull(9);
                            }
                            int[] iArr2 = tfbVar2.g;
                            if (iArr2 == null || iArr2.length <= 0) {
                                sQLitePreparedStatement2.bindNull(10);
                            } else {
                                ByteBuffer order = ByteBuffer.allocateDirect(iArr2.length << 2).order(ByteOrder.LITTLE_ENDIAN);
                                order.asIntBuffer().put(tfbVar2.g);
                                sQLitePreparedStatement2.bindByteBuffer(10, order);
                            }
                            sQLitePreparedStatement2.step();
                        } catch (Exception e4) {
                            e = e4;
                            xl7Var2.p(e, true);
                            if (sQLitePreparedStatement2 == null) {
                                return;
                            }
                            sQLitePreparedStatement2.dispose();
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (0 != 0) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement2 = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement = null;
                    if (0 != 0) {
                    }
                    throw th;
                }
                sQLitePreparedStatement2.dispose();
                return;
        }
    }

    public /* synthetic */ ce2(ph0 ph0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = ph0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public /* synthetic */ ce2(gj7 gj7Var, long j, pad padVar, int i, long j2) {
        this.a = (byte) 2;
        this.e = gj7Var;
        this.b = j;
        this.f = padVar;
        this.d = i;
        this.c = j2;
    }

    public /* synthetic */ ce2(xl7 xl7Var, long j, int i, long j2, wze wzeVar) {
        this.a = (byte) 3;
        this.e = xl7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = wzeVar;
    }

    public /* synthetic */ ce2(xl7 xl7Var, long j, int i, tfb tfbVar, long j2) {
        this.a = (byte) 5;
        this.e = xl7Var;
        this.b = j;
        this.d = i;
        this.f = tfbVar;
        this.c = j2;
    }
}
