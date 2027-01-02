// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class t75 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e85 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ t75(e85 e85Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = e85Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        long j;
        int i;
        x1d x1dVar;
        y1d y1dVar;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                k75 k75Var = (k75) obj3;
                kvd kvdVar = (kvd) obj;
                bvb bvbVar = (bvb) obj2;
                e85 e85Var = this.b;
                c cVar = e85Var.b;
                if (bvbVar == null && kvdVar != null) {
                    ArrayList<x1d> arrayList = kvdVar.requests;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        j = this.c;
                        i = this.d;
                        if (i2 < size) {
                            x1d x1dVar2 = arrayList.get(i2);
                            i2++;
                            x1d x1dVar3 = x1dVar2;
                            if (x1dVar3.session_id == j && x1dVar3.msg_id == i) {
                                x1dVar = x1dVar3;
                            }
                        } else {
                            x1dVar = null;
                        }
                    }
                    if (x1dVar != null && (y1dVar = kvdVar.session) != null && y1dVar.id == j && x1dVar.expires > e85Var.f.getCurrentTime()) {
                        cVar.H(true, false, false, new u75(e85Var, k75Var, kvdVar, x1dVar, cVar.A(), cVar.G() != null ? (byte[]) cVar.G().clone() : null, j, i));
                        break;
                    } else {
                        e85Var.h = false;
                        k75Var.a(null, "This request has expired or has already been answered");
                        break;
                    }
                } else {
                    e85Var.h = false;
                    k75Var.a(null, e85.z(bvbVar, "getPending"));
                    break;
                }
                break;
            default:
                xjf xjfVar = (xjf) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                bvb bvbVar2 = (bvb) obj2;
                if (bvbVar2 != null || !dja.b(xfb.b, tLEnumObject)) {
                    xjfVar.a(e85.z(bvbVar2, "closeSession"));
                    break;
                } else {
                    this.b.d(this.d, this.c, xjfVar);
                    break;
                }
                break;
        }
    }
}
