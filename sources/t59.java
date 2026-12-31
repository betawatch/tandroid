// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class t59 implements wjf, xjf {
    public final /* synthetic */ y59 a;

    public /* synthetic */ t59(y59 y59Var) {
        this.a = y59Var;
    }

    @Override // xjf
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (affVar.a == 16) {
            Object obj = affVar.H;
            if (!(obj instanceof b69) || !((b69) obj).g) {
                this.a.p0(affVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.n0((aff) obj, (View) obj2);
    }
}
