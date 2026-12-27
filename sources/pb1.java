// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pb1(byte b, Object obj, boolean z) {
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
                gc1 gc1Var = (gc1) obj;
                if (tLObject != null) {
                    tkc tkcVar = (tkc) tLObject;
                    hbc hbcVar = new hbc();
                    hbcVar.messages = tkcVar.messages;
                    hbcVar.pts = tkcVar.pts;
                    hbcVar.pts_count = tkcVar.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(hbcVar);
                    gc1Var.getMessagesController().f4(tL_updates, false);
                    if (tkcVar.offset != 0) {
                        i4d i4dVar = new i4d();
                        i4dVar.revoke = z;
                        gc1Var.getConnectionsManager().sendRequest(i4dVar, new pb1(b2, gc1Var, z));
                        break;
                    }
                }
                break;
            case 1:
                an.h3(new pn7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                cd2 cd2Var = (cd2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    cd2Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.h3(new lfe((byte) 11, cd2Var, z));
                    break;
                } else {
                    an.h3(new vc2(cd2Var, (byte) 4));
                    break;
                }
            case 3:
                an.h3(new fi(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                an.h3(new pn7(obj, (Object) tLObject, z, (byte) 22));
                break;
            case 5:
                an.h3(new fi(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                kq7 kq7Var = (kq7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            x9c x9cVar = updates.updates.get(i);
                            if ((x9cVar instanceof tcc) && (poll = ((tcc) x9cVar).poll) != null && !poll.closed) {
                                kq7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    kq7Var.f4(updates, false);
                    break;
                }
                break;
            case 7:
                an.h3(new np7(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                break;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                an.h3(new np7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                break;
            case 9:
                an.h3(new m98((nn8) obj, tL_error, tLObject, z));
                break;
            case 10:
                bq8 bq8Var = (bq8) obj;
                if (tLObject != null) {
                    an.h3(new y47((Object) bq8Var, (Object) tLObject, z, (byte) 12));
                    break;
                }
                break;
            case 11:
                ybe ybeVar = (ybe) obj;
                ybeVar.getClass();
                an.h3(new np7((Object) ybeVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                break;
            default:
                an.h3(new jbe(obj, (Object) tLObject, z, (byte) 6));
                break;
        }
    }
}
