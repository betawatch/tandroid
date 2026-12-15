// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class gt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt3 b;

    public /* synthetic */ gt3(kt3 kt3Var, byte b) {
        this.a = b;
        this.b = kt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kt3 kt3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    kt3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = kt3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, dlc.h(kt3Var.currentAccount).n);
                                ab7 ab7Var = new ab7(kt3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(ab7Var);
                                if (intValue == 0) {
                                    arrayList.add(ab7Var);
                                } else {
                                    arrayList2.add(ab7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    bg4.g(e, true);
                }
                kt3Var.getFileLoader().m(arrayList);
                kt3Var.getFileLoader().m(arrayList2);
                bm.f3(new g33(kt3Var, arrayList, arrayList2, (byte) 11));
                break;
            case 1:
                kt3Var.getNotificationCenter().a(kt3Var, rv7.b2);
                kt3Var.getNotificationCenter().a(kt3Var, rv7.a2);
                kt3Var.getNotificationCenter().a(kt3Var, rv7.Z1);
                kt3Var.getNotificationCenter().a(kt3Var, rv7.Y1);
                kt3Var.getNotificationCenter().a(kt3Var, rv7.T1);
                kt3Var.getNotificationCenter().a(kt3Var, rv7.U1);
                kt3Var.s(false);
                break;
            default:
                try {
                    kt3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
        }
    }
}
