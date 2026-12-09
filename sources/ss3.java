// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ss3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ws3 b;

    public /* synthetic */ ss3(ws3 ws3Var, byte b) {
        this.a = b;
        this.b = ws3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ws3 ws3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ws3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = ws3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, njc.h(ws3Var.currentAccount).n);
                                pa7 pa7Var = new pa7(ws3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(pa7Var);
                                if (intValue == 0) {
                                    arrayList.add(pa7Var);
                                } else {
                                    arrayList2.add(pa7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                ws3Var.getFileLoader().m(arrayList);
                ws3Var.getFileLoader().m(arrayList2);
                bm.f3(new nx2(ws3Var, arrayList, arrayList2, (byte) 13));
                break;
            case 1:
                ws3Var.getNotificationCenter().a(ws3Var, dv7.b2);
                ws3Var.getNotificationCenter().a(ws3Var, dv7.a2);
                ws3Var.getNotificationCenter().a(ws3Var, dv7.Z1);
                ws3Var.getNotificationCenter().a(ws3Var, dv7.Y1);
                ws3Var.getNotificationCenter().a(ws3Var, dv7.T1);
                ws3Var.getNotificationCenter().a(ws3Var, dv7.U1);
                ws3Var.s(false);
                break;
            default:
                try {
                    ws3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
        }
    }
}
