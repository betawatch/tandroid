// default package

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tlgen.TLMethod_channels_deleteMessages;
import org.telegram.tlgen.TLMethod_messages_deleteMessages;
import org.telegram.tlgen.TLMethod_messages_deleteScheduledMessages;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ns7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ et7 b;

    public /* synthetic */ ns7(et7 et7Var, byte b) {
        this.a = b;
        this.b = et7Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf A[Catch: Exception -> 0x037b, TryCatch #0 {Exception -> 0x037b, blocks: (B:3:0x0005, B:4:0x0010, B:6:0x0016, B:9:0x0020, B:10:0x0025, B:11:0x0028, B:13:0x0372, B:16:0x002d, B:18:0x003f, B:20:0x0045, B:21:0x004a, B:22:0x0055, B:23:0x006b, B:24:0x007d, B:25:0x009b, B:27:0x00a9, B:29:0x00af, B:30:0x00b4, B:31:0x00bf, B:33:0x00d3, B:35:0x00d9, B:37:0x00df, B:38:0x00e7, B:39:0x00f2, B:40:0x0107, B:41:0x0150, B:43:0x0161, B:44:0x0166, B:45:0x0172, B:47:0x0182, B:49:0x0190, B:50:0x019b, B:52:0x01ab, B:54:0x01b9, B:55:0x01c4, B:56:0x01db, B:57:0x0204, B:58:0x0209, B:60:0x021e, B:61:0x0226, B:62:0x0231, B:63:0x024b, B:65:0x025a, B:67:0x0260, B:68:0x0265, B:69:0x0270, B:70:0x028f, B:71:0x02ad, B:72:0x02d0, B:74:0x0308, B:77:0x0318, B:80:0x0322, B:83:0x032c, B:84:0x0332, B:85:0x0345, B:86:0x035a, B:88:0x0364, B:91:0x0377), top: B:2:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        final et7 et7Var = this.b;
        try {
            SQLiteCursor queryFinalized = et7Var.b.queryFinalized("SELECT id, data FROM pending_tasks WHERE 1", new Object[0]);
            while (queryFinalized.next()) {
                final long longValue = queryFinalized.longValue(0);
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(1);
                if (byteBufferValue != null) {
                    final int readInt32 = byteBufferValue.readInt32(false);
                    switch (readInt32) {
                        case 0:
                            TLRPC.Chat TLdeserialize = TLRPC.Chat.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                Utilities.d.b(new gp6((Object) et7Var, (Object) TLdeserialize, longValue, (byte) 14));
                                break;
                            }
                            break;
                        case 1:
                            Utilities.d.b(new wr7(et7Var, byteBufferValue.readInt32(false), byteBufferValue.readInt32(false), longValue));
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
                            cn.g3(new qn7((Object) et7Var, (Object) tL_dialog, (Object) TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), longValue, (byte) 20));
                            break;
                        case 3:
                            et7Var.getSendMessagesHelper().o0(TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), (TLRPC.TL_inputMediaGame) TLRPC.InputMedia.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), byteBufferValue.readInt64(false), longValue);
                            break;
                        case 4:
                            cn.g3(new yr7(et7Var, byteBufferValue.readInt64(false), byteBufferValue.readBool(false), TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), longValue));
                            break;
                        case 6:
                            final long readInt322 = byteBufferValue.readInt32(false);
                            final int readInt323 = byteBufferValue.readInt32(false);
                            final TLRPC.InputChannel TLdeserialize2 = TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b = 0;
                            Utilities.d.b(new Runnable() { // from class: zr7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b2 = b;
                                    et7 et7Var2 = et7Var;
                                    switch (b2) {
                                        case 0:
                                            et7Var2.getMessagesController().K0(readInt322, readInt323, longValue, TLdeserialize2);
                                            break;
                                        default:
                                            et7Var2.getMessagesController().K0(readInt322, readInt323, longValue, TLdeserialize2);
                                            break;
                                    }
                                }
                            });
                            break;
                        case 7:
                            final long readInt324 = byteBufferValue.readInt32(false);
                            int readInt325 = byteBufferValue.readInt32(false);
                            final TLMethod TLdeserialize3 = TLMethod_messages_deleteMessages.TLdeserialize(byteBufferValue, readInt325, false);
                            if (TLdeserialize3 == null) {
                                TLdeserialize3 = TLMethod_channels_deleteMessages.TLdeserialize(byteBufferValue, readInt325, false);
                            }
                            if (TLdeserialize3 == null) {
                                et7Var.u1(longValue);
                                break;
                            } else {
                                final byte b2 = 0;
                                cn.g3(new Runnable() { // from class: as7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        et7 et7Var2 = et7Var;
                                        switch (b3) {
                                            case 0:
                                                et7Var2.getMessagesController().Y(null, null, null, -readInt324, true, 0, false, longValue, TLdeserialize3, 0);
                                                break;
                                            default:
                                                et7Var2.getMessagesController().Y(null, null, null, readInt324, true, 0, false, longValue, TLdeserialize3, 0);
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        case 9:
                            cn.g3(new g60((Object) et7Var, byteBufferValue.readInt64(false), (TLObject) TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), longValue, (byte) 10));
                            break;
                        case 11:
                            int readInt326 = byteBufferValue.readInt32(false);
                            long readInt327 = byteBufferValue.readInt32(false);
                            cn.g3(new or7(et7Var, readInt327, readInt326, readInt327 != 0 ? TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false) : null, byteBufferValue.readInt32(false), longValue));
                            break;
                        case 12:
                        case 19:
                        case 20:
                            et7Var.u1(longValue);
                            break;
                        case 13:
                            final long readInt64 = byteBufferValue.readInt64(false);
                            final boolean readBool = byteBufferValue.readBool(false);
                            final int readInt328 = byteBufferValue.readInt32(false);
                            final int readInt329 = byteBufferValue.readInt32(false);
                            final boolean readBool2 = byteBufferValue.readBool(false);
                            final TLRPC.InputPeer TLdeserialize4 = TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            cn.g3(new Runnable() { // from class: tr7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    long j = longValue;
                                    pq7 messagesController = et7.this.getMessagesController();
                                    long j2 = readInt64;
                                    boolean z = readBool;
                                    messagesController.W(j2, z ? 1 : 0, readInt328, readInt329, readBool2, TLdeserialize4, j);
                                }
                            });
                            break;
                        case 15:
                            final TLRPC.InputPeer TLdeserialize5 = TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b3 = 0;
                            Utilities.d.b(new Runnable() { // from class: ur7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    long j = longValue;
                                    TLRPC.InputPeer inputPeer = TLdeserialize5;
                                    et7 et7Var2 = et7Var;
                                    switch (b4) {
                                        case 0:
                                            et7Var2.getMessagesController().r3(inputPeer, j);
                                            break;
                                        default:
                                            et7Var2.getMessagesController().s4(inputPeer, j);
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
                            cn.g3(new vr7(et7Var, readInt3210, arrayList, longValue, (byte) 0));
                            break;
                        case 17:
                            int readInt3212 = byteBufferValue.readInt32(false);
                            int readInt3213 = byteBufferValue.readInt32(false);
                            ArrayList arrayList2 = new ArrayList();
                            for (int i2 = 0; i2 < readInt3213; i2++) {
                                arrayList2.add(TLRPC.TL_inputFolderPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                            }
                            cn.g3(new vr7(et7Var, readInt3212, arrayList2, longValue, (byte) 1));
                            break;
                        case 18:
                            long readInt642 = byteBufferValue.readInt64(false);
                            byteBufferValue.readInt32(false);
                            TLMethod_messages_deleteScheduledMessages TLdeserialize6 = TLMethod_messages_deleteScheduledMessages.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize6 == null) {
                                et7Var.u1(longValue);
                                break;
                            } else {
                                cn.g3(new g60((Object) et7Var, readInt642, longValue, (Object) TLdeserialize6, (byte) 9));
                                break;
                            }
                        case 21:
                            g8c g8cVar = new g8c();
                            byteBufferValue.readInt64(false);
                            g8cVar.i = byteBufferValue.readBool(false);
                            g8cVar.j = byteBufferValue.readBool(false);
                            g8cVar.d = byteBufferValue.readInt32(false);
                            g8cVar.e = byteBufferValue.readInt32(false);
                            g8cVar.h = byteBufferValue.readInt32(false);
                            g8cVar.k = (float) byteBufferValue.readDouble(false);
                            boolean readBool3 = byteBufferValue.readBool(false);
                            g8cVar.c = byteBufferValue.readString(false);
                            g8cVar.b = byteBufferValue.readString(false);
                            cn.g3(new m91((li0) et7Var, (Object) g8cVar, readBool3, longValue, (byte) 8));
                            break;
                        case 22:
                            final TLRPC.InputPeer TLdeserialize7 = TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b4 = 1;
                            cn.g3(new Runnable() { // from class: ur7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b4;
                                    long j = longValue;
                                    TLRPC.InputPeer inputPeer = TLdeserialize7;
                                    et7 et7Var2 = et7Var;
                                    switch (b42) {
                                        case 0:
                                            et7Var2.getMessagesController().r3(inputPeer, j);
                                            break;
                                        default:
                                            et7Var2.getMessagesController().s4(inputPeer, j);
                                            break;
                                    }
                                }
                            });
                            break;
                        case 23:
                            final long readInt643 = byteBufferValue.readInt64(false);
                            final int readInt3214 = byteBufferValue.readInt32(false);
                            final int readInt3215 = byteBufferValue.readInt32(false);
                            if (!km3.B(readInt643) && km3.y(readInt643) && byteBufferValue.hasRemaining()) {
                                r0 = TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            }
                            final TLRPC.InputChannel inputChannel = r0;
                            cn.g3(new Runnable() { // from class: sr7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    et7.this.getMessagesController().C3(readInt643, readInt3214, inputChannel, readInt3215, longValue, readInt32 == 23);
                                }
                            });
                            break;
                        case 24:
                            final long readInt644 = byteBufferValue.readInt64(false);
                            int readInt3216 = byteBufferValue.readInt32(false);
                            final TLMethod TLdeserialize8 = TLMethod_messages_deleteMessages.TLdeserialize(byteBufferValue, readInt3216, false);
                            if (TLdeserialize8 == null) {
                                TLdeserialize8 = TLMethod_channels_deleteMessages.TLdeserialize(byteBufferValue, readInt3216, false);
                            }
                            if (TLdeserialize8 == null) {
                                et7Var.u1(longValue);
                                break;
                            } else {
                                final byte b5 = 1;
                                cn.g3(new Runnable() { // from class: as7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b5;
                                        et7 et7Var2 = et7Var;
                                        switch (b32) {
                                            case 0:
                                                et7Var2.getMessagesController().Y(null, null, null, -readInt644, true, 0, false, longValue, TLdeserialize8, 0);
                                                break;
                                            default:
                                                et7Var2.getMessagesController().Y(null, null, null, readInt644, true, 0, false, longValue, TLdeserialize8, 0);
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        case 25:
                            final long readInt645 = byteBufferValue.readInt64(false);
                            final int readInt3217 = byteBufferValue.readInt32(false);
                            final TLRPC.InputChannel TLdeserialize9 = TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b6 = 1;
                            Utilities.d.b(new Runnable() { // from class: zr7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b22 = b6;
                                    et7 et7Var2 = et7Var;
                                    switch (b22) {
                                        case 0:
                                            et7Var2.getMessagesController().K0(readInt645, readInt3217, longValue, TLdeserialize9);
                                            break;
                                        default:
                                            et7Var2.getMessagesController().K0(readInt645, readInt3217, longValue, TLdeserialize9);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            switch (readInt32) {
                                case j38.k1 /* 100 */:
                                    final int readInt3218 = byteBufferValue.readInt32(false);
                                    final boolean readBool4 = byteBufferValue.readBool(false);
                                    cn.g3(new Runnable() { // from class: xr7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            et7.this.getSecretChatHelper().e(readInt3218, longValue, readBool4);
                                        }
                                    });
                                    break;
                                case j38.m1 /* 102 */:
                                    cn.g3(new wr7(et7Var, longValue, byteBufferValue.readInt64(false), byteBufferValue.readInt32(false), (byte) 3));
                                    break;
                                case j38.n1 /* 103 */:
                                    long readInt646 = byteBufferValue.readInt64(false);
                                    int readInt3219 = byteBufferValue.readInt32(false);
                                    int readInt3220 = byteBufferValue.readInt32(false);
                                    Object TLdeserialize10 = TLMethod_messages_deleteMessages.TLdeserialize(byteBufferValue, readInt3220, false);
                                    if (TLdeserialize10 == null) {
                                        TLdeserialize10 = TLMethod_channels_deleteMessages.TLdeserialize(byteBufferValue, readInt3220, false);
                                    }
                                    if (TLdeserialize10 == null) {
                                        et7Var.u1(longValue);
                                        break;
                                    } else {
                                        cn.g3(new tg2(et7Var, readInt646, longValue, TLdeserialize10, readInt3219, (byte) 4));
                                        break;
                                    }
                            }
                    }
                    byteBufferValue.reuse();
                }
            }
            queryFinalized.dispose();
        } catch (Exception e) {
            et7Var.p(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Type inference failed for: r10v4, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v36, types: [int] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r4v31, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v18 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        boolean z;
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z2;
        ?? r4;
        SQLiteCursor sQLiteCursor2;
        boolean z3 = true;
        byte b = 7;
        ?? r5 = 0;
        switch (this.a) {
            case 0:
                et7 et7Var = this.b;
                try {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    SparseArray sparseArray = new SparseArray();
                    arrayList.add(Long.valueOf(et7Var.getUserConfig().e()));
                    ?? queryFinalized = et7Var.b.queryFinalized("SELECT id, ord, unread_count, flags, title, color, entities, noanimate FROM dialog_filter WHERE 1", new Object[0]);
                    boolean z4 = false;
                    boolean z5 = false;
                    while (queryFinalized.next()) {
                        try {
                            try {
                                vp7 vp7Var = new vp7();
                                vp7Var.a = queryFinalized.intValue(r5);
                                vp7Var.f = queryFinalized.intValue(z3 ? 1 : 0);
                                vp7Var.d = -1;
                                vp7Var.e = -1;
                                vp7Var.g = queryFinalized.intValue(3);
                                vp7Var.b = queryFinalized.stringValue(4);
                                vp7Var.m = queryFinalized.intValue(5);
                                vp7Var.c = new ArrayList();
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(6);
                                if (byteBufferValue != null) {
                                    try {
                                        vp7Var.c = Vector.deserialize(byteBufferValue, new oc7((byte) 28), (boolean) r5);
                                        byteBufferValue.reuse();
                                    } catch (Exception e) {
                                        e = e;
                                        sQLiteCursor = queryFinalized;
                                        z = z3;
                                        sQLitePreparedStatement = null;
                                        z2 = z;
                                        try {
                                            et7Var.p(e, z2);
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            if (sQLitePreparedStatement == null) {
                                                sQLitePreparedStatement.dispose();
                                                return;
                                            }
                                            return;
                                        } catch (Throwable th) {
                                            th = th;
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            if (sQLitePreparedStatement != null) {
                                                sQLitePreparedStatement.dispose();
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                vp7Var.n = queryFinalized.intValue(7) == z3 ? z3 ? 1 : 0 : r5;
                                et7Var.L.add(vp7Var);
                                et7Var.M.put(vp7Var.a, vp7Var);
                                sparseArray.put(vp7Var.a, vp7Var);
                                boolean z6 = z5;
                                if (vp7Var.e < 0) {
                                    z6 = z3 ? 1 : 0;
                                }
                                int i = r5;
                                boolean z7 = z3;
                                int i2 = r5;
                                while (i < 2) {
                                    SQLiteDatabase sQLiteDatabase = et7Var.b;
                                    if (i == 0) {
                                        r4 = sQLiteDatabase.queryFinalized("SELECT peer, pin FROM dialog_filter_pin_v2 WHERE id = " + vp7Var.a, new Object[i2]);
                                    } else {
                                        r4 = sQLiteDatabase.queryFinalized("SELECT peer FROM dialog_filter_ep WHERE id = " + vp7Var.a, new Object[i2]);
                                    }
                                    while (r4.next()) {
                                        long longValue = r4.longValue(i2);
                                        if (i == 0) {
                                            ?? r2 = z7;
                                            if (!km3.B(longValue)) {
                                                vp7Var.h.add(Long.valueOf(longValue));
                                                r2 = 1;
                                            }
                                            int intValue = r4.intValue(r2);
                                            if (intValue != Integer.MIN_VALUE) {
                                                vp7Var.j.put(longValue, intValue);
                                                if (!arrayList4.contains(Long.valueOf(longValue))) {
                                                    arrayList4.add(Long.valueOf(longValue));
                                                }
                                            }
                                        } else if (!km3.B(longValue)) {
                                            vp7Var.i.add(Long.valueOf(longValue));
                                        }
                                        if (km3.y(longValue)) {
                                            long j = -longValue;
                                            if (!arrayList2.contains(Long.valueOf(j))) {
                                                arrayList2.add(Long.valueOf(j));
                                            }
                                        } else if (!km3.D(longValue)) {
                                            int i3 = (int) (longValue & 4294967295L);
                                            if (!arrayList3.contains(Integer.valueOf(i3))) {
                                                arrayList3.add(Integer.valueOf(i3));
                                            }
                                        } else if (!arrayList.contains(Long.valueOf(longValue))) {
                                            arrayList.add(Long.valueOf(longValue));
                                        }
                                        z7 = true;
                                        i2 = 0;
                                    }
                                    r4.dispose();
                                    i++;
                                    z7 = true;
                                    i2 = 0;
                                }
                                if (vp7Var.a == 0) {
                                    z4 = true;
                                }
                                z3 = true;
                                r5 = 0;
                                z5 = z6;
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = queryFinalized;
                                z = true;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteCursor = queryFinalized;
                            sQLitePreparedStatement = null;
                            if (sQLiteCursor != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    queryFinalized.dispose();
                    if (!z4) {
                        vp7 vp7Var2 = new vp7();
                        vp7Var2.a = 0;
                        vp7Var2.f = 0;
                        vp7Var2.m = -1;
                        vp7Var2.b = "ALL_CHATS";
                        int i4 = 0;
                        while (true) {
                            int size = et7Var.L.size();
                            ArrayList arrayList5 = et7Var.L;
                            if (i4 < size) {
                                ((vp7) arrayList5.get(i4)).f++;
                                i4++;
                            } else {
                                arrayList5.add(vp7Var2);
                                et7Var.M.put(vp7Var2.a, vp7Var2);
                                sparseArray.put(vp7Var2.a, vp7Var2);
                                SQLitePreparedStatement executeFast = et7Var.b.executeFast("REPLACE INTO dialog_filter VALUES(?, ?, ?, ?, ?, ?, ?, ?)");
                                try {
                                    executeFast.bindInteger(1, vp7Var2.a);
                                    executeFast.bindInteger(2, vp7Var2.f);
                                    executeFast.bindInteger(3, vp7Var2.d);
                                    executeFast.bindInteger(4, vp7Var2.g);
                                    executeFast.bindString(5, vp7Var2.b);
                                    executeFast.bindInteger(6, vp7Var2.m);
                                    Vector vector = new Vector(new oc7((byte) 28));
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(vector.getObjectSize());
                                    vector.serializeToStream(nativeByteBuffer);
                                    executeFast.bindByteBuffer(7, nativeByteBuffer);
                                    executeFast.bindInteger(8, vp7Var2.n ? 1 : 0);
                                    executeFast.stepThis().dispose();
                                    nativeByteBuffer.reuse();
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLitePreparedStatement = executeFast;
                                    z2 = true;
                                    sQLiteCursor = null;
                                    et7Var.p(e, z2);
                                    if (sQLiteCursor != null) {
                                    }
                                    if (sQLitePreparedStatement == null) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    sQLitePreparedStatement = executeFast;
                                    sQLiteCursor = null;
                                    if (sQLiteCursor != null) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    throw th;
                                }
                            }
                        }
                    }
                    Collections.sort(et7Var.L, new jm6((byte) 26));
                    if (z5) {
                        et7Var.i(true);
                    }
                    TLRPC.TL_messages_dialogs J0 = !arrayList4.isEmpty() ? et7Var.J0(arrayList, arrayList2, arrayList3, TextUtils.join(",", arrayList4)) : new TLRPC.TL_messages_dialogs();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        et7Var.V(TextUtils.join(",", arrayList3), arrayList8, arrayList);
                    }
                    if (!arrayList.isEmpty()) {
                        et7Var.m0(arrayList, arrayList6, false);
                    }
                    if (!arrayList2.isEmpty()) {
                        et7Var.R(TextUtils.join(",", arrayList2), arrayList7);
                    }
                    pq7 messagesController = et7Var.getMessagesController();
                    ArrayList arrayList9 = new ArrayList(et7Var.L);
                    messagesController.getClass();
                    Utilities.d.b(new jo7(messagesController, J0, arrayList8, null, 0, arrayList9, arrayList6, arrayList7, null));
                    return;
                } catch (Exception e4) {
                    e = e4;
                    z = true;
                    sQLiteCursor = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteCursor = null;
                }
            case 1:
                a();
                return;
            case 2:
                et7 et7Var2 = this.b;
                try {
                    sQLiteCursor2 = et7Var2.b.queryFinalized("SELECT data FROM wallpapers2 WHERE 1 ORDER BY num ASC", new Object[0]);
                    try {
                        try {
                            ArrayList arrayList10 = new ArrayList();
                            while (sQLiteCursor2.next()) {
                                NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    TLRPC.WallPaper TLdeserialize = TLRPC.WallPaper.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                    if (TLdeserialize != null) {
                                        arrayList10.add(TLdeserialize);
                                    }
                                }
                            }
                            cn.g3(new og(arrayList10, b));
                        } catch (Exception e5) {
                            e = e5;
                            et7Var2.p(e, true);
                            if (sQLiteCursor2 == null) {
                                return;
                            }
                            sQLiteCursor2.dispose();
                            return;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    sQLiteCursor2 = null;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor2 = null;
                    if (sQLiteCursor2 != null) {
                    }
                    throw th;
                }
                sQLiteCursor2.dispose();
                return;
            default:
                this.b.getNotificationCenter().k(81, new Object[0]);
                return;
        }
    }
}
