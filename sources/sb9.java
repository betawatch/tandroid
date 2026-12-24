// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sb9 implements aqc, bqc {
    public final /* synthetic */ xb9 a;

    public /* synthetic */ sb9(xb9 xb9Var) {
        this.a = xb9Var;
    }

    @Override // bqc
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (ykcVar.a == 16) {
            Object obj = ykcVar.H;
            if (!(obj instanceof ac9) || !((ac9) obj).g) {
                this.a.i0(ykcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.g0((ykc) obj, (View) obj2);
    }
}
