// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class i1b implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ i1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        TLRPC.Message message;
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                v4bVar.dismiss();
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    v4bVar.P0 = true;
                }
                v4bVar.dismiss();
                break;
            case 2:
                sid sidVar = (sid) obj;
                if (sidVar != null) {
                    v4bVar.s3 = sidVar.sample_attributes;
                    v4bVar.t3 = sidVar.prices;
                    v4bVar.u3 = sidVar.next_prices;
                    v4bVar.e2();
                    break;
                } else {
                    v4bVar.getClass();
                    break;
                }
            default:
                voc vocVar = (voc) obj;
                v4bVar.K2 = false;
                v4bVar.L2 = true;
                if (vocVar != null) {
                    v4bVar.q3 = Boolean.valueOf(vocVar.unsaved);
                    dc7 dc7Var = v4bVar.E2;
                    if (dc7Var != null && (message = dc7Var.k) != null) {
                        aec aecVar = message.action;
                        if (aecVar instanceof ygc) {
                            ygc ygcVar = (ygc) aecVar;
                            boolean z = ygcVar.saved;
                            boolean z2 = !vocVar.unsaved;
                            if (z != z2) {
                                ygcVar.saved = z2;
                            }
                        } else if (aecVar instanceof ugc) {
                            ugc ugcVar = (ugc) aecVar;
                            boolean z3 = ugcVar.saved;
                            boolean z4 = !vocVar.unsaved;
                            if (z3 != z4) {
                                ugcVar.saved = z4;
                            }
                        }
                        v4bVar.l2(dc7Var, null);
                        break;
                    }
                }
                break;
        }
    }
}
