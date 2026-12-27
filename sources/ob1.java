// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ob1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.Poll poll;
        byte b = this.a;
        byte b2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                fc1 fc1Var = (fc1) obj;
                if (tLObject != null) {
                    ljc ljcVar = (ljc) tLObject;
                    z9c z9cVar = new z9c();
                    z9cVar.messages = ljcVar.messages;
                    z9cVar.pts = ljcVar.pts;
                    z9cVar.pts_count = ljcVar.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(z9cVar);
                    fc1Var.getMessagesController().f4(tL_updates, false);
                    if (ljcVar.offset != 0) {
                        a3d a3dVar = new a3d();
                        a3dVar.revoke = z;
                        fc1Var.getConnectionsManager().sendRequest(a3dVar, new ob1(b2, fc1Var, z));
                        break;
                    }
                }
                break;
            case 1:
                an.h3(new an7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                bd2 bd2Var = (bd2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    bd2Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.h3(new zde((byte) 11, bd2Var, z));
                    break;
                } else {
                    an.h3(new uc2(bd2Var, (byte) 4));
                    break;
                }
            case 3:
                an.h3(new fi(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                an.h3(new an7(obj, (Object) tLObject, z, (byte) 22));
                break;
            case 5:
                an.h3(new fi(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                wp7 wp7Var = (wp7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            p8c p8cVar = updates.updates.get(i);
                            if ((p8cVar instanceof lbc) && (poll = ((lbc) p8cVar).poll) != null && !poll.closed) {
                                wp7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    wp7Var.f4(updates, false);
                    break;
                }
                break;
            case 7:
                an.h3(new zo7(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                break;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                an.h3(new zo7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                break;
            case 9:
                an.h3(new h98((nm8) obj, tL_error, tLObject, z));
                break;
            case 10:
                bp8 bp8Var = (bp8) obj;
                if (tLObject != null) {
                    an.h3(new k47((Object) bp8Var, (Object) tLObject, z, (byte) 12));
                    break;
                }
                break;
            case 11:
                mae maeVar = (mae) obj;
                maeVar.getClass();
                an.h3(new zo7((Object) maeVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                break;
            default:
                an.h3(new x9e(obj, (Object) tLObject, z, (byte) 6));
                break;
        }
    }
}
