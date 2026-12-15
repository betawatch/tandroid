// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja1 implements omc, pmc, sz7 {
    public final /* synthetic */ wa1 a;

    public /* synthetic */ ja1(wa1 wa1Var) {
        this.a = wa1Var;
    }

    @Override // pmc
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = zhcVar.H;
        if (obj instanceof ta1) {
            this.a.b0(((ta1) obj).c, (sa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.k0((zhc) obj, (View) obj2);
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        return this.a.onInsetsInternal(view, eddVar);
    }
}
