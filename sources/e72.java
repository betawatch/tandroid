// default package

import android.text.Editable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class e72 implements i42, m12 {
    public final /* synthetic */ k72 a;
    public final /* synthetic */ f12 b;

    public /* synthetic */ e72(k72 k72Var, f12 f12Var) {
        this.a = k72Var;
        this.b = f12Var;
    }

    @Override // i42
    public final void d(fec fecVar, int i, boolean z, int i2, long j) {
        f12 f12Var = this.b;
        if (fecVar == null || fecVar.geo == null) {
            f12Var.V(true);
            return;
        }
        wjc wjcVar = new wjc();
        wjcVar.geo = fecVar.geo;
        wjcVar.zoom = 15;
        wjcVar.w = 600;
        wjcVar.h = 400;
        k72 k72Var = this.a;
        k72Var.N.W1(wjcVar);
        k72Var.s0(true);
        f12Var.V(true);
    }

    @Override // m12
    public final void e(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.N.f2((n57) arrayList.get(0));
        }
        this.b.V(true);
    }
}
