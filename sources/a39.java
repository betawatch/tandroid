// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a39 implements efc, ffc {
    public final /* synthetic */ f39 a;

    public /* synthetic */ a39(f39 f39Var) {
        this.a = f39Var;
    }

    @Override // ffc
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (tacVar.a == 16) {
            Object obj = tacVar.H;
            if (!(obj instanceof i39) || !((i39) obj).g) {
                this.a.g0(tacVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.e0((tac) obj, (View) obj2);
    }
}
