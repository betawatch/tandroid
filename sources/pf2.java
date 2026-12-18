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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pf2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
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
    /* JADX WARN: Removed duplicated region for block: B:68:0x0168  */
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
                if (ep7.s1(i3).p2(j2, j3, null)) {
                    c8Var.k(on6.M0(2131743370, null), R.drawable.msg_unmute, null);
                    i = j6c.r6;
                    c8Var2.setVisibility(8);
                } else {
                    c8Var.k(on6.M0(2131747981, null), R.drawable.msg_mute, null);
                    int i4 = j6c.k7;
                    c8Var2.setVisibility(0);
                    if (ep7.s1(i3).q2(j2, j3)) {
                        c8Var2.k(on6.M0(2131744875, null), R.drawable.msg_tone_off, null);
                    } else {
                        c8Var2.k(on6.M0(2131744873, null), R.drawable.msg_tone_on, null);
                    }
                    i = i4;
                }
                uf2.c(c8Var, i);
                return;
            case 1:
                l47 l47Var = (l47) this.e;
                long j4 = this.b;
                long j5 = this.c;
                gl7 gl7Var = (gl7) this.f;
                int i5 = this.d;
                try {
                    TL_bots.BotInfo K0 = l47Var.K0(j4, j5);
                    if (K0 != null) {
                        cm.f3(new of2(l47Var, j4, j5, K0, gl7Var, i5));
                    } else if (gl7Var != null) {
                        cm.f3(new nd6(gl7Var, (byte) 24));
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 2:
                ep7 ep7Var = (ep7) this.e;
                long j6 = this.b;
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) this.f;
                int i6 = this.d;
                long j7 = this.c;
                LongSparseIntArray longSparseIntArray = ep7Var.C0;
                cu6 cu6Var = ep7Var.h1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) cu6Var.f(j6);
                if (chatFull != null) {
                    i2 = i6;
                    tL_messages_chatFull.full_chat.inviterId = chatFull.inviterId;
                } else {
                    i2 = i6;
                }
                cu6Var.k(j6, tL_messages_chatFull.full_chat);
                long j8 = -j6;
                ep7Var.o4.N(j8);
                TLRPC.PeerNotifySettings peerNotifySettings = tL_messages_chatFull.full_chat.notify_settings;
                h48 h48Var = ep7Var.getNotificationsController().k0;
                h48Var.getClass();
                if (peerNotifySettings == null) {
                    j = j8;
                } else {
                    iu3 iu3Var = Utilities.e;
                    g50 g50Var = new g50((Object) h48Var, j8, 0L, (Object) peerNotifySettings, (byte) 12);
                    j = j8;
                    iu3Var.b(g50Var);
                }
                for (int i7 = 0; i7 < tL_messages_chatFull.full_chat.bot_info.size(); i7++) {
                    ep7Var.getMediaDataController().H1(j, tL_messages_chatFull.full_chat.bot_info.get(i7));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j);
                if (tL_messages_chatFull.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j, 1);
                        ep7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    ep7Var.getNotificationCenter().k(46, new Object[0]);
                }
                ep7Var.r.k(j6, tL_messages_chatFull.full_chat.exported_invite);
                ep7Var.q1.remove(Long.valueOf(j6));
                ep7Var.u1.put(j6, System.currentTimeMillis());
                ep7Var.k4(tL_messages_chatFull.users, false);
                ep7Var.d4(tL_messages_chatFull.chats, false);
                if (tL_messages_chatFull.full_chat.stickerset != null) {
                    ep7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.stickerset);
                }
                if (tL_messages_chatFull.full_chat.emojiset != null) {
                    ep7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.emojiset);
                }
                ep7Var.getNotificationCenter().k(33, tL_messages_chatFull.full_chat, Integer.valueOf(i2), Boolean.FALSE, Boolean.TRUE);
                TLRPC.Dialog dialog = (TLRPC.Dialog) ep7Var.W.f(j);
                if (dialog != null) {
                    TLRPC.ChatFull chatFull2 = tL_messages_chatFull.full_chat;
                    if ((chatFull2.flags & 2048) != 0) {
                        int i8 = dialog.folder_id;
                        int i9 = chatFull2.folder_id;
                        if (i8 != i9) {
                            dialog.folder_id = i9;
                            ep7Var.i5(null);
                            ep7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    }
                    int i10 = dialog.ttl_period;
                    int i11 = tL_messages_chatFull.full_chat.ttl_period;
                    if (i10 != i11) {
                        dialog.ttl_period = i11;
                        ep7Var.getNotificationCenter().k(3, new Object[0]);
                    }
                    boolean z = dialog.view_forum_as_messages;
                    boolean z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                    if (z != z2) {
                        dialog.view_forum_as_messages = z2;
                        sr7 messagesStorage = ep7Var.getMessagesStorage();
                        messagesStorage.a.b(new rq7(messagesStorage, j7, tL_messages_chatFull.full_chat.view_forum_as_messages, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                sr7 sr7Var = (sr7) this.e;
                long j9 = this.b;
                ?? r2 = this.d;
                long j10 = this.c;
                pnc pncVar = (pnc) this.f;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        sQLiteCursor2 = sr7Var.b.queryFinalized("SELECT chunk, route, cut_from, cut_to, audio_end, text, words FROM video_captions WHERE uid = ? AND mid = ? AND doc = ?", Long.valueOf(j9), Integer.valueOf((int) r2), Long.valueOf(j10));
                        while (sQLiteCursor2.next()) {
                            try {
                                jpb jpbVar = new jpb();
                                jpbVar.a = sQLiteCursor2.intValue(0);
                                jpbVar.b = sQLiteCursor2.stringValue(1);
                                jpbVar.c = sQLiteCursor2.longValue(2);
                                jpbVar.d = sQLiteCursor2.longValue(3);
                                jpbVar.e = sQLiteCursor2.longValue(4);
                                jpbVar.f = sQLiteCursor2.isNull(5) ? null : sQLiteCursor2.stringValue(5);
                                byte[] byteArrayValue = sQLiteCursor2.isNull(6) ? null : sQLiteCursor2.byteArrayValue(6);
                                if (byteArrayValue != null) {
                                    IntBuffer asIntBuffer = ByteBuffer.wrap(byteArrayValue).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
                                    int[] iArr = new int[asIntBuffer.remaining()];
                                    jpbVar.g = iArr;
                                    asIntBuffer.get(iArr);
                                }
                                arrayList.add(jpbVar);
                            } catch (Exception e2) {
                                e = e2;
                                sr7Var.p(e, true);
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
                cm.f3(new dq7(pncVar, arrayList, (byte) 4));
                return;
            case 4:
                ((sr7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
            default:
                sr7 sr7Var2 = (sr7) this.e;
                long j11 = this.b;
                int i12 = this.d;
                jpb jpbVar2 = (jpb) this.f;
                long j12 = this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = sr7Var2.b.executeFast("REPLACE INTO video_captions VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        try {
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindLong(1, j11);
                            sQLitePreparedStatement2.bindInteger(2, i12);
                            sQLitePreparedStatement2.bindInteger(3, jpbVar2.a);
                            sQLitePreparedStatement2.bindLong(4, j12);
                            sQLitePreparedStatement2.bindString(5, jpbVar2.b);
                            sQLitePreparedStatement2.bindLong(6, jpbVar2.c);
                            sQLitePreparedStatement2.bindLong(7, jpbVar2.d);
                            sQLitePreparedStatement2.bindLong(8, jpbVar2.e);
                            String str = jpbVar2.f;
                            if (str != null) {
                                sQLitePreparedStatement2.bindString(9, str);
                            } else {
                                sQLitePreparedStatement2.bindNull(9);
                            }
                            int[] iArr2 = jpbVar2.g;
                            if (iArr2 == null || iArr2.length <= 0) {
                                sQLitePreparedStatement2.bindNull(10);
                            } else {
                                ByteBuffer order = ByteBuffer.allocateDirect(iArr2.length << 2).order(ByteOrder.LITTLE_ENDIAN);
                                order.asIntBuffer().put(jpbVar2.g);
                                sQLitePreparedStatement2.bindByteBuffer(10, order);
                            }
                            sQLitePreparedStatement2.step();
                        } catch (Exception e4) {
                            e = e4;
                            sr7Var2.p(e, true);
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

    public /* synthetic */ pf2(kh0 kh0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = kh0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public /* synthetic */ pf2(ep7 ep7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = ep7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }

    public /* synthetic */ pf2(sr7 sr7Var, long j, int i, long j2, pnc pncVar) {
        this.a = (byte) 3;
        this.e = sr7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = pncVar;
    }

    public /* synthetic */ pf2(sr7 sr7Var, long j, int i, jpb jpbVar, long j2) {
        this.a = (byte) 5;
        this.e = sr7Var;
        this.b = j;
        this.d = i;
        this.f = jpbVar;
        this.c = j2;
    }
}
