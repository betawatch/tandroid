// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab1 implements wvc, xvc, i68 {
    public final /* synthetic */ nb1 a;

    public /* synthetic */ ab1(nb1 nb1Var) {
        this.a = nb1Var;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        return this.a.onInsetsInternal(view, codVar);
    }

    @Override // xvc
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = zqcVar.H;
        if (obj instanceof kb1) {
            this.a.h0(((kb1) obj).c, (jb1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.q0((zqc) obj, (View) obj2);
    }
}
