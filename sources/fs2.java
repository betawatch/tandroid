// default package

import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class fs2 {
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

    public final void q(ts2 ts2Var, is2 is2Var) {
        String str = (String) this.c;
        if (str != null && !str.isEmpty()) {
            is2Var.b = (String) this.c;
        }
        HashMap hashMap = ts2Var.a;
        String str2 = is2Var.a;
        if (hashMap.containsKey(str2)) {
            llb.g(b00.i("Config key registered twice: ", str2));
        } else if (ts2Var.b.add(is2Var.e())) {
            hashMap.put(str2, is2Var);
        } else {
            d85.n(is2Var.e(), "Config storage key used twice: ");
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
        llb.g("Config key without a name");
        return null;
    }

    public final void t(String str) {
        this.c = str;
    }
}
