// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ht3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt3 b;

    public /* synthetic */ ht3(lt3 lt3Var, byte b) {
        this.a = b;
        this.b = lt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lt3 lt3Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    lt3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    SQLiteCursor queryFinalized = lt3Var.getMessagesStorage().b.queryFinalized("SELECT data, state FROM downloading_documents ORDER BY date DESC", new Object[0]);
                    while (queryFinalized.next()) {
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                        int intValue = queryFinalized.intValue(1);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                TLdeserialize.readAttachPath(byteBufferValue, ilc.h(lt3Var.currentAccount).n);
                                db7 db7Var = new db7(lt3Var.currentAccount, TLdeserialize, false, false);
                                arrayList3.add(db7Var);
                                if (intValue == 0) {
                                    arrayList.add(db7Var);
                                } else {
                                    arrayList2.add(db7Var);
                                }
                            }
                            byteBufferValue.reuse();
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                lt3Var.getFileLoader().m(arrayList);
                lt3Var.getFileLoader().m(arrayList2);
                bm.f3(new g33(lt3Var, arrayList, arrayList2, (byte) 11));
                break;
            case 1:
                lt3Var.getNotificationCenter().a(lt3Var, uv7.b2);
                lt3Var.getNotificationCenter().a(lt3Var, uv7.a2);
                lt3Var.getNotificationCenter().a(lt3Var, uv7.Z1);
                lt3Var.getNotificationCenter().a(lt3Var, uv7.Y1);
                lt3Var.getNotificationCenter().a(lt3Var, uv7.T1);
                lt3Var.getNotificationCenter().a(lt3Var, uv7.U1);
                lt3Var.s(false);
                break;
            default:
                try {
                    lt3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
        }
    }
}
