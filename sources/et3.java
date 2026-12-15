// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class et3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it3 b;

    public /* synthetic */ et3(it3 it3Var, byte b) {
        this.a = b;
        this.b = it3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        it3 it3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    it3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = it3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, wkc.h(it3Var.currentAccount).n);
                                xa7 xa7Var = new xa7(it3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(xa7Var);
                                if (intValue == 0) {
                                    arrayList.add(xa7Var);
                                } else {
                                    arrayList2.add(xa7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                it3Var.getFileLoader().m(arrayList);
                it3Var.getFileLoader().m(arrayList2);
                bm.f3(new g33(it3Var, arrayList, arrayList2, (byte) 11));
                break;
            case 1:
                it3Var.getNotificationCenter().a(it3Var, ov7.b2);
                it3Var.getNotificationCenter().a(it3Var, ov7.a2);
                it3Var.getNotificationCenter().a(it3Var, ov7.Z1);
                it3Var.getNotificationCenter().a(it3Var, ov7.Y1);
                it3Var.getNotificationCenter().a(it3Var, ov7.T1);
                it3Var.getNotificationCenter().a(it3Var, ov7.U1);
                it3Var.s(false);
                break;
            default:
                try {
                    it3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}
