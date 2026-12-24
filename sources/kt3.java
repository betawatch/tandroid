// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class kt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot3 b;

    public /* synthetic */ kt3(ot3 ot3Var, byte b) {
        this.a = b;
        this.b = ot3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ot3 ot3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ot3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = ot3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, znc.h(ot3Var.currentAccount).n);
                                fc7 fc7Var = new fc7(ot3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(fc7Var);
                                if (intValue == 0) {
                                    arrayList.add(fc7Var);
                                } else {
                                    arrayList2.add(fc7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                ot3Var.getFileLoader().m(arrayList);
                ot3Var.getFileLoader().m(arrayList2);
                bm.g3(new n13(ot3Var, arrayList, arrayList2, (byte) 12));
                break;
            case 1:
                ot3Var.getNotificationCenter().a(ot3Var, xw7.b2);
                ot3Var.getNotificationCenter().a(ot3Var, xw7.a2);
                ot3Var.getNotificationCenter().a(ot3Var, xw7.Z1);
                ot3Var.getNotificationCenter().a(ot3Var, xw7.Y1);
                ot3Var.getNotificationCenter().a(ot3Var, xw7.T1);
                ot3Var.getNotificationCenter().a(ot3Var, xw7.U1);
                ot3Var.s(false);
                break;
            default:
                try {
                    ot3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }
}
