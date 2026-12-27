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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class kg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kg2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = c8Var;
        this.f = c8Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0156, code lost:
    
        if (r2 == null) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0169  */
    /* JADX WARN: Type inference failed for: r2v21, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        char c;
        int i2;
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
        byte b = 0;
        switch (this.a) {
            case 0:
                int i6 = this.d;
                long j2 = this.b;
                long j3 = this.c;
                c8 c8Var = (c8) this.e;
                c8 c8Var2 = (c8) this.f;
                if (kq7.w1(i6).t2(j2, j3, null)) {
                    c8Var.k(qo6.M0(2131743297, null), R.drawable.msg_unmute, null);
                    i = ord.r6;
                    c8Var2.setVisibility(8);
                } else {
                    c8Var.k(qo6.M0(2131747940, null), R.drawable.msg_mute, null);
                    int i7 = ord.k7;
                    c8Var2.setVisibility(0);
                    if (kq7.w1(i6).u2(j2, j3)) {
                        c8Var2.k(qo6.M0(2131744804, null), R.drawable.msg_tone_off, null);
                    } else {
                        c8Var2.k(qo6.M0(2131744802, null), R.drawable.msg_tone_on, null);
                    }
                    i = i7;
                }
                pg2.c(c8Var, i);
                return;
            case 1:
                q57 q57Var = (q57) this.e;
                long j4 = this.b;
                long j5 = this.c;
                mm7 mm7Var = (mm7) this.f;
                int i8 = this.d;
                try {
                    TL_bots.BotInfo L0 = q57Var.L0(j4, j5);
                    if (L0 != null) {
                        an.h3(new jg2(q57Var, j4, j5, L0, mm7Var, i8));
                    } else if (mm7Var != null) {
                        an.h3(new c57(mm7Var, b));
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 2:
                kq7 kq7Var = (kq7) this.e;
                long j6 = this.b;
                blc blcVar = (blc) this.f;
                int i9 = this.d;
                long j7 = this.c;
                LongSparseIntArray longSparseIntArray = kq7Var.C0;
                fv6 fv6Var = kq7Var.h1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) fv6Var.f(j6);
                if (chatFull != null) {
                    c = 2;
                    i2 = 3;
                    blcVar.full_chat.inviterId = chatFull.inviterId;
                } else {
                    c = 2;
                    i2 = 3;
                }
                fv6Var.k(j6, blcVar.full_chat);
                long j8 = -j6;
                kq7Var.o4.O(j8);
                TLRPC.PeerNotifySettings peerNotifySettings = blcVar.full_chat.notify_settings;
                r58 r58Var = kq7Var.getNotificationsController().k0;
                r58Var.getClass();
                if (peerNotifySettings == null) {
                    j = j8;
                } else {
                    jv3 jv3Var = Utilities.e;
                    e60 e60Var = new e60((Object) r58Var, j8, 0L, (Object) peerNotifySettings, (byte) 12);
                    j = j8;
                    jv3Var.b(e60Var);
                }
                for (int i10 = 0; i10 < blcVar.full_chat.bot_info.size(); i10++) {
                    kq7Var.getMediaDataController().I1(j, blcVar.full_chat.bot_info.get(i10));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j);
                if (blcVar.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j, 1);
                        kq7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    kq7Var.getNotificationCenter().k(46, new Object[0]);
                }
                kq7Var.r.k(j6, blcVar.full_chat.exported_invite);
                kq7Var.q1.remove(Long.valueOf(j6));
                kq7Var.u1.put(j6, System.currentTimeMillis());
                kq7Var.q4(blcVar.users, false);
                kq7Var.j4(blcVar.chats, false);
                if (blcVar.full_chat.stickerset != null) {
                    kq7Var.getMediaDataController().b0(blcVar.full_chat.stickerset);
                }
                if (blcVar.full_chat.emojiset != null) {
                    kq7Var.getMediaDataController().b0(blcVar.full_chat.emojiset);
                }
                e38 notificationCenter = kq7Var.getNotificationCenter();
                TLRPC.ChatFull chatFull2 = blcVar.full_chat;
                Integer valueOf = Integer.valueOf(i9);
                Object[] objArr = new Object[4];
                objArr[0] = chatFull2;
                objArr[1] = valueOf;
                objArr[c] = Boolean.FALSE;
                objArr[i2] = Boolean.TRUE;
                notificationCenter.k(33, objArr);
                TLRPC.Dialog dialog = (TLRPC.Dialog) kq7Var.W.f(j);
                if (dialog == null) {
                    return;
                }
                TLRPC.ChatFull chatFull3 = blcVar.full_chat;
                if ((chatFull3.flags & 2048) != 0) {
                    int i11 = dialog.folder_id;
                    int i12 = chatFull3.folder_id;
                    if (i11 != i12) {
                        dialog.folder_id = i12;
                        kq7Var.o5(null);
                        i3 = i2;
                        kq7Var.getNotificationCenter().k(i3, new Object[0]);
                        i4 = dialog.ttl_period;
                        i5 = blcVar.full_chat.ttl_period;
                        if (i4 != i5) {
                            dialog.ttl_period = i5;
                            kq7Var.getNotificationCenter().k(i3, new Object[0]);
                        }
                        z = dialog.view_forum_as_messages;
                        z2 = blcVar.full_chat.view_forum_as_messages;
                        if (z == z2) {
                            dialog.view_forum_as_messages = z2;
                            at7 messagesStorage = kq7Var.getMessagesStorage();
                            messagesStorage.a.b(new wr7(messagesStorage, j7, blcVar.full_chat.view_forum_as_messages, (byte) 1));
                            return;
                        }
                        return;
                    }
                }
                i3 = i2;
                i4 = dialog.ttl_period;
                i5 = blcVar.full_chat.ttl_period;
                if (i4 != i5) {
                }
                z = dialog.view_forum_as_messages;
                z2 = blcVar.full_chat.view_forum_as_messages;
                if (z == z2) {
                }
            case 3:
                at7 at7Var = (at7) this.e;
                long j9 = this.b;
                ?? r2 = this.d;
                long j10 = this.c;
                z8e z8eVar = (z8e) this.f;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        sQLiteCursor2 = at7Var.b.queryFinalized("SELECT chunk, route, cut_from, cut_to, audio_end, text, words FROM video_captions WHERE uid = ? AND mid = ? AND doc = ?", Long.valueOf(j9), Integer.valueOf((int) r2), Long.valueOf(j10));
                        while (sQLiteCursor2.next()) {
                            try {
                                drb drbVar = new drb();
                                drbVar.a = sQLiteCursor2.intValue(0);
                                drbVar.b = sQLiteCursor2.stringValue(1);
                                drbVar.c = sQLiteCursor2.longValue(2);
                                drbVar.d = sQLiteCursor2.longValue(3);
                                drbVar.e = sQLiteCursor2.longValue(4);
                                drbVar.f = sQLiteCursor2.isNull(5) ? null : sQLiteCursor2.stringValue(5);
                                byte[] byteArrayValue = sQLiteCursor2.isNull(6) ? null : sQLiteCursor2.byteArrayValue(6);
                                if (byteArrayValue != null) {
                                    IntBuffer asIntBuffer = ByteBuffer.wrap(byteArrayValue).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
                                    int[] iArr = new int[asIntBuffer.remaining()];
                                    drbVar.g = iArr;
                                    asIntBuffer.get(iArr);
                                }
                                arrayList.add(drbVar);
                            } catch (Exception e2) {
                                e = e2;
                                at7Var.p(e, true);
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
                an.h3(new vq7(z8eVar, arrayList, (byte) 6));
                return;
            case 4:
                ((at7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
            default:
                at7 at7Var2 = (at7) this.e;
                long j11 = this.b;
                int i13 = this.d;
                drb drbVar2 = (drb) this.f;
                long j12 = this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = at7Var2.b.executeFast("REPLACE INTO video_captions VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        try {
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindLong(1, j11);
                            sQLitePreparedStatement2.bindInteger(2, i13);
                            sQLitePreparedStatement2.bindInteger(3, drbVar2.a);
                            sQLitePreparedStatement2.bindLong(4, j12);
                            sQLitePreparedStatement2.bindString(5, drbVar2.b);
                            sQLitePreparedStatement2.bindLong(6, drbVar2.c);
                            sQLitePreparedStatement2.bindLong(7, drbVar2.d);
                            sQLitePreparedStatement2.bindLong(8, drbVar2.e);
                            String str = drbVar2.f;
                            if (str != null) {
                                sQLitePreparedStatement2.bindString(9, str);
                            } else {
                                sQLitePreparedStatement2.bindNull(9);
                            }
                            int[] iArr2 = drbVar2.g;
                            if (iArr2 == null || iArr2.length <= 0) {
                                sQLitePreparedStatement2.bindNull(10);
                            } else {
                                ByteBuffer order = ByteBuffer.allocateDirect(iArr2.length << 2).order(ByteOrder.LITTLE_ENDIAN);
                                order.asIntBuffer().put(drbVar2.g);
                                sQLitePreparedStatement2.bindByteBuffer(10, order);
                            }
                            sQLitePreparedStatement2.step();
                        } catch (Exception e4) {
                            e = e4;
                            at7Var2.p(e, true);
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

    public /* synthetic */ kg2(ii0 ii0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = ii0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public /* synthetic */ kg2(kq7 kq7Var, long j, blc blcVar, int i, long j2) {
        this.a = (byte) 2;
        this.e = kq7Var;
        this.b = j;
        this.f = blcVar;
        this.d = i;
        this.c = j2;
    }

    public /* synthetic */ kg2(at7 at7Var, long j, int i, long j2, z8e z8eVar) {
        this.a = (byte) 3;
        this.e = at7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = z8eVar;
    }

    public /* synthetic */ kg2(at7 at7Var, long j, int i, drb drbVar, long j2) {
        this.a = (byte) 5;
        this.e = at7Var;
        this.b = j;
        this.d = i;
        this.f = drbVar;
        this.c = j2;
    }
}
