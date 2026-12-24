// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ex3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix3 b;

    public /* synthetic */ ex3(ix3 ix3Var, byte b) {
        this.a = b;
        this.b = ix3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ix3 ix3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ix3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = ix3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, hwc.h(ix3Var.currentAccount).n);
                                fi7 fi7Var = new fi7(ix3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(fi7Var);
                                if (intValue == 0) {
                                    arrayList.add(fi7Var);
                                } else {
                                    arrayList2.add(fi7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                ix3Var.getFileLoader().m(arrayList);
                ix3Var.getFileLoader().m(arrayList2);
                cn.g3(new x33(ix3Var, arrayList, arrayList2, (byte) 12));
                break;
            case 1:
                ix3Var.getNotificationCenter().a(ix3Var, j38.b2);
                ix3Var.getNotificationCenter().a(ix3Var, j38.a2);
                ix3Var.getNotificationCenter().a(ix3Var, j38.Z1);
                ix3Var.getNotificationCenter().a(ix3Var, j38.Y1);
                ix3Var.getNotificationCenter().a(ix3Var, j38.T1);
                ix3Var.getNotificationCenter().a(ix3Var, j38.U1);
                ix3Var.s(false);
                break;
            default:
                try {
                    ix3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
        }
    }
}
