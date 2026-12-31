// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba1 implements wjf, xjf, lx7 {
    public final /* synthetic */ la1 a;

    public /* synthetic */ ba1(la1 la1Var) {
        this.a = la1Var;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        return this.a.onInsetsInternal(view, qbgVar);
    }

    @Override // xjf
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = affVar.H;
        if (obj instanceof ia1) {
            this.a.f0(((ia1) obj).c, (ha1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.q0((aff) obj, (View) obj2);
    }
}
