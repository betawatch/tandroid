// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j91 implements qhc, rhc, uv7 {
    public final /* synthetic */ w91 a;

    public /* synthetic */ j91(w91 w91Var) {
        this.a = w91Var;
    }

    @Override // rhc
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = fdcVar.H;
        if (obj instanceof t91) {
            this.a.Z(((t91) obj).c, (s91) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((fdc) obj, (View) obj2);
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        return this.a.onInsetsInternal(view, e8dVar);
    }
}
