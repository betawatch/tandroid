// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r99 implements omc, pmc {
    public final /* synthetic */ w99 a;

    public /* synthetic */ r99(w99 w99Var) {
        this.a = w99Var;
    }

    @Override // pmc
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (zhcVar.a == 16) {
            Object obj = zhcVar.H;
            if (!(obj instanceof z99) || !((z99) obj).g) {
                this.a.j0(zhcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.h0((zhc) obj, (View) obj2);
    }
}
