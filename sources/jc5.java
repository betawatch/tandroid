// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class jc5 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jc5(uc5 uc5Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = uc5Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        long j;
        int i;
        kvc kvcVar;
        lvc lvcVar;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                ac5 ac5Var = (ac5) obj3;
                dmd dmdVar = (dmd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                uc5 uc5Var = this.b;
                c cVar = uc5Var.b;
                if (tL_error == null && dmdVar != null) {
                    ArrayList<kvc> arrayList = dmdVar.requests;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        j = this.c;
                        i = this.d;
                        if (i2 < size) {
                            kvc kvcVar2 = arrayList.get(i2);
                            i2++;
                            kvc kvcVar3 = kvcVar2;
                            if (kvcVar3.session_id == j && kvcVar3.msg_id == i) {
                                kvcVar = kvcVar3;
                            }
                        } else {
                            kvcVar = null;
                        }
                    }
                    if (kvcVar != null && (lvcVar = dmdVar.session) != null && lvcVar.id == j && kvcVar.expires > uc5Var.f.getCurrentTime()) {
                        cVar.H(true, false, false, new kc5(uc5Var, ac5Var, dmdVar, kvcVar, cVar.A(), cVar.G() != null ? (byte[]) cVar.G().clone() : null, j, i));
                        break;
                    } else {
                        uc5Var.h = false;
                        ac5Var.a(null, "This request has expired or has already been answered");
                        break;
                    }
                } else {
                    uc5Var.h = false;
                    ac5Var.a(null, uc5.z(tL_error, "getPending"));
                    break;
                }
                break;
            default:
                ubf ubfVar = (ubf) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null || !mob.d(psb.b, tLEnumObject)) {
                    ubfVar.a(uc5.z(tL_error2, "closeSession"));
                    break;
                } else {
                    this.b.d(this.d, this.c, ubfVar);
                    break;
                }
                break;
        }
    }
}
