// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class os3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss3 b;

    public /* synthetic */ os3(ss3 ss3Var, byte b) {
        this.a = b;
        this.b = ss3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ss3 ss3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    ss3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = ss3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, uic.h(ss3Var.currentAccount).n);
                                k97 k97Var = new k97(ss3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(k97Var);
                                if (intValue == 0) {
                                    arrayList.add(k97Var);
                                } else {
                                    arrayList2.add(k97Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    if4.g(e, true);
                }
                ss3Var.getFileLoader().m(arrayList);
                ss3Var.getFileLoader().m(arrayList2);
                ul.e3(new ix2(ss3Var, arrayList, arrayList2, (byte) 13));
                break;
            case 1:
                ss3Var.getNotificationCenter().a(ss3Var, yt7.b2);
                ss3Var.getNotificationCenter().a(ss3Var, yt7.a2);
                ss3Var.getNotificationCenter().a(ss3Var, yt7.Z1);
                ss3Var.getNotificationCenter().a(ss3Var, yt7.Y1);
                ss3Var.getNotificationCenter().a(ss3Var, yt7.T1);
                ss3Var.getNotificationCenter().a(ss3Var, yt7.U1);
                ss3Var.s(false);
                break;
            default:
                try {
                    ss3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
        }
    }
}
