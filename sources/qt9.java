// default package

import android.text.Layout;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qt9 implements ep7 {
    public final rt9 a;
    public final vsb b;

    public qt9(rt9 rt9Var, vsb vsbVar) {
        this.a = rt9Var;
        this.b = vsbVar;
    }

    @Override // ep7
    public final Layout a() {
        usb usbVar = this.b.b;
        if (usbVar == null) {
            return null;
        }
        return usbVar.a();
    }

    @Override // ep7
    public final boolean e() {
        return this.a.N;
    }

    @Override // ep7
    public final View f() {
        return null;
    }

    @Override // ep7
    public final String g() {
        return this.a.M;
    }
}
