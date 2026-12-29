// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class la1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ la1(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gmc gmcVar;
        byte b = this.a;
        byte b2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ab1 ab1Var = (ab1) obj;
                if (tLObject != null) {
                    pcd pcdVar = (pcd) tLObject;
                    bxc bxcVar = new bxc();
                    bxcVar.messages = pcdVar.messages;
                    bxcVar.pts = pcdVar.pts;
                    bxcVar.pts_count = pcdVar.pts_count;
                    d2d d2dVar = new d2d();
                    d2dVar.updates.add(bxcVar);
                    ab1Var.getMessagesController().d4(d2dVar, false);
                    if (pcdVar.offset != 0) {
                        fzd fzdVar = new fzd();
                        fzdVar.revoke = z;
                        ab1Var.getConnectionsManager().sendRequest(fzdVar, new la1(ab1Var, z, b2));
                        break;
                    }
                }
                break;
            case 1:
                nm.h3(new lh7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                bb2 bb2Var = (bb2) obj;
                if (tLObject instanceof y1d) {
                    bb2Var.getMessagesController().d4((y1d) tLObject, false);
                    nm.h3(new s9f(bb2Var, z, (byte) 11));
                    break;
                } else {
                    nm.h3(new ua2(bb2Var, (byte) 4));
                    break;
                }
            case 3:
                nm.h3(new di(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                nm.h3(new lh7(obj, (Object) tLObject, z, (byte) 22));
                break;
            case 5:
                nm.h3(new di(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                mk7 mk7Var = (mk7) obj;
                if (tL_error == null) {
                    y1d y1dVar = (y1d) tLObject;
                    if (z) {
                        for (int i = 0; i < y1dVar.updates.size(); i++) {
                            rvc rvcVar = y1dVar.updates.get(i);
                            if ((rvcVar instanceof oyc) && (gmcVar = ((oyc) rvcVar).poll) != null && !gmcVar.closed) {
                                mk7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    mk7Var.d4(y1dVar, false);
                    break;
                }
                break;
            case 7:
                nm.h3(new pj7(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                break;
            case 8:
                m mVar = (m) obj;
                mVar.getClass();
                nm.h3(new pj7((Object) mVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                break;
            case 9:
                nm.h3(new s28((bh8) obj, tL_error, tLObject, z));
                break;
            case 10:
                kj8 kj8Var = (kj8) obj;
                if (tLObject != null) {
                    nm.h3(new kz6((Object) kj8Var, (Object) tLObject, z, (byte) 12));
                    break;
                }
                break;
            case 11:
                i6f i6fVar = (i6f) obj;
                i6fVar.getClass();
                nm.h3(new pj7((Object) i6fVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                break;
            default:
                nm.h3(new u5f(obj, (Object) tLObject, z, (byte) 6));
                break;
        }
    }
}
