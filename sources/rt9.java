// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rt9 implements fp7 {
    public final st9 a;
    public final ysb b;

    public rt9(st9 st9Var, ysb ysbVar) {
        this.a = st9Var;
        this.b = ysbVar;
    }

    @Override // fp7
    public final Layout a() {
        xsb xsbVar = this.b.b;
        if (xsbVar == null) {
            return null;
        }
        return xsbVar.a();
    }

    @Override // fp7
    public final boolean e() {
        return this.a.N;
    }

    @Override // fp7
    public final View f() {
        return null;
    }

    @Override // fp7
    public final String g() {
        return this.a.M;
    }
}
