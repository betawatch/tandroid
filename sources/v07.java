// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class v07 {
    public final int a;
    public final boolean b;
    public final String c;
    public final f17 d;
    public final AbstractList e;
    public final k25 f;
    public final g35 g;

    public v07(k25 k25Var, g35 g35Var) {
        this.a = k25Var.b;
        this.c = k25Var.c;
        this.b = k25Var.a == 2;
        n25 n25Var = k25Var.d;
        this.d = n25Var != null ? g35Var.a(n25Var) : null;
        this.e = new d35(k25Var.e, g35Var);
        this.f = k25Var;
        this.g = g35Var;
    }

    public v07() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
