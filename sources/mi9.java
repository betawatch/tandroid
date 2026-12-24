// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi9 implements iyc, jyc {
    public final /* synthetic */ ri9 a;

    public /* synthetic */ mi9(ri9 ri9Var) {
        this.a = ri9Var;
    }

    @Override // jyc
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (htcVar.a == 16) {
            Object obj = htcVar.H;
            if (!(obj instanceof ui9) || !((ui9) obj).g) {
                this.a.p0(htcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.n0((htc) obj, (View) obj2);
    }
}
