// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r91 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r91(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        aoc aocVar;
        byte b = this.a;
        byte b2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                fa1 fa1Var = (fa1) obj;
                if (tLObject != null) {
                    zkd zkdVar = (zkd) tLObject;
                    o3d o3dVar = new o3d();
                    o3dVar.messages = zkdVar.messages;
                    o3dVar.pts = zkdVar.pts;
                    o3dVar.pts_count = zkdVar.pts_count;
                    p8d p8dVar = new p8d();
                    p8dVar.updates.add(o3dVar);
                    fa1Var.getMessagesController().d4(p8dVar, false);
                    if (zkdVar.offset != 0) {
                        l8e l8eVar = new l8e();
                        l8eVar.revoke = z;
                        fa1Var.getConnectionsManager().sendRequest(l8eVar, new r91(fa1Var, z, b2));
                        break;
                    }
                }
                break;
            case 1:
                pm.h3(new xa7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                b92 b92Var = (b92) obj;
                if (tLObject instanceof k8d) {
                    b92Var.getMessagesController().d4((k8d) tLObject, false);
                    pm.h3(new xhf(b92Var, z, (byte) 11));
                    break;
                } else {
                    pm.h3(new u82(b92Var, (byte) 4));
                    break;
                }
            case 3:
                pm.h3(new hi(obj, (Object) bvbVar, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                pm.h3(new xa7(obj, (Object) tLObject, z, (byte) 22));
                break;
            case 5:
                pm.h3(new hi(obj, (Object) bvbVar, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                rd7 rd7Var = (rd7) obj;
                if (bvbVar == null) {
                    k8d k8dVar = (k8d) tLObject;
                    if (z) {
                        for (int i = 0; i < k8dVar.updates.size(); i++) {
                            e2d e2dVar = k8dVar.updates.get(i);
                            if ((e2dVar instanceof a5d) && (aocVar = ((a5d) e2dVar).poll) != null && !aocVar.closed) {
                                rd7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    rd7Var.d4(k8dVar, false);
                    break;
                }
                break;
            case 7:
                pm.h3(new uc7(obj, (Object) bvbVar, (Object) tLObject, this.b, (byte) 8));
                break;
            case 8:
                m mVar = (m) obj;
                mVar.getClass();
                pm.h3(new uc7((Object) mVar, (Object) bvbVar, (Object) tLObject, this.b, (byte) 10));
                break;
            case 9:
                pm.h3(new uv7((n98) obj, bvbVar, tLObject, z));
                break;
            case 10:
                wb8 wb8Var = (wb8) obj;
                if (tLObject != null) {
                    pm.h3(new pq6((Object) wb8Var, (Object) tLObject, z, (byte) 12));
                    break;
                }
                break;
            case 11:
                mef mefVar = (mef) obj;
                mefVar.getClass();
                pm.h3(new uc7((Object) mefVar, (Object) bvbVar, (Object) tLObject, this.b, (byte) 19));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, bvbVar);
                break;
            default:
                pm.h3(new zdf(obj, (Object) tLObject, z, (byte) 6));
                break;
        }
    }
}
