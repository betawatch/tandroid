// default package

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ur7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms7 b;

    public /* synthetic */ ur7(ms7 ms7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf A[Catch: Exception -> 0x03c9, TryCatch #0 {Exception -> 0x03c9, blocks: (B:3:0x0005, B:4:0x0010, B:6:0x0016, B:9:0x0020, B:10:0x0025, B:11:0x0028, B:13:0x03c0, B:16:0x002d, B:18:0x003f, B:20:0x0045, B:21:0x004a, B:22:0x0055, B:23:0x006b, B:24:0x007d, B:25:0x009b, B:27:0x00a9, B:29:0x00af, B:30:0x00b4, B:31:0x00bf, B:33:0x00d3, B:35:0x00d9, B:37:0x00df, B:38:0x00e7, B:39:0x00f2, B:40:0x0107, B:41:0x0150, B:43:0x0160, B:44:0x0168, B:46:0x0173, B:47:0x0178, B:48:0x0163, B:49:0x0184, B:51:0x0194, B:53:0x019d, B:55:0x01a6, B:56:0x01a1, B:59:0x01b4, B:60:0x01c0, B:62:0x01d0, B:70:0x01fa, B:71:0x01e9, B:73:0x01ef, B:75:0x01f5, B:78:0x0206, B:79:0x0212, B:80:0x0229, B:81:0x0252, B:82:0x0257, B:84:0x026c, B:85:0x0274, B:86:0x027f, B:87:0x0299, B:89:0x02a8, B:91:0x02ae, B:92:0x02b3, B:93:0x02be, B:94:0x02dd, B:95:0x02fb, B:96:0x031e, B:98:0x0356, B:101:0x0366, B:104:0x0370, B:107:0x037a, B:108:0x0380, B:109:0x0393, B:110:0x03a8, B:112:0x03b2, B:115:0x03c5), top: B:2:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        f3c f3cVar;
        final ms7 ms7Var = this.b;
        try {
            SQLiteCursor queryFinalized = ms7Var.b.queryFinalized("SELECT id, data FROM pending_tasks WHERE 1", new Object[0]);
            while (queryFinalized.next()) {
                final long longValue = queryFinalized.longValue(0);
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(1);
                if (byteBufferValue != null) {
                    final int readInt32 = byteBufferValue.readInt32(false);
                    r0 = null;
                    r0 = null;
                    TLRPC.InputChannel inputChannel = null;
                    g3d g3dVar = null;
                    switch (readInt32) {
                        case 0:
                            TLRPC.Chat TLdeserialize = TLRPC.Chat.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                Utilities.d.b(new xo6((Object) ms7Var, (Object) TLdeserialize, longValue, (byte) 14));
                                break;
                            }
                            break;
                        case 1:
                            Utilities.d.b(new cr7(ms7Var, byteBufferValue.readInt32(false), byteBufferValue.readInt32(false), longValue));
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
                            an.h3(new dn7((Object) ms7Var, (Object) tL_dialog, (Object) TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), longValue, (byte) 20));
                            break;
                        case 3:
                            ms7Var.getSendMessagesHelper().o0(TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), (TLRPC.TL_inputMediaGame) TLRPC.InputMedia.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), byteBufferValue.readInt64(false), longValue);
                            break;
                        case 4:
                            an.h3(new er7(ms7Var, byteBufferValue.readInt64(false), byteBufferValue.readBool(false), TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), longValue));
                            break;
                        case 6:
                            final long readInt322 = byteBufferValue.readInt32(false);
                            final int readInt323 = byteBufferValue.readInt32(false);
                            final TLRPC.InputChannel TLdeserialize2 = TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b = 0;
                            Utilities.d.b(new Runnable() { // from class: fr7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b2 = b;
                                    ms7 ms7Var2 = ms7Var;
                                    switch (b2) {
                                        case 0:
                                            ms7Var2.getMessagesController().L0(readInt322, readInt323, longValue, TLdeserialize2);
                                            break;
                                        default:
                                            ms7Var2.getMessagesController().L0(readInt322, readInt323, longValue, TLdeserialize2);
                                            break;
                                    }
                                }
                            });
                            break;
                        case 7:
                            final long readInt324 = byteBufferValue.readInt32(false);
                            int readInt325 = byteBufferValue.readInt32(false);
                            final TLMethod a = x2d.a(readInt325, byteBufferValue);
                            if (a == null) {
                                a = wwc.a(readInt325, byteBufferValue);
                            }
                            if (a == null) {
                                ms7Var.v1(longValue);
                                break;
                            } else {
                                final byte b2 = 0;
                                an.h3(new Runnable() { // from class: gr7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        ms7 ms7Var2 = ms7Var;
                                        switch (b3) {
                                            case 0:
                                                ms7Var2.getMessagesController().Y(null, null, null, -readInt324, true, 0, false, longValue, a, 0);
                                                break;
                                            default:
                                                ms7Var2.getMessagesController().Y(null, null, null, readInt324, true, 0, false, longValue, a, 0);
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        case 9:
                            an.h3(new e60((Object) ms7Var, byteBufferValue.readInt64(false), (TLObject) TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false), longValue, (byte) 10));
                            break;
                        case 11:
                            int readInt326 = byteBufferValue.readInt32(false);
                            long readInt327 = byteBufferValue.readInt32(false);
                            an.h3(new wm7(ms7Var, readInt327, readInt326, readInt327 != 0 ? TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false) : null, byteBufferValue.readInt32(false), longValue));
                            break;
                        case 12:
                        case 19:
                        case 20:
                            ms7Var.v1(longValue);
                            break;
                        case 13:
                            final long readInt64 = byteBufferValue.readInt64(false);
                            final boolean readBool = byteBufferValue.readBool(false);
                            final int readInt328 = byteBufferValue.readInt32(false);
                            final int readInt329 = byteBufferValue.readInt32(false);
                            final boolean readBool2 = byteBufferValue.readBool(false);
                            final TLRPC.InputPeer TLdeserialize3 = TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            an.h3(new Runnable() { // from class: zq7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    long j = longValue;
                                    wp7 messagesController = ms7.this.getMessagesController();
                                    long j2 = readInt64;
                                    boolean z = readBool;
                                    messagesController.W(j2, z ? 1 : 0, readInt328, readInt329, readBool2, TLdeserialize3, j);
                                }
                            });
                            break;
                        case 15:
                            final TLRPC.InputPeer TLdeserialize4 = TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b3 = 0;
                            Utilities.d.b(new Runnable() { // from class: ar7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    long j = longValue;
                                    TLRPC.InputPeer inputPeer = TLdeserialize4;
                                    ms7 ms7Var2 = ms7Var;
                                    switch (b4) {
                                        case 0:
                                            ms7Var2.getMessagesController().s3(inputPeer, j);
                                            break;
                                        default:
                                            ms7Var2.getMessagesController().u4(inputPeer, j);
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
                                int readInt3212 = byteBufferValue.readInt32(false);
                                int i2 = a3c.a;
                                arrayList.add((a3c) TLObject.TLdeserialize("InputDialogPeer", readInt3212 != -55902537 ? readInt3212 != 1684014375 ? readInt3212 != 1777300164 ? null : new c3c() : new d3c() : new b3c(), (InputSerializedData) byteBufferValue, readInt3212, false));
                            }
                            an.h3(new br7(ms7Var, readInt3210, arrayList, longValue, (byte) 0));
                            break;
                        case 17:
                            int readInt3213 = byteBufferValue.readInt32(false);
                            int readInt3214 = byteBufferValue.readInt32(false);
                            ArrayList arrayList2 = new ArrayList();
                            for (int i3 = 0; i3 < readInt3214; i3++) {
                                int readInt3215 = byteBufferValue.readInt32(false);
                                if (-70073706 != readInt3215) {
                                    int i4 = f3c.a;
                                    f3cVar = null;
                                } else {
                                    f3cVar = new f3c();
                                }
                                arrayList2.add((f3c) TLObject.TLdeserialize("inputFolderPeer", f3cVar, (InputSerializedData) byteBufferValue, readInt3215, false));
                            }
                            an.h3(new br7(ms7Var, readInt3213, arrayList2, longValue, (byte) 1));
                            break;
                        case 18:
                            long readInt642 = byteBufferValue.readInt64(false);
                            byteBufferValue.readInt32(false);
                            int readInt3216 = byteBufferValue.readInt32(false);
                            if (1504586518 != readInt3216) {
                                int i5 = g3d.a;
                            } else {
                                g3dVar = new g3d();
                            }
                            g3d g3dVar2 = (g3d) TLObject.TLdeserialize("messages.deleteScheduledMessages", g3dVar, (InputSerializedData) byteBufferValue, readInt3216, false);
                            if (g3dVar2 == null) {
                                ms7Var.v1(longValue);
                                break;
                            } else {
                                an.h3(new e60((Object) ms7Var, readInt642, longValue, (Object) g3dVar2, (byte) 9));
                                break;
                            }
                        case 21:
                            aqd aqdVar = new aqd();
                            byteBufferValue.readInt64(false);
                            aqdVar.i = byteBufferValue.readBool(false);
                            aqdVar.j = byteBufferValue.readBool(false);
                            aqdVar.d = byteBufferValue.readInt32(false);
                            aqdVar.e = byteBufferValue.readInt32(false);
                            aqdVar.h = byteBufferValue.readInt32(false);
                            aqdVar.k = (float) byteBufferValue.readDouble(false);
                            boolean readBool3 = byteBufferValue.readBool(false);
                            aqdVar.c = byteBufferValue.readString(false);
                            aqdVar.b = byteBufferValue.readString(false);
                            an.h3(new f91((ii0) ms7Var, (Object) aqdVar, readBool3, longValue, (byte) 8));
                            break;
                        case 22:
                            final TLRPC.InputPeer TLdeserialize5 = TLRPC.InputPeer.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b4 = 1;
                            an.h3(new Runnable() { // from class: ar7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b4;
                                    long j = longValue;
                                    TLRPC.InputPeer inputPeer = TLdeserialize5;
                                    ms7 ms7Var2 = ms7Var;
                                    switch (b42) {
                                        case 0:
                                            ms7Var2.getMessagesController().s3(inputPeer, j);
                                            break;
                                        default:
                                            ms7Var2.getMessagesController().u4(inputPeer, j);
                                            break;
                                    }
                                }
                            });
                            break;
                        case 23:
                            final long readInt643 = byteBufferValue.readInt64(false);
                            final int readInt3217 = byteBufferValue.readInt32(false);
                            final int readInt3218 = byteBufferValue.readInt32(false);
                            if (!cm3.B(readInt643) && cm3.y(readInt643) && byteBufferValue.hasRemaining()) {
                                inputChannel = TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            }
                            final TLRPC.InputChannel inputChannel2 = inputChannel;
                            an.h3(new Runnable() { // from class: yq7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ms7.this.getMessagesController().D3(readInt643, readInt3217, inputChannel2, readInt3218, longValue, readInt32 == 23);
                                }
                            });
                            break;
                        case 24:
                            final long readInt644 = byteBufferValue.readInt64(false);
                            int readInt3219 = byteBufferValue.readInt32(false);
                            final TLMethod a2 = x2d.a(readInt3219, byteBufferValue);
                            if (a2 == null) {
                                a2 = wwc.a(readInt3219, byteBufferValue);
                            }
                            if (a2 == null) {
                                ms7Var.v1(longValue);
                                break;
                            } else {
                                final byte b5 = 1;
                                an.h3(new Runnable() { // from class: gr7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b5;
                                        ms7 ms7Var2 = ms7Var;
                                        switch (b32) {
                                            case 0:
                                                ms7Var2.getMessagesController().Y(null, null, null, -readInt644, true, 0, false, longValue, a2, 0);
                                                break;
                                            default:
                                                ms7Var2.getMessagesController().Y(null, null, null, readInt644, true, 0, false, longValue, a2, 0);
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        case 25:
                            final long readInt645 = byteBufferValue.readInt64(false);
                            final int readInt3220 = byteBufferValue.readInt32(false);
                            final TLRPC.InputChannel TLdeserialize6 = TLRPC.InputChannel.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b6 = 1;
                            Utilities.d.b(new Runnable() { // from class: fr7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b22 = b6;
                                    ms7 ms7Var2 = ms7Var;
                                    switch (b22) {
                                        case 0:
                                            ms7Var2.getMessagesController().L0(readInt645, readInt3220, longValue, TLdeserialize6);
                                            break;
                                        default:
                                            ms7Var2.getMessagesController().L0(readInt645, readInt3220, longValue, TLdeserialize6);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            switch (readInt32) {
                                case q28.k1 /* 100 */:
                                    final int readInt3221 = byteBufferValue.readInt32(false);
                                    final boolean readBool4 = byteBufferValue.readBool(false);
                                    an.h3(new Runnable() { // from class: dr7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ms7.this.getSecretChatHelper().e(readInt3221, longValue, readBool4);
                                        }
                                    });
                                    break;
                                case q28.m1 /* 102 */:
                                    an.h3(new cr7(ms7Var, longValue, byteBufferValue.readInt64(false), byteBufferValue.readInt32(false), (byte) 3));
                                    break;
                                case q28.n1 /* 103 */:
                                    long readInt646 = byteBufferValue.readInt64(false);
                                    int readInt3222 = byteBufferValue.readInt32(false);
                                    int readInt3223 = byteBufferValue.readInt32(false);
                                    Object a3 = x2d.a(readInt3223, byteBufferValue);
                                    if (a3 == null) {
                                        a3 = wwc.a(readInt3223, byteBufferValue);
                                    }
                                    if (a3 == null) {
                                        ms7Var.v1(longValue);
                                        break;
                                    } else {
                                        an.h3(new jg2(ms7Var, readInt646, longValue, a3, readInt3222, (byte) 4));
                                        break;
                                    }
                            }
                    }
                    byteBufferValue.reuse();
                }
            }
            queryFinalized.dispose();
        } catch (Exception e) {
            ms7Var.p(e, true);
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
                ms7 ms7Var = this.b;
                try {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    SparseArray sparseArray = new SparseArray();
                    arrayList.add(Long.valueOf(ms7Var.getUserConfig().e()));
                    ?? queryFinalized = ms7Var.b.queryFinalized("SELECT id, ord, unread_count, flags, title, color, entities, noanimate FROM dialog_filter WHERE 1", new Object[0]);
                    boolean z4 = false;
                    boolean z5 = false;
                    while (queryFinalized.next()) {
                        try {
                            try {
                                cp7 cp7Var = new cp7();
                                cp7Var.a = queryFinalized.intValue(r5);
                                cp7Var.f = queryFinalized.intValue(z3 ? 1 : 0);
                                cp7Var.d = -1;
                                cp7Var.e = -1;
                                cp7Var.g = queryFinalized.intValue(3);
                                cp7Var.b = queryFinalized.stringValue(4);
                                cp7Var.m = queryFinalized.intValue(5);
                                cp7Var.c = new ArrayList();
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(6);
                                if (byteBufferValue != null) {
                                    try {
                                        cp7Var.c = Vector.deserialize(byteBufferValue, new sb7((byte) 28), (boolean) r5);
                                        byteBufferValue.reuse();
                                    } catch (Exception e) {
                                        e = e;
                                        sQLiteCursor = queryFinalized;
                                        z = z3;
                                        sQLitePreparedStatement = null;
                                        z2 = z;
                                        try {
                                            ms7Var.p(e, z2);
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
                                cp7Var.n = queryFinalized.intValue(7) == z3 ? z3 ? 1 : 0 : r5;
                                ms7Var.L.add(cp7Var);
                                ms7Var.M.put(cp7Var.a, cp7Var);
                                sparseArray.put(cp7Var.a, cp7Var);
                                boolean z6 = z5;
                                if (cp7Var.e < 0) {
                                    z6 = z3 ? 1 : 0;
                                }
                                int i = r5;
                                boolean z7 = z3;
                                int i2 = r5;
                                while (i < 2) {
                                    SQLiteDatabase sQLiteDatabase = ms7Var.b;
                                    if (i == 0) {
                                        r4 = sQLiteDatabase.queryFinalized("SELECT peer, pin FROM dialog_filter_pin_v2 WHERE id = " + cp7Var.a, new Object[i2]);
                                    } else {
                                        r4 = sQLiteDatabase.queryFinalized("SELECT peer FROM dialog_filter_ep WHERE id = " + cp7Var.a, new Object[i2]);
                                    }
                                    while (r4.next()) {
                                        long longValue = r4.longValue(i2);
                                        if (i == 0) {
                                            ?? r2 = z7;
                                            if (!cm3.B(longValue)) {
                                                cp7Var.h.add(Long.valueOf(longValue));
                                                r2 = 1;
                                            }
                                            int intValue = r4.intValue(r2);
                                            if (intValue != Integer.MIN_VALUE) {
                                                cp7Var.j.put(longValue, intValue);
                                                if (!arrayList4.contains(Long.valueOf(longValue))) {
                                                    arrayList4.add(Long.valueOf(longValue));
                                                }
                                            }
                                        } else if (!cm3.B(longValue)) {
                                            cp7Var.i.add(Long.valueOf(longValue));
                                        }
                                        if (cm3.y(longValue)) {
                                            long j = -longValue;
                                            if (!arrayList2.contains(Long.valueOf(j))) {
                                                arrayList2.add(Long.valueOf(j));
                                            }
                                        } else if (!cm3.D(longValue)) {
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
                                if (cp7Var.a == 0) {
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
                        cp7 cp7Var2 = new cp7();
                        cp7Var2.a = 0;
                        cp7Var2.f = 0;
                        cp7Var2.m = -1;
                        cp7Var2.b = "ALL_CHATS";
                        int i4 = 0;
                        while (true) {
                            int size = ms7Var.L.size();
                            ArrayList arrayList5 = ms7Var.L;
                            if (i4 < size) {
                                ((cp7) arrayList5.get(i4)).f++;
                                i4++;
                            } else {
                                arrayList5.add(cp7Var2);
                                ms7Var.M.put(cp7Var2.a, cp7Var2);
                                sparseArray.put(cp7Var2.a, cp7Var2);
                                SQLitePreparedStatement executeFast = ms7Var.b.executeFast("REPLACE INTO dialog_filter VALUES(?, ?, ?, ?, ?, ?, ?, ?)");
                                try {
                                    executeFast.bindInteger(1, cp7Var2.a);
                                    executeFast.bindInteger(2, cp7Var2.f);
                                    executeFast.bindInteger(3, cp7Var2.d);
                                    executeFast.bindInteger(4, cp7Var2.g);
                                    executeFast.bindString(5, cp7Var2.b);
                                    executeFast.bindInteger(6, cp7Var2.m);
                                    Vector vector = new Vector(new sb7((byte) 28));
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(vector.getObjectSize());
                                    vector.serializeToStream(nativeByteBuffer);
                                    executeFast.bindByteBuffer(7, nativeByteBuffer);
                                    executeFast.bindInteger(8, cp7Var2.n ? 1 : 0);
                                    executeFast.stepThis().dispose();
                                    nativeByteBuffer.reuse();
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLitePreparedStatement = executeFast;
                                    z2 = true;
                                    sQLiteCursor = null;
                                    ms7Var.p(e, z2);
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
                    Collections.sort(ms7Var.L, new am6((byte) 26));
                    if (z5) {
                        ms7Var.i(true);
                    }
                    TLRPC.TL_messages_dialogs K0 = !arrayList4.isEmpty() ? ms7Var.K0(arrayList, arrayList2, arrayList3, TextUtils.join(",", arrayList4)) : new TLRPC.TL_messages_dialogs();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ms7Var.W(TextUtils.join(",", arrayList3), arrayList8, arrayList);
                    }
                    if (!arrayList.isEmpty()) {
                        ms7Var.n0(arrayList, arrayList6, false);
                    }
                    if (!arrayList2.isEmpty()) {
                        ms7Var.S(TextUtils.join(",", arrayList2), arrayList7);
                    }
                    wp7 messagesController = ms7Var.getMessagesController();
                    ArrayList arrayList9 = new ArrayList(ms7Var.L);
                    messagesController.getClass();
                    Utilities.d.b(new pn7(messagesController, K0, arrayList8, null, 0, arrayList9, arrayList6, arrayList7, null));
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
                ms7 ms7Var2 = this.b;
                try {
                    sQLiteCursor2 = ms7Var2.b.queryFinalized("SELECT data FROM wallpapers2 WHERE 1 ORDER BY num ASC", new Object[0]);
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
                            an.h3(new ng(arrayList10, b));
                        } catch (Exception e5) {
                            e = e5;
                            ms7Var2.p(e, true);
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
