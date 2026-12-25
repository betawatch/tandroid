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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class rg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rg2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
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
                c8 c8Var = (c8) this.e;
                c8 c8Var2 = (c8) this.f;
                if (cq7.w1(i6).t2(j2, j3, null)) {
                    c8Var.k(uo6.M0(2131743297, null), R.drawable.msg_unmute, null);
                    i = d7c.r6;
                    c8Var2.setVisibility(8);
                } else {
                    c8Var.k(uo6.M0(2131747940, null), R.drawable.msg_mute, null);
                    int i7 = d7c.k7;
                    c8Var2.setVisibility(0);
                    if (cq7.w1(i6).u2(j2, j3)) {
                        c8Var2.k(uo6.M0(2131744804, null), R.drawable.msg_tone_off, null);
                    } else {
                        c8Var2.k(uo6.M0(2131744802, null), R.drawable.msg_tone_on, null);
                    }
                    i = i7;
                }
                wg2.c(c8Var, i);
                return;
            case 1:
                i57 i57Var = (i57) this.e;
                long j4 = this.b;
                long j5 = this.c;
                fm7 fm7Var = (fm7) this.f;
                int i8 = this.d;
                try {
                    TL_bots.BotInfo L0 = i57Var.L0(j4, j5);
                    if (L0 != null) {
                        cn.g3(new qg2(i57Var, j4, j5, L0, fm7Var, i8));
                    } else if (fm7Var != null) {
                        cn.g3(new r17(fm7Var, b2));
                    }
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 2:
                cq7 cq7Var = (cq7) this.e;
                long j6 = this.b;
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) this.f;
                int i9 = this.d;
                long j7 = this.c;
                LongSparseIntArray longSparseIntArray = cq7Var.C0;
                jv6 jv6Var = cq7Var.h1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) jv6Var.f(j6);
                if (chatFull != null) {
                    i2 = 3;
                    c = 2;
                    tL_messages_chatFull.full_chat.inviterId = chatFull.inviterId;
                } else {
                    i2 = 3;
                    c = 2;
                }
                jv6Var.k(j6, tL_messages_chatFull.full_chat);
                long j8 = -j6;
                cq7Var.o4.N(j8);
                TLRPC.PeerNotifySettings peerNotifySettings = tL_messages_chatFull.full_chat.notify_settings;
                i58 i58Var = cq7Var.getNotificationsController().k0;
                i58Var.getClass();
                if (peerNotifySettings == null) {
                    j = j8;
                } else {
                    nv3 nv3Var = Utilities.e;
                    g60 g60Var = new g60((Object) i58Var, j8, 0L, (Object) peerNotifySettings, (byte) 12);
                    j = j8;
                    nv3Var.b(g60Var);
                }
                for (int i10 = 0; i10 < tL_messages_chatFull.full_chat.bot_info.size(); i10++) {
                    cq7Var.getMediaDataController().I1(j, tL_messages_chatFull.full_chat.bot_info.get(i10));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j);
                if (tL_messages_chatFull.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j, 1);
                        cq7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    cq7Var.getNotificationCenter().k(46, new Object[0]);
                }
                cq7Var.r.k(j6, tL_messages_chatFull.full_chat.exported_invite);
                cq7Var.q1.remove(Long.valueOf(j6));
                cq7Var.u1.put(j6, System.currentTimeMillis());
                cq7Var.p4(tL_messages_chatFull.users, false);
                cq7Var.i4(tL_messages_chatFull.chats, false);
                if (tL_messages_chatFull.full_chat.stickerset != null) {
                    cq7Var.getMediaDataController().b0(tL_messages_chatFull.full_chat.stickerset);
                }
                if (tL_messages_chatFull.full_chat.emojiset != null) {
                    cq7Var.getMediaDataController().b0(tL_messages_chatFull.full_chat.emojiset);
                }
                v28 notificationCenter = cq7Var.getNotificationCenter();
                TLRPC.ChatFull chatFull2 = tL_messages_chatFull.full_chat;
                Integer valueOf = Integer.valueOf(i9);
                Object[] objArr = new Object[4];
                objArr[0] = chatFull2;
                objArr[1] = valueOf;
                objArr[c] = Boolean.FALSE;
                objArr[i2] = Boolean.TRUE;
                notificationCenter.k(33, objArr);
                TLRPC.Dialog dialog = (TLRPC.Dialog) cq7Var.W.f(j);
                if (dialog == null) {
                    return;
                }
                TLRPC.ChatFull chatFull3 = tL_messages_chatFull.full_chat;
                if ((chatFull3.flags & 2048) != 0) {
                    int i11 = dialog.folder_id;
                    int i12 = chatFull3.folder_id;
                    if (i11 != i12) {
                        dialog.folder_id = i12;
                        cq7Var.n5(null);
                        i3 = i2;
                        cq7Var.getNotificationCenter().k(i3, new Object[0]);
                        i4 = dialog.ttl_period;
                        i5 = tL_messages_chatFull.full_chat.ttl_period;
                        if (i4 != i5) {
                            dialog.ttl_period = i5;
                            cq7Var.getNotificationCenter().k(i3, new Object[0]);
                        }
                        z = dialog.view_forum_as_messages;
                        z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                        if (z == z2) {
                            dialog.view_forum_as_messages = z2;
                            qs7 messagesStorage = cq7Var.getMessagesStorage();
                            messagesStorage.a.b(new or7(messagesStorage, j7, tL_messages_chatFull.full_chat.view_forum_as_messages, (byte) 1));
                            return;
                        }
                        return;
                    }
                }
                i3 = i2;
                i4 = dialog.ttl_period;
                i5 = tL_messages_chatFull.full_chat.ttl_period;
                if (i4 != i5) {
                }
                z = dialog.view_forum_as_messages;
                z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                if (z == z2) {
                }
            case 3:
                qs7 qs7Var = (qs7) this.e;
                long j9 = this.b;
                ?? r2 = this.d;
                long j10 = this.c;
                moc mocVar = (moc) this.f;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        sQLiteCursor2 = qs7Var.b.queryFinalized("SELECT chunk, route, cut_from, cut_to, audio_end, text, words FROM video_captions WHERE uid = ? AND mid = ? AND doc = ?", Long.valueOf(j9), Integer.valueOf((int) r2), Long.valueOf(j10));
                        while (sQLiteCursor2.next()) {
                            try {
                                lqb lqbVar = new lqb();
                                lqbVar.a = sQLiteCursor2.intValue(0);
                                lqbVar.b = sQLiteCursor2.stringValue(1);
                                lqbVar.c = sQLiteCursor2.longValue(2);
                                lqbVar.d = sQLiteCursor2.longValue(3);
                                lqbVar.e = sQLiteCursor2.longValue(4);
                                lqbVar.f = sQLiteCursor2.isNull(5) ? null : sQLiteCursor2.stringValue(5);
                                byte[] byteArrayValue = sQLiteCursor2.isNull(6) ? null : sQLiteCursor2.byteArrayValue(6);
                                if (byteArrayValue != null) {
                                    IntBuffer asIntBuffer = ByteBuffer.wrap(byteArrayValue).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
                                    int[] iArr = new int[asIntBuffer.remaining()];
                                    lqbVar.g = iArr;
                                    asIntBuffer.get(iArr);
                                }
                                arrayList.add(lqbVar);
                            } catch (Exception e2) {
                                e = e2;
                                qs7Var.p(e, true);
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
                cn.g3(new wq7(mocVar, arrayList, b));
                return;
            case 4:
                ((qs7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
            default:
                qs7 qs7Var2 = (qs7) this.e;
                long j11 = this.b;
                int i13 = this.d;
                lqb lqbVar2 = (lqb) this.f;
                long j12 = this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = qs7Var2.b.executeFast("REPLACE INTO video_captions VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        try {
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindLong(1, j11);
                            sQLitePreparedStatement2.bindInteger(2, i13);
                            sQLitePreparedStatement2.bindInteger(3, lqbVar2.a);
                            sQLitePreparedStatement2.bindLong(4, j12);
                            sQLitePreparedStatement2.bindString(5, lqbVar2.b);
                            sQLitePreparedStatement2.bindLong(6, lqbVar2.c);
                            sQLitePreparedStatement2.bindLong(7, lqbVar2.d);
                            sQLitePreparedStatement2.bindLong(8, lqbVar2.e);
                            String str = lqbVar2.f;
                            if (str != null) {
                                sQLitePreparedStatement2.bindString(9, str);
                            } else {
                                sQLitePreparedStatement2.bindNull(9);
                            }
                            int[] iArr2 = lqbVar2.g;
                            if (iArr2 == null || iArr2.length <= 0) {
                                sQLitePreparedStatement2.bindNull(10);
                            } else {
                                ByteBuffer order = ByteBuffer.allocateDirect(iArr2.length << 2).order(ByteOrder.LITTLE_ENDIAN);
                                order.asIntBuffer().put(lqbVar2.g);
                                sQLitePreparedStatement2.bindByteBuffer(10, order);
                            }
                            sQLitePreparedStatement2.step();
                        } catch (Exception e4) {
                            e = e4;
                            qs7Var2.p(e, true);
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

    public /* synthetic */ rg2(li0 li0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = li0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public /* synthetic */ rg2(cq7 cq7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = cq7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }

    public /* synthetic */ rg2(qs7 qs7Var, long j, int i, long j2, moc mocVar) {
        this.a = (byte) 3;
        this.e = qs7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = mocVar;
    }

    public /* synthetic */ rg2(qs7 qs7Var, long j, int i, lqb lqbVar, long j2) {
        this.a = (byte) 5;
        this.e = qs7Var;
        this.b = j;
        this.d = i;
        this.f = lqbVar;
        this.c = j2;
    }
}
