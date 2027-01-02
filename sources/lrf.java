// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lrf implements p79, q79 {
    public final /* synthetic */ rrf a;

    public /* synthetic */ lrf(rrf rrfVar) {
        this.a = rrfVar;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        rjf rjfVar = this.a.b;
        if (rjfVar == null) {
            return false;
        }
        return ((Boolean) rjfVar.h(Integer.valueOf(((prf) view).a.a), view)).booleanValue();
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        rrf rrfVar = this.a;
        qrf qrfVar = rrfVar.H;
        if (qrfVar == null || qrfVar.c()) {
            prf prfVar = (prf) view;
            if (i != rrfVar.J || rrfVar.H == null) {
                rjf rjfVar = rrfVar.p0;
                if (rjfVar == null || !((Boolean) rjfVar.h(Integer.valueOf(prfVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    rrfVar.f(prfVar.a.a, i);
                }
            }
        }
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
