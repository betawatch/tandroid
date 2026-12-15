// default package

import android.graphics.Bitmap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r8d implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ r8d(Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        TLObject tLObject = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                y8d y8dVar = (y8d) obj2;
                y8dVar.getClass();
                bm.f3(new f0d(y8dVar, (x8d) tLObject, (Bitmap) obj, (byte) 12));
                break;
            default:
                TLRPC.Message message = (TLRPC.Message) tLObject;
                oj7 messagesController = ((qv1) obj2).a.getMessagesController();
                long n = si3.n(message.peer_id);
                messagesController.t(message.id, -1, n, (String) obj, true);
                break;
        }
    }
}
