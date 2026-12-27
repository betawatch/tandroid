// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class j17 {
    public final int a;
    public final boolean b;
    public final String c;
    public final t17 d;
    public final AbstractList e;
    public final l25 f;
    public final h35 g;

    public j17(l25 l25Var, h35 h35Var) {
        this.a = l25Var.b;
        this.c = l25Var.c;
        this.b = l25Var.a == 2;
        o25 o25Var = l25Var.d;
        this.d = o25Var != null ? h35Var.a(o25Var) : null;
        this.e = new e35(l25Var.e, h35Var);
        this.f = l25Var;
        this.g = h35Var;
    }

    public j17() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
