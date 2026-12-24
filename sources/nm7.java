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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class nm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en7 b;

    public /* synthetic */ nm7(en7 en7Var, byte b) {
        this.a = b;
        this.b = en7Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf A[Catch: Exception -> 0x037b, TryCatch #0 {Exception -> 0x037b, blocks: (B:3:0x0005, B:4:0x0010, B:6:0x0016, B:9:0x0020, B:10:0x0025, B:11:0x0028, B:13:0x0372, B:16:0x002d, B:18:0x003f, B:20:0x0045, B:21:0x004a, B:22:0x0055, B:23:0x006b, B:24:0x007d, B:25:0x009b, B:27:0x00a9, B:29:0x00af, B:30:0x00b4, B:31:0x00bf, B:33:0x00d3, B:35:0x00d9, B:37:0x00df, B:38:0x00e7, B:39:0x00f2, B:40:0x0107, B:41:0x0150, B:43:0x0161, B:44:0x0166, B:45:0x0172, B:47:0x0182, B:49:0x0190, B:50:0x019b, B:52:0x01ab, B:54:0x01b9, B:55:0x01c4, B:56:0x01db, B:57:0x0204, B:58:0x0209, B:60:0x021e, B:61:0x0226, B:62:0x0231, B:63:0x024b, B:65:0x025a, B:67:0x0260, B:68:0x0265, B:69:0x0270, B:70:0x028f, B:71:0x02ad, B:72:0x02d0, B:74:0x0308, B:77:0x0318, B:80:0x0322, B:83:0x032c, B:84:0x0332, B:85:0x0345, B:86:0x035a, B:88:0x0364, B:91:0x0377), top: B:2:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        final en7 en7Var = this.b;
        try {
            SQLiteCursor queryFinalized = en7Var.b.queryFinalized("SELECT id, data FROM pending_tasks WHERE 1", new Object[0]);
            while (queryFinalized.next()) {
                final long longValue = queryFinalized.longValue(0);
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(1);
                if (byteBufferValue != null) {
                    final int readInt32 = byteBufferValue.readInt32(false);
                    switch (readInt32) {
                        case 0:
                            TLRPC.Chat TLdeserialize = TLRPC.Chat.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                Utilities.d.b(new kx6((Object) en7Var, (Object) TLdeserialize, longValue, (byte) 12));
                                break;
                            }
                            break;
                        case 1:
                            Utilities.d.b(new vl7(en7Var, byteBufferValue.readInt32(false), byteBufferValue.readInt32(false), longValue));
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
                            bm.g3(new ph7((Object) en7Var, (Object) tL_dialog, (Object) TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), longValue, (byte) 20));
                            break;
                        case 3:
                            en7Var.getSendMessagesHelper().o0(TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), (TLRPC.TL_inputMediaGame) TLRPC.InputMedia.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), byteBufferValue.readInt64(false), longValue);
                            break;
                        case 4:
                            bm.g3(new xl7(en7Var, byteBufferValue.readInt64(false), byteBufferValue.readBool(false), TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), longValue));
                            break;
                        case 6:
                            final long readInt322 = byteBufferValue.readInt32(false);
                            final int readInt323 = byteBufferValue.readInt32(false);
                            final TLRPC.InputChannel TLdeserialize2 = TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b = 0;
                            Utilities.d.b(new Runnable() { // from class: yl7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b2 = b;
                                    en7 en7Var2 = en7Var;
                                    switch (b2) {
                                        case 0:
                                            en7Var2.getMessagesController().J0(readInt322, readInt323, longValue, TLdeserialize2);
                                            break;
                                        default:
                                            en7Var2.getMessagesController().J0(readInt322, readInt323, longValue, TLdeserialize2);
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
                                en7Var.u1(longValue);
                                break;
                            } else {
                                final byte b2 = 0;
                                bm.g3(new Runnable() { // from class: zl7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        en7 en7Var2 = en7Var;
                                        switch (b3) {
                                            case 0:
                                                en7Var2.getMessagesController().Y(null, null, null, -readInt324, true, 0, false, longValue, TLdeserialize3, 0);
                                                break;
                                            default:
                                                en7Var2.getMessagesController().Y(null, null, null, readInt324, true, 0, false, longValue, TLdeserialize3, 0);
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        case 9:
                            bm.g3(new w40((Object) en7Var, byteBufferValue.readInt64(false), (TLObject) TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), longValue, (byte) 10));
                            break;
                        case 11:
                            int readInt326 = byteBufferValue.readInt32(false);
                            long readInt327 = byteBufferValue.readInt32(false);
                            bm.g3(new nl7(en7Var, readInt327, readInt326, readInt327 != 0 ? TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false) : null, byteBufferValue.readInt32(false), longValue));
                            break;
                        case 12:
                        case 19:
                        case 20:
                            en7Var.u1(longValue);
                            break;
                        case 13:
                            final long readInt64 = byteBufferValue.readInt64(false);
                            final boolean readBool = byteBufferValue.readBool(false);
                            final int readInt328 = byteBufferValue.readInt32(false);
                            final int readInt329 = byteBufferValue.readInt32(false);
                            final boolean readBool2 = byteBufferValue.readBool(false);
                            final TLRPC.InputPeer TLdeserialize4 = TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            bm.g3(new Runnable() { // from class: sl7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    long j = longValue;
                                    pk7 messagesController = en7.this.getMessagesController();
                                    long j2 = readInt64;
                                    boolean z = readBool;
                                    messagesController.W(j2, z ? 1 : 0, readInt328, readInt329, readBool2, TLdeserialize4, j);
                                }
                            });
                            break;
                        case 15:
                            final TLRPC.InputPeer TLdeserialize5 = TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b3 = 0;
                            Utilities.d.b(new Runnable() { // from class: tl7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    long j = longValue;
                                    TLRPC.InputPeer inputPeer = TLdeserialize5;
                                    en7 en7Var2 = en7Var;
                                    switch (b4) {
                                        case 0:
                                            en7Var2.getMessagesController().p3(inputPeer, j);
                                            break;
                                        default:
                                            en7Var2.getMessagesController().q4(inputPeer, j);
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
                            bm.g3(new ul7(en7Var, readInt3210, arrayList, longValue, (byte) 0));
                            break;
                        case 17:
                            int readInt3212 = byteBufferValue.readInt32(false);
                            int readInt3213 = byteBufferValue.readInt32(false);
                            ArrayList arrayList2 = new ArrayList();
                            for (int i2 = 0; i2 < readInt3213; i2++) {
                                arrayList2.add(TLRPC.TL_inputFolderPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                            }
                            bm.g3(new ul7(en7Var, readInt3212, arrayList2, longValue, (byte) 1));
                            break;
                        case 18:
                            long readInt642 = byteBufferValue.readInt64(false);
                            byteBufferValue.readInt32(false);
                            TLMethod_messages_deleteScheduledMessages TLdeserialize6 = TLMethod_messages_deleteScheduledMessages.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize6 == null) {
                                en7Var.u1(longValue);
                                break;
                            } else {
                                bm.g3(new w40((Object) en7Var, readInt642, longValue, (Object) TLdeserialize6, (byte) 9));
                                break;
                            }
                        case 21:
                            j0c j0cVar = new j0c();
                            byteBufferValue.readInt64(false);
                            j0cVar.i = byteBufferValue.readBool(false);
                            j0cVar.j = byteBufferValue.readBool(false);
                            j0cVar.d = byteBufferValue.readInt32(false);
                            j0cVar.e = byteBufferValue.readInt32(false);
                            j0cVar.h = byteBufferValue.readInt32(false);
                            j0cVar.k = (float) byteBufferValue.readDouble(false);
                            boolean readBool3 = byteBufferValue.readBool(false);
                            j0cVar.c = byteBufferValue.readString(false);
                            j0cVar.b = byteBufferValue.readString(false);
                            bm.g3(new s71((zg0) en7Var, (Object) j0cVar, readBool3, longValue, (byte) 8));
                            break;
                        case 22:
                            final TLRPC.InputPeer TLdeserialize7 = TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b4 = 1;
                            bm.g3(new Runnable() { // from class: tl7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b4;
                                    long j = longValue;
                                    TLRPC.InputPeer inputPeer = TLdeserialize7;
                                    en7 en7Var2 = en7Var;
                                    switch (b42) {
                                        case 0:
                                            en7Var2.getMessagesController().p3(inputPeer, j);
                                            break;
                                        default:
                                            en7Var2.getMessagesController().q4(inputPeer, j);
                                            break;
                                    }
                                }
                            });
                            break;
                        case 23:
                            final long readInt643 = byteBufferValue.readInt64(false);
                            final int readInt3214 = byteBufferValue.readInt32(false);
                            final int readInt3215 = byteBufferValue.readInt32(false);
                            if (!qi3.B(readInt643) && qi3.y(readInt643) && byteBufferValue.hasRemaining()) {
                                r0 = TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            }
                            final TLRPC.InputChannel inputChannel = r0;
                            bm.g3(new Runnable() { // from class: rl7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    en7.this.getMessagesController().A3(readInt643, readInt3214, inputChannel, readInt3215, longValue, readInt32 == 23);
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
                                en7Var.u1(longValue);
                                break;
                            } else {
                                final byte b5 = 1;
                                bm.g3(new Runnable() { // from class: zl7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b5;
                                        en7 en7Var2 = en7Var;
                                        switch (b32) {
                                            case 0:
                                                en7Var2.getMessagesController().Y(null, null, null, -readInt644, true, 0, false, longValue, TLdeserialize8, 0);
                                                break;
                                            default:
                                                en7Var2.getMessagesController().Y(null, null, null, readInt644, true, 0, false, longValue, TLdeserialize8, 0);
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
                            Utilities.d.b(new Runnable() { // from class: yl7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b22 = b6;
                                    en7 en7Var2 = en7Var;
                                    switch (b22) {
                                        case 0:
                                            en7Var2.getMessagesController().J0(readInt645, readInt3217, longValue, TLdeserialize9);
                                            break;
                                        default:
                                            en7Var2.getMessagesController().J0(readInt645, readInt3217, longValue, TLdeserialize9);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            switch (readInt32) {
                                case xw7.k1 /* 100 */:
                                    final int readInt3218 = byteBufferValue.readInt32(false);
                                    final boolean readBool4 = byteBufferValue.readBool(false);
                                    bm.g3(new Runnable() { // from class: wl7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            en7.this.getSecretChatHelper().e(readInt3218, longValue, readBool4);
                                        }
                                    });
                                    break;
                                case xw7.m1 /* 102 */:
                                    bm.g3(new vl7(en7Var, longValue, byteBufferValue.readInt64(false), byteBufferValue.readInt32(false), (byte) 3));
                                    break;
                                case xw7.n1 /* 103 */:
                                    long readInt646 = byteBufferValue.readInt64(false);
                                    int readInt3219 = byteBufferValue.readInt32(false);
                                    int readInt3220 = byteBufferValue.readInt32(false);
                                    Object TLdeserialize10 = TLMethod_messages_deleteMessages.TLdeserialize(byteBufferValue, readInt3220, false);
                                    if (TLdeserialize10 == null) {
                                        TLdeserialize10 = TLMethod_channels_deleteMessages.TLdeserialize(byteBufferValue, readInt3220, false);
                                    }
                                    if (TLdeserialize10 == null) {
                                        en7Var.u1(longValue);
                                        break;
                                    } else {
                                        bm.g3(new me2(en7Var, readInt646, longValue, TLdeserialize10, readInt3219, (byte) 4));
                                        break;
                                    }
                            }
                    }
                    byteBufferValue.reuse();
                }
            }
            queryFinalized.dispose();
        } catch (Exception e) {
            en7Var.p(e, true);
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
                en7 en7Var = this.b;
                try {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    SparseArray sparseArray = new SparseArray();
                    arrayList.add(Long.valueOf(en7Var.getUserConfig().e()));
                    ?? queryFinalized = en7Var.b.queryFinalized("SELECT id, ord, unread_count, flags, title, color, entities, noanimate FROM dialog_filter WHERE 1", new Object[0]);
                    boolean z4 = false;
                    boolean z5 = false;
                    while (queryFinalized.next()) {
                        try {
                            try {
                                vj7 vj7Var = new vj7();
                                vj7Var.a = queryFinalized.intValue(r5);
                                vj7Var.f = queryFinalized.intValue(z3 ? 1 : 0);
                                vj7Var.d = -1;
                                vj7Var.e = -1;
                                vj7Var.g = queryFinalized.intValue(3);
                                vj7Var.b = queryFinalized.stringValue(4);
                                vj7Var.m = queryFinalized.intValue(5);
                                vj7Var.c = new ArrayList();
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(6);
                                if (byteBufferValue != null) {
                                    try {
                                        vj7Var.c = Vector.deserialize(byteBufferValue, new o67((byte) 24), (boolean) r5);
                                        byteBufferValue.reuse();
                                    } catch (Exception e) {
                                        e = e;
                                        sQLiteCursor = queryFinalized;
                                        z = z3;
                                        sQLitePreparedStatement = null;
                                        z2 = z;
                                        try {
                                            en7Var.p(e, z2);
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
                                vj7Var.n = queryFinalized.intValue(7) == z3 ? z3 ? 1 : 0 : r5;
                                en7Var.I.add(vj7Var);
                                en7Var.J.put(vj7Var.a, vj7Var);
                                sparseArray.put(vj7Var.a, vj7Var);
                                boolean z6 = z5;
                                if (vj7Var.e < 0) {
                                    z6 = z3 ? 1 : 0;
                                }
                                int i = r5;
                                boolean z7 = z3;
                                int i2 = r5;
                                while (i < 2) {
                                    SQLiteDatabase sQLiteDatabase = en7Var.b;
                                    if (i == 0) {
                                        r4 = sQLiteDatabase.queryFinalized("SELECT peer, pin FROM dialog_filter_pin_v2 WHERE id = " + vj7Var.a, new Object[i2]);
                                    } else {
                                        r4 = sQLiteDatabase.queryFinalized("SELECT peer FROM dialog_filter_ep WHERE id = " + vj7Var.a, new Object[i2]);
                                    }
                                    while (r4.next()) {
                                        long longValue = r4.longValue(i2);
                                        if (i == 0) {
                                            ?? r2 = z7;
                                            if (!qi3.B(longValue)) {
                                                vj7Var.h.add(Long.valueOf(longValue));
                                                r2 = 1;
                                            }
                                            int intValue = r4.intValue(r2);
                                            if (intValue != Integer.MIN_VALUE) {
                                                vj7Var.j.put(longValue, intValue);
                                                if (!arrayList4.contains(Long.valueOf(longValue))) {
                                                    arrayList4.add(Long.valueOf(longValue));
                                                }
                                            }
                                        } else if (!qi3.B(longValue)) {
                                            vj7Var.i.add(Long.valueOf(longValue));
                                        }
                                        if (qi3.y(longValue)) {
                                            long j = -longValue;
                                            if (!arrayList2.contains(Long.valueOf(j))) {
                                                arrayList2.add(Long.valueOf(j));
                                            }
                                        } else if (!qi3.D(longValue)) {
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
                                if (vj7Var.a == 0) {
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
                        vj7 vj7Var2 = new vj7();
                        vj7Var2.a = 0;
                        vj7Var2.f = 0;
                        vj7Var2.m = -1;
                        vj7Var2.b = "ALL_CHATS";
                        int i4 = 0;
                        while (true) {
                            int size = en7Var.I.size();
                            ArrayList arrayList5 = en7Var.I;
                            if (i4 < size) {
                                ((vj7) arrayList5.get(i4)).f++;
                                i4++;
                            } else {
                                arrayList5.add(vj7Var2);
                                en7Var.J.put(vj7Var2.a, vj7Var2);
                                sparseArray.put(vj7Var2.a, vj7Var2);
                                SQLitePreparedStatement executeFast = en7Var.b.executeFast("REPLACE INTO dialog_filter VALUES(?, ?, ?, ?, ?, ?, ?, ?)");
                                try {
                                    executeFast.bindInteger(1, vj7Var2.a);
                                    executeFast.bindInteger(2, vj7Var2.f);
                                    executeFast.bindInteger(3, vj7Var2.d);
                                    executeFast.bindInteger(4, vj7Var2.g);
                                    executeFast.bindString(5, vj7Var2.b);
                                    executeFast.bindInteger(6, vj7Var2.m);
                                    Vector vector = new Vector(new o67((byte) 24));
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(vector.getObjectSize());
                                    vector.serializeToStream(nativeByteBuffer);
                                    executeFast.bindByteBuffer(7, nativeByteBuffer);
                                    executeFast.bindInteger(8, vj7Var2.n ? 1 : 0);
                                    executeFast.stepThis().dispose();
                                    nativeByteBuffer.reuse();
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLitePreparedStatement = executeFast;
                                    z2 = true;
                                    sQLiteCursor = null;
                                    en7Var.p(e, z2);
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
                    Collections.sort(en7Var.I, new ig6((byte) 26));
                    if (z5) {
                        en7Var.i(true);
                    }
                    TLRPC.TL_messages_dialogs J0 = !arrayList4.isEmpty() ? en7Var.J0(arrayList, arrayList2, arrayList3, TextUtils.join(",", arrayList4)) : new TLRPC.TL_messages_dialogs();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        en7Var.V(TextUtils.join(",", arrayList3), arrayList8, arrayList);
                    }
                    if (!arrayList.isEmpty()) {
                        en7Var.m0(arrayList, arrayList6, false);
                    }
                    if (!arrayList2.isEmpty()) {
                        en7Var.R(TextUtils.join(",", arrayList2), arrayList7);
                    }
                    pk7 messagesController = en7Var.getMessagesController();
                    ArrayList arrayList9 = new ArrayList(en7Var.I);
                    messagesController.getClass();
                    Utilities.d.b(new hi7(messagesController, J0, arrayList8, null, 0, arrayList9, arrayList6, arrayList7, null));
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
                en7 en7Var2 = this.b;
                try {
                    sQLiteCursor2 = en7Var2.b.queryFinalized("SELECT data FROM wallpapers2 WHERE 1 ORDER BY num ASC", new Object[0]);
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
                            bm.g3(new nf(arrayList10, b));
                        } catch (Exception e5) {
                            e = e5;
                            en7Var2.p(e, true);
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
