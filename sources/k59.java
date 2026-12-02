// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k59 implements thc, uhc {
    public final /* synthetic */ p59 a;

    public /* synthetic */ k59(p59 p59Var) {
        this.a = p59Var;
    }

    @Override // uhc
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (hdcVar.a == 16) {
            Object obj = hdcVar.H;
            if (!(obj instanceof s59) || !((s59) obj).g) {
                this.a.i0(hdcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.g0((hdc) obj, (View) obj2);
    }
}
