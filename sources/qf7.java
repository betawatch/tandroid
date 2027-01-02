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
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg7 b;

    public /* synthetic */ qf7(hg7 hg7Var, byte b) {
        this.a = b;
        this.b = hg7Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf A[Catch: Exception -> 0x03c9, TryCatch #0 {Exception -> 0x03c9, blocks: (B:3:0x0005, B:4:0x0010, B:6:0x0016, B:9:0x0020, B:10:0x0025, B:11:0x0028, B:13:0x03c0, B:16:0x002d, B:18:0x003f, B:20:0x0045, B:21:0x004a, B:22:0x0055, B:23:0x006b, B:24:0x007d, B:25:0x009b, B:27:0x00a9, B:29:0x00af, B:30:0x00b4, B:31:0x00bf, B:33:0x00d3, B:35:0x00d9, B:37:0x00df, B:38:0x00e7, B:39:0x00f2, B:40:0x0107, B:41:0x0150, B:43:0x0160, B:44:0x0168, B:46:0x0173, B:47:0x0178, B:48:0x0163, B:49:0x0184, B:51:0x0194, B:53:0x019d, B:55:0x01a6, B:56:0x01a1, B:59:0x01b4, B:60:0x01c0, B:62:0x01d0, B:70:0x01fa, B:71:0x01e9, B:73:0x01ef, B:75:0x01f5, B:78:0x0206, B:79:0x0212, B:80:0x0229, B:81:0x0252, B:82:0x0257, B:84:0x026c, B:85:0x0274, B:86:0x027f, B:87:0x0299, B:89:0x02a8, B:91:0x02ae, B:92:0x02b3, B:93:0x02be, B:94:0x02dd, B:95:0x02fb, B:96:0x031e, B:98:0x0356, B:101:0x0366, B:104:0x0370, B:107:0x037a, B:108:0x0380, B:109:0x0393, B:110:0x03a8, B:112:0x03b2, B:115:0x03c5), top: B:2:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        c0c c0cVar;
        final hg7 hg7Var = this.b;
        try {
            SQLiteCursor queryFinalized = hg7Var.b.queryFinalized("SELECT id, data FROM pending_tasks WHERE 1", new Object[0]);
            while (queryFinalized.next()) {
                final long longValue = queryFinalized.longValue(0);
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(1);
                if (byteBufferValue != null) {
                    final int readInt32 = byteBufferValue.readInt32(false);
                    r0 = null;
                    r0 = null;
                    hyb hybVar = null;
                    r8e r8eVar = null;
                    switch (readInt32) {
                        case 0:
                            jlb TLdeserialize = jlb.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                Utilities.d.b(new vd6((Object) hg7Var, (Object) TLdeserialize, longValue, (byte) 14));
                                break;
                            }
                            break;
                        case 1:
                            Utilities.d.b(new xe7(hg7Var, byteBufferValue.readInt32(false), byteBufferValue.readInt32(false), longValue));
                            break;
                        case 2:
                        case 5:
                        case 8:
                        case 10:
                        case 14:
                            yrb yrbVar = new yrb();
                            yrbVar.id = byteBufferValue.readInt64(false);
                            yrbVar.top_message = byteBufferValue.readInt32(false);
                            yrbVar.read_inbox_max_id = byteBufferValue.readInt32(false);
                            yrbVar.read_outbox_max_id = byteBufferValue.readInt32(false);
                            yrbVar.unread_count = byteBufferValue.readInt32(false);
                            yrbVar.last_message_date = byteBufferValue.readInt32(false);
                            yrbVar.pts = byteBufferValue.readInt32(false);
                            yrbVar.flags = byteBufferValue.readInt32(false);
                            if (readInt32 >= 5) {
                                yrbVar.pinned = byteBufferValue.readBool(false);
                                yrbVar.pinnedNum = byteBufferValue.readInt32(false);
                            }
                            if (readInt32 >= 8) {
                                yrbVar.unread_mentions_count = byteBufferValue.readInt32(false);
                            }
                            if (readInt32 >= 10) {
                                yrbVar.unread_mark = byteBufferValue.readBool(false);
                            }
                            if (readInt32 >= 14) {
                                yrbVar.folder_id = byteBufferValue.readInt32(false);
                            }
                            pm.h3(new qa7((Object) hg7Var, (Object) yrbVar, (Object) r2c.a(byteBufferValue, byteBufferValue.readInt32(false), false), longValue, (byte) 20));
                            break;
                        case 3:
                            hg7Var.getSendMessagesHelper().o0(r2c.a(byteBufferValue, byteBufferValue.readInt32(false), false), (i1c) c1c.a(byteBufferValue, byteBufferValue.readInt32(false), false), byteBufferValue.readInt64(false), longValue);
                            break;
                        case 4:
                            pm.h3(new ze7(hg7Var, byteBufferValue.readInt64(false), byteBufferValue.readBool(false), r2c.a(byteBufferValue, byteBufferValue.readInt32(false), false), longValue));
                            break;
                        case 6:
                            final long readInt322 = byteBufferValue.readInt32(false);
                            final int readInt323 = byteBufferValue.readInt32(false);
                            final hyb a = hyb.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b = 0;
                            Utilities.d.b(new Runnable() { // from class: af7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b2 = b;
                                    hg7 hg7Var2 = hg7Var;
                                    switch (b2) {
                                        case 0:
                                            hg7Var2.getMessagesController().L0(readInt322, readInt323, longValue, a);
                                            break;
                                        default:
                                            hg7Var2.getMessagesController().L0(readInt322, readInt323, longValue, a);
                                            break;
                                    }
                                }
                            });
                            break;
                        case 7:
                            final long readInt324 = byteBufferValue.readInt32(false);
                            int readInt325 = byteBufferValue.readInt32(false);
                            final TLMethod a2 = i8e.a(readInt325, byteBufferValue);
                            if (a2 == null) {
                                a2 = j2e.a(readInt325, byteBufferValue);
                            }
                            if (a2 == null) {
                                hg7Var.w1(longValue);
                                break;
                            } else {
                                final byte b2 = 0;
                                pm.h3(new Runnable() { // from class: bf7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        hg7 hg7Var2 = hg7Var;
                                        switch (b3) {
                                            case 0:
                                                hg7Var2.getMessagesController().Y(null, null, null, -readInt324, true, 0, false, longValue, a2, 0);
                                                break;
                                            default:
                                                hg7Var2.getMessagesController().Y(null, null, null, readInt324, true, 0, false, longValue, a2, 0);
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        case 9:
                            pm.h3(new j50((Object) hg7Var, byteBufferValue.readInt64(false), (TLObject) r2c.a(byteBufferValue, byteBufferValue.readInt32(false), false), longValue, (byte) 10));
                            break;
                        case 11:
                            int readInt326 = byteBufferValue.readInt32(false);
                            long readInt327 = byteBufferValue.readInt32(false);
                            pm.h3(new ua7(hg7Var, readInt327, readInt326, readInt327 != 0 ? hyb.a(byteBufferValue, byteBufferValue.readInt32(false), false) : null, byteBufferValue.readInt32(false), longValue));
                            break;
                        case 12:
                        case 19:
                        case 20:
                            hg7Var.w1(longValue);
                            break;
                        case 13:
                            final long readInt64 = byteBufferValue.readInt64(false);
                            final boolean readBool = byteBufferValue.readBool(false);
                            final int readInt328 = byteBufferValue.readInt32(false);
                            final int readInt329 = byteBufferValue.readInt32(false);
                            final boolean readBool2 = byteBufferValue.readBool(false);
                            final r2c a3 = r2c.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                            pm.h3(new Runnable() { // from class: ue7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    long j = longValue;
                                    rd7 messagesController = hg7.this.getMessagesController();
                                    long j2 = readInt64;
                                    boolean z = readBool;
                                    messagesController.W(j2, z ? 1 : 0, readInt328, readInt329, readBool2, a3, j);
                                }
                            });
                            break;
                        case 15:
                            final r2c a4 = r2c.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b3 = 0;
                            Utilities.d.b(new Runnable() { // from class: ve7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    long j = longValue;
                                    r2c r2cVar = a4;
                                    hg7 hg7Var2 = hg7Var;
                                    switch (b4) {
                                        case 0:
                                            hg7Var2.getMessagesController().q3(r2cVar, j);
                                            break;
                                        default:
                                            hg7Var2.getMessagesController().s4(r2cVar, j);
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
                                int i2 = dzb.a;
                                arrayList.add((dzb) TLObject.TLdeserialize("InputDialogPeer", readInt3212 != -55902537 ? readInt3212 != 1684014375 ? readInt3212 != 1777300164 ? null : new fzb() : new gzb() : new ezb(), (InputSerializedData) byteBufferValue, readInt3212, false));
                            }
                            pm.h3(new we7(hg7Var, readInt3210, arrayList, longValue, (byte) 0));
                            break;
                        case 17:
                            int readInt3213 = byteBufferValue.readInt32(false);
                            int readInt3214 = byteBufferValue.readInt32(false);
                            ArrayList arrayList2 = new ArrayList();
                            for (int i3 = 0; i3 < readInt3214; i3++) {
                                int readInt3215 = byteBufferValue.readInt32(false);
                                if (-70073706 != readInt3215) {
                                    int i4 = c0c.a;
                                    c0cVar = null;
                                } else {
                                    c0cVar = new c0c();
                                }
                                arrayList2.add((c0c) TLObject.TLdeserialize("inputFolderPeer", c0cVar, (InputSerializedData) byteBufferValue, readInt3215, false));
                            }
                            pm.h3(new we7(hg7Var, readInt3213, arrayList2, longValue, (byte) 1));
                            break;
                        case 18:
                            long readInt642 = byteBufferValue.readInt64(false);
                            byteBufferValue.readInt32(false);
                            int readInt3216 = byteBufferValue.readInt32(false);
                            if (1504586518 != readInt3216) {
                                int i5 = r8e.a;
                            } else {
                                r8eVar = new r8e();
                            }
                            r8e r8eVar2 = (r8e) TLObject.TLdeserialize("messages.deleteScheduledMessages", r8eVar, (InputSerializedData) byteBufferValue, readInt3216, false);
                            if (r8eVar2 == null) {
                                hg7Var.w1(longValue);
                                break;
                            } else {
                                pm.h3(new j50((Object) hg7Var, readInt642, longValue, (Object) r8eVar2, (byte) 9));
                                break;
                            }
                        case 21:
                            zue zueVar = new zue();
                            byteBufferValue.readInt64(false);
                            zueVar.i = byteBufferValue.readBool(false);
                            zueVar.j = byteBufferValue.readBool(false);
                            zueVar.d = byteBufferValue.readInt32(false);
                            zueVar.e = byteBufferValue.readInt32(false);
                            zueVar.h = byteBufferValue.readInt32(false);
                            zueVar.k = (float) byteBufferValue.readDouble(false);
                            boolean readBool3 = byteBufferValue.readBool(false);
                            zueVar.c = byteBufferValue.readString(false);
                            zueVar.b = byteBufferValue.readString(false);
                            pm.h3(new k71(hg7Var, zueVar, readBool3, longValue, (byte) 8));
                            break;
                        case 22:
                            final r2c a5 = r2c.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b4 = 1;
                            pm.h3(new Runnable() { // from class: ve7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b4;
                                    long j = longValue;
                                    r2c r2cVar = a5;
                                    hg7 hg7Var2 = hg7Var;
                                    switch (b42) {
                                        case 0:
                                            hg7Var2.getMessagesController().q3(r2cVar, j);
                                            break;
                                        default:
                                            hg7Var2.getMessagesController().s4(r2cVar, j);
                                            break;
                                    }
                                }
                            });
                            break;
                        case 23:
                            final long readInt643 = byteBufferValue.readInt64(false);
                            final int readInt3217 = byteBufferValue.readInt32(false);
                            final int readInt3218 = byteBufferValue.readInt32(false);
                            if (!pth.B(readInt643) && pth.y(readInt643) && byteBufferValue.hasRemaining()) {
                                hybVar = hyb.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                            }
                            final hyb hybVar2 = hybVar;
                            pm.h3(new Runnable() { // from class: te7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    hg7.this.getMessagesController().B3(readInt643, readInt3217, hybVar2, readInt3218, longValue, readInt32 == 23);
                                }
                            });
                            break;
                        case 24:
                            final long readInt644 = byteBufferValue.readInt64(false);
                            int readInt3219 = byteBufferValue.readInt32(false);
                            final TLMethod a6 = i8e.a(readInt3219, byteBufferValue);
                            if (a6 == null) {
                                a6 = j2e.a(readInt3219, byteBufferValue);
                            }
                            if (a6 == null) {
                                hg7Var.w1(longValue);
                                break;
                            } else {
                                final byte b5 = 1;
                                pm.h3(new Runnable() { // from class: bf7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b5;
                                        hg7 hg7Var2 = hg7Var;
                                        switch (b32) {
                                            case 0:
                                                hg7Var2.getMessagesController().Y(null, null, null, -readInt644, true, 0, false, longValue, a6, 0);
                                                break;
                                            default:
                                                hg7Var2.getMessagesController().Y(null, null, null, readInt644, true, 0, false, longValue, a6, 0);
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        case 25:
                            final long readInt645 = byteBufferValue.readInt64(false);
                            final int readInt3220 = byteBufferValue.readInt32(false);
                            final hyb a7 = hyb.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                            final byte b6 = 1;
                            Utilities.d.b(new Runnable() { // from class: af7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b22 = b6;
                                    hg7 hg7Var2 = hg7Var;
                                    switch (b22) {
                                        case 0:
                                            hg7Var2.getMessagesController().L0(readInt645, readInt3220, longValue, a7);
                                            break;
                                        default:
                                            hg7Var2.getMessagesController().L0(readInt645, readInt3220, longValue, a7);
                                            break;
                                    }
                                }
                            });
                            break;
                        default:
                            switch (readInt32) {
                                case jq7.k1 /* 100 */:
                                    final int readInt3221 = byteBufferValue.readInt32(false);
                                    final boolean readBool4 = byteBufferValue.readBool(false);
                                    pm.h3(new Runnable() { // from class: ye7
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            hg7.this.getSecretChatHelper().e(readInt3221, longValue, readBool4);
                                        }
                                    });
                                    break;
                                case jq7.m1 /* 102 */:
                                    pm.h3(new xe7(hg7Var, longValue, byteBufferValue.readInt64(false), byteBufferValue.readInt32(false), (byte) 3));
                                    break;
                                case jq7.n1 /* 103 */:
                                    long readInt646 = byteBufferValue.readInt64(false);
                                    int readInt3222 = byteBufferValue.readInt32(false);
                                    int readInt3223 = byteBufferValue.readInt32(false);
                                    Object a8 = i8e.a(readInt3223, byteBufferValue);
                                    if (a8 == null) {
                                        a8 = j2e.a(readInt3223, byteBufferValue);
                                    }
                                    if (a8 == null) {
                                        hg7Var.w1(longValue);
                                        break;
                                    } else {
                                        pm.h3(new y80((ih0) hg7Var, readInt646, longValue, a8, readInt3222, (byte) 7));
                                        break;
                                    }
                            }
                    }
                    byteBufferValue.reuse();
                }
            }
            queryFinalized.dispose();
        } catch (Exception e) {
            hg7Var.p(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Type inference failed for: r10v4, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v36, types: [int] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r4v29, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v20 */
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
                hg7 hg7Var = this.b;
                try {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    SparseArray sparseArray = new SparseArray();
                    arrayList.add(Long.valueOf(hg7Var.getUserConfig().e()));
                    ?? queryFinalized = hg7Var.b.queryFinalized("SELECT id, ord, unread_count, flags, title, color, entities, noanimate FROM dialog_filter WHERE 1", new Object[0]);
                    boolean z4 = false;
                    boolean z5 = false;
                    while (queryFinalized.next()) {
                        try {
                            try {
                                xc7 xc7Var = new xc7();
                                xc7Var.a = queryFinalized.intValue(r5);
                                xc7Var.f = queryFinalized.intValue(z3 ? 1 : 0);
                                xc7Var.d = -1;
                                xc7Var.e = -1;
                                xc7Var.g = queryFinalized.intValue(3);
                                xc7Var.b = queryFinalized.stringValue(4);
                                xc7Var.m = queryFinalized.intValue(5);
                                xc7Var.c = new ArrayList();
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(6);
                                if (byteBufferValue != null) {
                                    try {
                                        xc7Var.c = Vector.deserialize(byteBufferValue, new m07((byte) 28), (boolean) r5);
                                        byteBufferValue.reuse();
                                    } catch (Exception e) {
                                        e = e;
                                        sQLiteCursor = queryFinalized;
                                        z = z3;
                                        sQLitePreparedStatement = null;
                                        z2 = z;
                                        try {
                                            hg7Var.p(e, z2);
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
                                xc7Var.n = queryFinalized.intValue(7) == z3 ? z3 ? 1 : 0 : r5;
                                hg7Var.L.add(xc7Var);
                                hg7Var.M.put(xc7Var.a, xc7Var);
                                sparseArray.put(xc7Var.a, xc7Var);
                                boolean z6 = z5;
                                if (xc7Var.e < 0) {
                                    z6 = z3 ? 1 : 0;
                                }
                                int i = r5;
                                boolean z7 = z3;
                                int i2 = r5;
                                while (i < 2) {
                                    SQLiteDatabase sQLiteDatabase = hg7Var.b;
                                    if (i == 0) {
                                        r4 = sQLiteDatabase.queryFinalized("SELECT peer, pin FROM dialog_filter_pin_v2 WHERE id = " + xc7Var.a, new Object[i2]);
                                    } else {
                                        r4 = sQLiteDatabase.queryFinalized("SELECT peer FROM dialog_filter_ep WHERE id = " + xc7Var.a, new Object[i2]);
                                    }
                                    while (r4.next()) {
                                        long longValue = r4.longValue(i2);
                                        if (i == 0) {
                                            ?? r2 = z7;
                                            if (!pth.B(longValue)) {
                                                xc7Var.h.add(Long.valueOf(longValue));
                                                r2 = 1;
                                            }
                                            int intValue = r4.intValue(r2);
                                            if (intValue != Integer.MIN_VALUE) {
                                                xc7Var.j.put(longValue, intValue);
                                                if (!arrayList4.contains(Long.valueOf(longValue))) {
                                                    arrayList4.add(Long.valueOf(longValue));
                                                }
                                            }
                                        } else if (!pth.B(longValue)) {
                                            xc7Var.i.add(Long.valueOf(longValue));
                                        }
                                        if (pth.y(longValue)) {
                                            long j = -longValue;
                                            if (!arrayList2.contains(Long.valueOf(j))) {
                                                arrayList2.add(Long.valueOf(j));
                                            }
                                        } else if (!pth.D(longValue)) {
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
                                if (xc7Var.a == 0) {
                                    z4 = true;
                                }
                                z3 = true;
                                r5 = 0;
                                z5 = z6;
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
                        } catch (Exception e2) {
                            e = e2;
                            sQLiteCursor = queryFinalized;
                            z = true;
                        }
                    }
                    queryFinalized.dispose();
                    if (!z4) {
                        xc7 xc7Var2 = new xc7();
                        xc7Var2.a = 0;
                        xc7Var2.f = 0;
                        xc7Var2.m = -1;
                        xc7Var2.b = "ALL_CHATS";
                        int i4 = 0;
                        while (true) {
                            int size = hg7Var.L.size();
                            ArrayList arrayList5 = hg7Var.L;
                            if (i4 < size) {
                                ((xc7) arrayList5.get(i4)).f++;
                                i4++;
                            } else {
                                arrayList5.add(xc7Var2);
                                hg7Var.M.put(xc7Var2.a, xc7Var2);
                                sparseArray.put(xc7Var2.a, xc7Var2);
                                SQLitePreparedStatement executeFast = hg7Var.b.executeFast("REPLACE INTO dialog_filter VALUES(?, ?, ?, ?, ?, ?, ?, ?)");
                                try {
                                    executeFast.bindInteger(1, xc7Var2.a);
                                    executeFast.bindInteger(2, xc7Var2.f);
                                    executeFast.bindInteger(3, xc7Var2.d);
                                    executeFast.bindInteger(4, xc7Var2.g);
                                    executeFast.bindString(5, xc7Var2.b);
                                    executeFast.bindInteger(6, xc7Var2.m);
                                    Vector vector = new Vector(new m07((byte) 28));
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(vector.getObjectSize());
                                    vector.serializeToStream(nativeByteBuffer);
                                    executeFast.bindByteBuffer(7, nativeByteBuffer);
                                    executeFast.bindInteger(8, xc7Var2.n ? 1 : 0);
                                    executeFast.stepThis().dispose();
                                    nativeByteBuffer.reuse();
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLitePreparedStatement = executeFast;
                                    z2 = true;
                                    sQLiteCursor = null;
                                    hg7Var.p(e, z2);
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
                    Collections.sort(hg7Var.L, new pe7((byte) 0));
                    if (z5) {
                        hg7Var.i(true);
                    }
                    lmd L0 = !arrayList4.isEmpty() ? hg7Var.L0(arrayList, arrayList2, arrayList3, TextUtils.join(",", arrayList4)) : new lmd();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        hg7Var.X(TextUtils.join(",", arrayList3), arrayList8, arrayList);
                    }
                    if (!arrayList.isEmpty()) {
                        hg7Var.o0(arrayList, arrayList6, false);
                    }
                    if (!arrayList2.isEmpty()) {
                        hg7Var.T(TextUtils.join(",", arrayList2), arrayList7);
                    }
                    rd7 messagesController = hg7Var.getMessagesController();
                    ArrayList arrayList9 = new ArrayList(hg7Var.L);
                    messagesController.getClass();
                    Utilities.d.b(new hb7(messagesController, L0, arrayList8, null, 0, arrayList9, arrayList6, arrayList7, null));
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
                hg7 hg7Var2 = this.b;
                try {
                    sQLiteCursor2 = hg7Var2.b.queryFinalized("SELECT data FROM wallpapers2 WHERE 1 ORDER BY num ASC", new Object[0]);
                    try {
                        try {
                            ArrayList arrayList10 = new ArrayList();
                            while (sQLiteCursor2.next()) {
                                NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    mbd TLdeserialize = mbd.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                    if (TLdeserialize != null) {
                                        arrayList10.add(TLdeserialize);
                                    }
                                }
                            }
                            pm.h3(new og(arrayList10, b));
                        } catch (Exception e5) {
                            e = e5;
                            hg7Var2.p(e, true);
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
