// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class rq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq3 b;

    public /* synthetic */ rq3(vq3 vq3Var, byte b) {
        this.a = b;
        this.b = vq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vq3 vq3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    vq3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = vq3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, pdc.h(vq3Var.currentAccount).n);
                                y57 y57Var = new y57(vq3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(y57Var);
                                if (intValue == 0) {
                                    arrayList.add(y57Var);
                                } else {
                                    arrayList2.add(y57Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                vq3Var.getFileLoader().m(arrayList);
                vq3Var.getFileLoader().m(arrayList2);
                gl.d3(new lv2(vq3Var, arrayList, arrayList2, (byte) 14));
                break;
            case 1:
                vq3Var.getNotificationCenter().a(vq3Var, ep7.Z1);
                vq3Var.getNotificationCenter().a(vq3Var, ep7.Y1);
                vq3Var.getNotificationCenter().a(vq3Var, ep7.X1);
                vq3Var.getNotificationCenter().a(vq3Var, ep7.W1);
                vq3Var.getNotificationCenter().a(vq3Var, ep7.R1);
                vq3Var.getNotificationCenter().a(vq3Var, ep7.S1);
                vq3Var.s(false);
                break;
            default:
                try {
                    vq3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
        }
    }
}
