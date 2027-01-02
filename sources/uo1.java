// default package

import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo1 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uo1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // yjf
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ku1 ku1Var = (ku1) obj3;
                View view = (View) obj2;
                ku1Var.t6((URLSpan) obj, false, ku1Var.A5, view instanceof nb2 ? (nb2) view : null);
                return Boolean.TRUE;
            case 1:
                return rj8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                bta btaVar = (bta) obj3;
                cwc cwcVar = (cwc) obj;
                ((xjf) obj2).a(cwcVar);
                dsa dsaVar = btaVar.Z1.Q;
                for (bsa bsaVar : dsaVar.n) {
                    if (bsaVar != null) {
                        cwc cwcVar2 = bsaVar.r;
                        if (cwcVar2 == null) {
                            cwcVar2 = null;
                        }
                        if (cwcVar2 == cwcVar) {
                            bsaVar.c(true);
                        }
                    }
                }
                return new rq6((Object) btaVar, (Object) cwcVar, (Object) new qe9(dsaVar, cwcVar, (byte) 18), (byte) 12);
        }
    }
}
