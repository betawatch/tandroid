// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j91 implements thc, uhc, vv7 {
    public final /* synthetic */ w91 a;

    public /* synthetic */ j91(w91 w91Var) {
        this.a = w91Var;
    }

    @Override // uhc
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = hdcVar.H;
        if (obj instanceof t91) {
            this.a.a0(((t91) obj).c, (s91) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((hdc) obj, (View) obj2);
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        return this.a.onInsetsInternal(view, f8dVar);
    }
}
