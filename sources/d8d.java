// default package

import android.graphics.Bitmap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d8d implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ d8d(Object obj, TLObject tLObject, byte b) {
        this.a = b;
        this.b = obj;
        this.c = tLObject;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        TLObject tLObject = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                l8d l8dVar = (l8d) obj2;
                l8dVar.getClass();
                bm.f3(new szc(l8dVar, (k8d) tLObject, (Bitmap) obj, (byte) 12));
                break;
            default:
                TLRPC.Message message = (TLRPC.Message) tLObject;
                ij7 messagesController = ((qv1) obj2).a.getMessagesController();
                long n = ri3.n(message.peer_id);
                messagesController.t(message.id, -1, n, (String) obj, true);
                break;
        }
    }
}
