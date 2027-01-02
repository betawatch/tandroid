// default package

import android.view.View;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class mr2 {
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

    public final void q(qg2 qg2Var, pr2 pr2Var) {
        String str = (String) this.c;
        if (str != null && !str.isEmpty()) {
            pr2Var.b = (String) this.c;
        }
        HashMap hashMap = (HashMap) qg2Var.b;
        String str2 = pr2Var.a;
        if (hashMap.containsKey(str2)) {
            fce.b(b50.i("Config key registered twice: ", str2));
        } else if (((HashSet) qg2Var.c).add(pr2Var.e())) {
            hashMap.put(str2, pr2Var);
        } else {
            g65.p(pr2Var.e(), "Config storage key used twice: ");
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
        fce.b("Config key without a name");
        return null;
    }

    public final void t(String str) {
        this.c = str;
    }
}
