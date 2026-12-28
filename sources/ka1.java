// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ka1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ka1(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ojc ojcVar;
        byte b = this.a;
        byte b2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                za1 za1Var = (za1) obj;
                if (tLObject != null) {
                    v9d v9dVar = (v9d) tLObject;
                    juc jucVar = new juc();
                    jucVar.messages = v9dVar.messages;
                    jucVar.pts = v9dVar.pts;
                    jucVar.pts_count = v9dVar.pts_count;
                    jzc jzcVar = new jzc();
                    jzcVar.updates.add(jucVar);
                    za1Var.getMessagesController().f4(jzcVar, false);
                    if (v9dVar.offset != 0) {
                        kwd kwdVar = new kwd();
                        kwdVar.revoke = z;
                        za1Var.getConnectionsManager().sendRequest(kwdVar, new ka1(za1Var, z, b2));
                        break;
                    }
                }
                break;
            case 1:
                nm.h3(new eg7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                ab2 ab2Var = (ab2) obj;
                if (tLObject instanceof ezc) {
                    ab2Var.getMessagesController().f4((ezc) tLObject, false);
                    nm.h3(new a6f(ab2Var, z, (byte) 11));
                    break;
                } else {
                    nm.h3(new ta2(ab2Var, (byte) 4));
                    break;
                }
            case 3:
                nm.h3(new di(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                nm.h3(new eg7(obj, (Object) tLObject, z, (byte) 22));
                break;
            case 5:
                nm.h3(new di(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                gj7 gj7Var = (gj7) obj;
                if (tL_error == null) {
                    ezc ezcVar = (ezc) tLObject;
                    if (z) {
                        for (int i = 0; i < ezcVar.updates.size(); i++) {
                            zsc zscVar = ezcVar.updates.get(i);
                            if ((zscVar instanceof vvc) && (ojcVar = ((vvc) zscVar).poll) != null && !ojcVar.closed) {
                                gj7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    gj7Var.f4(ezcVar, false);
                    break;
                }
                break;
            case 7:
                nm.h3(new ki7(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                break;
            case 8:
                m mVar = (m) obj;
                mVar.getClass();
                nm.h3(new ki7((Object) mVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                break;
            case 9:
                nm.h3(new o28((jf8) obj, tL_error, tLObject, z));
                break;
            case 10:
                sh8 sh8Var = (sh8) obj;
                if (tLObject != null) {
                    nm.h3(new dy6((Object) sh8Var, (Object) tLObject, z, (byte) 12));
                    break;
                }
                break;
            case 11:
                q2f q2fVar = (q2f) obj;
                q2fVar.getClass();
                nm.h3(new ki7((Object) q2fVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                break;
            default:
                nm.h3(new c2f(obj, (Object) tLObject, z, (byte) 6));
                break;
        }
    }
}
