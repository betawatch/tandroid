// default package

import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class ju2 {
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

    public final void q(wu2 wu2Var, mu2 mu2Var) {
        String str = (String) this.c;
        if (str != null && !str.isEmpty()) {
            mu2Var.b = (String) this.c;
        }
        HashMap hashMap = wu2Var.a;
        String str2 = mu2Var.a;
        if (hashMap.containsKey(str2)) {
            cub.b(o40.j("Config key registered twice: ", str2));
        } else if (wu2Var.b.add(mu2Var.e())) {
            hashMap.put(str2, mu2Var);
        } else {
            ad5.o(mu2Var.e(), "Config storage key used twice: ");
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
        cub.b("Config key without a name");
        return null;
    }

    public final void t(String str) {
        this.c = str;
    }
}
