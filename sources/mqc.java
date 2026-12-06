// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mqc implements rd9, sd9 {
    public final /* synthetic */ sqc a;

    public /* synthetic */ mqc(sqc sqcVar) {
        this.a = sqcVar;
    }

    @Override // rd9
    public final void c(float f, float f2, int i, View view) {
        sqc sqcVar = this.a;
        rqc rqcVar = sqcVar.E;
        if (rqcVar == null || rqcVar.b()) {
            qqc qqcVar = (qqc) view;
            if (i != sqcVar.G || sqcVar.E == null) {
                gkc gkcVar = sqcVar.m0;
                if (gkcVar == null || !((Boolean) gkcVar.f(Integer.valueOf(qqcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    sqcVar.e(qqcVar.a.a, i);
                }
            }
        }
    }

    @Override // sd9
    public final boolean d(int i, View view) {
        gkc gkcVar = this.a.b;
        if (gkcVar == null) {
            return false;
        }
        return ((Boolean) gkcVar.f(Integer.valueOf(((qqc) view).a.a), view)).booleanValue();
    }

    @Override // rd9
    public final boolean o0(View view) {
        return false;
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
    }
}
