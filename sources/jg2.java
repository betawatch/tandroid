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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class jg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jg2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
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
        byte b = 5;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                int i6 = this.d;
                long j2 = this.b;
                long j3 = this.c;
                c8 c8Var = (c8) this.e;
                c8 c8Var2 = (c8) this.f;
                if (wp7.w1(i6).t2(j2, j3, null)) {
                    c8Var.k(oo6.M0(2131743297, null), R.drawable.msg_unmute, null);
                    i = fqd.r6;
                    c8Var2.setVisibility(8);
                } else {
                    c8Var.k(oo6.M0(2131747940, null), R.drawable.msg_mute, null);
                    int i7 = fqd.k7;
                    c8Var2.setVisibility(0);
                    if (wp7.w1(i6).u2(j2, j3)) {
                        c8Var2.k(oo6.M0(2131744804, null), R.drawable.msg_tone_off, null);
                    } else {
                        c8Var2.k(oo6.M0(2131744802, null), R.drawable.msg_tone_on, null);
                    }
                    i = i7;
                }
                og2.c(c8Var, i);
                return;
            case 1:
                c57 c57Var = (c57) this.e;
                long j4 = this.b;
                long j5 = this.c;
                xl7 xl7Var = (xl7) this.f;
                int i8 = this.d;
                try {
                    TL_bots.BotInfo L0 = c57Var.L0(j4, j5);
                    if (L0 != null) {
                        an.h3(new ig2(c57Var, j4, j5, L0, xl7Var, i8));
                    } else if (xl7Var != null) {
                        an.h3(new o47(xl7Var, b2));
                    }
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 2:
                wp7 wp7Var = (wp7) this.e;
                long j6 = this.b;
                tjc tjcVar = (tjc) this.f;
                int i9 = this.d;
                long j7 = this.c;
                LongSparseIntArray longSparseIntArray = wp7Var.C0;
                dv6 dv6Var = wp7Var.h1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) dv6Var.f(j6);
                if (chatFull != null) {
                    c = 2;
                    i2 = 3;
                    tjcVar.full_chat.inviterId = chatFull.inviterId;
                } else {
                    c = 2;
                    i2 = 3;
                }
                dv6Var.k(j6, tjcVar.full_chat);
                long j8 = -j6;
                wp7Var.o4.O(j8);
                TLRPC.PeerNotifySettings peerNotifySettings = tjcVar.full_chat.notify_settings;
                d58 d58Var = wp7Var.getNotificationsController().k0;
                d58Var.getClass();
                if (peerNotifySettings == null) {
                    j = j8;
                } else {
                    iv3 iv3Var = Utilities.e;
                    e60 e60Var = new e60((Object) d58Var, j8, 0L, (Object) peerNotifySettings, (byte) 12);
                    j = j8;
                    iv3Var.b(e60Var);
                }
                for (int i10 = 0; i10 < tjcVar.full_chat.bot_info.size(); i10++) {
                    wp7Var.getMediaDataController().I1(j, tjcVar.full_chat.bot_info.get(i10));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j);
                if (tjcVar.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j, 1);
                        wp7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    wp7Var.getNotificationCenter().k(46, new Object[0]);
                }
                wp7Var.r.k(j6, tjcVar.full_chat.exported_invite);
                wp7Var.q1.remove(Long.valueOf(j6));
                wp7Var.u1.put(j6, System.currentTimeMillis());
                wp7Var.q4(tjcVar.users, false);
                wp7Var.j4(tjcVar.chats, false);
                if (tjcVar.full_chat.stickerset != null) {
                    wp7Var.getMediaDataController().b0(tjcVar.full_chat.stickerset);
                }
                if (tjcVar.full_chat.emojiset != null) {
                    wp7Var.getMediaDataController().b0(tjcVar.full_chat.emojiset);
                }
                q28 notificationCenter = wp7Var.getNotificationCenter();
                TLRPC.ChatFull chatFull2 = tjcVar.full_chat;
                Integer valueOf = Integer.valueOf(i9);
                Object[] objArr = new Object[4];
                objArr[0] = chatFull2;
                objArr[1] = valueOf;
                objArr[c] = Boolean.FALSE;
                objArr[i2] = Boolean.TRUE;
                notificationCenter.k(33, objArr);
                TLRPC.Dialog dialog = (TLRPC.Dialog) wp7Var.W.f(j);
                if (dialog == null) {
                    return;
                }
                TLRPC.ChatFull chatFull3 = tjcVar.full_chat;
                if ((chatFull3.flags & 2048) != 0) {
                    int i11 = dialog.folder_id;
                    int i12 = chatFull3.folder_id;
                    if (i11 != i12) {
                        dialog.folder_id = i12;
                        wp7Var.o5(null);
                        i3 = i2;
                        wp7Var.getNotificationCenter().k(i3, new Object[0]);
                        i4 = dialog.ttl_period;
                        i5 = tjcVar.full_chat.ttl_period;
                        if (i4 != i5) {
                            dialog.ttl_period = i5;
                            wp7Var.getNotificationCenter().k(i3, new Object[0]);
                        }
                        z = dialog.view_forum_as_messages;
                        z2 = tjcVar.full_chat.view_forum_as_messages;
                        if (z == z2) {
                            dialog.view_forum_as_messages = z2;
                            ms7 messagesStorage = wp7Var.getMessagesStorage();
                            messagesStorage.a.b(new ir7(messagesStorage, j7, tjcVar.full_chat.view_forum_as_messages, (byte) 1));
                            return;
                        }
                        return;
                    }
                }
                i3 = i2;
                i4 = dialog.ttl_period;
                i5 = tjcVar.full_chat.ttl_period;
                if (i4 != i5) {
                }
                z = dialog.view_forum_as_messages;
                z2 = tjcVar.full_chat.view_forum_as_messages;
                if (z == z2) {
                }
            case 3:
                ms7 ms7Var = (ms7) this.e;
                long j9 = this.b;
                ?? r2 = this.d;
                long j10 = this.c;
                n7e n7eVar = (n7e) this.f;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        sQLiteCursor2 = ms7Var.b.queryFinalized("SELECT chunk, route, cut_from, cut_to, audio_end, text, words FROM video_captions WHERE uid = ? AND mid = ? AND doc = ?", Long.valueOf(j9), Integer.valueOf((int) r2), Long.valueOf(j10));
                        while (sQLiteCursor2.next()) {
                            try {
                                eqb eqbVar = new eqb();
                                eqbVar.a = sQLiteCursor2.intValue(0);
                                eqbVar.b = sQLiteCursor2.stringValue(1);
                                eqbVar.c = sQLiteCursor2.longValue(2);
                                eqbVar.d = sQLiteCursor2.longValue(3);
                                eqbVar.e = sQLiteCursor2.longValue(4);
                                eqbVar.f = sQLiteCursor2.isNull(5) ? null : sQLiteCursor2.stringValue(5);
                                byte[] byteArrayValue = sQLiteCursor2.isNull(6) ? null : sQLiteCursor2.byteArrayValue(6);
                                if (byteArrayValue != null) {
                                    IntBuffer asIntBuffer = ByteBuffer.wrap(byteArrayValue).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
                                    int[] iArr = new int[asIntBuffer.remaining()];
                                    eqbVar.g = iArr;
                                    asIntBuffer.get(iArr);
                                }
                                arrayList.add(eqbVar);
                            } catch (Exception e2) {
                                e = e2;
                                ms7Var.p(e, true);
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
                an.h3(new qq7(n7eVar, arrayList, b));
                return;
            case 4:
                ((ms7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
            default:
                ms7 ms7Var2 = (ms7) this.e;
                long j11 = this.b;
                int i13 = this.d;
                eqb eqbVar2 = (eqb) this.f;
                long j12 = this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = ms7Var2.b.executeFast("REPLACE INTO video_captions VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                        try {
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindLong(1, j11);
                            sQLitePreparedStatement2.bindInteger(2, i13);
                            sQLitePreparedStatement2.bindInteger(3, eqbVar2.a);
                            sQLitePreparedStatement2.bindLong(4, j12);
                            sQLitePreparedStatement2.bindString(5, eqbVar2.b);
                            sQLitePreparedStatement2.bindLong(6, eqbVar2.c);
                            sQLitePreparedStatement2.bindLong(7, eqbVar2.d);
                            sQLitePreparedStatement2.bindLong(8, eqbVar2.e);
                            String str = eqbVar2.f;
                            if (str != null) {
                                sQLitePreparedStatement2.bindString(9, str);
                            } else {
                                sQLitePreparedStatement2.bindNull(9);
                            }
                            int[] iArr2 = eqbVar2.g;
                            if (iArr2 == null || iArr2.length <= 0) {
                                sQLitePreparedStatement2.bindNull(10);
                            } else {
                                ByteBuffer order = ByteBuffer.allocateDirect(iArr2.length << 2).order(ByteOrder.LITTLE_ENDIAN);
                                order.asIntBuffer().put(eqbVar2.g);
                                sQLitePreparedStatement2.bindByteBuffer(10, order);
                            }
                            sQLitePreparedStatement2.step();
                        } catch (Exception e4) {
                            e = e4;
                            ms7Var2.p(e, true);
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

    public /* synthetic */ jg2(ii0 ii0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = ii0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public /* synthetic */ jg2(wp7 wp7Var, long j, tjc tjcVar, int i, long j2) {
        this.a = (byte) 2;
        this.e = wp7Var;
        this.b = j;
        this.f = tjcVar;
        this.d = i;
        this.c = j2;
    }

    public /* synthetic */ jg2(ms7 ms7Var, long j, int i, long j2, n7e n7eVar) {
        this.a = (byte) 3;
        this.e = ms7Var;
        this.b = j;
        this.d = i;
        this.c = j2;
        this.f = n7eVar;
    }

    public /* synthetic */ jg2(ms7 ms7Var, long j, int i, eqb eqbVar, long j2) {
        this.a = (byte) 5;
        this.e = ms7Var;
        this.b = j;
        this.d = i;
        this.f = eqbVar;
        this.c = j2;
    }
}
