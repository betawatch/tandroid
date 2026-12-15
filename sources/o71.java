// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class o71 extends na {
    public final g71 c;

    public o71(int i, g71 g71Var) {
        super(i, false);
        this.c = g71Var;
    }

    public final boolean equals(Object obj) {
        g71 g71Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || o71.class != obj.getClass()) {
            return false;
        }
        o71 o71Var = (o71) obj;
        if (this.a != o71Var.a) {
            return false;
        }
        g71 g71Var2 = this.c;
        return g71Var2 == null || (g71Var = o71Var.c) == null || g71Var2.a == g71Var.a;
    }
}
