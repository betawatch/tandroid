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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class me2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ me2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = c8Var;
        this.f = c8Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0156, code lost:
    
        if (r3 == null) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016a  */
    /* JADX WARN: Type inference failed for: r3v16, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        char c;
        long j;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        SQLiteCursor sQLiteCursor;
        SQLiteCursor sQLiteCursor2;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        switch (this.a) {
            case 0:
                int i5 = this.d;
                long j2 = this.b;
                long j3 = this.c;
                c8 c8Var = (c8) this.e;
                c8 c8Var2 = (c8) this.f;
                if (oj7.s1(i5).p2(j2, j3, null)) {
                    c8Var.k(ki6.M0(2131743406, null), R.drawable.msg_unmute, null);
                    i = gyb.r6;
                    c8Var2.setVisibility(8);
                } else {
                    c8Var.k(ki6.M0(2131748017, null), R.drawable.msg_mute, null);
                    int i6 = gyb.k7;
                    c8Var2.setVisibility(0);
                    if (oj7.s1(i5).q2(j2, j3)) {
                        c8Var2.k(ki6.M0(2131744911, null), R.drawable.msg_tone_off, null);
                    } else {
                        c8Var2.k(ki6.M0(2131744909, null), R.drawable.msg_tone_on, null);
                    }
                    i = i6;
                }
                se2.c(c8Var, i);
                return;
            case 1:
                sy6 sy6Var = (sy6) this.e;
                long j4 = this.b;
                long j5 = this.c;
                rf7 rf7Var = (rf7) this.f;
                int i7 = this.d;
                try {
                    TL_bots.BotInfo K0 = sy6Var.K0(j4, j5);
                    if (K0 != null) {
                        bm.f3(new le2(sy6Var, j4, j5, K0, rf7Var, i7));
                    } else if (rf7Var != null) {
                        bm.f3(new g76(rf7Var, (byte) 25));
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 2:
                oj7 oj7Var = (oj7) this.e;
                long j6 = this.b;
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) this.f;
                int i8 = this.d;
                long j7 = this.c;
                LongSparseIntArray longSparseIntArray = oj7Var.z0;
                wo6 wo6Var = oj7Var.e1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) wo6Var.f(j6);
                if (chatFull != null) {
                    c = 2;
                    tL_messages_chatFull.full_chat.inviterId = chatFull.inviterId;
                } else {
                    c = 2;
                }
                wo6Var.k(j6, tL_messages_chatFull.full_chat);
                long j8 = -j6;
                oj7Var.l4.N(j8);
                TLRPC.PeerNotifySettings peerNotifySettings = tL_messages_chatFull.full_chat.notify_settings;
                gy7 gy7Var = oj7Var.getNotificationsController().h0;
                gy7Var.getClass();
                if (peerNotifySettings == null) {
                    j = j8;
                } else {
                    tr3 tr3Var = Utilities.e;
                    w40 w40Var = new w40((Object) gy7Var, j8, 0L, (Object) peerNotifySettings, (byte) 12);
                    j = j8;
                    tr3Var.b(w40Var);
                }
                for (int i9 = 0; i9 < tL_messages_chatFull.full_chat.bot_info.size(); i9++) {
                    oj7Var.getMediaDataController().H1(j, tL_messages_chatFull.full_chat.bot_info.get(i9));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j);
                if (tL_messages_chatFull.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j, 1);
                        oj7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    oj7Var.getNotificationCenter().k(46, new Object[0]);
                }
                oj7Var.r.k(j6, tL_messages_chatFull.full_chat.exported_invite);
                oj7Var.n1.remove(Long.valueOf(j6));
                oj7Var.r1.put(j6, System.currentTimeMillis());
                oj7Var.k4(tL_messages_chatFull.users, false);
                oj7Var.d4(tL_messages_chatFull.chats, false);
                if (tL_messages_chatFull.full_chat.stickerset != null) {
                    oj7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.stickerset);
                }
                if (tL_messages_chatFull.full_chat.emojiset != null) {
                    oj7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.emojiset);
                }
                uv7 notificationCenter = oj7Var.getNotificationCenter();
                TLRPC.ChatFull chatFull2 = tL_messages_chatFull.full_chat;
                Integer valueOf = Integer.valueOf(i8);
                Object[] objArr = new Object[4];
                objArr[0] = chatFull2;
                objArr[1] = valueOf;
                objArr[c] = Boolean.FALSE;
                objArr[3] = Boolean.TRUE;
                notificationCenter.k(33, objArr);
                TLRPC.Dialog dialog = (TLRPC.Dialog) oj7Var.T.f(j);
                if (dialog == null) {
                    return;
                }
                TLRPC.ChatFull chatFull3 = tL_messages_chatFull.full_chat;
                if ((chatFull3.flags & 2048) != 0) {
                    int i10 = dialog.folder_id;
                    int i11 = chatFull3.folder_id;
                    if (i10 != i11) {
                        dialog.folder_id = i11;
                        oj7Var.i5(null);
                        i2 = 0;
                        oj7Var.getNotificationCenter().k(3, new Object[0]);
                        i3 = dialog.ttl_period;
                        i4 = tL_messages_chatFull.full_chat.ttl_period;
                        if (i3 != i4) {
                            dialog.ttl_period = i4;
                            oj7Var.getNotificationCenter().k(3, new Object[i2]);
                        }
                        z = dialog.view_forum_as_messages;
                        z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                        if (z == z2) {
                            dialog.view_forum_as_messages = z2;
                            cm7 messagesStorage = oj7Var.getMessagesStorage();
                            messagesStorage.a.b(new al7(messagesStorage, j7, tL_messages_chatFull.full_chat.view_forum_as_messages, (byte) 1));
                            return;
                        }
                        return;
                    }
                }
                i2 = 0;
                i3 = dialog.ttl_period;
                i4 = tL_messages_chatFull.full_chat.ttl_period;
                if (i3 != i4) {
                }
                z = dialog.view_forum_as_messages;
                z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                if (z == z2) {
                }
            case 3:
                cm7 cm7Var = (cm7) this.e;
                long j9 = this.b;
                ?? r3 = this.d;
                long j10 = this.c;
                zec zecVar = (zec) this.f;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        sQLiteCursor2 = cm7Var.b.queryFinalized("SELECT chunk, route, cut_from, cut_to, audio_end, text, words FROM video_captions WHERE uid = ? AND mid = ? AND doc = ?", Long.valueOf(j9), Integer.valueOf((int) r3), Long.valueOf(j10));
                        while (sQLiteCursor2.next()) {
                            try {
                                rhb rhbVar = new rhb();
                                rhbVar.a = sQLiteCursor2.intValue(0);
                                rhbVar.b = sQLiteCursor2.stringValue(1);
                                rhbVar.c = sQLiteCursor2.longValue(2);
                                rhbVar.d = sQLiteCursor2.longValue(3);
                                rhbVar.e = sQLiteCursor2.longValue(4);
                                rhbVar.f = sQLiteCursor2.isNull(5) ? null : sQLiteCursor2.stringValue(5);
                                byte[] byteArrayValue = sQLiteCursor2.isNull(6) ? null : sQLiteCursor2.byteArrayValue(6);
                                if (byteArrayValue != null) {
                                    IntBuffer asIntBuffer = ByteBuffer.wrap(byteArrayValue).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
                                    int[] iArr = new int[asIntBuffer.remaining()];
                                    rhbVar.g = iArr;
                                    asIntBuffer.get(iArr);
                                }
                                arrayList.add(rhbVar);
                            } catch (Exception e2) {
                                e = e2;
                                cm7Var.p(e, true);
                                break;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor = r3;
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
                bm.f3(new df7(zecVar, arrayList, (byte) 25));
                return;
            case 4:
                ((cm7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
            default:
                cm7 cm7Var2 = (cm7) this.e;
                long j11 = this.b;
                int i12 = this.d;
                rhb rhbVar2 = (rhb) this.f;
                long j12 = this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = cm7Var2.b.executeFast("REPLACE INTO video_captions VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        try {
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindLong(1, j11);
                            sQLitePreparedStatement2.bindInteger(2, i12);
                            sQLitePreparedStatement2.bindInteger(3, rhbVar2.a);
                            sQLitePreparedStatement2.bindLong(4, j12);
                            sQLitePreparedStatement2.bindString(5, rhbVar2.b);
                            sQLitePreparedStatement2.bindLong(6, rhbVar2.c);
                            sQLitePreparedStatement2.bindLong(7, rhbVar2.d);
                            sQLitePreparedStatement2.bindLong(8, rhbVar2.e);
                            String str = rhbVar2.f;
                            if (str != null) {
                                sQLitePreparedStatement2.bindString(9, str);
                            } else {
                                sQLitePreparedStatement2.bindNull(9);
                            }
                            int[] iArr2 = rhbVar2.g;
                            if (iArr2 == null || iArr2.length <= 0) {
                                sQLitePreparedStatement2.bindNull(10);
                            } else {
                                ByteBuffer order = ByteBuffer.allocateDirect(iArr2.length << 2).order(ByteOrder.LITTLE_ENDIAN);
                                order.asIntBuffer().put(rhbVar2.g);
                                sQLitePreparedStatement2.bindByteBuffer(10, order);
                            }
                            sQLitePreparedStatement2.step();
                        } catch (Exception e4) {
                            e = e4;
                            cm7Var2.p(e, true);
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

    public /* synthetic */ me2(zg0 zg0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = zg0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public /* synthetic */ me2(oj7 oj7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = oj7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }

    public /* synthetic */ me2(cm7 cm7Var, long j, int i, long j2, zec zecVar) {
        this.a = (byte) 3;
        this.e = cm7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = zecVar;
    }

    public /* synthetic */ me2(cm7 cm7Var, long j, int i, rhb rhbVar, long j2) {
        this.a = (byte) 5;
        this.e = cm7Var;
        this.b = j;
        this.d = i;
        this.f = rhbVar;
        this.c = j2;
    }
}
