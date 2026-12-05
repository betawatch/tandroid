// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ks3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os3 b;

    public /* synthetic */ ks3(os3 os3Var, byte b) {
        this.a = b;
        this.b = os3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        os3 os3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    os3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = os3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, nic.h(os3Var.currentAccount).n);
                                e97 e97Var = new e97(os3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(e97Var);
                                if (intValue == 0) {
                                    arrayList.add(e97Var);
                                } else {
                                    arrayList2.add(e97Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                os3Var.getFileLoader().m(arrayList);
                os3Var.getFileLoader().m(arrayList2);
                pl.e3(new dx2(os3Var, arrayList, arrayList2, (byte) 13));
                break;
            case 1:
                os3Var.getNotificationCenter().a(os3Var, rt7.b2);
                os3Var.getNotificationCenter().a(os3Var, rt7.a2);
                os3Var.getNotificationCenter().a(os3Var, rt7.Z1);
                os3Var.getNotificationCenter().a(os3Var, rt7.Y1);
                os3Var.getNotificationCenter().a(os3Var, rt7.T1);
                os3Var.getNotificationCenter().a(os3Var, rt7.U1);
                os3Var.s(false);
                break;
            default:
                try {
                    os3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
        }
    }
}
