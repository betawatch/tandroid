// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja1 implements xmc, ymc, wz7 {
    public final /* synthetic */ wa1 a;

    public /* synthetic */ ja1(wa1 wa1Var) {
        this.a = wa1Var;
    }

    @Override // ymc
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = iicVar.H;
        if (obj instanceof ta1) {
            this.a.b0(((ta1) obj).c, (sa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.k0((iic) obj, (View) obj2);
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        return this.a.onInsetsInternal(view, pddVar);
    }
}
