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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class tg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tg2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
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
                if (pq7.v1(i6).s2(j2, j3, null)) {
                    c8Var.k(xo6.M0(2131743294, null), R.drawable.msg_unmute, null);
                    i = l8c.r6;
                    c8Var2.setVisibility(8);
                } else {
                    c8Var.k(xo6.M0(2131747937, null), R.drawable.msg_mute, null);
                    int i7 = l8c.k7;
                    c8Var2.setVisibility(0);
                    if (pq7.v1(i6).t2(j2, j3)) {
                        c8Var2.k(xo6.M0(2131744801, null), R.drawable.msg_tone_off, null);
                    } else {
                        c8Var2.k(xo6.M0(2131744799, null), R.drawable.msg_tone_on, null);
                    }
                    i = i7;
                }
                yg2.c(c8Var, i);
                return;
            case 1:
                x57 x57Var = (x57) this.e;
                long j4 = this.b;
                long j5 = this.c;
                um7 um7Var = (um7) this.f;
                int i8 = this.d;
                try {
                    TL_bots.BotInfo L0 = x57Var.L0(j4, j5);
                    if (L0 != null) {
                        cn.g3(new sg2(x57Var, j4, j5, L0, um7Var, i8));
                    } else if (um7Var != null) {
                        cn.g3(new j57(um7Var, b));
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 2:
                pq7 pq7Var = (pq7) this.e;
                long j6 = this.b;
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) this.f;
                int i9 = this.d;
                long j7 = this.c;
                LongSparseIntArray longSparseIntArray = pq7Var.C0;
                mv6 mv6Var = pq7Var.h1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) mv6Var.f(j6);
                if (chatFull != null) {
                    c = 2;
                    i2 = 3;
                    tL_messages_chatFull.full_chat.inviterId = chatFull.inviterId;
                } else {
                    c = 2;
                    i2 = 3;
                }
                mv6Var.k(j6, tL_messages_chatFull.full_chat);
                long j8 = -j6;
                pq7Var.o4.N(j8);
                TLRPC.PeerNotifySettings peerNotifySettings = tL_messages_chatFull.full_chat.notify_settings;
                w58 w58Var = pq7Var.getNotificationsController().k0;
                w58Var.getClass();
                if (peerNotifySettings == null) {
                    j = j8;
                } else {
                    pv3 pv3Var = Utilities.e;
                    g60 g60Var = new g60((Object) w58Var, j8, 0L, (Object) peerNotifySettings, (byte) 12);
                    j = j8;
                    pv3Var.b(g60Var);
                }
                for (int i10 = 0; i10 < tL_messages_chatFull.full_chat.bot_info.size(); i10++) {
                    pq7Var.getMediaDataController().I1(j, tL_messages_chatFull.full_chat.bot_info.get(i10));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j);
                if (tL_messages_chatFull.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j, 1);
                        pq7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    pq7Var.getNotificationCenter().k(46, new Object[0]);
                }
                pq7Var.r.k(j6, tL_messages_chatFull.full_chat.exported_invite);
                pq7Var.q1.remove(Long.valueOf(j6));
                pq7Var.u1.put(j6, System.currentTimeMillis());
                pq7Var.o4(tL_messages_chatFull.users, false);
                pq7Var.h4(tL_messages_chatFull.chats, false);
                if (tL_messages_chatFull.full_chat.stickerset != null) {
                    pq7Var.getMediaDataController().b0(tL_messages_chatFull.full_chat.stickerset);
                }
                if (tL_messages_chatFull.full_chat.emojiset != null) {
                    pq7Var.getMediaDataController().b0(tL_messages_chatFull.full_chat.emojiset);
                }
                j38 notificationCenter = pq7Var.getNotificationCenter();
                TLRPC.ChatFull chatFull2 = tL_messages_chatFull.full_chat;
                Integer valueOf = Integer.valueOf(i9);
                Object[] objArr = new Object[4];
                objArr[0] = chatFull2;
                objArr[1] = valueOf;
                objArr[c] = Boolean.FALSE;
                objArr[i2] = Boolean.TRUE;
                notificationCenter.k(33, objArr);
                TLRPC.Dialog dialog = (TLRPC.Dialog) pq7Var.W.f(j);
                if (dialog == null) {
                    return;
                }
                TLRPC.ChatFull chatFull3 = tL_messages_chatFull.full_chat;
                if ((chatFull3.flags & 2048) != 0) {
                    int i11 = dialog.folder_id;
                    int i12 = chatFull3.folder_id;
                    if (i11 != i12) {
                        dialog.folder_id = i12;
                        pq7Var.m5(null);
                        i3 = i2;
                        pq7Var.getNotificationCenter().k(i3, new Object[0]);
                        i4 = dialog.ttl_period;
                        i5 = tL_messages_chatFull.full_chat.ttl_period;
                        if (i4 != i5) {
                            dialog.ttl_period = i5;
                            pq7Var.getNotificationCenter().k(i3, new Object[0]);
                        }
                        z = dialog.view_forum_as_messages;
                        z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                        if (z == z2) {
                            dialog.view_forum_as_messages = z2;
                            et7 messagesStorage = pq7Var.getMessagesStorage();
                            messagesStorage.a.b(new cs7(messagesStorage, j7, tL_messages_chatFull.full_chat.view_forum_as_messages, (byte) 1));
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
                et7 et7Var = (et7) this.e;
                long j9 = this.b;
                ?? r2 = this.d;
                long j10 = this.c;
                vpc vpcVar = (vpc) this.f;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        sQLiteCursor2 = et7Var.b.queryFinalized("SELECT chunk, route, cut_from, cut_to, audio_end, text, words FROM video_captions WHERE uid = ? AND mid = ? AND doc = ?", Long.valueOf(j9), Integer.valueOf((int) r2), Long.valueOf(j10));
                        while (sQLiteCursor2.next()) {
                            try {
                                krb krbVar = new krb();
                                krbVar.a = sQLiteCursor2.intValue(0);
                                krbVar.b = sQLiteCursor2.stringValue(1);
                                krbVar.c = sQLiteCursor2.longValue(2);
                                krbVar.d = sQLiteCursor2.longValue(3);
                                krbVar.e = sQLiteCursor2.longValue(4);
                                krbVar.f = sQLiteCursor2.isNull(5) ? null : sQLiteCursor2.stringValue(5);
                                byte[] byteArrayValue = sQLiteCursor2.isNull(6) ? null : sQLiteCursor2.byteArrayValue(6);
                                if (byteArrayValue != null) {
                                    IntBuffer asIntBuffer = ByteBuffer.wrap(byteArrayValue).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
                                    int[] iArr = new int[asIntBuffer.remaining()];
                                    krbVar.g = iArr;
                                    asIntBuffer.get(iArr);
                                }
                                arrayList.add(krbVar);
                            } catch (Exception e2) {
                                e = e2;
                                et7Var.p(e, true);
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
                cn.g3(new ar7(vpcVar, arrayList, (byte) 6));
                return;
            case 4:
                ((et7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
            default:
                et7 et7Var2 = (et7) this.e;
                long j11 = this.b;
                int i13 = this.d;
                krb krbVar2 = (krb) this.f;
                long j12 = this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = et7Var2.b.executeFast("REPLACE INTO video_captions VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        try {
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindLong(1, j11);
                            sQLitePreparedStatement2.bindInteger(2, i13);
                            sQLitePreparedStatement2.bindInteger(3, krbVar2.a);
                            sQLitePreparedStatement2.bindLong(4, j12);
                            sQLitePreparedStatement2.bindString(5, krbVar2.b);
                            sQLitePreparedStatement2.bindLong(6, krbVar2.c);
                            sQLitePreparedStatement2.bindLong(7, krbVar2.d);
                            sQLitePreparedStatement2.bindLong(8, krbVar2.e);
                            String str = krbVar2.f;
                            if (str != null) {
                                sQLitePreparedStatement2.bindString(9, str);
                            } else {
                                sQLitePreparedStatement2.bindNull(9);
                            }
                            int[] iArr2 = krbVar2.g;
                            if (iArr2 == null || iArr2.length <= 0) {
                                sQLitePreparedStatement2.bindNull(10);
                            } else {
                                ByteBuffer order = ByteBuffer.allocateDirect(iArr2.length << 2).order(ByteOrder.LITTLE_ENDIAN);
                                order.asIntBuffer().put(krbVar2.g);
                                sQLitePreparedStatement2.bindByteBuffer(10, order);
                            }
                            sQLitePreparedStatement2.step();
                        } catch (Exception e4) {
                            e = e4;
                            et7Var2.p(e, true);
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

    public /* synthetic */ tg2(li0 li0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = li0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public /* synthetic */ tg2(pq7 pq7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = pq7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }

    public /* synthetic */ tg2(et7 et7Var, long j, int i, long j2, vpc vpcVar) {
        this.a = (byte) 3;
        this.e = et7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = vpcVar;
    }

    public /* synthetic */ tg2(et7 et7Var, long j, int i, krb krbVar, long j2) {
        this.a = (byte) 5;
        this.e = et7Var;
        this.b = j;
        this.d = i;
        this.f = krbVar;
        this.c = j2;
    }
}
