// default package

import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ls4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(qa6 qa6Var, boolean z) {
        q46 q46Var = (q46) this.d;
        if (((qa6) this.c) != qa6Var) {
            cn.r(q46Var);
            this.c = qa6Var;
            if (z) {
                ((p9d) this.b).a(qa6Var);
            }
            if (qa6Var == qa6.b || qa6Var == qa6.c) {
                cn.h3(q46Var, this.a);
            }
        }
    }
}
