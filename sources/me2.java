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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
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
    
        if (r2 == null) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016a  */
    /* JADX WARN: Type inference failed for: r2v21, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        long j;
        SQLiteCursor sQLiteCursor;
        SQLiteCursor sQLiteCursor2;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        switch (this.a) {
            case 0:
                int i3 = this.d;
                long j2 = this.b;
                long j3 = this.c;
                c8 c8Var = (c8) this.e;
                c8 c8Var2 = (c8) this.f;
                if (pk7.u1(i3).r2(j2, j3, null)) {
                    c8Var.k(wi6.M0(2131743325, null), R.drawable.msg_unmute, null);
                    i = p0c.r6;
                    c8Var2.setVisibility(8);
                } else {
                    c8Var.k(wi6.M0(2131747968, null), R.drawable.msg_mute, null);
                    int i4 = p0c.k7;
                    c8Var2.setVisibility(0);
                    if (pk7.u1(i3).s2(j2, j3)) {
                        c8Var2.k(wi6.M0(2131744832, null), R.drawable.msg_tone_off, null);
                    } else {
                        c8Var2.k(wi6.M0(2131744830, null), R.drawable.msg_tone_on, null);
                    }
                    i = i4;
                }
                se2.c(c8Var, i);
                return;
            case 1:
                uz6 uz6Var = (uz6) this.e;
                long j4 = this.b;
                long j5 = this.c;
                ug7 ug7Var = (ug7) this.f;
                int i5 = this.d;
                try {
                    TL_bots.BotInfo L0 = uz6Var.L0(j4, j5);
                    if (L0 != null) {
                        bm.g3(new le2(uz6Var, j4, j5, L0, ug7Var, i5));
                    } else if (ug7Var != null) {
                        bm.g3(new v86(ug7Var, (byte) 24));
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 2:
                pk7 pk7Var = (pk7) this.e;
                long j6 = this.b;
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) this.f;
                int i6 = this.d;
                long j7 = this.c;
                LongSparseIntArray longSparseIntArray = pk7Var.z0;
                kp6 kp6Var = pk7Var.e1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) kp6Var.f(j6);
                if (chatFull != null) {
                    i2 = i6;
                    tL_messages_chatFull.full_chat.inviterId = chatFull.inviterId;
                } else {
                    i2 = i6;
                }
                kp6Var.k(j6, tL_messages_chatFull.full_chat);
                long j8 = -j6;
                pk7Var.l4.N(j8);
                TLRPC.PeerNotifySettings peerNotifySettings = tL_messages_chatFull.full_chat.notify_settings;
                jz7 jz7Var = pk7Var.getNotificationsController().h0;
                jz7Var.getClass();
                if (peerNotifySettings == null) {
                    j = j8;
                } else {
                    wr3 wr3Var = Utilities.e;
                    w40 w40Var = new w40((Object) jz7Var, j8, 0L, (Object) peerNotifySettings, (byte) 12);
                    j = j8;
                    wr3Var.b(w40Var);
                }
                for (int i7 = 0; i7 < tL_messages_chatFull.full_chat.bot_info.size(); i7++) {
                    pk7Var.getMediaDataController().I1(j, tL_messages_chatFull.full_chat.bot_info.get(i7));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j);
                if (tL_messages_chatFull.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j, 1);
                        pk7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    pk7Var.getNotificationCenter().k(46, new Object[0]);
                }
                pk7Var.r.k(j6, tL_messages_chatFull.full_chat.exported_invite);
                pk7Var.n1.remove(Long.valueOf(j6));
                pk7Var.r1.put(j6, System.currentTimeMillis());
                pk7Var.m4(tL_messages_chatFull.users, false);
                pk7Var.f4(tL_messages_chatFull.chats, false);
                if (tL_messages_chatFull.full_chat.stickerset != null) {
                    pk7Var.getMediaDataController().b0(tL_messages_chatFull.full_chat.stickerset);
                }
                if (tL_messages_chatFull.full_chat.emojiset != null) {
                    pk7Var.getMediaDataController().b0(tL_messages_chatFull.full_chat.emojiset);
                }
                pk7Var.getNotificationCenter().k(33, tL_messages_chatFull.full_chat, Integer.valueOf(i2), Boolean.FALSE, Boolean.TRUE);
                TLRPC.Dialog dialog = (TLRPC.Dialog) pk7Var.T.f(j);
                if (dialog != null) {
                    TLRPC.ChatFull chatFull2 = tL_messages_chatFull.full_chat;
                    if ((chatFull2.flags & 2048) != 0) {
                        int i8 = dialog.folder_id;
                        int i9 = chatFull2.folder_id;
                        if (i8 != i9) {
                            dialog.folder_id = i9;
                            pk7Var.k5(null);
                            pk7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    }
                    int i10 = dialog.ttl_period;
                    int i11 = tL_messages_chatFull.full_chat.ttl_period;
                    if (i10 != i11) {
                        dialog.ttl_period = i11;
                        pk7Var.getNotificationCenter().k(3, new Object[0]);
                    }
                    boolean z = dialog.view_forum_as_messages;
                    boolean z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                    if (z != z2) {
                        dialog.view_forum_as_messages = z2;
                        en7 messagesStorage = pk7Var.getMessagesStorage();
                        messagesStorage.a.b(new bm7(messagesStorage, j7, tL_messages_chatFull.full_chat.view_forum_as_messages, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                en7 en7Var = (en7) this.e;
                long j9 = this.b;
                ?? r2 = this.d;
                long j10 = this.c;
                ohc ohcVar = (ohc) this.f;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        sQLiteCursor2 = en7Var.b.queryFinalized("SELECT chunk, route, cut_from, cut_to, audio_end, text, words FROM video_captions WHERE uid = ? AND mid = ? AND doc = ?", Long.valueOf(j9), Integer.valueOf((int) r2), Long.valueOf(j10));
                        while (sQLiteCursor2.next()) {
                            try {
                                qjb qjbVar = new qjb();
                                qjbVar.a = sQLiteCursor2.intValue(0);
                                qjbVar.b = sQLiteCursor2.stringValue(1);
                                qjbVar.c = sQLiteCursor2.longValue(2);
                                qjbVar.d = sQLiteCursor2.longValue(3);
                                qjbVar.e = sQLiteCursor2.longValue(4);
                                qjbVar.f = sQLiteCursor2.isNull(5) ? null : sQLiteCursor2.stringValue(5);
                                byte[] byteArrayValue = sQLiteCursor2.isNull(6) ? null : sQLiteCursor2.byteArrayValue(6);
                                if (byteArrayValue != null) {
                                    IntBuffer asIntBuffer = ByteBuffer.wrap(byteArrayValue).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
                                    int[] iArr = new int[asIntBuffer.remaining()];
                                    qjbVar.g = iArr;
                                    asIntBuffer.get(iArr);
                                }
                                arrayList.add(qjbVar);
                            } catch (Exception e2) {
                                e = e2;
                                en7Var.p(e, true);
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
                bm.g3(new uf7(ohcVar, arrayList, (byte) 27));
                return;
            case 4:
                ((en7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
            default:
                en7 en7Var2 = (en7) this.e;
                long j11 = this.b;
                int i12 = this.d;
                qjb qjbVar2 = (qjb) this.f;
                long j12 = this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = en7Var2.b.executeFast("REPLACE INTO video_captions VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        try {
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindLong(1, j11);
                            sQLitePreparedStatement2.bindInteger(2, i12);
                            sQLitePreparedStatement2.bindInteger(3, qjbVar2.a);
                            sQLitePreparedStatement2.bindLong(4, j12);
                            sQLitePreparedStatement2.bindString(5, qjbVar2.b);
                            sQLitePreparedStatement2.bindLong(6, qjbVar2.c);
                            sQLitePreparedStatement2.bindLong(7, qjbVar2.d);
                            sQLitePreparedStatement2.bindLong(8, qjbVar2.e);
                            String str = qjbVar2.f;
                            if (str != null) {
                                sQLitePreparedStatement2.bindString(9, str);
                            } else {
                                sQLitePreparedStatement2.bindNull(9);
                            }
                            int[] iArr2 = qjbVar2.g;
                            if (iArr2 == null || iArr2.length <= 0) {
                                sQLitePreparedStatement2.bindNull(10);
                            } else {
                                ByteBuffer order = ByteBuffer.allocateDirect(iArr2.length << 2).order(ByteOrder.LITTLE_ENDIAN);
                                order.asIntBuffer().put(qjbVar2.g);
                                sQLitePreparedStatement2.bindByteBuffer(10, order);
                            }
                            sQLitePreparedStatement2.step();
                        } catch (Exception e4) {
                            e = e4;
                            en7Var2.p(e, true);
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

    public /* synthetic */ me2(pk7 pk7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = pk7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }

    public /* synthetic */ me2(en7 en7Var, long j, int i, long j2, ohc ohcVar) {
        this.a = (byte) 3;
        this.e = en7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = ohcVar;
    }

    public /* synthetic */ me2(en7 en7Var, long j, int i, qjb qjbVar, long j2) {
        this.a = (byte) 5;
        this.e = en7Var;
        this.b = j;
        this.d = i;
        this.f = qjbVar;
        this.c = j2;
    }
}
