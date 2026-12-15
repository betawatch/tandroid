// default package

import android.graphics.Bitmap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m8d implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ m8d(Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        TLObject tLObject = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                u8d u8dVar = (u8d) obj2;
                u8dVar.getClass();
                bm.f3(new b0d(u8dVar, (t8d) tLObject, (Bitmap) obj, (byte) 12));
                break;
            default:
                TLRPC.Message message = (TLRPC.Message) tLObject;
                lj7 messagesController = ((qv1) obj2).a.getMessagesController();
                long n = si3.n(message.peer_id);
                messagesController.t(message.id, -1, n, (String) obj, true);
                break;
        }
    }
}
