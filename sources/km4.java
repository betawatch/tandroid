// default package

import java.io.Serializable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
