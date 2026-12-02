// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iga implements thc, uhc, vv7 {
    public final /* synthetic */ rga a;

    public /* synthetic */ iga(rga rgaVar) {
        this.a = rgaVar;
    }

    @Override // uhc
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(hdcVar, view));
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((hdc) obj);
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        kt5 I0 = gl.I0(f8dVar, false);
        int i = I0.d;
        rga rgaVar = this.a;
        rgaVar.d0 = i;
        int i2 = I0.b;
        if (rgaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = rgaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                rgaVar.Q.setLayoutParams(layoutParams);
            }
        }
        pg0.i(rgaVar.c, i2, i, gl.M(12.0f), rgaVar.e0);
        return f8d.b;
    }
}
