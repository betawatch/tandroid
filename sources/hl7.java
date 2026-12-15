// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class hl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl7 b;

    public /* synthetic */ hl7(wl7 wl7Var, byte b) {
        this.a = b;
        this.b = wl7Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0127 A[Catch: Exception -> 0x03e7, TryCatch #2 {Exception -> 0x03e7, blocks: (B:39:0x006d, B:40:0x0077, B:42:0x007d, B:45:0x0087, B:46:0x008b, B:47:0x008e, B:49:0x03de, B:52:0x0093, B:54:0x00a5, B:56:0x00ab, B:57:0x00b0, B:58:0x00bb, B:59:0x00d3, B:60:0x00e5, B:61:0x0103, B:63:0x0111, B:65:0x0117, B:66:0x011c, B:67:0x0127, B:69:0x013b, B:71:0x0141, B:73:0x0147, B:74:0x0152, B:76:0x015c, B:77:0x0171, B:78:0x01ba, B:80:0x01cb, B:81:0x01d0, B:82:0x01dc, B:84:0x01ec, B:86:0x01fa, B:87:0x0205, B:89:0x0215, B:91:0x0223, B:92:0x022e, B:93:0x0245, B:94:0x026e, B:95:0x0273, B:97:0x0288, B:98:0x0293, B:100:0x029d, B:101:0x02b7, B:103:0x02c6, B:105:0x02cc, B:106:0x02d1, B:107:0x02dc, B:108:0x02fb, B:109:0x0319, B:110:0x033c, B:112:0x0374, B:115:0x0384, B:118:0x038e, B:121:0x0398, B:122:0x039e, B:123:0x03b1, B:124:0x03c6, B:126:0x03d0, B:129:0x03e3), top: B:38:0x006d }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor = null;
        switch (this.a) {
            case 0:
                final wl7 wl7Var = this.b;
                try {
                    SQLiteCursor queryFinalized = wl7Var.b.queryFinalized("SELECT id, data FROM pending_tasks WHERE 1", new Object[0]);
                    while (queryFinalized.next()) {
                        final long longValue = queryFinalized.longValue(0);
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(1);
                        if (byteBufferValue != null) {
                            final int readInt32 = byteBufferValue.readInt32(false);
                            switch (readInt32) {
                                case 0:
                                    TLRPC.Chat TLdeserialize = TLRPC.Chat.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    if (TLdeserialize != null) {
                                        Utilities.d.b(new ew6((Object) wl7Var, (Object) TLdeserialize, longValue, (byte) 11));
                                        break;
                                    }
                                    break;
                                case 1:
                                    Utilities.d.b(new rk7(wl7Var, byteBufferValue.readInt32(false), byteBufferValue.readInt32(false), longValue));
                                    break;
                                case 2:
                                case 5:
                                case 8:
                                case 10:
                                case 14:
                                    TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                                    tL_dialog.id = byteBufferValue.readInt64(false);
                                    tL_dialog.top_message = byteBufferValue.readInt32(false);
                                    tL_dialog.read_inbox_max_id = byteBufferValue.readInt32(false);
                                    tL_dialog.read_outbox_max_id = byteBufferValue.readInt32(false);
                                    tL_dialog.unread_count = byteBufferValue.readInt32(false);
                                    tL_dialog.last_message_date = byteBufferValue.readInt32(false);
                                    tL_dialog.pts = byteBufferValue.readInt32(false);
                                    tL_dialog.flags = byteBufferValue.readInt32(false);
                                    if (readInt32 >= 5) {
                                        tL_dialog.pinned = byteBufferValue.readBool(false);
                                        tL_dialog.pinnedNum = byteBufferValue.readInt32(false);
                                    }
                                    if (readInt32 >= 8) {
                                        tL_dialog.unread_mentions_count = byteBufferValue.readInt32(false);
                                    }
                                    if (readInt32 >= 10) {
                                        tL_dialog.unread_mark = byteBufferValue.readBool(false);
                                    }
                                    if (readInt32 >= 14) {
                                        tL_dialog.folder_id = byteBufferValue.readInt32(false);
                                    }
                                    bm.f3(new og7((Object) wl7Var, (Object) tL_dialog, (Object) TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), longValue, (byte) 19));
                                    break;
                                case 3:
                                    wl7Var.getSendMessagesHelper().o0(TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), (TLRPC.TL_inputMediaGame) TLRPC.InputMedia.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), byteBufferValue.readInt64(false), longValue);
                                    break;
                                case 4:
                                    bm.f3(new lk7(wl7Var, byteBufferValue.readInt64(false), byteBufferValue.readBool(false), TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), longValue));
                                    break;
                                case 6:
                                    final long readInt322 = byteBufferValue.readInt32(false);
                                    final int readInt323 = byteBufferValue.readInt32(false);
                                    final TLRPC.InputChannel TLdeserialize2 = TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    final byte b = 0;
                                    Utilities.d.b(new Runnable() { // from class: mk7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            wl7 wl7Var2 = wl7Var;
                                            switch (b2) {
                                                case 0:
                                                    wl7Var2.getMessagesController().J0(readInt322, readInt323, longValue, TLdeserialize2);
                                                    break;
                                                default:
                                                    wl7Var2.getMessagesController().J0(readInt322, readInt323, longValue, TLdeserialize2);
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 7:
                                    final long readInt324 = byteBufferValue.readInt32(false);
                                    int readInt325 = byteBufferValue.readInt32(false);
                                    final TLMethod TLdeserialize3 = TLRPC.TL_messages_deleteMessages.TLdeserialize(byteBufferValue, readInt325, false);
                                    if (TLdeserialize3 == null) {
                                        TLdeserialize3 = TLRPC.TL_channels_deleteMessages.TLdeserialize(byteBufferValue, readInt325, false);
                                    }
                                    if (TLdeserialize3 == null) {
                                        wl7Var.t1(longValue);
                                        break;
                                    } else {
                                        final byte b2 = 0;
                                        bm.f3(new Runnable() { // from class: nk7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                wl7 wl7Var2 = wl7Var;
                                                switch (b3) {
                                                    case 0:
                                                        wl7Var2.getMessagesController().Y(null, null, null, -readInt324, true, 0, false, longValue, TLdeserialize3, 0);
                                                        break;
                                                    default:
                                                        wl7Var2.getMessagesController().Y(null, null, null, readInt324, true, 0, false, longValue, TLdeserialize3, 0);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                case 9:
                                    bm.f3(new w40((Object) wl7Var, byteBufferValue.readInt64(false), (TLObject) TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), longValue, (byte) 10));
                                    break;
                                case 11:
                                    int readInt326 = byteBufferValue.readInt32(false);
                                    long readInt327 = byteBufferValue.readInt32(false);
                                    bm.f3(new ek7(wl7Var, readInt327, readInt326, readInt327 != 0 ? TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false) : null, byteBufferValue.readInt32(false), longValue));
                                    break;
                                case 12:
                                case 19:
                                case 20:
                                    wl7Var.t1(longValue);
                                    break;
                                case 13:
                                    final long readInt64 = byteBufferValue.readInt64(false);
                                    final boolean readBool = byteBufferValue.readBool(false);
                                    final int readInt328 = byteBufferValue.readInt32(false);
                                    final int readInt329 = byteBufferValue.readInt32(false);
                                    final boolean readBool2 = byteBufferValue.readBool(false);
                                    final TLRPC.InputPeer TLdeserialize4 = TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    bm.f3(new Runnable() { // from class: gk7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            long j = longValue;
                                            ij7 messagesController = wl7.this.getMessagesController();
                                            long j2 = readInt64;
                                            boolean z = readBool;
                                            messagesController.W(j2, z ? 1 : 0, readInt328, readInt329, readBool2, TLdeserialize4, j);
                                        }
                                    });
                                    break;
                                case 15:
                                    final TLRPC.InputPeer TLdeserialize5 = TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    final byte b3 = 0;
                                    Utilities.d.b(new Runnable() { // from class: hk7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            long j = longValue;
                                            TLRPC.InputPeer inputPeer = TLdeserialize5;
                                            wl7 wl7Var2 = wl7Var;
                                            switch (b4) {
                                                case 0:
                                                    wl7Var2.getMessagesController().n3(inputPeer, j);
                                                    break;
                                                default:
                                                    wl7Var2.getMessagesController().o4(inputPeer, j);
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 16:
                                    int readInt3210 = byteBufferValue.readInt32(false);
                                    int readInt3211 = byteBufferValue.readInt32(false);
                                    ArrayList arrayList = new ArrayList();
                                    for (int i = 0; i < readInt3211; i++) {
                                        arrayList.add(TLRPC.InputDialogPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                                    }
                                    bm.f3(new ik7(wl7Var, readInt3210, arrayList, longValue, (byte) 0));
                                    break;
                                case 17:
                                    int readInt3212 = byteBufferValue.readInt32(false);
                                    int readInt3213 = byteBufferValue.readInt32(false);
                                    ArrayList arrayList2 = new ArrayList();
                                    for (int i2 = 0; i2 < readInt3213; i2++) {
                                        arrayList2.add(TLRPC.TL_inputFolderPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                                    }
                                    bm.f3(new ik7(wl7Var, readInt3212, arrayList2, longValue, (byte) 1));
                                    break;
                                case 18:
                                    long readInt642 = byteBufferValue.readInt64(false);
                                    byteBufferValue.readInt32(false);
                                    TLRPC.TL_messages_deleteScheduledMessages TLdeserialize6 = TLRPC.TL_messages_deleteScheduledMessages.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    if (TLdeserialize6 == null) {
                                        wl7Var.t1(longValue);
                                        break;
                                    } else {
                                        bm.f3(new w40((Object) wl7Var, readInt642, longValue, (Object) TLdeserialize6, (byte) 9));
                                        break;
                                    }
                                case 21:
                                    qxb qxbVar = new qxb();
                                    byteBufferValue.readInt64(false);
                                    qxbVar.i = byteBufferValue.readBool(false);
                                    qxbVar.j = byteBufferValue.readBool(false);
                                    qxbVar.d = byteBufferValue.readInt32(false);
                                    qxbVar.e = byteBufferValue.readInt32(false);
                                    qxbVar.h = byteBufferValue.readInt32(false);
                                    qxbVar.k = (float) byteBufferValue.readDouble(false);
                                    boolean readBool3 = byteBufferValue.readBool(false);
                                    qxbVar.c = byteBufferValue.readString(false);
                                    qxbVar.b = byteBufferValue.readString(false);
                                    bm.f3(new v71((zg0) wl7Var, (Object) qxbVar, readBool3, longValue, (byte) 8));
                                    break;
                                case 22:
                                    final TLRPC.InputPeer TLdeserialize7 = TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    final byte b4 = 1;
                                    bm.f3(new Runnable() { // from class: hk7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            long j = longValue;
                                            TLRPC.InputPeer inputPeer = TLdeserialize7;
                                            wl7 wl7Var2 = wl7Var;
                                            switch (b42) {
                                                case 0:
                                                    wl7Var2.getMessagesController().n3(inputPeer, j);
                                                    break;
                                                default:
                                                    wl7Var2.getMessagesController().o4(inputPeer, j);
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 23:
                                    final long readInt643 = byteBufferValue.readInt64(false);
                                    final int readInt3214 = byteBufferValue.readInt32(false);
                                    final int readInt3215 = byteBufferValue.readInt32(false);
                                    final TLRPC.InputChannel TLdeserialize8 = (!ri3.B(readInt643) && ri3.y(readInt643) && byteBufferValue.hasRemaining()) ? TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false) : null;
                                    bm.f3(new Runnable() { // from class: fk7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            wl7.this.getMessagesController().y3(readInt643, readInt3214, TLdeserialize8, readInt3215, longValue, readInt32 == 23);
                                        }
                                    });
                                    break;
                                case 24:
                                    final long readInt644 = byteBufferValue.readInt64(false);
                                    int readInt3216 = byteBufferValue.readInt32(false);
                                    final TLMethod TLdeserialize9 = TLRPC.TL_messages_deleteMessages.TLdeserialize(byteBufferValue, readInt3216, false);
                                    if (TLdeserialize9 == null) {
                                        TLdeserialize9 = TLRPC.TL_channels_deleteMessages.TLdeserialize(byteBufferValue, readInt3216, false);
                                    }
                                    if (TLdeserialize9 == null) {
                                        wl7Var.t1(longValue);
                                        break;
                                    } else {
                                        final byte b5 = 1;
                                        bm.f3(new Runnable() { // from class: nk7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b5;
                                                wl7 wl7Var2 = wl7Var;
                                                switch (b32) {
                                                    case 0:
                                                        wl7Var2.getMessagesController().Y(null, null, null, -readInt644, true, 0, false, longValue, TLdeserialize9, 0);
                                                        break;
                                                    default:
                                                        wl7Var2.getMessagesController().Y(null, null, null, readInt644, true, 0, false, longValue, TLdeserialize9, 0);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                case 25:
                                    final long readInt645 = byteBufferValue.readInt64(false);
                                    final int readInt3217 = byteBufferValue.readInt32(false);
                                    final TLRPC.InputChannel TLdeserialize10 = TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    final byte b6 = 1;
                                    Utilities.d.b(new Runnable() { // from class: mk7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b22 = b6;
                                            wl7 wl7Var2 = wl7Var;
                                            switch (b22) {
                                                case 0:
                                                    wl7Var2.getMessagesController().J0(readInt645, readInt3217, longValue, TLdeserialize10);
                                                    break;
                                                default:
                                                    wl7Var2.getMessagesController().J0(readInt645, readInt3217, longValue, TLdeserialize10);
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    switch (readInt32) {
                                        case ov7.k1 /* 100 */:
                                            final int readInt3218 = byteBufferValue.readInt32(false);
                                            final boolean readBool4 = byteBufferValue.readBool(false);
                                            bm.f3(new Runnable() { // from class: jk7
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    wl7.this.getSecretChatHelper().e(readInt3218, longValue, readBool4);
                                                }
                                            });
                                            break;
                                        case ov7.m1 /* 102 */:
                                            bm.f3(new rk7(wl7Var, longValue, byteBufferValue.readInt64(false), byteBufferValue.readInt32(false), (byte) 3));
                                            break;
                                        case ov7.n1 /* 103 */:
                                            long readInt646 = byteBufferValue.readInt64(false);
                                            int readInt3219 = byteBufferValue.readInt32(false);
                                            int readInt3220 = byteBufferValue.readInt32(false);
                                            Object TLdeserialize11 = TLRPC.TL_messages_deleteMessages.TLdeserialize(byteBufferValue, readInt3220, false);
                                            if (TLdeserialize11 == null) {
                                                TLdeserialize11 = TLRPC.TL_channels_deleteMessages.TLdeserialize(byteBufferValue, readInt3220, false);
                                            }
                                            if (TLdeserialize11 == null) {
                                                wl7Var.t1(longValue);
                                                break;
                                            } else {
                                                bm.f3(new me2(wl7Var, readInt646, longValue, TLdeserialize11, readInt3219, (byte) 3));
                                                break;
                                            }
                                    }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                    return;
                } catch (Exception e) {
                    wl7Var.p(e, true);
                    return;
                }
            case 1:
                wl7 wl7Var2 = this.b;
                try {
                    try {
                        sQLiteCursor = wl7Var2.b.queryFinalized("SELECT data FROM wallpapers2 WHERE 1 ORDER BY num ASC", new Object[0]);
                        ArrayList arrayList3 = new ArrayList();
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue2 = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue2 != null) {
                                TLRPC.WallPaper TLdeserialize12 = TLRPC.WallPaper.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                byteBufferValue2.reuse();
                                if (TLdeserialize12 != null) {
                                    arrayList3.add(TLdeserialize12);
                                }
                            }
                        }
                        bm.f3(new nf(arrayList3, (byte) 7));
                    } catch (Exception e2) {
                        wl7Var2.p(e2, true);
                        if (sQLiteCursor == null) {
                            return;
                        }
                    }
                    sQLiteCursor.dispose();
                    return;
                } catch (Throwable th) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
            case 2:
                this.b.getNotificationCenter().k(81, new Object[0]);
                return;
            default:
                this.b.getMessagesController().X0();
                return;
        }
    }
}
