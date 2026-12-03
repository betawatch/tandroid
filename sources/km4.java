// default package

import java.io.Serializable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class km4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(o16 o16Var, boolean z) {
        rc5 rc5Var = (rc5) this.d;
        if (((o16) this.c) != o16Var) {
            ol.r(rc5Var);
            this.c = o16Var;
            if (z) {
                ((m9d) this.b).a(o16Var);
            }
            if (o16Var == o16.b || o16Var == o16.c) {
                ol.e3(rc5Var, this.a);
            }
        }
    }
}
