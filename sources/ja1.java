// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja1 implements vmc, wmc, vz7 {
    public final /* synthetic */ wa1 a;

    public /* synthetic */ ja1(wa1 wa1Var) {
        this.a = wa1Var;
    }

    @Override // wmc
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = gicVar.H;
        if (obj instanceof ta1) {
            this.a.b0(((ta1) obj).c, (sa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.k0((gic) obj, (View) obj2);
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        return this.a.onInsetsInternal(view, nddVar);
    }
}
