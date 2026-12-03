// default package

import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class rt2 {
    public int a = 1;
    public Object b;
    public Object c;

    public abstract int a(View view);

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l(View view);

    public abstract int m(View view);

    public final void n() {
        this.a = 2;
    }

    public final void o(String str) {
        this.b = str;
    }

    public abstract void p(int i);

    public final void q(fu2 fu2Var, ut2 ut2Var) {
        String str = (String) this.c;
        if (str != null && !str.isEmpty()) {
            ut2Var.b = (String) this.c;
        }
        HashMap hashMap = fu2Var.a;
        String str2 = ut2Var.a;
        if (hashMap.containsKey(str2)) {
            knb.g(a10.i("Config key registered twice: ", str2));
        } else if (fu2Var.b.add(ut2Var.e())) {
            hashMap.put(str2, ut2Var);
        } else {
            w95.p(ut2Var.e(), "Config storage key used twice: ");
        }
    }

    public final void r(boolean z, Number number) {
        if (z) {
            return;
        }
        throw new IllegalStateException("Config key " + s() + ": default " + number + " is outside its range");
    }

    public final String s() {
        String str = (String) this.b;
        if (str != null && !str.isEmpty()) {
            return (String) this.b;
        }
        knb.g("Config key without a name");
        return null;
    }

    public final void t(String str) {
        this.c = str;
    }
}
