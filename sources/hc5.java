// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hc5 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc5 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hc5(sc5 sc5Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = sc5Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        long j;
        int i;
        rsc rscVar;
        ssc sscVar;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                yb5 yb5Var = (yb5) obj3;
                jjd jjdVar = (jjd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                sc5 sc5Var = this.b;
                c cVar = sc5Var.b;
                if (tL_error == null && jjdVar != null) {
                    ArrayList<rsc> arrayList = jjdVar.requests;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        j = this.c;
                        i = this.d;
                        if (i2 < size) {
                            rsc rscVar2 = arrayList.get(i2);
                            i2++;
                            rsc rscVar3 = rscVar2;
                            if (rscVar3.session_id == j && rscVar3.msg_id == i) {
                                rscVar = rscVar3;
                            }
                        } else {
                            rscVar = null;
                        }
                    }
                    if (rscVar != null && (sscVar = jjdVar.session) != null && sscVar.id == j && rscVar.expires > sc5Var.f.getCurrentTime()) {
                        cVar.H(true, false, false, new ic5(sc5Var, yb5Var, jjdVar, rscVar, cVar.A(), cVar.G() != null ? (byte[]) cVar.G().clone() : null, j, i));
                        break;
                    } else {
                        sc5Var.h = false;
                        yb5Var.a(null, "This request has expired or has already been answered");
                        break;
                    }
                } else {
                    sc5Var.h = false;
                    yb5Var.a(null, sc5.z(tL_error, "getPending"));
                    break;
                }
                break;
            default:
                d8f d8fVar = (d8f) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null || !emb.d(hqb.b, tLEnumObject)) {
                    d8fVar.a(sc5.z(tL_error2, "closeSession"));
                    break;
                } else {
                    this.b.d(this.d, this.c, d8fVar);
                    break;
                }
                break;
        }
    }
}
