// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class or3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr3 b;

    public /* synthetic */ or3(sr3 sr3Var, byte b) {
        this.a = b;
        this.b = sr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sr3 sr3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    sr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = sr3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, aec.h(sr3Var.currentAccount).n);
                                s67 s67Var = new s67(sr3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(s67Var);
                                if (intValue == 0) {
                                    arrayList.add(s67Var);
                                } else {
                                    arrayList2.add(s67Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                sr3Var.getFileLoader().l(arrayList);
                sr3Var.getFileLoader().l(arrayList2);
                hm.c3(new iw2(sr3Var, arrayList, arrayList2, (byte) 14));
                break;
            case 1:
                sr3Var.getNotificationCenter().a(sr3Var, op7.Z1);
                sr3Var.getNotificationCenter().a(sr3Var, op7.Y1);
                sr3Var.getNotificationCenter().a(sr3Var, op7.X1);
                sr3Var.getNotificationCenter().a(sr3Var, op7.W1);
                sr3Var.getNotificationCenter().a(sr3Var, op7.R1);
                sr3Var.getNotificationCenter().a(sr3Var, op7.S1);
                sr3Var.s(false);
                break;
            default:
                try {
                    sr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
        }
    }
}
