// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class is3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms3 b;

    public /* synthetic */ is3(ms3 ms3Var, byte b) {
        this.a = b;
        this.b = ms3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ms3 ms3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ms3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = ms3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, ygc.h(ms3Var.currentAccount).n);
                                t87 t87Var = new t87(ms3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(t87Var);
                                if (intValue == 0) {
                                    arrayList.add(t87Var);
                                } else {
                                    arrayList2.add(t87Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                ms3Var.getFileLoader().m(arrayList);
                ms3Var.getFileLoader().m(arrayList2);
                ol.d3(new dx2(ms3Var, arrayList, arrayList2, (byte) 13));
                break;
            case 1:
                ms3Var.getNotificationCenter().a(ms3Var, es7.Z1);
                ms3Var.getNotificationCenter().a(ms3Var, es7.Y1);
                ms3Var.getNotificationCenter().a(ms3Var, es7.X1);
                ms3Var.getNotificationCenter().a(ms3Var, es7.W1);
                ms3Var.getNotificationCenter().a(ms3Var, es7.R1);
                ms3Var.getNotificationCenter().a(ms3Var, es7.S1);
                ms3Var.s(false);
                break;
            default:
                try {
                    ms3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
        }
    }
}
