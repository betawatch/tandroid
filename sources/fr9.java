// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fr9 extends l16 {
    public static final fr9 n;
    public final transient v68 e;
    public final transient int f;
    public transient k16 h;

    static {
        v68 v68Var = new v68();
        v68Var.d(3);
        n = new fr9(v68Var);
    }

    public fr9(v68 v68Var) {
        this.e = v68Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = v68Var.c;
            if (i >= i2) {
                this.f = oef.e(j);
                return;
            } else {
                alf.j(i, i2);
                j += v68Var.b[i];
                i++;
            }
        }
    }

    @Override // w06
    public final boolean m() {
        throw null;
    }

    @Override // l16
    public final n16 o() {
        k16 k16Var = this.h;
        if (k16Var != null) {
            return k16Var;
        }
        k16 k16Var2 = new k16(this, (byte) 1);
        this.h = k16Var2;
        return k16Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
